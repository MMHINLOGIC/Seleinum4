package Happy_Path_Patient_Mobile_App.screens;

import cap.common.BaseScreen;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.SupportsContextSwitching;
import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.net.URI;
import java.time.Duration;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;

public class MobileHealthToolsScreen extends BaseScreen {
    private static final String NATIVE = "NATIVE_APP";
    private static final String MMH = "managemyhealth.co.nz";
    private static final String CHROME_APP = "com.android.chrome";
    // Chrome's Android package declares this address-bar resource; the address
    // bar stays in the native tree, so a destination can be confirmed without a
    // webview context for the page that was opened.
    private static final By CHROME_ADDRESS = By.id(CHROME_APP + ":id/url_bar");
    private static final String[] CHROME_FIRST_RUN_PROMPTS = {"Use without an account", "No thanks",
            "Accept all", "Got it", "Not now", "Stay signed out"};
    private static final By SEEK_SEARCH = By.id("myInput");
    private static final By SEEK_SEARCH_BUTTON = By.cssSelector(".flex.wid button[type='submit']");
    private static final By SEEK_SIGN_OUT = By.cssSelector("img[src$='/sign-out.svg'], img[src='sign-out.svg']");
    private static final By SEEK_MENU = By.cssSelector("button.sidebar-toggle");
    private static final By SEEK_BOOKMARKS = By.linkText("My Bookmarks");
    private static final By SEEK_RETURN = By.linkText("Manage My Health");
    private static final By ARTICLE_TITLE = By.cssSelector("h5.title-info");
    private static final By ARTICLE_PRINT = By.cssSelector("div.print-icon");
    private static final By ARTICLE_BOOKMARK = By.xpath(
            "//div[contains(concat(' ',normalize-space(@class),' '),' action-cursor ')]"
                    + "[span[normalize-space(.)='Bookmark'] and .//i[contains(@class,'fa-bookmark-o')]]");
    private static final By WEB_PASSWORD = By.cssSelector("input[type='password']");

    private String articlePath;

    public MobileHealthToolsScreen(WebDriver driver) {
        super(driver);
    }

    public void verifySeekTile(String tile, List<String> baseline) {
        new ConnectedSerivceScreen(driver).verifyAuthenticatedHome();
        Assert.assertTrue(baseline.contains(tile), "The dashboard baseline is missing the Seek My Health tile");
        if (driver instanceof AndroidDriver) {
            Rectangle previous = null;
            for (String label : baseline) {
                Rectangle current = waitForElement(androidLabel(label)).getRect();
                if (previous != null) {
                    boolean nextRow = current.getY() > previous.getY() + previous.getHeight();
                    boolean sameRow = Math.abs(current.getY() - previous.getY()) <= previous.getHeight();
                    Assert.assertTrue(nextRow || sameRow && current.getX() > previous.getX(),
                            "Android Home tile order changed at " + label);
                }
                previous = current;
            }
            String tileTitle = "//android.widget.TextView[normalize-space(@text)=" + xpathText(tile) + "]";
            By badge = By.xpath(tileTitle + "/parent::*/descendant::android.widget.TextView"
                    + "[translate(normalize-space(@text),'NEW','new')='new']");
            Assert.assertTrue(driver.findElements(badge).stream().noneMatch(WebElement::isDisplayed),
                    "Seek My Health still has a New badge");
        } else {
            throw new UnsupportedOperationException("The Seek My Health dashboard layout needs an iOS accessibility baseline");
        }
    }

    public void openDashboardTile(String tile) {
        if (driver instanceof AndroidDriver) {
            Assert.assertTrue(click(androidLabel(tile)), "Could not open the dashboard tile " + tile);
        } else {
            new HomeScreen(driver).tapOptionsInHomeScreeniOS(tile);
        }
    }

