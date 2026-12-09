package Happy_Path_Patient_Mobile_App.stepDefinitions;

import Happy_Path_Patient_Mobile_App.DemoScreenContainer;
import Happy_Path_Patient_Mobile_App.screens.HealthIndicatorsValueScreen;
import cap.utilities.TestDataUtil;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Health Indicators value scenarios for stage 15 (HP-HI-01.02 and HP-HI-01.03).
 *
 * <p>Every caption, value, unit, comment and expected string comes from the
 * mobile test-data workbook through {@code &KEY&} placeholders, so neither the
 * feature file nor the screen class carries page text or test data. Each
 * scenario writes a single value on UAT and never changes or deletes the
 * entries that already exist on the account.</p>
 */
public class HealthIndicatorValueSteps {

    private static final String HOME_TILE_KEY = "&HP_HI_TILE&";
    private static final String FIRST_CATEGORY_KEY = "&HP_HI_FIRST_CATEGORY&";
    private static final String COMMENT_OPTION_KEY = "&HP_HI_COMMENT_OPTION&";
    private static final String ALCOHOL_FORM_TITLE_KEY = "&HP_HI_ALCOHOL_FORM_TITLE&";
    private static final String PERIOD_30_KEY = "&HP_HI_GRAPH_PERIOD_30&";
    private static final String PERIOD_90_KEY = "&HP_HI_GRAPH_PERIOD_90&";
    private static final String PERIOD_YEAR_KEY = "&HP_HI_GRAPH_PERIOD_1YEAR&";

    // UI captions used by the health indicator screens, all resolved from the
    // workbook so the screen class holds no page text.
    private static final Map<String, String> LABEL_KEYS = new LinkedHashMap<>();

    static {
        LABEL_KEYS.put("pageTitle", "&HP_HI_PAGE_TITLE&");
        LABEL_KEYS.put("entriesTab", "&HP_HI_TAB_ENTRIES&");
        LABEL_KEYS.put("entryType", "&HP_HI_LABEL_ENTRY_TYPE&");
        LABEL_KEYS.put("entryTypeAll", "&HP_HI_ENTRY_ALL&");
        LABEL_KEYS.put("entryTypeMy", "&HP_HI_ENTRY_MY&");
        LABEL_KEYS.put("save", "&HP_HI_BUTTON_SAVE&");
        LABEL_KEYS.put("next", "&HP_HI_BUTTON_NEXT&");
        LABEL_KEYS.put("finished", "&HP_HI_BUTTON_FINISHED&");
        LABEL_KEYS.put("ok", "&HP_HI_BUTTON_OK&");
        LABEL_KEYS.put("signIn", "&HP_HI_LOGIN_SIGN_IN&");
        LABEL_KEYS.put("verify", "&HP_HI_LOGIN_VERIFY&");
        LABEL_KEYS.put("exitPrompt", "&HP_HI_EXIT_PROMPT&");
        LABEL_KEYS.put("exitDismiss", "&HP_HI_EXIT_DISMISS&");
    }

    private final DemoScreenContainer demoScreenContainer;
    private HealthIndicatorsValueScreen indicatorsScreen;
    private String indicator;

    public HealthIndicatorValueSteps(DemoScreenContainer demoScreenContainer) {
        this.demoScreenContainer = demoScreenContainer;
    }

    @Given("I am on the signed-in MMH Home screen for health indicator values")
    public void iAmOnTheSignedInHomeScreen() {
        screen().verifySignedInHome(value(HOME_TILE_KEY), value("&EMAIL&"), value("&PASSWORD&"), value("&OTP&"));
    }

    @When("I open {string} from the MMH Home screen")
    public void iOpenFromTheHomeScreen(String tileKey) {
        screen().openHomeTile(value(tileKey), value(FIRST_CATEGORY_KEY));
    }

    @When("I open the health indicator {string} in category {string}")
    public void iOpenTheHealthIndicator(String indicatorKey, String categoryKey) {
        indicator = value(indicatorKey);
        screen().openCategory(value(categoryKey), indicator);
        screen().openIndicator(indicator);
    }

