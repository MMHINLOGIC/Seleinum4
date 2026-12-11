package Happy_Path_Patient_Mobile_App.stepDefinitions;

import Happy_Path_Patient_Mobile_App.DemoScreenContainer;
import Happy_Path_Patient_Mobile_App.screens.HealthIndicatorsValueScreen;
import cap.utilities.TestDataUtil;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Health Indicators value scenarios for stage 15 (HP-HI-01.02, HP-HI-01.03,
 * HP-HI-01.05 and HP-HI-01.06).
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
    private static final String BP_FORM_TITLE_KEY = "&HP_HI_BP_FORM_TITLE&";
    private static final String BP_NOTE_PREFIX_KEY = "&HP_HI_BP_NOTE_PREFIX&";
    private static final String BS_FORM_TITLE_KEY = "&HP_HI_BS_FORM_TITLE&";
    private static final String BS_NOTE_PREFIX_KEY = "&HP_HI_BS_NOTE_PREFIX&";
    private static final String DRINKING_FORM_TITLE_KEY = "&HP_HI_DRINKING_FORM_TITLE&";
    private static final String DRINKING_ANSWERS_KEY = "&HP_HI_DRINKING_ANSWERS&";
    private static final String DRINKING_SCORE_KEY = "&HP_HI_DRINKING_SCORE&";
    private static final String PERIOD_30_KEY = "&HP_HI_GRAPH_PERIOD_30&";
    private static final String PERIOD_90_KEY = "&HP_HI_GRAPH_PERIOD_90&";
    private static final String PERIOD_YEAR_KEY = "&HP_HI_GRAPH_PERIOD_1YEAR&";

    // The note that marks this run's blood pressure entry: the workbook prefix
    // plus a generated run id, so every assertion binds to the entry this run
    // created and never to a record left by an earlier run.
    private String bloodPressureNote;

    // The note that marks this run's blood sugar entry, built the same way as
    // the blood pressure note so every assertion binds to this run's entry.
    private String bloodSugarNote;

    // The note that marks this run's generic value-form entry (HP-HI-01.10
    // and any later value-with-comment indicator): the workbook prefix plus a
    // generated run id, so every assertion binds to exactly this run's entry.
    private String valueFormNote;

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

    /**
     * The shared first step (LoginScreen.ensureSignedInAsExpectedAccount*):
     * brings the app to a verified signed-in Home — skipping the sign-in when
     * the expected account is already signed in, signing in when signed out,
     * backing out of inner pages — before the screen's own Home verification
     * runs unchanged below.
     */
    private void ensureSignedInAsExpectedAccount() {
        demoScreenContainer.loginScreen.ensureSignedInAsExpectedAccountFromTestData();
    }

    @Given("I am on the signed-in MMH Home screen for health indicator values")
    public void iAmOnTheSignedInHomeScreen() {
        ensureSignedInAsExpectedAccount();
        screen().verifySignedInHome(value(HOME_TILE_KEY), value("&EMAIL&"), value("&PASSWORD&"), value("&OTP&"));
    }

    /**
     * The blood pressure scenario's Home screen. The account keys follow the
     * running device: a per-device key is used when the workbook defines one
     * for this device, otherwise the shared EMAIL/PASSWORD keys.
     */
    @Given("I am on the signed-in MMH Home screen for blood pressure values")
    public void iAmOnTheSignedInHomeScreenForBloodPressure() {
        ensureSignedInAsExpectedAccount();
        String emailKey = demoScreenContainer.loginScreen.resolveDeviceAccountKey("&EMAIL&");
        String passwordKey = demoScreenContainer.loginScreen.resolveDeviceAccountKey("&PASSWORD&");
        screen().verifySignedInHome(value(HOME_TILE_KEY), value(emailKey), value(passwordKey), value("&OTP&"));
    }

    /**
     * The blood sugar scenario's Home screen. The account keys follow the
     * running device exactly like the blood pressure scenario's.
     */
    @Given("I am on the signed-in MMH Home screen for blood sugar values")
    public void iAmOnTheSignedInHomeScreenForBloodSugar() {
        ensureSignedInAsExpectedAccount();
        String emailKey = demoScreenContainer.loginScreen.resolveDeviceAccountKey("&EMAIL&");
        String passwordKey = demoScreenContainer.loginScreen.resolveDeviceAccountKey("&PASSWORD&");
        screen().verifySignedInHome(value(HOME_TILE_KEY), value(emailKey), value(passwordKey), value("&OTP&"));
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

    /**
     * HP-HI-01.07 (Depression form): completes a questionnaire whose pages
     * stop publishing their question and answer texts to the accessibility
     * tree and whose answer rows move with each question, by answering
     * through the page's own published text when available and otherwise
     * through rows located from the rendered page, with every answer proven
     * through the running score. Binds the depression scenario to the
     * drawn-row questionnaire method; the GAD-7 scenario keeps its own step.
     */
    @When("I complete the depression add value form {string} by answering {string} to every question scoring {string} over {string} questions")
    public void iCompleteTheDepressionAddValueFormByAnswering(String formTitleKey, String answerKey,
                                                              String scoreKey, String questionsKey) {
        Assert.assertNotNull(indicator, "The health indicator was not opened before adding a value");
        int questions = Integer.parseInt(value(questionsKey));
        Assert.assertTrue(questions > 0, "The questionnaire must have at least one question");
        screen().answerDrawnQuestionnaire(value(formTitleKey), value(answerKey), value(scoreKey), questions);
    }

    /**
     * Completes the Drinking Survey add form — the WHO AUDIT questionnaire
     * (probe-confirmed hi0108-probe1: ten pages, one question per page, whose
     * option texts publish only on the first two pages). The AUDIT questions
     * do not share one answer caption (its frequency questions are answered
     * "Never", its quantity question "1 or 2" and its last two questions
     * "No"), so the answers come from one workbook key as an ordered
     * semicolon-separated list, one caption per question in question order.
     * The pages that stop publishing their texts are answered through the
     * live-proven drawn-row registration of HP-HI-01.07, and every answer
     * and page advance is proven through the running score and the drawn
     * question ink.
     */
    @When("I complete the drinking survey form {string} by answering the ordered list {string} scoring {string}")
    public void iCompleteTheDrinkingSurveyForm(String formTitleKey, String answersKey, String scoreKey) {
        Assert.assertNotNull(indicator, "The health indicator was not opened before adding a value");
        List<String> answers = new ArrayList<>();
        for (String answer : value(answersKey).split(";")) {
            String trimmed = answer.trim();
            Assert.assertFalse(trimmed.isEmpty(), "The drinking survey answer list holds an empty answer for question "
                    + (answers.size() + 1));
            answers.add(trimmed);
        }
        Assert.assertFalse(answers.isEmpty(), "The drinking survey answer list is empty");
        screen().answerDrinkingSurvey(value(formTitleKey), answers, value(scoreKey));
    }

    /**
     * Saves one blood pressure value (systolic over diastolic) and marks the
     * entry with this run's note: the workbook prefix plus a generated run id,
     * which keeps the run's record identifiable next to any earlier run's
     * entries.
     */
    @When("I add the health indicator blood pressure systolic {string} diastolic {string} with an automation note")
    public void iAddTheHealthIndicatorBloodPressure(String systolicKey, String diastolicKey) {
        Assert.assertNotNull(indicator, "The health indicator was not opened before adding a value");
        bloodPressureNote = value(BP_NOTE_PREFIX_KEY) + noteRunId();
        screen().addBloodPressureValue(indicator, value(BP_FORM_TITLE_KEY),
                value(systolicKey), value(diastolicKey), bloodPressureNote);
    }

    /**
     * Asserts the run's saved blood pressure entry: the value and unit are
     * checked together with the note this run generated, so an earlier run's
     * record can never satisfy the assertion.
     */
    @Then("the newest health indicator entry shows value {string} unit {string} and the automation note")
    public void theNewestHealthIndicatorEntryShowsTheAutomationNote(String valueKey, String unitKey) {
        Assert.assertNotNull(bloodPressureNote, "No blood pressure automation note was generated in this run");
        screen().verifyNewestEntry(value(valueKey), value(unitKey), bloodPressureNote);
    }

    /**
     * Asserts the filtered list no longer shows this run's blood pressure
     * entry, which is the expected outcome outside My Entries.
     */
    @Then("the new health indicator entry is not listed with the automation note")
    public void theNewHealthIndicatorEntryIsNotListedWithTheAutomationNote() {
        Assert.assertNotNull(bloodPressureNote, "No blood pressure automation note was generated in this run");
        screen().verifyNewEntryNotListed(bloodPressureNote);
    }

    /**
     * Saves one blood sugar value and marks the entry with this run's note:
     * the workbook prefix plus a generated run id, which keeps the run's
     * record identifiable next to any earlier run's entries.
     *
     * <p>The blood sugar form carries a "Select Comments" radio group (probe 2,
     * hi0106p2-form-s1.xml), so the run's note goes through the comment option
     * the form reveals a comment field for — the same generic add flow the
     * alcohol scenario uses live.</p>
     */
    @When("I add the health indicator blood sugar {string} with an automation note")
    public void iAddTheHealthIndicatorBloodSugar(String valueKey) {
        Assert.assertNotNull(indicator, "The health indicator was not opened before adding a value");
        bloodSugarNote = value(BS_NOTE_PREFIX_KEY) + noteRunId();
        screen().addValue(indicator, value(BS_FORM_TITLE_KEY), value(valueKey), bloodSugarNote,
                value(COMMENT_OPTION_KEY));
    }

    /**
     * Asserts the run's saved blood sugar entry: the value and unit are
     * checked together with the note this run generated, so an earlier run's
     * record can never satisfy the assertion.
     */
    @Then("the newest blood sugar entry shows value {string} unit {string} and the automation note")
    public void theNewestBloodSugarEntryShowsTheAutomationNote(String valueKey, String unitKey) {
        Assert.assertNotNull(bloodSugarNote, "No blood sugar automation note was generated in this run");
        screen().verifyNewestEntry(value(valueKey), value(unitKey), bloodSugarNote);
    }

    /**
     * Asserts the filtered list no longer shows this run's blood sugar
     * entry, which is the expected outcome outside My Entries.
     */
    @Then("the new blood sugar entry is not listed with the automation note")
    public void theNewBloodSugarEntryIsNotListedWithTheAutomationNote() {
        Assert.assertNotNull(bloodSugarNote, "No blood sugar automation note was generated in this run");
        screen().verifyNewEntryNotListed(bloodSugarNote);
    }

    /**
     * Saves one value on any value-form indicator whose Add form is one value
     * field plus the "Select Comments" radio group (HP-HI-01.10's HDL and any
     * later sibling): the indicator, its form title and the run's note prefix
     * are all passed in, and the screen method is the shared value-form add
     * flow the alcohol and blood sugar scenarios use. The note is the
     * workbook prefix plus a generated run id, so the saved entry stays
     * identifiable next to any earlier run's entries.
     */
    @When("I add the health indicator value {string} with form {string} and automation note prefix {string}")
    public void iAddTheHealthIndicatorValueWithNotePrefix(String valueKey, String formTitleKey, String notePrefixKey) {
        Assert.assertNotNull(indicator, "The health indicator was not opened before adding a value");
        valueFormNote = value(notePrefixKey) + noteRunId();
        screen().addValue(indicator, value(formTitleKey), value(valueKey), valueFormNote,
                value(COMMENT_OPTION_KEY));
    }

    /**
     * Asserts the run's saved value-form entry: the value and unit are checked
     * together with the note this run generated, so an earlier run's record
     * can never satisfy the assertion.
     */
    @Then("the newest health indicator entry shows value {string} unit {string} and the run's automation note")
    public void theNewestHealthIndicatorEntryShowsTheRunAutomationNote(String valueKey, String unitKey) {
        Assert.assertNotNull(valueFormNote, "No automation note was generated in this run");
        screen().verifyNewestEntry(value(valueKey), value(unitKey), valueFormNote);
    }

    /**
     * Asserts the filtered list no longer shows this run's value-form entry,
     * which is the expected outcome outside My Entries.
     */
    @Then("the new health indicator entry is not listed with the run's automation note")
    public void theNewHealthIndicatorEntryIsNotListedWithTheRunAutomationNote() {
        Assert.assertNotNull(valueFormNote, "No automation note was generated in this run");
        screen().verifyNewEntryNotListed(valueFormNote);
    }

    /**
     * Saves one value on a value-form indicator whose Add form carries a plain
     * Comments field instead of the "Select Comments" radio group (HP-HI-01.11's
     * Height form and any later sibling, such as Weight or Waist Size): the
     * note goes straight into that field through the shared plain-comment add
     * flow. The step writes the same run note field the value-form assertions
     * use, so the run's entry is checked with the existing value/unit/run-note
     * and not-listed steps. The note is the workbook prefix plus a generated
     * run id, so the saved entry stays identifiable next to earlier runs'.
     */
    @When("I add the health indicator value {string} with form {string} and a plain comments automation note prefix {string}")
    public void iAddTheHealthIndicatorValueWithPlainCommentNotePrefix(String valueKey, String formTitleKey,
                                                                      String notePrefixKey) {
        Assert.assertNotNull(indicator, "The health indicator was not opened before adding a value");
        valueFormNote = value(notePrefixKey) + noteRunId();
        screen().addValueWithPlainComment(indicator, value(formTitleKey), value(valueKey), valueFormNote);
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

    /**
     * A compact run id for the blood pressure note: the second-resolution
     * timestamp keeps each run's note unique while staying well inside the
     * comment length the form accepts.
     */
    private String noteRunId() {
        return new SimpleDateFormat("yyyyMMddHHmmss", Locale.ROOT).format(new Date());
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
