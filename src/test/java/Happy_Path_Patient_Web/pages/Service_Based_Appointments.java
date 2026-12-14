package Happy_Path_Patient_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Service based ALEX appointments (11_Service_Based_Alex_Appointments.feature): new page actions for this feature.
 * <p>

 * retries, and verify the saved rule after reloading the page. Used by the "Alex Provider - Enable booking Rule B" and
 * "Alex Provider - Restore booking Rule A after Rule B" scenarios.
 * <p>
 * Sign in, Setup Modules &gt; Appointments, Edit, health centre selection, Save and the success toast are reused from
 * {@link Alex_Provider_Settings}.
 * Page methods return booleans; assertions are in the step layer.
 */
public class Service_Based_Appointments extends BasePage {

    /** Provider Appointment Settings actions reused by the booking-rule flow (same shared driver). */
    private final Alex_Provider_Settings providerSettings;

    public Service_Based_Appointments(WebDriver driver) {
        super(driver);
        providerSettings = new Alex_Provider_Settings(driver);
    }

    // ---------- Locators ----------

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    /* Booking rule radio on Appointment Settings, e.g. "Rule B: ..." (mat-radio-button, or the label's radio container). */
    protected String rdoBookingRule = "(//mat-radio-button[.//label[contains(normalize-space(.),'<<REPLACEMENT>>')]]"
            + " | //label[contains(normalize-space(.),'<<REPLACEMENT>>')]/ancestor::*[.//input[@type='radio']][1])[1]";

    protected String rdoInput = ".//input[@type='radio']";

    /* Settings toggle by its label, e.g. "Enable Service Based Appointments" (label span follows the mat-slide-toggle). */
    protected String tglSetting = "(//span[normalize-space(text())='<<REPLACEMENT>>']/preceding-sibling::mat-slide-toggle[1]"
            + " | //mat-slide-toggle[contains(normalize-space(.),'<<REPLACEMENT>>')])[1]";

    protected String strServiceBasedToggle = "Enable Service Based Appointments";

    /* Provider Messages: tab row INBOX / DRAFT / SENT MESSAGES / ARCHIVE / SETTINGS (Dec 2026; the old 'Sent' link is gone). */
    protected String tabProviderMessages = "//*[self::a or self::span or self::div or @role='tab']"
            + "[translate(normalize-space(text()),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='<<REPLACEMENT>>']";

    /* A message subject in a messages list (any element whose own text contains the subject). */
    protected String elmntMessageSubject = "//*[not(self::script) and not(self::style) and not(self::input)][text()[contains(normalize-space(.),'<<REPLACEMENT>>')]]";

    /* Patient Dashboard > New Messages card: "<date>, <sender>" heading followed by the subject. */
    protected String elmntDashboardNewMessage = "//h5[contains(normalize-space(.),'<<DATE>>') and contains(normalize-space(.),'<<SENDER>>')]"
            + "/following-sibling::p[contains(normalize-space(.),'<<SUBJECT>>')]";

    // ---------- Booking rules (ALEX provider, Appointment Settings) ----------

    /**
     * Selects the booking rule (e.g. "Rule B") on Appointment Settings and saves it, retrying when it does not stick.
     * Expects Edit to be clicked and the health centre selected (first attempt). Each retry refreshes the page,
     * clicks Edit and selects the health centre again.
     * Already selected: verified only, no Save. Otherwise: select > Save > success toast > rule still selected.
     */
    public boolean selectBookingRuleAndSave(String strHealthCentre, String strRule, String strSuccessMessage, int intAttempts) {
        By byRule = By.xpath(rdoBookingRule.replace("<<REPLACEMENT>>", strRule));
        for (int intAttempt = 1; intAttempt <= intAttempts; intAttempt++) {
            try {
                if (intAttempt > 1) {
                    System.out.println(">>> Booking rule '" + strRule + "' not saved, retry " + intAttempt + " of " + intAttempts);
                    if (!reopenAppointmentSettingsInEdit(strHealthCentre)) {
                        continue;
                    }
                }
                WebElement elmntRule = waitForElement(byRule, 30);
                jsScrollIntoView(elmntRule);
                if (isRadioSelected(elmntRule)) {
                    System.out.println(">>> Booking rule already selected - verified :: " + strRule);
                    return true;
                }
                if (isRadioDisabled(elmntRule)) {
                    // LIVE-OBSERVED (14/12/26 run): with 'Enable Service Based Appointments' on, the booking rule radios
                    // are greyed out in Edit mode and a click does nothing. Retrying cannot help.
                    takeScreenshot(driver);
                    System.out.println(">>> Booking rule is disabled on Appointment Settings (greyed out), cannot select :: " + strRule);
                    return false;
                }
                List<WebElement> lstInput = elmntRule.findElements(By.xpath(rdoInput));
                jsClick(lstInput.isEmpty() ? elmntRule : lstInput.get(0));
                if (!isRuleSelectedWithin(byRule, 10)) {
                    System.out.println(">>> Booking rule radio did not select :: " + strRule);
                    continue;
                }
                System.out.println(">>> Booking rule selected :: " + strRule);
                takeScreenshot(driver);
                if (!providerSettings.clickSave() || !providerSettings.verifySuccessToast(strSuccessMessage)) {
                    continue;
                }
                // The page re-renders read-only after Save: poll the freshly located radio.
                if (isRuleSelectedWithin(byRule, 20)) {
                    System.out.println(">>> Booking rule saved :: " + strRule);
                    return true;
                }
            } catch (Exception e) {
                System.out.println(">>> Booking rule attempt " + intAttempt + " failed :: " + strRule + " :: " + e.getMessage());
            }
        }
        takeScreenshot(driver);
        System.out.println(">>> Booking rule not saved after " + intAttempts + " attempts :: " + strRule);
        return false;
    }

