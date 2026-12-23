package Happy_Path_Patient_Web.pages;

import cap.common.BasePage;
import cap.helpers.Constants;
import cap.utilities.DateUtil;
import cap.utilities.TestDataUtil;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import java.io.File;
import java.util.List;

import static cap.utilities.DateUtil.getCurrentDate;
import static cap.utilities.SharedDriver.strExecutionID;

public class MyHealthRecordsPage extends BasePage {
    public MyHealthRecordsPage(WebDriver driver) {
        super(driver);
    }


    public static String strVisitedName = "";
    public static String PrescriptionsMedicationName = "";

    static Process pb = null;


    // Side menu redesign (Dec 2026): the <a class='menu-header ng-star-inserted'> wrapper no longer exists
    @FindBy(how = How.XPATH, using = "(//span[normalize-space(text())='My Health Records'])[1]")
    protected WebElement btnMyHealthRecordsExpand;

    @FindBy(how = How.XPATH, using = "(//span[normalize-space(text())='Health Records'])[1]")
    protected WebElement btnUATMyHealthRecordsExpand;

    @FindBy(how = How.XPATH, using = "//mat-icon[text()='menu']")
    protected WebElement btnMobileMenu;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Clinician Notes')]")
    protected WebElement elmntClinicianNotes;
    @FindBy(how = How.XPATH, using = "//i[@class='icon-cent-prescription-extra-medicine']//following::span[1]")
    protected WebElement elmntPrescriptions;

    @FindBy(how = How.XPATH, using = "//label[contains(text(),'Entries From Health Centre(s)')]")
    protected WebElement elmntEntriesfromhealthcentreRadioButton;
    @FindBy(how = How.XPATH, using = "//mat-progress-spinner[@mode='indeterminate']")
    protected WebElement elmntLoadingSpinner;

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";
    @FindBy(how = How.XPATH, using = "//*[contains(text(),'All Sources')]/ancestor::mat-form-field//span[text()]")
    protected WebElement elmntFilterdropPrescriptions;

    @FindBy(how = How.XPATH, using = "//mat-option//child::span[normalize-space(text())='My Entries']")
    protected WebElement elmntFilterdropMyEntries;

    @FindBy(how = How.XPATH, using = "(//h3[text()='Prescriptions'])[1]")
    protected WebElement headerPrescriptions;

    @FindBy(how = How.XPATH, using = "(//h3[text()='Conditions'])[1]")
    protected WebElement headerConditions;

    @FindBy(how = How.XPATH, using = "(//h3[text()='Allergies'])[1]")
    protected WebElement headerAllergies;

    @FindBy(how = How.XPATH, using = "(//h3[text()='Clinician Notes'])[1]")
    protected WebElement headerClinicanNotes;

    @FindBy(how = How.XPATH, using = "(//h3[text()='Immunisations'])[1]")
    protected WebElement headerImmunisatoin;

    @FindBy(how = How.XPATH, using = "(//h3[text()='Lab Results '])[1]")
    protected WebElement headerLabResults;

    @FindBy(how = How.XPATH, using = "(//h3[text()='Recalls'])[1]")
    protected WebElement headerRecalls;
    protected String elmntFilterbyDrop = new StringBuilder().append("(//span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')])[2]").toString();

    protected String elmntFilterAllergiesDrop = new StringBuilder().append("//span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();
    @FindBy(how = How.XPATH, using = "//span[text()='Conditions']")
    protected WebElement elmntConditions;


    protected String strPrescriptionsIconContentLocator = new StringBuilder()
            .append("(//td[text()='")
            .append("<<REPLACEMENT1>>").append("']/following-sibling::td[text()='")
            .append("<<REPLACEMENT2>>").append("']//following-sibling::td/div[contains(text(),'")
            .append("<<REPLACEMENT3>>").append("')]//following::td[text()='")
            .append("<<REPLACEMENT4>>").append("']/following-sibling::td[text()='")
            .append("<<REPLACEMENT5>>").append("']/following-sibling::td//following-sibling::span[@class=\"mat-focus-indicator\"])[1]").toString();
    protected String strMobilePrescriptionsIconContentLocator = new StringBuilder()
            .append("(//h2[text()='")
            .append("<<REPLACEMENT1>>").append("']//following::p[text()='")
            .append("<<REPLACEMENT2>>").append("'])[1]").toString();
    protected String strMobilePrescriptionsDetails = new StringBuilder()
            .append("//mat-expansion-panel-header[@aria-expanded='true']//following::div[contains(@style,'visibility: visible')]//p[normalize-space(text())='")
            .append("<<REPLACEMENT>>").append("']").toString();
    protected String strMobileRecallsIconContentLocator = new StringBuilder()
            .append("(//h2[text()='")
            .append("<<REPLACEMENT1>>").append("']//following::p[contains(text(),'")
            .append("<<REPLACEMENT2>>").append("')])[2]").toString();

    @FindBy(how = How.XPATH, using = "//mat-expansion-panel-header[@aria-expanded='true']")
    protected WebElement elmntMobileIcon;
    @FindBy(how = How.XPATH, using = "//span[text()='Close']")
    protected WebElement elmntIcon;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Dashboard')]")
    protected WebElement elmntdashboard;

    @FindBy(how = How.XPATH, using = "//span[text()=' Edit Profile ']")
    protected WebElement elmntEditProfile;

    @FindBy(how = How.XPATH, using = "//h1[text()='View Profile']")
    protected WebElement elmntviewProfile;

    @FindBy(how = How.XPATH, using = "//span[text()=' Save ']")
    protected WebElement elmntSaveButton;
    protected String strClassificationsIconLocator = new StringBuilder()
            .append("(//td[text()='")
            .append("<<REPLACEMENT1>>").append("']//following::td[contains(text(),'")
            .append("<<REPLACEMENT2>>").append("')]//following-sibling::td/div[contains(text(),'")
            .append("<<REPLACEMENT3>>").append("')]//following::td[text()='")
            .append("<<REPLACEMENT4>>").append("']/following-sibling::td[text()='")
            .append("<<REPLACEMENT5>>").append("']/following-sibling::td//following-sibling::span[@class=\"mat-focus-indicator\"])[1]").toString();

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Clinician Notes')]")
    protected WebElement elmntClinicalNotes;

    @FindBy(how = How.XPATH, using = " //span[text()='Summary']")
    protected WebElement elmntSummary;

    // Summary page redesign (Dec 2026): single "EXPORT TO PDF" button replaces the Export menu
    @FindBy(how = How.XPATH, using = "(//span[contains(translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'EXPORT TO PDF')])[1]")
    protected WebElement elmntExport;

    @FindBy(how = How.XPATH, using = "//img[@class='profile-pic img-fluid']")
    protected WebElement elmntProfile;

    @FindBy(how = How.XPATH, using = "//button[contains(text(),' Sign Out ')]")
    protected WebElement elmntSignout;
    protected String strClinicalNotesIconLocator = new StringBuilder()
            .append("//td[text()='")
            .append("<<REPLACEMENT1>>").append("']/following-sibling::td[text()='")
            .append("<<REPLACEMENT2>>").append("']/following-sibling::td[text()='")
            .append("<<REPLACEMENT3>>").append("']/following-sibling::td[text()='")
            .append("<<REPLACEMENT4>>").append("']/following-sibling::td//following-sibling::span[@class=\"mat-focus-indicator\"]").toString();
    @FindBy(how = How.XPATH, using = "//span[text()='Allergies']")
    protected WebElement elmntAllergies;
    protected String strAllergiesNotesIconLocator = new StringBuilder()
            .append("//td[text()='")
            .append("<<REPLACEMENT1>>").append("']/following-sibling::td[text()='")
            .append("<<REPLACEMENT2>>").append("']/following-sibling::td[text()='")
            .append("<<REPLACEMENT3>>").append("']/following-sibling::td[text()='")
            .append("<<REPLACEMENT4>>").append("']/following-sibling::td//following-sibling::span[@class=\"mat-focus-indicator\"]").toString();
    protected String strMobileAllergiesIconContentLocator = new StringBuilder()
            .append("(//h2[text()='")
            .append("<<REPLACEMENT1>>").append("']//following::p[text()='")
            .append("<<REPLACEMENT2>>").append("'])[1]").toString();
    @FindBy(how = How.XPATH, using = "//span[text()='Immunisations']")
    protected WebElement elmntImmunisations;
    protected String strImmunisationsIconLocator = new StringBuilder()
            .append("//td[text()='")
            .append("<<REPLACEMENT1>>").append("']/following-sibling::td[text()='")
            .append("<<REPLACEMENT2>>").append("']/following-sibling::td[text()='")
            .append("<<REPLACEMENT3>>").append("']/following-sibling::td[text()='")
            .append("<<REPLACEMENT4>>").append("']/following-sibling::td//following-sibling::span[@class=\"mat-focus-indicator\"]").toString();
    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'Lab Results')])[1]")
    protected WebElement elmntLabResults;
    protected String strLabResultsIconLocator = new StringBuilder()
            .append("//td[contains(.,'")
            .append("<<REPLACEMENT1>>").append("')]/following-sibling::td[contains(.,'")
            .append("<<REPLACEMENT2>>").append("')]/following-sibling::td[contains(.,'")
            .append("<<REPLACEMENT3>>").append("')]/following-sibling::td[contains(.,'")
            .append("<<REPLACEMENT4>>").append("')]/following-sibling::td//following-sibling::span[@class=\"mat-focus-indicator\"]").toString();
    protected String strMobileLabResultIconContentLocator = new StringBuilder()
            .append("(//h2[contains(text(),'")
            .append("<<REPLACEMENT1>>").append("')]//following::p[contains(text(),'")
            .append("<<REPLACEMENT2>>").append("')])[1]").toString();
    protected String strMobileLabTestResultDetails = new StringBuilder()
            .append(" //mat-expansion-panel-header[@aria-expanded='true']//following::div[contains(@style,'visibility: visible')]//span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();

    @FindBy(how = How.XPATH, using = "(//span[@role='listbox'])[1]")
    protected WebElement elmntDownArrow;
    @FindBy(how = How.XPATH, using = "(//span[@role='listbox'])[2]")
    protected WebElement elmntDownArrow1;
    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Recalls')]")
    protected WebElement elmntRecalls;
    protected String strRecallsIconLocator = new StringBuilder()
            .append("//td[contains(.,'")
            .append("<<REPLACEMENT1>>").append("')]/following-sibling::td[contains(.,'")
            .append("<<REPLACEMENT2>>").append("')]/following-sibling::td[contains(.,'")
            .append("<<REPLACEMENT3>>").append("')]/following-sibling::td[contains(.,'")
            .append("<<REPLACEMENT4>>").append("')]/following-sibling::td//following-sibling::span[@class=\"mat-focus-indicator\"]").toString();
    protected String strClinicalNotesDetails = new StringBuilder()
            .append("(//*[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')])[last()]").toString();

    protected String strPrescriptionsDetails = new StringBuilder()
            .append("//div[text()='")
            .append("<<REPLACEMENT>>").append("']").toString();

    protected String strClassificationsDetails = new StringBuilder()
            .append("//div[contains(@class,'tbl-td')][contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();
    protected String strAllergiesNotesDetails = new StringBuilder()
            .append("//div[contains(@class,'tbl-td')][contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();
    protected String strImmunisationsDetails = new StringBuilder()
            .append("//div[contains(@class,'tbl-td')][contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();
    protected String strLabResultsDetails = new StringBuilder()
            .append("//div[contains(@class,'tbl-td')][contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();
    protected String strTestResultsDetails = new StringBuilder()
            .append("//div[contains(@class,'k-window-content k-dialog-content ng-tns')]//following::span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();
    @FindBy(how = How.XPATH, using = "//span[text()='Close']")
    protected WebElement elmntlabIcon;
    protected String strRecallsDetails = new StringBuilder()
            .append("//div[contains(@class,'tbl-td')][contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();
    protected String strRecallsRemainderDetails = new StringBuilder()
            .append("//div[contains(@class,'k-window-content k-dialog-content ng-tns')]//following::span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();
    protected String strClinicalNotesMyEntitesIconLocator = new StringBuilder()
            .append("//td[contains(text(),'")
            .append("<<REPLACEMENT1>>").append("')]/following-sibling::td[contains(text(),'")
            .append("<<REPLACEMENT2>>").append("')]/following-sibling::td[contains(text(),'")
            .append("<<REPLACEMENT3>>").append("')]/following-sibling::td/button[contains(@class,'moreinfo')]").toString();
    protected String getStrImmunisationsMyEntitesIconLocatorInfo = new StringBuilder()
            .append("//td[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();
    protected String getStrMobileImmunisationsMyEntitesIconLocatorInfo = new StringBuilder()
            .append("//h2[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();
    protected String getStrClassificationsMyEntitesIconLocatorInfo = new StringBuilder()
            .append("//td[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();
    protected String getStrMobileClassificationsMyEntitesIconLocatorInfo = new StringBuilder()
            .append("//h2[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();
    protected String getStrAllergiesMyEntitesIconLocatorInfo = new StringBuilder()
            .append("//td[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();
    protected String getStrMobileAllergiesMyEntitesIconLocatorInfo = new StringBuilder()
            .append("//h2[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();
    protected String strMyEntriesInfoDetails = new StringBuilder()
            .append("//div[@class='tbl-row']//div[contains(@class,'tbl-td')][contains(text(),'")
            .append("<<DATA>>").append("')]").toString();
    protected String strPrescriptionsMyEntitesIconLocator = new StringBuilder()
            .append("//td[contains(text(),'")
            .append("<<REPLACEMENT1>>").append("')]/following-sibling::td[contains(text(),'")
            .append("<<REPLACEMENT2>>").append("')]/following-sibling::td[contains(text(),'")
            .append("<<REPLACEMENT3>>").append("')]/following-sibling::td/button[contains(@class,'moreinfo')]").toString();
    protected String strTestingPrescriptionsMyEntitesIconLocator = new StringBuilder()
            .append("//td[contains(text(),'")
            .append("<<REPLACEMENT1>>").append("')]/following-sibling::td[contains(text(),'")
            .append("<<REPLACEMENT2>>").append("')]/following-sibling::td/button[contains(@class,'moreinfo')]").toString();
    protected String StrShareDoctorImmunisationsIconLocator = new StringBuilder()
            .append("//td[contains(text(),'")
            .append("<<REPLACEMENT1>>").append("')]/following-sibling::td/button[contains(@class,'moreinfo')]").toString();
    protected String StrShareDoctorCOVIDImmunisationsIconLocator = new StringBuilder()
            .append("(//td[contains(text(),'")
            .append("<<REPLACEMENT1>>").append("')]/following-sibling::td/button[contains(@class,'mat-button')])[1]").toString();
    protected String strMobilePrescriptionsMyEntitesIconLocator = new StringBuilder()
            .append("(//h2[text()='")
            .append("<<REPLACEMENT1>>").append("']//following::p[contains(text(),'")
            .append("<<REPLACEMENT2>>").append("')])[1]").toString();
    protected String strMobileAllergiesMyEntriesInfoDetails = new StringBuilder()
            .append("//mat-expansion-panel-header[@aria-expanded='true']//following::div[contains(@style,'visibility: visible')]//p[normalize-space(text())='")
            .append("<<REPLACEMENT>>").append("']").toString();
    protected String strMobilePrescriptionsMyEntriesInfoDetails = new StringBuilder()
            .append("//mat-expansion-panel-header[@aria-expanded='true']//following::div[contains(@style,'visibility: visible')]//p[normalize-space(text())='")
            .append("<<REPLACEMENT>>").append("']").toString();
    protected String strPrescriptionsMyEntriesInfoDetails = new StringBuilder()
            .append("//div[contains(@class,'tbl-td')][contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();


    protected String StrDoctorImmunisationsIconLocator = new StringBuilder()
            .append("//td[contains(text(),'")
            .append("<<REPLACEMENT1>>").append("')]/following-sibling::td[text()='")
            .append("<<REPLACEMENT2>>").append("']/following-sibling::td/button[contains(@class,'moreinfo')]").toString();
    protected String strAllergiesMyEntitesIconLocator = new StringBuilder()
            .append("//td[contains(text(),'")
            .append("<<REPLACEMENT1>>").append("')]/following-sibling::td[contains(text(),'")
            .append("<<REPLACEMENT2>>").append("')]/following-sibling::td[contains(text(),'")
            .append("<<REPLACEMENT3>>").append("')]/following-sibling::td/button[contains(@class,'moreinfo')]").toString();
    protected String strAllergiesMyEntriesInfoDetails = new StringBuilder()
            .append("//div[@class='tbl-row']//div[contains(@class,'tbl-td')][contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();
    protected String strImmunisationsMyEntitesIconLocator = new StringBuilder()
            .append("//td[contains(text(),'")
            .append("<<REPLACEMENT1>>").append("')]/following-sibling::td[contains(text(),'")
            .append("<<REPLACEMENT2>>").append("')]/following-sibling::td/button[contains(@class,'moreinfo')]").toString();
    protected String strCOVIDImmunisationsMyEntitesIconLocator = new StringBuilder()
            .append("//td[contains(text(),'")
            .append("<<REPLACEMENT1>>").append("')]/following-sibling::td[text()='")
            .append("<<REPLACEMENT2>>").append("']/following-sibling::td/button//mat-icon[text()=' info_outline']").toString();
    protected String strImmunisationsMyEntriesInfoDetails = new StringBuilder()
            .append("//div[@class='tbl-row']//div[contains(@class,'tbl-td')][contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();
    protected String strCOVIDImmunisationsMyEntriesInfoDetails = new StringBuilder()
            .append("//div[@class='tbl-row']//div[contains(@class,'tbl-td')][contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();
    protected String strClassificationsMyEntitesIconLocator = new StringBuilder()
            .append("//td[contains(text(),'")
            .append("<<REPLACEMENT1>>").append("')]/following-sibling::td[contains(text(),'")
            .append("<<REPLACEMENT2>>").append("')]/following-sibling::td/button[contains(@class,'moreinfo')]").toString();
    protected String strClassificationsMyEntriesInfoDetails = new StringBuilder()
            .append("//div[@class='tbl-row']//div[contains(@class,'tbl-td')][contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();
    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='whoIVisited'])[1]")
    protected WebElement elmntVisitedName;
    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='whoIVisited'])[2]")
    protected WebElement elmntMobileVisitedName;
    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='vaccineName'])[1]")
    protected WebElement elmntImmunisationVaccineName;

    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='vaccineName'])[2]")
    protected WebElement elmntMobileImmunisationVaccineName;
    @FindBy(how = How.XPATH, using = "//input[@placeholder='Batch Number']")
    protected WebElement elmntCovidImmunisationBatchNo;
    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='conditionName'])[1]")
    protected WebElement elmntConditionName;
    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='conditionName'])[2]")
    protected WebElement elmntMobileConditionName;
    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='allergicName'])[1]")
    protected WebElement elmntAllergicName;
    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='allergicName'])[2]")
    protected WebElement elmntMobileAllergicName;
    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='medicationName'])[1]")
    protected WebElement elmntPrescriptionsMedicationName;
    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='medicationName'])[2]")
    protected WebElement elmntMobilePrescriptionsMedicationName;
    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='dosage'])[1]")
    protected WebElement elmntPrescriptionsDose;
    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='dosage'])[2]")
    protected WebElement elmntMobilePrescriptionsDose;
    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='visitedLocation'])[1]")
    protected WebElement elmntVisitedLocation;
    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='visitedLocation'])[2]")
    protected WebElement elmntMobileVisitedLocation;
    @FindBy(how = How.XPATH, using = "(//textarea[@formcontrolname='classificationAdditionalInformation'])[1]")
    protected WebElement elmntClassiAdditionalInformation;
    @FindBy(how = How.XPATH, using = "(//textarea[@formcontrolname='classificationAdditionalInformation'])[2]")
    protected WebElement elmntMobileClassiAdditionalInformation;
    @FindBy(how = How.XPATH, using = "(//p[text()='Additional Information']//following::textarea[@formcontrolname='additionalInformation'])[2]")
    protected WebElement elmntAllergiesAdditionalInformation;

    @FindBy(how = How.XPATH, using = "(//p[text()='Additional Information']//following::textarea[@formcontrolname='additionalInformation'])[4]")
    protected WebElement elmntMobileAllergiesAdditionalInformation;

    @FindBy(how = How.XPATH, using = "(//textarea[@formcontrolname='additionalInformation'])[1]")
    protected WebElement elmntPrescriptionAdditionalInformation;

    @FindBy(how = How.XPATH, using = "(//textarea[@formcontrolname='additionalInformation'])[3]")
    protected WebElement elmntMobilePrescriptionAdditionalInformation;
    @FindBy(how = How.XPATH, using = "(//textarea[@formcontrolname='immunisationAdditionalInformation'])[1]")
    protected WebElement elmntImmuAdditionalInformation;

    @FindBy(how = How.XPATH, using = "(//textarea[@formcontrolname='immunisationAdditionalInformation'])[2]")
    protected WebElement elmntMobileImmuAdditionalInformation;

    @FindBy(how = How.XPATH, using = "//textarea[@formcontrolname='Site']")
    protected WebElement elmntCovidClinicalSite;

    @FindBy(how = How.XPATH, using = "(//textarea[@formcontrolname='clinicalNotesInformation'])[1]")
    protected WebElement elmntClinicianNotesAdditionalInformation;

    @FindBy(how = How.XPATH, using = "(//textarea[@formcontrolname='clinicalNotesInformation'])[2]")
    protected WebElement elmntMobileClinicianNotesAdditionalInformation;


    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='visitedDate'])[1]")
    protected WebElement elmntVisitedDate;

    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='visitedDate'])[2]")
    protected WebElement elmntMobileVisitedDate;
    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='immunisationDateGiven']")
    protected WebElement elmntImmunisationDate;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='DateGiven']")
    protected WebElement elmntCovidImmunisationDate;

    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='startDate'])[3]")
    protected WebElement elmntStartDate;
    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='startDate'])[6]")
    protected WebElement elmntMobileStartDate;


    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='startDate'])[2]")
    protected WebElement elmntAllergiesStartDate;

    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='dateTaken'])[1]")
    protected WebElement elmntPrescriptionDateToken;

    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='dateTaken'])[2]")
    protected WebElement elmntMobilePrescriptionDateToken;

    @FindBy(how = How.XPATH, using = "//mat-select[@name='counterMobile']")
    protected WebElement elmntMobileHowmanydrop;

    protected String elmntMobilePrescriptionHowmanyDrop = new StringBuilder().append("//span[@class='mat-option-text'][contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();

    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='endDate'])[3]")
    protected WebElement elmntEndDate;

    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='endDate'])[6]")
    protected WebElement elmntMobileEndDate;


    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='endDate'])[2]")
    protected WebElement elmntAllergiesEndDate;

    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='endDate'])[1]")
    protected WebElement elmntPrescriptionEndDate;

    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='endDate'])[4]")
    protected WebElement elmntMobilePrescriptionEndDate;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Add Record')]//parent::button")
    protected WebElement btnAddRecord;

    @FindBy(how = How.XPATH, using = "//div[@class='mobile-view']//img")
    protected WebElement btnMobileAddRecord;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),' Add COVID Immunisation ')]//parent::button")
    protected WebElement btnCovidAddRecord;

    @FindBy(how = How.XPATH, using = "(//div[@class='mobile-view']//img)[2]")
    protected WebElement btnMobileCovidAddRecord;

    @FindBy(how = How.XPATH, using = "//mat-dialog-actions//span[text()='Save']")
    protected WebElement btnCovidSave;

    @FindBy(how = How.XPATH, using = "//div[text()='COVID19 Comirnaty - 2']")
    protected WebElement btnCovidDose;

    @FindBy(how = How.XPATH, using = "(//p[contains(text(),'How many?')]//following::input[@name='counter']//following::button)[1]")
    protected WebElement btnDose;

    @FindBy(how = How.XPATH, using = "(//mat-checkbox[@formcontrolname='clinicianCheckbox']//input)[1]")
    protected WebElement elmntCheckBox;

    @FindBy(how = How.XPATH, using = "(//mat-checkbox[@formcontrolname='privacyCheckBox']//input)[1]")
    protected WebElement elmntClassiCheckBox;

    @FindBy(how = How.XPATH, using = "(//mat-checkbox[@formcontrolname='shareWithDoctors'])[1]//input")
    protected WebElement elmntAllergiesCheckBox;



    @FindBy(how = How.XPATH, using = "(//mat-checkbox[@formcontrolname='privacyCheckbox'])[1]")
    protected WebElement elmntPrescriptionCheckBox;

    @FindBy(how = How.XPATH, using = "(//label[contains(text(),'Share with doctors')])[1]")
    protected WebElement elmntPrescriptionUnCheckBox;

    @FindBy(how = How.XPATH, using = "(//label[contains(text(),'Share with doctors')])[4]")
    protected WebElement elmntClassiUnCheckBox;


    @FindBy(how = How.XPATH, using = "(//label[contains(text(),'Share with doctors')])[2]")
    protected WebElement elmntAllergiesUnCheckBox;

    @FindBy(how = How.XPATH, using = "(//mat-checkbox[@formcontrolname='privacyCheckbox'])[2]//input")
    protected WebElement elmtImmunisationsiCheckBox;


    @FindBy(how = How.XPATH, using = "(//label[contains(text(),'Share with doctors')])[3]")
    protected WebElement elmtImmunisationsiUnCheckBox;

    @FindBy(how = How.XPATH, using = "(//label[contains(text(),'Show this entry to my doctor')])[2]")
    protected WebElement elmtCovidImmunisationsiUnCheckBox;


    @FindBy(how = How.XPATH, using = "//mat-checkbox[@formcontrolname='isconf']//input")
    protected WebElement elmtCovidImmunisationsiCheckBox;


    protected String strFloorplanFilePath = new StringBuilder().append(System.getProperty("user.dir")).append(File.separator).append(Constants.CONFIG_FOLDER).append(File.separator)
            .append(Constants.IMAGES_FOLDER).append(File.separator)
            .append("<<FILENAME>>").toString();

    @FindBy(how = How.XPATH, using = "//input[@type='file']")
    protected WebElement btnFloorplanUpload;

    @FindBy(how = How.XPATH, using = "(//span[normalize-space(text())='Confirm & Save'])[5]")
    protected WebElement elmntSave;

    @FindBy(how = How.XPATH, using = "(//mat-checkbox[@formcontrolname='clinicianCheckbox'])[2]//following::button[1]")
    protected WebElement elmntMobileSave;

    @FindBy(how = How.XPATH, using = "(//span[normalize-space(text())='Confirm & Save']/preceding::button[contains(@type,'submit')])[2]")
    protected WebElement elmntAllergiesSave;

    @FindBy(how = How.XPATH, using = "(//span[normalize-space(text())='Save']/preceding::button[contains(@type,'submit')])[8]")
    protected WebElement elmntMobileAllergiesSave;

    @FindBy(how = How.XPATH, using = "(//span[normalize-space(text())='Confirm & Save']/preceding::button[contains(@type,'submit')])[3]")
    protected WebElement elmntImmuSave;



    @FindBy(how = How.XPATH, using = "(//span[normalize-space(text())='Save']/preceding::button[contains(@type,'submit')])[10]")
    protected WebElement elmntMobileImmunisationSave;

    @FindBy(how = How.XPATH, using = "(//span[normalize-space(text())='Confirm & Save']/preceding::button[contains(@type,'submit')])[1]")
    protected WebElement elmntPrescriptionSave;

    @FindBy(how = How.XPATH, using = "(//span[normalize-space(text())='Save']/preceding::button[contains(@type,'submit')])[6]")
    protected WebElement elmntMobilePrescriptionSave;

    @FindBy(how = How.XPATH, using = "(//span[normalize-space(text())='Confirm & Save']/preceding::button[contains(@type,'submit')])[4]")
    protected WebElement elmntClassificationsSave;
    @FindBy(how = How.XPATH, using = "(//span[normalize-space(text())='Save']/preceding::button[contains(@type,'submit')])[12]")
    protected WebElement elmntMobileClassificationsSave;
    @FindBy(how = How.XPATH, using = "//mat-drawer[contains(@class,'drawer-opened')]//form[not(contains(@class,'invalid'))]//button[@type='submit']")
    protected WebElement btnPrescriptionsSave;

    @FindBy(how = How.XPATH, using = "//mat-drawer[contains(@class,'drawer-opened')]//form[not(contains(@class,'invalid'))]//div[@class='slide-tray-container']//button[@type='submit']//span[text()='Update']")
    protected WebElement btnMobilePrescriptionsSave;

    @FindBy(how = How.XPATH, using = "//mat-drawer[contains(@class,'drawer-opened')]//form[not(contains(@class,'invalid'))]//button[@type='submit']")
    protected WebElement btnAllergiesSave;

    @FindBy(how = How.XPATH, using = "//mat-drawer[contains(@class,'drawer-opened')]//form[not(contains(@class,'invalid'))]//button[@type='submit']")
    protected WebElement btnClassificationsSave;

