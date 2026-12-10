package Happy_Path_Provider_Web.pages;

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
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Provider portal sign-in with two-step verification (Email OTP / Authenticator App), the "Trust This Device?"
 * choice, sign out, and the header Profile > Two-Step Verification settings (preferred method, trusted devices,
 * at-least-one-method rule). Checklist stage "2. Login & Two-Step Verification":
 * PP-LOG-02.01, 02.02, 02.03, 03.01, 03.03, 03.04, 03.05, 03.07, 03.08, 03.10. Also used by PP-PRF-01.02
 * (sign in again with the new email).
 *
 * The sign-in here does NOT use the shared "I click SignIn button" step: that flow always answers
 * "ASK FOR A CODE EVERY TIME" and the login-page step clears cookies, which would remove the trusted-device
 * cookie that PP-LOG-03.01 / 03.04 check. Re-login inside a scenario therefore types the credentials on the
 * page that sign out leaves, without clearing the browser session.
 *
 * Codes: Email OTP comes from cap.utilities.EmailOtp (the mailbox must be the one registered on the 2FA
 * provider account) and falls back to the fixed &PROVIDER_OTP& test data. The Authenticator code is a TOTP of
 * the secret shown on the set-up step (read from the page when the method is switched in this run, kept in a
 * static field so later scenarios can use it), else the &PROVIDER_AUTHENTICATOR_SECRET& test data, else the
 * framework-wide AuthenticatorApp configuration.
 *
 * NOT VERIFIED LIVE: the provider Two-Step Verification settings page (method choice, trusted device list,
 * Revoke, set-up QR / key, enable toggles) is not used anywhere else in the provider framework; its locators
 * are text based (case-insensitive) and need a check on the first run. The login and verification page
 * locators are the ones certified in HomePage.clickSignInButton.
 */
public class ProviderTwoStepVerificationPage extends BasePage {

    public ProviderTwoStepVerificationPage(WebDriver driver) {
        super(driver);
    }

    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";

    /* Authenticator secret captured from the set-up step in this run (survives the per-scenario page objects). */
    private static volatile String capturedAuthenticatorSecret;

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";
    protected String txtEmail = "//input[@placeholder='Email Address' or @placeholder='Email address']";
    protected String txtPassword = "//input[@placeholder='Password']";
    protected String btnSignIn = "//span[text()='Sign in']";
    protected String elmntEmailOtpPage = "//h4[contains(text(),'Two-Step Verification')]";
    protected String elmntAuthenticatorOtpPage = "//h4[contains(text(),'Authenticator app verification')]";
    protected String elmntAnyOtpPage = elmntEmailOtpPage + " | " + elmntAuthenticatorOtpPage;
    protected String txtEmailOtp = "//input[@placeholder='Enter verification code']";
    protected String txtAuthenticatorOtp = "//input[@placeholder='Enter authenticator app code']";
    protected String btnVerifyAndContinue = "//span[contains(text(),'VERIFY & CONTINUE')]";
    protected String elmntTrustThisDevice = "//h4[contains(text(),'Trust This Device?')]";
    protected String btnByUpperText = "//*[self::button or self::span or self::a][translate(normalize-space(.),'" + LOWER + "','" + UPPER + "')='<<REPLACEMENT>>']";
    protected String elmntDashboardMenu = "//span[contains(text(),'Dashboard')]";

    /* Header Profile menu (LIVE-CERTIFIED in ProviderDashboardNavigationPages: items Profile; Two-Step Verification; Sign Out). */
    protected String btnHeaderProfile = "//mat-toolbar//button[normalize-space(.)='Profile'] | //button[@mattooltip='Profile']";
    protected String elmntMenuPanel = "//div[contains(@class,'mat-mdc-menu-panel')]";
    protected String elmntMenuItem = elmntMenuPanel + "//*[self::button or self::a or self::span or self::div][translate(normalize-space(.),'" + UPPER + "','" + LOWER + "')='<<REPLACEMENT>>']";
    protected String btnSignOut = "(//*[self::div or self::span or self::button][translate(normalize-space(.),'" + UPPER + "','" + LOWER + "')='sign out'])[1]";

