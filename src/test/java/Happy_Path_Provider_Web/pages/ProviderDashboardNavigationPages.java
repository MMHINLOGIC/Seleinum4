package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * Provider dashboard and header navigation (PP-DSH-01.01-.09, PP-DSH-02.01-.07).
 * LIVE-RECON (UAT, 05 Dec 2026, provider gp2white1): the left menu is a
 * mat-sidenav mat-nav-list whose top-level entries are a.menu-header links;
 * group entries expand a nested mat-nav-list. The header is a mat-toolbar with
 * the 'Navigation Search' autocomplete, Language, Messages (badge), Profile and
 * Sign out buttons. Page methods return values/booleans; assertions stay in
 * the step layer.
 */
public class ProviderDashboardNavigationPages extends BasePage {

    private static final String SPINNER = "//mat-progress-spinner[@role='progressbar']";
    private static final By WELCOME = By.xpath("//h1[starts-with(normalize-space(.),'Welcome')]");
    private static final By TOP_MENU_LINKS = By.xpath(
            "//mat-sidenav//a[contains(@class,'menu-header')][count(ancestor::mat-list-item)=1]");
    private static final By VERSION_LABEL = By.xpath("//div[contains(@class,'appVersion')]/small");
    private static final By HEADER_SEARCH = By.xpath("//mat-toolbar//input[@placeholder='Navigation Search']");
    private static final By HEADER_SEARCH_CLEAR = By.xpath("//mat-toolbar//button[contains(@class,'closeButton')]");
    private static final By SEARCH_OPTIONS = By.xpath("//mat-option");
    private static final By HEADER_LOGO = By.xpath("//mat-toolbar//a[contains(@class,'navbar-brand')]");
    private static final By HEADER_LANGUAGE = By.xpath("//mat-toolbar//button[normalize-space(.)='Language']");
    private static final By HEADER_MESSAGES = By.xpath("//mat-toolbar//button[contains(@class,'inboxBtn')]");
    private static final By HEADER_PROFILE = By.xpath("//mat-toolbar//button[normalize-space(.)='Profile']");
    private static final By OPEN_MENU_PANELS = By.xpath("//div[contains(@class,'mat-mdc-menu-panel')]");
    private static final By PAGE_HEADING = By.xpath("//mat-sidenav-content//h1");
    private static final By NEW_MESSAGES_CARD = By.xpath(
            "//mat-card[.//mat-card-title[normalize-space(.)='New Messages']]");
    private static final By NEW_MESSAGE_ITEMS = By.xpath(
            "//mat-card[.//mat-card-title[normalize-space(.)='New Messages']]//div[contains(@class,'db-list-item')]");
    private static final By VIEW_MESSAGES = By.xpath(
            "//mat-card[.//mat-card-title[normalize-space(.)='New Messages']]//a[contains(@class,'link-top')]");
    private static final By TASK_GRID_HEADERS = By.xpath(
            "//div[contains(@class,'tabs-content-my-tasks')]//th//span[contains(@class,'k-column-title')]");
    private static final By TASK_GRID_ROWS = By.xpath(
            "//div[contains(@class,'tabs-content-my-tasks')]//tr[contains(@class,'k-master-row')]");
    private static final By DATA_BREACH_BUTTON = By.xpath("//button[contains(@class,'check-now-btn')]");
    private static final By DATA_BREACH_NEW_BADGE = By.xpath(
            "//button[contains(@class,'check-now-btn')]/preceding-sibling::span[contains(@class,'new-badge')]");
    private static final By USAGE_REPORT_SEARCH = By.xpath("//mat-sidenav-content//button[normalize-space(.)='SEARCH' or normalize-space(.)='Search']");
    private static final By USAGE_REPORT_SELECTED = By.xpath(
            "//mat-radio-button[contains(@class,'mat-mdc-radio-checked')] | //mat-radio-button[.//input[@type='radio' and @aria-checked='true']]");
    private static final By USAGE_REPORT_ROWS = By.xpath("//mat-sidenav-content//tr[contains(@class,'k-master-row')]");
    private static final By INBOX_UNREAD_TITLES = By.xpath("//mat-card-title[contains(@class,'header-text-unread')]");

