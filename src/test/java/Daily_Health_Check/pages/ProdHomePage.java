package Daily_Health_Check.pages;

import cap.common.BasePage;
import cap.helpers.Constants;
import cap.utilities.TestDataUtil;
import cap.utilities.EmailOtp;
import cap.utilities.WindowsProcessUtil;
import org.openqa.selenium.*;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.testng.Assert;

import java.io.FileWriter;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static cap.utilities.DateUtil.getCurrentDate;
import static cap.utilities.DateUtil.getDate;
import static cap.utilities.SharedDriver.strExecutionNumber;


public class ProdHomePage extends BasePage {

    public ProdHomePage(WebDriver driver) {
        super(driver);
    }

    static Process pb = null;

    public static String strAppVersion;
    public static String strBrowserName;
    public static String strBrowserVersion;
    public static String strSystemName;


    protected String elmntFilterbyAllergiesDrop = new StringBuilder().append("//span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();


    @FindBy(how = How.XPATH, using = "(//h3[text()='Allergies'])[1]")
    protected WebElement headerAllergies;

    @FindBy(how = How.XPATH, using = "(//h3[text()='Immunisations'])[1]")
    protected WebElement headerImmunisatoin;

    @FindBy(how = How.XPATH, using = "(//h3[text()='Conditions'])[1]")
    protected WebElement headerConditions;

    @FindBy(how = How.XPATH, using = "(//h3[text()='Lab Results '])[1]")
    protected WebElement headerLabResults;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Export to PDF')]")
    protected WebElement LabResultsExportToPDF;

    @FindBy(how = How.XPATH, using = "(//h3[text()='Clinician Notes'])[1]")
    protected WebElement headerClinicanNotes;

    @FindBy(how = How.XPATH, using = "(//h3[text()='Recalls'])[1]")
    protected WebElement headerRecalls;


    @FindBy(how = How.XPATH, using = "(//h5[text()='Summary'])[1]")
    protected WebElement headerSummary;

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    @FindBy(how = How.XPATH, using = "(//Span[contains(text(),'LOGIN')])[1]")
    protected WebElement elmntLoginBtn;

    @FindBy(how = How.XPATH, using = "//Span[contains(text(),'Provider Login')]")
    protected WebElement elmntProviderLoginBtn;

    @FindBy(how = How.XPATH, using = "//Span[contains(text(),'Patient Login')]")
    protected WebElement elmntPatientLoginBtn;

    @FindBy(how = How.XPATH, using = "(//Span[contains(text(),'LOGIN')])[2]")
    protected WebElement elmntProviderLogin;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'We have sent a security code to your registered email address')]")
    protected WebElement elmntProviderLoginOTPPage;

    @FindBy(how = How.XPATH, using = "//input[@placeholder='Enter verification code']")
    protected WebElement elmntProviderEnterOTP;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Continue')]")
    protected WebElement elmntProviderOTPContinueButton;

    @FindBy(how = How.XPATH, using = "//h4[contains(text(),'Success!')]//following::p[contains(text(),'Login Successful')]")
    protected WebElement elmntLoginSuccessfulPopup;

    @FindBy(how = How.XPATH, using = "//div[@class='appVersion']/small")
    protected WebElement txtAppVersion;

    @FindBy(how = How.XPATH, using = "(//*[contains(text(),'My Home page') or contains(text(),'Welcome') or contains(text(),'Start managing your health today')])[1]")
    protected WebElement elmntVerifyHomePage;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Dashboard')]")
    protected WebElement elmntDashboard;

    @FindAll({
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome,')]//span[contains(text(),'Harry Harry!')]"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Peter')]"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Auto Autochrisc1')]"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Auto')]"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Chrisc4')]")

    })
    protected WebElement txtPatientWelcomePage;

    @FindAll({
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome,')]//span[contains(text(),'Timprefer!')]"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Barry')]"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Gp2White')]")
    })
    protected WebElement txtProviderWelcome;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Client Sign Up')]")
    protected WebElement elmntClientSignUp;


    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Provider Sign Up')]")
    protected WebElement elmntProviderSignUp;

    @FindBy(how = How.XPATH, using = "//a[@href=\"https://beatingtheblues.co.nz\"]")
    protected WebElement elmntBtBLogo;


    @FindBy(how = How.XPATH, using = "//h1")
    protected WebElement elmntBtBHeaderContent;

    @FindBy(how = How.XPATH, using = "//div[@class='bg-btb-strip-img']")
    protected WebElement elmntBtBHomepageLogo;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Login')]")
    protected WebElement elmntMarketLogin;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Continue with Manage My Health')]")
    protected WebElement elmntMarketContinuewithManageMyHealthText;

    @FindBy(how = How.XPATH, using = "//h4[contains(text(),'Sign In')]")
    protected WebElement elmntSignIn;


    protected String elmntLoginSuccessful = "//h4[contains(text(),'Success!')]//following::p[contains(text(),'Login Successful')]";

    protected String elmntDashboardPage = " //span[contains(text(),'Dashboard')]";

