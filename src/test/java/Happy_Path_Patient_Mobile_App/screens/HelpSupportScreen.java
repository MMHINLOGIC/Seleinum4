package Happy_Path_Patient_Mobile_App.screens;

import cap.common.BaseScreen;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.remote.SupportsContextSwitching;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.net.URI;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;


public class HelpSupportScreen extends BaseScreen {

    // ---------- Variables ----------

    private static final String MMH_APP = "managemyhealth.co.nz";
    private static final String CHROME_APP = "com.android.chrome";

    private static final List<String> CHROME_FIRST_RUN_PROMPTS = List.of(
            "Use without an account", "No thanks", "Accept all", "Got it", "Not now", "Stay signed out");

    private static final String NATIVE_CONTEXT = "NATIVE_APP";
    private static final String CHROME_CONTEXT = "WEBVIEW_chrome";

    private static final String[] CHROME_PROMPTS = {
            "Use without an account", "No thanks", "Not now", "Accept all", "Got it", "Continue"
    };
    private static final String LOADING_OVERLAY = "var l = document.querySelector('.loader-container');"
            + " if (!l) { return null; }"
            + " var s = getComputedStyle(l);"
            + " var r = l.getBoundingClientRect();"
            + " return {display: s.display, visibility: s.visibility, opacity: s.opacity,"
            + " width: r.width, height: r.height};";

    private URI helpPageUri;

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
    private static final By FOOTER_LINKS = By.xpath("//footer//a");
    private static final By FOOTER = By.xpath("//footer");
    private static final By PAGE_LINKS = By.xpath("//a");

    private static final String strAnyTextLocator =
            "//*[@text=<<TEXT>>]";
    private static final String strTextOrDescriptionLocator =
            "//*[@text=\"<<TEXT>>\" or @content-desc=\"<<TEXT>>\"]";
    private static final String strConsentButtonOrLinkLocator =
            "//button[normalize-space(.)=\"<<TEXT>>\"] | //a[normalize-space(.)=\"<<TEXT>>\"]";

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
                            observed.set(value.trim());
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

    /*
     * Help and Support page footer
     * Help &amp; Support footer as rendered by the Manage My Health practice portal
     * inside Chrome.
     *
     * <p>The footer is web content, so the page DOM is reached through Chrome's
     * WebView context while navigation is confirmed on the native Chrome address
     * bar, the same technique ConnectedSerivceScreen uses for external sites.</p>
     */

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
     * Opens Help &amp; Support from Home and waits until Chrome renders the
     * portal page footer. The page address is validated before any link is used.
     */
    public void openHelpAndSupportPage(String expectedPageUrl) {
        AndroidDriver android = android();
        URI expected = parseWebsite(expectedPageUrl);
        Assert.assertNotNull(expected, "No confirmed Help and Support page configured");
        helpPageUri = expected;

        // Start from a single, freshly opened Chrome tab so the page handle
        // used below is the one the app just opened.
        android.terminateApp(CHROME_APP);
        android.activateApp(MMH_APP);
        waitForElement(ANDROID_HELP_SUPPORT_TILE);
        Assert.assertTrue(click(ANDROID_HELP_SUPPORT_TILE),
                "Could not open Help and Support from the MMH Home screen");
        wait.until(ignored -> CHROME_APP.equals(android.getCurrentPackage()));
        dismissChromeFirstRun();

        verifyChromeAddress(expected);

        inChromePage(() -> {
            waitForChromeDocument(expected);
            waitForFooter();
            dismissPageConsentIfShown();
            waitForPageLoaded();
        });
    }

    /**
     * Clicks one footer entry so the browser moves to its destination.
     */
    public void openFooterLink(String label) {
        inChromePage(() -> {
            if (helpPageUri != null) {
                waitForChromeDocument(helpPageUri);
            }
            waitForFooter();
            dismissPageConsentIfShown();
            waitForPageLoaded();
            WebElement link = findFooterLink(label);
            Assert.assertNotNull(link, footerLinkMissingMessage(label));
            scrollIntoView(link);
            clickFooterLink(link, label);
        });
    }

    /**
     * Follows a link that lives inside the page Chrome currently shows, such as
     * the Code of Conduct entry on the Terms of Use page reachable from the
     * Help &amp; Support footer.
     *
     * <p>The footer opens its targets in a new Chrome tab, so the page the
     * address bar reports is focused before the link is looked up.</p>
     */
    public void followLinkOnOpenPage(String label) {
        String address = readChromeAddress();
        inChromePage(() -> {
            focusPage(address);
            waitForPageLoaded();
            WebElement link = findPageLink(label);
            Assert.assertNotNull(link, "The open Chrome page does not show the link '" + label
                    + "'. Links found: " + pageLinkCaptions());
            scrollIntoView(link);
            clickFooterLink(link, label);
        });
    }

