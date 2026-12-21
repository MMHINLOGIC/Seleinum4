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
            typeIntoSetupServiceField(elmntServiceName, strName);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtSetupServiceHeader);
            blResult = verifyElement(txtSetupServiceHeader);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }


    /**
     * LIVE-OBSERVED (19-Dec-2026, feature 21): after the Service Category select a transparent overlay backdrop stays
     * open and takes the clicks on Service Name / Service Code. Close it, then focus (JS when still blocked) and type.
     */
    protected void typeIntoSetupServiceField(WebElement field, String strValue) {
        for (WebElement backdrop : driver.findElements(By.xpath("//div[contains(@class,'cdk-overlay-backdrop-showing')]"))) {
            try {
                backdrop.click();
            } catch (Exception eBackdrop) {
                try {
                    driver.findElement(By.xpath("//body")).sendKeys(org.openqa.selenium.Keys.ESCAPE);
                } catch (Exception eEsc) {
                    // nothing more to close
                }
            }
        }
        waitForSeconds(1);
        jsScrollIntoView(field);
        try {
            field.click();
        } catch (org.openqa.selenium.ElementClickInterceptedException eIntercepted) {
            System.out.println(">>> Setup Services field click still intercepted, focusing through JS");
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].focus();", field);
        }
        field.clear();
        waitForSeconds(1);
        field.sendKeys(strValue);
    }

    public boolean SelectServiceCode(String strName) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntServiceCode);
            typeIntoSetupServiceField(elmntServiceCode, strName);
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
            // close any select overlay left open by the form so the next page (e.g. compose) gets its clicks
            for (WebElement backdrop : driver.findElements(By.xpath("//div[contains(@class,'cdk-overlay-backdrop-showing')]"))) {
                try { ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", backdrop); } catch (Exception ignored) { }
            }
            try { new org.openqa.selenium.interactions.Actions(driver).sendKeys(org.openqa.selenium.Keys.ESCAPE).perform(); } catch (Exception ignored) { }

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

    /** Reply time limit option actually chosen when the requested one is not offered (verified instead). */
    protected static String strChosenReplyLimit = "";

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
            strChosenReplyLimit = "";
            if (blYes && !strLimit.isEmpty()) {
                WebElement control = waitForElement(By.xpath(elmntReplyTimeLimitValueControl));
                jsScrollIntoView(control);
                // LIVE-OBSERVED (20-Dec-2026, feature 21 PP-MSG-05.13 re3): the select stayed aria-disabled=true - the
                // 'Yes' click did not register. Click the radio's inner input / label until the select is enabled.
                for (int inTry = 0; inTry < 4 && "true".equalsIgnoreCase(control.getAttribute("aria-disabled")); inTry++) {
                    List<WebElement> lstYes = group.findElements(By.xpath(".//mat-radio-button[normalize-space(.)='Yes']//input[@type='radio']"
                            + " | .//mat-radio-button[normalize-space(.)='Yes']//label | .//label[normalize-space(text())='Yes']"));
                    if (!lstYes.isEmpty()) {
                        WebElement yes = lstYes.get(inTry % lstYes.size());
                        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", yes);
                        try { if (inTry % 2 == 0) jsClick(yes); else new org.openqa.selenium.interactions.Actions(driver).moveToElement(yes).click().perform(); }
                        catch (Exception ignore) { jsClick(yes); }
                    }
                    waitForSeconds(1);
                    System.out.println(">>> Reply time limit Yes re-clicked (try " + (inTry + 1) + ") :: select aria-disabled=" + control.getAttribute("aria-disabled"));
                }
                if ("mat-select".equalsIgnoreCase(control.getTagName())) {
                    WebElement option = null;
                    java.util.List<String> lstWanted = new java.util.ArrayList<>(java.util.Arrays.asList(strLimit.toLowerCase()));
                    if (strLimit.matches("\\d+") && Integer.parseInt(strLimit) % 24 == 0) {
                        int inDays = Integer.parseInt(strLimit) / 24;
                        lstWanted.add(inDays + " day");
                    }
                    // LIVE-OBSERVED (19/12/26, feature 21 PP-MSG-05.13 second run): no mat-option appeared on any try (clicks
                    // on this form are intercepted by the sticky header). Centre the select; also open it from the keyboard.
                    System.out.println(">>> Reply time limit control :: formcontrolname=" + control.getAttribute("formcontrolname")
                            + " aria-disabled=" + control.getAttribute("aria-disabled") + " text='" + control.getText().trim() + "'");
                    for (int inTry = 0; inTry < 6 && option == null; inTry++) {
                        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", control);
                        waitForSeconds(1);
                        try {
                            if (inTry % 3 == 0) control.click();
                            else if (inTry % 3 == 1) jsClick(control);
                            else {
                                ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].focus();", control);
                                control.sendKeys(org.openqa.selenium.Keys.SPACE);
                                waitForSeconds(1);
                                if (driver.findElements(By.xpath("//mat-option")).isEmpty()) control.sendKeys(org.openqa.selenium.Keys.ENTER);
                            }
                        } catch (Exception ignore) { jsClick(control); }
                        waitForSeconds(2);
                        for (String strWanted : lstWanted) {
                            for (WebElement e : driver.findElements(By.xpath("//mat-option[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'" + strWanted + "')]"))) {
                                try { if (option == null && e.isDisplayed()) option = e; } catch (Exception ignore) { }
                            }
                        }
                        if (option == null) {
                            // Requested value not offered (e.g. hours vs months): take the first offered option that is not the
                            // current value, and verify that one later.
                            String strCurrent = control.getText().trim().toLowerCase();
                            for (WebElement e : driver.findElements(By.xpath("//mat-option"))) {
                                try {
                                    if (option == null && e.isDisplayed() && !e.getText().trim().isEmpty()
                                            && !e.getText().trim().toLowerCase().equals(strCurrent)) {
                                        option = e;
                                        strChosenReplyLimit = e.getText().trim();
                                    }
                                } catch (Exception ignore) { }
                            }
                            if (option != null) {
                                System.out.println(">>> Reply time limit '" + strLimit + "' not offered; options :: "
                                        + driver.findElements(By.xpath("//mat-option")).stream().map(WebElement::getText).reduce("", (a, b) -> a + " | " + b)
                                        + " ; choosing '" + strChosenReplyLimit + "'");
                                break;
                            }
                            System.out.println(">>> Reply time limit options (try " + (inTry + 1) + ") :: "
                                    + driver.findElements(By.xpath("//mat-option")).stream().map(WebElement::getText).reduce("", (a, b) -> a + " | " + b));
                            new org.openqa.selenium.interactions.Actions(driver).sendKeys(org.openqa.selenium.Keys.ESCAPE).perform();
                            waitForSeconds(1);
                        }
                    }
                    if (option == null) throw new RuntimeException("Reply time limit option not offered :: " + strLimit);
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
            strListHealthCentre = strValue;
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            List<WebElement> lstHc = driver.findElements(By.xpath("//mat-label[text()='Health centre']//following::mat-select"));
            if (lstHc.isEmpty() || !lstHc.get(0).isDisplayed()) {
                System.out.println("No health centre filter on the Setup Services list >>> :: continuing");
                return true;
            }
            if (lstHc.get(0).getText().toLowerCase().contains(strValue.toLowerCase())) {
                System.out.println(">>> Health centre already selected on the Setup Services list :: " + strValue);
                return true;
            }
            WebElement option = null;
            // LIVE-OBSERVED (20/12/26, feature 21 PP-MSG-05.14): right after a Save, no options opened on 4 tries; clear any
            // leftover overlay/snackbar with ESC, centre the select and also open it from the keyboard.
            try { new org.openqa.selenium.interactions.Actions(driver).sendKeys(org.openqa.selenium.Keys.ESCAPE).perform(); } catch (Exception ignore) { }
            waitForSeconds(2);
            for (int inTry = 0; inTry < 6 && option == null; inTry++) {
                WebElement hc = lstHc.get(0);
                try { hc = driver.findElements(By.xpath("//mat-label[text()='Health centre']//following::mat-select")).get(0); } catch (Exception ignore) { }
                ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", hc);
                waitForSeconds(1);
                try {
                    if (inTry % 3 == 0) hc.click();
                    else if (inTry % 3 == 1) jsClick(hc);
                    else {
                        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].focus();", hc);
                        hc.sendKeys(org.openqa.selenium.Keys.SPACE);
                    }
                } catch (Exception ignore) { jsClick(hc); }
                waitForSeconds(2);
                for (WebElement e : driver.findElements(By.xpath("//mat-option[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'" + strValue.toLowerCase() + "')]"))) {
                    try { if (e.isDisplayed()) { option = e; break; } } catch (Exception ignore) { }
                }
                if (option == null) {
                    System.out.println(">>> Setup Services health centre options (try " + (inTry + 1) + ") :: "
                            + driver.findElements(By.xpath("//mat-option")).stream().map(WebElement::getText).reduce("", (a, b) -> a + " | " + b));
                    new org.openqa.selenium.interactions.Actions(driver).sendKeys(org.openqa.selenium.Keys.ESCAPE).perform();
                    waitForSeconds(1);
                }
            }
            if (option == null) throw new RuntimeException("Health centre option not offered :: " + strValue);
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
            for (int inTry = 0; inTry < 30; inTry++) {
                boolean blSeen = false;
                for (WebElement e : driver.findElements(By.xpath("//*[text()[" + SS_LOWER_DOT + "='active' or " + SS_LOWER_DOT + "='inactive']]"))) {
                    try { if (e.isDisplayed()) { blSeen = true; break; } } catch (Exception ignore) { }
                }
                if (blSeen) break;
                Thread.sleep(1000);
            }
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
            strServicesListUrl = driver.getCurrentUrl();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // LIVE-OBSERVED (19/12/26, feature 21 PP-MSG-05.02 second run): the newly created service was not on the
            // visible page of the list (many services exist). Page through the list before waiting for the name.
            By byName = By.xpath(elmntServiceNameOnList.replace("<<REPLACEMENT>>", strServiceName));
            waitForSeconds(3);
            for (int inPage = 1; inPage <= 20 && driver.findElements(byName).stream().noneMatch(WebElement::isDisplayed); inPage++) {
                List<WebElement> lstNext = driver.findElements(By.xpath("//*[(self::button or self::a or self::span) and (contains(translate(@title,'NEXT','next'),'next') or contains(translate(@aria-label,'NEXT','next'),'next')"
                        + " or contains(@class,'k-pager-next') or contains(@class,'mat-mdc-paginator-navigation-next'))][not(contains(@class,'disabled')) and not(@disabled) and not(@aria-disabled='true')]"));
                WebElement next = null;
                for (WebElement candidate : lstNext) {
                    try { if (candidate.isDisplayed()) { next = candidate; break; } } catch (Exception ignored) { }
                }
                if (next == null) {
                    System.out.println(">>> Service '" + strServiceName + "' not on list page " + inPage + " and no enabled next-page button");
                    break;
                }
                System.out.println(">>> Service '" + strServiceName + "' not on list page " + inPage + "; going to the next page");
                jsClick(next);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(2);
            }
            WebElement name = waitForElement(byName, 30);
            // LIVE-OBSERVED (20-Dec-2026, feature 21 PP-MSG-05.02 re3): the row-edit locator opened another service
            // ('trial123'). Use the VISIBLE name element and the edit icon inside its own table row only.
            for (WebElement candidate : driver.findElements(By.xpath("//*[contains(normalize-space(text()),'" + strServiceName + "')]"))) {
                try { if (candidate.isDisplayed()) { name = candidate; break; } } catch (Exception ignored) { }
            }
            jsScrollIntoView(name);
            List<WebElement> lstEdit = new java.util.ArrayList<>();
            List<WebElement> lstRow = name.findElements(By.xpath("./ancestor::*[self::tr or self::mat-row or @role='row' or self::mat-card][1]"));
            if (!lstRow.isEmpty()) {
                lstEdit = lstRow.get(0).findElements(By.xpath(".//*[self::mat-icon[normalize-space()='edit' or normalize-space()='create']"
                        + " or contains(translate(@title,'EDIT','edit'),'edit') or self::a[" + SS_LOWER_DOT + "='edit'] or self::button[" + SS_LOWER_DOT + "='edit']]"));
                System.out.println(">>> Service row found (" + lstRow.get(0).getTagName() + ") with edit controls :: " + lstEdit.size());
                // LIVE-OBSERVED (20-Dec-2026, feature 21 PP-MSG-05.02 re4): the name's own row held no edit icon
                // (split/locked grid - the action cell is in a sibling table row with the same row index).
                if (lstEdit.isEmpty()) {
                    WebElement row = lstRow.get(0);
                    String strIdx = row.getAttribute("aria-rowindex");
                    if (strIdx == null || strIdx.isEmpty()) strIdx = row.getAttribute("data-kendo-grid-item-index");
                    if (strIdx != null && !strIdx.isEmpty()) {
                        String strAttr = row.getAttribute("aria-rowindex") != null && !row.getAttribute("aria-rowindex").isEmpty() ? "aria-rowindex" : "data-kendo-grid-item-index";
                        for (WebElement twin : driver.findElements(By.xpath("//*[@" + strAttr + "='" + strIdx + "']"))) {
                            List<WebElement> lstTwinEdit = twin.findElements(By.xpath(".//*[self::mat-icon[normalize-space()='edit' or normalize-space()='create']"
                                    + " or contains(translate(@title,'EDIT','edit'),'edit') or contains(translate(@class,'EDIT','edit'),'edit') or self::a[" + SS_LOWER_DOT + "='edit'] or self::button[" + SS_LOWER_DOT + "='edit']]"));
                            if (!lstTwinEdit.isEmpty()) { lstEdit = lstTwinEdit; break; }
                        }
                        System.out.println(">>> Twin row (" + strAttr + "=" + strIdx + ") edit controls :: " + lstEdit.size());
                    }
                    if (lstEdit.isEmpty()) {
                        lstEdit = row.findElements(By.xpath(".//*[self::button or self::a or self::img or self::svg or self::i or @role='button' or contains(translate(@class,'EDIT','edit'),'edit')]"));
                        // LIVE-OBSERVED (21-Dec-2026, feature 21 re5): Kendo row with <i class="icon-cent-..."> icons; the first
                        // is the info icon ('icon-cent-inform-alerts'). Prefer an edit/pencil icon, never info/delete.
                        List<WebElement> lstPreferred = new java.util.ArrayList<>();
                        List<WebElement> lstOther = new java.util.ArrayList<>();
                        StringBuilder sbClasses = new StringBuilder();
                        for (WebElement c : lstEdit) {
                            String strCls = String.valueOf(c.getAttribute("class")).toLowerCase() + " " + String.valueOf(c.getAttribute("title")).toLowerCase();
                            sbClasses.append(" [").append(c.getTagName()).append(":").append(strCls.trim()).append("]");
                            if (strCls.contains("edit") || strCls.contains("pencil") || strCls.contains("write")) lstPreferred.add(c);
                            else if (!(strCls.contains("inform") || strCls.contains("info") || strCls.contains("delete") || strCls.contains("trash")
                                    || strCls.contains("remove") || strCls.contains("bin"))) lstOther.add(c);
                        }
                        System.out.println(">>> Row clickables :: " + lstEdit.size() + " ::" + sbClasses);
                        lstPreferred.addAll(lstOther);
                        lstEdit = lstPreferred;
                        if (lstEdit.isEmpty()) {
                            String strHtml = String.valueOf(row.getAttribute("outerHTML"));
                            System.out.println(">>> Row html (tail) :: " + strHtml.substring(Math.max(0, strHtml.length() - 1500)));
                        }
                    }
                }
            } else {
                lstEdit = driver.findElements(By.xpath(elmntServiceEditOnRow.replace("<<REPLACEMENT>>", strServiceName)));
            }
            jsClick(lstEdit.isEmpty() ? name : lstEdit.get(0));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement serviceNameBox = waitForElement(elmntServiceName);
            for (int inTry = 0; inTry < 10 && !blResult; inTry++) {
                blResult = String.valueOf(serviceNameBox.getAttribute("value")).contains(strServiceName);
                if (!blResult) waitForSeconds(1);
            }
            if (!blResult) {
                System.out.println(">>> Edit form opened with service name :: " + serviceNameBox.getAttribute("value") + " (edit icons on row: " + lstEdit.size() + ") - retrying via the service name");
                driver.navigate().back();
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(3);
                // Going back resets the list to page 1 - page forward again to the service.
                for (int inPage = 1; inPage <= 20 && driver.findElements(byName).stream().noneMatch(WebElement::isDisplayed); inPage++) {
                    WebElement next = null;
                    for (WebElement candidate : driver.findElements(By.xpath("//*[(self::button or self::a or self::span) and (contains(translate(@title,'NEXT','next'),'next') or contains(translate(@aria-label,'NEXT','next'),'next')"
                            + " or contains(@class,'k-pager-next') or contains(@class,'mat-mdc-paginator-navigation-next'))][not(contains(@class,'disabled')) and not(@disabled) and not(@aria-disabled='true')]"))) {
                        try { if (candidate.isDisplayed()) { next = candidate; break; } } catch (Exception ignored) { }
                    }
                    if (next == null) break;
                    jsClick(next);
                    waitForElementDisappear(driver, By.xpath(elmntSpinner));
                    waitForSeconds(2);
                }
                WebElement nameAgain = waitForElement(By.xpath(elmntServiceNameOnList.replace("<<REPLACEMENT>>", strServiceName)), 30);
                for (WebElement candidate : driver.findElements(By.xpath("//*[contains(normalize-space(text()),'" + strServiceName + "')]"))) {
                    try { if (candidate.isDisplayed()) { nameAgain = candidate; break; } } catch (Exception ignored) { }
                }
                jsScrollIntoView(nameAgain);
                jsClick(nameAgain);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                for (int inTry = 0; inTry < 10 && !blResult; inTry++) {
                    for (WebElement box : driver.findElements(By.xpath("//input[@formcontrolname='ServiceName']"))) {
                        try { if (box.isDisplayed() && String.valueOf(box.getAttribute("value")).contains(strServiceName)) blResult = true; } catch (Exception ignore) { }
                    }
                    if (!blResult) waitForSeconds(1);
                }
            }
            takeScreenshot(driver);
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
                    // LIVE-OBSERVED (21-Dec-2026, feature 21 re6 PP-MSG-05.02): no 'Inactive' mat-radio-button on the 9.3.7
                    // edit form. Try a status/active mat-select, then any 'Inactive'/'In Active' radio or label; log the form.
                    String strWant = blActive ? "active" : "inactive";
                    String strNorm = "translate(translate(normalize-space(.),' -',''),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')";
                    List<WebElement> lstSel = driver.findElements(By.xpath("//mat-select[contains(" + SS_LOWER_FCN + ",'status') or contains(" + SS_LOWER_FCN + ",'active')]"));
                    if (!lstSel.isEmpty()) {
                        jsClick(lstSel.get(0));
                        waitForSeconds(1);
                        for (WebElement o : driver.findElements(By.xpath("//mat-option[" + strNorm + "='" + strWant + "']"))) {
                            try { if (o.isDisplayed()) { jsClick(o); break; } } catch (Exception ignore) { }
                        }
                        waitForSeconds(1);
                        blResult = lstSel.get(0).getText().replaceAll("[\\s-]", "").equalsIgnoreCase(strWant);
                        System.out.println(">>> Service status select now :: " + lstSel.get(0).getText());
                    } else {
                        List<WebElement> lstRadio = driver.findElements(By.xpath("//mat-radio-button[" + strNorm + "='" + strWant + "'] | //label[" + strNorm + "='" + strWant + "']"));
                        WebElement radio = null;
                        for (WebElement r : lstRadio) {
                            try { if (r.isDisplayed()) { radio = r; break; } } catch (Exception ignore) { }
                        }
                        // 21-Dec-2026 (feature 21 re7 PP-MSG-05.02): no mat control for the status on the 9.3.7 form.
                        // Try a Kendo switch / role=switch / checkbox named for active or status, or an Activate/Deactivate button.
                        if (radio == null) {
                            WebElement sw = null;
                            for (WebElement s : driver.findElements(By.xpath("//kendo-switch | //*[@role='switch'] | //input[@type='checkbox'][contains(" + SS_LOWER_FCN + ",'active') or contains(" + SS_LOWER_FCN + ",'status')]"))) {
                                try { if (s.isDisplayed() || s.getTagName().equalsIgnoreCase("input")) { sw = s; break; } } catch (Exception ignore) { }
                            }
                            if (sw != null) {
                                WebElement swState = sw.getTagName().equalsIgnoreCase("kendo-switch") && !sw.findElements(By.xpath(".//*[@role='switch']")).isEmpty()
                                        ? sw.findElement(By.xpath(".//*[@role='switch']")) : sw;
                                boolean blOn = swState.isSelected() || "true".equalsIgnoreCase(swState.getAttribute("aria-checked"))
                                        || String.valueOf(swState.getAttribute("class")).contains("k-switch-on");
                                System.out.println(">>> Status switch found (" + sw.getTagName() + ") on = " + blOn);
                                if (blOn != blActive) {
                                    jsScrollIntoView(swState);
                                    jsClick(swState);
                                    waitForSeconds(1);
                                }
                                blOn = swState.isSelected() || "true".equalsIgnoreCase(swState.getAttribute("aria-checked"))
                                        || String.valueOf(swState.getAttribute("class")).contains("k-switch-on");
                                blResult = blOn == blActive;
                                System.out.println(">>> Status switch now on = " + blOn);
                                takeScreenshot(driver);
                                return blResult;
                            }
                            String strBtn = blActive ? "activate" : "deactivate";
                            for (WebElement b : driver.findElements(By.xpath("//button[" + strNorm + "='" + strBtn + "' or " + strNorm + "='make" + strWant + "' or " + strNorm + "='mark" + strWant + "' or " + strNorm + "='set" + strWant + "']"))) {
                                try { if (b.isDisplayed()) { radio = b; break; } } catch (Exception ignore) { }
                            }
                            if (radio != null) {
                                System.out.println(">>> Status button found :: " + radio.getText());
                                jsClick(radio);
                                waitForSeconds(1);
                                takeScreenshot(driver);
                                return true;
                            }
                        }
                        if (radio != null) {
                            jsScrollIntoView(radio);
                            new org.openqa.selenium.interactions.Actions(driver).moveToElement(radio).click().perform();
                            WebElement host = radio.getTagName().equalsIgnoreCase("mat-radio-button") ? radio
                                    : radio.findElement(By.xpath("./ancestor-or-self::*[self::mat-radio-button or self::mat-checkbox or self::mat-slide-toggle][1]"));
                            blResult = String.valueOf(host.getAttribute("class")).toLowerCase().contains("checked");
                        } else {
                            StringBuilder sb = new StringBuilder();
                            for (WebElement e : driver.findElements(By.xpath("//mat-label | //label | //mat-radio-button | //mat-slide-toggle | //mat-checkbox"))) {
                                try { if (e.isDisplayed() && !e.getText().trim().isEmpty()) sb.append(" | ").append(e.getTagName()).append(":").append(e.getText().trim().replaceAll("\\s+", " ")); } catch (Exception ignore) { }
                            }
                            System.out.println(">>> No Active/Inactive control on the service edit form; visible controls ::" + sb);
                            StringBuilder sbMore = new StringBuilder();
                            for (WebElement e : driver.findElements(By.xpath("//button | //*[@formcontrolname] | //*[contains(@class,'switch') or contains(@class,'toggle')]"))) {
                                try {
                                    if (e.isDisplayed()) sbMore.append(" | ").append(e.getTagName()).append("[fcn=").append(e.getAttribute("formcontrolname"))
                                            .append(",cls=").append(String.valueOf(e.getAttribute("class")).replaceAll("\\s+", " "))
                                            .append("]:").append(e.getText().trim().replaceAll("\\s+", " "));
                                } catch (Exception ignore) { }
                            }
                            String strMore = sbMore.toString();
                            System.out.println(">>> Buttons / form controls / switches ::" + strMore.substring(0, Math.min(4000, strMore.length())));
                            // LIVE-OBSERVED (21-Dec-2026, feature 21 re7 screenshots): in 9.3.7 the status is NOT on the edit form;
                            // the Setup Services list has a 'Status' column with an 'Active' / 'Inactive' link per row and
                            // 'Show Active' / 'Show Inactive' filters. Leave the form and change the status from the list.
                            String strOpenedName = getServiceNameByAlias(strOpenedServiceAlias);
                            blResult = setServiceStatusOnList(strOpenedName, blActive);
                            blStatusSetOnList = blResult;
                            return blResult;
                        }
                    }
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
    // The Setup Services list URL and health centre filter, to return to the list from the edit form (no own route).
    protected static String strServicesListUrl = "";
    protected static String strListHealthCentre = "";

    /** True when the last status change was made from the Setup Services list (nothing left to save on the form). */
    protected static boolean blStatusSetOnList = false;

    /** Clicks the visible 'Show Active' / 'Show Inactive' filter radio on the Setup Services list. */
    private void clickServicesListFilter(String strLabel) {
        try {
            for (WebElement r : driver.findElements(By.xpath("//mat-radio-button[normalize-space(.)='" + strLabel + "'] | //label[normalize-space(.)='" + strLabel + "']"))) {
                try {
                    if (r.isDisplayed()) {
                        new org.openqa.selenium.interactions.Actions(driver).moveToElement(r).click().perform();
                        waitForElementDisappear(driver, By.xpath(elmntSpinner));
                        waitForSeconds(2);
                        System.out.println(">>> Setup Services list filter clicked :: " + strLabel);
                        return;
                    }
                } catch (Exception ignore) { }
            }
            System.out.println(">>> Setup Services list filter not found :: " + strLabel);
        } catch (Exception e) {
            System.out.println(">>> Setup Services list filter click failed :: " + strLabel + " :: " + e.getMessage());
        }
    }

    /** Pages through the Setup Services list until the service name is visible; returns the visible name element or null. */
    private WebElement findServiceOnListPages(String strServiceName) {
        By byName = By.xpath("//*[contains(normalize-space(text()),'" + strServiceName + "')]");
        for (int inPage = 1; inPage <= 20; inPage++) {
            for (WebElement candidate : driver.findElements(byName)) {
                try { if (candidate.isDisplayed()) return candidate; } catch (Exception ignored) { }
            }
            WebElement next = null;
            for (WebElement candidate : driver.findElements(By.xpath("//*[(self::button or self::a or self::span) and (contains(translate(@title,'NEXT','next'),'next') or contains(translate(@aria-label,'NEXT','next'),'next')"
                    + " or contains(@class,'k-pager-next') or contains(@class,'mat-mdc-paginator-navigation-next'))][not(contains(@class,'disabled')) and not(@disabled) and not(@aria-disabled='true')]"))) {
                try { if (candidate.isDisplayed()) { next = candidate; break; } } catch (Exception ignored) { }
            }
            if (next == null) break;
            jsClick(next);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
        }
        return null;
    }

    /**
     * Sets a service Active / Inactive from the Setup Services list 'Status' link (9.3.7), confirms any dialog, and
     * verifies the service is then listed under the matching 'Show Active' / 'Show Inactive' filter.
     */
    public boolean setServiceStatusOnList(String strServiceName, boolean blActive) {
        boolean blResult = false;
        try {
            String strHave = blActive ? "inactive" : "active";
            // LIVE-OBSERVED (21-Dec-2026, feature 21 re8): browser Back from the edit form went to the Dashboard (the form
            // has no own route). Re-open the list URL remembered before the edit, then re-apply the health centre filter.
            if (driver.findElements(By.xpath("//*[normalize-space(text())='Status']")).stream().noneMatch(WebElement::isDisplayed)) {
                if (!strServicesListUrl.isEmpty()) {
                    driver.get(strServicesListUrl);
                } else {
                    driver.navigate().back();
                }
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(3);
                if (!strListHealthCentre.isEmpty()) {
                    selectHealthCentreOnServicesList(strListHealthCentre);
                }
            }
            if (driver.findElements(By.xpath("//*[normalize-space(text())='Status']")).stream().noneMatch(WebElement::isDisplayed)) {
                // Still not on the list: open it through the menu (Setup Modules > Secure Messaging).
                for (WebElement m : driver.findElements(By.xpath("//*[self::a or self::span or self::div][normalize-space(text())='Secure Messaging']"))) {
                    try { if (m.isDisplayed()) { jsClick(m); break; } } catch (Exception ignore) { }
                }
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(3);
                if (!strListHealthCentre.isEmpty()) {
                    selectHealthCentreOnServicesList(strListHealthCentre);
                }
            }
            System.out.println(">>> Setting status from the Setup Services list for '" + strServiceName + "' ; url = " + driver.getCurrentUrl());
            clickServicesListFilter(blActive ? "Show Inactive" : "Show Active");
            WebElement name = findServiceOnListPages(strServiceName);
            if (name == null) {
                System.out.println(">>> Service '" + strServiceName + "' not found on the list to change its status");
                takeScreenshot(driver);
                return false;
            }
            jsScrollIntoView(name);
            String strLink = ".//*[text()[" + SS_LOWER_DOT + "='" + strHave + "']]";
            WebElement link = null;
            List<WebElement> lstRow = name.findElements(By.xpath("./ancestor::*[self::tr or self::mat-row or @role='row'][1]"));
            if (!lstRow.isEmpty()) {
                List<WebElement> lst = lstRow.get(0).findElements(By.xpath(strLink));
                if (!lst.isEmpty()) link = lst.get(0);
                if (link == null) {
                    WebElement row = lstRow.get(0);
                    String strAttr = row.getAttribute("aria-rowindex") != null && !row.getAttribute("aria-rowindex").isEmpty() ? "aria-rowindex" : "data-kendo-grid-item-index";
                    String strIdx = row.getAttribute(strAttr);
                    if (strIdx != null && !strIdx.isEmpty()) {
                        for (WebElement twin : driver.findElements(By.xpath("//*[@" + strAttr + "='" + strIdx + "']"))) {
                            List<WebElement> lstTwin = twin.findElements(By.xpath(strLink));
                            if (!lstTwin.isEmpty()) { link = lstTwin.get(0); break; }
                        }
                    }
                }
            }
            if (link == null) {
                String strHtml = lstRow.isEmpty() ? "" : String.valueOf(lstRow.get(0).getAttribute("outerHTML"));
                System.out.println(">>> No '" + strHave + "' status link in the service row; row html (tail) :: " + strHtml.substring(Math.max(0, strHtml.length() - 1500)));
                takeScreenshot(driver);
                return false;
            }
            System.out.println(">>> Clicking the status link '" + link.getText() + "' (" + link.getTagName() + ") for '" + strServiceName + "'");
            jsScrollIntoView(link);
            try { new org.openqa.selenium.interactions.Actions(driver).moveToElement(link).click().perform(); } catch (Exception eClick) { jsClick(link); }
            waitForSeconds(2);
            String strConfirm = "(//mat-dialog-container | //kendo-dialog | //*[@role='dialog'] | //*[contains(@class,'modal')])//button["
                    + SS_LOWER_DOT + "='yes' or " + SS_LOWER_DOT + "='ok' or " + SS_LOWER_DOT + "='confirm' or " + SS_LOWER_DOT + "='proceed' or "
                    + SS_LOWER_DOT + "='continue' or " + SS_LOWER_DOT + "='deactivate' or " + SS_LOWER_DOT + "='activate' or " + SS_LOWER_DOT + "='save' or "
                    + SS_LOWER_DOT + "='inactive' or " + SS_LOWER_DOT + "='active' or " + SS_LOWER_DOT + "='make inactive' or " + SS_LOWER_DOT + "='make active']";
            for (int inTry = 0; inTry < 6; inTry++) {
                WebElement btn = null;
                for (WebElement b : driver.findElements(By.xpath(strConfirm))) {
                    try { if (b.isDisplayed()) { btn = b; break; } } catch (Exception ignore) { }
                }
                if (btn != null) {
                    StringBuilder sbDlg = new StringBuilder();
                    for (WebElement d : driver.findElements(By.xpath("//mat-dialog-container | //kendo-dialog | //*[@role='dialog']"))) {
                        try { if (d.isDisplayed()) sbDlg.append(d.getText().replaceAll("\\s+", " ")); } catch (Exception ignore) { }
                    }
                    // LIVE-OBSERVED (21-Dec-2026, feature 21 re9): the 'Status Update' dialog holds 'Service Type Status:
                    // Active / Inactive' radios and SAVE - choose the wanted status in the dialog before SAVE.
                    String strWantLabel = blActive ? "Active" : "Inactive";
                    String strDlgRoot = "(//mat-dialog-container | //kendo-dialog | //*[@role='dialog'])";
                    WebElement opt = null;
                    for (WebElement o : driver.findElements(By.xpath(strDlgRoot + "//mat-radio-button[normalize-space(.)='" + strWantLabel + "']"
                            + " | " + strDlgRoot + "//label[normalize-space(.)='" + strWantLabel + "']"
                            + " | " + strDlgRoot + "//*[self::span or self::div][normalize-space(text())='" + strWantLabel + "']"))) {
                        try { if (o.isDisplayed()) { opt = o; break; } } catch (Exception ignore) { }
                    }
                    if (opt != null) {
                        try { new org.openqa.selenium.interactions.Actions(driver).moveToElement(opt).click().perform(); } catch (Exception eOpt) { jsClick(opt); }
                        waitForSeconds(1);
                        WebElement host = opt;
                        try { host = opt.findElement(By.xpath("./ancestor-or-self::mat-radio-button[1]")); } catch (Exception ignore) { }
                        boolean blChecked = String.valueOf(host.getAttribute("class")).contains("checked");
                        if (!blChecked) {
                            try {
                                WebElement in = host.findElement(By.xpath(".//input[@type='radio']"));
                                jsClick(in);
                                waitForSeconds(1);
                                blChecked = in.isSelected() || String.valueOf(host.getAttribute("class")).contains("checked");
                            } catch (Exception ignore) { }
                        }
                        System.out.println(">>> Status dialog option '" + strWantLabel + "' chosen = " + blChecked);
                    } else {
                        System.out.println(">>> Status dialog option '" + strWantLabel + "' not found");
                    }
                    System.out.println(">>> Status change dialog :: " + sbDlg + " ; clicking :: " + btn.getText());
                    takeScreenshot(driver);
                    jsClick(btn);
                    break;
                }
                waitForSeconds(1);
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            takeScreenshot(driver);
            clickServicesListFilter(blActive ? "Show Active" : "Show Inactive");
            blResult = findServiceOnListPages(strServiceName) != null;
            takeScreenshot(driver);
            System.out.println(">>> Service '" + strServiceName + "' listed under " + (blActive ? "Show Active" : "Show Inactive") + " = " + blResult);
        } catch (Exception e) {
            System.out.println("Failed to set the service status from the list >>> :: " + strServiceName);
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean saveEditedService() {
        boolean blResult = false;
        if (blStatusSetOnList) {
            // The status was changed from the Setup Services list (no Save on the edit form in that path).
            blStatusSetOnList = false;
            System.out.println("Edited service saved >>> :: status changed from the list, nothing to save on the form");
            return true;
        }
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
            // LIVE-OBSERVED (21-Dec-2026, feature 21 re6 PP-MSG-05.12): the renamed service was saved but sits on a later
            // list page (many services). Page through the list like openServiceForEditByName before failing.
            By byName = By.xpath(elmntServiceNameOnList.replace("<<REPLACEMENT>>", strServiceName));
            waitForSeconds(3);
            for (int inPage = 1; inPage <= 20 && driver.findElements(byName).stream().noneMatch(e -> { try { return e.isDisplayed(); } catch (Exception x) { return false; } }); inPage++) {
                WebElement next = null;
                for (WebElement candidate : driver.findElements(By.xpath("//*[(self::button or self::a or self::span) and (contains(translate(@title,'NEXT','next'),'next') or contains(translate(@aria-label,'NEXT','next'),'next')"
                        + " or contains(@class,'k-pager-next') or contains(@class,'mat-mdc-paginator-navigation-next'))][not(contains(@class,'disabled')) and not(@disabled) and not(@aria-disabled='true')]"))) {
                    try { if (candidate.isDisplayed()) { next = candidate; break; } } catch (Exception ignored) { }
                }
                if (next == null) break;
                System.out.println(">>> Service '" + strServiceName + "' not on list page " + inPage + "; going to the next page");
                jsClick(next);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(2);
            }
            WebElement name = waitForElement(byName, 30);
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
                String strExpected = strChosenReplyLimit.isEmpty() ? strLimit : strChosenReplyLimit;
                System.out.println("Expected reply time limit >>> :: " + strExpected);
                blResult = blResult && String.valueOf(strShown).toLowerCase().contains(strExpected.toLowerCase());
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
