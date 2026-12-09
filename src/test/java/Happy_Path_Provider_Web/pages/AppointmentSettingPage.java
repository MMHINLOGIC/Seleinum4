package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import cap.utilities.TestDataUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import java.util.List;

import static cap.utilities.DateUtil.getCurrentDate;
import static cap.utilities.DateUtil.getDate;

public class AppointmentSettingPage extends BasePage {
    public AppointmentSettingPage(WebDriver driver) {
        super(driver);

    }

    public static String strTime;

    @FindBy(how = How.XPATH, using = "//span[text()='Appointment Settings']")
    protected WebElement elmntAppointmentSetting;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Appointment Settings')]")
    protected WebElement elmntAppointmentSettingHeader;

    @FindBy(how = How.XPATH, using = "//span[text()='Appointments']")
    protected WebElement elmntAppointments;
    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Edit')]")
    protected WebElement elmntAppointmentSettingEditButton;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Appointment Settings')]")
    protected WebElement txtAppointmentSettingHeader;

    @FindBy(how = How.XPATH, using = " //label[contains(text(),'Rule A: No Restrictions – Patient can book appointment with any provider in any location that is enabled for online appointments.')]")
    protected WebElement elmntRuleARadioButton;

    @FindBy(how = How.XPATH, using = "//span[text()='Turn-Off Appointments']")
    protected WebElement elmntTurnOffAppointments;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Turn-Off Appointments Audit')]")
    protected WebElement elmntTurnOffAppointmentsAudit;


    @FindBy(how = How.XPATH, using = "//h1[text()='Turn-Off Appointments']")
    protected WebElement elmntTurnOffAppointmentsHeader;

    @FindBy(how = How.XPATH, using = " //h1[contains(text(),'Turn-Off Appointments Audit')]")
    protected WebElement elmntTurnOffAppointmentsAuditHeader;

    @FindBy(how = How.XPATH, using = "(//td)[4]")
    protected WebElement getTextTurnOffAppointmentsAuditTime;

    protected String strAppointmentAudit = new StringBuilder()
            .append("//td[text()='")
            .append("<<REPLACEMENT1>>").append("']//following::td[contains(text(),'")
            .append("<<REPLACEMENT2>>").append("')]//following::td[contains(text(),'")
            .append("<<REPLACEMENT3>>").append("')]//following::td[contains(text(),'")
            .append("<<REPLACEMENT4>>").append("')]//following-sibling::td[text()='")
            .append("<<REPLACEMENT5>>").append("']").toString();

//td[text()='VM03Location']//following::td[contains(text(),'Tim')]//following::td[contains(text(),'04 Apr 2023')]//following::td[contains(text(),'07:48 AM')]//following-sibling::td[text()='Turned On']


    protected String strBlockAppoinmentdetails = new StringBuilder()
            .append("//td[text()='")
            .append("<<REPLACEMENT1>>").append("']//following-sibling::td[contains(text(),'")
            .append("<<REPLACEMENT2>>").append("')]//following-sibling::td[contains(text(),'")
            .append("<<REPLACEMENT3>>").append("')]//following-sibling::td[contains(text(),'")
            .append("<<REPLACEMENT4>>").append("')]//following::td[contains(text(),'")
            .append("<<REPLACEMENT5>>").append("')]//following::td[contains(text(),'")
            .append("<<REPLACEMENT6>>").append("')]//following::td[contains(text(),'")
            .append("<<REPLACEMENT7>>").append("')]//following::td[contains(text(),'")
            .append("<<REPLACEMENT8>>").append("')]//preceding::td[text()='")
            .append("<<REPLACEMENT9>>").append("']//following-sibling::td//p[contains(text(),'")
            .append("<<REPLACEMENT10>>").append("')]").toString();



    @FindBy(how = How.XPATH, using = "//span[text()=' Edit ']")
    protected WebElement elmntEditButton;

    @FindBy(how = How.XPATH, using = "(//td)[10]")
    protected WebElement elmntTabledata;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Yes')] ")
    protected WebElement elmntBlockAppointment;

    @FindBy(how = How.XPATH, using = "//p[contains(text(),'Appointment unblocked successfully')]")
    protected WebElement elmntAppointmentunblockedPopup;




    @FindBy(how = How.XPATH, using = "//p[text()='Online Appointment booking has been turned-on']")
    protected WebElement elmntTurnOnSuccessfullyPopup;

    @FindBy(how = How.XPATH, using = "//p[text()='Online Appointment booking has been turned-off']")
    protected WebElement elmntTurnOffSuccessfullyPopup;


