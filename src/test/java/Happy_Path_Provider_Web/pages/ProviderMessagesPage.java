package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import cap.utilities.TestDataUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import java.util.List;

public class ProviderMessagesPage extends BasePage {
    public ProviderMessagesPage(WebDriver driver) {
        super(driver);
    }


    @FindBy(how = How.XPATH, using = "//span[text()='COMPOSE MESSAGE']")
    protected WebElement txtCompose;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Attach Files')]")
    protected WebElement btnAttachFile;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Save')]")
    protected WebElement btnSave;

    @FindBy(how = How.XPATH, using = "//label[contains(text(),'Enable Out Of Office Reply')]")
    protected WebElement chkboxOutOfOfficeReply;

    @FindBy(how = How.XPATH, using = "(//iframe)[1]")
    protected WebElement frameOutOfOffice;

    @FindBy(how = How.XPATH, using = "//mat-panel-title[contains(text(),'Out of Office Settings')]")
    protected WebElement drpDownOutOfOfficeSettings;

    protected String messageText = new StringBuilder()
            .append("//p[contains(text(),'")
            .append("<<REPLACEMENT>>")
            .append("')]")
            .toString();

    @FindBy(how = How.XPATH, using = "(//span[text()=' Save as Draft'])[1]")
    protected WebElement btnDraftMessage;


    @FindBy(how = How.XPATH, using = "//span[contains(text(),'OK')]")
    protected WebElement DraftMessageOkbutton;


    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    @FindBy(how = How.XPATH, using = "(//h1[text()='Inbox'])[1]")
    protected WebElement txtInboxPage;

    @FindBy(how = How.XPATH, using = "(//mat-icon[text()='attach_file']//following::div//a[@class='download-file mail-download-file'])[1]")
    protected WebElement txtAttachFile;

    @FindBy(how = How.XPATH, using = "(//span[text()='Reply'])[1]")
    protected WebElement txtReplyButton;

    @FindBy(how = How.XPATH, using = "//span[text()='Send message']")
    protected WebElement txtReplySendMessageButton;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Sent')]")
    protected WebElement elmntSentDoctor;

    @FindBy(how = How.XPATH, using = "(//h1[text()='Sent Messages'])[1]")
    protected WebElement txtSent;

    @FindAll({
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Barry')]"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Gp2White')]")
    })
    protected WebElement txtProviderPortalWelcomePage;
    @FindBy(xpath = "//a[@class='navbar-brand']")
    protected WebElement elmtMMHLogo;

    protected String elmntDoctorSentSubject = new StringBuilder()
            .append("(//mat-card-title[contains(text(),'")
            .append("<<REPLACEMENT>>")
            .append("')])[1]")
            .toString();

    @FindBy(how = How.XPATH, using = "(//div[@class='ProseMirror'][1]//p)[2]")
    protected WebElement txtReplyBodyMessage;

    @FindBy(how = How.XPATH, using = "//span[text()=' Draft']")
    protected WebElement ElementDraftPage;


    @FindBy(how = How.XPATH, using = "(//h1[text()='Draft'])[1]")
    protected WebElement txtDraftPage;

    protected String VerifyDoctorDraftBodyMessage = new StringBuilder()
            .append("(//p[contains(text(),'")
            .append("<<REPLACEMENT>>")
            .append("')])[1]")
            .toString();


    protected String elmntDoctorDraftSubject = new StringBuilder()
            .append("(//mat-card-title[contains(text(),'")
            .append("<<REPLACEMENT>>")
            .append("')])[1]")
            .toString();

    protected String elmntDoctorInboxSubject = new StringBuilder()
            .append("(//b[contains(text(),'")
            .append("<<REPLACEMENT>>")
            .append("')])[1]")
            .toString();

    protected String InboxMessageSubject = new StringBuilder()
            .append("(//div[contains(text(),'")
            .append("<<REPLACEMENT>>")
            .append("')])[2]")
            .toString();

    @FindBy(how = How.XPATH, using = "//div[contains(text(),'Draft saved successfully')]")
    protected WebElement txtDraftSavedSuccessMessagePopup;

    @FindBy(how = How.XPATH, using = "//span[text()=' Send message']")
    protected WebElement btnSendMessage;

    @FindBy(how = How.XPATH, using = "//p[contains(text(),'Message sent successfully')]")
    protected WebElement btnSentSuccessfullyPopup;

    protected String btnSentSuccessfullyPopup1 = "//p[contains(text(),'Message sent successfully')]";

    @FindBy(how = How.XPATH, using = "(//*[contains(text(),'My Home page') or contains(text(),'Welcome')])[1]")
    protected WebElement txtMyHomePage;

    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'Inbox')])[1]")
    protected WebElement elmntInboxDoctor;

    @FindBy(how = How.XPATH, using = "//span[text()='COMPOSE MESSAGE']")
    protected WebElement elmntComposeDoctor;
//
//@FindAll({
//        @FindBy(how = How.XPATH, using = "(//span[contains(text(),'Settings')])[1]"),
//        @FindBy(how = How.XPATH, using = "(//span[contains(text(),'Settings')])[2]")
//})
//
//    protected WebElement elmntDoctorMessageSetting;

    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'Settings')])[2]")
    protected WebElement elmntDoctorMessageSetting;



    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Message Settings')]")
    protected WebElement txtDoctorMessageSetting;

    @FindBy(how = How.XPATH, using = "(//h1[contains(text(),'COMPOSE MESSAGE')])[1]")
    protected WebElement txtProviderComposeEmail;



    public boolean clickProviderDraftMessage() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
//            waitForSeconds(2);
//            waitForElement(txtCompose);
            jsScrollIntoView(btnDraftMessage);
            waitForElementClickable(btnDraftMessage);
            jsClick(btnDraftMessage);
            waitForElement(DraftMessageOkbutton);
            click(DraftMessageOkbutton);
