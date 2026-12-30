package Happy_Path_Patient_Mobile_App.screens;

import Happy_Path_Patient_Mobile_App.DemoScreenContainer;
import cap.common.BaseScreen;
import cap.utilities.TestDataUtil;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.appmanagement.ApplicationState;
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

import java.time.Duration;
import java.util.Collection;
import java.util.Collections;
import java.time.Instant;
import java.util.Locale;

public class LoginScreen extends BaseScreen {

    // ---------- Variables ----------

    // After SIGN IN the app either shows the email-verification (OTP) screen or
    // goes straight to Home. One bounded wait covers whichever appears first; a
    // fixed 30 s OTP-only wait is known too short on the remote emulators
    // (.local\android-test-tools\ha-hi0104-probe3), so this is the single,
    // longer bound for the either/or state.
    private static final int LOGIN_OUTCOME_WAIT_SECONDS = 120;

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
    // HealthIndicatorsScreen.MMH_APP).
    private static final String MMH_APP = "managemyhealth.co.nz";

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
    private static final int PATIENT_HOME_VERIFY_WAIT_SECONDS = 60;
    private static final int PATIENT_HOME_VERIFY_POLL_SECONDS = 2;

    private static Scenario scenarioContext;
    private static ScenarioStartTarget scenarioStartTarget;
    private static String lastEnsureOutcome = "";

    public LoginScreen(WebDriver driver) {
        super(driver);
    }

    // ---------- Elements ----------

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

    // 8.8.1 has no Patient Support link here; its help link leads to the Support page.
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Having trouble signing in?']")
    @iOSXCUITFindBy(accessibility = "Patient Support")
    protected WebElement patientSupportLink;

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

    // ---------- Locators ----------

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

    private static final By PATIENT_HOME_TILES = By.xpath("//android.widget.TextView[@text='Book Appointment']");
    private static final By PROVIDER_HOME_TILES =
            By.xpath("//android.widget.TextView[@text='Appointment Book' or @text='Search Patients']");

    // ------------------------------------------------------------------
    // HP-LOG-02.01 - Email OTP login of the OTP patient. ADDITIVE ONLY: the
    // shared sign-in path above is left byte-untouched (every other mobile case
    // depends on it). The two small blocks that mirror signInWithVerification
    // are duplicated deliberately, with a cross-reference at each block,
    // because extracting them would change that shared method's contract.
    // ------------------------------------------------------------------

    private static final By ANDROID_EMAIL_VERIFICATION_HEADING = By.xpath(
            "//android.widget.TextView[@text='Email verification' or @text='Verify your identity']");

    // The optional "Trust This Device" page/dialog. Its heading and buttons are
    // located by their visible text, case-insensitively, exactly like the web
    // portal's proven flow (Happy_Path_Patient_Web/pages/HomePage.java).
    private static final By ANDROID_TRUST_THIS_DEVICE_TEXT = By.xpath(
            "(//*[contains(translate(@text,'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'TRUST THIS DEVICE')"
                    + " or contains(translate(@content-desc,'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'TRUST THIS DEVICE')])[1]");

    private static final By HOME_TAB = By.xpath("//*[@resource-id='tab-button-home']");
    private static final By ACCOUNT_TAB = By.xpath("//*[@resource-id='tab-button-account']");
    private static final String strAnyTextLocator =
            "//*[@text=<<TEXT>>]";
    private static final String strContainsTextViewLocator =
            "//android.widget.TextView[contains(@text,<<TEXT>>)]";
    private static final String strTextOrDescriptionIgnoreCaseLocator =
            "(//*[contains(translate(@text,'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),<<TEXT>>)"
                    + " or contains(translate(@content-desc,'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),<<TEXT>>)])[1]";

    // ---------- Functions ----------

    public void openSignedOutPatientSupport() {
        waitForElement(btnSignIn);
        Assert.assertTrue(click(patientSupportLink), "Could not open Patient Support from the sign-in screen");
    }

