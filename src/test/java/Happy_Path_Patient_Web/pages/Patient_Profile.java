package Happy_Path_Patient_Web.pages;

import cap.common.BasePage;
import cap.utilities.EmailOtp;
import cap.utilities.TestDataUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.time.Instant;
import java.util.List;

/**
 * Profile: View Profile edit and CSC / HUHC card details (HP-ACC-01) and Change Email Address (HP-ACC-02.02).
 * Only Work Phone is edited on View Profile: the Mobile number and the Preferred Name must not be changed.
 *
 * NOT VERIFIED LIVE: the View Profile edit/save controls, the card detail labels and the Change Email form are
 * located by visible text and need a check on the first run.
 */
public class Patient_Profile extends BasePage {

    public Patient_Profile(WebDriver driver) {
        super(driver);
    }

    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";
    protected String btnHeaderProfile = "//button[contains(@class,'mobile-sm-profile-icon')][normalize-space()='Profile'] | //button[@mattooltip='Profile']";
    protected String elmntProfileMenuItem = "//div[contains(@class,'mat-mdc-menu-panel')]//*[self::span or self::a or self::button][contains(normalize-space(),'<<REPLACEMENT>>')]";
    protected String elmntPageHeading = "//h1[contains(normalize-space(),'<<REPLACEMENT>>')]";
    protected String btnByText = "//button[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'<<REPLACEMENT>>')]";
    protected String txtWorkPhone = "//input[@formcontrolname='WorkPhone']";
    protected String elmntSuccess = "//h4[contains(text(),'Success!')] | //*[contains(@class,'toast')][contains(.,'success') or contains(.,'Success')]";
    protected String elmntCardSection = "//*[contains(normalize-space(),'<<REPLACEMENT>>')][not(*[contains(normalize-space(),'<<REPLACEMENT>>')])]/ancestor::*[self::mat-card or self::div][1]";
    protected String txtNewEmail = "(//form//input[@type='email' or contains(@placeholder,'mail')])[1]";
    protected String txtConfirmEmail = "(//form//input[@type='email' or contains(@placeholder,'mail')])[2]";
    protected String txtPassword = "//form//input[@type='password']";
    protected String txtVerificationCode = "//input[contains(@placeholder,'code') or contains(@placeholder,'Code') or @maxlength='6']";

    /* Work Phone value saved in this run, checked again after re-login. */
    private String strSavedWorkPhone = "";

    /** Opens Profile > View Profile (also named Update Profile). */
    public boolean openViewProfile() {
        openProfileMenuItem("Profile");
        return waitForElementToAppear(driver, By.xpath(elmntPageHeading.replace("<<REPLACEMENT>>", "Profile")), 60);
    }

    /** Edits Work Phone on View Profile (a new value for this run) and saves. */
    public boolean updateWorkPhone(String strWorkPhonePrefix) {
        clickButtonIfShown("edit");
        WebElement workPhone = waitForElement(By.xpath(txtWorkPhone), 30);
        jsScrollIntoView(workPhone);
        strSavedWorkPhone = strWorkPhonePrefix + String.valueOf(System.currentTimeMillis()).substring(7);
        workPhone.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        workPhone.sendKeys(strSavedWorkPhone);
        if (!clickButtonIfShown("save") && !clickButtonIfShown("update")) {
            return false;
        }
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        boolean blSaved = waitForElementToAppear(driver, By.xpath(elmntSuccess), 30);
        clickButtonIfShown("ok");
        System.out.println(">>> Work Phone saved :: " + strSavedWorkPhone + " = " + blSaved);
        return blSaved;
    }

    /** Returns true when the card section (e.g. Community Services Card) shows every expected label (holder, number, start, expiry). */
    public boolean verifyCardDetails(String strCard, List<String> lstLabels) {
        List<WebElement> lstSection = driver.findElements(By.xpath(elmntCardSection.replace("<<REPLACEMENT>>", strCard)));
        if (lstSection.isEmpty()) {
            System.out.println(">>> Card section not found :: " + strCard);
            return false;
        }
        jsScrollIntoView(lstSection.get(0));
        String strText = lstSection.get(0).getText().toLowerCase();
        boolean blAll = true;
        for (String strLabel : lstLabels) {
            boolean blShown = strText.contains(strLabel.trim().toLowerCase());
            System.out.println(">>> " + strCard + " :: " + strLabel + " = " + blShown);
            blAll = blAll && blShown;
        }
        return blAll;
    }

    /** Returns true when View Profile still shows the Work Phone saved in this run (after re-login). */
    public boolean verifySavedWorkPhone() {
        WebElement workPhone = waitForElement(By.xpath(txtWorkPhone), 30);
        String strShown = workPhone.getAttribute("value");
        System.out.println(">>> Work Phone after re-login :: " + strShown + " (saved " + strSavedWorkPhone + ")");
        return !strSavedWorkPhone.isEmpty() && strSavedWorkPhone.equals(strShown);
    }

    /**
     * Profile > Change Email Address: enters the new email, confirms it and the password, clicks Change and enters
     * the 6-digit code (from the mailbox when it is configured, otherwise the PATIENT_OTP test data).
     */
    public boolean changeEmailAddress(String strNewEmail, String strPassword) {
        openProfileMenuItem("Change Email");
        Instant codeRequestedAfter = Instant.now();
        typeInto(txtNewEmail, strNewEmail);
        typeInto(txtConfirmEmail, strNewEmail);
        typeInto(txtPassword, strPassword);
        if (!clickButtonIfShown("change")) {
            return false;
        }
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        if (waitForElementToAppear(driver, By.xpath(txtVerificationCode), 60)) {
            String strCode = EmailOtp.isConfigured() ? EmailOtp.fetchLatestCode(codeRequestedAfter) : TestDataUtil.getValue("&PATIENT_OTP&");
            driver.findElement(By.xpath(txtVerificationCode)).sendKeys(strCode);
            if (!clickButtonIfShown("verify") && !clickButtonIfShown("confirm") && !clickButtonIfShown("submit")) {
                clickButtonIfShown("continue");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }
        boolean blChanged = waitForElementToAppear(driver, By.xpath(elmntSuccess), 60);
        clickButtonIfShown("ok");
        System.out.println(">>> Email changed to " + strNewEmail + " = " + blChanged);
        return blChanged;
    }

    /* ----------------------------------- helpers ----------------------------------- */

    private void openProfileMenuItem(String strItem) {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        for (WebElement profile : driver.findElements(By.xpath(btnHeaderProfile))) {
            if (profile.isDisplayed()) {
                jsClick(profile);
                break;
            }
        }
        waitForSeconds(1);
        jsClick(waitForElement(By.xpath(elmntProfileMenuItem.replace("<<REPLACEMENT>>", strItem)), 30));
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForSeconds(2);
    }

    private void typeInto(String strXpath, String strValue) {
        WebElement input = waitForElement(By.xpath(strXpath), 30);
        input.clear();
        input.sendKeys(strValue);
    }

    /* Clicks the first visible, enabled button whose text contains the given lower-case text. */
    private boolean clickButtonIfShown(String strText) {
        for (WebElement button : driver.findElements(By.xpath(btnByText.replace("<<REPLACEMENT>>", strText)))) {
            if (button.isDisplayed() && button.isEnabled()) {
                jsScrollIntoView(button);
                jsClick(button);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                return true;
            }
        }
        return false;
    }
}
