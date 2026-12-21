package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * Provider portal "Reporting" menu (checklist stage 17):
 * PP-RPT-01 Usage Query search and Excel export, PP-RPT-02 Usage Query
 * Service Type Active / Inactive, PP-RPT-02.01 - 02.21 Usage Reports 1 - 21
 * (grid, PDF and Excel export) and PP-RPT-03 Staff List (grid, PDF export).
 *
 * LIVE-CERTIFIED (UAT, 2026-12-08): the Reporting side-menu items, the page
 * headers (h1.view-info), the Usage Query filters (formcontrolname inputs and
 * mat-selects), the Service Type Active / Inactive radios, the Usage Reports
 * report radios and their per-report filters, the visible "search" pill button
 * (a hidden mobile twin also exists), the kendo-grid column headers
 * (th[@role='columnheader']), the "Export To PDF" / "Export To Excel" buttons and
 * their "Success! File downloaded successfully" toast (div.toast-success).
 *
 * Reports 1-6 and 17 render their grid as soon as the report is selected; the
 * other reports show filters (location, staff, date range) and need Search. The
 * date range defaults to the last month and is kept as the report filter.
 */
public class ProviderReportingPages extends BasePage {

    public ProviderReportingPages(WebDriver driver) {
        super(driver);
    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    // ------------------------------------------------------------------
    // Navigation (LIVE-CERTIFIED)
    // ------------------------------------------------------------------
    @FindBy(how = How.XPATH, using = "//a[contains(@class,'menu-header')][.//span[normalize-space(.)='Reporting']]")
    protected WebElement elmntReportingMenu;

    protected String elmntReportingItem = "//a[contains(@class,'test-anchor')][.//span[normalize-space(.)='<<REPLACEMENT>>']]";
    protected String elmntPageHeader = "//h1[contains(@class,'view-info')][normalize-space(.)='<<REPLACEMENT>>']";

    // ------------------------------------------------------------------
    // Filters (LIVE-CERTIFIED)
    // ------------------------------------------------------------------
    protected String elmntFilterControl = "//*[@formcontrolname='<<REPLACEMENT>>']";
    // Usage Query / Usage Reports use formcontrolname='healthCenter'; the Staff List
    // health centre select has no formcontrolname and is labelled "Select a Health Centre".
    protected String elmntHealthCentreSelect = "//mat-select[@formcontrolname='healthCenter']"
            + " | //mat-select[@aria-labelledby=//label[normalize-space(.)='Select a Health Centre']/@id]";
    protected String elmntSelectOption = "//mat-option[normalize-space(.)=\"<<REPLACEMENT>>\"]";
    protected String elmntSelectOptions = "//mat-option";
    protected String elmntServiceTypeStatus = "//mat-radio-button[.//label[normalize-space(.)='<<REPLACEMENT>>']]//input";
    protected String elmntReportRadios = "//mat-radio-button[@name='options']";
    protected String elmntSearchButtons = "//button[contains(@class,'btn-primary-pill')]"
            + "[translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='SEARCH']";

    // ------------------------------------------------------------------
    // Grid (LIVE-CERTIFIED: kendo-grid)
    // ------------------------------------------------------------------
    protected String elmntGridHeaders = "//kendo-grid//th[@role='columnheader']";
    protected String elmntGridRows = "//kendo-grid//tbody/tr[td]";
    protected String strNoRecordsText = "No records available";

    // ------------------------------------------------------------------
    // Export (LIVE-CERTIFIED)
    // ------------------------------------------------------------------
    protected String elmntExportButton = "//button[translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')"
            + "='<<REPLACEMENT>>']";
    protected String elmntSuccessToast = "//div[contains(@class,'toast-success')]";

    private String lastFailure = "";

    public String getLastFailure() {
        return lastFailure;
    }

    private boolean fail(String reason) {
        lastFailure = reason;
        System.out.println("Provider reporting flow failed >>> :: " + reason);
        return false;
    }

    private String xpath(String template, String value) {
        return template.replace("<<REPLACEMENT>>", value);
    }

    private void waitForSpinner() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
    }

    private WebElement firstDisplayed(By by) {
        for (WebElement element : driver.findElements(by)) {
            if (element.isDisplayed()) {
                return element;
            }
        }
        return null;
    }

    /** Letters and digits only, lower case: tolerates dash/apostrophe/spacing variants in labels. */
    private static String normalizeLabel(String value) {
        return value == null ? "" : value.toLowerCase().replaceAll("[^a-z0-9]", "");
    }

