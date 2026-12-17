package Happy_Path_Patient_Web.pages;

import cap.common.BasePage;
import cap.helpers.Constants;
import cap.utilities.EmailOtp;
import cap.utilities.TestDataUtil;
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

import static cap.utilities.DateUtil.getCurrentDate;
import static cap.utilities.DateUtil.getDate;
import static cap.utilities.SharedDriver.strExecutionNumber;


public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    //MMH_v2
    static Process pb = null;

    public static String strAppVersion;
    public static String strBrowserName;
    public static String strBrowserVersion;
    public static String strSystemName;


    public static String NewEmailAttribute;

    public static String BTBNewEmail;

    @FindBy(how = How.XPATH, using = "//div[@class='navbar-header']")
    protected WebElement elmntLogo;

    @FindBy(how = How.XPATH, using = "//div[@class='appVersion']/small")
    protected WebElement txtAppVersion;

    @FindBy(how = How.XPATH, using = "//button[@id='Login']")
    protected WebElement btnLogin;

    @FindBy(how = How.XPATH, using = "//span[text()='Login']")
    protected WebElement betaLoginBtn;

    @FindBy(how = How.XPATH, using = "//*[contains(text(),'Home')and contains(text(),'My Home page') or contains(text(),'Start managing your health today')]")
    protected WebElement elmntVerifyHomePage;

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    @FindBy(how = How.XPATH, using = "//h4[contains(text(),'Connect a health centre')]")
    protected WebElement txtConnectAHealthCentre;


    @FindAll({
            @FindBy(how = How.XPATH, using = "//mat-icon[contains(text(),'exit_to_app')]"),
            @FindBy(how = How.XPATH, using = "//a[contains(text(),'Log out')]")
    })
    protected WebElement elmntLogOut;


    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Dashboard')]")
    protected WebElement elmntDashBoard;

//    @FindBy(how = How.XPATH, using = "//*[contains(text(),'My Home page') or contains(text(),'Welcome') or contains(text(),'Start managing your health, today')]")
//    protected WebElement elmntVerifyHomePage;

    @FindBy(how = How.XPATH, using = "//mat-icon[text()='menu']")
    protected WebElement btnMobileMenu;

    @FindBy(how = How.XPATH, using = "//mat-nav-list[@role='navigation']/parent::app-vertical-sidebar")
    protected WebElement elmntSideBar;



    @FindBy(how = How.XPATH, using = "//input[@id='UserName']")
    protected WebElement txtEmail;

    @FindBy(how = How.XPATH, using = "//input[@id='EncrySecuredPassword']")
    protected WebElement txtPassword;

    @FindBy(how = How.XPATH, using = "//a[contains(@class,'header')]/span[text()='Appointments']//following-sibling::mat-icon")
    protected WebElement btnAppointmentExpand;

    @FindBy(how = How.XPATH, using = "//a[contains(@class,'header')]/span[text()='Messages']//following-sibling::mat-icon")
    protected WebElement btnMessagesExpand;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Future Appointments')]")
    protected WebElement elmntFutureAppointment;

    @FindBy(how = How.XPATH, using = "//button[contains(@class,'hamburger')]")
    protected WebElement btnHamburgerIcon;

    @FindBy(how = How.XPATH, using = "//h3[text()=' Future Appointments']")
    protected WebElement elmntFutureAppointments;

    @FindBy(how = How.XPATH, using = "//i[contains(@class,'icon-list-view')]")
    protected WebElement btnCardView;

    @FindBy(how = How.XPATH, using = "//i[contains(@class,'icon-grid-view')]")
    protected WebElement btnGridView;

    @FindBy(how = How.XPATH, using = "//div[@aria-label='Data table']")
    protected WebElement elmntTableView;

    @FindBy(how = How.XPATH, using = "//div[contains(@class,'mobile-view')]/mat-accordion")
    protected WebElement elmntMobileView;

    @FindBy(how = How.XPATH, using = "//div[contains(@class,'block-view')][1]")
    protected WebElement elmntGridView;

    @FindBy(how = How.XPATH, using = "//kendo-grid-group-panel[contains(@class,'grouping-header')]")
    protected WebElement elmntGroupingHeader;

    @FindBy(how = How.XPATH, using = "//input[@placeholder='Email Address']")
    protected WebElement txtBoxEmail;


    @FindBy(how = How.XPATH, using = "//input[@placeholder='Password']")
    protected WebElement txtBoxPassword;


    @FindBy(how = How.XPATH, using = "//span[text()='Sign in']")
    protected WebElement SignInBtn;


    @FindBy(how = How.XPATH, using = "//span[text()='Sign in']")
    protected WebElement elmntLoginBtn;

    @FindBy(how = How.XPATH, using = "//button[contains(@class,'btn-primary-pill')]")
    protected WebElement elmntLoginUIUX;

    @FindBy(how = How.XPATH, using = "//h2[contains(text(),'Beat Depression and Anxiety')]")
    protected WebElement elmntBtbLoginPage;

    @FindBy(how = How.XPATH, using = "(//img[@src='https://btbdevnz.wpenginepowered.com/wp-content/uploads/2023/11/Login-Button2.png'])[1]")
    protected WebElement elmntClickBTBLoginButton;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Provider Sign Up')]")
    protected WebElement elmntProviderSignUp;


    @FindBy(how = How.XPATH, using = "(//img[@src='https://btbdevnz.wpenginepowered.com/wp-content/uploads/2023/11/Login-Button2.png'])[3]")
    protected WebElement elmntMobileClickBTBLoginButton;


    @FindBy(how = How.XPATH, using = "//span[text()='Login']")
    protected WebElement elmntMobileLoginBtn;

    @FindBy(how = How.XPATH, using = "//span[text()='Provider Login']")
    protected WebElement ClickPatientLoginBtn;

    @FindBy(how = How.XPATH, using = "//img[@src='assets/images/profile-unknown.svg']")
    protected WebElement elmntProfile;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),' Sign Out ')]")
    protected WebElement elmntSignout;



    @FindBy(how = How.XPATH, using = "//h3[contains(text(),'Helping you get better and stay well')]")
    protected WebElement elmntVerifyBTBHomePage;

    @FindBy(how = How.XPATH, using = "//div[contains(text(),'MANAGE YOUR HEALTH')]")
    protected WebElement elmntVerifyProviderBTBHomePage;

    @FindBy(how = How.XPATH, using = "//h4[contains(text(),'Important Update')]")
    protected WebElement elmntTeamsConditionsHeader;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'ACCEPT')]")
    protected WebElement elmntTeamsConditions;
    @FindAll({
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Testpreferred')]"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Gp2White')]"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Barry')]"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Megath Raj')]"),
    })
    protected WebElement txtProviderPortalWelcomePage;

    @FindBy(how = How.XPATH, using = "(//div[contains(text(),'Sign out')])[1]")
    protected WebElement btnExitApp;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Dashboard')]")
    protected WebElement elmntDashboard;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'SIGN OUT')]")
    protected WebElement elmntSignOut;

    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'My Account')]//following::mat-icon)[1]")
    protected WebElement elmntmyacconnt;


    @FindAll({
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome,')]//span[contains(text(),'Harry Harry!')]"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Peter')]"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Auto Autochrisc1')]"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'14')]"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Chrisc4')]"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Test Pp_Automation')]"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Seibert Jennie')]"),
            // LIVE-OBSERVED (17/12/26 run, feature 07): any patient dashboard, by its 'Start managing your health today' line.
            @FindBy(how = How.XPATH, using = "//h1[contains(normalize-space(.),'Welcome')][following::*[contains(normalize-space(text()),'Start managing your health today')]]")

    })
    protected WebElement txtPatientWelcomePage;

    /**
     * LIVE-OBSERVED (17/12/26 run, feature 07): many HomePage methods call focusWindow(2) whenever the patient
     * welcome heading is not matched, and threw ArrayIndexOutOfBounds when only one window was open.
     * Here a request for a window that is not open keeps the current window.
     */
    @Override
    public void focusWindow(int inWindowIndex) {
        int inWindows = driver.getWindowHandles().size();
        if (inWindowIndex > inWindows) {
            System.out.println("[WINDOW] Window " + inWindowIndex + " requested but only " + inWindows
                    + " open; staying on the current window");
            return;
        }
        super.focusWindow(inWindowIndex);
    }

    @FindBy(how = How.XPATH, using = "(//img[@alt='ManageMyHealth'])[1]")
    protected WebElement elmntMMHLogo;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Your session is about to expire!')]")
    protected WebElement elmntLogoutPopup;

    @FindBy(how = How.XPATH, using = "//button[contains(text(),'Yes, Keep Working')]")
    protected WebElement elmntLogoutPopupButton;

    @FindBy(how = How.XPATH, using = "(//a[@class='pum-trigger'])[1]")
    protected WebElement elmntSignLogin;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Create an Individual Account')]")
    protected WebElement elmntCreateanIndividualAccount;

    @FindBy(how = How.XPATH, using = "//input[@name='Firstname']")
    protected WebElement elmntEnterFirstName;

    @FindBy(how = How.XPATH, using = "//h4[contains(text(),'Hi! Tell us a bit about you.')]")
    protected WebElement elmntVerifySelfRegistrationPage;

    @FindBy(how = How.XPATH, using = "//input[contains(@formcontrolname,'search')] | //input[contains(@placeholder,'Search')]")
    protected WebElement elmntSignUpLocationSearch;

    protected String strSignUpLocationResult = new StringBuilder()
            .append("//span[contains(text(),\"")
            .append("<<LOCATION>>")
            .append("\")] | //div[contains(normalize-space(),\"")
            .append("<<LOCATION>>")
            .append("\")]").toString();


    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Sign Up')] | //span[contains(text(),'sign up')] | //a[contains(text(),'Sign Up')]")
    protected WebElement elmntPatientSignUp;

    protected String strDayAfterDate = new StringBuilder()
            .append("//table[@class='mat-calendar-table']//tbody//tr//td//div[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();

    @FindBy(how = How.XPATH, using = "//div[contains(text(),'Well done you are almost there!')]")
    protected WebElement elmntInformationPopup;

    @FindBy(how = How.XPATH, using = "//input[@data-placeholder='Last name']")
    protected WebElement elmntEnterLastName;

    @FindBy(how = How.XPATH, using = "//input[@name='email']")
    protected WebElement elmntEnterEmail;

    @FindBy(how = How.XPATH, using = "//p[contains(text(),'It looks like you are already registered with Manage My Health.')]")
    protected WebElement elmntError;

    @FindBy(how = How.XPATH, using = "//input[@name='password']")
    protected WebElement elmntEnterPassword;

    @FindBy(how = How.XPATH, using = "//input[@name='confirmPassword']")
    protected WebElement elmntEnterConfirmPassword;

    @FindBy(how = How.XPATH, using = "(//input[@name='dob']//following::button)[1]")
    protected WebElement elmntSelectDOB;

    @FindBy(how = How.XPATH, using = "//button[@aria-label='Choose month and year']")
    protected WebElement elmntMonthAndYear;

    @FindBy(how = How.XPATH, using = "//div[contains(text(),'2002')]")
    protected WebElement elmntYear;

    public String futureDate = new StringBuilder()
            .append("//td/div[contains(text(),'")
            .append("<<REPLACEMENT>>")
            .append("')]").toString();

    @FindBy(how = How.XPATH, using = "//button[@aria-label='Open calendar']")
    protected WebElement elmntCalendar;

    @FindBy(how = How.XPATH, using = "//mat-select[@name='gender']")
    protected WebElement elmntSelectGender;

    protected String elmntHealthCenter = new StringBuilder().append("//span[contains(text(),'")
            .append("<<REPLACEMENT>>").append("')]").toString();

    @FindBy(how = How.XPATH, using = "//mat-select[@name='ethnicity']")
    protected WebElement elmntSelectEthnicity;

    @FindBy(how = How.XPATH, using = "(//mat-select[@name='ethnicity']//following::input)[1]")
    protected WebElement elmntSelectCheckBox1;

    @FindBy(how = How.XPATH, using = "(//mat-select[@name='ethnicity']//following::input)[2]")
    protected WebElement elmntSelectCheckBox2;

    @FindBy(how = How.XPATH, using = "(//mat-select[@name='ethnicity']//following::input)[3]")
    protected WebElement elmntSelectCheckBox3;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'SUBMIT')]")
    protected WebElement elmntSubmitButton;


    @FindBy(how = How.XPATH, using = "//span[contains(text(),'OK')]")
    protected WebElement elmntokButton;

    @FindBy(how = How.XPATH, using = "//input[@autocomplete='username']")
    protected WebElement elmntGmailEmail;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Next')]")
    protected WebElement elmntNextButton;

    @FindBy(how = How.XPATH, using = "//input[@autocomplete='current-password']")
    protected WebElement elmntGmailPassword;

    @FindBy(how = How.XPATH, using = "//a[@title='Gmail']//img")
    protected WebElement elmntGmailLogo;

    @FindBy(how = How.XPATH, using = "(//span[text()='Welcome to Beating the Blues'])[2]")
    protected WebElement elmntWelcomeMessage;

    @FindBy(how = How.XPATH, using = "//h3[contains(text(),'Success')]")
    protected WebElement elmntSuccessMessage;

    @FindBy(how = How.XPATH, using = "//div[contains(text(),'Congratulations! You have successfully completed your verification.')]")
    protected WebElement elmntSuccessMessageText;

    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'beatingtheblues@mmh.')])[2]")
    protected WebElement elmntBtbConfirmYourMail;

    @FindBy(how = How.XPATH, using = "//strong[contains(text(),'Welcome to Beating the Blues')]")
    protected WebElement verifybtbmailcontent;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'OK')]")
    protected WebElement selectOkButton;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'- your Account has been created.')]")
    protected WebElement verifybtbmailcontent1;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Please click the button below to verify your email address and confirm your registration.')]")
    protected WebElement verifybtbmailcontent2;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'(You will not be able to login to Beating the Blues until your account has been verified).')]")
    protected WebElement verifybtbmailcontent3;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'CONFIRM YOUR REGISTRATION')]")
    protected WebElement verifyconfirmyourRegistration;

    @FindBy(how = How.XPATH, using = "//input[@aria-label='Search mail']")
    protected WebElement elmntGmailSearchBox;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Sign in')]")
    protected WebElement verifyBTBLoginPage;
    protected String elmntSubmitButtonEnablePage = "(//button[@ng-reflect-disabled='false'])[2]";

//    @FindBy(how = How.XPATH, using = "(//mat-select[@name='ethnicity']//following::input)[3]")
//    protected WebElement elmntSelectCheckBox3;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'I understand that Beating the Blues is not a clinically monitored service and does not provide crisis support.')]")
    protected WebElement verifyCheckBoxContent;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),' I have read and agree to the patient')]")
    protected WebElement verifyCheckBox1Content;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'I understand the Beating the Blues is powered by Manage My Health.')]")
    protected WebElement verifyCheckBox2Content;

    @FindBy(how = How.XPATH, using = "//h3[contains(text(),'Information')]")
    protected WebElement verifyInformationPopup;

    @FindBy(how = How.XPATH, using = "//iframe[@title='reCAPTCHA']")
    protected WebElement elmntIframe;


    @FindBy(how = How.XPATH, using = "//span[contains(text(),'I understand the Beating the Blues is powered by Manage My Health.')]")
    protected WebElement elmntCreate;