//    @FindBy(how = How.XPATH, using = "(//h3[text()='Conditions'])[1]")
//    protected WebElement headerConditions;

    @FindBy(how = How.XPATH, using = "//mat-drawer[contains(@class,'drawer-opened')]//form[not(contains(@class,'invalid'))]//div[@class='slide-tray-container']//button[@type='submit']//span[text()='Save']")
    protected WebElement btnMobileClassificationsSave;

    @FindBy(how = How.XPATH, using = "//mat-drawer[contains(@class,'drawer-opened')]//form[not(contains(@class,'invalid'))]//button[@type='submit']")
    protected WebElement btnClinicianNotesSave;

    @FindBy(how = How.XPATH, using = "(//h3[text()='Clinician Notes'])[1]")
    protected WebElement HeaderClinicianNotes;

    @FindBy(how = How.XPATH, using = "(//h3[text()='Immunisations'])[1]")
    protected WebElement HeaderImmunisation;

    @FindBy(how = How.XPATH, using = "//mat-drawer[contains(@class,'drawer-opened')]//form[not(contains(@class,'invalid'))]//button[@type='submit']")
    protected WebElement btnImmunisationsSave;

    @FindBy(how = How.XPATH, using = "//mat-drawer[contains(@class,'drawer-opened')]//form[not(contains(@class,'invalid'))]//div[@class='slide-tray-container']//button[@type='submit']//span[text()='Save']")
    protected WebElement btnMobileImmunisationsSave;

    @FindBy(how = How.XPATH, using = "(//span[text()='Update'])[3]")
    protected WebElement btnCovidImmunisationsUpdate;

    @FindBy(how = How.XPATH, using = "//button[@class='mat-focus-indicator btn-primary-rect mat-button mat-button-base ng-star-inserted']")
    protected WebElement btnMobileCovidImmunisationsUpdate;


    protected String strActiveHeader = new StringBuilder().append("//h3[contains(text(),'").append("<<REPLACEMENT>>").append("')]").toString();

    protected String strMobileActiveHeader = new StringBuilder().append("(//h3[contains(text(),'").append("<<REPLACEMENT>>").append("')])[2]").toString();

    protected String strDayAfterDate = new StringBuilder()
            .append("//button[@class='mat-calendar-body-cell mat-calendar-body-active']//span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();

    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='immunisationDateGiven'])[2]")
    protected WebElement elmntMobileImmunisationDate;

    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='endDate'])[5]")
    protected WebElement elmntMobileAllergiesEndDate;

    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='startDate'])[5]")
    protected WebElement elmntMobileAllergiesStartDate;


    protected String elmntEdit = new StringBuilder().append("(//td[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]//parent::tr//span[@class='k-button-text'])[1]").toString();

    protected String elmntCovidEdit = new StringBuilder().append("(//td[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]//following::td//span[@class='k-button-text'])[1]").toString();

    protected String elmntPrescriptionsEdit = new StringBuilder().append("(//td[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]//parent::tr//span[@class='k-button-text'])[1]").toString();

    protected String elmntMobilePrescriptionsEdit = new StringBuilder().append("//h2[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();

    @FindBy(how = How.XPATH, using = "//mat-expansion-panel-header[@aria-expanded='true']//following::div[contains(@style,'visibility: visible')]//button[@class='btn-mobile-text'][text()='Delete']")
    protected WebElement btnMobilePrescriptionDelete;

    @FindBy(how = How.XPATH, using = "//mat-expansion-panel-header[@aria-expanded='true']//following::div[contains(@style,'visibility: visible')]//button[@class='btn-mobile-text'][text()='edit']")
    protected WebElement btnMobilePrescriptionsEdit;

    protected String elmntEditedLocation = new StringBuilder().append("//td[contains(text(),'")
            .append("<<REPLACEMENT1>>").append("')]/following-sibling::td[contains(text(),'")
            .append("<<REPLACEMENT2>>").append("')]").toString();

    protected String elmntDelete = new StringBuilder().append("//td[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]//following::td//mat-icon[contains(text(),'delete')]").toString();

    protected String elmntCovidDelete = new StringBuilder().append("//td[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]//following::td//following::td//mat-icon[text()='delete']").toString();

    protected String elmntVerifyDelete = new StringBuilder().append("//td[text()='")
            .append("<<REPLACEMENT>>").append("']").toString();

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='status']")
    protected WebElement elmntclassificationdrop;


    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='Vaccine']")
    protected WebElement elmntCovidImmunisationsdrop;
    @FindBy(how = How.XPATH, using = "(//mat-select[@formcontrolname='severityType'])[1]")
    protected WebElement elmntAllergicdrop;

    @FindBy(how = How.XPATH, using = "(//mat-select[@formcontrolname='statusType'])[1]")
    protected WebElement elmntAllergicdrop1;

    @FindBy(how = How.XPATH, using = "(//mat-select[@formcontrolname='howOften'])[1]")
    protected WebElement elmntPrescriptiondrop;
    @FindBy(how = How.XPATH, using = "(//mat-select[@formcontrolname='prescStatusType'])[1]")
    protected WebElement elmntPrescriptiondrop1;

    protected String elmntAddclassiDrop = new StringBuilder().append("//span[@class='mdc-list-item__primary-text'][contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();
    @FindBy(how = How.XPATH, using = "(//mat-select[@formcontrolname='status'])[2]")
    protected WebElement elmntMobileclassificationdrop;


    protected String elmntCovidImmunisationsDrop = new StringBuilder().append("(//span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')])[2]").toString();

//    (//span[text()='Comirnaty, COVID-19 mRNA (Pfizer-BioNTech)'])[1]
//    (//span[contains(text(),'Comirnaty, COVID-19 mRNA (Pfizer-BioNTech)')])[2]

    protected String elmntAddAllergicDrop = new StringBuilder().append("//span[@class='mdc-list-item__primary-text'][contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();
    @FindBy(how = How.XPATH, using = "(//mat-select[@formcontrolname='severityType'])[2]")
    protected WebElement elmntMobileAllergicdrop;

    protected String elmntAllergicDrop1 = new StringBuilder().append("//span[@class='mdc-list-item__primary-text'][contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();

    @FindBy(how = How.XPATH, using = "(//mat-select[@formcontrolname='statusType'])[2]")
    protected WebElement elmntMobileAllergicdrop1;

    protected String elmntAddPrescriptionDrop = new StringBuilder().append("//span[@class='mdc-list-item__primary-text'][contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();
    @FindBy(how = How.XPATH, using = "(//mat-select[@formcontrolname='howOften'])[2]")
    protected WebElement elmntMobilePrescriptiondrop;

    protected String elmntAddPrescriptionDrop1 = new StringBuilder().append("//span[@class='mdc-list-item__primary-text'][contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();

    @FindBy(how = How.XPATH, using = "(//mat-select[@formcontrolname='prescStatusType'])[2]")
    protected WebElement elmntMobilePrescriptiondrop1;

    @FindBy(how = How.XPATH, using = "//button[contains(text(),'Yes')]")
    protected WebElement btnYes;
    protected String strBMI = new StringBuilder()
            .append("//tr//td[contains(text(),'")
            .append("<<REPLACEMENT1>>").append("')]//following-sibling::td[contains(text(),'")
            .append("<<REPLACEMENT2>>").append("')]//following-sibling::td[contains(text(),'")
            .append("<<REPLACEMENT3>>").append("')]//following-sibling::td[contains(text(),'")
            .append("<<REPLACEMENT4>>").append("')]//following-sibling::td[contains(text(),'")
            .append("<<REPLACEMENT5>>").append("')]//following-sibling::td[contains(text(),'")
            .append("<<REPLACEMENT6>>").append("')]//following-sibling::td[contains(text(),'")
            .append("<<REPLACEMENT7>>").append("')]").toString();
    @FindBy(how = How.XPATH, using = "(//*[@fill='#fff'])[2]")
    protected WebElement elmtMouseHowerBloodPressure;

    @FindBy(how = How.XPATH, using = "(//*[@fill='#fff'])[3]")
    protected WebElement elmtSystolicBloodPressure;


    @FindBy(how = How.XPATH, using = "(//*[@fill='#fff'])[7]")
    protected WebElement elmtdiastolicLineChartIcon;

    @FindBy(how = How.XPATH, using = "(//*[@stroke='#cca838'])[1]")
    protected WebElement elmtdiastolicBarChart;

    @FindBy(how = How.XPATH, using = "(//*[@stroke='#cc4f46'])[1]")
    protected WebElement elmtSysstolicBarChart;

    @FindBy(how = How.XPATH, using = "(//div[@class='mat-radio-outer-circle'])[2]")
    protected WebElement btnBarChart;

    @FindBy(how = How.XPATH, using = "(//div[@class='mat-radio-outer-circle'])[1]")
    protected WebElement btnLineChart;
    protected String elmtVerifyBloodPressure = new StringBuilder().append("//div[@class='k-chart-tooltip k-chart-tooltip-inverse ng-star-inserted'][contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();



    @FindBy(how = How.XPATH, using = "//span[contains(text(),'EXPORT TO PDF')]")
    protected WebElement LabResultsExportToPDF;


    @FindBy(how = How.XPATH, using = "//span[text()='Prescriptions']")
    protected WebElement elmntMobilePrescription;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Allergies')]")
    protected WebElement elmntMobileAllergies;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Immunisations')]")
    protected WebElement elmntMobileImmunisation;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Conditions')]")
    protected WebElement elmntMobileCondition;

    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'Lab Results')])[1]")
    protected WebElement elmntMobileLabresults;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Clinician Notes')]")
    protected WebElement elmntMobileClinicianNotes;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Recalls')]")
    protected WebElement elmntMobileRecalls;


    @FindBy(how = How.XPATH, using = "(//div[contains(text(),'Entries From Health Centre(s)')]//preceding::input[@class='mat-radio-input cdk-visually-hidden'])[1]")
    protected WebElement elmntMyEntriesRadioButton;



    protected String elmntFilterbyAllergiesDrop = new StringBuilder().append("//span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();




    @FindBy(how = How.XPATH, using = "//label[contains(text(),'My Entries')]")
    protected WebElement elmntMobileMyEntries;



    @FindBy(how = How.XPATH, using = "//img[@src='/assets/themes/app/MMH-mobile-logo.svg']")
    protected WebElement elmntMobileMMHlogo;


    @FindBy(how = How.XPATH, using = "//p[contains(text(),'File downloaded successfully')]")
    protected WebElement VerifyHealthRecordSummaryPDFDownload;



    @FindBy(how = How.XPATH, using = "(//button[@class='mat-focus-indicator mat-icon-button mat-button-base'])[1]")
    protected WebElement elmntBlockAppointmentsforProviderstartdate;

    @FindBy(how = How.XPATH, using = "(//button[@class='mat-focus-indicator mat-icon-button mat-button-base'])[2]")
    protected WebElement elmntBlockAppointmentsforProviderEnddate;

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='startTime']")
    protected WebElement elmntBlockOnlineAppointmentsStartTime;


    protected String elmntBlockAppointment = new StringBuilder().append(" //span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();







    protected String strLabResultsCheckbox = new StringBuilder()
            .append("(//td[contains(.,'")
            .append("<<REPLACEMENT1>>").append("')]/following-sibling::td[contains(.,'")
            .append("<<REPLACEMENT2>>").append("')]/following-sibling::td[contains(.,'")
            .append("<<REPLACEMENT3>>").append("')]/following-sibling::td[contains(.,'")
            .append("<<REPLACEMENT4>>").append("')]//preceding::div[@class='mdc-checkbox'])[2]").toString();



    protected String getStrMobileRecallsIconContentLocator = new StringBuilder()
            .append("(//h2[contains(text(),'")
            .append("<<REPLACEMENT1>>").append("')]//following::p[contains(text(),'")
            .append("<<REPLACEMENT2>>").append("')])[2]").toString();

    protected String getStrMobileRecallsReminderIconContentLocator = new StringBuilder()
            .append("(//h2[contains(text(),'")
            .append("<<REPLACEMENT1>>").append("')]//following::p[contains(text(),'")
            .append("<<REPLACEMENT2>>").append("')])[2]").toString();



    @FindBy(how = How.XPATH, using = "//p[contains(text(),'added successfully')]")
    protected WebElement elmntAddedSuccessfullyPopup;

    @FindBy(how = How.XPATH, using = "//p[contains(text(),'COVID Immunisation Details Saved Successfully.')]")
    protected WebElement elmntCovidImmunisationSuccessfullyPopup;





    @FindBy(how = How.XPATH, using = "(//div[contains(@class,'mobile-view')]//img)[1]")
    protected WebElement btnMobileImmunisationAddRecord;



    @FindBy(how = How.XPATH, using = "(//mat-checkbox[@formcontrolname='clinicianCheckbox'])[2]")
    protected WebElement elmntMobileCheckBox;

    @FindBy(how = How.XPATH, using = "(//mat-checkbox[@formcontrolname='privacyCheckBox'])[1]")
    protected WebElement elmntConditionCheckBox;

    @FindBy(how = How.XPATH, using = "(//mat-checkbox[@formcontrolname='privacyCheckBox'])[2]")
    protected WebElement elmntMobileConditionCheckBox;



    @FindBy(how = How.XPATH, using = "(//mat-checkbox[@formcontrolname='shareWithDoctors'])[2]")
    protected WebElement elmntMobileAllergiesCheckBox;



    @FindBy(how = How.XPATH, using = "(//mat-checkbox[@formcontrolname='privacyCheckbox'])[3]")
    protected WebElement elmntMobilePrescriptionCheckBox;



    @FindBy(how = How.XPATH, using = "(//mat-checkbox[@formcontrolname='privacyCheckbox'])[4]")
    protected WebElement elmtMobileImmunisationsiCheckBox;




    protected String elmnCovidtDelete = new StringBuilder().append("//td//span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]//following::td//following::span//mat-icon[contains(text(),'delete')]").toString();

    protected String elmntImmunisationDelete = new StringBuilder().append("//td[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]//following::td//mat-icon[text()='delete']").toString();

    //td//span[contains(text(),'Comirnaty, COVID-19 mRNA (Pfizer-BioNTech)')]//following::td//following::td//button[contains(@class,'remove')]



    protected String elmntMobileCovidImmunisationsDrop = new StringBuilder().append("(//span[text()='")
            .append("<<REPLACEMENT>>").append("'])[2]").toString();



    @FindBy(how = How.XPATH, using = "//div[contains(text(),'ADD Files')]")
    protected WebElement btnFloorplanUploadMobile;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='WHILE USING THE APP']")
    protected WebElement WhileUsingTheApp;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Files']")
    protected WebElement FileIcon;

    @AndroidFindBy(xpath = "(//android.widget.ImageView)[5]")
    protected WebElement MediaIcon;

//

    @AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc='Show roots']")
    protected WebElement iconHamburger;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Downloads' and @resource-id='android:id/title']")
    protected WebElement optDownloads;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='While using the app']")
    protected WebElement WhileUsingTheAppForA13;


    String strTextViewLocator = new StringBuilder()
            .append("//android.widget.TextView[@text='")
            .append("<<TEXT>>").append("']").toString();

    protected String strAllergiesCheckBox = new StringBuilder()
            .append("(//td[text()='")
            .append("<<REPLACEMENT1>>").append("']/following-sibling::td[text()='")
            .append("<<REPLACEMENT2>>").append("']/following-sibling::td[text()='")
            .append("<<REPLACEMENT3>>").append("']/following-sibling::td[text()='")
            .append("<<REPLACEMENT4>>").append("']/preceding-sibling::td//mat-checkbox//div)[1]").toString();

    protected String strClinicalNotesCheckBox = new StringBuilder()
            .append("(//td[text()='")
            .append("<<REPLACEMENT1>>").append("']/following-sibling::td[text()='")
            .append("<<REPLACEMENT2>>").append("']/following-sibling::td[text()='")
            .append("<<REPLACEMENT3>>").append("']/following-sibling::td[text()='")
            .append("<<REPLACEMENT4>>").append("']/preceding::div[@class='mdc-checkbox'])[2]").toString();

    protected String strImmunisationsCheckbox = new StringBuilder()
            .append("(//td[text()='")
            .append("<<REPLACEMENT1>>").append("']/following-sibling::td[text()='")
            .append("<<REPLACEMENT2>>").append("']/following-sibling::td[text()='")
            .append("<<REPLACEMENT3>>").append("']/following-sibling::td[text()='")
            .append("<<REPLACEMENT4>>").append("']/preceding-sibling::td//mat-checkbox//div)[1]").toString();

    protected String strClassificationsCheckBox = new StringBuilder()
            .append("(//td[text()='")
            .append("<<REPLACEMENT1>>").append("']//following::td[contains(text(),'")
            .append("<<REPLACEMENT2>>").append("')]//following-sibling::td/div[contains(text(),'")
            .append("<<REPLACEMENT3>>").append("')]//following::td[text()='")
            .append("<<REPLACEMENT4>>").append("']/following-sibling::td[text()='")
            .append("<<REPLACEMENT5>>").append("']/preceding::div[@class='mdc-checkbox'])[2]").toString();


    protected String getStrLabResultsCheckbox = new StringBuilder()
            .append("(//td[contains(.,'")
            .append("<<REPLACEMENT1>>").append("')]/following-sibling::td[contains(.,'")
            .append("<<REPLACEMENT2>>").append("')]/following-sibling::td[contains(.,'")
            .append("<<REPLACEMENT3>>").append("')]/following-sibling::td[contains(.,'")
            .append("<<REPLACEMENT4>>").append("')]/preceding-sibling::td//mat-checkbox//div)[1]").toString();

    protected String strRecallsCheckBox = new StringBuilder()
            .append("(//td[contains(.,'")
            .append("<<REPLACEMENT1>>").append("')]/following-sibling::td[contains(.,'")
            .append("<<REPLACEMENT2>>").append("')]/following-sibling::td[contains(.,'")
            .append("<<REPLACEMENT3>>").append("')]/following-sibling::td[contains(.,'")
            .append("<<REPLACEMENT4>>").append("')]/preceding-sibling::td//mat-checkbox//div)[1]").toString();




    @FindBy(how = How.XPATH, using = "//span[contains(text(),'EXPORT')]/i")
    protected WebElement elmntExportIcon;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Export to PDF')]")
    protected WebElement elmntExportPDFIcon;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Export to Excel')]")
    protected WebElement elmntExportExcelIcon;

    @FindBy(how = How.XPATH, using = "//p[contains(text(),'File downloaded successfully')]")
    protected WebElement verifyFiledowloadSuccessfullyPopup;






    public boolean selectFilter(String strFamilyMember) {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElementClickable(elmntFilterdropPrescriptions);
            waitForSeconds(2);
            jsClick(elmntFilterdropPrescriptions);
            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntFilterbyDrop.replace("<<REPLACEMENT>>", strFamilyMember)));
            jsClick(elmntEntriesFromHealthCentre);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = verifyElement(elmntFilterdropPrescriptions);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }













    public boolean clickEditProfile() {
        waitForSeconds(5);
        waitForElementClickable(elmntEditProfile);
        mouseClick(elmntEditProfile);
        waitForSeconds(3);
        return verifyElement(elmntviewProfile);

    }

    public boolean clickSaveButton() {
        waitForSeconds(5);
        waitForElementClickable(elmntSaveButton);
        click(elmntSaveButton);
        return verifyElement(elmntSaveButton);
    }


























    public boolean ClickRecallsRemainderIconLocator(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            WebElement elmntRecallsRemainderIconData = waitForElement(By.xpath(strRecallsIconLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(lstDetails.get(2)))
                    .replace("<<REPLACEMENT4>>", TestDataUtil.getValue(lstDetails.get(3)))));

            waitForElementClickable(elmntRecallsRemainderIconData);
            jsClick(elmntRecallsRemainderIconData);
            for (String str : lstDetails1) {
                System.out.println("Element is ::>>" + str);
                WebElement elmntPaitientDetails = waitForElement(By.xpath(strRecallsRemainderDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntPaitientDetails);
            }
            waitForElementClickable(elmntIcon);
            jsClick(elmntIcon);
            blResult = verifyElement(headerRecalls);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }



    public boolean ClickRecallsIconLocator(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            WebElement elmntRecallsIconData = waitForElement(By.xpath(strRecallsIconLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(lstDetails.get(2)))
                    .replace("<<REPLACEMENT4>>", TestDataUtil.getValue(lstDetails.get(3)))));
            waitForElementClickable(elmntRecallsIconData);
            jsClick(elmntRecallsIconData);
            for (String str : lstDetails1) {
                WebElement elmntPaitientDetails = waitForElement(By.xpath(strRecallsDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntPaitientDetails);
            }
            waitForElementClickable(elmntIcon);
            jsClick(elmntIcon);
            blResult = verifyElement(headerRecalls);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }


    public boolean VerifyAllergiesShareDoctorData(List<String> lstDetails, List<String> lstDetails1) {

        boolean blResult = false;
        try {

            String currentDate = getCurrentDate("dd MMM yyyy");
            System.out.println(">>>>>>>>>>>>>>>>>>>>>>>" + lstDetails);
            waitForSeconds(5);
            WebElement elmntPrescriptionMyEntiresIconData = waitForElement(By.xpath(strAllergiesMyEntitesIconLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(currentDate))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(0).concat(strExecutionID)))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(lstDetails.get(1)))));
            System.out.println(elmntPrescriptionMyEntiresIconData);
            waitForSeconds(4);
            waitForElement(elmntPrescriptionMyEntiresIconData);
            jsClick(elmntPrescriptionMyEntiresIconData);
            for (String str : lstDetails1) {
                waitForSeconds(3);
                WebElement elmntMyEntries = waitForElement(By.xpath(strPrescriptionsMyEntriesInfoDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntMyEntries);
            }
            waitForElementClickable(elmntIcon);
            jsClick(elmntIcon);
            blResult = verifyElement(headerAllergies);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean VerifyClassificationShareDoctorData(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            String currentDate = getCurrentDate("dd MMM yyyy");
            waitForSeconds(5);
            WebElement elmntPrescriptionMyEntiresIconData = waitForElement(By.xpath(StrDoctorImmunisationsIconLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(currentDate))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(0).concat(strExecutionID)))));
            System.out.println(elmntPrescriptionMyEntiresIconData);
            waitForSeconds(5);
            waitForElementClickable(elmntPrescriptionMyEntiresIconData);
            click(elmntPrescriptionMyEntiresIconData);
            for (String str : lstDetails1) {
                waitForSeconds(3);
                WebElement elmntMyEntries = waitForElement(By.xpath(strPrescriptionsMyEntriesInfoDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntMyEntries);

            }

            waitForElementClickable(elmntIcon);
            jsClick(elmntIcon);
            blResult = verifyElement(headerConditions);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean VerifyClinicanNotesShareDoctorData(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            waitForSeconds(5);
            WebElement elmntPrescriptionMyEntiresIconData = waitForElement(By.xpath(StrShareDoctorImmunisationsIconLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0).concat(strExecutionID)))));
            System.out.println(elmntPrescriptionMyEntiresIconData);
            waitForSeconds(5);
            waitForElementClickable(elmntPrescriptionMyEntiresIconData);
            click(elmntPrescriptionMyEntiresIconData);

            for (String str : lstDetails1) {
                waitForSeconds(3);
                WebElement elmntMyEntries = waitForElement(By.xpath(strPrescriptionsMyEntriesInfoDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntMyEntries);
            }
            waitForElementClickable(elmntIcon);
            jsClick(elmntIcon);
            blResult = verifyElement(headerClinicanNotes);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean VerifyImmunisationShareDoctorData(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            waitForSeconds(5);
            WebElement elmntPrescriptionMyEntiresIconData = waitForElement(By.xpath(StrShareDoctorImmunisationsIconLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0).concat(strExecutionID)))));
            System.out.println(elmntPrescriptionMyEntiresIconData);
            waitForSeconds(5);
            waitForElement(elmntPrescriptionMyEntiresIconData);
            jsClick(elmntPrescriptionMyEntiresIconData);

            for (String str : lstDetails1) {
                waitForSeconds(3);
                WebElement elmntMyEntries = waitForElement(By.xpath(strPrescriptionsMyEntriesInfoDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntMyEntries);
            }
            waitForElementClickable(elmntIcon);
            jsClick(elmntIcon);
            blResult = verifyElement(headerImmunisatoin);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }


























    public boolean clickUnCheckBox() {
        boolean isVerified = false;
        waitForSeconds(3);
        if (verifyElement(elmntCheckBox)) {
            waitForElementClickable(elmntCheckBox);
            mouseClick(elmntCheckBox);
            waitForSeconds(2);
            isVerified = verifyElement(elmntCheckBox);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }
        return isVerified;
    }

    public boolean clickClassiCheckBox() {
        boolean isVerified = false;
        waitForSeconds(3);
        if (verifyElement(elmntClassiCheckBox)) {
            isVerified = true;
        } else {
            System.out.println("CheckBox are checked::>>");
        }
        return isVerified;
    }

    public boolean clickClassiUnCheckBox() {
        boolean isVerified = false;
        waitForSeconds(3);
        if (verifyElement(elmntClassiUnCheckBox)) {
            waitForElementClickable(elmntClassiUnCheckBox);
            jsClick(elmntClassiUnCheckBox);
            isVerified = verifyElement(elmntClassiUnCheckBox);
        } else {
            System.out.println("CheckBox are checked::>>");
        }
        return isVerified;
    }


    public void clickAllergiesUnCheckBox() {

        if (verifyElement(elmntAllergiesUnCheckBox)) {
            waitForElementClickable(elmntAllergiesUnCheckBox);
            jsClick(elmntAllergiesUnCheckBox);
        }

    }



    public void unCheckSharePrescription() {
        if (verifyElement(elmntPrescriptionUnCheckBox)) {
            waitForSeconds(3);
            waitForElementClickable(elmntPrescriptionUnCheckBox);
            jsClick(elmntPrescriptionUnCheckBox);
        }
    }



    public void clickImmuUnCheckBox() {
        waitForSeconds(3);
        if (verifyElement(elmtImmunisationsiUnCheckBox)) {
            waitForSeconds(3);
            waitForElementClickable(elmtImmunisationsiUnCheckBox);
            jsClick(elmtImmunisationsiUnCheckBox);
        }
    }




    public void clickCovidUnCheckBox() {
        waitForSeconds(3);
        if (verifyElement(elmtCovidImmunisationsiUnCheckBox)) {
            jsClick(elmtCovidImmunisationsiUnCheckBox);
        }

    }









    public boolean clickCovidEditButton() {
        boolean isVerified = false;
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(5);
            String currentDate = getCurrentDate("dd MMM yyyy");
            WebElement btnEdit = waitForElement(By.xpath(elmntCovidEdit.replace("<<REPLACEMENT>>", currentDate)));
            System.out.println(">>>>>>>>>>>>>>>>>>>>>>>"+btnEdit);
            jsScrollIntoView(btnEdit);
            waitForSeconds(3);
            waitForElementClickable(btnEdit);
            mouseClick(btnEdit);
            isVerified = verifyElement(btnEdit);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            String currentDate = getCurrentDate("dd MMM yyyy");
            waitForSeconds(3);
            strVisitedName = currentDate;
            WebElement btnEdit = waitForElement(By.xpath(elmntMobilePrescriptionsEdit.replace("<<REPLACEMENT>>", currentDate)));
            click(btnEdit);
            waitForSeconds(3);
            jsScrollIntoView(btnMobilePrescriptionsEdit);
            click(btnMobilePrescriptionsEdit);
            isVerified = verifyElement(btnEdit);
        }

        return isVerified;
    }


    public boolean clickCovidDelete() {
        boolean isVerified = false;
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            String currentDate = getCurrentDate("dd MMM yyyy");
            strVisitedName = currentDate;
            WebElement btnDelete = waitForElement(By.xpath(elmntDelete.replace("<<REPLACEMENT>>", currentDate)));
            System.out.println(">>>>>>>>>>>>>>>>"+btnDelete);
            click(btnDelete);
            waitForElement(btnYes);
            isVerified = click(btnYes);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForSeconds(4);
            String currentDate = getCurrentDate("dd MMM yyyy");
            strVisitedName = currentDate;
            WebElement btnDelete = waitForElement(By.xpath(elmntMobilePrescriptionsEdit.replace("<<REPLACEMENT>>", currentDate)));
            click(btnDelete);
            waitForSeconds(2);
            jsScrollIntoView(btnMobilePrescriptionDelete);
            waitForElementClickable(btnMobilePrescriptionDelete);
            click(btnMobilePrescriptionDelete);
            waitForElement(btnYes);
            isVerified = click(btnYes);

        }
        return isVerified;

    }




    public void visit() {
        visit(TestDataUtil.getValue("&URL&"));
//        takeScreenshot(driver);

    }

    public void clickMyHealthRecordsOptionFromMenu(String Strdata) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForSeconds(5);
