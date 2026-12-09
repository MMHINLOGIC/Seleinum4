package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Provider portal "Profile & Account" flows (checklist stage 5):
 * PP-PRF-01.03 Change Address, PP-PRF-01.04 Change Phone Number,
 * PP-PRF-01.05 Update Profile, PP-PRF-02.01 Remove health centre,
 * PP-PRF-03.01 My Subscriptions, PP-PRF-03.02 / 03.03 Log-In History,
 * PP-PRF-03.04 / 03.05 Calendar.
 *
 * LIVE-CERTIFIED (UAT, 2026-12-05): My Account side menu items, the shared
 * address/phone form (formcontrolname inputs, masked "(+64)" phone inputs,
 * "Click here- If Address does not Exist" manual-entry link), the Update Profile
 * tabs, the "Success! Profile is updated successfully" toast (div.toast-success),
 * the validation "Information" dialog, the Log-In History radio options and grids,
 * and the Navigation Search options.
 *
 * NOT CERTIFIABLE on the UAT account used: the Remove control of My Health
 * Centres (the account is connected to a single centre, no Remove is rendered) and
 * the Calendar pages (the Navigation Search "Calendar" and "Calendar Settings"
 * options route to /authentication/404). Those locators are convention-based and
 * execution-pending.
 *
 * Profile edits only ever touch automation-safe fields and alternate between two
 * test-data values, so every run is a real change and the account ends in a known
 * state. The Mobile number (two-step verification) and the Preferred Name (used by
 * the login verification) are never edited.
 */
public class ProviderProfileFlowsPages extends BasePage {

    public ProviderProfileFlowsPages(WebDriver driver) {
        super(driver);
    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    // ------------------------------------------------------------------
    // Navigation (LIVE-CERTIFIED)
    // ------------------------------------------------------------------
    @FindBy(how = How.XPATH, using = "//a[contains(@class,'menu-header')][.//span[normalize-space(.)='My Account']]")
    protected WebElement elmntMyAccountMenu;

    protected String elmntMyAccountItem = "//a[contains(@class,'test-anchor')][.//span[normalize-space(.)='<<REPLACEMENT>>']]";

    @FindBy(how = How.XPATH, using = "//input[@placeholder='Navigation Search']")
    protected WebElement txtNavigationSearch;

    protected String elmntNavigationOptionTitle = "//mat-option[.//*[normalize-space(text())='<<REPLACEMENT>>']]";
    protected String elmntNavigationOptions = "//mat-option";

    // ------------------------------------------------------------------
    // Address / phone / profile forms (LIVE-CERTIFIED)
    // ------------------------------------------------------------------
    protected String elmntFieldByLabel = "//input[@id=//label[normalize-space(.)='<<REPLACEMENT>>']/@for]";

    @FindBy(how = How.XPATH, using = "//a[contains(@class,'add-address-fields')][contains(normalize-space(.),'If Address does not Exist')]")
    protected List<WebElement> lnkManualAddressEntry;

    protected String elmntPrimaryFormButton = "(//button[contains(@class,'btn-primary-pill')]"
            + "[translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='UPDATE'"
            + " or translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='SAVE'])[1]";

    protected String elmntSuccessToastMessage = "//div[contains(@class,'toast-success')]//p";
    protected String elmntInformationDialog = "//mat-dialog-container";
    protected String elmntInformationDialogOk = "//mat-dialog-container//button[normalize-space(.)='OK']";

    // ------------------------------------------------------------------
    // Update Profile tabs (LIVE-CERTIFIED)
    // ------------------------------------------------------------------
    protected String elmntProfileTab = "//div[@role='tab'][normalize-space(.)='<<REPLACEMENT>>']";
    protected String elmntActiveTabPanel = "//mat-tab-body[contains(@class,'mat-mdc-tab-body-active')]";

    // My Health Centres: connected centre cards (LIVE-CERTIFIED, single-centre account)
    protected String elmntConnectedCentreCards = "//h3[contains(normalize-space(.),'Currently connected to')]"
            + "/following-sibling::div[1]//div[contains(@class,'block-view') and not(contains(@class,'hidden'))]";
    protected String elmntConnectedCentreName = ".//p[b[contains(normalize-space(.),'Location')]]";
    // Remove control and its confirmation: CONVENTION-BASED (not rendered for a single-centre account).
    protected String elmntCentreRemove = ".//*[self::button or self::a][contains(translate(normalize-space(.),'remov','REMOV'),'REMOVE')]";
    protected String elmntConfirmButton = "//mat-dialog-container//button[contains(translate(normalize-space(.),"
            + "'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'YES') or contains(translate(normalize-space(.),"
            + "'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'REMOVE') or contains(translate(normalize-space(.),"
            + "'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'CONFIRM')]";

    // Log-In History (LIVE-CERTIFIED)
    protected String elmntHistoryOption = "//mat-radio-button[.//label[normalize-space(.)='<<REPLACEMENT>>']]//input";
    protected String elmntGridHeader = "//kendo-grid//th[@aria-label='<<REPLACEMENT>>']";
    protected String elmntGridRows = "//kendo-grid//tr[contains(@class,'k-master-row')]";

    // Calendar: CONVENTION-BASED (the calendar routes return 404 on UAT).
    protected String elmntCalendar = "//kendo-scheduler";
    protected String elmntCalendarViewButton = "//kendo-scheduler//button[normalize-space(.)='<<REPLACEMENT>>']";
    protected String elmntButtonByText = "(//button[normalize-space(.)='<<REPLACEMENT>>'])[1]";

    /** Values each edited field was changed to, keyed by field label; verified after reopening. */
    private final Map<String, String> changedFields = new LinkedHashMap<String, String>();
    private String lastFailure = "";

    public String getLastFailure() {
        return lastFailure;
    }

    private boolean fail(String reason) {
        lastFailure = reason;
        System.out.println("Provider profile flow failed >>> :: " + reason);
        return false;
    }

    private String xpath(String template, String value) {
        return template.replace("<<REPLACEMENT>>", value);
    }

    private void waitForSpinner() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
    }

