package Happy_Path_Patient_Mobile_App.stepDefinitions;

import Happy_Path_Patient_Mobile_App.DemoScreenContainer;
import Happy_Path_Patient_Mobile_App.screens.HelpSupportFooterScreen;
import cap.utilities.TestDataUtil;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

/**
 * Footer-link scenarios for stage 19 (HP-HS-03.04 to HP-HS-03.08).
 *
 * <p>Every caption, URL and the copyright notice come from the mobile test-data
 * workbook through {@code &KEY&} placeholders, so the feature file holds no
 * literal page content.</p>
 */
public class HelpSupportFooterSteps {

    private static final String PAGE_URL_KEY = "&HP_HS_FOOTER_PAGE_URL&";

    private final DemoScreenContainer demoScreenContainer;
    private HelpSupportFooterScreen footerScreen;
    private boolean footerPageOpen;

    public HelpSupportFooterSteps(DemoScreenContainer demoScreenContainer) {
        this.demoScreenContainer = demoScreenContainer;
    }

    @Given("I am on the signed-in MMH Home screen for the Help and Support footer")
    public void iAmOnTheSignedInHomeScreen() {
        // The shared first step (LoginScreen.ensureSignedInAsExpectedAccount*)
        // settles the signed-in Home state — skipping the sign-in when the
        // expected account is already signed in — before the screen's own Home
        // verification runs unchanged below.
        demoScreenContainer.loginScreen.ensureSignedInAsExpectedAccountFromTestData();
        footer().verifySignedInHome();
    }

    @When("I open the Help and Support page footer")
    public void iOpenTheHelpAndSupportPageFooter() {
        openFooterPage();
    }

    @When("I open the footer link {string}")
    public void iOpenTheFooterLink(String labelKey) {
        openFooterPage();
        footer().openFooterLink(value(labelKey));
    }

    @When("I follow the link {string} on the open page")
    public void iFollowTheLinkOnTheOpenPage(String labelKey) {
        footer().followLinkOnOpenPage(value(labelKey));
    }

    @Then("Chrome shows the footer destination {string}")
    public void chromeShowsTheFooterDestination(String urlKey) {
        footer().verifyChromeDestination(value(urlKey));
    }

    @Then("the Help and Support footer lists the link {string}")
    public void theHelpAndSupportFooterListsTheLink(String labelKey) {
        footer().verifyFooterListsLink(value(labelKey));
    }

    @Then("the Help and Support footer shows the copyright notice {string}")
    public void theHelpAndSupportFooterShowsTheCopyrightNotice(String textKey) {
        footer().verifyFooterCopyrightNotice(value(textKey));
    }

    private void openFooterPage() {
        if (!footerPageOpen) {
            footer().openHelpAndSupportPage(value(PAGE_URL_KEY));
            footerPageOpen = true;
        }
    }

    private HelpSupportFooterScreen footer() {
        if (footerScreen == null) {
            footerScreen = new HelpSupportFooterScreen(DemoScreenContainer.getMobileDriver());
        }
        return footerScreen;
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
