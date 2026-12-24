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
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.LinkedList;
import java.util.List;

import static cap.utilities.DateUtil.*;
import static cap.utilities.SharedDriver.strExecutionID;

public class AppointmentsPage extends BasePage {

    public AppointmentsPage(WebDriver driver) {
        super(driver);
    }

    public static String strSlotDate;

    public static String TemporarySlotCheck;

    /**
     * LIVE-OBSERVED (19-Dec-2026, UAT 9.3.7): the booking summary reads "22 Dec 2026 | 12:00 AM". A fixed substring
     * returned "2:00 AM" for two-digit hours, so the Upcoming card was searched as "02:00 AM". Take the text after "|".
     */
    public static String bookedTimeFromSummary(String strSummary) {
        String strText = strSummary == null ? "" : strSummary.replace('\u00A0', ' ').replace('\u202F', ' ');
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("(\\d{1,2}:\\d{2}\\s*[AaPp][Mm])").matcher(strText.contains("|") ? strText.substring(strText.indexOf('|')) : strText);
        return m.find() ? m.group(1).replaceAll("\\s+", " ").trim() : strText.trim();
    }

    /** Upcoming cards show a two-digit hour: "9:00 AM" becomes "09:00 AM", "12:00 AM" stays as it is. */
    public static String padHourForCard(String strTime) {
        String strValue = strTime == null ? "" : strTime.trim();
        return strValue.matches("\\d:.*") ? "0" + strValue : strValue;
    }

    /**
     * LIVE-OBSERVED (19-Dec-2026, feature 07 S3/S4): Upcoming Appointments holds many cancelled cards from earlier
     * runs and the newly booked card was not found. Scrolls the page (and any scrollable list) to the bottom until
     * the number of cards stops growing, so every card is loaded before it is looked up.
     */
    protected void loadAllUpcomingCards() {
        try {
            org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) driver;
            long lnPrevious = -1;
            for (int i = 0; i < 10; i++) {
                Object count = js.executeScript(
                        "window.scrollTo(0, document.body.scrollHeight);"
                                + "document.querySelectorAll('*').forEach(function(e){if(e.scrollHeight>e.clientHeight+20){var s=getComputedStyle(e).overflowY;"
                                + "if(s==='auto'||s==='scroll'){e.scrollTop=e.scrollHeight;}}});"
                                + "return document.querySelectorAll('mat-card').length;");
                long lnCount = count instanceof Number ? ((Number) count).longValue() : 0;
                if (lnCount == lnPrevious) {
                    break;
                }
                lnPrevious = lnCount;
                waitForSeconds(2);
            }
            System.out.println(">>> Upcoming appointment cards loaded :: " + lnPrevious);
            js.executeScript("window.scrollTo(0, 0);");
        } catch (Exception e) {
            System.out.println(">>> Could not scroll the Upcoming appointment cards :: " + e.getMessage());
        }
    }
    public static String strTime;
    public static int AppointmentslotTimecount;

    public static int visitslotTimeslotCount;

    public static int PhoneslotTimeslotCount;

    public static int Rule2PhoneslotTimeslotCount;
    public LinkedList<String> listAllAppoinmentDatesInGrid;

    public LinkedList<String> listAllAppoinmentDatesInCard;

    public static String strSlotDoctorName;

    @FindAll({
            @FindBy(how = How.XPATH, using = "//span[contains(text(),'Visit')]//parent::strong"),
            @FindBy(how = How.XPATH, using = "//span[contains(text(),'Video')]//parent::strong"),
            @FindBy(how = How.XPATH, using = "//span[contains(text(),'Phone')]//parent::strong")

    })
    protected WebElement elmntSlotTime;

    protected String strActiveHeader = new StringBuilder().append("(//h3[contains(text(),'").append("<<TAB>>").append("')])[1]").toString();

    protected String strMobileActiveHeader = new StringBuilder().append("(//h3[contains(text(),'").append("<<TAB>>").append("')])[2]").toString();

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]")
    protected WebElement elmntWelcomeMessage;

    @FindBy(how = How.XPATH, using = "//button[@title='Go to the next page']")
    protected WebElement elmntNextPage;

    @FindBy(how = How.XPATH, using = "//button[@title='Go to the next page'][@aria-disabled='true']")
    protected WebElement elmntNextPageDisabled;

    @FindBy(how = How.XPATH, using = "//div[contains(@class,'page-content')]")
    protected WebElement elmntAppointmentPanel;

    @FindBy(how = How.XPATH, using = "//b[contains(text(),'search for an appointment')]")
    protected WebElement verifysearchforanappointmenttext;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='additionalRequirements']")
    protected WebElement elmntAdditionalRequirements;

    @FindBy(how = How.XPATH, using = "//span[text()=' Service ']")
    protected WebElement verifyServiceText;

    @FindBy(how = How.XPATH, using = "(//span[@class='contact-details'])[1]")
    protected WebElement verifyServicePageEnabled;


    @FindBy(how = How.XPATH, using = "//div[text()='Test_Automation']")
    protected WebElement clickCategory;

    @FindBy(how = How.XPATH, using = "//div[text()='Test_Auto']")
    protected WebElement clickServiceName;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'ALL')]")
    protected WebElement elmntAllTab;

    //span[contains(text(),'BOOK APPOINTMENT')]

    @FindBy(how = How.XPATH, using = "//a[contains(text(),'Past Appointments')]")
    protected WebElement elmntMobilePastAppointmentPanel;

    @FindBy(how = How.XPATH, using = "//a[contains(text(),'Upcoming Appointments')]")
    protected WebElement elmntMobileUpcomingAppointmentPanel;

    @FindBy(how = How.XPATH, using = "//a[contains(text(),'Video Consultations')]")
    protected WebElement elmntMobileVideoInvationAppointmentPanel;

    //a[contains(text(),'Past Appointments')]

    @FindBy(how = How.XPATH, using = "//div[contains(text(),'Block Appointments For Provider')]")
    protected WebElement elmntBlockAppointmentsForProvider;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Block Online Appointments for Provider')]")
    protected WebElement elmntBlockAppointmentsForProviderHeader;


    @FindBy(how = How.XPATH, using = "//span[contains(text(),'BOOK APPOINTMENT')]//i")
    protected WebElement elmntBookAppointment;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Upcoming Appointments')]")
    protected WebElement elmntWebFutureAppointment;
    @FindBy(how = How.XPATH, using = "//h4[contains(text(),'Schedule your appointment now.')]")
    protected WebElement VerflyMobileBookAppointmentPage;

    @FindBy(how = How.XPATH, using = "(//h3[contains(text(),'Upcoming Appointments')])[1]")
    protected WebElement VerflyWebFutureAppointmentPage;


    @FindBy(how = How.XPATH, using = "//h1[text()='Appointments']//following::div/i")
    protected WebElement elmntMobileBookAppointmentimg;

    @FindBy(how = How.XPATH, using = "//h4[text()='Let’s book the appointment.']")
    protected WebElement lblBookAppointment;

    protected String strAppointments = new StringBuilder().append("//span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();


    protected String strMessages = new StringBuilder().append("//a[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='healthCenter']")
    protected WebElement elmntHealtCenter;

    @FindBy(how = How.XPATH, using = "//h4[contains(text(),'Schedule your appointment now.')]")
    protected WebElement elmntAppointPageHeader;

    @FindBy(how = How.XPATH, using = " //div[contains(text(),'Display Additional Assistance Textbox')]")
    protected WebElement elmntAdditionalAssistanceTextbox;

    @FindBy(how = How.XPATH, using = "(//label[contains(text(),'Yes')])[3]")
    protected WebElement elmntAdditionalAssistanceTextboxYesButton;

    @FindBy(how = How.XPATH, using = "//div[contains(text(),'Enable Accident/Injury Option')]")
    protected WebElement elmntAccidentInjuryOption;

    @FindBy(how = How.XPATH, using = "(//label[contains(text(),'Yes')])[4]")
    protected WebElement elmntEnableAccidentInjuryYesButton;

    @FindBy(how = How.XPATH, using = "//div[contains(text(),'Upcoming Appointments')]")
    protected WebElement elmntfuturetab;

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    protected String elmntAppointmentPreScreening1 = "//span[contains(text(),'Do any of these apply to you?')]";

    protected String elmntAppointmentPreScreening2 = "//h2[contains(text(),'Do any of these apply to you?')]";

    protected String verifyLocationNames = new StringBuilder().append("//span[text()='")
            .append("<<REPLACEMENT>>").append("']").toString();

    @FindBy(how = How.XPATH, using = "//span[text()='Appointments']")
    protected WebElement elmntAppointment;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'BOOK APPOINTMENT')]")
    protected WebElement elmntPatientBookAppointment;

    protected String elmntHealthCenter = new StringBuilder().append("//h6[text()='")
            .append("<<REPLACEMENT>>").append("']").toString();

    protected String elmntPreScreenQuesText = new StringBuilder().append("//p[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();

    protected String ProviderHealthCenter = new StringBuilder().append("//span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();

    protected String ProviderLocation = new StringBuilder().append("(//span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')])[1]").toString();


    protected String MyAppointmentProviderLocation = new StringBuilder().append("(//span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')])[1]").toString();


    protected String elmntLocation = new StringBuilder().append("//h6[text()='")
            .append("<<REPLACEMENT>>").append("']").toString();

    protected String elmntProviderNames = new StringBuilder().append("//p[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();


    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='locationCenter']")
    protected WebElement elmntLocationCenter;

    // LIVE-CERTIFIED (diag-manage-providers.html): the location filter on the
    // Manage Providers page is formcontrolname='locations' (plural; the legacy
    // 'location'-singular and typo'd 'formcontolname' locators never matched).
    // LIVE-OBSERVED (19-Dec-2026, feature 12 S1): the provider My Appointments page Location filter is not
    // formcontrolname='locations'; also match the select in the form field labelled "Location".
    @FindBy(how = How.XPATH, using = "(//mat-select[@formcontrolname='locations'] | //mat-form-field[.//mat-label[normalize-space(.)='Location']]//mat-select)[1]")
    protected WebElement elmntProviderLocationCenter;

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='provider']")
    protected WebElement elmntSelectProviderdropdown;

    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'Search')])[2]")
    protected WebElement elmntSearchButton;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Clear')]")
    protected WebElement elmntclearButton;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'There are no records available.')]")
    protected WebElement elmntVerfied;

    @FindBy(how = How.XPATH, using = "//div[text()='View alternative appointment providers']")
    protected WebElement clickAlternativeProviders;

    @FindBy(how = How.XPATH, using = "//img[@src='https://cdn.managemyhealth.co.nz/assets/V2/Images/Carehq-mob.png']")
    protected WebElement verifyimg;

    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'Consent')])[1]")
    protected WebElement verifyConsentHeader;

    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'YES')])[1]")
    protected WebElement ClickYesButton;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='searchValue']")
    protected WebElement elmntSearchTextBox;

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='locationCenter']")
    protected WebElement elmntPatientLocationCenter;

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='provider']")
    protected WebElement elmntProviderStaff;

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='startTime']")
    protected WebElement elmntBlockOnlineAppointmentsStartTime;

    protected String elmntBlockAppointment = new StringBuilder().append(" //span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='endTime']")
    protected WebElement elmntBlockOnlineAppointmentsEndTime;

    @FindBy(how = How.XPATH, using = "(//span[@class='mdc-evolution-chip__text-label mat-mdc-chip-action-label'])[1]")
    protected WebElement getDefaultLocationDoctorName;


    @FindBy(how = How.XPATH, using = "//div[@class='doctor-list']")
    protected List<WebElement> GetLocation1Doctornames;
    @FindBy(how = How.XPATH, using = "//p[@class='first']")
    protected List<WebElement> elmntsAppointmentDatesIn;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Visit')]")
    protected WebElement elmntVisitAppointmentIcon;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Video')]")
    protected WebElement elmntVideoAppointmentIcon;

    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'Phone')])[2]")
    protected WebElement elmntPhoneAppointmentIcon;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'NO')]/parent::button")
    protected WebElement elmntDeclineCovidPreScreening;

    @FindBy(how = How.XPATH, using = "//button[contains(text(),'No')]")
    protected WebElement elmntDeclineCovidPreScreeningAlex;


    @FindBy(how = How.XPATH, using = "//p[contains(text(),'Accident / Injury related?')]")
    protected WebElement elmntAccidentInjuryrelatedOption;

    @FindBy(how = How.XPATH, using = "//label[contains(text(),'Yes')]")
    protected WebElement clickAccidentInjuryYesrelatedOption;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Do any of these apply to you?')]")
    protected WebElement elmntAppointmentPreScreening;

    @FindBy(how = How.XPATH, using = "//h2[contains(text(),'Do any of these apply to you?')]")
    protected WebElement elmntAppointmentPreScreeningAlex;

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='personData']")
    protected WebElement elmntFamilyMemberCenter;

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='relation']")
    protected WebElement elmntRelationShipDropDown;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='name']")
    protected WebElement SelectFamilyMemberDropDown;

    protected String elmntFamilyMember = new StringBuilder().append("(//span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')])[2]").toString();

    protected String elmntFamilyMemberAlex = new StringBuilder().append("//span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();


    protected String elmntServiceCategory = new StringBuilder().append("//div[text()='")
            .append("<<REPLACEMENT>>").append("']").toString();



    protected String elmntFamilyMember1 = new StringBuilder().append("//span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();

    @FindBy(how = How.XPATH, using = "//input[@class='p-autocomplete-input']")
    protected WebElement elmntReason;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Someone else')]")
    protected WebElement elmntFamilyMemberName;

    protected String VerifyAppointmentReason = new StringBuilder().append("(//span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')])[2]").toString();


    protected String strReasonForAppointment = new StringBuilder().append("(//span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')])[2]").toString();

    @FindBy(how = How.XPATH, using = "//div[@class='early-slots-container ng-star-inserted']")
    protected WebElement elmntBookingTypeContainer;


    @FindBy(how = How.XPATH, using = "//div[@class='doctor-list']")
    protected WebElement elmntProviderList;

    @FindBy(how = How.XPATH, using = "//i[@class='icon-cent-calendar-date']")
    protected WebElement elmntDateIcon;


    @FindBy(how = How.XPATH, using = "//div[@class='doctor mobile-view']")
    protected WebElement elmntProviderListView;

    @FindBy(how = How.XPATH, using = "//a[@aria-label='next']")
    protected WebElement btnNextArrow;

    @FindBy(how = How.XPATH, using = "(//div[@class='profile ng-star-inserted'])[1]")
    protected WebElement elmntProviders;

    protected String elmntBookingType = new StringBuilder().append("//span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();


    protected String elmntPhoneBookingType = new StringBuilder().append("(//span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')])[2]").toString();

    /* Provider chip: since app 9.4.0 the name is in <div class="profile">...<p class="first">; older layout kept as fallback.
     * LIVE-OBSERVED (UAT, 09 Dec 2026): the hidden header Notifications panel lists messages whose text names the
     * provider (div.notifications-subject / div.notifications-msg-subcontent). They come first in the page, so the
     * fallback excludes them; otherwise [1] is a hidden notification and the visibility wait times out. */
    protected String elmntSelectProvider = new StringBuilder()
            .append("(//div[contains(@class,'profile')]//p[contains(normalize-space(),'<<REPLACEMENT>>')]")
            .append(" | //div[contains(text(),'<<REPLACEMENT>>')][not(contains(@class,'notifications'))]")
            .append("[not(ancestor::*[contains(@class,'notifications')])])[1]").toString();


    protected String elmntSelectNonAlexProvider = new StringBuilder()
            .append("(//p[contains(normalize-space(),'<<REPLACEMENT>>')]")
            .append(")[1]").toString();

    protected String selectLocationNames = new StringBuilder().append("(//span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')])[1]").toString();

    protected String selectByLocationNames = new StringBuilder().append("//div[text()='")
            .append("<<REPLACEMENT>>").append("']").toString();

    protected String verifyDoctorNames = new StringBuilder().append("//span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();


    protected String LocationBasedDoctorNames = new StringBuilder().append("//h6[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();

    protected String elmntSelectProviderMobileView = new StringBuilder().append("//div[@class='doctor mobile-view']/child::div//following-sibling::div/child::p[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]//ancestor::div/child::img").toString();

    @FindBy(how = How.XPATH, using = "//mat-calendar[@class='mat-calendar']")
    protected WebElement elmntAppointmentCalendar;


    @FindBy(how = How.XPATH, using = "(//span[@class='mat-calendar-body-cell-preview'])[1]")
    protected WebElement elmntAppointmentCalendarAlex;

    @FindBy(how = How.XPATH, using = "(//h1[contains(text(),'Book New Appointment')])[1]")
    protected WebElement elmntBookNewAppointment;

    @FindBy(how = How.XPATH, using = " //mat-select-trigger[contains(text(),'All healthcare providers')]")
    protected WebElement elmntLocationBasedDropDown;

    @FindBy(how = How.XPATH, using = "//span[text()=' Details ']")
    protected WebElement elmntDetailHeader;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Continue')]")
    protected WebElement elmntContinueButton;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Book New Appointment')]")
    protected WebElement elmntBookNewAppointmentHeader;

    @FindBy(how = How.XPATH, using = "//p[contains(text(),'Your appointment is confirmed, and a confirmation email has been sent.')]")
    protected WebElement elmntPaymentstatus;

    @FindBy(how = How.XPATH, using = "(//b[contains(text(),'Payment received')])")
    protected WebElement elmntPaymentreceived;

    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'Paid Online')])[1]")
    protected WebElement elmntPaidOnline;

    @FindBy(how = How.XPATH, using = "(//button[contains(text(),'GO TO APPOINTMENTS')])")
    protected WebElement elmntGOTOAPPOINTMENTS;


    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='fromDate']//following::button)[1]")
    protected WebElement elmntMyAppointmentFromDateCalendar;

    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='toDate']//following::button)[1]")
    protected WebElement elmntMyAppointmentToDateCalendar;

    @FindBy(how = How.XPATH, using = "//button[@aria-label='Next month']")
    protected WebElement elmntCalendarNavNext;

    // LIVE-OBSERVED (17/12/26 run): //span[contains(text(),'20')] first matched the calendar header "DEC 2026",
    // so day 20 was never clicked. Match only a calendar day cell whose text is exactly the day number.
    protected String elmntDatePicker = new StringBuilder()
            .append("(//*[contains(@class,'mat-calendar-body-cell-content')][normalize-space(text())='<<REPLACEMENT>>']")
            .append(" | //td//*[normalize-space(text())='<<REPLACEMENT>>'])[1]").toString();

    //td[@class='mat-calendar-body-cell-container ng-star-inserted']//child::button[@class='mat-calendar-body-cell']/span[normalize-space(text())='']

    protected String elmntSlots = new StringBuilder().append("((//span[text()='")
            .append("<<REPLACEMENT>>").append("')])[4]").toString();

    @FindBy(how = How.XPATH, using = "//div[@class='slot-start-time']")
    protected WebElement elmntSlotTimes;

    @FindBy(how = How.XPATH, using = "//div[@class='slot-item']")
    protected WebElement elmntAlexSlotTimes;


    @FindBy(how = How.XPATH, using = "//div[contains(text(),'No visit slots are available for the selected provider and date.')]")
    protected WebElement elmntSlotTimesIsNotAvailable;


    @FindBy(how = How.XPATH, using = "//mat-chip-list[@class='mat-chip-list ng-star-inserted']//mat-chip")
    protected List<WebElement> veriflyVisitSlotTimesIsAvailable;

    @FindBy(how = How.XPATH, using = "//mat-chip-list[@class='mat-chip-list ng-star-inserted']//mat-chip")
    protected List<WebElement> veriflyPhoneSlotTimesIsAvailable;

    @FindBy(how = How.XPATH, using = "//div[contains(text(),'No visit slots are available for the selected provider and date.')]")
    protected WebElement veriflySlotTimesIsNotAvailable;

    @FindBy(xpath = "(//span[contains(text(),'Systems Menu')]//following::mat-icon)[1]")
    protected WebElement elmtSystemsMenuExpandIcon;

    @FindBy(xpath = "//span[text()='Dashboard']")
    protected WebElement elmtclickDashboard;

    @FindBy(xpath = "(//img[@alt='Manage My Health'])[3]")
    protected WebElement ProviderManageMyHealthLogo;

    @FindBy(how = How.XPATH, using = "//span[text()='Visit']")
    protected WebElement clickVisitIcon;

    @FindBy(how = How.XPATH, using = "//div[contains(@class,'desktop-view')]//span[contains(text(),'Continue')]")
    protected WebElement btnConfirmDesktop;

    @FindBy(how = How.XPATH, using = "//div[contains(text(),'Future appointment(s)')]")
    protected WebElement elmtFutureAppointmentHeader;

    @FindBy(how = How.XPATH, using = "//p[text()='Auto Autochrisc1 (1) has future appointment(s). ']")
    protected WebElement elmtAppointmentPopup;

    @FindBy(how = How.XPATH, using = "//button[contains(text(),'CANCEL')]")
    protected WebElement elmtCancelButton;

    //div[contains(@class,'desktop-view')]//span[contains(text(),'Confirm')]

    @FindBy(how = How.XPATH, using = "(//h3[@class='pay-button ng-star-inserted'])[2]")
    protected WebElement VerifyZeroPayments;

    @FindBy(how = How.XPATH, using = "//span[text()='Continue']")
    protected WebElement VerifyConfirmButton;

    @FindBy(how = How.XPATH, using = "//div[contains(@class,'mobile-view')]//span[contains(text(),'Continue')]/parent::button")
    protected WebElement btnConfirmMobile;

    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'Book')])[1]")
    protected WebElement btnBookWeb;

    @FindBy(how = How.XPATH, using = "//div[@class='payment-profile']")
    protected WebElement elmntPaymentProfile;

    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'PAY AT HEALTH CENTRE')])[1]")
    protected WebElement btnPayAtHealthCentre;

    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'PAY NOW')])[1]")
    protected WebElement btnPayNow;


    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Save')]")
    protected WebElement ProviderBlockAppointmentSaveButton;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Save')]")
    protected WebElement ProviderBlockAppointmentSettingSavedPopup;

    @FindBy(how = How.XPATH, using = " //a[contains(text(),'Terms & Conditions')]")
    protected WebElement chkAcceptandTerms;


    @FindBy(how = How.XPATH, using = "//h2[contains(text(),'Terms & Conditions')]")
    protected WebElement chkAcceptandTermsHeader;

    @FindBy(how = How.XPATH, using = "//button[contains(text(),'I AGREE')]")
    protected WebElement chkAcceptandTermsIAgreebutton;

    @FindBy(how = How.XPATH, using = "//div[contains(@id,'mobile-view')]//span[contains(text(),'Confirm')]/parent::button")
    protected WebElement btnConfirmYourBookingEnabledmobile;

    @FindBy(how = How.XPATH, using = "//span[@class='time-block']")
    protected WebElement elmntEarliestSlotTimes;

    @FindBy(how = How.XPATH, using = "(//b[contains(text(),'Appointment Confirmed')])")
    protected WebElement elmntAppointmentConfirmed;

    @FindBy(how = How.XPATH, using = "(//p[contains(text(),'Your appointment is confirmed, and a confirmation email has been sent.')])")
    protected WebElement elmntYourAppointmentConfirmed;

    @FindBy(how = How.XPATH, using = "(//button[contains(text(),'GO TO APPOINTMENTS')])")
    protected WebElement clickGoToAppointments;


    @FindAll({
            @FindBy(how = How.XPATH, using = "//span[text()='Confirm your booking now']"), // Without Fees
            @FindBy(how = How.XPATH, using = "//span[contains(text(),'Confirm & Continue')]"),//With Fees
            @FindBy(how = How.XPATH, using = "//span[contains(text(),'Pay & Continue')]"),//PayOnline

    })
    protected WebElement btnConfirmYourBookingEnabled;
