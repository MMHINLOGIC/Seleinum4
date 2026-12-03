package Happy_Path_Provider_Web.cukes;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/resources/Happy_Path_Provider_Web/Notice_Board.feature"},
        glue = {"Happy_Path_Provider_Web", "Happy_Path_Patient_Web_and_MR"},
        tags = "@NOTICE_BOARD",
        monochrome = true,
        plugin = {
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "html:reports/WEB/notice-board.html",
                "json:reports/WEB/notice-board.json",
                "rerun:target/notice-board-failed.txt"
        })
public class NoticeBoardCukes extends AbstractTestNGCucumberTests {
}
