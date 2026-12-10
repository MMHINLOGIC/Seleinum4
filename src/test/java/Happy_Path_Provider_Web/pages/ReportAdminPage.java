package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import java.util.List;

/**
 * Page object for the provider "MMH Report Admin &amp; Access Permission" module
 * (Reporting stage, checklist parent PP-RPT-04).
 *
 * Owns:
 * PP-RPT-04.01 "Grant report access role" (Patient Portal Reports ->
 *   Access Permission -> Report Access Role -> email -> Add; expected
 *   "Role added to the user", then the granted provider sees the MMH Usage
 *   Reports menu),
 * PP-RPT-04.02 "Authorise user for a report" (Access Permission -> select
 *   report -> select user -> add; expected "User sees only authorised
 *   reports; others hidden"), and
 * PP-RPT-04.03-.14 per-report generation (Report Admin -> select report ->
 *   move user -> select DHB/PHO where required; MMH Usage Reports -> open
 *   report; Download Excel; download PDF; expected "Summary grid, username
 *   and time zone shown; Excel and PDF download").
 *
 * LIVE BOUNDARY: grantReportAccessRole, authoriseUserForReport and
 * selectReportAndMoveUser are live access-permission mutations - they change
 * who can access which report. They are authored only and must be executed
 * exclusively with an approved helpdesk/report-admin scope against
 * automation-owned provider/user fixtures, never a production account.
 *
 * LOCATOR NOTE: no live DOM session was available during authoring. All
 * locators follow the verified Angular Material conventions of the sibling
 * provider pages (PaymentReportPage, SehrAuditPage, PracticeDirectoryPage):
 * side-menu items via {@code //span[contains(text(),'...')]}, page headers via
 * {@code //h1[contains(text(),'...')]}, dropdowns via
 * {@code //mat-select[@formcontrolname='...']} with options picked via
 * double-quoted {@code //span[contains(text(),"...")]}, inputs via
 * {@code //input[@formcontrolname='...']}, exact-text action buttons via
 * {@code //span[normalize-space(text())='...']}, grid rows via
 * {@code //table//tbody//tr | //mat-table//mat-row}, the download-success
 * indicator via {@code //p[contains(text(),'File downloaded successfully')]}
 * and {@code //mat-progress-spinner[@role='progressbar']} spinner waits. They
 * are convention-based and remain execution-pending until certified against
 * the live DOM.
 */
public class ReportAdminPage extends BasePage {

