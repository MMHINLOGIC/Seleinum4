package Happy_Path_Patient_Mobile_App.stepDefinitions;

import Happy_Path_Patient_Mobile_App.DemoScreenContainer;
import Happy_Path_Patient_Mobile_App.screens.AlexRecordBannerScreen;
import Happy_Path_Patient_Mobile_App.screens.HealthRecordsScreen;
import cap.utilities.TestDataUtil;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

/**
 * HP-HR-03.02 (Stage 14, HR-03 "ALEX record" family) — the steps the merged
 * Health Records / HR-03 classes do not provide for the Allergies list:
 * <ul>
 *   <li>the Health Centre banner's received date <em>and time</em> read with the
 *       Allergies banner's own source wording (the merged
 *       {@link AlexRecordBannerSteps} step pins the Prescriptions source),</li>
 *   <li>the checklist's Refresh click on the list's own app-bar control and the
 *       post-refresh comparison.</li>
 * </ul>
 *
 * <p>All other steps of the scenario are the merged {@code HealthRecordsSteps}
 * ones (shared first step under the ALEX account, Health Records tile, landing
 * page, record type by its list caption, the Allergies Health Centre entries).
 * The screen methods are the merged ones: the received date/time is read through
 * {@link AlexRecordBannerScreen#readReceivedDateTime} and the refresh control is
 * clicked through {@link HealthRecordsScreen#tapListRefresh}. Every caption and
 * value comes from the mobile test-data workbook; this class carries key names
 * only.</p>
 *
 * <p>Read-only: nothing is created, edited or deleted. The checklist's step 1
 * ("Update an Allergies record in ALEX") and the New-badge clause are NOT
 * COVERED (user rulings f290/f294).</p>
 */
public class AlexAllergyRecordSteps {

    private static final String ALLERGY_SOURCE_KEY = "&HP_HR_ALLERGY_HC_SOURCE&";
    private static final String UPLOAD_PREFIX_KEY = "&HP_HR_UPLOAD_PREFIX&";
    private static final String UPLOAD_SUFFIX_KEY = "&HP_HR_UPLOAD_SUFFIX&";
    private static final String RECEIVED_SUFFIX_KEY = "&HP_HR_RECEIVED_SUFFIX&";
    private static final String RECEIVED_PATTERN_KEY = "&HP_HR_RECEIVED_PATTERN&";
    private static final String REFRESH_KEY = "&HP_HR_REFRESH&";
    private static final String RECORD_ITEM_KEY = "&HP_HR_ALLERGY_RECORD_ITEM&";
    private static final String RECORD_DATE_KEY = "&HP_HR_ALLERGY_RECORD_DATE&";

    private final DemoScreenContainer demoScreenContainer;
    private AlexRecordBannerScreen bannerScreen;
    private HealthRecordsScreen healthRecordsScreen;

    /** The banner's received date/time read before the Refresh click. */
    private String receivedBeforeRefresh;

    public AlexAllergyRecordSteps(DemoScreenContainer demoScreenContainer) {
        this.demoScreenContainer = demoScreenContainer;
    }

    /**
     * Checklist step 4 (received-time part) for the Allergies list: its Health
     * Centre banner publishes the received date and time, in the app's
     * date-and-time form, read at run time. The value is kept for the
     * post-refresh comparison. The New-badge clause is NOT COVERED (user rulings
     * f294/f296).
     */
    @Then("the {string} allergy banner publishes the health centre received date and time")
    public void theAllergyBannerPublishesTheReceivedDateTime(String recordTypeKey) {
        boolean shown = screen().verifyReceivedDateTime(
                value(ALLERGY_SOURCE_KEY), value(UPLOAD_PREFIX_KEY),
                value(RECEIVED_SUFFIX_KEY), value(RECEIVED_PATTERN_KEY));
        Assert.assertTrue(shown,
                "The " + value(recordTypeKey)
                        + " Health Centre banner does not publish its received date and time: "
                        + screen().getLastMissingTexts());
        receivedBeforeRefresh = screen().readReceivedDateTime(
                value(ALLERGY_SOURCE_KEY), value(UPLOAD_PREFIX_KEY), value(RECEIVED_SUFFIX_KEY));
        Assert.assertNotNull(receivedBeforeRefresh,
                "The " + value(recordTypeKey)
                        + " Health Centre banner's received date/time could not be read before the refresh");
        System.out.println("The " + value(recordTypeKey)
                + " banner received date/time before the refresh: " + receivedBeforeRefresh);
    }

    /**
     * Checklist step 3: click Refresh on the record-type list's own app-bar
     * control (the app publishes it on the Allergies list; the Prescriptions
     * list publishes none, f296). Located by its published caption and tapped at
     * its own bounds — see {@link HealthRecordsScreen#tapListRefresh}.
     */
    @When("I click Refresh on the {string} list")
    public void iClickRefreshOnTheList(String recordTypeKey) {
        Assert.assertNotNull(receivedBeforeRefresh,
                "The Health Centre entries and received date/time must be read before clicking Refresh");
        records().tapListRefresh(value(REFRESH_KEY));
        System.out.println("Clicked Refresh on the " + value(recordTypeKey) + " list");
    }

    /**
     * Checklist step 4 after the refresh: the list still publishes the same
     * Health Centre entries (banner source, record row, record date) and the
     * same received date/time — the app published no new upload, so a refresh
     * must not drop or alter them. Any difference fails.
     */
    @Then("the {string} list still publishes the same Health Centre entries and received date and time")
    public void theListStillPublishesTheSameEntriesAndReceivedDateTime(String recordTypeKey) {
        boolean entries = records().verifyHealthCentreEntries(
                value(ALLERGY_SOURCE_KEY), value(UPLOAD_PREFIX_KEY),
                value(UPLOAD_SUFFIX_KEY), value(RECORD_ITEM_KEY), value(RECORD_DATE_KEY));
        Assert.assertTrue(entries,
                "After the refresh the " + value(recordTypeKey)
                        + " Health Centre entries are not shown as published: "
                        + records().getLastMissingTexts());
        String receivedAfterRefresh = screen().readReceivedDateTime(
                value(ALLERGY_SOURCE_KEY), value(UPLOAD_PREFIX_KEY), value(RECEIVED_SUFFIX_KEY));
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
