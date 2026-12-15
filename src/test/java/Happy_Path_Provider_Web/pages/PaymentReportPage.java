package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import java.util.List;

/**
 * Page object for the provider "Payment Report" module (Reporting menu).
 *
 * Owns PP-PAY-03.01 "Search payments" (health centre, location, status,
 * date range and free text -> Search -> payment details grid shown) and
 * PP-PAY-03.02 "Export PDF and Excel" (Export to PDF / Export to Excel ->
 * files download with grid data).
 *
 * LOCATOR NOTE: no live DOM session was available during authoring. All
 * locators follow the verified Angular Material conventions already used by
 * the existing provider pages: side-menu items via
 * {@code //span[contains(text(),'...')]}, page header via
 * {@code //h1[contains(text(),'...')]}, dropdowns via
 * {@code //mat-select[@formcontrolname='...']}, form inputs via
 * {@code //input[@formcontrolname='...']}, the export/download controls via the
 * {@code //span[contains(text(),'Export to PDF')]} and
 * {@code //p[contains(text(),'File downloaded successfully')]} pattern of the
 * patient-side {@code MyHealthRecordsPage}, and the
 * {@code //mat-progress-spinner[@role='progressbar']} spinner waits. They are
 * convention-based and remain execution-pending until certified against the
 * live DOM.
 */
public class PaymentReportPage extends BasePage {

