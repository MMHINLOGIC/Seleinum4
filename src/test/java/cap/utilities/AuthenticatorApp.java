package cap.utilities;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.ByteBuffer;
import java.time.Instant;
import java.util.Arrays;
import java.util.Locale;

/** Generates time-based verification codes for an enrolled test authenticator. */
public final class AuthenticatorApp {
    private static final String BASE32_ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567";
    private static final int CODE_DIGITS = 6;
    private static final long TIME_STEP_SECONDS = 30;

    /** Minimum seconds a generated code must stay valid while it is typed and submitted. */
    private static final long MIN_VALID_SECONDS = 10;

    private static final String ENV_SECRET = "MMH_AUTHENTICATOR_SECRET";
    private static final String PROPERTY_SECRET = "AUTHENTICATOR_SECRET";
    private static final String TEST_DATA_SECRET = "&AUTHENTICATOR_SECRET&";
    private static final String TEST_DATA_FIXED_OTP = "&AUTHENTICATOR_OTP&";

    private AuthenticatorApp() { }

    // ------------------------------------------------------------------
    // Configuration: where the enrolled secret comes from
    // ------------------------------------------------------------------

    private static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    /**
     * The enrolled Base32 secret, in order: MMH_AUTHENTICATOR_SECRET environment
     * variable, -DAUTHENTICATOR_SECRET, then the AUTHENTICATOR_SECRET test-data key
     * (sheet of -Dapp, column of -Denv). Returns null when none is configured.
     */
    public static String resolveSecret() {
        String secret = System.getenv(ENV_SECRET);
        if (isBlank(secret)) {
            secret = System.getProperty(PROPERTY_SECRET);
        }
        if (isBlank(secret)) {
            String testData = TestDataUtil.getValue(TEST_DATA_SECRET);
            secret = (testData == null || testData.contains("AUTHENTICATOR_SECRET")) ? null : testData;
        }
        return isBlank(secret) ? null : secret.trim();
    }

    /** Human-readable source of the secret, for the run log (never the secret itself). */
    public static String describeSecretSource() {
        if (!isBlank(System.getenv(ENV_SECRET))) {
            return ENV_SECRET + " environment variable";
        }
        if (!isBlank(System.getProperty(PROPERTY_SECRET))) {
            return PROPERTY_SECRET + " Java system property";
        }
        return "Excel sheet " + System.getProperty("app") + ", column " + System.getProperty("env");
    }

    /** Step "Microsoft Authenticator is configured": logs the source and validates the secret. */
    public static void verifyConfigured() {
        System.out.println("[AuthenticatorApp] Secret configuration source: " + describeSecretSource());
        validateSecret(resolveSecret());
    }

    /**
     * Code for the Authenticator App verification page: the current TOTP of the
     * enrolled secret, or the fixed AUTHENTICATOR_OTP test-data value when no
     * secret is configured.
     */
    public static String currentCode() {
        String secret = resolveSecret();
        if (secret == null) {
            System.out.println("[AuthenticatorApp] No authenticator secret configured; using the fixed test-data value " + TEST_DATA_FIXED_OTP);
            return TestDataUtil.getValue(TEST_DATA_FIXED_OTP);
        }
        return generateCode(secret);
    }

    /** Validate the configured enrollment secret without generating or printing a code. */
    public static void validateSecret(String base32Secret) {
        byte[] key = decodeBase32(base32Secret);
        Arrays.fill(key, (byte) 0);
    }

    /** Generate the current RFC 6238 code from the Base32 secret used during enrollment. */
    public static String generateCode(String base32Secret) {
        byte[] key = decodeBase32(base32Secret);
        try {
            Instant generatedAt = Instant.now();
            long epochSeconds = generatedAt.getEpochSecond();
            long validForSeconds = TIME_STEP_SECONDS - (epochSeconds % TIME_STEP_SECONDS);
            // Leave enough time to type the code and submit it before its time window closes.
            if (validForSeconds <= MIN_VALID_SECONDS) {
                try {
                    Thread.sleep(validForSeconds * 1_000L + 250L);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new IllegalStateException("Interrupted while waiting for a fresh authenticator code", e);
                }
                generatedAt = Instant.now();
                epochSeconds = generatedAt.getEpochSecond();
            }
            long counter = epochSeconds / TIME_STEP_SECONDS;
            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(new SecretKeySpec(key, "HmacSHA1"));
            byte[] hash = mac.doFinal(ByteBuffer.allocate(Long.BYTES).putLong(counter).array());
            int offset = hash[hash.length - 1] & 0x0f;
            int binary = ((hash[offset] & 0x7f) << 24)
                    | ((hash[offset + 1] & 0xff) << 16)
                    | ((hash[offset + 2] & 0xff) << 8)
                    | (hash[offset + 3] & 0xff);
            int code = binary % 1_000_000;
            String formattedCode = String.format(Locale.ROOT, "%06d", code);
            validForSeconds = TIME_STEP_SECONDS - (epochSeconds % TIME_STEP_SECONDS);
            System.out.println("[AuthenticatorApp] Generated 6-digit TOTP: " + formattedCode
                    + " at " + generatedAt + " (valid for " + validForSeconds + " seconds)");
            return formattedCode;
        } catch (Exception e) {
            throw new IllegalStateException("Unable to generate the authenticator verification code", e);
        } finally {
            Arrays.fill(key, (byte) 0);
        }
    }

    private static byte[] decodeBase32(String secret) {
        if (secret == null || secret.trim().isEmpty()) {
            throw new IllegalArgumentException("Authenticator secret is missing. Set MMH_AUTHENTICATOR_SECRET or -DAUTHENTICATOR_SECRET.");
        }
        String normalized = secret.replaceAll("[\\s=-]", "").toUpperCase(Locale.ROOT);
        byte[] decoded = new byte[(normalized.length() * 5) / 8];
        int buffer = 0;
        int bitsLeft = 0;
        int index = 0;
        for (char character : normalized.toCharArray()) {
            int value = BASE32_ALPHABET.indexOf(character);
            if (value < 0) {
                throw new IllegalArgumentException("Authenticator secret must be a valid Base32 enrollment secret");
            }
            buffer = (buffer << 5) | value;
            bitsLeft += 5;
            if (bitsLeft >= 8) {
                decoded[index++] = (byte) ((buffer >> (bitsLeft - 8)) & 0xff);
                bitsLeft -= 8;
            }
        }
        return Arrays.copyOf(decoded, index);
    }
}
