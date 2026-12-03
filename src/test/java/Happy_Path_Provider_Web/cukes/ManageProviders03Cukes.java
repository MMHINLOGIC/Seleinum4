package Happy_Path_Provider_Web.cukes;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

// pra03 batch (PP-PRA-03.01 / PP-PRA-03.02): provider-type scenarios appended to
// Manage_Providers.feature. Selects only the batch scenarios via @MANAGE_PROVIDERS_03.
// The patient glue package is required because the provider/patient login and the
// patient Repeat Prescription (RRP) integration bindings live in
// Happy_Path_Patient_Web_and_MR.stepDefinitions.WebSteps (mirrors ProviderWebCukes
// and PracticeDirectoryCukes).
@CucumberOptions(
        features = {"src/test/resources/Happy_Path_Provider_Web/Manage_Providers.feature"},
        glue = {"Happy_Path_Provider_Web", "Happy_Path_Patient_Web_and_MR"},
        tags = "@MANAGE_PROVIDERS_03",
        monochrome = true,
        plugin = {
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "html:reports/WEB/manage-providers-03.html",
                "json:reports/WEB/manage-providers-03.json",
                "rerun:target/manage-providers-03-failed.txt"
        })
public class ManageProviders03Cukes extends AbstractTestNGCucumberTests {
}
