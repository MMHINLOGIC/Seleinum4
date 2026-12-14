package Happy_Path_Patient_Mobile_App.screens;

import cap.common.BaseScreen;
import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * HP-HR-03.01 (Stage 14, HR-03 "ALEX record" family) — the record-type list's
 * app-bar Refresh control and the Health Centre banner's received date/time.
 *
 * <p>The merged {@link HealthRecordsScreen} already opens the Health Records
 * tile, verifies the landing page, opens a record type and verifies the Health
 * Centre entries (banner source, record row, record date). This screen adds only
 * what the HR-03 checklist needs on top of that, and reuses the same
 * mechanisms: located-by-text nodes, the 120 ms held W3C pointer tap at the
 * node's own bounds centre, and reads of the app's published text (no
 * coordinates and no hardcoded values — every caption and value comes from the
 * mobile test-data workbook).</p>
 *
 * <p>Read-only: the Refresh control re-reads the list; the app publishes no
 * create/edit/delete action here and none is used.</p>
 */
public class AlexRecordRefreshScreen extends BaseScreen {

    private static final int HR_WAIT_SECONDS = 20;
    // Same mechanism the merged Health Records screen proved: a 0 ms tap is
    // sometimes ignored by the WebView, a short hold is not.
    private static final int HR_TAP_HOLD_MILLIS = 120;
    private static final int REFRESH_SETTLE_SECONDS = 15;

    private final List<String> lastMissing = new ArrayList<>();
    private String receivedBeforeRefresh;

    public AlexRecordRefreshScreen(WebDriver driver) {
        super(driver);
    }

    /** The expected texts the last verification could not find. */
    public List<String> getLastMissingTexts() {
        return lastMissing;
    }

    /**
     * The received date/time the banner published immediately before the
     * refresh (the comparison baseline for "nothing new was uploaded").
     */
    public String getReceivedBeforeRefresh() {
        return receivedBeforeRefresh;
    }

    /**
     * Reads the Health Centre banner's received date/time: the text between the
     * banner's own upload prefix and the anchor that follows the time. The value
     * is read at run time and never cross-checked against the record's date
     * (they legitimately differ, f276).
     *
     * @return the published date/time, or {@code null} when the banner or its
     *         anchors are not shown.
     */
    public String readReceivedDateTime(String sourceFragment, String uploadPrefix, String uploadSuffix) {
        WebElement banner = waitForElementWithin(bannerLocator(sourceFragment), HR_WAIT_SECONDS);
        if (!isShown(banner)) {
            return null;
        }
        return between(safeText(banner), uploadPrefix, uploadSuffix);
    }

