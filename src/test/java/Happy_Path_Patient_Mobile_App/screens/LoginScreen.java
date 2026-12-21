package Happy_Path_Patient_Mobile_App.screens;

import cap.common.BaseScreen;
import cap.utilities.TestDataUtil;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import io.cucumber.java.Scenario;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class LoginScreen extends BaseScreen {

    public LoginScreen(WebDriver driver) {
        super(driver);
    }

    @AndroidFindBy(xpath = "//android.widget.Image[@text='loginLogo']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name=\"main\"]/XCUIElementTypeOther[1]/XCUIElementTypeImage")
    protected WebElement logoMMH;


    // The signed-in Home header's log-out control. MMH app 8.8.1 publishes it as a
    // caption-less android.widget.Button ([973,170][1068,260] in
    // 881home-probe1-home.xml; same node for ALEX in
    // 881home2-survey-current1-home.xml where the greeting is "Hi" alone); the
    // 8.7.6 'log out outline' caption is kept first. See HomeScreen.iconLogout:
    // this exact union resolved 1 node through Appium find_element on the
    // signed-in default Home and its tap opened the logout dialog (Yes/No).
    @AndroidFindBy(xpath = "//android.widget.Button[@text='log out outline']"
            + " | (//android.widget.TextView[(@text='Hi' or starts-with(@text,'Hi '))]"
            + "/parent::android.view.View/android.view.View/android.widget.Button[@text=''])[last()]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name=\"main\"]/XCUIElementTypeOther[1]/XCUIElementTypeImage")
    protected WebElement logoSignOut;


    @AndroidFindBy(xpath = "//android.widget.Button[@text='Yes']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name=\"main\"]/XCUIElementTypeOther[1]/XCUIElementTypeImage")
    protected WebElement logoSignOutYesButton;

//   (//android.view.View/following::android.widget.Image)[1]

    @AndroidFindBy(xpath = "(//android.widget.EditText)[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"person\"]/following::XCUIElementTypeTextField")
    protected WebElement txtUserName;


    @AndroidFindBy(xpath = "(//android.widget.EditText)[2]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"person\"]/following::XCUIElementTypeSecureTextField[@value='Password']")
    protected WebElement txtPassword;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='SIGN IN']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Sign-In\"]")
    protected WebElement btnSignIn;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Patient Support']")
    @iOSXCUITFindBy(accessibility = "Patient Support")
    protected WebElement patientSupportLink;

    public void openSignedOutPatientSupport() {
        waitForElement(btnSignIn);
        Assert.assertTrue(click(patientSupportLink), "Could not open Patient Support from the sign-in screen");
    }

    @AndroidFindBy(xpath = "//android.widget.Button[@text='log out outline']"
            + " | (//android.widget.TextView[(@text='Hi' or starts-with(@text,'Hi '))]"
            + "/parent::android.view.View/android.view.View/android.widget.Button[@text=''])[last()]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"log out outline\"]")
    protected WebElement iconLogout;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Are you sure you want to logout?\"]")
    protected WebElement elmntLogoutPopup;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='YES']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Yes\"]")
    protected WebElement btnYes;


    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Email verification' or @text='Verify your identity']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Two-step verification\"]")
    protected WebElement HeadingTwoStepVerification;


    @AndroidFindBy(xpath = "(//android.widget.EditText)[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Two-step verification\"]")
    protected WebElement EnterVerificationCode1;

    @AndroidFindBy(xpath = "(//android.widget.EditText)[2]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Two-step verification\"]")
    protected WebElement EnterVerificationCode2;

    @AndroidFindBy(xpath = "(//android.widget.EditText)[3]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Two-step verification\"]")
    protected WebElement EnterVerificationCode3;

    @AndroidFindBy(xpath = "(//android.widget.EditText)[4]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Two-step verification\"]")
    protected WebElement EnterVerificationCode4;

    @AndroidFindBy(xpath = "(//android.widget.EditText)[5]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Two-step verification\"]")
    protected WebElement EnterVerificationCode5;

    @AndroidFindBy(xpath = "(//android.widget.EditText)[6]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Two-step verification\"]")
    protected WebElement EnterVerificationCode6;


    public boolean verifyMMHLoginScreen() {
        boolean blruselts = false;
        waitForSecond(2);
        if (verifyElement(logoMMH)) {
            waitForElement(logoMMH);
            blruselts = true;
        } else {
            // 8.8.1 (i090): the previous scenario can leave a blocking modal
            // (Information/OK or Payment Options/Close) or an inner page on
            // screen. Use the bounded state classification first - it dismisses
            // the known blocking modals and backs out to Home/sign-in - then
            // run the unchanged logout-to-login-screen step so the Login
            // Pre-Req scenarios recover instead of cascading.
            String state = classifyAppState();
            if ("sign-in".equals(state) && verifyElement(logoMMH)) {
                waitForElement(logoMMH);
                return true;
            }
            waitForElement(logoSignOut);
            verifyElement(logoSignOut);
            click(logoSignOut);
            waitForElement(logoSignOutYesButton);
            verifyElement(logoSignOutYesButton);
            click(logoSignOutYesButton);
            waitForElement(logoMMH);
            blruselts = verifyElement(logoMMH);
        }

        return blruselts;
    }

    public void enterUserName(String strUserName) {
        waitForElement(txtUserName);
        enterValue(txtUserName, strUserName);

    }

    public void enterPassword(String strPassword) {
        waitForElement(txtPassword);
        enterValue(txtPassword, strPassword);

    }

    /**
     * Selects the login data key for the RUNNING device. DriverUtil copies every
     * mobile config line (including deviceName and udid) into system properties,
     * and the temporary no-relaunch configs keep those lines, so the key is chosen
     * from the runtime device, never from the -Dconfig name. If the workbook defines
     * a per-device key for the caller's base key (base key + device suffix, e.g.
     * EMAIL_REMOTEEMULATOR2 for deviceName remoteemulator2), that key is used;
     * otherwise the given key is returned unchanged so devices without per-device
     * keys keep the shared EMAIL/PASSWORD account. No email, password or device name
     * is hardcoded here: only the runtime property value and the workbook key names.
     */
    public String resolveDeviceAccountKey(String dataKey) {
        if (dataKey == null || !dataKey.matches("&(.*)&")) {
            return dataKey;
        }
        String baseKey = dataKey.substring(1, dataKey.length() - 1).toUpperCase(Locale.ROOT).trim();
        for (String deviceProperty : new String[]{"deviceName", "udid"}) {
            String device = System.getProperty(deviceProperty, "").trim();
            if (device.isEmpty()) {
                continue;
            }
            String deviceKey = baseKey + "_"
                    + device.toUpperCase(Locale.ROOT).replaceAll("[^A-Z0-9]+", "_");
            String value = TestDataUtil.testDataMap.get(deviceKey);
            if (value == null || value.trim().isEmpty()) {
                continue;
            }
            if (value.trim().toUpperCase(Locale.ROOT).startsWith("PLACEHOLDER")) {
                throw new IllegalStateException("Login data key " + deviceKey
                        + " still holds a placeholder value; the real value must be provided"
                        + " in the workbook before this device can sign in");
            }
            System.out.println("Per-device login data key selected through the '"
                    + deviceProperty + "' system property: " + deviceKey);
            return "&" + deviceKey + "&";
        }
        return dataKey;
    }

    private static final By ANDROID_VERIFY_BUTTON =
            By.xpath("//android.widget.Button[@text='VERIFY & CONTINUE']");
    // 8.8.1 Home: the page WebView must show the Home greeting ("Hi <name>" for
    // the default patient, or the ALEX "Hi" alone - 881home2-survey-current1-home.xml)
    // with the bottom Home tab selected; the Settings tab keeps the Home tab
    // unselected (881home2-alexnav2-settings.xml). 8.7.6 alternatives stay.
    private static final By ANDROID_VERIFICATION_COMPLETE = By.xpath(
            "//*[@text='home Home' or @text='log out outline' or @text='Confirm!']"
            + " | //android.webkit.WebView[.//android.widget.TextView[(@text='Hi' or starts-with(@text,'Hi '))]]"
            + "//android.view.View[@resource-id='tab-button-home']"
            + "/android.view.View[@text='Home' and @selected='true']");
    // After SIGN IN the app either shows the email-verification (OTP) screen or
    // goes straight to Home. One bounded wait covers whichever appears first; a
    // fixed 30 s OTP-only wait is known too short on the remote emulators
    // (.local\android-test-tools\ha-hi0104-probe3), so this is the single,
    // longer bound for the either/or state.
    private static final int LOGIN_OUTCOME_WAIT_SECONDS = 120;

    public void tapSignIn() {
        signInWithVerification("OTP");
    }

    public void tapProviderSignIn() {
        signInWithVerification("PROVIDER_OTP");
    }

    private void signInWithVerification(String otpKey) {
        waitForElementClickable(btnSignIn).click();
        // ONE bounded wait for whichever appears first: the email-verification
        // screen or a signed-in Home indicator (including the optional "Confirm!"
        // popup that is shown over Home right after authentication).
        WebDriverWait outcomeWait =
                new WebDriverWait(driver, Duration.ofSeconds(LOGIN_OUTCOME_WAIT_SECONDS));
        outcomeWait.ignoring(StaleElementReferenceException.class);
        try {
            outcomeWait.until(ignored -> {
                if (isShown(HeadingTwoStepVerification) || isShown(iconLogout)) {
                    return true;
                }
                if (driver instanceof AndroidDriver) {
                    return driver.findElements(ANDROID_VERIFICATION_COMPLETE).stream()
                            .anyMatch(WebElement::isDisplayed);
                }
                return false;
            });
        } catch (TimeoutException neitherAppeared) {
            throw new IllegalStateException("Neither the email-verification screen nor the"
                    + " signed-in MMH Home screen appeared within " + LOGIN_OUTCOME_WAIT_SECONDS
                    + "s of tapping SIGN IN", neitherAppeared);
        }
        if (!verifyElementWithoutWait(HeadingTwoStepVerification)) {
            // This account goes straight to Home; the optional "Confirm!" popup is
            // dismissed by the Home verification that follows.
            return;
        }

        String otp = TestDataUtil.getValue("&" + otpKey + "&");
        if (otp == null || !otp.trim().matches("[0-9]{6}")) {
            throw new IllegalStateException("Missing or invalid six-digit " + otpKey
                    + " in the selected mobile test-data column");
        }
        otp = otp.trim();
        WebElement[] fields = {
                EnterVerificationCode1, EnterVerificationCode2, EnterVerificationCode3,
                EnterVerificationCode4, EnterVerificationCode5, EnterVerificationCode6
        };
        for (int i = 0; i < fields.length; i++) {
            if (!enterValue(fields[i], otp.substring(i, i + 1))) {
                throw new IllegalStateException("Unable to enter verification digit " + (i + 1));
            }
        }

        if (driver instanceof AndroidDriver) {
            // The last digit can submit the OTP automatically.
            WebDriverWait verificationWait = new WebDriverWait(driver, Duration.ofSeconds(60));
            verificationWait.ignoring(StaleElementReferenceException.class);
            verificationWait.until(ignored -> {
                if (driver.findElements(ANDROID_VERIFICATION_COMPLETE).stream().anyMatch(WebElement::isDisplayed)) {
                    return true;
                }
                for (WebElement button : driver.findElements(ANDROID_VERIFY_BUTTON)) {
                    if (button.isDisplayed() && button.isEnabled()) {
                        button.click();
                        return true;
                    }
                }
                return false;
            });
        }
    }


    // ------------------------------------------------------------------
    // Shared first step for every Android case (SHARED-SIGNIN-SKIP, unparked
    // per f253). One entry point brings the app to a verified signed-in Home
    // before a case continues:
    //   1. activate the app;
    //   2. Home with the EXPECTED test account -> proceed (the sign-in skip);
    //   3. sign-in page -> sign in (OTP when prompted);
    //   4. inner page -> back out to Home;
    //   5. DIFFERENT account -> sign out and sign in again.
    // Signed out, a different account, or an unidentified screen all take the
    // same sign-in path as before; every check the previous flows ran against
    // an unverified state still runs. The @LOGIN scenario stays the explicit
    // full-credential sign-in test.
    // ------------------------------------------------------------------

    // The app under test; the existing constant pattern (see BaseScreen and
    // HealthIndicatorsValueScreen.MMH_APP).
    private static final String MMH_APP = "managemyhealth.co.nz";

    // Same dashboard proof as HomeScreen: legacy heading outside the tab
    // widget, or the 8.8.1 greeting, together with the selected Home tab.
    // Never classify a blank shell or another tab as the Home dashboard.
    private static final By ANDROID_HOME_HEADING = By.xpath(
            "//android.widget.TextView[@text='Home' and not(ancestor::android.widget.TabWidget)]"
            + " | //android.view.View[@text='Home' and not(ancestor::android.widget.TabWidget)]"
            + " | //android.widget.TextView[(@text='Hi' or starts-with(@text,'Hi '))]");
    private static final By ANDROID_HOME_TAB = By.xpath(
            "//*[@text='home Home'] | //android.view.View[@resource-id='tab-button-home']"
            + "/android.view.View[@text='Home' and @selected='true']");
    private static final By ANDROID_LOGIN_LOGO = By.xpath("//android.widget.Image[@text='loginLogo']");
    private static final By ANDROID_SIGN_IN_BUTTON = By.xpath("//android.widget.Button[@text='SIGN IN']");
    private static final By ANDROID_ANY_TEXT = By.xpath("//*[@text!='']");

    // Bounds the whole state classification, including the bounded
    // back-navigation used to leave an inner page, before the flow gives up
    // and fails loudly. A cold app start (fresh launch after an emulator
    // restart, f251) is also covered by this budget: the loop keeps polling
    // while the app renders and never presses back into a launching app.
    // i090 (verify runs 881home2-recFix-verify-v1/v2 at 4be423f): backing out
    // from a failed payment page to Home took 98-100 s inside this budget, so
    // the budget is raised to 180 s to leave headroom for deeper inner pages
    // (the loop stays bounded and logs each recovery step as before).
    private static final int SIGNIN_SKIP_STATE_BUDGET_SECONDS = 180;
    // How long the current screen is given to settle before the first back
    // press and between back presses.
    private static final int SIGNIN_SKIP_SETTLE_SECONDS = 8;
    // How long the Home greeting is given to render before the signed-in
    // account is treated as unverifiable (and the flow signs in as before).
    private static final int SIGNIN_SKIP_GREETING_WAIT_SECONDS = 20;

    /**
     * The shared first step with the account data resolved from the mobile
     * test-data workbook: the per-device email/password keys (falling back to
     * the shared EMAIL/PASSWORD keys) and the expected account name key. No
     * email, password or account name is hardcoded here; only workbook key
     * names.
     */
    public void ensureSignedInAsExpectedAccountFromTestData() {
        ensureSignedInAsExpectedAccount(
                TestDataUtil.getValue(resolveDeviceAccountKey("&EMAIL&")),
                TestDataUtil.getValue(resolveDeviceAccountKey("&PASSWORD&")),
                TestDataUtil.getValue("&HP_LOGIN_EXPECTED_ACCOUNT_NAME&"));
    }

    /**
     * The shared first step with the account data keys chosen by the caller.
     * Used by scenarios that must run under a specific account other than the
     * default/per-device one (Stage 14 Health Records runs under the ALEX
     * account per the Stage 14 decision). The caller passes workbook key names,
     * never values; the no-argument overload above keeps the default and
     * per-device behavior unchanged.
     */
    public void ensureSignedInAsExpectedAccountFromTestData(String emailKey, String passwordKey,
                                                           String expectedAccountNameKey) {
        ensureSignedInAsExpectedAccount(
                TestDataUtil.getValue(emailKey),
                TestDataUtil.getValue(passwordKey),
                TestDataUtil.getValue(expectedAccountNameKey));
    }

    /**
     * Ensures the app is signed in as the expected automation account,
     * skipping the sign-in only when that account is already signed in and
     * verifiably shown. The expected identity is the Home greeting value from
     * the mobile test-data workbook, never a literal in code.
     *
     * <p>Paths:</p>
     * <ul>
     *   <li>Sign-in screen shown (app signed out or freshly started): the exact
     *       sign-in sequence the @LOGIN steps perform today.</li>
     *   <li>Home shown and the greeting shows the expected account: the sign-in
     *       is SKIPPED; the caller's own Home verification still runs.</li>
     *   <li>Home shown but the expected account cannot be verified: sign out
     *       through the app's own logout, then sign in exactly as before.</li>
     *   <li>Unidentified screen after the bounded recovery: the previous
     *       behavior - reach the login screen through the app's logout when
     *       its control is present, fail loudly when it is not.</li>
     * </ul>
     */
    public void ensureSignedInAsExpectedAccount(String email, String password, String expectedAccountName) {
        ensureSignedInAsExpectedAccount(email, password, expectedAccountName, true);
    }

    // MMH-881 shared fix 1: keepProviderSession=false is used only by the
    // scenario-start reset (prepareScenarioStart) for patient scenarios: a
    // signed-in provider (doctor) Home is a DIFFERENT account there, so it is
    // signed out and the expected patient signs in. The shared first step keeps
    // keepProviderSession=true (unchanged behavior for the Message doctor chain).
    private void ensureSignedInAsExpectedAccount(String email, String password, String expectedAccountName,
                                                boolean keepProviderSession) {
        long startedAt = System.currentTimeMillis();
        if (!(driver instanceof AndroidDriver)) {
            // iOS keeps today's behavior: sign out when signed in, then sign in.
            verifyMMHLoginScreenForiOS();
            signInOnLoginScreen(email, password);
            return;
        }
        ((AndroidDriver) driver).activateApp(MMH_APP);
        String state = classifyAppState();
        if ("sign-in".equals(state)) {
            System.out.println("[signin-skip] the app is signed out (detected after "
                    + elapsedSeconds(startedAt) + "s); signing in exactly as before");
            signInOnLoginScreen(email, password);
            return;
        }
        if ("home".equals(state)
                && isExpectedAccountShown(expectedAccountName, SIGNIN_SKIP_GREETING_WAIT_SECONDS)) {
            System.out.println("[signin-skip] SKIPPED the sign-in: the app is already signed in as the"
                    + " expected account, verified through the Home greeting after "
                    + elapsedSeconds(startedAt) + "s; no credentials entered, no OTP requested");
            return;
        }
        // 8.8.1 (i084 Message doctor pre-requisites, probe holder28
        // 2026-12-19): the provider (doctor) Home publishes the provider-only
        // tiles 'Appointment Book' / 'Search Patients' (the patient Home has
        // 'Book Appointment' / 'Repeat Prescriptions'). Message Pre-Req 4/5
        // run inside the provider session created by Pre-Req 3, so keep that
        // signed-in provider Home instead of signing the doctor out and
        // signing in as the patient.
        if ("home".equals(state) && isProviderHomeShown()) {
            if (keepProviderSession) {
                System.out.println("[signin-skip] the app is signed in on the provider (doctor) Home"
                        + " (provider tiles shown or provider account email verified in My Profile after "
                        + elapsedSeconds(startedAt) + "s); keeping the signed-in provider session");
                return;
            }
            System.out.println("[scenario-start] the app is signed in on the provider (doctor) Home but this"
                    + " scenario expects the patient account; signing out and signing in as the expected patient"
                    + " (after " + elapsedSeconds(startedAt) + "s)");
            signOutThroughApp();
            signInOnLoginScreen(email, password);
            return;
        }
        // The app can leave Home for the sign-in screen while the greeting wait
        // runs (881home2-hr0102: after the relaunch it briefly showed the
        // previous Home, then returned to the sign-in screen during the 20 s
        // greeting poll, so signOutThroughApp looked for the logout control on
        // the sign-in screen and timed out). Re-check the sign-in screen: when
        // the app is now signed out there is nothing to sign out of, and the
        // sign-in path applies exactly as before.
        if (isSignInScreenShown()) {
            System.out.println("[signin-skip] the app is signed out (it showed the sign-in screen"
                    + " after the Home check; detected after " + elapsedSeconds(startedAt)
                    + "s); signing in exactly as before");
            signInOnLoginScreen(email, password);
            return;
        }
        if ("home".equals(state)) {
            System.out.println("[signin-skip] Home is shown but the expected account cannot be verified"
                    + " (detected after " + elapsedSeconds(startedAt)
                    + "s); signing out through the app's logout and signing in again exactly as before");
        } else {
            System.out.println("[signin-skip] the app screen could not be identified after bounded"
                    + " back-navigation (elapsed " + elapsedSeconds(startedAt)
                    + "s); falling back to the previous signed-in recovery");
        }
        signOutThroughApp();
        signInOnLoginScreen(email, password);
    }

    /**
     * The unchanged sign-in sequence the @LOGIN scenario steps perform today:
     * workbook credentials, the single bounded either/or post-SIGN-IN wait and
     * the OTP entry when the app asks for it.
     */
    private void signInOnLoginScreen(String email, String password) {
        enterUserName(email);
        enterPassword(password);
        tapSignIn();
    }

    /**
     * Signs the app out through its own logout control. The sequence is the one
     * verifyMMHLoginScreen already performs when it finds the app signed in,
     * and it fails loudly when the logout control is not present - exactly as
     * before.
     */
    private void signOutThroughApp() {
        waitForElement(logoSignOut);
        verifyElement(logoSignOut);
        click(logoSignOut);
        waitForElement(logoSignOutYesButton);
        verifyElement(logoSignOutYesButton);
        click(logoSignOutYesButton);
        waitForElement(logoMMH);
    }

    /**
     * Classifies the app's screen with a bounded back-navigation recovery: a
     * few back presses (declining the app's own exit prompt when it appears)
     * bring an inner page to either the sign-in screen or Home. Mirrors the
     * recovery shape HealthIndicatorsValueScreen.verifySignedInHome uses.
     *
     * @return "sign-in", "home", or "unknown" when neither is reachable in the
     *         bound
     */
    // ------------------------------------------------------------------
    // 8.8.1 (i090 probes holder41/holder42, 2026-12-20 14:40-14:52 IST):
    // Two app modals block the shared recovery completely: BACK does not
    // dismiss either and the accessibility tree publishes only the modal, so
    // classifyAppState could not identify the screen (bounded back-navigation
    // ended "unknown") and signOutThroughApp timed out behind it - cascading
    // every later scenario in the combined run (i089, f454/f455).
    //  1. 'Information' alert ('Your appointment request for ... was sent.' +
    //     OK button [162,1354][921,1462]) left over the Confirm Appointment
    //     page after an appointment request send; tapping OK landed on the
    //     Appointments page after ~4.8 s and one BACK reached Home.
    //  2. 'Payment Options' bottom sheet ('Close' button [966,1310][1073,1367])
    //     left open after a Repeat Prescription request; tapping Close landed
    //     on the Repeat Prescriptions page after ~0.9 s and one BACK reached
    //     Home.
    // Both are dismissed from their proved controls before any back press.
    // ------------------------------------------------------------------
    private static final By ANDROID_ALERT_OK_BUTTON = By.xpath("//android.widget.Button[@text='OK']");
    private static final By ANDROID_ALERT_INFORMATION_HEADER =
            By.xpath("//android.widget.TextView[@text='Information']");
    private static final By ANDROID_PAYMENT_SHEET_CLOSE_BUTTON =
            By.xpath("//android.widget.Button[@text='Close']");
    private static final By ANDROID_PAYMENT_SHEET_TITLE =
            By.xpath("//android.widget.TextView[@text='Payment Options']");
    private static final int MODAL_DISMISS_SETTLE_SECONDS = 10;
    private static final int MAX_MODAL_DISMISSALS_PER_RECOVERY = 4;

    /**
     * Dismisses a blocking app modal when the 8.8.1 tree publishes one of the
     * two known recovery blockers: the 'Information' alert with its OK button,
     * or the 'Payment Options' bottom sheet with its Close button. Waits,
     * bounded, for the control to clear after the tap. Returns true when a
     * blocking modal was dismissed.
     */
    private WebElement firstDisplayedNow(By locator) {
        try {
            for (WebElement element : driver.findElements(locator)) {
                if (isShown(element)) {
                    return element;
                }
            }
        } catch (RuntimeException ignored) {
            // page source unavailable during a transition; the caller's loop retries
        }
        return null;
    }

    private boolean dismissBlockingAppModal() {
        WebElement ok = firstDisplayedNow(ANDROID_ALERT_OK_BUTTON);
        if (ok != null && firstDisplayedNow(ANDROID_ALERT_INFORMATION_HEADER) != null) {
            System.out.println("[signin-skip] dismissing the blocking app Information alert with OK;"
                    + " visible texts: " + visibleTextSummary());
            try {
                ok.click();
            } catch (RuntimeException clickFailed) {
                System.out.println("[signin-skip] the Information alert OK tap threw "
                        + clickFailed.getClass().getSimpleName());
                return false;
            }
            waitForControlToClear(ANDROID_ALERT_OK_BUTTON);
            return true;
        }
        WebElement close = firstDisplayedNow(ANDROID_PAYMENT_SHEET_CLOSE_BUTTON);
        if (close != null && firstDisplayedNow(ANDROID_PAYMENT_SHEET_TITLE) != null) {
            System.out.println("[signin-skip] closing the blocking app Payment Options sheet with Close;"
                    + " visible texts: " + visibleTextSummary());
            try {
                close.click();
            } catch (RuntimeException clickFailed) {
                System.out.println("[signin-skip] the Payment Options Close tap threw "
                        + clickFailed.getClass().getSimpleName());
                return false;
            }
            waitForControlToClear(ANDROID_PAYMENT_SHEET_CLOSE_BUTTON);
            return true;
        }
        return false;
    }

    private void waitForControlToClear(By locator) {
        long deadline = System.currentTimeMillis() + MODAL_DISMISS_SETTLE_SECONDS * 1000L;
        while (System.currentTimeMillis() < deadline) {
            if (findDisplayedWithin(locator, 1) == null) {
                return;
            }
        }
    }

    private String visibleTextSummary() {
        try {
            StringBuilder summary = new StringBuilder();
            for (WebElement element : driver.findElements(ANDROID_ANY_TEXT)) {
                if (isShown(element)) {
                    String text = element.getText();
                    if (text != null && !text.trim().isEmpty() && summary.indexOf(text.trim()) < 0) {
                        summary.append(text.trim()).append(" | ");
                    }
                }
            }
            return summary.length() == 0 ? "(none)" : summary.toString();
        } catch (RuntimeException e) {
            return "(unavailable)";
        }
    }

    private String classifyAppState() {
        long deadline = System.currentTimeMillis() + SIGNIN_SKIP_STATE_BUDGET_SECONDS * 1000L;
        long nextBackAt = System.currentTimeMillis() + SIGNIN_SKIP_SETTLE_SECONDS * 1000L;
        int modalsDismissed = 0;
        while (System.currentTimeMillis() < deadline) {
            if (dismissExitPromptIfShown()) {
                continue;
            }
            if (modalsDismissed < MAX_MODAL_DISMISSALS_PER_RECOVERY && dismissBlockingAppModal()) {
                modalsDismissed++;
                continue;
            }
            if (isSignInScreenShown()) {
                return "sign-in";
            }
            if (findDisplayedWithin(ANDROID_HOME_HEADING, 2) != null
                    && findDisplayedWithin(ANDROID_HOME_TAB, 2) != null) {
                return "home";
            }
            if (System.currentTimeMillis() >= nextBackAt) {
                if (!appShowsAnyContent()) {
                    // Cold start (f251): the app is still rendering its first
                    // screen. A back press here can interrupt the launch and
                    // push the flow into a bogus recovery; keep waiting within
                    // the same bounded budget instead.
                    waitForSecond(2);
                    continue;
                }
                driver.navigate().back();
                if (!MMH_APP.equals(((AndroidDriver) driver).getCurrentPackage())) {
                    ((AndroidDriver) driver).activateApp(MMH_APP);
                }
                nextBackAt = System.currentTimeMillis() + SIGNIN_SKIP_SETTLE_SECONDS * 1000L;
            }
            waitForSecond(2);
        }
        return "unknown";
    }

    /**
     * Whether the sign-in screen is currently displayed (its SIGN IN button or
     * login logo). Used for the initial classification and to re-check the
     * screen after the Home greeting wait, because the app can return to the
     * sign-in screen while that wait is running (881home2-hr0102).
     */
    private boolean isSignInScreenShown() {
        return findDisplayedWithin(ANDROID_SIGN_IN_BUTTON, 2) != null
                || findDisplayedWithin(ANDROID_LOGIN_LOGO, 2) != null;
    }

    /**
     * Whether the app currently publishes any visible text at all. An app that
     * is still launching shows nothing; every settled screen (sign-in, Home,
     * inner page) shows some text.
     */
    private boolean appShowsAnyContent() {
        return driver.findElements(ANDROID_ANY_TEXT).stream()
                .anyMatch(LoginScreen.this::isShown);
    }

    /**
     * Declines the app's exit prompt when it is shown over the current screen.
     * The prompt and dismissal captions come from the mobile test-data workbook
     * (the keys the Health Indicators screens already use).
     *
     * @return true when a prompt was shown (and dismissed), so the caller
     *         re-classifies the screen
     */
    private boolean dismissExitPromptIfShown() {
        By prompt = byTextFromKey("&HP_HI_EXIT_PROMPT&");
        if (prompt == null || findDisplayedWithin(prompt, 1) == null) {
            return false;
        }
        By dismiss = byButtonTextFromKey("&HP_HI_EXIT_DISMISS&");
        // 8.8.1 Job F (881home2-jobA-v2: StaleElementReferenceException on the
        // exit prompt's 'No' button between being found and being clicked, which
        // failed the scenario at login): on a stale or vanished 'No' button look
        // the prompt up again. If the prompt is gone, treat it as dismissed
        // (true). If it is still shown, find the button again and click, at most
        // 3 attempts in total; if the prompt is still shown after that, fail
        // with a clear message. Only stale and not-found errors are caught.
        if (dismiss == null) {
            return true;
        }
        for (int attempt = 1; attempt <= 3; attempt++) {
            WebElement no = null;
            try {
                no = findDisplayedWithin(dismiss, attempt == 1 ? 3 : 2);
            } catch (org.openqa.selenium.StaleElementReferenceException | org.openqa.selenium.NoSuchElementException e) {
                System.out.println("[login-exit-prompt] exit prompt button lookup stale/not found on attempt "
                        + attempt + " (" + e.getClass().getSimpleName() + "); re-checking the prompt");
            }
            if (no != null) {
                try {
                    no.click();
                    waitForSecond(1);
                } catch (org.openqa.selenium.StaleElementReferenceException | org.openqa.selenium.NoSuchElementException e) {
                    System.out.println("[login-exit-prompt] exit prompt button click stale/not found on attempt "
                            + attempt + " (" + e.getClass().getSimpleName() + "); re-checking the prompt");
                }
            }
            // Prompt gone means dismissed; still shown means retry the button.
            if (findDisplayedWithin(prompt, 1) == null) {
                return true;
            }
            System.out.println("[login-exit-prompt] exit prompt still shown after attempt " + attempt
                    + " to click the dismissal button");
        }
        throw new IllegalStateException("Exit prompt (HP_HI_EXIT_PROMPT) is still shown after 3 attempts to click the "
                + "dismissal button (HP_HI_EXIT_DISMISS, stale or vanished); visible texts: " + visibleTextSummary());
    }

    /**
     * Verifies the signed-in account through the Home greeting: the identity
     * value comes from the mobile test-data workbook, never from code. When no
     * expected identity is configured the account cannot be verified, and the
     * caller signs in exactly as before.
     *
     * <p>On MMH 8.8.1 the ALEX account's Home greeting is the bare text "Hi"
     * (881home2-survey-current1-home.xml line 23: no account name is published
     * by that Home), so no expected-name match can verify ALEX. The shared step
     * deliberately keeps its safe behaviour for an unverifiable Home: sign out
     * through the app's own logout control (now proven through Appium) and sign
     * in as the expected account, rather than skipping the account check.</p>
     */
    // 8.8.1 (probe holder28 2026-12-19): the provider Home publishes the
    // provider-only tiles 'Appointment Book' and 'Search Patients'; the patient
    // Home publishes 'Book Appointment' / 'Repeat Prescriptions' instead.
    //
    // 8.8.1 (probes holder29/holder30 2026-12-19, screenshots 31638/31657 bytes):
    // after the Pre-Req 3 doctor login the provider Home WebView can stay on its
    // static shell - bare "Hi" greeting + bell/logout + bottom tabs, no dashboard
    // tiles at all - for as long as observed (4.5+ minutes); re-tapping the Home
    // tab, Settings/My Profile/More round trips, swipes and background/activate
    // did not surface the tiles. The signed-in provider session is still
    // verifiable: the My Profile tab loads and shows the account email, and the
    // provider account's email is the &DOCTOR_EMAIL& workbook value (resolved
    // per device, never a literal here). So the provider Home counts as shown
    // when the provider-only tiles are displayed OR when the My Profile tab
    // shows the doctor account email; the Home tab is re-selected before
    // returning so the caller's next step starts from the Home tab.
    private boolean isProviderHomeShown() {
        By providerTile = By.xpath("//android.widget.TextView[@text='Appointment Book' or @text='Search Patients']");
        if (findDisplayedWithin(providerTile, 3) != null) {
            return true;
        }
        // Re-select the Home tab once and poll a little longer before falling
        // back to the My Profile check.
        WebElement homeTab = findDisplayedWithin(By.xpath("//*[@resource-id='tab-button-home']"), 2);
        if (homeTab != null) {
            try {
                homeTab.click();
            } catch (RuntimeException ignored) {
                // The My Profile check below still runs.
            }
            if (findDisplayedWithin(providerTile, 6) != null) {
                return true;
            }
        }
        return isProviderAccountShownInMyProfile();
    }

    /**
     * Opens the My Profile tab (8.8.1 resource-id tab-button-account) and checks
     * whether it shows the doctor account email from the workbook. Always
     * returns to the Home tab (resource-id tab-button-home) before returning, so
     * the shared first step continues from Home in every outcome.
     */
    private boolean isProviderAccountShownInMyProfile() {
        String doctorEmail = TestDataUtil.getValue(resolveDeviceAccountKey("&DOCTOR_EMAIL&"));
        if (doctorEmail == null || doctorEmail.trim().isEmpty()) {
            System.out.println("[signin-skip] no provider account email is configured in the test data"
                    + " (&DOCTOR_EMAIL&); the provider session cannot be verified through My Profile");
            return false;
        }
        By myProfileTab = By.xpath("//*[@resource-id='tab-button-account']");
        WebElement profileTab = findDisplayedWithin(myProfileTab, 2);
        if (profileTab == null) {
            return false;
        }
        boolean provider = false;
        try {
            profileTab.click();
            By profileEmail = By.xpath("//*[@text=" + xpathLiteral(doctorEmail.trim()) + "]");
            provider = findDisplayedWithin(profileEmail, 15) != null;
            if (provider) {
                System.out.println("[signin-skip] the My Profile tab shows the provider account email"
                        + " from the workbook key &DOCTOR_EMAIL&");
            }
        } catch (RuntimeException profileCheckFailed) {
            System.out.println("[signin-skip] the My Profile tab could not be checked for the provider"
                    + " account: " + profileCheckFailed.getClass().getSimpleName());
            provider = false;
        }
        By homeTab = By.xpath("//*[@resource-id='tab-button-home']");
        WebElement home = findDisplayedWithin(homeTab, 3);
        if (home != null) {
            try {
                home.click();
            } catch (RuntimeException ignored) {
                // The caller's own Home verification reports a missing Home tab.
            }
            findDisplayedWithin(ANDROID_HOME_HEADING, 10);
        }
        return provider;
    }

    private boolean isExpectedAccountShown(String expectedAccountName, int seconds) {
        if (expectedAccountName == null || expectedAccountName.trim().isEmpty()) {
            System.out.println("[signin-skip] no expected account name is configured in the test data;"
                    + " the signed-in account cannot be verified");
            return false;
        }
        By greeting = By.xpath("//android.widget.TextView[contains(@text,"
                + xpathLiteral(expectedAccountName.trim()) + ")]");
        return findDisplayedWithin(greeting, seconds) != null;
    }

    // ------------------------------------------------------------------
    // MMH-881 shared fix 1 (21 Dec 2026): known starting state before every
    // @MOBILE scenario. Called from DemoScreenContainer's @Before("@MOBILE").
    // Reuses this class's existing state detection and recovery only
    // (classifyAppState, verifyMMHLoginScreen, ensureSignedInAsExpectedAccount,
    // isProviderHomeShown, isExpectedAccountShown, signOutThroughApp,
    // signInOnLoginScreen); there is no second copy of them.
    //  - @WEB scenarios (provider/web flows, incl. @WEB @MOBILE) and scenarios
    //    whose first Gherkin step is not a mobile start step (the chained
    //    continuation scenarios 'Given I am on Payment Options screen',
    //    'Given I am on Confirm Appointment screen', 'And I tap Pay Now...',
    //    and the provider-portal steps that start with 'As a ...') are left
    //    untouched.
    //  - 'Given I am on MMH Login screen' scenarios: the app is brought to the
    //    login screen from whatever state it is in (signed in, inner page,
    //    popup, exit prompt) through verifyMMHLoginScreen.
    //  - Message doctor-session scenarios (Pre-Req 4 rows, Pre-Req 5): popups
    //    and inner pages are cleared to Home and the provider session created
    //    by Pre-Req 3 is kept; the patient account is never forced over it.
    //  - every other 'Given I am on MMH Home screen' scenario: signed in as the
    //    expected patient account on the Home screen; a different signed-in
    //    account (e.g. the provider Home) is signed out and the patient signs
    //    in; an app already on Home as the expected patient is kept (no
    //    needless sign-out/OTP).
    // Log marker [scenario-start].
    // ------------------------------------------------------------------
    public void prepareScenarioStart(Scenario scenario) {
        String name = scenario == null ? "" : String.valueOf(scenario.getName());
        java.util.Collection<String> tags = scenario == null
                ? Collections.<String>emptySet() : scenario.getSourceTagNames();
        if (!(driver instanceof AndroidDriver)) {
            System.out.println("[scenario-start] " + name + ": non-Android driver - start reset skipped");
            return;
        }
        if (tags.contains("@WEB")) {
            System.out.println("[scenario-start] " + name + ": scenario tagged @WEB - mobile start reset skipped");
            return;
        }
        String firstStep = scenarioFirstStep(scenario);
        boolean startsOnLogin = firstStep.contains("I am on MMH Login screen");
        boolean startsOnHome = firstStep.contains("I am on MMH Home screen");
        if (!startsOnLogin && !startsOnHome) {
            System.out.println("[scenario-start] " + name + ": first step is not a mobile start step ('"
                    + firstStep + "') - app state left as is");
            return;
        }
        long startedAt = System.currentTimeMillis();
        if (startsOnLogin) {
            System.out.println("[scenario-start] " + name
                    + ": login-screen scenario - bringing the app to the login screen from the current state");
            boolean shown = verifyMMHLoginScreen();
            System.out.println("[scenario-start] " + name + ": login screen shown=" + shown
                    + " after " + elapsedSeconds(startedAt) + "s");
            return;
        }
        if (name.contains("Doctor Sending Message") && (name.contains("Pre-Req 4") || name.contains("Pre-Req 5"))) {
            ((AndroidDriver) driver).activateApp(MMH_APP);
            String state = classifyAppState();
            boolean providerKept = "home".equals(state) && isProviderHomeShown();
            System.out.println("[scenario-start] " + name + ": doctor-session scenario - cleared to state=" + state
                    + ", provider session kept=" + providerKept + " after " + elapsedSeconds(startedAt) + "s");
            return;
        }
        System.out.println("[scenario-start] " + name
                + ": patient scenario - ensuring the expected patient account on the Home screen");
        ensureSignedInAsExpectedAccount(
                TestDataUtil.getValue(resolveDeviceAccountKey("&EMAIL&")),
                TestDataUtil.getValue(resolveDeviceAccountKey("&PASSWORD&")),
                TestDataUtil.getValue("&HP_LOGIN_EXPECTED_ACCOUNT_NAME&"), false);
        System.out.println("[scenario-start] " + name + ": patient start state ready after "
                + elapsedSeconds(startedAt) + "s");
    }

    // First Gherkin step line of the scenario, read from its feature file
    // (scenario.getUri() + the scenario's line). Empty when it cannot be read.
    private String scenarioFirstStep(Scenario scenario) {
        if (scenario == null) {
            return "";
        }
        InputStream in = null;
        try {
            String uri = String.valueOf(scenario.getUri());
            if (uri.startsWith("classpath:")) {
                in = Thread.currentThread().getContextClassLoader()
                        .getResourceAsStream(uri.substring("classpath:".length()));
            } else {
                String path = uri.startsWith("file:") ? uri.substring("file:".length()) : uri;
                File file = new File(path);
                if (file.isFile()) {
                    in = new FileInputStream(file);
                }
            }
            if (in == null) {
                return "";
            }
            BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
            try {
                List<String> lines = new ArrayList<>();
                String line;
                while ((line = reader.readLine()) != null) {
                    lines.add(line);
                }
                int scenarioLine = Math.min(scenario.getLine(), lines.size());
                int header = -1;
                for (int i = 0; i < scenarioLine; i++) {
                    String t = lines.get(i).trim();
                    if (t.startsWith("Scenario:") || t.startsWith("Scenario Outline:")
                            || t.startsWith("Scenario Template:")) {
                        header = i;
                    }
                }
                if (header < 0) {
                    return "";
                }
                for (int i = header + 1; i < lines.size(); i++) {
                    String t = lines.get(i).trim();
                    if (t.isEmpty() || t.startsWith("#") || t.startsWith("@") || t.startsWith("|")) {
                        continue;
                    }
                    if (t.startsWith("Scenario") || t.startsWith("Examples") || t.startsWith("Feature")
                            || t.startsWith("Background")) {
                        continue;
                    }
                    return t;
                }
            } finally {
                reader.close();
            }
        } catch (Exception e) {
            System.out.println("[scenario-start] could not read the scenario's first step: " + e.getMessage());
        } finally {
            try {
                if (in != null) {
                    in.close();
                }
            } catch (Exception ignored) {
                // nothing left to close
            }
        }
        return "";
    }

    private By byTextFromKey(String dataKey) {
        String value = TestDataUtil.getValue(dataKey);
        return value == null || value.trim().isEmpty()
                ? null : By.xpath("//*[@text=" + xpathLiteral(value.trim()) + "]");
    }

    private By byButtonTextFromKey(String dataKey) {
        String value = TestDataUtil.getValue(dataKey);
        return value == null || value.trim().isEmpty()
                ? null : By.xpath("//android.widget.Button[@text=" + xpathLiteral(value.trim()) + "]");
    }

    private WebElement findDisplayedWithin(By locator, int seconds) {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(seconds))
                    .until(ignored -> driver.findElements(locator).stream()
                            .filter(LoginScreen.this::isShown)
                            .findFirst().orElse(null));
        } catch (TimeoutException notFound) {
            return null;
        }
    }

    private static String xpathLiteral(String value) {
        if (!value.contains("'")) {
            return "'" + value + "'";
        }
        if (!value.contains("\"")) {
            return "\"" + value + "\"";
        }
        return "concat('" + value.replace("'", "',\"'\",'") + "')";
    }

    private static long elapsedSeconds(long startedAt) {
        return (System.currentTimeMillis() - startedAt) / 1000;
    }

    public boolean verifyMMHLoginScreenForiOS() {
        waitForSecond(2);
        if (verifyElementWithoutWait(iconLogout)) {
            click(iconLogout);
            waitForElement(elmntLogoutPopup);
            click(btnYes);
        }
        waitForElement(logoMMH);
        return verifyElement(logoMMH);
    }

    private boolean isShown(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (RuntimeException notPresentOrStale) {
            return false;
        }
    }
}
