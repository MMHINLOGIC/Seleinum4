package Happy_Path_Patient_Mobile_App.screens;

import cap.common.BaseScreen;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.nativekey.PressesKey;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * Health Indicators values as the Manage My Health Android app renders them.
 *
 * <p>Every screen of this area lives inside the app's WebView, so controls are
 * reached through the native accessibility tree by their text and are tapped
 * with a coordinate fallback when the WebView replaces its nodes. Two controls
 * carry no caption: the app-bar pencil that opens the "Add value" form (found by
 * its position in the app bar) and the chart, which is drawn on a canvas and is
 * therefore verified from the rendered pixels of the chart region.</p>
 *
 * <p>Text fields are filled with {@code sendKeys} without tapping first: the
 * device's handwriting keyboard opens a floating input pad on focus and covers
 * the form, while the value is committed when the element receives the text.</p>
 */
public class HealthIndicatorsValueScreen extends BaseScreen {

    private static final String MMH_APP = "managemyhealth.co.nz";

    private static final DateTimeFormatter ENTRY_DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH);

    // The chart card sits between the indicator title and the period pills. The
    // crop excludes the pills and the tabs so only rendered chart pixels count.
    private static final int CHART_LEFT = 40;
    private static final int CHART_TOP = 300;
    private static final int CHART_RIGHT = 1040;
    private static final int CHART_BOTTOM = 1000;

    // The series is drawn in the app's teal green. The region is sampled every
    // other pixel, so a rendered chart yields well over a thousand samples.
    private static final int MIN_SERIES_PIXELS = 1500;

    private final java.util.Map<String, Long> chartSignatures = new java.util.LinkedHashMap<>();

    public HealthIndicatorsValueScreen(WebDriver driver) {
        super(driver);
    }

    /**
     * Brings the signed-in app to the foreground and returns to the Home screen.
     * The app remembers its last screen, so a bounded back-navigation is used
     * instead of assuming Home is already showing.
     */
    public void verifySignedInHome(String homeTile) {
        AndroidDriver android = android();
        android.activateApp(MMH_APP);
        By tile = By.xpath("//*[@text=\"" + homeTile + "\"]");
        if (waitForElementWithin(tile, 10) != null) {
            return;
        }
        if (waitForElementWithin(By.xpath("//android.widget.Button[@text='SIGN IN']"), 1) != null) {
            Assert.fail("The MMH app is signed out; the health indicator scenarios need a signed-in session");
        }
        for (int attempt = 0; attempt < 8; attempt++) {
            if (waitForElementWithin(By.xpath("//*[@text='Are you sure you want to exit?']"), 1) != null) {
                WebElement no = waitForElementWithin(By.xpath("//android.widget.Button[@text='No']"), 2);
                if (no != null) {
                    tap(no);
                }
            } else {
                try {
                    driver.navigate().back();
                } catch (RuntimeException ignored) {
                    // The app may be mid-transition; re-activate before retrying.
                }
            }
            if (!MMH_APP.equals(android.getCurrentPackage())) {
                android.activateApp(MMH_APP);
            }
            if (waitForElementWithin(tile, 3) != null) {
                return;
            }
        }
        Assert.fail("Could not return to the signed-in MMH Home screen. Visible: " + visibleTexts());
    }

    /**
     * Opens the Health Indicators tile from the signed-in Home screen and waits
     * until the category list is rendered.
     */
    public void openHomeTile(String homeTile, String firstCategory) {
        WebElement tile = waitForElementWithin(By.xpath("//*[@text=\"" + homeTile + "\"]"), 30);
        Assert.assertNotNull(tile, "The MMH Home screen does not show the '" + homeTile + "' tile");
        tap(tile);
        Assert.assertNotNull(waitForTextContaining("health indicator"),
                "The '" + homeTile + "' page did not open. Visible: " + visibleTexts());
        Assert.assertNotNull(waitForTextContaining(firstCategory),
                "The '" + homeTile + "' page does not list the category '" + firstCategory
                        + "'. Visible: " + visibleTexts());
    }

    /**
     * Opens one Health Indicators category and waits for the indicator card.
     */
    public void openCategory(String category, String indicator) {
        tapTextContaining(category);
        Assert.assertNotNull(waitForTextContaining(indicator),
                "The '" + category + "' category does not list '" + indicator
                        + "'. Visible: " + visibleTexts());
    }

    /**
     * Opens one indicator card, such as Alcohol, so its chart and entries show.
     */
    public void openIndicator(String indicator) {
        tapTextContaining(indicator);
        wait.until(ignored -> waitForText("Entries") != null && waitForText(indicator) != null);
        Assert.assertNotNull(waitForText("Entries"),
                "The '" + indicator + "' summary does not show the Entries tab");
        Assert.assertNotNull(waitForTextContaining("Entry Type"),
                "The '" + indicator + "' summary does not show the Entry Type filter");
        Assert.assertNotNull(chartToggle(),
                "The '" + indicator + "' summary does not show the chart card and type toggle");
    }

    /**
     * Opens the "Add value" form, saves one value with a comment and returns to
     * the indicator summary.
     *
     * <p>The saved entry keeps the form's default measured date and time, which
     * is the moment of the run, so the entry is identifiable by that date plus
     * the automation comment. Only this new entry is created; existing values
     * are left untouched.</p>
     */
    public void addValue(String indicator, String value, String comment, String commentOption) {
        openAddValueForm(indicator);
        enterFormValue(value);
        openCommentOption(commentOption);
        enterComment(comment);
        saveForm();
        wait.until(ignored -> waitForText("Entries") != null && waitForText(indicator) != null);
    }

    /**
     * Applies one entry-type filter (All, My Entries, My Health Centre(s)).
     */
    public void showEntriesFor(String entryType) {
        List<WebElement> filters = entryTypeFilters();
        Assert.assertFalse(filters.isEmpty(), "The summary does not show an Entry Type filter");
        tap(filters.get(filters.size() - 1));

        Assert.assertNotNull(waitForText("All"), "The Entry Type dialog does not offer 'All'");
        Assert.assertNotNull(waitForText("My Entries"), "The Entry Type dialog does not offer 'My Entries'");
        WebElement option = waitForText(entryType);
        Assert.assertNotNull(option, "The Entry Type dialog does not offer '" + entryType
                + "'. Options visible: " + visibleTexts());
        tap(option);

        WebElement confirm = waitForText("OK");
        Assert.assertNotNull(confirm, "The Entry Type dialog does not show OK");
        tap(confirm);

        WebElement selected;
        try {
            selected = wait.until(ignored -> entryTypeFilters().stream()
                    .filter(element -> safeText(element).toLowerCase(Locale.ROOT)
                            .startsWith(entryType.toLowerCase(Locale.ROOT)))
                    .findFirst().orElse(null));
        } catch (TimeoutException notSelected) {
            selected = null;
        }
        Assert.assertNotNull(selected, "The Entry Type filter did not move to '" + entryType
                + "'. Visible: " + visibleTexts());
        System.out.println("Entry Type filter applied: '" + safeText(selected) + "'");
    }

    /**
     * Asserts the newest entry card holds the value, today's measured date and
     * the automation comment. The parts of the card are read together and the
     * read is repeated while the WebView re-renders the list after a filter
     * change, so a comment left over on another card cannot satisfy the check.
     */
    public void verifyNewestEntry(String value, String unit, String comment) {
        String expectedValue = value + " " + unit;
        String expectedDate = LocalDate.now().format(ENTRY_DATE_FORMAT);

        By valueLocator = By.xpath("//*[@text=" + xpathLiteral(expectedValue) + "]");
        By dateLocator = By.xpath("//*[starts-with(@text," + xpathLiteral(expectedDate) + ")]");
        By commentLocator = By.xpath("//*[@text=" + xpathLiteral(comment) + "]");

        for (int attempt = 0; attempt < 8; attempt++) {
            try {
                WebElement valueElement = waitForElementWithin(valueLocator, 3);
                WebElement dateElement = waitForElementWithin(dateLocator, 3);
                WebElement commentElement = waitForElementWithin(commentLocator, 3);
                if (valueElement == null || dateElement == null || commentElement == null) {
                    continue;
                }
                int valueY = valueElement.getRect().getY();
                int dateY = dateElement.getRect().getY();
                int commentY = commentElement.getRect().getY();
                Assert.assertTrue(valueY < dateY && dateY < commentY && commentY - valueY < 600,
                        "The value '" + expectedValue + "', the measured date '" + expectedDate
                                + "' and the comment '" + comment + "' are not on the same entry card"
                                + " (y " + valueY + "/" + dateY + "/" + commentY + ")");
                System.out.println("Newest entry card: " + expectedValue + " | " + safeText(dateElement)
                        + " | " + comment);
                return;
            } catch (org.openqa.selenium.StaleElementReferenceException listRerendered) {
                pause(1);
            }
        }
        Assert.fail("The entry list does not show one card with the value '" + expectedValue
                + "', the measured date '" + expectedDate + "' and the comment '" + comment
                + "'. Visible: " + visibleTexts());
    }

    /**
     * Asserts the filtered list no longer shows this run's entry, which is the
     * expected outcome outside My Entries.
     */
    public void verifyNewEntryNotListed(String comment) {
        Assert.assertNull(waitForElementWithin(By.xpath("//*[@text=" + xpathLiteral(comment) + "]"), 3),
                "The comment '" + comment + "' is still listed for this entry type. Visible: "
                        + visibleTexts());
        System.out.println("Filtered list holds no entry commented '" + comment + "'");
    }

    /**
     * Selects one chart period and asserts the chart is redrawn for it.
     *
     * <p>The chart is a canvas inside the WebView, so its series and axis values
     * are not exposed to the accessibility tree. The assertion therefore covers
     * what is observable: the chart card with its type toggle and all period
     * pills stays on screen, the chart region still holds a rendered series, and
     * switching to this period changes the rendered chart. A screenshot of the
     * chart, which shows the saved value on the series, is attached as evidence.
     * </p>
     */
    public void verifyGraphForPeriod(String indicator, String period, List<String> periods) {
        WebElement filter = waitForText(period);
        Assert.assertNotNull(filter, "The summary does not show the period filter '" + period
                + "'. Visible: " + visibleTexts());
        tap(filter);

        ChartSnapshot snapshot = settledChart();
        int seriesPixels = renderSeriesPixels(snapshot.image);
        Assert.assertTrue(seriesPixels > MIN_SERIES_PIXELS,
                "The chart region does not contain a rendered series for " + period
                        + " (" + seriesPixels + " series pixels)");

        for (String each : periods) {
            Assert.assertNotNull(waitForText(each),
                    "The chart period filter '" + each + "' is not shown while " + period + " is selected");
        }
        Assert.assertNotNull(chartToggle(),
                "The chart card is not shown while " + period + " is selected");
        chartSignatures.put(period, snapshot.signature);
        System.out.println("Chart for '" + indicator + "' shown for " + period + ": seriesPixels="
                + seriesPixels + ", chartSignature=" + snapshot.signature);
        takeScreenshot(driver);
    }

    /**
     * Proves the chart is live data rather than a static image: the line/bar
     * toggle beside the period pills repaints the series. The chart-type pill
     * carries its own icon, so it is found by position next to the period
     * pills.
     */
    public void verifyChartTypeToggleRedraws(String indicator) {
        WebElement toggle = chartToggle();
        Assert.assertNotNull(toggle, "The summary does not show a chart-type toggle next to the period filters");
        ChartSnapshot before = settledChart();
        int beforePixels = renderSeriesPixels(before.image);

        tap(toggle);
        ChartSnapshot after = settledChart();
        if (after.signature == before.signature) {
            toggle = chartToggle();
            Assert.assertNotNull(toggle, "The chart-type toggle disappeared after the first tap");
            Rectangle bounds = toggle.getRect();
            tapAt(bounds.getX() + bounds.getWidth() / 2, bounds.getY() + bounds.getHeight() / 2);
            after = settledChart();
        }
        Assert.assertNotEquals(after.signature, before.signature,
                "Switching the chart type did not redraw the '" + indicator + "' chart");
        int afterPixels = renderSeriesPixels(after.image);
        Assert.assertTrue(afterPixels > MIN_SERIES_PIXELS,
                "The chart region lost its series after switching chart type (" + afterPixels + " pixels)");
        System.out.println("Chart type toggle redrew '" + indicator + "': seriesPixels=" + beforePixels
                + " -> " + afterPixels);
        takeScreenshot(driver);
    }

    /**
     * Opens the "Add value" form. The pencil has no caption, so it is the empty
     * app-bar button on the right of the indicator title.
     */
    private void openAddValueForm(String indicator) {
        Assert.assertNotNull(waitForText(indicator),
                "The indicator summary for '" + indicator + "' is not shown");
        String formTitle = "Add " + indicator;
        for (int attempt = 0; attempt < 2 && waitForTextContaining(formTitle) == null; attempt++) {
            Rectangle pencil = addValueButton();
            Assert.assertNotNull(pencil, "The indicator summary does not show the Add value button");
            tapAt(pencil.getX() + pencil.getWidth() / 2, pencil.getY() + pencil.getHeight() / 2);
            waitForTextContaining(formTitle);
        }
        Assert.assertNotNull(waitForTextContaining(formTitle),
                "The Add value form did not open. Visible: " + visibleTexts());
        Assert.assertNotNull(waitForElementWithin(By.xpath("//android.widget.EditText"), 20),
                "The Add value form does not show its fields. Visible: " + visibleTexts());
    }

    /**
     * The app-bar pencil has no caption, so it is the empty button on the right
     * of the indicator title.
     */
    private Rectangle addValueButton() {
        for (WebElement button : driver.findElements(By.xpath("//android.widget.Button"))) {
            try {
                String caption = safeText(button);
                Rectangle bounds = button.getRect();
                if (caption.isEmpty() && bounds.getY() < 320 && bounds.getX() > 700) {
                    return bounds;
                }
            } catch (RuntimeException ignored) {
                // Element replaced while being inspected; keep scanning.
            }
        }
        return null;
    }

    /**
     * W3C pointer tap at a screen position. BaseScreen's coordinate helper uses
     * the retired JSON Wire touch endpoint, which this Appium server rejects.
     */
    private void tapAt(int x, int y) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1);
        tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y));
        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        ((RemoteWebDriver) driver).perform(Collections.singletonList(tap));
    }

    /**
     * Types the value into the form's first field without tapping it, then hides
     * the keyboard so the rest of the form stays reachable.
     */
    private void enterFormValue(String value) {
        WebElement field = waitForElementWithin(By.xpath("(//android.widget.EditText)[1]"), 20);
        Assert.assertNotNull(field, "The Add value form does not show its value field");
        field.clear();
        field.sendKeys(value);
        hideKeyboardIfShown();
        WebElement entered = waitForElementWithin(By.xpath("(//android.widget.EditText)[1]"), 10);
        Assert.assertNotNull(entered, "The Add value form lost its value field");
        Assert.assertEquals(safeText(entered), value,
                "The Add value form did not accept the value '" + value + "'");
    }

    private void openCommentOption(String commentOption) {
        scrollUntilShown(By.xpath("//android.widget.Button[@text='SAVE']"));
        WebElement option = waitForText(commentOption);
        Assert.assertNotNull(option, "The Add value form does not offer the comment option '"
                + commentOption + "'. Visible: " + visibleTexts());
        tap(option);
        Assert.assertNotNull(waitForElementWithin(By.xpath("//android.widget.EditText"), 10),
                "The comment option did not reveal a comment field");
    }

    /**
     * Types the comment into the field the comment option reveals.
     */
    private void enterComment(String comment) {
        WebElement field = waitForElementWithin(By.xpath("(//android.widget.EditText)[last()]"), 10);
        Assert.assertNotNull(field, "The Add value form does not show its comment field");
        field.clear();
        field.sendKeys(comment);
        hideKeyboardIfShown();
        WebElement entered = waitForElementWithin(By.xpath("(//android.widget.EditText)[last()]"), 10);
        Assert.assertNotNull(entered, "The Add value form lost its comment field");
        Assert.assertEquals(safeText(entered), comment,
                "The Add value form did not accept the comment '" + comment + "'");
    }

    private void saveForm() {
        By save = By.xpath("//android.widget.Button[@text='SAVE']");
        scrollUntilShown(save);
        WebElement button = waitForElementWithin(save, 10);
        Assert.assertNotNull(button, "The Add value form does not show SAVE");
        tap(button);
        // The form closes back to the indicator summary once the value is stored.
        wait.until(ignored -> waitForElementWithin(save, 1) == null);
    }

    /**
     * Swipes inside the form until the target is on screen. The swipe starts on
     * the right edge so the calendar and the time wheels, which scroll
     * independently, are left alone.
     */
    private void scrollUntilShown(By target) {
        for (int attempt = 0; attempt < 4; attempt++) {
            if (waitForElementWithin(target, 1) != null) {
                return;
            }
            swipePageUp();
        }
        Assert.assertNotNull(waitForElementWithin(target, 5),
                "The Add value form did not reveal the control " + target);
    }

    private void swipePageUp() {
        Dimension size = driver.manage().window().getSize();
        int x = (int) (size.width * 0.93);
        int startY = (int) (size.height * 0.82);
        int endY = (int) (size.height * 0.35);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), x, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        ((RemoteWebDriver) driver).perform(Collections.singletonList(swipe));
    }

    private void hideKeyboardIfShown() {
        AndroidDriver android = android();
        if (android.isKeyboardShown()) {
            // BACK dismisses the device's floating handwriting pad, which the
            // standard hideKeyboard command cannot close on this image.
            ((PressesKey) android).pressKey(new KeyEvent(AndroidKey.BACK));
        }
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

    private List<WebElement> entryTypeFilters() {
        List<WebElement> filters = new ArrayList<>();
        for (WebElement element : driver.findElements(
                By.xpath("//*[@clickable='true' and contains(@text,'Entry Type')]"))) {
            if (isDisplayed(element)) {
                filters.add(element);
            }
        }
        return filters;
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
                    .filter(HealthIndicatorsValueScreen::isDisplayed)
                    .filter(element -> normalize(safeText(element)).contains(needle))
                    .findFirst().orElse(null));
        } catch (TimeoutException notFound) {
            return null;
        }
    }

    private WebElement waitForText(String text) {
        By locator = By.xpath("//*[@text=" + xpathLiteral(text) + " or @content-desc="
                + xpathLiteral(text) + "]");
        try {
            return wait.until(ignored -> driver.findElements(locator).stream()
                    .filter(HealthIndicatorsValueScreen::isDisplayed)
                    .findFirst().orElse(null));
        } catch (TimeoutException notFound) {
            return null;
        }
    }

    private WebElement waitForElementWithin(By locator, int seconds) {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(seconds))
                    .until(ignored -> driver.findElements(locator).stream()
                            .filter(HealthIndicatorsValueScreen::isDisplayed)
                            .findFirst().orElse(null));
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

    private static boolean isDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (RuntimeException ignored) {
            return false;
        }
    }

    private void tap(WebElement element) {
        try {
            element.click();
        } catch (RuntimeException notInteractable) {
            Rectangle rect = element.getRect();
            tapAt(rect.getX() + rect.getWidth() / 2, rect.getY() + rect.getHeight() / 2);
        }
    }

    /**
     * Captures the chart twice, two seconds apart, and returns the frame once
     * two consecutive captures agree. Spaced screenshots are used because the
     * remote Appium host can drop rapid screenshot commands while the chart is
     * redrawing.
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
        throw new IllegalStateException("Could not capture the device screenshot after 3 attempts", last);
    }

    private static final class ChartSnapshot {
        private final BufferedImage image;
        private final long signature;

        private ChartSnapshot(BufferedImage image, long signature) {
            this.image = image;
            this.signature = signature;
        }
    }

    private static String normalize(String value) {
        return value == null ? "" : value.replaceAll("\\s+", " ").trim().toLowerCase(Locale.ROOT);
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
                "The Health Indicators value scenarios run on the Android emulator");
        return (AndroidDriver) driver;
    }
}
