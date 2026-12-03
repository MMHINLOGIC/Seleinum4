package Happy_Path_Provider_Web.cukes;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/resources/Happy_Path_Provider_Web/Provider_Footer.feature"},
        glue = {"Happy_Path_Provider_Web", "Happy_Path_Patient_Web_and_MR"},
        tags = "@PROVIDER_FOOTER",
        monochrome = true,
        plugin = {
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "html:reports/WEB/provider-footer.html",
                "json:reports/WEB/provider-footer.json",
                "rerun:target/provider-footer-failed.txt"
        })
public class ProviderFooterCukes extends AbstractTestNGCucumberTests {
}
