package Happy_Path_Provider_Web.cukes;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/resources/Happy_Path_Provider_Web/MedicAlert.feature"},
        glue = {"Happy_Path_Provider_Web", "Happy_Path_Patient_Web_and_MR"},
        tags = "@MEDICALERT",
        monochrome = true,
        plugin = {
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "html:reports/WEB/medicalert.html",
                "json:reports/WEB/medicalert.json",
                "rerun:target/medicalert-failed.txt"
        })
public class MedicAlertCukes extends AbstractTestNGCucumberTests {
}
