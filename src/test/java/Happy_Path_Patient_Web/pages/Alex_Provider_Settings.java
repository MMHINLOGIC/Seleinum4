package Happy_Path_Patient_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * ALEX provider: sign in with the provider verification code, then Setup Modules > Appointments > Appointment Settings,
 * Edit, select the health centre, enable 'Enable Service Based Appointment', Save, success toast, back to Dashboard.
 * Used by the 'Alex Provider Login' scenario of 11_Service_Based_Alex_Appointments.feature.
 */
public class Alex_Provider_Settings extends BasePage {

    public Alex_Provider_Settings(WebDriver driver) {
        super(driver);
    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    protected String btnSignIn = "//span[text()='Sign in']";

    protected String elmntTwoStepVerification = "(//h4[contains(text(),'Two-Step Verification')])[1]";

    protected String txtVerificationCode = "//input[@placeholder='Enter verification code']";

    protected String btnVerifyAndContinue = "//*[self::button or self::span][contains(normalize-space(.),'Verify and Continue') or contains(normalize-space(.),'Verify & Continue')][1]";

    /* Button text is rendered upper case (TRUST THIS DEVICE): match case-insensitively; buttons only, never the h4 heading. */
    protected String btnTrustThisDevice = "(//*[self::button or self::span][translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='TRUST THIS DEVICE'])[1]";

    protected String elmntDashboardWelcome = "(//h1[contains(normalize-space(.),'Welcome')])[1]";

    protected String lnkDashboard = "//span[contains(text(),'Dashboard')]";

    protected String lnkSetupModules = "//span[contains(text(),'Setup Modules')]";

    protected String lnkSetupModulesAppointments = "(//span[contains(text(),'Setup Modules')]/following::span[normalize-space(text())='Appointments'])[1]";

    protected String lnkAppointmentSettings = "//span[normalize-space(text())='Appointment Settings']";

    protected String elmntAppointmentSettingsHeader = "//h1[contains(text(),'Appointment Settings')]";

    protected String btnEdit = "//button[normalize-space(.)='Edit' or .//span[normalize-space(text())='Edit']]";

    protected String drpHealthCentre = "//mat-select[@formcontrolname='healthCenter']";

    protected String optHealthCentre = "//mat-option//span[contains(normalize-space(.),'<<REPLACEMENT>>')]";

    /* The label span sits right after the mat-slide-toggle: <mat-slide-toggle/><span>Enable Service Based Appointments</span> */
    protected String elmntToggle = "(//span[normalize-space(text())='<<REPLACEMENT>>']/preceding-sibling::mat-slide-toggle[1]"
            + " | //mat-slide-toggle[contains(normalize-space(.),'<<REPLACEMENT>>')])[1]";

    protected String btnSave = "//button[normalize-space(.)='Save' or .//span[normalize-space(text())='Save']]";

    protected String elmntToast = "//*[contains(translate(normalize-space(text()),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'<<REPLACEMENT>>')]";
    /** Clicks Sign in and, when Two-Step Verification is asked, enters the provider verification code. */
    public boolean signInWithVerificationCode(String strCode) {
        boolean blResult = false;
        try {
            jsClick(waitForElementClickable(By.xpath(btnSignIn)));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            boolean blOtpAsked = waitForElementToAppear(driver, By.xpath(elmntTwoStepVerification), 30);
            if (!blOtpAsked && verifyElement(By.xpath(btnSignIn))) {
                // LIVE-OBSERVED (12/12/26 run): the first click can land while Sign in is still disabled, leaving the login page.
                System.out.println(">>> ALEX provider Sign in click had no effect, clicking again");
                jsClick(waitForElementClickable(By.xpath(btnSignIn)));
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                blOtpAsked = waitForElementToAppear(driver, By.xpath(elmntTwoStepVerification), 30);
            }
            if (blOtpAsked) {
                enterValue(waitForElement(By.xpath(txtVerificationCode)), strCode);
                mouseClick(waitForElementClickable(By.xpath(btnVerifyAndContinue)));
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                if (waitForElementToAppear(driver, By.xpath(btnTrustThisDevice), 15)) {
                    jsClick(By.xpath(btnTrustThisDevice));
                    waitForElementDisappear(driver, By.xpath(elmntSpinner));
                }
            }
            System.out.println(">>> ALEX provider signed in");
            blResult = true;
        } catch (Exception e) {
            System.out.println(">>> ALEX provider sign in failed :: " + e.getMessage());
        }
        return blResult;
    }

    /** Returns true when the provider Dashboard (Welcome heading) is shown. */
    public boolean verifyDashboardPage() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = waitForElement(By.xpath(elmntDashboardWelcome), 60).isDisplayed();
            System.out.println(">>> Provider Dashboard displayed = " + blResult);
        } catch (Exception e) {
            System.out.println(">>> Provider Dashboard not displayed :: " + e.getMessage());
        }
        return blResult;
    }

    /** Clicks Setup Modules, then Appointments (and Appointment Settings when Appointments opens a sub menu). */
    public boolean openSetupModulesAppointments() {
        boolean blResult = false;
        try {
            WebElement elmntSetupModules = waitForElement(By.xpath(lnkSetupModules));
            jsScrollIntoView(elmntSetupModules);
            jsClick(elmntSetupModules);
            WebElement elmntAppointments = waitForElement(By.xpath(lnkSetupModulesAppointments), 30);
            jsScrollIntoView(elmntAppointments);
            jsClick(elmntAppointments);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            if (!waitForElementToAppear(driver, By.xpath(elmntAppointmentSettingsHeader), 10)
                    && verifyElement(By.xpath(lnkAppointmentSettings))) {
                jsClick(By.xpath(lnkAppointmentSettings));
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
            }
            blResult = true;
        } catch (Exception e) {
            System.out.println(">>> Setup Modules > Appointments failed :: " + e.getMessage());
        }
        return blResult;
    }

    /** Returns true when the Appointment Settings page header is shown. */
    public boolean verifyAppointmentSettingsPage() {
        boolean blResult = false;
        try {
            blResult = waitForElement(By.xpath(elmntAppointmentSettingsHeader), 60).isDisplayed();
            System.out.println(">>> Appointment Settings page displayed = " + blResult);
        } catch (Exception e) {
            System.out.println(">>> Appointment Settings page not displayed :: " + e.getMessage());
        }
        return blResult;
    }

    /** Scrolls to and clicks Edit on Appointment Settings. */
    public boolean clickEdit() {
        boolean blResult = false;
        try {
            WebElement elmntEdit = waitForElement(By.xpath(btnEdit), 30);
            jsScrollIntoView(elmntEdit);
            jsClick(elmntEdit);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = waitForElement(By.xpath(drpHealthCentre), 30).isDisplayed();
            System.out.println(">>> Appointment Settings Edit clicked");
        } catch (Exception e) {
            System.out.println(">>> Appointment Settings Edit failed :: " + e.getMessage());
        }
        return blResult;
    }

    /** Opens the Health Centre drop-down and selects the health centre. */
    public boolean selectHealthCentre(String strHealthCentre) {
        boolean blResult = false;
        try {
            WebElement elmntDrop = waitForElement(By.xpath(drpHealthCentre), 30);
            jsScrollIntoView(elmntDrop);
            jsClick(elmntDrop);
            // LIVE-OBSERVED (14/12/26 run): the options were in the page but the inner span never counted as visible, so
            // the visibility wait timed out. Find the mat-option itself (present within 30s), click it, fall back to JS.
            By byOption = By.xpath("//mat-option[contains(normalize-space(.),'" + strHealthCentre + "')]");
            WebElement elmntOption = null;
            for (int i = 0; i < 30 && elmntOption == null; i++) {
                List<WebElement> lstOptions = driver.findElements(byOption);
                if (!lstOptions.isEmpty()) {
                    elmntOption = lstOptions.get(0);
                } else {
                    if (i == 10) {
                        jsClick(elmntDrop); // panel did not open: open it again
                    }
                    waitForSeconds(1);
                }
            }
            if (elmntOption == null) {
                throw new org.openqa.selenium.NoSuchElementException("Health centre option not offered: " + strHealthCentre);
            }
            try {
                mouseClick(elmntOption);
            } catch (Exception eClick) {
                jsClick(elmntOption);
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = waitForElement(By.xpath(drpHealthCentre)).getText().contains(strHealthCentre);
            if (!blResult && !driver.findElements(byOption).isEmpty()) {
                jsClick(driver.findElements(byOption).get(0));
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                blResult = waitForElement(By.xpath(drpHealthCentre)).getText().contains(strHealthCentre);
            }
            System.out.println(">>> Health Centre selected :: " + strHealthCentre + " = " + blResult);
        } catch (Exception e) {
            System.out.println(">>> Health Centre not selected :: " + strHealthCentre + " :: " + e.getMessage());
            // List what the drop-down offers, so wrong or missing test data is easy to correct.
            StringBuilder sbOptions = new StringBuilder();
            for (WebElement elmntOption : driver.findElements(By.xpath("//mat-option"))) {
                sbOptions.append(elmntOption.getText().trim()).append(" | ");
            }
            System.out.println(">>> Health Centre options offered :: " + sbOptions);
            takeScreenshot(driver);
        }
        return blResult;
    }

    /**
     * Makes sure the toggle is enabled.
     * Already on: only verifies it is enabled (no Save).
     * Off: turns it on, clicks Save, verifies the success toast and that the toggle is on after saving.
     */
    public boolean ensureToggleEnabled(String strToggle, String strSuccessMessage) {
        boolean blResult = false;
        try {
            By byToggle = By.xpath(elmntToggle.replace("<<REPLACEMENT>>", strToggle));
            WebElement elmntToggleRoot = waitForElement(byToggle, 30);
            jsScrollIntoView(elmntToggleRoot);
            if (isToggleOn(elmntToggleRoot)) {
                System.out.println(">>> Toggle already enabled - verified :: " + strToggle);
                return true;
            }
            WebElement elmntSwitch = elmntToggleRoot.findElement(By.xpath(".//button[@role='switch'] | .//input[@type='checkbox' or @role='switch']"));
            jsClick(elmntSwitch);
            boolean blTurnedOn = new WebDriverWait(driver, Duration.ofSeconds(10)).until(d -> isToggleOn(d.findElement(byToggle)));
            System.out.println(">>> Toggle turned on :: " + strToggle + " = " + blTurnedOn);
            boolean blSaved = blTurnedOn && clickSave() && verifySuccessToast(strSuccessMessage);
            // LIVE-OBSERVED (12/12/26 run): Save + toast succeed, then the page re-renders in read-only mode; an immediate
            // read hit the re-rendering toggle and returned off. Poll the freshly located toggle instead.
            blResult = blSaved && isToggleOnWithin(byToggle, 20);
            System.out.println(">>> Toggle enabled and saved :: " + strToggle + " = " + blResult);
        } catch (Exception e) {
            System.out.println(">>> Toggle not enabled :: " + strToggle + " :: " + e.getMessage());
        }
        return blResult;
    }

    private boolean isToggleOnWithin(By byToggle, int inSeconds) {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(inSeconds))
                    .ignoring(org.openqa.selenium.StaleElementReferenceException.class)
                    .ignoring(org.openqa.selenium.NoSuchElementException.class)
                    .until(d -> isToggleOn(d.findElement(byToggle)));
        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }

    private boolean isToggleOn(WebElement elmntToggleRoot) {
        String strClass = String.valueOf(elmntToggleRoot.getAttribute("class"));
        if (strClass.contains("mat-checked") || strClass.contains("mat-mdc-slide-toggle-checked")) {
            return true;
        }
        for (WebElement elmntSwitch : elmntToggleRoot.findElements(By.xpath(".//button[@role='switch'] | .//input[@type='checkbox' or @role='switch']"))) {
            if ("true".equalsIgnoreCase(elmntSwitch.getAttribute("aria-checked")) || elmntSwitch.isSelected()) {
                return true;
            }
        }
        return false;
    }

    /** Clicks Save on Appointment Settings. */
    public boolean clickSave() {
        boolean blResult = false;
        try {
            WebElement elmntSave = waitForElement(By.xpath(btnSave), 30);
            jsScrollIntoView(elmntSave);
            jsClick(elmntSave);
            System.out.println(">>> Appointment Settings Save clicked");
            blResult = true;
        } catch (Exception e) {
            System.out.println(">>> Appointment Settings Save failed :: " + e.getMessage());
        }
        return blResult;
    }

    /** Returns true when the success toast with the message (any letter case) is shown. */
    public boolean verifySuccessToast(String strMessage) {
        boolean blResult = false;
        try {
            By byToast = By.xpath(elmntToast.replace("<<REPLACEMENT>>", strMessage.toLowerCase().trim()));
            blResult = waitForElementToAppear(driver, byToast, 30);
            System.out.println(">>> Success toast '" + strMessage + "' displayed = " + blResult);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        } catch (Exception e) {
            System.out.println(">>> Success toast '" + strMessage + "' not displayed :: " + e.getMessage());
        }
        return blResult;
    }

    /** Ends the provider session (cookies and browser storage) so the next login starts on the login page. */
    public boolean signOut() {
        boolean blResult = false;
        try {
            driver.manage().deleteAllCookies();
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("window.localStorage.clear(); window.sessionStorage.clear();");
            driver.navigate().refresh();
            System.out.println(">>> ALEX provider signed out");
            blResult = true;
        } catch (Exception e) {
            System.out.println(">>> ALEX provider sign out failed :: " + e.getMessage());
        }
        return blResult;
    }

    /** Clicks Dashboard in the menu and returns true when the Dashboard page is shown. */
    public boolean clickDashboard() {
        boolean blResult = false;
        try {
            WebElement elmntDashboard = waitForElement(By.xpath(lnkDashboard), 30);
            jsScrollIntoView(elmntDashboard);
            jsClick(elmntDashboard);
            blResult = verifyDashboardPage();
        } catch (Exception e) {
            System.out.println(">>> Dashboard click failed :: " + e.getMessage());
        }
        return blResult;
    }
}
