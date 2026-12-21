package Happy_Path_Patient_Web;


import Happy_Path_Patient_Web.pages.*;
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

public class NewPageContainer {
    private WebDriver driver;
    public static Scenario myScenario;
    public static LinkedHashMap<String, String> printTestDataMap = new LinkedHashMap<String, String>();

    public SimpleMode simpleMode;
    public Global_Search globalSearch;
    public Appointment_Fees appointmentFees;
    public Patient_Messages patientMessages;
    public Patient_Notifications patientNotifications;
    public My_Payments myPayments;
    public Seek_My_Health seekMyHealth;
    public MedicAlert medicAlert;
    public Language language;
    public Help_Support helpSupport;
    public Easy_Booking easyBooking;
    public Self_Check_In selfCheckIn;
    public Alex_Health_Records alexHealthRecords;
    public Alex_Provider_Settings alexProviderSettings;
    public Service_Based_Appointments serviceBasedAppointments;
    public AlexHealthRecords alexHealthRecordsPage;
    public Two_Step_Verification twoStepVerification;
    public Patient_Profile patientProfile;
    public Appointment_Calendar appointmentCalendar;
    public Health_Documents healthDocuments;
    public Connected_Services connectedServices;
    public Pharmacy_Favourites pharmacyFavourites;

    public RepeatPrescription repeatPrescription;
    public MyHealthRecordsPage myHealthRecordsPage;
    public MessagesPage messagesPage;
    public ProfilesPage profilesPage;
    public MyHealthCentresPage myHealthCentresPage;


    public MyHealthIndicators myHealthIndicators;
    public ResourcesPage resourcesPage;
    public MyHealthDocumentsPage myHealthDocumentsPage;
    public DashboardPage dashboardPage;
    public HomePage homePage;

    public AppointmentsPage appointmentsPage;
    public Alex_Appointments alexAppointments;






    public NewPageContainer(){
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
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("TABLETVIEW")) {
            driver = SharedDriver.getDriver();
            initPages();
        }
    }

    private void initPages() {
        homePage = new HomePage(driver);
        simpleMode=new SimpleMode(driver);
        globalSearch = new Global_Search(driver);
        appointmentFees = new Appointment_Fees(driver);
        patientMessages = new Patient_Messages(driver);
        patientNotifications = new Patient_Notifications(driver);
        myPayments = new My_Payments(driver);
        seekMyHealth = new Seek_My_Health(driver);
        medicAlert = new MedicAlert(driver);
        language = new Language(driver);
        helpSupport = new Help_Support(driver);
        easyBooking = new Easy_Booking(driver);
        selfCheckIn = new Self_Check_In(driver);
        alexHealthRecords = new Alex_Health_Records(driver);
        alexProviderSettings = new Alex_Provider_Settings(driver);
        serviceBasedAppointments = new Service_Based_Appointments(driver);
        alexHealthRecordsPage = new AlexHealthRecords(driver);
        twoStepVerification = new Two_Step_Verification(driver);
        patientProfile = new Patient_Profile(driver);
        appointmentCalendar = new Appointment_Calendar(driver);
        healthDocuments = new Health_Documents(driver);
        connectedServices = new Connected_Services(driver);
        pharmacyFavourites = new Pharmacy_Favourites(driver);


        appointmentsPage = new AppointmentsPage(driver);
        alexAppointments = new Alex_Appointments(driver);
        repeatPrescription = new RepeatPrescription(driver);
        myHealthRecordsPage = new MyHealthRecordsPage(driver);
        messagesPage = new MessagesPage(driver);
        profilesPage = new ProfilesPage(driver);
        myHealthCentresPage = new MyHealthCentresPage(driver);
        myHealthIndicators = new MyHealthIndicators(driver);
        resourcesPage = new ResourcesPage(driver);
        myHealthDocumentsPage = new MyHealthDocumentsPage(driver);
        dashboardPage = new DashboardPage(driver);

    }

    @After("@WEB")
    public void afterScenario(Scenario scenario) {
        if (printTestDataMap.size() > 0) {
            for (Map.Entry<String, String> entry : printTestDataMap.entrySet()) {
                scenario.log(entry.getKey().concat(": ").concat(entry.getValue()));
            }
        }
        if (scenario.isFailed()) {
            byte[] imageBytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(imageBytes, "image/png", "");
        }
        closeExtraWindows();
        System.out.println("\n Scenario Outline: " + scenario.getName());
        System.out.println("\n Scenario Status: " + scenario.getStatus());
    }

    /* A scenario that fails while a second window is open (Seek My Health, MedicAlert) would leave it open, and the
       shared login steps treat two windows as the provider portal. Close extra windows after every scenario. */
    private void closeExtraWindows() {
        if (driver == null) {
            return;
        }
        try {
            java.util.List<String> lstWindows = new java.util.ArrayList<>(driver.getWindowHandles());
            for (int inIndex = lstWindows.size() - 1; inIndex > 0; inIndex--) {
                driver.switchTo().window(lstWindows.get(inIndex));
                driver.close();
            }
            driver.switchTo().window(lstWindows.get(0));
        } catch (Exception e) {
            System.out.println(">>> Could not close extra windows :: " + e.getMessage());
        }
    }

    //  @Before("not @API and not @Mobile and not @Desktop")
    @Before("@WEB")
    public void before(Scenario scenario1) {
        printTestDataMap.clear();
        myScenario = scenario1;
    }

    /**
     * Feature 17 (Email OTP / Authenticator App, @EmailOTP): sets the per-scenario Trusted Devices rule on the
     * Two_Step_Verification page (the page code itself lives in Two_Step_Verification.java).
     * Moved here from stepDefinitions/PatientTwoStepHooks.java (22 Dec 2026).
     */
    @Before(value = "@EmailOTP and @New_Happy_Path", order = 20000)
    public void setTrustDeviceRevokeRule(Scenario scenario) {
        if (twoStepVerification == null) {
            return;
        }
        // User rule (16 Dec 2026): in the two "Trust this device - Revoke" scenarios, Trusted Devices count 0 passes
        // with a message only; a shown trusted device is revoked.
        boolean blTrustDeviceRevoke = scenario.getSourceTagNames().contains("@TrustDeviceRevoke");
        twoStepVerification.setTrustCountZeroPasses(blTrustDeviceRevoke);
        System.out.println(">>> [2SV] Trust Device Revoke rule = " + blTrustDeviceRevoke);
    }

}
