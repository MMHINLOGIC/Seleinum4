package Happy_Path_Patient_Mobile_App.screens;

import Happy_Path_Patient_Mobile_App.DemoScreenContainer;
import cap.common.BaseScreen;
import cap.utilities.DateUtil;
import cap.utilities.TestDataUtil;
import io.appium.java_client.HasSettings;
import io.appium.java_client.pagefactory.AndroidBy;
import io.appium.java_client.pagefactory.AndroidFindAll;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.testng.Assert;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import static cap.utilities.SharedDriver.strExecutionID;

public class AppointmentsScreen extends BaseScreen {

    // ---------- Variables ----------

    public static String strTimeSlot;

    // 8.8.1 MMH-881 shared fix 2 (21 Dec 2026): scenario context for the date
    // and time actually chosen by the day-by-day availability search. The
    // workbook Future_Date token only gives the START of the search; the
    // Confirm Appointment and Service-tab checks verify the date stored here
    // (formatted with the same patterns as before) instead of re-deriving a
    // fixed offset from today. Cleared at the start of selectAppointmentDateAndSlot
    // (every Android appointment entry) and of selectAppointmentDate.
    private static volatile LocalDate chosenAppointmentDate;
    private static final DateTimeFormatter DATE_CHIP_FORMAT = DateTimeFormatter.ofPattern("MMMM E d", Locale.ENGLISH);
    private static final DateTimeFormatter CONFIRM_DAY_FORMAT = DateTimeFormatter.ofPattern("EEEE", Locale.ENGLISH);
    private static final DateTimeFormatter CONFIRM_DATE_FORMAT = DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.ENGLISH);
    private static final DateTimeFormatter SERVICE_DATE_FORMAT = DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH);
    private static final int DATE_SEARCH_WINDOW_DAYS = 14; // start date through start date + 14 days inclusive
    private static final int DATE_SEARCH_MAX_SWIPES = 14;
    private static final long DATE_CHIP_SELECTED_TIMEOUT_MS = 8000L;
    private static final long DATE_PAGE_READY_TIMEOUT_MS = 20000L;
    private static final long DATE_PAGE_SETTLE_STABLE_MS = 2000L;
    private static final long DATE_PAGE_SETTLE_MIN_AFTER_CLICK_MS = 4000L;
    private static final long TYPE_RESULT_TIMEOUT_MS = 15000L;
    private static final long TYPE_RESULT_STABLE_MS = 2500L;
    private static final long TYPE_RESULT_MIN_AFTER_CLICK_MS = 1000L;

    // 8.8.1 Job E (survey probe 881home2-jobE-probe1, 2026-12-20): the booking
    // date strip is a horizontal row of android.view.View chips ('December Sun
    // 20' .. 'December Thu 24', bounds y 520-758, x 42-1042; the right-hand chips
    // are clipped by the strip). The S0 workbook date 'December Fri 25' (date
    // directive AFTER_FIVE_DAYS, format 'MMMM E d' unchanged) is off screen to
    // the right; ONE left swipe inside the strip row brings it fully into view
    // (x 354-593) and the Video slot list then shows slots (12:15 AM .. 2:45 AM).
    // selectAppointmentDate keeps the old direct path when the chip is already
    // on screen, otherwise scrolls the strip sideways in bounded steps (max 6
    // swipes, swipe bounds computed at run time from the located date-chip
    // nodes) until the target chip is fully visible, then clicks it by its
    // visible text xpath (//android.view.View[@text='<date>']) exactly as before.
    private static final int DATE_STRIP_MAX_SWIPES = 6;

    public static String strAmount;

    // ALEX booking (8.8.1, walked through on the phone 2026-12-29)
    private static final DateTimeFormatter ALEX_DATE_FORMAT = DateTimeFormatter.ofPattern("EEEE dd MMMM yyyy", Locale.ENGLISH);
    /** For reading: takes "1 January" as well as "01 January". */
    private static final DateTimeFormatter ALEX_DATE_READ = DateTimeFormatter.ofPattern("EEEE d MMMM yyyy", Locale.ENGLISH);
    private static final DateTimeFormatter ALEX_CALENDAR_DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final int ALEX_FULL_DAYS_TO_SKIP = 10;
    private static final long ALEX_PAGE_WAIT_MILLIS = 45000L;
    /**
     * Nothing may be read while a page slides in: the phone then keeps publishing that half-loaded page
     * (title there, buttons missing) for as long as it is open. Seen and reproduced 2026-12-29.
     */
    private static final int ALEX_QUIET_SECONDS = 3;
    private static final double ALEX_FOOTER_TOP = 0.88;
    /** The Confirm page has a higher footer: fee, two payment buttons and Back. */
    private static final double ALEX_CONFIRM_FOOTER_TOP = 0.67;
    private String alexTime;
    private LocalDate alexDate;
    private String alexProvider;

    public AppointmentsScreen(WebDriver driver) {
        super(driver);
    }

    // ---------- Elements ----------

    //    public static String strTransactionRef = null;

    // 8.8.1 (appium-mcp probe 2026-12-19): the Appointments page header is a
    // Button with text='Appointments' [7,184][485,270] (no content-desc) and
    // the Past tab is an android.view.View text='Past' (Future is a View too).
    // The 8.7.6 branches stay first.
    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"Appointments\"] | //android.widget.Button[@text=\"Appointments\"]")
    @iOSXCUITFindBy(id = "Appointments")
    protected WebElement elmntAppointments;

    @AndroidFindBy(xpath = "//android.view.View[@text='Future']")
    @iOSXCUITFindBy(id = "Future")
    protected WebElement elmntFuture;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Past'] | //android.view.View[@text='Past']")
    @iOSXCUITFindBy(id = "Past")
    protected WebElement elmntPast;

    @AndroidFindBy(xpath = "(//android.widget.Button)[2]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton)[2]")
    protected WebElement btnBookAppointment;

    // 8.8.1 Select Practice header: Button text='Select Practice' [7,170][498,260].
    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"Select Practice\"] | //android.widget.Button[@text=\"Select Practice\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Select Practice']")
    protected WebElement elmntSelectLocation;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Appointment Policy']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Your practice allows you to book an appointment with any clinician who is enabled for online appointments.']")
    protected WebElement elmntSelectAppointmentPolicyText;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Appointment Policy']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Appointment Policy']")
    protected WebElement elmntSelectAppointmentPolicy;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='OK']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Ok']")
    protected WebElement elmntSelectAppointmentPolicyOkButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Appointment Pre-Screening']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Appointment Pre-Screening']")
    protected WebElement elmntAppointmentPreScreening;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='NO']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='No']")
    protected WebElement btnNO;

    // 8.8.1 Select Provider header: Button text='Select Provider' [7,170][506,260].
    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"Select Provider\"] | //android.widget.Button[@text=\"Select Provider\"]")
    @iOSXCUITFindBy(xpath= "//XCUIElementTypeButton[@name='Select Provider']")
    protected WebElement elmntSelectProvider;

    @AndroidFindBy(xpath = "//android.view.View[@text='Visit']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Visit']")
    protected WebElement elmntVisit;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Video call options']")
    @iOSXCUITFindBy(id = "Visit")
    protected WebElement elmntVideocallOptions;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='OK']")
    @iOSXCUITFindBy(id = "Visit")
    protected WebElement elmntVideocallOptionsOkButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'AM') or contains(@text,'PM')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'AM') or contains(@name,'PM')]")
    protected List<WebElement> lstAvailableTimeSlot;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'AM') or contains(@name,'PM')]")
    protected WebElement elmntTime;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Continue']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Continue']")
    protected WebElement btnContinue;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='OK']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='OK']")
    protected WebElement btnOk;

    // 8.8.1 Confirm Appointment header: Button text='Confirm Appointment' [7,170][664,260].
    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"Confirm Appointment\"] | //android.widget.Button[@text=\"Confirm Appointment\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Confirm Appointment']")
    protected WebElement elmntConfirmAppointmentAppointment;
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Select Reason for appointment']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Select Reason for appointment']")
    protected WebElement elmntAppointmentReason;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Select the Appointment reason(s)']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Select Reason for appointment']")
    protected WebElement SelectAppointmentReason;

    @AndroidFindBy(xpath = "(//android.widget.TextView)[6]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Select Reason for appointment']")
    protected WebElement SelectAppointmentReasonCheckbox;

    @AndroidFindBy(xpath = "(//android.widget.Button)[2]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='Select Reason']")
    protected WebElement elmntAppointmentReasonDropdowm;

    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"Confirm Appointment\"] | //android.widget.Button[@text=\"Confirm Appointment\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Confirm Appointment']")
    protected WebElement elmntConfirmAppointment;

    // 8.8.1 publishes the terms toggle as an empty-text android.widget.ToggleButton
    // [792,1848][892,1976] on the Confirm Appointment page; its tap opens the
    // Terms & Conditions dialog with Buttons 'I Agree' and 'Cancel'. 8.7.6
    // Switches stay first.
    @AndroidFindAll({
            @AndroidBy(xpath = "(//android.widget.Switch)[1]"),
            @AndroidBy(xpath = "(//android.widget.Switch)[2]"),
            @AndroidBy(xpath = "(//android.widget.ToggleButton)[1]")
    })
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeSwitch")
    protected WebElement toggleTermsAndConditions;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='I Agree']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='I Agree']")
    protected WebElement btntermsiagreebutton;
    @AndroidFindBy(xpath = "//android.widget.Button[@text='SEND APPOINTMENT REQUEST']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Send Appointment Request']")
    protected WebElement btnSendAppointmentRequest;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Payment Options']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Payment Options']")
    protected WebElement elmntPaymentOptions;

    @AndroidFindBy(xpath = "//android.widget.Image[@text='Book']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Appointments']")
    protected WebElement elmntAppointmentBookIcon;

    @AndroidFindBy(xpath = "//android.view.View[@text='Future']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Future']")
    protected WebElement elmntFutureTab;

    @AndroidFindBy(xpath = "//android.widget.Image[@text='pin']/following::android.widget.TextView[contains(@text,'Repeat prescriptions')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='pin']//following::XCUIElementTypeStaticText[@name='Repeat prescriptions']")
    protected WebElement elmntRepeatPrescriptions;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Book an Appointment with previously consulted doctor.']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='pin']//following::XCUIElementTypeStaticText[@name='Repeat prescriptions']")
    protected WebElement elmntBookAnAppointment;

    //android.widget.TextView[@text='Book an Appointment with previously consulted doctor.']

    @AndroidFindBy(xpath = "//android.widget.EditText")
    @iOSXCUITFindBy(id = "Contact Number *")
    protected WebElement txtContactNumber;

    @AndroidFindAll({
            @AndroidBy(xpath= "(//android.widget.TextView[@text='Pay Now:']/following-sibling::android.widget.TextView)[1]"),
            @AndroidBy(xpath= "(//android.widget.TextView[@text='Pay Now']/following-sibling::android.widget.TextView)[1]"),
    } )
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Pay Now']/following::XCUIElementTypeOther/XCUIElementTypeStaticText[contains(@name,'$')]")
    protected WebElement elmntAmountInPaymentOption;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text,'PAY NOW')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Pay Now']/following:: XCUIElementTypeButton[1]")
    protected WebElement btnPayNow;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'$')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'$')]")
    protected WebElement elmntAmount;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text,'Credit Card')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'$')]")
    protected WebElement elmntCreditCardOption;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Payment Checkout']")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Payment Checkout'])[1]")
    protected WebElement elmntPaymentCheckout;

    @AndroidFindBy(xpath = "(//android.widget.EditText)[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Card Number:']/following::XCUIElementTypeTextField[1]")
    protected WebElement txtCardNumber;

    @AndroidFindBy(xpath = "(//android.widget.EditText)[2]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Name On Card:']/following::XCUIElementTypeTextField[1]")
    protected WebElement txtCardName;

    @AndroidFindBy(xpath = "(//android.widget.EditText)[3]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='CVC:']/following::XCUIElementTypeTextField[1]")
    protected WebElement txtCVC;

    @AndroidFindBy(xpath = "//android.view.View[@text='MM']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='Expiry Date (MM)']/following-sibling::XCUIElementTypeOther[1]")
    protected WebElement drpExpiryMonth;

    @AndroidFindBy(xpath = "//android.view.View[@text='YY']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='Expiry Date (YY)']/following-sibling::XCUIElementTypeOther[1]")
    protected WebElement drpExpiryYear;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Submit']")
    @iOSXCUITFindBy(id = "Submit")
    protected WebElement btnSubmit;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Transaction Approved']")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Transaction Approved'])[2]")
    protected WebElement elmntTransactionApproved;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Next']")
    @iOSXCUITFindBy(id = "Next")
    protected WebElement btnNext;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Payment Staus: Approved')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Payment Staus:']/following-sibling::XCUIElementTypeStaticText[@name='Approved']")
    protected WebElement elmntStatusApproved;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='CONTINUE']")
    @iOSXCUITFindBy(id = "Continue")
    protected WebElement btnContinueInPayment;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Reason for cancellation*']/following::android.widget.EditText")
    @iOSXCUITFindBy(id = "//TODO")
    protected WebElement txtReasonForCancellation;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='CANCEL APPOINTMENT']")
    @iOSXCUITFindBy(id = "//TODO")
    protected WebElement btnCancelAppointment;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Confirmation']")
    @iOSXCUITFindBy(id = "//TODO")
    protected WebElement popUpConfirmation;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='YES']")
    @iOSXCUITFindBy(id = "//TODO")
    protected WebElement btnYes;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Appointment has been cancelled successfully.']")
    @iOSXCUITFindBy(id = "//TODO")
    protected WebElement popUpCancelledSuccessfully;

    @AndroidFindBy(xpath = "//TODO")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'20')]")
    protected WebElement elmntAppointmentDate;

    @iOSXCUITFindBy(id = "Done")
    protected WebElement btnDone;

    // ---------- Locators ----------

    private static final By APPT_SLOT_TIME_LOCATOR = By.xpath(
            "//android.widget.TextView[contains(@text,'AM') or contains(@text,'PM')]");
    private static final By APPT_NO_SLOTS_LOCATOR = By.xpath("//android.widget.TextView[@text='No slots available.']");
    private static final By APPT_PAGE_BUSY_LOCATOR = By.xpath(
            "//android.widget.ProgressBar | //*[contains(@text,'Please wait') or contains(@text,'Loading')]");

    // The footer the Appointments Future list publishes after its last row
    // (8.8.1: 'Book an Appointment with previously consulted doctor.'), used to
    // stop the Service-tab row search without matching a row.
    private static final By SERVICE_TAB_FOOTER = By.xpath(
            "//android.widget.TextView[@text='Book an Appointment with previously consulted doctor.']");

    String strButtonTextLocator = new StringBuilder()
            .append("//android.view.View[@text='")
            .append("<<TEXT>>").append("']").toString();

    String strVideoCallOptionsTextLocator = new StringBuilder()
            .append("//android.widget.RadioButton[@text='")
            .append("<<TEXT>>").append("']").toString();

    // 8.8.1 date/slot page header publishes the selected provider as a Button
    // with text (e.g. Button text='GP1 A1 L1' [7,170][383,260]); 8.7.6 used
    // content-desc.
    String strProviderTextLocator = new StringBuilder()
            .append("//android.widget.Button[@content-desc='")
            .append("<<TEXT>>").append("' or @text='")
            .append("<<TEXT>>").append("']").toString();

    String strButtonTextLocatorIOS = new StringBuilder()
            .append("//XCUIElementTypeButton[@name='")
            .append("<<TEXT>>").append("']").toString();

    String strCheckedTextLocator = new StringBuilder()
            .append("//android.widget.CheckedTextView[@text='")
            .append("<<TEXT>>").append("']").toString();

    String strTextViewLocator = new StringBuilder()
            .append("//android.widget.TextView[@text='")
            .append("<<TEXT>>").append("']").toString();

    String strStaticTextLocatorIOS = new StringBuilder()
            .append("//XCUIElementTypeStaticText[@name='")
            .append("<<TEXT>>").append("']").toString();

    String strLocationLocator = new StringBuilder()
            .append("//android.widget.TextView[@text='")
            .append("<<LOCATION>>").append("']").toString();

    String strLocationLocator1 = new StringBuilder()
            .append("//android.view.View/android.widget.TextView[@text='")
            .append("<<LOCATION>>").append("']").toString();

    String VeriflyLocation = new StringBuilder()
            .append("//android.widget.TextView[@text='")
            .append("<<LOCATION>>").append("']").toString();

    String strBannerMessage = new StringBuilder()
            .append("//android.view.View[@text='")
            .append("<<BANNERMESSAGE>>").append("']").toString();
    String strLocationLocatorIOS = new StringBuilder()
            .append("//XCUIElementTypeImage[@name='cart']/preceding::XCUIElementTypeStaticText[@name='")
            .append("<<LOCATION>>").append("'][1]").toString();

    // 8.8.1 (appium-mcp probe 2026-12-19): the reason dialog publishes the
    // options as CheckBoxes with their captions (e.g. 'A New Issue'), while the
    // workbook reason key carries 'A new issue' - compare case-insensitively so
    // the app's own caption casing cannot hide the expected option.
    String strRadioButtonTextLocator = new StringBuilder()
            .append("(//android.widget.CheckBox[translate(@text,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')='")
            .append("<<TEXT>>").append("']//android.widget.TextView)[2]").toString();

    //    (//android.widget.CheckBox[@text='A new issue']//android.widget.TextView)[1]

    String strOtherTextLocatorIOS = new StringBuilder()
            .append("//XCUIElementTypeSwitch[@name='")
            .append("<<TEXT>>").append("']").toString();

    String strVisitAppointmentDetailsLocator = new StringBuilder()
            .append("(//android.widget.TextView[@text='")
            .append("<<DATE>>")
            .append("']//following-sibling::android.view.View//following-sibling::android.widget.TextView[contains(@text,'")
            .append("<<STATUS>>")
            .append("')]//ancestor::android.view.View//following-sibling::android.widget.TextView[contains(@text,'")
            .append("<<PROVIDER>>")
            .append("')]//following-sibling::android.widget.TextView[contains(@text,'")
            .append("<<LOCATION>>")
            .append("')]//following-sibling::android.widget.TextView[contains(@text,'")
            .append("<<PAYMENTSTATUS>>")
            .append("')]//following-sibling::android.widget.TextView[contains(@text,'")
            .append("<<REASON>>")
            .append("')])[1]").toString();

    //android.widget.TextView[@text='10 Apr 2024 08:00 AM']
    // following-sibling::android.view.View//following-sibling::android.widget.TextView[contains(@text,'Approved')]
    // ancestor::android.view.View//following-sibling::android.widget.TextView[contains(@text,'GP2WHITE')]
    // following-sibling::android.widget.TextView[contains(@text,'Automation1_Loc1')]
    // following-sibling::android.view.View[contains(@text,'Duration: 15 Minutes')]
    // following-sibling::android.widget.TextView[contains(@text,'A new issue')]

    String strVisitAppointmentDetailsLocatorIOS = new StringBuilder()
            .append("//XCUIElementTypeStaticText[@name='")
            .append("<<DATE>>")
            .append("']/following::XCUIElementTypeStaticText[@name='")
            .append("<<STATUS>>")
            .append("']/following::XCUIElementTypeStaticText[@name='")
            .append("<<PROVIDER>>")
            .append("']/following::XCUIElementTypeStaticText[@name='")
            .append("<<LOCATION>>")
            .append("']/following::XCUIElementTypeStaticText[contains(@name,'")
            .append("<<PAYMENTSTATUS>>")
            .append("')]/following::XCUIElementTypeStaticText[@name='")
            .append("<<REASON>>")
            .append("']").toString();

    String strPhoneAppointmentDetailsLocator = new StringBuilder()
            .append("(//android.widget.TextView[@text='")
            .append("<<DATE>>")
            .append("']//following-sibling::android.view.View//following-sibling::android.widget.TextView[contains(@text,'")
            .append("<<STATUS>>")
            .append("')]//ancestor::android.view.View//following-sibling::android.widget.TextView[contains(@text,'")
            .append("<<PROVIDER>>")
            .append("')]//following-sibling::android.widget.TextView[contains(@text,'")
            .append("<<LOCATION>>")
            .append("')]//following-sibling::android.widget.TextView[contains(@text,'")
            .append("<<PAYMENTSTATUS>>")
            .append("')]//following-sibling::android.widget.TextView[contains(@text,'")
            .append("<<REASON>>")
            .append("')])[1]").toString();

    //android.widget.TextView[@text='10 Apr 2024 10:00 AM']
    //following-sibling::android.view.View//following-sibling::android.widget.TextView[contains(@text,'Approved')]
    //ancestor::android.view.View//following-sibling::android.widget.TextView[contains(@text,'Phone Appointment')]
    //following-sibling::android.widget.TextView[contains(@text,'GP2WHITE')]
    //following-sibling::android.widget.TextView[contains(@text,'Automation1_Loc1')]
    //following-sibling::android.view.View[contains(@text,'Duration: 30 Minutes')]
    //following-sibling::android.widget.TextView[contains(@text,'A new issue')]

    String strPhoneAppointmentDetailsLocatorIOS = new StringBuilder()
            .append("//XCUIElementTypeStaticText[@name='")
            .append("<<DATE>>")
            .append("']/following::XCUIElementTypeStaticText[@name='")
            .append("<<STATUS>>")
            .append("']/following::XCUIElementTypeStaticText[@name='")
            .append("<<PHONE>>")
            .append("']/following::XCUIElementTypeStaticText[@name='")
            .append("<<PROVIDER>>")
            .append("']/following::XCUIElementTypeStaticText[@name='")
            .append("<<LOCATION>>")
            .append("']/following::XCUIElementTypeStaticText[contains(@name,'")
            .append("<<PAYMENTSTATUS>>")
            .append("')]/following::XCUIElementTypeStaticText[@name='")
            .append("<<REASON>>")
            .append("']").toString();

    public static By elmntAppointmentDetails = null;

    private static final By DATE_STRIP_CHIPS = By.xpath(
            "//android.view.View[starts-with(@text,'January ') or starts-with(@text,'February ') or starts-with(@text,'March ') or starts-with(@text,'April ') or starts-with(@text,'May ') or starts-with(@text,'June ') or starts-with(@text,'July ') or starts-with(@text,'August ') or starts-with(@text,'September ') or starts-with(@text,'October ') or starts-with(@text,'November ') or starts-with(@text,'December ')]");
    private static final By APPOINTMENT_TYPE_IMAGES = By.xpath(
            "//android.widget.Image[@text='Visit' or @text='Phone' or @text='Video']");
    private static final String strServiceRowLocator =
            "(//android.widget.TextView[@text=<<DATE>>]/ancestor::android.view.View["
                    + ".//android.widget.TextView[contains(translate(@text,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),<<STATUS>>)]"
                    + " and .//android.widget.TextView[contains(translate(@text,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),<<PROVIDER>>)]"
                    + " and .//android.widget.TextView[contains(translate(@text,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),<<LOCATION>>)]"
                    + " and .//android.widget.TextView[contains(translate(@text,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),<<PAYMENTSTATUS>>)]"
                    + " and .//android.widget.TextView[contains(translate(@text,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),<<REASON>>)]"
                    + "][1]/android.widget.TextView[@text=<<DATE>>])";

    private static final By ALEX_LOADING = By.xpath("//android.widget.Image[@text='Loading...']");
    private static final By ALEX_REASON = By.xpath("//android.widget.EditText[@resource-id='reasonAutoComplete']");
    private static final By ALEX_CONTINUE = By.xpath("//android.widget.Button[starts-with(@text,'CONTINUE')]");
    /** Only shown when the practice has a pre-screening question, and not on every booking. */
    private static final By ALEX_PRE_SCREENING_NO = By.xpath(
            "//*[@text='Do any of these apply to you?']/following::android.widget.Button[contains(@text,'NO')]");
    private static final By ALEX_FIND_TITLE = By.xpath("//android.widget.TextView[@text='Find an Appointment']");
    private static final By ALEX_SELECT_TIME = By.xpath("//android.widget.TextView[@text='Select appointment type']");
    private static final By ALEX_NO_TIMES = By.xpath("//android.widget.TextView[contains(@text,'no available appointments')]");
    private static final By ALEX_LEAVE_BOOKING = By.xpath("//android.widget.Button[@text='Book Appointment']");
    private static final By ALEX_HEADER_WITH_DATE = By.xpath("//android.widget.TextView[contains(@text,'Date:')]");
    private static final By ALEX_FREE_DATES = By.xpath(
            "//android.widget.ToggleButton[contains(@text,'/20') and @enabled='true']");
    private static final By ALEX_FIRST_TIME = By.xpath(
            "(//android.widget.TextView[@text='Select appointment type']/following::android.widget.TextView"
                    + "[contains(@text,':') and (contains(@text,' AM') or contains(@text,' PM'))])[1]");
    private static final String strAlexFirstTimeOfProviderLocator =
            "(//android.widget.TextView[@text='<<TEXT>>']/following::android.widget.TextView"
                    + "[contains(@text,':') and (contains(@text,' AM') or contains(@text,' PM'))])[1]";
    private static final By ALEX_ALL_TEXTS = By.xpath("//android.widget.TextView[@text!='']");
    private static final By ALEX_EARLIEST_TITLE = By.xpath("//android.widget.TextView[@text='Earliest Appointments']");
    /** The four texts of the first earliest card: time, date, location, provider. */
    private static final String strAlexEarliestCardLocator =
            "(//android.widget.TextView[@text='Earliest Appointments']/following::android.widget.TextView[@text!=''])[<<TEXT>>]";
    private static final String strAlexEarliestTypeLocator =
            "(//android.widget.TextView[@text='Earliest Appointments']/following::android.widget.TextView[@text='<<TEXT>>'])[1]";
    private static final By ALEX_EARLIEST_BOOK = By.xpath("(//android.widget.Button[starts-with(@text,'Book ')"
            + " and not(contains(@text,'Appointment'))])[1]");
    private static final By ALEX_VIEW_MONTH = By.xpath("//android.widget.Button[starts-with(@text,'VIEW MONTH')]");
    /** The arrows beside the month's name have no text; the last one goes to the next month. */
    private static final By ALEX_NEXT_MONTH = By.xpath("(//android.widget.Button[@text=''])[last()]");
    private static final By ALEX_DAY_IS_FULL = By.xpath(
            "//android.widget.TextView[contains(@text,'exceeded the maximum number of appointments')]");
    private static final By ALEX_DAY_IS_FULL_OK = By.xpath(
            "//android.widget.TextView[contains(@text,'exceeded the maximum number of appointments')]"
                    + "/following::android.widget.Button[@text='OK']");
    private static final String strAlexDateLocator = "//android.widget.ToggleButton[@text='<<TEXT>>']";
    private static final String strAlexReasonOptionLocator = "//android.view.View[@text='<<TEXT>>']";
    private static final String strAlexCheckBoxLocator = "//android.widget.CheckBox[@text='<<TEXT>>']";
    private static final By ALEX_CONFIRM_TITLE = By.xpath("//android.widget.TextView[@text='Confirm Appointment']");
    private static final By ALEX_TERMS_BOX = By.xpath("//android.widget.CheckBox");
    private static final By ALEX_TERMS_AGREE = By.xpath("//android.widget.Button[@text='I AGREE']");
    private static final By ALEX_PAY_AT_HEALTH_CENTRE = By.xpath("//android.widget.Button[@text='PAY AT HEALTH CENTRE']");
    private static final By ALEX_BOOKED_TITLE = By.xpath("//android.widget.TextView[@text='Appointment Confirmed']");
    private static final By ALEX_GO_TO_APPOINTMENTS = By.xpath("//android.widget.Button[@text='GO TO APPOINTMENTS']");

    // ---------- Functions ----------

    public boolean verifyFutureAndPastTab() {
        waitForElement(elmntAppointments);
        waitForElement(elmntFuture);
        takeScreenshot(driver);
        return verifyElement(elmntFuture) && verifyElement(elmntPast);
    }

    public void tapTabInBookAppointment(String strTab) {
        waitForElement(elmntAppointments);
        WebElement elmntTab = waitForElement(By.xpath(strButtonTextLocator.replace("<<TEXT>>", strTab)));
        click(elmntTab);
    }

    public void tapBookAppointmentButton() {
        waitForElement(elmntAppointments);
        waitForElement(elmntFuture);
        click(elmntFuture);
        waitForElementIgnoreStale(btnBookAppointment);
        waitForSecond(5);
        click(btnBookAppointment);
    }

    public void selectLocation(String strLocation) {
        waitForSecond(10);
        System.out.println("Location: " + strLocation);
        attachStepLog("Location", strLocation);
        waitForElement(elmntSelectLocation);
        // 8.8.1 (appium-mcp probe 2026-12-19): the practice locations are
        // TextViews (e.g. Automation1_Loc1) and both old xpaths match the same
        // node; one click opens the Appointment Policy dialog, after which that
        // TextView is hidden, so the second branch (which waited for the same
        // hidden node) timed out. Locate once: first the 8.7.6 xpath, else the
        // second one, then click the located control once.
        By locator = By.xpath(strLocationLocator.replace("<<LOCATION>>", strLocation));
        if (!verifyElement(locator)) {
            locator = By.xpath(strLocationLocator1.replace("<<LOCATION>>", strLocation));
        }
        if (verifyElement(locator)) {
            WebElement elmntLocation = waitForElement(locator);
            click(elmntLocation);
        }
    }

    public void VerifyBannerMessage(String strBannerMessages) {
        System.out.println("Location: " + strBannerMessages);
        attachStepLog("Location", strBannerMessages);
        waitForSecond(4);
        String data="information circle outline "+strBannerMessages.concat(strExecutionID);
        WebElement elmntBannerMessage = waitForElement(By.xpath(strBannerMessage.replace("<<BANNERMESSAGE>>", data)));
        System.out.println("elmntBannerMessage  ::"+elmntBannerMessage);
      verifyElement(elmntBannerMessage);
    }

    public void VerifyAllLocationDisplayed(List<String> strLocationDetails) {
        System.out.println("Location: " + strLocationDetails);

    WebElement elmntLocation1 = waitForElement(By.xpath(VeriflyLocation.replace("<<LOCATION>>",strLocationDetails.get(0))));
    verifyElement(elmntLocation1);

        WebElement elmntLocation2= waitForElement(By.xpath(VeriflyLocation.replace("<<LOCATION>>",strLocationDetails.get(5))));
        verifyElement(elmntLocation2);

        WebElement elmntLocation3= waitForElement(By.xpath(VeriflyLocation.replace("<<LOCATION>>",strLocationDetails.get(6))));
        verifyElement(elmntLocation3);
    }

    public boolean VerifydefaultLocationDisplayed(List<String> strLocationDetails) {
        boolean blresults=false;
        boolean blresults1=false;
        boolean blresults2=false;
        System.out.println("Location: " + strLocationDetails);

            WebElement elmntLocation1 = waitForElement(By.xpath(VeriflyLocation.replace("<<LOCATION>>", strLocationDetails.get(0))));
            blresults=verifyElement(elmntLocation1);

            WebElement elmntLocation2 = waitForElement(By.xpath(VeriflyLocation.replace("<<LOCATION>>", strLocationDetails.get(5))));
            blresults1=!verifyElement(elmntLocation2);

            WebElement elmntLocation3 = waitForElement(By.xpath(VeriflyLocation.replace("<<LOCATION>>", strLocationDetails.get(6))));
            blresults2=!verifyElement(elmntLocation3);

        return blresults && blresults1 && blresults2 ;

    }

    public void selectAppointmentsPolicy() {

        waitForElement(elmntSelectAppointmentPolicy);
        verifyElement(elmntSelectAppointmentPolicy);
        waitForElement(elmntSelectAppointmentPolicyText);
        verifyElement(elmntSelectAppointmentPolicyText);
        waitForElement(elmntSelectAppointmentPolicyOkButton);
        click(elmntSelectAppointmentPolicyOkButton);

    }

    public void tapNoInAppointmentPreScreening() {
        waitForSecond(5);
        waitForElement(elmntAppointmentPreScreening);
        waitForSecond(3);
        waitForElement(btnNO);
        click(btnNO);
    }

    public void VerifyAppointmentPreScreeningNotDisplayed() {
        waitForSecond(5);
        if (!verifyElement(elmntAppointmentPreScreening)) {
          System.out.println("Appointment Prescreening Not Displayed");
        }
    }

    public void selectProvider(String strProvider) {
        System.out.println("Provider: " + strProvider);
        attachStepLog("Provider", strProvider);
        waitForElement(elmntSelectProvider);
        WebElement elmntProvider = waitForElement(By.xpath(strTextViewLocator.replace("<<TEXT>>", strProvider)));
        click(elmntProvider);
    }

    private By dateStripChipsLocator() {
        return DATE_STRIP_CHIPS;
    }

    private List<WebElement> findDateStripChips() {
        try {
            return driver.findElements(dateStripChipsLocator());
        } catch (RuntimeException e) {
            return java.util.Collections.emptyList();
        }
    }

    private boolean isDateChipFullyShown(WebElement chip, List<WebElement> chips) {
        try {
            if (!chip.isDisplayed()) {
                return false;
            }
            int maxWidth = 0;
            for (WebElement c : chips) {
                try {
                    maxWidth = Math.max(maxWidth, c.getSize().getWidth());
                } catch (RuntimeException ignored) {
                    // chip went stale while the strip was animating
                }
            }
            int chipWidth = chip.getSize().getWidth();
            return maxWidth > 0 && chipWidth >= (maxWidth * 7) / 10;
        } catch (RuntimeException e) {
            return false;
        }
    }

    private WebElement findFullyShownDateChip(By chipLocator) {
        List<WebElement> chips = findDateStripChips();
        try {
            for (WebElement chip : driver.findElements(chipLocator)) {
                if (isDateChipFullyShown(chip, chips)) {
                    return chip;
                }
            }
        } catch (RuntimeException ignored) {
            // page re-rendering
        }
        return null;
    }

    private boolean swipeDateStripLeft() {
        List<WebElement> chips = findDateStripChips();
        int minX = Integer.MAX_VALUE;
        int maxX = 0;
        int minY = Integer.MAX_VALUE;
        int maxY = 0;
        for (WebElement chip : chips) {
            try {
                org.openqa.selenium.Rectangle r = chip.getRect();
                if (r.getWidth() <= 0 || r.getHeight() <= 0) {
                    continue;
                }
                minX = Math.min(minX, r.getX());
                maxX = Math.max(maxX, r.getX() + r.getWidth());
                minY = Math.min(minY, r.getY());
                maxY = Math.max(maxY, r.getY() + r.getHeight());
            } catch (RuntimeException ignored) {
                // chip went stale while the strip was animating
            }
        }
        if (maxX == 0 || minX == Integer.MAX_VALUE) {
            System.out.println("[appt-date] no date-strip chips found to compute the horizontal swipe bounds");
            return false;
        }
        Dimension screen = driver.manage().window().getSize();
        int y = (minY + maxY) / 2;
        int fromX = Math.max(0, Math.min(maxX, screen.getWidth()) - 60);
        int toX = Math.min(screen.getWidth() - 1, Math.max(0, minX + 60));
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), fromX, y));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), toX, y));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        ((org.openqa.selenium.remote.RemoteWebDriver) driver).perform(java.util.Collections.singletonList(swipe));
        System.out.println("[appt-date] swiped the date strip left from (" + fromX + "," + y + ") to (" + toX + "," + y
                + ") (chips x=" + minX + ".." + maxX + ", y=" + minY + ".." + maxY + ")");
        waitForSecond(1);
        return true;
    }

    // 8.8.1 MMH-881 shared fix 2: date/time scenario-context helpers.
    private LocalDate resolveStartDate(String strFutureDate) {
        // Same DateUtil resolution of the workbook Future_Date directive as
        // before, asked in ISO form so day-by-day arithmetic is exact.
        String iso = DateUtil.getDate(strFutureDate, "yyyy-MM-dd");
        try {
            return LocalDate.parse(iso.trim());
        } catch (RuntimeException e) {
            throw new IllegalStateException("Could not resolve the workbook Future_Date directive to a calendar date (resolved value '"
                    + iso + "')", e);
        }
    }

    private LocalDate requireChosenAppointmentDate() {
        if (chosenAppointmentDate == null) {
            throw new IllegalStateException("No appointment date is stored in the scenario context - selectAppointmentDateAndSlot/selectAppointmentDate must choose the date before the appointment is verified");
        }
        return chosenAppointmentDate;
    }

    private void waitForDateStripAppear(long timeoutMs) {
        long start = System.currentTimeMillis();
        while (System.currentTimeMillis() - start < timeoutMs) {
            if (!findDateStripChips().isEmpty()) {
                return;
            }
            pauseAppt(400L);
        }
        throw new IllegalStateException("The booking date strip did not appear on the appointment date page");
    }

    private String dateStripSignature(List<WebElement> chips) {
        StringBuilder sb = new StringBuilder();
        for (WebElement chip : chips) {
            try {
                org.openqa.selenium.Rectangle r = chip.getRect();
                sb.append(chip.getText().trim()).append('@').append(r.getX()).append(',').append(r.getY())
                        .append('+').append(r.getWidth()).append(';');
            } catch (RuntimeException ignored) {
                // chip went stale while reading the strip
            }
        }
        return sb.toString();
    }

    // Bounded strip scroll (same runtime chip bounds as Job E) until the chip
    // with the visible text chipText is fully shown; swipeBudget bounds the
    // total left swipes over the whole search.
    private WebElement locateDateChipInStrip(String chipText, int[] swipeBudget) {
        By dateChip = By.xpath(strButtonTextLocator.replace("<<TEXT>>", chipText));
        long directUntil = System.currentTimeMillis() + 3000L;
        while (System.currentTimeMillis() < directUntil) {
            WebElement chip = findFullyShownDateChip(dateChip);
            if (chip != null) {
                return chip;
            }
            if (!findDateStripChips().isEmpty()) {
                // the strip is rendered but the target chip is off screen or clipped: scroll to it
                break;
            }
            pauseAppt(300L);
        }
        while (swipeBudget[0] > 0) {
            String before = dateStripSignature(findDateStripChips());
            if (!swipeDateStripLeft()) {
                break;
            }
            swipeBudget[0]--;
            pauseAppt(500L);
            List<WebElement> afterChips = findDateStripChips();
            WebElement chip = findFullyShownDateChip(dateChip);
            if (chip != null) {
                System.out.println("[appt-date] date chip '" + chipText + "' fully visible after a left swipe");
                return chip;
            }
            if (before.equals(dateStripSignature(afterChips))) {
                System.out.println("[appt-date] date strip did not move further left - stopping the strip scroll");
                break;
            }
        }
        return null;
    }

    private boolean isDateChipSelected(String chipText) {
        By dateChip = By.xpath(strButtonTextLocator.replace("<<TEXT>>", chipText));
        try {
            for (WebElement chip : driver.findElements(dateChip)) {
                try {
                    if (chip.isDisplayed() && "true".equalsIgnoreCase(chip.getAttribute("selected"))) {
                        return true;
                    }
                } catch (RuntimeException ignored) {
                    // chip re-rendering
                }
            }
        } catch (RuntimeException ignored) {
            // page re-rendering
        }
        return false;
    }

    private boolean waitForDateChipSelected(String chipText, long timeoutMs) {
        long start = System.currentTimeMillis();
        while (System.currentTimeMillis() - start < timeoutMs) {
            if (isDateChipSelected(chipText)) {
                return true;
            }
            pauseAppt(400L);
        }
        return isDateChipSelected(chipText);
    }

    private List<WebElement> displayedElements(By locator) {
        List<WebElement> displayed = new ArrayList<>();
        try {
            for (WebElement element : driver.findElements(locator)) {
                try {
                    if (element.isDisplayed()) {
                        displayed.add(element);
                    }
                } catch (RuntimeException ignored) {
                    // element went stale while the WebView re-rendered
                }
            }
        } catch (RuntimeException ignored) {
            // page unavailable during a transition
        }
        return displayed;
    }

    private boolean isAnyDisplayed(By locator) {
        return !displayedElements(locator).isEmpty();
    }

    private static class DatePageSnapshot {
        String selectedDateChip = "";
        final List<String> visibleTabs = new ArrayList<>();
        String selectedTab = "";
        final List<String> slotTimes = new ArrayList<>();
        final List<String> slotIconTypes = new ArrayList<>();
        boolean noSlotsShown = false;
        boolean busy = false;

        boolean isPageReady() {
            return !visibleTabs.isEmpty() || noSlotsShown || !slotTimes.isEmpty();
        }

        boolean hasTab(String type) {
            for (String tab : visibleTabs) {
                if (tab.equalsIgnoreCase(type)) {
                    return true;
                }
            }
            return false;
        }

        boolean isTabSelected(String type) {
            return selectedTab != null && selectedTab.equalsIgnoreCase(type);
        }

        String tabsSummary() {
            if (visibleTabs.isEmpty()) {
                return busy ? "loading" : "none";
            }
            StringBuilder sb = new StringBuilder();
            for (String tab : visibleTabs) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(tab);
                if (tab.equalsIgnoreCase(selectedTab)) {
                    sb.append("*");
                }
            }
            return sb.toString();
        }

        String signature() {
            return "selectedDate=" + selectedDateChip
                    + "|tabs=" + String.join(",", visibleTabs)
                    + "|selectedTab=" + selectedTab
                    + "|slots=" + String.join(",", slotTimes)
                    + "|icons=" + String.join(",", slotIconTypes)
                    + "|noSlots=" + noSlotsShown
                    + "|busy=" + busy;
        }

        String describe() {
            return "tabs=[" + tabsSummary() + "], slots=" + slotTimes.size()
                    + (slotTimes.isEmpty() ? "" : " (first " + slotTimes.get(0) + ")")
                    + (noSlotsShown ? ", 'No slots available.' shown" : "")
                    + (busy ? ", loading state shown" : "");
        }
    }

    private DatePageSnapshot readDatePageSnapshot() {
        DatePageSnapshot snap = new DatePageSnapshot();
        for (WebElement chip : findDateStripChips()) {
            try {
                if ("true".equalsIgnoreCase(chip.getAttribute("selected"))) {
                    snap.selectedDateChip = chip.getText().trim();
                    break;
                }
            } catch (RuntimeException ignored) {
                // chip re-rendering
            }
        }
        for (String type : new String[]{"Visit", "Phone", "Video"}) {
            List<WebElement> tabs = displayedElements(By.xpath(strButtonTextLocator.replace("<<TEXT>>", type)));
            if (!tabs.isEmpty()) {
                snap.visibleTabs.add(type);
                for (WebElement tab : tabs) {
                    try {
                        if ("true".equalsIgnoreCase(tab.getAttribute("selected"))) {
                            snap.selectedTab = type;
                        }
                    } catch (RuntimeException ignored) {
                        // tab re-rendering
                    }
                }
            }
        }
        for (WebElement slot : displayedElements(APPT_SLOT_TIME_LOCATOR)) {
            try {
                String text = slot.getText();
                if (text != null && !text.trim().isEmpty()) {
                    snap.slotTimes.add(text.trim());
                }
            } catch (RuntimeException ignored) {
                // slot re-rendering
            }
        }
        for (WebElement icon : displayedElements(APPOINTMENT_TYPE_IMAGES)) {
            try {
                String text = icon.getText();
                if (text != null && !text.trim().isEmpty() && !snap.slotIconTypes.contains(text.trim())) {
                    snap.slotIconTypes.add(text.trim());
                }
            } catch (RuntimeException ignored) {
                // icon re-rendering
            }
        }
        snap.noSlotsShown = isAnyDisplayed(APPT_NO_SLOTS_LOCATOR);
        snap.busy = isAnyDisplayed(APPT_PAGE_BUSY_LOCATOR);
        return snap;
    }

    // After tapping a date chip wait until the slot/type area is rendered for
    // the chosen date and its content stayed stable (same signature) for a
    // settle window, so a stale tree from the previous date is not read.
    private DatePageSnapshot waitForDatePageSettled(long clickedAt, long timeoutMs) {
        long start = System.currentTimeMillis();
        DatePageSnapshot last = readDatePageSnapshot();
        String lastSig = last.signature();
        long stableSince = System.currentTimeMillis();
        while (System.currentTimeMillis() - start < timeoutMs) {
            pauseAppt(450L);
            DatePageSnapshot snap = readDatePageSnapshot();
            last = snap;
            String sig = snap.signature();
            long now = System.currentTimeMillis();
            if (sig.equals(lastSig)) {
                boolean minAfterClick = (now - clickedAt) >= DATE_PAGE_SETTLE_MIN_AFTER_CLICK_MS;
                boolean stableEnough = (now - stableSince) >= DATE_PAGE_SETTLE_STABLE_MS;
                if (snap.isPageReady() && minAfterClick && stableEnough) {
                    return snap;
                }
            } else {
                lastSig = sig;
                stableSince = now;
            }
        }
        return last;
    }

    // After tapping an appointment-type tab wait until that tab is selected
    // and the slot area for that type settled: slot time TextViews or the
    // 'No slots available.' marker; when the app publishes per-slot type icons
    // they must match the requested type (guards against the previous type's
    // slots still being shown).
    private DatePageSnapshot waitForTypeSlotResult(String type, long clickedAt, long timeoutMs) {
        long start = System.currentTimeMillis();
        DatePageSnapshot last = null;
        String lastSig = null;
        long stableSince = System.currentTimeMillis();
        while (System.currentTimeMillis() - start < timeoutMs) {
            DatePageSnapshot snap = readDatePageSnapshot();
            last = snap;
            String sig = snap.signature();
            long now = System.currentTimeMillis();
            boolean selected = snap.hasTab(type) && snap.isTabSelected(type);
            boolean slotsReady = !snap.slotTimes.isEmpty() || snap.noSlotsShown;
            boolean iconMismatch = false;
            if (!snap.slotTimes.isEmpty() && !snap.slotIconTypes.isEmpty()) {
                iconMismatch = !containsIgnoreCase(snap.slotIconTypes, type);
            }
            if (selected && slotsReady && !iconMismatch && (now - clickedAt) >= TYPE_RESULT_MIN_AFTER_CLICK_MS) {
                if (sig.equals(lastSig)) {
                    if ((now - stableSince) >= TYPE_RESULT_STABLE_MS) {
                        return snap;
                    }
                } else {
                    lastSig = sig;
                    stableSince = now;
                }
            } else {
                lastSig = sig;
                stableSince = now;
            }
            pauseAppt(450L);
        }
        return last != null ? last : readDatePageSnapshot();
    }

    private static boolean containsIgnoreCase(List<String> values, String wanted) {
        for (String value : values) {
            if (value != null && value.equalsIgnoreCase(wanted)) {
                return true;
            }
        }
        return false;
    }

    // MMH-881 shared fix 2 (brief 21 Dec 2026): start at the workbook's date
    // (DateUtil-resolved Future_Date directive) and move forward day by day
    // (bounded: DATE_SEARCH_WINDOW_DAYS days inclusive) until the requested
    // appointment type (Visit / Phone / Video) has a free slot on the
    // provider's date page; select that date and its first free slot, then
    // Continue. Stores the actually chosen date and time slot in scenario
    // context (chosenAppointmentDate + strTimeSlot) for the confirm-details
    // and Service-tab checks. A day fails when the requested type tab is not
    // offered that day or shows no free slot for it.
    public void selectAppointmentDateAndSlot(String strProvider, String strFutureDate, String strAppointment) {
        chosenAppointmentDate = null;
        strTimeSlot = null;
        String requestedType = strAppointment == null ? "" : strAppointment.trim();
        waitForElement(By.xpath(strProviderTextLocator.replace("<<TEXT>>", strProvider)));
        LocalDate startDate = resolveStartDate(strFutureDate);
        LocalDate endDate = startDate.plusDays(DATE_SEARCH_WINDOW_DAYS);
        System.out.println("[appt-search] searching appointment type '" + requestedType + "' day by day from "
                + startDate + " to " + endDate + " inclusive (window " + (DATE_SEARCH_WINDOW_DAYS + 1)
                + " days), provider=" + strProvider);
        waitForDateStripAppear(20000L);
        int[] swipeBudget = {DATE_SEARCH_MAX_SWIPES};
        List<String> examined = new ArrayList<>();
        for (int offset = 0; offset <= DATE_SEARCH_WINDOW_DAYS; offset++) {
            LocalDate day = startDate.plusDays(offset);
            String chipText = day.format(DATE_CHIP_FORMAT);
            By dateChip = By.xpath(strButtonTextLocator.replace("<<TEXT>>", chipText));
            WebElement chip = locateDateChipInStrip(chipText, swipeBudget);
            if (chip == null) {
                String note = day + " (" + chipText + "): date chip not reachable in the date strip";
                examined.add(note);
                System.out.println("[appt-search] day " + (offset + 1) + " " + note
                        + " - later dates are further right, stopping the day-by-day search");
                break;
            }
            click(chip);
            long clickedAt = System.currentTimeMillis();
            if (!waitForDateChipSelected(chipText, DATE_CHIP_SELECTED_TIMEOUT_MS)) {
                WebElement retryChip = findFullyShownDateChip(dateChip);
                if (retryChip != null) {
                    System.out.println("[appt-search] date chip '" + chipText
                            + "' was not selected after the first tap - tapping it once more");
                    click(retryChip);
                    clickedAt = System.currentTimeMillis();
                }
                if (!waitForDateChipSelected(chipText, 6000L)) {
                    throw new IllegalStateException("Appointment date chip '" + chipText
                            + "' did not become selected after clicking it; cannot search for " + requestedType
                            + " from " + startDate + " to " + endDate + ". Examined: " + examined);
                }
            }
            DatePageSnapshot daySnap = waitForDatePageSettled(clickedAt, DATE_PAGE_READY_TIMEOUT_MS);
            System.out.println("[appt-search] day " + (offset + 1) + " " + day + " '" + chipText
                    + "' selectedDate='" + daySnap.selectedDateChip + "' -> " + daySnap.describe());
            if (!daySnap.hasTab(requestedType)) {
                String note = day + ": " + requestedType + " tab not offered (" + daySnap.describe() + ")";
                examined.add(note);
                System.out.println("[appt-search] day " + (offset + 1) + " " + day + ": requested type tab '"
                        + requestedType + "' not offered - moving to the next day");
                continue;
            }
            List<WebElement> tabs = displayedElements(By.xpath(strButtonTextLocator.replace("<<TEXT>>", requestedType)));
            if (tabs.isEmpty()) {
                String note = day + ": " + requestedType + " tab disappeared before it could be tapped";
                examined.add(note);
                System.out.println("[appt-search] day " + (offset + 1) + " " + day + ": " + note);
                continue;
            }
            click(tabs.get(0));
            long typeClickedAt = System.currentTimeMillis();
            DatePageSnapshot typeSnap = waitForTypeSlotResult(requestedType, typeClickedAt, TYPE_RESULT_TIMEOUT_MS);
            boolean slotsFound = typeSnap.hasTab(requestedType) && typeSnap.isTabSelected(requestedType)
                    && !typeSnap.slotTimes.isEmpty()
                    && (typeSnap.slotIconTypes.isEmpty() || containsIgnoreCase(typeSnap.slotIconTypes, requestedType));
            if (!slotsFound) {
                String note = day + ": " + requestedType + " has no free slot (" + typeSnap.describe() + ")";
                examined.add(note);
                System.out.println("[appt-search] day " + (offset + 1) + " " + day + ": no free " + requestedType
                        + " slot (" + typeSnap.describe() + ") - moving to the next day");
                continue;
            }
            chosenAppointmentDate = day;
            System.out.println("[appt-search] FOUND free " + requestedType + " slot on " + day + " '" + chipText
                    + "' after " + (offset + 1) + " day(s) searched (first slot " + typeSnap.slotTimes.get(0) + ")");
            selectFirstVisibleSlotAndContinue();
            System.out.println("[appt-search] CHOSEN date=" + chosenAppointmentDate + " chip='" + chipText
                    + "' time=" + strTimeSlot + " type=" + requestedType + " (workbook start date " + startDate + ")");
            return;
        }
        throw new IllegalStateException("No available slot for appointment type '" + requestedType + "' on provider "
                + strProvider + " from " + startDate + " to " + endDate + " (" + (DATE_SEARCH_WINDOW_DAYS + 1)
                + " days searched). Per-day result: " + examined);
    }

    // Kept for existing callers: picks exactly the workbook date chip (no
    // day-by-day search) and records that date in the scenario context so the
    // checks still verify the chosen date; the Android appointment steps use
    // selectAppointmentDateAndSlot.
    public void selectAppointmentDate(String strProvider, String strFutureDate) {
        waitForElement(By.xpath(strProviderTextLocator.replace("<<TEXT>>", strProvider)));
        verifyElementWithoutWait(elmntVisit);
        chosenAppointmentDate = null;
        strTimeSlot = null;
        LocalDate baseDate = resolveStartDate(strFutureDate);
        String strDateValue = baseDate.format(DATE_CHIP_FORMAT);
        System.out.println("DATE: " + strDateValue);
        waitForDateStripAppear(20000L);
        int[] swipeBudget = {DATE_STRIP_MAX_SWIPES};
        WebElement elmntDate = locateDateChipInStrip(strDateValue, swipeBudget);
        if (elmntDate == null) {
            throw new IllegalStateException("Appointment date '" + strDateValue + "' is not shown in the date strip after "
                    + DATE_STRIP_MAX_SWIPES + " left swipe(s)");
        }
        click(elmntDate);
        chosenAppointmentDate = baseDate;
    }

    public void selectAppointmentOption(String strAppointment) {
        System.out.println("Appointment: " + strAppointment);
        attachStepLog("Appointment", strAppointment);
        waitForElement(elmntVisit);
     /*   waitForElements(lstAvailableTimeSlot);*/
        waitForSecond(2);
        WebElement elmntAppointment = waitForElement(By.xpath(strButtonTextLocator.replace("<<TEXT>>", strAppointment)));
        click(elmntAppointment);
    }

    public void selectAppointmentVideoCallOptions(String strAppointment) {
        System.out.println("Appointment: " + strAppointment);
        attachStepLog("Appointment", strAppointment);
        waitForElement(elmntVideocallOptions);
     verifyElementWithoutWait(elmntVideocallOptions);
        waitForSecond(2);
        WebElement elmntAppointment = waitForElement(By.xpath(strVideoCallOptionsTextLocator.replace("<<TEXT>>", strAppointment)));
        click(elmntAppointment);
        waitForElement(elmntVideocallOptionsOkButton);
        click(elmntVideocallOptionsOkButton);
    }

    public void selectAvailableTimeSlot() {
        waitForElement(elmntVisit);
        waitForSecond(2);
        waitForElements(lstAvailableTimeSlot);
        System.out.println("Available Slots " + lstAvailableTimeSlot.size());
        strTimeSlot = lstAvailableTimeSlot.get(0).getText().trim();
        System.out.println("Slot Date: " + strTimeSlot);
        waitForElement(lstAvailableTimeSlot.get(0));
        click(lstAvailableTimeSlot.get(0));

        waitForElement(btnContinue);
        click(btnContinue);
    }

    // Same slot choice as selectAvailableTimeSlot (first free slot shown for
    // the selected type, then Continue) but without waiting for the Visit tab
    // or a fixed 2 s pause: the search already verified that this day/type has
    // free slots.
    private void selectFirstVisibleSlotAndContinue() {
        List<WebElement> slots = displayedElements(APPT_SLOT_TIME_LOCATOR);
        long until = System.currentTimeMillis() + 5000L;
        while (slots.isEmpty() && System.currentTimeMillis() < until) {
            pauseAppt(300L);
            slots = displayedElements(APPT_SLOT_TIME_LOCATOR);
        }
        if (slots.isEmpty()) {
            throw new IllegalStateException("No visible appointment time slot to select after the availability search");
        }
        System.out.println("Available Slots " + slots.size());
        WebElement firstSlot = slots.get(0);
        strTimeSlot = firstSlot.getText().trim();
        System.out.println("Slot Date: " + strTimeSlot);
        waitForElement(firstSlot);
        click(firstSlot);
        waitForElement(btnContinue);
        click(btnContinue);
    }

    public void selectAvailableTimeSlotIOS() {
        waitForElement(elmntVisit);
        waitForElement(elmntTime);
        System.out.println("Available Slots " + lstAvailableTimeSlot.size());
        strTimeSlot = lstAvailableTimeSlot.get(0).getText().trim();
        System.out.println("Slot Date: " + strTimeSlot);
        waitForElement(lstAvailableTimeSlot.get(0));
        click(lstAvailableTimeSlot.get(0));
        waitForElement(btnContinue);
        click(btnContinue);
    }

    public void selectReason(String strReason) {
        System.out.println("Reason: " + strReason);
        attachStepLog("Reason", strReason);
        waitForElement(elmntConfirmAppointmentAppointment);
        verifyElement(elmntConfirmAppointmentAppointment);
        waitForSecond(2);
        waitForElementIgnoreStale(elmntAppointmentReason);
        waitForSecond(2);
        waitForElement(elmntAppointmentReasonDropdowm);
      click(elmntAppointmentReasonDropdowm);
        waitForSecond(2);
     waitForElementIgnoreStale(SelectAppointmentReason);
     verifyElement(SelectAppointmentReason);
//     waitForElement(SelectAppointmentReasonCheckbox);
//     click(SelectAppointmentReasonCheckbox);
        WebElement elmntReason = waitForElement(By.xpath(strRadioButtonTextLocator.replace("<<TEXT>>", strReason.toLowerCase())));
        click(elmntReason);
        waitForSecond(2);
//        tapByCoordinates(362,1055);
//        waitForSecond(2);
        waitForElement(btnOk);
        click(btnOk);
    }

    public boolean verifyDetailsOfConfirmAppointment(List<String> lstDetails, String strFutureDate) {
        boolean blResult = false;
         waitForElementIgnoreStale(elmntConfirmAppointment);
//        waitForElement(elmntConfirmAppointment);
        waitForElement(toggleTermsAndConditions);
        click(toggleTermsAndConditions);
        waitForElement(btntermsiagreebutton);
        click(btntermsiagreebutton);
        // MMH-881 shared fix 2: verify the date actually chosen by the search
        // (scenario context), formatted exactly as before; not a date
        // re-derived from the workbook token.
        LocalDate chosenDate = requireChosenAppointmentDate();
        String strDateValue = chosenDate.format(CONFIRM_DAY_FORMAT);
        String strDateValue2 = chosenDate.format(CONFIRM_DATE_FORMAT);
        System.out.println("[appt-search] confirm-details check uses chosen date " + chosenDate
                + " (chosen time slot " + strTimeSlot + ")");

        if (!(strTimeSlot.contains("10:") || strTimeSlot.contains("11:") || strTimeSlot.contains("12:"))) {
            strTimeSlot = "0" + strTimeSlot.trim();
            System.out.println("Append 0: " + strTimeSlot);
        }
        strDateValue = strDateValue + " " + strTimeSlot;
        String strDateTime = strDateValue2 +" | " + strDateValue;
        System.out.println("Appointment Date & Time: " + strDateTime);
//        System.out.println("Appointment Date: " + strDateValue2);

        lstDetails.add(strDateTime);
//        lstDetails.add(strDateValue2);

        waitForSecond(5);
        for (String strDetails : lstDetails) {
            WebElement elmntAppointmentDetails = waitForElement(By.xpath(strTextViewLocator.replace("<<TEXT>>", TestDataUtil.getValue(strDetails))));
            blResult = verifyElement(elmntAppointmentDetails);
            if (blResult == false) {
                return blResult;
            }
        }
        takeScreenshot(driver);

        return blResult;
    }

    //    public void tapSendAppointmentRequest() {
