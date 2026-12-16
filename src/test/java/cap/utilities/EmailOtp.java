package cap.utilities;

import javax.mail.Address;
import javax.mail.BodyPart;
import javax.mail.Flags;
import javax.mail.Folder;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.Part;
import javax.mail.Session;
import javax.mail.Store;
import javax.mail.UIDFolder;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeUtility;
import javax.mail.search.ComparisonTerm;
import javax.mail.search.ReceivedDateTerm;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Reads the one-time code that the MMH portal emails to the test mailbox.
 *
 * <p>The code is only trusted when it came from an email that the mail server received <em>after</em> the
 * login was triggered, which is why {@link #fetchLatestCode(Instant)} takes the moment the SignIn button
 * was clicked. Older emails that are already sitting in the inbox are never returned.</p>
 *
 * <p>Configuration is resolved in this order (first non-blank wins):</p>
 * <ol>
 *   <li>Java system property, e.g. {@code -DEMAIL_OTP_USER=...} or {@code -DMMH_EMAIL_OTP_USER=...}</li>
 *   <li>Environment variable, e.g. {@code MMH_EMAIL_OTP_USER} or {@code EMAIL_OTP_USER}</li>
 *   <li>{@code .env} file at the project root (or the path in {@code EMAIL_OTP_ENV_FILE})</li>
 *   <li>Excel test-data key, e.g. {@code &EMAIL_OTP_USER&}</li>
 * </ol>
 */
public final class EmailOtp {

    public static final String KEY_HOST = "EMAIL_OTP_HOST";
    public static final String KEY_PORT = "EMAIL_OTP_PORT";
    public static final String KEY_USER = "EMAIL_OTP_USER";
    public static final String KEY_PASSWORD = "EMAIL_OTP_PASSWORD";
    public static final String KEY_SENDER = "EMAIL_OTP_SENDER";
    public static final String KEY_PATTERN = "EMAIL_OTP_PATTERN";
    public static final String KEY_FOLDER = "EMAIL_OTP_FOLDER";
    public static final String KEY_TIMEOUT = "EMAIL_OTP_TIMEOUT_SECONDS";
    public static final String KEY_POLL = "EMAIL_OTP_POLL_SECONDS";
    public static final String KEY_MARGIN = "EMAIL_OTP_CLOCK_MARGIN_SECONDS";
    public static final String KEY_MARK_SEEN = "EMAIL_OTP_MARK_SEEN";
    public static final String KEY_ENV_FILE = "EMAIL_OTP_ENV_FILE";

    private static final String PREFIX = "MMH_";
    private static final String GENERIC_CODE_PATTERN = "\\b(\\d{6})\\b";
    private static final int MAX_ENV_FILE_PARENT_LEVELS = 4;

    /** UIDs of messages already handed to a test, so the same code is never returned twice. */
    private static final Set<String> CONSUMED_MESSAGES = ConcurrentHashMap.newKeySet();

    private static volatile Settings cachedSettings;

    private EmailOtp() {
    }

    /** True when the mailbox credentials are available, so the login flows can switch to email mode. */
    public static boolean isConfigured() {
        Settings settings = settings();
        return !settings.user.isEmpty() && !settings.password.isEmpty();
    }

    /** Fails fast (with setup guidance) when the feature explicitly expects an email-delivered OTP. */
    public static void validateConfiguration() {
        Settings settings = settings();
        requireCredentials(settings);
        System.out.println("[EmailOtp] Mailbox host=" + settings.host + ":" + settings.port
                + " user=" + settings.user
                + " sender=" + (settings.senders.isEmpty() ? "(any sender)" : String.join(",", settings.senders))
                + " folder=" + settings.folder
                + " timeout=" + settings.timeoutSeconds + "s"
                + " configurationSource=" + settings.sourceLabel);
    }

    /** Drops cached settings; the next call re-reads properties, environment and the .env file. */
    public static void reloadConfiguration() {
        cachedSettings = null;
    }

    /**
     * Returns the 6-digit code from the newest matching email received after {@code loginTriggeredAt}
     * (minus the configured clock-skew margin). Polls until the configured timeout expires.
     *
     * @param loginTriggeredAt moment the SignIn button was clicked; use {@link Instant#now()} right before it
     */
    public static String fetchLatestCode(Instant loginTriggeredAt) {
        if (loginTriggeredAt == null) {
            throw new IllegalArgumentException("The moment the OTP was requested is required to avoid reading a stale code");
        }
        return fetchLatestCode(loginTriggeredAt, settings());
    }

    /**
     * Same as {@link #fetchLatestCode(Instant)} but reads the given mailbox (e.g. a provider account whose login email
     * is its own Gmail inbox, with a Gmail app password). Host, sender, pattern and timeouts stay as configured.
     */
    public static String fetchLatestCode(Instant loginTriggeredAt, String mailboxUser, String mailboxPassword) {
        if (loginTriggeredAt == null) {
            throw new IllegalArgumentException("The moment the OTP was requested is required to avoid reading a stale code");
        }
        return fetchLatestCode(loginTriggeredAt, settings().withMailbox(mailboxUser, mailboxPassword));
    }

    private static String fetchLatestCode(Instant loginTriggeredAt, Settings settings) {
        requireCredentials(settings);

        Instant threshold = loginTriggeredAt.minusSeconds(settings.marginSeconds);
        long deadline = System.currentTimeMillis() + settings.timeoutSeconds * 1000L;
        System.out.println("[EmailOtp] Waiting for an OTP email received after " + threshold
                + " (poll every " + settings.pollSeconds + "s, timeout " + settings.timeoutSeconds + "s)");

        // LIVE-OBSERVED (12 Dec 2026 run): imap.gmail.com intermittently answers "Connection reset"; one dropped
        // connection failed the whole login. Reconnect a bounded number of times, still within the OTP timeout.
        final int maxAttempts = 3;
        for (int attempt = 1; ; attempt++) {
            try {
                return pollForCode(settings, threshold, deadline);
            } catch (MessagingException e) {
                if (attempt >= maxAttempts || System.currentTimeMillis() >= deadline) {
                    throw new IllegalStateException("[EmailOtp] Mailbox connection failed for " + settings.host
                            + " as " + settings.user + " after " + attempt + " attempt(s): " + e.getMessage(), e);
                }
                System.out.println("[EmailOtp] Mailbox connection attempt " + attempt + " failed (" + e.getMessage()
                        + "); reconnecting");
                sleep(5000L);
            }
        }
    }

    /**
     * Case-scoped read of the OTP for one explicit mailbox (HP-LOG-02.01).
     *
     * <p>The mailbox user and its app password are supplied by the caller, so the
     * OTP patient's inbox is read <em>without</em> consulting the global
     * {@code EMAIL_OTP_USER}/{@code EMAIL_OTP_PASSWORD} resolution that the web
     * and provider flows use. Every other setting (host, port, folder, timeout,
     * poll interval, clock margin, sender filter and code patterns) keeps the
     * same defaults and resolution order as {@link #fetchLatestCode(Instant)}.</p>
     *
     * <p>The portal password of the patient is never used here: the app password
     * is the mailbox credential. Neither value is logged.</p>
     *
     * @param loginTriggeredAt  moment the SIGN IN button was tapped; only emails
     *                          received after it (minus the clock margin) count
     * @param mailboxUser       the OTP inbox address (the patient's login email)
     * @param mailboxAppPassword the inbox's app password; whitespace is stripped
     *                          and it must be 16 alphanumeric characters
     */
    public static String fetchLatestCodeForMailbox(Instant loginTriggeredAt, String mailboxUser,
                                                   String mailboxAppPassword) {
        if (loginTriggeredAt == null) {
            throw new IllegalArgumentException("The moment the OTP was requested is required to avoid reading a stale code");
        }
        String user = mailboxUser == null ? "" : mailboxUser.trim();
        if (user.isEmpty() || !user.contains("@") || user.contains(" ")) {
            throw new IllegalStateException("[EmailOtp] The case-scoped mailbox user is missing or not an"
                    + " email address; the mobile test-data key EMAIL_OTP_LOGIN must hold the OTP patient's"
                    + " mailbox address");
        }
        String password = mailboxAppPassword == null ? "" : mailboxAppPassword.replaceAll("\\s+", "");
        if (!password.matches("[A-Za-z0-9]{16}")) {
            throw new IllegalStateException("[EmailOtp] The case-scoped mailbox app password is not 16"
                    + " alphanumeric characters after whitespace removal; the mobile test-data key"
                    + " EMAIL_OTP_CODE must hold the Gmail app password of that inbox (never the portal password)");
        }

        Settings settings = Settings.forExplicitMailbox(user, password);
        Instant threshold = loginTriggeredAt.minusSeconds(settings.marginSeconds);
        long deadline = System.currentTimeMillis() + settings.timeoutSeconds * 1000L;
        System.out.println("[EmailOtp] Case-scoped mailbox " + settings.user + " on " + settings.host + ":"
                + settings.port + " folder " + settings.folder + "; waiting for an OTP email received after "
                + threshold + " (poll every " + settings.pollSeconds + "s, timeout "
                + settings.timeoutSeconds + "s)");

        // Same bounded reconnect shape as fetchLatestCode (duplicated deliberately
        // so that method and the global Settings.load() stay byte-untouched), but
        // with the case-scoped poll loop below: it never prints code digits and it
        // re-selects the mailbox on every poll cycle.
        final int maxAttempts = 3;
        for (int attempt = 1; ; attempt++) {
            try {
                return pollForCodeWithFreshView(settings, threshold, deadline);
            } catch (MessagingException e) {
                if (attempt >= maxAttempts || System.currentTimeMillis() >= deadline) {
                    throw new IllegalStateException("[EmailOtp] Case-scoped mailbox connection failed for "
                            + settings.host + " as " + settings.user + " after " + attempt
                            + " attempt(s): " + e.getMessage(), e);
                }
                System.out.println("[EmailOtp] Case-scoped mailbox connection attempt " + attempt
                        + " failed (" + e.getMessage() + "); reconnecting");
                sleep(5000L);
            }
        }
    }

    /**
     * Case-scoped poll loop (HP-LOG-02.01 follow-up 1). Two deliberate differences
     * from the shared {@link #pollForCode(Settings, Instant, long)}, which stays
     * byte-untouched for the web/provider flows:
     *
     * <ol>
     *   <li><b>Never logs the code digits.</b> The shared loop prints
     *       {@code "Code " + match.code}; the user's instruction is that an OTP
     *       code is never printed, so this loop logs only the received time and
     *       sender.</li>
     *   <li><b>Fresh mailbox view per poll cycle.</b> DEMONSTRATED offline on
     *       2026-12-16 (Gmail IMAP, JavaMail 1.4.7): a folder opened BEFORE a
     *       message arrives never sees that message through repeated
     *       {@code Folder.search} calls (6 searches over 59 s: 0 matches, cached
     *       count 0), while a fresh SELECT on another connection sees it and a
     *       close+reopen of the same folder sees it too. The live miss at
     *       14:15:15Z (email arriving ~2 s after the folder was opened) is that
     *       behaviour. Each cycle therefore closes and re-opens the folder (a new
     *       SELECT) before searching.</li>
     * </ol>
     */
    private static String pollForCodeWithFreshView(Settings settings, Instant threshold, long deadline)
            throws MessagingException {
        Store store = null;
        try {
            store = openStore(settings);
            int cycle = 0;
            while (true) {
                cycle++;
                Folder folder = null;
                try {
                    folder = openFolder(store, settings);
                    EmailOtpMatch match = findNewestMatch(folder, settings, threshold);
                    if (match != null) {
                        markConsumed(folder, match, settings);
                        System.out.println("[EmailOtp] Case-scoped mailbox: code taken from an email received "
                                + match.receivedAt + " from " + match.sender + " (digits not logged)");
                        return match.code;
                    }
                } finally {
                    closeQuietly(folder);
                }

                long remaining = deadline - System.currentTimeMillis();
                if (remaining <= 0) {
                    break;
                }
                System.out.println("[EmailOtp] Case-scoped mailbox poll " + cycle
                        + ": no matching email yet, " + (remaining / 1000) + "s left");
                sleep(Math.min(settings.pollSeconds * 1000L, remaining));
            }

            throw new IllegalStateException("[EmailOtp] No OTP email from "
                    + (settings.senders.isEmpty() ? "any sender" : String.join(",", settings.senders))
                    + " arrived within " + settings.timeoutSeconds + "s after the login was triggered. "
                    + "Check that " + settings.user + " is the mailbox registered on the portal account "
                    + "and that the code email is not being filtered to spam.");
        } finally {
            closeQuietly(store);
        }
    }

    private static String pollForCode(Settings settings, Instant threshold, long deadline) throws MessagingException {
        Store store = null;
        Folder folder = null;
        try {
            store = openStore(settings);
            folder = openFolder(store, settings);

            while (true) {
                EmailOtpMatch match = findNewestMatch(folder, settings, threshold);
                if (match != null) {
                    markConsumed(folder, match, settings);
                    System.out.println("[EmailOtp] Code " + match.code + " taken from email received "
                            + match.receivedAt + " from " + match.sender);
                    return match.code;
                }

                long remaining = deadline - System.currentTimeMillis();
                if (remaining <= 0) {
                    break;
                }
                sleep(Math.min(settings.pollSeconds * 1000L, remaining));
            }

            throw new IllegalStateException("[EmailOtp] No OTP email from "
                    + (settings.senders.isEmpty() ? "any sender" : String.join(",", settings.senders))
                    + " arrived within " + settings.timeoutSeconds + "s after the login was triggered. "
                    + "Check that " + settings.user + " is the mailbox registered on the portal account "
                    + "and that the code email is not being filtered to spam.");
        } finally {
            closeQuietly(folder);
            closeQuietly(store);
        }
    }

    private static Settings settings() {
        Settings local = cachedSettings;
        if (local == null) {
            synchronized (EmailOtp.class) {
                local = cachedSettings;
                if (local == null) {
                    local = Settings.load();
                    cachedSettings = local;
                }
            }
        }
        return local;
    }

    private static void requireCredentials(Settings settings) {
        List<String> missing = new ArrayList<>();
        if (settings.user.isEmpty()) {
            missing.add(KEY_USER);
        }
        if (settings.password.isEmpty()) {
            missing.add(KEY_PASSWORD);
        }
        if (!missing.isEmpty()) {
            throw new IllegalStateException("[EmailOtp] Missing mailbox configuration: " + missing
                    + ". Set them as environment variables (MMH_" + missing.get(0)
                    + "), as JVM properties (-D" + missing.get(0)
                    + "=...), or in the .env file at the project root.");
        }
    }

    private static Store openStore(Settings settings) throws MessagingException {
        Properties properties = new Properties();
        properties.setProperty("mail.store.protocol", "imaps");
        properties.setProperty("mail.imaps.host", settings.host);
        properties.setProperty("mail.imaps.port", Integer.toString(settings.port));
        properties.setProperty("mail.imaps.ssl.enable", "true");
        // JavaMail 1.4.7 predates TLS 1.2/1.3 defaults; without this Java 17 refuses the handshake.
        properties.setProperty("mail.imaps.ssl.protocols", "TLSv1.2 TLSv1.3");
        properties.setProperty("mail.imaps.ssl.checkserveridentity", "true");
        properties.setProperty("mail.imaps.connectiontimeout", "20000");
        properties.setProperty("mail.imaps.timeout", "20000");
        properties.setProperty("mail.imaps.writetimeout", "20000");
        Session session = Session.getInstance(properties);
        Store store = session.getStore("imaps");
        store.connect(settings.host, settings.port, settings.user, settings.password);
        return store;
    }

    private static Folder openFolder(Store store, Settings settings) throws MessagingException {
        Folder folder = store.getFolder(settings.folder);
        if (folder == null || !folder.exists()) {
            throw new MessagingException("Mailbox folder '" + settings.folder + "' does not exist");
        }
        folder.open(Folder.READ_WRITE);
        return folder;
    }

    private static EmailOtpMatch findNewestMatch(Folder folder, Settings settings, Instant threshold)
            throws MessagingException {
        Message[] candidates = folder.search(new ReceivedDateTerm(ComparisonTerm.GE, Date.from(threshold)));
        if (candidates == null || candidates.length == 0) {
            return null;
        }
        // Newest arrivals are at the end; the newest matching message is the live code.
        for (int index = candidates.length - 1; index >= 0; index--) {
            Message message = candidates[index];
            EmailOtpMatch match = toMatch(folder, message, settings, threshold);
            if (match != null && !CONSUMED_MESSAGES.contains(match.key)) {
                return match;
            }
        }
        return null;
    }

    private static EmailOtpMatch toMatch(Folder folder, Message message, Settings settings, Instant threshold)
            throws MessagingException {
        String sender = primarySenderAddress(message);
        if (!matchesAnySender(sender, settings)) {
            return null;
        }

        Instant receivedAt = receivedAt(message);
        if (receivedAt == null || receivedAt.isBefore(threshold)) {
            return null;
        }
        if (CONSUMED_MESSAGES.contains(messageKey(folder, message))) {
            return null;
        }

        String subject = decodedSubject(message);
        String code = extractFromSubject(subject, settings.subjectPattern);
        if (code == null) {
            code = extractFromBody(message, settings);
        }
        if (code == null) {
            return null;
        }
        return new EmailOtpMatch(messageKey(folder, message), code, sender, receivedAt, message);
    }

    private static boolean sameAddress(String actual, String expected) {
        if (actual == null) {
            return false;
        }
        String left = actual.trim().toLowerCase(Locale.ROOT);
        String right = expected.trim().toLowerCase(Locale.ROOT);
        if (left.equals(right)) {
            return true;
        }
        if (right.contains("@")) {
            return left.endsWith("@" + right) || right.endsWith("@" + left);
        }
        return left.endsWith("@" + right);
    }

    private static boolean matchesAnySender(String actual, Settings settings) {
        if (settings.senders.isEmpty()) {
            return true;
        }
        for (String expected : settings.senders) {
            if (sameAddress(actual, expected)) {
                return true;
            }
        }
        return false;
    }

    private static String primarySenderAddress(Message message) throws MessagingException {
        Address[] from = message.getFrom();
        if (from == null || from.length == 0) {
            return null;
        }
        return from[0] instanceof InternetAddress
                ? ((InternetAddress) from[0]).getAddress()
                : from[0].toString();
    }

    private static Instant receivedAt(Message message) throws MessagingException {
        Date received = message.getReceivedDate();
        if (received == null) {
            received = message.getSentDate();
        }
        return received == null ? null : received.toInstant();
    }

    private static String decodedSubject(Message message) throws MessagingException {
        String subject = message.getSubject();
        if (subject == null) {
            return "";
        }
        try {
            return MimeUtility.decodeText(subject);
        } catch (UnsupportedEncodingException e) {
            return subject;
        }
    }

    private static String extractFromSubject(String subject, Pattern pattern) {
        Matcher matcher = pattern.matcher(subject);
        if (!matcher.find()) {
            return null;
        }
        String value = matcher.groupCount() >= 1 ? matcher.group(1) : matcher.group(0);
        return value == null ? null : value.trim();
    }

    private static String extractFromBody(Message message, Settings settings) throws MessagingException {
        String body;
        try {
            body = bodyText(message);
        } catch (IOException e) {
            return null;
        }
        if (body == null || body.isEmpty()) {
            return null;
        }
        String code = extractFromSubject(body, settings.fallbackPattern);
        if (code != null) {
            System.out.println("[EmailOtp] Subject did not match; code recovered from the email body");
        }
        return code;
    }

    private static String bodyText(Part part) throws MessagingException, IOException {
        Object content;
        try {
            content = part.getContent();
        } catch (IOException e) {
            return "";
        }
        if (content instanceof String) {
            return stripHtml((String) content);
        }
        if (content instanceof Multipart) {
            Multipart multipart = (Multipart) content;
            StringBuilder builder = new StringBuilder();
            for (int index = 0; index < multipart.getCount(); index++) {
                BodyPart bodyPart = multipart.getBodyPart(index);
                builder.append(bodyText(bodyPart)).append('\n');
            }
            return builder.toString();
        }
        if (content instanceof InputStream) {
            try (InputStream stream = (InputStream) content) {
                return stripHtml(new String(stream.readAllBytes(), StandardCharsets.UTF_8));
            }
        }
        return "";
    }

    private static String stripHtml(String value) {
        return value.replaceAll("<[^>]+>", " ").replace("&nbsp;", " ").replaceAll("\\s+", " ");
    }

    private static String messageKey(Folder folder, Message message) throws MessagingException {
        if (folder instanceof UIDFolder) {
            long uid = ((UIDFolder) folder).getUID(message);
            if (uid > 0) {
                return "uid:" + uid + ":" + folder.getName();
            }
        }
        if (message instanceof javax.mail.internet.MimeMessage) {
            String messageId = ((javax.mail.internet.MimeMessage) message).getMessageID();
            if (messageId != null && !messageId.trim().isEmpty()) {
                return "mid:" + messageId.trim();
            }
        }
        String subject = decodedSubject(message);
        java.util.Date received = message.getReceivedDate();
        return "subject:" + subject + ":" + received;
    }

    private static void markConsumed(Folder folder, EmailOtpMatch match, Settings settings) {
        CONSUMED_MESSAGES.add(match.key);
        if (!settings.markSeen) {
            return;
        }
        try {
            match.message.setFlag(Flags.Flag.SEEN, true);
        } catch (MessagingException ignored) {
            // Flagging is a convenience only; the consumed-key set already prevents reuse.
        }
    }

    private static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted while waiting for the OTP email", e);
        }
    }

    private static void closeQuietly(Folder folder) {
        if (folder == null) {
            return;
        }
        try {
            if (folder.isOpen()) {
                folder.close(true);
            }
        } catch (MessagingException ignored) {
            // Nothing useful to do while cleaning up.
        }
    }

    private static void closeQuietly(Store store) {
        if (store == null) {
            return;
        }
        try {
            if (store.isConnected()) {
                store.close();
            }
        } catch (MessagingException ignored) {
            // Nothing useful to do while cleaning up.
        }
    }

    private static final class EmailOtpMatch {
        private final String key;
        private final String code;
        private final String sender;
        private final Instant receivedAt;
        private final Message message;

        private EmailOtpMatch(String key, String code, String sender, Instant receivedAt, Message message) {
            this.key = key;
            this.code = code;
            this.sender = sender;
            this.receivedAt = receivedAt;
            this.message = message;
        }
    }

    private static final class Settings {
        private final String host;
        private final int port;
        private final String user;
        private final String password;
        private final java.util.List<String> senders;
        private final String folder;
        private final int timeoutSeconds;
        private final int pollSeconds;
        private final int marginSeconds;
        private final boolean markSeen;
        private final Pattern subjectPattern;
        private final Pattern fallbackPattern;
        private final String sourceLabel;

        private Settings(String host, int port, String user, String password, java.util.List<String> senders,
                         String folder, int timeoutSeconds, int pollSeconds, int marginSeconds, boolean markSeen,
                         Pattern subjectPattern, Pattern fallbackPattern, String sourceLabel) {
            this.host = host;
            this.port = port;
            this.user = user;
            this.password = password;
            this.senders = senders;
            this.folder = folder;
            this.timeoutSeconds = timeoutSeconds;
            this.pollSeconds = pollSeconds;
            this.marginSeconds = marginSeconds;
            this.markSeen = markSeen;
            this.subjectPattern = subjectPattern;
            this.fallbackPattern = fallbackPattern;
            this.sourceLabel = sourceLabel;
        }

        /* Copy of these settings for another mailbox (spaces of a Gmail app password removed). */
        private Settings withMailbox(String mailboxUser, String mailboxPassword) {
            return new Settings(host, port, mailboxUser == null ? "" : mailboxUser.trim(),
                    mailboxPassword == null ? "" : mailboxPassword.replace(" ", "").trim(), senders, folder,
                    timeoutSeconds, pollSeconds, marginSeconds, markSeen, subjectPattern, fallbackPattern,
                    "scenario test data (" + mailboxUser + ")");
        }

        private static Settings load() {
            Map<String, String> dotEnv = loadDotEnv();
            String host = valueOrDefault(resolve(KEY_HOST, dotEnv), "imap.gmail.com");
            int port = positiveInt(resolve(KEY_PORT, dotEnv), 993);
            String user = valueOrDefault(resolve(KEY_USER, dotEnv), "");
            String password = valueOrDefault(resolve(KEY_PASSWORD, dotEnv), "");
            String senderConfig = valueOrDefault(resolve(KEY_SENDER, dotEnv), "");
            java.util.List<String> senders = new java.util.ArrayList<>();
            for (String entry : senderConfig.split("[,;]")) {
                if (!isBlank(entry)) {
                    senders.add(entry.trim());
                }
            }
            String folder = valueOrDefault(resolve(KEY_FOLDER, dotEnv), "INBOX");
            int timeout = positiveInt(resolve(KEY_TIMEOUT, dotEnv), 120);
            int poll = positiveInt(resolve(KEY_POLL, dotEnv), 5);
            int margin = positiveInt(resolve(KEY_MARGIN, dotEnv), 45);
            boolean markSeen = Boolean.parseBoolean(valueOrDefault(resolve(KEY_MARK_SEEN, dotEnv), "true"));
            Pattern subjectPattern = Pattern.compile(
                    valueOrDefault(resolve(KEY_PATTERN, dotEnv), GENERIC_CODE_PATTERN));
            return new Settings(host, port, user, password, senders, folder, timeout, poll, margin, markSeen,
                    subjectPattern, Pattern.compile(GENERIC_CODE_PATTERN), sourceLabel(dotEnv));
        }

        /**
         * Settings built with an EXPLICIT mailbox user/password (case-scoped
         * read, HP-LOG-02.01). Only the non-credential settings resolve through
         * the same order as {@link #load()}; the credentials are never taken
         * from the global EMAIL_OTP_USER/EMAIL_OTP_PASSWORD chain.
         */
        private static Settings forExplicitMailbox(String user, String password) {
            Map<String, String> dotEnv = loadDotEnv();
            String host = valueOrDefault(resolve(KEY_HOST, dotEnv), "imap.gmail.com");
            int port = positiveInt(resolve(KEY_PORT, dotEnv), 993);
            String senderConfig = valueOrDefault(resolve(KEY_SENDER, dotEnv), "");
            java.util.List<String> senders = new java.util.ArrayList<>();
            for (String entry : senderConfig.split("[,;]")) {
                if (!isBlank(entry)) {
                    senders.add(entry.trim());
                }
            }
            String folder = valueOrDefault(resolve(KEY_FOLDER, dotEnv), "INBOX");
            int timeout = positiveInt(resolve(KEY_TIMEOUT, dotEnv), 120);
            int poll = positiveInt(resolve(KEY_POLL, dotEnv), 5);
            int margin = positiveInt(resolve(KEY_MARGIN, dotEnv), 45);
            boolean markSeen = Boolean.parseBoolean(valueOrDefault(resolve(KEY_MARK_SEEN, dotEnv), "true"));
            Pattern subjectPattern = Pattern.compile(
                    valueOrDefault(resolve(KEY_PATTERN, dotEnv), GENERIC_CODE_PATTERN));
            return new Settings(host, port, user, password, senders, folder, timeout, poll, margin, markSeen,
                    subjectPattern, Pattern.compile(GENERIC_CODE_PATTERN), "explicit case-scoped mailbox arguments");
        }

        private static String sourceLabel(Map<String, String> dotEnv) {
            if (!isBlank(System.getProperty(KEY_PASSWORD)) || !isBlank(System.getProperty(PREFIX + KEY_PASSWORD))) {
                return "JVM system property";
            }
            if (!isBlank(System.getenv(PREFIX + KEY_PASSWORD)) || !isBlank(System.getenv(KEY_PASSWORD))) {
                return "environment variable";
            }
            if (dotEnv.containsKey(KEY_PASSWORD)) {
                return "env file " + dotEnv.get("__path__");
            }
            return "Excel test data";
        }
    }

    private static String resolve(String key, Map<String, String> dotEnv) {
        String value = System.getProperty(key);
        if (isBlank(value)) {
            value = System.getProperty(PREFIX + key);
        }
        if (isBlank(value)) {
            value = System.getenv(PREFIX + key);
        }
        if (isBlank(value)) {
            value = System.getenv(key);
        }
        if (isBlank(value)) {
            value = dotEnv.get(key);
        }
        if (isBlank(value)) {
            value = excelValue(key);
        }
        return isBlank(value) ? null : value.trim();
    }

    private static String excelValue(String key) {
        try {
            String value = TestDataUtil.testDataMap.get(key);
            return isBlank(value) ? null : value.trim();
        } catch (RuntimeException e) {
            return null;
        }
    }

    private static Map<String, String> loadDotEnv() {
        Map<String, String> values = new LinkedHashMap<>();
        Path path = dotEnvPath();
        if (path == null || !Files.isReadable(path)) {
            return values;
        }
        try {
            for (String rawLine : Files.readAllLines(path, StandardCharsets.UTF_8)) {
                String line = rawLine.trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }
                if (line.startsWith("export ")) {
                    line = line.substring("export ".length()).trim();
                }
                int separator = line.indexOf('=');
                if (separator <= 0) {
                    continue;
                }
                String name = line.substring(0, separator).trim();
                String value = line.substring(separator + 1).trim();
                if (value.length() >= 2
                        && ((value.startsWith("\"") && value.endsWith("\""))
                        || (value.startsWith("'") && value.endsWith("'")))) {
                    value = value.substring(1, value.length() - 1);
                }
                values.putIfAbsent(name, value);
            }
            values.put("__path__", path.toAbsolutePath().toString());
        } catch (IOException ignored) {
            // A missing or unreadable .env simply falls through to the other configuration sources.
        }
        return values;
    }

    private static Path dotEnvPath() {
        String configured = System.getProperty(KEY_ENV_FILE);
        if (isBlank(configured)) {
            configured = System.getenv(PREFIX + KEY_ENV_FILE);
        }
        if (isBlank(configured)) {
            configured = System.getenv(KEY_ENV_FILE);
        }
        if (!isBlank(configured)) {
            return Paths.get(configured.trim());
        }
        Path directory = Paths.get(System.getProperty("user.dir", ".")).toAbsolutePath();
        for (int level = 0; level <= MAX_ENV_FILE_PARENT_LEVELS && directory != null; level++) {
            Path candidate = directory.resolve(".env");
            if (Files.isRegularFile(candidate)) {
                return candidate;
            }
            directory = directory.getParent();
        }
        return null;
    }

    private static String valueOrDefault(String value, String fallback) {
        return isBlank(value) ? fallback : value;
    }

    private static int positiveInt(String value, int fallback) {
        if (isBlank(value)) {
            return fallback;
        }
        try {
            int parsed = Integer.parseInt(value.trim());
            return parsed > 0 ? parsed : fallback;
        } catch (NumberFormatException e) {
            return fallback;
        }
    }

    private static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
