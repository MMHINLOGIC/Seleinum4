package Happy_Path_Patient_Mobile_App.screens;

import cap.common.BaseScreen;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.net.URI;
import java.time.Duration;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Help and Support on the patient mobile app.
 *
 * <p>The Home tile opens the patient portal page in Chrome, so every destination
 * is verified from Chrome's address bar exactly like the Connected Services
 * browser checks. Chrome does not expose the rendered portal page to uiautomator
 * on the remote emulator (only {@code com.android.chrome:id/url_bar} is part of
 * the native tree and the {@code WEBVIEW_chrome} context switch is rejected), so
 * the FAQ entry is reached through the accessibility nodes Chrome publishes for
 * the menu rows when it has them, and media playback controls cannot be asserted
 * programmatically. Those limits are recorded in the scenario, never faked.</p>
 */
public class HelpSupportScreen extends BaseScreen {
    private static final String MMH_APP = "managemyhealth.co.nz";
    private static final String CHROME_APP = "com.android.chrome";
    // Chrome's Android package declares this address-bar resource.
    private static final By CHROME_ADDRESS = By.id(CHROME_APP + ":id/url_bar");
    private static final By HELP_AND_SUPPORT_TILE = AppiumBy.androidUIAutomator(
            "new UiSelector().className(\"android.widget.TextView\").text(\"Help and Support\")");
    // Chrome shows first-run prompts on a freshly booted emulator. They are only
    // dismissed when displayed, so a device that already completed onboarding is
    // not affected.
    private static final List<String> CHROME_FIRST_RUN_PROMPTS = List.of(
            "Use without an account", "No thanks", "Accept all", "Got it", "Not now", "Stay signed out");

    public HelpSupportScreen(WebDriver driver) {
        super(driver);
    }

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
        return By.xpath("//*[@text=" + xpathText(text) + "]");
    }

    private static String xpathText(String text) {
        if (!text.contains("'")) {
            return "'" + text + "'";
        }
        Assert.assertFalse(text.contains("\""), "Use a label without mixed quote characters");
        return "\"" + text + "\"";
    }

    private static boolean matchesWebsite(URI expected, String address) {
        URI actual = parseWebsite(address);
        if (actual == null || !normalizedHost(expected).equals(normalizedHost(actual))) {
            return false;
        }
        String expectedPath = expected.getPath().replaceFirst("/$", "");
        String actualPath = actual.getPath().replaceFirst("/$", "");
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
}