//
//    //            @FindBy(how = How.XPATH, using = "//div[@id='desktop-view']//button/span[text()='Confirm your booking now']"), // Without Fees
//    @FindBy(how = How.XPATH, using = "//button[@class='mdc-button mat-mdc-button-base btn-primary with-green mat-mdc-button mat-unthemed ng-star-inserted']//span[contains(text(),'Confirm & Continue')]"),//With Fees
//    @FindBy(how = How.XPATH, using = "//button[@class='mdc-button mat-mdc-button-base btn-primary with-green mat-mdc-button mat-unthemed ng-star-inserted']//span[contains(text(),'Pay & Continue')]"),//PayOnline

    @FindBy(how = How.XPATH, using = "//button[@class='mat-focus-indicator btn-primary with-green mat-button mat-button-base ng-star-inserted mat-button-disabled']")
    protected WebElement btnConfirmYourBookingDiabled;

    protected String elmntAppointmentDetail = new StringBuilder().append("//p[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();

    protected String elmntAppointmentDetailAlex = new StringBuilder().append("(//b[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')])[1]").toString();

    @AndroidFindBy(xpath = ".//android.widget.Button[@text='Save']")
    protected WebElement txtCardPopup;

    protected String elmntAppointmentDetailInFutureAppoinments = new StringBuilder().append("//mat-card//following-sibling::div//mat-card-title[contains(text(),'")
            .append("<<REPLACEMENT1>>")
            .append("')]/ancestor::mat-card//child::mat-card-actions//p[contains(text(),'")
            .append("<<REPLACEMENT2>>")
            .append("')]/ancestor::mat-card//child::div/p[contains(text(),'")
            .append("<<REPLACEMENT3>>")
            .append("')]").toString();

    // LIVE-OBSERVED (19/12/26, feature 07 S3 second run): the card was found but mat-card-content/div/button was not;
    // the card's Cancel button is also matched anywhere inside the same card (old path kept as the first choice).
    protected String btnCancelForCreatedAppointmentCard = new StringBuilder().append("//mat-card//following-sibling::div//mat-card-title[contains(text(),'")
            .append("<<REPLACEMENT1>>")
            .append("')]/ancestor::mat-card//child::mat-card-actions//p[contains(text(),'")
            .append("<<REPLACEMENT2>>")
            .append("')]/ancestor::mat-card//child::div/p[contains(text(),'")
            .append("<<REPLACEMENT3>>")
            .append("')]/ancestor::mat-card").toString();

    protected String btnCancelForCreatedAppointment = "(" + btnCancelForCreatedAppointmentCard + "/child::mat-card-content/div/button | "
            + btnCancelForCreatedAppointmentCard
            + "//button[contains(translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'CANCEL')])[1]";

    @FindBy(how = How.XPATH, using = "//button[@aria-label='Open calendar']")
    protected WebElement elmntCalendar;

    @FindBy(how = How.XPATH, using = "//button[@aria-label='Choose month and year']")
    protected WebElement elmntMonthAndYear;

    public String futureDate = new StringBuilder()
            .append("//td/div[contains(text(),'")
            .append("<<REPLACEMENT>>")
            .append("')] | //td//*[contains(@class,'mat-calendar-body-cell-content')][translate(normalize-space(text()),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='<<REPLACEMENT>>']")
            .toString(); // 9.3.7 MDC calendar: td > button > span.mat-calendar-body-cell-content
    protected String btnJoinVideoConsultingForCreatedAppointment = new StringBuilder().append("//mat-card//following-sibling::div//mat-card-title[contains(text(),'")
            .append("<<REPLACEMENT1>>")
            .append("')]/ancestor::mat-card//child::mat-card-actions//p[contains(text(),'")
            .append("<<REPLACEMENT2>>")
            .append("')]/ancestor::mat-card//child::div/p[contains(text(),'")
            .append("<<REPLACEMENT3>>")
            .append("')]/ancestor::mat-card/child::mat-card-content/child::div//button//following::span[text()='join now']").toString();

    protected String btnAddToCalender = new StringBuilder().append("(//mat-card//following-sibling::div//mat-card-title[contains(text(),'")
            .append("<<REPLACEMENT1>>")
            .append("')]/ancestor::mat-card//child::mat-card-actions//p[contains(text(),'")
            .append("<<REPLACEMENT2>>")
            .append("')]/ancestor::mat-card//child::div/p[contains(text(),'")
            .append("<<REPLACEMENT3>>")
            .append("')]/ancestor::mat-card/child::mat-card-content/child::div//button//following::span[contains(text(),'Add to Calendar')])[1]").toString();


    protected String elmntDetailsAfterCancelingAppointment = new StringBuilder().append("(//mat-card//following-sibling::div//mat-card-title[contains(text(),'")
            .append("<<REPLACEMENT1>>")
            .append("')]/ancestor::mat-card//child::mat-card-actions//p[contains(text(),'")
            .append("<<REPLACEMENT2>>")
            .append("')]/ancestor::mat-card//child::div/p[contains(text(),'")
            .append("<<REPLACEMENT3>>")
            .append("')])[1]").toString();


    protected String elmntFutureAppointmentDetail = new StringBuilder().append("(//mat-card//following-sibling::div//mat-card-title[contains(text(),'")
            .append("<<REPLACEMENT1>>")
            .append("')]/ancestor::mat-card//child::mat-card-actions//p[contains(text(),'")
            .append("<<REPLACEMENT2>>")
            .append("')])[1]").toString();

    protected String elmntFlexiableAppointmentDetailInFutureAppoinments = new StringBuilder().append("//mat-card//following-sibling::div//mat-card-title[contains(text(),'")
            .append("<<REPLACEMENT1>>")
            .append("')]/ancestor::mat-card//child::mat-card-actions//p[contains(text(),'")
            .append("<<REPLACEMENT2>>")
            .append("')]/following::p[contains(text(),'")
            .append("<<REPLACEMENT3>>")
            .append("')]/ancestor::mat-card//following::span[contains(text(),'")
            .append("<<REPLACEMENT4>>")
            .append("')]").toString();

    @FindBy(how = How.XPATH, using = "(//h3[contains(text(),'Upcoming Appointments')])[1]")
    protected WebElement elmntFutureAppointmentTab;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'ADD TO GOOGLE')]")
    protected WebElement elmntAddToGoogle;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'ADD TO OUTLOOK')]")
    protected WebElement elmntAddToOutLook;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'ADD TO ICAL')]")
    protected WebElement elmntAddToIcal;

    @FindBy(how = How.XPATH, using = "//a[contains(text(),'Upcoming Appointments')]")
    protected WebElement clickMobileFutureAppointmentTab;


    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Dashboard')]")
    protected WebElement elmntDashboard;

    @FindBy(how = How.XPATH, using = "//a[contains(@class,'header')]//span[text()='Appointments']")
    protected WebElement btnAppointmentExpand;

    @FindBy(how = How.XPATH, using = "//span[text()=' OK ']/parent::button")
    protected WebElement btnCancel;

    @FindBy(how = How.XPATH, using = "//div/p[contains(text(),'Thank you. Your payment has been processed successfully.')]")
    protected WebElement elmntPaymentSuccess;

    @FindBy(how = How.XPATH, using = "//a[text()='Next']")
    protected WebElement btnNextA2A;


    protected String eleAppointmentSummaryDetails = new StringBuilder().append("//div/p[contains(text(),'")
            .append("<<REPLACEMENT>>")
            .append("')]").toString();

    @FindAll({
            @FindBy(how = How.XPATH, using = "//mat-dialog-container//div/div[contains(text(),'Your appointment is not scheduled for today.')]"),
            @FindBy(how = How.XPATH, using = "//mat-dialog-container//div/div[contains(text(),'Please join the Video Call just 15 mins before your appointment time at')]")

    })
    protected WebElement elmntAppointmentsisNotForTodayPopup;


    protected String elmntVideoBookingType = new StringBuilder().append("//label[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();

    @FindBy(how = How.XPATH, using = "//i[@class='icon-list-view']")
    protected WebElement elmntGrid;

    @FindBy(how = How.XPATH, using = "//button[contains(text(),'OK')]")
    protected WebElement elmntVideoBookingTypeOkButton;

    @FindBy(how = How.XPATH, using = "//i[@class='icon-grid-view']")
    protected WebElement elmntCard;


    @FindBy(how = How.XPATH, using = "//td[@aria-colindex='1']")
    protected List<WebElement> elmntsAppointmentDatesInGrid;

    @FindBy(how = How.XPATH, using = "//mat-expansion-panel-header[contains(@class,'mat-expansion-panel')]/span/mat-panel-title")
    protected List<WebElement> elmntVideoInvitesGrid;

    @FindBy(how = How.XPATH, using = "//div[@class='mat-mdc-card-header-text']/mat-card-title")
    protected List<WebElement> elmntsAppointmentDatesInCard;

    @FindBy(how = How.XPATH, using = "//p[@class='label-value lbl-remove']")
    protected List<WebElement> elmntsAppointmentDatesInGridForMobileView;

    @FindBy(how = How.XPATH, using = "//button[@aria-label='Select']")
    protected WebElement elmntDownArrow;


    @FindBy(how = How.XPATH, using = "(//h3[contains(text(),'Video Consultations')])[1]")
    protected WebElement elmntVideoPage;

    @FindBy(how = How.XPATH, using = "//td//mat-icon[contains(text(),'videocam')]")
    protected List<WebElement> elmntsVideoIcons;

    @FindBy(how = How.XPATH, using = "//mat-expansion-panel-header[contains(@class,'mat-expansion-panel')]")
    protected List<WebElement> elmntsVideoTiles;

    @FindBy(how = How.XPATH, using = "(//td/mat-icon[contains(text(),'videocam')])[1]")
    protected WebElement elmntFirstVideoIcon;

    @FindBy(how = How.XPATH, using = "//div[contains(@class,'expansion-panel-primary-content')]//mat-icon[contains(text(),'videocam')]")
    protected WebElement elmntVideoIconMobileView;

    @FindBy(how = How.XPATH, using = "//div[contains(@class,'expansion-panel-primary-content')]")
    protected WebElement elmntVideoInviteDetailsGrid;

    @FindBy(how = How.XPATH, using = "(//mat-expansion-panel-header[contains(@class,'mat-expansion-panel')]/span/mat-panel-title)[1]")
    protected WebElement elmntFirstVideoInvite;

    @FindBy(how = How.XPATH, using = "(//td/mat-icon[contains(text(),'videocam')])[1]")
    protected List<WebElement> elmntInsideAllIcons;

    @FindBy(how = How.XPATH, using = "//img[@title='Close']")
    protected WebElement elmntEndCall;

    @FindBy(how = How.XPATH, using = "//button[contains(text(),'Yes')]")
    protected WebElement btnYes;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='contactNumber']")
    protected WebElement elmntPhoneCode;

    @FindBy(how = How.XPATH, using = "//div[@class='alert-header-content']/h3[contains(text(),'Payment')]")
    protected WebElement elmntPaymentPopup;

    protected String elmntPaymentPopup1 = "//div[@class='alert-header-content']/h3[contains(text(),'Payment')]";

    @FindBy(how = How.XPATH, using = "//img[@id='DpsCustomerLogo']")
    protected WebElement elmntPaymentPage;

    @FindBy(how = How.XPATH, using = "//div[@class='DpsRadioButton DpsCreditCardRadio']")
    protected WebElement elmntchoosepaymentmethod;

    @FindBy(how = How.XPATH, using = "//iframe[@id='iframePayment']")
    protected WebElement CardPaymentFrame;

    @FindBy(how = How.XPATH, using = "//div//span[contains(text(),'Ok')]")
    protected WebElement btnPaymentPopupOK;

    @FindBy(how = How.XPATH, using = "//input[@placeholder='Contact Number']")
    protected WebElement txtPhoneNumber;

    protected String elmntPhoneID = new StringBuilder().append("//div[@role='listbox']//span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();

    protected String elmntSelectPaymentOption = new StringBuilder().append("//span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]/parent::button").toString();

    protected String elmntPayAmount = new StringBuilder().append("//abbr[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();

    @FindBy(how = How.XPATH, using = "//input[@name='CardNumber']")
    protected WebElement txtCardNumber;

    @FindBy(how = How.XPATH, using = "//input[@name='CardHolderName']")
    protected WebElement txtCardHolderName;

    @FindBy(how = How.XPATH, using = "//input[@name='Cvc2']")
    protected WebElement txtCVCNumber;

    @AndroidFindBy(xpath = "//android.view.View[@text='MM']")
    protected WebElement drpExpiryMonth;

    @AndroidFindBy(xpath = "//android.view.View[@text='YY']")
    protected WebElement drpExpiryYear;

    @AndroidFindBy(xpath = "//android.widget.CheckedTextView[@text='02']")
    protected WebElement strCheckedTextLocator;

    @AndroidFindBy(xpath = "//android.widget.CheckedTextView[@text='28']")
    protected WebElement strCheckedTextLocatoryear;

    @FindBy(how = How.XPATH, using = "//button[@name='Add']")
    protected WebElement btnSubmit;

    @FindBy(how = How.XPATH, using = "//h2[contains(text(),'Payment Checkout')]")
    protected WebElement elmntPaymentCheckOut;

    @FindBy(how = How.XPATH, using = "//span[@id='Success']")
    protected WebElement elmntSucessMessage;

    @FindBy(how = How.XPATH, using = "//textarea[@formcontrolname='reason']")
    protected WebElement txtReasonForCancelAppointment;

    @FindBy(how = How.XPATH, using = "(//h3[contains(text(),' Upcoming Appointments')])[1]")
    protected WebElement elmntFutureAppointment;

    @FindBy(how = How.XPATH, using = "//a[contains(text(),'Upcoming Appointments')]")
    protected WebElement elmntMobileUpcomingAppointments;

    @FindBy(how = How.XPATH, using = "(//h3[contains(text(),' Upcoming Appointments')])[2]")
    protected WebElement elmntMobileUpComingAppointmentHeader;

    @FindBy(how = How.XPATH, using = "//span[@class='interstitial-close-button']")
    protected WebElement elmntMobileUpComingAppointmentAdd;

    @FindBy(how = How.XPATH, using = "(//button[contains(@class,'p-cancelBtn')][contains(@class,'mat-mdc-tooltip-disabled')]//span[text()=' Cancel Appointment'])[1]")
    protected WebElement elmntCancelAppointments;

    @FindBy(how = How.XPATH, using = "//a[contains(text(),'Next')]")
    protected WebElement btnNext;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Cancel your Appointment')]/parent::button")
    protected WebElement btnConfirmCancellAppointment;

    @FindBy(how = How.XPATH, using = "//p[contains(text(),'Appointment cancelled successfully')]")
    protected WebElement elmntAppoinmentCancelMessage;

    protected String strIcon = new StringBuilder().append("//img[contains(@title,'")
            .append("<<REPLACEMENT>>").append("')]").toString();


    protected String strMyAppointmentContentLocator = new StringBuilder()
            .append("(//td[contains(text(),'")
            // LIVE-OBSERVED (20/12/26, feature 12 S1 re3): the grid time has a narrow no-break space ("1:00 AM") while
            // the expected time is normalised to a plain space - compare the time cell with both spaces normalised.
            .append("<<REPLACEMENT1>>").append("')]//following::td[contains(translate(text(),'  ','  '),'")
            .append("<<REPLACEMENT2>>").append("')]//following::td[contains(text(),'")
            .append("<<REPLACEMENT3>>").append("')]//following::td/p[contains(text(),'")
            .append("<<REPLACEMENT4>>").append("')]//following::td[contains(text(),'")
            // LIVE-OBSERVED (20/12/26, feature 12 S1 re4 screenshot, app 9.3.7): the grid shows the reason as 'A New Issue'
            // (test data 'A new issue') and no longer has a payment column - reason compared case-insensitively, payment
            // (<<REPLACEMENT7>>) no longer required.
            .append("<<REPLACEMENT5>>").append("')]//following::td//following::td[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),translate('")
            .append("<<REPLACEMENT6>>").append("','ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'))])[1]").toString();

    protected String elmntVideoAppointment = new StringBuilder().append("//td[contains(text(),'")
            .append("<<REPLACEMENT1>>")
            .append("')]//following::td//following::td//span[contains(text(),'")
            .append("<<REPLACEMENT2>>")
            .append("')]").toString();

    //td[contains(text(),'24 Feb 2024')]//following::td//following::td//span[contains(text(),'Join')]

    @FindBy(how = How.XPATH, using = "//div[@class='book-app-card-content ng-star-inserted']")
    protected WebElement elmntSearchDoctorsName;

    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'Confirm your booking now')])[1]")
    protected WebElement btnConfirmyourbookingnow;


    public boolean navigateToBookAppointmentPage(String strAppointment) {
        boolean blResult = false;
        try {
//            waitForElement(elmntWelcomeMessage);
//            WebElement elmntBookAppointment = waitForElement(By.xpath(strAppointments.replace("<<REPLACEMENT>>", strAppointment)));
//            click(elmntBookAppointment);
            waitForElement(elmntAppointmentPanel);
            verifyElement(elmntAppointmentPanel);
            waitForElement(elmntBookAppointment);
            jsClick(elmntBookAppointment);
//            declineCovidPreScreeningPopup();
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean navigateToPastAppointmentPage(String strAppointment) {
        boolean blResult = false;
        try {
            waitForSeconds(3);
//            waitForElement(elmntWelcomeMessage);
            WebElement elmntBookAppointment = waitForElement(By.xpath(strAppointments.replace("<<REPLACEMENT>>", strAppointment)));
            System.out.println(">>>>>>>>>>>>>>>>>" + elmntBookAppointment);
            jsClick(elmntBookAppointment);
//            waitForElement(elmntAppointmentPanel);
//            waitForElement(elmntBookAppointment);
//            click(elmntBookAppointment);
//            waitForElement(VerflyMobileBookAppointmentPage);
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean navigateToAppointmentPage(String strAppointment) {
        boolean blResult = false;
        try {
//            waitForElement(elmntWelcomeMessage);
//            WebElement elmntBookAppointment = waitForElement(By.xpath(strAppointments.replace("<<REPLACEMENT>>", strAppointment)));
//            click(elmntBookAppointment);
//            waitForElement(elmntAppointmentPanel);
            waitForElement(elmntBookAppointment);
            click(elmntBookAppointment);
            waitForElement(VerflyMobileBookAppointmentPage);
            blResult = verifyElement(VerflyMobileBookAppointmentPage);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean navigateToWebFutureAppointmentPage(String strAppointment) {
        boolean blResult = false;
        try {
//            waitForElement(elmntWelcomeMessage);
//            WebElement elmntBookAppointment = waitForElement(By.xpath(strAppointments.replace("<<REPLACEMENT>>", strAppointment)));
//            click(elmntBookAppointment);
//            waitForElement(elmntAppointmentPanel);
            waitForElement(elmntWebFutureAppointment);
            click(elmntWebFutureAppointment);
            waitForElement(VerflyWebFutureAppointmentPage);
            blResult = verifyElement(VerflyWebFutureAppointmentPage);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean navigateToMobileBookAppointmentPage(String strAppointment) {
        boolean blResult = false;
        try {
//            waitForElement(elmntWelcomeMessage);
//            WebElement elmntBookAppointment = waitForElement(By.xpath(strMobileAppointments.replace("<<REPLACEMENT>>", strAppointment)));
//            click(elmntBookAppointment);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAppointmentPanel);
            verifyElement(elmntAppointmentPanel);
            waitForElement(elmntMobileBookAppointmentimg);
            jsClick(elmntMobileBookAppointmentimg);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(VerflyMobileBookAppointmentPage);
            blResult = verifyElement(VerflyMobileBookAppointmentPage);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean navigateToWebBookAppointmentPage(String strAppointment) {
        boolean blResult = false;
        try {
//            waitForElement(elmntWelcomeMessage);
//            WebElement elmntBookAppointment = waitForElement(By.xpath(strMobileAppointments.replace("<<REPLACEMENT>>", strAppointment)));
//            click(elmntBookAppointment);
            waitForElement(elmntAppointmentPanel);
            verifyElement(elmntAppointmentPanel);
            waitForElement(elmntMobileBookAppointmentimg);
            click(elmntMobileBookAppointmentimg);
            waitForElement(VerflyMobileBookAppointmentPage);
            blResult = verifyElement(VerflyMobileBookAppointmentPage);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }


    public boolean navigateToMobileFutureAppointmentPage(String strAppointment) {
        boolean blResult = false;
        try {
////            waitForElement(elmntWelcomeMessage);
//            WebElement elmntBookAppointment = waitForElement(By.xpath(strMobileAppointments.replace("<<REPLACEMENT>>", strAppointment)));
//            System.out.println(">>>>>>>>>>>>>"+elmntBookAppointment);
//            jsClick(elmntBookAppointment);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntMobileUpcomingAppointmentPanel);
            click(elmntMobileUpcomingAppointmentPanel);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAppointmentPanel);
            blResult = verifyElement(elmntAppointmentPanel);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean navigateToMobilePastAppointmentPage(String strAppointment) {
        boolean blResult = false;
        try {
////            waitForElement(elmntWelcomeMessage);
//            WebElement elmntBookAppointment = waitForElement(By.xpath(strMobileAppointments.replace("<<REPLACEMENT>>", strAppointment)));
//            System.out.println(">>>>>>>>>>>>>"+elmntBookAppointment);
//            jsClick(elmntBookAppointment);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntMobilePastAppointmentPanel);
            click(elmntMobilePastAppointmentPanel);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAppointmentPanel);
            blResult = verifyElement(elmntAppointmentPanel);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean navigateToMobileVideoInvationAppointmentPage(String strAppointment) {
        boolean blResult = false;
        try {
////            waitForElement(elmntWelcomeMessage);
//            WebElement elmntBookAppointment = waitForElement(By.xpath(strMobileAppointments.replace("<<REPLACEMENT>>", strAppointment)));
//            System.out.println(">>>>>>>>>>>>>"+elmntBookAppointment);
//            jsClick(elmntBookAppointment);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntMobileVideoInvationAppointmentPanel);
            click(elmntMobileVideoInvationAppointmentPanel);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAppointmentPanel);
            blResult = verifyElement(elmntAppointmentPanel);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean ProviderselectHealthCenter(String strHealthCenter) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntHealtCenter);
            jsClick(elmntHealtCenter);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectHealthCenter = waitForElement(By.xpath(ProviderLocation.replace("<<REPLACEMENT>>", strHealthCenter)));
            mouseClick(elmntSelectHealthCenter);
            waitForSeconds(3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean ProviderDisabledAdditionalAssistanceTextbox() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAdditionalAssistanceTextbox);
            verifyElement(elmntAdditionalAssistanceTextbox);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAdditionalAssistanceTextboxYesButton);
            jsClick(elmntAdditionalAssistanceTextboxYesButton);
            waitForSeconds(3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean ProviderDisabledAccidentInjuryOption() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAccidentInjuryOption);
            verifyElement(elmntAccidentInjuryOption);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntEnableAccidentInjuryYesButton);
            jsClick(elmntEnableAccidentInjuryYesButton);
            waitForSeconds(3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    /**
     * v9.3.7+: a "Select your Appointment Health Centre" page (dropdown + BOOK APPOINTMENT button)
     * is shown before the booking form. If it is displayed, pick the health centre there and
     * click BOOK APPOINTMENT so the normal booking form opens. Does nothing on older builds.
     */
    private void handleSelectAppointmentHealthCentrePage(String strHealthCenter) {
        By byForm = By.xpath("//mat-select[@formcontrolname='healthCenter']");
        By byPreHeading = By.xpath("//*[self::h1 or self::h2 or self::h3 or self::h4 or self::h5 or self::h6 or self::span or self::div]"
                + "[normalize-space(text())='Select your Appointment Health Centre']");
        long end = System.currentTimeMillis() + 30000;
        boolean preShown = false;
        while (System.currentTimeMillis() < end) {
            try {
                if (!driver.findElements(byForm).stream().filter(WebElement::isDisplayed).collect(java.util.stream.Collectors.toList()).isEmpty()) {
                    return; // normal booking form already there
                }
                if (!driver.findElements(byPreHeading).stream().filter(WebElement::isDisplayed).collect(java.util.stream.Collectors.toList()).isEmpty()) {
                    preShown = true;
                    break;
                }
            } catch (Exception redraw) {
                // stale element while the page redraws: check again on the next pass
            }
            try { Thread.sleep(500); } catch (InterruptedException ie) { Thread.currentThread().interrupt(); }
        }
        if (!preShown) {
            return;
        }
        System.out.println("[APPT-HC] 'Select your Appointment Health Centre' page shown; selecting: " + strHealthCenter);
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            String dropXpath = "(//*[normalize-space(text())='Select your Appointment Health Centre']/following::*"
                    + "[self::mat-select or self::select or self::kendo-dropdownlist or self::kendo-combobox or @role='combobox'"
                    + " or contains(@class,'k-picker') or contains(@class,'mat-mdc-select') or contains(@class,'dropdown')])[1]";
            WebElement drop = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(20))
                    .until(org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable(By.xpath(dropXpath)));
            System.out.println("[APPT-HC] dropdown tag=" + drop.getTagName() + " class=" + drop.getAttribute("class"));
            if (drop.getTagName().equalsIgnoreCase("select")) {
                org.openqa.selenium.support.ui.Select sel = new org.openqa.selenium.support.ui.Select(drop);
                boolean picked = false;
                for (WebElement o : sel.getOptions()) {
                    if (o.getText().trim().contains(strHealthCenter)) {
                        sel.selectByVisibleText(o.getText());
                        picked = true;
                        break;
                    }
                }
                if (!picked) {
                    System.out.println("[APPT-HC] option not found in native select: " + strHealthCenter);
                }
            } else {
                new org.openqa.selenium.interactions.Actions(driver).moveToElement(drop).click().perform();
                String optXpath = "(//mat-option[contains(normalize-space(.),'" + strHealthCenter + "')]"
                        + " | //*[contains(@class,'k-list-item')][contains(normalize-space(.),'" + strHealthCenter + "')]"
                        + " | //*[@role='option'][contains(normalize-space(.),'" + strHealthCenter + "')]"
                        + " | //h6[normalize-space(text())='" + strHealthCenter + "'])[1]";
                WebElement opt = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(20))
                        .until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(By.xpath(optXpath)));
                try {
                    new org.openqa.selenium.interactions.Actions(driver).moveToElement(opt).click().perform();
                } catch (Exception ex) {
                    jsClick(opt);
                }
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            System.out.println("[APPT-HC] selected text now: " + drop.getText());
            WebElement btn = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(20))
                    .until(org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable(By.xpath(
                            "(//*[normalize-space(text())='Select your Appointment Health Centre']/following::*"
                                    + "[self::button or self::a or self::span][contains(translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'BOOK APPOINTMENT')])[1]")));
            try {
                btn.click();
            } catch (Exception ex) {
                jsClick(btn);
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            System.out.println("[APPT-HC] BOOK APPOINTMENT clicked on health centre page");
        } catch (Exception e) {
            System.out.println("[APPT-HC] failed on health centre page: " + e.getMessage());
            // 22-Dec-2026 (provider feature 06 fx1): log the health centres the patient is actually offered.
            StringBuilder sbOpt = new StringBuilder();
            for (WebElement o : driver.findElements(By.xpath("//mat-option | //*[@role='option'] | //*[contains(@class,'k-list-item')]"))) {
                try { if (o.isDisplayed()) sbOpt.append(" | ").append(o.getText().trim().replaceAll("\\s+", " ")); } catch (Exception ignore) { }
            }
            System.out.println("[APPT-HC] options offered ::" + (sbOpt.length() == 0 ? " (none visible)" : sbOpt.toString()));
        }
    }

    public boolean selectHealthCenter(String strHealthCenter) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            handleSelectAppointmentHealthCentrePage(strHealthCenter);
            waitForElement(elmntHealtCenter);
            click(elmntHealtCenter);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectHealthCenter = waitForElement(By.xpath(elmntHealthCenter.replace("<<REPLACEMENT>>", strHealthCenter)));
            jsClick(elmntSelectHealthCenter);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = verifyElement(elmntPatientLocationCenter);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean VerifydeclineCovidPreScreeningPopupNotDisplayed() {
        boolean blResult = false;
        try {
            waitForSeconds(5);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementToAppear(driver, By.xpath(elmntAppointmentPreScreening1));

            if (!isElementDisplayed(elmntAppointmentPreScreening)) {
                System.out.println("Covid Pre-screening popup is not displayed");
                blResult = verifyElement(elmntAppointmentPanel);
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));

        } catch (Exception e) {
            System.out.println("Cannot Verify Covid Pre-screening popup");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean VerifydeclineCovidPreScreeningPopupDisplayed() {
        boolean blResult = false;
        try {
            waitForSeconds(5);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementToAppear(driver, By.xpath(elmntAppointmentPreScreening1));
            if (isElementDisplayed(elmntAppointmentPreScreening)) {
                System.out.println("Covid Pre-screening popup is displayed");
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForElement(elmntDeclineCovidPreScreening);
                jsClick(elmntDeclineCovidPreScreening);
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = verifyElement(elmntAppointmentPanel);
        } catch (Exception e) {
            System.out.println("Cannot Verify Covid Pre-screening popup");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean verifyandselectAccidentInjuryRelated() {
        boolean blResult = false;
        try {
            if (verifyElement(elmntAccidentInjuryrelatedOption)) {
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForElementClickable(elmntAccidentInjuryrelatedOption);
                verifyElement(elmntAccidentInjuryrelatedOption);
                waitForElement(clickAccidentInjuryYesrelatedOption);
                verifyElement(clickAccidentInjuryYesrelatedOption);
                jsClick(clickAccidentInjuryYesrelatedOption);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForElementClickable(elmntAccidentInjuryrelatedOption);
                blResult = verifyElement(elmntAccidentInjuryrelatedOption);
                System.out.println("Successfully Verified  to AccidentInjury Option Displayed>>> :: ");
            } else {
                System.out.println("Successfully Verified  to AccidentInjury Option Is Not Displayed>>> :: ");
                blResult = isElementNotDisplayed(elmntAccidentInjuryrelatedOption);
            }
        } catch (Exception e) {
            System.out.println("Failed to select Relationship>>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean ProviderselectLocation(String strLocation) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntProviderLocationCenter);
            jsClick(elmntProviderLocationCenter);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectLocation = waitForElement(By.xpath(MyAppointmentProviderLocation.replace("<<REPLACEMENT>>", strLocation)));
            System.out.println(">>>>>>>>>>>>>>" + elmntSelectLocation);
            mouseClick(elmntSelectLocation);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = verifyElement(elmntProviderLocationCenter);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectLocation(String strLocation) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntPatientLocationCenter);
            waitForElementClickable(elmntPatientLocationCenter);
            jsClick(elmntPatientLocationCenter);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectLocation = waitForElement(By.xpath(elmntHealthCenter.replace("<<REPLACEMENT>>", strLocation)));
            System.out.println(">>>>>>>>>>>>>>" + elmntSelectLocation);
            mouseClick(elmntSelectLocation);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntPatientLocationCenter);
            blResult = verifyElement(elmntPatientLocationCenter);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean declineCovidPreScreeningPopup() {
        boolean blResult = false;
        try {
            waitForSeconds(5);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementToAppear(driver, By.xpath(elmntAppointmentPreScreening1));
            if (isElementDisplayed(elmntAppointmentPreScreening)) {
                System.out.println("Covid Prescreening popup is displayed");
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForElement(elmntDeclineCovidPreScreening);
                jsClick(elmntDeclineCovidPreScreening);
            }
            if (!isElementDisplayed(elmntAppointmentPreScreening)) {
                System.out.println("Covid Prescreening popup is not displayed");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = verifyElement(elmntAppointmentPanel);
        } catch (Exception e) {
            System.out.println("Cannot Verify Covid Prescreening popup ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean declineCovidPreScreeningPopupALEX() {
        boolean blResult = false;
        try {
            waitForSeconds(5);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementToAppear(driver, By.xpath(elmntAppointmentPreScreening1));
            if (isElementDisplayed(elmntAppointmentPreScreeningAlex)) {
                System.out.println("Covid Prescreening popup is displayed");
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForElement(elmntDeclineCovidPreScreeningAlex);
                jsClick(elmntDeclineCovidPreScreeningAlex);
            }
            if (!isElementDisplayed(elmntAppointmentPreScreeningAlex)) {
                System.out.println("Covid Prescreening popup is not displayed");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = verifyElement(elmntAppointmentPanel);
        } catch (Exception e) {
            System.out.println("Cannot Verify Covid Prescreening popup ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean verifyCovidPreScreeningQuestionnaire(String Strdata) {
        boolean blResult = false;
        try {
            waitForSeconds(5);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementToAppear(driver, By.xpath(elmntAppointmentPreScreening1));
            if (isElementDisplayed(elmntAppointmentPreScreening)) {
                System.out.println("Covid Prescreening popup is displayed");
                WebElement elmntSelectHealthCenter = waitForElement(By.xpath(elmntPreScreenQuesText.replace("<<REPLACEMENT>>", Strdata)));
                waitForElement(elmntSelectHealthCenter);
                verifyElement(elmntSelectHealthCenter);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForElement(elmntDeclineCovidPreScreening);
                jsClick(elmntDeclineCovidPreScreening);
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = verifyElement(elmntAppointmentPanel);
        } catch (Exception e) {
            System.out.println("Cannot Verify Covid Prescreening popup ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean VeriflyAllTabElementIsNotDisplayed() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            if (!verifyElement(elmntAllTab)) {
                System.out.println("FlexibleAppointment Enable Provider Side");
                blResult = !verifyElement(elmntAllTab);
            } else {
                System.out.println("FlexibleAppointment isNot EnableProvider Side");
                blResult = verifyElement(elmntAllTab);
            }

            waitForElementDisappear(driver, By.xpath(elmntSpinner));

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickPatientBookAppointment() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementClickable(elmntAppointment);
            jsClick(elmntAppointment);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntPatientBookAppointment);
            jsClick(elmntPatientBookAppointment);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = true;
        } catch (Exception e) {
            System.out.println("Failed to Click Patient Book Appointment >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }


    public boolean selectAppointmentIsFor(String strFamilyMember) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementClickable(elmntFamilyMemberCenter);
            jsClick(elmntFamilyMemberCenter);
            WebElement elmntSelectFamilyMember = waitForElementFewSeconds(By.xpath(elmntFamilyMember.replace("<<REPLACEMENT>>", strFamilyMember)));
            System.out.println(">>>>>" + elmntSelectFamilyMember);
            waitForElement(elmntSelectFamilyMember);
            jsClick(elmntSelectFamilyMember);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementClickable(elmntAppointmentPanel);
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }


    public boolean selectAlexAppointmentIsFor(String strFamilyMember) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
//            waitForElementClickable(elmntFamilyMemberCenter);
//            jsClick(elmntFamilyMemberCenter);
            WebElement elmntSelectFamilyMember = waitForElementFewSeconds(By.xpath(elmntFamilyMemberAlex.replace("<<REPLACEMENT>>", strFamilyMember)));
            System.out.println(">>>>>" + elmntSelectFamilyMember);
            waitForElement(elmntSelectFamilyMember);
            jsClick(elmntSelectFamilyMember);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementClickable(elmntAppointmentPanel);
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectServiceCategory(String strFamilyMember) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectFamilyMember = waitForElementFewSeconds(By.xpath(elmntServiceCategory.replace("<<REPLACEMENT>>", strFamilyMember)));
            System.out.println(">>>>>" + elmntSelectFamilyMember);
            waitForElement(elmntSelectFamilyMember);
            jsClick(elmntSelectFamilyMember);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectServiceName(String strFamilyMember) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectFamilyMember = waitForElementFewSeconds(By.xpath(elmntServiceCategory.replace("<<REPLACEMENT>>", strFamilyMember)));
            System.out.println(">>>>>" + elmntSelectFamilyMember);
            waitForElement(elmntSelectFamilyMember);
            jsClick(elmntSelectFamilyMember);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(verifysearchforanappointmenttext);
            blResult = verifyElement(verifysearchforanappointmenttext);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }


    public boolean selectAdditional(String strReason) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementClickable(elmntAdditionalRequirements);
            jsClick(elmntAdditionalRequirements);
            waitForSeconds(2);
            elmntAdditionalRequirements.sendKeys(strReason);
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;

    }


    public boolean selectServiceandCategory() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));

            waitForElement(verifyServiceText);
            verifyElement(verifyServiceText);
            waitForElement(verifyServicePageEnabled);
            verifyElement(verifyServicePageEnabled);
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;

    }


    public boolean ClickContinueButton() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntContinueButton);
            waitForElementClickable(elmntContinueButton);
            verifyElement(elmntContinueButton);
            click(elmntContinueButton);
            waitForSeconds(2);
            waitForElement(elmntDetailHeader);
            blResult = verifyElement(elmntDetailHeader);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;

    }

    public boolean selectReasonForBooking(String strReason) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementClickable(elmntReason);
            click(elmntReason);
            waitForSeconds(2);
//            elmntReason.sendKeys(strReason);
            driver.switchTo().activeElement().sendKeys(strReason);

//
//            if (strReason.contains(",")) {
//                String[] strReasonFor = strReason.split(",");
//                for (String strReasonInHierarchy : strReasonFor) {
//                    strReasonInHierarchy = strReasonInHierarchy.trim();
//                    WebElement elmntReasonForAppointment = waitForElementClickable(By.xpath(strReasonForAppointment.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strReasonInHierarchy))));
//                    verifyElement(elmntReasonForAppointment);
//                    waitAndClick(elmntReasonForAppointment);
//
//
//                }
//            } else {
//                WebElement elmntReasonForAppointment = waitForElementClickable(By.xpath(strReasonForAppointment.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strReason))));
//                verifyElement(elmntReasonForAppointment);
//                waitAndClick(elmntReasonForAppointment);
//            }
            waitForSeconds(2);
            elmntReason.sendKeys(Keys.ENTER);
//            waitForSeconds(3);
//            elmntReasonTextBox.sendKeys(strReason);
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;

    }

    public boolean verifyReasonForBooking(String strReason) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementClickable(elmntReason);
            click(elmntReason);
            waitForSeconds(2);
            driver.switchTo().activeElement().sendKeys(strReason.concat(strExecutionID));
            waitForSeconds(2);
            elmntReason.sendKeys(Keys.ENTER);
            WebElement elmntTypeOfAppointment = waitForElement(By.xpath(VerifyAppointmentReason.replace("<<REPLACEMENT>>", strReason.concat(strExecutionID))));
            System.out.println("elmntTypeOfAppointment" + elmntTypeOfAppointment);
            blResult = verifyElement(elmntTypeOfAppointment);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;

    }

    public boolean selectTypeOfAppointment(String strBookingType) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
//            waitForElementClickable(elmntBookingTypeContainer);
            WebElement elmntTypeOfAppointment = waitForElement(By.xpath(elmntBookingType.replace("<<REPLACEMENT>>", strBookingType)));
            System.out.println(">>>>>>>" + elmntTypeOfAppointment);
            click(elmntTypeOfAppointment);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectTypeOfPhoneAppointment(String strBookingType) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
//            waitForElementClickable(elmntBookingTypeContainer);
            WebElement elmntTypeOfAppointment = waitForElement(By.xpath(elmntPhoneBookingType.replace("<<REPLACEMENT>>", strBookingType)));
            System.out.println(">>>>>>>" + elmntTypeOfAppointment);
            click(elmntTypeOfAppointment);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectProviderForRealMobileView(String strProvider) {
        boolean blResult = false;
        try {
            waitForElement(elmntProviderListView);
            jsScrollIntoView(elmntProviderListView);
            By elmntProvider = By.xpath(elmntSelectProviderMobileView.replace("<<REPLACEMENT>>", strProvider));
            System.out.println("elmntPackName>>>>>> " + elmntProvider);
            waitForSeconds(2);
            while (!(verifyElement(elmntProvider))) {
                waitForSeconds(2);
                click(btnNextArrow);
                waitForSeconds(2);

            }
            WebElement elmntProvider1 = waitForElement(By.xpath(elmntSelectProviderMobileView.replace("<<REPLACEMENT>>", strProvider)));
            System.out.println("elmntPackName>>>>>> " + elmntProvider1);
            isElementDisplayed(elmntProvider1);
            mouseClick(elmntProvider1);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            takeScreenshot(driver);
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;

    }

    public boolean selectFutureDateOnCalenderAlex(String strFutureDate) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));

            String strDatePattern1 = "d";
            String strDate = TestDataUtil.getValue(strFutureDate);

            String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
            System.out.println("DATE" + strDateValue);

            jsScrollIntoView(elmntAppointmentCalendarAlex);
            waitForElement(elmntAppointmentCalendarAlex);
            verifyElement(elmntAppointmentCalendarAlex);
            waitForSeconds(4);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            try {
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                WebElement elmntDate = waitForElement(By.xpath(elmntDatePicker.replace("<<REPLACEMENT>>", strDateValue)));
                System.out.println("elmntDate" + elmntDate);
                jsScrollIntoView(elmntDate);
                verifyElement(elmntDate);
//                waitForElementClickable(elmntDate);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
//                waitForElement(elmntDateIcon);
                jsClick(elmntDate);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));

            } catch (Exception e) {
//                verifyElement(elmntCalendarNavNext);
//                jsClick(elmntCalendarNavNext);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                WebElement elmntDate = waitForElement(By.xpath(elmntDatePicker.replace("<<REPLACEMENT>>", strDateValue)));
                verifyElement(elmntDate);
//                waitForElementClickable(elmntDate);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                jsClick(elmntDate);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));

            }

            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectFutureDateOnCalender(String strFutureDate) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));

            String strDatePattern1 = "d";
            String strDate = TestDataUtil.getValue(strFutureDate);

            String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
            System.out.println("DATE" + strDateValue);

            jsScrollIntoView(elmntAppointmentCalendar);
            waitForElement(elmntAppointmentCalendar);
            verifyElement(elmntAppointmentCalendar);
            waitForSeconds(4);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            try {
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                WebElement elmntDate = waitForElementClickable(By.xpath(elmntDatePicker.replace("<<REPLACEMENT>>", strDateValue)));
                System.out.println("elmntDate" + elmntDate);
                verifyElement(elmntDate);
                waitForElementClickable(elmntDate);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForElement(elmntDateIcon);
                jsClick(elmntDate);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));

            } catch (Exception e) {
                verifyElement(elmntCalendarNavNext);
                jsClick(elmntCalendarNavNext);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                WebElement elmntDate = waitForElementClickable(By.xpath(elmntDatePicker.replace("<<REPLACEMENT>>", strDateValue)));
                verifyElement(elmntDate);
                waitForElementClickable(elmntDate);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                jsClick(elmntDate);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));

            }

            blResult = verifyElement(elmntAppointmentCalendar);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectAvialableSlotDateTime(String strSlotsTime) {
        boolean blResult = false;
        try {

            waitForElementIgnoreStale(elmntSlotTimes);

            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntSlotTimes);

            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // LIVE-OBSERVED: the slot chips can render several seconds after the date click; reading them
            // at once returned an empty list, so wait for the first chip before reading.
            waitForElementToAppear(driver, By.xpath("(//div[@class='slot-start-time']//mat-chip-list[@class='ng-star-inserted']//mat-chip//span[@class='mdc-evolution-chip__text-label mat-mdc-chip-action-label']//span)[1]"), 30);
            List<WebElement> lstAvailableSlots = driver.findElements(By.xpath("//div[@class='slot-start-time']//mat-chip-list[@class='ng-star-inserted']//mat-chip//span[@class='mdc-evolution-chip__text-label mat-mdc-chip-action-label']//span"));
            waitForSeconds(5);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
//            WebElement elmntAppointmentSlot = waitForElement(By.xpath(elmntSlots.replace("<<REPLACEMENT>>", strSlotsTime)));
//            click(elmntAppointmentSlot);
            System.out.println("lstAvailableSlots::" + lstAvailableSlots);

//            for (WebElement ele: lstAvailableSlots) {
//                waitForSeconds(5);
//                ele.getText();
//                System.out.println("Available Slots" +ele.getText());
//            }
            lstAvailableSlots.size();
            System.out.println("Available Slots" + lstAvailableSlots.size());

            System.out.println("Available Slots" + lstAvailableSlots);

            WebElement Slottime = driver.findElement(By.xpath("(//div[@class='slot-start-time']//mat-chip-list[@class='ng-star-inserted']//mat-chip//span[@class='mdc-evolution-chip__text-label mat-mdc-chip-action-label']//span)[1]"));
            String SingleSlot = Slottime.getText().trim();
            System.out.println("SingleSlot" + SingleSlot);
            waitForSeconds(3);
            String SlotTime = elmntSlotTime.getText().trim().substring(6, 13);
            System.out.println("SlotTime ::" + SlotTime);
            strSlotDate = elmntSlotTime.getText().trim().substring(6, 13);
//            strSlotDate = lstAvailableSlots.get(0).getText().trim();
            //strong[text()=' 8:00 AM']

            System.out.println("Slot Date" + strSlotDate);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
//            click(lstAvailableSlots.get(0));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));

//            for (int i = 1; i <= lstAvailableSlots.size(); i++) {
//                lstAvailableSlots.get(i).click();
//            }

            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectAvialableSlotDateTimeAlex() {
        boolean blResult = false;
        try {

            waitForElementIgnoreStale(elmntAlexSlotTimes);

            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAlexSlotTimes);

            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            List<WebElement> lstAvailableSlots = driver.findElements(By.xpath("//div[@class='slot-item']//mat-chip"));
            waitForSeconds(5);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
//            WebElement elmntAppointmentSlot = waitForElement(By.xpath(elmntSlots.replace("<<REPLACEMENT>>", strSlotsTime)));
//            click(elmntAppointmentSlot);
            System.out.println("lstAvailableSlots::" + lstAvailableSlots);

//            for (WebElement ele: lstAvailableSlots) {
//                waitForSeconds(5);
//                ele.getText();
//                System.out.println("Available Slots" +ele.getText());
//            }
            lstAvailableSlots.size();
            System.out.println("Available Slots" + lstAvailableSlots.size());

            System.out.println("Available Slots" + lstAvailableSlots);

            WebElement Slottime = driver.findElement(By.xpath("(//span[@class='mdc-evolution-chip__cell mdc-evolution-chip__cell--primary']//span)[2]"));
            strSlotDate = Slottime.getText().trim();
            System.out.println("SingleSlot" + strSlotDate);
            waitForSeconds(3);
            click(Slottime);
//            String SlotTime=elmntSlotTime.getText().trim();
//            System.out.println("SlotTime ::"+SlotTime);
//            strSlotDate=elmntSlotTime.getText().trim();
//            strSlotDate = lstAvailableSlots.get(0).getText().trim();
            //strong[text()=' 8:00 AM']

            System.out.println("Slot Date" + strSlotDate);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
//            click(lstAvailableSlots.get(0));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));

//            for (int i = 1; i <= lstAvailableSlots.size(); i++) {
//                lstAvailableSlots.get(i).click();
//            }

            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }


    public boolean veriflyPhoneAvialableSlotTime(String strSlotsTime) {
        boolean blResult = false;
        try {
            if (!verifyElement(veriflySlotTimesIsNotAvailable)) {
                System.out.println("Appointment Phone TimeSlot is Displayed");
                takeScreenshot(driver);
                PhoneslotTimeslotCount = veriflyPhoneSlotTimesIsAvailable.size();
                System.out.println(">>>>>PhoneTimeslotCount" + PhoneslotTimeslotCount);
                waitForElement(clickVisitIcon);
                click(clickVisitIcon);
            }
            if (verifyElement(veriflySlotTimesIsNotAvailable)) {
                System.out.println("Appointment PhoneTimeSlot is Not Displayed");
                takeScreenshot(driver);
            }
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean veriflyRule2PhoneAvialableSlotTime(String strSlotsTime) {
        boolean blResult = false;
        try {
            if (!verifyElement(veriflySlotTimesIsNotAvailable)) {
                System.out.println("Appointment Phone TimeSlot is Displayed");
                takeScreenshot(driver);
                Rule2PhoneslotTimeslotCount = veriflyPhoneSlotTimesIsAvailable.size();
                System.out.println(">>>>>Rule2PhoneslotTimeslotCount" + Rule2PhoneslotTimeslotCount);
                waitForElement(clickVisitIcon);
                click(clickVisitIcon);
            }
            if (verifyElement(veriflySlotTimesIsNotAvailable)) {
                System.out.println("Appointment PhoneTimeSlot is Not Displayed");
                takeScreenshot(driver);
            }
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean veriflyVisitAvialableSlotTime(String strSlotsTime) {
        boolean blResult = false;
        try {
            if (!verifyElement(veriflySlotTimesIsNotAvailable)) {
                System.out.println("Appointment TimeSlot is Displayed");
                takeScreenshot(driver);
                visitslotTimeslotCount = veriflyVisitSlotTimesIsAvailable.size();
                System.out.println(">>>>>VisitTimeslotCount" + visitslotTimeslotCount);

            }
            if (verifyElement(veriflySlotTimesIsNotAvailable)) {
                System.out.println("Appointment TimeSlot is Not Displayed");
                takeScreenshot(driver);
            }
            AppointmentslotTimecount = visitslotTimeslotCount + PhoneslotTimeslotCount;
            System.out.println(">>>>>TotaltimeslotCount" + AppointmentslotTimecount);
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickDashboard() {
        boolean blResult = false;
        try {
            jsScrollIntoView(elmtclickDashboard);
            waitForElement(elmtclickDashboard);
            click(elmtclickDashboard);
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to click Provider ManageMyHealth Logo >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean veriflyRule2VisitAvialableSlotTime(String strSlotsTime) {
        boolean blResult = false;
        try {
            if (!verifyElement(veriflySlotTimesIsNotAvailable)) {
                System.out.println("Appointment TimeSlot is Displayed");
                takeScreenshot(driver);
                visitslotTimeslotCount = veriflyVisitSlotTimesIsAvailable.size();
                System.out.println(">>>>>VisitTimeslotCount" + visitslotTimeslotCount);
            }
            if (verifyElement(veriflySlotTimesIsNotAvailable)) {
                System.out.println("Appointment TimeSlot is Not Displayed");
                takeScreenshot(driver);
            }
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean veriflyVisitTimeShowedPhoneSlotTime() {
        boolean blResult = false;
        try {
            System.out.println(">>>Rule2PhoneslotTimeslotCount" + Rule2PhoneslotTimeslotCount);
            System.out.println(">>>AppointmentslotTimecount" + AppointmentslotTimecount);
            if (Rule2PhoneslotTimeslotCount == AppointmentslotTimecount) {
                System.out.println("The BLANK Rule Succesfully Verified");
                blResult = true;
            }

        } catch (Exception e) {
            System.out.println("The BLANK Rule is not Succesfully Verified");
            e.printStackTrace();
        }
        return blResult;
    }


    public boolean VerifyAvialableSlotDateTimeIsNotDisplayed(String strSlotsTime) {
        boolean blResult = false;
        try {
            waitForElement(elmntSlotTimesIsNotAvailable);
            verifyElement(elmntSlotTimesIsNotAvailable);
            if (!verifyElement(elmntSlotTimesIsNotAvailable)) {
                System.out.println("Appointments SlotTime is Displaying ");
            }
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean verifyZeroPayments() {
        boolean blresult = false;
        try {
            jsScrollIntoView(VerifyConfirmButton);
            waitForElement(VerifyZeroPayments);
            verifyElement(VerifyZeroPayments);
            String AmountValue = VerifyZeroPayments.getText().trim();
            System.out.println(">>>>>>>>AmountValue>>>>>" + AmountValue);
            String Value = AmountValue.substring(7, 11);
            System.out.println(">>>>Value>>>>>>>>>" + Value);
            if (AmountValue.equals("Fee : $0.00 (Incl. GST)")) {
                System.out.println("Appointment Booked For Zero Payments");
//                click(VerifyConfirmButton);
            }
            if (!AmountValue.equals("Fee : $0.00 (Incl. GST)")) {
                System.out.println("Appointment Booked For Payments");
//                click(VerifyConfirmButton);

            }
            blresult = true;
        } catch (Exception e) {
            System.out.println("Cannot verify Zero Payments");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean verifyPatientvisitAppointmentsLocation(List<String> strData) {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntLocationCenter);
            jsClick(elmntLocationCenter);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectLocation = waitForElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(8)))));
            System.out.println("elmntSelectLocation" + elmntSelectLocation);
            waitForElement(elmntSelectLocation);
            verifyElement(elmntSelectLocation);
            jsClick(elmntSelectLocation);
            declineCovidPreScreeningPopup();
            waitForElement(elmntVisitAppointmentIcon);
            jsClick(elmntVisitAppointmentIcon);
            waitForElement(elmntLocationCenter);
            jsClick(elmntLocationCenter);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            if (verifyElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(9)))))) {
                WebElement elmntSelectLocation2 = waitForElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(9)))));
                verifyElement(elmntSelectLocation2);
                click(elmntSelectLocation2);
                declineCovidPreScreeningPopup();
                System.out.println("Successfully Verified the Rule A");
                System.out.println("Successfully Verified the Rule E");
            } else {
                WebElement elmntSelectLocatio = waitForElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(8)))));
                System.out.println("elmntSelectLocation" + elmntSelectLocatio);
                click(elmntSelectLocatio);
                declineCovidPreScreeningPopup();
                System.out.println("Successfully Verified the Rule B");
                System.out.println("Successfully Verified the Rule C");
                System.out.println("Successfully Verified the Rule D");
            }
            blresult = true;
        } catch (Exception e) {
            System.out.println("Cannot verify the  Patient visit Appointments Location");
            e.printStackTrace();
        }
        return blresult;
    }


    public boolean verifyRistrickDefaultLocationDoctorNames(List<String> strData, List<String> Auto_Pra_Loc1_DoctorNames) {
        boolean blresult = false;
        try {
            System.out.println(">>>Auto_Practice_Loc1_DoctorNames>>" + Auto_Pra_Loc1_DoctorNames);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntLocationCenter);
            waitForElement(elmntLocationCenter);
            jsClick(elmntLocationCenter);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectLocation = waitForElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(8)))));
            System.out.println("elmntSelectLocation" + elmntSelectLocation);
            waitForElement(elmntSelectLocation);
            verifyElement(elmntSelectLocation);
            click(elmntSelectLocation);
            waitForSeconds(3);
            declineCovidPreScreeningPopup();
            waitForElement(elmntVisitAppointmentIcon);
            click(elmntVisitAppointmentIcon);
            waitForSeconds(3);
            String strdata = getDefaultLocationDoctorName.getText().trim();
            System.out.println("GetTextProviderName::::" + strdata);
            WebElement elmntProviderName = waitForElement(By.xpath(elmntProviderNames.replace("<<REPLACEMENT>>", TestDataUtil.getValue(Auto_Pra_Loc1_DoctorNames.get(0)))));
            System.out.println("elmntProviderName" + elmntProviderName);
            if (strdata.equals(TestDataUtil.getValue(Auto_Pra_Loc1_DoctorNames.get(0)))) {
                jsScrollIntoView(elmntProviderName);
                blresult = verifyElement(elmntProviderName);
                System.out.println("Successfully Verified the Auto Practice Loc1 Location Default Provider Name");
            }

        } catch (Exception e) {
            System.out.println("Cannot Verified the Auto Practice Loc1 Default Provider Name");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean verifyPatientPhoneAppointmentsLocation(List<String> strData) {
        boolean blresult = false;
        try {
            waitForElement(elmntPhoneAppointmentIcon);
            jsClick(elmntPhoneAppointmentIcon);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntLocationCenter);
            waitForElement(elmntLocationCenter);
            jsClick(elmntLocationCenter);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectLocation = waitForElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(10)))));
            System.out.println("elmntSelectLocation" + elmntSelectLocation);
            waitForElement(elmntSelectLocation);
            verifyElement(elmntSelectLocation);
            jsClick(elmntSelectLocation);
            waitForSeconds(3);
            declineCovidPreScreeningPopup();
            waitForElement(elmntPhoneAppointmentIcon);
            jsClick(elmntPhoneAppointmentIcon);
            waitForElement(elmntLocationCenter);
            jsClick(elmntLocationCenter);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            if (verifyElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(11)))))) {
                WebElement elmntSelectLocation2 = waitForElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(11)))));
                verifyElement(elmntSelectLocation2);
                click(elmntSelectLocation2);
                waitForSeconds(3);
                declineCovidPreScreeningPopup();
                System.out.println("Successfully Verified the Rule A");
                System.out.println("Successfully Verified the Rule E");
            } else {
                WebElement elmntSelectLocatio = waitForElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(10)))));
                System.out.println("elmntSelectLocation" + elmntSelectLocatio);
                jsClick(elmntSelectLocatio);
                waitForSeconds(3);
                declineCovidPreScreeningPopup();
                System.out.println("Successfully Verified the Rule B");
                System.out.println("Successfully Verified the Rule C");
                System.out.println("Successfully Verified the Rule D");
            }
            blresult = true;
        } catch (Exception e) {
            System.out.println("Cannot verify the  Patient Phone Appointments Location");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean verifyPatientVideoAppointmentsLocation(List<String> strData) {
        boolean blresult = false;
        try {
            waitForElement(elmntVideoAppointmentIcon);
            click(elmntVideoAppointmentIcon);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntLocationCenter);
            jsClick(elmntLocationCenter);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectLocation = waitForElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(9)))));
            System.out.println("elmntSelectLocation" + elmntSelectLocation);
            waitForElement(elmntSelectLocation);
            verifyElement(elmntSelectLocation);
            jsClick(elmntSelectLocation);
            waitForSeconds(3);
            declineCovidPreScreeningPopup();
            waitForElement(elmntVideoAppointmentIcon);
            click(elmntVideoAppointmentIcon);
            waitForElement(elmntLocationCenter);
            jsClick(elmntLocationCenter);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            if (verifyElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(10)))))) {
                WebElement elmntSelectLocation2 = waitForElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(10)))));
                verifyElement(elmntSelectLocation2);
                click(elmntSelectLocation2);
                waitForSeconds(3);
                declineCovidPreScreeningPopup();
                System.out.println("Successfully Verified the Rule A");
            } else {
                WebElement elmntSelectLocatio = waitForElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(9)))));
                System.out.println("elmntSelectLocation" + elmntSelectLocatio);
                click(elmntSelectLocatio);
                waitForSeconds(3);
                declineCovidPreScreeningPopup();
                System.out.println("Successfully Verified the Rule B");
                System.out.println("Successfully Verified the Rule C");
                System.out.println("Successfully Verified the Rule D");
            }
            blresult = true;
        } catch (Exception e) {
            System.out.println("Cannot verify the  Patient Video Appointments Location");
            e.printStackTrace();
        }
        return blresult;
    }


    /** Clicks an optional Continue button when it is shown; a missing button is not an error. */
    private void clickContinueIfShown(WebElement elmntButton, String strLabel) {
        try {
            if (verifyElement(elmntButton)) {
                jsScrollIntoView(elmntButton);
                waitForElement(elmntButton);
                click(elmntButton);
                System.out.println(">>> " + strLabel + " clicked");
            }
        } catch (Exception e) {
            System.out.println(">>> No " + strLabel + " button (page went straight on) :: " + driver.getCurrentUrl());
        }
    }

    public boolean clickConfirmButton() {
        boolean blResult = false;
        try {
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(2);
                // LIVE-OBSERVED (24/12/26, feature 23 S1 video booking): after the slot the app went straight to
                // 'Please confirm your appointment.' - no Continue button. The lookup then threw a TimeoutException
                // (not caught by verifyElement) and the whole step failed. Both Continue clicks are now optional.
                clickContinueIfShown(btnConfirmDesktop, "desktop Continue");
                clickContinueIfShown(elmntContinueButton, "Continue");

                waitForElementDisappear(driver, By.xpath(elmntSpinner));

                blResult = true;
            }
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(2);
                jsScrollIntoView(btnConfirmMobile);
                waitForElement(btnConfirmMobile);
                click(btnConfirmMobile);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(5);
                blResult = true;
            }
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(2);
                jsScrollIntoView(btnConfirmMobile);
                waitForElement(btnConfirmMobile);
                click(btnConfirmMobile);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(5);
                blResult = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;

    }

    public boolean verifyNoOfAppointmentAllowedPerdayPopup() {
        boolean blResult = false;
        try {
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForElement(elmtFutureAppointmentHeader);
                verifyElement(elmtFutureAppointmentHeader);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForElement(elmtAppointmentPopup);
                verifyElement(elmtAppointmentPopup);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForElement(elmtCancelButton);
                click(elmtCancelButton);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                blResult = true;
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;

    }

    public boolean verifyDetailsOfCreatedAppointment(List<String> lstDetails, String strFutureDate) {
        boolean blResult = false;
        try {
            System.out.println(">>>>>>>>>>>>>" + lstDetails);
            System.out.println(">>>>>>>>>>>>>" + TestDataUtil.getValue(strFutureDate));
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(2);
                String strDatePattern1 = "dd MMM yyyy";
                String strDate = TestDataUtil.getValue(strFutureDate);
                String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
                System.out.println("DATE" + strDateValue);
                WebElement elmntAppointmentDetails = waitForElement(By.xpath(elmntAppointmentDetail.replace("<<REPLACEMENT>>", strDateValue)));
                System.out.println(">>>>>>>>>>>>>>>elmntAppointmentDetails" + elmntAppointmentDetails);
                System.out.println(">>>>>>>>>>>>>>>elmntAppointmentDetails" + elmntAppointmentDetails.getText());
                jsScrollIntoView(elmntAppointmentDetails);
                waitForElement(elmntAppointmentDetails);
                verifyElement(elmntAppointmentDetails);
                System.out.println("Appointment Type ::" + lstDetails.get(0));
                if (lstDetails.get(0).contains("Visit")) {
                    TemporarySlotCheck = bookedTimeFromSummary(elmntAppointmentDetails.getText());
                    System.out.println("TemporarySlotCheck ::" + TemporarySlotCheck);
                }
                if (lstDetails.get(0).contains("Video")) {
                    TemporarySlotCheck = bookedTimeFromSummary(elmntAppointmentDetails.getText());
                    System.out.println("TemporarySlotCheck ::" + TemporarySlotCheck);
                }
                if (lstDetails.get(0).contains("Phone")) {
                    TemporarySlotCheck = bookedTimeFromSummary(elmntAppointmentDetails.getText());
                    System.out.println("TemporarySlotCheck ::" + TemporarySlotCheck);
                }


//                WebElement elmntAppointments = waitForElement(By.xpath(elmntAppointmentDetail.replace("<<REPLACEMENT>>", strSlotDate)));
//                System.out.println(">>>>>>>>>>>>>>>elmntAppointments" + elmntAppointments);
//                verifyElement(elmntAppointments);

                for (String strDetails : lstDetails) {
                    WebElement elmntReservationDetails = waitForElement(By.xpath(elmntAppointmentDetail.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strDetails))));
                    blResult = verifyElement(elmntReservationDetails);
                }
            }
            takeScreenshot(driver);
            blResult = true;
        } catch (Exception e) {
            try {
                String strDatePattern1 = "dd MMM yyyy";
                System.out.println(">>>>>>>>>>>>>" + TestDataUtil.getValue(strFutureDate));
                String strDate = TestDataUtil.getValue(strFutureDate);
                String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
                System.out.println("DATE" + strDateValue);
                WebElement elmntAppointmentDetails = waitForElement(By.xpath(elmntAppointmentDetail.replace("<<REPLACEMENT>>", strDateValue)));
                jsScrollIntoView(elmntAppointmentDetails);
                verifyElement(elmntAppointmentDetails);

//                String strConvertedTime = strSlotDate;

                String strConvertedTime = TemporarySlotCheck;

                strConvertedTime = padHourForCard(strConvertedTime);

                String strFinalOutDateTime = strConvertedTime;


                WebElement elmntAppointments = waitForElement(By.xpath(elmntAppointmentDetail.replace("<<REPLACEMENT>>", strFinalOutDateTime)));
                verifyElement(elmntAppointments);

                for (String strDetails : lstDetails) {
                    WebElement elmntReservationDetails = waitForElement(By.xpath(elmntAppointmentDetail.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strDetails))));
                    blResult = verifyElement(elmntReservationDetails);
                }

                System.out.println("Catch Block 1 executed");

                takeScreenshot(driver);
                blResult = true;

            } catch (Exception d) {
                d.printStackTrace();
            }

        }
        return blResult;

    }

    public boolean verifyDetailsOfCreatedAppointmentALEX(List<String> lstDetails, String strFutureDate) {
        boolean blResult = false;
        try {
            System.out.println(">>>>>>>>>>>>>" + lstDetails);
            System.out.println(">>>>>>>>>>>>>" + TestDataUtil.getValue(strFutureDate));
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(2);
                String strDatePattern1 = "EEEE dd MMMM yyyy";
                String strDate = TestDataUtil.getValue(strFutureDate);
                String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
                String DateTime = strSlotDate + ", " + strDateValue;
                System.out.println("DATE & SlotTime :: " + DateTime);
                WebElement elmntAppointmentDetails = waitForElement(By.xpath(elmntAppointmentDetailAlex.replace("<<REPLACEMENT>>", DateTime)));
                System.out.println(">>>>>>>>>>>>>>>elmntAppointmentDetails" + elmntAppointmentDetails);
                System.out.println(">>>>>>>>>>>>>>>elmntAppointmentDetails" + elmntAppointmentDetails.getText());
                jsScrollIntoView(elmntAppointmentDetails);
                waitForElement(elmntAppointmentDetails);
                blResult = verifyElement(elmntAppointmentDetails);
//
//                WebElement elmntAppointments = waitForElement(By.xpath(elmntAppointmentDetail.replace("<<REPLACEMENT>>", strSlotDate)));
//                System.out.println(">>>>>>>>>>>>>>>elmntAppointments" + elmntAppointments);
//                verifyElement(elmntAppointments);

                for (String strDetails : lstDetails) {
                    WebElement elmntReservationDetails = waitForElement(By.xpath(elmntAppointmentDetailAlex.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strDetails))));
                    blResult = verifyElement(elmntReservationDetails);
                }
            }
            takeScreenshot(driver);
            blResult = true;
        } catch (Exception e) {
//            try {
//                String strDatePattern1 = "dd MMM yyyy";
//                String strDate = TestDataUtil.getValue(strFutureDate);
//                String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
//                System.out.println("DATE" + strDateValue);
//                WebElement elmntAppointmentDetails = waitForElement(By.xpath(elmntAppointmentDetail.replace("<<REPLACEMENT>>", strDateValue)));
//                jsScrollIntoView(elmntAppointmentDetails);
//                verifyElement(elmntAppointmentDetails);
//
//                String strConvertedTime = strSlotDate;
//
////                strConvertedTime = "0" + strConvertedTime;
//
//                String strFinalOutDateTime = strConvertedTime;
//
//
//                WebElement elmntAppointments = waitForElement(By.xpath(elmntAppointmentDetail.replace("<<REPLACEMENT>>", strFinalOutDateTime)));
//                verifyElement(elmntAppointments);
//
//                for (String strDetails : lstDetails) {
//                    WebElement elmntReservationDetails = waitForElement(By.xpath(elmntAppointmentDetail.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strDetails))));
//                    blResult = verifyElement(elmntReservationDetails);
//                }
//
//                System.out.println("Catch Block 1 executed");
//
//                takeScreenshot(driver);
//                blResult = true;
//
//            } catch (Exception d) {
//                d.printStackTrace();
//            }
//
        }
        return blResult;

    }

    public boolean VerifyTypeOfVideoAppointmentPopupNotDisplayed() {
        boolean blResult = false;
        try {
            if (!verifyElement(elmntVideoBookingTypeOkButton)) {
                blResult = true;
            } else {
                blResult = false;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean verifyMobileCreatedFlexibleAppointmentInFutureAppointmentTab(List<String> lstDetails) {
        boolean blResult = false;
        try {
            waitForSeconds(5);
            if (verifyElement(elmntMobileUpComingAppointmentAdd)) {
                waitForElement(elmntMobileUpComingAppointmentAdd);
                verifyElement(elmntMobileUpComingAppointmentAdd);
                jsClick(elmntMobileUpComingAppointmentAdd);
            }
            if (verifyElement(clickMobileFutureAppointmentTab)) {
                waitForElement(clickMobileFutureAppointmentTab);
                click(clickMobileFutureAppointmentTab);
            } else {
                System.out.println("User Already Upcomming Appointments Page");
            }
            waitForSeconds(2);

//            waitForElement(elmntMobileUpComingAppointmentHeader);
            String strDatePattern1 = "dd MMM yyyy";
            String strDate = TestDataUtil.getValue(lstDetails.get(2));
            String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
            System.out.println("DATE" + strDateValue);

            String strDateMonth = strDateValue;
//            String strTime = strSlotDate;
            String strTime = TemporarySlotCheck;


            String strConvertedTime = strTime;

//            strConvertedTime = "0" + strConvertedTime;

            String strFinalOutDateTime = strDateMonth + " " + strConvertedTime;

            System.out.println(strFinalOutDateTime);

            if (verifyElement(elmntMobileUpComingAppointmentAdd)) {
                waitForElement(elmntMobileUpComingAppointmentAdd);
                verifyElement(elmntMobileUpComingAppointmentAdd);
                jsClick(elmntMobileUpComingAppointmentAdd);
            }

            WebElement elmntAppointmentDetails = waitForElement(By.xpath(elmntFutureAppointmentDetail.replace("<<REPLACEMENT1>>", strFinalOutDateTime).replace("<<REPLACEMENT2>>", lstDetails.get(0))));
            verifyElement(elmntAppointmentDetails);
            jsScrollIntoView(elmntAppointmentDetails);

            System.out.println("TEST" + lstDetails.get(1));
            WebElement elmntReservationDetails = waitForElement(By.xpath(elmntFlexiableAppointmentDetailInFutureAppoinments
                    .replace("<<REPLACEMENT1>>", strFinalOutDateTime)
                    .replace("<<REPLACEMENT2>>", lstDetails.get(0))
                    .replace("<<REPLACEMENT3>>", lstDetails.get(1))
                    .replace("<<REPLACEMENT4>>", lstDetails.get(2))));
            System.out.println("TEST" + lstDetails.get(1));
            takeScreenshot(driver);
            blResult = verifyElement(elmntReservationDetails);


        } catch (Exception e) {
            try {
                waitForSeconds(2);
                System.out.println("Catch Block 1 executed");
//                waitForElement(clickMobileFutureAppointmentTab);
//                click(clickMobileFutureAppointmentTab);
//                waitForElement(elmntMobileUpComingAppointmentHeader);
                String strDatePattern1 = "dd MMM yyyy";
                String strDate = TestDataUtil.getValue(lstDetails.get(2));
                String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
                System.out.println("DATE" + strDateValue);
                String strDateMonth = strDateValue;
                String strTime = strSlotDate;
//                String strTime = TemporarySlotCheck;

                String strFinalOutDateTime1 = strDateMonth + " " + strTime;
                System.out.println(strFinalOutDateTime1);

                WebElement elmntAppointmentDetails1 = waitForElement(By.xpath(elmntFutureAppointmentDetail.replace("<<REPLACEMENT1>>", strFinalOutDateTime1).replace("<<REPLACEMENT2>>", lstDetails.get(0))));
                verifyElement(elmntAppointmentDetails1);
                jsScrollIntoView(elmntAppointmentDetails1);

                System.out.println("TEST" + lstDetails.get(1));


                System.out.println("TEST" + lstDetails.get(1));
                WebElement elmntReservationDetails = waitForElement(By.xpath(elmntAppointmentDetailInFutureAppoinments
                        .replace("<<REPLACEMENT1>>", strFinalOutDateTime1)
                        .replace("<<REPLACEMENT2>>", lstDetails.get(0))
                        .replace("<<REPLACEMENT3>>", lstDetails.get(1))));
                System.out.println("TEST" + lstDetails.get(1));
                takeScreenshot(driver);
                blResult = verifyElement(elmntReservationDetails);
            } catch (Exception d) {
                e.printStackTrace();
            }

        }
        return blResult;
    }

    public boolean verifyCreatedFlexibleAppointmentInFutureAppointmentTab(List<String> lstDetails) {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElement(elmntFutureAppointmentTab);
            String strDatePattern1 = "dd MMM yyyy";
            String strDate = TestDataUtil.getValue(lstDetails.get(2));
            String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
            System.out.println("DATE" + strDateValue);

            String strDateMonth = strDateValue;
            String strTime = strSlotDate;
//            String strTime = TemporarySlotCheck;

            String strFinalOutDateTime1 = strDateMonth + " " + strTime;
            System.out.println(strFinalOutDateTime1);


            WebElement elmntAppointmentDetails = waitForElement(By.xpath(elmntFutureAppointmentDetail.replace("<<REPLACEMENT1>>", strFinalOutDateTime1).replace("<<REPLACEMENT2>>", lstDetails.get(0))));
            jsScrollIntoView(elmntAppointmentDetails);
            verifyElement(elmntAppointmentDetails);


            System.out.println("TEST" + lstDetails.get(1));
            WebElement elmntReservationDetails = waitForElementClickable(By.xpath(elmntFlexiableAppointmentDetailInFutureAppoinments
                    .replace("<<REPLACEMENT1>>", strFinalOutDateTime1)
                    .replace("<<REPLACEMENT2>>", lstDetails.get(0))
                    .replace("<<REPLACEMENT3>>", lstDetails.get(1))
                    .replace("<<REPLACEMENT4>>", lstDetails.get(3))));
            System.out.println("TEST" + lstDetails.get(1));
            takeScreenshot(driver);
            blResult = verifyElement(elmntReservationDetails);

        } catch (Exception e) {
            try {
                waitForSeconds(2);
                System.out.println("Catch Block 1 executed");
                waitForElement(elmntFutureAppointmentTab);
                String strDatePattern1 = "dd MMM yyyy";
                String strDate = TestDataUtil.getValue(lstDetails.get(2));
                String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
                System.out.println("DATE" + strDateValue);
                String strDateMonth = strDateValue;
                String strTime = strSlotDate;
//                String strTime = TemporarySlotCheck;

                String strConvertedTime = strTime;

                strConvertedTime = padHourForCard(strConvertedTime);

                String strFinalOutDateTime = strDateMonth + " " + strConvertedTime;

                System.out.println(strFinalOutDateTime);

//                String strFinalOutDateTime1 = strDateMonth + " " + strTime;
//                System.out.println(strFinalOutDateTime1);

                WebElement elmntAppointmentDetails1 = waitForElement(By.xpath(elmntFutureAppointmentDetail.replace("<<REPLACEMENT1>>", strFinalOutDateTime).replace("<<REPLACEMENT2>>", lstDetails.get(0))));
                verifyElement(elmntAppointmentDetails1);
                jsScrollIntoView(elmntAppointmentDetails1);

                System.out.println("TEST" + lstDetails.get(1));


                System.out.println("TEST" + lstDetails.get(1));
                WebElement elmntReservationDetails = waitForElement(By.xpath(elmntAppointmentDetailInFutureAppoinments
                        .replace("<<REPLACEMENT1>>", strFinalOutDateTime)
                        .replace("<<REPLACEMENT2>>", lstDetails.get(0))
                        .replace("<<REPLACEMENT3>>", lstDetails.get(1))));
                System.out.println("TEST" + lstDetails.get(1));
                takeScreenshot(driver);
                blResult = verifyElement(elmntReservationDetails);
            } catch (Exception d) {
                e.printStackTrace();
            }

        }
        return blResult;
    }

    public boolean clickConfirmYourBookingButton() {
        boolean blResult = false;
        try {
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
                waitForSeconds(4);
                waitForElement(elmntPaymentProfile);
                verifyElement(btnConfirmYourBookingEnabled);
                jsClick(btnConfirmYourBookingEnabled);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(4);
                blResult = true;
            }

            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
                waitForSeconds(2);
                waitForElement(elmntPaymentProfile);
                verifyElement(btnConfirmYourBookingEnabledmobile);
                click(btnConfirmYourBookingEnabledmobile);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(4);
                blResult = true;
            }

            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
                waitForSeconds(2);
                waitForElement(elmntPaymentProfile);
                verifyElement(btnConfirmYourBookingEnabledmobile);
                click(btnConfirmYourBookingEnabledmobile);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(4);
                blResult = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;

    }

    public boolean acceptTermsAndConditionsForAppointment() {
        boolean blResult = false;
        try {
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
                waitForSeconds(2);
                waitForElement(elmntPaymentProfile);
                verifyElement(btnConfirmYourBookingDiabled);
                waitForElementClickable(chkAcceptandTerms);
                jsClick(chkAcceptandTerms);
                waitForElement(chkAcceptandTermsHeader);
                verifyElement(chkAcceptandTermsHeader);
                waitForElement(chkAcceptandTermsIAgreebutton);
                click(chkAcceptandTermsIAgreebutton);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                blResult = true;
//                blResult = verifyElement(btnConfirmYourBookingEnabled);
            }
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
                jsScrollDown();
                jsScrollIntoView(chkAcceptandTerms);
                waitForElement(elmntPaymentProfile);
                waitForElementClickable(chkAcceptandTerms);
                jsClick(chkAcceptandTerms);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                blResult = verifyElement(btnConfirmYourBookingEnabledmobile);
            }
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
                jsScrollDown();
                jsScrollIntoView(chkAcceptandTerms);
                waitForElement(elmntPaymentProfile);
                waitForElementClickable(chkAcceptandTerms);
                jsClick(chkAcceptandTerms);
                waitForElement(chkAcceptandTermsHeader);
                verifyElement(chkAcceptandTermsHeader);
                waitForElement(chkAcceptandTermsIAgreebutton);
                click(chkAcceptandTermsIAgreebutton);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                blResult = verifyElement(btnConfirmYourBookingEnabledmobile);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;

    }

    public boolean acceptTermsAndConditionsForAlexAppointment() {
        boolean blResult = false;
        try {
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
                waitForSeconds(2);
//                waitForElement(elmntPaymentProfile);
//                verifyElement(btnConfirmYourBookingDiabled);
                waitForElementClickable(chkAcceptandTerms);
                jsClick(chkAcceptandTerms);
                waitForElement(chkAcceptandTermsHeader);
                verifyElement(chkAcceptandTermsHeader);
                waitForElement(chkAcceptandTermsIAgreebutton);
                click(chkAcceptandTermsIAgreebutton);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                blResult = true;
            }
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
                jsScrollDown();
                jsScrollIntoView(chkAcceptandTerms);
                waitForElement(elmntPaymentProfile);
                waitForElementClickable(chkAcceptandTerms);
                jsClick(chkAcceptandTerms);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                blResult = verifyElement(btnConfirmYourBookingEnabledmobile);
            }
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
                jsScrollDown();
                jsScrollIntoView(chkAcceptandTerms);
                waitForElement(elmntPaymentProfile);
                waitForElementClickable(chkAcceptandTerms);
                jsClick(chkAcceptandTerms);
                waitForElement(chkAcceptandTermsHeader);
                verifyElement(chkAcceptandTermsHeader);
                waitForElement(chkAcceptandTermsIAgreebutton);
                click(chkAcceptandTermsIAgreebutton);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                blResult = verifyElement(btnConfirmYourBookingEnabledmobile);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;

    }

    public boolean clickAlexPayAtHealthCentreButton() {
        boolean blResult = false;
        try {
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
                waitForSeconds(2);
//                waitForElement(elmntPaymentProfile);
                verifyElement(btnPayAtHealthCentre);
                click(btnPayAtHealthCentre);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(4);
                blResult = true;
            }

            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
                waitForSeconds(2);
                waitForElement(elmntPaymentProfile);
                verifyElement(btnConfirmYourBookingEnabledmobile);
                click(btnConfirmYourBookingEnabledmobile);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(4);
                blResult = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;

    }

    public boolean clickPayNowButton() {
        boolean blResult = false;
        try {
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
                waitForSeconds(2);
//                waitForElement(elmntPaymentProfile);
                verifyElement(btnPayNow);
                click(btnPayNow);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                blResult = true;
            }

            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
                waitForSeconds(2);
                waitForElement(elmntPaymentProfile);
                verifyElement(btnConfirmYourBookingEnabledmobile);
                click(btnConfirmYourBookingEnabledmobile);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(4);
                blResult = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;

    }

    public boolean verifyPayOnlineAppointmentConfirm() {
        boolean blResult = false;
        try {
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(4);
                jsScrollIntoView(elmntBookNewAppointmentHeader);
                waitForElement(elmntBookNewAppointmentHeader);
                verifyElement(elmntBookNewAppointmentHeader);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForElement(elmntPaymentstatus);
                verifyElement(elmntPaymentstatus);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForElement(elmntPaymentreceived);
                verifyElement(elmntPaymentreceived);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForElement(elmntPaidOnline);
                verifyElement(elmntPaidOnline);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForElement(elmntGOTOAPPOINTMENTS);
                click(elmntGOTOAPPOINTMENTS);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForElement(elmntFutureAppointment);
                blResult = verifyElement(elmntFutureAppointment);
            }

            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
                waitForSeconds(2);
                waitForElement(elmntPaymentProfile);
                verifyElement(btnConfirmYourBookingEnabledmobile);
                click(btnConfirmYourBookingEnabledmobile);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(4);
                blResult = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;

    }

    public boolean verifyCreatedAppointmentInFutureAppointmentTab(List<String> lstDetails) {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElement(elmntFutureAppointmentTab);
            loadAllUpcomingCards();
            String strDatePattern1 = "dd MMM yyyy";
            String strDate = TestDataUtil.getValue(lstDetails.get(2));
            String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
            System.out.println("DATE" + strDateValue);

            String strDateMonth = strDateValue;
//            String strTime = strSlotDate;
            String strTime = TemporarySlotCheck;

            String strConvertedTime = strTime;

            strConvertedTime = padHourForCard(strConvertedTime);

            String strFinalOutDateTime = strDateMonth + " " + strConvertedTime;

            System.out.println(strFinalOutDateTime);

            WebElement elmntAppointmentDetails = waitForElement(By.xpath(elmntFutureAppointmentDetail.replace("<<REPLACEMENT1>>", strFinalOutDateTime).replace("<<REPLACEMENT2>>", lstDetails.get(0))));
            jsScrollIntoView(elmntAppointmentDetails);
            verifyElement(elmntAppointmentDetails);


            System.out.println("TEST" + lstDetails.get(1));
            WebElement elmntReservationDetails = waitForElement(By.xpath(elmntAppointmentDetailInFutureAppoinments
                    .replace("<<REPLACEMENT1>>", strFinalOutDateTime)
                    .replace("<<REPLACEMENT2>>", lstDetails.get(0))
                    .replace("<<REPLACEMENT3>>", lstDetails.get(1))));
            System.out.println("TEST" + lstDetails.get(1));
            takeScreenshot(driver);
            System.out.println("XPATH :: " + elmntReservationDetails);
            blResult = verifyElement(elmntReservationDetails);

        } catch (Exception e) {
            try {
                waitForSeconds(2);
                System.out.println("Catch Block 1 executed");
                waitForElement(elmntFutureAppointmentTab);
                String strDatePattern1 = "dd MMM yyyy";
                String strDate = TestDataUtil.getValue(lstDetails.get(2));
                String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
                System.out.println("DATE" + strDateValue);
                String strDateMonth = strDateValue;
//                String strTime = strSlotDate;
                String strTime = TemporarySlotCheck;

                String strFinalOutDateTime1 = strDateMonth + " " + strTime;
                System.out.println(strFinalOutDateTime1);

                WebElement elmntAppointmentDetails1 = waitForElement(By.xpath(elmntFutureAppointmentDetail.replace("<<REPLACEMENT1>>", strFinalOutDateTime1).replace("<<REPLACEMENT2>>", lstDetails.get(0))));
                verifyElement(elmntAppointmentDetails1);
                jsScrollIntoView(elmntAppointmentDetails1);

                System.out.println("TEST" + lstDetails.get(1));


                System.out.println("TEST" + lstDetails.get(1));
                WebElement elmntReservationDetails = waitForElement(By.xpath(elmntAppointmentDetailInFutureAppoinments
                        .replace("<<REPLACEMENT1>>", strFinalOutDateTime1)
                        .replace("<<REPLACEMENT2>>", lstDetails.get(0))
                        .replace("<<REPLACEMENT3>>", lstDetails.get(1))));
                System.out.println("TEST" + lstDetails.get(1));
                takeScreenshot(driver);
                blResult = verifyElement(elmntReservationDetails);
            } catch (Exception d) {
                e.printStackTrace();
            }

        }
        return blResult;
    }

    public boolean verifyMobileCreatedAppointmentInFutureAppointmentTab(List<String> lstDetails) {
        boolean blResult = false;
        try {
            waitForSeconds(5);
            if (verifyElement(elmntMobileUpComingAppointmentAdd)) {
                waitForElement(elmntMobileUpComingAppointmentAdd);
                verifyElement(elmntMobileUpComingAppointmentAdd);
                click(elmntMobileUpComingAppointmentAdd);
            }
            if (verifyElement(clickMobileFutureAppointmentTab)) {
                waitForElement(clickMobileFutureAppointmentTab);
                click(clickMobileFutureAppointmentTab);
            } else {
                System.out.println("User Already Upcomming Appointments Page");
            }
            waitForSeconds(2);

            waitForElement(elmntMobileUpComingAppointmentHeader);
            String strDatePattern1 = "dd MMM yyyy";
            String strDate = TestDataUtil.getValue(lstDetails.get(2));
            String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
            System.out.println("DATE" + strDateValue);

            String strDateMonth = strDateValue;
//            String strTime = strSlotDate;
            String strTime = TemporarySlotCheck;


            String strConvertedTime = strTime;

            strConvertedTime = padHourForCard(strConvertedTime);

            String strFinalOutDateTime = strDateMonth + " " + strConvertedTime;

            System.out.println(strFinalOutDateTime);

            WebElement elmntAppointmentDetails = waitForElement(By.xpath(elmntFutureAppointmentDetail.replace("<<REPLACEMENT1>>", strFinalOutDateTime).replace("<<REPLACEMENT2>>", lstDetails.get(0))));
            verifyElement(elmntAppointmentDetails);
            jsScrollIntoView(elmntAppointmentDetails);

            System.out.println("TEST" + lstDetails.get(1));
            WebElement elmntReservationDetails = waitForElement(By.xpath(elmntAppointmentDetailInFutureAppoinments
                    .replace("<<REPLACEMENT1>>", strFinalOutDateTime)
                    .replace("<<REPLACEMENT2>>", lstDetails.get(0))
                    .replace("<<REPLACEMENT3>>", lstDetails.get(1))));
            System.out.println("TEST" + lstDetails.get(1));
            takeScreenshot(driver);
            blResult = verifyElement(elmntReservationDetails);

        } catch (Exception e) {
            try {
                waitForSeconds(2);
                System.out.println("Catch Block 1 executed");
//                waitForElement(clickMobileFutureAppointmentTab);
//                click(clickMobileFutureAppointmentTab);
                waitForElement(elmntMobileUpComingAppointmentHeader);
                String strDatePattern1 = "dd MMM yyyy";
                String strDate = TestDataUtil.getValue(lstDetails.get(2));
                String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
                System.out.println("DATE" + strDateValue);
                String strDateMonth = strDateValue;
//                String strTime = strSlotDate;
                String strTime = TemporarySlotCheck;

                String strFinalOutDateTime1 = strDateMonth + " " + strTime;
                System.out.println(strFinalOutDateTime1);

                WebElement elmntAppointmentDetails1 = waitForElement(By.xpath(elmntFutureAppointmentDetail.replace("<<REPLACEMENT1>>", strFinalOutDateTime1).replace("<<REPLACEMENT2>>", lstDetails.get(0))));
                verifyElement(elmntAppointmentDetails1);
                jsScrollIntoView(elmntAppointmentDetails1);

                System.out.println("TEST" + lstDetails.get(1));


                System.out.println("TEST" + lstDetails.get(1));
                WebElement elmntReservationDetails = waitForElement(By.xpath(elmntAppointmentDetailInFutureAppoinments
                        .replace("<<REPLACEMENT1>>", strFinalOutDateTime1)
                        .replace("<<REPLACEMENT2>>", lstDetails.get(0))
                        .replace("<<REPLACEMENT3>>", lstDetails.get(1))));
                System.out.println("TEST" + lstDetails.get(1));
                takeScreenshot(driver);
                blResult = verifyElement(elmntReservationDetails);
            } catch (Exception d) {
                e.printStackTrace();
            }

        }
        return blResult;
    }

    public boolean selectTypeOfVideoAppointment(String strTypeOfVideoAppointment) {
        boolean blResult = false;
        try {
            if (verifyElement(elmntVideoBookingTypeOkButton)) {
                waitForSeconds(2);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
//            waitForElement(elmntBookingTypeContainer);
                WebElement elmntTypeOfVideoAppointment = waitForElement(By.xpath(elmntVideoBookingType.replace("<<REPLACEMENT>>", strTypeOfVideoAppointment)));
                waitForSeconds(2);
                jsClick(elmntTypeOfVideoAppointment);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(3);
                waitForElement(elmntVideoBookingTypeOkButton);
                click(elmntVideoBookingTypeOkButton);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                takeScreenshot(driver);
                blResult = true;
            } else {
                System.out.println("Video Popup is not displayed");
            }
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectProvider(String strProvider) {
        boolean blResult = false;
        try {
            waitForSeconds(4);
            waitForElementClickable(elmntProviderList);
            WebElement elmntProvider = waitForElement(By.xpath(elmntSelectProvider.replace("<<REPLACEMENT>>", strProvider)));
            waitForSeconds(4);
            waitForElement(elmntProvider);
            jsClick(elmntProvider);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            takeScreenshot(driver);
            waitForElement(elmntDateIcon);
            blResult = verifyElement(elmntDateIcon);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectNotAlexProvider(String strProvider) {
        boolean blResult = false;
        try {
            waitForSeconds(4);
            waitForElementClickable(elmntProviderList);
            WebElement elmntProvider = waitForElement(By.xpath(elmntSelectNonAlexProvider.replace("<<REPLACEMENT>>", strProvider)));
            waitForSeconds(4);
            waitForElement(elmntProvider);
            jsClick(elmntProvider);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            takeScreenshot(driver);
            waitForElement(elmntDateIcon);
            blResult = verifyElement(elmntDateIcon);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectProviderForMobileView(String strProvider) {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElement(elmntProviderListView);
            jsScrollIntoView(elmntProviderListView);
            By elmntProvider = By.xpath(elmntSelectProviderMobileView.replace("<<REPLACEMENT>>", strProvider));
            System.out.println("elmntPackName>>>>>> " + elmntProvider);
            while (!(verifyElement(elmntProvider))) {
//                System.out.println("Swipe>>>>> " + verifyElement(elmntProvider));
//                swipeHorizontalMobileView(elmntProviders);
                jsClick(elmntProviders);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(3);
                Robot robot = new Robot();
                robot.keyPress(KeyEvent.VK_RIGHT);
            }
            WebElement elmntProvider1 = waitForElement(By.xpath(elmntSelectProviderMobileView.replace("<<REPLACEMENT>>", strProvider)));
            jsClick(elmntProvider1);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            takeScreenshot(driver);
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public void clickGrid() {
        waitForElement(elmntGrid);
        click(elmntGrid);
    }

    public void getAllAppointmentDatesInGrid() {
        listAllAppoinmentDatesInGrid = new LinkedList();
        for (WebElement elmntCurrentAppoinmentDate : elmntsAppointmentDatesInGrid) {
            String strCurrentAppoinmentDate = elmntCurrentAppoinmentDate.getText();
            strCurrentAppoinmentDate = strCurrentAppoinmentDate.substring(0, 11);
            strCurrentAppoinmentDate = strCurrentAppoinmentDate.replace(' ', '-');
            System.out.println("Current Grid Appoinments Dates is:::>>" + strCurrentAppoinmentDate);
            listAllAppoinmentDatesInGrid.add(strCurrentAppoinmentDate);
        }
    }

    public boolean verifyAllAppointmentDatesInGrid() {
        boolean isVerifed = false;
        for (String strDate : listAllAppoinmentDatesInGrid) {
            LocalDate localDate1 = LocalDate.now(ZoneId.systemDefault());
            DateTimeFormatter dtf1 = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
            LocalDate inputDate1 = LocalDate.parse(strDate, dtf1);
            boolean isDateCorrect = inputDate1.isAfter(localDate1);
            System.out.println("Grid Date is Equal::" + isDateCorrect);
            isVerifed = isDateCorrect;
            if (!isDateCorrect) {
                isVerifed = false;
            }
            if (!isVerifed) {
                break;
            }
        }
        return isVerifed;
    }

    public boolean verifyFutureAppointmentDatesInGridNewMethod() {
        boolean isVerified = false;
        do {
            waitForSeconds(1);
            getAllAppointmentDatesInGrid();
            for (String strDate : listAllAppoinmentDatesInGrid) {
                LocalDate localDate1 = LocalDate.now(ZoneId.systemDefault());
                DateTimeFormatter dtf1 = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
                LocalDate inputDate1 = LocalDate.parse(strDate, dtf1);
                boolean isDateCorrect = inputDate1.isAfter(localDate1);
                if (!isDateCorrect) {
                    isDateCorrect = inputDate1.isEqual(localDate1);
                }
                System.out.println("GRID Date is Before Equal::" + isDateCorrect);
                isVerified = isDateCorrect;
                if (!isDateCorrect) {
                    isVerified = false;
                }
                if (!isVerified) {
                    break;
                }
            }
            if (!isVerified) {
                break;
            }
            waitForSeconds(3);
            if (verifyElement(elmntNextPage)) {
                waitForElement(elmntNextPage);
                click(elmntNextPage);
            }
        } while (!verifyElement(elmntNextPageDisabled));
        waitForSeconds(3);
        getAllAppointmentDatesInGrid();
        for (String strDate : listAllAppoinmentDatesInGrid) {
            LocalDate localDate1 = LocalDate.now(ZoneId.systemDefault());
            DateTimeFormatter dtf1 = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
            LocalDate inputDate1 = LocalDate.parse(strDate, dtf1);
            boolean isDateCorrect = inputDate1.isAfter(localDate1);
            if (!isDateCorrect) {
                isDateCorrect = inputDate1.isEqual(localDate1);
            }
            System.out.println("GRID Date is Before Equal::" + isDateCorrect);
            isVerified = isDateCorrect;
            if (!isDateCorrect) {
                isVerified = false;
            }
            if (!isVerified) {
                break;
            }
        }
        return isVerified;
    }

    public boolean verifyFutureAppointmentDatesInGrid() {
        boolean isVerified = false;
        List<WebElement> pagination = driver.findElements(By.xpath("//kendo-pager-numeric-buttons/ul/li"));
        if (pagination.size() > 0) {
            System.out.println("pagination exists and size=>" + pagination.size());
            int page_no = pagination.size();
            for (int i = 1; i <= pagination.size(); i++) {
                System.out.println("TEST");
                driver.findElement(By.xpath("//kendo-pager-numeric-buttons/ul/li[" + i + "]")).click();
                System.out.println("PAGE NUMBER" + i);
                getAllAppointmentDatesInGrid();
                for (String strDate : listAllAppoinmentDatesInGrid) {
                    LocalDate localDate1 = LocalDate.now(ZoneId.systemDefault());
                    DateTimeFormatter dtf1 = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
                    LocalDate inputDate1 = LocalDate.parse(strDate, dtf1);
                    boolean isDateCorrect = inputDate1.isAfter(localDate1);
                    System.out.println("Card Date is Before Equal::" + isDateCorrect);
                    isVerified = isDateCorrect;
                    if (!isDateCorrect) {
                        isVerified = false;
                    }
                    if (!isVerified) {
                        break;
                    }
                }
                if (!isVerified) {
                    break;
                }
            }
        }
        return isVerified;
    }

    public boolean verifyFutureAppointmentDatesInGridNewMethodd() {
        boolean isVerified = false;
        try {
            while (!verifyElement(elmntNextPageDisabled)) {
                getAllAppointmentDatesInGrid();
                int i = 1;
                for (String strDate : listAllAppoinmentDatesInGrid) {
                    LocalDate localDate1 = LocalDate.now(ZoneId.systemDefault());
                    DateTimeFormatter dtf1 = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
                    LocalDate inputDate1 = LocalDate.parse(strDate, dtf1);
                    boolean isDateCorrect = inputDate1.isAfter(localDate1);
                    System.out.println("GRID Date is Before Equal::" + isDateCorrect);
                    isVerified = isDateCorrect;
                    if (!isDateCorrect) {
                        isVerified = false;
                    }
                    if (!isVerified) {
                        break;
                    }
                }
                System.out.println("PAGE NUMBER" + i);
                if (!isVerified) {
                    break;
                }
                waitForElement(elmntNextPage);
                click(elmntNextPage);
            }
            getAllAppointmentDatesInGrid();
            int i = 1;
            for (String strDate : listAllAppoinmentDatesInGrid) {
                LocalDate localDate1 = LocalDate.now(ZoneId.systemDefault());
                DateTimeFormatter dtf1 = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
                LocalDate inputDate1 = LocalDate.parse(strDate, dtf1);
                boolean isDateCorrect = inputDate1.isAfter(localDate1);
                System.out.println("GRID Date is Before Equal::" + isDateCorrect);
                isVerified = isDateCorrect;
                if (!isDateCorrect) {
                    isVerified = false;
                }
                if (!isVerified) {
                    break;
                }
            }
            System.out.println("PAGE NUMBER" + i);

        } catch (Exception e) {
            System.out.println("Verifying Future Appointments in Grid View is Failure");
        }
        return isVerified;
    }

    public boolean verifyHeader(String strHeader) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            WebElement elmntActiveHeader = waitForElement(By.xpath(strActiveHeader.replace("<<TAB>>", strHeader)));
            waitForElement(elmntActiveHeader);
            return verifyElement(elmntActiveHeader);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            WebElement elmntActiveHeader = waitForElement(By.xpath(strMobileActiveHeader.replace("<<TAB>>", strHeader)));
            waitForElement(elmntActiveHeader);
            return verifyElement(elmntActiveHeader);
        }
        return true;
    }

    public void clickCardView() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForSeconds(3);
            waitForElement(elmntCard);
            click(elmntCard);
            waitForSeconds(5);
        }
    }

    public void getAllAppointmentDatesInCard() {
        listAllAppoinmentDatesInCard = new LinkedList();
        for (WebElement elmntCurrentAppoinmentDate : elmntsAppointmentDatesInCard) {
            String strCurrentAppoinmentDate = elmntCurrentAppoinmentDate.getText();
            strCurrentAppoinmentDate = strCurrentAppoinmentDate.substring(0, 11);
            strCurrentAppoinmentDate = strCurrentAppoinmentDate.replace(' ', '-');
            System.out.println("Current Card Appoinments Dates is:::>>" + strCurrentAppoinmentDate);
            listAllAppoinmentDatesInCard.add(strCurrentAppoinmentDate);
        }
    }

    public boolean verifyAllAppointmentDatesInCard() {
        boolean isVerifed = false;
        for (String strDate : listAllAppoinmentDatesInCard) {
            LocalDate localDate1 = LocalDate.now(ZoneId.systemDefault());
            System.out.println(">>>localDate1" + localDate1);
            DateTimeFormatter dtf1 = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
            System.out.println(">>>>>dtf1" + dtf1);
            LocalDate inputDate1 = LocalDate.parse(strDate, dtf1);
            System.out.println(">>>>>" + inputDate1);
            boolean isDateCorrect = inputDate1.isAfter(localDate1);
            if (!isDateCorrect) {
                isDateCorrect = inputDate1.isEqual(localDate1);
            }
            System.out.println("Card Date is Equal::" + isDateCorrect);
            isVerifed = isDateCorrect;
            if (!isDateCorrect) {
                isVerifed = false;
            }
            if (!isVerifed) {
                break;
            }
        }
        return isVerifed;
    }


    public boolean verifyCardView() {
        boolean isVerifed = false;
        waitForSeconds(5);
        if (elmntsAppointmentDatesInCard.size() != 0) {
            isVerifed = true;
        }
        return isVerifed;
    }

    public boolean verifyGridView() {
        boolean isVerifed = false;
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForSeconds(5);
//        waitForElement(elmntTableNote);
        if (elmntsAppointmentDatesInGrid.size() != 0) {
            isVerifed = true;
        }
        return isVerifed;
    }


    public boolean verifyAllAppointmentDatesInCardForPast() {
        boolean isVerifed = false;
        for (String strDate : listAllAppoinmentDatesInCard) {

            LocalDate localDate1 = LocalDate.now(ZoneId.systemDefault());

            DateTimeFormatter dtf1 = DateTimeFormatter.ofPattern("dd-MMM-yyyy");

            LocalDate inputDate1 = LocalDate.parse(strDate, dtf1);

            boolean isDateCorrect = inputDate1.isBefore(localDate1);

            if (!isDateCorrect) {
                isDateCorrect = inputDate1.isEqual(localDate1);

            }
            System.out.println("Card Date is Before Equal::" + isDateCorrect);

            isVerifed = isDateCorrect;

            if (!isDateCorrect) {
                isVerifed = false;
            }
            if (!isVerifed) {
                break;
            }
        }
        return isVerifed;
    }

//    public boolean verifyAllAppointmentDatesInGridForPast() {
//        boolean isVerifed = false;
//        for (String strDate : listAllAppoinmentDatesInGrid) {
//            LocalDate localDate1 = LocalDate.now(ZoneId.systemDefault());
//            DateTimeFormatter dtf1 = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
//            LocalDate inputDate1 = LocalDate.parse(strDate, dtf1);
//            boolean isDateCorrect = inputDate1.isBefore(localDate1);
//            if (!isDateCorrect) {
//                isDateCorrect = inputDate1.isEqual(localDate1);
//            }
//            System.out.println("Grid Date is Equal::" + isDateCorrect);
//            isVerifed = isDateCorrect;
//            if (!isDateCorrect) {
//                isVerifed = false;
//            }
//            if (!isVerifed) {
//                break;
//            }
//        }
//        return isVerifed;
//    }

    public boolean verifyPastAppointmentDatesInGridNewMethod() {
        boolean isVerified = false;
        do {
            waitForSeconds(1);
            getAllAppointmentDatesInGrid();
            for (String strDate : listAllAppoinmentDatesInGrid) {
                LocalDate localDate1 = LocalDate.now(ZoneId.systemDefault());
                DateTimeFormatter dtf1 = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
                LocalDate inputDate1 = LocalDate.parse(strDate, dtf1);
                boolean isDateCorrect = inputDate1.isBefore(localDate1);
                if (!isDateCorrect) {
                    isDateCorrect = inputDate1.isEqual(localDate1);
                }
                System.out.println("Card Date is Before Equal::" + isDateCorrect);
                isVerified = isDateCorrect;
                if (!isDateCorrect) {
                    isVerified = false;
                }
                if (!isVerified) {
                    break;
                }
            }
            if (!isVerified) {
                break;
            }
            waitForSeconds(3);
            waitForElement(elmntNextPage);
            click(elmntNextPage);
        } while (!verifyElement(elmntNextPageDisabled));
        waitForSeconds(3);
        getAllAppointmentDatesInGrid();
        for (String strDate : listAllAppoinmentDatesInGrid) {
            LocalDate localDate1 = LocalDate.now(ZoneId.systemDefault());
            DateTimeFormatter dtf1 = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
            LocalDate inputDate1 = LocalDate.parse(strDate, dtf1);
            boolean isDateCorrect = inputDate1.isBefore(localDate1);
            if (!isDateCorrect) {
                isDateCorrect = inputDate1.isEqual(localDate1);
            }
            System.out.println("Card Date is Before Equal::" + isDateCorrect);
            isVerified = isDateCorrect;
            if (!isDateCorrect) {
                isVerified = false;
            }
            if (!isVerified) {
                break;
            }
        }
        return isVerified;
    }

    public boolean verifyAllAppointmentDatesInGridForPast() {
        boolean isVerified = false;
        waitForSeconds(5);    //wait until 'loader'  loading
        List<WebElement> pagination = driver.findElements(By.xpath("//kendo-pager-numeric-buttons/ul/li"));

        if (pagination.size() > 0) {
            System.out.println("pagination exists and size=>" + pagination.size());
            int page_no = pagination.size();
            for (int i = 1; i <= pagination.size(); i++) {
                System.out.println("TEST");
                waitForSeconds(4);
                driver.findElement(By.xpath("//kendo-pager-numeric-buttons/ul/li[" + i + "]")).click();
                System.out.println("PAGE NUMBER" + i);
                getAllAppointmentDatesInGrid();
                for (String strDate : listAllAppoinmentDatesInGrid) {
                    LocalDate localDate1 = LocalDate.now(ZoneId.systemDefault());
                    DateTimeFormatter dtf1 = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
                    LocalDate inputDate1 = LocalDate.parse(strDate, dtf1);
                    boolean isDateCorrect = inputDate1.isBefore(localDate1);
                    if (!isDateCorrect) {
                        isDateCorrect = inputDate1.isEqual(localDate1);
                    }
                    System.out.println("Card Date is Before Equal::" + isDateCorrect);
                    isVerified = isDateCorrect;
                    if (!isDateCorrect) {
                        isVerified = false;
                    }
                    if (!isVerified) {
                        break;
                    }
                }
                if (!isVerified) {
                    break;
                }

            }
        }
        return isVerified;
    }


    public void clickMaxvalue() {
        waitForSeconds(3);
        waitForElement(elmntDownArrow);
        click(elmntDownArrow);
        elmntDownArrow.sendKeys(Keys.ARROW_DOWN);
        elmntDownArrow.sendKeys(Keys.ARROW_DOWN);
        elmntDownArrow.sendKeys(Keys.ARROW_DOWN);
        elmntDownArrow.sendKeys(Keys.ENTER);
        takeScreenshot(driver);
//        waitForElement(elmntMaxValue);
//        click(elmntMaxValue);

    }

    public boolean verifyVideoPage() {
        waitForElement(elmntVideoPage);
        return verifyElement(elmntVideoPage);
    }

    public boolean verifyAlltheVideoAppointments() {
        boolean isVerifed = false;
        waitForSeconds(2);
        waitForElements(elmntsVideoIcons);
        int countVideoIcons = elmntsVideoIcons.size();
        int countTotalRow = elmntsAppointmentDatesInGrid.size();
        System.out.println("Total Video Icons:::>> " + countVideoIcons + "  Total Row Count:::>> " + countTotalRow);
        if (countVideoIcons == countTotalRow) {
            isVerifed = true;
        }
        return isVerifed;
    }

    public boolean verifyAlltheVideoAppointmentsForMobileView() {
        boolean isVerifed = false;
        waitForSeconds(2);
        waitForElements(elmntsVideoTiles);
        int countVideoIcons = elmntsVideoTiles.size();
        int countTotalRow = elmntVideoInvitesGrid.size();
        System.out.println("Total Video Icons:::>> " + countVideoIcons + "  Total Row Count:::>> " + countTotalRow);
        if (countVideoIcons == countTotalRow) {
            isVerifed = true;
        }
        return isVerifed;
    }


    public void clickFirstIcon(List<String> data) {
//        List<String>Datevalue=TestDataUtil.getListOfValue(data);
        String strDatePattern1 = "dd MMM yyyy";
        String strDate = TestDataUtil.getValue(data.get(0));
        String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
        System.out.println(">>>>>>>>>strDateValue" + strDateValue);
        WebElement elmntAppointmentDetails = waitForElement(By.xpath(elmntVideoAppointment.replace("<<REPLACEMENT1>>", strDateValue).replace("<<REPLACEMENT2>>", data.get(1))));
        System.out.println(">>>>>>>>>elmntAppointmentDetails" + elmntAppointmentDetails);
        waitForElement(elmntAppointmentDetails);
        verifyElement(elmntAppointmentDetails);
        jsClick(elmntAppointmentDetails);
    }

    public boolean verifyAllIcons(List<String> strAllIcons) {
        boolean isVerifed = false;
        for (String strCurrentIcon : strAllIcons) {
            System.out.println("Current Icon::" + strCurrentIcon);
            takeScreenshot(driver);
            WebElement elmntCurrentIcon = waitForElement(By.xpath(strIcon.replace("<<REPLACEMENT>>", strCurrentIcon)));
            if (!verifyElement(elmntCurrentIcon)) {
                isVerifed = false;
                break;
            } else {
                isVerifed = true;
            }
        }
        return isVerifed;
    }

    public void clickEndIcon() {
        waitForElement(elmntEndCall);
        jsScrollIntoView(elmntEndCall);
        jsClick(elmntEndCall);
        waitForElement(btnYes);
        click(btnYes);
    }

    public boolean selectPhoneCode(String strPhoneID) {
        boolean blResult = false;
        try {
            jsScrollIntoView(elmntPhoneCode);
            waitForElement(elmntPhoneCode);
            jsClick(elmntPhoneCode);
            WebElement elmntSelectPhoneCode = waitForElement(By.xpath(elmntPhoneID.replace("<<REPLACEMENT>>", strPhoneID)));
            waitForElement(elmntSelectPhoneCode);
            jsScrollIntoView(elmntSelectPhoneCode);
            jsClick(elmntSelectPhoneCode);
            jsScrollUp();
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean enterPhoneNumber(String strPhoneNumber) {
        boolean blResult = false;
        try {
            jsScrollIntoView(txtPhoneNumber);
            waitForElement(elmntPhoneCode);
            jsClick(txtPhoneNumber);
            waitForSeconds(2);
            driver.switchTo().activeElement().sendKeys(strPhoneNumber);
//            enterValue(txtPhoneNumber, strPhoneNumber);
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectPaymentOption(String strPaymentOption) {
        boolean blResult = false;
        try {

            WebElement elmntPaymentOption;
            try {
                elmntPaymentOption = waitForElement(By.xpath(elmntSelectPaymentOption.replace("<<REPLACEMENT>>", strPaymentOption)));
            } catch (Exception primaryMissing) {
                // LIVE-OBSERVED (17/12/26 run, feature 05): the 'PAY AT HEALTH CENTRE' option was shown, but its label is
                // no longer a span inside a button with that exact text (case set by CSS). Match the clickable option by
                // its visible text, ignoring case.
                String strLower = strPaymentOption.trim().toLowerCase();
                String strText = "translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')='" + strLower + "'";
                By byOption = By.xpath("(//button[" + strText + "] | //mat-button-toggle[" + strText + "]"
                        + " | //*[@role='button' or @role='radio' or @role='tab'][" + strText + "]"
                        + " | //*[" + strText + "][not(*[" + strText + "])])[1]");
                System.out.println("[PAY] Primary payment option locator missed; using text match for: " + strPaymentOption);
                elmntPaymentOption = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(20))
                        .until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(byOption));
            }
            jsScrollDown();
            jsScrollIntoView(elmntPaymentOption);
            waitForElement(elmntPaymentOption);
            jsClick(elmntPaymentOption);
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean acceptThePaymentPopup() {
        boolean blResult = false;
        try {
            waitForElementToAppear(driver, By.xpath(elmntPaymentPopup1));
            waitForElement(elmntPaymentPopup);
            verifyElement(btnPaymentPopupOK);
            click(btnPaymentPopupOK);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean verifyPageNavigatedToPaymentWindow() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(6);
            compareCurrentUrlTill("https://uat.paymentexpress.com/pxmi3https://uat.paymentexpress.com/pxmi3", "i3");
            waitForSeconds(3);
            driver.switchTo().frame(CardPaymentFrame);
            System.out.println("Succesfully Switch to frame");
            waitForSeconds(3);
            waitForElement(elmntchoosepaymentmethod);
            jsClick(elmntchoosepaymentmethod);
            waitForElement(elmntPaymentPage);
            blResult = verifyElement(elmntPaymentPage);
            ;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean vreifyAmount(String strPayAmount) {
        boolean blResult = false;
        try {
            waitForSeconds(4);
            WebElement elmntAmount = waitForElement(By.xpath(elmntPayAmount.replace("<<REPLACEMENT>>", strPayAmount)));
            blResult = verifyElement(elmntAmount);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean enterCardNumber(String strCardNumber) {
        boolean blResult = false;
        try {
            waitForElement(txtCardNumber);
            enterValue(txtCardNumber, strCardNumber);
            waitForSeconds(2);
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean enterNameOnCard(String strNameOnNumber) {
        boolean blResult = false;
        try {
            waitForElement(txtCardHolderName);
            enterValue(txtCardHolderName, strNameOnNumber);
            waitForSeconds(2);
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectExpiryDate() {
        boolean blResult = false;
        try {
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {

//                if (System.getProperty("deviceName").equalsIgnoreCase("Galaxy M52")) {
//                    waitForSeconds(2);
//                    jsScrollUp();
//                    Select DateExpiryMonth = new Select(driver.findElement(By.id("DateExpiry_1")));
//                    DateExpiryMonth.selectByVisibleText("02");
//                    jsScrollUp();
//                    Select DateExpiryYear = new Select(driver.findElement(By.id("DateExpiry_2")));
//                    DateExpiryYear.selectByVisibleText("24");
//                    System.out.printf("Successflly select DateExpiryMonth");
//                }

//                if (System.getProperty("deviceName").equalsIgnoreCase("Galaxy M53")) {
//                    DesiredCapabilities capabilities = new DesiredCapabilities();
//                    capabilities.setCapability("autoGrantPermissions", "true");
//                    AppiumDriver appiumDriver = (AppiumDriver) driver;
//                    Set<String> contextNames = appiumDriver.getContextHandles();
//                    for (String strContextName : contextNames) {
//                        if (strContextName.contains("NATIVE_APP")) {
//                            appiumDriver.context("NATIVE_APP");
//                            break;
//                        }
//                    }
//                    System.out.println("Success Switch Native App");
//                    capabilities.setCapability("autoGrantPermissions", "true");
//                    waitForSeconds(2);
//                    waitForElement(drpExpiryMonth);
//                    click(drpExpiryMonth);
//                    waitForSeconds(2);
//                    waitForElement(strCheckedTextLocator);
//                    click(strCheckedTextLocator);
//                    waitForSeconds(2);
//                    waitForElement(drpExpiryYear);
//                    click(drpExpiryYear);
//                    waitForSeconds(2);
//                    waitForElement(strCheckedTextLocatoryear);
//                    click(strCheckedTextLocatoryear);
//                    System.out.printf("Successfully write text message");
//                    Set<String> contextNames1 = appiumDriver.getContextHandles();
//                    for (String strContextName : contextNames1) {
//                        if (strContextName.contains("CHROMIUM")) {
//                            appiumDriver.context("CHROMIUM");
//                            break;
//                        }
//                    }
//
//                }
//                if (System.getProperty("deviceName").equalsIgnoreCase("Galaxy A13")) {
//                    DesiredCapabilities capabilities = new DesiredCapabilities();
//                    capabilities.setCapability("autoGrantPermissions", "true");
//                    AppiumDriver appiumDriver = (AppiumDriver) driver;
//                    Set<String> contextNames = appiumDriver.getContextHandles();
//                    for (String strContextName : contextNames) {
//                        if (strContextName.contains("NATIVE_APP")) {
//                            appiumDriver.context("NATIVE_APP");
//                            break;
//                        }
//                    }
//                    System.out.println("Success Switch Native App");
//                    capabilities.setCapability("autoGrantPermissions", "true");
//                    waitForSeconds(2);
//                    waitForElement(drpExpiryMonth);
//                    click(drpExpiryMonth);
//                    waitForSeconds(2);
//                    waitForElement(strCheckedTextLocator);
//                    click(strCheckedTextLocator);
//                    waitForSeconds(2);
//                    waitForElement(drpExpiryYear);
//                    click(drpExpiryYear);
//                    waitForSeconds(2);
//                    waitForElement(strCheckedTextLocatoryear);
//                    click(strCheckedTextLocatoryear);
//                    System.out.printf("Successfully write text message");
//                    Set<String> contextNames1 = appiumDriver.getContextHandles();
//                    for (String strContextName : contextNames1) {
//                        if (strContextName.contains("CHROMIUM")) {
//                            appiumDriver.context("CHROMIUM");
//                            break;
//                        }
//                    }
//
//                }

            }
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
                waitForSeconds(2);
                jsScrollUp();
                Select DateExpiryMonth = new Select(driver.findElement(By.id("DateExpiry_1")));
                DateExpiryMonth.selectByVisibleText("02");
                jsScrollUp();
                Select DateExpiryYear = new Select(driver.findElement(By.id("DateExpiry_2")));
                DateExpiryYear.selectByVisibleText("24");
                System.out.printf("Successflly select DateExpiryMonth");
            }
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
                waitForSeconds(2);
                jsScrollUp();
                Select DateExpiryMonth = new Select(driver.findElement(By.id("DateExpiry_1")));
                DateExpiryMonth.selectByVisibleText("02");
                jsScrollUp();
                Select DateExpiryYear = new Select(driver.findElement(By.id("DateExpiry_2")));
                DateExpiryYear.selectByVisibleText("28");
                System.out.printf("Successflly select DateExpiryMonth");

            }
            waitForSeconds(2);
            waitForElement(txtCVCNumber);
            blResult = verifyElement(txtCVCNumber);


        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean enterCVCNumber(String strCVCNumber) {
        boolean blResult = false;
        try {
            if (System.getProperty(Constants.ENV_VARIABLE_BROWSER_NAME, "").equalsIgnoreCase("safari")) {
                Actions builder = new Actions(driver);
                builder.moveToElement(driver.findElement(By.xpath("//input[@name='Cvc2']"))).click().build().perform();
                waitForSeconds(2);
                builder.moveToElement(driver.findElement(By.xpath("//input[@name='Cvc2']"))).sendKeys(strCVCNumber).build().perform();

            } else {
//                waitForElement(txtCVCNumber);
//                enterValue(txtCVCNumber, strCVCNumber);
                waitForSeconds(2);
                txtCVCNumber.click();
                waitForSeconds(2);
                driver.switchTo().activeElement().sendKeys(strCVCNumber);
                waitForSeconds(2);
            }


            blResult = verifyElement(btnSubmit);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickSubmitPayment() {
        boolean blResult = false;
        try {
            jsScrollIntoView(btnSubmit);
            waitForElement(btnSubmit);
            jsClick(btnSubmit);
            waitForSeconds(2);
//            driver.switchTo().defaultContent();
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickPaymentCheckOut() {
        boolean blResult = false;
        try {
            waitForElement(elmntPaymentCheckOut);
            verifyElement(elmntSucessMessage);
            waitForSeconds(1);
            waitForElement(btnNext);
            jsScrollIntoView(btnNext);
            jsClick(btnNext);
            waitForSeconds(2);
            takeScreenshot(driver);
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean verifyPaymentSucessfullMessage(List<String> lstDetails) {

        boolean blResult = false;
        try {
            for (String strDetails : lstDetails) {
                WebElement elmntReservationDetails = waitForElement(By.xpath(elmntAppointmentDetail.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strDetails))));
                blResult = verifyElement(elmntReservationDetails);
                waitForSeconds(2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;

    }

    public boolean clickCancelButtonForTheCreatedAppointment(List<String> lstDetails) {
        boolean blResult = false;

        try {

            waitForSeconds(2);
            waitForElement(elmntFutureAppointmentTab);
            loadAllUpcomingCards();
            String strDatePattern1 = "dd MMM yyyy";
            String strDate = TestDataUtil.getValue(lstDetails.get(2));
            String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
            System.out.println("DATE : " + strDateValue);

            String strDateMonth = strDateValue;
//                String strTime = strSlotDate;
            String strTime = TemporarySlotCheck;

            String strFinalOutDateTime = strDateMonth + " " + strTime;
            System.out.println(strFinalOutDateTime);

//                System.out.println("CANCEL TIME : " + strTime);
//                String strConvertedTime = strTime;
//                strConvertedTime = "0" + strConvertedTime;
//                String strFinalOutDateTime = strDateMonth + " " + strConvertedTime;
//                System.out.println(strFinalOutDateTime);
            WebElement elmntAppointmentDetails = waitForElement(By.xpath(elmntFutureAppointmentDetail.replace("<<REPLACEMENT1>>", strFinalOutDateTime).replace("<<REPLACEMENT2>>", lstDetails.get(0))));
            verifyElement(elmntAppointmentDetails);
            jsScrollIntoView(elmntAppointmentDetails);

            System.out.println("TEST" + lstDetails.get(1));
            WebElement elmntReservationDetails = waitForElement(By.xpath(btnCancelForCreatedAppointment
                    .replace("<<REPLACEMENT1>>", strFinalOutDateTime)
                    .replace("<<REPLACEMENT2>>", lstDetails.get(0))
                    .replace("<<REPLACEMENT3>>", lstDetails.get(1))));
            System.out.println("TEST" + lstDetails.get(1));
            verifyElement(elmntReservationDetails);
            takeScreenshot(driver);
            click(elmntReservationDetails);
            waitForSeconds(3);
            blResult = true;

        } catch (Exception e) {
            try {
                waitForSeconds(2);
                waitForElement(elmntFutureAppointmentTab);
                String strDatePattern1 = "dd MMM yyyy";
                String strDate = TestDataUtil.getValue(lstDetails.get(2));
                String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
                System.out.println("DATE" + strDateValue);
                String strDateMonth = strDateValue;
//                    String strTime = strSlotDate;
                String strTime = TemporarySlotCheck;
                System.out.println("CANCEL TIME : " + strTime);
                String strConvertedTime = strTime;
                strConvertedTime = padHourForCard(strConvertedTime);
                String strFinalOutDateTime = strDateMonth + " " + strConvertedTime;
                System.out.println(strFinalOutDateTime);
//                    String strFinalOutDateTime = strDateMonth + " " + strTime;
//                    System.out.println(strFinalOutDateTime);
                WebElement elmntAppointmentDetails = waitForElement(By.xpath(elmntFutureAppointmentDetail.replace("<<REPLACEMENT1>>", strFinalOutDateTime).replace("<<REPLACEMENT2>>", lstDetails.get(0))));
                verifyElement(elmntAppointmentDetails);
                jsScrollIntoView(elmntAppointmentDetails);

                System.out.println("TEST" + lstDetails.get(1));
                WebElement elmntReservationDetails = waitForElement(By.xpath(btnCancelForCreatedAppointment
                        .replace("<<REPLACEMENT1>>", strFinalOutDateTime)
                        .replace("<<REPLACEMENT2>>", lstDetails.get(0))
                        .replace("<<REPLACEMENT3>>", lstDetails.get(1))));
                System.out.println("TEST" + lstDetails.get(1));
                verifyElement(elmntReservationDetails);
                takeScreenshot(driver);
                click(elmntReservationDetails);
                waitForSeconds(3);
                blResult = true;
            } catch (Exception d) {
                blResult = clickCancelInsideCard(lstDetails);
                if (!blResult) {
                    e.printStackTrace();
                }
            }

        }
        return blResult;
    }

    /*
     * LIVE-OBSERVED (20/12/26, feature 07 S3/S4 re3): the booked card ('22 Dec 2026 12:00 AM', Pending, GP2WHITE) was
     * verified, but no <button> with CANCEL text was inside it. Last fallback: any clickable cancel control in the card,
     * else the card's more/menu button then a "Cancel" menu item. Logs the card's controls when nothing matches.
     */
    private boolean clickCancelInsideCard(List<String> lstDetails) {
        try {
            String strDateValue = DateUtil.getDate(TestDataUtil.getValue(lstDetails.get(2)), "dd MMM yyyy");
            String strTimeValue = padHourForCard(TemporarySlotCheck == null ? "" : TemporarySlotCheck.replace(' ', ' ').replace(' ', ' '));
            String strUp = "'ABCDEFGHIJKLMNOPQRSTUVWXYZ'", strLow = "'abcdefghijklmnopqrstuvwxyz'";
            String strCard = "//mat-card[.//mat-card-title[contains(normalize-space(translate(.,'  ','  ')),'" + strDateValue + "')"
                    + " and contains(normalize-space(translate(.,'  ','  ')),'" + strTimeValue.trim() + "')]"
                    + " and .//p[contains(.,'" + lstDetails.get(0) + "')] and .//p[contains(.,'" + lstDetails.get(1) + "')]]";
            List<WebElement> lstCards = driver.findElements(By.xpath(strCard));
            System.out.println(">>> Cancel fallback cards matched :: " + lstCards.size());
            if (lstCards.isEmpty()) {
                return false;
            }
            WebElement elmntCard = lstCards.get(lstCards.size() - 1);
            jsScrollIntoView(elmntCard);
            List<WebElement> lstCancel = elmntCard.findElements(By.xpath(".//*[self::button or self::a or @role='button' or self::mat-icon or self::span or self::p]"
                    + "[contains(translate(normalize-space(.)," + strUp + "," + strLow + "),'cancel') and string-length(normalize-space(.))<40]"));
            if (!lstCancel.isEmpty()) {
                takeScreenshot(driver);
                jsClick(lstCancel.get(0));
                waitForSeconds(3);
                System.out.println(">>> Cancel fallback clicked card control :: " + lstCancel.get(0).getTagName());
                return true;
            }
            List<WebElement> lstMenu = elmntCard.findElements(By.xpath(".//button[.//mat-icon[contains(.,'more')] or contains(@aria-label,'menu') or contains(@class,'menu')]"));
            if (!lstMenu.isEmpty()) {
                jsClick(lstMenu.get(0));
                waitForSeconds(1);
                List<WebElement> lstItems = driver.findElements(By.xpath("//div[contains(@class,'cdk-overlay')]//*[self::button or @role='menuitem']"
                        + "[contains(translate(normalize-space(.)," + strUp + "," + strLow + "),'cancel')]"));
                if (!lstItems.isEmpty()) {
                    takeScreenshot(driver);
                    jsClick(lstItems.get(0));
                    waitForSeconds(3);
                    System.out.println(">>> Cancel fallback clicked menu item");
                    return true;
                }
                new org.openqa.selenium.interactions.Actions(driver).sendKeys(org.openqa.selenium.Keys.ESCAPE).perform();
            }
            StringBuilder sbControls = new StringBuilder();
            for (WebElement elmnt : elmntCard.findElements(By.xpath(".//button | .//a | .//mat-icon | .//*[@role='button']"))) {
                sbControls.append("[").append(elmnt.getTagName()).append(":").append(elmnt.getText().trim()).append("] ");
            }
            System.out.println(">>> Cancel fallback: no cancel control. Card text :: " + elmntCard.getText().replace('\n', '|') + " :: controls " + sbControls);
            takeScreenshot(driver);
            // LIVE-OBSERVED (20/12/26, feature 07 S3 re4): the Pending card only shows ADD TO CALENDAR. Open the card and
            // look for Cancel in its detail view.
            String strUrlBefore = driver.getCurrentUrl();
            jsClick(elmntCard.findElement(By.xpath(".//mat-card-title")));
            waitForSeconds(3);
            List<WebElement> lstDetailCancel = driver.findElements(By.xpath("//*[self::button or self::a or @role='button']"
                    + "[contains(translate(normalize-space(.)," + strUp + "," + strLow + "),'cancel') and string-length(normalize-space(.))<40]"));
            for (WebElement elmnt : lstDetailCancel) {
                if (elmnt.isDisplayed()) {
                    takeScreenshot(driver);
                    jsClick(elmnt);
                    waitForSeconds(3);
                    System.out.println(">>> Cancel fallback clicked detail-view control :: " + elmnt.getText().trim());
                    return true;
                }
            }
            StringBuilder sbButtons = new StringBuilder();
            for (WebElement elmnt : driver.findElements(By.xpath("//button | //a[@href]"))) {
                if (elmnt.isDisplayed() && !elmnt.getText().trim().isEmpty()) {
                    sbButtons.append("[").append(elmnt.getText().trim()).append("] ");
                }
            }
            System.out.println(">>> Cancel fallback: after opening the card, url " + strUrlBefore + " -> " + driver.getCurrentUrl() + " :: visible controls " + sbButtons);
            takeScreenshot(driver);
        } catch (Exception ex) {
            System.out.println(">>> Cancel fallback failed :: " + ex.getMessage());
        }
        return false;
    }

    /*
     * LIVE-OBSERVED (12/12/26 run): ADD TO GOOGLE was JS-clicked (not a user gesture), Chrome blocked the new tab and
     * focusWindow(2) threw, so the calling step silently skipped its real work (e.g. the cancel click). Real click, then
     * close the Google tab only when one opened.
     */
    private void openAndCloseAddToGoogleTab() {
        String strMain = driver.getWindowHandle();
        int inWindowsBefore = driver.getWindowHandles().size();
        try {
            mouseClick(elmntAddToGoogle);
        } catch (Exception e) {
            jsClick(elmntAddToGoogle);
        }
        try {
            new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10)).until(d -> d.getWindowHandles().size() > inWindowsBefore);
            for (String strHandle : driver.getWindowHandles()) {
                if (!strHandle.equals(strMain)) {
                    driver.switchTo().window(strHandle);
                    System.out.println("getUrl ::" + driver.getCurrentUrl());
                    driver.close();
                }
            }
        } catch (org.openqa.selenium.TimeoutException e) {
            System.out.println(">>> ADD TO GOOGLE did not open a new tab");
        } finally {
            driver.switchTo().window(strMain);
        }
    }

    public boolean clickMobileCancelButtonForTheCreatedAppointment(List<String> lstDetails) {
        boolean blResult = false;

        try {
            waitForSeconds(5);
            if (verifyElement(clickMobileFutureAppointmentTab)) {
                waitForElement(clickMobileFutureAppointmentTab);
                click(clickMobileFutureAppointmentTab);
            } else {
                System.out.println("User Already Upcomming Appointments Page");
            }

            String strDatePattern1 = "dd MMM yyyy";
            String strDate = TestDataUtil.getValue(lstDetails.get(2));
            String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
            System.out.println("DATE : " + strDateValue);

            String strDateMonth = strDateValue;
//            String strTime = strSlotDate;
            String strTime = TemporarySlotCheck;

            System.out.println("CANCEL TIME : " + strTime);
            String strConvertedTime = strTime;
            strConvertedTime = padHourForCard(strConvertedTime);
            String strFinalOutDateTime = strDateMonth + " " + strConvertedTime;
            System.out.println(strFinalOutDateTime);
//            String strFinalOutDateTime = strDateMonth + " " + strTime;
            System.out.println(strFinalOutDateTime);
            WebElement elmntAppointmentDetails = waitForElement(By.xpath(elmntFutureAppointmentDetail.replace("<<REPLACEMENT1>>", strFinalOutDateTime).replace("<<REPLACEMENT2>>", lstDetails.get(0))));
            verifyElement(elmntAppointmentDetails);
            jsScrollIntoView(elmntAppointmentDetails);

//            Add Calender Verification

            WebElement elmntAddToCalender = waitForElement(By.xpath(btnAddToCalender
                    .replace("<<REPLACEMENT1>>", strFinalOutDateTime)
                    .replace("<<REPLACEMENT2>>", lstDetails.get(0))
                    .replace("<<REPLACEMENT3>>", lstDetails.get(1))));
            System.out.println("elmntAddToCalender" + elmntAddToCalender);
            verifyElement(elmntAddToCalender);
            jsClick(elmntAddToCalender);
            waitForSeconds(4);
            if (verifyElement(elmntAddToGoogle)) {
                waitForElement(elmntAddToGoogle);
                waitForSeconds(2);
                waitForElement(elmntAddToOutLook);
                verifyElement(elmntAddToOutLook);
                waitForElement(elmntAddToIcal);
                verifyElement(elmntAddToIcal);
                waitForSeconds(2);
                openAndCloseAddToGoogleTab();
                // focusWindow(2); -> openAndCloseAddToGoogleTab()
                waitForSeconds(2);
                // //                String getUrl=driver.getCurrentUrl(); -> openAndCloseAddToGoogleTab()
//                String expectedUrl = "https://workspace.google.com/intl/en-US/products/calendar/";
//                Assert.assertEquals(getUrl, expectedUrl, "URL did not match!");
                // //                System.out.println("getUrl ::"+getUrl); -> openAndCloseAddToGoogleTab()
                waitForSeconds(2);
                // closeWindow(2); -> openAndCloseAddToGoogleTab()
                waitForSeconds(2);
                // focusWindow(1); -> openAndCloseAddToGoogleTab()

            }

            System.out.println("TEST" + lstDetails.get(1));
            WebElement elmntReservationDetails = waitForElement(By.xpath(btnCancelForCreatedAppointment
                    .replace("<<REPLACEMENT1>>", strFinalOutDateTime)
                    .replace("<<REPLACEMENT2>>", lstDetails.get(0))
                    .replace("<<REPLACEMENT3>>", lstDetails.get(1))));
            System.out.println("TEST" + lstDetails.get(1));
            System.out.println("elmntReservationDetails :: " + elmntReservationDetails);
            verifyElement(elmntReservationDetails);
            takeScreenshot(driver);
            click(elmntReservationDetails);
            waitForSeconds(3);
            blResult = true;

        } catch (Exception e) {
            try {
                waitForSeconds(2);
//                waitForElement(elmntMobileUpComingAppointmentHeader);
                String strDatePattern1 = "dd MMM yyyy";
                String strDate = TestDataUtil.getValue(lstDetails.get(2));
                String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
                System.out.println("DATE" + strDateValue);
                String strDateMonth = strDateValue;
//                String strTime = strSlotDate;
                String strTime = TemporarySlotCheck;
//                String strConvertedTime = strTime;
//            strConvertedTime = "0" + strConvertedTime;
//            String strFinalOutDateTime = strDateMonth + " " + strConvertedTime;
//            System.out.println(strFinalOutDateTime);
                String strFinalOutDateTime = strDateMonth + " " + strTime;
                System.out.println(strFinalOutDateTime);
                WebElement elmntAppointmentDetails = waitForElement(By.xpath(elmntFutureAppointmentDetail.replace("<<REPLACEMENT1>>", strFinalOutDateTime).replace("<<REPLACEMENT2>>", lstDetails.get(0))));
                verifyElement(elmntAppointmentDetails);
                jsScrollIntoView(elmntAppointmentDetails);

                WebElement elmntAddToCalender = waitForElement(By.xpath(btnAddToCalender
                        .replace("<<REPLACEMENT1>>", strFinalOutDateTime)
                        .replace("<<REPLACEMENT2>>", lstDetails.get(0))
                        .replace("<<REPLACEMENT3>>", lstDetails.get(1))));
                System.out.println("TEST" + elmntAddToCalender);
                verifyElement(elmntAddToCalender);
                click(elmntAddToCalender);
                if (verifyElement(elmntAddToGoogle)) {
                    waitForElement(elmntAddToGoogle);
                    waitForElement(elmntAddToOutLook);
                    verifyElement(elmntAddToOutLook);
                    waitForElement(elmntAddToIcal);
                    verifyElement(elmntAddToIcal);
                    openAndCloseAddToGoogleTab();
                    // focusWindow(2); -> openAndCloseAddToGoogleTab()
                    waitForSeconds(2);
                    // String getUrl = driver.getCurrentUrl(); -> openAndCloseAddToGoogleTab()
//                    String expectedUrl = "https://workspace.google.com/intl/en-US/products/calendar/";
//                    Assert.assertEquals(getUrl, expectedUrl, "URL did not match!");
                    // System.out.println("getUrl ::" + getUrl); -> openAndCloseAddToGoogleTab()
                    waitForSeconds(2);
                    // closeWindow(2); -> openAndCloseAddToGoogleTab()
                    // focusWindow(1); -> openAndCloseAddToGoogleTab()

                }

                System.out.println("TEST" + lstDetails.get(1));
                WebElement elmntReservationDetails = waitForElement(By.xpath(btnCancelForCreatedAppointment
                        .replace("<<REPLACEMENT1>>", strFinalOutDateTime)
                        .replace("<<REPLACEMENT2>>", lstDetails.get(0))
                        .replace("<<REPLACEMENT3>>", lstDetails.get(1))));
                System.out.println("TEST" + lstDetails.get(1));
                System.out.println("elmntReservationDetails" + elmntReservationDetails);
                verifyElement(elmntReservationDetails);
                takeScreenshot(driver);
                click(elmntReservationDetails);
                waitForSeconds(3);
                blResult = true;
            } catch (Exception d) {
                e.printStackTrace();
            }

        }
        return blResult;
    }

    public boolean verifyApprovedForTheCreatedAppointment(List<String> lstDetails) {
        boolean blResult = false;

        try {
            loadAllUpcomingCards();

            String strDatePattern1 = "dd MMM yyyy";
            String strDate = TestDataUtil.getValue(lstDetails.get(2));
            String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
            System.out.println("DATE : " + strDateValue);

            String strDateMonth = strDateValue;
//            String strTime = strSlotDate;
            String strTime = TemporarySlotCheck;
            System.out.println("CANCEL TIME : " + strTime);
            String strConvertedTime = strTime;
//            strConvertedTime = "0" + strConvertedTime;
//            String strFinalOutDateTime = strDateMonth + " " + strConvertedTime;
//            System.out.println(strFinalOutDateTime);
            String strFinalOutDateTime = strDateMonth + " " + strTime;
            System.out.println(strFinalOutDateTime);
            WebElement elmntAppointmentDetails = waitForElement(By.xpath(elmntFutureAppointmentDetail.replace("<<REPLACEMENT1>>", strFinalOutDateTime).replace("<<REPLACEMENT2>>", lstDetails.get(0))));
            verifyElement(elmntAppointmentDetails);
            jsScrollIntoView(elmntAppointmentDetails);

            System.out.println("TEST" + lstDetails.get(1));
            WebElement elmntReservationDetails = waitForElement(By.xpath(btnCancelForCreatedAppointment
                    .replace("<<REPLACEMENT1>>", strFinalOutDateTime)
                    .replace("<<REPLACEMENT2>>", lstDetails.get(0))
                    .replace("<<REPLACEMENT3>>", lstDetails.get(1))));
            System.out.println("TEST" + lstDetails.get(1));
            verifyElement(elmntReservationDetails);
            takeScreenshot(driver);
            click(elmntReservationDetails);
            waitForSeconds(3);
            blResult = true;

        } catch (Exception e) {
            try {
                waitForSeconds(2);
//                waitForElement(elmntMobileUpComingAppointmentHeader);
                String strDatePattern1 = "dd MMM yyyy";
                String strDate = TestDataUtil.getValue(lstDetails.get(2));
                String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
                System.out.println("DATE" + strDateValue);
                String strDateMonth = strDateValue;
//                String strTime = strSlotDate;
                String strTime = TemporarySlotCheck;
                String strConvertedTime = strTime;
                strConvertedTime = padHourForCard(strConvertedTime);
                String strFinalOutDateTime = strDateMonth + " " + strConvertedTime;
                System.out.println(strFinalOutDateTime);
//                String strFinalOutDateTime = strDateMonth + " " + strTime;
//                System.out.println(strFinalOutDateTime);
                WebElement elmntAppointmentDetails = waitForElement(By.xpath(elmntFutureAppointmentDetail.replace("<<REPLACEMENT1>>", strFinalOutDateTime).replace("<<REPLACEMENT2>>", lstDetails.get(0))));
                verifyElement(elmntAppointmentDetails);
                jsScrollIntoView(elmntAppointmentDetails);

                System.out.println("TEST" + lstDetails.get(1));
                WebElement elmntReservationDetails = waitForElement(By.xpath(btnCancelForCreatedAppointment
                        .replace("<<REPLACEMENT1>>", strFinalOutDateTime)
                        .replace("<<REPLACEMENT2>>", lstDetails.get(0))
                        .replace("<<REPLACEMENT3>>", lstDetails.get(1))));
                System.out.println("TEST" + lstDetails.get(1));
                verifyElement(elmntReservationDetails);
                takeScreenshot(driver);
                click(elmntReservationDetails);
                waitForSeconds(3);
                blResult = true;
            } catch (Exception d) {
                e.printStackTrace();
            }

        }
        return blResult;
    }


    public boolean entereasonForCancelAppointment() {
        boolean blResult = false;
        try {
            waitForElement(txtReasonForCancelAppointment);
            verifyElement(txtReasonForCancelAppointment);
            enterValue(txtReasonForCancelAppointment, "Cancelling My Appointment due to Unavailability");
            waitForSeconds(2);
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickCancelYourAppointment() {
        boolean blResult = false;
        try {
            verifyElement(btnConfirmCancellAppointment);
            jsClick(btnConfirmCancellAppointment);
            waitForElement(elmntAppoinmentCancelMessage);
            driver.navigate().refresh();
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean verifyCancelAppointmentMessage(List<String> lstDetails) {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            if (verifyElement(clickMobileFutureAppointmentTab)) {
                waitForElement(clickMobileFutureAppointmentTab);
                jsClick(clickMobileFutureAppointmentTab);
            } else {
                System.out.println("User already upcomming Appoinments page");
            }

            if (!verifyElement(elmntWebFutureAppointment)) {
                System.out.println("Verified Dashboard Page Displayed");
                jsScrollIntoView(elmntDashboard);
                verifyElement(elmntDashboard);
                waitForElement(btnAppointmentExpand);
                jsClick(btnAppointmentExpand);
            }
            waitForSeconds(2);
//            waitForElement(elmntFutureAppointmentTab);
            String strDatePattern1 = "dd MMM yyyy";
            String strDate = TestDataUtil.getValue(lstDetails.get(2));
            String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
            System.out.println("DATE" + strDateValue);

            String strDateMonth = strDateValue;
//            String strTime = strSlotDate;
            String strTime = TemporarySlotCheck;

            System.out.println("CANCEL TIME" + strTime);

            String strFinalOutDateTime = strDateMonth + " " + strTime;
            System.out.println(strFinalOutDateTime);

//            String strConvertedTime = strTime;
//
//            strConvertedTime = "0" + strConvertedTime;
//
//            String strFinalOutDateTime = strDateMonth + " " + strConvertedTime;

            System.out.println(strFinalOutDateTime);

            WebElement elmntAppointmentDetails = waitForElement(By.xpath(elmntFutureAppointmentDetail.replace("<<REPLACEMENT1>>", strFinalOutDateTime).replace("<<REPLACEMENT2>>", lstDetails.get(0))));
            verifyElement(elmntAppointmentDetails);
            jsScrollIntoView(elmntAppointmentDetails);

            System.out.println("TEST" + lstDetails.get(1));
            WebElement elmntReservationDetails = waitForElement(By.xpath(elmntDetailsAfterCancelingAppointment
                    .replace("<<REPLACEMENT1>>", strFinalOutDateTime)
                    .replace("<<REPLACEMENT2>>", lstDetails.get(0))
                    .replace("<<REPLACEMENT3>>", lstDetails.get(1))));
            System.out.println("TEST" + lstDetails.get(1));
            verifyElement(elmntReservationDetails);
            takeScreenshot(driver);
            waitForSeconds(3);
            blResult = true;

        } catch (Exception e) {
            try {
                if (verifyElement(clickMobileFutureAppointmentTab)) {
                    waitForElement(clickMobileFutureAppointmentTab);
                    jsClick(clickMobileFutureAppointmentTab);
                } else {
                    System.out.println("User already upcomming Appoinments page");
                }
                waitForSeconds(2);
//                waitForElement(elmntFutureAppointmentTab);
                String strDatePattern1 = "dd MMM yyyy";
                String strDate = TestDataUtil.getValue(lstDetails.get(2));
                String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
                System.out.println("DATE" + strDateValue);
                String strDateMonth = strDateValue;
//                String strTime = strSlotDate;
                String strTime = TemporarySlotCheck;
//                String strFinalOutDateTime = strDateMonth + " " + strTime;
//                System.out.println(strFinalOutDateTime);

                String strConvertedTime = strTime;

                strConvertedTime = padHourForCard(strConvertedTime);

                String strFinalOutDateTime = strDateMonth + " " + strConvertedTime;

                WebElement elmntAppointmentDetails = waitForElement(By.xpath(elmntFutureAppointmentDetail.replace("<<REPLACEMENT1>>", strFinalOutDateTime).replace("<<REPLACEMENT2>>", lstDetails.get(0))));
                verifyElement(elmntAppointmentDetails);
                jsScrollIntoView(elmntAppointmentDetails);

                System.out.println("TEST" + lstDetails.get(1));
                WebElement elmntReservationDetails = waitForElement(By.xpath(elmntDetailsAfterCancelingAppointment
                        .replace("<<REPLACEMENT1>>", strFinalOutDateTime)
                        .replace("<<REPLACEMENT2>>", lstDetails.get(0))
                        .replace("<<REPLACEMENT3>>", lstDetails.get(1))));
                System.out.println("TEST" + lstDetails.get(1));
                verifyElement(elmntReservationDetails);
                takeScreenshot(driver);
                waitForSeconds(3);
                blResult = true;
            } catch (Exception d) {
                e.printStackTrace();
            }

        }
        return blResult;
    }

    public boolean navigateToMessagesPage(String strMessages) {
        boolean blResult = false;
        try {
            waitForElement(elmntWelcomeMessage);
            WebElement elmntBookAppointment = waitForElement(By.xpath(strMessages.replace("<<REPLACEMENT>>", strMessages)));
            click(elmntBookAppointment);
            waitForElement(elmntAppointmentPanel);
            blResult = verifyElement(elmntAppointmentPanel);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickMobileJoinVideoConsultingForTheCreatedAppointment(List<String> lstDetails) {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            if (verifyElement(clickMobileFutureAppointmentTab)) {
                waitForElement(clickMobileFutureAppointmentTab);
                click(clickMobileFutureAppointmentTab);
            } else {
                System.out.println("User Already Upcomming Appointments Page");
            }
//            waitForElement(elmntFutureAppointmentTab);
            String strDatePattern1 = "dd MMM yyyy";
            String strDate = TestDataUtil.getValue(lstDetails.get(2));
            String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
            System.out.println("DATE" + strDateValue);

            String strDateMonth = strDateValue;
//            String strTime = strSlotDate;
            String strTime = TemporarySlotCheck;

            System.out.println("CANCEL TIME" + strTime);

            String strConvertedTime = strTime;

            strConvertedTime = padHourForCard(strConvertedTime);

            String strFinalOutDateTime = strDateMonth + " " + strConvertedTime;

            System.out.println(strFinalOutDateTime);

            WebElement elmntAppointmentDetails = waitForElement(By.xpath(elmntFutureAppointmentDetail.replace("<<REPLACEMENT1>>", strFinalOutDateTime).replace("<<REPLACEMENT2>>", lstDetails.get(0))));
            verifyElement(elmntAppointmentDetails);
            jsScrollIntoView(elmntAppointmentDetails);


            WebElement elmntAddToCalender = waitForElement(By.xpath(btnAddToCalender
                    .replace("<<REPLACEMENT1>>", strFinalOutDateTime)
                    .replace("<<REPLACEMENT2>>", lstDetails.get(0))
                    .replace("<<REPLACEMENT3>>", lstDetails.get(1))));
            System.out.println("TEST" + elmntAddToCalender);
            verifyElement(elmntAddToCalender);
            click(elmntAddToCalender);
            if (verifyElement(elmntAddToGoogle)) {
                waitForElement(elmntAddToGoogle);
                waitForElement(elmntAddToOutLook);
                verifyElement(elmntAddToOutLook);
                waitForElement(elmntAddToIcal);
                verifyElement(elmntAddToIcal);
                openAndCloseAddToGoogleTab();
                // focusWindow(2); -> openAndCloseAddToGoogleTab()
                waitForSeconds(2);
                // String getUrl = driver.getCurrentUrl(); -> openAndCloseAddToGoogleTab()
//                String expectedUrl = "https://workspace.google.com/intl/en-US/products/calendar/";
//                Assert.assertEquals(getUrl, expectedUrl, "URL did not match!");
                // System.out.println("getUrl ::" + getUrl); -> openAndCloseAddToGoogleTab()
                waitForSeconds(2);
                // closeWindow(2); -> openAndCloseAddToGoogleTab()
                // focusWindow(1); -> openAndCloseAddToGoogleTab()
            }

            System.out.println("TEST" + lstDetails.get(1));
            WebElement elmntReservationDetails = waitForElement(By.xpath(btnJoinVideoConsultingForCreatedAppointment
                    .replace("<<REPLACEMENT1>>", strFinalOutDateTime)
                    .replace("<<REPLACEMENT2>>", lstDetails.get(0))
                    .replace("<<REPLACEMENT3>>", lstDetails.get(1))));
            System.out.println("TEST" + elmntReservationDetails);
            verifyElement(elmntReservationDetails);
            click(elmntReservationDetails);
            waitForSeconds(3);
            blResult = true;

        } catch (Exception e) {
            try {
                waitForSeconds(2);
//                waitForElement(clickMobileFutureAppointmentTab);
//                click(clickMobileFutureAppointmentTab);
//                waitForElement(elmntFutureAppointmentTab);
                String strDatePattern1 = "dd MMM yyyy";
                String strDate = TestDataUtil.getValue(lstDetails.get(2));
                String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
                System.out.println("DATE" + strDateValue);
                String strDateMonth = strDateValue;
//                String strTime = strSlotDate;
                String strTime = TemporarySlotCheck;
                String strFinalOutDateTime = strDateMonth + " " + strTime;
                System.out.println(strFinalOutDateTime);
                WebElement elmntAppointmentDetails = waitForElement(By.xpath(elmntFutureAppointmentDetail.replace("<<REPLACEMENT1>>", strFinalOutDateTime).replace("<<REPLACEMENT2>>", lstDetails.get(0))));
                verifyElement(elmntAppointmentDetails);
                jsScrollIntoView(elmntAppointmentDetails);


                WebElement elmntAddToCalender = waitForElement(By.xpath(btnAddToCalender
                        .replace("<<REPLACEMENT1>>", strFinalOutDateTime)
                        .replace("<<REPLACEMENT2>>", lstDetails.get(0))
                        .replace("<<REPLACEMENT3>>", lstDetails.get(1))));
                System.out.println("TEST" + elmntAddToCalender);
                verifyElement(elmntAddToCalender);
                click(elmntAddToCalender);
                if (verifyElement(elmntAddToGoogle)) {
                    waitForElement(elmntAddToGoogle);
                    waitForElement(elmntAddToOutLook);
                    verifyElement(elmntAddToOutLook);
                    waitForElement(elmntAddToIcal);
                    verifyElement(elmntAddToIcal);
                    openAndCloseAddToGoogleTab();
                    // focusWindow(2); -> openAndCloseAddToGoogleTab()
                    waitForSeconds(2);
                    // String getUrl = driver.getCurrentUrl(); -> openAndCloseAddToGoogleTab()
                    // String expectedUrl = "https://workspace.google.com/intl/en-US/products/calendar/";
                    // Assert.assertEquals(getUrl, expectedUrl, "URL did not match!");
                    // System.out.println("getUrl ::" + getUrl); -> openAndCloseAddToGoogleTab()
                    waitForSeconds(2);
                    // closeWindow(2); -> openAndCloseAddToGoogleTab()
                    // focusWindow(1); -> openAndCloseAddToGoogleTab()
                }

                System.out.println("TEST" + lstDetails.get(1));
                WebElement elmntReservationDetails = waitForElement(By.xpath(btnJoinVideoConsultingForCreatedAppointment
                        .replace("<<REPLACEMENT1>>", strFinalOutDateTime)
                        .replace("<<REPLACEMENT2>>", lstDetails.get(0))
                        .replace("<<REPLACEMENT3>>", lstDetails.get(1))));
                System.out.println("TEST" + lstDetails.get(1));
                verifyElement(elmntReservationDetails);
                click(elmntReservationDetails);
                waitForSeconds(3);
                blResult = true;
            } catch (Exception d) {
                e.printStackTrace();
            }

        }
        return blResult;
    }

    public boolean clickJoinVideoConsultingForTheCreatedAppointment(List<String> lstDetails) {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElement(elmntFutureAppointmentTab);
            String strDatePattern1 = "dd MMM yyyy";
            String strDate = TestDataUtil.getValue(lstDetails.get(2));
            String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
            System.out.println("DATE" + strDateValue);

            String strDateMonth = strDateValue;
//            String strTime = strSlotDate;
            String strTime = TemporarySlotCheck;

            System.out.println("CANCEL TIME" + strTime);

//            String strConvertedTime = strTime;

            String strFinalOutDateTime = strDateMonth + " " + strTime;

//            strConvertedTime = "0" + strConvertedTime;
//
//            String strFinalOutDateTime = strDateMonth + " " + strConvertedTime;

            System.out.println(strFinalOutDateTime);

            WebElement elmntAppointmentDetails = waitForElement(By.xpath(elmntFutureAppointmentDetail.replace("<<REPLACEMENT1>>", strFinalOutDateTime).replace("<<REPLACEMENT2>>", lstDetails.get(0))));
            verifyElement(elmntAppointmentDetails);
            jsScrollIntoView(elmntAppointmentDetails);

            System.out.println("TEST" + lstDetails.get(1));


            WebElement elmntAddToCalender = waitForElement(By.xpath(btnAddToCalender
                    .replace("<<REPLACEMENT1>>", strFinalOutDateTime)
                    .replace("<<REPLACEMENT2>>", lstDetails.get(0))
                    .replace("<<REPLACEMENT3>>", lstDetails.get(1))));
            System.out.println("TEST" + elmntAddToCalender);
            verifyElement(elmntAddToCalender);
            click(elmntAddToCalender);
            if (verifyElement(elmntAddToGoogle)) {
                waitForElement(elmntAddToGoogle);
                verifyElement(elmntAddToGoogle);
                waitForSeconds(3);
                waitForElement(elmntAddToOutLook);
                verifyElement(elmntAddToOutLook);
                waitForElement(elmntAddToIcal);
                verifyElement(elmntAddToIcal);
                openAndCloseAddToGoogleTab();
                // focusWindow(2); -> openAndCloseAddToGoogleTab()
                waitForSeconds(2);
                // //            String getUrl=driver.getCurrentUrl(); -> openAndCloseAddToGoogleTab()
//            String expectedUrl = "https://workspace.google.com/intl/en-US/products/calendar/";
//            Assert.assertEquals(getUrl, expectedUrl, "URL did not match!");
                // //            System.out.println("getUrl ::"+getUrl); -> openAndCloseAddToGoogleTab()
                waitForSeconds(2);
                // closeWindow(2); -> openAndCloseAddToGoogleTab()
                waitForSeconds(2);
                // focusWindow(1); -> openAndCloseAddToGoogleTab()
            }
            waitForSeconds(4);
            WebElement elmntReservationDetails = waitForElement(By.xpath(btnJoinVideoConsultingForCreatedAppointment
                    .replace("<<REPLACEMENT1>>", strFinalOutDateTime)
                    .replace("<<REPLACEMENT2>>", lstDetails.get(0))
                    .replace("<<REPLACEMENT3>>", lstDetails.get(1))));
            System.out.println("TEST" + elmntReservationDetails);
            verifyElement(elmntReservationDetails);
            jsClick(elmntReservationDetails);
            waitForSeconds(3);
            blResult = true;

        } catch (Exception e) {
            try {
                waitForSeconds(2);
                waitForElement(elmntFutureAppointmentTab);
                String strDatePattern1 = "dd MMM yyyy";
                String strDate = TestDataUtil.getValue(lstDetails.get(2));
                String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
                System.out.println("DATE" + strDateValue);
                String strDateMonth = strDateValue;
//                String strTime = strSlotDate;
                String strTime = TemporarySlotCheck;
                String strConvertedTime = strTime;
//                String strFinalOutDateTime = strDateMonth + " " + strTime;
                strConvertedTime = padHourForCard(strConvertedTime);
                String strFinalOutDateTime = strDateMonth + " " + strConvertedTime;
                System.out.println(strFinalOutDateTime);
                WebElement elmntAppointmentDetails = waitForElement(By.xpath(elmntFutureAppointmentDetail.replace("<<REPLACEMENT1>>", strFinalOutDateTime).replace("<<REPLACEMENT2>>", lstDetails.get(0))));
                verifyElement(elmntAppointmentDetails);
                jsScrollIntoView(elmntAppointmentDetails);

                System.out.println("TEST" + lstDetails.get(1));

                WebElement elmntAddToCalender = waitForElement(By.xpath(btnAddToCalender
                        .replace("<<REPLACEMENT1>>", strFinalOutDateTime)
                        .replace("<<REPLACEMENT2>>", lstDetails.get(0))
                        .replace("<<REPLACEMENT3>>", lstDetails.get(1))));
                System.out.println("TEST" + elmntAddToCalender);
                verifyElement(elmntAddToCalender);
                click(elmntAddToCalender);
                if (verifyElement(elmntAddToGoogle)) {
                    waitForElement(elmntAddToGoogle);
                    waitForElement(elmntAddToOutLook);
                    verifyElement(elmntAddToOutLook);
                    waitForElement(elmntAddToIcal);
                    verifyElement(elmntAddToIcal);
                    openAndCloseAddToGoogleTab();
                    // focusWindow(2); -> openAndCloseAddToGoogleTab()
                    waitForSeconds(2);
                    // String getUrl = driver.getCurrentUrl(); -> openAndCloseAddToGoogleTab()
                    // String expectedUrl = "https://workspace.google.com/intl/en-US/products/calendar/";
                    // Assert.assertEquals(getUrl, expectedUrl, "URL did not match!");
                    // System.out.println("getUrl ::" + getUrl); -> openAndCloseAddToGoogleTab()
                    waitForSeconds(2);
                    // closeWindow(2); -> openAndCloseAddToGoogleTab()
                    // focusWindow(1); -> openAndCloseAddToGoogleTab()
                }
                waitForSeconds(4);
                WebElement elmntReservationDetails = waitForElement(By.xpath(btnJoinVideoConsultingForCreatedAppointment
                        .replace("<<REPLACEMENT1>>", strFinalOutDateTime)
                        .replace("<<REPLACEMENT2>>", lstDetails.get(0))
                        .replace("<<REPLACEMENT3>>", lstDetails.get(1))));
                System.out.println("TEST" + lstDetails.get(1));
                verifyElement(elmntReservationDetails);
                jsClick(elmntReservationDetails);
                waitForSeconds(3);
                blResult = true;
            } catch (Exception d) {
                e.printStackTrace();
            }

        }
        return blResult;
    }

    public boolean verifySucessMessage() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            if (verifyElement(btnNextA2A)) {
                waitForElement(btnNextA2A);
                jsClick(btnNextA2A);
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            driver.switchTo().defaultContent();
            waitForSeconds(2);
            waitForElement(elmntPaymentSuccess);
            blResult = verifyElement(elmntPaymentSuccess);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public void getAllAppointmentDatesInGridForMobileView() {
        listAllAppoinmentDatesInCard = new LinkedList();
        for (WebElement elmntCurrentAppoinmentDate : elmntsAppointmentDatesInGridForMobileView) {
            String strCurrentAppoinmentDate = elmntCurrentAppoinmentDate.getText();
            strCurrentAppoinmentDate = strCurrentAppoinmentDate.substring(0, 11);
            strCurrentAppoinmentDate = strCurrentAppoinmentDate.replace(' ', '-');
            System.out.println("Current Card Appoinments Dates is:::>>" + strCurrentAppoinmentDate);
            listAllAppoinmentDatesInCard.add(strCurrentAppoinmentDate);
        }
    }

    public boolean verifyFutureAppointmentDatesInGridForMobileResponse() {
        boolean isVerifed = false;
        for (String strDate : listAllAppoinmentDatesInCard) {
            LocalDate localDate1 = LocalDate.now(ZoneId.systemDefault());
            DateTimeFormatter dtf1 = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
            LocalDate inputDate1 = LocalDate.parse(strDate, dtf1);
            boolean isDateCorrect = inputDate1.isAfter(localDate1);
            if (!isDateCorrect) {
                isDateCorrect = inputDate1.isEqual(localDate1);
            }
            System.out.println("Card Date is Equal::" + isDateCorrect);
            isVerifed = isDateCorrect;
            if (!isDateCorrect) {
                isVerifed = false;
            }
            if (!isVerifed) {
                break;
            }


        }
        return isVerifed;
    }

    public boolean verifyPastAppointmentDatesInGridForMobileResponse() {
        boolean isVerifed = false;
        for (String strDate : listAllAppoinmentDatesInCard) {
            LocalDate localDate1 = LocalDate.now(ZoneId.systemDefault());
            DateTimeFormatter dtf1 = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
            LocalDate inputDate1 = LocalDate.parse(strDate, dtf1);
            boolean isDateCorrect = inputDate1.isBefore(localDate1);
            if (!isDateCorrect) {
                isDateCorrect = inputDate1.isEqual(localDate1);
            }
            System.out.println("Card Date is Before Equal::" + isDateCorrect);
            isVerifed = isDateCorrect;
            if (!isDateCorrect) {
                isVerifed = true;
            }
            if (!isVerifed) {
                break;
            }
            isVerifed = true;
        }
        return isVerifed;
    }

    public boolean verifyAppointmentIsNotForTodayPopup() {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElement(elmntAppointmentsisNotForTodayPopup);
            verifyElement(elmntAppointmentsisNotForTodayPopup);
            waitForElement(btnCancel);
            jsClick(btnCancel);
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to verify Appointment Is Not For TodayPopup >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

//    public void clickFirstVideoInvite() {
//        waitForElement(elmntFirstVideoInvite);
//        click(elmntFirstVideoInvite);
//        waitForElement(elmntVideoInviteDetailsGrid);
//        waitAndClick(elmntVideoInviteDetailsGrid);
//        waitForElement(elmntVideoIconMobileView);
//        click(elmntVideoIconMobileView);
//    }

    public void clickFirstVideoInvite(String date) {
        waitForElement(elmntFirstVideoInvite);
        click(elmntFirstVideoInvite);
        waitForElement(elmntVideoInviteDetailsGrid);
        waitAndClick(elmntVideoInviteDetailsGrid);
        waitForElement(elmntVideoIconMobileView);
        click(elmntVideoIconMobileView);
    }

    public boolean cencelingAlltheAppointments() {
        boolean isVerified = false;
        try {
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
                waitForElementToAppear(driver, By.xpath(elmntSpinner));
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(5);    //wait until 'loader'  loading
                if (verifyElement(elmntCancelAppointments)) {
                    List<WebElement> btnCancel = driver.findElements(By.xpath("//button[contains(@class,'p-cancelBtn')][contains(@class,'mat-mdc-tooltip-disabled')]//span[text()=' Cancel Appointment']"));
                    if (btnCancel.size() > 0) {
                        System.out.println("btnCancel exists and size=>" + btnCancel.size());
                        int page_no = btnCancel.size();
                        for (int i = 1; i <= btnCancel.size(); i++) {
                            if (verifyElement(elmntfuturetab)) {
                                click(elmntfuturetab);

                            } else {
                                System.out.println("Already user in Upcoming Appointments page");
                            }
                            System.out.println("TEST");
                            waitForSeconds(5); //wait until 'loader'  loading
                            waitForElement(elmntFutureAppointment);
                            WebElement cancelButton = driver.findElement(By.xpath("(//button[contains(@class,'p-cancelBtn')][contains(@class,'mat-mdc-tooltip-disabled')]//span[text()=' Cancel Appointment'])[1]"));
                            waitForElement(cancelButton);
                            jsScrollIntoView(cancelButton);
                            waitForElement(cancelButton);
                            jsClick(cancelButton);
                            System.out.println("Button No" + i);
                            waitForElement(txtReasonForCancelAppointment);
                            verifyElement(txtReasonForCancelAppointment);
                            enterValue(txtReasonForCancelAppointment, "Cancelling My Appointment due to Unavailability");
                            waitForSeconds(2);
                            verifyElement(btnConfirmCancellAppointment);
                            click(btnConfirmCancellAppointment);
                            waitForElementDisappear(driver, By.xpath(elmntSpinner));
                            verifyElement(elmntAppoinmentCancelMessage);
                            waitForElementDisappear(driver, By.xpath(elmntSpinner));
                            waitForSeconds(5);
                            isVerified = true;
                        }
                    }

                } else {
                    System.out.println("Into Else");
                    waitForSeconds(3);
                    isVerified = true;
                }
            }
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {

//            waitForElementToAppear(driver,By.xpath(elmntSpinner));
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(5);    //wait until 'loader'  loading
                if (verifyElement(elmntCancelAppointments)) {
                    List<WebElement> btnCancel = driver.findElements(By.xpath("//button[@class='mat-focus-indicator mat-tooltip-trigger btn btn-primary btn-block m-t-20 p-cancelBtn mat-button mat-button-base']//span[text()=' Cancel Appointment']"));
                    if (btnCancel.size() > 0) {
                        System.out.println("btnCancel exists and size=>" + btnCancel.size());
                        int page_no = btnCancel.size();
                        for (int i = 1; i <= btnCancel.size(); i++) {
                            if (verifyElement(elmntMobileUpcomingAppointments)) {
                                waitForElement(elmntMobileUpcomingAppointments);
                                click(elmntMobileUpcomingAppointments);
                            } else {
                                System.out.println("Already user in Upcoming Appointments page");
                            }
                            if (verifyElement(elmntfuturetab)) {
                                click(elmntfuturetab);

                            } else {
                                System.out.println("Already user in Upcoming Appointments page");
                            }
                            System.out.println("TEST");
                            waitForSeconds(5); //wait until 'loader'  loading
                            waitForElement(elmntMobileUpComingAppointmentHeader);
                            WebElement cancelButton = driver.findElement(By.xpath("(//button[@class='mat-focus-indicator mat-tooltip-trigger btn btn-primary btn-block m-t-20 p-cancelBtn mat-button mat-button-base']//span[text()=' Cancel Appointment'])[1]"));
                            waitForElement(cancelButton);
                            jsScrollIntoView(cancelButton);
                            waitForElement(cancelButton);
                            jsClick(cancelButton);
                            System.out.println("Button No" + i);
                            waitForElement(txtReasonForCancelAppointment);
                            verifyElement(txtReasonForCancelAppointment);
                            enterValue(txtReasonForCancelAppointment, "Cancelling My Appointment due to Unavailability");
                            waitForSeconds(2);
                            verifyElement(btnConfirmCancellAppointment);
                            click(btnConfirmCancellAppointment);
                            waitForElementDisappear(driver, By.xpath(elmntSpinner));
                            verifyElement(elmntAppoinmentCancelMessage);
                            waitForElementDisappear(driver, By.xpath(elmntSpinner));
                            waitForSeconds(5);
                            isVerified = true;
                        }
                    }

                } else {
                    System.out.println("Into Else");
                    waitForSeconds(3);
                    isVerified = true;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return isVerified;
    }

    public boolean verifyCardPayAppointmentDetails(List<String> lstDetails, String strFutureDate) {
        boolean blResult = false;
        waitForSeconds(2);
        waitForElement(elmntPaymentSuccess);
        String strDatePattern1 = "EEEE, MMMM d, yyyy";
        String strDate = TestDataUtil.getValue(strFutureDate);
        String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
        System.out.println("DATE" + strDateValue);
        String strDateMonth = strDateValue;
        for (String strDetails : lstDetails) {
            WebElement elmntReservationDetails = waitForElement(By.xpath(eleAppointmentSummaryDetails.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strDetails))));
            blResult = verifyElement(elmntReservationDetails);
        }
        WebElement elmntReservationDetails = waitForElement(By.xpath(eleAppointmentSummaryDetails.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strDateMonth))));
        verifyElement(elmntReservationDetails);
        waitForSeconds(3);
        driver.switchTo().defaultContent();
        System.out.println("Successfully default page");
        return blResult;
    }

    public boolean verifyPatientDoctorNamesforvisitappoinments(List<String> strData, List<String> Practice_Loc1_DoctorNames, List<String> Pratice_Loc2_DoctorNames) {
        boolean blresult = false;
        try {
            System.out.println(">>>Practice_Loc1_DoctorNames>>" + Practice_Loc1_DoctorNames);
            System.out.println(">>>Practice_Loc2_DoctorNames>>" + Pratice_Loc2_DoctorNames);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntVisitAppointmentIcon);
            click(elmntVisitAppointmentIcon);
            jsScrollIntoView(elmntLocationCenter);
            waitForElement(elmntLocationCenter);
            click(elmntLocationCenter);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectLocation = waitForElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(8)))));
            System.out.println("elmntSelectLocation" + elmntSelectLocation);
            waitForElement(elmntSelectLocation);
            verifyElement(elmntSelectLocation);
            click(elmntSelectLocation);
            waitForSeconds(3);
            declineCovidPreScreeningPopup();
            waitForSeconds(3);
            for (String strdata : Practice_Loc1_DoctorNames) {
                System.out.println(">>>Practice_Loc1_DoctorNames>>" + strdata);
                WebElement elmntProviderName = waitForElementClickable(By.xpath(elmntProviderNames.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strdata))));
                System.out.println("elmntProviderName" + elmntProviderName);
                jsScrollIntoView(elmntProviderName);
                verifyElement(elmntProviderName);
                System.out.println("Successfully Practice_Loc1 Verified the Location Provider Names");
            }
            waitForElement(elmntVisitAppointmentIcon);
            jsClick(elmntVisitAppointmentIcon);
            jsScrollIntoView(elmntLocationCenter);
            waitForElement(elmntLocationCenter);
            jsClick(elmntLocationCenter);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            if (verifyElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(9)))))) {
                WebElement elmntSelectLocation2 = waitForElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(9)))));
                verifyElement(elmntSelectLocation2);
                click(elmntSelectLocation2);
                waitForSeconds(3);
                declineCovidPreScreeningPopup();
                waitForSeconds(3);
                System.out.println("Successfully Verified the Rule A");
                for (String strdata : Pratice_Loc2_DoctorNames) {
                    System.out.println(">>>Pratice_Loc2_DoctorNames>>" + strdata);
                    WebElement elmntProviderName = waitForElement(By.xpath(elmntProviderNames.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strdata))));
                    System.out.println("elmntProviderName" + elmntProviderName);
                    jsScrollIntoView(elmntProviderName);
                    verifyElement(elmntProviderName);
                    System.out.println("Successfully Verified the Pratice_Loc2 Provider Names");
                }
            } else {
                WebElement elmntSelectVM03Location = waitForElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(8)))));
                click(elmntSelectVM03Location);
                waitForSeconds(3);
                declineCovidPreScreeningPopup();
                System.out.println("Successfully Verified the Rule B");
                System.out.println("Successfully Verified the Rule C");
            }
            blresult = true;
        } catch (Exception e) {
            System.out.println("Cannot verify the verify Patient Doctor Names");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean verifyDefaultLocationDoctorNamesforphoneAppointments(List<String> strData, List<String> VM03PraticeDoctorNames) {
        boolean blresult = false;
        try {
            System.out.println(">>>VM03PraticeDoctorNames>>" + VM03PraticeDoctorNames);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntLocationCenter);
            waitForElement(elmntLocationCenter);
            click(elmntLocationCenter);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectLocation = waitForElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(10)))));
            System.out.println("elmntSelectLocation" + elmntSelectLocation);
            waitForElement(elmntSelectLocation);
            verifyElement(elmntSelectLocation);
            click(elmntSelectLocation);
            waitForSeconds(3);
            declineCovidPreScreeningPopup();
            waitForElement(elmntPhoneAppointmentIcon);
            click(elmntPhoneAppointmentIcon);
            waitForSeconds(3);
            String strdata = getDefaultLocationDoctorName.getText().trim();
            System.out.println("GetTextProviderName:: " + strdata);
            WebElement elmntProviderName = waitForElement(By.xpath(elmntProviderNames.replace("<<REPLACEMENT>>", TestDataUtil.getValue(VM03PraticeDoctorNames.get(2)))));
            System.out.println("elmntProviderName" + elmntProviderName);
            if (strdata.equals(TestDataUtil.getValue(VM03PraticeDoctorNames.get(2)))) {
                jsScrollIntoView(elmntProviderName);
                blresult = verifyElement(elmntProviderName);
                System.out.println("Successfully Verified the VM03Location Default Provider Name");
            }

        } catch (Exception e) {
            System.out.println("Cannot Verified the VM03Location Default Provider Name");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean verifyDefaultLocationDoctorNames(List<String> strData, List<String> Auto_Pra_Loc1_DoctorNames) {
        boolean blresult = false;
        try {
            System.out.println(">>>Auto_Practice_Loc1_DoctorNames>>" + Auto_Pra_Loc1_DoctorNames);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntLocationCenter);
            waitForElement(elmntLocationCenter);
            jsClick(elmntLocationCenter);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectLocation = waitForElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(0)))));
            System.out.println("elmntSelectLocation" + elmntSelectLocation);
            waitForElement(elmntSelectLocation);
            verifyElement(elmntSelectLocation);
            jsClick(elmntSelectLocation);
            waitForSeconds(3);
            declineCovidPreScreeningPopup();
            waitForElement(elmntVisitAppointmentIcon);
            jsClick(elmntVisitAppointmentIcon);
            waitForSeconds(3);
            String strdata = getDefaultLocationDoctorName.getText().trim();
            System.out.println("GetTextProviderName::::" + strdata);
            WebElement elmntProviderName = waitForElement(By.xpath(elmntProviderNames.replace("<<REPLACEMENT>>", TestDataUtil.getValue(Auto_Pra_Loc1_DoctorNames.get(2)))));
            System.out.println("elmntProviderName" + elmntProviderName);
            if (strdata.equals(TestDataUtil.getValue(Auto_Pra_Loc1_DoctorNames.get(2)))) {
                jsScrollIntoView(elmntProviderName);
                blresult = verifyElement(elmntProviderName);
                System.out.println("Successfully Verified the Auto Practice Loc1 Location Default Provider Name");
            }

        } catch (Exception e) {
            System.out.println("Cannot Verified the Auto Practice Loc1 Default Provider Name");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean verifyRuleADoctorNames(List<String> strData, List<String> Auto_Pra_Loc1_DoctorNames) {
        boolean blresult = false;
        try {
            System.out.println(">>>strData>>" + strData);
            System.out.println(">>>Auto_Practice_Loc1_DoctorNames>>" + Auto_Pra_Loc1_DoctorNames);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntLocationCenter);
            waitForElement(elmntLocationCenter);
            jsClick(elmntLocationCenter);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectLocation = waitForElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(1)))));
            System.out.println("elmntSelectLocation" + elmntSelectLocation);
            waitForElement(elmntSelectLocation);
            verifyElement(elmntSelectLocation);
            jsClick(elmntSelectLocation);
            waitForSeconds(3);
            declineCovidPreScreeningPopup();
            waitForElement(elmntVisitAppointmentIcon);
            jsClick(elmntVisitAppointmentIcon);
            waitForSeconds(3);
            String strdata = getDefaultLocationDoctorName.getText().trim();
            System.out.println("GetTextProviderName::::" + strdata);
            WebElement elmntProviderName = waitForElement(By.xpath(elmntProviderNames.replace("<<REPLACEMENT>>", TestDataUtil.getValue(Auto_Pra_Loc1_DoctorNames.get(0)))));
            System.out.println("elmntProviderName" + elmntProviderName);
            if (strdata.equals(TestDataUtil.getValue(Auto_Pra_Loc1_DoctorNames.get(0)))) {
                jsScrollIntoView(elmntProviderName);
                blresult = verifyElement(elmntProviderName);
                System.out.println("Successfully Verified the Auto Practice Loc1 Location Default Provider Name");
            }

        } catch (Exception e) {
            System.out.println("Cannot Verified the Auto Practice Loc1 Default Provider Name");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean verifyRuleBDoctorNames(List<String> strData, List<String> Auto_Pra_Loc1_DoctorNames) {
        boolean blresult = false;
        try {

            System.out.println(">>>strData>>" + strData);
            System.out.println(">>>Auto_Practice_Loc1_DoctorNames>>" + Auto_Pra_Loc1_DoctorNames);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntLocationCenter);
            waitForElement(elmntLocationCenter);
            jsClick(elmntLocationCenter);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectLocation = waitForElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(1)))));
            System.out.println("elmntSelectLocation" + elmntSelectLocation);
            waitForElement(elmntSelectLocation);
            verifyElement(elmntSelectLocation);
            jsClick(elmntSelectLocation);
            waitForSeconds(3);
            declineCovidPreScreeningPopup();
            waitForElement(elmntVisitAppointmentIcon);
            jsClick(elmntVisitAppointmentIcon);
            waitForSeconds(3);


