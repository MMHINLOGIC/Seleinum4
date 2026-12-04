package Happy_Path_Provider_Web.cukes;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/resources/Happy_Path_Provider_Web/Practice_Directory_01-CreateStaff.feature"},
        glue = {"Happy_Path_Provider_Web", "Happy_Path_Patient_Web_and_MR"},
        tags = "@PRACTICE_DIRECTORY",
        monochrome = true,
        plugin = {
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "html:reports/WEB/practice-directory-02.html",
                "json:reports/WEB/practice-directory-02.json",
                "rerun:target/practice-directory-02-failed.txt"
        })
public class PracticeDirectory02Cukes extends AbstractTestNGCucumberTests {
}
