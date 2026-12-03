package Happy_Path_Provider_Web.cukes;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/resources/Happy_Path_Provider_Web/Connected_Services.feature"},
        glue = {"Happy_Path_Provider_Web", "Happy_Path_Patient_Web_and_MR"},
        tags = "@CONNECTED_SERVICES",
        monochrome = true,
        plugin = {
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "html:reports/WEB/connected-services.html",
                "json:reports/WEB/connected-services.json",
                "rerun:target/connected-services-failed.txt"
        })
public class ConnectedServicesCukes extends AbstractTestNGCucumberTests {
}
