package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import java.util.List;

/**
 * Page object for the Provider Portal "Setup Online Payments -> Merchant Account Setup" module
 * (checklist stage 11. Online Payments, parent scenario PP-PAY-01:
 * "Activate and deactivate merchant accounts per location").
 *
 * Migration note (batch pay01, 2026-12-03): no authenticated live DOM session was available
 * for this batch, so every locator below is CONVENTION-BASED, mirroring the verified locator
 * conventions of OnlinePaymentSettingsPage (Angular Material: mat-select/@formcontrolname,
 * //span[contains(text(),'...')] menu items, //h1[contains(text(),'...')] page headers,
 * //p[contains(text(),'Changes saved successfully')] save popup and
 * //mat-progress-spinner[@role='progressbar'] spinner waits). All locators are pending live
 * certification against the deployed portal before execution.
 *
 * The page owns: merchant account setup navigation (menu -> Terms & Conditions -> Next),
 * the per-location Edit -> health centre selection -> merchant account details -> Save flow,
 * the Activate/Inactivate -> Submit Request flow, and the per-location downstream verification
 * that booking (Appointment Settings) and RRP (Repeat Script Settings) online payment options
 * are offered/hidden for the affected health centre.
 */
public class MerchantAccountSetupPage extends BasePage {

    public MerchantAccountSetupPage(WebDriver driver) {
        super(driver);
    }

