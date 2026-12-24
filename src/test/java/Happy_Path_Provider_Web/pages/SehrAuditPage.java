package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import java.util.List;

/**
 * Page object for the provider "SEHR – Access Audit & Group" module.
 *
 * Owns PP-SEH-03.01 "Search access audit" (SEHR -> Access Audit -> group,
 * patient name/NHI, dates -> Search; Clear resets filters), PP-SEH-03.02
 * "Export access audit" (Access Audit -> Export to Excel), PP-SEH-03.03
 * "Add practice to SEHR group" (Manage SEHR Group -> search practices ->
 * 'No' link -> Yes), PP-SEH-03.04 "Add staff member to SEHR group"
 * (Practice -> Clinical/Non-clinical -> Create Staff -> email -> Add -> Yes)
 * and PP-SEH-03.05 "View SEHR Group Settings" (SEHR Group settings ->
 * open care setting).
 *
 * LIVE BOUNDARY: the add-practice and add-staff flows (03.03 / 03.04) are
 * live SEHR group membership mutations. They are authored only and must be
 * executed exclusively with an approved SEHR-admin scope against
 * automation-owned practice/staff fixtures, never a production practice or
 * a real staff record.
 *
 * LOCATOR NOTE: no live DOM session was available during authoring. All
 * locators follow the verified Angular Material conventions of the sibling
 * provider pages (PracticeDirectoryPage, PaymentReportPage,
 * OnlinePaymentSettingsPage): side-menu items via
 * {@code //span[contains(text(),'...')]}, page headers via
 * {@code //h1[contains(text(),'...')]}, dropdowns via
 * {@code //mat-select[@formcontrolname='...']}, inputs via
 * {@code //input[@formcontrolname='...']}, the export download-success
 * indicator via {@code //p[contains(text(),'File downloaded successfully')]}
 * (MyHealthRecordsPage / PaymentReportPage pattern), and
 * {@code //mat-progress-spinner[@role='progressbar']} spinner waits. They
 * are convention-based and remain execution-pending until certified against
 * the live DOM.
 */
public class SehrAuditPage extends BasePage {

