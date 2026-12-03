package Happy_Path_Provider_Web.cukes;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/resources/Happy_Path_Provider_Web/Payment_Report.feature"},
        glue = {"Happy_Path_Provider_Web", "Happy_Path_Patient_Web_and_MR"},
        tags = "@PAYMENT_REPORT",
        monochrome = true,
        plugin = {
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "html:reports/WEB/payment-report.html",
                "json:reports/WEB/payment-report.json",
                "rerun:target/payment-report-failed.txt"
        })
public class PaymentReportCukes extends AbstractTestNGCucumberTests {
}
