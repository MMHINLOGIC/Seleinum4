package Happy_Path_Patient_Mobile_App.screens;

import cap.common.BaseScreen;
import cap.utilities.DateUtil;
import cap.utilities.TestDataUtil;
import io.appium.java_client.pagefactory.AndroidBy;
import io.appium.java_client.pagefactory.AndroidFindAll;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;
import java.util.List;

import static cap.utilities.SharedDriver.strExecutionID;

public class AppointmentsScreen extends BaseScreen {
    public static String strTimeSlot;

    // The footer the Appointments Future list publishes after its last row
    // (8.8.1: 'Book an Appointment with previously consulted doctor.'), used to
    // stop the Service-tab row search without matching a row.
    private static final By SERVICE_TAB_FOOTER = By.xpath(
            "//android.widget.TextView[@text='Book an Appointment with previously consulted doctor.']");

    public AppointmentsScreen(WebDriver driver) {
        super(driver);
    }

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

    @AndroidFindBy(xpath = "//android.widget.Button[@text='CONTINUE']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Send Appointment Request']")
    protected WebElement btnContinueButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='PAY AT HEALTH CENTRE']")
    @iOSXCUITFindBy(id = "Pay at Health Centre")
    protected WebElement btnPayHealthCentre;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Payment Options']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Payment Options']")
    protected WebElement elmntPaymentOptions;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Information']/following-sibling::android.widget.TextView[contains(@text,'Your appointment request for')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Information']//following::XCUIElementTypeStaticText[contains(@name,'Your appointment request for')]")
    protected WebElement popUpAppointmentInfo;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='OK']")
    @iOSXCUITFindBy(id = "OK")
    protected WebElement popUpOk;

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

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Information']/following-sibling::android.widget.TextView[contains(@text,'All payments made are collected')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Information']/following::XCUIElementTypeStaticText[contains(@name,'All payments made are collected')]")
    protected WebElement popUpPaymentInfo;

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

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='HEALTH SUMMARY']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'HEALTH SUMMARY')]")
    protected WebElement elmntHealthSummaryHeader;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='SHARE']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'Export')]")
    protected WebElement elmntExportButtonButton;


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

    private By dateStripChipsLocator() {
        return By.xpath("//android.view.View[starts-with(@text,'January ') or starts-with(@text,'February ') or starts-with(@text,'March ') or starts-with(@text,'April ') or starts-with(@text,'May ') or starts-with(@text,'June ') or starts-with(@text,'July ') or starts-with(@text,'August ') or starts-with(@text,'September ') or starts-with(@text,'October ') or starts-with(@text,'November ') or starts-with(@text,'December ')]");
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

    public void selectAppointmentDate(String strProvider, String strFutureDate) {
        waitForElement(By.xpath(strProviderTextLocator.replace("<<TEXT>>", strProvider)));
        String strDatePattern1 = "MMMM E d";
        String strDate = strFutureDate;
        verifyElementWithoutWait(elmntVisit);

        String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
        System.out.println("DATE: " + strDateValue);
        By dateChip = By.xpath(strButtonTextLocator.replace("<<TEXT>>", strDateValue));
        // Old behaviour first: the date chip is already on screen (short bounded wait for the page).
        WebElement elmntDate = null;
        long directUntil = System.currentTimeMillis() + 3000L;
        while (System.currentTimeMillis() < directUntil) {
            elmntDate = findFullyShownDateChip(dateChip);
            if (elmntDate != null) {
                break;
            }
            if (!findDateStripChips().isEmpty()) {
                // the strip is rendered but the target chip is off screen or clipped: scroll to it
                break;
            }
            waitForSecond(1);
        }
        if (elmntDate == null) {
            for (int swipe = 1; swipe <= DATE_STRIP_MAX_SWIPES; swipe++) {
                if (!swipeDateStripLeft()) {
                    break;
                }
                elmntDate = findFullyShownDateChip(dateChip);
                if (elmntDate != null) {
                    System.out.println("[appt-date] date chip '" + strDateValue + "' fully visible after " + swipe + " left swipe(s)");
                    break;
                }
            }
        }
        if (elmntDate == null) {
            throw new IllegalStateException("Appointment date '" + strDateValue + "' is not shown in the date strip after "
                    + DATE_STRIP_MAX_SWIPES + " left swipe(s)");
        }
        click(elmntDate);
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
    private static final long APPT_CONTINUE_POLL_MILLIS = 300L;
    private static final long APPT_CONFIRM_STUCK_MILLIS = 4000L;
    private static final long APPT_CONTINUE_STATE_TIMEOUT_MILLIS = 20000L;

    private void pauseAppt(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Interrupted during pauseAppt: " + e.getMessage());
        }
    }

    private boolean isApptDisplayed(By by) {
        try {
            for (WebElement element : driver.findElements(by)) {
                try {
                    if (element.isDisplayed()) {
                        return true;
                    }
                } catch (RuntimeException ignored) {
                    // element went stale while the WebView re-rendered
                }
            }
        } catch (RuntimeException e) {
            // page unavailable during a transition
        }
        return false;
    }

    private String apptAfterContinueState() {
        By sentInfo = By.xpath("//android.widget.TextView[@text='Information']/following-sibling::android.widget.TextView[contains(@text,'Your appointment request for')]");
        By paymentTitle = By.xpath("//android.widget.TextView[@text='Payment Options']");
        By payAtHealthCentre = By.xpath("//android.widget.Button[@text='PAY AT HEALTH CENTRE']");
        By anyDialogOrSpinner = By.xpath("//android.widget.TextView[@text='Information'] | //android.widget.Button[@text='OK']"
                + " | //android.widget.ProgressBar | //*[contains(@text,'Please wait') or contains(@text,'Loading')]");
        By confirmHeader = By.xpath("//android.widget.Button[@content-desc=\"Confirm Appointment\"] | //android.widget.Button[@text=\"Confirm Appointment\"]");
        By continueButton = By.xpath("//android.widget.Button[@text='CONTINUE']");
        if (isApptDisplayed(sentInfo)) {
            return "sent";
        }
        if (isApptDisplayed(paymentTitle) || isApptDisplayed(payAtHealthCentre)) {
            return "payment";
        }
        if (isApptDisplayed(anyDialogOrSpinner)) {
            return "busy";
        }
        if (isApptDisplayed(confirmHeader) && isApptDisplayed(continueButton)) {
            return "confirm";
        }
        return "unknown";
    }

    // Waits until the page after CONTINUE is identified: 'payment' or 'sent'
    // return at once; 'confirm' is returned only after the Confirm Appointment
    // page stayed unchanged (no dialog, no spinner) for APPT_CONFIRM_STUCK_MILLIS.
    private String waitForAfterContinueState(long timeoutMs) {
        long start = System.currentTimeMillis();
        long confirmSince = -1L;
        String last = "unknown";
        while (System.currentTimeMillis() - start < timeoutMs) {
            String state = apptAfterContinueState();
            last = state;
            if ("payment".equals(state) || "sent".equals(state)) {
                return state;
            }
            if ("confirm".equals(state)) {
                if (confirmSince < 0) {
                    confirmSince = System.currentTimeMillis();
                } else if (System.currentTimeMillis() - confirmSince >= APPT_CONFIRM_STUCK_MILLIS) {
                    return "confirm";
                }
            } else {
                confirmSince = -1L;
            }
            pauseAppt(APPT_CONTINUE_POLL_MILLIS);
        }
        return last;
    }

    public void tabContinueButton() {
        waitForSecond(3);
        waitForElement(btnContinueButton);
        click(btnContinueButton);
        long startedAt = System.currentTimeMillis();
        String state = waitForAfterContinueState(APPT_CONTINUE_STATE_TIMEOUT_MILLIS);
        System.out.println("[appt-continue] state after CONTINUE tap 1 ("
                + ((System.currentTimeMillis() - startedAt) / 1000) + " s): " + state);
        if ("confirm".equals(state)) {
            // The CONTINUE tap was lost: provably still on Confirm Appointment
            // (header + CONTINUE shown, no dialog, no spinner) -> re-tap ONCE.
            System.out.println("[appt-continue] still on Confirm Appointment with CONTINUE shown, no dialog/spinner - re-tapping CONTINUE once");
            startedAt = System.currentTimeMillis();
            waitForElement(btnContinueButton);
            click(btnContinueButton);
            state = waitForAfterContinueState(APPT_CONTINUE_STATE_TIMEOUT_MILLIS);
            System.out.println("[appt-continue] state after CONTINUE tap 2 ("
                    + ((System.currentTimeMillis() - startedAt) / 1000) + " s): " + state);
        }
        if ("sent".equals(state)) {
            System.out.println("[appt-continue] the app sent the appointment request right after CONTINUE and shows the Information '... was sent.' dialog (Payment Options page skipped by the app)");
        }
        if (!"payment".equals(state) && !"sent".equals(state)) {
            throw new IllegalStateException("Appointment CONTINUE did not open Payment Options or send the request (state=" + state + ")");
        }
    }
    public void tapPayHealthCentre() {
        waitForSecond(5);
        // 8.8.1 Job C: when the app submitted the appointment right after
        // CONTINUE (Information dialog 'Your appointment request for ... was
        // sent.' displayed over the Confirm Appointment page), there is no
        // Payment Options page to wait for; the next step asserts that
        // Information popup (verifyAppointmentInformation) and tapOK() closes
        // it. The booked-row assertion still verifies the appointment was really
        // created with Pay at Health Centre. Poll briefly for either the Payment
        // Options page or the already-sent dialog (the dialog can appear a few
        // seconds after CONTINUE).
        By sentInfo = By.xpath("//android.widget.TextView[@text='Information']/following-sibling::android.widget.TextView[contains(@text,'Your appointment request for')]");
        By paymentTitle = By.xpath("//android.widget.TextView[@text='Payment Options']");
        By payAtHealthCentre = By.xpath("//android.widget.Button[@text='PAY AT HEALTH CENTRE']");
        long waitStart = System.currentTimeMillis();
        while (System.currentTimeMillis() - waitStart < 15000L) {
            if (isApptDisplayed(sentInfo)) {
                System.out.println("[appt-continue] Payment Options not shown: the Information dialog already reports the appointment request as sent - nothing to pay at health centre");
                return;
            }
            if (isApptDisplayed(paymentTitle) && isApptDisplayed(payAtHealthCentre)) {
                break;
            }
            pauseAppt(400L);
        }
        if (isApptDisplayed(sentInfo)) {
            System.out.println("[appt-continue] Payment Options not shown: the Information dialog already reports the appointment request as sent - nothing to pay at health centre");
            return;
        }
        waitForElement(elmntPaymentOptions);
        waitForElement(btnPayHealthCentre);
//        tapCooridinatesByElement(btnPayHealthCentre);
        if (isApptDisplayed(sentInfo)) {
            System.out.println("[appt-continue] Payment Options not shown: the Information dialog already reports the appointment request as sent - nothing to pay at health centre");
            return;
        }
        click(btnPayHealthCentre);


    }

    public boolean verifyAppointmentInformation() {
        waitForElement(popUpAppointmentInfo);
        System.out.println("Information: " + popUpAppointmentInfo.getText());
        attachStepLog("Information", popUpAppointmentInfo.getText());
        takeScreenshot(driver);
        return verifyElement(popUpAppointmentInfo);
    }
    public void verifyAppointmentInformationios() {
waitForSecond(3);
tapByCoordinates(189,479);
    }

    public void tapOK() {
        waitForSecond(5);
//        tapByCoordinates(544,1489);
        waitForElement(popUpOk);
        click(popUpOk);
//waitForSecond(5);
//        tapByCoordinates(544,1489);
    }

    public void tapOKIOS() {
        waitForSecond(3);
       tapByCoordinates(210,497);
    }

    public static By elmntAppointmentDetails = null;

    public boolean verifyCreatedAppointmentInServiceTab(List<String> lstDetails, String strFutureDate, String strAppointment) {

System.out.println(">>>>"+lstDetails);
        System.out.println(">>>>"+strFutureDate);
        System.out.println(">>>>"+strAppointment);
        String strDatePattern1 = "dd MMM yyyy";
        String strDate = strFutureDate;

        String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
        strDateValue = strDateValue + " " + strTimeSlot.trim();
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

    public static String strAmount;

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
        waitForElement(popUpPaymentInfo);
        System.out.println("Payment Information: " + popUpPaymentInfo.getText());
        attachStepLog("Payment Information", popUpPaymentInfo.getText());
        return verifyElement(popUpPaymentInfo);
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

        String strDatePattern1 = "dd MMM yyyy";
        String strDate = strFutureDate;

        String strDateValue = DateUtil.getDate(strDate, strDatePattern1);
        strDateValue = strDateValue + " " + strTimeSlot.trim();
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
        String lower = "translate(@text,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')";
        String modern = "(//android.widget.TextView[@text=" + xpathLiteral(date) + "]"
                + "/ancestor::android.view.View["
                + ".//android.widget.TextView[contains(" + lower + "," + xpathLiteral(lowerOf(status)) + ")]"
                + " and .//android.widget.TextView[contains(" + lower + "," + xpathLiteral(lowerOf(provider)) + ")]"
                + " and .//android.widget.TextView[contains(" + lower + "," + xpathLiteral(lowerOf(location)) + ")]"
                + " and .//android.widget.TextView[contains(" + lower + "," + xpathLiteral(lowerOf(paymentStatus)) + ")]"
                + " and .//android.widget.TextView[contains(" + lower + "," + xpathLiteral(lowerOf(reason)) + ")]"
                + "][1]/android.widget.TextView[@text=" + xpathLiteral(date) + "])";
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


    public void selectHealthSummaryExport() {
        waitForSecond(5);
        waitForElement(elmntHealthSummaryHeader);
        verifyElement(elmntHealthSummaryHeader);
        waitForElement(elmntExportButtonButton);
        click(elmntExportButtonButton);

    }
}