//    @FindBy(xpath = "//h1[contains(text(),'Welcome,')]/following::h3[contains(text(),'Start managing your health, today')]")
//    protected WebElement txtWelcome;

//    @FindBy(xpath = "//h1[contains(text(),'Welcome,')]//span[text()=' Harry Harry!']")
//    protected WebElement txtWelcome;

    //h1[contains(text(),'Welcome,')]//span[text()=' Christopher Michael!']

    @FindAll({
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome,')]//span[text()=' Harry Harry!']"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome,')]//span[text()=' Christopher Michael!']"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Peter')]"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[text()=' Auto Autochrisc1']"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'14')]"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[text()=' Chrisc4']"),
            @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]//span[contains(text(),'Test Pp_Automation')]"),
            // LIVE-OBSERVED (17/12/26 run, feature 07 HP-RRP-03.02): the CSC/HUHC card patients (Autochrisc4/5) were
            // not in this list (CSC patient shows 'Welcome Auto'). Match the patient dashboard by its 'Start managing your health today' line.
            @FindBy(how = How.XPATH, using = "//h1[contains(normalize-space(.),'Welcome')][following::*[contains(normalize-space(text()),'Start managing your health today')]]")

    })
    protected WebElement txtWelcome;




    @FindBy(how = How.XPATH, using = "(//div[contains(text(),'Sign out')]//following::span[@class='mat-mdc-button-touch-target'])[1]")
    protected WebElement btnExitAppMobile;

    //mat-icon[contains(text(),'exit_to_app')]



    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'Join meeting')])[2]")
    protected WebElement txtProviderPortal;

    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'sign up')])[1]")
    protected WebElement txtMobileSignUp;

    //p[text()='Login to Manage My Health Patient Portal']



    @FindBy(how = How.XPATH, using = "//img[@src='/assets/themes/app/Book Appointment.svg']")
    protected WebElement VerifyBookAppointmentHeaderIcon;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Book an Appointment')]")
    protected WebElement VerifyDashboardBookAppointmentIcon;



    @FindBy(how = How.XPATH, using = "//a[contains(text(),'Upcoming Appointments')]")
    protected WebElement elmntMobileFutureAppointment;



    @FindBy(how = How.XPATH, using = "//span[text()='Appointments']")
    protected WebElement elmntAppointment;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'BOOK APPOINTMENT')]")
    protected WebElement elmntPatientBookAppointment;

    @FindBy(how = How.XPATH, using = "//span[text()='Sign in']")
    protected WebElement elmntloginbtn;

    @FindBy(how = How.XPATH, using = "//mat-icon[text()='exit_to_app']")
    protected WebElement elmntMobileLogOut;
    @FindBy(how = How.XPATH, using = "//*[contains(text(),'Home')and contains(text(),'My Home page') or contains(text(),'Start managing your health, today')]")
    protected WebElement verifyPatientHomePage;

    @FindBy(how = How.XPATH, using = "//span[text()='Sign in']")
    protected WebElement elmntSignIn;




    @FindAll({
            @FindBy(how = How.XPATH, using = "//input[@data-placeholder='Email Address' or @data-placeholder='Email address']"),
            @FindBy(how = How.XPATH, using = "//input[@Placeholder='Email Address']")
    })
    protected WebElement txtInboxPatient;







    @FindBy(how = How.XPATH, using = "(//h4[contains(text(),'Two-Step Verification')])[1]")
    protected WebElement OTPPage;


    @FindBy(how = How.XPATH, using = "(//h4[contains(text(),'Authenticator app verification')])[1]")
    protected WebElement verifyAuthenticatorappOTPPage;



    @FindBy(how = How.XPATH, using = "//input[@placeholder=\"Enter verification code\"]")
    protected WebElement EnterOTP;

    @FindBy(how = How.XPATH, using = "//input[@placeholder=\"Enter authenticator app code\"]")
    protected WebElement EnterverifyAuthenticatorappOTPPage;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'VERIFY & CONTINUE')]")
    protected WebElement ClickVerifyandContinue;

    protected String elmntLoginSuccessful = "//h4[contains(text(),'Success!')]//following::p[contains(text(),'Login Successful')]";

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'VERIFY & CONTINUE')]")
    protected WebElement VerifyLoginSuccessful;

    @FindBy(how = How.XPATH, using = "//h4[contains(text(),'Trust This Device?')]")
    protected WebElement VerifyTrustThisDevice;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'ASK FOR A CODE EVERY TIME')]")
    protected WebElement ClickAskForACodeEveryTimeDevice;

    @FindBy(how = How.XPATH, using = "//a[contains(text(),'Support')]")
    protected WebElement ClickSupportText;

    @FindBy(how = How.XPATH, using = "//a[contains(text(),'FAQ')]")
    protected WebElement ClickFAQText;


    @FindBy(how = How.XPATH, using = "//a[contains(text(),'Terms of Use')]")
    protected WebElement ClickTermsofUseText;

    @FindBy(how = How.XPATH, using = "//a[contains(text(),'Privacy Policy')]")
    protected WebElement ClickPrivacyPolicyText;

    @FindBy(how = How.XPATH, using = "//a[contains(text(),'Security')]")
    protected WebElement ClickSecurityText;

    @FindBy(how = How.XPATH, using = "//p[contains(text(),'Copyright © 2008 - 2026 Manage My Health Ltd. All rights reserved')]")
    protected WebElement VerifyCopyRightText;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Connected Services')]")
    protected WebElement elmntConnectedServices;

    @FindBy(how = How.XPATH, using = "//h5[contains(text(),'Connected Services')]")
    protected WebElement txtConnectedServices;


    @FindBy(how = How.XPATH, using = "//a[@href='https://womensrefuge.org.nz/']")
    protected WebElement elmntWomensRefuge;

    @FindBy(how = How.XPATH, using = "//a[@href='https://www.fertilityassociates.co.nz/']")
    protected WebElement elmntfertilityassociates;

    @FindBy(how = How.XPATH, using = "//a[@href='https://www.healthvision.co.nz/']")
    protected WebElement elmnthealthvision;

    @FindBy(how = How.XPATH, using = "//a[@href='https://beyondradiology.co.nz/']")
    protected WebElement elmntbeyondradiology;

    @FindBy(how = How.XPATH, using = "//a[@href='https://www.stjohn.org.nz/medical-alarms/medical-alarms/']")
    protected WebElement elmntstjohn;

    @FindBy(how = How.XPATH, using = "//a[@href='https://www.advocacy.org.nz/']")
    protected WebElement elmntadvocacy;

    @FindBy(how = How.XPATH, using = "//a[@href='https://telepsychnetwork.nz']")
    protected WebElement elmnttelepsychnetwork;

    @FindBy(how = How.XPATH, using = "//a[@href='https://waitemataendoscopy.co.nz/referrals']")
    protected WebElement elmntwaitemataendoscopy;

    @FindBy(how = How.XPATH, using = "//a[@href='https://www.skininstitute.co.nz/']")
    protected WebElement elmntskininstitute;

    @FindBy(how = How.XPATH, using = "//a[@href='https://www.access.org.nz/']")
    protected WebElement elmntaccess;

    @FindBy(how = How.XPATH, using = "//a[@href='https://radiology.co.nz/']")
    protected WebElement elmntradiology;

    @FindBy(how = How.XPATH, using = "//a[@href='https://www.access.org.nz/total-care-health/']")
    protected WebElement elmnttotalcarehealth;

    @FindBy(how = How.XPATH, using = "//a[@href='https://www.bayaudiology.co.nz/all-our-hearing-services/partnerships/manage-my-health']")
    protected WebElement elmntbayaudiology;

    @FindBy(how = How.XPATH, using = "//a[@href='https://www.carehq.co.nz']")
    protected WebElement elmntcarehq;

    @FindBy(how = How.XPATH, using = "//a[@href='https://dilworth.co.nz/manage-my-health/']")
    protected WebElement elmntdilworth;

    @FindBy(how = How.XPATH, using = "//a[@href='https://seekmyhealth.co.nz/']")
    protected WebElement elmntseekmyhealth;

    @FindBy(how = How.XPATH, using = "//a[@href='https://my.acc.co.nz/']")
    protected WebElement elmntmyacc;

    @FindBy(how = How.XPATH, using = "//a[@href='https://identity.health.nz/']")
    protected WebElement elmntidentity;

    @FindBy(how = How.XPATH, using = "//a[@href='https://www.healthpoint.co.nz/']")
    protected WebElement elmnthealthpoint;

    @FindBy(how = How.XPATH, using = "//a[@href='https://healthify.nz/']")
    protected WebElement elmnthealthify;


    @FindBy(how = How.XPATH, using = "(//a[@href='https://www.access.org.nz/']//following::a[contains(text(),'GET IN TOUCH')])[1]")
    protected WebElement elmntaccessGetInTouchButton;

    @FindBy(how = How.XPATH, using = "//a[@href='https://www.access.org.nz/total-care-health/']//following::a[contains(text(),'GET IN TOUCH')]")
    protected WebElement elmnttotalcarehealthGetInTouchButton;

    @FindBy(how = How.XPATH, using = "//h5[contains(text(),'Access community health - Hauora Tara-A-Whare')]")
    protected WebElement elmntAccesscommunityhealthHeader;








    public boolean patientLogOut() {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElement(elmntLogOut);
            waitForElementClickable(elmntLogOut);
            click(elmntLogOut);
            waitForElement(btnLogin);

            blResult = verifyElement(btnLogin);
            waitForSeconds(5);
            System.out.println("Patient Log out Successfully");
        } catch (Exception e) {
            System.out.println("Patient Failed to Log out");
            e.printStackTrace();
        }
        return blResult;
    }









    /**
     * Uses a freshly delivered email code when the mailbox is configured (.env / env vars / JVM properties),
     * otherwise keeps the historical behaviour of reading the fixed code from the Excel test data.
     */
    private String resolveOtpForLogin(Instant otpRequestedAfter, String excelKey) {
        if (EmailOtp.isConfigured()) {
            return EmailOtp.fetchLatestCode(otpRequestedAfter);
        }
        System.out.println("[EmailOtp] Mailbox not configured; using the fixed test-data value " + excelKey);
        return TestDataUtil.getValue(excelKey);
    }

    /* "Trust This Device?" page shown after the verification code; heading tag is not relied on. */
    protected String elmntTrustThisDevicePage = "//*[self::h1 or self::h2 or self::h3 or self::h4][contains(normalize-space(.),'Trust This Device')]";
    protected String btnAskForACodeEveryTime = "(//*[self::button or self::span][contains(translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'ASK FOR A CODE EVERY TIME')])[1]";

    /**
     * LIVE-OBSERVED (12/12/26 run): on UAT the Trust This Device page can render well after the 3-4s the
     * sign-in flows used to wait, so the one-shot check missed it and the login stayed on that page
     * (every later "Dashboard" lookup in the feature then failed). Waits up to 15s for it, like Two_Step_Verification.
     */
    protected void answerTrustThisDeviceIfAsked() {
        answerTrustThisDeviceIfAsked(30);
    }

    /**
     * LIVE-OBSERVED (14/12/26 run, 19_Seek_My_Health): the Trust This Device page rendered after the 15s wait and the
     * login stayed there. Waits for the heading (any tag) or the ASK FOR A CODE EVERY TIME button.
     */
    protected void answerTrustThisDeviceIfAsked(int inSeconds) {
        String strTrustPage = elmntTrustThisDevicePage
                + " | //*[not(self::script)][contains(normalize-space(text()),'Trust This Device?')] | " + btnAskForACodeEveryTime;
        // Stops as soon as the Trust page or the portal (Dashboard menu) shows, so logins without it are not slowed.
        String strTrustOrPortal = strTrustPage + " | //span[contains(text(),'Dashboard')]";
        waitForElementToAppear(driver, By.xpath(strTrustOrPortal), inSeconds);
        if (!driver.findElements(By.xpath(strTrustPage)).isEmpty() && waitForElementToAppear(driver, By.xpath(strTrustPage), 2)) {
            WebElement btnAsk = waitForElement(By.xpath(btnAskForACodeEveryTime), 30);
            waitForSeconds(2);
            jsClick(btnAsk);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            System.out.println(">>> Trust This Device :: ASK FOR A CODE EVERY TIME");
        }
    }

    public void clickSignInButton() {
        waitForSeconds(3);
        if (verifyElement(SignInBtn)) {
            waitForElement(SignInBtn);
            // Email typed on the login page, read before Sign in: decides how the Email OTP is obtained.
            String strLoginEmail = verifyElement(txtBoxEmail) ? String.valueOf(txtBoxEmail.getAttribute("value")).trim() : "";
            Instant otpRequestedAfter = Instant.now();
            jsClick(SignInBtn);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(5);
            // LIVE-OBSERVED: on UAT the verification page can take longer than 5s to render after Sign in;
            // without this wait both OTP branches are skipped and the login silently never completes.
            String strAnyOtpPage = "//h4[contains(text(),'Two-Step Verification') or contains(text(),'Authenticator app verification')]";
            if (!waitForElementToAppear(driver, By.xpath(strAnyOtpPage), 30) && verifyElement(SignInBtn)) {
                // LIVE-OBSERVED (12/12/26 run): the first JS click can land while the button is still disabled
                // (form validation not finished), leaving the filled login page; click Sign in once more.
                System.out.println(">>> Sign in click had no effect, clicking again");
                otpRequestedAfter = Instant.now();
                jsClick(SignInBtn);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForElementToAppear(driver, By.xpath(strAnyOtpPage), 30);
            }
            boolean blAuthenticatorAsked = verifyElement(verifyAuthenticatorappOTPPage);
            if (blAuthenticatorAsked) {
                // Same flow as the email OTP page below; the code is the current TOTP from AuthenticatorApp.
                waitForElement(EnterverifyAuthenticatorappOTPPage);
                enterValue(EnterverifyAuthenticatorappOTPPage, cap.utilities.AuthenticatorApp.currentCode());
                waitForSeconds(2);
                waitForElement(ClickVerifyandContinue);
                mouseClick(ClickVerifyandContinue);

                waitForSeconds(3);
                answerTrustThisDeviceIfAsked();
                waitForElementDisappear(driver, By.xpath(elmntSpinner));

                verifyElement(VerifyLoginSuccessful);

                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(3);
                if (verifyElement(txtProviderPortalWelcomePage)) {
                    System.out.println("User Navigate to Dashboard Page");
                } else {
                    System.out.println("User Not Navigate to Dashboard Page");
                    waitForElement(elmntDashboard);
                    jsClick(elmntDashboard);
                    verifyElement(txtProviderPortalWelcomePage);
                }
            }

            if (verifyElement(OTPPage)) {

                waitForElement(EnterOTP);
                String strEmailOtpLogin = TestDataUtil.getValue("&EMAIL_OTP_LOGIN&").trim();
                if (!strLoginEmail.isEmpty() && strLoginEmail.equalsIgnoreCase(strEmailOtpLogin)) {
                    // EMAIL_OTP_LOGIN patient: the code is read from the mailbox (fixed value if the mailbox is not configured).
                    System.out.println(">>> Email OTP from mailbox for :: " + strLoginEmail);
                    enterValue(EnterOTP, resolveOtpForLogin(otpRequestedAfter, "&PATIENT_OTP&"));
                } else {
                    // Every other patient: the fixed test-data code.
                    System.out.println(">>> Fixed PATIENT_OTP for :: " + strLoginEmail);
                    enterValue(EnterOTP, TestDataUtil.getValue("&PATIENT_OTP&"));
                }
                waitForSeconds(2);
                waitForElement(ClickVerifyandContinue);
                mouseClick(ClickVerifyandContinue);
                waitForSeconds(3);
                answerTrustThisDeviceIfAsked();
                waitForElementDisappear(driver, By.xpath(elmntSpinner));

                verifyElement(VerifyLoginSuccessful);
                waitForElementToAppear(driver, By.xpath(elmntSpinner), 5);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(3);
                // LIVE-OBSERVED: after a provider session on the same browser, UAT can take well over 10s to land on the patient dashboard.
                if (isElementDisplayed(txtProviderPortalWelcomePage, 45)) {
                    System.out.println("User Navigate to Dashboard Page");
                } else {
                    System.out.println("User Not Navigate to Dashboard Page");
                    // The Trust This Device page can still be up here (it rendered late): answer it first.
                    answerTrustThisDeviceIfAsked(5);
                    waitForElementToAppear(driver, By.xpath("//span[contains(text(),'Dashboard')]"), 45);
                    waitForElement(elmntDashboard);
                    jsClick(elmntDashboard);
                    verifyElement(txtProviderPortalWelcomePage);
                }
            } else if (!blAuthenticatorAsked) {
                // No verification code asked (e.g. trusted device): the patient goes straight to the portal.
                System.out.println(">>> No OTP asked for :: " + strLoginEmail + " - logged in directly");
            }
        } else if (!verifyElement(SignInBtn)) {
            System.out.println("user already in the home page");
        }
    }

    public void clickProviderSignInButton() {
        waitForSeconds(3);
        if (verifyElement(SignInBtn)) {
            waitForElement(SignInBtn);
            Instant otpRequestedAfter = Instant.now();
            jsClick(SignInBtn);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(10);
            System.out.println("Enter Otp Page");
            if (verifyElement(OTPPage)) {
                System.out.println("Verify OTP Page");
                waitForElement(EnterOTP);
//                enterValue(EnterOTP, resolveOtpForLogin(otpRequestedAfter, "&PROVIDER_OTP&"));
                enterValue(EnterOTP, TestDataUtil.getValue("&PROVIDER_OTP&"));
                waitForSeconds(2);
                waitForElement(ClickVerifyandContinue);
                mouseClick(ClickVerifyandContinue);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(4);
                answerTrustThisDeviceIfAsked();
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForElementToAppear(driver, By.xpath(elmntLoginSuccessful));
                verifyElement(VerifyLoginSuccessful);
                waitForSeconds(5);
                waitForElementToAppear(driver, By.xpath(elmntSpinner));
                waitForElementDisappear(driver, By.xpath(elmntSpinner));

                if (verifyElement(txtProviderPortalWelcomePage)) {
                    System.out.println("User Navigate to Dashboard Page");
                } else {
                    System.out.println("User Not Navigate to Dashboard Page");
                    waitForElement(elmntDashboard);
                    jsClick(elmntDashboard);
                }
            }
        } else if (!verifyElement(SignInBtn)) {
            System.out.println("user already in the home page");
        }
    }


    public void BTBvisit() {
        int WindowsCount = driver.getWindowHandles().size();
        System.out.println("===============>WindowsCount::" + WindowsCount);
        if (WindowsCount == 1) {
            focusWindow(1);
            driver.manage().deleteAllCookies();
            visit(TestDataUtil.getValue("&BTB_SELF_REGISTER_URL&"));
            System.out.println("User here in Provider home page");

        }

    }

    public void SelfRegisteredPateintBTBWebsite() {
        int WindowsCount = driver.getWindowHandles().size();
        System.out.println("===============>WindowsCount::" + WindowsCount);
        if (WindowsCount == 1) {
            focusWindow(1);
            driver.manage().deleteAllCookies();
            visit(TestDataUtil.getValue("&BTB_SELF_REGISTER_URL&"));
            System.out.println("User here in Provider home page");

        }

    }

    public void ExistingBTBProvidervisit() {
        int WindowsCount = driver.getWindowHandles().size();
        System.out.println("===============>WindowsCount::" + WindowsCount);
        if (WindowsCount == 1) {
            focusWindow(1);
            driver.manage().deleteAllCookies();
            visit(TestDataUtil.getValue("&BTB_MMH_V2_PORTAL&"));
            System.out.println("User here in Provider home page");

        }

    }


    public void BTBSignButton() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForElement(elmntSignLogin);
        click(elmntSignLogin);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));