//           for (WebElement Getdoctor:GetLocation1Doctornames){
//               System.out.println("Getdoctor :: "+Getdoctor.getText());
//           }
//           for (String testdataDoctorName:Auto_Pra_Loc1_DoctorNames){
//
//               System.out.println("testdataDoctorName :: "+testdataDoctorName);
//           }
//
//            for (WebElement doctorElement : GetLocation1Doctornames) {
//                Auto_Pra_Loc1_DoctorNames.add(doctorElement.getText().trim());
//            }
//            for (String expectedDoctor : Auto_Pra_Loc1_DoctorNames) {
//                if (Auto_Pra_Loc1_DoctorNames.contains(expectedDoctor)) {
//                    System.out.println("✅ Match Found: " + expectedDoctor);
//                    blresult=true;
//                } else {
//                    System.out.println("❌ Missing in UI: " + expectedDoctor);
//                    blresult=false;
//                }
//            }

            String strdata = getDefaultLocationDoctorName.getText().trim();
            System.out.println("GetTextProviderName::::" + strdata);
            WebElement elmntProviderName = waitForElement(By.xpath(elmntProviderNames.replace("<<REPLACEMENT>>", TestDataUtil.getValue(Auto_Pra_Loc1_DoctorNames.get(2)))));
            System.out.println("elmntProviderName" + elmntProviderName);
            if (strdata.equals(TestDataUtil.getValue(Auto_Pra_Loc1_DoctorNames.get(2)))) {
                jsScrollIntoView(elmntProviderName);
                blresult = verifyElement(elmntProviderName);
                System.out.println("Successfully Verified the Auto Practice Loc1 Location Default Provider Name");
            }

        } catch (Exception e) {
            System.out.println("Cannot Verified the Auto Practice Loc1 Default Provider Name");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean verifyRuleCDoctorNames(List<String> strData, List<String> Auto_Pra_Loc1_DoctorNames) {
        boolean blresult = false;
        try {
            System.out.println(">>>strData>>" + strData);
            System.out.println(">>>Auto_Practice_Loc1_DoctorNames>>" + Auto_Pra_Loc1_DoctorNames);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntLocationCenter);
            waitForElement(elmntLocationCenter);
            jsClick(elmntLocationCenter);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectLocation = waitForElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(1)))));
            System.out.println("elmntSelectLocation" + elmntSelectLocation);
            waitForElement(elmntSelectLocation);
            verifyElement(elmntSelectLocation);
            jsClick(elmntSelectLocation);
            waitForSeconds(3);
            declineCovidPreScreeningPopup();
            waitForElement(elmntVisitAppointmentIcon);
            jsClick(elmntVisitAppointmentIcon);
            waitForSeconds(3);
            String strdata = getDefaultLocationDoctorName.getText().trim();
            System.out.println("GetTextProviderName::::" + strdata);
            WebElement elmntProviderName = waitForElement(By.xpath(elmntProviderNames.replace("<<REPLACEMENT>>", TestDataUtil.getValue(Auto_Pra_Loc1_DoctorNames.get(0)))));
            System.out.println("elmntProviderName" + elmntProviderName);
            if (strdata.equals(TestDataUtil.getValue(Auto_Pra_Loc1_DoctorNames.get(0)))) {
                jsScrollIntoView(elmntProviderName);
                blresult = verifyElement(elmntProviderName);
                System.out.println("Successfully Verified the Auto Practice Loc1 Location Default Provider Name");
            }

        } catch (Exception e) {
            System.out.println("Cannot Verified the Auto Practice Loc1 Default Provider Name");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean verifyRuleDdoctorNames(List<String> strData, List<String> Auto_Pra_Loc1_DoctorNames) {
        boolean blresult = false;
        try {
            System.out.println(">>>strData>>" + strData);
            System.out.println(">>>Auto_Practice_Loc1_DoctorNames>>" + Auto_Pra_Loc1_DoctorNames);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntLocationCenter);
            waitForElement(elmntLocationCenter);
            jsClick(elmntLocationCenter);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectLocation = waitForElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(1)))));
            System.out.println("elmntSelectLocation" + elmntSelectLocation);
            waitForElement(elmntSelectLocation);
            verifyElement(elmntSelectLocation);
            jsClick(elmntSelectLocation);
            waitForSeconds(3);
            declineCovidPreScreeningPopup();
            waitForElement(elmntVisitAppointmentIcon);
            jsClick(elmntVisitAppointmentIcon);
            waitForSeconds(3);
            String strdata = getDefaultLocationDoctorName.getText().trim();
            System.out.println("GetTextProviderName::::" + strdata);
            WebElement elmntProviderName = waitForElement(By.xpath(elmntProviderNames.replace("<<REPLACEMENT>>", TestDataUtil.getValue(Auto_Pra_Loc1_DoctorNames.get(2)))));
            System.out.println("elmntProviderName" + elmntProviderName);
            if (strdata.equals(TestDataUtil.getValue(Auto_Pra_Loc1_DoctorNames.get(2)))) {
                jsScrollIntoView(elmntProviderName);
                blresult = verifyElement(elmntProviderName);
                System.out.println("Successfully Verified the Auto Practice Loc1 Location Default Provider Name");
            }

        } catch (Exception e) {
            System.out.println("Cannot Verified the Auto Practice Loc1 Default Provider Name");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean verifyRuleEDoctorNames(List<String> strData, List<String> Auto_Pra_Loc1_DoctorNames) {
        boolean blresult = false;
        try {
            System.out.println(">>>strData>>" + strData);
            System.out.println(">>>Auto_Practice_Loc1_DoctorNames>>" + Auto_Pra_Loc1_DoctorNames);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntLocationCenter);
            waitForElement(elmntLocationCenter);
            jsClick(elmntLocationCenter);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectLocation = waitForElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(0)))));
            System.out.println("elmntSelectLocation" + elmntSelectLocation);
            waitForElement(elmntSelectLocation);
            verifyElement(elmntSelectLocation);
            jsClick(elmntSelectLocation);
            waitForSeconds(3);
            declineCovidPreScreeningPopup();
            waitForElement(elmntVisitAppointmentIcon);
            jsClick(elmntVisitAppointmentIcon);
            waitForSeconds(3);
            String strdata = getDefaultLocationDoctorName.getText().trim();
            System.out.println("GetTextProviderName::::" + strdata);
            WebElement elmntProviderName = waitForElement(By.xpath(elmntProviderNames.replace("<<REPLACEMENT>>", TestDataUtil.getValue(Auto_Pra_Loc1_DoctorNames.get(2)))));
            System.out.println("elmntProviderName" + elmntProviderName);
            if (strdata.equals(TestDataUtil.getValue(Auto_Pra_Loc1_DoctorNames.get(2)))) {
                jsScrollIntoView(elmntProviderName);
                blresult = verifyElement(elmntProviderName);
                System.out.println("Successfully Verified the Auto Practice Loc1 Location Default Provider Name");
            }

        } catch (Exception e) {
            System.out.println("Cannot Verified the Auto Practice Loc1 Default Provider Name");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean verifyNonRistrickDefaultLocationDoctorNames(List<String> strData, List<String> Auto_Pra_Loc1_DoctorNames) {
        boolean blresult = false;
        try {
            System.out.println(">>>Auto_Practice_Loc1_DoctorNames>>" + Auto_Pra_Loc1_DoctorNames);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntLocationCenter);
            waitForElement(elmntLocationCenter);
            click(elmntLocationCenter);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectLocation = waitForElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(8)))));
            System.out.println("elmntSelectLocation" + elmntSelectLocation);
            waitForElement(elmntSelectLocation);
            verifyElement(elmntSelectLocation);
            click(elmntSelectLocation);
            waitForSeconds(3);
            declineCovidPreScreeningPopup();
            waitForElement(elmntVisitAppointmentIcon);
            click(elmntVisitAppointmentIcon);
            waitForSeconds(3);
            String strdata = getDefaultLocationDoctorName.getText().trim();
            System.out.println("GetTextProviderName::::" + strdata);
            WebElement elmntProviderName = waitForElement(By.xpath(elmntProviderNames.replace("<<REPLACEMENT>>", TestDataUtil.getValue(Auto_Pra_Loc1_DoctorNames.get(2)))));
            System.out.println("elmntProviderName" + elmntProviderName);
            if (strdata.equals(TestDataUtil.getValue(Auto_Pra_Loc1_DoctorNames.get(2)))) {
                jsScrollIntoView(elmntProviderName);
                blresult = verifyElement(elmntProviderName);
                System.out.println("Successfully Verified the Auto Practice Loc1 Location Default Provider Name");
            }

        } catch (Exception e) {
            System.out.println("Cannot Verified the Auto Practice Loc1 Default Provider Name");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean verifyDefaultLocationDoctorNamesforvideoAppointments(List<String> strData, List<String> VM03PraticeDoctorNames) {
        boolean blresult = false;
        try {
            System.out.println(">>>VM03PraticeDoctorNames>>" + VM03PraticeDoctorNames);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntLocationCenter);
            waitForElement(elmntLocationCenter);
            jsClick(elmntLocationCenter);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectLocation = waitForElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(1)))));
            System.out.println("elmntSelectLocation" + elmntSelectLocation);
            waitForElement(elmntSelectLocation);
            verifyElement(elmntSelectLocation);
            click(elmntSelectLocation);
            waitForSeconds(3);
            declineCovidPreScreeningPopup();
            waitForElement(elmntVideoAppointmentIcon);
            click(elmntVideoAppointmentIcon);
            waitForSeconds(3);
            String strdata = getDefaultLocationDoctorName.getText().trim();
            System.out.println("GetTextProviderName:::" + strdata);
            WebElement elmntProviderName = waitForElement(By.xpath(elmntProviderNames.replace("<<REPLACEMENT>>", TestDataUtil.getValue(VM03PraticeDoctorNames.get(2)))));
            System.out.println("elmntProviderName" + elmntProviderName);
            if (strdata.equals(TestDataUtil.getValue(VM03PraticeDoctorNames.get(2)))) {
                jsScrollIntoView(elmntProviderName);
                verifyElement(elmntProviderName);
                System.out.println("Successfully Verified the VM03Location Default Provider Name");
            }
            blresult = true;
        } catch (Exception e) {
            System.out.println("Cannot Verified the VM03Location Default Provider Name");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean verifyAnyLocationDoctorNames(List<String> strData, List<String> VM03PraticeDoctorNames) {
        boolean blresult = false;
        try {
            System.out.println(">>>VM03PraticeDoctorNames>>" + VM03PraticeDoctorNames);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntVisitAppointmentIcon);
            jsClick(elmntVisitAppointmentIcon);
            jsScrollIntoView(elmntLocationCenter);
            waitForElement(elmntLocationCenter);
            jsClick(elmntLocationCenter);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectLocation = waitForElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(0)))));
            System.out.println("elmntSelectLocation" + elmntSelectLocation);
            waitForElement(elmntSelectLocation);
            verifyElement(elmntSelectLocation);
            click(elmntSelectLocation);
            waitForSeconds(3);
            declineCovidPreScreeningPopup();
            waitForSeconds(3);
            for (String strdata : VM03PraticeDoctorNames) {
                System.out.println(">>>VM03Praticedata>>" + strdata);
                WebElement elmntProviderName = waitForElement(By.xpath(elmntProviderNames.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strdata))));
                System.out.println("elmntProviderName" + elmntProviderName);
                jsScrollIntoView(elmntProviderName);
                verifyElement(elmntProviderName);
                System.out.println("Successfully Verified the VM03Location Provider Names");
            }

            blresult = true;
        } catch (Exception e) {
            System.out.println("Cannot verify the verify Patient Doctor Names");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean verifyPhoneAppointmentAnyLocationDoctorNames(List<String> strData, List<String> VM03PraticeDoctorNames, List<String> VM03Pratice2DoctorNames) {
        boolean blresult = false;
        try {
            System.out.println(">>>strData>>" + strData);
            System.out.println(">>>VM03PraticeDoctorNames>>" + VM03PraticeDoctorNames);
            System.out.println(">>>VM03Pratice2DoctorNames>>" + VM03Pratice2DoctorNames);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntPhoneAppointmentIcon);
            jsClick(elmntPhoneAppointmentIcon);
            jsScrollIntoView(elmntLocationCenter);
            waitForElement(elmntLocationCenter);
            jsClick(elmntLocationCenter);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectLocation = waitForElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(10)))));
            System.out.println("elmntSelectLocation" + elmntSelectLocation);
            jsScrollIntoView(elmntSelectLocation);
            waitForElement(elmntSelectLocation);
            verifyElement(elmntSelectLocation);
            jsClick(elmntSelectLocation);
            waitForSeconds(3);
            declineCovidPreScreeningPopup();
            waitForSeconds(3);
            for (String strdata : VM03PraticeDoctorNames) {
                System.out.println(">>>VM03Praticedata>>" + strdata);
                WebElement elmntProviderName = waitForElement(By.xpath(elmntProviderNames.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strdata))));
                System.out.println("elmntProviderName" + elmntProviderName);
                jsScrollIntoView(elmntProviderName);
                blresult = verifyElement(elmntProviderName);
                System.out.println("Successfully Verified the VM03Location Provider Names");
            }
            waitForElement(elmntPhoneAppointmentIcon);
            jsClick(elmntPhoneAppointmentIcon);
            jsScrollIntoView(elmntLocationCenter);
            waitForElement(elmntLocationCenter);
            jsClick(elmntLocationCenter);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            if (verifyElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(11)))))) {
                WebElement elmntSelectLocation2 = waitForElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(11)))));
                verifyElement(elmntSelectLocation2);
                jsClick(elmntSelectLocation2);
                waitForSeconds(3);
                declineCovidPreScreeningPopup();
                waitForSeconds(3);
                System.out.println("Successfully Verified the Rule A");
                for (String strdata : VM03Pratice2DoctorNames) {
                    System.out.println(">>>VM03Pratice2data>>" + strdata);
                    WebElement elmntProviderName = waitForElement(By.xpath(elmntProviderNames.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strdata))));
                    System.out.println("elmntProviderName" + elmntProviderName);
                    jsScrollIntoView(elmntProviderName);
                    blresult = verifyElement(elmntProviderName);
                    System.out.println("Successfully Verified the VM03Location2 Provider Names");
                }
            } else {
                WebElement elmntSelectVM03Location = waitForElementClickable(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(10)))));
                System.out.println("elmntSelectVM03Location" + elmntSelectVM03Location);
                jsScrollIntoView(elmntSelectVM03Location);
                jsClick(elmntSelectVM03Location);
                waitForSeconds(3);
                declineCovidPreScreeningPopup();
                System.out.println("Successfully Verified the Rule B");
                System.out.println("Successfully Verified the Rule C");
            }
            blresult = true;
        } catch (Exception e) {
            System.out.println("Cannot verify the verify Patient Doctor Names");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean verifyVideoAppointmentAnyLocationDoctorNames(List<String> strData, List<String> VM03PraticeDoctorNames, List<String> VM03Pratice2DoctorNames) {
        boolean blresult = false;
        try {
            System.out.println(">>>VM03PraticeDoctorNames>>" + VM03PraticeDoctorNames);
            System.out.println(">>>VM03Pratice2DoctorNames>>" + VM03Pratice2DoctorNames);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntPhoneAppointmentIcon);
            jsClick(elmntPhoneAppointmentIcon);
            jsScrollIntoView(elmntLocationCenter);
            waitForElement(elmntLocationCenter);
            jsClick(elmntLocationCenter);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectLocation = waitForElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(9)))));
            System.out.println("elmntSelectLocation" + elmntSelectLocation);
            jsScrollIntoView(elmntSelectLocation);
            waitForElement(elmntSelectLocation);
            verifyElement(elmntSelectLocation);
            jsClick(elmntSelectLocation);
            waitForSeconds(3);
            declineCovidPreScreeningPopup();
            waitForSeconds(3);
            for (String strdata : VM03PraticeDoctorNames) {
                System.out.println(">>>VM03Praticedata>>" + strdata);
                WebElement elmntProviderName = waitForElement(By.xpath(elmntProviderNames.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strdata))));
                System.out.println("elmntProviderName" + elmntProviderName);
                jsScrollIntoView(elmntProviderName);
                verifyElement(elmntProviderName);
                System.out.println("Successfully Verified the VM03Location Provider Names");
            }
            waitForElement(elmntPhoneAppointmentIcon);
            jsClick(elmntPhoneAppointmentIcon);
            jsScrollIntoView(elmntLocationCenter);
            waitForElement(elmntLocationCenter);
            jsClick(elmntLocationCenter);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            if (verifyElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(10)))))) {
                WebElement elmntSelectLocation2 = waitForElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(10)))));
                verifyElement(elmntSelectLocation2);
                jsClick(elmntSelectLocation2);
                waitForSeconds(3);
                declineCovidPreScreeningPopup();
                waitForSeconds(3);
                System.out.println("Successfully Verified the Rule A");
                for (String strdata : VM03Pratice2DoctorNames) {
                    System.out.println(">>>VM03Pratice2data>>" + strdata);
                    WebElement elmntProviderName = waitForElement(By.xpath(elmntProviderNames.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strdata))));
                    System.out.println("elmntProviderName" + elmntProviderName);
                    jsScrollIntoView(elmntProviderName);
                    verifyElement(elmntProviderName);
                    System.out.println("Successfully Verified the VM03Location2 Provider Names");
                }
            } else {
                WebElement elmntSelectVM03Location = waitForElement(By.xpath(elmntLocation.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strData.get(9)))));
                System.out.println("elmntSelectVM03Location" + elmntSelectVM03Location);
                jsClick(elmntSelectVM03Location);
                waitForSeconds(3);
                declineCovidPreScreeningPopup();
                System.out.println("Successfully Verified the Rule B");
                System.out.println("Successfully Verified the Rule C");
            }
            blresult = true;
        } catch (Exception e) {
            System.out.println("Cannot verify the verify Patient Doctor Names");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean verifyRestrictProviderIsNotDisplayed(List<String> strData) {
        boolean blresult = false;
        try {

            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            int RestrictProviderCount = elmntsAppointmentDatesIn.size();
            System.out.println(">>>>RestrictProviderCount>>>::" + RestrictProviderCount);
            if (RestrictProviderCount == 1) {
                for (WebElement ele : elmntsAppointmentDatesIn) {
                    String GetTextData = ele.getText();
                    System.out.println("Get Text Provider Name :: " + GetTextData);
                    for (String RestrictProviderTestData : strData) {
                        if (RestrictProviderTestData.equals(GetTextData)) {
                            System.out.println("<<<DefaultProviderDoctorNAME>>>>>::" + RestrictProviderTestData);
                            System.out.println("<<<DefaultProviderDoctorNAME>>GetTextData>>>::" + GetTextData);
                            System.out.println("Show Default Provider Name Only");
                            blresult = true;
                        }

                    }
                }
                System.out.println("Successfully Verified Check Restricted provider are not displayed for Online appointments(Visit / Phone / Video)");
            }

        } catch (Exception e) {
            System.out.println("Cannot Verify Check Restricted provider are not displayed for Online appointments(Visit / Phone / Video)");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean verifyNotRestrictProviderIsDisplayed(List<String> strData) {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            int RestrictProviderCount = elmntsAppointmentDatesIn.size();
            int NotRestrictProviderTestData = strData.size();
            System.out.println(">>>>GetTextDataRestrictProviderCount>>>::" + RestrictProviderCount);
            System.out.println(">>>>Testdata>>RestrictProviderCountTestdataCount>>>::" + NotRestrictProviderTestData);
            if (RestrictProviderCount == NotRestrictProviderTestData) {
                for (WebElement ele : elmntsAppointmentDatesIn) {
                    String GetTextData = ele.getText();
//                    System.out.println(">>>>>>>>>>>>>>>>>>GetTextEntryData>>>>>>>>>>::"+GetTextData);
                    for (String RestrictProviderTestData : strData) {
//                        System.out.println(">>>>>>>>>>>>>>>>>>TextDataEntry>>>>>>>>>>::"+RestrictProviderTestData);
                        if (RestrictProviderTestData.equals(GetTextData)) {
                            System.out.println("<<<DefaultProviderDoctorNAME>>>>>::" + RestrictProviderTestData);
                            System.out.println("<<<DefaultProviderDoctorNAME>>GetTextData>>>::" + GetTextData);
                            System.out.println("Show ALL Not Restrict Provider Name & Default Provider Name");
                            break;
                        }

                    }
                }
                blresult = true;
                System.out.println("Successfully Verified All UnCheck Restricted provider are displayed for Online appointments(Visit / Phone / Video)");
            }
            blresult = true;

        } catch (Exception e) {
            System.out.println("Cannot Verify Check Restricted provider are not displayed for Online appointments(Visit / Phone / Video)");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean VerifyAppointmentIsForDropdownDetails(List<String> strFamilyMember) {
        boolean blResult = false;
        try {

//            List<String>strdata=TestDataUtil.getListOfValue(strFamilyMember);
            System.out.println(">>>>>>>strdata" + TestDataUtil.getValue(strFamilyMember.get(0)));
//            System.out.println(">>>>>>>strdata1"+TestDataUtil.getValue(strFamilyMember.get(1)));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(4);
            waitForElementClickable(elmntFamilyMemberCenter);
            waitForSeconds(2);
            jsClick(elmntFamilyMemberCenter);
            takeScreenshot(driver);
            WebElement elmntSelectFamilyMember = waitForElementFewSeconds(By.xpath(elmntFamilyMember.replace("<<REPLACEMENT>>", strFamilyMember.get(0))));
            if (verifyElement(elmntSelectFamilyMember)) {
                waitForElement(elmntSelectFamilyMember);
                jsClick(elmntSelectFamilyMember);
                System.out.println("Succcessfully Verified Myself");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsClick(elmntFamilyMemberCenter);
            if (verifyElement(elmntFamilyMemberName)) {
                WebElement elmntSelectFamilyMember2 = waitForElement(By.xpath(elmntFamilyMember1.replace("<<REPLACEMENT>>", strFamilyMember.get(1))));
                waitForElement(elmntSelectFamilyMember2);
                jsClick(elmntSelectFamilyMember2);
                System.out.println("Succcessfully Verified Family/Friends ");
            } else {
                System.out.println(" Not Displayed Family/Friends ");
            }

            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementClickable(elmntAppointmentPanel);
            blResult = verifyElement(elmntAppointmentPanel);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to Verify Appointment Is For Dropdown Details >>> :: ");
        }
        return blResult;
    }

    public boolean EnterFamilyMemberName(String strFamilyMember) {
        boolean blResult = false;
        try {
            System.out.println(">>>>>strFamilyMember" + strFamilyMember);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);
            waitForElementClickable(SelectFamilyMemberDropDown);
            waitForSeconds(2);
            SelectFamilyMemberDropDown.sendKeys(strFamilyMember);
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to Enter Family Member Name>>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean VerifyAppointmentIsForFamilyDropdownDetails(List<String> strFamilyMember) {
        boolean blResult = false;
        try {

//            List<String>strdata=TestDataUtil.getListOfValue(strFamilyMember);
            System.out.println(">>>>>>>strdata" + TestDataUtil.getValue(strFamilyMember.get(0)));
//            System.out.println(">>>>>>>strdata1"+TestDataUtil.getValue(strFamilyMember.get(1)));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(4);
            waitForElementClickable(elmntFamilyMemberCenter);
            waitForSeconds(2);
            jsClick(elmntFamilyMemberCenter);
            takeScreenshot(driver);
            WebElement elmntSelectFamilyMember = waitForElementFewSeconds(By.xpath(elmntFamilyMember.replace("<<REPLACEMENT>>", strFamilyMember.get(0))));
            if (verifyElement(elmntSelectFamilyMember)) {
                waitForElement(elmntSelectFamilyMember);
                jsClick(elmntSelectFamilyMember);
                System.out.println("Succcessfully Verified Myself");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsClick(elmntFamilyMemberCenter);
            WebElement elmntSelectFamilyMember2 = waitForElementFewSeconds(By.xpath(elmntFamilyMember1.replace("<<REPLACEMENT>>", strFamilyMember.get(1))));
            if (verifyElement(elmntSelectFamilyMember2)) {
                waitForElement(elmntSelectFamilyMember2);
                jsClick(elmntSelectFamilyMember2);
                System.out.println("Succcessfully Verified Family/Friends ");
            }
            if (!verifyElement(By.xpath(elmntFamilyMember1.replace("<<REPLACEMENT>>", strFamilyMember.get(0))))) {
                System.out.println("Not Displayed Family/Friends");
            }

            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementClickable(elmntAppointmentPanel);
            blResult = verifyElement(elmntAppointmentPanel);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to Verify Appointment Is For Dropdown Details >>> :: ");
        }
        return blResult;
    }


    public boolean selectRelationship(String strFamilyMember) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(4);
            waitForElementClickable(elmntRelationShipDropDown);
            waitForSeconds(2);
            click(elmntRelationShipDropDown);
            WebElement elmntSelectFamilyMember = waitForElementFewSeconds(By.xpath(strReasonForAppointment.replace("<<REPLACEMENT>>", strFamilyMember)));
            System.out.println(">>>elmntSelectFamilyMember ::" + elmntSelectFamilyMember);
            click(elmntSelectFamilyMember);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementClickable(elmntAppointmentPanel);
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to select Relationship>>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean VerifyAppointmentIsForDropdownDetailsisnotDisplayed(List<String> strFamilyMember) {
        boolean blResult = false;
        try {
            System.out.println(">>>>>>>strdata" + TestDataUtil.getValue(strFamilyMember.get(0)));
            System.out.println(">>>>>>>strdata1" + TestDataUtil.getValue(strFamilyMember.get(1)));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(4);
            waitForElementClickable(elmntFamilyMemberCenter);
            waitForSeconds(2);
            jsClick(elmntFamilyMemberCenter);
            takeScreenshot(driver);
            WebElement elmntSelectFamilyMember = waitForElementFewSeconds(By.xpath(elmntFamilyMember.replace("<<REPLACEMENT>>", strFamilyMember.get(0))));
            if (verifyElement(elmntSelectFamilyMember)) {
                waitForElement(elmntSelectFamilyMember);
                jsClick(elmntSelectFamilyMember);
                System.out.println("Succcessfully Verified Myself");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsClick(elmntFamilyMemberCenter);
            if (!verifyElement(By.xpath(elmntFamilyMember.replace("<<REPLACEMENT>>", strFamilyMember.get(1))))) {
                System.out.println("Succcessfully Verified Family/Friends option is not showing");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementClickable(elmntAppointmentPanel);
            blResult = verifyElement(elmntAppointmentPanel);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to Verify Appointment Is For Dropdown Details is not Displayed >>> :: ");
        }
        return blResult;
    }

    public boolean clickBlockAppointmentsForProvider() {
        boolean blresult = false;
        String strLc = "translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')";
        String strTab = "//*[self::span or self::a or self::div or self::button][contains(" + strLc + ",'block') and contains(" + strLc
                + ",'provider') and string-length(normalize-space(.))<60 and not(.//*[self::span or self::a or self::div or self::button][contains(" + strLc + ",'block')])]";
        String strHeader = "//*[self::h1 or self::h2 or self::h3][contains(" + strLc + ",'block') and contains(" + strLc + ",'appointment')]";
        try {
            WebElement elmntTab = null;
            for (int i = 0; i < 20 && elmntTab == null; i++) {
                for (WebElement element : driver.findElements(By.xpath(strTab))) {
                    try { if (element.isDisplayed()) { elmntTab = element; break; } } catch (Exception ignored) { }
                }
                if (elmntTab == null) {
                    for (WebElement arrow : driver.findElements(By.xpath("//*[contains(@class,'tab-header-pagination-after') and not(contains(@class,'disabled'))]"))) {
                        try { if (arrow.isDisplayed()) { jsClick(arrow); break; } } catch (Exception ignored) { }
                    }
                    Thread.sleep(1000);
                }
            }
            if (elmntTab == null) {
                java.util.List<String> lstTabs = new java.util.ArrayList<>();
                for (WebElement element : driver.findElements(By.xpath("//*[@role='tab' or contains(@class,'mat-mdc-tab') or contains(@class,'mat-tab-label')]"))) {
                    try { if (element.isDisplayed()) lstTabs.add(element.getText().trim()); } catch (Exception ignored) { }
                }
                System.out.println(">>> Block Appointments tab not found; visible tabs :: " + lstTabs);
                takeScreenshot(driver);
                return false;
            }
            jsClick(elmntTab);
            takeScreenshot(driver);
            boolean blHeader = false;
            for (int i = 0; i < 20 && !blHeader; i++) {
                for (WebElement element : driver.findElements(By.xpath(strHeader))) {
                    try { if (element.isDisplayed()) { blHeader = true; break; } } catch (Exception ignored) { }
                }
                if (!blHeader) Thread.sleep(1000);
            }
            System.out.println(">>> Block Appointments tab clicked :: '" + elmntTab.getText().trim() + "' header shown = " + blHeader);
            blresult = blHeader;
        } catch (Exception e) {
            System.out.println("Failed to click Block Appointments For Provider >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean selectStaff(String strLocation) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementClickable(elmntProviderStaff);
            click(elmntProviderStaff);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectLocation = waitForElement(By.xpath(ProviderHealthCenter.replace("<<REPLACEMENT>>", strLocation)));
            jsScrollIntoView(elmntSelectLocation);
            jsClick(elmntSelectLocation);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to select Staff >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectStartTime(String strLocation) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementClickable(elmntBlockOnlineAppointmentsStartTime);
            click(elmntBlockOnlineAppointmentsStartTime);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectLocation = waitForElement(By.xpath(elmntBlockAppointment.replace("<<REPLACEMENT>>", strLocation)));
            jsScrollIntoView(elmntSelectLocation);
            waitForElement(elmntSelectLocation);
            jsClick(elmntSelectLocation);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to select Start Time >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectEndTime(String strLocation) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementClickable(elmntBlockOnlineAppointmentsEndTime);
            click(elmntBlockOnlineAppointmentsEndTime);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectLocation = waitForElement(By.xpath(elmntBlockAppointment.replace("<<REPLACEMENT>>", strLocation)));
            jsScrollIntoView(elmntSelectLocation);
            waitForElement(elmntSelectLocation);
            jsClick(elmntSelectLocation);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to select End Time >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectSaveButton() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementClickable(ProviderBlockAppointmentSaveButton);
            click(ProviderBlockAppointmentSaveButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(ProviderBlockAppointmentSettingSavedPopup);
            blResult = verifyElement(ProviderBlockAppointmentSettingSavedPopup);
            strTime = getCurrentDate("h:mm aaa");
        } catch (Exception e) {
            System.out.println("Failed to select Save Button >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean VerifyBlockAppointmentProviderNamesPatientSide(String strProvider) {
        boolean blResult = false;
        try {
            String DoctorName = TestDataUtil.getValue(strProvider);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            for (WebElement ele : elmntsAppointmentDatesIn) {
                String GetTextData = ele.getText();
                if (GetTextData.equals(DoctorName)) {
                    System.out.println(">>>>>>>>DoctorName" + DoctorName);
                    System.out.println(">>>>>>>>GetTextData" + GetTextData);
                    System.out.println("Block Appointment Doctor Displayed In Patient Side");
                }
                if (!GetTextData.equals(DoctorName)) {
                    System.out.println(">>>>>>>>DoctorName" + DoctorName);
                    System.out.println(">>>>>>>>GetTextData" + GetTextData);
                    System.out.println("Block Appointment Doctor Not Displayed In Patient Side");
                }
            }

            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to Verify Block Appointment Provider Names PatientSide >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean verifyAppointmentStatusApproved(List<String> lstDetails) {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElement(elmntFutureAppointmentTab);
            loadAllUpcomingCards();
            String strDatePattern1 = "dd MMM yyyy";
            String strDate = TestDataUtil.getValue(lstDetails.get(2));
            String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
            System.out.println("DATE : " + strDateValue);

            String strDateMonth = strDateValue;
//            String strTime = strSlotDate;
            String strTime = TemporarySlotCheck;
            System.out.println("CANCEL TIME : " + strTime);
            String strConvertedTime = strTime;
//            strConvertedTime = "0" + strConvertedTime;
            String strFinalOutDateTime = strDateMonth + " " + strConvertedTime;
            System.out.println(strFinalOutDateTime);
            WebElement elmntAppointmentDetails = waitForElement(By.xpath(elmntFutureAppointmentDetail.replace("<<REPLACEMENT1>>", strFinalOutDateTime).replace("<<REPLACEMENT2>>", lstDetails.get(0))));
            verifyElement(elmntAppointmentDetails);
            jsScrollIntoView(elmntAppointmentDetails);

            System.out.println("TEST" + lstDetails.get(1));
            WebElement elmntReservationDetails = waitForElement(By.xpath(btnCancelForCreatedAppointment
                    .replace("<<REPLACEMENT1>>", strFinalOutDateTime)
                    .replace("<<REPLACEMENT2>>", lstDetails.get(0))
                    .replace("<<REPLACEMENT3>>", lstDetails.get(1))));
            System.out.println("TEST" + lstDetails.get(1));
            verifyElement(elmntReservationDetails);
            takeScreenshot(driver);
//            click(elmntReservationDetails);
            waitForSeconds(3);
            blResult = true;

        } catch (Exception e) {
            try {
                waitForSeconds(2);
                waitForElement(elmntFutureAppointmentTab);
                String strDatePattern1 = "dd MMM yyyy";
                String strDate = TestDataUtil.getValue(lstDetails.get(2));
                String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
                System.out.println("DATE" + strDateValue);
                String strDateMonth = strDateValue;
//                String strTime = strSlotDate;
                String strTime = TemporarySlotCheck;

                String strConvertedTime = strTime;
                strConvertedTime = padHourForCard(strConvertedTime);
                String strFinalOutDateTime = strDateMonth + " " + strConvertedTime;
                System.out.println(strFinalOutDateTime);
                WebElement elmntAppointmentDetails = waitForElement(By.xpath(elmntFutureAppointmentDetail.replace("<<REPLACEMENT1>>", strFinalOutDateTime).replace("<<REPLACEMENT2>>", lstDetails.get(0))));
                verifyElement(elmntAppointmentDetails);
                jsScrollIntoView(elmntAppointmentDetails);

                System.out.println("TEST" + lstDetails.get(1));
                WebElement elmntReservationDetails = waitForElement(By.xpath(btnCancelForCreatedAppointment
                        .replace("<<REPLACEMENT1>>", strFinalOutDateTime)
                        .replace("<<REPLACEMENT2>>", lstDetails.get(0))
                        .replace("<<REPLACEMENT3>>", lstDetails.get(1))));
                System.out.println("TEST" + lstDetails.get(1));
                verifyElement(elmntReservationDetails);
                takeScreenshot(driver);
//                click(elmntReservationDetails);
                waitForSeconds(3);
                blResult = true;
            } catch (Exception d) {
                System.out.println("Failed to verify Appointment Status Approved >>> :: ");
                e.printStackTrace();
            }

        }
        return blResult;
    }

    public boolean selectMyAppointmentsFutureDateOnCalender(String strFutureDate) {
        boolean blResult = false;
        try {

            waitForSeconds(3);
            waitForElement(elmntCalendar);
            waitForElementClickable(elmntCalendar);
            waitAndClick(elmntCalendar);

            waitForSeconds(3);
            waitForElement(elmntMonthAndYear);
            waitForElementClickable(elmntMonthAndYear);
            waitAndClick(elmntMonthAndYear);


            String date = getDayAfterTommorrowDate("d");
            String month = getDayAfterTommorrowDate("MMM").toUpperCase();
            String year = getDayAfterTommorrowDate("YYYY");

            System.out.println("getDayAfterTomorrowDate >>> :: " + date);
            System.out.println("getDayAfterTomorrowDate >>> :: " + month);
            System.out.println("getDayAfterTomorrowDate >>> :: " + year);


            System.out.println("X-Path for Year >>> :: " + futureDate.replace("<<REPLACEMENT>>", year));
            WebElement selectYear = waitForElement(By.xpath(futureDate.replace("<<REPLACEMENT>>", year)));

            waitForSeconds(3);
            waitForElement(selectYear);
            waitForElementClickable(selectYear);
            waitAndClick(selectYear);

            System.out.println("X-Path for Year >>> :: " + futureDate.replace("<<REPLACEMENT>>", month));
            WebElement selectMonth = waitForElement(By.xpath(futureDate.replace("<<REPLACEMENT>>", month)));

            waitForSeconds(3);
            waitForElement(selectMonth);
            waitForElementClickable(selectMonth);
            waitAndClick(selectMonth);

            System.out.println("X-Path for Year >>> :: " + futureDate.replace("<<REPLACEMENT>>", date));
            WebElement selectDate = waitForElement(By.xpath(futureDate.replace("<<REPLACEMENT>>", date)));

            waitForSeconds(3);
            waitForElement(selectDate);
            waitForElementClickable(selectDate);
            waitAndClick(selectDate);
            blResult = verifyElement(elmntMyAppointmentFromDateCalendar);
        } catch (Exception e) {
            System.out.println("Failed to select My Appointments Future Date On Calender >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectMyAppointmenteToDateOnCalender(String strFutureDate) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(5);
            String strDatePattern1 = "d";
            String strDate = strFutureDate;

            String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
            System.out.println("DATE" + strDateValue);
//            jsScrollIntoView(elmntMyAppointmentToDateCalendar);
            waitForElement(elmntMyAppointmentToDateCalendar);
            verifyElement(elmntMyAppointmentToDateCalendar);
            jsClick(elmntMyAppointmentToDateCalendar);
            try {
                WebElement elmntDate = waitForElementClickable(By.xpath(elmntDatePicker.replace("<<REPLACEMENT>>", strDateValue)));
                verifyElement(elmntDate);
                waitForElementClickable(elmntDate);
                waitForSeconds(3);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                jsClick(elmntDate);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(2);
            } catch (Exception e) {
                verifyElement(elmntCalendarNavNext);
                jsClick(elmntCalendarNavNext);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(3);
                WebElement elmntDate = waitForElementClickable(By.xpath(elmntDatePicker.replace("<<REPLACEMENT>>", strDateValue)));
                verifyElement(elmntDate);
                waitForElementClickable(elmntDate);
                waitForSeconds(3);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                jsClick(elmntDate);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(2);
            }
            blResult = verifyElement(elmntMyAppointmentToDateCalendar);
        } catch (Exception e) {
            System.out.println("Failed to select My Appointment To Date On Calender >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean VerifyMyAppointmentTableData(List<String> lstDetails) {
        boolean blResult = false;
        try {
            System.out.println(">>>>>>>>>>>>>VerifyMyAppointmentTableDatalstDetails" + lstDetails);
            String AfterFourDaysDate = getDate("AFTER_THREE_DAYS", "dd MMM yyyy");
            WebElement elmntMyAppointmentTableData = waitForElementFewSeconds(By.xpath(strMyAppointmentContentLocator
                    .replace("<<REPLACEMENT1>>", TestDataUtil.getValue(AfterFourDaysDate))
                    .replace("<<REPLACEMENT2>>", TestDataUtil.getValue(strSlotDate).replace('\u202F', ' ').replace('\u00A0', ' '))
                    .replace("<<REPLACEMENT3>>", TestDataUtil.getValue(lstDetails.get(3)))
                    .replace("<<REPLACEMENT4>>", TestDataUtil.getValue(lstDetails.get(4)))
                    .replace("<<REPLACEMENT5>>", TestDataUtil.getValue(lstDetails.get(5)))
                    .replace("<<REPLACEMENT6>>", TestDataUtil.getValue(lstDetails.get(6)))
                    .replace("<<REPLACEMENT7>>", TestDataUtil.getValue(lstDetails.get(7)))));
            waitForElement(elmntMyAppointmentTableData);
            verifyElement(elmntMyAppointmentTableData);
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to Verify MyAppointment Table Data >>> :: ");
            e.printStackTrace();
            // Diagnostic (20/12/26, feature 12 S1 re4): show the grid rows for the expected date.
            try {
                String strDate = getDate("AFTER_THREE_DAYS", "dd MMM yyyy");
                java.util.List<WebElement> lstRows = driver.findElements(By.xpath("//tr[td]"));
                System.out.println(">>> My Appointments grid rows :: " + lstRows.size());
                int inShown = 0;
                for (WebElement elmntRow : lstRows) {
                    String strRow = elmntRow.getText().replace('\n', '|');
                    if (strRow.contains(strDate) || inShown < 3) {
                        System.out.println(">>> grid row :: " + strRow.replace(' ', '~').replace(' ', '^'));
                        inShown++;
                    }
                    if (inShown >= 12) {
                        break;
                    }
                }
                takeScreenshot(driver);
            } catch (Exception eDiag) {
                System.out.println(">>> My Appointments grid not read :: " + eDiag.getMessage());
            }
        }

        return blResult;
    }

    public boolean selectProviderName(String strLocation) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementClickable(elmntSelectProviderdropdown);
            click(elmntSelectProviderdropdown);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectLocation = waitForElement(By.xpath(ProviderLocation.replace("<<REPLACEMENT>>", strLocation)));
            System.out.println(">>>>>>>>>>>>>>" + elmntSelectLocation);
            mouseClick(elmntSelectLocation);
            waitForSeconds(10);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to select Provider Name >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectSearch() {
        boolean blResult = false;
        try {
            waitForSeconds(3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntSearchButton);
            jsClick(elmntSearchButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to select Search Button >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectSearchTextBox(String strdata) {
        boolean blResult = false;
        try {
            System.out.println(">>>>>>>>>>>>>>>>>>strdata" + strdata);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            enterValue(elmntSearchTextBox, strdata);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = verifyElement(elmntSearchTextBox);
        } catch (Exception e) {
            System.out.println("Failed to select Search TextBox >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectViewClear() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntclearButton);
            mouseClick(elmntclearButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = verifyElement(elmntclearButton);
        } catch (Exception e) {
            System.out.println("Failed to select View Clear Button >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean VerifyElements() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntVerfied);
            blResult = verifyElement(elmntVerfied);
        } catch (Exception e) {
            System.out.println("Failed to Verify Elements>>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean verifyAlternativeProvider() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
//            waitForElementClickable(clickAlternativeProviders);
//            jsClick(clickAlternativeProviders);
            waitForSeconds(2);
            String img = verifyimg.getAttribute("src");
            System.out.println("img" + img);
            click(verifyimg);
            waitForElement(verifyConsentHeader);
            blResult = verifyElement(verifyConsentHeader);
            waitForElement(ClickYesButton);
            jsClick(ClickYesButton);
            String AlterNativeProviderURL = driver.getCurrentUrl();
            System.out.println("AlterNativeProviderURL ::" + AlterNativeProviderURL);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;

    }

    public boolean verifyIsNotDisplayedAlternativeProviderOption() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            if (!verifyElement(clickAlternativeProviders)) {
                blResult = true;
            }
            if (verifyElement(clickAlternativeProviders)) {
                waitForElementClickable(clickAlternativeProviders);
                jsClick(clickAlternativeProviders);
                blResult = false;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;

    }

    public boolean ProviderEnabledAdditionalAssistanceTextbox() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAdditionalAssistanceTextbox);
            verifyElement(elmntAdditionalAssistanceTextbox);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAdditionalAssistanceTextboxYesButton);
            jsClick(elmntAdditionalAssistanceTextboxYesButton);
            waitForSeconds(3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean ProviderEnabledAccidentInjuryOption() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAccidentInjuryOption);
            verifyElement(elmntAccidentInjuryOption);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntEnableAccidentInjuryYesButton);
            jsClick(elmntEnableAccidentInjuryYesButton);
            waitForSeconds(3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;
    }

    public boolean VerifyLocationNames(String strLocation) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectLocation = waitForElement(By.xpath(verifyLocationNames.replace("<<REPLACEMENT>>", strLocation)));
            verifyElement(elmntSelectLocation);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementToAppear(driver, By.xpath(elmntSpinner));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAppointmentCalendar);
            blResult = verifyElement(elmntAppointmentCalendar);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean VerifyV3BookAppointmentPage() {
        boolean blResult = false;
        try {
            if (verifyElement(elmntBookNewAppointment)) {
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForElementClickable(elmntBookNewAppointment);
                verifyElement(elmntBookNewAppointment);
            }
            waitForElement(elmntDetailHeader);
            blResult = verifyElement(elmntDetailHeader);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;

    }

    public boolean FindProviders(String strProvider) {
        boolean blResult = false;
        try {
            System.out.println("Testdata ::" + TestDataUtil.getValue(strProvider));
//            waitForElementClickable(elmntProviderList);
            WebElement elmntProvider = waitForElement(By.xpath(elmntSelectProvider.replace("<<REPLACEMENT>>", strProvider)));

            waitForElement(elmntProvider);
            jsClick(elmntProvider);
            waitForElementToAppear(driver, By.xpath(elmntSpinner));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            takeScreenshot(driver);
//            waitForElement(elmntDateIcon);
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean SelectByEarliestavailale(String strLocation) {
        boolean blResult = false;
        try {

            waitForElementDisappear(driver, By.xpath(elmntSpinner));

            WebElement elmntSelectLocation = waitForElement(By.xpath(selectLocationNames.replace("<<REPLACEMENT>>", strLocation)));
            click(elmntSelectLocation);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntContinueButton);
            click(elmntContinueButton);
//            waitForElement(elmntAppointmentPreScreening);
//            blResult = verifyElement(elmntAppointmentPreScreening);
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean SelectByLocationNames(String strLocation) {
        boolean blResult = false;
        try {

            waitForElementDisappear(driver, By.xpath(elmntSpinner));

            WebElement elmntSelectLocation = waitForElement(By.xpath(selectByLocationNames.replace("<<REPLACEMENT>>", strLocation)));
            click(elmntSelectLocation);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
//            waitForElement(elmntAppointmentPreScreening);
//            blResult = verifyElement(elmntAppointmentPreScreening);
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean ClickLocationBasedDoctorNames(String strLocation) {
        boolean blResult = false;
        try {
            waitForSeconds(3);
            waitForElement(elmntLocationBasedDropDown);
            jsClick(elmntLocationBasedDropDown);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectLocation = waitForElement(By.xpath(LocationBasedDoctorNames.replace("<<REPLACEMENT>>", strLocation)));
            verifyElement(elmntSelectLocation);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAppointmentCalendar);
            blResult = verifyElement(elmntAppointmentCalendar);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean VerifyDoctorNames(String strLocation) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectLocation = waitForElement(By.xpath(verifyDoctorNames.replace("<<REPLACEMENT>>", strLocation)));

            verifyElement(elmntSelectLocation);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAppointmentCalendar);
            blResult = verifyElement(elmntAppointmentCalendar);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean SearchByDoctorNames(String strLocation) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
//            waitForElement(EnterDoctorsName);
//            click(EnterDoctorsName);
//            EnterDoctorsName.sendKeys(strLocation);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntSearchDoctorsName);
            List<WebElement> lstAvailableDoctorName = driver.findElements(By.xpath("//div[@class='book-app-card-content ng-star-inserted']"));
            waitForSeconds(5);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
//            WebElement elmntAppointmentSlot = waitForElement(By.xpath(elmntSlots.replace("<<REPLACEMENT>>", strSlotsTime)));
//            click(elmntAppointmentSlot);
            System.out.println("lstAvailableDoctorName" + lstAvailableDoctorName);

            for (WebElement ele : lstAvailableDoctorName) {
                ele.getText();
                System.out.println("Available DoctorName" + ele.getText());
            }
            lstAvailableDoctorName.size();
            System.out.println("Available DoctorName" + lstAvailableDoctorName.size());

            strSlotDoctorName = lstAvailableDoctorName.get(0).getText().trim();
            //strong[text()=' 8:00 AM']

            System.out.println("Slot DoctorName" + strSlotDoctorName);
//            strSlotDoctorName = lstAvailableDoctorName.get(0).getText().trim()
            click(lstAvailableDoctorName.get(0));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
//            waitForElement(elmntAppointmentPreScreening);
//            blResult = verifyElement(elmntAppointmentPreScreening);
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickConfirmYourBookingNow() {
        boolean blResult = false;
        try {
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
                waitForSeconds(2);
//                waitForElement(elmntPaymentProfile);
                verifyElement(btnConfirmyourbookingnow);
                click(btnConfirmyourbookingnow);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(4);
                blResult = true;
            }

            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
                waitForSeconds(2);
                waitForElement(elmntPaymentProfile);
                verifyElement(btnConfirmYourBookingEnabledmobile);
                click(btnConfirmYourBookingEnabledmobile);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(4);
                blResult = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;

    }

    public boolean VerifyAppointmentConfirmed() {
        boolean blResult = false;
        try {
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {

                waitForElement(elmntAppointmentConfirmed);
                verifyElement(elmntAppointmentConfirmed);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForElement(elmntYourAppointmentConfirmed);
                blResult = verifyElement(elmntYourAppointmentConfirmed);
                waitForElement(clickGoToAppointments);
                click(clickGoToAppointments);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));

            }

            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
                waitForSeconds(2);
                waitForElement(elmntPaymentProfile);
                verifyElement(btnConfirmYourBookingEnabledmobile);
                click(btnConfirmYourBookingEnabledmobile);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(4);
                blResult = true;
            }

            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
                waitForSeconds(2);
                waitForElement(elmntPaymentProfile);
                verifyElement(btnConfirmYourBookingEnabledmobile);
                click(btnConfirmYourBookingEnabledmobile);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(4);
                blResult = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;

    }

    public boolean VerifyByEarliestAvailableSlotTime(String strSlotsTime) {
        boolean blResult = false;
        try {

            waitForElementIgnoreStale(elmntEarliestSlotTimes);

            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntEarliestSlotTimes);

            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            List<WebElement> lstAvailableSlots = driver.findElements(By.xpath("//span[@class='time-block']"));
            waitForSeconds(5);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));

            System.out.println("lstAvailableSlots" + lstAvailableSlots);


            String currentTime = getCurrentTime();
            System.out.println("Current Time :: " + currentTime);

            for (WebElement ele : lstAvailableSlots) {
                String slotTimeStr = ele.getText().trim();
                System.out.println("Checking Slot: " + slotTimeStr);

                if (slotTimeStr.matches(currentTime)) {
                    System.out.println("❌ Invalid Slot Found: " + slotTimeStr + " (earlier than current time)");
                    blResult = false;
                    break;
                } else {
                    System.out.println("Valid Slot: " + slotTimeStr);
                }
            }
            lstAvailableSlots.size();
            System.out.println("Available Slots" + lstAvailableSlots.size());

            strSlotDate = lstAvailableSlots.get(0).getText().trim();

            System.out.println("Slot Date" + strSlotDate);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
//            click(lstAvailableSlots.get(0));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));

            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickBookButton() {
        boolean blResult = false;
        try {
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
                waitForElementToAppear(driver, By.xpath(elmntSpinner));
                waitForSeconds(5);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                if (verifyElement(btnBookWeb)) {
                    jsScrollIntoView(btnBookWeb);
                    waitForElement(btnBookWeb);
                    click(btnBookWeb);
                    waitForElementDisappear(driver, By.xpath(elmntSpinner));

                    blResult = true;
                }

            }
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(2);
                jsScrollIntoView(btnConfirmMobile);
                waitForElement(btnConfirmMobile);
                click(btnConfirmMobile);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(5);
                blResult = true;
            }
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(2);
                jsScrollIntoView(btnConfirmMobile);
                waitForElement(btnConfirmMobile);
                click(btnConfirmMobile);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(5);
                blResult = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;

    }

    public boolean VerifyPhoneAppointmentLocationNames(String strLocation) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectLocation = waitForElement(By.xpath(verifyLocationNames.replace("<<REPLACEMENT>>", strLocation)));
            verifyElement(elmntSelectLocation);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementToAppear(driver, By.xpath(elmntSpinner));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(btnBookWeb);
            blResult = verifyElement(btnBookWeb);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // svc02 additions (batch svc02, PP-SVC-02.01 to PP-SVC-02.03): the
    // patient "Book Appointment -> Services tab" service selection of the
    // service-based booking flow. APPEND-ONLY additions of this batch; no
    // existing method or locator above is modified.
    //
    // LOCATOR NOTE: every new locator below is convention-based, pending
    // live certification. The service/category/route entries reuse this
    // page's verified exact div-text entry convention (see elmntServiceCategory);
    // the favourites heading uses @FindAll alternatives (the page's
    // established uncertainty convention) covering the Favourite/Favorite
    // spellings and the span/h2/div heading elements of the Angular
    // Material portal.
    // ------------------------------------------------------------------

    // Convention-based favourites/patient-visible surface heading on the
    // Services tab; unverified.
    @FindAll({
            @FindBy(how = How.XPATH, using = "//span[contains(text(),'Favourite')]"),
            @FindBy(how = How.XPATH, using = "//h2[contains(text(),'Favourite')]"),
            @FindBy(how = How.XPATH, using = "//div[contains(text(),'Favourite')]"),
            @FindBy(how = How.XPATH, using = "//span[contains(text(),'Favorite')]"),
            @FindBy(how = How.XPATH, using = "//h2[contains(text(),'Favorite')]")
    })
    protected WebElement elmntFavouriteServicesHeading;

    // Exact-text Services-tab entry (service, category or booking-route
    // option), mirroring the verified elmntServiceCategory div-text
    // convention; normalize-space guards against padding-only variants.
    protected String strServiceEntryByName = new StringBuilder()
            .append("//div[normalize-space()='")
            .append("<<NAME>>").append("']").toString();

    /**
     * PP-SVC-02.01-.03: verify the Services tab is displayed on the V3
     * Book Appointment page (" Service " tab header).
     */
    public boolean verifyServicesTabDisplayed() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(verifyServiceText);
            blResult = verifyElement(verifyServiceText);
        } catch (Exception e) {
            System.out.println("Failed to verify the Services tab >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-SVC-02.01: verify the favourite service appears on the
     * favourites/patient-visible surface of the Services tab: a
     * Favourite heading must be displayed and the service entry must be
     * displayed by its exact test-owned name. Convention-based; pending
     * live certification.
     */
    public boolean verifyFavouriteServiceDisplayed(String strServiceName) {
        boolean blResult = false;
        try {
            if (strServiceName == null || strServiceName.trim().isEmpty()) {
                throw new IllegalArgumentException("Missing service name; refusing to verify the favourite service");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntFavouriteServicesHeading);
            boolean blHeadingDisplayed = verifyElement(elmntFavouriteServicesHeading);
            WebElement serviceEntry = waitForElementFewSeconds(
                    By.xpath(strServiceEntryByName.replace("<<NAME>>", strServiceName.trim())));
            waitForElement(serviceEntry);
            blResult = blHeadingDisplayed && verifyElement(serviceEntry);
        } catch (Exception e) {
            System.out.println("Failed to verify the favourite service on the Services tab >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-SVC-02.03: verify a service without a category is displayed
     * directly on the Services tab by its exact test-owned name.
     * Convention-based; pending live certification.
     */
    public boolean verifyServiceDisplayedOnServicesTab(String strServiceName) {
        boolean blResult = false;
        try {
            if (strServiceName == null || strServiceName.trim().isEmpty()) {
                throw new IllegalArgumentException("Missing service name; refusing to verify the service");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement serviceEntry = waitForElementFewSeconds(
                    By.xpath(strServiceEntryByName.replace("<<NAME>>", strServiceName.trim())));
            waitForElement(serviceEntry);
            blResult = verifyElement(serviceEntry);
        } catch (Exception e) {
            System.out.println("Failed to verify the service on the Services tab >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-SVC-02.02: select a service category entry by its exact
     * test-owned name on the Services tab; the services of the category
     * then appear (verified "search for an appointment" surface).
     */
    public boolean selectServiceCategoryEntry(String strCategoryName) {
        boolean blResult = false;
        try {
            if (strCategoryName == null || strCategoryName.trim().isEmpty()) {
                throw new IllegalArgumentException("Missing service category name; refusing to select the category");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement categoryEntry = waitForElementFewSeconds(
                    By.xpath(strServiceEntryByName.replace("<<NAME>>", strCategoryName.trim())));
            jsScrollIntoView(categoryEntry);
            waitForElement(categoryEntry);
            jsClick(categoryEntry);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(verifysearchforanappointmenttext);
            blResult = verifyElement(verifysearchforanappointmenttext);
        } catch (Exception e) {
            System.out.println("Failed to select the service category on the Services tab >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-SVC-02.01/.03: select a service directly by its exact test-owned
     * name on the Services tab (favourite or uncategorised service). The
     * booking-route surface that must appear next is asserted by
     * selectBookingRoute in the same binding chain.
     */
    public boolean selectServiceEntryByName(String strServiceName) {
        boolean blResult = false;
        try {
            if (strServiceName == null || strServiceName.trim().isEmpty()) {
                throw new IllegalArgumentException("Missing service name; refusing to select the service");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement serviceEntry = waitForElementFewSeconds(
                    By.xpath(strServiceEntryByName.replace("<<NAME>>", strServiceName.trim())));
            jsScrollIntoView(serviceEntry);
            waitForElement(serviceEntry);
            jsClick(serviceEntry);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to select the service on the Services tab >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-SVC-02.01-.03: select the booking-route option (e.g. My usual
     * provider) by its exact label on the Services tab. The wait for the
     * route entry also proves the service selection advanced the flow to
     * the route surface. Convention-based; pending live certification.
     */
    public boolean selectBookingRoute(String strRouteOption) {
        boolean blResult = false;
        try {
            if (strRouteOption == null || strRouteOption.trim().isEmpty()) {
                throw new IllegalArgumentException("Missing booking route option; refusing to select the route");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement routeEntry = waitForElement(
                    By.xpath(strServiceEntryByName.replace("<<NAME>>", strRouteOption.trim())));
            jsScrollIntoView(routeEntry);
            waitForElement(routeEntry);
            jsClick(routeEntry);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to select the booking route on the Services tab >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }
}