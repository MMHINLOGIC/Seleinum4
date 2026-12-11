package Happy_Path_Patient_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import java.util.List;

/**
 * My Health Documents: Filter by All / Health facility docs / My docs / Inactive docs, then More Info > Download
 * (HP-DOC-01.01 to 01.04). The filter drop-down and More Info icon are the ones of the Sanity MyHealthDocumentsPage.
 * The download passes when a file is saved to config/Downloads or the document opens in a new tab.
 *
 * NOT VERIFIED LIVE: the Download control inside More Info is located by visible text.
 */
public class Health_Documents extends BasePage {

    public Health_Documents(WebDriver driver) {
        super(driver);
    }

    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";
    protected String elmntHealthDocumentsHeading = "//h1[contains(text(),'Health Documents')]";
    protected String drpFilterBy = "//mat-select[@formcontrolname='documentMode']";
    protected String elmntFilterOption = "//mat-option//span[contains(normalize-space(),'<<REPLACEMENT>>')]";
    protected String elmntSelectedFilter = "//mat-select[@formcontrolname='documentMode']//span[contains(normalize-space(),'<<REPLACEMENT>>')]";
    protected String elmntDocumentRows = "//table//tbody//tr[td]";
    protected String elmntMoreInfoIcon = "(//table//tbody//tr[td]//i[contains(@class,'alerts icon')])[1]";
    protected String btnDownload = "//*[self::button or self::a or self::span or self::i][contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'download') or contains(@class,'download')]";

    protected String strDownloadFolder = System.getProperty("user.dir") + File.separator + "config" + File.separator + "Downloads";

    /** Selects the Filter by option (e.g. All, Health facility docs, My docs, Inactive docs) and returns true when documents are listed. */
    public boolean filterDocuments(String strFilter) {
        waitForElement(By.xpath(elmntHealthDocumentsHeading), 60);
        jsClick(waitForElementClickable(By.xpath(drpFilterBy)));
        waitForSeconds(1);
        jsClick(waitForElement(By.xpath(elmntFilterOption.replace("<<REPLACEMENT>>", strFilter)), 30));
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForSeconds(2);
        boolean blSelected = waitForElementToAppear(driver, By.xpath(elmntSelectedFilter.replace("<<REPLACEMENT>>", strFilter)), 30);
        int inRows = driver.findElements(By.xpath(elmntDocumentRows)).size();
        System.out.println(">>> Health Documents filter :: " + strFilter + " selected=" + blSelected + " rows=" + inRows);
        return blSelected && inRows > 0;
    }

    /** Opens More Info on the first listed document and downloads it; true when a file is saved or opens in a new tab. */
    public boolean downloadFirstDocument() {
        deleteDownloadedFiles();
        WebElement moreInfo = waitForElement(By.xpath(elmntMoreInfoIcon), 30);
        jsScrollIntoView(moreInfo);
        jsClick(moreInfo);
        waitForSeconds(3);
        int inWindowsBefore = driver.getWindowHandles().size();
        List<WebElement> lstDownload = driver.findElements(By.xpath(btnDownload));
        WebElement download = null;
        for (WebElement element : lstDownload) {
            if (element.isDisplayed()) {
                download = element;
                break;
            }
        }
        if (download == null) {
            System.out.println(">>> No Download control in More Info");
            return false;
        }
        jsClick(download);
        boolean blOpened;
        try {
            blOpened = new WebDriverWait(driver, Duration.ofSeconds(60)).until(d -> {
                File[] files = new File(strDownloadFolder).listFiles((dir, name) -> !name.endsWith(".crdownload") && !name.endsWith(".tmp"));
                return (files != null && files.length > 0) || d.getWindowHandles().size() > inWindowsBefore;
            });
        } catch (Exception e) {
            blOpened = false;
        }
        System.out.println(">>> Document downloaded or opened = " + blOpened);
        deleteDownloadedFiles();
        return blOpened;
    }

    private void deleteDownloadedFiles() {
        File[] files = new File(strDownloadFolder).listFiles();
        if (files != null) {
            for (File file : files) {
                file.delete();
            }
        }
    }
}