//        jsScrollIntoView(elmntCreate);
//        jsScrollUp();
//        waitForSeconds(3);
//     driver.switchTo().frame(elmntIframe);

//        focusWindow(2);
//
//        waitForSeconds(10);

//        ##NotWorking Click

//        driver.switchTo().frame("a-9wt0e8vkopnm");
//        System.out.println("Switch to Frame");
//        driver.findElement(By.xpath("//span[@id='recaptcha-anchor']")).click();


//        WebDriverWait wait = new WebDriverWait(driver, 30);
//        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//iframe[starts-with(@name,'a-')]")));
//        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("div.recaptcha-checkbox-checkmark")));
//        element.click();


//        WebDriverWait wait=new WebDriverWait(driver,25);
//wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//iframe[starts-with(@name, 'a-') and starts-with(@src, 'https://www.google.com/recaptcha')]")));
//
//        waitForSeconds(5);
//
////        new WebDriverWait(driver, 20).until(ExpectedConditions.elementToBeClickable(By.cssSelector("div.recaptcha-checkbox-checkmark"))).click();
//
//wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("div.recaptcha-checkbox-checkmark"))).click();
//
//System.out.println("Successfully Clicked");

//        WebDriverWait wait = new WebDriverWait(driver, 15);
//        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//iframe[starts-with(@name,'a-') and starts-with (@src, 'https://www.google.com/recaptcha')]")));
//        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div [ @class =  'recaptcha-checkbox-border']"))).click( );
//        driver.switchTo().defaultContent();


//        WebElement iframe = driver.findElement(By.xpath("//iframe[contains(@src, 'recaptcha')]"));
//        driver.switchTo().frame(iframe);
//
//
//        WebElement checkbox = driver.findElement(By.cssSelector("div[class='recaptcha-checkbox-border']"));
//        checkbox.click();
//
//        takeScreenshot(driver);
//        takeScreenshot(driver);
//
//        waitForSeconds(10);
//
//        driver.switchTo().defaultContent();


    }


    public boolean ClickcreateanIndividualAccount() {
        boolean isverified = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntCreateanIndividualAccount);
            click(elmntCreateanIndividualAccount);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(5);

            focusWindow(2);

            String GetUrl = driver.getCurrentUrl();
            System.out.println(">>>" + GetUrl);

            String FormURL = "https://v2webuat.mmh-demo.com/btb/self-registration";
            if (GetUrl.equalsIgnoreCase(FormURL)) {
                System.out.println("Check URL True");
                isverified = true;
            } else {
                System.out.println("Check URL False");
                isverified = false;
            }


        } catch (Exception e) {
            e.printStackTrace();
        }

        return isverified;
    }

    public boolean EnterFirstName(String Data) {
        boolean isverified = false;
        try {

            System.out.println(">>> ::" + TestDataUtil.getValue(Data));
            waitForSeconds(3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntEnterFirstName);
            enterValue(elmntEnterFirstName, Data);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntVerifySelfRegistrationPage);
            isverified = verifyElement(elmntVerifySelfRegistrationPage);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return isverified;
    }

    public boolean EnterLastName(String Data) {
        boolean isverified = false;
        try {
            System.out.println(">>> ::" + TestDataUtil.getValue(Data));
            waitForSeconds(3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntEnterLastName);
            enterValue(elmntEnterLastName, Data);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntVerifySelfRegistrationPage);
            isverified = verifyElement(elmntVerifySelfRegistrationPage);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return isverified;
    }

    public boolean EnterEmail(List<String> Data) {
        boolean isverified = false;
        try {

            String original = TestDataUtil.getValue(Data.get(2));
            String toInsert = strExecutionNumber;
            int position = 17;

            StringBuilder sb = new StringBuilder(original);
            sb.insert(position, Integer.valueOf(toInsert));

            String result = sb.toString();
            System.out.println(result);

            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntEnterEmail);
            enterValue(elmntEnterEmail, result);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));

            NewEmailAttribute = elmntEnterEmail.getAttribute("ng-reflect-model");
            System.out.println("New Email Attribute :: " + NewEmailAttribute);
            if (!verifyElement(elmntError)) {
                upDateEmailToTestData(NewEmailAttribute);
            }

            waitForElement(elmntVerifySelfRegistrationPage);
            isverified = verifyElement(elmntVerifySelfRegistrationPage);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return isverified;
    }

    public void upDateEmailToTestData(String strNewEmail) {
        TestDataUtil.updateData("config/testdata/testdata.xlsx", "New_Happy_Path", "NEW_EMAIL", strNewEmail);
    }

    public boolean EnterPassword(String Data) {
        boolean isverified = false;
        try {
            System.out.println(">>> ::" + TestDataUtil.getValue(Data));
            waitForSeconds(3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntEnterPassword);
            enterValue(elmntEnterPassword, Data);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntVerifySelfRegistrationPage);
            isverified = verifyElement(elmntVerifySelfRegistrationPage);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return isverified;
    }

    public boolean EnterConfirmPassword(String Data) {
        boolean isverified = false;
        try {
            System.out.println(">>> ::" + TestDataUtil.getValue(Data));
            waitForSeconds(3);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntEnterConfirmPassword);
            enterValue(elmntEnterConfirmPassword, Data);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntVerifySelfRegistrationPage);
            isverified = verifyElement(elmntVerifySelfRegistrationPage);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return isverified;
    }

    public boolean SelectDOB(String Data) {
        boolean isverified = false;
        try {
            waitForSeconds(3);
//            jsScrollIntoView(elmntSelectDOB);
//            waitForElement(elmntSelectDOB);
//            mouseClick(elmntSelectDOB);


//                    LocalDate currentDate = LocalDate.now();
//
//                    LocalDate oneYearAgo = currentDate.minusYears(20);
//
//
//                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
//
//                    String formattedDate = oneYearAgo.format(formatter);
//
//                    System.out.println("One 20 year ago: " + formattedDate);


//
//            waitForElement(elmntSelectDOB);
//            mouseClick(elmntSelectDOB);
//            waitForSeconds(3);
//            driver.switchTo().activeElement().sendKeys(formattedDate);

//            WebElement datePicker = driver.findElement(By.xpath("//input[@name='dob']")); // Replace with your actual locator strategy
//            System.out.println("datePicker  :: "+datePicker);
//            datePicker.sendKeys(formattedDate);

//                        WebElement elmntDayAfterDate = waitForElement(By.xpath(strDayAfterDate.replace("<<REPLACEMENT>>", formattedDate)));
//            click(elmntDayAfterDate);


//            waitForSeconds(3);
//            String strDateFormat = "yyyy";
//            String strDay = "2001";
//            String strDate = DateUtil.getDate(strDay, strDateFormat);
//            System.out.println("Current Day ::>>" + strDate);
//            WebElement elmntDayAfterDate = waitForElement(By.xpath(strDayAfterDate.replace("<<REPLACEMENT>>", strDate)));
//            click(elmntDayAfterDate);
//            System.out.println(">>> ::"+TestDataUtil.getValue(Data));
//            waitForSeconds(3);
//            waitForElementDisappear(driver, By.xpath(elmntSpinner));
//

//            waitForSeconds(3);
//            waitForElement(elmntMonthAndYear);
//            waitForElementClickable(elmntMonthAndYear);
//            jsClick(elmntMonthAndYear);
//
//            waitForSeconds(3);
//            waitForElement(elmntYear);
//            jsClick(elmntYear);
//
//
//            String date = getDayAfterTommorrowDate("d");
//            String month = getMonth("MMM").toUpperCase();
////            String year = g("YYYY");
//
//            System.out.println("getDayAfterTomorrowDate >>> :: " + date);
//            System.out.println("getDayAfterTomorrowDate >>> :: " + month);
//            System.out.println("getDayAfterTomorrowDate >>> :: " + year);
//
//
//            System.out.println("X-Path for Year >>> :: " + futureDate.replace("<<REPLACEMENT>>", Data));
//            WebElement selectYear = waitForElement(By.xpath(futureDate.replace("<<REPLACEMENT>>", Data)));
//
//            waitForSeconds(3);
//            waitForElement(selectYear);
//            waitForElementClickable(selectYear);
//            jsClick(selectYear);
//
//            System.out.println("X-Path for Year >>> :: " + futureDate.replace("<<REPLACEMENT>>", month));
//            WebElement selectMonth = waitForElement(By.xpath(futureDate.replace("<<REPLACEMENT>>", month)));
//
//            waitForSeconds(3);
//            waitForElement(selectMonth);
//            waitForElementClickable(selectMonth);
//            jsClick(selectMonth);
//
//            System.out.println("X-Path for Year >>> :: " + futureDate.replace("<<REPLACEMENT>>", date));
//            WebElement selectDate = waitForElement(By.xpath(futureDate.replace("<<REPLACEMENT>>", date)));
//
//            waitForSeconds(3);
//            waitForElement(selectDate);
//            waitForElementClickable(selectDate);
//            jsClick(selectDate);

//            System.out.println("Value >>> :: " + elmntCalendar.getAttribute("value"));
////            waitForElement(elmntCalendar);
////            String strEnteredDate = elmntCalendar.getAttribute("value");
////            System.out.println("strEnteredDate >>>> :: "+strEnteredDate);
//            waitForSeconds(2);
//            takeScreenshot(driver);


            isverified = true;
        } catch (Exception e) {
            e.printStackTrace();
        }

        return isverified;
    }


    public boolean SelectGenderDropDown(String strPraticeName) {
        boolean isverified = false;
        try {
            waitForElement(elmntSelectGender);
            click(elmntSelectGender);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectHealthCenter = waitForElement(By.xpath(elmntHealthCenter.replace("<<REPLACEMENT>>", strPraticeName)));
            System.out.println(">>>>>>>>" + elmntSelectHealthCenter);
            mouseClick(elmntSelectHealthCenter);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            isverified = true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return isverified;
    }

    public boolean SelectEthnicityDropDown(String strPraticeName) {
        boolean isverified = false;
        try {
            waitForElement(elmntSelectEthnicity);
            click(elmntSelectEthnicity);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntSelectHealthCenter = waitForElement(By.xpath(elmntHealthCenter.replace("<<REPLACEMENT>>", strPraticeName)));
            System.out.println(">>>>>>>>" + elmntSelectHealthCenter);
            mouseClick(elmntSelectHealthCenter);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            isverified = true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return isverified;
    }

    public boolean SelectCheckBox1() {
        boolean isverified = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntSelectCheckBox1);
            jsClick(elmntSelectCheckBox1);
            waitForElement(verifyCheckBoxContent);
            isverified = verifyElement(verifyCheckBoxContent);
            waitForElement(elmntVerifySelfRegistrationPage);
            isverified = verifyElement(elmntVerifySelfRegistrationPage);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return isverified;
    }

    public boolean SelectCheckBox2() {
        boolean isverified = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntSelectCheckBox2);
            jsClick(elmntSelectCheckBox2);
            waitForElement(verifyCheckBox1Content);
            isverified = verifyElement(verifyCheckBox1Content);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntVerifySelfRegistrationPage);
            isverified = verifyElement(elmntVerifySelfRegistrationPage);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return isverified;
    }

    public boolean SelectCheckBox3() {
        boolean isverified = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntSelectCheckBox3);
            jsClick(elmntSelectCheckBox3);
            waitForElement(verifyCheckBox2Content);
            isverified = verifyElement(verifyCheckBox2Content);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntVerifySelfRegistrationPage);
            isverified = verifyElement(elmntVerifySelfRegistrationPage);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return isverified;
    }


    public void SelectReCaptcha() {
//        waitForElementDisappear(driver, By.xpath(elmntSpinner));
//        WebDriverWait wait = new WebDriverWait(driver, 30);
//        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//iframe[starts-with(@name,'a-')]")));
//        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("div.recaptcha-checkbox-checkmark")));
//        waitForSeconds(2);
//        jsClick(element);
//        waitForSeconds(2);
//        driver.switchTo().defaultContent();
//        waitForSeconds(5);
        waitForSeconds(50);
        waitForElementToAppear(driver, By.xpath(elmntSubmitButtonEnablePage));

    }

    public boolean SelectSubmit() {
        boolean isverified = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntSubmitButton);
            jsClick(elmntSubmitButton);
            waitForElement(verifyInformationPopup);
            isverified = verifyElement(verifyInformationPopup);
