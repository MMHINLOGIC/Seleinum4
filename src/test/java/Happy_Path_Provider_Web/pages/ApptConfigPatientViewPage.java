package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import cap.utilities.TestDataUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

import static cap.utilities.SharedDriver.strExecutionID;

/**
 * PP-APC (Appointment Configuration) - patient side checks of the provider appointment settings.
 * Covers the post-login Book Appointment page and the signed-out Easy Booking page.
 * Every check is text based and case-insensitive because the page also renders hidden (mobile) copies.
 */
public class ApptConfigPatientViewPage extends BasePage {

    public ApptConfigPatientViewPage(WebDriver driver) {
        super(driver);
    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    protected String elmntEbLoader = "//div[contains(@class,'loader-container')]";

    /* ---------- Post-login Book Appointment ---------- */
    protected String elmntSlotChips = "//div[@class='slot-start-time']//mat-chip | //mat-chip[contains(normalize-space(.),':')]";

    protected String elmntNoSlotsMessage = "//div[contains(" + lc("normalize-space(.)") + ",'no visit slots are available') or contains("
            + lc("normalize-space(.)") + ",'no slots are available') or contains(" + lc("normalize-space(.)") + ",'no phone slots') or contains("
            + lc("normalize-space(.)") + ",'no video slots')]";

    protected String btnContinue = "//div[contains(@class,'desktop-view')]//span[contains(text(),'Continue')] | //button[.//span[normalize-space()='Continue']]";

    protected String lnkTermsAndConditions = "//a[contains(" + lc("normalize-space(.)") + ",'terms & conditions') or contains(" + lc("normalize-space(.)") + ",'terms and conditions')]";

    protected String btnTermsAgree = "//button[contains(" + lc("normalize-space(.)") + ",'i agree')]";

    protected String txtReasonInput = "//input[contains(@class,'p-autocomplete-input') or @id='reasonAutoComplete']";

    protected String elmntReasonOptions = "//li[contains(@class,'p-autocomplete-item') or contains(@class,'p-autocomplete-option')]";

    /* ---------- Easy Booking (signed out) ---------- */
    protected String txtEbReason = "//input[@id='reasonAutoComplete']";

    protected String elmntEbReasonOption = "//li[contains(@class,'p-autocomplete-option')][normalize-space()='<<REPLACEMENT>>']";

    protected String elmntEbAccidentNo = "//mat-radio-button[.//label[normalize-space()='No']]//input";

    protected String elmntEbAppointmentType = "//a[@role='tab'][.//span[normalize-space()='<<REPLACEMENT>>']]";

    protected String elmntEbProviders = "//p[contains(@class,'first')]";

    protected String elmntEbSlots = "//mat-chip[contains(@class,'custom-phone-icon')][contains(normalize-space(),':')]";

    protected String elmntEbCalendarNextDates =
            "//button[contains(@class,'mat-calendar-body-active')]/ancestor::td/following::td/button[contains(@class,'mat-calendar-body-cell')][not(contains(@class,'mat-calendar-body-disabled'))]";

    protected String btnEbContinue = "//button[.//span[normalize-space()='Continue']]";

    protected String elmntEbDialogAnswer = "//mat-dialog-container//button[normalize-space()='<<REPLACEMENT>>' or .//span[normalize-space()='<<REPLACEMENT>>']]";

    protected String btnEbQuestionAnswer = "//p[contains(normalize-space(),'<<QUESTION>>')]/following::button[normalize-space()='<<ANSWER>>' or .//span[normalize-space()='<<ANSWER>>']][1]";

    protected String btnEbBookNow = "//h2[.='<<REPLACEMENT>>']/parent::div/following-sibling::div/child::div/a[text()='Book now']";

    /* ================= helpers ================= */

    /** XPath lower-case of an expression. */
    protected static String lc(String strExpression) {
        return "translate(" + strExpression + ",'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')";
    }

    /** XPath string literal that is safe for values containing a single quote. */
    protected static String literal(String strValue) {
        if (!strValue.contains("'")) {
            return "'" + strValue + "'";
        }
        return "concat('" + strValue.replace("'", "',\"'\",'") + "')";
    }

    /** Deepest element whose normalised text contains the given text (case-insensitive). */
    protected String deepestTextXpath(String strText) {
        String strLower = literal(strText.toLowerCase().replaceAll("\\s+", " ").trim());
        String strCondition = "contains(" + lc("normalize-space(.)") + "," + strLower + ")";
        return "//body//*[not(self::script) and not(self::style)][" + strCondition + "][not(*[" + strCondition + "])]";
    }

    protected void waitForPageLoad() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForElementDisappear(driver, By.xpath(elmntEbLoader));
    }

