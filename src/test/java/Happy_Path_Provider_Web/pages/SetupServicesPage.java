package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import cap.utilities.TestDataUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class SetupServicesPage extends BasePage {
    public SetupServicesPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//span[contains(text(),'Add New Service')]/i")
    protected WebElement elmntAddNewService;

    @FindBy(xpath = "//h1[contains(text(),'Setup Services')]")
    protected WebElement txtSetupServiceHeader;

    @FindBy(xpath = "//p[contains(text(),'Service Added Successfully')]")
    protected WebElement txtServiceAddedSuccessfullyPopup;


    @FindBy(xpath = "//mat-label[text()='Health centre']//following::mat-select")
    protected WebElement elmntHealthCentre;

    public String txtHealthCentredropdown = new StringBuilder()
            .append("(//span[contains(text(),'")
            .append("<<NAME>>")
            .append("')])[1]").toString();

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    @FindBy(xpath = "//mat-select[@formcontrolname='ServiceCategory']")
    protected WebElement elmntServiceCategory;

    @FindBy(xpath = "//input[@formcontrolname='ServiceName']")
    protected WebElement elmntServiceName;

    @FindBy(xpath = "//input[@formcontrolname='ServiceCode']")
    protected WebElement elmntServiceCode;

    @FindBy(xpath = "//label[text()='Clinical ']")
    protected WebElement elmntClinicalRadioButton;

    @FindBy(xpath = "//label[text()='Non Clinical']")
    protected WebElement elmntNonClinicalRadioButton;

    @FindBy(xpath = "//label[contains(text(),'Staff')]")
    protected WebElement elmntAppliesToRadioButton;

    @FindBy(xpath = "//input[@name='selectedRole']//following::label[text()='Clinical Staff']")
    protected WebElement elmntAppliesToRadioButtonclickClinicalstaff;

    @FindBy(xpath = "//label[contains(text(),'Patient ')]")
    protected WebElement elmntAppliesToPatientRadioButton;


//    @FindBy(xpath = "(//input[@name='LocationName'])[1]")
//    protected WebElement elmntRecipientLocationCheckbox;

    @FindAll({
            @FindBy(how = How.XPATH, using = "//label[text()='Automation1_Loc1 ']"),
            @FindBy(how = How.XPATH, using = "//label[text()='VM07 Loc1 Evo Prod ']")

    })
    protected WebElement elmntRecipientLocationCheckbox;

    @FindBy(xpath = "(//mat-select[@name='staffRoles'])[1]")
    protected WebElement elmntRecipientRole;

//    @FindBy(xpath = "(//span[contains(text(),'Allow Sender to select Recipient Role')])[1]")
//    protected WebElement txtRecipientRoledropdown;


    @FindAll({
            @FindBy(how = How.XPATH, using = "(//span[contains(text(),'Allow Sender to select Recipient Role')])[1]"),
            @FindBy(how = How.XPATH, using = "(//span[contains(text(),'Allow Patient to select Recipient Role')])[1]")

    })
    protected WebElement txtRecipientRoledropdown;

    @FindBy(xpath = "(//mat-select[@name='staffDefaults'])[1]")
    protected WebElement elmntSelectRole;

    @FindBy(xpath = "(//span[contains(text(),' Allow Patient to select Recipient – No default ')])[1]")
    protected WebElement txtSelectRoledropdown;

    @FindBy(xpath = "//mat-radio-group[@formcontrolname='RestrictDefaultLocation']//label[text()='No']")
    protected WebElement elmntRestrictDefaultLocationNoRadioButton;

    @FindBy(xpath = "//mat-radio-group[@formcontrolname='AllowReplyFromPatients']//label[text()='Yes']")
    protected WebElement elmntAllowreplyfrompatientsYesRadioButton;


    @FindBy(xpath = "//mat-radio-group[@formcontrolname='AllowReplyFromPatients']//label[text()='No']")
    protected WebElement elmntAllowreplyfrompatientsNoRadioButton;

    @FindBy(xpath = "//textarea[@formcontrolname='Description']")
    protected WebElement elmntDescriptionTextbox;

    @FindBy(xpath = "//mat-radio-group[@formcontrolname='IsChargeable']//label[text()='No']")
    protected WebElement elmntIsChargeableNoRadioButton;

    @FindBy(xpath = "//textarea[@formcontrolname='TermsConditions']")
    protected WebElement elmntTeamsandconditionTextbox;

    @FindBy(xpath = "//span[contains(text(),'Save')]")
    protected WebElement elmntSaveButton;

    @FindBy(xpath = "//span[contains(text(),'Dashboard')]")
    protected WebElement elmntDashboard;

    public boolean AddNewServices() {
        boolean blResult = false;
        try {
            waitForElement(elmntAddNewService);
            jsClick(elmntAddNewService);
            waitForElement(txtSetupServiceHeader);
            blResult = verifyElement(txtSetupServiceHeader);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean SelectHealthCentre(String strName) {
        boolean blResult = false;
        try {
            waitForSeconds(3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntHealthCentre);
            jsClick(elmntHealthCentre);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);
            WebElement element = driver.findElement(By.xpath(txtHealthCentredropdown.replace("<<NAME>>", strName)));
            System.out.printf(">>>>>>>>>>" + element);
            waitForElement(element);
            jsClick(element);
            waitForSeconds(3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtSetupServiceHeader);
            takeScreenshot(driver);
            blResult = verifyElement(txtSetupServiceHeader);

        } catch (Exception e) {

            e.printStackTrace();
        }
        return blResult;
    }

    public boolean SelectServiceCategory(String strName) {
        boolean blResult = false;
        try {
            waitForSeconds(3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntServiceCategory);
            jsClick(elmntServiceCategory);
            waitForSeconds(3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement element = driver.findElement(By.xpath(txtHealthCentredropdown.replace("<<NAME>>", strName)));
            System.out.printf(">>>>>>>>>>" + element);
            waitForElement(element);
            mouseClick(element);
            waitForSeconds(3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtSetupServiceHeader);
            takeScreenshot(driver);
            blResult = verifyElement(txtSetupServiceHeader);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean SelectServiceName(String strName) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            click(elmntServiceName);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            enterValue(elmntServiceName, strName);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtSetupServiceHeader);
            blResult = verifyElement(txtSetupServiceHeader);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }


    public boolean SelectServiceCode(String strName) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntServiceCode);
            click(elmntServiceCode);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            enterValue(elmntServiceCode, strName);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtSetupServiceHeader);
            blResult = verifyElement(txtSetupServiceHeader);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean SelectServiceInitiatedByClinicalRadioButton() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntClinicalRadioButton);
            jsClick(elmntClinicalRadioButton);
            waitForElement(txtSetupServiceHeader);
            blResult = verifyElement(txtSetupServiceHeader);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean SelectServiceInitiatedByNonClinicalRadioButton() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntNonClinicalRadioButton);
            jsClick(elmntNonClinicalRadioButton);
            waitForElement(txtSetupServiceHeader);
            blResult = verifyElement(txtSetupServiceHeader);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean SelectAppliesToStaffRadioButton() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAppliesToRadioButton);
            jsClick(elmntAppliesToRadioButton);
            waitForElement(txtSetupServiceHeader);
            blResult = verifyElement(txtSetupServiceHeader);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean SelectAppliesToStaffRadioButtonClickClinicalstaff() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAppliesToRadioButtonclickClinicalstaff);
            jsClick(elmntAppliesToRadioButtonclickClinicalstaff);
            waitForElement(txtSetupServiceHeader);
            blResult = verifyElement(txtSetupServiceHeader);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean SelectRecipientLocation() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntRecipientLocationCheckbox);
            jsClick(elmntRecipientLocationCheckbox);
            waitForElement(elmntRecipientRole);
            jsClick(elmntRecipientRole);
            waitForElement(txtRecipientRoledropdown);
            mouseClick(txtRecipientRoledropdown);
            waitForElement(elmntSelectRole);
            jsClick(elmntSelectRole);
            waitForElement(txtSelectRoledropdown);
            mouseClick(txtSelectRoledropdown);
            waitForElement(txtSetupServiceHeader);
            blResult = verifyElement(txtSetupServiceHeader);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean SelectRestricttoPatientdefaultlocationNoRadioButton() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntRestrictDefaultLocationNoRadioButton);
            waitForElement(elmntRestrictDefaultLocationNoRadioButton);
            jsClick(elmntRestrictDefaultLocationNoRadioButton);
            waitForElement(txtSetupServiceHeader);
            blResult = verifyElement(txtSetupServiceHeader);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean SelectAllowreplyfrompatientsYesRadioButton() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAllowreplyfrompatientsYesRadioButton);
            jsClick(elmntAllowreplyfrompatientsYesRadioButton);
            waitForElement(txtSetupServiceHeader);
            blResult = verifyElement(txtSetupServiceHeader);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean SelectAllowreplyfrompatientsNoRadioButton() {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntAllowreplyfrompatientsNoRadioButton);
            waitForSeconds(2);
            waitForElement(elmntAllowreplyfrompatientsNoRadioButton);
            mouseClick(elmntAllowreplyfrompatientsNoRadioButton);
            waitForElement(txtSetupServiceHeader);
            blResult = verifyElement(txtSetupServiceHeader);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean EnterDescriptionValue(String strName) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            jsScrollIntoView(elmntDescriptionTextbox);
            waitForElement(elmntDescriptionTextbox);
            jsClick(elmntDescriptionTextbox);
            driver.switchTo().activeElement().clear();
            waitForSeconds(2);
