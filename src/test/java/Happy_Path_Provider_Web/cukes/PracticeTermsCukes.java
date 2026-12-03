package Happy_Path_Provider_Web.cukes;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/resources/Happy_Path_Provider_Web/Online_Practice_Terms.feature"},
        glue = {"Happy_Path_Provider_Web", "Happy_Path_Patient_Web_and_MR"},
        tags = "@ONLINE_PRACTICE_TERMS",
        monochrome = true,
        plugin = {
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "html:reports/WEB/practice-terms.html",
                "json:reports/WEB/practice-terms.json",
                "rerun:target/practice-terms-failed.txt"
        })
public class PracticeTermsCukes extends AbstractTestNGCucumberTests {
}