    public boolean verifyMMHLoginScreen() {
        waitForSecond(2);
        // MMH-881 shared fix 4a (regression from fix 1): classify the current
        // state FIRST instead of waiting 30 s for the login logo on a signed-in
        // app. An app already on the sign-in screen returns through the fast
        // path; a signed-in app is signed out through the shared sign-out path
        // (job-app style direct sign-out or the confirmation dialog, with the
        // real visible texts logged).
        String state = classifyAppState();
        if ("sign-in".equals(state)) {
            waitForElement(logoMMH);
            return verifyElement(logoMMH);
        }
        // 8.8.1 shared sign-out path: taps the logout control once and handles
        // either the direct sign-in screen or the real confirmation control.
        DemoScreenContainer.appPopupHandler.signOutThroughAppToLoginScreen();
        waitForElement(logoMMH);
        return verifyElement(logoMMH);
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
    // Scenario-flow (22 Dec 2026): ONE start owner. The first Given calls
    // startScenario(target, ...); the @Before hook only records the scenario
    // (recordScenario). Rule 2 cleanup runs from @After through
    // cleanupAfterScenario(scenario). Both reuse the existing state detection,
    // popup and sign-in helpers above; there is no second copy of them.
    // ------------------------------------------------------------------
    public enum ScenarioStartTarget { LOGIN, PATIENT_HOME, PROVIDER_HOME, CONTINUES }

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

    // Scenario-flow (22 Dec 2026): keepProviderSession=false is used only by the
    // target-aware patient start (startPatientHomeTarget) for PATIENT_HOME
    // scenarios: a signed-in provider (doctor) Home is a DIFFERENT account there,
    // so it is signed out and the expected patient signs in. The public legacy
    // overloads keep keepProviderSession=true (e.g. the hidden AlexHealthRecordsScreen
    // re-sign-in path, which must not emit a [scenario-start] marker).
    private void ensureSignedInAsExpectedAccount(String email, String password, String expectedAccountName,
                                                boolean keepProviderSession) {
        long startedAt = System.currentTimeMillis();
        if (!(driver instanceof AndroidDriver)) {
            // iOS keeps today's behavior: sign out when signed in, then sign in.
            verifyMMHLoginScreenForiOS();
            signInOnLoginScreen(email, password);
            lastEnsureOutcome = "signed-in-ios";
            return;
        }
        ((AndroidDriver) driver).activateApp(MMH_APP);
        String state = classifyAppState();
        if ("sign-in".equals(state)) {
            System.out.println("[signin-skip] the app is signed out (detected after "
                    + elapsedSeconds(startedAt) + "s); signing in exactly as before");
            signInOnLoginScreen(email, password);
            lastEnsureOutcome = "signed-in";
            return;
        }
        if ("home".equals(state)
                && isExpectedAccountShown(expectedAccountName, SIGNIN_SKIP_GREETING_WAIT_SECONDS)) {
            System.out.println("[signin-skip] SKIPPED the sign-in: the app is already signed in as the"
                    + " expected account, verified through the Home greeting after "
                    + elapsedSeconds(startedAt) + "s; no credentials entered, no OTP requested");
            lastEnsureOutcome = "already-signed-in";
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
                lastEnsureOutcome = "provider-kept";
                return;
            }
            // Not a [scenario-start] marker: the single start marker is emitted by startScenario.
            System.out.println("[patient-target] the app is signed in on the provider (doctor) Home but this"
                    + " scenario expects the patient account; signing out and signing in as the expected patient"
                    + " (after " + elapsedSeconds(startedAt) + "s)");
            signOutThroughApp();
            signInOnLoginScreen(email, password);
            lastEnsureOutcome = "signed-in-after-provider";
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
            lastEnsureOutcome = "signed-in";
            return;
        }
        String recoveryOutcome = "home".equals(state)
                ? "signed-in-after-unverified-home" : "signed-in-after-unknown";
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
        lastEnsureOutcome = recoveryOutcome;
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
        // MMH-881 shared fix 4a: one shared sign-out path (direct login screen
        // or real confirmation control; visible texts logged).
        DemoScreenContainer.appPopupHandler.signOutThroughAppToLoginScreen();
        waitForElement(logoMMH);
    }