    public SehrAuditPage(WebDriver driver) {
        super(driver);
    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    // ----- SEHR side-menu navigation. Angular Material conventions; unverified. -----

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'SEHR')]")
    protected WebElement elmntSehrMenu;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Access Audit')]")
    protected WebElement elmntAccessAuditMenu;

    @FindBy(how = How.XPATH, using = "//h1[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'access audit')]")
    protected WebElement txtAccessAuditHeader;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Manage SEHR Group')]")
    protected WebElement elmntManageSehrGroupMenu;

    @FindBy(how = How.XPATH, using = "//h1[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'manage sehr group')]")
    protected WebElement txtManageSehrGroupHeader;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Group Settings')]")
    protected WebElement elmntGroupSettingsMenu;

    @FindBy(how = How.XPATH, using = "//h1[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'group settings')]")
    protected WebElement txtGroupSettingsHeader;

    // ------------------------------------------------------------------
    // PP-SEH-03.01 / PP-SEH-03.02 - Access Audit (search, clear, export).
    // ------------------------------------------------------------------

    // Search filters. Angular Material conventions; unverified.
    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='centralSEHR' or @name='centralSEHR' or @formcontrolname='group']")
    protected WebElement elmntAuditGroupSelect;

    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='NHI' or @name='NHI' or @formcontrolname='patientNameOrNHI'])[1]")
    protected WebElement elmntAuditPatient;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='fromDate' or @name='fromDate']")
    protected WebElement elmntAuditFromDate;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='toDate' or @name='toDate']")
    protected WebElement elmntAuditToDate;

    // Double-quoted replacement keeps values containing an apostrophe valid.
    protected String elmntSelectOption = new StringBuilder()
            .append("//span[contains(text(),\"")
            .append("<<REPLACEMENT>>")
            .append("\")]").toString();

    @FindBy(how = How.XPATH, using = "//button[translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='SEARCH']")
    protected WebElement elmntAuditSearchButton;

    @FindBy(how = How.XPATH, using = "//button[translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='CLEAR']")
    protected WebElement elmntAuditClearButton;

    // Audit records grid rows (covers both table and mat-table variants).
    protected String elmntAuditGridRow = "//table//tbody//tr | //mat-table//mat-row";

    // Export control and download-success indicator. Convention mirrors
    // PaymentReportPage / MyHealthRecordsPage ("Export to Excel" +
    // "File downloaded successfully"); unverified on the provider SEHR pages.
    @FindBy(how = How.XPATH, using = "//button[translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='EXPORT TO EXCEL']")
    protected WebElement elmntAuditExportToExcel;

    @FindBy(how = How.XPATH, using = "//p[contains(text(),'File downloaded successfully')]")
    protected WebElement txtFileDownloadedSuccessfully;

    /**
     * Opens SEHR -> Access Audit and verifies the page header.
     */
    public boolean navigateToSehrAccessAudit() {
        return openSehrSubMenu("Access Audit");
    }

    // 24-Dec (user): click the SEHR option in the left menu first, then the sub-option (e.g. "Access Audit")
    // appears under it. A JS click does not fire the Angular routerLink, so real (mouse) clicks are used.
    private static final String SEHR_MENU_XPATH =
            "//*[self::a or self::span or self::div or self::li][normalize-space(.)='SEHR' or normalize-space(text())='SEHR']";

    private static final String LOWER = "translate(normalize-space(<<X>>),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')";

    // case-insensitive: UAT shows "Access audit" (lower-case a)
    private String sehrSubMenuXpath(String subMenu) {
        String low = subMenu.toLowerCase();
        return "//*[self::a or self::span][" + LOWER.replace("<<X>>", ".") + "=\"" + low + "\" or "
                + LOWER.replace("<<X>>", "text()") + "=\"" + low + "\"]";
    }

    private String sehrHeaderXpath(String subMenu) {
        return "//*[self::h1 or self::h2 or self::h3][contains(" + LOWER.replace("<<X>>", ".") + ",\"" + subMenu.toLowerCase() + "\")]";
    }

    /** Visible left-menu texts (logged so the SEHR sub-option names can be checked). */
    private Object visibleMenuTexts() {
        return ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "return Array.from(document.querySelectorAll('mat-sidenav a, mat-sidenav span, nav a, .sidebar a, [class*=menu] a, [class*=menu] span')).filter(function(e){return e.offsetParent;})"
                + ".map(function(e){return e.innerText.trim();}).filter(function(t,i,a){return t && t.length<40 && t.indexOf('\\n')<0 && a.indexOf(t)==i;}).join(' | ');");
    }

    private void pauseSehr(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException ie) { Thread.currentThread().interrupt(); }
    }

    private WebElement firstShownSehr(String xpath) {
        for (WebElement element : driver.findElements(By.xpath(xpath))) {
            try { if (element.isDisplayed()) { return element; } } catch (Exception stale) { /* re-rendered */ }
        }
        return null;
    }

    private void realClickSehr(WebElement element) {
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
        try { Thread.sleep(300); } catch (InterruptedException ie) { Thread.currentThread().interrupt(); }
        try {
            new org.openqa.selenium.interactions.Actions(driver).moveToElement(element).click().perform();
        } catch (Exception intercepted) {
            element.click();
        }
    }

    /** Opens SEHR (left menu) -> sub-option and waits for the page header; logs the menu when something is missing. */
    private boolean openSehrSubMenu(String subMenu) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            org.openqa.selenium.support.ui.WebDriverWait wait =
                    new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(20));
            if (firstShownSehr(sehrHeaderXpath(subMenu)) == null) {
                WebElement sub = firstShownSehr(sehrSubMenuXpath(subMenu));
                if (sub == null) {
                    WebElement sehr = wait.until(d -> firstShownSehr(SEHR_MENU_XPATH));
                    realClickSehr(sehr);
                    System.out.println("SEHR left menu clicked >>> :: waiting for '" + subMenu + "'");
                    try {
                        sub = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(5))
                                .until(d -> firstShownSehr(sehrSubMenuXpath(subMenu)));
                    } catch (org.openqa.selenium.TimeoutException collapsed) {
                        // the SEHR menu was already open and the click closed it - click it again to open it
                        System.out.println("'" + subMenu + "' not shown, clicking SEHR again >>> :: menu=" + visibleMenuTexts());
                        realClickSehr(wait.until(d -> firstShownSehr(SEHR_MENU_XPATH)));
                        sub = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
                                .until(d -> firstShownSehr(sehrSubMenuXpath(subMenu)));
                    }
                }
                System.out.println("SEHR menu items >>> :: " + visibleMenuTexts());
                realClickSehr(sub);
                System.out.println("'" + subMenu + "' clicked >>> :: waiting for the page");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement header = wait.until(d -> firstShownSehr(sehrHeaderXpath(subMenu)));
            System.out.println("SEHR page opened >>> :: " + header.getText().trim());
            pauseSehr(2000);
            System.out.println("SEHR page controls >>> :: " + ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                    "return 'buttons=' + Array.from(document.querySelectorAll('button,a.btn,[role=button]')).filter(function(e){return e.offsetParent;})"
                    + ".map(function(e){return (e.innerText||e.getAttribute('aria-label')||e.title||'').trim().replace(/\\s+/g,' ');}).filter(function(t){return t&&t.length<40;}).join(' | ')"
                    + " + ' || fields=' + Array.from(document.querySelectorAll('input,mat-select,select')).filter(function(e){return e.offsetParent;})"
                    + ".map(function(e){return e.tagName.toLowerCase()+'['+(e.getAttribute('formcontrolname')||e.name||e.placeholder||e.id||'')+']';}).join(' ');"));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to open SEHR -> " + subMenu + " >>> :: " + e.getClass().getSimpleName()
                    + " | url=" + driver.getCurrentUrl()
                    + " | headers=" + ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                            "return Array.from(document.querySelectorAll('h1,h2')).map(function(h){return h.innerText.trim();}).filter(function(t){return t;}).join(' / ');")
                    + " | menu=" + ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                            "return Array.from(document.querySelectorAll('mat-sidenav a, mat-sidenav span, nav a, .sidebar a, [class*=menu] a')).filter(function(e){return e.offsetParent;})"
                            + ".map(function(e){return e.innerText.trim();}).filter(function(t,i,a){return t && t.length<40 && a.indexOf(t)==i;}).join(' | ');"));
        }
        return blResult;
    }

    /**
     * Applies the Access Audit search filters and clicks Search. Blank
     * group, patient and date values (data pending environment
     * verification) are skipped so only the certified filters act.
     */
    public boolean searchAccessAudit(String strGroup, String strPatient,
                                     String strFromDate, String strToDate) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            captureAuditDefaults();
            if (isNotBlank(strGroup)) {
                blResult = selectAuditFilter(elmntAuditGroupSelect, strGroup);
            } else {
                // 24-Dec: SEARCH stays disabled until a SEHR group is chosen - pick the first group when none is given
                realClickSehr(elmntAuditGroupSelect);
                WebElement first = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
                        .until(d -> firstShownSehr("//mat-option[not(@aria-disabled='true')]"));
                String strFirst = first.getText().trim();
                realClickSehr(first);
                pauseSehr(500);
                System.out.println("SEHR group selected (first option) >>> :: " + strFirst);
                blResult = true;
            }
            if (isNotBlank(strPatient)) {
                enterValue(elmntAuditPatient, strPatient.trim());
            }
            if (isNotBlank(strFromDate)) {
                enterValue(elmntAuditFromDate, strFromDate.trim());
            }
            if (isNotBlank(strToDate)) {
                enterValue(elmntAuditToDate, strToDate.trim());
            }
            takeScreenshot(driver);
            jsScrollIntoView(elmntAuditSearchButton);
            System.out.println("Access Audit form before SEARCH >>> :: " + ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                    "var b=arguments[0];return 'searchDisabled='+b.disabled+' | invalid='+Array.from(document.querySelectorAll('.ng-invalid[formcontrolname],.mat-form-field-invalid,.mat-mdc-form-field-invalid'))"
                    + ".map(function(e){return (e.getAttribute('formcontrolname')||e.className.split(' ')[0])+':'+(e.innerText||'').trim().slice(0,60);}).join(' ; ')"
                    + "+' | required='+Array.from(document.querySelectorAll('[required],[aria-required=true]')).map(function(e){return e.getAttribute('formcontrolname')||e.name||e.tagName;}).join(',')"
                    + "+' | group='+((document.querySelector('mat-select')||{}).innerText||'').trim();", elmntAuditSearchButton));
            // the page has more than one SEARCH button (one hidden) - click the visible one
            WebElement search = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
                    .until(d -> firstShownSehr("//button[translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='SEARCH' and not(@disabled)]"));
            realClickSehr(search);
            System.out.println("Access Audit SEARCH clicked >>> :: ");
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            pauseSehr(1500);
            blResult = blResult && verifyElement(txtAccessAuditHeader);
        } catch (Exception e) {
            blResult = false;
            System.out.println("Failed to search the Access Audit >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Verifies the audit records grid is shown with at least one record
     * (checklist row 352 expected result: "Audit records").
     */
    public boolean verifyAccessAuditRecordsDisplayed() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtAccessAuditHeader);
            List<WebElement> lstGridRows = numberOfElementsToBeMoreThan(By.xpath(elmntAuditGridRow), 0);
            blResult = lstGridRows != null && !lstGridRows.isEmpty()
                    && verifyElement(txtAccessAuditHeader);
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the access audit records grid >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Clicks Clear on the Access Audit search (checklist row 352 step 2).
     */
    public boolean clearAccessAuditFilters() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntAuditClearButton);
            waitForElementClickable(elmntAuditClearButton);
            jsClick(elmntAuditClearButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = verifyElement(txtAccessAuditHeader);
        } catch (Exception e) {
            System.out.println("Failed to click Clear on the Access Audit search >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Verifies Clear reset the free-text/date audit filters (checklist row
     * 352 expected result: "clear resets filters"): the patient name/NHI and
     * date inputs must be empty while the Access Audit page is displayed.
     * The mat-select group trigger exposes no generic empty-value contract,
     * so its reset cannot be asserted without live certification (documented
     * in the batch REPORT.md).
     */
    public boolean verifyAccessAuditFiltersReset() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            pauseSehr(1000);
            // 24-Dec: the patient/provider text fields must be empty; the dates must be empty or back to the
            // defaults the page opened with (the page pre-fills a default date range)
            java.util.Map<String, String> now = auditFieldValues();
            boolean textEmpty = true;
            for (String key : new String[]{"PatientFirstName", "PatientLastName", "NHI", "ProviderFirstName"}) {
                textEmpty &= now.getOrDefault(key, "").isEmpty();
            }
            boolean datesReset = true;
            for (String key : new String[]{"fromDate", "toDate"}) {
                String value = now.getOrDefault(key, "");
                datesReset &= value.isEmpty() || value.equals(mapAuditDefaults.getOrDefault(key, ""));
            }
            System.out.println("Access Audit fields after Clear >>> :: " + now + " | defaults=" + mapAuditDefaults);
            blResult = verifyElement(txtAccessAuditHeader) && textEmpty && datesReset;
        } catch (Exception e) {
            System.out.println("Failed to verify the Access Audit filters are reset >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Clicks Export to Excel and waits for the download-success indicator.
     */
    /** Access Audit field values when the search started (default date range etc.). */
    private java.util.Map<String, String> mapAuditDefaults = new java.util.HashMap<String, String>();

    @SuppressWarnings("unchecked")
    private java.util.Map<String, String> auditFieldValues() {
        Object values = ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "var m={};document.querySelectorAll('input').forEach(function(e){var k=e.getAttribute('formcontrolname')||e.name;"
                + "if(k&&e.offsetParent){m[k]=(e.value||'').trim();}});return m;");
        java.util.Map<String, String> result = new java.util.HashMap<String, String>();
        if (values instanceof java.util.Map) {
            for (java.util.Map.Entry<String, Object> entry : ((java.util.Map<String, Object>) values).entrySet()) {
                result.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        return result;
    }

    private void captureAuditDefaults() {
        try {
            mapAuditDefaults = auditFieldValues();
            System.out.println("Access Audit default fields >>> :: " + mapAuditDefaults);
        } catch (Exception e) {
            System.out.println("Could not read the Access Audit default fields >>> :: " + e.getMessage());
        }
    }

    /** Name of the file EXPORT TO EXCEL saved (empty until a download is found). */
    private String strExportedFile = "";

    private java.io.File sehrDownloadFolder() {
        return new java.io.File(System.getProperty("user.dir") + java.io.File.separator + cap.helpers.Constants.DOWNLOAD_PATH);
    }

    /**
     * 24-Dec: clicks EXPORT TO EXCEL (real click) and waits up to 90 s for a new, complete, non-empty file in the
     * download folder (config/downloads). Downloads are allowed through CDP so Chrome saves without a Save As prompt.
     */
    public boolean exportAccessAuditToExcel() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            java.io.File folder = sehrDownloadFolder();
            folder.mkdirs();
            try {
                java.util.Map<String, Object> download = new java.util.HashMap<String, Object>();
                download.put("behavior", "allow");
                download.put("downloadPath", folder.getAbsolutePath());
                ((org.openqa.selenium.chromium.ChromiumDriver) driver).executeCdpCommand("Browser.setDownloadBehavior", download);
            } catch (Exception cdp) {
                System.out.println("Could not allow direct downloads >>> :: " + cdp.getMessage());
            }
            long startedAt = System.currentTimeMillis() - 2000;
            realClickSehr(elmntAuditExportToExcel);
            System.out.println("EXPORT TO EXCEL clicked >>> :: waiting for the file in " + folder.getAbsolutePath());
            for (int i = 0; i < 90 && strExportedFile.isEmpty(); i++) {
                pauseSehr(1000);
                java.io.File[] files = folder.listFiles();
                if (files == null) { continue; }
                for (java.io.File file : files) {
                    String name = file.getName().toLowerCase();
                    if (file.isFile() && file.lastModified() >= startedAt && file.length() > 0
                            && !name.endsWith(".tmp") && !name.endsWith(".crdownload")) {
                        pauseSehr(1000);
                        strExportedFile = file.getName();
                        System.out.println("Access Audit downloaded successfully >>> :: " + file.getName() + " (" + file.length() + " bytes)");
                        break;
                    }
                }
            }
            blResult = !strExportedFile.isEmpty();
            if (!blResult) {
                System.out.println("No Access Audit file was downloaded within 90 s >>> :: ");
            }
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to export the Access Audit to Excel >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Verifies the export download-success indicator is displayed
     * (checklist row 353 expected result: "Excel downloads" - asserted via
     * the suite's download indicator; no file-content assertion).
     */
    public boolean verifyAccessAuditExportDownloadSuccess() {
        boolean blResult = false;
        try {
            // the downloaded file is the success evidence; the "File downloaded successfully" text is optional
            blResult = !strExportedFile.isEmpty();
            System.out.println("Access Audit export download success >>> :: " + (blResult ? strExportedFile : "no file"));
        } catch (Exception e) {
            System.out.println("Failed to verify the Access Audit export download success >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // PP-SEH-03.03 - Add practice to SEHR group (Manage SEHR Group ->
    // search practices -> 'No' link -> Yes).
    //
    // LIVE BOUNDARY: this is a live SEHR group membership mutation. The
    // caller must supply an automation-owned practice whose membership link
    // currently reads 'No'; never target a production practice.
    // ------------------------------------------------------------------

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='searchText']")
    protected WebElement elmntPracticeSearch;

    /** Practice row in the Manage SEHR Group practices grid. */
    protected String strPracticeRow = new StringBuilder()
            .append("//td[contains(normalize-space(),'")
            .append("<<PRACTICE>>")
            .append("')]").toString();

    /**
     * Exact-text 'No' membership link in the target practice row. Exact
     * match avoids contains() false positives such as "North...".
     */
    protected String strPracticeNoLink = new StringBuilder()
            .append("//td[contains(normalize-space(),'")
            .append("<<PRACTICE>>")
            .append("')]/following-sibling::td//*[self::a or self::span][normalize-space(text())='No']")
            .toString();

    /** Exact-text 'Yes' membership indicator in the target practice row. */
    protected String strPracticeMembershipYes = new StringBuilder()
            .append("//td[contains(normalize-space(),'")
            .append("<<PRACTICE>>")
            .append("')]/following-sibling::td//*[self::a or self::span][normalize-space(text())='Yes']")
            .toString();

    /** Confirm 'Yes' action of the membership confirmation dialog. */
    protected String strConfirmYes = new StringBuilder()
            .append("//mat-dialog-container//span[normalize-space(text())='Yes']")
            .append(" | //mat-dialog-content//span[normalize-space(text())='Yes']")
            .toString();

    /**
     * Opens SEHR -> Manage SEHR Group and verifies the page header.
     */
    public boolean navigateToManageSehrGroup() {
        return openSehrSubMenu("Manage SEHR Group");
    }

    /**
     * Searches practices in Manage SEHR Group and verifies the target
     * practice row is displayed with its membership link.
     */
    public boolean searchPracticesInSehrGroup(String strPractice) {
        boolean blResult = false;
        try {
            if (!isNotBlank(strPractice)) {
                throw new IllegalArgumentException(
                        "Missing practice search value; refusing to search the SEHR group practices");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            enterValue(elmntPracticeSearch, strPractice.trim());
            elmntPracticeSearch.sendKeys(Keys.ENTER);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement practiceRow = waitForElementFewSeconds(
                    By.xpath(strPracticeRow.replace("<<PRACTICE>>", strPractice.trim())));
            waitForElement(practiceRow);
            blResult = verifyElement(practiceRow);
        } catch (Exception e) {
            System.out.println("Failed to search practices in Manage SEHR Group >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Clicks the 'No' membership link of the target practice row and
     * confirms Yes in the confirmation dialog (checklist row 354 steps:
     * "'No' link -> Yes"). LIVE membership mutation.
     */
    public boolean clickNoLinkForPracticeAndConfirmYes(String strPractice) {
        boolean blResult = false;
        try {
            if (!isNotBlank(strPractice)) {
                throw new IllegalArgumentException(
                        "Missing practice value; refusing to mutate the SEHR group membership");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement noLink = waitForElement(By.xpath(
                    strPracticeNoLink.replace("<<PRACTICE>>", strPractice.trim())));
            jsScrollIntoView(noLink);
            waitForElementClickable(noLink);
            jsClick(noLink);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement confirmYes = waitForElement(By.xpath(strConfirmYes));
            jsClick(confirmYes);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to click the No link and confirm Yes for the practice >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Verifies the practice is shown as a member of the SEHR group
     * (checklist row 354 expected result: "Practice added to group"):
     * its row membership indicator must read 'Yes'.
     */
    public boolean verifyPracticeIsSehrGroupMember(String strPractice) {
        boolean blResult = false;
        try {
            if (!isNotBlank(strPractice)) {
                throw new IllegalArgumentException("Missing practice value for verification");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement membershipYes = waitForElementFewSeconds(
                    By.xpath(strPracticeMembershipYes.replace("<<PRACTICE>>", strPractice.trim())));
            waitForElement(membershipYes);
            blResult = verifyElement(membershipYes);
        } catch (Exception e) {
            System.out.println("Failed to verify the practice is a SEHR group member >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // PP-SEH-03.04 - Add staff member to SEHR group (Practice ->
    // Clinical/Non-clinical -> Create Staff -> email -> Add -> Yes).
    //
    // LIVE BOUNDARY: this is a live SEHR group membership mutation. The
    // caller must supply an automation-owned staff email; never target a
    // real staff record.
    // ------------------------------------------------------------------

    /** Exact-text staff tab label ('Clinical' or 'Non-clinical'). */
    protected String strStaffTab = new StringBuilder()
            .append("//span[normalize-space(text())='")
            .append("<<STAFF_TYPE>>")
            .append("']").toString();

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Create Staff')]")
    protected WebElement elmntCreateStaffButton;

    // Email input. Same Angular Material convention as the Add Staff form of
    // PracticeDirectoryPage; unverified on the SEHR group dialog.
    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='email']")
    protected WebElement elmntStaffEmail;

    /** Exact-text 'Add' action of the Create Staff dialog. */
    @FindBy(how = How.XPATH, using = "//span[normalize-space(text())='Add']")
    protected WebElement elmntStaffAddButton;

    /** Staff member row in the SEHR group member list. */
    protected String strStaffMemberRow = new StringBuilder()
            .append("//td[contains(normalize-space(),'")
            .append("<<STAFF>>")
            .append("')] | //span[contains(normalize-space(),'")
            .append("<<STAFF>>")
            .append("')]").toString();

    /**
     * Opens the practice in Manage SEHR Group and selects the given staff
     * tab ('Clinical' or 'Non-clinical'; checklist row 355 steps).
     */
    public boolean openPracticeAndSelectStaffTab(String strPractice, String strStaffType) {
        boolean blResult = false;
        try {
            if (!isNotBlank(strPractice) || !isNotBlank(strStaffType)) {
                throw new IllegalArgumentException(
                        "Practice and staff type are both required to open the SEHR group staff tab");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement practiceRow = waitForElement(By.xpath(
                    strPracticeRow.replace("<<PRACTICE>>", strPractice.trim())));
            jsScrollIntoView(practiceRow);
            waitForElementClickable(practiceRow);
            jsClick(practiceRow);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement staffTab = waitForElement(By.xpath(
                    strStaffTab.replace("<<STAFF_TYPE>>", strStaffType.trim())));
            jsScrollIntoView(staffTab);
            jsClick(staffTab);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to open the practice staff tab in Manage SEHR Group >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Clicks Create Staff, enters the staff email, clicks Add and confirms
     * Yes (checklist row 355 steps: "Create Staff -> email -> Add -> Yes").
     * LIVE membership mutation.
     */
    public boolean createStaffWithEmailAndConfirm(String strStaffEmail) {
        boolean blResult = false;
        try {
            if (!isNotBlank(strStaffEmail)) {
                throw new IllegalArgumentException(
                        "Missing automation-owned staff email; refusing to add a SEHR group member");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntCreateStaffButton);
            waitForElementClickable(elmntCreateStaffButton);
            jsClick(elmntCreateStaffButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntStaffEmail);
            enterValue(elmntStaffEmail, strStaffEmail.trim());
            jsScrollIntoView(elmntStaffAddButton);
            waitForElementClickable(elmntStaffAddButton);
            jsClick(elmntStaffAddButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement confirmYes = waitForElement(By.xpath(strConfirmYes));
            jsClick(confirmYes);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to create the staff member and confirm Yes >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Verifies the staff member is shown as a SEHR group member (checklist
     * row 355 expected result: "Staff added as SEHR member").
     */
    public boolean verifyStaffIsSehrGroupMember(String strStaff) {
        boolean blResult = false;
        try {
            if (!isNotBlank(strStaff)) {
                throw new IllegalArgumentException("Missing staff identifier for verification");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement staffRow = waitForElementFewSeconds(
                    By.xpath(strStaffMemberRow.replace("<<STAFF>>", strStaff.trim())));
            waitForElement(staffRow);
            blResult = verifyElement(staffRow);
        } catch (Exception e) {
            System.out.println("Failed to verify the staff member is a SEHR group member >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // PP-SEH-03.05 - View SEHR Group Settings (SEHR Group settings ->
    // open care setting; expected "Care-setting summary shown").
    // ------------------------------------------------------------------

    /** Care-setting item in the SEHR Group Settings list. */
    protected String strCareSettingItem = new StringBuilder()
            .append("//span[contains(normalize-space(),'")
            .append("<<CARE_SETTING>>")
            .append("')]").toString();

    /** Detail/summary view header of the opened care setting. */
    protected String strCareSettingDetail = new StringBuilder()
            .append("//h1[contains(text(),'")
            .append("<<CARE_SETTING>>")
            .append("')] | //h2[contains(text(),'")
            .append("<<CARE_SETTING>>")
            .append("')]").toString();

    /** The care setting opened during the openCareSetting step. */
    private String targetCareSetting;

    /**
     * Opens SEHR -> Group Settings and verifies the page header.
     */
    public boolean navigateToSehrGroupSettings() {
        return openSehrSubMenu("Group Settings");
    }

    /**
     * Opens the given care setting from the SEHR Group Settings list
     * (checklist row 356 steps: "SEHR Group settings -> open care setting").
     */
    public boolean openCareSetting(String strCareSetting) {
        boolean blResult = false;
        try {
            if (!isNotBlank(strCareSetting)) {
                throw new IllegalArgumentException("Missing care setting value; refusing to open it");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement careSettingItem = waitForElement(
                    By.xpath(strCareSettingItem.replace("<<CARE_SETTING>>", strCareSetting.trim())));
            jsScrollIntoView(careSettingItem);
            waitForElementClickable(careSettingItem);
            jsClick(careSettingItem);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            targetCareSetting = strCareSetting.trim();
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to open the care setting in SEHR Group Settings >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Verifies the care-setting summary is displayed (checklist row 356
     * expected result): the detail view of the opened care setting must be
     * visible with its header.
     */
    public boolean verifyCareSettingSummaryDisplayed() {
        boolean blResult = false;
        try {
            if (targetCareSetting == null || targetCareSetting.trim().isEmpty()) {
                throw new IllegalStateException(
                        "No care setting was opened; refusing to verify an unopened summary");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement careSettingDetail = waitForElementFewSeconds(
                    By.xpath(strCareSettingDetail.replace("<<CARE_SETTING>>", targetCareSetting)));
            waitForElement(careSettingDetail);
            blResult = verifyElement(careSettingDetail);
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the care setting summary >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    // ----- Shared helpers (mirror PaymentReportPage). -----

    protected boolean selectAuditFilter(WebElement elmntSelect, String strValue) {
        boolean blResult = false;
        try {
            if (!isNotBlank(strValue)) {
                System.out.println("Access Audit filter value is blank; filter left unchanged >>> :: ");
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
            System.out.println("Failed to select the Access Audit filter >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    protected boolean isNotBlank(String strValue) {
        return strValue != null && !strValue.trim().isEmpty();
    }
}