    private static String normalize(String value) {
        return value == null ? "" : value.replaceAll("[\\s()+\\-]", "").toLowerCase();
    }

    // ------------------------------------------------------------------
    // Navigation
    // ------------------------------------------------------------------

    /**
     * Opens a My Account side-menu item. The My Account header toggles the
     * sub-menu, so it is only clicked while the item is hidden (expanded state
     * carries over between scenarios in the shared browser). Re-opening the page
     * that is already displayed starts from a fresh load, so a previously selected
     * Update Profile tab never hides the form.
     */
    public boolean openMyAccountItem(String strItem) {
        changedFields.clear();
        try {
            waitForSpinner();
            By item = By.xpath(xpath(elmntMyAccountItem, strItem));
            for (int attempt = 0; attempt < 2 && !isDisplayedNow(item); attempt++) {
                jsClick(waitForElementClickable(elmntMyAccountMenu));
                try {
                    waitForElement(item, 5);
                } catch (Exception collapsed) {
                    // the header click collapsed an open menu; the next attempt expands it
                }
            }
            String urlBefore = driver.getCurrentUrl();
            jsClick(waitForElement(item, 10));
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            wait.until(ExpectedConditions.urlContains("/myaccount/"));
            waitForSpinner();
            if (driver.getCurrentUrl().equals(urlBefore)) {
                // Already on this page: reload so the form shows the server state and the
                // default tab. Saves are settled first (see saveProfileFormAndGetMessage).
                driver.navigate().refresh();
                waitForSpinner();
            }
            waitForElement(By.xpath(elmntPrimaryFormButton), 30);
            waitForFormData();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return fail("My Account item '" + strItem + "' did not open its form: " + e.getMessage());
        }
    }