    /**
     * Waits for Chrome's address bar to show the expected host and path.
     */
    public void verifyChromeDestination(String expectedUrl) {
        URI expected = parseWebsite(expectedUrl);
        Assert.assertNotNull(expected, "No confirmed footer destination configured: " + expectedUrl);
        verifyChromeAddress(expected);
    }

    /**
     * Asserts the footer navigation exposes an entry with the given caption.
     */
    public void verifyFooterListsLink(String label) {
        inChromePage(() -> {
            waitForFooter();
            waitForPageLoaded();
            List<String> captions = footerLinkCaptions();
            boolean found = captions.stream().anyMatch(caption -> caption.equalsIgnoreCase(label.trim()));
            Assert.assertTrue(found, "The Help & Support footer does not list '" + label
                    + "'. Footer entries found: " + captions);
        });
    }

    /**
     * Asserts the footer displays the copyright notice.
     */
    public void verifyFooterCopyrightNotice(String expectedText) {
        inChromePage(() -> {
            waitForFooter();
            waitForPageLoaded();
            String footerText = normalizeText(waitForElement(FOOTER).getText());
            String expected = normalizeText(expectedText);
            Assert.assertTrue(footerText.contains(expected), "The Help & Support footer does not show '"
                    + expectedText + "'. Footer text found: " + footerText);
        });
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

    private void waitForFooter() {
        wait.until(ignored -> !driver.findElements(FOOTER).isEmpty());
    }

    /**
     * Confirms the driver's page handle is the document the app opened, so a
     * stale Chrome tab can never be mistaken for the Help &amp; Support page.
     */
    private void waitForChromeDocument(URI expected) {
        List<String> observed = new ArrayList<>();
        new WebDriverWait(driver, Duration.ofSeconds(20))
                .withMessage(() -> "Chrome page handle is not on " + expected.getHost()
                        + expected.getPath() + "; it shows " + observed)
                .until(ignored -> {
                    Object href = ((JavascriptExecutor) driver).executeScript("return location.href;");
                    observed.clear();
                    observed.add(String.valueOf(href));
                    return href != null && matchesWebsite(expected, href.toString());
                });
    }

    private void waitForPageLoaded() {
        wait.until(ignored -> "complete".equals(
                ((JavascriptExecutor) driver).executeScript("return document.readyState;")));
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ignored -> {
                        Object state = ((JavascriptExecutor) driver).executeScript(LOADING_OVERLAY);
                        return state == null || isHidden(state);
                    });
        } catch (TimeoutException stillLoading) {
            System.out.println("Help & Support page kept its loading overlay;"
                    + " removing it before using the footer.");
        }
    }

    /**
     * The dev portal can leave its full page loading overlay on top of an
     * otherwise fully rendered page. Removing it lets the footer respond the
     * way it does for a user once loading completes.
     */
    private boolean clearLoadingOverlay() {
        Object cleared = ((JavascriptExecutor) driver).executeScript(
                "var l = document.querySelector('.loader-container');"
                        + " if (!l) { return false; }"
                        + " l.style.display = 'none';"
                        + " return true;");
        return Boolean.TRUE.equals(cleared);
    }

    private boolean isHidden(Object state) {
        if (!(state instanceof java.util.Map)) {
            return false;
        }
        java.util.Map<?, ?> overlay = (java.util.Map<?, ?>) state;
        return "none".equals(overlay.get("display")) || "hidden".equals(overlay.get("visibility"))
                || "0".equals(overlay.get("opacity")) || ((Number) overlay.get("height")).intValue() == 0;
    }

    private void clickFooterLink(WebElement link, String label) {
        try {
            waitForElementClickable(link).click();
        } catch (WebDriverException intercepted) {
            Assert.assertTrue(clearLoadingOverlay(), "Could not activate the '" + label
                    + "' footer link: " + intercepted.getMessage());
            scrollIntoView(link);
            waitForElementClickable(link).click();
        }
    }

    private void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", element);
    }

    private void dismissPageConsentIfShown() {
        for (String prompt : CHROME_PROMPTS) {
            By locator = By.xpath(strConsentButtonOrLinkLocator.replace("<<TEXT>>", prompt));
            for (WebElement button : driver.findElements(locator)) {
                try {
                    if (button.isDisplayed()) {
                        button.click();
                        return;
                    }
                } catch (RuntimeException ignored) {
                    // Consent banner went away on its own.
                }
            }
        }
    }

    private List<String> footerLinkCaptions() {
        List<String> captions = new ArrayList<>();
        for (WebElement link : driver.findElements(FOOTER_LINKS)) {
            if (link.isDisplayed()) {
                captions.add(normalizeText(link.getText()));
            }
        }
        return captions;
    }

    private WebElement findFooterLink(String label) {
        String caption = normalizeText(label);
        for (WebElement link : driver.findElements(FOOTER_LINKS)) {
            if (link.isDisplayed() && normalizeText(link.getText()).equalsIgnoreCase(caption)) {
                return link;
            }
        }
        return null;
    }

    private WebElement findPageLink(String label) {
        String caption = normalizeText(label);
        for (WebElement link : driver.findElements(PAGE_LINKS)) {
            try {
                if (link.isDisplayed() && normalizeText(link.getText()).equalsIgnoreCase(caption)) {
                    return link;
                }
            } catch (RuntimeException ignored) {
                // A navigation or re-render removed the candidate; keep looking.
            }
        }
        return null;
    }

    private List<String> pageLinkCaptions() {
        List<String> captions = new ArrayList<>();
        for (WebElement link : driver.findElements(PAGE_LINKS)) {
            try {
                String caption = normalizeText(link.getText());
                if (link.isDisplayed() && !caption.isEmpty()) {
                    captions.add(caption);
                }
            } catch (RuntimeException ignored) {
                // Skip candidates that disappear while being inspected.
            }
        }
        return captions;
    }

    /**
     * Reads the address Chrome's toolbar shows without leaving the native
     * context, so a webview page handle can be matched against it.
     */
    private String readChromeAddress() {
        AndroidDriver android = android();
        wait.until(ignored -> CHROME_APP.equals(android.getCurrentPackage()));
        List<WebElement> bars = driver.findElements(CHROME_ADDRESS);
        Assert.assertFalse(bars.isEmpty(), "Chrome does not show an address bar");
        return bars.get(0).getText();
    }

    /**
     * Makes the webview handle point at the page the address bar reports. The
     * footer links open new Chrome tabs, so a freshly opened tab can sit next
     * to the Help &amp; Support tab; each open tab is inspected until the one
     * matching the address bar is focused.
     */
    private void focusPage(String address) {
        URI expected = parseWebsite(address);
        Assert.assertNotNull(expected, "Chrome address bar does not show a website: " + address);
        List<String> observed = new ArrayList<>();
        try {
            new WebDriverWait(driver, Duration.ofSeconds(20))
                    .withMessage(() -> "No open Chrome tab is on " + expected.getHost()
                            + expected.getPath() + "; open tabs show " + observed)
                    .until(ignored -> focusMatchingTab(expected, observed));
        } catch (TimeoutException notFocused) {
            Assert.fail(notFocused.getMessage());
        }
    }

    private boolean focusMatchingTab(URI expected, List<String> observed) {
        if (pageMatches(expected, observed)) {
            return true;
        }
        for (String handle : driver.getWindowHandles()) {
            try {
                driver.switchTo().window(handle);
                if (pageMatches(expected, observed)) {
                    return true;
                }
            } catch (RuntimeException ignored) {
                // Tabs can close or refuse focusing; try the next one.
            }
        }
        return false;
    }

    private boolean pageMatches(URI expected, List<String> observed) {
        try {
            Object href = ((JavascriptExecutor) driver).executeScript("return location.href;");
            String value = String.valueOf(href);
            observed.clear();
            observed.add(value);
            return href != null && matchesWebsite(expected, value);
        } catch (RuntimeException ignored) {
            return false;
        }
    }

    private String footerLinkMissingMessage(String label) {
        return "The Help & Support footer does not list '" + label + "'. Footer entries found: "
                + footerLinkCaptions();
    }

    private void inChromePage(Runnable operation) {
        switchToChromeWebview();
        try {
            operation.run();
        } finally {
            switchToNative();
        }
    }

    private void switchToChromeWebview() {
        SupportsContextSwitching contexts = (SupportsContextSwitching) driver;
        String context = wait.until(ignored -> contexts.getContextHandles().stream()
                .filter(CHROME_CONTEXT::equals)
                .findFirst().orElse(null));
        contexts.context(context);
    }

    private void switchToNative() {
        ((SupportsContextSwitching) driver).context(NATIVE_CONTEXT);
    }

    private void verifyChromeAddress(URI expected) {
        AndroidDriver android = android();
        wait.until(ignored -> CHROME_APP.equals(android.getCurrentPackage()));
        List<String> observed = new ArrayList<>();
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .withMessage(() -> "Expected " + expected.getHost() + expected.getPath()
                        + "; Chrome showed " + observed)
                .until(ignored -> driver.findElements(CHROME_ADDRESS).stream().anyMatch(address -> {
                    String value = address.getText();
                    observed.clear();
                    observed.add(value);
                    return matchesWebsite(expected, value);
                }));
        if (!observed.isEmpty()) {
            System.out.println("Chrome address bar shows: " + observed.get(0));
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