    public void verifySeekSession(String expectedSite) {
        if (driver instanceof AndroidDriver) {
            wait.until(ignored -> "com.android.chrome".equals(((AndroidDriver) driver).getCurrentPackage()));
        }
        withBrowser(expectedSite, () -> {
            declineCookies();
            waitForElement(SEEK_SEARCH);
            wait.until(ignored -> driver.findElements(SEEK_SIGN_OUT).stream()
                    .anyMatch(WebElement::isDisplayed));
            Assert.assertTrue(driver.findElements(WEB_PASSWORD).stream().noneMatch(WebElement::isDisplayed),
                    "Seek My Health displayed a second login");
        });
    }

    public void searchAndOpenArticle(String expectedSite, String search, String title) {
        withBrowser(expectedSite, () -> {
            declineCookies();
            WebElement input = waitForElement(SEEK_SEARCH);
            input.clear();
            input.sendKeys(search);
            wait.until(ignored -> search.equals(waitForElement(SEEK_SEARCH).getDomProperty("value")));
            wait.until(ExpectedConditions.elementToBeClickable(SEEK_SEARCH_BUTTON)).click();
            By result = By.xpath("//*[contains(concat(' ',normalize-space(@class),' '),' card-title ')"
                    + " and normalize-space(.)=" + xpathText(title) + "]");
            wait.until(ExpectedConditions.elementToBeClickable(result)).click();
            verifyArticleTitle(title);
            articlePath = pathOf(driver.getCurrentUrl());
        });
    }

    public void bookmarkAndPrint(String expectedSite, String title) {
        withBrowser(expectedSite, () -> {
            verifyArticleTitle(title);
            openBookmarks();
            boolean bookmarked = driver.findElements(articleLink(title)).stream().anyMatch(WebElement::isDisplayed);
            driver.navigate().back();
            verifyArticleTitle(title);
            if (!bookmarked) {
                wait.until(ExpectedConditions.elementToBeClickable(ARTICLE_BOOKMARK)).click();
            }
            wait.until(ExpectedConditions.elementToBeClickable(ARTICLE_PRINT)).click();
        });
        verifyAndroidPrintPreview();
    }

    public void reopenBookmarkedArticle(String expectedSite, String title) {
        Assert.assertNotNull(articlePath, "The article must be opened before checking My Bookmarks");
        withBrowser(expectedSite, () -> {
            openBookmarks();
            wait.until(ExpectedConditions.elementToBeClickable(articleLink(title))).click();
            verifyArticleTitle(title);
            Assert.assertEquals(pathOf(driver.getCurrentUrl()), articlePath, "My Bookmarks opened a different article");
        });
    }

    public void openSharedArticle(String expectedSite, URI url, String title) {
        withBrowser(expectedSite, () -> {
            Assert.assertTrue(sameOrigin(expectedSite, url.toString()), "Shared link is outside Seek My Health");
            driver.navigate().to(url.toString());
            verifyArticleTitle(title);
            Assert.assertTrue(driver.findElements(WEB_PASSWORD).stream().noneMatch(WebElement::isDisplayed),
                    "The shared article requires a separate browser login");
        });
    }

    public void returnToMmh(String expectedSite) {
        withBrowser(expectedSite, () -> wait.until(ExpectedConditions.elementToBeClickable(SEEK_RETURN)).click());
        new ConnectedSerivceScreen(driver).verifyAuthenticatedHome();
    }

    /**
     * HP-CS-03.04 (redirection-only, user decision 2026-12-08): follow the Seek
     * My Health return link and confirm the browser lands on the configured MMH
     * destination host. The MMH portal shows its own sign-in page, so the
     * authenticated Home state is not asserted here.
     */
    public void followReturnLink(String expectedSite, String linkText, String destination) {
        Assert.assertTrue(driver instanceof AndroidDriver,
                "The Seek My Health return link is verified on Android only");
        String target = requireHttpsUrl(destination, "Configure the Seek My Health return destination");
        AtomicReference<String> href = new AtomicReference<>();
        withBrowser(expectedSite, () -> {
            declineCookies();
            WebElement link = wait.until(ExpectedConditions.elementToBeClickable(By.linkText(linkText)));
            href.set(link.getDomProperty("href"));
            try {
                link.click();
            } catch (RuntimeException e) {
                // The navigation can invalidate the current browsing context
                // while the click response is still in flight; the address bar
                // assertion below is the authoritative check.
                System.out.println("Seek My Health return link navigation started: " + e.getMessage());
            }
        });
        System.out.println("Seek My Health return link >>> :: " + linkText + " href " + href.get());
        Assert.assertTrue(href.get() == null || sameHost(target, href.get()),
                "The Seek My Health return link points at " + href.get() + " instead of the MMH destination "
                        + hostOf(target));
        String observed = awaitChromeAddress(target);
        System.out.println("Seek My Health return destination >>> :: " + observed);
    }

