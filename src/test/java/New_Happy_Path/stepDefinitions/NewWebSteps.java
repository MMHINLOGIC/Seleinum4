package New_Happy_Path.stepDefinitions;

import New_Happy_Path.NewPageContainer;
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

public class NewWebSteps {

    private NewPageContainer newPageContainer;

    /* Shared per scenario by PicoContainer with WebSteps; used for the existing Appointments page checks. */
    private Happy_Path_Patient_Web_and_MR.DemoPageContainer demoPageContainer;

    public NewWebSteps(NewPageContainer newPageContainer, Happy_Path_Patient_Web_and_MR.DemoPageContainer demoPageContainer) {

        this.newPageContainer = newPageContainer;
        this.demoPageContainer = demoPageContainer;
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
        List<String> lstBooking = new java.util.ArrayList<>(TestDataUtil.getListOfValue(strBookingData));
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

    /* Summary data (';' separated): status;provider;date token;reason. The date token is replaced by the booked date. */
    @Then("the booked appointment is listed under the future tab {string}")
    public void bookedAppointmentIsListedUnderTheFutureTab(String strSummary) {
        List<String> lstSummary = new ArrayList<>(TestDataUtil.getListOfValue(strSummary));
        String strBookedDate = newPageContainer.appointmentFees.getBookedDate();
        Assert.assertNotNull(strBookedDate, "No booking made in this scenario");
        long lnDays = java.time.temporal.ChronoUnit.DAYS.between(java.time.LocalDate.now(),
                java.time.LocalDate.parse(strBookedDate, java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        lstSummary.set(2, String.format("PLUS%02d", lnDays));
        Happy_Path_Patient_Web_and_MR.pages.AppointmentsPage.strSlotDate = newPageContainer.appointmentFees.getBookedSlotTime();
        System.out.println(">>> Future tab check :: " + strBookedDate + " " + Happy_Path_Patient_Web_and_MR.pages.AppointmentsPage.strSlotDate + " " + lstSummary);
        boolean blListed = demoPageContainer.appointmentsPage.verifyCreatedFlexibleAppointmentInFutureAppointmentTab(lstSummary);
        if (!blListed) {
            newPageContainer.appointmentFees.printFutureTabCardsOn(strBookedDate);
        }
        Assert.assertTrue(blListed, "Booked appointment not listed under the future tab: " + lstSummary);
    }

    /* Pay Now on the ALEX booking wizard Confirm step (the old booking page step waits for a payment profile block). */
    @And("I accept the terms & conditions and confirm my Alex booking using Pay Now")
    public void acceptTermsAndConfirmAlexBookingUsingPayNow() {
        Assert.assertTrue(demoPageContainer.appointmentsPage.acceptTermsAndConditionsForAlexAppointment(), "Terms & conditions not accepted");
        Assert.assertTrue(demoPageContainer.appointmentsPage.clickPayNowButton(), "PAY NOW not clicked");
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
        Happy_Path_Patient_Web_and_MR.pages.AppointmentsPage.TemporarySlotCheck = newPageContainer.appointmentFees.getBookedSlotTime();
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
        Assert.assertTrue(demoPageContainer.appointmentsPage.verifyCancelAppointmentMessage(withBookedDateAndTime(strAfterCancelData)),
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
        Assert.assertTrue(demoPageContainer.appointmentsPage.verifyPageNavigatedToPaymentWindow(), "Payment page not shown");
    }

    @And("I click Next on the approved payment")
    public void clickNextOnTheApprovedPayment() {
        Assert.assertTrue(newPageContainer.appointmentFees.continueAfterApprovedPayment(), "Transaction Approved page / Next not shown");
    }

    @Then("the ALEX provider signs out")
    public void alexProviderSignsOut() {
        Assert.assertTrue(newPageContainer.alexProviderSettings.signOut(), "Provider session not ended");
    }

}
