package Happy_Path_Provider_Web.cukes;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/resources/Happy_Path_Provider_Web/Self_Registration.feature"},
        glue = {"Happy_Path_Provider_Web", "Happy_Path_Patient_Web_and_MR"},
        tags = "@SELF_REGISTRATION",
        monochrome = true,
        plugin = {
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "html:reports/WEB/self-registration.html",
                "json:reports/WEB/self-registration.json",
                "rerun:target/self-registration-failed.txt"
        })
public class SelfRegistrationCukes extends AbstractTestNGCucumberTests {
}
