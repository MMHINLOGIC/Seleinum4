package Happy_Path_Provider_Web.cukes;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/resources/Happy_Path_Provider_Web/SEHR_Audit_Group.feature"},
        glue = {"Happy_Path_Provider_Web", "Happy_Path_Patient_Web_and_MR"},
        tags = "@SEHR_AUDIT_GROUP",
        monochrome = true,
        plugin = {
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "html:reports/WEB/sehr-audit.html",
                "json:reports/WEB/sehr-audit.json",
                "rerun:target/sehr-audit-failed.txt"
        })
public class SehrAuditCukes extends AbstractTestNGCucumberTests {
}