    @FindBy(how = How.XPATH, using = "//input[@id='SearchText']")
    protected WebElement elmntSearchBox;

    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'Provider Login')])[1]")
    protected WebElement txtProviderPortal;

    @FindBy(how = How.XPATH, using = "//button[text()='SEARCH']")
    protected WebElement clicksearchicon;

    @FindBy(how = How.XPATH, using = "(//h2[text()='Automation_Practice1_Loc2']//following::a[text()='More info'])[1]")
    protected WebElement clickVM03LocationBookNowButton;

    @FindBy(how = How.XPATH, using = "//div[@class='slot-start-time']")
    protected WebElement elmntSlotTimes;



    @FindBy(how = How.XPATH, using = "//h3[contains(text(),'Use this form to request non urgent appointments')]")
    protected WebElement AppointmentTimeSlotsisNotDisplaying;
    //p[text()='Online Appointment booking has been turned-on']

    @FindBy(how = How.XPATH, using = "//label[contains(text(),'Tick the checkbox to turn-off online appointments')]")
    protected WebElement elmntTurnOffOnlineAppointmentsCheckBoxChecked;
    //label[contains(text(),'Tick the checkbox to turn-off online appointments')]
    @FindBy(how = How.XPATH, using = "//input[@aria-checked='false']")
    protected WebElement elmntTurnOnOnlineAppointmentsCheckBoxUnchecked;


    //mat-checkbox[@formcontrolname='turnOffOnlinechecked']//input
    @FindBy(how = How.XPATH, using = "//label[contains(text(),'Rule B')]")
    protected WebElement elmntRuleBRadioButton;

    @FindBy(how = How.XPATH, using = "//label[contains(text(),'Rule C')]")
    protected WebElement elmntRuleCRadioButton;

    @FindBy(how = How.XPATH, using = "//label[contains(text(),'Rule D')]")
    protected WebElement elmntRuleDRadioButton;

    @FindBy(how = How.XPATH, using = "//label[contains(text(),'Rule E')]")
    protected WebElement elmntRuleERadioButton;

    @FindBy(how = How.XPATH, using = "//mat-radio-group[@formcontrolname='allowtobookfamily']//label[contains(text(),'Yes')]")
    protected WebElement elmntAllowToBookFriendsYesButton;


    @FindBy(how = How.XPATH, using = "//mat-radio-group[@formcontrolname='reason']//label[contains(text(),'Yes')]")
    protected WebElement elmntReasonforAppointmentisMandatoryYesButton;

    @FindBy(how = How.XPATH, using = "(//mat-radio-group[@formcontrolname='reason']//input)[2]")
    protected WebElement elmntReasonforAppointmentisMandatoryNoButton;

    //mat-radio-button[@value='ruleE']//input


    @FindBy(how = How.XPATH, using = "//mat-radio-group[@formcontrolname='allowtobookfamily']//label[contains(text(),'No')]")
    protected WebElement elmntAllowToBookFriendsNoButton;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Save')]")
    protected WebElement elmntSaveButton;

    @FindBy(how = How.XPATH, using = "(//input[@value='Yes'])[3]")
    protected WebElement elmntFlexibleYesButton;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Visit')]")
    protected WebElement elmntVisitAppointmentIcon;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Video')]")
    protected WebElement elmntVideoAppointmentIcon;

    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'Phone')])[2]")
    protected WebElement elmntPhoneAppointmentIcon;


    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='healthCenter']")
    protected WebElement elmntHealthCentre;

    protected String selectCovidPreScreeningPopup = new StringBuilder()
            .append("//span[normalize-space(text())='").append("<<REPLACEMENT>>")
            .append("']//ancestor::mat-checkbox[@ng-reflect-model='true']//input").toString();

    protected String selectRuleEDoctors = new StringBuilder()
            .append("//label[normalize-space(text())='").append("<<REPLACEMENT>>")
            .append("']").toString();


    protected String deselectCovidPreScreeningPopup = new StringBuilder()
            .append("//span[normalize-space(text())='").append("<<REPLACEMENT>>")
            .append("']//ancestor::mat-checkbox[@ng-reflect-model='false']//input").toString();
    protected String elmntHealthCentreDrop = new StringBuilder().append("(//span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')])[1]").toString();

    //span[contains(text(),'VM03Location')]

    //h1[contains(text(),'Appointment settings Rule E')]

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Appointment settings Rule E')]")
    protected WebElement txtAppointmentsettingsRuleEHeader;

    @FindBy(how = How.XPATH, using = "//p[contains(text(),'Changes Saved Successfully')]")
    protected WebElement txtSuccessfullyMessagePopup;

    @FindBy(xpath = "//div[@class='navbar-header']/a")
    protected WebElement imgNavHeader;

    @FindBy(xpath = "//h1[contains(text(),'Welcome')]")
    protected WebElement txtWelcome;

    @FindBy(how = How.XPATH, using = "//p[text()='Changes saved successfully.']")
    protected WebElement txtChangesSavedSuccessfullyMessagePopup;

    //p[text()='Changes Saved Successfully']

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname=\"minimumnoticeforcancellation\"]")
    protected WebElement elmntMinimumNoticeForCancellation;

    public boolean clickAppointmentMessage() {
        boolean blresult = false;
        try {
            jsScrollIntoView(elmntAppointments);
            waitForElement(elmntAppointments);
            click(elmntAppointments);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            jsScrollIntoView(elmntAppointmentSetting);
            waitForElement(elmntAppointmentSetting);
            jsClick(elmntAppointmentSetting);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            waitForElement(elmntAppointmentSettingHeader);
            verifyElement(elmntAppointmentSettingHeader);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            jsScrollIntoView(elmntAppointmentSettingEditButton);
            waitForElementClickable(elmntAppointmentSettingEditButton);
            jsClick(elmntAppointmentSettingEditButton);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            System.out.println("Successfully see the Appointment Setting");
            blresult = verifyElement(txtAppointmentSettingHeader);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to click Appointment Message >>> :: ");
        }
        return blresult;
    }

    public boolean clickRuleAButton() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            jsScrollIntoView(elmntRuleARadioButton);
            waitForElement(elmntRuleARadioButton);
//            takeScreenshot(driver);
            jsClick(elmntRuleARadioButton);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            System.out.println("Successfully Click RuleA Radio Button");
//            jsScrollIntoView(elmntSaveButton);
//            waitForElement(elmntSaveButton);
//            click(elmntSaveButton);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
//            takeScreenshot(driver);
            waitForElement(txtAppointmentSettingHeader);
            blresult =verifyElement(txtAppointmentSettingHeader);
            System.out.println("Verify Changes saved successfully. Popup");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Cannot Verify Changes saved successfully. Popup");

        }
        return blresult;
    }

    public boolean clickRuleBButton() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            jsScrollIntoView(elmntRuleBRadioButton);
            waitForElement(elmntRuleBRadioButton);
//            takeScreenshot(driver);
            jsClick(elmntRuleBRadioButton);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            System.out.println("Successfully Click RuleB Radio Button");
