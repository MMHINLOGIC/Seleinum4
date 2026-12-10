package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class RecallSettingPage extends BasePage {
    public RecallSettingPage(WebDriver driver) {
        super(driver);
    }


    @FindAll({
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome,')]//span[contains(text(),' Timprefer!')]"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Gp2White')]"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Barry')]")
    })
    protected WebElement txtProviderPortalWelcomePage;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Your session is about to expire!')]")
    protected WebElement elmntLogoutPopup;

    @FindBy(how = How.XPATH, using = "//button[contains(text(),'Yes, Keep Working')]")
    protected WebElement elmntLogoutPopupButton;

    @FindBy(xpath = "//a[@class='navbar-brand']")
    protected WebElement elmtMMHLogo;

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    @FindBy(xpath = "//span[contains(text(),'Setup Modules')]")
    protected WebElement elmtSecureMessaging;

    @FindBy(xpath = "//span[contains(text(),'Repeat Prescriptions')]")
    protected WebElement elmtRepeatScriptSettings;
    @FindBy(xpath = "//span[contains(text(),'Systems Menu')]/following::mat-icon[contains(@class,'mat-icon notranslate dd')]")
    protected WebElement elmtSystemsMenu;

    @FindBy(xpath = "//span[contains(text(),'Appointment Settings')]")
    protected WebElement elmtAppointmentSettings;

    @FindBy (how = How.XPATH, using = "//span[text()='Systems Menu']")
    protected WebElement elmntSystemMenu;

    @FindBy (how = How.XPATH, using = "//span[contains(text(),'Recalls')]")
    protected WebElement elmntRecallSetting;

    @FindBy (how = How.XPATH, using = "//h1[contains(text(),'Recall Settings')]")
    protected WebElement elmntRecallSettingPageHeader;

    @FindBy (how = How.XPATH, using = "(//mat-radio-group[@formcontrolname='enablecallremainders']//label)[1]")
    protected WebElement elmntRecallReminderYesRadioButton;

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='healthCenter']")
    protected WebElement elmntHealthCentre;

    protected String elmntHealthCentreDrop = new StringBuilder().append("(//span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')])[2]").toString();

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='sendcallremainders']")
    protected WebElement elmntRecallReminderTextbox;

    @FindBy (how = How.XPATH, using = " //span[contains(text(),'Save')] ")
    protected WebElement clickSaveButton;

    @FindBy (how = How.XPATH, using = "//p[contains(text(),'Recall Settings Updated successfully')]")
    protected WebElement Verifysavedsuccessfullypopup;

    @FindBy (how = How.XPATH, using = "//span[contains(text(),' Edit ')]")
    protected WebElement clickEditButton;

    @FindBy (how = How.XPATH, using = "(//mat-radio-group[@formcontrolname='enablecallremainders']//label)[2]")
    protected WebElement elmntRecallReminderNoRadioButton;


    public boolean  navigateToProviderHomepage() {
        boolean blResult = false;
        try{   waitForElementDisappear(driver, By.xpath(elmntSpinner));
            if (isElementDisplayed(txtProviderPortalWelcomePage)) {
                waitForElement(txtProviderPortalWelcomePage);
                verifyElement(txtProviderPortalWelcomePage);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForElement(elmtMMHLogo);
                waitForElementClickable(elmtMMHLogo);
                jsClick(elmtMMHLogo);
                waitForSeconds(2);
                driver.navigate().refresh();
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForElement(txtProviderPortalWelcomePage);
                blResult = verifyElement(txtProviderPortalWelcomePage);
            }
            if (!isElementDisplayed(txtProviderPortalWelcomePage)){
                focusWindow(1);
                if (verifyElement(elmntLogoutPopup)){
                    click(elmntLogoutPopupButton);
                }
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

    public boolean clickSecureMessaging() {
        boolean blResult = false;
        try {
            waitForSeconds(3);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            jsScrollIntoView(elmtSecureMessaging);
      waitForElement(elmtSecureMessaging);
//            waitForElementClickable(elmtSecureMessaging);
            click(elmtSecureMessaging);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            jsScrollIntoView(elmtRepeatScriptSettings);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            takeScreenshot(driver);
   waitForElement(elmtRepeatScriptSettings);
            if (!verifyElement(elmtRepeatScriptSettings)){
                click(elmtSecureMessaging);
            }
            jsScrollIntoView(elmtRepeatScriptSettings);
            blResult = verifyElement(elmtRepeatScriptSettings);
        } catch (Exception e) {
            System.out.println("Failed to click Secure Messages >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickSystemMenu() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmtSystemsMenu);
        waitForElement(elmtSystemsMenu);
            waitForElementClickable(elmtSystemsMenu);
            jsClick(elmtSystemsMenu);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            if (!verifyElement(elmtAppointmentSettings)){
                click(elmntSystemMenu);
            }
            jsScrollIntoView(elmtAppointmentSettings);
            waitForElement(elmtAppointmentSettings);
            blResult = verifyElement(elmtAppointmentSettings);
        } catch (Exception e) {
            System.out.println("Failed to click System Menu >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickRecallSetting() {
        boolean blresult = false;
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        try {jsScrollIntoView(elmntRecallSetting);
            waitForElement(elmntRecallSetting);
            click(elmntRecallSetting);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
             waitForElement(elmntRecallSettingPageHeader);
            blresult =verifyElement(elmntRecallSettingPageHeader);
        } catch (Exception e) {

        }
        return blresult;
    }

    public boolean clickRecallRemindersYesRadioButton() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntRecallReminderYesRadioButton);
            click(elmntRecallReminderYesRadioButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntRecallSettingPageHeader);
            blresult =verifyElement(elmntRecallSettingPageHeader);
        } catch (Exception e) {

        }
        return blresult;
    }

    public boolean EnterRecallReminderValue(String Strdata) {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntRecallReminderTextbox);
          enterValue(elmntRecallReminderTextbox,Strdata);
          blresult = verifyElement(elmntRecallReminderTextbox);
        } catch (Exception e) {
            e.printStackTrace();

        }
        return blresult;

    }
    public boolean clickHealthCenterLocation(String Strdata) {
        boolean blresult = false;
        try {
            waitForSeconds(3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntHealthCentre);
            jsClick(elmntHealthCentre);
            WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntHealthCentreDrop.replace("<<REPLACEMENT>>", Strdata)));
            System.out.printf("elmntEntriesFromHealthCentre"+elmntEntriesFromHealthCentre);
            jsClick(elmntEntriesFromHealthCentre);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntHealthCentre);
            blresult = verifyElement(elmntHealthCentre);
        } catch (Exception e) {
            e.printStackTrace();

        }
        return blresult;

    }
    public boolean clickSaveButton() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(clickSaveButton);
            click(clickSaveButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(Verifysavedsuccessfullypopup);
            blresult =verifyElement(Verifysavedsuccessfullypopup);
        } catch (Exception e) {

        }
        return blresult;
    }

    public boolean clickEditButton() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(clickEditButton);
            jsClick(clickEditButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(clickSaveButton);
            blresult =verifyElement(clickSaveButton);
        } catch (Exception e) {

        }
        return blresult;
    }

    public boolean clickRecallRemindersNoRadioButton() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntRecallReminderNoRadioButton);
            click(elmntRecallReminderNoRadioButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntRecallSettingPageHeader);
            blresult =verifyElement(elmntRecallSettingPageHeader);
        } catch (Exception e) {

        }
        return blresult;
    }



    // ==================================================================
    // Group SVC addition: PP-SSR-04.02 save / verify recall reminders disabled.
    // ==================================================================

    protected String rdoRecallReminderNoChecked = "//mat-radio-group[@formcontrolname='enablecallremainders']"
            + "//mat-radio-button[contains(@class,'checked')][.//label[normalize-space(.)='No']]";

    /** Saves the Recall Settings (no reminder-days entry: the field is not used when reminders are off). */
    public boolean saveRecallSettingsWithoutReminderDays() {
        return clickSaveButton();
    }

    /** Re-opens Edit for the health centre and checks the recall reminders No option is selected. */
    public boolean verifyRecallRemindersDisabled(String strHealthCentre) {
        boolean blResult = false;
        try {
            clickEditButton();
            clickHealthCenterLocation(strHealthCentre);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = verifyElement(By.xpath(rdoRecallReminderNoChecked))
                    || !isElementDisplayed(elmntRecallReminderTextbox, 3);
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Recall reminders not shown as disabled >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }
}
