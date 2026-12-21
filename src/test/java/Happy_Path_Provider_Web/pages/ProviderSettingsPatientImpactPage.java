package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

/**
 * Patient-portal side checks for provider settings (group SVC: PP-VCS-01.06,
 * PP-RRP-01.12, PP-SSR-04.02/.03/.04).
 *
 * The provider settings pages own the configuration; this page only reads the
 * patient portal after the existing patient WebSteps have logged the patient in
 * and opened the right screen (Inbox, Repeat Medication, Book Appointment).
 *
 * LOCATOR NOTE: authored without a live DOM session. Locators are text based
 * (case-insensitive via translate()) or reuse the verified patient-portal
 * conventions (formcontrolname='MessageBody', mat-dialog-container, mat-option
 * spans). They are execution-pending until certified against the live UI.
 */
public class ProviderSettingsPatientImpactPage extends BasePage {

    public ProviderSettingsPatientImpactPage(WebDriver driver) {
        super(driver);
    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";

    /** Any visible element whose own text contains the value (case-insensitive). */
    protected String elmntTextContains = "//*[not(self::script) and not(self::style)][contains(translate(normalize-space(text()),'"
            + UPPER + "','" + LOWER + "'),'<<REPLACEMENT>>')]";

    /** Patient RRP request reason / message box (verified patient convention). */
    protected String elmntRrpReasonTextarea = "//textarea[@formcontrolname='MessageBody']";

    /** Terms and conditions link/button on the appointment confirmation step. */
    protected String elmntTermsLink = "//*[self::a or self::span or self::button][contains(translate(normalize-space(.),'"
            + UPPER + "','" + LOWER + "'),'terms')]";

    /** Inbox row (card or table row) that contains the given subject text. */
    protected String elmntInboxRowBySubject = "(//*[self::tr or self::mat-card or self::mat-list-item or self::li or self::div[contains(@class,'row')]]"
            + "[.//*[contains(translate(normalize-space(text()),'" + UPPER + "','" + LOWER + "'),'<<REPLACEMENT>>')]])[1]";

    /** Book Appointment link/button inside an opened recall reminder message. */
    protected String elmntBookFromMessage = "(//*[self::a or self::button or self::span][contains(translate(normalize-space(.),'"
            + UPPER + "','" + LOWER + "'),'book')][not(ancestor::nav)][not(ancestor::mat-sidenav)])[last()]";

    protected String elmntBookAppointmentHeader = "//*[self::h1 or self::h2 or self::h3 or self::span or self::b]"
            + "[contains(translate(normalize-space(text()),'" + UPPER + "','" + LOWER + "'),'book appointment')"
            + " or contains(translate(normalize-space(text()),'" + UPPER + "','" + LOWER + "'),'book an appointment')]";

    private String lower(String strValue) {
        return strValue == null ? "" : strValue.trim().toLowerCase();
    }

    /** True when an element containing the text is displayed within the given seconds. */
    public boolean isTextDisplayed(String strText, int inSeconds) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = waitForElementToAppear(driver, By.xpath(elmntTextContains.replace("<<REPLACEMENT>>", lower(strText))), inSeconds);
        } catch (Exception e) {
            blResult = false;
        }
        return blResult;
    }

    /** Closes an open mat-select / overlay panel (Escape) so the next field can be used. */
    public boolean closeOpenDropdownOverlay() {
        boolean blResult = false;
        try {
            new Actions(driver).sendKeys(Keys.ESCAPE).perform();
            waitForSeconds(1);
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // PP-RRP-01.12: reason is optional on the patient New RRP request.
    // ------------------------------------------------------------------

    /**
     * The reason / message box must not be marked required (no required /
     * aria-required attribute, no '*' on its label).
     */
    public boolean verifyRrpReasonFieldIsOptional() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntReason = waitForElement(By.xpath(elmntRrpReasonTextarea));
            jsScrollIntoView(elmntReason);
            String strRequired = elmntReason.getAttribute("required");
            String strAriaRequired = elmntReason.getAttribute("aria-required");
            boolean blNotRequired = (strRequired == null || strRequired.equalsIgnoreCase("false"))
                    && (strAriaRequired == null || strAriaRequired.equalsIgnoreCase("false"));
            List<WebElement> lstRequiredMarker = driver.findElements(By.xpath(elmntRrpReasonTextarea
                    + "/ancestor::mat-form-field//*[contains(@class,'required-marker')]"));
            blResult = blNotRequired && lstRequiredMarker.isEmpty();
            System.out.println("RRP reason required attribute >>> " + strRequired + " aria-required >>> " + strAriaRequired
                    + " required markers >>> " + lstRequiredMarker.size());
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the RRP reason field is optional >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // PP-VCS-01.06: provider configured VC details on the confirmation step.
    // ------------------------------------------------------------------

    /**
     * Verifies every configured text is shown on the appointment confirmation
     * step; opens the terms and conditions popup first when the texts are not
     * already visible.
     */
    public boolean verifyVideoConsultationDetailsOnConfirmation(List<String> lstTexts) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            if (!lstTexts.isEmpty() && !isTextDisplayed(lstTexts.get(0), 5)) {
                // LIVE-OBSERVED (21-Dec-2026, feature 23 S10 re4): the first visible 'terms' match was the outer
                // "I accept the Terms & Conditions ..." label, so the popup never opened. Click the innermost
                // 'Terms & Conditions' link (never the footer 'Terms of Use'), with an Actions-click retry.
                String strLowerDot = "translate(normalize-space(.),'" + UPPER + "','" + LOWER + "')";
                List<WebElement> lstTerms = new java.util.ArrayList<>(driver.findElements(By.xpath(
                        "//*[self::a or self::span or self::button][contains(" + strLowerDot + ",'terms') and contains(" + strLowerDot + ",'conditions')]"
                        + "[not(.//*[contains(" + strLowerDot + ",'terms')])]")));
                lstTerms.addAll(driver.findElements(By.xpath(elmntTermsLink + "[not(contains(" + strLowerDot + ",'terms of use'))]")));
                for (int inTry = 0; inTry < 2 && !isTextDisplayed(lstTexts.get(0), 2); inTry++) {
                    for (WebElement elmntTerms : lstTerms) {
                        try {
                            if (!elmntTerms.isDisplayed()) continue;
                            jsScrollIntoView(elmntTerms);
                            if (inTry == 0) jsClick(elmntTerms);
                            else new org.openqa.selenium.interactions.Actions(driver).moveToElement(elmntTerms).click().perform();
                            System.out.println(">>> VC terms link clicked (try " + (inTry + 1) + ") :: " + elmntTerms.getTagName() + " '" + elmntTerms.getText() + "'");
                            waitForElementDisappear(driver, By.xpath(elmntSpinner));
                            break;
                        } catch (Exception ignored) { }
                    }
                }
                for (WebElement dlg : driver.findElements(By.xpath("//mat-dialog-container | //*[@role='dialog']"))) {
                    try { if (dlg.isDisplayed()) System.out.println(">>> VC terms popup text :: " + dlg.getText().replaceAll("\\s+", " ").substring(0, Math.min(400, dlg.getText().replaceAll("\\s+", " ").length()))); } catch (Exception ignored) { }
                }
            }
            // LIVE-OBSERVED (21-Dec-2026, feature 23 S10 re6): the Terms & Conditions popup shows the VC texts inside an
            // iframe (the dialog's own text is only 'Terms & Conditions I AGREE CANCEL'). Read the iframe body as well.
            StringBuilder sbFrameText = new StringBuilder();
            for (WebElement frame : driver.findElements(By.xpath("//mat-dialog-container//iframe | //*[@role='dialog']//iframe"))) {
                try {
                    if (!frame.isDisplayed()) continue;
                    driver.switchTo().frame(frame);
                    sbFrameText.append(' ').append(driver.findElement(By.tagName("body")).getText());
                } catch (Exception ignored) {
                } finally {
                    driver.switchTo().defaultContent();
                }
            }
            String strFrameText = sbFrameText.toString().replaceAll("\\s+", " ");
            if (!strFrameText.trim().isEmpty()) System.out.println(">>> VC terms popup frame text :: " + strFrameText.substring(0, Math.min(400, strFrameText.length())));
            blResult = true;
            for (String strText : lstTexts) {
                boolean blFound = strFrameText.contains(strText) || isTextDisplayed(strText, 10);
                System.out.println("VC detail '" + strText + "' displayed on confirmation >>> " + blFound);
                blResult = blResult && blFound;
            }
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the Video Consultation details on the confirmation step >>> :: ");
            e.printStackTrace();
            blResult = false;
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // PP-SSR-04.02/.03/.04: recall reminder message in the patient Inbox.
    // ------------------------------------------------------------------

    /** True when an Inbox row with the subject is displayed within the given seconds. */
    public boolean isInboxMessageDisplayed(String strSubject, int inSeconds) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = waitForElementToAppear(driver,
                    By.xpath(elmntInboxRowBySubject.replace("<<REPLACEMENT>>", lower(strSubject))), inSeconds);
            takeScreenshot(driver);
        } catch (Exception e) {
            blResult = false;
        }
        return blResult;
    }

    /** Opens the Inbox message with the subject and checks the message view shows the subject. */
    public boolean openInboxMessage(String strSubject) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntRow = waitForElement(By.xpath(elmntInboxRowBySubject.replace("<<REPLACEMENT>>", lower(strSubject))), 30);
            jsScrollIntoView(elmntRow);
            WebElement elmntSubject = elmntRow.findElement(By.xpath(".//*[contains(translate(normalize-space(text()),'"
                    + UPPER + "','" + LOWER + "'),'" + lower(strSubject) + "')]"));
            jsClick(elmntSubject);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = isTextDisplayed(strSubject, 15);
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to open the Inbox message >>> :: " + strSubject);
            e.printStackTrace();
        }
        return blResult;
    }

    /** Clicks the Book Appointment link of the opened recall reminder and checks Book Appointment opens. */
    public boolean clickBookAppointmentFromOpenedMessage() {
        boolean blResult = false;
        try {
            int inWindowsBefore = driver.getWindowHandles().size();
            WebElement elmntBook = waitForElement(By.xpath(elmntBookFromMessage), 20);
            jsScrollIntoView(elmntBook);
            jsClick(elmntBook);
            waitForSeconds(3);
            if (driver.getWindowHandles().size() > inWindowsBefore) {
                focusWindow(driver.getWindowHandles().size());
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = waitForElementToAppear(driver, By.xpath(elmntBookAppointmentHeader), 30)
                    || driver.getCurrentUrl().toLowerCase().contains("appointment");
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to open Book Appointment from the recall reminder message >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // PP-RRP-02.05: select an urgency by (part of) its text, e.g. "48 Hours".
    // ------------------------------------------------------------------

    protected String drpRrpScriptUrgency = "//mat-select[@formcontrolname='ScriptUrgency']";

    protected String optRrpScriptUrgency = "(//mat-option//span[contains(normalize-space(text()),'<<REPLACEMENT>>')])[1]";

    /** Opens the Script Urgency drop down and selects the first option that contains the text. */
    public boolean selectRrpScriptUrgencyContaining(String strUrgency) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntUrgency = waitForElement(By.xpath(drpRrpScriptUrgency));
            jsScrollIntoView(elmntUrgency);
            jsClick(elmntUrgency);
            WebElement elmntOption = waitForElement(By.xpath(optRrpScriptUrgency.replace("<<REPLACEMENT>>", strUrgency.trim())));
            jsClick(elmntOption);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = elmntUrgency.getText().contains(strUrgency.trim());
            System.out.println("Selected RRP urgency >>> " + elmntUrgency.getText());
        } catch (Exception e) {
            System.out.println("RRP urgency not selected >>> :: " + strUrgency);
            e.printStackTrace();
        }
        return blResult;
    }
}