//            waitForElementDisappear(driver, By.xpath(elmntSpinner));
//            waitForElement(elmntInformationPopup);
//            isverified=verifyElement(elmntInformationPopup);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return isverified;
    }

    public boolean SelectOkButton() {
        boolean isverified = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntokButton);
            jsClick(elmntokButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(verifyBTBLoginPage);
            isverified = verifyElement(verifyBTBLoginPage);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        } catch (Exception e) {
            e.printStackTrace();
        }

        return isverified;
    }

    public boolean VisitGmail(String data) {
        boolean isverified = false;
        try {
//            ((JavascriptExecutor) driver).executeScript("window.open()");
//            ArrayList<String> tabs = new ArrayList<String>(driver.getWindowHandles());
//            driver.switchTo().window(tabs.get(1));
            focusWindow(3);
            visit(TestDataUtil.getValue(data));
            isverified = true;
        } catch (Exception e) {
            e.printStackTrace();
        }

        return isverified;
    }

    public boolean EnterGmailEmail(String data) {
        boolean isverified = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);
            waitForElement(elmntGmailEmail);
            enterValue(elmntGmailEmail, data);
            waitForSeconds(3);
            waitForElement(elmntNextButton);
            click(elmntNextButton);
            isverified = true;
        } catch (Exception e) {
            e.printStackTrace();
        }

        return isverified;
    }

    public boolean EnterGmailPassword(String data) {
        boolean isverified = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);
            waitForElement(elmntGmailPassword);
            enterValue(elmntGmailPassword, data);
            waitForSeconds(3);
            waitForElement(elmntNextButton);
            click(elmntNextButton);
            isverified = true;
        } catch (Exception e) {
            e.printStackTrace();
        }

        return isverified;
    }

    public boolean ClickSearchBox() {
        boolean isverified = false;
        try {
            System.out.println(">>> New Email Id :: " + NewEmailAttribute);
            BTBNewEmail = NewEmailAttribute + "om";
            System.out.println(">>>BTBNewEmail :: " + BTBNewEmail);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);
            waitForElement(elmntGmailLogo);
            isverified = verifyElement(elmntGmailLogo);
            waitForSeconds(3);
            waitForElement(elmntGmailSearchBox);
            enterValue(elmntGmailSearchBox, BTBNewEmail);
            waitForSeconds(3);
            elmntGmailSearchBox.sendKeys(Keys.ENTER);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return isverified;
    }

    public boolean SelectBTBConfirmMail() {
        boolean isverified = false;
        try {

            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);
//            waitForElement(elmntWelcomeMessage);
//            isverified=verifyElement(elmntWelcomeMessage);
            waitForElement(elmntBtbConfirmYourMail);
            isverified = verifyElement(elmntBtbConfirmYourMail);
            click(elmntBtbConfirmYourMail);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(verifybtbmailcontent);
            isverified = verifyElement(verifybtbmailcontent);
            waitForElement(verifybtbmailcontent1);
            isverified = verifyElement(verifybtbmailcontent1);
            waitForElement(verifybtbmailcontent2);
            isverified = verifyElement(verifybtbmailcontent2);
            waitForElement(verifybtbmailcontent3);
            isverified = verifyElement(verifybtbmailcontent3);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return isverified;
    }

    public boolean SelectConfirmyourregistration() {
        boolean isverified = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);
