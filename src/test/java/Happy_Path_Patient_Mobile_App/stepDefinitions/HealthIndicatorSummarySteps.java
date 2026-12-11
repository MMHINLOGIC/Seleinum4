package Happy_Path_Patient_Mobile_App.stepDefinitions;

import Happy_Path_Patient_Mobile_App.DemoScreenContainer;
import Happy_Path_Patient_Mobile_App.screens.HealthIndicatorsSummaryScreen;
import cap.utilities.TestDataUtil;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.List;

/**
 * Health Indicators summary scenario for stage 15 (HP-HI-01.01).
 *
 * <p>The MMH Android build has no "All / Active / Inactive" tabs; it groups
 * indicators by category and the summary exposes period filters, an Entry Type
 * filter and a line/bar chart toggle. Those real controls are driven here, and
 * every visible value comes from the mobile test-data workbook through
 * {@code &KEY&} placeholders. The case is read-only (PMS data is not changed).</p>
 */
public class HealthIndicatorSummarySteps {

    private final DemoScreenContainer demoScreenContainer;
    private HealthIndicatorsSummaryScreen summaryScreen;
    private List<String> categories;

    public HealthIndicatorSummarySteps(DemoScreenContainer demoScreenContainer) {
        this.demoScreenContainer = demoScreenContainer;
    }

    @Given("I am on the signed-in MMH Home screen for health indicators")
    public void iAmOnTheSignedInHomeScreenForHealthIndicators() {
        // The shared first step (LoginScreen.ensureSignedInAsExpectedAccount*)
        // settles the signed-in Home state — skipping the sign-in when the
        // expected account is already signed in — before the screen's own Home
        // verification runs unchanged below.
        demoScreenContainer.loginScreen.ensureSignedInAsExpectedAccountFromTestData();
        screen().verifySignedInHome();
    }

    @When("I open My Health Indicators from the Home screen showing categories {string}")
    public void iOpenMyHealthIndicatorsFromTheHomeScreen(String categoriesKey) {
        categories = listValue(categoriesKey);
        screen().openHealthIndicators(categories);
    }

    @Then("the Health Indicators screen lists the categories {string}")
    public void theHealthIndicatorsScreenListsTheCategories(String categoriesKey) {
        List<String> expected = listValue(categoriesKey);
        if (!expected.equals(categories)) {
            categories = expected;
        }
        screen().verifyCategories(categories);
    }

    @When("I open the {string} category and view the {string} summary")
    public void iOpenTheCategoryAndViewTheSummary(String categoryKey, String indicatorKey) {
        screen().openCategorySummary(value(categoryKey), value(indicatorKey));
    }

    @Then("the indicator summary verifies the {string} filters, {string} entry filter and line and bar chart")
    public void theIndicatorSummaryVerifiesTheFilters(String periodsKey, String entryTypeKey) {
        screen().verifySummaryFilters(listValue(periodsKey), value(entryTypeKey));
    }

    /**
     * Stage-15 graph checks are excluded per user decision f187: the scenario
     * now verifies only the Entry Type filter through the step below. The
     * combined filters-plus-chart step definition above is kept unused for
     * now, as are the screen's chart methods, per the lead's instruction.
     */
    @Then("the indicator summary verifies the {string} entry filter")
    public void theIndicatorSummaryVerifiesTheEntryFilter(String entryTypeKey) {
        screen().verifySummaryEntryFilter(value(entryTypeKey));
    }

    private HealthIndicatorsSummaryScreen screen() {
        if (summaryScreen == null) {
            summaryScreen = new HealthIndicatorsSummaryScreen(DemoScreenContainer.getMobileDriver());
        }
        return summaryScreen;
    }

    private String value(String key) {
        Assert.assertTrue(key != null && key.matches("&[A-Z0-9_]+&"), "Expected a mobile test-data key");
        String resolved = TestDataUtil.getValue(key);
        Assert.assertTrue(resolved != null && !resolved.trim().isEmpty() && !key.equals(resolved)
                        && !key.substring(1, key.length() - 1).equals(resolved),
                "Missing mobile test data for " + key);
        return resolved.trim();
    }

    private List<String> listValue(String key) {
        Assert.assertTrue(key != null && key.matches("&[A-Z0-9_]+&"), "Expected a mobile test-data key");
        List<String> values = TestDataUtil.getListOfValue(key);
        Assert.assertFalse(values.isEmpty(), "Missing mobile test data for " + key);
        for (String value : values) {
            Assert.assertTrue(value != null && !value.trim().isEmpty()
                            && !key.substring(1, key.length() - 1).equals(value),
                    "Missing mobile test data for " + key);
        }
        return values;
    }
}