    /* Two-Step Verification settings page. */
    protected String elmntSettingsHeading = "//*[self::h1 or self::h2 or self::h3 or self::h4 or self::h5]"
            + "[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'two-step verification')"
            + " or contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'security')]";
    protected String elmntTrustedDevicesSection = "//*[self::h2 or self::h3 or self::h4 or self::h5 or self::span or self::a or self::div[@role='tab']]"
            + "[translate(normalize-space(.),'" + UPPER + "','" + LOWER + "')='trusted devices']";
    protected String elmntCurrentDeviceRow = "//*[self::tr or self::mat-card or self::li or contains(@class,'device')]"
            + "[.//*[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'this device')"
            + " or contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'current device')]]"
            + "[.//*[self::button or self::a][contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'revoke')]]";
    protected String btnRevokeInRow = ".//*[self::button or self::a][contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'revoke')]";
    protected String btnDialogConfirm = "//mat-dialog-container//button[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'revoke')"
            + " or contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'yes')"
            + " or contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'confirm')"
            + " or translate(normalize-space(.),'" + UPPER + "','" + LOWER + "')='ok']";
    /* Method choice, e.g. "email" or "authenticator" (radio button, toggle row, button or label). */
    protected String elmntMethodOption = "(//*[self::mat-radio-button or self::mat-slide-toggle or self::button or self::a or self::label]"
            + "[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'<<REPLACEMENT>>')])[1]";
    protected String elmntCheckedMethod = "//*[self::mat-radio-button[contains(@class,'checked')] or self::mat-radio-button[.//input[@type='radio' and @checked]]"
            + " or self::mat-slide-toggle[contains(@class,'checked')] or self::*[@aria-checked='true'] or self::*[@aria-selected='true']]"
            + "[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'<<REPLACEMENT>>')]";
    protected String elmntPreferredMarker = "//*[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'<<REPLACEMENT>>')]"
            + "[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'preferred') or contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'default')]"
            + "[not(*[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'preferred') or contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'default')])]";
    protected String btnSave = "//button[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'save')"
            + " or contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'confirm')"
            + " or contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'verify')"
            + " or contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'update')"
            + " or contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'enable')]";
    protected String txtSetupCode = "//input[contains(translate(@placeholder,'" + UPPER + "','" + LOWER + "'),'code') or @maxlength='6' or @autocomplete='one-time-code']";
    protected String elmntMethodToggles = "//mat-slide-toggle | //button[@role='switch'] | //mat-checkbox";
    protected String elmntSuccessToast = "//div[contains(@class,'toast-success')] | //h4[contains(text(),'Success')]";
    protected String elmntWarning = "//div[contains(@class,'toast-error') or contains(@class,'toast-warning') or contains(@class,'toast-info')]"
            + " | //mat-dialog-container | //mat-error | //*[contains(@class,'alert')]";

    /* EMAIL, AUTHENTICATOR or NONE (no verification page) at the last sign-in. */
    private String strLastOtpType = "";

