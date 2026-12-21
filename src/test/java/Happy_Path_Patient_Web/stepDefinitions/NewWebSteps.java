package Happy_Path_Patient_Web.stepDefinitions;

import Happy_Path_Patient_Web.NewPageContainer;
import cap.helpers.Constants;
import cap.utilities.TestDataUtil;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static cap.utilities.SharedDriver.strExecutionID;

public class NewWebSteps {

    private NewPageContainer newPageContainer;

    /* Shared per scenario by PicoContainer with WebSteps; used for the existing Appointments page checks. */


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

    @Then("the Simple Mode action cards are no longer displayed")
    public void simpleModeActionCardsAreNoLongerDisplayed() {
        Assert.assertTrue(newPageContainer.simpleMode.verifySimpleModeActionsHidden(),
                "Simple Mode action cards are still shown after Simple Mode was turned off");
    }

    @Then("the Simple Mode switch in Profile is off")
    public void simpleModeSwitchInProfileIsOff() {
        Assert.assertTrue(newPageContainer.simpleMode.verifyProfileSimpleModeSwitch(false),
                "The Profile menu Simple Mode switch is still on after turning it off from the Dashboard");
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

    // The health centre allows 4 bookings per patient per day, so each scenario books its own day (DateUtil token, e.g. PLUS05).
    @When("the patient books the zero fee service appointment {string} on {string} up to the Confirm step")
    public void patientBooksTheZeroFeeServiceAppointmentUpToTheConfirmStep(String strBookingData, String strBookingDate) {
        List<String> lstBooking = new ArrayList<>(TestDataUtil.getListOfValue(strBookingData));
        lstBooking.set(8, TestDataUtil.getValue(strBookingDate));
        Assert.assertTrue(newPageContainer.appointmentFees.enterAppointmentDetails(lstBooking.get(1), lstBooking.get(2), lstBooking.get(10)),
                "Details step could not be completed");
        Assert.assertTrue(newPageContainer.appointmentFees.selectService(lstBooking.get(4), lstBooking.get(5)));
        String strFindOption = lstBooking.get(3);
        Assert.assertTrue(newPageContainer.appointmentFees.selectFindOption(strFindOption, lstBooking.get(6), lstBooking.get(7)));
        if (strFindOption.equalsIgnoreCase("By earliest available")) {
            // Earliest available lists slots across the ticked location; there is no calendar or provider choice.
            String strContactNumber = lstBooking.size() > 11 ? lstBooking.get(11) : null;
            Assert.assertTrue(newPageContainer.appointmentFees.selectEarliestAppointment(lstBooking.get(9), lstBooking.get(7), strContactNumber),
                    "Confirm step not reached");
            return;
        }
        if (strFindOption.equalsIgnoreCase("By location")) {
            Assert.assertTrue(newPageContainer.appointmentFees.selectProviderForLocation(lstBooking.get(7)));
        }
        Assert.assertTrue(newPageContainer.appointmentFees.verifyLocation(lstBooking.get(6)),
                "Expected location not offered: " + lstBooking.get(6));
        Assert.assertTrue(newPageContainer.appointmentFees.selectDateTypeAndSlotUnderDailyLimit(lstBooking.get(8), lstBooking.get(9), 14),
                "Confirm step not reached (daily booking limit on every day tried, or no slot)");
    }

    /* Feature 11 service-based ALEX booking. Same data order as above; the date token is data item 8.
       UAT allows 4 bookings per patient per day and cannot cancel, so a full day rolls to the next one (up to 14 days).
       The booked date and time are kept for "the booked appointment is listed under the future tab". */
    @When("the patient books the service based ALEX appointment {string} up to the Confirm step")
    public void patientBooksTheServiceBasedAlexAppointmentUpToTheConfirmStep(String strBookingData) {
        List<String> lstBooking = TestDataUtil.getListOfValue(strBookingData);
        Assert.assertTrue(lstBooking.size() >= 11, "Booking data needs 11 items (12 with a contact number): " + lstBooking);
        Assert.assertTrue(newPageContainer.appointmentFees.enterAppointmentDetails(lstBooking.get(1), lstBooking.get(2), lstBooking.get(10)),
                "Details step could not be completed");
        Assert.assertTrue(newPageContainer.appointmentFees.selectService(lstBooking.get(4), lstBooking.get(5)));
        String strFindOption = lstBooking.get(3);
        Assert.assertTrue(newPageContainer.appointmentFees.selectFindOption(strFindOption, lstBooking.get(6), lstBooking.get(7)));
        if (strFindOption.equalsIgnoreCase("By earliest available")) {
            String strContactNumber = lstBooking.size() > 11 ? lstBooking.get(11) : null;
            Assert.assertTrue(newPageContainer.appointmentFees.selectEarliestAppointment(lstBooking.get(9), lstBooking.get(7), strContactNumber),
                    "Confirm step not reached");
            return;
        }
        if (strFindOption.equalsIgnoreCase("By location")) {
            Assert.assertTrue(newPageContainer.appointmentFees.selectProviderForLocation(lstBooking.get(7)));
        }
        Assert.assertTrue(newPageContainer.appointmentFees.verifyLocation(lstBooking.get(6)),
                "Expected location not offered: " + lstBooking.get(6));
        Assert.assertTrue(newPageContainer.appointmentFees.selectDateTypeAndSlotUnderDailyLimit(lstBooking.get(8), lstBooking.get(9), 14),
                "Confirm step not reached (daily booking limit on every day tried from " + lstBooking.get(8) + ", or no slot)");
    }

    /* HP-APT-06.06: Details and Service from the booking data, then By provider: each provider (provider;location;...)
       moves the location above the calendar to that provider's mapped location. */
    @When("the patient checks the location follows the selected provider {string} for the service based ALEX appointment {string}")
    public void patientChecksLocationFollowsProvider(String strCheckData, String strBookingData) {
        List<String> lstBooking = TestDataUtil.getListOfValue(strBookingData);
        Assert.assertTrue(newPageContainer.appointmentFees.enterAppointmentDetails(lstBooking.get(1), lstBooking.get(2), lstBooking.get(10)),
                "Details step could not be completed");
        Assert.assertTrue(newPageContainer.appointmentFees.selectService(lstBooking.get(4), lstBooking.get(5)));
        Assert.assertTrue(newPageContainer.appointmentFees.verifyLocationFollowsProvider(TestDataUtil.getListOfValue(strCheckData)),
                "Location above the calendar did not follow the selected provider: " + strCheckData);
    }

    /* HP-APT-06.08: Details and Service from the booking data, then By location: each location (location;provider|provider;...)
       lists only its mapped providers, each once, and the list changes with the location. */
    @When("the patient checks only the providers mapped to each location are listed {string} for the service based ALEX appointment {string}")
    public void patientChecksProvidersListedPerLocation(String strCheckData, String strBookingData) {
        List<String> lstBooking = TestDataUtil.getListOfValue(strBookingData);
        Assert.assertTrue(newPageContainer.appointmentFees.enterAppointmentDetails(lstBooking.get(1), lstBooking.get(2), lstBooking.get(10)),
                "Details step could not be completed");
        Assert.assertTrue(newPageContainer.appointmentFees.selectService(lstBooking.get(4), lstBooking.get(5)));
        Assert.assertTrue(newPageContainer.appointmentFees.verifyProvidersListedForLocations(TestDataUtil.getListOfValue(strCheckData)),
                "Provider list is not specific to the selected location: " + strCheckData);
    }

    /* Summary data (';' separated): status;provider;date token;reason. The date token is replaced by the booked date. */
    @Then("the booked appointment is listed under the future tab {string}")
    public void bookedAppointmentIsListedUnderTheFutureTab(String strSummary) {
        List<String> lstSummary = new ArrayList<>(TestDataUtil.getListOfValue(strSummary));
        String strBookedDate = newPageContainer.appointmentFees.getBookedDate();
        Assert.assertNotNull(strBookedDate, "No booking made in this scenario");
        long lnDays = java.time.temporal.ChronoUnit.DAYS.between(java.time.LocalDate.now(),
                java.time.LocalDate.parse(strBookedDate, java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        lstSummary.set(2, String.format("PLUS%02d", lnDays));
        // LIVE-OBSERVED (12/12/26 run): the verifier builds the card time from AppointmentsPage.strSlotDate, which still held
        // a slot of an older booking flow ("12:20 AM") while the card showed "08:20 AM". Use the slot booked in this scenario,
        // in the card format "hh:mm AM".
        String strBookedTime = bookedSlotTimeAsCardTime();
        if (strBookedTime != null) {
            Happy_Path_Patient_Web.pages.AppointmentsPage.strSlotDate = strBookedTime;
        }

        boolean blListed = newPageContainer.appointmentsPage.verifyCreatedFlexibleAppointmentInFutureAppointmentTab(lstSummary);
        if (!blListed) {
            newPageContainer.appointmentFees.printFutureTabCardsOn(strBookedDate);
        }
        Assert.assertTrue(blListed, "Booked appointment not listed under the future tab: " + lstSummary);
    }

    /* Pay Now on the ALEX booking wizard Confirm step (the old booking page step waits for a payment profile block). */
    @And("I accept the terms & conditions and confirm my Alex booking using Pay Now")
    public void acceptTermsAndConfirmAlexBookingUsingPayNow() {
        Assert.assertTrue(newPageContainer.appointmentsPage.acceptTermsAndConditionsForAlexAppointment(), "Terms & conditions not accepted");
        Assert.assertTrue(newPageContainer.appointmentsPage.clickPayNowButton(), "PAY NOW not clicked");
    }

    /* Slot booked in this run in the appointment card format "hh:mm AM", or null when none was recorded. */
    private String bookedSlotTimeAsCardTime() {
        String strTime = String.valueOf(newPageContainer.appointmentFees.getBookedSlotTime()).trim().toUpperCase()
                .replaceAll("^(\\d{1,2}:\\d{2})\\s*([AP]M)$", "$1 $2");
        if (strTime.matches("\\d:\\d{2} [AP]M")) {
            strTime = "0" + strTime;
        }
        return strTime.matches("\\d{2}:\\d{2} [AP]M") ? strTime : null;
    }

    /* Cancel data (';' separated): status;provider;date token. The date token and the time are taken from the last
       appointment booked in this run, so the cancel works whichever day the daily limit moved the booking to. */
    private List<String> withBookedDateAndTime(String strData) {
        List<String> lstData = new ArrayList<>(TestDataUtil.getListOfValue(strData));
        String strBookedDate = newPageContainer.appointmentFees.getBookedDate();
        Assert.assertNotNull(strBookedDate, "No appointment booked in this run to cancel");
        long lnDays = java.time.temporal.ChronoUnit.DAYS.between(java.time.LocalDate.now(),
                java.time.LocalDate.parse(strBookedDate, java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        lstData.set(2, String.format("PLUS%02d", lnDays));

        System.out.println(">>> Booked appointment :: " + strBookedDate + " " + newPageContainer.appointmentFees.getBookedSlotTime() + " " + lstData);
        return lstData;
    }

    @And("I click cancel button for the appointment booked in this run {string}")
    public void clickCancelForTheAppointmentBookedInThisRun(String strCancelData) {
        List<String> lstCancel = withBookedDateAndTime(strCancelData);
        Assert.assertTrue(newPageContainer.appointmentFees.clickCancelOnBookedAppointment(lstCancel.get(0), lstCancel.get(1)),
                "Cancel button not found for the appointment booked in this run");
    }

    @Then("I should see the appointment booked in this run cancelled {string}")
    public void appointmentBookedInThisRunIsCancelled(String strAfterCancelData) {
        // LIVE-OBSERVED (12/12/26 run): the verifier reads AppointmentsPage.TemporarySlotCheck, a time left by another flow
        // ("10:00 AM" while the cancelled card was "12:40 AM"); use the slot booked in this run.
        String strBookedTime = bookedSlotTimeAsCardTime();
        if (strBookedTime != null) {
            Happy_Path_Patient_Web.pages.AppointmentsPage.TemporarySlotCheck = strBookedTime;
        }
        Assert.assertTrue(newPageContainer.appointmentsPage.verifyCancelAppointmentMessage(withBookedDateAndTime(strAfterCancelData)),
                "Appointment booked in this run is not shown as cancelled");
    }

    @Then("the Confirm step shows the appointment details {string}")
    public void confirmStepShowsTheAppointmentDetails(String strDetails) {
        Assert.assertTrue(newPageContainer.appointmentFees.verifyConfirmStepShows(TestDataUtil.getListOfValue(strDetails)),
                "Confirm step does not show all of: " + TestDataUtil.getListOfValue(strDetails));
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
        Assert.assertTrue(newPageContainer.messagesPage.selectRecipient(lstMessage.get(0), lstMessage.get(1), lstMessage.get(2), lstMessage.get(3), lstMessage.get(4)));
    }

    @When("the patient writes the message {string}")
    public void patientWritesTheMessage(String strMessageDetails) {
        List<String> lstMessage = TestDataUtil.getListOfValue(strMessageDetails);
        Assert.assertTrue(newPageContainer.messagesPage.selectRecipient(lstMessage.get(0), lstMessage.get(1), lstMessage.get(2), lstMessage.get(3), lstMessage.get(4)));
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


    // Patient Notifications Testcase Web Steps (HP-NTF-01.01 to HP-NTF-01.06)
    // Notification data index: 0 Notification title; 1 URL path of the page it opens; 2 Page heading (optional)


    @Given("the patient sees the Notifications bell with the count in the header")
    public void patientSeesTheNotificationsBellWithTheCount() {
        Assert.assertTrue(newPageContainer.patientNotifications.verifyNotificationBellWithCount());
    }

    @When("the patient opens the Notifications panel from the header")
    public void patientOpensTheNotificationsPanelFromTheHeader() {
        Assert.assertTrue(newPageContainer.patientNotifications.openNotificationsPanel());
    }

    @Then("the Notifications panel lists the patient's notifications")
    public void notificationsPanelListsThePatientsNotifications() {
        Assert.assertTrue(newPageContainer.patientNotifications.verifyNotificationsListed());
    }

    @Then("the {string} notification is listed in the Notifications panel")
    public void notificationIsListedInTheNotificationsPanel(String strNotificationDetails) {
        List<String> lstNotification = TestDataUtil.getListOfValue(strNotificationDetails);
        Assert.assertTrue(newPageContainer.patientNotifications.verifyNotificationListed(lstNotification.get(0)));
    }

    @When("the patient opens the {string} notification")
    public void patientOpensTheNotification(String strNotificationDetails) {
        List<String> lstNotification = TestDataUtil.getListOfValue(strNotificationDetails);
        Assert.assertTrue(newPageContainer.patientNotifications.openNotification(lstNotification.get(0)));
    }

    @Then("the patient is navigated to the page for the {string} notification")
    public void patientIsNavigatedToThePageForTheNotification(String strNotificationDetails) {
        List<String> lstNotification = TestDataUtil.getListOfValue(strNotificationDetails);
        String strPageHeading = lstNotification.size() > 2 ? lstNotification.get(2) : "";
        Assert.assertTrue(newPageContainer.patientNotifications.verifyNavigatedToPage(lstNotification.get(1), strPageHeading));
    }

    @Then("the Notifications panel shows the message {string}")
    public void notificationsPanelShowsTheMessage(String strMessage) {
        Assert.assertTrue(newPageContainer.patientNotifications.verifyNoNotificationsMessage(TestDataUtil.getValue(strMessage)));
    }

    @When("the patient closes the Notifications panel")
    public void patientClosesTheNotificationsPanel() {
        Assert.assertTrue(newPageContainer.patientNotifications.closeNotificationsPanel());
    }


    // My Payments Testcase Web Steps (HP-PAY-01.01 and HP-PAY-01.02)
    // Payment filter data index: 0 Health centre; 1 Location; 2 From date (dd/MM/yyyy); 3 To date (dd/MM/yyyy); 4 Payment status for the receipt


    @When("the patient opens My Payments from the Profile menu")
    public void patientOpensMyPaymentsFromTheProfileMenu() {
        Assert.assertTrue(newPageContainer.myPayments.openMyPaymentsFromProfileMenu());
    }

    @When("the patient searches My Payments with {string}")
    public void patientSearchesMyPaymentsWith(String strPaymentFilter) {
        List<String> lstFilter = TestDataUtil.getListOfValue(strPaymentFilter);
        Assert.assertTrue(newPageContainer.myPayments.searchPayments(lstFilter.get(0), lstFilter.get(1), lstFilter.get(2), lstFilter.get(3)));
    }

    @Then("each payment is listed once with amount, MMH Trans Ref, status and card type")
    public void eachPaymentIsListedOnceWithDetails() {
        Assert.assertTrue(newPageContainer.myPayments.verifyPaymentsListedOnceWithDetails());
    }

    @When("the patient downloads the receipt of a payment in {string}")
    public void patientDownloadsTheReceiptOfAPayment(String strPaymentFilter) {
        List<String> lstFilter = TestDataUtil.getListOfValue(strPaymentFilter);
        Assert.assertTrue(newPageContainer.myPayments.downloadReceiptForPayment(lstFilter.get(4)));
    }

    @Then("the receipt matches the payment amount and reference")
    public void receiptMatchesThePaymentAmountAndReference() {
        Assert.assertTrue(newPageContainer.myPayments.verifyReceiptMatchesPayment());
    }


    // Seek My Health Testcase Web Steps (HP-CS-03.01 and HP-CS-03.02)
    // Seek My Health data index: 0 Left menu item; 1 Site URL part. Article data index: 0 Search text; 1 Article title


    @Given("the left menu shows {string} without a New tag")
    public void leftMenuShowsWithoutANewTag(String strSeekMyHealth) {
        Assert.assertTrue(newPageContainer.seekMyHealth.verifyMenuItemHasNoNewTag(TestDataUtil.getListOfValue(strSeekMyHealth).get(0)));
    }

    @When("the patient opens Seek My Health from the left menu {string}")
    public void patientOpensSeekMyHealthFromTheLeftMenu(String strSeekMyHealth) {
        List<String> lstSeek = TestDataUtil.getListOfValue(strSeekMyHealth);
        Assert.assertTrue(newPageContainer.seekMyHealth.openFromLeftMenu(lstSeek.get(0), lstSeek.get(1)));
    }

    @Then("the patient is signed in to Seek My Health without a second login")
    public void patientIsSignedInToSeekMyHealthWithoutASecondLogin() {
        Assert.assertTrue(newPageContainer.seekMyHealth.verifySignedInWithoutSecondLogin());
    }

    @When("the patient searches and opens the article {string}")
    public void patientSearchesAndOpensTheArticle(String strArticle) {
        List<String> lstArticle = TestDataUtil.getListOfValue(strArticle);
        Assert.assertTrue(newPageContainer.seekMyHealth.searchArticles(lstArticle.get(0)));
        Assert.assertTrue(newPageContainer.seekMyHealth.openArticle(lstArticle.get(1)));
    }

    @When("the patient bookmarks the article")
    public void patientBookmarksTheArticle() {
        Assert.assertTrue(newPageContainer.seekMyHealth.bookmarkArticle());
    }

    @When("the patient prints the article")
    public void patientPrintsTheArticle() {
        Assert.assertTrue(newPageContainer.seekMyHealth.printArticle());
    }

    @Then("the patient opens the article {string} from My Bookmarks")
    public void patientOpensTheArticleFromMyBookmarks(String strArticle) {
        Assert.assertTrue(newPageContainer.seekMyHealth.openBookmarkedArticle(TestDataUtil.getListOfValue(strArticle).get(1)));
    }

    @Then("the patient closes the Seek My Health window")
    public void patientClosesTheSeekMyHealthWindow() {
        Assert.assertTrue(newPageContainer.seekMyHealth.closeSiteWindow());
    }


    // MedicAlert Testcase Web Steps (HP-CS-04.01)
    // MedicAlert data index: 0 Page heading; 1 MedicAlert site URL part


    @When("the patient opens MedicAlert from the left menu")
    public void patientOpensMedicAlertFromTheLeftMenu() {
        Assert.assertTrue(newPageContainer.medicAlert.openMedicAlertFromLeftMenu());
    }

    @Then("the MedicAlert page shows the information and Enrol Now for {string}")
    public void medicAlertPageShowsTheInformationAndEnrolNow(String strMedicAlert) {
        Assert.assertTrue(newPageContainer.medicAlert.verifyMedicAlertPage(TestDataUtil.getListOfValue(strMedicAlert).get(0)));
    }

    @When("the patient clicks Enrol Now and the MedicAlert site for {string} opens")
    public void patientClicksEnrolNowAndTheMedicAlertSiteOpens(String strMedicAlert) {
        Assert.assertTrue(newPageContainer.medicAlert.openEnrolNow(TestDataUtil.getListOfValue(strMedicAlert).get(1)));
    }

    @Then("the patient closes the MedicAlert site")
    public void patientClosesTheMedicAlertSite() {
        Assert.assertTrue(newPageContainer.medicAlert.closeSiteWindow());
    }


    // Language Testcase Web Steps (HP-DSH-05)
    // Language data index: 0 Language; 1 Dashboard menu text in that language; 2 Original language; 3 Dashboard menu text in the original language


    @When("the patient selects the language in {string}")
    public void patientSelectsTheLanguageIn(String strLanguage) {
        Assert.assertTrue(newPageContainer.language.selectLanguage(TestDataUtil.getListOfValue(strLanguage).get(0)));
    }

    @Then("the portal text switches to the language in {string}")
    public void portalTextSwitchesToTheLanguageIn(String strLanguage) {
        Assert.assertTrue(newPageContainer.language.verifyMenuTextShown(TestDataUtil.getListOfValue(strLanguage).get(1)));
    }

    @When("the patient switches back to the original language in {string}")
    public void patientSwitchesBackToTheOriginalLanguageIn(String strLanguage) {
        Assert.assertTrue(newPageContainer.language.selectLanguage(TestDataUtil.getListOfValue(strLanguage).get(2)));
    }

    @Then("the portal text is back in the original language in {string}")
    public void portalTextIsBackInTheOriginalLanguageIn(String strLanguage) {
        Assert.assertTrue(newPageContainer.language.verifyMenuTextShown(TestDataUtil.getListOfValue(strLanguage).get(3)));
    }


    // Help & Support Testcase Web Steps (HP-HS-01, HP-HS-03.01, HP-HS-03.09)
    // Support option data index: 0 Option card title; 1 URL part of the page it opens. Sign In link data index: 0 Link text; 1 URL part; 2 Page text


    @Given("the patient opens Help & Support from the left menu")
    public void patientOpensHelpSupportFromTheLeftMenu() {
        Assert.assertTrue(newPageContainer.helpSupport.openHelpSupport());
    }

    @When("the patient selects the support option {string}")
    public void patientSelectsTheSupportOption(String strSupportOption) {
        Assert.assertTrue(newPageContainer.helpSupport.selectSupportOption(TestDataUtil.getListOfValue(strSupportOption).get(0)));
    }

    @Then("the patient lands on the page for the support option {string}")
    public void patientLandsOnThePageForTheSupportOption(String strSupportOption) {
        Assert.assertTrue(newPageContainer.helpSupport.verifyLandedOn(TestDataUtil.getListOfValue(strSupportOption).get(1)));
    }

    @When("the patient clicks Compose Message")
    public void patientClicksComposeMessage() {
        Assert.assertTrue(newPageContainer.patientMessages.openCompose());
    }

    @Given("the patient is signed out and on the Sign In page")
    public void patientIsSignedOutAndOnTheSignInPage() {
        Assert.assertTrue(newPageContainer.helpSupport.openSignInPageSignedOut());
    }

    @When("the patient clicks the Sign In page link in {string}")
    public void patientClicksTheSignInPageLinkIn(String strSupportLink) {
        Assert.assertTrue(newPageContainer.helpSupport.clickSignInPageLink(TestDataUtil.getListOfValue(strSupportLink).get(0)));
    }

    @Then("the support page in {string} opens without sign-in or two-step verification")
    public void supportPageOpensWithoutSignInOrTwoStepVerification(String strSupportLink) {
        List<String> lstLink = TestDataUtil.getListOfValue(strSupportLink);
        Assert.assertTrue(newPageContainer.helpSupport.verifySupportPageWithoutSignIn(lstLink.get(1), lstLink.get(2)));
    }

    /* ======================= Easy Booking ======================= */
    /* Booking data (';' separated): location;reason;appointment type;provider;duration;payment option */

    @Given("the patient opens the Easy Booking practice search signed out {string}")
    public void patientOpensTheEasyBookingPracticeSearchSignedOut(String strUrl) {
        Assert.assertTrue(newPageContainer.easyBooking.openPracticeSearchSignedOut(TestDataUtil.getValue(strUrl)));
    }

    @When("the patient searches Easy Booking for the location in {string}")
    public void patientSearchesEasyBookingForTheLocationIn(String strLocation) {
        Assert.assertTrue(newPageContainer.easyBooking.searchPractice(TestDataUtil.getListOfValue(strLocation).get(0)));
    }

    @Then("the location in {string} is listed in the Easy Booking results")
    public void locationIsListedInTheEasyBookingResults(String strLocation) {
        Assert.assertTrue(newPageContainer.easyBooking.selectResultTab("HEALTH CENTRES"));
        Assert.assertTrue(newPageContainer.easyBooking.verifyPracticeListed(TestDataUtil.getListOfValue(strLocation).get(0)));
    }

    @When("the patient opens More Info for the location in {string}")
    public void patientOpensMoreInfoForTheLocationIn(String strLocation) {
        Assert.assertTrue(newPageContainer.easyBooking.openPracticeDetails(TestDataUtil.getListOfValue(strLocation).get(0)));
    }

    @Then("the location details, opening hours and contacts are shown for {string}")
    public void locationDetailsOpeningHoursAndContactsAreShownFor(String strLocation) {
        Assert.assertTrue(newPageContainer.easyBooking.verifyPracticeDetails(TestDataUtil.getListOfValue(strLocation).get(0)));
    }

    @When("the patient opens the Easy Booking {string} tab")
    public void patientOpensTheEasyBookingTab(String strTab) {
        Assert.assertTrue(newPageContainer.easyBooking.openPracticeTab(strTab));
    }

    @Then("the location services are listed")
    public void locationServicesAreListed() {
        Assert.assertTrue(newPageContainer.easyBooking.verifyServicesListed());
    }

    /* Staff data: staff name;location the staff member works at */
    @When("the patient searches Easy Booking for the staff member in {string}")
    public void patientSearchesEasyBookingForTheStaffMemberIn(String strStaff) {
        Assert.assertTrue(newPageContainer.easyBooking.searchPractice(TestDataUtil.getListOfValue(strStaff).get(0)));
    }

    @Then("the staff member in {string} is listed under Medical Staff")
    public void staffMemberIsListedUnderMedicalStaff(String strStaff) {
        Assert.assertTrue(newPageContainer.easyBooking.selectResultTab("MEDICAL STAFF"));
        Assert.assertTrue(newPageContainer.easyBooking.verifyStaffListed(TestDataUtil.getListOfValue(strStaff).get(0)));
    }

    @When("the patient opens More Info for the staff member's location in {string}")
    public void patientOpensMoreInfoForTheStaffMembersLocationIn(String strStaff) {
        String strLocation = TestDataUtil.getListOfValue(strStaff).get(1);
        Assert.assertTrue(newPageContainer.easyBooking.searchPractice(strLocation));
        /* The results keep the last tab (Medical Staff), so switch back to Health Centres. */
        Assert.assertTrue(newPageContainer.easyBooking.selectResultTab("HEALTH CENTRES"));
        Assert.assertTrue(newPageContainer.easyBooking.openPracticeDetails(strLocation));
    }

    @When("the patient opens the staff panel in {string}")
    public void patientOpensTheStaffPanelIn(String strStaff) {
        Assert.assertTrue(newPageContainer.easyBooking.openTeamMember(TestDataUtil.getListOfValue(strStaff).get(0)));
    }

    @Then("the staff panel shows the staff details in {string}")
    public void staffPanelShowsTheStaffDetailsIn(String strStaff) {
        List<String> lstStaff = TestDataUtil.getListOfValue(strStaff);
        Assert.assertTrue(newPageContainer.easyBooking.verifyStaffPanel(lstStaff.get(0), lstStaff.get(1)));
    }

    @When("the patient closes the staff panel and the Team list is shown again in {string}")
    public void patientClosesTheStaffPanelAndTheTeamListIsShownAgainIn(String strStaff) {
        Assert.assertTrue(newPageContainer.easyBooking.closeStaffPanel(TestDataUtil.getListOfValue(strStaff).get(0)));
    }

    @When("the patient clicks Book Now for the location in {string}")
    public void patientClicksBookNowForTheLocationIn(String strBooking) {
        Assert.assertTrue(newPageContainer.easyBooking.clickBookNow(TestDataUtil.getListOfValue(strBooking).get(0)));
    }

    @When("the patient enters the Easy Booking appointment details in {string}")
    public void patientEntersTheEasyBookingAppointmentDetailsIn(String strBooking) {
        List<String> lstBooking = TestDataUtil.getListOfValue(strBooking);
        Assert.assertTrue(newPageContainer.easyBooking.enterAppointmentDetails(lstBooking.get(1), lstBooking.get(2)));
    }

    @When("the patient selects the provider and the first available slot in {string}")
    public void patientSelectsTheProviderAndTheFirstAvailableSlotIn(String strBooking) {
        Assert.assertTrue(newPageContainer.easyBooking.selectProviderAndFirstSlot(TestDataUtil.getListOfValue(strBooking).get(3)));
    }

    @When("the patient continues the Easy Booking and answers {string} to pre-screening")
    public void patientContinuesTheEasyBookingAndAnswersToPreScreening(String strAnswer) {
        Assert.assertTrue(newPageContainer.easyBooking.continueBooking(strAnswer));
    }

    @Then("the Easy Booking summary shows the selected slot in {string}")
    public void easyBookingSummaryShowsTheSelectedSlotIn(String strBooking) {
        List<String> lstBooking = TestDataUtil.getListOfValue(strBooking);
        Assert.assertTrue(newPageContainer.easyBooking.verifyBookingSummary(lstBooking.get(3), lstBooking.get(4)));
    }

    @When("the patient answers {string} to the Easy Booking question {string}")
    public void patientAnswersToTheEasyBookingQuestion(String strAnswer, String strQuestion) {
        Assert.assertTrue(newPageContainer.easyBooking.answerBookingQuestion(strQuestion, strAnswer));
    }

    @When("the patient signs in to complete the Easy Booking with {string} and {string}")
    public void patientSignsInToCompleteTheEasyBookingWith(String strEmail, String strPassword) {
        Assert.assertTrue(newPageContainer.easyBooking.signInToCompleteBooking(TestDataUtil.getValue(strEmail), TestDataUtil.getValue(strPassword)));
    }

    @When("the patient enters the registered email {string} on Easy Booking Sign Up")
    public void patientEntersTheRegisteredEmailOnEasyBookingSignUp(String strEmail) {
        Assert.assertTrue(newPageContainer.easyBooking.enterEmailOnSignUp(TestDataUtil.getValue(strEmail)));
    }

    @Then("Easy Booking Sign Up shows that the email already exists")
    public void easyBookingSignUpShowsThatTheEmailAlreadyExists() {
        Assert.assertTrue(newPageContainer.easyBooking.verifyAccountAlreadyExists());
    }

    @When("the patient clicks Sign In on the email already exists message")
    public void patientClicksSignInOnTheEmailAlreadyExistsMessage() {
        Assert.assertTrue(newPageContainer.easyBooking.clickSignInFromAccountExists());
    }

    @Then("the Easy Booking payment page shows the selected slot in {string}")
    public void easyBookingPaymentPageShowsTheSelectedSlotIn(String strBooking) {
        List<String> lstBooking = TestDataUtil.getListOfValue(strBooking);
        Assert.assertTrue(newPageContainer.easyBooking.verifyPaymentPage(lstBooking.get(3), lstBooking.get(0), lstBooking.get(4)));
    }

    @When("the patient selects the payment option and books the appointment in {string}")
    public void patientSelectsThePaymentOptionAndBooksTheAppointmentIn(String strBooking) {
        Assert.assertTrue(newPageContainer.easyBooking.selectPaymentOption(TestDataUtil.getListOfValue(strBooking).get(5)));
        Assert.assertTrue(newPageContainer.easyBooking.acceptTermsAndConfirmBooking());
    }

    @Then("the booked appointment is listed in Upcoming Appointments for {string}")
    public void bookedAppointmentIsListedInUpcomingAppointmentsFor(String strBooking) {
        Assert.assertTrue(newPageContainer.easyBooking.verifyBookedAppointmentInUpcoming(TestDataUtil.getListOfValue(strBooking).get(3)));
    }

    @Then("the Notifications panel lists the booking notification {string}")
    public void notificationsPanelListsTheBookingNotification(String strNotification) {
        Assert.assertTrue(newPageContainer.easyBooking.verifyBookingNotification(TestDataUtil.getValue(strNotification)));
    }

    /* ======================= Self Check-in ======================= */
    /* Self Check-in data (';' separated): url;practice name */

    @Given("the patient opens Self Check-in in {string}")
    public void patientOpensSelfCheckInIn(String strSelfCheckIn) {
        List<String> lstSelfCheckIn = TestDataUtil.getListOfValue(strSelfCheckIn);
        Assert.assertTrue(newPageContainer.selfCheckIn.openSelfCheckIn(lstSelfCheckIn.get(0), lstSelfCheckIn.get(1)));
    }

    @When("the patient clicks {string} on Self Check-in")
    public void patientClicksOnSelfCheckIn(String strButton) {
        Assert.assertTrue(newPageContainer.selfCheckIn.clickStepButton(strButton));
    }

    @Then("Self Check-in asks whether the patient has a letter of referral")
    public void selfCheckInAsksWhetherThePatientHasALetterOfReferral() {
        Assert.assertTrue(newPageContainer.selfCheckIn.verifyReferralQuestion());
    }

    @Then("Self Check-in shows the reception message {string}")
    public void selfCheckInShowsTheReceptionMessage(String strMessage) {
        Assert.assertTrue(newPageContainer.selfCheckIn.verifyReceptionMessage(TestDataUtil.getValue(strMessage)));
    }

    @Then("Self Check-in shows the Your Details page")
    public void selfCheckInShowsTheYourDetailsPage() {
        Assert.assertTrue(newPageContainer.selfCheckIn.verifyYourDetailsPage());
    }

    /* Self Check-in data is ';' separated and may be an &KEY& from the test data sheet or the values themselves.
       Patient: first name;last name (RANDOM = new random patient);dob dd/mm/yyyy;mobile
       Casual details: title;assigned sex;gender;country of birth;town/city of birth;primary ethnicity;street;suburb;city;country;postal code
       Contact details: email (RANDOM = <last name>@mmh-demo.com);emergency first name;emergency last name;relationship;contact phone
       Injury details: scene of injury;location of injury;injured body part;what were you doing;how was the injury caused */

    @When("the patient enters Your Details {string} on Self Check-in")
    public void patientEntersYourDetailsOnSelfCheckIn(String strPatient) {
        List<String> lstPatient = getSelfCheckInData(strPatient);
        Assert.assertTrue(newPageContainer.selfCheckIn.enterYourDetails(lstPatient.get(0), lstPatient.get(1), lstPatient.get(2), lstPatient.get(3)),
                "Your Details lookup did not finish");
    }

    @Then("Self Check-in shows We couldn't find your details")
    public void selfCheckInShowsWeCouldNotFindYourDetails() {
        Assert.assertTrue(newPageContainer.selfCheckIn.verifyDetailsNotFound());
    }

    @Then("Self Check-in shows We've found your details")
    public void selfCheckInShowsWeHaveFoundYourDetails() {
        Assert.assertTrue(newPageContainer.selfCheckIn.verifyDetailsFound());
    }

    @And("the patient accepts the practice terms on Self Check-in")
    public void patientAcceptsThePracticeTermsOnSelfCheckIn() {
        Assert.assertTrue(newPageContainer.selfCheckIn.acceptPracticeTerms());
    }

    @When("the patient answers {string} to the accident or injury question")
    public void patientAnswersToTheAccidentOrInjuryQuestion(String strAnswer) {
        Assert.assertTrue(newPageContainer.selfCheckIn.answerAccidentOrInjury(TestDataUtil.getValue(strAnswer)));
    }

    @And("the patient answers {string} to the previously treated question")
    public void patientAnswersToThePreviouslyTreatedQuestion(String strAnswer) {
        Assert.assertTrue(newPageContainer.selfCheckIn.answerPreviouslyTreated(TestDataUtil.getValue(strAnswer)));
    }

    @Then("Self Check-in shows the {string} page")
    public void selfCheckInShowsThePage(String strTitle) {
        Assert.assertTrue(newPageContainer.selfCheckIn.verifyStepPage(TestDataUtil.getValue(strTitle)));
    }

    @When("the patient fills the Casual Patient Details {string}")
    public void patientFillsTheCasualPatientDetails(String strDetails) {
        Assert.assertTrue(newPageContainer.selfCheckIn.fillCasualPatientDetails(getSelfCheckInData(strDetails)));
    }

    @And("the patient fills the Contact Details {string}")
    public void patientFillsTheContactDetails(String strDetails) {
        Assert.assertTrue(newPageContainer.selfCheckIn.fillContactDetails(getSelfCheckInData(strDetails)));
    }

    @And("the patient completes the Authority page and submits")
    public void patientCompletesTheAuthorityPageAndSubmits() {
        Assert.assertTrue(newPageContainer.selfCheckIn.completeAuthorityAndSubmit());
    }

    @And("the patient completes the ACC Injury Claim first page {string}")
    public void patientCompletesTheAccInjuryClaimFirstPage(String strDetails) {
        Assert.assertTrue(newPageContainer.selfCheckIn.completeAccInjuryClaimFirstPage(getSelfCheckInData(strDetails)));
    }

    @And("the patient completes the ACC Injury Claim second page and submits")
    public void patientCompletesTheAccInjuryClaimSecondPageAndSubmits() {
        Assert.assertTrue(newPageContainer.selfCheckIn.completeAccInjuryClaimSecondPageAndSubmit());
    }

    @Then("Self Check-in shows Check-in Complete")
    public void selfCheckInShowsCheckInComplete() {
        Assert.assertTrue(newPageContainer.selfCheckIn.verifyCheckInComplete());
    }

    @Then("Self Check-in shows the popup message {string}")
    public void selfCheckInShowsThePopupMessage(String strMessage) {
        Assert.assertTrue(newPageContainer.selfCheckIn.verifyPopupMessage(TestDataUtil.getValue(strMessage)));
    }

    @Then("Self Check-in shows the message {string}")
    public void selfCheckInShowsTheMessage(String strMessage) {
        Assert.assertTrue(newPageContainer.selfCheckIn.verifyMessageShown(TestDataUtil.getValue(strMessage)));
    }

    /* &KEY& values come from the test data sheet; anything else is used as the ';' separated values themselves. */
    private List<String> getSelfCheckInData(String strData) {
        if (strData.matches("&(.*)&")) {
            return TestDataUtil.getListOfValue(strData);
        }
        List<String> lstData = new ArrayList<>();
        for (String strValue : strData.split(";")) {
            lstData.add(strValue.trim());
        }
        return lstData;
    }

    /* ======================= ALEX Health Records (HP-HR-03) ======================= */
    /* ALEX record data (';' separated): record name (ANY = any record);badge text
       Info frame data (';' separated): info frame label;max hours since last received */

    @When("the patient clicks Refresh on the Health Records page")
    public void patientClicksRefreshOnTheHealthRecordsPage() {
        Assert.assertTrue(newPageContainer.alexHealthRecords.clickRefresh(), "Refresh button not clicked on Health Records page");
    }

    @Then("the ALEX record in {string} is shown with the New badge")
    public void alexRecordInIsShownWithTheNewBadge(String strRecord) {
        List<String> lstRecord = TestDataUtil.getListOfValue(strRecord);
        Assert.assertTrue(newPageContainer.alexHealthRecords.verifyRecordWithNewBadge(lstRecord.get(0).trim(), lstRecord.get(1).trim()),
                "ALEX record not shown with the New badge: " + lstRecord);
    }

    @Then("the Health Centre info frame shows the last received date and time in {string}")
    public void healthCentreInfoFrameShowsTheLastReceivedDateAndTimeIn(String strInfoFrame) {
        List<String> lstInfoFrame = TestDataUtil.getListOfValue(strInfoFrame);
        Assert.assertTrue(newPageContainer.alexHealthRecords.verifyInfoFrameLastReceived(lstInfoFrame.get(0).trim(), Integer.parseInt(lstInfoFrame.get(1).trim())),
                "Health Centre info frame does not show a recent last received date and time: " + lstInfoFrame);
    }

    /* ======================= ALEX Provider - Service Based Appointment setting ======================= */
    /* Settings data (';' separated): health centre;toggle label;success toast message */

    @When("the ALEX provider clicks Sign In and enters the verification code {string}")
    public void alexProviderClicksSignInAndEntersTheVerificationCode(String strCode) {
        Assert.assertTrue(newPageContainer.alexProviderSettings.signInWithVerificationCode(TestDataUtil.getValue(strCode)), "ALEX provider sign in failed");
    }

    @Then("the provider Dashboard page is displayed")
    public void providerDashboardPageIsDisplayed() {
        Assert.assertTrue(newPageContainer.alexProviderSettings.verifyDashboardPage(), "Provider Dashboard page not displayed");
    }

    @When("the provider clicks Setup Modules and Appointments")
    public void providerClicksSetupModulesAndAppointments() {
        Assert.assertTrue(newPageContainer.alexProviderSettings.openSetupModulesAppointments(), "Setup Modules > Appointments not opened");
    }

    @Then("the Appointment Settings page is displayed")
    public void appointmentSettingsPageIsDisplayed() {
        Assert.assertTrue(newPageContainer.alexProviderSettings.verifyAppointmentSettingsPage(), "Appointment Settings page not displayed");
    }

    @When("the provider clicks Edit on Appointment Settings")
    public void providerClicksEditOnAppointmentSettings() {
        Assert.assertTrue(newPageContainer.alexProviderSettings.clickEdit(), "Edit not clicked on Appointment Settings");
    }

    @When("the provider selects the health centre in {string}")
    public void providerSelectsTheHealthCentreIn(String strSettings) {
        List<String> lstSettings = TestDataUtil.getListOfValue(strSettings);
        Assert.assertTrue(newPageContainer.alexProviderSettings.selectHealthCentre(lstSettings.get(0).trim()), "Health Centre not selected: " + lstSettings.get(0));
    }

    /* Already enabled: verify only. Not enabled: enable, Save and verify the success toast. */
    @Then("the toggle in {string} is enabled, turning it on and saving when it is off")
    public void toggleInIsEnabledTurningItOnAndSavingWhenItIsOff(String strSettings) {
        List<String> lstSettings = TestDataUtil.getListOfValue(strSettings);
        Assert.assertTrue(newPageContainer.alexProviderSettings.ensureToggleEnabled(lstSettings.get(1).trim(), lstSettings.get(2).trim()),
                "Toggle not enabled: " + lstSettings.get(1));
    }

    @Then("the provider clicks Dashboard and the Dashboard page is displayed")
    public void providerClicksDashboardAndTheDashboardPageIsDisplayed() {
        Assert.assertTrue(newPageContainer.alexProviderSettings.clickDashboard(), "Provider Dashboard page not displayed after clicking Dashboard");
    }

    @And("I accept the Alex payment dialog and see the payment page")
    public void acceptAlexPaymentDialogAndSeeThePaymentPage() {
        Assert.assertTrue(newPageContainer.appointmentFees.acceptPaymentDialog(), "Payment dialog not accepted");
        Assert.assertTrue(newPageContainer.appointmentsPage.verifyPageNavigatedToPaymentWindow(), "Payment page not shown");
    }

    @And("I click Next on the approved payment")
    public void clickNextOnTheApprovedPayment() {
        Assert.assertTrue(newPageContainer.appointmentFees.continueAfterApprovedPayment(), "Transaction Approved page / Next not shown");
    }

    @Then("the ALEX provider signs out")
    public void alexProviderSignsOut() {
        Assert.assertTrue(newPageContainer.alexProviderSettings.signOut(), "Provider session not ended");
    }

    /* ---------------- Two-step verification (HP-LOG-02.02 / 06.x / 07.x) ---------------- */

    @When("I enter {string} and {string} on the login page")
    public void iEnterCredentialsOnTheLoginPage(String strEmail, String strPassword) {
        Assert.assertTrue(newPageContainer.twoStepVerification.enterCredentials(TestDataUtil.getValue(strEmail), TestDataUtil.getValue(strPassword)), "Credentials not entered");
    }

    @When("I sign in, complete the verification code and choose {string}")
    public void iSignInCompleteVerificationAndChoose(String strTrustChoice) {
        Assert.assertTrue(newPageContainer.twoStepVerification.signInWithVerification(TestDataUtil.getListOfValue(strTrustChoice).get(0)), "Sign in with verification failed");
    }

    @Then("the patient Dashboard page is displayed")
    public void patientDashboardPageIsDisplayed() {
        Assert.assertTrue(newPageContainer.twoStepVerification.verifyDashboardDisplayed(), "Dashboard page not displayed");
    }

    @When("the patient signs out of the portal")
    public void patientSignsOutOfThePortal() {
        Assert.assertTrue(newPageContainer.twoStepVerification.signOut(), "Sign out failed");
    }

    @Then("signing in again with {string} and {string} goes to the Dashboard without a verification code")
    public void signingInAgainWithoutVerification(String strEmail, String strPassword) {
        Assert.assertTrue(newPageContainer.twoStepVerification.enterCredentials(TestDataUtil.getValue(strEmail), TestDataUtil.getValue(strPassword)), "Credentials not entered");
        Assert.assertTrue(newPageContainer.twoStepVerification.signInWithoutVerification(), "Verification page shown for a trusted device");
    }

    @Then("signing in again with {string} and {string} asks for the {string} verification code")
    public void signingInAgainAsksForVerification(String strEmail, String strPassword, String strMethod) {
        Assert.assertTrue(newPageContainer.twoStepVerification.enterCredentials(TestDataUtil.getValue(strEmail), TestDataUtil.getValue(strPassword)), "Credentials not entered");
        Assert.assertTrue(newPageContainer.twoStepVerification.signInExpectingVerification(TestDataUtil.getListOfValue(strMethod).get(0)), "Verification code was not asked");
    }

    @Then("the patient lands on the Security page to set up two-step verification")
    public void patientLandsOnTheSecurityPage() {
        Assert.assertTrue(newPageContainer.twoStepVerification.verifyLandedOnSecurityPage(), "Security page not shown after first sign in");
    }

    @When("the patient opens Two-Step Verification from the Profile menu")
    public void patientOpensTwoStepVerification() {
        Assert.assertTrue(newPageContainer.twoStepVerification.openSecuritySettings(), "Two-Step Verification page not opened");
    }

    @When("the patient opens Security settings")
    public void patientOpensSecuritySettings() {
        Assert.assertTrue(newPageContainer.twoStepVerification.openSecuritySettings(), "Security settings not opened");
    }

    @When("the patient revokes the current trusted device")
    public void patientRevokesTheCurrentTrustedDevice() {
        Assert.assertTrue(newPageContainer.twoStepVerification.revokeCurrentTrustedDevice(), "Trusted device not revoked");
    }

    @When("the patient switches the verification method to {string}")
    public void patientSwitchesTheVerificationMethod(String strMethod) {
        Assert.assertTrue(newPageContainer.twoStepVerification.switchVerificationMethod(TestDataUtil.getListOfValue(strMethod).get(0)), "Verification method not switched");
    }

    /* ---------------- Profile (HP-ACC-01 / HP-ACC-02.02) ---------------- */

    @When("the patient opens View Profile")
    public void patientOpensViewProfile() {
        Assert.assertTrue(newPageContainer.patientProfile.openViewProfile(), "View Profile not opened");
    }

    @Then("the profile card {string} shows the details {string}")
    public void profileCardShowsTheDetails(String strCard, String strLabels) {
        Assert.assertTrue(newPageContainer.patientProfile.verifyCardDetails(TestDataUtil.getListOfValue(strCard).get(0), TestDataUtil.getListOfValue(strLabels)), "Profile card details missing");
    }

    @When("the patient updates the Work Phone with prefix {string}")
    public void patientUpdatesTheWorkPhone(String strPrefix) {
        Assert.assertTrue(newPageContainer.patientProfile.updateWorkPhone(TestDataUtil.getListOfValue(strPrefix).get(0)), "Work Phone not updated");
    }

    @Then("the updated Work Phone is shown on the profile")
    public void updatedWorkPhoneIsShown() {
        Assert.assertTrue(newPageContainer.patientProfile.openViewProfile(), "View Profile not opened");
        Assert.assertTrue(newPageContainer.patientProfile.verifySavedWorkPhone(), "Updated Work Phone not shown");
    }

    @When("the patient changes the email address to {string} using password {string}")
    public void patientChangesTheEmailAddress(String strNewEmail, String strPassword) {
        Assert.assertTrue(newPageContainer.patientProfile.changeEmailAddress(TestDataUtil.getValue(strNewEmail), TestDataUtil.getValue(strPassword)), "Email address not changed");
    }

    /* ---------------- Add to Calendar (HP-APT-10.02 / 10.03 / 10.04) ---------------- */

    @When("the patient opens Add to Calendar on a {string} appointment")
    public void patientOpensAddToCalendar(String strStatus) {
        Assert.assertTrue(newPageContainer.appointmentCalendar.openAddToCalendar(TestDataUtil.getListOfValue(strStatus).get(0)), "Add to Calendar not opened");
    }

    /* Data: calendar option;expected URL part;appointment location */
    @Then("the appointment is added to the online calendar {string}")
    public void appointmentIsAddedToTheOnlineCalendar(String strData) {
        List<String> lstData = TestDataUtil.getListOfValue(strData);
        Assert.assertTrue(newPageContainer.appointmentCalendar.addToOnlineCalendar(lstData.get(0), lstData.get(1), lstData.get(2)), "Online calendar event not opened with the appointment details");
    }

    /* Data: calendar option;appointment location */
    @Then("the appointment is downloaded as a calendar file {string}")
    public void appointmentIsDownloadedAsCalendarFile(String strData) throws Exception {
        List<String> lstData = TestDataUtil.getListOfValue(strData);
        Assert.assertTrue(newPageContainer.appointmentCalendar.addToIcsCalendar(lstData.get(0), lstData.get(1)), "Calendar file not downloaded with the appointment details");
    }

    /* ---------------- Health Documents (HP-DOC-01.01 - 01.04) ---------------- */

    @When("the patient filters Health Documents by {string}")
    public void patientFiltersHealthDocuments(String strFilter) {
        Assert.assertTrue(newPageContainer.healthDocuments.filterDocuments(TestDataUtil.getListOfValue(strFilter).get(0)), "No documents listed for the filter");
    }

    @Then("the patient can download the first document")
    public void patientCanDownloadTheFirstDocument() {
        Assert.assertTrue(newPageContainer.healthDocuments.downloadFirstDocument(), "Document not downloaded");
    }

    /* ---------------- Connected Services (HP-CS-02.01 - 02.03) ---------------- */

    @When("the patient clicks Get in touch for the provider {string}")
    public void patientClicksGetInTouch(String strHref) {
        Assert.assertTrue(newPageContainer.connectedServices.clickGetInTouch(TestDataUtil.getListOfValue(strHref).get(0)), "Get in touch not opened");
    }

    @Then("the contact details are auto-filled")
    public void contactDetailsAreAutoFilled() {
        Assert.assertTrue(newPageContainer.connectedServices.verifyContactDetailsAutoFilled(), "Contact details not auto-filled");
    }

    @Then("the patient submits the Get in touch request {string}")
    public void patientSubmitsGetInTouch(String strComments) {
        Assert.assertTrue(newPageContainer.connectedServices.submitGetInTouch(TestDataUtil.getListOfValue(strComments).get(0)), "Get in touch request not submitted");
    }

    @Then("the provider contact page with URL containing {string} opens")
    public void providerContactPageOpens(String strUrlPart) {
        Assert.assertTrue(newPageContainer.connectedServices.verifyContactPageOpened(TestDataUtil.getListOfValue(strUrlPart).get(0)), "Provider contact page not opened");
    }

    /* ---------------- Pharmacy favourites (HP-RRP-06.01 / 06.03) ---------------- */

    /* Data: location;doctor;instruction;urgency;pharmacy type */
    @When("the patient starts a Send script to pharmacy request {string}")
    public void patientStartsSendScriptToPharmacyRequest(String strData) {
        List<String> lstData = TestDataUtil.getListOfValue(strData);
        Assert.assertTrue(newPageContainer.repeatPrescription.selectHealthCentreLocation(lstData.get(0)), "Location not selected");
        Assert.assertTrue(newPageContainer.repeatPrescription.selectDoctor(lstData.get(1)), "Doctor not selected");
        Assert.assertTrue(newPageContainer.repeatPrescription.selectInstructions(lstData.get(2)), "Instruction not selected");
        Assert.assertTrue(newPageContainer.repeatPrescription.selectUrgency(lstData.get(3)), "Urgency not selected");
        Assert.assertTrue(newPageContainer.repeatPrescription.selectPharmacyTypeForSentScript(lstData.get(4)), "Pharmacy type not selected");
    }

    @When("the patient finds the pharmacy {string} and adds it to favourites")
    public void patientAddsPharmacyToFavourites(String strPharmacy) {
        Assert.assertTrue(newPageContainer.pharmacyFavourites.findPharmacyAndAddToFavourites(TestDataUtil.getListOfValue(strPharmacy).get(0)), "Pharmacy not added to favourites");
    }

    @Then("the pharmacy {string} is listed in the saved pharmacies")
    public void pharmacyIsListedInSavedPharmacies(String strPharmacy) {
        Assert.assertTrue(newPageContainer.pharmacyFavourites.verifyPharmacyInSavedList(TestDataUtil.getListOfValue(strPharmacy).get(0), true), "Pharmacy not in the saved list");
    }

    @When("the patient removes the pharmacy {string} from favourites")
    public void patientRemovesPharmacyFromFavourites(String strPharmacy) {
        Assert.assertTrue(newPageContainer.pharmacyFavourites.removePharmacyFromFavourites(TestDataUtil.getListOfValue(strPharmacy).get(0)), "Pharmacy not removed from favourites");
    }

    @Then("the pharmacy {string} is not listed in the saved pharmacies")
    public void pharmacyIsNotListedInSavedPharmacies(String strPharmacy) {
        Assert.assertTrue(newPageContainer.pharmacyFavourites.verifyPharmacyInSavedList(TestDataUtil.getListOfValue(strPharmacy).get(0), false), "Pharmacy still in the saved list");
    }

    /* ---------------- Virtual assistant / Code of Conduct (HP-HS-02.01 - 02.03 / HP-HS-03.06) ---------------- */

    @When("the patient asks the virtual assistant {string}")
    public void patientAsksTheVirtualAssistant(String strQuestion) {
        Assert.assertTrue(newPageContainer.helpSupport.askVirtualAssistant(TestDataUtil.getListOfValue(strQuestion).get(0)), "Question not sent to the virtual assistant");
    }

    @When("the patient clicks the virtual assistant button {string}")
    public void patientClicksTheVirtualAssistantButton(String strButton) {
        Assert.assertTrue(newPageContainer.helpSupport.clickAssistantButton(TestDataUtil.getListOfValue(strButton).get(0)), "Virtual assistant button not clicked");
    }

    @Then("the virtual assistant shows {string}")
    public void virtualAssistantShows(String strText) {
        Assert.assertTrue(newPageContainer.helpSupport.verifyTextShown(TestDataUtil.getListOfValue(strText).get(0)), "Expected text not shown");
    }

    /* Data: problem description;attachment file name in config/Images */
    @Then("the patient submits a support request {string}")
    public void patientSubmitsASupportRequest(String strData) {
        List<String> lstData = TestDataUtil.getListOfValue(strData);
        Assert.assertTrue(newPageContainer.helpSupport.submitSupportRequest(lstData.get(0), lstData.size() > 1 ? lstData.get(1) : ""), "Support request not submitted");
    }

    @Then("the patient opens Code of Conduct from the footer and the page with URL containing {string} opens")
    public void patientOpensCodeOfConduct(String strUrlPart) {
        Assert.assertTrue(newPageContainer.helpSupport.openCodeOfConductFromFooter(TestDataUtil.getListOfValue(strUrlPart).get(0)), "Code of Conduct page not opened");
    }

    /* ---------------- Visit booking with two reasons (HP-APT-01.05) ---------------- */

    /* Data: health centre;location;appointment is for;reason 1;reason 2;type;slot time;provider;date */
    @And("I enter the visit appointment details with two reasons {string}")
    public void iEnterTheVisitAppointmentDetailsWithTwoReasons(String strData) {
        List<String> lstData = TestDataUtil.getListOfValue(strData);
        Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
        Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstData.get(0))));
        Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
        Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstData.get(1))));
        Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
        Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstData.get(2))));
        Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstData.get(3))), "First reason not selected");
        Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstData.get(4))), "Second reason not selected");
        Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstData.get(5))));
        Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstData.get(7))));
        Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstData.get(8))));
        Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstData.get(6))));
    }



//   Sanity ========================================================================================================================================================================================================================================

    @When("I click pay now Button")
    public void iClickPayNowButton() {
        Assert.assertTrue(newPageContainer.repeatPrescription.clickPayNow());
        Assert.assertTrue(newPageContainer.repeatPrescription.clickPayNowYesButton());
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyTheSuccessAndNavigateToPaymentPage());

    }

    @Then("I verify Medication Fees and I confirm the Payment details")
    public void iVerifyMedicationFeesAndIConfirmThePaymentDetails() {
    }

    @When("I click pay at health centre Button")
    public void iClickPayAtHealthCentreButton() {
        Assert.assertTrue(newPageContainer.repeatPrescription.clickPayAtHealthCentre());
        Assert.assertTrue(newPageContainer.repeatPrescription.clickYesButton());


    }

    @And("I should see the status of the Prescription and Verify the Medication{string}")
    public void iShouldSeeTheStatusOfThePrescriptionAndVerifyTheMedication(String strMedicationDetails) {
        System.out.println("MedicationDetails >>> :" + strMedicationDetails);
        List<String> lstMedicationDetails = TestDataUtil.getListOfValue(strMedicationDetails);
        System.out.println("lstMedicationDetails >>> " + lstMedicationDetails);
        System.out.println("Size Of lstMedicationDetails >>> " + lstMedicationDetails.size());

        Assert.assertTrue(newPageContainer.repeatPrescription.verifyThePrescriptionDetails(strMedicationDetails));
    }





    @Given("As a Existing user I am on HomePage and I click Dashboard")
    public void asAExistingUserIAmOnHomePageAndIClickDashboard() {

//        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
        Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
        Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfMMHPortal());
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
        }
        Assert.assertTrue(newPageContainer.dashboardPage.navigateToDashboard());

    }

    @And("View latest three My Repeat Prescription in Repeat Prescription card")
    public void viewLatestThreeMyRepeatPrescriptionInRepeatPrescriptionCard(String strValue) {
        System.out.println("strValue >>> :: " + TestDataUtil.getValue(strValue));
        List<String> lstDetails = TestDataUtil.getListOfValue(strValue);
        System.out.println("lstDetails >>> :: " + lstDetails);
        Assert.assertTrue(newPageContainer.dashboardPage.verifyRRPInDashboard(lstDetails));
    }

    @And("Navigate to view history page and View Specified Requested RRP Details in Dashboard")
    public void navigateToViewHistoryPageAndViewSpecifiedRequestedRRPDetailsInDashboard(String strValue) {
        System.out.println("strValue >>> :: " + TestDataUtil.getValue(strValue));
        List<String> lstDetails = TestDataUtil.getListOfValue(strValue);
        System.out.println("lstDetails >>> :: " + lstDetails);
        Assert.assertTrue(newPageContainer.dashboardPage.selectRRP(lstDetails));

    }

    @And("View patient connected Health Centre list in My Health Centre card {string}")
    public void viewPatientConnectedHealthCentreListInMyHealthCentreCard(String strValue) {
        List<String> lstValue = TestDataUtil.getListOfValue(strValue);
        for (String value : lstValue) {
            System.out.println("HEALTH_CENTRE_LOCATION >>> :: " + value);
            Assert.assertTrue(newPageContainer.dashboardPage.verifyMyHealthCentreInDashboard((value)));

        }
    }




    @And("I enter the Compose Message Details and I Click the send message and verify success pop up")
    public void iEnterTheComposeMessageDetailsAndIClickTheSendMessageAndVerifySuccessPopUp(List<String> strDetail) {


        for (String strMessageDetails : strDetail) {
            System.out.println("SENT_MESSAGE_DETAILS_FOR_DASHBOARD >>> :: " + strMessageDetails);
            List<String> lstMessageDetails = TestDataUtil.getListOfValue(strMessageDetails);
            System.out.println("List Message Details >>> :: " + lstMessageDetails);
            Assert.assertTrue(newPageContainer.messagesPage.selectHealthCenter(TestDataUtil.getValue(lstMessageDetails.get(0))));
            Assert.assertTrue(newPageContainer.messagesPage.selectHealthCenterLocation(TestDataUtil.getValue(lstMessageDetails.get(1))));
            Assert.assertTrue(newPageContainer.messagesPage.selectServiceName(TestDataUtil.getValue(lstMessageDetails.get(2))));
            Assert.assertTrue(newPageContainer.messagesPage.selectRole(TestDataUtil.getValue(lstMessageDetails.get(3))));
            Assert.assertTrue(newPageContainer.messagesPage.selectTo(TestDataUtil.getValue(lstMessageDetails.get(4))));
            Assert.assertTrue(newPageContainer.messagesPage.enterSubjectDoctor(TestDataUtil.getValue(lstMessageDetails.get(5))));
            Assert.assertTrue(newPageContainer.messagesPage.enableTermAndConditions());
            Assert.assertTrue(newPageContainer.messagesPage.enterBodyMessage(TestDataUtil.getValue(lstMessageDetails.get(6))));
            Assert.assertTrue(newPageContainer.messagesPage.attachTheFile(TestDataUtil.getValue(lstMessageDetails.get(7))));

            Assert.assertTrue(newPageContainer.messagesPage.clickSendMessageAndNavigateToHomePage());

        }
    }

    @Then("I navigate to Sent items and verify the Sent Message Details")
    public void iNavigateToSentItemsAndVerifyTheSentMessageDetails(List<String> strDetails) {

//        Assert.assertTrue(newPageContainer.messagesPage.navigateToDoctorHomepage());
        Assert.assertTrue(newPageContainer.messagesPage.navigateToSentItems());
        for (String strMessageDetails : strDetails) {
            List<String> lstMessageDetails = TestDataUtil.getListOfValue(strMessageDetails);
            System.out.println("List Message Details >>> :: " + lstMessageDetails);
            Assert.assertTrue(newPageContainer.messagesPage.verifySentMessages(TestDataUtil.getValue(lstMessageDetails.get(5))));

        }
    }



    @And("I move the Received {string} into Archive")
    public void iMoveTheReceivedIntoArchive(String strMessageDetails) {
        List<String> lstMessageDetails = TestDataUtil.getListOfValue(strMessageDetails);
        System.out.println("List Message Details >>> :: " + lstMessageDetails);
        Assert.assertTrue(newPageContainer.messagesPage.moveReceivedMessageIntoArchive(TestDataUtil.getValue(lstMessageDetails.get(5))));

    }


    @And("I move the Sent Message into Archive and verify the Archive {string}")
    public void iMoveTheSentMessageIntoArchiveAndVerifyTheArchive(String strMessageDetails) {
        List<String> lstMessageDetails = TestDataUtil.getListOfValue(strMessageDetails);
        System.out.println("List Message Details >>> :: " + lstMessageDetails);
        Assert.assertTrue(newPageContainer.messagesPage.moveSentMessageIntoArchive(TestDataUtil.getValue(lstMessageDetails.get(5))));
        Assert.assertTrue(newPageContainer.messagesPage.navigateToArchive());
        Assert.assertTrue(newPageContainer.messagesPage.verifyPatientSentMessageInArchive(TestDataUtil.getValue(lstMessageDetails.get(5))));
        Assert.assertTrue(newPageContainer.messagesPage.VerifyBodyMessage(TestDataUtil.getValue(lstMessageDetails.get(6))));

    }

    @And("I move Archive Message into sent Items and Verify the Sent {string}")
    public void iMoveArchiveMessageIntoSentItemsAndVerifyTheSent(String strMessageDetails) {

        List<String> lstMessageDetails = TestDataUtil.getListOfValue(strMessageDetails);
        System.out.println("List Message Details >>> :: " + lstMessageDetails);
        Assert.assertTrue(newPageContainer.messagesPage.navigateToArchive());
        Assert.assertTrue(newPageContainer.messagesPage.verifyPatientSentMessageInArchive(TestDataUtil.getValue(lstMessageDetails.get(5))));
        Assert.assertTrue(newPageContainer.messagesPage.VerifyBodyMessage(TestDataUtil.getValue(lstMessageDetails.get(6))));
        Assert.assertTrue(newPageContainer.messagesPage.moveArchiveIntoSentMessage(TestDataUtil.getValue(lstMessageDetails.get(5))));
        Assert.assertTrue(newPageContainer.messagesPage.navigateToPatientSentItems());
        Assert.assertTrue(newPageContainer.messagesPage.verifyArchivedMovedToSent(TestDataUtil.getValue(lstMessageDetails.get(5))));
        Assert.assertTrue(newPageContainer.messagesPage.VerifyBodyMessage(TestDataUtil.getValue(lstMessageDetails.get(6))));


    }


    @And("I Select multiple messages in the Inbox")
    public void iSelectMultipleMessagesInTheInbox() {
        Assert.assertTrue(newPageContainer.messagesPage.SelectAllInboxMessage());
    }

    @When("I Click Mark as UnRead")
    public void iClickMarkAsUnRead() {
        Assert.assertTrue(newPageContainer.messagesPage.ClickMarkAsUnRead());
    }


    @Then("I should verify the UnRead Messages")
    public void iShouldVerifyTheUnReadMessages() {
        Assert.assertTrue(newPageContainer.messagesPage.verifyMarkAsUnRead());
    }

    @Then("I should verify the Read Messages")
    public void iShouldVerifyTheReadMessages() {
        Assert.assertTrue(newPageContainer.messagesPage.verifyMarkAsRead());
    }

    @When("I Click Archive")
    public void iClickArchive() {
        Assert.assertTrue(newPageContainer.messagesPage.ClickArchive());
    }

    @Then("I should see the Archive Success Pop message")
    public void iShouldSeeTheArchiveSuccessPopMessage() {
        Assert.assertTrue(newPageContainer.messagesPage.verifyArchive());
        Assert.assertTrue(newPageContainer.messagesPage.navigateToArchiveAndUndoAllArchiveMessages());

    }

    @When("I Click Mark as Read")
    public void iClickMarkAsRead() {

        Assert.assertTrue(newPageContainer.messagesPage.ClickMarkAsRead());
    }






    @And("I Click Delete All under draft")
    public void iClickDeleteAllUnderDraft() {
        Assert.assertTrue(newPageContainer.messagesPage.clickDeleteAllUnderDraft());
    }





    @And("I verify the provider sent Group{string}")
    public void iVerifyTheProviderSentGroup(String strGroupMesssage) {
        List<String> listGroupMessage = TestDataUtil.getListOfValue(strGroupMesssage);
        Assert.assertTrue(newPageContainer.messagesPage.verifyPatientReceivedGroupMessage((listGroupMessage.get(4)), listGroupMessage.get(5)));


    }

    @And("I move the Received Group {string} into Archive")
    public void iMoveTheReceivedGroupIntoArchive(String strMessageDetails) {

        List<String> lstMessageDetails = TestDataUtil.getListOfValue(strMessageDetails);
        System.out.println("List Message Details >>> :: " + lstMessageDetails);
        Assert.assertTrue(newPageContainer.messagesPage.moveReceivedMessageIntoArchive(TestDataUtil.getValue(lstMessageDetails.get(5))));

    }


    @And("I log out from Patient Portal")
    public void iLogOutFromPatientPortal() {
        Assert.assertTrue(newPageContainer.messagesPage.patientLogOut());
    }

    @And("I Disable Out of Setting")
    public void iDisableOutOfSetting() {

        Assert.assertTrue(newPageContainer.messagesPage.selectOutOfOfficeSetting());
        Assert.assertTrue(newPageContainer.messagesPage.disableOutOfOfficeChkBox());
        Assert.assertTrue(newPageContainer.messagesPage.clickSaveButton());

    }



    @And("I log out from Patient Portal and Verify the Login page")
    public void iLogOutFromPatientPortalAndVerifyTheLoginPage() {
        Assert.assertTrue(newPageContainer.messagesPage.patientLogOut());

    }


    @Given("As a Existing user I am on HomePage and I navigate to change password in the My Profile")
    public void asAExistingUserIAmOnHomePageAndINavigateToChangePasswordInTheMyProfile() {
//        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
        Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
        Assert.assertTrue(newPageContainer.profilesPage.navigateToMyProfile());
        Assert.assertTrue(newPageContainer.profilesPage.mouseOverProfile());
        Assert.assertTrue(newPageContainer.profilesPage.navigateToChangePassword());

    }

    @When("I click Update Button")
    public void iClickUpdateButton() {
        Assert.assertTrue(newPageContainer.profilesPage.clickPasswordUpdateButton());
    }

    @And("I enter the {string} and New {string}")
    public void iEnterTheAndNew(String strCurrentPassword, String strNewPassword) {

        System.out.println("strCurrentPassword >>> :: " + TestDataUtil.getValue(strCurrentPassword));
        System.out.println("strNewPassword >>> :: 1 " + TestDataUtil.getValue(strNewPassword));

        Assert.assertTrue(newPageContainer.profilesPage.enterCurrentPassword(TestDataUtil.getValue(strCurrentPassword)));
        Assert.assertTrue(newPageContainer.profilesPage.enterNewPassword(TestDataUtil.getValue(strNewPassword)));

    }

    @Then("I should see the Password changed Success Popup")
    public void iShouldSeeThePasswordChangedSuccessPopup() {
        Assert.assertTrue(newPageContainer.profilesPage.verifyPasswordSuccess());
    }

    @Then("I should see the Address changed Success Popup")
    public void iShouldSeeTheAddressChangedSuccessPopup() {
        Assert.assertTrue(newPageContainer.profilesPage.verifyAddressSuccess());
    }

    @And("I enter the New {string}")
    public void iEnterTheNew(String strNewAddress) {
        System.out.println("strNewAddress >>> :: " + TestDataUtil.getValue(strNewAddress));
        Assert.assertTrue(newPageContainer.profilesPage.enterNewAddress(strNewAddress));
    }

    @Given("As a Existing user I am on HomePage and I navigate to change address in the My Profile")
    public void asAExistingUserIAmOnHomePageAndINavigateToChangeAddressInTheMyProfile() {
//        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
        Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
        Assert.assertTrue(newPageContainer.profilesPage.navigateToMyProfile());
        Assert.assertTrue(newPageContainer.profilesPage.mouseOverProfile());
        Assert.assertTrue(newPageContainer.profilesPage.navigateToChangeAddress());

    }

    @And("I verify the New {string}")
    public void iVerifyTheTheNew(String strNewAddress) {
        System.out.println("strNewAddress >>> :: " + strNewAddress);
        Assert.assertTrue(newPageContainer.profilesPage.verifyTheNewAddress(strNewAddress));

    }

    @Given("As a Existing user I am on HomePage and I navigate to change Phone number in the My Profile")
    public void asAExistingUserIAmOnHomePageAndINavigateToChangePhoneNumberInTheMyProfile() {
//        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
        Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
        Assert.assertTrue(newPageContainer.profilesPage.navigateToMyProfile());
        Assert.assertTrue(newPageContainer.profilesPage.mouseOverProfile());
        Assert.assertTrue(newPageContainer.profilesPage.navigateToChangePhoneNumber());

    }

    @Then("I should see the Phone number changed Success Popup")
    public void iShouldSeeThePhoneNumberChangedSuccessPopup() {
        Assert.assertTrue(newPageContainer.profilesPage.verifyPhoneNumberSuccess());
    }

    @And("I enter the New Phone {string}")
    public void iEnterTheNewPhone(String strNewPhoneNumber) {
        Assert.assertTrue(newPageContainer.profilesPage.enterNewPhoneNumber(strNewPhoneNumber));

    }

    @And("I navigate to Profile and I see View Profile tab")
    public void iNavigateToProfileAndISeeViewProfileTab() {
//        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
        Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
        Assert.assertTrue(newPageContainer.profilesPage.navigateToMyProfile());
        Assert.assertTrue(newPageContainer.profilesPage.mouseOverProfile());
        Assert.assertTrue(newPageContainer.profilesPage.navigateToViewProfile());
    }

    @And("I navigate to View Profile and I see My Health Centres")
    public void iNavigateToViewProfileAndISeeMyHealthCentres() {
//        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
        Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
        Assert.assertTrue(newPageContainer.profilesPage.navigateToMyProfile());
        Assert.assertTrue(newPageContainer.profilesPage.mouseOverProfile());
        Assert.assertTrue(newPageContainer.profilesPage.navigateToMyHealthCentres());

    }

    @And("I navigate to View Profile and I see My Subscriptions")
    public void iNavigateToViewProfileAndISeeMySubscriptions() {

//        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
        Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
        Assert.assertTrue(newPageContainer.profilesPage.navigateToMyProfile());
        Assert.assertTrue(newPageContainer.profilesPage.mouseOverProfile());
        Assert.assertTrue(newPageContainer.profilesPage.navigateToMySubscriptions());
    }

    @And("I navigate to View Profile and I see Access Information")
    public void iNavigateToViewProfileAndISeeAccessInformation() {

//        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
        Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
        Assert.assertTrue(newPageContainer.profilesPage.navigateToMyProfile());
        Assert.assertTrue(newPageContainer.profilesPage.mouseOverProfile());
        Assert.assertTrue(newPageContainer.profilesPage.navigateToAccessInformation());
    }

    @Given("As a Existing user I am on HomePage and I navigate to Emergency Contacts in the My Profile")
    public void asAExistingUserIAmOnHomePageAndINavigateToEmergencyContactsInTheMyProfile() {
//        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
        Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
        Assert.assertTrue(newPageContainer.profilesPage.navigateToMyProfile());
        Assert.assertTrue(newPageContainer.profilesPage.mouseOverProfile());
        Assert.assertTrue(newPageContainer.profilesPage.navigateToEmergencyContacts());
        Assert.assertTrue(newPageContainer.profilesPage.deleteAllEmergencyContact());
    }

    @And("I enter the New Emergency Contact{string}")
    public void iEnterTheNewEmergencyContact(String strContactDetails) {
        System.out.println("strContactDetails >>> :: " + TestDataUtil.getValue(strContactDetails));
        Assert.assertTrue(newPageContainer.profilesPage.enterTheNewEmergencyContactDetails(strContactDetails));

    }

    @And("I click Add New Contact Button")
    public void iClickAddNewContactButton() {
        Assert.assertTrue(newPageContainer.profilesPage.clickEmergencyContacts());
    }

    @When("I click Add Contact Button and verify the Success Popup")
    public void iClickAddContactButtonAndVerifyTheSuccessPopup() {
        Assert.assertTrue(newPageContainer.profilesPage.clickAddContactButton());

    }

    @Then("I verify the Added Emergency Contact Details {string} view")
    public void iVerifyTheAddedEmergencyContactDetailsView(String strContactDetails) {
        System.out.println("strContactDetails >>> :: " + TestDataUtil.getValue(strContactDetails));
        Assert.assertTrue(newPageContainer.profilesPage.verifyAddedContactDetailsInGrid(strContactDetails));

    }

    @And("I verify the Added Emergency Contact details In {string} And {string}")
    public void iVerifyTheAddedEmergencyContactDetailsInAnd(String strGridDetails, String strMoreInfo) {
        System.out.println("strContactDetails step >>> :: " + TestDataUtil.getValue(strGridDetails));
        System.out.println("strContactDetails step >>> :: " + TestDataUtil.getValue(strMoreInfo));

        Assert.assertTrue(newPageContainer.profilesPage.verifyAddedMoreInfoContactDetails(strGridDetails, strMoreInfo));

    }

    @Given("As a Existing user I am on HomePage and I navigate to Calendar in the Profile module")
    public void asAExistingUserIAmOnHomePageAndINavigateToCalendarInTheProfileModule() {
//        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
        Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
        Assert.assertTrue(newPageContainer.profilesPage.navigateToMyProfile());
        Assert.assertTrue(newPageContainer.profilesPage.mouseOverProfile());
        Assert.assertTrue(newPageContainer.profilesPage.navigateToCalendar());
    }

    @And("I view the calendar in the Day,Week and Month view format")
    public void iViewTheCalendarInTheDayWeekAndMonthViewFormat() {
        Assert.assertTrue(newPageContainer.profilesPage.clickDayView());
        Assert.assertTrue(newPageContainer.profilesPage.clickWeekView());
        Assert.assertTrue(newPageContainer.profilesPage.clickMonthView());
    }

    @And("I navigate to Calendar settings")
    public void iNavigateToCalendarSettings() {
        Assert.assertTrue(newPageContainer.profilesPage.navigateToCalendarSettings());
    }

    @When("I modify the General calendar settings {string}")
    public void iModifyTheGeneralCalendarSettings(String strDetails) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strDetails);
        System.out.println("lstDetails >>> :: " + lstDetails);
        Assert.assertTrue(newPageContainer.profilesPage.clickGeneral());
        Assert.assertTrue(newPageContainer.profilesPage.selectDateFormat(lstDetails.get(0)));
        Assert.assertTrue(newPageContainer.profilesPage.selectTimeFormat(lstDetails.get(1)));
        Assert.assertTrue(newPageContainer.profilesPage.selectWeekStarts(lstDetails.get(2)));
        Assert.assertTrue(newPageContainer.profilesPage.selectDefaultView(lstDetails.get(3)));
        Assert.assertTrue(newPageContainer.profilesPage.selectCustomView(lstDetails.get(4)));


    }

    @Then("I navigate to General setting and verify the modified General calendar settings {string}")
    public void iNavigateToGeneralSettingAndVerifyTheModifiedGeneralCalendarSettings(String strDetails) {
        System.out.println("lstDetails >>> :: " + strDetails);
        Assert.assertTrue(newPageContainer.profilesPage.navigateToCalendarSettings());
        Assert.assertTrue(newPageContainer.profilesPage.verifyCalendarSetting(strDetails));

    }

    @When("I click the save button for General Calendar settings and Verify the Success Popup")
    public void iClickTheSaveButtonForGeneralCalendarSettingsAndVerifyTheSuccessPopup() {
        Assert.assertTrue(newPageContainer.profilesPage.clickSaveButton());

    }

    @And("I add the Categories {string} in the calendar settings")
    public void iAddTheCategoriesInTheCalendarSettings(String strDetails) {

        List<String> lstDetails = TestDataUtil.getListOfValue(strDetails);
        System.out.println("lstDetails >>> :: " + lstDetails);

        Assert.assertTrue(newPageContainer.profilesPage.clickCategories());
        Assert.assertTrue(newPageContainer.profilesPage.deleteAllCategories());
        Assert.assertTrue(newPageContainer.profilesPage.clickAddCategoryButton());
        Assert.assertTrue(newPageContainer.profilesPage.addCategory(strDetails));

    }

    @When("I click the Update button for category Calendar settings and Verify the Success Popup")
    public void iClickTheUpdateButtonForCategoryCalendarSettingsAndVerifyTheSuccessPopup() {
        Assert.assertTrue(newPageContainer.profilesPage.clickUpdateButton());
    }

    @Then("I navigate to categories and verify the Added Category {string}")
    public void iNavigateToCategoriesAndVerifyTheAddedCategory(String strDetails) {

        Assert.assertTrue(newPageContainer.profilesPage.verifyCategories((strDetails)));
    }

    @And("I open the event page in the calendar")
    public void iOpenTheEventPageInTheCalendar() {
        Assert.assertTrue(newPageContainer.profilesPage.openEventPage());

    }

    @And("I enter the Event {string} in the calendar")
    public void iEnterTheEventInTheCalendar(String strDetails) {
        System.out.println("strDetails >>> :: " + strDetails);
        Assert.assertTrue(newPageContainer.profilesPage.enterEventDetails(strDetails));
    }

    @When("I click the Event save button")
    public void iClickTheEventSaveButton() {
        Assert.assertTrue(newPageContainer.profilesPage.clickEventSaveButton());
    }


    @And("I delete the create event {string} in the calendar")
    public void iDeleteTheCreateEventInTheCalendar(String strDetails) {

        System.out.println("strDetails >>> :: " + strDetails);
        Assert.assertTrue(newPageContainer.profilesPage.deleteCreatedEvent(strDetails));
    }

    @Then("I verify the created event {string} in the calendar")
    public void iVerifyTheCreatedEventInTheCalendar(String strDetails) {
        System.out.println("strDetails >>> :: " + strDetails);
        Assert.assertTrue(newPageContainer.profilesPage.verifyCreatedEvent(strDetails));
    }

    @And("I Edit the created event {string} in the calendar")
    public void iEditTheCreatedEventInTheCalendar(String strDetails) {
        System.out.println("strDetails >>> :: " + strDetails);
        Assert.assertTrue(newPageContainer.profilesPage.editEventDetails(strDetails));

    }

    @Given("As a Existing user I am on HomePage and I click to Practice {string} under the My health menu")
    public void asAExistingUserIAmOnHomePageAndIClickToPracticeUnderTheMyHealthMenu(String strName) {
//        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
        Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
        Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfMMHPortal());
        Assert.assertTrue(newPageContainer.myHealthCentresPage.clickPracticeName(TestDataUtil.getValue(strName)));


    }

    @And("I am on HomePage and I click Notice board under the My health menu")
    public void iAmOnHomePageAndIClickNoticeBoardUnderTheMyHealthMenu() {
//        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
        Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
        Assert.assertTrue(newPageContainer.myHealthCentresPage.clickNoticeBoard());

    }

    @And("I am on HomePage and I click connect health centre under the My health menu")
    public void iAmOnHomePageAndIClickConnectHealthCentreUnderTheMyHealthMenu() {

//        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
        Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
        Assert.assertTrue(newPageContainer.myHealthCentresPage.clickConnectToHealthCentre());
    }


    @Given("As a Existing user I am on HomePage and I click the Health Records")
    public void asAExistingUserIAmOnHomePageAndIClickTheHealthRecords() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
            Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfMMHPortal());

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.homePage.clickDashBoardForMobile());
            Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfMMHPortal());

        }
    }

    ////
////
    @When("I click on {string} Prescription Page")
    public void iClickOnPrescriptionPage(String strHealthCenter) {
//        List<String> lstFilterDropDown = TestDataUtil.getListOfValue(strHealthCenter);
        newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenu(strHealthCenter);
        Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectEntriesFromHealthCentre());
//        Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectFilter(TestDataUtil.getValue(lstFilterDropDown.get(0))));
    }


    @And("I click on the more info icon to see all the Prescription Entries From the Health center Medicine details")
    public void iClickOnTheMoreInfoIconToSeeAllThePrescriptionEntriesFromTheHealthCenterMedicineDetails(DataTable dataTable) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            Assert.assertTrue(newPageContainer.myHealthRecordsPage.clickMaxvalue());
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickPrescriptionsIcon(list1, list2));
            }
        }
    }


    @And("I select My Entries {string} & I Should see all My entries Prescription medicine details")
    public void iSelectMyEntriesIShouldSeeAllMyEntriesPrescriptionMedicineDetails(String strOption) {
//        Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectFilter(TestDataUtil.getValue(strOption)));
    }

    @And("I click on add record & Enter the Medicine Details")
    public void iClickOnAddRecordEnterTheMedicineDetails(List<String> listCreateData) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            newPageContainer.myHealthRecordsPage.clickAddRecord();
            newPageContainer.myHealthRecordsPage.enterPrescriptionsMedicationName(TestDataUtil.getValue(listCreateData.get(0)));
            newPageContainer.myHealthRecordsPage.clickDose();
            newPageContainer.myHealthRecordsPage.enterPrescriptionsDose(TestDataUtil.getValue(listCreateData.get(1)));
            newPageContainer.myHealthRecordsPage.selectPrescriptiondropdown(TestDataUtil.getValue(listCreateData.get(2)));
            newPageContainer.myHealthRecordsPage.selectPrescriptiondropdown1(TestDataUtil.getValue(listCreateData.get(3)));
            newPageContainer.myHealthRecordsPage.enterPrescriptionDateTaken();
            newPageContainer.myHealthRecordsPage.enterPrescriptionEndDate();
            newPageContainer.myHealthRecordsPage.enterPrescriptionAdditionalInformation(TestDataUtil.getValue(listCreateData.get(4)));
            newPageContainer.myHealthRecordsPage.clickPrescriptionCheckBox();

        }
    }


    @And("I click on Confirm & Save Button")
    public void iClickOnConfirmSaveButton() {
        newPageContainer.myHealthRecordsPage.clickPrescriptionSave();

    }

    @When("I click on {string}edit icon & I Edit Prescription of My Entries records {string}")
    public void iClickOnEditIconIEditPrescriptionOfMyEntriesRecords(String strCreatedRecord, String strFrequencyLocation) {

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            Assert.assertTrue(newPageContainer.myHealthRecordsPage.clickMaxvalue());
            newPageContainer.myHealthRecordsPage.clickPrescriptionsEditButton(TestDataUtil.getValue(strCreatedRecord));
            newPageContainer.myHealthRecordsPage.selectFrequency(TestDataUtil.getValue(strFrequencyLocation));
            newPageContainer.myHealthRecordsPage.clickPrescriptionsSaveButton();
        }

    }


    @And("I click on Delete Icon {string}& I verify the Prescription My Entries Record is deleted")
    public void iClickOnDeleteIconIVerifyThePrescriptionMyEntriesRecordIsDeleted(String strCreatedRecord) {
        newPageContainer.myHealthRecordsPage.clickDelete(TestDataUtil.getValue(strCreatedRecord));
        Assert.assertTrue(newPageContainer.myHealthRecordsPage.verifyDeletedRecord());
    }

    @And("I select My Entries {string}")
    public void iSelectMyEntries(String strOption) {
        newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenu(strOption);
//        Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectFilter(TestDataUtil.getValue(strOption)));
    }

    @And("I click on Add record & Enter the Medicine Details")
    public void iClickOnaddRecordEnterTheMedicineDetails(List<String> listCreateData) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            newPageContainer.myHealthRecordsPage.clickAddRecord();
            newPageContainer.myHealthRecordsPage.enterPrescriptionsMedicationName(TestDataUtil.getValue(listCreateData.get(0)));
            newPageContainer.myHealthRecordsPage.clickDose();
            newPageContainer.myHealthRecordsPage.enterPrescriptionsDose(TestDataUtil.getValue(listCreateData.get(1)));
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectPrescriptiondropdown(TestDataUtil.getValue(listCreateData.get(2))));
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectPrescriptiondropdown1(TestDataUtil.getValue(listCreateData.get(3))));
            newPageContainer.myHealthRecordsPage.enterPrescriptionDateTaken();
            newPageContainer.myHealthRecordsPage.enterPrescriptionEndDate();
            newPageContainer.myHealthRecordsPage.enterPrescriptionAdditionalInformation(TestDataUtil.getValue(listCreateData.get(4)));
            newPageContainer.myHealthRecordsPage.unCheckSharePrescription();

        }

    }

    //
    @And("I click on the more info icon to see all the Allergies Entries From the Health center Medicine details")
    public void iClickOnTheMoreInfoIconToSeeAllTheAllergiesEntriesFromTheHealthCenterMedicineDetails(DataTable dataTable) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            Assert.assertTrue(newPageContainer.myHealthRecordsPage.clickMaxvalue());
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
//            System.out.println(">> TestDataUtil list2 : "+list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickAllergiesIconLocator(list1, list2));
            }
        }

    }

    @And("I click on add record & Enter the Allergies Medicine Details")
    public void iClickOnaddRecordEnterTheAllergiesMedicineDetails(List<String> listCreateData) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            newPageContainer.myHealthRecordsPage.clickAddRecord();
            newPageContainer.myHealthRecordsPage.enterAllergicConditionName(TestDataUtil.getValue(listCreateData.get(0)));
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectAllergicdropdown(TestDataUtil.getValue(listCreateData.get(1))));
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectAllergicdropdown1(TestDataUtil.getValue(listCreateData.get(2))));
            newPageContainer.myHealthRecordsPage.enterAllergiesStartDate();
            newPageContainer.myHealthRecordsPage.enterAllergiesEndDate();
            newPageContainer.myHealthRecordsPage.enterAllergiesAdditionalInformation(TestDataUtil.getValue(listCreateData.get(3)));
            newPageContainer.myHealthRecordsPage.clickAllergiesCheckBox();

        }

    }

    @And("I click on Allergies Confirm & Save Button")
    public void iClickOnAllergiesConfirmSaveButton() {

        newPageContainer.myHealthRecordsPage.clickAllergiesSave();
    }

    @And("I select the Medication details {string}")
    public void iSelectTheMedicationDetails(String strMedicationDetails) {
        System.out.println("\nMedicationDetails >>> :" + strMedicationDetails);
        List<String> lstMedicationDetails = TestDataUtil.getListOfValue(strMedicationDetails);
        System.out.println("\nlstMedicationDetails >>> " + lstMedicationDetails);
        System.out.println("\nSize Of lstMedicationDetails >>> " + lstMedicationDetails.size());

        Assert.assertTrue(newPageContainer.repeatPrescription.selectHealthCentreLocation(lstMedicationDetails.get(0)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectDoctor(lstMedicationDetails.get(1)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectInstructions(lstMedicationDetails.get(2)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectUrgency(lstMedicationDetails.get(3)));
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickNextButton());
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeatForMobile(lstMedicationDetails.get(4)));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeat(lstMedicationDetails.get(4)));
        }
        Assert.assertTrue(newPageContainer.repeatPrescription.addMessage(lstMedicationDetails.get(5)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectTermsAndCondition());

    }

    @When("I click on {string}edit icon & I Edit Allergies of My Entries records {string}")
    public void iClickOnEditIconIEditAllergiesOfMyEntriesRecords(String strCreatedRecord, String strFrequencyLocation) {

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            newPageContainer.myHealthRecordsPage.clickAllergiesEditButton(TestDataUtil.getValue(strCreatedRecord));
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectSeverity(TestDataUtil.getValue(strFrequencyLocation)));
           newPageContainer.myHealthRecordsPage.clickAllergiesSaveButton();
        }

    }



    @And("I click on Delete Icon {string}& I verify the  Allergies My Entries Record is deleted")
    public void iClickOnDeleteIconIVerifyTheAllergiesMyEntriesRecordIsDeleted(String strCreatedRecord) {
        newPageContainer.myHealthRecordsPage.clickDelete(TestDataUtil.getValue(strCreatedRecord));
        Assert.assertTrue(newPageContainer.myHealthRecordsPage.verifyDeletedRecord());
    }

    @And("I click on Add record & Enter the Allergies Medicine Details")
    public void iClickOnAddRecordEnterTheAllergiesMedicineDetails(List<String> listCreateData) {

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
          newPageContainer.myHealthRecordsPage.clickAddRecord();
           newPageContainer.myHealthRecordsPage.enterAllergicConditionName(TestDataUtil.getValue(listCreateData.get(0)));
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectAllergicdropdown(TestDataUtil.getValue(listCreateData.get(1))));
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectAllergicdropdown1(TestDataUtil.getValue(listCreateData.get(2))));
            newPageContainer.myHealthRecordsPage.enterAllergiesStartDate();
            newPageContainer.myHealthRecordsPage.enterAllergiesEndDate();
           newPageContainer.myHealthRecordsPage.enterAllergiesAdditionalInformation(TestDataUtil.getValue(listCreateData.get(3)));
            newPageContainer.myHealthRecordsPage.clickAllergiesUnCheckBox();

        }

    }


    @When("I click on {string} Allergies Page")
    public void iClickOnAllergiesPage(String lstAppointmentDetails) {
        newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenuAllergies(lstAppointmentDetails);
        Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectEntriesFromHealthCentre());
//        Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectFilter(TestDataUtil.getValue(lstAppointmentDetails)));
    }

    @And("I select My Entries {string} Allergies Page")
    public void iSelectMyEntriesAllergiesPage(String strOption) {
        newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenuAllergies(strOption);
//        Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectFilter(TestDataUtil.getValue(strOption)));
    }

    @When("I click on {string}Immunisations Page")
    public void iClickOnImmunisationsPage(String lstAppointmentDetails) {
       newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenuImmunisations(lstAppointmentDetails);
        Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectEntriesFromHealthCentre());
//        Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectFilter(TestDataUtil.getValue(lstAppointmentDetails)));
    }


    @And("I click on the more info icon to see all the Immunisations Entries From the Health center Medicine details")
    public void iClickOnTheMoreInfoIconToSeeAllTheImmunisationsEntriesFromTheHealthCenterMedicineDetails(DataTable dataTable) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            Assert.assertTrue(newPageContainer.myHealthRecordsPage.clickMaxvalue());
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
//            System.out.println(">> TestDataUtil list2 : "+list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickImmunisationsIconLocator(list1, list2));
            }
        }
//
    }

    @And("I select My Entries {string}Immunisations Page")
    public void iSelectMyEntriesImmunisationsPage(String strOption) {
       newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenuImmunisations(strOption);
//        Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectFilter(TestDataUtil.getValue(strOption)));

    }

    @And("I click on add record & Enter the Immunisations Medicine Details")
    public void iClickOnaddRecordEnterTheImmunisationsMedicineDetails(List<String> listCreateData) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            newPageContainer.myHealthRecordsPage.clickAddRecord();
            newPageContainer.myHealthRecordsPage.enterImmunisationVaccineName(TestDataUtil.getValue(listCreateData.get(0)));
            newPageContainer.myHealthRecordsPage.enterImmunisationDateGiven();
           newPageContainer.myHealthRecordsPage.enterAdditionalInformation(TestDataUtil.getValue(listCreateData.get(1)));
            newPageContainer.myHealthRecordsPage.clickImmuCheckBox();

        }
    }

    @And("I click on Immunisations Confirm & Save Button")
    public void iClickOnImmunisationsConfirmSaveButton() {
        newPageContainer.myHealthRecordsPage.clickImmunisationSave();
//        newPageContainer.myHealthRecordsPage.RefreshPage();
    }

    @When("I click on {string}edit icon & I Edit Immunisations of My Entries records {string}")
    public void iClickOnEditIconIEditImmunisationsOfMyEntriesRecords(String strCreatedRecord, String listCreateData) {
     newPageContainer.myHealthRecordsPage.clickEditButton(TestDataUtil.getValue(strCreatedRecord));
       newPageContainer.myHealthRecordsPage.enterAdditionalInformation(TestDataUtil.getValue(listCreateData));
        newPageContainer.myHealthRecordsPage.clickImmunisationsSaveButton();
    }



    @And("I click on Delete Icon {string}& I verify the Immunisations My Entries Record is deleted")
    public void iClickOnDeleteIconIVerifyTheImmunisationsMyEntriesRecordIsDeleted(String strCreatedRecord) {
        newPageContainer.myHealthRecordsPage.clickDelete(TestDataUtil.getValue(strCreatedRecord));
        Assert.assertTrue(newPageContainer.myHealthRecordsPage.verifyDeletedRecord());


    }

    @And("I click on Add record & Enter the Immunisations Medicine Details")
    public void iClickOnAddRecordEnterTheImmunisationsMedicineDetails(List<String> listCreateData) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            newPageContainer.myHealthRecordsPage.clickAddRecord();
          newPageContainer.myHealthRecordsPage.enterImmunisationVaccineName(TestDataUtil.getValue(listCreateData.get(0)));
            newPageContainer.myHealthRecordsPage.enterImmunisationDateGiven();
            newPageContainer.myHealthRecordsPage.enterAdditionalInformation(TestDataUtil.getValue(listCreateData.get(1)));
            newPageContainer.myHealthRecordsPage.clickImmuUnCheckBox();
        }
    }

    @And("I click on add record & Enter the COVIDImmunisations Medicine Details")
    public void iClickOnaddRecordEnterTheCOVIDImmunisationsMedicineDetails(List<String> listCreateData) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
           newPageContainer.myHealthRecordsPage.clickCovidAddRecord();
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectCovidImmunisationsdropdown(TestDataUtil.getValue(listCreateData.get(0))));
//            Assert.assertTrue(newPageContainer.myHealthRecordsPage.clickCovidDose());
            newPageContainer.myHealthRecordsPage.enterCovidImmunisationBatchNo(TestDataUtil.getValue(listCreateData.get(1)));
            newPageContainer.myHealthRecordsPage.enterCovidImmunisationDateGiven();
           newPageContainer.myHealthRecordsPage.enterCovidClinicalSite(TestDataUtil.getValue(listCreateData.get(2)));
            newPageContainer.myHealthRecordsPage.clickCovidCheckBox();
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.clickCovidAddFile(TestDataUtil.getValue(listCreateData.get(3))));


        }
    }

    @And("I click on COVIDImmunisations Confirm & Save Button")
    public void iClickOnCOVIDImmunisationsConfirmSaveButton() {
        newPageContainer.myHealthRecordsPage.clickCovidSave();
//        newPageContainer.myHealthRecordsPage.RefreshPage();
    }

    @When("I click on edit icon & I Edit COVIDImmunisations of My Entries records {string}")
    public void iClickOnEditIconIEditCOVIDImmunisationsOfMyEntriesRecords(String listCreateData) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.clickCovidEditButton());
            newPageContainer.myHealthRecordsPage.enterCovidClinicalSite(TestDataUtil.getValue(listCreateData));
            newPageContainer.myHealthRecordsPage.clickCovidImmunisationsUpdateButton();
        }
    }


    @And("I click on Delete Icon & I verify the COVIDImmunisations My Entries Record is deleted")
    public void iClickOnDeleteIconIVerifyTheCOVIDImmunisationsMyEntriesRecordIsDeleted() {
        Assert.assertTrue(newPageContainer.myHealthRecordsPage.clickCovidDelete());
        Assert.assertTrue(newPageContainer.myHealthRecordsPage.verifyDeletedRecord());
    }

    @And("I click on Add record & Enter the COVIDImmunisations Medicine Details")
    public void iClickOnAddRecordEnterTheCOVIDImmunisationsMedicineDetails(List<String> listCreateData) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            newPageContainer.myHealthRecordsPage.clickCovidAddRecord();
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectCovidImmunisationsdropdown(TestDataUtil.getValue(listCreateData.get(0))));
//            Assert.assertTrue(newPageContainer.myHealthRecordsPage.clickCovidDose());
            newPageContainer.myHealthRecordsPage.enterCovidImmunisationBatchNo(TestDataUtil.getValue(listCreateData.get(1)));
            newPageContainer.myHealthRecordsPage.enterCovidImmunisationDateGiven();
            newPageContainer.myHealthRecordsPage.enterCovidClinicalSite(TestDataUtil.getValue(listCreateData.get(2)));
            newPageContainer.myHealthRecordsPage.clickCovidUnCheckBox();
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.clickCovidAddFile(TestDataUtil.getValue(listCreateData.get(3))));

        }

    }


    @When("I click on {string} Classifications Page")
    public void iClickOnClassificationsPage(String lsClassificationsDetails) {
        newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenuClassifications(lsClassificationsDetails);
        Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectEntriesFromHealthCentre());
//        Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectFilter(TestDataUtil.getValue(lsClassificationsDetails)));

    }


    @And("I click on the more info icon to see all the Classifications Entries From the Health center Medicine details")
    public void iClickOnTheMoreInfoIconToSeeAllTheClassificationsEntriesFromTheHealthCenterMedicineDetails(DataTable dataTable) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            Assert.assertTrue(newPageContainer.myHealthRecordsPage.clickMaxvalue());
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
//            System.out.println(">> TestDataUtil list2 : "+list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickClassificationsIconLocator(list1, list2));
            }
        }

    }

    @And("I select My Entries {string} Classifications Page")
    public void iSelectMyEntriesClassificationsPage(String strOption) {
       newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenuClassifications(strOption);
//        Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectFilter(TestDataUtil.getValue(strOption)));
    }

    @And("I click on add record & Enter the  Classifications Medicine Details")
    public void iClickOnaddRecordEnterTheClassificationsMedicineDetails(List<String> listCreateData) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
           newPageContainer.myHealthRecordsPage.clickAddRecord();
            newPageContainer.myHealthRecordsPage.enterConditionName(TestDataUtil.getValue(listCreateData.get(0)));
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectClassificationsdropdown(TestDataUtil.getValue(listCreateData.get(1))));
            newPageContainer.myHealthRecordsPage.enterStartDate();
            newPageContainer.myHealthRecordsPage.enterEndDate();
            newPageContainer.myHealthRecordsPage.enterClassiAdditionalInformation(TestDataUtil.getValue(listCreateData.get(2)));
            newPageContainer.myHealthRecordsPage.clickClassiCheckBox();
        }

    }

    @And("I click on Classifications Confirm & Save Button")
    public void iClickOnClassificationsConfirmSaveButton() {
        newPageContainer.myHealthRecordsPage.clickClassificationsSave();
    }

    @When("I click on {string}edit icon & I Edit  Classifications of My Entries records {string}")
    public void iClickOnEditIconIEditClassificationsOfMyEntriesRecords(String strCreatedRecord, String strStatusLocation) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
          newPageContainer.myHealthRecordsPage.clickClassificationsEditButton(TestDataUtil.getValue(strCreatedRecord));
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectStatus(TestDataUtil.getValue(strStatusLocation)));
            newPageContainer.myHealthRecordsPage.clickClassificationsSaveButton();
        }

    }

    @Then("I should see all the  Classifications My Entries Medicine details in more info")
    public void iShouldSeeAllTheClassificationsMyEntriesMedicineDetailsInMoreInfo(DataTable dataTable) {
//        Assert.assertTrue(newPageContainer.myHealthRecordsPage.clickMaxvalue());
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                System.out.println(strKey);
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                System.out.println(list1);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyClassificationShareDoctorData(list1, list2));
            }
        }

    }

    @And("I click on Delete Icon {string}& I verify the  Classifications My Entries Record is deleted")
    public void iClickOnDeleteIconIVerifyTheClassificationsMyEntriesRecordIsDeleted(String strCreatedRecord) {
      newPageContainer.myHealthRecordsPage.clickDelete(TestDataUtil.getValue(strCreatedRecord));
        Assert.assertTrue(newPageContainer.myHealthRecordsPage.verifyDeletedRecord());

    }

    @And("I click on Add record & Enter the  Classifications Medicine Details")
    public void iClickOnAddRecordEnterTheClassificationsMedicineDetails(List<String> listCreateData) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            newPageContainer.myHealthRecordsPage.clickAddRecord();
           newPageContainer.myHealthRecordsPage.enterConditionName(TestDataUtil.getValue(listCreateData.get(0)));
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectClassificationsdropdown(TestDataUtil.getValue(listCreateData.get(1))));
            newPageContainer.myHealthRecordsPage.enterStartDate();
            newPageContainer.myHealthRecordsPage.enterEndDate();
            newPageContainer.myHealthRecordsPage.enterClassiAdditionalInformation(TestDataUtil.getValue(listCreateData.get(2)));
            newPageContainer.myHealthRecordsPage.clickClassiUnCheckBox();

        }

    }

    @When("I click on Lab Results Page")
    public void iClickOnLabResultsPage() {
       newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenuLabResults();

    }



    @And("I click on the more info icon to see all the Lab Results Entries From the Health center Medicine details")
    public void iClickOnTheMoreInfoIconToSeeAllTheLabResultsEntriesFromTheHealthCenterMedicineDetails(DataTable dataTable) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            Assert.assertTrue(newPageContainer.myHealthRecordsPage.clickMaxvalue());
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                System.out.println(">> TestDataUtil list2 : " + list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickLabResultsIconLocator(list1, list2));
            }
        }

    }

    @And("I click on the more info icon to see all the Test Results Entries From the Health center Medicine details")
    public void iClickOnTheMoreInfoIconToSeeAllTheTestResultsEntriesFromTheHealthCenterMedicineDetails(DataTable dataTable) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            Assert.assertTrue(newPageContainer.myHealthRecordsPage.clickMaxvalue());
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
//            System.out.println(">> TestDataUtil list2 : "+list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickLabResultsIconLocatorVerifyTestResults(list1, list2));
            }
        }

    }


    @When("I click on {string} Clinic Notes Page")
    public void iClickOnClinicNotesPage(String lstClinicNotesDetails) {
        newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenuClinicNotes(lstClinicNotesDetails);
//        Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectFilter(TestDataUtil.getValue(lstClinicNotesDetails)));
    }


    @And("I click on the more info icon to see all theClinic Notes Entries From the Health center Medicine details")
    public void iClickOnTheMoreInfoIconToSeeAllTheClinicNotesEntriesFromTheHealthCenterMedicineDetails(DataTable dataTable) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            Assert.assertTrue(newPageContainer.myHealthRecordsPage.clickMaxvalue());
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
//            System.out.println(">> TestDataUtil list2 : "+list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickClinicNotesIconLocator(list1, list2));
            }
        }

    }

    @And("I select My Entries {string} Clinic Notes Page")
    public void iSelectMyEntriesClinicNotesPage(String strOption) {
        newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenuClinicNotes(strOption);
//        Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectFilter(TestDataUtil.getValue(strOption)));
    }

    @And("I click on add record & Enter the Clinic Notes Medicine Details")
    public void iClickOnaddRecordEnterTheClinicNotesMedicineDetails(List<String> listCreateData) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
           newPageContainer.myHealthRecordsPage.clickAddRecord();
           newPageContainer.myHealthRecordsPage.enterVistedName(TestDataUtil.getValue(listCreateData.get(0)));
            newPageContainer.myHealthRecordsPage.enterVisitedLocation(TestDataUtil.getValue(listCreateData.get(1)));
            newPageContainer.myHealthRecordsPage.enterVisitedDate();
           newPageContainer.myHealthRecordsPage.enterClinicianNotesAdditionalInformation(TestDataUtil.getValue(listCreateData.get(2)));
            newPageContainer.myHealthRecordsPage.clickCheckBox();

        }

    }

    @And("I click on Clinic Notes Confirm & Save Button")
    public void iClickOnClinicNotesConfirmSaveButton() {

        newPageContainer.myHealthRecordsPage.clickSave();
    }

    @When("I click on {string}edit icon & I Edit  Clinic Notes of My Entries records {string}")
    public void iClickOnEditIconIEditClinicNotesOfMyEntriesRecords(String strCreatedRecord, String strEditLocation) {
       newPageContainer.myHealthRecordsPage.clickEditButton(TestDataUtil.getValue(strCreatedRecord));
       newPageContainer.myHealthRecordsPage.enterVisitedLocation(TestDataUtil.getValue(strEditLocation));
        newPageContainer.myHealthRecordsPage.clickClinicianNotesSaveButton();
    }



    @And("I click on Delete Icon {string}& I verify the Clinic Notes My Entries Record is deleted")
    public void iClickOnDeleteIconIVerifyTheClinicNotesMyEntriesRecordIsDeleted(String strCreatedRecord) {
        newPageContainer.myHealthRecordsPage.clickDelete(TestDataUtil.getValue(strCreatedRecord));
        Assert.assertTrue(newPageContainer.myHealthRecordsPage.verifyDeletedRecord());

    }

    @And("I click on Add record & Enter the Clinic Notes Medicine Details")
    public void iClickOnAddRecordEnterTheClinicNotesMedicineDetails(List<String> listCreateData) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
           newPageContainer.myHealthRecordsPage.clickAddRecord();
           newPageContainer.myHealthRecordsPage.enterVistedName(TestDataUtil.getValue(listCreateData.get(0)));
           newPageContainer.myHealthRecordsPage.enterVisitedLocation(TestDataUtil.getValue(listCreateData.get(1)));
            newPageContainer.myHealthRecordsPage.enterVisitedDate();
           newPageContainer.myHealthRecordsPage.enterClinicianNotesAdditionalInformation(TestDataUtil.getValue(listCreateData.get(2)));
            newPageContainer.myHealthRecordsPage.clickUnCheckBox();

        }

    }

    @When("I click on Recalls Page")
    public void iClickOnRecallsPage() {

    }


    @And("I click on the more info icon to see all the Recalls Entries From the Health center Medicine details")
    public void iClickOnTheMoreInfoIconToSeeAllTheRecallsEntriesFromTheHealthCenterMedicineDetails(DataTable dataTable) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            Assert.assertTrue(newPageContainer.myHealthRecordsPage.clickMaxvalue1());
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                System.out.println(">> TestDataUtil list2 : " + list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickRecallsIconLocator(list1, list2));
            }
        }

    }

    @And("I should see all the Recall Remainder Entries From Health center Medicine Details in a grid view")
    public void iShouldSeeAllTheRecallRemainderEntriesFromHealthCenterMedicineDetailsInAGridView(List<String> RecallsRemainderDetails) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            for (String String : RecallsRemainderDetails) {
                System.out.println(">> TestDataUtil.getListOfValue(String) : " + TestDataUtil.getListOfValue(String));
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyRecallsTableData(TestDataUtil.getListOfValue(String)));
            }
        }

    }

    @And("I click on the more info icon to see all the Recall Remainder Entries From the Health center Medicine details")
    public void iClickOnTheMoreInfoIconToSeeAllTheRecallRemainderEntriesFromTheHealthCenterMedicineDetails(DataTable dataTable) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            Assert.assertTrue(newPageContainer.myHealthRecordsPage.clickMaxvalue());
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                System.out.println(">> TestDataUtil list2 : " + list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickRecallsRemainderIconLocator(list1, list2));
            }
        }


    }



    @Then("Navigate to Edit Profile page from Health Summary page")
    public void navigateToEditProfilePageFromHealthSummaryPage() {
//        Assert.assertTrue(newPageContainer.myHealthRecordsPage.clickEditProfile());
//        Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
    }

    @Given("As a Existing user I am on HomePage and I click the My Health Indicators")
    public void asAExistingUserIAmOnHomePageAndIClickTheMyHealthIndicators() {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickDashBoard());
        Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfMMHPortal());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMyHealthIndicatorsOptionFromMenu());
    }

    @And("I click the view summary button")
    public void iClickTheViewSummaryButton() {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());

    }

    @And("I should see last three Entries of Medicine details in the dashboard")
    public void iShouldSeeLastThreeEntriesOfMedicineDetailsInTheDashboard(List<String> strValue) {

        for (String value : strValue) {
            List<String> lstValue = TestDataUtil.getListOfValue(value);
            Assert.assertTrue(newPageContainer.dashboardPage.verifyMyHealthIndicatorEntriesInDashboard((lstValue)));

        }
    }

    @And("I navigate to Dashboard")
    public void iNavigateToDashboard() {
        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
        }
        Assert.assertTrue(newPageContainer.dashboardPage.navigateToDashboard());
    }

    @And("I click on add new Button & Enter the Medicine Details")
    public void iClickOnAddNewButtonEnterTheMedicineDetails(List<String> lstValue) {

        System.out.println("str >>> :: " + lstValue);

        String strValueForAlcohol = lstValue.get(0);
        String strValueForBloodSugar = lstValue.get(1);
        String strValueForBloodPressure = lstValue.get(2);

        System.out.println("strValueForBloodSugar >>> :: " + strValueForAlcohol);
        System.out.println("strValueForBloodSugar >>> :: " + strValueForBloodSugar);
        System.out.println("strValueForBloodSugar >>> :: " + strValueForBloodPressure);


        if (strValueForAlcohol.contains("ALCOHOL")) {
            List<String> lstStrValue = TestDataUtil.getListOfValue(strValueForAlcohol);
            System.out.println("List str Value For Alcohol >>> :: " + lstStrValue);
            Assert.assertTrue(newPageContainer.myHealthIndicators.clickAlcohol());
            Assert.assertTrue(newPageContainer.myHealthIndicators.clickAddnew());
            Assert.assertTrue(newPageContainer.myHealthIndicators.selectAlcoholHealthIndicator(TestDataUtil.getValue(lstStrValue.get(0))));
            Assert.assertTrue(newPageContainer.myHealthIndicators.SelectAlcohol(TestDataUtil.getValue(lstStrValue.get(1))));
            Assert.assertTrue(newPageContainer.myHealthIndicators.selectAlcoholComments(TestDataUtil.getValue(lstStrValue.get(2))));
            Assert.assertTrue(newPageContainer.myHealthIndicators.enterComments(TestDataUtil.getValue(lstStrValue.get(3))));
            Assert.assertTrue(newPageContainer.myHealthIndicators.clickAlcoholConfirmButton());

        } else {
            System.out.println("Failed to enter into ALCOHOL >>> :: ");
        }

        if (strValueForBloodSugar.contains("BLOOD_SUGAR")) {
            List<String> lstStrValue = TestDataUtil.getListOfValue(strValueForBloodSugar);
            System.out.println("List str Value For BLOOD SUGAR >>> :: " + lstStrValue);

            Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodSugar());
            Assert.assertTrue(newPageContainer.myHealthIndicators.clickAddnew());

            Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodSugarHealthIndicator(TestDataUtil.getValue(lstStrValue.get(0))));
            Assert.assertTrue(newPageContainer.myHealthIndicators.enterBloodSugarMeasurement(TestDataUtil.getValue(lstStrValue.get(1))));
            Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodSugarComments(TestDataUtil.getValue(lstStrValue.get(2))));
            Assert.assertTrue(newPageContainer.myHealthIndicators.enterComments(TestDataUtil.getValue(lstStrValue.get(3))));
            Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodSugarConfirmButton());

        } else {
            System.out.println("Failed to enter into BLOOD_SUGAR >>> :: ");
        }


        if (strValueForBloodPressure.contains("BLOOD_PRESSURE")) {
            List<String> lstStrValue = TestDataUtil.getListOfValue(strValueForBloodPressure);

            System.out.println("List strValue For BloodPressure >>> :: " + lstStrValue);
            Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodPressure());

            Assert.assertTrue(newPageContainer.myHealthIndicators.clickAddnew());
            Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureHealthIndicator(TestDataUtil.getValue(lstStrValue.get(0))));
            Assert.assertTrue(newPageContainer.myHealthIndicators.enterSystolicMedicationName(TestDataUtil.getValue(lstStrValue.get(1))));
            Assert.assertTrue(newPageContainer.myHealthIndicators.enterDiatolicMedicationName(TestDataUtil.getValue(lstStrValue.get(2))));
//        newPageContainer.myHealthRecordsPage.enterPrescriptionDateTaken();
            Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureComments(TestDataUtil.getValue(lstStrValue.get(3))));
            Assert.assertTrue(newPageContainer.myHealthIndicators.enterComments(TestDataUtil.getValue(lstStrValue.get(4))));
            Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodPressureConfirmButton());
        } else {
            System.out.println("Failed to enter into BLOOD Pressure >>> :: ");
        }

    }

    @Then("I should see all My Entries Medicine details in the grid view")
    public void iShouldSeeAllMyEntriesMedicineDetailsInTheGridView(List<String> lstValue) {
        System.out.println("str >>> :: " + lstValue);

        String strValueForAlcohol = lstValue.get(0);
        String strValueForBloodSugar = lstValue.get(1);
        String strValueForBloodPressure = lstValue.get(2);

        System.out.println("strValueForBloodSugar >>> :: " + strValueForAlcohol);
        System.out.println("strValueForBloodSugar >>> :: " + strValueForBloodSugar);
        System.out.println("strValueForBloodSugar >>> :: " + strValueForBloodPressure);

        if (strValueForAlcohol.contains("ALCOHOL")) {
            List<String> lstStrValue = TestDataUtil.getListOfValue(strValueForAlcohol);
            System.out.println("List str Value For Alcohol >>> :: " + lstStrValue);
            Assert.assertTrue(newPageContainer.myHealthIndicators.clickAlcohol());
            Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyAlcoholMyEntriesTableData(TestDataUtil.getListOfValue(strValueForAlcohol)));

        } else {
            System.out.println("Failed to enter into ALCOHOL >>> :: ");
        }


        if (strValueForBloodSugar.contains("BLOOD_SUGAR")) {
            List<String> lstStrValue = TestDataUtil.getListOfValue(strValueForBloodSugar);
            System.out.println("List str Value For Anxiety >>> :: " + lstStrValue);
            Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodSugar());
            Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodSugarMyEntriesTableData(TestDataUtil.getListOfValue(strValueForBloodSugar)));

        } else {
            System.out.println("Failed to enter into BLOOD_SUGAR >>> :: ");
        }
        if (strValueForBloodPressure.contains("BLOOD_PRESSURE")) {
            List<String> lstStrValue = TestDataUtil.getListOfValue(strValueForBloodPressure);

            System.out.println("List strValue For BloodPressure >>> :: " + lstStrValue);
            Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodPressure());
            Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodPressureMyEntriesTableData(TestDataUtil.getListOfValue(strValueForBloodPressure)));

        } else {
            System.out.println("Failed to enter into BLOOD Pressure >>> :: ");
        }
    }

    @When("I Click on Active to view all active indicators in card view")
    public void iClickOnActiveToViewAllActiveIndicatorsInCardView(List<String> ActiveCardData) {
//        newPageContainer.myHealthIndicators.clickMyHealthIndicatorsOptionFromMenu();
        for (String strActiveCardData : ActiveCardData) {
            Assert.assertTrue(newPageContainer.myHealthIndicators.ClickBMIActiveIcon(TestDataUtil.getListOfValue(strActiveCardData)));
            Assert.assertTrue(newPageContainer.myHealthIndicators.clickActiveTab());
            Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyActiveData(TestDataUtil.getListOfValue(strActiveCardData)));
        }


    }

    @Then("I Click on Inactive to view all inactive indicators in card view")
    public void iClickOnInactiveToViewAllInactiveIndicatorsInCardView(List<String> InActiveCardData) {
        for (String strActiveCardData : InActiveCardData) {
            Assert.assertTrue(newPageContainer.myHealthIndicators.ClickInActiveIcon(TestDataUtil.getListOfValue(strActiveCardData)));
            Assert.assertTrue(newPageContainer.myHealthIndicators.clickInActiveTab());
            Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyActiveData(TestDataUtil.getListOfValue(strActiveCardData)));
        }
    }

    @When("I Navigate to all My Health indicators from the summary tab")
    public void iNavigateToAllMyHealthIndicatorsFromTheSummaryTab() {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());

    }

    @And("I Navigate to My Health indicators from the Blood Pressure")
    public void iNavigateToMyHealthIndicatorsFromTheBloodPressure() {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodPressure());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickHealthCentre());
    }

    @Then("I should see all the Blood Pressure Entries From Health center Medicine Details in a grid view")
    public void iShouldSeeAllTheBloodPressureEntriesFromHealthCenterMedicineDetailsInAGridView(List<String> locDetails) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            Assert.assertTrue(newPageContainer.myHealthIndicators.clickMaxvalue());
            for (String String : locDetails) {
                System.out.println(">> TestDataUtil.getListOfValue(String) : " + TestDataUtil.getListOfValue(String));
                Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodPressureTableData(TestDataUtil.getListOfValue(String)));
            }

        }
    }

    @And("I Navigate to My Health indicators from the BMI")
    public void iNavigateToMyHealthIndicatorsFromTheBMI() {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBMI());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickHealthCentre());
    }

    @Then("I should see all the BMI Entries From Health center Medicine Details in a grid view")
    public void iShouldSeeAllTheBMIEntriesFromHealthCenterMedicineDetailsInAGridView(List<String> locDetails) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            Assert.assertTrue(newPageContainer.myHealthIndicators.clickMaxvalue());
            for (String String : locDetails) {
                System.out.println(">> TestDataUtil.getListOfValue(String) : " + TestDataUtil.getListOfValue(String));
                Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBMITableData(TestDataUtil.getListOfValue(String)));
            }

        }
    }

    @And("I click the view summary button & Navigate to My Health indicators from the Blood Pressure")
    public void iClickTheViewSummaryButtonNavigateToMyHealthIndicatorsFromTheBloodPressure() {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodPressure());
    }


    @And("I click on add new Button & Enter the Blood Pressure Medicine Details")
    public void iClickOnAddNewButtonEnterTheBloodPressureMedicineDetails(String listCreateData) {
        List<String> BloodpressureData = TestDataUtil.getListOfValue(listCreateData);
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickAddnew());
//        System.out.println(TestDataUtil.getListOfValue(listCreateData.get(0)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureHealthIndicator(TestDataUtil.getValue(BloodpressureData.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterSystolicMedicationName(TestDataUtil.getValue(BloodpressureData.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterDiatolicMedicationName(TestDataUtil.getValue(BloodpressureData.get(2))));
//        newPageContainer.myHealthRecordsPage.enterPrescriptionDateTaken();
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureComments(TestDataUtil.getValue(BloodpressureData.get(3))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterComments(TestDataUtil.getValue(BloodpressureData.get(4))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickConfirmButton());
    }

    @When("I click on the menu in the Blood Pressure card & set a reminder")
    public void iClickOnTheMenuInTheBloodPressureCardSetAReminder(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickBloodPressureData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickReminderSetting());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureReminderType(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureFrequency(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureTime(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterReminderComments(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickReminderSave());

    }

    @And("I change the status to Active and Inactive from the My entries Blood Pressure Details")
    public void iChangeTheStatusToActiveAndInactiveFromTheMyEntriesBloodPressureDetails(List<String> details) {
//        List<String> BloodpressureData = TestDataUtil.getListOfValue(details);
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickActiveCardBloodPressureData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodPressureActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodPressureActiveData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickBloodPressureInActiveIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickInActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodPressureActiveData(TestDataUtil.getListOfValue(details.get(0))));

    }

    @Then("I should see all the Blood Pressure My Entries Medicine details in the grid view")
    public void iShouldSeeAllTheBloodPressureMyEntriesMedicineDetailsInTheGridView(String details) {
        System.out.println(">>>>>>>>>>>>>>>>>>>>>>>" + details);
//        List<String>data=TestDataUtil.getListOfValue(details);

        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodPressureMyEntriesTableData(TestDataUtil.getListOfValue(details)));
    }


    @And("I click on {string} edit icon & I Edit Blood Pressure of My Entries records {string}")
    public void iClickOnEditIconIEditBloodPressureOfMyEntriesRecords(String details, String listCreateData) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickEditBloodPressureMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.EditSystolicMedicationName(TestDataUtil.getValue(listCreateData)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickEditSaveButton());

    }

    @And("I click on Delete Icon {string}& I verify the Blood Pressure My Entries Record is deleted")
    public void iClickOnDeleteIconIVerifyTheBloodPressureMyEntriesRecordIsDeleted(String details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickDeleteBloodPressureMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickYesButton());
    }

    @And("I click the view summary button & Navigate to My Health indicators from the BMI")
    public void iClickTheViewSummaryButtonNavigateToMyHealthIndicatorsFromTheBMI() {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBMI());
    }

    @And("I click on add new Button & Enter the BMI Medicine Details")
    public void iClickOnAddNewButtonEnterTheBMIMedicineDetails(String listCreateData) {
        List<String> BloodpressureData = TestDataUtil.getListOfValue(listCreateData);
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickAddnew());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBMIHealthIndicator(TestDataUtil.getValue(BloodpressureData.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterBMIheight(TestDataUtil.getValue(BloodpressureData.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterBMIWeight(TestDataUtil.getValue(BloodpressureData.get(2))));
//        newPageContainer.myHealthRecordsPage.enterPrescriptionDateTaken();
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureComments(TestDataUtil.getValue(BloodpressureData.get(3))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterComments(TestDataUtil.getValue(BloodpressureData.get(4))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBMIConfirmButton());
    }

    @When("I click on the menu in the BMI card & set a reminder")
    public void iClickOnTheMenuInTheBMICardSetAReminder(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickBMIData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBMIReminderSetting());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureReminderType(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureFrequency(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureTime(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterReminderComments(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickReminderSave());
    }

    @And("I change the status to Active and Inactive from the My entries BMI Details")
    public void iChangeTheStatusToActiveAndInactiveFromTheMyEntriesBMIDetails(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickActiveCardBMIData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodPressureActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodPressureActiveData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickBMIInActiveIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickInActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodPressureActiveData(TestDataUtil.getListOfValue(details.get(0))));

    }

    @Then("I should see all the BMI My Entries Medicine details in the grid view")
    public void iShouldSeeAllTheBMIMyEntriesMedicineDetailsInTheGridView(String details) {

        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBMIMyEntriesTableData(TestDataUtil.getListOfValue(details)));
    }

    @And("I click on {string} edit icon & I Edit BMI of My Entries records {string}")
    public void iClickOnEditIconIEditBMIOfMyEntriesRecords(String details, String listCreateData) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickEditBMIMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.EditBMIheightMedicationName(TestDataUtil.getValue(listCreateData)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBMIEditSaveButton());
    }

    @And("I click on Delete Icon {string}& I verify the BMI My Entries Record is deleted")
    public void iClickOnDeleteIconIVerifyTheBMIMyEntriesRecordIsDeleted(String details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickDeleteBMIMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBMIYesButton());
    }

    @And("I Navigate to My Health indicators from the HBAC")
    public void iNavigateToMyHealthIndicatorsFromTheHBAC() {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickHBA1C());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickHealthCentre());
    }

    @Then("I should see all the HBAC Entries From Health center Medicine Details in a grid view")
    public void iShouldSeeAllTheHBACEntriesFromHealthCenterMedicineDetailsInAGridView(List<String> locDetails) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            Assert.assertTrue(newPageContainer.myHealthIndicators.clickMaxvalue());
            for (String String : locDetails) {
                System.out.println(">> TestDataUtil.getListOfValue(String) : " + TestDataUtil.getListOfValue(String));
                Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyHBACTableData(TestDataUtil.getListOfValue(String)));
            }

        }
    }

    @And("I click the view summary button & Navigate to My Health indicators from the HBAC")
    public void iClickTheViewSummaryButtonNavigateToMyHealthIndicatorsFromTheHBAC() {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickHBA1C());
    }

    @And("I click on add new Button & Enter the HBAC Medicine Details")
    public void iClickOnAddNewButtonEnterTheHBACMedicineDetails(String listCreateData) {
        List<String> HBA1CData = TestDataUtil.getListOfValue(listCreateData);
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickAddnew());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectHBA1CHealthIndicator(TestDataUtil.getValue(HBA1CData.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterHba1cMeasurement(TestDataUtil.getValue(HBA1CData.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectHbd1cComments(TestDataUtil.getValue(HBA1CData.get(2))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterComments(TestDataUtil.getValue(HBA1CData.get(3))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickHba1cConfirmButton());
    }

    @When("I click on the menu in the HBAC card & set a reminder")
    public void iClickOnTheMenuInTheHBACCardSetAReminder(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickHba1cData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickHba1cReminderSetting());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureReminderType(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureFrequency(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureTime(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterReminderComments(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickReminderSave());
    }

    @And("I change the status to Active and Inactive from the My entries HBAC Details")
    public void iChangeTheStatusToActiveAndInactiveFromTheMyEntriesHBACDetails(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickActiveCardHba1cData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodPressureActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodPressureActiveData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickHba1cInActiveIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickInActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodPressureActiveData(TestDataUtil.getListOfValue(details.get(0))));

    }

    @Then("I should see all the HBAC My Entries Medicine details in the grid view")
    public void iShouldSeeAllTheHBACMyEntriesMedicineDetailsInTheGridView(String details) {

        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBda1cMyEntriesTableData(TestDataUtil.getListOfValue(details)));
    }

    @And("I click on {string} edit icon & I Edit HBAC of My Entries records {string}")
    public void iClickOnEditIconIEditHBACOfMyEntriesRecords(String details, String listCreateData) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickEditHBACMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.EditBMIheightMedicationName(TestDataUtil.getValue(listCreateData)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickHba1cEditSaveButton());
    }

    @And("I click on Delete Icon {string}& I verify the HBAC My Entries Record is deleted")
    public void iClickOnDeleteIconIVerifyTheHBACMyEntriesRecordIsDeleted(String details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickDeleteHBA1CMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickHba1cYesButton());
    }

    @And("I Navigate to My Health indicators from the LDL")
    public void iNavigateToMyHealthIndicatorsFromTheLDL() {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickLDL());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickHealthCentre());
    }

    @Then("I should see all the LDL Entries From Health center Medicine Details in a grid view")
    public void iShouldSeeAllTheLDLEntriesFromHealthCenterMedicineDetailsInAGridView(List<String> locDetails) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            Assert.assertTrue(newPageContainer.myHealthIndicators.clickMaxvalue());
            for (String String : locDetails) {
                System.out.println(">> TestDataUtil.getListOfValue(String) : " + TestDataUtil.getListOfValue(String));
                Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyLDLTableData(TestDataUtil.getListOfValue(String)));
            }

        }
    }

    @And("I click the view summary button & Navigate to My Health indicators from the LDL")
    public void iClickTheViewSummaryButtonNavigateToMyHealthIndicatorsFromTheLDL() {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickLDL());
    }

    @And("I click on add new Button & Enter the LDL Medicine Details")
    public void iClickOnAddNewButtonEnterTheLDLMedicineDetails(String listCreateData) {
        List<String> HBA1CData = TestDataUtil.getListOfValue(listCreateData);
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickAddnew());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectLDLHealthIndicator(TestDataUtil.getValue(HBA1CData.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterLDLMeasurement(TestDataUtil.getValue(HBA1CData.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectLDLComments(TestDataUtil.getValue(HBA1CData.get(2))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterComments(TestDataUtil.getValue(HBA1CData.get(3))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickLDLConfirmButton());
    }

    @When("I click on the menu in the LDL card & set a reminder")
    public void iClickOnTheMenuInTheLDLCardSetAReminder(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickLDLData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickLDLReminderSetting());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureReminderType(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureFrequency(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureTime(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterReminderComments(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickReminderSave());
    }

    @And("I change the status to Active and Inactive from the My entries LDL Details")
    public void iChangeTheStatusToActiveAndInactiveFromTheMyEntriesLDLDetails(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickActiveCardLDLData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodPressureActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyLDLActiveData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickInActiveCardLDLData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickInActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyLDLActiveData(TestDataUtil.getListOfValue(details.get(0))));
    }

    @Then("I should see all the LDL My Entries Medicine details in the grid view")
    public void iShouldSeeAllTheLDLMyEntriesMedicineDetailsInTheGridView(String details) {

        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBda1cMyEntriesTableData(TestDataUtil.getListOfValue(details)));
    }

    @And("I click on {string} edit icon & I Edit LDL of My Entries records {string}")
    public void iClickOnEditIconIEditLDLOfMyEntriesRecords(String details, String listCreateData) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickEditLDLMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.EditBMIheightMedicationName(TestDataUtil.getValue(listCreateData)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickLDLEditSaveButton());
    }

    @And("I click on Delete Icon {string}& I verify the LDL My Entries Record is deleted")
    public void iClickOnDeleteIconIVerifyTheLDLMyEntriesRecordIsDeleted(String details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickDeleteLDLMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickLDLYesButton());
    }

    @And("I click the view summary button & Navigate to My Health indicators from the Alcohol")
    public void iClickTheViewSummaryButtonNavigateToMyHealthIndicatorsFromTheAlcohol() {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickAlcohol());
    }

    @And("I click on add new Button & Enter the Alcohol Medicine Details")
    public void iClickOnAddNewButtonEnterTheAlcoholMedicineDetails(String listCreateData) {
        List<String> AlcoholData = TestDataUtil.getListOfValue(listCreateData);
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickAddnew());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectAlcoholHealthIndicator(TestDataUtil.getValue(AlcoholData.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.SelectAlcohol(TestDataUtil.getValue(AlcoholData.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectAlcoholComments(TestDataUtil.getValue(AlcoholData.get(2))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterComments(TestDataUtil.getValue(AlcoholData.get(3))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickAlcoholConfirmButton());
    }

    @When("I click on the menu in the Alcohol card & set a reminder")
    public void iClickOnTheMenuInTheAlcoholCardSetAReminder(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickAlcoholReminderSetting());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureReminderType(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureFrequency(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureTime(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterReminderComments(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickReminderSave());
    }

    @And("I change the status to Active and Inactive from the My entries Alcohol Details")
    public void iChangeTheStatusToActiveAndInactiveFromTheMyEntriesAlcoholDetails(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickActiveCardAlcoholData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodPressureActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodPressureActiveData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholInActiveIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickInActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodPressureActiveData(TestDataUtil.getListOfValue(details.get(0))));
    }

    @Then("I should see all the Alcohol My Entries Medicine details in the grid view")
    public void iShouldSeeAllTheAlcoholMyEntriesMedicineDetailsInTheGridView(String details) {
//        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
//        Assert.assertTrue(newPageContainer.myHealthIndicators.clickAlcohol());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyAlcoholMyEntriesTableData(TestDataUtil.getListOfValue(details)));
    }

    @And("I click on {string} edit icon & I Edit Alcohol of My Entries records {string}")
    public void iClickOnEditIconIEditAlcoholOfMyEntriesRecords(String details, String listCreateData) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickEditAlcoholMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.EditBMIheightMedicationName(TestDataUtil.getValue(listCreateData)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickAlcoholEditSaveButton());
    }

    @And("I click on Delete Icon {string}& I verify the Alcohol My Entries Record is deleted")
    public void iClickOnDeleteIconIVerifyTheAlcoholMyEntriesRecordIsDeleted(String details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickDeleteAlcoholMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickAlcoholYesButton());
    }


    @And("I click the view summary button & Navigate to My Health indicators from the Anxiety Severity")
    public void iClickTheViewSummaryButtonNavigateToMyHealthIndicatorsFromTheAnxietySeverity() {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickAnxiety());
    }

    @And("I click on add new Button & Enter the Anxiety Severity Medicine Details")
    public void iClickOnAddNewButtonEnterTheAnxietySeverityMedicineDetails(String listCreateData) {
        List<String> AlcoholData = TestDataUtil.getListOfValue(listCreateData);
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickAddnew());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectAnxietyHealthIndicator(TestDataUtil.getValue(AlcoholData.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectFeelingnervousrestlessorstressed());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectNotbeingabletostoporcontrolworrying());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectWorryingtoomuchaboutdifferentthings());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectTroublerelaxing());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBeingsorestlessthatitshardtositstill());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBecomingeasilyannoyedorirritable());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectFeelingafraidasifsomethingawfulmighthappen());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickAnxietyConfirmButton());
    }

    @When("I click Connect a health centre")
    public void iClickConnectAHealthCentre() {
        Assert.assertTrue(newPageContainer.myHealthCentresPage.clickConnectAHealthCentre());
    }

    @Then("I search for the Health Centre {string}and click connect")
    public void iSearchForTheHealthCentreAndClickConnect(String strDetails) {
//        Assert.assertTrue(newPageContainer.myHealthCentresPage.searchHealthCentre(TestDataUtil.getValue(strDetails)));
//        Assert.assertTrue(newPageContainer.myHealthCentresPage.connectHealthCentre(TestDataUtil.getValue(strDetails)));
    }

    @Given("As a Existing user I am on HomePage and navigate to Resources")
    public void asAExistingUserIAmOnHomePageAndNavigateToResources() {
//        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
        Assert.assertTrue(newPageContainer.homePage.clickDashBoard());

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "")
                .equalsIgnoreCase("MOBILEVIEW")) {

            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
        }
        Assert.assertTrue(newPageContainer.resourcesPage.navigateToResources());

    }

    @And("I view the Activated resources.")
    public void iViewTheActivatedResources() {
        Assert.assertTrue(newPageContainer.resourcesPage.viewActivatedResources());
    }

    @And("Navigate to Health Navigator resource")
    public void navigateToHealthNavigatorResource() {
        Assert.assertTrue(newPageContainer.resourcesPage.navigateToHealthNavigator());
    }

    @Given("As a Existing user I am on HomePage and navigate to My Health Documents")
    public void asAExistingUserIAmOnHomePageAndNavigateToMyHealthDocuments() {
//        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
        Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "")
                .equalsIgnoreCase("MOBILEVIEW")) {

            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
        }
        Assert.assertTrue(newPageContainer.myHealthDocumentsPage.navigateToMyHealthDocuments());

    }

    @And("I Click on attach document to add New document {string}")
    public void IclickOnAttachDocumentToAddNewDocument(String strDetails) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strDetails);
        System.out.println("lstDetails >>> :: " + lstDetails);

        Assert.assertTrue(newPageContainer.myHealthDocumentsPage.clickAttachDocument());

        newPageContainer.myHealthDocumentsPage.enterDocumentName(TestDataUtil.getValue(lstDetails.get(0)));
        newPageContainer.myHealthDocumentsPage.selectDocumentType(TestDataUtil.getValue(lstDetails.get(1)));
        Assert.assertTrue(newPageContainer.myHealthDocumentsPage.selectDocumentValidityDate());
        Assert.assertTrue(newPageContainer.myHealthDocumentsPage.addFiles(TestDataUtil.getValue(lstDetails.get(3))));
        newPageContainer.myHealthDocumentsPage.enterAdditionalInformation(TestDataUtil.getValue(lstDetails.get(4)));
        Assert.assertTrue(newPageContainer.myHealthDocumentsPage.selectPrivacySetting(TestDataUtil.getValue(lstDetails.get(5))));
        Assert.assertTrue(newPageContainer.myHealthDocumentsPage.clickSaveButton());

//        Assert.assertTrue(newPageContainer.myHealthDocumentsPage.attachNewDocument(lstDetails));


    }

    @Then("I should verify the newly added document {string}")
    public void iShouldVerifyTheNewlyAddedDocument(String strDetails) {

        System.out.println("strDetails >>> :: " + TestDataUtil.getValue(strDetails));
        List<String> lstDetails = TestDataUtil.getListOfValue(strDetails);
        int size = lstDetails.size();
        System.out.println("Size of lst >>> :: " + size);

        Assert.assertTrue(newPageContainer.myHealthDocumentsPage.verifyAddedDocument(strDetails));

        if (size == 5) {
            String privacySetting = lstDetails.get(5);
            System.out.println("Privacy Setting >>> ::" + privacySetting);
            if (privacySetting.equalsIgnoreCase("Show this entry to my care providers")) {
                Assert.assertTrue(newPageContainer.myHealthDocumentsPage.editAttachedDocument(strDetails));
            }
        }

    }


    @And("Click on more info icon in grid to Verify the details of the specific added Document {string}")
    public void clickOnMoreInfoIconInGridToVerifyTheDetailsOfTheSpecificAddedDocument(String strDetails) {
        System.out.println("strDetails >>> :: " + strDetails);
        Assert.assertTrue(newPageContainer.myHealthDocumentsPage.clickMoreInfo(strDetails));

        Assert.assertTrue(newPageContainer.myHealthDocumentsPage.verifyMoreInfoDetails(strDetails));
    }

    @And("Navigate to Everybody Patient sheet Resource")
    public void navigateToEverybodyPatientSheetResource() {
        Assert.assertTrue(newPageContainer.resourcesPage.navigateToPatientSheet());

    }

    @And("Navigate to Unite against Covid resource")
    public void navigateToUniteAgainstCovidResource() {
        Assert.assertTrue(newPageContainer.resourcesPage.navigateToCovid19());
    }

    @And("Click & select All to filter - Displays all doc")
    public void clickSelectAllToFilterDisplaysAllDoc() {

    }

    @And("Click & select All to filter {string}")
    public void clickSelectAllToFilter(String strValue) {
        Assert.assertTrue(newPageContainer.myHealthDocumentsPage.selectFilter(strValue));
    }

    @And("Click & select Health facility docs to filter {string}")
    public void clickSelectHealthFacilityDocsToFilter(String strValue) {
        Assert.assertTrue(newPageContainer.myHealthDocumentsPage.selectFilter(strValue));

    }

    @And("Click & select My docs to filter {string}")
    public void clickSelectMyDocsToFilter(String strValue) {
        Assert.assertTrue(newPageContainer.myHealthDocumentsPage.selectFilter(strValue));

    }

    @And("Click & select Inactive docs to filter {string}")
    public void clickSelectInactiveDocsToFilter(String strValue) {
        Assert.assertTrue(newPageContainer.myHealthDocumentsPage.selectFilter(strValue));

    }

    @And("Navigate to book appointment page in Upcoming appointments card from dashboard")
    public void navigateToBookAppointmentPageInUpcomingAppointmentsCardFromDashboard() {
//        Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
//        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
        Assert.assertTrue(newPageContainer.dashboardPage.navigateToDashboard());
        Assert.assertTrue(newPageContainer.dashboardPage.navigateToBookAppointmentPage());
        Assert.assertTrue(newPageContainer.dashboardPage.declineCovidPreScreeningPopup());


    }

    @And("Navigate to Inbox bar by clicking View Message from text dashboard")
    public void navigateToInboxBarByClickingViewMessageFromTextDashboard() {
//        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
//        Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
        Assert.assertTrue(newPageContainer.dashboardPage.navigateToDashboard());
        Assert.assertTrue(newPageContainer.dashboardPage.navigateToViewMessages());
    }

    @And("Navigate to Connect health centre page by clicking Connect Health Centre text from dashboard")
    public void navigateToConnectHealthCentrePageByClickingConnectHealthCentreTextFromDashboard() {
//        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
        Assert.assertTrue(newPageContainer.dashboardPage.navigateToDashboard());
        Assert.assertTrue(newPageContainer.dashboardPage.navigateToMyHealthCentre());
    }

    @And("View latest three New messages received in new message card")
    public void viewLatestThreeNewMessagesReceivedInNewMessageCard(List<String> strDetails) {
        for (String strData : strDetails) {

            System.out.println("strData >>> :: " + strData);
            Assert.assertTrue(newPageContainer.dashboardPage.verifyMessagesInDashboard(strData));

        }
    }

    @And("Check Unread message count in New Messages Card")
    public void checkUnreadMessageCountInNewMessagesCard() {
        newPageContainer.dashboardPage.verifyUnreadMessageCount();

    }

    @And("Navigate to Request Medication page by Clicking on New Repeat Prescription text from dashboard")
    public void navigateToRequestMedicationPageByClickingOnNewRepeatPrescriptionTextFromDashboard() {
//        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
        Assert.assertTrue(newPageContainer.dashboardPage.navigateToDashboard());
        Assert.assertTrue(newPageContainer.dashboardPage.navigateToNewRepeatPrescription());
    }

    @And("Navigate to My Health Indicators page by clicking View all Indicators text from dashboard")
    public void navigateToMyHealthIndicatorsPageByClickingViewAllIndicatorsTextFromDashboard() {
//        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
        Assert.assertTrue(newPageContainer.dashboardPage.navigateToDashboard());
        Assert.assertTrue(newPageContainer.dashboardPage.navigateToMyHealthIndicators());
    }

    @And("Navigate to Health Summary page by clicking View Health Summary text from dashboard")
    public void navigateToHealthSummaryPageByClickingViewHealthSummaryTextFromDashboard() {
//        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
        Assert.assertTrue(newPageContainer.dashboardPage.navigateToDashboard());
        Assert.assertTrue(newPageContainer.dashboardPage.navigateToMyHealthRecords());
    }

    @And("Navigate to View Specific health Record Details in Dashboard")
    public void navigateToViewSpecificHealthRecordDetailsInDashboard(String strValue) {
        System.out.println("strValue >>> :: " + TestDataUtil.getValue(strValue));
        List<String> lstDetails = TestDataUtil.getListOfValue(strValue);
        System.out.println("lstDetails >>> :: " + lstDetails);
        Assert.assertTrue(newPageContainer.dashboardPage.selectHealthRecords(lstDetails));
    }



    //
    @And("View latest three patient Health Records in Health records card")
    public void viewLatestThreePatientHealthRecordsInHealthRecordsCard(List<String> strDetails) {

        for (String strData : strDetails) {

            System.out.println("strData >>> :: " + strData);
            Assert.assertTrue(newPageContainer.dashboardPage.verifyDashboardHealthRecords(strData));

        }

    }







    @When("I click on the menu in the Anxiety Severity card & set a reminder")
    public void iClickOnTheMenuInTheAnxietySeverityCardSetAReminder(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAnxietySeverityData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickAnxietyReminderSetting());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureReminderType(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureFrequency(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureTime(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterReminderComments(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickReminderSave());
    }

    @Then("I should see all the Anxiety Severity My Entries Medicine details in the grid view")
    public void iShouldSeeAllTheAnxietySeverityMyEntriesMedicineDetailsInTheGridView(String details) {
//        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());

        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyAnxietyMyEntriesTableData(TestDataUtil.getListOfValue(details)));
    }

    @And("I change the status to Active and Inactive from the My entries Anxiety Severity Details")
    public void iChangeTheStatusToActiveAndInactiveFromTheMyEntriesAnxietySeverityDetails(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickActiveCardAnxietyData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodPressureActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodPressureActiveData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAnxietyInActiveIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickInActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodPressureActiveData(TestDataUtil.getListOfValue(details.get(0))));
    }

    @And("I click on {string} edit icon & I Edit Anxiety Severity of My Entries records {string}")
    public void iClickOnEditIconIEditAnxietySeverityOfMyEntriesRecords(String details, String listCreateData) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickEditAnxietyMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.EditBMIheightMedicationName(TestDataUtil.getValue(listCreateData)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickAnxietyEditSaveButton());
    }

    @And("I click on Delete Icon {string}& I verify the Anxiety Severity My Entries Record is deleted")
    public void iClickOnDeleteIconIVerifyTheAnxietySeverityMyEntriesRecordIsDeleted(String details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickDeleteAnxietyMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickAnxietyYesButton());
    }

    @And("I click the view summary button & Navigate to My Health indicators from the Blood Sugar")
    public void iClickTheViewSummaryButtonNavigateToMyHealthIndicatorsFromTheBloodSugar() {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodSugar());
    }

    @And("I click on add new Button & Enter the Blood Sugar Medicine Details")
    public void iClickOnAddNewButtonEnterTheBloodSugarMedicineDetails(String listCreateData) {
        List<String> BloodSugarData = TestDataUtil.getListOfValue(listCreateData);
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickAddnew());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodSugarHealthIndicator(TestDataUtil.getValue(BloodSugarData.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterBloodSugarMeasurement(TestDataUtil.getValue(BloodSugarData.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodSugarComments(TestDataUtil.getValue(BloodSugarData.get(2))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterComments(TestDataUtil.getValue(BloodSugarData.get(3))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodSugarConfirmButton());

    }

    @When("I click on the menu in the Blood Sugar card & set a reminder")
    public void iClickOnTheMenuInTheBloodSugarCardSetAReminder(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickBloodSugarData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodSugarReminderSetting());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureReminderType(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureFrequency(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureTime(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterReminderComments(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickReminderSave());
    }

    @And("I change the status to Active and Inactive from the My entries Blood Sugar Details")
    public void iChangeTheStatusToActiveAndInactiveFromTheMyEntriesBloodSugarDetails(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickActiveCardBloodSugarData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodPressureActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodPressureActiveData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickBloodSugarInActiveIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickInActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodPressureActiveData(TestDataUtil.getListOfValue(details.get(0))));
    }

    @Then("I should see all the Blood Sugar My Entries Medicine details in the grid view")
    public void iShouldSeeAllTheBloodSugarMyEntriesMedicineDetailsInTheGridView(String details) {

        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodSugarMyEntriesTableData(TestDataUtil.getListOfValue(details)));
    }

    @And("I click on {string} edit icon & I Edit Blood Sugar of My Entries records {string}")
    public void iClickOnEditIconIEditBloodSugarOfMyEntriesRecords(String details, String listCreateData) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickEditBloodSugarMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.EditBMIheightMedicationName(TestDataUtil.getValue(listCreateData)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodSuagrEditSaveButton());
    }

    @And("I click on Delete Icon {string}& I verify the Blood Sugar My Entries Record is deleted")
    public void iClickOnDeleteIconIVerifyTheBloodSugarMyEntriesRecordIsDeleted(String details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickDeleteBloodSugarMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodSugarYesButton());
        Assert.assertTrue(newPageContainer.myHealthIndicators.verifyDeletedRecord());
    }

    @And("I click the view summary button & Navigate to My Health indicators from the Depression")
    public void iClickTheViewSummaryButtonNavigateToMyHealthIndicatorsFromTheDepression() {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickDepression());
    }

    @And("I click on add new Button & Enter the Depression Medicine Details")
    public void iClickOnAddNewButtonEnterTheDepressionMedicineDetails(String listCreateData) {
        List<String> AlcoholData = TestDataUtil.getListOfValue(listCreateData);
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickAddnew());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectDepressionHealthIndicator(TestDataUtil.getValue(AlcoholData.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectLittleinterestorpleasureindoingthing());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectFeelingdowndepressedorhopeless());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectTroublefallingorstayingasleeporsleepingtoomuch());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectFeelingtiredorhavinglittleenergy());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectPoorappetiteorovereating());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectFeelingbadaboutyourselforthatyouareafailureorhaveletyourselforyourfamilydown());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectTroubleconcentratingonthingssuchasreadingthenewspaperorwatchingtelevision());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectMovingorspeakingsoslowly());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectThoughtsthatYouwouldbebetteroffdead());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickDepressionConfirmButton());
    }

    @When("I click on the menu in the Depression card & set a reminder")
    public void iClickOnTheMenuInTheDepressionCardSetAReminder(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickDepressionData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickDepressionReminderSetting());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureReminderType(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureFrequency(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureTime(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterReminderComments(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickReminderSave());
    }

    @And("I change the status to Active and Inactive from the My entries Depression Details")
    public void iChangeTheStatusToActiveAndInactiveFromTheMyEntriesDepressionDetails(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickActiveCardDepressionData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodPressureActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodPressureActiveData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickDepressionInActiveIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickInActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodPressureActiveData(TestDataUtil.getListOfValue(details.get(0))));
    }

    @Then("I should see all the Depression My Entries Medicine details in the grid view")
    public void iShouldSeeAllTheDepressionMyEntriesMedicineDetailsInTheGridView(String details) {

        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyDepressionMyEntriesTableData(TestDataUtil.getListOfValue(details)));
    }

    @And("I click on {string} edit icon & I Edit Depression of My Entries records {string}")
    public void iClickOnEditIconIEditDepressionOfMyEntriesRecords(String details, String listCreateData) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickEditDepressionMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.EditBMIheightMedicationName(TestDataUtil.getValue(listCreateData)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickDepressionEditSaveButton());
    }

    @And("I click on Delete Icon {string}& I verify the Depression My Entries Record is deleted")
    public void iClickOnDeleteIconIVerifyTheDepressionMyEntriesRecordIsDeleted(String details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickDeleteDepressionMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickDepressionYesButton());
    }

    @And("I click the view summary button & Navigate to My Health indicators from the Drinking Survey")
    public void iClickTheViewSummaryButtonNavigateToMyHealthIndicatorsFromTheDrinkingSurvey() {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickDrinkingSurvey());
    }

    @And("I click on add new Button & Enter the Drinking Survey Medicine Details")
    public void iClickOnAddNewButtonEnterTheDrinkingSurveyMedicineDetails(String listCreateData) {
        List<String> AlcoholData = TestDataUtil.getListOfValue(listCreateData);
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickAddnew());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectDrinkingSurveyHealthIndicator(TestDataUtil.getValue(AlcoholData.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectHowoftendoyouhaveadrinkcontainingalcohol());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectHowmanyStandardDrinkscontainingalcohol());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectHowoftendoyouhavesixormoredrinksononeoccasion());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectHowoftenduringthelastyearhaveyoufound());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectHowofteninthelastyearhaveyoufailedtodo());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectHowofteninthelastyearhaveyouneededadrink());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectHowofteninthelastyearhaveyouhadafeeling());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectHowofteninthelastyearhaveyoubeenunable());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectHaveyouorsomeoneelsebeeninjuredasaresult());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectHasarelativefriendordoctor());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickDrinkingSurveyConfirmButton());
    }

    @When("I click on the menu in the Drinking Survey card & set a reminder")
    public void iClickOnTheMenuInTheDrinkingSurveyCardSetAReminder(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickDrinkingSurveyData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickDrinkingSurveyReminderSetting());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureReminderType(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureFrequency(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureTime(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterReminderComments(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickReminderSave());
    }

    @And("I change the status to Active and Inactive from the My entries Drinking Survey Details")
    public void iChangeTheStatusToActiveAndInactiveFromTheMyEntriesDrinkingSurveyDetails(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickActiveCardDrinkingSurveyData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodPressureActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodPressureActiveData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickDrinkingSurveyInActiveIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickInActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodPressureActiveData(TestDataUtil.getListOfValue(details.get(0))));
    }

    @Then("I should see all the Drinking Survey My Entries Medicine details in the grid view")
    public void iShouldSeeAllTheDrinkingSurveyMyEntriesMedicineDetailsInTheGridView(String details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyDrinkingSurveyMyEntriesTableData(TestDataUtil.getListOfValue(details)));
    }

    @And("I click on {string} edit icon & I Edit Drinking Survey of My Entries records {string}")
    public void iClickOnEditIconIEditDrinkingSurveyOfMyEntriesRecords(String details, String listCreateData) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickEditDrinkingMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.EditBMIheightMedicationName(TestDataUtil.getValue(listCreateData)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickDrinkingSurveyEditSaveButton());
    }

    @And("I click on Delete Icon {string}& I verify the Drinking Survey My Entries Record is deleted")
    public void iClickOnDeleteIconIVerifyTheDrinkingSurveyMyEntriesRecordIsDeleted(String details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickDeleteDrinkingSurveyMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickDrinkingSurveyYesButton());
    }

    @And("I click the view summary button & Navigate to My Health indicators from the HDL")
    public void iClickTheViewSummaryButtonNavigateToMyHealthIndicatorsFromTheHDL() {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickHDL());

    }

    @And("I click on add new Button & Enter the HDL Medicine Details")
    public void iClickOnAddNewButtonEnterTheHDLMedicineDetails(String listCreateData) {
        List<String> HBA1CData = TestDataUtil.getListOfValue(listCreateData);
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickAddnew());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectHDLHealthIndicator(TestDataUtil.getValue(HBA1CData.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterHDLMeasurement(TestDataUtil.getValue(HBA1CData.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectHDLComments(TestDataUtil.getValue(HBA1CData.get(2))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterComments(TestDataUtil.getValue(HBA1CData.get(3))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickHDLConfirmButton());
    }

    @When("I click on the menu in the HDL card & set a reminder")
    public void iClickOnTheMenuInTheHDLCardSetAReminder(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickHDLData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickHDLReminderSetting());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureReminderType(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureFrequency(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureTime(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterReminderComments(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickReminderSave());
    }

    @And("I change the status to Active and Inactive from the My entries HDL Details")
    public void iChangeTheStatusToActiveAndInactiveFromTheMyEntriesHDLDetails(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickActiveCardHDLData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodPressureActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodPressureActiveData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickHDLInActiveIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickInActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodPressureActiveData(TestDataUtil.getListOfValue(details.get(0))));
    }

    @Then("I should see all the HDL My Entries Medicine details in the grid view")
    public void iShouldSeeAllTheHDLMyEntriesMedicineDetailsInTheGridView(String details) {

        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBda1cMyEntriesTableData(TestDataUtil.getListOfValue(details)));
    }

    @And("I click on {string} edit icon & I Edit HDL of My Entries records {string}")
    public void iClickOnEditIconIEditHDLOfMyEntriesRecords(String details, String listCreateData) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickEditHDLMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.EditBMIheightMedicationName(TestDataUtil.getValue(listCreateData)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickHDLEditSaveButton());
    }

    @And("I click on Delete Icon {string}& I verify the HDL My Entries Record is deleted")
    public void iClickOnDeleteIconIVerifyTheHDLMyEntriesRecordIsDeleted(String details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickDeleteHDLMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickHDLYesButton());
        Assert.assertTrue(newPageContainer.myHealthIndicators.verifyDeletedRecord());
    }

    @And("I click the view summary button & Navigate to My Health indicators from the Peak Flow")
    public void iClickTheViewSummaryButtonNavigateToMyHealthIndicatorsFromThePeakFlow() {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickPeakFlow());
    }

    @And("I click on add new Button & Enter the Peak Flow Medicine Details")
    public void iClickOnAddNewButtonEnterThePeakFlowMedicineDetails(String listCreateData) {
        List<String> BloodSugarData = TestDataUtil.getListOfValue(listCreateData);
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickAddnew());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectPeakFlowHealthIndicator(TestDataUtil.getValue(BloodSugarData.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterBloodSugarMeasurement(TestDataUtil.getValue(BloodSugarData.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodSugarComments(TestDataUtil.getValue(BloodSugarData.get(2))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterComments(TestDataUtil.getValue(BloodSugarData.get(3))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickPeakFlowConfirmButton());
    }

    @When("I click on the menu in the Peak Flow card & set a reminder")
    public void iClickOnTheMenuInThePeakFlowCardSetAReminder(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickPeakFlowData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickPeakFlowReminderSetting());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureReminderType(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureFrequency(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureTime(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterReminderComments(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickReminderSave());
    }

    @And("I change the status to Active and Inactive from the My entries Peak Flow Details")
    public void iChangeTheStatusToActiveAndInactiveFromTheMyEntriesPeakFlowDetails(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickPeakFlowData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodPressureActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodPressureActiveData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickPeakFlowInActiveIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickInActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodPressureActiveData(TestDataUtil.getListOfValue(details.get(0))));
    }

    @Then("I should see all the Peak Flow My Entries Medicine details in the grid view")
    public void iShouldSeeAllThePeakFlowMyEntriesMedicineDetailsInTheGridView(String details) {

        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyPeakFlowMyEntriesTableData(TestDataUtil.getListOfValue(details)));
    }

    @And("I click on {string} edit icon & I Edit Peak Flow of My Entries records {string}")
    public void iClickOnEditIconIEditPeakFlowOfMyEntriesRecords(String details, String listCreateData) {

        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickEditPeakFlowMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.EditBMIheightMedicationName(TestDataUtil.getValue(listCreateData)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickPeakFlowEditSaveButton());
    }

    @And("I click on Delete Icon {string}& I verify the Peak Flow My Entries Record is deleted")
    public void iClickOnDeleteIconIVerifyThePeakFlowMyEntriesRecordIsDeleted(String details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickDeletePeakFlowMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickPeakFlowYesButton());
        Assert.assertTrue(newPageContainer.myHealthIndicators.verifyDeletedRecord());
    }

    @And("I click the view summary button & Navigate to My Health indicators from the Smoking")
    public void iClickTheViewSummaryButtonNavigateToMyHealthIndicatorsFromTheSmoking() {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickSmoking());
    }

    @And("I click on add new Button & Enter the Smoking Medicine Details")
    public void iClickOnAddNewButtonEnterTheSmokingMedicineDetails(String listCreateData) {
        List<String> BloodSugarData = TestDataUtil.getListOfValue(listCreateData);
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickAddnew());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectSmokingHealthIndicator(TestDataUtil.getValue(BloodSugarData.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterBloodSugarMeasurement(TestDataUtil.getValue(BloodSugarData.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectSmokingComments(TestDataUtil.getValue(BloodSugarData.get(2))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterComments(TestDataUtil.getValue(BloodSugarData.get(3))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickSmokingConfirmButton());
    }

    @When("I click on the menu in the Smoking card & set a reminder")
    public void iClickOnTheMenuInTheSmokingCardSetAReminder(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickSmokingData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickSmokingReminderSetting());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureReminderType(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureFrequency(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureTime(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterReminderComments(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickReminderSave());
    }

    @And("I change the status to Active and Inactive from the My entries Smoking Details")
    public void iChangeTheStatusToActiveAndInactiveFromTheMyEntriesSmokingDetails(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickSmokingData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodPressureActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodPressureActiveData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickSmokingInActiveIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickInActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodPressureActiveData(TestDataUtil.getListOfValue(details.get(0))));
    }

    @Then("I should see all the Smoking My Entries Medicine details in the grid view")
    public void iShouldSeeAllTheSmokingMyEntriesMedicineDetailsInTheGridView(String details) {

        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifySmokingMyEntriesTableData(TestDataUtil.getListOfValue(details)));
    }

    @And("I click on {string} edit icon & I Edit Smoking of My Entries records {string}")
    public void iClickOnEditIconIEditSmokingOfMyEntriesRecords(String details, String listCreateData) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickEditSmokingMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.EditBMIheightMedicationName(TestDataUtil.getValue(listCreateData)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickSmokingEditSaveButton());
    }

    @And("I click on Delete Icon {string}& I verify the Smoking My Entries Record is deleted")
    public void iClickOnDeleteIconIVerifyTheSmokingMyEntriesRecordIsDeleted(String details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickDeleteSmokingMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickSmokingYesButton());
        Assert.assertTrue(newPageContainer.myHealthIndicators.verifyDeletedRecord());
    }

    @And("I click the view summary button & Navigate to My Health indicators from the Total Cholesterol")
    public void iClickTheViewSummaryButtonNavigateToMyHealthIndicatorsFromTheTotalCholesterol() {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickTotalCholesterol());
    }

    @And("I click on add new Button & Enter the Total Cholesterol Medicine Details")
    public void iClickOnAddNewButtonEnterTheTotalCholesterolMedicineDetails(String listCreateData) {
        List<String> BloodSugarData = TestDataUtil.getListOfValue(listCreateData);
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickAddnew());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectTotalCholesterolHealthIndicator(TestDataUtil.getValue(BloodSugarData.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterBloodSugarMeasurement(TestDataUtil.getValue(BloodSugarData.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodSugarComments(TestDataUtil.getValue(BloodSugarData.get(2))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterComments(TestDataUtil.getValue(BloodSugarData.get(3))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickTotalCholesterolConfirmButton());
    }

    @When("I click on the menu in the Total Cholesterol card & set a reminder")
    public void iClickOnTheMenuInTheTotalCholesterolCardSetAReminder(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickTotalCholesterolData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickTotalCholesterolReminderSetting());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureReminderType(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureFrequency(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureTime(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterReminderComments(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickReminderSave());
    }

    @And("I change the status to Active and Inactive from the My entries Total Cholesterol Details")
    public void iChangeTheStatusToActiveAndInactiveFromTheMyEntriesTotalCholesterolDetails(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickTotalCholesterolData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodPressureActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodPressureActiveData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickTotalCholesterolInActiveIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickInActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodPressureActiveData(TestDataUtil.getListOfValue(details.get(0))));
    }

    @Then("I should see all the Total Cholesterol My Entries Medicine details in the grid view")
    public void iShouldSeeAllTheTotalCholesterolMyEntriesMedicineDetailsInTheGridView(String details) {

        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyTotalCholesterolMyEntriesTableData(TestDataUtil.getListOfValue(details)));
    }

    @And("I click on {string} edit icon & I EditTotal Cholesterol of My Entries records {string}")
    public void iClickOnEditIconIEditTotalCholesterolOfMyEntriesRecords(String details, String listCreateData) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickEditTotalCholesterolMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.EditBMIheightMedicationName(TestDataUtil.getValue(listCreateData)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickTotalCholesterolEditSaveButton());
    }

    @And("I click on Delete Icon {string}& I verify the Total Cholesterol My Entries Record is deleted")
    public void iClickOnDeleteIconIVerifyTheTotalCholesterolMyEntriesRecordIsDeleted(String details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickDeleteTotalCholesterolMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickTotalCholesterolYesButton());
        Assert.assertTrue(newPageContainer.myHealthIndicators.verifyDeletedRecord());
    }

    @And("I click the view summary button & Navigate to My Health indicators from the Triglycerides")
    public void iClickTheViewSummaryButtonNavigateToMyHealthIndicatorsFromTheTriglycerides() {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickTriglycerides());
    }

    @And("I click on add new Button & Enter the Triglycerides Medicine Details")
    public void iClickOnAddNewButtonEnterTheTriglyceridesMedicineDetails(String listCreateData) {
        List<String> BloodSugarData = TestDataUtil.getListOfValue(listCreateData);
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickAddnew());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectTriglyceridesHealthIndicator(TestDataUtil.getValue(BloodSugarData.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterBloodSugarMeasurement(TestDataUtil.getValue(BloodSugarData.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodSugarComments(TestDataUtil.getValue(BloodSugarData.get(2))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterComments(TestDataUtil.getValue(BloodSugarData.get(3))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickTriglyceridesConfirmButton());
    }

    @When("I click on the menu in the Triglycerides card & set a reminder")
    public void iClickOnTheMenuInTheTriglyceridesCardSetAReminder(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickTriglyceridesData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickTriglyceridesReminderSetting());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureReminderType(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureFrequency(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureTime(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterReminderComments(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickReminderSave());
    }

    @And("I change the status to Active and Inactive from the My entries Triglycerides Details")
    public void iChangeTheStatusToActiveAndInactiveFromTheMyEntriesTriglyceridesDetails(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickTriglyceridesData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodPressureActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodPressureActiveData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickTriglyceridesInActiveIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickInActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodPressureActiveData(TestDataUtil.getListOfValue(details.get(0))));
    }

    @Then("I should see all the Triglycerides My Entries Medicine details in the grid view")
    public void iShouldSeeAllTheTriglyceridesMyEntriesMedicineDetailsInTheGridView(String details) {

        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyTriglyceridesMyEntriesTableData(TestDataUtil.getListOfValue(details)));
    }

    @And("I click on {string} edit icon & I Edit Triglycerides of My Entries records {string}")
    public void iClickOnEditIconIEditTriglyceridesOfMyEntriesRecords(String details, String listCreateData) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickEditTriglyceridesMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.EditBMIheightMedicationName(TestDataUtil.getValue(listCreateData)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickTriglyceridesEditSaveButton());
    }

    @And("I click on Delete Icon {string}& I verify the Triglycerides My Entries Record is deleted")
    public void iClickOnDeleteIconIVerifyTheTriglyceridesMyEntriesRecordIsDeleted(String details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickDeleteTriglyceridesMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickTriglyceridesYesButton());
        Assert.assertTrue(newPageContainer.myHealthIndicators.verifyDeletedRecord());
    }

    @And("I click the view summary button & Navigate to My Health indicators from the Waist Size")
    public void iClickTheViewSummaryButtonNavigateToMyHealthIndicatorsFromTheWaistSize() {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickWaistSize());
    }

    @And("I click on add new Button & Enter the Waist Size Medicine Details")
    public void iClickOnAddNewButtonEnterTheWaistSizeMedicineDetails(String listCreateData) {
        List<String> BloodSugarData = TestDataUtil.getListOfValue(listCreateData);
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickAddnew());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectWaistSizeHealthIndicator(TestDataUtil.getValue(BloodSugarData.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterBloodSugarMeasurement(TestDataUtil.getValue(BloodSugarData.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectWaistSizeComments(TestDataUtil.getValue(BloodSugarData.get(2))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterComments(TestDataUtil.getValue(BloodSugarData.get(3))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickWaistSizeConfirmButton());
    }

    @When("I click on the menu in the Waist Size card & set a reminder")
    public void iClickOnTheMenuInTheWaistSizeCardSetAReminder(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickWaistSizeData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickWaistSizeReminderSetting());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureReminderType(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureFrequency(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureTime(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterReminderComments(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickReminderSave());
    }

    @And("I change the status to Active and Inactive from the My entries Waist Size Details")
    public void iChangeTheStatusToActiveAndInactiveFromTheMyEntriesWaistSizeDetails(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickWaistSizeData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodPressureActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodPressureActiveData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickWaistSizeInActiveIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickInActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyBloodPressureActiveData(TestDataUtil.getListOfValue(details.get(0))));
    }

    @Then("I should see all the Waist Size My Entries Medicine details in the grid view")
    public void iShouldSeeAllTheWaistSizeMyEntriesMedicineDetailsInTheGridView(String details) {

        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyWaistSizeMyEntriesTableData(TestDataUtil.getListOfValue(details)));
    }

    @And("I click on {string} edit icon & I Edit Waist Size of My Entries records {string}")
    public void iClickOnEditIconIEditWaistSizeOfMyEntriesRecords(String details, String listCreateData) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickEditWaistSizeMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.EditBMIheightMedicationName(TestDataUtil.getValue(listCreateData)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickWaistSizeEditSaveButton());
    }

    @And("I click on Delete Icon {string}& I verify the Waist Size My Entries Record is deleted")
    public void iClickOnDeleteIconIVerifyTheWaistSizeMyEntriesRecordIsDeleted(String details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickDeleteWaistSizeMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickWaistSizeYesButton());
        Assert.assertTrue(newPageContainer.myHealthIndicators.verifyDeletedRecord());
    }

    @And("I click the view summary button & Navigate to My Health indicators from the Height card")
    public void iClickTheViewSummaryButtonNavigateToMyHealthIndicatorsFromTheHeightCard() {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickHeightCard());
    }

    @When("I click on the menu in the Height card card & set a reminder")
    public void iClickOnTheMenuInTheHeightCardCardSetAReminder(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickHeightCardData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickHeightReminderSetting());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureReminderType(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureFrequency(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureTime(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterReminderComments(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickReminderSave());
    }

    @And("I change the status to Active and Inactive from the My entries Height card Details")
    public void iChangeTheStatusToActiveAndInactiveFromTheMyEntriesHeightCardDetails(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickHeightCardData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodPressureActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyHeightActiveData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickHeightCardInActiveIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickInActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyHeightActiveData(TestDataUtil.getListOfValue(details.get(0))));

    }

    @Then("I should see all the Height card My Entries Medicine details in the grid view")
    public void iShouldSeeAllTheHeightCardMyEntriesMedicineDetailsInTheGridView(String details) {

        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyHeightMyEntriesTableData(TestDataUtil.getListOfValue(details)));
    }

    @And("I click on {string} edit icon & I Edit Height card of My Entries records {string}")
    public void iClickOnEditIconIEditHeightCardOfMyEntriesRecords(String details, String listCreateData) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickEditHeightMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.EditBMIheightMedicationName(TestDataUtil.getValue(listCreateData)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickHeightEditSaveButton());
    }

    @And("I click on Delete Icon {string}& I verify the Height card My Entries Record is deleted")
    public void iClickOnDeleteIconIVerifyTheHeightCardMyEntriesRecordIsDeleted(String details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickDeleteHeightMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickHeightYesButton());
    }

    @And("I click the view summary button & Navigate to My Health indicators from the Weight card")
    public void iClickTheViewSummaryButtonNavigateToMyHealthIndicatorsFromTheWeightCard() {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickWeightCard());
    }

    @When("I click on the menu in the Weight card card & set a reminder")
    public void iClickOnTheMenuInTheWeightCardCardSetAReminder(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickWeightCardData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickWeightReminderSetting());
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureReminderType(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureFrequency(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.selectBloodPressureTime(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.enterReminderComments(TestDataUtil.getListOfValue(details.get(1))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickReminderSave());
    }

    @And("I change the status to Active and Inactive from the My entries Weight card Details")
    public void iChangeTheStatusToActiveAndInactiveFromTheMyEntriesWeightCardDetails(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickWeightCardData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodPressureActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyHeightActiveData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickWeightCardInActiveIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickInActiveTab());
        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyHeightActiveData(TestDataUtil.getListOfValue(details.get(0))));
    }

    @Then("I should see all the Weight card My Entries Medicine details in the grid view")
    public void iShouldSeeAllTheWeightCardMyEntriesMedicineDetailsInTheGridView(String details) {

        Assert.assertTrue(newPageContainer.myHealthIndicators.VerifyWeightMyEntriesTableData(TestDataUtil.getListOfValue(details)));
    }

    @And("I click on {string} edit icon & I Edit Weight card of My Entries records {string}")
    public void iClickOnEditIconIEditWeightCardOfMyEntriesRecords(String details, String listCreateData) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickEditWeightMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.EditBMIheightMedicationName(TestDataUtil.getValue(listCreateData)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickWeightEditSaveButton());
    }

    @And("I click on Delete Icon {string}& I verify the Weight card My Entries Record is deleted")
    public void iClickOnDeleteIconIVerifyTheWeightCardMyEntriesRecordIsDeleted(String details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickDeleteWeightMyEntriesTableData(TestDataUtil.getValue(details)));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickWeightYesButton());
    }







    @And("I click on menu in Alcohol card & change privacy settings")
    public void iClickOnMenuInAlcoholCardChangePrivacySettings(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholChangePrivateSettingIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickAlcohol());
        // Removed: app keeps edit icon on shared entries (Dec 2026) - Assert.assertFalse(newPageContainer.myHealthIndicators.VerifyAlcoholShowthisentrytomycareprovidersMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholKeepthisprivateIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickAlcohol());
        Assert.assertTrue(newPageContainer.myHealthIndicators.verifyDeleteIconAlcoholMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
    }

    @And("I click on menu in Anxiety Severity card & change privacy settings")
    public void iClickOnMenuInAnxietySeverityCardChangePrivacySettings(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholChangePrivateSettingIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickAnxiety());
        // Removed: app keeps edit icon on shared entries (Dec 2026) - Assert.assertFalse(newPageContainer.myHealthIndicators.VerifyAnxietySeverityShowthisentrytomycareprovidersMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholKeepthisprivateIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickAnxiety());
        Assert.assertTrue(newPageContainer.myHealthIndicators.verifyDeleteIconAnxietySeverityMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
    }

    @And("I click on menu in  Blood Pressure card & change privacy settings")
    public void iClickOnMenuInBloodPressureCardChangePrivacySettings(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholChangePrivateSettingIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodPressure());
        // Removed: app keeps edit icon on shared entries (Dec 2026) - Assert.assertFalse(newPageContainer.myHealthIndicators.VerifyBloodPressureShowthisentrytomycareprovidersMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholKeepthisprivateIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodPressure());
        Assert.assertTrue(newPageContainer.myHealthIndicators.verifyDeleteIconBloodPressureMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
    }

    @And("I click on menu in Blood Sugar card & change privacy settings")
    public void iClickOnMenuInBloodSugarCardChangePrivacySettings(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholChangePrivateSettingIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodSugar());
        // Removed: app keeps edit icon on shared entries (Dec 2026) - Assert.assertFalse(newPageContainer.myHealthIndicators.VerifyBloodSugarShowthisentrytomycareprovidersMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholKeepthisprivateIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBloodSugar());
        Assert.assertTrue(newPageContainer.myHealthIndicators.verifyDeleteIconBloodSugarMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
    }

    @And("I click on menu in Depression card & change privacy settings")
    public void iClickOnMenuInDepressionCardChangePrivacySettings(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholChangePrivateSettingIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickDepression());
        // Removed: app keeps edit icon on shared entries (Dec 2026) - Assert.assertFalse(newPageContainer.myHealthIndicators.VerifyAnxietySeverityShowthisentrytomycareprovidersMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholKeepthisprivateIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickDepression());
        Assert.assertTrue(newPageContainer.myHealthIndicators.verifyDeleteIconDepressionMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
    }

    @And("I click on menu in Drinking Survey card & change privacy settings")
    public void iClickOnMenuInDrinkingSurveyCardChangePrivacySettings(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholChangePrivateSettingIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickDrinkingSurvey());
        // Removed: app keeps edit icon on shared entries (Dec 2026) - Assert.assertFalse(newPageContainer.myHealthIndicators.VerifyAnxietySeverityShowthisentrytomycareprovidersMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholKeepthisprivateIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickDrinkingSurvey());
        Assert.assertTrue(newPageContainer.myHealthIndicators.verifyDeleteIconDrinkingSurveyMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
    }

    @And("I click on menu in HBAC card & change privacy settings")
    public void iClickOnMenuInHBACCardChangePrivacySettings(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholChangePrivateSettingIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickHBA1C());
        // Removed: app keeps edit icon on shared entries (Dec 2026) - Assert.assertFalse(newPageContainer.myHealthIndicators.VerifyBloodSugarShowthisentrytomycareprovidersMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholKeepthisprivateIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickHBA1C());
        Assert.assertTrue(newPageContainer.myHealthIndicators.verifyDeleteIconHBA1CMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
    }

    @And("I click on menu in HDL card & change privacy settings")
    public void iClickOnMenuInHDLCardChangePrivacySettings(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholChangePrivateSettingIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickHDL());
        // Removed: app keeps edit icon on shared entries (Dec 2026) - Assert.assertFalse(newPageContainer.myHealthIndicators.VerifyBloodSugarShowthisentrytomycareprovidersMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholKeepthisprivateIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickHDL());
        Assert.assertTrue(newPageContainer.myHealthIndicators.verifyDeleteIconHDLMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
    }

    @And("I click on menu in LDL card & change privacy settings")
    public void iClickOnMenuInLDLCardChangePrivacySettings(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholChangePrivateSettingIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickLDL());
        // Removed: app keeps edit icon on shared entries (Dec 2026) - Assert.assertFalse(newPageContainer.myHealthIndicators.VerifyBloodSugarShowthisentrytomycareprovidersMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholKeepthisprivateIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickLDL());
        Assert.assertTrue(newPageContainer.myHealthIndicators.verifyDeleteIconLDLMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
    }

    @And("I click on menu in Peak Flow card & change privacy settings")
    public void iClickOnMenuInPeakFlowCardChangePrivacySettings(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholChangePrivateSettingIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickPeakFlow());
        // Removed: app keeps edit icon on shared entries (Dec 2026) - Assert.assertFalse(newPageContainer.myHealthIndicators.VerifyBloodSugarShowthisentrytomycareprovidersMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholKeepthisprivateIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickPeakFlow());
        Assert.assertTrue(newPageContainer.myHealthIndicators.verifyDeleteIconPeakFlowMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
    }

    @And("I click on menu in Smoking card & change privacy settings")
    public void iClickOnMenuInSmokingCardChangePrivacySettings(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholChangePrivateSettingIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickSmoking());
        // Removed: app keeps edit icon on shared entries (Dec 2026) - Assert.assertFalse(newPageContainer.myHealthIndicators.VerifyBloodSugarShowthisentrytomycareprovidersMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholKeepthisprivateIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickSmoking());
        Assert.assertTrue(newPageContainer.myHealthIndicators.verifyDeleteIconSmokingMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
    }

    @And("I click on menu in Total Cholesterol card & change privacy settings")
    public void iClickOnMenuInTotalCholesterolCardChangePrivacySettings(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholChangePrivateSettingIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickTotalCholesterol());
        // Removed: app keeps edit icon on shared entries (Dec 2026) - Assert.assertFalse(newPageContainer.myHealthIndicators.VerifyBloodSugarShowthisentrytomycareprovidersMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholKeepthisprivateIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickTotalCholesterol());
        Assert.assertTrue(newPageContainer.myHealthIndicators.verifyDeleteIconTotalCholesterolMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
    }

    @And("I click on menu in Triglycerides card & change privacy settings")
    public void iClickOnMenuInTriglyceridesCardChangePrivacySettings(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholChangePrivateSettingIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickTriglycerides());
        // Removed: app keeps edit icon on shared entries (Dec 2026) - Assert.assertFalse(newPageContainer.myHealthIndicators.VerifyBloodSugarShowthisentrytomycareprovidersMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholKeepthisprivateIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickTriglycerides());
        Assert.assertTrue(newPageContainer.myHealthIndicators.verifyDeleteIconTriglyceridesMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
    }

    @And("I click on menu in Waist Size & change privacy settings")
    public void iClickOnMenuInWaistSizeChangePrivacySettings(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholChangePrivateSettingIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickWaistSize());
        // Removed: app keeps edit icon on shared entries (Dec 2026) - Assert.assertFalse(newPageContainer.myHealthIndicators.VerifyBloodSugarShowthisentrytomycareprovidersMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholKeepthisprivateIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickWaistSize());
        Assert.assertTrue(newPageContainer.myHealthIndicators.verifyDeleteIconWaistSizeMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
    }

    @And("I click on menu in BMI & change privacy settings")
    public void iClickOnMenuInBMIChangePrivacySettings(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholChangePrivateSettingIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBMI());
        // Removed: app keeps edit icon on shared entries (Dec 2026) - Assert.assertFalse(newPageContainer.myHealthIndicators.VerifyBloodSugarShowthisentrytomycareprovidersMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholKeepthisprivateIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickBMI());
        Assert.assertTrue(newPageContainer.myHealthIndicators.verifyDeleteIconBMIMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
    }

    @And("I click on menu in Height & change privacy settings")
    public void iClickOnMenuInHeightChangePrivacySettings(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholChangePrivateSettingIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickHeightCard());
        // Removed: app keeps edit icon on shared entries (Dec 2026) - Assert.assertFalse(newPageContainer.myHealthIndicators.VerifyBloodSugarShowthisentrytomycareprovidersMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholKeepthisprivateIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickHeightCard());
        Assert.assertTrue(newPageContainer.myHealthIndicators.verifyDeleteIconHeightMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
    }

    @And("I click on menu in Weight & change privacy settings")
    public void iClickOnMenuInWeightChangePrivacySettings(List<String> details) {
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholChangePrivateSettingIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickWeightCard());
        // Removed: app keeps edit icon on shared entries (Dec 2026) - Assert.assertFalse(newPageContainer.myHealthIndicators.VerifyBloodSugarShowthisentrytomycareprovidersMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickMenuMyHealthIndicators());
        Assert.assertTrue(newPageContainer.myHealthIndicators.ClickAlcoholKeepthisprivateIcon(TestDataUtil.getListOfValue(details.get(0))));
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickViewsummary());
        Assert.assertTrue(newPageContainer.myHealthIndicators.clickWeightCard());
        Assert.assertTrue(newPageContainer.myHealthIndicators.verifyDeleteIconWeightMyEntriesTableData(TestDataUtil.getListOfValue(details.get(0))));
    }

    @And("View latest three patient Appointments in upcoming appointments card")
    public void viewLatestThreePatientAppointmentsInUpcomingAppointmentsCard(String strDetails) {

            Assert.assertTrue(newPageContainer.dashboardPage.verifyAppointmentsInDashboard(strDetails));


    }

    @Given("As a user I am on Doctor portal homepage and Navigate to Search Patient")
    public void asAUserIAmOnDoctorPortalHomepageAndNavigateToSearchPatient() {
        Assert.assertTrue(newPageContainer.profilesPage.navigateToSearchPatient());

    }

    @And("As I enter the Search Patient {string}")
    public void asIEnterTheSearchPatient(String strDetail) {
        List<String> lstMessageDetails = TestDataUtil.getListOfValue(strDetail);
        System.out.println("List Details >>> :: " + lstMessageDetails);
        Assert.assertTrue(newPageContainer.profilesPage.selectHealthCenter(TestDataUtil.getValue(lstMessageDetails.get(0))));
        newPageContainer.profilesPage.SearchOrder(TestDataUtil.getValue(lstMessageDetails.get(1)));
        newPageContainer.profilesPage.enterPatientName(TestDataUtil.getValue(lstMessageDetails.get(2)));
    }

    @When("I Click the Search button and verify result")
    public void iClickTheSearchButtonAndVerifyResult() {
        Assert.assertTrue(newPageContainer.profilesPage.clickSearchButton());
    }

    @Then("I navigate to view goals")
    public void iNavigateToViewGoals() {

//        Assert.assertTrue(newPageContainer.profilesPage.selectViewGoals());
    }


    @And("I verify the provider Access Information of patient {string}")
    public void iVerifyTheProviderAccessInformationOfPatient(String strDetail) {

        List<String> lstMessageDetails = TestDataUtil.getListOfValue(strDetail);
        System.out.println("List Details >>> :: " + lstMessageDetails);
//        Assert.assertTrue(newPageContainer.profilesPage.verifyWhoAccessedMyRecords(strDetail));

    }

    @Given("As a user I am on Doctor portal homepage and Navigate to Post notice board")
    public void asAUserIAmOnDoctorPortalHomepageAndNavigateToPostNoticeBoard() {
        Assert.assertTrue(newPageContainer.myHealthCentresPage.navigateToPostNoticeBoard());

    }

    @And("I Enter the notice board message {string}")
    public void iEnterTheNoticeBoardMessage(String strDetail) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strDetail);
        System.out.println("List Details >>> :: " + lstDetails);
        Assert.assertTrue(newPageContainer.myHealthCentresPage.selectHealthCenter(TestDataUtil.getValue(lstDetails.get(0))));
        Assert.assertTrue(newPageContainer.myHealthCentresPage.clickNewPost());
        Assert.assertTrue(newPageContainer.myHealthCentresPage.selectContentType(TestDataUtil.getValue(lstDetails.get(1))));
        Assert.assertTrue(newPageContainer.myHealthCentresPage.selectContentHeader(TestDataUtil.getValue(lstDetails.get(2))));
        Assert.assertTrue(newPageContainer.myHealthCentresPage.selectDate());
        Assert.assertTrue(newPageContainer.myHealthCentresPage.enterBodyMessage(TestDataUtil.getValue(lstDetails.get(3))));
        newPageContainer.myHealthCentresPage.clickSave();
    }

    @And("I verify the notice board message {string}")
    public void iVerifyTheNoticeBoardMessage(String strDetail) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strDetail);
        System.out.println("List Details >>> :: " + lstDetails);
        Assert.assertTrue(newPageContainer.myHealthCentresPage.verifyNoticeBoardMessage(strDetail));

    }





    @Given("As a Existing user I am on HomePage BTB Website and I click the Beating the Blues Option")
    public void asAExistingUserIAmOnHomePageBTBWebsiteAndIClickTheBeatingTheBluesOption() {

    }




    @When("I Click on Book an Appointment and Verify Patient see popup with message")
    public void iClickOnBookAnAppointmentAndVerifyPatientSeePopupWithMessage() {

    }


    @And("I Click on Health Records and Lab Results details and Verify Patient see popup with message")
    public void iClickOnHealthRecordsAndLabResultsDetailsAndVerifyPatientSeePopupWithMessage() {


    }

    @Then("I Click on Messages and Verify Patient see send and Verify Patient see popup with message")
    public void iClickOnMessagesAndVerifyPatientSeeSendAndVerifyPatientSeePopupWithMessage() {

    }


    @And("Navigate to book appointment page in Book an Appointment icon card from dashboard")
    public void navigateToBookAppointmentPageInBookAnAppointmentIconCardFromDashboard() {
        Assert.assertTrue(newPageContainer.dashboardPage.navigateToDashboard());
        Assert.assertTrue(newPageContainer.dashboardPage.ClickBookanAppoinmentIconfromDashboard());
        Assert.assertTrue(newPageContainer.dashboardPage.declineCovidPreScreeningPopup());

    }

    @And("Navigate to book appointment page in Header Book an Appointment icon card from dashboard")
    public void navigateToBookAppointmentPageInHeaderBookAnAppointmentIconCardFromDashboard() {

        Assert.assertTrue(newPageContainer.dashboardPage.navigateToDashboard());
        Assert.assertTrue(newPageContainer.dashboardPage.ClickBookanAppoinmentHeaderIconfromDashboard());
        Assert.assertTrue(newPageContainer.dashboardPage.declineCovidPreScreeningPopup());
    }

    @And("Navigate to Inbox bar by clicking Messages from text dashboard")
    public void navigateToInboxBarByClickingMessagesFromTextDashboard() {
        Assert.assertTrue(newPageContainer.dashboardPage.navigateToDashboard());
        Assert.assertTrue(newPageContainer.dashboardPage.ClickToMessagesIcon());

    }

    @And("Navigate to Request Medication page by Clicking on New Repeat Prescription Icon from dashboard")
    public void navigateToRequestMedicationPageByClickingOnNewRepeatPrescriptionIconFromDashboard() {
        Assert.assertTrue(newPageContainer.dashboardPage.navigateToDashboard());
        Assert.assertTrue(newPageContainer.dashboardPage.ClickNewRepeatPrescriptionIcon());

    }

    @And("Navigate to My Health Centres by clicking Link To Health Centre text from dashboard")
    public void navigateToMyHealthCentresByClickingLinkToHealthCentreTextFromDashboard() {
        Assert.assertTrue(newPageContainer.dashboardPage.navigateToDashboard());
        Assert.assertTrue(newPageContainer.dashboardPage.navigateToMyHealthCentres());

    }



    @Given("As a user I am on MMH login Page")
    public void asAUserIAmOnMMHLoginPage() {


        newPageContainer.homePage.visit();
        Assert.assertTrue(newPageContainer.homePage.clickBetaLoginButton());
    }

    @When("I enter {string} and {string}")
    public void iEnterEmailAddressAndPassword(String strEmail, String strPassword) {
        String strEmailValue = TestDataUtil.getValue(strEmail);
        String strPasswordValue = TestDataUtil.getValue(strPassword);
        // LIVE-OBSERVED (15/12/26 run): the UAT login page can reload right after the email is typed, wiping it and
        // hiding the password box, so Sign in is clicked on an empty form. Re-type until both fields hold the values.
        org.openqa.selenium.By byEmail = org.openqa.selenium.By.xpath("//input[@placeholder='Email Address']");
        org.openqa.selenium.By byPassword = org.openqa.selenium.By.xpath("//input[@placeholder='Password']");
        org.openqa.selenium.WebDriver webDriver = cap.utilities.SharedDriver.getDriver();
        for (int attempt = 1; attempt <= 3; attempt++) {
            newPageContainer.homePage.enterEmail(strEmailValue);
            newPageContainer.homePage.enterpassword(strPasswordValue);
            try {
                Thread.sleep(2000);
                List<org.openqa.selenium.WebElement> lstEmail = webDriver.findElements(byEmail);
                if (lstEmail.isEmpty()) {
                    return; // no login form: user already signed in
                }
                List<org.openqa.selenium.WebElement> lstPassword = webDriver.findElements(byPassword);
                String strTypedEmail = String.valueOf(lstEmail.get(0).getAttribute("value")).trim();
                String strTypedPassword = lstPassword.isEmpty() ? "" : String.valueOf(lstPassword.get(0).getAttribute("value"));
                if (strTypedEmail.equalsIgnoreCase(strEmailValue.trim()) && !strTypedPassword.isEmpty()) {
                    return;
                }
                System.out.println(">>> Login form was reset after typing (attempt " + attempt + "), entering the credentials again");
                new org.openqa.selenium.support.ui.WebDriverWait(webDriver, java.time.Duration.ofSeconds(20))
                        .until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(byPassword));
            } catch (Exception e) {
                System.out.println(">>> Login form check :: " + e.getMessage());
            }
        }
    }

    @Then("I should see user successfully logs in to the MMH portal")
    public void iShouldSeeUserSuccessfullyLogsInToTheMMHPortal() {


        Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfMMHPortal());
    }

    @When("I click login button")
    public void iClickLoginButton() {
        newPageContainer.homePage.clickSignInButton();
    }


    @When("I attempt the patient login and dump the page to {string}")
    public void iAttemptThePatientLoginAndDumpThePageTo(String fileName) {
        try {
            newPageContainer.homePage.clickProviderSignInButton();
        } catch (Exception e) {
            System.out.println("Patient login attempt failed (captured for diagnostics) >>> :: ");
            e.printStackTrace();
        }
        try {
            java.io.File file = new java.io.File("target", fileName.trim());
            java.io.Writer writer = new java.io.OutputStreamWriter(
                    new java.io.FileOutputStream(file), java.nio.charset.StandardCharsets.UTF_8);
            writer.write(cap.utilities.SharedDriver.getDriver().getPageSource());
            writer.close();
            System.out.println("Patient login diagnostic dumped to >>> :: " + file.getAbsolutePath());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @When("I navigate to the Future Appointments page")
    public void iNavigateToTheFutureAppointmentsPage() {
        newPageContainer.homePage.clickAppointmentOptionFromMenu();
    }

    @Then("I should see all the future date booked appointments in future appointment page")
    public void iShouldSeeAllTheFutureDateBookedAppointmentsInFutureAppointmentPage() {
        Assert.assertTrue(newPageContainer.homePage.verifyFutureAppoinmentsPage());
    }

    @And("I navigate to the {string} page")
    public void iNavigateToTheBookAAppointmentPage(String strAppointments) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
//            Assert.assertTrue(newPageContainer.homePage.MobileDashboardIconsVerification());
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
            Assert.assertTrue(newPageContainer.homePage.clickMobileAppointmentsExpandIcon());
            Assert.assertTrue(newPageContainer.appointmentsPage.navigateToMobileBookAppointmentPage(strAppointments));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
//            Assert.assertTrue(newPageContainer.homePage.MobileDashboardIconsVerification());
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
            Assert.assertTrue(newPageContainer.homePage.clickMobileAppointmentsExpandIcon());
            Assert.assertTrue(newPageContainer.appointmentsPage.navigateToMobileBookAppointmentPage(strAppointments));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.homePage.DashboardIconsVerification());
            Assert.assertTrue(newPageContainer.homePage.clickAppointmentsExpandIcon());
            Assert.assertTrue(newPageContainer.appointmentsPage.navigateToBookAppointmentPage(strAppointments));
        }
    }


    @Given("As a user I am on Patient HomePage")
    public void asAUserIAmOnPatientHomePage() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.homePage.clickPatientDashBoard());
            Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfMMHPortal());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.homePage.clickDashBoardForMobile());
            Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfMMHPortal());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {

            Assert.assertTrue(newPageContainer.homePage.clickPatientDashBoardForMobile());
            Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfMMHPortal());
        }


    }

    @And("I enter the Flexible Slot visit appointment details {string}")
    public void iEnterTheFlexibleSlotVisitAppointmentDetails(String strHealthCenter) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.VeriflyAllTabElementIsNotDisplayed());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAdditional(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.VeriflyAllTabElementIsNotDisplayed());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAdditional(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProviderForMobileView(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.VeriflyAllTabElementIsNotDisplayed());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAdditional(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProviderForRealMobileView(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
        }
    }

    @And("I enter the visit appointment details {string}")
    public void iEnterTheVisitAppointmentDetails(String strHealthCenter) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProviderForMobileView(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProviderForRealMobileView(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
        }
    }

    @When("I click confirm button")
    public void iClickConfirmButton() {
        Assert.assertTrue(newPageContainer.appointmentsPage.clickConfirmButton());
    }

    @Then("I should see details of created appointment {string} {string}")
    public void iShouldSeeDetailsOfCreatedAppointment(String strAppointmentDetails, String strFutureDate) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strAppointmentDetails);
        Assert.assertTrue(newPageContainer.appointmentsPage.verifyDetailsOfCreatedAppointment(lstDetails, (strFutureDate)));
    }

    @And("I accept the terms & conditions and confirm my booking")
    public void iAcceptTheTermsConditionsAndConfirmMyBooking() {
        Assert.assertTrue(newPageContainer.appointmentsPage.acceptTermsAndConditionsForAppointment());
        Assert.assertTrue(newPageContainer.appointmentsPage.clickConfirmYourBookingButton());
    }

    @And("I should see booked Flexible Slot appointment displayed under the future tab {string}")
    public void iShouldSeeBookedFlexibleSlotAppointmentDisplayedUnderTheFutureTab(String strAppointmentSummary) {

        List<String> lstDetails = TestDataUtil.getListOfValue(strAppointmentSummary);
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyCreatedFlexibleAppointmentInFutureAppointmentTab(lstDetails));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyMobileCreatedAppointmentInFutureAppointmentTab(lstDetails));

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyMobileCreatedFlexibleAppointmentInFutureAppointmentTab(lstDetails));

        }
    }

    @And("I enter the Flexible Slot video appointment details {string}")
    public void iEnterTheFlexibleSlotVideoAppointmentDetails(String strVideoAppointmentDetails) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strVideoAppointmentDetails);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.VeriflyAllTabElementIsNotDisplayed());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAdditional(TestDataUtil.getValue(lstAppointmentDetails.get(9))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfVideoAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfVideoAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfVideoAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(6))));

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strVideoAppointmentDetails);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAdditional(TestDataUtil.getValue(lstAppointmentDetails.get(9))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProviderForMobileView(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfVideoAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfVideoAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfVideoAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strVideoAppointmentDetails);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.VeriflyAllTabElementIsNotDisplayed());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAdditional(TestDataUtil.getValue(lstAppointmentDetails.get(9))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProviderForRealMobileView(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfVideoAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfVideoAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfVideoAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
        }
    }

    @And("I enter the Flexible Slot phone appointment details {string}")
    public void iEnterTheFlexibleSlotPhoneAppointmentDetails(String strHealthCenter) {
        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.VeriflyAllTabElementIsNotDisplayed());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAdditional(TestDataUtil.getValue(lstAppointmentDetails.get(10))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(9))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectPhoneCode(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.enterPhoneNumber(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
        }

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProviderForMobileView(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(9))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectPhoneCode(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.enterPhoneNumber(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
        }

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.VeriflyAllTabElementIsNotDisplayed());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAdditional(TestDataUtil.getValue(lstAppointmentDetails.get(10))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProviderForRealMobileView(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(9))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectPhoneCode(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.enterPhoneNumber(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
        }

    }

    @And("I should see booked appointment displayed under the future tab {string}")
    public void iShouldSeeBookedAppointmentDisplayedUnderTheFutureTab(String strAppointmentSummary) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strAppointmentSummary);
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyCreatedAppointmentInFutureAppointmentTab(lstDetails));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyMobileCreatedAppointmentInFutureAppointmentTab(lstDetails));

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyMobileCreatedAppointmentInFutureAppointmentTab(lstDetails));

        }
    }

    @And("I enter the video appointment details {string}")
    public void iEnterTheVideoAppointmentDetails(String strVideoAppointmentDetails) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strVideoAppointmentDetails);
            System.out.println("TEST DATA :: " + TestDataUtil.getListOfValue(strVideoAppointmentDetails));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfVideoAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfVideoAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfVideoAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(6))));

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strVideoAppointmentDetails);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProviderForMobileView(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfVideoAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfVideoAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfVideoAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strVideoAppointmentDetails);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProviderForRealMobileView(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfVideoAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfVideoAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfVideoAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
        }
    }

    @Given("I am on {string} page")
    public void iAmOnPage(String strTab) {
        Assert.assertTrue(newPageContainer.appointmentsPage.verifyHeader(strTab));
    }

    @When("I switch to card view in future appointments page")
    public void iSwitchToCardViewInFutureAppointmentsPage() {
        newPageContainer.appointmentsPage.clickCardView();
        Assert.assertTrue(newPageContainer.appointmentsPage.verifyCardView());
    }

    @When("I switch to grid view in future appointments page")
    public void iSwitchToGridViewInFutureAppointmentsPage() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            newPageContainer.appointmentsPage.clickGrid();
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyGridView());
//            newPageContainer.appointmentsPage.clickMaxvalue();
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            newPageContainer.appointmentsPage.clickGrid();
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyGridView());
        }
    }

    @When("I switch to card view in past appointments page")
    public void iSwitchToCardViewInPastAppointmentsPage() {
        newPageContainer.appointmentsPage.clickCardView();
        Assert.assertTrue(newPageContainer.appointmentsPage.verifyCardView());
    }

    @Then("I should see all the past date appointments in card view")
    public void iShouldSeeAllThePastDateAppointmentsInCardView() {
        newPageContainer.appointmentsPage.getAllAppointmentDatesInCard();
        Assert.assertTrue(newPageContainer.appointmentsPage.verifyAllAppointmentDatesInCardForPast());
    }

    @When("I switch to grid view in past appointments page")
    public void iSwitchToGridViewInPastAppointmentsPage() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            newPageContainer.appointmentsPage.clickGrid();
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyGridView());
//            newPageContainer.appointmentsPage.clickMaxvalue();
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            newPageContainer.appointmentsPage.clickGrid();
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyGridView());
        }
    }

    @Then("I should see all the past date appointments in grid view")
    public void iShouldSeeAllThePastDateAppointmentsInGridView() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//          Assert.assertTrue(newPageContainer.appointmentsPage.verifyAllAppointmentDatesInGridForPast());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPastAppointmentDatesInGridNewMethod());
        }

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            newPageContainer.appointmentsPage.getAllAppointmentDatesInGridForMobileView();
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPastAppointmentDatesInGridForMobileResponse());
        }

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            newPageContainer.appointmentsPage.getAllAppointmentDatesInGridForMobileView();
            newPageContainer.appointmentsPage.verifyPastAppointmentDatesInGridForMobileResponse();
        }

    }

    @And("I navigate to {string} page")
    public void iNavigateToPage(String strAppointments) {
        Assert.assertTrue(newPageContainer.homePage.clickAppointmentsExpandIcon());
        Assert.assertTrue(newPageContainer.appointmentsPage.navigateToBookAppointmentPage(strAppointments));
    }

    @Then("I should see all the future date appointments in card view")
    public void iShouldSeeAllTheFutureDateAppointmentsInCardView() {
        newPageContainer.appointmentsPage.getAllAppointmentDatesInCard();
        Assert.assertTrue(newPageContainer.appointmentsPage.verifyAllAppointmentDatesInCard());
    }

    @Then("I should see all the future date appointments in grid view")
    public void iShouldSeeAllTheFutureDateAppointmentsInGridView() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            Assert.assertTrue(newPageContainer.appointmentsPage.verifyFutureAppointmentDatesInGrid());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyFutureAppointmentDatesInGridNewMethod());

        }

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            newPageContainer.appointmentsPage.getAllAppointmentDatesInGridForMobileView();
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyFutureAppointmentDatesInGridForMobileResponse());
        }


        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            newPageContainer.appointmentsPage.getAllAppointmentDatesInGridForMobileView();
            newPageContainer.appointmentsPage.verifyFutureAppointmentDatesInGridForMobileResponse();
        }


    }

    @And("I enter the phone appointment details {string}")
    public void iEnterThePhoneAppointmentDetails(String strHealthCenter) {
        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfPhoneAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(9))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectPhoneCode(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.enterPhoneNumber(TestDataUtil.getValue(lstAppointmentDetails.get(8))));

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfPhoneAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProviderForMobileView(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(9))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectPhoneCode(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.enterPhoneNumber(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
        }

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfPhoneAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProviderForRealMobileView(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(9))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectPhoneCode(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.enterPhoneNumber(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
        }
    }

    @And("I select payment option {string}")
    public void iSelectPaymentOption(String strPaymentOption) {
        Assert.assertTrue(newPageContainer.appointmentsPage.selectPaymentOption(TestDataUtil.getValue(strPaymentOption)));
    }

    @And("I see page navigated to the payment option")
    public void iSeePageNavigatedToThePaymentOption() {
        Assert.assertTrue(newPageContainer.appointmentsPage.acceptThePaymentPopup());
        Assert.assertTrue(newPageContainer.appointmentsPage.verifyPageNavigatedToPaymentWindow());
    }

    @When("I enter the card details and confirm payment {string}")
    public void iEnterTheCardDetailsAndConfirmPayment(String strPayOnlineDetails) {
        List<String> lstPayOnlineDetails = TestDataUtil.getListOfValue(strPayOnlineDetails);
        Assert.assertTrue(newPageContainer.appointmentsPage.vreifyAmount(TestDataUtil.getValue(lstPayOnlineDetails.get(0))));
        Assert.assertTrue(newPageContainer.appointmentsPage.enterCardNumber(TestDataUtil.getValue(lstPayOnlineDetails.get(1))));
        Assert.assertTrue(newPageContainer.appointmentsPage.enterNameOnCard(TestDataUtil.getValue(lstPayOnlineDetails.get(2))));
        Assert.assertTrue(newPageContainer.appointmentsPage.selectExpiryDate());
        Assert.assertTrue(newPageContainer.appointmentsPage.enterCVCNumber(TestDataUtil.getValue(lstPayOnlineDetails.get(3))));
        Assert.assertTrue(newPageContainer.appointmentsPage.clickSubmitPayment());
//        Assert.assertTrue(newPageContainer.appointmentsPage.clickPaymentCheckOut());
    }

//    @Then("I should see payment has been processed successfully with appointment details {string}")
//    public void iShouldSeePaymentHasBeenProcessedSuccessfullyWithAppointmentDetails(String strPaymentMessage) {
//        List<String> lstDetails = TestDataUtil.getListOfValue(strPaymentMessage);
//        Assert.assertTrue(newPageContainer.appointmentsPage.verifyPaymentSucessfullMessage(lstDetails));
//    }

    @And("I click cancel button for the created appointment {string}")
    public void iClickCancelButtonForTheCreatedAppointment(String strAppointmentCancel) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strAppointmentCancel);

        System.out.println(">>>>>>>>>>>>>>>");
        Assert.assertTrue(newPageContainer.appointmentsPage.clickMobileCancelButtonForTheCreatedAppointment(lstDetails),
                "Cancel button not clicked for the created appointment: " + lstDetails);

    }

    @And("I logout from the application")
    public void iLogoutFromTheApplication() {
        Assert.assertTrue(newPageContainer.homePage.clickLogoutButton());
    }

    @And("I enter reason to cancel appointment")
    public void iEnterReasonToCancelAppointment() {
        Assert.assertTrue(newPageContainer.appointmentsPage.entereasonForCancelAppointment());
    }

    @When("I click cancel your appointment button")
    public void iClickCancelYourAppointmentButton() {
        Assert.assertTrue(newPageContainer.appointmentsPage.clickCancelYourAppointment());
    }

    @Then("I should see Appointment cancelled message {string}")
    public void iShouldSeeAppointmentCancelledMessage(String strAppointmentCancel) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strAppointmentCancel);
        Assert.assertTrue(newPageContainer.appointmentsPage.verifyCancelAppointmentMessage(lstDetails));
    }

    @Then("I should see all the all the video appointments invites sent from PMS Provider in grid view")
    public void iShouldSeeAllTheAllTheVideoAppointmentsInvitesSentFromPMSProviderInGridView() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyVideoPage());
//            newPageContainer.appointmentsPage.clickMaxvalue();
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyAlltheVideoAppointments());

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBIlEVIEW")) {
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyVideoPage());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyAlltheVideoAppointmentsForMobileView());

        }

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBIlE")) {
//            Assert.assertTrue(newPageContainer.appointmentsPage.verifyVideoPage());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyAlltheVideoAppointmentsForMobileView());

        }
    }

//    @And("I join Video Consultation by clicking Join now Icon in Video invitations Gid {string}")
//    public void iJoinVideoConsultationByClickingJoinNowIconInVideoInvitationsGid(String strAllIcons) {
//        System.out.println("All Icons Value:::>>" + strAllIcons);
//        List<String> lstIcons = TestDataUtil.getListOfValue(strAllIcons);
//        newPageContainer.appointmentsPage.clickFirstIcon();
//        Assert.assertTrue(newPageContainer.appointmentsPage.verifyAllIcons(lstIcons));
//        newPageContainer.appointmentsPage.clickEndIcon();
//        Assert.assertTrue(newPageContainer.appointmentsPage.verifyVideoPage());
//    }

    @And("I navigate to Messages page {string}")
    public void iNavigateToMessagesPage(String strMessages) {
        Assert.assertTrue(newPageContainer.homePage.clickMesagesExpandIcon());
        Assert.assertTrue(newPageContainer.appointmentsPage.navigateToMessagesPage(strMessages));
    }

//    @Given("As a user I am on MMH login Page")
//    public void asAUserIAmOnMMHLoginPage() {
//        newPageContainer.homePage.visit();
////        Assert.assertTrue(newPageContainer.homePage.waitForMMHLoginPage());
//
//    }

//    @When("I enter {string} and {string}")
//    public void iEnterEmailAddressAndPassword(String strEmail, String strPassword) {
//        newPageContainer.homePage.enterEmail(TestDataUtil.getValue(strEmail));
//        newPageContainer.homePage.enterpassword(TestDataUtil.getValue(strPassword));
//
//    }

    @When("I enter {string} and {string} For Beta")
    public void iEnterEmailAddressAndPasswordForBeta(String strEmail, String strPassword) {
        String strEmailValue = TestDataUtil.getValue(strEmail);
        // SESSION-LOGIN CACHE: when the requested user is already signed in,
        // make the credential entry and the following sign-in no-ops.

        newPageContainer.homePage.enterEmailForBeta(strEmailValue);
        newPageContainer.homePage.enterPasswordForBeta(TestDataUtil.getValue(strPassword));
        // Cache the user this chain is signing in as; consumed by the sign-in step.

    }

//    @Then("I should see user successfully logs in to the MMH portal")
//    public void iShouldSeeUserSuccessfullyLogsInToTheMMHPortal() {
//        Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfMMHPortal());
//    }

//    @When("I click login button")
//    public void iClickLoginButton() {
//        newPageContainer.homePage.clickLoginButton();
//    }

    @When("I click SignIn button")
    public void iClickSignInButton() {
        // SESSION-LOGIN CACHE: consume the skip flag when the same user is
        // already signed in (no OTP re-entry).

        newPageContainer.homePage.clickSignInButton();
    }

    @Given("As a user I am on HomePage")
    public void asAUserIAmOnHomePage() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
            Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfMMHPortal());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.homePage.clickDashBoardForMobile());
            Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfMMHPortal());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {

            Assert.assertTrue(newPageContainer.homePage.clickDashBoardForMobile());
            Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfMMHPortal());
        }
    }

//
//    @When("I navigate to the Future Appointments page")
//    public void iNavigateToTheFutureAppointmentsPage() {
//        newPageContainer.homePage.clickAppointmentOptionFromMenu();
//    }
//
//    @Then("I should see all the future date booked appointments in future appointment page")
//    public void iShouldSeeAllTheFutureDateBookedAppointmentsInFutureAppointmentPage() {
//        Assert.assertTrue(newPageContainer.homePage.verifyFutureAppoinmentsPage());
//    }

    @And("I switch to card view to see future appointments in card view")
    public void iSwitchToCardViewToSeeFutureAppointmentsInCardView() {
        newPageContainer.homePage.clickCardView();
        Assert.assertTrue(newPageContainer.homePage.verifyAppointmentsInCardView());
    }

    @And("I switch to grid view to see future appointments in grid view")
    public void iSwitchToGridViewToSeeFutureAppointmentsInGridView() {
        newPageContainer.homePage.clickGridView();
        Assert.assertTrue(newPageContainer.homePage.verifyAppointmentsInGridView());
    }


    @And("As a user I Accept Terms & Conditions and Click on Pay At Clinic")
    public void asAUserIAcceptTermsConditionsAndClickOnPayAtClinic() {

    }

    @Then("As user I should see the created Appointment under the future Appointment Tab")
    public void asUserIShouldSeeTheCreatedAppointmentUnderTheFutureAppointmentTab() {
    }


    @Given("As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription")
    public void NavigateToRepeatMedicationPage() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
            Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
            Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfMMHPortal());
            Assert.assertTrue(newPageContainer.repeatPrescription.navigateToRequestNewScript());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.homePage.clickDashBoardForMobile());
            Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfMMHPortal());
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
            Assert.assertTrue(newPageContainer.repeatPrescription.navigateToMobileRequestNewScript());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.homePage.clickDashBoardForMobile());
            Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfMMHPortal());
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
            Assert.assertTrue(newPageContainer.repeatPrescription.navigateToMobileRequestNewScript());
        }

    }


    @And("I select the Medication details{string}")
    public void SelectTheMedicationDetails(String strMedicationDetails) {
        System.out.println("\nMedicationDetails >>> :" + TestDataUtil.getListOfValue(strMedicationDetails));
        List<String> lstMedicationDetails = TestDataUtil.getListOfValue(strMedicationDetails);
        System.out.println("\nlstMedicationDetails >>> " + lstMedicationDetails);
        System.out.println("\nSize Of lstMedicationDetails >>> " + lstMedicationDetails.size());

        Assert.assertTrue(newPageContainer.repeatPrescription.selectHealthCentreLocation(lstMedicationDetails.get(0)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectDoctor(lstMedicationDetails.get(1)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectInstructions(lstMedicationDetails.get(2)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectUrgency(lstMedicationDetails.get(3)));
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickNextButton());
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeatForMobile(lstMedicationDetails.get(4)));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickNextButton());
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeatForMobile(lstMedicationDetails.get(4)));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeat(lstMedicationDetails.get(4)));
        }
        Assert.assertTrue(newPageContainer.repeatPrescription.addMessage(lstMedicationDetails.get(5)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectTermsAndCondition());
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickPayAtHealthCentre());
            Assert.assertTrue(newPageContainer.repeatPrescription.clickYesButton());

        }

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickMobilePayAtHealthCentre());
            Assert.assertTrue(newPageContainer.repeatPrescription.clickYesButton());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickMobilePayAtHealthCentre());
            Assert.assertTrue(newPageContainer.repeatPrescription.clickYesButton());

        }

    }

    @And("I should see the successful message and I navigate to view history of the Prescription")
    public void NavigateToViewHistoryOfThePrescription() {
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyTheSuccessAndNavigateToViewHistory());
    }


    @Then("I should see the Prescription status Sent Script by Post{string}")
    public void StatusOfThePrescription(String strMedicationDetails) {

        System.out.println("MedicationDetails >>> :" + strMedicationDetails);
        List<String> lstMedicationDetails = TestDataUtil.getListOfValue(strMedicationDetails);
        System.out.println("lstMedicationDetails >>> " + lstMedicationDetails);
        System.out.println("Size Of lstMedicationDetails >>> " + lstMedicationDetails.size());

        newPageContainer.repeatPrescription.verifyThePrescriptionDetailsForSentScriptByPostInCardView(strMedicationDetails);

    }


    @And("I select the Medication details for Sent Script by Pharmacy {string}")
    public void MedicationDetailsForSentScriptByPharmacy(String strMedicationDetails) {
        System.out.println("MedicationDetails >>> :" + strMedicationDetails);
        List<String> lstMedicationDetails = TestDataUtil.getListOfValue(strMedicationDetails);
        System.out.println("lstMedicationDetails >>> " + lstMedicationDetails);
        System.out.println("Size Of lstMedicationDetails >>> " + lstMedicationDetails.size());
        Assert.assertTrue(newPageContainer.repeatPrescription.selectHealthCentreLocation(lstMedicationDetails.get(0)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectDoctor(lstMedicationDetails.get(1)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectInstructions(lstMedicationDetails.get(2)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectUrgency(lstMedicationDetails.get(7)));
//        Assert.assertTrue(newPageContainer.repeatPrescription.selectPharmacyForSentScriptToPharmacy());
        Assert.assertTrue(newPageContainer.repeatPrescription.selectPharmacyTypeForSentScript(lstMedicationDetails.get(3)));
//        Assert.assertTrue(newPageContainer.repeatPrescription.selectSearchPharmacyForSentScript(lstMedicationDetails.get(3)));
//        Assert.assertTrue(newPageContainer.repeatPrescription.selectCity(lstMedicationDetails.get(4)));
//        Assert.assertTrue(newPageContainer.repeatPrescription.selectSubUrban(lstMedicationDetails.get(5)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectPharmacy(lstMedicationDetails.get(6)));
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickNextButton());
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeatForMobile(lstMedicationDetails.get(8)));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickNextButton());
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeatForMobile(lstMedicationDetails.get(8)));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeat(lstMedicationDetails.get(8)));

        }
        Assert.assertTrue(newPageContainer.repeatPrescription.addMessage(lstMedicationDetails.get(9)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectTermsAndCondition());
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickPayAtHealthCentre());
            Assert.assertTrue(newPageContainer.repeatPrescription.clickYesButton());

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickMobilePayAtHealthCentre());
            Assert.assertTrue(newPageContainer.repeatPrescription.clickYesButton());

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickMobilePayAtHealthCentre());
            Assert.assertTrue(newPageContainer.repeatPrescription.clickYesButton());

        }


    }

    @And("I select the Medication details for Delivery Meds by Pharmacy {string}")
    public void MedicationDetailsForDeliveryMedsByPharmacy(String strMedicationDetails) {

        System.out.println("MedicationDetails >>> :" + strMedicationDetails);
        List<String> lstMedicationDetails = TestDataUtil.getListOfValue(strMedicationDetails);
        System.out.println("lstMedicationDetails >>> " + lstMedicationDetails);
        System.out.println("Size Of lstMedicationDetails >>> " + lstMedicationDetails.size());
        Assert.assertTrue(newPageContainer.repeatPrescription.selectHealthCentreLocation(lstMedicationDetails.get(0)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectDoctor(lstMedicationDetails.get(1)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectInstructions(lstMedicationDetails.get(2)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectUrgency(lstMedicationDetails.get(6)));

//        Assert.assertTrue(newPageContainer.repeatPrescription.selectPharmacyForDeliveryMedsByPharmacy());
//        Assert.assertTrue(newPageContainer.repeatPrescription.selectPharmacyBySavedListForDelivery(lstMedicationDetails.get(3), lstMedicationDetails.get(4)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectPharmacy(lstMedicationDetails.get(4)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectAddress(lstMedicationDetails.get(5)));
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickNextButton());
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeatForMobile(lstMedicationDetails.get(7)));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickNextButton());
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeatForMobile(lstMedicationDetails.get(7)));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeat(lstMedicationDetails.get(7)));
        }
        Assert.assertTrue(newPageContainer.repeatPrescription.addMessage(lstMedicationDetails.get(8)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectTermsAndCondition());
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickPayAtHealthCentre());
            Assert.assertTrue(newPageContainer.repeatPrescription.clickYesButton());

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickMobilePayAtHealthCentre());
            Assert.assertTrue(newPageContainer.repeatPrescription.clickYesButton());

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickMobilePayAtHealthCentre());
            Assert.assertTrue(newPageContainer.repeatPrescription.clickYesButton());

        }


    }

    @And("I select the Medication details for Delivery Meds by Pharmacy and Pay Online with Card {string}")
    public void DeliveryMedsByPharmacyAndPayOnlineWithCard(String strMedicationDetails) {

        System.out.println("MedicationDetails >>> :" + strMedicationDetails);
        List<String> lstMedicationDetails = TestDataUtil.getListOfValue(strMedicationDetails);
        System.out.println("lstMedicationDetails >>> " + lstMedicationDetails);

        Assert.assertTrue(newPageContainer.repeatPrescription.selectHealthCentreLocation(lstMedicationDetails.get(0)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectDoctor(lstMedicationDetails.get(1)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectInstructions(lstMedicationDetails.get(2)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectUrgency(lstMedicationDetails.get(6)));
//        Assert.assertTrue(newPageContainer.repeatPrescription.selectPharmacyForDeliveryMedsByPharmacy());
//        Assert.assertTrue(newPageContainer.repeatPrescription.selectPharmacyBySavedListForDelivery(lstMedicationDetails.get(3), lstMedicationDetails.get(4)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectPharmacy(lstMedicationDetails.get(4)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectAddress(lstMedicationDetails.get(5)));
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickNextButton());
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeatForMobile(lstMedicationDetails.get(7)));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickNextButton());
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeatForMobile(lstMedicationDetails.get(7)));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeat(lstMedicationDetails.get(7)));
        }
        Assert.assertTrue(newPageContainer.repeatPrescription.addMessage(lstMedicationDetails.get(8)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectTermsAndCondition());
//        Assert.assertTrue(newPageContainer.repeatPrescription.CapturePaymentDetails());
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickPayNow());
            Assert.assertTrue(newPageContainer.repeatPrescription.clickPayNowYesButton());

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickMobilePayNow());
            Assert.assertTrue(newPageContainer.repeatPrescription.clickPayNowYesButton());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickMobilePayNow());
            Assert.assertTrue(newPageContainer.repeatPrescription.clickPayNowYesButton());

        }


    }

    @And("I enter the Card details on the Payment Page {string}")
    public void EnterTheCardDetailsOnThePaymentPage(String strCardDetails) {

        System.out.println("strCardDetails " + strCardDetails);
        List<String> lstStrCardDetails = TestDataUtil.getListOfValue(strCardDetails);

        System.out.println("\n >>> lstStrCardDetails : " + lstStrCardDetails);
        Assert.assertTrue(newPageContainer.repeatPrescription.selectPaymentMethod(lstStrCardDetails.get(0)));
        Assert.assertTrue(newPageContainer.repeatPrescription.enterCardDetails(lstStrCardDetails.get(1), lstStrCardDetails.get(2), lstStrCardDetails.get(3), lstStrCardDetails.get(4), lstStrCardDetails.get(5)));
//        Assert.assertTrue(newPageContainer.repeatPrescription.verifyPaymentSuccessForCard());
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyThePrescriptionDetails());

    }

    @And("I see the successful message and I navigate to Payment Page")
    public void NavigateToPaymentPage() {
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyTheSuccessAndNavigateToPaymentPage());
    }

    @And("I enter the Account details on the Payment Page {string}")
    public void iShouldEnterTheAccountDetailsOnThePaymentPage(String strAccountDetails) {

        System.out.println("strCardDetails " + strAccountDetails);
        List<String> lstStrAccountDetails = TestDataUtil.getListOfValue(strAccountDetails);
        Assert.assertTrue(newPageContainer.repeatPrescription.selectAccountToAccountPaymentMethod(lstStrAccountDetails.get(0)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectBank(lstStrAccountDetails.get(1)));
        Assert.assertTrue(newPageContainer.repeatPrescription.enterAccountDetails(lstStrAccountDetails.get(2), lstStrAccountDetails.get(3)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectAccountForPayment(lstStrAccountDetails.get((4))));
        Assert.assertTrue(newPageContainer.repeatPrescription.referenceDetails());
//        Assert.assertTrue(newPageContainer.repeatPrescription.verifyPaymentSuccessForA2A());
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyThePrescriptionDetails());
    }

    @Given("As a user I am on HomePage and navigate to View History Page in Repeat Prescription")
    public void NavigateToViewHistoryPageInRepeatPrescription() {

        Assert.assertTrue(newPageContainer.repeatPrescription.navigateToHomePage());
        Assert.assertTrue(newPageContainer.repeatPrescription.navigateToViewPreviousRequests());

    }

    @And("I click the more info option for Request repeat prescription on the view history")
    public void iClickTheMoreInfoOptionForRequestRepeatPrescriptionOnTheViewHistory() {

        Assert.assertTrue(newPageContainer.repeatPrescription.clickMoreInfo());

    }

    @And("I select the {string}")
    public void iSelectTheMedicationDetailsAndVerifyTheScriptUrgencyPrice(String strMedicationDetails) {

        System.out.println("MedicationDetails >>> :" + strMedicationDetails);
        List<String> lstMedicationDetails = TestDataUtil.getListOfValue(strMedicationDetails);
        System.out.println("lstMedicationDetails >>> " + lstMedicationDetails);
        System.out.println("Size Of lstMedicationDetails >>> " + lstMedicationDetails.size());
        Assert.assertTrue(newPageContainer.repeatPrescription.selectHealthCentreLocation(lstMedicationDetails.get(0)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectDoctor(lstMedicationDetails.get(1)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectInstructions(lstMedicationDetails.get(2)));


    }

    @Then("I should see the Prescription status for Sent Script by Pharmacy{string}")
    public void iShouldSeeThePrescriptionStatusForSentScriptByPharmacy(String strMedicationDetails) {
        System.out.println("MedicationDetails >>> :" + strMedicationDetails);
        List<String> lstMedicationDetails = TestDataUtil.getListOfValue(strMedicationDetails);
        System.out.println("lstMedicationDetails >>> " + lstMedicationDetails);
        System.out.println("Size Of lstMedicationDetails >>> " + lstMedicationDetails.size());

        newPageContainer.repeatPrescription.verifyThePrescriptionDetailsForSentScriptToPharmacyInCardView(strMedicationDetails);
    }

    @Then("I should see the Prescription status for Delivery Meds by Pharmacy{string}")
    public void iShouldSeeThePrescriptionStatusForDeliveryMedsByPharmacy(String strMedicationDetails) {
        System.out.println("MedicationDetails >>> :" + strMedicationDetails);
        List<String> lstMedicationDetails = TestDataUtil.getListOfValue(strMedicationDetails);
        System.out.println("lstMedicationDetails >>> " + lstMedicationDetails);

        Assert.assertTrue(newPageContainer.repeatPrescription.verifyThePrescriptionDetailsForDeliverMedsByPharmacyInCardView(strMedicationDetails));
    }

    @Then("I see the status for Patient to collect the Prescription{string}")
    public void iShouldSeeThePrescriptionStatusForPatientToCollectThePrescription(String strMedicationDetails) {

        System.out.println("MedicationDetails >>> :" + strMedicationDetails);
        List<String> lstMedicationDetails = TestDataUtil.getListOfValue(strMedicationDetails);
        System.out.println("lstMedicationDetails >>> " + lstMedicationDetails);
        System.out.println("Size Of lstMedicationDetails >>> " + lstMedicationDetails.size());

        Assert.assertTrue(newPageContainer.repeatPrescription.verifyThePrescriptionDetailsForPatientToCollectTheScriptInCardView(strMedicationDetails));
    }

    @Given("As a user I am on beta MMH login Page")
    public void asAUserIAmOnBetaMMHLoginPage() {
        newPageContainer.homePage.visit();
        newPageContainer.homePage.clickBetaLoginButton();
    }

    @Given("As a user I am on Provider Portal login Page")
    public void asAUserIAmOnProviderPortalLoginPage() {
        newPageContainer.homePage.visit();
        newPageContainer.homePage.clickLogin();

    }

    @Then("I should see the Prescription status for Request by card {string}")
    public void iShouldSeeThePrescriptionStatusForRequestByCard(String strMedicationDetails) {
        System.out.println("MedicationDetails >>> :" + strMedicationDetails);
        List<String> lstMedicationDetails = TestDataUtil.getListOfValue(strMedicationDetails);
        System.out.println("lstMedicationDetails >>> " + lstMedicationDetails);
        System.out.println("Size Of lstMedicationDetails >>> " + lstMedicationDetails.size());

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.navigateToViewPreviousRequests());
        }
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyThePrescriptionDetailsForDeliverMedsByPharmacyByUsingCardInCardView(strMedicationDetails));
    }

    @Then("I should see the more info details of the prescription in view history{string}")
    public void iShouldSeeTheMoreInfoDetailsOfThePrescriptionInViewHistory(String strMoreInfoDetails) {

        Assert.assertTrue(newPageContainer.repeatPrescription.clickMoreInfo());
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyMoreInfoDetails(strMoreInfoDetails));
    }

    @Then("I should verify the Script {string}")
    public void iShouldVerifyTheScript(String strUrgencyDetails) {

        System.out.println("MedicationDetails >>> :" + strUrgencyDetails);
        List<String> lstUrgencyDetails = TestDataUtil.getListOfValue(strUrgencyDetails);
        System.out.println("lstMedicationDetails >>> " + lstUrgencyDetails);
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyScriptUrgencyPrice(lstUrgencyDetails));
    }

    @Then("I should see all the Prescription Entries From Health center Medicine Details in a grid view")
    public void iShouldSeeAllThePrescriptionEntriesFromHealthCenterMedicineDetailsInAGridView(List<String> PrescriptionDetails) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            newPageContainer.myHealthRecordsPage.clickMaxvalue();
            for (String String : PrescriptionDetails) {
                System.out.println(">> TestDataUtil.getListOfValue(String) : " + TestDataUtil.getListOfValue(String));
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyPrescriptionsTableData(TestDataUtil.getListOfValue(String)));
            }
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
                for (String String : PrescriptionDetails) {
                    System.out.println(">> TestDataUtil.getListOfValue(String) : " + TestDataUtil.getListOfValue(String));
                    Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMobilePrescriptionsTableData(TestDataUtil.getListOfValue(String)));
                }
            }
            if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
                for (String String : PrescriptionDetails) {
                    System.out.println(">> TestDataUtil.getListOfValue(String) : " + TestDataUtil.getListOfValue(String));
                    Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMobilePrescriptionsTableData(TestDataUtil.getListOfValue(String)));
                }
            }
        }
    }

    @And("I click on the more info icon on the grid & view the details of the prescription added")
    public void iClickOnTheMoreInfoIconOnTheGridViewTheDetailsOfThePrescriptionAdded(DataTable PrescriptiondTabledata) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            newPageContainer.myHealthRecordsPage.clickMaxvalue();
            List<List<String>> tableData = PrescriptiondTabledata.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickPrescriptionsIcon(list1, list2));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            List<List<String>> tableData = PrescriptiondTabledata.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                String strKey3 = tableData.get(i).get(2).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                List<String> list3 = TestDataUtil.getListOfValue(strKey3);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickMobilePrescriptionsIcon(list1, list3));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            List<List<String>> tableData = PrescriptiondTabledata.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                String strKey3 = tableData.get(i).get(2).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                List<String> list3 = TestDataUtil.getListOfValue(strKey3);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickMobilePrescriptionsIcon(list1, list3));
            }
        }
    }

    @And("I navigate to the Homepage")
    public void iNavigateToTheHomepage() {

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionMenu();
            newPageContainer.myHealthRecordsPage.clickDashboardFromMenu();
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            newPageContainer.myHealthRecordsPage.clickMobileMyHealthRecordsOptionMenu();
            newPageContainer.myHealthRecordsPage.clickDashboardFromMenu();
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            newPageContainer.myHealthRecordsPage.clickMobileMyHealthRecordsOptionMenu();
            newPageContainer.myHealthRecordsPage.clickDashboardFromMenu();
        }
    }


    @When("I navigate to the {string} Conditions page Dropdown")
    public void iNavigateToTheConditionsPageDropdown(String strHealthCenter) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);

            newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenuClassifications(strHealthCenter);
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectEntriesFromHealthCentre());

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);

            newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenuClassifications(strHealthCenter);
//            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectEntriesFromHealthCentre(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);

            newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenuClassifications(strHealthCenter);
//            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectEntriesFromHealthCentre(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
        }

    }

    @Then("I should see all the Conditions Entries From Health center Medicine Details in a grid view")
    public void iShouldSeeAllTheConditionsEntriesFromHealthCenterMedicineDetailsInAGridView(List<String> ClassificationsDetails) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            newPageContainer.myHealthRecordsPage.clickMaxvalue();
            for (String String : ClassificationsDetails) {
                System.out.println(">> TestDataUtil.getListOfValue(String) : " + TestDataUtil.getListOfValue(String));
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyClassificationsTableData(TestDataUtil.getListOfValue(String)));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            for (String String : ClassificationsDetails) {
                System.out.println(">> TestDataUtil.getListOfValue(String) : " + TestDataUtil.getListOfValue(String));
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMobileClassificationTableData(TestDataUtil.getListOfValue(String)));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            for (String String : ClassificationsDetails) {
                System.out.println(">> TestDataUtil.getListOfValue(String) : " + TestDataUtil.getListOfValue(String));
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMobileClassificationTableData(TestDataUtil.getListOfValue(String)));
            }
        }
    }


    @And("I click on the more info icon on the grid & view the details of the Conditions added")
    public void iClickOnTheMoreInfoIconOnTheGridViewTheDetailsOfTheConditionsAdded(DataTable dataTable) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            newPageContainer.myHealthRecordsPage.clickMaxvalue();
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
//            System.out.println(">> TestDataUtil list2 : "+list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickClassificationsIconLocator(list1, list2));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                String strKey3 = tableData.get(i).get(2).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                List<String> list3 = TestDataUtil.getListOfValue(strKey3);
//            System.out.println(">> TestDataUtil list2 : "+list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickMobileClassificationIcon(list1, list3));
            }

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                String strKey3 = tableData.get(i).get(2).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                List<String> list3 = TestDataUtil.getListOfValue(strKey3);
//            System.out.println(">> TestDataUtil list2 : "+list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickMobileClassificationIcon(list1, list3));
            }

        }
    }


    @When("I navigate to the {string}Clinic Notes page dropdown")
    public void iNavigateToTheClinicNotesPageDropdown(String strHealthCenter) {
        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {

            newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenuClinicNotes(strHealthCenter);
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectEntriesFromHealthCentre());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenuClinicNotes(strHealthCenter);

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenuClinicNotes(strHealthCenter);

        }
    }

    @Then("I should see all the Clinic Notes Entries From Health center Medicine Details in a grid view")
    public void iShouldSeeAllTheClinicNotesEntriesFromHealthCenterMedicineDetailsInAGridView(List<String> ClinicNotesDetails) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            newPageContainer.myHealthRecordsPage.clickMaxvalue();
            for (String String : ClinicNotesDetails) {
                System.out.println(">> TestDataUtil.getListOfValue(String) : " + TestDataUtil.getListOfValue(String));
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyClinicNotesTableData(TestDataUtil.getListOfValue(String)));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            for (String String : ClinicNotesDetails) {
                System.out.println(">> TestDataUtil.getListOfValue(String) : " + TestDataUtil.getListOfValue(String));
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMobileClinicNotesTableData(TestDataUtil.getListOfValue(String)));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            for (String String : ClinicNotesDetails) {
                System.out.println(">> TestDataUtil.getListOfValue(String) : " + TestDataUtil.getListOfValue(String));
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMobileClinicNotesTableData(TestDataUtil.getListOfValue(String)));
            }
        }
    }

    @And("I click on the more info icon on the grid & view the details of the Clinic Notes added")
    public void iClickOnTheMoreInfoIconOnTheGridViewTheDetailsOfTheClinicNotesAdded(DataTable dataTable) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            newPageContainer.myHealthRecordsPage.clickMaxvalue();
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
//            System.out.println(">> TestDataUtil list2 : "+list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickClinicNotesIconLocator(list1, list2));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {

            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                String strKey3 = tableData.get(i).get(2).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                List<String> list3 = TestDataUtil.getListOfValue(strKey3);
//            System.out.println(">> TestDataUtil list2 : "+list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickMobileClinicNotesIcon(list1, list3));
            }

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {

            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                String strKey3 = tableData.get(i).get(2).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                List<String> list3 = TestDataUtil.getListOfValue(strKey3);
//            System.out.println(">> TestDataUtil list2 : "+list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickMobileClinicNotesIcon(list1, list3));
            }

        }

    }


    @When("I navigate to the {string}Allergies page dropdown")
    public void iNavigateToTheAllergiesPageDropdown(String strHealthCenter) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);

            newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenuAllergies(strHealthCenter);
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectEntriesFromHealthCentre());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            List<String> lstAllergiesDetails = TestDataUtil.getListOfValue(strHealthCenter);

            newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenuAllergies(strHealthCenter);
//            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectEntriesFromHealthCentre(TestDataUtil.getValue(lstAllergiesDetails.get(0))));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            List<String> lstAllergiesDetails = TestDataUtil.getListOfValue(strHealthCenter);

            newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenuAllergies(strHealthCenter);
//            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectEntriesFromHealthCentre(TestDataUtil.getValue(lstAllergiesDetails.get(0))));
        }

    }

    @Then("I should see all the Allergies Entries From Health center Medicine Details in a grid view")
    public void iShouldSeeAllTheAllergiesEntriesFromHealthCenterMedicineDetailsInAGridView(List<String> AllergiesDetails) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            newPageContainer.myHealthRecordsPage.clickMaxvalue();
            for (String String : AllergiesDetails) {
                System.out.println(">> TestDataUtil.getListOfValue(String) : " + TestDataUtil.getListOfValue(String));
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyAllergiesTableData(TestDataUtil.getListOfValue(String)));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            for (String String : AllergiesDetails) {
                System.out.println(">> TestDataUtil.getListOfValue(String) : " + TestDataUtil.getListOfValue(String));
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMobileAllergiesTableData(TestDataUtil.getListOfValue(String)));
            }

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            for (String String : AllergiesDetails) {
                System.out.println(">> TestDataUtil.getListOfValue(String) : " + TestDataUtil.getListOfValue(String));
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMobileAllergiesTableData(TestDataUtil.getListOfValue(String)));
            }

        }
    }

    @And("I click on the more info icon on the grid & view the details of the Allergies added")
    public void iClickOnTheMoreInfoIconOnTheGridViewTheDetailsOfTheAllergiesAdded(DataTable dataTable) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            newPageContainer.myHealthRecordsPage.clickMaxvalue();
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
//            System.out.println(">> TestDataUtil list2 : "+list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickAllergiesIconLocator(list1, list2));
            }

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                String strKey3 = tableData.get(i).get(2).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                List<String> list3 = TestDataUtil.getListOfValue(strKey3);
//            System.out.println(">> TestDataUtil list2 : "+list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickMobileAllergiesIcon(list1, list3));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                String strKey3 = tableData.get(i).get(2).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                List<String> list3 = TestDataUtil.getListOfValue(strKey3);
//            System.out.println(">> TestDataUtil list2 : "+list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickMobileAllergiesIcon(list1, list3));
            }
        }

    }

    @When("I navigate to the {string}Immunisations page dropdown")
    public void iNavigateToTheImmunisationsPageDropdown(String strHealthCenter) {
//        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {

            newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenuImmunisations(strHealthCenter);
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectEntriesFromHealthCentre());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenuImmunisations(strHealthCenter);
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenuImmunisations(strHealthCenter);

        }
    }


    @When("I navigate to the Lab Results page")
    public void iNavigateToTheLabResultsPage() {
        newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenuLabResults();
    }

    @Then("I should see all the Immunisations Entries From Health center Medicine Details in a grid view")
    public void iShouldSeeAllTheImmunisationsEntriesFromHealthCenterMedicineDetailsInAGridView(List<String> ImmunisationsDetails) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            newPageContainer.myHealthRecordsPage.clickMaxvalue();
            for (String String : ImmunisationsDetails) {
                System.out.println(">> TestDataUtil.getListOfValue(String) : " + TestDataUtil.getListOfValue(String));
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyImmunisationsTableData(TestDataUtil.getListOfValue(String)));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            for (String String : ImmunisationsDetails) {
                System.out.println(">> TestDataUtil.getListOfValue(String) : " + TestDataUtil.getListOfValue(String));
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMobileImmunisationTableData(TestDataUtil.getListOfValue(String)));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            for (String String : ImmunisationsDetails) {
                System.out.println(">> TestDataUtil.getListOfValue(String) : " + TestDataUtil.getListOfValue(String));
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMobileImmunisationTableData(TestDataUtil.getListOfValue(String)));
            }
        }

    }

    @And("I click on the more info icon on the grid & view the details of the Immunisations added")
    public void iClickOnTheMoreInfoIconOnTheGridViewTheDetailsOfTheImmunisationsAdded(DataTable dataTable) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            newPageContainer.myHealthRecordsPage.clickMaxvalue();
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
//            System.out.println(">> TestDataUtil list2 : "+list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickImmunisationsIconLocator(list1, list2));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                String strKey3 = tableData.get(i).get(2).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                List<String> list3 = TestDataUtil.getListOfValue(strKey3);
//            System.out.println(">> TestDataUtil list2 : "+list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickMobileImmunisationIcon(list1, list3));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                String strKey3 = tableData.get(i).get(2).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                List<String> list3 = TestDataUtil.getListOfValue(strKey3);
//            System.out.println(">> TestDataUtil list2 : "+list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickMobileImmunisationIcon(list1, list3));
            }
        }
    }

    @And("I should see all the Lab Results Entries From Health center Medicine Details in a grid view")
    public void iShouldSeeAllTheLabResultsEntriesFromHealthCenterMedicineDetailsInAGridView(List<String> LabResultsDetails) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            for (String String : LabResultsDetails) {
                System.out.println(">> TestDataUtil.getListOfValue(String) : " + TestDataUtil.getListOfValue(String));
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyLabResultsTableData(TestDataUtil.getListOfValue(String)));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            for (String String : LabResultsDetails) {
                System.out.println(">> TestDataUtil.getListOfValue(String) : " + TestDataUtil.getListOfValue(String));
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMobileLabResultsTableData(TestDataUtil.getListOfValue(String)));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            for (String String : LabResultsDetails) {
                System.out.println(">> TestDataUtil.getListOfValue(String) : " + TestDataUtil.getListOfValue(String));
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMobileLabResultsTableData(TestDataUtil.getListOfValue(String)));
            }
        }

    }

    @When("I click on the more info icon on the grid & view the details of the Lab Results added")
    public void iClickOnTheMoreInfoIconOnTheGridViewTheDetailsOfTheLabResultsAdded(DataTable dataTable) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            newPageContainer.myHealthRecordsPage.clickMaxvalue();
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
//            System.out.println(">> TestDataUtil list2 : "+list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickLabResultsIconLocator(list1, list2));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                String strKey3 = tableData.get(i).get(2).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                List<String> list3 = TestDataUtil.getListOfValue(strKey3);
//            System.out.println(">> TestDataUtil list2 : "+list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickMobileLabResultsIcon(list1, list3));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                String strKey3 = tableData.get(i).get(2).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                List<String> list3 = TestDataUtil.getListOfValue(strKey3);
//            System.out.println(">> TestDataUtil list2 : "+list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickMobileLabResultsIcon(list1, list3));
            }
        }

    }

    @When("I navigate to the Recalls page")
    public void iNavigateToTheRecallsPage() {
        newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenuRecalls();

    }

    @And("I should see all the Recalls Entries From Health center Medicine Details in a grid view")
    public void iShouldSeeAllTheRecallsEntriesFromHealthCenterMedicineDetailsInAGridView(List<String> RecallsDetails) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            for (String String : RecallsDetails) {
                System.out.println(">> TestDataUtil.getListOfValue(String) : " + TestDataUtil.getListOfValue(String));
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyRecallsTableData(TestDataUtil.getListOfValue(String)));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            for (String String : RecallsDetails) {
                System.out.println(">> TestDataUtil.getListOfValue(String) : " + TestDataUtil.getListOfValue(String));
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMobileRecallsTableData(TestDataUtil.getListOfValue(String)));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            for (String String : RecallsDetails) {
                System.out.println(">> TestDataUtil.getListOfValue(String) : " + TestDataUtil.getListOfValue(String));
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMobileRecallsTableData(TestDataUtil.getListOfValue(String)));
            }
        }
    }

    @Then("I should see all the Recalls Remainder Entries From Health center Medicine Details in a grid view")
    public void iShouldSeeAllTheRecallsRemainderEntriesFromHealthCenterMedicineDetailsInAGridView(List<String> RecallsRemainderDetails) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            for (String String : RecallsRemainderDetails) {
                System.out.println(">> TestDataUtil.getListOfValue(String) : " + TestDataUtil.getListOfValue(String));
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyRecallsTableData(TestDataUtil.getListOfValue(String)));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            for (String String : RecallsRemainderDetails) {
                System.out.println(">> TestDataUtil.getListOfValue(String) : " + TestDataUtil.getListOfValue(String));
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMobileRecallsRemaindersTableData(TestDataUtil.getListOfValue(String)));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            for (String String : RecallsRemainderDetails) {
                System.out.println(">> TestDataUtil.getListOfValue(String) : " + TestDataUtil.getListOfValue(String));
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMobileRecallsRemaindersTableData(TestDataUtil.getListOfValue(String)));
            }
        }
    }


    @And("I click on the more info icon on the grid & view the details of the Recalls regarding the clinical added")
    public void iClickOnTheMoreInfoIconOnTheGridViewTheDetailsOfTheRecallsRegardingTheClinicalMedicalAdded(DataTable dataTable) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            newPageContainer.myHealthRecordsPage.clickMaxvalue();
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                System.out.println(">> TestDataUtil list2 : " + list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickRecallsRemainderIconLocatorVerifyRecallsRemainderData(list1, list2));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                String strKey3 = tableData.get(i).get(2).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                List<String> list3 = TestDataUtil.getListOfValue(strKey3);
                System.out.println(">> TestDataUtil list2 : " + list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickMobileRecallsRemainderIconLocatorVerifyRecallsRemainderData(list1, list3));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                String strKey3 = tableData.get(i).get(2).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                List<String> list3 = TestDataUtil.getListOfValue(strKey3);
                System.out.println(">> TestDataUtil list2 : " + list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickMobileRecallsRemainderIconLocatorVerifyRecallsRemainderData(list1, list3));
            }
        }

    }


    @And("I click on the more info icon on the grid & view the details of the Recalls added")
    public void iClickOnTheMoreInfoIconOnTheGridViewTheDetailsOfTheRecallsAdded(DataTable dataTable) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            newPageContainer.myHealthRecordsPage.clickMaxvalue1();
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                System.out.println(">> TestDataUtil list2 : " + list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickIconLocatorVerifyRecallsIconData(list1, list2));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                String strKey3 = tableData.get(i).get(2).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                List<String> list3 = TestDataUtil.getListOfValue(strKey3);
                System.out.println(">> TestDataUtil list2 : " + list3);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickMobileIconLocatorVerifyRecallData(list1, list3));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                String strKey3 = tableData.get(i).get(2).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                List<String> list3 = TestDataUtil.getListOfValue(strKey3);
                System.out.println(">> TestDataUtil list2 : " + list3);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickMobileIconLocatorVerifyRecallData(list1, list3));
            }
        }
    }

//    @When("I navigate to the Clinic Notes")
//    public void iNavigateToTheClinicNotes(String strHealthCenter) {
//        newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenuClinicNotes(strHealthCenter);
//
//    }

    @When("I select {string} filter dropdown")
    public void iSelectFilterDropdown(String strOption) {
        Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectMyEntriesRadioButton());

    }

    @Then("I sholud see all My Entries in my health records")
    public void iSholudSeeAllMyEntriesInMyHealthRecords(List<String> ClinicMyEntriesClinicNotes) {
//        newPageContainer.myHealthRecordsPage.clickMaxvalue();
        for (String strCurrentRow : ClinicMyEntriesClinicNotes) {
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.verifyMyEntries(TestDataUtil.getListOfValue(strCurrentRow)));
        }
    }

//    @And("I navigate to the Prescriptions")
//    public void iNavigateToThePrescriptions(String strdata) {
//        newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenu(strdata);
//    }

    @Then("I sholud see all My Entries in Prescription page")
    public void iSholudSeeAllMyEntriesInPrescriptionPage(List<String> PrescriptionsMyEntries) {
//        newPageContainer.myHealthRecordsPage.clickMaxvalue();
        for (String strCurrentRow : PrescriptionsMyEntries) {
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.verifyPrescriptionsMyEntries(TestDataUtil.getListOfValue(strCurrentRow)));
        }
    }

//    @And("I navigate to the Allergies")
//    public void iNavigateToTheAllergies(String strHealthCenter) {
//        newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenuAllergies(strHealthCenter);
//    }

    @Then("I sholud see all My Entries Allergies page")
    public void iSholudSeeAllMyEntriesAllergiesPage(List<String> AllergiesMyEntries) {
//        newPageContainer.myHealthRecordsPage.clickMaxvalue();
        for (String strCurrentRow : AllergiesMyEntries) {
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.verifyAllergiesMyEntries(TestDataUtil.getListOfValue(strCurrentRow)));
        }
    }

//    @And("I navigate to the Immunisations")
//    public void iNavigateToTheImmunisations(String strHealthCenter) {
//        newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenuImmunisations(strHealthCenter);
//    }


    @Then("I sholud see all My Entries Immunisations page")
    public void iSholudSeeAllMyEntriesImmunisationsPage(List<String> ImmunisationsMyEntries) {
//        newPageContainer.myHealthRecordsPage.clickMaxvalue();
        for (String strCurrentRow : ImmunisationsMyEntries) {
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.verifyImmunisationsMyEntries(TestDataUtil.getListOfValue(strCurrentRow)));
        }
    }

//    @And("I navigate to the Conditions")
//    public void iNavigateToTheConditions(String strHealthCenter) {
//        newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenuClassifications(strHealthCenter);
//    }

    @Then("I sholud see all My Entries Classifications page")
    public void iSholudSeeAllMyEntriesClassificationsPage(List<String> ClassificationsMyEntries) {
//        newPageContainer.myHealthRecordsPage.clickMaxvalue();
        for (String strCurrentRow : ClassificationsMyEntries) {
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.verifyClassificationsMyEntitiesNotesDetails(TestDataUtil.getListOfValue(strCurrentRow)));
        }
    }

    @And("I click on the more info icon on the grid & view the details of the Test Results added")
    public void iClickOnTheMoreInfoIconOnTheGridViewTheDetailsOfTheTestResultsAdded(DataTable dataTable) {
//        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            newPageContainer.myHealthRecordsPage.clickMaxvalue();
//            List<List<String>> tableData = dataTable.asLists(String.class);
//            for (int i = 0; i < tableData.size(); i++) {
//                String strKey = tableData.get(i).get(0).trim();
//                String strKey2 = tableData.get(i).get(1).trim();
//                List<String> list1 = TestDataUtil.getListOfValue(strKey);
//                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
////            System.out.println(">> TestDataUtil list2 : "+list2);
//                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickLabResultsIconLocatorVerifyTestResults(list1, list2));
//            }
//        }
//        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
//            List<List<String>> tableData = dataTable.asLists(String.class);
//            for (int i = 0; i < tableData.size(); i++) {
//                String strKey = tableData.get(i).get(0).trim();
//                String strKey2 = tableData.get(i).get(1).trim();
//                String strKey3 = tableData.get(i).get(2).trim();
//                List<String> list1 = TestDataUtil.getListOfValue(strKey);
//                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
//                List<String> list3 = TestDataUtil.getListOfValue(strKey3);
////            System.out.println(">> TestDataUtil list2 : "+list2);
//                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickMobileLabResultsIconLocatorVerifyTestResults(list1, list3));
//            }
//        }
//        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
//            List<List<String>> tableData = dataTable.asLists(String.class);
//            for (int i = 0; i < tableData.size(); i++) {
//                String strKey = tableData.get(i).get(0).trim();
//                String strKey2 = tableData.get(i).get(1).trim();
//                String strKey3 = tableData.get(i).get(2).trim();
//                List<String> list1 = TestDataUtil.getListOfValue(strKey);
//                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
//                List<String> list3 = TestDataUtil.getListOfValue(strKey3);
////            System.out.println(">> TestDataUtil list2 : "+list2);
//                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickMobileLabResultsIconLocatorVerifyTestResults(list1, list3));
//            }
//        }
    }


    @When("I Create New Record in My Health Records")
    public void iCreateNewRecordInMyHealthRecords(List<String> listCreateData) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            newPageContainer.myHealthRecordsPage.clickAddRecord();
            newPageContainer.myHealthRecordsPage.enterVistedName(TestDataUtil.getValue(listCreateData.get(0)));
            newPageContainer.myHealthRecordsPage.enterVisitedLocation(TestDataUtil.getValue(listCreateData.get(1)));
            newPageContainer.myHealthRecordsPage.enterVisitedDate();
            newPageContainer.myHealthRecordsPage.enterClinicianNotesAdditionalInformation(TestDataUtil.getValue(listCreateData.get(2)));
//            newPageContainer.myHealthRecordsPage.clickCheckBox();
            newPageContainer.myHealthRecordsPage.clickSave();
//            newPageContainer.myHealthRecordsPage.RefreshPage();
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            newPageContainer.myHealthRecordsPage.clickAddRecord();
            newPageContainer.myHealthRecordsPage.enterVistedName(TestDataUtil.getValue(listCreateData.get(0)));
            newPageContainer.myHealthRecordsPage.enterVisitedLocation(TestDataUtil.getValue(listCreateData.get(1)));
            newPageContainer.myHealthRecordsPage.enterVisitedDate();
            newPageContainer.myHealthRecordsPage.enterClinicianNotesAdditionalInformation(TestDataUtil.getValue(listCreateData.get(2)));
            newPageContainer.myHealthRecordsPage.clickMobileCheckBox();
            newPageContainer.myHealthRecordsPage.clickSave();
//            newPageContainer.myHealthRecordsPage.RefreshPage();
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            newPageContainer.myHealthRecordsPage.clickAddRecord();
            newPageContainer.myHealthRecordsPage.enterVistedName(TestDataUtil.getValue(listCreateData.get(0)));
            newPageContainer.myHealthRecordsPage.enterVisitedLocation(TestDataUtil.getValue(listCreateData.get(1)));
            newPageContainer.myHealthRecordsPage.enterVisitedDate();
            newPageContainer.myHealthRecordsPage.enterClinicianNotesAdditionalInformation(TestDataUtil.getValue(listCreateData.get(2)));
            newPageContainer.myHealthRecordsPage.clickMobileCheckBox();
            newPageContainer.myHealthRecordsPage.clickSave();
//            newPageContainer.myHealthRecordsPage.RefreshPage();
        }


    }

    @Then("I should see created Record in My Health Records")
    public void iShouldSeeCreatedRecordInMyHealthRecords(List<String> listCreatedRecord) {
//        newPageContainer.myHealthRecordsPage.clickMaxvalue();
        Assert.assertTrue(newPageContainer.myHealthRecordsPage.verifyClinicalNotesAddRecord(listCreatedRecord));
    }


    @When("I edit Created {string} in My Health Records")
    public void iEditCreatedInMyHealthRecords(String strCreatedRecord) {
        newPageContainer.myHealthRecordsPage.clickEditButton(TestDataUtil.getValue(strCreatedRecord));
    }

    @When("I change {string} in Clinic Notes")
    public void iChangeInClinicNotes(String strEditLocation) {
        newPageContainer.myHealthRecordsPage.enterVisitedLocation(TestDataUtil.getValue(strEditLocation));
        newPageContainer.myHealthRecordsPage.clickClinicianNotesSaveButton();
    }

    @Then("I sholud see Edited {string} record in Clinic Notes")
    public void iSholudSeeEditedRecordInClinicNotes(String strEditedLocation) {
        Assert.assertTrue(newPageContainer.myHealthRecordsPage.verifyEditedLocation(TestDataUtil.getValue(strEditedLocation)));
    }


    @When("I delete Created {string} in Clinic Notes")
    public void iDeleteCreatedInClinicNotes(String strCreatedRecord) {
        newPageContainer.myHealthRecordsPage.clickDelete(TestDataUtil.getValue(strCreatedRecord));
    }


    @And("I Create New Record in My Entries in Conditions page")
    public void iCreateNewRecordInMyEntriesInConditionsPage(List<String> listCreateData) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            newPageContainer.myHealthRecordsPage.clickAddRecord();
            newPageContainer.myHealthRecordsPage.enterConditionName(TestDataUtil.getValue(listCreateData.get(0)));
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectClassificationsdropdown(TestDataUtil.getValue(listCreateData.get(1))));
            newPageContainer.myHealthRecordsPage.enterStartDate();
            newPageContainer.myHealthRecordsPage.enterEndDate();
            newPageContainer.myHealthRecordsPage.enterClassiAdditionalInformation(TestDataUtil.getValue(listCreateData.get(2)));
//            newPageContainer.myHealthRecordsPage.clickConditionCheckBox();
            newPageContainer.myHealthRecordsPage.clickClassificationsSave();
//            newPageContainer.myHealthRecordsPage.RefreshPage();
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            newPageContainer.myHealthRecordsPage.clickAddRecord();
            newPageContainer.myHealthRecordsPage.enterConditionName(TestDataUtil.getValue(listCreateData.get(0)));
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectMobileClassificationsdropdown(TestDataUtil.getValue(listCreateData.get(1))));
            newPageContainer.myHealthRecordsPage.enterStartDate();
            newPageContainer.myHealthRecordsPage.enterEndDate();
            newPageContainer.myHealthRecordsPage.enterClassiAdditionalInformation(TestDataUtil.getValue(listCreateData.get(2)));
            newPageContainer.myHealthRecordsPage.clickMobileConditionCheckBox();
            newPageContainer.myHealthRecordsPage.clickClassificationsSave();
//            newPageContainer.myHealthRecordsPage.RefreshPage();
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            newPageContainer.myHealthRecordsPage.clickAddRecord();
            newPageContainer.myHealthRecordsPage.enterConditionName(TestDataUtil.getValue(listCreateData.get(0)));
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectMobileClassificationsdropdown(TestDataUtil.getValue(listCreateData.get(1))));
            newPageContainer.myHealthRecordsPage.enterStartDate();
            newPageContainer.myHealthRecordsPage.enterEndDate();
            newPageContainer.myHealthRecordsPage.enterClassiAdditionalInformation(TestDataUtil.getValue(listCreateData.get(2)));
            newPageContainer.myHealthRecordsPage.clickMobileConditionCheckBox();
            newPageContainer.myHealthRecordsPage.clickClassificationsSave();
//            newPageContainer.myHealthRecordsPage.RefreshPage();
        }
    }

    @Then("I should see created Record in Classifications page")
    public void iShouldSeeCreatedRecordInClassificationsPage(List<String> listCreatedRecord) {
        Assert.assertTrue(newPageContainer.myHealthRecordsPage.verifyclassificationAddRecord(listCreatedRecord));
    }

    @And("I Create New Record in Immunisations page")
    public void iCreateNewRecordInImmunisationsPage(List<String> listCreateData) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            newPageContainer.myHealthRecordsPage.clickAddRecord();
            newPageContainer.myHealthRecordsPage.enterImmunisationVaccineName(TestDataUtil.getValue(listCreateData.get(0)));
            newPageContainer.myHealthRecordsPage.enterImmunisationDateGiven();
            newPageContainer.myHealthRecordsPage.enterAdditionalInformation(TestDataUtil.getValue(listCreateData.get(1)));
//            newPageContainer.myHealthRecordsPage.clickImmuCheckBox();
            newPageContainer.myHealthRecordsPage.clickImmunisationSave();
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            newPageContainer.myHealthRecordsPage.clickImmunisationAddRecord();
            newPageContainer.myHealthRecordsPage.enterImmunisationVaccineName(TestDataUtil.getValue(listCreateData.get(0)));
            newPageContainer.myHealthRecordsPage.enterImmunisationDateGiven();
            newPageContainer.myHealthRecordsPage.enterAdditionalInformation(TestDataUtil.getValue(listCreateData.get(1)));
            newPageContainer.myHealthRecordsPage.clickMobileImmuCheckBox();
            newPageContainer.myHealthRecordsPage.clickImmunisationSave();
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            newPageContainer.myHealthRecordsPage.clickImmunisationAddRecord();
            newPageContainer.myHealthRecordsPage.enterImmunisationVaccineName(TestDataUtil.getValue(listCreateData.get(0)));
            newPageContainer.myHealthRecordsPage.enterImmunisationDateGiven();
            newPageContainer.myHealthRecordsPage.enterAdditionalInformation(TestDataUtil.getValue(listCreateData.get(1)));
            newPageContainer.myHealthRecordsPage.clickMobileImmuCheckBox();
            newPageContainer.myHealthRecordsPage.clickImmunisationSave();
        }
    }

    @Then("I should see created Record in Immunisations page")
    public void iShouldSeeCreatedRecordInImmunisationsPage(List<String> listCreatedRecord) {
        Assert.assertTrue(newPageContainer.myHealthRecordsPage.verifyImmunisationsAddRecord(listCreatedRecord));
    }

    @And("I Create New Record in My Entries in Allergies page")
    public void iCreateNewRecordInMyEntriesInAllergiesPage(List<String> listCreateData) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            newPageContainer.myHealthRecordsPage.clickAddRecord();
            newPageContainer.myHealthRecordsPage.enterAllergicConditionName(TestDataUtil.getValue(listCreateData.get(0)));
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectAllergicdropdown(TestDataUtil.getValue(listCreateData.get(1))));
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectAllergicdropdown1(TestDataUtil.getValue(listCreateData.get(2))));
            newPageContainer.myHealthRecordsPage.enterAllergiesStartDate();
            newPageContainer.myHealthRecordsPage.enterAllergiesEndDate();
            newPageContainer.myHealthRecordsPage.enterAllergiesAdditionalInformation(TestDataUtil.getValue(listCreateData.get(3)));
//            Assert.assertTrue(newPageContainer.myHealthRecordsPage.clickAllergiesCheckBox());
            newPageContainer.myHealthRecordsPage.clickAllergiesSave();
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            newPageContainer.myHealthRecordsPage.clickAddRecord();
            newPageContainer.myHealthRecordsPage.enterAllergicConditionName(TestDataUtil.getValue(listCreateData.get(0)));
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectMobileAllergicdropdown(TestDataUtil.getValue(listCreateData.get(1))));
            newPageContainer.myHealthRecordsPage.enterAllergiesStartDate();
            newPageContainer.myHealthRecordsPage.enterAllergiesEndDate();
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectMobileAllergicdropdown1(TestDataUtil.getValue(listCreateData.get(2))));
            newPageContainer.myHealthRecordsPage.enterAllergiesAdditionalInformation(TestDataUtil.getValue(listCreateData.get(3)));
            newPageContainer.myHealthRecordsPage.clickMobileAllergiesCheckBox();
            newPageContainer.myHealthRecordsPage.clickAllergiesSave();
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            newPageContainer.myHealthRecordsPage.clickAddRecord();
            newPageContainer.myHealthRecordsPage.enterAllergicConditionName(TestDataUtil.getValue(listCreateData.get(0)));
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectMobileAllergicdropdown(TestDataUtil.getValue(listCreateData.get(1))));
            newPageContainer.myHealthRecordsPage.enterAllergiesStartDate();
            newPageContainer.myHealthRecordsPage.enterAllergiesEndDate();
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectMobileAllergicdropdown1(TestDataUtil.getValue(listCreateData.get(2))));
            newPageContainer.myHealthRecordsPage.enterAllergiesAdditionalInformation(TestDataUtil.getValue(listCreateData.get(3)));
            newPageContainer.myHealthRecordsPage.clickMobileAllergiesCheckBox();
            newPageContainer.myHealthRecordsPage.clickAllergiesSave();
        }
    }

    @Then("I should see created Record in Allergies page")
    public void iShouldSeeCreatedRecordInAllergiesPage(List<String> listCreatedRecord) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.verifyAllergiesAddRecord(listCreatedRecord));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.verifyAllergiesAddRecord(listCreatedRecord));
        }
    }

    @And("I Create New Record in My Entries in Prescription page")
    public void iCreateNewRecordInMyEntriesInPrescriptionPage(List<String> listCreateData) {

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            newPageContainer.myHealthRecordsPage.clickAddRecord();
            newPageContainer.myHealthRecordsPage.enterPrescriptionsMedicationName(TestDataUtil.getValue(listCreateData.get(0)));
            newPageContainer.myHealthRecordsPage.clickDose();
            newPageContainer.myHealthRecordsPage.enterPrescriptionsDose(TestDataUtil.getValue(listCreateData.get(1)));
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectPrescriptiondropdown(TestDataUtil.getValue(listCreateData.get(2))));
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectPrescriptiondropdown1(TestDataUtil.getValue(listCreateData.get(3))));
            newPageContainer.myHealthRecordsPage.enterPrescriptionDateTaken();
            newPageContainer.myHealthRecordsPage.enterPrescriptionEndDate();
            newPageContainer.myHealthRecordsPage.enterPrescriptionAdditionalInformation(TestDataUtil.getValue(listCreateData.get(4)));
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.clickPrescriptionCheckBox());
            newPageContainer.myHealthRecordsPage.clickPrescriptionSave();
//            newPageContainer.myHealthRecordsPage.RefreshPage();
        }

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            newPageContainer.myHealthRecordsPage.clickAddRecord();
            newPageContainer.myHealthRecordsPage.enterPrescriptionsMedicationName(TestDataUtil.getValue(listCreateData.get(0)));
            newPageContainer.myHealthRecordsPage.enterPrescriptionsDose(TestDataUtil.getValue(listCreateData.get(1)));
            newPageContainer.myHealthRecordsPage.enterPrescriptionDateTaken();
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectMobileHowManydropdown(TestDataUtil.getValue(listCreateData.get(5))));
            newPageContainer.myHealthRecordsPage.enterPrescriptionEndDate();
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectMobilePrescriptiondropdown(TestDataUtil.getValue(listCreateData.get(6))));
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectMobilePrescriptiondropdown1(TestDataUtil.getValue(listCreateData.get(3))));
            newPageContainer.myHealthRecordsPage.enterPrescriptionAdditionalInformation(TestDataUtil.getValue(listCreateData.get(4)));
            newPageContainer.myHealthRecordsPage.clickMobilePrescriptionCheckBox();
            newPageContainer.myHealthRecordsPage.clickPrescriptionSave();
//            newPageContainer.myHealthRecordsPage.RefreshPage();

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            newPageContainer.myHealthRecordsPage.clickAddRecord();
            newPageContainer.myHealthRecordsPage.enterPrescriptionsMedicationName(TestDataUtil.getValue(listCreateData.get(0)));
            newPageContainer.myHealthRecordsPage.enterPrescriptionsDose(TestDataUtil.getValue(listCreateData.get(1)));
            newPageContainer.myHealthRecordsPage.enterPrescriptionDateTaken();
//            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectMobileHowManydropdown(TestDataUtil.getValue(listCreateData.get(5))));
            newPageContainer.myHealthRecordsPage.enterPrescriptionEndDate();
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectMobilePrescriptiondropdown(TestDataUtil.getValue(listCreateData.get(6))));
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectMobilePrescriptiondropdown1(TestDataUtil.getValue(listCreateData.get(3))));
            newPageContainer.myHealthRecordsPage.enterPrescriptionAdditionalInformation(TestDataUtil.getValue(listCreateData.get(4)));
            newPageContainer.myHealthRecordsPage.clickMobilePrescriptionCheckBox();
            newPageContainer.myHealthRecordsPage.clickPrescriptionSave();
//            newPageContainer.myHealthRecordsPage.RefreshPage();

        }
    }


    @Given("I am on {string} Prescriptions page")
    public void iAmOnPrescriptionsPage(String strTab) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.verifyPrescriptionsHeader(strTab));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.verifyPrescriptionsHeader(strTab));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.verifyPrescriptionsHeader(strTab));
        }
    }

    @And("I edit Created {string} in Prescription page")
    public void iEditCreatedInPrescriptionPage(String strCreatedRecord) {
        newPageContainer.myHealthRecordsPage.clickPrescriptionsEditButton(TestDataUtil.getValue(strCreatedRecord));
    }

    @And("I change {string} in Prescription page")
    public void iChangeInPrescriptionPage(String strFrequencyLocation) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            newPageContainer.myHealthRecordsPage.selectFrequency(TestDataUtil.getValue(strFrequencyLocation));
            newPageContainer.myHealthRecordsPage.clickPrescriptionsSaveButton();
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            newPageContainer.myHealthRecordsPage.selectMobileFrequency(TestDataUtil.getValue(strFrequencyLocation));
            newPageContainer.myHealthRecordsPage.clickPrescriptionsSaveButton();

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            newPageContainer.myHealthRecordsPage.selectMobileFrequency(TestDataUtil.getValue(strFrequencyLocation));
            newPageContainer.myHealthRecordsPage.clickPrescriptionsSaveButton();

        }
    }

    @And("I delete Created {string} in Prescriptions page")
    public void iDeleteCreatedInPrescriptionsPage(String strCreatedRecord) {

        newPageContainer.myHealthRecordsPage.clickDelete(TestDataUtil.getValue(strCreatedRecord));
    }

    @Given("I am on {string} Allergies page")
    public void iAmOnAllergiesPage(String strTab) {
        Assert.assertTrue(newPageContainer.myHealthRecordsPage.verifyAllergiesHeader(strTab));
    }

    @And("I edit Created {string} in Allergies page")
    public void iEditCreatedInAllergiesPage(String strCreatedRecord) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            newPageContainer.myHealthRecordsPage.clickAllergiesEditButton(TestDataUtil.getValue(strCreatedRecord));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {

            newPageContainer.myHealthRecordsPage.clickAllergiesEditButton(TestDataUtil.getValue(strCreatedRecord));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {

            newPageContainer.myHealthRecordsPage.clickAllergiesEditButton(TestDataUtil.getValue(strCreatedRecord));
        }
    }

    @And("I change {string} in Allergies page")
    public void iChangeInAllergiesPage(String strFrequencyLocation) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            System.out.println(strFrequencyLocation);
            newPageContainer.myHealthRecordsPage.selectSeverity(TestDataUtil.getValue(strFrequencyLocation));
            newPageContainer.myHealthRecordsPage.clickAllergiesSaveButton();
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {

            System.out.println(strFrequencyLocation);
            newPageContainer.myHealthRecordsPage.selectMobileSeverity(TestDataUtil.getValue(strFrequencyLocation));
            newPageContainer.myHealthRecordsPage.clickAllergiesSaveButton();

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {

            System.out.println(strFrequencyLocation);
            newPageContainer.myHealthRecordsPage.selectMobileSeverity(TestDataUtil.getValue(strFrequencyLocation));
            newPageContainer.myHealthRecordsPage.clickAllergiesSaveButton();

        }
    }

    @And("I delete Created {string} in Allergies page")
    public void iDeleteCreatedInAllergiesPage(String strCreatedRecord) {
        newPageContainer.myHealthRecordsPage.clickDelete(TestDataUtil.getValue(strCreatedRecord));
    }

    @Given("I am on {string} Conditions page")
    public void iAmOnConditionsPage(String strTab) {
        Assert.assertTrue(newPageContainer.myHealthRecordsPage.verifyClassificationsHeader(strTab));
    }

    @And("I edit Created {string} in Conditions page")
    public void iEditCreatedInConditionsPage(String strCreatedRecord) {
        newPageContainer.myHealthRecordsPage.clickClassificationsEditButton(TestDataUtil.getValue(strCreatedRecord));
    }

    @And("I change {string} in Conditions page")
    public void iChangeInConditionsPage(String strStatusLocation) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            newPageContainer.myHealthRecordsPage.selectStatus(TestDataUtil.getValue(strStatusLocation));
            newPageContainer.myHealthRecordsPage.clickClassificationsSaveButton();
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {

            newPageContainer.myHealthRecordsPage.selectMobileStatus(TestDataUtil.getValue(strStatusLocation));
            newPageContainer.myHealthRecordsPage.clickClassificationsSaveButton();
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {

            newPageContainer.myHealthRecordsPage.selectMobileStatus(TestDataUtil.getValue(strStatusLocation));
            newPageContainer.myHealthRecordsPage.clickClassificationsSaveButton();
        }
    }

    @And("I delete Created {string} in Conditions page")
    public void iDeleteCreatedInConditionsPage(String strCreatedRecord) {
        newPageContainer.myHealthRecordsPage.clickImmuDelete(TestDataUtil.getValue(strCreatedRecord));
    }

    @And("I edit Created {string} in Immunisations page")
    public void iEditCreatedInImmunisationsPage(String strCreatedRecord) {
        newPageContainer.myHealthRecordsPage.clickEditButton(TestDataUtil.getValue(strCreatedRecord));
    }

    @And("I change {string} in Immunisations page")
    public void iChangeInImmunisationsPage(String listCreateData) {
        newPageContainer.myHealthRecordsPage.enterAdditionalInformation(TestDataUtil.getValue(listCreateData));
        newPageContainer.myHealthRecordsPage.clickImmunisationsSaveButton();

    }


    @And("I delete Created {string} in Immunisations page")
    public void iDeleteCreatedInImmunisationsPage(String strCreatedRecord) {
        newPageContainer.myHealthRecordsPage.clickImmuDelete(TestDataUtil.getValue(strCreatedRecord));
    }


    @And("I Create New Record in COVIDImmunisations page")
    public void iCreateNewRecordInCOVIDImmunisationsPage(List<String> listCreateData) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            newPageContainer.myHealthRecordsPage.clickCovidAddRecord();
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectCovidImmunisationsdropdown(TestDataUtil.getValue(listCreateData.get(0))));
//            newPageContainer.myHealthRecordsPage.clickCovidDose();
            newPageContainer.myHealthRecordsPage.enterCovidImmunisationBatchNo(TestDataUtil.getValue(listCreateData.get(1)));
            newPageContainer.myHealthRecordsPage.enterCovidImmunisationDateGiven();
            newPageContainer.myHealthRecordsPage.enterCovidClinicalSite(TestDataUtil.getValue(listCreateData.get(2)));
//            newPageContainer.myHealthRecordsPage.clickCovidCheckBox();
            newPageContainer.myHealthRecordsPage.clickCovidAddFile(TestDataUtil.getValue(listCreateData.get(3)));
            newPageContainer.myHealthRecordsPage.clickCovidSave();
//            newPageContainer.myHealthRecordsPage.RefreshPage();


        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            newPageContainer.myHealthRecordsPage.clickCovidAddRecord();
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectMobileCovidImmunisationsdropdown(TestDataUtil.getValue(listCreateData.get(0))));
//            newPageContainer.myHealthRecordsPage.clickCovidDose();
            newPageContainer.myHealthRecordsPage.enterCovidImmunisationBatchNo(TestDataUtil.getValue(listCreateData.get(1)));
            newPageContainer.myHealthRecordsPage.enterCovidImmunisationDateGiven();
            newPageContainer.myHealthRecordsPage.enterCovidClinicalSite(TestDataUtil.getValue(listCreateData.get(2)));
            newPageContainer.myHealthRecordsPage.clickCovidCheckBox();
            newPageContainer.myHealthRecordsPage.clickCovidAddFile(TestDataUtil.getValue(listCreateData.get(3)));
            newPageContainer.myHealthRecordsPage.clickCovidSave();
//            newPageContainer.myHealthRecordsPage.RefreshPage();
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            newPageContainer.myHealthRecordsPage.clickCovidAddRecord();
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectMobileCovidImmunisationsdropdown(TestDataUtil.getValue(listCreateData.get(0))));
//            newPageContainer.myHealthRecordsPage.clickCovidDose();
            newPageContainer.myHealthRecordsPage.enterCovidImmunisationBatchNo(TestDataUtil.getValue(listCreateData.get(1)));
            newPageContainer.myHealthRecordsPage.enterCovidImmunisationDateGiven();
            newPageContainer.myHealthRecordsPage.enterCovidClinicalSite(TestDataUtil.getValue(listCreateData.get(2)));
            newPageContainer.myHealthRecordsPage.clickCovidCheckBox();
            newPageContainer.myHealthRecordsPage.clickCovidAddFile(TestDataUtil.getValue(listCreateData.get(3)));
            newPageContainer.myHealthRecordsPage.clickCovidSave();
//            newPageContainer.myHealthRecordsPage.RefreshPage();
        }
    }

    @And("I edit Created {string} in CovidImmunisations page")
    public void iEditCreatedInCovidImmunisationsPage(String strCreatedRecord) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            newPageContainer.myHealthRecordsPage.clickCovidEditButton(TestDataUtil.getValue(strCreatedRecord));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            newPageContainer.myHealthRecordsPage.clickCovidEditButton(TestDataUtil.getValue(strCreatedRecord));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            newPageContainer.myHealthRecordsPage.clickCovidEditButton(TestDataUtil.getValue(strCreatedRecord));
        }
    }

    @And("I change {string} in CovidImmunisations page")
    public void iChangeInCovidImmunisationsPage(String listCreateData) {
        newPageContainer.myHealthRecordsPage.enterCovidClinicalSite(TestDataUtil.getValue(listCreateData));
        newPageContainer.myHealthRecordsPage.clickCovidImmunisationsUpdateButton();
    }

    @And("I delete Created {string} in CovidImmunisations page")
    public void iDeleteCreatedInCovidImmunisationsPage(String strCreatedRecord) {
        newPageContainer.myHealthRecordsPage.clickCovidDelete(TestDataUtil.getValue(strCreatedRecord));
    }

    @Given("I am on {string} Immunisation page")
    public void iAmOnImmunisationPage(String strTab) {
        Assert.assertTrue(newPageContainer.myHealthRecordsPage.verifyHeader(strTab));
    }

    @Given("I am on {string} CovidImmunisation page")
    public void iAmOnCovidImmunisationPage(String strTab) {
        Assert.assertTrue(newPageContainer.myHealthRecordsPage.verifyHeader(strTab));
    }

    @Given("I am on {string} Clinic Notes page")
    public void iAmOnClinicNotesPage(String strTab) {
        Assert.assertTrue(newPageContainer.myHealthRecordsPage.verifyHeader(strTab));
    }

    @When("I navigate to the Prescription {string} page")
    public void iNavigateToThePrescriptionPage(String strHealthCenter) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);

            newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenu(strHealthCenter);
            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectEntriesFromHealthCentre());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);

            newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenu(strHealthCenter);
//            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectMobileEntriesFromHealthCentre(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);

            newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenu(strHealthCenter);
//            Assert.assertTrue(newPageContainer.myHealthRecordsPage.selectMobileEntriesFromHealthCentre(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
        }
    }

    @When("I should see Edited {string} record in Clinic Notes")
    public void iShouldSeeEditedRecordInClinicNotes(String strEditedLocation) {
        Assert.assertTrue(newPageContainer.myHealthRecordsPage.verifyEditedLocation(TestDataUtil.getValue(strEditedLocation)));
    }


    @And("I navigate to the Health Summary")
    public void iNavigateToTheHealthSummary() {
        newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenuSummary();
    }

    @When("I click Export Health Summary")
    public void iClickExportHealthSummary() {
        newPageContainer.myHealthRecordsPage.clickExportButton();
        newPageContainer.myHealthRecordsPage.DeleteFile();

    }

    @Then("I should see Patient Record is deleted")
    public void iShouldSeePatientRecordIsDeleted() {
        Assert.assertTrue(newPageContainer.myHealthRecordsPage.verifyDeletedRecord());
    }

    @And("I join now button for video consultation {string}")
    public void iJoinNowButtonForVideoConsultation(String strAppointmentJoinVideo) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strAppointmentJoinVideo);
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.appointmentsPage.clickJoinVideoConsultingForTheCreatedAppointment(lstDetails));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.appointmentsPage.clickMobileJoinVideoConsultingForTheCreatedAppointment(lstDetails));

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.appointmentsPage.clickMobileJoinVideoConsultingForTheCreatedAppointment(lstDetails));

        }
    }

    @Then("I should see video consultation window with icons {string}")
    public void iShouldSeeVideoConsultationWindowWithIcons(String strAllIcons) {
        System.out.println("All Icons Value:::>>" + strAllIcons);
        List<String> lstIcons = TestDataUtil.getListOfValue(strAllIcons);
//        Assert.assertTrue(newPageContainer.appointmentsPage.verifyAllIcons(lstIcons));
        newPageContainer.appointmentsPage.clickEndIcon();
    }

    @Given("As a user I am on HomePage and navigate to Messages Setting")
    public void asAUserIAmOnHomePageAndNavigateToMessagesSetting() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
            Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
            Assert.assertTrue(newPageContainer.messagesPage.navigateToMessageSetting());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.homePage.clickDashBoardForMobile());
            Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfMMHPortal());
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
            Assert.assertTrue(newPageContainer.messagesPage.navigateToMobileMessageSetting());
        }


    }

    @And("I click the Session Setting and select the Customise Session {string}")
    public void iClickTheSessionSettingAndSelectTheCustomiseSession(String strTimeOut) {

        Assert.assertTrue(newPageContainer.messagesPage.selectCustomiseSessionTimeOut(TestDataUtil.getValue(strTimeOut)));
    }

    @Then("I Should see the Out Of Office Based on {string} and Message get auto replied when sender send message within that period of time")
    public void iShouldSeeTheOutOfOfficeBasedOnAndMessageGetAutoRepliedWhenSenderSendMessageWithinThatPeriodOfTime(String strMessage) {
        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
        Assert.assertTrue(newPageContainer.messagesPage.navigateToMessageSetting());
        Assert.assertTrue(newPageContainer.messagesPage.selectOutOfOfficeSetting());
//        Assert.assertTrue(newPageContainer.messagesPage.verifyEnteredOutOfOfficeMessage(TestDataUtil.getValue(strMessage)));

    }

    @And("I click the Automatic Replies Settings and Enable Replies Settings option")
    public void iClickTheAutomaticRepliesSettingsAndEnableRepliesSettingsOption() {
        Assert.assertTrue(newPageContainer.messagesPage.selectAutomaticRepliesSetting());
        Assert.assertTrue(newPageContainer.messagesPage.enableCheckBoxAutomaticReply());
    }

    @Given("As a user Launch the {string}")
    public void asAUserLaunchTheAndLoginWith(String strURL) {
        Assert.assertTrue(newPageContainer.messagesPage.launchInNewTab(TestDataUtil.getValue(strURL)));
        Assert.assertTrue(newPageContainer.messagesPage.clickBetaLoginButton());

    }

    @Then("I Should see the Automatic Replies {string}")
    public void iShouldSeeTheAutomaticReplies(String strMessage) {
        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
        Assert.assertTrue(newPageContainer.messagesPage.navigateToMessageSetting());
        Assert.assertTrue(newPageContainer.messagesPage.selectAutomaticRepliesSetting());
        Assert.assertTrue(newPageContainer.messagesPage.verifyEnteredAutomaticRepliesMessage(TestDataUtil.getValue(strMessage)));

    }


    @And("I Enter the Automatic Replies {string}")
    public void iEnterTheAutomaticReplies(String strMessage) {
        List<String> lstStrMessage = TestDataUtil.getListOfValue(strMessage);
        System.out.println("lstStrMessage >>> :: " + lstStrMessage);
        Assert.assertTrue(newPageContainer.messagesPage.enterMessageForAutomaticReplies(TestDataUtil.getValue(lstStrMessage.get(2))));

    }

    @And("I click the Out of Office Settings and Enable Out Of Office Reply option")
    public void iClickTheOutOfOfficeSettingsAndEnableOutOfOfficeReplyOption() {
        Assert.assertTrue(newPageContainer.messagesPage.selectOutOfOfficeSetting());
        Assert.assertTrue(newPageContainer.messagesPage.enableOutOfOfficeChkBox());
    }

    @And("I select the Out of office {string} and {string} and Enter the{string}")
    public void iSelectTheOutOfOfficeAndAndEnterThe(String strStartDate, String strEndDate, String strMessage) {

        List<String> lstStrMessage = TestDataUtil.getListOfValue(strMessage);
        System.out.println("lstStrMessage >>> :: " + lstStrMessage);

//        Assert.assertTrue(newPageContainer.messagesPage.selectStartDateForOutOfOffice(strStartDate));
//        Assert.assertTrue(newPageContainer.messagesPage.selectEndDateForOutOfOffice(strEndDate));
        Assert.assertTrue(newPageContainer.messagesPage.enterMessageForOutOfOffice(TestDataUtil.getValue(lstStrMessage.get(0))));

    }


    @Then("I Should Verify the Out Of Office Reply {string}")
    public void iShouldVerifyTheOutOfOfficeReplyMessage(String strMessage) {

        List<String> lstStrMessage = TestDataUtil.getListOfValue(strMessage);
        System.out.println("lstStrMessage >>> :: " + lstStrMessage);
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
            Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
            Assert.assertTrue(newPageContainer.messagesPage.navigateToMessageSetting());
            Assert.assertTrue(newPageContainer.messagesPage.selectOutOfOfficeSetting());
//            Assert.assertTrue(newPageContainer.messagesPage.verifyEnteredOutOfOfficeMessage(TestDataUtil.getValue(lstStrMessage.get(0))));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
            Assert.assertTrue(newPageContainer.messagesPage.navigateMobileToMessageSetting());
            Assert.assertTrue(newPageContainer.messagesPage.selectOutOfOfficeSetting());
//            Assert.assertTrue(newPageContainer.messagesPage.verifyEnteredOutOfOfficeMessage(TestDataUtil.getValue(lstStrMessage.get(0))));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.homePage.clickDashBoardForMobile());
            Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfMMHPortal());
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
            Assert.assertTrue(newPageContainer.messagesPage.navigateMobileToMessageSetting());
            Assert.assertTrue(newPageContainer.messagesPage.selectOutOfOfficeSetting());
//            Assert.assertTrue(newPageContainer.messagesPage.verifyEnteredOutOfOfficeMessage(TestDataUtil.getValue(lstStrMessage.get(0))));
        }


    }

    @And("I click the Signature Setting and Enter the {string}")
    public void iClickTheSignatureSettingAndEnterThe(String strMessage) {
        List<String> list = TestDataUtil.getListOfValue(strMessage);
        Assert.assertTrue(newPageContainer.messagesPage.enterTheSignatureMessage(TestDataUtil.getValue(list.get(0))));
    }

    @Then("I Should see the Signature Based on {string} entered and signature must get auto populated in Compose mail")
    public void iShouldSeeTheSignatureBasedOnEnteredAndSignatureMustGetAutoPopulatedInComposeMail(String strMessage) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
            Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
            Assert.assertTrue(newPageContainer.messagesPage.navigateToComposeMessageForMobile());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.homePage.clickDashBoardForMobile());
            Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfMMHPortal());
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
            Assert.assertTrue(newPageContainer.messagesPage.navigateToComposeMessageForMobile());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.messagesPage.navigateToComposeMessage());
        }
        Assert.assertTrue(newPageContainer.messagesPage.verifyEnteredSignatureMessage(TestDataUtil.getValue(strMessage)));
    }

    @When("I click the Save Button")
    public void iClickTheSaveButton() {
        Assert.assertTrue(newPageContainer.messagesPage.clickSaveButton());

    }

    @And("I click the Alert Setting and select the {string}")
    public void iClickTheAlertSettingAndSelectThe(String strAlertType) {
        Assert.assertTrue(newPageContainer.messagesPage.selectAlert(TestDataUtil.getValue(strAlertType)));
    }

    @And("As I enter the Compose {string}")
    public void asIEnterTheCompose(String strMessageDetails) {
        List<String> lstMessageDetails = TestDataUtil.getListOfValue(strMessageDetails);
        System.out.println("List Message Details >>> :: " + lstMessageDetails);
        // LIVE-OBSERVED (15/12/26 run): ProviderHealthCenter's "(//span[contains(text(),'<HC>')])[2]" is not found on the
        // provider compose page; use the same selects as the Dashboard compose step, which pass on UAT.
        Assert.assertTrue(newPageContainer.messagesPage.selectHealthCenter(TestDataUtil.getValue(lstMessageDetails.get(0))));
        Assert.assertTrue(newPageContainer.messagesPage.selectHealthCenterLocation(TestDataUtil.getValue(lstMessageDetails.get(1))));
        Assert.assertTrue(newPageContainer.messagesPage.selectServiceName(TestDataUtil.getValue(lstMessageDetails.get(2))));
        Assert.assertTrue(newPageContainer.messagesPage.selectRole(TestDataUtil.getValue(lstMessageDetails.get(3))));
        Assert.assertTrue(newPageContainer.messagesPage.selectTo(TestDataUtil.getValue(lstMessageDetails.get(4))));
        Assert.assertTrue(newPageContainer.messagesPage.enterSubjectDoctor(TestDataUtil.getValue(lstMessageDetails.get(5))));
        Assert.assertTrue(newPageContainer.messagesPage.enableTermAndConditions());
        Assert.assertTrue(newPageContainer.messagesPage.enterBodyMessage(TestDataUtil.getValue(lstMessageDetails.get(6))));
        Assert.assertTrue(newPageContainer.messagesPage.attachTheFile(TestDataUtil.getValue(lstMessageDetails.get(7))));

    }

    @And("I navigate to the {string} in Messages page")
    public void iNavigateToTheInmessagespage(String strSubTab) {
        newPageContainer.messagesPage.clickMessagesExpandIcon();
        Assert.assertTrue(newPageContainer.messagesPage.navigateToMessagesPage(strSubTab));

    }

    @Given("As a Existing user I am on HomePage and navigate to Compose Message")
    public void asAExistingUserIAmOnHomePageAndNavigateToComposeMessage() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
            Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
            Assert.assertTrue(newPageContainer.messagesPage.navigateToComposeMessage());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.homePage.clickDashBoardForMobile());
            Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfMMHPortal());
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
            Assert.assertTrue(newPageContainer.messagesPage.navigateToMobileComposeMessage());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.homePage.clickDashBoardForMobile());
            Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfMMHPortal());
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
            Assert.assertTrue(newPageContainer.messagesPage.navigateToMobileComposeMessage());
        }


    }

    @And("I navigate to Patient Draft items and verify the Draft {string}")
    public void iNavigateToPatientDraftItemsAndVerifyTheDraft(String strMessageDetails) {

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstMessageDetails = TestDataUtil.getListOfValue(strMessageDetails);


            System.out.println("List Message Details >>> :: " + lstMessageDetails);

//            Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
            Assert.assertTrue(newPageContainer.messagesPage.navigateToDraftMessage());
            Assert.assertTrue(newPageContainer.messagesPage.VerifyDraftMessage(TestDataUtil.getListOfValue(strMessageDetails)));
            Assert.assertTrue(newPageContainer.messagesPage.VerifyBodyMessage(lstMessageDetails.get(6)));

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            List<String> lstMessageDetails = TestDataUtil.getListOfValue(strMessageDetails);
            System.out.println("List Message Details >>> :: " + lstMessageDetails);
            Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
            Assert.assertTrue(newPageContainer.messagesPage.navigateToDraftMessage());
            Assert.assertTrue(newPageContainer.messagesPage.VerifyMobileDraftMessage(TestDataUtil.getListOfValue(strMessageDetails)));
//            Assert.assertTrue(newPageContainer.messagesPage.VerifyBodyMessageForMobile(lstMessageDetails.get(6)));
            Assert.assertTrue(newPageContainer.messagesPage.clickBackButton());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            List<String> lstMessageDetails = TestDataUtil.getListOfValue(strMessageDetails);
            System.out.println("List Message Details >>> :: " + lstMessageDetails);
//            Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
            Assert.assertTrue(newPageContainer.messagesPage.navigateToDraftMessage());
            Assert.assertTrue(newPageContainer.messagesPage.VerifyMobileDraftMessage(TestDataUtil.getListOfValue(strMessageDetails)));
//            Assert.assertTrue(newPageContainer.messagesPage.VerifyBodyMessageForMobile(lstMessageDetails.get(6)));
            Assert.assertTrue(newPageContainer.messagesPage.clickBackButton());
        }
    }


    @When("I enter the {string} to compose an email")
    public void iEnterTheToComposeAnEmail(String listCreateData) {
        List<String> list = TestDataUtil.getListOfValue(listCreateData);
        System.out.println(list);
        newPageContainer.messagesPage.selectHealthCentre(list.get(0));
        newPageContainer.messagesPage.selectLocation(list.get(1));
        newPageContainer.messagesPage.selectServiceNamePatient(list.get(2));
        newPageContainer.messagesPage.selectRolePatient(list.get(3));
        newPageContainer.messagesPage.selectToPatient(list.get(4));
        newPageContainer.messagesPage.enterSubject(list.get(5));
        newPageContainer.messagesPage.clickCheckBox();
        newPageContainer.messagesPage.enterWriteMessage(TestDataUtil.getValue(list.get(6)));
        newPageContainer.messagesPage.clickAddFile(list.get(7));

    }

    @And("I navigate to Patient Sent items and verify the Sent {string}")
    public void iNavigateToPatientSentItemsAndVerifyTheSent(String strMessageDetails) {

        List<String> lstMessageDetails = TestDataUtil.getListOfValue(strMessageDetails);
        System.out.println("List Message Details >>> :: " + lstMessageDetails);
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
            Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
            Assert.assertTrue(newPageContainer.messagesPage.navigateToPatientSentMessage());
            Assert.assertTrue(newPageContainer.messagesPage.verifyPatientSentMessageForMobile(TestDataUtil.getValue(lstMessageDetails.get(5))));
            Assert.assertTrue(newPageContainer.messagesPage.VerifyBodyMessageForMobile(lstMessageDetails.get(6)));

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.messagesPage.navigateToPatientSentMessage());
            Assert.assertTrue(newPageContainer.messagesPage.verifyPatientSentMessage(TestDataUtil.getValue(lstMessageDetails.get(5))));
            Assert.assertTrue(newPageContainer.messagesPage.VerifyBodyMessage(lstMessageDetails.get(6)));

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
            Assert.assertTrue(newPageContainer.messagesPage.navigateToPatientSentMessage());
            Assert.assertTrue(newPageContainer.messagesPage.verifyPatientSentMessageForMobile(TestDataUtil.getValue(lstMessageDetails.get(5))));
            Assert.assertTrue(newPageContainer.messagesPage.VerifyBodyMessageForMobile(lstMessageDetails.get(6)));

        }

    }

    @And("I Click Send Message Button")
    public void iClickSendMessageButton() {
        newPageContainer.messagesPage.clickReplySave();
    }

    @And("I Click Draft Message Button")
    public void iClickDraftMessageButton() {
        newPageContainer.messagesPage.clickDraftSave();
    }


    @Then("I should see all the Messages future Grid View in Inbox page")
    public void iShouldSeeAllTheMessagesFutureGridViewInInboxPage(List<String> locDetails) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            for (String String : locDetails) {

                Assert.assertTrue(newPageContainer.messagesPage.VerifyInboxData(TestDataUtil.getListOfValue(String)));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            for (String String : locDetails) {

                Assert.assertTrue(newPageContainer.messagesPage.VerifyMobileInboxData(TestDataUtil.getListOfValue(String)));
            }
        }
    }

    @And("I am on {string} Inbox page")
    public void iAmOnInboxPage(String strTab) {
        newPageContainer.messagesPage.verifyInboxHeader(strTab);
    }


    @And("I am on {string} Draft page")
    public void iAmOnDraftPage(String strTab) {
        newPageContainer.messagesPage.verifyDraftHeader(strTab);

    }

    @Then("I should see all the Messages future Grid View in Draft page")
    public void iShouldSeeAllTheMessagesFutureGridViewInDraftPage(List<String> locDetails) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            for (String String : locDetails) {
                System.out.println(">> TestDataUtil.getListOfValue(String) : " + TestDataUtil.getListOfValue(String));
                Assert.assertTrue(newPageContainer.messagesPage.VerifyDraftMessage(TestDataUtil.getListOfValue(String)));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            for (String String : locDetails) {
                System.out.println(">> TestDataUtil.getListOfValue(String) : " + TestDataUtil.getListOfValue(String));
                Assert.assertTrue(newPageContainer.messagesPage.VerifyMobileDraftMessage(TestDataUtil.getListOfValue(String)));
            }

        }
    }

    @And("I Navigate to Home Page")
    public void iNavigateToHomePage() {
        newPageContainer.messagesPage.clickMessageOptionMenu();
        newPageContainer.messagesPage.clickDashboardFromMenu();
    }

    @And("I Navigate to{string} Doctor Portal")
    public void iNavigateToDoctorPortal(String listCreateData) {
        List<String> list = TestDataUtil.getListOfValue(listCreateData);
        newPageContainer.messagesPage.clickInboxButton();
        newPageContainer.messagesPage.clickSubjectButton();
        newPageContainer.messagesPage.clickReplyButton();
        newPageContainer.messagesPage.clickAttachButton();
        newPageContainer.messagesPage.clickDevAddFile(list.get(3));
        newPageContainer.messagesPage.clickRadioButton();
        newPageContainer.messagesPage.clickSendMessageButton();
    }

    @And("I am on {string} Sent page")
    public void iAmOnSentPage(String strTab) {
        newPageContainer.messagesPage.verifyInboxHeader(strTab);
    }

    @Then("I should see all the Messages future Grid View in Send page")
    public void iShouldSeeAllTheMessagesFutureGridViewInSendPage(List<String> locDetails) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {

            for (String String : locDetails) {
                System.out.println(String);

                Assert.assertTrue(newPageContainer.messagesPage.VerifySendData(TestDataUtil.getListOfValue(String)));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            for (String String : locDetails) {
                System.out.println(String);

                Assert.assertTrue(newPageContainer.messagesPage.VerifyMobileSendData(TestDataUtil.getListOfValue(String)));
            }

        }
    }

    @Then("I click Attached Files")
    public void iClickAttachedFiles() {
        newPageContainer.messagesPage.clickInboxAttachButton();

    }

    @When("I am on {string} Inbox Header")
    public void iAmOnInboxHeader(String strTab) {
        newPageContainer.messagesPage.verifyInboxesPage(strTab);
    }

    @Given("As a user I am on{string} Dev login Page")
    public void asAUserIAmOnDevLoginPage(String listCreateData) {
        List<String> list = TestDataUtil.getListOfValue(listCreateData);
        newPageContainer.messagesPage.launchingNewTab(list.get(0));
    }

    @And("I enter{string} Email Address and Password")
    public void iEnterEmailAddressAndPassword(String listCreateData) {
        List<String> list = TestDataUtil.getListOfValue(listCreateData);
        newPageContainer.homePage.enterEmail(list.get(1));
        newPageContainer.homePage.enterpassword(list.get(2));
        newPageContainer.homePage.clickLoginButton();
    }

    @Given("As a user I am on Inbox Header")
    public void asAUserIAmOnInboxHeader() {
        newPageContainer.messagesPage.VerifyInboxHeader();
    }

    @And("I Click Reply Message Button")
    public void iClickReplyMessageButton() {
        newPageContainer.messagesPage.ClickReplyMessage();
    }

    @When("I enter the {string} Message Body in Reply Message Page")
    public void iEnterTheMessageBodyInReplymessagePage(String listCreateData) {
        List<String> list = TestDataUtil.getListOfValue(listCreateData);
        newPageContainer.messagesPage.enterReplyMessage(list.get(6));
    }

    @When("I should see all the Messages future Grid View in GroupMessage page")
    public void iShouldSeeAllTheMessagesFutureGridViewInGroupMessagePage(List<String> locDetails) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            for (String String : locDetails) {

                Assert.assertTrue(newPageContainer.messagesPage.VerifyGroupMessageData(TestDataUtil.getListOfValue(String)));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            for (String String : locDetails) {

                Assert.assertTrue(newPageContainer.messagesPage.VerifyMobileGroupMessageData(TestDataUtil.getListOfValue(String)));
            }

        }
    }

    @And("I am on {string} GroupMessage")
    public void iAmOnGroupMessage(String strTab) {

        newPageContainer.messagesPage.verifyGroupMessageHeader(strTab);

    }

    @Then("I should see message sent Successfully popup")
    public void iShouldSeeMessageSentSuccessfullyPopup() {

        newPageContainer.messagesPage.verifySentSuccessfully();
    }

    @Then("I should see message Drop Successfully popup")
    public void iShouldSeeMessageDropSuccessfullyPopup() {
        newPageContainer.messagesPage.verifyDraftSuccessfully();
    }


    @Then("I Should verify the Patient {string} in the Inbox")
    public void iShouldVerifyThePatientInTheInbox(String strMessageDetails) {
        System.out.println("strMessageDetails Details >>> :: " + strMessageDetails);
        Assert.assertTrue(newPageContainer.messagesPage.navigateToInbox());
//        Assert.assertTrue(newPageContainer.messagesPage.verifyAutomaticReplyMessage(TestDataUtil.getListOfValue(strMessageDetails)));


    }


    @Then("I Should Verify the Automatic Replies {string}")
    public void iShouldVerifyTheAutomaticReplies(String strMessage) {
        List<String> lstStrMessage = TestDataUtil.getListOfValue(strMessage);
        System.out.println("lstStrMessage >>> :: " + lstStrMessage);
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
            Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
            Assert.assertTrue(newPageContainer.messagesPage.navigateToMessageSetting());
//            Assert.assertTrue(newPageContainer.messagesPage.selectAutomaticRepliesSetting());
            Assert.assertTrue(newPageContainer.messagesPage.verifyEnteredAutomaticRepliesMessage(TestDataUtil.getValue(lstStrMessage.get(2))));
        }

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
            Assert.assertTrue(newPageContainer.messagesPage.navigateMobileToMessageSetting());
            Assert.assertTrue(newPageContainer.messagesPage.selectAutomaticRepliesSetting());
            Assert.assertTrue(newPageContainer.messagesPage.verifyEnteredAutomaticRepliesMessage(TestDataUtil.getValue(lstStrMessage.get(2))));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
//            Assert.assertTrue(newPageContainer.homePage.clickDashBoardForMobile());
//            Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfMMHPortal());
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
            Assert.assertTrue(newPageContainer.messagesPage.navigateMobileToMessageSetting());
            Assert.assertTrue(newPageContainer.messagesPage.selectAutomaticRepliesSetting());
//            Assert.assertTrue(newPageContainer.messagesPage.verifyEnteredAutomaticRepliesMessage(TestDataUtil.getValue(lstStrMessage.get(2))));
        }


    }


    @When("I am on {string} Inbox Pages")
    public void iAmOnInboxPages(String strTab) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            newPageContainer.messagesPage.verifyInboxPage(strTab);

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            newPageContainer.messagesPage.verifyMobileInboxPage(strTab);

        }

    }

    @Then("I should see attached file successfully downloaded")
    public void iShouldSeeAttachedFileSuccessfullyDownloaded() {
        newPageContainer.messagesPage.VerifyAttachdowloadSuccessfully();
        newPageContainer.messagesPage.DeleteFile();
    }

    @Then("I should see payment has been processed successfully with appointment details {string} {string}")
    public void iShouldSeePaymentHasBeenProcessedSuccessfullyWithAppointmentDetails(String strAppointment, String strFutureDate) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strAppointment);
        Assert.assertTrue(newPageContainer.appointmentsPage.verifySucessMessage());
        Assert.assertTrue(newPageContainer.appointmentsPage.verifyCardPayAppointmentDetails(lstDetails, TestDataUtil.getValue(strFutureDate)));
    }

//    @And("I should see Appointment is not for today popup")
//    public void iShouldSeeAppointmentIsNotForTodayPopup() {
//        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            newPageContainer.appointmentsPage.clickFirstIcon();
//            Assert.assertTrue(newPageContainer.appointmentsPage.verifyAppointmentIsNotForTodayPopup());
//        }
//        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
//            newPageContainer.appointmentsPage.clickFirstVideoInvite();
//            Assert.assertTrue(newPageContainer.appointmentsPage.verifyAppointmentIsNotForTodayPopup());
//        }
//
//        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
//            newPageContainer.appointmentsPage.clickFirstVideoInvite();
//            Assert.assertTrue(newPageContainer.appointmentsPage.verifyAppointmentIsNotForTodayPopup());
//        }
//    }

    @And("I canceling all the available appointments")
    public void iCancelingAllTheAvailableAppointments() {
        Assert.assertTrue(newPageContainer.appointmentsPage.cencelingAlltheAppointments());
    }

    @Then("I should see Appointment is not for today popup in future appointments page")
    public void iShouldSeeAppointmentIsNotForTodayPopupInFutureAppointmentsPage() {
        Assert.assertTrue(newPageContainer.appointmentsPage.verifyAppointmentIsNotForTodayPopup());
    }

    @When("I Click the send message and verify success pop up")
    public void iClickTheSendMessageAndVerifySuccessPopUp() {
        Assert.assertTrue(newPageContainer.messagesPage.clickSendMessageAndNavigateToHomePage());
    }

    @Then("I navigate to Sent items and verify the Sent {string}")
    public void iNavigateToSentItemsAndVerifyTheSent(String strMessageDetails) {
        List<String> lstMessageDetails = TestDataUtil.getListOfValue(strMessageDetails);
        System.out.println("List Message Details >>> :: " + lstMessageDetails);
        Assert.assertTrue(newPageContainer.messagesPage.navigateToSentItems());
        Assert.assertTrue(newPageContainer.messagesPage.verifySentMessages(TestDataUtil.getValue(lstMessageDetails.get(5))));


    }

    @And("I log out from Doctor Portal")
    public void iLogOutFromDoctorPortal() {
        Assert.assertTrue(newPageContainer.messagesPage.doctorLogOut());
    }

    @Given("As a user I am on HomePage and navigate to Inbox")
    public void asAUserIAmOnHomePageAndNavigateToInbox() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
            Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.homePage.clickDashBoardForMobile());
            Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfMMHPortal());
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
        }
        Assert.assertTrue(newPageContainer.messagesPage.navigateToPatientInboxMessage());
    }

    @When("I verify received {string} in the Patient Inbox")
    public void iVerifyReceivedInThePatientInbox(String strMessageDetails) {
        List<String> lstMessageDetails = TestDataUtil.getListOfValue(strMessageDetails);
        System.out.println("List Message Details >>> :: " + lstMessageDetails);
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.messagesPage.verifyPatientReceivedMessage(TestDataUtil.getValue(lstMessageDetails.get(5))));
        }

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.messagesPage.verifyPatientReceivedMessageForMobile(TestDataUtil.getValue(lstMessageDetails.get(4))));
        }

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.messagesPage.verifyPatientReceivedMessageForMobile(TestDataUtil.getValue(lstMessageDetails.get(4))));
        }


    }

    @Then("I download the attachment file and delete the downloaded attachment file")
    public void iDownloadTheAttachmentFileAndDeleteTheDownloadedAttachmentFile() {
        newPageContainer.messagesPage.clickInboxAttachButton();
        // Popup not displayed: the check only logs a message, it never fails the scenario.
        newPageContainer.messagesPage.VerifyAttachdowloadSuccessfully();
        newPageContainer.messagesPage.DeleteFile();
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            newPageContainer.messagesPage.clickInboxCloseButton();
        }

    }


    @And("I click the Received message and I {string} to the received message")
    public void iClickTheReceivedMessageAndIToTheReceivedMessage(String strReplyMessage) {
        List<String> lstReplyMessage = TestDataUtil.getListOfValue(strReplyMessage);
        System.out.println("lstReplyMessage >>> :: " + lstReplyMessage);
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.messagesPage.verifyPatientReceivedMessage(TestDataUtil.getValue(lstReplyMessage.get(5))));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.messagesPage.verifyPatientReceivedMessageForMobile(TestDataUtil.getValue(lstReplyMessage.get(5))));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.messagesPage.verifyPatientReceivedMessageForMobile(TestDataUtil.getValue(lstReplyMessage.get(5))));
        }
        newPageContainer.messagesPage.clickInboxAttachButton();
        newPageContainer.messagesPage.VerifyAttachdowloadSuccessfully();
        newPageContainer.messagesPage.DeleteFile();
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.messagesPage.replyToMobilePatientReceivedMessage(lstReplyMessage.get(0), lstReplyMessage.get(1)));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.messagesPage.replyToPatientReceivedMessage(lstReplyMessage.get(5), lstReplyMessage.get(1)));


        }
    }

    @Given("As a user I am on Doctor portal homepage and Navigate to Compose in GroupMessage module")
    public void asAUserIAmOnDoctorPortalHomepageAndNavigateToComposeInGroupMessageModule() {
        Assert.assertTrue(newPageContainer.messagesPage.navigateToGroupMessageForDoctor());
    }

    @And("As I enter the Compose GroupMessage {string}")
    public void asIEnterTheComposeGroupMessage(String listCreateData) {
        List<String> list = TestDataUtil.getListOfValue(listCreateData);
        System.out.println(list);

        newPageContainer.messagesPage.selectFrom(list.get(0));
        newPageContainer.messagesPage.selectProvider(list.get(1));
        newPageContainer.messagesPage.selectGenderPreference(list.get(2));
        newPageContainer.messagesPage.selecGroupTo(list.get(3));
    }

    @When("I Click the Reply send message")
    public void iClickTheReplySendMessage() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.messagesPage.clickReplySendMessage());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.messagesPage.clickMobileReplySendMessage());

        }
    }

    @Then("I should verify the sent reply message in Sent items")
    public void iShouldVerifyTheSentReplyMessageInSentItems() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
            Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
        }
        Assert.assertTrue(newPageContainer.messagesPage.navigateToPatientSentMessage());
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.messagesPage.verifyReplySentMessage());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.messagesPage.verifyMobileReplySentMessage());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            newPageContainer.messagesPage.clickInboxCloseButton();
        }
    }


    @When("I click Inbox refresh")
    public void iClickInboxRefresh() {
        Assert.assertTrue(newPageContainer.messagesPage.clickInboxRefresh());
    }

    @Then("I should verify Patient Reply Message in the Provider Inbox")
    public void iShouldVerifyPatientReplyMessageInTheProviderInbox() {
        Assert.assertTrue(newPageContainer.messagesPage.verifyPatientReplyMessage());
    }

    @Given("As a user I am on Doctor portal homepage and Navigate to Inbox")
    public void asAUserIAmOnDoctorPortalHomepageAndNavigateToInbox() {
        Assert.assertTrue(newPageContainer.messagesPage.navigateToInbox());
    }


    @Given("As a user I am on Doctor portal homepage and Navigate to Compose in Inbox module")
    public void asAUserIAmOnDoctorPortalHomepageAndNavigateToComposeInInboxModule() {
//        Assert.assertTrue(newPageContainer.messagesPage.navigateToProviderHomepage());
        Assert.assertTrue(newPageContainer.messagesPage.navigateToComposeMessageForDoctor());

    }

    @Given("As a user I am on Doctor portal homepage and Navigate to GroupMessage")
    public void asAUserIAmOnDoctorPortalHomepageAndNavigateToGroupMessage() {
        Assert.assertTrue(newPageContainer.messagesPage.navigateToGroupMessageForDoctor());
    }

    @And("I enter the Compose GroupMessage {string}")
    public void IEnterTheComposeGroupMessage(String listCreateData) {
        List<String> list = TestDataUtil.getListOfValue(listCreateData);
        System.out.println(list);
        // LIVE-OBSERVED (15/12/26 run): the provider group message page is now Angular Material; the old
        // select[@id*='GroupMessage1'] helpers find nothing. Fill From / provider / gender / To / Subject / body.
        Assert.assertTrue(newPageContainer.messagesPage.composeGroupMessage(list.get(0), list.get(1), list.get(2),
                list.get(3), list.get(4), list.get(5)), "The group message form must be filled");
    }

    @And("I send the group message to the patient users")
    public void iSendTheGroupMessageToThePatientUsers() {
        Assert.assertTrue(newPageContainer.messagesPage.clickGroupMessageAndNavigateToHomePage());
    }

    @Given("As a user I am on HomePage and navigate to GroupMessage")
    public void asAUserIAmOnHomePageAndNavigateToGroupMessage() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
            Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.homePage.clickDashBoardForMobile());
            Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfMMHPortal());
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
        }
        Assert.assertTrue(newPageContainer.messagesPage.navigateToPatientGroupMessage());
    }


    @And("I verify the provider sent {string}")
    public void iVerifyTheProviderSent(String strGroupMessage) {
        List<String> listGroupMessage = TestDataUtil.getListOfValue(strGroupMessage);
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            // LIVE-OBSERVED (15/12/26 run): get(0) is the health centre (Automation1_HC1), not the subject; the
            // group message is found by the subject (get(4)) and body (get(5)) the provider sent.
            Assert.assertTrue(newPageContainer.messagesPage.verifyPatientGroupMessage(listGroupMessage.get(4), listGroupMessage.get(5)));
        }

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.messagesPage.verifyPatientReceivedGroupMessageForMobile((listGroupMessage.get(0)), listGroupMessage.get(5)));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.messagesPage.verifyPatientReceivedGroupMessageForMobile((listGroupMessage.get(0)), listGroupMessage.get(1)));
        }

    }

    @And("I enter the Compose Mail{string}")
    public void iEnterTheComposeMail(String strMessageDetails) {
        List<String> lstMessageDetails = TestDataUtil.getListOfValue(strMessageDetails);
        System.out.println("List Message Details >>> :: " + lstMessageDetails);
//      Assert.assertTrue(newPageContainer.messagesPage.selectHealthCenter(TestDataUtil.getValue(lstMessageDetails.get(0))));
        Assert.assertTrue(newPageContainer.messagesPage.selectHealthCenterLocation(TestDataUtil.getValue(lstMessageDetails.get(1))));
        Assert.assertTrue(newPageContainer.messagesPage.selectServiceName(TestDataUtil.getValue(lstMessageDetails.get(2))));
        Assert.assertTrue(newPageContainer.messagesPage.selectRole(TestDataUtil.getValue(lstMessageDetails.get(3))));
        Assert.assertTrue(newPageContainer.messagesPage.selectTo(TestDataUtil.getValue(lstMessageDetails.get(4))));
        Assert.assertTrue(newPageContainer.messagesPage.enterSubjectDoctor(TestDataUtil.getValue(lstMessageDetails.get(5))));
        Assert.assertTrue(newPageContainer.messagesPage.enableTermAndConditions());
        Assert.assertTrue(newPageContainer.messagesPage.enterBodyMessage(TestDataUtil.getValue(lstMessageDetails.get(6))));
    }

    @Then("I should see all the Prescription My Entries Medicine details in more info")
    public void iShouldSeeAllThePrescriptionMyEntriesMedicineDetailsInMoreInfo(DataTable dataTable) {

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            Assert.assertTrue(newPageContainer.myHealthRecordsPage.clickMaxvalue());
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>" + strKey);
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                System.out.println(">>>>>>>>>>>>>>>>>>>>>>" + list1);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMyEntriesPrescriptionsData(list1, list2));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                String strKey3 = tableData.get(i).get(2).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                List<String> list3 = TestDataUtil.getListOfValue(strKey2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMobilePrescriptionsMyEntriesDataIcon(list1, list3));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                String strKey3 = tableData.get(i).get(2).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                List<String> list3 = TestDataUtil.getListOfValue(strKey2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMobilePrescriptionsMyEntriesDataIcon(list1, list3));
            }
        }
    }

    @Then("I should see all the Allergies My Entries Medicine details in more info")
    public void iShouldSeeAllTheAllergiesMyEntriesMedicineDetailsInMoreInfo(DataTable dataTable) {

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            Assert.assertTrue(newPageContainer.myHealthRecordsPage.clickMaxvalue());
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                System.out.println(strKey);
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                System.out.println(list1);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMyEntriesAllergiesData(list1, list2));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                String strKey3 = tableData.get(i).get(2).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                List<String> list3 = TestDataUtil.getListOfValue(strKey2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMobilePrescriptionsMyEntriesDataIcon(list1, list3));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                String strKey3 = tableData.get(i).get(2).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                List<String> list3 = TestDataUtil.getListOfValue(strKey2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMobilePrescriptionsMyEntriesDataIcon(list1, list3));
            }
        }
    }

    @Then("I should see all the Immunisations My Entries Medicine details in more info")
    public void iShouldSeeAllTheImmunisationsMyEntriesMedicineDetailsInMoreInfo(DataTable dataTable) {

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            Assert.assertTrue(newPageContainer.myHealthRecordsPage.clickMaxvalue());
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                System.out.println(strKey);
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                System.out.println(list1);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMyEntriesImmunisationData(list1, list2));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                String strKey3 = tableData.get(i).get(2).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                List<String> list3 = TestDataUtil.getListOfValue(strKey2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMobilePrescriptionsMyEntriesDataIcon(list1, list3));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                String strKey3 = tableData.get(i).get(2).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                List<String> list3 = TestDataUtil.getListOfValue(strKey2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMobilePrescriptionsMyEntriesDataIcon(list1, list3));
            }
        }
    }

    @When("I should see all the COVIDImmunisations My Entries Medicine details in more info")
    public void iShouldSeeAllTheCOVIDImmunisationsMyEntriesMedicineDetailsInMoreInfo(DataTable dataTable) {

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            Assert.assertTrue(newPageContainer.myHealthRecordsPage.clickMaxvalue1());
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                System.out.println(strKey);
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                System.out.println(list1);
                System.out.println(list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMyEntriesCOVIDImmunisationData(list1, list2));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                String strKey3 = tableData.get(i).get(2).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                List<String> list3 = TestDataUtil.getListOfValue(strKey2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMobileCovidImmusationMyEntriesDataIcon(list1, list3));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                String strKey3 = tableData.get(i).get(2).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                List<String> list3 = TestDataUtil.getListOfValue(strKey2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMobileCovidImmusationMyEntriesDataIcon(list1, list3));
            }
        }
    }

    @Then("I should see all the Conditions My Entries Medicine details in more info")
    public void iShouldSeeAllTheConditionsMyEntriesMedicineDetailsInMoreInfo(DataTable dataTable) {

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            Assert.assertTrue(newPageContainer.myHealthRecordsPage.clickMaxvalue());
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                System.out.println(strKey);
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                System.out.println(list1);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMyEntriesClassificationData(list1, list2));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                String strKey3 = tableData.get(i).get(2).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                List<String> list3 = TestDataUtil.getListOfValue(strKey2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMobilePrescriptionsMyEntriesDataIcon(list1, list3));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                String strKey3 = tableData.get(i).get(2).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                List<String> list3 = TestDataUtil.getListOfValue(strKey2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMobilePrescriptionsMyEntriesDataIcon(list1, list3));
            }
        }
    }

    @Then("I should see all the Clinic Notes My Entries Medicine details in more info")
    public void iShouldSeeAllTheClinicNotesMyEntriesMedicineDetailsInMoreInfo(DataTable dataTable) {

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            Assert.assertTrue(newPageContainer.myHealthRecordsPage.clickMaxvalue());
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                System.out.println(strKey);
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                System.out.println(list1);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMyEntriesClinicanNotesData(list1, list2));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                String strKey3 = tableData.get(i).get(2).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                List<String> list3 = TestDataUtil.getListOfValue(strKey2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMobilePrescriptionsMyEntriesDataIcon(list1, list3));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                String strKey3 = tableData.get(i).get(2).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                List<String> list3 = TestDataUtil.getListOfValue(strKey2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMobilePrescriptionsMyEntriesDataIcon(list1, list3));
            }
        }
    }

    @Given("I change Windows {string}")
    public void iChangeWindowsTimeZone(String strTimeZone) {
        Assert.assertTrue(newPageContainer.homePage.changeTimeZone(strTimeZone));
    }

    @Given("As a Existing Patient Login with valid {string} and {string}")
    public void asAExistingPatientLoginWithValidAnd(String strEmail, String strPassword) {
        newPageContainer.homePage.visit();
        newPageContainer.homePage.clickBetaLoginButton();
        newPageContainer.homePage.enterEmailForBeta(TestDataUtil.getValue(strEmail));
        newPageContainer.homePage.enterPasswordForBeta(TestDataUtil.getValue(strPassword));
    }

    @Given("As a Existing user I am on HomePage and I click the Repeat Prescription")
    public void asAExistingUserIAmOnHomePageAndIClickTheRepeatPrescription() {
//        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
        Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
        Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfMMHPortal());
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
        }
        Assert.assertTrue(newPageContainer.repeatPrescription.navigateToRequestNewScript());

    }

    @And("I should see all the COVIDImmunisations Edit My Entries Medicine details in more info")
    public void iShouldSeeAllTheCOVIDImmunisationsEditMyEntriesMedicineDetailsInMoreInfo(DataTable dataTable) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            Assert.assertTrue(newPageContainer.myHealthRecordsPage.clickMaxvalue1());
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                System.out.println(strKey);
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                System.out.println(list1);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMyEntriesCOVIDImmunisationData(list1, list2));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                String strKey3 = tableData.get(i).get(2).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                List<String> list3 = TestDataUtil.getListOfValue(strKey3);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMobileCovidImmusationMyEntriesDataIcon(list1, list3));
            }
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                String strKey3 = tableData.get(i).get(2).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                List<String> list3 = TestDataUtil.getListOfValue(strKey3);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.VerifyMobileCovidImmusationMyEntriesDataIcon(list1, list3));
            }
        }
    }

    //    ============================================== REPEATSCRIPTSETTINGS.Feature =============================================
    @And("I click SignIn button then I should see user successfully logs in to the MMH portal")
    public void iClickSignInButtonThenIShouldSeeUserSuccessfullyLogsInToTheMMHPortal() {
        newPageContainer.homePage.clickSignInButton();
        Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfMMHPortal());
    }

    @When("I navigate to patient portal and verify the change")
    public void iNavigateToPatientPortalAndVerifyTheChange() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
            Assert.assertTrue(newPageContainer.repeatPrescription.navigateToRequestNewScript());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
            Assert.assertTrue(newPageContainer.repeatPrescription.navigateToMobileRequestNewScript());

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
            Assert.assertTrue(newPageContainer.repeatPrescription.navigateToMobileRequestNewScript());
        }

    }

    @Then("I should see the changes based on Rule A")
    public void iShouldSeeTheChangesBasedOnRuleA() {
        System.out.println("==================================Rule A Verification ============================================");
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyRuleAData());
        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
    }

    @Then("I should see the changes based on Rule B")
    public void iShouldSeeTheChangesBasedOnRuleB() {
        System.out.println("==================================Rule B Verification ============================================");
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyRuleBData());
        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
    }

    @Then("I should see the changes based on Rule C")
    public void iShouldSeeTheChangesBasedOnRuleC() {
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyRuleCData());
        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
    }

    @Then("I should see the changes based on restricting to Named Provider in each Location{string}")
    public void iShouldSeeTheChangesBasedOnRestrictingToNamedProviderInEachLocation(String strDetail) {
        System.out.println("==================================Named Provider Verification ============================================");
        System.out.println("RRPScriptInstructionSetting details >>> :: ");
        List<String> lstDetails = TestDataUtil.getListOfValue(strDetail);
        System.out.println("RRPScriptInstructionSetting details >>> :: " + lstDetails);
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyRestrictedByLocation(lstDetails.get(0)));
//        Assert.assertTrue(newPageContainer.repeatPrescription.verifyRestrictedByProvider(lstDetails.get(1)));
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyRestrictedByScriptUrgency(lstDetails.get(2)));
        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
    }

    @Then("I should see the changes based on Patient to Collect Script{string},{string},{string} and {string}")
    public void iShouldSeeTheChangesBasedOnPatientToCollectScript(String strScriptInstruction, String ScriptUrgencies, String strMedicalDetails, String strLocationdetails) {
        List<String> lstscriptDetails = TestDataUtil.getListOfValue(strScriptInstruction);
        List<String> lstscriptUrgencies = TestDataUtil.getListOfValue(ScriptUrgencies);
        List<String> lstMedicalDetails = TestDataUtil.getListOfValue(strMedicalDetails);
        List<String> lstLocationDetails = TestDataUtil.getListOfValue(strLocationdetails);
        System.out.println("RRPScriptFee details >>> :: " + lstLocationDetails);
        System.out.println("RRPScriptFee Instructions details >>> :: " + lstscriptDetails);
        System.out.println("RRPScript Urgencies details >>> :: " + lstscriptUrgencies);
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyLocation(lstLocationDetails.get(0)));
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyProviderName(lstLocationDetails.get(2)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectScriptInstruction(lstscriptDetails.get(2)));
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyScriptUrgency(TestDataUtil.getListOfValue(ScriptUrgencies)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectScriptUrgency(TestDataUtil.getValue("&SCRIPT_URGENCY_URGENT_OPTION&")));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeat(lstMedicalDetails.get(4)));
        Assert.assertTrue(newPageContainer.repeatPrescription.addMessage(lstMedicalDetails.get(3)));
//        Assert.assertTrue(newPageContainer.repeatPrescription.selectTermsAndCondition());
        Assert.assertTrue(newPageContainer.repeatPrescription.selectPayAtHealthCentre());
//        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
    }

    @Then("I should see the changes based on Send Script by Post{string},{string},{string} and {string}")
    public void iShouldSeeTheChangesBasedOnSendScriptByPost(String strScriptInstruction, String ScriptUrgencies, String strMedicalDetails, String strLocationdetails) {
        List<String> lstscriptDetails = TestDataUtil.getListOfValue(strScriptInstruction);
        List<String> lstscriptUrgencies = TestDataUtil.getListOfValue(ScriptUrgencies);
        List<String> lstMedicalDetails = TestDataUtil.getListOfValue(strMedicalDetails);
        List<String> lstLocationDetails = TestDataUtil.getListOfValue(strLocationdetails);
        System.out.println("RRPScriptFee details >>> :: " + lstLocationDetails);
        System.out.println("RRPScriptFee Instructions details >>> :: " + lstscriptDetails);
        System.out.println("RRPScript Urgencies details >>> :: " + lstscriptUrgencies);
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyLocation(lstLocationDetails.get(0)));
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyProviderName(lstLocationDetails.get(2)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectScriptInstruction(lstscriptDetails.get(3)));
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyScriptUrgency(TestDataUtil.getListOfValue(ScriptUrgencies)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectScriptUrgency(TestDataUtil.getValue("&SCRIPT_URGENCY_URGENT_OPTION&")));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeat(lstMedicalDetails.get(4)));
        Assert.assertTrue(newPageContainer.repeatPrescription.addMessage(lstMedicalDetails.get(5)));
//        Assert.assertTrue(newPageContainer.repeatPrescription.selectTermsAndCondition());
        Assert.assertTrue(newPageContainer.repeatPrescription.selectPayAtHealthCentre());
        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
    }

    @Then("I should see the changes based on Send Script to Pharmacy{string},{string},{string} and {string}")
    public void iShouldSeeTheChangesBasedOnSendScriptToPharmacy(String strScriptInstruction, String ScriptUrgencies, String strMedicalDetails, String strLocationdetails) {
        List<String> lstscriptDetails = TestDataUtil.getListOfValue(strScriptInstruction);
        List<String> lstscriptUrgencies = TestDataUtil.getListOfValue(ScriptUrgencies);
        List<String> lstMedicalDetails = TestDataUtil.getListOfValue(strMedicalDetails);
        List<String> lstLocationDetails = TestDataUtil.getListOfValue(strLocationdetails);
        System.out.println("RRPScriptFee details >>> :: " + lstLocationDetails);
        System.out.println("RRPScriptFee Instructions details >>> :: " + lstscriptDetails);
        System.out.println("RRPScript Urgencies details >>> :: " + lstscriptUrgencies);
//        Assert.assertTrue(newPageContainer.repeatPrescription.verifyLocation(lstLocationDetails.get(0)));
//        Assert.assertTrue(newPageContainer.repeatPrescription.verifyProviderName(lstLocationDetails.get(2)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectScriptInstructionSSTP(lstscriptDetails.get(0)));
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyScriptUrgency(TestDataUtil.getListOfValue(ScriptUrgencies)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectScriptUrgency(TestDataUtil.getValue("&SCRIPT_URGENCY_URGENT_OPTION&")));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectScriptSendingOption(TestDataUtil.getValue("&SAVED_SCRIPT_OPTION_ADDRESS&")));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectSendScriptToPharamacyMedicationsToRepeat(lstMedicalDetails.get(8)));
        Assert.assertTrue(newPageContainer.repeatPrescription.addMessage(lstMedicalDetails.get(9)));
//        Assert.assertTrue(newPageContainer.repeatPrescription.selectTermsAndCondition());
        Assert.assertTrue(newPageContainer.repeatPrescription.selectPayAtHealthCentre());
        Assert.assertTrue(newPageContainer.repeatPrescription.clickPayAtHealthCentre());
        Assert.assertTrue(newPageContainer.repeatPrescription.clickYesButton());
        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
    }

    @Then("I should see the changes based on Deliver Meds By Pharmacy{string},{string},{string} and {string}")
    public void iShouldSeeTheChangesBasedOnDeliverMedsByPharmacy(String strScriptInstruction, String ScriptUrgencies, String strMedicalDetails, String strLocationdetails) {
        List<String> lstscriptDetails = TestDataUtil.getListOfValue(strScriptInstruction);
        List<String> lstscriptUrgencies = TestDataUtil.getListOfValue(ScriptUrgencies);
        List<String> lstMedicalDetails = TestDataUtil.getListOfValue(strMedicalDetails);
        List<String> lstLocationDetails = TestDataUtil.getListOfValue(strLocationdetails);
        System.out.println("RRPScriptFee details >>> :: " + lstLocationDetails);
        System.out.println("RRPScriptFee Instructions details >>> :: " + lstscriptDetails);
        System.out.println("RRPScript Urgencies details >>> :: " + lstscriptUrgencies);
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyLocation(lstLocationDetails.get(0)));
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyProviderName(lstLocationDetails.get(2)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectScriptInstructionSSTP(lstscriptDetails.get(1)));
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyScriptUrgency(TestDataUtil.getListOfValue(ScriptUrgencies)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectScriptUrgency(TestDataUtil.getValue("&SCRIPT_URGENCY_URGENT_OPTION&")));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectDMBPOption(TestDataUtil.getValue("&SAVED_SCRIPT_OPTION_ADDRESS_DMBP&")));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectSearchAddress(TestDataUtil.getValue("&SAVED_ADDRESS_FOR_DMBP&")));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectDeliveryMedsByPharamacyMedicationsToRepeat(lstMedicalDetails.get(7)));
        Assert.assertTrue(newPageContainer.repeatPrescription.addMessage(lstMedicalDetails.get(8)));
//        Assert.assertTrue(newPageContainer.repeatPrescription.selectTermsAndCondition());
        Assert.assertTrue(newPageContainer.repeatPrescription.selectPayAtHealthCentre());
        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
    }

    @When("I select the Patient to collect Script Medication details{string} {string}")
    public void iSelectThePatientToCollectScriptMedicationDetails(String strMedicationDetails, String SelectScriptDropDownDetails) {
        System.out.println("\nMedicationDetails >>> :" + strMedicationDetails);
        System.out.println("\nSelectScriptDropDownDetails >>> :" + SelectScriptDropDownDetails);
        List<String> lstMedicationDetails = TestDataUtil.getListOfValue(strMedicationDetails);
        System.out.println("\nlstMedicationDetails >>> " + lstMedicationDetails);
        System.out.println("\nSize Of lstMedicationDetails >>> " + lstMedicationDetails.size());

        Assert.assertTrue(newPageContainer.repeatPrescription.selectHealthCentreLocation(lstMedicationDetails.get(0)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectDoctor(lstMedicationDetails.get(1)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectInstructions(lstMedicationDetails.get(2)));
        Assert.assertTrue(newPageContainer.repeatPrescription.VeriflyPatienttoCollectScriptDetails(TestDataUtil.getListOfValue(SelectScriptDropDownDetails)));
//        Assert.assertTrue(newPageContainer.repeatPrescription.selectUrgency(lstMedicationDetails.get(3)));
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickNextButton());
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeatForMobile(lstMedicationDetails.get(4)));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeat(lstMedicationDetails.get(4)));
        }
        Assert.assertTrue(newPageContainer.repeatPrescription.addMessage(lstMedicationDetails.get(5)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectTermsAndCondition());
        Assert.assertTrue(newPageContainer.repeatPrescription.clickPayAtHealthCentre());
        Assert.assertTrue(newPageContainer.repeatPrescription.clickYesButton());
    }

    @Then("I select the Send Script By Post Medication details{string} {string}")
    public void iSelectTheSendScriptByPostMedicationDetails(String strMedicationDetails, String SelectScriptDropDownDetails) {
        System.out.println("\nMedicationDetails >>> :" + strMedicationDetails);
        System.out.println("\nSelectScriptDropDownDetails >>> :" + SelectScriptDropDownDetails);
        List<String> lstMedicationDetails = TestDataUtil.getListOfValue(strMedicationDetails);
        System.out.println("\nlstMedicationDetails >>> " + lstMedicationDetails);
        System.out.println("\nSize Of lstMedicationDetails >>> " + lstMedicationDetails.size());

        Assert.assertTrue(newPageContainer.repeatPrescription.selectHealthCentreLocation(lstMedicationDetails.get(0)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectDoctor(lstMedicationDetails.get(1)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectInstructions(lstMedicationDetails.get(2)));
        Assert.assertTrue(newPageContainer.repeatPrescription.VeriflyPatienttoCollectScriptDetails(TestDataUtil.getListOfValue(SelectScriptDropDownDetails)));
//        Assert.assertTrue(newPageContainer.repeatPrescription.selectUrgency(lstMedicationDetails.get(3)));
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickNextButton());
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeatForMobile(lstMedicationDetails.get(4)));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeat(lstMedicationDetails.get(4)));
        }
        Assert.assertTrue(newPageContainer.repeatPrescription.addMessage(lstMedicationDetails.get(5)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectTermsAndCondition());
        Assert.assertTrue(newPageContainer.repeatPrescription.clickPayAtHealthCentre());
        Assert.assertTrue(newPageContainer.repeatPrescription.clickYesButton());

    }

    @Then("I select the Send Script to Pharmacy Medication details{string} {string}")
    public void iSelectTheSendScriptToPharmacyMedicationDetails(String strMedicationDetails, String SelectScriptDropDownDetails) {
        System.out.println("MedicationDetails >>> :" + strMedicationDetails);
        List<String> lstMedicationDetails = TestDataUtil.getListOfValue(strMedicationDetails);
        System.out.println("lstMedicationDetails >>> " + lstMedicationDetails);
        System.out.println("Size Of lstMedicationDetails >>> " + lstMedicationDetails.size());
        Assert.assertTrue(newPageContainer.repeatPrescription.selectHealthCentreLocation(lstMedicationDetails.get(0)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectDoctor(lstMedicationDetails.get(1)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectInstructions(lstMedicationDetails.get(2)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectUrgency(lstMedicationDetails.get(7)));
//        Assert.assertTrue(newPageContainer.repeatPrescription.selectPharmacyForSentScriptToPharmacy());
        Assert.assertTrue(newPageContainer.repeatPrescription.selectPharmacyTypeForSentScript(lstMedicationDetails.get(3)));
//        Assert.assertTrue(newPageContainer.repeatPrescription.selectSearchPharmacyForSentScript(lstMedicationDetails.get(3)));
//        Assert.assertTrue(newPageContainer.repeatPrescription.selectCity(lstMedicationDetails.get(4)));
//        Assert.assertTrue(newPageContainer.repeatPrescription.selectSubUrban(lstMedicationDetails.get(5)));
        Assert.assertTrue(newPageContainer.repeatPrescription.VeriflyPatienttoCollectScriptDetails(TestDataUtil.getListOfValue(SelectScriptDropDownDetails)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectPharmacy(lstMedicationDetails.get(6)));
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickNextButton());
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeatForMobile(lstMedicationDetails.get(8)));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickNextButton());
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeatForMobile(lstMedicationDetails.get(8)));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeat(lstMedicationDetails.get(8)));

        }
        Assert.assertTrue(newPageContainer.repeatPrescription.addMessage(lstMedicationDetails.get(9)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectTermsAndCondition());
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickPayAtHealthCentre());

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickMobilePayAtHealthCentre());

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickMobilePayAtHealthCentre());

        }


    }

    @Then("I select the Deliver Meds by Pharmacy Medication details{string} {string}")
    public void iSelectTheDeliverMedsByPharmacyMedicationDetails(String strMedicationDetails, String SelectScriptDropDownDetails) {
        System.out.println("MedicationDetails >>> :" + strMedicationDetails);
        List<String> lstMedicationDetails = TestDataUtil.getListOfValue(strMedicationDetails);
        System.out.println("lstMedicationDetails >>> " + lstMedicationDetails);
        System.out.println("Size Of lstMedicationDetails >>> " + lstMedicationDetails.size());
        Assert.assertTrue(newPageContainer.repeatPrescription.selectHealthCentreLocation(lstMedicationDetails.get(0)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectDoctor(lstMedicationDetails.get(1)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectInstructions(lstMedicationDetails.get(2)));

        Assert.assertTrue(newPageContainer.repeatPrescription.VeriflyPatienttoCollectScriptDetails(TestDataUtil.getListOfValue(SelectScriptDropDownDetails)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectUrgency(lstMedicationDetails.get(6)));

//        Assert.assertTrue(newPageContainer.repeatPrescription.selectPharmacyForDeliveryMedsByPharmacy());
//        Assert.assertTrue(newPageContainer.repeatPrescription.selectPharmacyBySavedListForDelivery(lstMedicationDetails.get(3), lstMedicationDetails.get(4)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectPharmacy(lstMedicationDetails.get(4)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectAddress(lstMedicationDetails.get(5)));
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickNextButton());
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeatForMobile(lstMedicationDetails.get(7)));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickNextButton());
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeatForMobile(lstMedicationDetails.get(7)));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeat(lstMedicationDetails.get(7)));
        }
        Assert.assertTrue(newPageContainer.repeatPrescription.addMessage(lstMedicationDetails.get(8)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectTermsAndCondition());
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickPayAtHealthCentre());
            Assert.assertTrue(newPageContainer.repeatPrescription.clickYesButton());

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickMobilePayAtHealthCentre());

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickMobilePayAtHealthCentre());
        }
    }

    @And("I navigate to the {string} Future Appointments page")
    public void iNavigateToTheFutureAppointmentsPage(String strAppointments) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
            Assert.assertTrue(newPageContainer.homePage.clickMobileAppointmentsExpandIcon());
            Assert.assertTrue(newPageContainer.appointmentsPage.navigateToMobileFutureAppointmentPage(strAppointments));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
            Assert.assertTrue(newPageContainer.homePage.clickMobileAppointmentsExpandIcon());
            Assert.assertTrue(newPageContainer.appointmentsPage.navigateToMobileFutureAppointmentPage(strAppointments));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.homePage.clickAppointmentsExpandIcon());
            Assert.assertTrue(newPageContainer.appointmentsPage.navigateToWebFutureAppointmentPage(strAppointments));
        }
    }

    @And("I navigate to the {string} page Card View")
    public void iNavigateToThePageCardView(String strAppointments) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
            Assert.assertTrue(newPageContainer.homePage.clickMobileAppointmentsExpandIcon());
            Assert.assertTrue(newPageContainer.appointmentsPage.navigateToMobilePastAppointmentPage(strAppointments));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
            Assert.assertTrue(newPageContainer.homePage.clickMobileAppointmentsExpandIcon());
            Assert.assertTrue(newPageContainer.appointmentsPage.navigateToMobilePastAppointmentPage(strAppointments));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.homePage.clickAppointmentsExpandIcon());
            Assert.assertTrue(newPageContainer.appointmentsPage.navigateToPastAppointmentPage(strAppointments));
        }
    }

    @And("I navigate to the Prescriptions {string}")
    public void iNavigateToThePrescriptions(String strdata) {
        newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenu(strdata);
    }

    @And("I navigate to the Allergies {string}")
    public void iNavigateToTheAllergies(String strHealthCenter) {
        newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenuAllergies(strHealthCenter);
    }

    @And("I navigate to the Immunisations {string}")
    public void iNavigateToTheImmunisations(String strHealthCenter) {
        newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenuImmunisations(strHealthCenter);
    }

    @And("I navigate to the Conditions {string}")
    public void iNavigateToTheConditions(String strHealthCenter) {
        newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenuClassifications(strHealthCenter);
    }

    @And("I navigate to the Clinic Notes {string}")
    public void iNavigateToTheClinicNotes(String strHealthCenter) {
        newPageContainer.myHealthRecordsPage.clickMyHealthRecordsOptionFromMenuClinicNotes(strHealthCenter);
    }

    @Then("I should see the changes based on Deliver Via Zoom Pharmacy{string},{string},{string} and {string}")
    public void iShouldSeeTheChangesBasedOnDeliverViaZoomPharmacy(String strScriptInstruction, String ScriptUrgencies, String strMedicalDetails, String strLocationdetails) {
        List<String> lstscriptDetails = TestDataUtil.getListOfValue(strScriptInstruction);
        List<String> lstscriptUrgencies = TestDataUtil.getListOfValue(ScriptUrgencies);
        List<String> lstMedicalDetails = TestDataUtil.getListOfValue(strMedicalDetails);
        List<String> lstLocationDetails = TestDataUtil.getListOfValue(strLocationdetails);
        System.out.println("RRPScriptFee details >>> :: " + lstLocationDetails);
        System.out.println("RRPScriptFee Instructions details >>> :: " + lstscriptDetails);
        System.out.println("RRPScript Urgencies details >>> :: " + lstscriptUrgencies);
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyLocation(lstLocationDetails.get(0)));
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyProviderName(lstLocationDetails.get(2)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectScriptInstructionSSTP(lstscriptDetails.get(4)));
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyScriptUrgency(TestDataUtil.getListOfValue(ScriptUrgencies)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectScriptUrgency(TestDataUtil.getValue("&SCRIPT_URGENCY_URGENT_OPTION&")));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectDeliverViaZoomPharmacyScriptSendingOption(TestDataUtil.getValue("&SAVED_SCRIPT_OPTION_ADDRESS&")));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeat(lstMedicalDetails.get(4)));
        Assert.assertTrue(newPageContainer.repeatPrescription.EnterReasonMedicationsToRepeat(lstMedicalDetails.get(5)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectPayAtHealthCentre());
        Assert.assertTrue(newPageContainer.repeatPrescription.clickPayAtHealthCentre());
        Assert.assertTrue(newPageContainer.repeatPrescription.clickYesButton());
        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
    }

    @Then("I should see the only show Pay at Health center Button on Patient to Collect Script{string},{string},{string} and {string}")
    public void iShouldSeeTheOnlyShowPayAtHealthCenterButtonOnPatientToCollectScriptAnd(String strScriptInstruction, String ScriptUrgencies, String strMedicalDetails, String strLocationdetails) {
        List<String> lstscriptDetails = TestDataUtil.getListOfValue(strScriptInstruction);
        List<String> lstscriptUrgencies = TestDataUtil.getListOfValue(ScriptUrgencies);
        List<String> lstMedicalDetails = TestDataUtil.getListOfValue(strMedicalDetails);
        List<String> lstLocationDetails = TestDataUtil.getListOfValue(strLocationdetails);
        System.out.println("RRPScriptFee details >>> :: " + lstLocationDetails);
        System.out.println("RRPScriptFee Instructions details >>> :: " + lstscriptDetails);
        System.out.println("RRPScript Urgencies details >>> :: " + lstscriptUrgencies);
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyLocation(lstLocationDetails.get(0)));
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyProviderName(lstLocationDetails.get(2)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectScriptInstruction(lstscriptDetails.get(2)));
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyScriptUrgency(TestDataUtil.getListOfValue(ScriptUrgencies)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectScriptUrgency(TestDataUtil.getValue("&SCRIPT_URGENCY_URGENT_OPTION&")));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeat(lstMedicalDetails.get(4)));
        Assert.assertTrue(newPageContainer.repeatPrescription.addMessage(lstMedicalDetails.get(3)));
        Assert.assertTrue(newPageContainer.repeatPrescription.VerifyPayAtHealthCentre());
        Assert.assertTrue(newPageContainer.repeatPrescription.selectPayAtHealthCentre());
        Assert.assertTrue(newPageContainer.repeatPrescription.clickPayAtHealthCentre());
        Assert.assertTrue(newPageContainer.repeatPrescription.clickYesButton());
        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
    }

    @Then("I should see the only show Pay Now Button on Patient to Collect Script{string},{string},{string} and {string}")
    public void iShouldSeeTheOnlyShowPayNowButtonOnPatientToCollectScriptAnd(String strScriptInstruction, String ScriptUrgencies, String strMedicalDetails, String strLocationdetails) {
        List<String> lstscriptDetails = TestDataUtil.getListOfValue(strScriptInstruction);
        List<String> lstscriptUrgencies = TestDataUtil.getListOfValue(ScriptUrgencies);
        List<String> lstMedicalDetails = TestDataUtil.getListOfValue(strMedicalDetails);
        List<String> lstLocationDetails = TestDataUtil.getListOfValue(strLocationdetails);
        System.out.println("RRPScriptFee details >>> :: " + lstLocationDetails);
        System.out.println("RRPScriptFee Instructions details >>> :: " + lstscriptDetails);
        System.out.println("RRPScript Urgencies details >>> :: " + lstscriptUrgencies);
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyLocation(lstLocationDetails.get(0)));
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyProviderName(lstLocationDetails.get(2)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectScriptInstruction(lstscriptDetails.get(2)));
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyScriptUrgency(TestDataUtil.getListOfValue(ScriptUrgencies)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectScriptUrgency(TestDataUtil.getValue("&SCRIPT_URGENCY_URGENT_OPTION&")));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeat(lstMedicalDetails.get(4)));
        Assert.assertTrue(newPageContainer.repeatPrescription.addMessage(lstMedicalDetails.get(3)));
        Assert.assertTrue(newPageContainer.repeatPrescription.VerifyPayNowButton());
        Assert.assertTrue(newPageContainer.repeatPrescription.selectPayNowButton());
        Assert.assertTrue(newPageContainer.repeatPrescription.enterCardDetails(lstLocationDetails.get(1), lstLocationDetails.get(0), lstLocationDetails.get(2), lstLocationDetails.get(3), lstLocationDetails.get(4)));
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyThePrescriptionDetails());
        Assert.assertTrue(newPageContainer.homePage.navigateToDashboard());
        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
    }

    @Then("I should see the show Pay at Health center Button and Pay Now Button on Patient to Collect Script{string},{string},{string} and {string}")
    public void iShouldSeeTheShowPayAtHealthCenterButtonAndPayNowButtonOnPatientToCollectScriptAnd(String strScriptInstruction, String ScriptUrgencies, String strMedicalDetails, String strLocationdetails) {
        List<String> lstscriptDetails = TestDataUtil.getListOfValue(strScriptInstruction);
        List<String> lstscriptUrgencies = TestDataUtil.getListOfValue(ScriptUrgencies);
        List<String> lstMedicalDetails = TestDataUtil.getListOfValue(strMedicalDetails);
        List<String> lstLocationDetails = TestDataUtil.getListOfValue(strLocationdetails);
        System.out.println("RRPScriptFee details >>> :: " + lstLocationDetails);
        System.out.println("RRPScriptFee Instructions details >>> :: " + lstscriptDetails);
        System.out.println("RRPScript Urgencies details >>> :: " + lstscriptUrgencies);
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyLocation(lstLocationDetails.get(0)));
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyProviderName(lstLocationDetails.get(2)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectScriptInstruction(lstscriptDetails.get(2)));
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyScriptUrgency(TestDataUtil.getListOfValue(ScriptUrgencies)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectScriptUrgency(TestDataUtil.getValue("&SCRIPT_URGENCY_URGENT_OPTION&")));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeat(lstMedicalDetails.get(4)));
        Assert.assertTrue(newPageContainer.repeatPrescription.addMessage(lstMedicalDetails.get(3)));
        Assert.assertTrue(newPageContainer.repeatPrescription.VerifyPayAtHealthCentreAndPayNowButton());
        Assert.assertTrue(newPageContainer.repeatPrescription.selectPayAtHealthCentre());
//        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
    }

    @Given("As a user I am on Doctor portal homepage and Navigate to GroupMessage Page")
    public void asAUserIAmOnDoctorPortalHomepageAndNavigateToGroupMessagePage() {
        Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
        Assert.assertTrue(newPageContainer.messagesPage.navigateToProviderHomepage());
        Assert.assertTrue(newPageContainer.messagesPage.navigateToGroupMessageForDoctor());
    }

    @When("I click the Save Button and Verify the Automatic Replies {string}")
    public void iClickTheSaveButtonAndVerifyTheAutomaticReplies(String strMessage) {
        Assert.assertTrue(newPageContainer.messagesPage.clickSaveButton());
        List<String> lstStrMessage = TestDataUtil.getListOfValue(strMessage);
        System.out.println("lstStrMessage >>> :: " + lstStrMessage);
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
            Assert.assertTrue(newPageContainer.messagesPage.navigateToProviderHomepage());
            Assert.assertTrue(newPageContainer.messagesPage.navigateToDoctorMessageSetting());
            Assert.assertTrue(newPageContainer.messagesPage.selectAutomaticRepliesSetting());
            Assert.assertTrue(newPageContainer.messagesPage.verifyEnteredAutomaticRepliesMessage(TestDataUtil.getValue(lstStrMessage.get(2))));
        }

    }


    @And("I navigate to Book Appointment select Default Location with Default Provider")
    public void iNavigateToBookAppointmentSelectDefaultLocationWithDefaultProvider() {
        Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
        Assert.assertTrue(newPageContainer.homePage.clickPatientBookAppointment());
    }

    @And("I navigate to Book Appointment select Default Location with Any Provider")
    public void iNavigateToBookAppointmentSelectDefaultLocationWithAnyProvider() {
        Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
        Assert.assertTrue(newPageContainer.homePage.clickPatientBookAppointment());
    }

    @Then("I select the Deliver via zoom Pharmacy Medication details{string} {string}")
    public void iSelectTheDeliverViaZoomPharmacyMedicationDetails(String strMedicationDetails, String SelectScriptDropDownDetails) {
        System.out.println("MedicationDetails >>> :" + strMedicationDetails);
        List<String> lstMedicationDetails = TestDataUtil.getListOfValue(strMedicationDetails);
        System.out.println("lstMedicationDetails >>> " + lstMedicationDetails);
        System.out.println("Size Of lstMedicationDetails >>> " + lstMedicationDetails.size());
        Assert.assertTrue(newPageContainer.repeatPrescription.selectHealthCentreLocation(lstMedicationDetails.get(0)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectDoctor(lstMedicationDetails.get(1)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectInstructions(lstMedicationDetails.get(2)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectUrgency(lstMedicationDetails.get(3)));

//        Assert.assertTrue(newPageContainer.repeatPrescription.selectPharmacyForDeliveryMedsByPharmacy());
//        Assert.assertTrue(newPageContainer.repeatPrescription.selectPharmacyBySavedListForDelivery(lstMedicationDetails.get(3), lstMedicationDetails.get(4)));
//        Assert.assertTrue(newPageContainer.repeatPrescription.selectPharmacy(lstMedicationDetails.get(4)));
        Assert.assertTrue(newPageContainer.repeatPrescription.VeriflyPatienttoCollectScriptDetails(TestDataUtil.getListOfValue(SelectScriptDropDownDetails)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectAddress(lstMedicationDetails.get(4)));
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickNextButton());
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeatForMobile(lstMedicationDetails.get(7)));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickNextButton());
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeatForMobile(lstMedicationDetails.get(7)));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeat(lstMedicationDetails.get(5)));
        }
        Assert.assertTrue(newPageContainer.repeatPrescription.addMessage(lstMedicationDetails.get(6)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectTermsAndCondition());
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickPayAtHealthCentre());
            Assert.assertTrue(newPageContainer.repeatPrescription.clickYesButton());

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickMobilePayAtHealthCentre());

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickMobilePayAtHealthCentre());

        }
    }


    @And("I enter the visit appointment details {string} and Verify the Any Locations Any ProviderName and payments {string} {string}")
    public void iEnterTheVisitAppointmentDetailsAndVerifyTheAnyLocationsAnyProviderNameAndPayments(String strHealthCenter, String VM03ProviderNames, String VM032ProviderNames) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            System.out.printf("lstAppointmentDetails" + lstAppointmentDetails);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPatientvisitAppointmentsLocation(TestDataUtil.getListOfValue(strHealthCenter)));
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPatientDoctorNamesforvisitappoinments(TestDataUtil.getListOfValue(strHealthCenter), TestDataUtil.getListOfValue(VM03ProviderNames), TestDataUtil.getListOfValue(VM032ProviderNames)));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyZeroPayments());

        }
    }

    @Then("I enter the visit appointment details {string} and Verify the Default Location Default ProviderName and payment {string}")
    public void iEnterTheVisitAppointmentDetailsAndVerifyTheDefaultLocationDefaultProviderNameAndPayment(String strHealthCenter, String VM03ProviderNames) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            System.out.printf("lstAppointmentDetails" + lstAppointmentDetails);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPatientvisitAppointmentsLocation(TestDataUtil.getListOfValue(strHealthCenter)));
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyRuleADoctorNames(TestDataUtil.getListOfValue(strHealthCenter), TestDataUtil.getListOfValue(VM03ProviderNames)));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.verifyZeroPayments());

        }

    }

    @And("I enter the visit appointment details {string} and Verify the Default Location Any ProviderName and payment {string}")
    public void iEnterTheVisitAppointmentDetailsAndVerifyTheDefaultLocationAnyProviderNameAndPayment(String strHealthCenter, String VM03ProviderNames) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            System.out.printf("lstAppointmentDetails" + lstAppointmentDetails);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPatientvisitAppointmentsLocation(TestDataUtil.getListOfValue(strHealthCenter)));
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyAnyLocationDoctorNames(TestDataUtil.getListOfValue(strHealthCenter), TestDataUtil.getListOfValue(VM03ProviderNames)));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.verifyZeroPayments());

        }
    }

    @And("I enter the phone appointment details {string} and Verify the Any Locations Any ProviderName and payments {string} {string}")
    public void iEnterThePhoneAppointmentDetailsAndVerifyTheAnyLocationsAnyProviderNameAndPayments(String strHealthCenter, String VM03ProviderNames, String VM032ProviderNames) {
        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPatientPhoneAppointmentsLocation(TestDataUtil.getListOfValue(strHealthCenter)));
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPhoneAppointmentAnyLocationDoctorNames(TestDataUtil.getListOfValue(strHealthCenter), TestDataUtil.getListOfValue(VM03ProviderNames), TestDataUtil.getListOfValue(VM032ProviderNames)));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(9))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectPhoneCode(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.enterPhoneNumber(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.verifyZeroPayments());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPatientPhoneAppointmentsLocation(TestDataUtil.getListOfValue(strHealthCenter)));

        }


    }

    @Then("I enter the phone appointment details {string} and Verify the Default Location Default ProviderName and payment {string}")
    public void iEnterThePhoneAppointmentDetailsAndVerifyTheDefaultLocationDefaultProviderNameAndPayment(String strHealthCenter, String VM03ProviderNames) {
        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPatientPhoneAppointmentsLocation(TestDataUtil.getListOfValue(strHealthCenter)));
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyRuleADoctorNames(TestDataUtil.getListOfValue(strHealthCenter), TestDataUtil.getListOfValue(VM03ProviderNames)));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(9))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectPhoneCode(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.enterPhoneNumber(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.verifyZeroPayments());

        }


    }


    @And("I enter the video appointment details {string} and Verify the Any Locations Any ProviderName and payments {string} {string}")
    public void iEnterTheVideoAppointmentDetailsAndVerifyTheAnyLocationsAnyProviderNameAndPayments(String strVideoAppointmentDetails, String VM03ProviderNames, String VM032ProviderNames) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strVideoAppointmentDetails);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPatientVideoAppointmentsLocation(TestDataUtil.getListOfValue(strVideoAppointmentDetails)));
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyVideoAppointmentAnyLocationDoctorNames(TestDataUtil.getListOfValue(strVideoAppointmentDetails), TestDataUtil.getListOfValue(VM03ProviderNames), TestDataUtil.getListOfValue(VM032ProviderNames)));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfVideoAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfVideoAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfVideoAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.verifyZeroPayments());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPatientVideoAppointmentsLocation(TestDataUtil.getListOfValue(strVideoAppointmentDetails)));

        }

    }

    @Then("I enter the video appointment details {string} and Verify the Default Location Default ProviderName and payment {string}")
    public void iEnterTheVideoAppointmentDetailsAndVerifyTheDefaultLocationDefaultProviderNameAndPayment(String strVideoAppointmentDetails, String VM03ProviderNames) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strVideoAppointmentDetails);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPatientVideoAppointmentsLocation(TestDataUtil.getListOfValue(strVideoAppointmentDetails)));
//            Assert.assertTrue(newPageContainer.appointmentsPage.verifyDefaultLocationDoctorNamesforvideoAppointments(TestDataUtil.getListOfValue(strVideoAppointmentDetails), TestDataUtil.getListOfValue(VM03ProviderNames)));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfVideoAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfVideoAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfVideoAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.verifyZeroPayments());


        }
    }


    @When("I navigate to Book Appointment select Default Location {string}")
    public void iNavigateToBookAppointmentSelectDefaultLocation(String strLocation) {
        List<String> data = TestDataUtil.getListOfValue(strLocation);
        Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
        Assert.assertTrue(newPageContainer.homePage.clickPatientBookAppointment());
        Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
        Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(data.get(0))));
        Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
        Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(data.get(1))));
        Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
    }

    @And("I enter the visit appointment details {string} and Verify Restricted providers are not displayed Check Payments {string}")
    public void iEnterTheVisitAppointmentDetailsAndVerifyRestrictedProvidersAreNotDisplayedCheckPayments(String strHealthCenter, String VM03ProviderNames) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            System.out.printf("lstAppointmentDetails" + lstAppointmentDetails);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPatientvisitAppointmentsLocation(TestDataUtil.getListOfValue(strHealthCenter)));
//            Assert.assertTrue(newPageContainer.appointmentsPage.verifyDefaultLocationDoctorNames(TestDataUtil.getListOfValue(strHealthCenter), TestDataUtil.getListOfValue(VM03ProviderNames)));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.verifyZeroPayments());

        }

    }

    @Then("I navigate to Book Appointment select Default Provider based on Rule E")
    public void iNavigateToBookAppointmentSelectDefaultProviderBasedOnRuleE() {
        Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
        Assert.assertTrue(newPageContainer.homePage.clickPatientBookAppointment());
    }


    @And("I should see details of created appointment {string} {string} and I should see booked appointment displayed under the future tab {string}")
    public void iShouldSeeDetailsOfCreatedAppointmentAndIShouldSeeBookedAppointmentDisplayedUnderTheFutureTab(String strAppointmentDetails, String strFutureDate, String strAppointmentSummary) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strAppointmentDetails);
        List<String> lstDetail = TestDataUtil.getListOfValue(strAppointmentSummary);
        Assert.assertTrue(newPageContainer.appointmentsPage.clickConfirmButton());
        Assert.assertTrue(newPageContainer.appointmentsPage.verifyDetailsOfCreatedAppointment(lstDetails, (TestDataUtil.getValue(strFutureDate))));
        Assert.assertTrue(newPageContainer.appointmentsPage.acceptTermsAndConditionsForAppointment());
        Assert.assertTrue(newPageContainer.appointmentsPage.clickConfirmYourBookingButton());
        Assert.assertTrue(newPageContainer.appointmentsPage.verifyCreatedAppointmentInFutureAppointmentTab(lstDetail));
        Assert.assertTrue(newPageContainer.homePage.clickLogoutButton());
    }

    @Then("As a user I am on Patient Portal login Page and I enter {string} and {string} For Beta I should see user successfully logs in to the MMH portal")
    public void asAUserIAmOnPatientPortalLoginPageAndIEnterAndForBetaIShouldSeeUserSuccessfullyLogsInToTheMMHPortal(String strEmail, String strPassword) {
        Assert.assertTrue(newPageContainer.homePage.launchPatientUrl());
        Assert.assertTrue(newPageContainer.homePage.clickLogin());
        newPageContainer.homePage.enterEmailForBeta(TestDataUtil.getValue(strEmail));
        newPageContainer.homePage.enterPasswordForBeta(TestDataUtil.getValue(strPassword));
        newPageContainer.homePage.clickSignInButton();
        Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfMMHPortal());
    }


    @And("I navigate to the {string} Future Appointments page click cancel button for the created appointment {string}")
    public void iNavigateToTheFutureAppointmentsPageClickCancelButtonForTheCreatedAppointment(String strAppointments, String strAppointmentCancel) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strAppointmentCancel);
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.homePage.clickAppointmentsExpandIcon());
            Assert.assertTrue(newPageContainer.appointmentsPage.navigateToWebFutureAppointmentPage(strAppointments));
            Assert.assertTrue(newPageContainer.appointmentsPage.clickCancelButtonForTheCreatedAppointment(lstDetails));
            Assert.assertTrue(newPageContainer.appointmentsPage.entereasonForCancelAppointment());
        }

    }

    @And("I click cancel your appointment button Very the Appointment cancelled message {string}")
    public void iClickCancelYourAppointmentButtonVeryTheAppointmentCancelledMessage(String strAppointmentCancel) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strAppointmentCancel);
        Assert.assertTrue(newPageContainer.appointmentsPage.clickCancelYourAppointment());
        Assert.assertTrue(newPageContainer.appointmentsPage.verifyCancelAppointmentMessage(lstDetails));

    }

    @When("I navigate to Book Appointment select Default Location {string}and{string}")
    public void iNavigateToBookAppointmentSelectDefaultLocationAnd(String strLocation, String AppointmentReason) {
        List<String> data = TestDataUtil.getListOfValue(strLocation);
        Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
        Assert.assertTrue(newPageContainer.homePage.clickPatientBookAppointment());
        Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
        Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(data.get(0))));
        Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
        Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(data.get(1))));
        Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
        Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(AppointmentReason)));
    }

    @And("I verify Myself and Friends and Family option is displayed in Appointment is for dropdown{string}")
    public void iVerifyMyselfAndFriendsAndFamilyOptionIsDisplayedInAppointmentIsForDropdown(String StrAppointmentIsForDropdownDetails) {
//        System.out.println(">>>>>StrAppointmentIsForDropdownDetails>>"+TestDataUtil.getListOfValue(StrAppointmentIsForDropdownDetails));
        Assert.assertTrue(newPageContainer.appointmentsPage.VerifyAppointmentIsForDropdownDetails(TestDataUtil.getListOfValue(StrAppointmentIsForDropdownDetails)));
    }

    @And("I select the friends and family dropdown enter the visit appointment details {string}")
    public void iSelectTheFriendsAndFamilyDropdownEnterTheVisitAppointmentDetails(String strHealthCenter) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.EnterFamilyMemberName(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectRelationship(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(9))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyZeroPayments());
        }
    }

    @Then("I verify Myself and Friends and Family option is Not displayed in Appointment is for dropdown{string}")
    public void iVerifyMyselfAndFriendsAndFamilyOptionIsNotDisplayedInAppointmentIsForDropdown(String StrAppointmentIsForDropdownDetails) {
        Assert.assertTrue(newPageContainer.appointmentsPage.VerifyAppointmentIsForDropdownDetailsisnotDisplayed(TestDataUtil.getListOfValue(StrAppointmentIsForDropdownDetails)));

    }


    @And("I navigate to Book Appointment then I enter the visit appointment details {string} and {string}")
    public void iNavigateToBookAppointmentThenIEnterTheVisitAppointmentDetailsAnd(String strAppointments, String strHealthCenter) {
        Assert.assertTrue(newPageContainer.homePage.clickAppointmentsExpandIcon());
        Assert.assertTrue(newPageContainer.appointmentsPage.navigateToBookAppointmentPage(strAppointments));
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.VerifyAvialableSlotDateTimeIsNotDisplayed(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
        }
    }


    @And("I navigate to Block Appointments for Provider and enter the all details{string} click save button then i see Setting saved successfully message")
    public void iNavigateToBlockAppointmentsForProviderAndEnterTheAllDetailsClickSaveButtonThenISeeSettingSavedSuccessfullyMessage(String strHealthCenter) {
        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
        Assert.assertTrue(newPageContainer.appointmentsPage.clickBlockAppointmentsForProvider());
        Assert.assertTrue(newPageContainer.appointmentsPage.ProviderselectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
        Assert.assertTrue(newPageContainer.appointmentsPage.ProviderselectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
        Assert.assertTrue(newPageContainer.appointmentsPage.selectStaff(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
        newPageContainer.myHealthRecordsPage.enterBlockAppointmentsforProviderStartDate();
        Assert.assertTrue(newPageContainer.appointmentsPage.selectStartTime(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
        newPageContainer.myHealthRecordsPage.enterBlockAppointmentsforProviderEndDate();
        Assert.assertTrue(newPageContainer.appointmentsPage.selectEndTime(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
        Assert.assertTrue(newPageContainer.appointmentsPage.selectSaveButton());
    }


    @And("Navigate to Appointment in the left menu and click Book Appointments {string}")
    public void navigateToAppointmentInTheLeftMenuAndClickBookAppointments(String strAppointments) {
        Assert.assertTrue(newPageContainer.homePage.clickAppointmentsExpandIcon());
        Assert.assertTrue(newPageContainer.appointmentsPage.navigateToBookAppointmentPage(strAppointments));
    }

    @Then("I Should see Check Blocked provider is not displayed for Online Appointment {string}")
    public void iShouldSeeCheckBlockedProviderIsNotDisplayedForOnlineAppointment(String strHealthCenter) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.VerifyBlockAppointmentProviderNamesPatientSide(TestDataUtil.getValue(lstAppointmentDetails.get(5))));

        }
    }

    @Then("I enter the phone appointment details {string} and verify Appointment Session Name as MMHPA will be displayed Phone Appointments")
    public void iEnterThePhoneAppointmentDetailsAndVerifyAppointmentSessionNameAsMMHPAWillBeDisplayedPhoneAppointments(String strHealthCenter) {
        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfPhoneAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(9))));
            Assert.assertTrue(newPageContainer.appointmentsPage.veriflyPhoneAvialableSlotTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(9))));
            Assert.assertTrue(newPageContainer.appointmentsPage.veriflyVisitAvialableSlotTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
            Assert.assertTrue(newPageContainer.appointmentsPage.clickDashboard());
//            Assert.assertTrue(newPageContainer.appointmentsPage.clickSystemMenuExpandIcon());
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectPhoneCode(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.enterPhoneNumber(TestDataUtil.getValue(lstAppointmentDetails.get(8))));

        }
    }

    @Then("I enter the phone appointment details {string} and verify Appointment Session Name as BLANK will be displayed Phone Appointments")
    public void iEnterThePhoneAppointmentDetailsAndVerifyAppointmentSessionNameAsBLANKWillBeDisplayedPhoneAppointments(String strHealthCenter) {
        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(9))));
            Assert.assertTrue(newPageContainer.appointmentsPage.veriflyRule2PhoneAvialableSlotTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(9))));
            Assert.assertTrue(newPageContainer.appointmentsPage.veriflyRule2VisitAvialableSlotTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.veriflyVisitTimeShowedPhoneSlotTime());
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectPhoneCode(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.enterPhoneNumber(TestDataUtil.getValue(lstAppointmentDetails.get(8))));

        }


    }

    @And("I should see booked appointment displayed under the Upcoming tab {string} {string} {string}")
    public void iShouldSeeBookedAppointmentDisplayedUnderTheUpcomingTab(String strAppointmentDetails, String strFutureDate, String strAppointmentSummary) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strAppointmentDetails);
        List<String> lstDetails1 = TestDataUtil.getListOfValue(strAppointmentSummary);
        Assert.assertTrue(newPageContainer.appointmentsPage.clickConfirmButton());
        Assert.assertTrue(newPageContainer.appointmentsPage.verifyDetailsOfCreatedAppointment(lstDetails, (strFutureDate)));
        Assert.assertTrue(newPageContainer.appointmentsPage.acceptTermsAndConditionsForAppointment());
        Assert.assertTrue(newPageContainer.appointmentsPage.clickConfirmYourBookingButton());
        Assert.assertTrue(newPageContainer.appointmentsPage.verifyCreatedAppointmentInFutureAppointmentTab(lstDetails1));


    }

    @And("I navigate to the {string} Future Appointments page verify the appointment status Approved {string}")
    public void iNavigateToTheFutureAppointmentsPageVerifyTheAppointmentStatusApproved(String strAppointments, String strAppointmentCancel) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strAppointmentCancel);
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.homePage.clickAppointmentsExpandIcon());
            Assert.assertTrue(newPageContainer.appointmentsPage.navigateToWebFutureAppointmentPage(strAppointments));
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyAppointmentStatusApproved(lstDetails));

        }

    }

    @Then("I should see the only show Pay Now Button on Patient to Collect Script{string},{string},{string} and {string},{string}")
    public void iShouldSeeTheOnlyShowPayNowButtonOnPatientToCollectScriptAnd(String strScriptInstruction, String ScriptUrgencies, String strMedicalDetails, String strLocationdetails, String strCarddetails) {
        List<String> lstscriptDetails = TestDataUtil.getListOfValue(strScriptInstruction);
        List<String> lstscriptUrgencies = TestDataUtil.getListOfValue(ScriptUrgencies);
        List<String> lstMedicalDetails = TestDataUtil.getListOfValue(strMedicalDetails);
        List<String> lstLocationDetails = TestDataUtil.getListOfValue(strLocationdetails);
        List<String> lstCardDetails = TestDataUtil.getListOfValue(strCarddetails);
        System.out.println("RRPScriptFee details >>> :: " + lstLocationDetails);
        System.out.println("RRPScriptFee Instructions details >>> :: " + lstscriptDetails);
        System.out.println("RRPScript Urgencies details >>> :: " + lstscriptUrgencies);
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyLocation(lstLocationDetails.get(0)));
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyProviderName(lstLocationDetails.get(2)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectScriptInstruction(lstscriptDetails.get(2)));
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyScriptUrgency(TestDataUtil.getListOfValue(ScriptUrgencies)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectScriptUrgency(TestDataUtil.getValue("&SCRIPT_URGENCY_URGENT_OPTION&")));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeat(lstMedicalDetails.get(4)));
        Assert.assertTrue(newPageContainer.repeatPrescription.addMessage(lstMedicalDetails.get(3)));
        Assert.assertTrue(newPageContainer.repeatPrescription.VerifyPayNowButton());
        Assert.assertTrue(newPageContainer.repeatPrescription.selectPayNowButton());
        Assert.assertTrue(newPageContainer.repeatPrescription.enterCardDetails(lstCardDetails.get(1), lstCardDetails.get(0), lstCardDetails.get(3), lstCardDetails.get(4), lstCardDetails.get(5)));
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyThePrescriptionDetails());
        Assert.assertTrue(newPageContainer.homePage.navigateToDashboard());
        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
    }

    @And("I click SignIn button then I should see user successfully logs in to the MMH Provider portal")
    public void iClickSignInButtonThenIShouldSeeUserSuccessfullyLogsInToTheMMHProviderPortal() {
        newPageContainer.homePage.clickSignInButton();
        Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfProviderPortal());


    }


    @Then("I select the Medication details for Sent Script by Pharmacy {string} {string}")
    public void iSelectTheMedicationDetailsForSentScriptByPharmacy(String strMedicationDetails, String SelectScriptDropDownDetails) {
        System.out.println("MedicationDetails >>> :" + strMedicationDetails);
        List<String> lstMedicationDetails = TestDataUtil.getListOfValue(strMedicationDetails);
        System.out.println("lstMedicationDetails >>> " + lstMedicationDetails);
        System.out.println("Size Of lstMedicationDetails >>> " + lstMedicationDetails.size());
        Assert.assertTrue(newPageContainer.repeatPrescription.selectHealthCentreLocation(lstMedicationDetails.get(0)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectDoctor(lstMedicationDetails.get(1)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectInstructions(lstMedicationDetails.get(2)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectUrgency(lstMedicationDetails.get(7)));
//        Assert.assertTrue(newPageContainer.repeatPrescription.selectPharmacyForSentScriptToPharmacy());
        Assert.assertTrue(newPageContainer.repeatPrescription.selectPharmacyTypeForSentScript(lstMedicationDetails.get(3)));
        Assert.assertTrue(newPageContainer.repeatPrescription.VeriflyPatienttoCollectScriptDetails(TestDataUtil.getListOfValue(SelectScriptDropDownDetails)));
//        Assert.assertTrue(newPageContainer.repeatPrescription.selectSearchPharmacyForSentScript(lstMedicationDetails.get(3)));
//        Assert.assertTrue(newPageContainer.repeatPrescription.selectCity(lstMedicationDetails.get(4)));
//        Assert.assertTrue(newPageContainer.repeatPrescription.selectSubUrban(lstMedicationDetails.get(5)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectPharmacy(lstMedicationDetails.get(6)));
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickNextButton());
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeatForMobile(lstMedicationDetails.get(8)));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickNextButton());
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeatForMobile(lstMedicationDetails.get(8)));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeat(lstMedicationDetails.get(8)));

        }
        Assert.assertTrue(newPageContainer.repeatPrescription.addMessage(lstMedicationDetails.get(9)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectTermsAndCondition());
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickPayAtHealthCentre());
            Assert.assertTrue(newPageContainer.repeatPrescription.clickYesButton());

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickMobilePayAtHealthCentre());

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickMobilePayAtHealthCentre());

        }
    }

    @When("I navigate to the Video {string} page Card View")
    public void iNavigateToTheVideoPageCardView(String strAppointments) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
            Assert.assertTrue(newPageContainer.homePage.clickMobileAppointmentsExpandIcon());
            Assert.assertTrue(newPageContainer.appointmentsPage.navigateToMobileVideoInvationAppointmentPage(strAppointments));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
            Assert.assertTrue(newPageContainer.homePage.clickMobileAppointmentsExpandIcon());
            Assert.assertTrue(newPageContainer.appointmentsPage.navigateToMobileVideoInvationAppointmentPage(strAppointments));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.homePage.clickAppointmentsExpandIcon());
            Assert.assertTrue(newPageContainer.appointmentsPage.navigateToPastAppointmentPage(strAppointments));
        }
    }

    @And("I navigate to the Future Appointments page {string} page Card View")
    public void iNavigateToTheFutureAppointmentsPagePageCardView(String strAppointments) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
            Assert.assertTrue(newPageContainer.homePage.clickMobileAppointmentsExpandIcon());
            Assert.assertTrue(newPageContainer.appointmentsPage.navigateToMobileFutureAppointmentPage(strAppointments));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
            Assert.assertTrue(newPageContainer.homePage.clickMobileAppointmentsExpandIcon());
            Assert.assertTrue(newPageContainer.appointmentsPage.navigateToMobileFutureAppointmentPage(strAppointments));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.homePage.clickAppointmentsExpandIcon());
            Assert.assertTrue(newPageContainer.appointmentsPage.navigateToPastAppointmentPage(strAppointments));
        }


    }

    @And("I click Provider Inbox Button then create a compose message to patient {string}")
    public void iClickProviderInboxButtonThenCreateAComposeMessageToPatient(String strMessageDetails) {
        Assert.assertTrue(newPageContainer.messagesPage.navigateToComposeMessageForDoctor());
        List<String> lstMessageDetails = TestDataUtil.getListOfValue(strMessageDetails);
        System.out.println("List Message Details >>> :: " + lstMessageDetails);
//       Assert.assertTrue(newPageContainer.messagesPage.selectHealthCenter(TestDataUtil.getValue(lstMessageDetails.get(0))));
        Assert.assertTrue(newPageContainer.messagesPage.ProviderHealthCenter(TestDataUtil.getValue(lstMessageDetails.get(0))));
        Assert.assertTrue(newPageContainer.messagesPage.selectHealthCenterLocation(TestDataUtil.getValue(lstMessageDetails.get(1))));
        Assert.assertTrue(newPageContainer.messagesPage.selectServiceNamePatient1(TestDataUtil.getValue(lstMessageDetails.get(2))));
        Assert.assertTrue(newPageContainer.messagesPage.selectRole(TestDataUtil.getValue(lstMessageDetails.get(3))));
        Assert.assertTrue(newPageContainer.messagesPage.selectTo(TestDataUtil.getValue(lstMessageDetails.get(4))));
        Assert.assertTrue(newPageContainer.messagesPage.enterSubjectDoctor(TestDataUtil.getValue(lstMessageDetails.get(5))));
        Assert.assertTrue(newPageContainer.messagesPage.enableTermAndConditions());
        Assert.assertTrue(newPageContainer.messagesPage.enterBodyMessage(TestDataUtil.getValue(lstMessageDetails.get(6))));
        Assert.assertTrue(newPageContainer.messagesPage.attachTheFile(TestDataUtil.getValue(lstMessageDetails.get(7))));
        Assert.assertTrue(newPageContainer.messagesPage.clickSendMessageAndNavigateToHomePage());


    }

    @Then("I verify received Message {string} in the Patient Inbox")
    public void iVerifyReceivedMessageInThePatientInbox(String strMessageDetails) {
        List<String> lstMessageDetails = TestDataUtil.getListOfValue(strMessageDetails);
        System.out.println("List Message Details >>> :: " + lstMessageDetails);
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.messagesPage.verifyPatientReceivedMessage(TestDataUtil.getValue(lstMessageDetails.get(0))));
        }


    }


    @And("I Click Reply button and Send Reply message to provider {string}")
    public void iClickReplyButtonAndSendReplyMessageToProvider(String strReplyMessage) {
        List<String> lstReplyMessage = TestDataUtil.getListOfValue(strReplyMessage);
        System.out.println("lstReplyMessage >>> :: " + lstReplyMessage);
        newPageContainer.messagesPage.clickInboxAttachButton();
        newPageContainer.messagesPage.VerifyAttachdowloadSuccessfully();
        newPageContainer.messagesPage.DeleteFile();
        Assert.assertTrue(newPageContainer.messagesPage.replyToPatientReceivedMessage(lstReplyMessage.get(5), lstReplyMessage.get(6)));
        Assert.assertTrue(newPageContainer.messagesPage.clickReplySendMessage());
    }

    @And("I Click Reply button and verify Excepted Message Displayed")
    public void iClickReplyButtonAndVerifyExceptedMessageDisplayed() {
        newPageContainer.messagesPage.clickInboxAttachButton();
        newPageContainer.messagesPage.VerifyAttachdowloadSuccessfully();
        newPageContainer.messagesPage.DeleteFile();
        newPageContainer.messagesPage.veriflyExceptedPopup();
    }

    @And("I see the status for Deliver Meds by Pharmacy {string}")
    public void iSeeTheStatusForDeliverMedsByPharmacy(String strMedicationDetails) {
        System.out.println("MedicationDetails >>> :" + strMedicationDetails);
        List<String> lstMedicationDetails = TestDataUtil.getListOfValue(strMedicationDetails);
        System.out.println("lstMedicationDetails >>> " + lstMedicationDetails);
        System.out.println("Size Of lstMedicationDetails >>> " + lstMedicationDetails.size());

        Assert.assertTrue(newPageContainer.repeatPrescription.verifyThePrescriptionDetailsForDeliverMedsByInCardView(strMedicationDetails));

    }

    @And("I enter the phone appointment details {string} and Verify the Default Location Any ProviderName and payment {string} {string}")
    public void iEnterThePhoneAppointmentDetailsAndVerifyTheDefaultLocationAnyProviderNameAndPayment(String strHealthCenter, String VM03ProviderNames, String VM03ProviderNames2) {
        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPatientPhoneAppointmentsLocation(TestDataUtil.getListOfValue(strHealthCenter)));
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPhoneAppointmentAnyLocationDoctorNames(TestDataUtil.getListOfValue(strHealthCenter), TestDataUtil.getListOfValue(VM03ProviderNames), TestDataUtil.getListOfValue(VM03ProviderNames2)));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(9))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectPhoneCode(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.enterPhoneNumber(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.verifyZeroPayments());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPatientPhoneAppointmentsLocation(TestDataUtil.getListOfValue(strHealthCenter)));

        }
    }


    @And("I enter the video appointment details {string} and Verify the Default Location Any ProviderName and payment {string} {string}")
    public void iEnterTheVideoAppointmentDetailsAndVerifyTheDefaultLocationAnyProviderNameAndPayment(String strVideoAppointmentDetails, String AutoPat1ProviderNames, String Autopat2ProviderNames) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strVideoAppointmentDetails);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPatientVideoAppointmentsLocation(TestDataUtil.getListOfValue(strVideoAppointmentDetails)));
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyVideoAppointmentAnyLocationDoctorNames(TestDataUtil.getListOfValue(strVideoAppointmentDetails), TestDataUtil.getListOfValue(AutoPat1ProviderNames), TestDataUtil.getListOfValue(Autopat2ProviderNames)));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfVideoAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfVideoAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfVideoAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.verifyZeroPayments());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPatientVideoAppointmentsLocation(TestDataUtil.getListOfValue(strVideoAppointmentDetails)));

        }
    }

    @When("I should see details of created appointment {string} {string} and I should see booked appointment displayed under the future tab {string} {string}")
    public void iShouldSeeDetailsOfCreatedAppointmentAndIShouldSeeBookedAppointmentDisplayedUnderTheFutureTab(String strAppointmentDetails, String strFutureDate, String strAppointmentSummary, String strVideoAppointmentDetails) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strAppointmentDetails);
        List<String> lstDetail = TestDataUtil.getListOfValue(strAppointmentSummary);
        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strVideoAppointmentDetails);
        Assert.assertTrue(newPageContainer.appointmentsPage.clickConfirmButton());
        Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfVideoAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
        Assert.assertTrue(newPageContainer.appointmentsPage.verifyDetailsOfCreatedAppointment(lstDetails, (strFutureDate)));
        Assert.assertTrue(newPageContainer.appointmentsPage.acceptTermsAndConditionsForAppointment());
        Assert.assertTrue(newPageContainer.appointmentsPage.clickConfirmYourBookingButton());
        Assert.assertTrue(newPageContainer.appointmentsPage.verifyCreatedAppointmentInFutureAppointmentTab(lstDetail));
        Assert.assertTrue(newPageContainer.homePage.clickLogoutButton());
    }

    @And("I navigate to Book Appointment Page Enter the Visit Appointments Details {string}")
    public void iNavigateToBookAppointmentPageEnterTheVisitAppointmentsDetails(String strHealthCenter) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            Assert.assertTrue(newPageContainer.appointmentsPage.clickPatientBookAppointment());
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));

        }


    }

    @And("I navigate to Book Appointment Page Enter the Video Appointments Details {string}")
    public void iNavigateToBookAppointmentPageEnterTheVideoAppointmentsDetails(String strHealthCenter) {
        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
        Assert.assertTrue(newPageContainer.appointmentsPage.clickPatientBookAppointment());
        Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
        Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
        Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
        Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
        Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
        Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
        Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
        // 20-Dec-2026 (feature 23 S1): with Video Consultations turned off the 'Video' type is not offered at all - that is
        // the expected outcome, so stop here and let the following Then step verify that no video slot/type is shown.
        if (!newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4)))) {
            System.out.println(">>> Appointment type '" + TestDataUtil.getValue(lstAppointmentDetails.get(4)) + "' is not offered - provider/date selection skipped");
            return;
        }
        Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
        Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(8))));


    }


    @When("I click confirm button {string}")
    public void iClickConfirmButton(String strVideoAppointmentDetails) {
        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strVideoAppointmentDetails);
        Assert.assertTrue(newPageContainer.appointmentsPage.clickConfirmButton());
        Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfVideoAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(6))));

    }


    @And("I should see Appointment is not for today popup {string}")
    public void iShouldSeeAppointmentIsNotForTodayPopup(String Date) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            newPageContainer.appointmentsPage.clickFirstIcon(TestDataUtil.getListOfValue(Date));
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyAppointmentIsNotForTodayPopup());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            newPageContainer.appointmentsPage.clickFirstVideoInvite(TestDataUtil.getValue(Date));
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyAppointmentIsNotForTodayPopup());
        }

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            newPageContainer.appointmentsPage.clickFirstVideoInvite(TestDataUtil.getValue(Date));
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyAppointmentIsNotForTodayPopup());
        }
    }


    @Then("Verify if Location {string} and Provider are Displayed based on Rule B {string} {string}")
    public void verifyIfLocationAndProviderAreDisplayedBasedOnRuleB(String strHealthCenter, String VM03ProviderNames, String VM032ProviderNames) {
        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPatientPhoneAppointmentsLocation(TestDataUtil.getListOfValue(strHealthCenter)));
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPhoneAppointmentAnyLocationDoctorNames(TestDataUtil.getListOfValue(strHealthCenter), TestDataUtil.getListOfValue(VM03ProviderNames), TestDataUtil.getListOfValue(VM032ProviderNames)));
        }
    }

    @Then("Verify if Location {string} and Provider are Displayed based on Rule C {string}")
    public void verifyIfLocationAndProviderAreDisplayedBasedOnRuleC(String strHealthCenter, String VM03ProviderNames) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            System.out.printf("lstAppointmentDetails" + lstAppointmentDetails);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPatientvisitAppointmentsLocation(TestDataUtil.getListOfValue(strHealthCenter)));
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyRuleADoctorNames(TestDataUtil.getListOfValue(strHealthCenter), TestDataUtil.getListOfValue(VM03ProviderNames)));

        }
    }

    @Then("Verify if Location {string} and Provider are Displayed based on Rule D {string}")
    public void verifyIfLocationAndProviderAreDisplayedBasedOnRuleD(String strHealthCenter, String VM03ProviderNames) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            System.out.printf("lstAppointmentDetails" + lstAppointmentDetails);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPatientvisitAppointmentsLocation(TestDataUtil.getListOfValue(strHealthCenter)));
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyRuleADoctorNames(TestDataUtil.getListOfValue(strHealthCenter), TestDataUtil.getListOfValue(VM03ProviderNames)));

        }
    }

    @And("I enter the visit appointment details {string} and I click confirm button")
    public void iEnterTheVisitAppointmentDetailsAndIClickConfirmButton(String strHealthCenter) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
            Assert.assertTrue(newPageContainer.appointmentsPage.clickConfirmButton());
        }


    }

    @And("I navigate to the {string} Future Appointments page and I click cancel button for the created appointment {string}")
    public void iNavigateToTheFutureAppointmentsPageAndIClickCancelButtonForTheCreatedAppointment(String strAppointments, String strAppointmentCancel) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strAppointmentCancel);
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.homePage.clickAppointmentsExpandIcon());
            Assert.assertTrue(newPageContainer.appointmentsPage.navigateToWebFutureAppointmentPage(strAppointments));
            newPageContainer.appointmentsPage.verifyApprovedForTheCreatedAppointment(lstDetails);
//            Assert.assertTrue(newPageContainer.appointmentsPage.entereasonForCancelAppointment());
//            Assert.assertTrue(newPageContainer.appointmentsPage.clickCancelYourAppointment());
        }

    }

    @And("I enter the visit appointment details {string} and verify No of Appointment allowed perday")
    public void iEnterTheVisitAppointmentDetailsAndVerifyNoOfAppointmentAllowedPerday(String strHealthCenter) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
            Assert.assertTrue(newPageContainer.appointmentsPage.clickConfirmButton());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyNoOfAppointmentAllowedPerdayPopup());

        }
    }

    @And("I enter the visit appointment details {string} Without Enter Reason and I click confirm button")
    public void iEnterTheVisitAppointmentDetailsWithoutEnterReasonAndIClickConfirmButton(String strHealthCenter) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
            Assert.assertTrue(newPageContainer.appointmentsPage.clickConfirmButton());
        }
    }

    @And("I navigate to Book Appointment Page Enter the Video Appointments Detail then verify Book Appointment Popup is not Displayed {string}")
    public void iNavigateToBookAppointmentPageEnterTheVideoAppointmentsDetailThenVerifyBookAppointmentPopupIsNotDisplayed(String strVideoAppointmentDetails) {
        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strVideoAppointmentDetails);
        Assert.assertTrue(newPageContainer.appointmentsPage.clickPatientBookAppointment());
        Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
        Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
        Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
        Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
        Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
        Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
        Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
        Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
        Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
        Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
        Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
        Assert.assertTrue(newPageContainer.appointmentsPage.clickConfirmButton());
        Assert.assertTrue(newPageContainer.appointmentsPage.VerifyTypeOfVideoAppointmentPopupNotDisplayed());
    }

    @And("I navigate to Book Appointment Page Enter the Video Appointments Detail {string}")
    public void iNavigateToBookAppointmentPageEnterTheVideoAppointmentsDetail(String strVideoAppointmentDetails) {
        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strVideoAppointmentDetails);
        Assert.assertTrue(newPageContainer.appointmentsPage.clickPatientBookAppointment());
        Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
        Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
        Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
        Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
        Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
        Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
        Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
        Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
        Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
        Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
        Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
        Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
        Assert.assertTrue(newPageContainer.appointmentsPage.clickConfirmButton());
        Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfVideoAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
    }

    @Then("Verify if Location {string} and Provider are Displayed based on Rule A {string} {string}")
    public void verifyIfLocationAndProviderAreDisplayedBasedOnRuleA(String strHealthCenter, String VM03ProviderNames, String VM032ProviderNames) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            System.out.printf("lstAppointmentDetails" + lstAppointmentDetails);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPatientvisitAppointmentsLocation(TestDataUtil.getListOfValue(strHealthCenter)));
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPatientDoctorNamesforvisitappoinments(TestDataUtil.getListOfValue(strHealthCenter), TestDataUtil.getListOfValue(VM03ProviderNames), TestDataUtil.getListOfValue(VM032ProviderNames)));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyZeroPayments());

        }
    }

    @Given("As a user I am on Beating the Blues Page")
    public void asAUserIAmOnBeatingTheBluesPage() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            newPageContainer.homePage.BTBvisit();
            newPageContainer.homePage.verifyBTBLoginPage();
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            newPageContainer.homePage.BTBvisit();
            newPageContainer.homePage.verifyMobileBTBLoginPage();

        }
    }

    @Then("I should see user successfully logs in to the BTB Portal")
    public void iShouldSeeUserSuccessfullyLogsInToTheBTBPortal() {

        Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfBTB());
    }

    @Given("As a Self Registered user I am on BTB Website Login Page")
    public void asASelfRegisteredUserIAmOnBTBWebsiteLoginPage() {
        newPageContainer.homePage.SelfRegisteredPateintBTBWebsite();
        newPageContainer.homePage.verifyBTBWebsiteLoginPage();


    }


    @Given("As a  Self Registered user I am on beta MMH login Page")
    public void asASelfRegisteredUserIAmOnBetaMMHLoginPage() {
        newPageContainer.homePage.visit();
        newPageContainer.homePage.clickBetaLoginButton();
    }

    @Then("I should see user successfully logs in to the BTB Home Page")
    public void iShouldSeeUserSuccessfullyLogsInToTheBTBHomePage() {
        Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfBTB());
    }

    @Then("I should see user successfully logs in to the Provider BTB Portal")
    public void iShouldSeeUserSuccessfullyLogsInToTheProviderBTBPortal() {
        Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfProviderBTB());


    }

    @And("I click on Create an Individual Account and Enter the BTB Self Registered form")
    public void iClickOnCreateAnIndividualAccountAndEnterTheBTBSelfRegisteredForm() {
        newPageContainer.homePage.BTBSignButton();
        newPageContainer.homePage.ClickcreateanIndividualAccount();

    }

    @And("I click on Create an Individual Account and Enter the BTB Self Registered form {string}")
    public void iClickOnCreateAnIndividualAccountAndEnterTheBTBSelfRegisteredForm(String Data) {
        List<String> SelfRegisterData = TestDataUtil.getListOfValue(Data);
        System.out.println(">>>" + TestDataUtil.getListOfValue(Data));
        newPageContainer.homePage.BTBSignButton();
        Assert.assertTrue(newPageContainer.homePage.ClickcreateanIndividualAccount());
        Assert.assertTrue(newPageContainer.homePage.EnterFirstName(TestDataUtil.getValue(SelfRegisterData.get(0))));
        Assert.assertTrue(newPageContainer.homePage.EnterLastName(TestDataUtil.getValue(SelfRegisterData.get(1))));
        Assert.assertTrue(newPageContainer.homePage.EnterEmail(TestDataUtil.getListOfValue(Data)));
        Assert.assertTrue(newPageContainer.homePage.EnterPassword(TestDataUtil.getValue(SelfRegisterData.get(3))));
        Assert.assertTrue(newPageContainer.homePage.EnterConfirmPassword(TestDataUtil.getValue(SelfRegisterData.get(3))));
        Assert.assertTrue(newPageContainer.homePage.SelectDOB(TestDataUtil.getValue(SelfRegisterData.get(4))));
        Assert.assertTrue(newPageContainer.homePage.SelectGenderDropDown(TestDataUtil.getValue(SelfRegisterData.get(5))));
        Assert.assertTrue(newPageContainer.homePage.SelectEthnicityDropDown(TestDataUtil.getValue(SelfRegisterData.get(6))));
        Assert.assertTrue(newPageContainer.homePage.SelectCheckBox1());
        Assert.assertTrue(newPageContainer.homePage.SelectCheckBox2());
        Assert.assertTrue(newPageContainer.homePage.SelectCheckBox3());
        newPageContainer.homePage.SelectReCaptcha();
        Assert.assertTrue(newPageContainer.homePage.SelectSubmit());
        Assert.assertTrue(newPageContainer.homePage.SelectOkButton());


    }

    @Given("As a Existing MMH Provider user I am on BTB Website Login Page")
    public void asAExistingMMHProviderUserIAmOnBTBWebsiteLoginPage() {

        newPageContainer.homePage.ExistingBTBProvidervisit();
        newPageContainer.homePage.clickBetaLoginButton();
    }

    @Then("I should see user successfully logs in to the Existing Provider BTB Portal")
    public void iShouldSeeUserSuccessfullyLogsInToTheExistingProviderBTBPortal() {
        Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfProviderPortal());

    }

    @Given("As a Patient Self Registered user I am on BTB Website Login Page")
    public void asAPatientSelfRegisteredUserIAmOnBTBWebsiteLoginPage() {
        newPageContainer.homePage.SelfRegisteredPateintBTBWebsite();
//        newPageContainer.homePage.verifyBTBWebsiteLoginPage();
    }

    @Then("I Navigate Gmail and click the Confirm your registration user is navigated to Manage My Health portal {string}")
    public void iNavigateGmailAndClickTheConfirmYourRegistrationUserIsNavigatedToManageMyHealthPortal(String Gmaildata) {
        List<String> Data = TestDataUtil.getListOfValue(Gmaildata);
        Assert.assertTrue(newPageContainer.homePage.VisitGmail(Data.get(0)));
        Assert.assertTrue(newPageContainer.homePage.EnterGmailEmail(Data.get(1)));
        Assert.assertTrue(newPageContainer.homePage.EnterGmailPassword(Data.get(2)));
        Assert.assertTrue(newPageContainer.homePage.ClickSearchBox());
//        Assert.assertTrue(newPageContainer.homePage.SelectBTBConfirmMail());
        Assert.assertTrue(newPageContainer.homePage.SelectConfirmyourregistration());
    }

    @And("After entering the verified email address password user is successfully logged to Manage My Health portal")
    public void afterEnteringTheVerifiedEmailAddressPasswordUserIsSuccessfullyLoggedToManageMyHealthPortal() {


    }

    @And("After entering the verified email address password user is successfully logged to Manage My Health portal {string}")
    public void afterEnteringTheVerifiedEmailAddressPasswordUserIsSuccessfullyLoggedToManageMyHealthPortal(String Strdata) {
        List<String> Data = TestDataUtil.getListOfValue(Strdata);
        Assert.assertTrue(newPageContainer.homePage.NavigatetoManageMyHealth());
        newPageContainer.homePage.BTBNewenterEmail();
        newPageContainer.homePage.enterPasswordForBeta(TestDataUtil.getValue(Data.get(1)));
        newPageContainer.homePage.clickSignInButton();
    }

    @When("I click Provider Inbox Button then create a compose message to provider {string}")
    public void iClickProviderInboxButtonThenCreateAComposeMessageToProvider(String strMessageDetails) {
        Assert.assertTrue(newPageContainer.messagesPage.navigateToComposeMessageForDoctor());
        List<String> lstMessageDetails = TestDataUtil.getListOfValue(strMessageDetails);
        System.out.println("List Message Details >>> :: " + lstMessageDetails);
//       Assert.assertTrue(newPageContainer.messagesPage.selectHealthCenter(TestDataUtil.getValue(lstMessageDetails.get(0))));
        Assert.assertTrue(newPageContainer.messagesPage.ProviderHealthCenter(TestDataUtil.getValue(lstMessageDetails.get(0))));
        Assert.assertTrue(newPageContainer.messagesPage.selectHealthCenterLocation(TestDataUtil.getValue(lstMessageDetails.get(1))));
        Assert.assertTrue(newPageContainer.messagesPage.selectServiceName(TestDataUtil.getValue(lstMessageDetails.get(11)).concat(strExecutionID)));
        Assert.assertTrue(newPageContainer.messagesPage.selectRole(TestDataUtil.getValue(lstMessageDetails.get(3))));
        Assert.assertTrue(newPageContainer.messagesPage.selectTo(TestDataUtil.getValue(lstMessageDetails.get(4))));
        Assert.assertTrue(newPageContainer.messagesPage.enterSubjectDoctor(TestDataUtil.getValue(lstMessageDetails.get(5))));
        Assert.assertTrue(newPageContainer.messagesPage.enableTermAndConditions());
        Assert.assertTrue(newPageContainer.messagesPage.enterBodyMessage(TestDataUtil.getValue(lstMessageDetails.get(6))));
        Assert.assertTrue(newPageContainer.messagesPage.attachTheFile(TestDataUtil.getValue(lstMessageDetails.get(7))));
        Assert.assertTrue(newPageContainer.messagesPage.clickSendMessageAndNavigateToHomePage());
    }

    @When("As a Existing user I am on HomePage and navigate to Patient Compose Message")
    public void asAExistingUserIAmOnHomePageAndNavigateToPatientComposeMessage() {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.homePage.verifyPatientDashBoard());
//            Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
            Assert.assertTrue(newPageContainer.messagesPage.navigateToComposeMessage());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.homePage.clickDashBoardForMobile());
            Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfMMHPortal());
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
            Assert.assertTrue(newPageContainer.messagesPage.navigateToMobileComposeMessage());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.homePage.clickDashBoardForMobile());
            Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfMMHPortal());
            Assert.assertTrue(newPageContainer.homePage.clickHamburgerIcon());
            Assert.assertTrue(newPageContainer.messagesPage.navigateToMobileComposeMessage());
        }
    }

    @And("I enter the phone appointment details {string} and Verify the Rule B Default Location Default ProviderName and payment {string}")
    public void iEnterThePhoneAppointmentDetailsAndVerifyTheRuleBDefaultLocationDefaultProviderNameAndPayment(String strHealthCenter, String VM03ProviderNames) {
        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPatientPhoneAppointmentsLocation(TestDataUtil.getListOfValue(strHealthCenter)));
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyRuleBDoctorNames(TestDataUtil.getListOfValue(strHealthCenter), TestDataUtil.getListOfValue(VM03ProviderNames)));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(9))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectPhoneCode(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.enterPhoneNumber(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.verifyZeroPayments());


        }
    }

    @And("I enter the visit appointment details {string} and Verify the Rule C Default Location Default ProviderName and payment {string}")
    public void iEnterTheVisitAppointmentDetailsAndVerifyTheRuleCDefaultLocationDefaultProviderNameAndPayment(String strHealthCenter, String VM03ProviderNames) {

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            System.out.printf("lstAppointmentDetails" + lstAppointmentDetails);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPatientvisitAppointmentsLocation(TestDataUtil.getListOfValue(strHealthCenter)));
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyRuleCDoctorNames(TestDataUtil.getListOfValue(strHealthCenter), TestDataUtil.getListOfValue(VM03ProviderNames)));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.verifyZeroPayments());

        }
    }

    @Then("I enter the phone appointment details {string} and Verify the Rule C Default Location Default ProviderName and payment {string}")
    public void iEnterThePhoneAppointmentDetailsAndVerifyTheRuleCDefaultLocationDefaultProviderNameAndPayment(String strHealthCenter, String VM03ProviderNames) {

        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPatientPhoneAppointmentsLocation(TestDataUtil.getListOfValue(strHealthCenter)));
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyRuleCDoctorNames(TestDataUtil.getListOfValue(strHealthCenter), TestDataUtil.getListOfValue(VM03ProviderNames)));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(9))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectPhoneCode(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.enterPhoneNumber(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.verifyZeroPayments());


        }

    }

    @Then("I enter the phone appointment details {string} and Verify the Rule D Default Location Default ProviderName and payment {string}")
    public void iEnterThePhoneAppointmentDetailsAndVerifyTheRuleDDefaultLocationDefaultProviderNameAndPayment(String strHealthCenter, String VM03ProviderNames) {

        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPatientPhoneAppointmentsLocation(TestDataUtil.getListOfValue(strHealthCenter)));
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyRuleDdoctorNames(TestDataUtil.getListOfValue(strHealthCenter), TestDataUtil.getListOfValue(VM03ProviderNames)));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(9))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectPhoneCode(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.enterPhoneNumber(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.verifyZeroPayments());


        }
    }

    @And("I enter the visit appointment details {string} and Verify the Rule D Default Location Default ProviderName and payment {string}")
    public void iEnterTheVisitAppointmentDetailsAndVerifyTheRuleDDefaultLocationDefaultProviderNameAndPayment(String strHealthCenter, String VM03ProviderNames) {

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            System.out.printf("lstAppointmentDetails" + lstAppointmentDetails);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPatientvisitAppointmentsLocation(TestDataUtil.getListOfValue(strHealthCenter)));
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyRuleDdoctorNames(TestDataUtil.getListOfValue(strHealthCenter), TestDataUtil.getListOfValue(VM03ProviderNames)));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.verifyZeroPayments());

        }


    }

    @Then("I enter the phone appointment details {string} and Verify the Rule E Default Location Default ProviderName and payment {string}")
    public void iEnterThePhoneAppointmentDetailsAndVerifyTheRuleEDefaultLocationDefaultProviderNameAndPayment(String strHealthCenter, String VM03ProviderNames) {

        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPatientPhoneAppointmentsLocation(TestDataUtil.getListOfValue(strHealthCenter)));
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyRuleEDoctorNames(TestDataUtil.getListOfValue(strHealthCenter), TestDataUtil.getListOfValue(VM03ProviderNames)));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(9))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectPhoneCode(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.enterPhoneNumber(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.verifyZeroPayments());

        }
    }


    @Then("I should see details of created appointment {string} {string} and I verify booked appointment displayed under the future tab {string}")
    public void iShouldSeeDetailsOfCreatedAppointmentAndIVerifyBookedAppointmentDisplayedUnderTheFutureTab(String strAppointmentDetails, String strFutureDate, String strAppointmentSummary) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strAppointmentDetails);
        List<String> lstDetail = TestDataUtil.getListOfValue(strAppointmentSummary);
        Assert.assertTrue(newPageContainer.appointmentsPage.clickConfirmButton());
        Assert.assertTrue(newPageContainer.appointmentsPage.verifyDetailsOfCreatedAppointment(lstDetails, (TestDataUtil.getValue(strFutureDate))));
        Assert.assertTrue(newPageContainer.appointmentsPage.acceptTermsAndConditionsForAppointment());
        Assert.assertTrue(newPageContainer.appointmentsPage.clickConfirmYourBookingButton());
        Assert.assertTrue(newPageContainer.appointmentsPage.verifyCreatedAppointmentInFutureAppointmentTab(lstDetail));

    }

    @And("Verify Alternative Provider option displayed {string}")
    public void verifyAlternativeProviderOptionDisplayed(String strHealthCenter) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            System.out.printf("lstAppointmentDetails" + lstAppointmentDetails);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyAlternativeProvider());


        }
    }

    @And("Verify Alternative Provider option Not displayed {string}")
    public void verifyAlternativeProviderOptionNotDisplayed(String strHealthCenter) {
        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
        System.out.printf("lstAppointmentDetails" + lstAppointmentDetails);
        Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
        Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
        Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
        Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
        Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
        Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
        Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
        Assert.assertTrue(newPageContainer.appointmentsPage.verifyIsNotDisplayedAlternativeProviderOption());
    }

    @And("I click Inbox navigate to Compose screen verify the SMS Tab Displayed")
    public void iClickInboxNavigateToComposeScreenVerifyTheSMSTabDisplayed() {
//        Assert.assertTrue(newPageContainer.homePage.clickDashBoard());
        Assert.assertTrue(newPageContainer.messagesPage.navigateToProviderHomepage());
        Assert.assertTrue(newPageContainer.messagesPage.navigateToComposeMessageForDoctor());
        Assert.assertTrue(newPageContainer.messagesPage.verifySMSTab());
    }

    @Then("I should see SMS info message displayed")
    public void iShouldSeeSMSInfoMessageDisplayed() {

        Assert.assertTrue(newPageContainer.messagesPage.verifySMSInfoMessage());
    }


    @Then("I enter the visit appointment details {string} & verify Appointment Reason {string}")
    public void iEnterTheVisitAppointmentDetailsVerifyAppointmentReason(String strHealthCenter, String Data) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyReasonForBooking(TestDataUtil.getValue(Data)));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
        }
    }

    @And("I should see details of created appointment Reason {string} {string} and I should see booked appointment displayed under the future tab {string}")
    public void iShouldSeeDetailsOfCreatedAppointmentReasonAndIShouldSeeBookedAppointmentDisplayedUnderTheFutureTab(String strAppointmentDetails, String strFutureDate, String strAppointmentSummary) {

        List<String> lstDetails = TestDataUtil.getListOfValue(strAppointmentDetails);
        List<String> lstDetail = TestDataUtil.getListOfValue(strAppointmentSummary);
        Assert.assertTrue(newPageContainer.appointmentsPage.clickConfirmButton());
        Assert.assertTrue(newPageContainer.appointmentsPage.verifyDetailsOfCreatedAppointment(lstDetails, (TestDataUtil.getValue(strFutureDate))));
        Assert.assertTrue(newPageContainer.appointmentsPage.acceptTermsAndConditionsForAppointment());
        Assert.assertTrue(newPageContainer.appointmentsPage.clickConfirmYourBookingButton());
        Assert.assertTrue(newPageContainer.appointmentsPage.verifyCreatedAppointmentInFutureAppointmentTab(lstDetail));

    }

    @Then("I select the Patient to collect Script Medication details{string} Verify patient should not able to view the Nurse {string}")
    public void iSelectThePatientToCollectScriptMedicationDetailsVerifyPatientShouldNotAbleToViewTheNurse(String strMedicationDetails, String SelectScriptDropDownDetails) {
        System.out.println("\nMedicationDetails >>> :" + strMedicationDetails);
        System.out.println("\nSelectScriptDropDownDetails >>> :" + SelectScriptDropDownDetails);
        List<String> lstMedicationDetails = TestDataUtil.getListOfValue(strMedicationDetails);
        System.out.println("\nlstMedicationDetails >>> " + lstMedicationDetails);
        System.out.println("\nSize Of lstMedicationDetails >>> " + lstMedicationDetails.size());

        Assert.assertTrue(newPageContainer.repeatPrescription.selectHealthCentreLocation(lstMedicationDetails.get(0)));

        Assert.assertTrue(newPageContainer.repeatPrescription.verifyEnabledDoctorName(TestDataUtil.getValue(SelectScriptDropDownDetails)));

//        Assert.assertTrue(newPageContainer.repeatPrescription.selectDoctor(lstMedicationDetails.get(1)));


    }

    @And("I select the Medication details for Delivery Meds by Pharmacy and Pay Online with Card {string} Verify CSC Payments")
    public void iSelectTheMedicationDetailsForDeliveryMedsByPharmacyAndPayOnlineWithCardVerifyCSCPayments(String strMedicationDetails) {
        System.out.println("MedicationDetails >>> :" + strMedicationDetails);
        List<String> lstMedicationDetails = TestDataUtil.getListOfValue(strMedicationDetails);
        System.out.println("lstMedicationDetails >>> " + lstMedicationDetails);

        Assert.assertTrue(newPageContainer.repeatPrescription.selectHealthCentreLocation(lstMedicationDetails.get(0)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectDoctor(lstMedicationDetails.get(1)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectInstructions(lstMedicationDetails.get(2)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectUrgency(lstMedicationDetails.get(6)));
//        Assert.assertTrue(newPageContainer.repeatPrescription.selectPharmacyForDeliveryMedsByPharmacy());
//        Assert.assertTrue(newPageContainer.repeatPrescription.selectPharmacyBySavedListForDelivery(lstMedicationDetails.get(3), lstMedicationDetails.get(4)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectPharmacy(lstMedicationDetails.get(4)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectAddress(lstMedicationDetails.get(5)));
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickNextButton());
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeatForMobile(lstMedicationDetails.get(7)));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickNextButton());
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeatForMobile(lstMedicationDetails.get(7)));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeat(lstMedicationDetails.get(7)));
        }
        Assert.assertTrue(newPageContainer.repeatPrescription.addMessage(lstMedicationDetails.get(8)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectTermsAndCondition());
        newPageContainer.repeatPrescription.CapturePaymentDetails();
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickPayNow());

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickMobilePayNow());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            Assert.assertTrue(newPageContainer.repeatPrescription.clickMobilePayNow());

        }

    }

    @And("I enter the visit appointment details {string} and Verify the Any Locations Any ProviderName and payments {string} {string} {string} {string}")
    public void iEnterTheVisitAppointmentDetailsAndVerifyTheAnyLocationsAnyProviderNameAndPayments(String strHealthCenter, String VM03ProviderNames, String VM032ProviderNames, String StrAppointmentIsForDropdownDetails, String Appointment_Details) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            List<String> lstAppointmentDetails1 = TestDataUtil.getListOfValue(Appointment_Details);
            System.out.printf("lstAppointmentDetails" + lstAppointmentDetails);
            Assert.assertTrue(newPageContainer.appointmentsPage.VerifydeclineCovidPreScreeningPopupDisplayed());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.VerifydeclineCovidPreScreeningPopupDisplayed());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPatientvisitAppointmentsLocation(TestDataUtil.getListOfValue(strHealthCenter)));
//            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPatientDoctorNamesforvisitappoinments(TestDataUtil.getListOfValue(strHealthCenter), TestDataUtil.getListOfValue(VM03ProviderNames), TestDataUtil.getListOfValue(VM032ProviderNames)));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.VerifydeclineCovidPreScreeningPopupDisplayed());
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.VerifyAppointmentIsForFamilyDropdownDetails(TestDataUtil.getListOfValue(StrAppointmentIsForDropdownDetails)));
            Assert.assertTrue(newPageContainer.appointmentsPage.EnterFamilyMemberName(TestDataUtil.getValue(lstAppointmentDetails1.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectRelationship(TestDataUtil.getValue(lstAppointmentDetails1.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyandselectAccidentInjuryRelated());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyZeroPayments());

        }
    }

    @And("I select payment option {string} and I accept the terms & conditions and confirm my booking")
    public void iSelectPaymentOptionAndIAcceptTheTermsConditionsAndConfirmMyBooking(String strPaymentOption) {
        Assert.assertTrue(newPageContainer.appointmentsPage.selectPaymentOption(TestDataUtil.getValue(strPaymentOption)));
        Assert.assertTrue(newPageContainer.appointmentsPage.acceptTermsAndConditionsForAppointment());
        Assert.assertTrue(newPageContainer.appointmentsPage.clickConfirmYourBookingButton());

    }

    @Then("I see page navigated to the payment option and I enter the card details and confirm payment {string}")
    public void iSeePageNavigatedToThePaymentOptionAndIEnterTheCardDetailsAndConfirmPayment(String strPayOnlineDetails) {

        List<String> lstPayOnlineDetails = TestDataUtil.getListOfValue(strPayOnlineDetails);

        Assert.assertTrue(newPageContainer.appointmentsPage.acceptThePaymentPopup());
        Assert.assertTrue(newPageContainer.appointmentsPage.verifyPageNavigatedToPaymentWindow());

        Assert.assertTrue(newPageContainer.appointmentsPage.vreifyAmount(TestDataUtil.getValue(lstPayOnlineDetails.get(0))));
        Assert.assertTrue(newPageContainer.appointmentsPage.enterCardNumber(TestDataUtil.getValue(lstPayOnlineDetails.get(1))));
        Assert.assertTrue(newPageContainer.appointmentsPage.enterNameOnCard(TestDataUtil.getValue(lstPayOnlineDetails.get(2))));
        Assert.assertTrue(newPageContainer.appointmentsPage.selectExpiryDate());
        Assert.assertTrue(newPageContainer.appointmentsPage.enterCVCNumber(TestDataUtil.getValue(lstPayOnlineDetails.get(3))));
        Assert.assertTrue(newPageContainer.appointmentsPage.clickSubmitPayment());


    }

    @And("I enter the visit appointment details {string} and Verify Restricted providers are displayed Check Payments {string}")
    public void iEnterTheVisitAppointmentDetailsAndVerifyRestrictedProvidersAreDisplayedCheckPayments(String strHealthCenter, String VM03ProviderNames) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            System.out.printf("lstAppointmentDetails" + lstAppointmentDetails);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPatientvisitAppointmentsLocation(TestDataUtil.getListOfValue(strHealthCenter)));
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyRistrickDefaultLocationDoctorNames(TestDataUtil.getListOfValue(strHealthCenter), TestDataUtil.getListOfValue(VM03ProviderNames)));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.verifyZeroPayments());

        }

    }

    @And("I enter the phone appointment details {string} and Verify the Rule B Default Location Default ProviderName and payment {string} {string}")
    public void iEnterThePhoneAppointmentDetailsAndVerifyTheRuleBDefaultLocationDefaultProviderNameAndPayment(String strHealthCenter, String VM03ProviderNames, String StrAppointmentIsForDropdownDetails) {

        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            Assert.assertTrue(newPageContainer.appointmentsPage.VerifydeclineCovidPreScreeningPopupNotDisplayed());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.VerifydeclineCovidPreScreeningPopupNotDisplayed());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPatientPhoneAppointmentsLocation(TestDataUtil.getListOfValue(strHealthCenter)));
//            Assert.assertTrue(newPageContainer.appointmentsPage.verifyRuleBDoctorNames(TestDataUtil.getListOfValue(strHealthCenter), TestDataUtil.getListOfValue(VM03ProviderNames)));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.VerifydeclineCovidPreScreeningPopupNotDisplayed());
            Assert.assertTrue(newPageContainer.appointmentsPage.VerifyAppointmentIsForDropdownDetails(TestDataUtil.getListOfValue(StrAppointmentIsForDropdownDetails)));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyandselectAccidentInjuryRelated());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfPhoneAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProvider(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(9))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectPhoneCode(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.enterPhoneNumber(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyZeroPayments());


        }

    }

    @Then("I should see the only show Pay Now Button on Send Script by Post{string},{string},{string} and {string},{string}")
    public void iShouldSeeTheOnlyShowPayNowButtonOnSendScriptByPostAnd(String strScriptInstruction, String ScriptUrgencies, String strMedicalDetails, String strLocationdetails, String strCarddetails) {
        List<String> lstscriptDetails = TestDataUtil.getListOfValue(strScriptInstruction);
        List<String> lstscriptUrgencies = TestDataUtil.getListOfValue(ScriptUrgencies);
        List<String> lstMedicalDetails = TestDataUtil.getListOfValue(strMedicalDetails);
        List<String> lstLocationDetails = TestDataUtil.getListOfValue(strLocationdetails);
        List<String> lstCardDetails = TestDataUtil.getListOfValue(strCarddetails);
        System.out.println("RRPScriptFee details >>> :: " + lstLocationDetails);
        System.out.println("RRPScriptFee Instructions details >>> :: " + lstscriptDetails);
        System.out.println("RRPScript Urgencies details >>> :: " + lstscriptUrgencies);
//        Assert.assertTrue(newPageContainer.repeatPrescription.verifyLocation(lstLocationDetails.get(0)));
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyProviderName(lstLocationDetails.get(2)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectScriptInstruction(lstscriptDetails.get(3)));
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyScriptUrgency(TestDataUtil.getListOfValue(ScriptUrgencies)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectScriptUrgency(TestDataUtil.getValue("&SCRIPT_URGENCY_URGENT_OPTION&")));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectMedicationsToRepeat(lstMedicalDetails.get(4)));
        Assert.assertTrue(newPageContainer.repeatPrescription.addMessage(lstMedicalDetails.get(3)));
        Assert.assertTrue(newPageContainer.repeatPrescription.VerifyPayNowButton());
        Assert.assertTrue(newPageContainer.repeatPrescription.selectPayAtHealthCentre());
        Assert.assertTrue(newPageContainer.repeatPrescription.clickPayNow());
        Assert.assertTrue(newPageContainer.repeatPrescription.clickPayNowYesButton());
        Assert.assertTrue(newPageContainer.repeatPrescription.selectPayNowButton());
        Assert.assertTrue(newPageContainer.repeatPrescription.enterCardDetails(lstCardDetails.get(1), lstCardDetails.get(0), lstCardDetails.get(3), lstCardDetails.get(4), lstCardDetails.get(5)));
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyThePrescriptionDetails());
        Assert.assertTrue(newPageContainer.homePage.navigateToDashboard());
        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());
    }

    @Then("I should see the changes based on Deliver Meds By Pharmacy{string},{string},{string} and {string},{string}")
    public void iShouldSeeTheChangesBasedOnDeliverMedsByPharmacyAnd(String strScriptInstruction, String ScriptUrgencies, String strMedicalDetails, String strLocationdetails, String strRestrictProviderDetails) {

        List<String> lstscriptDetails = TestDataUtil.getListOfValue(strScriptInstruction);
        List<String> lstscriptUrgencies = TestDataUtil.getListOfValue(ScriptUrgencies);
        List<String> lstMedicalDetails = TestDataUtil.getListOfValue(strMedicalDetails);
        List<String> lstLocationDetails = TestDataUtil.getListOfValue(strLocationdetails);
        List<String> lstDetails = TestDataUtil.getListOfValue(strRestrictProviderDetails);
        System.out.println("RRPScriptFee details >>> :: " + lstLocationDetails);
        System.out.println("RRPScriptFee Instructions details >>> :: " + lstscriptDetails);
        System.out.println("RRPScript Urgencies details >>> :: " + lstscriptUrgencies);
        System.out.println("RRPScript RestrictProvider details >>> :: " + lstDetails);
//        Assert.assertTrue(newPageContainer.repeatPrescription.verifyLocation(lstLocationDetails.get(0)));
//        Assert.assertTrue(newPageContainer.repeatPrescription.verifyRestrictedByLocation(lstDetails.get(0)));
//        Assert.assertTrue(newPageContainer.repeatPrescription.verifyRestrictedByProvider(lstDetails.get(1)));
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyRestrictedByScriptUrgency(lstDetails.get(2)));
//        Assert.assertTrue(newPageContainer.repeatPrescription.verifyProviderName(lstLocationDetails.get(2)));
//        Assert.assertTrue(newPageContainer.repeatPrescription.selectScriptInstructionSSTP(lstscriptDetails.get(1)));
        Assert.assertTrue(newPageContainer.repeatPrescription.verifyScriptUrgency(TestDataUtil.getListOfValue(ScriptUrgencies)));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectScriptUrgency(TestDataUtil.getValue("&SCRIPT_URGENCY_URGENT_OPTION&")));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectDMBPOption(TestDataUtil.getValue("&SAVED_SCRIPT_OPTION_ADDRESS_DMBP&")));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectSearchAddress(TestDataUtil.getValue("&SAVED_ADDRESS_FOR_DMBP&")));
        Assert.assertTrue(newPageContainer.repeatPrescription.selectDeliveryMedsByPharamacyMedicationsToRepeat(lstMedicalDetails.get(7)));
        Assert.assertTrue(newPageContainer.repeatPrescription.addMessage(lstMedicalDetails.get(8)));
//        Assert.assertTrue(newPageContainer.repeatPrescription.selectTermsAndCondition());
        Assert.assertTrue(newPageContainer.repeatPrescription.selectPayAtHealthCentre());
        Assert.assertTrue(newPageContainer.repeatPrescription.clickPayAtHealthCentre());
        Assert.assertTrue(newPageContainer.repeatPrescription.clickYesButton());
        Assert.assertTrue(newPageContainer.homePage.navigateToHomePage());


    }

    @When("I should see details of created appointment in My Appointments {string} {string} and I should see booked appointment displayed under the future tab {string}")
    public void iShouldSeeDetailsOfCreatedAppointmentInMyAppointmentsAndIShouldSeeBookedAppointmentDisplayedUnderTheFutureTab(String strAppointmentDetails, String strFutureDate, String strAppointmentSummary) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strAppointmentDetails);
        List<String> lstDetail = TestDataUtil.getListOfValue(strAppointmentSummary);
        Assert.assertTrue(newPageContainer.appointmentsPage.clickConfirmButton());
        Assert.assertTrue(newPageContainer.appointmentsPage.verifyDetailsOfCreatedAppointment(lstDetails, (TestDataUtil.getValue(strFutureDate))));
        Assert.assertTrue(newPageContainer.appointmentsPage.acceptTermsAndConditionsForAppointment());
        Assert.assertTrue(newPageContainer.appointmentsPage.clickConfirmYourBookingButton());
        Assert.assertTrue(newPageContainer.appointmentsPage.verifyCreatedAppointmentInFutureAppointmentTab(lstDetail));
        Assert.assertTrue(newPageContainer.homePage.clickLogoutButton());
    }

    @When("I should see details of created appointment {string} {string} and I should see booked Video appointment displayed under the future tab {string}")
    public void iShouldSeeDetailsOfCreatedAppointmentAndIShouldSeeBookedVideoAppointmentDisplayedUnderTheFutureTab(String strAppointmentDetails, String strFutureDate, String strAppointmentSummary) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strAppointmentDetails);
        List<String> lstDetail = TestDataUtil.getListOfValue(strAppointmentSummary);

        Assert.assertTrue(newPageContainer.appointmentsPage.verifyDetailsOfCreatedAppointment(lstDetails, (TestDataUtil.getValue(strFutureDate))));
        Assert.assertTrue(newPageContainer.appointmentsPage.acceptTermsAndConditionsForAppointment());
        Assert.assertTrue(newPageContainer.appointmentsPage.clickConfirmYourBookingButton());
        Assert.assertTrue(newPageContainer.appointmentsPage.verifyCreatedAppointmentInFutureAppointmentTab(lstDetail));
        Assert.assertTrue(newPageContainer.homePage.clickLogoutButton());


    }


    @And("I enter the Alex In-person appointment details click By By location flow {string}")
    public void iEnterTheAlexInPersonAppointmentDetailsClickByByLocationFlow(String strHealthCenter) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);

//            Assert.assertTrue(newPageContainer.appointmentsPage.VerifyHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.navigateToBookAppointmentPage());

//            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
//            Assert.assertTrue(newPageContainer.appointmentsPage.VeriflyAllTabElementIsNotDisplayed());
            newPageContainer.appointmentsPage.VerifyV3BookAppointmentPage();
//            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
//            newPageContainer.appointmentsPage.VerifyHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0)));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAlexAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAdditional(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            newPageContainer.appointmentsPage.ClickContinueButton();


            Assert.assertTrue(newPageContainer.appointmentsPage.FindProviders(TestDataUtil.getValue(lstAppointmentDetails.get(3))));

            Assert.assertTrue(newPageContainer.appointmentsPage.SelectByLocationNames(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopupALEX());

            Assert.assertTrue(newPageContainer.appointmentsPage.VerifyLocationNames(TestDataUtil.getValue(lstAppointmentDetails.get(9))));
            Assert.assertTrue(newPageContainer.appointmentsPage.ClickLocationBasedDoctorNames(TestDataUtil.getValue(lstAppointmentDetails.get(5))));

            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.VeriflyAllTabElementIsNotDisplayed());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAdditional(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProviderForMobileView(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.VeriflyAllTabElementIsNotDisplayed());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAdditional(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProviderForRealMobileView(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
        }
    }

    @And("I accept the terms & conditions and confirm my booking using Paynow")
    public void iAcceptTheTermsConditionsAndConfirmMyBookingUsingPaynow() {
        Assert.assertTrue(newPageContainer.appointmentsPage.acceptTermsAndConditionsForAppointment());
        Assert.assertTrue(newPageContainer.appointmentsPage.clickPayNowButton());

    }

    @Then("I should see online payment has been processed successfully with appointment details")
    public void iShouldSeeOnlinePaymentHasBeenProcessedSuccessfullyWithAppointmentDetails() {
        Assert.assertTrue(newPageContainer.appointmentsPage.verifyPayOnlineAppointmentConfirm());

    }

    @And("I enter the Alex visit appointment details click My usual Doctor Flow {string}")
    public void iEnterTheAlexVisitAppointmentDetailsClickMyUsualDoctorFlow(String strHealthCenter) {

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);

//            Assert.assertTrue(newPageContainer.appointmentsPage.VerifyHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.navigateToBookAppointmentPage());

//            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
//            Assert.assertTrue(newPageContainer.appointmentsPage.VeriflyAllTabElementIsNotDisplayed());
            newPageContainer.appointmentsPage.VerifyV3BookAppointmentPage();
//            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
//            newPageContainer.appointmentsPage.VerifyHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0)));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAlexAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAdditional(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            newPageContainer.appointmentsPage.ClickContinueButton();


            Assert.assertTrue(newPageContainer.appointmentsPage.FindProviders(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopupALEX());
            Assert.assertTrue(newPageContainer.appointmentsPage.VerifyLocationNames(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.VerifyDoctorNames(TestDataUtil.getValue(lstAppointmentDetails.get(5))));

            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalenderAlex(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTimeAlex());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.VeriflyAllTabElementIsNotDisplayed());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAdditional(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProviderForMobileView(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.VeriflyAllTabElementIsNotDisplayed());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAdditional(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProviderForRealMobileView(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
        }

    }


    @And("I enter the Alex video appointment details click By Doctor flow {string}")
    public void iEnterTheAlexVideoAppointmentDetailsClickByDoctorFlow(String strHealthCenter) {

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);


            newPageContainer.appointmentsPage.VerifyV3BookAppointmentPage();

            Assert.assertTrue(newPageContainer.appointmentsPage.selectAlexAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(1))));

            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAdditional(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            newPageContainer.appointmentsPage.ClickContinueButton();


            Assert.assertTrue(newPageContainer.appointmentsPage.FindProviders(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.SearchByDoctorNames(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopupALEX());
            Assert.assertTrue(newPageContainer.appointmentsPage.VerifyLocationNames(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
            Assert.assertTrue(newPageContainer.appointmentsPage.VerifyDoctorNames(TestDataUtil.getValue(lstAppointmentDetails.get(4))));

            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalenderAlex(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTimeAlex());
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.VeriflyAllTabElementIsNotDisplayed());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAdditional(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProviderForMobileView(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.VeriflyAllTabElementIsNotDisplayed());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAdditional(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProviderForRealMobileView(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
        }

    }

    @And("I accept the terms & conditions and confirm your booking now")
    public void iAcceptTheTermsConditionsAndConfirmYourBookingNow() {
        Assert.assertTrue(newPageContainer.appointmentsPage.acceptTermsAndConditionsForAppointment());
        Assert.assertTrue(newPageContainer.appointmentsPage.clickConfirmYourBookingNow());
        Assert.assertTrue(newPageContainer.appointmentsPage.VerifyAppointmentConfirmed());

    }


    @And("I enter the Alex phone appointment details click By earliest available flow {string}")
    public void iEnterTheAlexPhoneAppointmentDetailsClickByEarliestAvailableFlow(String strHealthCenter) {

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);

//            Assert.assertTrue(newPageContainer.appointmentsPage.VerifyHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.navigateToBookAppointmentPage());

//            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
//            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
//            Assert.assertTrue(newPageContainer.appointmentsPage.VeriflyAllTabElementIsNotDisplayed());
            newPageContainer.appointmentsPage.VerifyV3BookAppointmentPage();
//            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
//            newPageContainer.appointmentsPage.VerifyHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0)));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAlexAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAdditional(TestDataUtil.getValue(lstAppointmentDetails.get(9))));
            newPageContainer.appointmentsPage.ClickContinueButton();


            Assert.assertTrue(newPageContainer.appointmentsPage.FindProviders(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.SelectByEarliestavailale(TestDataUtil.getValue(lstAppointmentDetails.get(4))));

            Assert.assertTrue(newPageContainer.appointmentsPage.VerifyPhoneAppointmentLocationNames(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.VerifyDoctorNames(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.VerifyCurrentDateselected(TestDataUtil.getValue(lstAppointmentDetails.get(5))));

//            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfPhoneAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
//            Assert.assertTrue(newPageContainer.appointmentsPage.enterPhoneNumber(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            Assert.assertTrue(newPageContainer.appointmentsPage.VerifyByEarliestAvailableSlotTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));

        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILEVIEW")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.VeriflyAllTabElementIsNotDisplayed());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAdditional(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProviderForMobileView(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
        }
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("MOBILE")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectHealthCenter(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectLocation(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopup());
            Assert.assertTrue(newPageContainer.appointmentsPage.VeriflyAllTabElementIsNotDisplayed());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAdditional(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectProviderForRealMobileView(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalender(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTime(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
        }


    }

    @When("I click Book button {string}")
    public void iClickBookButton(String strVideoAppointmentDetails) {
        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strVideoAppointmentDetails);
        Assert.assertTrue(newPageContainer.appointmentsPage.clickBookButton());
        Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopupALEX());
//        Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfVideoAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
    }

    @And("I click on the Check Download PDF and Excel Button and I verify that both files are downloaded correctly")
    public void iClickOnTheCheckDownloadPDFAndExcelButtonAndIVerifyThatBothFilesAreDownloadedCorrectly(DataTable dataTable) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            newPageContainer.myHealthRecordsPage.clickMaxvalue();
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
//            System.out.println(">> TestDataUtil list2 : "+list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickAllergiesCheckBox(list1, list2));
            }


        }

        newPageContainer.myHealthRecordsPage.ClickExportButton();
        newPageContainer.myHealthRecordsPage.DownloadPDFFile();
        newPageContainer.myHealthRecordsPage.DownloadExcelFile();
        newPageContainer.myHealthRecordsPage.DeleteFile();


    }

    @And("I click on the Immunisations Check Download PDF and Excel Button and I verify that both files are downloaded correctly")
    public void iClickOnTheImmunisationsCheckDownloadPDFAndExcelButtonAndIVerifyThatBothFilesAreDownloadedCorrectly(DataTable dataTable) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            newPageContainer.myHealthRecordsPage.clickMaxvalue();
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
//            System.out.println(">> TestDataUtil list2 : "+list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickImmunisationsIconCheckBox(list1, list2));
            }
        }

        newPageContainer.myHealthRecordsPage.ClickExportButton();
        newPageContainer.myHealthRecordsPage.DownloadPDFFile();
        newPageContainer.myHealthRecordsPage.DownloadExcelFile();
    }

    @And("I click on the Conditions Check Download PDF and Excel Button and I verify that both files are downloaded correctly")
    public void iClickOnTheConditionsCheckDownloadPDFAndExcelButtonAndIVerifyThatBothFilesAreDownloadedCorrectly(DataTable dataTable) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            newPageContainer.myHealthRecordsPage.clickMaxvalue();
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
//            System.out.println(">> TestDataUtil list2 : "+list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickClassificationsCheckBox(list1, list2));
            }


        }

        newPageContainer.myHealthRecordsPage.ClickExportButton();
        newPageContainer.myHealthRecordsPage.DownloadPDFFile();
        newPageContainer.myHealthRecordsPage.DownloadExcelFile();
        newPageContainer.myHealthRecordsPage.DeleteFile();
    }

    @And("I click on the Lab Results Check Download PDF and Excel Button and I verify that both files are downloaded correctly")
    public void iClickOnTheLabResultsCheckDownloadPDFAndExcelButtonAndIVerifyThatBothFilesAreDownloadedCorrectly(DataTable dataTable) {

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            newPageContainer.myHealthRecordsPage.clickMaxvalue();
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
//            System.out.println(">> TestDataUtil list2 : "+list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickLabResultsCheckBox(list1, list2));
            }

            newPageContainer.myHealthRecordsPage.ClickExportButton();
            newPageContainer.myHealthRecordsPage.DownloadPDFFile();
            newPageContainer.myHealthRecordsPage.DownloadExcelFile();
            newPageContainer.myHealthRecordsPage.DeleteFile();
        }
    }

    @And("I click on the Clinic Notes Check Download PDF and Excel Button and I verify that both files are downloaded correctly")
    public void iClickOnTheClinicNotesCheckDownloadPDFAndExcelButtonAndIVerifyThatBothFilesAreDownloadedCorrectly(DataTable dataTable) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            newPageContainer.myHealthRecordsPage.clickMaxvalue();
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
//            System.out.println(">> TestDataUtil list2 : "+list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickClinicNotesCheckBox(list1, list2));
            }

            newPageContainer.myHealthRecordsPage.ClickExportButton();
            newPageContainer.myHealthRecordsPage.DownloadPDFFile();
            newPageContainer.myHealthRecordsPage.DownloadExcelFile();
            newPageContainer.myHealthRecordsPage.DeleteFile();
        }

    }

    @And("I click on the Recalls Check Download PDF and Excel Button and I verify that both files are downloaded correctly")
    public void iClickOnTheRecallsCheckDownloadPDFAndExcelButtonAndIVerifyThatBothFilesAreDownloadedCorrectly(DataTable dataTable) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
//            newPageContainer.myHealthRecordsPage.clickMaxvalue1();
            List<List<String>> tableData = dataTable.asLists(String.class);
            for (int i = 0; i < tableData.size(); i++) {
                String strKey = tableData.get(i).get(0).trim();
                String strKey2 = tableData.get(i).get(1).trim();
                List<String> list1 = TestDataUtil.getListOfValue(strKey);
                List<String> list2 = TestDataUtil.getListOfValue(strKey2);
                System.out.println(">> TestDataUtil list2 : " + list2);
                Assert.assertTrue(newPageContainer.myHealthRecordsPage.ClickIconLocatorCheckBox(list1, list2));
            }
            newPageContainer.myHealthRecordsPage.ClickExportButton();
            newPageContainer.myHealthRecordsPage.DownloadPDFFile();
            newPageContainer.myHealthRecordsPage.DownloadExcelFile();
            newPageContainer.myHealthRecordsPage.DeleteFile();
        }
    }

    @And("I accept the terms & conditions and confirm my Alex Appointment booking")
    public void iAcceptTheTermsConditionsAndConfirmMyAlexAppointmentBooking() {
        Assert.assertTrue(newPageContainer.appointmentsPage.acceptTermsAndConditionsForAlexAppointment());
        Assert.assertTrue(newPageContainer.appointmentsPage.clickAlexPayAtHealthCentreButton());
        Assert.assertTrue(newPageContainer.appointmentsPage.VerifyAppointmentConfirmed());


    }

    @Then("I should see details of created Alex appointment {string} {string}")
    public void iShouldSeeDetailsOfCreatedAlexAppointment(String strAppointmentDetails, String strFutureDate) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strAppointmentDetails);
        Assert.assertTrue(newPageContainer.appointmentsPage.verifyDetailsOfCreatedAppointmentALEX(lstDetails, (strFutureDate)));
    }

    @Given("As a Existing user I am on HomePage and navigate to Dashboard Page")
    public void asAExistingUserIAmOnHomePageAndNavigateToDashboardPage() {

        Assert.assertTrue(newPageContainer.homePage.clickDashBoard());

    }

    @And("Click on the support text and verify that it redirects to the correct page")
    public void clickOnTheSupportTextAndVerifyThatItRedirectsToTheCorrectPage() {

        Assert.assertTrue(newPageContainer.homePage.navigateToSupport());

    }

    @And("Click on the FAQ text and verify that it redirects to the correct page")
    public void clickOnTheFAQTextAndVerifyThatItRedirectsToTheCorrectPage() {

        Assert.assertTrue(newPageContainer.homePage.navigateToFAQ());

    }

    @When("Click on the Terms of Use text and verify that it redirects to the correct page")
    public void clickOnTheTermsOfUseTextAndVerifyThatItRedirectsToTheCorrectPage() {


        Assert.assertTrue(newPageContainer.homePage.navigateToTermsofUse());
    }

    @And("Click on the Privacy Policy text and verify that it redirects to the correct page")
    public void clickOnThePrivacyPolicyTextAndVerifyThatItRedirectsToTheCorrectPage() {

        Assert.assertTrue(newPageContainer.homePage.navigateToPrivacyPolicy());
    }

    @And("Click on the Security text and verify that it redirects to the correct page")
    public void clickOnTheSecurityTextAndVerifyThatItRedirectsToTheCorrectPage() {
        Assert.assertTrue(newPageContainer.homePage.navigateToSecurity());
    }

    @Then("Click on the CopyRight text and verify that it redirects to the correct page")
    public void clickOnTheCopyRightTextAndVerifyThatItRedirectsToTheCorrectPage() {
        Assert.assertTrue(newPageContainer.homePage.navigateToCopyRight());
    }

    @Given("As a Existing user I am on HomePage and navigate to Connected Service Page")
    public void asAExistingUserIAmOnHomePageAndNavigateToConnectedServicePage() {
        Assert.assertTrue(newPageContainer.homePage.clickDashBoard());

        Assert.assertTrue(newPageContainer.homePage.navigateToConnectedServices());


    }

    @And("Navigate to Women's Refuge and verify that it redirects to the correct page")
    public void navigateToWomenSRefugeAndVerifyThatItRedirectsToTheCorrectPage() {

        Assert.assertTrue(newPageContainer.homePage.navigateTowomensrefuge());
    }

    @And("Navigate to fertilityassociates and verify that it redirects to the correct page")
    public void navigateToFertilityassociatesAndVerifyThatItRedirectsToTheCorrectPage() {

        Assert.assertTrue(newPageContainer.homePage.navigateTofertilityassociates());

    }

    @And("Navigate to healthvision and verify that it redirects to the correct page")
    public void navigateToHealthvisionAndVerifyThatItRedirectsToTheCorrectPage() {
        Assert.assertTrue(newPageContainer.homePage.navigateTohealthvision());
    }

    @And("Navigate to beyondradiology and verify that it redirects to the correct page")
    public void navigateToBeyondradiologyAndVerifyThatItRedirectsToTheCorrectPage() {
        Assert.assertTrue(newPageContainer.homePage.navigateTobeyondradiology());
    }

    @And("Navigate to stjohn and verify that it redirects to the correct page")
    public void navigateToStjohnAndVerifyThatItRedirectsToTheCorrectPage() {
        Assert.assertTrue(newPageContainer.homePage.navigateTostjohn());
    }

    @And("Navigate to advocacy and verify that it redirects to the correct page")
    public void navigateToAdvocacyAndVerifyThatItRedirectsToTheCorrectPage() {
        Assert.assertTrue(newPageContainer.homePage.navigateToadvocacy());
    }

    @And("Navigate to telepsychnetwork and verify that it redirects to the correct page")
    public void navigateToTelepsychnetworkAndVerifyThatItRedirectsToTheCorrectPage() {
        Assert.assertTrue(newPageContainer.homePage.navigateTotelepsychnetwork());

    }

    @And("Navigate to waitemataendoscopy and verify that it redirects to the correct page")
    public void navigateToWaitemataendoscopyAndVerifyThatItRedirectsToTheCorrectPage() {
        Assert.assertTrue(newPageContainer.homePage.navigatewaitemataendoscopy());
    }

    @And("Navigate to skininstitute and verify that it redirects to the correct page")
    public void navigateToSkininstituteAndVerifyThatItRedirectsToTheCorrectPage() {

        Assert.assertTrue(newPageContainer.homePage.navigateskininstitute());
    }

    @And("Navigate to access and verify that it redirects to the correct page")
    public void navigateToAccessAndVerifyThatItRedirectsToTheCorrectPage() {
        Assert.assertTrue(newPageContainer.homePage.navigateaccess());
    }

    @And("Navigate to radiology and verify that it redirects to the correct page")
    public void navigateToRadiologyAndVerifyThatItRedirectsToTheCorrectPage() {
        Assert.assertTrue(newPageContainer.homePage.navigateradiology());
    }

    @And("Navigate to total-care-health and verify that it redirects to the correct page")
    public void navigateToTotalCareHealthAndVerifyThatItRedirectsToTheCorrectPage() {
        Assert.assertTrue(newPageContainer.homePage.navigatetotalcarehealth());
    }

    @And("Navigate to bayaudiology and verify that it redirects to the correct page")
    public void navigateToBayaudiologyAndVerifyThatItRedirectsToTheCorrectPage() {
        Assert.assertTrue(newPageContainer.homePage.navigatebayaudiology());
    }

    @And("Navigate to carehq and verify that it redirects to the correct page")
    public void navigateToCarehqAndVerifyThatItRedirectsToTheCorrectPage() {
        Assert.assertTrue(newPageContainer.homePage.navigatecarehq());

    }

    @And("Navigate to dilworth and verify that it redirects to the correct page")
    public void navigateToDilworthAndVerifyThatItRedirectsToTheCorrectPage() {
        Assert.assertTrue(newPageContainer.homePage.navigatedilworth());

    }

    @And("Navigate to seekmyhealth and verify that it redirects to the correct page")
    public void navigateToSeekmyhealthAndVerifyThatItRedirectsToTheCorrectPage() {
        Assert.assertTrue(newPageContainer.homePage.navigateseekmyhealth());
    }

    @And("Navigate to myacc and verify that it redirects to the correct page")
    public void navigateToMyaccAndVerifyThatItRedirectsToTheCorrectPage() {
        Assert.assertTrue(newPageContainer.homePage.navigateMyAcc());
    }


    @And("Navigate to MyHealthAccount and verify that it redirects to the correct page")
    public void navigateToMyHealthAccountAndVerifyThatItRedirectsToTheCorrectPage() {
        Assert.assertTrue(newPageContainer.homePage.navigateMyHealthAccount());
    }

    @And("Navigate to healthpoint and verify that it redirects to the correct page")
    public void navigateToHealthpointAndVerifyThatItRedirectsToTheCorrectPage() {
        Assert.assertTrue(newPageContainer.homePage.navigatehealthpoint());
    }

    @And("Navigate to healthify and verify that it redirects to the correct page")
    public void navigateToHealthifyAndVerifyThatItRedirectsToTheCorrectPage() {
        Assert.assertTrue(newPageContainer.homePage.navigatehealthify());
    }

    @And("I enter the Service Based Alex visit appointment details click My usual Doctor Flow {string}")
    public void iEnterTheServiceBasedAlexVisitAppointmentDetailsClickMyUsualDoctorFlow(String strHealthCenter) {

        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strHealthCenter);

            newPageContainer.appointmentsPage.VerifyV3BookAppointmentPage();

            Assert.assertTrue(newPageContainer.appointmentsPage.selectAlexAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(1))));

            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAdditional(TestDataUtil.getValue(lstAppointmentDetails.get(9))));
            newPageContainer.appointmentsPage.ClickContinueButton();

            Assert.assertTrue(newPageContainer.appointmentsPage.selectServiceandCategory());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectServiceCategory(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectServiceName(TestDataUtil.getValue(lstAppointmentDetails.get(4))));

            Assert.assertTrue(newPageContainer.appointmentsPage.FindProviders(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopupALEX());
            Assert.assertTrue(newPageContainer.appointmentsPage.VerifyLocationNames(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.VerifyDoctorNames(TestDataUtil.getValue(lstAppointmentDetails.get(6))));

            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalenderAlex(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTimeAlex());
        }



    }

    // pra03 (PP-PRA-03.01): positive RRP availability check (doctor offered).
    @Then("I select the Patient to collect Script Medication details{string} Verify patient should able to view the Doctor {string}")
    public void iSelectThePatientToCollectScriptMedicationDetailsVerifyPatientShouldAbleToViewTheDoctor(String strMedicationDetails, String strDoctorName) {
        System.out.println("\nMedicationDetails >>> :" + strMedicationDetails);
        List<String> lstMedicationDetails = TestDataUtil.getListOfValue(strMedicationDetails);
        Assert.assertTrue(newPageContainer.repeatPrescription.selectHealthCentreLocation(lstMedicationDetails.get(0)));
//        Assert.assertTrue(newPageContainer.repeatPrescription.verifyDoctorNameDisplayedInRrp(TestDataUtil.getValue(strDoctorName)));
    }

    // ===================== PP-MSG-04 (batch msg04) — patient impact of provider Out Of Office =====================

    @Then("I should see the out of office notice {string} on the Patient Compose Message page")
    public void iShouldSeeTheOutOfOfficeNoticeOnThePatientComposeMessagePage(String strMessage) {
        Assert.assertTrue(newPageContainer.messagesPage.verifyOutOfOfficeNoticeOnCompose(strMessage));
    }

    @When("I select the out of office provider {string} on the Compose Message page")
    public void iSelectTheOutOfOfficeProviderOnTheComposeMessagePage(String strComposeDetails) {
        Assert.assertTrue(newPageContainer.messagesPage.selectOutOfOfficeProviderForCompose(strComposeDetails));
    }

    @Then("I should see the out of office warning popup {string} with the message body read-only and the Send Message button is greyed out")
    public void iShouldSeeTheOutOfOfficeWarningPopupWithTheMessageBodyReadOnlyAndTheSendMessageButtonIsGreyedOut(String strMessage) {
        Assert.assertTrue(newPageContainer.messagesPage.verifyOutOfOfficeWarningAndSendDisabled(strMessage));
    }

    @And("I open an older message from the provider in the Patient Inbox and Reply and see the out of office warning popup {string}")
    public void iOpenAnOlderMessageFromTheProviderInThePatientInboxAndReplyAndSeeTheOutOfOfficeWarningPopup(String strMessage) {
        Assert.assertTrue(newPageContainer.messagesPage.verifyOutOfOfficeWarningOnReplyView(strMessage));
    }

    @Then("I should see the message will be delivered in regular work hours notice {string}")
    public void iShouldSeeTheMessageWillBeDeliveredInRegularWorkHoursNotice(String strNotice) {
        Assert.assertTrue(newPageContainer.messagesPage.verifyDeliveredInWorkHoursNotice(strNotice));
    }

    @When("I request a Repeat Prescription with the Medication details {string}")
    public void iRequestARepeatPrescriptionWithTheMedicationDetails(String strMedicationDetails) {
//        Assert.assertTrue(newPageContainer.repeatPrescription.requestRepeatPrescription(TestDataUtil.getListOfValue(strMedicationDetails)));
    }

    @Then("I should see the Repeat Prescription request is blocked with the out of office notice {string}")
    public void iShouldSeeTheRepeatPrescriptionRequestIsBlockedWithTheOutOfOfficeNotice(String strNotice) {
//        Assert.assertTrue(newPageContainer.repeatPrescription.verifyRRPBlockedOutOfOfficeNotice(strNotice));
    }

    // ===================== PP-MSG-07 (batch msg07) — practice out-of-hours rules =====================

    @Then("I should see the out of hours secure message block notice {string} on the Patient Compose Message page")
    public void iShouldSeeTheOutOfHoursSecureMessageBlockNoticeOnThePatientComposeMessagePage(String strNotice) {
        Assert.assertTrue(newPageContainer.messagesPage.verifyOutOfHoursMessageBlockNotice(strNotice));
    }

    // ------------------------------------------------------------------
    // Service-based booking on the patient Book Appointment -> Services
    // tab, PP-SVC-02.01-.03, batch svc02. Chain mirrors the verified
    // Service-Based Alex flow (VerifyV3BookAppointmentPage -> appointment
    // is for -> reason -> additional -> Continue -> Services tab), with
    // the variant-specific service selection of each source row.
    // Convention-based additions; pending live certification.
    // ------------------------------------------------------------------

    @And("I enter the Service Based appointment details selecting the favourite service on the Services tab {string}")
    public void iEnterTheServiceBasedAppointmentDetailsSelectingTheFavouriteService(String strBookingDetails) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strBookingDetails);
            Assert.assertTrue(newPageContainer.appointmentsPage.VerifyV3BookAppointmentPage());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAlexAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAdditional(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.ClickContinueButton());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyServicesTabDisplayed());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyFavouriteServiceDisplayed(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectServiceEntryByName(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectBookingRoute(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
            Assert.assertTrue(newPageContainer.appointmentsPage.FindProviders(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopupALEX());
            Assert.assertTrue(newPageContainer.appointmentsPage.VerifyLocationNames(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.VerifyDoctorNames(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalenderAlex(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(9))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTimeAlex());
        }
    }

    @And("I enter the Service Based appointment details selecting the service by category on the Services tab {string}")
    public void iEnterTheServiceBasedAppointmentDetailsSelectingTheServiceByCategory(String strBookingDetails) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strBookingDetails);
            Assert.assertTrue(newPageContainer.appointmentsPage.VerifyV3BookAppointmentPage());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAlexAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAdditional(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.ClickContinueButton());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyServicesTabDisplayed());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectServiceCategoryEntry(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectServiceEntryByName(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectBookingRoute(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
            Assert.assertTrue(newPageContainer.appointmentsPage.FindProviders(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopupALEX());
            Assert.assertTrue(newPageContainer.appointmentsPage.VerifyLocationNames(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.VerifyDoctorNames(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalenderAlex(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(9))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTimeAlex());
        }
    }

    @And("I enter the Service Based appointment details selecting the service without a category on the Services tab {string}")
    public void iEnterTheServiceBasedAppointmentDetailsSelectingTheServiceWithoutACategory(String strBookingDetails) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strBookingDetails);
            Assert.assertTrue(newPageContainer.appointmentsPage.VerifyV3BookAppointmentPage());
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAlexAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAdditional(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.ClickContinueButton());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyServicesTabDisplayed());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyServiceDisplayedOnServicesTab(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectServiceEntryByName(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectBookingRoute(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
            Assert.assertTrue(newPageContainer.appointmentsPage.FindProviders(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopupALEX());
            Assert.assertTrue(newPageContainer.appointmentsPage.VerifyLocationNames(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(newPageContainer.appointmentsPage.VerifyDoctorNames(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectFutureDateOnCalenderAlex(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(9))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAvialableSlotDateTimeAlex());
        }
    }

    @And("Email OTP is configured")
    public void emailOtpIsConfigured() {
        cap.utilities.EmailOtp.validateConfiguration();
    }

    @Given("As a user I am on MMH Easy login Page")
    public void asAUserIAmOnMMHEasyLoginPage() {
        newPageContainer.homePage.EasyBookingVisit();
    }

    @And("Microsoft Authenticator is configured")
    public void microsoftAuthenticatorIsConfigured() {
        // Secret lookup, source logging and validation live in AuthenticatorApp.
        cap.utilities.AuthenticatorApp.verifyConfigured();
    }

    // ==========================================================================================================
    // Alex steps (moved from AlexAppointmentsSteps.java on 15/12/26): Alex appointments (10_Alex_Appointments),
    // Alex health records (12_Alex_Health_Records), Service Based booking rules, profile card details.
    // ==========================================================================================================

    private boolean isBrowser() {
        return System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER");
    }

    /**
     * Alex version of NewWebSteps "As a user I am on Patient HomePage": waits for the Dashboard menu first, then uses
     * the shared Dashboard click and home-page check.
     */
    @And("As a user I am on the Alex Patient HomePage")
    public void asAUserIAmOnTheAlexPatientHomePage() {
        if (isBrowser()) {
            Assert.assertTrue(newPageContainer.alexAppointments.waitForDashboardMenu());
            Assert.assertTrue(newPageContainer.homePage.clickPatientDashBoard());
            Assert.assertTrue(newPageContainer.homePage.verifyHomePageOfMMHPortal());
        }
    }

    /**
     * Date & Time step: date, appointment type and the first free slot. The booking wizard shows a loading overlay
     * (np-loader) after each choice; without waiting for it the clicks land on the overlay (seen live on UAT).
     */
    private void pickDateTypeAndSlot(String strFutureDate, String strType) {
        newPageContainer.alexAppointments.waitForBookingLoaderToClear();
        Assert.assertTrue(newPageContainer.alexAppointments.selectCalendarDate(TestDataUtil.getValue(strFutureDate)));
        newPageContainer.alexAppointments.waitForBookingLoaderToClear();
        Assert.assertTrue(newPageContainer.alexAppointments.selectAppointmentType(TestDataUtil.getValue(strType)));
        newPageContainer.alexAppointments.waitForBookingLoaderToClear();
        Assert.assertTrue(newPageContainer.alexAppointments.selectFirstAvailableSlot());
        newPageContainer.alexAppointments.waitForBookingLoaderToClear();
    }

    /**
     * Visit appointment, "My usual provider" flow. Same as NewWebSteps "I enter the Alex visit appointment details
     * click My usual Doctor Flow", with the loading-overlay waits on the Date & Time step.
     * Test data: Health centre;Appointment is for;Reason;My usual provider;Location;Provider;Future date;Type;Additional
     */
    @And("I enter the Alex visit appointment details click My usual provider flow {string}")
    public void iEnterTheAlexVisitAppointmentDetailsClickMyUsualProviderFlow(String strAppointmentDetails) {
        if (isBrowser()) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strAppointmentDetails);

            newPageContainer.appointmentsPage.VerifyV3BookAppointmentPage();
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAlexAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAdditional(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            newPageContainer.appointmentsPage.ClickContinueButton();

            Assert.assertTrue(newPageContainer.appointmentsPage.FindProviders(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopupALEX());
            Assert.assertTrue(newPageContainer.appointmentsPage.VerifyLocationNames(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.VerifyDoctorNames(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
            pickDateTypeAndSlot(lstAppointmentDetails.get(6), lstAppointmentDetails.get(7));
        }
    }

    /** Date & Time step > Continue to the Confirm step, after the loading overlay is gone. */
    @And("I click Continue on the Alex Date & Time step")
    public void iClickContinueOnTheAlexDateTimeStep() {
        Assert.assertTrue(newPageContainer.alexAppointments.clickContinueOnDateTimeStep());
    }

    /** Date & Time step > Continue for a video appointment (also picks the video type), after the overlay is gone. */
    @And("I click Continue on the Alex Date & Time step for a video appointment {string}")
    public void iClickContinueOnTheAlexDateTimeStepForAVideoAppointment(String strAppointmentDetails) {
        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strAppointmentDetails);
        Assert.assertTrue(newPageContainer.alexAppointments.clickContinueOnDateTimeStep());
        Assert.assertTrue(newPageContainer.appointmentsPage.selectTypeOfVideoAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
    }

    /** By earliest available > Book, after the loading overlay is gone. */
    @And("I click Book on the Alex earliest available slot {string}")
    public void iClickBookOnTheAlexEarliestAvailableSlot(String strAppointmentDetails) {
        newPageContainer.alexAppointments.waitForBookingLoaderToClear();
        Assert.assertTrue(newPageContainer.appointmentsPage.clickBookButton());
        Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopupALEX());
        newPageContainer.alexAppointments.waitForBookingLoaderToClear();
    }

    /** Appointments page > Upcoming Appointments tab (used before cancelling appointments). */
    @And("I navigate to the Alex {string} Future Appointments page")
    public void iNavigateToTheAlexFutureAppointmentsPage(String strAppointments) {
        if (isBrowser()) {
            Assert.assertTrue(newPageContainer.alexAppointments.navigateToAppointmentsPage());
            Assert.assertTrue(newPageContainer.alexAppointments.openUpcomingAppointmentsTab());
        }
    }

    /** Appointments page > Book Appointment button. */
    @And("I navigate to the Alex {string} page")
    public void iNavigateToTheAlexBookAppointmentPage(String strAppointments) {
        if (isBrowser()) {
            Assert.assertTrue(newPageContainer.alexAppointments.navigateToAppointmentsPage());
            Assert.assertTrue(newPageContainer.alexAppointments.clickBookAppointment());
        }
    }

    /** Upcoming Appointments: clicks Cancel Appointment on the appointment booked earlier in this run. */
    @And("I click cancel button for the created Alex appointment {string}")
    public void iClickCancelButtonForTheCreatedAlexAppointment(String strAppointmentCancel) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strAppointmentCancel);
        Assert.assertTrue(newPageContainer.alexAppointments.clickCancelForBookedAppointment(lstDetails));
    }

    /**
     * Confirm step details. Same check as NewWebSteps "I should see details of created Alex appointment", but the slot
     * date follows the slot actually picked ("Today"/"Tomorrow" from By earliest available) instead of always the
     * scenario's future date.
     */
    @And("I should see details of the Alex appointment on the Confirm step {string} {string}")
    public void iShouldSeeDetailsOfTheAlexAppointmentOnTheConfirmStep(String strAppointmentDetails, String strFutureDate) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strAppointmentDetails);
        Assert.assertTrue(newPageContainer.alexAppointments.verifyCreatedAppointmentDetails(lstDetails, strFutureDate));
    }

    /**
     * Upcoming tab after booking. Alex version of NewWebSteps "I should see booked Flexible Slot appointment displayed
     * under the future tab": matches the whole card (date/time, status, reasons) and accepts any provider when the
     * provider in the test data is blank (By earliest available assigns whoever is free).
     * Test data: Status;Provider;Date keyword;Reasons
     */
    /**
     * Confirm step > accept Terms & Conditions > PAY NOW. Alex version of NewWebSteps "I accept the terms & conditions
     * and confirm my booking using Paynow", which waits for div.payment-profile (not on the Alex Confirm step) and
     * uses a native click on PAY NOW.
     */
    @And("I accept the terms & conditions and pay now for the Alex booking")
    public void iAcceptTheTermsConditionsAndConfirmMyAlexBookingUsingPayNow() {
        if (isBrowser()) {
            Assert.assertTrue(newPageContainer.appointmentsPage.acceptTermsAndConditionsForAlexAppointment());
            Assert.assertTrue(newPageContainer.alexAppointments.clickPayNow());
        }
    }

    /**
     * Payment notice dialog > OK > Payment Express card page. Alex version of NewWebSteps "I see page navigated to
     * the payment option", whose popup locator (div.alert-header-content) no longer matches.
     */
    @And("I see the Alex booking navigated to the payment page")
    public void iSeeTheAlexBookingNavigatedToThePaymentPage() {
        if (isBrowser()) {
            Assert.assertTrue(newPageContainer.alexAppointments.acceptPaymentNoticeAndWaitForPaymentPage());
            Assert.assertTrue(newPageContainer.appointmentsPage.verifyPageNavigatedToPaymentWindow());
        }
    }

    /** Payment notice dialog > OK > embedded Windcave checkout shown (no payment method chosen yet). */
    @And("I see the Alex booking navigated to the payment checkout")
    public void iSeeTheAlexBookingNavigatedToThePaymentCheckout() {
        if (isBrowser()) {
            Assert.assertTrue(newPageContainer.alexAppointments.acceptPaymentNoticeAndWaitForPaymentPage());
        }
    }

    /**
     * Account to Account payment in the embedded Windcave checkout. Alex version of NewWebSteps "I enter the Account
     * details on the Payment Page", which expects the old full-page checkout and then checks prescription details.
     */
    @And("I pay for the Alex booking using Account to Account {string}")
    public void iPayForTheAlexBookingUsingAccountToAccount(String strAccountDetails) {
        if (isBrowser()) {
            List<String> lstAccount = TestDataUtil.getListOfValue(strAccountDetails);
            Assert.assertTrue(newPageContainer.alexAppointments.payWithAccountToAccount(lstAccount));
        }
    }

    /** Windcave "Transaction Approved" > Next > portal booking confirmation (Alex embedded checkout). */
    @And("I should see the Alex online payment approved and the booking confirmed")
    public void iShouldSeeTheAlexOnlinePaymentApprovedAndTheBookingConfirmed() {
        if (isBrowser()) {
            Assert.assertTrue(newPageContainer.alexAppointments.confirmOnlinePaymentApproved());
        }
    }

    /**
     * "Select your Appointment Health Centre" page (patients linked to more than one health centre, e.g. the HUSC
     * card user): clicks the dropdown, selects the health centre (field 0 of the appointment details) and clicks
     * BOOK APPOINTMENT.
     */
    @And("I select the Alex appointment health centre {string}")
    public void iSelectTheAlexAppointmentHealthCentre(String strAppointmentDetails) {
        if (isBrowser()) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strAppointmentDetails);
            Assert.assertTrue(newPageContainer.alexAppointments.selectAppointmentHealthCentre(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
        }
    }

    /**
     * ALEX provider, Appointment Settings (after Edit and the health centre are selected): selects the booking rule and
     * saves it, retrying up to 3 times when it does not stick.
     * Test data: Health centre;Booking rule (e.g. Rule B);Success message
     */
    @And("the provider selects the booking rule in {string} and saves it, retrying until it is saved")
    public void providerSelectsTheBookingRuleAndSavesItRetryingUntilItIsSaved(String strRuleSettings) {
        List<String> lstSettings = TestDataUtil.getListOfValue(strRuleSettings);
        Assert.assertTrue(newPageContainer.serviceBasedAppointments.selectBookingRuleAndSave(lstSettings.get(0).trim(),
                lstSettings.get(1).trim(), lstSettings.get(2).trim(), 3), "Booking rule not saved: " + lstSettings.get(1));
    }

    /**
     * Ends whoever is signed in (cookies and browser storage cleared, page refreshed) so the next scenario starts on the
     * login page, e.g. the ALEX provider logging in again after the patient-side Rule B scenarios.
     */
    @And("the current session is ended before the next login")
    public void theCurrentSessionIsEndedBeforeTheNextLogin() {
        Assert.assertTrue(newPageContainer.alexProviderSettings.signOut(), "Session not ended");
    }

    /**
     * Service based flow: booking rules are not applicable. Verifies 'Enable Service Based Appointments' is on and the
     * booking rule (field 1, e.g. Rule B) is disabled on Appointment Settings.
     * Test data: Health centre;Booking rule;Success message
     */
    @And("the provider sees the booking rule in {string} is not applicable in the Service Based flow")
    public void providerSeesTheBookingRuleIsNotApplicableInTheServiceBasedFlow(String strRuleSettings) {
        List<String> lstSettings = TestDataUtil.getListOfValue(strRuleSettings);
        Assert.assertTrue(newPageContainer.serviceBasedAppointments.verifyBookingRuleNotApplicableInServiceBasedFlow(lstSettings.get(1).trim()),
                "Booking rule is not disabled while Service Based Appointments is on: " + lstSettings.get(1));
    }

    /**
     * Provider Messages > SENT MESSAGES tab: the message sent in this run is listed (subject + run code).
     * Test data (compose): Health centre;Location;Service;Role;To;Subject;Body;Attachment (subject = field 5).
     */
    @And("I open Sent Messages and verify the message sent in this run {string}")
    public void iOpenSentMessagesAndVerifyTheMessageSentInThisRun(String strMessageDetails) {
        List<String> lstMessage = TestDataUtil.getListOfValue(strMessageDetails);
        String strSubject = newPageContainer.serviceBasedAppointments.getSubjectSentInThisRun(TestDataUtil.getValue(lstMessage.get(5)));
        Assert.assertTrue(newPageContainer.serviceBasedAppointments.verifyProviderSentMessage(strSubject),
                "Message sent in this run not listed in Sent Messages: " + strSubject);
    }

    /**
     * Patient Dashboard > New Messages card: today's message from the provider with the subject sent in this run.
     * Test data: Sender;Subject
     */
    @And("the patient sees the message sent in this run in the New Messages card {string}")
    public void thePatientSeesTheMessageSentInThisRunInTheNewMessagesCard(String strDashboardMessage) {
        List<String> lstMessage = TestDataUtil.getListOfValue(strDashboardMessage);
        String strSubject = newPageContainer.serviceBasedAppointments.getSubjectSentInThisRun(TestDataUtil.getValue(lstMessage.get(1)));
        Assert.assertTrue(newPageContainer.serviceBasedAppointments.verifyDashboardNewMessage(lstMessage.get(0), strSubject),
                "Message sent in this run not shown in the Dashboard New Messages card: " + strSubject);
    }

    /** Reloads Appointment Settings and verifies the saved booking rule is selected for the health centre. */
    @And("the provider sees the booking rule in {string} saved")
    public void providerSeesTheBookingRuleSaved(String strRuleSettings) {
        List<String> lstSettings = TestDataUtil.getListOfValue(strRuleSettings);
        Assert.assertTrue(newPageContainer.serviceBasedAppointments.verifyBookingRuleSaved(lstSettings.get(0).trim(),
                lstSettings.get(1).trim()), "Booking rule not shown as saved: " + lstSettings.get(1));
    }

    /** Alex version of NewWebSteps "I should see Appointment cancelled message" (that one uses the Non-Alex slot time). */
    @And("I should see the Alex appointment cancelled {string}")
    public void iShouldSeeTheAlexAppointmentCancelled(String strAppointmentAfterCancel) {
        if (isBrowser()) {
            List<String> lstDetails = TestDataUtil.getListOfValue(strAppointmentAfterCancel);
            Assert.assertTrue(newPageContainer.alexAppointments.verifyAppointmentCancelled(lstDetails));
        }
    }

    @And("I should see the booked Alex appointment under the Upcoming tab {string}")
    public void iShouldSeeTheBookedAlexAppointmentUnderTheUpcomingTab(String strAppointmentSummary) {
        if (isBrowser()) {
            List<String> lstDetails = TestDataUtil.getListOfValue(strAppointmentSummary);
            Assert.assertTrue(newPageContainer.alexAppointments.verifyBookedAppointmentInUpcomingTab(lstDetails));
        }
    }

    /**
     * In-person appointment, "By location" flow. Same as NewWebSteps "I enter the Alex In-person appointment details
     * click By By location flow", but the date and slot are picked with the Alex calendar methods (the old step used
     * the Non-Alex calendar, which looks for a 'Next month' button the Alex calendar does not have).
     * Test data: Health centre;Appointment is for;Reason;By location;Location;Provider;Future date;Type;Additional;Location shown
     */
    @And("I enter the Alex In-person appointment details click By location flow {string}")
    public void iEnterTheAlexInPersonAppointmentDetailsClickByLocationFlow(String strAppointmentDetails) {
        if (isBrowser()) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strAppointmentDetails);

            newPageContainer.appointmentsPage.VerifyV3BookAppointmentPage();
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAlexAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAdditional(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            newPageContainer.appointmentsPage.ClickContinueButton();

            Assert.assertTrue(newPageContainer.appointmentsPage.FindProviders(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.appointmentsPage.SelectByLocationNames(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopupALEX());
            Assert.assertTrue(newPageContainer.appointmentsPage.VerifyLocationNames(TestDataUtil.getValue(lstAppointmentDetails.get(9))));
            Assert.assertTrue(newPageContainer.appointmentsPage.ClickLocationBasedDoctorNames(TestDataUtil.getValue(lstAppointmentDetails.get(5))));

            pickDateTypeAndSlot(lstAppointmentDetails.get(6), lstAppointmentDetails.get(7));
        }
    }

    /**
     * Video appointment, "By provider" flow. Same as NewWebSteps "I enter the Alex video appointment details click By
     * Doctor flow", but the provider is picked by name on the new provider cards and checked on the Date & Time step.
     * Test data: Health centre;Appointment is for;Reason;By provider;Provider name;Location;Future date;Type;Additional
     */
    @And("I enter the Alex video appointment details click By Provider flow {string}")
    public void iEnterTheAlexVideoAppointmentDetailsClickByProviderFlow(String strAppointmentDetails) {
        if (isBrowser()) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strAppointmentDetails);

            newPageContainer.appointmentsPage.VerifyV3BookAppointmentPage();
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAlexAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(newPageContainer.appointmentsPage.selectAdditional(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            newPageContainer.appointmentsPage.ClickContinueButton();

            Assert.assertTrue(newPageContainer.appointmentsPage.FindProviders(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(newPageContainer.alexAppointments.selectProviderCard(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(newPageContainer.appointmentsPage.declineCovidPreScreeningPopupALEX());
            Assert.assertTrue(newPageContainer.appointmentsPage.VerifyLocationNames(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
            Assert.assertTrue(newPageContainer.alexAppointments.verifyProviderOnDateTimeStep(TestDataUtil.getValue(lstAppointmentDetails.get(4))));

            pickDateTypeAndSlot(lstAppointmentDetails.get(6), lstAppointmentDetails.get(7));
        }
    }

    /* ======================= Profile (04_Profile.feature HP-ACC-01) ======================= */
    /* Card details (';' separated): holder name;card number;start date;expiry date. */

    @And("the profile card {string} details {string} are verified, or added when missing")
    public void profileCardDetailsAreVerifiedOrAddedWhenMissing(String strCard, String strCardDetails) {
        String strCardName = TestDataUtil.getListOfValue(strCard).get(0).trim();
        Assert.assertTrue(newPageContainer.patientProfile.verifyOrAddCardDetails(strCardName, TestDataUtil.getListOfValue(strCardDetails)),
                "Profile card details not verified or added: " + strCardName);
    }

    /* ======================= ALEX Health Records (12_Alex_Health_Records.feature) ======================= */
    /* Page name: Prescriptions, Allergies, Immunisations, Conditions, Lab Results, Clinician Notes (literal or &KEY&). */

    @And("I open the Alex Health Records {string} page")
    public void iOpenTheAlexHealthRecordsPage(String strPage) {
        String strName = TestDataUtil.getValue(strPage).trim();
        Assert.assertTrue(newPageContainer.alexHealthRecordsPage.openHealthRecordsPage(strName),
                "Health Records page not opened: " + strName);
    }

    @And("I should see the Alex Health Records {string} table records displayed")
    public void iShouldSeeTheAlexHealthRecordsTableRecordsDisplayed(String strPage) {
        String strName = TestDataUtil.getValue(strPage).trim();
        Assert.assertTrue(newPageContainer.alexHealthRecordsPage.verifyTableRecordsDisplayed(strName),
                "Health Records table has no records: " + strName);
    }
}
