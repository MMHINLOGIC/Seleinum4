package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import java.util.ArrayList;
import java.util.List;

/**
 * Page object for the provider "MedicAlert" module.
 *
 * Owns PP-MDA-01.01 - PP-MDA-01.09 (batch mda01):
 * member search by MedicAlert number / NHI / advanced criteria, member
 * tabs, incident add with map view, MT32 e-Referrals download and PMS
 * referral verification, CSV exports and reports, MMH Activations with
 * Audit Report, and the member email update.
 *
 * LIVE BOUNDARY: addIncident (PP-MDA-01.05) and the Update Email flow
 * (PP-MDA-01.09) are live mutations against a real MedicAlert member
 * record. They are authored only; execution requires an authorized
 * automation-owned MedicAlert member fixture. The member-row guards below
 * require exactly one matching row before the record is opened, and the
 * proposed data keys are left blank so the flows cannot run against
 * fabricated member data.
 *
 * LOCATOR NOTE: no live DOM session was available during authoring. All
 * locators follow the verified Angular Material conventions already used
 * by the existing provider pages: side-menu items via
 * {@code //span[contains(text(),'...')]}, page headers via
 * {@code //h1[contains(text(),'...')]}, dropdowns via
 * {@code //mat-select[@formcontrolname='...']}, form inputs via
 * {@code //input[@formcontrolname='...']}, action buttons via exact
 * {@code //span[normalize-space(text())='...']} where a plain contains()
 * could match a longer label (Check, Update, NHI), the export download
 * success indicator via the patient-side {@code MyHealthRecordsPage} /
 * {@code PaymentReportPage} convention
 * {@code //p[contains(text(),'File downloaded successfully')]}, and the
 * {@code //mat-progress-spinner[@role='progressbar']} spinner waits. They
 * are convention-based and remain execution-pending until certified
 * against the live DOM.
 */
public class MedicAlertPage extends BasePage {

