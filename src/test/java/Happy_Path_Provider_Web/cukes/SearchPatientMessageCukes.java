package Happy_Path_Provider_Web.cukes;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/resources/Happy_Path_Provider_Web/Search_Patient_Message.feature"},
        glue = {"Happy_Path_Provider_Web", "Happy_Path_Patient_Web_and_MR"},
        tags = "@SEARCH_PATIENT_MESSAGE",
        monochrome = true,
        plugin = {
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "html:reports/WEB/search-patient-message.html",
                "json:reports/WEB/search-patient-message.json",
                "rerun:target/search-patient-message-failed.txt"
        })
public class SearchPatientMessageCukes extends AbstractTestNGCucumberTests {
}