//    protected String elmntBTBDashboard = "//h3[contains(text(),'Helping you get better and stay well')]";

    protected String elmntBTBDashboard = "//h4[text()='Beating the Blues is currently unavailable.']";



    @FindBy(how = How.XPATH, using = "(//div[contains(text(),'Sign out')])[1]")
    protected WebElement elmntLogOut;

    @FindBy(how = How.XPATH, using = "//h4[contains(text(),'Success!')]//following::p[contains(text(),'successfully logged out of Manage My Health')]")
    protected WebElement elmntLogout;

    protected String elmntLogoutSuccess = "//h4[contains(text(),'Success!')]//following::p[contains(text(),'successfully logged out of Manage My Health')]";

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Accept cookies')]")
    protected WebElement elmntSeekMyHealthAcceptCookies;

    protected String elmnAcceptCookies = "//span[contains(text(),'Accept cookies')]";

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'LOGIN')]")
    protected WebElement elmntSeekMyHealthLogin;

    @FindBy(how = How.XPATH, using = "//div[contains(text(),'Login to Manage My Health')]")
    protected WebElement elmntLoginToManageMyHealthText;

    @FindBy(how = How.XPATH, using = "(//img[@src=\"assets/images/MMH-logo.svg\"])[1]")
    protected WebElement elmntSeekMyHealthLogo;


    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Help & Support')]")
    protected WebElement elmntHelpandSupport;

    @FindBy(how = How.XPATH, using = "//div[contains(text(),'Help & Support')]")
    protected WebElement elmntHelpandSupportHeader;

    @FindBy(how = How.XPATH, using = "//div[contains(text(),'Help with Manage My Health')]")
    protected WebElement elmntHelpwithManageMyHealth;

    @FindBy(how = How.XPATH, using = "//span[text()='Manage My Health Virtual Assistant ']")
    protected WebElement elmntManageMyHealthVirtualAssistantHeader;

    @FindBy(how = How.XPATH, using = "//div[text()='Assistant:']")
    protected WebElement elmntAssistant;

    @FindBy(how = How.XPATH, using = "//p[contains(text(),'Hello Peter!')]")
    protected WebElement elmntHelloPeter;

    @FindBy(how = How.XPATH, using = "//p[contains(text(),'Welcome to the Patient Support Assistant.')]")
    protected WebElement elmntWelcometothePatientSupportAssistant;

    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'Seek My Health')])[1]")
    protected WebElement clickSeekMyHealth;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'SIGN OUT')]")
    protected WebElement clickSignOut;


    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Health Marketplace')]")
    protected WebElement clickHealthMarketPlace;


    @FindBy(how = How.XPATH, using = "//button[contains(@aria-controls,'SubscriptionModal-sections')]")
    protected WebElement clickHealthMarketPlaceAddCloseIcon;


    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Beating the Blues')]")
    protected WebElement elmntBeatingtheBlues;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Home')]")
    protected WebElement elmntHome;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Book New Appointment')]")
    protected WebElement VerifyBookNewAppointmentPage;

    @FindBy(how = How.XPATH, using = "//h3[contains(text(),'Health Centre Details')]")
    protected WebElement VerifyHealthCentreDetails;

    @FindBy(how = How.XPATH, using = "//h3[contains(text(),'Alex Prod Loc1')]")
    protected WebElement VerifyAlexProdLoc1;




    public boolean clickMyHealthRecordsOptionFromMenuAllergies(String strdata) {
        boolean blResult = false;
        try {
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
                WebElement elmntEntriesFromHealthCentre = waitForElement(By.xpath(elmntFilterbyAllergiesDrop.replace("<<REPLACEMENT>>", strdata)));
                jsClick(elmntEntriesFromHealthCentre);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(1);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                if (verifyElement(headerAllergies)) {
                    System.out.println("Allergies");
                    blResult = true;
                } else if (verifyElement(headerImmunisatoin)) {
                    System.out.println("Immunisatoin");
                    blResult = true;

                } else if (verifyElement(headerConditions)) {
                    System.out.println("Conditions");
                    blResult = true;

                } else if (verifyElement(headerClinicanNotes)) {
                    System.out.println("ClinicanNotes");
                    blResult = true;

                } else if (verifyElement(headerLabResults)) {
                    System.out.println("Lab Results");
                    blResult = true;
                } else if (verifyElement(headerSummary)) {
                    System.out.println("Summary");
                    blResult = true;
                } else if (verifyElement(headerRecalls)) {
                    System.out.println("Recalls");
                    blResult = true;
                } else {
                    blResult = false;
                    System.out.println("No Pages Verified");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return blResult;

    }


    public void visitV1Url() {
        int WindowsCount = driver.getWindowHandles().size();
        System.out.println("===============>WindowsCount::" + WindowsCount);

        driver.manage().deleteAllCookies();
        visit(TestDataUtil.getValue("&V1_PORTAL_URL&"));


    }

    public void visitBTBUrl() {
        int WindowsCount = driver.getWindowHandles().size();
        System.out.println("===============>WindowsCount::" + WindowsCount);

        driver.manage().deleteAllCookies();
        visit(TestDataUtil.getValue("&BEATING_THE_BLUES_URL&"));


    }


    public boolean clickBetaLoginButton() {
        boolean blResult = false;
        try {

            String V1URL = driver.getCurrentUrl();
            System.out.println("V1URL :: " + V1URL);
            driver.manage().deleteAllCookies();
            waitForElement(elmntLoginBtn);
            verifyElement(elmntLoginBtn);
            waitForElement(elmntPatientLoginBtn);
            verifyElement(elmntPatientLoginBtn);
            waitForSeconds(2);
            waitForElement(elmntProviderLoginBtn);
            verifyElement(elmntProviderLoginBtn);
            jsClick(elmntProviderLoginBtn);
            waitForElement(elmntProviderLogin);
            driver.manage().deleteAllCookies();
            blResult = verifyElement(elmntProviderLogin);

        } catch (Exception e) {
        }
        return blResult;

    }

    private String resolveOtpForLogin(Instant otpRequestedAfter, String excelKey) {
        if (EmailOtp.isConfigured()) {
            return EmailOtp.fetchLatestCode(otpRequestedAfter);
        }
        System.out.println("[EmailOtp] Mailbox not configured; using the fixed test-data value " + excelKey);
        return TestDataUtil.getValue(excelKey);
    }

    public boolean clickSignInButton() {
        boolean isverified = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntProviderLogin);
            Instant otpRequestedAfter = Instant.now();
            click(elmntProviderLogin);
            waitForSeconds(5);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            if (verifyElement(elmntProviderLoginOTPPage)) {
            verifyElement(elmntProviderLoginOTPPage);
                System.out.println("OTP Page Reached");
                waitForElement(elmntProviderEnterOTP);
                click(elmntProviderEnterOTP);
                enterValue(elmntProviderEnterOTP, resolveOtpForLogin(otpRequestedAfter, "&PROVIDER_OTP&"));
            waitForElementToAppear(driver, By.xpath(elmntSpinner));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForElement(elmntProviderOTPContinueButton);
                jsClick(elmntProviderOTPContinueButton);
            }
            waitForSeconds(3);
            waitForElementToAppear(driver, By.xpath(elmntLoginSuccessful));
            waitForElement(elmntLoginSuccessfulPopup);
            isverified = verifyElement(elmntLoginSuccessfulPopup);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return isverified;
    }

    public boolean clickV1SignInButton() {
        boolean isverified = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntProviderLogin);
            click(elmntProviderLogin);
            waitForSeconds(5);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);
            waitForElementToAppear(driver, By.xpath(elmntLoginSuccessful));
            waitForElement(elmntLoginSuccessfulPopup);
            isverified = verifyElement(elmntLoginSuccessfulPopup);


        } catch (Exception e) {
            e.printStackTrace();
        }

        return isverified;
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

    public boolean clickDashBoard() {
        boolean isVerified = false;
        waitForElementToAppear(driver, By.xpath(elmntDashboardPage));
        jsScrollIntoView(elmntDashboard);
        waitForElement(elmntDashboard);
        jsClick(elmntDashboard);
        if (isElementDisplayed(txtPatientWelcomePage)) {
            System.out.println("Patient Welcome");
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntDashboard);
            waitForElement(elmntDashboard);
            jsClick(elmntDashboard);
//            takeScreenshot(driver);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            driver.navigate().refresh();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntVerifyHomePage);
            isVerified = verifyElement(elmntVerifyHomePage);
        }
        if (isElementDisplayed(txtProviderWelcome)) {
            System.out.println("Provider Welcome");
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntDashboard);
            waitForElement(elmntDashboard);
            jsClick(elmntDashboard);
