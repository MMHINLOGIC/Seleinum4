package Happy_Path_Patient_Mobile_App.screens;

import javax.mail.Address;
import javax.mail.Folder;
import javax.mail.Message;
import javax.mail.Multipart;
import javax.mail.Part;
import javax.mail.Session;
import javax.mail.Store;
import javax.mail.UIDFolder;
import javax.mail.internet.InternetAddress;
import javax.mail.search.ReceivedDateTerm;
import javax.mail.search.ComparisonTerm;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Element;
import java.io.InputStream;
import java.net.URI;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

/** Read-only verification of new PDF mail in a dedicated UAT provider inbox. */
public final class ConnectedServiceTestInbox {
    private final String recipient;
    private final String subjectText;
    private final Session session;
    private final String host;
    private final String user;
    private final String password;
    private long uidValidity;
    private long lastUid;

    public ConnectedServiceTestInbox(String recipient) {
        this(recipient, requiredEnv("MMH_REFERRAL_TEST_SUBJECT"), "MMH_REFERRAL_TEST_IMAP_");
    }

    public ConnectedServiceTestInbox(String recipient, String subjectText, String environmentPrefix) {
        this.recipient = recipient;
        this.subjectText = subjectText;
        host = requiredEnv(environmentPrefix + "HOST");
        user = requiredEnv(environmentPrefix + "USER");
        password = requiredEnv(environmentPrefix + "PASSWORD");
        Properties properties = new Properties();
        properties.setProperty("mail.imaps.ssl.checkserveridentity", "true");
        properties.setProperty("mail.imaps.connectiontimeout", "10000");
        properties.setProperty("mail.imaps.timeout", "10000");
        session = Session.getInstance(properties);
    }

    public void markBeforeSubmission() {
        readInbox((folder, uids) -> {
            uidValidity = uids.getUIDValidity();
            int count = folder.getMessageCount();
            lastUid = count == 0 ? 0 : uids.getUID(folder.getMessage(count));
            return true;
        });
    }

    public void awaitPdfReceipt() throws InterruptedException {
        long deadline = System.nanoTime() + Duration.ofMinutes(2).toNanos();
        do {
            if (readInbox((folder, uids) -> {
                if (uids.getUIDValidity() != uidValidity) {
                    throw new IllegalStateException("The test inbox changed during referral verification");
                }
                for (Message message : uids.getMessagesByUID(lastUid + 1, UIDFolder.LASTUID)) {
                    if (message != null && uids.getUID(message) > lastUid && addressedToTestRecipient(message)
                            && message.getSubject() != null && message.getSubject().contains(subjectText)
                            && hasPdfAttachment(message)) {
                        return true;
                    }
                }
                return false;
            })) {
                return;
            }
            Thread.sleep(4000);
        } while (System.nanoTime() < deadline);
        throw new AssertionError("No new matching referral email with a PDF reached the configured test inbox");
    }

    public URI findPreSharedArticle(String sender, String site) {
        return readInbox((inbox, uids) -> {
            Date freshestAllowed = new Date(System.currentTimeMillis() - Duration.ofHours(1).toMillis());
            Message[] recent = inbox.search(new ReceivedDateTerm(ComparisonTerm.GE, freshestAllowed));
            for (int i = recent.length - 1; i >= 0; i--) {
                Message message = recent[i];
                if (message.getReceivedDate() == null || message.getReceivedDate().before(freshestAllowed)
                        || !addressedToTestRecipient(message) || !hasExactAddress(message.getFrom(), sender)
                        || !subjectText.equals(message.getSubject())) {
                    continue;
                }
                URI link = findOpenLink(message, URI.create(site));
                if (link != null) {
                    return link;
                }
            }
            throw new AssertionError("No recent provider-shared article with an approved Open link reached the test inbox");
        });
    }

    private static URI findOpenLink(Part part, URI approvedSite) throws Exception {
        if (part.isMimeType("multipart/*")) {
            Multipart parts = (Multipart) part.getContent();
            for (int i = 0; i < parts.getCount(); i++) {
                URI link = findOpenLink(parts.getBodyPart(i), approvedSite);
                if (link != null) {
                    return link;
                }
            }
        } else if (part.isMimeType("text/html")) {
            for (Element anchor : Jsoup.parse((String) part.getContent()).select("a[href]")) {
                if (!"Open".equalsIgnoreCase(anchor.text().trim())) {
                    continue;
                }
                try {
                    URI url = URI.create(anchor.attr("href"));
                    if ("https".equalsIgnoreCase(url.getScheme()) && url.getUserInfo() == null
                            && approvedSite.getHost().equalsIgnoreCase(url.getHost())
                            && approvedSite.getPort() == url.getPort()) {
                        return url;
                    }
                } catch (IllegalArgumentException ignored) {
                    // Skip invalid links without logging email contents.
                }
            }
        }
        return null;
    }

    private boolean addressedToTestRecipient(Message message) throws Exception {
        return hasExactAddress(message.getRecipients(Message.RecipientType.TO), recipient);
    }

    private static boolean hasExactAddress(Address[] addresses, String expected) {
        if (addresses == null) {
            return false;
        }
        for (Address address : addresses) {
            if (address instanceof InternetAddress
                    && expected.equalsIgnoreCase(((InternetAddress) address).getAddress())) {
                return true;
            }
        }
        return false;
    }

    private static boolean hasPdfAttachment(Part part) throws Exception {
        if (part.isMimeType("multipart/*")) {
            Multipart multipart = (Multipart) part.getContent();
            for (int i = 0; i < multipart.getCount(); i++) {
                if (hasPdfAttachment(multipart.getBodyPart(i))) {
                    return true;
                }
            }
        } else if (part.isMimeType("application/pdf") || (part.getFileName() != null
                && part.getFileName().toLowerCase(java.util.Locale.ROOT).endsWith(".pdf"))) {
            try (InputStream data = part.getInputStream()) {
                for (char expected : "%PDF-".toCharArray()) {
                    if (data.read() != expected) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    private <T> T readInbox(InboxCheck<T> check) {
        try {
            Store store = session.getStore("imaps");
            try {
                store.connect(host, user, password);
                Folder inbox = store.getFolder("INBOX");
                inbox.open(Folder.READ_ONLY);
                try {
                    return check.run(inbox, (UIDFolder) inbox);
                } finally {
                    inbox.close(false);
                }
            } finally {
                if (store.isConnected()) {
                    store.close();
                }
            }
        } catch (Exception e) {
            // Server errors can include account details. Do not add them to the report.
            throw new IllegalStateException("Unable to read the dedicated Connected Services test inbox ("
                    + e.getClass().getSimpleName() + ")");
        }
    }

    private static String requiredEnv(String key) {
        String value = System.getenv(key);
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalStateException("Configure the dedicated test inbox setting " + key);
        }
        return value;
    }

    @FunctionalInterface
    private interface InboxCheck<T> {
        T run(Folder folder, UIDFolder uids) throws Exception;
    }
}
