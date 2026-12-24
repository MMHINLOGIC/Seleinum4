package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * Provider portal "Search Patients" and the patient record (checklist stage 13,
 * Patient Records): PP-PAT-01 find a patient (name search, auto-suggest,
 * advanced search), PP-PAT-02 actions on the patient record (goals, address map),
 * PP-PAT-03 Health Summary tabs (Health Centre / patient entries, Location Name,
 * More Info), PP-PAT-05 Journal, PP-PAT-06 Health Indicators (17 indicator tabs,
 * add / edit / delete per indicator, summary graph filters) and the patient's
 * own Health Indicators page (provider entries are visible to the patient).
 *
 * LIVE-CERTIFIED (UAT, 2026-12-08):
 * - Search Patients: health centre mat-select, "Last Name First Name" /
 *   "First Name Last Name" radios, kendo combobox input (input.k-input-inner),
 *   "Auto Suggest" and "Advanced Search" slide toggles (button[role=switch]),
 *   advanced fields in mat-form-fields labelled Date of Birth, From age, To age,
 *   Gender, NHI #, City, Suburb, E-mail Address, the SEARCH submit pill.
 * - Patient card: h3 "Back to search", a.card-link actions (Send a Message,
 *   Care Plan, View Goals, View Health Indicator, View Health Summary,
 *   View Journal (n)) and the address map icon i.icon-cent-map-marker-popular.
 * - Health Summary: mat-tab labels PRESCRIPTIONS(n) ... RECALLS (n), the active
 *   mat-tab-body holds radios "Entries From Health Centre(s)" / "Entries From
 *   &lt;patient&gt;", the kendo-grid and an info icon per row opening a k-dialog
 *   with "Location Name" and a CLOSE button. Lab Results and Recalls have no
 *   patient entries radio.
 * - Health Indicators: mat-tab labels SUMMARY + 17 indicators. Each indicator
 *   tab has "Add New" (slide tray div.slide-tray-content, "Confirm &amp; Save"),
 *   a grid Measured Date | Value | Comments | Location Name | Provider Name |
 *   Actions, row buttons [1] edit (mat-drawer, input measurement, SAVE) and
 *   [2] delete (mat-dialog YES). Toasts "Data saved Successfully" and
 *   "Deleted successfully". Adding a BMI also creates Height and Weight entries.
 * - SUMMARY tab: radios All / Patient Entries / Entries From Health Centre(s),
 *   Line Chart / Bar Chart, Time Period mat-select, one mat-checkbox per
 *   indicator, "Apply Filter" button and a kendo-chart (line markers are svg
 *   circles, bars have none).
 * - Patient portal: /myhealth/health-indicators/summary, category tabs and
 *   indicator tabs (div[role=tab]), "ALL / MY ENTRIES / HEALTH CENTRE" tabs
 *   (a[role=tab]) and the same grid.
 */
public class ProviderPatientRecordsPages extends BasePage {

    public ProviderPatientRecordsPages(WebDriver driver) {
        super(driver);
    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    private static final String UPPER = "'ABCDEFGHIJKLMNOPQRSTUVWXYZ'";
    private static final String LOWER = "'abcdefghijklmnopqrstuvwxyz'";

    // ------------------------------------------------------------------
    // Search Patients (LIVE-CERTIFIED)
    // ------------------------------------------------------------------
    protected String elmntSearchPatientsMenu = "//a[contains(@class,'menu-header')][@routerlink='/practice/search-patients']";
    protected String elmntSearchPatientsHeader = "//h1[contains(@class,'view-info')][contains(normalize-space(.),'Search Patients')]";
    protected String elmntHealthCentreSelect = "//mat-select[@aria-labelledby=//label[normalize-space(.)='Health centre']/@id]";
    protected String elmntSearchOrderLabel = "//mat-radio-button//label[normalize-space(.)='<<REPLACEMENT>>']";
    protected String elmntPatientNameInput = "//input[contains(@class,'k-input-inner')][@role='combobox'] | //mat-form-field[.//mat-label[contains(normalize-space(.),'Patient Name')]]//input | //input[@placeholder='Patient Name']";
    protected String elmntToggle = "//button[@role='switch'][@id=//label[normalize-space(.)='<<REPLACEMENT>>']/@for]";
    protected String elmntSuggestOption = "//*[@role='option'][contains(normalize-space(.),'<<REPLACEMENT>>')]";
    protected String elmntSearchButton = "//button[@type='submit'][contains(@class,'btn-primary-pill')]";
    protected String elmntFormField = "//mat-form-field[.//label[normalize-space(.)='<<REPLACEMENT>>']]";
    protected String elmntOption = "//mat-option[normalize-space(.)='<<REPLACEMENT>>']";

    // ------------------------------------------------------------------
    // Patient card (LIVE-CERTIFIED)
    // ------------------------------------------------------------------
    protected String elmntBackToSearch = "//h3[normalize-space(.)='Back to search']";
    protected String elmntCardLink = "//a[contains(@class,'card-link')][starts-with(normalize-space(.),'<<REPLACEMENT>>')]";
    protected String elmntMapIcon = "//i[contains(@class,'icon-cent-map-marker-popular')]";

    // ------------------------------------------------------------------
    // Tabs, grids, dialogs (LIVE-CERTIFIED)
    // ------------------------------------------------------------------
    protected String elmntTab = "//div[@role='tab'][starts-with(translate(normalize-space(.)," + LOWER + "," + UPPER + "),'<<REPLACEMENT>>')]";
    protected String elmntExactTab = "//div[@role='tab'][translate(normalize-space(.)," + LOWER + "," + UPPER + ")='<<REPLACEMENT>>']";
    protected String elmntActiveBody = "//mat-tab-body[contains(@class,'mat-mdc-tab-body-active')]";
    protected String elmntGridHeaders = "//kendo-grid//th[@role='columnheader']";
    protected String elmntGridRows = "//kendo-grid//tbody/tr[td]";
    protected String elmntDialog = "//div[contains(@class,'k-dialog')]";
    protected String elmntSuccessToast = "//div[contains(@class,'toast-success')]";
    protected String elmntAnyToast = "//*[contains(@class,'toast-content') or contains(@class,'toast-message')]";
    protected String strNoRecordsText = "No records available";

    // ------------------------------------------------------------------
    // Health indicators (LIVE-CERTIFIED)
    // ------------------------------------------------------------------
    protected String elmntAddNewButton = "//button[translate(normalize-space(.)," + LOWER + "," + UPPER + ")='ADD NEW']";
    protected String elmntTray = "//div[contains(@class,'slide-tray-content')]";
    protected String elmntDrawer = "//mat-drawer";
    protected String elmntDialogYes = "//mat-dialog-container//button[translate(normalize-space(.)," + LOWER + "," + UPPER + ")='YES']";

    private String lastFailure = "";

    public String getLastFailure() {
        return lastFailure;
    }

    private boolean fail(String reason) {
        lastFailure = reason;
        System.out.println("Provider patient records flow failed >>> :: " + reason);
        takeScreenshot(driver);
        return false;
    }

    private static String xpath(String template, String value) {
        return template.replace("<<REPLACEMENT>>", value);
    }

    private static String collapse(String value) {
        return value == null ? "" : value.replaceAll("\\s+", " ").trim();
    }

    private static String normalize(String value) {
        return value == null ? "" : value.toLowerCase().replaceAll("[^a-z0-9]", "");
    }

    private JavascriptExecutor js() {
        return (JavascriptExecutor) driver;
    }

    private void waitForSpinner() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
    }