    /**
     * Classifies the app's screen with a bounded back-navigation recovery: a
     * few back presses (declining the app's own exit prompt when it appears)
     * bring an inner page to either the sign-in screen or Home. Mirrors the
     * recovery shape HealthIndicatorsScreen.verifySignedInHome uses.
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
    // MMH-881 shared fix 3: both modals and the exit prompt are dismissed by
    // the single shared AppPopupHandler (previously private copies here).
    // ------------------------------------------------------------------
    private String classifyAppState() {
        long deadline = System.currentTimeMillis() + SIGNIN_SKIP_STATE_BUDGET_SECONDS * 1000L;
        long nextBackAt = System.currentTimeMillis() + SIGNIN_SKIP_SETTLE_SECONDS * 1000L;
        int modalsDismissed = 0;
        while (System.currentTimeMillis() < deadline) {
            // MMH-881 fix 4c: an Android ANR dialog ('ManageMyHealth isn't
            // responding' with Close app / Wait) can cover the login/Home page
            // on a slow device; dismiss it with Wait before classifying.
            if (DemoScreenContainer.appPopupHandler.dismissAnrDialogIfShown()) {
                continue;
            }
            if (DemoScreenContainer.appPopupHandler.dismissExitPromptIfShown()) {
                continue;
            }
            if (modalsDismissed < AppPopupHandler.MAX_MODAL_DISMISSALS_PER_RECOVERY
                    && DemoScreenContainer.appPopupHandler.dismissBlockingAppModal()) {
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
        try {
            return driver.findElements(ANDROID_ANY_TEXT).stream()
                    .anyMatch(LoginScreen.this::isShown);
        } catch (org.openqa.selenium.WebDriverException transientRootTimeout) {
            // MMH-881 fix 4c: a transient root AccessibilityNodeInfo timeout on
            // a busy device is treated as "no content yet"; the bounded
            // classification loop retries.
            if (transientRootTimeout.getMessage() != null
                    && (transientRootTimeout.getMessage().contains("root AccessibilityNodeInfo")
                    || transientRootTimeout.getMessage().contains("waiting for the root"))) {
                System.out.println("[app-popup] transient root AccessibilityNodeInfo timeout while reading the page content - retrying within the state budget");
                return false;
            }
            throw transientRootTimeout;
        }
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
        if (findDisplayedWithin(PROVIDER_HOME_TILES, 3) != null) {
            return true;
        }
        // Re-select the Home tab once and poll a little longer before falling
        // back to the My Profile check.
        WebElement homeTab = findDisplayedWithin(HOME_TAB, 2);
        if (homeTab != null) {
            try {
                homeTab.click();
            } catch (RuntimeException ignored) {
                // The My Profile check below still runs.
            }
            if (findDisplayedWithin(PROVIDER_HOME_TILES, 6) != null) {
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
        By myProfileTab = ACCOUNT_TAB;
        WebElement profileTab = findDisplayedWithin(myProfileTab, 2);
        if (profileTab == null) {
            return false;
        }
        boolean provider = false;
        try {
            profileTab.click();
            By profileEmail = By.xpath(strAnyTextLocator.replace("<<TEXT>>", xpathLiteral(doctorEmail.trim())));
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
        By homeTab = HOME_TAB;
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
        By greeting = By.xpath(strContainsTextViewLocator.replace("<<TEXT>>", xpathLiteral(expectedAccountName.trim())));
        return findDisplayedWithin(greeting, seconds) != null;
    }

    // ------------------------------------------------------------------
    // Scenario-flow (22 Dec 2026): one start owner, called from the first
    // Given step. The @Before hook only records the scenario (recordScenario)
    // and does no navigation or sign-in.
    //  - LOGIN: bring the app to the sign-in screen (verifyMMHLoginScreen).
    //  - PATIENT_HOME: ensure the expected patient account on Home with
    //    keepProviderSession=false; a retained provider session is rejected.
    //    If a recovery/sign-in ran, verify the target once more; failure is
    //    reported as SETUP FAILED with visible texts (the @After hook takes
    //    the screenshot).
    //  - PROVIDER_HOME: positively verify provider Home; if absent/uncertain
    //    fail SETUP FAILED; never sign in or fall back to the patient.
    //  - CONTINUES: log/record only; leave the app state as is.
    // Log markers: [scenario-hook] (recordScenario), [scenario-start]
    // (startScenario, one line per scenario, epoch-ms beginAt/at), and
    // [scenario-cleanup] (cleanupAfterScenario).
    // ------------------------------------------------------------------

    /** @Before records only: clears the per-scenario target and logs the hook marker. No navigation/sign-in. */
    public void recordScenario(Scenario scenario) {
        scenarioContext = scenario;
        scenarioStartTarget = null;
        lastEnsureOutcome = "";
        String name = scenario == null ? "" : String.valueOf(scenario.getName());
        System.out.println("[scenario-hook] " + name + ": recorded; start work is owned by the first Given at=" + System.currentTimeMillis());
    }

