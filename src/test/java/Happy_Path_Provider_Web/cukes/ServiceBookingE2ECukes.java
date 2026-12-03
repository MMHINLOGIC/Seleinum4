package Happy_Path_Provider_Web.cukes;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/resources/Happy_Path_Provider_Web/Service_Booking_E2E.feature"},
        glue = {"Happy_Path_Provider_Web", "Happy_Path_Patient_Web_and_MR"},
        tags = "@SERVICE_BOOKING_E2E",
        monochrome = true,
        plugin = {
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "html:reports/WEB/service-booking-e2e.html",
                "json:reports/WEB/service-booking-e2e.json",
                "rerun:target/service-booking-e2e-failed.txt"
        })
public class ServiceBookingE2ECukes extends AbstractTestNGCucumberTests {
}