    private void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private WebElement firstDisplayed(By by) {
        for (WebElement element : driver.findElements(by)) {
            try {
                if (element.isDisplayed()) {
                    return element;
                }
            } catch (Exception stale) {
                // re-rendered while scanning
            }
        }
        return null;
    }

    private WebElement waitDisplayed(By by, int seconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(seconds)).until(d -> firstDisplayed(by));
    }

    private void centre(WebElement element) {
        js().executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    }

    private void safeClick(WebElement element) {
        centre(element);
        try {
            element.click();
        } catch (Exception intercepted) {
            jsClick(element);
        }
    }

    private String bodyText() {
        return collapse(driver.findElement(By.tagName("body")).getText());
    }

    /** Text of the visible toasts (success or error), used to explain failures. */
    private String toastText() {
        List<String> texts = new ArrayList<String>();
        for (WebElement toast : driver.findElements(By.xpath(elmntAnyToast))) {
            try {
                String text = collapse(toast.getText());
                if (!text.isEmpty()) {
                    texts.add(text);
                }
            } catch (Exception stale) {
                // toast closed while reading
            }
        }
        return String.join(" | ", texts);
    }

    private String waitForSuccessToast(String strExpected) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(20)).until(d -> toastText().toLowerCase().contains(strExpected.toLowerCase()));
        } catch (Exception none) {
            // the caller checks the text
        }
        String text = toastText();
        waitForElementDisappear(driver, By.xpath(elmntSuccessToast));
        return text;
    }

    public static String today() {
        return LocalDate.now().format(DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH));
    }

    // ------------------------------------------------------------------
    // Search Patients
    // ------------------------------------------------------------------

    /** Clicks OK / Close on any leftover information dialog (e.g. the survey "You must select an answer" popup). */
    private void dismissInfoDialogs() {
        for (int inTry = 0; inTry < 3; inTry++) {
            java.util.List<WebElement> lst = driver.findElements(By.xpath("//mat-dialog-container//button[normalize-space(.)='OK' or normalize-space(.)='Ok' or normalize-space(.)='Close']"));
            if (lst.isEmpty()) { break; }
            for (WebElement b : lst) { try { jsClick(b); } catch (Exception ignore) { } }
            pause(800);
        }
        try { driver.findElement(By.tagName("body")).sendKeys(Keys.ESCAPE); } catch (Exception ignore) { }
    }

    /** Opens Search Patients from the side menu; reloads it when already open so no search carries over. */
    public boolean openSearchPatients() {
        try {
            dismissInfoDialogs();
            waitForSpinner();
            if (driver.getCurrentUrl().contains("/practice/search-patients")) {
                driver.navigate().refresh();
            } else {
                WebElement menu = waitForElement(By.xpath(elmntSearchPatientsMenu), 30);
                jsClick(menu);
            }
            waitForSpinner();
            waitDisplayed(By.xpath(elmntSearchPatientsHeader), 30);
            waitDisplayed(By.xpath(elmntPatientNameInput), 30);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return fail("Search Patients did not open: " + e.getMessage());
        }
    }

    private boolean selectMatOption(WebElement select, String strValue, String strName) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(15)).until(d -> !collapse(select.getText()).isEmpty());
        } catch (Exception noDefault) {
            // a select without a default value is opened below
        }
        if (collapse(select.getText()).equals(strValue)) {
            return true;
        }
        centre(select);
        select.click();
        WebElement option = waitDisplayed(By.xpath(xpath(elmntOption, strValue)), 15);
        jsClick(option);
        waitForSpinner();
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10)).until(d -> collapse(select.getText()).equals(strValue));
            return true;
        } catch (Exception e) {
            return fail("The " + strName + " '" + strValue + "' was not selected; it shows '" + collapse(select.getText()) + "'");
        }
    }

    public boolean selectHealthCentre(String strHealthCentre) {
        try {
            WebElement select = waitDisplayed(By.xpath(elmntHealthCentreSelect), 30);
            return selectMatOption(select, strHealthCentre, "health centre");
        } catch (Exception e) {
            e.printStackTrace();
            return fail("Health centre '" + strHealthCentre + "' could not be selected: " + e.getMessage());
        }
    }

    public boolean selectSearchOrder(String strSearchOrder) {
        try {
            WebElement label = waitDisplayed(By.xpath(xpath(elmntSearchOrderLabel, strSearchOrder)), 15);
            safeClick(label);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return fail("Search order '" + strSearchOrder + "' could not be selected: " + e.getMessage());
        }
    }

    /** Switches a slide toggle ("Auto Suggest", "Advanced Search") on or off. */
    public boolean setToggle(String strToggle, boolean blOn) {
        try {
            WebElement toggle = waitDisplayed(By.xpath(xpath(elmntToggle, strToggle)), 15);
            if (Boolean.parseBoolean(toggle.getAttribute("aria-checked")) != blOn) {
                safeClick(toggle);
                new WebDriverWait(driver, Duration.ofSeconds(10))
                        .until(d -> Boolean.parseBoolean(toggle.getAttribute("aria-checked")) == blOn);
            }
            pause(800);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return fail("The '" + strToggle + "' toggle could not be switched " + (blOn ? "on" : "off") + ": " + e.getMessage());
        }
    }

    public boolean typePatientName(String strText) {
        try {
            WebElement input = waitDisplayed(By.xpath(elmntPatientNameInput), 15);
            safeClick(input);
            input.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
            input.sendKeys(strText);
            pause(1500);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return fail("The patient name '" + strText + "' could not be typed: " + e.getMessage());
        }
    }

    public boolean selectSuggestion(String strOptionText) {
        try {
            WebElement option = waitDisplayed(By.xpath(xpath(elmntSuggestOption, strOptionText)), 20);
            safeClick(option);
            pause(1000);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return fail("The auto-suggest list did not offer '" + strOptionText + "'");
        }
    }

    public boolean clickSearch() {
        try {
            WebElement search = waitDisplayed(By.xpath(elmntSearchButton), 15);
            safeClick(search);
            waitForSpinner();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return fail("The SEARCH button could not be clicked: " + e.getMessage());
        }
    }

    /**
     * Fills the Advanced Search fields from "Label=value" pairs: a mat-select gets
     * the option with that text, an input gets the typed value.
     */
    public boolean fillAdvancedSearch(List<String> lstFields) {
        for (String field : lstFields) {
            int split = field.indexOf('=');
            if (split < 1) {
                return fail("Advanced search field '" + field + "' must be 'Label=value'");
            }
            String label = field.substring(0, split).trim();
            String value = field.substring(split + 1).trim();
            try {
                WebElement formField = waitDisplayed(By.xpath(xpath(elmntFormField, label)), 15);
                List<WebElement> selects = formField.findElements(By.xpath(".//mat-select"));
                if (!selects.isEmpty()) {
                    if (!selectMatOption(selects.get(0), value, label)) {
                        return false;
                    }
                } else {
                    WebElement input = formField.findElement(By.xpath(".//input"));
                    centre(input);
                    input.click();
                    input.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
                    input.sendKeys(value);
                }
            } catch (Exception e) {
                e.printStackTrace();
                return fail("Advanced search field '" + label + "' could not be set to '" + value + "': " + e.getMessage());
            }
        }
        return true;
    }

    /** Waits for the patient card (h3 "Back to search" + "View Health Summary") of the expected patient. */
    public boolean waitForPatientCard(String strPatientName) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(30)).until(d ->
                    firstDisplayed(By.xpath(elmntBackToSearch)) != null
                            && firstDisplayed(By.xpath(xpath(elmntCardLink, "View Health Summary"))) != null);
        } catch (Exception e) {
            String toast = toastText();
            return fail("The patient details card did not open after Search"
                    + (toast.isEmpty() ? "" : " - the app showed: '" + toast + "'"));
        }
        String text = bodyText();
        if (!text.toUpperCase().contains(strPatientName.toUpperCase())) {
            return fail("The patient card does not show '" + strPatientName + "'");
        }
        takeScreenshot(driver);
        System.out.println("Patient card opened >>> :: " + strPatientName);
        return true;
    }

    /** Search results area ("Back to search" view): the message (e.g. "No records available") must be displayed. */
    public boolean verifySearchMessageDisplayed(String strMessage) {
        By message = By.xpath("//*[not(self::script)][contains(normalize-space(text()),'" + strMessage + "')]");
        try {
            WebElement element = new WebDriverWait(driver, Duration.ofSeconds(30)).until(d -> firstDisplayed(message));
            centre(element);
            takeScreenshot(driver);
            System.out.println("Search results message displayed >>> :: " + collapse(element.getText()));
            return true;
        } catch (Exception e) {
            return fail("The search results do not show the message '" + strMessage + "'");
        }
    }

    /** Advanced search results: the page (card or list) must show every expected text. */
    public boolean verifySearchResultsContain(List<String> lstExpected) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(30)).until(d -> {
                String text = bodyText().toUpperCase();
                for (String expected : lstExpected) {
                    if (!text.contains(expected.toUpperCase())) {
                        return false;
                    }
                }
                return true;
            });
            takeScreenshot(driver);
            return true;
        } catch (Exception e) {
            String toast = toastText();
            return fail("The advanced search results do not show " + lstExpected
                    + (toast.isEmpty() ? "" : " - the app showed: '" + toast + "'"));
        }
    }

    // ------------------------------------------------------------------
    // Patient card actions
    // ------------------------------------------------------------------

    public boolean openCardLink(String strLink) {
        try {
            WebElement link = waitDisplayed(By.xpath(xpath(elmntCardLink, strLink)), 20);
            safeClick(link);
            waitForSpinner();
            pause(2500);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return fail("The patient record action '" + strLink + "' is not displayed");
        }
    }

    /** Clicks the address map icon; a Google map (new window, iframe or map canvas) must open. */
    public boolean openAddressMap() {
        WebElement icon = firstDisplayed(By.xpath(elmntMapIcon));
        if (icon == null) {
            return fail("The map icon is not displayed on the patient address");
        }
        String originalWindow = driver.getWindowHandle();
        Set<String> before = driver.getWindowHandles();
        String urlBefore = driver.getCurrentUrl();
        safeClick(icon);
        for (int i = 0; i < 20; i++) {
            pause(500);
            Set<String> after = driver.getWindowHandles();
            if (after.size() > before.size()) {
                for (String handle : after) {
                    if (!before.contains(handle)) {
                        driver.switchTo().window(handle);
                        String url = driver.getCurrentUrl();
                        driver.close();
                        driver.switchTo().window(originalWindow);
                        if (url.contains("google") && url.contains("map")) {
                            System.out.println("Address map opened >>> :: " + url);
                            return true;
                        }
                        return fail("The map icon opened '" + url + "' instead of a Google map");
                    }
                }
            }
            if (!driver.getCurrentUrl().equals(urlBefore) && driver.getCurrentUrl().contains("google")) {
                driver.navigate().back();
                return true;
            }
            Object mapShown = js().executeScript(
                    "return !!Array.from(document.querySelectorAll('iframe,div.gm-style,google-map'))"
                            + ".find(e=>e.getBoundingClientRect().width>0&&(e.tagName!='IFRAME'||/google/.test(e.src||'')));");
            if (Boolean.TRUE.equals(mapShown)) {
                takeScreenshot(driver);
                return true;
            }
        }
        return fail("Clicking the map icon on the patient address did not open a Google map");
    }

    // ------------------------------------------------------------------
    // Tabs and grids (scoped to the active tab body when there is one)
    // ------------------------------------------------------------------

    /**
     * Tab strips with many tabs (Health Indicators) paginate: tabs past the edge exist in the DOM but are
     * hidden. Clicks the "next" pagination arrow (or scrolls the tab into view) until the tab is shown.
     */
    private void revealTab(String strXpath) {
        for (int inTry = 0; inTry < 15; inTry++) {
            java.util.List<WebElement> lst = driver.findElements(By.xpath(strXpath));
            if (lst.isEmpty()) { pause(1000); continue; }
            try { if (lst.get(0).isDisplayed() && lst.get(0).getRect().getWidth() > 0) {
                js().executeScript("arguments[0].scrollIntoView({block:'nearest',inline:'center'});", lst.get(0));
                return; } } catch (Exception ignore) { }
            java.util.List<WebElement> lstNext = driver.findElements(By.xpath("//*[contains(@class,'mat-tab-header-pagination-after') or contains(@class,'mat-mdc-tab-header-pagination-after')][not(contains(@class,'disabled'))]"));
            boolean blClicked = false;
            for (WebElement next : lstNext) {
                try { if (next.isDisplayed()) { next.click(); blClicked = true; break; } } catch (Exception ignore) { }
            }
            if (!blClicked) {
                try { js().executeScript("arguments[0].scrollIntoView({block:'nearest',inline:'center'});", lst.get(0)); } catch (Exception ignore) { }
            }
            pause(400);
        }
    }

    public boolean openTab(String strTab) {
        try {
            revealTab(xpath(elmntTab, strTab.toUpperCase()));
            WebElement tab = waitDisplayed(By.xpath(xpath(elmntTab, strTab.toUpperCase())), 20);
            safeClick(tab);
            waitForSpinner();
            new WebDriverWait(driver, Duration.ofSeconds(15)).until(d -> "true".equals(tab.getAttribute("aria-selected")));
            pause(2500);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return fail("The tab '" + strTab + "' could not be opened: " + e.getMessage());
        }
    }

    public boolean openExactTab(String strTab) {
        try {
            revealTab(xpath(elmntExactTab, strTab.toUpperCase()));
            WebElement tab = waitDisplayed(By.xpath(xpath(elmntExactTab, strTab.toUpperCase())), 20);
            safeClick(tab);
            waitForSpinner();
            new WebDriverWait(driver, Duration.ofSeconds(15)).until(d -> "true".equals(tab.getAttribute("aria-selected")));
            pause(2500);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return fail("The tab '" + strTab + "' could not be opened: " + e.getMessage());
        }
    }

    private String scope() {
        return firstDisplayed(By.xpath(elmntActiveBody)) != null ? elmntActiveBody : "";
    }

    public List<String> getVisibleTabNames() {
        List<String> names = new ArrayList<String>();
        for (WebElement tab : driver.findElements(By.xpath("//div[@role='tab']"))) {
            if (tab.isDisplayed()) {
                names.add(collapse(tab.getAttribute("textContent")));
            }
        }
        return names;
    }

    /** Waits until the grid shows a stable header row and at least one row (data or "No records"). */
    public boolean waitForGrid() {
        String scope = scope();
        try {
            new WebDriverWait(driver, Duration.ofSeconds(30)).until(d ->
                    !getGridHeaders().isEmpty() && firstDisplayed(By.xpath(scope + elmntGridRows)) != null);
            pause(1000);
            return true;
        } catch (Exception e) {
            return fail("The grid did not load");
        }
    }

    /** Health Indicators "Summary" tab: waits for the graph filter panel (Apply Filter) and the chart. */
    public boolean waitForGraphFilters() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(30)).until(d ->
                    firstDisplayed(By.xpath("//button[normalize-space(.)='Apply Filter']")) != null
                            && firstDisplayed(By.xpath("//kendo-chart")) != null);
            pause(1000);
            return true;
        } catch (Exception e) {
            return fail("The Health Indicators Summary graph filters did not load");
        }
    }

    public List<String> getGridHeaders() {
        List<String> headers = new ArrayList<String>();
        for (WebElement th : driver.findElements(By.xpath(scope() + elmntGridHeaders))) {
            try {
                if (th.isDisplayed()) {
                    String label = th.getAttribute("aria-label");
                    headers.add(collapse(label == null || label.isEmpty() ? th.getText() : label));
                }
            } catch (Exception stale) {
                // re-rendered
            }
        }
        return headers;
    }

    public List<String> missingGridHeaders(List<String> lstExpected) {
        List<String> actual = getGridHeaders();
        List<String> actualNormalized = new ArrayList<String>();
        for (String header : actual) {
            actualNormalized.add(normalize(header));
        }
        List<String> missing = new ArrayList<String>();
        for (String expected : lstExpected) {
            if (!actualNormalized.contains(normalize(expected))) {
                missing.add(expected);
            }
        }
        if (!missing.isEmpty()) {
            fail("The grid is missing the columns " + missing + "; it shows " + actual);
        }
        return missing;
    }

    private List<WebElement> gridDataRowElements() {
        List<WebElement> rows = new ArrayList<WebElement>();
        for (WebElement row : driver.findElements(By.xpath(scope() + elmntGridRows))) {
            try {
                if (row.isDisplayed() && !row.getText().contains(strNoRecordsText)) {
                    rows.add(row);
                }
            } catch (Exception stale) {
                // re-rendered
            }
        }
        return rows;
    }

    public List<String> getGridDataRows() {
        List<String> rows = new ArrayList<String>();
        for (WebElement row : gridDataRowElements()) {
            rows.add(collapse(row.getText()));
        }
        return rows;
    }

    public List<String> getGridColumnValues(String strColumn) {
        List<String> headers = getGridHeaders();
        int index = -1;
        for (int i = 0; i < headers.size(); i++) {
            if (normalize(headers.get(i)).equals(normalize(strColumn))) {
                index = i;
            }
        }
        List<String> values = new ArrayList<String>();
        if (index < 0) {
            return values;
        }
        for (WebElement row : gridDataRowElements()) {
            List<WebElement> cells = row.findElements(By.xpath("./td"));
            if (cells.size() > index) {
                values.add(collapse(cells.get(index).getText()));
            }
        }
        return values;
    }

    // ------------------------------------------------------------------
    // Health Summary
    // ------------------------------------------------------------------

    /** Selects the "Entries From Health Centre(s)" or the patient entries radio of the active tab. */
    public boolean selectEntriesSource(boolean blHealthCentre) {
        WebElement radio = findEntriesRadio(blHealthCentre);
        if (radio == null && blHealthCentre) {
            // 24-Dec (9.3.7): Lab Results and Recalls have no source radios; the tab shows only the
            // plain label "Entries From Health Centre(s)" and the grid already lists those entries.
            String scope = scope();
            WebElement label = firstDisplayed(By.xpath((scope.isEmpty() ? "" : scope)
                    + "//*[not(self::mat-radio-button)][normalize-space(text())='Entries From Health Centre(s)']"));
            if (label != null) {
                System.out.println(">>> Only Health Centre entries on this tab (no source radio) :: ");
                return true;
            }
        }
        if (radio == null) {
            return fail("The " + (blHealthCentre ? "Health Centre" : "patient") + " entries option is not displayed on this tab");
        }
        WebElement input = radio.findElement(By.xpath(".//input"));
        if (!input.isSelected()) {
            jsClick(input);
            waitForSpinner();
        }
        pause(2500);
        return true;
    }

    public boolean hasPatientEntriesOption() {
        return findEntriesRadio(false) != null;
    }

    private WebElement findEntriesRadio(boolean blHealthCentre) {
        for (WebElement radio : driver.findElements(By.xpath(scope() + "//mat-radio-button[starts-with(normalize-space(.),'Entries From')]"))) {
            if (!radio.isDisplayed()) {
                continue;
            }
            boolean isHealthCentre = radio.getText().contains("Health Centre");
            if (isHealthCentre == blHealthCentre) {
                return radio;
            }
        }
        return null;
    }

    /** Opens More Info on the first data row, returns the dialog text and closes the dialog. */
    public String openFirstMoreInfo() {
        List<WebElement> rows = gridDataRowElements();
        if (rows.isEmpty()) {
            fail("The grid has no records to open More Info on");
            return "";
        }
        try {
            WebElement lastCell = rows.get(0).findElement(By.xpath("./td[last()]"));
            List<WebElement> targets = lastCell.findElements(By.xpath(".//button | .//a | .//mat-icon | .//i | .//span"));
            WebElement target = targets.isEmpty() ? lastCell : targets.get(0);
            safeClick(target);
            WebElement dialog = waitDisplayed(By.xpath(elmntDialog), 15);
            pause(800);
            String text = collapse(dialog.getText());
            takeScreenshot(driver);
            for (WebElement button : dialog.findElements(By.xpath(".//button"))) {
                if (button.getText().trim().equalsIgnoreCase("close")) {
                    jsClick(button);
                    break;
                }
            }
            waitForElementDisappear(driver, By.xpath(elmntDialog));
            System.out.println("More Info >>> :: " + text);
            return text;
        } catch (Exception e) {
            e.printStackTrace();
            fail("More Info did not open a dialog: " + e.getMessage());
            return "";
        }
    }

    // ------------------------------------------------------------------
    // Goals
    // ------------------------------------------------------------------

    public boolean selectGoalFilter(String strFilter) {
        try {
            waitDisplayed(By.xpath("//h3[normalize-space(.)='Goal Tracking']"), 20);
            WebElement select = waitDisplayed(By.xpath("//mat-select"), 15);
            return selectMatOption(select, strFilter, "goals filter");
        } catch (Exception e) {
            e.printStackTrace();
            return fail("The goals filter '" + strFilter + "' could not be selected: " + e.getMessage());
        }
    }

    // ------------------------------------------------------------------
    // Health Indicators (provider)
    // ------------------------------------------------------------------

    /** Indicator tab names (DOM text), without SUMMARY. */
    public List<String> getIndicatorTabNames() {
        List<String> names = new ArrayList<String>();
        // The indicator tab strip paginates: tabs past the edge are in the DOM but not displayed.
        // Read every tab of each tab list that has at least one displayed tab.
        for (WebElement tabList : driver.findElements(By.xpath("//*[@role='tablist']"))) {
            List<WebElement> lstTabs = tabList.findElements(By.xpath(".//*[@role='tab']"));
            boolean blAnyShown = false;
            for (WebElement tab : lstTabs) {
                try { if (tab.isDisplayed()) { blAnyShown = true; break; } } catch (Exception ignore) { }
            }
            if (!blAnyShown) continue;
            for (WebElement tab : lstTabs) {
                String name = collapse(tab.getAttribute("textContent"));
                if (!name.isEmpty() && !name.equalsIgnoreCase("Summary") && !names.contains(name)) {
                    names.add(name);
                }
            }
        }
        if (names.isEmpty()) {
            for (String name : getVisibleTabNames()) {
                if (!name.equalsIgnoreCase("Summary")) {
                    names.add(name);
                }
            }
        }
        return names;
    }

    private WebElement visibleTray() {
        return firstDisplayed(By.xpath(elmntTray));
    }

    public boolean clickAddNew() {
        try {
            WebElement add = waitDisplayed(By.xpath(scope() + elmntAddNewButton), 15);
            safeClick(add);
            new WebDriverWait(driver, Duration.ofSeconds(15)).until(d -> visibleTray() != null);
            pause(1500);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return fail("Add New did not open the health indicator form: " + e.getMessage());
        }
    }

    public String getTrayIndicator() {
        WebElement tray = visibleTray();
        if (tray == null) {
            return "";
        }
        List<WebElement> selects = tray.findElements(By.xpath(".//mat-select"));
        return selects.isEmpty() ? "" : collapse(selects.get(0).getText());
    }

    /** Placeholder (unit) of the first visible numeric input of the Add New form. */
    public String getTrayUnit(String strControl) {
        WebElement tray = visibleTray();
        if (tray == null) {
            return "";
        }
        for (WebElement input : tray.findElements(By.xpath(".//input[@formcontrolname='" + strControl + "']"))) {
            if (input.isDisplayed()) {
                return collapse(input.getAttribute("placeholder"));
            }
        }
        return "";
    }

    private boolean fillTrayInput(String strControl, String strValue) {
        WebElement tray = visibleTray();
        for (WebElement input : tray.findElements(By.xpath(".//input[@formcontrolname='" + strControl + "']"))) {
            if (input.isDisplayed()) {
                centre(input);
                input.click();
                input.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
                input.sendKeys(strValue);
                return true;
            }
        }
        return fail("The Add New form has no '" + strControl + "' field");
    }

    /**
     * Survey indicators (Anxiety Severity, Drinking Survey, Depression Severity): clicks ONE answer of the
     * visible question (index inAnswer, the last answer when the question has fewer) and checks it is selected.
     */
    private boolean selectSurveyAnswer(int inAnswer, int inQuestion) {
        for (int inTry = 0; inTry < 3; inTry++) {
            try {
                WebElement group = firstDisplayed(By.xpath("//div[contains(@class,'slide-tray-content')]//mat-radio-group"));
                if (group == null) {
                    pause(1000);
                    continue;
                }
                List<WebElement> lstAnswers = new ArrayList<WebElement>();
                for (WebElement radio : group.findElements(By.xpath(".//mat-radio-button"))) {
                    if (radio.isDisplayed()) {
                        lstAnswers.add(radio);
                    }
                }
                if (lstAnswers.isEmpty()) {
                    pause(1000);
                    continue;
                }
                WebElement pick = lstAnswers.get(Math.min(inAnswer, lstAnswers.size() - 1));
                List<WebElement> lstLabels = pick.findElements(By.xpath(".//label"));
                WebElement target = lstLabels.isEmpty() ? pick : lstLabels.get(0);
                centre(target);
                try {
                    target.click();
                } catch (Exception intercepted) {
                    jsClick(target);
                }
                pause(400);
                WebElement input = pick.findElement(By.xpath(".//input[@type='radio']"));
                if (!input.isSelected()) {
                    jsClick(input);
                    pause(400);
                }
                if (input.isSelected() || String.valueOf(pick.getAttribute("class")).contains("radio-checked")) {
                    System.out.println(">>> Survey question " + inQuestion + " :: answer selected '" + collapse(pick.getText()) + "'");
                    return true;
                }
            } catch (StaleElementReferenceException stale) {
                // question re-rendered: try again
            }
            pause(800);
        }
        System.out.println(">>> Survey question " + inQuestion + " :: no answer could be selected");
        return false;
    }

    private WebElement trayButton(String strPattern) {
        Object button = js().executeScript(
                "var c=Array.from(document.querySelectorAll('div.slide-tray-content')).filter(e=>e.getBoundingClientRect().width>0)[0];"
                        + "if(!c)return null;var root=c.parentElement&&c.parentElement.parentElement?c.parentElement.parentElement:c;"
                        + "return Array.from(root.querySelectorAll('button')).filter(b=>b.getBoundingClientRect().width>0"
                        + "&&new RegExp(arguments[0],'i').test(b.innerText))[0]||null;", strPattern);
        return button instanceof WebElement ? (WebElement) button : null;
    }

    /**
     * Enters the Add New values for the indicator form type and saves:
     * MEASUREMENT (measurement), BMI (height;weight), BP (systolic;diastolic),
     * ALCOHOL (drink label;count) and SURVEY (answer index for every question).
     */
    public boolean enterIndicatorValuesAndSave(String strType, List<String> lstValues) {
        try {
            switch (strType.toUpperCase()) {
                case "MEASUREMENT":
                    if (!fillTrayInput("measurement", lstValues.get(0))) {
                        return false;
                    }
                    break;
                case "BMI":
                    if (!fillTrayInput("height", lstValues.get(0)) || !fillTrayInput("weight", lstValues.get(1))) {
                        return false;
                    }
                    break;
                case "BP":
                    if (!fillTrayInput("systolic", lstValues.get(0)) || !fillTrayInput("diastolic", lstValues.get(1))) {
                        return false;
                    }
                    break;
                case "ALCOHOL":
                    Object counter = js().executeScript(
                            "var c=Array.from(document.querySelectorAll('div.slide-tray-content')).filter(e=>e.getBoundingClientRect().width>0)[0];"
                                    + "var it=Array.from(c.querySelectorAll('mat-list-item')).filter(e=>e.innerText.indexOf(arguments[0])>=0)[0];"
                                    + "if(!it)return 'NO ITEM';var nx=Array.from(it.querySelectorAll('mat-icon')).filter(i=>i.innerText.trim()=='navigate_next')[0];"
                                    + "for(var i=0;i<arguments[1];i++){nx.click();}return 'OK';",
                            lstValues.get(0), Integer.parseInt(lstValues.get(1)));
                    if (!"OK".equals(counter)) {
                        return fail("The Alcohol form has no drink '" + lstValues.get(0) + "'");
                    }
                    break;
                case "SURVEY":
                    int answer = Integer.parseInt(lstValues.get(0));
                    int inReAnswers = 0;
                    for (int question = 0; question < 40; question++) {
                        // 24-Dec: the survey questions render a moment after the tray opens (and after each NEXT);
                        // answering before the radio group exists leaves "You must select an answer".
                        try {
                            new WebDriverWait(driver, Duration.ofSeconds(15)).until(d -> Boolean.TRUE.equals(js().executeScript(
                                    "var c=Array.from(document.querySelectorAll('div.slide-tray-content')).filter(e=>e.getBoundingClientRect().width>0)[0];"
                                            + "return !!(c&&Array.from(c.querySelectorAll('mat-radio-group mat-radio-button')).find(e=>e.getBoundingClientRect().width>0));")));
                        } catch (Exception notYet) {
                            System.out.println(">>> Survey question " + (question + 1) + " answers not shown after 15s");
                        }
                        pause(500);
                        // 24-Dec (user): every question - choose ONE answer first, then click NEXT.
                        if (!selectSurveyAnswer(answer, question + 1)) {
                            dismissInfoDialogs();
                            pause(800);
                            if (!selectSurveyAnswer(answer, question + 1)) {
                                return fail("Survey question " + (question + 1) + ": the answer could not be selected");
                            }
                        }
                        if (trayButton("confirm") != null) {
                            // last question answered: CONFIRM & SAVE is clicked below
                            break;
                        }
                        WebElement next = trayButton("^\\s*next\\s*$");
                        if (next == null) {
                            return fail("The survey has neither NEXT nor CONFIRM & SAVE after question " + (question + 1));
                        }
                        WebElement previousQuestion = firstDisplayed(By.xpath("//div[contains(@class,'slide-tray-content')]//mat-radio-group"));
                        safeClick(next);
                        System.out.println(">>> Survey question " + (question + 1) + " :: NEXT clicked");
                        if (previousQuestion != null) {
                            try {
                                // wait for the answered question to be replaced before answering the next one
                                new WebDriverWait(driver, Duration.ofSeconds(5)).until(d -> {
                                    try { return !previousQuestion.isDisplayed(); } catch (StaleElementReferenceException gone) { return true; }
                                });
                            } catch (Exception sameElement) {
                                // the app re-uses the element for the next question
                            }
                        }
                        pause(1200);
                        if (firstDisplayed(By.xpath("//mat-dialog-container[contains(normalize-space(.),'must select an answer')]")) != null) {
                            if (++inReAnswers > 3) {
                                return fail("Survey question " + (question + 1) + ": 'You must select an answer' kept showing after selecting an answer");
                            }
                            // the app did not take the answer: close the popup and answer this question again
                            dismissInfoDialogs();
                            System.out.println(">>> Survey question " + (question + 1) + " :: 'You must select an answer' shown, answering again");
                            question--;
                        }
                    }
                    break;
                default:
                    return fail("Unknown health indicator form type '" + strType + "'");
            }
            WebElement confirm = trayButton("confirm");
            if (confirm == null) {
                takeScreenshot(driver);
                System.out.println(">>> Health indicator tray buttons :: " + driver.findElements(By.xpath("//div[contains(@class,'slide-tray-content')]//button")).stream()
                        .filter(b -> { try { return b.isDisplayed(); } catch (Exception x) { return false; } })
                        .map(b -> b.getText().trim() + (b.isEnabled() ? "" : "(disabled)")).reduce("", (a, b) -> a + " | " + b));
                return fail("The Confirm & Save button is not displayed");
            }
            jsClick(confirm);
            if ("SURVEY".equalsIgnoreCase(strType)) {
                pause(1200);
                if (firstDisplayed(By.xpath("//mat-dialog-container[contains(normalize-space(.),'must select an answer')]")) != null) {
                    // 24-Dec: the last answer was not taken - answer the last question again, then Confirm & Save
                    dismissInfoDialogs();
                    System.out.println(">>> Survey last question :: 'You must select an answer' on Confirm & Save, answering again");
                    selectSurveyAnswer(Integer.parseInt(lstValues.get(0)), 0);
                    WebElement confirmAgain = trayButton("confirm");
                    if (confirmAgain != null) {
                        jsClick(confirmAgain);
                    }
                }
            }
            String toast = waitForSuccessToast("saved");
            if (!toast.toLowerCase().contains("saved successfully")) {
                return fail("Saving the indicator showed '" + toast + "' instead of 'Data saved Successfully'");
            }
            waitForSpinner();
            pause(2500);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return fail("The indicator values could not be saved: " + e.getMessage());
        }
    }

    private static boolean rowHas(String rowText, String strText) {
        if (strText == null || strText.isEmpty()) {
            return true;
        }
        return (" " + rowText + " ").contains(" " + strText + " ") || (" " + rowText + " ").contains(" " + strText);
    }

    /** Today's grid row added by the provider that also shows the given text. */
    public WebElement findTodayProviderRow(String strProvider, String strText) {
        for (WebElement row : gridDataRowElements()) {
            String text = collapse(row.getText());
            if (text.startsWith(today()) && text.contains(strProvider) && rowHas(text, strText)) {
                return row;
            }
        }
        return null;
    }

    public String describeTodayRows() {
        List<String> rows = new ArrayList<String>();
        for (String row : getGridDataRows()) {
            if (row.startsWith(today())) {
                rows.add(row);
            }
        }
        return rows.isEmpty() ? "no entry dated " + today() : rows.toString();
    }

    /** Edits today's provider entry: sets the measurement field in the edit drawer and saves. */
    public boolean editTodayEntry(String strProvider, String strFindText, String strNewValue) {
        try {
            WebElement row = findTodayProviderRow(strProvider, strFindText);
            if (row == null) {
                return fail("No entry of today by " + strProvider + " showing '" + strFindText + "': " + describeTodayRows());
            }
            List<WebElement> buttons = row.findElements(By.xpath(".//button"));
            if (buttons.isEmpty()) {
                return fail("Today's entry has no Edit button");
            }
            safeClick(buttons.get(0));
            WebElement drawer = waitDisplayed(By.xpath(elmntDrawer + "[.//input[@formcontrolname='measurement']]"), 15);
            pause(1000);
            WebElement input = drawer.findElement(By.xpath(".//input[@formcontrolname='measurement']"));
            centre(input);
            input.click();
            input.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
            input.sendKeys(strNewValue);
            WebElement save = drawer.findElement(By.xpath(".//button[translate(normalize-space(.)," + LOWER + "," + UPPER + ")='SAVE']"));
            jsClick(save);
            String toast = waitForSuccessToast("saved");
            if (!toast.toLowerCase().contains("saved successfully")) {
                return fail("Saving the edit showed '" + toast + "' instead of 'Data saved Successfully'");
            }
            waitForSpinner();
            pause(2500);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return fail("Today's entry could not be edited: " + e.getMessage());
        }
    }

    /** Deletes every entry of today added by the provider on the open indicator tab; returns the count or -1. */
    public int deleteTodayProviderEntries(String strProvider) {
        int deleted = 0;
        try {
            for (int attempt = 0; attempt < 10; attempt++) {
                waitForGrid();
                WebElement row = findTodayProviderRow(strProvider, "");
                if (row == null) {
                    return deleted;
                }
                List<WebElement> buttons = row.findElements(By.xpath(".//button"));
                if (buttons.size() < 2) {
                    fail("Today's entry has no Delete button: " + collapse(row.getText()));
                    return -1;
                }
                safeClick(buttons.get(1));
                WebElement yes = waitDisplayed(By.xpath(elmntDialogYes), 15);
                jsClick(yes);
                String toast = waitForSuccessToast("deleted");
                if (!toast.toLowerCase().contains("deleted successfully")) {
                    fail("Deleting showed '" + toast + "' instead of 'Deleted successfully'");
                    return -1;
                }
                deleted++;
                waitForSpinner();
                pause(2500);
            }
            return deleted;
        } catch (Exception e) {
            e.printStackTrace();
            fail("Today's entries could not be deleted: " + e.getMessage());
            return -1;
        }
    }

    // ------------------------------------------------------------------
    // Health Indicators SUMMARY graph
    // ------------------------------------------------------------------

    private boolean clickRadio(String strLabel) {
        // 24-Dec: the MDC native radio input is visually hidden (opacity 0) - find the displayed
        // mat-radio-button by its label, then click its input.
        WebElement button = firstDisplayed(By.xpath(scope() + "//mat-radio-button[normalize-space(.)='" + strLabel + "']"));
        if (button == null) {
            button = firstDisplayed(By.xpath("//mat-radio-button[normalize-space(.)='" + strLabel + "']"));
        }
        if (button == null) {
            return fail("The graph option '" + strLabel + "' is not displayed");
        }
        WebElement radio = button.findElement(By.xpath(".//input"));
        jsClick(radio);
        pause(500);
        return true;
    }

    /**
     * Sets the SUMMARY graph filters (data source, time period, chart type and the
     * indicators to plot) and clicks Apply Filter.
     */
    public boolean applyGraphFilter(String strSource, String strPeriod, String strChartType, List<String> lstIndicators) {
        try {
            if (!clickRadio(strSource) || !clickRadio(strChartType)) {
                return false;
            }
            WebElement period = firstDisplayed(By.xpath(scope() + "//mat-select"));
            if (period == null || !selectMatOption(period, strPeriod, "time period")) {
                return fail("The time period '" + strPeriod + "' could not be selected. " + getLastFailure());
            }
            for (WebElement box : driver.findElements(By.xpath(scope() + "//mat-checkbox"))) {
                if (!box.isDisplayed()) {
                    continue;
                }
                WebElement input = box.findElement(By.xpath(".//input"));
                boolean wanted = lstIndicators.contains(collapse(box.getText()));
                if (input.isSelected() != wanted) {
                    jsClick(input);
                    pause(200);
                }
            }
            Object apply = js().executeScript("return Array.from(document.querySelectorAll('button'))"
                    + ".filter(b=>b.getBoundingClientRect().width>0&&/apply filter/i.test(b.textContent))[0]||null;");
            if (!(apply instanceof WebElement)) {
                return fail("The Apply Filter button is not displayed");
            }
            jsClick((WebElement) apply);
            waitForSpinner();
            pause(3500);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return fail("The graph filter could not be applied: " + e.getMessage());
        }
    }

    /** Returns "markers=n;paths=n;text=..." of the visible kendo-chart. */
    public String getChartState() {
        Object state = js().executeScript(
                "var k=Array.from(document.querySelectorAll('kendo-chart')).filter(e=>e.getBoundingClientRect().width>0)[0];"
                        + "if(!k)return '';"
                        // 24-Dec: kendo keeps a hidden "No data available" overlay in the DOM even when data is
                        // plotted - keep that text only when the overlay is actually visible.
                        + "var nd=Array.from(k.querySelectorAll('*')).filter(e=>e.children.length==0&&/No data available/.test(e.textContent));"
                        + "var vis=nd.some(e=>{var r=e.getBoundingClientRect();var s=getComputedStyle(e);"
                        + "return r.width>0&&r.height>0&&s.visibility!='hidden'&&s.display!='none'&&s.opacity!='0';});"
                        + "var t=k.textContent.replace(/\\s+/g,' ').trim();if(!vis){t=t.replace(/No data available/g,'').trim();}"
                        + "return 'markers='+k.querySelectorAll('svg circle').length+';paths='+k.querySelectorAll('svg path').length"
                        + "+';noDataShown='+vis+';text='+t;");
        return state == null ? "" : state.toString();
    }

    // ------------------------------------------------------------------
    // Patient portal: Health Indicators
    // ------------------------------------------------------------------

    /** Opens the patient's Health Indicators, the category and the indicator tab, then the HEALTH CENTRE entries. */
    public boolean openPatientIndicator(String strCategory, String strIndicator) {
        try {
            String url = driver.getCurrentUrl();
            String origin = url.substring(0, url.indexOf('/', url.indexOf("//") + 2));
            driver.get(origin + "/myhealth/health-indicators/summary");
            waitForSpinner();
            pause(4000);
            if (!openExactTab(strCategory) || !openExactTab(strIndicator)) {
                return false;
            }
            WebElement healthCentre = waitDisplayed(By.xpath("//a[@role='tab'][translate(normalize-space(.)," + LOWER + "," + UPPER + ")='HEALTH CENTRE']"), 15);
            safeClick(healthCentre);
            waitForSpinner();
            pause(3000);
            return waitForGrid();
        } catch (Exception e) {
            e.printStackTrace();
            return fail("The patient Health Indicator '" + strIndicator + "' could not be opened: " + e.getMessage());
        }
    }

    /** Patient grid rows (any scope; the patient page has no mat-tab-body for the grid). */
    public List<String> getAllVisibleGridRows() {
        List<String> rows = new ArrayList<String>();
        for (WebElement row : driver.findElements(By.xpath(elmntGridRows))) {
            try {
                if (row.isDisplayed() && !row.getText().contains(strNoRecordsText)) {
                    rows.add(collapse(row.getText()));
                }
            } catch (Exception stale) {
                // re-rendered
            }
        }
        return rows;
    }
}