    /** Shared start for the default patient account keys (per-device EMAIL/PASSWORD resolved, expected-name key unchanged). */
    public void startScenario(ScenarioStartTarget target) {
        startScenario(target, resolveDeviceAccountKey("&EMAIL&"), resolveDeviceAccountKey("&PASSWORD&"),
                "&HP_LOGIN_EXPECTED_ACCOUNT_NAME&");
    }

    /** Shared start with explicit workbook key names (used by the ALEX health-records first step; keys are never values). */
    public void startScenario(ScenarioStartTarget target, String emailKey, String passwordKey, String expectedAccountNameKey) {
        String name = scenarioContext == null ? "" : String.valueOf(scenarioContext.getName());
        if (target == ScenarioStartTarget.CONTINUES) {
            if (scenarioStartTarget == ScenarioStartTarget.CONTINUES) {
                return; // a continuation's second step may also call this; log/record only once
            }
            scenarioStartTarget = ScenarioStartTarget.CONTINUES;
            long now = System.currentTimeMillis();
            System.out.println("[scenario-start] " + name + ": target=CONTINUES outcome=state-left-as-is work=0 after=0s beginAt="
                    + now + " at=" + now);
            return;
        }
        scenarioStartTarget = target;
        long begin = System.currentTimeMillis();
        String outcome;
        try {
            if (!(driver instanceof AndroidDriver)) {
                throw new IllegalStateException("non-Android driver cannot start target " + target);
            }
            if (target == ScenarioStartTarget.LOGIN) {
                if (!verifyMMHLoginScreen()) {
                    throw new AssertionError("SETUP FAILED: login screen is not shown after bringing the app to the login screen");
                }
                outcome = "login-screen-shown";
            } else if (target == ScenarioStartTarget.PROVIDER_HOME) {
                outcome = startProviderHomeTarget();
            } else if (target == ScenarioStartTarget.PATIENT_HOME) {
                outcome = startPatientHomeTarget(emailKey, passwordKey, expectedAccountNameKey);
            } else {
                throw new IllegalStateException("unsupported start target " + target);
            }
        } catch (RuntimeException | AssertionError failed) {
            String visible = "";
            try {
                visible = DemoScreenContainer.appPopupHandler.visibleTextSummaryCapped(1200);
            } catch (RuntimeException ignored) {
                // best-effort diagnostics only
            }
            System.out.println("[scenario-start] " + name + ": target=" + target + " outcome=SETUP_FAILED work=1 after="
                    + elapsedSeconds(begin) + "s beginAt=" + begin + " at=" + System.currentTimeMillis()
                    + " error=" + failed.getClass().getSimpleName() + ": " + failed.getMessage()
                    + " visible=\"" + visible + "\"");
            if (failed instanceof AssertionError) {
                throw (AssertionError) failed;
            }
            throw new AssertionError("SETUP FAILED: " + target + " start: " + failed.getMessage(), failed);
        }
        System.out.println("[scenario-start] " + name + ": target=" + target + " outcome=" + outcome + " work=1 after="
                + elapsedSeconds(begin) + "s beginAt=" + begin + " at=" + System.currentTimeMillis());
    }

    /** PROVIDER_HOME: explicit provider entry; fails SETUP FAILED when the provider session is absent or uncertain. */
    private String startProviderHomeTarget() {
        ((AndroidDriver) driver).activateApp(MMH_APP);
        String state = classifyAppState();
        if ("sign-in".equals(state)) {
            System.out.println("[provider-home] the app is signed out; signing the doctor in");
            String outcome = signInProvider();
            return "provider-home-still-blank".equals(outcome) ? signInProviderAgainForHomeTiles() : outcome;
        }
        boolean providerHome = "home".equals(state) && isProviderHomeShown();
        if (!providerHome) {
            throw new AssertionError("SETUP FAILED: provider Home is not shown; state=" + state
                    + ", providerHome=false; the provider session is absent or uncertain and the patient account is never substituted");
        }
        if (findDisplayedWithin(PROVIDER_HOME_TILES, 3) != null) {
            return "provider-home-verified";
        }
        return signInProviderAgainForHomeTiles();
    }

