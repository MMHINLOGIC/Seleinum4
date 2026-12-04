package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import java.util.List;

/**
 * Page object for the provider "Practice Directory" module.
 *
 * Owns PP-PRA-01.02 "Add new staff": add staff, enter details, languages and
 * locations, save, and confirm the new staff appears in the directory list.
 *
 * NAVIGATION NOTE: the "Setup Practice" entry and the Angular Material form
 * conventions below follow the verified pattern already used by
 * {@code ManageProvidersPage} (Setup Practice navigation) and
 * {@code SetupServicesPage} (Add-new form, mat-select dropdowns, Save button).
 * The specific "Practice Directory" submenu and "Add Staff" form-field
 * locators have NOT been certified against the live DOM: live discovery is
 * blocked by the two-step-verification login and the LIVE BOUNDARY that
 * prohibits creating staff during authoring. They remain execution-pending
 * and must be certified before a live run.
 */
public class PracticeDirectoryPage extends BasePage {

    public PracticeDirectoryPage(WebDriver driver) {
        super(driver);
    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Setup Practice')]")
    protected WebElement elmntSetupPracticeButton;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Practice Directory')]")
    protected WebElement elmntPracticeDirectoryButton;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Practice Directory')]")
    protected WebElement txtPracticeDirectoryHeader;

    // LIVE-CERTIFIED (target/diag-practice-directory.html): the Practice Directory
    // renders a Kendo grid; each practice row's "Add/Edit Staff" column holds a
    // text link <a class="link-text text-uppercase"> Add/Edit Staff</a> (note the
    // label is "Add/Edit Staff", NOT "Add Staff").
    @FindBy(how = How.XPATH, using = "//a[normalize-space()='Add/Edit Staff']")
    protected WebElement elmntAddStaffButton;

    // The add-staff form fields are declared in the LIVE-CERTIFIED block below
    // (Personal/Contact/Professional Details; see enterStaffDetails).

    // Shared generic controls used by the Location Info / Opening Hours /
    // Services / Facilities / Fees / Documents flows (PP-PRA-01.04-.09):
    // a page-level Save button and the staff edit form's email control.
    // Convention-based pending live certification of those flows.
    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Save')]/ancestor-or-self::button[1]")
    protected WebElement elmntSaveButton;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='Email']")
    protected WebElement elmntEmail;

    protected String strDropdownOption = new StringBuilder()
            .append("//span[contains(text(),'")
            .append("<<NAME>>")
            .append("')]").toString();

    protected String strStaffRow = new StringBuilder()
            .append("//td[contains(normalize-space(),'")
            .append("<<NAME>>")
            .append("')]").toString();

