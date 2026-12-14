package Happy_Path_Patient_Mobile_App.stepDefinitions;

import Happy_Path_Patient_Mobile_App.DemoScreenContainer;
import Happy_Path_Patient_Mobile_App.screens.AlexRecordBannerScreen;
import Happy_Path_Patient_Mobile_App.screens.HealthRecordsScreen;
import cap.utilities.TestDataUtil;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

/**
 * HP-HR-03.05 (Stage 14, HR-03 "ALEX record" family) — the Lab Results steps of
 * the checklist: the Health Centre entries (banner + the record row's control),
 * the Refresh click on the list's own app-bar control (with the received
 * date/time read before it) and the post-refresh comparison.
 *
 * <p>All other steps of the scenario are the merged {@code HealthRecordsSteps}
 * ones (shared first step under the ALEX account, Health Records tile, landing
 * page, record type by its list caption). The screen methods are the merged
 * ones: the received date/time through {@link AlexRecordBannerScreen} and the
 * refresh control through {@link HealthRecordsScreen#tapListRefresh}. The Lab
 * Results list publishes the "refresh outline" icon only during its own load
 * (present 2.3-4.1 s after the row tap, gone by 5.3 s; re-created on a re-open -
 * survey hr0305-probe2, 2026-12-14), so the click step reads the banner first
 * and then clicks inside that bounded window; the screen method re-opens the
 * list once when the window has already closed.</p>
 *
 * <p>The Lab Results banner uses its own wording ("Lab results are uploaded by
 * your health centre ... Your records are up to date as of &lt;date&gt; at
 * &lt;time&gt;, please contact ..."), so its prefix/suffix anchors are its own
 * keys. Every caption and value comes from the mobile test-data workbook; this
 * class carries key names only.</p>
 *
 * <p>Read-only: nothing is created, edited or deleted. The checklist's step 1
 * ("Update a Lab Result record in ALEX") and the New-badge clause are NOT
 * COVERED (user rulings f290/f294). The record row's own title/date texts are
 * not exposed by the app's accessibility tree (screenshot-only, survey
 * hr0305-probe3), so the row is asserted by the control the app does publish
 * and that limitation is recorded in the feature file.</p>
 */
public class AlexLabResultsRefreshSteps {

    private static final String LAB_RESULTS_SOURCE_KEY = "&HP_HR_LAB_RESULTS_HC_SOURCE&";
    private static final String LAB_RESULTS_UPLOAD_PREFIX_KEY = "&HP_HR_LAB_RESULTS_UPLOAD_PREFIX&";
    private static final String LAB_RESULTS_RECEIVED_SUFFIX_KEY = "&HP_HR_LAB_RESULTS_RECEIVED_SUFFIX&";
    private static final String UPLOAD_SUFFIX_KEY = "&HP_HR_UPLOAD_SUFFIX&";
    private static final String RECEIVED_PATTERN_KEY = "&HP_HR_RECEIVED_PATTERN&";
    private static final String REFRESH_KEY = "&HP_HR_REFRESH&";
    private static final String VIEW_KEY = "&HP_HR_VIEW&";

    private final DemoScreenContainer demoScreenContainer;
    private AlexRecordBannerScreen bannerScreen;
    private HealthRecordsScreen healthRecordsScreen;

    /** The banner's received date/time read before the Refresh click. */
    private String receivedBeforeRefresh;

    public AlexLabResultsRefreshSteps(DemoScreenContainer demoScreenContainer) {
        this.demoScreenContainer = demoScreenContainer;
    }

    /**
     * Checklist step 2 for Lab Results: the list publishes the Health Centre
     * banner (with its own lab-results wording and upload date) and the record
     * row's View control.
     */
    @Then("the {string} entries are listed with their upload date for lab results")
    public void theLabResultsEntriesAreListed(String recordTypeKey) {
        boolean shown = records().verifyListBannerAndRecordControl(
                value(LAB_RESULTS_SOURCE_KEY),
                value(LAB_RESULTS_UPLOAD_PREFIX_KEY),
                value(UPLOAD_SUFFIX_KEY),
                value(VIEW_KEY));
        Assert.assertTrue(shown,
                "The " + value(recordTypeKey) + " entries published by the health centre are not shown: "
                        + records().getLastMissingTexts());
    }

    /**
     * Checklist step 3: the banner's received date/time published immediately
     * before the click (asserted in the app's date-and-time form), then the
     * Refresh control clicked inside the list's own load window. The New-badge
     * clause of step 4 is NOT COVERED (user rulings f290/f294).
     */
    @When("I click Refresh on the {string} lab results list")
    public void iClickRefreshOnTheLabResultsList(String recordTypeKey) {
        boolean shown = screen().verifyReceivedDateTime(
                value(LAB_RESULTS_SOURCE_KEY), value(LAB_RESULTS_UPLOAD_PREFIX_KEY),
                value(LAB_RESULTS_RECEIVED_SUFFIX_KEY), value(RECEIVED_PATTERN_KEY));
        Assert.assertTrue(shown,
                "The " + value(recordTypeKey)
                        + " Health Centre banner does not publish its received date and time before the refresh: "
                        + screen().getLastMissingTexts());
        receivedBeforeRefresh = screen().readReceivedDateTime(
                value(LAB_RESULTS_SOURCE_KEY), value(LAB_RESULTS_UPLOAD_PREFIX_KEY),
                value(LAB_RESULTS_RECEIVED_SUFFIX_KEY));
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
    @Then("the {string} lab results list still publishes the same health centre received date and time")
    public void theLabResultsListStillPublishesTheSameReceivedDateTime(String recordTypeKey) {
        String receivedAfterRefresh = screen().readReceivedDateTime(
                value(LAB_RESULTS_SOURCE_KEY), value(LAB_RESULTS_UPLOAD_PREFIX_KEY),
                value(LAB_RESULTS_RECEIVED_SUFFIX_KEY));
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
