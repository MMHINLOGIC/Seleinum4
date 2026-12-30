package Happy_Path_Patient_Mobile_App.screens;

import Happy_Path_Patient_Mobile_App.DemoScreenContainer;
import cap.common.BaseScreen;
import cap.utilities.TestDataUtil;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class MessageScreen extends BaseScreen {

    // ---------- Variables ----------

    private static final String MMH_APP = "managemyhealth.co.nz";
    private static final String PHOTOS_APP = "com.google.android.apps.photos";
    /** Date and time of an open message ("28 Dec 2026 10:09 AM"): there it follows the sender, in the lists it does not. */
    private static final By OPENED_MESSAGE_DATE = By.xpath("//android.widget.TextView[contains(@text,' 20')"
            + " and (contains(@text,' AM') or contains(@text,' PM'))]"
            + "[preceding-sibling::*[1][self::android.widget.TextView]]");
    private static final By OPENED_PICTURE = By.xpath("//*[starts-with(@content-desc,'Photo taken on')]");
    private static final String PHONE_DOWNLOADS = "/sdcard/Download/";

    // Lead follow-up #30 (i087) live appium-mcp probe on 8.8.1, 2026-12-20
    // 00:07-00:12: after SEND the Request compose page stays dimmed ~35-45 s and
    // then returns to the Inbox list, where the app publishes a transient
    // android.widget.TextView 'Your Message has been sent Successfully'
    // (bounds [63,2249][1021,2307], displayed=true) at the same moment the
    // Inbox/Sent/Archive tabs appear; it stays only a short toast-like window
    // (seen at 35.3 s and 36.5 s after SEND, gone before 43 s). The old loop
    // returned on the poll that saw the Inbox/Sent tab appear, before checking
    // for the success text, and verifySuccessfullMessage() looked for it 3+ s
    // later when it was already gone.
    private static final String SEND_SUCCESS_MESSAGE = "Your Message has been sent Successfully";
    private static final int SEND_SETTLE_TIMEOUT_SECONDS = 120;
    private static final long SEND_SUCCESS_GRACE_MILLIS = 10000L;
    private boolean sendSuccessMessageSeen = false;
    private String sendSuccessMessageText = null;

    // 8.8.1 (lead follow-up #28; Pre-Req 4 run 881home2-msgPre34-v2 run 1 at
    // 95e91b6, failure screenshots 84687/86934 bytes): after tapping SEND the
    // Request compose page is dimmed with the app-logo loading spinner over the
    // message box and the Inbox tab bar (Inbox/Sent/Archive) is not published
    // yet. Wait, bounded, for the Request page to close (the SEND button no
    // longer displayed) or the Sent tab view to be published, polling for the
    // transient success TextView in the same loop (and for a short grace window
    // after the page settles), and logging what the screen publishes every 10 s.
    // 8.8.1 Job B (probe 881home2-jobB-probe3 and run 881home2-jobB-patient1,
    // 2026-12-20): the transient success TextView 'Your Message has been sent
    // Successfully' is published when the compose page closes and stays only
    // ~2 s (probe send1: compose settled at 41.8 s, success TextView still
    // displayed at 43.8 s, gone by ~45 s). Each driver.findElements round trip
    // on this WebView costs ~0.7-1.3 s (up to ~3.3 s at the page swap), and the
    // old loop's diagnostic visibleTextSummary() (findElements of every
    // TextView + isDisplayed + getText over HTTP for ~100 nodes) took ~8-10 s
    // per call every 10 s and once more at settle, so the success TextView was
    // blind-polled across the whole toast window (patient1 run: ok call ended
    // at 52 s during the page swap, the settle log summary then blocked until
    // 63 s and the toast was gone; v2: successFeedbackSeen=false in 3 of 4
    // sends, caught only when the page swap happened to fall inside an ok
    // poll). For THIS loop only: clear the implicit wait and lower the
    // UiAutomator2 idle wait (both restored in finally), poll the success
    // TextView on every round trip with no expensive tree dump inside the loop,
    // log the time of every poll, detect the settle from the SEND button alone
    // (two consecutive polls without it) and after settle poll the success
    // TextView alone with a 50 ms pause. The assertion is unchanged.
    private static final long SEND_POLL_FAST_WAIT_MILLIS = 100L;
    private static final long SEND_POLL_PAUSE_MILLIS = 50L;

    /** Date as the Out of office page shows it ("29-12-2026") and as its calendar names a day ("Tuesday, December 29"). */
    private static final DateTimeFormatter SETTING_DATE = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final DateTimeFormatter CALENDAR_DAY = DateTimeFormatter.ofPattern("EEEE, MMMM d", Locale.ENGLISH);
    private static final long AUTOMATIC_REPLY_WAIT_MILLIS = 180000L;

    public MessageScreen(WebDriver driver) {
        super(driver);
    }

    // ---------- Elements ----------

    @AndroidFindBy(xpath = "(//android.widget.Button[@text='Inbox'])[1]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='Inbox'])[2]")
    protected WebElement elmntInbox;

    @AndroidFindBy(xpath = "(//android.widget.Button)[2]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton)[2]")
    protected WebElement iconCompose;

    // MMH-881 fix 4a: exact visible text/content-desc across node classes
    // (TextView / View / Button), matching AppPopupHandler's compose marker.
    @AndroidFindBy(xpath = "//*[@text='Select Location' or @content-desc='Select Location']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Select Location']")
    protected WebElement elmntSelectLocation;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Select a Service']")
    @iOSXCUITFindBy(id = "Select a Service")
    protected WebElement elmntSelectService;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Select Staff']")
    @iOSXCUITFindBy(id = "Select Staff")
    protected WebElement elmntSelectStaff;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Request']")
    @iOSXCUITFindBy(id = "Request")
    protected WebElement elmntRequest;

    @AndroidFindBy(xpath = "(//android.widget.EditText)[2]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeTextField)[2]")
    protected WebElement txtMessage;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text,'ATTACH FILES')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'Attach files')]")
    protected WebElement lnkAttachFiles;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text,'Choose From Gallery')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'Choose From Gallery')]")
    protected WebElement elmntChooseFromGallery;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Photo Library']")
    protected WebElement elmntPhotoLibrary;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage)[6]")
    protected WebElement imgFirst;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Add']")
    protected WebElement btnAdd;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text,'SEND')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'Send')]")
    protected WebElement btnSend;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Your Message has been sent Successfully']")
    @iOSXCUITFindBy(id = "Your Message has been sent Successfully")
    protected WebElement lblSuccessfullMessage;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Select Role']")
    @iOSXCUITFindBy(id = "Select Role")
    protected WebElement elmntSelectRole;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Select Role']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Sent']")
    protected WebElement elmntPatientSent;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Select Patient']")
    @iOSXCUITFindBy(id = "Select Patient")
    protected WebElement elmntSelectPatient;

    @AndroidFindBy(xpath = "//android.widget.EditText")
    @iOSXCUITFindBy(id = "search text")
    protected WebElement txtPatient;

    @AndroidFindBy(xpath = "//android.widget.Image[@text='PaperClip']/preceding-sibling::android.view.View")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='separator']/following::XCUIElementTypeLink")
    protected WebElement lnkAttachedFile;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeLink[@name=\"log in outline Log In\"]")
    protected WebElement elmntLoginLink;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='download successfully']")
    protected WebElement elmntAttachedFile;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Archive']")
    @iOSXCUITFindBy(id = "archive outline Archive")
    protected WebElement iconArchive;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Yes']")
    @iOSXCUITFindBy(id = "Yes")
    protected WebElement btnYes;

    // 8.8.1 (appium-mcp probe 2026-12-19 23:08, message details page): the header publishes
    // android.widget.Button[@text='Reply'] [493,170][737,260] next to Inbox and Archive; the 8.7.6
    // caption stays as the first union branch.
    @AndroidFindBy(xpath = "//android.widget.Button[@text='return up back outline Reply']"
            + " | //android.widget.Button[@text='Reply']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='return up back outline Reply']")
    protected WebElement iconReply;

    @AndroidFindBy(xpath = "(//android.widget.EditText)[2]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'Attach files')]/preceding:: XCUIElementTypeTextView[2]")
    protected WebElement txtReplyMessage;

    // 8.8.1 (appium-mcp probe 2026-12-19 23:09, patient Home): the header bell is the first
    // caption-less android.widget.Button [871,170][966,260] (same locator HomeScreen.iconNotification
    // already uses); the 8.7.6 'notifications' caption stays as the first union branch.
    @AndroidFindBy(xpath = "//android.widget.Button[@text='notifications'] | (//android.widget.Button)[1]")
    @iOSXCUITFindBy(id = "notifications outline")
    protected WebElement iconNotification;

    @iOSXCUITFindBy(id = "Done")
    protected WebElement btnDone;

    // ---------- Locators ----------

    private static final By CHOOSE_FROM_GALLERY =
            By.xpath("//android.widget.Button[contains(@text,'Choose From Gallery')]");
    private static final By PICKER_MENU = By.xpath("//android.widget.ImageButton[@content-desc='Show roots']");
    private static final By PICKER_DOWNLOADS =
            By.xpath("//android.widget.TextView[@text='Downloads' and @resource-id='android:id/title']");

    String strSentMessageLocator = new StringBuilder()
            .append("//android.widget.TextView[@text='")
            .append("<<STAFF>>")
            .append("']/following-sibling::android.widget.TextView[@text='")
            .append("<<SERVICE>>")
            .append("']/following-sibling::android.widget.TextView[@text='")
            .append("<<MESSAGE>>")
            .append("']").toString();

    String strSentMessageLocatorIOS = new StringBuilder()
            .append("//XCUIElementTypeStaticText[@name='")
            .append("<<STAFF>>")
            .append("']//following::XCUIElementTypeOther[@name='")
            .append("<<SERVICE>>")
            .append("']//following::XCUIElementTypeStaticText[@name='")
            .append("<<MESSAGE>>")
            .append("']").toString();

    //XCUIElementTypeStaticText[@name='Gp2White']// following::XCUIElementTypeOther[@name='Lab Result enquiry']//following::XCUIElementTypeStaticText[@name='Test-Message-QCGFLGCESignature Testing-JMQFCWWE']

    String strReceivedMessageLocator = new StringBuilder()
            // the sender of an unread message is a View, of a read one a TextView
            .append("(//*[contains(@text,'")
            .append("<<SERVICE>>")
            .append("')]/following-sibling::android.widget.TextView[@text='")
            .append("<<MESSAGE>>")
            // a group message sent from the website has "-<run code>" after its subject
            .append("' or starts-with(@text,'")
            .append("<<MESSAGE>>")
            .append("-')])[1]").toString();

    String strReceivedMessageLocatorIOS = new StringBuilder()
            .append("//XCUIElementTypeStaticText[contains(@name,'")
            .append("<<SERVICE>>")
            .append("')]//following::XCUIElementTypeStaticText[@name='")
            .append("<<MESSAGE>>")
            .append("']").toString();

    String strReplyMessageLocatorIOS = new StringBuilder()
            .append("//XCUIElementTypeStaticText[contains(@name,'")
            .append("<<SERVICE>>")
            .append("')]//following::XCUIElementTypeStaticText[contains(@name,'")
            .append("<<MESSAGE>>")
            .append("')]").toString();

    String strInboxTabLocator = new StringBuilder()
            .append("//android.view.View[@text='")
            .append("<<TEXT>>").append("']").toString();

    //android.view.View[@text='Inbox']

    String strInboxTabLocatorIOS = new StringBuilder()
            .append("//XCUIElementTypeOther[not(@name)]/XCUIElementTypeButton[@name='")
            .append("<<TEXT>>").append("']").toString();

    String strContainsTextViewLocator = new StringBuilder()
            .append("//android.widget.TextView[contains(@text,\"")
            .append("<<TEXT>>").append("\")]").toString();

    String strContainsTextViewLocatorIOS = new StringBuilder()
            .append("//XCUIElementTypeStaticText[contains(@name,\"")
            .append("<<TEXT>>").append("\")]").toString();

    String strInboxDetailsLocatorIOS = new StringBuilder()
            .append("//XCUIElementTypeStaticText[@name='Prev']/preceding::XCUIElementTypeStaticText[@name=\"")
            .append("<<TEXT>>").append("\"][1]").toString();

    String strRequestDetailsLocatorIOS = new StringBuilder()
            .append("//XCUIElementTypeButton[@name='Request']//following::XCUIElementTypeStaticText[contains(@name,\"")
            .append("<<TEXT>>").append("\")]").toString();

    String strTextViewLocator = new StringBuilder()
            .append("//android.widget.TextView[@text='")
            .append("<<TEXT>>").append("']").toString();

    String strTextViewLocatorIOS = new StringBuilder()
            .append("//XCUIElementTypeStaticText[@name='")
            .append("<<TEXT>>").append("']").toString();

    String strLocationLocator = new StringBuilder()
            .append("//android.widget.TextView[@text='")
            .append("<<LOCATION>>").append("']").toString();

    String strLocationLocatorIOS = new StringBuilder()
            .append("//XCUIElementTypeImage[@name='cart']/preceding::XCUIElementTypeStaticText[@name='")
            .append("<<LOCATION>>").append("'][1]").toString();

    private static final By SEND_SUCCESS_TEXT = By.xpath(
            "//android.widget.TextView[@text='" + SEND_SUCCESS_MESSAGE + "']");

    // Settings tab and its message pages (8.8.1, seen on the phone 2026-12-29)
    private static final By SETTINGS_TAB = By.xpath("//android.view.View[@text='Settings' and @clickable='true']");
    private static final By SETTING_SAVE = By.xpath("//android.widget.Button[@text='SAVE']");
    private static final By SETTING_TEXT = By.xpath("//android.widget.EditText");
    /** The formatting buttons are ToggleButtons too, but they have a text. */
    private static final By SETTING_SWITCH = By.xpath("//android.widget.ToggleButton[@text='']");
    private static final By CALENDAR_TODAY = By.xpath("//android.widget.Button[starts-with(@text,'Today, ')]");
    private static final By CALENDAR_NEXT_MONTH = By.xpath("//android.widget.Button[@text='Next month']");
    private static final String strCalendarDayLocator = "//android.widget.Button[@text='<<TEXT>>']";
    private static final String strSettingDateLocator =
            "//android.widget.Button[starts-with(@text,'<<TEXT>>')]";

    // ---------- Functions ----------

    public void tapTabInInbox(String strTab) {
        waitForSecond(6);
//        waitForElement(elmntInbox);
        WebElement elmntTab = null;
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            elmntTab = waitForElement(By.xpath(strInboxTabLocator.replace("<<TEXT>>", strTab)));
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            elmntTab = waitForElement(By.xpath(strInboxTabLocatorIOS.replace("<<TEXT>>", strTab)));
        }
        click(elmntTab);
    }

    public void tapCompose() {
        waitForSecond(2);
        waitForElement(iconCompose);
        click(iconCompose);
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            // MMH-881 fix 3b (v3 evidence): after the compose tap the app can
            // stay on the Inbox list page (Inbox header/tabs/compose icon).
            // Shared handler taps the compose icon again, bounded, until the
            // compose 'Select Location' page appears; unknown pages fail strict
            // with their visible texts logged.
            DemoScreenContainer.appPopupHandler.ensureMessageComposeLocationOpensAfterComposeTap();
        }
    }

    public void selectLocation(String strLocation) {
        waitForSecond(5);
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            // MMH-881 fix 3b: shared handler wait for the compose 'Select
            // Location' page; a still-shown Inbox list page gets one bounded
            // compose recovery, any other page fails strict with visible texts.
            DemoScreenContainer.appPopupHandler.waitForMessageComposeLocationPage(30000L, "selectLocation");
        }
        waitForElement(elmntSelectLocation);
        WebElement elmntLocation = null;
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            elmntLocation = waitForElement(By.xpath(strLocationLocator.replace("<<LOCATION>>", strLocation)));
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            elmntLocation = waitForElement(By.xpath(strLocationLocatorIOS.replace("<<LOCATION>>", strLocation)));
        }
        click(elmntLocation);
    }

    public void selectService(String strService) {
        waitForElement(elmntSelectService);
        WebElement elmntService = null;
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            elmntService = waitForElement(By.xpath(strTextViewLocator.replace("<<TEXT>>", strService)));
        }  else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            elmntService = waitForElement(By.xpath(strTextViewLocatorIOS.replace("<<TEXT>>", strService)));
        }
        click(elmntService);
    }

    public void verifyInformation() {
        waitForSecond(5);
        WebElement informationDialog = DemoScreenContainer.appPopupHandler.waitForInformationDialogHeader();
        takeScreenshot(driver);
        verifyElement(informationDialog);
    }

    public void selectStaff(String strStaff) {
        waitForElement(elmntSelectStaff);
        WebElement elmntStaff = null;
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            elmntStaff = waitForElement(By.xpath(strTextViewLocator.replace("<<TEXT>>", strStaff)));
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            elmntStaff = waitForElement(By.xpath(strTextViewLocatorIOS.replace("<<TEXT>>", strStaff)));
        }
        click(elmntStaff);
    }

    public boolean verifyDetails(List<String> lstMessageDetails) {
//        waitForElement(elmntRequest);
        boolean blResult = false;
        for (String strMessageDetail : lstMessageDetails) {
            WebElement elmntMessageDetail = waitForElement(By.xpath(strContainsTextViewLocator.replace("<<TEXT>>", strMessageDetail)));
            blResult = verifyElement(elmntMessageDetail);
            if (blResult == false) {
                takeScreenshot(driver);
                return blResult;
            }
        }
        return blResult;
    }

    public boolean verifyDetailsIOS(List<String> lstMessageDetails) {
        waitForElement(elmntRequest);
        boolean blResult = false;
        for (String strMessageDetail : lstMessageDetails) {
            WebElement elmntMessageDetail = waitForElement(By.xpath(strRequestDetailsLocatorIOS.replace("<<TEXT>>", strMessageDetail)));
            blResult = verifyElement(elmntMessageDetail);
            if (blResult == false) {
                takeScreenshot(driver);
                return blResult;
            }
        }
        return blResult;
    }

    public void enterMessage(String strMessage) {
        waitForSecond(3);
        waitForElement(txtMessage);
        enterValue(txtMessage, strMessage);
        if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            waitForElement(btnDone);
            click(btnDone);
        }
    }

    /**
     * Attaches a picture from config/Images: copies it to the phone's Downloads and
     * picks it through "Choose From Gallery" and the Android file picker (8.8.1).
     */
    public void uploadFile(String strImage) {
        AndroidDriver android = (AndroidDriver) driver;
        try {
            android.pushFile(PHONE_DOWNLOADS + strImage, new File(strImageDirectory, strImage));
        } catch (IOException unreadable) {
            throw new UncheckedIOException("Could not copy " + strImage + " to the phone", unreadable);
        }
        waitForElement(lnkAttachFiles);
        click(lnkAttachFiles);
        waitForSecond(3);
        tapChooseFromGallery();
        tapInFilePicker(PICKER_MENU);
        tapInFilePicker(PICKER_DOWNLOADS);
        By picture = By.xpath(strTextViewLocator.replace("<<TEXT>>", strImage));
        tapInFilePicker(picture);
        wait.until(ignored -> MMH_APP.equals(android.getCurrentPackage()));
        Assert.assertTrue(waitForElement(picture).isDisplayed(), strImage + " is not shown as attached to the message");
        takeScreenshot(driver);
    }

    /** The picker's side menu and list slide in and are redrawn, so a tap that hits a redraw is repeated. */
    private void tapInFilePicker(By locator) {
        for (int attempt = 1; ; attempt++) {
            waitForElement(locator);
            waitForSecond(1);
            try {
                driver.findElement(locator).click();
                return;
            } catch (StaleElementReferenceException | NoSuchElementException redrawn) {
                if (attempt == 3) {
                    throw redrawn;
                }
            }
        }
    }

    /**
     * The app can show the attach menu without publishing its entries, or with no
     * height; then the last entry is tapped where it stands, at the bottom of the page.
     */
    private void tapChooseFromGallery() {
        for (WebElement entry : driver.findElements(CHOOSE_FROM_GALLERY)) {
            if (entry.isDisplayed() && entry.getRect().getHeight() > 20) {
                entry.click();
                return;
            }
        }
        Dimension screen = driver.manage().window().getSize();
        ((JavascriptExecutor) driver).executeScript("mobile: clickGesture",
                Map.of("x", screen.getWidth() / 3, "y", (int) (screen.getHeight() * 0.947)));
    }

    public void uploadFileIOS(String strImage) {
//        pushFileToIOSDevice(strImage);
        waitForElement(lnkAttachFiles);
        click(lnkAttachFiles);
        waitForElement(elmntChooseFromGallery);
        click(elmntChooseFromGallery);
//        waitForElement(btnDone);
//        click(btnDone);
        waitForElement(elmntPhotoLibrary);
        click(elmntPhotoLibrary);
        waitForSecond(3);
        waitForElement(imgFirst);
        click(imgFirst);
//        WebElement elmntImage = waitForElement(By.xpath(strTextViewLocator.replace("<<TEXT>>", strImage)));
//        click(elmntImage);
        waitForElement(btnAdd);
        click(btnAdd);
    }

    public void tapSend() {
        sendSuccessMessageSeen = false;
        sendSuccessMessageText = null;
        waitForSecond(5);
        waitForElement(btnSend);
        click(btnSend);
        waitForSendToSettle();
    }

    private Object readWaitForIdleTimeout() {
        try {
            Object settings = ((io.appium.java_client.HasSettings) driver).getSettings();
            if (settings instanceof java.util.Map) {
                for (java.util.Map.Entry<?, ?> entry : ((java.util.Map<?, ?>) settings).entrySet()) {
                    if (io.appium.java_client.Setting.WAIT_FOR_IDLE_TIMEOUT.equals(entry.getKey())) {
                        return entry.getValue();
                    }
                    String key = entry.getKey() == null ? "" : String.valueOf(entry.getKey());
                    if (key.contains("waitForIdleTimeout") || key.contains("WAIT_FOR_IDLE_TIMEOUT")) {
                        return entry.getValue();
                    }
                }
            }
        } catch (RuntimeException e) {
            System.out.println("[message-send] could not read waitForIdleTimeout: " + e.getMessage());
        }
        return null;
    }

    private void recordSuccessMessageFromSource() {
        sendSuccessMessageSeen = true;
        sendSuccessMessageText = SEND_SUCCESS_MESSAGE;
        takeScreenshot(driver);
        System.out.println("[message-send] success message displayed after send: '" + sendSuccessMessageText + "'");
    }

    private void waitForSendToSettle() {
        // MMH-881 shared fix 4b (21 Dec S1 evidence 881all-fix3b-msg-v1):
        // the full getPageSource() poll at the compose->Inbox page swap took
        // up to 4-5 s on the slow host and spanned the whole ~2-3 s success
        // toast, so no page-source snapshot ever contained 'Your Message has
        // been sent Successfully' although the message WAS sent (S2 found it
        // in Sent). The wait now polls the exact success TextView directly with
        // one lightweight findElements call per iteration (no full page-source
        // dump during the send/transition) and captures its exact text as soon
        // as it is displayed. The 120 s bound and the exact-text assertion are
        // unchanged.
        long startedAt = System.currentTimeMillis();
        long nextLogAt = startedAt + 10000L;
        boolean settled = false;
        int polls = 0;
        long toastCallTotalMs = 0L;
        long toastCallMaxMs = 0L;
        String lastError = null;
        By successMessage = SEND_SUCCESS_TEXT;
        java.time.Duration previousImplicitWait = null;
        Object previousIdleTimeout = null;
        try {
            try {
                previousImplicitWait = driver.manage().timeouts().getImplicitWaitTimeout();
                driver.manage().timeouts().implicitlyWait(java.time.Duration.ofMillis(0));
            } catch (RuntimeException e) {
                previousImplicitWait = null;
                System.out.println("[message-send] implicit wait unchanged: " + e.getMessage());
            }
            previousIdleTimeout = readWaitForIdleTimeout();
            try {
                ((io.appium.java_client.HasSettings) driver)
                        .setSetting(io.appium.java_client.Setting.WAIT_FOR_IDLE_TIMEOUT, SEND_POLL_FAST_WAIT_MILLIS);
            } catch (RuntimeException e) {
                System.out.println("[message-send] waitForIdleTimeout unchanged: " + e.getMessage());
            }
            while (System.currentTimeMillis() - startedAt < SEND_SETTLE_TIMEOUT_SECONDS * 1000L) {
                long callStart = System.currentTimeMillis();
                boolean seenThisPoll = false;
                lastError = null;
                try {
                    for (WebElement feedback : driver.findElements(successMessage)) {
                        try {
                            String text = feedback.getText();
                            if (text != null && SEND_SUCCESS_MESSAGE.equals(text.trim())) {
                                seenThisPoll = true;
                                break;
                            }
                        } catch (RuntimeException stale) {
                            // toast element went stale while reading; next poll re-finds it
                        }
                    }
                } catch (RuntimeException e) {
                    lastError = e.getMessage();
                }
                long callMs = System.currentTimeMillis() - callStart;
                polls++;
                toastCallTotalMs += callMs;
                toastCallMaxMs = Math.max(toastCallMaxMs, callMs);
                long now = System.currentTimeMillis();
                if (seenThisPoll) {
                    recordSuccessMessageFromSource();
                    settled = true;
                    System.out.println("[message-send] the Request compose page settled after "
                            + ((now - startedAt) / 1000) + " s (successFeedbackSeen=true, "
                            + "settled by the success feedback); polls=" + polls
                            + ", avgToastCheckMs=" + (toastCallTotalMs / polls)
                            + ", maxToastCheckMs=" + toastCallMaxMs);
                    break;
                }
                System.out.println("[message-send] poll " + polls + " t="
                        + ((now - startedAt) / 1000) + " s toastCheckMs=" + callMs
                        + " success=false successFeedbackSeen=" + sendSuccessMessageSeen
                        + (lastError == null ? "" : " error=" + lastError));
                if (now >= nextLogAt) {
                    System.out.println("[message-send] success feedback not seen yet after "
                            + ((now - startedAt) / 1000) + " s; polls=" + polls
                            + ", avgToastCheckMs=" + (toastCallTotalMs / polls)
                            + ", maxToastCheckMs=" + toastCallMaxMs);
                    nextLogAt += 10000L;
                }
                sleepQuietly(SEND_POLL_PAUSE_MILLIS);
            }
        } finally {
            try {
                Object restoreIdle = previousIdleTimeout != null ? previousIdleTimeout : 10000;
                ((io.appium.java_client.HasSettings) driver)
                        .setSetting(io.appium.java_client.Setting.WAIT_FOR_IDLE_TIMEOUT, restoreIdle);
            } catch (RuntimeException e) {
                System.out.println("[message-send] could not restore waitForIdleTimeout: " + e.getMessage());
            }
            try {
                if (previousImplicitWait != null) {
                    driver.manage().timeouts().implicitlyWait(previousImplicitWait);
                }
            } catch (RuntimeException e) {
                System.out.println("[message-send] could not restore implicit wait: " + e.getMessage());
            }
        }
        boolean sentTabShown = false;
        if (!settled) {
            // Diagnostic only on failure: one final page read to log whether the
            // Inbox tabs are shown; the assertion stays exactly as before.
            String finalSource = null;
            try {
                finalSource = driver.getPageSource();
            } catch (RuntimeException e) {
                System.out.println("[message-send] final page source unavailable: " + e.getMessage());
            }
            sentTabShown = finalSource != null && finalSource.contains("text=\"Sent\"");
            System.out.println("[message-send] the success feedback was not seen within "
                    + SEND_SETTLE_TIMEOUT_SECONDS + " s; successFeedbackSeen=" + sendSuccessMessageSeen
                    + ", settled=false, sentTabShown=" + sentTabShown + ", polls=" + polls);
        }
        System.out.println("[message-send] send wait finished after "
                + ((System.currentTimeMillis() - startedAt) / 1000) + " s; settled=" + settled
                + ", sentTabShown=" + sentTabShown
                + ", successFeedbackSeen=" + sendSuccessMessageSeen
                + ", successText=" + sendSuccessMessageText
                + ", polls=" + polls + ", avgToastCheckMs=" + (polls > 0 ? (toastCallTotalMs / polls) : 0L)
                + ", maxToastCheckMs=" + toastCallMaxMs);
    }

    private boolean pollSuccessMessage(By successMessage) {
        if (sendSuccessMessageSeen) {
            return true;
        }
        try {
            for (WebElement feedback : driver.findElements(successMessage)) {
                try {
                    if (feedback.isDisplayed()) {
                        String text = feedback.getText();
                        if (text != null && SEND_SUCCESS_MESSAGE.equals(text.trim())) {
                            sendSuccessMessageSeen = true;
                            sendSuccessMessageText = text.trim();
                            takeScreenshot(driver);
                            System.out.println("[message-send] success message displayed after "
                                    + "send: '" + sendSuccessMessageText + "'");
                            return true;
                        }
                    }
                } catch (RuntimeException ignored) {
                    // element went stale while the page was re-rendering
                }
            }
        } catch (RuntimeException ignored) {
            // page source unavailable during a transition
        }
        return false;
    }

    private boolean isAnyDisplayed(List<WebElement> elements) {
        if (elements == null) {
            return false;
        }
        for (WebElement element : elements) {
            try {
                if (element.isDisplayed()) {
                    return true;
                }
            } catch (RuntimeException ignored) {
                // element went stale while the page was re-rendering
            }
        }
        return false;
    }

    private void sleepQuietly(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // i087: the success TextView is transient (see tapSend note). Assert the
    // exact text captured while it was displayed after SEND; if the send poll
    // did not capture it (direct call), make a short bounded check for it.
    public boolean verifySuccessfullMessage() {
        if (!sendSuccessMessageSeen) {
            By successMessage = SEND_SUCCESS_TEXT;
            long until = System.currentTimeMillis() + 5000L;
            while (System.currentTimeMillis() < until && !sendSuccessMessageSeen) {
                pollSuccessMessage(successMessage);
                if (!sendSuccessMessageSeen) {
                    sleepQuietly(300);
                }
            }
        }
        boolean verified = sendSuccessMessageSeen
                && SEND_SUCCESS_MESSAGE.equals(sendSuccessMessageText);
        System.out.println("[message-send] verify success message: seen=" + sendSuccessMessageSeen
                + ", text=" + sendSuccessMessageText + ", expected='" + SEND_SUCCESS_MESSAGE
                + "', verified=" + verified);
        return verified;
    }

    public boolean verifySuccessfullMessageIOS() {
        takeScreenshot(driver);
//        waitForElementIgnoreStale(lblSuccessfullMessage);
        return verifyElement(lblSuccessfullMessage);
    }

    public boolean verifySentMessage(List<String> lstSentMessage) {
        WebElement elmntSentMessageInfo = waitForElement(By.xpath(strSentMessageLocator
                .replace("<<STAFF>>", lstSentMessage.get(0))
                .replace("<<SERVICE>>", lstSentMessage.get(1))
                .replace("<<MESSAGE>>", TestDataUtil.getValue(lstSentMessage.get(2)))));
        takeScreenshot(driver);
        return verifyElement(elmntSentMessageInfo);
    }

    public boolean verifySentMessageIOS(List<String> lstSentMessage) {
waitForElement(elmntPatientSent);
click(elmntPatientSent);
        System.out.println("elmntSentMessageInfo>> "+By.xpath(strSentMessageLocatorIOS
                .replace("<<STAFF>>", lstSentMessage.get(0))
                .replace("<<SERVICE>>", lstSentMessage.get(1))
                .replace("<<MESSAGE>>", TestDataUtil.getValue(lstSentMessage.get(2)))));
        WebElement elmntSentMessageInfo = waitForElement(By.xpath(strSentMessageLocatorIOS
                .replace("<<STAFF>>", lstSentMessage.get(0))
                .replace("<<SERVICE>>", lstSentMessage.get(1))
                .replace("<<MESSAGE>>", TestDataUtil.getValue(lstSentMessage.get(2)))));
        takeScreenshot(driver);
        return verifyElement(elmntSentMessageInfo);
    }

    public void selectRole(String strRole) {
        waitForElement(elmntSelectRole);
        waitForSecond(5);
        WebElement elmntRole = null;
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            elmntRole = waitForElement(By.xpath(strTextViewLocator.replace("<<TEXT>>", strRole)));
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            elmntRole = waitForElement(By.xpath(strTextViewLocatorIOS.replace("<<TEXT>>", strRole)));
        }
        click(elmntRole);
    }

    public void enterPatient(String strRole) {
        waitForSecond(3);
        waitForElement(elmntSelectPatient);
        waitForElement(txtPatient);
        enterValue(txtPatient, strRole);
        waitForSecond(3);
        WebElement elmntRole = waitForElement(By.xpath(strContainsTextViewLocator.replace("<<TEXT>>", strRole)));
        click(elmntRole);
        waitForSecond(3);
    }

    public void enterPatientIOS(String strRole) {
        waitForSecond(3);
        waitForElement(elmntSelectPatient);
        waitForElement(txtPatient);
        enterValue(txtPatient, strRole);
        WebElement elmntRole = waitForElement(By.xpath(strContainsTextViewLocatorIOS.replace("<<TEXT>>", strRole)));
        click(elmntRole);
    }

    public boolean verifyReceivedMessage(List<String> lstReceiveMessage) {
        By elmntReceivedMessageInfo = null;
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            System.out.println("elmntReceivedMessageInfo>> "+By.xpath(strReceivedMessageLocator
                    .replace("<<SERVICE>>", lstReceiveMessage.get(0))
                    .replace("<<MESSAGE>>", TestDataUtil.getValue(lstReceiveMessage.get(1)))));

            elmntReceivedMessageInfo = By.xpath(strReceivedMessageLocator
                    .replace("<<SERVICE>>", lstReceiveMessage.get(0))
                    .replace("<<MESSAGE>>", TestDataUtil.getValue(lstReceiveMessage.get(1))));

        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            System.out.println("elmntReceivedMessageInfo>> "+By.xpath(strReceivedMessageLocatorIOS
                    .replace("<<SERVICE>>", lstReceiveMessage.get(0))
                    .replace("<<MESSAGE>>", TestDataUtil.getValue(lstReceiveMessage.get(1)))));
            elmntReceivedMessageInfo = By.xpath(strReceivedMessageLocatorIOS
                    .replace("<<SERVICE>>", lstReceiveMessage.get(0))
                    .replace("<<MESSAGE>>", TestDataUtil.getValue(lstReceiveMessage.get(1))));
        }
        waitForSecond(5);
        long startTime = System.currentTimeMillis();
        while (!(verifyElement(elmntReceivedMessageInfo))) {
            swipeUpShort();
            if (!exitLoop(600000, startTime)) {
                System.out.println("Loop Break 2");
                break;
            }
        }

        takeScreenshot(driver);
        return verifyElement(elmntReceivedMessageInfo);
    }

    public boolean verifyReplyMessage(List<String> lstReceiveMessage) {
        By elmntReceivedMessageInfo = null;
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            elmntReceivedMessageInfo = By.xpath(strReceivedMessageLocator
                    .replace("<<SERVICE>>", lstReceiveMessage.get(0))
                    .replace("<<MESSAGE>>", TestDataUtil.getValue(lstReceiveMessage.get(1))));
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            System.out.println("elmntReceivedMessageInfo>> "+By.xpath(strReplyMessageLocatorIOS
                    .replace("<<SERVICE>>", lstReceiveMessage.get(0))
                    .replace("<<MESSAGE>>", TestDataUtil.getValue(lstReceiveMessage.get(1)))));
            elmntReceivedMessageInfo = By.xpath(strReplyMessageLocatorIOS
                    .replace("<<SERVICE>>", lstReceiveMessage.get(0))
                    .replace("<<MESSAGE>>", TestDataUtil.getValue(lstReceiveMessage.get(1))));
        }
        waitForSecond(5);
        long startTime = System.currentTimeMillis();
        while (!(verifyElement(elmntReceivedMessageInfo))) {
            swipeUpShort();
            if (!exitLoop(600000, startTime)) {
                System.out.println("Loop Break 2");
                break;
            }
        }

        takeScreenshot(driver);
        return verifyElement(elmntReceivedMessageInfo);
    }

    public boolean tapReceivedMessage(List<String> lstReceiveMessage) {
        By elmntReceivedMessageInfo = null;
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {

            elmntReceivedMessageInfo = By.xpath(strReceivedMessageLocator
                    .replace("<<SERVICE>>", lstReceiveMessage.get(0))
                    .replace("<<MESSAGE>>", TestDataUtil.getValue(lstReceiveMessage.get(1))));
            System.out.println("elmntReceivedMessageInfo ::"+elmntReceivedMessageInfo);
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            System.out.println("elmntReceivedMessageInfo>> "+By.xpath(strReceivedMessageLocatorIOS
                    .replace("<<SERVICE>>", lstReceiveMessage.get(0))
                    .replace("<<MESSAGE>>", TestDataUtil.getValue(lstReceiveMessage.get(1)))));
            elmntReceivedMessageInfo = By.xpath(strReceivedMessageLocatorIOS
                    .replace("<<SERVICE>>", lstReceiveMessage.get(0))
                    .replace("<<MESSAGE>>", TestDataUtil.getValue(lstReceiveMessage.get(1))));
        }
        waitForSecond(5);
        long startTime = System.currentTimeMillis();
        while (!(verifyElement(elmntReceivedMessageInfo))) {
            swipeUpShort();
            if (!exitLoop(600000, startTime)) {
                System.out.println("Loop Break 2");
                break;
            }
        }
        takeScreenshot(driver);
        return click(elmntReceivedMessageInfo);
    }

    public boolean tapReplyMessage(List<String> lstReceiveMessage) {
        By elmntReceivedMessageInfo = null;
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            elmntReceivedMessageInfo = By.xpath(strReceivedMessageLocator
                    .replace("<<SERVICE>>", lstReceiveMessage.get(0))
                    .replace("<<MESSAGE>>", TestDataUtil.getValue(lstReceiveMessage.get(1))));
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            System.out.println("elmntReceivedMessageInfo>> "+By.xpath(strReplyMessageLocatorIOS
                    .replace("<<SERVICE>>", lstReceiveMessage.get(0))
                    .replace("<<MESSAGE>>", TestDataUtil.getValue(lstReceiveMessage.get(1)))));
            elmntReceivedMessageInfo = By.xpath(strReplyMessageLocatorIOS
                    .replace("<<SERVICE>>", lstReceiveMessage.get(0))
                    .replace("<<MESSAGE>>", TestDataUtil.getValue(lstReceiveMessage.get(1))));
        }
        waitForSecond(5);
        long startTime = System.currentTimeMillis();
        while (!(verifyElement(elmntReceivedMessageInfo))) {
            swipeUpShort();
            if (!exitLoop(600000, startTime)) {
                System.out.println("Loop Break 2");
                break;
            }
        }
        takeScreenshot(driver);
        return click(elmntReceivedMessageInfo);
    }

    public boolean verifySpecificMsgDetails(List<String> lstMessageDetails) {
        boolean blResult = false;
        waitForElement(OPENED_MESSAGE_DATE);
        for (String strMessageDetail : lstMessageDetails) {
            WebElement elmntMessageDetail = waitForElement(By.xpath(strContainsTextViewLocator.replace("<<TEXT>>", TestDataUtil.getValue(strMessageDetail))));
            System.out.println("elmntMessageDetail ::"+elmntMessageDetail);
            blResult = verifyElement(elmntMessageDetail);
            if (blResult == false) {
                takeScreenshot(driver);
                return blResult;
            }
        }
        takeScreenshot(driver);
        return blResult;
    }

    public boolean verifySpecificMsgDetailsIOS(List<String> lstMessageDetails) {
        boolean blResult = false;
        for (String strMessageDetail : lstMessageDetails) {
            WebElement elmntMessageDetail = waitForElement(By.xpath(strInboxDetailsLocatorIOS.replace("<<TEXT>>", TestDataUtil.getValue(strMessageDetail))));
            blResult = verifyElement(elmntMessageDetail);
            if (blResult == false) {
                takeScreenshot(driver);
                return blResult;
            }
        }
        takeScreenshot(driver);
        return blResult;
    }

    public boolean verifyGroupMsgDetailsIOS(List<String> lstMessageDetails) {
        boolean blResult = false;
        for (String strMessageDetail : lstMessageDetails) {
            WebElement elmntMessageDetail = waitForElement(By.xpath(strTextViewLocatorIOS.replace("<<TEXT>>", TestDataUtil.getValue(strMessageDetail))));
            blResult = verifyElement(elmntMessageDetail);
            navigateToBack();
            waitForSecond(6);
//            waitForElement(elmntLoginLink);
//            click(elmntLoginLink);
            if (blResult == false) {
                takeScreenshot(driver);
                return blResult;
            }
        }
        takeScreenshot(driver);
        return blResult;
    }

    public void tapAttachedFile() {
        waitForElement(lnkAttachedFile);
        click(lnkAttachedFile);
    }

    /** On Android the app downloads the picture and opens it in Photos; Back returns to the message. */
    public boolean verifyDownloadedFile() {
        if (driver instanceof AndroidDriver) {
            AndroidDriver android = (AndroidDriver) driver;
            wait.until(ignored -> PHOTOS_APP.equals(android.getCurrentPackage()));
            boolean pictureShown = waitForElement(OPENED_PICTURE).isDisplayed();
            takeScreenshot(driver);
            driver.navigate().back();
            wait.until(ignored -> MMH_APP.equals(android.getCurrentPackage()));
            return pictureShown;
        }
        waitForElement(elmntAttachedFile);
        return verifyElement(elmntAttachedFile);
    }

    public void tapArchiveIcon() {
        waitForSecond(5);
        waitForElementClickable(iconArchive);
        waitForSecond(2);
        click(iconArchive);
    }

    public void tapYes() {
        waitForElement(btnYes);
        click(btnYes);
    }

    public void tapReplyIcon() {
        waitForElement(iconReply);
        click(iconReply);
    }

    public void enterReplyMessage(String strReplyMessage) {
        waitForSecond(2);
        waitForElement(txtReplyMessage);
        enterValue(txtReplyMessage, strReplyMessage);
        if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            waitForElement(btnDone);
            click(btnDone);
        }
    }

    public void tapNotification() {
        waitForElement(iconNotification);
        click(iconNotification);
    }

    /** Opens a message setting ("Signature Settings", "Auto reply Settings", ...) from the Settings tab. */
    public void openMessageSetting(String strSetting) {
        waitForElement(SETTINGS_TAB).click();
        By setting = By.xpath(strTextViewLocator.replace("<<TEXT>>", strSetting));
        waitForElement(setting).click();
        waitForElement(SETTING_SAVE);
        waitForElement(SETTING_TEXT);
        // The page opens empty and fills in the saved values a moment later.
        waitForSecond(3);
    }

    public void enterSettingText(String strText) {
        WebElement text = waitForElement(SETTING_TEXT);
        text.click();
        text.clear();
        text.sendKeys(strText);
        wait.until(ignored -> strText.equals(driver.findElement(SETTING_TEXT).getText().trim()));
        takeScreenshot(driver);
    }

    /** The app shows no "saved" message: it goes back to the list of settings when the save is done. */
    public void saveMessageSetting(String strSetting) {
        waitForElement(SETTING_SAVE).click();
        waitForElement(By.xpath(strTextViewLocator.replace("<<TEXT>>", strSetting)));
        wait.until(ignored -> driver.findElements(SETTING_SAVE).isEmpty());
    }

    public void setMessageSettingSwitch(boolean on) {
        if (isMessageSettingOn() != on) {
            waitForElement(SETTING_SWITCH).click();
            waitForSecond(1);
        }
        Assert.assertEquals(isMessageSettingOn(), on, "The setting's switch is on");
    }

    /** The app does not publish the switch's state (always checked=false), so it is read from its colour: orange is on. */
    public boolean isMessageSettingOn() {
        byte[] picture = waitForElement(SETTING_SWITCH).getScreenshotAs(OutputType.BYTES);
        try {
            BufferedImage image = ImageIO.read(new ByteArrayInputStream(picture));
            int orange = 0;
            for (int x = 0; x < image.getWidth(); x++) {
                for (int y = 0; y < image.getHeight(); y++) {
                    int rgb = image.getRGB(x, y);
                    int red = (rgb >> 16) & 0xFF;
                    int green = (rgb >> 8) & 0xFF;
                    int blue = rgb & 0xFF;
                    if (red > 200 && green > 60 && green < 140 && blue < 60) {
                        orange++;
                    }
                }
            }
            return orange > 200;
        } catch (IOException unreadable) {
            throw new UncheckedIOException("Could not read the picture of the switch", unreadable);
        }
    }

    /** Sets From Date to today and To Date to tomorrow, so the range also covers New Zealand's date. */
    public void setOutOfOfficeFromTodayToTomorrow() {
        LocalDate today = LocalDate.parse(((AndroidDriver) driver).getDeviceTime("YYYY-MM-DD"));
        LocalDate tomorrow = today.plusDays(1);
        pickSettingDate("From Date", today, CALENDAR_TODAY, false);
        pickSettingDate("To Date", tomorrow,
                By.xpath(strCalendarDayLocator.replace("<<TEXT>>", CALENDAR_DAY.format(tomorrow))),
                tomorrow.getMonth() != today.getMonth());
        takeScreenshot(driver);
    }

    /**
     * The calendar slides open. When it is read during the slide, the phone keeps publishing the days at
     * their half-way places and a tap lands on another day (seen 2026-12-29), so nothing is read for the
     * first seconds. The chosen date is checked and picked again when it is wrong.
     */
    private void pickSettingDate(String strDateName, LocalDate date, By day, boolean nextMonth) {
        String expected = SETTING_DATE.format(date);
        for (int attempt = 1; attempt <= 3; attempt++) {
            waitForElement(By.xpath(strSettingDateLocator.replace("<<TEXT>>", strDateName))).click();
            waitForSecond(3);
            waitForElementToStandStill(CALENDAR_NEXT_MONTH);
            if (nextMonth) {
                driver.findElement(CALENDAR_NEXT_MONTH).click();
            }
            waitForElementToStandStill(day).click();
            String chosen = settingDate(strDateName);
            if (expected.equals(chosen)) {
                return;
            }
            System.out.println("[message-setting] " + strDateName + " became " + chosen + " instead of " + expected
                    + " (attempt " + attempt + ")");
        }
        Assert.fail(strDateName + " could not be set to " + expected);
    }

    private WebElement waitForElementToStandStill(By locator) {
        Rectangle before = waitForElement(locator).getRect();
        long startedAt = System.currentTimeMillis();
        while (System.currentTimeMillis() - startedAt < 15000L) {
            waitForSecond(2);
            Rectangle now = waitForElement(locator).getRect();
            if (now.equals(before)) {
                break;
            }
            before = now;
        }
        return driver.findElement(locator);
    }

    /** "From Date * 29-12-2026" gives "29-12-2026". */
    public String settingDate(String strDateName) {
        wait.until(ignored -> driver.findElements(CALENDAR_NEXT_MONTH).isEmpty());
        String text = waitForElement(By.xpath(strSettingDateLocator.replace("<<TEXT>>", strDateName))).getText().trim();
        return text.substring(text.lastIndexOf(' ') + 1);
    }

    /** Text of the setting page that is open. */
    public String settingText() {
        String text = waitForElement(SETTING_TEXT).getText().trim();
        takeScreenshot(driver);
        return text;
    }

    /** Text already in the message box of a new message. */
    public String newMessageText() {
        String text = waitForElement(txtMessage).getText().trim();
        takeScreenshot(driver);
        return text;
    }

    /** Waits for a message with this text in the Inbox list, which is loaded again on each turn. */
    public boolean waitForMessageInInbox(String strText) {
        By message = By.xpath(strContainsTextViewLocator.replace("<<TEXT>>", strText));
        long startedAt = System.currentTimeMillis();
        do {
            tapTabInInbox("Sent");
            tapTabInInbox("Inbox");
            waitForSecond(5);
            if (!driver.findElements(message).isEmpty()) {
                takeScreenshot(driver);
                return true;
            }
        } while (System.currentTimeMillis() - startedAt < AUTOMATIC_REPLY_WAIT_MILLIS);
        takeScreenshot(driver);
        return false;
    }
}
