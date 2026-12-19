package Happy_Path_Patient_Mobile_App.screens;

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

    public RepeatRequestPrescriptionScreen(WebDriver driver) {
        super(driver);
    }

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

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Information']/following-sibling::android.widget.TextView[@text='Repeat prescription request sent successfully!']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Information']/following::XCUIElementTypeStaticText[@name='Repeat prescription request sent successfully!']")
    protected WebElement popUpRepeatPrescriptionRequestInfo;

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

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Payment Success')]")
    protected WebElement txtPaymentSuccess;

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


    @AndroidFindBy(xpath = "//android.widget.CheckBox")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='I have read and accepted the']")
    protected WebElement chkBoxTermsAndCondition;

    @AndroidFindBy(xpath = "//android.view.View[contains(@text,'Please enter the A2A test credentials:')]")
    @iOSXCUITFindBy(id = "Please enter the A2A test credentials:")
    protected WebElement txtEnterCredentials;

    @iOSXCUITFindBy(id = "Done")
    protected WebElement btnDone;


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

    @AndroidFindBy(xpath = "(//android.view.View[@resource-id='PxPayAccount2AccountAuth_1']/android.view.View/android.view.View/android.view.View)[2]")
    @iOSXCUITFindBy(id = "Please enter the A2A test credentials:")
    protected WebElement SelectAvailableBank;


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


    @AndroidFindBy(xpath = "(//android.widget.RadioButton[@checked='true'])[3]")
    @iOSXCUITFindBy(xpath = "//android.widget.TextView[contains(@text,'Select script urgency')]")
    protected WebElement elmntSelectscripturgencyText;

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


    public void selectLocation(String strLocation) {
        System.out.println("Location: " + strLocation);
        attachStepLog("Location", strLocation);
        waitForSecond(4);
//        waitForElementIgnoreStale(elmntRepeatPrescriptions);
//        waitForElement(elmntSelectLocation);
        WebElement elmntLocation = waitForElement(By.xpath(strLocationLocator.replace("<<LOCATION>>", strLocation)));
        click(elmntLocation);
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
        waitForSecond(4);
        waitForElement(elmntSelectRepeatNewPrescriptionOption);
        click(elmntSelectRepeatNewPrescriptionOption);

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

    public void selectProvider(String strProvider) {
        System.out.println("Provider: " + strProvider);
        attachStepLog("Provider", strProvider);
//        waitForElement(elmntSelectProvider);
        WebElement elmntProvider = waitForElement(By.xpath(strTextViewLocator.replace("<<TEXT>>", strProvider)));
        click(elmntProvider);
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
        By medCheckBox = By.xpath("(//android.widget.TextView[@text=" + xpathLiteral(strMedications)
                + "]/ancestor::android.view.View[.//android.widget.CheckBox][1]//android.widget.CheckBox)[1]");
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
        if (driver.findElements(By.xpath("//android.view.View/android.widget.Switch")).size() > 0) {
            click(toggleTermsAndConditions);
        } else {
            By toggle = By.xpath("(//android.widget.ToggleButton)[1]");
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
        By popUp = By.xpath("//android.widget.TextView[@text='Information']/following-sibling::android.widget.TextView[@text='Repeat prescription request sent successfully!']");
        long startTime = System.currentTimeMillis();
        while (System.currentTimeMillis() - startTime < 90000L) {
            if (verifyElement(popUp)) {
                break;
            }
            waitForSecond(2);
        }
        waitForElement(popUpRepeatPrescriptionRequestInfo);
        System.out.println("RPR Information: " + popUpRepeatPrescriptionRequestInfo.getText());
        attachStepLog("RPR Information", popUpRepeatPrescriptionRequestInfo.getText());
        takeScreenshot(driver);
        return verifyElement(popUpRepeatPrescriptionRequestInfo);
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
        By tabFavourites = By.xpath("//android.view.View[@text='Favourites']");
        By tabFindPharmacy = By.xpath("//android.view.View[@text='Find A Pharmacy']");
        By pharmacyDetailLink = By.xpath("//android.widget.TextView[@text='Back to pharmacy list']");
        if (verifyElement(tabFavourites) && verifyElement(tabFindPharmacy)
                && !verifyElement(elmntSelectSuburbTown)) {
            click(tabFindPharmacy);
            waitForElement(pharmacyDetailLink);
            waitForSecond(2);
            By pharmacyCheckBox = By.xpath("(//android.widget.CheckBox)[1]");
            waitForElement(pharmacyCheckBox);
            click(pharmacyCheckBox);
            waitForSecond(1);
            By continueButton = By.xpath("//android.widget.Button[@text='CONTINUE']");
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
        By header = By.xpath("//android.widget.TextView[@text='Select Pharmacy']");
        for (int i = 0; i < 12 && !verifyElement(header); i++) {
            waitForSecond(1);
        }
    }

    private boolean tapFirstCheckBoxCentre() {
        By checkBox = By.xpath("(//android.widget.CheckBox)[1]");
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
        By continueButton = By.xpath("//android.widget.Button[@text='CONTINUE']");
        By nextPage = By.xpath("//*[@text=" + xpathLiteral(expectedNextText) + "]");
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
        By addressRow = By.xpath("//*[contains(@text," + xpathLiteral(addressStreet) + ")]");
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
            for (WebElement element : driver.findElements(By.xpath(
                    "//*[@text!='' or @class='android.widget.CheckBox']"))) {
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
        By continueButton = By.xpath("//android.widget.Button[@text='CONTINUE']");
        By requestPage = By.xpath("//*[@text='Doctor name' or @text='SEND PRESCRIPTION REQUEST']");
        for (int cycle = 1; cycle <= maxCycles; cycle++) {
            if (verifyElement(requestPage)) {
                System.out.println("Request page already displayed before cycle " + cycle);
                return true;
            }
            boolean ticked = tapFirstCheckBoxCentre();
            System.out.println("Address CheckBox cycle " + cycle + ": ticked=" + ticked
                    + " continueVisible=" + verifyElement(continueButton)
                    + " checkboxPresent=" + verifyElement(By.xpath("(//android.widget.CheckBox)[1]")));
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
        By addDeliveryAddress = By.xpath("//android.view.View[@text='Add Delivery Address']");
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
        By selectButton = By.xpath("//android.widget.Button[@text='SELECT']");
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
        By tabFavourites = By.xpath("//android.view.View[@text='Favourites']");
        By tabFindPharmacy = By.xpath("//android.view.View[@text='Find A Pharmacy']");
        if (verifyElement(tabFavourites) && verifyElement(tabFindPharmacy)) {
            By deliveryPharmacy = By.xpath("//android.widget.TextView[@text=" + xpathLiteral(lstPharmacy.get(0)) + "]");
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


    public boolean verifyPaymentStatus() {
        waitForSecond(5);
        takeScreenshot(driver);
        waitForElement(btnNext);
        click(btnNext);
        waitForElementIgnoreStale(elmntStatusApproved);
        attachStepLog("Payment Status: ", elmntStatusApproved.getText());
        System.out.println("Payment Status: " + elmntStatusApproved.getText());

//        String strPaymentStatus = elmntStatusApproved.getText().trim();
//        Matcher matcher = Pattern.compile("(\\d+)-(\\d+)-(\\d+)-(\\d+)").matcher(strPaymentStatus);

//        while (matcher.find()) {
//            strTransactionRef = matcher.group();
//            System.out.println("Transaction Ref: " + strTransactionRef);
//            attachStepLog("Transaction Ref", strTransactionRef);
//        }
        takeScreenshot(driver);
        return verifyElement(elmntStatusApproved);
    }

    public void selectDeliveryAddress(List<String> lstPharmacy) {
        // 8.8.1 (probe 2026-12-19): the delivery address step (Favourites /
        // Add Delivery Address tabs) is the same address form as the Deliver
        // Meds flow: fill Unit No / Street / City, SELECT, tick the saved
        // address CheckBox and CONTINUE to the request page. The legacy 8.7.6
        // branch stays for older layouts.
        By tabFavourites = By.xpath("//android.view.View[@text='Favourites']");
        By addDeliveryAddress = By.xpath("//android.view.View[@text='Add Delivery Address']");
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
