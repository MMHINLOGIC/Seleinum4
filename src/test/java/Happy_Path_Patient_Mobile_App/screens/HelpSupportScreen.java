package Happy_Path_Patient_Mobile_App.screens;

import cap.common.BaseScreen;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.net.URI;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Predicate;

/**
 * Help and Support on the patient mobile app.
 *
 * <p>The Home tile opens the patient portal page in Chrome. The page is read and
 * tapped from the phone's screen (Chrome publishes its text and links there) and
 * every destination is checked in Chrome's address bar, so no Chromedriver is
 * needed on the Appium machine. A page left under its "Loading..." screen is
 * reported as a failure: a patient could not tap anything on it either.</p>
 */
public class HelpSupportScreen extends BaseScreen {

    // ---------- Variables ----------

    private static final String MMH_APP = "managemyhealth.co.nz";
    private static final String CHROME_APP = "com.android.chrome";
    // Chrome shows first-run prompts on a freshly booted emulator. They are only
    // dismissed when displayed, so a device that already completed onboarding is
    // not affected.
    private static final List<String> CHROME_FIRST_RUN_PROMPTS = List.of(
            "Use without an account", "No thanks", "Accept all", "Got it", "Not now", "Stay signed out");

    // Chrome's first-run and consent prompts are native dialogs; they are
    // optional, so every candidate is tapped only when it is on screen.
    private static final String[] CHROME_PROMPTS = {
            "Use without an account", "No thanks", "Not now", "Accept all", "Got it", "Continue"
    };
    private static final int PAGE_LOAD_SECONDS = 60;
    // The portal can put its loading screen up a few seconds after the page text
    // appears, so the first look at it waits this long.
    private static final int PAGE_SETTLE_SECONDS = 8;
    private static final int LOADING_CHECK_SECONDS = 20;
    private static final int LOADING_MAX_SECONDS = 180;
    private static final int MAX_PAGE_SWIPES = 30;
    // The page can ignore a few swipes while it is still loading.
    private static final int END_OF_PAGE_SWIPES = 5;

    public HelpSupportScreen(WebDriver driver) {
        super(driver);
    }

    // ---------- Locators ----------

    // Chrome's Android package declares this address-bar resource.
    private static final By CHROME_ADDRESS = By.id(CHROME_APP + ":id/url_bar");
    private static final By HELP_AND_SUPPORT_TILE = AppiumBy.androidUIAutomator(
            "new UiSelector().className(\"android.widget.TextView\").text(\"Help and Support\")");
    private static final By ANDROID_HELP_SUPPORT_TILE =
            AppiumBy.androidUIAutomator("new UiSelector().text(\"Help and Support\")");
    private static final By ANDROID_HOME_TAB = By.xpath(
            "//*[@text='home Home'] | //android.widget.TabWidget//android.view.View[@text='Home']");
    private static final By PAGE_LOADING = By.xpath("//android.widget.Image[@text='Loading...']");
    private static final By PAGE_LINKS = By.xpath(
            "//android.webkit.WebView//*[@clickable='true' and (@content-desc!='' or @text!='')]");
    private static final By PAGE_TEXTS = By.xpath("//android.webkit.WebView//android.widget.TextView[@text!='']");

    private static final String strAnyTextLocator =
            "//*[@text=<<TEXT>>]";
    private static final String strTextOrDescriptionLocator =
            "//*[@text=\"<<TEXT>>\" or @content-desc=\"<<TEXT>>\"]";
    // ---------- Functions ----------

    public void openFromHome() {
        Assert.assertTrue(click(HELP_AND_SUPPORT_TILE), "Could not open Help and Support from the MMH Home screen");
        waitForChrome();
        dismissChromeFirstRunPrompts();
    }

    private void waitForChrome() {
        Assert.assertTrue(driver instanceof AndroidDriver, "Help and Support is verified on Android only");
        AndroidDriver android = (AndroidDriver) driver;
        new WebDriverWait(driver, Duration.ofSeconds(90))
                .withMessage("Help and Support did not hand over to Chrome")
                .until(ignored -> CHROME_APP.equals(android.getCurrentPackage()));
    }

