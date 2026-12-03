package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import cap.utilities.TestDataUtil;
import org.openqa.selenium.By;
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

}
