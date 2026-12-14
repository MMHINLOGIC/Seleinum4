package Happy_Path_Patient_Mobile_App.stepDefinitions;

import Happy_Path_Patient_Mobile_App.DemoScreenContainer;
import Happy_Path_Patient_Mobile_App.screens.AlexRecordBannerScreen;
import Happy_Path_Patient_Mobile_App.screens.HealthRecordsScreen;
import cap.utilities.TestDataUtil;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

/**
 * HP-HR-03.03 (Stage 14, HR-03 "ALEX record" family) — the two steps the merged
 * Health Records / HR-03 classes do not provide for the Immunisations list: the
 * checklist's Refresh click on the list's own app-bar control (with the received
 * date/time read before it) and the post-refresh comparison with the
 * Immunisations banner's own source wording.
 *
 * <p>All other steps of the scenario are the merged {@code HealthRecordsSteps}
 * ones (shared first step under the ALEX account, Health Records tile, landing
 * page, record type by its list caption, the Immunisations Health Centre
 * entries). The screen methods are the merged ones: the received date/time is
 * read through {@link AlexRecordBannerScreen#readReceivedDateTime} /
 * {@code verifyReceivedDateTime} and the refresh control is clicked through
 * {@link HealthRecordsScreen#tapListRefresh}. Like the Prescriptions and
 * Allergies lists, this list publishes the refresh icon only during its own
 * load, so the click step reads the banner first and then clicks inside that
 * bounded window; the screen method re-opens the list once when the window has
 * already closed. Every caption and value comes from the mobile test-data
 * workbook; this class carries key names only.</p>
 *
 * <p>Read-only: nothing is created, edited or deleted. The checklist's step 1
 * ("Update an Immunisation record in ALEX") and the New-badge clause are NOT
 * COVERED (user rulings f290/f294).</p>
 */
public class AlexImmunisationRefreshSteps {

    private static final String IMMUNISATION_SOURCE_KEY = "&HP_HR_IMMUNISATION_HC_SOURCE&";
    private static final String UPLOAD_PREFIX_KEY = "&HP_HR_UPLOAD_PREFIX&";
    private static final String RECEIVED_SUFFIX_KEY = "&HP_HR_RECEIVED_SUFFIX&";
    private static final String RECEIVED_PATTERN_KEY = "&HP_HR_RECEIVED_PATTERN&";
    private static final String REFRESH_KEY = "&HP_HR_REFRESH&";

    private final DemoScreenContainer demoScreenContainer;
    private AlexRecordBannerScreen bannerScreen;
    private HealthRecordsScreen healthRecordsScreen;

    /** The banner's received date/time read before the Refresh click. */
    private String receivedBeforeRefresh;

    public AlexImmunisationRefreshSteps(DemoScreenContainer demoScreenContainer) {
        this.demoScreenContainer = demoScreenContainer;
    }

    /**
     * Checklist step 3: the banner's received date/time published immediately
     * before the click (asserted in the app's date-and-time form), then the
     * Refresh control clicked inside the list's own load window. The New-badge
     * clause of step 4 is NOT COVERED (user rulings f290/f294).
     */
    @When("I click Refresh on the {string} immunisations list")
    public void iClickRefreshOnTheImmunisationsList(String recordTypeKey) {
        boolean shown = screen().verifyReceivedDateTime(
                value(IMMUNISATION_SOURCE_KEY), value(UPLOAD_PREFIX_KEY),
                value(RECEIVED_SUFFIX_KEY), value(RECEIVED_PATTERN_KEY));
        Assert.assertTrue(shown,
                "The " + value(recordTypeKey)
                        + " Health Centre banner does not publish its received date and time before the refresh: "
                        + screen().getLastMissingTexts());
        receivedBeforeRefresh = screen().readReceivedDateTime(
                value(IMMUNISATION_SOURCE_KEY), value(UPLOAD_PREFIX_KEY), value(RECEIVED_SUFFIX_KEY));
        Assert.assertNotNull(receivedBeforeRefresh,
                "The " + value(recordTypeKey)
                        + " Health Centre banner's received date/time could not be read before the refresh");
        System.out.println("The " + value(recordTypeKey)
                + " banner received date/time before the refresh: " + receivedBeforeRefresh);
        records().tapListRefresh(value(REFRESH_KEY), value(recordTypeKey));
        System.out.println("Clicked Refresh on the " + value(recordTypeKey) + " list");
    }

    /**
     * Checklist step 4's received-time part after the refresh: the list still
     * publishes the same received date/time — the app published no new upload, so
     * a refresh must not drop or alter it. Any difference fails.
     */
    @Then("the {string} immunisations list still publishes the same health centre received date and time")
    public void theImmunisationsListStillPublishesTheSameReceivedDateTime(String recordTypeKey) {
        String receivedAfterRefresh = screen().readReceivedDateTime(
                value(IMMUNISATION_SOURCE_KEY), value(UPLOAD_PREFIX_KEY), value(RECEIVED_SUFFIX_KEY));
        Assert.assertNotNull(receivedAfterRefresh,
                "After the refresh the " + value(recordTypeKey)
                        + " Health Centre banner no longer publishes its received date and time");
        System.out.println("The " + value(recordTypeKey)
                + " banner received date/time after the refresh: " + receivedAfterRefresh);
        Assert.assertEquals(receivedAfterRefresh, receivedBeforeRefresh,
                "The received date/time changed across the Refresh click on the " + value(recordTypeKey)
                        + " list (no new upload occurred)");
    }

    private AlexRecordBannerScreen screen() {
        if (bannerScreen == null) {
            bannerScreen = new AlexRecordBannerScreen(DemoScreenContainer.getMobileDriver());
        }
        return bannerScreen;
    }

    private HealthRecordsScreen records() {
        if (healthRecordsScreen == null) {
            healthRecordsScreen = new HealthRecordsScreen(DemoScreenContainer.getMobileDriver());
        }
        return healthRecordsScreen;
    }

    private String value(String key) {
        Assert.assertTrue(key != null && key.matches("&[A-Z0-9_]+&"), "Expected a mobile test-data key");
        String resolved = TestDataUtil.getValue(key);
        Assert.assertTrue(resolved != null && !resolved.trim().isEmpty() && !key.equals(resolved)
                        && !key.substring(1, key.length() - 1).equals(resolved),
                "Missing mobile test data for " + key);
        return resolved;
    }
}