    /**
     * LIVE-OBSERVED: the form and its buttons render before the saved profile is
     * loaded into it, so values read or typed too early are lost. Waits until the
     * form inputs carry data and stop changing.
     */
    private void waitForFormData() {
        String script = "return Array.from(document.querySelectorAll('input[formcontrolname]'))"
                + ".filter(function(e){return e.offsetParent}).map(function(e){return e.value}).join('|');";
        org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) driver;
        final String[] previous = {null};
        final int[] stablePolls = {0};
        // Polls every 500 ms (WebDriverWait default). LIVE-OBSERVED: Update Profile loads its
        // data in stages, so the values must be non-empty and unchanged for 4 consecutive
        // polls (~2 s) before anything is typed.
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(d -> {
            String current = String.valueOf(js.executeScript(script));
            boolean same = !current.replace("|", "").trim().isEmpty() && current.equals(previous[0]);
            stablePolls[0] = same ? stablePolls[0] + 1 : 0;
            previous[0] = current;
            return stablePolls[0] >= 4;
        });
    }

    private boolean isDisplayedNow(By by) {
        List<WebElement> found = driver.findElements(by);
        return !found.isEmpty() && found.get(0).isDisplayed();
    }

    /** Brings an input to the viewport centre (clear of the sticky header) and focuses it. */
    private void focusField(WebElement field) {
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'}); arguments[0].focus();", field);
        try {
            field.click();
        } catch (org.openqa.selenium.ElementClickInterceptedException intercepted) {
            jsClick(field);
        }
    }

    /** Opens an entry of the header Navigation Search; returns false (with the reason) when it lands on 404. */
    public boolean openFromNavigationSearch(String strTitle) {
        try {
            waitForSpinner();
            WebElement search = waitForElementClickable(txtNavigationSearch);
            search.click();
            search.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
            search.sendKeys(strTitle);
            waitForElement(By.xpath(elmntNavigationOptions), 15);
            List<WebElement> exact = driver.findElements(By.xpath(xpath(elmntNavigationOptionTitle, strTitle)));
            WebElement option = exact.isEmpty() ? null : exact.get(0);
            if (option == null) {
                for (WebElement candidate : driver.findElements(By.xpath(elmntNavigationOptions))) {
                    if (candidate.getText().trim().startsWith(strTitle)) {
                        option = candidate;
                        break;
                    }
                }
            }
            if (option == null) {
                return fail("Navigation Search has no option titled '" + strTitle + "'");
            }
            jsClick(option);
            waitForSpinner();
            new WebDriverWait(driver, Duration.ofSeconds(15)).until(d -> !d.getCurrentUrl().contains("/dashboards/dashboard")
                    || d.getCurrentUrl().contains("/authentication/404"));
            if (driver.getCurrentUrl().contains("/authentication/404")) {
                return fail("Navigation Search option '" + strTitle + "' opens the 404 page ("
                        + driver.getCurrentUrl() + "): the route is not available in this portal build");
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            if (driver.getCurrentUrl().contains("/authentication/404")) {
                return fail("Navigation Search option '" + strTitle + "' opens the 404 page: the route is not available");
            }
            return fail("Could not open '" + strTitle + "' from the Navigation Search: " + e.getMessage());
        }
    }

    // ------------------------------------------------------------------
    // Address / phone / profile edits (PP-PRF-01.03 / 01.04 / 01.05)
    // ------------------------------------------------------------------

    /** Switches the address block to manual entry when the auto-suggest list is shown. */
    public boolean useManualAddressEntry() {
        try {
            waitForSpinner();
            if (!lnkManualAddressEntry.isEmpty() && lnkManualAddressEntry.get(0).isDisplayed()) {
                jsClick(lnkManualAddressEntry.get(0));
            }
            waitForElement(By.xpath(xpath(elmntFieldByLabel, "Street number/ name")), 15);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return fail("Manual address entry fields were not displayed: " + e.getMessage());
        }
    }

    public String getFieldValue(String strLabel) {
        return waitForElement(By.xpath(xpath(elmntFieldByLabel, strLabel)), 20).getAttribute("value");
    }

    /**
     * Changes the field to the first candidate value that differs from its current
     * value, so each run is a real edit. The chosen value is recorded for the
     * persistence check.
     */
    public boolean changeFieldToNextValue(String strLabel, List<String> lstCandidates) {
        try {
            WebElement field = waitForElement(By.xpath(xpath(elmntFieldByLabel, strLabel)), 20);
            if (!field.isEnabled() || field.getAttribute("readonly") != null) {
                return fail("Profile field '" + strLabel + "' is read-only");
            }
            String current = normalize(field.getAttribute("value"));
            String next = null;
            for (String candidate : lstCandidates) {
                if (!normalize(candidate).equals(current)) {
                    next = candidate.trim();
                    break;
                }
            }
            if (next == null) {
                return fail("No test-data value for '" + strLabel + "' differs from the current value " + current);
            }
            focusField(field);
            field.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
            field.sendKeys(next);
            field.sendKeys(Keys.TAB);
            if ("true".equals(field.getAttribute("aria-invalid"))) {
                return fail("Profile field '" + strLabel + "' rejected the value '" + next + "'");
            }
            changedFields.put(strLabel, next);
            System.out.println("Profile field '" + strLabel + "' changed to '" + next + "' >>> :: ");
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return fail("Could not change profile field '" + strLabel + "': " + e.getMessage());
        }
    }

    /** Clicks the form's Update / Save button and returns the success toast message ("" when none). */
    public String saveProfileFormAndGetMessage() {
        try {
            // A late data load can overwrite typed values; the toast would still report success.
            for (Map.Entry<String, String> entry : changedFields.entrySet()) {
                WebElement field = driver.findElement(By.xpath(xpath(elmntFieldByLabel, entry.getKey())));
                if (!normalize(field.getAttribute("value")).equals(normalize(entry.getValue()))) {
                    System.out.println("Profile field '" + entry.getKey() + "' was reset by the page; re-entering >>> :: ");
                    focusField(field);
                    field.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
                    field.sendKeys(entry.getValue());
                    field.sendKeys(Keys.TAB);
                }
            }
            WebElement button = waitForElementClickable(By.xpath(elmntPrimaryFormButton));
            jsScrollIntoView(button);
            jsClick(button);
            // LIVE-OBSERVED: the toast normally shows within 2 s, but a slow UAT save once took over 20 s.
            WebDriverWait toastWait = new WebDriverWait(driver, Duration.ofSeconds(45));
            toastWait.until(ExpectedConditions.or(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath(elmntSuccessToastMessage)),
                    ExpectedConditions.visibilityOfElementLocated(By.xpath(elmntInformationDialog))));
            if (!driver.findElements(By.xpath(elmntInformationDialog)).isEmpty()) {
                String dialog = driver.findElement(By.xpath(elmntInformationDialog)).getText().replaceAll("\\s+", " ").trim();
                jsClick(driver.findElement(By.xpath(elmntInformationDialogOk)));
                fail("The form was rejected: " + dialog);
                return "";
            }
            String message = driver.findElement(By.xpath(elmntSuccessToastMessage)).getText().trim();
            // LIVE-OBSERVED: Update Profile shows the toast before its save request settles;
            // leaving the page while the toast is up can drop the change.
            new WebDriverWait(driver, Duration.ofSeconds(20))
                    .until(ExpectedConditions.invisibilityOfElementLocated(By.xpath(elmntSuccessToastMessage)));
            waitForSpinner();
            return message;
        } catch (Exception e) {
            e.printStackTrace();
            fail("No success message after saving the profile form: " + e.getMessage());
            return "";
        }
    }

    /** Reopens the My Account item and checks every changed field kept its new value. */
    public boolean verifyChangedFieldsPersisted(String strItem) {
        Map<String, String> expected = new LinkedHashMap<String, String>(changedFields);
        if (expected.isEmpty()) {
            return fail("No profile field was changed in this scenario");
        }
        if (!openMyAccountItem(strItem)) {
            return false;
        }
        List<String> mismatches = new ArrayList<String>();
        for (Map.Entry<String, String> entry : expected.entrySet()) {
            String actual = getFieldValue(entry.getKey());
            if (!normalize(actual).equals(normalize(entry.getValue()))) {
                mismatches.add(entry.getKey() + " expected '" + entry.getValue() + "' but was '" + actual + "'");
            }
        }
        changedFields.putAll(expected);
        return mismatches.isEmpty() || fail("Profile changes were not saved: " + mismatches);
    }

    // ------------------------------------------------------------------
    // Update Profile tabs (PP-PRF-02.01 / 03.01 / 03.02 / 03.03)
    // ------------------------------------------------------------------

    public boolean openProfileTab(String strTab) {
        try {
            waitForSpinner();
            jsClick(waitForElementClickable(By.xpath(xpath(elmntProfileTab, strTab))));
            waitForSpinner();
            WebElement heading = waitForElement(By.xpath(elmntActiveTabPanel + "//h1"), 20);
            return heading.getText().trim().equalsIgnoreCase(strTab)
                    || fail("Tab '" + strTab + "' opened '" + heading.getText().trim() + "'");
        } catch (Exception e) {
            e.printStackTrace();
            return fail("Profile tab '" + strTab + "' did not open: " + e.getMessage());
        }
    }

    public List<String> getConnectedHealthCentres() {
        List<String> names = new ArrayList<String>();
        waitForSpinner();
        waitForElement(By.xpath("//h3[contains(normalize-space(.),'Currently connected to')]"), 20);
        for (WebElement card : driver.findElements(By.xpath(elmntConnectedCentreCards))) {
            List<WebElement> location = card.findElements(By.xpath(elmntConnectedCentreName));
            if (!location.isEmpty()) {
                names.add(location.get(0).getText().replaceFirst("(?i)^\\s*Location:\\s*", "").trim());
            }
        }
        return names;
    }

    /** CONVENTION-BASED: removes the named centre through its card's Remove control and confirmation. */
    public boolean removeConnectedHealthCentre(String strCentre) {
        try {
            for (WebElement card : driver.findElements(By.xpath(elmntConnectedCentreCards))) {
                if (!card.getText().contains(strCentre)) {
                    continue;
                }
                List<WebElement> remove = card.findElements(By.xpath(elmntCentreRemove));
                if (remove.isEmpty()) {
                    return fail("The connected centre '" + strCentre + "' shows no Remove control");
                }
                jsClick(remove.get(0));
                List<WebElement> confirm = new WebDriverWait(driver, Duration.ofSeconds(10))
                        .until(d -> d.findElements(By.xpath(elmntConfirmButton)));
                if (!confirm.isEmpty()) {
                    jsClick(confirm.get(0));
                }
                waitForSpinner();
                return true;
            }
            return fail("'" + strCentre + "' is not a connected health centre");
        } catch (Exception e) {
            e.printStackTrace();
            return fail("Could not remove health centre '" + strCentre + "': " + e.getMessage());
        }
    }

    /** Text of the active profile tab panel (used for My Subscriptions). */
    public String getActiveTabPanelText() {
        return waitForElement(By.xpath(elmntActiveTabPanel), 20).getText().replaceAll("\\s+", " ").trim();
    }

    public boolean selectLoginHistoryOption(String strOption) {
        try {
            waitForSpinner();
            // The Material radio's native input is visually hidden: wait for presence, click through JS.
            By option = By.xpath(xpath(elmntHistoryOption, strOption));
            new WebDriverWait(driver, Duration.ofSeconds(20)).until(ExpectedConditions.presenceOfElementLocated(option));
            jsClick(driver.findElement(option));
            waitForSpinner();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return fail("Log-In History option '" + strOption + "' could not be selected: " + e.getMessage());
        }
    }

    /** Returns the headers of the expected list that are NOT displayed in the active grid. */
    public List<String> missingGridHeaders(List<String> lstHeaders) {
        List<String> missing = new ArrayList<String>();
        for (String header : lstHeaders) {
            List<WebElement> found = driver.findElements(By.xpath(elmntActiveTabPanel + xpath(elmntGridHeader, header.trim())));
            if (found.isEmpty() || !found.get(0).isDisplayed()) {
                try {
                    waitForElement(By.xpath(elmntActiveTabPanel + xpath(elmntGridHeader, header.trim())), 10);
                } catch (Exception e) {
                    missing.add(header.trim());
                }
            }
        }
        return missing;
    }

    public int getGridRowCount() {
        waitForSpinner();
        return driver.findElements(By.xpath(elmntActiveTabPanel + elmntGridRows)).size();
    }

    // ------------------------------------------------------------------
    // Calendar (PP-PRF-03.04 / 03.05) - CONVENTION-BASED
    // ------------------------------------------------------------------

    public boolean isCalendarDisplayed() {
        try {
            waitForElement(By.xpath(elmntCalendar), 20);
            return true;
        } catch (Exception e) {
            return fail("The calendar is not displayed on " + driver.getCurrentUrl());
        }
    }

    public boolean selectCalendarView(String strView) {
        try {
            WebElement view = waitForElementClickable(By.xpath(xpath(elmntCalendarViewButton, strView)));
            jsClick(view);
            waitForSpinner();
            WebElement selected = driver.findElement(By.xpath(xpath(elmntCalendarViewButton, strView)));
            return "true".equals(selected.getAttribute("aria-pressed"))
                    || String.valueOf(selected.getAttribute("class")).contains("selected")
                    || fail("Calendar view '" + strView + "' was not selected");
        } catch (Exception e) {
            e.printStackTrace();
            return fail("Calendar view '" + strView + "' is not available: " + e.getMessage());
        }
    }

    public boolean clickButton(String strText) {
        try {
            jsClick(waitForElementClickable(By.xpath(xpath(elmntButtonByText, strText))));
            waitForSpinner();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return fail("Button '" + strText + "' is not available: " + e.getMessage());
        }
    }

    public boolean enterFieldByLabel(String strLabel, String strValue) {
        try {
            WebElement field = waitForElement(By.xpath(xpath(elmntFieldByLabel, strLabel)), 15);
            focusField(field);
            field.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
            field.sendKeys(strValue);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return fail("Field '" + strLabel + "' is not available: " + e.getMessage());
        }
    }

    public boolean isTextDisplayed(String strText) {
        return !driver.findElements(By.xpath("//*[normalize-space(text())=" + literal(strText) + "]")).isEmpty();
    }

    // ------------------------------------------------------------------
    // PP-PRF-01.02 Change Email Address
    // NOT VERIFIED LIVE: the provider "Change Email" entry point and its form.
    // Entry is tried in order: My Account side menu item containing "Email",
    // the header Profile > Profile sub-menu item containing "Email", then the
    // Navigation Search. The form fields are found by type/placeholder; the
    // 6-digit code comes from cap.utilities.EmailOtp when the mailbox is
    // configured (it must receive the code for the new address), otherwise
    // from the fixed &PROVIDER_OTP& test data.
    // ------------------------------------------------------------------
    protected String elmntMyAccountItemContains = "//a[contains(@class,'test-anchor')][.//span[contains(translate(normalize-space(.),"
            + "'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'email')]]";
    protected String elmntHeaderProfile = "//mat-toolbar//button[normalize-space(.)='Profile']";
    protected String elmntMenuItemContainsEmail = "//div[contains(@class,'mat-mdc-menu-panel')]//*[self::button or self::a]"
            + "[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'email')]";
    protected String txtNewEmail = "(//form//input[@type='email' or contains(translate(@placeholder,'EMAIL','email'),'email')"
            + " or contains(translate(@formcontrolname,'EMAIL','email'),'email')][not(@readonly) and not(@disabled)])[1]";
    protected String txtConfirmEmail = "(//form//input[@type='email' or contains(translate(@placeholder,'EMAIL','email'),'email')"
            + " or contains(translate(@formcontrolname,'EMAIL','email'),'email')][not(@readonly) and not(@disabled)])[2]";
    protected String txtCurrentPassword = "(//form//input[@type='password'])[1]";
    protected String txtEmailChangeCode = "//input[contains(translate(@placeholder,'CODE','code'),'code') or @maxlength='6' or @autocomplete='one-time-code']";
    protected String elmntButtonContains = "//button[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'<<REPLACEMENT>>')]";

    /** Opens the provider Change Email form. */
    public boolean openChangeEmail() {
        try {
            waitForSpinner();
            if (driver.findElements(By.xpath(elmntMyAccountItemContains)).isEmpty()
                    || !driver.findElements(By.xpath(elmntMyAccountItemContains)).get(0).isDisplayed()) {
                jsClick(waitForElementClickable(elmntMyAccountMenu));
                waitForSeconds(1);
            }
            List<WebElement> item = driver.findElements(By.xpath(elmntMyAccountItemContains));
            if (item.isEmpty()) {
                jsClick(waitForElementClickable(By.xpath(elmntHeaderProfile)));
                waitForSeconds(1);
                List<WebElement> profile = driver.findElements(By.xpath(
                        "//div[contains(@class,'mat-mdc-menu-panel')]//button[normalize-space(.)='Profile']"));
                if (!profile.isEmpty()) {
                    jsClick(profile.get(0));
                    waitForSeconds(1);
                }
                item = driver.findElements(By.xpath(elmntMenuItemContainsEmail));
            }
            if (item.isEmpty()) {
                return openFromNavigationSearch("Change Email")
                        || fail("The Change Email entry was not found in My Account, the Profile menu or the Navigation Search");
            }
            jsClick(item.get(0));
            waitForSpinner();
            waitForElement(By.xpath(txtNewEmail), 30);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return fail("Change Email did not open: " + e.getMessage());
        }
    }

    /** Enters the new email twice and the password, saves, enters the 6-digit code and waits for the success message. */
    public boolean changeEmailAddress(String strNewEmail, String strPassword) {
        try {
            java.time.Instant codeRequestedAfter = java.time.Instant.now();
            typeInto(txtNewEmail, strNewEmail);
            if (!driver.findElements(By.xpath(txtConfirmEmail)).isEmpty()) {
                typeInto(txtConfirmEmail, strNewEmail);
            }
            if (!driver.findElements(By.xpath(txtCurrentPassword)).isEmpty()) {
                typeInto(txtCurrentPassword, strPassword);
            }
            if (!clickFirstButtonContaining("save") && !clickFirstButtonContaining("change")
                    && !clickFirstButtonContaining("update") && !clickFirstButtonContaining("submit")) {
                return fail("No Save / Change button on the Change Email form");
            }
            if (waitForElementToAppear(driver, By.xpath(txtEmailChangeCode), 60)) {
                String code = cap.utilities.EmailOtp.isConfigured()
                        ? cap.utilities.EmailOtp.fetchLatestCode(codeRequestedAfter)
                        : cap.utilities.TestDataUtil.getValue("&PROVIDER_OTP&");
                driver.findElement(By.xpath(txtEmailChangeCode)).sendKeys(code);
                if (!clickFirstButtonContaining("verify") && !clickFirstButtonContaining("confirm")
                        && !clickFirstButtonContaining("submit")) {
                    clickFirstButtonContaining("continue");
                }
            }
            boolean saved = waitForElementToAppear(driver, By.xpath(elmntSuccessToastMessage + " | //h4[contains(text(),'Success')]"), 60);
            clickFirstButtonContaining("ok");
            System.out.println("Provider email changed to " + strNewEmail + " >>> :: " + saved);
            return saved || fail("No success message after changing the email to " + strNewEmail);
        } catch (Exception e) {
            e.printStackTrace();
            return fail("Changing the email failed: " + e.getMessage());
        }
    }

    private void typeInto(String strXpath, String strValue) {
        WebElement input = waitForElement(By.xpath(strXpath), 30);
        focusField(input);
        input.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
        input.sendKeys(strValue);
    }

    private boolean clickFirstButtonContaining(String strText) {
        for (WebElement button : driver.findElements(By.xpath(xpath(elmntButtonContains, strText)))) {
            if (button.isDisplayed() && button.isEnabled()) {
                jsClick(button);
                waitForSpinner();
                return true;
            }
        }
        return false;
    }

    private static String literal(String text) {
        if (!text.contains("'")) {
            return "'" + text + "'";
        }
        return "concat('" + text.replace("'", "',\"'\",'") + "')";
    }
}
