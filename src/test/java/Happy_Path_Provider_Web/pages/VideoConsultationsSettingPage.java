package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class VideoConsultationsSettingPage extends BasePage {

    public VideoConsultationsSettingPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(how = How.XPATH, using = "//span[text()='Appointments']")
    protected WebElement elmntAppointments;

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    @FindBy(how = How.XPATH, using = "//span[text()='Video Consultation Settings']")
    protected WebElement elmntVideoConsultationSetting;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Edit')]")
    protected WebElement elmntAppointmentSettingEditButton;

    @FindBy(how = How.XPATH, using = "//span[text()='Video Consultation Settings']")
    protected WebElement elmntVideoConsultationSettingHeader;

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='healthCenter']")
    protected WebElement elmntHealthCentre;

    protected String elmntHealthCentreDrop = new StringBuilder().append("(//span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')])[1]").toString();

    @FindBy(how = How.XPATH, using = "//i[@class='icon-video']")
    protected WebElement elmntVideoAppointmentHeader;

    @FindBy(how = How.XPATH, using = "//i[@class='icon-video']")
    protected WebElement elmntVideoAppointmentIcons;

    @FindBy(how = How.XPATH, using = "(//mat-radio-group[@formcontrolname='enableVC']//label)[1]")
    protected WebElement elmntEnableVideoConsultationyesButton;

    @FindBy(how = How.XPATH, using = "(//mat-radio-group[@formcontrolname='enableVC']//label)[2]")
    protected WebElement elmntEnableVideoConsultationNoButton;

    @FindBy(how = How.XPATH, using = "(//mat-radio-group[@formcontrolname='allowFacetoFaceVC']//label)[1]")
    protected WebElement elmntfacetofaceappointmentVideoConsultationYesButton;

    @FindBy(how = How.XPATH, using = "(//mat-radio-group[@formcontrolname='allowFacetoFaceVC']//label)[2]")
    protected WebElement elmntfacetofaceappointmentVideoConsultationNoButton;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Save')]")
    protected WebElement elmntVideoConsultationSaveButton;

    @FindBy(how = How.XPATH, using = "//p[contains(text(),'Changes saved successfully')]")
    protected WebElement elmntSavedSuccessfulyPopup;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'On Demand Video Consultation Settings')]")
    protected WebElement elmntOnDemandVideoconsultationsSettingstab;

    @FindBy(how = How.XPATH, using = "//div[contains(text(),' Enable On Demand Video Consultations')]")
    protected WebElement elmntOnDemandVideoconsultationsSettingsHeader;

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='serviceName']")
    protected WebElement elmntServicecategory;

    @FindBy(how = How.XPATH, using = "(//mat-radio-group[@formcontrolname='ondemandVCEnable']//label)[1]")
    protected WebElement elmntOnDemandVideoConsultationsYesRadioButton;

    @FindBy(how = How.XPATH, using = "//div[@class='k-content ProseMirror']//p")
    protected WebElement EnterMessageText;

    @FindBy(how = How.XPATH, using = "//iframe[@class='k-iframe']")
    protected WebElement EnterMessageTextIframe;


    @FindBy(how = How.XPATH, using = "(//mat-radio-group[@formcontrolname='ondemandVCEnable']//label)[2]")
    protected WebElement elmntOnDemandVideoConsultationsNoRadioButton;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'SMS Video Invite Settings')]")
    protected WebElement elmntSMSVideoInviteSettingsSettingstab;

    @FindBy(how = How.XPATH, using = "//div[contains(text(),'Enable SMS Video Invite')]")
    protected WebElement elmntSMSVideoInviteSettingsHeader;

    @FindBy(how = How.XPATH, using = "(//mat-radio-group[@formcontrolname='enableSMSVideoInvite']//label)[1]")
    protected WebElement elmntSMSVideoInviteYesRadioButton;

    @FindBy(how = How.XPATH, using = "(//mat-radio-group[@formcontrolname='enableSMSVideoInvite']//label)[2]")
    protected WebElement elmntSMSVideoInviteNoRadioButton;


    public boolean clickVideoConsultatonsSettingPage() {
        boolean blresult = false;
        try {
            jsScrollIntoView(elmntAppointments);
            waitForElement(elmntAppointments);
            click(elmntAppointments);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntVideoConsultationSetting);
            waitForElement(elmntVideoConsultationSetting);
            jsClick(elmntVideoConsultationSetting);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntVideoConsultationSettingHeader);
            click(elmntVideoConsultationSettingHeader);
            jsScrollIntoView(elmntAppointmentSettingEditButton);
            waitForElementClickable(elmntAppointmentSettingEditButton);
            jsClick(elmntAppointmentSettingEditButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            System.out.println("Successfully see the VideoConsultation Setting");
            blresult = verifyElement(elmntVideoConsultationSettingHeader);
        } catch (Exception e) {
            e.printStackTrace();

        }
        return blresult;
    }

    public boolean clickHealthCenterLocation(String Strdata) {
        boolean blresult = false;
        try {
            waitForElement(elmntHealthCentre);
            click(elmntHealthCentre);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntHealthCentreDrop.replace("<<REPLACEMENT>>", Strdata)));
            System.out.printf("elmntEntriesFromHealthCentre" + elmntEntriesFromHealthCentre);
            mouseClick(elmntEntriesFromHealthCentre);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = verifyElement(elmntHealthCentre);
        } catch (Exception e) {

            e.printStackTrace();

        }
        return blresult;

    }

    public boolean verifyPatientVideoAppointmentDisplayedInAllTab() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntVideoAppointmentHeader);
            verifyElement(elmntVideoAppointmentHeader);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntVideoAppointmentIcons);
            blresult = verifyElement(elmntVideoAppointmentIcons);
        } catch (Exception e) {

            e.printStackTrace();
        }
        return blresult;
    }

    public boolean EnableVideoConsultationYesButton() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntEnableVideoConsultationyesButton);
            waitForElement(elmntEnableVideoConsultationyesButton);
            jsClick(elmntEnableVideoConsultationyesButton);
            blresult = verifyElement(elmntEnableVideoConsultationyesButton);
        } catch (Exception e) {

            e.printStackTrace();
        }
        return blresult;
    }


    public boolean EnableVideoConsultationNoButton() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntEnableVideoConsultationNoButton);
            waitForElement(elmntEnableVideoConsultationNoButton);
            jsClick(elmntEnableVideoConsultationNoButton);
            blresult = verifyElement(elmntEnableVideoConsultationNoButton);
        } catch (Exception e) {

            e.printStackTrace();
        }
        return blresult;
    }

    public boolean verifyPatientVideoAppointmentNotDisplayedInAllTab() {
        boolean blresult = false;
        boolean blresult1 = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = !verifyElement(elmntVideoAppointmentHeader);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult1 = !verifyElement(elmntVideoAppointmentIcons);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blresult && blresult1;
    }

    public boolean EnablefacetofaceappointmentVideoConsultationYesButton() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntfacetofaceappointmentVideoConsultationYesButton);
            waitForElement(elmntfacetofaceappointmentVideoConsultationYesButton);
            jsClick(elmntfacetofaceappointmentVideoConsultationYesButton);
            blresult = verifyElement(elmntfacetofaceappointmentVideoConsultationYesButton);
        } catch (Exception e) {

            e.printStackTrace();
        }
        return blresult;
    }


    public boolean DisablefacetofaceappointmentVideoConsultationNoButton() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntfacetofaceappointmentVideoConsultationNoButton);
            waitForElement(elmntfacetofaceappointmentVideoConsultationNoButton);
            jsClick(elmntfacetofaceappointmentVideoConsultationNoButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = verifyElement(elmntfacetofaceappointmentVideoConsultationNoButton);
        } catch (Exception e) {

            e.printStackTrace();
        }
        return blresult;
    }

    public boolean clickVideoConsultationSaveButton() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntVideoConsultationSaveButton);
            waitForElement(elmntVideoConsultationSaveButton);
            jsClick(elmntVideoConsultationSaveButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            waitForElement(elmntSavedSuccessfulyPopup);
            blresult = verifyElement(elmntSavedSuccessfulyPopup);
        } catch (Exception e) {

            e.printStackTrace();
        }
        return blresult;
    }

    public boolean clickOnDemandVideoconsultationsSettingstab() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntOnDemandVideoconsultationsSettingstab);
            jsClick(elmntOnDemandVideoconsultationsSettingstab);
            waitForElement(elmntOnDemandVideoconsultationsSettingsHeader);
            blresult = verifyElement(elmntOnDemandVideoconsultationsSettingsHeader);
        } catch (Exception e) {

            e.printStackTrace();
        }
        return blresult;
    }

    public boolean clickEditButton() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntAppointmentSettingEditButton);
            waitForElement(elmntAppointmentSettingEditButton);
            jsClick(elmntAppointmentSettingEditButton);
            waitForElement(elmntVideoConsultationSaveButton);
            blresult = verifyElement(elmntVideoConsultationSaveButton);
        } catch (Exception e) {

            e.printStackTrace();
        }
        return blresult;
    }

    public boolean clickServiceCategory(String Strdata) {
        boolean blresult = false;
        try {
            waitForElement(elmntServicecategory);
            click(elmntServicecategory);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntHealthCentreDrop.replace("<<REPLACEMENT>>", Strdata)));
            mouseClick(elmntEntriesFromHealthCentre);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = verifyElement(elmntServicecategory);
        } catch (Exception e) {

            e.printStackTrace();

        }
        return blresult;

    }

    public boolean clickOnDemandVideoConsultationsYesButton() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntOnDemandVideoConsultationsYesRadioButton);
            waitForElement(elmntOnDemandVideoConsultationsYesRadioButton);
            jsClick(elmntOnDemandVideoConsultationsYesRadioButton);
            blresult = verifyElement(elmntOnDemandVideoConsultationsYesRadioButton);
        } catch (Exception e) {

            e.printStackTrace();
        }
        return blresult;
    }

    public boolean EntertheMessage(String strdata) {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            driver.switchTo().frame(EnterMessageTextIframe);
//            jsScrollIntoView(EnterMessageText);
            waitForSeconds(3);
            click(EnterMessageText);
            waitForSeconds(2);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            driver.switchTo().activeElement().clear();
            waitForSeconds(2);
            driver.switchTo().activeElement().sendKeys(strdata);
            blresult = verifyElement(EnterMessageText);
            driver.switchTo().defaultContent();
        } catch (Exception e) {

            e.printStackTrace();
        }
        return blresult;
    }

    public boolean clickOnDemandVideoConsultationsNoButton() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntOnDemandVideoConsultationsNoRadioButton);
            waitForElement(elmntOnDemandVideoConsultationsNoRadioButton);
            jsClick(elmntOnDemandVideoConsultationsNoRadioButton);
            blresult = verifyElement(elmntOnDemandVideoConsultationsNoRadioButton);
        } catch (Exception e) {

            e.printStackTrace();
        }
        return blresult;
    }

    public boolean clickSMSVideoInviteSettingstab() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntSMSVideoInviteSettingsSettingstab);
            jsClick(elmntSMSVideoInviteSettingsSettingstab);
            waitForElement(elmntSMSVideoInviteSettingsHeader);
            blresult = verifyElement(elmntSMSVideoInviteSettingsHeader);
        } catch (Exception e) {

            e.printStackTrace();
        }
        return blresult;
    }

    public boolean clickSMSVideoInviteYesButton() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntSMSVideoInviteYesRadioButton);
            waitForElement(elmntSMSVideoInviteYesRadioButton);
            jsClick(elmntSMSVideoInviteYesRadioButton);
            blresult = verifyElement(elmntSMSVideoInviteYesRadioButton);
        } catch (Exception e) {

            e.printStackTrace();
        }
        return blresult;
    }

    public boolean clickSMSVideoInviteNoButton() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntSMSVideoInviteNoRadioButton);
            waitForElement(elmntSMSVideoInviteNoRadioButton);
            jsClick(elmntSMSVideoInviteNoRadioButton);
            blresult = verifyElement(elmntSMSVideoInviteNoRadioButton);
        } catch (Exception e) {

            e.printStackTrace();
        }
        return blresult;
    }

    // ==================================================================
    // Group SVC additions: PP-VCS-01.05 (join window, timeout, grace period,
    // slot interval), PP-VCS-01.06 (video details in the T&C popup) and
    // PP-VCS-01.10 / 01.11 (SMS invite web form option).
    // Fields are addressed by their visible label text (case-insensitive) so the
    // feature Examples carry "Label|Value" pairs; the original value of every
    // field changed is remembered so the scenario can restore it at the end.
    // LOCATOR NOTE: authored without a live DOM session; pending certification.
    // ==================================================================

    protected static java.util.LinkedHashMap<String, String> mapVcOriginalFieldValues = new java.util.LinkedHashMap<String, String>();

    protected static String strVcOriginalHealthCentre = "";

    protected static String strVcOriginalSmsInviteOption = "";

    private static final String VC_UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String VC_LOWER = "abcdefghijklmnopqrstuvwxyz";

    /** Form control (input / textarea / mat-select / rich text) that belongs to the label text. */
    protected String vcFieldByLabel = "(//mat-form-field[.//mat-label[contains(translate(normalize-space(.),'" + VC_UPPER + "','" + VC_LOWER
            + "'),'<<LABEL>>')]]//*[self::input or self::textarea or self::mat-select]"
            + " | //*[self::label or self::div or self::span or self::p or self::b][contains(translate(normalize-space(text()),'" + VC_UPPER + "','" + VC_LOWER
            + "'),'<<LABEL>>')]/following::*[self::input or self::textarea or self::mat-select or (self::div and contains(@class,'ProseMirror'))][1])[1]";

    protected String vcMatOption = "(//mat-option//span[normalize-space(text())='<<REPLACEMENT>>'] | //mat-option//span[contains(normalize-space(text()),'<<REPLACEMENT>>')])[1]";

    /** Radio option (SMS invite web form) by its label text. */
    protected String vcRadioByLabel = "(//mat-radio-button[.//label[contains(translate(normalize-space(.),'" + VC_UPPER + "','" + VC_LOWER
            + "'),'<<LABEL>>')]] | //label[contains(translate(normalize-space(.),'" + VC_UPPER + "','" + VC_LOWER + "'),'<<LABEL>>')])[1]";

    private String vcLower(String strValue) {
        return strValue == null ? "" : strValue.trim().toLowerCase();
    }

    private WebElement findVcField(String strLabel) {
        return waitForElement(By.xpath(vcFieldByLabel.replace("<<LABEL>>", vcLower(strLabel))));
    }

    private String readVcFieldValue(WebElement elmntField) {
        String strTag = elmntField.getTagName().toLowerCase();
        if (strTag.equals("input") || strTag.equals("textarea")) {
            String strValue = elmntField.getAttribute("value");
            return strValue == null ? "" : strValue.trim();
        }
        return elmntField.getText() == null ? "" : elmntField.getText().trim();
    }

    private void writeVcFieldValue(WebElement elmntField, String strValue) {
        String strTag = elmntField.getTagName().toLowerCase();
        jsScrollIntoView(elmntField);
        if (strTag.equals("mat-select")) {
            jsClick(elmntField);
            WebElement elmntOption = waitForElement(By.xpath(vcMatOption.replace("<<REPLACEMENT>>", strValue.trim())));
            jsClick(elmntOption);
        } else if (strTag.equals("input") || strTag.equals("textarea")) {
            elmntField.clear();
            elmntField.sendKeys(strValue);
        } else {
            click(elmntField);
            driver.switchTo().activeElement().clear();
            driver.switchTo().activeElement().sendKeys(strValue);
        }
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
    }

    /**
     * Selects the health centre (edit mode is opened by clickVideoConsultatonsSettingPage)
     * and writes every "Label|Value" pair, remembering the original values.
     */
    public boolean configureVideoConsultationFields(String strHealthCentre, java.util.List<String> lstLabelValuePairs) {
        boolean blResult = false;
        try {
            if (strHealthCentre != null && !strHealthCentre.trim().isEmpty()) {
                clickHealthCenterLocation(strHealthCentre.trim());
                strVcOriginalHealthCentre = strHealthCentre.trim();
            }
            mapVcOriginalFieldValues.clear();
            for (String strPair : lstLabelValuePairs) {
                String[] arrPair = strPair.split("\\|", 2);
                if (arrPair.length < 2) {
                    continue;
                }
                WebElement elmntField = findVcField(arrPair[0]);
                mapVcOriginalFieldValues.put(arrPair[0].trim(), readVcFieldValue(elmntField));
                writeVcFieldValue(elmntField, arrPair[1]);
                System.out.println("VC setting '" + arrPair[0] + "' set to >>> " + arrPair[1]);
            }
            blResult = !mapVcOriginalFieldValues.isEmpty();
        } catch (Exception e) {
            System.out.println("Failed to configure the Video Consultation settings >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Re-reads every "Label|Value" pair (page must be re-opened in edit mode for the health centre). */
    public boolean verifyVideoConsultationFields(String strHealthCentre, java.util.List<String> lstLabelValuePairs) {
        boolean blResult = false;
        try {
            if (strHealthCentre != null && !strHealthCentre.trim().isEmpty()) {
                clickHealthCenterLocation(strHealthCentre.trim());
            }
            blResult = true;
            for (String strPair : lstLabelValuePairs) {
                String[] arrPair = strPair.split("\\|", 2);
                if (arrPair.length < 2) {
                    continue;
                }
                String strActual = readVcFieldValue(findVcField(arrPair[0]));
                boolean blMatch = strActual.toLowerCase().contains(arrPair[1].trim().toLowerCase());
                System.out.println("VC setting '" + arrPair[0] + "' expected >>> " + arrPair[1] + " actual >>> " + strActual);
                blResult = blResult && blMatch;
            }
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the Video Consultation settings >>> :: ");
            e.printStackTrace();
            blResult = false;
        }
        return blResult;
    }

    /** Writes back the remembered original values and saves (page must be open in edit mode). */
    public boolean restoreVideoConsultationFields() {
        boolean blResult = false;
        try {
            if (!strVcOriginalHealthCentre.isEmpty()) {
                clickHealthCenterLocation(strVcOriginalHealthCentre);
            }
            for (java.util.Map.Entry<String, String> entry : mapVcOriginalFieldValues.entrySet()) {
                if (entry.getValue() == null || entry.getValue().isEmpty()) {
                    System.out.println("VC setting '" + entry.getKey() + "' had no original value; left as configured");
                    continue;
                }
                writeVcFieldValue(findVcField(entry.getKey()), entry.getValue());
            }
            blResult = clickVideoConsultationSaveButton();
        } catch (Exception e) {
            System.out.println("Failed to restore the Video Consultation settings >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Selects the SMS invite web form option (SMS Video Invite Settings tab, edit mode), remembering the original one. */
    public boolean selectSmsInviteWebFormOption(String strOption) {
        boolean blResult = false;
        try {
            java.util.List<WebElement> lstChecked = driver.findElements(By.xpath("//mat-radio-button[contains(@class,'mat-mdc-radio-checked') or contains(@class,'mat-radio-checked')]"
                    + "[.//label[contains(translate(normalize-space(.),'" + VC_UPPER + "','" + VC_LOWER + "'),'web form')]]//label"));
            strVcOriginalSmsInviteOption = lstChecked.isEmpty() ? "" : lstChecked.get(0).getText().trim();
            WebElement elmntOption = waitForElement(By.xpath(vcRadioByLabel.replace("<<LABEL>>", vcLower(strOption))));
            jsScrollIntoView(elmntOption);
            jsClick(elmntOption);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = verifySmsInviteWebFormOptionSelected(strOption);
        } catch (Exception e) {
            System.out.println("Failed to select the SMS invite web form option >>> :: " + strOption);
            e.printStackTrace();
        }
        return blResult;
    }

    /** True when the radio option with the label text is checked. */
    public boolean verifySmsInviteWebFormOptionSelected(String strOption) {
        boolean blResult = false;
        try {
            String strChecked = "//mat-radio-button[contains(@class,'mat-mdc-radio-checked') or contains(@class,'mat-radio-checked')]"
                    + "[.//label[contains(translate(normalize-space(.),'" + VC_UPPER + "','" + VC_LOWER + "'),'" + vcLower(strOption) + "')]]"
                    + " | //label[contains(translate(normalize-space(.),'" + VC_UPPER + "','" + VC_LOWER + "'),'" + vcLower(strOption)
                    + "')]/preceding::input[@type='radio'][1][@checked or @aria-checked='true']";
            blResult = waitForElementToAppear(driver, By.xpath(strChecked), 10) || driver.findElements(By.xpath(strChecked)).size() > 0;
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("SMS invite web form option not selected >>> :: " + strOption);
            e.printStackTrace();
        }
        return blResult;
    }

    /** Name of the SMS invite option that was selected before this scenario changed it. */
    public String getOriginalSmsInviteWebFormOption() {
        return strVcOriginalSmsInviteOption;
    }
}