    /**
     * After the doctor login, Home can stay blank (only "Hi" and the bottom tabs).
     * Refreshing never brought the tiles back; signing out and in again does, so it
     * is done once. A Home that stays blank is left for the scenario's own step to report.
     */
    private String signInProviderAgainForHomeTiles() {
        System.out.println("[provider-home] signed in, but Home shows no tiles; signing out and in again once");
        signOutThroughApp();
        return signInProvider();
    }

    private String signInProvider() {
        enterUserName(TestDataUtil.getValue(resolveDeviceAccountKey("&DOCTOR_EMAIL&")));
        enterPassword(TestDataUtil.getValue(resolveDeviceAccountKey("&DOCTOR_PASSWORD&")));
        tapProviderSignIn();
        DemoScreenContainer.appPopupHandler.dismissConfirmPopUpIfShown();
        boolean tilesShown = findDisplayedWithin(PROVIDER_HOME_TILES, 60) != null;
        System.out.println("[provider-home] tiles shown after signing in: " + tilesShown);
        return tilesShown ? "provider-home-after-sign-in" : "provider-home-still-blank";
    }

    /** PATIENT_HOME: ensure the expected patient account with keepProviderSession=false, then verify the target again after recovery. */
    private String startPatientHomeTarget(String emailKey, String passwordKey, String expectedAccountNameKey) {
        String email = TestDataUtil.getValue(emailKey);
        String password = TestDataUtil.getValue(passwordKey);
        String expectedAccountName = TestDataUtil.getValue(expectedAccountNameKey);
        String outcome = signInPatient(email, password, expectedAccountName);
        if (findDisplayedWithin(PATIENT_HOME_TILES, 30) == null) {
            // Same MMH fault as on the doctor's Home (see signInProviderAgainForHomeTiles): only "Hi" and the tabs.
            System.out.println("[patient-home] signed in, but Home shows no tiles; signing out and in again once");
            signOutThroughApp();
            outcome = signInPatient(email, password, expectedAccountName) + "+again-for-tiles";
        }
        return outcome;
    }

    private String signInPatient(String email, String password, String expectedAccountName) {
        ensureSignedInAsExpectedAccount(email, password, expectedAccountName, false);
        String outcome = lastEnsureOutcome;
        if ("already-signed-in".equals(outcome)) {
            return outcome; // Home + expected greeting already verified inside ensure
        }
        // A recovery/sign-in ran: check the target once more; still wrong => SETUP FAILED.
        verifyPatientHomeAfterRecovery();
        return outcome + "+home-verified";
    }

    private void verifyPatientHomeAfterRecovery() {
        long deadline = System.currentTimeMillis() + PATIENT_HOME_VERIFY_WAIT_SECONDS * 1000L;
        while (System.currentTimeMillis() < deadline) {
            if (DemoScreenContainer.appPopupHandler.dismissAnrDialogIfShown()) {
                continue;
            }
            if (DemoScreenContainer.appPopupHandler.isConfirmPopUpShown()) {
                DemoScreenContainer.appPopupHandler.dismissConfirmPopUpIfShown();
            }
            if (DemoScreenContainer.appPopupHandler.dismissExitPromptIfShown()) {
                continue;
            }
            if (DemoScreenContainer.appPopupHandler.dismissBlockingAppModal()) {
                continue;
            }
            boolean heading = findDisplayedWithin(ANDROID_HOME_HEADING, 2) != null;
            if (heading && findDisplayedWithin(ANDROID_HOME_TAB, 2) != null) {
                if (findDisplayedWithin(PROVIDER_HOME_TILES, 3) != null) {
                    throw new AssertionError("SETUP FAILED: the provider Home is shown after signing in for a patient scenario; refusing to run the patient scenario on the provider account");
                }
                return;
            }
            waitForSecond(PATIENT_HOME_VERIFY_POLL_SECONDS);
        }
        throw new AssertionError("SETUP FAILED: patient Home is not shown after the sign-in recovery");
    }

