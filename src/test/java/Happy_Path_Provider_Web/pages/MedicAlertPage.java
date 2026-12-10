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

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Search Members')]")
    protected WebElement txtSearchMembersHeader;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'MT32 e-Referrals')]")
    protected WebElement elmntMt32EReferrals;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'MT32 e-Referrals')]")
    protected WebElement txtMt32EReferralsHeader;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'CSV Exports')]")
    protected WebElement elmntCsvExportsAndReports;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'CSV Exports')]")
    protected WebElement txtCsvExportsAndReportsHeader;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'MMH Activations')]")
    protected WebElement elmntMmhActivations;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'MMH Activations')]")
    protected WebElement txtMmhActivationsHeader;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Update Email')]")
    protected WebElement elmntUpdateEmail;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Update Email')]")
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
    // ------------------------------------------------------------------

    /** Opens the MedicAlert side menu, waits for the spinner to clear. */
    protected boolean openMedicAlertMenu() {
        boolean blResult = false;
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForElement(elmntMedicAlertMenu);
        jsClick(elmntMedicAlertMenu);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        blResult = true;
        return blResult;
    }

    /** Opens MedicAlert -> Search Members and verifies the page header. */
    public boolean navigateToMedicAlertSearchMembers() {
        boolean blResult = false;
        try {
            openMedicAlertMenu();
            waitForElement(elmntSearchMembers);
            jsClick(elmntSearchMembers);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtSearchMembersHeader);
            blResult = verifyElement(txtSearchMembersHeader);
        } catch (Exception e) {
            System.out.println("Failed to navigate to MedicAlert Search Members >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Opens MedicAlert -> MT32 e-Referrals and verifies the page header. */
    public boolean navigateToMt32EReferrals() {
        boolean blResult = false;
        try {
            openMedicAlertMenu();
            waitForElement(elmntMt32EReferrals);
            jsClick(elmntMt32EReferrals);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtMt32EReferralsHeader);
            blResult = verifyElement(txtMt32EReferralsHeader);
        } catch (Exception e) {
            System.out.println("Failed to navigate to MT32 e-Referrals >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Opens MedicAlert -> CSV Exports and Reports and verifies the page header. */
    public boolean navigateToCsvExportsAndReports() {
        boolean blResult = false;
        try {
            openMedicAlertMenu();
            waitForElement(elmntCsvExportsAndReports);
            jsClick(elmntCsvExportsAndReports);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtCsvExportsAndReportsHeader);
            blResult = verifyElement(txtCsvExportsAndReportsHeader);
        } catch (Exception e) {
            System.out.println("Failed to navigate to MedicAlert CSV Exports and Reports >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Opens MedicAlert -> MMH Activations and verifies the page header. */
    public boolean navigateToMmhActivations() {
        boolean blResult = false;
        try {
            openMedicAlertMenu();
            waitForElement(elmntMmhActivations);
            jsClick(elmntMmhActivations);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtMmhActivationsHeader);
            blResult = verifyElement(txtMmhActivationsHeader);
        } catch (Exception e) {
            System.out.println("Failed to navigate to MedicAlert MMH Activations >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Opens MedicAlert -> Update Email and verifies the page header. */
    public boolean navigateToUpdateEmail() {
        boolean blResult = false;
        try {
            openMedicAlertMenu();
            waitForElement(elmntUpdateEmail);
            jsClick(elmntUpdateEmail);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtUpdateEmailHeader);
            blResult = verifyElement(txtUpdateEmailHeader);
        } catch (Exception e) {
            System.out.println("Failed to navigate to MedicAlert Update Email >>> :: ");
            e.printStackTrace();
        }
        return blResult;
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
            waitForElement(elmntSearchBy);
            jsClick(elmntSearchBy);
            WebElement elmntOption = waitForElement(
                    By.xpath(elmntSelectOption.replace("<<REPLACEMENT>>", strSearchType)));
            jsClick(elmntOption);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            enterValue(elmntSearchValue, strValue);
            jsScrollIntoView(elmntSearchButton);
            waitForElementClickable(elmntSearchButton);
            jsClick(elmntSearchButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = verifyElement(txtSearchMembersHeader);
        } catch (Exception e) {
            System.out.println("Failed to run the MedicAlert member search >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-MDA-01.02 "Member found": the search results grid must contain
     * exactly one row matching the searched NHI.
     */
    public boolean verifyMemberFoundInSearchResults(String strNhi) {
        boolean blResult = false;
        try {
            if (strNhi == null || strNhi.trim().isEmpty()) {
                throw new IllegalArgumentException("Missing member NHI for verification");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            List<WebElement> lstRows = driver.findElements(
                    By.xpath(elmntMemberRow.replace("<<REPLACEMENT>>", strNhi.trim())));
            blResult = lstRows.size() == 1;
        } catch (Exception e) {
            System.out.println("Failed to verify the member found in the search results >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-MDA-01.01 "Select reason to view": opens the member row matching
     * the last searched value (exactly one match required) and selects the
     * reason for viewing the record.
     */
    public boolean selectReasonToViewMember(String strReason) {
        boolean blResult = false;
        try {
            if (strReason == null || strReason.trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Missing reason to view the member; refusing to open the record");
            }
            if (strLastMemberSearch == null || strLastMemberSearch.trim().isEmpty()) {
                throw new IllegalStateException(
                        "No member search value was resolved; refusing to open a member record");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            String strRow = elmntMemberRow.replace("<<REPLACEMENT>>", strLastMemberSearch);
            List<WebElement> lstRows = driver.findElements(By.xpath(strRow));
            if (lstRows.size() != 1) {
                throw new IllegalStateException("Exact-match guard failed for member '"
                        + strLastMemberSearch + "': expected exactly one matching row, found "
                        + lstRows.size() + "; refusing to open the record");
            }
            jsScrollIntoView(lstRows.get(0));
            jsClick(lstRows.get(0));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntViewReason);
            jsClick(elmntViewReason);
            WebElement elmntReasonOption = waitForElement(
                    By.xpath(elmntSelectOption.replace("<<REPLACEMENT>>", strReason.trim())));
            jsClick(elmntReasonOption);
            waitForElement(elmntViewButton);
            jsClick(elmntViewButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to select the reason to view the member >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-MDA-01.01 "Member record opens": the opened member record must
     * display the expected member identifier.
     */
    public boolean verifyMemberRecordOpens(String strVerifyIdentifier) {
        boolean blResult = false;
        try {
            if (strVerifyIdentifier == null || strVerifyIdentifier.trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Missing member identifier for the member-record verification");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntIdentifier = waitForElementFewSeconds(
                    By.xpath(elmntMemberRow.replace("<<REPLACEMENT>>", strVerifyIdentifier.trim())));
            waitForElement(elmntIdentifier);
            blResult = verifyElement(elmntIdentifier);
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

    /** Opens one member tab by its exact label. */
    protected boolean openMemberTab(String strTab) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntTab = waitForElement(
                    By.xpath(elmntMemberTab.replace("<<REPLACEMENT>>", strTab)));
            jsClick(elmntTab);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to open the member tab '" + strTab + "' >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Sorts the open tab by its first column header and paginates when
     * the paginator exposes an enabled next-page control; the tab must
     * still display its grid after the actions.
     */
    protected boolean sortAndPaginateCurrentTab() {
        boolean blResult = false;
        try {
            List<WebElement> lstHeaders = driver.findElements(By.xpath(elmntSortableHeader));
            if (!lstHeaders.isEmpty()) {
                jsClick(lstHeaders.get(0));
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
            }
            if (verifyElement(elmntPaginatorNext)) {
                jsClick(elmntPaginatorNext);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
            }
            List<WebElement> lstGridRows = numberOfElementsToBeMoreThan(By.xpath(elmntGridRow), 0);
            blResult = lstGridRows != null && !lstGridRows.isEmpty();
        } catch (Exception e) {
            System.out.println("Failed to sort and paginate the member tab >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-MDA-01.04 "Each tab's data shown": every opened tab is reopened
     * and must display at least one grid row.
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
                blResult = blResult && openMemberTab(strTab);
                List<WebElement> lstGridRows =
                        numberOfElementsToBeMoreThan(By.xpath(elmntGridRow), 0);
                blResult = blResult && lstGridRows != null && !lstGridRows.isEmpty();
                takeScreenshot(driver);
                if (!blResult) {
                    break;
                }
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

    /** Opens the Incident Report tab of the member record and clicks Add Incident. */
    public boolean openIncidentReportTabAndClickAddIncident() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = openMemberTab("Incident Report");
            waitForElement(elmntAddIncident);
            jsClick(elmntAddIncident);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntIncidentDescription);
            blResult = blResult && verifyElement(elmntIncidentDescription);
        } catch (Exception e) {
            System.out.println("Failed to open the Incident Report tab and click Add Incident >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Enters the incident description and saves the incident. */
    public boolean enterIncidentDescriptionAndSave(String strDescription) {
        boolean blResult = false;
        try {
            if (strDescription == null || strDescription.trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Missing incident description; refusing to save a live incident");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            enterValue(elmntIncidentDescription, strDescription.trim());
            jsScrollIntoView(elmntSaveButton);
            waitForElementClickable(elmntSaveButton);
            jsClick(elmntSaveButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to enter and save the incident >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** PP-MDA-01.05 "Incident saved": the incident save success message must be displayed. */
    public boolean verifyIncidentSaved() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtIncidentSavedSuccessfully);
            blResult = verifyElement(txtIncidentSavedSuccessfully);
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the incident is saved >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** PP-MDA-01.05 "Map shown": clicks View Map and verifies the map view is displayed. */
    public boolean clickViewMapAndVerifyMapDisplayed() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntViewMap);
            jsClick(elmntViewMap);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntMapView);
            blResult = verifyElement(elmntMapView);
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

    /**
     * PP-MDA-01.06 "Download Referral": downloads the referral whose row
     * matches the given referral identifier (exactly one match required).
     */
    public boolean downloadReferral(String strReferralIdentifier) {
        boolean blResult = false;
        try {
            if (strReferralIdentifier == null || strReferralIdentifier.trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Missing referral identifier; refusing to download");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            String strRow = elmntMemberRow.replace("<<REPLACEMENT>>", strReferralIdentifier.trim());
            List<WebElement> lstRows = driver.findElements(By.xpath(strRow));
            if (lstRows.size() != 1) {
                throw new IllegalStateException("Exact-match guard failed for referral '"
                        + strReferralIdentifier.trim() + "': expected exactly one matching row, found "
                        + lstRows.size() + "; refusing to download");
            }
            WebElement elmntRowDownload = lstRows.get(0)
                    .findElement(By.xpath(".//span[contains(text(),'Download Referral')]"));
            jsScrollIntoView(elmntRowDownload);
            jsClick(elmntRowDownload);
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to download the referral >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-MDA-01.06 "Referral downloads": asserted through the suite's
     * download-success indicator; no file-content assertion is fabricated.
     */
    public boolean verifyReferralDownloadSuccess() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtFileDownloadedSuccessfully);
            blResult = verifyElement(txtFileDownloadedSuccessfully);
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the referral download success >>> :: ");
            e.printStackTrace();
        }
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
            if (isNotBlank(strFromDate)) {
                enterValue(elmntExportFromDate, strFromDate.trim());
            }
            if (isNotBlank(strToDate)) {
                enterValue(elmntExportToDate, strToDate.trim());
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = verifyElement(txtCsvExportsAndReportsHeader);
        } catch (Exception e) {
            System.out.println("Failed to set the MedicAlert export dates >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Opens each named report section (New Enrolment / New Sale /
     * Donations) and verifies its grid is displayed. The report list is
     * stored for the follow-up CSV export loop.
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
                    blResult = false;
                    break;
                }
                waitForElement(By.xpath(elmntReportSection.replace(
                        "<<REPLACEMENT>>", strReport.trim())));
                WebElement elmntReport = driver.findElement(By.xpath(
                        elmntReportSection.replace("<<REPLACEMENT>>", strReport.trim())));
                jsClick(elmntReport);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                List<WebElement> lstGridRows =
                        numberOfElementsToBeMoreThan(By.xpath(elmntGridRow), 0);
                blResult = blResult && lstGridRows != null && !lstGridRows.isEmpty();
                takeScreenshot(driver);
                if (!blResult) {
                    break;
                }
                lstOpenedReports.add(strReport.trim());
            }
        } catch (Exception e) {
            System.out.println("Failed to open each MedicAlert report and verify its grid >>> :: ");
            e.printStackTrace();
            blResult = false;
        }
        return blResult;
    }

    /**
     * PP-MDA-01.07 "CSVs download": exports each opened report to CSV and
     * asserts the suite download-success indicator for every export; no
     * file-content assertion is fabricated.
     */
    public boolean exportEachReportToCsvAndVerifyDownload() {
        boolean blResult = false;
        try {
            if (lstOpenedReports.isEmpty()) {
                throw new IllegalStateException(
                        "No MedicAlert reports were opened; run the report-open step first");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
            for (String strReport : lstOpenedReports) {
                WebElement elmntReport = waitForElement(
                        By.xpath(elmntReportSection.replace("<<REPLACEMENT>>", strReport)));
                jsClick(elmntReport);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                jsScrollIntoView(elmntExportToCSV);
                waitForElementClickable(elmntExportToCSV);
                jsClick(elmntExportToCSV);
                waitForElement(txtFileDownloadedSuccessfully);
                blResult = blResult && verifyElement(txtFileDownloadedSuccessfully);
                if (!blResult) {
                    break;
                }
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
