package Happy_Path_Patient_Mobile_App.stepDefinitions;

import Happy_Path_Patient_Mobile_App.DemoScreenContainer;
import Happy_Path_Patient_Mobile_App.screens.AlexRecordBannerScreen;
import Happy_Path_Patient_Mobile_App.screens.HealthRecordsScreen;
import cap.utilities.TestDataUtil;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

/**
 * HP-HR-03.01 (Stage 14, HR-03 "ALEX record" family) — the checklist's Refresh
 * click on the Prescriptions list and the post-refresh comparison, restored per
 * f301 (which retracts f296's "no Refresh control" verdict): the list publishes
 * the app-bar Refresh icon only inside its own load window (~0.5-3.9 s after it
 * opens, hr0302-probe5), so the click step reads the banner first and then clicks
 * the control through the merged generic
 * {@link HealthRecordsScreen#tapListRefresh} (the same one HP-HR-03.02 uses),
 * which polls the bounded window and re-opens the list once when it has closed.
 *
 * <p>The step names are deliberately distinct from the Allergies steps
 * ({@code AlexAllergyRecordSteps}) because the banner source differs: this list
 * publishes its own "Prescriptions are uploaded by your health centre" wording
 * ({@code HP_HR_HC_SOURCE}). All other steps of the scenario are the merged
 * {@code HealthRecordsSteps} and {@code AlexRecordBannerSteps} ones. Every
 * caption and value comes from the mobile test-data workbook; this class carries
 * key names only.</p>
 *
 * <p>Read-only: nothing is created, edited or deleted. The PMS-side update and
 * the New-badge clause stay NOT COVERED (f290/f294).</p>
 */
public class AlexPrescriptionRefreshSteps {

    private static final String PRESCRIPTION_SOURCE_KEY = "&HP_HR_HC_SOURCE&";
    private static final String UPLOAD_PREFIX_KEY = "&HP_HR_UPLOAD_PREFIX&";
    private static final String RECEIVED_SUFFIX_KEY = "&HP_HR_RECEIVED_SUFFIX&";
    private static final String RECEIVED_PATTERN_KEY = "&HP_HR_RECEIVED_PATTERN&";
    private static final String REFRESH_KEY = "&HP_HR_REFRESH&";

    private final DemoScreenContainer demoScreenContainer;
    private AlexRecordBannerScreen bannerScreen;
    private HealthRecordsScreen healthRecordsScreen;

    /** The banner's received date/time read before the Refresh click. */
    private String receivedBeforeRefresh;

    public AlexPrescriptionRefreshSteps(DemoScreenContainer demoScreenContainer) {
        this.demoScreenContainer = demoScreenContainer;
    }

    /**
     * Checklist step 3: the banner's received date/time published immediately
     * before the click (asserted in the app's date-and-time form), then the
     * Refresh control clicked inside the list's own load window.
     */
    @When("I click Refresh on the {string} prescriptions list")
    public void iClickRefreshOnThePrescriptionsList(String recordTypeKey) {
        boolean shown = screen().verifyReceivedDateTime(
                value(PRESCRIPTION_SOURCE_KEY), value(UPLOAD_PREFIX_KEY),
                value(RECEIVED_SUFFIX_KEY), value(RECEIVED_PATTERN_KEY));
        Assert.assertTrue(shown,
                "The " + value(recordTypeKey)
                        + " Health Centre banner does not publish its received date and time before the refresh: "
                        + screen().getLastMissingTexts());
        receivedBeforeRefresh = screen().readReceivedDateTime(
                value(PRESCRIPTION_SOURCE_KEY), value(UPLOAD_PREFIX_KEY), value(RECEIVED_SUFFIX_KEY));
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
    @Then("the {string} prescriptions list still publishes the same health centre received date and time")
    public void thePrescriptionsListStillPublishesTheSameReceivedDateTime(String recordTypeKey) {
        String receivedAfterRefresh = screen().readReceivedDateTime(
                value(PRESCRIPTION_SOURCE_KEY), value(UPLOAD_PREFIX_KEY), value(RECEIVED_SUFFIX_KEY));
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
