package Happy_Path_Provider_Web.cukes;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.BeforeClass;

@CucumberOptions(features = {"@target/failedrerun.txt"},
        monochrome = true,
        tags = "@PROVIDER_HAPPY_PATH",
        glue = {"Happy_Path_Provider_Web", "Happy_Path_Patient_Web"},
        plugin = {
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "html:reports/WEB/index.html",
                "json:reports/WEB/cucumber.json",
                "cap.utilities.ChecklistResultUpdater:provider"
        })

public class ReRunnerClass extends AbstractTestNGCucumberTests {
    @BeforeClass
    public void Rerun() {
        System.setProperty("app", "Happy_Path_Provider_Web");
        System.setProperty("execution_type", "browser");
        System.setProperty("runner", "ProviderWebCukes");
        System.setProperty("browser_name", "chrome");
        System.setProperty("env", "QA");

    }
}
