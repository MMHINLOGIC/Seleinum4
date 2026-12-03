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

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Access Audit')]")
    protected WebElement txtAccessAuditHeader;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Manage SEHR Group')]")
    protected WebElement elmntManageSehrGroupMenu;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Manage SEHR Group')]")
    protected WebElement txtManageSehrGroupHeader;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Group Settings')]")
    protected WebElement elmntGroupSettingsMenu;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Group Settings')]")
    protected WebElement txtGroupSettingsHeader;

    // ------------------------------------------------------------------
    // PP-SEH-03.01 / PP-SEH-03.02 - Access Audit (search, clear, export).
    // ------------------------------------------------------------------

    // Search filters. Angular Material conventions; unverified.
    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='group']")
    protected WebElement elmntAuditGroupSelect;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='patientNameOrNHI']")
    protected WebElement elmntAuditPatient;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='fromDate']")
    protected WebElement elmntAuditFromDate;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='toDate']")
    protected WebElement elmntAuditToDate;

    // Double-quoted replacement keeps values containing an apostrophe valid.
    protected String elmntSelectOption = new StringBuilder()
            .append("//span[contains(text(),\"")
            .append("<<REPLACEMENT>>")
            .append("\")]").toString();

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Search')]")
    protected WebElement elmntAuditSearchButton;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Clear')]")
    protected WebElement elmntAuditClearButton;

    // Audit records grid rows (covers both table and mat-table variants).
    protected String elmntAuditGridRow = "//table//tbody//tr | //mat-table//mat-row";

    // Export control and download-success indicator. Convention mirrors
    // PaymentReportPage / MyHealthRecordsPage ("Export to Excel" +
    // "File downloaded successfully"); unverified on the provider SEHR pages.
    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Export to Excel')]")
    protected WebElement elmntAuditExportToExcel;

    @FindBy(how = How.XPATH, using = "//p[contains(text(),'File downloaded successfully')]")
    protected WebElement txtFileDownloadedSuccessfully;

    /**
     * Opens SEHR -> Access Audit and verifies the page header.
     */
    public boolean navigateToSehrAccessAudit() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntSehrMenu);
            waitForElement(elmntSehrMenu);
            jsClick(elmntSehrMenu);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAccessAuditMenu);
            jsClick(elmntAccessAuditMenu);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtAccessAuditHeader);
            blResult = verifyElement(txtAccessAuditHeader);
        } catch (Exception e) {
            System.out.println("Failed to navigate to SEHR Access Audit >>> :: ");
            e.printStackTrace();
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
            blResult = selectAuditFilter(elmntAuditGroupSelect, strGroup);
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
            waitForElementClickable(elmntAuditSearchButton);
            jsClick(elmntAuditSearchButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = blResult && verifyElement(txtAccessAuditHeader);
        } catch (Exception e) {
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
            blResult = verifyElement(txtAccessAuditHeader)
                    && elmntAuditPatient.getAttribute("value").trim().isEmpty()
                    && elmntAuditFromDate.getAttribute("value").trim().isEmpty()
                    && elmntAuditToDate.getAttribute("value").trim().isEmpty();
        } catch (Exception e) {
            System.out.println("Failed to verify the Access Audit filters are reset >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Clicks Export to Excel and waits for the download-success indicator.
     */
    public boolean exportAccessAuditToExcel() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntAuditExportToExcel);
            waitForElementClickable(elmntAuditExportToExcel);
            jsClick(elmntAuditExportToExcel);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtFileDownloadedSuccessfully);
            blResult = verifyElement(txtFileDownloadedSuccessfully);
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
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtFileDownloadedSuccessfully);
            blResult = verifyElement(txtFileDownloadedSuccessfully);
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
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntSehrMenu);
            waitForElement(elmntSehrMenu);
            jsClick(elmntSehrMenu);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntManageSehrGroupMenu);
            jsClick(elmntManageSehrGroupMenu);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtManageSehrGroupHeader);
            blResult = verifyElement(txtManageSehrGroupHeader);
        } catch (Exception e) {
            System.out.println("Failed to navigate to Manage SEHR Group >>> :: ");
            e.printStackTrace();
        }
        return blResult;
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
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntSehrMenu);
            waitForElement(elmntSehrMenu);
            jsClick(elmntSehrMenu);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntGroupSettingsMenu);
            jsClick(elmntGroupSettingsMenu);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtGroupSettingsHeader);
            blResult = verifyElement(txtGroupSettingsHeader);
        } catch (Exception e) {
            System.out.println("Failed to navigate to SEHR Group Settings >>> :: ");
            e.printStackTrace();
        }
        return blResult;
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