    /**
     * Rule 2 cleanup, called from DemoScreenContainer @After after the result has been recorded and the screenshot taken.
     * Runs only for an independent PATIENT_HOME scenario: closes known popups, then returns to Home in the same session
     * using the existing classifyAppState loop. Never signs in or out, never throws, never changes the scenario result.
     */
    public void cleanupAfterScenario(Scenario scenario) {
        long startedAt = System.currentTimeMillis();
        String name = scenario == null ? "" : String.valueOf(scenario.getName());
        try {
            if (!(driver instanceof AndroidDriver)) {
                logCleanupSkipped(name, "non-android", startedAt);
                return;
            }
            Collection<String> tags = scenario == null ? Collections.<String>emptySet() : scenario.getSourceTagNames();
            if (tags.contains("@WEB")) {
                logCleanupSkipped(name, "@WEB scenario", startedAt);
                return;
            }
            if (tags.contains("@KEEP_SCREEN")) {
                logCleanupSkipped(name, "@KEEP_SCREEN (next scenario continues from this screen)", startedAt);
                return;
            }
            ScenarioStartTarget target = scenarioStartTarget;
            if (target == null) {
                logCleanupSkipped(name, "no start owner recorded (continuation/web/provider-web; state left as is)", startedAt);
                return;
            }
            if (target == ScenarioStartTarget.LOGIN) {
                logCleanupSkipped(name, "login scenario", startedAt);
                return;
            }
            if (target == ScenarioStartTarget.PROVIDER_HOME) {
                logCleanupSkipped(name, "provider/doctor chain", startedAt);
                return;
            }
            if (target == ScenarioStartTarget.CONTINUES) {
                logCleanupSkipped(name, "dependent continuation half", startedAt);
                return;
            }
            // target == PATIENT_HOME: independent patient scenario.
            AndroidDriver android = (AndroidDriver) driver;
            ApplicationState appState = null;
            try {
                appState = android.queryAppState(MMH_APP);
            } catch (RuntimeException ignored) {
                // best effort; the popup/back loop below still runs
            }
            if (appState != null && appState.toString().contains("NOT_RUNNING")) {
                logCleanup(name, "skipped-app-not-running", startedAt, System.currentTimeMillis());
                return;
            }
            if (appState != null && appState.toString().contains("BACKGROUND")) {
                System.out.println("[scenario-cleanup] " + name + ": app is in the background (" + appState
                        + ") - bringing it to the foreground before returning to Home");
                try {
                    android.activateApp(MMH_APP);
                    waitForSecond(2);
                } catch (RuntimeException ignored) {
                    // the popup/back loop reports what it can reach
                }
            }
            // 1. close popups (reuse the shared AppPopupHandler; a popup problem is logged separately)
            try {
                if (DemoScreenContainer.appPopupHandler.dismissAnrDialogIfShown()) {
                    System.out.println("[scenario-cleanup] " + name + ": closed the Android ANR dialog");
                }
                if (DemoScreenContainer.appPopupHandler.isConfirmPopUpShown()) {
                    DemoScreenContainer.appPopupHandler.dismissConfirmPopUpIfShown();
                    System.out.println("[scenario-cleanup] " + name + ": closed the Confirm! popup");
                }
                if (DemoScreenContainer.appPopupHandler.dismissExitPromptIfShown()) {
                    System.out.println("[scenario-cleanup] " + name + ": closed the exit prompt");
                }
                if (DemoScreenContainer.appPopupHandler.dismissBlockingAppModal()) {
                    System.out.println("[scenario-cleanup] " + name + ": closed a blocking app modal");
                }
            } catch (RuntimeException popupProblem) {
                System.out.println("[scenario-cleanup] " + name + ": popup close problem ("
                        + popupProblem.getClass().getSimpleName() + "): " + popupProblem.getMessage());
            }
            if (DemoScreenContainer.appPopupHandler.isLoginScreenShown()) {
                System.out.println("[scenario-cleanup] " + name
                        + ": the app is on the sign-in screen - cleanup leaves it signed out (no sign-in during cleanup)");
                logCleanup(name, "sign-in-screen-left-as-is", startedAt, System.currentTimeMillis());
                return;
            }
            // 2. return to Home with the shared bounded back-navigation + popup handling (same loop as Rule 1)
            String state = classifyAppState();
            long now = System.currentTimeMillis();
            if ("home".equals(state)) {
                logCleanup(name, "home", startedAt, now);
            } else if ("sign-in".equals(state)) {
                System.out.println("[scenario-cleanup] " + name
                        + ": the app reached the sign-in screen while returning to Home - cleanup leaves it signed out (no sign-in during cleanup)");
                logCleanup(name, "sign-in-screen-left-as-is", startedAt, now);
            } else {
                System.out.println("[scenario-cleanup] " + name
                        + ": cleanup could not return to Home (state=" + state
                        + "); the next scenario's start check must recover; visible texts: "
                        + DemoScreenContainer.appPopupHandler.visibleTextSummaryCapped(1200));
                logCleanup(name, "not-home", startedAt, now);
            }
        } catch (RuntimeException | AssertionError cleanupProblem) {
            System.out.println("[scenario-cleanup] " + name + ": problem ("
                    + cleanupProblem.getClass().getSimpleName() + "): " + cleanupProblem.getMessage()
                    + " at=" + System.currentTimeMillis());
            // never rethrow: cleanup is reported separately and never changes the scenario result
        }
    }

