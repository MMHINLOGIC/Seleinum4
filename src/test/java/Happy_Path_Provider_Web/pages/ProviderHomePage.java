package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import cap.helpers.Constants;
import cap.utilities.TestDataUtil;
import org.openqa.selenium.*;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import java.io.FileWriter;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;

public class ProviderHomePage extends BasePage {
    public static String strAppVersion;

    public static String strBrowserName;
    public static String strBrowserVersion;
    public static String strSystemName;
    public ProviderHomePage(WebDriver driver) {
        super(driver);
    }



    @FindBy (how = How.XPATH, using = "(//span[text()='Sign in'])[1]")
    protected WebElement elmntloginbtn;

    @FindBy (how = How.XPATH, using = "//span[contains(text(),'Save')] ")
    protected WebElement elmntSavebtn;

    public String elmntModule = new StringBuilder()
            .append("//span[contains(text(),'")
            .append("<<NAME>>")
            .append("')]").toString();

    public String elmntSecureMessages = new StringBuilder()
            .append("//span[contains(text(),'")
            .append("<<NAME>>")
            .append("')]").toString();



    public String MobilelmntModule = new StringBuilder()
            .append("//a[contains(text(),'")
            .append("<<NAME>>")
            .append("')]").toString();


    @FindBy(xpath = "//span[contains(text(),'Systems Menu')]/following::mat-icon[contains(@class,'mat-icon notranslate dd')]")
    protected WebElement elmtSystemsMenu;

    @FindBy(xpath = "//span[contains(text(),'Setup Modules')]")
    protected WebElement elmtSecureMessaging;

    @FindBy(xpath = "//span[contains(text(),'Setup Online Payments')]")
    protected WebElement elmtSetupOnlinePayments;

