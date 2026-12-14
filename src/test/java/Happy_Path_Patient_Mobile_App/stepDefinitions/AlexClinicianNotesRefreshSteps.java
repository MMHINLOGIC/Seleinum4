package Happy_Path_Patient_Mobile_App.stepDefinitions;

import Happy_Path_Patient_Mobile_App.DemoScreenContainer;
import Happy_Path_Patient_Mobile_App.screens.AlexRecordBannerScreen;
import Happy_Path_Patient_Mobile_App.screens.HealthRecordsScreen;
import cap.utilities.TestDataUtil;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

/**
 * HP-HR-03.07 (Stage 14, HR-03 "ALEX record" family) — the two steps the merged
 * classes do not provide for the Clinician Notes list: the checklist's Refresh
 * click on the list's own app-bar control (with the received date/time read
 * before it) and the post-refresh comparison.
 *
 * <p>All other steps of the scenario are the merged ones: the shared first step
 * under the ALEX account, the Health Records tile, the landing page, the record
 * type by its list caption, and the Clinician Notes Health Centre entries
 * ({@code HealthRecordsSteps} - its banner source, upload prefix and record row
 * keys already exist). The received date/time is read through
 * {@link AlexRecordBannerScreen}; the refresh control is clicked through
 * {@link HealthRecordsScreen#tapListRefresh}.</p>
 *
 * <p>The Clinician Notes list publishes the "refresh outline" icon only during
 * its own load (present 1.3-3.0 s after the row tap, gone by 3.3 s - survey
 * hr0305-probe2, 2026-12-14), so the click step reads the banner first and then
 * clicks inside that bounded window; the screen method re-opens the list once
 * when the window has already closed. The banner's own wording continues after
 * the time with ", please contact ..." (lower case), so its received anchor is
 * its own key rather than the Prescriptions-style " Please contact". Every
 * caption and value comes from the mobile test-data workbook; this class
 * carries key names only.</p>
 *
 * <p>Read-only: nothing is created, edited or deleted. The checklist's step 1
 * ("Update a Clinician Notes record in ALEX") and the New-badge clause are NOT
 * COVERED (user rulings f290/f294).</p>
 */
public class AlexClinicianNotesRefreshSteps {

    private static final String CLINICIAN_NOTES_SOURCE_KEY = "&HP_HR_CLINICIAN_NOTES_HC_SOURCE&";
    private static final String CLINICIAN_NOTES_UPLOAD_PREFIX_KEY = "&HP_HR_CLINICIAN_NOTES_UPLOAD_PREFIX&";
    private static final String CLINICIAN_NOTES_RECEIVED_SUFFIX_KEY = "&HP_HR_CLINICIAN_NOTES_RECEIVED_SUFFIX&";
    private static final String RECEIVED_PATTERN_KEY = "&HP_HR_RECEIVED_PATTERN&";
    private static final String REFRESH_KEY = "&HP_HR_REFRESH&";
    private static final String TILE_KEY = "&HP_HR_TILE&";

    private final DemoScreenContainer demoScreenContainer;
    private AlexRecordBannerScreen bannerScreen;
    private HealthRecordsScreen healthRecordsScreen;

    /** The banner's received date/time read before the Refresh click. */
    private String receivedBeforeRefresh;

    public AlexClinicianNotesRefreshSteps(DemoScreenContainer demoScreenContainer) {
        this.demoScreenContainer = demoScreenContainer;
    }

    /**
     * Checklist step 3: the banner's received date/time published immediately
     * before the click (asserted in the app's date-and-time form), then the
     * Refresh control clicked inside the list's own load window. The New-badge
     * clause of step 4 is NOT COVERED (user rulings f290/f294).
     */
    @When("I click Refresh on the {string} clinician notes list")
    public void iClickRefreshOnTheClinicianNotesList(String recordTypeKey) {
        boolean shown = screen().verifyReceivedDateTime(
                value(CLINICIAN_NOTES_SOURCE_KEY), value(CLINICIAN_NOTES_UPLOAD_PREFIX_KEY),
                value(CLINICIAN_NOTES_RECEIVED_SUFFIX_KEY), value(RECEIVED_PATTERN_KEY));
        Assert.assertTrue(shown,
                "The " + value(recordTypeKey)
                        + " Health Centre banner does not publish its received date and time before the refresh: "
                        + screen().getLastMissingTexts());
        receivedBeforeRefresh = screen().readReceivedDateTime(
                value(CLINICIAN_NOTES_SOURCE_KEY), value(CLINICIAN_NOTES_UPLOAD_PREFIX_KEY),
                value(CLINICIAN_NOTES_RECEIVED_SUFFIX_KEY));
        Assert.assertNotNull(receivedBeforeRefresh,
                "The " + value(recordTypeKey)
                        + " Health Centre banner's received date/time could not be read before the refresh");
        System.out.println("The " + value(recordTypeKey)
                + " banner received date/time before the refresh: " + receivedBeforeRefresh);
        records().reopenListAndTapRefresh(value(REFRESH_KEY), value(recordTypeKey), value(TILE_KEY));
        System.out.println("Clicked Refresh on the " + value(recordTypeKey) + " list");
    }

    /**
     * Checklist step 4's received-time part after the refresh: the list still
     * publishes the same received date/time — the app published no new upload, so
     * a refresh must not drop or alter it. Any difference fails.
     */
    @Then("the {string} clinician notes list still publishes the same health centre received date and time")
    public void theClinicianNotesListStillPublishesTheSameReceivedDateTime(String recordTypeKey) {
        String receivedAfterRefresh = screen().readReceivedDateTime(
                value(CLINICIAN_NOTES_SOURCE_KEY), value(CLINICIAN_NOTES_UPLOAD_PREFIX_KEY),
                value(CLINICIAN_NOTES_RECEIVED_SUFFIX_KEY));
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
