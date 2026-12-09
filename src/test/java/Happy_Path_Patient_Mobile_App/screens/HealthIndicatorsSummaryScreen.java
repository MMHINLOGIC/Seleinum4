package Happy_Path_Patient_Mobile_App.screens;

import cap.common.BaseScreen;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * Health Indicators as rendered inside the Manage My Health Android app.
 *
 * <p>The app groups indicators by category (Physical Health, Mental health and
 * addictions, Heart health, Breathing). Each category lists indicator cards
 * with their latest value and measured date; opening a card shows the indicator
 * summary with a chart, 30 Days / 90 Days / 1 Year period filters, Entries and
 * About tabs, an Entry Type filter and a line/bar chart toggle.</p>
 *
 * <p>The checklist's "All / Active / Inactive" tabs do not exist in this build,
 * so the real controls above are verified instead. The chart is drawn on a
 * canvas and is not exposed to uiautomator; it is verified from the rendered
 * pixels in the chart region together with the accessible entry cards. This
 * case is read-only: no indicator data is added or modified.</p>
 */
public class HealthIndicatorsSummaryScreen extends BaseScreen {

    private static final String MMH_APP = "managemyhealth.co.nz";
    private static final String ENTRIES_TAB = "Entries";
    private static final String ABOUT_TAB = "About";
    private static final String ENTRY_TYPE = "Entry Type";

    private static final By ANDROID_HEALTH_INDICATORS_TILE =
            AppiumBy.androidUIAutomator("new UiSelector().text(\"Health Indicators\")");
    private static final By ENTRY_TYPE_BUTTON =
            By.xpath("//*[@clickable='true' and contains(@text,'" + ENTRY_TYPE + "')]");

    // Measured dates inside the summary entry cards, e.g. "18 Aug 2026 11:57 PM",
    // and the shorter date shown on the category cards, e.g. "18 Aug 2026".
    private static final Pattern ENTRY_DATE =
            Pattern.compile("\\d{1,2} [A-Z][a-z]{2} \\d{4} \\d{1,2}:\\d{2} [AP]M");
    private static final Pattern CARD_DATE =
            Pattern.compile("\\d{1,2} [A-Z][a-z]{2} \\d{4}");

    // The chart card sits between the title and the period pills. The crop
    // excludes the pills and the tabs so only rendered chart pixels count.
    private static final int CHART_LEFT = 40;
    private static final int CHART_TOP = 300;
    private static final int CHART_RIGHT = 1040;
    private static final int CHART_BOTTOM = 1000;

    // The series is drawn in the app's teal green (96, 210, 167). The screen is
    // sampled every other pixel, so a line chart yields roughly 3000 samples.
    private static final int MIN_SERIES_PIXELS = 1500;

    public HealthIndicatorsSummaryScreen(WebDriver driver) {
        super(driver);
    }

    /**
     * Brings the signed-in app to the foreground and returns to the Home
     * screen. The app remembers its last screen, so a bounded back-navigation
     * is used instead of assuming Home is already showing.
     */
    public void verifySignedInHome() {
        AndroidDriver android = android();
        android.activateApp(MMH_APP);
        if (waitForElementWithin(ANDROID_HEALTH_INDICATORS_TILE, 10) != null) {
            return;
        }
        if (waitForElementWithin(By.xpath("//android.widget.Button[@text='SIGN IN']"), 1) != null) {
            Assert.fail("The MMH app is signed out; run the @LOGIN scenario before HP-HI-01.01");
        }
        for (int attempt = 0; attempt < 8; attempt++) {
            try {
                driver.navigate().back();
            } catch (RuntimeException ignored) {
                // The app may be mid-transition; re-activate before retrying.
            }
            if (!MMH_APP.equals(android.getCurrentPackage())) {
                android.activateApp(MMH_APP);
            }
            if (waitForElementWithin(ANDROID_HEALTH_INDICATORS_TILE, 2) != null) {
                return;
            }
        }
        Assert.fail("Could not return to the signed-in MMH Home screen");
    }

