package Happy_Path_Patient_Mobile_App.stepDefinitions;

import Happy_Path_Patient_Mobile_App.DemoScreenContainer;
import Happy_Path_Patient_Mobile_App.screens.HealthRecordsScreen;
import cap.utilities.TestDataUtil;
import io.cucumber.java.en.Then;
import org.testng.Assert;

/**
 * HP-HR-03.06 (Stage 14, HR-03 "ALEX record" family) — the Recalls step of the
 * checklist: the existing recall records the list publishes.
 *
 * <p>All other steps of the scenario are the merged {@code HealthRecordsSteps}
 * ones (shared first step under the ALEX account, Health Records tile, landing
 * page, record type by its list caption). The Recalls list publishes no Health
 * Centre information frame and no app-bar Refresh control at all: its tree and
 * its screenshot agree, and a 1.3-7.2 s poll after the row tap never showed the
 * "refresh outline" icon (survey hr0305-probe2, 2026-12-14). Checklist step 3
 * ("Click Refresh") and step 4's Health Centre received date/time are therefore
 * NOT COVERED with that evidence (no stand-in, no pull-to-refresh), and the
 * existing records are asserted as published. Every value comes from the mobile
 * test-data workbook; this class carries key names only.</p>
 *
 * <p>Read-only: nothing is created, edited or deleted. The checklist's step 1
 * ("Update a Recalls record in ALEX") and the New-badge clause are NOT COVERED
 * (user rulings f290/f294).</p>
 */
public class AlexRecallRecordSteps {

    private static final String RECALL_ITEM_KEY = "&HP_HR_RECALL_RECORD_ITEM&";
    private static final String RECALL_DATE_KEY = "&HP_HR_RECALL_RECORD_DATE&";
    private static final String VIEW_KEY = "&HP_HR_VIEW&";

    private final DemoScreenContainer demoScreenContainer;
    private HealthRecordsScreen healthRecordsScreen;

    public AlexRecallRecordSteps(DemoScreenContainer demoScreenContainer) {
        this.demoScreenContainer = demoScreenContainer;
    }

    /**
     * Checklist step 2 for Recalls: the existing record's own published texts
     * (item + date) and the View control inside that row's bounds.
     */
    @Then("the {string} recalls are listed with their published dates")
    public void theRecallsAreListedWithTheirPublishedDates(String recordTypeKey) {
        boolean shown = records().verifyRecordRow(
                value(RECALL_ITEM_KEY), value(RECALL_DATE_KEY), value(VIEW_KEY));
        Assert.assertTrue(shown,
                "The " + value(recordTypeKey) + " record published by the health centre is not shown: "
                        + records().getLastMissingTexts());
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
