package Happy_Path_Patient_Mobile_App.stepDefinitions;

import Happy_Path_Patient_Mobile_App.DemoScreenContainer;
import Happy_Path_Patient_Mobile_App.screens.HealthIndicatorsValueScreen;
import cap.utilities.TestDataUtil;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.Arrays;
import java.util.List;

/**
 * Health Indicators value scenarios for stage 15 (HP-HI-01.02 and HP-HI-01.03).
 *
 * <p>Captions, the added value and the comment come from the mobile test-data
 * workbook through {@code &KEY&} placeholders, so the feature file holds no
 * literal page content. Each scenario writes a single value on UAT and never
 * changes or deletes the entries that already exist on the account.</p>
 */
public class HealthIndicatorValueSteps {

    private static final String HOME_TILE_KEY = "&HP_HI_TILE&";
    private static final String FIRST_CATEGORY_KEY = "&HP_HI_FIRST_CATEGORY&";
    private static final String COMMENT_OPTION_KEY = "&HP_HI_COMMENT_OPTION&";
    private static final String PERIOD_30_KEY = "&HP_HI_GRAPH_PERIOD_30&";
    private static final String PERIOD_90_KEY = "&HP_HI_GRAPH_PERIOD_90&";
    private static final String PERIOD_YEAR_KEY = "&HP_HI_GRAPH_PERIOD_1YEAR&";

    private final DemoScreenContainer demoScreenContainer;
    private HealthIndicatorsValueScreen indicatorsScreen;
    private String indicator;

    public HealthIndicatorValueSteps(DemoScreenContainer demoScreenContainer) {
        this.demoScreenContainer = demoScreenContainer;
    }

    @Given("I am on the signed-in MMH Home screen for health indicator values")
    public void iAmOnTheSignedInHomeScreen() {
        screen().verifySignedInHome(value(HOME_TILE_KEY));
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
        screen().addValue(indicator, value(valueKey), value(commentKey), value(COMMENT_OPTION_KEY));
    }

    @When("I show the health indicator entries for entry type {string}")
    public void iShowTheHealthIndicatorEntriesFor(String entryTypeKey) {
        screen().showEntriesFor(value(entryTypeKey));
    }

    @Then("the newest health indicator entry shows value {string} unit {string} and comment {string}")
    public void theNewestHealthIndicatorEntryShows(String valueKey, String unitKey, String commentKey) {
        screen().verifyNewestEntry(value(valueKey), value(unitKey), value(commentKey));
    }

    @Then("the new health indicator entry is not listed with comment {string}")
    public void theNewHealthIndicatorEntryIsNotListed(String commentKey) {
        screen().verifyNewEntryNotListed(value(commentKey));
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
            indicatorsScreen = new HealthIndicatorsValueScreen(DemoScreenContainer.getMobileDriver());
        }
        return indicatorsScreen;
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
