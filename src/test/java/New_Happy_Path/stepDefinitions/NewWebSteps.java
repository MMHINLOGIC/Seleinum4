package New_Happy_Path.stepDefinitions;

import New_Happy_Path.NewPageContainer;
import cap.utilities.TestDataUtil;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class NewWebSteps {

    private NewPageContainer newPageContainer;

    public NewWebSteps(NewPageContainer newPageContainer) {

        this.newPageContainer = newPageContainer;
    }




    // Simple Mode Testcase Web Steps (HP-DSH-03)


    @Given("the patient is on the standard dashboard")
    public void patientIsOnTheStandardDashboard() {
        Assert.assertTrue(newPageContainer.simpleMode.navigateToStandardDashboard());
    }

    @When("the patient turns on Simple Mode from the Dashboard")
    public void patientTurnsOnSimpleModeFromTheDashboard() {
        Assert.assertTrue(newPageContainer.simpleMode.setSimpleModeFromDashboard(true));
    }

    @When("the patient turns off Simple Mode from the Dashboard")
    public void patientTurnsOffSimpleModeFromTheDashboard() {
        Assert.assertTrue(newPageContainer.simpleMode.setSimpleModeFromDashboard(false));
    }

    @When("the patient turns on Simple Mode from Profile")
    public void patientTurnsOnSimpleModeFromProfile() {
        Assert.assertTrue(newPageContainer.simpleMode.setSimpleModeFromProfile(true));
    }

    @When("the patient turns off Simple Mode from Profile")
    public void patientTurnsOffSimpleModeFromProfile() {
        Assert.assertTrue(newPageContainer.simpleMode.setSimpleModeFromProfile(false));
    }

    @When("the patient goes to the Dashboard from the menu")
    public void patientGoesToTheDashboardFromTheMenu() {
        Assert.assertTrue(newPageContainer.simpleMode.navigateToDashboardFromMenu());
    }

    @Then("the Simple Mode dashboard shows the four main actions {string}")
    public void simpleModeDashboardShowsTheFourMainActions(String strActions) {
        Assert.assertTrue(newPageContainer.simpleMode.verifySimpleModeDashboard(TestDataUtil.getListOfValue(strActions)));
    }

    @Then("each Simple Mode action opens the right page and returns to the Simple Mode dashboard")
    public void eachSimpleModeActionOpensTheRightPage(DataTable dataTable) {
        List<String> lstAllActions = new ArrayList<>();
        for (Map<String, String> row : dataTable.asMaps()) {
            String strAction = TestDataUtil.getValue(row.get("Action"));
            lstAllActions.add(strAction);
            Assert.assertTrue(newPageContainer.simpleMode.openAction(strAction, TestDataUtil.getValue(row.get("URL Path"))),
                    "Simple Mode action did not open the expected page: " + strAction);
            Assert.assertTrue(newPageContainer.simpleMode.navigateToDashboardFromMenu());
            Assert.assertTrue(newPageContainer.simpleMode.verifySimpleModeDashboard(lstAllActions),
                    "Simple Mode dashboard not shown after returning from: " + strAction);
        }
    }

    @Then("the Simple Mode dashboard shows Get help & support and up to two recent activities")
    public void simpleModeDashboardShowsSupportAndRecentActivities() {
        Assert.assertTrue(newPageContainer.simpleMode.verifySupportAndRecentActivity());
    }

    @Then("the standard menu {string} is reachable from Simple Mode")
    public void standardMenuIsReachableFromSimpleMode(String strMenuItems) {
        Assert.assertTrue(newPageContainer.simpleMode.verifyStandardMenuReachable(TestDataUtil.getListOfValue(strMenuItems)));
    }

    @Then("the standard dashboard is displayed")
    public void standardDashboardIsDisplayed() {
        Assert.assertTrue(newPageContainer.simpleMode.verifyStandardDashboard());
    }

    @When("the patient opens the {string} card in Recent activity and lands on a page with URL containing {string}")
    public void patientOpensTheRecentActivityCard(String strActivity, String strUrlPath) {
        Assert.assertTrue(newPageContainer.simpleMode.openRecentActivityCard(
                TestDataUtil.getValue(strActivity), TestDataUtil.getValue(strUrlPath)));
    }

    @When("the patient opens Get help & support and the support page with URL containing {string} opens")
    public void patientOpensGetHelpAndSupport(String strSupportUrl) {
        Assert.assertTrue(newPageContainer.simpleMode.openGetHelpAndSupport(TestDataUtil.getValue(strSupportUrl)));
    }

    @Then("the patient closes the support page and is back on the Simple Mode dashboard")
    public void patientClosesTheSupportPage() {
        Assert.assertTrue(newPageContainer.simpleMode.closeSupportTab());
    }


    // Appointment Fees Testcase Web Steps (HP-APT-04)
    // Booking data list order: Health centre; Appointment is for; Reason; Find option; Service category;
    // Service; Location; Provider; Date token; Appointment type; Additional requirement


    private int inPaymentRecordsBeforeBooking;

    @Given("the patient notes the number of records in My Payments")
    public void patientNotesTheNumberOfRecordsInMyPayments() {
        inPaymentRecordsBeforeBooking = newPageContainer.appointmentFees.getPaymentRecordCount();
    }

    @When("the patient books the zero fee service appointment {string} up to the Confirm step")
    public void patientBooksTheZeroFeeServiceAppointmentUpToTheConfirmStep(String strBookingData) {
        List<String> lstBooking = TestDataUtil.getListOfValue(strBookingData);
        Assert.assertTrue(newPageContainer.appointmentFees.enterAppointmentDetails(lstBooking.get(1), lstBooking.get(2), lstBooking.get(10)),
                "Details step could not be completed");
        Assert.assertTrue(newPageContainer.appointmentFees.selectService(lstBooking.get(4), lstBooking.get(5)));
        Assert.assertTrue(newPageContainer.appointmentFees.selectFindOption(lstBooking.get(3)));
        Assert.assertTrue(newPageContainer.appointmentFees.verifyLocation(lstBooking.get(6)),
                "Expected location not offered: " + lstBooking.get(6));
        Assert.assertTrue(newPageContainer.appointmentFees.selectAvailableDate(lstBooking.get(8)));
        Assert.assertTrue(newPageContainer.appointmentFees.selectAppointmentTypeAndFirstSlot(lstBooking.get(9)),
                "Confirm step not reached");
    }

    @Then("the Confirm step shows no fee and no payment option for {string}")
    public void confirmStepShowsNoFeeAndNoPaymentOption(String strBookingData) {
        List<String> lstBooking = TestDataUtil.getListOfValue(strBookingData);
        Assert.assertTrue(newPageContainer.appointmentFees.verifyConfirmStepHasNoFee(lstBooking.get(5), lstBooking.get(6)));
    }

    @When("the patient accepts the Terms & Conditions and confirms the booking")
    public void patientAcceptsTheTermsAndConditionsAndConfirmsTheBooking() {
        Assert.assertTrue(newPageContainer.appointmentFees.acceptTermsAndConfirmBooking());
    }

    @Then("the appointment is confirmed without a payment step")
    public void appointmentIsConfirmedWithoutAPaymentStep() {
        Assert.assertTrue(newPageContainer.appointmentFees.verifyBookingConfirmedWithoutPayment());
    }

    @Then("no new payment is recorded in My Payments")
    public void noNewPaymentIsRecordedInMyPayments() {
        Assert.assertEquals(newPageContainer.appointmentFees.getPaymentRecordCount(), inPaymentRecordsBeforeBooking,
                "A payment was recorded for a zero fee appointment");
    }


    // Global Search Testcase Web Steps (HP-DSH-04)


    @Given("the logged-in patient has the header Global Search available")
    public void loggedInPatientHasTheHeaderGlobalSearchAvailable() {
        Assert.assertTrue(newPageContainer.globalSearch.verifyGlobalSearchDisplayed());
    }

    @When("the patient searches {string} in the header Global Search")
    public void patientSearchesInTheHeaderGlobalSearch(String strSearchText) {
        Assert.assertTrue(newPageContainer.globalSearch.searchFor(TestDataUtil.getValue(strSearchText)));
    }

    @Then("the Global Search results show {string}")
    public void globalSearchResultsShow(String strResultTitle) {
        Assert.assertTrue(newPageContainer.globalSearch.verifySearchResultDisplayed(TestDataUtil.getValue(strResultTitle)));
    }

    @When("the patient selects {string} from the Global Search results")
    public void patientSelectsFromTheGlobalSearchResults(String strResultTitle) {
        Assert.assertTrue(newPageContainer.globalSearch.selectSearchResult(TestDataUtil.getValue(strResultTitle)));
    }

    @Then("the patient is navigated to the {string} page with URL containing {string}")
    public void patientIsNavigatedToThePage(String strPageHeading, String strUrlPath) {
        Assert.assertTrue(newPageContainer.globalSearch.verifyNavigatedToPage(
                TestDataUtil.getValue(strPageHeading), TestDataUtil.getValue(strUrlPath)));
    }

    @When("the patient clears the Global Search using the X icon")
    public void patientClearsTheGlobalSearchUsingTheXIcon() {
        Assert.assertTrue(newPageContainer.globalSearch.clearSearch());
    }

    @Then("the Global Search text is cleared")
    public void globalSearchTextIsCleared() {
        Assert.assertTrue(newPageContainer.globalSearch.verifySearchCleared());
    }


    // Patient Messages Testcase Web Steps (HP-MSG-01 to HP-MSG-08)
    // Message data index: 0 Health centre; 1 Location; 2 Service; 3 Role; 4 To; 5 Subject; 6 Message; 7 Attachment


    @Given("the patient opens the Messages Inbox")
    public void patientOpensTheMessagesInbox() {
        Assert.assertTrue(newPageContainer.patientMessages.navigateToInbox());
    }

    @Given("the patient opens Compose from the Messages Inbox")
    public void patientOpensComposeFromTheMessagesInbox() {
        Assert.assertTrue(newPageContainer.patientMessages.navigateToInbox());
        Assert.assertTrue(newPageContainer.patientMessages.openCompose());
    }

    @Given("the patient opens the {string} folder in Messages")
    public void patientOpensTheFolderInMessages(String strFolderRoute) {
        Assert.assertTrue(newPageContainer.patientMessages.navigateToInbox());
        Assert.assertTrue(newPageContainer.patientMessages.openFolder(strFolderRoute));
    }

    @Then("the Compose form shows the default health centre and location for {string}")
    public void composeFormShowsTheDefaultHealthCentreAndLocation(String strMessageDetails) {
        List<String> lstMessage = TestDataUtil.getListOfValue(strMessageDetails);
        Assert.assertTrue(newPageContainer.patientMessages.verifyDefaultHealthCentreAndLocation(lstMessage.get(0), lstMessage.get(1)));
    }

    @When("the patient selects the recipient {string}")
    public void patientSelectsTheRecipient(String strMessageDetails) {
        List<String> lstMessage = TestDataUtil.getListOfValue(strMessageDetails);
        Assert.assertTrue(newPageContainer.patientMessages.selectRecipient(lstMessage.get(0), lstMessage.get(1), lstMessage.get(2), lstMessage.get(3), lstMessage.get(4)));
    }

    @When("the patient writes the message {string}")
    public void patientWritesTheMessage(String strMessageDetails) {
        List<String> lstMessage = TestDataUtil.getListOfValue(strMessageDetails);
        Assert.assertTrue(newPageContainer.patientMessages.selectRecipient(lstMessage.get(0), lstMessage.get(1), lstMessage.get(2), lstMessage.get(3), lstMessage.get(4)));
        Assert.assertTrue(newPageContainer.patientMessages.enterSubjectAndMessage(TestDataUtil.getValue(lstMessage.get(5)), TestDataUtil.getValue(lstMessage.get(6))));
    }

    @When("the patient attaches the file in {string}")
    public void patientAttachesTheFile(String strMessageDetails) {
        List<String> lstMessage = TestDataUtil.getListOfValue(strMessageDetails);
        Assert.assertTrue(newPageContainer.patientMessages.attachFile(lstMessage.get(7)));
    }

    @When("the patient accepts the Terms & Conditions in the Information popup")
    public void patientAcceptsTheTermsAndConditionsInTheInformationPopup() {
        Assert.assertTrue(newPageContainer.patientMessages.acceptTermsAndConditions());
    }

    @When("the patient sends the message")
    public void patientSendsTheMessage() {
        Assert.assertTrue(newPageContainer.patientMessages.clickSendMessage());
    }

    @Then("the patient sees the message {string}")
    public void patientSeesTheMessage(String strToastMessage) {
        Assert.assertTrue(newPageContainer.patientMessages.verifyToastMessage(strToastMessage));
    }

    @Then("the sent message {string} is listed in Sent with the recipient read status")
    public void sentMessageIsListedInSentWithTheRecipientReadStatus(String strMessageDetails) {
        String strSubject = TestDataUtil.getValue(TestDataUtil.getListOfValue(strMessageDetails).get(5));
        Assert.assertTrue(newPageContainer.patientMessages.openFolder("Sent"));
        Assert.assertTrue(newPageContainer.patientMessages.verifyMessageListed(strSubject));
        Assert.assertTrue(newPageContainer.patientMessages.verifyRecipientReadStatusShown(strSubject));
    }

    @When("the patient saves the message as a draft")
    public void patientSavesTheMessageAsADraft() {
        Assert.assertTrue(newPageContainer.patientMessages.saveAsDraft());
    }

    @Then("the draft {string} is listed in the Draft folder")
    public void draftIsListedInTheDraftFolder(String strMessageDetails) {
        String strSubject = TestDataUtil.getValue(TestDataUtil.getListOfValue(strMessageDetails).get(5));
        Assert.assertTrue(newPageContainer.patientMessages.navigateToInbox());
        Assert.assertTrue(newPageContainer.patientMessages.openFolder("Drafts"));
        Assert.assertTrue(newPageContainer.patientMessages.verifyMessageListed(strSubject));
    }

    @When("the patient deletes all drafts")
    public void patientDeletesAllDrafts() {
        Assert.assertTrue(newPageContainer.patientMessages.deleteAllDrafts());
    }

    @Then("the Draft folder is empty")
    public void draftFolderIsEmpty() {
        Assert.assertTrue(newPageContainer.patientMessages.verifyFolderEmpty());
    }

    @When("the patient opens the provider message {string}")
    public void patientOpensTheProviderMessage(String strInboxMessage) {
        List<String> lstInboxMessage = TestDataUtil.getListOfValue(strInboxMessage);
        Assert.assertTrue(newPageContainer.patientMessages.openMessage(lstInboxMessage.get(0)));
    }

    @Then("the patient downloads the attachment of {string} successfully")
    public void patientDownloadsTheAttachmentSuccessfully(String strInboxMessage) {
        List<String> lstInboxMessage = TestDataUtil.getListOfValue(strInboxMessage);
        Assert.assertTrue(newPageContainer.patientMessages.downloadAttachment(lstInboxMessage.get(1)));
    }

    @Then("Reply is disabled for the message")
    public void replyIsDisabledForTheMessage() {
        Assert.assertTrue(newPageContainer.patientMessages.verifyReplyDisabled());
    }

    @When("the patient clicks Reply")
    public void patientClicksReply() {
        Assert.assertTrue(newPageContainer.patientMessages.clickReply());
    }

    @Then("the out-of-office notice is displayed")
    public void outOfOfficeNoticeIsDisplayed() {
        Assert.assertTrue(newPageContainer.patientMessages.verifyOutOfOfficeNoticeShown());
    }

    @When("the patient closes the out-of-office warning pop-up")
    public void patientClosesTheOutOfOfficeWarningPopUp() {
        Assert.assertTrue(newPageContainer.patientMessages.closeOutOfOfficeWarning());
    }

    @Then("the message body is read-only and Send Message is disabled")
    public void messageBodyIsReadOnlyAndSendMessageIsDisabled() {
        Assert.assertTrue(newPageContainer.patientMessages.verifyMessageCannotBeSent());
    }

    @When("the patient moves the sent message {string} to Archive")
    public void patientMovesTheSentMessageToArchive(String strMessageDetails) {
        String strSubject = TestDataUtil.getValue(TestDataUtil.getListOfValue(strMessageDetails).get(5));
        Assert.assertTrue(newPageContainer.patientMessages.moveSentMessageToArchive(strSubject));
    }

    @Then("the message {string} is listed in Archive")
    public void messageIsListedInArchive(String strMessageDetails) {
        String strSubject = TestDataUtil.getValue(TestDataUtil.getListOfValue(strMessageDetails).get(5));
        Assert.assertTrue(newPageContainer.patientMessages.openFolder("Archive"));
        Assert.assertTrue(newPageContainer.patientMessages.verifyMessageListed(strSubject));
    }

}
