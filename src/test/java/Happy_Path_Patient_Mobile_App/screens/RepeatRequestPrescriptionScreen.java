package Happy_Path_Patient_Mobile_App.screens;

import Happy_Path_Patient_Mobile_App.DemoScreenContainer;
import cap.common.BaseScreen;
import io.appium.java_client.pagefactory.*;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RepeatRequestPrescriptionScreen extends BaseScreen {

    // ---------- Variables ----------

    @AndroidFindAll({
            @AndroidBy(xpath = "//android.widget.Button[@text='Next']"),
            @AndroidBy(xpath = "//android.widget.Button[@text='NEXT']"),
            @AndroidBy(xpath = "//android.widget.TextView[@text='Next']")
    })
    @iOSXCUITFindAll({
            @iOSXCUITBy(xpath = "//XCUIElementTypeLink[@name='Next']"),
            @iOSXCUITBy(xpath = "//XCUIElementTypeButton[@name='NEXT']")
    })
    protected WebElement btnNext;

    //    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Payment Status: Approved')]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Payment Staus:']/following-sibling::XCUIElementTypeStaticText[@name='Approved']")
//    protected WebElement elmntStatusApproved;

    @AndroidFindAll({
            @AndroidBy(xpath = "//android.widget.TextView[contains(@text,'Payment Status: APPROVED')]"),
            @AndroidBy(xpath = "//android.widget.TextView[contains(@text,'Payment Status: Approved')]")
    })
    @iOSXCUITFindAll({
            @iOSXCUITBy(xpath = "//XCUIElementTypeStaticText[@name='Payment Staus:']/following-sibling::XCUIElementTypeStaticText[@name='Approved']"),
    })
    protected WebElement elmntStatusApproved;

    // 8.8.1 (MMH-881 Job A survey probe 881home2-jobA-probe2, 2026-12-20): the RRP
    // wizard is a WebView SPA. After a tap the app normally opens the next step
    // page, but in some runs it either drops the tap (stays on the same page) or
    // races ahead and lands further down the wizard without the test's tap (a
    // single tap on 'Repeat New Prescription' was seen on Select Medications with
    // steps 1 and 2 green; v2 failures of S1/S2/S5/Rule A/Rule C/Named Provider all
    // ended on Select Medications while the test still looked for the provider or
    // for Select Location). The three selection methods below therefore wait for
    // the real page instead of a fixed 4 s sleep, re-tap (bounded) only while the
    // app is still on the same page, and when the app skipped a page they go back
    // (wizard stepper circle '2' -> Select Provider, header back button -> landing)
    // and select the data's location/provider. A skipped page is never accepted.
    private static final String RP_PAGE_LANDING = "landing";
    private static final String RP_PAGE_LOCATION = "location";
    private static final String RP_PAGE_PROVIDER = "provider";
    private static final String RP_PAGE_MEDICATIONS = "medications";
    private static final String RP_PAGE_LATER = "later";
    // MMH-881 fix 3b (full run v3 evidence): the dedicated 'Repeat Prescription
    // Status' page (header back control + title; body 'No records found.' or
    // the request cards list) is a known alternative page, not 'unknown'.
    private static final String RP_PAGE_STATUS = "status";
    private static final String RP_PAGE_UNKNOWN = "unknown";

    // 8.8.1 Job D (2026-12-20; v2 run S2 line 47 / S3 line 77 and jobD-s2base1
    // at 89396c0): the 8.8.1 payment status page shows 'Payment Status: APPROVED'
    // below 'Transaction Ref: ...'. In the earlier passing runs the WebView
    // published ONE TextView carrying both paragraphs ("Transaction Ref: ...\n\n
    // Payment Status: APPROVED", log 881home2-apptS2pay-v1.log), but in the
    // failing runs no TextView contained that joined string, so the old
    // single-TextView contains(@text,'Payment Status: APPROVED') locator timed
    // out for 30 s while the screen clearly showed 'Payment Status: APPROVED'.
    // The check below requires BOTH the 'Payment Status' label AND the APPROVED
    // value - on the same node (earlier passing shape) or as label directly
    // followed / preceded by the value node (split nodes) - so a bare 'APPROVED'
    // or a bare label can never pass. Payment page nodes are dumped while
    // waiting (log marker [payment-status]).
    private static final String PAYMENT_APPROVED_UPPER = "APPROVED";
    private static final String PAYMENT_APPROVED_MIXED = "Approved";

    public RepeatRequestPrescriptionScreen(WebDriver driver) {
        super(driver);
    }

    // ---------- Elements ----------

    //    public static String strTransactionRef = null;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Repeat Prescriptions']")
    @iOSXCUITFindBy(id = "Repeat Prescriptions")
    protected WebElement elmntRepeatPrescriptions;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Select Location']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Select Location']")
    protected WebElement elmntSelectLocation;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Repeat New Prescription']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Select Location']")
    protected WebElement elmntSelectRepeatNewPrescriptionOption;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Select Provider']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Select Provider']")
    protected WebElement elmntSelectProvider;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Select Medications']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Select Medications']")
    protected WebElement elmntSelectMedications;

    @AndroidFindBy(xpath = "(//android.widget.CheckBox)[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Select Medications']")
    protected WebElement elmntSelectMedicationsCheckBox;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Continue']")
    @iOSXCUITFindBy(id = "Continue")
    protected WebElement btnContinue;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'$')]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'$')])[1]")
    protected WebElement elmntAmount;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Payment Checkout']")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Payment Checkout'])[1]")
    protected WebElement elmntPaymentCheckout;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Pickup Method/Urgency']")
//    @iOSXCUITFindBy(id = "")
    protected WebElement elmntPickupMethodUrgency;

    @AndroidFindBy(xpath = "(//android.widget.EditText)[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Customer number:']/following:: XCUIElementTypeTextField")
    protected WebElement txtBoxCustomerNumber;

    @AndroidFindBy(xpath = "(//android.widget.EditText)[2]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Password:']/following:: XCUIElementTypeSecureTextField")
    protected WebElement txtBoxPassword;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Select pickup method']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Select pickup method']")
    protected WebElement elmntSelectPickupMethod;

    @AndroidFindBy(xpath = "(//android.widget.RadioButton)[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Select pickup method']")
    protected WebElement elmntSelectPickupMethodSSTP;

    @AndroidFindBy(xpath = "(//android.widget.RadioButton)[3]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Select pickup method']")
    protected WebElement elmntSelectPickupMethodDMBP;

    @AndroidFindBy(xpath = "(//android.widget.RadioButton)[5]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Select pickup method']")
    protected WebElement elmntSelectPickupMethodPTCS;

    @AndroidFindBy(xpath = "(//android.widget.RadioButton)[7]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Select pickup method']")
    protected WebElement elmntSelectPickupMethodSSBP;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Select script urgency']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Select script urgency']")
    protected WebElement elmntSelectScriptUrgency;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='SEND PRESCRIPTION REQUEST']")
    @iOSXCUITFindBy(id = "Repeat prescription request")
    protected WebElement elmntRepeatPrescriptionRequest;

    @AndroidFindBy(xpath = "//android.widget.EditText")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Message\"]")
    protected WebElement txtMessage;

    @AndroidFindAll({
//            @AndroidBy(xpath = "(//android.widget.Switch[contains(@text,'I have read and accept the terms and conditions for this service.')])[1]"),
//            @AndroidBy(xpath = "(//android.widget.CheckBox[contains(@text,'terms and conditions')])[1]"),
            @AndroidBy(xpath = "//android.view.View/android.widget.Switch")
    })
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeSwitch[contains(@name,'terms and conditions')]")
    protected WebElement toggleTermsAndConditions;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='SEND PRESCRIPTION REQUEST']")
    @iOSXCUITFindBy(id = "Send prescription request")
    protected WebElement btnSendPrescriptionRequest;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Services']")
    @iOSXCUITFindBy(id = "Services")
    protected WebElement elmntServicesHeader;

    @AndroidFindBy(xpath = "(//android.widget.Image)[2]")
    @iOSXCUITFindBy(id = "sync")
    protected WebElement elmntSyncView;

    // 8.8.1 (appium-mcp probe 2026-12-19): the status page header is a Button
    // with text='Repeat prescription status' (no content-desc). The 8.7.6
    // content-desc branch stays first.
    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"Repeat prescription status\"] | //android.widget.Button[@text=\"Repeat prescription status\"]")
    @iOSXCUITFindBy(id = "Repeat prescription status")
    protected WebElement elmntRepeatPrescriptionStatus;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Repeat Prescriptions')]")
    @iOSXCUITFindBy(id = "Repeat prescription status")
    protected WebElement elmntRepeatPrescription;

    @AndroidFindBy(xpath = "(//android.view.View[@text='medkit Services'])[1]")
    @iOSXCUITFindBy(id = "medkit Services")
    protected WebElement elmntServicesIcon;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Select Pharmacy']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Select Pharmacy']")
    protected WebElement elmntSelectPharmacyHearder;

    @AndroidFindBy(xpath = "//android.view.View[@text='Find A Pharmacy']")
    @iOSXCUITFindBy(id = "Find A Pharmacy")
    protected WebElement elmntFindAPharmacy;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Select Suburb/Town*']")
    @iOSXCUITFindBy(id = "Select Suburb/Town*")
    protected WebElement elmntSelectSuburbTown;

    @AndroidFindBy(xpath = "(//android.view.View[@text])[1]")