    public void openMedicAlertJoin(String expectedSite) {
        Assert.assertTrue(driver instanceof AndroidDriver, "The MedicAlert join control is verified on Android only");
        Assert.assertTrue(click(androidLabel("JOIN NOW")), "Could not open MedicAlert Join Now");
        withWebSession(expectedSite, true, () -> Assert.assertTrue(sameOrigin(expectedSite, driver.getCurrentUrl()),
                "MedicAlert did not open its enrolment site"));
    }

    public void submitTestEnrolment(String expectedSite, String testSite, String form, Function<String, String> fixture) {
        requireMedicAlertTestFixture();
        Assert.assertFalse(sameOrigin(expectedSite, testSite), "A separate approved MedicAlert test origin is required");
        Assert.assertTrue(sameOrigin(testSite, testSite), "The approved MedicAlert test URL must use HTTPS");
        withWebSession(testSite, true, () -> {
            submitConfiguredForm(new JSONObject(form), fixture);
        });
    }

    public void openLegacyActivation() {
        Assert.assertTrue(driver instanceof AndroidDriver, "The MedicAlert profile entry is verified on Android only");
        Assert.assertTrue(click(androidLabel("CONNECT MEDICALERT")), "Could not open the MedicAlert profile form");
        By currentMembershipForm = AppiumBy.androidUIAutomator(
                "new UiSelector().textContains(\"Date of Birth\")");
        if (verifyElement(currentMembershipForm)) {
            throw new UnsupportedOperationException("This APK uses Membership ID and Date of Birth, "
                    + "so it cannot execute the checklist's email and activation-code flow");
        }
    }

