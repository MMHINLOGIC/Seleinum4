package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import cap.helpers.Constants;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import java.io.File;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Provider "Communications -> Group Message - Email" additions for
 * PP-COM-02.02 (age range, matching patient count, attachment, send) and
 * PP-COM-02.03 (Sent tab, more info read count, open subject, download
 * attachment, next / previous).
 *
 * The compose basics (From, default provider, gender, To, subject, body) are
 * reused from the verified patient-glue MessagesPage steps
 * ("I enter the Compose GroupMessage {string}").
 *
 * LOCATOR NOTE: authored without a live DOM session; formcontrolname values
 * that are not verified elsewhere are backed by label-text fallbacks. Pending
 * live certification.
 */
public class GroupMessageEmailPage extends BasePage {

    public GroupMessageEmailPage(WebDriver driver) {
        super(driver);
    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";

    /** Input that belongs to a mat-form-field / label containing the text. */
    protected String elmntInputByLabel = "(//mat-form-field[.//mat-label[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER
            + "'),'<<REPLACEMENT>>')]]//input | //label[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER
            + "'),'<<REPLACEMENT>>')]/following::input[1])[1]";

    @FindBy(how = How.XPATH, using = "(//input[contains(translate(@formcontrolname,'AGEFROM','agefrom'),'agefrom') or contains(translate(@formcontrolname,'MINAGE','minage'),'minage')])[1]")
    protected WebElement txtAgeFrom;

    @FindBy(how = How.XPATH, using = "(//input[contains(translate(@formcontrolname,'AGETO','ageto'),'ageto') or contains(translate(@formcontrolname,'MAXAGE','maxage'),'maxage')])[1]")
    protected WebElement txtAgeTo;

    /** Optional button that refreshes the matching patient count. */
    protected String btnCheckCount = "(//button[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'count')"
            + " or contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'check')])[1]";

    /** Text that shows the number of matching patients. */
    protected String txtMatchingCount = "(//*[contains(translate(normalize-space(text()),'" + UPPER + "','" + LOWER + "'),'matching')"
            + " or contains(translate(normalize-space(text()),'" + UPPER + "','" + LOWER + "'),'patient count')"
            + " or contains(translate(normalize-space(text()),'" + UPPER + "','" + LOWER + "'),'recipients')])[1]";

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Attach Files')]")
    protected WebElement btnAttachFiles;

    @FindBy(how = How.XPATH, using = "//input[@type='file']")
    protected WebElement btnUploadFile;

    @FindBy(how = How.XPATH, using = "//span[text()='Attach ']")
    protected WebElement btnAttachDone;

    @FindBy(how = How.XPATH, using = "//span[text()=' Send Message ']")
    protected WebElement btnSendMessage;

    protected String txtSentSuccessfully = "//*[contains(translate(normalize-space(text()),'" + UPPER + "','" + LOWER + "'),'sent successfully')]";

    protected String tabSent = "(//*[self::span or self::div or self::a][normalize-space(text())='Sent' or normalize-space(text())='Sent Items' or normalize-space(text())='Sent Messages'])[1]";

    /** Sent grid row that contains the subject. */
    protected String rowBySubject = "(//*[self::tr or self::mat-row or self::mat-card][.//*[contains(normalize-space(text()),'<<REPLACEMENT>>')]])[1]";

    protected String txtReadCount = "(//*[contains(translate(normalize-space(text()),'" + UPPER + "','" + LOWER + "'),'read')])";

    protected String lnkAttachment = "(//*[self::a or self::span or self::button][contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER
            + "'),'.jpg') or contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'.pdf') or contains(translate(normalize-space(.),'"
            + UPPER + "','" + LOWER + "'),'download') or contains(@class,'attach')])[1]";

    protected String btnNext = "(//*[self::button or self::span or self::a or self::mat-icon][normalize-space(text())='Next' or normalize-space(text())='navigate_next' or normalize-space(text())='chevron_right' or @aria-label='Next'])[1]";

    protected String btnPrevious = "(//*[self::button or self::span or self::a or self::mat-icon][normalize-space(text())='Previous' or normalize-space(text())='navigate_before' or normalize-space(text())='chevron_left' or @aria-label='Previous'])[1]";

    protected String strUploadFolder = new StringBuilder().append(System.getProperty("user.dir")).append(File.separator)
            .append(Constants.CONFIG_FOLDER).append(File.separator).append(Constants.IMAGES_FOLDER).append(File.separator).toString();

    protected String strDownloadFolder = new StringBuilder().append(System.getProperty("user.dir")).append(File.separator)
            .append(Constants.DOWNLOAD_PATH).toString();

    private void enterInputValue(WebElement elmntPrimary, String strLabel, String strValue) {
        WebElement elmntTarget = null;
        if (verifyElement(elmntPrimary)) {
            elmntTarget = elmntPrimary;
        } else {
            elmntTarget = waitForElement(By.xpath(elmntInputByLabel.replace("<<REPLACEMENT>>", strLabel)));
        }
        jsScrollIntoView(elmntTarget);
        elmntTarget.clear();
        elmntTarget.sendKeys(strValue);
    }

    /** Enters the From / To age range of the group. */
    public boolean enterAgeRange(String strAgeFrom, String strAgeTo) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            enterInputValue(txtAgeFrom, "from", strAgeFrom);
            enterInputValue(txtAgeTo, "to", strAgeTo);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to enter the Group Message age range >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Reads the matching patient count (refreshing it when a count button exists); returns -1 when not found. */
    public int getMatchingPatientCount() {
        int inCount = -1;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            List<WebElement> lstCountButton = driver.findElements(By.xpath(btnCheckCount));
            if (!lstCountButton.isEmpty() && lstCountButton.get(0).isDisplayed()) {
                jsClick(lstCountButton.get(0));
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
            }
            WebElement elmntCount = waitForElement(By.xpath(txtMatchingCount), 20);
            jsScrollIntoView(elmntCount);
            String strText = elmntCount.getText() + " " + elmntCount.findElement(By.xpath("./..")).getText();
            Matcher matcher = Pattern.compile("(\\d+)").matcher(strText);
            if (matcher.find()) {
                inCount = Integer.parseInt(matcher.group(1));
            }
            System.out.println("Group Message matching patient count text >>> " + strText + " count >>> " + inCount);
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to read the Group Message matching patient count >>> :: ");
            e.printStackTrace();
        }
        return inCount;
    }