    /**
     * Taps the list's app-bar Refresh control at its own bounds centre with the
     * proven short hold, then waits until the list is presented again.
     *
     * <p>The received date/time published before the tap is recorded, so the
     * follow-up verification can assert that the refresh re-read the same
     * entries (nothing new was uploaded for this case).</p>
     */
    public void refreshList(String listCaption, String refreshControlCaption,
                            String sourceFragment, String uploadPrefix, String uploadSuffix) {
        receivedBeforeRefresh = readReceivedDateTime(sourceFragment, uploadPrefix, uploadSuffix);

        By listBar = By.xpath("//android.widget.Button[@text=" + xpathLiteral(listCaption)
                + " or @content-desc=" + xpathLiteral(listCaption) + "]");
        Assert.assertNotNull(waitForElementWithin(listBar, HR_WAIT_SECONDS),
                "The '" + listCaption + "' list is not presented before the refresh. Visible: "
                        + visibleTexts());
        Assert.assertNotNull(receivedBeforeRefresh,
                "The Health Centre banner publishes no received date/time before the refresh. Visible: "
                        + visibleTexts());

        By control = By.xpath("//android.widget.Image[@content-desc=" + xpathLiteral(refreshControlCaption)
                + " or @text=" + xpathLiteral(refreshControlCaption) + "]");
        WebElement icon = waitForElementWithin(control, HR_WAIT_SECONDS);
        Assert.assertNotNull(icon,
                "The '" + listCaption + "' app bar publishes no '" + refreshControlCaption
                        + "' control. Visible: " + visibleTexts());
        System.out.println("The '" + listCaption + "' app bar publishes the '"
                + refreshControlCaption + "' control at " + icon.getRect());
        tapCentre(icon, HR_TAP_HOLD_MILLIS);

        // The list re-renders after the refresh; wait for it to be presented again.
        long deadline = System.currentTimeMillis() + REFRESH_SETTLE_SECONDS * 1000L;
        boolean presented = false;
        do {
            presented = waitForElementWithin(listBar, 2) != null
                    && waitForElementWithin(bannerLocator(sourceFragment), 2) != null;
            if (!presented) {
                try {
                    Thread.sleep(500);
                } catch (InterruptedException interrupted) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        } while (!presented && System.currentTimeMillis() < deadline);
        Assert.assertTrue(presented,
                "The '" + listCaption + "' list was not presented after the refresh. Visible: "
                        + visibleTexts());
    }

    /**
     * Verifies the refreshed list:
     * <ul>
     *   <li>the Health Centre banner still publishes a received date/time;</li>
     *   <li>it is published in the date-and-time form the banner uses
     *       ({@code receivedPattern}, from the workbook);</li>
     *   <li>it is the same value as before the refresh (nothing new was
     *       uploaded);</li>
     *   <li>the record row and its date are still listed.</li>
     * </ul>
     */
    public boolean verifyRefreshedEntries(String sourceFragment, String uploadPrefix,
                                          String uploadSuffix, String receivedPattern,
                                          String itemCaption, String dateCaption) {
        lastMissing.clear();
        String now = readReceivedDateTime(sourceFragment, uploadPrefix, uploadSuffix);
        if (now == null) {
            lastMissing.add("the received date/time in the Health Centre banner after the refresh");
        } else {
            System.out.println("The banner publishes its received date/time after the refresh: " + now);
            if (receivedPattern == null || !now.matches(receivedPattern)) {
                lastMissing.add("the received date/time in its date-and-time form (banner published '"
                        + now + "')");
            }
            if (receivedBeforeRefresh == null || !receivedBeforeRefresh.equals(now)) {
                lastMissing.add("the same received date/time as before the refresh (before: '"
                        + receivedBeforeRefresh + "', after: '" + now + "')");
            }
        }
        if (waitForElementWithin(By.xpath("//android.widget.TextView[@text=" + xpathLiteral(itemCaption) + "]"),
                HR_WAIT_SECONDS) == null) {
            lastMissing.add("the record row '" + itemCaption + "' after the refresh");
        }
        if (waitForElementWithin(By.xpath("//android.widget.TextView[@text=" + xpathLiteral(dateCaption) + "]"),
                HR_WAIT_SECONDS) == null) {
            lastMissing.add("the record date '" + dateCaption + "' after the refresh");
        }
        takeScreenshot(driver);
        if (!lastMissing.isEmpty()) {
            System.out.println("Refreshed Health Centre entries: missing " + lastMissing);
        }
        return lastMissing.isEmpty();
    }

    private By bannerLocator(String sourceFragment) {
        return By.xpath("//android.widget.TextView[contains(@text," + xpathLiteral(sourceFragment) + ")]");
    }

    private WebElement waitForElementWithin(By locator, int seconds) {
        long deadline = System.currentTimeMillis() + seconds * 1000L;
        do {
            List<WebElement> found = driver.findElements(locator);
            for (WebElement element : found) {
                if (isShown(element)) {
                    return element;
                }
            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException interrupted) {
                Thread.currentThread().interrupt();
                return null;
            }
        } while (System.currentTimeMillis() < deadline);
        return null;
    }

    private boolean isShown(WebElement element) {
        if (element == null) {
            return false;
        }
        try {
            return element.isDisplayed();
        } catch (RuntimeException notPresentOrStale) {
            return false;
        }
    }

    private String safeText(WebElement element) {
        try {
            return element.getText();
        } catch (RuntimeException notPresentOrStale) {
            return "";
        }
    }

    /**
     * W3C pointer tap at the located element's own bounds centre, with a short
     * hold (the same mechanism the merged Health Records screen uses).
     */
    private void tapCentre(WebElement element, int holdMillis) {
        Rectangle rect = element.getRect();
        int x = rect.getX() + rect.getWidth() / 2;
        int y = rect.getY() + rect.getHeight() / 2;
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1);
        tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y));
        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        if (holdMillis > 0) {
            tap.addAction(new Pause(finger, Duration.ofMillis(holdMillis)));
        }
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        ((RemoteWebDriver) driver).perform(Collections.singletonList(tap));
        waitForSecond(1);
    }

    /** The substring between two anchors, or null when either anchor is absent. */
    private String between(String text, String startAnchor, String endAnchor) {
        if (text == null || startAnchor == null || endAnchor == null) {
            return null;
        }
        int from = text.indexOf(startAnchor);
        if (from < 0) {
            return null;
        }
        int start = from + startAnchor.length();
        int end = text.indexOf(endAnchor, start);
        if (end <= start) {
            return null;
        }
        return text.substring(start, end).trim();
    }

    private String visibleTexts() {
        List<String> texts = new ArrayList<>();
        for (WebElement element : driver.findElements(By.xpath("//android.widget.TextView | //android.widget.Button"))) {
            try {
                String text = element.getText();
                if (text != null && !text.trim().isEmpty()) {
                    texts.add(text.trim());
                }
            } catch (RuntimeException notPresentOrStale) {
                // Ignore nodes replaced mid-read.
            }
            if (texts.size() >= 40) {
                break;
            }
        }
        return texts.toString();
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
}