    /**
     * Watches Chrome briefly and dismisses every first-run prompt it shows. The
     * full window is always observed because the prompts can appear a few seconds
     * after Chrome starts.
     */
    private void dismissChromeFirstRunPrompts() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10), Duration.ofMillis(500)).until(ignored -> {
                dismissVisiblePrompt();
                return false;
            });
        } catch (org.openqa.selenium.TimeoutException expected) {
            // The window is the observation period, not a failure condition.
        }
    }

    private void dismissVisiblePrompt() {
        for (String label : CHROME_FIRST_RUN_PROMPTS) {
            for (WebElement prompt : driver.findElements(byExactText(label))) {
                if (prompt.isDisplayed()) {
                    System.out.println("Chrome first-run prompt dismissed: " + label);
                    prompt.click();
                    return;
                }
            }
        }
    }

    /**
     * Waits until the Chrome address bar shows the configured destination. The
     * address bar hides while the page is scrolled, so the check re-reads it as
     * soon as the toolbar is visible again.
     */
    public void verifyPage(String expectedUrl) {
        URI expected = parseWebsite(expectedUrl);
        Assert.assertNotNull(expected, "No confirmed URL configured for the Help and Support destination");
        AtomicReference<String> observed = new AtomicReference<>("no address bar exposed");
        final int[] polls = {0};
        new WebDriverWait(driver, Duration.ofSeconds(90), Duration.ofMillis(500)).withMessage(() ->
                        "Expected " + expected.getHost() + expected.getPath() + "; Chrome showed " + observed.get()
                                + " (foreground package " + currentPackage() + ")")
                .until(ignored -> {
                    boolean matched = driver.findElements(CHROME_ADDRESS).stream().anyMatch(address -> {
                        String value = address.getText();
                        URI parsed = parseWebsite(value);
                        if (parsed != null) {
                            observed.set(parsed.getHost() + parsed.getPath());
                        } else if (value != null && !value.trim().isEmpty()) {
                            observed.set(value.trim().split("\\?")[0]);
                        }
                        return matchesWebsite(expected, value);
                    });
                    if (!matched && polls[0]++ % 3 == 0) {
                        // Chrome hides the toolbar while the page is scrolled; a short
                        // downward drag brings the address bar back into the tree.
                        revealAddressBar();
                    }
                    return matched;
                });
    }

    private String currentPackage() {
        return driver instanceof AndroidDriver ? ((AndroidDriver) driver).getCurrentPackage() : "unknown";
    }

    private void revealAddressBar() {
        Dimension size = driver.manage().window().getSize();
        int x = size.width / 2;
        int startY = (int) (size.height * 0.45);
        int endY = (int) (size.height * 0.75);
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence drag = new Sequence(finger, 1);
        drag.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, startY));
        drag.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        drag.addAction(finger.createPointerMove(Duration.ofMillis(300), PointerInput.Origin.viewport(), x, endY));
        drag.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        ((org.openqa.selenium.remote.RemoteWebDriver) driver).perform(Collections.singletonList(drag));
    }

    /**
     * Opens a Help and Support menu row. Chrome publishes the row to the native
     * tree only once the portal page has painted, which can take a while on the
     * shared emulator, so the row is polled for while the page is scrolled.
     */
    public void openMenuEntry(String label) {
        WebElement entry = waitForPageEntry(label, Duration.ofSeconds(120));
        Assert.assertNotNull(entry, "The Help and Support page did not expose the entry '" + label
                + "'. Chrome reported the page but not its content, so the entry could not be opened.");
        waitForPageReady();
        for (int attempt = 0; attempt < 3; attempt++) {
            String before = currentAddress();
            Assert.assertTrue(click(entry), "Could not open the Help and Support entry '" + label + "'");
            if (waitForAddressChange(before, Duration.ofSeconds(20))) {
                return;
            }
            // The portal overlay can swallow the first tap while the page settles.
            entry = waitForPageEntry(label, Duration.ofSeconds(20));
            if (entry == null) {
                return;
            }
        }
    }

    private WebElement waitForPageEntry(String label, Duration timeout) {
        final int[] polls = {0};
        try {
            return new WebDriverWait(driver, timeout, Duration.ofSeconds(2)).until(ignored -> {
                for (WebElement entry : driver.findElements(byExactText(label))) {
                    if (entry.isDisplayed() && entry.getRect().getHeight() > 0) {
                        return entry;
                    }
                }
                if (polls[0]++ % 3 == 0) {
                    swipeUpShort();
                }
                return null;
            });
        } catch (org.openqa.selenium.TimeoutException notExposed) {
            return null;
        }
    }

    private String currentAddress() {
        return driver.findElements(CHROME_ADDRESS).stream()
                .map(WebElement::getText)
                .filter(text -> text != null && !text.trim().isEmpty())
                .findFirst().orElse("");
    }

    private boolean waitForAddressChange(String before, Duration timeout) {
        try {
            new WebDriverWait(driver, timeout, Duration.ofMillis(500))
                    .until(ignored -> !currentAddress().equals(before));
            return true;
        } catch (org.openqa.selenium.TimeoutException unchanged) {
            return false;
        }
    }

    /**
     * Brings the MMH app back to the foreground so the next scenario starts on
     * the authenticated Home screen.
     */
    public void returnToApp() {
        if (driver instanceof AndroidDriver) {
            ((AndroidDriver) driver).activateApp(MMH_APP);
        }
    }

    private static By byExactText(String text) {
        return By.xpath(strAnyTextLocator.replace("<<TEXT>>", xpathText(text)));
    }

    private static String xpathText(String text) {
        if (!text.contains("'")) {
            return "'" + text + "'";
        }
        Assert.assertFalse(text.contains("\""), "Use a label without mixed quote characters");
        return "\"" + text + "\"";
    }

    private boolean matchesWebsite(URI expected, String address) {
        URI actual = parseWebsite(address);
        if (actual == null || !normalizedHost(expected).equals(normalizedHost(actual))) {
            return false;
        }
        String expectedPath = expected.getPath() == null ? "" : expected.getPath().replaceFirst("/$", "");
        String actualPath = actual.getPath() == null ? "" : actual.getPath().replaceFirst("/$", "");
        return actualPath.equals(expectedPath) || actualPath.startsWith(expectedPath + "/");
    }

    private static String normalizedHost(URI url) {
        return url.getHost().toLowerCase(Locale.ROOT).replaceFirst("^www\\.", "");
    }

    private static URI parseWebsite(String address) {
        if (address == null || address.trim().isEmpty() || address.startsWith("&")) {
            return null;
        }
        try {
            String value = address.trim();
            URI url = URI.create(value.contains("://") ? value : "https://" + value);
            return url.getHost() != null && "https".equalsIgnoreCase(url.getScheme()) ? url : null;
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    // Help and Support page footer, as the practice portal shows it inside Chrome.

    /**
     * Brings the signed-in MMH app to the foreground and waits for the Home
     * screen tile that opens Help &amp; Support.
     */
    public void verifySignedInHome() {
        android().activateApp(MMH_APP);
        try {
            waitForElement(ANDROID_HELP_SUPPORT_TILE);
        } catch (TimeoutException notOnHome) {
            // The app remembers its last tab; return to Home before continuing.
            if (verifyElement(ANDROID_HOME_TAB)) {
                click(ANDROID_HOME_TAB);
            }
            waitForElement(ANDROID_HELP_SUPPORT_TILE);
        }
    }

    /**
     * Opens Help &amp; Support from Home in a single, freshly opened Chrome tab
     * and checks the page address.
     */
    public void openHelpAndSupportPage(String expectedPageUrl) {
        AndroidDriver android = android();
        android.terminateApp(CHROME_APP);
        android.activateApp(MMH_APP);
        waitForElement(ANDROID_HELP_SUPPORT_TILE);
        Assert.assertTrue(click(ANDROID_HELP_SUPPORT_TILE),
                "Could not open Help and Support from the MMH Home screen");
        waitForChrome();
        dismissChromeFirstRun();
        verifyPage(expectedPageUrl);
    }

    /**
     * Taps one footer entry so the browser moves to its destination.
     */
    public void openFooterLink(String label) {
        tapPageLink(label, "The Help & Support footer");
    }

    /**
     * Follows a link inside the page Chrome currently shows, such as the Code of
     * Conduct entry on the Terms of Use page.
     */
    public void followLinkOnOpenPage(String label) {
        tapPageLink(label, "The open Chrome page");
    }

    /**
     * Follows the Support link in the footer of the public sign-in help page,
     * which the app's signed-out help link opens (8.8.1).
     */
    public void openSupportFromSignInHelp() {
        waitForChrome();
        dismissChromeFirstRun();
        tapPageLink("Support", "The sign-in help page");
    }

    /**
     * Waits for Chrome's address bar to show the expected host and path.
     */
    public void verifyChromeDestination(String expectedUrl) {
        verifyPage(expectedUrl);
    }

    /**
     * Asserts the footer navigation exposes an entry with the given caption.
     */
    public void verifyFooterListsLink(String label) {
        findPageLink(label, "The Help & Support footer");
    }

    /**
     * Asserts the footer displays the copyright notice.
     */
    public void verifyFooterCopyrightNotice(String expectedText) {
        String expected = normalizeText(expectedText);
        List<String> seen = new ArrayList<>();
        WebElement notice = scrollPageUntilShown(PAGE_TEXTS, text -> text.contains(expected), seen);
        takeScreenshot(driver);
        Assert.assertNotNull(notice, "The Help & Support footer does not show '" + expectedText
                + "'. Page text found: " + seen);
    }

    private void tapPageLink(String label, String where) {
        findPageLink(label, where);
        waitForPageReady();
        // The page can move while it finishes loading, so the link is read again.
        WebElement link = findPageLink(label, where);
        Assert.assertTrue(click(link), "Could not tap the link '" + label + "'");
    }

    private WebElement findPageLink(String label, String where) {
        String caption = normalizeText(label);
        List<String> seen = new ArrayList<>();
        WebElement link = scrollPageUntilShown(PAGE_LINKS, caption::equalsIgnoreCase, seen);
        Assert.assertNotNull(link, where + " does not show the link '" + label + "'. Links found: " + seen);
        return link;
    }

    /**
     * Waits for the page's "Loading..." screen, which swallows every tap, to go
     * away: one look every 20 seconds for up to 3 minutes, then the test fails.
     */
    private void waitForPageReady() {
        waitForSecond(PAGE_SETTLE_SECONDS);
        for (int waited = 0; !driver.findElements(PAGE_LOADING).isEmpty(); waited += LOADING_CHECK_SECONDS) {
            if (waited >= LOADING_MAX_SECONDS) {
                takeScreenshot(driver);
                Assert.fail("The page in Chrome stayed under its 'Loading...' screen for "
                        + LOADING_MAX_SECONDS + "s, so its links cannot be tapped");
            }
            System.out.println("[help-page] still under its 'Loading...' screen after " + waited + "s");
            waitForSecond(LOADING_CHECK_SECONDS);
        }
    }

    /**
     * Scrolls the open page down until an element with a matching caption is on
     * screen; returns null at the end of the page. Captions seen are collected
     * for the failure message.
     */
    private WebElement scrollPageUntilShown(By locator, Predicate<String> matches, List<String> seen) {
        new WebDriverWait(driver, Duration.ofSeconds(PAGE_LOAD_SECONDS))
                .withMessage("Chrome opened the page but showed no content")
                .until(ignored -> !driver.findElements(PAGE_TEXTS).isEmpty());
        String before = "";
        int unchanged = 0;
        for (int swipe = 0; swipe <= MAX_PAGE_SWIPES && unchanged < END_OF_PAGE_SWIPES; swipe++) {
            for (WebElement element : driver.findElements(locator)) {
                try {
                    String caption = caption(element);
                    if (caption.isEmpty() || !element.isDisplayed() || element.getRect().getHeight() == 0) {
                        continue;
                    }
                    if (matches.test(caption)) {
                        return element;
                    }
                    if (!seen.contains(caption)) {
                        seen.add(caption);
                    }
                } catch (StaleElementReferenceException redrawn) {
                    // The page replaced the element; the next pass reads it again.
                }
            }
            swipeUpShort();
            waitForSecond(1);
            String now = driver.getPageSource();
            unchanged = now.equals(before) ? unchanged + 1 : 0;
            before = now;
        }
        return null;
    }

    private static String caption(WebElement element) {
        String description = normalizeText(element.getAttribute("content-desc"));
        return description.isEmpty() || "null".equals(description)
                ? normalizeText(element.getAttribute("text")) : description;
    }

    /**
     * Chrome on a freshly booted emulator can show first-run and consent
     * prompts. Each candidate is dismissed when present and the step never
     * fails when none is shown.
     */
    public void dismissChromeFirstRun() {
        for (int attempt = 0; attempt < CHROME_PROMPTS.length; attempt++) {
            boolean dismissed = false;
            for (String prompt : CHROME_PROMPTS) {
                By locator = By.xpath(strTextOrDescriptionLocator.replace("<<TEXT>>", prompt));
                for (WebElement candidate : driver.findElements(locator)) {
                    try {
                        if (candidate.isDisplayed() && candidate.getRect().getHeight() > 0) {
                            candidate.click();
                            dismissed = true;
                            break;
                        }
                    } catch (RuntimeException ignored) {
                        // Prompt disappeared while being inspected.
                    }
                }
                if (dismissed) {
                    break;
                }
            }
            if (!dismissed) {
                return;
            }
        }
    }

    private static String normalizeText(String value) {
        return value == null ? "" : value.replaceAll("\\s+", " ").trim();
    }

    private AndroidDriver android() {
        Assert.assertTrue(driver instanceof AndroidDriver,
                "The Help & Support footer scenarios run on the Android emulator");
        return (AndroidDriver) driver;
    }
}
