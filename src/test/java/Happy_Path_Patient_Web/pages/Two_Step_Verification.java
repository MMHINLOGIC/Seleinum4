package Happy_Path_Patient_Web.pages;

import cap.common.BasePage;
import cap.utilities.AuthenticatorApp;
import cap.utilities.EmailOtp;
import cap.utilities.TestDataUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Two-step verification at login (Email OTP / Authenticator App), Trust This Device, and the Profile > Security
 * settings (trusted devices, verification method). Covers HP-LOG-02.02, 06.01, 06.03, 06.04, 07.01, 07.02.
 *
 * The sign-in here does not use the login-page step, because that step clears cookies and storage and would
 * remove the trusted-device cookie that HP-LOG-06.01 / 06.04 check.
 *
 * NOT VERIFIED LIVE: the Security settings page (trusted device list, Revoke, verification method switch) is not
 * used anywhere else in the framework; its locators are text based and need a check on the first run.
 */
public class Two_Step_Verification extends BasePage {

    public Two_Step_Verification(WebDriver driver) {
        super(driver);
    }

    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";
    protected String txtEmail = "//input[@placeholder='Email Address' or @placeholder='Email address']";
    protected String txtPassword = "//input[@placeholder='Password']";
    protected String btnSignIn = "//span[text()='Sign in']";
    protected String elmntEmailOtpPage = "//h4[contains(text(),'Two-Step Verification')]";
    protected String elmntAuthenticatorOtpPage = "//h4[contains(text(),'Authenticator app verification')]";
    protected String elmntAnyOtpPage = "//h4[contains(text(),'Two-Step Verification') or contains(text(),'Authenticator app verification')]";
    protected String txtEmailOtp = "//input[@placeholder='Enter verification code']";
    protected String txtAuthenticatorOtp = "//input[@placeholder='Enter authenticator app code']";
    protected String btnVerifyAndContinue = "//span[contains(text(),'VERIFY & CONTINUE')]";
    protected String elmntTrustThisDevice = "//h4[contains(text(),'Trust This Device?')]";
    /* Case-insensitive button text, e.g. TRUST THIS DEVICE / ASK FOR A CODE EVERY TIME. */
    protected String btnByText = "//*[self::button or self::span or self::a][translate(normalize-space(.),'" + LOWER + "','" + UPPER + "')='<<REPLACEMENT>>']";
    protected String elmntDashboardMenu = "//span[contains(text(),'Dashboard')]";
    protected String btnHeaderProfile = "//button[contains(@class,'mobile-sm-profile-icon')][normalize-space()='Profile'] | //button[@mattooltip='Profile']";
    protected String elmntProfileMenuItem = "//div[contains(@class,'mat-mdc-menu-panel')]//*[self::span or self::a or self::button or self::div][normalize-space()='<<REPLACEMENT>>']";
    protected String btnSignOut = "(//div[contains(text(),'Sign out')])[1]";
    protected String elmntSecurityHeading = "//*[self::h1 or self::h2 or self::h3 or self::h4][contains(normalize-space(),'Security') or contains(normalize-space(),'Two-Step Verification')]";
    protected String elmntTrustedDevicesSection = "//*[self::h2 or self::h3 or self::h4 or self::h5 or self::span or self::div or self::a][normalize-space()='Trusted Devices' or normalize-space()='Trusted devices']";
    /* Row of the current browser in the trusted device list. */
    protected String elmntCurrentDeviceRow = "//*[self::tr or self::mat-card or self::li or contains(@class,'device')][.//*[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'this device') or contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'current device')]][.//*[self::button or self::a][contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'revoke')]]";
    protected String btnRevokeInRow = ".//*[self::button or self::a][contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'revoke')]";
    protected String btnDialogConfirm = "//mat-dialog-container//button[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'revoke') or contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'yes') or contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'confirm')]";
    /* Verification method choice on the Security page, e.g. 'Email' or 'Authenticator App'. */
    protected String elmntMethodOption = "//*[self::mat-radio-button or self::button or self::a or self::label][contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'<<REPLACEMENT>>')]";
    protected String btnSave = "//button[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'save') or contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'confirm') or contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'verify')]";
    protected String txtSetupCode = "//input[contains(@placeholder,'code') or contains(@placeholder,'Code')]";

