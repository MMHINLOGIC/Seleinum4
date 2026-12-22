package Daily_Health_Check.stepDefinitions;

import Daily_Health_Check.ProdDemoPageContainer;
import cap.helpers.Constants;
import cap.utilities.TestDataUtil;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.List;

import static cap.utilities.SharedDriver.strExecutionID;


public class ProdWebSteps {

    private ProdDemoPageContainer prodDemoPageContainer;

    public ProdWebSteps(ProdDemoPageContainer prodDemoPageContainer) {

        this.prodDemoPageContainer = prodDemoPageContainer;
    }


    @And("I navigate to the {string}Allergies page")
    public void iNavigateToTheAllergiesPage(String strHealthCenter) {
        prodDemoPageContainer.prodhomePage.clickMyHealthRecordsOptionFromMenuAllergies(strHealthCenter);

    }

    @When("I navigate to the {string}Immunisations page")
    public void iNavigateToTheImmunisationsPage(String strHealthCenter) {
        prodDemoPageContainer.prodhomePage.clickMyHealthRecordsOptionFromMenuAllergies(strHealthCenter);
    }

    @And("I navigate to the {string} Conditions page")
    public void iNavigateToTheConditionsPage(String strHealthCenter) {
        prodDemoPageContainer.prodhomePage.clickMyHealthRecordsOptionFromMenuAllergies(strHealthCenter);

    }

    @Then("I navigate to the {string}Clinic Notes page")
    public void iNavigateToTheClinicNotesPage(String strHealthCenter) {
        Assert.assertTrue(prodDemoPageContainer.prodhomePage.clickMyHealthRecordsOptionFromMenuAllergies(strHealthCenter));
    }

    @And("I navigate to the {string} Lab Results page")
    public void iNavigateToTheLabResultsPage(String strHealthCenter) {
        Assert.assertTrue(prodDemoPageContainer.prodhomePage.clickMyHealthRecordsOptionFromMenuAllergies(strHealthCenter));
    }

    @And("I navigate to the {string} Health Summary")
    public void iNavigateToTheHealthSummary(String strHealthCenter) {
        Assert.assertTrue(prodDemoPageContainer.prodhomePage.clickMyHealthRecordsOptionFromMenuAllergies(strHealthCenter));
    }

    @And("I navigate to the {string} Recalls page")
    public void iNavigateToTheRecallsPage(String strHealthCenter) {
        Assert.assertTrue(prodDemoPageContainer.prodhomePage.clickMyHealthRecordsOptionFromMenuAllergies(strHealthCenter));
    }


    @Given("As a user I am on MMH Vone login Page")
    public void asAUserIAmOnMMHVoneLoginPage() {
        prodDemoPageContainer.prodhomePage.visitV1Url();
        Assert.assertTrue(prodDemoPageContainer.prodhomePage.clickBetaLoginButton());

    }

    @Given("As a user I am on MMH V{int} login Page")
    public void asAUserIAmOnMMHVLoginPage() {


    }

    @When("I click Login button")
    public void iClickLoginButton() {
        prodDemoPageContainer.prodhomePage.clickV1SignInButton();

    }

    @Then("I should see user successfully logs in to the MMH Provider Portal Dashboard Page")
    public void iShouldSeeUserSuccessfullyLogsInToTheMMHProviderPortalDashboardPage() {
        Assert.assertTrue(prodDemoPageContainer.prodhomePage.clickDashBoard());
        Assert.assertTrue(prodDemoPageContainer.prodhomePage.verifyHomePageOfMMHPortal());
        Assert.assertTrue(prodDemoPageContainer.prodhomePage.doctorLogOut());


    }

    @Given("As a user I am on MMH Beating the Blues login Page")
    public void asAUserIAmOnMMHBeatingTheBluesLoginPage() {
        prodDemoPageContainer.prodhomePage.visitBTBUrl();
//        Assert.assertTrue(prodDemoPageContainer.prodhomePage.verifyBTBLoginPage());

    }

