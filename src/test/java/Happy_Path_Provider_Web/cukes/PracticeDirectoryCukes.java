package Happy_Path_Provider_Web.cukes;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/resources/Happy_Path_Provider_Web/Practice_Directory_03-DeleteStaff.feature"},
        glue = {"Happy_Path_Provider_Web", "Happy_Path_Patient_Web_and_MR"},
        tags = "@PRACTICE_DIRECTORY",
        monochrome = true,
        plugin = {
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "html:reports/WEB/practice-directory.html",
                "json:reports/WEB/practice-directory.json",
                "rerun:target/practice-directory-failed.txt"
        })
public class PracticeDirectoryCukes extends AbstractTestNGCucumberTests {
}
