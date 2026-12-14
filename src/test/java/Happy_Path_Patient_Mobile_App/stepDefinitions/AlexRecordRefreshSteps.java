package Happy_Path_Patient_Mobile_App.stepDefinitions;

import Happy_Path_Patient_Mobile_App.DemoScreenContainer;
import Happy_Path_Patient_Mobile_App.screens.AlexRecordRefreshScreen;
import cap.utilities.TestDataUtil;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

/**
 * HP-HR-03.01 (Stage 14, HR-03 "ALEX record" family) — the two steps the merged
 * Health Records steps do not provide: the list's app-bar Refresh, and the
 * refreshed list's Health Centre entries with the received date/time.
 *
 * <p>The scenario's other steps are the merged {@code HealthRecordsSteps} ones
 * (shared first step under the ALEX account, Health Records tile, landing page,
 * record type, Health Centre entries). Every caption and value comes from the
 * mobile test-data workbook; this class carries key names only.</p>
 *
 * <p>Read-only: nothing is created, edited or deleted; the Refresh control only
 * re-reads the list.</p>
 */
public class AlexRecordRefreshSteps {

    private static final String RECEIVED_SUFFIX_KEY = "&HP_HR_RECEIVED_SUFFIX&";
    private static final String RECEIVED_PATTERN_KEY = "&HP_HR_RECEIVED_PATTERN&";
    private static final String REFRESH_CONTROL_KEY = "&HP_HR_REFRESH_CONTROL&";
    private static final String HC_SOURCE_KEY = "&HP_HR_HC_SOURCE&";
    private static final String UPLOAD_PREFIX_KEY = "&HP_HR_UPLOAD_PREFIX&";
    private static final String RECORD_ITEM_KEY = "&HP_HR_RECORD_ITEM&";
    private static final String RECORD_DATE_KEY = "&HP_HR_RECORD_DATE&";

    private final DemoScreenContainer demoScreenContainer;
    private AlexRecordRefreshScreen refreshScreen;

    public AlexRecordRefreshSteps(DemoScreenContainer demoScreenContainer) {
        this.demoScreenContainer = demoScreenContainer;
    }

    /**
     * Checklist step 3: click Refresh on the record-type list. The control is the
     * app bar's "refresh outline" image; it is tapped at its own bounds centre
     * with the proven short hold, and the list must be presented again.
     */
    @When("I refresh the {string} list from its app bar control")
    public void iRefreshTheListFromItsAppBarControl(String recordTypeKey) {
        screen().refreshList(value(recordTypeKey), value(REFRESH_CONTROL_KEY),
                value(HC_SOURCE_KEY), value(UPLOAD_PREFIX_KEY), value(RECEIVED_SUFFIX_KEY));
    }

    /**
     * Checklist step 4 (received-time part) and the "nothing new is expected"
     * side of the expected result: after the refresh the same Health Centre
     * entries and the same received date/time are published, in date-and-time
     * form. The New-badge clause is NOT COVERED (user ruling f294 / f290).
     */
    @Then("the refreshed {string} list still publishes the health centre entries and the received date and time")
    public void theRefreshedListStillPublishesTheHealthCentreEntries(String recordTypeKey) {
        boolean shown = screen().verifyRefreshedEntries(
                value(HC_SOURCE_KEY), value(UPLOAD_PREFIX_KEY), value(RECEIVED_SUFFIX_KEY),
                value(RECEIVED_PATTERN_KEY), value(RECORD_ITEM_KEY), value(RECORD_DATE_KEY));
        Assert.assertTrue(shown,
                "The refreshed " + value(recordTypeKey)
                        + " list does not publish the Health Centre entries with the received date and time: "
                        + screen().getLastMissingTexts());
    }

    private AlexRecordRefreshScreen screen() {
        if (refreshScreen == null) {
            refreshScreen = new AlexRecordRefreshScreen(DemoScreenContainer.getMobileDriver());
        }
        return refreshScreen;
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
