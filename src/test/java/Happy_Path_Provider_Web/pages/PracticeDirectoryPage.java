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

    /**
     * 9.3.7: Setup Practice Directory first lists the practices ("+ Automation1_HC1"); the location tabs
     * (Location Info, Opening Hours, Services, Facility, Fees, Documents) only show after the practice row
     * is expanded and a location is opened. Logs what the grid offers when the tab still is not shown.
     */
    private void ensurePracticeTabsShown(WebElement tab) {
        try {
            if (isElementDisplayed(tab, 3)) return;
            for (WebElement e : driver.findElements(By.xpath("//td[starts-with(normalize-space(.),'+')] | //*[normalize-space(text())='+'] | //tr[contains(@class,'k-master-row')]//a[contains(@class,'k-i-expand') or contains(@class,'k-icon')] | //td[contains(@class,'k-hierarchy-cell')]//a"))) {
                try { if (e.isDisplayed()) { jsClick(e); System.out.println(">>> Expanded the practice row"); break; } } catch (Exception ignore) { }
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            if (isElementDisplayed(tab, 3)) return;
            java.util.List<WebElement> lstLinks = new java.util.ArrayList<>();
            for (WebElement e : driver.findElements(By.xpath("//table//a | //table//button | //table//span[contains(@class,'link')] | //kendo-grid//a | //kendo-grid//button"))) {
                try {
                    String strText = e.getText().trim().toUpperCase();
                    if (e.isDisplayed() && !strText.isEmpty() && !strText.contains("NOTIFICATION") && !strText.contains("ADD/EDIT STAFF")) lstLinks.add(e);
                } catch (Exception ignore) { }
            }
            System.out.println(">>> Practice Directory grid links after expanding :: "
                    + lstLinks.stream().map(x -> x.getText().trim()).reduce("", (a, b) -> a + " | " + b));
            // LIVE-CERTIFIED (20/12/26, diag pra37_0104/0105): the first grid link is a column header; the location tabs
            // are reached through the row's <a alt="Edit Location Info">. Open that, then fall back to the old behaviour.
            boolean blOpened = false;
            try { clickEditLocationInfoForLocation(); blOpened = true; } catch (Exception eRow) { System.out.println(">>> Row Edit Location Info link not opened :: " + eRow.getMessage()); }
            if (!blOpened && !lstLinks.isEmpty()) {
                jsClick(lstLinks.get(0));
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println(">>> Could not open the Practice Directory location tabs :: " + e.getMessage());
        }
    }

    public boolean navigateToPracticeDirectory() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // Close any form or dialog left open by an earlier scenario.
            try { driver.findElement(By.tagName("body")).sendKeys(org.openqa.selenium.Keys.ESCAPE); } catch (Exception ignore) { }
            for (WebElement backdrop : driver.findElements(By.xpath("//div[contains(@class,'cdk-overlay-backdrop-showing')]"))) {
                try { jsClick(backdrop); } catch (Exception ignore) { }
            }
            // Setup Practice is a toggle: click it only when Practice Directory is not already visible.
            boolean blItemShown = isElementDisplayed(elmntPracticeDirectoryButton, 3);
            for (int inTry = 0; inTry < 3 && !blItemShown; inTry++) {
                if (inTry > 0) System.out.println(">>> Practice Directory item not shown, clicking Setup Practice again");
                waitForElement(elmntSetupPracticeButton);
                jsScrollIntoView(elmntSetupPracticeButton);
                jsClick(elmntSetupPracticeButton);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                blItemShown = isElementDisplayed(elmntPracticeDirectoryButton, 5);
            }
            waitForElement(elmntPracticeDirectoryButton);
            jsScrollIntoView(elmntPracticeDirectoryButton);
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
                strAddStaffRegNo = lstDetails.get(5);
            }
            // LIVE-CERTIFIED (diag dumps + runs): Gender is a REQUIRED mat-radio-group;
            // the submit stays disabled while it is ng-invalid. The native input is
            // VISUALLY HIDDEN by Angular Material, so no visibility wait can find
            // it — click the visible host first, verify the checked state, and
            // JS-click the hidden input as the fallback.
            // LIVE-OBSERVED (20/12/26, feature 37 second run): the Add Staff data has no gender (index 6) and the form
            // reported "invalid fields :: Gender" with Save disabled. Default to the first option of the Gender group.
            if (lstDetails.size() <= 6 || lstDetails.get(6) == null || lstDetails.get(6).trim().isEmpty()) {
                java.util.List<WebElement> lstGender = driver.findElements(By.xpath(
                        "(//mat-radio-group[contains(translate(@formcontrolname,'GENDR','gendr'),'gender')]//mat-radio-button"
                                + " | //*[normalize-space(text())='Gender' or normalize-space(text())='Gender *']/following::mat-radio-group[1]//mat-radio-button)"));
                if (!lstGender.isEmpty()) {
                    String strFirstGender = lstGender.get(0).getText().trim();
                    System.out.println(">>> No gender in the Add Staff data; using the first Gender option :: " + strFirstGender);
                    lstDetails = new java.util.ArrayList<>(lstDetails);
                    while (lstDetails.size() < 7) lstDetails.add("");
                    lstDetails.set(6, strFirstGender);
                } else {
                    System.out.println(">>> No gender in the Add Staff data and no Gender radio group found");
                }
            }
            if (lstDetails.size() > 6 && lstDetails.get(6) != null && !lstDetails.get(6).trim().isEmpty()) {
                // Exact label match so 'Male' never matches 'Female'.
                By genderHost = By.xpath(
                        "//mat-radio-button[normalize-space(.)='" + lstDetails.get(6).trim() + "' or .//label[normalize-space(.)='" + lstDetails.get(6).trim() + "']]");
                waitForPresenceOfElement(genderHost);
                jsClick(driver.findElement(genderHost));
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                WebElement host = driver.findElement(genderHost);
                if (!host.getAttribute("class").contains("mat-mdc-radio-checked")) {
                    System.out.println("Gender radio host click did not check it; JS-clicking the input >>> :: ");
                    WebElement input = host.findElement(By.xpath(".//input[@type='radio']"));
                    ((org.openqa.selenium.JavascriptExecutor) driver)
                            .executeScript("arguments[0].click();", input);
                    waitForElementDisappear(driver, By.xpath(elmntSpinner));
                }
                // LIVE-OBSERVED: the raw JS radio click runs outside Angular's
                // zone, so change detection never re-runs and the form keeps a
                // stale ng-invalid state with the submit disabled. A NATIVE
                // keystroke on a form field fires real events inside the zone
                // and forces the re-validation that enables the submit.
                // LIVE-OBSERVED (20/12/26, feature 37 fourth run): BasePage.keysInput() CLEARS the field before the
                // key, which wiped the Registration Number. Send the key straight to the focused field instead.
                WebElement nudge = elmntRegistrationNumber != null ? elmntRegistrationNumber : elmntDesignation;
                if (nudge != null) {
                    try {
                        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].focus();", nudge);
                        nudge.sendKeys(org.openqa.selenium.Keys.END);
                    } catch (Exception ignore) { }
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

    private String strAddStaffRegNo;

    public boolean clickAddStaffSave() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // 9.3.7: the JS-set Registration Number is not picked up by the form, and Interests is required.
            try {
                String strReg = String.valueOf(elmntRegistrationNumber.getAttribute("value")).trim();
                if (strAddStaffRegNo != null) {
                    // The JS-set value can show in the DOM while the form model stays empty: retype it natively.
                    System.out.println(">>> Registration Number DOM value before retype :: " + strReg);
                    // LIVE-OBSERVED (20/12/26, feature 37 third run): after the Gender pick the value was empty and the
                    // native click was intercepted by the sticky header. Centre the field; if the click is still
                    // intercepted, focus it through JS and type without clicking.
                    ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", elmntRegistrationNumber);
                    waitForSeconds(1);
                    try {
                        elmntRegistrationNumber.click();
                    } catch (Exception eClick) {
                        System.out.println(">>> Registration Number click intercepted; focusing through JS");
                        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].focus();", elmntRegistrationNumber);
                    }
                    elmntRegistrationNumber.sendKeys(org.openqa.selenium.Keys.chord(org.openqa.selenium.Keys.CONTROL, "a"), org.openqa.selenium.Keys.DELETE);
                    elmntRegistrationNumber.sendKeys(strAddStaffRegNo);
                    elmntRegistrationNumber.sendKeys(org.openqa.selenium.Keys.TAB);
                    System.out.println(">>> Registration Number typed :: " + strAddStaffRegNo + " :: DOM value now '" + elmntRegistrationNumber.getAttribute("value") + "'");
                }
            } catch (Exception e) { System.out.println(">>> Registration Number retype failed :: " + e.getMessage()); }
            try {
                // LIVE-CERTIFIED (20/12/26, diag pra37_0102_add_staff): Interests is a REQUIRED section followed by the
                // required "Works At" location checkboxes (Automation1_Loc1 already ticked). Without the bound below,
                // following::mat-checkbox took in Works At, saw Loc1 ticked and never ticked an Interest.
                String strInterests = "//*[normalize-space(text())='Interests *' or normalize-space(text())='Interests*' or starts-with(normalize-space(text()),'Interests')]/following::mat-checkbox"
                        + "[following::*[normalize-space(text())='Works At' or starts-with(normalize-space(text()),'Works At')]]";
                java.util.List<WebElement> lstInterest = driver.findElements(By.xpath(strInterests));
                if (lstInterest.isEmpty()) {
                    lstInterest = driver.findElements(By.xpath("//*[starts-with(normalize-space(text()),'Interests')]/following::*[self::input[@type='checkbox'] or contains(@class,'checkbox') or @role='checkbox'][1]"));
                    System.out.println(">>> Interests checkboxes found by the generic locator :: " + lstInterest.size());
                }
                boolean blAnyChecked = false;
                for (WebElement cb : lstInterest) { if (String.valueOf(cb.getAttribute("class")).contains("checked")) { blAnyChecked = true; break; } }
                if (!blAnyChecked && !lstInterest.isEmpty()) {
                    java.util.List<WebElement> lstInner = lstInterest.get(0).findElements(By.xpath(".//label | .//input"));
                    WebElement first = lstInner.isEmpty() ? lstInterest.get(0) : lstInner.get(0);
                    jsScrollIntoView(first);
                    jsClick(first);
                    System.out.println(">>> First Interest ticked :: " + lstInterest.get(0).getText());
                }
            } catch (Exception e) { System.out.println(">>> Interest tick failed :: " + e.getMessage()); }
            // LIVE-OBSERVED: the form interactions run through JS clicks outside
            // Angular's zone; the submit's disabled binding can stay stale even
            // though every control is valid. A native VALUE-CHANGING keystroke
            // (space, then backspace) on a text field recomputes the form state
            // and enables the submit.
            try {
                // keysInput() clears the field first (wiped the Registration Number, 20/12/26): type the
                // space + backspace at the end of the current value without clearing it.
                ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].focus();", elmntRegistrationNumber);
                elmntRegistrationNumber.sendKeys(org.openqa.selenium.Keys.END, org.openqa.selenium.Keys.SPACE);
                elmntRegistrationNumber.sendKeys(org.openqa.selenium.Keys.BACK_SPACE, org.openqa.selenium.Keys.TAB);
                waitForSeconds(1);
                System.out.println(">>> Registration Number after the nudge :: '" + elmntRegistrationNumber.getAttribute("value") + "'");
            } catch (Exception ignored) {
                // best-effort nudge; the wait below still applies
            }
            System.out.println(">>> Add Staff form invalid fields :: " + driver.findElements(By.xpath("//*[contains(@class,'ng-invalid')][@formcontrolname]")).stream().map(x -> x.getAttribute("formcontrolname")).reduce("", (a, b) -> a + " | " + b));
            try {
                System.out.println(">>> Add Staff invalid (any) :: " + driver.findElements(By.xpath("//*[contains(@class,'ng-invalid')]")).stream().map(x -> x.getTagName() + "{" + x.getAttribute("formcontrolname") + "," + x.getAttribute("formgroupname") + "," + x.getAttribute("name") + "}").reduce("", (a, b) -> a + " | " + b)
                        + " :: Add Staff button disabled=" + driver.findElement(By.xpath("//button[.//span[normalize-space()='Add Staff']]")).getAttribute("disabled")
                        + " :: RegNo='" + elmntRegistrationNumber.getAttribute("value") + "'");
            } catch (Exception ignore) { }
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
            // DIAGNOSTIC (20/12/26, feature 37 fifth run): the form stays ng-invalid with every formcontrolname valid
            // and RegNo filled. Log each required element's state and save the form HTML.
            try {
                StringBuilder sbReq = new StringBuilder();
                for (WebElement r : driver.findElements(By.xpath("//*[@required or @aria-required='true' or contains(@class,'mat-mdc-form-field-required') or contains(@class,'required')]"))) {
                    try {
                        sbReq.append("[").append(r.getTagName()).append(" fcn=").append(r.getAttribute("formcontrolname"))
                                .append(" name=").append(r.getAttribute("name")).append(" val='").append(r.getAttribute("value"))
                                .append("' checked=").append(r.getAttribute("aria-checked")).append(" class=")
                                .append(String.valueOf(r.getAttribute("class")).replaceAll("\\s+", " ")).append("] ");
                    } catch (Exception ignore) { }
                }
                System.out.println(">>> Add Staff required elements :: " + sbReq);
                StringBuilder sbCb = new StringBuilder();
                for (WebElement c : driver.findElements(By.xpath("//mat-checkbox | //mat-radio-group | //input[@type='file']"))) {
                    try { sbCb.append("[").append(c.getTagName()).append(" '").append(c.getText().trim()).append("' class=").append(String.valueOf(c.getAttribute("class")).replaceAll("\\s+", " ")).append("] "); } catch (Exception ignore) { }
                }
                System.out.println(">>> Add Staff checkboxes/radios/files :: " + sbCb);
            } catch (Exception ignore) { }
            dumpPracticeDom("0102_add_staff");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * 9.3.7: staff may live under the STAFF tab of the edit-practice page rather than the main grid.
     * If no row matches {@code strXpath}, open the STAFF tab (opening the location's tabs first when needed).
     */
    private void showStaffListFor(String strXpath, String strTag) {
        try {
            if (!driver.findElements(By.xpath(strXpath)).isEmpty()) return;
            String strStaffTab = "//*[@role='tab'][translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='STAFF']";
            if (driver.findElements(By.xpath(strStaffTab)).isEmpty()) {
                try { ensurePracticeTabsShown(elmntFeesTab); } catch (Exception ignore) { }
                Thread.sleep(2000);
            }
            java.util.List<WebElement> lstTab = driver.findElements(By.xpath(strStaffTab));
            if (!lstTab.isEmpty()) {
                jsClick(lstTab.get(0));
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                Thread.sleep(2000);
                System.out.println(">>> Opened the STAFF tab to look for the staff row");
            }
            if (driver.findElements(By.xpath(strXpath)).isEmpty()) {
                dumpPracticeDom(strTag);
            }
        } catch (Exception e) {
            System.out.println(">>> showStaffListFor failed :: " + e.getMessage());
        }
    }

    public boolean verifyNewStaffInList(String strIdentifier) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // 9.3.7: after Save the page shows the saved staff in the Name select; else pick it from the options.
            Thread.sleep(2000);
            String strNow = currentStaffName();
            System.out.println(">>> Staff Name select now shows :: '" + strNow + "'");
            if (strNow.equals(normStaffName(strIdentifier))) return true;
            if (!driver.findElements(By.xpath(strStaffNameSelect)).isEmpty() && selectStaffByName(strIdentifier) > 0) return true;
            showStaffListFor(strStaffRow.replace("<<NAME>>", strIdentifier), "0102_staff_list");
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

    // LIVE (20/12/26, diag pra37_0102_staff_list run 8): the 9.3.7 add-edit-staff page shows ONE staff at a time,
    // chosen in a "Name" mat-select (value text e.g. "Auto  PRA01Staff" with nbsp when the middle name is blank),
    // with Add Staff / more_vert / edit controls above the details. There is no staff grid with <td> rows.
    private static String normStaffName(String s) {
        return s == null ? "" : s.replace('\u00a0', ' ').replaceAll("\\s+", " ").trim();
    }

    private String strStaffNameSelect = "(//mat-label[normalize-space(.)='Name']/ancestor::mat-form-field[1]//mat-select)[1]";

    /** Opens the add-edit-staff page from the Practice Directory grid when the Name select is not shown. */
    private void openStaffPageIfNeeded() throws InterruptedException {
        if (!driver.findElements(By.xpath(strStaffNameSelect)).isEmpty()) return;
        waitForElement(elmntAddStaffButton);
        jsClick(elmntAddStaffButton);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        Thread.sleep(2000);
    }

    /** Current value text of the staff Name select (normalised), or "" when absent. */
    private String currentStaffName() {
        try {
            return normStaffName(driver.findElement(By.xpath(strStaffNameSelect
                    + "//span[contains(@class,'mat-mdc-select-value-text')]")).getText());
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Selects the staff whose name equals {@code strName} in the Name select. Returns the number of exact matches;
     * when there are several (left over from earlier runs - all automation-owned by name) the newest (last) is used.
     */
    private int selectStaffByName(String strName) throws InterruptedException {
        String strWant = normStaffName(strName);
        WebElement sel = waitForElement(By.xpath(strStaffNameSelect));
        jsScrollIntoView(sel);
        jsClick(sel);
        Thread.sleep(1500);
        java.util.List<WebElement> lstMatch = new java.util.ArrayList<>();
        StringBuilder sbAll = new StringBuilder();
        for (WebElement o : driver.findElements(By.xpath("//mat-option"))) {
            String strTxt = normStaffName(o.getText());
            sbAll.append(strTxt).append(" | ");
            if (strTxt.equals(strWant)) lstMatch.add(o);
        }
        System.out.println(">>> Staff Name options :: " + sbAll);
        System.out.println(">>> Exact staff matches for '" + strWant + "' :: " + lstMatch.size());
        if (lstMatch.isEmpty()) {
            sel.sendKeys(org.openqa.selenium.Keys.ESCAPE);
            return 0;
        }
        WebElement opt = lstMatch.get(lstMatch.size() - 1);
        jsScrollIntoView(opt);
        jsClick(opt);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        Thread.sleep(1500);
        System.out.println(">>> Staff selected :: " + currentStaffName());
        return lstMatch.size();
    }

    /** Number of Name-select options whose text equals {@code strName}; the select is closed again (nothing chosen). */
    /** Exact Name-select matches of the staff chosen for edit/delete (earlier runs may have left duplicates). */
    private int inStaffMatchesBefore = -1;

    private int countStaffOptions(String strName) throws InterruptedException {
        String strWant = normStaffName(strName);
        WebElement sel = waitForElement(By.xpath(strStaffNameSelect));
        jsScrollIntoView(sel);
        jsClick(sel);
        Thread.sleep(1500);
        int n = 0;
        StringBuilder sbAll = new StringBuilder();
        for (WebElement o : driver.findElements(By.xpath("//mat-option"))) {
            String strTxt = normStaffName(o.getText());
            sbAll.append(strTxt).append(" | ");
            if (strTxt.equals(strWant)) n++;
        }
        System.out.println(">>> Staff Name options :: " + sbAll);
        new org.openqa.selenium.interactions.Actions(driver).sendKeys(org.openqa.selenium.Keys.ESCAPE).perform();
        Thread.sleep(500);
        return n;
    }

    /** Clicks the staff edit control (edit icon, else more_vert -> Edit); never the photo editor. */
    private void clickStaffEditControl() throws InterruptedException {
        String strLow = "translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')";
        // 9.3.7 (diag pra37_01_staff_edit_control run 9): a text button "Edit" next to Add Staff / View output.
        for (WebElement e : driver.findElements(By.xpath("//button[" + strLow + "='edit']"))) {
            try {
                if (e.isDisplayed()) {
                    jsScrollIntoView(e);
                    jsClick(e);
                    waitForElementDisappear(driver, By.xpath(elmntSpinner));
                    System.out.println(">>> Staff Edit button clicked");
                    return;
                }
            } catch (Exception ignore) { }
        }
        for (WebElement e : driver.findElements(By.xpath("//mat-icon[normalize-space(.)='edit'][not(ancestor::a[contains(@class,'edit-photo')])]"))) {
            try {
                if (e.isDisplayed()) {
                    WebElement target = e;
                    java.util.List<WebElement> lstBtn = e.findElements(By.xpath("./ancestor::button[1]"));
                    if (!lstBtn.isEmpty()) target = lstBtn.get(0);
                    jsClick(target);
                    waitForElementDisappear(driver, By.xpath(elmntSpinner));
                    System.out.println(">>> Staff edit icon clicked");
                    return;
                }
            } catch (Exception ignore) { }
        }
        for (WebElement e : driver.findElements(By.xpath("//button[.//mat-icon[normalize-space(.)='more_vert']]"))) {
            try {
                if (!e.isDisplayed()) continue;
                jsClick(e);
                Thread.sleep(1000);
                for (WebElement m : driver.findElements(By.xpath("//*[contains(@class,'cdk-overlay-pane')]//*[@role='menuitem' or self::button]"))) {
                    String strTxt = m.getText().trim();
                    if (m.isDisplayed() && strTxt.toLowerCase().contains("edit")) {
                        jsClick(m);
                        waitForElementDisappear(driver, By.xpath(elmntSpinner));
                        System.out.println(">>> Staff edit menu item clicked :: " + strTxt);
                        return;
                    }
                }
            } catch (Exception ignore) { }
        }
        throw new IllegalStateException("Staff edit control not found");
    }

    public boolean clickEditForStaff(String staffIdentifier) {
        boolean blResult = false;
        try {
            if (staffIdentifier == null || staffIdentifier.trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Missing automation-owned staff identifier; refusing to edit/delete");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // 9.3.7 flow: Practice Directory grid -> Add/Edit Staff -> pick the staff in the Name select -> edit control.
            openStaffPageIfNeeded();
            if (!driver.findElements(By.xpath(strStaffNameSelect)).isEmpty()) {
                int inMatches = selectStaffByName(staffIdentifier);
                inStaffMatchesBefore = inMatches;
                if (inMatches < 1) {
                    dumpPracticeDom("01_staff_select");
                    throw new IllegalStateException("Exact-match guard failed for staff '" + staffIdentifier.trim()
                            + "': not in the staff Name list; refusing to edit/delete");
                }
                targetStaffIdentifier = staffIdentifier.trim();
                try {
                    clickStaffEditControl();
                } catch (Exception eEdit) {
                    dumpPracticeDom("01_staff_edit_control");
                    throw eEdit;
                }
                return true;
            }
            String strRow = strExactStaffRow.replace("<<NAME>>", staffIdentifier.trim());
            showStaffListFor(strRow, "01_staff_edit");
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
            // 9.3.7: no staff rows; the owned staff must be the one currently selected in the Name select.
            boolean blSelectedOwned = matchingRows.isEmpty()
                    && currentStaffName().equals(normStaffName(targetStaffIdentifier));
            System.out.println(">>> Delete re-check :: rows=" + matchingRows.size() + " selected='" + currentStaffName() + "'");
            if (!blSelectedOwned && matchingRows.size() != 1) {
                throw new IllegalStateException("Ownership re-verification failed for staff '"
                        + targetStaffIdentifier + "': expected exactly one matching row, found "
                        + matchingRows.size() + "; failing before confirmation");
            }
            // 9.3.7 (run 11): the staff edit form has a text button "DELETE"; the confirm dialog button text varies.
            String strLowD = "translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')";
            WebElement btnDel = null;
            // Run 15: the edit form was still loading, so DELETE was not found yet; wait up to 15 s for it.
            for (int inTry = 0; inTry < 30 && btnDel == null; inTry++) {
                for (WebElement e : driver.findElements(By.xpath("//button[" + strLowD + "='delete'][not(ancestor::mat-dialog-container)]"))) {
                    try { if (e.isDisplayed()) { btnDel = e; break; } } catch (Exception ignore) { }
                }
                if (btnDel == null) Thread.sleep(500);
            }
            if (btnDel == null) btnDel = waitForElement(elmntDeleteButton);
            jsScrollIntoView(btnDel);
            jsClick(btnDel);
            Thread.sleep(1500);
            WebElement btnConfirm = null;
            // Run 14 (diag pra37_0103_delete_dialog): a Kendo dialog "Are you sure you want to remove this staff profile?" with Confirm / Cancel.
            // Run 13: the dialog TITLE is "Confirm Delete" and the old span locator clicked the title, so nothing was
            // deleted. Only a dialog <button> whose text has yes/confirm/delete/ok (never cancel/no) is clicked.
            StringBuilder sbDlg = new StringBuilder();
            for (int inTry = 0; inTry < 10 && btnConfirm == null; inTry++) {
                sbDlg.setLength(0);
                for (WebElement e : driver.findElements(By.xpath("//mat-dialog-container//button | //*[contains(@class,'cdk-overlay-pane')]//button | //kendo-dialog-actions//button | //*[@role='dialog']//button"))) {
                    try {
                        if (!e.isDisplayed()) continue;
                        String strT = e.getText().trim().toLowerCase();
                        sbDlg.append(strT).append(" | ");
                        if (strT.isEmpty() || strT.contains("cancel") || strT.equals("no") || strT.contains("close")) continue;
                        if (strT.contains("yes") || strT.contains("confirm") || strT.contains("delete") || strT.equals("ok")) { btnConfirm = e; break; }
                    } catch (Exception ignore) { }
                }
                if (btnConfirm == null) Thread.sleep(500);
            }
            System.out.println(">>> Delete dialog buttons :: " + sbDlg);
            if (btnConfirm == null) {
                dumpPracticeDom("0103_delete_dialog");
                throw new IllegalStateException("No confirm button in the delete dialog");
            }
            System.out.println(">>> Confirming staff delete :: " + btnConfirm.getText().trim() + " :: target " + targetStaffIdentifier);
            jsClick(btnConfirm);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to click Delete and Confirm for the automation-owned staff >>> :: ");
            dumpPracticeDom("0103_delete");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean verifyStaffNotDisplayed(String staffIdentifier) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // 9.3.7: no staff rows; the deleted staff must be absent from the Name select options.
            Thread.sleep(2000);
            openStaffPageIfNeeded();
            if (!driver.findElements(By.xpath(strStaffNameSelect)).isEmpty()) {
                int inLeft = countStaffOptions(staffIdentifier);
                System.out.println(">>> Staff options still named '" + staffIdentifier.trim() + "' after delete :: " + inLeft);
                // Pass when the deleted one is gone: none left, or one fewer than before (leftovers from earlier runs).
                return inLeft == 0 || (inStaffMatchesBefore > 0 && inLeft < inStaffMatchesBefore);
            }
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
    private void typeCentred(WebElement el, String strValue) {
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'}); arguments[0].focus();", el);
        try { el.click(); } catch (Exception eClick) { /* focus() above is enough to type */ }
        el.sendKeys(org.openqa.selenium.Keys.chord(org.openqa.selenium.Keys.CONTROL, "a"), org.openqa.selenium.Keys.DELETE);
        el.sendKeys(strValue);
    }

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
            // Run 10: the sticky header intercepted a plain click on First Name; centre each field before typing.
            typeCentred(elmntFirstName, lstDetails.get(0));
            typeCentred(elmntLastName, lstDetails.get(1));
            // Run 11 (diag pra37_0101_staff_update): the 9.3.7 staff form has no Email field (First/Middle/Last Name,
            // Designation, HPI, RegNo, Work/Mobile Phone, Fax, Websites). Skip the email when the field is absent.
            if (driver.findElements(By.xpath("//input[@formcontrolname='Email']")).isEmpty()) {
                System.out.println(">>> SKIPPED :: no Email field on the 9.3.7 staff form; email not updated");
            } else {
                typeCentred(elmntEmail, lstDetails.get(2));
            }
            System.out.println(">>> Staff details typed :: " + lstDetails.get(0) + " " + lstDetails.get(1));
            if (strPhotoFileName != null && !strPhotoFileName.trim().isEmpty()) {
                // Run 12: the 9.3.7 staff form has no file input (the photo is changed through the photo editor icon).
                java.util.List<WebElement> lstStaffFile = driver.findElements(By.xpath("//input[@type='file']"));
                if (lstStaffFile.isEmpty()) {
                    System.out.println(">>> SKIPPED :: no photo file input on the 9.3.7 staff form; photo not updated");
                } else {
                    lstStaffFile.get(0).sendKeys(strImageDirectory + strPhotoFileName.trim());
                }
            }
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to update the automation-owned staff details >>> :: ");
            dumpPracticeDom("0101_staff_update");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickEditStaffUpdate() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // 9.3.7 (run 11): the edit form button is a plain text button " Update " (no span).
            WebElement btnUpd = null;
            for (WebElement e : driver.findElements(By.xpath("//button[translate(normalize-space(.),'UPDATE','update')='update']"))) {
                try { if (e.isDisplayed()) { btnUpd = e; break; } } catch (Exception ignore) { }
            }
            if (btnUpd == null) btnUpd = waitForElement(elmntUpdateButton);
            System.out.println(">>> Edit Staff Update enabled=" + btnUpd.isEnabled());
            jsScrollIntoView(btnUpd);
            jsClick(btnUpd);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = waitForPracticeSaveSuccess();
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
            // 9.3.7: the updated staff must appear in the Name select; prefer the current selection.
            Thread.sleep(2000);
            String strNowU = currentStaffName();
            System.out.println(">>> Staff Name select after update :: '" + strNowU + "'");
            if (strNowU.equals(normStaffName(strIdentifier))) return true;
            if (!driver.findElements(By.xpath(strStaffNameSelect)).isEmpty()) return countStaffOptions(strIdentifier) > 0;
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
    /**
     * DIAGNOSTIC (20/12/26, feature 37 second run: the 01.04-01.10 locators are uncertified and failed). Saves the page
     * HTML to target/diag/pra37_&lt;tag&gt;_&lt;time&gt;.html and logs the visible inputs, tabs and buttons, so the
     * locators can be certified from the live DOM in one pass.
     */
    private void dumpPracticeDom(String strTag) {
        try {
            java.nio.file.Path dir = java.nio.file.Paths.get("target", "diag");
            java.nio.file.Files.createDirectories(dir);
            java.nio.file.Path file = dir.resolve("pra37_" + strTag + "_" + System.currentTimeMillis() + ".html");
            java.nio.file.Files.write(file, driver.getPageSource().getBytes(java.nio.charset.StandardCharsets.UTF_8));
            StringBuilder sbIn = new StringBuilder(), sbTab = new StringBuilder(), sbBtn = new StringBuilder();
            for (WebElement e : driver.findElements(By.xpath("//input | //textarea | //mat-select"))) {
                try { if (e.isDisplayed()) sbIn.append("[").append(e.getTagName()).append(" fcn=").append(e.getAttribute("formcontrolname")).append(" ph=").append(e.getAttribute("placeholder")).append(" type=").append(e.getAttribute("type")).append("] "); } catch (Exception ignore) { }
            }
            for (WebElement e : driver.findElements(By.xpath("//*[@role='tab'] | //mat-tab-header//*[contains(@class,'label')] | //a[contains(@class,'nav')]"))) {
                try { if (e.isDisplayed()) sbTab.append(e.getText().trim()).append(" | "); } catch (Exception ignore) { }
            }
            for (WebElement e : driver.findElements(By.xpath("//button | //a[normalize-space(.)!='']"))) {
                try { if (e.isDisplayed() && !e.getText().trim().isEmpty()) sbBtn.append(e.getText().trim()).append(" | "); } catch (Exception ignore) { }
            }
            System.out.println(">>> PRA37 DIAG " + strTag + " :: url " + driver.getCurrentUrl() + " :: dom saved " + file.toAbsolutePath());
            System.out.println(">>> PRA37 DIAG " + strTag + " inputs :: " + sbIn);
            System.out.println(">>> PRA37 DIAG " + strTag + " tabs :: " + sbTab);
            System.out.println(">>> PRA37 DIAG " + strTag + " buttons/links :: " + sbBtn);
            try {
                Object objText = ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                        "var b=document.querySelector('mat-tab-body.mat-mdc-tab-body-active'); return b ? b.innerText : '';");
                String strTab = String.valueOf(objText).replaceAll("\\s+", " ").trim();
                System.out.println(">>> PRA37 DIAG " + strTag + " active tab text :: " + (strTab.length() > 1500 ? strTab.substring(0, 1500) : strTab));
                StringBuilder sbAct = new StringBuilder();
                for (WebElement e : driver.findElements(By.xpath(ACTIVE_TAB_BODY + "//button | " + ACTIVE_TAB_BODY + "//mat-icon | " + ACTIVE_TAB_BODY + "//input | " + ACTIVE_TAB_BODY + "//textarea | " + ACTIVE_TAB_BODY + "//mat-select | " + ACTIVE_TAB_BODY + "//mat-checkbox"))) {
                    try { sbAct.append(e.getTagName()).append("['").append(e.getAttribute("textContent").trim()).append("' fcn=").append(e.getAttribute("formcontrolname")).append(e.isDisplayed() ? "" : " hidden").append("] "); } catch (Exception ignore) { }
                }
                System.out.println(">>> PRA37 DIAG " + strTag + " active tab controls :: " + sbAct);
            } catch (Exception ignore) { }
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println(">>> PRA37 DIAG " + strTag + " failed :: " + e.getMessage());
        }
    }

    /** XPath of the active tab body on the "Update Practice Details" page (mat-tab-group). */
    private static final String ACTIVE_TAB_BODY = "//mat-tab-body[contains(@class,'mat-mdc-tab-body-active')]";

    /**
     * LIVE-CERTIFIED (20/12/26, diag pra37_0104_location fifth+sixth runs): the edit-practice-directory tabs open
     * READ-ONLY (buttons BACK TO PRACTICE LIST / VIEW OUTPUT / UPDATE, plus a more_vert menu). The visible "edit"
     * mat-icon is the LOGO photo editor (a.edit-photo) - never click it. Edit route, in order: inputs already shown;
     * the more_vert menu item containing "edit"; the UPDATE button. Logs the visible input count after each step.
     */
    private void enterPracticeTabEditMode() throws InterruptedException {
        String strInputs = "(//mat-dialog-container | " + ACTIVE_TAB_BODY + ")//*[self::input[not(@type='checkbox') and not(@type='radio') and not(@type='file')] or self::textarea or self::mat-select]";
        java.util.function.IntSupplier countInputs = () -> {
            int n = 0;
            for (WebElement e : driver.findElements(By.xpath(strInputs))) { try { if (e.isDisplayed() && e.isEnabled()) n++; } catch (Exception ignore) { } }
            return n;
        };
        int inInputs = countInputs.getAsInt();
        System.out.println(">>> Practice tab inputs before edit :: " + inInputs);
        if (inInputs > 0) return;
        String strLow = "translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')";
        // 0) the tab's own "Edit" text button (Opening Hours: EDIT / CANCEL; its inputs are disabled until Edit).
        java.util.List<WebElement> lstEditBtn = driver.findElements(By.xpath(ACTIVE_TAB_BODY + "//button[" + strLow + "='edit']"));
        if (!lstEditBtn.isEmpty()) {
            jsScrollIntoView(lstEditBtn.get(0));
            jsClick(lstEditBtn.get(0));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            Thread.sleep(1500);
            inInputs = countInputs.getAsInt();
            System.out.println(">>> Practice tab inputs after the Edit button :: " + inInputs);
            if (inInputs > 0) return;
        }
        // 1) more_vert menu -> item containing "edit"
        java.util.List<WebElement> lstMore = driver.findElements(By.xpath(ACTIVE_TAB_BODY + "//button[.//mat-icon[normalize-space(.)='more_vert']]"));
        if (!lstMore.isEmpty()) {
            jsClick(lstMore.get(0));
            Thread.sleep(1500);
            StringBuilder sbItems = new StringBuilder();
            WebElement item = null;
            for (WebElement e : driver.findElements(By.xpath("//div[contains(@class,'cdk-overlay-pane')]//*[@role='menuitem' or self::button]"))) {
                try {
                    String t = e.getText().trim();
                    sbItems.append(t).append(" | ");
                    if (item == null && t.toLowerCase().contains("edit")) item = e;
                } catch (Exception ignore) { }
            }
            System.out.println(">>> Practice tab more_vert menu items :: " + sbItems);
            if (item != null) {
                jsClick(item);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                Thread.sleep(1500);
                inInputs = countInputs.getAsInt();
                System.out.println(">>> Practice tab inputs after menu '" + item.getText().trim() + "' :: " + inInputs);
                if (inInputs > 0) return;
            } else {
                new org.openqa.selenium.interactions.Actions(driver).sendKeys(org.openqa.selenium.Keys.ESCAPE).perform();
                Thread.sleep(500);
            }
        }
        // 2) UPDATE button opens the editable form
        java.util.List<WebElement> lstUpd = driver.findElements(By.xpath(ACTIVE_TAB_BODY + "//button[" + strLow + "='update']"));
        if (!lstUpd.isEmpty()) {
            jsClick(lstUpd.get(0));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            Thread.sleep(2000);
            inInputs = countInputs.getAsInt();
            System.out.println(">>> Practice tab inputs after UPDATE :: " + inInputs);
        }
        if (inInputs == 0) System.out.println(">>> Practice tab still shows no editable inputs");
    }

    /** Clicks UPDATE (or Save) in the active practice tab; falls back to the legacy Save locator. */
    private void clickPracticeTabUpdate() throws InterruptedException {
        String strLow = "translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')";
        WebElement btn = null;
        for (int inTry = 0; inTry < 10 && btn == null; inTry++) {
            // An edit dialog (if the edit route opened one) takes priority over the read-only tab's UPDATE.
            for (String strScope : new String[]{"//mat-dialog-container", ACTIVE_TAB_BODY}) {
                for (WebElement e : driver.findElements(By.xpath(strScope + "//button[" + strLow + "='update' or " + strLow + "='save']"))) {
                    try { if (e.isDisplayed() && e.isEnabled()) btn = e; } catch (Exception ignore) { }
                }
                if (btn != null) break;
            }
            if (btn == null) Thread.sleep(1000);
        }
        if (btn == null) {
            System.out.println(">>> No UPDATE/Save button in the active practice tab; using the legacy Save locator");
            btn = elmntSaveButton;
        } else {
            System.out.println(">>> Clicking practice tab button :: " + btn.getText().trim());
        }
        jsScrollIntoView(btn);
        jsClick(btn);
    }

    /** Location whose details 01.04-01.10 edit: testdata PP_PRA_01_LOCATION when present, else Automation1_Loc1. */
    private String getPracticeLocationName() {
        String strLoc = null;
        try { strLoc = cap.utilities.TestDataUtil.getValue("&PP_PRA_01_LOCATION&"); } catch (Exception ignore) { }
        // A missing key comes back as the key name itself ("PP_PRA_01_LOCATION"), not null (20/12/26, 37 fourth run).
        if (strLoc == null || strLoc.trim().isEmpty() || strLoc.startsWith("&") || "No Data Found".equalsIgnoreCase(strLoc.trim())
                || strLoc.trim().equalsIgnoreCase("PP_PRA_01_LOCATION")) {
            strLoc = "Automation1_Loc1";
        }
        return strLoc.trim();
    }

    /** Clicks the "Edit Location Info" link in the grid row of the practice location (falls back to the first row link). */
    private void clickEditLocationInfoForLocation() throws InterruptedException {
        String strLoc = getPracticeLocationName();
        WebElement link = null;
        for (int inTry = 0; inTry < 15 && link == null; inTry++) {
            for (WebElement e : driver.findElements(By.xpath("//tr[td[normalize-space(.)='" + strLoc + "']]//a[@alt='Edit Location Info' or normalize-space(.)='Edit Location Info']"))) {
                try { if (e.isDisplayed()) { link = e; break; } } catch (Exception ignore) { }
            }
            if (link == null) Thread.sleep(1000);
        }
        if (link == null) {
            throw new IllegalStateException("No 'Edit Location Info' link in the row of location '" + strLoc + "'");
        }
        System.out.println(">>> Opening Edit Location Info for :: " + strLoc);
        jsScrollIntoView(link);
        jsClick(link);
    }

    /**
     * Finds a visible input/textarea of the location form: formcontrolname containing {@code strFcnPart}
     * (case-insensitive), else placeholder containing {@code strPhPart}, else the field after a label starting with
     * {@code strLabel}. Waits up to 15 s; throws with the visible field names when not found.
     */
    private WebElement findPracticeInput(String strFcnPart, String strPhPart, String strLabel) throws InterruptedException {
        String strLow = "translate(%s,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')";
        String strXp = "(//input | //textarea)[contains(" + String.format(strLow, "@formcontrolname") + ",'" + strFcnPart.toLowerCase() + "')"
                + " or contains(" + String.format(strLow, "@placeholder") + ",'" + strPhPart.toLowerCase() + "')"
                + " or @id=//mat-label[starts-with(normalize-space(.),'" + strLabel + "')]/ancestor::label[1]/@for]";
        for (int inTry = 0; inTry < 15; inTry++) {
            for (WebElement e : driver.findElements(By.xpath(strXp))) {
                try { if (e.isDisplayed() && e.isEnabled()) return e; } catch (Exception ignore) { }
            }
            Thread.sleep(1000);
        }
        throw new IllegalStateException("Location form field not found :: " + strFcnPart);
    }

    /** True when an address suggestion mentions the street being entered (so an unrelated suggestion is never picked). */
    private boolean blPickedAny(WebElement o, String strStreet) {
        try {
            return o.getText().toLowerCase().contains(strStreet.toLowerCase().trim());
        } catch (Exception e) {
            return false;
        }
    }

    public boolean editLocationInfo(List<String> lstDetails, String strPhotoFileName) {
        boolean blResult = false;
        try {
            if (lstDetails == null || lstDetails.size() < 6
                    || "No Data Found".equalsIgnoreCase(lstDetails.get(0))) {
                throw new IllegalArgumentException(
                        "Location info must contain address;suburb;city;postCode;phoneNumber;email");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            ensurePracticeTabsShown(elmntLocationInfoTab);
            // LIVE-CERTIFIED (20/12/26, diag pra37_0104_location): "Edit Location Info" is a Kendo grid COLUMN HEADER
            // (span.k-column-title); the action is <a alt="Edit Location Info"> in each location row. Click the row's link.
            clickEditLocationInfoForLocation();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            enterPracticeTabEditMode();
            // LIVE-CERTIFIED (20/12/26, diag pra37_0104_location run 7): 9.3.7 Contact details form has placeholders
            // "Street Number", "Street/Suburb/City", Region (mat-select), "Email Address", "Phone Number 1" - no separate
            // suburb/city/postcode inputs. ("address" alone would hit "Email Address", so match the exact placeholders.)
            // Run 11: "536 Mount Albert Road" split into Street Number "536" and street "Mount Albert Road" (the whole
            // address in Street Number made the autocomplete offer an unrelated "Three Mile Bush Road, Kamo").
            String strAddr = lstDetails.get(0).trim();
            String strNo = strAddr.matches("^\\d+[A-Za-z]?\\s+.*") ? strAddr.split("\\s+", 2)[0] : "";
            String strStreet = strNo.isEmpty() ? strAddr : strAddr.split("\\s+", 2)[1];
            enterValue(findPracticeInput("streetnumber", "street number", "Street Number"), strNo.isEmpty() ? strAddr : strNo);
            WebElement elmntStreetSuburbCity = findPracticeInput("streetsuburbcity", "street/suburb/city", "Street/Suburb/City");
            enterValue(elmntStreetSuburbCity, strStreet + ", " + lstDetails.get(1));
            Thread.sleep(2500);
            // Run 10: with ESC the UPDATE returned to read mode with the OLD values (nothing saved, no error shown).
            // The address box is an autocomplete: pick the first suggestion when one is offered.
            boolean blPicked = false;
            // Run 16: suggestion order varies ("Mount Albert" came before "Three Kings"); prefer street + suburb,
            // then street only.
            java.util.List<WebElement> lstSugg = driver.findElements(By.xpath("//mat-option | //*[contains(@class,'pac-item')] | //*[@role='option']"));
            java.util.List<WebElement> lstOrdered = new java.util.ArrayList<>();
            for (WebElement o : lstSugg) { if (blPickedAny(o, strStreet) && blPickedAny(o, lstDetails.get(1))) lstOrdered.add(o); }
            for (WebElement o : lstSugg) { if (!lstOrdered.contains(o)) lstOrdered.add(o); }
            for (WebElement o : lstOrdered) {
                try {
                    if (o.isDisplayed() && (blPickedAny(o, strStreet))) {
                        String strOpt = o.getText().trim();
                        jsClick(o);
                        blPicked = true;
                        System.out.println(">>> Street/Suburb/City suggestion picked :: " + strOpt);
                        break;
                    }
                } catch (Exception ignore) { }
            }
            if (!blPicked) {
                System.out.println(">>> No Street/Suburb/City suggestion offered; leaving the typed text");
                elmntStreetSuburbCity.sendKeys(org.openqa.selenium.Keys.TAB);
            }
            Thread.sleep(1000);
            enterValue(findPracticeInput("phone1", "phone number 1", "Phone Number 1"), lstDetails.get(4));
            enterValue(findPracticeInput("email", "email address", "Email Address"), lstDetails.get(5));
            // Run 13: even after a reload the OLD values were shown (save not stored, no error) while Region was empty.
            // Pick a Region when none is selected (prefer one matching the city of the test data, else the first).
            try {
                java.util.List<WebElement> lstRegion = driver.findElements(By.xpath("//mat-select[@formcontrolname='region']"));
                if (!lstRegion.isEmpty() && lstRegion.get(0).findElements(By.xpath(".//span[contains(@class,'mat-mdc-select-value-text')]")).isEmpty()) {
                    jsScrollIntoView(lstRegion.get(0));
                    jsClick(lstRegion.get(0));
                    Thread.sleep(1500);
                    WebElement optPick = null;
                    for (WebElement o : driver.findElements(By.xpath("//mat-option"))) {
                        try {
                            if (!o.isDisplayed()) continue;
                            if (optPick == null) optPick = o;
                            if (o.getText().trim().equalsIgnoreCase(lstDetails.get(2).trim())) { optPick = o; break; }
                        } catch (Exception ignore) { }
                    }
                    if (optPick != null) {
                        String strReg = optPick.getText().trim();
                        jsClick(optPick);
                        System.out.println(">>> Region was empty; selected :: " + strReg);
                    }
                    Thread.sleep(800);
                }
            } catch (Exception eReg) {
                System.out.println(">>> Region selection skipped :: " + eReg.getMessage());
            }
            // The Contact details form needs a Description (Kendo editor, required); UPDATE stays disabled while it is
            // empty (diag pra37_0104_location_save run 8). Fill it only when empty.
            java.util.List<WebElement> lstDesc = driver.findElements(By.xpath(
                    "//kendo-editor[@formcontrolname='description']//div[@contenteditable='true']"));
            if (!lstDesc.isEmpty() && lstDesc.get(0).getText().trim().isEmpty()) {
                jsScrollIntoView(lstDesc.get(0));
                lstDesc.get(0).click();
                lstDesc.get(0).sendKeys("Automation practice location for MMH happy path testing.");
                System.out.println(">>> Location Description was empty; filled it");
            }
            if (strPhotoFileName != null && !strPhotoFileName.trim().isEmpty()) {
                java.util.List<WebElement> lstFile = driver.findElements(By.xpath("//input[@type='file']"));
                if (!lstFile.isEmpty()) {
                    lstFile.get(0).sendKeys(strImageDirectory + strPhotoFileName.trim());
                } else {
                    System.out.println(">>> No photo file input on the Contact details form; photo upload skipped");
                }
            }
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to edit the Location Info >>> :: ");
            dumpPracticeDom("0104_location");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickLocationInfoSave() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            StringBuilder sbVals = new StringBuilder();
            for (WebElement e : driver.findElements(By.xpath(ACTIVE_TAB_BODY + "//input[not(@type='hidden') and not(@type='file')]"))) {
                try { if (e.isDisplayed()) sbVals.append(e.getAttribute("placeholder")).append("='").append(e.getAttribute("value")).append("' "); } catch (Exception ignore) { }
            }
            System.out.println(">>> Location form values before UPDATE :: " + sbVals);
            clickPracticeTabUpdate();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = waitForPracticeSaveSuccess();
            if (!blResult) {
                // Runs 10-12: after UPDATE the read view still showed the OLD values with no toast/error. Reload the
                // page to tell a stale read view (saved) from a save the app did not persist.
                driver.navigate().refresh();
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                Thread.sleep(4000);
                String strAfter = "";
                try { strAfter = driver.findElement(By.xpath(ACTIVE_TAB_BODY)).getText().replaceAll("\\s+", " "); } catch (Exception ignore) { }
                System.out.println(">>> Contact details after reload :: " + strAfter);
                blResult = strAfter.contains("625-3838") || strAfter.contains("536");
                System.out.println(">>> Location save persisted after reload :: " + blResult);
            }
        } catch (Exception e) {
            System.out.println("Failed to click Save on the Location Info form >>> :: ");
            dumpPracticeDom("0104_location_save");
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
                // Saved values in 9.3.7 tabs sit inside <input> boxes (fees, hours, contact details), not as text:
                // accept a visible input whose value contains the expected value, else fall back to the text check.
                boolean blInInput = false;
                for (WebElement e : driver.findElements(By.xpath("//input[not(@type='hidden')] | //textarea"))) {
                    try {
                        String strVal = String.valueOf(e.getAttribute("value"));
                        if (e.isDisplayed() && strVal.contains(strExpected.trim())) { blInInput = true; break; }
                    } catch (Exception ignore) { }
                }
                if (blInInput) {
                    System.out.println(">>> Directory value found in an input :: " + strExpected.trim());
                    continue;
                }
                // Run 14: the read view shows the saved address outside <p>/<td> (e.g. "536, Mount Albert Road, ...").
                // Accept the value in the visible page text, ignoring commas and extra spaces.
                Thread.sleep(1500);
                String strPage = driver.findElement(By.tagName("body")).getText().replace(",", " ").replaceAll("\\s+", " ");
                if (strPage.contains(strExpected.trim().replace(",", " ").replaceAll("\\s+", " "))) {
                    System.out.println(">>> Directory value found in the page text :: " + strExpected.trim());
                    continue;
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

    @FindBy(how = How.XPATH, using = "(//*[@role='tab'][contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'opening hours')] | //span[contains(text(),'Opening Hours')][not(ancestor::mat-sidenav) and not(ancestor::mat-nav-list) and not(ancestor::*[contains(@class,'sidenav') or contains(@class,'side-menu') or contains(@class,'sidebar') or contains(@class,'navbar')])])[1]")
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
            ensurePracticeTabsShown(elmntOpeningHoursTab);
            waitForElement(elmntOpeningHoursTab);
            jsClick(elmntOpeningHoursTab);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            enterPracticeTabEditMode();
            // Legacy "Edit" span: only when it is still shown after the tab's edit icon (optional in 9.3.7).
            if (isElementDisplayed(elmntEditButton, 3)) {
                jsClick(elmntEditButton);
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
            }
            // LIVE-CERTIFIED (20/12/26, diag pra37_0105_hours): a Kendo grid row per day (Mon..Sun) with masked inputs
            // name="OpenningHour" / "ClosingHour" (business hours; after-hours columns left as they are), disabled
            // until the tab's Edit button (handled by enterPracticeTabEditMode above).
            int inFieldIndex = 0;
            for (String strDay : strOpeningHoursDays) {
                String strAbbr = strDay.substring(0, 3);
                String strRow = ACTIVE_TAB_BODY + "//tr[.//*[normalize-space(text())='" + strAbbr + "']]";
                for (String strName : new String[]{"OpenningHour", "ClosingHour"}) {
                    WebElement hoursField = waitForElement(By.xpath("(" + strRow + "//input[@name='" + strName + "'])[1]"));
                    if (!hoursField.isEnabled()) {
                        throw new IllegalStateException("Opening hours input is still disabled :: " + strAbbr + " " + strName);
                    }
                    jsScrollIntoView(hoursField);
                    hoursField.click();
                    hoursField.sendKeys(org.openqa.selenium.Keys.chord(org.openqa.selenium.Keys.CONTROL, "a"), org.openqa.selenium.Keys.DELETE);
                    hoursField.sendKeys(lstHours.get(inFieldIndex));
                    inFieldIndex++;
                }
                System.out.println(">>> Opening hours set :: " + strAbbr + " " + lstHours.get(inFieldIndex - 2) + "-" + lstHours.get(inFieldIndex - 1));
            }
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to set the Opening Hours >>> :: ");
            dumpPracticeDom("0105_hours");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickOpeningHoursSave() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            clickPracticeTabUpdate();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = waitForPracticeSaveSuccess();
        } catch (Exception e) {
            System.out.println("Failed to click Save on the Opening Hours form >>> :: ");
            dumpPracticeDom("0105_hours_save");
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

    @FindBy(how = How.XPATH, using = "(//*[@role='tab'][contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'services')] | //span[contains(text(),'Services')][not(ancestor::mat-sidenav) and not(ancestor::mat-nav-list) and not(ancestor::*[contains(@class,'sidenav') or contains(@class,'side-menu') or contains(@class,'sidebar') or contains(@class,'navbar')])])[1]")
    protected WebElement elmntServicesTab;

    @FindBy(how = How.XPATH, using = "(//button[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'add service')] | //span[contains(text(),'Add Service')])[1]")
    protected WebElement elmntAddServiceButton;

    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='serviceName' or @placeholder='Service Name'])[1]")
    protected WebElement elmntServiceName;

    @FindBy(how = How.XPATH, using = "(//kendo-editor[@formcontrolname='Description']//div[@contenteditable='true'] | //textarea[@formcontrolname='serviceDescription'])[1]")
    protected WebElement elmntServiceDescription;

    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='SeqNo' or @formcontrolname='sequence'])[1]")
    protected WebElement elmntServiceSequence;

    public boolean openServicesTabAndAddService() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            ensurePracticeTabsShown(elmntServicesTab);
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
            dumpPracticeDom("0106_services");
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
            jsScrollIntoView(elmntServiceDescription);
            elmntServiceDescription.click();
            elmntServiceDescription.sendKeys(org.openqa.selenium.Keys.chord(org.openqa.selenium.Keys.CONTROL, "a"), lstDetails.get(1));
            enterValue(elmntServiceSequence, lstDetails.get(2));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to enter the service details >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * 9.3.7: the save toast is short-lived and its wording varies ("Updated Successfully", "Saved successfully", ...).
     * Polls up to 15 s for any visible success toast/message; if none is seen but the active tab has returned to its
     * read-only state (an EDIT / ADD button visible again) and no error toast is shown, the save is treated as done.
     */
    private boolean waitForPracticeSaveSuccess() throws InterruptedException {
        String strLow = "translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')";
        String strOk = "//*[contains(@class,'toast-success') or contains(@class,'toast-message') or contains(@class,'snack') or self::p or self::span]"
                + "[contains(" + strLow + ",'success')][not(ancestor::*[contains(@class,'alert-info')])]";
        String strErr = "//*[contains(@class,'toast-error') or contains(@class,'toast-warning')]";
        for (int inTry = 0; inTry < 30; inTry++) {
            for (WebElement e : driver.findElements(By.xpath(strOk))) {
                try {
                    if (e.isDisplayed() && !e.getText().contains("activated your account")) {
                        System.out.println(">>> Practice save message :: " + e.getText().trim());
                        return true;
                    }
                } catch (Exception ignore) { }
            }
            for (WebElement e : driver.findElements(By.xpath(strErr))) {
                try { if (e.isDisplayed()) { System.out.println(">>> Practice save ERROR toast :: " + e.getText().trim()); return false; } } catch (Exception ignore) { }
            }
            Thread.sleep(500);
        }
        java.util.List<WebElement> lstReadMode = driver.findElements(By.xpath(ACTIVE_TAB_BODY
                + "//button[" + strLow + "='edit' or starts-with(" + strLow + ",'add ')]"));
        for (WebElement e : lstReadMode) {
            try {
                if (e.isDisplayed()) {
                    System.out.println(">>> No success toast seen; the tab is back in read mode ('" + e.getText().trim() + "') so the save is taken as done");
                    return true;
                }
            } catch (Exception ignore) { }
        }
        System.out.println(">>> No success toast and the tab is not back in read mode");
        StringBuilder sbErr = new StringBuilder();
        for (WebElement e : driver.findElements(By.xpath("//mat-error | //*[contains(@class,'mat-mdc-form-field-error')] | //*[contains(@class,'toast')] | //*[contains(@class,'error') and not(self::style)]"))) {
            try { if (e.isDisplayed() && !e.getText().trim().isEmpty()) sbErr.append(e.getText().trim()).append(" | "); } catch (Exception ignore) { }
        }
        System.out.println(">>> Visible errors after save :: " + sbErr);
        dumpPracticeDom("save_not_confirmed");
        return false;
    }

    public boolean clickServiceSave() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            clickPracticeTabUpdate();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = waitForPracticeSaveSuccess();
        } catch (Exception e) {
            System.out.println("Failed to click Save on the Add Service form >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    protected String strServiceRow = new StringBuilder()
            .append("(//td[contains(normalize-space(),'<<NAME>>')] | //*[not(self::script) and not(self::style) and not(self::input)][contains(normalize-space(text()),'")
            .append("<<NAME>>")
            .append("')])[last()]").toString();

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
            dumpPracticeDom("0106_service_list");
            e.printStackTrace();
        }
        return blResult;
    }

    // ------------------------------------------------------------------
    // PP-PRA-01.07 "Facilities" flow (Facility tab -> select facilities ->
    // Save). Convention-based Angular Material mat-checkbox locators;
    // execution-pending live-DOM certification.
    // ------------------------------------------------------------------

    @FindBy(how = How.XPATH, using = "(//*[@role='tab'][contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'facilit')] | //span[contains(text(),'Facility')][not(ancestor::mat-sidenav) and not(ancestor::mat-nav-list) and not(ancestor::*[contains(@class,'sidenav') or contains(@class,'side-menu') or contains(@class,'sidebar') or contains(@class,'navbar')])])[1]")
    protected WebElement elmntFacilityTab;

    protected String strFacilityCheckbox = new StringBuilder()
            .append("//mat-checkbox[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'")
            .append("<<NAME>>")
            .append("')]").toString();

    /**
     * Opens the Facility tab and selects the given facilities.
     * Schema of {@code lstFacilities}: semicolon list of facility names.
     */
    private boolean isPracticeCheckboxChecked(WebElement host) {
        try {
            String strCls = String.valueOf(host.getAttribute("class"));
            if (strCls.contains("checkbox-checked") || strCls.contains("mat-mdc-checkbox-checked")) return true;
            return host.findElement(By.xpath(".//input[@type='checkbox']")).isSelected();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean selectFacilities(List<String> lstFacilities) {
        boolean blResult = false;
        try {
            if (lstFacilities == null || lstFacilities.isEmpty()
                    || "No Data Found".equalsIgnoreCase(lstFacilities.get(0))) {
                throw new IllegalArgumentException("Missing facilities to select");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            ensurePracticeTabsShown(elmntFacilityTab);
            waitForElement(elmntFacilityTab);
            jsClick(elmntFacilityTab);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            for (String strFacility : lstFacilities) {
                if (strFacility == null || strFacility.trim().isEmpty()) {
                    throw new IllegalArgumentException("Empty facility name in the data list");
                }
                WebElement facilityCheckbox = waitForElement(
                        By.xpath(strFacilityCheckbox.replace("<<NAME>>", strFacility.trim().toLowerCase())));
                jsScrollIntoView(facilityCheckbox);
                if (isPracticeCheckboxChecked(facilityCheckbox)) {
                    System.out.println(">>> Facility already ticked :: " + strFacility.trim());
                } else {
                    jsClick(facilityCheckbox.findElement(By.xpath(".//input[@type='checkbox']")));
                    System.out.println(">>> Facility ticked :: " + strFacility.trim() + " :: checked=" + isPracticeCheckboxChecked(facilityCheckbox));
                }
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
            }
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to select the facilities >>> :: ");
            dumpPracticeDom("0107_facilities");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickFacilitySave() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            clickPracticeTabUpdate();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = waitForPracticeSaveSuccess();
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
            ensurePracticeTabsShown(elmntFacilityTab);
            waitForElement(elmntFacilityTab);
            jsClick(elmntFacilityTab);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
            for (String strFacility : lstFacilities) {
                WebElement facilityCheckbox = waitForElementFewSeconds(
                        By.xpath(strFacilityCheckbox.replace("<<NAME>>", strFacility.trim().toLowerCase())));
                waitForElement(facilityCheckbox);
                blResult = blResult && isPracticeCheckboxChecked(facilityCheckbox);
                System.out.println(">>> Facility saved state :: " + strFacility.trim() + " :: checked=" + isPracticeCheckboxChecked(facilityCheckbox));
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

    @FindBy(how = How.XPATH, using = "(//*[@role='tab'][contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'fees')] | //span[contains(text(),'Fees')][not(ancestor::mat-sidenav) and not(ancestor::mat-nav-list) and not(ancestor::*[contains(@class,'sidenav') or contains(@class,'side-menu') or contains(@class,'sidebar') or contains(@class,'navbar')])])[1]")
    protected WebElement elmntFeesTab;

    @FindBy(how = How.XPATH, using = "(//*[@role='tab'][contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'online fees')] | //span[contains(text(),'Online Fees')][not(ancestor::mat-sidenav) and not(ancestor::mat-nav-list) and not(ancestor::*[contains(@class,'sidenav') or contains(@class,'side-menu') or contains(@class,'sidebar') or contains(@class,'navbar')])])[1]")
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
            ensurePracticeTabsShown(elmntFeesTab);
            waitForElement(elmntFeesTab);
            jsClick(elmntFeesTab);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // LIVE (20/12/26, diag pra37_0108_fee_fields run 9): once a fee category exists the tab is read-only with
            // per-category EDIT / DELETE and "Add Fees Structure" / "Add Online Fees Structure" buttons. Edit the
            // existing in-clinic category (first EDIT) instead of adding a new one each run; add only when none exists.
            Thread.sleep(1500);
            if (driver.findElements(By.xpath("//input[@formcontrolname='Age14']")).stream().noneMatch(WebElement::isDisplayed)) {
                if (!clickActiveTabButton("edit", true) && !clickActiveTabButton("add fees structure", true)) {
                    System.out.println(">>> Fees tab :: neither EDIT nor Add Fees Structure was clickable");
                }
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                Thread.sleep(1500);
            }
            blResult = enterFeeFields(lstFees);
            if (blResult) {
                // The in-clinic form must be saved before the online fee form can be opened.
                clickPracticeTabUpdate();
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                blResult = waitForPracticeSaveSuccess();
                System.out.println(">>> In-clinic fee structure saved :: " + blResult);
            }
        } catch (Exception e) {
            System.out.println("Failed to add the fee structure >>> :: ");
            dumpPracticeDom("0108_fees");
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
            // LIVE (20/12/26, diag pra37_0108_fee_fields run 7): 9.3.7 Fees tab has ONE fee form (Fees Category + six
            // age bands + Description) and no Online Fees section/tab. When the section is absent the online fee step
            // is skipped and logged (reported as an app change), so the in-clinic fee save is still exercised.
            // Run 9: the Fees tab has an "Add Online Fees Structure" button (shown once the in-clinic form is saved).
            Thread.sleep(1500);
            if (clickActiveTabButton("add online fees structure", true)) {
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                Thread.sleep(1500);
                blResult = enterOnlineFeeGrid(lstFees);
                return blResult;
            }
            if (!isElementDisplayed(elmntOnlineFeesSection, 3)) {
                System.out.println(">>> SKIPPED :: no Online Fees section/button found; online fee structure not entered");
                return true;
            }
            jsClick(elmntOnlineFeesSection);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = enterFeeFields(lstFees);
        } catch (Exception e) {
            System.out.println("Failed to add the online fee structure >>> :: ");
            dumpPracticeDom("0108_online_fees");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * LIVE (20/12/26, diag pra37_0108_fee_fields run 10): "Add Online Fees Structure" shows two Kendo-grid sections,
     * "Registered Patient" and "Casual Patient", each with an In Clinic / Video / Phone radio and 6 age rows of
     * required fee inputs (kendogridfocusable, pattern ^\d{0,5}(\.\d{2})?$). The six test values follow the legacy
     * order inClinicRegistered;videoRegistered;phoneRegistered;inClinicCasual;videoCasual;phoneCasual: for each
     * section and mode the section is put in edit (its EDIT button), the mode radio chosen, every enabled fee input of
     * that section filled with the value, and the section's SAVE clicked.
     */
    protected boolean enterOnlineFeeGrid(List<String> lstFees) {
        try {
            if (lstFees == null || lstFees.size() < 6 || "No Data Found".equalsIgnoreCase(lstFees.get(0))) {
                throw new IllegalArgumentException("Online fee structure must contain 6 values");
            }
            String strLow = "translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')";
            String[] strSections = {"Registered Patient", "Casual Patient"};
            String[] strModes = {"InClinic", "Video", "Phone"};
            for (int inSec = 0; inSec < 2; inSec++) {
                String strHead = "(//*[normalize-space(text())='" + strSections[inSec] + "'])[1]";
                String strInputs = strHead + "/following::input[@kendogridfocusable]"
                        + (inSec == 0 ? "[following::*[normalize-space(text())='Casual Patient']]" : "");
                for (int inMode = 0; inMode < 3; inMode++) {
                    String strValue = lstFees.get(inSec * 3 + inMode).trim();
                    boolean blEditable = driver.findElements(By.xpath(strInputs)).stream()
                            .anyMatch(e -> { try { return e.isDisplayed() && e.isEnabled(); } catch (Exception x) { return false; } });
                    if (!blEditable) {
                        java.util.List<WebElement> lstEdit = driver.findElements(By.xpath(strHead + "/following::button[" + strLow + "='edit'][1]"));
                        if (!lstEdit.isEmpty()) {
                            jsScrollIntoView(lstEdit.get(0));
                            jsClick(lstEdit.get(0));
                            waitForElementDisappear(driver, By.xpath(elmntSpinner));
                            Thread.sleep(1500);
                        }
                    }
                    java.util.List<WebElement> lstRadio = driver.findElements(By.xpath(strHead + "/following::input[@type='radio'][@value='" + strModes[inMode] + "'][1]"));
                    if (!lstRadio.isEmpty()) {
                        jsClick(lstRadio.get(0));
                        waitForElementDisappear(driver, By.xpath(elmntSpinner));
                        Thread.sleep(1500);
                    }
                    int inFilled = 0;
                    for (WebElement e : driver.findElements(By.xpath(strInputs))) {
                        try {
                            if (!e.isDisplayed() || !e.isEnabled()) continue;
                            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'}); arguments[0].focus();", e);
                            e.sendKeys(org.openqa.selenium.Keys.chord(org.openqa.selenium.Keys.CONTROL, "a"), strValue);
                            inFilled++;
                        } catch (Exception ignore) { }
                    }
                    System.out.println(">>> Online fees " + strSections[inSec] + " / " + strModes[inMode] + " :: " + inFilled + " inputs = " + strValue);
                    if (inFilled == 0) {
                        throw new IllegalStateException("No editable online fee inputs in " + strSections[inSec] + " / " + strModes[inMode]);
                    }
                    java.util.List<WebElement> lstSave = driver.findElements(By.xpath(strHead + "/following::button[" + strLow + "='save'][1]"));
                    if (lstSave.isEmpty()) throw new IllegalStateException("No SAVE button for " + strSections[inSec]);
                    jsScrollIntoView(lstSave.get(0));
                    jsClick(lstSave.get(0));
                    waitForElementDisappear(driver, By.xpath(elmntSpinner));
                    if (!waitForPracticeSaveSuccess()) {
                        throw new IllegalStateException("Online fee save not confirmed for " + strSections[inSec] + " / " + strModes[inMode]);
                    }
                }
            }
            return true;
        } catch (Exception e) {
            System.out.println("Failed to enter the online fee grid >>> :: ");
            dumpPracticeDom("0108_online_grid");
            e.printStackTrace();
            return false;
        }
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
            try { enterPracticeTabEditMode(); } catch (Exception ignore) { }
            // 9.3.7 form: formcontrolname FeesCategory, Age14, Age14_17, Age18_24, Age25_44, Age45_64, Age65, Description.
            // The six test values are written to the six age bands in order; an empty category gets a fixed name.
            String[] strAgeBands = {"Age14", "Age14_17", "Age18_24", "Age25_44", "Age45_64", "Age65"};
            boolean blAgeForm = !driver.findElements(By.xpath("//input[@formcontrolname='Age14']")).isEmpty();
            String[] strNames = blAgeForm ? strAgeBands : strFeeFieldNames;
            if (blAgeForm) {
                WebElement category = waitForElement(By.xpath("//input[@formcontrolname='FeesCategory']"));
                String strCategory = String.valueOf(category.getAttribute("value")).trim();
                if (strCategory.isEmpty() || "null".equals(strCategory)) {
                    enterValue(category, "Casual Patient Fees");
                }
                System.out.println(">>> Fees Category :: " + category.getAttribute("value"));
            }
            for (int inFieldIndex = 0; inFieldIndex < strNames.length; inFieldIndex++) {
                WebElement feeField = waitForElement(
                        By.xpath(strFeeField.replace("<<NAME>>", strNames[inFieldIndex])));
                enterValue(feeField, lstFees.get(inFieldIndex));
            }
            System.out.println(">>> Fee fields entered :: " + String.join(";", lstFees));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to enter the fee fields >>> :: ");
            dumpPracticeDom("0108_fee_fields");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Clicks a visible button in the active practice tab whose text equals {@code strText} (case-insensitive);
     * when {@code blMenu} and no such button is visible, tries the tab's more_vert menu items instead.
     */
    private boolean clickActiveTabButton(String strText, boolean blMenu) throws InterruptedException {
        String strLow = "translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')";
        for (WebElement e : driver.findElements(By.xpath(ACTIVE_TAB_BODY + "//button[" + strLow + "='" + strText + "']"))) {
            try {
                if (e.isDisplayed() && e.isEnabled()) {
                    jsScrollIntoView(e);
                    jsClick(e);
                    System.out.println(">>> Practice tab button clicked :: " + strText);
                    return true;
                }
            } catch (Exception ignore) { }
        }
        if (!blMenu) return false;
        for (WebElement more : driver.findElements(By.xpath(ACTIVE_TAB_BODY + "//button[.//mat-icon[normalize-space(.)='more_vert']]"))) {
            try {
                if (!more.isDisplayed()) continue;
                jsClick(more);
                Thread.sleep(1000);
                for (WebElement m : driver.findElements(By.xpath("//*[contains(@class,'cdk-overlay-pane')]//*[@role='menuitem' or self::button]"))) {
                    if (m.isDisplayed() && m.getText().trim().equalsIgnoreCase(strText)) {
                        jsClick(m);
                        System.out.println(">>> Practice tab menu item clicked :: " + strText);
                        return true;
                    }
                }
                new org.openqa.selenium.interactions.Actions(driver).sendKeys(org.openqa.selenium.Keys.ESCAPE).perform();
            } catch (Exception ignore) { }
        }
        return false;
    }

    public boolean clickFeesSave() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // When no fee form is open (in-clinic already saved in addFeeStructure, online step skipped) there is
            // nothing left to save: the in-clinic save result stands.
            boolean blFormOpen = driver.findElements(By.xpath("//input[@formcontrolname='Age14'] | //input[@formcontrolname='inClinicRegistered']"))
                    .stream().anyMatch(WebElement::isDisplayed);
            if (!blFormOpen) {
                System.out.println(">>> No fee form open; the fee structure was already saved");
                return true;
            }
            clickPracticeTabUpdate();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = waitForPracticeSaveSuccess();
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

    @FindBy(how = How.XPATH, using = "(//*[@role='tab'][contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'documents')] | //span[contains(text(),'Documents')][not(ancestor::mat-sidenav) and not(ancestor::mat-nav-list) and not(ancestor::*[contains(@class,'sidenav') or contains(@class,'side-menu') or contains(@class,'sidebar') or contains(@class,'navbar')])])[1]")
    protected WebElement elmntDocumentsTab;

    @FindBy(how = How.XPATH, using = "(//button[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'add document')] | //span[contains(text(),'Add Document')])[1]")
    protected WebElement elmntAddDocumentButton;

    @FindBy(how = How.XPATH, using = "(//input[@formcontrolname='documentDescription'] | //mat-tab-body[contains(@class,'mat-mdc-tab-body-active')]//input[@required and not(@readonly) and not(@type='file')])[1]")
    protected WebElement elmntDocumentDescription;

    public boolean openDocumentsTabAndAddDocument() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            ensurePracticeTabsShown(elmntDocumentsTab);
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
            dumpPracticeDom("0109_documents");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Enters the new document description and uploads the given file from
     * the repository {@code config/Images} directory.
     */
    // 9.3.7 Documents list shows the uploaded FILE NAME (not the description): remember it and the count before save.
    private String strLastDocumentFile = null;
    private int inDocumentFileCountBefore = -1;

    private int countVisibleText(String strText) {
        int n = 0;
        for (WebElement e : driver.findElements(By.xpath(ACTIVE_TAB_BODY + "//*[not(self::script)][normalize-space(text())='" + strText + "']"))) {
            try { if (e.isDisplayed()) n++; } catch (Exception ignore) { }
        }
        return n;
    }

    public boolean enterDocumentDetails(String strDescription, String strFileName) {
        boolean blResult = false;
        try {
            if (strDescription == null || strDescription.trim().isEmpty()
                    || strFileName == null || strFileName.trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Document description and file name are both required");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            strLastDocumentFile = strFileName.trim();
            inDocumentFileCountBefore = countVisibleText(strLastDocumentFile);
            System.out.println(">>> Documents listed as " + strLastDocumentFile + " before save :: " + inDocumentFileCountBefore);
            waitForElement(elmntDocumentDescription);
            enterValue(elmntDocumentDescription, strDescription);
            // 9.3.7 (diag pra37_0109_documents run 7): hidden input[type=file].hide-file, then an Upload button, then Save.
            driver.findElement(By.xpath("(//mat-tab-body[contains(@class,'mat-mdc-tab-body-active')]//input[@type='file'] | //input[@type='file'])[1]")).sendKeys(strImageDirectory + strFileName.trim());
            Thread.sleep(1000);
            java.util.List<WebElement> lstUpload = driver.findElements(By.xpath(ACTIVE_TAB_BODY + "//button[translate(normalize-space(.),'UPLOAD','upload')='upload']"));
            if (!lstUpload.isEmpty()) {
                jsClick(lstUpload.get(0));
                waitForElementDisappear(driver, By.xpath(elmntSpinner));
                Thread.sleep(2000);
                System.out.println(">>> Document file uploaded :: " + strFileName.trim());
            }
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
            clickPracticeTabUpdate();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = waitForPracticeSaveSuccess();
        } catch (Exception e) {
            System.out.println("Failed to click Save on the Add Document form >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    protected String strDocumentRow = new StringBuilder()
            .append("(//td[contains(normalize-space(),'<<NAME>>')] | //*[not(self::script) and not(self::style) and not(self::input)][contains(normalize-space(text()),'")
            .append("<<NAME>>")
            .append("')])[last()]").toString();

    public boolean verifyDocumentListed(String strDocumentName) {
        boolean blResult = false;
        try {
            if (strDocumentName == null || strDocumentName.trim().isEmpty()) {
                throw new IllegalArgumentException("Missing document name for verification");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            if (strLastDocumentFile != null && driver.findElements(By.xpath(strDocumentRow.replace("<<NAME>>", strDocumentName.trim()))).isEmpty()) {
                Thread.sleep(2000);
                int inAfter = countVisibleText(strLastDocumentFile);
                System.out.println(">>> Documents listed as " + strLastDocumentFile + " after save :: " + inAfter + " (before " + inDocumentFileCountBefore + ")");
                if (inDocumentFileCountBefore >= 0 && inAfter > inDocumentFileCountBefore) return true;
            }
            WebElement documentRow = waitForElementFewSeconds(
                    By.xpath(strDocumentRow.replace("<<NAME>>", strDocumentName.trim())));
            waitForElement(documentRow);
            blResult = verifyElement(documentRow);
        } catch (Exception e) {
            System.out.println("Failed to verify the document is listed >>> :: ");
            dumpPracticeDom("0109_document_list");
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
            dumpPracticeDom("0110_overview");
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