    @Then("I should see user successfully logs in to the MMH BTB Dashboard Page")
    public void iShouldSeeUserSuccessfullyLogsInToTheMMHBTBDashboardPage() {
        Assert.assertTrue(prodDemoPageContainer.prodhomePage.VerifyBTBhomePage());
//        Assert.assertTrue(prodDemoPageContainer.prodhomePage.verifyHomePageOfMMHPortal());
//        Assert.assertTrue(prodDemoPageContainer.prodhomePage.doctorLogOut());

    }

    @Given("As a user I am on MMH Health Marketplace login Page")
    public void asAUserIAmOnMMHHealthMarketplaceLoginPage() {
        prodDemoPageContainer.prodhomePage.visitMarketUrl();

    }


    @Given("As a user I am on MMH Seek My Health login Page")
    public void asAUserIAmOnMMHSeekMyHealthLoginPage() {

        prodDemoPageContainer.prodhomePage.visitSeekMyHealthUrl();
        Assert.assertTrue(prodDemoPageContainer.prodhomePage.verifySeekMyHealthLoginPage());

    }


    @And("I Navigate to Help and Support Module Page")
    public void iNavigateToHelpAndSupportModulePage() {
        // 23 Dec 2026: the results were ignored, so the step passed even when nothing on Help & Support ran.
        Assert.assertTrue(prodDemoPageContainer.prodhomePage.clickHelpandSupport(), "Help & Support page not shown");
        Assert.assertTrue(prodDemoPageContainer.prodhomePage.clickHelpwithManageMyHealth(), "Help with Manage My Health / Virtual Assistant not shown");
        Assert.assertTrue(prodDemoPageContainer.prodhomePage.verifychatbot(), "Chat bot greeting not shown");


    }

    @And("I Navigate to SeekMyHealth Page")
    public void iNavigateToSeekMyHealthPage() {
        Assert.assertTrue(prodDemoPageContainer.prodhomePage.ClickSeekMyHealth());
        Assert.assertTrue(prodDemoPageContainer.prodhomePage.verifySeekMyHealthLoginPage());
    }

    @And("I Navigate to MarketPlace Page")
    public void iNavigateToMarketPlacePage() {
//        Assert.assertTrue(prodDemoPageContainer.prodhomePage.ClickMarketPlace());   // commented out 22 Dec 2026 (user)
//        Assert.assertTrue(prodDemoPageContainer.prodhomePage.verifyMarketLoginPage());


    }

    @And("I Navigate to BTB Page")
    public void iNavigateToBTBPage() {
//        Assert.assertTrue(prodDemoPageContainer.prodhomePage.ClickBeatingtheBluesPlace());
//        Assert.assertTrue(prodDemoPageContainer.prodhomePage.VerifyBTBhomePage());
//        Assert.assertTrue(prodDemoPageContainer.prodhomePage.verifyHomePageOfMMHPortal());


    }


    @When("Verify Easy Booking Appointment Booking Page")
    public void verifyEasyBookingAppointmentBookingPage() {

        Assert.assertTrue(prodDemoPageContainer.prodhomePage.VerifyEasyBookingAppointmentsPage());
    }

    @Then("I should see user successfully logs in to the MMH VOne Portal Dashboard Page")
    public void iShouldSeeUserSuccessfullyLogsInToTheMMHVOnePortalDashboardPage() {


    }

    // Added 22 Dec 2026: Common_Logins TC-002 - after login verify the Dashboard, log out and verify the logout popup.
    @And("I verify the Dashboard is displayed after login")
    public void iVerifyTheDashboardIsDisplayedAfterLogin() {
        Assert.assertTrue(prodDemoPageContainer.prodhomePage.verifyPatientDashboardAfterLogin(), "Dashboard not displayed after login");
    }

    @And("I click Logout button and verify the successfully logged out popup")
    public void iClickLogoutButtonAndVerifyTheSuccessfullyLoggedOutPopup() {
        Assert.assertTrue(prodDemoPageContainer.prodhomePage.clickLogoutAndVerifyLogoutPopup(), "Successfully logged out popup not displayed");
    }
}


  