    /* OTP type used at the last sign-in: EMAIL or AUTHENTICATOR. */
    private String strLastOtpType = "";

    /**
     * Clicks Sign in, completes the verification page (Email OTP or Authenticator App), answers Trust This Device
     * with the given button (TRUST THIS DEVICE or ASK FOR A CODE EVERY TIME) and waits for the Dashboard.
     */
    public boolean signInWithVerification(String strTrustChoice) {
        Instant otpRequestedAfter = Instant.now();
        clickSignIn();
        if (!waitForElementToAppear(driver, By.xpath(elmntAnyOtpPage), 45)) {
            System.out.println(">>> No verification page shown after Sign in");
            // LIVE-OBSERVED (12 Dec 2026 run): the Authenticator patient went straight to the Dashboard because a
            // trusted device was left from an earlier run (a revoke step had failed). Revoke it once and sign in again.
            if (!revokeLeftoverTrustAndSignInAgain()) {
                return false;
            }
            otpRequestedAfter = Instant.now();
            clickSignIn();
            if (!waitForElementToAppear(driver, By.xpath(elmntAnyOtpPage), 45)) {
                System.out.println(">>> Still no verification page after revoking the leftover trusted device");
                return false;
            }
        }
        enterVerificationCode(otpRequestedAfter);
        answerTrustThisDevice(strTrustChoice);
        return waitForDashboard();
    }

    /* Credentials last typed on the login page, reused when a leftover trusted device has to be revoked. */
    private String strLastEmail = "";
    private String strLastPassword = "";

    /** Dashboard reached without a code: revokes this browser's trusted device, signs out and re-enters credentials. */
    private boolean revokeLeftoverTrustAndSignInAgain() {
        if (strLastEmail.isEmpty() || !waitForDashboard()) {
            return false;
        }
        try {
            System.out.println(">>> Signed in without a code: revoking the leftover trusted device of this browser");
            boolean blRevoked = openSecuritySettings() && revokeCurrentTrustedDevice();
            signOut();
            return blRevoked && enterCredentials(strLastEmail, strLastPassword);
        } catch (RuntimeException e) {
            System.out.println(">>> Leftover trusted device could not be revoked :: " + e.getMessage());
            return false;
        }
    }

    /** Signs in with the given credentials on the login page already shown (cookies kept). */
    public boolean enterCredentials(String strEmail, String strPassword) {
        strLastEmail = strEmail;
        strLastPassword = strPassword;
        if (!waitForElementToAppear(driver, By.xpath(txtEmail), 30)) {
            // Sign out can land on the public home page: open the login page without clearing cookies.
            driver.get(TestDataUtil.getValue("&URL&"));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            if (!waitForElementToAppear(driver, By.xpath(txtEmail), 30)) {
                List<WebElement> lstLogin = driver.findElements(By.xpath(btnByText.replace("<<REPLACEMENT>>", "LOGIN")));
                if (!lstLogin.isEmpty()) {
                    jsClick(lstLogin.get(0));
                }
            }
        }
        WebElement email = waitForElement(By.xpath(txtEmail), 30);
        email.clear();
        email.sendKeys(strEmail);
        WebElement password = waitForElement(By.xpath(txtPassword), 30);
        password.clear();
        password.sendKeys(strPassword);
        return true;
    }

    /** Clicks Sign in and returns true when the Dashboard opens without any verification page. */
    public boolean signInWithoutVerification() {
        clickSignIn();
        boolean blOtpAsked = waitForElementToAppear(driver, By.xpath(elmntAnyOtpPage), 20);
        System.out.println(">>> Verification code asked on the trusted browser = " + blOtpAsked);
        return !blOtpAsked && waitForDashboard();
    }

    /**
     * Clicks Sign in, checks the verification page of the given method is shown (Email or Authenticator App),
     * enters the code, asks for a code every time and waits for the Dashboard.
     */
    public boolean signInExpectingVerification(String strMethod) {
        Instant otpRequestedAfter = Instant.now();
        clickSignIn();
        String strPage = strMethod.toLowerCase().contains("authenticator") ? elmntAuthenticatorOtpPage : elmntEmailOtpPage;
        boolean blAsked = waitForElementToAppear(driver, By.xpath(strPage), 45);
        System.out.println(">>> " + strMethod + " verification page shown = " + blAsked);
        if (!blAsked) {
            return false;
        }
        enterVerificationCode(otpRequestedAfter);
        answerTrustThisDevice("ASK FOR A CODE EVERY TIME");
        return waitForDashboard();
    }

