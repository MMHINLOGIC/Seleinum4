package Happy_Path_Provider_Web.cukes;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        // Cucumber executes feature files in URI (alphabetical) order, so the
        // dependency order is encoded in zero-padded file names:
        // 01-CreateStaff -> 02-EditStaff -> 03-DeleteStaff -> 04..10.
        features = {
                "src/test/resources/Happy_Path_Provider_Web/Practice_Directory_01-CreateStaff.feature",
                "src/test/resources/Happy_Path_Provider_Web/Practice_Directory_02-EditStaff.feature",
                "src/test/resources/Happy_Path_Provider_Web/Practice_Directory_03-DeleteStaff.feature",
                "src/test/resources/Happy_Path_Provider_Web/Practice_Directory_04.feature",
                "src/test/resources/Happy_Path_Provider_Web/Practice_Directory_05.feature",
                "src/test/resources/Happy_Path_Provider_Web/Practice_Directory_06.feature",
                "src/test/resources/Happy_Path_Provider_Web/Practice_Directory_07.feature",
                "src/test/resources/Happy_Path_Provider_Web/Practice_Directory_08.feature",
                "src/test/resources/Happy_Path_Provider_Web/Practice_Directory_09.feature",
                "src/test/resources/Happy_Path_Provider_Web/Practice_Directory_10.feature"
        },
        glue = {"Happy_Path_Provider_Web", "Happy_Path_Patient_Web_and_MR"},
        tags = "@PRACTICE_DIRECTORY",
        monochrome = true,
        plugin = {
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "html:reports/WEB/practice-directory-all.html",
                "json:reports/WEB/practice-directory-all.json",
                "rerun:target/practice-directory-all-failed.txt"
        })
public class PracticeDirectoryAllCukes extends AbstractTestNGCucumberTests {
}
