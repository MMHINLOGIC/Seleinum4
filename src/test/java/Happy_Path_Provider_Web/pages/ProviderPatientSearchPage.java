package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import cap.helpers.Constants;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import java.io.File;

import static cap.utilities.SharedDriver.strExecutionID;

/**
 * PP-PAT-06.20 (batch pat06) — provider-portal "Search Patient -> open patient record ->
 * Send a Message" flow. The Search Patients surface had no page in the
 * Happy_Path_Provider_Web suite (it only existed in Sanity_Patient_Web.ProfilesPage,
 * a different glue package/container), so this page owns the flow for this suite.
 * Locators are convention-based, mirroring the verified conventions of
 * Sanity_Patient_Web/pages/ProfilesPage (Search Patients navigation, health-centre
 * combobox, search-order label radio, kendo patient-name input, Search button,
 * results header) and Happy_Path_Patient_Web_and_MR/pages/MessagesPage +
 * Happy_Path_Provider_Web/pages/ProviderMessagesPage (Angular Material mat-select
 * formcontrolname dropdowns, option span index-1/2 matching, ProseMirror body,
 * 'Attach Files' + input[@type='file'] upload with 'Attach ' confirmation,
 * ' Send message' button, 'Message sent successfully' popup, spinner waits).
 * They are pending live certification (see docs/migration/batches/pat06/REPORT.md).
 */
public class ProviderPatientSearchPage extends BasePage {