    /** Returns true when the patient landed on the Security page after login (first login of a new user). */
    public boolean verifyLandedOnSecurityPage() {
        boolean blShown;
        try {
            blShown = new WebDriverWait(driver, Duration.ofSeconds(60)).until(d ->
                    d.getCurrentUrl().toLowerCase().contains("security")
                            || !d.findElements(By.xpath(elmntSecurityHeading)).isEmpty());
        } catch (Exception e) {
            blShown = false;
        }
        System.out.println(">>> Security page after login = " + blShown + " :: " + driver.getCurrentUrl());
        return blShown;
    }

    /** Signs out from the header Profile menu and waits for the login page. */
    public boolean signOut() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        openProfileMenu();
        jsClick(waitForElement(By.xpath(btnSignOut), 30));
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        boolean blSignedOut = waitForElementToAppear(driver, By.xpath(txtEmail + " | " + btnSignIn), 60)
                || !driver.getCurrentUrl().contains("/pages/");
        System.out.println(">>> Signed out = " + blSignedOut + " :: " + driver.getCurrentUrl());
        return blSignedOut;
    }

    /** Opens Profile > Security. */
    public boolean openSecuritySettings() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        openProfileMenu();
        By bySecurity = By.xpath("//div[contains(@class,'mat-mdc-menu-panel')]//*[self::button or self::a]"
                + "[contains(normalize-space(),'Two-Step Verification') or contains(normalize-space(),'Security')]");
        if (!waitForElementToAppear(driver, bySecurity, 30)) {
            List<WebElement> lstPanel = driver.findElements(By.xpath("//div[contains(@class,'mat-mdc-menu-panel')]"));
            System.out.println(">>> Profile menu items :: "
                    + (lstPanel.isEmpty() ? "(menu not open)" : lstPanel.get(0).getText().replaceAll("\\s+", " | ")));
            throw new IllegalStateException("Security item not found in the Profile menu");
        }
        jsClick(driver.findElement(bySecurity));
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return verifyLandedOnSecurityPage();
    }

    /** Security > Trusted Devices: revokes the current browser and confirms. */
    public boolean revokeCurrentTrustedDevice() {
        List<WebElement> lstSection = driver.findElements(By.xpath(elmntTrustedDevicesSection));
        if (!lstSection.isEmpty()) {
            jsScrollIntoView(lstSection.get(0));
            jsClick(lstSection.get(0));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }
        WebElement row = waitForElement(By.xpath(elmntCurrentDeviceRow), 30);
        System.out.println(">>> Trusted device to revoke :: " + row.getText().replaceAll("\\s+", " "));
        jsClick(row.findElement(By.xpath(btnRevokeInRow)));
        if (waitForElementToAppear(driver, By.xpath(btnDialogConfirm), 10)) {
            jsClick(driver.findElement(By.xpath(btnDialogConfirm)));
        }
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForSeconds(3);
        boolean blRevoked = driver.findElements(By.xpath(elmntCurrentDeviceRow)).isEmpty();
        System.out.println(">>> Current device revoked = " + blRevoked);
        return blRevoked;
    }

    /**
     * Security: switches the verification method to Email or Authenticator App and saves.
     * For Authenticator App the set-up secret shown on the page is read, used for the set-up code and kept as
     * -DAUTHENTICATOR_SECRET so the next login can generate the code (only when MMH_AUTHENTICATOR_SECRET is not set).
     */
    public boolean switchVerificationMethod(String strMethod) {
        boolean blAuthenticator = strMethod.toLowerCase().contains("authenticator");
        String strOption = blAuthenticator ? "authenticator" : "email";
        WebElement option = waitForElement(By.xpath(elmntMethodOption.replace("<<REPLACEMENT>>", strOption)), 30);
        jsScrollIntoView(option);
        jsClick(option);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForSeconds(2);
        if (blAuthenticator) {
            String strSecret = readShownSecret();
            if (strSecret != null && System.getenv("MMH_AUTHENTICATOR_SECRET") == null) {
                System.setProperty("AUTHENTICATOR_SECRET", strSecret);
                System.out.println(">>> Authenticator set-up secret read from the page and kept for this run");
            }
            List<WebElement> lstCode = driver.findElements(By.xpath(txtSetupCode));
            if (!lstCode.isEmpty() && lstCode.get(0).isDisplayed()) {
                lstCode.get(0).sendKeys(AuthenticatorApp.currentCode());
            }
        } else {
            List<WebElement> lstCode = driver.findElements(By.xpath(txtSetupCode));
            if (!lstCode.isEmpty() && lstCode.get(0).isDisplayed()) {
                Instant codeAfter = Instant.now().minusSeconds(120);
                lstCode.get(0).sendKeys(EmailOtp.isConfigured() ? EmailOtp.fetchLatestCode(codeAfter) : TestDataUtil.getValue("&PATIENT_OTP&"));
            }
        }
        List<WebElement> lstSave = driver.findElements(By.xpath(btnSave));
        for (WebElement save : lstSave) {
            if (save.isDisplayed() && save.isEnabled()) {
                jsClick(save);
                break;
            }
        }
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForSeconds(3);
        String strPage = driver.findElement(By.tagName("body")).getText().toLowerCase();
        boolean blSaved = strPage.contains("success") || strPage.contains("saved") || strPage.contains("updated");
        System.out.println(">>> Verification method switched to " + strMethod + " = " + blSaved);
        return blSaved;
    }

    /* ----------------------------------- helpers ----------------------------------- */

    private void clickSignIn() {
        WebElement signIn = waitForElement(By.xpath(btnSignIn), 30);
        jsClick(signIn);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
    }

    private void enterVerificationCode(Instant otpRequestedAfter) {
        if (!driver.findElements(By.xpath(elmntAuthenticatorOtpPage)).isEmpty()) {
            strLastOtpType = "AUTHENTICATOR";
            waitForElement(By.xpath(txtAuthenticatorOtp), 30).sendKeys(AuthenticatorApp.currentCode());
        } else {
            strLastOtpType = "EMAIL";
            String strCode = EmailOtp.isConfigured() ? EmailOtp.fetchLatestCode(otpRequestedAfter) : TestDataUtil.getValue("&PATIENT_OTP&");
            waitForElement(By.xpath(txtEmailOtp), 30).sendKeys(strCode);
        }
        System.out.println(">>> Verification code entered :: " + strLastOtpType);
        waitForSeconds(2);
        mouseClick(waitForElement(By.xpath(btnVerifyAndContinue), 30));
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
    }

    private void answerTrustThisDevice(String strTrustChoice) {
        if (waitForElementToAppear(driver, By.xpath(elmntTrustThisDevice), 15)) {
            WebElement choice = waitForElement(By.xpath(btnByText.replace("<<REPLACEMENT>>", strTrustChoice.trim().toUpperCase())), 30);
            waitForSeconds(2);
            mouseClick(choice);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            System.out.println(">>> Trust This Device :: " + strTrustChoice);
        } else {
            System.out.println(">>> Trust This Device was not asked");
        }
    }

    /** Returns true when the patient Dashboard is shown after sign-in. */
    public boolean verifyDashboardDisplayed() {
        return waitForDashboard();
    }

    private boolean waitForDashboard() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        boolean blDashboard = waitForElementToAppear(driver, By.xpath(elmntDashboardMenu), 60);
        System.out.println(">>> Dashboard shown after sign-in = " + blDashboard);
        return blDashboard;
    }

    private void openProfileMenu() {
        for (WebElement profile : driver.findElements(By.xpath(btnHeaderProfile))) {
            if (profile.isDisplayed()) {
                jsClick(profile);
                waitForSeconds(1);
                return;
            }
        }
        throw new IllegalStateException("Header Profile button not found");
    }

    /* Reads a Base32 set-up key shown as text on the Authenticator set-up step, if any. */
    private String readShownSecret() {
        String strText = String.valueOf(((JavascriptExecutor) driver).executeScript("return document.body.innerText;"));
        Matcher matcher = Pattern.compile("\\b([A-Z2-7]{4}(?:\\s?[A-Z2-7]{4}){3,})\\b").matcher(strText);
        return matcher.find() ? matcher.group(1).replace(" ", "") : null;
    }
}