//            waitForElement(btnMyHealthRecordsExpand);
            if (verifyElement(btnUATMyHealthRecordsExpand)){
                jsClick(btnUATMyHealthRecordsExpand);
            }
            if (verifyElement(btnMyHealthRecordsExpand)){
                jsClick(btnMyHealthRecordsExpand);
            }

            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));

//            waitForElementClickable(elmntPrescriptions);
//            jsClick(elmntPrescriptions);
            WebElement elmntEntriesFromHealthCentre;
            if (waitForElementToAppear(driver, By.xpath(elmntFilterbyDrop.replace("<<REPLACEMENT>>", Strdata)), 10)) {
                elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntFilterbyDrop.replace("<<REPLACEMENT>>", Strdata)));
            } else {
                // LIVE-OBSERVED (12/12/26 run): the Health Records sub-menu no longer lists every record type
                // (e.g. no "Prescriptions" for the ALEX patient), so the 2nd matching span is missing.
                // Open the Health Records Summary page and use its record-type tab instead.
                List<WebElement> summary = driver.findElements(By.xpath("//span[normalize-space(text())='Summary']"));
                if (!summary.isEmpty()) {
                    jsClick(summary.get(0));
                    waitForElementDisappear(driver, By.xpath(elmntSpinner));
                }
                elmntEntriesFromHealthCentre = waitForElement(By.xpath("(//*[self::a or self::div or self::span][@role='tab' or contains(@class,'tab')]"
                        + "[starts-with(translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'" + Strdata.trim().toUpperCase().replaceAll("S$", "") + "')])[1]"), 30);
            }
            System.out.println(elmntEntriesFromHealthCentre);
            jsClick(elmntEntriesFromHealthCentre);
            waitForElementToAppear(driver, By.xpath(elmntSpinner));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
//            waitForSeconds(3);
            waitForElementClickable(btnMobileMenu);
            jsClick(btnMobileMenu);
            waitForElementClickable(btnMyHealthRecordsExpand);
            jsClick(btnMyHealthRecordsExpand);
//            waitForElementClickable(elmntPrescriptions);
//            jsClick(elmntPrescriptions);
            waitForElement(elmntMobilePrescription);
            click(elmntMobilePrescription);
            waitForElement(elmntEntriesfromhealthcentreRadioButton);
            jsClick(elmntEntriesfromhealthcentreRadioButton);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
//            waitForSeconds(3);
            waitForElementClickable(btnMobileMenu);
            jsClick(btnMobileMenu);
            waitForElementClickable(btnMyHealthRecordsExpand);
            jsClick(btnMyHealthRecordsExpand);
//            waitForElementClickable(elmntPrescriptions);
//            jsClick(elmntPrescriptions);
            waitForElement(elmntMobilePrescription);
            click(elmntMobilePrescription);
            waitForElement(elmntEntriesfromhealthcentreRadioButton);
            jsClick(elmntEntriesfromhealthcentreRadioButton);
        }
    }

    public void clickMyHealthRecordsOptionMenu() {
        // LIVE-OBSERVED (12/12/26 run): a record details dialog (CLOSE button) can still be open from the
        // previous step, and the UAT menu label is "Health Records" (not "My Health Records").
        List<WebElement> openDialogClose = driver.findElements(By.xpath("//mat-dialog-container//button[normalize-space(.)='CLOSE' or normalize-space(.)='Close']"));
        if (!openDialogClose.isEmpty() && openDialogClose.get(0).isDisplayed()) {
            jsClick(openDialogClose.get(0));
            waitForElementDisappear(driver, By.xpath("//mat-dialog-container"));
        }
        WebElement menu = waitForElement(By.xpath("(//span[normalize-space(text())='My Health Records' or normalize-space(text())='Health Records'])[1]"), 30);
        jsScrollIntoView(menu);
        jsClick(menu);
    }

    public boolean selectEntriesFromHealthCentre() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
//            waitForSeconds(2);
//            waitForElementDisappear(driver, By.xpath(elmntSpinner));
//            waitForSeconds(2);
//            waitForElementClickable(elmntFilterdropPrescriptions);
//            waitForSeconds(2);
//            jsClick(elmntFilterdropPrescriptions);
//            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntFilterbyDrop.replace("<<REPLACEMENT>>", strFamilyMember)));
//            jsClick(elmntEntriesFromHealthCentre);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // LIVE-OBSERVED (12/12/26 run): ALEX health record pages have no My Entries / Entries From Health
            // Centre(s) radio - only an "Entries From Health Centre(s)" heading. Nothing to select then.
            if (waitForElementToAppear(driver, By.xpath("//label[contains(text(),'Entries From Health Centre(s)')]"), 10)) {
                waitForElement(elmntEntriesfromhealthcentreRadioButton);
                jsClick(elmntEntriesfromhealthcentreRadioButton);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                blResult = true;
            } else {
                blResult = waitForElementToAppear(driver, By.xpath("//*[contains(normalize-space(text()),'Entries From Health Centre(s)')]"), 20);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectMobileEntriesFromHealthCentre(String strFamilyMember) {
        boolean blResult = false;
        try {
//            waitForSeconds(2);
//            waitForElementDisappear(driver, By.xpath(elmntSpinner));
//            waitForSeconds(2);
//            waitForElementClickable(elmntFilterdropPrescriptions);
//            waitForSeconds(2);
//            jsClick(elmntFilterdropPrescriptions);
//            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntFilterbyDrop.replace("<<REPLACEMENT>>", strFamilyMember)));
//            jsClick(elmntEntriesFromHealthCentre);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntMobilePrescription);
            click(elmntMobilePrescription);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntEntriesfromhealthcentreRadioButton);
            jsClick(elmntEntriesfromhealthcentreRadioButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectMyEntriesRadioButton() {
        boolean blResult = false;
        try {

            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementToAppear(driver, By.xpath(elmntSpinner));

            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }


    public boolean VerifyPrescriptionsTableData(List<String> lstDetails) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntPrescriptionTableData = waitForElement(By.xpath(strPrescriptionsIconContentLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(lstDetails.get(2)))
                    .replace("<<REPLACEMENT4>>", TestDataUtil.getValue(lstDetails.get(3)))
                    .replace("<<REPLACEMENT5>>", TestDataUtil.getValue(lstDetails.get(4)))));
            waitForElement(elmntPrescriptionTableData);
            verifyElement(elmntPrescriptionTableData);
            waitForSeconds(3);
            blResult = verifyElement(headerPrescriptions);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean VerifyMobilePrescriptionsTableData(List<String> lstDetails) {
        boolean blResult = false;
        try {
            WebElement elmntMobilePrescriptionTableData = waitForElement(By.xpath(strMobilePrescriptionsIconContentLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(5)))));
            waitForElement(elmntMobilePrescriptionTableData);
            verifyElement(elmntMobilePrescriptionTableData);
            blResult = verifyElement(elmntMobileMMHlogo);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean clickMaxvalue() {
        waitForSeconds(2);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForSeconds(2);
        waitForElement(elmntDownArrow);
        click(elmntDownArrow);
        elmntDownArrow.sendKeys(Keys.ARROW_DOWN);
        elmntDownArrow.sendKeys(Keys.ARROW_DOWN);
        elmntDownArrow.sendKeys(Keys.ARROW_DOWN);
        elmntDownArrow.sendKeys(Keys.ENTER);
        return verifyElement(elmntDownArrow);
    }

    public boolean clickMaxvalue1() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForSeconds(2);
        waitForElement(elmntDownArrow1);
        click(elmntDownArrow1);
        elmntDownArrow1.sendKeys(Keys.ARROW_DOWN);
        elmntDownArrow1.sendKeys(Keys.ARROW_DOWN);
        elmntDownArrow1.sendKeys(Keys.ARROW_DOWN);
        elmntDownArrow1.sendKeys(Keys.ENTER);
        return verifyElement(elmntDownArrow1);
    }

    public boolean ClickPrescriptionsIcon(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            WebElement elmntPrescriptionIconData = waitForElement(By.xpath(strPrescriptionsIconContentLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(lstDetails.get(2)))
                    .replace("<<REPLACEMENT4>>", TestDataUtil.getValue(lstDetails.get(3)))
                    .replace("<<REPLACEMENT5>>", TestDataUtil.getValue(lstDetails.get(4)))));
            waitForElementClickable(elmntPrescriptionIconData);
            jsClick(elmntPrescriptionIconData);
            for (String str : lstDetails1) {
                WebElement elmntPaitientDetails = waitForElement(By.xpath(strPrescriptionsDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntPaitientDetails);
            }
            waitForElementClickable(elmntIcon);
            jsClick(elmntIcon);
            waitForSeconds(2);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);
            blResult = verifyElement(headerPrescriptions);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean ClickMobilePrescriptionsIcon(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            WebElement elmntMobilePrescriptionIconData = waitForElement(By.xpath(strMobilePrescriptionsIconContentLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(5)))));
            jsScrollIntoView(elmntMobilePrescriptionIconData);
            waitForElementClickable(elmntMobilePrescriptionIconData);
            jsClick(elmntMobilePrescriptionIconData);
            for (String str : lstDetails1) {
                WebElement elmntPaitientDetails = waitForElement(By.xpath(strMobilePrescriptionsDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntPaitientDetails);
            }
            waitForElementClickable(elmntMobileIcon);
            jsClick(elmntMobileIcon);
            waitForSeconds(3);
            blResult = verifyElement(elmntMobileMMHlogo);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public void clickDashboardFromMenu() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        jsScrollIntoView(elmntdashboard);
        waitForElement(elmntdashboard);
        click(elmntdashboard);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));

    }

    public void clickMobileMyHealthRecordsOptionMenu() {
        jsScrollIntoView(btnMobileMenu);
        waitForElement(btnMobileMenu);
//        waitForSeconds(2);
        jsClick(btnMobileMenu);
//        waitForSeconds(2);
//        jsScrollIntoView(btnMyHealthRecordsExpand);
//        waitForElementClickable(btnMyHealthRecordsExpand);
//        jsClick(btnMyHealthRecordsExpand);

    }

    public void clickMyHealthRecordsOptionFromMenuClassifications(String strdata) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            if (verifyElement(btnUATMyHealthRecordsExpand)){
                jsClick(btnUATMyHealthRecordsExpand);
            }
            if (verifyElement(btnMyHealthRecordsExpand)){
                jsClick(btnMyHealthRecordsExpand);
            }
//            waitForElementClickable(elmntConditions);
//            jsClick(elmntConditions);
            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntFilterbyAllergiesDrop.replace("<<REPLACEMENT>>", strdata)));
            jsClick(elmntEntriesFromHealthCentre);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementToAppear(driver,By.xpath(elmntSpinner));
            waitForSeconds(5);

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForSeconds(3);
            waitForElementClickable(btnMobileMenu);
            jsClick(btnMobileMenu);
            waitForElement(btnMyHealthRecordsExpand);
            click(btnMyHealthRecordsExpand);