    private WebElement waitForElementWithin(By locator, int seconds) {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(seconds))
                    .until(ignored -> driver.findElements(locator).stream()
                            .filter(element -> isDisplayed(element))
                            .findFirst().orElse(null));
        } catch (TimeoutException notFound) {
            return null;
        }
    }

    /**
     * Opens Health Indicators from Home and waits until the category list is
     * rendered.
     */
    public void openHealthIndicators(List<String> expectedCategories) {
        Assert.assertFalse(expectedCategories.isEmpty(), "No Health Indicators categories configured");
        Assert.assertTrue(click(ANDROID_HEALTH_INDICATORS_TILE),
                "Could not open Health Indicators from the MMH Home screen");
        Assert.assertNotNull(waitForTextContaining("health indicator"),
                "The Health Indicators page header did not open");
        Assert.assertNotNull(waitForTextContaining(expectedCategories.get(0)),
                "Health Indicators did not open; '" + expectedCategories.get(0) + "' is not shown. Visible: "
                        + visibleTexts());
    }

    /**
     * Asserts the category list shows every configured category. The rows can
     * carry a trailing badge/count in the WebView accessibility text, so the
     * match is a normalised contains rather than an exact @text compare.
     */
    public void verifyCategories(List<String> expectedCategories) {
        for (String category : expectedCategories) {
            Assert.assertNotNull(waitForTextContaining(category),
                    "The Health Indicators screen does not list the category '" + category
                            + "'. Visible: " + visibleTexts());
        }
        System.out.println("Health Indicators categories verified: " + expectedCategories);
    }

    /**
     * Opens one category, checks its indicator cards carry a value and measured
     * date, then opens the named indicator summary.
     */
    public void openCategorySummary(String category, String indicator) {
        tapTextContaining(category);
        WebElement card = waitForText(indicator);
        if (card == null) {
            card = waitForTextContaining(indicator);
        }
        Assert.assertNotNull(card, "The '" + category + "' category does not list '" + indicator
                + "'. Visible: " + visibleTexts());
        List<String> cardDates = cardDates();
        Assert.assertFalse(cardDates.isEmpty(),
                "The '" + category + "' indicator cards do not show measured dates");

        WebElement cardTitle = waitForText(indicator);
        tap(cardTitle != null ? cardTitle : card);
        waitForText(indicator);
        Assert.assertNotNull(waitForText(ENTRIES_TAB),
                "The '" + indicator + "' summary does not show the Entries tab");
        Assert.assertNotNull(waitForText(ABOUT_TAB),
                "The '" + indicator + "' summary does not show the About tab");
        Assert.assertNotNull(waitForTextContaining("Measured Date"),
                "The '" + indicator + "' summary does not show its entry cards");
        Assert.assertNotNull(waitForTextContaining(ENTRY_TYPE),
                "The '" + indicator + "' summary does not show the Entry Type filter");
        System.out.println("Opened '" + indicator + "' summary; category cards showed "
                + cardDates.size() + " measured date(s)");
    }

    /**
     * Stage-15 graph checks are excluded per user decision f187 (period chart
     * rendering and the line/bar chart toggle are out of scope), so the
     * summary verification covers the Entry Type filter only, with the same
     * assertions {@code verifySummaryFilters} applied to it.
     */
    public void verifySummaryEntryFilter(String filteredEntryType) {
        verifyEntryTypeFilter(filteredEntryType);
    }

    /**
     * Verifies the summary's real filters and chart: the configured period
     * filters redraw the chart, the Entry Type dialog moves the filter off
     * "All", and the line/bar toggle redraws the chart with the other type.
     */
    public void verifySummaryFilters(List<String> periods, String filteredEntryType) {
        Assert.assertTrue(periods.size() >= 2,
                "At least two period filters are required to compare: " + periods);

        ChartSnapshot initial = settledChart();
        Assert.assertTrue(renderSeriesPixels(initial.image) > MIN_SERIES_PIXELS,
                "The summary chart region does not contain a rendered series");

        long shortSignature = applyPeriod(periods.get(0), initial.signature);
        Set<String> shortDates = new HashSet<>(entryDates());

        long longSignature = applyPeriod(periods.get(periods.size() - 1), shortSignature);
        Assert.assertNotEquals(longSignature, shortSignature,
                "The '" + periods.get(periods.size() - 1) + "' period did not change the chart");
        Set<String> longDates = new HashSet<>(entryDates());
        Assert.assertTrue(!shortDates.equals(longDates) || longSignature != shortSignature,
                "The period filters did not change the chart or the entry cards");
        Assert.assertFalse(longDates.isEmpty(),
                "The '" + periods.get(periods.size() - 1) + "' period shows no entry cards");
        System.out.println("Period filters: " + periods.get(0) + " entries=" + shortDates
                + "; " + periods.get(periods.size() - 1) + " entries=" + longDates);

        verifyChartTypeToggle();

        verifyEntryTypeFilter(filteredEntryType);
    }

    /**
     * Taps the chart-type toggle and asserts the chart is redrawn with a
     * different series mass or a different toggle icon.
     */
    private void verifyChartTypeToggle() {
        WebElement toggle = chartToggle();
        Assert.assertNotNull(toggle, "The summary does not show a chart-type toggle next to the period filters");
        String beforeIcon = safeText(toggle);
        ChartSnapshot before = settledChart();
        int linePixels = renderSeriesPixels(before.image);

        tap(toggle);
        ChartSnapshot after = settledChart();
        if (after.signature == before.signature) {
            toggle = chartToggle();
            Assert.assertNotNull(toggle, "The chart-type toggle disappeared after the first tap");
            tapCenter(toggle);
            after = settledChart();
        }
        Assert.assertNotEquals(after.signature, before.signature,
                "Switching the chart type did not redraw the chart");

        int barPixels = renderSeriesPixels(after.image);
        String afterIcon = safeText(chartToggle());
        Assert.assertTrue(barPixels > MIN_SERIES_PIXELS,
                "The chart region lost its series after switching chart type");
        Assert.assertTrue(!beforeIcon.equals(afterIcon)
                        || Math.abs(barPixels - linePixels) > Math.max(200, linePixels / 10),
                "The line/bar chart toggle changed neither its icon nor the chart pixels"
                        + " (line=" + linePixels + ", after=" + barPixels + ")");
        System.out.println("Chart toggle: icon='" + beforeIcon + "' seriesPixels=" + linePixels
                + " -> icon='" + afterIcon + "' seriesPixels=" + barPixels);
    }

    /**
     * Opens the Entry Type dialog, picks the configured entry source and
     * asserts the selection is shown on the filter row.
     */
    private void verifyEntryTypeFilter(String filteredEntryType) {
        List<WebElement> filters = driver.findElements(ENTRY_TYPE_BUTTON);
        Assert.assertFalse(filters.isEmpty(), "The summary does not show an Entry Type filter");
        WebElement filter = filters.get(filters.size() - 1);
        String before = safeText(filter);
        tap(filter);

        Assert.assertNotNull(waitForText("All"),
                "The Entry Type dialog does not offer 'All'");
        Assert.assertNotNull(waitForText("My Entries"),
                "The Entry Type dialog does not offer 'My Entries'");
        WebElement option = waitForText(filteredEntryType);
        Assert.assertNotNull(option, "The Entry Type dialog does not offer '" + filteredEntryType
                + "'. Options visible: " + visibleTexts());
        tap(option);

        WebElement confirm = waitForText("OK");
        Assert.assertNotNull(confirm, "The Entry Type dialog does not show OK");
        tap(confirm);

        WebElement selected;
        try {
            selected = wait.until(ignored -> driver.findElements(ENTRY_TYPE_BUTTON).stream()
                    .filter(element -> safeText(element).toLowerCase(Locale.ROOT)
                            .contains(filteredEntryType.toLowerCase(Locale.ROOT)))
                    .findFirst().orElse(null));
        } catch (TimeoutException notSelected) {
            selected = null;
        }
        Assert.assertNotNull(selected, "The Entry Type filter did not move from '" + before
                + "' to '" + filteredEntryType + "'");
        System.out.println("Entry Type filter: '" + before + "' -> '" + safeText(selected) + "'");
    }

    /**
     * Applies one period filter and waits for the chart to redraw.
     */
    private long applyPeriod(String period, long previousSignature) {
        WebElement filter = waitForText(period);
        Assert.assertNotNull(filter, "The summary does not show the period filter '" + period + "'");
        tap(filter);
        ChartSnapshot snapshot = settledChart();
        if (snapshot.signature == previousSignature) {
            filter = waitForText(period);
            Assert.assertNotNull(filter, "The period filter '" + period + "' disappeared");
            tapCenter(filter);
            snapshot = settledChart();
        }
        Assert.assertNotEquals(snapshot.signature, previousSignature,
                "The '" + period + "' filter did not change the chart");
        return snapshot.signature;
    }

    /**
     * Locates the chart-type pill by its position above the period filters,
     * without depending on the icon glyph that swaps with the chart type.
     */
    private WebElement chartToggle() {
        for (WebElement image : driver.findElements(By.xpath("//android.widget.Image"))) {
            try {
                Rectangle rect = image.getRect();
                if (rect.getY() >= 990 && rect.getY() <= 1120
                        && rect.getX() >= 40 && rect.getX() <= 240) {
                    return image;
                }
            } catch (RuntimeException ignored) {
                // Element disappeared while being inspected; keep scanning.
            }
        }
        return null;
    }

    private void tapText(String text) {
        WebElement element = waitForText(text);
        Assert.assertNotNull(element, "Could not find '" + text + "' on the summary screen");
        tap(element);
    }

    private void tapTextContaining(String fragment) {
        WebElement element = waitForTextContaining(fragment);
        Assert.assertNotNull(element, "Could not find text containing '" + fragment
                + "'. Visible: " + visibleTexts());
        tap(element);
    }

    /**
     * Finds the first visible element whose accessibility text contains the
     * fragment, ignoring case and whitespace differences.
     */
    private WebElement waitForTextContaining(String fragment) {
        String needle = normalize(fragment);
        String lowered = "translate(@text,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')";
        String loweredDesc =
                "translate(@content-desc,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')";
        By locator = By.xpath("//*[contains(" + lowered + ", " + xpathLiteral(needle) + ")"
                + " or contains(" + loweredDesc + ", " + xpathLiteral(needle) + ")]");
        try {
            return wait.until(ignored -> driver.findElements(locator).stream()
                    .filter(element -> isDisplayed(element))
                    .filter(element -> normalize(safeText(element)).contains(needle))
                    .findFirst().orElse(null));
        } catch (TimeoutException notFound) {
            return null;
        }
    }

    private static String normalize(String value) {
        return value == null ? "" : value.replaceAll("\\s+", " ").trim().toLowerCase(Locale.ROOT);
    }

    private void tap(WebElement element) {
        try {
            element.click();
        } catch (RuntimeException notInteractable) {
            tapCenter(element);
        }
    }

    private void tapCenter(WebElement element) {
        Rectangle rect = element.getRect();
        tapByCoordinates(rect.getX() + rect.getWidth() / 2, rect.getY() + rect.getHeight() / 2);
    }

    private WebElement waitForText(String text) {
        By locator = By.xpath("//*[@text=" + xpathLiteral(text) + " or @content-desc="
                + xpathLiteral(text) + "]");
        try {
            return wait.until(ignored -> driver.findElements(locator).stream()
                    .filter(element -> isDisplayed(element)).findFirst().orElse(null));
        } catch (TimeoutException notFound) {
            return null;
        }
    }

    private List<String> visibleTexts() {
        Set<String> texts = new LinkedHashSet<>();
        for (WebElement element : driver.findElements(By.xpath("//*[@text!='']"))) {
            try {
                if (element.isDisplayed()) {
                    texts.add(safeText(element));
                }
            } catch (RuntimeException ignored) {
                // Skip elements that disappear while being inspected.
            }
        }
        return new ArrayList<>(texts);
    }

    /**
     * Collects measured dates from the accessible entry cards.
     */
    private List<String> entryDates() {
        Set<String> dates = new LinkedHashSet<>();
        for (WebElement element : driver.findElements(By.xpath("//*[@text!='']"))) {
            String value = safeText(element).trim();
            if (ENTRY_DATE.matcher(value).matches() && isDisplayed(element)) {
                dates.add(value);
            }
        }
        return new ArrayList<>(dates);
    }

    /**
     * Collects the short measured dates from the category indicator cards.
     */
    private List<String> cardDates() {
        Set<String> dates = new LinkedHashSet<>();
        for (WebElement element : driver.findElements(By.xpath("//*[@text!='']"))) {
            String value = safeText(element).trim();
            if (CARD_DATE.matcher(value).matches() && isDisplayed(element)) {
                dates.add(value);
            }
        }
        return new ArrayList<>(dates);
    }

    private static boolean isDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (RuntimeException ignored) {
            return false;
        }
    }

    /**
     * Captures the chart twice, two seconds apart, and returns the frame once
     * two consecutive captures agree. Slow, spaced screenshots are used because
     * the remote Appium host can drop rapid screenshot commands while the
     * chart is redrawing.
     */
    private ChartSnapshot settledChart() {
        BufferedImage previous = null;
        long previousSignature = 0;
        for (int attempt = 0; attempt < 4; attempt++) {
            pause(2);
            BufferedImage image = currentScreenshot();
            long signature = chartSignature(image);
            if (previous != null && signature == previousSignature) {
                return new ChartSnapshot(image, signature);
            }
            previous = image;
            previousSignature = signature;
        }
        return new ChartSnapshot(previous, previousSignature);
    }

    /**
     * A fixed pause that does not touch the device, so the next screenshot is
     * taken after the chart animation has finished.
     */
    private void pause(int seconds) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(seconds)).until(ignored -> false);
        } catch (TimeoutException expected) {
            // The timeout is the pause.
        }
    }

    private long chartSignature(BufferedImage image) {
        long hash = 1125899906842597L;
        int bottom = Math.min(CHART_BOTTOM, image.getHeight());
        int right = Math.min(CHART_RIGHT, image.getWidth());
        for (int y = CHART_TOP; y < bottom; y += 2) {
            for (int x = CHART_LEFT; x < right; x += 2) {
                hash = 31 * hash + image.getRGB(x, y);
            }
        }
        return hash;
    }

    private static final class ChartSnapshot {
        private final BufferedImage image;
        private final long signature;

        private ChartSnapshot(BufferedImage image, long signature) {
            this.image = image;
            this.signature = signature;
        }
    }

    private int renderSeriesPixels(BufferedImage image) {
        int count = 0;
        int bottom = Math.min(CHART_BOTTOM, image.getHeight());
        int right = Math.min(CHART_RIGHT, image.getWidth());
        for (int y = CHART_TOP; y < bottom; y += 2) {
            for (int x = CHART_LEFT; x < right; x += 2) {
                int rgb = image.getRGB(x, y);
                int red = (rgb >> 16) & 0xFF;
                int green = (rgb >> 8) & 0xFF;
                int blue = rgb & 0xFF;
                if (green > 170 && red < 160 && blue > 110 && blue < 215 && green - red > 50) {
                    count++;
                }
            }
        }
        return count;
    }

    private BufferedImage currentScreenshot() {
        RuntimeException last = null;
        for (int attempt = 0; attempt < 3; attempt++) {
            try {
                byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                BufferedImage image = ImageIO.read(new ByteArrayInputStream(png));
                if (image != null) {
                    return image;
                }
                last = new IllegalStateException("The device screenshot was empty");
            } catch (IOException | RuntimeException failure) {
                last = new IllegalStateException("Screenshot attempt failed", failure);
            }
            waitForSecond(1);
        }
        try {
            return shellScreenshot();
        } catch (IOException | RuntimeException fallbackFailure) {
            throw new IllegalStateException("Could not capture the device screenshot after 3 attempts",
                    fallbackFailure);
        }
    }

    /**
     * Fallback capture through the device's own screencap, for runs where the
     * Appium screenshot proxy drops the connection mid-redraw.
     */
    private BufferedImage shellScreenshot() throws IOException {
        java.util.Map<String, Object> command = new java.util.HashMap<>();
        command.put("command", "screencap");
        command.put("args", java.util.Arrays.asList("-p", "/sdcard/qa-hi-screen.png"));
        android().executeScript("mobile: shell", command);
        byte[] png = android().pullFile("/sdcard/qa-hi-screen.png");
        BufferedImage image = ImageIO.read(new ByteArrayInputStream(png));
        Assert.assertNotNull(image, "Could not read the shell screenshot");
        return image;
    }

    private static String safeText(WebElement element) {
        try {
            String text = element.getText();
            return text == null ? "" : text.trim();
        } catch (RuntimeException ignored) {
            return "";
        }
    }

    private static String xpathLiteral(String value) {
        if (!value.contains("'")) {
            return "'" + value + "'";
        }
        if (!value.contains("\"")) {
            return "\"" + value + "\"";
        }
        return "concat('" + value.replace("'", "',\"'\",'") + "')";
    }

    private AndroidDriver android() {
        Assert.assertTrue(driver instanceof AndroidDriver,
                "The Health Indicators scenarios run on the Android emulator");
        return (AndroidDriver) driver;
    }
}
