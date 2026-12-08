package Happy_Path_Patient_Mobile_App.screens;

import cap.common.BaseScreen;
import cap.utilities.TestDataUtil;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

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


    @AndroidFindBy(xpath = "//android.widget.Button[@text='YES']")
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

    private static final By ANDROID_VERIFY_BUTTON =
            By.xpath("//android.widget.Button[@text='VERIFY & CONTINUE']");
    private static final By ANDROID_VERIFICATION_COMPLETE = By.xpath(
            "//*[@text='home Home' or @text='log out outline' or @text='Confirm!']");

    public void tapSignIn() {
        signInWithVerification("OTP");
    }

    public void tapProviderSignIn() {
        signInWithVerification("PROVIDER_OTP");
    }

    private void signInWithVerification(String otpKey) {
        waitForElementClickable(btnSignIn).click();
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOf(HeadingTwoStepVerification),
                ExpectedConditions.visibilityOf(iconLogout)));
        if (!verifyElementWithoutWait(HeadingTwoStepVerification)) {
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
}
