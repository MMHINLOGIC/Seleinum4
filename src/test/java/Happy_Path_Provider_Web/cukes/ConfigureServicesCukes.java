package Happy_Path_Provider_Web.cukes;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/resources/Happy_Path_Provider_Web/Configure_Services.feature"},
        glue = {"Happy_Path_Provider_Web", "Happy_Path_Patient_Web_and_MR"},
        tags = "@CONFIGURE_SERVICES",
        monochrome = true,
        plugin = {
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "html:reports/WEB/configure-services.html",
                "json:reports/WEB/configure-services.json",
                "rerun:target/configure-services-failed.txt"
        })
public class ConfigureServicesCukes extends AbstractTestNGCucumberTests {
}