//            takeScreenshot(driver);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            driver.navigate().refresh();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntVerifyHomePage);
            isVerified = verifyElement(elmntVerifyHomePage);

        }

        return isVerified;
    }


    public boolean verifyBTBLoginPage() {
        boolean blResult = false;
        try {

            String BTBURL = driver.getCurrentUrl();
            System.out.println("BTBURL :: " + BTBURL);
            driver.manage().deleteAllCookies();
            waitForElement(elmntClientSignUp);
            verifyElement(elmntClientSignUp);
            waitForElement(elmntProviderSignUp);
            verifyElement(elmntProviderSignUp);
            waitForElement(elmntBtBLogo);
            blResult = verifyElement(elmntBtBLogo);

        } catch (Exception e) {
        }
        return blResult;

    }

    public boolean VerifyBTBhomePage() {
        boolean isVerified = false;
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
//        waitForElementToAppear(driver, By.xpath(elmntBTBDashboard));
        takeScreenshot(driver);
        waitForSeconds(5);
        verifyElement(elmntBtBHeaderContent);
        String Heading=elmntBtBHeaderContent.getText();
        String Heading1="We're taking a break";
        if (Heading.contains(Heading1)){
           System.out.println("BTB Page Verified");
        }

        isVerified = verifyElement(elmntBtBHeaderContent);

        return isVerified;
    }

    public boolean ClickBeatingtheBlues() {
        boolean isVerified = false;
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForElementToAppear(driver, By.xpath(elmntBTBDashboard));
        waitForElement(elmntBtBHeaderContent);
        verifyElement(elmntBtBHeaderContent);
        System.out.println("Patient BTB Welcome");
        waitForElement(elmntBtBHomepageLogo);
        verifyElement(elmntBtBHomepageLogo);
        jsScrollIntoView(elmntDashboard);
        waitForElement(elmntDashboard);
        jsClick(elmntDashboard);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForElement(elmntVerifyHomePage);
        isVerified = verifyElement(elmntVerifyHomePage);

        return isVerified;
    }

    public void visitMarketUrl() {
        int WindowsCount = driver.getWindowHandles().size();
        System.out.println("===============>WindowsCount::" + WindowsCount);

        driver.manage().deleteAllCookies();
        visit(TestDataUtil.getValue("&HEALTH_MARKET_URL&"));


    }

    public void visitSeekMyHealthUrl() {
        int WindowsCount = driver.getWindowHandles().size();
        System.out.println("===============>WindowsCount::" + WindowsCount);

        driver.manage().deleteAllCookies();
        visit(TestDataUtil.getValue("&SEEK_MY_HEALTH_URL&"));


    }


    public boolean verifyMarketLoginPage() {
        boolean blResult = false;
        try {
            String MarketURL = driver.getCurrentUrl();
            System.out.println("MarketURL :: " + MarketURL);
            driver.manage().deleteAllCookies();
            waitForElement(elmntMarketLogin);
            verifyElement(elmntMarketLogin);
            waitForElement(elmntMarketContinuewithManageMyHealthText);
            click(elmntMarketContinuewithManageMyHealthText);
            waitForElement(elmntSignIn);
            blResult = verifyElement(elmntSignIn);

        } catch (Exception e) {
        }
        return blResult;

    }

    public boolean doctorLogOut() {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElement(elmntLogOut);
            waitForElementClickable(elmntLogOut);
            jsClick(elmntLogOut);
            waitForSeconds(3);
//          waitForElementToAppear(driver,By.xpath(elmntLogoutSuccess));
//            waitForElement(elmntLogout);
            blResult = true;
            System.out.println("Doctor Log out Successfully");
        } catch (Exception e) {
            System.out.println("Doctor Failed to Log out");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean verifySeekMyHealthLoginPage() {
        boolean blResult = false;
        try {
            String SeekMyHealth = driver.getCurrentUrl();
            System.out.println("SeekMyHealth :: " + SeekMyHealth);
            waitForSeconds(3);
            waitForElementToAppear(driver, By.xpath(elmnAcceptCookies));
            if (verifyElement(elmntSeekMyHealthAcceptCookies)) {
                waitForElement(elmntSeekMyHealthAcceptCookies);
                click(elmntSeekMyHealthAcceptCookies);
                waitForSeconds(3);
            }
            waitForElement(elmntSeekMyHealthLogin);
            jsClick(elmntSeekMyHealthLogin);
            waitForElement(elmntLoginToManageMyHealthText);
            blResult = verifyElement(elmntLoginToManageMyHealthText);
            waitForElement(elmntSeekMyHealthLogo);
            verifyElement(elmntSeekMyHealthLogo);
            closeWindow(2);
        } catch (Exception e) {
            // 22 Dec 2026: log the reason instead of swallowing it.
            System.out.println(">>> [SMH] Login page check failed :: " + e.getClass().getSimpleName() + " :: "
                    + String.valueOf(e.getMessage()).split("\n")[0] + " :: URL = " + driver.getCurrentUrl());
        }
        System.out.println(">>> [SMH] SeekMyHealth login page shown = " + blResult);
        // 23 Dec 2026: closeWindow(2) closes the SeekMyHealth window but leaves the driver pointing at it, so the
        // next step (Help & Support) silently failed on a closed window. Switch back to the remaining MMH window.
        try {
            java.util.Set<String> handles = driver.getWindowHandles();
            if (!handles.isEmpty()) {
                driver.switchTo().window(handles.iterator().next());
            }
            System.out.println(">>> [SMH] Back on the MMH window :: " + driver.getCurrentUrl() + " :: windows open = " + handles.size());
        } catch (Exception e) {
            System.out.println(">>> [SMH] Could not switch back to the MMH window :: " + e.getClass().getSimpleName());
        }
        return blResult;

    }

    public boolean clickHelpandSupport() {
        boolean blResult = false;
        try {
            focusWindow(1);
            waitForSeconds(5);
            jsScrollIntoView(elmntHelpandSupport);
            waitForElement(elmntHelpandSupport);
            jsClick(elmntHelpandSupport);
            waitForSeconds(8);
            waitForElementToAppear(driver, By.xpath(elmntSpinner));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            String expectedUrl = "https://app.managemyhealth.co.nz/pages/support-and-help-centre";
            String actualUrl = driver.getCurrentUrl();
            System.out.println("Help&Support Url ::" + actualUrl);
            Assert.assertEquals(actualUrl, expectedUrl, "URL is not matching!");
            waitForElement(elmntHelpandSupportHeader);
            blResult = verifyElement(elmntHelpandSupportHeader);
        } catch (Throwable e) {
            // 23 Dec 2026: log the reason instead of swallowing it.
            System.out.println(">>> [HELP] Help & Support open failed :: " + e.getClass().getSimpleName() + " :: "
                    + String.valueOf(e.getMessage()).split("\n")[0] + " :: URL = " + safeUrl());
        }
        System.out.println(">>> [HELP] Help & Support page shown = " + blResult);
        return blResult;

    }

    public boolean clickHelpwithManageMyHealth() {
        boolean blResult = false;
        try {
            jsScrollIntoView(elmntHelpwithManageMyHealth);
            waitForElement(elmntHelpwithManageMyHealth);
            jsClick(elmntHelpwithManageMyHealth);
            waitForElementToAppear(driver, By.xpath(elmntSpinner));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);
            String expectedUrl = "https://app.managemyhealth.co.nz/pages/support-and-help-centre";
            String actualUrl = driver.getCurrentUrl();
            Assert.assertEquals(actualUrl, expectedUrl, "URL is not matching!");
            waitForElement(elmntManageMyHealthVirtualAssistantHeader);
            blResult = verifyElement(elmntManageMyHealthVirtualAssistantHeader);
        } catch (Throwable e) {
            System.out.println(">>> [HELP] 'Help with Manage My Health' failed :: " + e.getClass().getSimpleName() + " :: "
                    + String.valueOf(e.getMessage()).split("\n")[0] + " :: URL = " + safeUrl());
        }
        System.out.println(">>> [HELP] Virtual Assistant opened = " + blResult);
        return blResult;

    }

    public boolean verifychatbot() {
        boolean blResult = false;
        try {
            waitForSeconds(3);
            waitForElement(elmntAssistant);
            verifyElement(elmntAssistant);
            waitForElementToAppear(driver, By.xpath(elmntSpinner));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntHelloPeter);
            verifyElement(elmntHelloPeter);
            waitForElement(elmntWelcometothePatientSupportAssistant);
            blResult = verifyElement(elmntManageMyHealthVirtualAssistantHeader);
            waitForElement(elmntDashboard);
            click(elmntDashboard);
        } catch (Throwable e) {
            System.out.println(">>> [HELP] Chat bot check failed :: " + e.getClass().getSimpleName() + " :: "
                    + String.valueOf(e.getMessage()).split("\n")[0] + " :: URL = " + safeUrl());
        }
        System.out.println(">>> [HELP] Chat bot greeting shown = " + blResult);
        return blResult;
    }

    private String safeUrl() {
        try {
            return driver.getCurrentUrl();
        } catch (Exception e) {
            return "<" + e.getClass().getSimpleName() + ">";
        }

    }

    public boolean ClickSeekMyHealth() {
        boolean blResult = false;
        // 22 Dec 2026: every stage is logged (the old version swallowed the error, so a failure gave no reason), the
        // new SeekMyHealth window is waited for (up to 30s) and the newest window is used.
        String strStage = "home page check";
        try {
            String strMainWindow = driver.getWindowHandle();
            int inWindowsBefore = driver.getWindowHandles().size();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            System.out.println(">>> [SMH] Home page shown = " + isHomePageShown(60) + " :: " + driver.getCurrentUrl() + " :: windows open = " + inWindowsBefore);
            waitForSeconds(3);

            strStage = "click Seek My Health";
            WebElement elmntSeekLink = null;
            By bySeekLink = By.xpath("//span[normalize-space()='Seek My Health'] | //a[normalize-space()='Seek My Health']"
                    + " | //*[self::span or self::div or self::p][contains(text(),'Seek My Health')]");
            waitForElementToAppear(driver, bySeekLink, 30);
            for (WebElement link : driver.findElements(bySeekLink)) {
                if (link.isDisplayed()) {
                    elmntSeekLink = link;
                    break;
                }
            }
            if (elmntSeekLink == null) {
                System.out.println(">>> [SMH] Seek My Health link not visible");
                return false;
            }
            // LIVE-OBSERVED (22 Dec 2026 PROD): a JavaScript click on the menu text opened no window (the new window
            // needs a real user click), so a real mouse click is used on the clickable menu item, then on the
            // Dashboard "Seek My Health" tile.
            List<WebElement> lstTargets = new ArrayList<>();
            List<WebElement> lstClickable = elmntSeekLink.findElements(By.xpath(
                    "ancestor-or-self::*[self::a or self::button or @role='link' or @role='button' or @role='menuitem'"
                            + " or contains(@class,'list-item') or @routerlink or @href][1]"));
            lstTargets.add(lstClickable.isEmpty() ? elmntSeekLink : lstClickable.get(0));
            for (WebElement tile : driver.findElements(By.xpath("//*[normalize-space()='Seek My Health']"))) {
                if (tile.isDisplayed() && !tile.equals(elmntSeekLink)) {
                    lstTargets.add(tile);
                }
            }
            for (WebElement target : lstTargets) {
                String strHtml = String.valueOf(target.getAttribute("outerHTML")).replaceAll("\\s+", " ");
                System.out.println(">>> [SMH] Clicking :: " + strHtml.substring(0, Math.min(250, strHtml.length())));
                try {
                    jsScrollIntoView(target);
                    new org.openqa.selenium.interactions.Actions(driver).moveToElement(target).click().perform();
                } catch (Exception eClick) {
                    System.out.println(">>> [SMH] Mouse click failed :: " + String.valueOf(eClick.getMessage()).split("\n")[0]);
                    target.click();
                }
                for (int inWait = 0; inWait < 15 && driver.getWindowHandles().size() <= inWindowsBefore
                        && !driver.getCurrentUrl().contains("seekmyhealth"); inWait++) {
                    waitForSeconds(1);
                }
                if (driver.getWindowHandles().size() > inWindowsBefore || driver.getCurrentUrl().contains("seekmyhealth")) {
                    break;
                }
                System.out.println(">>> [SMH] No new window after this click :: URL = " + driver.getCurrentUrl());
            }

            strStage = "switch to the SeekMyHealth window";
            for (int inWait = 0; inWait < 15 && driver.getWindowHandles().size() <= inWindowsBefore; inWait++) {
                waitForSeconds(1);
            }
            List<String> lstWindows = new ArrayList<>(driver.getWindowHandles());
            System.out.println(">>> [SMH] Windows open after click = " + lstWindows.size());
            if (lstWindows.size() > inWindowsBefore) {
                for (int inIndex = lstWindows.size() - 1; inIndex >= 0; inIndex--) {
                    if (!lstWindows.get(inIndex).equals(strMainWindow)) {
                        driver.switchTo().window(lstWindows.get(inIndex));
                        break;
                    }
                }
            } else {
                System.out.println(">>> [SMH] No new window opened :: current URL = " + driver.getCurrentUrl());
            }
            waitForSeconds(3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            for (int inWait = 0; inWait < 30 && !driver.getCurrentUrl().contains("seekmyhealth"); inWait++) {
                waitForSeconds(1);
            }
            String SeekMyHealth = driver.getCurrentUrl();
            System.out.println("SeekMyHealth :: " + SeekMyHealth);
            if (!SeekMyHealth.startsWith("https://seekmyhealth.co.nz")) {
                System.out.println(">>> [SMH] URL is not SeekMyHealth :: title = " + driver.getTitle());
                return false;
            }

            strStage = "accept cookies";
            if (waitForElementToAppear(driver, By.xpath(elmnAcceptCookies), 10)) {
                jsClick(driver.findElement(By.xpath(elmnAcceptCookies)));
                System.out.println(">>> [SMH] Accept cookies clicked");
                waitForSeconds(3);
            }

            strStage = "SIGN OUT on SeekMyHealth";
            By bySignOut = By.xpath("//span[contains(text(),'SIGN OUT')] | //*[self::a or self::button or self::span][normalize-space()='Sign out' or normalize-space()='Sign Out' or normalize-space()='Log out']");
            blResult = waitForElementToAppear(driver, bySignOut, 30);
            System.out.println(">>> [SMH] SIGN OUT shown on SeekMyHealth = " + blResult);
            if (blResult) {
                jsClick(driver.findElement(bySignOut));
                System.out.println(">>> [SMH] SIGN OUT clicked");
            } else {
                String strBody = String.valueOf(((JavascriptExecutor) driver)
                        .executeScript("return document.body.innerText;")).replaceAll("\\s+", " ").trim();
                System.out.println(">>> [SMH] Page text :: " + strBody.substring(0, Math.min(400, strBody.length())));
            }
        } catch (Exception e) {
            System.out.println(">>> [SMH] Failed at '" + strStage + "' :: " + e.getClass().getSimpleName() + " :: "
                    + String.valueOf(e.getMessage()).split("\n")[0] + " :: URL = " + driver.getCurrentUrl());
        }
        return blResult;

    }

    public boolean ClickMarketPlace() {
        boolean blResult = false;
        String strStage = "back to the Dashboard";
        try {
            focusWindow(1);
            waitForSeconds(3);
            waitForElement(elmntDashboard);
            click(elmntDashboard);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // 22 Dec 2026: the first 'Welcome' match on 9.3.7 can be a hidden element, so any visible match counts.
            strStage = "home page check";
            blResult = isHomePageShown(60);
            System.out.println(">>> [Marketplace] Home page shown = " + blResult + " :: " + driver.getCurrentUrl());
            if (!blResult) {
                return false;
            }
            strStage = "Health Marketplace";
            if (isAnyVisible(By.xpath("//span[contains(text(),'Health Marketplace')]"))) {
                waitForElement(clickHealthMarketPlace);
                blResult = verifyElement(clickHealthMarketPlace);
                mouseClick(clickHealthMarketPlace);
                waitForSeconds(3);
                Set<String> windowhandles = driver.getWindowHandles();
                int windowcount = windowhandles.size();
                System.out.println("Total number of windows opened :" + windowcount);
                focusWindow(2);
                waitForSeconds(3);
//            waitForElementToAppear(driver, By.xpath(elmntSpinner));
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                String MarketPlace = driver.getCurrentUrl();
                System.out.println("MarketPlace :: " + MarketPlace);
                String expectedUrl = "https://healthmarketplace.co.nz/";
                Assert.assertEquals(MarketPlace, expectedUrl, "URL is not matching!");
                System.out.println("MarketPlace Add Displayed :: ");
                waitForSeconds(5);
                waitForElement(clickHealthMarketPlaceAddCloseIcon);
                mouseClick(clickHealthMarketPlaceAddCloseIcon);
                closeWindow(2);
                focusWindow(1);
                waitForElement(clickHealthMarketPlace);
                blResult = verifyElement(clickHealthMarketPlace);
            } else {
                System.out.println("MarketPlace Icon Disabled");
                blResult = true;
            }
        } catch (Exception e) {
            System.out.println(">>> [Marketplace] Failed at '" + strStage + "' :: " + e.getClass().getSimpleName() + " :: "
                    + String.valueOf(e.getMessage()).split("\n")[0] + " :: URL = " + driver.getCurrentUrl());
            blResult = false;
        }
        return blResult;

    }

    public boolean ClickBeatingtheBluesPlace() {
        boolean blResult = false;
        try {

            waitForSeconds(3);
            waitForElement(elmntDashboard);
            click(elmntDashboard);
            waitForElementToAppear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntVerifyHomePage);
            blResult = verifyElement(elmntVerifyHomePage);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntBeatingtheBlues);
            jsClick(elmntBeatingtheBlues);
            waitForElementToAppear(driver, By.xpath(elmntSpinner));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntHome);
            jsClick(elmntHome);
            waitForElementToAppear(driver, By.xpath(elmntSpinner));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            String BTB = driver.getCurrentUrl();
            System.out.println("BTB :: " + BTB);
            String expectedUrl = "https://app.managemyhealth.co.nz/beating-the-blues/patient-home";
            Assert.assertEquals(BTB, expectedUrl, "URL is not matching!");

        } catch (Exception e) {
        }
        return blResult;

    }

    public boolean VerifyEasyBookingAppointmentsPage() {
        boolean blResult = false;
        try {
//            waitForElementToAppear(driver, By.xpath(elmntSpinner));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);
            waitForElement(VerifyBookNewAppointmentPage);
            verifyElement(VerifyBookNewAppointmentPage);

            waitForSeconds(3);
            waitForElement(VerifyHealthCentreDetails);
            verifyElement(VerifyHealthCentreDetails);

            waitForSeconds(3);
            waitForElement(VerifyAlexProdLoc1);
            verifyElement(VerifyAlexProdLoc1);

            waitForElementToAppear(driver, By.xpath(elmntSpinner));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            String EasyBookingURL = driver.getCurrentUrl();
            System.out.println("EasyBookingURL :: " + EasyBookingURL);
            String expectedUrl = "https://app.managemyhealth.co.nz/eb/apla/v3";
            Assert.assertEquals(EasyBookingURL, expectedUrl, "URL is not matching!");

            takeScreenshot(driver);
            blResult=verifyElement(VerifyAlexProdLoc1);

        } catch (Exception e) {
        }
        return blResult;

    }

    /* ---- Added 22 Dec 2026: Common_Logins TC-002 - verify the Dashboard, log out and verify the logout popup ---- */

    protected String btnPatientHeaderProfile = "//button[contains(@class,'mobile-sm-profile-icon')][normalize-space()='Profile'] | //button[@mattooltip='Profile']";
    protected String btnPatientSignOut = "(//div[contains(text(),'Sign out')])[1] | (//span[contains(text(),'SIGN OUT')])[1] | (//a[contains(text(),'Log out')])[1]";
    protected String elmntLogoutPopupText = "//*[self::p or self::h2 or self::h3 or self::h4 or self::div or self::span]"
            + "[contains(translate(normalize-space(text()),'LOGEDUT','logedut'),'logged out')]";
    protected String btnLogoutPopupOk = "//button[normalize-space()='OK' or normalize-space()='Ok' or normalize-space()='Okay' or normalize-space()='Close']";

    /** Returns true when the patient Dashboard (Dashboard menu) is shown after login. */
    public boolean verifyPatientDashboardAfterLogin() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        boolean blDashboard = waitForElementToAppear(driver, By.xpath(elmntDashboardPage.trim()), 60);
        System.out.println(">>> Patient Dashboard shown after login = " + blDashboard + " :: " + driver.getCurrentUrl());
        return blDashboard;
    }

    /** Clicks Profile > Sign out and returns true when the "successfully logged out" popup is shown (clicks its OK). */
    public boolean clickLogoutAndVerifyLogoutPopup() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForSeconds(5);
        if (!isAnyVisible(By.xpath(btnPatientSignOut))) {
            for (WebElement profile : driver.findElements(By.xpath(btnPatientHeaderProfile))) {
                if (profile.isDisplayed()) {
                    jsClick(profile);
                    waitForSeconds(1);
                    break;
                }
            }
        }
        if (!waitForElementToAppear(driver, By.xpath(btnPatientSignOut), 30)) {
            System.out.println(">>> Logout button not found");
            return false;
        }
        jsClick(driver.findElement(By.xpath(btnPatientSignOut)));
        System.out.println(">>> Logout button clicked");
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        boolean blPopup = waitForElementToAppear(driver, By.xpath(elmntLogoutPopupText + " | " + elmntLogoutSuccess), 60);
        String strPopupText = "";
        for (WebElement text : driver.findElements(By.xpath(elmntLogoutPopupText + " | " + elmntLogoutSuccess))) {
            if (text.isDisplayed()) {
                strPopupText = text.getText().replaceAll("\\s+", " ").trim();
                break;
            }
        }
        System.out.println(">>> Logout popup shown = " + blPopup + " :: '" + strPopupText + "' :: " + driver.getCurrentUrl());
        if (blPopup) {
            for (WebElement ok : driver.findElements(By.xpath(btnLogoutPopupOk))) {
                if (ok.isDisplayed()) {
                    jsClick(ok);
                    System.out.println(">>> Logout popup OK clicked");
                    break;
                }
            }
        } else {
            String strBody = String.valueOf(((JavascriptExecutor) driver)
                    .executeScript("return document.body.innerText;")).replaceAll("\\s+", " ").trim();
            System.out.println(">>> Page text after logout :: " + strBody.substring(0, Math.min(400, strBody.length())));
        }
        return blPopup;
    }

    /** True when any visible 'Welcome' / 'Start managing your health today' / 'My Home page' text is shown (waits up to inSeconds). */
    private boolean isHomePageShown(int inSeconds) {
        By byHome = By.xpath("//*[contains(text(),'My Home page') or contains(text(),'Welcome') or contains(text(),'Start managing your health today')]");
        for (int inWait = 0; inWait < inSeconds; inWait++) {
            if (isAnyVisible(byHome)) {
                return true;
            }
            waitForSeconds(1);
        }
        return false;
    }

    private boolean isAnyVisible(By by) {
        for (WebElement element : driver.findElements(by)) {
            if (element.isDisplayed()) {
                return true;
            }
        }
        return false;
    }
}