//            waitForElementClickable(elmntConditions);
//            jsClick(elmntConditions);
            waitForElement(elmntMobileCondition);
            click(elmntMobileCondition);
            waitForElement(elmntEntriesfromhealthcentreRadioButton);
            jsClick(elmntEntriesfromhealthcentreRadioButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForSeconds(3);
            waitForElementClickable(btnMobileMenu);
            jsClick(btnMobileMenu);
            waitForElement(btnMyHealthRecordsExpand);
            click(btnMyHealthRecordsExpand);
            waitForElement(elmntMobileCondition);
            click(elmntMobileCondition);
            waitForElement(elmntEntriesfromhealthcentreRadioButton);
            jsClick(elmntEntriesfromhealthcentreRadioButton);
//            waitForElementClickable(elmntConditions);
//            jsClick(elmntConditions);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }

    }

    public boolean VerifyClassificationsTableData(List<String> lstDetails) {
        boolean blResult = false;
        try {
            WebElement elmntClassificationTableData = waitForElement(By.xpath(strClassificationsIconLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(lstDetails.get(2)))
                    .replace("<<REPLACEMENT4>>", TestDataUtil.getValue(lstDetails.get(3)))
                    .replace("<<REPLACEMENT5>>", TestDataUtil.getValue(lstDetails.get(4)))));
            waitForElement(elmntClassificationTableData);
            verifyElement(elmntClassificationTableData);
            waitForSeconds(3);
            blResult = verifyElement(headerConditions);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean VerifyMobileClassificationTableData(List<String> lstDetails) {
        boolean blResult = false;
        try {
            WebElement elmntMobileAllergiesTableData = waitForElement(By.xpath(strMobileAllergiesIconContentLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(5)))));
            waitForElement(elmntMobileAllergiesTableData);
            verifyElement(elmntMobileAllergiesTableData);
            waitForSeconds(3);
            blResult = verifyElement(elmntMobileMMHlogo);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean ClickClassificationsIconLocator(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            WebElement elmntClassificationIconData = waitForElement(By.xpath(strClassificationsIconLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(lstDetails.get(2)))
                    .replace("<<REPLACEMENT4>>", TestDataUtil.getValue(lstDetails.get(3)))
                    .replace("<<REPLACEMENT5>>", TestDataUtil.getValue(lstDetails.get(4)))));
            waitForElementClickable(elmntClassificationIconData);
            jsClick(elmntClassificationIconData);
            for (String str : lstDetails1) {
                WebElement elmntPaitientDetails = waitForElement(By.xpath(strClassificationsDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntPaitientDetails);
            }
            waitForElementClickable(elmntIcon);
            jsClick(elmntIcon);
            waitForSeconds(3);
            blResult = verifyElement(headerConditions);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean ClickMobileClassificationIcon(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            WebElement elmntMobileAllergiesIconData = waitForElement(By.xpath(strMobileAllergiesIconContentLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(5)))));
            System.out.println(">>>>>>>>>>>>>>>elmntMobileAllergiesIconData" + elmntMobileAllergiesIconData);
            jsScrollIntoView(elmntMobileAllergiesIconData);
            waitForSeconds(3);
            waitForElementClickable(elmntMobileAllergiesIconData);
            jsClick(elmntMobileAllergiesIconData);

            for (String str : lstDetails1) {
                WebElement elmntPaitientDetails = waitForElement(By.xpath(strMobilePrescriptionsDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntPaitientDetails);
            }
            waitForElementClickable(elmntMobileIcon);
            jsClick(elmntMobileIcon);
            waitForSeconds(3);
            blResult = verifyElement(elmntMobileMMHlogo);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public void clickMyHealthRecordsOptionFromMenuClinicNotes(String strdata) {

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            if (verifyElement(btnUATMyHealthRecordsExpand)){
                jsClick(btnUATMyHealthRecordsExpand);
            }
            if (verifyElement(btnMyHealthRecordsExpand)){
                jsClick(btnMyHealthRecordsExpand);
            }
//            jsScrollIntoView(elmntClinicalNotes);
//            waitForElementClickable(elmntClinicalNotes);
//            jsClick(elmntClinicalNotes);
            waitForSeconds(3);
            jsScrollIntoView(elmntClinicianNotes);
            WebElement elmntEntriesFromHealthCentre = waitForElementClickable(By.xpath(elmntFilterbyAllergiesDrop.replace("<<REPLACEMENT>>", strdata)));
            jsScrollIntoView(elmntEntriesFromHealthCentre);
            jsClick(elmntEntriesFromHealthCentre);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementToAppear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);
        }

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForSeconds(3);
            waitForElementClickable(btnMobileMenu);
            jsClick(btnMobileMenu);
            waitForElement(btnMyHealthRecordsExpand);
            click(btnMyHealthRecordsExpand);
//            jsScrollIntoView(elmntClinicalNotes);
//            waitForElementClickable(elmntClinicalNotes);
//            jsClick(elmntClinicalNotes);
            waitForElement(elmntMobileClinicianNotes);
            click(elmntMobileClinicianNotes);
            waitForElement(elmntEntriesfromhealthcentreRadioButton);
            jsClick(elmntEntriesfromhealthcentreRadioButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForSeconds(3);
            waitForElementClickable(btnMobileMenu);
            jsClick(btnMobileMenu);
            waitForElement(btnMyHealthRecordsExpand);
            click(btnMyHealthRecordsExpand);
//            jsScrollIntoView(elmntClinicalNotes);
//            waitForElementClickable(elmntClinicalNotes);
//            jsClick(elmntClinicalNotes);
            waitForElement(elmntMobileClinicianNotes);
            click(elmntMobileClinicianNotes);
            waitForElement(elmntEntriesfromhealthcentreRadioButton);
            jsClick(elmntEntriesfromhealthcentreRadioButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }
    }


    public void clickMyHealthRecordsOptionFromMenuSummary() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            if (verifyElement(btnUATMyHealthRecordsExpand)){
                jsClick(btnUATMyHealthRecordsExpand);
            }
            if (verifyElement(btnMyHealthRecordsExpand)){
                jsClick(btnMyHealthRecordsExpand);
            }
            waitForElementClickable(elmntSummary);
            jsClick(elmntSummary);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForSeconds(3);
            waitForElementClickable(btnMobileMenu);
            jsClick(btnMobileMenu);
            waitForElement(btnMyHealthRecordsExpand);
            click(btnMyHealthRecordsExpand);
            jsScrollIntoView(elmntSummary);
            waitForElementClickable(elmntSummary);
            jsClick(elmntSummary);
//            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForSeconds(3);
            waitForElementClickable(btnMobileMenu);
            jsClick(btnMobileMenu);
            waitForElement(btnMyHealthRecordsExpand);
            click(btnMyHealthRecordsExpand);
            jsScrollIntoView(elmntSummary);
            waitForElementClickable(elmntSummary);
            jsClick(elmntSummary);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }
    }

    public void clickExportButton() {
        waitForSeconds(3);
        waitForElement(elmntExport);
        DeleteFile();
        jsClick(elmntExport);
//        driver.navigate().back();
        // Accept either the legacy "File downloaded successfully" toast or a file landing in config/Downloads
        boolean blDownloaded = false;
        for (int i = 0; i < 30 && !blDownloaded; i++) {
            File[] downloaded = new File("config/Downloads").listFiles(f -> f.isFile() && !f.getName().endsWith(".crdownload") && !f.getName().endsWith(".tmp"));
            blDownloaded = (downloaded != null && downloaded.length > 0) || isElementDisplayed(VerifyHealthRecordSummaryPDFDownload, 1);
            if (!blDownloaded) waitForSeconds(1);
        }
        if (!blDownloaded) {
            throw new AssertionError("Health Summary export: no download toast and no file in config/Downloads");
        }
        waitForSeconds(3);
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForSeconds(5);
            swipeRight();
            waitForSeconds(5);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForSeconds(5);
            swipeRight();
            waitForSeconds(5);
        }

    }


    public void DeleteFile() {
        File path = new File("config/Downloads");
        File[] files = path.listFiles();
        for (File file : files) {
            System.out.println("Deleted filename :" + file.getName());
            file.delete();
        }
    }

    public boolean VerifyMobileClinicNotesTableData(List<String> lstDetails) {
        boolean blResult = false;
        try {
            WebElement elmntMobileAllergiesTableData = waitForElement(By.xpath(strMobileLabResultIconContentLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(4)))));
            waitForElement(elmntMobileAllergiesTableData);
            verifyElement(elmntMobileAllergiesTableData);
            waitForSeconds(3);
            blResult = verifyElement(elmntMobileMMHlogo);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean VerifyClinicNotesTableData(List<String> lstDetails) {
        boolean blResult = false;
        try {
            WebElement elmntClinicNotesTableData = waitForElement(By.xpath(strClinicalNotesIconLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(lstDetails.get(2)))
                    .replace("<<REPLACEMENT4>>", TestDataUtil.getValue(lstDetails.get(3)))));
            waitForElement(elmntClinicNotesTableData);
            verifyElement(elmntClinicNotesTableData);
            waitForSeconds(3);
            blResult = verifyElement(headerClinicanNotes);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean ClickClinicNotesIconLocator(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            WebElement elmntClinicNotesIconData = waitForElement(By.xpath(strClinicalNotesIconLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(lstDetails.get(2)))
                    .replace("<<REPLACEMENT4>>", TestDataUtil.getValue(lstDetails.get(3)))));
            waitForElementClickable(elmntClinicNotesIconData);
            jsClick(elmntClinicNotesIconData);
            for (String str : lstDetails1) {
                WebElement elmntPaitientDetails = waitForElement(By.xpath(strClinicalNotesDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntPaitientDetails);
            }
            waitForElementClickable(elmntIcon);
            jsClick(elmntIcon);
            waitForSeconds(3);
            blResult = verifyElement(headerClinicanNotes);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean ClickMobileClinicNotesIcon(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            WebElement elmntMobileAllergiesIconData = waitForElement(By.xpath(strMobileAllergiesIconContentLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(4)))));
            jsScrollIntoView(elmntMobileAllergiesIconData);
            waitForElementClickable(elmntMobileAllergiesIconData);
            jsClick(elmntMobileAllergiesIconData);
            for (String str : lstDetails1) {
                WebElement elmntPaitientDetails = waitForElement(By.xpath(strMobilePrescriptionsDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntPaitientDetails);
            }
            waitForElementClickable(elmntMobileIcon);
            jsClick(elmntMobileIcon);
            waitForSeconds(3);
            blResult = verifyElement(elmntMobileMMHlogo);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public void clickMyHealthRecordsOptionFromMenuAllergies(String strdata) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            if (verifyElement(btnUATMyHealthRecordsExpand)){
                jsClick(btnUATMyHealthRecordsExpand);
            }
            if (verifyElement(btnMyHealthRecordsExpand)){
                jsClick(btnMyHealthRecordsExpand);
            }
//            waitForElementClickable(elmntAllergies);
//            jsClick(elmntAllergies);
            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntFilterbyAllergiesDrop.replace("<<REPLACEMENT>>", strdata)));
            jsClick(elmntEntriesFromHealthCentre);

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForSeconds(3);
            waitForElementClickable(btnMobileMenu);
            jsClick(btnMobileMenu);
            waitForElement(btnMyHealthRecordsExpand);
            click(btnMyHealthRecordsExpand);
//            waitForElementClickable(elmntAllergies);
//            jsClick(elmntAllergies);
            waitForElement(elmntMobileAllergies);
            click(elmntMobileAllergies);
            waitForElement(elmntEntriesfromhealthcentreRadioButton);
            jsClick(elmntEntriesfromhealthcentreRadioButton);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForSeconds(3);
            waitForElementClickable(btnMobileMenu);
            jsClick(btnMobileMenu);
            waitForElement(btnMyHealthRecordsExpand);
            click(btnMyHealthRecordsExpand);
//            waitForElementClickable(elmntAllergies);
//            jsClick(elmntAllergies);
            waitForElement(elmntMobileAllergies);
            click(elmntMobileAllergies);
            waitForElement(elmntEntriesfromhealthcentreRadioButton);
            jsClick(elmntEntriesfromhealthcentreRadioButton);
        }
    }

    public void clickMyHealthRecordsOptionFromMenuImmunisations(String strdata) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            if (verifyElement(btnUATMyHealthRecordsExpand)){
                jsClick(btnUATMyHealthRecordsExpand);
            }
            if (verifyElement(btnMyHealthRecordsExpand)){
                jsClick(btnMyHealthRecordsExpand);
            }
//            waitForElementClickable(elmntImmunisations);
//            jsClick(elmntImmunisations);
            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntFilterbyAllergiesDrop.replace("<<REPLACEMENT>>", strdata)));
            jsClick(elmntEntriesFromHealthCentre);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementToAppear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForSeconds(3);
            waitForElementClickable(btnMobileMenu);
            jsClick(btnMobileMenu);
            waitForElement(btnMyHealthRecordsExpand);
            click(btnMyHealthRecordsExpand);
//            waitForElementClickable(elmntImmunisations);
//            jsClick(elmntImmunisations);
            waitForElement(elmntMobileImmunisation);
            click(elmntMobileImmunisation);
            waitForElement(elmntEntriesfromhealthcentreRadioButton);
            jsClick(elmntEntriesfromhealthcentreRadioButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForSeconds(3);
            waitForElementClickable(btnMobileMenu);
            jsClick(btnMobileMenu);
            waitForElement(btnMyHealthRecordsExpand);
            click(btnMyHealthRecordsExpand);
//            waitForElementClickable(elmntImmunisations);
//            jsClick(elmntImmunisations);
            waitForElement(elmntMobileImmunisation);
            click(elmntMobileImmunisation);
            waitForElement(elmntEntriesfromhealthcentreRadioButton);
            jsClick(elmntEntriesfromhealthcentreRadioButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }
    }


    public void clickMyHealthRecordsOptionFromMenuLabResults() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            if (verifyElement(btnUATMyHealthRecordsExpand)){
                jsClick(btnUATMyHealthRecordsExpand);
            }
            if (verifyElement(btnMyHealthRecordsExpand)){
                jsClick(btnMyHealthRecordsExpand);
            }
            waitForSeconds(3);
            jsScrollIntoView(elmntLabResults);
            waitForElementClickable(elmntLabResults);
            jsClick(elmntLabResults);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForSeconds(3);
            waitForElementClickable(btnMobileMenu);
            jsClick(btnMobileMenu);
            waitForElement(btnMyHealthRecordsExpand);
            click(btnMyHealthRecordsExpand);
//            waitForElementClickable(elmntLabResults);
//            jsClick(elmntLabResults);
            waitForElement(elmntMobileLabresults);
            click(elmntMobileLabresults);
//            waitForElement(elmntEntriesfromhealthcentreRadioButton);
//            jsClick(elmntEntriesfromhealthcentreRadioButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForSeconds(3);
            waitForElementClickable(btnMobileMenu);
            jsClick(btnMobileMenu);
            waitForElement(btnMyHealthRecordsExpand);
            click(btnMyHealthRecordsExpand);
//            waitForElementClickable(elmntLabResults);
//            jsClick(elmntLabResults);
            waitForElement(elmntMobileLabresults);
            click(elmntMobileLabresults);