//        waitForSecond(3);
//        waitForElement(btnSendAppointmentRequest);
//        click(btnSendAppointmentRequest);
//    }
    // 8.8.1 Job C (v2 failing screenshots for S5 line 123 and S7 line 156,
    // 2026-12-20): after the CONTINUE tap on Confirm Appointment the app can
    // either open the Payment Options page (normal) or submit the appointment
    // request straight away and show the Information dialog 'Your appointment
    // request for <time> ... was sent.' over the Confirm Appointment page (no
    // Payment Options page is ever shown; the Continue tap was NOT lost - the
    // appointment was already sent). The old code clicked CONTINUE blindly and
    // tapPayHealthCentre then waited 30 s for a 'Payment Options' TextView that
    // never appeared. The guard below verifies which page is showing after
    // CONTINUE and re-taps ONCE only when the app is provably still on the
    // Confirm Appointment page (header + CONTINUE visible, no dialog, no
    // spinner/loading text) for a settle period - so a live transition or an
    // already-sent request can never cause a second CONTINUE tap (double
    // booking). States: payment / sent / confirm / busy / unknown.
    // MMH-881 shared fix 3: the Job C after-CONTINUE state constants live in
    // the single shared AppPopupHandler (unchanged values).

    private void pauseAppt(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Interrupted during pauseAppt: " + e.getMessage());
        }
    }

    // MMH-881 shared fix 3: the Job C after-CONTINUE state classification
    // (appointmentAfterContinueState / waitForAfterContinueState) lives in the
    // single shared AppPopupHandler (unchanged in behaviour).

    public void tabContinueButton() {
        DemoScreenContainer.appPopupHandler.tabContinueButton();
    }

    public void tapPayHealthCentre() {
        DemoScreenContainer.appPopupHandler.tapPayHealthCentre();
    }

    public boolean verifyAppointmentInformation() {
        WebElement appointmentInfo = DemoScreenContainer.appPopupHandler.waitForAppointmentRequestSentDialog();
        System.out.println("Information: " + appointmentInfo.getText());
        attachStepLog("Information", appointmentInfo.getText());
        takeScreenshot(driver);
        return verifyElement(appointmentInfo);
    }

    public void verifyAppointmentInformationios() {
waitForSecond(3);
    tapByCoordinates(189,479);
    }

    public void tapOK() {
        waitForSecond(5);
        DemoScreenContainer.appPopupHandler.tapOk();
    }

    public void tapOKIOS() {
        waitForSecond(3);
       tapByCoordinates(210,497);
    }

    public boolean verifyCreatedAppointmentInServiceTab(List<String> lstDetails, String strFutureDate, String strAppointment) {

System.out.println(">>>>"+lstDetails);
        System.out.println(">>>>"+strFutureDate);
        System.out.println(">>>>"+strAppointment);
        // MMH-881 shared fix 2: Service-tab row must match the date actually
        // chosen by the search (scenario context) and the chosen time slot;
        // row locator and matching strictness unchanged.
        LocalDate chosenDate = requireChosenAppointmentDate();
        String strDateValue = chosenDate.format(SERVICE_DATE_FORMAT);
        strDateValue = strDateValue + " " + strTimeSlot.trim();
        System.out.println("[appt-search] service-tab check uses chosen date " + chosenDate
                + " (chosen time slot " + strTimeSlot + ")");
        System.out.println("Appointment Time: " + strDateValue);
        attachStepLog("Appointment Time", strDateValue);
        lstDetails.add(strDateValue);

        waitForSecond(180);

//        reLaunchAppAndroid();
        navigateToBack();
        waitForSecond(10);
        waitForElement(elmntAppointmentBookIcon);
//        performTapAction(elmntAppointmentBookIcon);
        click(elmntAppointmentBookIcon);
        waitForElement(elmntFutureTab);
       click(elmntFutureTab);

        System.out.println("Before Swipe");
        waitForSecond(8);
        swipeUp();
        waitForSecond(2);
        swipeDown();
        waitForSecond(2);

        if (strAppointment.equals("VISIT")) {
            System.out.println("Enter " + strAppointment);
            // 8.8.1 visit summary: status, provider, location, payment status,
            // reason (lstDetails + the appended date at the end).
            elmntAppointmentDetails = serviceRowLocator(strDateValue, lstDetails.get(0),
                    lstDetails.get(1), lstDetails.get(2), lstDetails.get(3), lstDetails.get(4));
            System.out.println("Service-tab row locator: " + elmntAppointmentDetails);

        } else if (strAppointment.equals("PHONE") || strAppointment.equals("VIDEO")) {
            System.out.println("Enter " + strAppointment);
            // 8.8.1 phone summary: status, 'Phone Appointment', provider,
            // location, payment status ('Pay at Health Centre'), reason.
            elmntAppointmentDetails = serviceRowLocator(strDateValue, lstDetails.get(0),
                    lstDetails.get(2), lstDetails.get(3), lstDetails.get(4), lstDetails.get(5));
            System.out.println("Service-tab row locator: " + elmntAppointmentDetails);

        }

        long startTime = System.currentTimeMillis();
        boolean rowFound = false;
        while (!rowFound) {
            rowFound = elmntAppointmentDetails != null && isRowShown(elmntAppointmentDetails);
            if (rowFound) {
                break;
            }
            swipeUpShort();
            if (isRowShown(SERVICE_TAB_FOOTER)) {
                System.out.println("Loop Break 1");
                rowFound = elmntAppointmentDetails != null && isRowShown(elmntAppointmentDetails);
                break;
            }
            if (!exitLoop(6000000, startTime)) {
                System.out.println("Loop Break 2");
                break;
            }
        }

        takeScreenshot(driver);
        System.out.println("Service tab appointment row matched: " + rowFound);
        return rowFound;
    }

    public void enterContactNumber(String strContactNumber) {
        waitForElementIgnoreStale(elmntConfirmAppointment);
        waitForSecond(2);
        waitForElement(txtContactNumber);
        enterValue(txtContactNumber, strContactNumber);
    }

    public void enterContactNumberIOS(String strContactNumber) {
        waitForElementIgnoreStale(elmntConfirmAppointment);
        waitForSecond(2);
        waitForElement(txtContactNumber);
        enterValue(txtContactNumber, strContactNumber);
//        waitForElement(btnDone);
//        click(btnDone);
    }

    public boolean verifyPaymentOptions() {
        waitForSecond(5);
        waitForElementIgnoreStale(elmntPaymentOptions);
        waitForElement(elmntPaymentOptions);
        return verifyElement(elmntPaymentOptions);
    }

    public void verifyPaymentOptionsIOS() {
        waitForSecond(5);
//        Capabilities iosCapabilities = new Capabilities() {
//          DesiredCapabilities capabilities = iosCapabilities.getCapability(getPlatform(),deviceName,)
//            @Override
//            public Map<String, Object> asMap() {
//                return null;
//            }
//
//            @Override
//            public Object getCapability(String s) {
//                return null;
//            }
//
//
//        };

    }

    public void tapPayNow() {
        waitForElement(elmntPaymentOptions);
        waitForElement(elmntAmountInPaymentOption);
        strAmount = elmntAmountInPaymentOption.getText().trim();
        strAmount = strAmount.replaceAll("\\s", "");
        System.out.println("Amount: " + strAmount);
        waitForElement(btnPayNow);
        click(btnPayNow);
    }

    public boolean verifyPaymentInformation() {
        waitForSecond(4);
        WebElement paymentInfo = DemoScreenContainer.appPopupHandler.waitForAppointmentPaymentInformationDialog();
        System.out.println("Payment Information: " + paymentInfo.getText());
        attachStepLog("Payment Information", paymentInfo.getText());
        return verifyElement(paymentInfo);
    }

    public void enterCardNumber(String strCardNumber) {
        waitForElement(elmntPaymentCheckout);
        waitForElement(elmntAmount);
        attachStepLog("Amount", elmntAmount.getText());
        System.out.println("Amount: " + elmntAmount.getText());
        waitForSecond(2);
        waitForElement(elmntCreditCardOption);
        click(elmntCreditCardOption);
        waitForElement(txtCardNumber);
        enterValue(txtCardNumber, strCardNumber);
    }

    public void enterCardNumberIOS(String strCardNumber) {
        waitForSecond(5);
        tapByCoordinates(235,405);
        waitForSecond(5);
        driver.switchTo().activeElement().sendKeys(strCardNumber);

    }

    public void enterCardName(String strCardName) {
        waitForElement(txtCardName);
        enterValue(txtCardName, strCardName);
    }

    public void enterCardNameIOS(String strCardName) {
        waitForSecond(5);
        tapByCoordinates(160,339);
        waitForSecond(5);
        driver.switchTo().activeElement().sendKeys(strCardName);

    }

    public void selectExpiryDate(String strMonth, String strYear) {
        waitForElement(drpExpiryMonth);
        click(drpExpiryMonth);

        WebElement elmntMonth = waitForElement(By.xpath(strCheckedTextLocator.replace("<<TEXT>>", strMonth)));
        click(elmntMonth);

        waitForElement(drpExpiryYear);
        click(drpExpiryYear);
        WebElement elmntYear = waitForElement(By.xpath(strCheckedTextLocator.replace("<<TEXT>>", strYear)));
        click(elmntYear);
    }

    public void enterCVCNumber(String strCVC) {
        waitForElement(txtCVC);
        enterValue(txtCVC, strCVC);
        enterValue(txtCVC, strCVC);
    }

    public void enterCVCNumberIOS(String strCVC) {
        tapByCoordinates(185,545);
        waitForSecond(3);
        driver.switchTo().activeElement().sendKeys(strCVC);
    }

    public void tapSubmit() {
        waitForElement(btnSubmit);
        click(btnSubmit);
    }

    public void tapSubmitIOS() {
        waitForSecond(3);
        tapByCoordinates(194,610);
    }

    public boolean verifyTransactionApproved() {
        waitForSecond(5);
        waitForElement(elmntTransactionApproved);
        takeScreenshot(driver);
        return verifyElement(elmntTransactionApproved);
    }

    public boolean verifyPaymentStatus() {
        waitForElement(btnNext);
        click(btnNext);
        waitForElement(elmntStatusApproved);
        attachStepLog("Payment Status: ", elmntStatusApproved.getText());
        System.out.println("Payment Status: " + elmntStatusApproved.getText());
        takeScreenshot(driver);
        return verifyElement(elmntStatusApproved);
    }

    public void tapContinue() {
        waitForElement(btnContinueInPayment);
        click(btnContinueInPayment);
    }

    public boolean verifyCreatedPaymentAppointmentInServiceTab(List<String> lstDetails, String strFutureDate, String strAppointment) {
        waitForElement(elmntAppointmentBookIcon);
        click(elmntAppointmentBookIcon);

        // MMH-881 shared fix 2: same stored chosen date for the paid row
        // check; row locator and matching strictness unchanged.
        LocalDate chosenDate = requireChosenAppointmentDate();
        String strDateValue = chosenDate.format(SERVICE_DATE_FORMAT);
        strDateValue = strDateValue + " " + strTimeSlot.trim();
        System.out.println("[appt-search] service-tab payment check uses chosen date " + chosenDate
                + " (chosen time slot " + strTimeSlot + ")");
        System.out.println("Appointment Time: " + strDateValue);
        attachStepLog("Appointment Time", strDateValue);
        System.out.println("Appointment Amount: " + strAmount);
        lstDetails.add(strAmount);
        lstDetails.add(strDateValue);

        waitForSecond(180);

//        reLaunchAppAndroid();
        navigateToBack();

        waitForElement(elmntAppointmentBookIcon);
        click(elmntAppointmentBookIcon);
        waitForElement(elmntFutureTab);
        click(elmntFutureTab);

        System.out.println("Before Swipe");
        waitForSecond(3);
        swipeUp();
        waitForSecond(2);
        swipeDown();
        waitForSecond(2);

        By elmntAppointmentDetails = null;

        if (strAppointment.equals("VISIT")) {
            System.out.println("Enter " + strAppointment);
            // The runtime-captured payment amount is printed by the Payment
            // Options page with the Incl. GST suffix; the list row prints
            // 'Payment Status: NZ$<amount> Paid' - strip the page-only suffix.
            elmntAppointmentDetails = serviceRowLocator(lstDetails.get(5), lstDetails.get(0),
                    lstDetails.get(1), lstDetails.get(2), normalizePaymentToken(lstDetails.get(4)),
                    lstDetails.get(3));
            System.out.println("Service-tab row locator: " + elmntAppointmentDetails);

        } else if (strAppointment.equals("PHONE") || strAppointment.equals("VIDEO")) {
            System.out.println("Enter " + strAppointment);
            elmntAppointmentDetails = serviceRowLocator(lstDetails.get(6), lstDetails.get(0),
                    lstDetails.get(2), lstDetails.get(3), normalizePaymentToken(lstDetails.get(5)),
                    lstDetails.get(4));
            System.out.println("Service-tab row locator: " + elmntAppointmentDetails);
        }

        long startTime = System.currentTimeMillis();
        boolean rowFound = false;
        while (!rowFound) {
            rowFound = elmntAppointmentDetails != null && isRowShown(elmntAppointmentDetails);
            if (rowFound) {
                break;
            }
            swipeUpShort();
            if (isRowShown(SERVICE_TAB_FOOTER)) {
                System.out.println("Loop Break 1");
                rowFound = elmntAppointmentDetails != null && isRowShown(elmntAppointmentDetails);
                break;
            }
            if (!exitLoop(6000000, startTime)) {
                System.out.println("Loop Break 2");
                break;
            }
        }

        takeScreenshot(driver);
        System.out.println("Service tab payment appointment row matched: " + rowFound);
        return rowFound;
    }

    /**
     * The appointment row on the Appointments Service (Future) tab, matched
     * only when the whole expected row is present.
     *
     * <p>8.8.1 row structure (appium-mcp probe of the Future list 2026-12-19):
     * the row's inner android.view.View holds, as direct children, the date
     * TextView ('20 Dec 2026 12:15 AM'), a wrapper View holding the status
     * TextView ('Approved' / 'Cancelled' / 'Pending'), the optional
     * 'Phone Appointment' / 'Video Appointment' TextView, the provider
     * TextView, the location TextView, the 'Duration: ...' View, the
     * 'Payment Status: ...' TextView and the reason TextView. The 8.8.1 branch
     * selects the date's nearest ancestor View containing the expected status,
     * provider, location, payment status and reason (case-insensitive contains
     * on the app's captions) and returns that row's date TextView; the legacy
     * 8.7.6 chain stays first in the OR.</p>
     */
    private By serviceRowLocator(String date, String status, String provider, String location,
                                 String paymentStatus, String reason) {
        String legacy = strVisitAppointmentDetailsLocator
                .replace("<<DATE>>", date)
                .replace("<<STATUS>>", status)
                .replace("<<PROVIDER>>", provider)
                .replace("<<LOCATION>>", location)
                .replace("<<PAYMENTSTATUS>>", paymentStatus)
                .replace("<<REASON>>", reason);
        String modern = strServiceRowLocator
                .replace("<<DATE>>", xpathLiteral(date))
                .replace("<<STATUS>>", xpathLiteral(lowerOf(status)))
                .replace("<<PROVIDER>>", xpathLiteral(lowerOf(provider)))
                .replace("<<LOCATION>>", xpathLiteral(lowerOf(location)))
                .replace("<<PAYMENTSTATUS>>", xpathLiteral(lowerOf(paymentStatus)))
                .replace("<<REASON>>", xpathLiteral(lowerOf(reason)));
        return By.xpath(legacy + " | " + modern);
    }

    private static String lowerOf(String value) {
        return value == null ? "" : value.toLowerCase(java.util.Locale.ROOT);
    }

    // The Payment Options page prints the runtime-captured amount with the
    // Incl. GST suffix (e.g. 'NZ$35.00(Incl.GST)'); the Appointments list row
    // prints 'Payment Status: NZ$35.00 Paid'. Strip the page-only suffix so
    // the amount token matches the row's own format (the amount itself is
    // still the runtime-captured payment amount; no expected value changed).
    private static String normalizePaymentToken(String amount) {
        return amount == null ? "" : amount.replace("(Incl.GST)", "").trim();
    }

    private boolean isRowShown(By locator) {
        if (locator == null) {
            return false;
        }
        for (WebElement element : driver.findElements(locator)) {
            try {
                if (element.isDisplayed()) {
                    return true;
                }
            } catch (RuntimeException stale) {
                // The list re-rendered the node between lookup and read; the
                // next swipe/loop re-reads the list.
            }
        }
        return false;
    }

    private static String xpathLiteral(String value) {
        String text = value == null ? "" : value;
        if (!text.contains("'")) {
            return "'" + text + "'";
        }
        if (!text.contains("\"")) {
            return "\"" + text + "\"";
        }
        return "concat('" + text.replace("'", "',\"'\",'") + "')";
    }

    public boolean verifyConfirmAppointment() {
        waitForElementIgnoreStale(elmntConfirmAppointment);
        waitForElement(elmntConfirmAppointment);
        return verifyElement(elmntConfirmAppointment);
    }

    public boolean verifyServiceScreen() {
        waitForElement(elmntAppointmentBookIcon);
        return verifyElement(elmntAppointmentBookIcon);
    }

    public void tapCancelAppointment() {
        waitForElement(elmntAppointmentBookIcon);
        System.out.println("Cancel: " + elmntAppointmentDetails);
        waitForElement(elmntAppointmentDetails);
        click(elmntAppointmentDetails);
        waitForElement(txtReasonForCancellation);
        takeScreenshot(driver);
        enterValue(txtReasonForCancellation, "Test Cancel");
        swipeUp();
        waitForElement(btnCancelAppointment);
        tapCooridinatesByElement(btnCancelAppointment);
    }

    public boolean verifyCancelMessage() {
        waitForElement(popUpConfirmation);
        takeScreenshot(driver);
        waitForElement(btnYes);
        click(btnYes);
        waitForElement(popUpCancelledSuccessfully);
        takeScreenshot(driver);
        return verifyElement(popUpCancelledSuccessfully);
    }

    public void selectLocationIOS(String strLocation) {
        waitForSecond(5);
        System.out.println("Location: " + strLocation);
        attachStepLog("Location", strLocation);
        waitForElement(elmntSelectLocation);
        WebElement elmntLocation = waitForElement(By.xpath(strLocationLocatorIOS.replace("<<LOCATION>>", strLocation)));
        click(elmntLocation);
    }

    public void selectProviderIOS(String strProvider) {
        System.out.println("Provider: " + strProvider);
        attachStepLog("Provider", strProvider);
        waitForElement(elmntSelectProvider);
        WebElement elmntProvider = waitForElement(By.xpath(strStaticTextLocatorIOS.replace("<<TEXT>>", strProvider)));
        click(elmntProvider);
    }

    public void selectAppointmentDateIOS(String strProvider, String strFutureDate) {
        waitForElement(By.xpath(strButtonTextLocatorIOS.replace("<<TEXT>>", strProvider)));
        String strDatePattern1 = "MMMM E d";
        String strDate = strFutureDate;
        waitForElement(elmntVisit);

        String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
        System.out.println("DATE: " + strDateValue);
        WebElement elmntDate = waitForElement(By.xpath(strButtonTextLocatorIOS.replace("<<TEXT>>", strDateValue)));
        click(elmntDate);
    }

    public void selectAppointmentOptionIOS(String strAppointment) {
        System.out.println("Appointment: " + strAppointment);
        attachStepLog("Appointment", strAppointment);
        waitForElement(elmntVisit);
        waitForSecond(2);
//        waitForElements(lstAvailableTimeSlot);
        waitForSecond(2);
        WebElement elmntAppointment = waitForElement(By.xpath(strButtonTextLocatorIOS.replace("<<TEXT>>", strAppointment)));
        System.out.println("elmntAppointment"+elmntAppointment);
        click(elmntAppointment);
    }

    public void selectReasonIOS(String strReason) {
        System.out.println("Reason: " + strReason);
        attachStepLog("Reason", strReason);
        waitForElementIgnoreStale(elmntAppointmentReason);
        waitForElement(elmntAppointmentReason);
        waitForSecond(3);
        waitForElementClickable(elmntAppointmentReasonDropdowm);
        click(elmntAppointmentReasonDropdowm);
        WebElement elmntReason = waitForElement(By.xpath(strOtherTextLocatorIOS.replace("<<TEXT>>", strReason)));
        click(elmntReason);
        waitForElement(btnOk);
        click(btnOk);
    }

    public void selectExpiryDateIOS(String strMonth, String strYear) {
        waitForSecond(3);
        tapByCoordinates(193,476);
        waitForSecond(3);
        tapByCoordinates(114,153);
        waitForSecond(3);
        tapByCoordinates(258,477);
        waitForSecond(3);
        tapByCoordinates(178,154);
        waitForSecond(3);

    }

    public boolean verifyCreatedAppointmentInServiceTabIOS(List<String> lstDetails, String strFutureDate, String strAppointment) {
        waitForSecond(2);
        waitForElementIgnoreStale(elmntAppointmentBookIcon);

        String strDatePattern1 = "dd MMM yyyy";
        String strDate = strFutureDate;

        String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
        strDateValue = strDateValue + " " + strTimeSlot.trim();
        System.out.println("Appointment Time: " + strDateValue);
        attachStepLog("Appointment Time", strDateValue);
        lstDetails.add(strDateValue);

        waitForSecond(180);

        reLaunchAppIOS();
        waitForElement(elmntFutureTab);
        click(elmntFutureTab);

        System.out.println("Before Swipe");
        waitForSecond(2);
        waitForElement(elmntAppointmentDate);

        if (strAppointment.equals("VISIT")) {
            System.out.println("Enter " + strAppointment);
            elmntAppointmentDetails = By.xpath(strVisitAppointmentDetailsLocatorIOS
                    .replace("<<DATE>>", lstDetails.get(5))
                    .replace("<<STATUS>>", lstDetails.get(0))
                    .replace("<<PROVIDER>>", lstDetails.get(1))
                    .replace("<<LOCATION>>", lstDetails.get(2))
                    .replace("<<PAYMENTSTATUS>>", lstDetails.get(3))
                    .replace("<<REASON>>", lstDetails.get(4)));

            System.out.println(strVisitAppointmentDetailsLocatorIOS
                    .replace("<<DATE>>", lstDetails.get(5))
                    .replace("<<STATUS>>", lstDetails.get(0))
                    .replace("<<PROVIDER>>", lstDetails.get(1))
                    .replace("<<LOCATION>>", lstDetails.get(2))
                    .replace("<<PAYMENTSTATUS>>", lstDetails.get(3))
                    .replace("<<REASON>>", lstDetails.get(4)));

        } else if (strAppointment.equals("PHONE") || strAppointment.equals("VIDEO")) {
            System.out.println("Enter " + strAppointment);
            elmntAppointmentDetails = By.xpath(strPhoneAppointmentDetailsLocatorIOS
                    .replace("<<DATE>>", lstDetails.get(6))
                    .replace("<<STATUS>>", lstDetails.get(0))
                    .replace("<<PHONE>>", lstDetails.get(1))
                    .replace("<<PROVIDER>>", lstDetails.get(2))
                    .replace("<<LOCATION>>", lstDetails.get(3))
                    .replace("<<PAYMENTSTATUS>>", lstDetails.get(4))
                    .replace("<<REASON>>", lstDetails.get(5)));

            System.out.println(By.xpath(strPhoneAppointmentDetailsLocatorIOS
                    .replace("<<DATE>>", lstDetails.get(6))
                    .replace("<<STATUS>>", lstDetails.get(0))
                    .replace("<<PHONE>>", lstDetails.get(1))
                    .replace("<<PROVIDER>>", lstDetails.get(2))
                    .replace("<<LOCATION>>", lstDetails.get(3))
                    .replace("<<PAYMENTSTATUS>>", lstDetails.get(4))
                    .replace("<<REASON>>", lstDetails.get(5))));
        }

        long startTime = System.currentTimeMillis();
        while (!(verifyElement(elmntAppointmentDetails))) {
            swipeUpShort();
            if (verifyElementWithoutWait(elmntBookAnAppointment)) {
                System.out.println("Loop Break 1");
                break;
            }
            if (!exitLoop(6000000, startTime)) {
                System.out.println("Loop Break 2");
                break;
            }
        }

        takeScreenshot(driver);
        return verifyElement(elmntAppointmentDetails);
    }

    public boolean verifyDetailsOfConfirmAppointmentIOS(List<String> lstDetails, String strFutureDate) {
        boolean blResult = false;
        waitForElementIgnoreStale(elmntConfirmAppointment);
//        waitForElement(elmntConfirmAppointment);
        waitForElement(toggleTermsAndConditions);
        click(toggleTermsAndConditions);
waitForElement(btntermsiagreebutton);
click(btntermsiagreebutton);
        String strDatePattern1 = "EEEE";
        String strDatePattern2 = "dd MMMM yyyy";
        String strDate = strFutureDate;

        String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
        String strDateValue2 = DateUtil.getDate(strDate, strDatePattern2);

        if (!(strTimeSlot.contains("10:") || strTimeSlot.contains("11:") || strTimeSlot.contains("12:"))) {
            strTimeSlot = "0" + strTimeSlot.trim();
            System.out.println("Append 0: " + strTimeSlot);
        }
        strDateValue = strDateValue + " " + strTimeSlot;
//        System.out.println("Appointment Time: " + strDateValue);
//        System.out.println("Appointment Date: " + strDateValue2);
        String strDateTime = strDateValue2 +" | " + strDateValue;
        System.out.println("Appointment Date & Time: " + strDateTime);

//        lstDetails.add(strDateValue);
//        lstDetails.add(strDateValue2);
        lstDetails.add(strDateTime);

        waitForSecond(5);
        for (String strDetails : lstDetails) {
            WebElement elmntAppointmentDetails = waitForElement(By.xpath(strStaticTextLocatorIOS.replace("<<TEXT>>", TestDataUtil.getValue(strDetails))));
            blResult = verifyElement(elmntAppointmentDetails);
            if (blResult == false) {
                return blResult;
            }
        }
        takeScreenshot(driver);

        return blResult;
    }

    public boolean verifyCreatedPaymentAppointmentInServiceTabIOS(List<String> lstDetails, String strFutureDate, String strAppointment) {
        waitForSecond(2);
        waitForElementIgnoreStale(elmntAppointmentBookIcon);

        String strDatePattern1 = "dd MMM yyyy";
        String strDate = strFutureDate;

        String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
        strDateValue = strDateValue + " " + strTimeSlot.trim();
        System.out.println("Appointment Time: " + strDateValue);
        attachStepLog("Appointment Time", strDateValue);

        lstDetails.add(strAmount);
        lstDetails.add(strDateValue);

        waitForSecond(180);

        reLaunchAppIOS();
        waitForElement(elmntFutureTab);
        click(elmntFutureTab);

        System.out.println("Before Swipe");
        waitForSecond(2);
        waitForElement(elmntAppointmentDate);

        if (strAppointment.equals("VISIT")) {
            System.out.println("Enter " + strAppointment);
            elmntAppointmentDetails = By.xpath(strVisitAppointmentDetailsLocatorIOS
                    .replace("<<DATE>>", lstDetails.get(5))
                    .replace("<<STATUS>>", lstDetails.get(0))
                    .replace("<<PROVIDER>>", lstDetails.get(1))
                    .replace("<<LOCATION>>", lstDetails.get(2))
                    .replace("<<PAYMENTSTATUS>>", lstDetails.get(4))
                    .replace("<<REASON>>", lstDetails.get(3)));

            System.out.println(By.xpath(strVisitAppointmentDetailsLocatorIOS
                    .replace("<<DATE>>", lstDetails.get(5))
                    .replace("<<STATUS>>", lstDetails.get(0))
                    .replace("<<PROVIDER>>", lstDetails.get(1))
                    .replace("<<LOCATION>>", lstDetails.get(2))
                    .replace("<<PAYMENTSTATUS>>", lstDetails.get(4))
                    .replace("<<REASON>>", lstDetails.get(3))));

        } else if (strAppointment.equals("PHONE") || strAppointment.equals("VIDEO")) {
            System.out.println("Enter " + strAppointment);
            elmntAppointmentDetails = By.xpath(strPhoneAppointmentDetailsLocatorIOS
                    .replace("<<DATE>>", lstDetails.get(6))
                    .replace("<<STATUS>>", lstDetails.get(0))
                    .replace("<<PHONE>>", lstDetails.get(1))
                    .replace("<<PROVIDER>>", lstDetails.get(2))
                    .replace("<<LOCATION>>", lstDetails.get(3))
                    .replace("<<PAYMENTSTATUS>>", lstDetails.get(5))
                    .replace("<<REASON>>", lstDetails.get(4)));

            System.out.println(By.xpath(strPhoneAppointmentDetailsLocatorIOS
                    .replace("<<DATE>>", lstDetails.get(6))
                    .replace("<<STATUS>>", lstDetails.get(0))
                    .replace("<<PHONE>>", lstDetails.get(1))
                    .replace("<<PROVIDER>>", lstDetails.get(2))
                    .replace("<<LOCATION>>", lstDetails.get(3))
                    .replace("<<PAYMENTSTATUS>>", lstDetails.get(5))
                    .replace("<<REASON>>", lstDetails.get(4))));
        }

        long startTime = System.currentTimeMillis();
        while (!(verifyElement(elmntAppointmentDetails))) {
            swipeUpShort();
            if (verifyElementWithoutWait(elmntBookAnAppointment)) {
                System.out.println("Loop Break 1");
                break;
            }
            if (!exitLoop(6000000, startTime)) {
                System.out.println("Loop Break 2");
                break;
            }
        }

        takeScreenshot(driver);
        return verifyElement(elmntAppointmentDetails);
    }

    // ALEX booking: Details -> how to search -> (provider or location) -> time -> Confirm.
    // The app only publishes the footer buttons (CONTINUE, payment buttons) as "invisible" elements, so
    // each public function below switches that setting on and puts it back when it ends.

    /** Books up to the Confirm page. The chosen date, time and provider are kept for the later checks. */
    public void bookAlexAppointment(String strRoute, String strLocation, String strProvider, String strType,
                                    String strReason, int freeDay) {
        alexTime = null;
        alexDate = null;
        alexProvider = strProvider;
        showHiddenElements(true);
        try {
            if ("By earliest available".equals(strRoute)) {
                enterAlexDetails(strReason);
                chooseAlexRoute(strRoute);
                bookEarliestAlexAppointment(strLocation, strType);
            } else {
                openAlexTimes(strRoute, strLocation, strProvider, strReason);
                chooseAlexTime(strRoute, strLocation, strProvider, strType, freeDay);
            }
            waitForAlexPage(ALEX_CONFIRM_TITLE);
        } finally {
            takeScreenshot(driver);
            showHiddenElements(false);
        }
    }

    /**
     * MMH sometimes answers "no available appointments" for a provider or location that has free times; the
     * answer stays for that booking and a new booking shows the times (seen 2026-12-29). So the booking is
     * started again, twice at most, and each restart is logged.
     */
    private void openAlexTimes(String strRoute, String strLocation, String strProvider, String strReason) {
        for (int attempt = 1; ; attempt++) {
            enterAlexDetails(strReason);
            chooseAlexRoute(strRoute);
            if ("By provider".equals(strRoute)) {
                pressAlex(By.xpath(strTextViewLocator.replace("<<TEXT>>", strProvider)), ALEX_FOOTER_TOP);
            } else if ("By location".equals(strRoute)) {
                pressAlex(By.xpath(strTextViewLocator.replace("<<TEXT>>", strLocation)), ALEX_FOOTER_TOP);
            }
            if (attempt == 3 || !isAlexWithoutTimes()) {
                waitForAlexPage(ALEX_SELECT_TIME);
                return;
            }
            System.out.println("[alex-booking] MMH shows no available appointments for '" + strRoute + "' at "
                    + strLocation + " (attempt " + attempt + "); starting the booking again");
            takeScreenshot(driver);
            driver.findElement(ALEX_LEAVE_BOOKING).click();
            waitForSecond(ALEX_QUIET_SECONDS);
            tapBookAppointmentButton();
        }
    }

    /** True when the page still says "no available appointments" 12 seconds after it opened. */
    private boolean isAlexWithoutTimes() {
        long startedAt = System.currentTimeMillis();
        while (System.currentTimeMillis() - startedAt < ALEX_PAGE_WAIT_MILLIS) {
            waitForAlexToLoad();
            if (isAlexShown(ALEX_PRE_SCREENING_NO)) {
                System.out.println("[alex-booking] answering NO to the pre-screening question");
                driver.findElement(ALEX_PRE_SCREENING_NO).click();
                startedAt = System.currentTimeMillis();
            } else if (isAlexShown(ALEX_SELECT_TIME)) {
                return false;
            } else if (isAlexShown(ALEX_NO_TIMES) && System.currentTimeMillis() - startedAt > 12000L) {
                return true;
            }
        }
        return false;
    }

    private void enterAlexDetails(String strReason) {
        waitForAlexPage(ALEX_REASON);
        By option = By.xpath(strAlexReasonOptionLocator.replace("<<TEXT>>", strReason));
        for (int attempt = 1; attempt <= 3 && !isAlexShown(option); attempt++) {
            if (attempt > 1) {
                System.out.println("[alex-booking] the reason list did not open; tapping it again");
                hideMobileKeyboard();
                waitForSecond(1);
            }
            driver.findElement(ALEX_REASON).click();
            waitForSecond(ALEX_QUIET_SECONDS);
        }
        waitForAlexElement(option);
        // The on-screen keyboard bar can cover the start of the option, so its right half is tapped.
        Rectangle place = driver.findElement(option).getRect();
        tapAt(place.getX() + (place.getWidth() * 2) / 3, place.getY() + place.getHeight() / 2);
        waitForSecond(1);
        hideMobileKeyboard();
        waitForSecond(1);
        pressAlexButton(ALEX_CONTINUE);
        waitForAlexToLoad();
    }

    private void chooseAlexRoute(String strRoute) {
        waitForAlexPage(ALEX_FIND_TITLE);
        pressAlex(By.xpath(strTextViewLocator.replace("<<TEXT>>", strRoute)), ALEX_FOOTER_TOP);
    }

    private void chooseAlexTime(String strRoute, String strLocation, String strProvider, String strType, int freeDay) {
        if (!"By location".equals(strRoute)) {
            pressAlex(By.xpath(strTextViewLocator.replace("<<TEXT>>", strLocation)), ALEX_FOOTER_TOP);
            waitForAlexPage(ALEX_SELECT_TIME);
        }
        LocalDate after = LocalDate.MIN;
        int nthFreeDay = freeDay;
        for (int skipped = 0; skipped <= ALEX_FULL_DAYS_TO_SKIP; skipped++) {
            pickAlexDate(after, nthFreeDay);
            pressAlex(By.xpath(strTextViewLocator.replace("<<TEXT>>", strType)), ALEX_FOOTER_TOP);
            waitForAlexToLoad();
            By time = "By location".equals(strRoute)
                    ? By.xpath(strAlexFirstTimeOfProviderLocator.replace("<<TEXT>>", strProvider)) : ALEX_FIRST_TIME;
            waitForAlexElement(time);
            alexTime = driver.findElement(time).getText().trim();
            pressAlex(time, ALEX_FOOTER_TOP);
            pressAlexButton(ALEX_CONTINUE);
            waitForAlexToLoad();
            if (!isAlexShown(ALEX_DAY_IS_FULL)) {
                return;
            }
            System.out.println("[alex-booking] MMH accepts no more appointments for this patient on " + alexDate
                    + "; trying the next free day");
            driver.findElement(ALEX_DAY_IS_FULL_OK).click();
            waitForAlexToLoad();
            after = alexDate;
            nthFreeDay = 1;
        }
        Assert.fail("The daily limit is reached on every day tried, up to " + alexDate);
    }

    /** Chooses the nth free day after a date, moving on to the next months when this one has too few. */
    private void pickAlexDate(LocalDate after, int nthFreeDay) {
        int still = nthFreeDay;
        for (int page = 0; page < 5; page++) {
            List<LocalDate> free = new ArrayList<>();
            for (WebElement day : driver.findElements(ALEX_FREE_DATES)) {
                LocalDate date = LocalDate.parse(day.getText().trim(), ALEX_CALENDAR_DATE);
                if (date.isAfter(after)) {
                    free.add(date);
                }
            }
            if (free.size() >= still) {
                String day = free.get(still - 1).format(ALEX_CALENDAR_DATE);
                alexDate = null;
                // A tap while the month is still loading is ignored, so the page's own date decides.
                for (int attempt = 1; attempt <= 3 && !free.get(still - 1).equals(alexDate); attempt++) {
                    pressAlex(By.xpath(strAlexDateLocator.replace("<<TEXT>>", day)), ALEX_FOOTER_TOP);
                    waitForAlexPage(ALEX_SELECT_TIME);
                    String header = driver.findElement(ALEX_HEADER_WITH_DATE).getText();
                    alexDate = LocalDate.parse(header.substring(header.indexOf("Date:") + 5).trim(), ALEX_DATE_READ);
                }
                Assert.assertEquals(alexDate, free.get(still - 1), "Chosen day");
                System.out.println("[alex-booking] chosen day " + alexDate);
                return;
            }
            if (isAlexShown(ALEX_VIEW_MONTH)) {
                pressAlex(ALEX_VIEW_MONTH, ALEX_FOOTER_TOP); // from this week to the whole month
            } else {
                still -= free.size();
                pressAlex(ALEX_NEXT_MONTH, ALEX_FOOTER_TOP);
            }
            waitForAlexToLoad();
        }
        Assert.fail("No free day found after " + after);
    }

    private void bookEarliestAlexAppointment(String strLocation, String strType) {
        pressAlex(By.xpath(strAlexCheckBoxLocator.replace("<<TEXT>>", strLocation)), ALEX_FOOTER_TOP);
        pressAlexButton(ALEX_CONTINUE);
        waitForAlexPage(ALEX_EARLIEST_TITLE);
        By time = By.xpath(strAlexEarliestCardLocator.replace("<<TEXT>>", "1"));
        waitForAlexElement(time);
        alexTime = driver.findElement(time).getText().trim();
        String date = driver.findElement(By.xpath(strAlexEarliestCardLocator.replace("<<TEXT>>", "2"))).getText();
        alexDate = LocalDate.parse(date.replace(",", "").trim(), ALEX_DATE_READ);
        Assert.assertEquals(driver.findElement(By.xpath(strAlexEarliestCardLocator.replace("<<TEXT>>", "3"))).getText().trim(),
                strLocation, "Location of the earliest appointment");
        alexProvider = driver.findElement(By.xpath(strAlexEarliestCardLocator.replace("<<TEXT>>", "4"))).getText().trim();
        pressAlex(By.xpath(strAlexEarliestTypeLocator.replace("<<TEXT>>", strType)), ALEX_FOOTER_TOP);
        pressAlex(ALEX_EARLIEST_BOOK, ALEX_FOOTER_TOP);
    }

    /** Opens the times of a location and gives every text on the page, the listed providers among them. */
    public List<String> alexTextsAtLocation(String strLocation, String strReason) {
        showHiddenElements(true);
        try {
            openAlexTimes("By location", strLocation, null, strReason);
            List<String> texts = new ArrayList<>();
            for (WebElement text : driver.findElements(ALEX_ALL_TEXTS)) {
                texts.add(text.getText().trim());
            }
            return texts;
        } finally {
            takeScreenshot(driver);
            showHiddenElements(false);
        }
    }

    public void verifyAlexConfirmPage(String strLocation, String strType, String strReason) {
        showHiddenElements(true);
        try {
            waitForAlexPage(ALEX_CONFIRM_TITLE);
            for (String expected : List.of(alexProvider, alexTime + ", " + alexDate.format(ALEX_DATE_FORMAT),
                    strLocation, strType, strReason)) {
                Assert.assertTrue(isAlexShown(By.xpath(strTextViewLocator.replace("<<TEXT>>", expected))),
                        "Not on the Confirm page: " + expected);
            }
        } finally {
            takeScreenshot(driver);
            showHiddenElements(false);
        }
    }

    public void confirmAlexAppointmentPayAtHealthCentre() {
        showHiddenElements(true);
        try {
            pressAlex(ALEX_TERMS_BOX, ALEX_CONFIRM_FOOTER_TOP);
            waitForAlexElement(ALEX_TERMS_AGREE);
            driver.findElement(ALEX_TERMS_AGREE).click();
            waitForSecond(1);
            pressAlexButton(ALEX_PAY_AT_HEALTH_CENTRE);
            waitForAlexPage(ALEX_BOOKED_TITLE);
            takeScreenshot(driver);
            pressAlexButton(ALEX_GO_TO_APPOINTMENTS);
            waitForElement(elmntFuture);
        } finally {
            takeScreenshot(driver);
            showHiddenElements(false);
        }
    }

    /** The booked appointment in the Future list, with the status the practice's system gave it. */
    public boolean isAlexAppointmentInFutureList(String strStatus, String strLocation, String strReason) {
        By row = serviceRowLocator(alexDate.format(SERVICE_DATE_FORMAT) + " " + alexTime, strStatus, alexProvider,
                strLocation, "Pay at Health Centre", strReason);
        System.out.println("Future list row locator: " + row);
        waitForSecond(3);
        for (int swipes = 0; swipes < 25 && !isRowShown(row); swipes++) {
            swipeUpShort();
        }
        takeScreenshot(driver);
        return isRowShown(row);
    }

    private void showHiddenElements(boolean show) {
        ((HasSettings) driver).setSetting("allowInvisibleElements", show);
    }

    private boolean isAlexShown(By locator) {
        return !driver.findElements(locator).isEmpty();
    }

    private void waitForAlexElement(By locator) {
        wait.until(ignored -> isAlexShown(locator));
    }

    private void waitForAlexToLoad() {
        waitForSecond(ALEX_QUIET_SECONDS);
        // The spinner can go and come back while a page asks MMH twice, so it has to be away for two checks in a row.
        long startedAt = System.currentTimeMillis();
        int checksWithoutSpinner = 0;
        while (checksWithoutSpinner < 2 && System.currentTimeMillis() - startedAt < ALEX_PAGE_WAIT_MILLIS) {
            checksWithoutSpinner = isAlexShown(ALEX_LOADING) ? 0 : checksWithoutSpinner + 1;
            pauseAppt(1000L);
        }
    }

    /** Waits for a page and answers NO when the practice's pre-screening question comes first. */
    private void waitForAlexPage(By page) {
        long startedAt = System.currentTimeMillis();
        while (System.currentTimeMillis() - startedAt < ALEX_PAGE_WAIT_MILLIS) {
            waitForAlexToLoad();
            if (isAlexShown(ALEX_PRE_SCREENING_NO)) {
                driver.findElement(ALEX_PRE_SCREENING_NO).click();
            } else if (isAlexShown(page)) {
                return;
            }
        }
        List<String> texts = new ArrayList<>();
        for (WebElement text : driver.findElements(ALEX_ALL_TEXTS)) {
            texts.add(text.getText().trim());
        }
        Assert.fail("The booking page " + page + " did not open; the app shows: " + texts);
    }

    private void pressAlexButton(By button) {
        waitForAlexElement(button);
        wait.until(ignored -> driver.findElement(button).isEnabled());
        driver.findElement(button).click();
        waitForSecond(ALEX_QUIET_SECONDS);
    }

    /** Scrolls until the element is between the header and the footer, then taps it. */
    private void pressAlex(By locator, double footerTop) {
        waitForAlexElement(locator);
        Dimension screen = driver.manage().window().getSize();
        int top = (int) (screen.getHeight() * 0.13);
        int bottom = (int) (screen.getHeight() * footerTop);
        for (int swipes = 0; swipes < 16; swipes++) {
            Rectangle place = driver.findElement(locator).getRect();
            if (place.getY() >= top && place.getHeight() > 25 && place.getY() + place.getHeight() <= bottom) {
                tapAt(place.getX() + place.getWidth() / 2, place.getY() + place.getHeight() / 2);
                waitForSecond(ALEX_QUIET_SECONDS);
                return;
            }
            ((JavascriptExecutor) driver).executeScript("mobile: swipeGesture", Map.of(
                    "left", screen.getWidth() / 5, "top", screen.getHeight() / 4,
                    "width", screen.getWidth() / 2, "height", (int) (screen.getHeight() * (footerTop - 0.27)),
                    "direction", place.getY() < top ? "down" : "up", "percent", 0.35));
            waitForSecond(1);
        }
        Assert.fail("Could not scroll to " + locator);
    }

    private void tapAt(int x, int y) {
        ((JavascriptExecutor) driver).executeScript("mobile: clickGesture", Map.of("x", x, "y", y));
    }
}
