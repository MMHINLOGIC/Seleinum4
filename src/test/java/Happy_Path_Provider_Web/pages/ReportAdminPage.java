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

    // ===================== MMH usage reports (LIVE 24-Dec-2026, UAT 9.3.7) =====================
    // Side menu "Ministry Reports" (a[routerlink='/pages/mmh-usage-report']) opens the page
    // h1 "Manage My Health usage reports": EXPORT EXCEL / EXPORT PDF buttons, "Select Report"
    // with one entry per report the user is authorised for, "Username: <name> , dd/MM/yyyy hh:mm AM"
    // and the summary grids. The router link ignores a JS click - a real (Actions) click is needed.
    protected String elmntMinistryReportsMenu = "//a[normalize-space(.)='Ministry Reports' or @routerlink='/pages/mmh-usage-report']";
    protected String txtUsageReportsHeader = "//h1[normalize-space(.)='Manage My Health usage reports']";
    protected String elmntUsageReportOption = "//*[self::label or self::span or self::mat-option or self::a or self::li][translate(normalize-space(.),'\u2013\u2014','--')='<<REPORT>>']";
    protected String elmntExportButton = "//button[translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='<<EXPORT>>']";

    private org.openqa.selenium.JavascriptExecutor jsx() {
        return (org.openqa.selenium.JavascriptExecutor) driver;
    }

    private void pauseMs(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    private WebElement firstShown(By by) {
        for (WebElement element : driver.findElements(by)) {
            try { if (element.isDisplayed()) { return element; } } catch (Exception stale) { /* re-rendered */ }
        }
        return null;
    }

    private void realClick(WebElement element) {
        jsx().executeScript("arguments[0].scrollIntoView({block:'center'});", element);
        pauseMs(300);
        try {
            new org.openqa.selenium.interactions.Actions(driver).moveToElement(element).click().perform();
        } catch (Exception intercepted) {
            element.click();
        }
    }

    /** Side menu "Ministry Reports" -> "Manage My Health usage reports" page. */
    public boolean navigateToMmhUsageReports() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // 24-Dec (user): exports must save straight to the download folder - no Save As dialog
            registerDirectDownloadBeforeAppLoads();
            if (firstShown(By.xpath(txtUsageReportsHeader)) == null) {
                WebElement menu = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(30))
                        .until(d -> firstShown(By.xpath(elmntMinistryReportsMenu)));
                realClick(menu);
            }
            WebElement header = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(40))
                    .until(d -> firstShown(By.xpath(txtUsageReportsHeader)));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = header != null;
            System.out.println("Ministry Reports opened >>> :: " + driver.getCurrentUrl());
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to open Ministry Reports (MMH usage reports) >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** The Ministry Reports side-menu entry is shown to the logged-in user. */
    public boolean verifyMmhUsageReportsMenuShown() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(30))
                    .until(d -> firstShown(By.xpath(elmntMinistryReportsMenu))) != null;
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the Ministry Reports menu >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** The report is listed under Select Report (the usage reports page must be open). */
    public boolean verifyReportAvailableInUsageReports(String strReport) {
        boolean blResult = false;
        try {
            if (!isNotBlank(strReport)) {
                throw new IllegalArgumentException("Missing report value for verification");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = firstShown(By.xpath(elmntUsageReportOption.replace("<<REPORT>>", strReport.trim()))) != null;
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the report is available in MMH Usage Reports >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** The report is not listed under Select Report (the usage reports page must be open). */
    public boolean verifyReportNotAvailableInUsageReports(String strReport) {
        boolean blResult = false;
        try {
            if (!isNotBlank(strReport)) {
                throw new IllegalArgumentException("Missing report value for verification");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = firstShown(By.xpath(elmntUsageReportOption.replace("<<REPORT>>", strReport.trim()))) == null;
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the unauthorised report is hidden >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Selects the report under "Select Report" (a listed option, or a dropdown option) and waits for
     * the summary grids to reload.
     */
    public boolean openReportInUsageReports(String strReport) {
        boolean blResult = false;
        try {
            if (!isNotBlank(strReport)) {
                throw new IllegalArgumentException("Missing report value; refusing to open the report");
            }
            String report = strReport.trim();
            if (firstShown(By.xpath(txtUsageReportsHeader)) == null && !navigateToMmhUsageReports()) {
                return false;
            }
            By option = By.xpath(elmntUsageReportOption.replace("<<REPORT>>", report));
            WebElement entry = firstShown(option);
            if (entry == null) {
                // dropdown style: open the "Select Report" control and pick the option
                WebElement select = firstShown(By.xpath("//mat-form-field[.//mat-label[normalize-space(.)='Select Report']]//*[self::mat-select or self::input]"));
                if (select != null) {
                    realClick(select);
                    pauseMs(1000);
                    entry = firstShown(option);
                }
            }
            if (entry == null) {
                System.out.println("Report is not listed under Select Report >>> :: " + report);
                takeScreenshot(driver);
                return false;
            }
            realClick(entry);
            pauseMs(1500);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            pauseMs(2500);
            // a radio / option entry must now be the selected one
            Object selected = jsx().executeScript(
                    "var t=arguments[0];var els=Array.from(document.querySelectorAll('label,span,mat-option,a,li')).filter(e=>e.innerText&&e.innerText.trim()==t);"
                            + "for(var e of els){var r=e.closest('mat-radio-button,mat-option,mat-list-option,li,.mat-mdc-radio-button');"
                            + "var i=(r||e.parentElement).querySelector('input');if(i&&i.checked)return 'checked';"
                            + "if(r&&/(radio-checked|selected|active)/.test(r.className))return 'selected';}"
                            + "var v=document.querySelector('mat-select .mat-mdc-select-value');if(v&&v.innerText.trim()==t)return 'dropdown';return 'unknown';", report);
            System.out.println("Report selected >>> :: " + report + " (" + selected + ")");
            blResult = !"unknown".equals(String.valueOf(selected)) || firstShown(By.xpath("//table//th")) != null;
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to open the report in MMH Usage Reports >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * The opened report shows its summary grid (header row and at least one data row) and the
     * "Username: <name> , <dd/MM/yyyy hh:mm AM/PM>" line. strUserName is informational: the page shows
     * the display name of the logged-in user, not the login email.
     */
    public boolean verifyReportSummaryGridShown(String strReport, String strUserName) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(40))
                    .until(d -> firstShown(By.xpath("//table//th")) != null);
            String text = String.valueOf(jsx().executeScript(
                    "var m=document.querySelector('mat-sidenav-content')||document.body;return m.innerText.replace(/\\s+/g,' ');"));
            java.util.regex.Matcher user = java.util.regex.Pattern
                    .compile("Username:\\s*([^,]+?)\\s*,\\s*(\\d{2}/\\d{2}/\\d{4}\\s+\\d{1,2}:\\d{2}\\s*[AP]M)").matcher(text);
            int dataRows = 0;
            for (WebElement row : driver.findElements(By.xpath("//table//tbody//tr[td]"))) {
                try { if (row.isDisplayed() && !row.getText().trim().isEmpty()) { dataRows++; } } catch (Exception stale) { }
            }
            boolean blUser = user.find();
            System.out.println("Report summary >>> :: " + strReport + " | username/date shown=" + blUser
                    + (blUser ? " ('" + user.group(1).trim() + "', " + user.group(2) + ")" : "") + " | data rows=" + dataRows);
            blResult = blUser && dataRows > 0;
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the report summary grid >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * 24-Dec (user): the EXPORT buttons save through the File System Access API (window.showSaveFilePicker), which
     * always opens the native "Save As" dialog - download.prompt_for_download=false does not apply to it. Replace
     * showSaveFilePicker on the page with a stand-in that collects what the app writes and saves it as a normal
     * download, so the file goes straight to the download folder (config/downloads) with the app's own file name.
     */
    private static final String DIRECT_DOWNLOAD_SHIM =
            "window.showSaveFilePicker = async function(opts){"
                    + " opts = opts || {}; var name = opts.suggestedName || 'download';"
                    + " if (!/\\.[A-Za-z0-9]{2,5}$/.test(name) && opts.types && opts.types[0] && opts.types[0].accept) {"
                    + "   var acc = opts.types[0].accept; var exts = acc[Object.keys(acc)[0]]; var ext = Array.isArray(exts) ? exts[0] : exts;"
                    + "   if (ext) { name = name + (ext.charAt(0) == '.' ? ext : '.' + ext); } }"
                    + " var parts = [];"
                    + " return { kind: 'file', name: name,"
                    + "   createWritable: async function(){ return {"
                    + "     write: async function(d){ parts.push(d && d.type == 'write' && d.data !== undefined ? d.data : d); },"
                    + "     close: async function(){ var blob = new Blob(parts); var a = document.createElement('a');"
                    + "       a.href = URL.createObjectURL(blob); a.download = name; document.body.appendChild(a); a.click();"
                    + "       setTimeout(function(){ URL.revokeObjectURL(a.href); a.remove(); }, 5000); } }; } };"
                    + "};"
                    + "window.__mmhDirectDownload = true;";

    /** Session id of the browser the shim was registered in (registered once per browser session). */
    private static String strShimSession = "";

    /**
     * The app's save library keeps its own reference to showSaveFilePicker from page load, so the shim is
     * registered through CDP (Page.addScriptToEvaluateOnNewDocument) to run before the app scripts, and the
     * page is reloaded once so the app picks it up. Returns true when it reloaded the page.
     */
    private boolean registerDirectDownloadBeforeAppLoads() {
        try {
            String session = String.valueOf(((org.openqa.selenium.remote.RemoteWebDriver) driver).getSessionId());
            if (session.equals(strShimSession)) {
                return false;
            }
            java.util.Map<String, Object> params = new java.util.HashMap<String, Object>();
            params.put("source", DIRECT_DOWNLOAD_SHIM);
            ((org.openqa.selenium.chromium.ChromiumDriver) driver).executeCdpCommand("Page.addScriptToEvaluateOnNewDocument", params);
            // Chrome still held the export download for its own "Save As" prompt (GUID .tmp left in the folder):
            // Browser.setDownloadBehavior=allow saves every download straight to the folder without prompting.
            java.util.Map<String, Object> download = new java.util.HashMap<String, Object>();
            download.put("behavior", "allow");
            download.put("downloadPath", downloadFolder().getAbsolutePath());
            download.put("eventsEnabled", true);
            ((org.openqa.selenium.chromium.ChromiumDriver) driver).executeCdpCommand("Browser.setDownloadBehavior", download);
            strShimSession = session;
            driver.navigate().refresh();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            pauseMs(4000);
            System.out.println("Direct download (no Save As dialog) registered >>> :: " + jsx().executeScript("return !!window.__mmhDirectDownload;"));
            return true;
        } catch (Exception e) {
            System.out.println("Could not register the direct download script >>> :: " + e.getMessage());
            return false;
        }
    }

    /** Re-applies the shim on the current page (in case the page was opened without it). */
    private void installDirectDownload() {
        jsx().executeScript(DIRECT_DOWNLOAD_SHIM);
    }

    /** Download folder used by the Chrome profile (DriverUtil: user.dir/config/downloads). */
    private java.io.File downloadFolder() {
        return new java.io.File(System.getProperty("user.dir") + java.io.File.separator + cap.helpers.Constants.DOWNLOAD_PATH);
    }

    /**
     * Clicks EXPORT EXCEL / EXPORT PDF and waits (up to 90 s) for a new, complete, non-empty file with
     * one of the given extensions in the download folder.
     */
    private boolean exportAndVerifyDownload(String strButton, String... extensions) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            java.io.File folder = downloadFolder();
            folder.mkdirs();
            long startedAt = System.currentTimeMillis() - 2000;
            WebElement button = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(20))
                    .until(d -> firstShown(By.xpath(elmntExportButton.replace("<<EXPORT>>", strButton))));
            installDirectDownload();
            // record how the page delivers the file (window.open / anchor click / print) to explain a missing file
            jsx().executeScript("window.__dl=[];var oo=window.open;window.open=function(u){window.__dl.push('open:'+String(u).slice(0,80));return oo.apply(this,arguments);};"
                    + "var oc=HTMLAnchorElement.prototype.click;HTMLAnchorElement.prototype.click=function(){window.__dl.push('anchor:'+this.download+'|'+String(this.href).slice(0,60));return oc.apply(this,arguments);};"
                    + "var op=window.print;window.print=function(){window.__dl.push('print');};"
                    + "var ou=URL.createObjectURL;URL.createObjectURL=function(b){window.__dl.push('blob:'+(b&&b.type)+'|'+(b&&b.size));return ou.apply(this,arguments);};"
                    + "var od=EventTarget.prototype.dispatchEvent;EventTarget.prototype.dispatchEvent=function(e){if(this instanceof HTMLAnchorElement){window.__dl.push('dispatch:'+e.type+'|'+this.download+'|'+String(this.href).slice(0,40));}return od.apply(this,arguments);};"
                    + "var of=window.fetch;window.fetch=function(u){window.__dl.push('fetch:'+String(u&&u.url||u).slice(0,100));return of.apply(this,arguments);};"
                    + "var ox=XMLHttpRequest.prototype.open;XMLHttpRequest.prototype.open=function(m,u){var x=this;window.__dl.push('xhr:'+m+' '+String(u).slice(0,100));x.addEventListener('loadend',function(){window.__dl.push('xhrDone:'+x.status+'|'+String(u).slice(-40));});return ox.apply(this,arguments);};"
                    + "window.addEventListener('error',function(e){window.__dl.push('err:'+String(e.message).slice(0,150));});"
                    + "window.addEventListener('unhandledrejection',function(e){window.__dl.push('rej:'+String(e.reason&&(e.reason.message||e.reason)).slice(0,150));});"
                    + "var ce=console.error;console.error=function(){try{window.__dl.push('console:'+Array.prototype.map.call(arguments,function(a){return String(a&&a.message||a);}).join(' ').slice(0,200));}catch(x){}return ce.apply(this,arguments);};");
            int inHandles = driver.getWindowHandles().size();
            if (strButton.contains("PDF")) {
                // 24-Dec (user): normal (Selenium) click on EXPORT PDF - a manual click downloads the PDF -
                // then wait 5 seconds
                // the success toast of EXPORT EXCEL sits over EXPORT PDF (bottom of the page) and takes the click:
                // wait for it to go, close it if it stays
                waitForToastToClose();
                jsx().executeScript("arguments[0].scrollIntoView({block:'center'});", button);
                pauseMs(500);
                try {
                    button.click();
                } catch (org.openqa.selenium.ElementClickInterceptedException covered) {
                    System.out.println("EXPORT PDF covered, closing the toast and clicking again >>> :: " + covered.getMessage().split("\n")[0]);
                    waitForToastToClose();
                    button.click();
                }
                pauseMs(5000);
            } else {
                realClick(button);
            }
            System.out.println(strButton + " clicked >>> :: waiting for the file in " + folder.getAbsolutePath());
            java.io.File found = null;
            int inWait = java.util.Arrays.asList(extensions).contains(".pdf") ? 40 : 90;
            for (int i = 0; i < inWait && found == null; i++) {
                pauseMs(1000);
                java.io.File[] files = folder.listFiles();
                if (files == null) { continue; }
                for (java.io.File file : files) {
                    String name = file.getName().toLowerCase();
                    if (name.endsWith(".tmp") || name.endsWith(".crdownload") || file.isDirectory()
                            || file.lastModified() < startedAt || file.length() == 0) {
                        continue;
                    }
                    // The app may name the file without an extension: identify it by extension or content
                    // (a PDF starts with %PDF; anything else complete and non-empty is the Excel export).
                    boolean blPdf = isPdf(file);
                    boolean wantPdf = java.util.Arrays.asList(extensions).contains(".pdf");
                    boolean typeOk = false;
                    for (String ext : extensions) { typeOk |= name.endsWith(ext); }
                    if (!typeOk && !name.matches(".*\\.[a-z0-9]{2,5}$")) {
                        typeOk = wantPdf == blPdf;
                    }
                    if (typeOk) {
                        found = file;
                        break;
                    }
                }
            }
            if (found != null) {
                pauseMs(1000);
                System.out.println("Report downloaded successfully >>> :: " + found.getName() + " (" + found.length() + " bytes)");
                blResult = true;
            } else {
                System.out.println("No " + String.join("/", extensions) + " file was downloaded within " + inWait + " s >>> :: " + strButton
                        + " | page actions=" + jsx().executeScript("return JSON.stringify(window.__dl||[]);")
                        + " | tabs before/after=" + inHandles + "/" + driver.getWindowHandles().size()
                        + " | button disabled=" + button.getAttribute("disabled")
                        + " | PROBE=" + jsx().executeScript("var b=arguments[0];var r=b.getBoundingClientRect();var t=document.elementFromPoint(r.left+r.width/2,r.top+r.height/2);"
                                + "return 'btn='+b.outerHTML.slice(0,300)+' || parent='+b.parentElement.outerHTML.slice(0,600)+' || atPoint='+(t?t.outerHTML.slice(0,150):'none')"
                                + "+' || pdfTags='+document.querySelectorAll('kendo-grid-pdf,kendo-pdf-export,[kendopdfexport]').length"
                                + "+' || grids='+document.querySelectorAll('kendo-grid,table').length+' || ifr='+document.querySelectorAll('iframe').length;", button)
                        + " | toasts=" + jsx().executeScript("return Array.from(document.querySelectorAll('.toast,.toast-message,simple-snack-bar,.mat-snack-bar-container,.mat-mdc-snack-bar-container,.cdk-overlay-pane')).map(function(t){return t.innerText.trim().slice(0,120);}).filter(function(t){return t;}).join(' || ');"));
            }
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to export the report >>> :: " + strButton);
            e.printStackTrace();
        }
        return blResult;
    }

    /** Waits up to 15 s for the app toast to disappear; then clicks its close (x) or hides it so it no longer covers buttons. */
    private void waitForToastToClose() {
        String visibleToasts = "return Array.from(document.querySelectorAll('div.toast')).filter(function(t){var r=t.getBoundingClientRect();"
                + "return r.width>0&&r.height>0&&getComputedStyle(t).visibility!='hidden';}).length;";
        for (int i = 0; i < 30; i++) {
            if (((Number) jsx().executeScript(visibleToasts)).intValue() == 0) {
                System.out.println("No toast over the page >>> :: ready to click EXPORT PDF");
                return;
            }
            pauseMs(500);
        }
        jsx().executeScript("document.querySelectorAll('div.toast').forEach(function(t){"
                + "var x=t.querySelector('button,.close,[class*=close],i[class*=close]'); if(x){x.click();} t.style.display='none';});");
        pauseMs(500);
        System.out.println("Toast still shown after 15 s - closed it >>> :: ready to click EXPORT PDF");
    }

    private static boolean isPdf(java.io.File file) {
        try (java.io.InputStream in = new java.io.FileInputStream(file)) {
            byte[] head = new byte[4];
            return in.read(head) == 4 && head[0] == '%' && head[1] == 'P' && head[2] == 'D' && head[3] == 'F';
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * 24-Dec (user): after the report downloads, clean up the Downloads folder (config/downloads):
     * deletes every file in it (sub-folders are left alone). Returns true when the folder is empty of files.
     */
    public boolean cleanUpDownloadsFolder() {
        java.io.File folder = downloadFolder();
        java.io.File[] files = folder.listFiles();
        int inDeleted = 0;
        if (files != null) {
            for (java.io.File file : files) {
                if (file.isFile() && file.delete()) {
                    inDeleted++;
                }
            }
        }
        java.io.File[] left = folder.listFiles(java.io.File::isFile);
        boolean blResult = left == null || left.length == 0;
        System.out.println("Downloads folder cleaned up >>> :: " + inDeleted + " file(s) deleted from " + folder.getAbsolutePath()
                + (blResult ? "" : " | still there: " + left.length));
        return blResult;
    }

    /** EXPORT EXCEL: a new .xlsx/.xls/.csv file must be downloaded. */
    public boolean downloadReportAsExcel() {
        return exportAndVerifyDownload("EXPORT EXCEL", ".xlsx", ".xls", ".csv");
    }

    /** EXPORT PDF: a new .pdf file must be downloaded. */
    public boolean downloadReportAsPdf() {
        return exportAndVerifyDownload("EXPORT PDF", ".pdf");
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