//            waitForElement(elmntEntriesfromhealthcentreRadioButton);
//            jsClick(elmntEntriesfromhealthcentreRadioButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }
    }

    public boolean VerifyAllergiesTableData(List<String> lstDetails) {
        boolean blResult = false;
        try {
            WebElement elmntAllergiesTableData = waitForElement(By.xpath(strAllergiesNotesIconLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(lstDetails.get(2)))
                    .replace("<<REPLACEMENT4>>", TestDataUtil.getValue(lstDetails.get(3)))));
            waitForElement(elmntAllergiesTableData);
            verifyElement(elmntAllergiesTableData);
            waitForSeconds(3);
            blResult = verifyElement(headerAllergies);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean VerifyMobileAllergiesTableData(List<String> lstDetails) {
        boolean blResult = false;
        try {
            WebElement elmntMobileAllergiesTableData = waitForElement(By.xpath(strMobileAllergiesIconContentLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(4)))));
            waitForElement(elmntMobileAllergiesTableData);
            verifyElement(elmntMobileAllergiesTableData);
            System.out.println("elmntMobileAllergiesTableData"+elmntMobileAllergiesTableData);
            waitForSeconds(3);
            blResult = verifyElement(elmntMobileMMHlogo);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean ClickAllergiesIconLocator(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            WebElement elmntAllergiesIconData = waitForElement(By.xpath(strAllergiesNotesIconLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(lstDetails.get(2)))
                    .replace("<<REPLACEMENT4>>", TestDataUtil.getValue(lstDetails.get(3)))));
            waitForElementClickable(elmntAllergiesIconData);
            jsClick(elmntAllergiesIconData);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            for (String str : lstDetails1) {
                WebElement elmntPaitientDetails = waitForElement(By.xpath(strAllergiesNotesDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntPaitientDetails);
            }
            waitForElementClickable(elmntIcon);
            jsClick(elmntIcon);
            waitForSeconds(3);
            blResult = verifyElement(headerAllergies);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean ClickMobileAllergiesIcon(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            WebElement elmntMobileAllergiesIconData = waitForElement(By.xpath(strMobileAllergiesIconContentLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(4)))));
            jsScrollIntoView(elmntMobileAllergiesIconData);
            waitForElementClickable(elmntMobileAllergiesIconData);
            jsClick(elmntMobileAllergiesIconData);
            for (String str : lstDetails1) {
                WebElement elmntPaitientDetails = waitForElement(By.xpath(strMobilePrescriptionsDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntPaitientDetails);
            }
            waitForElementClickable(elmntMobileIcon);
            jsClick(elmntMobileIcon);
            waitForSeconds(3);
            blResult = verifyElement(elmntMobileMMHlogo);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }


    public boolean VerifyImmunisationsTableData(List<String> lstDetails) {
        boolean blResult = false;
        try {
            WebElement elmntImmunisationTableData = waitForElement(By.xpath(strImmunisationsIconLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(lstDetails.get(2)))
                    .replace("<<REPLACEMENT4>>", TestDataUtil.getValue(lstDetails.get(3)))));
            waitForElement(elmntImmunisationTableData);
            verifyElement(elmntImmunisationTableData);
            waitForSeconds(3);
            blResult = verifyElement(headerImmunisatoin);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean VerifyMobileImmunisationTableData(List<String> lstDetails) {
        boolean blResult = false;
        try {
            WebElement elmntMobileAllergiesTableData = waitForElement(By.xpath(strMobileAllergiesIconContentLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(4)))));
            waitForElement(elmntMobileAllergiesTableData);
            verifyElement(elmntMobileAllergiesTableData);
            waitForSeconds(3);
            blResult = verifyElement(elmntMobileMMHlogo);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean ClickImmunisationsIconLocator(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            WebElement elmntImmunisationIconData = waitForElement(By.xpath(strImmunisationsIconLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(lstDetails.get(2)))
                    .replace("<<REPLACEMENT4>>", TestDataUtil.getValue(lstDetails.get(3)))));
            waitForElementClickable(elmntImmunisationIconData);
            jsClick(elmntImmunisationIconData);
            for (String str : lstDetails1) {
                WebElement elmntPaitientDetails = waitForElement(By.xpath(strImmunisationsDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntPaitientDetails);
            }
            waitForElementClickable(elmntIcon);
            jsClick(elmntIcon);
            waitForSeconds(3);
            blResult = verifyElement(headerImmunisatoin);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean ClickMobileImmunisationIcon(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            WebElement elmntMobileAllergiesIconData = waitForElement(By.xpath(strMobileAllergiesIconContentLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(4)))));
            jsScrollIntoView(elmntMobileAllergiesIconData);
            waitForElementClickable(elmntMobileAllergiesIconData);
            jsClick(elmntMobileAllergiesIconData);
            for (String str : lstDetails1) {
                WebElement elmntPaitientDetails = waitForElement(By.xpath(strMobilePrescriptionsDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntPaitientDetails);
            }
            waitForElementClickable(elmntMobileIcon);
            jsClick(elmntMobileIcon);
            waitForSeconds(3);
            blResult = verifyElement(elmntMobileMMHlogo);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean VerifyLabResultsTableData(List<String> lstDetails) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntLabResultTableData = waitForElement(By.xpath(strLabResultsIconLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(lstDetails.get(2)))
                    .replace("<<REPLACEMENT4>>", TestDataUtil.getValue(lstDetails.get(3)))));
            waitForElement(elmntLabResultTableData);
            verifyElement(elmntLabResultTableData);
            waitForSeconds(3);

            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntLabResultCheckBox = waitForElement(By.xpath(strLabResultsCheckbox
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(lstDetails.get(2)))
                    .replace("<<REPLACEMENT4>>", TestDataUtil.getValue(lstDetails.get(3)))));
            System.out.println("elmntLabResultCheckBox" + elmntLabResultCheckBox);
            waitForElement(elmntLabResultCheckBox);
            verifyElement(elmntLabResultCheckBox);
            mouseClick(elmntLabResultCheckBox);
            waitForSeconds(3);
//            waitForElement(LabResultsExportToPDF);
            verifyElement(LabResultsExportToPDF);
//            click(LabResultsExportToPDF);
//            waitForSeconds(5);
//System.out.println("Enter 1");
//            Robot robot = new Robot();
////            robot.keyPress(KeyEvent.VK_CONTROL);
////            robot.keyPress(KeyEvent.VK_P);
////            robot.keyRelease(KeyEvent.VK_P);
////            robot.keyRelease(KeyEvent.VK_CONTROL);
//            waitForSeconds(5);
//            robot.keyPress(KeyEvent.VK_ENTER);
//            robot.keyRelease(KeyEvent.VK_ENTER);
//            waitForSeconds(5);
//            String filePath = "C:\\MMHNZ_V2_AUTOMATION\\config\\Downloads\\";
//            for (char c : filePath.toCharArray()) {
//                int keyCode = KeyEvent.getExtendedKeyCodeForChar(c);
//                if (KeyEvent.CHAR_UNDEFINED == keyCode) {
//                    throw new RuntimeException("Key code not found for character: " + c);
//                }
//                robot.keyPress(keyCode);
//                robot.keyRelease(keyCode);
//            }
//            waitForSeconds(5);
//            robot.keyPress(KeyEvent.VK_ENTER);
//            robot.keyRelease(KeyEvent.VK_ENTER);
//            waitForSeconds(5);
            blResult = verifyElement(headerLabResults);
        } catch (Exception e) {
            e.printStackTrace();
        }


        return blResult;
    }

    public boolean VerifyMobileLabResultsTableData(List<String> lstDetails) {
        boolean blResult = false;
        try {
            WebElement elmntMobileAllergiesTableData = waitForElement(By.xpath(strMobileLabResultIconContentLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(2)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(0)))));
            waitForElement(elmntMobileAllergiesTableData);
            verifyElement(elmntMobileAllergiesTableData);
            waitForSeconds(3);
            blResult = verifyElement(elmntMobileMMHlogo);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean ClickLabResultsIconLocator(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            WebElement elmntLabResultIconData = waitForElement(By.xpath(strLabResultsIconLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(lstDetails.get(2)))
                    .replace("<<REPLACEMENT4>>", TestDataUtil.getValue(lstDetails.get(3)))));
            waitForElementClickable(elmntLabResultIconData);
            System.out.println("elmntLabResultIconData ::" + elmntLabResultIconData);
            jsClick(elmntLabResultIconData);
            for (String str : lstDetails1) {
                WebElement elmntPaitientDetails = waitForElement(By.xpath(strLabResultsDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntPaitientDetails);
            }
            waitForElementClickable(elmntlabIcon);
            jsClick(elmntlabIcon);
            waitForSeconds(3);
            blResult = verifyElement(headerLabResults);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean ClickMobileLabResultsIcon(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            WebElement elmntMobileAllergiesIconData = waitForElement(By.xpath(strMobileLabResultIconContentLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(2)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(0)))));
            jsScrollIntoView(elmntMobileAllergiesIconData);
            System.out.println("elmntMobileAllergiesIconData"+elmntMobileAllergiesIconData);
            waitForElementClickable(elmntMobileAllergiesIconData);
            jsClick(elmntMobileAllergiesIconData);
            for (String str : lstDetails1) {
                WebElement elmntPaitientDetails = waitForElement(By.xpath(strMobilePrescriptionsDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntPaitientDetails);
            }
            waitForElementClickable(elmntMobileIcon);
            jsClick(elmntMobileIcon);
            waitForSeconds(3);
            blResult = verifyElement(elmntMobileMMHlogo);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean ClickLabResultsIconLocatorVerifyTestResults(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            WebElement elmntTestResults = waitForElement(By.xpath(strLabResultsIconLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(lstDetails.get(2)))
                    .replace("<<REPLACEMENT4>>", TestDataUtil.getValue(lstDetails.get(3)))));
            waitForElementClickable(elmntTestResults);
            jsClick(elmntTestResults);
            for (String str : lstDetails1) {
                WebElement elmntPaitientDetails = waitForElement(By.xpath(strTestResultsDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntPaitientDetails);
            }
            waitForElementClickable(elmntlabIcon);
            jsClick(elmntlabIcon);
            waitForSeconds(3);
            blResult = verifyElement(headerLabResults);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean ClickMobileLabResultsIconLocatorVerifyTestResults(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            WebElement elmntMobileAllergiesIconData = waitForElement(By.xpath(strMobileLabResultIconContentLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(4)))));
            jsScrollIntoView(elmntMobileAllergiesIconData);
            waitForElementClickable(elmntMobileAllergiesIconData);
            jsClick(elmntMobileAllergiesIconData);
            for (String str : lstDetails1) {
                WebElement elmntPaitientDetails = waitForElement(By.xpath(strMobileLabTestResultDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntPaitientDetails);
            }
            waitForElementClickable(elmntMobileIcon);
            jsClick(elmntMobileIcon);
            blResult = verifyElement(elmntMobileMMHlogo);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }


    public void clickMyHealthRecordsOptionFromMenuRecalls() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForSeconds(3);
            if (verifyElement(btnUATMyHealthRecordsExpand)){
                jsClick(btnUATMyHealthRecordsExpand);
            }
            if (verifyElement(btnMyHealthRecordsExpand)){
                jsClick(btnMyHealthRecordsExpand);
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntRecalls);
            waitForSeconds(2);
            waitForElementClickable(elmntRecalls);
            jsClick(elmntRecalls);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(5);

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForSeconds(3);
            waitForElementClickable(btnMobileMenu);
            jsClick(btnMobileMenu);
            waitForElement(btnMyHealthRecordsExpand);
            click(btnMyHealthRecordsExpand);
//            jsScrollIntoView(elmntRecalls);
//            waitForElementClickable(elmntRecalls);
//            jsClick(elmntRecalls);
            waitForElement(elmntMobileRecalls);
            click(elmntMobileRecalls);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForSeconds(3);
            waitForElementClickable(btnMobileMenu);
            jsClick(btnMobileMenu);
            waitForElement(btnMyHealthRecordsExpand);
            click(btnMyHealthRecordsExpand);
//            jsScrollIntoView(elmntRecalls);
//            waitForElementClickable(elmntRecalls);
//            jsClick(elmntRecalls);
            waitForElement(elmntMobileRecalls);
            click(elmntMobileRecalls);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }

    }


    public boolean VerifyRecallsTableData(List<String> lstDetails) {
        boolean blResult = false;
        try {
            WebElement elmntRecallsTableData = waitForElement(By.xpath(strRecallsIconLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(lstDetails.get(2)))
                    .replace("<<REPLACEMENT4>>", TestDataUtil.getValue(lstDetails.get(3)))));
            waitForElement(elmntRecallsTableData);
            verifyElement(elmntRecallsTableData);
            waitForSeconds(3);
            blResult = verifyElement(headerRecalls);
        } catch (Exception e) {
            e.printStackTrace();

        }

        return blResult;
    }

    public boolean VerifyMobileRecallsTableData(List<String> lstDetails) {
        boolean blResult = false;
        try {
            WebElement elmntMobileAllergiesTableData = waitForElement(By.xpath(getStrMobileRecallsReminderIconContentLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(4)))));
            waitForElement(elmntMobileAllergiesTableData);
            verifyElement(elmntMobileAllergiesTableData);
            waitForSeconds(3);
            blResult = verifyElement(elmntMobileMMHlogo);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean VerifyMobileRecallsRemaindersTableData(List<String> lstDetails) {
        boolean blResult = false;
        try {
            WebElement elmntMobileAllergiesTableData = waitForElement(By.xpath(getStrMobileRecallsReminderIconContentLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(3)))));
            waitForElement(elmntMobileAllergiesTableData);
            verifyElement(elmntMobileAllergiesTableData);
            waitForSeconds(3);
            blResult = verifyElement(elmntMobileMMHlogo);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }


    public boolean ClickRecallsRemainderIconLocatorVerifyRecallsRemainderData(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            WebElement elmntRecallsRemainderIconData = waitForElement(By.xpath(strRecallsIconLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(lstDetails.get(2)))
                    .replace("<<REPLACEMENT4>>", TestDataUtil.getValue(lstDetails.get(3)))));
            waitForElementClickable(elmntRecallsRemainderIconData);
            jsClick(elmntRecallsRemainderIconData);
            for (String str : lstDetails1) {
                WebElement elmntPaitientDetails = waitForElement(By.xpath(strRecallsRemainderDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntPaitientDetails);
            }
            waitForElementClickable(elmntIcon);
            jsClick(elmntIcon);
            waitForSeconds(3);
            blResult = verifyElement(headerRecalls);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean ClickMobileRecallsRemainderIconLocatorVerifyRecallsRemainderData(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            WebElement elmntMobileAllergiesIconData = waitForElement(By.xpath(getStrMobileRecallsReminderIconContentLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(4)))));
            jsScrollIntoView(elmntMobileAllergiesIconData);
            waitForElementClickable(elmntMobileAllergiesIconData);
            jsClick(elmntMobileAllergiesIconData);
            for (String str : lstDetails1) {
                WebElement elmntPaitientDetails = waitForElement(By.xpath(strMobilePrescriptionsDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntPaitientDetails);
            }
            waitForElementClickable(elmntMobileIcon);
            jsClick(elmntMobileIcon);
            waitForSeconds(3);
            blResult = verifyElement(elmntMobileMMHlogo);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean ClickIconLocatorVerifyRecallsIconData(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            WebElement elmntRecallsIconData = waitForElement(By.xpath(strRecallsIconLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(lstDetails.get(2)))
                    .replace("<<REPLACEMENT4>>", TestDataUtil.getValue(lstDetails.get(3)))));
            waitForElementClickable(elmntRecallsIconData);
            jsClick(elmntRecallsIconData);
            for (String str : lstDetails1) {
                WebElement elmntPaitientDetails = waitForElement(By.xpath(strRecallsDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntPaitientDetails);
            }
            waitForElementClickable(elmntIcon);
            jsClick(elmntIcon);
            waitForSeconds(3);
            blResult = verifyElement(headerRecalls);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean ClickMobileIconLocatorVerifyRecallData(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            WebElement elmntMobileAllergiesIconData = waitForElement(By.xpath(getStrMobileRecallsIconContentLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(4)))));
            jsScrollIntoView(elmntMobileAllergiesIconData);
            waitForElementClickable(elmntMobileAllergiesIconData);
            jsClick(elmntMobileAllergiesIconData);
            for (String str : lstDetails1) {
                WebElement elmntPaitientDetails = waitForElement(By.xpath(strMobilePrescriptionsDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntPaitientDetails);
            }
            waitForElementClickable(elmntMobileIcon);
            jsClick(elmntMobileIcon);
            waitForSeconds(3);
            blResult = verifyElement(elmntMobileMMHlogo);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean verifyMyEntries(List<String> ClinicMyEntitiesNotesDetails) {
        boolean isVerifed = false;
        System.out.println("Data Value1::>>" + TestDataUtil.getValue(ClinicMyEntitiesNotesDetails.get(0)
                + "  Data Value2::>>" + TestDataUtil.getValue(ClinicMyEntitiesNotesDetails.get(1)
                + "  Data Value3::>>" + TestDataUtil.getValue(ClinicMyEntitiesNotesDetails.get(2)))));
        WebElement elmntMyEntiresReport = waitForElement(By.xpath(strClinicalNotesMyEntitesIconLocator
                .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(ClinicMyEntitiesNotesDetails.get(0)))
                .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(ClinicMyEntitiesNotesDetails.get(1)))
                .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(ClinicMyEntitiesNotesDetails.get(2)))));
        waitForElement(elmntMyEntiresReport);
        isVerifed = verifyElement(elmntMyEntiresReport);
        return isVerifed;
    }

    public boolean verifyPrescriptionsMyEntries(List<String> PrescriptionsMyEntitiesNotesDetails) {
        boolean isVerifed = false;
        System.out.println("Data Value1::>>" + TestDataUtil.getValue(PrescriptionsMyEntitiesNotesDetails.get(0)
                + "  Data Value2::>>" + TestDataUtil.getValue(PrescriptionsMyEntitiesNotesDetails.get(1)
                + "  Data Value3::>>" + TestDataUtil.getValue(PrescriptionsMyEntitiesNotesDetails.get(2)))));
        WebElement elmntPrescriptionMyEntiresData = waitForElement(By.xpath(strPrescriptionsMyEntitesIconLocator
                .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(PrescriptionsMyEntitiesNotesDetails.get(0)))
                .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(PrescriptionsMyEntitiesNotesDetails.get(1)))
                .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(PrescriptionsMyEntitiesNotesDetails.get(2)))));
        waitForElement(elmntPrescriptionMyEntiresData);
        isVerifed = verifyElement(elmntPrescriptionMyEntiresData);
        return isVerifed;
    }

    public boolean verifyMobilePrescriptionsMyEntries(List<String> PrescriptionsMyEntitiesNotesDetails) {
        boolean isVerifed = false;
        System.out.println("Data Value1::>>" + TestDataUtil.getValue(PrescriptionsMyEntitiesNotesDetails.get(1)
                + "  Data Value2::>>" + TestDataUtil.getValue(PrescriptionsMyEntitiesNotesDetails.get(0))));
        WebElement elmntMobilePrescriptionMyEntiresData = waitForElement(By.xpath(strMobilePrescriptionsMyEntitesIconLocator
                .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(PrescriptionsMyEntitiesNotesDetails.get(1)))
                .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(PrescriptionsMyEntitiesNotesDetails.get(0)))));
        waitForElement(elmntMobilePrescriptionMyEntiresData);
        isVerifed = verifyElement(elmntMobilePrescriptionMyEntiresData);
        return isVerifed;
    }

    public boolean VerifyMyEntriesImmunisationData(List<String> lstDetails, List<String> lstDetails1) {

        boolean blResult = false;
        try {
            waitForSeconds(5);
            WebElement elmntPrescriptionMyEntiresIconData = waitForElement(By.xpath(StrShareDoctorImmunisationsIconLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0).concat(strExecutionID)))));
            System.out.println(elmntPrescriptionMyEntiresIconData);
            waitForSeconds(5);
            waitForElement(elmntPrescriptionMyEntiresIconData);
            jsClick(elmntPrescriptionMyEntiresIconData);
            for (String str : lstDetails1) {
                waitForSeconds(3);
                WebElement elmntMyEntries = waitForElement(By.xpath(strPrescriptionsMyEntriesInfoDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntMyEntries);
            }
            waitForElementClickable(elmntIcon);
            jsClick(elmntIcon);
            waitForSeconds(3);
            blResult = verifyElement(headerImmunisatoin);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean VerifyMyEntriesCOVIDImmunisationData(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            String currentDate = getCurrentDate("dd MMM yyyy");
            waitForSeconds(5);
            String strRowXpath = StrShareDoctorCOVIDImmunisationsIconLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(currentDate))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(0)));
            // LIVE-OBSERVED (19/12/26 PREPROD run): the COVID record saved ("Saved Successfully" shown) but the My Entries
            // list kept its empty state ("You have no immunisations recorded") until the page was reloaded.
            if (!waitForElementToAppear(driver, By.xpath(strRowXpath), 20)) {
                System.out.println(">>> COVID record not listed in My Entries yet - reloading the page");
                driver.navigate().refresh();
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                By byMyEntries = By.xpath("//label[contains(text(),'My Entries')]");
                if (waitForElementToAppear(driver, byMyEntries, 15)) {
                    jsClick(driver.findElement(byMyEntries));
                    waitForElementDisappear(driver, By.xpath(elmntSpinner));
                }
                if (!waitForElementToAppear(driver, By.xpath(strRowXpath), 30)) {
                    System.out.println(">>> COVID record still not listed in My Entries after reload");
                    takeScreenshot(driver);
                }
            }
            WebElement elmntPrescriptionMyEntiresIconData = waitForElement(By.xpath(strRowXpath));
            System.out.println("elmntPrescriptionMyEntiresIconData ::" + elmntPrescriptionMyEntiresIconData);
            waitForElementClickable(elmntPrescriptionMyEntiresIconData);
            waitForElement(elmntPrescriptionMyEntiresIconData);
            jsClick(elmntPrescriptionMyEntiresIconData);
            for (String str : lstDetails1) {
                waitForSeconds(3);
                WebElement elmntMyEntries = waitForElement(By.xpath(strPrescriptionsMyEntriesInfoDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntMyEntries);
            }
            waitForElementClickable(elmntIcon);
            jsClick(elmntIcon);
            waitForSeconds(3);
            blResult = verifyElement(headerImmunisatoin);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean VerifyMobilePrescriptionsMyEntriesDataIcon(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            waitForSeconds(3);
            if (verifyElement(elmntMobileMyEntries)){
                waitForElement(elmntMobileMyEntries);
                jsClick(elmntMobileMyEntries);
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            String strdatePattern = "dd MMM yyyy";
            String strdate = TestDataUtil.getValue("TODAY");
            String currentDate = DateUtil.getDate(strdate, strdatePattern);
            WebElement elmntMobilePrescriptionMyEntiresData = waitForElement(By.xpath(strMobilePrescriptionsMyEntitesIconLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0).concat(strExecutionID)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(currentDate))));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);
            System.out.println("elmntMobilePrescriptionMyEntiresData"+elmntMobilePrescriptionMyEntiresData);
            waitForElement(elmntMobilePrescriptionMyEntiresData);
            jsClick(elmntMobilePrescriptionMyEntiresData);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));

            for (String str : lstDetails1) {
                WebElement elmntMyEntries = waitForElement(By.xpath(strMobilePrescriptionsMyEntriesInfoDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntMyEntries);
            }
            waitForElementClickable(elmntMobileIcon);
            jsClick(elmntMobileIcon);
            waitForSeconds(3);
            blResult = verifyElement(elmntMobileMMHlogo);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean VerifyMobileCovidImmusationMyEntriesDataIcon(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            System.out.println(">>>>lstDetails: " + lstDetails);
            System.out.println(">>>>lstDetails1: " + lstDetails1);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            String currentDate = getCurrentDate("dd MMM yyyy");
            WebElement elmntMobilePrescriptionMyEntiresData = waitForElement(By.xpath(strMobilePrescriptionsMyEntitesIconLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(currentDate))));
            waitForElement(elmntMobilePrescriptionMyEntiresData);
            jsClick(elmntMobilePrescriptionMyEntiresData);
            for (String str : lstDetails1) {
                WebElement elmntMyEntries = waitForElement(By.xpath(strMobilePrescriptionsMyEntriesInfoDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntMyEntries);
            }
            waitForElementClickable(elmntMobileIcon);
            jsClick(elmntMobileIcon);
            blResult = verifyElement(elmntMobileMMHlogo);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean VerifyMyEntriesClassificationData(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            String currentDate = getCurrentDate("dd MMM yyyy");
            waitForSeconds(5);
            WebElement elmntPrescriptionMyEntiresIconData = waitForElement(By.xpath(StrDoctorImmunisationsIconLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(currentDate))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(0).concat(strExecutionID)))));
            System.out.println(elmntPrescriptionMyEntiresIconData);
            waitForSeconds(5);
            waitForElementClickable(elmntPrescriptionMyEntiresIconData);
            click(elmntPrescriptionMyEntiresIconData);
            for (String str : lstDetails1) {
                waitForSeconds(3);
                WebElement elmntMyEntries = waitForElement(By.xpath(strPrescriptionsMyEntriesInfoDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntMyEntries);
            }
            waitForElementClickable(elmntIcon);
            jsClick(elmntIcon);
            waitForSeconds(3);
            blResult = verifyElement(headerConditions);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean VerifyMyEntriesClinicanNotesData(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            waitForSeconds(5);
            WebElement elmntPrescriptionMyEntiresIconData = waitForElement(By.xpath(StrShareDoctorImmunisationsIconLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0).concat(strExecutionID)))));
            System.out.println(elmntPrescriptionMyEntiresIconData);
            waitForSeconds(5);
            waitForElementClickable(elmntPrescriptionMyEntiresIconData);
            click(elmntPrescriptionMyEntiresIconData);
            for (String str : lstDetails1) {
                waitForSeconds(3);
                WebElement elmntMyEntries = waitForElement(By.xpath(strPrescriptionsMyEntriesInfoDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntMyEntries);
            }
            waitForElementClickable(elmntIcon);
            jsClick(elmntIcon);
            waitForSeconds(3);
            blResult = verifyElement(headerClinicanNotes);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean VerifyMyEntriesPrescriptionsData(List<String> lstDetails, List<String> lstDetails1) {

        boolean blResult = false;
        try {
            System.out.println(">>>>>>>>>>>>>>>>>>>>>>>" + lstDetails);
            waitForSeconds(5);
            WebElement elmntPrescriptionMyEntiresIconData = waitForElement(By.xpath(strTestingPrescriptionsMyEntitesIconLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0).concat(strExecutionID)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(1)))));
            System.out.println(elmntPrescriptionMyEntiresIconData);
            waitForSeconds(5);
            waitForElement(elmntPrescriptionMyEntiresIconData);
            jsClick(elmntPrescriptionMyEntiresIconData);
            for (String str : lstDetails1) {
                waitForSeconds(2);
                WebElement elmntMyEntries = waitForElement(By.xpath(strPrescriptionsMyEntriesInfoDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntMyEntries);
            }
            waitForSeconds(5);
            waitForElementClickable(elmntIcon);
            jsClick(elmntIcon);
            waitForSeconds(5);
            blResult = verifyElement(headerPrescriptions);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean VerifyMyEntriesAllergiesData(List<String> lstDetails, List<String> lstDetails1) {

        boolean blResult = false;
        try {
            String currentDate = getCurrentDate("dd MMM yyyy");
            System.out.println(">>>>>>>>>>>>>>>>>>>>>>>" + lstDetails);
            waitForSeconds(5);
            WebElement elmntPrescriptionMyEntiresIconData = waitForElement(By.xpath(strAllergiesMyEntitesIconLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(currentDate))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(0).concat(strExecutionID)))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(lstDetails.get(1)))));
            System.out.println(elmntPrescriptionMyEntiresIconData);
            waitForSeconds(5);
            waitForElement(elmntPrescriptionMyEntiresIconData);
            jsClick(elmntPrescriptionMyEntiresIconData);
            for (String str : lstDetails1) {
                waitForSeconds(3);
                WebElement elmntMyEntries = waitForElement(By.xpath(strPrescriptionsMyEntriesInfoDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntMyEntries);
            }
            waitForElementClickable(elmntIcon);
            jsClick(elmntIcon);
            waitForSeconds(3);
            blResult = verifyElement(headerAllergies);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean verifyAllergiesMyEntries(List<String> AllergiesMyEntitiesNotesDetails) {
        boolean isVerifed = false;
        System.out.println("Data Value1::>>" + TestDataUtil.getValue(AllergiesMyEntitiesNotesDetails.get(0)
                + "  Data Value2::>>" + TestDataUtil.getValue(AllergiesMyEntitiesNotesDetails.get(1)
                + "  Data Value3::>>" + TestDataUtil.getValue(AllergiesMyEntitiesNotesDetails.get(2)))));
        WebElement elmntMyEntiresReport = waitForElement(By.xpath(strAllergiesMyEntitesIconLocator
                .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(AllergiesMyEntitiesNotesDetails.get(0)))
                .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(AllergiesMyEntitiesNotesDetails.get(1)))
                .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(AllergiesMyEntitiesNotesDetails.get(2)))));
        waitForElement(elmntMyEntiresReport);
        isVerifed = verifyElement(elmntMyEntiresReport);
        return isVerifed;
    }

    public boolean verifyImmunisationsMyEntries(List<String> ImmunisationsMyEntitiesNotesDetails) {
        boolean isVerifed = false;
        System.out.println("Data Value1::>>" + TestDataUtil.getValue(ImmunisationsMyEntitiesNotesDetails.get(0)
                + "  Data Value2::>>" + TestDataUtil.getValue(ImmunisationsMyEntitiesNotesDetails.get(1))));
        WebElement elmntMyEntiresReport = waitForElement(By.xpath(strImmunisationsMyEntitesIconLocator
                .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(ImmunisationsMyEntitiesNotesDetails.get(0)))
                .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(ImmunisationsMyEntitiesNotesDetails.get(1)))));
        waitForElement(elmntMyEntiresReport);
        isVerifed = verifyElement(elmntMyEntiresReport);
        return isVerifed;
    }

    public boolean verifyClassificationsMyEntitiesNotesDetails(List<String> ClassificationsMyEntitiesNotesDetails) {
        boolean isVerifed = false;
        System.out.println("Data Value1::>>" + TestDataUtil.getValue(ClassificationsMyEntitiesNotesDetails.get(0)
                + "  Data Value2::>>" + TestDataUtil.getValue(ClassificationsMyEntitiesNotesDetails.get(1))));
        WebElement elmntMyEntiresReport = waitForElement(By.xpath(strClassificationsMyEntitesIconLocator
                .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(ClassificationsMyEntitiesNotesDetails.get(0)))
                .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(ClassificationsMyEntitiesNotesDetails.get(1)))));
        waitForElement(elmntMyEntiresReport);
        isVerifed = verifyElement(elmntMyEntiresReport);
        return isVerifed;
    }

    public void enterVistedName(String strVisitedName) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            PrescriptionsMedicationName = strVisitedName.concat(strExecutionID);
            waitForElement(elmntVisitedName);
            enterValue(elmntVisitedName, PrescriptionsMedicationName);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            PrescriptionsMedicationName = strVisitedName.concat(strExecutionID);
            waitForElement(elmntMobileVisitedName);
            enterValue(elmntMobileVisitedName, PrescriptionsMedicationName);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            PrescriptionsMedicationName = strVisitedName.concat(strExecutionID);
            waitForElement(elmntMobileVisitedName);
            enterValue(elmntMobileVisitedName, PrescriptionsMedicationName);
        }
    }

    public void enterImmunisationVaccineName(String strVisitedName) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForElementToAppear(driver, By.xpath(elmntSpinner));
            PrescriptionsMedicationName = strVisitedName.concat(strExecutionID);
            waitForElement(elmntImmunisationVaccineName);
            enterValue(elmntImmunisationVaccineName, PrescriptionsMedicationName);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            PrescriptionsMedicationName = strVisitedName.concat(strExecutionID);
            waitForElement(elmntMobileImmunisationVaccineName);
            enterValue(elmntMobileImmunisationVaccineName, PrescriptionsMedicationName);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            PrescriptionsMedicationName = strVisitedName.concat(strExecutionID);
            waitForElement(elmntMobileImmunisationVaccineName);
            enterValue(elmntMobileImmunisationVaccineName, PrescriptionsMedicationName);
        }
    }

    public void enterCovidImmunisationBatchNo(String strVisitedName) {
        waitForSeconds(5);
        waitForElement(elmntCovidImmunisationBatchNo);
        enterValue(elmntCovidImmunisationBatchNo, strVisitedName);
    }

    public void enterConditionName(String strConditionName) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            PrescriptionsMedicationName = strConditionName.concat(strExecutionID);
            waitForSeconds(2);
            waitForElementClickable(elmntConditionName);
            enterValue(elmntConditionName, PrescriptionsMedicationName);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            PrescriptionsMedicationName = strConditionName.concat(strExecutionID);
            waitForSeconds(2);
            waitForElementClickable(elmntMobileConditionName);
            enterValue(elmntMobileConditionName, PrescriptionsMedicationName);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            PrescriptionsMedicationName = strConditionName.concat(strExecutionID);
            waitForSeconds(2);
            waitForElementClickable(elmntMobileConditionName);
            enterValue(elmntMobileConditionName, PrescriptionsMedicationName);
        }
    }

    public boolean selectMobileClassificationsdropdown(String strFamilyMember) {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElementClickable(elmntMobileclassificationdrop);
            waitForSeconds(2);
            jsClick(elmntMobileclassificationdrop);
            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntAddclassiDrop.replace("<<REPLACEMENT>>", strFamilyMember)));
            jsClick(elmntEntriesFromHealthCentre);

            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public void enterAllergicConditionName(String strConditionName) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            PrescriptionsMedicationName = strConditionName.concat(strExecutionID);
            waitForSeconds(2);
            waitForElementClickable(elmntAllergicName);
            enterValue(elmntAllergicName, PrescriptionsMedicationName);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            PrescriptionsMedicationName = strConditionName.concat(strExecutionID);
            waitForSeconds(2);
            waitForElementClickable(elmntMobileAllergicName);
            enterValue(elmntMobileAllergicName, PrescriptionsMedicationName);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            PrescriptionsMedicationName = strConditionName.concat(strExecutionID);
            waitForSeconds(2);
            waitForElementClickable(elmntMobileAllergicName);
            enterValue(elmntMobileAllergicName, PrescriptionsMedicationName);
        }
    }

    public boolean selectMobileAllergicdropdown(String strFamilyMember) {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElementClickable(elmntMobileAllergicdrop);
            jsClick(elmntMobileAllergicdrop);
            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntAddAllergicDrop.replace("<<REPLACEMENT>>", strFamilyMember)));
            jsClick(elmntEntriesFromHealthCentre);

            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public void enterPrescriptionsMedicationName(String strConditionName) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            PrescriptionsMedicationName = strConditionName.concat(strExecutionID);
            waitForSeconds(2);
            waitForElementClickable(elmntPrescriptionsMedicationName);
            enterValue(elmntPrescriptionsMedicationName, PrescriptionsMedicationName);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            PrescriptionsMedicationName = strConditionName.concat(strExecutionID);
            waitForSeconds(2);
            waitForElementClickable(elmntMobilePrescriptionsMedicationName);
            enterValue(elmntMobilePrescriptionsMedicationName, PrescriptionsMedicationName);

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            PrescriptionsMedicationName = strConditionName.concat(strExecutionID);
            waitForSeconds(2);
            waitForElementClickable(elmntMobilePrescriptionsMedicationName);
            enterValue(elmntMobilePrescriptionsMedicationName, PrescriptionsMedicationName);

        }
    }

    public void enterPrescriptionsDose(String strDoseName) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            System.out.println("enterelement::::" + strDoseName);
            waitForSeconds(2);
            waitForElement(elmntPrescriptionsDose);
            enterValue(elmntPrescriptionsDose, strDoseName);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForSeconds(2);
            waitForElement(elmntMobilePrescriptionsDose);
            enterValue(elmntMobilePrescriptionsDose, strDoseName);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForSeconds(2);
            waitForElement(elmntMobilePrescriptionsDose);
            enterValue(elmntMobilePrescriptionsDose, strDoseName);
        }
    }

    public void enterVisitedLocation(String strVisitedLocation) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            System.out.println("enterelement::::" + strVisitedLocation);
            waitForSeconds(5);
            waitForElement(elmntVisitedLocation);
            enterValue(elmntVisitedLocation, strVisitedLocation);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            System.out.println("enterelement::::" + strVisitedLocation);
            waitForSeconds(5);
            waitForElement(elmntMobileVisitedLocation);
            enterValue(elmntMobileVisitedLocation, strVisitedLocation);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            System.out.println("enterelement::::" + strVisitedLocation);
            waitForSeconds(5);
            waitForElement(elmntMobileVisitedLocation);
            enterValue(elmntMobileVisitedLocation, strVisitedLocation);
        }
    }

    public boolean selectFrequency(String strFamilyMember) {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElementClickable(elmntPrescriptiondrop);
            waitForSeconds(2);
            jsClick(elmntPrescriptiondrop);
            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntAddPrescriptionDrop.replace("<<REPLACEMENT>>", strFamilyMember)));
            jsClick(elmntEntriesFromHealthCentre);

            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectMobileFrequency(String strFamilyMember) {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElementClickable(elmntMobilePrescriptiondrop);
            jsClick(elmntMobilePrescriptiondrop);
            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntAddPrescriptionDrop.replace("<<REPLACEMENT>>", strFamilyMember)));
            jsClick(elmntEntriesFromHealthCentre);

            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectSeverity(String strSeverity) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntAllergicdrop);
            waitForSeconds(2);
            waitForElementClickable(elmntAllergicdrop);
            waitForSeconds(2);
            jsClick(elmntAllergicdrop);
            waitForSeconds(2);
            System.out.println(strSeverity);
            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntAddAllergicDrop.replace("<<REPLACEMENT>>", strSeverity)));
            jsClick(elmntEntriesFromHealthCentre);
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectMobileSeverity(String strSeverity) {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElementClickable(elmntMobileAllergicdrop);
            waitForSeconds(2);
            jsClick(elmntMobileAllergicdrop);
            waitForSeconds(2);
            System.out.println(strSeverity);
            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntAddAllergicDrop.replace("<<REPLACEMENT>>", strSeverity)));
            jsClick(elmntEntriesFromHealthCentre);

            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectStatus(String strSeverity) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            waitForElementClickable(elmntclassificationdrop);
            waitForSeconds(2);
            jsClick(elmntclassificationdrop);
            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntAddclassiDrop.replace("<<REPLACEMENT>>", strSeverity)));
            jsClick(elmntEntriesFromHealthCentre);

            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectMobileStatus(String strSeverity) {
        boolean blResult = false;
        try {
            waitForSeconds(2);
//            waitForElementClickable(elmntMobileclassificationdrop);
            waitForSeconds(2);
            jsClick(elmntMobileclassificationdrop);
            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntAddclassiDrop.replace("<<REPLACEMENT>>", strSeverity)));
            jsClick(elmntEntriesFromHealthCentre);

            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }


    public void enterAdditionalInformation(String strAdditionalInformation) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            waitForElement(elmntImmuAdditionalInformation);
            enterValue(elmntImmuAdditionalInformation, strAdditionalInformation);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            waitForElement(elmntMobileImmuAdditionalInformation);
            enterValue(elmntMobileImmuAdditionalInformation, strAdditionalInformation);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            waitForElement(elmntMobileImmuAdditionalInformation);
            enterValue(elmntMobileImmuAdditionalInformation, strAdditionalInformation);
        }
    }

    public void enterCovidClinicalSite(String strAdditionalInformation) {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForSeconds(3);
        jsScrollIntoView(elmntCovidClinicalSite);
        waitForElement(elmntCovidClinicalSite);
        enterValue(elmntCovidClinicalSite, strAdditionalInformation);
    }

    public void enterClinicianNotesAdditionalInformation(String strAdditionalInformation) {


        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForElement(elmntClinicianNotesAdditionalInformation);
            enterValue(elmntClinicianNotesAdditionalInformation, strAdditionalInformation);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForElement(elmntMobileClinicianNotesAdditionalInformation);
            enterValue(elmntMobileClinicianNotesAdditionalInformation, strAdditionalInformation);

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForElement(elmntMobileClinicianNotesAdditionalInformation);
            enterValue(elmntMobileClinicianNotesAdditionalInformation, strAdditionalInformation);

        }
    }


    public void enterClassiAdditionalInformation(String strAdditionalInformation) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            System.out.println(strAdditionalInformation);
            jsScrollIntoView(elmntClassiAdditionalInformation);
            waitForElement(elmntClassiAdditionalInformation);
            enterValue(elmntClassiAdditionalInformation, strAdditionalInformation);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            System.out.println(strAdditionalInformation);
            jsScrollIntoView(elmntMobileClassiAdditionalInformation);
            waitForElement(elmntMobileClassiAdditionalInformation);
            enterValue(elmntMobileClassiAdditionalInformation, strAdditionalInformation);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            System.out.println(strAdditionalInformation);
            jsScrollIntoView(elmntMobileClassiAdditionalInformation);
            waitForElement(elmntMobileClassiAdditionalInformation);
            enterValue(elmntMobileClassiAdditionalInformation, strAdditionalInformation);
        }
    }

    public void enterAllergiesAdditionalInformation(String strAdditionalInformation) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            jsScrollIntoView(elmntAllergiesAdditionalInformation);
            waitForElement(elmntAllergiesAdditionalInformation);
            enterValue(elmntAllergiesAdditionalInformation, strAdditionalInformation);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            jsScrollIntoView(elmntMobileAllergiesAdditionalInformation);
            waitForElement(elmntMobileAllergiesAdditionalInformation);
            enterValue(elmntMobileAllergiesAdditionalInformation, strAdditionalInformation);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            jsScrollIntoView(elmntMobileAllergiesAdditionalInformation);
            waitForElement(elmntMobileAllergiesAdditionalInformation);
            enterValue(elmntMobileAllergiesAdditionalInformation, strAdditionalInformation);
        }
    }

    public void enterPrescriptionAdditionalInformation(String strAdditionalInformation) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            jsScrollIntoView(elmntPrescriptionAdditionalInformation);
            waitForElement(elmntPrescriptionAdditionalInformation);
            enterValue(elmntPrescriptionAdditionalInformation, strAdditionalInformation);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            jsScrollIntoView(elmntMobilePrescriptionAdditionalInformation);
            waitForElement(elmntMobilePrescriptionAdditionalInformation);
            enterValue(elmntMobilePrescriptionAdditionalInformation, strAdditionalInformation);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            jsScrollIntoView(elmntMobilePrescriptionAdditionalInformation);
            waitForElement(elmntMobilePrescriptionAdditionalInformation);
            enterValue(elmntMobilePrescriptionAdditionalInformation, strAdditionalInformation);
        }
    }

    public void enterVisitedDate() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForElement(elmntVisitedDate);
            click(elmntVisitedDate);
            String strDateFormat = "d";
            String strDay = "TODAY";
            String strDate = DateUtil.getDate(strDay, strDateFormat);
            System.out.println("Current Day:: >>" + strDate);
            WebElement elmntDayAfterDate = waitForElement(By.xpath(strDayAfterDate.replace("<<REPLACEMENT>>", strDate)));
            jsClick(elmntDayAfterDate);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForElement(elmntMobileVisitedDate);
            click(elmntMobileVisitedDate);
            String strDateFormat = "d";
            String strDay = "TODAY";
            String strDate = DateUtil.getDate(strDay, strDateFormat);
            System.out.println("TOADY date is::>>" + strDate);
            WebElement elmntDayAfterDate = waitForElement(By.xpath(strDayAfterDate.replace("<<REPLACEMENT>>", strDate)));
            click(elmntDayAfterDate);

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForElement(elmntMobileVisitedDate);
            click(elmntMobileVisitedDate);
            String strDateFormat = "d";
            String strDay = "TODAY";
            String strDate = DateUtil.getDate(strDay, strDateFormat);
            System.out.println("TOADY date is::>>" + strDate);
            WebElement elmntDayAfterDate = waitForElement(By.xpath(strDayAfterDate.replace("<<REPLACEMENT>>", strDate)));
            click(elmntDayAfterDate);

        }

    }

    public void enterImmunisationDateGiven() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForElement(elmntImmunisationDate);
            click(elmntImmunisationDate);
            String strDateFormat = "d";
            String strDay = "TODAY";
            String strDate = DateUtil.getDate(strDay, strDateFormat);
            System.out.println("Current Day:: >>" + strDate);
            WebElement elmntDayAfterDate = waitForElement(By.xpath(strDayAfterDate.replace("<<REPLACEMENT>>", strDate)));
            jsClick(elmntDayAfterDate);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForElement(elmntMobileImmunisationDate);
            click(elmntMobileImmunisationDate);
            String strDateFormat = "d";
            String strDay = "TOADY";
            String strDate = DateUtil.getDate(strDay, strDateFormat);
            System.out.println("TOADY date is::>>" + strDate);
            WebElement elmntDayAfterDate = waitForElement(By.xpath(strDayAfterDate.replace("<<REPLACEMENT>>", strDate)));
            jsClick(elmntDayAfterDate);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForElement(elmntMobileImmunisationDate);
            click(elmntMobileImmunisationDate);
            String strDateFormat = "d";
            String strDay = "TOADY";
            String strDate = DateUtil.getDate(strDay, strDateFormat);
            System.out.println("TOADY date is::>>" + strDate);
            WebElement elmntDayAfterDate = waitForElement(By.xpath(strDayAfterDate.replace("<<REPLACEMENT>>", strDate)));
            jsClick(elmntDayAfterDate);
        }

    }

    public void enterCovidImmunisationDateGiven() {
        waitForElement(elmntCovidImmunisationDate);
        click(elmntCovidImmunisationDate);
        String strDateFormat = "d";
        String strDay = "TODAY";
        String strDate = DateUtil.getDate(strDay, strDateFormat);
        System.out.println("Current Day>>" + strDate);
        WebElement elmntDayAfterDate = waitForElement(By.xpath(strDayAfterDate.replace("<<REPLACEMENT>>", strDate)));
        jsClick(elmntDayAfterDate);
    }

    public void enterStartDate() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForElement(elmntStartDate);
            click(elmntStartDate);
            String strDateFormat = "d";
            String strDay = "TODAY";
            String strDate = DateUtil.getDate(strDay, strDateFormat);
            System.out.println("Current Day ::>>" + strDate);
            WebElement elmntDayAfterDate = waitForElement(By.xpath(strDayAfterDate.replace("<<REPLACEMENT>>", strDate)));
            jsClick(elmntDayAfterDate);
        }

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForElement(elmntMobileStartDate);
            click(elmntMobileStartDate);
            String strDateFormat = "d";
            String strDay = "TOADY";
            String strDate = DateUtil.getDate(strDay, strDateFormat);
            System.out.println("TOADY date is::>>" + strDate);
            WebElement elmntDayAfterDate = waitForElement(By.xpath(strDayAfterDate.replace("<<REPLACEMENT>>", strDate)));
            click(elmntDayAfterDate);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForElement(elmntMobileStartDate);
            jsClick(elmntMobileStartDate);
            String strDateFormat = "d";
            String strDay = "TOADY";
            String strDate = DateUtil.getDate(strDay, strDateFormat);
            System.out.println("TOADY date is::>>" + strDate);
            WebElement elmntDayAfterDate = waitForElement(By.xpath(strDayAfterDate.replace("<<REPLACEMENT>>", strDate)));
            jsClick(elmntDayAfterDate);
        }

    }

    public void enterAllergiesStartDate() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForElement(elmntAllergiesStartDate);
            click(elmntAllergiesStartDate);
            String strDateFormat = "d";
            String strDay = "TODAY";
            String strDate = DateUtil.getDate(strDay, strDateFormat);
            System.out.println("Current Day::>>" + strDate);
            WebElement elmntDayAfterDate = waitForElement(By.xpath(strDayAfterDate.replace("<<REPLACEMENT>>", strDate)));
            jsClick(elmntDayAfterDate);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {

            waitForElement(elmntMobileAllergiesStartDate);
            click(elmntMobileAllergiesStartDate);
            String strDateFormat = "d";
            String strDay = "TODAY";
            String strDate = DateUtil.getDate(strDay, strDateFormat);
            System.out.println("TOADY date is::>>" + strDate);
            WebElement elmntDayAfterDate = waitForElement(By.xpath(strDayAfterDate.replace("<<REPLACEMENT>>", strDate)));
            click(elmntDayAfterDate);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {

            waitForElement(elmntMobileAllergiesStartDate);
            jsClick(elmntMobileAllergiesStartDate);
            String strDateFormat = "d";
            String strDay = "TODAY";
            String strDate = DateUtil.getDate(strDay, strDateFormat);
            System.out.println("TOADY date is::>>" + strDate);
            WebElement elmntDayAfterDate = waitForElement(By.xpath(strDayAfterDate.replace("<<REPLACEMENT>>", strDate)));
            jsClick(elmntDayAfterDate);
        }
    }

    public void enterPrescriptionDateTaken() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForElement(elmntPrescriptionDateToken);
            click(elmntPrescriptionDateToken);
            String strDateFormat = "d";
            String strDay = "TODAY";
            String strDate = DateUtil.getDate(strDay, strDateFormat);
            System.out.println("Current Day ::>>" + strDate);
            WebElement elmntDayAfterDate = waitForElement(By.xpath(strDayAfterDate.replace("<<REPLACEMENT>>", strDate)));
            jsClick(elmntDayAfterDate);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForElement(elmntMobilePrescriptionDateToken);
            click(elmntMobilePrescriptionDateToken);
            String strDateFormat = "d";
            String strDay = "TODAY";
            String strDate = DateUtil.getDate(strDay, strDateFormat);
            System.out.println("TOADY date is::>>" + strDate);
            WebElement elmntDayAfterDate = waitForElement(By.xpath(strDayAfterDate.replace("<<REPLACEMENT>>", strDate)));
            click(elmntDayAfterDate);

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForElement(elmntMobilePrescriptionDateToken);
            click(elmntMobilePrescriptionDateToken);
            String strDateFormat = "d";
            String strDay = "TODAY";
            String strDate = DateUtil.getDate(strDay, strDateFormat);
            System.out.println("TOADY date is::>>" + strDate);
            WebElement elmntDayAfterDate = waitForElement(By.xpath(strDayAfterDate.replace("<<REPLACEMENT>>", strDate)));
            click(elmntDayAfterDate);

        }
    }

    public boolean selectMobileHowManydropdown(String strFamilyMember) {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElementClickable(elmntMobileHowmanydrop);
            waitForSeconds(2);
            jsClick(elmntMobileHowmanydrop);
            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntMobilePrescriptionHowmanyDrop.replace("<<REPLACEMENT>>", strFamilyMember)));
            jsClick(elmntEntriesFromHealthCentre);

            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public void enterAllergiesEndDate() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForElement(elmntAllergiesEndDate);
            jsClick(elmntAllergiesEndDate);
            String strDateFormat = "d";
            String strDay = "TODAY";
            String strDate = DateUtil.getDate(strDay, strDateFormat);
            System.out.println("Current Day::>>" + strDate);
            WebElement elmntDayAfterDate = waitForElement(By.xpath(strDayAfterDate.replace("<<REPLACEMENT>>", strDate)));
            jsClick(elmntDayAfterDate);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForElement(elmntMobileAllergiesEndDate);
            click(elmntMobileAllergiesEndDate);
            String strDateFormat = "d";
            String strDay = "TOADY";
            String strDate = DateUtil.getDate(strDay, strDateFormat);
            System.out.println("TOADY date is::>>" + strDate);
            WebElement elmntDayAfterDate = waitForElement(By.xpath(strDayAfterDate.replace("<<REPLACEMENT>>", strDate)));
            click(elmntDayAfterDate);

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForElement(elmntMobileAllergiesEndDate);
            jsClick(elmntMobileAllergiesEndDate);
            String strDateFormat = "d";
            String strDay = "TOADY";
            String strDate = DateUtil.getDate(strDay, strDateFormat);
            System.out.println("TOADY date is::>>" + strDate);
            WebElement elmntDayAfterDate = waitForElement(By.xpath(strDayAfterDate.replace("<<REPLACEMENT>>", strDate)));
            jsClick(elmntDayAfterDate);

        }
    }

    public boolean selectMobileAllergicdropdown1(String strFamilyMember) {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElementClickable(elmntMobileAllergicdrop1);
            waitForSeconds(2);
            jsClick(elmntMobileAllergicdrop1);
            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntAllergicDrop1.replace("<<REPLACEMENT>>", strFamilyMember)));
            jsClick(elmntEntriesFromHealthCentre);

            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }


    public void enterPrescriptionEndDate() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForElement(elmntPrescriptionEndDate);
            click(elmntPrescriptionEndDate);
            String strDateFormat = "d";
            String strDay = "TODAY";
            String strDate = DateUtil.getDate(strDay, strDateFormat);
            System.out.println("Current Day::>>" + strDate);
            WebElement elmntDayAfterDate = waitForElement(By.xpath(strDayAfterDate.replace("<<REPLACEMENT>>", strDate)));
            jsClick(elmntDayAfterDate);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForElement(elmntMobilePrescriptionEndDate);
            click(elmntMobilePrescriptionEndDate);
            String strDateFormat = "d";
            String strDay = "TOADY";
            String strDate = DateUtil.getDate(strDay, strDateFormat);
            System.out.println("TOADY date is::>>" + strDate);
            WebElement elmntDayAfterDate = waitForElement(By.xpath(strDayAfterDate.replace("<<REPLACEMENT>>", strDate)));
            click(elmntDayAfterDate);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForElement(elmntMobilePrescriptionEndDate);
            jsClick(elmntMobilePrescriptionEndDate);
            String strDateFormat = "d";
            String strDay = "TOADY";
            String strDate = DateUtil.getDate(strDay, strDateFormat);
            System.out.println("TOADY date is::>>" + strDate);
            WebElement elmntDayAfterDate = waitForElement(By.xpath(strDayAfterDate.replace("<<REPLACEMENT>>", strDate)));
            jsClick(elmntDayAfterDate);
        }
    }

    public boolean selectMobilePrescriptiondropdown(String strFamilyMember) {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            jsScrollIntoView(elmntMobilePrescriptiondrop);
            waitForElementClickable(elmntMobilePrescriptiondrop);
            waitForSeconds(2);
            jsClick(elmntMobilePrescriptiondrop);
            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntAddPrescriptionDrop.replace("<<REPLACEMENT>>", strFamilyMember)));
            mouseClick(elmntEntriesFromHealthCentre);

            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectMobilePrescriptiondropdown1(String strFamilyMember) {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElementClickable(elmntMobilePrescriptiondrop1);
            waitForSeconds(2);
            jsClick(elmntMobilePrescriptiondrop1);
            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntAddPrescriptionDrop1.replace("<<REPLACEMENT>>", strFamilyMember)));
            jsClick(elmntEntriesFromHealthCentre);

            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public void enterEndDate() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForElementClickable(elmntEndDate);
            jsClick(elmntEndDate);

            String strDateFormat = "d";
            String strDay = "TODAY";
            String strDate = DateUtil.getDate(strDay, strDateFormat);
            System.out.println("Current Day::>>" + strDate);
            WebElement elmntDayAfterDate = waitForElement(By.xpath(strDayAfterDate.replace("<<REPLACEMENT>>", strDate)));
            click(elmntDayAfterDate);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForElementClickable(elmntMobileEndDate);
            jsClick(elmntMobileEndDate);
            String strDateFormat = "d";
            String strDay = "TOADY";
            String strDate = DateUtil.getDate(strDay, strDateFormat);
            System.out.println("TOADY date is::>>" + strDate);
            WebElement elmntDayAfterDate = waitForElement(By.xpath(strDayAfterDate.replace("<<REPLACEMENT>>", strDate)));
            click(elmntDayAfterDate);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForElementClickable(elmntMobileEndDate);
            jsClick(elmntMobileEndDate);
            String strDateFormat = "d";
            String strDay = "TOADY";
            String strDate = DateUtil.getDate(strDay, strDateFormat);
            System.out.println("TOADY date is::>>" + strDate);
            WebElement elmntDayAfterDate = waitForElement(By.xpath(strDayAfterDate.replace("<<REPLACEMENT>>", strDate)));
            jsClick(elmntDayAfterDate);
        }

    }

    public void clickAddRecord() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementToAppear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);
            waitForElementClickable(btnAddRecord);
            jsClick(btnAddRecord);
            waitForSeconds(3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementClickable(btnMobileAddRecord);
            jsClick(btnMobileAddRecord);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementClickable(btnMobileAddRecord);
            jsClick(btnMobileAddRecord);
        }
    }

    public void clickImmunisationAddRecord() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);
            waitForElementClickable(btnAddRecord);
            jsClick(btnAddRecord);

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementClickable(btnMobileImmunisationAddRecord);
            jsClick(btnMobileImmunisationAddRecord);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementClickable(btnMobileImmunisationAddRecord);
            jsClick(btnMobileImmunisationAddRecord);
        }
    }

    public void clickCovidAddRecord() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            refreshPage();