    private final WebDriverWait pageWait;

    public ProviderDashboardNavigationPages(WebDriver driver) {
        super(driver);
        pageWait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    // ---------- Dashboard ----------

    public void openDashboard() {
        clickTopMenu("Dashboard");
        pageWait.until(ExpectedConditions.visibilityOfElementLocated(WELCOME));
    }

    public String welcomeText() {
        return pageWait.until(ExpectedConditions.visibilityOfElementLocated(WELCOME)).getText().replaceAll("\\s+", " ").trim();
    }

    /** Top-level left-menu labels in display order (icons and 'new' badges stripped). */
    public List<String> topMenuLabels() {
        pageWait.until(ExpectedConditions.numberOfElementsToBeMoreThan(TOP_MENU_LINKS, 4));
        List<String> labels = new ArrayList<String>();
        for (WebElement link : driver.findElements(TOP_MENU_LINKS)) {
            labels.add(menuLabel(link));
        }
        return labels;
    }

    /**
     * Expands a group menu and returns its visible sub-menu labels, then collapses
     * it again so the next group starts from the same state.
     */
    public List<String> expandGroupMenu(String group) {
        WebElement link = topMenuLink(group);
        jsScrollIntoView(link);
        jsClick(link);
        By children = By.xpath("//mat-sidenav//mat-list-item[count(ancestor::mat-list-item)=0]"
                + "[.//a[contains(@class,'menu-header')][count(ancestor::mat-list-item)=1][" + labelPredicate(group) + "]]"
                + "//mat-list-item//a");
        List<String> labels = new ArrayList<String>();
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOfElementLocated(children));
            for (WebElement child : driver.findElements(children)) {
                if (child.isDisplayed()) {
                    labels.add(menuLabel(child));
                }
            }
        } catch (TimeoutException e) {
            // no visible sub-menu; caller asserts on the empty list
        }
        jsClick(topMenuLink(group));
        waitForSeconds(1);
        return labels;
    }

    public String versionLabel() {
        WebElement version = pageWait.until(ExpectedConditions.presenceOfElementLocated(VERSION_LABEL));
        jsScrollIntoView(version);
        return version.getText().trim();
    }

    /** True when any visible element on the current page shows the given text. */
    public boolean isTextVisibleOnPage(String text) {
        for (WebElement element : driver.findElements(By.xpath("//*[contains(normalize-space(.)," + xpathLiteral(text) + ")]"
                + "[not(self::script) and not(self::style) and not(self::html) and not(self::body)]"))) {
            if (element.isDisplayed()) {
                return true;
            }
        }
        return false;
    }

    /** Waits for text to show, e.g. while the Inbox loads its message list and the opened message. */
    public boolean waitForTextVisibleOnPage(String text, int seconds) {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(seconds)).until(d -> {
                try {
                    return isTextVisibleOnPage(text);
                } catch (StaleElementReferenceException e) {
                    return false;
                }
            });
        } catch (TimeoutException e) {
            return false;
        }
    }

    // ---------- Profile ----------

    /** Opens the header Profile menu and returns its text. */
    public String openProfileMenu() {
        closeOpenMenus();
        waitForElementClickable(HEADER_PROFILE).click();
        WebElement panel = pageWait.until(ExpectedConditions.visibilityOfElementLocated(OPEN_MENU_PANELS));
        return panel.getText().replaceAll("\\s+", " ").trim();
    }

    /** Opens the Profile sub-menu of the header Profile menu and returns all open menu text. */
    public String openProfileSubMenu() {
        openProfileMenu();
        WebElement profileItem = waitForElementClickable(By.xpath(
                "//div[contains(@class,'mat-mdc-menu-panel')]//button[normalize-space(.)='Profile']"));
        profileItem.click();
        pageWait.until(ExpectedConditions.numberOfElementsToBeMoreThan(OPEN_MENU_PANELS, 1));
        StringBuilder text = new StringBuilder();
        for (WebElement panel : driver.findElements(OPEN_MENU_PANELS)) {
            text.append(panel.getText().replaceAll("\\s+", " ").trim()).append(" || ");
        }
        return text.toString();
    }

    public void closeOpenMenus() {
        for (int i = 0; i < 3 && !driver.findElements(OPEN_MENU_PANELS).isEmpty(); i++) {
            new Actions(driver).sendKeys(Keys.ESCAPE).perform();
            waitForSeconds(1);
        }
    }

    // ---------- New Messages card ----------

    /** Clicks the first New Messages item and returns its subject line. */
    public String openFirstNewMessage() {
        pageWait.until(ExpectedConditions.visibilityOfElementLocated(NEW_MESSAGES_CARD));
        WebElement item = pageWait.until(ExpectedConditions.visibilityOfElementLocated(NEW_MESSAGE_ITEMS));
        String subject = item.findElement(By.xpath(".//div[contains(@class,'db-item-info')]/p")).getText().trim();
        // The dashboard re-renders while its cards load; a click during that is lost, so retry
        // (re-locating the item) until the app routes away from the dashboard.
        for (int attempt = 1; attempt <= 3 && driver.getCurrentUrl().contains("/dashboards/"); attempt++) {
            try {
                WebElement info = pageWait.until(ExpectedConditions.elementToBeClickable(By.xpath(
                        "(" + "//mat-card[.//*[normalize-space(.)='New Messages']]//div[contains(@class,'db-item-info')]" + ")[1]")));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", info);
                info.click();
                waitForElementDisappear(driver, By.xpath(SPINNER));
                new WebDriverWait(driver, Duration.ofSeconds(10)).until(d -> !d.getCurrentUrl().contains("/dashboards/"));
            } catch (TimeoutException | org.openqa.selenium.StaleElementReferenceException e) {
                System.out.println("New Messages item click did not navigate (attempt " + attempt + ")");
            }
        }
        return subject;
    }

    public void clickViewMessages() {
        WebElement link = waitForElementClickable(VIEW_MESSAGES);
        jsScrollIntoView(link);
        link.click();
        waitForElementDisappear(driver, By.xpath(SPINNER));
    }

    // ---------- Task ----------

    public List<String> taskGridHeaders() {
        pageWait.until(ExpectedConditions.presenceOfElementLocated(TASK_GRID_HEADERS));
        List<String> headers = new ArrayList<String>();
        for (WebElement header : driver.findElements(TASK_GRID_HEADERS)) {
            String text = textOf(header);
            if (!text.isEmpty()) {
                headers.add(text);
            }
        }
        return headers;
    }

    public int taskRecordCount() {
        return driver.findElements(TASK_GRID_ROWS).size();
    }

    // ---------- Recently viewed / accessed patient cards ----------

    /**
     * Dashboard card whose title contains the given text. LIVE-RECON: not rendered
     * for gp2white1 on UAT before a patient is viewed (cards seen: New Messages,
     * Upcoming Appointments, Task), so this is convention-based until certified.
     */
    private By recentCard(String cardTitle) {
        return By.xpath("//mat-card[.//*[self::mat-card-title or self::h3 or self::h4]"
                + "[contains(normalize-space(.)," + xpathLiteral(cardTitle) + ")]]");
    }

    public boolean isDashboardCardShown(String cardTitle) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(15))
                    .until(ExpectedConditions.visibilityOfElementLocated(recentCard(cardTitle)));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    /** Clicks the first view icon in the named card. */
    public void openFirstPatientInCard(String cardTitle) {
        // LIVE-OBSERVED (18 Dec 2026, UAT 9.3.7): "Recently Viewed Patients" card lists avatar + NAME + eye icon per
        // row; the eye is not a mat-icon with the text 'visibility', so any icon form (ligature text, fontIcon /
        // svgIcon attribute, img, svg, titled button) is accepted, and the patient name is the fallback.
        String strCard = "//mat-card[.//*[self::mat-card-title or self::h3 or self::h4]"
                + "[contains(normalize-space(.)," + xpathLiteral(cardTitle) + ")]]";
        By viewIcon = By.xpath("(" + strCard
                + "//*[normalize-space(text())='visibility' or normalize-space(text())='remove_red_eye'"
                + " or contains(@fonticon,'visib') or contains(@svgicon,'visib') or contains(@svgicon,'eye')"
                + " or contains(@data-mat-icon-name,'visib') or contains(@data-mat-icon-name,'eye')"
                + " or self::img[contains(@src,'view') or contains(@src,'eye')]"
                + " or self::button[contains(@title,'View') or contains(@mattooltip,'View') or contains(@aria-label,'View')]"
                + " or contains(@class,'eye') or contains(@class,'visib')])[1]");
        WebElement icon = null;
        try {
            icon = new WebDriverWait(driver, Duration.ofSeconds(15)).until(ExpectedConditions.presenceOfElementLocated(viewIcon));
        } catch (TimeoutException e) {
            List<WebElement> lstRows = driver.findElements(By.xpath(strCard
                    + "//*[contains(@class,'item') or self::li or self::tr][.//*[normalize-space(text())!='']][1]"));
            System.out.println(">>> View icon not found in '" + cardTitle + "'; first row HTML :: "
                    + (lstRows.isEmpty() ? "(none)" : String.valueOf(lstRows.get(0).getAttribute("outerHTML")).replaceAll("\\s+", " ")));
            List<WebElement> lstNames = driver.findElements(By.xpath(strCard
                    + "//*[self::span or self::p or self::div or self::a][normalize-space(text())!=''][not(*)]"
                    + "[not(contains(normalize-space(.)," + xpathLiteral(cardTitle) + "))]"));
            if (lstNames.isEmpty()) {
                throw e;
            }
            icon = lstNames.get(0);
            System.out.println(">>> Opening the first patient by name :: " + icon.getText());
        }
        jsScrollIntoView(icon);
        jsClick(icon);
        waitForElementDisappear(driver, By.xpath(SPINNER));
    }

    public boolean isPatientRecordOpen() {
        try {
            // Search card layout has 'Send a Message'; the record opened from the dashboard card (LIVE-OBSERVED
            // 18 Dec 2026) shows 'Back to search' + patient details + a 'Patient Record' heading + NHI instead.
            By record = By.xpath("//span[contains(text(),'Send a Message')]"
                    + " | //*[contains(normalize-space(text()),'Patient Record')]"
                    + " | //*[contains(normalize-space(text()),'NHI')]");
            By backToSearch = By.xpath("//*[contains(normalize-space(text()),'Back to search')]");
            new WebDriverWait(driver, Duration.ofSeconds(30)).until(d -> {
                for (WebElement element : d.findElements(record)) {
                    try {
                        if (element.isDisplayed()) {
                            String text = element.getText();
                            boolean blSearchCard = text.contains("Send a Message");
                            if (blSearchCard || !d.findElements(backToSearch).isEmpty()) {
                                System.out.println(">>> Patient record shown :: " + text.replaceAll("\\s+", " "));
                                return true;
                            }
                        }
                    } catch (Exception ignored) {
                        // stale while the page renders
                    }
                }
                return false;
            });
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    // ---------- Data Breach Report ----------

    public boolean isDataBreachNewBadgeShown() {
        pageWait.until(ExpectedConditions.visibilityOfElementLocated(DATA_BREACH_BUTTON));
        List<WebElement> badges = driver.findElements(DATA_BREACH_NEW_BADGE);
        return !badges.isEmpty() && badges.get(0).isDisplayed() && "NEW".equalsIgnoreCase(badges.get(0).getText().trim());
    }

    public void openDataBreachReport() {
        waitForElementClickable(DATA_BREACH_BUTTON).click();
        waitForElementDisappear(driver, By.xpath(SPINNER));
        pageWait.until(ExpectedConditions.urlContains("usage-report"));
    }

    public String selectedUsageReport() {
        WebElement selected = pageWait.until(ExpectedConditions.presenceOfElementLocated(USAGE_REPORT_SELECTED));
        return selected.getText().replaceAll("\\s+", " ").trim();
    }

    /** Runs the default report search and returns the number of data rows shown. */
    public int searchUsageReport(String reportTitle) {
        WebElement search = waitForElementClickable(USAGE_REPORT_SEARCH);
        jsScrollIntoView(search);
        search.click();
        waitForElementDisappear(driver, By.xpath(SPINNER));
        pageWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
                "//mat-sidenav-content//*[normalize-space(text())=" + xpathLiteral(reportTitle) + "]")));
        try {
            pageWait.until(ExpectedConditions.numberOfElementsToBeMoreThan(USAGE_REPORT_ROWS, 0));
        } catch (TimeoutException e) {
            return 0;
        }
        return driver.findElements(USAGE_REPORT_ROWS).size();
    }

    // ---------- Header: global search ----------

    public void typeGlobalSearch(String text) {
        WebElement input = waitForElementClickable(HEADER_SEARCH);
        input.click();
        input.clear();
        input.sendKeys(text);
    }

    /** Visible search suggestions after typing (waits briefly for the autocomplete). */
    public List<String> globalSearchOptions() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(8))
                    .until(ExpectedConditions.visibilityOfElementLocated(SEARCH_OPTIONS));
        } catch (TimeoutException e) {
            return new ArrayList<String>();
        }
        List<String> options = new ArrayList<String>();
        for (WebElement option : driver.findElements(SEARCH_OPTIONS)) {
            // Only real menu results carry an image; the "No records found" placeholder does not.
            if (option.isDisplayed() && !option.findElements(By.tagName("img")).isEmpty()) {
                options.add(option.getText().replaceAll("\\s+", " ").trim());
            }
        }
        return options;
    }

    /** Selects the suggestion whose title (image alt) matches the menu name. */
    public void selectGlobalSearchOption(String menuName) {
        By option = By.xpath("//mat-option[.//img[@alt=" + xpathLiteral(menuName) + "]]");
        waitForElementClickable(option).click();
        waitForElementDisappear(driver, By.xpath(SPINNER));
    }

    public String globalSearchValue() {
        return waitForElement(HEADER_SEARCH).getAttribute("value");
    }

    public void clearGlobalSearch() {
        waitForElementClickable(HEADER_SEARCH_CLEAR).click();
        waitForSeconds(1);
    }

    // ---------- Header: icons ----------

    public void clickHeaderLogo() {
        waitForElementClickable(HEADER_LOGO).click();
        waitForElementDisappear(driver, By.xpath(SPINNER));
    }

    public void clickHeaderMessages() {
        closeOpenMenus();
        waitForElementClickable(HEADER_MESSAGES).click();
        waitForElementDisappear(driver, By.xpath(SPINNER));
    }

    /** Unread count shown on the header Messages badge (0 when no badge). */
    public int headerUnreadCount() {
        WebElement button = pageWait.until(ExpectedConditions.visibilityOfElementLocated(HEADER_MESSAGES));
        String digits = button.getText().replaceAll("[^0-9]", "");
        return digits.isEmpty() ? 0 : Integer.parseInt(digits);
    }

    /** Waits until the header badge shows the expected count; returns the last count seen. */
    public int waitForHeaderUnreadCount(int expected) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(20)).until(d -> headerUnreadCount() == expected);
        } catch (TimeoutException e) {
            // return what is shown; the step asserts
        }
        return headerUnreadCount();
    }

    public int inboxUnreadVisibleCount() {
        try {
            pageWait.until(ExpectedConditions.visibilityOfElementLocated(INBOX_UNREAD_TITLES));
        } catch (TimeoutException e) {
            return 0;
        }
        return driver.findElements(INBOX_UNREAD_TITLES).size();
    }

    /** Opens the first unread inbox message. */
    public void openFirstUnreadInboxMessage() {
        WebElement unread = pageWait.until(ExpectedConditions.elementToBeClickable(INBOX_UNREAD_TITLES));
        // The fixed header overlaps a row scrolled to the top, so a native click is intercepted.
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", unread);
        jsClick(unread);
        waitForElementDisappear(driver, By.xpath(SPINNER));
        waitForSeconds(2);
    }

    /** Selects a language from the header Language menu. */
    public void selectLanguage(String language) {
        closeOpenMenus();
        waitForElementClickable(HEADER_LANGUAGE).click();
        By option = By.xpath("//div[contains(@class,'mat-mdc-menu-panel')]//button[normalize-space(.)="
                + xpathLiteral(language) + "]");
        waitForElementClickable(option).click();
        waitForElementDisappear(driver, By.xpath(SPINNER));
    }

    /** Waits until the first top-level menu shows the expected label; returns the label seen. */
    public String waitForFirstMenuLabel(String expected) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(20)).until(d -> expected.equals(firstMenuLabel()));
        } catch (TimeoutException e) {
            // return what is shown; the step asserts
        }
        return firstMenuLabel();
    }

    // ---------- Destination checks ----------

    public String pageHeading() {
        WebElement heading = pageWait.until(ExpectedConditions.visibilityOfElementLocated(PAGE_HEADING));
        return heading.getText().replace("help_outline", "").replaceAll("\\s+", " ").trim();
    }

    /**
     * Waits for the routed page to show the expected h1. Angular keeps the previous
     * page (e.g. "Welcome ...") on screen for a few seconds after a menu or search
     * selection, so reading the heading at once returns the old page.
     */
    public String waitForPageHeading(String expected) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(30)).until(d -> {
                try {
                    return expected.equals(pageHeading());
                } catch (org.openqa.selenium.StaleElementReferenceException e) {
                    return false;
                }
            });
        } catch (TimeoutException e) {
            // return what is shown; the step asserts
        }
        return pageHeading();
    }

    public String currentUrl() {
        return driver.getCurrentUrl();
    }

    // ---------- helpers ----------

    private void clickTopMenu(String label) {
        WebElement link = topMenuLink(label);
        jsScrollIntoView(link);
        jsClick(link);
        waitForElementDisappear(driver, By.xpath(SPINNER));
    }

    private WebElement topMenuLink(String label) {
        return pageWait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(
                "//mat-sidenav//a[contains(@class,'menu-header')][count(ancestor::mat-list-item)=1]["
                        + labelPredicate(label) + "]")));
    }

    private String firstMenuLabel() {
        List<WebElement> links = driver.findElements(TOP_MENU_LINKS);
        return links.isEmpty() ? "" : menuLabel(links.get(0));
    }

    private static String labelPredicate(String label) {
        return ".//span[normalize-space(.)=" + xpathLiteral(label) + "]";
    }

    /** Menu text without the expand icon ligature or the 'new' badge. */
    private String menuLabel(WebElement link) {
        Object text = ((JavascriptExecutor) driver).executeScript(
                "var c=arguments[0].cloneNode(true);"
                        + "c.querySelectorAll('mat-icon,[class*=badge],[class*=new]').forEach(function(e){e.remove();});"
                        + "return c.textContent;", link);
        return text == null ? "" : text.toString().replaceAll("\\s+", " ").trim();
    }

    private String textOf(WebElement element) {
        Object text = ((JavascriptExecutor) driver).executeScript("return arguments[0].textContent;", element);
        return text == null ? "" : text.toString().replaceAll("\\s+", " ").trim();
    }

    private static String xpathLiteral(String text) {
        if (!text.contains("'")) {
            return "'" + text + "'";
        }
        if (!text.contains("\"")) {
            return "\"" + text + "\"";
        }
        return "concat('" + text.replace("'", "',\"'\",'") + "')";
    }
}