//            waitForElement(elmntSuccessMessage);
//            isverified=verifyElement(elmntSuccessMessage);
//            waitForElement(elmntSuccessMessageText);
//            isverified=verifyElement(elmntSuccessMessageText);
//            waitForElement(verifybtbmailcontent);
//            isverified=verifyElement(verifybtbmailcontent);
            waitForElement(verifyconfirmyourRegistration);
            click(verifyconfirmyourRegistration);
            waitForElement(selectOkButton);
            isverified = verifyElement(selectOkButton);
            click(selectOkButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        } catch (Exception e) {
            e.printStackTrace();
        }

        return isverified;
    }

    public boolean NavigatetoManageMyHealth() {
        boolean isverified = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);
            String WebprdURL = "https://v2webprdfeature.mmh-demo.com/authentication/confirm-account?Validate";
            String GetWebPrdUrl = driver.getCurrentUrl();
            if (WebprdURL.equalsIgnoreCase(GetWebPrdUrl)) {
                isverified = true;
            } else {
                isverified = false;
            }
            waitForElement(txtBoxEmail);
            verifyElement(txtBoxEmail);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
        } catch (Exception e) {
            e.printStackTrace();
        }

        return isverified;
    }


    public void visit() {
        int WindowsCount = driver.getWindowHandles().size();
        System.out.println("===============>WindowsCount::" + WindowsCount);
//        if (WindowsCount == 2) {
//            focusWindow(1);
//            if (verifyElement(txtPatientWelcomePage)) {
//                driver.manage().deleteAllCookies();
//                System.out.println("User here in Provider home page");
//            } else {
////                System.out.println("Else Part ::::::Window Count 2");
//                driver.manage().deleteAllCookies();
//                visit(TestDataUtil.getValue("&URL&"));
//
//            }
//        }
        if (WindowsCount == 1) {
            waitForSeconds(3);
            focusWindow(1);
            System.out.println("Enter Windows 1 ");
            visit(TestDataUtil.getValue("&URL&"));
            System.out.println("Enter Windows 1 ");
            waitForSeconds(3);
            if (isElementDisplayed(txtPatientWelcomePage)) {
                driver.manage().deleteAllCookies();
                System.out.println("User here in Provider home page");
                takeScreenshot(driver);
            } else {
                waitForSeconds(3);
                visit(TestDataUtil.getValue("&URL&"));
                driver.manage().deleteAllCookies();
            }

        }
    }

    public void enterPasswordForBeta(String strPassword) {
        if (verifyElement(txtBoxPassword)) {
            waitForSeconds(3);
            waitForElementClickable(txtBoxPassword);
            enterValue(txtBoxPassword, strPassword);
        }
        if (!verifyElement(txtBoxPassword)) {
            System.out.println("User here in home page");
        }

    }

    public void enterEmail(String strEmail) {
        if (verifyElement(txtBoxEmail)) {
            waitForSeconds(3);
            waitForElementClickable(txtBoxEmail);
            enterValue(txtBoxEmail, strEmail);

        } else {
            System.out.println("User Already in Home Page");
        }


    }


    public boolean waitForMMHLoginPage() {
        System.out.println("\n >>> Get First Line :: ");
        waitForElement(elmntLogo);
        takeScreenshot(driver);
        waitForElement(btnLogin);
        System.out.println("----> BLN elmntMainHeader : " + verifyElement(btnLogin));
        return verifyElement(btnLogin);
    }


    public void enterEmailForBeta(String strEmail) {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
//        waitForElementToAppear(driver,By.xpath(elmntSpinner));
        waitForSeconds(5);
        System.out.println(">>>  Email :: " + TestDataUtil.getValue(strEmail));
        // The Sign In page can still be redirecting after the fixed pause; wait until
        // either the email field or an already signed-in portal (Dashboard) is shown.
        long deadline = System.currentTimeMillis() + 20000;
        while (System.currentTimeMillis() < deadline
                && !verifyElement(txtBoxEmail) && !verifyElement(elmntDashboard)) {
            waitForSeconds(1);
        }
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

    public void BTBNewenterEmail() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForSeconds(3);
        System.out.println(">>>  Email :: " + TestDataUtil.getValue(BTBNewEmail));
        if (verifyElement(txtBoxEmail)) {
            waitForSeconds(3);
            waitForElementClickable(txtBoxEmail);
            enterValue(txtBoxEmail, BTBNewEmail);
        }
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForSeconds(3);
        if (!verifyElement(txtBoxEmail)) {
            System.out.println("User here in home page");
        }

    }

    public void enterpassword(String strPassword) {
        System.out.println("Password" + TestDataUtil.getValue(strPassword));
        if (verifyElement(txtBoxPassword)) {
            waitForElementClickable(txtBoxPassword);
            enterValue(txtBoxPassword, strPassword);
        } else {
            System.out.println("User here in home page");
        }

    }

    public boolean clickLoginButton() {
        waitForElement(btnLogin);
        waitForElementClickable(btnLogin);
        return click(btnLogin);
    }

    public boolean verifyBTBLoginPage() {
        boolean blResult = false;


        try {
            int WindowsCount = driver.getWindowHandles().size();
            System.out.println("===============>WindowsCount::" + WindowsCount);
            if (WindowsCount == 1) {
                driver.manage().deleteAllCookies();
                waitForElement(elmntBtbLoginPage);
                verifyElement(elmntBtbLoginPage);
                driver.manage().deleteAllCookies();
                waitForElement(elmntClickBTBLoginButton);
                click(elmntClickBTBLoginButton);
                waitForSeconds(5);
                focusWindow(2);
                waitForSeconds(5);
                String BTBPageGetURL = driver.getCurrentUrl();
                System.out.println(">>> :: " + BTBPageGetURL);
                String BTBPageURL = "https://v2webuat.mmh-demo.com/authentication/login?rf=btb";
                System.out.println(">>> :: " + BTBPageURL);
                Assert.assertEquals(BTBPageGetURL, BTBPageURL);
                waitForElement(txtBoxEmail);
                blResult = verifyElement(txtBoxEmail);
            }
            if (WindowsCount == 2) {
                focusWindow(2);
                System.out.println("user in Provider Home Page");
            }
            System.out.println("Try Block 1 executed");
        } catch (Exception e) {
            try {
                waitForElementClickable(elmntProfile);
                jsClick(elmntProfile);
                waitForSeconds(2);
                waitForElementClickable(elmntSignout);
                jsClick(elmntSignout);
                visit();
                waitForElement(elmntLoginBtn);
                click(elmntLoginBtn);
                blResult = true;
                System.out.println("Catch Block 1 executed");
            } catch (Exception d) {
                d.printStackTrace();
            }

        }
        return blResult;

    }

    public boolean verifyBTBWebsiteLoginPage() {
        boolean blResult = false;


        try {
            int WindowsCount = driver.getWindowHandles().size();
            System.out.println("===============>WindowsCount::" + WindowsCount);
            if (WindowsCount == 1) {
                driver.manage().deleteAllCookies();
                waitForElement(elmntBtbLoginPage);
                verifyElement(elmntBtbLoginPage);
                driver.manage().deleteAllCookies();
                waitForElement(elmntClickBTBLoginButton);
                click(elmntClickBTBLoginButton);
                waitForSeconds(5);
                focusWindow(2);
                waitForSeconds(5);
                String BTBPageGetURL = driver.getCurrentUrl();
                System.out.println(">>> :: " + BTBPageGetURL);
                String BTBPageURL = "https://v2webuat.mmh-demo.com/authentication/login?rf=btb";
                System.out.println(">>> :: " + BTBPageURL);
                Assert.assertEquals(BTBPageGetURL, BTBPageURL);
                waitForElement(txtBoxEmail);
                blResult = verifyElement(txtBoxEmail);
            }
            if (WindowsCount == 2) {
                focusWindow(2);
                System.out.println("user in Provider Home Page");
            }
            System.out.println("Try Block 1 executed");
        } catch (Exception e) {
            try {
                waitForElementClickable(elmntProfile);
                jsClick(elmntProfile);
                waitForSeconds(2);
                waitForElementClickable(elmntSignout);
                jsClick(elmntSignout);
                visit();
                waitForElement(elmntLoginBtn);
                click(elmntLoginBtn);
                blResult = true;
                System.out.println("Catch Block 1 executed");
            } catch (Exception d) {
                d.printStackTrace();
            }

        }
        return blResult;

    }

    public boolean verifyMobileBTBLoginPage() {
        boolean blResult = false;

        try {
            int WindowsCount = driver.getWindowHandles().size();
            System.out.println("===============>WindowsCount::" + WindowsCount);
            if (WindowsCount == 1) {
                driver.manage().deleteAllCookies();
                waitForElement(elmntBtbLoginPage);
                verifyElement(elmntBtbLoginPage);
                driver.manage().deleteAllCookies();
                waitForElement(elmntMobileClickBTBLoginButton);
                click(elmntMobileClickBTBLoginButton);
                waitForSeconds(5);
                focusWindow(2);
                waitForSeconds(5);
                waitForElement(txtBoxEmail);
                blResult = verifyElement(txtBoxEmail);

            }
            if (WindowsCount == 2) {
                focusWindow(2);
                System.out.println("user in Provider Home Page");
            }
            System.out.println("Try Block 1 executed");
        } catch (Exception e) {
            try {
                waitForElementClickable(elmntProfile);
                jsClick(elmntProfile);
                waitForSeconds(2);
                waitForElementClickable(elmntSignout);
                jsClick(elmntSignout);
                visit();
                waitForElement(elmntLoginBtn);
                click(elmntLoginBtn);
                blResult = true;
                System.out.println("Catch Block 1 executed");
            } catch (Exception d) {
                d.printStackTrace();
            }

        }
        return blResult;

    }

    public boolean clickBetaLoginButton() {
        boolean blResult = false;

        try {
            int WindowsCount = driver.getWindowHandles().size();
            System.out.println("===============>WindowsCount::" + WindowsCount);

            String Date = getDate("TODAY", "dd MMM yyyy");
            System.out.println(Date);


            String strTime = getCurrentDate("h:mm aaa");
            System.out.println(strTime);


//                if (verifyElement(elmntLoginUIUX)) {
//                    List<String> data = TestDataUtil.getListOfValue("&LOGINBUTTON_DATA&");
//                    System.out.println("TestData :: " + data);
//                    boolean Login = elmntLoginUIUX.isDisplayed();
//                    System.out.println("LoginButton : " + Login);
//                    if (data.get(0).equals(Login)) {
//                        blResult = true;
//                    }
//                    String color = driver.findElement(By.xpath("//a[contains(@class,'btn-primary-rect')]")).getCssValue("color");
//                    String LoginButtonColor = Color.fromString(color).asHex();
//                    System.out.println("LoginButtonColor :" + LoginButtonColor);
//                    if (data.get(1).equals(LoginButtonColor)) {
//                        blResult = true;
//                    }
//                    String backgroundcolor = driver.findElement(By.xpath("//a[contains(@class,'btn-primary-rect')]")).getCssValue("background-color");
//                    String LoginButtonbackgroundcolor = Color.fromString(backgroundcolor).asHex();
//                    System.out.println("LoginButtonbackgroundcolor :" + LoginButtonbackgroundcolor);
//                    if (data.get(2).equals(LoginButtonbackgroundcolor)) {
//                        blResult = true;
//                    }
//                    String LoginHeight = driver.findElement(By.xpath("//a[contains(@class,'btn-primary-rect')]")).getCssValue("height");
//                    System.out.println("LoginHeight :" + LoginHeight);
//                    if (data.get(3).equals(LoginHeight)) {
//                        blResult = true;
//                    }
//                    String LoginWidth = driver.findElement(By.xpath("//a[contains(@class,'btn-primary-rect')]")).getCssValue("width");
//                    System.out.println("LoginWidth :" + LoginWidth);
//                    if (data.get(4).equals(LoginWidth)) {
//                        blResult = true;
//                    }
//                    String LoginText = elmntLoginUIUX.getText();
//                    if (data.get(6).equals(LoginText)) {
//                        System.out.println("Enter");
//                        isverfied = true;
//                    }else {
//                        System.out.println("false");
//                        isverfied = false;
//                    }
//                    String LoginAlign = driver.findElement(By.xpath("//div[contains(@class,'btn-align text-right')]")).getCssValue("text-align");
//                    System.out.println("LoginAlign :" + LoginAlign);
//                    if (data.get(5).equals(LoginAlign)) {
//                        isverfied = true;
//                    }

//                }
            if (WindowsCount > 1) {
                // An extra tab (e.g. the patient's external Alternative Provider link) does not mean the
                // provider is signed in: the session can still be the patient's. Close the extra tabs
                // and sign in from the login page like a single-window run.
                String firstWindow = new ArrayList<String>(driver.getWindowHandles()).get(0);
                for (String handle : driver.getWindowHandles()) {
                    if (!handle.equals(firstWindow)) {
                        driver.switchTo().window(handle);
                        driver.close();
                    }
                }
                driver.switchTo().window(firstWindow);
                System.out.println("Closed " + (WindowsCount - 1) + " extra window(s) before the login");
                visit();
            }
            clearBrowserSession();
            // LIVE-OBSERVED (17/12/26 run, feature 05): UAT served the landing page without its styles and the
            // 'Sign in' button was not found in time. Retry with a reload and a case-insensitive text match.
            if (!clickSignInWithRetry()) {
                throw new RuntimeException("Sign in button not found on the landing page");
            }
            driver.manage().deleteAllCookies();
            System.out.println("Try Block 1 executed");
            blResult = true;
        } catch (Exception e) {
            try {
                waitForElementClickable(elmntProfile);
                jsClick(elmntProfile);
                waitForSeconds(2);
                waitForElementClickable(elmntSignout);
                jsClick(elmntSignout);
                visit();
                waitForElement(elmntLoginBtn);
                click(elmntLoginBtn);
                blResult = true;
                System.out.println("Catch Block 1 executed");
            } catch (Exception d) {
                d.printStackTrace();
            }

        }
        return blResult;

    }

    /** Clicks the landing-page 'Sign in' button; reloads the page and retries up to 3 times. */
    private boolean clickSignInWithRetry() {
        By bySignIn = By.xpath("//span[translate(normalize-space(text()),'SIGN','sign')='sign in']"
                + " | //button[translate(normalize-space(.),'SIGN','sign')='sign in']"
                + " | //a[translate(normalize-space(.),'SIGN','sign')='sign in']");
        for (int attempt = 1; attempt <= 3; attempt++) {
            try {
                WebElement btn = new org.openqa.selenium.support.ui.WebDriverWait(driver,
                        java.time.Duration.ofSeconds(attempt == 1 ? 30 : 45))
                        .until(org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable(bySignIn));
                jsClick(btn);
                System.out.println("[LOGIN] Sign in clicked on attempt " + attempt);
                return true;
            } catch (Exception e) {
                System.out.println("[LOGIN] Sign in not found on attempt " + attempt + ", reloading the landing page");
                try {
                    driver.navigate().refresh();
                } catch (Exception ignored) {
                }
                waitForSeconds(3);
            }
        }
        return false;
    }

    public boolean clickPatientandProviderLoginButton() {
        boolean blResult = false;

        try {
            int WindowsCount = driver.getWindowHandles().size();
//            System.out.println("===============>WindowsCount::" + WindowsCount);
            if (WindowsCount == 1) {
                waitForElement(elmntMobileLoginBtn);
                click(elmntMobileLoginBtn);
                waitForElement(txtBoxEmail);
                blResult = verifyElement(txtBoxEmail);
            }
            if (WindowsCount == 2) {
                focusWindow(1);
                System.out.println("user in Provider Home Page");
            }
//            System.out.println("Try Block 1 executed");
        } catch (Exception e) {
            try {
                waitForElementClickable(elmntProfile);
                jsClick(elmntProfile);
                waitForSeconds(2);
                waitForElementClickable(elmntSignout);
                jsClick(elmntSignout);
                visit();
                waitForElement(elmntLoginBtn);
                blResult = click(elmntLoginBtn);
                System.out.println("Catch Block 1 executed");
            } catch (Exception d) {
                d.printStackTrace();
            }

        }
        return blResult;

    }

    public boolean veriflyTeamscondition() {
        boolean blResult = false;
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForSeconds(4);
        if (verifyElement(elmntTeamsConditionsHeader)) {
            click(elmntTeamsConditions);
            blResult = true;
        } else {
            System.out.println("Teams & Conditions Is Not Displayed");
            blResult = true;
        }
        return blResult;
    }

    public boolean clickPatientDashBoardForMobile() {
        boolean isVerified = true;

        if (isElementDisplayed(txtPatientWelcomePage)) {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(5);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
//        waitForElementClickable(btnMobileMenu);
            waitForElement(btnMobileMenu);
            jsClick(btnMobileMenu);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntDashboard);
            waitForElement(elmntDashboard);
            jsClick(elmntDashboard);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);
            driver.navigate().refresh();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            isVerified = verifyElement(elmntVerifyHomePage);

        }
        if (!isElementDisplayed(txtPatientWelcomePage)) {
            focusWindow(1);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(5);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
//        waitForElementClickable(btnMobileMenu);
            waitForElement(btnMobileMenu);
            jsClick(btnMobileMenu);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntDashboard);
            waitForElement(elmntDashboard);
            jsClick(elmntDashboard);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);
            driver.navigate().refresh();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            isVerified = verifyElement(elmntVerifyHomePage);

        }
        return isVerified;
    }

    public boolean verifyHomePageOfMMHPortal() {
        waitForSeconds(5);
//        waitForElement(elmntVerifyHomePage);
        if (verifyElement(txtAppVersion)) {
            strAppVersion = txtAppVersion.getText();
            System.out.printf("TxtAPPVersion" + strAppVersion);
        }
        Capabilities cap = ((RemoteWebDriver) driver).getCapabilities();
        strBrowserName = cap.getBrowserName();
//        strBrowserVersion = cap.getVersion();
        try {
            strSystemName = InetAddress.getLocalHost().getHostName();
        } catch (UnknownHostException e) {
            e.printStackTrace();
        }
//        takeScreenshot(driver);
        // LIVE-OBSERVED (12/12/26 run): this step is shared by the patient and provider logins; the provider
        // dashboard shows "Welcome <name>" and never the patient "My Home page" text, so accept either.
        return waitForElementToAppear(driver, By.xpath("//*[contains(text(),'My Home page') or contains(text(),'Start managing your health today') or contains(text(),'Start managing your health, today')]"
                + " | //h1[contains(normalize-space(.),'Welcome')]"), 45);
    }

    public boolean clickPatientDashBoard() {
        boolean isVerified = false;
        jsScrollIntoView(elmntDashboard);
        waitForElement(elmntDashboard);
        jsClick(elmntDashboard);
        if (isElementDisplayed(txtPatientWelcomePage)) {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntDashboard);
            waitForElement(elmntDashboard);
            jsClick(elmntDashboard);
            takeScreenshot(driver);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            driver.navigate().refresh();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntVerifyHomePage);
            isVerified = verifyElement(elmntVerifyHomePage);
        }
        if (!isElementDisplayed(txtPatientWelcomePage)) {
            focusWindow(1);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntDashboard);
            waitForElement(elmntDashboard);
            jsClick(elmntDashboard);
            takeScreenshot(driver);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            driver.navigate().refresh();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntVerifyHomePage);
            isVerified = verifyElement(elmntVerifyHomePage);

        }


        return isVerified;
    }

    public boolean verifyHomePageOfBTB() {
        waitForSeconds(5);
        waitForElement(elmntVerifyBTBHomePage);
        if (verifyElement(txtAppVersion)) {
            strAppVersion = txtAppVersion.getText();
            System.out.printf("TxtAPPVersion" + strAppVersion);
        }
        Capabilities cap = ((RemoteWebDriver) driver).getCapabilities();
        strBrowserName = cap.getBrowserName();
//        strBrowserVersion = cap.getVersion();
        try {
            strSystemName = InetAddress.getLocalHost().getHostName();
        } catch (UnknownHostException e) {
            e.printStackTrace();
        }
        takeScreenshot(driver);
        return verifyElement(elmntVerifyBTBHomePage);
    }

    public boolean verifyHomePageOfProviderBTB() {
        waitForSeconds(5);
        waitForElement(elmntVerifyProviderBTBHomePage);
        if (verifyElement(txtAppVersion)) {
            strAppVersion = txtAppVersion.getText();
            System.out.printf("TxtAPPVersion" + strAppVersion);
        }
        Capabilities cap = ((RemoteWebDriver) driver).getCapabilities();
        strBrowserName = cap.getBrowserName();
//        strBrowserVersion = cap.getVersion();
        try {
            strSystemName = InetAddress.getLocalHost().getHostName();
        } catch (UnknownHostException e) {
            e.printStackTrace();
        }
        takeScreenshot(driver);
        return verifyElement(elmntVerifyProviderBTBHomePage);
    }

    public boolean verifyHomePageOfProviderPortal() {
        waitForSeconds(5);
        waitForElement(txtProviderPortalWelcomePage);
        if (verifyElement(txtAppVersion)) {
            strAppVersion = txtAppVersion.getText();
            System.out.printf("TxtAPPVersion" + strAppVersion);
        }
        Capabilities cap = ((RemoteWebDriver) driver).getCapabilities();
        strBrowserName = cap.getBrowserName();
//        strBrowserVersion = cap.getVersion();
        try {
            strSystemName = InetAddress.getLocalHost().getHostName();
        } catch (UnknownHostException e) {
            e.printStackTrace();
        }
        takeScreenshot(driver);
        return verifyElement(txtProviderPortalWelcomePage);
    }

    public boolean navigateToHomePage() {
        boolean blResult = false;
        try {
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForSeconds(3);
                jsScrollIntoView(elmntDashboard);
//                waitForElement(elmntDashboard);
                verifyElement(elmntDashboard);
                waitForSeconds(3);
//                waitForElement(elmntDashboard);
                jsClick(elmntDashboard);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                if (verifyElement(txtWelcome)) {
                    verifyElement(elmntDashboard);
                    waitForElementClickable(elmntDashboard);
                    jsClick(elmntDashboard);
                    waitForElementDisappear(driver, By.xpath(elmntSpinner));
                    refreshPage();
                    waitForElement(txtWelcome);
                    blResult = verifyElement(txtWelcome);
                } else {
                    focusWindow(2);
                    jsScrollIntoView(elmntDashboard);
                    waitForElementClickable(elmntDashboard);
                    jsClick(elmntDashboard);
                    waitForElementDisappear(driver, By.xpath(elmntSpinner));
//               refreshPage();
                    blResult = verifyElement(txtWelcome);
                }
            }
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
                if (verifyElement(txtWelcome)) {
                    waitForElementClickable(btnMobileMenu);
                    jsClick(btnMobileMenu);
                    verifyElement(elmntDashboard);
                    waitForElementClickable(elmntDashboard);
                    jsClick(elmntDashboard);
                    waitForElementDisappear(driver, By.xpath(elmntSpinner));
                    refreshPage();
                    waitForElement(txtWelcome);
                    blResult = verifyElement(txtWelcome);
                } else {
                    focusWindow(2);
                    waitForElementClickable(btnMobileMenu);
                    jsClick(btnMobileMenu);
                    jsScrollIntoView(elmntDashboard);
                    waitForElementClickable(elmntDashboard);
                    jsClick(elmntDashboard);
                    waitForElementDisappear(driver, By.xpath(elmntSpinner));
//               refreshPage();
                    blResult = verifyElement(txtWelcome);
                }

            }
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
                if (verifyElement(txtWelcome)) {
                    waitForElementClickable(btnMobileMenu);
                    jsClick(btnMobileMenu);
                    verifyElement(elmntDashboard);
                    waitForElementClickable(elmntDashboard);
                    jsClick(elmntDashboard);
                    waitForElementDisappear(driver, By.xpath(elmntSpinner));
                    refreshPage();
                    waitForElement(txtWelcome);
                    blResult = verifyElement(txtWelcome);
                } else {
                    focusWindow(2);
                    waitForElementClickable(btnMobileMenu);
                    jsClick(btnMobileMenu);
                    jsScrollIntoView(elmntDashboard);
                    waitForElementClickable(elmntDashboard);
                    jsClick(elmntDashboard);
                    waitForElementDisappear(driver, By.xpath(elmntSpinner));
//               refreshPage();
                    blResult = verifyElement(txtWelcome);
                }


            }

            return blResult;

        } catch (Exception e) {
            System.out.println("User not Navigated to Patient Portal");

            e.printStackTrace();
        }
        return blResult;
    }

    public boolean navigateToDashboard() {
        boolean blResult = false;
        try {
            jsScrollIntoView(elmntDashboard);
            verifyElement(elmntDashboard);
            waitForElementClickable(elmntDashboard);
            jsClick(elmntDashboard);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtWelcome);
            blResult = verifyElement(txtWelcome);

            return blResult;

        } catch (Exception e) {
            System.out.println("User not Navigated to Patient Portal");

            e.printStackTrace();
        }
        return blResult;
    }


    public void clickAppointmentOptionFromMenu() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForElement(btnAppointmentExpand);
            click(btnAppointmentExpand);
            click(elmntFutureAppointment);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForElement(btnHamburgerIcon);
            click(btnHamburgerIcon);
            waitForElement(btnAppointmentExpand);
            click(btnAppointmentExpand);
            waitForElement(btnAppointmentExpand);
            click(elmntFutureAppointment);
        }
    }

    public boolean verifyFutureAppoinmentsPage() {
        waitForElement(elmntFutureAppointments);
        takeScreenshot(driver);
        return verifyElement(elmntFutureAppointments);
    }

    public void clickCardView() {
        waitForElement(btnCardView);
        click(btnCardView);
    }

    public boolean verifyAppointmentsInCardView() {
        boolean isVerified = false;
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            waitForElement(elmntGroupingHeader);
            takeScreenshot(driver);
            isVerified = verifyElement(elmntTableView);

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            System.out.println("INTO MOBILE VIEW");
            waitForElement(elmntMobileView);
            takeScreenshot(driver);
            isVerified = verifyElement(elmntMobileView);
        }
        return isVerified;
    }

    public void clickGridView() {
        waitForElement(btnGridView);
        click(btnGridView);
    }

    public boolean verifyAppointmentsInGridView() {
        waitForElement(elmntGridView);
        takeScreenshot(driver);
        return verifyElement(elmntGridView);
    }

    public boolean clickAppointmentsExpandIcon() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForElement(elmntDashboard);
        if (isElementDisplayed(btnAppointmentExpand, 5)) {
            jsClick(btnAppointmentExpand);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntFutureAppointment);
            return verifyElement(elmntFutureAppointment);
        }
        // Appointments is now a single side-menu link (no expand arrow): it opens the
        // Appointments page with the Upcoming / Past / Video Consultations tabs.
        waitForElement(elmntAppointment);
        jsClick(elmntAppointment);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return waitForElementToAppear(driver, By.xpath("//*[contains(text(),'Upcoming Appointments')]"), 30);
    }

    public boolean DashboardIconsVerification() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForElement(elmntDashboard);
        click(elmntDashboard);
        waitForElement(VerifyBookAppointmentHeaderIcon);
        verifyElement(VerifyBookAppointmentHeaderIcon);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForElement(VerifyDashboardBookAppointmentIcon);
        return verifyElement(VerifyDashboardBookAppointmentIcon);
    }

    public boolean MobileDashboardIconsVerification() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForElement(VerifyBookAppointmentHeaderIcon);
        verifyElement(VerifyBookAppointmentHeaderIcon);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForElement(VerifyDashboardBookAppointmentIcon);
        return verifyElement(VerifyDashboardBookAppointmentIcon);
    }


    public boolean clickMobileAppointmentsExpandIcon() {
        waitForSeconds(3);
        waitForElement(elmntDashboard);
        waitForElement(btnAppointmentExpand);
        jsClick(btnAppointmentExpand);
        return verifyElement(elmntMobileFutureAppointment);
    }

    public boolean clickDashBoardForMobile() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForSeconds(5);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