    public PaymentReportPage(WebDriver driver) {
        super(driver);
    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Reporting')]")
    protected WebElement elmntReporting;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Payment Report')]")
    protected WebElement elmntPaymentReport;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Payment Report')]")
    protected WebElement elmntPaymentReportHeader;

    // Search filters. Angular Material conventions; unverified.
    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='healthCenter']")
    protected WebElement elmntHealthCentreSelect;

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='location']")
    protected WebElement elmntLocationSelect;

    // LIVE-CERTIFIED (diag-payment-report.html): the status filter control is
    // formcontrolname='paymentStatus' (not 'status').
    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='paymentStatus']")
    protected WebElement elmntStatusSelect;

    // Double-quoted replacement keeps values containing an apostrophe valid.
    protected String elmntSelectOption = new StringBuilder()
            .append("//span[contains(text(),\"")
            .append("<<REPLACEMENT>>")
            .append("\")]").toString();

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='fromDate']")
    protected WebElement elmntFromDate;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='toDate']")
    protected WebElement elmntToDate;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='searchText']")
    protected WebElement elmntSearchText;

    // LIVE-CERTIFIED: the filter's Search action is a mat-button with a
    // desktop-view class variant (a mobile-view twin also exists).
    @FindBy(how = How.XPATH, using = "//button[contains(@class,'desktop-view')][contains(normalize-space(.),'Search')]")
    protected WebElement elmntSearchButton;

    // Payment details grid rows (covers both table and mat-table variants).
    protected String elmntGridRow = "//table//tbody//tr | //mat-table//mat-row";

    // Export controls. LIVE-CERTIFIED (target/diag-payment-report.html): the
    // buttons are labeled "Export To PDF" / "Export To Excel" (capital To),
    // rendered as <button> text; the download-success indicator convention
    // ("File downloaded successfully") remains to be certified live.
    @FindBy(how = How.XPATH, using = "//button[contains(normalize-space(.),'Export To PDF')]")
    protected WebElement elmntExportToPDF;

    @FindBy(how = How.XPATH, using = "//button[contains(normalize-space(.),'Export To Excel')]")
    protected WebElement elmntExportToExcel;

    @FindBy(how = How.XPATH, using = "//p[contains(text(),'File downloaded successfully')]")
    protected WebElement txtFileDownloadedSuccessfully;

    /**
     * Opens Reporting -> Payment Report and verifies the page header.
     */
    public boolean navigateToPaymentReport() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntReporting);
            waitForElement(elmntReporting);
            // Reporting is a toggle: when it is already expanded (e.g. from the previous
            // scenario) clicking it again collapses the menu and hides 'Payment Report'.
            boolean blSubMenuVisible = false;
            for (WebElement elmntItem : driver.findElements(By.xpath("//span[contains(text(),'Payment Report')]"))) {
                if (elmntItem.isDisplayed()) {
                    blSubMenuVisible = true;
                }
            }
            if (!blSubMenuVisible) {
                jsClick(elmntReporting);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
            } else {
                System.out.println("Reporting menu already expanded >>> :: ");
            }
            try {
                waitForElement(elmntPaymentReport);
            } catch (Exception eMenu) {
                System.out.println("Payment Report not visible, toggling Reporting again >>> :: ");
                jsClick(elmntReporting);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                waitForElement(elmntPaymentReport);
            }
            jsClick(elmntPaymentReport);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntPaymentReportHeader);
            blResult = verifyElement(elmntPaymentReportHeader);
        } catch (Exception e) {
            System.out.println("Failed to navigate to Payment Report >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Applies the Payment Report search filters and clicks Search. Blank
     * date/text values (data pending environment verification) are skipped so
     * only the health centre, location and status act as filters.
     */
    public boolean searchPayments(String strHealthCentre, String strLocation, String strStatus,
                                  String strFromDate, String strToDate, String strSearchText) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = selectFilter(elmntHealthCentreSelect, strHealthCentre);
            blResult = blResult && selectFilter(elmntLocationSelect, strLocation);
            blResult = blResult && selectFilter(elmntStatusSelect, strStatus);
            if (isNotBlank(strFromDate)) {
                enterValue(elmntFromDate, strFromDate.trim());
            }
            if (isNotBlank(strToDate)) {
                enterValue(elmntToDate, strToDate.trim());
            }
            if (isNotBlank(strSearchText)) {
                enterValue(elmntSearchText, strSearchText.trim());
            }
            takeScreenshot(driver);
            jsScrollIntoView(elmntSearchButton);
            waitForElementClickable(elmntSearchButton);
            jsClick(elmntSearchButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = blResult && verifyElement(elmntPaymentReportHeader);
        } catch (Exception e) {
            System.out.println("Failed to search payments in Payment Report >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Verifies the payment details grid is shown with at least one result row.
     */
    public boolean verifyPaymentDetailsGridDisplayed() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntPaymentReportHeader);
            List<WebElement> lstGridRows = numberOfElementsToBeMoreThan(By.xpath(elmntGridRow), 0);
            blResult = lstGridRows != null && !lstGridRows.isEmpty()
                    && verifyElement(elmntPaymentReportHeader);
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the payment details grid >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Clicks Export to PDF and verifies the download-success indicator.
     */
    public boolean exportPaymentReportToPDF() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntExportToPDF);
            waitForElementClickable(elmntExportToPDF);
            jsClick(elmntExportToPDF);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtFileDownloadedSuccessfully);
            blResult = verifyElement(txtFileDownloadedSuccessfully);
        } catch (Exception e) {
            System.out.println("Failed to export the Payment Report to PDF >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Clicks Export to Excel and verifies the download-success indicator.
     */
    public boolean exportPaymentReportToExcel() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntExportToExcel);
            waitForElementClickable(elmntExportToExcel);
            jsClick(elmntExportToExcel);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtFileDownloadedSuccessfully);
            blResult = verifyElement(txtFileDownloadedSuccessfully);
        } catch (Exception e) {
            System.out.println("Failed to export the Payment Report to Excel >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    protected boolean selectFilter(WebElement elmntSelect, String strValue) {
        boolean blResult = false;
        try {
            if (!isNotBlank(strValue)) {
                System.out.println("Payment Report filter value is blank; filter left unchanged >>> :: ");
                return true;
            }
            jsScrollIntoView(elmntSelect);
            waitForElement(elmntSelect);
            jsClick(elmntSelect);
            WebElement elmntOption = waitForElement(By.xpath(elmntSelectOption
                    .replace("<<REPLACEMENT>>", strValue.trim())));
            jsClick(elmntOption);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to select Payment Report filter >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    protected boolean isNotBlank(String strValue) {
        return strValue != null && !strValue.trim().isEmpty();
    }
}