    public ReportAdminPage(WebDriver driver) {
        super(driver);
    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    // ----- Patient Portal Reports side-menu navigation. Angular Material
    // conventions; unverified. -----
    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Patient Portal Reports')]")
    protected WebElement elmntPatientPortalReportsMenu;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Access Permission')]")
    protected WebElement elmntAccessPermissionMenu;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Access Permission')]")
    protected WebElement txtAccessPermissionHeader;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Report Admin')]")
    protected WebElement elmntReportAdminMenu;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Report Admin')]")
    protected WebElement txtReportAdminHeader;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'MMH Usage Reports')]")
    protected WebElement elmntMmhUsageReportsMenu;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'MMH Usage Reports')]")
    protected WebElement txtMmhUsageReportsHeader;

    // Double-quoted replacement keeps values containing an apostrophe valid.
    protected String elmntSelectOption = new StringBuilder()
            .append("//span[contains(text(),\"")
            .append("<<REPLACEMENT>>")
            .append("\")]").toString();

    // ------------------------------------------------------------------
    // PP-RPT-04.01 - Grant report access role (Access Permission ->
    // Report Access Role -> email -> Add).
    //
    // LIVE BOUNDARY: this is a live access-permission mutation. The caller
    // must supply an automation-owned provider email; never target a
    // production account.
    // ------------------------------------------------------------------

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Report Access Role')]")
    protected WebElement elmntReportAccessRoleSection;

    // Email input. Same Angular Material convention as the Add Staff form of
    // PracticeDirectoryPage; unverified on the Access Permission page.
    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='email']")
    protected WebElement elmntAccessRoleEmail;

    /** Exact-text 'Add' action of the Report Access Role form. */
    @FindBy(how = How.XPATH, using = "//span[normalize-space(text())='Add']")
    protected WebElement elmntAccessRoleAddButton;

    /** Checklist row 428 expected result: 'Role added to the user'. */
    @FindBy(how = How.XPATH, using = "//p[contains(text(),'Role added to the user')]")
    protected WebElement txtRoleAddedToUser;

    /**
     * Opens Patient Portal Reports -> Access Permission and verifies the page
     * header (checklist row 428 step 1).
     */
    public boolean navigateToAccessPermission() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntPatientPortalReportsMenu);
            waitForElement(elmntPatientPortalReportsMenu);
            jsClick(elmntPatientPortalReportsMenu);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAccessPermissionMenu);
            jsClick(elmntAccessPermissionMenu);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtAccessPermissionHeader);
            blResult = verifyElement(txtAccessPermissionHeader);
        } catch (Exception e) {
            System.out.println("Failed to navigate to Access Permission >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Opens the Report Access Role section, enters the automation-owned
     * provider email and clicks Add (checklist row 428 step 1).
     * LIVE access-permission mutation.
     */
    public boolean grantReportAccessRole(String strEmail) {
        boolean blResult = false;
        try {
            if (!isNotBlank(strEmail)) {
                throw new IllegalArgumentException(
                        "Missing automation-owned provider email; refusing to grant the report access role");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntReportAccessRoleSection);
            waitForElement(elmntReportAccessRoleSection);
            jsClick(elmntReportAccessRoleSection);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAccessRoleEmail);
            enterValue(elmntAccessRoleEmail, strEmail.trim());
            takeScreenshot(driver);
            jsScrollIntoView(elmntAccessRoleAddButton);
            waitForElementClickable(elmntAccessRoleAddButton);
            jsClick(elmntAccessRoleAddButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to grant the report access role >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Verifies the checklist row 428 expected result: the success message
     * 'Role added to the user' is displayed.
     */
    public boolean verifyRoleAddedToUser() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtRoleAddedToUser);
            blResult = verifyElement(txtRoleAddedToUser);
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the role added message >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // PP-RPT-04.02 - Authorise user for a report (Access Permission ->
    // select report -> select user -> add).
    //
    // LIVE BOUNDARY: this is a live access-permission mutation. The caller
    // must supply an automation-owned user email; never target a production
    // account.
    // ------------------------------------------------------------------

    // Report and user dropdowns of the Access Permission page. Angular
    // Material conventions; unverified.
    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='report']")
    protected WebElement elmntAccessReportSelect;

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='user']")
    protected WebElement elmntAccessUserSelect;

    /** Exact-text 'Add' action of the report access form. */
    @FindBy(how = How.XPATH, using = "//span[normalize-space(text())='Add']")
    protected WebElement elmntAccessAddButton;

    /** Report row in the authorised reports grid (covers td and span variants). */
    protected String strAuthorisedReportRow = new StringBuilder()
            .append("//td[contains(normalize-space(),'")
            .append("<<REPORT>>")
            .append("')] | //span[contains(normalize-space(),'")
            .append("<<REPORT>>")
            .append("')]").toString();

    /**
     * Selects the report and the user on the Access Permission page and
     * clicks Add (checklist row 429 step 1: "select report -> select user ->
     * add"). LIVE access-permission mutation.
     */
    public boolean authoriseUserForReport(String strReport, String strUserEmail) {
        boolean blResult = false;
        try {
            if (!isNotBlank(strReport) || !isNotBlank(strUserEmail)) {
                throw new IllegalArgumentException(
                        "Report and automation-owned user email are both required; refusing to authorise report access");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = selectAccessFilter(elmntAccessReportSelect, strReport);
            blResult = blResult && selectAccessFilter(elmntAccessUserSelect, strUserEmail);
            takeScreenshot(driver);
            jsScrollIntoView(elmntAccessAddButton);
            waitForElementClickable(elmntAccessAddButton);
            jsClick(elmntAccessAddButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = blResult && verifyElement(txtAccessPermissionHeader);
        } catch (Exception e) {
            System.out.println("Failed to authorise the user for the report >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Verifies the report appears in the authorised list of the Access
     * Permission page after the add (supporting evidence for checklist row
     * 429 step 1; the decisive expected result is asserted after the user
     * logs back in).
     */
    public boolean verifyReportAuthorisedForUser(String strReport) {
        boolean blResult = false;
        try {
            if (!isNotBlank(strReport)) {
                throw new IllegalArgumentException("Missing report value for verification");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement reportRow = waitForElementFewSeconds(By.xpath(
                    strAuthorisedReportRow.replace("<<REPORT>>", strReport.trim())));
            waitForElement(reportRow);
            blResult = verifyElement(reportRow);
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the report is authorised for the user >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // PP-RPT-04.03-.14 - Report Admin per-report generation (Report Admin ->
    // select report -> move user -> select DHB/PHO where required).
    //
    // LIVE BOUNDARY: selectReportAndMoveUser is a live access mutation. The
    // caller must supply an automation-owned user email; never target a
    // production account.
    // ------------------------------------------------------------------

    // Report dropdown of the Report Admin page. Angular Material convention;
    // unverified.
    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='report']")
    protected WebElement elmntAdminReportSelect;

    /** User row in the Report Admin user list (covers td and span variants). */
    protected String strAdminUserRow = new StringBuilder()
            .append("//td[contains(normalize-space(),'")
            .append("<<USER>>")
            .append("')] | //span[contains(normalize-space(),'")
            .append("<<USER>>")
            .append("')]").toString();

    /** Exact-text 'Move' action that moves the selected user onto the report. */
    @FindBy(how = How.XPATH, using = "//span[normalize-space(text())='Move']")
    protected WebElement elmntMoveUserButton;

    // DHB / PHO scope dropdowns shown for reports that require them
    // ("select DHB/PHO where required"). Angular Material conventions;
    // unverified.
    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='dhb']")
    protected WebElement elmntAdminDhbSelect;

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='pho']")
    protected WebElement elmntAdminPhoSelect;

    /**
     * Opens Patient Portal Reports -> Report Admin and verifies the page
     * header (checklist rows 430-441 step 1).
     */
    public boolean navigateToReportAdmin() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntPatientPortalReportsMenu);
            waitForElement(elmntPatientPortalReportsMenu);
            jsClick(elmntPatientPortalReportsMenu);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntReportAdminMenu);
            jsClick(elmntReportAdminMenu);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtReportAdminHeader);
            blResult = verifyElement(txtReportAdminHeader);
        } catch (Exception e) {
            System.out.println("Failed to navigate to Report Admin >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Selects the report in Report Admin, selects the automation-owned user,
     * moves the user onto the report and selects the DHB / PHO scope where
     * required (checklist rows 430-441 step 1: "select report -> move user ->
     * select DHB/PHO where required"). Blank DHB / PHO values are skipped for
     * reports that require no scope. LIVE access mutation.
     */
    public boolean selectReportAndMoveUser(String strReport, String strUserEmail,
                                           String strDhb, String strPho) {
        boolean blResult = false;
        try {
            if (!isNotBlank(strReport) || !isNotBlank(strUserEmail)) {
                throw new IllegalArgumentException(
                        "Report and automation-owned user email are both required; refusing to move the user onto the report");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = selectAccessFilter(elmntAdminReportSelect, strReport);
            WebElement userRow = waitForElement(By.xpath(
                    strAdminUserRow.replace("<<USER>>", strUserEmail.trim())));
            jsScrollIntoView(userRow);
            waitForElementClickable(userRow);
            jsClick(userRow);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntMoveUserButton);
            waitForElementClickable(elmntMoveUserButton);
            jsClick(elmntMoveUserButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // "select DHB/PHO where required": blank values are skipped.
            blResult = blResult && selectAccessFilter(elmntAdminDhbSelect, strDhb);
            blResult = blResult && selectAccessFilter(elmntAdminPhoSelect, strPho);
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to select the report and move the user in Report Admin >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // MMH Usage Reports (open report, verify availability, downloads).
    // ------------------------------------------------------------------

    /** Report entry inside MMH Usage Reports (covers span and link variants). */
    protected String strUsageReportEntry = new StringBuilder()
            .append("//span[contains(normalize-space(),'")
            .append("<<REPORT>>")
            .append("')] | //a[contains(normalize-space(),'")
            .append("<<REPORT>>")
            .append("')]").toString();

    /** Header of the opened report page (contains the report name). */
    protected String strReportPageHeader = new StringBuilder()
            .append("//h1[contains(text(),'")
            .append("<<REPORT>>")
            .append("')]").toString();

    // Summary grid rows (covers both table and mat-table variants).
    protected String elmntSummaryGridRow = "//table//tbody//tr | //mat-table//mat-row";

    // Download controls. The checklist rows say "Download Excel; download
    // PDF"; the download-success indicator mirrors the suite export
    // convention (MyHealthRecordsPage / PaymentReportPage); unverified on
    // the MMH usage report pages.
    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Download Excel')]")
    protected WebElement elmntDownloadExcel;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Download PDF')]")
    protected WebElement elmntDownloadPdf;

    @FindBy(how = How.XPATH, using = "//p[contains(text(),'File downloaded successfully')]")
    protected WebElement txtFileDownloadedSuccessfully;

    // Time-zone indicator of the opened report (checklist rows 430-441
    // expected result: "Summary grid, username and time zone shown").
    // Covers the common label casings; unverified.
    protected String elmntTimeZoneLabel =
            "//*[contains(text(),'Time Zone')] | //*[contains(text(),'Time zone')]";

    /**
     * Opens Patient Portal Reports -> MMH Usage Reports and verifies the
     * page header.
     */
    public boolean navigateToMmhUsageReports() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntPatientPortalReportsMenu);
            waitForElement(elmntPatientPortalReportsMenu);
            jsClick(elmntPatientPortalReportsMenu);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntMmhUsageReportsMenu);
            jsClick(elmntMmhUsageReportsMenu);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtMmhUsageReportsHeader);
            blResult = verifyElement(txtMmhUsageReportsHeader);
        } catch (Exception e) {
            System.out.println("Failed to navigate to MMH Usage Reports >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Verifies the MMH Usage Reports menu entry is shown to the logged-in
     * user (checklist row 428 expected result: "MMH Usage Report menu
     * shown" after the granted provider logs in).
     */
    public boolean verifyMmhUsageReportsMenuShown() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntMmhUsageReportsMenu);
            blResult = verifyElement(elmntMmhUsageReportsMenu);
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the MMH Usage Reports menu >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Verifies the report entry is available in MMH Usage Reports for the
     * logged-in user (checklist row 429 expected result: "User sees only
     * authorised reports").
     */
    public boolean verifyReportAvailableInUsageReports(String strReport) {
        boolean blResult = false;
        try {
            if (!isNotBlank(strReport)) {
                throw new IllegalArgumentException("Missing report value for verification");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement reportEntry = waitForElementFewSeconds(By.xpath(
                    strUsageReportEntry.replace("<<REPORT>>", strReport.trim())));
            waitForElement(reportEntry);
            blResult = verifyElement(reportEntry);
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the report is available in MMH Usage Reports >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Verifies a report that was never authorised is hidden from MMH Usage
     * Reports (checklist row 429 expected result: "others hidden"). The
     * MMH Usage Reports page must already be open.
     */
    public boolean verifyReportNotAvailableInUsageReports(String strReport) {
        boolean blResult = false;
        try {
            if (!isNotBlank(strReport)) {
                throw new IllegalArgumentException("Missing report value for verification");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = notVerifyElement(By.xpath(
                    strUsageReportEntry.replace("<<REPORT>>", strReport.trim())));
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the unauthorised report is hidden >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Opens the report entry in MMH Usage Reports and verifies the report
     * page is shown (checklist row 429 step 2 "open report"; rows 430-441
     * step 2). The MMH Usage Reports page must already be open.
     */
    public boolean openReportInUsageReports(String strReport) {
        boolean blResult = false;
        try {
            if (!isNotBlank(strReport)) {
                throw new IllegalArgumentException("Missing report value; refusing to open the report");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement reportEntry = waitForElement(By.xpath(
                    strUsageReportEntry.replace("<<REPORT>>", strReport.trim())));
            jsScrollIntoView(reportEntry);
            waitForElementClickable(reportEntry);
            jsClick(reportEntry);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement reportHeader = waitForElement(By.xpath(
                    strReportPageHeader.replace("<<REPORT>>", strReport.trim())));
            blResult = verifyElement(reportHeader);
        } catch (Exception e) {
            System.out.println("Failed to open the report in MMH Usage Reports >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Verifies the checklist rows 430-441 expected result "Summary grid,
     * username and time zone shown": the opened report displays at least
     * one summary grid row, the given username is shown on the page, and
     * the time-zone indicator is displayed.
     */
    public boolean verifyReportSummaryGridShown(String strReport, String strUserName) {
        boolean blResult = false;
        try {
            if (!isNotBlank(strUserName)) {
                throw new IllegalArgumentException("Missing username value for verification");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            List<WebElement> lstGridRows = numberOfElementsToBeMoreThan(By.xpath(elmntSummaryGridRow), 0);
            WebElement timeZoneLabel = waitForElement(By.xpath(elmntTimeZoneLabel));
            blResult = lstGridRows != null && !lstGridRows.isEmpty()
                    && verifyElement(timeZoneLabel)
                    && verifyText(strUserName.trim())
                    && verifyElement(By.xpath(strReportPageHeader.replace("<<REPORT>>", strReport == null ? "" : strReport.trim())));
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the report summary grid >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Clicks Download Excel and verifies the download-success indicator
     * (checklist rows 430-441 step 3: "Download Excel"). No file-content
     * assertion is fabricated.
     */
    public boolean downloadReportAsExcel() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntDownloadExcel);
            waitForElementClickable(elmntDownloadExcel);
            jsClick(elmntDownloadExcel);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtFileDownloadedSuccessfully);
            blResult = verifyElement(txtFileDownloadedSuccessfully);
        } catch (Exception e) {
            System.out.println("Failed to download the report as Excel >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Clicks Download PDF and verifies the download-success indicator
     * (checklist rows 430-441 step 3: "download PDF"). No file-content
     * assertion is fabricated.
     */
    public boolean downloadReportAsPdf() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntDownloadPdf);
            waitForElementClickable(elmntDownloadPdf);
            jsClick(elmntDownloadPdf);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtFileDownloadedSuccessfully);
            blResult = verifyElement(txtFileDownloadedSuccessfully);
        } catch (Exception e) {
            System.out.println("Failed to download the report as PDF >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Selects a mat-select filter, picking the option with the given text.
     * Blank values ("select DHB/PHO where required" - not every report needs
     * a scope) are skipped safely, mirroring PaymentReportPage.selectFilter.
     */
    protected boolean selectAccessFilter(WebElement elmntSelect, String strValue) {
        boolean blResult = false;
        try {
            if (!isNotBlank(strValue)) {
                System.out.println("Report admin filter value is blank; filter left unchanged >>> :: ");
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
            System.out.println("Failed to select the report admin filter >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    protected boolean isNotBlank(String strValue) {
        return strValue != null && !strValue.trim().isEmpty();
    }
}
