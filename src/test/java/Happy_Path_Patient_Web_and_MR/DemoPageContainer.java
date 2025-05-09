package Happy_Path_Patient_Web_and_MR;

import Happy_Path_Patient_Web_and_MR.pages.*;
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


public class DemoPageContainer {
    public WebDriver driver;
    public static Scenario myScenario;
    public static LinkedHashMap<String, String> printTestDataMap = new LinkedHashMap<String, String>();

    public HomePage homePage;
    public AppointmentsPage appointmentsPage;
    public RepeatPrescription repeatPrescription;
    public MyHealthRecordsPage myHealthRecordsPage;
    public MessagesPage messagesPage;


    public DemoPageContainer() {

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
        appointmentsPage = new AppointmentsPage(driver);
        repeatPrescription = new RepeatPrescription(driver);
        myHealthRecordsPage = new MyHealthRecordsPage(driver);
        messagesPage = new MessagesPage(driver);
    }



    @After("@WEB")
    public void afterScenario(Scenario scenario) {
        if(driver != null) {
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
        }
    }

//    @After("@WEB")
//    public void afterScenario(Scenario scenario) {
//        try {
//            if (printTestDataMap.size() > 0) {
//                for (Map.Entry<String, String> entry : printTestDataMap.entrySet()) {
//                    scenario.log(entry.getKey().concat(": ").concat(entry.getValue()));
//                }
//            }
//
//            if (scenario.isFailed()) {
//                try {
//                    byte[] imageBytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
//                    scenario.attach(imageBytes, "image/png", "Failure Screenshot");
//                } catch (Exception e) {
//                    System.out.println("Screenshot skipped - session might be closed.");
//                }
//            }
//
//            System.out.println("\n Scenario Outline: " + scenario.getName());
//            System.out.println("\n Scenario Status: " + scenario.getStatus());
//        } finally {
//            if (driver != null) {
//                System.out.println("Closing browser...");
//                driver.quit();
//            }
//        }
//    }
//}



    //  @Before("not @API and not @Mobile and not @Desktop")
    @Before("@WEB")
    public void before(Scenario scenario1) {
        printTestDataMap.clear();
        myScenario = scenario1;
    }
}
