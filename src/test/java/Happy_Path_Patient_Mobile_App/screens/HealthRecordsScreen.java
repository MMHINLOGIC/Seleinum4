package Happy_Path_Patient_Mobile_App.screens;

import cap.common.BaseScreen;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/** Screen for 2_MMH_Health_Records.feature (the ALEX account has its own AlexHealthRecordsScreen). */
public class HealthRecordsScreen extends BaseScreen {


    private static final int HR_WAIT_SECONDS = 20;

    private static final int MAX_RECORD_LIST_SWIPES = 10;

    public HealthRecordsScreen(WebDriver driver) {
        super(driver);
    }


    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"Health Records\"] | //android.widget.Button[@text=\"Health Records\"]")
    @iOSXCUITFindBy(id = "Health Records")
    protected WebElement elmntHealthRecords;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='HELP']")
    protected WebElement btnHelp;

    @AndroidFindBy(xpath = "(//android.widget.Image[@text='Pathology Tests Explained'])[1]")
    protected WebElement elmntPathologyTestsExplained;

    @AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc='Close Button']")
    protected WebElement iconClose;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='1' or @text='2']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='2' or @name='3']")
    protected List<WebElement> lstHealthRecordNo;

    // ---------- Locators ----------

    String strContainsTextViewLocator = new StringBuilder()
            .append("(//android.widget.TextView[contains(@text,\"")
            .append("<<TEXT>>").append("\")])[1]").toString();

    String strContainsStaticTextLocatorIOS = new StringBuilder()
            .append("//XCUIElementTypeStaticText[contains(@name,\"")
            .append("<<TEXT>>").append("\")]").toString();

    String strStaticTextLocatorIOS = new StringBuilder()
            .append("//XCUIElementTypeStaticText[@name='")
            .append("<<TEXT>>").append("']").toString();


    String strButtonTextLocator = new StringBuilder()
            .append("//android.widget.Button[contains(@content-desc,'")
            .append("<<TEXT>>").append("') or contains(@text,'")
            .append("<<TEXT>>").append("')]").toString();

    String strButtonTextLocatorIOS = new StringBuilder()
            .append("//XCUIElementTypeButton[@name='")
            .append("<<TEXT>>").append("']").toString();

    String strTextViewLocator = new StringBuilder()
            .append("//android.widget.TextView[@text='")
            .append("<<TEXT>>").append("']").toString();

    String strRecordsViewLocator = new StringBuilder()
            .append("(//android.widget.TextView[contains(@text,'")
            .append("<<TEXT>>").append("')]/following::android.widget.TextView[@text='View'])[1]").toString();

    // 8.8.1 record row (881home2-hrflow1-details.xml): the record name and date
    // are sibling TextViews inside the row; the row's View control is a
    // TextView text='View' [847,1604][958,1664] in that same row container
    // (tapping its centre expanded the record in the survey probe
    // 881home2-hrflow1). The old build locator tapped the date TextView only
    // (the row's View control is the control this page publishes).
    String strRecordsViewLocator1 = new StringBuilder()
            .append("(//android.widget.TextView[contains(@text,'")
            .append("<<TEXT1>>").append("')]/following-sibling::android.widget.TextView[@text='")
            .append("<<TEXT2>>").append("']")
            .append("/ancestor::android.view.View[.//android.widget.TextView[@text='View']][1]")
            .append("//android.widget.TextView[@text='View'])[1]").toString();

    //android.widget.TextView[contains(@text,'blood Test')]//following-sibling::android.widget.TextView[@text='03 Nov 2023']

    String strRecordsViewLocatorIOS = new StringBuilder()
            .append("(//XCUIElementTypeStaticText[contains(@name,'")
            .append("<<TEXT1>>").append("')]//following::XCUIElementTypeStaticText[@name='")
            .append("<<TEXT2>>").append("']//following::XCUIElementTypeStaticText[@name='View'])[1]").toString();

    private static final String strRecordTextLocator =
            "//android.widget.TextView[contains(@text,<<TEXT>>)]";

    // ---------- Functions ----------

    public void tapHealthRecordOption(String strHealthRecordOption) {
//        waitForElements(lstHealthRecordNo);
        waitForSecond(4);
        waitForElement(elmntHealthRecords);
        waitForElementIgnoreStale(elmntHealthRecords);
        WebElement elmntHealthRecords = waitForElement(By.xpath(strContainsTextViewLocator.replace("<<TEXT>>", strHealthRecordOption)));
        waitForElement(elmntHealthRecords);
        System.out.println(">>>>>>>>>>>>>>>>>>>>>elmntHealthRecords"+elmntHealthRecords);
        click(elmntHealthRecords);
        waitForSecond(3);
    }

    public boolean verifyRecords(String strHealthRecordOption, List<String> lstRecords) {
        boolean blResult = false;
        waitForElement(By.xpath(strButtonTextLocator.replace("<<TEXT>>", strHealthRecordOption)));

        for (String strRecord : lstRecords) {
            WebElement elmntRecord = waitForRecordDisplayed(strRecord);
            System.out.println(">>>>>>>>>>>>>>>>>>>>>elmntRecord"+elmntRecord);
            blResult = verifyElement(elmntRecord);
            if (blResult == false) {
                takeScreenshot(driver);
                return blResult;
            }
        }
        takeScreenshot(driver);
        return blResult;
    }

    public void tapRecordView(List<String> lstRecords) {
//      WebElement elmntRecord = waitForElement(By.xpath(strRecordsViewLocator.replace("<<TEXT>>", lstRecords.get(0))));
        WebElement elmntRecord = waitForElement(By.xpath(strRecordsViewLocator1
                .replace("<<TEXT1>>", lstRecords.get(0))
                .replace(("<<TEXT2>>"), lstRecords.get(1))));
        System.out.println(">>>>>>>>>>>>>>>>elmntRecord"+elmntRecord);
        click(elmntRecord);
    }

    public boolean verifyRecordDetails(List<String> lstRecordDetails) {
        boolean blResult = false;
        waitForSecond(3);
//        swipeUpShort();
        for (String strRecordDetail : lstRecordDetails) {
            WebElement elmntDetail = waitForElement(By.xpath(strContainsTextViewLocator.replace("<<TEXT>>", strRecordDetail)));
            blResult = verifyElement(elmntDetail);
            if (blResult == false) {
                takeScreenshot(driver);
                return blResult;
            }
        }
        takeScreenshot(driver);
        return blResult;
    }

    public void tapHelp() {
        waitForElement(btnHelp);
        click(btnHelp);
    }

    public boolean verifyPathologyTestsExplained() {
        waitForElement(elmntPathologyTestsExplained);
        takeScreenshot(driver);
        return verifyElement(elmntPathologyTestsExplained);
    }

    public void tapClose() {
        waitForElement(iconClose);
        click(iconClose);
    }

    public void tapHealthRecordOptionIOS(String strHealthRecordOption) {
//        waitForElements(lstHealthRecordNo);
        waitForSecond(2);
        waitForElement(elmntHealthRecords);
        waitForElementIgnoreStale(elmntHealthRecords);
        WebElement elmntHealthRecords = waitForElement(By.xpath(strStaticTextLocatorIOS.replace("<<TEXT>>", strHealthRecordOption)));
        System.out.println("elmntHealthRecords : :"+elmntHealthRecords);
        waitForElement(elmntHealthRecords);
        click(elmntHealthRecords);
    }

    public boolean verifyRecordsIOS(String strHealthRecordOption, List<String> lstRecords) {
        boolean blResult = false;
        System.out.println("strHealthRecordOption ::"+strHealthRecordOption);
        System.out.println("lstRecords ::"+lstRecords);
        waitForElement(By.xpath(strButtonTextLocatorIOS.replace("<<TEXT>>", strHealthRecordOption)));

        for (String strRecord : lstRecords) {
            WebElement elmntRecord = waitForElement(By.xpath(strContainsStaticTextLocatorIOS.replace("<<TEXT>>", strRecord)));
            blResult = verifyElement(elmntRecord);
            if (blResult == false) {
                takeScreenshot(driver);
                return blResult;
            }
        }
        takeScreenshot(driver);
        return blResult;
    }

    public void tapRecordViewIOS(List<String> lstRecords) {
//      WebElement elmntRecord = waitForElement(By.xpath(strRecordsViewLocator.replace("<<TEXT>>", lstRecords.get(0))));
        waitForSecond(3);
        WebElement elmntRecord = waitForElement(By.xpath(strRecordsViewLocatorIOS
                .replace("<<TEXT1>>", lstRecords.get(0))
                .replace(("<<TEXT2>>"), lstRecords.get(1))));
        System.out.println("elmntRecord :: "+elmntRecord);
        click(elmntRecord);
    }

    public boolean verifyRecordDetailsIOS(List<String> lstRecordDetails) {
        boolean blResult = false;
        waitForSecond(3);
        swipeUpShort();
//        waitForSecond(1);
        swipeUpShort();
        for (String strRecordDetail : lstRecordDetails) {
            waitForSecond(3);
            WebElement elmntDetail = waitForElement(By.xpath(strContainsStaticTextLocatorIOS.replace("<<TEXT>>", strRecordDetail)));
            System.out.println("Name" + strRecordDetail);
            blResult = verifyElement(elmntDetail);
            if (blResult == false) {
                takeScreenshot(driver);
                return blResult;
            }
        }
        takeScreenshot(driver);
        return blResult;
    }

    /**
     * The record text once it is actually displayed on a record-type list.
     * Rows below the fold are published in the tree as zero-height placeholders
     * at the screen's bottom edge (e.g. the '13 Feb 2025' row at
     * [78,2363][346,2363] in 881home2-survey-presc1-home-deep.xml) and are not
     * displayed until the list is scrolled. Waits for the text to be published
     * at all, then scrolls the list down in bounded steps
     * (MAX_RECORD_LIST_SWIPES) until a matching TextView is displayed with a
     * non-zero height. Falls back to the original waitForElement so a genuinely
     * missing record still fails loudly.
     */
    private WebElement waitForRecordDisplayed(String text) {
        By locator = By.xpath(strRecordTextLocator.replace("<<TEXT>>", xpathLiteral(text)));
        long appearDeadline = System.currentTimeMillis() + HR_WAIT_SECONDS * 1000L;
        while (System.currentTimeMillis() < appearDeadline) {
            if (!driver.findElements(locator).isEmpty()) {
                break;
            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException interrupted) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        for (int attempt = 0; attempt <= MAX_RECORD_LIST_SWIPES; attempt++) {
            for (WebElement element : driver.findElements(locator)) {
                try {
                    Rectangle rect = element.getRect();
                    if (element.isDisplayed() && rect.getHeight() > 0) {
                        return element;
                    }
                } catch (RuntimeException stale) {
                    // The WebView replaced the node; re-read the list.
                }
            }
            if (attempt < MAX_RECORD_LIST_SWIPES) {
                swipeUpShort();
                waitForSecond(1);
            }
        }
        return waitForElement(locator);
    }

    private static String xpathLiteral(String value) {
        if (!value.contains("'")) {
            return "'" + value + "'";
        }
        if (!value.contains("\"")) {
            return "\"" + value + "\"";
        }
        return "concat('" + value.replace("'", "',\"'\",'") + "')";
    }
}
