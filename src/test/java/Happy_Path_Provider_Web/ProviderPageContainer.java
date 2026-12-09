package Happy_Path_Provider_Web;

import Happy_Path_Patient_Web_and_MR.pages.AppointmentsPage;
import Happy_Path_Patient_Web_and_MR.pages.HomePage;
import Happy_Path_Provider_Web.pages.*;
import Sanity_Patient_Web.pages.MyHealthCentresPage;
import cap.helpers.Constants;
import cap.utilities.SharedDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.util.LinkedHashMap;
import java.util.Map;

public class ProviderPageContainer {
    private WebDriver driver;
    public static Scenario myScenario;
    public static LinkedHashMap<String, String> printTestDataMap = new LinkedHashMap<String, String>();
    public ProviderHomePage providerHomePage;
    public LoginPage loginPage;
    public ProviderFooterLinkVerificationPages providerFooterPage;
    public ProviderProfileFlowsPages providerProfileFlowsPages;

    public ProviderReportingPages providerReportingPages;
    public ProviderDashboardNavigationPages providerDashboardNavigationPages;
    public RepeatScriptSettingPage repeatScriptSettingPage;
    public RRPScriptFeeSettingsPage rrpScriptFeeSettingsPage;
    public PreScreeningPage preScreeningPage;
    public AppointmentMessagePage appointmentMessagePage;
    public AppointmentsPage appointmentsPage;
    public ProviderMessagesPage providerMessagesPage;
    public AppointmentSettingPage appointmentSettingPage;
    public HomePage homePage;
    public PhoneAppointmentSettingPage phoneAppointmentSettingPage;
    public RecallSettingPage recallSettingPage;
    public MyAppointmentPage myAppointmentPage;
    public OnlinePaymentSettingsPage onlinePaymentsSettingPage;

    public VideoConsultationsPage videoConsultationsPage;

    public SetupServicesPage setupServicesPage;

    public AppointmentRemainderSettingsPage appointmentReminderSettingPage;

    public VideoConsultationsSettingPage videoConsultationsSettingPage;

    public AlternativeProviderPage alternativeProviderPage;

    public SMSSettingsPage sMSSettingsPage;

    public AppointmentReasonPage appointmentReasonPage;

    public PreScreeningQuestionnairePage preScreeningQuestionnairePage;


    public ManageProvidersPage manageProviderspage;

    public PaymentReportPage paymentReportPage;

    public PracticeTermsPage practiceTermsPage;

    public MerchantAccountSetupPage merchantAccountSetupPage;

    public MyHealthCentresPage myHealthCentresPage;

    public ConfigureServicesPage configureServicesPage;

    public SehrAuditPage sehrAuditPage;

    public NoticeBoardPage noticeBoardPage;

    public CareKioskPage careKioskPage;

    public SelfRegistrationPage selfRegistrationPage;

    public MedicAlertPage medicAlertPage;

    public ConnectedServicesPage connectedServicesPage;

    public ReportAdminPage reportAdminPage;

    public ProviderPatientSearchPage providerPatientSearchPage;

    public PracticeDirectoryPage practiceDirectoryPage;

    public ProviderPatientRecordsPages providerPatientRecordsPages;
    public ApptConfigPatientViewPage apcPatientViewPage;
    public ProviderTwoStepVerificationPage providerTwoStepVerificationPage;
    public ProviderSupportCentrePage providerSupportCentrePage;
    public ProviderSessionTimeoutPage providerSessionTimeoutPage;
    public SecureMessagingComposeCheckPage secureMessagingComposeCheckPage;
    public ProviderSettingsPatientImpactPage providerSettingsPatientImpactPage;
    public GroupMessageEmailPage groupMessageEmailPage;
    public ReferralHubPage referralHubPage;
    public Happy_Path_Patient_Web_and_MR.pages.RepeatPrescription patientRepeatPrescription;



