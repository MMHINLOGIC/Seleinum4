package Daily_Health_Check.cukes;


import cap.utilities.TestDataUtil;
import com.aventstack.extentreports.service.ExtentService;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.AfterClass;

import java.util.Arrays;
import java.util.List;

import static Daily_Health_Check.pages.ProdHomePage.*;

@CucumberOptions(features = {"src/test/resources/Daily_Health_Check"},
        monochrome = true,
        tags = "@Jenkins",
        glue = {"Daily_Health_Check","Happy_Path_Patient_Web_and_MR"},
        plugin = {
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "html:reports/WEB/index.html",
                "json:reports/WEB/cucumber.json"

        })


public class ProdWebCukes extends AbstractTestNGCucumberTests {

    @AfterClass
    public void teardown() {
        ExtentService.getInstance().setSystemInfo("Application Name", "Manage My Health");
//        ExtentService.getInstance().setSystemInfo("Application URL", TestDataUtil.getValue("&URL&"));

        String url1 = TestDataUtil.getValue("&URL&");
        String url2 = TestDataUtil.getValue("&V1_PORTAL_URL&");
        String url3 = TestDataUtil.getValue("&HEALTH_MARKET_URL&");
        String url4 = TestDataUtil.getValue("&SEEK_MY_HEALTH_URL&");
        String url5 = TestDataUtil.getValue("&BEATING_THE_BLUES_URL&");
        String url6 = TestDataUtil.getValue("&EASY_BOOKING_URL&");

        // Option 1: Add them as individual keys (recommended for readability)
        ExtentService.getInstance().setSystemInfo("V2 URL", url1);
        ExtentService.getInstance().setSystemInfo("V1_PORTAL_URL", url2);
        ExtentService.getInstance().setSystemInfo("HEALTH_MARKET_URL", url3);
        ExtentService.getInstance().setSystemInfo("SEEK_MY_HEALTH_URL", url4);
        ExtentService.getInstance().setSystemInfo("BEATING_THE_BLUES_URL", url5);
        ExtentService.getInstance().setSystemInfo("EASY_BOOKING_URL", url6);

        // Option 2 (Optional): Combine all into one entry if you prefer
        String combinedUrls = String.join(" | ", url1, url2, url3, url4, url5);
//        ExtentService.getInstance().setSystemInfo("Application URL", combinedUrls);



        ExtentService.getInstance().setSystemInfo("Execution Build", strAppVersion);
        ExtentService.getInstance().setSystemInfo("Operating System", System.getProperty("os.name"));
        ExtentService.getInstance().setSystemInfo("Execution Browser", strBrowserName);
        ExtentService.getInstance().setSystemInfo("Browser Version", strBrowserVersion);
        ExtentService.getInstance().setSystemInfo("Execution Machine", strSystemName);
        ExtentService.getInstance().setSystemInfo("Automation QA", System.getProperty("user.name"));

    }
}


//java -DJENKINS_HOME=C:\JenkinsHome -Duser.timezone=Pacific/Auckland -jar jenkins.war

//    clean test -Dapp=Daily_Health_Check -Dexecution_type=browser -Drunner=ProdWebCukes -Dbrowser_name=chrome -Denv=PROD "-DargLine=-Dextent.reporter.spark.out=reports/Extent-Report/Web-QAResults.html -Dsysteminfo.AppName=Demo-QA"

