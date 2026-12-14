package Happy_Path_Patient_Web.pages;

import cap.common.BasePage;
import cap.helpers.Constants;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import java.util.List;

/**
 * Patient secure messaging: Inbox, Compose, Draft, Sent, Archive and Reply (checklist HP-MSG-01 to HP-MSG-08).
 * The Messages pages are opened from the left menu "Inbox" text link (not "Inbox_hybrid"),
 * then the folder tabs at the top of the page are used.
 * Button labels are matched case-insensitively because the UI upper-cases them with CSS.
 */
public class Patient_Messages extends BasePage {

    public Patient_Messages(WebDriver driver) {
        super(driver);
    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    protected static final String UPPER = "translate(normalize-space(),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')";

    /* ---------- Left menu and folder tabs ---------- */
    protected String elmntMenuMessages = "//a[contains(@class,'menu-header')][contains(normalize-space(),'Messages')]";

    protected String elmntMenuDashboard = "//span[contains(text(),'Dashboard')]";

    protected String elmntMenuInbox = elmntMenuMessages + "/following::a[contains(@class,'test-anchor')][normalize-space()='Inbox'][1]";

    protected String elmntFolderTab = "//a[contains(@class,'mat-mdc-tab-link')][contains(@href,'/navigate-routes/<<REPLACEMENT>>')]";

    protected String strFolderPath = "navigate-routes/<<REPLACEMENT>>";

    /* ---------- Message list ---------- */
    protected String elmntMessageCards = "//mat-card-content[.//p[contains(@class,'date-time')]]";

    protected String elmntMessageCardBySubject = "(" + elmntMessageCards + "[.//*[contains(normalize-space(text()),'<<REPLACEMENT>>')]])[1]";

    protected String elmntRecipientReadStatus = elmntMessageCardBySubject + "//div[@mattooltip='Recipient Read Status']";

    protected String elmntMoveToArchive = "//*[self::button or self::a or self::span][contains(" + UPPER + ",'MOVE TO ARCHIVE')][not(*[contains(" + UPPER + ",'MOVE TO ARCHIVE')])]";

    protected String elmntDeleteAllButtons = "//button[contains(" + UPPER + ",'DELETE ALL')]";

    protected String elmntConfirmButtons = "//mat-dialog-container//button | //kendo-dialog//button";

    protected String elmntEmptyFolderText = "//*[contains(normalize-space(text()),'No records') or contains(normalize-space(text()),'No messages') or contains(normalize-space(text()),'no messages') or contains(normalize-space(text()),'Select an item to read')]";

    /* ---------- Reading pane ---------- */
    protected String elmntReadingPaneBody = "//div[contains(@class,'subject-email-content')]";

    protected String elmntAttachmentLink = "//a[contains(@class,'download-file')][normalize-space()='<<REPLACEMENT>>']";

    protected String elmntFileDownloadedToast = "//p[contains(text(),'File downloaded successfully')]";

    protected String elmntReplyButton = "//button[contains(" + UPPER + ",'REPLY')][not(contains(" + UPPER + ",'SEND'))]";

    /* ---------- Compose ---------- */
    @FindBy(how = How.XPATH, using = "//button[contains(normalize-space(),'COMPOSE MESSAGE') or contains(normalize-space(),'Compose Message')]")
    protected WebElement btnComposeMessage;

    protected String elmntComposeSelect = "//mat-select[@formcontrolname='<<REPLACEMENT>>']";

    protected String elmntSelectOption = "//mat-option[normalize-space()='<<REPLACEMENT>>']";

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='subject']")
    protected WebElement txtSubject;

    protected String elmntMessageBodyEditor = "//kendo-editor[@formcontrolname='message']//div[contains(@class,'ProseMirror')]";

    @FindBy(how = How.XPATH, using = "//button[contains(translate(normalize-space(),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'ATTACH FILES')]")
    protected WebElement btnAttachFiles;

    protected String elmntFileInput = "//input[@type='file']";

    protected String elmntAttachConfirm = "//mat-dialog-container//button[contains(" + UPPER + ",'ATTACH')] | //span[normalize-space()='Attach']/ancestor::button";

    protected String elmntAttachedFile = "//*[contains(normalize-space(text()),'<<REPLACEMENT>>')]";

    protected String elmntTermsCheckbox = "//mat-checkbox[@formcontrolname='termsconditions']";

    protected String elmntTermsDialog = "//kendo-dialog[.//*[contains(normalize-space(),'Terms & Conditions')]] | //mat-dialog-container[.//*[contains(normalize-space(),'Terms & Conditions')]]";

    protected String elmntTermsAgree = "//button[contains(" + UPPER + ",'I AGREE')]";

    protected String elmntSendMessageButton = "//button[contains(" + UPPER + ",'SEND MESSAGE')]";

