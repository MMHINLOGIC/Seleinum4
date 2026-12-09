package Happy_Path_Patient_Mobile_App.screens;

import cap.common.BaseScreen;
import cap.utilities.TestDataUtil;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.Locale;

public class LoginScreen extends BaseScreen {

    public LoginScreen(WebDriver driver) {
        super(driver);
    }

    @AndroidFindBy(xpath = "//android.widget.Image[@text='loginLogo']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name=\"main\"]/XCUIElementTypeOther[1]/XCUIElementTypeImage")
    protected WebElement logoMMH;


    @AndroidFindBy(xpath = "//android.widget.Button[@text='log out outline']")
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

    @AndroidFindBy(xpath = "//android.widget.Button[@text='log out outline']")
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
    private static final By ANDROID_VERIFICATION_COMPLETE = By.xpath(
            "//*[@text='home Home' or @text='log out outline' or @text='Confirm!']");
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