//    @iOSXCUITFindBy(id = "")
    protected WebElement elmntTownAndPharmacy;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Select Pharmacy*']")
    @iOSXCUITFindBy(id = "Select Pharmacy*")
    protected WebElement elmntSelectPharmacy;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text,'Account2Account')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='Account2Account']")
    protected WebElement elmntAccount2Account;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Back to pharmacy list']")
    @iOSXCUITFindBy(id = "Back to pharmacy list")
    protected WebElement elmntPharmacyList;

    @AndroidFindBy(xpath = "(//android.widget.Image)[1]")
    @iOSXCUITFindBy(id = "Back to pharmacy list")
    protected WebElement elmntFindAPharmacydata;

    @AndroidFindBy(xpath = "(//android.widget.Button)[2]")
    @iOSXCUITFindBy(id = "Back to pharmacy list")
    protected WebElement elmntBacktoPharmacyListBachArrow;

    @AndroidFindBy(xpath = "(//android.widget.CheckBox)[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeSwitch[1]")
    protected WebElement chkPharmacy;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='CONTINUE']")
    @iOSXCUITFindBy(id = "Continue")
    protected WebElement btnContinueInPharmacy;

    @AndroidFindBy(xpath = "//android.view.View[@text='Add Delivery Address']")
    @iOSXCUITFindBy(id = "Select Delivery Address")
    protected WebElement elmntSelectDeliveryAddress;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Add Delivery Address']")
    @iOSXCUITFindBy(id = "Add Delivery Address")
    protected WebElement elmntAddDeliveryAddress;

    // 8.8.1 (probe 2026-12-19): the delivery-address form publishes the Home
    // radio caption with a leading space (' Home'); the 8.7.6 caption stays
    // first in the union.
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Home'] | //android.widget.TextView[@text=' Home']")
    @iOSXCUITFindBy(id = "Work")
    protected WebElement rdoHome;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Unit No')]//following-sibling::android.view.View//following-sibling::android.widget.EditText")
    @iOSXCUITFindBy(id = "Unit No *")
    protected WebElement txtUnitNo;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Street')]//following-sibling::android.view.View//following-sibling::android.widget.EditText")
    @iOSXCUITFindBy(id = "Street *")
    protected WebElement txtStreet;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'City')]//following-sibling::android.view.View//following-sibling::android.widget.EditText")
    @iOSXCUITFindBy(id = "City *")
    protected WebElement txtCity;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Please select an account you would like us to deduct your payment from:')]")
    protected WebElement txtSelectAccount;

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='PxPayAccount2AccountAuth_Logo']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Account2Account Payment']")
    protected WebElement txtAccount2Account;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='SELECT']")
    @iOSXCUITFindBy(id = "Select")
    protected WebElement btnSelect;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Back to address list']")
    @iOSXCUITFindBy(id = "Back to address list")
    protected WebElement elmntBackToAddress;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Payment Success')]")
    protected WebElement txtPaymentSuccess;

    @AndroidFindBy(xpath = "//android.widget.CheckBox")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='I have read and accepted the']")
    protected WebElement chkBoxTermsAndCondition;

    @AndroidFindBy(xpath = "//android.view.View[contains(@text,'Please enter the A2A test credentials:')]")
    @iOSXCUITFindBy(id = "Please enter the A2A test credentials:")
    protected WebElement txtEnterCredentials;

    @iOSXCUITFindBy(id = "Done")
    protected WebElement btnDone;

    @AndroidFindBy(xpath = "(//android.view.View[@resource-id='PxPayAccount2AccountAuth_1']/android.view.View/android.view.View/android.view.View)[2]")
    @iOSXCUITFindBy(id = "Please enter the A2A test credentials:")
    protected WebElement SelectAvailableBank;

    @AndroidFindBy(xpath = "(//android.widget.RadioButton[@checked='true'])[3]")
    @iOSXCUITFindBy(xpath = "//android.widget.TextView[contains(@text,'Select script urgency')]")
    protected WebElement elmntSelectscripturgencyText;

    // ---------- Locators ----------

    String strViewPickUpMethodTextLocator = new StringBuilder()
            .append("(//android.widget.TextView[@text='")
            .append("<<TEXT>>").append("'])[1]").toString();

    String strViewPickUpMethodTextLocatorIOS = new StringBuilder()
            .append("(//XCUIElementTypeStaticText[@name='")
            .append("<<TEXT>>").append("']//following::XCUIElementTypeStaticText[@name='View'])[1]").toString();

    String strContainsTextViewLocator = new StringBuilder()
            .append("//android.widget.TextView[contains(@text,\"")
            .append("<<TEXT>>").append("\")]").toString();

    String strContainsTextViewLocatorIOS = new StringBuilder()
            .append("//XCUIElementTypeStaticText[contains(@name,\"")
            .append("<<TEXT>>").append("\")]").toString();

    String strTextViewLocator = new StringBuilder()
            .append("//android.widget.TextView[@text='")
            .append("<<TEXT>>").append("']").toString();

    String strStaticTextLocatorIOS = new StringBuilder()
            .append("//XCUIElementTypeStaticText[@name='")
            .append("<<TEXT>>").append("']").toString();

    String strLocationLocator = new StringBuilder()
            .append("//android.view.View/android.widget.TextView[@text='")
            .append("<<LOCATION>>").append("']").toString();

    String strLocationLocatorIOS = new StringBuilder()
            .append("//XCUIElementTypeImage[@name='cart']/preceding::XCUIElementTypeStaticText[@name='")
            .append("<<LOCATION>>").append("'][1]").toString();

    String strRadioButtonTextLocator = new StringBuilder()
            .append("//android.widget.TextView[@text='")
            .append("<<TEXT>>").append("']").toString();

    //android.widget.TextView[@text='Patient to Collect Script']

    String strOtherTextLocatorIOS = new StringBuilder()
            .append("//XCUIElementTypeOther[@name='")
            .append("<<TEXT>>").append("']").toString();

    //android.widget.RadioButton[contains(@text,'ANZ')]
    String rdoBtnSelectBank = new StringBuilder()
            .append("//android.widget.CheckedTextView[contains(@text,'")
            .append("<<TEXT>>").append("')]").toString();

    String strRdoBtnSelectBankIOS = new StringBuilder()
            .append("//XCUIElementTypeStaticText[@name='")
            .append("<<TEXT>>").append("']").toString();

    //android.widget.RadioButton[contains(@text,'Payment Success')]
    String rdoBtnSelectBankAccount = new StringBuilder()
            .append("//android.widget.RadioButton[@text='")
            .append("<<TEXT>>").append("']").toString();

    String strContainsRadioButtonTextLocator = new StringBuilder()
            .append("(//android.widget.TextView[contains(@text,'")
            .append("<<TEXT>>").append("')])[1]").toString();

    //android.widget.RadioButton[@checked='true']

    String strContainsOtherTextLocatorIOS = new StringBuilder()
            .append("//XCUIElementTypeOther[contains(@name,'")
            .append("<<TEXT>>").append("')]").toString();

    String strContainsCheckedTextLocator = new StringBuilder()
            .append("//android.widget.CheckBox[contains(@text,'")
            .append("<<TEXT>>").append("')]").toString();

    String strContainsSwitchTextLocatorIOS = new StringBuilder()
            .append("//XCUIElementTypeSwitch[contains(@name,'")
            .append("<<TEXT>>").append("')]").toString();

    private static final By PICKUP_METHOD_HEADER = By.xpath(
            "//android.widget.TextView[@text='Select pickup method']");
    private static final By SCRIPT_URGENCY_HEADER = By.xpath(
            "//android.widget.TextView[@text='Select script urgency']");
    private static final By SEND_PRESCRIPTION_REQUEST_BUTTON = By.xpath(
            "//android.widget.Button[@text='SEND PRESCRIPTION REQUEST']");
    private static final By SELECT_PHARMACY_HEADER = By.xpath("//android.widget.TextView[@text='Select Pharmacy']");
    private static final By SELECT_MEDICATIONS_HEADER = By.xpath(
            "//android.widget.TextView[@text='Select Medications']");
    private static final By SELECT_PROVIDER_HEADER = By.xpath("//android.widget.TextView[@text='Select Provider']");
    private static final By SELECT_LOCATION_HEADER = By.xpath("//android.widget.TextView[@text='Select Location']");
    private static final By NEW_PRESCRIPTION_HEADER = By.xpath(
            "//android.widget.TextView[@text='Repeat New Prescription']");
    private static final By REPEAT_PRESCRIPTIONS_BACK_BUTTON = By.xpath(
            "//android.widget.Button[@text='Repeat Prescriptions']");
    private static final By STEP_TWO_BUTTON = By.xpath("//android.view.View[@clickable='true' and @text='2']");
    private static final By TERMS_SWITCH = By.xpath("//android.view.View/android.widget.Switch");
    private static final By TERMS_TOGGLE = By.xpath("(//android.widget.ToggleButton)[1]");
    private static final By FAVOURITES_TAB = By.xpath("//android.view.View[@text='Favourites']");
    private static final By FIND_A_PHARMACY_TAB = By.xpath("//android.view.View[@text='Find A Pharmacy']");
    private static final By BACK_TO_PHARMACY_LIST = By.xpath(
            "//android.widget.TextView[@text='Back to pharmacy list']");
    private static final By FIRST_CHECKBOX = By.xpath("(//android.widget.CheckBox)[1]");
    private static final By CONTINUE_BUTTON = By.xpath("//android.widget.Button[@text='CONTINUE']");
    private static final By PAGE_TEXTS_AND_CHECKBOXES = By.xpath(
            "//*[@text!='' or @class='android.widget.CheckBox']");
    private static final By DOCTOR_NAME_OR_SEND_REQUEST = By.xpath(
            "//*[@text='Doctor name' or @text='SEND PRESCRIPTION REQUEST']");
    private static final By ADD_DELIVERY_ADDRESS = By.xpath("//android.view.View[@text='Add Delivery Address']");
    private static final By SELECT_BUTTON = By.xpath("//android.widget.Button[@text='SELECT']");
    private static final By ALL_TEXTS_AND_DESCRIPTIONS = By.xpath("//*[@text!='' or @content-desc!='']");
    private static final By APPROVED_PAYMENT_STATUS = By.xpath("//*[(contains(@text,'Payment Status') or contains(@content-desc,'Payment Status'))"
            + " and (contains(@text,'APPROVED') or contains(@text,'Approved')"
            + " or contains(@content-desc,'APPROVED') or contains(@content-desc,'Approved'))]");
    private static final By APPROVED_AFTER_PAYMENT_STATUS = By.xpath("//*[(contains(@text,'Payment Status') or contains(@content-desc,'Payment Status'))]"
            + "/following-sibling::*[1][@text='APPROVED' or @text='Approved'"
            + " or @content-desc='APPROVED' or @content-desc='Approved']");
    private static final By APPROVED_BEFORE_PAYMENT_STATUS = By.xpath("//*[@text='APPROVED' or @text='Approved' or @content-desc='APPROVED' or @content-desc='Approved']"
            + "/preceding-sibling::*[1][contains(@text,'Payment Status') or contains(@content-desc,'Payment Status')]");
    private static final String strMedicationCheckBoxLocator =
            "(//android.widget.TextView[@text=<<TEXT>>]"
                    + "/ancestor::android.view.View[.//android.widget.CheckBox][1]//android.widget.CheckBox)[1]";
    private static final String strAnyTextLocator =
            "//*[@text=<<TEXT>>]";
    private static final String strContainsAnyTextLocator =
            "//*[contains(@text,<<TEXT>>)]";
    private static final String strPharmacyNameLocator =
            "//android.widget.TextView[@text=<<TEXT>>]";

    // ---------- Functions ----------

    private void pauseMillis(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Interrupted during pauseMillis: " + e.getMessage());
        }
    }

    private boolean isRpShown(By by) {
        try {
            return !driver.findElements(by).isEmpty();
        } catch (RuntimeException e) {
            // page is mid-transition; treated as not identified on this poll only
            return false;
        }
    }

    private String currentRpPage() {
        if (isRpShown(PICKUP_METHOD_HEADER)
                || isRpShown(SCRIPT_URGENCY_HEADER)
                || isRpShown(SEND_PRESCRIPTION_REQUEST_BUTTON)
                || isRpShown(SELECT_PHARMACY_HEADER)) {
            return RP_PAGE_LATER;
        }
        if (isRpShown(SELECT_MEDICATIONS_HEADER)) {
            return RP_PAGE_MEDICATIONS;
        }
        if (isRpShown(SELECT_PROVIDER_HEADER)) {
            return RP_PAGE_PROVIDER;
        }
        if (isRpShown(SELECT_LOCATION_HEADER)) {
            return RP_PAGE_LOCATION;
        }
        // MMH-881 fix 3b: positively identified 'Repeat Prescription Status'
        // page via the shared handler (header/title, or 'No records found.'
        // without the landing option); both empty and list variants.
        if (DemoScreenContainer.appPopupHandler.isRepeatPrescriptionStatusPageShown()) {
            return RP_PAGE_STATUS;
        }
        if (isRpShown(NEW_PRESCRIPTION_HEADER)) {
            return RP_PAGE_LANDING;
        }
        return RP_PAGE_UNKNOWN;
    }

    private String waitForRpPage(String expected, long timeoutMs) {
        long start = System.currentTimeMillis();
        String page = currentRpPage();
        while (!expected.equals(page) && System.currentTimeMillis() - start < timeoutMs) {
            pauseMillis(250L);
            page = currentRpPage();
        }
        return page;
    }

    // Waits until a known page other than fromPage is displayed (transitional
    // 'unknown' polls are skipped); returns the last identified page on timeout.
    private String waitForRpPageAfter(String fromPage, long timeoutMs) {
        long start = System.currentTimeMillis();
        String page = currentRpPage();
        while (System.currentTimeMillis() - start < timeoutMs) {
            page = currentRpPage();
            if (!fromPage.equals(page) && !RP_PAGE_UNKNOWN.equals(page)) {
                return page;
            }
            pauseMillis(250L);
        }
        return currentRpPage();
    }

    // Waits until `expected` is displayed continuously for stableMs. A page the
    // app only flashes before racing on (v2 run Rule A: Select Location was seen
    // and then the app was on Select Medications with steps 1 and 2 green before
    // verifyAllLocationDisplayed could read it) is not accepted: the helper
    // returns the page the app moved to instead. `fromPage` and 'unknown' polls
    // are treated as transitional and ignored.
    private String waitForStableRpPage(String expected, String fromPage, long stableMs, long timeoutMs) {
        long start = System.currentTimeMillis();
        long since = -1L;
        String page = currentRpPage();
        while (System.currentTimeMillis() - start < timeoutMs) {
            page = currentRpPage();
            if (expected.equals(page)) {
                if (since < 0) {
                    since = System.currentTimeMillis();
                } else if (System.currentTimeMillis() - since >= stableMs) {
                    return expected;
                }
            } else if (!fromPage.equals(page) && !RP_PAGE_UNKNOWN.equals(page)) {
                return page;
            } else {
                since = -1L;
            }
            pauseMillis(250L);
        }
        return currentRpPage();
    }

    // Polls for a row on the expected page: returns true as soon as the row is
    // visible, false as soon as the app has moved to another known page.
    private boolean waitForRpRowOnPage(By row, String expectedPage, long timeoutMs) {
        long start = System.currentTimeMillis();
        while (System.currentTimeMillis() - start < timeoutMs) {
            if (verifyElement(row)) {
                return true;
            }
            String p = currentRpPage();
            if (!expectedPage.equals(p) && !RP_PAGE_UNKNOWN.equals(p)) {
                return false;
            }
            pauseMillis(250L);
        }
        return verifyElement(row);
    }

    private boolean tapHeaderBackToLanding() {
        if (isRpShown(REPEAT_PRESCRIPTIONS_BACK_BUTTON)) {
            click(elmntRepeatPrescriptions);
            System.out.println("[rrp] tapped the RRP header back button ('Repeat Prescriptions') to return to the landing page");
            return true;
        }
        return false;
    }

    public void selectLocation(String strLocation) {
        System.out.println("Location: " + strLocation);
        attachStepLog("Location", strLocation);
        // 8.8.1 Job A: wait for the real Select Location page instead of a fixed 4 s sleep.
        String page = currentRpPage();
        if (RP_PAGE_UNKNOWN.equals(page)) {
            page = waitForRpPage(RP_PAGE_LOCATION, 30000L);
        }
        if (RP_PAGE_STATUS.equals(page)) {
            System.out.println("[rrp] Repeat Prescription Status page shown before Select Location; recovering to the landing page through the shared handler");
            String statusRecovery = DemoScreenContainer.appPopupHandler.recoverFromRepeatPrescriptionStatusPageToLanding();
            page = currentRpPage();
            System.out.println("[rrp] after Repeat Prescription Status page recovery: " + statusRecovery + " -> page=" + page);
        }
        if (RP_PAGE_LANDING.equals(page)) {
            // the wizard has not started (e.g. the landing tap was dropped earlier)
            selectRepeatNewPrescription();
            page = RP_PAGE_LOCATION;
        } else if (RP_PAGE_PROVIDER.equals(page) || RP_PAGE_MEDICATIONS.equals(page) || RP_PAGE_LATER.equals(page)) {
            // the app ran ahead of the test without a location tap: return to the landing
            // page and enter the wizard again so the data's location is really selected.
            System.out.println("[rrp] app is past Select Location before a location tap (page=" + page + "); returning to landing");
            if (tapHeaderBackToLanding()) {
                page = waitForRpPage(RP_PAGE_LANDING, 15000L);
            }
            if (RP_PAGE_LANDING.equals(page)) {
                selectRepeatNewPrescription();
                page = RP_PAGE_LOCATION;
            }
        }
        if (!RP_PAGE_LOCATION.equals(page)) {
            String visibleTexts = DemoScreenContainer.appPopupHandler.visibleTextSummaryCapped(1500);
            System.out.println("[rrp] Select Location page is not displayed before selecting the location (page=" + page
                    + "); visible texts: " + visibleTexts);
            throw new IllegalStateException("Select Location page is not displayed before selecting the location (page="
                    + page + "); visible texts: " + visibleTexts);
        }
        By locationRow = By.xpath(strLocationLocator.replace("<<LOCATION>>", strLocation));
        String history = page;
        int tap = 1;
        int recoveries = 0;
        while (tap <= 3) {
            page = currentRpPage();
            if (RP_PAGE_UNKNOWN.equals(page)) {
                page = waitForRpPage(RP_PAGE_LOCATION, 5000L);
            }
            if (RP_PAGE_STATUS.equals(page)) {
                // MMH-881 fix 3b: the Repeat Prescription Status page is shown
                // instead of Select Location; recover to landing through the
                // shared handler and enter the wizard again (bounded).
                recoveries++;
                System.out.println("[rrp] app left Select Location for the Repeat Prescription Status page before the location tap; recovery " + recoveries);
                history = history + " [left:" + page + "]";
                if (recoveries > 3) {
                    break;
                }
                String statusRecovery = DemoScreenContainer.appPopupHandler.recoverFromRepeatPrescriptionStatusPageToLanding();
                page = currentRpPage();
                history = history + " -> " + page;
                System.out.println("[rrp] after Repeat Prescription Status page recovery: " + statusRecovery + " -> page=" + page);
                if (RP_PAGE_LOCATION.equals(page)) {
                    // recovered directly onto Select Location; continue below
                } else if (RP_PAGE_LANDING.equals(page)) {
                    selectRepeatNewPrescription();
                    page = RP_PAGE_LOCATION;
                } else {
                    break;
                }
            } else if (!RP_PAGE_LOCATION.equals(page)) {
                // the app raced past Select Location before the location tap: go back
                // to the landing page and enter the wizard again (bounded).
                recoveries++;
                System.out.println("[rrp] app left Select Location before the location tap (page=" + page + "); recovery " + recoveries);
                history = history + " [left:" + page + "]";
                if (recoveries > 3 || !tapHeaderBackToLanding()) {
                    break;
                }
                page = waitForRpPage(RP_PAGE_LANDING, 15000L);
                history = history + " -> " + page;
                if (!RP_PAGE_LANDING.equals(page)) {
                    break;
                }
                selectRepeatNewPrescription();
                page = RP_PAGE_LOCATION;
            }
            if (!waitForRpRowOnPage(locationRow, RP_PAGE_LOCATION, 30000L)) {
                String afterWait = currentRpPage();
                if (!RP_PAGE_LOCATION.equals(afterWait) && !RP_PAGE_UNKNOWN.equals(afterWait)) {
                    // app moved away while the location list was still rendering
                    System.out.println("[rrp] app left Select Location while waiting for the location row (page=" + afterWait + ")");
                    history = history + " [left:" + afterWait + "]";
                    continue;
                }
            }
            WebElement elmntLocation = waitForElement(locationRow);
            click(elmntLocation);
            tap++;
            page = waitForRpPageAfter(RP_PAGE_LOCATION, 15000L);
            history = history + " -> " + page;
            System.out.println("[rrp] after location tap " + (tap - 1) + ": page=" + page);
            if (RP_PAGE_PROVIDER.equals(page) || RP_PAGE_MEDICATIONS.equals(page) || RP_PAGE_LATER.equals(page)) {
                break;
            }
            System.out.println("[rrp] still on Select Location after the location tap (dropped tap) - re-tapping");
        }
        if (!RP_PAGE_PROVIDER.equals(page) && !RP_PAGE_MEDICATIONS.equals(page) && !RP_PAGE_LATER.equals(page)) {
            String visibleTexts = DemoScreenContainer.appPopupHandler.visibleTextSummaryCapped(1500);
            System.out.println("[rrp] Location selection did not advance the RRP wizard (page history: " + history
                    + "); visible texts: " + visibleTexts);
            throw new IllegalStateException("Location selection did not advance the RRP wizard (page history: "
                    + history + "); visible texts: " + visibleTexts);
        }
    }

    public void verifyAllLocationDisplayed(List<String> strLocation) {
        waitForElement(elmntSelectLocation);
        WebElement elmntLocation = waitForElement(By.xpath(strLocationLocator.replace("<<LOCATION>>", strLocation.get(0))));
        verifyElement(elmntLocation);
        WebElement elmntLocation1 = waitForElement(By.xpath(strLocationLocator.replace("<<LOCATION>>", strLocation.get(5))));
        verifyElement(elmntLocation1);
        WebElement elmntLocation2 = waitForElement(By.xpath(strLocationLocator.replace("<<LOCATION>>", strLocation.get(6))));
        verifyElement(elmntLocation2);
        System.out.println("All Location Displayed");
    }

    public void verifyDefaultLocationDisplayed(List<String> strLocation) {
        waitForElement(elmntSelectLocation);
        WebElement elmntLocation = waitForElement(By.xpath(strLocationLocator.replace("<<LOCATION>>", strLocation.get(0))));
        verifyElement(elmntLocation);
        System.out.println("Default Location Displayed");
    }

    public void selectRepeatNewPrescription() {
        // 8.8.1 Job A: page-aware entry into the RRP wizard. The page reached after
        // tapping 'Repeat New Prescription' is observed instead of assuming a fixed
        // 4 s wait: landing (tap dropped -> re-tap), Select Location (done) or further
        // down the wizard (app raced ahead -> header back to landing and re-enter).
        // The method only returns once the Select Location page is really displayed,
        // so Rule A's verifyAllLocationDisplayed checks the real locations page and
        // the following steps select the data's location/provider.
        String page = currentRpPage();
        if (RP_PAGE_UNKNOWN.equals(page)) {
            page = waitForRpPage(RP_PAGE_LANDING, 30000L);
        }
        if (RP_PAGE_PROVIDER.equals(page) || RP_PAGE_MEDICATIONS.equals(page) || RP_PAGE_LATER.equals(page)) {
            System.out.println("[rrp] app opened inside the wizard (page=" + page + "); returning to the landing page");
            if (tapHeaderBackToLanding()) {
                page = waitForRpPage(RP_PAGE_LANDING, 15000L);
            }
        }
        String history = page;
        for (int tap = 1; tap <= 3; tap++) {
            if (RP_PAGE_STATUS.equals(page)) {
                // MMH-881 fix 3b (v3 evidence): the app opened the Repeat
                // Prescription Status page instead of Select Location. Recover
                // to the landing page through the shared handler and enter
                // Repeat New Prescription again (bounded); the real Select
                // Location page is still required.
                System.out.println("[rrp] Repeat Prescription Status page shown instead of Select Location (attempt " + tap
                        + "); recovering to the landing page through the shared handler");
                String statusRecovery = DemoScreenContainer.appPopupHandler.recoverFromRepeatPrescriptionStatusPageToLanding();
                page = currentRpPage();
                history = history + " [status:" + statusRecovery + "] -> " + page;
                System.out.println("[rrp] after Repeat Prescription Status page recovery: page=" + page);
            }
            if (RP_PAGE_LOCATION.equals(page)) {
                // only return once Select Location stays displayed (a transient page
                // that the app leaves on its own is treated as a skip)
                page = waitForStableRpPage(RP_PAGE_LOCATION, RP_PAGE_LANDING, 2500L, 10000L);
                if (RP_PAGE_LOCATION.equals(page)) {
                    return;
                }
                history = history + " [unstable:" + page + "]";
                System.out.println("[rrp] Select Location did not stay displayed (page=" + page + ")");
            }
            if (RP_PAGE_PROVIDER.equals(page) || RP_PAGE_MEDICATIONS.equals(page) || RP_PAGE_LATER.equals(page)) {
                System.out.println("[rrp] app skipped Select Location after Repeat New Prescription (page=" + page + "); returning to landing and re-entering");
                if (!tapHeaderBackToLanding()) {
                    break;
                }
                page = waitForRpPage(RP_PAGE_LANDING, 15000L);
                history = history + " -> " + page;
                if (!RP_PAGE_LANDING.equals(page)) {
                    break;
                }
            }
            if (!RP_PAGE_LANDING.equals(page)) {
                break;
            }
            waitForElement(elmntSelectRepeatNewPrescriptionOption);
            click(elmntSelectRepeatNewPrescriptionOption);
            page = waitForStableRpPage(RP_PAGE_LOCATION, RP_PAGE_LANDING, 2500L, 20000L);
            history = history + " -> " + page;
            System.out.println("[rrp] after Repeat New Prescription tap " + tap + ": page=" + page);
            if (RP_PAGE_LOCATION.equals(page)) {
                return;
            }
        }
        if (!RP_PAGE_LOCATION.equals(page)) {
            String visibleTexts = DemoScreenContainer.appPopupHandler.visibleTextSummaryCapped(1500);
            System.out.println("[rrp] Select Location guard failed; page history: " + history
                    + "; visible texts: " + visibleTexts);
            throw new IllegalStateException("Select Location page did not stay displayed after tapping Repeat New Prescription (page history: "
                    + history + "); visible texts: " + visibleTexts);
        }
    }

    public void selectLocationIOS(String strLocation) {
        System.out.println("Location: " + strLocation);
        attachStepLog("Location", strLocation);
        waitForSecond(4);
        waitForElementIgnoreStale(elmntRepeatPrescriptions);
        waitForElement(elmntSelectLocation);
        System.out.println("elmntLocation>> " + By.xpath(strLocationLocatorIOS.replace("<<LOCATION>>", strLocation)));
        WebElement elmntLocation = waitForElement(By.xpath(strLocationLocatorIOS.replace("<<LOCATION>>", strLocation)));
        click(elmntLocation);
    }

    // When the app skipped Select Provider after the location tap and landed on
    // Select Medications (survey probe 881home2-jobA-probe2: stepper circle '2' is
    // clickable on Select Medications and opens Select Provider for the same
    // location), go back to Select Provider so the data's provider is selected.
    private String goBackToRpProvider() {
        String page = currentRpPage();
        String history = page;
        By stepper2 = STEP_TWO_BUTTON;
        for (int cycle = 1; cycle <= 3; cycle++) {
            if (!RP_PAGE_MEDICATIONS.equals(page) && !RP_PAGE_LATER.equals(page)) {
                break;
            }
            if (!isRpShown(stepper2)) {
                System.out.println("[rrp] stepper circle '2' is not displayed on page=" + page + "; cannot return to Select Provider");
                break;
            }
            System.out.println("[rrp] app skipped Select Provider (page=" + page + "); tapping wizard stepper '2' to return to Select Provider");
            click(stepper2);
            page = waitForRpPageAfter(page, 10000L);
            history = history + " -> " + page;
        }
        System.out.println("[rrp] goBackToRpProvider page history: " + history);
        return page;
    }

    public void selectProvider(String strProvider) {
        System.out.println("Provider: " + strProvider);
        attachStepLog("Provider", strProvider);
        // 8.8.1 Job A: page-aware provider step. If the app is already on Select
        // Medications (it raced past Select Provider after the location tap), go
        // back through the stepper to Select Provider and choose the data's
        // provider; never accept a skipped provider page.
        String page = currentRpPage();
        if (RP_PAGE_UNKNOWN.equals(page)) {
            page = waitForRpPage(RP_PAGE_PROVIDER, 30000L);
        }
        if (!RP_PAGE_PROVIDER.equals(page) && (RP_PAGE_MEDICATIONS.equals(page) || RP_PAGE_LATER.equals(page))) {
            page = goBackToRpProvider();
        }
        if (!RP_PAGE_PROVIDER.equals(page)) {
            throw new IllegalStateException("Select Provider page is not displayed before selecting the provider (page=" + page + ")");
        }
        By providerRow = By.xpath(strTextViewLocator.replace("<<TEXT>>", strProvider));
        String history = page;
        int tap = 1;
        int recoveries = 0;
        while (tap <= 3) {
            page = currentRpPage();
            if (RP_PAGE_MEDICATIONS.equals(page) || RP_PAGE_LATER.equals(page)) {
                recoveries++;
                if (recoveries > 3) {
                    break;
                }
                System.out.println("[rrp] app left Select Provider before the provider tap (page=" + page + "); recovery " + recoveries);
                page = goBackToRpProvider();
                history = history + " [back:" + page + "]";
                if (!RP_PAGE_PROVIDER.equals(page)) {
                    break;
                }
            }
            if (!RP_PAGE_PROVIDER.equals(page)) {
                break;
            }
            if (!waitForRpRowOnPage(providerRow, RP_PAGE_PROVIDER, 30000L)) {
                String afterWait = currentRpPage();
                if (!RP_PAGE_PROVIDER.equals(afterWait) && !RP_PAGE_UNKNOWN.equals(afterWait)) {
                    // app moved away while the provider list was still rendering
                    System.out.println("[rrp] app left Select Provider while waiting for the provider row (page=" + afterWait + ")");
                    history = history + " [left:" + afterWait + "]";
                    continue;
                }
            }
            WebElement elmntProvider = waitForElement(providerRow);
            click(elmntProvider);
            tap++;
            page = waitForRpPageAfter(RP_PAGE_PROVIDER, 15000L);
            history = history + " -> " + page;
            System.out.println("[rrp] after provider tap " + (tap - 1) + ": page=" + page);
            if (RP_PAGE_MEDICATIONS.equals(page) || RP_PAGE_LATER.equals(page)) {
                break;
            }
            System.out.println("[rrp] still on Select Provider after the provider tap (dropped tap) - re-tapping");
        }
        if (RP_PAGE_UNKNOWN.equals(page)) {
            page = waitForRpPage(RP_PAGE_MEDICATIONS, 10000L);
            history = history + " -> " + page;
        }
        if (!RP_PAGE_MEDICATIONS.equals(page) && !RP_PAGE_LATER.equals(page)) {
            throw new IllegalStateException("Provider selection did not advance the RRP wizard to Select Medications (page history: " + history + ")");
        }
    }

    public void selectProviderIOS(String strProvider) {
        System.out.println("Provider: " + strProvider);
        attachStepLog("Provider", strProvider);
        waitForElement(elmntSelectProvider);
        System.out.println("elmntProvider>> " + By.xpath(strStaticTextLocatorIOS.replace("<<TEXT>>", strProvider)));
        WebElement elmntProvider = waitForElement(By.xpath(strStaticTextLocatorIOS.replace("<<TEXT>>", strProvider)));
        click(elmntProvider);
    }

    public void selectMedications(String strMedications) {
        System.out.println("Medications: " + strMedications);
        attachStepLog("Medications", strMedications);
        waitForElement(elmntSelectMedications);
        // 8.8.1 (appium-mcp probe 2026-12-19): each medication row carries an
        // android.widget.CheckBox; newer prescriptions can sit above the
        // expected medication (e.g. Miochol-E above Trasylol), so select the
        // checkbox of the medication row named in the data. The 8.7.6
        // first-checkbox branch is kept when the named row is not found.
        By medCheckBox = By.xpath(strMedicationCheckBoxLocator.replace("<<TEXT>>", xpathLiteral(strMedications)));
        if (verifyElement(medCheckBox)) {
            click(medCheckBox);
        } else {
            click(elmntSelectMedicationsCheckBox);
        }
        waitForElement(btnContinue);
        click(btnContinue);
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

    public void selectMedicationsIOS(String strMedications) {
        System.out.println("Medications: " + strMedications);
        attachStepLog("Medications", strMedications);
        waitForElement(elmntSelectMedications);
        System.out.println("elmntMedications>> " + By.xpath(strContainsCheckedTextLocator.replace("<<TEXT>>", strMedications)));
        WebElement elmntMedications = waitForElement(By.xpath(strContainsSwitchTextLocatorIOS.replace("<<TEXT>>", strMedications)));
        click(elmntMedications);
        waitForElement(btnContinue);
        click(btnContinue);
    }

    public void selectPickUpMethod(String strPickUpMethod) {
        System.out.println("PickUpMethod: " + strPickUpMethod);
        attachStepLog("PickUpMethod", strPickUpMethod);
        waitForElement(elmntSelectPickupMethod);
//        waitForElement(elmntPickupMethodUrgency);
        WebElement elmntPickUpMethod = waitForElement(By.xpath(strRadioButtonTextLocator.replace("<<TEXT>>", strPickUpMethod)));
        click(elmntPickUpMethod);
        waitForSecond(3);
    }

    public void selectPickUpMethodPTCS(String strPickUpMethod) {
        System.out.println("PickUpMethod: " + strPickUpMethod);
        attachStepLog("PickUpMethod", strPickUpMethod);
        waitForElement(elmntSelectPickupMethod);
//        waitForElement(elmntPickupMethodUrgency);
//        WebElement elmntPickUpMethod = waitForElement(By.xpath(strRadioButtonTextLocator.replace("<<TEXT>>", strPickUpMethod)));
//        click(elmntPickUpMethod);
        waitForElement(elmntSelectPickupMethodPTCS);
        click(elmntSelectPickupMethodPTCS);
        waitForSecond(3);
    }

    public void selectPickUpMethodSCBP(String strPickUpMethod) {
        System.out.println("PickUpMethod: " + strPickUpMethod);
        attachStepLog("PickUpMethod", strPickUpMethod);
        waitForElement(elmntSelectPickupMethod);
//        waitForElement(elmntPickupMethodUrgency);
//        WebElement elmntPickUpMethod = waitForElement(By.xpath(strRadioButtonTextLocator.replace("<<TEXT>>", strPickUpMethod)));
//        click(elmntPickUpMethod);
        waitForElement(elmntSelectPickupMethodSSBP);
        click(elmntSelectPickupMethodSSBP);
        waitForSecond(3);
    }

    public void selectPickUpMethodDMBP(String strPickUpMethod) {
        System.out.println("PickUpMethod: " + strPickUpMethod);
        attachStepLog("PickUpMethod", strPickUpMethod);
        waitForElement(elmntSelectPickupMethod);
//        waitForElement(elmntPickupMethodUrgency);
//        WebElement elmntPickUpMethod = waitForElement(By.xpath(strRadioButtonTextLocator.replace("<<TEXT>>", strPickUpMethod)));
//        click(elmntPickUpMethod);
        waitForElement(elmntSelectPickupMethodDMBP);
        click(elmntSelectPickupMethodDMBP);
        waitForSecond(3);
    }

    public void selectPickUpMethodSSTP(String strPickUpMethod) {
        System.out.println("PickUpMethod: " + strPickUpMethod);
        attachStepLog("PickUpMethod", strPickUpMethod);
        waitForElement(elmntSelectPickupMethod);
//        waitForElement(elmntPickupMethodUrgency);
//        WebElement elmntPickUpMethod = waitForElement(By.xpath(strRadioButtonTextLocator.replace("<<TEXT>>", strPickUpMethod)));
//        click(elmntPickUpMethod);
        waitForElement(elmntSelectPickupMethodSSTP);
        click(elmntSelectPickupMethodSSTP);
        waitForSecond(3);
    }

    public void selectPickUpMethodIOS(String strPickUpMethod) {
        System.out.println("PickUpMethod: " + strPickUpMethod);
        attachStepLog("PickUpMethod", strPickUpMethod);
        waitForElement(elmntSelectPickupMethod);
//        waitForElement(elmntPickupMethodUrgency);
        System.out.println("elmntPickUpMethod>> " + By.xpath(strOtherTextLocatorIOS.replace("<<TEXT>>", strPickUpMethod)));
        WebElement elmntPickUpMethod = waitForElement(By.xpath(strOtherTextLocatorIOS.replace("<<TEXT>>", strPickUpMethod)));
        click(elmntPickUpMethod);
    }

    //    public static String strAmount = null;

    public void selectUrgency(String strUrgency) {
        System.out.println("Urgency: " + strUrgency);
        attachStepLog("Urgency", strUrgency);

//tapByCoordinates(88,1578);
        WebElement elmntUrgency = waitForElement(By.xpath(strContainsRadioButtonTextLocator.replace("<<TEXT>>", strUrgency)));
        click(elmntUrgency);

//
//        WebElement elmntUrgency1 = waitForElement(By.xpath("(//android.widget.RadioButton[@checked='true'])[3]"));
//        String strUrgencyAmount = elmntUrgency.getText().trim();
//        System.out.println("strUrgencyAmount>>>>>>>>>"+strUrgencyAmount);
//        Matcher matcher = Pattern.compile("\\d+,0").matcher(strUrgencyAmount);
//        Matcher matcher1 = Pattern.compile("\\d+.00").matcher(strUrgencyAmount);
//        System.out.println("Matcher>>>>>>>>>>>>>>>>"+matcher);
//        while (matcher.find()) {
//            strAmount = matcher.group();
//            strAmount = strAmount.split("0")[0];
//            strAmount = strAmount.split("00")[0];
//            System.out.println("Amount: " + strAmount);
//        }
//
//        click(elmntUrgency);
//        click(elmntSelectscripturgencyText);
        waitForElement(btnContinue);
        click(btnContinue);
    }

    public void selectUrgencyIOS(String strUrgency) {
        System.out.println("Urgency: " + strUrgency);
        attachStepLog("Urgency", strUrgency);
        waitForElement(elmntSelectScriptUrgency);
        System.out.println("elmntUrgency>> " + By.xpath(strContainsOtherTextLocatorIOS.replace("<<TEXT>>", strUrgency)));
        WebElement elmntUrgency = waitForElement(By.xpath(strContainsOtherTextLocatorIOS.replace("<<TEXT>>", strUrgency)));

//        String strUrgencyAmount = elmntUrgency.getAttribute("name");
//
//        Matcher matcher = Pattern.compile("\\d+.00").matcher(strUrgencyAmount);

//        while (matcher.find()) {
//            strAmount = matcher.group();
//            strAmount = strAmount.split("00")[0];
//            System.out.println("Amount: " + strAmount);
//        }

        click(elmntUrgency);
        waitForElement(btnContinue);
        click(btnContinue);
    }

    public void enterMessage(String strMessage) {
        System.out.println("Message: " + strMessage);
        attachStepLog("Message", strMessage);
        waitForSecond(4);
        swipeUp();
        swipeUp();
        swipeUpShort();
        waitForElement(elmntRepeatPrescriptionRequest);
        takeScreenshot(driver);
        swipeUp();
        waitForElement(txtMessage);
        enterValue(txtMessage, strMessage);
        if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            waitForElement(btnDone);
            click(btnDone);
        }

    }

    public void tapTermsAndConditions() {
        waitForSecond(2);
        // 8.8.1 (appium-mcp probe 2026-12-19): the request page publishes the
        // terms switch as an empty android.widget.ToggleButton
        // [863,1906][960,2071] (its checked attribute stays false in the
        // accessibility tree but clicking it turns the terms on: SEND then
        // accepts the request, while with the switch off SEND shows the
        // 'Please select the terms and conditions for this service.' dialog).
        // The 8.7.6 Switch branch stays first.
        if (driver.findElements(TERMS_SWITCH).size() > 0) {
            click(toggleTermsAndConditions);
        } else {
            By toggle = TERMS_TOGGLE;
            waitForElement(toggle);
            click(toggle);
        }
        waitForSecond(1);
    }

    public void tapSendPrescriptionRequest() {
        waitForSecond(5);
        waitForElement(btnSendPrescriptionRequest);
        click(btnSendPrescriptionRequest);
    }

    public boolean selectAccountToAccount() {
        waitForSecond(5);
        waitForElement(elmntPaymentCheckout);
        waitForElement(elmntAccount2Account);
        waitForSecond(2);
        waitForElement(elmntAccount2Account);
        click(elmntAccount2Account);
        waitForElement(txtAccount2Account);
        return verifyElement(txtAccount2Account);
    }

    public void selectAccountToAccountIOS() {
        waitForElement(elmntPaymentCheckout);
        waitForSecond(4);
        tapCooridinatesByElement(elmntAccount2Account);
        tapByCoordinates(284, 447);

    }

    public boolean selectBank(String strBank) {
        waitForElement(txtAccount2Account);
        waitForElement(SelectAvailableBank);
        click(SelectAvailableBank);
        System.out.println("Xpath for bank >>> :: " + rdoBtnSelectBank.replace("<<TEXT>>", strBank));
        WebElement bank = waitForElement(By.xpath(rdoBtnSelectBank.replace("<<TEXT>>", strBank)));
        waitForElement(bank);
        waitForElementClickable(bank);
        click(bank);
        swipeUpShort();
        waitForElement(chkBoxTermsAndCondition);
        waitForElementClickable(chkBoxTermsAndCondition);
        click(chkBoxTermsAndCondition);
        clickNext();
        waitForElement(txtEnterCredentials);
        return verifyElement(txtEnterCredentials);
    }

    public boolean selectBankIOS(String strBank) {
//        waitForElement(txtAccount2Account);
        System.out.println("Xpath for bank >>> :: " + strRdoBtnSelectBankIOS.replace("<<TEXT>>", strBank));
        WebElement bank = waitForElement(By.xpath(strRdoBtnSelectBankIOS.replace("<<TEXT>>", strBank)));
        waitForElement(bank);
        waitForElementClickable(bank);
        click(bank);
        swipeUpShort();
        waitForElement(chkBoxTermsAndCondition);
        waitForElementClickable(chkBoxTermsAndCondition);
        click(chkBoxTermsAndCondition);
        clickNext();
        waitForElement(txtEnterCredentials);
        return verifyElement(txtEnterCredentials);
    }

    public boolean verifyRepeatPrescriptionRequestInformation() {
        // 8.8.1 (probe 2026-12-19): after PAY AT HEALTH CENTRE the app shows a
        // loading overlay on the request page and can take longer than the
        // default 30 s visibility wait before the success dialog is published
        // (the dialog itself is TextView 'Information' + sibling TextView
        // 'Repeat prescription request sent successfully!' + Button 'OK').
        long startTime = System.currentTimeMillis();
        while (System.currentTimeMillis() - startTime < 90000L) {
            if (DemoScreenContainer.appPopupHandler.isRepeatPrescriptionRequestSentDialogShown()) {
                break;
            }
            waitForSecond(2);
        }
        WebElement rprInfo = DemoScreenContainer.appPopupHandler.waitForRepeatPrescriptionRequestSentDialog();
        System.out.println("RPR Information: " + rprInfo.getText());
        attachStepLog("RPR Information", rprInfo.getText());
        takeScreenshot(driver);
        return verifyElement(rprInfo);
    }

    public boolean verifyRPStatus(List<String> lstRPDetails) {
        boolean blResult = false;

//        waitForElementIgnoreStale(elmntServicesHeader);
//        waitForSecond(3);
//        waitForElement(elmntServicesIcon);
//        click(elmntServicesIcon);

//        long startTime = System.currentTimeMillis();
//        while (!(verifyElementWithoutWait(elmntSyncView))) {
//            swipeUp();
//            swipeUp();
//            swipeUp();
//            swipeUp();
//            if (!exitLoop(600000, startTime)) {
//                System.out.println("Loop Break 1");
//                break;
//            }
//        }
//        swipeUp();
        if (verifyElement(elmntRepeatPrescription)) {
            waitForElement(elmntRepeatPrescription);
            click(elmntRepeatPrescription);
        }
        waitForSecond(5);
        waitForElement(elmntSyncView);
        click(elmntSyncView);
        waitForSecond(3);
        waitForElement(elmntRepeatPrescriptionStatus);
        waitForSecond(3);

        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            WebElement elmntPickUpMethod = waitForElement(By.xpath(strViewPickUpMethodTextLocator.replace("<<TEXT>>", lstRPDetails.get(0))));
            click(elmntPickUpMethod);
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            WebElement elmntPickUpMethod = waitForElement(By.xpath(strViewPickUpMethodTextLocatorIOS.replace("<<TEXT>>", lstRPDetails.get(0))));
            click(elmntPickUpMethod);
        }

