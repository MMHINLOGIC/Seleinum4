package Happy_Path_Provider_Web.cukes;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/resources/Happy_Path_Provider_Web/Login_Page.feature"},
        glue = {"Happy_Path_Provider_Web"},
        tags = "@LOGIN_PAGE",
        monochrome = true,
        plugin = {
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "html:reports/WEB/login-page.html",
                "json:reports/WEB/login-page.json",
                "rerun:target/login-page-failed.txt"
        })
public class LoginPageCukes extends AbstractTestNGCucumberTests {
}
