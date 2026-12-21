package Happy_Path_Patient_Web.pages;

import cap.common.BasePage;
import cap.utilities.AuthenticatorApp;
import cap.utilities.EmailOtp;
import cap.utilities.TestDataUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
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

    /*
     * UAT 9.4.0 fixes (16 Dec 2026, feature 17 @EmailOTP; 17 Dec 2026: moved here from PatientTwoStepVerificationFix at
     * the user's request). LIVE-OBSERVED: Profile > Two-Step Verification opens /myaccount/two-step-verification, but the
     * old page check only accepted a URL containing "security" or an exact heading, so the page was "not opened" and the
     * trusted device was never revoked.
     */
    private static String ci(String strText) {
        return "contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'" + strText + "')";
    }

    /* Visible clickable that revokes / removes a trusted device (innermost match only). */
    private static final String REVOKE_BUTTON = "//*[self::button or self::a or (self::span and not(ancestor::button) and not(ancestor::a))]"
            + "[" + ci("revoke") + " or " + ci("remove device") + " or " + ci("remove trust")
            + " or contains(translate(@aria-label,'" + UPPER + "','" + LOWER + "'),'revoke') or contains(translate(@mattooltip,'" + UPPER + "','" + LOWER + "'),'revoke')"
            + " or contains(translate(@title,'" + UPPER + "','" + LOWER + "'),'revoke')]"
            + "[not(" + ci("revoke all") + ")]";
    private static final String REVOKE_ALL_BUTTON = "//*[self::button or self::a][" + ci("revoke all") + "]";
    private static final String CONFIRM_BUTTON = "//*[self::mat-dialog-container or contains(@class,'cdk-overlay-pane') or @role='dialog' or contains(@class,'modal-content')]"
            + "//button[" + ci("revoke") + " or " + ci("yes") + " or " + ci("confirm") + " or " + ci("remove") + " or " + ci("ok") + "]";
    private static final String CURRENT_MARK = ci("this device") + " or " + ci("current device") + " or " + ci("current browser") + " or " + ci("(current)")
            // LIVE-OBSERVED (16 Dec 2026): rows are "Windows Device ACTIVE Chrome Trusted on .. Last used: Just now .. REVOKE".
            + " or " + ci("last used: just now");

    /*
     * User rule (16 Dec 2026), only for the two "Trust this device - Revoke" scenarios (@TrustDeviceRevoke, set by
     * NewPageContainer.setTrustDeviceRevokeRule): Trusted Devices count 0 -> pass with a message only (never fail); a trusted device shown -> revoke it.
     */
    private boolean blTrustCountZeroPasses = false;
    private int inLastTrustedDeviceCount = -1;

    public void setTrustCountZeroPasses(boolean blValue) {
        blTrustCountZeroPasses = blValue;
    }

    /*
     * User decision (16 Dec 2026, HP-LOG-06.02 / 06.03): after a trusted device is revoked, the Email OTP patient still
     * signed in without a code in the same browser (Trusted Devices = 0). After the revoke, the next Sign out also
     * clears this browser's cookies and storage, so the following sign-in starts clean.
     */
    private boolean blClearBrowserAtNextSignOut = false;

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
        inLastTrustedDeviceCount = -1;
        boolean blSignedIn = signInWithVerificationBase(strTrustChoice);
        if (!blSignedIn && blTrustCountZeroPasses && inLastTrustedDeviceCount == 0 && verifyDashboardDisplayed()) {
            System.out.println(">>> [2SV] MESSAGE (pass, not failed) :: Trusted Devices count is 0 - the portal signed in to the"
                    + " Dashboard without asking for a verification code, so there was no trusted device to revoke.");
            return true;
        }
        return blSignedIn;
    }

    private boolean signInWithVerificationBase(String strTrustChoice) {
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

    /**
     * LIVE-OBSERVED (16 Dec 2026): after Sign out, the login page cleared the typed Password (email kept), so
     * SIGN IN stayed disabled and no verification page could appear. Re-types until the password has a value
     * and SIGN IN is enabled. The password value itself is never printed.
     */
    public boolean enterCredentials(String strEmail, String strPassword) {
        // User (16 Dec 2026): on re-login wait 5 seconds on the login page, then enter email + password; Sign in follows.
        waitForSeconds(5);
        System.out.println(">>> [2SV] Waited 5 seconds on the login page before entering the credentials");
        boolean blEntered = enterCredentialsBase(strEmail, strPassword);
        By byEmail = By.xpath("//input[@placeholder='Email Address' or @placeholder='Email address']");
        By byPassword = By.xpath("//input[@placeholder='Password' or @type='password']");
        boolean blReady = false;
        for (int i = 1; i <= 4 && !blReady; i++) {
            waitForSeconds(2);
            List<WebElement> lstEmail = visible(byEmail);
            List<WebElement> lstPassword = visible(byPassword);
            if (lstEmail.isEmpty() || lstPassword.isEmpty()) {
                System.out.println(">>> [2SV] Login fields not visible yet (try " + i + ")");
                continue;
            }
            WebElement email = lstEmail.get(0);
            WebElement password = lstPassword.get(0);
            boolean blEmailOk = strEmail.equalsIgnoreCase(String.valueOf(email.getAttribute("value")).trim());
            boolean blPasswordOk = String.valueOf(password.getAttribute("value")).length() == strPassword.length();
            blReady = blEmailOk && blPasswordOk && signInEnabled();
            System.out.println(">>> [2SV] Login form check (try " + i + ") :: email ok = " + blEmailOk
                    + ", password filled = " + blPasswordOk + ", SIGN IN enabled = " + signInEnabled());
            if (!blReady) {
                if (!blEmailOk) {
                    typeInto(email, strEmail);
                }
                typeInto(password, strPassword);
            }
        }
        return blEntered && blReady;
    }

    private void typeInto(WebElement input, String strValue) {
        try {
            input.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].focus();", input);
        }
        input.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        input.sendKeys(Keys.DELETE);
        input.sendKeys(strValue);
        input.sendKeys(Keys.TAB);
    }

    private boolean signInEnabled() {
        for (WebElement button : visible(By.xpath("//button[" + ci("sign in") + "]"))) {
            String strDisabled = button.getAttribute("disabled");
            if ((strDisabled == null || "false".equals(strDisabled)) && !String.valueOf(button.getAttribute("class")).contains("disabled")) {
                return true;
            }
        }
        return false;
    }

    /** Signs in with the given credentials on the login page already shown (cookies kept). */
    private boolean enterCredentialsBase(String strEmail, String strPassword) {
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

    /** Returns true when the Two-Step Verification / Security page is shown (URL or heading). */
    public boolean verifyLandedOnSecurityPage() {
        boolean blShown;
        try {
            blShown = new WebDriverWait(driver, Duration.ofSeconds(60)).until(d -> {
                String strUrl = d.getCurrentUrl().toLowerCase();
                return strUrl.contains("security") || strUrl.contains("two-step")
                        || !visible(By.xpath("//*[self::h1 or self::h2 or self::h3 or self::h4 or self::h5]"
                        + "[" + ci("two-step") + " or " + ci("security") + " or " + ci("trusted device") + "]")).isEmpty();
            });
        } catch (Exception e) {
            blShown = false;
        }
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        System.out.println(">>> [2SV] Two-Step Verification / Security page shown = " + blShown + " :: " + driver.getCurrentUrl());
        logPage("Two-Step Verification page");
        return blShown;
    }

    /** Signs out; after a trusted device was revoked it also clears this browser's cookies and storage. */
    public boolean signOut() {
        boolean blSignedOut = signOutBase();
        if (blClearBrowserAtNextSignOut) {
            blClearBrowserAtNextSignOut = false;
            clearBrowserTrust();
        }
        return blSignedOut;
    }

    /** Clears every cookie (all domains, via Chrome DevTools when available) and local / session storage. */
    private void clearBrowserTrust() {
        try {
            List<String> lstNames = new ArrayList<>();
            for (org.openqa.selenium.Cookie cookie : driver.manage().getCookies()) {
                lstNames.add(cookie.getName());
            }
            System.out.println(">>> [2SV] Browser clean-up after revoke :: cookies on this site (names only) = " + lstNames);
            boolean blCdp = false;
            if (driver instanceof org.openqa.selenium.chromium.HasCdp) {
                ((org.openqa.selenium.chromium.HasCdp) driver).executeCdpCommand("Network.clearBrowserCookies", new java.util.HashMap<>());
                blCdp = true;
            }
            driver.manage().deleteAllCookies();
            ((JavascriptExecutor) driver).executeScript("try { window.localStorage.clear(); } catch (e) {}"
                    + " try { window.sessionStorage.clear(); } catch (e) {}");
            System.out.println(">>> [2SV] Browser clean-up done :: all-domain cookies cleared via DevTools = " + blCdp
                    + ", site cookies + local/session storage cleared");
        } catch (Exception e) {
            System.out.println(">>> [2SV] Browser clean-up failed :: " + e.getMessage());
        }
    }

    /** Signs out from the header Profile menu and waits for the login page. */
    private boolean signOutBase() {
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

    /**
     * Security > Trusted Devices: revokes the trusted device of this browser - the row marked as this / current device
     * first; when no row is marked, every listed trusted device of this automation patient is revoked (Revoke all when offered).
     */
    public boolean revokeCurrentTrustedDevice() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        // User (16 Dec 2026): wait 5 seconds on the page, then scroll down - the Trusted Devices list is at the bottom.
        waitForSeconds(5);
        scrollDownToTrustedDevices();
        openTrustedDevicesSection();
        scrollDownToTrustedDevices();
        String strSection = logTrustedDevicesSection();
        int inBefore = visible(By.xpath(REVOKE_BUTTON)).size();
        System.out.println(">>> [2SV] Revoke buttons shown = " + inBefore + ", Revoke all shown = " + !visible(By.xpath(REVOKE_ALL_BUTTON)).isEmpty());
        if (inBefore == 0 && visible(By.xpath(REVOKE_ALL_BUTTON)).isEmpty()) {
            String strLower = strSection.toLowerCase();
            boolean blNone = strLower.contains("no trusted device") || strLower.contains("no devices");
            inLastTrustedDeviceCount = 0;
            // LIVE-OBSERVED (16 Dec 2026 run 6): the browser kept the trust while the list showed 0 devices, so the
            // browser is cleaned at the next Sign out here as well.
            blClearBrowserAtNextSignOut = true;
            if (blTrustCountZeroPasses) {
                System.out.println(">>> [2SV] MESSAGE (pass, not failed) :: Trusted Devices count is 0 - nothing to revoke"
                        + " (section: " + strSection.replaceAll("\\s+", " ").trim() + ")");
                return true;
            }
            System.out.println(">>> [2SV] No Revoke button in the Trusted Devices section (empty-list text in the section = " + blNone + ")");
            logPage("no revoke button");
            return blNone;
        }

        // 1. The row of the current device.
        WebElement current = null;
        for (WebElement button : visible(By.xpath(REVOKE_BUTTON))) {
            List<WebElement> lstRow = button.findElements(By.xpath("./ancestor::*[self::tr or self::li or self::mat-card or self::mat-list-item"
                    + " or contains(@class,'device') or contains(@class,'row') or contains(@class,'card')][1]"));
            String strRow = lstRow.isEmpty() ? "" : lstRow.get(0).getText().replaceAll("\\s+", " ");
            System.out.println(">>> [2SV] Trusted device row :: " + strRow);
            if (!lstRow.isEmpty() && !lstRow.get(0).findElements(By.xpath("self::*[" + CURRENT_MARK + "]")).isEmpty()) {
                current = button;
            }
        }
        if (current != null) {
            clickAndConfirm(current, "current device");
        } else if (!visible(By.xpath(REVOKE_ALL_BUTTON)).isEmpty()) {
            clickAndConfirm(visible(By.xpath(REVOKE_ALL_BUTTON)).get(0), "Revoke all");
        } else {
            // No row marked as the current device: revoke every trusted device of this automation patient.
            for (int i = 0; i < 10 && !visible(By.xpath(REVOKE_BUTTON)).isEmpty(); i++) {
                clickAndConfirm(visible(By.xpath(REVOKE_BUTTON)).get(0), "device " + (i + 1));
            }
        }

        waitForSeconds(2);
        int inAfter = visible(By.xpath(REVOKE_BUTTON)).size();
        boolean blCurrentLeft = false;
        for (WebElement button : visible(By.xpath(REVOKE_BUTTON))) {
            if (!button.findElements(By.xpath("./ancestor::*[" + CURRENT_MARK + "][1]")).isEmpty()) {
                blCurrentLeft = true;
            }
        }
        boolean blRevoked = inAfter < inBefore && !blCurrentLeft || inBefore == 0 && inAfter == 0;
        inLastTrustedDeviceCount = inAfter;
        if (blRevoked && inBefore > 0) {
            blClearBrowserAtNextSignOut = true;
        }
        System.out.println(">>> [2SV] Trusted device revoked = " + blRevoked + " (revoke buttons " + inBefore + " -> " + inAfter + ")");
        logPage("after revoke");
        return blRevoked;
    }

    /** Scrolls the window and every scrollable content container to the bottom, then the Trusted Devices title into view. */
    private void scrollDownToTrustedDevices() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        for (int i = 0; i < 3; i++) {
            js.executeScript("window.scrollTo(0, document.body.scrollHeight);"
                    + " document.querySelectorAll('mat-sidenav-content, mat-drawer-content, .mat-drawer-content, .mat-sidenav-content, main, .main-content, .content, [class*=scroll]')"
                    + ".forEach(function(e){ if (e.scrollHeight > e.clientHeight) { e.scrollTop = e.scrollHeight; } });");
            waitForSeconds(1);
        }
        List<WebElement> lstTitle = driver.findElements(By.xpath("//*[" + ci("trusted device") + "][not(*) or self::h1 or self::h2 or self::h3 or self::h4 or self::h5]"));
        if (!lstTitle.isEmpty()) {
            js.executeScript("arguments[0].scrollIntoView({block:'start'});", lstTitle.get(lstTitle.size() - 1));
            waitForSeconds(2);
        }
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        System.out.println(">>> [2SV] Scrolled down to Trusted Devices (titles found = " + lstTitle.size() + ")");
    }

    /** Logs and returns the text of the Trusted Devices section (the nearest card / section around its title). */
    private String logTrustedDevicesSection() {
        try {
            Object text = ((JavascriptExecutor) driver).executeScript(
                    "var all = Array.from(document.querySelectorAll('h1,h2,h3,h4,h5,h6,span,div,p,mat-card-title'))"
                            + ".filter(function(e){ return /trusted device/i.test(e.textContent) && e.children.length === 0; });"
                            + " if (!all.length) { return ''; }"
                            + " var t = all[all.length - 1], s = t;"
                            + " for (var i = 0; i < 6 && s.parentElement; i++) { s = s.parentElement; if ((s.innerText || '').length > 120) { break; } }"
                            + " return (s.innerText || '').replace(/\\s+/g,' ').substring(0, 1500);");
            String strText = String.valueOf(text);
            System.out.println(">>> [2SV] Trusted Devices section :: " + strText);
            return strText;
        } catch (Exception e) {
            System.out.println(">>> [2SV] Trusted Devices section not read :: " + e.getMessage());
            return "";
        }
    }

    private void openTrustedDevicesSection() {
        List<WebElement> lstSection = visible(By.xpath("//*[self::div[@role='tab'] or self::mat-expansion-panel-header or self::button or self::a]"
                + "[" + ci("trusted device") + "]"));
        if (!lstSection.isEmpty()) {
            String strExpanded = String.valueOf(lstSection.get(0).getAttribute("aria-expanded"));
            String strSelected = String.valueOf(lstSection.get(0).getAttribute("aria-selected"));
            if (!"true".equals(strExpanded) && !"true".equals(strSelected)) {
                jsScrollIntoView(lstSection.get(0));
                jsClick(lstSection.get(0));
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(2);
                System.out.println(">>> [2SV] Opened the Trusted Devices section :: " + lstSection.get(0).getText().replaceAll("\\s+", " "));
            }
        } else {
            List<WebElement> lstHeading = visible(By.xpath("//*[" + ci("trusted device") + "][not(*)]"));
            if (!lstHeading.isEmpty()) {
                jsScrollIntoView(lstHeading.get(0));
            }
        }
    }

    private void clickAndConfirm(WebElement button, String strWhat) {
        System.out.println(">>> [2SV] Revoking " + strWhat + " :: button '" + button.getText().replaceAll("\\s+", " ") + "'");
        jsScrollIntoView(button);
        try {
            button.click();
        } catch (Exception e) {
            jsClick(button);
        }
        if (waitForElementToAppear(driver, By.xpath(CONFIRM_BUTTON), 10)) {
            List<WebElement> lstConfirm = visible(By.xpath(CONFIRM_BUTTON));
            if (!lstConfirm.isEmpty()) {
                WebElement confirm = lstConfirm.get(lstConfirm.size() - 1);
                System.out.println(">>> [2SV] Confirm dialog button :: " + confirm.getText().replaceAll("\\s+", " "));
                jsClick(confirm);
            }
        }
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForSeconds(3);
        List<WebElement> lstToast = visible(By.xpath("//*[contains(@class,'toast') or contains(@class,'snack')][normalize-space(.)!='']"));
        if (!lstToast.isEmpty()) {
            System.out.println(">>> [2SV] Message :: " + lstToast.get(0).getText().replaceAll("\\s+", " "));
        }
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

    /* Diagnostics: headings, buttons and the main text of the page (no input values are read). */
    private void logPage(String strWhere) {
        try {
            List<String> lstText = new ArrayList<>();
            for (WebElement el : visible(By.xpath("//main//h1 | //main//h2 | //main//h3 | //main//h4 | //main//h5 | //main//button"
                    + " | //h1 | //h2 | //h3 | //h4 | //button | //div[@role='tab']"))) {
                String strText = el.getText().trim().replaceAll("\\s+", " ");
                if (!strText.isEmpty() && strText.length() < 70 && !lstText.contains(strText)) {
                    lstText.add(strText);
                }
                if (lstText.size() >= 40) {
                    break;
                }
            }
            Object body = ((JavascriptExecutor) driver).executeScript(
                    "var m = document.querySelector('main') || document.querySelector('.mat-drawer-content') || document.body;"
                            + " return (m.innerText || '').replace(/\\s+/g,' ').substring(0, 1200);");
            System.out.println(">>> [2SV][" + strWhere + "] headings/buttons :: " + lstText);
            System.out.println(">>> [2SV][" + strWhere + "] page text :: " + body);
        } catch (Exception e) {
            System.out.println(">>> [2SV][" + strWhere + "] page log failed :: " + e.getMessage());
        }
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