//        strAmount = "NZ$" + strAmount + "0";
//        strAmount = "NZ$" + strAmount + "0";
//System.out.println("RRP VerifyPayment"+strAmount);
//        lstRPDetails.add(strAmount);

//
//        if (strTransactionRef != null) {
//            lstRPDetails.add(strTransactionRef);
//        }

        for (String strRecordDetail : lstRPDetails) {
            if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
                WebElement elmntRPDetail = waitForElement(By.xpath(strContainsTextViewLocator.replace("<<TEXT>>", strRecordDetail)));
                blResult = verifyElement(elmntRPDetail);
            } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
                WebElement elmntRPDetail = waitForElement(By.xpath(strContainsTextViewLocatorIOS.replace("<<TEXT>>", strRecordDetail)));
                blResult = verifyElement(elmntRPDetail);
            }

            if (blResult == false) {
                takeScreenshot(driver);
                return blResult;
            }
        }
        takeScreenshot(driver);
        return blResult;
    }

    public void selectPharmacy(List<String> lstPharmacy) {
        waitForSecond(4);
        waitForElementIgnoreStale(elmntSelectPharmacyHearder);
        // 8.8.1 (appium-mcp + probe-lib survey 2026-12-19): the Select Pharmacy
        // page publishes Favourites / Find A Pharmacy tabs; tapping the
        // Find A Pharmacy tab shows the pharmacy card (TextView 'Back to
        // pharmacy list', CheckBox, 'Add to my favourite list' ToggleButton,
        // Button 'CONTINUE') and ticking the CheckBox + CONTINUE continues the
        // flow with that pharmacy (request page shows Pharmacy name/address).
        By tabFavourites = FAVOURITES_TAB;
        By tabFindPharmacy = FIND_A_PHARMACY_TAB;
        By pharmacyDetailLink = BACK_TO_PHARMACY_LIST;
        if (verifyElement(tabFavourites) && verifyElement(tabFindPharmacy)
                && !verifyElement(elmntSelectSuburbTown)) {
            click(tabFindPharmacy);
            waitForElement(pharmacyDetailLink);
            waitForSecond(2);
            By pharmacyCheckBox = FIRST_CHECKBOX;
            waitForElement(pharmacyCheckBox);
            click(pharmacyCheckBox);
            waitForSecond(1);
            By continueButton = CONTINUE_BUTTON;
            waitForElement(continueButton);
            click(continueButton);
            waitForSecond(4);
            return;
        }
        click(elmntFindAPharmacy);

        System.out.println("City: " + lstPharmacy.get(0));
        waitForSecond(3);
        waitForElement(elmntBacktoPharmacyListBachArrow);
        click(elmntBacktoPharmacyListBachArrow);
        waitForSecond(3);
        WebElement elmntCity = waitForElement(By.xpath(strTextViewLocator.replace("<<TEXT>>", lstPharmacy.get(0))));
        click(elmntCity);
        waitForSecond(3);
        waitForElement(elmntSelectSuburbTown);
        waitForElement(elmntTownAndPharmacy);
        System.out.println("Town: " + elmntTownAndPharmacy.getText().trim());
        click(elmntTownAndPharmacy);
        waitForSecond(3);
        waitForElement(elmntSelectPharmacy);
        waitForElement(elmntTownAndPharmacy);
        System.out.println("Pharmacy: " + elmntTownAndPharmacy.getText().trim());
        click(elmntTownAndPharmacy);
        waitForSecond(3);
        waitForElement(elmntPharmacyList);
        waitForElement(chkPharmacy);
        click(chkPharmacy);
        waitForSecond(3);
        takeScreenshot(driver);
        waitForElement(btnContinueInPharmacy);
        click(btnContinueInPharmacy);
        waitForSecond(3);
    }

    public void selectPharmacyIOS(List<String> lstPharmacy) {
        waitForElementIgnoreStale(elmntSelectPharmacyHearder);
        waitForSecond(6);
        click(elmntFindAPharmacy);

        System.out.println("City: " + lstPharmacy.get(0));
        WebElement elmntCity = waitForElement(By.xpath(strStaticTextLocatorIOS.replace("<<TEXT>>", lstPharmacy.get(0))));
        click(elmntCity);
        waitForElement(elmntSelectSuburbTown);
//        waitForElement(elmntTownAndPharmacy);
//        System.out.println("Town: " + elmntTownAndPharmacy.getText().trim());
        WebElement elmntTown = waitForElement(By.xpath(strStaticTextLocatorIOS.replace("<<TEXT>>", lstPharmacy.get(1))));
        click(elmntTown);
//        click(elmntTownAndPharmacy);
        waitForElement(elmntSelectPharmacy);
        WebElement elmntPharmacy = waitForElement(By.xpath(strContainsTextViewLocatorIOS.replace("<<TEXT>>", lstPharmacy.get(2))));
        click(elmntPharmacy);
//        waitForElement(elmntTownAndPharmacy);
//        System.out.println("Pharmacy: " + elmntTownAndPharmacy.getText().trim());
//        click(elmntTownAndPharmacy);

        waitForElement(elmntPharmacyList);
        waitForElement(chkPharmacy);
        click(chkPharmacy);
        takeScreenshot(driver);
        waitForElement(btnContinueInPharmacy);
        click(btnContinueInPharmacy);
    }

    // 8.8.1 (appium-mcp probe 2026-12-19): on the Select Pharmacy page the
    // delivery pharmacy list (e.g. ZOOM Pharmacy home delivery entries) opens
    // a list with CheckBoxes and the Button CONTINUE below the fold; ticking
    // the CheckBox and CONTINUE leads to the Favourites / Add Delivery
    // Address step whose address form (Unit No *, Street *, City *) is filled
    // and saved with Button SELECT; the saved address list then shows the new
    // address with CheckBox + CONTINUE leading back to the request page.
    private void waitForSelectPharmacyHeader() {
        By header = SELECT_PHARMACY_HEADER;
        for (int i = 0; i < 12 && !verifyElement(header); i++) {
            waitForSecond(1);
        }
    }

    private boolean tapFirstCheckBoxCentre() {
        By checkBox = FIRST_CHECKBOX;
        // Wait in bounded steps: after SELECT the saved-address list is still
        // rendering, and a too-early check (run 881home2-rrpS4-v5) skipped the
        // tick and CONTINUE then answered '* Please select Delivery Address.'.
        for (int i = 0; i < 12 && !verifyElement(checkBox); i++) {
            waitForSecond(1);
        }
        if (!verifyElement(checkBox)) {
            return false;
        }
        // 8.8.1 (runs 881home2-rrpS4-v2/v3/v4 + probe holder22/23): the WebView
        // CheckBox does not react to the accessibility element click (in S4
        // v3 the element click left it unticked), and BaseScreen.tapByCoordinates
        // uses the legacy performTouchAction command that the W3C-only
        // UiAutomator2 driver rejects. Tap the runtime centre of the located
        // CheckBox with a W3C pointer sequence (same as BaseScreen.swipeUpShort).
        WebElement box = waitForElement(checkBox);
        Point location = box.getLocation();
        Dimension size = box.getSize();
        int x = location.getX() + size.getWidth() / 2;
        int y = location.getY() + size.getHeight() / 2;
        System.out.println("CheckBox tap centre: " + x + "," + y);
        tapViewportPoint(x, y);
        waitForSecond(1);
        return true;
    }

    private void tickCheckBoxIfPresent() {
        tapFirstCheckBoxCentre();
    }

    private void tapViewportPoint(int x, int y) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1);
        tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y));
        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        ((org.openqa.selenium.remote.RemoteWebDriver) driver).perform(Collections.singletonList(tap));
    }

    private boolean clickContinueForNextPage(String expectedNextText) {
        By continueButton = CONTINUE_BUTTON;
        By nextPage = By.xpath(strAnyTextLocator.replace("<<TEXT>>", xpathLiteral(expectedNextText)));
        for (int attempt = 0; attempt < 3; attempt++) {
            for (int scrolls = 0; scrolls < 6 && !verifyElement(continueButton); scrolls++) {
                swipeUpShort();
                waitForSecond(1);
            }
            if (!verifyElement(continueButton)) {
                continue;
            }
            click(continueButton);
            long startTime = System.currentTimeMillis();
            while (System.currentTimeMillis() - startTime < 12000L) {
                if (verifyElement(nextPage)) {
                    return true;
                }
                waitForSecond(1);
            }
        }
        return verifyElement(nextPage);
    }

    // 8.8.1 (lead follow-up #22, attempt 4 of S4): the saved-address list is a
    // WebView page that keeps settling after SELECT; a CheckBox tap issued
    // while it is still re-rendering is lost (runs 881home2-rrpS4-v3/v5/v6).
    // Poll until the saved-address row is displayed and the visible page
    // signature is identical across two consecutive 1 s polls, bounded to 20 s.
    private void waitForSavedAddressSettle(String addressStreet) {
        By addressRow = By.xpath(strContainsAnyTextLocator.replace("<<TEXT>>", xpathLiteral(addressStreet)));
        long startTime = System.currentTimeMillis();
        String previousSignature = null;
        int polls = 0;
        while (System.currentTimeMillis() - startTime < 20000L) {
            boolean rowShown = verifyElement(addressRow);
            String signature = currentPageSignature();
            polls++;
            if (rowShown && signature != null && signature.equals(previousSignature)) {
                System.out.println("Saved-address page settled after " + polls + " polls");
                return;
            }
            previousSignature = signature;
            waitForSecond(1);
        }
        System.out.println("Saved-address page did not settle within 20 s (rowShown="
                + verifyElement(addressRow) + ")");
    }

    private String currentPageSignature() {
        try {
            StringBuilder signature = new StringBuilder();
            for (WebElement element : driver.findElements(PAGE_TEXTS_AND_CHECKBOXES)) {
                try {
                    org.openqa.selenium.Rectangle rect = element.getRect();
                    signature.append(element.getText()).append('@').append(rect.getY())
                            .append('/').append(rect.getHeight()).append(';');
                } catch (RuntimeException ignored) {
                    signature.append("?;");
                }
            }
            return signature.toString();
        } catch (RuntimeException e) {
            return null;
        }
    }

    // 8.8.1 (lead follow-up #22): the '* Please select Delivery Address.'
    // caption is not published in the accessibility tree, and the CheckBox
    // a11y checked attribute stays false even when ticked. Verify advancement
    // by the real request-page condition ('Doctor name' header / Button
    // 'SEND PRESCRIPTION REQUEST'); when the request page did not appear,
    // re-tick the located CheckBox (runtime centre, W3C tap) and click
    // CONTINUE again, bounded to maxCycles tick+CONTINUE cycles.
    private boolean tickCheckBoxAndContinueToRequestPage(int maxCycles) {
        By continueButton = CONTINUE_BUTTON;
        By requestPage = DOCTOR_NAME_OR_SEND_REQUEST;
        for (int cycle = 1; cycle <= maxCycles; cycle++) {
            if (verifyElement(requestPage)) {
                System.out.println("Request page already displayed before cycle " + cycle);
                return true;
            }
            boolean ticked = tapFirstCheckBoxCentre();
            System.out.println("Address CheckBox cycle " + cycle + ": ticked=" + ticked
                    + " continueVisible=" + verifyElement(continueButton)
                    + " checkboxPresent=" + verifyElement(FIRST_CHECKBOX));
            for (int scrolls = 0; scrolls < 6 && !verifyElement(continueButton); scrolls++) {
                swipeUpShort();
                waitForSecond(1);
            }
            if (!verifyElement(continueButton)) {
                System.out.println("Address CheckBox cycle " + cycle + ": CONTINUE not displayed");
                continue;
            }
            click(continueButton);
            long startTime = System.currentTimeMillis();
            while (System.currentTimeMillis() - startTime < 12000L) {
                if (verifyElement(requestPage)) {
                    System.out.println("Request page reached after address CheckBox cycle " + cycle);
                    return true;
                }
                waitForSecond(1);
            }
            System.out.println("Address CheckBox cycle " + cycle + ": request page not shown after CONTINUE");
        }
        return verifyElement(requestPage);
    }

    // 8.8.1 (run 881home2-rrpS4-v2): the soft keyboard pushed the City field out
    // of view after the Street entry, so enterValue(txtCity) timed out and
    // SELECT then showed 'Please enter mandatory fields'. Hide the keyboard
    // after every field and confirm the field carries the value.
    private void typeAddressField(WebElement field, String value) {
        for (int attempt = 0; attempt < 2; attempt++) {
            enterValue(field, value);
            try {
                hideMobileKeyboard();
            } catch (Exception ignored) {
                // no keyboard shown
            }
            waitForSecond(1);
            try {
                if (value.equals(field.getText())) {
                    break;
                }
            } catch (Exception ignored) {
                // re-render; next attempt retypes
            }
        }
    }

    private void fillDeliveryAddressForm(String unitNo, String street, String city) {
        By addDeliveryAddress = ADD_DELIVERY_ADDRESS;
        waitForElement(addDeliveryAddress);
        waitForSecond(2);
        click(addDeliveryAddress);
        waitForElement(txtUnitNo);
        typeAddressField(txtUnitNo, unitNo);
        typeAddressField(txtStreet, street);
        typeAddressField(txtCity, city);
        try {
            hideMobileKeyboard();
        } catch (Exception ignored) {
            // no keyboard shown
        }
        swipeUp();
        swipeUp();
        waitForSecond(2);
        By selectButton = SELECT_BUTTON;
        for (int scrolls = 0; scrolls < 4 && !verifyElement(selectButton); scrolls++) {
            swipeUpShort();
            waitForSecond(1);
        }
        waitForElement(btnSelect);
        click(btnSelect);
        waitForSecond(3);
    }

    public void selectMedByPharmacy(List<String> lstPharmacy) {
//        waitForElementIgnoreStale(elmntSelectDeliveryAddress);
        System.out.println("lstPharmacy >> ::" + lstPharmacy);
        waitForSecond(5);
        waitForSelectPharmacyHeader();
        By tabFavourites = FAVOURITES_TAB;
        By tabFindPharmacy = FIND_A_PHARMACY_TAB;
        if (verifyElement(tabFavourites) && verifyElement(tabFindPharmacy)) {
            By deliveryPharmacy = By.xpath(strPharmacyNameLocator.replace("<<TEXT>>", xpathLiteral(lstPharmacy.get(0))));
            waitForElement(deliveryPharmacy);
            waitForSecond(2);
            click(deliveryPharmacy);
            waitForSecond(2);
            tickCheckBoxIfPresent();
            if (!clickContinueForNextPage("Add Delivery Address")) {
                System.out.println("selectMedByPharmacy: CONTINUE did not reach the Add Delivery Address page");
            }
            fillDeliveryAddressForm(lstPharmacy.get(1), lstPharmacy.get(2), lstPharmacy.get(3));
            waitForSavedAddressSettle(lstPharmacy.get(2));
            if (!tickCheckBoxAndContinueToRequestPage(3)) {
                System.out.println("selectMedByPharmacy: CONTINUE did not reach the request page");
            }
            return;
        }
        click(elmntFindAPharmacy);

        System.out.println("City: " + lstPharmacy.get(0));
        waitForSecond(2);
        WebElement elmntCity = waitForElement(By.xpath(strTextViewLocator.replace("<<TEXT>>", lstPharmacy.get(0))));
        waitForSecond(2);
        System.out.println("elmntCity>>>>>>>>>>" + elmntCity);
        waitForElementIgnoreStale(elmntCity);
        waitForElement(elmntCity);
        click(elmntCity);
        waitForSecond(2);

//        waitForElement(elmntFindAPharmacydata);
//        click(elmntFindAPharmacydata);

//        waitForElement(elmntPharmacyList);
//        waitForElement(chkPharmacy);
//        takeScreenshot(driver);
//        click(chkPharmacy);
        waitForElement(btnContinueInPharmacy);
        click(btnContinueInPharmacy);
        waitForSecond(2);
        waitForElement(elmntSelectDeliveryAddress);
//        waitForElement(elmntAddDeliveryAddress);
        click(elmntSelectDeliveryAddress);
        waitForSecond(2);
//        waitForElement(rdoHome);
//        click(rdoHome);
        waitForSecond(2);
        waitForElement(txtUnitNo);
        enterValue(txtUnitNo, lstPharmacy.get(1));
        enterValue(txtStreet, lstPharmacy.get(2));
        enterValue(txtCity, lstPharmacy.get(3));
        swipeUp();
        swipeUp();
        waitForSecond(2);
        waitForElement(btnSelect);
        click(btnSelect);
        waitForSecond(2);
//        waitForElement(elmntBackToAddress);
//        waitForElement(chkPharmacy);
//        click(chkPharmacy);
        takeScreenshot(driver);
        waitForElement(btnContinueInPharmacy);
        click(btnContinueInPharmacy);
    }

    public void selectMedByPharmacyIOS(List<String> lstPharmacy) {
//        waitForElementIgnoreStale(elmntSelectDeliveryAddress);
        waitForSecond(8);
        waitForElement(elmntFindAPharmacy);
        click(elmntFindAPharmacy);

        WebElement elmntCity = waitForElement(By.xpath(strStaticTextLocatorIOS.replace("<<TEXT>>", lstPharmacy.get(0))));
        waitForSecond(2);
        waitForElementIgnoreStale(elmntCity);
        click(elmntCity);

        waitForElement(elmntPharmacyList);
        waitForElement(chkPharmacy);
        takeScreenshot(driver);
        click(chkPharmacy);
        waitForElement(btnContinueInPharmacy);
        click(btnContinueInPharmacy);

        waitForElement(elmntSelectDeliveryAddress);
        waitForElement(elmntAddDeliveryAddress);
        waitForSecond(2);
        click(elmntAddDeliveryAddress);
        waitForElement(rdoHome);
//        click(rdoHome);
        waitForElement(txtUnitNo);
        enterValue(txtUnitNo, lstPharmacy.get(1));
        enterValue(txtStreet, lstPharmacy.get(2));
        enterValue(txtCity, lstPharmacy.get(3));
        waitForElement(btnDone);
        click(btnDone);
        waitForSecond(2);
        swipeUp();
        waitForElement(btnSelect);
        click(btnSelect);
        waitForElement(elmntBackToAddress);
        waitForElement(chkPharmacy);
        click(chkPharmacy);
        takeScreenshot(driver);
        waitForElement(btnContinueInPharmacy);
        click(btnContinueInPharmacy);
    }

    private boolean paymentTextHasLabelAndApproved(String text) {
        if (text == null) {
            return false;
        }
        String t = text.trim();
        if (!t.contains("Payment Status")) {
            return false;
        }
        return t.contains(PAYMENT_APPROVED_UPPER) || t.contains(PAYMENT_APPROVED_MIXED);
    }

    // text + content-desc of a node (the WebView sometimes publishes captions as content-desc)
    private String paymentNodeText(WebElement el) {
        try {
            String text = el.getText();
            String desc = null;
            try {
                desc = el.getAttribute("content-desc");
            } catch (RuntimeException ignored) {
                // content-desc unavailable
            }
            StringBuilder sb = new StringBuilder();
            if (text != null) {
                sb.append(text);
            }
            if (desc != null && !desc.trim().isEmpty()) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(desc);
            }
            return sb.toString();
        } catch (RuntimeException e) {
            return null;
        }
    }

    // one-off full page dump (capped) used only when the check times out
    private String paymentPageFullDump() {
        StringBuilder sb = new StringBuilder();
        try {
            List<WebElement> all = driver.findElements(ALL_TEXTS_AND_DESCRIPTIONS);
            sb.append("nodes-with-text-or-desc=").append(all.size()).append(" | ");
            int count = 0;
            for (WebElement el : all) {
                try {
                    String text = el.getText();
                    String desc = el.getAttribute("content-desc");
                    boolean hasText = text != null && !text.trim().isEmpty();
                    boolean hasDesc = desc != null && !desc.trim().isEmpty();
                    if (!hasText && !hasDesc) {
                        continue;
                    }
                    if (count >= 30) {
                        sb.append("...");
                        break;
                    }
                    String cls = el.getAttribute("class");
                    sb.append('[').append(cls == null ? "" : cls.replace("android.widget.", "").replace("android.view.", ""))
                            .append("] '").append(hasText ? text.trim().replace("\n", "\\n") : "").append("' desc='")
                            .append(hasDesc ? desc.trim().replace("\n", "\\n") : "").append("' | ");
                    count++;
                } catch (RuntimeException ignored) {
                    // element went stale while re-rendering
                }
            }
        } catch (RuntimeException e) {
            sb.append("(dump unavailable: ").append(e.getMessage()).append(')');
        }
        return sb.toString();
    }

    private WebElement findApprovedPaymentStatus() {
        // 1. one node carrying both the label and the APPROVED value (earlier passing shape)
        try {
            for (WebElement el : driver.findElements(APPROVED_PAYMENT_STATUS)) {
                try {
                    String combined = paymentNodeText(el);
                    if (el.isDisplayed() && paymentTextHasLabelAndApproved(combined)) {
                        System.out.println("[payment-status] matched combined label+value node: '"
                                + combined.trim().replace("\n", "\\n") + "'");
                        return el;
                    }
                } catch (RuntimeException ignored) {
                    // element went stale while re-rendering
                }
            }
        } catch (RuntimeException ignored) {
            // page unavailable during a transition
        }
        // 2. label node directly followed by the APPROVED value node (split nodes)
        try {
            for (WebElement el : driver.findElements(APPROVED_AFTER_PAYMENT_STATUS)) {
                try {
                    if (el.isDisplayed()) {
                        System.out.println("[payment-status] matched 'Payment Status' label followed by value node '"
                                + paymentNodeText(el).trim().replace("\n", "\\n") + "'");
                        return el;
                    }
                } catch (RuntimeException ignored) {
                    // element went stale while re-rendering
                }
            }
        } catch (RuntimeException ignored) {
            // page unavailable during a transition
        }
        // 3. APPROVED value node directly preceded by the label node (reverse order)
        try {
            for (WebElement el : driver.findElements(APPROVED_BEFORE_PAYMENT_STATUS)) {
                try {
                    if (el.isDisplayed()) {
                        System.out.println("[payment-status] matched value node APPROVED preceded by 'Payment Status' label");
                        return el;
                    }
                } catch (RuntimeException ignored) {
                    // element went stale while re-rendering
                }
            }
        } catch (RuntimeException ignored) {
            // page unavailable during a transition
        }
        return null;
    }

    private java.util.Map<?, ?> readAppiumSettings() {
        try {
            Object settings = ((io.appium.java_client.HasSettings) driver).getSettings();
            if (settings instanceof java.util.Map) {
                return (java.util.Map<?, ?>) settings;
            }
        } catch (RuntimeException e) {
            System.out.println("[payment-status] could not read UiAutomator2 settings: " + e.getMessage());
        }
        return null;
    }

    private boolean isSettingKey(Object key, String enumName, String settingName) {
        if (key == null) {
            return false;
        }
        String k = String.valueOf(key);
        return k.equals(enumName) || k.equals(settingName);
    }

    private void applyDeepTreeSettingsForPayment() {
        try {
            io.appium.java_client.HasSettings hs = (io.appium.java_client.HasSettings) driver;
            hs.setSetting(io.appium.java_client.Setting.ALLOW_INVISIBLE_ELEMENTS, true);
            hs.setSetting(io.appium.java_client.Setting.IGNORE_UNIMPORTANT_VIEWS, false);
            System.out.println("[payment-status] applied deep UiAutomator2 settings for the payment page check (allowInvisibleElements=true, ignoreUnimportantViews=false)");
        } catch (RuntimeException e) {
            System.out.println("[payment-status] could not apply deep UiAutomator2 settings: " + e.getMessage());
        }
    }

    private void restoreSettingsAfterPayment(java.util.Map<?, ?> before) {
        if (before == null) {
            return;
        }
        try {
            io.appium.java_client.HasSettings hs = (io.appium.java_client.HasSettings) driver;
            boolean restoredAllow = false;
            boolean restoredIgnore = false;
            for (java.util.Map.Entry<?, ?> entry : before.entrySet()) {
                if (isSettingKey(entry.getKey(), "ALLOW_INVISIBLE_ELEMENTS", "allowInvisibleElements")) {
                    hs.setSetting(io.appium.java_client.Setting.ALLOW_INVISIBLE_ELEMENTS, entry.getValue());
                    restoredAllow = true;
                } else if (isSettingKey(entry.getKey(), "IGNORE_UNIMPORTANT_VIEWS", "ignoreUnimportantViews")) {
                    hs.setSetting(io.appium.java_client.Setting.IGNORE_UNIMPORTANT_VIEWS, entry.getValue());
                    restoredIgnore = true;
                }
            }
            if (!restoredAllow) {
                hs.setSetting(io.appium.java_client.Setting.ALLOW_INVISIBLE_ELEMENTS, false);
            }
            if (!restoredIgnore) {
                hs.setSetting(io.appium.java_client.Setting.IGNORE_UNIMPORTANT_VIEWS, true);
            }
            System.out.println("[payment-status] restored UiAutomator2 settings after the payment page check");
        } catch (RuntimeException e) {
            System.out.println("[payment-status] could not restore UiAutomator2 settings: " + e.getMessage());
        }
    }

    private WebElement waitForApprovedPaymentStatus(long timeoutMs) {
        long start = System.currentTimeMillis();
        java.util.Map<?, ?> settingsBefore = null;
        boolean deepApplied = false;
        long nextProgressLog = start + 5000L;
        try {
            while (System.currentTimeMillis() - start < timeoutMs) {
                WebElement matched = findApprovedPaymentStatus();
                if (matched != null) {
                    return matched;
                }
                long elapsed = System.currentTimeMillis() - start;
                if (!deepApplied && elapsed > 2000L) {
                    // fallback 2 (skill section 2): deeper UiAutomator2 dump for this check only
                    settingsBefore = readAppiumSettings();
                    applyDeepTreeSettingsForPayment();
                    deepApplied = true;
                    continue;
                }
                if (System.currentTimeMillis() >= nextProgressLog) {
                    String signature = "";
                    try {
                        String source = driver.getPageSource();
                        signature = "sourceLength=" + (source == null ? -1 : source.length())
                                + " hasPaymentStatus=" + (source != null && source.contains("Payment Status"))
                                + " hasApproved=" + (source != null && (source.contains("APPROVED") || source.contains("Approved")));
                    } catch (RuntimeException e) {
                        signature = "source unavailable: " + e.getMessage();
                    }
                    System.out.println("[payment-status] t=" + (elapsed / 1000)
                            + " s waiting for 'Payment Status' + APPROVED; " + signature);
                    nextProgressLog += 5000L;
                }
                try {
                    Thread.sleep(300L);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        } finally {
            if (deepApplied) {
                restoreSettingsAfterPayment(settingsBefore);
            }
        }
        System.out.println("[payment-status] 'Payment Status' + APPROVED not found after " + (timeoutMs / 1000)
                + " s; page dump: " + paymentPageFullDump());
        return null;
    }

    public boolean verifyPaymentStatus() {
        waitForSecond(5);
        takeScreenshot(driver);
        waitForElement(btnNext);
        click(btnNext);
        WebElement approvedStatus = waitForApprovedPaymentStatus(30000L);
        if (approvedStatus == null) {
            throw new org.openqa.selenium.TimeoutException(
                    "Payment Status page did not show both the 'Payment Status' label and the APPROVED value");
        }
        attachStepLog("Payment Status: ", approvedStatus.getText());
        System.out.println("Payment Status: " + approvedStatus.getText());

//        String strPaymentStatus = elmntStatusApproved.getText().trim();
//        Matcher matcher = Pattern.compile("(\\d+)-(\\d+)-(\\d+)-(\\d+)").matcher(strPaymentStatus);

//        while (matcher.find()) {
//            strTransactionRef = matcher.group();
//            System.out.println("Transaction Ref: " + strTransactionRef);
//            attachStepLog("Transaction Ref", strTransactionRef);
//        }
        takeScreenshot(driver);
        return verifyElementWithoutWait(approvedStatus);
    }

    public void selectDeliveryAddress(List<String> lstPharmacy) {
        // 8.8.1 (probe 2026-12-19): the delivery address step (Favourites /
        // Add Delivery Address tabs) is the same address form as the Deliver
        // Meds flow: fill Unit No / Street / City, SELECT, tick the saved
        // address CheckBox and CONTINUE to the request page. The legacy 8.7.6
        // branch stays for older layouts.
        By tabFavourites = FAVOURITES_TAB;
        By addDeliveryAddress = ADD_DELIVERY_ADDRESS;
        for (int i = 0; i < 12 && !(verifyElement(tabFavourites) && verifyElement(addDeliveryAddress)); i++) {
            waitForSecond(1);
        }
        if (verifyElement(tabFavourites) && verifyElement(addDeliveryAddress)) {
            fillDeliveryAddressForm(lstPharmacy.get(0), lstPharmacy.get(1), lstPharmacy.get(2));
            waitForSavedAddressSettle(lstPharmacy.get(1));
            if (!tickCheckBoxAndContinueToRequestPage(3)) {
                System.out.println("selectDeliveryAddress: CONTINUE did not reach the request page");
            }
            return;
        }
        waitForElementIgnoreStale(elmntSelectDeliveryAddress);

        waitForElement(elmntSelectDeliveryAddress);
//        waitForElement(elmntAddDeliveryAddress);
        waitForSecond(2);
        click(elmntSelectDeliveryAddress);
        waitForElement(rdoHome);
//        click(rdoHome);
        waitForElement(txtUnitNo);
        enterValue(txtUnitNo, lstPharmacy.get(0));
        enterValue(txtStreet, lstPharmacy.get(1));
        enterValue(txtCity, lstPharmacy.get(2));

        if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            waitForElement(btnDone);
            click(btnDone);
            waitForSecond(2);
            swipeUp();
        }
        swipeUp();
        swipeUp();
        waitForElement(btnSelect);
        click(btnSelect);
//        waitForElement(elmntBackToAddress);
        waitForElement(chkPharmacy);
        click(chkPharmacy);
        takeScreenshot(driver);
        waitForElement(btnContinueInPharmacy);
        click(btnContinueInPharmacy);
    }

    public void enterCustomerNumber(String strCustomerNumber) {
        try {
            waitForElement(elmntPaymentCheckout);
            waitForElement(elmntAmount);
            attachStepLog("Amount", elmntAmount.getText());
            System.out.println("Amount: " + elmntAmount.getText());
            waitForSecond(2);
            waitForElement(txtBoxCustomerNumber);
            enterValue(txtBoxCustomerNumber, strCustomerNumber);
            if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
                waitForElement(btnDone);
                click(btnDone);
            }
        } catch (Exception e) {
            System.out.println("Failed to enter CustomerNumber >>> :: ");
            e.printStackTrace();
        }
    }

    public void enterPassword(String strPassword) {

        try {
            waitForElement(elmntPaymentCheckout);
            waitForSecond(2);
            waitForElement(txtBoxPassword);
            enterValue(txtBoxPassword, strPassword);
        } catch (Exception e) {
            System.out.println("Failed to enter Password >>> :: ");
            e.printStackTrace();
        }
    }

    //    public boolean clickNext() {
//        boolean blResult=false;
//
//        try {
//            waitForElement(txtEnterCredentials);
//            waitForSecond(2);
//            waitForElement(btnNext);
//            click(btnNext);
//            waitForElement()
//            blResult=verifyElement();
//        }
//
//        catch (Exception e){
//            System.out.println("Failed to enter Password >>> :: ");
//            e.printStackTrace();
//        }
//        return blResult;
//    }

    public boolean clickNext() {
        boolean blResult = false;

        try {
            swipeUp();
            waitForSecond(3);
            swipeUp();
            waitForElement(btnNext);
            click(btnNext);
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to click btnNext >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickContinue() {
        boolean blResult = false;

        try {
            waitForSecond(2);
            waitForElement(btnContinue);
            click(btnContinue);
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to click btnContinue >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectBankAccount(String strBank) {
        boolean blResult = false;

        try {
            waitForSecond(2);
            waitForElement(txtSelectAccount);
            WebElement account = waitForElement(By.xpath(rdoBtnSelectBankAccount.replace("<<TEXT>>", strBank)));
            waitForElement(account);
            click(account);
            swipeUpShort();
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to enter Password >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }
}