//            waitForSeconds(3);
            waitForElementClickable(btnCovidAddRecord);
            jsClick(btnCovidAddRecord);

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {

//            waitForSeconds(3);
            waitForElementClickable(btnMobileCovidAddRecord);
            jsClick(btnMobileCovidAddRecord);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {

            waitForSeconds(3);
            waitForElementClickable(btnMobileCovidAddRecord);
            jsClick(btnMobileCovidAddRecord);
        }
    }

    public boolean selectMobileCovidImmunisationsdropdown(String strFamilyMember) {
        boolean blResult = false;
        try {
//            waitForSeconds(2);
            waitForElement(elmntCovidImmunisationsdrop);
            waitForElementClickable(elmntCovidImmunisationsdrop);
//            waitForSeconds(2);
            jsClick(elmntCovidImmunisationsdrop);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntMobileCovidImmunisationsDrop.replace("<<REPLACEMENT>>", strFamilyMember)));
            System.out.println(">>>>>>>" + elmntEntriesFromHealthCentre);
            waitForElement(elmntEntriesFromHealthCentre);
            jsClick(elmntEntriesFromHealthCentre);
            blResult = verifyElement(elmntCovidImmunisationsdrop);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public void clickCovidSave() {
        waitForSeconds(3);
        waitForElementClickable(btnCovidSave);
        jsClick(btnCovidSave);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        By bySaved = By.xpath("//p[contains(text(),'COVID Immunisation Details Saved Successfully.')]");
        if (!waitForElementToAppear(driver, bySaved, 15)) {
            // LIVE-OBSERVED (19/12/26 PREPROD run): the dialog was not saved and nothing reported it - the next step
            // found an empty My Entries list. Log the form errors, fill any empty required dropdown / the
            // confirmation checkbox, and save once more.
            for (WebElement err : driver.findElements(By.xpath("//mat-dialog-container//mat-error"))) {
                if (err.isDisplayed()) System.out.println(">>> COVID immunisation form error :: " + err.getText().trim());
            }
            if (!driver.findElements(By.xpath("//mat-dialog-container")).isEmpty()) {
                for (WebElement sel : driver.findElements(By.xpath("//mat-dialog-container//mat-select[contains(@class,'mat-mdc-select-empty') or contains(@class,'mat-select-empty')]"))) {
                    try {
                        jsClick(sel);
                        waitForSeconds(1);
                        List<WebElement> opts = driver.findElements(By.xpath("//mat-option"));
                        if (!opts.isEmpty()) {
                            System.out.println(">>> COVID immunisation: empty dropdown - choosing '" + opts.get(0).getText().trim() + "'");
                            jsClick(opts.get(0));
                            waitForSeconds(1);
                        }
                    } catch (Exception ignored) {
                    }
                }
                for (WebElement cb : driver.findElements(By.xpath("//mat-dialog-container//mat-checkbox[@formcontrolname='isconf']//input"))) {
                    if (!cb.isSelected()) {
                        System.out.println(">>> COVID immunisation: ticking the confirmation checkbox");
                        jsClick(cb);
                    }
                }
                List<WebElement> save = driver.findElements(By.xpath("//mat-dialog-actions//span[text()='Save']"));
                if (!save.isEmpty()) {
                    jsClick(save.get(0));
                    waitForElementDisappear(driver, By.xpath(elmntSpinner));
                }
            }
            if (!waitForElementToAppear(driver, bySaved, 15)) {
                takeScreenshot(driver);
                throw new AssertionError("COVID immunisation record was not saved (no success message)");
            }
        }
        System.out.println(">>> COVID immunisation saved");
        waitForElementDisappear(driver, By.xpath(elmntSpinner));

    }

    public void clickCovidDose() {
        waitForSeconds(3);
        waitForElementClickable(btnCovidDose);
        jsClick(btnCovidDose);

    }

    public void clickDose() {
        waitForSeconds(3);
        waitForElementClickable(btnDose);
        jsClick(btnDose);

    }

    public void clickCheckBox() {
        waitForSeconds(3);
        verifyElement(elmntCheckBox);
    }


    public void clickMobileCheckBox() {
        waitForSeconds(3);
        verifyElement(elmntMobileCheckBox);
    }

    public void clickConditionCheckBox() {
        waitForSeconds(3);
        verifyElement(elmntConditionCheckBox);
    }

    public void clickMobileConditionCheckBox() {
        waitForSeconds(3);
        verifyElement(elmntMobileConditionCheckBox);
    }

    public boolean clickAllergiesCheckBox() {
        waitForSeconds(3);
        return verifyElement(elmntAllergiesCheckBox);
    }

    public boolean clickMobileAllergiesCheckBox() {
        waitForSeconds(3);
        return verifyElement(elmntMobileAllergiesCheckBox);
    }

    public boolean clickPrescriptionCheckBox() {
        waitForSeconds(3);
        return verifyElement(elmntPrescriptionCheckBox);
    }

    public boolean clickMobilePrescriptionCheckBox() {
        waitForSeconds(3);
        return verifyElement(elmntMobilePrescriptionCheckBox);
    }

    public void clickImmuCheckBox() {
        waitForSeconds(3);
        verifyElement(elmtImmunisationsiCheckBox);
    }

    public void clickMobileImmuCheckBox() {
        waitForSeconds(3);
        verifyElement(elmtMobileImmunisationsiCheckBox);
    }

    public void clickCovidCheckBox() {
        waitForSeconds(3);
        verifyElement(elmtCovidImmunisationsiCheckBox);
    }


    public boolean clickCovidAddFile(String strUploadDocumentName) {
        boolean blResult = false;
        try {
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
//                waitForSeconds(3);
//                click(btnFloorplanUploadMobile);
//                waitForSeconds(4);
//                DesiredCapabilities capabilities = new DesiredCapabilities();
//                capabilities.setCapability("autoGrantPermissions", "true");
//                pushFileToDevice("MMHtest.jpg");
//                AppiumDriver appiumDriver = (AppiumDriver) driver;
//                Set<String> contextNames = appiumDriver.getContextHandles();
//                for (String strContextName : contextNames) {
//                    if (strContextName.contains("NATIVE_APP")) {
//                        appiumDriver.context("NATIVE_APP");
//                        break;
//                    }
//                }
//                capabilities.setCapability("autoGrantPermissions", "true");
//
//                if (System.getProperty("deviceName").equalsIgnoreCase("Poco M2")) {
//                    waitForSeconds(3);
//                    click(WhileUsingTheApp);
//                    waitForSeconds(3);
//                    click(WhileUsingTheApp);
//                    waitForSeconds(3);
//                    click(FileIcon);
//                    waitForSeconds(3);
//                    click(iconHamburger);
//                    waitForSeconds(3);
//                    click(optDownloads);
//                }
//                if (System.getProperty("deviceName").equalsIgnoreCase("Galaxy A13")) {
//                    waitForSeconds(3);
//                    click(WhileUsingTheAppForA13);
//                    waitForSeconds(2);
//                    click(WhileUsingTheAppForA13);
//                    waitForSeconds(2);
//                    click(MediaIcon);
//                }
//                if (System.getProperty("deviceName").equalsIgnoreCase("Galaxy M53")) {
//                    waitForSeconds(3);
//                    click(WhileUsingTheAppForA13);
//                    waitForSeconds(2);
//                    click(WhileUsingTheAppForA13);
//                    waitForSeconds(2);
//                    click(MediaIcon);
//                }
//                if (System.getProperty("deviceName").equalsIgnoreCase("Motorola One Fusion+")) {
//                    waitForSeconds(3);
//                    click(WhileUsingTheAppForA13);
//                    waitForSeconds(2);
//                    click(FileIcon);
//                }
//                waitForSeconds(3);
//                WebElement elmntImage = waitForElement(By.xpath(strTextViewLocator.replace("<<TEXT>>", "MMHtest.jpg")));
//                click(elmntImage);
//                waitForSeconds(3);
//                Set<String> contextNames1 = appiumDriver.getContextHandles();
//                for (String strContextName : contextNames1) {
//                    if (strContextName.contains("CHROMIUM")) {
//                        appiumDriver.context("CHROMIUM");
//                        break;
//                    }
//                }

            }
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
                System.out.println(strUploadDocumentName);
                String strFloorplanDocumentName = strFloorplanFilePath.replace("<<FILENAME>>", strUploadDocumentName);
                System.out.println(strFloorplanDocumentName);
                btnFloorplanUpload.sendKeys(strFloorplanDocumentName);
            }
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
                System.out.println(strUploadDocumentName);
                String strFloorplanDocumentName = strFloorplanFilePath.replace("<<FILENAME>>", strUploadDocumentName);
                System.out.println(strFloorplanDocumentName);
                btnFloorplanUpload.sendKeys(strFloorplanDocumentName);
            }

        } catch (Exception e) {
            e.printStackTrace();

        }
        return blResult;
    }


    public void clickSave() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForElement(elmntSave);
            click(elmntSave);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAddedSuccessfullyPopup);
            verifyElement(elmntAddedSuccessfullyPopup);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForElement(elmntMobileSave);
            click(elmntMobileSave);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAddedSuccessfullyPopup);
            verifyElement(elmntAddedSuccessfullyPopup);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForElement(elmntMobileSave);
            click(elmntMobileSave);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAddedSuccessfullyPopup);
            verifyElement(elmntAddedSuccessfullyPopup);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }
    }

    public void RefreshPage() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForSeconds(3);
            driver.navigate().refresh();
