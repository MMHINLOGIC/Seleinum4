package Happy_Path_Patient_Mobile_App.stepDefinitions;

import Happy_Path_Patient_Mobile_App.DemoScreenContainer;
import cap.utilities.EmailOtp;
import cap.utilities.TestDataUtil;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.time.Instant;

/**
 * HP-LOG-02.01 - "Log in with Email OTP (forced 2FA default)" for the OTP
 * patient.
 *
 * <p>The login screen, the sign-out-first Given and the credential entry are the
 * existing shared steps. These steps add the case-specific parts: the bounded
 * either/or wait after SIGN IN with the verification-screen assertion, the
 * case-scoped read of the fresh code from that patient's own inbox, and the
 * conditional "Trust This Device" answer.</p>
 *
 * <p>Every test-data value is validated before use. {@code TestDataUtil.getValue}
 * returns the literal {@code &KEY&} string when the key is missing, so a missing
 * key must fail here by name - it must never be typed into a field.</p>
 */
public class LoginOtpSteps {

    private static final String MOBILE_SHEET = "Happy_Path_Patient_Mobile_App";
    private static final int TRUST_PROMPT_WAIT_SECONDS = 30;

    private final DemoScreenContainer demoScreenContainer;
    /** Captured immediately BEFORE the SIGN IN tap; only newer OTP emails count. */
    private Instant signInTriggeredAt;

    public LoginOtpSteps(DemoScreenContainer demoScreenContainer) {
        this.demoScreenContainer = demoScreenContainer;
    }

    @When("I sign in and wait for the Two-Step Verification email screen")
    public void iSignInAndWaitForTheTwoStepVerificationEmailScreen() {
        String loginEmail = requiredValue("EMAIL_OTP_LOGIN");
        Assert.assertTrue(loginEmail.contains("@") && !loginEmail.contains(" "),
                "EMAIL_OTP_LOGIN in the " + MOBILE_SHEET + " sheet must be a usable email address");
        // The portal password was entered by the existing shared credential step;
        // it is resolved here only to fail fast, by key name and never by value,
        // when the workbook has no value instead of signing in on a placeholder.
        requiredValue("EMAIL_OTP_PASSWORD");

        signInTriggeredAt = demoScreenContainer.loginScreen.tapSignInForEmailVerification();

        Assert.assertTrue(demoScreenContainer.loginScreen.verifyEmailVerificationScreenShown(),
                "HP-LOG-02.01 expects the Two-Step Verification EMAIL screen after SIGN IN (forced 2FA"
                        + " default); the app did not show it. A straight-to-Home outcome is not acceptable"
                        + " for this scenario");
    }

    @Then("the fresh verification code from the {string} mailbox is entered and verified")
    public void theFreshVerificationCodeFromTheMailboxIsEnteredAndVerified(String mailboxKey) {
        String mailboxUser = requiredValue(mailboxKey);
        Assert.assertTrue(mailboxUser.contains("@") && !mailboxUser.contains(" "),
                "The mailbox key " + mailboxKey + " in the " + MOBILE_SHEET
                        + " sheet must hold the OTP inbox's email address");
        Assert.assertNotNull(signInTriggeredAt,
                "The SIGN IN moment was not captured; the fresh-OTP read needs it to ignore older emails");

        // The mailbox credential is the Gmail APP PASSWORD (EMAIL_OTP_CODE), never
        // the portal password. It is whitespace-stripped before the 16-character
        // check and is never printed.
        String appPassword = requiredValue("EMAIL_OTP_CODE").replaceAll("\\s+", "");
        Assert.assertTrue(appPassword.matches("[A-Za-z0-9]{16}"),
                "EMAIL_OTP_CODE in the " + MOBILE_SHEET + " sheet must be the 16-character app password"
                        + " of the OTP inbox after all whitespace is stripped");

        String code = EmailOtp.fetchLatestCodeForMailbox(signInTriggeredAt, mailboxUser, appPassword);
        Assert.assertTrue(code != null && code.matches("[0-9]{6}"),
                "The code read from the " + mailboxUser + " inbox must be six digits");
        System.out.println("[HP-LOG-02.01] Fresh OTP read from the " + mailboxUser
                + " inbox for the sign-in triggered at " + signInTriggeredAt);

        demoScreenContainer.loginScreen.enterVerificationCodeAndContinue(code);
    }

    @And("I answer Trust This Device with {string} if asked")
    public void iAnswerTrustThisDeviceWithIfAsked(String answerKey) {
        String answer = requiredValue(answerKey);
        Assert.assertFalse(answer.equalsIgnoreCase("TRUST THIS DEVICE"),
                "HP-LOG-02.01 must never answer 'Trust this device'; the account has to stay un-trusted"
                        + " so the forced-2FA scenario remains repeatable");

        boolean answered = demoScreenContainer.loginScreen
                .answerTrustThisDeviceIfAsked(answer, TRUST_PROMPT_WAIT_SECONDS);
        if (answered) {
            Assert.assertTrue(demoScreenContainer.loginScreen.verifySignedInHomeMarkersShown(10),
                    "Trust This Device was answered with '" + answer
                            + "' but the app did not continue to the Home screen");
            System.out.println("[HP-LOG-02.01] Trust This Device was asked and answered with '" + answer + "'");
        } else {
            System.out.println("[HP-LOG-02.01] Trust This Device was not asked; nothing to answer");
        }
    }

    /**
     * Resolves one test-data key, accepting either the bare key name or the
     * {@code &KEY&} placeholder, and fails fast (naming the key and the sheet)
     * when the workbook has no value or {@link TestDataUtil#getValue(String)}
     * returned the unresolved placeholder literal.
     */
    private static String requiredValue(String keyExpression) {
        String key = keyExpression == null ? "" : keyExpression.trim();
        if (key.startsWith("&") && key.endsWith("&") && key.length() > 2) {
            key = key.substring(1, key.length() - 1);
        }
        String raw = TestDataUtil.getValue("&" + key + "&");
        if (raw == null || raw.trim().isEmpty() || raw.trim().equalsIgnoreCase("&" + key + "&")) {
            throw new IllegalStateException("Missing mobile test data: " + key + " has no value in the "
                    + MOBILE_SHEET + " sheet (UAT column); the scenario cannot run until the workbook holds it");
        }
        return raw.trim();
    }
}
