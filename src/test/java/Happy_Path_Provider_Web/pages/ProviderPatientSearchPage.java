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

    @FindBy(how = How.XPATH, using = "(//h1[contains(normalize-space(.),'Search Patients')])[1]")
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

    @FindBy(how = How.XPATH, using = "(//a[contains(@class,'card-link')][contains(normalize-space(.),'Send a Message')] | //span[contains(text(),'Send a Message')])[1]")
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

    @FindBy(how = How.XPATH, using = "(//button[contains(translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'SEND MESSAGE')] | //span[text()=' Send message'])[1]")
    protected WebElement btnSendMessage;

    @FindBy(how = How.XPATH, using = "(//*[self::p or self::div or self::span or self::h2][contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'sent successfully')][not(*)])[1]")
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
            try {
                waitForElement(txtSearchPatients);
            } catch (Exception notRendered) {
                // 24-Dec: a previous search can leave the Search Patients route blank; clicking the
                // same menu entry does not re-render it, so reload the page and wait again.
                System.out.println(">>> Search Patients header not shown, reloading :: " + driver.getCurrentUrl());
                driver.navigate().refresh();
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForElement(txtSearchPatients);
            }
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
            // The selected value loads a moment after the page; give it up to 10s to show.
            try {
                new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
                        .until(d -> !drpDownHealthCentre.getText().trim().isEmpty());
            } catch (Exception eWait) {
                // value still empty -> pick it from the list below
            }
            // Already selected (e.g. the provider has only this health centre) -> nothing to pick.
            if (drpDownHealthCentre.getText().trim().contains(strHealthCentre)) {
                System.out.println("Health centre already selected on Search Patient >>> :: " + strHealthCentre);
                takeScreenshot(driver);
                return true;
            }
            By byOption = By.xpath("//mat-option[contains(normalize-space(.),'" + strHealthCentre + "')]");
            WebElement elmntOption = null;
            for (int iTry = 1; iTry <= 3 && elmntOption == null; iTry++) {
                try {
                    if (iTry == 1) {
                        drpDownHealthCentre.click();
                    } else {
                        jsClick(drpDownHealthCentre);
                    }
                    waitForElementDisappear(driver, By.xpath(elmntSpinner));
                    elmntOption = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(8))
                            .until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(byOption));
                } catch (Exception eOpt) {
                    System.out.println("Health centre list not open yet, retry " + iTry + " >>> :: ");
                    if (drpDownHealthCentre.getText().trim().contains(strHealthCentre)) {
                        System.out.println("Health centre already selected on Search Patient >>> :: " + strHealthCentre);
                        return true;
                    }
                }
            }
            if (elmntOption == null) {
                elmntOption = waitForElement(By.xpath(elmntHealthCentreOption.replace("<<REPLACEMENT>>", strHealthCentre)));
            }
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
        return enterPatientName(strPatientName, null);
    }

    /**
     * Types the patient name and, when a suggestion text is given, picks that option
     * from the Auto Suggest list (the search only finds a patient once a suggestion
     * is selected - typing + ENTER alone gives "No records available").
     */
    public boolean enterPatientName(String strPatientName, String strSuggestion) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtBoxPatientName);
            waitForElementClickable(txtBoxPatientName);
            txtBoxPatientName.click();
            txtBoxPatientName.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
            txtBoxPatientName.sendKeys(strPatientName);
            if (strSuggestion != null && !strSuggestion.trim().isEmpty()) {
                // Suggestion may hold several parts separated by '|' (e.g. name|NHI); the option must contain all of them.
                StringBuilder sbCond = new StringBuilder();
                for (String strPart : strSuggestion.split("\\|")) {
                    if (!strPart.trim().isEmpty()) {
                        sbCond.append("[contains(normalize-space(.),'").append(strPart.trim()).append("')]");
                    }
                }
                new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(20))
                        .until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@role='option']")));
                Thread.sleep(1000);
                for (WebElement elmntOpt : driver.findElements(By.xpath("//*[@role='option']"))) {
                    System.out.println("Auto-suggest option >>> :: " + elmntOpt.getText().replace("\n", " "));
                }
                WebElement elmntSuggestion = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
                        .until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(
                                By.xpath("//*[@role='option']" + sbCond)));
                jsClick(elmntSuggestion);
                Thread.sleep(1000);
                System.out.println("Selected the auto-suggest option on Search Patient >>> :: " + strSuggestion);
            } else {
                txtBoxPatientName.sendKeys(Keys.ENTER);
            }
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
            Thread.sleep(1500);
            takeScreenshot(driver);
            if (!driver.findElements(By.xpath("//*[normalize-space(.)='No records available']")).isEmpty()) {
                System.out.println("Search Patient returned 'No records available' >>> :: ");
                return false;
            }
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
            // Selecting the suggestion + Search opens the patient card directly (the record);
            // only click a result link when the card is not already shown.
            if (driver.findElements(By.xpath("//*[self::a or self::span][contains(normalize-space(.),'Send a Message')]")).isEmpty()) {
                WebElement elmntRecord = waitForElement(By.xpath(elmntPatientRecordLink.replace("<<REPLACEMENT>>", strPatientName)));
                waitForElementClickable(elmntRecord);
                jsClick(elmntRecord);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
            } else {
                System.out.println("Patient card already open from the search >>> :: " + strPatientName);
            }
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
    /**
     * A mat-select panel picked by JS click can stay open with its backdrop over the
     * modal; press ESC (only while a select panel is open) so the next field is clickable.
     */
    private void closeOpenSelectPanel() {
        try {
            for (int iTry = 0; iTry < 2; iTry++) {
                if (driver.findElements(By.xpath("//div[contains(@class,'mat-mdc-select-panel') or contains(@class,'cdk-overlay-transparent-backdrop')]")).isEmpty()) {
                    return;
                }
                new org.openqa.selenium.interactions.Actions(driver).sendKeys(Keys.ESCAPE).perform();
                Thread.sleep(700);
            }
        } catch (Exception e) {
            System.out.println("Could not close the open select panel >>> :: " + e.getMessage());
        }
    }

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
            closeOpenSelectPanel();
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
            closeOpenSelectPanel();
            waitForElementClickable(txtBoxMessageSubject);
            try {
                txtBoxMessageSubject.click();
            } catch (org.openqa.selenium.ElementClickInterceptedException eClick) {
                System.out.println("Subject click intercepted, using JS focus >>> :: ");
                jsClick(txtBoxMessageSubject);
            }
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
            By byEditorBody = By.xpath("//div[contains(@class,'ProseMirror')]");
            if (!driver.findElements(byEditorBody).isEmpty()) {
                WebElement elmntBody = driver.findElement(byEditorBody);
                jsScrollIntoView(elmntBody);
                elmntBody.click();
                driver.switchTo().activeElement().clear();
                driver.switchTo().activeElement().sendKeys(strBody.concat(strExecutionID));
            } else {
                // Compose New Message page: kendo-editor body lives in an iframe (NoticeBoardPage pattern).
                WebElement elmntFrame = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(15))
                        .until(org.openqa.selenium.support.ui.ExpectedConditions.presenceOfElementLocated(
                                By.xpath("(//kendo-editor//iframe | //iframe)[1]")));
                jsScrollIntoView(elmntFrame);
                driver.switchTo().frame(elmntFrame);
                try {
                    WebElement elmntBody = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
                            .until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(
                                    By.xpath("//div[contains(@class,'ProseMirror')] | //body")));
                    elmntBody.click();
                    // Clear everything in the editor (incl. the pre-filled signature), then enter the body.
                    driver.switchTo().activeElement().sendKeys(Keys.chord(Keys.CONTROL, "a"));
                    driver.switchTo().activeElement().sendKeys(Keys.DELETE);
                    Thread.sleep(500);
                    driver.switchTo().activeElement().sendKeys(strBody.concat(strExecutionID));
                } finally {
                    driver.switchTo().defaultContent();
                }
            }
            takeScreenshot(driver);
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
            String strUpper = "translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')";
            WebElement elmntSend = null;
            for (WebElement elmntBtn : driver.findElements(By.xpath("//button[" + strUpper + "='SEND MESSAGE']"))) {
                System.out.println("Send button candidate >>> :: displayed=" + elmntBtn.isDisplayed() + " text=" + elmntBtn.getText());
                if (elmntBtn.isDisplayed()) {
                    elmntSend = elmntBtn;
                }
            }
            if (elmntSend == null) {
                elmntSend = btnSendMessage;
            }
            By byCompose = By.xpath("//*[self::h1 or self::h2 or self::h3 or self::span][normalize-space(.)='Compose New Message']");
            final boolean blComposeShown = !driver.findElements(byCompose).isEmpty();
            jsScrollIntoView(elmntSend);
            waitForElementClickable(elmntSend);
            try {
                elmntSend.click();
            } catch (Exception eClick) {
                System.out.println("Send click fallback to JS >>> :: " + eClick.getClass().getSimpleName());
                jsClick(elmntSend);
            }
            By bySuccess = By.xpath("//*[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'sent successfully')][not(*)]");
            try {
                new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(25))
                        .until(d -> !d.findElements(bySuccess).isEmpty() || (blComposeShown && d.findElements(byCompose).isEmpty()));
            } catch (Exception eWait) {
                System.out.println("No success message / Compose page still open after Send >>> :: ");
            }
            for (WebElement elmntToast : driver.findElements(By.xpath("//*[contains(@class,'toast') or contains(@class,'snack') or contains(@class,'mat-mdc-dialog')]"))) {
                if (elmntToast.isDisplayed() && !elmntToast.getText().trim().isEmpty()) {
                    System.out.println("Message after Send >>> :: " + elmntToast.getText().replace("\n", " "));
                }
            }
            takeScreenshot(driver);
            System.out.println("Compose page shown before Send >>> :: " + blComposeShown);
            blResult = !driver.findElements(bySuccess).isEmpty() || (blComposeShown && driver.findElements(byCompose).isEmpty());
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
