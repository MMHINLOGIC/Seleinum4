package Happy_Path_Patient_Web.cukes;

import cap.utilities.TestDataUtil;
import com.aventstack.extentreports.service.ExtentService;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.AfterClass;


import static Happy_Path_Patient_Web.pages.HomePage.*;

@CucumberOptions(features = {"src/test/resources/Happy_Path_Patient_Web"},
        monochrome = true,
        tags = "@New_Happy_Path",
        glue = {"Happy_Path_Patient_Web","Happy_Path_Provider_Web"},
        plugin = {
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "html:reports/WEB/index.html",
                "json:reports/WEB/cucumber.json",
                "rerun:target/failedrerun.txt",
                "cap.utilities.ChecklistResultUpdater:patient"
        })
//clean test -Dapp=Happy_Path_Patient_Web -Dexecution_type=browser -Drunner=NewWebCukes -Dbrowser_name=chrome -Denv=UAT "-DargLine=-Dextent.reporter.spark.out=reports/Extent-Report/WebApp-QAResults.html -Dsysteminfo.AppName=Demo-QA"


public class NewWebCukes extends AbstractTestNGCucumberTests {

    @AfterClass
    public void teardown() {
        ExtentService.getInstance().setSystemInfo("Application Name", "V2 Feature Development");
        ExtentService.getInstance().setSystemInfo("Application URL", TestDataUtil.getValue("&URL&"));
        ExtentService.getInstance().setSystemInfo("Execution Build", strAppVersion);
        ExtentService.getInstance().setSystemInfo("Operating System", System.getProperty("os.name"));
        ExtentService.getInstance().setSystemInfo("Execution Browser", strBrowserName);
        ExtentService.getInstance().setSystemInfo("Browser Version", strBrowserVersion);
        ExtentService.getInstance().setSystemInfo("Execution Machine", strSystemName);
        ExtentService.getInstance().setSystemInfo("Automation QA", System.getProperty("user.name"));
    }
}




//clean test -Dapp=Happy_Path_Patient_Web -Dexecution_type=browser -Drunner=NewWebCukes -Dbrowser_name=chrome -Denv=UAT "-DargLine=-Dextent.reporter.spark.out=reports/Extent-Report/WebApp-QAResults.html -Dsysteminfo.AppName=Demo-QA"
