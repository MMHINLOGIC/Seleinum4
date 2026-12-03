package Happy_Path_Provider_Web.cukes;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/resources/Happy_Path_Provider_Web/Care_Kiosk.feature"},
        glue = {"Happy_Path_Provider_Web", "Happy_Path_Patient_Web_and_MR"},
        tags = "@CARE_KIOSK",
        monochrome = true,
        plugin = {
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "html:reports/WEB/care-kiosk.html",
                "json:reports/WEB/care-kiosk.json",
                "rerun:target/care-kiosk-failed.txt"
        })
public class CareKioskCukes extends AbstractTestNGCucumberTests {
}