    private void waitForSpinner() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
    }

    private static String lower(String value) {
        return value == null ? "" : value.trim().toLowerCase();
    }

    private static boolean isAuthenticator(String strMethod) {
        return lower(strMethod).contains("authenticator") || lower(strMethod).contains("app");
    }

    // ------------------------------------------------------------------
    // Sign in / sign out
    // ------------------------------------------------------------------

    /** Types the credentials on the login form already shown (or opens it from the public page); cookies kept. */
    public boolean enterCredentials(String strEmail, String strPassword) {
        try {
            waitForSpinner();
            if (!waitForElementToAppear(driver, By.xpath(txtEmail), 20)) {
                if (driver.findElements(By.xpath(btnSignIn)).isEmpty()) {
                    driver.get(TestDataUtil.getValue("&URL&"));
                    waitForSpinner();
                }
                List<WebElement> lstSignIn = driver.findElements(By.xpath(btnSignIn));
                if (!lstSignIn.isEmpty()) {
                    jsClick(lstSignIn.get(0));
                }
                waitForSpinner();
            }
            WebElement email = waitForElement(By.xpath(txtEmail), 30);
            email.clear();
            email.sendKeys(strEmail);
            WebElement password = waitForElement(By.xpath(txtPassword), 30);
            password.clear();
            password.sendKeys(strPassword);
            return true;
        } catch (Exception e) {
            System.out.println(">>> Provider credentials not entered :: " + e.getMessage());
            return false;
        }
    }

    /**
     * Clicks Sign in, completes whichever verification page is shown (Email OTP or Authenticator App), answers
     * "Trust This Device?" with the given button text and waits for the provider Dashboard.
     */
    public boolean signInWithVerification(String strTrustChoice) {
        Instant otpRequestedAfter = Instant.now();
        clickSignIn();
        if (waitForElementToAppear(driver, By.xpath(elmntAnyOtpPage), 45)) {
            enterVerificationCode(otpRequestedAfter);
            answerTrustThisDevice(strTrustChoice);
        } else {
            strLastOtpType = "NONE";
            System.out.println(">>> No verification page shown after Sign in");
        }
        return waitForDashboard();
    }

    /** Sign in that must show the verification page of the given method (Email / Authenticator App). */
    public boolean signInExpectingMethod(String strMethod, String strTrustChoice) {
        Instant otpRequestedAfter = Instant.now();
        clickSignIn();
        String strPage = isAuthenticator(strMethod) ? elmntAuthenticatorOtpPage : elmntEmailOtpPage;
        boolean blAsked = waitForElementToAppear(driver, By.xpath(strPage), 45);
        System.out.println(">>> " + strMethod + " verification page shown = " + blAsked);
        if (!blAsked) {
            return false;
        }
        enterVerificationCode(otpRequestedAfter);
        answerTrustThisDevice(strTrustChoice);
        return waitForDashboard();
    }

    /** Clicks Sign in and returns true when the Dashboard opens without any verification page (trusted browser). */
    public boolean signInWithoutVerification() {
        clickSignIn();
        boolean blOtpAsked = waitForElementToAppear(driver, By.xpath(elmntAnyOtpPage), 20);
        System.out.println(">>> Verification code asked on the trusted browser = " + blOtpAsked);
        return !blOtpAsked && waitForDashboard();
    }

    public String getLastOtpType() {
        return strLastOtpType;
    }

    /** Header Profile > Sign Out; true when a login entry point is shown again. */
    public boolean signOut() {
        try {
            waitForSpinner();
            openHeaderProfileMenu();
            List<WebElement> lstItem = driver.findElements(By.xpath(elmntMenuItem.replace("<<REPLACEMENT>>", "sign out")));
            jsClick(lstItem.isEmpty() ? waitForElement(By.xpath(btnSignOut), 30) : lstItem.get(0));
            waitForSpinner();
            boolean blSignedOut = waitForElementToAppear(driver, By.xpath(txtEmail + " | " + btnSignIn), 60);
            System.out.println(">>> Provider signed out = " + blSignedOut + " :: " + driver.getCurrentUrl());
            return blSignedOut;
        } catch (Exception e) {
            System.out.println(">>> Provider sign out failed :: " + e.getMessage());
            return false;
        }
    }

    // ------------------------------------------------------------------
    // Two-Step Verification settings
    // ------------------------------------------------------------------

    /** True when the provider landed on the Two-Step Verification / Security page (first login of a new user). */
    public boolean verifyLandedOnTwoStepSettings() {
        boolean blShown;
        try {
            blShown = new WebDriverWait(driver, Duration.ofSeconds(60)).until(d -> {
                String url = lower(d.getCurrentUrl());
                return url.contains("security") || url.contains("two-step") || url.contains("twostep")
                        || url.contains("2fa") || !d.findElements(By.xpath(elmntSettingsHeading)).isEmpty();
            });
        } catch (Exception e) {
            blShown = false;
        }
        System.out.println(">>> Two-Step Verification page shown = " + blShown + " :: " + driver.getCurrentUrl());
        return blShown;
    }

    /** Header Profile > Two-Step Verification. */
    public boolean openTwoStepSettings() {
        try {
            waitForSpinner();
            openHeaderProfileMenu();
            List<WebElement> lstItem = driver.findElements(By.xpath(elmntMenuItem.replace("<<REPLACEMENT>>", "two-step verification")));
            if (lstItem.isEmpty()) {
                lstItem = driver.findElements(By.xpath(elmntMenuItem.replace("<<REPLACEMENT>>", "security")));
            }
            if (lstItem.isEmpty()) {
                System.out.println(">>> Two-Step Verification is not in the header Profile menu");
                return false;
            }
            jsClick(lstItem.get(0));
            waitForSpinner();
            waitForSeconds(2);
            return verifyLandedOnTwoStepSettings();
        } catch (Exception e) {
            System.out.println(">>> Two-Step Verification settings not opened :: " + e.getMessage());
            return false;
        }
    }

    /** Trusted Devices: revokes the current browser and confirms. */
    public boolean revokeCurrentTrustedDevice() {
        try {
            List<WebElement> lstSection = driver.findElements(By.xpath(elmntTrustedDevicesSection));
            if (!lstSection.isEmpty()) {
                jsScrollIntoView(lstSection.get(0));
                jsClick(lstSection.get(0));
                waitForSpinner();
            }
            WebElement row = waitForElement(By.xpath(elmntCurrentDeviceRow), 30);
            System.out.println(">>> Trusted device to revoke :: " + row.getText().replaceAll("\\s+", " "));
            jsClick(row.findElement(By.xpath(btnRevokeInRow)));
            if (waitForElementToAppear(driver, By.xpath(btnDialogConfirm), 10)) {
                jsClick(driver.findElement(By.xpath(btnDialogConfirm)));
            }
            waitForSpinner();
            waitForSeconds(3);
            boolean blRevoked = driver.findElements(By.xpath(elmntCurrentDeviceRow)).isEmpty();
            System.out.println(">>> Current trusted device revoked = " + blRevoked);
            return blRevoked;
        } catch (Exception e) {
            System.out.println(">>> Trusted device not revoked :: " + e.getMessage());
            return false;
        }
    }

    /**
     * Switches the preferred verification method to Email or Authenticator App and saves. For the Authenticator
     * App the Base32 key shown with the QR code is read (the "scan the QR" step), kept for later sign-ins and its
     * current code is entered to confirm the set-up. For Email a set-up code, if asked, comes from the mailbox.
     */
    public boolean switchVerificationMethod(String strMethod) {
        try {
            boolean blAuthenticator = isAuthenticator(strMethod);
            WebElement option = waitForElement(By.xpath(elmntMethodOption.replace("<<REPLACEMENT>>", blAuthenticator ? "authenticator" : "email")), 30);
            jsScrollIntoView(option);
            Instant codeRequestedAfter = Instant.now();
            jsClick(option);
            waitForSpinner();
            waitForSeconds(2);
            // Some builds show a "Set up / Change / Continue" button before the set-up step.
            clickFirstVisible("//button[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'set up')"
                    + " or contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'setup')"
                    + " or translate(normalize-space(.),'" + UPPER + "','" + LOWER + "')='continue'"
                    + " or translate(normalize-space(.),'" + UPPER + "','" + LOWER + "')='next']");
            waitForSpinner();
            List<WebElement> lstCode = visible(By.xpath(txtSetupCode));
            if (blAuthenticator) {
                String strSecret = readShownSecret();
                if (strSecret != null) {
                    capturedAuthenticatorSecret = strSecret;
                    System.out.println(">>> Authenticator set-up key read from the page and kept for this run");
                }
                if (!lstCode.isEmpty()) {
                    lstCode.get(0).clear();
                    lstCode.get(0).sendKeys(currentAuthenticatorCode());
                }
            } else if (!lstCode.isEmpty()) {
                lstCode.get(0).clear();
                lstCode.get(0).sendKeys(currentEmailCode(codeRequestedAfter.minusSeconds(60)));
            }
            clickFirstVisible(btnSave);
            waitForSpinner();
            waitForSeconds(3);
            boolean blSaved = waitForElementToAppear(driver, By.xpath(elmntSuccessToast), 15) || isMethodPreferred(strMethod);
            System.out.println(">>> Verification method switched to " + strMethod + " = " + blSaved);
            return blSaved;
        } catch (Exception e) {
            System.out.println(">>> Verification method not switched to " + strMethod + " :: " + e.getMessage());
            return false;
        }
    }

    /** True when the settings page shows the given method as the selected / preferred one. */
    public boolean isMethodPreferred(String strMethod) {
        String strKey = isAuthenticator(strMethod) ? "authenticator" : "email";
        boolean blChecked = !driver.findElements(By.xpath(elmntCheckedMethod.replace("<<REPLACEMENT>>", strKey))).isEmpty();
        boolean blMarked = !driver.findElements(By.xpath(elmntPreferredMarker.replace("<<REPLACEMENT>>", strKey))).isEmpty();
        System.out.println(">>> Preferred method " + strMethod + " :: selected=" + blChecked + " marked=" + blMarked);
        return blChecked || blMarked;
    }

    /**
     * PP-LOG-03.10: tries to turn off every enabled verification method; the last one must be refused (toggle stays
     * on or is disabled, or a warning is shown). Methods turned off on the way are switched back on.
     */
    public boolean verifyLastMethodCannotBeDisabled() {
        List<WebElement> lstEnabled = new ArrayList<>();
        for (WebElement toggle : driver.findElements(By.xpath(elmntMethodToggles))) {
            if (toggle.isDisplayed() && isOn(toggle)) {
                lstEnabled.add(toggle);
            }
        }
        System.out.println(">>> Enabled verification method toggles :: " + lstEnabled.size());
        if (lstEnabled.isEmpty()) {
            // No on/off control at all: a single preferred method is chosen and none can be switched off.
            boolean blNoDisable = visible(By.xpath("//button[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'disable')"
                    + " or contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'turn off')]")).isEmpty();
            System.out.println(">>> No method toggle shown; disable control absent = " + blNoDisable);
            return blNoDisable;
        }
        List<WebElement> lstTurnedOff = new ArrayList<>();
        for (int i = 0; i < lstEnabled.size() - 1; i++) {
            WebElement toggle = lstEnabled.get(i);
            clickToggle(toggle);
            if (!isOn(toggle)) {
                lstTurnedOff.add(toggle);
            }
        }
        WebElement last = lstEnabled.get(lstEnabled.size() - 1);
        boolean blDisabledControl = !last.isEnabled() || "true".equals(last.getAttribute("aria-disabled"))
                || String.valueOf(last.getAttribute("class")).contains("disabled");
        if (!blDisabledControl) {
            clickToggle(last);
        }
        boolean blStillOn = isOn(last);
        boolean blWarning = !visible(By.xpath(elmntWarning)).isEmpty();
        System.out.println(">>> Last method :: disabled control=" + blDisabledControl + " still on=" + blStillOn + " warning=" + blWarning);
        clickFirstVisible("//mat-dialog-container//button[translate(normalize-space(.),'" + UPPER + "','" + LOWER + "')='ok'"
                + " or translate(normalize-space(.),'" + UPPER + "','" + LOWER + "')='close']");
        if (!blStillOn) {
            clickToggle(last); // restore: it must never stay off
        }
        for (WebElement toggle : lstTurnedOff) {
            clickToggle(toggle);
        }
        return blDisabledControl || blStillOn;
    }

    // ------------------------------------------------------------------
    // Helpers
    // ------------------------------------------------------------------

    private void clickSignIn() {
        jsClick(waitForElement(By.xpath(btnSignIn), 30));
        waitForSpinner();
    }

    private void enterVerificationCode(Instant otpRequestedAfter) {
        if (!driver.findElements(By.xpath(elmntAuthenticatorOtpPage)).isEmpty()) {
            strLastOtpType = "AUTHENTICATOR";
            waitForElement(By.xpath(txtAuthenticatorOtp), 30).sendKeys(currentAuthenticatorCode());
        } else {
            strLastOtpType = "EMAIL";
            waitForElement(By.xpath(txtEmailOtp), 30).sendKeys(currentEmailCode(otpRequestedAfter));
        }
        System.out.println(">>> Verification code entered :: " + strLastOtpType);
        waitForSeconds(2);
        mouseClick(waitForElement(By.xpath(btnVerifyAndContinue), 30));
        waitForSpinner();
    }

    private void answerTrustThisDevice(String strTrustChoice) {
        if (waitForElementToAppear(driver, By.xpath(elmntTrustThisDevice), 15)) {
            WebElement choice = waitForElement(By.xpath(btnByUpperText.replace("<<REPLACEMENT>>", strTrustChoice.trim().toUpperCase())), 30);
            waitForSeconds(2);
            mouseClick(choice);
            waitForSpinner();
            System.out.println(">>> Trust This Device :: " + strTrustChoice);
        } else {
            System.out.println(">>> Trust This Device was not asked");
        }
    }

    private boolean waitForDashboard() {
        waitForSpinner();
        boolean blDashboard = waitForElementToAppear(driver, By.xpath(elmntDashboardMenu), 60);
        System.out.println(">>> Provider Dashboard shown after sign-in = " + blDashboard);
        return blDashboard;
    }

    private void openHeaderProfileMenu() {
        for (WebElement profile : driver.findElements(By.xpath(btnHeaderProfile))) {
            if (profile.isDisplayed()) {
                jsClick(profile);
                waitForElementToAppear(driver, By.xpath(elmntMenuPanel), 10);
                waitForSeconds(1);
                return;
            }
        }
        throw new IllegalStateException("Header Profile button not found");
    }

    private String currentEmailCode(Instant requestedAfter) {
        if (EmailOtp.isConfigured()) {
            return EmailOtp.fetchLatestCode(requestedAfter);
        }
        System.out.println("[EmailOtp] Mailbox not configured; using the fixed test-data value &PROVIDER_OTP&");
        return TestDataUtil.getValue("&PROVIDER_OTP&");
    }

    private String currentAuthenticatorCode() {
        String strSecret = capturedAuthenticatorSecret;
        if (strSecret == null) {
            String strData = TestDataUtil.getValue("&PROVIDER_AUTHENTICATOR_SECRET&");
            if (strData != null && !strData.trim().isEmpty() && !strData.contains("PROVIDER_AUTHENTICATOR_SECRET")) {
                strSecret = strData.trim();
            }
        }
        return strSecret != null ? AuthenticatorApp.generateCode(strSecret) : AuthenticatorApp.currentCode();
    }

    /* Reads a Base32 set-up key shown as text next to the QR code, if any. */
    private String readShownSecret() {
        String strText = String.valueOf(((JavascriptExecutor) driver).executeScript("return document.body.innerText;"));
        Matcher matcher = Pattern.compile("\\b([A-Z2-7]{4}(?:\\s?[A-Z2-7]{4}){3,})\\b").matcher(strText);
        return matcher.find() ? matcher.group(1).replace(" ", "") : null;
    }

    private List<WebElement> visible(By by) {
        List<WebElement> lstVisible = new ArrayList<>();
        for (WebElement element : driver.findElements(by)) {
            try {
                if (element.isDisplayed()) {
                    lstVisible.add(element);
                }
            } catch (Exception ignored) {
                // stale element: skip
            }
        }
        return lstVisible;
    }

    private boolean clickFirstVisible(String strXpath) {
        for (WebElement element : visible(By.xpath(strXpath))) {
            if (element.isEnabled()) {
                jsScrollIntoView(element);
                jsClick(element);
                waitForSpinner();
                return true;
            }
        }
        return false;
    }

    private boolean isOn(WebElement toggle) {
        String strClass = String.valueOf(toggle.getAttribute("class"));
        if (strClass.contains("checked")) {
            return true;
        }
        if ("true".equals(toggle.getAttribute("aria-checked"))) {
            return true;
        }
        List<WebElement> lstInput = toggle.findElements(By.xpath(".//input | .//button[@role='switch']"));
        for (WebElement input : lstInput) {
            if ("true".equals(input.getAttribute("aria-checked")) || input.isSelected()) {
                return true;
            }
        }
        return false;
    }

    private void clickToggle(WebElement toggle) {
        List<WebElement> lstTarget = toggle.findElements(By.xpath(".//button[@role='switch'] | .//input"));
        jsClick(lstTarget.isEmpty() ? toggle : lstTarget.get(0));
        waitForSpinner();
        waitForSeconds(2);
        if (waitForElementToAppear(driver, By.xpath(btnDialogConfirm), 3)) {
            // A confirmation means the portal would allow the change; it is accepted and the result read from the toggle.
            jsClick(driver.findElement(By.xpath(btnDialogConfirm)));
            waitForSpinner();
            waitForSeconds(2);
        }
    }
}