    @When("I add the health indicator value {string} with comment {string}")
    public void iAddTheHealthIndicatorValue(String valueKey, String commentKey) {
        Assert.assertNotNull(indicator, "The health indicator was not opened before adding a value");
        screen().addValue(indicator, value(ALCOHOL_FORM_TITLE_KEY), value(valueKey), value(commentKey),
                value(COMMENT_OPTION_KEY));
    }

    @When("I complete the add value form {string} by answering {string} to every question scoring {string} over {string} questions")
    public void iCompleteTheAddValueFormByAnswering(String formTitleKey, String answerKey, String scoreKey,
                                                    String questionsKey) {
        Assert.assertNotNull(indicator, "The health indicator was not opened before adding a value");
        int questions = Integer.parseInt(value(questionsKey));
        Assert.assertTrue(questions > 0, "The questionnaire must have at least one question");
        screen().answerQuestionnaire(value(formTitleKey), value(answerKey), value(scoreKey), questions);
    }

    @When("I show the health indicator entries for entry type {string}")
    public void iShowTheHealthIndicatorEntriesFor(String entryTypeKey) {
        screen().showEntriesFor(value(entryTypeKey));
    }

    @Then("the newest health indicator entry shows value {string} unit {string} and comment {string}")
    public void theNewestHealthIndicatorEntryShows(String valueKey, String unitKey, String commentKey) {
        screen().verifyNewestEntry(value(valueKey), value(unitKey), value(commentKey));
    }

    @Then("the newest health indicator entry shows value {string} unit {string} measured today")
    public void theNewestHealthIndicatorEntryShowsMeasuredToday(String valueKey, String unitKey) {
        screen().verifyNewestEntryToday(value(valueKey), value(unitKey));
    }

    @Then("no health indicator entry is measured today")
    public void noHealthIndicatorEntryIsMeasuredToday() {
        screen().verifyNoEntryMeasuredToday();
    }

    @Then("the new health indicator entry is not listed with comment {string}")
    public void theNewHealthIndicatorEntryIsNotListed(String commentKey) {
        screen().verifyNewEntryNotListed(value(commentKey));
    }

    @When("I note the health indicator entries measured today")
    public void iNoteTheHealthIndicatorEntriesMeasuredToday() {
        screen().noteTodayEntryCount();
    }

    @Then("the health indicator entries measured today have increased by one")
    public void theHealthIndicatorEntriesMeasuredTodayHaveIncreasedByOne() {
        screen().verifyOneMoreTodayEntry();
    }

    @Then("the health indicator graph is shown for period {string}")
    public void theHealthIndicatorGraphIsShownForPeriod(String periodKey) {
        Assert.assertNotNull(indicator, "The health indicator was not opened before checking the graph");
        screen().verifyGraphForPeriod(indicator, value(periodKey), chartPeriods());
    }

    @Then("the health indicator chart type toggle redraws the graph")
    public void theHealthIndicatorChartTypeToggleRedrawsTheGraph() {
        Assert.assertNotNull(indicator, "The health indicator was not opened before checking the graph");
        screen().verifyChartTypeToggleRedraws(indicator);
    }

    private List<String> chartPeriods() {
        return Arrays.asList(value(PERIOD_30_KEY), value(PERIOD_90_KEY), value(PERIOD_YEAR_KEY));
    }

    private HealthIndicatorsValueScreen screen() {
        if (indicatorsScreen == null) {
            indicatorsScreen = new HealthIndicatorsValueScreen(DemoScreenContainer.getMobileDriver(), labels());
        }
        return indicatorsScreen;
    }

    private Map<String, String> labels() {
        Map<String, String> labels = new LinkedHashMap<>();
        for (Map.Entry<String, String> entry : LABEL_KEYS.entrySet()) {
            labels.put(entry.getKey(), value(entry.getValue()));
        }
        return labels;
    }

    private String value(String key) {
        Assert.assertTrue(key != null && key.matches("&[A-Z0-9_]+&"), "Expected a mobile test-data key");
        String resolved = TestDataUtil.getValue(key);
        Assert.assertTrue(resolved != null && !resolved.trim().isEmpty() && !key.equals(resolved)
                        && !key.substring(1, key.length() - 1).equals(resolved),
                "Missing mobile test data for " + key);
        return resolved.trim();
    }
}
