package Happy_Path_Patient_Web.pages;

import cap.common.BasePage;
import cap.utilities.EmailOtp;
import cap.utilities.TestDataUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.time.Instant;
import java.util.ArrayList;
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
    /* "Profile >" entry of the header Profile menu that opens the profile submenu (exact text, not "Update Profile"). */
    protected String elmntProfileSubmenuTrigger = "//div[contains(@class,'mat-mdc-menu-panel')]//*[self::button or @role='menuitem'][normalize-space()='Profile' or .//span[normalize-space(text())='Profile']]";
    protected String elmntPageHeading ="//h1[contains(normalize-space(),'<<REPLACEMENT>>')]";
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
        // The submenu item is "Update Profile" (Dec 2026); "View Profile" is no longer listed.
        openProfileMenuItem("Update Profile");
        return waitForElementToAppear(driver, By.xpath(elmntPageHeading.replace("<<REPLACEMENT>>", "Profile")), 60);
    }

    /** Edits Work Phone on View Profile (a new value for this run) and saves. */
    public boolean updateWorkPhone(String strWorkPhonePrefix) {
        clickButtonIfShown("edit");
        WebElement workPhone = waitForElement(By.xpath(txtWorkPhone), 30);
        jsScrollIntoView(workPhone);
        // LIVE-OBSERVED (14-15/12/26 runs): the field adds "(+64)" itself and shows "Please enter a valid work phone
        // number." for generated numbers (09xxxxxx, 9xxxxxxx, 21469196xx). A full number from the feature (e.g. the
        // valid 2109137528) is used as it is; a short prefix is still padded to 10 digits from the clock.
        String strValue = strWorkPhonePrefix.trim().replaceAll("[^0-9]", "");
        if (strValue.length() >= 9) {
            strSavedWorkPhone = strValue;
        } else {
            String strPrefix = strValue.replaceFirst("^0+", "");
            String strClock = String.valueOf(System.currentTimeMillis());
            strSavedWorkPhone = strPrefix + strClock.substring(strClock.length() - (10 - strPrefix.length()));
        }
        String strCurrent = String.valueOf(workPhone.getAttribute("value")).replaceAll("[^0-9]", "");
        if (strCurrent.endsWith(strSavedWorkPhone)) {
            // Same number already saved (fixed test-data value): nothing to change, Save would stay disabled.
            System.out.println(">>> Work Phone already " + strSavedWorkPhone + " - verified, no save needed");
            return true;
        }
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

    /* Card section on Update Profile: the card's own label/heading (exact or "Card (CSC)" style text, not the grey
       Information banner sentence) and the nearest block around it that holds the card fields. */
    protected String elmntCardBlock = "//*[not(ancestor-or-self::*[contains(normalize-space(.),'cannot be edited') and contains(normalize-space(.),'contact your health centre')][not(.//input)])]"
            + "[starts-with(normalize-space(text()),'<<REPLACEMENT>>')][string-length(normalize-space(text())) < 60]"
            + "/ancestor::*[self::mat-card or self::div or self::section or self::fieldset][.//input][1]";

    /**
     * CSC / HUHC card on Update Profile (read only): when the patient already has the card details (holder, number,
     * start date, expiry) they are verified. The patient cannot add them (the health centre must), so when they are
     * missing the step fails with that reason and nothing is typed.
     * lstDetails: holder name;card number;start date (dd/MM/yy);expiry date (dd/MM/yy).
     */
    public boolean verifyOrAddCardDetails(String strCard, List<String> lstDetails) {
        return verifyOrAddCardDetails(strCard, lstDetails, 1);
    }

    private boolean verifyOrAddCardDetails(String strCard, List<String> lstDetails, int intAttempt) {
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // LIVE-OBSERVED (15/12/26 run): the card name is also in the grey Information banner, so the card is read
            // from the form fields whose label names it (e.g. "CSC Number", "Community Services Card Expiry").
            String strShown = getCardFieldsText(strCard);
            WebElement block = firstVisible(By.xpath(elmntCardBlock.replace("<<REPLACEMENT>>", strCard)));
            if (block != null) {
                jsScrollIntoView(block);
                strShown = strShown + " || " + getBlockTextAndValues(block);
            }
            System.out.println(">>> " + strCard + " fields on Update Profile :: " + (strShown.isBlank() ? "(none found)" : strShown));
            takeScreenshot(driver);
            if (containsAll(strShown, lstDetails, strCard)) {
                System.out.println(">>> " + strCard + " details already added - verified");
                return true;
            }
            // LIVE-OBSERVED (15/12/26 run): Update Profile says CSC and HUHC details "cannot be edited. For any updates
            // to these fields, please contact your health centre." - the patient cannot add them, so nothing is typed
            // here (the surrounding form also holds Preferred Name / Mobile, which must never be edited).
            boolean blCardShown = lstDetails.size() > 1 && strShown.contains(lstDetails.get(1).trim());
            if (blCardShown) {
                System.out.println(">>> " + strCard + " is on the patient's profile, but some details differ from the test data"
                        + " (see the '= false' lines above) :: expected " + lstDetails);
            } else {
                System.out.println(">>> " + strCard + " details not on the patient's profile. CSC/HUHC are read-only for the"
                        + " patient - the health centre must add them :: expected " + lstDetails);
            }
            return false;
        } catch (StaleElementReferenceException e) {
            // The profile re-renders after Save (Work Phone): read the card section again.
            if (intAttempt < 3) {
                System.out.println(">>> " + strCard + " section re-rendered, reading again (" + intAttempt + ")");
                waitForSeconds(2);
                return verifyOrAddCardDetails(strCard, lstDetails, intAttempt + 1);
            }
            System.out.println(">>> " + strCard + " section kept re-rendering :: " + e.getMessage());
        } catch (Exception e) {
            System.out.println(">>> " + strCard + " verify failed :: " + e.getMessage());
            takeScreenshot(driver);
        }
        return false;
    }

    /* Read only: "label = value" of every form field whose label names the card, plus short texts naming it
       (outside the Information banner) with the text that follows them. Scrolls the first one into view. */
    private String getCardFieldsText(String strCard) {
        List<String> lstKeys = new ArrayList<>();
        lstKeys.add(strCard);
        if (strCard.toLowerCase().contains("community")) {
            lstKeys.add("CSC");
            lstKeys.add("Community Services");
        } else if (strCard.toLowerCase().contains("high use")) {
            lstKeys.add("HUHC");
            lstKeys.add("High Use");
        }
        StringBuilder sb = new StringBuilder();
        boolean blScrolled = false;
        for (String strKey : lstKeys) {
            String strField = "//mat-form-field[.//mat-label[contains(normalize-space(.),'" + strKey + "')] or .//label[contains(normalize-space(.),'" + strKey + "')]]";
            for (WebElement field : driver.findElements(By.xpath(strField))) {
                if (!blScrolled) {
                    jsScrollIntoView(field);
                    blScrolled = true;
                }
                String strLabel = field.findElements(By.xpath(".//mat-label | .//label")).isEmpty() ? ""
                        : field.findElements(By.xpath(".//mat-label | .//label")).get(0).getText().trim();
                List<WebElement> lstInput = field.findElements(By.xpath(".//input | .//textarea | .//mat-select"));
                String strValue = lstInput.isEmpty() ? field.getText()
                        : (lstInput.get(0).getTagName().equals("mat-select") ? lstInput.get(0).getText() : lstInput.get(0).getAttribute("value"));
                sb.append("[").append(strLabel).append(" = ").append(String.valueOf(strValue).trim()).append("] ");
            }
            String strText = "//*[not(self::script) and not(self::p)][contains(normalize-space(text()),'" + strKey + "')][string-length(normalize-space(.)) < 80]";
            for (WebElement text : driver.findElements(By.xpath(strText))) {
                if (!blScrolled && text.isDisplayed()) {
                    jsScrollIntoView(text);
                    blScrolled = true;
                }
                List<WebElement> lstNext = text.findElements(By.xpath("following-sibling::*[1]"));
                sb.append("[").append(text.getText().trim()).append(lstNext.isEmpty() ? "" : " :: " + lstNext.get(0).getText().trim()).append("] ");
            }
        }
        return sb.toString().replaceAll("\\s+", " ").trim();
    }

    /* Visible text of the block plus the values of its inputs (field values are not part of getText()). */
    private String getBlockTextAndValues(WebElement block) {
        StringBuilder sb = new StringBuilder(block.getText());
        for (WebElement input : block.findElements(By.xpath(".//input"))) {
            String strValue = input.getAttribute("value");
            if (strValue != null && !strValue.isBlank()) {
                sb.append(" | ").append(strValue);
            }
        }
        return sb.toString().replaceAll("\\s+", " ");
    }

    /* True when every detail is shown; dates also match as dd/MM/yyyy and d MMM yyyy. */
    private boolean containsAll(String strShown, List<String> lstDetails, String strCard) {
        String strText = strShown.toLowerCase();
        boolean blAll = true;
        for (String strDetail : lstDetails) {
            boolean blShown = false;
            for (String strForm : dateForms(strDetail.trim())) {
                blShown = blShown || strText.contains(strForm.toLowerCase());
            }
            System.out.println(">>> " + strCard + " :: " + strDetail.trim() + " = " + blShown);
            blAll = blAll && blShown;
        }
        return blAll;
    }

    /* The detail itself and, for a dd/MM/yy date, its dd/MM/yyyy and d MMM yyyy forms. */
    private List<String> dateForms(String strDetail) {
        List<String> lstForms = new ArrayList<>();
        lstForms.add(strDetail);
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("^(\\d{1,2})/(\\d{1,2})/(\\d{2})$").matcher(strDetail);
        if (m.matches()) {
            java.time.LocalDate date = java.time.LocalDate.of(2000 + Integer.parseInt(m.group(3)), Integer.parseInt(m.group(2)), Integer.parseInt(m.group(1)));
            lstForms.add(date.format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")));
            lstForms.add(date.format(java.time.format.DateTimeFormatter.ofPattern("d MMM yyyy", java.util.Locale.ENGLISH)));
            lstForms.add(date.format(java.time.format.DateTimeFormatter.ofPattern("dd MMM yyyy", java.util.Locale.ENGLISH)));
        }
        return lstForms;
    }

    /* Value typed into a card field: dates as dd/MM/yyyy (datepicker inputs), anything else unchanged. */
    private String toFieldValue(String strDetail, WebElement input) {
        List<String> lstForms = dateForms(strDetail);
        return lstForms.size() > 1 ? lstForms.get(1) : strDetail;
    }

    /** Returns true when View Profile still shows the Work Phone saved in this run (after re-login). */
    public boolean verifySavedWorkPhone() {
        WebElement workPhone = waitForElement(By.xpath(txtWorkPhone), 30);
        String strShown = workPhone.getAttribute("value");
        System.out.println(">>> Work Phone after re-login :: " + strShown + " (saved " + strSavedWorkPhone + ")");
        // The field shows the number with its "(+64)" prefix: compare the digits.
        return !strSavedWorkPhone.isEmpty() && String.valueOf(strShown).replaceAll("[^0-9]", "").endsWith(strSavedWorkPhone);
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
        // LIVE-OBSERVED (14/12/26 run): the header Profile menu is nested - Simple Mode / Profile > / Two-Step
        // Verification / Sign Out; Change Password, Change Email Address, Update Profile, ... are in the Profile >
        // submenu. Open the submenu first when the item is not shown yet.
        By byItem = By.xpath(elmntProfileMenuItem.replace("<<REPLACEMENT>>", strItem));
        WebElement item = firstVisible(byItem);
        if (item == null) {
            WebElement profileSubmenu = firstVisible(By.xpath(elmntProfileSubmenuTrigger));
            if (profileSubmenu != null) {
                mouseOver(profileSubmenu);
                jsClick(profileSubmenu);
                waitForSeconds(1);
            }
            for (int i = 0; i < 20 && item == null; i++) {
                item = firstVisible(byItem);
                if (item == null) {
                    waitForSeconds(1);
                }
            }
        }
        jsClick(item != null ? item : waitForElement(byItem, 10));
        System.out.println(">>> Profile menu item clicked :: " + strItem);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForSeconds(2);
    }

    /* First visible element for the locator, or null. */
    private WebElement firstVisible(By by) {
        for (WebElement element : driver.findElements(by)) {
            try {
                if (element.isDisplayed()) {
                    return element;
                }
            } catch (Exception ignored) {
                // re-rendered
            }
        }
        return null;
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