//            waitForSeconds(3);
//            waitForElementClickable(elmntFilterdropPrescriptions);
//            jsClick(elmntFilterdropPrescriptions);
            waitForSeconds(2);
            waitForElement(elmntMyEntriesRadioButton);
            jsClick(elmntMyEntriesRadioButton);
            waitForSeconds(2);
            waitForElement(elmntMyEntriesRadioButton);
            jsClick(elmntMyEntriesRadioButton);

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {

            waitForSeconds(3);
            driver.navigate().refresh();
//            waitForSeconds(3);
//            waitForElementClickable(elmntFilterdropPrescriptions);
//            jsClick(elmntFilterdropPrescriptions);
            waitForSeconds(2);
            waitForElement(elmntMyEntriesRadioButton);
            jsClick(elmntMyEntriesRadioButton);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {

            waitForSeconds(3);
            driver.navigate().refresh();
            waitForSeconds(3);
            waitForElementClickable(elmntFilterdropPrescriptions);
            jsClick(elmntFilterdropPrescriptions);
            waitForSeconds(2);
            waitForElement(elmntFilterdropMyEntries);
            jsClick(elmntFilterdropMyEntries);
        }
    }

    public boolean verifyClinicalNotesAddRecord(List<String> listCreatedRecord) {
        boolean blResult = false;
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {

            WebElement elmntClassificationMyEntiresRecord = waitForElement(By.xpath(getStrClassificationsMyEntitesIconLocatorInfo
                    .replace("<<REPLACEMENT>>", TestDataUtil.getValue(listCreatedRecord.get(0)))));

            waitForElement(elmntClassificationMyEntiresRecord);
            System.out.println("elmntMyEntiresRecord:::>>  " + elmntClassificationMyEntiresRecord.isDisplayed());
            return verifyElement(elmntClassificationMyEntiresRecord);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            WebElement elmntClassificationMyEntiresRecord = waitForElement(By.xpath(getStrMobileClassificationsMyEntitesIconLocatorInfo
                    .replace("<<REPLACEMENT>>", TestDataUtil.getValue(listCreatedRecord.get(0)))));

            waitForElement(elmntClassificationMyEntiresRecord);
            System.out.println("elmntMyEntiresRecord:::>>  " + elmntClassificationMyEntiresRecord.isDisplayed());
            return verifyElement(elmntClassificationMyEntiresRecord);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            WebElement elmntClassificationMyEntiresRecord = waitForElement(By.xpath(getStrMobileClassificationsMyEntitesIconLocatorInfo
                    .replace("<<REPLACEMENT>>", TestDataUtil.getValue(listCreatedRecord.get(0)))));

            waitForElement(elmntClassificationMyEntiresRecord);
            System.out.println("elmntMyEntiresRecord:::>>  " + elmntClassificationMyEntiresRecord.isDisplayed());
            return verifyElement(elmntClassificationMyEntiresRecord);
        }
        return blResult;
    }

    public void clickAllergiesSave() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForElement(elmntAllergiesSave);
            click(elmntAllergiesSave);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAddedSuccessfullyPopup);
            verifyElement(elmntAddedSuccessfullyPopup);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForElement(elmntMobileAllergiesSave);
            click(elmntMobileAllergiesSave);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAddedSuccessfullyPopup);
            verifyElement(elmntAddedSuccessfullyPopup);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForSeconds(3);
            waitForElement(elmntMobileAllergiesSave);
            jsClick(elmntMobileAllergiesSave);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAddedSuccessfullyPopup);
            verifyElement(elmntAddedSuccessfullyPopup);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }
    }

    public void clickImmunisationSave() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForElement(elmntImmuSave);
            click(elmntImmuSave);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAddedSuccessfullyPopup);
            verifyElement(elmntAddedSuccessfullyPopup);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForElement(elmntMobileImmunisationSave);
            click(elmntMobileImmunisationSave);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAddedSuccessfullyPopup);
            verifyElement(elmntAddedSuccessfullyPopup);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForElement(elmntMobileImmunisationSave);
            click(elmntMobileImmunisationSave);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAddedSuccessfullyPopup);
            verifyElement(elmntAddedSuccessfullyPopup);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }
    }

    public void clickPrescriptionSave() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForElement(elmntPrescriptionSave);
            click(elmntPrescriptionSave);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAddedSuccessfullyPopup);
            verifyElement(elmntAddedSuccessfullyPopup);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForElement(elmntMobilePrescriptionSave);
            click(elmntMobilePrescriptionSave);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAddedSuccessfullyPopup);
            verifyElement(elmntAddedSuccessfullyPopup);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForElement(elmntMobilePrescriptionSave);
            click(elmntMobilePrescriptionSave);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAddedSuccessfullyPopup);
            verifyElement(elmntAddedSuccessfullyPopup);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));

        }
    }

    public void clickClassificationsSave() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForElement(elmntClassificationsSave);
            click(elmntClassificationsSave);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAddedSuccessfullyPopup);
            verifyElement(elmntAddedSuccessfullyPopup);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForElement(elmntMobileClassificationsSave);
            click(elmntMobileClassificationsSave);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAddedSuccessfullyPopup);
            verifyElement(elmntAddedSuccessfullyPopup);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForElement(elmntMobileClassificationsSave);
            click(elmntMobileClassificationsSave);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAddedSuccessfullyPopup);
            verifyElement(elmntAddedSuccessfullyPopup);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }

    }

    public boolean verifyHealthRecord(List<String> listCreatedRecord) {
        boolean blResult = false;
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            String strDateFormat = "dd MMM yyyy";
            String strDay = "TODAY";
            String strDate = DateUtil.getDate(strDay, strDateFormat);
            WebElement elmntMyEntiresRecord = waitForElement(By.xpath(strClinicalNotesMyEntitesIconLocator
                    .replace("<<REPLACEMENT1>>", strDate)
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(listCreatedRecord.get(0)))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(listCreatedRecord.get(1)))));
            waitForElement(elmntMyEntiresRecord);
            System.out.println("elmntMyEntiresRecord:::>>  " + elmntMyEntiresRecord.isDisplayed());
            return verifyElement(elmntMyEntiresRecord);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            WebElement elmntClassificationMyEntiresRecord = waitForElement(By.xpath(getStrMobileClassificationsMyEntitesIconLocatorInfo
                    .replace("<<REPLACEMENT>>", TestDataUtil.getValue(listCreatedRecord.get(0)))));

            waitForElement(elmntClassificationMyEntiresRecord);
            System.out.println("elmntMyEntiresRecord:::>>  " + elmntClassificationMyEntiresRecord.isDisplayed());
            return verifyElement(elmntClassificationMyEntiresRecord);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            WebElement elmntClassificationMyEntiresRecord = waitForElement(By.xpath(getStrMobileClassificationsMyEntitesIconLocatorInfo
                    .replace("<<REPLACEMENT>>", TestDataUtil.getValue(listCreatedRecord.get(0)))));

            waitForElement(elmntClassificationMyEntiresRecord);
            System.out.println("elmntMyEntiresRecord:::>>  " + elmntClassificationMyEntiresRecord.isDisplayed());
            return verifyElement(elmntClassificationMyEntiresRecord);
        }
        return blResult;
    }

    public boolean verifyHeader(String strHeader) {
        boolean blResult = false;
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            WebElement elmntActiveHeader = waitForElement(By.xpath(strActiveHeader.replace("<<REPLACEMENT>>", strHeader)));
            jsScrollIntoView(elmntActiveHeader);
            waitForElement(elmntActiveHeader);
            return verifyElement(elmntActiveHeader);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(6);
            WebElement elmntActiveHeader = waitForElement(By.xpath(strMobileActiveHeader.replace("<<REPLACEMENT>>", strHeader)));
            jsScrollIntoView(elmntActiveHeader);
            waitForElement(elmntActiveHeader);
            return verifyElement(elmntActiveHeader);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(6);
            WebElement elmntActiveHeader = waitForElement(By.xpath(strMobileActiveHeader.replace("<<REPLACEMENT>>", strHeader)));
            jsScrollIntoView(elmntActiveHeader);
            waitForElement(elmntActiveHeader);
            return verifyElement(elmntActiveHeader);
        }
        return blResult;

    }

    public boolean verifyPrescriptionsHeader(String strHeader) {
        boolean blResult = false;
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            WebElement elmntActiveHeader = waitForElement(By.xpath(strActiveHeader.replace("<<REPLACEMENT>>", strHeader)));
            jsScrollIntoView(elmntActiveHeader);
            System.out.println(">>>>>>>>>>>>>>" + elmntActiveHeader);
            waitForElement(elmntActiveHeader);
            return verifyElement(elmntActiveHeader);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            WebElement elmntActiveHeader = waitForElement(By.xpath(strMobileActiveHeader.replace("<<REPLACEMENT>>", strHeader)));
            jsScrollIntoView(elmntActiveHeader);
            System.out.println(">>>>>>>>>>>>>>" + elmntActiveHeader);
            waitForElement(elmntActiveHeader);
            return verifyElement(elmntActiveHeader);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            WebElement elmntActiveHeader = waitForElement(By.xpath(strMobileActiveHeader.replace("<<REPLACEMENT>>", strHeader)));
            jsScrollIntoView(elmntActiveHeader);
            System.out.println(">>>>>>>>>>>>>>" + elmntActiveHeader);
            waitForElement(elmntActiveHeader);
            return verifyElement(elmntActiveHeader);
        }
        return blResult;
    }

    public boolean verifyAllergiesHeader(String strHeader) {
        boolean blResult = false;
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            WebElement elmntActiveHeader = waitForElement(By.xpath(strActiveHeader.replace("<<REPLACEMENT>>", strHeader)));
            jsScrollIntoView(elmntActiveHeader);
            waitForElement(elmntActiveHeader);
            return verifyElement(elmntActiveHeader);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            WebElement elmntActiveHeader = waitForElement(By.xpath(strMobileActiveHeader.replace("<<REPLACEMENT>>", strHeader)));
            jsScrollIntoView(elmntActiveHeader);
            waitForElement(elmntActiveHeader);
            return verifyElement(elmntActiveHeader);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            WebElement elmntActiveHeader = waitForElement(By.xpath(strMobileActiveHeader.replace("<<REPLACEMENT>>", strHeader)));
            jsScrollIntoView(elmntActiveHeader);
            waitForElement(elmntActiveHeader);
            return verifyElement(elmntActiveHeader);
        }
        return blResult;
    }

    public boolean verifyClassificationsHeader(String strHeader) {
        boolean blResult = false;
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            WebElement elmntActiveHeader = waitForElement(By.xpath(strActiveHeader.replace("<<REPLACEMENT>>", strHeader)));
            jsScrollIntoView(elmntActiveHeader);
            waitForElement(elmntActiveHeader);
            return verifyElement(elmntActiveHeader);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            WebElement elmntActiveHeader = waitForElement(By.xpath(strMobileActiveHeader.replace("<<REPLACEMENT>>", strHeader)));
            jsScrollIntoView(elmntActiveHeader);
            waitForElement(elmntActiveHeader);
            return verifyElement(elmntActiveHeader);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            WebElement elmntActiveHeader = waitForElement(By.xpath(strMobileActiveHeader.replace("<<REPLACEMENT>>", strHeader)));
            jsScrollIntoView(elmntActiveHeader);
            waitForElement(elmntActiveHeader);
            return verifyElement(elmntActiveHeader);
        }
        return blResult;
    }

    public void clickEditButton(String strCreatedRecord) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            String strMedicationName = strCreatedRecord.concat(strExecutionID);
//          strVisitedName = strCreatedRecord;
            WebElement btnEdit = waitForElement(By.xpath(elmntEdit.replace("<<REPLACEMENT>>", strMedicationName)));
            click(btnEdit);

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
//          strVisitedName = strCreatedRecord;
            String strMedicationName = strCreatedRecord.concat(strExecutionID);
            WebElement btnEdit = waitForElement(By.xpath(elmntMobilePrescriptionsEdit.replace("<<REPLACEMENT>>", strMedicationName)));
            click(btnEdit);
            waitForSeconds(3);
            jsScrollIntoView(btnMobilePrescriptionsEdit);
            jsClick(btnMobilePrescriptionsEdit);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
//          strVisitedName = strCreatedRecord;
            String strMedicationName = strCreatedRecord.concat(strExecutionID);
            WebElement btnEdit = waitForElement(By.xpath(elmntMobilePrescriptionsEdit.replace("<<REPLACEMENT>>", strMedicationName)));
            click(btnEdit);
            waitForSeconds(3);
            jsScrollIntoView(btnMobilePrescriptionsEdit);
            jsClick(btnMobilePrescriptionsEdit);
        }

    }

    public void clickCovidEditButton(String strCreatedRecord) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForSeconds(3);
            strVisitedName = strCreatedRecord;
            WebElement btnEdit = waitForElement(By.xpath(elmntCovidEdit.replace("<<REPLACEMENT>>", strCreatedRecord)));
            waitForElement(btnEdit);
            System.out.println(">>>>>>btnEdit" + btnEdit);
            click(btnEdit);

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForSeconds(3);
            strVisitedName = strCreatedRecord;
            WebElement btnEdit = waitForElement(By.xpath(elmntMobilePrescriptionsEdit.replace("<<REPLACEMENT>>", strCreatedRecord)));
            click(btnEdit);
            waitForSeconds(3);
            jsScrollIntoView(btnMobilePrescriptionsEdit);
            click(btnMobilePrescriptionsEdit);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForSeconds(3);
            strVisitedName = strCreatedRecord;
            WebElement btnEdit = waitForElement(By.xpath(elmntMobilePrescriptionsEdit.replace("<<REPLACEMENT>>", strCreatedRecord)));
            click(btnEdit);
            waitForSeconds(3);
            jsScrollIntoView(btnMobilePrescriptionsEdit);
            click(btnMobilePrescriptionsEdit);
        }

    }

    public void clickPrescriptionsEditButton(String strCreatedRecord) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            String strMedicationName = strCreatedRecord.concat(strExecutionID);
//        strVisitedName = strCreatedRecord;
            System.out.println("strCreatedRecord<<<<<<<<<<   " + strMedicationName);
            WebElement btnEdit = waitForElement(By.xpath(elmntPrescriptionsEdit.replace("<<REPLACEMENT>>", strMedicationName)));
            click(btnEdit);
            waitForSeconds(2);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            String strMedicationName = strCreatedRecord.concat(strExecutionID);
            WebElement btnEdit = waitForElement(By.xpath(elmntMobilePrescriptionsEdit.replace("<<REPLACEMENT>>", strMedicationName)));
            click(btnEdit);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);
            jsScrollIntoView(btnMobilePrescriptionsEdit);
            waitForElementClickable(btnMobilePrescriptionsEdit);
            jsClick(btnMobilePrescriptionsEdit);

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            String strMedicationName = strCreatedRecord.concat(strExecutionID);
            WebElement btnEdit = waitForElement(By.xpath(elmntMobilePrescriptionsEdit.replace("<<REPLACEMENT>>", strMedicationName)));
            click(btnEdit);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);
            jsScrollIntoView(btnMobilePrescriptionsEdit);
            waitForElementClickable(btnMobilePrescriptionsEdit);
            jsClick(btnMobilePrescriptionsEdit);

        }
    }

    public void clickAllergiesEditButton(String strCreatedRecord) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            String strMedicationName = strCreatedRecord.concat(strExecutionID);
//        strVisitedName = strCreatedRecord;
            WebElement btnEdit = waitForElement(By.xpath(elmntPrescriptionsEdit.replace("<<REPLACEMENT>>", strMedicationName)));
            click(btnEdit);

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            String strMedicationName = strCreatedRecord.concat(strExecutionID);
            WebElement btnEdit = waitForElement(By.xpath(elmntMobilePrescriptionsEdit.replace("<<REPLACEMENT>>", strMedicationName)));
            click(btnEdit);
            waitForSeconds(3);
            jsClick(btnMobilePrescriptionsEdit);

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            String strMedicationName = strCreatedRecord.concat(strExecutionID);
            WebElement btnEdit = waitForElement(By.xpath(elmntMobilePrescriptionsEdit.replace("<<REPLACEMENT>>", strMedicationName)));
            click(btnEdit);
            waitForSeconds(3);
            jsClick(btnMobilePrescriptionsEdit);

        }
    }

    public void clickClassificationsEditButton(String strCreatedRecord) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            String strMedicationName = strCreatedRecord.concat(strExecutionID);