    private static String collapse(String value) {
        return value == null ? "" : value.replaceAll("\\s+", " ").trim();
    }

    // ------------------------------------------------------------------
    // Navigation
    // ------------------------------------------------------------------

    /**
     * Opens a Reporting side-menu item. The Reporting header toggles its sub-menu,
     * so it is only clicked while the item is hidden. Re-opening the page already
     * displayed reloads it, so filters and the selected report never carry over
     * from the previous scenario.
     */
    public boolean openReportingItem(String strItem) {
        try {
            waitForSpinner();
            By item = By.xpath(xpath(elmntReportingItem, strItem));
            for (int attempt = 0; attempt < 2 && firstDisplayed(item) == null; attempt++) {
                jsClick(waitForElementClickable(elmntReportingMenu));
                try {
                    waitForElement(item, 5);
                } catch (Exception collapsed) {
                    // the header click collapsed an open menu; the next attempt expands it
                }
            }
            String urlBefore = driver.getCurrentUrl();
            jsClick(waitForElement(item, 10));
            new WebDriverWait(driver, Duration.ofSeconds(30)).until(ExpectedConditions.urlContains("/usage-menu/"));
            waitForSpinner();
            if (driver.getCurrentUrl().equals(urlBefore)) {
                driver.navigate().refresh();
                waitForSpinner();
            }
            waitForElement(By.xpath(xpath(elmntPageHeader, strItem)), 30);
            waitForElement(By.xpath(elmntHealthCentreSelect), 30);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return fail("Reporting item '" + strItem + "' did not open: " + e.getMessage());
        }
    }

    // ------------------------------------------------------------------
    // Filters
    // ------------------------------------------------------------------

    public boolean selectHealthCentre(String strHealthCentre) {
        try {
            WebElement select = waitForElement(By.xpath(elmntHealthCentreSelect), 30);
            return selectOption(select, strHealthCentre, "health centre");
        } catch (Exception e) {
            e.printStackTrace();
            return fail("Health centre '" + strHealthCentre + "' could not be selected: " + e.getMessage());
        }
    }

    private boolean selectOption(WebElement select, String strValue, String strName) {
        waitForSpinner();
        // LIVE-OBSERVED: the selects get their default value shortly after the page renders.
        try {
            new WebDriverWait(driver, Duration.ofSeconds(15)).until(d -> !collapse(select.getText()).isEmpty());
        } catch (Exception noDefault) {
            // a select without a default value is opened below
        }
        if (collapse(select.getText()).equals(strValue)) {
            return true;
        }
        // A JS click on the mat-select host does not open the panel: use a native click.
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", select);
        select.click();
        WebElement option = waitForElementClickable(By.xpath(xpath(elmntSelectOption, strValue)));
        jsClick(option);
        waitForSpinner();
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(d -> collapse(select.getText()).equals(strValue));
        return true;
    }

    /**
     * Applies "formcontrolname=value" filters: a mat-select gets the option with
     * that text, an input gets the typed value.
     */
    public boolean applyFilters(List<String> lstFilters) {
        for (String filter : lstFilters) {
            int split = filter.indexOf('=');
            if (split < 1) {
                return fail("Filter '" + filter + "' must be written as formcontrolname=value");
            }
            String control = filter.substring(0, split).trim();
            String value = filter.substring(split + 1).trim();
            try {
                WebElement element = waitForElement(By.xpath(xpath(elmntFilterControl, control)), 20);
                if ("mat-select".equalsIgnoreCase(element.getTagName())) {
                    selectOption(element, value, control);
                } else {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
                    element.click();
                    element.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
                    element.sendKeys(value);
                    new WebDriverWait(driver, Duration.ofSeconds(5))
                            .until(d -> value.equals(element.getAttribute("value")));
                }
            } catch (Exception e) {
                e.printStackTrace();
                return fail("Filter '" + control + "' could not be set to '" + value + "': " + e.getMessage());
            }
        }
        return true;
    }

    /** Clicks the visible Search pill (the hidden one is the mobile-view twin). */
    public boolean clickSearch() {
        try {
            WebElement search = new WebDriverWait(driver, Duration.ofSeconds(20))
                    .until(d -> firstDisplayed(By.xpath(elmntSearchButtons)));
            jsClick(search);
            waitForSpinner();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return fail("The Search button could not be clicked: " + e.getMessage());
        }
    }

    public boolean isSearchDisplayed() {
        return firstDisplayed(By.xpath(elmntSearchButtons)) != null;
    }

