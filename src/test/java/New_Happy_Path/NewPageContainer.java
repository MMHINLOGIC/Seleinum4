package New_Happy_Path;



import cap.helpers.Constants;
import cap.utilities.SharedDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import New_Happy_Path.pages.Appointment_Fees;
import New_Happy_Path.pages.Global_Search;
import New_Happy_Path.pages.Patient_Messages;
import New_Happy_Path.pages.Patient_Notifications;
import New_Happy_Path.pages.My_Payments;
import New_Happy_Path.pages.Seek_My_Health;
import New_Happy_Path.pages.MedicAlert;
import New_Happy_Path.pages.Language;
import New_Happy_Path.pages.Help_Support;
import New_Happy_Path.pages.Easy_Booking;
import New_Happy_Path.pages.Self_Check_In;
import New_Happy_Path.pages.SimpleMode;
import New_Happy_Path.pages.Alex_Health_Records;
import New_Happy_Path.pages.Alex_Provider_Settings;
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

    }

    private void initPages() {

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

}