//            waitForSeconds(1);
//            waitForElement(txtComposeSuccessMessage);
//            waitForElement(btnHome);
//            waitForElementClickable(btnHome);
//            click(btnHome);
//            waitForSeconds(2);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
//            waitForElement(txtDraftSavedSuccessMessagePopup);
            blResult =true;
        } catch (Exception e) {
            System.out.println("\nFailed to click the send message >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean navigateToDraftItems() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(ElementDraftPage);
            waitForElementClickable(ElementDraftPage);
            jsClick(ElementDraftPage);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtDraftPage);
            blResult = verifyElement(txtDraftPage);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to navigate the Sent Message Page");
        }
        return blResult;
    }

    public boolean verifyDraftMessages(String strMessage) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtDraftPage);
            driver.navigate().refresh();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtDraftPage);
            System.out.println(elmntDoctorDraftSubject.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strMessage)));
            WebElement Subject = waitForElement(By.xpath(elmntDoctorDraftSubject.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strMessage))));
            waitForElement(Subject);
            blResult = verifyElement(Subject);
            click(Subject);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to verify sent Message");
        }
        return blResult;
    }

    public boolean verifyDraftBodyMessages(List<String> strMessage) {
        boolean blResult = false;
        try {
            System.out.println("List Message Details >>> :: " + strMessage);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            System.out.println(VerifyDoctorDraftBodyMessage.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strMessage.get(6))));
            WebElement SubjectBodyMessage = waitForElement(By.xpath(VerifyDoctorDraftBodyMessage.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strMessage.get(6)))));
            waitForElement(SubjectBodyMessage);
            blResult = verifyElement(SubjectBodyMessage);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to verify sent Body Message");
        }
        return blResult;
    }

    public boolean verifyReplyDraftBodyMessages(List<String> strMessage) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            System.out.println("List Message Details >>> :: " + strMessage);
            System.out.println(VerifyDoctorDraftBodyMessage.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strMessage.get(10))));
            WebElement SubjectBodyMessage = waitForElement(By.xpath(VerifyDoctorDraftBodyMessage.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strMessage.get(10)))));
            waitForElement(SubjectBodyMessage);
            blResult = verifyElement(SubjectBodyMessage);
            System.out.println("Successfully verified sent Body Message");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to verify sent Body Message");
        }
        return blResult;
    }

    public boolean clickSendMessageAndNavigateToHomePage() {
        boolean blResult = false;
        try {
//            waitForSeconds(2);
//            waitForElement(txtCompose);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(btnSendMessage);
            waitForElementClickable(btnSendMessage);
            jsClick(btnSendMessage);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
//            waitForSeconds(1);
            waitForElementToAppear(driver,By.xpath(btnSentSuccessfullyPopup1));
            waitForElement(btnSentSuccessfullyPopup);
            verifyElement(btnSentSuccessfullyPopup);
//            waitForElement(btnHome);
//            waitForElementClickable(btnHome);
//            click(btnHome);
//            waitForSeconds(2);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtInboxPage);
            blResult = verifyElement(txtInboxPage);
        } catch (Exception e) {
            System.out.println("\nFailed to click the send message >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }


    public boolean verifySentSuccessfully() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForElementToAppear(driver,By.xpath(btnSentSuccessfullyPopup1));
        waitForElement(btnSentSuccessfullyPopup);
        return verifyElement(btnSentSuccessfullyPopup);
    }

    public boolean navigateToInboxMessageForDoctor() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtMyHomePage);
//            waitForElement(elmntsMenu);
//            waitForElement(elmntPraticeMenuDoctor);
//            jsClick(elmntPraticeMenuDoctor);
            jsScrollIntoView(elmntInboxDoctor);
            waitForElementClickable(elmntInboxDoctor);
            jsClick(elmntInboxDoctor);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtCompose);
            blResult = verifyElement(txtCompose);
            System.out.println("Successfully navigated to the compose");
        } catch (Exception e) {
            System.out.println("Failed to navigate the compose");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean verifyProviderInboxMessages(String strMessage) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            System.out.println(">>>>>>>>>>>>>"+strMessage);
            waitForElement(txtInboxPage);
            System.out.println(elmntDoctorInboxSubject.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strMessage)));
            WebElement Subject = waitForElement(By.xpath(elmntDoctorInboxSubject.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strMessage))));
            waitForElement(Subject);
            click(Subject);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult =true;
            System.out.println("Successfully verified sent Message");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to verify sent Message");
        }
        return blResult;
    }

    public boolean verifyProvidersetupServiceInboxMessages(String strMessage) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            System.out.println(">>>>>>>>>>>>>"+strMessage);
            waitForElement(txtInboxPage);
            System.out.println(elmntDoctorInboxSubject.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strMessage)));
            WebElement Subject = waitForElement(By.xpath(elmntDoctorInboxSubject.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strMessage))));
            waitForElement(Subject);
            jsClick(Subject);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            System.out.println("X Path-inboxSubject 2 >>> :: " + InboxMessageSubject.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strMessage)));
            WebElement inboxReceivedSubject = waitForElement(By.xpath(InboxMessageSubject.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strMessage))));
            waitForElement(inboxReceivedSubject);
            takeScreenshot(driver);
            blResult = verifyElement(inboxReceivedSubject);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to verify sent Message");
        }
        return blResult;
    }

    public boolean clickAttachButtonInboxMessages() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtAttachFile);
            jsClick(txtAttachFile);
            waitForElement(txtReplyButton);
            jsClick(txtReplyButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult =true;
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to verify sent Message");
        }
        return blResult;
    }

    public boolean EnterReplyBodyMessages(String strMessage) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            System.out.println("List Message Details >>> :: " + strMessage);
            jsScrollIntoView(txtReplyBodyMessage);
            waitForSeconds(3);
            txtReplyBodyMessage.click();
            waitForSeconds(3);
            driver.switchTo().activeElement().clear();
            waitForSeconds(3);
            driver.switchTo().activeElement().sendKeys(strMessage);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to verify sent Body Message");
        }
        return blResult;
    }

    public boolean clickSendMessageButtonInboxMessages() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(txtReplySendMessageButton);
            waitForElement(txtReplySendMessageButton);
            jsClick(txtReplySendMessageButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult =true;

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to verify sent Message");
        }
        return blResult;
    }

    public boolean navigateToSentItems() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtInboxPage);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntSentDoctor);
            waitForElementClickable(elmntSentDoctor);
            jsClick(elmntSentDoctor);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtSent);
            blResult = verifyElement(txtSent);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to navigate the inbox");
        }
        return blResult;
    }
    public boolean verifySentMessages(String strMessage) {
        boolean blResult = false;
        try {
//            waitForSeconds(3);
//            waitForElement(txtSent);
//            waitForSeconds(3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            System.out.println(elmntDoctorSentSubject.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strMessage)));
            WebElement Subject = waitForElement(By.xpath(elmntDoctorSentSubject.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strMessage))));
            waitForElement(Subject);
            blResult = verifyElement(Subject);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to verify sent Message");
        }
        return blResult;
    }

    public boolean  navigateToProviderHomepage() {
        boolean blResult = false;
        try{
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            if (isElementDisplayed(txtProviderPortalWelcomePage)) {
                waitForElement(txtProviderPortalWelcomePage);
                verifyElement(txtProviderPortalWelcomePage);
                waitForElement(elmtMMHLogo);
                waitForElementClickable(elmtMMHLogo);
                jsClick(elmtMMHLogo);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
              waitForElement(txtProviderPortalWelcomePage);
                blResult = verifyElement(txtProviderPortalWelcomePage);
            }
            if (!isElementDisplayed(txtProviderPortalWelcomePage)){
                focusWindow(1);
                System.out.println("Successfully switch to doctor portal");
                waitForElement(elmtMMHLogo);
                waitForElementClickable(elmtMMHLogo);
                jsClick(elmtMMHLogo);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtProviderPortalWelcomePage);
                blResult=verifyElement(txtProviderPortalWelcomePage);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }
    public boolean navigateToDoctorMessageSetting() {
        boolean blResult = false;
        try {
            waitForElement(elmntInboxDoctor);
            waitForElementClickable(elmntInboxDoctor);
            jsClick(elmntInboxDoctor);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
         waitForElement(elmntDoctorMessageSetting);
//            waitForElementClickable(elmntDoctorMessageSetting);

            jsClick(elmntDoctorMessageSetting);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForElement(txtDoctorMessageSetting);
            blResult = verifyElement(txtDoctorMessageSetting);
        } catch (Exception e) {
            System.out.println("Failed navigate to messages settings >>>>> :: ");
            e.printStackTrace();

        }
        return blResult;
    }

    public boolean navigateToComposeMessageForDoctor() {
        boolean blResult = false;
        try {
            waitForElement(txtMyHomePage);
            jsScrollIntoView(elmntInboxDoctor);
            waitForElement(elmntInboxDoctor);
            jsClick(elmntInboxDoctor);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntComposeDoctor);
            jsClick(elmntComposeDoctor);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtProviderComposeEmail);
            blResult = verifyElement(txtProviderComposeEmail);
        } catch (Exception e) {
            System.out.println("Failed to navigate the compose");
            e.printStackTrace();
        }
        return blResult;
    }


    public boolean verifyEnteredProviderSignatureMessage(String strMessage) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            System.out.println("SignatureMessage >>> :: " + TestDataUtil.getValue(strMessage));
            waitForElement(btnAttachFile);