    public void activateAndPrintTestProfile(String site, String form, Function<String, String> fixture) {
        requireMedicAlertTestFixture();
        JSONObject profile = new JSONObject(form);
        withWebSession(site, true, () -> {
            submitConfiguredForm(profile, fixture);
            JSONArray tabs = profile.getJSONArray("emergencyTabs");
            Assert.assertTrue(tabs.length() > 0, "Configure the expected emergency tabs for the test profile");
            for (int i = 0; i < tabs.length(); i++) {
                JSONObject tab = tabs.getJSONObject(i);
                wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(tab.getString("control")))).click();
                waitForElement(By.cssSelector(tab.getString("panel")));
            }
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(profile.getString("print")))).click();
        });
        verifyAndroidPrintPreview();
    }

    private void submitConfiguredForm(JSONObject form, Function<String, String> fixture) {
        JSONArray fields = form.getJSONArray("fields");
        Assert.assertTrue(fields.length() > 0, "Configure the approved MedicAlert test form fields");
        for (int i = 0; i < fields.length(); i++) {
            JSONObject field = fields.getJSONObject(i);
            WebElement input = waitForElement(By.cssSelector(field.getString("selector")));
            String value = fixture.apply(field.getString("key"));
            try {
                switch (field.optString("kind", "text")) {
                    case "select":
                        new Select(input).selectByVisibleText(value);
                        break;
                    case "checkbox":
                        if (Boolean.parseBoolean(value) != input.isSelected()) {
                            input.click();
                        }
                        break;
                    case "text":
                        input.clear();
                        input.sendKeys(value);
                        break;
                    default:
                        throw new IllegalArgumentException("Unsupported form field type");
                }
            } catch (RuntimeException e) {
                throw new IllegalStateException("Could not populate test form field " + field.getString("key"));
            }
        }
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(form.getString("submit")))).click();
        waitForElement(By.cssSelector(form.getString("success")));
    }

    private void openBookmarks() {
        if (driver.findElements(SEEK_BOOKMARKS).stream().noneMatch(WebElement::isDisplayed)) {
            wait.until(ExpectedConditions.elementToBeClickable(SEEK_MENU)).click();
        }
        wait.until(ExpectedConditions.elementToBeClickable(SEEK_BOOKMARKS)).click();
    }

    private By articleLink(String title) {
        return By.xpath("//*[contains(concat(' ',normalize-space(@class),' '),' card-title ')"
                + " and normalize-space(.)=" + xpathText(title) + "]");
    }

    private void verifyArticleTitle(String expectedTitle) {
        wait.until(ignored -> driver.findElements(ARTICLE_TITLE).stream().anyMatch(title ->
                title.isDisplayed() && expectedTitle.equalsIgnoreCase(title.getText().trim())));
    }

    private void declineCookies() {
        driver.findElements(By.xpath("//button[normalize-space(.)='Decline']")).stream()
                .filter(WebElement::isDisplayed).findFirst().ifPresent(WebElement::click);
    }

    private void verifyAndroidPrintPreview() {
        Assert.assertTrue(driver instanceof AndroidDriver, "The PDF print preview is verified on Android only");
        AndroidDriver android = (AndroidDriver) driver;
        wait.until(ignored -> "com.android.printspooler".equals(android.getCurrentPackage()));
        waitForElement(androidLabel("Save as PDF"));
        driver.navigate().back();
    }

    /**
     * Chrome on a freshly booted emulator shows first-run prompts ("Use without
     * an account", "No thanks", possibly "Accept all") that hide the page. They
     * are native Chrome views, so they are dismissed from the native context and
     * never fail the scenario when they are absent.
     */
    public void dismissChromePrompts() {
        if (!(driver instanceof AndroidDriver)) {
            return;
        }
        AndroidDriver android = (AndroidDriver) driver;
        for (int round = 0; round < 3; round++) {
            if (!CHROME_APP.equals(android.getCurrentPackage())) {
                return;
            }
            boolean dismissed = false;
            for (String label : CHROME_FIRST_RUN_PROMPTS) {
                for (WebElement prompt : driver.findElements(By.xpath("//*[@text=" + xpathText(label) + "]"))) {
                    if (!prompt.isDisplayed()) {
                        continue;
                    }
                    try {
                        prompt.click();
                        System.out.println("Dismissed the Chrome first-run prompt " + label);
                        dismissed = true;
                    } catch (RuntimeException e) {
                        System.out.println("Chrome first-run prompt not clickable yet: " + label);
                    }
                    break;
                }
                if (dismissed) {
                    break;
                }
            }
            if (!dismissed && round > 0) {
                return;
            }
            waitForSecond(dismissed ? 1 : 2);
        }
    }

    private String awaitChromeAddress(String destination) {
        AndroidDriver android = (AndroidDriver) driver;
        AtomicReference<String> observed = new AtomicReference<>("no address exposed");
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .withMessage(() -> "Expected the browser to navigate to the MMH destination "
                        + hostOf(destination) + "; Chrome showed " + observed.get())
                .until(ignored -> {
                    if (!CHROME_APP.equals(android.getCurrentPackage())) {
                        return false;
                    }
                    for (WebElement address : driver.findElements(CHROME_ADDRESS)) {
                        String value = address.getText();
                        if (value != null && !value.trim().isEmpty()) {
                            observed.set(value.trim());
                        }
                        if (sameHost(destination, value)) {
                            return true;
                        }
                    }
                    return false;
                });
        return observed.get();
    }

    private void withBrowser(String site, Runnable action) {
        if (driver instanceof AndroidDriver) {
            AndroidDriver android = (AndroidDriver) driver;
            wait.until(ignored -> CHROME_APP.equals(android.getCurrentPackage()));
            dismissChromePrompts();
        }
        withWebSession(site, false, action);
    }

    private void withWebSession(String site, boolean inApp, Runnable action) {
        SupportsContextSwitching contexts = (SupportsContextSwitching) driver;
        try {
            new WebDriverWait(driver, Duration.ofSeconds(30))
                    .withMessage(inApp
                            ? "The approved MedicAlert site was not found in the app WebView. Use the native app profile "
                                    + "without a Chrome-only device socket and configure the approved test route."
                            : "External browser context unavailable. Enable Chrome/Safari webview discovery "
                                    + "and use a matching browser driver.").until(ignored -> {
                for (String handle : contexts.getContextHandles()) {
                    String name = handle.toLowerCase(Locale.ROOT);
                    boolean external = name.contains("chrome") || name.contains("chromium") || name.contains("safari");
                    if (inApp ? external || !name.startsWith("webview") : !external) {
                        continue;
                    }
                    contexts.context(handle);
                    if (isExpectedWebPage(site, inApp)) {
                        return true;
                    }
                    for (String tab : driver.getWindowHandles()) {
                        driver.switchTo().window(tab);
                        if (isExpectedWebPage(site, inApp)) {
                            return true;
                        }
                    }
                    contexts.context(NATIVE);
                }
                return false;
            });
            action.run();
        } finally {
            contexts.context(NATIVE);
        }
    }

    private boolean isExpectedWebPage(String site, boolean inApp) {
        return sameOrigin(site, driver.getCurrentUrl())
                && (inApp || driver.findElements(SEEK_SIGN_OUT).stream().anyMatch(WebElement::isDisplayed));
    }

    private static void requireMedicAlertTestFixture() {
        Assert.assertTrue("UAT".equalsIgnoreCase(System.getProperty("env"))
                        && Boolean.getBoolean("connectedServices.useMedicAlertTestProfile"),
                "MedicAlert submissions require an approved isolated UAT profile and explicit test opt-in");
    }

    private static By androidLabel(String label) {
        return AppiumBy.androidUIAutomator("new UiSelector().text(\"" + label.replace("\\", "\\\\")
                .replace("\"", "\\\"") + "\")");
    }

    private static String xpathText(String text) {
        if (!text.contains("'")) {
            return "'" + text + "'";
        }
        Assert.assertFalse(text.contains("\""), "Use a label without mixed quote characters");
        return "\"" + text + "\"";
    }

    private static String pathOf(String url) {
        return URI.create(url).getPath();
    }

    private static String requireHttpsUrl(String address, String message) {
        String value = address == null ? "" : address.trim();
        Assert.assertFalse(value.isEmpty() || value.startsWith("&"), message + ": got " + address);
        URI url = URI.create(value.contains("://") ? value : "https://" + value);
        Assert.assertTrue("https".equalsIgnoreCase(url.getScheme()) && url.getHost() != null,
                message + ": " + value + " is not an https URL");
        return value;
    }

    private static String asHttpsUrl(String address) {
        if (address == null) {
            return null;
        }
        String value = address.trim();
        if (value.isEmpty()) {
            return null;
        }
        return value.contains("://") ? value : "https://" + value;
    }

    /** Host-only match, used for the redirection-only return check. */
    private static boolean sameHost(String expected, String actual) {
        String expectedHost = hostOf(expected);
        String actualHost = hostOf(actual);
        return expectedHost != null && actualHost != null
                && expectedHost.equalsIgnoreCase(actualHost);
    }

    private static String hostOf(String address) {
        String value = asHttpsUrl(address);
        if (value == null) {
            return null;
        }
        try {
            String host = URI.create(value).getHost();
            return host == null ? null : host.toLowerCase(Locale.ROOT).replaceFirst("^www\\.", "");
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    private static boolean sameOrigin(String expected, String actual) {
        try {
            URI a = URI.create(expected);
            URI b = URI.create(actual);
            return "https".equalsIgnoreCase(a.getScheme()) && "https".equalsIgnoreCase(b.getScheme())
                    && a.getHost() != null && a.getHost().equalsIgnoreCase(b.getHost())
                    && a.getPort() == b.getPort() && b.getUserInfo() == null;
        } catch (IllegalArgumentException | NullPointerException e) {
            return false;
        }
    }
}