    /**
     * Verifies the saved booking rule: reloads Appointment Settings, selects the health centre (Edit) and checks the
     * rule radio is selected.
     */
    public boolean verifyBookingRuleSaved(String strHealthCentre, String strRule) {
        try {
            if (!reopenAppointmentSettingsInEdit(strHealthCentre)) {
                return false;
            }
            By byRule = By.xpath(rdoBookingRule.replace("<<REPLACEMENT>>", strRule));
            jsScrollIntoView(waitForElement(byRule, 30));
            boolean blResult = isRuleSelectedWithin(byRule, 10);
            takeScreenshot(driver);
            System.out.println(">>> Booking rule '" + strRule + "' saved and selected = " + blResult);
            return blResult;
        } catch (Exception e) {
            System.out.println(">>> Booking rule not verified :: " + strRule + " :: " + e.getMessage());
        }
        return false;
    }

    /**
     * Service based flow: booking rules do not apply. Expects Edit clicked and the health centre selected. Returns true
     * when 'Enable Service Based Appointments' is on and the booking rule radio (e.g. "Rule B") is disabled.
     */
    public boolean verifyBookingRuleNotApplicableInServiceBasedFlow(String strRule) {
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntToggle = waitForElement(By.xpath(tglSetting.replace("<<REPLACEMENT>>", strServiceBasedToggle)), 30);
            jsScrollIntoView(elmntToggle);
            boolean blServiceBasedOn = isToggleOn(elmntToggle);
            System.out.println(">>> '" + strServiceBasedToggle + "' on = " + blServiceBasedOn);

            WebElement elmntRule = waitForElement(By.xpath(rdoBookingRule.replace("<<REPLACEMENT>>", strRule)), 30);
            jsScrollIntoView(elmntRule);
            boolean blRuleDisabled = isRadioDisabled(elmntRule);
            takeScreenshot(driver);
            System.out.println(">>> Booking rule '" + strRule + "' disabled (not applicable) = " + blRuleDisabled);
            return blServiceBasedOn && blRuleDisabled;
        } catch (Exception e) {
            System.out.println(">>> Booking rule applicability not verified :: " + strRule + " :: " + e.getMessage());
        }
        return false;
    }

    // ---------- Messages: provider sends one message, patient sees it on the Dashboard ----------

    /**
     * Subject as sent in this run: the resolved test-data subject plus this run's execution code
     * (MessagesPage.enterSubjectDoctor appends SharedDriver.strExecutionID, e.g. "Dashboard Msg Testing10-XDEAQJEK").
     */
    public String getSubjectSentInThisRun(String strSubject) {
        String strCode = cap.utilities.SharedDriver.strExecutionID == null ? "" : cap.utilities.SharedDriver.strExecutionID;
        return strSubject.trim() + strCode;
    }

    /** Provider Messages: clicks the SENT MESSAGES tab and checks the message sent in this run is listed. */
    public boolean verifyProviderSentMessage(String strSubjectSentInThisRun) {
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            By byTab = By.xpath(tabProviderMessages.replace("<<REPLACEMENT>>", "SENT MESSAGES"));
            if (!isAnyVisible(byTab, 30)) {
                System.out.println(">>> Provider Messages - SENT MESSAGES tab not shown :: " + driver.getCurrentUrl());
                takeScreenshot(driver);
                return false;
            }
            jsClick(firstVisible(byTab));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            By bySubject = By.xpath(elmntMessageSubject.replace("<<REPLACEMENT>>", strSubjectSentInThisRun));
            boolean blResult = isAnyVisible(bySubject, 30);
            if (blResult) {
                jsScrollIntoView(firstVisible(bySubject));
            }
            takeScreenshot(driver);
            System.out.println(">>> Provider Sent Messages shows '" + strSubjectSentInThisRun + "' = " + blResult);
            return blResult;
        } catch (Exception e) {
            System.out.println(">>> Provider sent message not verified :: " + strSubjectSentInThisRun + " :: " + e.getMessage());
        }
        return false;
    }

    /**
     * Patient Dashboard > New Messages card: today's message from the sender with the subject sent in this run.
     * (DashboardPage.verifyMessagesInDashboard leaves out the run's execution code, so an older message of the same day
     * also matched.)
     */
    public boolean verifyDashboardNewMessage(String strSender, String strSubjectSentInThisRun) {
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            String strToday = java.time.LocalDate.now(java.time.ZoneId.of("Pacific/Auckland"))
                    .format(java.time.format.DateTimeFormatter.ofPattern("dd MMM yyyy", java.util.Locale.ENGLISH));
            By byMessage = By.xpath(elmntDashboardNewMessage.replace("<<DATE>>", strToday)
                    .replace("<<SENDER>>", strSender.trim()).replace("<<SUBJECT>>", strSubjectSentInThisRun));
            // LIVE-OBSERVED (14/12/26 run): the card did not list the message just sent (it showed an older run's
            // message), so refresh the Dashboard and look again before failing.
            boolean blResult = isAnyVisible(byMessage, 20);
            for (int intRefresh = 1; !blResult && intRefresh <= 4; intRefresh++) {
                System.out.println(">>> Dashboard New Messages card shows :: " + getNewMessagesCardText()
                        + " :: refresh " + intRefresh + " of 4");
                driver.navigate().refresh();
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                blResult = isAnyVisible(byMessage, 30);
            }
            if (blResult) {
                jsScrollIntoView(firstVisible(byMessage));
            } else {
                System.out.println(">>> Dashboard New Messages card shows :: " + getNewMessagesCardText());
            }
            takeScreenshot(driver);
            System.out.println(">>> Dashboard New Messages shows " + strToday + ", " + strSender.trim() + " :: '" + strSubjectSentInThisRun + "' = " + blResult);
            return blResult;
        } catch (Exception e) {
            System.out.println(">>> Dashboard new message not verified :: " + strSubjectSentInThisRun + " :: " + e.getMessage());
        }
        return false;
    }

    // ---------- Helpers ----------

    /** Text of the Dashboard New Messages card entries ("date, sender | subject"), for the log. */
    private String getNewMessagesCardText() {
        StringBuilder sb = new StringBuilder();
        try {
            for (WebElement elmntHeading : driver.findElements(By.xpath("//h5[following-sibling::p][contains(.,', ')]"))) {
                List<WebElement> lstSubject = elmntHeading.findElements(By.xpath("following-sibling::p[1]"));
                sb.append("[").append(elmntHeading.getText().trim()).append(" | ")
                        .append(lstSubject.isEmpty() ? "" : lstSubject.get(0).getText().trim()).append("] ");
            }
        } catch (Exception e) {
            sb.append("(not read: ").append(e.getMessage()).append(")");
        }
        return sb.toString().trim();
    }

    /** True when any element matching the locator is visible within the given seconds. */
    private boolean isAnyVisible(By by, int inSeconds) {
        for (int i = 0; i < inSeconds * 2; i++) {
            if (firstVisible(by) != null) {
                return true;
            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
        return false;
    }

    /** First visible element matching the locator, or null. */
    private WebElement firstVisible(By by) {
        for (WebElement elmnt : driver.findElements(by)) {
            try {
                if (elmnt.isDisplayed()) {
                    return elmnt;
                }
            } catch (Exception ignored) {
                // stale element: try the next one
            }
        }
        return null;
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

    /**
     * Reloads Appointment Settings, clicks Edit, selects the health centre, then clicks Edit again: selecting the health
     * centre reloads its settings read-only (booking rules greyed out), so Edit is needed again before choosing a rule.
     */
    private boolean reopenAppointmentSettingsInEdit(String strHealthCentre) {
        driver.navigate().refresh();
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return providerSettings.verifyAppointmentSettingsPage()
                && providerSettings.clickEdit()
                && providerSettings.selectHealthCentre(strHealthCentre)
                && providerSettings.clickEdit();
    }

    private boolean isRuleSelectedWithin(By byRule, int inSeconds) {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(inSeconds))
                    .ignoring(StaleElementReferenceException.class)
                    .ignoring(NoSuchElementException.class)
                    .until(d -> isRadioSelected(d.findElement(byRule)));
        } catch (TimeoutException e) {
            return false;
        }
    }

    private boolean isRadioDisabled(WebElement elmntRadioRoot) {
        String strClass = String.valueOf(elmntRadioRoot.getAttribute("class"));
        if (strClass.contains("mat-radio-disabled") || strClass.contains("mat-mdc-radio-disabled")) {
            return true;
        }
        for (WebElement elmntInput : elmntRadioRoot.findElements(By.xpath(rdoInput))) {
            if (!elmntInput.isEnabled() || elmntInput.getAttribute("disabled") != null) {
                return true;
            }
        }
        return false;
    }

    private boolean isRadioSelected(WebElement elmntRadioRoot) {
        String strClass = String.valueOf(elmntRadioRoot.getAttribute("class"));
        if (strClass.contains("mat-radio-checked") || strClass.contains("mat-mdc-radio-checked")) {
            return true;
        }
        for (WebElement elmntInput : elmntRadioRoot.findElements(By.xpath(rdoInput))) {
            if (elmntInput.isSelected() || "true".equalsIgnoreCase(elmntInput.getAttribute("aria-checked"))) {
                return true;
            }
        }
        return false;
    }

//    Test==================================
}