    /** First displayed element for the XPath within the timeout, or null. */
    protected WebElement findVisible(String strXpath, int inSeconds) {
        long lnEnd = System.currentTimeMillis() + inSeconds * 1000L;
        do {
            try {
                for (WebElement element : driver.findElements(By.xpath(strXpath))) {
                    if (element.isDisplayed()) {
                        return element;
                    }
                }
            } catch (Exception e) {
                // stale or re-rendered element - try again
            }
            waitForSeconds(1);
        } while (System.currentTimeMillis() < lnEnd);
        return null;
    }

    /* ================= generic text checks ================= */

    public boolean verifyTextDisplayed(String strText) {
        boolean blResult = false;
        try {
            waitForPageLoad();
            WebElement element = findVisible(deepestTextXpath(strText), 30);
            blResult = element != null;
            System.out.println(">>> APC text displayed '" + strText + "' :: " + blResult);
            if (!blResult) {
                // Diagnostic: show visible lines that start like the expected text (e.g. the message saved without
                // the execution id, split by rich-text markup, or shown only after an answer).
                String strProbe = strText.length() > 12 ? strText.substring(0, 12).toLowerCase() : strText.toLowerCase();
                Object objText = ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("return document.body.innerText;");
                StringBuilder sbLines = new StringBuilder();
                for (String strLine : String.valueOf(objText).split("\n")) {
                    if (strLine.toLowerCase().contains(strProbe) || strLine.toLowerCase().startsWith("apc")) {
                        sbLines.append("[").append(strLine.trim()).append("] ");
                    }
                }
                System.out.println(">>> APC text not found; similar visible lines :: " + sbLines);
                takeScreenshot(driver);
            }
        } catch (Exception e) {
            System.out.println("Failed to verify the text is displayed >>> :: " + strText);
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean verifyTextNotDisplayed(String strText) {
        boolean blResult = false;
        try {
            waitForPageLoad();
            WebElement element = findVisible(deepestTextXpath(strText), 5);
            blResult = element == null;
            System.out.println(">>> APC text not displayed '" + strText + "' :: " + blResult);
        } catch (Exception e) {
            System.out.println("Failed to verify the text is not displayed >>> :: " + strText);
            e.printStackTrace();
        }
        return blResult;
    }

    /** Text that the provider entered through an APC setter (the setters append the execution id). */
    public boolean verifyEnteredTextDisplayed(String strText) {
        return verifyTextDisplayed(TestDataUtil.getValue(strText).concat(strExecutionID));
    }

    /* ================= post-login Book Appointment ================= */

    public boolean isAppointmentTypeDisplayed(String strType) {
        String strLower = literal(strType.toLowerCase().trim());
        String strXpath = "//*[@role='tab' or contains(@class,'mat-tab-label') or contains(@class,'mdc-tab')][contains(" + lc("normalize-space(.)") + "," + strLower + ")]"
                + " | //mat-radio-button[contains(" + lc("normalize-space(.)") + "," + strLower + ")]"
                + " | //mat-button-toggle[contains(" + lc("normalize-space(.)") + "," + strLower + ")]";
        waitForPageLoad();
        return findVisible(strXpath, 8) != null;
    }

    public boolean verifyAppointmentTypeDisplayed(String strType, boolean blExpected) {
        boolean blResult = false;
        try {
            boolean blDisplayed = isAppointmentTypeDisplayed(strType);
            System.out.println(">>> APC appointment type '" + strType + "' displayed :: " + blDisplayed + " (expected " + blExpected + ")");
            blResult = blDisplayed == blExpected;
        } catch (Exception e) {
            System.out.println("Failed to verify the appointment type >>> :: " + strType);
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean verifySlotTimeDisplayed(String strTime, boolean blExpected) {
        boolean blResult = false;
        try {
            waitForPageLoad();
            String strTimeLower = literal(strTime.toLowerCase().replaceAll("^0", "").trim());
            String strText = lc("normalize-space(translate(.,'\u202F\u00A0','  '))");
            String strXpath = "//div[contains(@class,'slot-start-time')]//*[contains(" + strText + "," + strTimeLower + ")]"
                    + " | //mat-chip[contains(" + strText + "," + strTimeLower + ")]";
            boolean blDisplayed = findVisible(strXpath, blExpected ? 30 : 8) != null;
            System.out.println(">>> APC slot '" + strTime + "' displayed :: " + blDisplayed + " (expected " + blExpected + ")");
            blResult = blDisplayed == blExpected;
        } catch (Exception e) {
            System.out.println("Failed to verify the slot time >>> :: " + strTime);
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean verifyAnySlotDisplayed(boolean blExpected) {
        boolean blResult = false;
        try {
            waitForPageLoad();
            boolean blSlots = findVisible(elmntSlotChips, blExpected ? 30 : 8) != null;
            boolean blNoSlotMessage = findVisible(elmntNoSlotsMessage, 2) != null;
            System.out.println(">>> APC slots displayed :: " + blSlots + " | no-slot message :: " + blNoSlotMessage);
            blResult = blExpected ? blSlots : (!blSlots || blNoSlotMessage);
        } catch (Exception e) {
            System.out.println("Failed to verify the slots >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Confirmation page: the given payment option is offered and none of the other options are. */
    public boolean verifyOnlyPaymentOption(String strOption, List<String> lstNotOffered) {
        boolean blResult = false;
        try {
            waitForPageLoad();
            String strOptionXpath = "//button[contains(" + lc("normalize-space(.)") + "," + literal(strOption.toLowerCase()) + ")]"
                    + " | //span[contains(" + lc("normalize-space(.)") + "," + literal(strOption.toLowerCase()) + ")]";
            boolean blOffered = findVisible(strOptionXpath, 30) != null;
            boolean blOthersHidden = true;
            for (String strOther : lstNotOffered) {
                if (strOther.trim().isEmpty()) {
                    continue;
                }
                String strOtherXpath = "//button[contains(" + lc("normalize-space(.)") + "," + literal(strOther.toLowerCase().trim()) + ")]"
                        + " | //span[contains(" + lc("normalize-space(.)") + "," + literal(strOther.toLowerCase().trim()) + ")]";
                if (findVisible(strOtherXpath, 3) != null) {
                    System.out.println(">>> APC payment option still offered :: " + strOther);
                    blOthersHidden = false;
                }
            }
            blResult = blOffered && blOthersHidden;
        } catch (Exception e) {
            System.out.println("Failed to verify the payment options >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Clicks Continue if it can be clicked; a disabled Continue is a valid outcome for mandatory-field checks. */
    public boolean tryClickContinue() {
        try {
            waitForPageLoad();
            WebElement continueButton = findVisible(btnContinue, 15);
            if (continueButton != null) {
                jsClick(continueButton);
                waitForPageLoad();
            }
        } catch (Exception e) {
            System.out.println("Continue could not be clicked (may be disabled) >>> :: ");
        }
        return true;
    }

    /** Reason mandatory: the booking does not move to the confirmation page and a reason validation is shown. */
    public boolean verifyReasonRequiredValidation() {
        boolean blResult = false;
        try {
            waitForPageLoad();
            boolean blConfirmationReached = findVisible(lnkTermsAndConditions, 5) != null;
            String strErrorXpath = "//mat-error[contains(" + lc("normalize-space(.)") + ",'reason')]"
                    + " | //*[contains(@class,'error') or contains(@class,'invalid') or contains(@class,'text-danger')][contains(" + lc("normalize-space(.)") + ",'reason')]"
                    + " | //*[contains(" + lc("normalize-space(.)") + ",'reason') and contains(" + lc("normalize-space(.)") + ",'required')][not(*)]";
            boolean blErrorShown = findVisible(strErrorXpath, 10) != null;
            boolean blInputInvalid = false;
            WebElement reasonInput = findVisible(txtReasonInput, 3);
            if (reasonInput != null) {
                StringBuilder sbClass = new StringBuilder(String.valueOf(reasonInput.getAttribute("class")));
                for (WebElement wrapper : reasonInput.findElements(By.xpath("./ancestor::*[contains(@class,'p-autocomplete') or contains(@class,'mat-form-field')][1]"))) {
                    sbClass.append(' ').append(wrapper.getAttribute("class"));
                }
                blInputInvalid = sbClass.toString().contains("ng-invalid") || sbClass.toString().contains("p-invalid");
            }
            boolean blContinueDisabled = false;
            WebElement continueButton = findVisible(btnContinue, 2);
            if (continueButton != null) {
                for (WebElement button : continueButton.findElements(By.xpath("./ancestor-or-self::button[1]"))) {
                    blContinueDisabled = button.getAttribute("disabled") != null;
                }
            }
            System.out.println(">>> APC reason required :: confirmation reached " + blConfirmationReached + " | error " + blErrorShown
                    + " | invalid input " + blInputInvalid + " | continue disabled " + blContinueDisabled);
            // hotfix: the reason check is an 'Information - Please select reason for booking' popup
            WebElement infoPopup = findVisible("//*[contains(" + lc("normalize-space(.)") + ",'please select reason for booking')][not(*)]", 5);
            boolean blReasonPopup = infoPopup != null;
            if (blReasonPopup) {
                WebElement ok = findVisible("//button[" + lc("normalize-space(.)") + "='ok']", 5);
                if (ok != null) {
                    jsClick(ok);
                    waitForSeconds(1);
                }
                System.out.println(">>> APC reason popup shown and closed with OK");
            }
            blResult = !blConfirmationReached && (blErrorShown || blInputInvalid || blContinueDisabled || blReasonPopup);
        } catch (Exception e) {
            System.out.println("Failed to verify the reason required validation >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Opens the appointment Terms & Conditions, checks the text and agrees. */
    public boolean verifyTermsAndConditionsText(String strExpectedText) {
        boolean blResult = false;
        try {
            waitForPageLoad();
            WebElement link = findVisible(lnkTermsAndConditions, 30);
            jsClick(link);
            waitForSeconds(2);
            String strExpected = strExpectedText.replaceAll("\\s+", " ").trim();
            if (strExpected.length() > 60) {
                strExpected = strExpected.substring(0, 60).trim();
            }
            WebElement dialog = findVisible("//mat-dialog-container | //*[@role='dialog'] | //div[contains(@class,'modal-content')]"
                    + " | //h2[contains(" + lc("normalize-space(.)") + ",'terms & conditions')]/ancestor::*[.//button][1]", 20);
            String strDialogText = dialog == null ? "" : dialog.getText().replaceAll("\\s+", " ");
            // hotfix: the T&C body can load a moment after the popup opens - poll (textContent also covers hidden/scrolled text)
            for (int i = 0; i < 15 && dialog != null && !strExpected.isEmpty()
                    && !strDialogText.toLowerCase().contains(strExpected.toLowerCase()); i++) {
                waitForSeconds(1);
                try {
                    Object objText = ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("return arguments[0].textContent;", dialog);
                    strDialogText = String.valueOf(objText).replaceAll("\\s+", " ");
                } catch (Exception eStale) {
                    dialog = findVisible("//mat-dialog-container | //*[@role='dialog'] | //div[contains(@class,'modal-content')]", 3);
                }
            }
            if (!strExpected.isEmpty() && !strDialogText.toLowerCase().contains(strExpected.toLowerCase())) {
                // hotfix: the T&C text may sit outside the matched container - read the whole visible page
                String strBody = driver.findElement(By.xpath("//body")).getText().replaceAll("\\s+", " ");
                if (strBody.toLowerCase().contains(strExpected.toLowerCase())) {
                    strDialogText = strBody;
                }
            }
            blResult = !strExpected.isEmpty() && strDialogText.toLowerCase().contains(strExpected.toLowerCase());
            System.out.println(">>> APC appointment T&C contains '" + strExpected + "' :: " + blResult);
            if (!blResult) {
                System.out.println(">>> APC appointment T&C shown (first 250) :: "
                        + strDialogText.substring(0, Math.min(250, strDialogText.length())));
            }
            WebElement agree = findVisible(btnTermsAgree, 5);
            if (agree != null) {
                jsClick(agree);
                waitForSeconds(1);
            }
        } catch (Exception e) {
            System.out.println("Failed to verify the appointment Terms and Conditions >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Types the reason (as saved by AppointmentReasonPage, i.e. with the execution id) and checks the suggestion list. */
    public boolean verifyReasonOffered(String strReason, boolean blExpected) {
        boolean blResult = false;
        try {
            waitForPageLoad();
            String strFullReason = TestDataUtil.getValue(strReason).concat(strExecutionID);
            WebElement reasonInput = findVisible(txtReasonInput, 30);
            jsScrollIntoView(reasonInput);
            reasonInput.click();
            reasonInput.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
            reasonInput.sendKeys(strFullReason);
            waitForSeconds(3);
            String strOptionXpath = elmntReasonOptions + "[contains(" + lc("normalize-space(.)") + "," + literal(strFullReason.toLowerCase()) + ")]";
            boolean blOffered = findVisible(strOptionXpath, blExpected ? 20 : 6) != null;
            // LIVE-OBSERVED (18-Dec-2026, UAT 9.3.7): the list always echoes the typed text with a "+"
            // (add your own reason). When the reason is not configured for the centre it also shows
            // "NO DATA FOUND", so the echoed line alone does not mean the reason is offered.
            String strNoData = "//*[not(*)][" + lc("normalize-space(.)") + "='no data found']";
            if (blOffered && findVisible(strNoData, 2) != null) {
                System.out.println(">>> APC reason list shows NO DATA FOUND - only the typed text is echoed");
                blOffered = false;
            }
            System.out.println(">>> APC reason '" + strFullReason + "' offered :: " + blOffered + " (expected " + blExpected + ")");
            reasonInput.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
            reasonInput.sendKeys(Keys.ESCAPE);
            blResult = blOffered == blExpected;
        } catch (Exception e) {
            System.out.println("Failed to verify the appointment reason list >>> :: " + strReason);
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * A reason configured for another health centre is not in the list ("NO DATA FOUND"), but the patient can
     * still type it and add it as their own reason through the "+" line. Adds it and checks it is the chosen reason.
     */
    public boolean addTypedReasonAsOwn(String strReason) {
        boolean blResult = false;
        try {
            waitForPageLoad();
            String strFullReason = TestDataUtil.getValue(strReason).concat(strExecutionID);
            WebElement reasonInput = findVisible(txtReasonInput, 30);
            jsScrollIntoView(reasonInput);
            reasonInput.click();
            reasonInput.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
            reasonInput.sendKeys(strFullReason);
            waitForSeconds(3);
            String strOptionXpath = elmntReasonOptions + "[contains(" + lc("normalize-space(.)") + "," + literal(strFullReason.toLowerCase()) + ")]";
            WebElement addOption = findVisible(strOptionXpath, 10);
            if (addOption == null) {
                System.out.println(">>> APC typed reason '" + strFullReason + "' - no '+' line to add it");
                return false;
            }
            jsClick(addOption);
            waitForSeconds(2);
            // Chosen reason: shown outside the open list (chip or input value), case ignored
            String strChosen = "//*[not(ancestor-or-self::li)][contains(" + lc("normalize-space(.)") + "," + literal(strFullReason.toLowerCase()) + ")][not(*)]";
            boolean blChip = findVisible(strChosen, 10) != null;
            String strValue = reasonInput.getAttribute("value");
            boolean blValue = strValue != null && strValue.toLowerCase().contains(strFullReason.toLowerCase());
            blResult = blChip || blValue;
            System.out.println(">>> APC typed reason '" + strFullReason + "' added as own reason :: " + blResult
                    + " (chip=" + blChip + ", input value=" + blValue + ")");
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to add the typed appointment reason >>> :: " + strReason);
            e.printStackTrace();
        }
        return blResult;
    }

    /* ================= Easy Booking (signed out) ================= */

    /** Easy Booking disabled: either there is no Book now for the location or the booking form is not offered. */
    public boolean verifyEasyBookingUnavailable(String strLocation) {
        boolean blResult = false;
        try {
            waitForPageLoad();
            /* Same data shape as 'I click the Book Now button': SearchText;LocationTitle (title used when present). */
            List<String> lstLocation = TestDataUtil.getListOfValue(strLocation);
            String strTitle = TestDataUtil.getValue(lstLocation.get(lstLocation.size() > 1 ? 1 : 0));
            WebElement bookNow = findVisible(btnEbBookNow.replace("<<REPLACEMENT>>", strTitle), 15);
            if (bookNow == null) {
                System.out.println(">>> APC Easy Booking - no Book now for the location (unavailable)");
                return true;
            }
            jsClick(bookNow);
            waitForPageLoad();
            waitForSeconds(3);
            boolean blFormShown = findVisible(txtEbReason, 15) != null;
            System.out.println(">>> APC Easy Booking form shown after Book now :: " + blFormShown);
            blResult = !blFormShown;
        } catch (Exception e) {
            System.out.println("Failed to verify Easy Booking is unavailable >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean verifyEasyBookingFormAvailable() {
        boolean blResult = false;
        try {
            waitForPageLoad();
            blResult = findVisible(txtEbReason, 60) != null;
            System.out.println(">>> APC Easy Booking booking form available :: " + blResult);
        } catch (Exception e) {
            System.out.println("Failed to verify the Easy Booking form >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Selects the reason, answers 'Accident / Injury related?' with No when it is asked, and selects the appointment type. */
    public boolean enterEasyBookingReasonAndType(String strReason, String strType) {
        boolean blResult = false;
        try {
            waitForPageLoad();
            WebElement reason = findVisible(txtEbReason, 60);
            reason.click();
            reason.sendKeys(strReason);
            WebElement option = findVisible(elmntEbReasonOption.replace("<<REPLACEMENT>>", strReason), 30);
            jsClick(option);
            waitForSeconds(1);
            for (WebElement accidentNo : driver.findElements(By.xpath(elmntEbAccidentNo))) {
                jsClick(accidentNo);
                break;
            }
            WebElement type = findVisible(elmntEbAppointmentType.replace("<<REPLACEMENT>>", strType), 30);
            jsClick(type);
            waitForSeconds(2);
            waitForPageLoad();
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to enter the Easy Booking reason and type >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Checks the providers offered on the Easy Booking page (all must be offered, or none when blExpected is false). */
    public boolean verifyEasyBookingProviders(List<String> lstProviders, boolean blExpected) {
        boolean blResult = true;
        try {
            waitForPageLoad();
            findVisible(elmntEbProviders, 60);
            StringBuilder sbOffered = new StringBuilder();
            java.util.List<String> lstDisplayed = new java.util.ArrayList<>();
            for (WebElement provider : driver.findElements(By.xpath(elmntEbProviders))) {
                if (provider.isDisplayed()) {
                    sbOffered.append('|').append(provider.getText().trim().toLowerCase());
                    lstDisplayed.add(provider.getText().trim());
                }
            }
            String strOffered = sbOffered.append('|').toString();
            System.out.println(">>> APC Easy Booking providers offered :: " + strOffered);
            // 17/12/26 (user): doctor names as the patient sees them, ';'-joined, for the Patient test data.
            System.out.println(">>> APC Easy Booking doctors displayed (as shown) :: " + String.join(";", lstDisplayed));
            for (String strProvider : lstProviders) {
                String strName = TestDataUtil.getValue(strProvider).trim().toLowerCase();
                if (strName.isEmpty()) {
                    continue;
                }
                boolean blOffered = strOffered.contains("|" + strName + "|");
                if (blOffered != blExpected) {
                    System.out.println(">>> APC Easy Booking provider '" + strName + "' offered :: " + blOffered + " (expected " + blExpected + ")");
                    blResult = false;
                }
            }
        } catch (Exception e) {
            System.out.println("Failed to verify the Easy Booking providers >>> :: ");
            e.printStackTrace();
            blResult = false;
        }
        return blResult;
    }

    /** Selects the first provider and walks the calendar until a slot is found. */
    protected WebElement findFirstEasyBookingSlot() {
        WebElement provider = findVisible(elmntEbProviders, 60);
        if (provider != null) {
            jsClick(provider);
            waitForPageLoad();
        }
        for (int inDay = 0; inDay < 14; inDay++) {
            WebElement slot = findVisible(elmntEbSlots, 15);
            if (slot != null) {
                return slot;
            }
            WebElement next = findVisible(elmntEbCalendarNextDates, 5);
            if (next == null) {
                return null;
            }
            jsClick(next);
            waitForSeconds(3);
        }
        return null;
    }

    public boolean verifyEasyBookingSlotsAvailable() {
        boolean blResult = false;
        try {
            waitForPageLoad();
            blResult = findFirstEasyBookingSlot() != null;
            System.out.println(">>> APC Easy Booking slots available :: " + blResult);
        } catch (Exception e) {
            System.out.println("Failed to verify the Easy Booking slots >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Selects the first provider slot, clicks Continue and answers any pre-screening popup with No. */
    public boolean selectFirstEasyBookingSlotAndContinue() {
        boolean blResult = false;
        try {
            waitForPageLoad();
            WebElement slot = findFirstEasyBookingSlot();
            jsClick(slot);
            waitForSeconds(1);
            jsClick(findVisible(btnEbContinue, 30));
            WebElement preScreening = findVisible(elmntEbDialogAnswer.replace("<<REPLACEMENT>>", "No"), 8);
            if (preScreening != null) {
                jsClick(preScreening);
            }
            waitForPageLoad();
            waitForSeconds(2);
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to select the Easy Booking slot and continue >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Answers a booking question shown after Continue; the question text is the one entered by the provider (with execution id). */
    public boolean answerEasyBookingEnteredQuestion(String strAnswer, String strQuestion) {
        boolean blResult = false;
        try {
            waitForPageLoad();
            String strFullQuestion = TestDataUtil.getValue(strQuestion).concat(strExecutionID);
            WebElement answer = findVisible(btnEbQuestionAnswer.replace("<<QUESTION>>", strFullQuestion).replace("<<ANSWER>>", strAnswer), 60);
            jsClick(answer);
            waitForSeconds(2);
            waitForPageLoad();
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to answer the Easy Booking question >>> :: " + strQuestion);
            e.printStackTrace();
        }
        return blResult;
    }
}
