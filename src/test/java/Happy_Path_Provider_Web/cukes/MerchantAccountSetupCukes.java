package Happy_Path_Provider_Web.cukes;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/resources/Happy_Path_Provider_Web/Merchant_Account_Setup.feature"},
        glue = {"Happy_Path_Provider_Web", "Happy_Path_Patient_Web_and_MR"},
        tags = "@MERCHANT_ACCOUNT_SETUP",
        monochrome = true,
        plugin = {
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "html:reports/WEB/merchant-account-setup.html",
                "json:reports/WEB/merchant-account-setup.json",
                "rerun:target/merchant-account-setup-failed.txt"
        })
public class MerchantAccountSetupCukes extends AbstractTestNGCucumberTests {
}