    /** Attaches a file from config/images to the Group Message. */
    public boolean attachFile(String strFileName) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(btnAttachFiles);
            waitForElementClickable(btnAttachFiles);
            jsClick(btnAttachFiles);
            btnUploadFile.sendKeys(strUploadFolder + strFileName.trim());
            if (isElementDisplayed(btnAttachDone, 10)) {
                jsClick(btnAttachDone);
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = waitForElementToAppear(driver, By.xpath("//*[contains(normalize-space(.),'" + strFileName.trim() + "')]"), 20);
        } catch (Exception e) {
            System.out.println("Failed to attach the file to the Group Message >>> :: " + strFileName);
            e.printStackTrace();
        }
        return blResult;
    }

    /** Clicks Send Message and verifies the sent successfully toaster. */
    public boolean sendAndVerifySent() {
        boolean blResult = false;
        try {
            jsScrollIntoView(btnSendMessage);
            waitForElementClickable(btnSendMessage);
            jsClick(btnSendMessage);
            blResult = waitForElementToAppear(driver, By.xpath(txtSentSuccessfully), 30);
            takeScreenshot(driver);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        } catch (Exception e) {
            System.out.println("Failed to send the Group Message >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Opens the Sent tab and verifies the subject row is listed. */
    public boolean openSentTabAndFindSubject(String strSubject) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSent = waitForElement(By.xpath(tabSent), 20);
            jsClick(elmntSent);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = waitForElementToAppear(driver, By.xpath(rowBySubject.replace("<<REPLACEMENT>>", strSubject)), 30);
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to find the sent Group Message >>> :: " + strSubject);
            e.printStackTrace();
        }
        return blResult;
    }

    /** Opens More Info of the subject row and returns the recipient read count (-1 when not found). */
    public int openMoreInfoAndGetReadCount(String strSubject) {
        int inCount = -1;
        try {
            WebElement elmntRow = waitForElement(By.xpath(rowBySubject.replace("<<REPLACEMENT>>", strSubject)), 20);
            List<WebElement> lstMoreInfo = elmntRow.findElements(By.xpath(".//*[contains(translate(@mattooltip,'MOREINF','moreinf'),'more info')"
                    + " or contains(translate(normalize-space(.),'MOREINF','moreinf'),'more info') or contains(@class,'info')]"));
            if (!lstMoreInfo.isEmpty()) {
                jsClick(lstMoreInfo.get(lstMoreInfo.size() - 1));
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
            }
            List<WebElement> lstRead = driver.findElements(By.xpath(txtReadCount));
            for (WebElement elmntRead : lstRead) {
                if (!elmntRead.isDisplayed()) {
                    continue;
                }
                String strText = elmntRead.getText() + " " + elmntRead.findElement(By.xpath("./..")).getText();
                Matcher matcher = Pattern.compile("(\\d+)").matcher(strText);
                if (matcher.find()) {
                    inCount = Integer.parseInt(matcher.group(1));
                    System.out.println("Group Message read count text >>> " + strText + " count >>> " + inCount);
                    break;
                }
            }
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to read the Group Message recipient read count >>> :: ");
            e.printStackTrace();
        }
        return inCount;
    }

    /** Opens the sent message subject. */
    public boolean openSentSubject(String strSubject) {
        boolean blResult = false;
        try {
            closeDialogIfOpen();
            WebElement elmntRow = waitForElement(By.xpath(rowBySubject.replace("<<REPLACEMENT>>", strSubject)), 20);
            WebElement elmntSubject = elmntRow.findElement(By.xpath(".//*[contains(normalize-space(text()),'" + strSubject + "')]"));
            jsClick(elmntSubject);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = waitForElementToAppear(driver, By.xpath("//*[contains(normalize-space(text()),'" + strSubject + "')]"), 20);
        } catch (Exception e) {
            System.out.println("Failed to open the sent Group Message subject >>> :: " + strSubject);
            e.printStackTrace();
        }
        return blResult;
    }

    /** Downloads the attachment of the opened message and verifies a new file lands in the download folder. */
    public boolean downloadAttachmentAndVerify() {
        boolean blResult = false;
        try {
            long lnStart = System.currentTimeMillis();
            WebElement elmntAttachment = waitForElement(By.xpath(lnkAttachment), 20);
            jsScrollIntoView(elmntAttachment);
            jsClick(elmntAttachment);
            blResult = waitForNewDownloadedFile(lnStart, 30);
        } catch (Exception e) {
            System.out.println("Failed to download the Group Message attachment >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Clicks Next then Previous in the opened message view. */
    public boolean clickNextAndPrevious() {
        boolean blResult = false;
        try {
            WebElement elmntNext = waitForElement(By.xpath(btnNext), 20);
            jsClick(elmntNext);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntPrevious = waitForElement(By.xpath(btnPrevious), 20);
            jsClick(elmntPrevious);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to use Next / Previous on the Group Message >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    private void closeDialogIfOpen() {
        List<WebElement> lstClose = driver.findElements(By.xpath("//mat-dialog-container//*[self::button or self::mat-icon][normalize-space(.)='close' or normalize-space(.)='Close' or normalize-space(.)='OK']"));
        if (!lstClose.isEmpty() && lstClose.get(0).isDisplayed()) {
            jsClick(lstClose.get(0));
            waitForSeconds(1);
        }
    }

    private boolean waitForNewDownloadedFile(long lnStart, int inSeconds) {
        File folder = new File(strDownloadFolder);
        for (int i = 0; i < inSeconds; i++) {
            File[] files = folder.listFiles();
            if (files != null) {
                for (File file : files) {
                    String strName = file.getName().toLowerCase();
                    if (file.lastModified() >= lnStart && file.length() > 0
                            && !strName.endsWith(".crdownload") && !strName.endsWith(".tmp")) {
                        System.out.println("Downloaded file >>> " + file.getAbsolutePath());
                        return true;
                    }
                }
            }
            waitForSeconds(1);
        }
        return false;
    }
}
