package Happy_Path_Provider_Web.cukes;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/resources/Happy_Path_Provider_Web/MMH_Report_Admin.feature"},
        glue = {"Happy_Path_Provider_Web", "Happy_Path_Patient_Web_and_MR"},
        tags = "@MMH_REPORT_ADMIN",
        monochrome = true,
        plugin = {
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "html:reports/WEB/report-admin.html",
                "json:reports/WEB/report-admin.json",
                "rerun:target/report-admin-failed.txt"
        })
public class ReportAdminCukes extends AbstractTestNGCucumberTests {
}