    public boolean navigateToPracticeDirectory() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntSetupPracticeButton);
            jsClick(elmntSetupPracticeButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntPracticeDirectoryButton);
            jsClick(elmntPracticeDirectoryButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtPracticeDirectoryHeader);
            blResult = verifyElement(txtPracticeDirectoryHeader);
        } catch (Exception e) {
            System.out.println("Failed to navigate to Practice Directory >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickAddStaff() {
        // LIVE-CERTIFIED (target/diag-add-edit-staff.html): the Practice Directory
        // grid's "Add/Edit Staff" row link opens the staff list page, which has
        // the real "Add Staff" button that opens the add form.
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAddStaffButton);
            jsClick(elmntAddStaffButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement addStaffButton = waitForElement(
                    By.xpath("//button[contains(normalize-space(.),'Add Staff')]"));
            jsScrollIntoView(addStaffButton);
            jsClick(addStaffButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to click Add Staff >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // PP-PRA-01.02 Add Staff flow.
    // LIVE-CERTIFIED from target/diag-add-staff-form.html: the form sections
    // are Personal/Contact/Professional Details with controls
    // formcontrolname='StaffName' (First Name), 'MiddleName', 'LastName',
    // 'PraticeLocation' (Practice, placeholder "Practice Location Name" — note
    // the framework's own typo), 'Designation', plus a required "Languages Known"
    // chip input; the submit button is a disabled-until-valid
    // <button ...><span class="mdc-button__label"> Add Staff </span></button>.
    // There is NO email or role field in the live form.
    // ------------------------------------------------------------------

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='StaffName']")
    protected WebElement elmntFirstName;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='MiddleName']")
    protected WebElement elmntMiddleName;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='LastName']")
    protected WebElement elmntLastName;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='PraticeLocation']")
    protected WebElement elmntPracticeLocation;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='Designation']")
    protected WebElement elmntDesignation;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='RegNo']")
    protected WebElement elmntRegistrationNumber;

    @FindBy(how = How.XPATH, using = "//button[.//span[normalize-space()='Add Staff']]")
    protected WebElement elmntAddStaffSubmitButton;

    /** The chip input of the required "Languages Known" section. */
    protected String strLanguagesKnownInput = new StringBuilder()
            .append("//p[contains(normalize-space(.),'Languages Known')]")
            .append("/following::input[1]").toString();

    /** LIVE-CERTIFIED: the Practice control is readonly and opens a picker on click. */
    public boolean openPracticeLocationPicker() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // The sticky header intercepts clicks on the field at the viewport
            // top (live-observed at y=14); center the field first.
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block: 'center'});", elmntPracticeLocation);
            waitForSeconds(1);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsClick(elmntPracticeLocation);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to open the Practice Location picker >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * LIVE-CERTIFIED (target/diag-location-picker.html + diag-add-staff-after-details.html):
     * the picker renders the practice locations as mat-checkbox list items whose
     * mdc-label text is the location name; clicking the label toggles the checkbox.
     * The panel is dismissed with a keyboard Escape through the Actions API —
     * keysInput performs a NATIVE element click first (BasePage:507), which the
     * sticky header intercepts at the viewport top (live-observed).
     */
    protected boolean selectPracticeLocationInForm(String strLocationName) {
        boolean blResult = false;
        try {
            openPracticeLocationPicker();
            String strLabel = "//mat-checkbox//label[contains(normalize-space(.),'"
                    + strLocationName.trim() + "')]";
            waitForElement(By.xpath(strLabel));
            jsClick(driver.findElement(By.xpath(strLabel)));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // Close the picker panel with a keyboard Escape (no element click).
            new org.openqa.selenium.interactions.Actions(driver)
                    .sendKeys(org.openqa.selenium.Keys.ESCAPE).perform();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to select the practice location in the Add Staff form >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean enterStaffDetails(List<String> lstDetails) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // Schema: 0 first name; 1 middle name (optional); 2 last name;
            // 3 practice location name; 4 designation (optional).
            // LIVE-OBSERVED: native clear()+sendKeys gets intercepted by the sticky
            // header when a field sits at the viewport top; enter every field
            // through the JavaScript path (jsEnterValue) instead.
            waitForElement(elmntFirstName);
            jsEnterValue(elmntFirstName, lstDetails.get(0));
            if (lstDetails.size() > 1 && lstDetails.get(1) != null && !lstDetails.get(1).trim().isEmpty()) {
                jsEnterValue(elmntMiddleName, lstDetails.get(1));
            }
            jsEnterValue(elmntLastName, lstDetails.get(2));
            blResult = true;
            if (lstDetails.size() > 3 && lstDetails.get(3) != null && !lstDetails.get(3).trim().isEmpty()) {
                blResult = selectPracticeLocationInForm(lstDetails.get(3)) && blResult;
            }
            if (lstDetails.size() > 4 && lstDetails.get(4) != null && !lstDetails.get(4).trim().isEmpty()) {
                jsEnterValue(elmntDesignation, lstDetails.get(4));
            }
            // LIVE-CERTIFIED: Registration Number is a required field; without it the
            // Add Staff submit button stays disabled.
            if (lstDetails.size() > 5 && lstDetails.get(5) != null && !lstDetails.get(5).trim().isEmpty()) {
                jsEnterValue(elmntRegistrationNumber, lstDetails.get(5));
            }
            // LIVE-CERTIFIED (diag dumps + runs): Gender is a REQUIRED mat-radio-group;
            // the submit stays disabled while it is ng-invalid. The native input is
            // VISUALLY HIDDEN by Angular Material, so no visibility wait can find
            // it — click the visible host first, verify the checked state, and
            // JS-click the hidden input as the fallback.
            if (lstDetails.size() > 6 && lstDetails.get(6) != null && !lstDetails.get(6).trim().isEmpty()) {
                By genderHost = By.xpath(
                        "//mat-radio-button[contains(normalize-space(.),'" + lstDetails.get(6).trim() + "')]");
                waitForPresenceOfElement(genderHost);
                jsClick(driver.findElement(genderHost));
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                WebElement host = driver.findElement(genderHost);
                if (!host.getAttribute("class").contains("mat-mdc-radio-checked")) {
                    System.out.println("Gender radio host click did not check it; JS-clicking the input >>> :: ");
                    WebElement input = driver.findElement(By.xpath(
                            "//mat-radio-button[contains(normalize-space(.),'" + lstDetails.get(6).trim()
                                    + "')]//input[@type='radio']"));
                    ((org.openqa.selenium.JavascriptExecutor) driver)
                            .executeScript("arguments[0].click();", input);
                    waitForElementDisappear(driver, By.xpath(elmntSpinner));
                }
                // LIVE-OBSERVED: the raw JS radio click runs outside Angular's
                // zone, so change detection never re-runs and the form keeps a
                // stale ng-invalid state with the submit disabled. A NATIVE
                // keystroke on a form field fires real events inside the zone
                // and forces the re-validation that enables the submit.
                if (elmntRegistrationNumber != null) {
                    keysInput(elmntRegistrationNumber, org.openqa.selenium.Keys.ARROW_RIGHT);
                } else if (elmntDesignation != null) {
                    keysInput(elmntDesignation, org.openqa.selenium.Keys.ARROW_RIGHT);
                }
            }
        } catch (Exception e) {
            System.out.println("Failed to enter staff details >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * LIVE-CERTIFIED (diag-add-staff-after-details.html): the "Languages Known"
     * section renders each language as a mat-checkbox with an mdc-label (e.g.
     * "English"); clicking the label toggles the checkbox. It is NOT a chip input.
     */
    public boolean selectStaffLanguages(List<String> lstLanguages) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            for (String strLanguage : lstLanguages) {
                if (strLanguage == null || strLanguage.trim().isEmpty()) {
                    continue;
                }
                String strLabel = "//mat-checkbox//label[contains(normalize-space(.),'"
                        + strLanguage.trim() + "')]";
                // LIVE-OBSERVED: after the Gender selection Angular re-renders the
                // form and the Languages section can stay visibility-hidden; wait
                // for PRESENCE (30s, load-tolerant) and click by label.
                waitForPresenceOfElement(By.xpath(strLabel));
                jsClick(driver.findElement(By.xpath(strLabel)));
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
            }
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to select staff languages >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectStaffLocations(List<String> lstLocations) {
        // LIVE-CERTIFIED: the live form has no separate locations multi-select;
        // the practice location is part of the details (PraticeLocation control).
        // Blank values are accepted as a no-op so the committed binding stays valid.
        if (lstLocations == null || lstLocations.stream().allMatch(v -> v == null || v.trim().isEmpty())) {
            System.out.println("No staff locations provided; the live form has no separate locations field >>> :: ");
            return true;
        }
        System.out.println("Staff locations list provided but the live form has no locations field >>> :: ");
        return false;
    }

    public boolean clickAddStaffSave() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // LIVE-OBSERVED: the form interactions run through JS clicks outside
            // Angular's zone; the submit's disabled binding can stay stale even
            // though every control is valid. A native VALUE-CHANGING keystroke
            // (space, then backspace) on a text field recomputes the form state
            // and enables the submit.
            try {
                keysInput(elmntRegistrationNumber, org.openqa.selenium.Keys.SPACE);
                keysInput(elmntRegistrationNumber, org.openqa.selenium.Keys.BACK_SPACE);
                waitForSeconds(1);
            } catch (Exception ignored) {
                // best-effort nudge; the wait below still applies
            }
            new org.openqa.selenium.support.ui.WebDriverWait(driver,
                    java.time.Duration.ofSeconds(30))
                    .until(org.openqa.selenium.support.ui.ExpectedConditions
                            .elementToBeClickable(elmntAddStaffSubmitButton));
            jsScrollIntoView(elmntAddStaffSubmitButton);
            jsClick(elmntAddStaffSubmitButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // The save may confirm with a toast and/or by returning to the staff
            // list; accept either (the exact toast text remains to be certified).
            try {
                waitForElementFewSeconds(By.xpath(
                        "//p[contains(text(),'Staff Added Successfully')]"
                                + " | //button[normalize-space(.)='BACK TO PRACTICE LIST']"
                                + " | //span[contains(normalize-space(.),'Staff Added Successfully')]"));
                blResult = true;
            } catch (Exception e) {
                System.out.println("Neither the success toast nor the staff list returned; save outcome unverified >>> :: ");
            }
        } catch (Exception e) {
            System.out.println("Failed to click Save on Add Staff >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean verifyNewStaffInList(String strIdentifier) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement staffRow = waitForElementFewSeconds(
                    By.xpath(strStaffRow.replace("<<NAME>>", strIdentifier)));
            waitForElement(staffRow);
            blResult = verifyElement(staffRow);
        } catch (Exception e) {
            System.out.println("Failed to verify new staff in Practice Directory list >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // PP-PRA-01.03 "Delete Staff" flow.
    //
    // LIVE BOUNDARY: deletion is destructive and only ever targets a dedicated
    // automation-owned staff fixture (the record created by PP-PRA-01.02).
    // The exact-match guard below fails BEFORE the Confirm popup is confirmed
    // when the target is missing, ambiguous, or not the automation-owned row.
    //
    // Locators follow the same Angular Material conventions as the add-staff
    // flow above (mat-table staff grid, row edit action, confirm popup) and
    // remain execution-pending live-DOM certification, like the rest of this
    // page.
    // ------------------------------------------------------------------

    /** The automation-owned staff identifier resolved during the Edit step; drives the delete guard. */
    private String targetStaffIdentifier;

    /** Exact-match staff row locator: exactly one row may match the identifier. */
    protected String strExactStaffRow = new StringBuilder()
            .append("//td[normalize-space()='")
            .append("<<NAME>>")
            .append("']").toString();

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Delete')]")
    protected WebElement elmntDeleteButton;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Confirm')]")
    protected WebElement elmntConfirmDeleteButton;

    public boolean navigateToPracticeDirectoryAddEditStaff() {
        boolean blResult = false;
        try {
            blResult = navigateToPracticeDirectory();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // The staff grid is the main Practice Directory listing.
            blResult = blResult && verifyElement(txtPracticeDirectoryHeader);
        } catch (Exception e) {
            System.out.println("Failed to navigate to Practice Directory Add/Edit Staff >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickEditForStaff(String staffIdentifier) {
        boolean blResult = false;
        try {
            if (staffIdentifier == null || staffIdentifier.trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Missing automation-owned staff identifier; refusing to edit/delete");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            String strRow = strExactStaffRow.replace("<<NAME>>", staffIdentifier.trim());
            List<WebElement> matchingRows = driver.findElements(By.xpath(strRow));
            if (matchingRows.size() != 1) {
                throw new IllegalStateException("Exact-match guard failed for staff '"
                        + staffIdentifier.trim() + "': expected exactly one matching row, found "
                        + matchingRows.size() + "; refusing to edit/delete");
            }
            targetStaffIdentifier = staffIdentifier.trim();
            WebElement rowAction = matchingRows.get(0)
                    .findElement(By.xpath(".//following-sibling::td//i | ./..//i[contains(@class,'edit')]"));
            jsScrollIntoView(rowAction);
            jsClick(rowAction);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to click Edit for the automation-owned staff >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickDeleteAndConfirm() {
        boolean blResult = false;
        try {
            if (targetStaffIdentifier == null || targetStaffIdentifier.trim().isEmpty()) {
                throw new IllegalStateException(
                        "No automation-owned staff target was resolved; refusing to delete");
            }
            // Re-run the exact-match ownership guard before the destructive action.
            List<WebElement> matchingRows = driver.findElements(
                    By.xpath(strExactStaffRow.replace("<<NAME>>", targetStaffIdentifier)));
            if (matchingRows.size() != 1) {
                throw new IllegalStateException("Ownership re-verification failed for staff '"
                        + targetStaffIdentifier + "': expected exactly one matching row, found "
                        + matchingRows.size() + "; failing before confirmation");
            }
            waitForElement(elmntDeleteButton);
            jsClick(elmntDeleteButton);
            waitForElement(elmntConfirmDeleteButton);
            jsClick(elmntConfirmDeleteButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to click Delete and Confirm for the automation-owned staff >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean verifyStaffNotDisplayed(String staffIdentifier) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = notVerifyElement(
                    By.xpath(strExactStaffRow.replace("<<NAME>>", staffIdentifier.trim())));
        } catch (Exception e) {
            System.out.println("Failed to verify the staff record disappeared from the list >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // PP-PRA-01.01 "Edit existing staff" flow.
    //
    // LIVE BOUNDARY: the edit only ever targets a dedicated automation-owned
    // staff fixture (the record created by PP-PRA-01.02) and relies on the
    // exact-match ownership guard of the Edit action: the target must
    // resolve exactly one row before the form is updated.
    //
    // Locators follow the same Angular Material conventions as the add-staff
    // flow above (formcontrolname inputs, span-text action buttons) and
    // remain execution-pending live-DOM certification, like the rest of this
    // page.
    // ------------------------------------------------------------------

    /** Generic file input used for the staff photo and document uploads. */
    @FindBy(how = How.XPATH, using = "//input[@type='file']")
    protected WebElement elmntFileUpload;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Update')]")
    protected WebElement elmntUpdateButton;

    @FindBy(how = How.XPATH, using = "//p[contains(text(),'Updated Successfully')]")
    protected WebElement txtUpdatedSuccessfully;

    /**
     * Updates the automation-owned staff opened through the Edit action.
     * Schema of {@code lstDetails}: firstName;lastName;email (ordered).
     */
    public boolean updateStaffDetailsAndPhoto(List<String> lstDetails, String strPhotoFileName) {
        boolean blResult = false;
        try {
            if (lstDetails == null || lstDetails.size() < 3
                    || "No Data Found".equalsIgnoreCase(lstDetails.get(0))) {
                throw new IllegalArgumentException(
                        "Edit staff details must contain firstName;lastName;email");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntFirstName);
            enterValue(elmntFirstName, lstDetails.get(0));
            enterValue(elmntLastName, lstDetails.get(1));
            enterValue(elmntEmail, lstDetails.get(2));
            if (strPhotoFileName != null && !strPhotoFileName.trim().isEmpty()) {
                elmntFileUpload.sendKeys(strImageDirectory + strPhotoFileName.trim());
            }
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to update the automation-owned staff details >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickEditStaffUpdate() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntUpdateButton);
            jsScrollIntoView(elmntUpdateButton);
            jsClick(elmntUpdateButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtUpdatedSuccessfully);
            blResult = verifyElement(txtUpdatedSuccessfully);
        } catch (Exception e) {
            System.out.println("Failed to click Update on the Edit Staff form >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Exact-match verification of the updated staff record: exactly one
     * staff row may display the updated identifier.
     */
    public boolean verifyUpdatedStaffInList(String strIdentifier) {
        boolean blResult = false;
        try {
            if (strIdentifier == null || strIdentifier.trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Missing updated staff identifier for verification");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            List<WebElement> matchingRows = driver.findElements(
                    By.xpath(strExactStaffRow.replace("<<NAME>>", strIdentifier.trim())));
            blResult = (matchingRows.size() == 1);
        } catch (Exception e) {
            System.out.println("Failed to verify the updated staff details in the list >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // PP-PRA-01.04 "Edit location info" flow (Location Info tab: photo,
    // address and contact fields). Convention-based Angular Material
    // locators; execution-pending live-DOM certification.
    // ------------------------------------------------------------------

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Location Info')]")
    protected WebElement elmntLocationInfoTab;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='address']")
    protected WebElement elmntLocationAddress;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='suburb']")
    protected WebElement elmntLocationSuburb;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='city']")
    protected WebElement elmntLocationCity;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='postCode']")
    protected WebElement elmntLocationPostCode;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='phoneNumber']")
    protected WebElement elmntLocationPhoneNumber;

    /**
     * Opens the Location Info tab and updates the location record.
     * Schema of {@code lstDetails}:
     * address;suburb;city;postCode;phoneNumber;email (ordered).
     */
    public boolean editLocationInfo(List<String> lstDetails, String strPhotoFileName) {
        boolean blResult = false;
        try {
            if (lstDetails == null || lstDetails.size() < 6
                    || "No Data Found".equalsIgnoreCase(lstDetails.get(0))) {
                throw new IllegalArgumentException(
                        "Location info must contain address;suburb;city;postCode;phoneNumber;email");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntLocationInfoTab);
            jsClick(elmntLocationInfoTab);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntLocationAddress);
            enterValue(elmntLocationAddress, lstDetails.get(0));
            enterValue(elmntLocationSuburb, lstDetails.get(1));
            enterValue(elmntLocationCity, lstDetails.get(2));
            enterValue(elmntLocationPostCode, lstDetails.get(3));
            enterValue(elmntLocationPhoneNumber, lstDetails.get(4));
            enterValue(elmntEmail, lstDetails.get(5));
            if (strPhotoFileName != null && !strPhotoFileName.trim().isEmpty()) {
                elmntFileUpload.sendKeys(strImageDirectory + strPhotoFileName.trim());
            }
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to edit the Location Info >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickLocationInfoSave() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntSaveButton);
            jsScrollIntoView(elmntSaveButton);
            jsClick(elmntSaveButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtUpdatedSuccessfully);
            blResult = verifyElement(txtUpdatedSuccessfully);
        } catch (Exception e) {
            System.out.println("Failed to click Save on the Location Info form >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Value-visibility locator for saved directory output fields. */
    protected String strDirectoryValueText = new StringBuilder()
            .append("//p[contains(normalize-space(),'")
            .append("<<VALUE>>")
            .append("')] | //td[contains(normalize-space(),'")
            .append("<<VALUE>>")
            .append("')]").toString();

    /**
     * Verifies the updated location values are shown in the directory output.
     * Schema of {@code lstVerifyValues}: semicolon list of expected visible texts.
     */
    public boolean verifyUpdatedLocationInfo(List<String> lstVerifyValues) {
        boolean blResult = false;
        try {
            blResult = verifyDirectoryValuesDisplayed(lstVerifyValues);
        } catch (Exception e) {
            System.out.println("Failed to verify the updated location info >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Shared verification: every expected value must be visible on the page. */
    protected boolean verifyDirectoryValuesDisplayed(List<String> lstExpectedValues) {
        boolean blResult = false;
        try {
            if (lstExpectedValues == null || lstExpectedValues.isEmpty()
                    || "No Data Found".equalsIgnoreCase(lstExpectedValues.get(0))) {
                throw new IllegalArgumentException(
                        "Missing expected directory values for verification");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
            for (String strExpected : lstExpectedValues) {
                if (strExpected == null || strExpected.trim().isEmpty()) {
                    blResult = false;
                    break;
                }
                WebElement valueElement = waitForElementFewSeconds(
                        By.xpath(strDirectoryValueText.replace("<<VALUE>>", strExpected.trim())));
                waitForElement(valueElement);
                blResult = blResult && verifyElement(valueElement);
            }
        } catch (Exception e) {
            System.out.println("Failed to verify the expected directory values >>> :: ");
            e.printStackTrace();
            blResult = false;
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // PP-PRA-01.05 "Opening hours" flow (Opening Hours tab: weekly
    // open/close times). Convention-based Angular Material locators;
    // execution-pending live-DOM certification.
    // ------------------------------------------------------------------

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Opening Hours')]")
    protected WebElement elmntOpeningHoursTab;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Edit')]")
    protected WebElement elmntEditButton;

    protected String strOpeningHoursField = new StringBuilder()
            .append("//input[@formcontrolname='")
            .append("<<DAY>>")
            .append("']").toString();

    protected String[] strOpeningHoursDays = {
            "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};

    /**
     * Opens the Opening Hours tab, clicks Edit and sets the weekly hours.
     * Schema of {@code lstHours}: MondayOpen;MondayClose;...;SundayClose
     * (14 ordered fields).
     */
    public boolean editOpeningHours(List<String> lstHours) {
        boolean blResult = false;
        try {
            if (lstHours == null || lstHours.size() != (strOpeningHoursDays.length * 2)
                    || "No Data Found".equalsIgnoreCase(lstHours.get(0))) {
                throw new IllegalArgumentException(
                        "Opening hours must contain <day>Open;<day>Close for all 7 days (14 fields)");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntOpeningHoursTab);
            jsClick(elmntOpeningHoursTab);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntEditButton);
            jsClick(elmntEditButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            int inFieldIndex = 0;
            for (String strDay : strOpeningHoursDays) {
                for (String strPart : new String[]{"Open", "Close"}) {
                    WebElement hoursField = waitForElement(
                            By.xpath(strOpeningHoursField.replace("<<DAY>>", strDay + strPart)));
                    enterValue(hoursField, lstHours.get(inFieldIndex));
                    inFieldIndex++;
                }
            }
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to set the Opening Hours >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickOpeningHoursSave() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntSaveButton);
            jsScrollIntoView(elmntSaveButton);
            jsClick(elmntSaveButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtUpdatedSuccessfully);
            blResult = verifyElement(txtUpdatedSuccessfully);
        } catch (Exception e) {
            System.out.println("Failed to click Save on the Opening Hours form >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Verifies the saved opening hours in the directory output.
     * Schema of {@code lstVerifyValues}: semicolon list of expected visible texts.
     */
    public boolean verifyOpeningHoursSaved(List<String> lstVerifyValues) {
        boolean blResult = false;
        try {
            blResult = verifyDirectoryValuesDisplayed(lstVerifyValues);
        } catch (Exception e) {
            System.out.println("Failed to verify the saved opening hours >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // PP-PRA-01.06 "Services" flow (Services tab -> Add Service: name,
    // description, sequence). LIVE BOUNDARY: the new service is authored
    // for a dedicated automation-owned fixture. Convention-based Angular
    // Material locators; execution-pending live-DOM certification.
    // ------------------------------------------------------------------

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Services')]")
    protected WebElement elmntServicesTab;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Add Service')]")
    protected WebElement elmntAddServiceButton;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='serviceName']")
    protected WebElement elmntServiceName;

    @FindBy(how = How.XPATH, using = "//textarea[@formcontrolname='serviceDescription']")
    protected WebElement elmntServiceDescription;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='sequence']")
    protected WebElement elmntServiceSequence;

    public boolean openServicesTabAndAddService() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntServicesTab);
            jsClick(elmntServicesTab);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAddServiceButton);
            jsClick(elmntAddServiceButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntServiceName);
            blResult = verifyElement(elmntServiceName);
        } catch (Exception e) {
            System.out.println("Failed to open the Services tab and click Add Service >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Enters the new service details.
     * Schema of {@code lstDetails}: serviceName;serviceDescription;sequence (ordered).
     */
    public boolean enterServiceDetails(List<String> lstDetails) {
        boolean blResult = false;
        try {
            if (lstDetails == null || lstDetails.size() < 3
                    || "No Data Found".equalsIgnoreCase(lstDetails.get(0))) {
                throw new IllegalArgumentException(
                        "Service details must contain serviceName;serviceDescription;sequence");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntServiceName);
            enterValue(elmntServiceName, lstDetails.get(0));
            enterValue(elmntServiceDescription, lstDetails.get(1));
            enterValue(elmntServiceSequence, lstDetails.get(2));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to enter the service details >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickServiceSave() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntSaveButton);
            jsScrollIntoView(elmntSaveButton);
            jsClick(elmntSaveButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtUpdatedSuccessfully);
            blResult = verifyElement(txtUpdatedSuccessfully);
        } catch (Exception e) {
            System.out.println("Failed to click Save on the Add Service form >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    protected String strServiceRow = new StringBuilder()
            .append("//td[contains(normalize-space(),'")
            .append("<<NAME>>")
            .append("')]").toString();

    public boolean verifyServiceListed(String strServiceName) {
        boolean blResult = false;
        try {
            if (strServiceName == null || strServiceName.trim().isEmpty()) {
                throw new IllegalArgumentException("Missing service name for verification");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement serviceRow = waitForElementFewSeconds(
                    By.xpath(strServiceRow.replace("<<NAME>>", strServiceName.trim())));
            waitForElement(serviceRow);
            blResult = verifyElement(serviceRow);
        } catch (Exception e) {
            System.out.println("Failed to verify the service is listed >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // PP-PRA-01.07 "Facilities" flow (Facility tab -> select facilities ->
    // Save). Convention-based Angular Material mat-checkbox locators;
    // execution-pending live-DOM certification.
    // ------------------------------------------------------------------

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Facility')]")
    protected WebElement elmntFacilityTab;

    protected String strFacilityCheckbox = new StringBuilder()
            .append("//mat-checkbox[.//span[contains(text(),'")
            .append("<<NAME>>")
            .append("')]]").toString();

    /**
     * Opens the Facility tab and selects the given facilities.
     * Schema of {@code lstFacilities}: semicolon list of facility names.
     */
    public boolean selectFacilities(List<String> lstFacilities) {
        boolean blResult = false;
        try {
            if (lstFacilities == null || lstFacilities.isEmpty()
                    || "No Data Found".equalsIgnoreCase(lstFacilities.get(0))) {
                throw new IllegalArgumentException("Missing facilities to select");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntFacilityTab);
            jsClick(elmntFacilityTab);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            for (String strFacility : lstFacilities) {
                if (strFacility == null || strFacility.trim().isEmpty()) {
                    throw new IllegalArgumentException("Empty facility name in the data list");
                }
                WebElement facilityCheckbox = waitForElement(
                        By.xpath(strFacilityCheckbox.replace("<<NAME>>", strFacility.trim())));
                jsScrollIntoView(facilityCheckbox);
                jsClick(facilityCheckbox);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
            }
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to select the facilities >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickFacilitySave() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntSaveButton);
            jsScrollIntoView(elmntSaveButton);
            jsClick(elmntSaveButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtUpdatedSuccessfully);
            blResult = verifyElement(txtUpdatedSuccessfully);
        } catch (Exception e) {
            System.out.println("Failed to click Save on the Facility form >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Verifies each selected facility is displayed on the Facility tab after
     * the save. Schema of {@code lstFacilities}: semicolon list of facility names.
     */
    public boolean verifyFacilitiesSaved(List<String> lstFacilities) {
        boolean blResult = false;
        try {
            if (lstFacilities == null || lstFacilities.isEmpty()
                    || "No Data Found".equalsIgnoreCase(lstFacilities.get(0))) {
                throw new IllegalArgumentException("Missing facilities for verification");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntFacilityTab);
            jsClick(elmntFacilityTab);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
            for (String strFacility : lstFacilities) {
                WebElement facilityCheckbox = waitForElementFewSeconds(
                        By.xpath(strFacilityCheckbox.replace("<<NAME>>", strFacility.trim())));
                waitForElement(facilityCheckbox);
                blResult = blResult && verifyElement(facilityCheckbox);
            }
        } catch (Exception e) {
            System.out.println("Failed to verify the saved facilities >>> :: ");
            e.printStackTrace();
            blResult = false;
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // PP-PRA-01.08 "Fees" flow (Fees tab -> Fees and Online Fees).
    //
    // Provisional fee schema (documented in the pra01-rest batch report):
    // appointment type x patient type. The weekday/weekend,
    // business/after-hours and ACC/CSC/HUHC/ACC+CSC funding-type dimensions
    // of the manual matrix are pending live DOM certification of the Fees
    // tab form. Convention-based Angular Material locators;
    // execution-pending live-DOM certification.
    // ------------------------------------------------------------------

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Fees')]")
    protected WebElement elmntFeesTab;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Online Fees')]")
    protected WebElement elmntOnlineFeesSection;

    protected String strFeeField = new StringBuilder()
            .append("//input[@formcontrolname='")
            .append("<<NAME>>")
            .append("']").toString();

    protected String[] strFeeFieldNames = {
            "inClinicRegistered", "videoRegistered", "phoneRegistered",
            "inClinicCasual", "videoCasual", "phoneCasual"};

    /**
     * Opens the Fees tab and enters the in-clinic fee structure.
     * Schema of {@code lstFees}: inClinicRegistered;videoRegistered;
     * phoneRegistered;inClinicCasual;videoCasual;phoneCasual (ordered).
     */
    public boolean addFeeStructure(List<String> lstFees) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntFeesTab);
            jsClick(elmntFeesTab);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = enterFeeFields(lstFees);
        } catch (Exception e) {
            System.out.println("Failed to add the fee structure >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Enters the Online Fees structure in the Online Fees section.
     * Schema of {@code lstFees}: same ordered 6-field schema as
     * {@link #addFeeStructure(List)}.
     */
    public boolean addOnlineFeeStructure(List<String> lstFees) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntOnlineFeesSection);
            jsClick(elmntOnlineFeesSection);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = enterFeeFields(lstFees);
        } catch (Exception e) {
            System.out.println("Failed to add the online fee structure >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Shared fee-entry helper for the documented 6-field fee schema. */
    protected boolean enterFeeFields(List<String> lstFees) {
        boolean blResult = false;
        try {
            if (lstFees == null || lstFees.size() != strFeeFieldNames.length
                    || "No Data Found".equalsIgnoreCase(lstFees.get(0))) {
                throw new IllegalArgumentException(
                        "Fee structure must contain the 6 documented fee fields in order");
            }
            for (int inFieldIndex = 0; inFieldIndex < strFeeFieldNames.length; inFieldIndex++) {
                WebElement feeField = waitForElement(
                        By.xpath(strFeeField.replace("<<NAME>>", strFeeFieldNames[inFieldIndex])));
                enterValue(feeField, lstFees.get(inFieldIndex));
            }
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to enter the fee fields >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickFeesSave() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntSaveButton);
            jsScrollIntoView(elmntSaveButton);
            jsClick(elmntSaveButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtUpdatedSuccessfully);
            blResult = verifyElement(txtUpdatedSuccessfully);
        } catch (Exception e) {
            System.out.println("Failed to click Save on the Fees form >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Verifies the saved fee values in the directory output.
     * Schema of {@code lstVerifyValues}: semicolon list of expected visible fee texts.
     */
    public boolean verifyFeeStructureSaved(List<String> lstVerifyValues) {
        boolean blResult = false;
        try {
            blResult = verifyDirectoryValuesDisplayed(lstVerifyValues);
        } catch (Exception e) {
            System.out.println("Failed to verify the saved fee structure >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // PP-PRA-01.09 "Documents" flow (Documents tab -> Add Document ->
    // description, upload -> Save). LIVE BOUNDARY: the uploaded document is
    // authored for a dedicated automation-owned fixture. Convention-based
    // Angular Material locators; execution-pending live-DOM certification.
    // ------------------------------------------------------------------

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Documents')]")
    protected WebElement elmntDocumentsTab;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Add Document')]")
    protected WebElement elmntAddDocumentButton;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='documentDescription']")
    protected WebElement elmntDocumentDescription;

    public boolean openDocumentsTabAndAddDocument() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntDocumentsTab);
            jsClick(elmntDocumentsTab);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAddDocumentButton);
            jsClick(elmntAddDocumentButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntDocumentDescription);
            blResult = verifyElement(elmntDocumentDescription);
        } catch (Exception e) {
            System.out.println("Failed to open the Documents tab and click Add Document >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Enters the new document description and uploads the given file from
     * the repository {@code config/Images} directory.
     */
    public boolean enterDocumentDetails(String strDescription, String strFileName) {
        boolean blResult = false;
        try {
            if (strDescription == null || strDescription.trim().isEmpty()
                    || strFileName == null || strFileName.trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Document description and file name are both required");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntDocumentDescription);
            enterValue(elmntDocumentDescription, strDescription);
            elmntFileUpload.sendKeys(strImageDirectory + strFileName.trim());
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to enter the document details >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickDocumentSave() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntSaveButton);
            jsScrollIntoView(elmntSaveButton);
            jsClick(elmntSaveButton);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtUpdatedSuccessfully);
            blResult = verifyElement(txtUpdatedSuccessfully);
        } catch (Exception e) {
            System.out.println("Failed to click Save on the Add Document form >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    protected String strDocumentRow = new StringBuilder()
            .append("//td[contains(normalize-space(),'")
            .append("<<NAME>>")
            .append("')]").toString();

    public boolean verifyDocumentListed(String strDocumentName) {
        boolean blResult = false;
        try {
            if (strDocumentName == null || strDocumentName.trim().isEmpty()) {
                throw new IllegalArgumentException("Missing document name for verification");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement documentRow = waitForElementFewSeconds(
                    By.xpath(strDocumentRow.replace("<<NAME>>", strDocumentName.trim())));
            waitForElement(documentRow);
            blResult = verifyElement(documentRow);
        } catch (Exception e) {
            System.out.println("Failed to verify the document is listed >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // PP-PRA-01.10 "Patient view of directory" (patient portal side).
    //
    // Runs in the patient portal window opened by the patient login step.
    // The Connect to Health Centre navigation and practice search is
    // proposed to reuse Sanity_Patient_Web.pages.MyHealthCentresPage (see
    // the pra01-rest integrations.md); the methods below open the practice
    // overview from the search result and verify the practice directory
    // content and the Book Appointment fees in the patient view.
    // Convention-based Angular Material locators; execution-pending live-DOM
    // certification.
    // ------------------------------------------------------------------

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Go to Dashboard')]")
    protected WebElement btnGoToDashboard;

    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'Overview')])[1]")
    protected WebElement txtPatientPracticeOverview;

    protected String strPatientDirectoryText = new StringBuilder()
            .append("//p[contains(normalize-space(),'")
            .append("<<VALUE>>")
            .append("')] | //span[contains(normalize-space(),'")
            .append("<<VALUE>>")
            .append("')] | //td[contains(normalize-space(),'")
            .append("<<VALUE>>")
            .append("')]").toString();

    /** Opens the practice overview from the Connect to Health Centre search result. */
    public boolean openPracticeOverviewInPatientView() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(btnGoToDashboard);
            jsScrollIntoView(btnGoToDashboard);
            jsClick(btnGoToDashboard);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtPatientPracticeOverview);
            blResult = verifyElement(txtPatientPracticeOverview);
        } catch (Exception e) {
            System.out.println("Failed to open the practice overview in the patient view >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Verifies the updated practice directory content in the patient view.
     * Schema of {@code lstExpectedDetails}: practiceName;staff;hours;
     * services;facilities;fees;documents (expected visible texts, ordered).
     */
    public boolean verifyPatientDirectoryDetails(List<String> lstExpectedDetails) {
        boolean blResult = false;
        try {
            if (lstExpectedDetails == null || lstExpectedDetails.isEmpty()
                    || "No Data Found".equalsIgnoreCase(lstExpectedDetails.get(0))) {
                throw new IllegalArgumentException(
                        "Missing expected practice directory details for verification");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
            for (String strExpected : lstExpectedDetails) {
                if (strExpected == null || strExpected.trim().isEmpty()) {
                    blResult = false;
                    break;
                }
                WebElement detailElement = waitForElementFewSeconds(
                        By.xpath(strPatientDirectoryText.replace("<<VALUE>>", strExpected.trim())));
                waitForElement(detailElement);
                blResult = blResult && verifyElement(detailElement);
            }
        } catch (Exception e) {
            System.out.println("Failed to verify the practice directory details in the patient view >>> :: ");
            e.printStackTrace();
            blResult = false;
        }
        return blResult;
    }

    /**
     * Verifies the practice fees on the open Book Appointment page.
     * Schema of {@code lstExpectedFees}: semicolon list of expected visible fee texts.
     */
    public boolean verifyPracticeFeesOnBookAppointment(List<String> lstExpectedFees) {
        boolean blResult = false;
        try {
            if (lstExpectedFees == null || lstExpectedFees.isEmpty()
                    || "No Data Found".equalsIgnoreCase(lstExpectedFees.get(0))) {
                throw new IllegalArgumentException(
                        "Missing expected practice fees for verification");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
            for (String strExpectedFee : lstExpectedFees) {
                if (strExpectedFee == null || strExpectedFee.trim().isEmpty()) {
                    blResult = false;
                    break;
                }
                WebElement feeElement = waitForElementFewSeconds(
                        By.xpath(strPatientDirectoryText.replace("<<VALUE>>", strExpectedFee.trim())));
                waitForElement(feeElement);
                blResult = blResult && verifyElement(feeElement);
            }
        } catch (Exception e) {
            System.out.println("Failed to verify the practice fees on Book Appointment >>> :: ");
            e.printStackTrace();
            blResult = false;
        }
        return blResult;
    }
}