//        strVisitedName = strCreatedRecord;
            WebElement btnEdit = waitForElement(By.xpath(elmntPrescriptionsEdit.replace("<<REPLACEMENT>>", strMedicationName)));
            click(btnEdit);

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            String strMedicationName = strCreatedRecord.concat(strExecutionID);
            WebElement btnEdit = waitForElement(By.xpath(elmntMobilePrescriptionsEdit.replace("<<REPLACEMENT>>", strMedicationName)));
            click(btnEdit);
            waitForSeconds(3);
            jsScrollIntoView(btnMobilePrescriptionsEdit);
            click(btnMobilePrescriptionsEdit);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            String strMedicationName = strCreatedRecord.concat(strExecutionID);
            WebElement btnEdit = waitForElement(By.xpath(elmntMobilePrescriptionsEdit.replace("<<REPLACEMENT>>", strMedicationName)));
            System.out.println("btnEdit"+btnEdit);
            click(btnEdit);
            waitForSeconds(3);
            jsScrollIntoView(btnMobilePrescriptionsEdit);
            click(btnMobilePrescriptionsEdit);
        }
    }

    public boolean verifyEditedLocation(String strEditedLocation) {

        WebElement elmntVerifyEditedLocation = waitForElement(By.xpath(elmntEditedLocation.replace("<<REPLACEMENT1>>", strVisitedName)
                .replace("<<REPLACEMENT2>>", strEditedLocation)));
        return verifyElement(elmntVerifyEditedLocation);
    }

    public void clickPrescriptionsSaveButton() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {

            waitForElement(btnPrescriptionsSave);
            click(btnPrescriptionsSave);

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForElement(btnMobilePrescriptionsSave);
            click(btnMobilePrescriptionsSave);

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForElement(btnMobilePrescriptionsSave);
            click(btnMobilePrescriptionsSave);

        }
    }

    public void clickAllergiesSaveButton() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForElement(btnAllergiesSave);
            click(btnAllergiesSave);
        }

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForElement(btnMobilePrescriptionsSave);
            click(btnMobilePrescriptionsSave);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForElement(btnMobilePrescriptionsSave);
            click(btnMobilePrescriptionsSave);
        }
    }


    public void clickClassificationsSaveButton() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForElement(btnClassificationsSave);
            click(btnClassificationsSave);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForElement(btnMobileClassificationsSave);
            click(btnMobileClassificationsSave);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForElement(btnMobileClassificationsSave);
            click(btnMobileClassificationsSave);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));

        }
    }

    public void clickClinicianNotesSaveButton() {
        waitForElement(btnClinicianNotesSave);
        click(btnClinicianNotesSave);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));

    }

    public void clickImmunisationsSaveButton() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForElement(btnImmunisationsSave);
            click(btnImmunisationsSave);

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForElement(btnMobileImmunisationsSave);
            click(btnMobileImmunisationsSave);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForElement(btnMobileImmunisationsSave);
            click(btnMobileImmunisationsSave);
        }
    }

    public void clickCovidImmunisationsUpdateButton() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForSeconds(3);
            waitForElement(btnCovidImmunisationsUpdate);
            click(btnCovidImmunisationsUpdate);

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForSeconds(3);
//            jsScrollIntoView(btnMobileCovidImmunisationsUpdate);
            waitForElementClickable(btnMobileCovidImmunisationsUpdate);
            click(btnMobileCovidImmunisationsUpdate);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            System.out.println(">>>>>>>>>>>>>>>>>Success");
            waitForSeconds(2);
//            jsScrollIntoView(btnMobileCovidImmunisationsUpdate);
//            waitForElementClickable(btnMobileCovidImmunisationsUpdate);
            waitForElement(btnMobileCovidImmunisationsUpdate);
            click(btnMobileCovidImmunisationsUpdate);

        }

    }

    public void clickDelete(String strCreatedRecord) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            String strMedicationName = strCreatedRecord.concat(strExecutionID);
//          strVisitedName = strCreatedRecord;
            waitForSeconds(2);
            WebElement btnDelete = waitForElement(By.xpath(elmntDelete.replace("<<REPLACEMENT>>", strMedicationName)));
            waitAndClick(btnDelete);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(5);
            waitForElementClickable(btnYes);
            waitAndClick(btnYes);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            String strMedicationName = strCreatedRecord.concat(strExecutionID);
            WebElement btnEdit = waitForElement(By.xpath(elmntMobilePrescriptionsEdit.replace("<<REPLACEMENT>>", strMedicationName)));
            jsClick(btnEdit);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(4);
            jsScrollIntoView(btnMobilePrescriptionDelete);
            waitForElementClickable(btnMobilePrescriptionDelete);
            jsClick(btnMobilePrescriptionDelete);
            waitForSeconds(4);
            waitForElement(btnYes);
            waitAndClick(btnYes);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            String strMedicationName = strCreatedRecord.concat(strExecutionID);
            WebElement btnEdit = waitForElement(By.xpath(elmntMobilePrescriptionsEdit.replace("<<REPLACEMENT>>", strMedicationName)));
            jsClick(btnEdit);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(4);
            jsScrollIntoView(btnMobilePrescriptionDelete);
            waitForElementClickable(btnMobilePrescriptionDelete);
            jsClick(btnMobilePrescriptionDelete);
            waitForSeconds(4);
            waitForElement(btnYes);
            waitAndClick(btnYes);
        }
    }

    public void clickImmuDelete(String strCreatedRecord) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            String strMedicationName = strCreatedRecord.concat(strExecutionID);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
//          strVisitedName = strCreatedRecord;
            waitForSeconds(5);
            WebElement btnDelete = waitForElement(By.xpath(elmntImmunisationDelete.replace("<<REPLACEMENT>>", strMedicationName)));
            jsClick(btnDelete);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(5);
            waitForElementClickable(btnYes);
            jsClick(btnYes);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            String strMedicationName = strCreatedRecord.concat(strExecutionID);
            WebElement btnEdit = waitForElement(By.xpath(elmntMobilePrescriptionsEdit.replace("<<REPLACEMENT>>", strMedicationName)));
            jsClick(btnEdit);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(4);
            jsScrollIntoView(btnMobilePrescriptionDelete);
            waitForElementClickable(btnMobilePrescriptionDelete);
            jsClick(btnMobilePrescriptionDelete);
            waitForSeconds(4);
            waitForElement(btnYes);
            waitAndClick(btnYes);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForSeconds(5);
            String strMedicationName = strCreatedRecord.concat(strExecutionID);
            WebElement btnEdit = waitForElement(By.xpath(elmntMobilePrescriptionsEdit.replace("<<REPLACEMENT>>", strMedicationName)));
            jsClick(btnEdit);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            jsScrollIntoView(btnMobilePrescriptionDelete);
            waitForElementClickable(btnMobilePrescriptionDelete);
            jsClick(btnMobilePrescriptionDelete);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            waitForElement(btnYes);
            waitAndClick(btnYes);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }
    }


    public void clickCovidDelete(String strCreatedRecord) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            strVisitedName = strCreatedRecord;
            WebElement btnDelete = waitForElement(By.xpath(elmnCovidtDelete.replace("<<REPLACEMENT>>", strCreatedRecord)));
            click(btnDelete);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);
            waitForElement(btnYes);
            click(btnYes);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(4);
            strVisitedName = strCreatedRecord;
            WebElement btnDelete = waitForElement(By.xpath(elmntMobilePrescriptionsEdit.replace("<<REPLACEMENT>>", strCreatedRecord)));
            click(btnDelete);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            jsScrollIntoView(btnMobilePrescriptionDelete);
            waitForElementClickable(btnMobilePrescriptionDelete);
            click(btnMobilePrescriptionDelete);
            waitForElement(btnYes);
            click(btnYes);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(4);
            strVisitedName = strCreatedRecord;
            WebElement btnDelete = waitForElement(By.xpath(elmntMobilePrescriptionsEdit.replace("<<REPLACEMENT>>", strCreatedRecord)));
            click(btnDelete);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            jsScrollIntoView(btnMobilePrescriptionDelete);
            waitForElementClickable(btnMobilePrescriptionDelete);
            click(btnMobilePrescriptionDelete);
            waitForElement(btnYes);
            click(btnYes);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        }

    }

    public boolean verifyDeletedRecord() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForSeconds(8);
        System.out.println(PrescriptionsMedicationName);
        waitForInvisibility(By.xpath(elmntVerifyDelete.replace("<<REPLACEMENT>>", PrescriptionsMedicationName)));
        return notVerifyElement(By.xpath(elmntVerifyDelete.replace("<<REPLACEMENT>>", PrescriptionsMedicationName)));
    }

    public boolean selectClassificationsdropdown(String strFamilyMember) {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElementClickable(elmntclassificationdrop);
            waitForSeconds(2);
            jsClick(elmntclassificationdrop);
            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntAddclassiDrop.replace("<<REPLACEMENT>>", strFamilyMember)));
            jsClick(elmntEntriesFromHealthCentre);

            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectCovidImmunisationsdropdown(String strFamilyMember) {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElementClickable(elmntCovidImmunisationsdrop);
            waitForSeconds(2);
            jsClick(elmntCovidImmunisationsdrop);
            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntCovidImmunisationsDrop.replace("<<REPLACEMENT>>", strFamilyMember)));
            System.out.println(">>>>>>>>>>>>>>>>>>>>elmntEntriesFromHealthCentre" + elmntEntriesFromHealthCentre);
            mouseClick(elmntEntriesFromHealthCentre);
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectAllergicdropdown(String strFamilyMember) {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElementClickable(elmntAllergicdrop);
            waitForSeconds(2);
            jsClick(elmntAllergicdrop);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntAddAllergicDrop.replace("<<REPLACEMENT>>", strFamilyMember)));
            jsClick(elmntEntriesFromHealthCentre);

            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectPrescriptiondropdown(String strFamilyMember) {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElementClickable(elmntPrescriptiondrop);
            waitForSeconds(2);
            jsClick(elmntPrescriptiondrop);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntAddPrescriptionDrop.replace("<<REPLACEMENT>>", strFamilyMember)));
            jsClick(elmntEntriesFromHealthCentre);

            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

//    public boolean selectMobilePrescriptiondropdown(String strFamilyMember) {
//        boolean blResult = false;
//        try {
//            waitForSeconds(2);
//            waitForElementClickable(elmntPrescriptiondrop);
//            waitForSeconds(2);
//            jsClick(elmntPrescriptiondrop);
//            waitForElementDisappear(driver, By.xpath(elmntSpinner));
//            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntAddPrescriptionDrop.replace("<<REPLACEMENT>>", strFamilyMember)));
//            jsClick(elmntEntriesFromHealthCentre);
//
//            blResult = true;
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        return blResult;
//    }

    public boolean selectPrescriptiondropdown1(String strFamilyMember) {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElementClickable(elmntPrescriptiondrop1);
            waitForSeconds(2);
            jsClick(elmntPrescriptiondrop1);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntAddPrescriptionDrop1.replace("<<REPLACEMENT>>", strFamilyMember)));
            jsClick(elmntEntriesFromHealthCentre);

            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectAllergicdropdown1(String strFamilyMember) {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElementClickable(elmntAllergicdrop1);
            waitForSeconds(2);
            jsClick(elmntAllergicdrop1);
            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntAllergicDrop1.replace("<<REPLACEMENT>>", strFamilyMember)));
            jsClick(elmntEntriesFromHealthCentre);

            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }


    public boolean verifyclassificationAddRecord(List<String> listCreatedRecord) {
        boolean blResult = false;
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {

            WebElement elmntClassificationMyEntiresRecord = waitForElement(By.xpath(getStrClassificationsMyEntitesIconLocatorInfo
                    .replace("<<REPLACEMENT>>", TestDataUtil.getValue(listCreatedRecord.get(0)))));

            waitForElement(elmntClassificationMyEntiresRecord);
            System.out.println("elmntMyEntiresRecord:::>>  " + elmntClassificationMyEntiresRecord.isDisplayed());
            return verifyElement(elmntClassificationMyEntiresRecord);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            WebElement elmntClassificationMyEntiresRecord = waitForElement(By.xpath(getStrMobileClassificationsMyEntitesIconLocatorInfo
                    .replace("<<REPLACEMENT>>", TestDataUtil.getValue(listCreatedRecord.get(0)))));

            waitForElement(elmntClassificationMyEntiresRecord);
            System.out.println("elmntMyEntiresRecord:::>>  " + elmntClassificationMyEntiresRecord.isDisplayed());
            return verifyElement(elmntClassificationMyEntiresRecord);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            WebElement elmntClassificationMyEntiresRecord = waitForElement(By.xpath(getStrMobileClassificationsMyEntitesIconLocatorInfo
                    .replace("<<REPLACEMENT>>", TestDataUtil.getValue(listCreatedRecord.get(0)))));

            waitForElement(elmntClassificationMyEntiresRecord);
            System.out.println("elmntMyEntiresRecord:::>>  " + elmntClassificationMyEntiresRecord.isDisplayed());
            return verifyElement(elmntClassificationMyEntiresRecord);
        }
        return blResult;
    }


    public boolean verifyAllergiesAddRecord(List<String> listCreatedRecord) {
        boolean blResult = false;
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {

            WebElement elmntAllergiesMyEntiresRecord = waitForElement(By.xpath(getStrAllergiesMyEntitesIconLocatorInfo
                    .replace("<<REPLACEMENT>>", TestDataUtil.getValue(listCreatedRecord.get(0)))));

            waitForElement(elmntAllergiesMyEntiresRecord);
            System.out.println("elmntMyEntiresRecord:::>>  " + elmntAllergiesMyEntiresRecord.isDisplayed());
            return verifyElement(elmntAllergiesMyEntiresRecord);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            WebElement elmntAllergiesMyEntiresRecord = waitForElement(By.xpath(getStrMobileAllergiesMyEntitesIconLocatorInfo
                    .replace("<<REPLACEMENT>>", TestDataUtil.getValue(listCreatedRecord.get(1)))));

            waitForElement(elmntAllergiesMyEntiresRecord);
            System.out.println("elmntMyEntiresRecord:::>>  " + elmntAllergiesMyEntiresRecord.isDisplayed());
            return verifyElement(elmntAllergiesMyEntiresRecord);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            WebElement elmntAllergiesMyEntiresRecord = waitForElement(By.xpath(getStrMobileAllergiesMyEntitesIconLocatorInfo
                    .replace("<<REPLACEMENT>>", TestDataUtil.getValue(listCreatedRecord.get(1)))));

            waitForElement(elmntAllergiesMyEntiresRecord);
            System.out.println("elmntMyEntiresRecord:::>>  " + elmntAllergiesMyEntiresRecord.isDisplayed());
            return verifyElement(elmntAllergiesMyEntiresRecord);
        }
        return blResult;
    }

    public boolean verifyImmunisationsAddRecord(List<String> listCreatedRecord) {
        boolean blResult = false;
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {

            WebElement elmntImmunisationMyEntiresRecord = waitForElement(By.xpath(getStrImmunisationsMyEntitesIconLocatorInfo
                    .replace("<<REPLACEMENT>>", TestDataUtil.getValue(listCreatedRecord.get(0)))));

            waitForElement(elmntImmunisationMyEntiresRecord);
            System.out.println("elmntMyEntiresRecord:::>>  " + elmntImmunisationMyEntiresRecord.isDisplayed());
            return verifyElement(elmntImmunisationMyEntiresRecord);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            WebElement elmntImmunisationMyEntiresRecord = waitForElement(By.xpath(getStrMobileImmunisationsMyEntitesIconLocatorInfo
                    .replace("<<REPLACEMENT>>", TestDataUtil.getValue(listCreatedRecord.get(0)))));

            waitForElement(elmntImmunisationMyEntiresRecord);
            System.out.println("elmntMyEntiresRecord:::>>  " + elmntImmunisationMyEntiresRecord.isDisplayed());
            return verifyElement(elmntImmunisationMyEntiresRecord);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            WebElement elmntImmunisationMyEntiresRecord = waitForElement(By.xpath(getStrMobileImmunisationsMyEntitesIconLocatorInfo
                    .replace("<<REPLACEMENT>>", TestDataUtil.getValue(listCreatedRecord.get(0)))));

            waitForElement(elmntImmunisationMyEntiresRecord);
            System.out.println("elmntMyEntiresRecord:::>>  " + elmntImmunisationMyEntiresRecord.isDisplayed());
            return verifyElement(elmntImmunisationMyEntiresRecord);
        }
        return blResult;
    }

    public void clickSignoutButton() {
        waitForSeconds(3);
        waitForElementClickable(elmntProfile);
        jsClick(elmntProfile);
        waitForSeconds(2);
        waitForElementClickable(elmntSignout);
        jsClick(elmntSignout);


    }

    public void enterBlockAppointmentsforProviderStartDate() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForElement(elmntBlockAppointmentsforProviderstartdate);
            click(elmntBlockAppointmentsforProviderstartdate);
            String strDateFormat = "d";
            String strDay = "AFTER_THREE_DAYS";
            String strDate = DateUtil.getDate(strDay, strDateFormat);
            System.out.println("Current Day ::>>" + strDate);
            WebElement elmntDayAfterDate = waitForElement(By.xpath(strDayAfterDate.replace("<<REPLACEMENT>>", strDate)));
            click(elmntDayAfterDate);
        }

    }

    public void enterBlockAppointmentsforProviderEndDate() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForElement(elmntBlockAppointmentsforProviderEnddate);
            click(elmntBlockAppointmentsforProviderEnddate);
            String strDateFormat = "d";
            String strDay = "AFTER_FOUR_DAYS";
            String strDate = DateUtil.getDate(strDay, strDateFormat);
            System.out.println("Current Day ::>>" + strDate);
            WebElement elmntDayAfterDate = waitForElement(By.xpath(strDayAfterDate.replace("<<REPLACEMENT>>", strDate)));
            click(elmntDayAfterDate);
        }

    }

    public boolean selectStartTime(String strLocation) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementClickable(elmntBlockOnlineAppointmentsStartTime);
            click(elmntBlockOnlineAppointmentsStartTime);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectLocation = waitForElement(By.xpath(elmntBlockAppointment.replace("<<REPLACEMENT>>", strLocation)));
            jsClick(elmntSelectLocation);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean ClickAllergiesCheckBox(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            waitForSeconds(5);
            WebElement elmntAllergiesIconData = waitForElement(By.xpath(strAllergiesCheckBox
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(lstDetails.get(2)))
                    .replace("<<REPLACEMENT4>>", TestDataUtil.getValue(lstDetails.get(3)))));
            System.out.println("elmntAllergiesIconData ::"+elmntAllergiesIconData);
            waitForSeconds(2);
//            waitForElement(elmntAllergiesIconData);
            mouseClick(elmntAllergiesIconData);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = verifyElement(headerAllergies);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean ClickExportButton() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            waitForElement(elmntExportIcon);
            verifyElement(elmntExportIcon);
            jsClick(elmntExportIcon);
            waitForSeconds(3);
            waitForElement(elmntExportPDFIcon);
            verifyElement(elmntExportPDFIcon);
            waitForElement(elmntExportExcelIcon);
            blResult=verifyElement(elmntExportExcelIcon);

        } catch (Exception e) {
            System.out.println("Failed to Verify Elements>>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean DownloadPDFFile() {
        boolean blResult = false;
        try {
//            waitForElementDisappear(driver, By.xpath(elmntSpinner));
//            waitForElement(elmntExportIcon);
//            verifyElement(elmntExportIcon);
//            jsClick(elmntExportIcon);
            waitForSeconds(2);
            waitForElement(elmntExportPDFIcon);
            verifyElement(elmntExportPDFIcon);
            jsClick(elmntExportPDFIcon);
            waitForSeconds(3);
//            waitForElement(verifyFiledowloadSuccessfullyPopup);
            blResult=verifyElement(verifyFiledowloadSuccessfullyPopup);

        } catch (Exception e) {
            System.out.println("Failed to Verify Elements>>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean DownloadExcelFile() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntExportIcon);
            verifyElement(elmntExportIcon);
            jsClick(elmntExportIcon);
            waitForSeconds(2);
            waitForElement(elmntExportExcelIcon);
            verifyElement(elmntExportExcelIcon);
            jsClick(elmntExportExcelIcon);
            waitForSeconds(3);
//            waitForElement(verifyFiledowloadSuccessfullyPopup);
            blResult=verifyElement(verifyFiledowloadSuccessfullyPopup);

        } catch (Exception e) {
            System.out.println("Failed to Verify Elements>>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean ClickClinicNotesCheckBox(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            WebElement elmntClinicNotesIconData = waitForElement(By.xpath(strClinicalNotesCheckBox
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(lstDetails.get(2)))
                    .replace("<<REPLACEMENT4>>", TestDataUtil.getValue(lstDetails.get(3)))));
            waitForElementClickable(elmntClinicNotesIconData);
            jsClick(elmntClinicNotesIconData);
            for (String str : lstDetails1) {
                WebElement elmntPaitientDetails = waitForElement(By.xpath(strClinicalNotesDetails.replace("<<REPLACEMENT>>", str)));
                verifyElement(elmntPaitientDetails);
            }
            waitForElementClickable(elmntIcon);
            jsClick(elmntIcon);
            waitForSeconds(3);
            blResult = verifyElement(headerClinicanNotes);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean ClickImmunisationsIconCheckBox(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            waitForSeconds(3);
            WebElement elmntImmunisationIconData = waitForElement(By.xpath(strImmunisationsCheckbox
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(lstDetails.get(2)))
                    .replace("<<REPLACEMENT4>>", TestDataUtil.getValue(lstDetails.get(3)))));
            waitForElementClickable(elmntImmunisationIconData);
            jsClick(elmntImmunisationIconData);
            waitForSeconds(3);
            blResult = verifyElement(headerImmunisatoin);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean ClickClassificationsCheckBox(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            WebElement elmntClassificationIconData = waitForElement(By.xpath(strClassificationsCheckBox
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(lstDetails.get(2)))
                    .replace("<<REPLACEMENT4>>", TestDataUtil.getValue(lstDetails.get(3)))
                    .replace("<<REPLACEMENT5>>", TestDataUtil.getValue(lstDetails.get(4)))));
            waitForElementClickable(elmntClassificationIconData);
            jsClick(elmntClassificationIconData);
            waitForSeconds(3);
            blResult = verifyElement(headerConditions);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean ClickLabResultsCheckBox(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            waitForSeconds(3);
            WebElement elmntLabResultIconData = waitForElement(By.xpath(getStrLabResultsCheckbox
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(lstDetails.get(2)))
                    .replace("<<REPLACEMENT4>>", TestDataUtil.getValue(lstDetails.get(3)))));
            waitForElement(elmntLabResultIconData);
            waitForSeconds(3);
            System.out.println("elmntLabResultIconData ::" + elmntLabResultIconData);
            jsClick(elmntLabResultIconData);
            blResult = verifyElement(headerLabResults);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean ClickIconLocatorCheckBox(List<String> lstDetails, List<String> lstDetails1) {
        boolean blResult = false;
        try {
            WebElement elmntRecallsIconData = waitForElement(By.xpath(strRecallsCheckBox
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(lstDetails.get(0)))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(lstDetails.get(1)))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(lstDetails.get(2)))
                    .replace("<<REPLACEMENT4>>", TestDataUtil.getValue(lstDetails.get(3)))));
            waitForElementClickable(elmntRecallsIconData);
            jsClick(elmntRecallsIconData);
            waitForSeconds(3);
            blResult = verifyElement(headerRecalls);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

}










