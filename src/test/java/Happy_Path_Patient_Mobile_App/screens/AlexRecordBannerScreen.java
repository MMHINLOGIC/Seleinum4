package Happy_Path_Patient_Mobile_App.screens;

import cap.common.BaseScreen;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

/**
 * HP-HR-03.01 (Stage 14, HR-03 "ALEX record" family) — the Health Centre banner's
 * received date <em>and time</em> on a record-type list.
 *
 * <p>The merged {@link HealthRecordsScreen} verifies the entries (banner source,
 * record row, record date) and reads the banner's upload <em>date</em> between its
 * own anchors (the merged suffix is " at "). The HR-03 checklist also names the
 * received <em>time</em>, so this screen reads the banner between the merged upload
 * prefix and the anchor that follows the time, and asserts the published value is
 * in the app's date-and-time form.</p>
 *
 * <p>The value is read at run time and never compared with the record's own date:
 * they legitimately differ (the banner states the upload event, f276).</p>
 *
 * <p>Read-only: the app publishes no create/edit/delete action on this list and
 * none is used. The merged tile/landing/list navigation is reused unchanged.</p>
 */
public class AlexRecordBannerScreen extends BaseScreen {

    private static final int HR_WAIT_SECONDS = 20;

    private final List<String> lastMissing = new ArrayList<>();

    public AlexRecordBannerScreen(WebDriver driver) {
        super(driver);
    }

    /** The expected texts the last verification could not find. */
    public List<String> getLastMissingTexts() {
        return lastMissing;
    }

    /**
     * Reads the Health Centre banner's received date/time: the text between the
     * banner's own upload prefix and the anchor that closes the time.
     *
     * @return the published date/time, or {@code null} when the banner or either
     *         anchor is not shown.
     */
    public String readReceivedDateTime(String sourceFragment, String uploadPrefix, String uploadSuffix) {
        WebElement banner = waitForElementWithin(bannerLocator(sourceFragment), HR_WAIT_SECONDS);
        if (!isShown(banner)) {
            return null;
        }
        return between(safeText(banner), uploadPrefix, uploadSuffix);
    }

    /**
     * Verifies that the list's Health Centre banner publishes the received
     * date/time and that it is in the app's published date-and-time form
     * ({@code receivedPattern}, from the mobile test-data workbook).
     */
    public boolean verifyReceivedDateTime(String sourceFragment, String uploadPrefix,
                                          String uploadSuffix, String receivedPattern) {
        lastMissing.clear();
        String received = readReceivedDateTime(sourceFragment, uploadPrefix, uploadSuffix);
        if (received == null) {
            lastMissing.add("the received date/time in the Health Centre banner");
        } else {
            System.out.println("The Health Centre banner publishes its received date and time: " + received);
            if (receivedPattern == null || !received.matches(receivedPattern)) {
                lastMissing.add("the received date/time in its date-and-time form (banner published '"
                        + received + "')");
            }
        }
        takeScreenshot(driver);
        if (!lastMissing.isEmpty()) {
            System.out.println("Health Centre received date/time: missing " + lastMissing);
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