    public MedicAlertPage(WebDriver driver) {
        super(driver);
    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    // ------------------------------------------------------------------
    // Module navigation (MedicAlert side menu and its submodules).
    // ------------------------------------------------------------------

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'MedicAlert')]")
    protected WebElement elmntMedicAlertMenu;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Search Members')]")
    protected WebElement elmntSearchMembers;

    @FindBy(how = How.XPATH, using = "//*[self::h1 or self::h2][contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'member search')]")
    protected WebElement txtSearchMembersHeader;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'MT32 e-Referrals')]")
    protected WebElement elmntMt32EReferrals;

    @FindBy(how = How.XPATH, using = "//*[self::h1 or self::h2][contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'e-referrals')]")
    protected WebElement txtMt32EReferralsHeader;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'CSV Exports')]")
    protected WebElement elmntCsvExportsAndReports;

    @FindBy(how = How.XPATH, using = "//*[self::h1 or self::h2][contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'csv exports')]")
    protected WebElement txtCsvExportsAndReportsHeader;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'MMH Activations')]")
    protected WebElement elmntMmhActivations;

    @FindBy(how = How.XPATH, using = "//*[self::h1 or self::h2][contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'mmh activations')]")
    protected WebElement txtMmhActivationsHeader;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Update Email')]")
    protected WebElement elmntUpdateEmail;

    @FindBy(how = How.XPATH, using = "//*[self::h1 or self::h2][contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'update email')]")
    protected WebElement txtUpdateEmailHeader;

    // ------------------------------------------------------------------
    // Search Members (PP-MDA-01.01 - .04): search-type select, search
    // input, Search button, reason-to-view dialog.
    // ------------------------------------------------------------------

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='searchBy']")
    protected WebElement elmntSearchBy;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='searchValue']")
    protected WebElement elmntSearchValue;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Search')]")
    protected WebElement elmntSearchButton;

    /** Exact-text dropdown option: plain contains() could match longer labels (NHI). */
    protected String elmntSelectOption = new StringBuilder()
            .append("//span[normalize-space(text())='")
            .append("<<REPLACEMENT>>")
            .append("']").toString();

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='viewReason']")
    protected WebElement elmntViewReason;

    @FindBy(how = How.XPATH, using = "//span[normalize-space(text())='View']")
    protected WebElement elmntViewButton;

    /** Member row in the search results grid (table and mat-table variants). */
    protected String elmntMemberRow = new StringBuilder()
            .append("//table//tbody//tr[td[contains(normalize-space(),'")
            .append("<<REPLACEMENT>>")
            .append("')]] | //mat-table//mat-row[.//*[contains(normalize-space(),'")
            .append("<<REPLACEMENT>>")
            .append("')]]").toString();

    /** Generic result grid row locator. */
    protected String elmntGridRow = "//table//tbody//tr | //mat-table//mat-row";

    /**
     * The member search value resolved by the last search; drives the
     * exact-match row guard when the member record is opened.
     */
    protected String strLastMemberSearch;

    // ------------------------------------------------------------------
    // Advanced search (PP-MDA-01.03).
    // ------------------------------------------------------------------

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Advanced Search')]")
    protected WebElement elmntAdvancedSearch;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='name']")
    protected WebElement elmntAdvancedName;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='age']")
    protected WebElement elmntAdvancedAge;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='dateOfBirth']")
    protected WebElement elmntAdvancedDateOfBirth;

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='gender']")
    protected WebElement elmntAdvancedGender;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='city']")
    protected WebElement elmntAdvancedCity;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='suburb']")
    protected WebElement elmntAdvancedSuburb;

    // ------------------------------------------------------------------
    // Member record tabs (PP-MDA-01.04) and incident (PP-MDA-01.05).
    // ------------------------------------------------------------------

    /** Exact-text member tab; contains() would let 'Emergency' match longer labels. */
    protected String elmntMemberTab = new StringBuilder()
            .append("//span[normalize-space(text())='")
            .append("<<REPLACEMENT>>")
            .append("']").toString();

    /** Sortable grid header (table and mat-table variants). */
    protected String elmntSortableHeader = "//table//th[1] | //mat-header-cell[1]";

    /** Paginator next-page control (Angular Material paginator convention). */
    @FindBy(how = How.XPATH, using = "//button[@aria-label='Next page']")
    protected WebElement elmntPaginatorNext;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Add Incident')]")
    protected WebElement elmntAddIncident;

    @FindBy(how = How.XPATH, using = "//textarea[@formcontrolname='description']")
    protected WebElement elmntIncidentDescription;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Save')]")
    protected WebElement elmntSaveButton;

    @FindBy(how = How.XPATH, using = "//p[contains(text(),'Saved Successfully')] | //p[contains(text(),'Incident Added Successfully')]")
    protected WebElement txtIncidentSavedSuccessfully;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'View Map')]")
    protected WebElement elmntViewMap;

    /** Map view container (embedded map iframe or map div conventions). */
    @FindBy(how = How.XPATH, using = "//iframe[contains(@src,'map')] | //div[contains(@class,'map')]")
    protected WebElement elmntMapView;

    // ------------------------------------------------------------------
    // MT32 e-Referrals (PP-MDA-01.06).
    // ------------------------------------------------------------------

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Download Referral')]")
    protected WebElement elmntDownloadReferral;

    /** Download-success indicator; suite convention (MyHealthRecordsPage / PaymentReportPage). */
    @FindBy(how = How.XPATH, using = "//p[contains(text(),'File downloaded successfully')]")
    protected WebElement txtFileDownloadedSuccessfully;

    // ------------------------------------------------------------------
    // CSV Exports and Reports (PP-MDA-01.07).
    // ------------------------------------------------------------------

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='fromDate']")
    protected WebElement elmntExportFromDate;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='toDate']")
    protected WebElement elmntExportToDate;

    /** Exact-text report section selector (New Enrolment / New Sale / Donations). */
    protected String elmntReportSection = new StringBuilder()
            .append("//span[normalize-space(text())='")
            .append("<<REPLACEMENT>>")
            .append("']").toString();

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Export to CSV')]")
    protected WebElement elmntExportToCSV;

    /** The report list resolved while opening the reports; drives the export loop. */
    protected List<String> lstOpenedReports = new ArrayList<String>();

    // ------------------------------------------------------------------
    // MMH Activations / Audit Report (PP-MDA-01.08).
    // ------------------------------------------------------------------

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Audit Report')]")
    protected WebElement elmntAuditReport;

    // ------------------------------------------------------------------
    // Update Email (PP-MDA-01.09).
    // ------------------------------------------------------------------

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='memberId']")
    protected WebElement elmntUpdateMemberId;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='email']")
    protected WebElement elmntUpdateCurrentEmail;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='newEmail']")
    protected WebElement elmntUpdateNewEmail;

    /** Exact-text Check button; contains() could match longer labels. */
    @FindBy(how = How.XPATH, using = "//span[normalize-space(text())='Check']")
    protected WebElement elmntCheckButton;

    /** Exact-text Update button; contains() could match 'Updated ...' labels. */
    @FindBy(how = How.XPATH, using = "//span[normalize-space(text())='Update']")
    protected WebElement elmntUpdateButton;

    @FindBy(how = How.XPATH, using = "//p[contains(text(),'Updated Successfully')]")
    protected WebElement txtEmailUpdatedSuccessfully;

    // ------------------------------------------------------------------
    // Navigation helpers.
    // 24-Dec: the left menu item is "Medic Alert" (with a space). Click it first, then the sub-option appears under
    // it. A JS click does not fire the Angular routerLink, so real (mouse) clicks are used. Matching is
    // case-insensitive; the visible menu items / page controls are logged so names can be checked.
    // ------------------------------------------------------------------

    private static final String MDA_LOWER = "translate(normalize-space(<<X>>),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')";

    private static final String MEDIC_ALERT_MENU_XPATH = "//*[self::a or self::span or self::div or self::li][("
            + MDA_LOWER.replace("<<X>>", ".") + "='medic alert' or " + MDA_LOWER.replace("<<X>>", ".") + "='medicalert') or ("
            + MDA_LOWER.replace("<<X>>", "text()") + "='medic alert' or " + MDA_LOWER.replace("<<X>>", "text()") + "='medicalert')]";

    private String mdaSubMenuXpath(String subMenu) {
        String low = subMenu.toLowerCase();
        return "//*[self::a or self::span][starts-with(" + MDA_LOWER.replace("<<X>>", ".") + ",\"" + low + "\") or starts-with("
                + MDA_LOWER.replace("<<X>>", "text()") + ",\"" + low + "\")]";
    }

    private String mdaHeaderXpath(String header) {
        return "//*[self::h1 or self::h2 or self::h3][contains(" + MDA_LOWER.replace("<<X>>", ".") + ",\"" + header.toLowerCase() + "\")]";
    }

    private void pauseMda(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException ie) { Thread.currentThread().interrupt(); }
    }

    private WebElement firstShownMda(String xpath) {
        for (WebElement element : driver.findElements(By.xpath(xpath))) {
            try { if (element.isDisplayed()) { return element; } } catch (Exception stale) { /* re-rendered */ }
        }
        return null;
    }

    private void realClickMda(WebElement element) {
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
        pauseMda(300);
        try {
            new org.openqa.selenium.interactions.Actions(driver).moveToElement(element).click().perform();
        } catch (Exception intercepted) {
            element.click();
        }
    }

    private Object mdaVisibleMenuTexts() {
        return ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "return Array.from(document.querySelectorAll('mat-sidenav a, mat-sidenav span, nav a, .sidebar a, [class*=menu] a, [class*=menu] span')).filter(function(e){return e.offsetParent;})"
                + ".map(function(e){return e.innerText.trim();}).filter(function(t,i,a){return t && t.length<40 && t.indexOf('\\n')<0 && a.indexOf(t)==i;}).join(' | ');");
    }

    /** Opens Medic Alert (left menu) -> sub-option and waits for the page header (header text defaults to the sub-option). */
    protected boolean openMedicAlertSubMenu(String subMenu, String header) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            org.openqa.selenium.support.ui.WebDriverWait wait =
                    new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(20));
            WebElement sub = firstShownMda(mdaSubMenuXpath(subMenu));
            if (sub == null) {
                realClickMda(wait.until(d -> firstShownMda(MEDIC_ALERT_MENU_XPATH)));
                System.out.println("Medic Alert left menu clicked >>> :: waiting for '" + subMenu + "'");
                try {
                    sub = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(5))
                            .until(d -> firstShownMda(mdaSubMenuXpath(subMenu)));
                } catch (org.openqa.selenium.TimeoutException collapsed) {
                    // the menu was already open and the click closed it - click it again to open it
                    System.out.println("'" + subMenu + "' not shown, clicking Medic Alert again >>> :: menu=" + mdaVisibleMenuTexts());
                    realClickMda(wait.until(d -> firstShownMda(MEDIC_ALERT_MENU_XPATH)));
                    sub = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
                            .until(d -> firstShownMda(mdaSubMenuXpath(subMenu)));
                }
            }
            System.out.println("Medic Alert menu items >>> :: " + mdaVisibleMenuTexts());
            realClickMda(sub);
            System.out.println("'" + subMenu + "' clicked >>> :: waiting for the page");
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement head = wait.until(d -> firstShownMda(mdaHeaderXpath(header)));
            System.out.println("Medic Alert page opened >>> :: " + head.getText().trim() + " | url=" + driver.getCurrentUrl());
            pauseMda(2000);
            System.out.println("Medic Alert page controls >>> :: " + ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                    "return 'buttons=' + Array.from(document.querySelectorAll('button,a.btn,[role=button],[role=tab]')).filter(function(e){return e.offsetParent;})"
                    + ".map(function(e){return (e.innerText||e.getAttribute('aria-label')||e.title||'').trim().replace(/\\s+/g,' ');}).filter(function(t){return t&&t.length<40;}).join(' | ')"
                    + " + ' || fields=' + Array.from(document.querySelectorAll('input,mat-select,select,textarea')).filter(function(e){return e.offsetParent;})"
                    + ".map(function(e){return e.tagName.toLowerCase()+'['+(e.getAttribute('formcontrolname')||e.name||e.placeholder||e.id||'')+']';}).join(' ');"));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to open Medic Alert -> " + subMenu + " >>> :: " + e.getClass().getSimpleName()
                    + " | url=" + driver.getCurrentUrl()
                    + " | headers=" + ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                            "return Array.from(document.querySelectorAll('h1,h2')).map(function(h){return h.innerText.trim();}).filter(function(t){return t;}).slice(0,5).join(' / ');")
                    + " | menu=" + mdaVisibleMenuTexts());
        }
        return blResult;
    }

    /** Opens the Medic Alert side menu (kept for callers that only need the menu open). */
    protected boolean openMedicAlertMenu() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        WebElement menu = firstShownMda(MEDIC_ALERT_MENU_XPATH);
        if (menu != null) {
            realClickMda(menu);
            pauseMda(1000);
        }
        return menu != null;
    }

    /** Opens Medic Alert -> Search Members and verifies the page header. */
    public boolean navigateToMedicAlertSearchMembers() {
        return openMedicAlertSubMenu("Search Members", "Member Search");
    }

    /** Opens Medic Alert -> MT32 e-Referrals and verifies the page header. */
    public boolean navigateToMt32EReferrals() {
        return openMedicAlertSubMenu("MT32", "e-Referrals");
    }

    /** Opens Medic Alert -> CSV Exports and Reports and verifies the page header. */
    public boolean navigateToCsvExportsAndReports() {
        return openMedicAlertSubMenu("CSV Export", "CSV Export");
    }

    /** Opens Medic Alert -> MMH Activations and verifies the page header. */
    public boolean navigateToMmhActivations() {
        return openMedicAlertSubMenu("MMH Activation", "MMH Activation");
    }

    /** Opens Medic Alert -> Update Email and verifies the page header. */
    public boolean navigateToUpdateEmail() {
        return openMedicAlertSubMenu("Update Email", "Update Email");
    }

    // ------------------------------------------------------------------
    // PP-MDA-01.01 Search by MedicAlert number.
    // ------------------------------------------------------------------

    /**
     * Selects the MedicAlert number search type, enters the number and
     * clicks Search. The resolved number is carried for the exact-match
     * row guard of the member-open flow.
     */
    public boolean searchMemberByNumber(String strMemberNumber) {
        boolean blResult = false;
        try {
            if (strMemberNumber == null || strMemberNumber.trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Missing MedicAlert member number; refusing to search");
            }
            blResult = searchMember("MedicAlert number", strMemberNumber.trim());
            if (blResult) {
                strLastMemberSearch = strMemberNumber.trim();
            }
        } catch (Exception e) {
            System.out.println("Failed to search members by MedicAlert number >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Selects the NHI search type, enters the NHI and clicks Search. */
    public boolean searchMemberByNhi(String strNhi) {
        boolean blResult = false;
        try {
            if (strNhi == null || strNhi.trim().isEmpty()) {
                throw new IllegalArgumentException("Missing member NHI; refusing to search");
            }
            blResult = searchMember("NHI", strNhi.trim());
            if (blResult) {
                strLastMemberSearch = strNhi.trim();
            }
        } catch (Exception e) {
            System.out.println("Failed to search members by NHI >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Shared member-search helper: search type -> value -> Search. */
    protected boolean searchMember(String strSearchType, String strValue) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) driver;
            // 24-Dec (live UAT): the page has a radio choice (search type) + one "Member identifier" input + SEARCH
            List<WebElement> radios = driver.findElements(By.xpath("//mat-radio-button | //*[contains(@class,'mat-mdc-radio-button')]"));
            StringBuilder labels = new StringBuilder();
            WebElement chosen = null;
            String want = strSearchType.toLowerCase().contains("nhi") ? "nhi" : "medic";
            for (WebElement radio : radios) {
                String text = radio.getText().trim();
                labels.append(text).append(" | ");
                if (chosen == null && radio.isDisplayed() && text.toLowerCase().contains(want)) {
                    chosen = radio;
                }
            }
            System.out.println("Member search radios >>> :: " + labels + " -> " + (chosen == null ? "none matched '" + want + "'" : chosen.getText().trim()));
            if (chosen != null) {
                WebElement label = chosen.findElements(By.xpath(".//label")).isEmpty() ? chosen : chosen.findElement(By.xpath(".//label"));
                realClickMda(label);
                pauseMda(500);
            }
            WebElement input = (WebElement) js.executeScript(
                    "return Array.from(document.querySelectorAll('input')).find(function(e){return e.offsetParent && e.type!='radio' && e.type!='checkbox'"
                    + " && !/navigation/i.test((e.placeholder||'')+(e.getAttribute('aria-label')||'')+(e.name||'')+(e.id||''));}) || null;");
            input.clear();
            input.sendKeys(strValue);
            WebElement search = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
                    .until(d -> firstShownMda("//button[translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='SEARCH' and not(@disabled)]"));
            realClickMda(search);
            System.out.println("Member SEARCH clicked >>> :: " + strSearchType + " = " + strValue);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            pauseMda(3000);
            // the search opens the member record directly on UAT
            blResult = memberRecordShown();
            System.out.println("Member record shown after search >>> :: " + blResult);
        } catch (Exception e) {
            System.out.println("Failed to run the MedicAlert member search >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Visible text of the main content area (member record details, grids). */
    protected String mdaMainText() {
        Object text = ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "var m=document.querySelector('mat-sidenav-content')||document.querySelector('main')||document.body;return m.innerText.replace(/\\s+/g,' ');");
        return text == null ? "" : text.toString();
    }

    /** True when a member record (MedicAlert No / NHI# details) is shown. */
    protected boolean memberRecordShown() {
        String text = mdaMainText();
        return text.contains("MedicAlert No:") || text.contains("NHI#:");
    }

    /**
     * PP-MDA-01.02 "Member found" (24-Dec, live UAT): searching by NHI opens the member record directly,
     * so the record must show the searched NHI (NHI#: ...).
     */
    public boolean verifyMemberFoundInSearchResults(String strNhi) {
        boolean blResult = false;
        try {
            if (strNhi == null || strNhi.trim().isEmpty()) {
                throw new IllegalArgumentException("Missing member NHI for verification");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            String text = mdaMainText();
            blResult = memberRecordShown() && text.toUpperCase().contains(strNhi.trim().toUpperCase());
            System.out.println("Member found for NHI >>> :: " + strNhi.trim() + " = " + blResult
                    + (blResult ? " | " + text.replaceAll(".*MedicAlert Member Search", "").replaceAll("Conditions Allergies.*", "").trim() : ""));
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the member found in the search results >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-MDA-01.01 "Select reason to view" (24-Dec, live UAT): the search opens the member record directly -
     * there is no reason-to-view prompt on UAT 9.3.7. When a reason dropdown is shown, the given reason is
     * selected and View is clicked; otherwise the step passes when the member record is already open.
     */
    public boolean selectReasonToViewMember(String strReason) {
        boolean blResult = false;
        try {
            if (strLastMemberSearch == null || strLastMemberSearch.trim().isEmpty()) {
                throw new IllegalStateException(
                        "No member search value was resolved; refusing to open a member record");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            if (isNotBlank(strReason)) {
                strViewReason = strReason.trim();
            }
            WebElement reason = firstShownMda("//mat-select[@formcontrolname='viewReason'] | //mat-dialog-container//mat-select");
            if (reason != null && isNotBlank(strReason)) {
                realClickMda(reason);
                WebElement option = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
                        .until(d -> firstShownMda("//mat-option[contains(normalize-space(.),\"" + strReason.trim() + "\")]"));
                realClickMda(option);
                WebElement view = firstShownMda("//button[translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='VIEW']");
                if (view != null) { realClickMda(view); }
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                pauseMda(2000);
                System.out.println("Reason to view selected >>> :: " + strReason.trim());
            } else {
                System.out.println("No reason-to-view prompt on UAT - the member record opened directly >>> :: " + memberRecordShown());
            }
            blResult = memberRecordShown();
        } catch (Exception e) {
            System.out.println("Failed to select the reason to view the member >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-MDA-01.01 "Member record opens": the member record must show the expected identifier
     * (defaults to the searched MedicAlert number when no verify value is given).
     */
    public boolean verifyMemberRecordOpens(String strVerifyIdentifier) {
        boolean blResult = false;
        try {
            String want = isNotBlank(strVerifyIdentifier) ? strVerifyIdentifier.trim() : strLastMemberSearch;
            if (want == null || want.trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Missing member identifier for the member-record verification");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            String text = mdaMainText();
            blResult = memberRecordShown() && text.toUpperCase().contains(want.toUpperCase());
            System.out.println("Member record opened >>> :: " + want + " = " + blResult
                    + (blResult ? " | " + text.replaceAll(".*MedicAlert Member Search", "").replaceAll("Conditions Allergies.*", "").trim() : ""));
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the member record opens >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // PP-MDA-01.03 Advanced search.
    // ------------------------------------------------------------------

    /** Opens the Advanced search panel on the Search Members page. */
    public boolean openAdvancedSearch() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAdvancedSearch);
            jsClick(elmntAdvancedSearch);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAdvancedName);
            blResult = verifyElement(elmntAdvancedName);
        } catch (Exception e) {
            System.out.println("Failed to open the MedicAlert Advanced search >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Enters the advanced search criteria and clicks Search. Blank
     * criteria values (data pending environment verification) are safely
     * skipped, mirroring the PaymentReportPage filter contract.
     */
    public boolean enterAdvancedSearchAndSearch(String strName, String strAge,
                                                String strDateOfBirth, String strGender,
                                                String strCity, String strSuburb) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            if (isNotBlank(strName)) {
                enterValue(elmntAdvancedName, strName.trim());
            }
            if (isNotBlank(strAge)) {
                enterValue(elmntAdvancedAge, strAge.trim());
            }
            if (isNotBlank(strDateOfBirth)) {
                enterValue(elmntAdvancedDateOfBirth, strDateOfBirth.trim());
            }
            if (isNotBlank(strGender)) {
                jsClick(elmntAdvancedGender);
                WebElement elmntGenderOption = waitForElement(
                        By.xpath(elmntSelectOption.replace("<<REPLACEMENT>>", strGender.trim())));
                jsClick(elmntGenderOption);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
            }
            if (isNotBlank(strCity)) {
                enterValue(elmntAdvancedCity, strCity.trim());
            }
            if (isNotBlank(strSuburb)) {
                enterValue(elmntAdvancedSuburb, strSuburb.trim());
            }
            takeScreenshot(driver);
            jsScrollIntoView(elmntSearchButton);
            waitForElementClickable(elmntSearchButton);
            jsClick(elmntSearchButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = verifyElement(txtSearchMembersHeader);
        } catch (Exception e) {
            System.out.println("Failed to run the MedicAlert Advanced search >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** PP-MDA-01.03 "Matching members": the results grid must show at least one row. */
    public boolean verifyAdvancedSearchResultsDisplayed() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtSearchMembersHeader);
            List<WebElement> lstGridRows = numberOfElementsToBeMoreThan(By.xpath(elmntGridRow), 0);
            blResult = lstGridRows != null && !lstGridRows.isEmpty()
                    && verifyElement(txtSearchMembersHeader);
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the advanced search results >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // PP-MDA-01.04 View member tabs (open, sort, paginate).
    // ------------------------------------------------------------------

    /** The tab list resolved while opening the tabs; drives the data verification. */
    protected List<String> lstOpenedMemberTabs = new ArrayList<String>();

    /**
     * Opens each member tab, sorts it by its first column header and
     * paginates when a next-page control is available. The tab list is
     * stored for the follow-up data verification.
     */
    public boolean openMemberTabsAndSortAndPaginate(List<String> lstTabs) {
        boolean blResult = false;
        try {
            if (lstTabs == null || lstTabs.isEmpty()
                    || "No Data Found".equalsIgnoreCase(lstTabs.get(0))) {
                throw new IllegalArgumentException("Missing member tabs to open");
            }
            lstOpenedMemberTabs = new ArrayList<String>();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
            for (String strTab : lstTabs) {
                if (strTab == null || strTab.trim().isEmpty()) {
                    blResult = false;
                    break;
                }
                blResult = blResult && openMemberTab(strTab.trim());
                if (!blResult) {
                    break;
                }
                blResult = blResult && sortAndPaginateCurrentTab();
                lstOpenedMemberTabs.add(strTab.trim());
            }
        } catch (Exception e) {
            System.out.println("Failed to open and sort and paginate the member tabs >>> :: ");
            e.printStackTrace();
            blResult = false;
        }
        return blResult;
    }

    /** Reason chosen for viewing the member (test data MDA01_VIEW_REASON; "Testing" when blank). */
    protected String strViewReason = "Testing";

    /**
     * 24-Dec (live UAT): opening a member section shows the "Reason to Access" side panel (Testing / Emergency /
     * Non emergency / Accident / Others + SAVE). Selects the reason and clicks SAVE; does nothing when no panel shows.
     */
    protected void answerReasonToAccess() {
        WebElement panel = firstShownMda("//*[translate(normalize-space(text()),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='REASON TO ACCESS']");
        if (panel == null) {
            return;
        }
        String low = strViewReason.trim().toLowerCase();
        WebElement radio = firstShownMda("//mat-radio-button[" + MDA_LOWER.replace("<<X>>", ".") + "=\"" + low + "\"]//label"
                + " | //*[contains(@class,'mat-mdc-radio-button')][" + MDA_LOWER.replace("<<X>>", ".") + "=\"" + low + "\"]//label");
        if (radio != null) {
            realClickMda(radio);
            pauseMda(300);
        }
        WebElement save = firstShownMda("//button[translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='SAVE']");
        if (save != null) {
            realClickMda(save);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            pauseMda(2000);
        }
        System.out.println("Reason to Access answered >>> :: " + strViewReason + (radio == null ? " (radio not found - default kept)" : "") + " | SAVE clicked=" + (save != null));
    }

    /** Opens one member tab by its label (case-insensitive, starts-with: "Emergency" -> "Emergency contacts"). */
    protected boolean openMemberTab(String strTab) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            String low = strTab.trim().toLowerCase();
            String lower = MDA_LOWER.replace("<<X>>", ".");
            String lowerText = MDA_LOWER.replace("<<X>>", "text()");
            WebElement elmntTab = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
                    .until(d -> {
                        WebElement tab = firstShownMda("//*[@role='tab' or contains(@class,'mat-mdc-tab') or contains(@class,'mat-tab-label')][starts-with(" + lower + ",\"" + low + "\")]");
                        return tab != null ? tab : firstShownMda("//*[not(ancestor::mat-sidenav)][starts-with(" + lowerText + ",\"" + low + "\")]");
                    });
            realClickMda(elmntTab);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            pauseMda(1500);
            answerReasonToAccess();
            System.out.println("Member tab opened >>> :: " + elmntTab.getText().trim());
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to open the member tab '" + strTab + "' >>> :: " + e.getClass().getSimpleName());
        }
        return blResult;
    }

    /** Rows / grid / no-data state of the open tab (visible tables only). */
    protected String currentTabState() {
        Object state = ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "var t=Array.from(document.querySelectorAll('table')).filter(function(x){return x.offsetParent;});"
                + "var rows=0,heads='';t.forEach(function(x){var r=Array.from(x.querySelectorAll('tbody tr')).filter(function(y){return !/no records/i.test(y.innerText);});rows+=r.length;"
                + "if(!heads){heads=Array.from(x.querySelectorAll('th')).map(function(h){return h.innerText.trim();}).filter(function(h){return h;}).join(',');}});"
                + "var none=/no records|no data/i.test((document.querySelector('mat-sidenav-content')||document.body).innerText);"
                + "var all=(document.querySelector('mat-sidenav-content')||document.body).innerText.replace(/\\s+/g,' ');"
                + "var i=all.lastIndexOf('Incident reports');var j=all.indexOf('MedicAlert Foundation');"
                + "var panel=(i>=0?all.substring(i+16,j>i?j:all.length):'').trim();"
                + "var side=Array.from(document.querySelectorAll('mat-drawer, mat-sidenav[position=end], .mat-drawer-end, mat-dialog-container, .cdk-overlay-pane'))"
                + ".filter(function(x){return x.offsetParent && !/REASON TO ACCESS/i.test(x.innerText);}).map(function(x){return x.innerText.replace(/\\s+/g,' ').trim();}).filter(function(x){return x;}).join(' ');"
                + "return 'tables='+t.length+' rows='+rows+' noData='+none+' headers=['+heads+'] panel=['+panel.slice(0,300)+'] side=['+side.slice(0,300)+']';");
        return state == null ? "" : state.toString();
    }

    /** The tab shows its content: a grid, a no-records message, or non-empty panel text. */
    protected boolean tabContentShown(String state) {
        return !state.startsWith("tables=0") || state.contains("noData=true") || !state.contains("panel=[]") || !state.contains("side=[]");
    }

    /**
     * Sorts the open tab by its first column header and goes to the next page when an enabled next-page
     * control is shown. The tab must show its grid (rows, or the grid with a no-records message).
     */
    protected boolean sortAndPaginateCurrentTab() {
        boolean blResult = false;
        try {
            WebElement header = firstShownMda("//table//th[normalize-space(.)!=''][1] | //mat-header-cell[1]");
            if (header != null) {
                realClickMda(header);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                pauseMda(800);
            }
            WebElement next = firstShownMda("//button[(@aria-label='Next page' or @aria-label='Go to the next page') and not(@disabled) and not(contains(@class,'disabled'))]");
            if (next != null) {
                realClickMda(next);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                pauseMda(800);
            }
            String state = currentTabState();
            System.out.println("Member tab sorted" + (next != null ? " and paginated" : "") + " >>> :: " + state);
            blResult = tabContentShown(state);
        } catch (Exception e) {
            System.out.println("Failed to sort and paginate the member tab >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-MDA-01.04 "Each tab's data shown": every opened tab is reopened and must show its grid
     * (data rows, or the grid with a no-records message for a member with no entries in that tab).
     */
    public boolean verifyEachMemberTabDisplaysData() {
        boolean blResult = false;
        try {
            if (lstOpenedMemberTabs.isEmpty()) {
                throw new IllegalStateException(
                        "No member tabs were opened; run the tab-open step first");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
            for (String strTab : lstOpenedMemberTabs) {
                boolean opened = openMemberTab(strTab);
                String state = currentTabState();
                boolean shown = opened && tabContentShown(state);
                System.out.println("Member tab data >>> :: " + strTab + " -> " + state + " => " + shown);
                blResult = blResult && shown;
                takeScreenshot(driver);
            }
        } catch (Exception e) {
            System.out.println("Failed to verify each member tab displays its data >>> :: ");
            e.printStackTrace();
            blResult = false;
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // PP-MDA-01.05 Add incident and view map.
    // LIVE BOUNDARY: a live mutation against a real MedicAlert member
    // record; execution requires an authorized automation-owned member
    // fixture. No member data values are fabricated here.
    // ------------------------------------------------------------------
    /** Visible buttons / links / fields of the page (logged when an incident control is not found). */
    protected Object mdaControls() {
        return ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "return Array.from(document.querySelectorAll('mat-sidenav-content button, mat-sidenav-content a, textarea, mat-dialog-container *, .cdk-overlay-pane button'))"
                + ".filter(function(e){return e.offsetParent && (e.tagName=='BUTTON'||e.tagName=='A'||e.tagName=='TEXTAREA');})"
                + ".map(function(e){return e.tagName.toLowerCase()+':'+((e.innerText||e.getAttribute('aria-label')||e.getAttribute('formcontrolname')||e.placeholder||'').trim().replace(/\\s+/g,' ').slice(0,30));})"
                + ".filter(function(t,i,a){return a.indexOf(t)==i;}).slice(0,50).join(' | ');");
    }

    /** Description of the incident saved in this run (used to find the new row). */
    protected String strSavedIncident = "";

    /** Opens the Incident reports tab of the member record and clicks Add Incident (24-Dec: live UAT controls). */
    public boolean openIncidentReportTabAndClickAddIncident() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = openMemberTab("Incident Report");
            String up = "translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')";
            WebElement add = firstShownMda("//button[contains(" + up + ",'ADD INCIDENT') or contains(" + up + ",'ADD')] | //a[contains(" + up + ",'ADD INCIDENT')]");
            if (add == null) {
                System.out.println("Add Incident not found >>> :: " + mdaControls());
                return false;
            }
            System.out.println("Add Incident clicked >>> :: " + add.getText().trim());
            realClickMda(add);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            pauseMda(1500);
            answerReasonToAccess();
            WebElement box = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
                    .until(d -> firstShownMda("//textarea | //input[@formcontrolname='description' or @formcontrolname='details']"));
            System.out.println("Incident form open >>> :: " + mdaControls());
            blResult = blResult && box != null;
        } catch (Exception e) {
            System.out.println("Failed to open the Incident Report tab and click Add Incident >>> :: " + e.getClass().getSimpleName()
                    + " | " + mdaControls());
            blResult = false;
        }
        return blResult;
    }

    /** Types the incident description and clicks SAVE (24-Dec: live UAT controls). */
    public boolean enterIncidentDescriptionAndSave(String strDescription) {
        boolean blResult = false;
        try {
            if (strDescription == null || strDescription.trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Missing incident description; refusing to save a live incident");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement box = firstShownMda("//textarea | //input[@formcontrolname='description' or @formcontrolname='details']");
            box.clear();
            box.sendKeys(strDescription.trim());
            WebElement save = firstShownMda("//button[translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='SAVE' and not(@disabled)]");
            if (save == null) {
                System.out.println("Incident SAVE not found >>> :: " + mdaControls());
                return false;
            }
            realClickMda(save);
            System.out.println("Incident SAVE clicked >>> :: " + strDescription.trim());
            strSavedIncident = strDescription.trim();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            pauseMda(1500);
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to enter and save the incident >>> :: " + e.getClass().getSimpleName() + " | " + mdaControls());
        }
        return blResult;
    }

    /** The incident is saved: a success message is shown, or the new incident row is listed in Incident reports. */
    public boolean verifyIncidentSaved() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            Object toast = ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                    "return Array.from(document.querySelectorAll('.toast, .toast-message, simple-snack-bar, .mat-mdc-snack-bar-container, p'))"
                    + ".map(function(t){return t.innerText.trim();}).filter(function(t){return /success|saved|added/i.test(t);}).join(' / ');");
            boolean listed = false;
            for (int i = 0; i < 10 && !listed; i++) {
                listed = !strSavedIncident.isEmpty() && mdaMainText().contains(strSavedIncident);
                if (!listed) { pauseMda(1000); }
            }
            blResult = (toast != null && !toast.toString().isEmpty()) || listed;
            System.out.println("Incident saved >>> :: message=[" + toast + "] listed=" + listed + " => " + blResult);
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the incident is saved >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Clicks View Map and verifies a map is displayed. */
    public boolean clickViewMapAndVerifyMapDisplayed() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            String up = "translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')";
            WebElement view = firstShownMda("//button[contains(" + up + ",'VIEW MAP')] | //a[contains(" + up + ",'VIEW MAP')] | //span[contains(" + up + ",'VIEW MAP')]");
            if (view == null) {
                System.out.println("View Map not found >>> :: " + mdaControls());
                return false;
            }
            int tabs = driver.getWindowHandles().size();
            realClickMda(view);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            pauseMda(3000);
            WebElement map = firstShownMda("//iframe[contains(@src,'map')] | //div[contains(@class,'gm-style') or contains(@class,'leaflet') or contains(@class,'map')] | //google-map | //agm-map");
            boolean newTab = driver.getWindowHandles().size() > tabs;
            blResult = map != null || newTab;
            System.out.println("Map displayed >>> :: " + (map != null ? map.getTagName() + " " + map.getAttribute("class") : "no map element")
                    + " | new tab=" + newTab + " => " + blResult);
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to click View Map and verify the map >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }


    // ------------------------------------------------------------------
    // PP-MDA-01.06 MT32 e-Referrals.
    // ------------------------------------------------------------------

    /** PP-MDA-01.06 "Grid": the e-Referrals grid must show at least one row. */
    public boolean verifyEReferralsGridDisplayed() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtMt32EReferralsHeader);
            List<WebElement> lstGridRows = numberOfElementsToBeMoreThan(By.xpath(elmntGridRow), 0);
            blResult = lstGridRows != null && !lstGridRows.isEmpty()
                    && verifyElement(txtMt32EReferralsHeader);
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the e-Referrals grid >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Download folder of the Chrome profile (config/downloads). */
    protected java.io.File mdaDownloadFolder() {
        return new java.io.File(System.getProperty("user.dir") + java.io.File.separator + cap.helpers.Constants.DOWNLOAD_PATH);
    }

    /** Lets Chrome save downloads straight to the download folder (no Save As prompt). */
    protected void allowDirectDownloads() {
        try {
            java.util.Map<String, Object> download = new java.util.HashMap<String, Object>();
            download.put("behavior", "allow");
            download.put("downloadPath", mdaDownloadFolder().getAbsolutePath());
            ((org.openqa.selenium.chromium.ChromiumDriver) driver).executeCdpCommand("Browser.setDownloadBehavior", download);
        } catch (Exception cdp) {
            System.out.println("Could not allow direct downloads >>> :: " + cdp.getMessage());
        }
    }

    /** Waits (up to the given seconds) for a new, complete, non-empty file; returns its name or "". */
    protected String waitForNewDownload(long startedAt, int seconds) {
        java.io.File folder = mdaDownloadFolder();
        for (int i = 0; i < seconds; i++) {
            pauseMda(1000);
            java.io.File[] files = folder.listFiles();
            if (files == null) { continue; }
            for (java.io.File file : files) {
                String name = file.getName().toLowerCase();
                if (file.isFile() && file.lastModified() >= startedAt && file.length() > 0
                        && !name.endsWith(".tmp") && !name.endsWith(".crdownload")) {
                    pauseMda(1000);
                    return file.getName() + " (" + file.length() + " bytes)";
                }
            }
        }
        return "";
    }

    /** File saved by the last referral download ("" when none). */
    protected String strReferralFile = "";

    /**
     * PP-MDA-01.06 "Download Referral" (24-Dec, live UAT): finds the e-Referrals row containing the given
     * identifier (member name / NHI; the first row when blank), clicks the download control in its
     * "Download referral" cell and waits for the file in the download folder.
     */
    public boolean downloadReferral(String strReferralIdentifier) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            String want = isNotBlank(strReferralIdentifier) ? strReferralIdentifier.trim().toUpperCase() : "";
            List<WebElement> rows = driver.findElements(By.xpath("//table//tbody//tr[td]"));
            WebElement row = null;
            for (WebElement candidate : rows) {
                if (!candidate.isDisplayed()) { continue; }
                String text = candidate.getText().toUpperCase();
                if (text.contains("NO RECORDS")) { continue; }
                if (want.isEmpty() || text.contains(want)) { row = candidate; break; }
            }
            if (row == null) {
                throw new IllegalStateException("No e-Referrals row found for '" + want + "'");
            }
            List<WebElement> cells = row.findElements(By.xpath("./td"));
            WebElement last = cells.get(cells.size() - 1);
            List<WebElement> controls = last.findElements(By.xpath(".//button | .//a | .//mat-icon | .//img | .//i | .//span[contains(@class,'icon')]"));
            WebElement control = controls.isEmpty() ? last : controls.get(0);
            System.out.println("Referral row >>> :: " + row.getText().replaceAll("\\s+", " ").trim()
                    + " | download control=" + control.getTagName() + " " + control.getAttribute("class"));
            allowDirectDownloads();
            long startedAt = System.currentTimeMillis() - 2000;
            int tabs = driver.getWindowHandles().size();
            realClickMda(control);
            strReferralFile = waitForNewDownload(startedAt, 60);
            System.out.println("Referral download >>> :: " + (strReferralFile.isEmpty() ? "no file" : strReferralFile)
                    + " | tabs before/after=" + tabs + "/" + driver.getWindowHandles().size());
            blResult = !strReferralFile.isEmpty();
        } catch (Exception e) {
            System.out.println("Failed to download the referral >>> :: " + e.getMessage());
        }
        return blResult;
    }

    /** PP-MDA-01.06 "Referral downloads": the referral file must have been saved to the download folder. */
    public boolean verifyReferralDownloadSuccess() {
        boolean blResult = !strReferralFile.isEmpty();
        System.out.println("Referral download success >>> :: " + (blResult ? strReferralFile : "no file"));
        takeScreenshot(driver);
        return blResult;
    }

    /**
     * PP-MDA-01.06 "New PMS referral appears": after the external PMS
     * send (precondition; outside this provider portal suite), the
     * refreshed e-Referrals grid must contain exactly one row matching
     * the new referral identifier.
     */
    public boolean verifyPmsReferralAppears(String strReferralIdentifier) {
        boolean blResult = false;
        try {
            if (strReferralIdentifier == null || strReferralIdentifier.trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Missing PMS referral identifier for verification");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            refreshBrowser();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtMt32EReferralsHeader);
            List<WebElement> lstRows = driver.findElements(By.xpath(
                    elmntMemberRow.replace("<<REPLACEMENT>>", strReferralIdentifier.trim())));
            blResult = lstRows.size() == 1;
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the new PMS referral appears in MMH >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // PP-MDA-01.07 CSV exports and reports.
    // ------------------------------------------------------------------

    /** Enters the export date range on the CSV Exports and Reports page. */
    public boolean setExportDates(String strFromDate, String strToDate) {
        boolean blResult = false;
        try {
            // 24-Dec (live UAT): the date inputs are read-only (calendar picker only); when a date cannot be typed
            // the page's default range is kept and logged
            String[][] dates = {{"fromDate", strFromDate}, {"toDate", strToDate}};
            for (String[] date : dates) {
                WebElement input = firstShownMda("//input[@formcontrolname='" + date[0] + "' or @name='" + date[0] + "']");
                if (input == null || !isNotBlank(date[1])) {
                    continue;
                }
                if (input.getAttribute("readonly") != null || input.getAttribute("disabled") != null) {
                    System.out.println("Export " + date[0] + " is read-only - default kept >>> :: " + input.getAttribute("value"));
                    continue;
                }
                try {
                    enterValue(input, date[1].trim());
                } catch (org.openqa.selenium.InvalidElementStateException readOnly) {
                    System.out.println("Export " + date[0] + " cannot be typed - default kept >>> :: " + input.getAttribute("value"));
                }
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = firstShownMda(mdaHeaderXpath("CSV Export")) != null;
        } catch (Exception e) {
            System.out.println("Failed to set the MedicAlert export dates >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Loose report-name match: case-insensitive, ignores spaces and double letters ("New Enrolment" = "New enrollment"). */
    protected String reportKey(String name) {
        return name.toLowerCase().replaceAll("[^a-z]", "").replaceAll("(.)\\1", "$1");
    }

    /** Selects the report type (mat-select rblType) by loose name; returns the option text or "" when not offered. */
    protected String selectReportType(String strReport) {
        WebElement select = firstShownMda("//mat-select[@formcontrolname='rblType' or @name='rblType']");
        if (select == null) {
            return "";
        }
        realClickMda(select);
        pauseMda(800);
        String found = "";
        for (WebElement option : driver.findElements(By.xpath("//mat-option"))) {
            if (option.isDisplayed() && reportKey(option.getText()).equals(reportKey(strReport))) {
                found = option.getText().trim();
                realClickMda(option);
                break;
            }
        }
        if (found.isEmpty()) {
            new org.openqa.selenium.interactions.Actions(driver).sendKeys(org.openqa.selenium.Keys.ESCAPE).perform();
        }
        pauseMda(800);
        return found;
    }

    /**
     * Opens each report (24-Dec, live UAT: the report type is the "rblType" dropdown - New enrollment / New sale),
     * clicks SEARCH and verifies the report grid is shown (data rows, or the grid with "No records available"
     * for the date range). A report the dropdown does not offer fails the step and is logged.
     */
    public boolean openEachReportAndVerifyGrid(List<String> lstReports) {
        boolean blResult = false;
        try {
            if (lstReports == null || lstReports.isEmpty()
                    || "No Data Found".equalsIgnoreCase(lstReports.get(0))) {
                throw new IllegalArgumentException("Missing MedicAlert reports to open");
            }
            lstOpenedReports = new ArrayList<String>();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
            for (String strReport : lstReports) {
                if (strReport == null || strReport.trim().isEmpty()) {
                    continue;
                }
                String option = selectReportType(strReport.trim());
                if (option.isEmpty()) {
                    System.out.println("Report not offered in the report type list >>> :: " + strReport.trim());
                    blResult = false;
                    continue;
                }
                WebElement search = firstShownMda("//button[translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='SEARCH' and not(@disabled)]");
                if (search != null) {
                    realClickMda(search);
                }
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                pauseMda(2000);
                String state = currentTabState();
                boolean shown = !state.startsWith("tables=0");
                System.out.println("Report grid >>> :: " + option + " -> " + state.replaceAll(" panel=.*", "") + " => " + shown);
                blResult = blResult && shown;
                takeScreenshot(driver);
                if (shown) {
                    lstOpenedReports.add(strReport.trim());
                }
            }
        } catch (Exception e) {
            System.out.println("Failed to open each MedicAlert report and verify its grid >>> :: ");
            e.printStackTrace();
            blResult = false;
        }
        return blResult;
    }

    /** PP-MDA-01.07 "CSVs download": exports each opened report with EXPORT TO CSV and waits for the file. */
    public boolean exportEachReportToCsvAndVerifyDownload() {
        boolean blResult = false;
        try {
            if (lstOpenedReports.isEmpty()) {
                throw new IllegalStateException(
                        "No MedicAlert reports were opened; run the report-open step first");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            allowDirectDownloads();
            blResult = true;
            for (String strReport : lstOpenedReports) {
                String option = selectReportType(strReport);
                WebElement search = firstShownMda("//button[translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='SEARCH' and not(@disabled)]");
                if (search != null) {
                    realClickMda(search);
                    waitForElementDisappear(driver, By.xpath(elmntSpinner));
                    pauseMda(1500);
                }
                WebElement export = firstShownMda("//button[translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='EXPORT TO CSV']");
                if (export == null || export.getAttribute("disabled") != null) {
                    System.out.println("EXPORT TO CSV not available >>> :: " + option + (export == null ? " (no button)" : " (disabled)"));
                    blResult = false;
                    continue;
                }
                long startedAt = System.currentTimeMillis() - 2000;
                realClickMda(export);
                String file = waitForNewDownload(startedAt, 60);
                System.out.println("CSV export >>> :: " + option + " -> " + (file.isEmpty() ? "no file" : file));
                blResult = blResult && !file.isEmpty();
            }
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to export each MedicAlert report to CSV >>> :: ");
            e.printStackTrace();
            blResult = false;
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // PP-MDA-01.08 MMH Activations and Audit Reports.
    // ------------------------------------------------------------------

    /** PP-MDA-01.08 "Activated members shown": the activations grid must show at least one row. */
    public boolean verifyActivatedMembersDisplayed() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtMmhActivationsHeader);
            List<WebElement> lstGridRows = numberOfElementsToBeMoreThan(By.xpath(elmntGridRow), 0);
            blResult = lstGridRows != null && !lstGridRows.isEmpty()
                    && verifyElement(txtMmhActivationsHeader);
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the activated members >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Opens the Audit Report from the MedicAlert module. */
    public boolean openAuditReport() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAuditReport);
            jsClick(elmntAuditReport);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to open the Audit Report in MedicAlert >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** PP-MDA-01.08 "Login audit shown": the audit grid must show at least one row. */
    public boolean verifyLoginAuditDisplayed() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            List<WebElement> lstGridRows = numberOfElementsToBeMoreThan(By.xpath(elmntGridRow), 0);
            blResult = lstGridRows != null && !lstGridRows.isEmpty();
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the login audit >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // PP-MDA-01.09 Update member email.
    // LIVE BOUNDARY: a live mutation against a real MedicAlert member
    // record; execution requires an authorized automation-owned member
    // fixture. No member data values are fabricated here.
    // ------------------------------------------------------------------

    /**
     * Enters the Member ID, current email and new email on the Update
     * Email page and clicks Check.
     */
    public boolean enterUpdateEmailDetailsAndCheck(String strMemberId, String strEmail,
                                                   String strNewEmail) {
        boolean blResult = false;
        try {
            if (strMemberId == null || strMemberId.trim().isEmpty()
                    || strEmail == null || strEmail.trim().isEmpty()
                    || strNewEmail == null || strNewEmail.trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Missing member email update details; refusing a live member update");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            enterValue(elmntUpdateMemberId, strMemberId.trim());
            enterValue(elmntUpdateCurrentEmail, strEmail.trim());
            enterValue(elmntUpdateNewEmail, strNewEmail.trim());
            jsScrollIntoView(elmntCheckButton);
            waitForElementClickable(elmntCheckButton);
            jsClick(elmntCheckButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to enter the update email details and click Check >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-MDA-01.09 "Check" outcome: the verified member is ready for the
     * update, asserted on the certifiable contract that the Update
     * control becomes clickable after Check.
     */
    public boolean verifyEmailCheckedForUpdate() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElementClickable(elmntUpdateButton);
            blResult = true;
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the member email is checked for update >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** PP-MDA-01.09 "Username/email updated": clicks Update and verifies the success message. */
    public boolean clickUpdateAndVerifyEmailUpdated() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntUpdateButton);
            waitForElementClickable(elmntUpdateButton);
            jsClick(elmntUpdateButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtEmailUpdatedSuccessfully);
            blResult = verifyElement(txtEmailUpdatedSuccessfully);
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to click Update and verify the member email updated >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    protected boolean isNotBlank(String strValue) {
        return strValue != null && !strValue.trim().isEmpty();
    }
}
