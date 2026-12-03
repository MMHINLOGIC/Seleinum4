package Happy_Path_Provider_Web.cukes;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/resources/Happy_Path_Provider_Web/Diagnostic.feature"},
        glue = {"Happy_Path_Provider_Web", "Happy_Path_Patient_Web_and_MR"},
        tags = "@DIAGNOSTIC",
        monochrome = true,
        plugin = {
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "html:reports/WEB/diagnostic.html",
                "json:reports/WEB/diagnostic.json",
                "rerun:target/diagnostic-failed.txt"
        })
public class DiagnosticCukes extends AbstractTestNGCucumberTests {
}