    @FindBy(xpath = "//mat-icon[text()='menu']")
    protected WebElement elmtMobileMenu;

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    @FindAll({
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome,')]//span[contains(text(),'Harry Harry!')]"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Peter')]"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Auto Autochrisc1')]")

    })
    protected WebElement txtPatientWelcomePage;

    @FindBy(xpath = "(//span[contains(text(),'Setup Modules')]//following::mat-icon)[1]")
    protected WebElement elmtSystemsMenuExpandIcon;

    @FindBy(xpath = "//img[@src='/assets/themes/app/MMH-logo.svg']")
    protected WebElement ProviderManageMyHealthLogo;

    @FindBy(xpath = "//a[@class='navbar-brand']")
    protected WebElement elmtMMHLogo;


    @FindAll({
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome,')]//span[contains(text(),' Timprefer!')]"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Gp2White')]"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Barry')]"),
            // LIVE-OBSERVED: the vm09gp1 (Alex) provider dashboard renders
            // <h1>Welcome <span> Dr. Gp1</span></h1> on the UAT portal.
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Gp1')]")
    })
    protected WebElement txtProviderPortalWelcomePage;


    @FindAll({
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome,')]//span[contains(text(),'Harry Harry!')]"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Auto Autochrisc1')]"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Peter')]")
    })
    protected WebElement txtHarryHarryWelcome;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Dashboard')]")
    protected WebElement elmntDashboard;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Your session is about to expire!')]")
    protected WebElement elmntLogoutPopup;

    @FindBy(how = How.XPATH, using = "//button[contains(text(),'Yes, Keep Working')]")
    protected WebElement elmntLogoutPopupButton;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'SIGN OUT')]")
    protected WebElement btnExitApp;

    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'Provider Login')])[1]")
    protected WebElement txtProviderPortal;

    @FindBy(how = How.XPATH, using = "(//img[@alt='ManageMyHealth'])[1]")
    protected WebElement elmntMMHLogo;
    @FindBy(how = How.XPATH, using = "(//div[contains(text(),'Sign out')])[1]")
    protected WebElement elmntLogOut;
    @FindBy(how = How.XPATH, using = "//mat-icon[text()='exit_to_app']")
    protected WebElement elmntMobileLogOut;
    @FindBy(xpath = "//span[contains(text(),'Repeat Prescriptions')]")
    protected WebElement elmtRepeatScriptSettings;

    @FindBy(xpath = "//span[contains(text(),'SMS Credit')]")
    protected WebElement elmtSMSCreditFacility;

    @FindBy(xpath = "//button//span[contains(text(),'Edit')]")
    protected WebElement btnEditInRRPSettings;

    @FindBy(xpath = "//h1[contains(text(),'Repeat Script Settings')]")
    protected WebElement txtRepeatScriptSettings;

    @FindBy(xpath = "//a[contains(text(),'RRP Script Instructions Settings')]")
    protected WebElement txtRRPScriptInstructionsSettings;

    @FindBy(xpath = "(//h3[contains(text(),'RRP Script Instructions Settings')])[1]")
    protected WebElement txtRRPScriptInstructionsSettingsheader;

    @FindBy(xpath = "//h1[contains(text(),'Setup Services')]")
    protected WebElement txtSetupServicesheader;

    @FindBy(how = How.XPATH, using = "//input[@data-placeholder='Email Address' or @data-placeholder='Email address']")
    protected WebElement txtBoxEmail;

    @FindBy(how = How.XPATH, using = "//input[@data-placeholder='Password']")
    protected WebElement txtBoxPassword;

    @FindBy(how = How.XPATH, using = "//span[text()='Login']")
    protected WebElement betaLoginBtn;
    @FindBy(how = How.XPATH, using = "//span[text()='Sign in']")
    protected WebElement SignInBtn;

    @FindBy(how = How.XPATH, using = "(//*[contains(text(),'My Home page') or contains(text(),'Welcome,') or contains(text(),'Start managing your health, today')])[1]")
    protected WebElement elmntVerifyHomePage;

    @FindBy(how = How.XPATH, using = "//div[@class='appVersion']/small")
    protected WebElement txtAppVersion;



    @FindAll({
            @FindBy(how = How.XPATH, using = "//input[@type='email']"),
            @FindBy (how = How.XPATH, using = "//input[@id='UserName']")
    })
    protected WebElement elmntUserName;

    @FindAll({
            @FindBy(how = How.XPATH, using = "//input[@id='EncrySecuredPassword']"),
            @FindBy(how = How.XPATH, using = "//input[@type='password']")
    })
    protected WebElement elmntPassword;

    @FindAll({
            @FindBy(how = How.XPATH, using = "//span[text()='LOGIN']"),
            @FindBy(how = How.XPATH, using = "//span[text()='Sign in']")
    })
    protected WebElement elmntLoginBtn;



    @FindBy (how = How.XPATH, using = "//span[text()='Tim!']")
    protected WebElement elmntTim;

    @FindBy (how = How.XPATH, using = "//span[text()='Systems Menu']")
    protected WebElement elmntSystemMenu;

    @FindBy (how = How.XPATH, using = "//span[text()='Appointment Settings']")
    protected WebElement elmntAppointmentSettings;

    @FindBy (how = How.XPATH, using = "//div[text()='Appointment Message']")
    protected WebElement elmntAppointmentMessage;

    @FindBy (how = How.XPATH, using = "//span[text()='Appointments']")
    protected WebElement elmntAppointments;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Appointment Settings')]")
    protected WebElement elmntAppointmentSettingHeader;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Appointment Message')]")
    protected WebElement elmntAppointmentMessageHeader;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Sign Up')] | //span[contains(text(),'sign up')] | //a[contains(text(),'Sign Up')]")
    protected WebElement elmntPatientSignUp;

    // LIVE-OBSERVED (21-Dec-2026, feature 24 re8): 9.3.7 sign-up heading reads 'Hi! Tell us a bit about yourself' (no full stop).
    @FindBy(how = How.XPATH, using = "//*[self::h1 or self::h2 or self::h3 or self::h4][contains(normalize-space(.),'Tell us a bit about you')]")
    protected WebElement elmntVerifySelfRegistrationPage;

    @FindBy(how = How.XPATH, using = "//input[contains(@formcontrolname,'search')] | //input[contains(@placeholder,'Search')]")
    protected WebElement elmntSignUpLocationSearch;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Edit')]")
    protected WebElement elmntAppointmentSettingEditButton;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Appointment Settings')]")
    protected WebElement txtAppointmentSettingHeader;

    @FindBy(how = How.XPATH, using = "//span[text()='Appointment Settings']")
    protected WebElement elmntAppointmentSetting;

    @FindBy (how = How.XPATH, using = "//span[contains(text(),'Appointment Message')]")
    protected WebElement elmntAppoitmentMssgHeading;

    @FindBy (how = How.XPATH, using = "//*[contains(text(),'Home')and contains(text(),'My Home page') or contains(text(),'Start managing your health today')]")
    protected WebElement verifyPatientHomePage;

    @FindBy (how = How.XPATH, using = "//span[text()='Appointments']")
    protected WebElement elmntAppointment;

    @FindBy (how = How.XPATH, using = "//span[contains(text(),'BOOK APPOINTMENT')]")
    protected WebElement elmntBookAppointment;

    @FindBy (how = How.XPATH, using = "//span[contains(text(),'BOOK APPOINTMENT')]/i")
    protected WebElement elmntPatientBookAppointment;

    // ------------------------------------------------------------------
    // Configure Services navigation locators (intent i038).
    // Every locator below is quoted from a captured UAT DOM dump under
    // Seleinum4\target\. The dump filename is part of each comment and is
    // repeated in the helpers' failure messages. If one of these controls
    // stops matching, fix it from a fresh dump - never guess a replacement.
    // ------------------------------------------------------------------

    // DUMP: diag-stage1-dashboard.html - <a class="navbar-brand" style="cursor: pointer;">
    // LIVE-OBSERVED: the provider sidebar only renders after this MMH logo is clicked.
    @FindBy(xpath = "//a[contains(@class,'navbar-brand')]")
    protected WebElement elmntProviderNavbarBrand;

    // DUMP: diag-stage2-setup-modules.html - <a class="menu-header" ...><i ...></i><span>Setup Modules</span>
    @FindBy(xpath = "//span[normalize-space()='Setup Modules']")
    protected WebElement elmntSetupModulesMenu;

    // DUMP: diag-stage2-setup-modules.html - <a class="test-anchor" href="/settings/appointment-settings">
    // This sidebar link IS the Appointment Settings page. There is no
    // //span[text()='Appointment Settings'] sidebar entry (0 occurrences in that dump).
    @FindBy(xpath = "//a[@href='/settings/appointment-settings']")
    protected WebElement elmntAppointmentsSettingsLink;

    // DUMP: diag-stage3-appointments.html - <h1 class="view-info">Appointment Settings</h1>
    @FindBy(xpath = "//h1[contains(@class,'view-info') and normalize-space()='Appointment Settings']")
    protected WebElement elmntAppointmentSettingsHeading;

    // DUMP: diag-stage1-dashboard.html - <h1>Welcome <span></span><!----><span style="word-wrap: break-word;"> Dr. Gp1</span></h1>
    // The live provider dashboard has NO comma after "Welcome" and contains no
    // "My Home page" text, so the legacy //*[contains(text(),'Welcome,')] check never matched.
    @FindBy(xpath = "//h1[contains(normalize-space(),'Welcome')]")
    protected WebElement elmntProviderDashboardWelcomeHeading;

    // DUMP: diag-stage3-appointments.html - <mat-select role="combobox" formcontrolname="healthCenter" ... aria-disabled="false">
    // The select is directly enabled; no Edit click is needed before selecting.
    @FindBy(xpath = "//mat-select[@formcontrolname='healthCenter']")
    protected WebElement elmntHealthCentreSelect;

    // DUMP: diag-hc-2.html - <button class="... btn-primary-rect ..."><span class="mdc-button__label"><span>CONFIGURE SERVICES</span></span></button>
    // Rendered only when the health centre is "Rainbow Medical Centre".
    @FindBy(xpath = "//button[.//span[normalize-space()='CONFIGURE SERVICES']]")
    protected WebElement elmntConfigureServicesButton;

    // DUMP: diag-hc-2.html - 11th <div role="tab" aria-posinset="11"><span class="mdc-tab__text-label">Configure Services</span>
    // Fallback entry point only: the tab group paginates, so the tab can be scrolled out of view.
    @FindBy(xpath = "//div[@role='tab'][.//span[contains(@class,'mdc-tab__text-label') and normalize-space()='Configure Services']]")
    protected WebElement elmntConfigureServicesTab;

    // DUMP: diag-hc-2.html - <mat-slide-toggle id="mat-mdc-slide-toggle-8"><button role="switch" aria-checked="true" disabled="">
    //   ...</button></mat-slide-toggle><span class="m-l-5">Enable Service Based Appointments</span>
    // The toggle has no formcontrolname; for Rainbow it is checked AND disabled,
    // and the Appointment Settings page has no Save button and no save toast.
    @FindBy(xpath = "//span[normalize-space()='Enable Service Based Appointments']/preceding::mat-slide-toggle[1]//button[@role='switch']")
    protected WebElement elmntServiceBasedAppointmentsSwitch;

    // DUMP: diag-hc-options.html - <div role="listbox" class="mat-mdc-select-panel ..." id="mat-select-1-panel">
    protected static final String strHealthCentrePanelSelector = "div.mat-mdc-select-panel[role='listbox']";

    // DUMP: diag-hc-options.html - <mat-option ...><span class="mdc-list-item__primary-text"> Rainbow Medical Centre </span>
    // Option text is padded by Angular -> compare with trim(), never with a literal text()= XPath.
    protected static final String strHealthCentreOptionSelector = "//div[contains(@class,'cdk-overlay')]//mat-option";

    // DUMP: diag-cs-final.html - <h1 class="view-info"> Configure Services </h1>
    protected static final String strConfigureServicesHeadingXpath =
            "//h1[contains(@class,'view-info') and normalize-space()='Configure Services']";

    // Dump filenames used in failure messages so every broken locator names its evidence.
    protected static final String strDumpProviderDashboard = "diag-stage1-dashboard.html";
    protected static final String strDumpSetupModules = "diag-stage2-setup-modules.html";
    protected static final String strDumpAppointmentSettings = "diag-stage3-appointments.html";
    protected static final String strDumpHealthCentreOptions = "diag-hc-options.html";
    protected static final String strDumpRainbowAppointmentSettings = "diag-hc-2.html";
    protected static final String strDumpConfigureServicesPage = "diag-cs-final.html";




    public boolean navigateToRepeatScriptFeeMessageSettings(String strName) {
        boolean blResult = false;
        try {
            jsScrollIntoView(elmtRepeatScriptSettings);
            waitForElement(elmtRepeatScriptSettings);
            jsClick(elmtRepeatScriptSettings);
//            WebElement element = driver.findElement(By.xpath(elmntModule.replace("<<NAME>>",strName)));
//            System.out.println("element ::"+element);
//            jsScrollIntoView(element);
//            waitForElement(element);
//            jsClick(element);
//            waitForElement(txtRRPScriptInstructionsSettingsheader);
//            takeScreenshot(driver);
//            blResult =verifyElement(txtRRPScriptInstructionsSettingsheader);
            blResult=true;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public void enterEmailForBeta(String strEmail) {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForSeconds(3);
        if (verifyElement(txtBoxEmail)) {
            waitForSeconds(3);
            waitForElementClickable(txtBoxEmail);
            enterValue(txtBoxEmail, strEmail);
        }
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForSeconds(3);
        if (!verifyElement(txtBoxEmail)) {
            System.out.println("User here in home page");
        }

    }

    public void enterPasswordForBeta(String strPassword) {
        if (verifyElement(txtBoxPassword)) {
            waitForElementClickable(txtBoxPassword);
            enterValue(txtBoxPassword, strPassword);
        }
        if (!verifyElement(txtBoxPassword)) {
            System.out.println("User here in home page");
        }

    }
    public void Providervisit() {
        int WindowsCount = driver.getWindowHandles().size();
        System.out.println("===============>WindowsCount::" + WindowsCount);
        if (WindowsCount == 2) {
            focusWindow(1);
            visit(TestDataUtil.getValue("&URL&"));
        }

    }
    public boolean clickproviderLoginButton() {
        boolean blResult = false;
        try {
            int WindowsCount = driver.getWindowHandles().size();
            System.out.println("===============>WindowsCount::" + WindowsCount);
            if (WindowsCount == 2) {
                focusWindow(1);
                waitForElement(betaLoginBtn);
                click(betaLoginBtn);
                blResult = true;
            }
        } catch (Exception e) {

        }
        return blResult;
    }

    public void clickSignInButton() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        if (verifyElement(SignInBtn)) {
            waitForElement(SignInBtn);
            jsClick(SignInBtn);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        } else if (!verifyElement(SignInBtn)) {
            System.out.println("user already in the home page");
        }
    }

    public boolean verifyHomePageOfMMHPortal() {
        waitForSeconds(2);
        if (verifyElement(txtAppVersion)) {
            strAppVersion = txtAppVersion.getText();
            System.out.println("TxtAPPVersion ::" + strAppVersion);


            try (FileWriter writer = new FileWriter("src/test/resources/env.properties")) {
                writer.write("APP_VERSION=" + strAppVersion + "\n");
                System.out.println("env.properties file created with APP_VERSION=" + strAppVersion);

            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        Capabilities cap = ((RemoteWebDriver) driver).getCapabilities();
        strBrowserName = cap.getBrowserName();
        strBrowserVersion = (String) cap.getCapability("browserVersion"); // Updated line
        try {
            strSystemName = InetAddress.getLocalHost().getHostName();
        } catch (UnknownHostException e) {
            e.printStackTrace();
        }
//        takeScreenshot(driver);
        return verifyElement(elmntVerifyHomePage);
    }



    public boolean navigateToMobileRepeatScriptFeeMessageSettings(String strName) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmtRepeatScriptSettings);
            waitForElement(elmtRepeatScriptSettings);
            jsClick(elmtRepeatScriptSettings);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement element = driver.findElement(By.xpath(MobilelmntModule.replace("<<NAME>>",strName)));
            System.out.println(">>>>>>>>>element"+element);
            jsScrollIntoView(element);
            waitForElement(element);
//            waitForElementClickable(element);
            click(element);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
//waitForElement(txtRRPScriptInstructionsSettingsheader);
//           click(txtRRPScriptInstructionsSettingsheader);
            waitForElement(txtRRPScriptInstructionsSettings);
            takeScreenshot(driver);
            blResult =verifyElement(txtRRPScriptInstructionsSettings);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

//    public boolean clickSystemMenu() {
//        boolean blResult = false;
//        try {
//            waitForElementDisappear(driver,By.xpath(elmntSpinner));
//            waitForSeconds(2);
//            waitForElementClickable(elmtSystemsMenu);
//            System.out.println("Systems Menu is available to click");
//            jsScrollIntoView(elmtSystemsMenu);
//            jsClick(elmtSystemsMenu);
//            waitForSeconds(1);
//            jsScroll();
//            if(!verifyElement(elmtRepeatScriptSettings)){
//                click(elmntSystemMenu);
//            }
//            waitForElement(elmtRepeatScriptSettings);
//            blResult =verifyElement(elmtRepeatScriptSettings);
//        } catch (Exception e) {
//            System.out.println("Failed to click System Menu >>> :: ");
//            e.printStackTrace();
//        }
//        return blResult;
//    }

//    public boolean clickSystemMenu() {
//        boolean blResult = false;
//        try {
//            waitForElementDisappear(driver,By.xpath(elmntSpinner));
//            jsScrollIntoView(elmtSystemsMenu);
//            waitForSeconds(2);
//            waitForElementClickable(elmtSystemsMenu);
//            System.out.println("Systems Menu is available to click");
//            jsClick(elmtSystemsMenu);
//            jsScrollIntoView(elmtRepeatScriptSettings);
//            System.out.println("scrolled ");
//            if (!verifyElement(elmtRepeatScriptSettings)){
//                click(elmntSystemMenu);
//            }
//            jsScrollIntoView(elmtRepeatScriptSettings);
//            blResult = verifyElement(elmtRepeatScriptSettings);
//        } catch (Exception e) {
//            System.out.println("Failed to click System Menu >>> :: ");
//            e.printStackTrace();
//        }
//        return blResult;
//    }

    public boolean clickMobileSystemMenu() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmtMobileMenu);
            jsClick(elmtMobileMenu);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            jsScrollIntoView(elmtSystemsMenu);
            waitForSeconds(2);
            waitForElementClickable(elmtSystemsMenu);
            System.out.println("Systems Menu is available to click");
            jsClick(elmtSystemsMenu);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmtRepeatScriptSettings);
            System.out.println("scrolled ");
            if (!verifyElement(elmtRepeatScriptSettings)){
                click(elmntSystemMenu);
            }
            jsScrollIntoView(elmtRepeatScriptSettings);
            blResult = verifyElement(elmtRepeatScriptSettings);
        } catch (Exception e) {
            System.out.println("Failed to click System Menu >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean navigateToRepeatScriptSettings(String strName) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmtRepeatScriptSettings);
            click(elmtRepeatScriptSettings);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // LIVE-OBSERVED: "Repeat Prescriptions" now opens /settings/rrp-settings directly; the settings tab
            // renders a few seconds later, so wait for it instead of looking it up immediately.
            By settingsTab = By.xpath(elmntModule.replace("<<NAME>>", strName));
            if (waitForElementToAppear(driver, settingsTab, 30) && !isElementDisplayed(txtRepeatScriptSettings, 2)) {
                WebElement element = driver.findElement(settingsTab);
                jsScrollIntoView(element);
                jsClick(element);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
            }
            waitForElement(txtRepeatScriptSettings);
//            takeScreenshot(driver);
            blResult = verifyElement(txtRepeatScriptSettings);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean navigateToMobileRepeatScriptSettings(String strName) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmtRepeatScriptSettings);
            click(elmtRepeatScriptSettings);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement element = driver.findElement(By.xpath(MobilelmntModule.replace("<<NAME>>", strName)));
            System.out.printf(">>>>>element"+element);
            jsScrollIntoView(element);
            waitForElement(element);
            jsClick(element);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtRepeatScriptSettings);
            takeScreenshot(driver);
            blResult = verifyElement(txtRepeatScriptSettings);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public void clickEditButton() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForElement(btnEditInRRPSettings);
        jsScrollIntoView(btnEditInRRPSettings);
        jsClick(btnEditInRRPSettings);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        System.out.println("==========================================================");
        waitForElementDisappear(driver, By.xpath("//button//span[contains(text(),'Edit')]"));
    }

    public boolean clickSystemMenuExpandIcon() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmtSystemsMenuExpandIcon);
            waitForElement(elmtSystemsMenuExpandIcon);
            waitForElementClickable(elmtSystemsMenuExpandIcon);
            click(elmtSystemsMenuExpandIcon);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(ProviderManageMyHealthLogo);
            click(ProviderManageMyHealthLogo);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(ProviderManageMyHealthLogo);
            blResult =verifyElement(ProviderManageMyHealthLogo);

        } catch (Exception e) {
            System.out.println("Failed to click Provider ManageMyHealth Logo >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean  navigateToProviderHomepage() {
        boolean blResult = false;
        try{

        if (isProviderDashboardDisplayed()) {
            waitForElement(elmtMMHLogo);
            waitForElementClickable(elmtMMHLogo);
            jsClick(elmtMMHLogo);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = isProviderDashboardDisplayed();
        }
            if (!isProviderDashboardDisplayed()){
                focusWindow(1);
//                if (verifyElement(elmntLogoutPopup)){
//                    click(elmntLogoutPopupButton);
//                }
                System.out.println("Successfully switch to doctor portal");
                waitForElement(elmtMMHLogo);
                waitForElementClickable(elmtMMHLogo);
                jsClick(elmtMMHLogo);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
              waitForElement(elmntProviderDashboardWelcomeHeading);
                blResult=isProviderDashboardDisplayed();
            }
        } catch (Exception e) {
            System.out.println("Cannot Successfully switch to doctor portal");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * True when the provider dashboard (or another signed-in home page) is on screen.
     * <p>
     * The legacy check keyed on "Welcome," / "My Home page" and never matched the
     * live provider dashboard. DUMP: diag-stage1-dashboard.html renders
     * {@code <h1>Welcome <span></span><span> Dr. Gp1</span></h1>} - no comma, and no
     * "My Home page" text anywhere in the dump - so the check is now the dump-traced
     * "h1 containing Welcome" plus the historic account-name locator as a fallback.
     */
    private boolean isProviderDashboardDisplayed() {
        return verifyElement(elmntProviderDashboardWelcomeHeading) || verifyElement(txtProviderPortalWelcomePage);
    }

    public boolean launchPatientUrl() {
        boolean blresult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
                int WindowsCount = driver.getWindowHandles().size();
                System.out.println(">>>>>>>>>WindowsCount : :" + WindowsCount);
                if (WindowsCount == 2) {
                    waitForElementDisappear(driver, By.xpath(elmntSpinner));
                    focusWindow(2);
                    if (verifyElement(txtProviderPortalWelcomePage)) {
//                        waitForElement(elmntDashboard);
//                        click(elmntDashboard);
                        driver.manage().deleteAllCookies();
                        System.out.println("user here in patient portal homepage");
                    } else {

//                        System.out.println("Else Part ::::::Window Count 2");
                        driver.manage().deleteAllCookies();
                        visit(TestDataUtil.getValue("&URL&"));

                    }

                }
                if (WindowsCount == 1) {
                    ((JavascriptExecutor) driver).executeScript("window.open()");
                    ArrayList<String> tabs = new ArrayList<String>(driver.getWindowHandles());
                    driver.switchTo().window(tabs.get(1));
                    visit(TestDataUtil.getValue("&URL&"));
                    waitForSeconds(4);
                    int WindowsCounts = driver.getWindowHandles().size();
                    System.out.println("===============>WindowsCount::" + WindowsCounts);
                    if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
                        if (verifyElement(txtProviderPortalWelcomePage)) {
                            waitForElement(elmntLogOut);
                            jsClick(elmntLogOut);
                            waitForSeconds(2);
                            visit(TestDataUtil.getValue("&URL&"));
                        }

                    }
                    if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
                        if (verifyElement(txtProviderPortalWelcomePage)) {
                            waitForElementClickable(elmntMobileLogOut);
                            jsClick(elmntMobileLogOut);
                            waitForSeconds(2);
                            visit(TestDataUtil.getValue("&URL&"));
                        }

                    }
                    if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
                        if (verifyElement(txtProviderPortalWelcomePage)) {
                            waitForElementClickable(elmntMobileLogOut);
                            jsClick(elmntMobileLogOut);
                            waitForSeconds(2);
                            visit(TestDataUtil.getValue("&URL&"));
                        }
                    }


                }



            blresult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean clickLogin() {
        boolean blresult = false;
        try{
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            if (verifyElement(elmntloginbtn)) {
            waitForElement(elmntloginbtn);
                jsClick(elmntloginbtn);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                refreshPage();
                blresult = true;
            }
            if (!verifyElement(elmntloginbtn)){
                System.out.println("user here in home page");
                blresult = true;

            }
        }catch (Exception e){
            System.out.println("user here in Patient Home Page");
            blresult = true;

        }
        return blresult;
    }
    public boolean clickSaveButton() {
        boolean blresult = false;
        try{

            jsScrollIntoView(elmntSavebtn);
            waitForElement(elmntSavebtn);
            waitForElementClickable(elmntSavebtn);
            click(elmntSavebtn);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = true;
        }catch (Exception e){
            System.out.println("save Button is Not Clicked");
            e.printStackTrace();
        }
        return blresult;
    }









    public boolean launchProviderUrl() {
        boolean blresult = false;
        try {
            visit(TestDataUtil.getValue("&URL&"));
            blresult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blresult;
    }


    public boolean switchToProviderTab() {
        boolean blResult = false;
        try {
            focusWindow(1);
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }


    public boolean switchToPatientTab() {
        boolean blResult = false;
        try {
            // The patient login now reuses the single browser window (see HomePage.clickBetaLoginButton),
            // so a second tab only exists for older flows; otherwise the current window is the patient one.
            if (driver.getWindowHandles().size() > 1) {
                focusWindow(2);
            } else {
                System.out.println("Single window - patient portal is already in the current window");
            }
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean MMHLogin(String strUserName,String strPassword){
        boolean blresult = false;
        try{
            waitForElementDisappear(driver, By.xpath("//mat-progress-spinner[@role='progressbar']"));
            waitForElementClickable(elmntUserName);
            enterValue(elmntUserName,strUserName);
            waitForElementDisappear(driver, By.xpath("//mat-progress-spinner[@role='progressbar']"));
            enterValue(elmntPassword,strPassword);
            waitForElementDisappear(driver, By.xpath("//mat-progress-spinner[@role='progressbar']"));
            waitForElementClickable(elmntLoginBtn);
            click(elmntLoginBtn);
            waitForElementDisappear(driver, By.xpath("//mat-progress-spinner[@role='progressbar']"));
            blresult = true;

        }catch (Exception e){
            e.printStackTrace();
        }
        return blresult;
    }


    public boolean verifyProviderHomePage(){
        boolean blresult = false;
        try{
            refreshPage();
            waitForElementDisappear(driver, By.xpath("//mat-progress-spinner[@role='progressbar']"));
            waitForElement(elmntTim);
            blresult = verifyElement(elmntTim);
        }catch (Exception e){
            e.printStackTrace();
        }
        return blresult;
    }



//    public boolean clickAppointmentMessage(){
//        boolean blresult = false;
//        try{
//            jsScrollIntoView(elmntAppointments);
//            waitForElement(elmntAppointments);
//
//            jsClick(elmntAppointments);
//            waitForElementDisappear(driver, By.xpath(elmntSpinner));
//            jsScrollIntoView(elmntAppointmentMessage);
//            waitForElementClickable(elmntAppointmentMessage);
//            jsClick(elmntAppointmentMessage);
//            waitForElementDisappear(driver, By.xpath(elmntSpinner));
//            blresult = verifyElement(elmntAppoitmentMssgHeading);
//        }catch (Exception e){
//            System.out.println("Failed to click Appointment Messages >>> :: ");
//        }
//        return  blresult;
//    }


    public boolean verifyPatientHomePage(){
        boolean blresult = false;
        try{
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(verifyPatientHomePage);
            blresult = verifyElement(verifyPatientHomePage);
            takeScreenshot(driver);
        }catch (Exception e){
            System.out.println("Failed to Verify Patient HomePage >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }


    public boolean clickAppointmentMenu(){
        boolean blresult = false;
        try{
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementClickable(elmntAppointment);
            jsClick(elmntAppointment);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = true;
        }catch (Exception e){
            System.out.println("Failed to Click Appointment Menu >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean clickPatientBookAppointment(){
        boolean blresult = false;
        try{
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementClickable(elmntAppointment);
            jsClick(elmntAppointment);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntPatientBookAppointment);
            jsClick(elmntPatientBookAppointment);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blresult = true;
        }catch (Exception e){
            System.out.println("Failed to Click Patient Book Appointment >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }


    public boolean clickBookAppointment(){
        boolean blresult = false;
        try{
            if(verifyElement(elmntBookAppointment)){
                waitForElementClickable(elmntBookAppointment);
                jsClick(elmntBookAppointment);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
            }else {
                waitForElementClickable(elmntAppointment);
                click(elmntAppointment);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForElementClickable(elmntBookAppointment);
                click(elmntBookAppointment);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
            }

            blresult = true;
        }catch (Exception e){
            System.out.println("Failed to Click Book Appointment >>> :: ");
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean navigateToHomePage() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            if (isElementDisplayed(txtProviderPortalWelcomePage)) {
                verifyElement(elmntDashboard);
                waitForElementClickable(elmntDashboard);
                jsClick(elmntDashboard);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForElement(txtProviderPortalWelcomePage);
                blResult = verifyElement(txtProviderPortalWelcomePage);
            }else {
                jsScrollIntoView(elmntDashboard);
                waitForElementClickable(elmntDashboard);
                jsClick(elmntDashboard);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                refreshPage();
                blResult =verifyElement(txtProviderPortalWelcomePage);
            }

        } catch (Exception e) {
            System.out.println("User not Navigated to Patient Portal");

            e.printStackTrace();
        }
        return blResult;
    }

    public boolean navigateToHarryHarryHomePage() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntDashboard);
            waitForElement(elmntDashboard);
            jsClick(elmntDashboard);
            if (verifyElement(txtHarryHarryWelcome)) {
                verifyElement(elmntDashboard);
                waitForElementClickable(elmntDashboard);
                jsClick(elmntDashboard);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForElement(txtHarryHarryWelcome);
                blResult = verifyElement(txtHarryHarryWelcome);
            }else {
                focusWindow(2);
                jsScrollIntoView(elmntDashboard);
                waitForElementClickable(elmntDashboard);
                jsClick(elmntDashboard);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                refreshPage();
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                blResult =verifyElement(txtHarryHarryWelcome);
            }

        } catch (Exception e) {
            System.out.println("User not Navigated to Patient Portal");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickProviderLogoutButton() {
        boolean isVerified = false;
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            jsScrollIntoView(elmntDashboard);
            waitForElement(elmntDashboard);
            jsClick(elmntDashboard);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntDashboard);
            click(elmntDashboard);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // Current UI renders "Sign out" as a div; older builds used a "SIGN OUT" span.
            if (verifyElement(btnExitApp)) {
                jsClick(btnExitApp);
            } else {
                waitForElement(elmntLogOut);
                jsClick(elmntLogOut);
            }
            // Signed out once the provider Dashboard menu is gone and a login entry point shows.
            try {
                new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(20)).until(
                        org.openqa.selenium.support.ui.ExpectedConditions.or(
                                org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf(txtProviderPortal),
                                org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(
                                        By.xpath("//span[text()='Sign in']"))));
                isVerified = true;
            } catch (TimeoutException e) {
                System.out.println("Provider sign-out did not reach a login page >>> :: " + driver.getCurrentUrl());
            }

        }
        return isVerified;
    }

    public boolean clickMMHLogo() {
        boolean isVerified = false;
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            takeScreenshot(driver);
            waitForElement(elmntMMHLogo);
            click(elmntMMHLogo);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtProviderPortal);
            isVerified = verifyElement(txtProviderPortal);
        }

        return isVerified;
    }

    public boolean clickSecureMessaging() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            // LIVE-OBSERVED: right after login the dashboard can sit behind the full-page MMH loader for
            // well over 10s with an empty sidebar; wait for the Dashboard entry before using it.
            waitForElementToAppear(driver, By.xpath("//span[contains(text(),'Dashboard')]"), 45);
            jsScrollIntoView(elmntDashboard);
            waitForElement(elmntDashboard);
            click(elmntDashboard);
            waitForSeconds(3);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            jsScrollIntoView(elmtSecureMessaging);
            waitForSeconds(2);
            waitForElementClickable(elmtSecureMessaging);
            System.out.println("Systems Menu is available to click");
            jsClick(elmtSecureMessaging);
            jsScrollIntoView(elmtRepeatScriptSettings);
            System.out.println("scrolled ");
//            takeScreenshot(driver);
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
    public boolean navigateToSecureMessages(String strName) {
        boolean blResult = false;
        try {
            WebElement element = driver.findElement(By.xpath(elmntSecureMessages.replace("<<NAME>>",strName)));
            jsScrollIntoView(element);
            waitForElement(element);
            click(element);
            waitForElement(txtSetupServicesheader);
            takeScreenshot(driver);
            blResult =verifyElement(txtSetupServicesheader);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }
    public boolean clickSetupOnlinePayments() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            jsScrollIntoView(elmtSetupOnlinePayments);
            waitForSeconds(2);
            waitForElementClickable(elmtSetupOnlinePayments);
            System.out.println("Systems Menu is available to click");
            jsClick(elmtSetupOnlinePayments);
            jsScrollIntoView(elmtSMSCreditFacility);
            System.out.println("scrolled ");
            takeScreenshot(driver);
            if (!verifyElement(elmtSMSCreditFacility)){
                click(elmtSetupOnlinePayments);
            }
            jsScrollIntoView(elmtSMSCreditFacility);
            blResult = verifyElement(elmtSMSCreditFacility);
        } catch (Exception e) {
            System.out.println("Failed to click Secure Messages >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickAppointmentSetting() {
        boolean blresult = false;
        try {
            // LIVE-PROVEN nav (scout fact f129, section 1.g): the sidebar must be
            // opened first, then the "Appointments" link leads straight to the
            // Appointment Settings page. There is no //span[text()='Appointment
            // Settings'] element and no Edit control to click - the settings form
            // is directly editable once the page loads.
            if (!openSetupModules()) {
                System.out.println("Failed to open Setup Modules before clicking Appointments");
                return false;
            }
            // LIVE-PROVEN (DIAG_24-27 walks + the Playwright walk): clicking the
            // 'Appointments' sidebar span routes to /settings/appointment-settings.
            // The href anchor can remain hidden in the collapsed DOM, so the span
            // is the reliable click target, waited by PRESENCE (load-tolerant 30s).
            WebElement appointmentsItem = new org.openqa.selenium.support.ui.WebDriverWait(driver,
                    java.time.Duration.ofSeconds(30))
                    .until(org.openqa.selenium.support.ui.ExpectedConditions
                            .presenceOfElementLocated(By
                                    .xpath("//span[text()='Appointments']")));
            jsScrollIntoView(appointmentsItem);
            jsClick(appointmentsItem);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // DUMP: diag-stage3-appointments.html - <h1 class="view-info">Appointment Settings</h1>
            WebElement appointmentSettingsHeading = findVisibleOrFail(
                    By.xpath("//h1[contains(@class,'view-info') and normalize-space()='Appointment Settings']"),
                    15, strDumpAppointmentSettings, "h1 'Appointment Settings'");
            System.out.println("Successfully navigated to Appointment Settings");
            // LIVE-OBSERVED (DIAG_25): the SBA toggle and the CONFIGURE SERVICES
            // button render only for the ALEX service-based health centre; the
            // default (Evo_3_46_Dev_HC) is rule-based and shows neither, so
            // every SVC scenario must land on the Rainbow settings form.
            // Fail fast if the workbook key does not resolve - never guess.
            String strSvcHealthCentre = TestDataUtil.getValue("&SVC01_HEALTH_CENTRE&");
            if (strSvcHealthCentre == null || strSvcHealthCentre.trim().isEmpty()
                    || strSvcHealthCentre.trim().startsWith("&")) {
                throw new IllegalStateException(
                        "SVC01_HEALTH_CENTRE key did not resolve from the workbook; refusing to guess a health centre");
            }
            try {
                if (!selectHealthCentre(strSvcHealthCentre)) {
                    System.out.println("Failed to select the service-based health centre");
                    return false;
                }
            } catch (IllegalStateException notOffered) {
                // Features 45/46 sign in as GP2WHITE, whose practice does not have the feature 09 (ALEX)
                // service-based health centre. Keep the practice's own health centre and carry on.
                if (!String.valueOf(notOffered.getMessage()).contains("is not offered")) { throw notOffered; }
                System.out.println(">>> " + strSvcHealthCentre + " is not offered for this login; keeping the current health centre");
                try { driver.findElement(By.tagName("body")).sendKeys(org.openqa.selenium.Keys.ESCAPE); } catch (Exception ignore) { }
            }
            blresult = verifyElement(appointmentSettingsHeading);
        } catch (IllegalStateException e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to open Appointment Settings >>> :: " + e.getMessage());
        }
        return blresult;
    }

    /**
     * Opens the provider sidebar (Setup Modules) and waits for the Appointments link.
     * <p>
     * DUMP: diag-stage1-dashboard.html - the sidebar links are not rendered until the
     * MMH logo {@code <a class="navbar-brand">} is clicked; this is stage 0 of the nav.
     * DUMP: diag-stage2-setup-modules.html - "Setup Modules" is an accordion header whose
     * sub-list holds the Appointments link, so it is only clicked while that link is hidden
     * (clicking an already-expanded header collapses it).
     */
    public boolean openSetupModules() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        WebElement navbarBrand = findVisibleOrFail(By.xpath("//a[contains(@class,'navbar-brand')]"),
                10, strDumpProviderDashboard, "MMH logo (a.navbar-brand) - the provider sidebar only renders after this click");
        jsClick(navbarBrand);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        // LIVE-PROVEN (DIAG_24-27 staged walks): on a fresh login the Setup
        // Modules accordion starts collapsed while the hidden href anchor is
        // ALREADY in the DOM, so that anchor's presence must NOT gate this
        // click. The walks clicked the header unconditionally every time.
        WebElement setupModules = findVisibleOrFail(By.xpath("//span[normalize-space()='Setup Modules']"),
                10, strDumpSetupModules, "sidebar 'Setup Modules' header");
        jsScrollIntoView(setupModules);
        jsClick(setupModules);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        // The expanded accordion renders the Appointments item; wait by
        // PRESENCE with a load-tolerant 30s window (the href anchor can stay
        // hidden, so never require its visibility here).
        new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(30))
                .until(org.openqa.selenium.support.ui.ExpectedConditions
                        .presenceOfElementLocated(By
                                .xpath("//span[text()='Appointments']")));
        System.out.println("Setup Modules is expanded; the Appointments item is present");
        return true;
    }

    /**
     * Selects a health centre on the Appointment Settings page.
     * <p>
     * DUMP: diag-stage3-appointments.html - {@code <mat-select formcontrolname="healthCenter">}.
     * DUMP: diag-hc-options.html - the open panel is
     * {@code <div role="listbox" class="mat-mdc-select-panel">} and the options are
     * {@code <mat-option><span class="mdc-list-item__primary-text"> Rainbow Medical Centre </span>}
     * (the option text is padded by Angular, hence the trim()/equalsIgnoreCase comparison).
     * Selecting "Rainbow Medical Centre" is what makes the CONFIGURE SERVICES button render.
     */
    public boolean selectHealthCentre(String strHealthCentre) {
        if (strHealthCentre == null || strHealthCentre.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "selectHealthCentre needs a health centre name, e.g. \"Rainbow Medical Centre\"");
        }
        String expectedHealthCentre = strHealthCentre.trim();
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        WebElement healthCentreSelect = findVisibleOrFail(By.xpath("//mat-select[@formcontrolname='healthCenter']"),
                15, strDumpAppointmentSettings, "health centre mat-select (formcontrolname='healthCenter')");
        jsScrollIntoView(healthCentreSelect);
        jsClick(healthCentreSelect);
        findVisibleOrFail(By.cssSelector(strHealthCentrePanelSelector), 10, strDumpHealthCentreOptions,
                "health centre option panel (div.mat-mdc-select-panel[role='listbox'])");

        List<WebElement> options = driver.findElements(By.xpath(strHealthCentreOptionSelector));
        WebElement matchingOption = null;
        StringBuilder offeredOptions = new StringBuilder();
        for (WebElement option : options) {
            String optionText = option.getText() == null ? "" : option.getText().trim();
            offeredOptions.append("['").append(optionText).append("'] ");
            if (matchingOption == null && optionText.equalsIgnoreCase(expectedHealthCentre)) {
                matchingOption = option;
            }
        }
        if (matchingOption == null) {
            throw new IllegalStateException("Health centre '" + expectedHealthCentre
                    + "' is not offered by the live select. Options captured in dump "
                    + strDumpHealthCentreOptions + ": " + offeredOptions
                    + "- verify the practice's health centre names instead of guessing one.");
        }
        jsClick(matchingOption);
        waitForElementDisappear(driver, By.cssSelector(strHealthCentrePanelSelector));
        System.out.println("Selected health centre: " + expectedHealthCentre);
        return true;
    }

    /**
     * Opens the Configure Services page from Appointment Settings.
     * <p>
     * DUMP: diag-hc-2.html - the primary entry point is
     * {@code <button class="... btn-primary-rect"><span>CONFIGURE SERVICES</span></button>}, rendered
     * only for "Rainbow Medical Centre". The fallback is the 11th tab
     * {@code <div role="tab"><span class="mdc-tab__text-label">Configure Services</span>}.
     * DUMP: diag-cs-final.html - readiness marker {@code <h1 class="view-info"> Configure Services </h1>}
     * (the CS page is a client-rendered tab swap, so the heading - not a URL change - is awaited).
     */
    public boolean openConfigureServicesButton() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        WebElement entryPoint;
        boolean viaButton;
        if (verifyElement(elmntConfigureServicesButton)) {
            entryPoint = findVisibleOrFail(By.xpath("//button[.//span[normalize-space()='CONFIGURE SERVICES']]"),
                    10, strDumpRainbowAppointmentSettings, "CONFIGURE SERVICES button");
            viaButton = true;
        } else if (verifyElement(elmntConfigureServicesTab)) {
            entryPoint = findVisibleOrFail(
                    By.xpath("//div[@role='tab'][.//span[contains(@class,'mdc-tab__text-label') and normalize-space()='Configure Services']]"),
                    10, strDumpRainbowAppointmentSettings, "'Configure Services' tab");
            viaButton = false;
        } else {
            throw new IllegalStateException("Neither the CONFIGURE SERVICES button nor the "
                    + "'Configure Services' tab is present (dumps " + strDumpRainbowAppointmentSettings
                    + "). Both only render once the health centre is 'Rainbow Medical Centre' - "
                    + "call selectHealthCentre(\"Rainbow Medical Centre\") first.");
        }
        jsScrollIntoView(entryPoint);
        jsClick(entryPoint);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        findVisibleOrFail(By.xpath(strConfigureServicesHeadingXpath), 20, strDumpConfigureServicesPage,
                "h1 'Configure Services'");
        System.out.println("Configure Services opened via " + (viaButton ? "the CONFIGURE SERVICES button"
                : "the Configure Services tab"));
        return true;
    }

    /**
     * Asserts that "Enable Service Based Appointments" is switched on for the selected
     * health centre.
     * <p>
     * DUMP: diag-hc-2.html - the label {@code <span>Enable Service Based Appointments</span>}
     * follows its toggle; the switch is
     * {@code <button role="switch" aria-checked="true" disabled="" ...>}. The toggle has no
     * formcontrolname, and the Appointment Settings page has no Save button and no
     * "Changes Saved Successfully" toast (Save = 0 occurrences in diag-hc-2.html), so the
     * switch state is asserted here instead of saved.
     *
     * @return true when aria-checked is "true"; false when the live switch is off.
     */
    public boolean verifyServiceBasedAppointmentsEnabled() {
        WebElement switchButton = findVisibleOrFail(
                By.xpath("//span[normalize-space()='Enable Service Based Appointments']/preceding::mat-slide-toggle[1]//button[@role='switch']"),
                10, strDumpRainbowAppointmentSettings, "'Enable Service Based Appointments' switch");
        String ariaChecked = switchButton.getAttribute("aria-checked");
        String disabledAttribute = switchButton.getAttribute("disabled");
        boolean enabled = "true".equalsIgnoreCase(ariaChecked);
        System.out.println("Enable Service Based Appointments: aria-checked=" + ariaChecked
                + ", disabled=" + disabledAttribute);
        if (!enabled) {
            System.out.println("WARNING: 'Enable Service Based Appointments' is NOT checked for the "
                    + "selected health centre (aria-checked=" + ariaChecked + ").");
        }
        return enabled;
    }

    /**
     * Waits for a dump-traced element to be present and visible, and fails fast with the
     * dump filename that evidences the locator.
     *
     * @throws IllegalStateException when the element never becomes visible in the timeout
     */
    private WebElement findVisibleOrFail(By by, int intTimeoutSeconds, String strDumpFileName, String strElementDescription) {
        long lngDeadline = System.currentTimeMillis() + (intTimeoutSeconds * 1000L);
        while (System.currentTimeMillis() < lngDeadline) {
            for (WebElement element : driver.findElements(by)) {
                try {
                    if (element.isDisplayed()) {
                        return element;
                    }
                } catch (StaleElementReferenceException e) {
                    // The DOM re-rendered between findElements and isDisplayed; retry until the deadline.
                }
            }
            waitForSeconds(1);
        }
        throw new IllegalStateException("Cannot find " + strElementDescription + " within "
                + intTimeoutSeconds + "s. Locator: " + by + ". Traced to dump " + strDumpFileName
                + " - re-capture the page and fix the locator from the new dump instead of guessing.");
    }

    /* JS visibility: isDisplayed() reports items of a collapsed side-menu group as shown. */
    private WebElement getShownMenuItem(By by) {
        try {
            for (WebElement elmnt : driver.findElements(by)) {
                Object objShown = ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                        "var e=arguments[0], r=e.getBoundingClientRect();"
                                + "var v = e.checkVisibility ? e.checkVisibility({checkOpacity:true, checkVisibilityCSS:true}) : e.offsetParent !== null;"
                                + "return v && r.height > 0 && r.width > 0;", elmnt);
                if (Boolean.TRUE.equals(objShown)) {
                    return elmnt;
                }
            }
        } catch (Exception e) {
            // stale or detached element - treat as not shown
        }
        return null;
    }

    private boolean waitUntilMenuItemShown(By by, int inSeconds) {
        for (int i = 0; i < inSeconds * 2; i++) {
            if (getShownMenuItem(by) != null) {
                return true;
            }
            waitForMillis(500);
        }
        return getShownMenuItem(by) != null;
    }

    private void waitForMillis(long lnMillis) {
        try {
            Thread.sleep(lnMillis);
        } catch (InterruptedException ie) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * LIVE-OBSERVED (19-Dec-2026, UAT 9.3.7): the Appointments group under Setup Modules can be collapsed (or
     * toggled shut by a click), so its sub-item is in the DOM but hidden. Opens the group until the item is shown.
     */
    private boolean openAppointmentsSubMenuItem(By byItem) {
        By bySetupModules = By.xpath("//span[contains(text(),'Setup Modules')]");
        By byAppointments = By.xpath("//span[text()='Appointments']");
        for (int attempt = 1; attempt <= 3; attempt++) {
            if (getShownMenuItem(byItem) != null) {
                return true;
            }
            if (getShownMenuItem(byAppointments) == null) {
                WebElement setup = getShownMenuItem(bySetupModules);
                if (setup != null) {
                    jsScrollIntoView(setup);
                    jsClick(setup);
                    waitUntilMenuItemShown(byAppointments, 5);
                }
            }
            WebElement appointments = getShownMenuItem(byAppointments);
            if (appointments != null) {
                jsScrollIntoView(appointments);
                jsClick(appointments);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitUntilMenuItemShown(byItem, 5);
            }
            System.out.println(">>> Appointments sub-menu attempt " + attempt + " :: item shown=" + (getShownMenuItem(byItem) != null));
        }
        return getShownMenuItem(byItem) != null;
    }

    public boolean clickAppointmentMessage() {
        boolean blresult = false;
        try {
            By byAppointmentMessage = By.xpath("//span[contains(text(),'Appointment Message')]");
            openAppointmentsSubMenuItem(byAppointmentMessage);
            WebElement elmntMenuItem = getShownMenuItem(byAppointmentMessage);
            if (elmntMenuItem == null) {
                elmntMenuItem = elmntAppoitmentMssgHeading;
            }
            jsScrollIntoView(elmntMenuItem);
            jsClick(elmntMenuItem);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            waitForElement(elmntAppointmentMessageHeader);
            verifyElement(elmntAppointmentMessageHeader);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            jsScrollIntoView(elmntAppointmentSettingEditButton);
            waitForElementClickable(elmntAppointmentSettingEditButton);
            jsClick(elmntAppointmentSettingEditButton);
            waitForElementDisappear(driver,By.xpath(elmntSpinner));
            System.out.println("Successfully see the Appointment Setting");
            blresult = verifyElement(elmntAppointmentMessageHeader);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to click Appointment Message >>> :: ");
        }
        return blresult;
    }

    protected String lastSearchedSignUpLocation;
    public boolean openPatientSignUp() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntPatientSignUp);
            jsClick(elmntPatientSignUp);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntVerifySelfRegistrationPage);
            blResult = verifyElement(elmntVerifySelfRegistrationPage);
        } catch (Exception e) {
            System.out.println("Failed to open the patient Sign Up >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Searches the location in the patient Sign Up (Express Registration) form. */
    public boolean searchSignUpLocation(String strLocation) {
        boolean blResult = false;
        try {
            if (strLocation == null || strLocation.trim().isEmpty()) {
                throw new IllegalArgumentException("Missing Sign Up location for the search");
            }
            lastSearchedSignUpLocation = strLocation.trim();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntSignUpLocationSearch);
            enterValue(elmntSignUpLocationSearch, lastSearchedSignUpLocation);
            Keys strSearchKey = Keys.ENTER;
            elmntSignUpLocationSearch.sendKeys(strSearchKey);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to search the Sign Up location >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }


}