    public ProviderPageContainer() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            driver = SharedDriver.getDriver();
            initPages();
        }

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            driver = SharedDriver.getDriver();
            driver = SharedDriver.getMobileDriver();
            initPages();
        }

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            driver = SharedDriver.getDriver();
            initPages();
        }

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("WEBMOBILE")) {
            driver = SharedDriver.getDriver();
            initPages();
        }

    }

    private void initPages() {
        loginPage = new LoginPage(driver);
        providerFooterPage = new ProviderFooterLinkVerificationPages(driver);
        providerProfileFlowsPages = new ProviderProfileFlowsPages(driver);
        providerReportingPages = new ProviderReportingPages(driver);
        providerDashboardNavigationPages = new ProviderDashboardNavigationPages(driver);
        providerHomePage = new ProviderHomePage(driver);
        repeatScriptSettingPage = new RepeatScriptSettingPage(driver);
        rrpScriptFeeSettingsPage = new RRPScriptFeeSettingsPage(driver);
        preScreeningPage = new PreScreeningPage(driver);
        appointmentMessagePage = new AppointmentMessagePage(driver);
        appointmentsPage = new AppointmentsPage(driver);
        providerMessagesPage = new ProviderMessagesPage(driver);
        appointmentSettingPage = new AppointmentSettingPage(driver);
        phoneAppointmentSettingPage = new PhoneAppointmentSettingPage(driver);
        recallSettingPage = new RecallSettingPage(driver);
        myAppointmentPage = new MyAppointmentPage(driver);
        onlinePaymentsSettingPage = new OnlinePaymentSettingsPage(driver);
        videoConsultationsPage = new VideoConsultationsPage(driver);
        setupServicesPage = new SetupServicesPage(driver);
        appointmentReminderSettingPage = new    AppointmentRemainderSettingsPage(driver);
        videoConsultationsSettingPage = new VideoConsultationsSettingPage(driver);
        alternativeProviderPage = new AlternativeProviderPage(driver);
        sMSSettingsPage = new SMSSettingsPage(driver);
        appointmentReasonPage = new AppointmentReasonPage(driver);
        preScreeningQuestionnairePage=new PreScreeningQuestionnairePage(driver);
        manageProviderspage=new ManageProvidersPage(driver);
        practiceDirectoryPage=new PracticeDirectoryPage(driver);
        paymentReportPage = new PaymentReportPage(driver);
        practiceTermsPage = new PracticeTermsPage(driver);
        merchantAccountSetupPage = new MerchantAccountSetupPage(driver);
        myHealthCentresPage = new MyHealthCentresPage(driver);
        configureServicesPage = new ConfigureServicesPage(driver);
        sehrAuditPage = new SehrAuditPage(driver);
        noticeBoardPage = new NoticeBoardPage(driver);
        careKioskPage = new CareKioskPage(driver);
        selfRegistrationPage = new SelfRegistrationPage(driver);
        medicAlertPage = new MedicAlertPage(driver);
        connectedServicesPage = new ConnectedServicesPage(driver);
        reportAdminPage = new ReportAdminPage(driver);
        providerPatientSearchPage = new ProviderPatientSearchPage(driver);
        providerPatientRecordsPages = new ProviderPatientRecordsPages(driver);
        apcPatientViewPage = new ApptConfigPatientViewPage(driver);
        providerTwoStepVerificationPage = new ProviderTwoStepVerificationPage(driver);
        providerSupportCentrePage = new ProviderSupportCentrePage(driver);
        providerSessionTimeoutPage = new ProviderSessionTimeoutPage(driver);
        secureMessagingComposeCheckPage = new SecureMessagingComposeCheckPage(driver);
        providerSettingsPatientImpactPage = new ProviderSettingsPatientImpactPage(driver);
        groupMessageEmailPage = new GroupMessageEmailPage(driver);
        referralHubPage = new ReferralHubPage(driver);
        patientRepeatPrescription = new Happy_Path_Patient_Web_and_MR.pages.RepeatPrescription(driver);
    }

    @After("@WEB")
    public void afterScenario(Scenario scenario) {
        try {
            if (printTestDataMap.size() > 0) {
                for (Map.Entry<String, String> entry : printTestDataMap.entrySet()) {
                    scenario.log(entry.getKey().concat(": ").concat(entry.getValue()));
                }
            }
            if (scenario.isFailed()) {
                byte[] imageBytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                scenario.attach(imageBytes, "image/png", "");
            }
            System.out.println("\n Scenario Outline: " + scenario.getName());
            System.out.println("\n Scenario Status: " + scenario.getStatus());
        } finally {
            if (scenario.getSourceTagNames().contains("@LOGIN_PAGE") && loginPage != null) {
                loginPage.restoreLoginWindow();
            }
            if ((scenario.getSourceTagNames().contains("@PROVIDER_FOOTER")
                    || scenario.getSourceTagNames().contains("@PROVIDER_FOOTER_LINK"))
                    && providerFooterPage != null) {
                providerFooterPage.restorePortalWindow();
            }
        }
    }

    //  @Before("not @API and not @Mobile and not @Desktop")
    @Before("@WEB")
    public void before(Scenario scenario1) {
        printTestDataMap.clear();
        myScenario = scenario1;
    }
}