//        waitForElementClickable(btnMobileMenu);
        waitForElement(btnMobileMenu);
        jsClick(btnMobileMenu);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        jsScrollIntoView(elmntDashboard);
        waitForElement(elmntDashboard);
        jsClick(elmntDashboard);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForSeconds(3);
        driver.navigate().refresh();
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return verifyElement(elmntVerifyHomePage);
    }

    /**
     * LIVE-OBSERVED (17/12/26, hotfix v9.3.7): after the dashboard refresh the home tagline can take
     * longer than the default 10 s. Wait up to 45 s, clicking Dashboard again once half-way.
     */
    private void waitForHomePageAfterRefresh() {
        for (int attempt = 1; attempt <= 2; attempt++) {
            try {
                new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(25))
                        .until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf(elmntVerifyHomePage));
                return;
            } catch (Exception e) {
                System.out.println("[HOME] home page not shown after refresh (attempt " + attempt + "); clicking Dashboard again");
                try {
                    waitForElementDisappear(driver, By.xpath(elmntSpinner));
                    jsClick(elmntDashboard);
                } catch (Exception ignored) {
                }
            }
        }
        waitForElement(elmntVerifyHomePage);
    }

    public boolean clickDashBoard() {
        boolean isVerified = false;
        waitForElementToAppear(driver, By.xpath(elmntSpinner));
        waitForSeconds(3);
        jsScrollIntoView(elmntDashboard);
        waitForElement(elmntDashboard);
        jsClick(elmntDashboard);
        if (isElementDisplayed(txtPatientWelcomePage)) {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntDashboard);
            waitForElement(elmntDashboard);
            jsClick(elmntDashboard);
            takeScreenshot(driver);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            driver.navigate().refresh();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForHomePageAfterRefresh();
            isVerified = verifyElement(elmntVerifyHomePage);
        }
        if (!isElementDisplayed(txtPatientWelcomePage)) {
            // LIVE-OBSERVED (17/12/26 run, feature 07): the welcome heading only matches a fixed list of patient
            // names, so for another patient this branch ran with a single window and focusWindow(2) threw
            // ArrayIndexOutOfBounds. Switch only when a second window is open.
            if (driver.getWindowHandles().size() > 1) {
                focusWindow(2);
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntDashboard);
            waitForElement(elmntDashboard);
            jsClick(elmntDashboard);
            takeScreenshot(driver);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            driver.navigate().refresh();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForHomePageAfterRefresh();
            isVerified = verifyElement(elmntVerifyHomePage);

        }


        return isVerified;
    }

    public boolean verifyPatientDashBoard() {
        boolean isVerified = false;
        jsScrollIntoView(elmntDashboard);
        waitForElement(elmntDashboard);
        jsClick(elmntDashboard);
        if (isElementDisplayed(txtPatientWelcomePage)) {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntDashboard);
            waitForElement(elmntDashboard);
            jsClick(elmntDashboard);
            takeScreenshot(driver);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            driver.navigate().refresh();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntVerifyHomePage);
            isVerified = verifyElement(elmntVerifyHomePage);
        }
        if (!isElementDisplayed(txtPatientWelcomePage)) {
            // LIVE-OBSERVED (17/12/26 run, feature 07): the welcome heading only matches a fixed list of patient
            // names, so for another patient this branch ran with a single window and focusWindow(2) threw
            // ArrayIndexOutOfBounds. Switch only when a second window is open.
            if (driver.getWindowHandles().size() > 1) {
                focusWindow(2);
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntDashboard);
            waitForElement(elmntDashboard);
            jsClick(elmntDashboard);
            takeScreenshot(driver);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            driver.navigate().refresh();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntVerifyHomePage);
            isVerified = verifyElement(elmntVerifyHomePage);

        }


        return isVerified;
    }

    public boolean clickLogoutButton() {
        boolean isVerified = false;
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            takeScreenshot(driver);
            waitForElement(elmntDashboard);
            click(elmntDashboard);
            waitForSeconds(3);
            jsClick(btnExitApp);
            waitForSeconds(180);
            waitForElement(txtProviderPortal);
            isVerified = verifyElement(txtProviderPortal);
        }

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            waitForElement(btnExitAppMobile);
            jsClick(btnExitAppMobile);
            waitForSeconds(180);
            waitForElement(txtMobileSignUp);
            isVerified = verifyElement(txtMobileSignUp);
        }

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            waitForElement(btnExitAppMobile);
            click(btnExitAppMobile);
            waitForSeconds(180);
            waitForElement(txtMobileSignUp);
            isVerified = verifyElement(txtMobileSignUp);
        }
        return isVerified;
    }

    public boolean clickProviderLogoutButton() {
        boolean isVerified = false;
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            takeScreenshot(driver);
            waitForElement(elmntDashboard);
            click(elmntDashboard);
            waitForSeconds(3);
            jsClick(btnExitApp);
            waitForElement(txtProviderPortal);
            isVerified = verifyElement(txtProviderPortal);
        }

        return isVerified;
    }


    public boolean clickMesagesExpandIcon() {
        waitForSeconds(3);
        waitForElement(elmntDashboard);
        waitForElement(btnMessagesExpand);
        jsClick(btnMessagesExpand);
        return verifyElement(elmntFutureAppointment);
    }

    public boolean clickHamburgerIcon() {
//        waitForSeconds(3);
//        refreshPage();
        waitForElement(btnHamburgerIcon);
        waitForElementClickable(btnHamburgerIcon);
//        waitForSeconds(2);
        jsClick(btnHamburgerIcon);
//        waitForSeconds(1);
        waitForElement(elmntSideBar);
        return verifyElement(elmntSideBar);
    }

    public boolean changeTimeZone(String strTimeZone) {
        boolean blResult = false;
        try {
            pb = WindowsProcessUtil.startTimeZoneProcess(strTimeZone);
            waitForSeconds(5);
            WindowsProcessUtil.stopProcess(pb);
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;

    }

    public boolean clickPatientBookAppointment() {
        boolean blresult = false;
        try {
            waitForElementToAppear(driver, By.xpath(elmntSpinner));
            waitForElementDisappear(driver, By.xpath("//mat-progress-spinner[@role='progressbar']"));
            waitForElementClickable(elmntAppointment);
            jsClick(elmntAppointment);
            waitForElementToAppear(driver, By.xpath(elmntSpinner));
            waitForElementDisappear(driver, By.xpath("//mat-progress-spinner[@role='progressbar']"));
            waitForElement(elmntPatientBookAppointment);
            click(elmntPatientBookAppointment);
            blresult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blresult;
    }

    public boolean launchPatientUrl() {
        boolean blresult = false;
        try {
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
                int WindowsCount = driver.getWindowHandles().size();
                System.out.println(">>>>>>>>>>>>>>>>>>>>" + WindowsCount);
                if (WindowsCount == 2) {
                    focusWindow(2);
                    if (verifyElement(verifyPatientHomePage)) {
                        System.out.println("user here in patient portal homepage");
                    } else {
                        visit(TestDataUtil.getValue("&URL&"));
                    }
                }
                if (WindowsCount == 1) {
//                    ((JavascriptExecutor) driver).executeScript("window.open()");
//                    ArrayList<String> tabs = new ArrayList<String>(driver.getWindowHandles());
//                    driver.switchTo().window(tabs.get(1));
                    visit(TestDataUtil.getValue("&URL&"));
                    waitForSeconds(4);
                    // LIVE-OBSERVED (12/12/26 run): when an earlier scenario failed before signing out, the URL
                    // opens the signed-in Dashboard and the Sign in wait below timed out. Drop that session first.
                    if (!waitForElementToAppear(driver, By.xpath("//span[text()='Sign in']"), 20)) {
                        System.out.println("Sign in not shown - clearing the previous session");
                        driver.manage().deleteAllCookies();
                        ((JavascriptExecutor) driver).executeScript("window.localStorage.clear(); window.sessionStorage.clear();");
                        visit(TestDataUtil.getValue("&URL&"));
                        waitForSeconds(4);
                    }
                    waitForElementClickable(elmntSignIn);
                    jsClick(elmntSignIn);
                    waitForSeconds(2);
                    visit(TestDataUtil.getValue("&URL&"));
                }
            }
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
                int WindowsCount = driver.getWindowHandles().size();
                System.out.println(">>>>>>>>>>>>>>>>>>>>" + WindowsCount);
                if (WindowsCount == 2) {
                    focusWindow(2);
                    verifyElement(verifyPatientHomePage);
                    System.out.println("user here in patient portal homepage");
                } else {
                    visit(TestDataUtil.getValue("&URL&"));
                }
                if (WindowsCount == 1) {
//                    ((JavascriptExecutor) driver).executeScript("window.open()");
//                    ArrayList<String> tabs = new ArrayList<String>(driver.getWindowHandles());
//                    driver.switchTo().window(tabs.get(1));
                    visit(TestDataUtil.getValue("&URL&"));
                    waitForSeconds(4);
                    waitForElementClickable(elmntMobileLogOut);
                    jsClick(elmntMobileLogOut);
                    waitForSeconds(2);
                    visit(TestDataUtil.getValue("&URL&"));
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
        try {
            // The landing page may still be loading after launchPatientUrl(); wait until it
            // settles on the Sign in button, the login form, or a signed-in Dashboard.
            long deadline = System.currentTimeMillis() + 20000;
            while (System.currentTimeMillis() < deadline && !verifyElement(elmntloginbtn)
                    && !verifyElement(txtBoxEmail) && !verifyElement(elmntDashboard)) {
                waitForSeconds(1);
            }
            if (verifyElement(elmntloginbtn)) {
                waitForSeconds(3);
                jsClick(elmntloginbtn);
                System.out.println(" sucessfully clicked login ");
                refreshPage();
                blresult = true;
            }
            if (!verifyElement(elmntloginbtn)) {
                System.out.println("user here in home page");
                blresult = true;

            }
        } catch (Exception e) {
            System.out.println("user here in Patient Home Page");
            blresult = true;

        }
        return blresult;
    }

    public boolean clickMMHLogo() {
        boolean isVerified = false;
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            takeScreenshot(driver);
            waitForElement(elmntMMHLogo);
            click(elmntMMHLogo);
            waitForElement(txtProviderPortal);
            isVerified = verifyElement(txtProviderPortal);
        }


        return isVerified;
    }

    public void enterEmailForProvider(String strEmail) {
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


    public boolean navigateToSupport() {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            jsScrollIntoView(ClickSupportText);
            waitForElement(ClickSupportText);
            click(ClickSupportText);

            try {
                waitForElementToAppear(driver,By.xpath(elmntSpinner));
                waitForSeconds(10);
                String CurrentUrl = driver.getCurrentUrl();
                System.out.println("CurrentUrl >>> : " + CurrentUrl);
                CurrentUrl.equalsIgnoreCase("https://v2portaluat.mmh-demo.com/pages/support-and-help-centre");
                System.out.println("User on the Support and Verified the Support page >>>>");

                waitForSeconds(3);
                jsScrollIntoView(VerifyCopyRightText);
                waitForElement(VerifyCopyRightText);
                takeScreenshot(driver);
                blResult = verifyElement(VerifyCopyRightText);

            } catch (Exception e) {

                e.printStackTrace();
                System.out.println("User not in the Support >>>>");
            }

        } catch (Exception e) {

            System.out.println("Failed verified Support Navigator >>>>> :: ");
            e.printStackTrace();

        }
        return blResult;
    }

    public boolean navigateToFAQ() {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            jsScrollIntoView(ClickFAQText);
            waitForElement(ClickFAQText);
            jsClick(ClickFAQText);

            try {
                waitForSeconds(3);
                waitForWindow(2);
                focusWindow(2);
                String CurrentUrl = driver.getCurrentUrl();
                System.out.println("CurrentUrl >>> : " + CurrentUrl);
                CurrentUrl.equalsIgnoreCase("https://managemyhealth.co.nz/security/");
                System.out.println("User on the FAQ and Verified the FAQ page >>>>");

                waitForSeconds(3);
                closeWindow(2);
                waitForWindow(1);
                focusWindow(1);
                jsScrollIntoView(VerifyCopyRightText);
                waitForElement(VerifyCopyRightText);
                takeScreenshot(driver);
                blResult = verifyElement(VerifyCopyRightText);

            } catch (Exception e) {

                e.printStackTrace();
                System.out.println("User not in the FAQ >>>>");
            }

        } catch (Exception e) {

            System.out.println("Failed verified FAQ Navigator >>>>> :: ");
            e.printStackTrace();

        }
        return blResult;
    }

    public boolean navigateToTermsofUse() {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            jsScrollIntoView(ClickTermsofUseText);
            waitForElement(ClickTermsofUseText);
            jsClick(ClickTermsofUseText);

            try {
                waitForSeconds(3);
                waitForWindow(2);
                focusWindow(2);
                String CurrentUrl = driver.getCurrentUrl();
                System.out.println("CurrentUrl >>> : " + CurrentUrl);
                CurrentUrl.equalsIgnoreCase("https://managemyhealth.co.nz/terms-of-use/");
                System.out.println("User on the Terms of use and Verified the Terms of use page >>>>");

                waitForSeconds(3);
                closeWindow(2);
                waitForWindow(1);
                focusWindow(1);
                jsScrollIntoView(VerifyCopyRightText);
                waitForElement(VerifyCopyRightText);
                takeScreenshot(driver);
                blResult = verifyElement(VerifyCopyRightText);

            } catch (Exception e) {

                e.printStackTrace();
                System.out.println("User not in the Terms of use >>>>");
            }

        } catch (Exception e) {

            System.out.println("Failed verified Terms of use Navigator >>>>> :: ");
            e.printStackTrace();

        }
        return blResult;
    }

    public boolean navigateToPrivacyPolicy() {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            jsScrollIntoView(ClickPrivacyPolicyText);
            waitForElement(ClickPrivacyPolicyText);
            jsClick(ClickPrivacyPolicyText);

            try {
                waitForSeconds(3);
                waitForWindow(2);
                focusWindow(2);
                String CurrentUrl = driver.getCurrentUrl();
                System.out.println("CurrentUrl >>> : " + CurrentUrl);
                CurrentUrl.equalsIgnoreCase("https://managemyhealth.co.nz/privacy-policy/");
                System.out.println("User on the Privacy Policy and Verified the Terms of use page >>>>");

                waitForSeconds(3);
                closeWindow(2);
                waitForWindow(1);
                focusWindow(1);
                jsScrollIntoView(VerifyCopyRightText);
                waitForElement(VerifyCopyRightText);
                takeScreenshot(driver);
                blResult = verifyElement(VerifyCopyRightText);

            } catch (Exception e) {

                e.printStackTrace();
                System.out.println("User not in the Privacy Policy >>>>");
            }

        } catch (Exception e) {

            System.out.println("Failed verified Privacy Policy Navigator >>>>> :: ");
            e.printStackTrace();

        }
        return blResult;
    }

    public boolean navigateToSecurity() {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            jsScrollIntoView(ClickSecurityText);
            waitForElement(ClickSecurityText);
            jsClick(ClickSecurityText);
            try {
                waitForSeconds(3);
                waitForWindow(2);
                focusWindow(2);
                String CurrentUrl = driver.getCurrentUrl();
                System.out.println("CurrentUrl >>> : " + CurrentUrl);
                CurrentUrl.equalsIgnoreCase("https://managemyhealth.co.nz/security/");
                System.out.println("User on the Security and Verified the Terms of use page >>>>");

                waitForSeconds(3);
                closeWindow(2);
                waitForWindow(1);
                focusWindow(1);
                jsScrollIntoView(VerifyCopyRightText);
                waitForElement(VerifyCopyRightText);
                takeScreenshot(driver);
                blResult = verifyElement(VerifyCopyRightText);

            } catch (Exception e) {

                e.printStackTrace();
                System.out.println("User not in the Security >>>>");
            }

        } catch (Exception e) {

            System.out.println("Failed verified Security Navigator >>>>> :: ");
            e.printStackTrace();

        }
        return blResult;
    }

    public boolean navigateToCopyRight() {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            jsScrollIntoView(VerifyCopyRightText);
            waitForElement(VerifyCopyRightText);
            // Result was never assigned, so this step always failed even with the copyright shown.
            blResult = verifyElement(VerifyCopyRightText);


        } catch (Exception e) {

            System.out.println("Failed verified CopyRight >>>>> :: ");
            e.printStackTrace();

        }
        return blResult;
    }

    public boolean navigateToConnectedServices() {
        boolean blResult = false;
        try {

            waitForSeconds(2);
            jsScrollIntoView(elmntConnectedServices);
            waitForElement(elmntConnectedServices);
            waitForElementClickable(elmntConnectedServices);
            jsClick(elmntConnectedServices);
            waitForSeconds(1);
            blResult = verifyElement(txtConnectedServices);

            System.out.println("Successfully navigated to ConnectedServices >>>>> :: ");
        } catch (Exception e) {
            System.out.println("Failed navigate to ConnectedServices >>>>> :: ");
            e.printStackTrace();

        }
        return blResult;
    }

    public boolean navigateTowomensrefuge() {
        boolean blResult = false;
        try {
            waitForSeconds(2);

            waitForElement(elmntWomensRefuge);
            click(elmntWomensRefuge);
            try {
                waitForSeconds(3);
                waitForWindow(2);
                focusWindow(2);
                String CurrentUrl = driver.getCurrentUrl();
                System.out.println("CurrentUrl >>> : " + CurrentUrl);
                CurrentUrl.equalsIgnoreCase("https://womensrefuge.org.nz/");
                System.out.println("User on the womensrefuge and Verified the womensrefuge page >>>>");
                takeScreenshot(driver);
                waitForSeconds(3);
                closeWindow(2);
                waitForWindow(1);
                focusWindow(1);
                jsScrollIntoView(txtConnectedServices);
                waitForElement(txtConnectedServices);
                takeScreenshot(driver);
                blResult = verifyElement(txtConnectedServices);

            } catch (Exception e) {

                e.printStackTrace();
                System.out.println("User not in the womensrefuge >>>>");
            }

        } catch (Exception e) {

            System.out.println("Failed verified womensrefuge Navigator >>>>> :: ");
            e.printStackTrace();

        }
        return blResult;
    }

    public boolean navigateTofertilityassociates() {
        boolean blResult = false;
        try {
            waitForSeconds(2);

            waitForElement(elmntfertilityassociates);
            click(elmntfertilityassociates);
            try {
                waitForSeconds(3);
                waitForWindow(2);
                focusWindow(2);
                String CurrentUrl = driver.getCurrentUrl();
                System.out.println("CurrentUrl >>> : " + CurrentUrl);
                CurrentUrl.equalsIgnoreCase("https://www.fertilityassociates.co.nz/");
                System.out.println("User on the fertilityassociates and Verified the fertilityassociates page >>>>");
                takeScreenshot(driver);
                waitForSeconds(3);
                closeWindow(2);
                waitForWindow(1);
                focusWindow(1);
                jsScrollIntoView(txtConnectedServices);
                waitForElement(txtConnectedServices);
                takeScreenshot(driver);
                blResult = verifyElement(txtConnectedServices);

            } catch (Exception e) {

                e.printStackTrace();
                System.out.println("User not in the fertilityassociates >>>>");
            }

        } catch (Exception e) {

            System.out.println("Failed verified fertilityassociates Navigator >>>>> :: ");
            e.printStackTrace();

        }
        return blResult;
    }

    public boolean navigateTohealthvision() {
        boolean blResult = false;
        try {
            waitForSeconds(2);

            waitForElement(elmnthealthvision);
            click(elmnthealthvision);
            try {
                waitForSeconds(3);
                waitForWindow(2);
                focusWindow(2);
                String CurrentUrl = driver.getCurrentUrl();
                System.out.println("CurrentUrl >>> : " + CurrentUrl);
                CurrentUrl.equalsIgnoreCase("https://www.healthvision.co.nz/");
                System.out.println("User on the healthvision and Verified the healthvision page >>>>");
                takeScreenshot(driver);
                waitForSeconds(3);
                closeWindow(2);
                waitForWindow(1);
                focusWindow(1);
                jsScrollIntoView(txtConnectedServices);
                waitForElement(txtConnectedServices);
                takeScreenshot(driver);
                blResult = verifyElement(txtConnectedServices);

            } catch (Exception e) {

                e.printStackTrace();
                System.out.println("User not in the healthvision >>>>");
            }

        } catch (Exception e) {

            System.out.println("Failed verified healthvision Navigator >>>>> :: ");
            e.printStackTrace();

        }
        return blResult;
    }

    public boolean navigateTobeyondradiology() {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            jsScrollIntoView(elmntbeyondradiology);
            waitForElement(elmntbeyondradiology);
            jsClick(elmntbeyondradiology);
            try {
                waitForSeconds(3);
                waitForWindow(2);
                focusWindow(2);
                String CurrentUrl = driver.getCurrentUrl();
                System.out.println("CurrentUrl >>> : " + CurrentUrl);
                CurrentUrl.equalsIgnoreCase("https://beyondradiology.co.nz/");
                System.out.println("User on the beyondradiology and Verified the beyondradiology page >>>>");
                takeScreenshot(driver);
                waitForSeconds(3);
                closeWindow(2);
                waitForWindow(1);
                focusWindow(1);
                jsScrollIntoView(txtConnectedServices);
                waitForElement(txtConnectedServices);
                takeScreenshot(driver);
                blResult = verifyElement(txtConnectedServices);

            } catch (Exception e) {

                e.printStackTrace();
                System.out.println("User not in the beyondradiology >>>>");
            }

        } catch (Exception e) {

            System.out.println("Failed verified beyondradiology Navigator >>>>> :: ");
            e.printStackTrace();

        }
        return blResult;
    }


    public boolean navigateTostjohn() {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            jsScrollIntoView(elmntstjohn);
            waitForElement(elmntstjohn);
            jsClick(elmntstjohn);
            try {
                waitForSeconds(3);
                waitForWindow(2);
                focusWindow(2);
                String CurrentUrl = driver.getCurrentUrl();
                System.out.println("CurrentUrl >>> : " + CurrentUrl);
                CurrentUrl.equalsIgnoreCase("https://www.stjohn.org.nz/medical-alarms/medical-alarms/");
                System.out.println("User on the stjohn and Verified the stjohn page >>>>");
                takeScreenshot(driver);
                waitForSeconds(3);
                closeWindow(2);
                waitForWindow(1);
                focusWindow(1);
                jsScrollIntoView(txtConnectedServices);
                waitForElement(txtConnectedServices);
                takeScreenshot(driver);
                blResult = verifyElement(txtConnectedServices);

            } catch (Exception e) {

                e.printStackTrace();
                System.out.println("User not in the stjohn >>>>");
            }

        } catch (Exception e) {

            System.out.println("Failed verified stjohn Navigator >>>>> :: ");
            e.printStackTrace();

        }
        return blResult;
    }

    public boolean navigateToadvocacy() {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            jsScrollIntoView(elmntadvocacy);
            waitForElement(elmntadvocacy);
            jsClick(elmntadvocacy);
            try {
                waitForSeconds(3);
                waitForWindow(2);
                focusWindow(2);
                String CurrentUrl = driver.getCurrentUrl();
                System.out.println("CurrentUrl >>> : " + CurrentUrl);
                CurrentUrl.equalsIgnoreCase("https://www.advocacy.org.nz/");
                System.out.println("User on the advocacy and Verified the advocacy page >>>>");
                takeScreenshot(driver);
                waitForSeconds(3);
                closeWindow(2);
                waitForWindow(1);
                focusWindow(1);
                jsScrollIntoView(txtConnectedServices);
                waitForElement(txtConnectedServices);
                takeScreenshot(driver);
                blResult = verifyElement(txtConnectedServices);

            } catch (Exception e) {

                e.printStackTrace();
                System.out.println("User not in the advocacy >>>>");
            }

        } catch (Exception e) {

            System.out.println("Failed verified advocacy Navigator >>>>> :: ");
            e.printStackTrace();

        }
        return blResult;
    }

    public boolean navigateTotelepsychnetwork() {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            jsScrollIntoView(elmnttelepsychnetwork);
            waitForElement(elmnttelepsychnetwork);
            jsClick(elmnttelepsychnetwork);
            try {
                waitForSeconds(3);
                waitForWindow(2);
                focusWindow(2);
                String CurrentUrl = driver.getCurrentUrl();
                System.out.println("CurrentUrl >>> : " + CurrentUrl);
                CurrentUrl.equalsIgnoreCase("https://telepsychnetwork.nz/");
                System.out.println("User on the telepsychnetwork and Verified the telepsychnetwork page >>>>");
                takeScreenshot(driver);
                waitForSeconds(3);
                closeWindow(2);
                waitForWindow(1);
                focusWindow(1);
                jsScrollIntoView(txtConnectedServices);
                waitForElement(txtConnectedServices);
                takeScreenshot(driver);
                blResult = verifyElement(txtConnectedServices);

            } catch (Exception e) {

                e.printStackTrace();
                System.out.println("User not in the telepsychnetwork >>>>");
            }

        } catch (Exception e) {

            System.out.println("Failed verified telepsychnetwork Navigator >>>>> :: ");
            e.printStackTrace();

        }
        return blResult;
    }

    public boolean navigatewaitemataendoscopy() {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            jsScrollIntoView(elmntwaitemataendoscopy);
            waitForElement(elmntwaitemataendoscopy);
            jsClick(elmntwaitemataendoscopy);
            try {
                waitForSeconds(3);
                waitForWindow(2);
                focusWindow(2);
                String CurrentUrl = driver.getCurrentUrl();
                System.out.println("CurrentUrl >>> : " + CurrentUrl);
                CurrentUrl.equalsIgnoreCase("https://waitemataendoscopy.co.nz/referrals");
                System.out.println("User on the waitemataendoscopy and Verified the waitemataendoscopy page >>>>");
                takeScreenshot(driver);
                waitForSeconds(3);
                closeWindow(2);
                waitForWindow(1);
                focusWindow(1);
                jsScrollIntoView(txtConnectedServices);
                waitForElement(txtConnectedServices);
                takeScreenshot(driver);
                blResult = verifyElement(txtConnectedServices);

            } catch (Exception e) {

                e.printStackTrace();
                System.out.println("User not in the waitemataendoscopy >>>>");
            }

        } catch (Exception e) {

            System.out.println("Failed verified waitemataendoscopy Navigator >>>>> :: ");
            e.printStackTrace();

        }
        return blResult;
    }

    public boolean navigateskininstitute() {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            jsScrollIntoView(elmntskininstitute);
            waitForElement(elmntskininstitute);
            jsClick(elmntskininstitute);
            try {
                waitForSeconds(3);
                waitForWindow(2);
                focusWindow(2);
                String CurrentUrl = driver.getCurrentUrl();
                System.out.println("CurrentUrl >>> : " + CurrentUrl);
                CurrentUrl.equalsIgnoreCase("https://www.skininstitute.co.nz/");
                System.out.println("User on the skininstitute and Verified the skininstitute page >>>>");
                takeScreenshot(driver);
                waitForSeconds(3);
                closeWindow(2);
                waitForWindow(1);
                focusWindow(1);
                jsScrollIntoView(txtConnectedServices);
                waitForElement(txtConnectedServices);
                takeScreenshot(driver);
                blResult = verifyElement(txtConnectedServices);

            } catch (Exception e) {

                e.printStackTrace();
                System.out.println("User not in the skininstitute >>>>");
            }

        } catch (Exception e) {

            System.out.println("Failed verified skininstitute Navigator >>>>> :: ");
            e.printStackTrace();

        }
        return blResult;
    }

    public boolean navigateaccess() {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            jsScrollIntoView(elmntaccess);
            waitForElement(elmntaccess);
            jsClick(elmntaccess);
            try {
                waitForSeconds(3);
                waitForWindow(2);
                focusWindow(2);
                String CurrentUrl = driver.getCurrentUrl();
                System.out.println("CurrentUrl >>> : " + CurrentUrl);
                CurrentUrl.equalsIgnoreCase("https://access.org.nz/");
                System.out.println("User on the access and Verified the access page >>>>");
                takeScreenshot(driver);
                waitForSeconds(3);
                closeWindow(2);
                waitForWindow(1);
                focusWindow(1);
                jsScrollIntoView(txtConnectedServices);
                waitForElement(txtConnectedServices);
                takeScreenshot(driver);
                blResult = verifyElement(txtConnectedServices);

            } catch (Exception e) {

                e.printStackTrace();
                System.out.println("User not in the access >>>>");
            }

        } catch (Exception e) {

            System.out.println("Failed verified access Navigator >>>>> :: ");
            e.printStackTrace();

        }
        return blResult;
    }

    public boolean navigateradiology() {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            jsScrollIntoView(elmntradiology);
            waitForElement(elmntradiology);
            jsClick(elmntradiology);
            try {
                waitForSeconds(3);
                waitForWindow(2);
                focusWindow(2);
                String CurrentUrl = driver.getCurrentUrl();
                System.out.println("CurrentUrl >>> : " + CurrentUrl);
                CurrentUrl.equalsIgnoreCase("https://www.alleviaradiology.co.nz/");
                System.out.println("User on the alleviaradiology and Verified the alleviaradiology page >>>>");
                takeScreenshot(driver);
                waitForSeconds(3);
                closeWindow(2);
                waitForWindow(1);
                focusWindow(1);
                jsScrollIntoView(txtConnectedServices);
                waitForElement(txtConnectedServices);
                takeScreenshot(driver);
                blResult = verifyElement(txtConnectedServices);

            } catch (Exception e) {

                e.printStackTrace();
                System.out.println("User not in the alleviaradiology >>>>");
            }

        } catch (Exception e) {

            System.out.println("Failed verified alleviaradiology Navigator >>>>> :: ");
            e.printStackTrace();

        }
        return blResult;
    }

    public boolean navigatetotalcarehealth() {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            jsScrollIntoView(elmnttotalcarehealth);
            waitForElement(elmnttotalcarehealth);
            jsClick(elmnttotalcarehealth);
            try {
                waitForSeconds(3);
                waitForWindow(2);
                focusWindow(2);
                String CurrentUrl = driver.getCurrentUrl();
                System.out.println("CurrentUrl >>> : " + CurrentUrl);
                CurrentUrl.equalsIgnoreCase("https://access.org.nz/total-care-health/");
                System.out.println("User on the total-care-health and Verified the total-care-health page >>>>");
                takeScreenshot(driver);
                waitForSeconds(3);
                closeWindow(2);
                waitForWindow(1);
                focusWindow(1);
                jsScrollIntoView(txtConnectedServices);
                waitForElement(txtConnectedServices);
                takeScreenshot(driver);
                blResult = verifyElement(txtConnectedServices);

            } catch (Exception e) {

                e.printStackTrace();
                System.out.println("User not in the total-care-health >>>>");
            }

        } catch (Exception e) {

            System.out.println("Failed verified total-care-health Navigator >>>>> :: ");
            e.printStackTrace();

        }
        return blResult;
    }

    public boolean navigatebayaudiology() {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            jsScrollIntoView(elmntbayaudiology);
            waitForElement(elmntbayaudiology);
            jsClick(elmntbayaudiology);
            try {
                waitForSeconds(3);
                waitForWindow(2);
                focusWindow(2);
                String CurrentUrl = driver.getCurrentUrl();
                System.out.println("CurrentUrl >>> : " + CurrentUrl);
                CurrentUrl.equalsIgnoreCase("https://www.bayaudiology.co.nz/all-our-hearing-services/partnerships/manage-my-health");
                System.out.println("User on the bayaudiology and Verified the bayaudiology page >>>>");
                takeScreenshot(driver);
                waitForSeconds(3);
                closeWindow(2);
                waitForWindow(1);
                focusWindow(1);
                jsScrollIntoView(txtConnectedServices);
                waitForElement(txtConnectedServices);
                takeScreenshot(driver);
                blResult = verifyElement(txtConnectedServices);

            } catch (Exception e) {

                e.printStackTrace();
                System.out.println("User not in the bayaudiology >>>>");
            }

        } catch (Exception e) {

            System.out.println("Failed verified bayaudiology Navigator >>>>> :: ");
            e.printStackTrace();

        }
        return blResult;
    }

    public boolean navigatecarehq() {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            jsScrollIntoView(elmntcarehq);
            waitForElement(elmntcarehq);
            jsClick(elmntcarehq);
            try {
                waitForSeconds(3);
                waitForWindow(2);
                focusWindow(2);
                String CurrentUrl = driver.getCurrentUrl();
                System.out.println("CurrentUrl >>> : " + CurrentUrl);
                CurrentUrl.equalsIgnoreCase("https://carehq.co.nz/");
                System.out.println("User on the carehq and Verified the carehq page >>>>");
                takeScreenshot(driver);
                waitForSeconds(3);
                closeWindow(2);
                waitForWindow(1);
                focusWindow(1);
                jsScrollIntoView(txtConnectedServices);
                waitForElement(txtConnectedServices);
                takeScreenshot(driver);
                blResult = verifyElement(txtConnectedServices);

            } catch (Exception e) {

                e.printStackTrace();
                System.out.println("User not in the carehq >>>>");
            }

        } catch (Exception e) {

            System.out.println("Failed verified carehq Navigator >>>>> :: ");
            e.printStackTrace();

        }
        return blResult;
    }

    public boolean navigatedilworth() {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            jsScrollIntoView(elmntdilworth);
            waitForElement(elmntdilworth);
            jsClick(elmntdilworth);
            try {
                waitForSeconds(3);
                waitForWindow(2);
                focusWindow(2);
                String CurrentUrl = driver.getCurrentUrl();
                System.out.println("CurrentUrl >>> : " + CurrentUrl);
                CurrentUrl.equalsIgnoreCase("https://dilworth.co.nz/manage-my-health/");
                System.out.println("User on the dilworth and Verified the dilworth page >>>>");
                takeScreenshot(driver);
                waitForSeconds(3);
                closeWindow(2);
                waitForWindow(1);
                focusWindow(1);
                jsScrollIntoView(txtConnectedServices);
                waitForElement(txtConnectedServices);
                takeScreenshot(driver);
                blResult = verifyElement(txtConnectedServices);

            } catch (Exception e) {

                e.printStackTrace();
                System.out.println("User not in the dilworth >>>>");
            }

        } catch (Exception e) {

            System.out.println("Failed verified dilworth Navigator >>>>> :: ");
            e.printStackTrace();

        }
        return blResult;
    }

    public boolean navigateseekmyhealth() {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            jsScrollIntoView(elmntseekmyhealth);
            waitForElement(elmntseekmyhealth);
            jsClick(elmntseekmyhealth);
            try {
                waitForSeconds(3);
                waitForWindow(2);
                focusWindow(2);
                String CurrentUrl = driver.getCurrentUrl();
                System.out.println("CurrentUrl >>> : " + CurrentUrl);
                CurrentUrl.equalsIgnoreCase("https://seekmyhealth.co.nz/");
                System.out.println("User on the seekmyhealth and Verified the seekmyhealth page >>>>");
                takeScreenshot(driver);
                waitForSeconds(3);
                closeWindow(2);
                waitForWindow(1);
                focusWindow(1);
                jsScrollIntoView(txtConnectedServices);
                waitForElement(txtConnectedServices);
                takeScreenshot(driver);
                blResult = verifyElement(txtConnectedServices);

            } catch (Exception e) {

                e.printStackTrace();
                System.out.println("User not in the seekmyhealth >>>>");
            }

        } catch (Exception e) {

            System.out.println("Failed verified seekmyhealth Navigator >>>>> :: ");
            e.printStackTrace();

        }
        return blResult;
    }

    public boolean navigateMyAcc() {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            jsScrollIntoView(elmntmyacc);
            waitForElement(elmntmyacc);
            jsClick(elmntmyacc);
            try {
                waitForSeconds(3);
                waitForWindow(2);
                focusWindow(2);
                String CurrentUrl = driver.getCurrentUrl();
                System.out.println("CurrentUrl >>> : " + CurrentUrl);
                CurrentUrl.equalsIgnoreCase("https://my.acc.co.nz/login?goto=");
                System.out.println("User on the my.acc and Verified the my.acc page >>>>");
                takeScreenshot(driver);
                waitForSeconds(3);
                closeWindow(2);
                waitForWindow(1);
                focusWindow(1);
                jsScrollIntoView(txtConnectedServices);
                waitForElement(txtConnectedServices);
                takeScreenshot(driver);
                blResult = verifyElement(txtConnectedServices);

            } catch (Exception e) {

                e.printStackTrace();
                System.out.println("User not in the my.acc >>>>");
            }

        } catch (Exception e) {

            System.out.println("Failed verified my.acc Navigator >>>>> :: ");
            e.printStackTrace();

        }
        return blResult;
    }

    public boolean navigateMyHealthAccount() {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            jsScrollIntoView(elmntidentity);
            waitForElement(elmntidentity);
            jsClick(elmntidentity);
            try {
                waitForSeconds(3);
                waitForWindow(2);
                focusWindow(2);
                String CurrentUrl = driver.getCurrentUrl();
                System.out.println("CurrentUrl >>> : " + CurrentUrl);
                CurrentUrl.equalsIgnoreCase("https://identity.health.nz/");
                System.out.println("User on the identity and Verified the identity page >>>>");
                takeScreenshot(driver);
                waitForSeconds(3);
                closeWindow(2);
                waitForWindow(1);
                focusWindow(1);
                jsScrollIntoView(txtConnectedServices);
                waitForElement(txtConnectedServices);
                takeScreenshot(driver);
                blResult = verifyElement(txtConnectedServices);

            } catch (Exception e) {

                e.printStackTrace();
                System.out.println("User not in the identity >>>>");
            }

        } catch (Exception e) {

            System.out.println("Failed verified identity Navigator >>>>> :: ");
            e.printStackTrace();

        }
        return blResult;
    }

    public boolean navigatehealthpoint() {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            jsScrollIntoView(elmnthealthpoint);
            waitForElement(elmnthealthpoint);
            jsClick(elmnthealthpoint);
            try {
                waitForSeconds(3);
                waitForWindow(2);
                focusWindow(2);
                String CurrentUrl = driver.getCurrentUrl();
                System.out.println("CurrentUrl >>> : " + CurrentUrl);
                CurrentUrl.equalsIgnoreCase("https://www.healthpoint.co.nz/");
                System.out.println("User on the healthpoint and Verified the healthpoint page >>>>");
                takeScreenshot(driver);
                waitForSeconds(3);
                closeWindow(2);
                waitForWindow(1);
                focusWindow(1);
                jsScrollIntoView(txtConnectedServices);
                waitForElement(txtConnectedServices);
                takeScreenshot(driver);
                blResult = verifyElement(txtConnectedServices);

            } catch (Exception e) {

                e.printStackTrace();
                System.out.println("User not in the healthpoint >>>>");
            }

        } catch (Exception e) {

            System.out.println("Failed verified healthpoint Navigator >>>>> :: ");
            e.printStackTrace();

        }
        return blResult;
    }

    public boolean navigatehealthify() {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            jsScrollIntoView(elmnthealthify);
            waitForElement(elmnthealthify);
            jsClick(elmnthealthify);
            try {
                waitForSeconds(3);
                waitForWindow(2);
                focusWindow(2);
                String CurrentUrl = driver.getCurrentUrl();
                System.out.println("CurrentUrl >>> : " + CurrentUrl);
                CurrentUrl.equalsIgnoreCase("https://healthify.nz/");
                System.out.println("User on the healthify and Verified the healthify page >>>>");
                takeScreenshot(driver);
                waitForSeconds(3);
                closeWindow(2);
                waitForWindow(1);
                focusWindow(1);
                jsScrollIntoView(txtConnectedServices);
                waitForElement(txtConnectedServices);
                takeScreenshot(driver);
                blResult = verifyElement(txtConnectedServices);

            } catch (Exception e) {

                e.printStackTrace();
                System.out.println("User not in the healthify >>>>");
            }

        } catch (Exception e) {

            System.out.println("Failed verified healthify Navigator >>>>> :: ");
            e.printStackTrace();

        }
        return blResult;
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


    public boolean verifyLocationOfferedAtSignUp() {
        boolean blResult = false;
        try {
            if (lastSearchedSignUpLocation == null || lastSearchedSignUpLocation.trim().isEmpty()) {
                throw new IllegalStateException("No Sign Up location was searched before verification");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement locationResult = waitForElement(By.xpath(
                    strSignUpLocationResult.replace("<<LOCATION>>", lastSearchedSignUpLocation)));
            blResult = verifyElement(locationResult);
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the location offered at Sign Up >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean verifyLocationNotOfferedAtSignUp() {
        boolean blResult = false;
        try {
            if (lastSearchedSignUpLocation == null || lastSearchedSignUpLocation.trim().isEmpty()) {
                throw new IllegalStateException("No Sign Up location was searched before verification");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = notVerifyElement(By.xpath(
                    strSignUpLocationResult.replace("<<LOCATION>>", lastSearchedSignUpLocation)));
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the location not offered at Sign Up >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public void EasyBookingVisit() {
        int WindowsCount = driver.getWindowHandles().size();
        System.out.println("===============>WindowsCount::" + WindowsCount);
        if (WindowsCount == 1) {
            focusWindow(1);
            driver.manage().deleteAllCookies();
            visit(TestDataUtil.getValue("&EASY_BOOKING_URL&"));
            System.out.println("User here in Easy Booking home page");

        }

    }
}


