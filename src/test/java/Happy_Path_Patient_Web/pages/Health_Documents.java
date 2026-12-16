package Happy_Path_Patient_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * My Health Documents: Filter by All / Health facility docs / My docs / Inactive docs, then the records check
 * (HP-DOC-01.01 to 01.04). The filter drop-down is the one of the Sanity MyHealthDocumentsPage.
 *
 * LIVE-OBSERVED (16 Dec 2026, UAT 9.4.0):
 *  - Filter by options are "All", "Health Facility Documents", "My Documents", "Inactive Documents"; the feature uses
 *    "Health facility docs" / "My docs" / "Inactive docs", so "docs" is matched as "documents" (case-insensitive).
 *  - There is no Download control (More Info only shows details + CLOSE). User decision: the download step only
 *    verifies that document records are displayed.
 * User decision (16 Dec 2026): Health Documents is report-only - nothing is deleted and nothing fails.
 * (17 Dec 2026: moved here from HealthDocumentsFix at the user's request.)
 */
public class Health_Documents extends BasePage {

    public Health_Documents(WebDriver driver) {
        super(driver);
    }

    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String OPTIONS = "//mat-option | //*[@role='option']";
    private static final String NO_RECORDS = "//*[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'no records available')][not(*)]";

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";
    protected String elmntHealthDocumentsHeading = "//h1[contains(text(),'Health Documents')]";
    protected String drpFilterBy = "//mat-select[@formcontrolname='documentMode']";
    protected String elmntFilterOption = "//mat-option//span[contains(normalize-space(),'<<REPLACEMENT>>')]";
    protected String elmntSelectedFilter = "//mat-select[@formcontrolname='documentMode']//span[contains(normalize-space(),'<<REPLACEMENT>>')]";
    protected String elmntDocumentRows = "//table//tbody//tr[td]";
    protected String elmntMoreInfoIcon = "(//table//tbody//tr[td]//i[contains(@class,'alerts icon')])[1]";
    protected String btnDownload = "//*[self::button or self::a or self::span or self::i][contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'download') or contains(@class,'download')]";

    protected String strDownloadFolder = System.getProperty("user.dir") + File.separator + "config" + File.separator + "Downloads";

    /* "Health facility docs" -> "health facility documents". */
    private static String norm(String strText) {
        return strText == null ? "" : strText.trim().replaceAll("\\s+", " ").toLowerCase(Locale.ROOT)
                .replaceAll("\\bdocs\\b", "documents");
    }

    /** Selects the Filter by option (e.g. All, Health facility docs, My docs, Inactive docs) and reports the rows (never fails). */
    public boolean filterDocuments(String strFilter) {
        try {
            return selectFilterAndReport(strFilter);
        } catch (Exception e) {
            System.out.println(">>> [DOC] MESSAGE (not failed) :: filter '" + strFilter + "' could not be applied :: " + e.getMessage());
            return true;
        }
    }

    /** User decision: no Download control exists, so this reports whether document records are displayed (never fails). */
    public boolean downloadFirstDocument() {
        try {
            return reportRecordsDisplayed();
        } catch (Exception e) {
            System.out.println(">>> [DOC] MESSAGE (not failed) :: No Records (records could not be read :: " + e.getMessage() + ")");
            return true;
        }
    }

    private boolean selectFilterAndReport(String strFilter) {
        waitForElement(By.xpath(elmntHealthDocumentsHeading), 60);
        String strWanted = norm(strFilter);
        WebElement option = null;
        List<String> lstSeen = new ArrayList<>();
        for (int i = 0; i < 3 && option == null; i++) {
            jsClick(waitForElementClickable(By.xpath(drpFilterBy)));
            waitForSeconds(1);
            lstSeen.clear();
            WebElement contains = null;
            for (WebElement opt : visible(By.xpath(OPTIONS))) {
                String strText = norm(opt.getText());
                lstSeen.add(opt.getText().trim().replaceAll("\\s+", " "));
                if (strText.equals(strWanted)) {
                    option = opt;
                } else if (contains == null && !strText.isEmpty() && strText.contains(strWanted)) {
                    contains = opt;
                }
            }
            if (option == null) {
                option = contains;
            }
            if (option == null) {
                driver.switchTo().activeElement().sendKeys(Keys.ESCAPE);
                waitForSeconds(1);
            }
        }
        System.out.println(">>> [DOC] Filter options shown :: " + lstSeen + " | wanted '" + strFilter + "'");
        if (option == null) {
            System.out.println(">>> [DOC] MESSAGE (not failed) :: filter option '" + strFilter + "' not found in the drop-down");
            driver.switchTo().activeElement().sendKeys(Keys.ESCAPE);
            return true;
        }
        String strChosen = option.getText().trim().replaceAll("\\s+", " ");
        jsClick(option);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForSeconds(3);
        List<WebElement> lstSelect = visible(By.xpath(drpFilterBy));
        String strSelected = lstSelect.isEmpty() ? "" : lstSelect.get(0).getText().trim().replaceAll("\\s+", " ");
        boolean blSelected = norm(strSelected).equals(norm(strChosen));
        int inRows = visible(By.xpath(elmntDocumentRows)).size();
        System.out.println(">>> [DOC] Health Documents filter :: '" + strChosen + "' selected='" + strSelected + "' (" + blSelected
                + ") rows=" + inRows);
        // User decision (16 Dec 2026): never fail here; the records check reports what is shown.
        return true;
    }

    private boolean reportRecordsDisplayed() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        int inRows = visible(By.xpath(elmntDocumentRows)).size();
        boolean blNoRecords = !visible(By.xpath(NO_RECORDS)).isEmpty();
        List<WebElement> lstSummary = visible(By.xpath("//*[contains(normalize-space(text()),'Records of')]"));
        String strSummary = lstSummary.isEmpty() ? "" : lstSummary.get(0).getText().trim();
        String strFirst = "";
        if (inRows > 0) {
            strFirst = visible(By.xpath(elmntDocumentRows)).get(0).getText().replaceAll("\\s+", " ").trim();
        }
        boolean blDisplayed = inRows > 0 && !blNoRecords;
        System.out.println(">>> [DOC] Health Documents records displayed = " + blDisplayed + " :: rows on page = " + inRows
                + (strSummary.isEmpty() ? "" : " (" + strSummary + ")") + (blNoRecords ? " - 'No records available' shown" : "")
                + (strFirst.isEmpty() ? "" : " | first row: " + strFirst));
        if (!blDisplayed) {
            System.out.println(">>> [DOC] MESSAGE (not failed) :: No Records");
        }
        // User decision (16 Dec 2026): report only, never fail; nothing is deleted.
        return true;
    }

    private List<WebElement> visible(By by) {
        List<WebElement> lstVisible = new ArrayList<>();
        for (WebElement element : driver.findElements(by)) {
            try {
                if (element.isDisplayed()) {
                    lstVisible.add(element);
                }
            } catch (Exception ignored) {
                // stale element: skip
            }
        }
        return lstVisible;
    }
}
