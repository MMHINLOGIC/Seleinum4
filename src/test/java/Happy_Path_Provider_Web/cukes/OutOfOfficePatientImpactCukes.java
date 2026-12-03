package Happy_Path_Provider_Web.cukes;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/resources/Happy_Path_Provider_Web/Out_Of_Office_Patient_Impact.feature"},
        glue = {"Happy_Path_Provider_Web", "Happy_Path_Patient_Web_and_MR"},
        tags = "@OUT_OF_OFFICE_PATIENT_IMPACT",
        monochrome = true,
        plugin = {
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "html:reports/WEB/out-of-office-patient-impact.html",
                "json:reports/WEB/out-of-office-patient-impact.json",
                "rerun:target/out-of-office-patient-impact-failed.txt"
        })
public class OutOfOfficePatientImpactCukes extends AbstractTestNGCucumberTests {
}
