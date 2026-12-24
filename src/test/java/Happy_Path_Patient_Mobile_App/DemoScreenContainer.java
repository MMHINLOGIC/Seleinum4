package Happy_Path_Patient_Mobile_App;


import Happy_Path_Patient_Mobile_App.screens.*;
import cap.helpers.Constants;
import cap.utilities.SharedDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.appmanagement.ApplicationState;
import io.appium.java_client.ios.IOSDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Created by Codoidian-pc on 05/03/2022.
 */
public class DemoScreenContainer extends SharedDriver {
    private WebDriver driver;

    //Demo Mobile Application Screens
    public static AppPopupHandler appPopupHandler;
    public static LoginScreen loginScreen;
    public static HomeScreen homeScreen;
    public static AppointmentsScreen appointmentsScreen;
    public static HealthRecordsScreen healthRecordsScreen;
    public static RepeatRequestPrescriptionScreen repeatRequestPrescriptionScreen;
    public static MessageScreen messageScreen;
    public static ConnectedSerivceScreen connectedServicesScreen;
    public static HelpSupportScreen helpSupportScreen;
    public static HealthIndicatorsScreen healthIndicatorsScreen;
    public static AlexHealthRecordsScreen alexHealthRecordsScreen;

    public static Scenario myScenario;
    public static LinkedHashMap<String, String> printTestDataMap = new LinkedHashMap<String, String>();

    String strExecutionType= System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE,"");


    public DemoScreenContainer() {
        driver = SharedDriver.getMobileDriver();
        initScreens();
//        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            driver = SharedDriver.getDriver();
//            initPages();
//        }
//
//        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
//            driver = SharedDriver.getDriver();
//            mobileDriver = SharedDriver.getMobileDriver();
//            initPages();
//        }
//
//        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
//            driver = SharedDriver.getDriver();
//            initPages();
//        }
//
//        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("WEBMOBILE")) {
////            DriverUtil.driver=driverUtil.getDriver();
//            driver = SharedDriver.getDriver();
//            mobileDriver = SharedDriver.getMobileDriver();
//            initPages();
//        }
//
//        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("TABLETVIEW")) {
//            driver = SharedDriver.getDriver();
//            mobileDriver = SharedDriver.getMobileDriver();
//            initPages();
//        }
    }

    private void initScreens() {
        // Mobile Application Screens
        appPopupHandler = new AppPopupHandler(driver);
        loginScreen = new LoginScreen(driver);
        homeScreen = new HomeScreen(driver);
        appointmentsScreen = new AppointmentsScreen(driver);
        healthRecordsScreen = new HealthRecordsScreen(driver);
        repeatRequestPrescriptionScreen = new RepeatRequestPrescriptionScreen(driver);
        messageScreen = new MessageScreen(driver);
        connectedServicesScreen = new ConnectedSerivceScreen(driver);
        helpSupportScreen = new HelpSupportScreen(driver);
        healthIndicatorsScreen = new HealthIndicatorsScreen(driver);
        alexHealthRecordsScreen = new AlexHealthRecordsScreen(driver);
    }

    @After("@MOBILE")
    public void afterScenario(Scenario scenario) {
        String name = scenario == null ? "" : String.valueOf(scenario.getName());
        // 1. Record the primary result (existing console/scenario.log output kept).
        try {
            if (printTestDataMap.size() > 0) {
                for (Map.Entry<String, String> entry : printTestDataMap.entrySet()) {
                    scenario.log(entry.getKey().concat(": ").concat(entry.getValue()));
                }
            }
        } catch (RuntimeException recordProblem) {
            System.out.println("[scenario-cleanup] " + name + ": step-log replay problem ("
                    + recordProblem.getClass().getSimpleName() + "): " + recordProblem.getMessage());
        }
        System.out.println("\n Scenario outline: " + scenario.getName());
        System.out.println("\n Scenario Status: " + scenario.getStatus());
        System.out.println("[scenario-end] " + name + ": status=" + scenario.getStatus()
                + " at=" + System.currentTimeMillis());
        // 2. Evidence before any cleanup navigation; a capture problem is logged separately and never changes the result.
        try {
            byte[] imageBytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(imageBytes, "image/png", "");
        } catch (Exception captureProblem) {
            System.out.println("[scenario-cleanup] " + name + ": evidence capture problem ("
                    + captureProblem.getClass().getSimpleName() + "): " + captureProblem.getMessage()
                    + " at=" + System.currentTimeMillis());
        }
        // 3. Cleanup: close popups -> return to Home (same session). Guarded; separate outcome; never changes the result.
        try {
            if (loginScreen != null) {
                loginScreen.cleanupAfterScenario(scenario);
            } else {
                System.out.println("[scenario-cleanup] " + name + ": outcome=skipped reason=no-login-screen at=" + System.currentTimeMillis());
            }
        } catch (RuntimeException | AssertionError cleanupProblem) {
            System.out.println("[scenario-cleanup] " + name + ": problem ("
                    + cleanupProblem.getClass().getSimpleName() + "): " + cleanupProblem.getMessage()
                    + " at=" + System.currentTimeMillis());
        }
        // 4. Existing failure-only diagnostics / app-availability relaunch (kept, guarded so it cannot mask the primary result).
        if (scenario.isFailed()) {
            try {
                System.out.println("Scenario Failed");
                if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
                    ApplicationState activity = ((AndroidDriver) driver).queryAppState("managemyhealth.co.nz");
                    System.out.println("\n >> Get Current Activity: " + activity);
                    if (activity.toString().contains("BACKGROUND") || activity.toString().contains("NOT_RUNNING")) {
                        System.out.println("\n In this execution, " + scenario.getName() + " -  App Closed unfortunately...");
                        loginScreen.reLaunchAppAndroid();
                    }
                } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
                    ApplicationState activity = ((IOSDriver) driver).queryAppState("managemyhealth.co.nz");
                    if (activity.toString().contains("BACKGROUND") || activity.toString().contains("NOT_RUNNING")) {
                        System.out.println("Get Current APP Activity:: " + activity);
                        loginScreen.reLaunchAppIOS();
                    }
                }
            } catch (RuntimeException diagnosticsProblem) {
                System.out.println("[scenario-cleanup] " + name + ": failure diagnostics problem ("
                        + diagnosticsProblem.getClass().getSimpleName() + "): " + diagnosticsProblem.getMessage()
                        + " at=" + System.currentTimeMillis());
            }
        }
    }


    @Before("@MOBILE")
    //@Before("not @API and not @WEB and not @Desktop")
    public void before(Scenario scenario1) {
        printTestDataMap.clear();
        myScenario = scenario1;
        // Scenario-flow (22 Dec 2026): the hook records only; start/navigation and
        // sign-in are owned by the first Given step (LoginScreen.startScenario).
        if (loginScreen != null && scenario1 != null) {
            loginScreen.recordScenario(scenario1);
        }
    }
}