//            elmntDescriptionTextbox.click();
            jsClick(elmntDescriptionTextbox);
            waitForSeconds(2);
            driver.switchTo().activeElement().sendKeys(strName);
//            enterValue(elmntDescriptionTextbox, strName);
            waitForElement(txtSetupServiceHeader);
            blResult = verifyElement(txtSetupServiceHeader);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean SelectIsChargeablaRadioButton() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntIsChargeableNoRadioButton);
            jsClick(elmntIsChargeableNoRadioButton);
            waitForElement(txtSetupServiceHeader);
            blResult = verifyElement(txtSetupServiceHeader);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean EnterTeamsandconditionsValue(String strName) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntTeamsandconditionTextbox);
            enterValue(elmntTeamsandconditionTextbox, strName);
            waitForElement(txtSetupServiceHeader);
            blResult = verifyElement(txtSetupServiceHeader);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean SelectSaveButton() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntSaveButton);
            jsScrollIntoView(elmntSaveButton);
            jsClick(elmntSaveButton);
            waitForElement(txtServiceAddedSuccessfullyPopup);
            blResult = verifyElement(txtServiceAddedSuccessfullyPopup);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean SelectAppliesToPatientRadioButton() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAppliesToPatientRadioButton);
            jsClick(elmntAppliesToPatientRadioButton);
            waitForElement(txtSetupServiceHeader);
            blResult = verifyElement(txtSetupServiceHeader);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectHealthcentre() {
        boolean re = false;

        return true;

    }

    // ===================== PP-MSG-05.01/.02/.09/.11/.12/.13/.14 (MSG group) — Setup Services (Secure Messaging) =====================
    // Convention-based locators (no live UI available while scripting). Form fields reuse the verified
    // formcontrolname conventions of this page (RestrictDefaultLocation, AllowReplyFromPatients,
    // IsChargeable, ServiceName); the new controls (cost, reply time limit, active state) are located by
    // case-insensitive formcontrolname fragments with a label-text fallback.

    protected static final String SS_LOWER_DOT = "translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')";

    protected static final String SS_LOWER_FCN = "translate(@formcontrolname,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')";

    /** Name of the last Secure Messaging service created / edited by the MSG-group steps (shared across steps of a scenario). */
    protected static String strLastCreatedServiceName = "";

    /** Aliases (e.g. "ACTIVE PATIENT", "INACTIVE") given by the steps to created services, mapped to the real names. */
    protected static Map<String, String> mapServiceAliases = new LinkedHashMap<>();

    /** Alias of the service currently opened for edit (empty when opened by its last-created name). */
    protected static String strOpenedServiceAlias = "";

    @FindBy(xpath = "//mat-radio-group[@formcontrolname='RestrictDefaultLocation']//label[text()='Yes']")
    protected WebElement elmntRestrictDefaultLocationYesRadioButton;

    @FindBy(xpath = "//mat-radio-group[@formcontrolname='IsChargeable']//label[text()='Yes']")
    protected WebElement elmntIsChargeableYesRadioButton;

    @FindBy(xpath = "(//input[contains(" + SS_LOWER_FCN + ",'cost') or contains(" + SS_LOWER_FCN + ",'fee') or contains(" + SS_LOWER_FCN + ",'amount')"
            + " or contains(" + SS_LOWER_FCN + ",'price') or contains(" + SS_LOWER_FCN + ",'charge')])[1]")
    protected WebElement elmntServiceCostTextbox;

    @FindBy(xpath = "(//p[contains(" + SS_LOWER_DOT + ",'successfully')] | //div[contains(" + SS_LOWER_DOT + ",'successfully')][not(*)])[1]")
    protected WebElement txtServiceSavedSuccessfullyPopup;

    protected String elmntReplyTimeLimitGroup = "(//mat-radio-group[contains(" + SS_LOWER_FCN + ",'timelimit') or contains(" + SS_LOWER_FCN + ",'replytime')"
            + " or contains(" + SS_LOWER_FCN + ",'replylimit')]"
            + " | //*[text()[contains(" + SS_LOWER_DOT + ",'reply time limit')]]/following::mat-radio-group)[1]";

    protected String elmntReplyTimeLimitValueControl = "(//*[self::mat-select or self::input[not(@type='radio') and not(@type='checkbox')]]"
            + "[contains(" + SS_LOWER_FCN + ",'limit') or contains(" + SS_LOWER_FCN + ",'duration') or contains(" + SS_LOWER_FCN + ",'hours')"
            + " or contains(" + SS_LOWER_FCN + ",'days')]"
            + " | //*[text()[contains(" + SS_LOWER_DOT + ",'reply time limit')]]/following::mat-select)[1]";

    protected String elmntSsMatOption = "(//mat-option[contains(normalize-space(.),'<<REPLACEMENT>>')])[1]";

    protected String elmntServiceNameOnList = "(//*[contains(normalize-space(text()),'<<REPLACEMENT>>')])[1]";

    protected String elmntServiceEditOnRow = "(//*[contains(normalize-space(text()),'<<REPLACEMENT>>')]"
            + "/ancestor::*[.//mat-icon[normalize-space()='edit' or normalize-space()='create'] or .//*[contains(translate(@title,'EDIT','edit'),'edit')]"
            + " or .//a[" + SS_LOWER_DOT + "='edit'] or .//button[" + SS_LOWER_DOT + "='edit']][1]"
            + "//*[self::mat-icon[normalize-space()='edit' or normalize-space()='create'] or contains(translate(@title,'EDIT','edit'),'edit')"
            + " or self::a[" + SS_LOWER_DOT + "='edit'] or self::button[" + SS_LOWER_DOT + "='edit']])[1]";

    public String getLastCreatedServiceName() {
        return strLastCreatedServiceName;
    }

    /** Records the last created service under an alias. */
    public boolean rememberLastCreatedServiceAs(String strAlias) {
        if (strLastCreatedServiceName == null || strLastCreatedServiceName.isEmpty()) {
            System.out.println("No created service to remember as >>> :: " + strAlias);
            return false;
        }
        mapServiceAliases.put(strAlias.trim().toUpperCase(), strLastCreatedServiceName);
        System.out.println("Remembered service '" + strLastCreatedServiceName + "' as >>> :: " + strAlias);
        return true;
    }

    /** Resolves an alias to the service name; "LAST CREATED" (or an unknown alias) gives the last created service. */
    public String getServiceNameByAlias(String strAlias) {
        String strKey = strAlias.trim().toUpperCase();
        return mapServiceAliases.getOrDefault(strKey, strLastCreatedServiceName);
    }

    /** Opens the edit form of the service known under the alias. */
    public boolean openServiceForEditByAlias(String strAlias) {
        strOpenedServiceAlias = strAlias.trim().toUpperCase();
        return openServiceForEditByName(getServiceNameByAlias(strAlias));
    }

    /** Parses an inline "Key=Value;Key=Value" option list (keys case-insensitive). */
    private Map<String, String> parseServiceOptions(String strOptions) {
        Map<String, String> mapOptions = new LinkedHashMap<>();
        for (String strPair : TestDataUtil.getListOfValue(strOptions)) {
            int inIndex = strPair.indexOf('=');
            if (inIndex > 0) {
                mapOptions.put(strPair.substring(0, inIndex).trim().toLowerCase(), strPair.substring(inIndex + 1).trim());
            }
        }
        return mapOptions;
    }

    /** Clicks a radio label (Yes/No) inside a radio group element. */
    private boolean clickRadioInGroup(WebElement group, String strLabel) {
        WebElement radio = group.findElement(By.xpath(".//mat-radio-button[normalize-space(.)='" + strLabel + "'] | .//label[normalize-space(text())='" + strLabel + "']"));
        jsScrollIntoView(radio);
        jsClick(radio);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return true;
    }

    /** True when the radio (Yes/No) inside the group is the checked one. */
    private boolean isRadioInGroupChecked(WebElement group, String strLabel) {
        List<WebElement> lstButton = group.findElements(By.xpath(".//mat-radio-button[normalize-space(.)='" + strLabel + "']"));
        if (!lstButton.isEmpty()) {
            String strClass = String.valueOf(lstButton.get(0).getAttribute("class")).toLowerCase();
            List<WebElement> lstInput = lstButton.get(0).findElements(By.xpath(".//input[@type='radio']"));
            return strClass.contains("checked") || (!lstInput.isEmpty() && lstInput.get(0).isSelected());
        }
        WebElement label = group.findElement(By.xpath(".//label[normalize-space(text())='" + strLabel + "']"));
        String strFor = label.getAttribute("for");
        return strFor != null && driver.findElement(By.id(strFor)).isSelected();
    }

    public boolean SelectRestricttoPatientdefaultlocationYesRadioButton() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntRestrictDefaultLocationYesRadioButton);
            waitForElement(elmntRestrictDefaultLocationYesRadioButton);
            jsClick(elmntRestrictDefaultLocationYesRadioButton);
            waitForElement(txtSetupServiceHeader);
            blResult = verifyElement(txtSetupServiceHeader);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    /** Selects Is Chargeable = Yes and enters the service cost. */
    public boolean SelectIsChargeableYesWithCost(String strCost) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntIsChargeableYesRadioButton);
            waitForElement(elmntIsChargeableYesRadioButton);
            jsClick(elmntIsChargeableYesRadioButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntServiceCostTextbox);
            jsScrollIntoView(elmntServiceCostTextbox);
            elmntServiceCostTextbox.clear();
            elmntServiceCostTextbox.sendKeys(strCost);
            takeScreenshot(driver);
            blResult = verifyElement(txtSetupServiceHeader);
        } catch (Exception e) {
            System.out.println("Failed to set the chargeable service cost >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Sets Message reply time limit: "No", or "Yes:<time limit option>" (e.g. "Yes:24 Hours"). */
    public boolean SetMessageReplyTimeLimit(String strSetting) {
        boolean blResult = false;
        try {
            String strValue = TestDataUtil.getValue(strSetting).trim();
            boolean blYes = strValue.toLowerCase().startsWith("yes");
            String strLimit = strValue.contains(":") ? strValue.substring(strValue.indexOf(':') + 1).trim() : "";
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement group = waitForElement(By.xpath(elmntReplyTimeLimitGroup));
            jsScrollIntoView(group);
            clickRadioInGroup(group, blYes ? "Yes" : "No");
            if (blYes && !strLimit.isEmpty()) {
                WebElement control = waitForElement(By.xpath(elmntReplyTimeLimitValueControl));
                jsScrollIntoView(control);
                if ("mat-select".equalsIgnoreCase(control.getTagName())) {
                    jsClick(control);
                    WebElement option = waitForElement(By.xpath(elmntSsMatOption.replace("<<REPLACEMENT>>", strLimit)));
                    jsClick(option);
                } else {
                    control.clear();
                    control.sendKeys(strLimit);
                }
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
            }
            takeScreenshot(driver);
            blResult = isRadioInGroupChecked(group, blYes ? "Yes" : "No");
            System.out.println("Message reply time limit set >>> :: " + strValue + " :: " + blResult);
        } catch (Exception e) {
            System.out.println("Failed to set the message reply time limit >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Creates a Secure Messaging service. Base data (HC;Category;Name;Code;Description;Terms) comes from
     * the SETUP_SERVICE_DATA convention; the inline options (Key=Value;...) drive the variant:
     * NameSuffix, InitiatedBy (Clinical/Non Clinical), AppliesTo (Patient/Staff), Restrict (Yes/No),
     * AllowReply (Yes/No), ReplyTimeLimit (No / Yes:&lt;limit&gt;), Chargeable (Yes/No), Cost, Description, Terms.
     * The created name (base + suffix + execution id) is kept in strLastCreatedServiceName.
     */
    public boolean createSecureMessagingService(List<String> lstBase, String strOptions, String strExecutionId) {
        boolean blResult = false;
        try {
            Map<String, String> mapOptions = parseServiceOptions(strOptions);
            System.out.println("Secure Messaging service options >>> :: " + mapOptions);
            String strName = TestDataUtil.getValue(lstBase.get(2)) + mapOptions.getOrDefault("namesuffix", "") + strExecutionId;
            String strDescription = mapOptions.getOrDefault("description", TestDataUtil.getValue(lstBase.get(4)));
            String strTerms = mapOptions.getOrDefault("terms", TestDataUtil.getValue(lstBase.get(5)));
            blResult = AddNewServices();
            blResult = SelectHealthCentre(TestDataUtil.getValue(lstBase.get(0))) && blResult;
            blResult = SelectServiceCategory(TestDataUtil.getValue(lstBase.get(1))) && blResult;
            blResult = SelectServiceName(strName) && blResult;
            blResult = SelectServiceCode(TestDataUtil.getValue(lstBase.get(3))) && blResult;
            if ("non clinical".equalsIgnoreCase(mapOptions.getOrDefault("initiatedby", "Clinical"))) {
                blResult = SelectServiceInitiatedByNonClinicalRadioButton() && blResult;
            } else {
                blResult = SelectServiceInitiatedByClinicalRadioButton() && blResult;
            }
            if ("staff".equalsIgnoreCase(mapOptions.getOrDefault("appliesto", "Patient"))) {
                blResult = SelectAppliesToStaffRadioButton() && blResult;
            } else {
                blResult = SelectAppliesToPatientRadioButton() && blResult;
            }
            blResult = SelectRecipientLocation() && blResult;
            if ("yes".equalsIgnoreCase(mapOptions.getOrDefault("restrict", "No"))) {
                blResult = SelectRestricttoPatientdefaultlocationYesRadioButton() && blResult;
            } else {
                blResult = SelectRestricttoPatientdefaultlocationNoRadioButton() && blResult;
            }
            if ("no".equalsIgnoreCase(mapOptions.getOrDefault("allowreply", "Yes"))) {
                blResult = SelectAllowreplyfrompatientsNoRadioButton() && blResult;
            } else {
                blResult = SelectAllowreplyfrompatientsYesRadioButton() && blResult;
            }
            if (mapOptions.containsKey("replytimelimit")) {
                blResult = SetMessageReplyTimeLimit(mapOptions.get("replytimelimit")) && blResult;
            }
            blResult = EnterDescriptionValue(strDescription) && blResult;
            if ("yes".equalsIgnoreCase(mapOptions.getOrDefault("chargeable", "No"))) {
                blResult = SelectIsChargeableYesWithCost(mapOptions.getOrDefault("cost", "10")) && blResult;
            } else {
                blResult = SelectIsChargeablaRadioButton() && blResult;
            }
            blResult = EnterTeamsandconditionsValue(strTerms) && blResult;
            blResult = SelectSaveButton() && blResult;
            if (blResult) {
                strLastCreatedServiceName = strName;
            }
            System.out.println("Created Secure Messaging service >>> :: " + strName + " :: " + blResult);
        } catch (Exception e) {
            System.out.println("Failed to create the Secure Messaging service >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Selects the health centre on the Setup Services list page (when the list offers a health centre filter). */
    public boolean selectHealthCentreOnServicesList(String strHealthCentre) {
        boolean blResult = false;
        try {
            String strValue = TestDataUtil.getValue(strHealthCentre);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            List<WebElement> lstHc = driver.findElements(By.xpath("//mat-label[text()='Health centre']//following::mat-select"));
            if (lstHc.isEmpty() || !lstHc.get(0).isDisplayed()) {
                System.out.println("No health centre filter on the Setup Services list >>> :: continuing");
                return true;
            }
            jsClick(lstHc.get(0));
            WebElement option = waitForElement(By.xpath(elmntSsMatOption.replace("<<REPLACEMENT>>", strValue)));
            jsClick(option);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            takeScreenshot(driver);
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to select the health centre on the Setup Services list >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Verifies the Setup Services list shows existing services with their Active / Inactive status, and that an
     * opened service shows its Description and Terms and Conditions fields.
     */
    public boolean verifyServicesListWithStatusDescriptionAndTerms() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(By.xpath("(//*[text()[contains(" + SS_LOWER_DOT + ",'active')]])[1]"), 30);
            int inActive = driver.findElements(By.xpath("//*[text()[" + SS_LOWER_DOT + "='active' or " + SS_LOWER_DOT + "='yes']]")).size();
            int inInactive = driver.findElements(By.xpath("//*[text()[" + SS_LOWER_DOT + "='inactive' or " + SS_LOWER_DOT + "='in active']]")).size();
            int inToggles = driver.findElements(By.xpath("//mat-slide-toggle")).size();
            System.out.println("Setup Services list active >>> :: " + inActive + " ; inactive >>> :: " + inInactive + " ; status toggles >>> :: " + inToggles);
            takeScreenshot(driver);
            boolean blStatusShown = inActive > 0 || inToggles > 0;
            // Open the first listed service and check the Description and Terms fields are shown.
            List<WebElement> lstEdit = driver.findElements(By.xpath("(//mat-icon[normalize-space()='edit' or normalize-space()='create'] | //a[" + SS_LOWER_DOT + "='edit'] | //button[" + SS_LOWER_DOT + "='edit'])[1]"));
            boolean blDetailsShown = false;
            if (!lstEdit.isEmpty()) {
                jsScrollIntoView(lstEdit.get(0));
                jsClick(lstEdit.get(0));
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForElement(elmntDescriptionTextbox);
                jsScrollIntoView(elmntTeamsandconditionTextbox);
                blDetailsShown = verifyElement(elmntDescriptionTextbox) && verifyElement(elmntTeamsandconditionTextbox);
                System.out.println("Service description >>> :: " + elmntDescriptionTextbox.getAttribute("value")
                        + " ; terms >>> :: " + elmntTeamsandconditionTextbox.getAttribute("value"));
                takeScreenshot(driver);
            } else {
                blDetailsShown = !driver.findElements(By.xpath("//*[text()[contains(" + SS_LOWER_DOT + ",'description')]]")).isEmpty()
                        && !driver.findElements(By.xpath("//*[text()[contains(" + SS_LOWER_DOT + ",'terms')]]")).isEmpty();
            }
            blResult = blStatusShown && blDetailsShown;
        } catch (Exception e) {
            System.out.println("Failed to verify the Setup Services list >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Opens the edit form of the service with the given name from the Setup Services list. */
    public boolean openServiceForEditByName(String strServiceName) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement name = waitForElement(By.xpath(elmntServiceNameOnList.replace("<<REPLACEMENT>>", strServiceName)), 30);
            jsScrollIntoView(name);
            List<WebElement> lstEdit = driver.findElements(By.xpath(elmntServiceEditOnRow.replace("<<REPLACEMENT>>", strServiceName)));
            jsClick(lstEdit.isEmpty() ? name : lstEdit.get(0));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement serviceNameBox = waitForElement(elmntServiceName);
            takeScreenshot(driver);
            blResult = String.valueOf(serviceNameBox.getAttribute("value")).contains(strServiceName);
            System.out.println("Opened service for edit >>> :: " + strServiceName + " :: " + blResult);
        } catch (Exception e) {
            System.out.println("Failed to open the service for edit >>> :: " + strServiceName);
            e.printStackTrace();
        }
        return blResult;
    }

    /** Sets the service Active / Inactive state in the edit form (slide toggle, checkbox or radio). */
    public boolean setServiceActiveState(boolean blActive) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            List<WebElement> lstToggle = driver.findElements(By.xpath("(//*[self::mat-slide-toggle or self::mat-checkbox][contains(" + SS_LOWER_DOT + ",'active')"
                    + " or contains(" + SS_LOWER_FCN + ",'active') or contains(" + SS_LOWER_FCN + ",'status')])[1]"));
            if (!lstToggle.isEmpty()) {
                WebElement toggle = lstToggle.get(0);
                WebElement input = toggle.findElement(By.xpath(".//input | .//button[@role='switch']"));
                boolean blOn = input.isSelected() || "true".equalsIgnoreCase(input.getAttribute("aria-checked"));
                if (blOn != blActive) {
                    jsScrollIntoView(toggle);
                    jsClick(input);
                }
                blOn = input.isSelected() || "true".equalsIgnoreCase(input.getAttribute("aria-checked"));
                blResult = blOn == blActive;
            } else {
                List<WebElement> lstGroup = driver.findElements(By.xpath("(//mat-radio-group[contains(" + SS_LOWER_FCN + ",'active') or contains(" + SS_LOWER_FCN + ",'status')])[1]"));
                if (!lstGroup.isEmpty()) {
                    List<WebElement> lstNamed = lstGroup.get(0).findElements(By.xpath(".//mat-radio-button[normalize-space(.)='Active' or normalize-space(.)='Inactive']"));
                    String strLabel = lstNamed.isEmpty() ? (blActive ? "Yes" : "No") : (blActive ? "Active" : "Inactive");
                    clickRadioInGroup(lstGroup.get(0), strLabel);
                    blResult = isRadioInGroupChecked(lstGroup.get(0), strLabel);
                } else {
                    WebElement radio = waitForElement(By.xpath("(//mat-radio-button[normalize-space(.)='" + (blActive ? "Active" : "Inactive") + "'])[1]"));
                    jsClick(radio);
                    blResult = String.valueOf(radio.getAttribute("class")).toLowerCase().contains("checked");
                }
            }
            takeScreenshot(driver);
            System.out.println("Service active state set to >>> :: " + blActive + " :: " + blResult);
        } catch (Exception e) {
            System.out.println("Failed to set the service active state >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Renames the opened service (appends the suffix) and records the new name (last created + opened alias). */
    public boolean editServiceNameWithSuffix(String strSuffix) {
        boolean blResult = false;
        try {
            String strNewName = getServiceNameByAlias(strOpenedServiceAlias) + TestDataUtil.getValue(strSuffix);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntServiceName);
            jsScrollIntoView(elmntServiceName);
            elmntServiceName.clear();
            elmntServiceName.sendKeys(strNewName);
            takeScreenshot(driver);
            blResult = strNewName.equals(elmntServiceName.getAttribute("value"));
            if (blResult) {
                strLastCreatedServiceName = strNewName;
                if (mapServiceAliases.containsKey(strOpenedServiceAlias)) {
                    mapServiceAliases.put(strOpenedServiceAlias, strNewName);
                }
            }
            System.out.println("Service renamed to >>> :: " + strNewName + " :: " + blResult);
        } catch (Exception e) {
            System.out.println("Failed to rename the service >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Saves the edited service and verifies a '... successfully' confirmation. */
    public boolean saveEditedService() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntSaveButton);
            waitForElementClickable(elmntSaveButton);
            jsClick(elmntSaveButton);
            waitForElement(txtServiceSavedSuccessfullyPopup);
            takeScreenshot(driver);
            blResult = verifyElement(txtServiceSavedSuccessfullyPopup);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            System.out.println("Edited service saved >>> :: " + blResult);
        } catch (Exception e) {
            System.out.println("Failed to save the edited service >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Verifies the service is listed on the Setup Services list (after a refresh). */
    public boolean verifyServiceListedOnServicesList(String strServiceName) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement name = waitForElement(By.xpath(elmntServiceNameOnList.replace("<<REPLACEMENT>>", strServiceName)), 30);
            jsScrollIntoView(name);
            takeScreenshot(driver);
            blResult = verifyElement(name);
        } catch (Exception e) {
            System.out.println("Service not listed on the Setup Services list >>> :: " + strServiceName);
            e.printStackTrace();
        }
        return blResult;
    }

    /** Verifies the saved Message reply time limit of the opened service ("No" or "Yes:<limit>"). */
    public boolean verifyMessageReplyTimeLimitSaved(String strSetting) {
        boolean blResult = false;
        try {
            String strValue = TestDataUtil.getValue(strSetting).trim();
            boolean blYes = strValue.toLowerCase().startsWith("yes");
            String strLimit = strValue.contains(":") ? strValue.substring(strValue.indexOf(':') + 1).trim() : "";
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement group = waitForElement(By.xpath(elmntReplyTimeLimitGroup));
            jsScrollIntoView(group);
            blResult = isRadioInGroupChecked(group, blYes ? "Yes" : "No");
            if (blYes && !strLimit.isEmpty()) {
                WebElement control = waitForElement(By.xpath(elmntReplyTimeLimitValueControl));
                String strShown = "mat-select".equalsIgnoreCase(control.getTagName()) ? control.getText() : control.getAttribute("value");
                System.out.println("Saved reply time limit >>> :: " + strShown);
                blResult = blResult && String.valueOf(strShown).toLowerCase().contains(strLimit.toLowerCase());
            }
            takeScreenshot(driver);
            System.out.println("Message reply time limit saved as >>> :: " + strValue + " :: " + blResult);
        } catch (Exception e) {
            System.out.println("Failed to verify the saved message reply time limit >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

}
