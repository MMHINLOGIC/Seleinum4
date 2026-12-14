package Happy_Path_Patient_Mobile_App.stepDefinitions;

import Happy_Path_Patient_Mobile_App.DemoScreenContainer;
import Happy_Path_Patient_Mobile_App.screens.AlexRecordBannerScreen;
import cap.utilities.TestDataUtil;
import io.cucumber.java.en.Then;
import org.testng.Assert;

/**
 * HP-HR-03.01 (Stage 14, HR-03 "ALEX record" family) — the one step the merged
 * Health Records steps do not provide: the Health Centre banner's received
 * date <em>and time</em> (the merged step reads the upload date only).
 *
 * <p>All other steps of the scenario are the merged {@code HealthRecordsSteps}
 * ones (shared first step under the ALEX account, Health Records tile, landing
 * page, record type, Health Centre entries). Every caption and value comes from
 * the mobile test-data workbook; this class carries key names only.</p>
 *
 * <p>Read-only: nothing is created, edited or deleted. The checklist's
 * "Click Refresh" step and the post-refresh comparison are NOT COVERED — the
 * current app build publishes no Refresh control on this list (f296).</p>
 */
public class AlexRecordBannerSteps {

    private static final String HC_SOURCE_KEY = "&HP_HR_HC_SOURCE&";
    private static final String UPLOAD_PREFIX_KEY = "&HP_HR_UPLOAD_PREFIX&";
    private static final String RECEIVED_SUFFIX_KEY = "&HP_HR_RECEIVED_SUFFIX&";
    private static final String RECEIVED_PATTERN_KEY = "&HP_HR_RECEIVED_PATTERN&";

    private final DemoScreenContainer demoScreenContainer;
    private AlexRecordBannerScreen bannerScreen;

    public AlexRecordBannerSteps(DemoScreenContainer demoScreenContainer) {
        this.demoScreenContainer = demoScreenContainer;
    }

    /**
     * Checklist step 4 (received-time part): the list's Health Centre banner
     * publishes the received date and time, in the app's date-and-time form, read
     * at run time. The New-badge clause is NOT COVERED (user rulings f294/f296).
     */
    @Then("the {string} banner publishes the health centre received date and time")
    public void theBannerPublishesTheReceivedDateTime(String recordTypeKey) {
        boolean shown = screen().verifyReceivedDateTime(
                value(HC_SOURCE_KEY), value(UPLOAD_PREFIX_KEY),
                value(RECEIVED_SUFFIX_KEY), value(RECEIVED_PATTERN_KEY));
        Assert.assertTrue(shown,
                "The " + value(recordTypeKey)
                        + " Health Centre banner does not publish its received date and time: "
                        + screen().getLastMissingTexts());
    }

    private AlexRecordBannerScreen screen() {
        if (bannerScreen == null) {
            bannerScreen = new AlexRecordBannerScreen(DemoScreenContainer.getMobileDriver());
        }
        return bannerScreen;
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