    /** PP-RPT-02: selects the Usage Query Service Type "Active" / "Inactive" radio. */
    public boolean selectServiceTypeStatus(String strStatus) {
        try {
            waitForSpinner();
            By radio = By.xpath(xpath(elmntServiceTypeStatus, strStatus));
            new WebDriverWait(driver, Duration.ofSeconds(20)).until(ExpectedConditions.presenceOfElementLocated(radio));
            jsClick(driver.findElement(radio));
            waitForSpinner();
            new WebDriverWait(driver, Duration.ofSeconds(10)).until(d -> d.findElement(radio).isSelected());
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return fail("Service Type status '" + strStatus + "' could not be selected: " + e.getMessage());
        }
    }

    /** Returns the option texts of a filter dropdown (formcontrolname), without "Any". */
    public List<String> getDropdownOptions(String strControl) {
        List<String> options = new ArrayList<String>();
        try {
            waitForSpinner();
            WebElement select = waitForElement(By.xpath(xpath(elmntFilterControl, strControl)), 20);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", select);
            select.click();
            waitForElement(By.xpath(elmntSelectOptions), 10);
            for (WebElement option : driver.findElements(By.xpath(elmntSelectOptions))) {
                String text = collapse(option.getAttribute("textContent"));
                if (!text.isEmpty() && !text.equalsIgnoreCase("Any")) {
                    options.add(text);
                }
            }
            select.sendKeys(Keys.ESCAPE);
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.invisibilityOfElementLocated(By.xpath(elmntSelectOptions)));
        } catch (Exception e) {
            e.printStackTrace();
            fail("The '" + strControl + "' options could not be read: " + e.getMessage());
        }
        return options;
    }

    // ------------------------------------------------------------------
    // Usage Reports
    // ------------------------------------------------------------------

    /**
     * Selects a Usage Reports radio by its label (letters and digits compared, so
     * en dash / hyphen variants match) and clicks Search when the report has filters.
     */
    public boolean selectUsageReport(String strReport) {
        try {
            waitForSpinner();
            new WebDriverWait(driver, Duration.ofSeconds(20))
                    .until(ExpectedConditions.presenceOfElementLocated(By.xpath(elmntReportRadios)));
            WebElement match = null;
            List<String> available = new ArrayList<String>();
            for (WebElement radio : driver.findElements(By.xpath(elmntReportRadios))) {
                String label = collapse(radio.getAttribute("textContent"));
                available.add(label);
                if (normalizeLabel(label).equals(normalizeLabel(strReport))) {
                    match = radio;
                }
            }
            if (match == null) {
                return fail("Usage report '" + strReport + "' is not listed; available: " + available);
            }
            jsClick(match.findElement(By.xpath(".//input")));
            waitForSpinner();
            final WebElement selected = match;
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(d -> selected.findElement(By.xpath(".//input")).isSelected());
            // Reports with filters render the Search pill; the others render the grid directly.
            try {
                new WebDriverWait(driver, Duration.ofSeconds(5)).until(d -> isSearchDisplayed() || isGridRendered());
            } catch (Exception settled) {
                // neither appeared yet; waitForGrid reports the outcome
            }
            if (isSearchDisplayed()) {
                return clickSearch();
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return fail("Usage report '" + strReport + "' could not be selected: " + e.getMessage());
        }
    }

    // ------------------------------------------------------------------
    // Grid
    // ------------------------------------------------------------------

    private boolean isGridRendered() {
        return firstDisplayed(By.xpath(elmntGridHeaders)) != null && firstDisplayed(By.xpath(elmntGridRows)) != null;
    }

    /** Waits until the grid shows headers and rows (or its no-records row) and stops changing. */
    public boolean waitForGrid() {
        try {
            waitForSpinner();
            final String[] previous = {null};
            new WebDriverWait(driver, Duration.ofSeconds(40)).until(d -> {
                if (!isGridRendered()) {
                    previous[0] = null;
                    return false;
                }
                String current = getGridHeaders() + "#" + d.findElements(By.xpath(elmntGridRows)).size();
                boolean stable = current.equals(previous[0]);
                previous[0] = current;
                return stable;
            });
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return fail("The report grid was not displayed on " + driver.getCurrentUrl());
        }
    }


    /** Visible column headers (aria-label, falling back to the header text). */
    public List<String> getGridHeaders() {
        List<String> headers = new ArrayList<String>();
        for (WebElement header : driver.findElements(By.xpath(elmntGridHeaders))) {
            if (!header.isDisplayed()) {
                continue;
            }
            String label = header.getAttribute("aria-label");
            headers.add(collapse(label == null || label.trim().isEmpty() ? header.getText() : label));
        }
        return headers;
    }

    /** Returns the expected columns that are NOT shown in the grid. */
    public List<String> missingGridHeaders(List<String> lstExpected) {
        List<String> actual = getGridHeaders();
        List<String> missing = new ArrayList<String>();
        for (String expected : lstExpected) {
            if (!actual.contains(collapse(expected))) {
                missing.add(collapse(expected));
            }
        }
        if (!missing.isEmpty()) {
            fail("Missing grid columns " + missing + "; displayed columns " + actual);
        }
        return missing;
    }

    /** Text of every displayed data row; empty when the grid shows "No records available". */
    public List<String> getGridDataRows() {
        List<String> rows = new ArrayList<String>();
        for (WebElement row : driver.findElements(By.xpath(elmntGridRows))) {
            String text = collapse(row.getText());
            if (row.isDisplayed() && !text.isEmpty() && !text.contains(strNoRecordsText)) {
                rows.add(text);
            }
        }
        return rows;
    }

    /** Values of one column for every displayed data row. */
    public List<String> getGridColumnValues(String strColumn) {
        List<String> values = new ArrayList<String>();
        int index = getGridHeaders().indexOf(strColumn);
        if (index < 0) {
            return values;
        }
        for (WebElement row : driver.findElements(By.xpath(elmntGridRows))) {
            if (!row.isDisplayed() || collapse(row.getText()).contains(strNoRecordsText)) {
                continue;
            }
            List<WebElement> cells = row.findElements(By.xpath("./td"));
            if (cells.size() > index) {
                values.add(collapse(cells.get(index).getText()));
            }
        }
        return values;
    }

    // ------------------------------------------------------------------
    // Export
    // ------------------------------------------------------------------

    /**
     * Clicks "Export To PDF" / "Export To Excel" and returns the success toast text
     * (empty when none appeared). Waits for the toast to close so the next export's
     * toast is not confused with this one.
     */
    public String exportAndGetMessage(String strFormat) {
        String label = ("EXPORT TO " + strFormat).toUpperCase();
        try {
            waitForSpinner();
            WebElement button;
            try {
                button = new WebDriverWait(driver, Duration.ofSeconds(20))
                        .until(d -> firstDisplayed(By.xpath(xpath(elmntExportButton, label))));
            } catch (org.openqa.selenium.TimeoutException absent) {
                // LIVE-OBSERVED (UAT 2026-12-08): Reports 20 and 21 (Data Breach) render no export buttons.
                fail("The '" + label + "' button is not displayed on this report");
                return "";
            }
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", button);
            jsClick(button);
            WebElement toast = waitForElement(By.xpath(elmntSuccessToast), 30);
            String message = collapse(toast.getText());
            // The toast can be found before its text is rendered; read textContent and retry briefly.
            for (int inTry = 0; inTry < 10 && !message.toLowerCase().contains("success") && !message.toLowerCase().contains("download"); inTry++) {
                try { Thread.sleep(500); } catch (InterruptedException ignore) { }
                try {
                    WebElement t = driver.findElement(By.xpath("(" + elmntSuccessToast + ")[1]/ancestor-or-self::*[contains(@class,'toast')][last()]"));
                    message = collapse(String.valueOf(t.getAttribute("textContent")));
                } catch (Exception ignore) { }
            }
            // The toast found can be just its icon ('check'): look for the message text anywhere on the page.
            for (int inTry = 0; inTry < 30 && !message.toLowerCase().contains("success") && !message.toLowerCase().contains("download"); inTry++) {
                for (WebElement e : driver.findElements(By.xpath("//*[not(self::script)][contains(translate(normalize-space(text()),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'download') or contains(translate(normalize-space(text()),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'successfully')]"))) {
                    try { if (e.isDisplayed()) { message = collapse(e.getText()); break; } } catch (Exception ignore) { }
                }
                if (!message.toLowerCase().contains("success") && !message.toLowerCase().contains("download")) {
                    try { Thread.sleep(500); } catch (InterruptedException ignore) { }
                }
            }
            System.out.println("Export " + strFormat + " message >>> :: " + message);
            new WebDriverWait(driver, Duration.ofSeconds(30))
                    .until(ExpectedConditions.invisibilityOfElementLocated(By.xpath(elmntSuccessToast)));
            return message;
        } catch (Exception e) {
            e.printStackTrace();
            fail("Export to " + strFormat + " did not show the success message: " + e.getMessage());
            return "";
        }
    }
}