    protected String elmntSaveAsDraftButton = "//button[contains(" + UPPER + ",'SAVE AS DRAFT')]";

    protected String elmntDraftOkButton = "//button[translate(normalize-space(),'ok','OK')='OK']";

    protected String elmntToastMessage = "//p[contains(text(),'<<REPLACEMENT>>')]";

    /* ---------- Out of office ---------- */
    protected String elmntOutOfOfficeNotice = "//*[contains(translate(text(),'OFIC','ofic'),'out of office') or contains(translate(text(),'OFIC','ofic'),'out-of-office')]";

    protected String elmntDialogCloseButtons = "//mat-dialog-container//button | //kendo-dialog//button | //kendo-dialog//*[contains(@class,'k-dialog-titlebar-action')]";

    protected String strDownloadFolder = System.getProperty("user.dir") + File.separator + "config" + File.separator + "Downloads";

    protected String strFilePath = System.getProperty("user.dir") + File.separator + Constants.CONFIG_FOLDER + File.separator
            + Constants.IMAGES_FOLDER + File.separator + "<<FILENAME>>";

    /** Opens Messages > Inbox from the left menu (the "Inbox" text link, not "Inbox_hybrid"). */
    public boolean navigateToInbox() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        // LIVE-OBSERVED (12/12/26 run): when the scenario starts on a Messages/Compose page the Messages menu is
        // collapsed and one header click did not open it (it toggles). Retry the toggle, then reset via Dashboard.
        if (!isMenuInboxShown(0)) {
            for (int inTry = 0; inTry < 2 && !isMenuInboxShown(0); inTry++) {
                jsClick(waitForElement(By.xpath(elmntMenuMessages)));
                isMenuInboxShown(5);
            }
            if (!isMenuInboxShown(0)) {
                jsClick(waitForElement(By.xpath(elmntMenuDashboard)));
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                jsClick(waitForElement(By.xpath(elmntMenuMessages)));
                waitForElement(By.xpath(elmntMenuInbox));
            }
        }
        jsClick(driver.findElement(By.xpath(elmntMenuInbox)));
        return waitForFolder("Inbox");
    }

    private boolean isMenuInboxShown(int inSeconds) {
        if (inSeconds > 0) {
            return waitForElementToAppear(driver, By.xpath(elmntMenuInbox), inSeconds);
        }
        List<WebElement> lst = driver.findElements(By.xpath(elmntMenuInbox));
        return !lst.isEmpty() && lst.get(0).isDisplayed();
    }

    /** Opens a Messages folder tab: Inbox, Drafts, Sent, Archive or Groups. */
    public boolean openFolder(String strFolderRoute) {
        jsClick(waitForElement(By.xpath(elmntFolderTab.replace("<<REPLACEMENT>>", strFolderRoute))));
        return waitForFolder(strFolderRoute);
    }

    /** Opens the Compose screen from the Messages page. */
    public boolean openCompose() {
        jsClick(waitForElementClickable(btnComposeMessage));
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitLong().until(ExpectedConditions.visibilityOfElementLocated(By.xpath(elmntComposeSelect.replace("<<REPLACEMENT>>", "location"))));
        return driver.getCurrentUrl().contains("navigate-routes/Compose");
    }

    /** Returns true when Compose opens with the expected health centre and location already filled in. */
    public boolean verifyDefaultHealthCentreAndLocation(String strHealthCentre, String strLocation) {
        String strShownHealthCentre = getSelectText("healthCenter");
        String strShownLocation = getSelectText("location");
        System.out.println(">>> Compose defaults :: " + strShownHealthCentre + " / " + strShownLocation);
        return strShownHealthCentre.equals(strHealthCentre) && strShownLocation.equals(strLocation);
    }

    /** Selects the recipient: health centre, location, service, role and To. Empty values are skipped. */
    public boolean selectRecipient(String strHealthCentre, String strLocation, String strService, String strRole, String strTo) {
        selectOption("healthCenter", strHealthCentre);
        selectOption("location", strLocation);
        selectOption("serviceName", strService);
        selectOption("role", strRole);
        selectOption("toUser", strTo);
        return getSelectText("toUser").equals(strTo);
    }

    /** Enters the subject and the message body. */
    public boolean enterSubjectAndMessage(String strSubject, String strMessage) {
        // Selecting a service fills the subject with the service name; replace it.
        WebElement subject = waitForElementClickable(txtSubject);
        subject.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        subject.sendKeys(strSubject);
        WebElement body = waitForElement(By.xpath(elmntMessageBodyEditor));
        jsClick(body);
        body.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        body.sendKeys(strMessage);
        return subject.getAttribute("value").equals(strSubject) && body.getText().contains(strMessage);
    }

    /** Attaches a file from config/Images to the message. */
    public boolean attachFile(String strFileName) {
        jsClick(waitForElementClickable(btnAttachFiles));
        WebElement fileInput = waitLong().until(ExpectedConditions.presenceOfElementLocated(By.xpath(elmntFileInput)));
        fileInput.sendKeys(strFilePath.replace("<<FILENAME>>", strFileName));
        if (waitForElementToAppear(driver, By.xpath(elmntAttachConfirm))) {
            jsClick(driver.findElement(By.xpath(elmntAttachConfirm)));
        }
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return waitForElement(By.xpath(elmntAttachedFile.replace("<<REPLACEMENT>>", strFileName))).isDisplayed();
    }

    /** Ticks the T&Cs, checks the Information popup text and clicks I AGREE. */
    public boolean acceptTermsAndConditions() {
        WebElement checkbox = waitForElement(By.xpath(elmntTermsCheckbox));
        jsScrollIntoView(checkbox);
        jsClick(checkbox.findElement(By.tagName("input")));
        WebElement dialog = waitForElement(By.xpath(elmntTermsDialog));
        String strInformation = dialog.getText().trim();
        System.out.println(">>> Terms & Conditions popup :: " + strInformation.replace("\n", " | "));
        jsClick(waitForElementClickable(By.xpath(elmntTermsAgree)));
        waitForElementDisappear(driver, By.xpath(elmntTermsAgree));
        boolean blChecked = checkbox.findElement(By.tagName("input")).isSelected();
        return !strInformation.isEmpty() && blChecked;
    }

    /** Clicks Send Message. */
    public boolean clickSendMessage() {
        WebElement send = waitForElementClickable(By.xpath(elmntSendMessageButton));
        jsScrollIntoView(send);
        jsClick(send);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return true;
    }

    /** Returns true when the given confirmation message (toast) is shown. */
    public boolean verifyToastMessage(String strMessage) {
        // LIVE-OBSERVED (12/12/26 run): with an attachment the toast came after the default 10s wait.
        return waitForElement(By.xpath(elmntToastMessage.replace("<<REPLACEMENT>>", strMessage)), 60).isDisplayed();
    }

    /** Clicks Save as Draft and closes the confirmation. */
    public boolean saveAsDraft() {
        WebElement draft = waitForElementClickable(By.xpath(elmntSaveAsDraftButton));
        jsScrollIntoView(draft);
        jsClick(draft);
        if (waitForElementToAppear(driver, By.xpath(elmntDraftOkButton))) {
            jsClick(driver.findElement(By.xpath(elmntDraftOkButton)));
        }
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return true;
    }

    /** Returns true when a message with the subject is listed in the open folder. */
    public boolean verifyMessageListed(String strSubject) {
        return waitForElement(By.xpath(elmntMessageCardBySubject.replace("<<REPLACEMENT>>", strSubject)), 30).isDisplayed();
    }

    /** Returns true when the sent message shows the recipient read status icon. */
    public boolean verifyRecipientReadStatusShown(String strSubject) {
        return !driver.findElements(By.xpath(elmntRecipientReadStatus.replace("<<REPLACEMENT>>", strSubject))).isEmpty();
    }

    /** Clicks the visible Delete All button in Draft and confirms. */
    public boolean deleteAllDrafts() {
        WebElement deleteAll = wait.until(d -> d.findElements(By.xpath(elmntDeleteAllButtons)).stream()
                .filter(WebElement::isDisplayed).findFirst().orElse(null));
        jsClick(deleteAll);
        confirmDialogIfShown();
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return true;
    }

    /** Returns true when the open folder has no messages. */
    public boolean verifyFolderEmpty() {
        return waitLong().until(d -> d.findElements(By.xpath(elmntMessageCards)).isEmpty());
    }

    /** Opens the latest message whose subject contains the text and returns true when the reading pane shows it. */
    public boolean openMessage(String strSubject) {
        WebElement card = waitForElement(By.xpath(elmntMessageCardBySubject.replace("<<REPLACEMENT>>", strSubject)), 30);
        jsScrollIntoView(card);
        jsClick(card.findElement(By.xpath(".//mat-card-header")));
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return waitForElement(By.xpath(elmntReadingPaneBody)).isDisplayed();
    }

    /** Clicks the attachment in the reading pane and returns true when the file is downloaded. */
    public boolean downloadAttachment(String strFileName) {
        deleteDownloadedFiles();
        jsClick(waitForElementClickable(By.xpath(elmntAttachmentLink.replace("<<REPLACEMENT>>", strFileName))));
        boolean blToast = waitForElement(By.xpath(elmntFileDownloadedToast)).isDisplayed();
        boolean blFileSaved = waitLong().until(d -> {
            File[] files = new File(strDownloadFolder).listFiles();
            return files != null && files.length > 0;
        });
        deleteDownloadedFiles();
        return blToast && blFileSaved;
    }

    /** Returns true when the Reply button of the open message is disabled. */
    public boolean verifyReplyDisabled() {
        WebElement reply = waitForElement(By.xpath(elmntReplyButton));
        String strClass = String.valueOf(reply.getAttribute("class"));
        return reply.getAttribute("disabled") != null || strClass.contains("mat-mdc-button-disabled");
    }

    /** Clicks Reply on the open message. */
    public boolean clickReply() {
        jsClick(waitForElementClickable(By.xpath(elmntReplyButton)));
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return true;
    }

    /** Returns true when an out-of-office notice or warning pop-up is shown. */
    public boolean verifyOutOfOfficeNoticeShown() {
        return waitForElementToAppear(driver, By.xpath(elmntOutOfOfficeNotice));
    }

    /** Closes the out-of-office warning pop-up. */
    public boolean closeOutOfOfficeWarning() {
        List<WebElement> buttons = driver.findElements(By.xpath(elmntDialogCloseButtons));
        if (buttons.isEmpty()) {
            return false;
        }
        jsClick(buttons.get(buttons.size() - 1));
        waitForElementDisappear(driver, By.xpath("//mat-dialog-container | //kendo-dialog"));
        return true;
    }

    /** Returns true when the message body cannot be edited and Send Message is disabled. */
    public boolean verifyMessageCannotBeSent() {
        List<WebElement> editors = driver.findElements(By.xpath("//kendo-editor//div[contains(@class,'ProseMirror')]"));
        boolean blReadOnly = editors.stream().allMatch(e -> "false".equals(e.getAttribute("contenteditable")));
        WebElement send = waitForElement(By.xpath(elmntSendMessageButton));
        boolean blSendDisabled = send.getAttribute("disabled") != null || String.valueOf(send.getAttribute("class")).contains("disabled");
        System.out.println(">>> Message body read-only :: " + blReadOnly + ", Send disabled :: " + blSendDisabled);
        return blReadOnly && blSendDisabled;
    }

    /** Selects the sent message and moves it to Archive. Returns true when it leaves Sent. */
    public boolean moveSentMessageToArchive(String strSubject) {
        By card = By.xpath(elmntMessageCardBySubject.replace("<<REPLACEMENT>>", strSubject));
        WebElement message = waitForElement(card, 30);
        jsClick(message.findElement(By.xpath(".//mat-checkbox//input")));
        jsClick(waitForElement(By.xpath(elmntMoveToArchive)));
        confirmDialogIfShown();
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return waitLong().until(ExpectedConditions.invisibilityOfElementLocated(card));
    }

    private boolean waitForFolder(String strFolderRoute) {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitLong().until(ExpectedConditions.urlContains(strFolderPath.replace("<<REPLACEMENT>>", strFolderRoute)));
        waitLong().until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(By.xpath(elmntMessageCards)),
                ExpectedConditions.visibilityOfElementLocated(By.xpath(elmntEmptyFolderText))));
        return driver.getCurrentUrl().contains(strFolderPath.replace("<<REPLACEMENT>>", strFolderRoute));
    }

    private String getSelectText(String strFormControl) {
        return waitForElement(By.xpath(elmntComposeSelect.replace("<<REPLACEMENT>>", strFormControl))).getText().trim();
    }

    private void selectOption(String strFormControl, String strValue) {
        if (strValue == null || strValue.trim().isEmpty() || getSelectText(strFormControl).equals(strValue)) {
            return;
        }
        jsClick(waitForElementClickable(By.xpath(elmntComposeSelect.replace("<<REPLACEMENT>>", strFormControl))));
        WebElement option = waitForElement(By.xpath(elmntSelectOption.replace("<<REPLACEMENT>>", strValue)));
        jsScrollIntoView(option);
        jsClick(option);
        waitForElementDisappear(driver, By.xpath(elmntSelectOption.replace("<<REPLACEMENT>>", strValue)));
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
    }

    private void confirmDialogIfShown() {
        if (waitForElementToAppear(driver, By.xpath(elmntConfirmButtons))) {
            List<WebElement> buttons = driver.findElements(By.xpath(elmntConfirmButtons));
            WebElement confirm = buttons.stream()
                    .filter(b -> b.getText().trim().toUpperCase().matches("YES|OK|DELETE|DELETE ALL|CONFIRM|ARCHIVE|MOVE TO ARCHIVE"))
                    .findFirst().orElse(buttons.get(0));
            jsClick(confirm);
            waitForElementDisappear(driver, By.xpath("//mat-dialog-container | //kendo-dialog"));
        }
    }

    private void deleteDownloadedFiles() {
        File[] files = new File(strDownloadFolder).listFiles();
        if (files != null) {
            for (File file : files) {
                file.delete();
            }
        }
    }

    private WebDriverWait waitLong() {
        return new WebDriverWait(driver, Duration.ofSeconds(60));
    }
}