    // --- Merchant Account Setup navigation (mirrors OnlinePaymentSettingsPage payment settings navigation) ---

    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'Payments')])[2]")
    protected WebElement elmntPayments;

    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'Merchant Account Setup') or contains(text(),'Merchant AC Setup')] | //*[@role='tab'][contains(normalize-space(.),'Merchant AC Setup')])[1]")
    protected WebElement elmntMerchantAccountSetup;

    @FindBy(how = How.XPATH, using = "(//h1[contains(text(),'Terms')] | //*[self::b or self::strong or self::p or self::h2 or self::h3 or self::div][starts-with(normalize-space(.),'Terms and Conditions')][string-length(normalize-space(.)) < 40])[1]")
    protected WebElement elmntTermsAndConditionsHeader;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Next')]")
    protected WebElement elmntNextButton;

    @FindBy(how = How.XPATH, using = "(//h1[contains(text(),'Merchant Account Setup') or contains(text(),'Merchant AC Setup')])[1]")
    protected WebElement elmntMerchantAccountSetupHeader;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Edit')]")
    protected WebElement elmntEditButton;

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='healthCenter']")
    protected WebElement clickHealthCentre;

    protected String elmntHealthCentreDrop = new StringBuilder().append("(//span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')])[2]").toString();

    // --- Merchant account detail fields (Angular Material form control convention) ---

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='tradingName']")
    protected WebElement elmntTradingName;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='customerId']")
    protected WebElement elmntCustomerId;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='pxPayUserId']")
    protected WebElement elmntPxPayUserId;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='pxPayKey']")
    protected WebElement elmntPxPayKey;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Save')] ")
    protected WebElement elmntSaveButton;

    @FindBy(how = How.XPATH, using = "//p[contains(text(),'Changes saved successfully')]")
    protected WebElement veriflyPopup;

    // --- Activate / Inactivate -> Submit Request ---

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Activate')]")
    protected WebElement elmntActivateButton;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Inactivate')]")
    protected WebElement elmntInactivateButton;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Submit Request')]")
    protected WebElement elmntSubmitRequestButton;

    protected String elmntRequestResultMessage = new StringBuilder().append("(//p[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')])[1]").toString();

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    // --- Appointment Settings navigation and booking payment options (mirrors OnlinePaymentSettingsPage) ---

    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'Appointments')])[2]")
    protected WebElement elmntAppointments;

    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'Appointment Settings')])[1]")
    protected WebElement elmntAppointmentSetting;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Appointment Settings')]")
    protected WebElement elmntAppointmentSettingHeader;

    @FindBy(how = How.XPATH, using = "//label[contains(text(),'Pay at Health Centre Only')]")
    protected WebElement elmntPayAtHealthCentreOnly;

    @FindBy(how = How.XPATH, using = "//label[contains(text(),'Pay Online Only')]")
    protected WebElement elmntPayOnlineOnly;

    @FindBy(how = How.XPATH, using = "//label[contains(text(),'Pay at Health Centre or Pay Online')]")
    protected WebElement elmntPayAtHealthCentreOrPayOnline;

    // --- Repeat Script Settings navigation and RRP payment options (mirrors OnlinePaymentSettingsPage) ---

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Repeat Prescriptions')]")
    protected WebElement elmntRepeatPrescription;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Repeat Script Settings')]")
    protected WebElement elmntRepeatScriptSetting;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Repeat Script Settings')]")
    protected WebElement elmntRepeatScriptSettingHeader;

    @FindBy(how = How.XPATH, using = "//label[contains(text(),'Pay at Health Centre Only')]")
    protected WebElement elmntRRPPayAtHealthCentreOnly;

    @FindBy(how = How.XPATH, using = "//label[contains(text(),'Pay Online Only')]")
    protected WebElement elmntRRPPayOnlineOnly;

    @FindBy(how = How.XPATH, using = "//label[contains(text(),'Pay at Health Centre or Pay Online')]")
    protected WebElement elmntRRPPayAtHealthCentreOrPayOnline;

    /**
     * Navigates from the expanded Setup Online Payments section into the Merchant Account Setup
     * module. Mirrors OnlinePaymentSettingsPage.clickPaymentSetting(): click the Payments
     * subsection, then the Merchant Account Setup menu item. The Terms & Conditions screen is
     * the first screen of this module per checklist PP-PAY-01 step 1.
     */
    public boolean clickMerchantAccountSetup() {
        boolean blresult = false;
        try {
            waitForElement(elmntPayments);
            jsClick(elmntPayments);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntMerchantAccountSetup);
            jsClick(elmntMerchantAccountSetup);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntTermsAndConditionsHeader);
            blresult = verifyElement(elmntTermsAndConditionsHeader);
        } catch (Exception e) {
            System.out.println("Failed to navigate to Merchant Account Setup >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    /**
     * Accepts the Merchant Account Setup Terms & Conditions screen and clicks Next
     * (checklist PP-PAY-01 step 1: "Merchant Account Setup -> T&Cs -> Next").
     */
    public boolean acceptTermsAndClickNext() {
        boolean blresult = false;
        try {
            waitForElement(elmntTermsAndConditionsHeader);
            if (isElementDisplayed(elmntNextButton, 5)) {
                jsScrollIntoView(elmntNextButton);
                jsClick(elmntNextButton);
            } else {
                System.out.println(">>> No Next button on the Merchant AC Setup terms; opening the Account Setup tab");
                jsClick(driver.findElement(By.xpath("(//*[@role='tab'][contains(translate(normalize-space(.),'ACOUNTSEP','acountsep'),'account setup')] | //span[normalize-space(text())='Account Setup'])[1]")));
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            for (int inTry = 0; inTry < 20 && !blresult; inTry++) {
                for (WebElement e : driver.findElements(By.xpath("//*[self::h1 or self::h2 or self::h3 or self::mat-card-title or @role='tab'][contains(translate(normalize-space(.),'MERCHANT','merchant'),'merchant')] | //button[contains(translate(normalize-space(.),'EDIT','edit'),'edit')]"))) {
                    try { if (e.isDisplayed()) { blresult = true; System.out.println(">>> Merchant Account Setup page shown :: " + e.getText()); break; } } catch (Exception ignore) { }
                }
                if (!blresult) waitForSeconds(1);
            }
            if (!blresult) {
                takeScreenshot(driver);
                System.out.println(">>> Merchant page headings :: " + driver.findElements(By.xpath("//h1 | //h2 | //h3 | //*[@role='tab'] | //button")).stream().filter(x -> { try { return x.isDisplayed(); } catch (Exception y) { return false; } }).map(x -> x.getText().trim()).reduce("", (a, b) -> a + " | " + b) + " :: url " + driver.getCurrentUrl());
            }
        } catch (Exception e) {
            System.out.println("Failed to accept Merchant Account Setup T&Cs and click Next >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    /**
     * Clicks Edit on the Merchant Account Setup page. Mirrors
     * OnlinePaymentSettingsPage.clickEditButton() (refresh fallback when Edit is not
     * immediately displayed).
     */
    public boolean clickEditButton() {
        boolean blresult = false;
        try {
            waitForSeconds(4);
            if (!verifyElement(elmntEditButton)) {
                driver.navigate().refresh();
                waitForSeconds(2);
            }
            jsScrollIntoView(elmntEditButton);
            waitForElement(elmntEditButton);
            jsClick(elmntEditButton);
            waitForElement(elmntMerchantAccountSetupHeader);
            blresult = verifyElement(elmntMerchantAccountSetupHeader);
        } catch (Exception e) {
            System.out.println("Failed to click Edit on Merchant Account Setup >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    /**
     * Selects the health centre / location in the merchant account edit form. Mirrors
     * OnlinePaymentSettingsPage.clickHealthCenterLocation(String). The action is verified by
     * the spinner wait only (this method is reused across the merchant account, Appointment
     * Settings and Repeat Script Settings edit forms, which have different page headers).
     */
    public boolean selectHealthCentre(String strdata) {
        boolean blresult = false;
        try {
            waitForSeconds(3);
            jsScrollIntoView(clickHealthCentre);
            waitForElement(clickHealthCentre);
            jsClick(clickHealthCentre);
            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntHealthCentreDrop.replace("<<REPLACEMENT>>", strdata)));
            jsClick(elmntEntriesFromHealthCentre);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = true;
        } catch (Exception e) {
            System.out.println("Failed to select health centre on Merchant Account Setup >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    /**
     * Enters the merchant account details for the selected health centre / location
     * (checklist PP-PAY-01 step 2: "trading name, customer ID, PxPay user ID and key,
     * Windcave details").
     * Semicolon list contract of the owning data key (documented in
     * docs/migration/batches/pay01/testdata-append.json):
     *   index 0 = trading name
     *   index 1 = Windcave customer ID
     *   index 2 = PxPay user ID
     *   index 3 = PxPay key
     * NOTE: PxPay user ID / key are payment gateway credentials. Values are resolved at runtime
     * from the testdata workbook and are never hardcoded or logged here. No screenshot is taken
     * while these fields are populated.
     */
    public boolean enterMerchantAccountDetails(List<String> lstDetails) {
        boolean blresult = false;
        try {
            if (lstDetails == null || lstDetails.size() < 4) {
                System.out.println("Merchant account details data must contain 4 fields (trading name; customer ID; PxPay user ID; PxPay key) >>> :: " + (lstDetails == null ? "null" : lstDetails.size()));
                return false;
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            enterValue(elmntTradingName, lstDetails.get(0));
            enterValue(elmntCustomerId, lstDetails.get(1));
            enterValue(elmntPxPayUserId, lstDetails.get(2));
            enterValue(elmntPxPayKey, lstDetails.get(3));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = verifyElement(elmntMerchantAccountSetupHeader);
        } catch (Exception e) {
            System.out.println("Failed to enter merchant account details >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    /**
     * User rule (24/12/26, feature 31): don't enter any merchant/card details - only verify that every field
     * (trading name, customer ID, PxPay user ID, PxPay key) is displayed and already filled. Nothing is typed or
     * saved. Values are payment credentials: only filled yes/no and the length are logged, and no screenshot is taken.
     */
    public boolean verifyMerchantAccountDetailsDisplayed() {
        boolean blresult = true;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            String[] arrLabels = {"Trading Name", "Customer ID", "PxPay User ID", "PxPay Key"};
            WebElement[] arrFields = {elmntTradingName, elmntCustomerId, elmntPxPayUserId, elmntPxPayKey};
            for (int i = 0; i < arrFields.length; i++) {
                boolean blShown = false;
                boolean blFilled = false;
                int inLength = 0;
                try {
                    jsScrollIntoView(arrFields[i]);
                    blShown = arrFields[i].isDisplayed();
                    String strValue = arrFields[i].getAttribute("value");
                    inLength = strValue == null ? 0 : strValue.trim().length();
                    blFilled = inLength > 0;
                } catch (Exception eField) {
                    System.out.println(">>> Merchant field '" + arrLabels[i] + "' not found :: " + eField.getClass().getSimpleName());
                }
                System.out.println(">>> Merchant field '" + arrLabels[i] + "' displayed = " + blShown + " | filled = " + blFilled
                        + " (length " + inLength + ")");
                blresult = blresult && blShown && blFilled;
            }
            System.out.println(">>> All merchant account details displayed and filled = " + blresult);
        } catch (Exception e) {
            System.out.println("Failed to verify merchant account details >>> :: ");
            e.printStackTrace();
            blresult = false;
        }
        return blresult;
    }

    /**
     * LIVE-OBSERVED (24/12/26, feature 31 fx1, app 9.3.7): Merchant AC Setup shows a Health centre dropdown and, under
     * it, one row per location (name, address, 'Activated' badge, edit icon). The edit icon opens the details form on
     * the right (Trading Name, Customer Id, PxPay User Id, PxPay Key, ...). There is no 'Merchant Account Setup' h1.
     * For every location row: open it with the edit icon, verify the details are displayed and filled, then CANCEL
     * (nothing is typed or saved).
     */
    /**
     * LIVE-OBSERVED (24/12/26, feature 31 fx2): there is no mat-select[@formcontrolname='healthCenter'] on 9.3.7 Merchant
     * AC Setup; the 'Health centre' dropdown already shows the provider's health centre. Keep it when it already shows
     * the wanted one; otherwise open the dropdown under the 'Health centre' label and pick the option.
     */
    public boolean selectMerchantHealthCentre(String strHealthCentre) {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            String strSelect = "(//mat-select[ancestor::mat-form-field[.//mat-label[contains(translate(normalize-space(.),'HEALTCNR','healtcnr'),'health centre')]]]"
                    + " | //mat-select[contains(translate(@aria-label,'HEALTCNR','healtcnr'),'health centre')] | //mat-select)[1]";
            java.util.List<WebElement> lstSelect = driver.findElements(By.xpath(strSelect));
            String strShown = lstSelect.isEmpty() ? "" : lstSelect.get(0).getText().trim();
            System.out.println(">>> Merchant health centre shown :: '" + strShown + "' | wanted :: '" + strHealthCentre + "'");
            if (strShown.contains(strHealthCentre)) {
                return true;
            }
            if (lstSelect.isEmpty()) {
                takeScreenshot(driver);
                return false;
            }
            jsScrollIntoView(lstSelect.get(0));
            jsClick(lstSelect.get(0));
            WebElement elmntOption = waitForElement(By.xpath("(//mat-option[contains(normalize-space(.),'" + strHealthCentre + "')])[1]"));
            jsClick(elmntOption);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            blresult = lstSelect.get(0).getText().contains(strHealthCentre)
                    || driver.findElement(By.xpath(strSelect)).getText().contains(strHealthCentre);
            System.out.println(">>> Merchant health centre selected = " + blresult);
        } catch (Exception e) {
            System.out.println("Failed to select the merchant health centre >>> :: " + e.getMessage());
            takeScreenshot(driver);
        }
        return blresult;
    }

    public boolean verifyMerchantAccountDetailsForAllLocations() {
        boolean blresult = true;
        int inChecked = 0;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            String strBadge = "//*[normalize-space(text())='Activated' or normalize-space(text())='Inactivated'"
                    + " or normalize-space(text())='Inactive' or normalize-space(text())='Not Activated' or normalize-space(text())='Deactivated']";
            for (int inWait = 0; inWait < 20 && driver.findElements(By.xpath(strBadge)).isEmpty(); inWait++) {
                waitForSeconds(1);
            }
            int inRows = driver.findElements(By.xpath(strBadge)).size();
            System.out.println(">>> Merchant location rows found :: " + inRows);
            if (inRows == 0) {
                takeScreenshot(driver);
                return false;
            }
            for (int i = 1; i <= inRows; i++) {
                WebElement elmntBadge = driver.findElement(By.xpath("(" + strBadge + ")[" + i + "]"));
                // The location row = nearest ancestor that also holds the edit icon.
                WebElement elmntRow = elmntBadge.findElement(By.xpath("./ancestor::*[.//*[self::mat-icon or self::button or self::img"
                        + " or local-name()='svg' or contains(@class,'edit')]][1]"));
                String strRow = elmntRow.getText().replace("\n", " | ").trim();
                java.util.List<WebElement> lstIcons = elmntRow.findElements(By.xpath(".//*[self::button or self::mat-icon or self::img"
                        + " or local-name()='svg' or contains(@class,'edit')][not(ancestor::*[self::button or self::mat-icon])]"));
                if (lstIcons.isEmpty()) {
                    System.out.println(">>> No edit icon in merchant row :: " + strRow);
                    blresult = false;
                    continue;
                }
                WebElement elmntEdit = lstIcons.get(lstIcons.size() - 1);
                jsScrollIntoView(elmntEdit);
                jsClick(elmntEdit);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                boolean blForm = false;
                for (int inWait = 0; inWait < 15 && !blForm; inWait++) {
                    try { blForm = elmntTradingName.isDisplayed(); } catch (Exception eWait) { waitForSeconds(1); }
                }
                System.out.println(">>> Merchant location " + i + "/" + inRows + " :: " + strRow + " :: details form opened = " + blForm);
                boolean blDetails = blForm && verifyMerchantAccountDetailsDisplayed();
                blresult = blresult && blDetails;
                inChecked++;
                // Leave the form without saving.
                for (WebElement elmntCancel : driver.findElements(By.xpath("//button[contains(translate(normalize-space(.),'CANEL','canel'),'cancel')]"))) {
                    try {
                        if (elmntCancel.isDisplayed()) {
                            jsClick(elmntCancel);
                            waitForElementDisappear(driver, By.xpath(elmntSpinner));
                            waitForSeconds(1);
                            break;
                        }
                    } catch (Exception eCancel) {
                        // re-rendered
                    }
                }
            }
            System.out.println(">>> Merchant locations checked :: " + inChecked + " | all details displayed and filled = " + blresult);
            blresult = blresult && inChecked > 0;
        } catch (Exception e) {
            System.out.println("Failed to verify the merchant account details of the locations >>> :: ");
            e.printStackTrace();
            blresult = false;
        }
        return blresult;
    }

    /**
     * Saves the merchant account details. Mirrors OnlinePaymentSettingsPage.ClickSaveButton()
     * including the "Changes saved successfully" popup verification.
     */
    public boolean clickSaveButton() {
        boolean blresult = false;
        try {
            jsScrollIntoView(elmntSaveButton);
            waitForElement(elmntSaveButton);
            jsClick(elmntSaveButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(veriflyPopup);
            blresult = verifyElement(veriflyPopup);
        } catch (Exception e) {
            System.out.println("Failed to save merchant account details >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    /**
     * Activates the merchant account and submits the request
     * (checklist PP-PAY-01 step 3: "Activate -> Submit Request").
     * NOTE: this mutates live payment configuration for the selected location.
     */
    public boolean clickActivateAndSubmitRequest() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntActivateButton);
            waitForElementClickable(elmntActivateButton);
            jsClick(elmntActivateButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntSubmitRequestButton);
            waitForElementClickable(elmntSubmitRequestButton);
            jsClick(elmntSubmitRequestButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = verifyElement(elmntMerchantAccountSetupHeader);
        } catch (Exception e) {
            System.out.println("Failed to Activate and Submit Request for merchant account >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    /**
     * Deactivates the merchant account and submits the request
     * (checklist PP-PAY-01 step 3: "Inactivate -> Submit Request").
     * NOTE: this mutates live payment configuration for the selected location.
     */
    public boolean clickInactivateAndSubmitRequest() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntInactivateButton);
            waitForElementClickable(elmntInactivateButton);
            jsClick(elmntInactivateButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntSubmitRequestButton);
            waitForElementClickable(elmntSubmitRequestButton);
            jsClick(elmntSubmitRequestButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = verifyElement(elmntMerchantAccountSetupHeader);
        } catch (Exception e) {
            System.out.println("Failed to Inactivate and Submit Request for merchant account >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    /**
     * Verifies the merchant account activation result message, e.g. the checklist expected
     * "'PxPay and PxPost account validated'; activation success" for PP-PAY-01.01/.02.
     * The expected message text is resolved from the testdata workbook by the step definition.
     */
    public boolean verifyMerchantAccountRequestResult(String strExpectedMessage) {
        boolean blresult = false;
        try {
            WebElement elmntResultMessage = waitForElement(By.xpath(elmntRequestResultMessage.replace("<<REPLACEMENT>>", strExpectedMessage)));
            blresult = verifyElement(elmntResultMessage);
        } catch (Exception e) {
            System.out.println("Failed to verify merchant account request result message >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    /**
     * Navigates to the Appointment Settings edit form and selects the given health centre,
     * ready for the booking payment options verification.
     * Mirrors OnlinePaymentSettingsPage.clickAppointmentSetting() navigation.
     */
    private boolean openAppointmentSettingsForHealthCentre(String strHealthCentre) {
        boolean blresult = false;
        try {
            waitForSeconds(3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntAppointments);
            waitForElement(elmntAppointments);
            jsClick(elmntAppointments);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntAppointmentSetting);
            waitForElement(elmntAppointmentSetting);
            jsClick(elmntAppointmentSetting);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAppointmentSettingHeader);
            blresult = verifyElement(elmntAppointmentSettingHeader);
            jsScrollIntoView(elmntEditButton);
            waitForElement(elmntEditButton);
            jsClick(elmntEditButton);
            blresult = blresult && selectHealthCentre(strHealthCentre);
        } catch (Exception e) {
            System.out.println("Failed to open Appointment Settings for health centre >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    /**
     * Navigates to the Repeat Script Settings edit form and selects the given health centre,
     * ready for the RRP payment options verification.
     * Mirrors OnlinePaymentSettingsPage.clickRepeatScriptSetting() navigation.
     */
    private boolean openRepeatScriptSettingsForHealthCentre(String strHealthCentre) {
        boolean blresult = false;
        try {
            waitForElement(elmntRepeatPrescription);
            click(elmntRepeatPrescription);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntRepeatScriptSetting);
            waitForElement(elmntRepeatScriptSetting);
            jsClick(elmntRepeatScriptSetting);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntRepeatScriptSettingHeader);
            blresult = verifyElement(elmntRepeatScriptSettingHeader);
            jsScrollIntoView(elmntEditButton);
            waitForElement(elmntEditButton);
            jsClick(elmntEditButton);
            blresult = blresult && selectHealthCentre(strHealthCentre);
        } catch (Exception e) {
            System.out.println("Failed to open Repeat Script Settings for health centre >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    /**
     * PP-PAY-01 step 4 (activate variants): verifies that the appointment booking payment
     * options are offered for the given health centre after merchant account activation,
     * i.e. the pay-online choices are displayed alongside the pay-at-health-centre choice
     * (expected: "online pay offered at X/Y").
     */
    public boolean verifyAppointmentPaymentOptionsDisplayedAtLocation(String strHealthCentre) {
        boolean blresult = false;
        try {
            blresult = openAppointmentSettingsForHealthCentre(strHealthCentre);
            waitForElement(elmntPayOnlineOnly);
            blresult = blresult && verifyElement(elmntPayOnlineOnly);
            blresult = blresult && verifyElement(elmntPayAtHealthCentreOrPayOnline);
            System.out.println("Successfully verified appointment booking payment options are displayed for the health centre");
        } catch (Exception e) {
            System.out.println("Appointment booking payment options are not displayed for the health centre >>> :: ");
            e.printStackTrace();
            blresult = false;
        }
        return blresult;
    }

    /**
     * PP-PAY-01 step 4 (deactivate variants): verifies that the appointment booking online
     * payment options are hidden for the given health centre after merchant account
     * deactivation (expected: "Online payment options hidden at X/Y") - only the
     * pay-at-health-centre choice remains.
     */
    public boolean verifyAppointmentPaymentOptionsHiddenAtLocation(String strHealthCentre) {
        boolean blresult = false;
        try {
            blresult = openAppointmentSettingsForHealthCentre(strHealthCentre);
            boolean blPayOnlineOnlyHidden = !verifyElement(elmntPayOnlineOnly);
            boolean blPayAtCentreOrOnlineHidden = !verifyElement(elmntPayAtHealthCentreOrPayOnline);
            blresult = blresult && blPayOnlineOnlyHidden && blPayAtCentreOrOnlineHidden && verifyElement(elmntPayAtHealthCentreOnly);
            System.out.println("Successfully verified appointment booking online payment options are hidden for the health centre");
        } catch (Exception e) {
            System.out.println("Failed to verify hidden appointment booking payment options >>> :: ");
            e.printStackTrace();
            blresult = false;
        }
        return blresult;
    }

    /**
     * PP-PAY-01 step 4 (activate variants): verifies that the RRP payment options are offered
     * for the given health centre after merchant account activation
     * (expected: "online pay offered at X/Y").
     */
    public boolean verifyRRPPaymentOptionsDisplayedAtLocation(String strHealthCentre) {
        boolean blresult = false;
        try {
            blresult = openRepeatScriptSettingsForHealthCentre(strHealthCentre);
            waitForElement(elmntRRPPayOnlineOnly);
            blresult = blresult && verifyElement(elmntRRPPayOnlineOnly);
            blresult = blresult && verifyElement(elmntRRPPayAtHealthCentreOrPayOnline);
            System.out.println("Successfully verified RRP payment options are displayed for the health centre");
        } catch (Exception e) {
            System.out.println("RRP payment options are not displayed for the health centre >>> :: ");
            e.printStackTrace();
            blresult = false;
        }
        return blresult;
    }

    /**
     * PP-PAY-01 step 4 (deactivate variants): verifies that the RRP online payment options
     * are hidden for the given health centre after merchant account deactivation - only the
     * pay-at-health-centre choice remains (mirrors the assertion family of
     * OnlinePaymentSettingsPage.veriflyOnlyShowPayHealthCentreOptions()).
     */
    public boolean verifyRRPPaymentOptionsHiddenAtLocation(String strHealthCentre) {
        boolean blresult = false;
        try {
            blresult = openRepeatScriptSettingsForHealthCentre(strHealthCentre);
            boolean blPayOnlineOnlyHidden = !verifyElement(elmntRRPPayOnlineOnly);
            boolean blPayAtCentreOrOnlineHidden = !verifyElement(elmntRRPPayAtHealthCentreOrPayOnline);
            blresult = blresult && blPayOnlineOnlyHidden && blPayAtCentreOrOnlineHidden && verifyElement(elmntRRPPayAtHealthCentreOnly);
            System.out.println("Successfully verified RRP online payment options are hidden for the health centre");
        } catch (Exception e) {
            System.out.println("Failed to verify hidden RRP payment options >>> :: ");
            e.printStackTrace();
            blresult = false;
        }
        return blresult;
    }
}