//            driver.switchTo().frame(frameCompose);
            WebElement txtSignature = waitForElement(By.xpath(messageText.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strMessage))));
            jsScrollIntoView(txtSignature);
            waitForElement(txtSignature);
            verifyElement(txtSignature);
            String signature = txtSignature.getText();
            System.out.println("verify Entered Signature Message >>> :: " + TestDataUtil.getValue(strMessage) + "::" + signature);
            takeScreenshot(driver);
            if (signature.equalsIgnoreCase(TestDataUtil.getValue(strMessage))) {
                System.out.println("Verified Signature text Message successfully >>> ::");
                blResult = true;
            }
//            driver.switchTo().parentFrame();

        } catch (Exception e) {
            System.out.println("Failed to verify signature text message");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectProviderOutOfOfficeSetting() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(btnSave);
            click(drpDownOutOfOfficeSettings);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(chkboxOutOfOfficeReply);
            blResult = verifyElement(chkboxOutOfOfficeReply);
        } catch (Exception e) {
            System.out.println("Failed to select Out of Office Setting >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean verifyEnteredProviderOutOfOfficeMessage(String strMessage) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(chkboxOutOfOfficeReply);
            driver.switchTo().frame(frameOutOfOffice);
            System.out.println("Xpath for Text Out Of Office >>>> :: " + messageText.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strMessage)));
            WebElement txtOutOfMessage = waitForElement(By.xpath(messageText.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strMessage))));
            jsScrollIntoView(txtOutOfMessage);
            waitForElement(txtOutOfMessage);
            verifyElement(txtOutOfMessage);
            String outOfMessageText = txtOutOfMessage.getText();
            System.out.println("verify Entered Signature Message >>> :: " + TestDataUtil.getValue(strMessage) + "::" + outOfMessageText);
            takeScreenshot(driver);
            if (outOfMessageText.equalsIgnoreCase(TestDataUtil.getValue(strMessage))) {
                System.out.println("Verified Out of Office text Message successfully >>> ::");
                blResult = true;
            }
            driver.switchTo().parentFrame();

        } catch (Exception e) {
            System.out.println("Failed to verify Out Of Office text message");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean verifyInboxMessages(String strMessage) {
        boolean blResult = false;
        try {
//            waitForSeconds(3);
//            waitForElement(txtSent);
//            waitForSeconds(3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            System.out.println(elmntDoctorInboxSubject.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strMessage)));
            WebElement Subject = waitForElement(By.xpath(elmntDoctorInboxSubject.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strMessage))));
            waitForElement(Subject);
            blResult = verifyElement(Subject);
            System.out.println("Successfully verified sent Message");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to verify sent Message");
        }
        return blResult;
    }


    // ===================== PP-MSG-04 (batch msg04) additions — Provider Out Of Office patient impact =====================
    // Locators below are convention-based (no authenticated live session was available to
    // this batch); see docs/migration/batches/msg04/REPORT.md for the evidence and the
    // pending live-certification items. The Angular Material radio-option locator mirrors the
    // verified PracticeTermsPage convention "//mat-radio-button[contains(.,'<label>')]" and the
    // ProseMirror editor body + "(//iframe)[1]" frame conventions already used by this page
    // (frameOutOfOffice) and by the patient MessagesPage for the Out of Office editor.

    @FindBy(how = How.XPATH, using = "//label[contains(text(),'Enable Out Of Office Reply')]/preceding-sibling::input[@type='checkbox']")
    protected WebElement chkboxOutOfOfficeReplyInput;

    @FindBy(how = How.XPATH, using = "//div[contains(@class,'ProseMirror')]")
    protected WebElement txtOutOfOfficeMessageBody;

    @FindBy(how = How.XPATH, using = "//p[contains(text(),'Changes saved successfully')]")
    protected WebElement txtOutOfOfficeSavedPopup;

    protected String elmntOutOfOfficeOptionRadio = new StringBuilder()
            .append("//mat-radio-button[contains(.,'")
            .append("<<REPLACEMENT>>")
            .append("')]")
            .toString();

    protected String txtOutOfOfficeSavedPopup1 = "//p[contains(text(),'Changes saved successfully')]";

    /** True only when a verified indicator shows the Enable Out Of Office Reply checkbox is ON. */
    private boolean isProviderOutOfOfficeReplyEnabled() {
        try {
            if ("true".equalsIgnoreCase(chkboxOutOfOfficeReply.getAttribute("aria-checked"))) {
                return true;
            }
        } catch (Exception ignoredException) {
            System.out.println("Enable Out Of Office Reply label has no aria-checked attribute >>> ::");
        }
        try {
            return chkboxOutOfOfficeReplyInput.isSelected();
        } catch (Exception ignoredException) {
            System.out.println("Enable Out Of Office Reply checkbox input not located >>> ::");
            return false;
        }
    }

    /** Toggles the Enable Out Of Office Reply checkbox ON without toggling it twice when already enabled. */
    public boolean enableProviderOutOfOfficeReply() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(chkboxOutOfOfficeReply);
            if (!isProviderOutOfOfficeReplyEnabled()) {
                jsClick(chkboxOutOfOfficeReply);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
            }
            blResult = isProviderOutOfOfficeReplyEnabled();
            takeScreenshot(driver);
            System.out.println("Provider Out Of Office reply enabled >>> :: " + blResult);
        } catch (Exception e) {
            System.out.println("Failed to enable the Provider Out Of Office reply >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Selects the "patient can send a message while out of office" option in the Out Of Office settings panel. */
    public boolean selectProviderOutOfOfficePatientMessageOption(String strOption) {
        return selectProviderOutOfOfficeOption(strOption);
    }

    /** Selects the "patient can request RRP while out of office" option in the Out Of Office settings panel. */
    public boolean selectProviderOutOfOfficeRRPOption(String strOption) {
        return selectProviderOutOfOfficeOption(strOption);
    }

    private boolean selectProviderOutOfOfficeOption(String strOptionKey) {
        boolean blResult = false;
        try {
            String strOption = TestDataUtil.getValue(strOptionKey);
            System.out.println("Provider Out Of Office option to select >>> :: " + strOption);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement optionRadio = waitForElement(By.xpath(elmntOutOfOfficeOptionRadio.replace("<<REPLACEMENT>>", strOption)));
            jsScrollIntoView(optionRadio);
            waitForElementClickable(optionRadio);
            jsClick(optionRadio);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            String strChecked = optionRadio.getAttribute("aria-checked");
            if (strChecked == null) {
                WebElement optionInput = optionRadio.findElement(By.xpath(".//input[@type='radio']"));
                strChecked = String.valueOf(optionInput.isSelected());
            }
            takeScreenshot(driver);
            blResult = "true".equalsIgnoreCase(strChecked);
            System.out.println("Provider Out Of Office option selected >>> :: " + strOption + " :: " + blResult);
        } catch (Exception e) {
            System.out.println("Failed to select the Provider Out Of Office option >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Enters the out-of-office auto reply text into the Out Of Office editor iframe and verifies the typed text. */
    public boolean enterProviderOutOfOfficeMessage(String strMessage) {
        boolean blResult = false;
        try {
            String strMessageValue = TestDataUtil.getValue(strMessage);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(chkboxOutOfOfficeReply);
            driver.switchTo().frame(frameOutOfOffice);
            jsScrollIntoView(txtOutOfOfficeMessageBody);
            waitForElement(txtOutOfOfficeMessageBody);
            txtOutOfOfficeMessageBody.click();
            driver.switchTo().activeElement().clear();
            driver.switchTo().activeElement().sendKeys(strMessageValue);
            String strEnteredText = txtOutOfOfficeMessageBody.getText();
            System.out.println("Entered Provider Out Of Office message >>> :: " + strEnteredText);
            takeScreenshot(driver);
            driver.switchTo().parentFrame();
            blResult = strEnteredText.trim().equalsIgnoreCase(strMessageValue.trim());
        } catch (Exception e) {
            System.out.println("Failed to enter the Provider Out Of Office message >>> ::");
            e.printStackTrace();
            try {
                driver.switchTo().parentFrame();
            } catch (Exception ignoredException) {
                System.out.println("No Out Of Office frame to return from >>> ::");
            }
        }
        return blResult;
    }

    /** Saves the Message Settings page and verifies the save confirmation popup. */
    public boolean saveProviderOutOfOfficeSettings() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(btnSave);
            waitForElementClickable(btnSave);
            jsClick(btnSave);
            waitForElementToAppear(driver, By.xpath(txtOutOfOfficeSavedPopup1));
            waitForElement(txtOutOfOfficeSavedPopup);
            takeScreenshot(driver);
            blResult = verifyElement(txtOutOfOfficeSavedPopup);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            System.out.println("Provider Out Of Office settings saved >>> :: " + blResult);
        } catch (Exception e) {
            System.out.println("Failed to save the Provider Out Of Office settings >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    // ===================== PP-MSG-07 (batch msg07) — Practice Out of Office Rules (Setup Modules) =====================
    // Checklist rows 293-297: the PRACTICE-LEVEL out-of-office hours rules configured under
    // Setup Modules -> Out of Office Rules -> Edit (distinct from the provider-level Out of
    // Office reply settings of the msg04 block above). Locators are convention-based (no
    // authenticated live session was available to this batch); see
    // docs/migration/batches/msg07/REPORT.md. Navigation mirrors the verified
    // AlternativeProviderPage Setup Modules convention (Dashboard -> Setup Modules ->
    // submenu item -> h1 header), and the EDIT link mirrors AlternativeProviderPage
    // elmtEditButton ("//a[text()='EDIT']"). Rule-option selection and saving REUSE the
    // committed msg04 members of this page (selectProviderOutOfOfficeOption radio
    // convention, btnSave, "Changes saved successfully" popup).

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Dashboard')]")
    protected WebElement elmntRulesDashboard;

    @FindBy(xpath = "//span[contains(text(),'Setup Modules')]")
    protected WebElement elmtRulesSetupModules;

    @FindBy(xpath = "//span[contains(text(),'Out of office Rules')]")
    protected WebElement elmtOutOfOfficeRules;

    @FindBy(xpath = "//h1[contains(text(),'Out of office Rules')]")
    protected WebElement txtOutOfOfficeRulesHeader;

    @FindBy(xpath = "//a[text()='EDIT']")
    protected WebElement elmtOutOfOfficeRulesEdit;

    /** Navigates the provider portal: Dashboard -> Setup Modules -> Out of Office Rules, and verifies the page header. */
    public boolean navigateToOutOfOfficeRules() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntRulesDashboard);
            waitForElement(elmntRulesDashboard);
            jsClick(elmntRulesDashboard);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmtRulesSetupModules);
            waitForElementClickable(elmtRulesSetupModules);
            jsClick(elmtRulesSetupModules);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmtOutOfOfficeRules);
            waitForElementClickable(elmtOutOfOfficeRules);
            jsClick(elmtOutOfOfficeRules);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(txtOutOfOfficeRulesHeader);
            blResult = verifyElement(txtOutOfOfficeRulesHeader);
            System.out.println("Navigated to Out of Office Rules >>> :: " + blResult);
        } catch (Exception e) {
            System.out.println("Failed to navigate to the Out of Office Rules >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Clicks the EDIT link on the Out of Office Rules page and verifies the editable settings panel (Save button) is open. */
    public boolean clickOutOfOfficeRulesEdit() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmtOutOfOfficeRulesEdit);
            waitForElementClickable(elmtOutOfOfficeRulesEdit);
            jsClick(elmtOutOfOfficeRulesEdit);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(btnSave);
            blResult = verifyElement(btnSave);
            System.out.println("Out of Office Rules edit panel opened >>> :: " + blResult);
        } catch (Exception e) {
            System.out.println("Failed to open the Out of Office Rules edit panel >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Selects the practice rule option for secure messages sent outside the configured hours (allow/restrict/schedule). */
    public boolean selectSecureMessagesOutsideHoursRule(String strOption) {
        return selectProviderOutOfOfficeOption(strOption);
    }

    /** Selects the practice rule option for RRP requests while out of office (allow/restrict). */
    public boolean selectRRPWhileOutOfOfficeRule(String strOption) {
        return selectProviderOutOfOfficeOption(strOption);
    }

    /** Saves the Out of Office Rules page and verifies the save confirmation popup (reuses the committed msg04 save flow). */
    public boolean saveOutOfOfficeRules() {
        return saveProviderOutOfOfficeSettings();
    }


    // ===================== PP-MSG-01.03..01.12 / 03.01 / 04.x restore (MSG group) — Provider Inbox actions =====================
    // Convention-based locators (no live UI available while scripting): text-based, case-insensitive
    // XPath via translate(), Angular Material tags and the folder/subject conventions already used
    // by this page (Draft/Sent mat-card-title subjects, bold <b> subjects for unread Inbox rows).

    protected static final String LOWER_DOT = "translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')";

    protected String elmntMsgFolderMenu = "(//span[starts-with(" + LOWER_DOT + ",'<<REPLACEMENT>>')])[1]";

    protected String elmntMsgFolderHeader = "(//h1[contains(" + LOWER_DOT + ",'<<REPLACEMENT>>')])[1]";

    protected String elmntMsgSubjectText = "//*[contains(normalize-space(text()),'<<REPLACEMENT>>')]";

    protected String elmntMsgRowBySubject = "(//*[contains(normalize-space(text()),'<<REPLACEMENT>>')]"
            + "/ancestor::*[self::mat-card or self::mat-list-item or self::mat-row or self::tr][1])[1]";

    protected String elmntMsgRowBySubjectFallback = "(//*[contains(normalize-space(text()),'<<REPLACEMENT>>')]"
            + "/ancestor::*[.//mat-checkbox or .//input[@type='checkbox']][1])[1]";

    protected String elmntMsgActionButton = "(//*[self::button or self::a or self::span or self::div[@role='menuitem']]"
            + "[contains(" + LOWER_DOT + ",'<<REPLACEMENT>>')][not(ancestor::*[@aria-hidden='true'])])[1]";

    protected String elmntMsgFilterOption = "(//*[self::mat-button-toggle or self::mat-radio-button or self::mat-chip or self::mat-chip-option"
            + " or self::div[@role='tab'] or self::button or self::a][" + LOWER_DOT + "='<<REPLACEMENT>>'])[1]";

    protected String elmntMatOptionByText = "(//mat-option[contains(" + LOWER_DOT + ",'<<REPLACEMENT>>')])[1]";

    @FindBy(how = How.XPATH, using = "//button[.//mat-icon[normalize-space()='more_vert']]")
    protected WebElement btnMsgMoreActions;

    @FindBy(how = How.XPATH, using = "(//input[@type='search' or contains(translate(@placeholder,'SEARCH','search'),'search') or contains(translate(@formcontrolname,'SEARCH','search'),'search')])[1]")
    protected WebElement txtMsgSearchBox;

    @FindBy(how = How.XPATH, using = "(//button[.//mat-icon[normalize-space()='search']] | //mat-icon[normalize-space()='search'])[1]")
    protected WebElement btnMsgSearch;

    @FindBy(how = How.XPATH, using = "(//mat-dialog-container//button[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'yes')"
            + " or contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'ok')"
            + " or contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'delete')"
            + " or contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'confirm')])[1]")
    protected WebElement btnMsgDialogConfirm;

    @FindBy(how = How.XPATH, using = "(//mat-checkbox[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'term')])[1]")
    protected WebElement chkMsgDraftTerms;

    @FindBy(how = How.XPATH, using = "(//mat-panel-title[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'session')])[1]")
    protected WebElement drpDownSessionSettings;

    @FindBy(how = How.XPATH, using = "(//*[self::mat-checkbox or self::mat-slide-toggle][contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'logged in')])[1]")
    protected WebElement chkKeepMeLoggedIn;

    /** Returns the folder header text fragment used to verify the opened folder (lower case). */
    private String getMsgFolderHeader(String strFolder) {
        String strLower = strFolder.trim().toLowerCase();
        if (strLower.startsWith("sent")) {
            return "sent";
        }
        if (strLower.startsWith("draft")) {
            return "draft";
        }
        if (strLower.startsWith("archive")) {
            return "archive";
        }
        return "inbox";
    }

    /** Opens a provider message folder (Inbox, Sent, Draft, Archive) from the messages side menu and verifies its header. */
    public boolean openProviderMessageFolder(String strFolder) {
        boolean blResult = false;
        try {
            String strLower = strFolder.trim().toLowerCase();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement folderMenu = waitForElement(By.xpath(elmntMsgFolderMenu.replace("<<REPLACEMENT>>", strLower)));
            jsScrollIntoView(folderMenu);
            jsClick(folderMenu);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement header = waitForElement(By.xpath(elmntMsgFolderHeader.replace("<<REPLACEMENT>>", getMsgFolderHeader(strFolder))));
            takeScreenshot(driver);
            blResult = verifyElement(header);
            System.out.println("Opened provider message folder >>> :: " + strFolder + " :: " + blResult);
        } catch (Exception e) {
            System.out.println("Failed to open the provider message folder >>> :: " + strFolder);
            e.printStackTrace();
        }
        return blResult;
    }

    /** Finds the list row (card) of a message by its subject in the currently opened folder; null when not listed. */
    private WebElement findProviderMessageRow(String strSubject) {
        List<WebElement> lstRows = driver.findElements(By.xpath(elmntMsgRowBySubject.replace("<<REPLACEMENT>>", strSubject)));
        if (lstRows.isEmpty()) {
            lstRows = driver.findElements(By.xpath(elmntMsgRowBySubjectFallback.replace("<<REPLACEMENT>>", strSubject)));
        }
        return lstRows.isEmpty() ? null : lstRows.get(0);
    }

    /** Verifies (after a refresh) whether a message with the subject is listed in the opened folder. */
    public boolean verifyProviderMessageListed(String strSubject, boolean blExpectedListed) {
        boolean blResult = false;
        try {
            String strValue = TestDataUtil.getValue(strSubject);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            boolean blListed;
            if (blExpectedListed) {
                try {
                    waitForElement(By.xpath(elmntMsgSubjectText.replace("<<REPLACEMENT>>", strValue)), 30);
                    blListed = true;
                } catch (Exception notFound) {
                    blListed = false;
                }
            } else {
                waitForSeconds(2);
                blListed = !driver.findElements(By.xpath(elmntMsgSubjectText.replace("<<REPLACEMENT>>", strValue))).isEmpty();
            }
            takeScreenshot(driver);
            blResult = (blListed == blExpectedListed);
            System.out.println("Provider message '" + strValue + "' listed >>> :: " + blListed + " (expected " + blExpectedListed + ")");
        } catch (Exception e) {
            System.out.println("Failed to verify the provider message listing >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Ticks the selection checkbox of the message row with the given subject. */
    public boolean selectProviderMessageCheckbox(String strSubject) {
        boolean blResult = false;
        try {
            String strValue = TestDataUtil.getValue(strSubject);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(By.xpath(elmntMsgSubjectText.replace("<<REPLACEMENT>>", strValue)), 30);
            WebElement row = findProviderMessageRow(strValue);
            if (row == null) {
                System.out.println("Provider message row not found >>> :: " + strValue);
                return false;
            }
            List<WebElement> lstInputs = row.findElements(By.xpath(".//mat-checkbox//input | .//input[@type='checkbox']"));
            WebElement checkbox = lstInputs.isEmpty() ? row.findElement(By.xpath(".//mat-checkbox")) : lstInputs.get(0);
            jsScrollIntoView(row);
            if (!checkbox.isSelected()) {
                jsClick(checkbox);
            }
            blResult = lstInputs.isEmpty() || lstInputs.get(0).isSelected();
            System.out.println("Provider message selected >>> :: " + strValue + " :: " + blResult);
        } catch (Exception e) {
            System.out.println("Failed to select the provider message checkbox >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Clicks a bulk/list action (e.g. 'mark as read', 'mark as unread', 'move to archive', 'move to inbox', 'delete all'). */
    public boolean clickProviderMessageAction(String strActionLower) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            By byAction = By.xpath(elmntMsgActionButton.replace("<<REPLACEMENT>>", strActionLower.toLowerCase()));
            List<WebElement> lstAction = driver.findElements(byAction);
            if (lstAction.isEmpty() || !lstAction.get(0).isDisplayed()) {
                if (isElementDisplayed(btnMsgMoreActions, 5)) {
                    jsClick(btnMsgMoreActions);
                }
            }
            WebElement action = waitForElement(byAction, 15);
            jsScrollIntoView(action);
            jsClick(action);
            if (isElementDisplayed(btnMsgDialogConfirm, 5)) {
                jsClick(btnMsgDialogConfirm);
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            takeScreenshot(driver);
            blResult = true;
            System.out.println("Clicked provider message action >>> :: " + strActionLower);
        } catch (Exception e) {
            System.out.println("Failed to click the provider message action >>> :: " + strActionLower);
            e.printStackTrace();
        }
        return blResult;
    }

    /** Clicks the archive icon on the Inbox row of the message with the given subject. */
    public boolean archiveProviderMessageByIcon(String strSubject) {
        boolean blResult = false;
        try {
            String strValue = TestDataUtil.getValue(strSubject);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(By.xpath(elmntMsgSubjectText.replace("<<REPLACEMENT>>", strValue)), 30);
            WebElement row = findProviderMessageRow(strValue);
            if (row == null) {
                System.out.println("Provider Inbox row not found for archive >>> :: " + strValue);
                return false;
            }
            jsScrollIntoView(row);
            mouseOver(row);
            List<WebElement> lstIcon = row.findElements(By.xpath(".//mat-icon[contains(normalize-space(.),'archive') or contains(@svgicon,'archive')]"
                    + " | .//*[contains(translate(@title,'ARCHIVE','archive'),'archive') or contains(translate(@mattooltip,'ARCHIVE','archive'),'archive')"
                    + " or contains(translate(@aria-label,'ARCHIVE','archive'),'archive')]"));
            if (lstIcon.isEmpty()) {
                // Fallback: select the row and use the list action.
                System.out.println("Archive icon not found on the row; falling back to select + Move to archive >>> ::");
                return selectProviderMessageCheckbox(strValue) && clickProviderMessageAction("move to archive");
            }
            jsClick(lstIcon.get(0));
            if (isElementDisplayed(btnMsgDialogConfirm, 5)) {
                jsClick(btnMsgDialogConfirm);
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            takeScreenshot(driver);
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to archive the provider message >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    /** True when the Inbox row of the subject is rendered as unread (bold subject / unread class / bold font). */
    public boolean isProviderMessageUnread(String strSubject) {
        String strValue = TestDataUtil.getValue(strSubject);
        WebElement row = findProviderMessageRow(strValue);
        if (row == null) {
            throw new IllegalStateException("Provider Inbox row not found >>> :: " + strValue);
        }
        if (!row.findElements(By.xpath(".//b[contains(normalize-space(.),'" + strValue + "')] | .//strong[contains(normalize-space(.),'" + strValue + "')]")).isEmpty()) {
            return true;
        }
        String strClass = String.valueOf(row.getAttribute("class")).toLowerCase();
        if (strClass.contains("unread")) {
            return true;
        }
        WebElement subject = row.findElement(By.xpath(".//*[contains(normalize-space(text()),'" + strValue + "')]"));
        String strWeight = subject.getCssValue("font-weight");
        try {
            return Integer.parseInt(strWeight.trim()) >= 600;
        } catch (NumberFormatException nfe) {
            return "bold".equalsIgnoreCase(strWeight) || "bolder".equalsIgnoreCase(strWeight);
        }
    }

    /** Verifies the read state of each listed subject after a refresh of the Inbox. */
    public boolean verifyProviderMessagesReadState(List<String> lstSubjects, boolean blExpectUnread) {
        boolean blResult = true;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            driver.navigate().refresh();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            for (String strSubject : lstSubjects) {
                String strValue = TestDataUtil.getValue(strSubject);
                waitForElement(By.xpath(elmntMsgSubjectText.replace("<<REPLACEMENT>>", strValue)), 30);
                boolean blUnread = isProviderMessageUnread(strValue);
                System.out.println("Provider message '" + strValue + "' unread >>> :: " + blUnread + " (expected " + blExpectUnread + ")");
                blResult = blResult && (blUnread == blExpectUnread);
            }
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the provider message read state >>> ::");
            e.printStackTrace();
            blResult = false;
        }
        return blResult;
    }

    /** Makes sure the Terms checkbox of an opened Draft is ticked, then sends it (reuses the verified send flow). */
    public boolean sendOpenedProviderDraftMessage() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            if (isElementDisplayed(chkMsgDraftTerms, 5)) {
                List<WebElement> lstTermsInput = chkMsgDraftTerms.findElements(By.xpath(".//input[@type='checkbox']"));
                if (!lstTermsInput.isEmpty() && !lstTermsInput.get(0).isSelected()) {
                    jsClick(lstTermsInput.get(0));
                }
            }
            blResult = clickSendMessageAndNavigateToHomePage();
        } catch (Exception e) {
            System.out.println("Failed to send the opened provider Draft >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Verifies the Draft folder shows no message cards (or an empty-state text) after Delete All. */
    public boolean verifyProviderDraftFolderEmpty() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            driver.navigate().refresh();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtDraftPage);
            waitForSeconds(2);
            int inCards = driver.findElements(By.xpath("//mat-card-title")).size();
            boolean blEmptyText = !driver.findElements(By.xpath("//*[contains(" + LOWER_DOT + ",'no message') or contains(" + LOWER_DOT + ",'no draft') or contains(" + LOWER_DOT + ",'no record')]")).isEmpty();
            takeScreenshot(driver);
            blResult = inCards == 0 || blEmptyText;
            System.out.println("Provider Draft folder cards >>> :: " + inCards + " ; empty text >>> :: " + blEmptyText);
        } catch (Exception e) {
            System.out.println("Failed to verify the provider Draft folder is empty >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    /** True when a filter/toggle element is shown as the selected one. */
    private boolean isProviderFilterSelected(WebElement filter) {
        String strState = (String.valueOf(filter.getAttribute("aria-pressed")) + "|" + filter.getAttribute("aria-checked") + "|"
                + filter.getAttribute("aria-selected") + "|" + filter.getAttribute("class")).toLowerCase();
        return strState.contains("true") || strState.contains("checked") || strState.contains("active") || strState.contains("selected");
    }

    /** Verifies the message type filter (All / Email / SMS) shows the given option as selected. */
    public boolean verifyProviderMessageTypeFilterSelected(String strOption) {
        boolean blResult = false;
        try {
            String strLower = TestDataUtil.getValue(strOption).trim().toLowerCase();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            List<WebElement> lstFilter = driver.findElements(By.xpath(elmntMsgFilterOption.replace("<<REPLACEMENT>>", strLower)));
            if (!lstFilter.isEmpty()) {
                blResult = isProviderFilterSelected(lstFilter.get(0));
            } else {
                // Dropdown variant: the mat-select shows the current filter value.
                blResult = !driver.findElements(By.xpath("//mat-select[.//span[" + LOWER_DOT + "='" + strLower + "']]")).isEmpty();
            }
            takeScreenshot(driver);
            System.out.println("Provider message type filter '" + strLower + "' selected >>> :: " + blResult);
        } catch (Exception e) {
            System.out.println("Failed to verify the provider message type filter >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Applies the message type filter (All / Email / SMS) and verifies it becomes the selected filter. */
    public boolean applyProviderMessageTypeFilter(String strOption) {
        boolean blResult = false;
        try {
            String strLower = TestDataUtil.getValue(strOption).trim().toLowerCase();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            List<WebElement> lstFilter = driver.findElements(By.xpath(elmntMsgFilterOption.replace("<<REPLACEMENT>>", strLower)));
            if (!lstFilter.isEmpty()) {
                jsScrollIntoView(lstFilter.get(0));
                jsClick(lstFilter.get(0));
            } else {
                WebElement filterSelect = waitForElement(By.xpath("(//mat-select[.//span[" + LOWER_DOT + "='all' or " + LOWER_DOT + "='email' or " + LOWER_DOT + "='sms']])[1]"));
                jsClick(filterSelect);
                WebElement option = waitForElement(By.xpath(elmntMatOptionByText.replace("<<REPLACEMENT>>", strLower)));
                jsClick(option);
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = verifyProviderMessageTypeFilterSelected(strLower);
        } catch (Exception e) {
            System.out.println("Failed to apply the provider message type filter >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Verifies the listed rows match the filter: with SMS no row is marked as an email-only message and
     * with Email no row carries an SMS marker (sms icon / 'SMS' label). With All any row is accepted.
     */
    public boolean verifyProviderMessagesMatchFilter(String strOption) {
        boolean blResult = false;
        try {
            String strLower = TestDataUtil.getValue(strOption).trim().toLowerCase();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            String strSmsMarker = "(//mat-card | //mat-list-item | //mat-row)[.//mat-icon[normalize-space()='sms' or normalize-space()='textsms']"
                    + " or .//*[normalize-space(text())='SMS']]";
            String strEmailMarker = "(//mat-card | //mat-list-item | //mat-row)[.//mat-icon[normalize-space()='email' or normalize-space()='mail']"
                    + " or .//*[normalize-space(text())='Email']]";
            int inSmsRows = driver.findElements(By.xpath(strSmsMarker)).size();
            int inEmailRows = driver.findElements(By.xpath(strEmailMarker)).size();
            if ("sms".equals(strLower)) {
                blResult = inEmailRows == 0;
            } else if ("email".equals(strLower)) {
                blResult = inSmsRows == 0;
            } else {
                blResult = true;
            }
            takeScreenshot(driver);
            System.out.println("Filter '" + strLower + "' rows with SMS marker >>> :: " + inSmsRows + " ; with Email marker >>> :: " + inEmailRows + " :: " + blResult);
        } catch (Exception e) {
            System.out.println("Failed to verify the provider messages match the filter >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Enters the text in the messages search box and runs the search. */
    public boolean searchProviderMessages(String strText) {
        boolean blResult = false;
        try {
            String strValue = TestDataUtil.getValue(strText);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtMsgSearchBox);
            jsScrollIntoView(txtMsgSearchBox);
            txtMsgSearchBox.clear();
            txtMsgSearchBox.sendKeys(strValue);
            if (isElementDisplayed(btnMsgSearch, 5)) {
                jsClick(btnMsgSearch);
            } else {
                txtMsgSearchBox.sendKeys(Keys.ENTER);
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            takeScreenshot(driver);
            blResult = true;
            System.out.println("Searched provider messages for >>> :: " + strValue);
        } catch (Exception e) {
            System.out.println("Failed to search the provider messages >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Opens the Session Settings panel in Message Settings. */
    public boolean openProviderSessionSettings() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(drpDownSessionSettings);
            jsScrollIntoView(drpDownSessionSettings);
            String strExpanded = String.valueOf(drpDownSessionSettings.findElement(By.xpath("ancestor::mat-expansion-panel-header[1]")).getAttribute("aria-expanded"));
            if (!"true".equalsIgnoreCase(strExpanded)) {
                click(drpDownSessionSettings);
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to open the provider Session Settings >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    /** True when the keep-me-logged-in checkbox / toggle is ON. */
    private boolean isKeepMeLoggedInOn() {
        List<WebElement> lstInput = chkKeepMeLoggedIn.findElements(By.xpath(".//input"));
        if (!lstInput.isEmpty()) {
            String strAria = lstInput.get(0).getAttribute("aria-checked");
            return lstInput.get(0).isSelected() || "true".equalsIgnoreCase(strAria);
        }
        return String.valueOf(chkKeepMeLoggedIn.getAttribute("class")).contains("checked");
    }

    /**
     * Sets the Session Settings keep-me-logged-in option. "ON"/"OFF" drive a checkbox or slide toggle;
     * any other value is clicked as a radio / option label (e.g. a session duration).
     */
    public boolean setProviderKeepMeLoggedIn(String strOption) {
        boolean blResult = false;
        try {
            String strValue = TestDataUtil.getValue(strOption).trim();
            if (!openProviderSessionSettings()) {
                return false;
            }
            if ("on".equalsIgnoreCase(strValue) || "off".equalsIgnoreCase(strValue)) {
                boolean blTarget = "on".equalsIgnoreCase(strValue);
                waitForElement(chkKeepMeLoggedIn);
                jsScrollIntoView(chkKeepMeLoggedIn);
                if (isKeepMeLoggedInOn() != blTarget) {
                    List<WebElement> lstInput = chkKeepMeLoggedIn.findElements(By.xpath(".//input"));
                    jsClick(lstInput.isEmpty() ? chkKeepMeLoggedIn : lstInput.get(0));
                }
                blResult = isKeepMeLoggedInOn() == blTarget;
            } else {
                WebElement option = waitForElement(By.xpath("(//mat-radio-button[contains(normalize-space(.),'" + strValue + "')] | //mat-option[contains(normalize-space(.),'" + strValue + "')])[1]"));
                jsScrollIntoView(option);
                jsClick(option);
                String strChecked = String.valueOf(option.getAttribute("class")) + option.getAttribute("aria-checked") + option.getAttribute("aria-selected");
                blResult = strChecked.toLowerCase().contains("checked") || strChecked.toLowerCase().contains("true") || strChecked.toLowerCase().contains("selected");
            }
            takeScreenshot(driver);
            System.out.println("Provider keep me logged in set to >>> :: " + strValue + " :: " + blResult);
        } catch (Exception e) {
            System.out.println("Failed to set the provider keep me logged in option >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Re-opens the Session Settings panel and verifies the saved keep-me-logged-in option. */
    public boolean verifyProviderKeepMeLoggedIn(String strOption) {
        boolean blResult = false;
        try {
            String strValue = TestDataUtil.getValue(strOption).trim();
            if (!openProviderSessionSettings()) {
                return false;
            }
            if ("on".equalsIgnoreCase(strValue) || "off".equalsIgnoreCase(strValue)) {
                waitForElement(chkKeepMeLoggedIn);
                blResult = isKeepMeLoggedInOn() == "on".equalsIgnoreCase(strValue);
            } else {
                WebElement option = waitForElement(By.xpath("(//mat-radio-button[contains(normalize-space(.),'" + strValue + "')] | //mat-select[.//span[contains(normalize-space(.),'" + strValue + "')]])[1]"));
                String strState = (String.valueOf(option.getAttribute("class")) + option.getAttribute("aria-checked")).toLowerCase();
                blResult = option.getTagName().equalsIgnoreCase("mat-select") || strState.contains("checked") || strState.contains("true");
            }
            takeScreenshot(driver);
            System.out.println("Provider keep me logged in saved as >>> :: " + strValue + " :: " + blResult);
        } catch (Exception e) {
            System.out.println("Failed to verify the provider keep me logged in option >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Turns the Enable Out Of Office Reply checkbox OFF (restores the provider after the PP-MSG-04 checks). */
    public boolean disableProviderOutOfOfficeReply() {
        boolean blResult = false;
        try {
            if (!selectProviderOutOfOfficeSetting()) {
                return false;
            }
            waitForElement(chkboxOutOfOfficeReply);
            if (isProviderOutOfOfficeReplyEnabled()) {
                jsClick(chkboxOutOfOfficeReply);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
            }
            blResult = !isProviderOutOfOfficeReplyEnabled();
            takeScreenshot(driver);
            System.out.println("Provider Out Of Office reply disabled >>> :: " + blResult);
        } catch (Exception e) {
            System.out.println("Failed to disable the Provider Out Of Office reply >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

}