    public ProviderPatientSearchPage(WebDriver driver) {
        super(driver);
    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    // ---------- Search Patients navigation (mirrors ProfilesPage) ----------

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Search Patients')]")
    protected WebElement elmntSearchPatients;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Search Patients')]")
    protected WebElement txtSearchPatients;

    // ---------- Search Patients form (mirrors ProfilesPage) ----------

    @FindBy(how = How.XPATH, using = "//mat-select[@role='combobox']")
    protected WebElement drpDownHealthCentre;

    protected String elmntHealthCentreOption = new StringBuilder()
            .append("(//span[contains(text(),'")
            .append("<<REPLACEMENT>>")
            .append("')])[2]")
            .toString();

    protected String elmntSearchOrderLabel = new StringBuilder()
            .append("//label[contains(text(),'")
            .append("<<REPLACEMENT>>")
            .append("')]")
            .toString();

    @FindBy(how = How.XPATH, using = "//input[@class='k-input-inner']")
    protected WebElement txtBoxPatientName;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),' Search ')]")
    protected WebElement btnSearchForPatient;

    @FindBy(how = How.XPATH, using = "//h3[contains(text(),' Back to search ')]")
    protected WebElement txtSearchResults;

    // ---------- Patient record (convention-based; certify live) ----------

    protected String elmntPatientRecordLink = new StringBuilder()
            .append("//a[contains(text(),'")
            .append("<<REPLACEMENT>>")
            .append("')]")
            .toString();

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Send a Message')]")
    protected WebElement btnSendMessageOnRecord;

    // ---------- Send a Message modal (mirrors MessagesPage compose conventions) ----------

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='location']")
    protected WebElement drpDownMessageLocation;

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='serviceName']")
    protected WebElement drpDownMessageServiceName;

    protected String elmntMessageOption = new StringBuilder()
            .append("(//span[contains(text(),'")
            .append("<<REPLACEMENT>>")
            .append("')])[1]")
            .toString();

    @FindBy(how = How.XPATH, using = "//input[contains(@formcontrolname,'subject')]")
    protected WebElement txtBoxMessageSubject;

    @FindBy(how = How.XPATH, using = "//div[@class='ProseMirror']")
    protected WebElement txtBoxMessageBody;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Attach Files')]")
    protected WebElement btnAttachFiles;

    protected String strFilePath = new StringBuilder()
            .append(System.getProperty("user.dir"))
            .append(File.separator)
            .append(Constants.CONFIG_FOLDER)
            .append(File.separator)
            .append(Constants.IMAGES_FOLDER)
            .append(File.separator)
            .append("<<FILENAME>>")
            .toString();

    @FindBy(how = How.XPATH, using = "//input[@type='file']")
    protected WebElement btnUploadFile;

    @FindBy(how = How.XPATH, using = "//span[text()='Attach ']")
    protected WebElement btnAttachDone;

    @FindBy(how = How.XPATH, using = "(//span[text()=' Send message'])[1]")
    protected WebElement btnSendMessage;

    @FindBy(how = How.XPATH, using = "//p[contains(text(),'Message sent successfully')]")
    protected WebElement txtMessageSentSuccessfully;

    // ---------- Provider Inbox navigation (mirrors ProviderMessagesPage) ----------

    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'Inbox')])[1]")
    protected WebElement elmntInbox;

    @FindBy(how = How.XPATH, using = "(//h1[text()='Inbox'])[1]")
    protected WebElement txtInboxPage;

    /**
     * Navigates from the provider portal to the Search Patients page
     * (mirrors ProfilesPage.navigateToSearchPatient).
     */
    public boolean navigateToSearchPatient() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntSearchPatients);
            waitForElement(elmntSearchPatients);
            waitForElementClickable(elmntSearchPatients);
            jsClick(elmntSearchPatients);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtSearchPatients);
            takeScreenshot(driver);
            blResult = verifyElement(txtSearchPatients);
            System.out.println("Successfully navigated to the Search Patient >>> :: ");
        } catch (Exception e) {
            System.out.println("Failed to navigate to the Search Patient >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Selects the health centre combobox on the Search Patients page
     * (mirrors ProfilesPage.selectHealthCenter).
     */
    public boolean selectHealthCentre(String strHealthCentre) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(drpDownHealthCentre);
            waitForElementClickable(drpDownHealthCentre);
            jsClick(drpDownHealthCentre);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntOption = waitForElement(By.xpath(elmntHealthCentreOption.replace("<<REPLACEMENT>>", strHealthCentre)));
            jsClick(elmntOption);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
            System.out.println("Successfully selected the health centre on Search Patient >>> :: ");
        } catch (Exception e) {
            System.out.println("Failed to select the health centre on Search Patient >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Selects the search-order option (e.g. 'First Name Last Name') on the
     * Search Patients page (mirrors ProfilesPage.SearchOrder).
     */
    public boolean selectSearchOrder(String strSearchOrder) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement rdoBtnSearchOrder = waitForElement(By.xpath(elmntSearchOrderLabel.replace("<<REPLACEMENT>>", strSearchOrder)));
            waitForElementClickable(rdoBtnSearchOrder);
            jsClick(rdoBtnSearchOrder);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
            System.out.println("Successfully selected the search order on Search Patient >>> :: ");
        } catch (Exception e) {
            System.out.println("Failed to select the search order on Search Patient >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Enters the patient name to search (mirrors ProfilesPage.enterPatientName).
     */
    public boolean enterPatientName(String strPatientName) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtBoxPatientName);
            waitForElementClickable(txtBoxPatientName);
            txtBoxPatientName.click();
            txtBoxPatientName.clear();
            txtBoxPatientName.sendKeys(strPatientName);
            txtBoxPatientName.sendKeys(Keys.ENTER);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
            System.out.println("Successfully entered the patient name on Search Patient >>> :: ");
        } catch (Exception e) {
            System.out.println("Failed to enter the patient name on Search Patient >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Clicks the Search button and verifies the results view
     * (mirrors ProfilesPage.clickSearchButton).
     */
    public boolean clickSearchButtonAndVerifyResults() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(btnSearchForPatient);
            waitForElementClickable(btnSearchForPatient);
            jsClick(btnSearchForPatient);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtSearchResults);
            takeScreenshot(driver);
            blResult = verifyElement(txtSearchResults);
            System.out.println("Successfully verified the Search Patient results >>> :: ");
        } catch (Exception e) {
            System.out.println("Failed to verify the Search Patient results >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Opens the patient record from the search results and verifies the record view
     * is open by asserting the record's 'Send a Message' action is displayed
     * (source precondition of PP-PAT-06.20: 'Patient record open').
     */
    public boolean openPatientRecord(String strPatientName) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntRecord = waitForElement(By.xpath(elmntPatientRecordLink.replace("<<REPLACEMENT>>", strPatientName)));
            waitForElementClickable(elmntRecord);
            jsClick(elmntRecord);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(btnSendMessageOnRecord);
            takeScreenshot(driver);
            blResult = verifyElement(btnSendMessageOnRecord);
            System.out.println("Successfully opened the Patient record >>> :: ");
        } catch (Exception e) {
            System.out.println("Failed to open the Patient record >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Clicks 'Send a Message' on the patient record and verifies the message
     * modal opened (its Location dropdown displayed).
     */
    public boolean clickSendMessageOnRecord() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(btnSendMessageOnRecord);
            waitForElementClickable(btnSendMessageOnRecord);
            jsClick(btnSendMessageOnRecord);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(drpDownMessageLocation);
            takeScreenshot(driver);
            blResult = verifyElement(drpDownMessageLocation);
            System.out.println("Successfully opened the Send a Message modal >>> :: ");
        } catch (Exception e) {
            System.out.println("Failed to open the Send a Message modal >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Selects the Location on the Send a Message modal (mirrors the verified
     * MessagesPage location mat-select + option span conventions).
     */
    public boolean selectMessageLocation(String strLocation) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementClickable(drpDownMessageLocation);
            jsClick(drpDownMessageLocation);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntOption = waitForElement(By.xpath(elmntMessageOption.replace("<<REPLACEMENT>>", strLocation)));
            jsClick(elmntOption);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
            System.out.println("Successfully selected the Location on the Send a Message modal >>> :: ");
        } catch (Exception e) {
            System.out.println("Failed to select the Location on the Send a Message modal >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Selects the Service Name on the Send a Message modal (mirrors the verified
     * MessagesPage serviceName mat-select + option span conventions).
     */
    public boolean selectMessageServiceName(String strServiceName) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementClickable(drpDownMessageServiceName);
            jsClick(drpDownMessageServiceName);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntOption = waitForElement(By.xpath(elmntMessageOption.replace("<<REPLACEMENT>>", strServiceName)));
            jsClick(elmntOption);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
            System.out.println("Successfully selected the Service Name on the Send a Message modal >>> :: ");
        } catch (Exception e) {
            System.out.println("Failed to select the Service Name on the Send a Message modal >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Enters the Subject on the Send a Message modal. The execution ID is appended
     * (verified MessagesPage.enterSubjectDoctor convention) so the same key value
     * matches the Sent-items and patient-Inbox verification bindings, which append
     * the same execution ID on their side.
     */
    public boolean enterMessageSubject(String strSubject) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtBoxMessageSubject);
            waitForElementClickable(txtBoxMessageSubject);
            txtBoxMessageSubject.click();
            txtBoxMessageSubject.clear();
            txtBoxMessageSubject.sendKeys(strSubject.concat(strExecutionID));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
            System.out.println("Successfully entered the Subject on the Send a Message modal >>> :: ");
        } catch (Exception e) {
            System.out.println("Failed to enter the Subject on the Send a Message modal >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Enters the Body on the Send a Message modal (mirrors the verified
     * MessagesPage.enterBodyMessage ProseMirror conventions; the execution ID is
     * appended to keep the body unique per run, same as enterBodyMessage).
     */
    public boolean enterMessageBody(String strBody) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtBoxMessageBody);
            jsScrollIntoView(txtBoxMessageBody);
            txtBoxMessageBody.click();
            driver.switchTo().activeElement().clear();
            driver.switchTo().activeElement().sendKeys(strBody.concat(strExecutionID));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
            System.out.println("Successfully entered the Body on the Send a Message modal >>> :: ");
        } catch (Exception e) {
            System.out.println("Failed to enter the Body on the Send a Message modal >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Attaches a file on the Send a Message modal (mirrors the verified
     * MessagesPage.attachTheFile conventions: 'Attach Files' button, hidden
     * input[@type='file'] sendKeys with the config/images path, 'Attach '
     * confirmation).
     */
    public boolean attachMessageFile(String strFileName) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(btnAttachFiles);
            waitForElementClickable(btnAttachFiles);
            jsClick(btnAttachFiles);
            String strUploadFilePath = strFilePath.replace("<<FILENAME>>", strFileName);
            System.out.println("Upload file path >>> :: " + strUploadFilePath);
            btnUploadFile.sendKeys(strUploadFilePath);
            waitForElement(btnAttachDone);
            jsClick(btnAttachDone);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
            System.out.println("Successfully attached the file on the Send a Message modal >>> :: ");
        } catch (Exception e) {
            System.out.println("Failed to attach the file on the Send a Message modal >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Clicks the Send Message button on the modal and asserts the
     * 'Message sent successfully' popup (mirrors the verified
     * ProviderMessagesPage.clickSendMessageAndNavigateToHomePage /
     * verifySentSuccessfully conventions).
     */
    public boolean clickSendMessageAndVerifySentSuccessfully() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(btnSendMessage);
            waitForElementClickable(btnSendMessage);
            jsClick(btnSendMessage);
            waitForElement(txtMessageSentSuccessfully);
            takeScreenshot(driver);
            blResult = verifyElement(txtMessageSentSuccessfully);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            System.out.println("Successfully sent the message from the patient record >>> :: ");
        } catch (Exception e) {
            System.out.println("Failed to send the message from the patient record >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Navigates from the patient record to the provider Inbox
     * (mirrors the verified ProviderMessagesPage elmntInboxDoctor/txtInboxPage
     * conventions), from where the reused Sent-items verification binding
     * continues.
     */
    public boolean navigateToProviderInboxFromRecord() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntInbox);
            waitForElementClickable(elmntInbox);
            jsClick(elmntInbox);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtInboxPage);
            blResult = verifyElement(txtInboxPage);
            System.out.println("Successfully navigated to the Provider Inbox >>> :: ");
        } catch (Exception e) {
            System.out.println("Failed to navigate to the Provider Inbox >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }
}