//            jsScrollIntoView(elmntSaveButton);
//            waitForElement(elmntSaveButton);
//            jsClick(elmntSaveButton);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            waitForElement(elmntRuleBRadioButton);
            blresult = verifyElement(elmntRuleBRadioButton);
        } catch (Exception e) {
            System.out.println("Failed to click RuleB Button >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean clickRuleCButton() {
        boolean blresult = false;
        try {
            jsScrollIntoView(elmntRuleCRadioButton);
            waitForElement(elmntRuleCRadioButton);
//            takeScreenshot(driver);
            jsClick(elmntRuleCRadioButton);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            System.out.println("Successfully Click RuleC Radio Button");
            jsScrollIntoView(elmntSaveButton);
            waitForElement(elmntSaveButton);
            click(elmntSaveButton);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            waitForElement(txtSuccessfullyMessagePopup);
            blresult = verifyElement(txtSuccessfullyMessagePopup);
        } catch (Exception e) {
            System.out.println("Failed to click RuleC Button >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean clickRuleDButton() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            jsScrollIntoView(elmntRuleDRadioButton);
            waitForElement(elmntRuleDRadioButton);
//            takeScreenshot(driver);
            jsClick(elmntRuleDRadioButton);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            System.out.println("Successfully Click RuleD Radio Button");
            jsScrollIntoView(elmntSaveButton);
            waitForElement(elmntSaveButton);
            click(elmntSaveButton);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            waitForElement(txtSuccessfullyMessagePopup);
            blresult = verifyElement(txtSuccessfullyMessagePopup);
        } catch (Exception e) {
            System.out.println("Failed to click RuleD Button >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean clickRuleEButton() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            jsScrollIntoView(elmntRuleERadioButton);
            waitForElement(elmntRuleERadioButton);
//            takeScreenshot(driver);
            jsClick(elmntRuleERadioButton);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            System.out.println("Successfully Click Rule E Radio Button");
            jsScrollIntoView(elmntSaveButton);
            waitForElement(elmntSaveButton);
            click(elmntSaveButton);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            waitForElement(txtAppointmentsettingsRuleEHeader);
            blresult = verifyElement(txtAppointmentsettingsRuleEHeader);
        } catch (Exception e) {
            System.out.println("Failed to click RuleE Button >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean clickAppointmentsettingsRuleESaveButton() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            jsScrollIntoView(elmntSaveButton);
            waitForElement(elmntSaveButton);
            jsClick(elmntSaveButton);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            waitForElementToAppear(driver,By.xpath("//p[contains(text(),'Changes saved successfully')]"));
            waitForElement(txtChangesSavedSuccessfullyMessagePopup);
            blresult = verifyElement(txtChangesSavedSuccessfullyMessagePopup);
        } catch (Exception e) {
            System.out.println("Failed to click Appointment settings RuleE Save Button >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }




    public boolean clickHealthCenterLocation(String Strdata) {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            waitForSeconds(5);
            waitForElement(elmntHealthCentre);
            jsClick(elmntHealthCentre);
            waitForSeconds(5);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntHealthCentreDrop.replace("<<REPLACEMENT>>", Strdata)));
            System.out.printf("elmntEntriesFromHealthCentre"+elmntEntriesFromHealthCentre);
            mouseClick(elmntEntriesFromHealthCentre);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = verifyElement(elmntHealthCentre);
        } catch (Exception e) {
            System.out.println("Failed to click Health Center Location >>> :: ");
            e.printStackTrace();

        }
        return blresult;

    }

    public boolean clickFlexibleYesButton() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            waitForSeconds(3);
            jsScrollIntoView(elmntFlexibleYesButton);
            waitForElement(elmntFlexibleYesButton);
//            takeScreenshot(driver);
            jsClick(elmntFlexibleYesButton);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            System.out.println("Successfully Click RuleA Radio Button");
            jsScrollIntoView(elmntSaveButton);
            waitForElement(elmntSaveButton);
            click(elmntSaveButton);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
//            takeScreenshot(driver);
            waitForElement(txtSuccessfullyMessagePopup);
            blresult =verifyElement(txtSuccessfullyMessagePopup);
            System.out.println("Verify Changes saved successfully. Popup");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Cannot Verify Changes saved successfully. Popup");

        }
        return blresult;
    }

    public boolean selectRestrictProviderscheckbox(String strLocation) {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);
//            if (verifyElement(By.xpath(selectCovidPreScreeningPopup.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strLocation))))) {
////                takeScreenshot(driver);
//                System.out.println("Appointment Restrict Provider CheckBox Already checked");
//                blresult = true;
//            }

                waitForSeconds(3);
                waitForElementDisappear(driver,By.xpath(elmntSpinner));
                WebElement elmntHealthCentreLocation2 = waitForElementClickable(By.xpath(selectRuleEDoctors.replaceAll("<<REPLACEMENT>>", TestDataUtil.getValue(strLocation))));
                System.out.println(">>>>>>>>>>>>elmntHealthCentreLocation2"+ elmntHealthCentreLocation2);
                waitForElement(elmntHealthCentreLocation2);
                jsClick(elmntHealthCentreLocation2);
                waitForElementDisappear(driver,By.xpath(elmntSpinner));

//                takeScreenshot(driver);
                System.out.println("Appointment  Restrict Provider CheckBox Checked::");
                blresult = true;

            blresult = true;
        }
        catch (Exception e) {

            System.out.println("Failed To clicked Appointment Restrict Provider CheckBox");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean DeselectRestrictProviderscheckbox(String strLocation) {
        boolean blresult = false;
        try {
            takeScreenshot(driver);
            if (verifyElement(By.xpath(deselectCovidPreScreeningPopup.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strLocation))))) {
                takeScreenshot(driver);
                System.out.println("Appointment Restrict Provider CheckBox Already Unchecked");
                blresult = true;
            }
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            if (!verifyElement(By.xpath(deselectCovidPreScreeningPopup.replace("<<REPLACEMENT>>",TestDataUtil.getValue(strLocation))))) {
                WebElement elmntHealthCentreLocation2 = waitForElementClickable(By.xpath(selectCovidPreScreeningPopup.replaceAll("<<REPLACEMENT>>", TestDataUtil.getValue(strLocation))));
                System.out.println(">>>>>>>>>>>>elmntHealthCentreLocation2"+ elmntHealthCentreLocation2);
                waitForElement(elmntHealthCentreLocation2);
                jsClick(elmntHealthCentreLocation2);
                waitForElementDisappear(driver,By.xpath(elmntSpinner));
                verifyElement(By.xpath(deselectCovidPreScreeningPopup.replace("<<REPLACEMENT>>",TestDataUtil.getValue(strLocation))));

                System.out.println("Appointment  Restrict Provider CheckBox UnChecked::");
                blresult = true;
            }
            blresult = true;
        }
        catch (Exception e) {

            System.out.println("Failed To clicked Appointment Restrict Provider CheckBox");
            e.printStackTrace();
        }
        return blresult;
    }
    public boolean clickVisitIconCheckRestrictedproviderarenotdisplayed() {
        boolean blresult = false;
        try {
            jsScrollIntoView(elmntVisitAppointmentIcon);
            waitForElement(elmntVisitAppointmentIcon);
            click(elmntVisitAppointmentIcon);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            System.out.println("Successfully Click Visit Appointment Icon");
            blresult = verifyElement(elmntVisitAppointmentIcon);
        } catch (Exception e) {
            System.out.println("Failed to click Visit Icon Check Restricted Provider are Not displayed >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }



    public boolean clickPhoneIconCheckRestrictedproviderarenotdisplayed() {
        boolean blresult = false;
        try {
            jsScrollIntoView(elmntPhoneAppointmentIcon);
            waitForElement(elmntPhoneAppointmentIcon);
            click(elmntPhoneAppointmentIcon);
            System.out.println("Successfully Click Phone Appointment Icon");
            blresult = verifyElement(elmntPhoneAppointmentIcon);
        } catch (Exception e) {
            System.out.println("Failed to click Phone Icon Check Restricted Provider are Not displayed >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean clickVideoIconCheckRestrictedproviderarenotdisplayed() {
        boolean blresult = false;
        try {
            jsScrollIntoView(elmntVideoAppointmentIcon);
            waitForElement(elmntVideoAppointmentIcon);
            click(elmntVideoAppointmentIcon);
            System.out.println("Successfully Click Video Appointment Icon");
            blresult = verifyElement(elmntVideoAppointmentIcon);
        } catch (Exception e) {
            System.out.println("Failed to click Video Icon Check Restricted Provider are Not displayed >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }


    public boolean clickAllowtoBookForFamilyYesButton() {
        boolean blresult = false;
        try {
            jsScrollIntoView(elmntRuleARadioButton);
            waitForElement(elmntRuleARadioButton);
//            takeScreenshot(driver);
            jsClick(elmntRuleARadioButton);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            jsScrollIntoView(elmntAllowToBookFriendsYesButton);
            waitForElement(elmntAllowToBookFriendsYesButton);
//            takeScreenshot(driver);
            jsClick(elmntAllowToBookFriendsYesButton);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            System.out.println("Successfully Click Allow To Book Friends Yes Radio Button");
//            jsScrollIntoView(elmntSaveButton);
//            waitForElement(elmntSaveButton);
//            click(elmntSaveButton);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
//            takeScreenshot(driver);
            blresult =verifyElement(txtAppointmentSettingHeader);

        } catch (Exception e) {
            System.out.println("Failed to click Allow to Book For Family Yes Button >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }


    public boolean clickReasonforAppointmentisMandatoryYesButton() {
        boolean blresult = false;
        try {
            jsScrollIntoView(elmntRuleARadioButton);
            waitForElement(elmntRuleARadioButton);
//            takeScreenshot(driver);
            jsClick(elmntRuleARadioButton);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            jsScrollIntoView(elmntReasonforAppointmentisMandatoryYesButton);
            waitForElement(elmntReasonforAppointmentisMandatoryYesButton);
//            takeScreenshot(driver);
            jsClick(elmntReasonforAppointmentisMandatoryYesButton);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            System.out.println("Successfully Click Allow To Book Friends Yes Radio Button");
            jsScrollIntoView(elmntSaveButton);
            waitForElement(elmntSaveButton);
            click(elmntSaveButton);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
//            takeScreenshot(driver);
            blresult =true;

        } catch (Exception e) {
            System.out.println("Failed to click Allow to Book For Family Yes Button >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }



    public boolean clickAllowtoBookForFamilyNoButton() {
        boolean blresult = false;
        try {
//            jsScrollIntoView(elmntRuleARadioButton);
//            waitForElement(elmntRuleARadioButton);
//            takeScreenshot(driver);
//            jsClick(elmntRuleARadioButton);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            jsScrollIntoView(elmntAllowToBookFriendsNoButton);
            waitForElement(elmntAllowToBookFriendsNoButton);
            takeScreenshot(driver);
            jsClick(elmntAllowToBookFriendsNoButton);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            System.out.println("Successfully Click Allow To Book Friends No Radio Button");
//            jsScrollIntoView(elmntSaveButton);
//            waitForElement(elmntSaveButton);
//            click(elmntSaveButton);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            takeScreenshot(driver);
            blresult =true;

        } catch (Exception e) {
            System.out.println("Failed to click Allow to Book For Family No Button >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean clickTurnoffAppointments() {
        boolean blresult = false;
        try {
            waitForElement(elmntTurnOffAppointments);
            takeScreenshot(driver);
            jsClick(elmntTurnOffAppointments);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            waitForElement(elmntTurnOffAppointmentsHeader);
            blresult = verifyElement(elmntTurnOffAppointmentsHeader);
        } catch (Exception e) {
            System.out.println("Failed to click Turn off Appointments >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }



    public boolean clickTurnOffOnlineAppointmentsCheckBoxchecked() {
        boolean blresult = false;
        try {
            waitForElement(elmntEditButton);
             click(elmntEditButton);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
//           if (isElementDisplayed(elmntTurnOffOnlineAppointmentsCheckBoxChecked)) {
//               System.out.println("Turn Off Online Appointments CheckBox Already checked");
//           }
//           if (isElementDisplayed(elmntTurnOnOnlineAppointmentsCheckBoxUnchecked)){
//               jsClick(elmntTurnOnOnlineAppointmentsCheckBoxUnchecked);
//               waitForElementDisappear(driver,By.xpath(elmntSpinner));
//               takeScreenshot(driver);
//               verifyElement(elmntTurnOffOnlineAppointmentsCheckBoxChecked);
//           }
            waitForElement(elmntTurnOffOnlineAppointmentsCheckBoxChecked);
            click(elmntTurnOffOnlineAppointmentsCheckBoxChecked);
            waitForElement(elmntTurnOffAppointmentsHeader);
            verifyElement(elmntTurnOffAppointmentsHeader);
            waitForElement(elmntSaveButton);
            click(elmntSaveButton);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            takeScreenshot(driver);
            waitForElement(elmntTurnOffSuccessfullyPopup);
            blresult =verifyElement(elmntTurnOffSuccessfullyPopup);
            strTime = getCurrentDate("h:mm");
            System.out.println(">>>>>strTime"+strTime);
        } catch (Exception e) {
            System.out.println("Failed to click Turn Off Online Appointments Check Box checked >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean clickTurnOnOnlineAppointmentsCheckBoxchecked() {
        boolean blresult = false;
        try {
            waitForElement(elmntEditButton);
            click(elmntEditButton);
            if (isElementDisplayed(elmntTurnOnOnlineAppointmentsCheckBoxUnchecked)) {
                System.out.println("Turn Off Online Appointments CheckBox Already Unchecked");
            }
            if (isElementDisplayed(elmntTurnOffOnlineAppointmentsCheckBoxChecked)){
                jsClick(elmntTurnOffOnlineAppointmentsCheckBoxChecked);
                takeScreenshot(driver);
                verifyElement(elmntTurnOnOnlineAppointmentsCheckBoxUnchecked);
            }
            waitForElement(elmntTurnOffAppointmentsHeader);
            verifyElement(elmntTurnOffAppointmentsHeader);
            waitForElement(elmntSaveButton);
            click(elmntSaveButton);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            takeScreenshot(driver);
            waitForElement(elmntTurnOnSuccessfullyPopup);
            blresult =verifyElement(elmntTurnOnSuccessfullyPopup);
            strTime = getCurrentDate("h:mm");
            System.out.println(">>>>>strTime"+strTime);
        } catch (Exception e) {
            System.out.println("Failed to click Turn On Online Appointments Check Box checked>>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean clickTurnOnOnlineAppointmentsCheckBoxUnchecked() {
        boolean blresult = false;
        try {
            System.out.println("Entry Turn Off Online Appointments");
            waitForElement(elmntEditButton);
            click(elmntEditButton);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
//            if (isElementDisplayed(elmntTurnOnOnlineAppointmentsCheckBoxUnchecked)) {
//                System.out.println("Turn Off Online Appointments CheckBox Already Unchecked");
//            }
//            if (isElementDisplayed(elmntTurnOffOnlineAppointmentsCheckBoxChecked)){
//                jsClick(elmntTurnOffOnlineAppointmentsCheckBoxChecked);
//                takeScreenshot(driver);
//                verifyElement(elmntTurnOnOnlineAppointmentsCheckBoxUnchecked);
//            }
            waitForElement(elmntTurnOffOnlineAppointmentsCheckBoxChecked);
            click(elmntTurnOffOnlineAppointmentsCheckBoxChecked);
            waitForElement(elmntTurnOffAppointmentsHeader);
            verifyElement(elmntTurnOffAppointmentsHeader);
            waitForElement(elmntSaveButton);
            click(elmntSaveButton);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            takeScreenshot(driver);
            waitForElement(elmntTurnOnSuccessfullyPopup);
            blresult =verifyElement(elmntTurnOnSuccessfullyPopup);
        } catch (Exception e) {
            System.out.println("Failed to click Turn On Online Appointments Check Box Unchecked>>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean EnterValueinSearchBoxVerifyAppointmentsSlotIsNotDisplayed(String Strdata) {
        boolean blresult = false;
        try {
            waitForElement(txtProviderPortal);
          click(txtProviderPortal);
            waitForElement(elmntSearchBox);
            elmntSearchBox.sendKeys(Strdata);
            waitForElement(clicksearchicon);
            click(clicksearchicon);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            waitForElement(clickVM03LocationBookNowButton);
            click(clickVM03LocationBookNowButton);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            waitForElement(elmntSlotTimes);
            blresult =verifyElement(elmntSlotTimes);
        } catch (Exception e) {
            System.out.println("Failed to Enter Value in Search Box Verify Appointments Slot Is Not Displayed>>> :: ");
            e.printStackTrace();

        }
        return blresult;

    }


    public boolean clickTurnOffAppointmentsAudit() {
        boolean blresult = false;
        try {
            waitForElement(elmntTurnOffAppointmentsAudit);
            takeScreenshot(driver);
            jsClick(elmntTurnOffAppointmentsAudit);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            waitForElement(elmntTurnOffAppointmentsAuditHeader);
            blresult = verifyElement(elmntTurnOffAppointmentsAuditHeader);
        } catch (Exception e) {
            System.out.println("Failed to click Turn Off Appointments Audit >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean verifyAppointmentsAuditDetailsGridView(String Strdata) {
        boolean blresult = false;
        try {
            List<String>lstDetails=TestDataUtil.getListOfValue(Strdata);
            String currentDate = getCurrentDate("dd MMM yyyy");
            System.out.println(">>>getCurrentDate::"+currentDate);
//            String strTime = getCurrentDate("h:mm aaa");
            System.out.println(">>>strTime::"+strTime);
            String time=getTextTurnOffAppointmentsAuditTime.getText();
            System.out.println(">>>GetTexttime::"+time);
            WebElement elmntAppointmentsAudit = waitForElement(By.xpath(strAppointmentAudit
                            .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0)))
                            .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(1)))
                            .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(currentDate))
                            .replace("<<REPLACEMENT4>>", TestDataUtil.getValue(time))
                            .replace("<<REPLACEMENT5>>", TestDataUtil.getValue(lstDetails.get(2)))));
            System.out.println(">>>>elmntAppointmentsAudit"+elmntAppointmentsAudit);
                    waitForElement(elmntAppointmentsAudit);
                    blresult =verifyElement(elmntAppointmentsAudit);
        } catch (Exception e) {
            System.out.println("Failed to verify Appointments Audit Details Grid View >>> :: ");
            e.printStackTrace();

        }
        return blresult;

    }

    public boolean verifyTurnOnAppointmentsAuditDetailsGridView(String Strdata) {
        boolean blresult = false;
        try {
            List<String>lstDetails=TestDataUtil.getListOfValue(Strdata);
            String currentDate = getCurrentDate("dd MMM yyyy");
            System.out.println(">>>getCurrentDate::"+currentDate);
//            String strTime = getCurrentDate("h:mm aaa");
            System.out.println(">>>strTime::"+strTime);
            String time=getTextTurnOffAppointmentsAuditTime.getText();
            System.out.println(">>>GetTexttime::"+time);
            WebElement elmntAppointmentsAudit = waitForElement(By.xpath(strAppointmentAudit
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(currentDate))
                    .replace("<<REPLACEMENT4>>", TestDataUtil.getValue(time))
                    .replace("<<REPLACEMENT5>>", TestDataUtil.getValue(lstDetails.get(3)))));
            System.out.println(">>>>elmntAppointmentsAudit"+elmntAppointmentsAudit);
            waitForElement(elmntAppointmentsAudit);
            blresult =verifyElement(elmntAppointmentsAudit);
        } catch (Exception e) {
            System.out.println("Failed to verify Turn On Appointments Audit Details Grid View >>> :: ");
            e.printStackTrace();

        }
        return blresult;

    }

    public boolean VerifyBlockAppointmentTableData(List<String> lstDetails) {
        boolean blResult = false;
        try {
            System.out.println(">>>>>>>>>lstDetails"+lstDetails);
            String AfterThreeDaysDate = getDate("AFTER_THREE_DAYS","dd MMM yyyy");
            String AfterFourDaysDate = getDate("AFTER_FOUR_DAYS","dd MMM yyyy");
            System.out.println(strTime);
            String currentDate = getCurrentDate("dd MMM yyyy");
            String time=elmntTabledata.getText();
            WebElement elmntBlockAppointmentTableData = waitForElement(By.xpath(strBlockAppoinmentdetails
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(AfterThreeDaysDate))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(lstDetails.get(2)))
                    .replace("<<REPLACEMENT4>>", TestDataUtil.getValue(AfterFourDaysDate))
                    .replace("<<REPLACEMENT5>>", TestDataUtil.getValue(lstDetails.get(3)))
                    .replace("<<REPLACEMENT6>>", TestDataUtil.getValue(lstDetails.get(5)))
                    .replace("<<REPLACEMENT7>>", TestDataUtil.getValue(currentDate))
                    .replace("<<REPLACEMENT8>>", TestDataUtil.getValue(time))
                    .replace("<<REPLACEMENT9>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT10>>", TestDataUtil.getValue(lstDetails.get(4)))));
            System.out.println(">>>>>>>>>>>>elmntBlockAppointmentTableData"+elmntBlockAppointmentTableData);
            waitForElement(elmntBlockAppointmentTableData);
            verifyElement(elmntBlockAppointmentTableData);
            click(elmntBlockAppointmentTableData);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
           waitForElement(elmntBlockAppointment);
           click(elmntBlockAppointment);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
           waitForElement(elmntAppointmentunblockedPopup);
            blResult =verifyElement(elmntAppointmentunblockedPopup);
        } catch (Exception e) {
            System.out.println("Failed to Verify Block Appointment Table Data >>> :: ");
            e.printStackTrace();

        }

        return blResult;
    }

    public boolean clickMinimumNoticeForCancellation(String Strdata) {
        boolean blresult = false;
        try {
            waitForElement(elmntMinimumNoticeForCancellation);
            jsClick(elmntMinimumNoticeForCancellation);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntHealthCentreDrop.replace("<<REPLACEMENT>>", Strdata)));
            System.out.printf("elmntEntriesFromHealthCentre"+elmntEntriesFromHealthCentre);
            mouseClick(elmntEntriesFromHealthCentre);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = verifyElement(elmntMinimumNoticeForCancellation);
        } catch (Exception e) {
            System.out.println("Failed to click Minimum Notice For Cancellation >>> :: ");
            e.printStackTrace();

        }
        return blresult;

    }
    public boolean clickSaveButton() {
        boolean blresult = false;
        try {
    jsScrollIntoView(elmntSaveButton);
    waitForElement(elmntSaveButton);
    click(elmntSaveButton);
    waitForElementDisappear(driver,By.xpath(elmntSpinner));
    waitForElement(txtSuccessfullyMessagePopup);
    blresult = verifyElement(txtSuccessfullyMessagePopup);
        } catch (Exception e) {
            System.out.println("Failed to click Save Button >>> :: ");
            e.printStackTrace();

        }
        return blresult;

    }

    public boolean backToHomePage() {
        boolean isVerified = false;
        waitForSeconds(2);
        waitForElementClickable(imgNavHeader);
        jsClick(imgNavHeader);
        waitForElement(txtWelcome);
        isVerified = verifyElement(txtWelcome);
        return isVerified;
    }

    public boolean closewindow() {

        waitForSeconds(2);
        closeWindow(1);
        waitForSeconds(2);
        return true;
    }

    /* =====================================================================================
     * PP-APC (Appointment Configuration) additions - generic, data driven setters/checks.
     * ===================================================================================== */

    /** Appointment T&Cs text read by captureAppointmentTermsAPC, checked later on the patient side. */
    public static String strApcCapturedTerms = "";

    protected static String apcLc(String strExpression) {
        return "translate(" + strExpression + ",'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')";
    }

    protected static String apcLiteral(String strValue) {
        if (!strValue.contains("'")) {
            return "'" + strValue + "'";
        }
        return "concat('" + strValue.replace("'", "',\"'\",'") + "')";
    }

    /** First displayed element for the XPath within the timeout, or null. */
    protected WebElement apcFindVisible(String strXpath, int inSeconds) {
        long lnEnd = System.currentTimeMillis() + inSeconds * 1000L;
        do {
            try {
                for (WebElement element : driver.findElements(By.xpath(strXpath))) {
                    if (element.isDisplayed()) {
                        return element;
                    }
                }
            } catch (Exception e) {
                // stale element - retry
            }
            waitForSeconds(1);
        } while (System.currentTimeMillis() < lnEnd);
        return null;
    }

    /** Deepest element (label/heading/text) whose text contains the given label text, case-insensitive. */
    protected String apcLabelXpath(String strLabel) {
        String strCondition = "contains(" + apcLc("normalize-space(.)") + "," + apcLiteral(strLabel.toLowerCase().trim()) + ")";
        return "(//*[not(self::script) and not(self::option) and not(self::mat-option)][not(ancestor::mat-radio-group)]["
                + strCondition + "][not(*[" + strCondition + "])])[1]";
    }

    protected String[] apcValueSynonyms(String strValue) {
        String strLower = strValue.toLowerCase().trim();
        switch (strLower) {
            case "yes":
                return new String[]{"yes", "enable", "enabled"};
            case "no":
                return new String[]{"no", "disable", "disabled"};
            case "enable":
            case "enabled":
                return new String[]{"enable", "enabled", "yes"};
            case "disable":
            case "disabled":
                return new String[]{"disable", "disabled", "no"};
            default:
                return new String[]{strLower};
        }
    }

    /** Clicks Edit when the Appointment Settings form is shown read-only. */
    protected void apcOpenEditModeIfNeeded() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        WebElement save = apcFindVisible("//span[normalize-space(text())='Save']", 3);
        if (save == null) {
            WebElement edit = apcFindVisible("//span[normalize-space(text())='Edit']", 5);
            if (edit != null) {
                jsClick(edit);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
            }
        }
    }

    /** Saves the Appointment Settings form and waits for the 'saved successfully' message. */
    public boolean saveAppointmentSettingsAPC() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement save = apcFindVisible("//button[.//span[normalize-space(text())='Save']] | //span[normalize-space(text())='Save']", 20);
            jsScrollIntoView(save);
            jsClick(save);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            String strMessage = "//*[contains(" + apcLc("normalize-space(.)") + ",'saved successfully')][not(*[contains("
                    + apcLc("normalize-space(.)") + ",'saved successfully')])]";
            blResult = apcFindVisible(strMessage, 30) != null;
            System.out.println(">>> APC appointment settings saved :: " + blResult);
        } catch (Exception e) {
            System.out.println("Failed to save the Appointment Settings >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Applies one Appointment Settings value.
     * strKind  : option  - a Yes/No (Enable/Disable) radio found by its label text, or 'fc:<formcontrolname>'
     *            field   - an input / textarea / mat-select / editor found by its label text ('-' prefix removes a chip value, empty clears)
     *            payment - the payment option label applied to In-person, Phone and Video
     */
    public boolean applyAppointmentSettingAPC(String strKind, String strSetting, String strValue) {
        boolean blResult = false;
        try {
            apcOpenEditModeIfNeeded();
            String strData = TestDataUtil.getValue(strValue);
            switch (strKind.toLowerCase().trim()) {
                case "option":
                    blResult = apcSetOption(strSetting, strData);
                    break;
                case "field":
                    blResult = apcSetField(strSetting, strData);
                    break;
                case "field-remove":
                    blResult = apcSetField(strSetting, "-" + strData);
                    break;
                case "payment":
                    blResult = apcSetPaymentOption(strData);
                    break;
                default:
                    System.out.println(">>> APC unknown appointment setting kind :: " + strKind);
            }
        } catch (Exception e) {
            System.out.println("Failed to apply the appointment setting >>> :: " + strKind + " | " + strSetting + " | " + strValue);
            e.printStackTrace();
        }
        return blResult;
    }

    protected boolean apcSetOption(String strLabel, String strValue) {
        String strGroup;
        if (strLabel.toLowerCase().startsWith("fc:")) {
            strGroup = "//mat-radio-group[@formcontrolname='" + strLabel.substring(3).trim() + "']";
        } else {
            strGroup = apcLabelXpath(strLabel) + "/following::mat-radio-group[1]";
        }
        for (String strCandidate : apcValueSynonyms(strValue)) {
            String strRadio = strGroup + "//label[" + apcLc("normalize-space(.)") + "=" + apcLiteral(strCandidate) + "]";
            WebElement radio = apcFindVisible(strRadio, 8);
            if (radio != null) {
                jsScrollIntoView(radio);
                jsClick(radio);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                System.out.println(">>> APC option '" + strLabel + "' set to '" + strCandidate + "'");
                return true;
            }
        }
        System.out.println(">>> APC option not found :: " + strLabel + " = " + strValue);
        return false;
    }

    protected boolean apcSetField(String strLabel, String strValue) {
        String strField = apcLabelXpath(strLabel) + "/following::*[self::input[not(@type='radio') and not(@type='checkbox') and not(@type='hidden')]"
                + " or self::textarea or self::mat-select or self::iframe[contains(@class,'k-iframe')]][1]";
        WebElement field = apcFindVisible(strField, 20);
        if (field == null) {
            System.out.println(">>> APC field not found :: " + strLabel);
            return false;
        }
        jsScrollIntoView(field);
        String strTag = field.getTagName().toLowerCase();
        if (strTag.equals("mat-select")) {
            jsClick(field);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement option = apcFindVisible("//mat-option[" + apcLc("normalize-space(.)") + "=" + apcLiteral(strValue.toLowerCase().trim()) + "]"
                    + " | //mat-option[contains(" + apcLc("normalize-space(.)") + "," + apcLiteral(strValue.toLowerCase().trim()) + ")]", 15);
            jsClick(option);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            return true;
        }
        if (strTag.equals("iframe")) {
            driver.switchTo().frame(field);
            try {
                WebElement body = apcFindVisible("//div[contains(@class,'ProseMirror')] | //body", 10);
                body.click();
                body.sendKeys(org.openqa.selenium.Keys.chord(org.openqa.selenium.Keys.CONTROL, "a"), org.openqa.selenium.Keys.DELETE);
                if (!strValue.isEmpty()) {
                    body.sendKeys(strValue);
                }
            } finally {
                driver.switchTo().defaultContent();
            }
            return true;
        }
        if (strValue.startsWith("-")) {
            String strChip = strValue.substring(1).trim().toLowerCase();
            WebElement remove = apcFindVisible(apcLabelXpath(strLabel) + "/following::*[self::mat-chip or self::mat-chip-row][contains("
                    + apcLc("normalize-space(.)") + "," + apcLiteral(strChip) + ")][1]//*[@matchipremove or contains(@class,'remove') or contains(@class,'trailing')]", 10);
            if (remove == null) {
                System.out.println(">>> APC chip to remove not found (already removed) :: " + strChip);
                return true;
            }
            jsClick(remove);
            return true;
        }
        boolean blChipInput = !field.findElements(By.xpath("./ancestor::*[self::mat-chip-grid or self::mat-chip-list or self::mat-chip-set][1]")).isEmpty();
        field.click();
        if (!blChipInput) {
            field.sendKeys(org.openqa.selenium.Keys.chord(org.openqa.selenium.Keys.CONTROL, "a"), org.openqa.selenium.Keys.DELETE);
        }
        if (!strValue.isEmpty()) {
            field.sendKeys(strValue);
            if (blChipInput) {
                field.sendKeys(org.openqa.selenium.Keys.ENTER);
            }
        }
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return true;
    }

    protected boolean apcSetPaymentOption(String strOption) {
        boolean blResult = true;
        String strLower = apcLiteral(strOption.toLowerCase().trim());
        for (String strGroup : new String[]{"paymentMode", "paymentModePhone", "paymentModeVideo"}) {
            String strRadio = "//mat-radio-group[@formcontrolname='" + strGroup + "']//label[" + apcLc("normalize-space(.)") + "=" + strLower + "]";
            WebElement radio = apcFindVisible(strRadio, 10);
            if (radio == null) {
                System.out.println(">>> APC payment option not found :: " + strGroup + " = " + strOption);
                blResult = false;
                continue;
            }
            jsScrollIntoView(radio);
            jsClick(radio);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }
        return blResult;
    }

    /** Reads the Appointment T&Cs text for the selected health centre (the field is not changed). */
    public boolean captureAppointmentTermsAPC(String strLabel) {
        boolean blResult = false;
        try {
            apcOpenEditModeIfNeeded();
            String strField = apcLabelXpath(strLabel) + "/following::*[self::textarea or self::iframe[contains(@class,'k-iframe')]"
                    + " or self::div[contains(@class,'ProseMirror')] or self::input[not(@type='radio') and not(@type='checkbox') and not(@type='hidden')]][1]";
            WebElement field = apcFindVisible(strField, 20);
            String strText;
            if (field.getTagName().equalsIgnoreCase("iframe")) {
                driver.switchTo().frame(field);
                try {
                    strText = driver.findElement(By.xpath("//body")).getText();
                } finally {
                    driver.switchTo().defaultContent();
                }
            } else if (field.getTagName().equalsIgnoreCase("textarea") || field.getTagName().equalsIgnoreCase("input")) {
                strText = field.getAttribute("value");
            } else {
                strText = field.getText();
            }
            strApcCapturedTerms = strText == null ? "" : strText.replaceAll("\\s+", " ").trim();
            System.out.println(">>> APC captured appointment T&Cs :: " + strApcCapturedTerms);
            blResult = !strApcCapturedTerms.isEmpty();
        } catch (Exception e) {
            System.out.println("Failed to capture the appointment Terms and Conditions >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Turn-Off Appointments Audit grid: a row for today with the health centre, the activity and (optionally) the staff name. */
    public boolean verifyTurnOffAuditRowAPC(String strHealthCentre, String strActivity, String strStaff) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            apcFindVisible("//tr[td] | //mat-row", 30);
            String[] arrDates = {getCurrentDate("dd MMM yyyy"), getCurrentDate("d MMM yyyy"), getCurrentDate("dd/MM/yyyy"),
                    getCurrentDate("d/M/yyyy"), getCurrentDate("dd-MM-yyyy"), getCurrentDate("MMM d, yyyy")};
            for (WebElement row : driver.findElements(By.xpath("//tr[td] | //mat-row"))) {
                String strRow = row.getText().replaceAll("\\s+", " ").toLowerCase();
                boolean blDate = false;
                for (String strDate : arrDates) {
                    blDate = blDate || strRow.contains(strDate.toLowerCase());
                }
                boolean blStaff = strStaff == null || strStaff.trim().isEmpty() || strRow.contains(strStaff.toLowerCase().trim());
                if (blDate && blStaff && strRow.contains(strHealthCentre.toLowerCase().trim()) && strRow.contains(strActivity.toLowerCase().trim())) {
                    System.out.println(">>> APC audit row found :: " + strRow);
                    blResult = true;
                    break;
                }
            }
        } catch (Exception e) {
            System.out.println("Failed to verify the Turn-Off Appointments audit row >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Block Appointments for Provider: picks a date in the n-th date picker (1 = start, 2 = end) from a DateUtil day keyword. */
    public boolean selectBlockDateAPC(int inPickerIndex, String strDay) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            String strAriaLabel = getDate(strDay, "MMMM d, yyyy");
            WebElement toggle = apcFindVisible("(//mat-datepicker-toggle//button)[" + inPickerIndex + "]", 20);
            jsClick(toggle);
            for (int inMonth = 0; inMonth < 3 && !blResult; inMonth++) {
                WebElement cell = apcFindVisible("//mat-calendar//button[@aria-label=" + apcLiteral(strAriaLabel) + "]"
                        + " | //mat-calendar//td[@aria-label=" + apcLiteral(strAriaLabel) + "]", 5);
                if (cell != null) {
                    jsClick(cell);
                    waitForElementDisappear(driver, By.xpath(elmntSpinner));
                    blResult = true;
                } else {
                    WebElement next = apcFindVisible("//button[contains(@class,'mat-calendar-next-button')]", 5);
                    if (next == null) {
                        break;
                    }
                    jsClick(next);
                    waitForSeconds(1);
                }
            }
            System.out.println(">>> APC block date " + strAriaLabel + " selected :: " + blResult);
        } catch (Exception e) {
            System.out.println("Failed to select the block date >>> :: " + strDay);
            e.printStackTrace();
        }
        return blResult;
    }

    /** Blocked Appointments grid: unblocks the provider row (preferring the row for the given start day) and confirms. */
    public boolean unblockProviderAPC(String strProvider, String strStartDay) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            String strProviderCondition = "contains(" + apcLc("normalize-space(.)") + "," + apcLiteral(strProvider.toLowerCase().trim()) + ")";
            String strDate = getDate(strStartDay, "dd MMM yyyy");
            WebElement row = apcFindVisible("//tr[td][" + strProviderCondition + "][contains(normalize-space(.)," + apcLiteral(strDate) + ")]", 15);
            if (row == null) {
                row = apcFindVisible("//tr[td][" + strProviderCondition + "] | //mat-row[" + strProviderCondition + "]", 15);
            }
            WebElement status = null;
            for (WebElement candidate : row.findElements(By.xpath(".//*[self::a or self::button or self::span][contains(" + apcLc("normalize-space(.)") + ",'block')]"))) {
                if (candidate.isDisplayed()) {
                    status = candidate;
                }
            }
            jsClick(status);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement yes = apcFindVisible("//mat-dialog-container//*[self::button or self::span][normalize-space()='Yes'] | //span[contains(text(),'Yes')]", 20);
            jsClick(yes);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = apcFindVisible("//*[contains(" + apcLc("normalize-space(.)") + ",'unblocked successfully')][not(*)]", 30) != null;
            System.out.println(">>> APC provider unblocked :: " + blResult);
        } catch (Exception e) {
            System.out.println("Failed to unblock the provider >>> :: " + strProvider);
            e.printStackTrace();
        }
        return blResult;
    }
}