    private void logCleanupSkipped(String name, String reason, long startedAt) {
        long now = System.currentTimeMillis();
        System.out.println("[scenario-cleanup] " + name + ": target="
                + (scenarioStartTarget == null ? "none" : scenarioStartTarget)
                + " outcome=skipped reason=" + reason + " after=" + elapsedSeconds(startedAt)
                + "s beginAt=" + startedAt + " at=" + now);
    }

    private void logCleanup(String name, String outcome, long startedAt, long at) {
        System.out.println("[scenario-cleanup] " + name + ": target="
                + (scenarioStartTarget == null ? "none" : scenarioStartTarget)
                + " outcome=" + outcome + " after=" + elapsedSeconds(startedAt)
                + "s beginAt=" + startedAt + " at=" + at);
    }

    private WebElement findDisplayedWithin(By locator, int seconds) {
        // Single implementation lives in the shared popup handler.
        return DemoScreenContainer.appPopupHandler.findDisplayedWithin(locator, seconds);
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

    /**
     * Taps SIGN IN for the email-OTP patient and returns the moment the tap was
     * issued, so the caller can read only an OTP email that arrived after it.
     *
     * <p>Waits for whichever comes first - the email-verification screen or a
     * signed-in Home marker - with the same 120 s bound as
     * {@link #signInWithVerification(String)} (see the LOGIN_OUTCOME_WAIT_SECONDS
     * comment above). It deliberately does NOT decide whether the verification
     * screen appeared: the caller asserts that, so a straight-to-Home outcome
     * fails with the case's own message instead of silently passing.</p>
     */
    public Instant tapSignInForEmailVerification() {
        WebElement signIn = waitForElementClickable(btnSignIn);
        Instant triggeredAt = Instant.now();
        signIn.click();
        // Same either/or shape and bound as signInWithVerification (f169: the OTP
        // screen can render ~90 s after the tap on the remote emulators).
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
                    + "s of tapping SIGN IN for the email-OTP patient", neitherAppeared);
        }
        return triggeredAt;
    }

    /**
     * Whether the Two-Step Verification EMAIL screen is shown right now. A short
     * bounded check (not the 30 s field wait) so a straight-to-Home outcome is
     * reported immediately after the post-SIGN-IN wait has settled.
     */
    public boolean verifyEmailVerificationScreenShown() {
        return findDisplayedWithin(ANDROID_EMAIL_VERIFICATION_HEADING, 3) != null;
    }

    /**
     * Enters the six digits of the freshly emailed code into the six
     * single-digit boxes and submits (the last digit can auto-submit; otherwise
     * VERIFY &amp; CONTINUE is tapped). The entry/submit block is the same one
     * {@link #signInWithVerification(String)} runs (LoginScreen.java, OTP entry
     * section) and is duplicated here on purpose - see the section comment.
     */
    public void enterVerificationCodeAndContinue(String code) {
        if (code == null || !code.trim().matches("[0-9]{6}")) {
            throw new IllegalArgumentException(
                    "The fresh email OTP must be exactly six digits before it can be entered");
        }
        String otp = code.trim();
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
            // The last digit can submit the OTP automatically; otherwise VERIFY &
            // CONTINUE appears. Same 60 s wait as the shared sign-in path.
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

    /**
     * Answers the optional "Trust This Device" prompt with the given choice,
     * located by its visible text (case-insensitive). Never taps anything else:
     * if the dialog is shown but no control carries the expected answer text,
     * it fails loudly instead of guessing.
     *
     * <p>Waits up to {@code seconds} for EITHER the prompt OR the Home markers.
     * When Home shows first, one short re-check catches a prompt that renders
     * just after Home (the web portal needed that safeguard). Returns
     * {@code true} when the prompt was answered, {@code false} when it was never
     * asked. After answering it waits for Home again and fails loudly if the app
     * does not continue.</p>
     */
    public boolean answerTrustThisDeviceIfAsked(String answerText, int seconds) {
        if (answerText == null || answerText.trim().isEmpty()) {
            throw new IllegalArgumentException("The Trust This Device answer text is required");
        }
        String answer = answerText.trim();
        if (answer.equalsIgnoreCase("TRUST THIS DEVICE")) {
            throw new IllegalStateException(
                    "This scenario must never answer 'Trust this device'; it keeps the account un-trusted");
        }
        By answerControl = By.xpath(strTextOrDescriptionIgnoreCaseLocator.replace("<<TEXT>>", xpathLiteral(answer.toUpperCase(Locale.ROOT))));

        long deadline = System.currentTimeMillis() + seconds * 1000L;
        while (System.currentTimeMillis() < deadline) {
            if (findDisplayedWithin(ANDROID_TRUST_THIS_DEVICE_TEXT, 1) != null) {
                return answerTrustDialog(answerControl, answer);
            }
            if (findDisplayedWithin(ANDROID_HOME_HEADING, 1) != null
                    && findDisplayedWithin(ANDROID_HOME_TAB, 1) != null) {
                // Home is already up: one short re-check so a prompt rendering
                // immediately after Home is still answered.
                if (findDisplayedWithin(ANDROID_TRUST_THIS_DEVICE_TEXT, 3) != null) {
                    return answerTrustDialog(answerControl, answer);
                }
                System.out.println("[HP-LOG-02.01] Trust This Device was not asked; Home is shown");
                return false;
            }
            waitForSecond(1);
        }
        System.out.println("[HP-LOG-02.01] Trust This Device was not asked within " + seconds
                + "s; continuing (the mission says 'if asked')");
        return false;
    }

    private boolean answerTrustDialog(By answerControl, String answer) {
        WebElement button = findDisplayedWithin(answerControl, 15);
        if (button == null) {
            throw new IllegalStateException("The Trust This Device prompt is shown but no control with the text '"
                    + answer + "' was found; refusing to tap any other choice");
        }
        waitForSecond(2);
        button.click();
        System.out.println("[HP-LOG-02.01] Trust This Device :: " + answer);
        if (!verifySignedInHomeMarkersShown(60)) {
            throw new IllegalStateException("The app did not reach the Home screen within 60s"
                    + " after answering Trust This Device with '" + answer + "'");
        }
        return true;
    }

    /**
     * Whether the signed-in Home markers (the Home heading and the 'home Home'
     * tab, the same strings HomeScreen.verifyMMHHomeScreen uses) are shown,
     * polled within the given bound.
     */
    public boolean verifySignedInHomeMarkersShown(int seconds) {
        long deadline = System.currentTimeMillis() + seconds * 1000L;
        while (System.currentTimeMillis() < deadline) {
            if (findDisplayedWithin(ANDROID_HOME_HEADING, 1) != null
                    && findDisplayedWithin(ANDROID_HOME_TAB, 1) != null) {
                return true;
            }
            waitForSecond(1);
        }
        return false;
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
        // Single implementation lives in the shared popup handler.
        return DemoScreenContainer.appPopupHandler.isShown(element);
    }
}
