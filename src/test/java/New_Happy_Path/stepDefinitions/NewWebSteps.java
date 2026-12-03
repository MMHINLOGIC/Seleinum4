package New_Happy_Path.stepDefinitions;

import New_Happy_Path.NewPageContainer;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class NewWebSteps {

    private NewPageContainer newPageContainer;

    public NewWebSteps(NewPageContainer newPageContainer) {

        this.newPageContainer = newPageContainer;
    }




    // Simple Mode Testcase Web Steps


    @When("the patient enables Simple Mode from Profile")
    public void patientEnablesSimpleModeFromProfile() {
        Assert.assertTrue(newPageContainer.simpleMode.setSimpleMode(true));
    }

    @When("the patient disables Simple Mode from Profile")
    public void patientDisablesSimpleModeFromProfile() {
        Assert.assertTrue(newPageContainer.simpleMode.setSimpleMode(false));
    }

    @Then("the Simple Mode dashboard and its four main actions are displayed")
    public void simpleModeDashboardAndActionsAreDisplayed() {
        Assert.assertTrue(newPageContainer.simpleMode.verifyDashboardActions());
    }

    @When("the patient opens and returns from the Simple Mode action {string}")
    public void patientOpensAndReturnsFromSimpleModeAction(String action) {
        Assert.assertTrue(newPageContainer.simpleMode.openActionAndReturn(action));
    }

    @Then("the Simple Mode dashboard shows Get help & support and recent activity")
    public void simpleModeDashboardShowsSupportAndRecentActivity() {
        Assert.assertTrue(newPageContainer.simpleMode.verifySupportAndRecentActivity());
    }

    @When("the patient opens Get help & support in Simple Mode")
    public void patientOpensGetHelpAndSupportInSimpleMode() {
        Assert.assertTrue(newPageContainer.simpleMode.openSupport());
    }

    @Then("the support page opens and the patient can return to the Simple Mode dashboard")
    public void supportPageOpensAndPatientReturnsToSimpleModeDashboard() {
        Assert.assertTrue(newPageContainer.simpleMode.returnToDashboard());
    }

    @When("the patient opens Other features in Simple Mode")
    public void patientOpensOtherFeaturesInSimpleMode() {
        Assert.assertTrue(newPageContainer.simpleMode.openOtherFeatures());
    }

    @Then("the standard menu is reachable from Simple Mode")
    public void standardMenuIsReachableFromSimpleMode() {
        Assert.assertTrue(newPageContainer.simpleMode.verifyStandardMenuIsReachable());
    }

    @When("the patient navigates to the dashboard and verifies Simple Mode remains enabled")
    public void patientNavigatesToDashboardAndVerifiesSimpleModeRemainsEnabled() {
        Assert.assertTrue(newPageContainer.simpleMode.verifyModePersistsAfterDashboardNavigation());
    }

    @Then("the standard dashboard is displayed")
    public void standardDashboardIsDisplayed() {
        Assert.assertTrue(newPageContainer.simpleMode.verifyStandardDashboard());
    }

}
