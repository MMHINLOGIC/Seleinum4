package Happy_Path_Provider_Web.cukes;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/resources/Happy_Path_Provider_Web/Alternative_Providers.feature"},
        glue = {"Happy_Path_Provider_Web", "Happy_Path_Patient_Web_and_MR"},
        tags = "@ALTERNATIVE_PROVIDERS_09",
        monochrome = true,
        plugin = {
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "html:reports/WEB/alternative-providers-09.html",
                "json:reports/WEB/alternative-providers-09.json",
                "rerun:target/alternative-providers-09-failed.txt"
        })
public class AlternativeProviders09Cukes extends AbstractTestNGCucumberTests {
}
