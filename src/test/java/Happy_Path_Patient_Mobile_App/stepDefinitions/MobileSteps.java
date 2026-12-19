package Happy_Path_Patient_Mobile_App.stepDefinitions;

import Happy_Path_Patient_Mobile_App.DemoScreenContainer;
import Happy_Path_Patient_Mobile_App.screens.ConnectedSerivceScreen;
import Happy_Path_Patient_Mobile_App.screens.ConnectedServiceTestInbox;
import Happy_Path_Patient_Mobile_App.screens.HelpSupportScreen;
import Happy_Path_Patient_Mobile_App.screens.MobileHealthToolsScreen;
import cap.utilities.TestDataUtil;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.util.List;
import java.util.Map;
import java.util.Arrays;
import java.net.URI;

public class MobileSteps {

    private DemoScreenContainer demoScreenContainer;
    private ConnectedServiceTestInbox referralInbox;
    private MobileHealthToolsScreen mobileHealthTools;

    public MobileSteps(DemoScreenContainer demoScreenContainer) {
        this.demoScreenContainer = demoScreenContainer;
    }


    @Given("I am on MMH Login screen")
    public void iAmOnMMHLoginScreen() {
        if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            Assert.assertTrue(demoScreenContainer.loginScreen.verifyMMHLoginScreenForiOS());
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            Assert.assertTrue(demoScreenContainer.loginScreen.verifyMMHLoginScreen());
        }
    }

    @When("I open Patient Support from the signed-out MMH screen")
    public void openSignedOutPatientSupport() {
        demoScreenContainer.loginScreen.openSignedOutPatientSupport();
    }

    @When("I open the Help and Support page from the MMH Home screen")
    public void iOpenTheHelpAndSupportPage() {
        helpSupport().openFromHome();
    }

    @Then("the Help and Support page {string} opens in Chrome")
    public void theHelpAndSupportPageOpens(String urlKey) {
        helpSupport().verifyPage(connectedServiceValue(urlKey));
    }

    @When("I open the page entry {string} from the Help and Support page")
    public void iOpenThePageEntryFromHelpAndSupport(String labelKey) {
        helpSupport().openMenuEntry(connectedServiceValue(labelKey));
    }

    @Then("the FAQ page {string} opens in Chrome")
    public void theFaqPageOpens(String urlKey) {
        try {
            helpSupport().verifyPage(connectedServiceValue(urlKey));
        } finally {
            // The next scenario expects the app on Home again.
            helpSupport().returnToApp();
        }
    }

    @Then("the public support page {string} opens and, where browser content is exposed, displays content headed {string}")
    public void verifyPublicPatientSupport(String websiteKey, String headingKey) {
        String heading = connectedServiceValue(headingKey);
        Assert.assertNotNull(heading, "No support page heading configured");
        if (DemoScreenContainer.getMobileDriver() instanceof AndroidDriver) {
            // Chrome's rendered page content is not exposed in the uiautomator tree on
            // this Appium host (only the address bar is), and the WEBVIEW_chrome context
            // cannot be entered, so the heading is recorded rather than asserted.
            // Verify the destination through the Chrome address bar instead.
            connectedServices().verifyExternalWebsite(connectedServiceValue(websiteKey), null);
            System.out.println("Public support page reached; destination URL verified through the"
                    + " Chrome address bar. Heading not asserted on Android because Chrome page"
                    + " content is not exposed in the native tree. Expected heading: " + heading);
            return;
        }
        By content = By.xpath("//*[self::h1 or self::h2][normalize-space(.)=\"" + heading + "\"]");
        connectedServices().verifyExternalWebsite(connectedServiceValue(websiteKey), content);
    }

    @When("I enter {string} and {string} in login screen")
    public void iEnterAndInLoginScreen(String strUserName, String strPassword) {
        // The account is selected per RUNNING device (deviceName/udid system
        // property), falling back to the shared keys when the device has no
        // per-device keys in the workbook.
        demoScreenContainer.loginScreen.enterUserName(
                TestDataUtil.getValue(demoScreenContainer.loginScreen.resolveDeviceAccountKey(strUserName)));
        demoScreenContainer.loginScreen.enterPassword(
                TestDataUtil.getValue(demoScreenContainer.loginScreen.resolveDeviceAccountKey(strPassword)));
    }

    @Then("I should see MMH Home screen")
    public void iShouldSeeMMHHomeScreen() {
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            Assert.assertTrue(demoScreenContainer.homeScreen.verifyMMHHomeScreen());
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("iOS")) {
            Assert.assertTrue(demoScreenContainer.homeScreen.verifyMMHHomeScreeniOS());
        }
    }

    /**
     * The shared first step: bring the app to a verified signed-in Home before
     * the scenario continues (skip when already signed in as the expected
     * account; sign in when signed out; back out of an inner page; sign out
     * and in again on a different account). The existing Home assertion below
     * is unchanged.
     */
    private void ensureSignedInAsExpectedAccount() {
        demoScreenContainer.loginScreen.ensureSignedInAsExpectedAccountFromTestData();
    }

    @Given("I am on MMH Home screen")
    public void iAmOnMMHHomeScreen() {
        ensureSignedInAsExpectedAccount();
        Assert.assertTrue(demoScreenContainer.homeScreen.gotoAndVerifyMMHHomeScreen());
    }

    @And("I tap on {string} option in home screen")
    public void iTapOnOptionInHomeScreen(String strOption) {
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            demoScreenContainer.homeScreen.tapOptionsInHomeScreen(TestDataUtil.getValue(strOption));
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            demoScreenContainer.homeScreen.tapOptionsInHomeScreeniOS(TestDataUtil.getValue(strOption));
        }
    }

    @Then("I should see Future and Past tabs")
    public void iShouldSeeFutureAndPastTabs() {
        Assert.assertTrue(demoScreenContainer.appointmentsScreen.verifyFutureAndPastTab());
    }

    @When("I tap on Sign-In button")
    public void iTapOnSignInButton() {
        demoScreenContainer.loginScreen.tapSignIn();
    }

    @Then("I should be able to visit the respective Connected Services websites")
    public void iShouldBeAbleToVisitTheRespectiveConnectedServicesWebsites(DataTable providers) {
        ConnectedSerivceScreen connectedServices = new ConnectedSerivceScreen(DemoScreenContainer.getMobileDriver());
        connectedServices.verifyConnectedServicesPage();
        SoftAssert results = new SoftAssert();
        for (Map<String, String> row : providers.asMaps()) {
            String provider = connectedServiceValue(row.get("Provider key"));
            String website = connectedServiceValue(row.get("Website key"));
            try {
                connectedServices.verifyProviderWebsite(provider, website);
                System.out.println("Connected Services destination verified: " + provider);
            } catch (RuntimeException | AssertionError e) {
                System.out.println("Connected Services destination failed: " + provider);
                results.fail(provider + " did not open its expected website: " + e.getMessage(), e);
            }
        }
        results.assertAll();
    }

    @Then("I should be able to visit the website {string} from Connected Services card {string}")
    public void iShouldBeAbleToVisitTheConnectedServiceWebsite(String websiteKey, String providerKey) {
        connectedServices().verifySingleProviderWebsite(connectedServiceValue(providerKey),
                connectedServiceValue(websiteKey));
    }

    @Given("the patient is on the authenticated MMH Home screen")
    public void thePatientIsOnTheAuthenticatedMmhHomeScreen() {
        ensureSignedInAsExpectedAccount();
        new ConnectedSerivceScreen(DemoScreenContainer.getMobileDriver()).verifyAuthenticatedHome();
    }

    @When("I open Connected Services from the MMH Home screen")
    public void iOpenConnectedServicesFromTheMmhHomeScreen() {
        new ConnectedSerivceScreen(DemoScreenContainer.getMobileDriver()).openConnectedServicesFromHome();
    }

    @When("I open Get in touch for Connected Services provider {string}")
    public void iOpenGetInTouchForProvider(String providerKey) {
        connectedServices().openGetInTouch(connectedServiceValue(providerKey));
    }

    @Then("the referral form should have the patient name, phone and email {string} prefilled")
    public void theReferralFormShouldHavePrefilledPatientDetails(String emailKey) {
        connectedServices().verifyReferralPrefill(connectedServiceValue(emailKey));
    }

    @When("I enter referral comments {string} and accept data sharing")
    public void iEnterReferralCommentsAndAcceptDataSharing(String commentsKey) {
        connectedServices().completeReferral(connectedServiceValue(commentsKey));
    }

    @When("I submit the Connected Services referral for test recipient {string}")
    public void iSubmitTheConnectedServicesReferral(String recipientKey) {
        Assert.assertTrue("UAT".equalsIgnoreCase(System.getProperty("env"))
                        && Boolean.getBoolean("connectedServices.sendTestReferrals"),
                "Referral submission requires an approved UAT test route and -DconnectedServices.sendTestReferrals=true");
        String recipient = connectedServiceValue(recipientKey);
        Assert.assertTrue(recipient.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+"),
                "The Connected Services test-recipient key must contain an email address");
        referralInbox = new ConnectedServiceTestInbox(recipient);
        referralInbox.markBeforeSubmission();
        connectedServices().submitReferral();
    }

    @Then("I should see referral confirmation {string} and receive a new PDF email in the test inbox")
    public void iShouldSeeReferralConfirmationAndReceivePdf(String confirmationKey) throws InterruptedException {
        connectedServices().verifyReferralSuccess(connectedServiceValue(confirmationKey));
        Assert.assertNotNull(referralInbox, "The test inbox was not checked before submitting");
        referralInbox.awaitPdfReceipt();
    }

    @Then("the Connected Services contact site {string} should open")
    public void theConnectedServicesContactSiteShouldOpen(String websiteKey) {
        connectedServices().verifyExternalContactWebsite(connectedServiceValue(websiteKey));
    }

    private ConnectedSerivceScreen connectedServices() {
        return new ConnectedSerivceScreen(DemoScreenContainer.getMobileDriver());
    }

    private HelpSupportScreen helpSupport() {
        return new HelpSupportScreen(DemoScreenContainer.getMobileDriver());
    }

    @Then("dashboard tile {string} has no new badge and the layout matches {string}")
    public void theDashboardTileAndLayoutMatch(String tileKey, String layoutKey) {
        healthTools().verifySeekTile(connectedServiceValue(tileKey),
                Arrays.asList(connectedServiceValue(layoutKey).split("\\|")));
    }

    @When("I open the mobile dashboard tile {string}")
    public void iOpenTheMobileDashboardTile(String tileKey) {
        healthTools().openDashboardTile(connectedServiceValue(tileKey));
    }

    @Then("the Seek My Health site {string} opens in the browser without another login")
    public void theSeekMyHealthSiteOpensWithoutAnotherLogin(String siteKey) {
        healthTools().verifySeekSession(connectedServiceValue(siteKey));
    }

    @When("I search Seek My Health {string} using {string} and open article {string}")
    public void iSearchSeekMyHealthAndOpenArticle(String siteKey, String searchKey, String titleKey) {
        healthTools().searchAndOpenArticle(connectedServiceValue(siteKey), connectedServiceValue(searchKey),
                connectedServiceValue(titleKey));
    }

    @And("I bookmark article {string} on Seek My Health {string} and open its print preview")
    public void iBookmarkAndPrintTheSeekArticle(String titleKey, String siteKey) {
        healthTools().bookmarkAndPrint(connectedServiceValue(siteKey), connectedServiceValue(titleKey));
    }

    @Then("I can reopen the same Seek My Health article {string} from My Bookmarks on {string}")
    public void iCanReopenTheArticleFromMyBookmarks(String titleKey, String siteKey) {
        healthTools().reopenBookmarkedArticle(connectedServiceValue(siteKey), connectedServiceValue(titleKey));
    }

    @Then("the article {string} pre-shared by provider {string} in email {string} opens from the test inbox for {string} on {string}")
    public void iOpenThePreSharedArticle(String titleKey, String senderKey, String subjectKey,
                                       String recipientKey, String siteKey) {
        String site = connectedServiceValue(siteKey);
        String title = connectedServiceValue(titleKey);
        ConnectedServiceTestInbox inbox = new ConnectedServiceTestInbox(connectedServiceValue(recipientKey),
                connectedServiceValue(subjectKey), "MMH_SHARED_ARTICLE_TEST_IMAP_");
        URI link = inbox.findPreSharedArticle(connectedServiceValue(senderKey), site);
        healthTools().openSharedArticle(site, link, title);
    }

    @Then("I can return from Seek My Health {string} to authenticated MMH Home")
    public void iCanReturnToAuthenticatedMmhHome(String siteKey) {
        healthTools().returnToMmh(connectedServiceValue(siteKey));
    }

    @When("I open the MedicAlert join site {string}")
    public void iOpenTheMedicAlertJoinSite(String websiteKey) {
        healthTools().openMedicAlertJoin(connectedServiceValue(websiteKey));
    }

    @Then("I can submit a MedicAlert test enrolment from {string} on {string} using {string}")
    public void iCanSubmitATestEnrolment(String publicSiteKey, String testSiteKey, String formKey) {
        healthTools().submitTestEnrolment(connectedServiceValue(publicSiteKey), connectedServiceValue(testSiteKey),
                connectedServiceValue(formKey), this::connectedServiceValue);
    }

    @When("I open the MedicAlert email and activation code form")
    public void iOpenTheLegacyMedicAlertActivation() {
        healthTools().openLegacyActivation();
    }

    @Then("I can activate the MedicAlert test profile, verify its emergency sections and open PDF preview on {string} using {string}")
    public void iCanActivateAndPrintTheTestProfile(String testSiteKey, String profileKey) {
        healthTools().activateAndPrintTestProfile(connectedServiceValue(testSiteKey),
                connectedServiceValue(profileKey), this::connectedServiceValue);
    }

    private MobileHealthToolsScreen healthTools() {
        if (mobileHealthTools == null) {
            mobileHealthTools = new MobileHealthToolsScreen(DemoScreenContainer.getMobileDriver());
        }
        return mobileHealthTools;
    }

    private String connectedServiceValue(String key) {
        Assert.assertTrue(key != null && key.matches("&[A-Z0-9_]+&"), "Expected a mobile test-data key");
        String value = TestDataUtil.getValue(key);
        Assert.assertTrue(value != null && !value.trim().isEmpty() && !key.equals(value)
                && !key.substring(1, key.length() - 1).equals(value), "Missing mobile test data for " + key);
        return value.trim();
    }

    @And("I tap on {string} tab in Book Appointment")
    public void iTapOnTabInBookAppointment(String strTab) {
        demoScreenContainer.appointmentsScreen.tapTabInBookAppointment(TestDataUtil.getValue(strTab));
    }

    @And("I tap Book Appointment under Future tab")
    public void iTapBookAppointmentUnderFutureTab() {
        demoScreenContainer.appointmentsScreen.tapBookAppointmentButton();
    }

    @And("I enter the {string} {string}")
    public void iEnterTheVisitAppointmentDetails(String strAppointment, String strAppointmentDetails) {
        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strAppointmentDetails);
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            demoScreenContainer.appointmentsScreen.selectLocation(lstAppointmentDetails.get(0));
            demoScreenContainer.appointmentsScreen.selectAppointmentsPolicy();
            demoScreenContainer.appointmentsScreen.selectProvider(lstAppointmentDetails.get(1));
            demoScreenContainer.appointmentsScreen.tapNoInAppointmentPreScreening();
            demoScreenContainer.appointmentsScreen.selectAppointmentDate(lstAppointmentDetails.get(1), lstAppointmentDetails.get(2));
            demoScreenContainer.appointmentsScreen.selectAppointmentOption(TestDataUtil.getValue(strAppointment));
            demoScreenContainer.appointmentsScreen.selectAvailableTimeSlot();
            demoScreenContainer.appointmentsScreen.selectReason(lstAppointmentDetails.get(3));
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            demoScreenContainer.appointmentsScreen.selectLocationIOS(lstAppointmentDetails.get(0));
            demoScreenContainer.appointmentsScreen.selectAppointmentsPolicy();
            demoScreenContainer.appointmentsScreen.selectProviderIOS(lstAppointmentDetails.get(1));
            demoScreenContainer.appointmentsScreen.tapNoInAppointmentPreScreening();
            demoScreenContainer.appointmentsScreen.selectAppointmentDateIOS(lstAppointmentDetails.get(1), lstAppointmentDetails.get(2));
            demoScreenContainer.appointmentsScreen.selectAppointmentOptionIOS(TestDataUtil.getValue(strAppointment));
            demoScreenContainer.appointmentsScreen.selectAvailableTimeSlotIOS();
            demoScreenContainer.appointmentsScreen.selectReasonIOS(lstAppointmentDetails.get(3));
        }
    }

    @And("I should see Confirm Appointment details {string} {string}")
    public void iShouldSeeConfirmAppointmentDetails(String strAppointmentDetails, String strFutureDate) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strAppointmentDetails);
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            Assert.assertTrue(demoScreenContainer.appointmentsScreen.verifyDetailsOfConfirmAppointment(lstDetails, TestDataUtil.getValue(strFutureDate)));
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            Assert.assertTrue(demoScreenContainer.appointmentsScreen.verifyDetailsOfConfirmAppointmentIOS(lstDetails, TestDataUtil.getValue(strFutureDate)));
        }
    }

    @And("I Send Appointment Request through pay at health centre")
    public void iSendAppointmentRequestThroughPayAtHealthCentre() {
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            demoScreenContainer.appointmentsScreen.tabContinueButton();
            demoScreenContainer.appointmentsScreen.tapPayHealthCentre();
            Assert.assertTrue(demoScreenContainer.appointmentsScreen.verifyAppointmentInformation());
            demoScreenContainer.appointmentsScreen.tapOK();
        }
        if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            demoScreenContainer.appointmentsScreen.tabContinueButton();
            demoScreenContainer.appointmentsScreen.tapPayHealthCentre();
            demoScreenContainer.appointmentsScreen.verifyAppointmentInformationios();
//            demoScreenContainer.appointmentsScreen.tapOK();

        }
    }

    @Then("I should see booked {string} displayed under Service Tab {string} {string}")
    public void iShouldSeeBookedAppointmentDisplayedUnderServiceTab(String strAppointment, String strAppointmentDetails, String strFutureDate) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strAppointmentDetails);
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            Assert.assertTrue(demoScreenContainer.appointmentsScreen.verifyCreatedAppointmentInServiceTab(lstDetails, TestDataUtil.getValue(strFutureDate), TestDataUtil.getValue(strAppointment)));
            Assert.assertTrue(demoScreenContainer.homeScreen.gotoAndVerifyMMHHomeScreen());
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            Assert.assertTrue(demoScreenContainer.appointmentsScreen.verifyCreatedAppointmentInServiceTabIOS(lstDetails, TestDataUtil.getValue(strFutureDate), TestDataUtil.getValue(strAppointment)));
        }
    }

    @And("I enter the {string} in Confirm Appointment")
    public void iEnterTheInConfirmAppointment(String strContactNumber) {
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            demoScreenContainer.appointmentsScreen.enterContactNumber(TestDataUtil.getValue(strContactNumber));
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            demoScreenContainer.appointmentsScreen.enterContactNumberIOS(TestDataUtil.getValue(strContactNumber));
        }
    }
    @Given("I am on Payment Options screen")
    public void iAmOnPaymentOptionsScreen() {
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            Assert.assertTrue(demoScreenContainer.appointmentsScreen.verifyPaymentOptions());
        }
        if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            demoScreenContainer.appointmentsScreen.verifyPaymentOptionsIOS();

        }

    }

    @When("I Send Appointment Request")
    public void iSendAppointmentRequest() {
        demoScreenContainer.appointmentsScreen.tabContinueButton();

    }

    @When("I tap Pay Now button and tap OK in payment info popup message")
    public void iTapPayNowButtonAndTapOKInPaymentInfoPopupMessage() {
        demoScreenContainer.appointmentsScreen.tapPayNow();
        Assert.assertTrue(demoScreenContainer.appointmentsScreen.verifyPaymentInformation());
        demoScreenContainer.appointmentsScreen.tapOK();
    }

    @When("I enter the {string} and submit")
    public void iEnterTheAndSubmit(String strCardDetails) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strCardDetails);
        demoScreenContainer.appointmentsScreen.enterCardNumber(lstDetails.get(0));
        demoScreenContainer.appointmentsScreen.enterCardName(lstDetails.get(1));
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            demoScreenContainer.appointmentsScreen.selectExpiryDate(lstDetails.get(2), lstDetails.get(3));
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            demoScreenContainer.appointmentsScreen.selectExpiryDateIOS(lstDetails.get(2), lstDetails.get(3));
        }
        demoScreenContainer.appointmentsScreen.enterCVCNumber(lstDetails.get(4));
        demoScreenContainer.appointmentsScreen.tapSubmit();
    }

    @Then("I should see Transaction Approved message")
    public void iShouldSeeTransactionApprovedMessage() {
        Assert.assertTrue(demoScreenContainer.appointmentsScreen.verifyTransactionApproved());
        Assert.assertTrue(demoScreenContainer.repeatRequestPrescriptionScreen.verifyPaymentStatus());
        demoScreenContainer.appointmentsScreen.tapContinue();
    }

    @And("I should see payment {string} displayed under Service Tab {string} {string}")
    public void iShouldSeePaymentDisplayedUnderServiceTab(String strAppointment, String
            strAppointmentDetails, String strFutureDate) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strAppointmentDetails);
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            Assert.assertTrue(demoScreenContainer.appointmentsScreen.verifyCreatedPaymentAppointmentInServiceTab(lstDetails, TestDataUtil.getValue(strFutureDate), TestDataUtil.getValue(strAppointment)));
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            Assert.assertTrue(demoScreenContainer.appointmentsScreen.verifyCreatedPaymentAppointmentInServiceTabIOS(lstDetails, TestDataUtil.getValue(strFutureDate), TestDataUtil.getValue(strAppointment)));
        }
    }

    @Given("I am on Confirm Appointment screen")
    public void iAmOnConfirmAppointmentScreen() {
        Assert.assertTrue(demoScreenContainer.appointmentsScreen.verifyConfirmAppointment());
    }

    @And("I verify Appointment Request Submitted Successfully popup message")
    public void iVerifyAppointmentRequestSubmittedSuccessfullyPopupMessage() {
        Assert.assertTrue(demoScreenContainer.appointmentsScreen.verifyAppointmentInformation());
        demoScreenContainer.appointmentsScreen.tapOK();
    }

    @And("I tap on {string} in Health Records")
    public void iTapOnInHealthRecords(String strHealthRecordOption) {
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            demoScreenContainer.healthRecordsScreen.tapHealthRecordOption(TestDataUtil.getValue(strHealthRecordOption));
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            demoScreenContainer.healthRecordsScreen.tapHealthRecordOptionIOS(TestDataUtil.getValue(strHealthRecordOption));
        }
    }

    @Then("I should see {string} and {string} in {string}")
    public void iShouldSeeAnd(String strRecords, String strDetails, String strRecordOption) {
        List<String> lstRecords = TestDataUtil.getListOfValue(strRecords);
        List<String> lstDetails = TestDataUtil.getListOfValue(strDetails);
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            Assert.assertTrue(demoScreenContainer.healthRecordsScreen.verifyRecords(TestDataUtil.getValue(strRecordOption), lstRecords));
            demoScreenContainer.healthRecordsScreen.tapRecordView(lstRecords);
            Assert.assertTrue(demoScreenContainer.healthRecordsScreen.verifyRecordDetails(lstDetails));
            Assert.assertTrue(demoScreenContainer.homeScreen.gotoAndVerifyMMHHomeScreen());
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            Assert.assertTrue(demoScreenContainer.healthRecordsScreen.verifyRecordsIOS(TestDataUtil.getValue(strRecordOption), lstRecords));
            demoScreenContainer.healthRecordsScreen.tapRecordViewIOS(lstRecords);
            Assert.assertTrue(demoScreenContainer.healthRecordsScreen.verifyRecordDetailsIOS(lstDetails));
        }
    }

    @And("I should see Pathology Tests Explanation under Help")
    public void iShouldSeePathologyTestsExplanationUnderHelp() {
        demoScreenContainer.healthRecordsScreen.tapHelp();
        Assert.assertTrue(demoScreenContainer.healthRecordsScreen.verifyPathologyTestsExplained());
        demoScreenContainer.healthRecordsScreen.tapClose();
    }

    @And("I select the {string} for {string}")
    public void iSelectTheFor(String strMedicationDetails, String strPickUpMethod) {
        List<String> lstMedicationDetails = TestDataUtil.getListOfValue(strMedicationDetails);
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            demoScreenContainer.repeatRequestPrescriptionScreen.selectRepeatNewPrescription();
            demoScreenContainer.repeatRequestPrescriptionScreen.selectLocation(lstMedicationDetails.get(0));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectProvider(lstMedicationDetails.get(1));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectMedications(lstMedicationDetails.get(2));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectPickUpMethod(lstMedicationDetails.get(3));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectUrgency(lstMedicationDetails.get(4));
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            demoScreenContainer.repeatRequestPrescriptionScreen.selectLocationIOS(lstMedicationDetails.get(0));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectProviderIOS(lstMedicationDetails.get(1));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectMedicationsIOS(lstMedicationDetails.get(2));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectPickUpMethodIOS(lstMedicationDetails.get(3));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectUrgencyIOS(lstMedicationDetails.get(4));
        }
    }

    @And("I enter {string} and accept the terms & conditions")
    public void iEnterAndAcceptTheTermsConditions(String strMessage) {
        demoScreenContainer.repeatRequestPrescriptionScreen.enterMessage(TestDataUtil.getValue(strMessage));
        demoScreenContainer.repeatRequestPrescriptionScreen.tapTermsAndConditions();
    }

    @When("I Send Prescription Request through pay at health centre")
    public void iSendPrescriptionRequestThroughPayAtHealthCentre() {
        demoScreenContainer.repeatRequestPrescriptionScreen.tapSendPrescriptionRequest();
        demoScreenContainer.appointmentsScreen.tapPayHealthCentre();
    }

    @Then("I should see Repeat prescription request sent successfully popup message")
    public void iShouldSeeRepeatPrescriptionRequestSentSuccessfullyPopupMessage() {
        Assert.assertTrue(demoScreenContainer.repeatRequestPrescriptionScreen.verifyRepeatPrescriptionRequestInformation());
        demoScreenContainer.appointmentsScreen.tapOK();
    }

    @And("I should see {string} displayed under Service Tab")
    public void iShouldSeeDisplayedUnderServiceTab(String strStatusDetails) {
        List<String> lstStatusDetails = TestDataUtil.getListOfValue(strStatusDetails);
        Assert.assertTrue(demoScreenContainer.repeatRequestPrescriptionScreen.verifyRPStatus(lstStatusDetails));
    }

    @And("I select the {string} to send script")
    public void iSelectTheToSendScript(String strPharmacyDetails) {
        List<String> lstPharmacyDetails = TestDataUtil.getListOfValue(strPharmacyDetails);
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            if (strPharmacyDetails.contains("SEND_SCRIPT_TO_PHARMACY")) {
                demoScreenContainer.repeatRequestPrescriptionScreen.selectPharmacy(lstPharmacyDetails);
            } else if (strPharmacyDetails.contains("DELIVERY_MED_BY_PHARMACY")) {
                demoScreenContainer.repeatRequestPrescriptionScreen.selectMedByPharmacy(lstPharmacyDetails);
            } else if (strPharmacyDetails.contains("DELIVER_VIA_ZOOM_PHARMACY")) {
                demoScreenContainer.repeatRequestPrescriptionScreen.selectDeliveryAddress(lstPharmacyDetails);
            }
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            if (strPharmacyDetails.contains("SEND_SCRIPT_TO_PHARMACY")) {
                demoScreenContainer.repeatRequestPrescriptionScreen.selectPharmacyIOS(lstPharmacyDetails);
            } else if (strPharmacyDetails.contains("DELIVERY_MED_BY_PHARMACY")) {
                demoScreenContainer.repeatRequestPrescriptionScreen.selectMedByPharmacyIOS(lstPharmacyDetails);
            } else if (strPharmacyDetails.contains("DELIVER_VIA_ZOOM_PHARMACY")) {
                demoScreenContainer.repeatRequestPrescriptionScreen.selectDeliveryAddress(lstPharmacyDetails);
            }
        }
    }

    @And("I Send Prescription Request")
    public void iSendPrescriptionRequest() {
        demoScreenContainer.repeatRequestPrescriptionScreen.tapSendPrescriptionRequest();

    }

    @And("I tap on {string} tab")
    public void iTapOnTab(String strTab) {
        demoScreenContainer.messageScreen.tapTabInInbox(TestDataUtil.getValue(strTab));
    }

    @And("I select the {string} for Patient Sending Message")
    public void iSelectTheForPatientSendingMessage(String strMessageDetails) {
        List<String> lstMessageDetails = TestDataUtil.getListOfValue(strMessageDetails);
        demoScreenContainer.messageScreen.tapCompose();
        demoScreenContainer.messageScreen.selectLocation(lstMessageDetails.get(0));
        demoScreenContainer.messageScreen.selectService(lstMessageDetails.get(1));
        demoScreenContainer.messageScreen.verifyInformation();
        demoScreenContainer.appointmentsScreen.tapOK();
        demoScreenContainer.messageScreen.selectRole(lstMessageDetails.get(2));
        demoScreenContainer.messageScreen.selectStaff(lstMessageDetails.get(3));
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            Assert.assertTrue(demoScreenContainer.messageScreen.verifyDetails(lstMessageDetails));
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            Assert.assertTrue(demoScreenContainer.messageScreen.verifyDetailsIOS(lstMessageDetails));
        }
    }

    @And("I enter {string} and attach the file")
    public void iEnterAndAttachTheFile(String strMessageAndImage) {
        List<String> lstMessageDetails = TestDataUtil.getListOfValue(strMessageAndImage);
        demoScreenContainer.messageScreen.enterMessage(TestDataUtil.getValue(lstMessageDetails.get(0)));
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            demoScreenContainer.messageScreen.uploadFile(lstMessageDetails.get(1));
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            demoScreenContainer.messageScreen.uploadFileIOS(lstMessageDetails.get(1));
        }
    }

    @When("I tap send message button")
    public void iTapSendMessageButton() {
        demoScreenContainer.messageScreen.tapSend();
    }

    @Given("I am on Service Screen")
    public void iAmOnServiceScreen() {
        Assert.assertTrue(demoScreenContainer.appointmentsScreen.verifyServiceScreen());
    }

    @When("I cancel the created appointment")
    public void iCancelTheCreatedAppointment() {
        demoScreenContainer.appointmentsScreen.tapCancelAppointment();
    }

    @Then("I should see Appointment cancelled message")
    public void iShouldSeeAppointmentCancelledMessage() {
        Assert.assertTrue(demoScreenContainer.appointmentsScreen.verifyCancelMessage());
        demoScreenContainer.appointmentsScreen.tapOK();
    }

    @Then("I should Message sent Successfully info message")
    public void iShouldMessageSentSuccessfullyInfoMessage() {
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            // f425: the step used to pass unconditionally (assert commented out).
            // 8.8.1 probe 881home2-msgFeedbackS1-v1 (2026-12-19 23:25-23:29): after SEND the
            // Request compose page shows a loading overlay ~40-50 s and then returns to the
            // Inbox list; no success text ('Your Message has been sent Successfully') was
            // published in the UI tree during or after the send (successFeedbackSeen=false).
            // The legacy assertion is restored honestly so the absence of the expected
            // feedback fails the scenario instead of passing vacuously.
            Assert.assertTrue(demoScreenContainer.messageScreen.verifySuccessfullMessage());
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
//            Assert.assertTrue(demoScreenContainer.messageScreen.verifySuccessfullMessageIOS());
        }
    }

    @And("I should see sent {string} under {string} tab")
    public void iShouldSeeSentUnderTab(String strMessageDetails, String strTab) {
        List<String> lstMessageDetails = TestDataUtil.getListOfValue(strMessageDetails);
        demoScreenContainer.messageScreen.tapTabInInbox(TestDataUtil.getValue(strTab));
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            Assert.assertTrue(demoScreenContainer.messageScreen.verifySentMessage(lstMessageDetails));
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            Assert.assertTrue(demoScreenContainer.messageScreen.verifySentMessageIOS(lstMessageDetails));
        }

    }

    @And("I select the {string} for Doctor Sending Message")
    public void iSelectTheForDoctorSendingMessage(String strMessageDetails) {
        List<String> lstMessageDetails = TestDataUtil.getListOfValue(strMessageDetails);
        demoScreenContainer.messageScreen.tapCompose();
        demoScreenContainer.messageScreen.selectLocation(lstMessageDetails.get(0));
        demoScreenContainer.messageScreen.selectService(lstMessageDetails.get(1));
        demoScreenContainer.messageScreen.verifyInformation();
        demoScreenContainer.appointmentsScreen.tapOK();
        demoScreenContainer.messageScreen.selectRole(lstMessageDetails.get(2));
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            demoScreenContainer.messageScreen.enterPatient(lstMessageDetails.get(3));
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            demoScreenContainer.messageScreen.enterPatientIOS(lstMessageDetails.get(3));
        }
//        Assert.assertTrue(demoScreenContainer.messageScreen.verifyDetails(lstMessageDetails));
    }

    @Then("I tap on logout icon in Home screen")
    public void iTapOnLogoutIconInHomeScreen() {
        demoScreenContainer.homeScreen.tapLogout();
        Assert.assertTrue(demoScreenContainer.loginScreen.verifyMMHLoginScreen());
    }

    @Then("I should see {string} received by patient")
    public void iShouldSeeReceivedByPatient(String strReceivedMessageDetails) {
        List<String> lstReceivedMessageDetails = TestDataUtil.getListOfValue(strReceivedMessageDetails);
        Assert.assertTrue(demoScreenContainer.messageScreen.verifyReceivedMessage(lstReceivedMessageDetails));
    }

    @And("I tap on {string} to view the details")
    public void iTapOnToViewTheDetails(String strReceivedMessageDetails) {
        List<String> lstReceivedMessageDetails = TestDataUtil.getListOfValue(strReceivedMessageDetails);
        demoScreenContainer.messageScreen.tapReceivedMessage(lstReceivedMessageDetails);
    }

    @And("I tap on on attached file and file gets downloaded")
    public void iTapOnOnAttachedFileAndFileGetsDownloaded() {
        demoScreenContainer.messageScreen.tapAttachedFile();
        // f425 audit: verifyDownloadedFile() returned a boolean that was never asserted.
        Assert.assertTrue(demoScreenContainer.messageScreen.verifyDownloadedFile());
    }

    @When("I tap Achieve icon for the specific message")
    public void iTapAchieveIconForTheSpecificMessage() {
        demoScreenContainer.messageScreen.tapArchiveIcon();
        demoScreenContainer.messageScreen.verifyInformation();
        demoScreenContainer.messageScreen.tapYes();
    }

    @Then("I should see specific {string} navigate to {string} message")
    public void iShouldSeeSpecificMessageNavigateToArchiveMessage(String strReceivedMessageDetails, String strTab) {
        List<String> lstReceivedMessageDetails = TestDataUtil.getListOfValue(strReceivedMessageDetails);
        demoScreenContainer.messageScreen.tapTabInInbox(TestDataUtil.getValue(strTab));
        if (strReceivedMessageDetails.contains("REPLY_MESSAGE")) {
            // f425 audit: the reply verification result was ignored (no assert).
            Assert.assertTrue(demoScreenContainer.messageScreen.verifyReplyMessage(lstReceivedMessageDetails));
        } else {
            Assert.assertTrue(demoScreenContainer.messageScreen.verifyReceivedMessage(lstReceivedMessageDetails));
        }
    }

    @And("I tap Reply and enter {string}")
    public void iTapReplyAndEnter(String strReplyMessageDetails) {
        List<String> lstReplyMessageDetails = TestDataUtil.getListOfValue(strReplyMessageDetails);
        demoScreenContainer.messageScreen.tapReplyIcon();
        demoScreenContainer.messageScreen.enterReplyMessage(TestDataUtil.getValue(lstReplyMessageDetails.get(1)));
    }


    @And("I should see specific {string} in details")
    public void iShouldSeeSpecificInDetails(String strReceivedMessageDetails) {
        List<String> lstReceivedMessageDetails = TestDataUtil.getListOfValue(strReceivedMessageDetails);
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            Assert.assertTrue(demoScreenContainer.messageScreen.verifySpecificMsgDetails(lstReceivedMessageDetails));
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            if (strReceivedMessageDetails.contains("GROUP_MESSAGE")) {
                Assert.assertTrue(demoScreenContainer.messageScreen.verifyGroupMsgDetailsIOS(lstReceivedMessageDetails));
            } else {
                Assert.assertTrue(demoScreenContainer.messageScreen.verifySpecificMsgDetailsIOS(lstReceivedMessageDetails));
            }
        }
    }

    @And("I tap on Notification icon in Home screen")
    public void iTapOnNotificationIconInHomeScreen() {

        demoScreenContainer.messageScreen.tapNotification();
    }

    @And("I switch to Account to Account payment method")
    public void iSwitchToAccountToAccountPaymentMethod() {
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            Assert.assertTrue(demoScreenContainer.repeatRequestPrescriptionScreen.selectAccountToAccount());
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            demoScreenContainer.repeatRequestPrescriptionScreen.selectAccountToAccountIOS();
        }
    }


    @When("I enter the Account{string} and Next")
    public void iEnterTheAccountAndNext(String strDetails) {
        List <String> lstDetails=TestDataUtil.getListOfValue(strDetails);
        demoScreenContainer.repeatRequestPrescriptionScreen.enterCustomerNumber(lstDetails.get(1));
        demoScreenContainer.repeatRequestPrescriptionScreen.enterPassword(lstDetails.get(2));
        Assert.assertTrue(demoScreenContainer.repeatRequestPrescriptionScreen.clickNext());
    }


    @Then("I should select the Bank account {string}")
    public void iShouldSelectTheBankAccount(String strBankAccount) {
        List <String> lstDetails=TestDataUtil.getListOfValue(strBankAccount);
//        Assert.assertTrue(demoScreenContainer.repeatRequestPrescriptionScreen.selectBankAccount(lstDetails.get(3)));
        Assert.assertTrue(demoScreenContainer.repeatRequestPrescriptionScreen.clickNext());
        Assert.assertTrue(demoScreenContainer.repeatRequestPrescriptionScreen.clickNext());
//        Assert.assertTrue(demoScreenContainer.repeatRequestPrescriptionScreen.clickNext());

    }

    @And("I select bank {string} and Next")
    public void iSelectBankAndNext(String strDetails) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strDetails);
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            Assert.assertTrue(demoScreenContainer.repeatRequestPrescriptionScreen.selectBank(lstDetails.get(0)));
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            Assert.assertTrue(demoScreenContainer.repeatRequestPrescriptionScreen.selectBankIOS(lstDetails.get(0)));
        }
    }

    @Then("I should see the Transaction Approved message for AtoA Payment")
    public void iShouldSeeTheTransactionApprovedMessageForAAPayment() {
        Assert.assertTrue(demoScreenContainer.repeatRequestPrescriptionScreen.verifyPaymentStatus());
        demoScreenContainer.appointmentsScreen.tapContinue();
    }

    @When("I Send Prescription Request through pay at health centre for zero payment")
    public void iSendPrescriptionRequestThroughPayAtHealthCentreForZeroPayment() {
        demoScreenContainer.repeatRequestPrescriptionScreen.tapSendPrescriptionRequest();
    }

    @And("I tap ok button on popup")
    public void iTapOkButtonOnPopup() {
        demoScreenContainer.appointmentsScreen.tapOK();
    }


    @And("I select the {string} for Patient Sending Message {string}")
    public void iSelectTheForPatientSendingMessage(String strMessageDetails, String strVerifyMessageDetails) {
        List<String> lstMessageDetails = TestDataUtil.getListOfValue(strMessageDetails);
        List<String> lstVerifyMessageDetails = TestDataUtil.getListOfValue(strVerifyMessageDetails);
        demoScreenContainer.messageScreen.tapCompose();
        demoScreenContainer.messageScreen.selectLocation(lstMessageDetails.get(0));
        demoScreenContainer.messageScreen.selectService(lstMessageDetails.get(1));
        demoScreenContainer.messageScreen.verifyInformation();
        demoScreenContainer.appointmentsScreen.tapOK();
        demoScreenContainer.messageScreen.selectRole(lstMessageDetails.get(2));
        demoScreenContainer.messageScreen.selectStaff(lstMessageDetails.get(3));
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            Assert.assertTrue(demoScreenContainer.messageScreen.verifyDetails(lstVerifyMessageDetails));
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            Assert.assertTrue(demoScreenContainer.messageScreen.verifyDetailsIOS(lstVerifyMessageDetails));
        }
    }

    @When("I enter the video Appointment {string} {string}")
    public void iEnterTheVideoAppointment(String strAppointment, String strAppointmentDetails) {
        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strAppointmentDetails);
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            demoScreenContainer.appointmentsScreen.selectLocation(lstAppointmentDetails.get(0));
            demoScreenContainer.appointmentsScreen.selectAppointmentsPolicy();
            demoScreenContainer.appointmentsScreen.selectProvider(lstAppointmentDetails.get(1));
            demoScreenContainer.appointmentsScreen.tapNoInAppointmentPreScreening();
            demoScreenContainer.appointmentsScreen.selectAppointmentDate(lstAppointmentDetails.get(1), lstAppointmentDetails.get(2));
            demoScreenContainer.appointmentsScreen.selectAppointmentOption(TestDataUtil.getValue(strAppointment));
            demoScreenContainer.appointmentsScreen.selectAvailableTimeSlot();
//            demoScreenContainer.appointmentsScreen.selectAppointmentVideoCallOptions(TestDataUtil.getValue(lstAppointmentDetails.get(3)));
            demoScreenContainer.appointmentsScreen.selectReason(lstAppointmentDetails.get(4));
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            demoScreenContainer.appointmentsScreen.selectLocationIOS(lstAppointmentDetails.get(0));
            demoScreenContainer.appointmentsScreen.tapNoInAppointmentPreScreening();
            demoScreenContainer.appointmentsScreen.selectProviderIOS(lstAppointmentDetails.get(1));
            demoScreenContainer.appointmentsScreen.selectAppointmentDateIOS(lstAppointmentDetails.get(1), lstAppointmentDetails.get(2));
            demoScreenContainer.appointmentsScreen.selectAppointmentOptionIOS(TestDataUtil.getValue(strAppointment));
            demoScreenContainer.appointmentsScreen.selectAvailableTimeSlotIOS();
            demoScreenContainer.appointmentsScreen.selectReasonIOS(lstAppointmentDetails.get(3));
        }


    }

    @Then("I should see Health Summary Page and Click Export icon")
    public void iShouldSeeHealthSummaryPageAndClickExportIcon() {
        demoScreenContainer.appointmentsScreen.selectHealthSummaryExport();

    }

    @And("I enter the {string} {string} based on Rule A")
    public void iEnterTheBasedOnRuleA(String strAppointment, String strAppointmentDetails) {
        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strAppointmentDetails);
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            demoScreenContainer.appointmentsScreen.VerifyBannerMessage(lstAppointmentDetails.get(4));
            demoScreenContainer.appointmentsScreen.VerifyAllLocationDisplayed(TestDataUtil.getListOfValue(strAppointmentDetails));
            demoScreenContainer.appointmentsScreen.selectLocation(lstAppointmentDetails.get(0));
            demoScreenContainer.appointmentsScreen.selectAppointmentsPolicy();
            demoScreenContainer.appointmentsScreen.selectProvider(lstAppointmentDetails.get(1));
            demoScreenContainer.appointmentsScreen.tapNoInAppointmentPreScreening();
            demoScreenContainer.appointmentsScreen.selectAppointmentDate(lstAppointmentDetails.get(1), lstAppointmentDetails.get(2));
            demoScreenContainer.appointmentsScreen.selectAppointmentOption(TestDataUtil.getValue(strAppointment));
            demoScreenContainer.appointmentsScreen.selectAvailableTimeSlot();
            demoScreenContainer.appointmentsScreen.selectReason(lstAppointmentDetails.get(3));
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            demoScreenContainer.appointmentsScreen.selectLocationIOS(lstAppointmentDetails.get(0));
            demoScreenContainer.appointmentsScreen.tapNoInAppointmentPreScreening();
            demoScreenContainer.appointmentsScreen.selectProviderIOS(lstAppointmentDetails.get(1));
            demoScreenContainer.appointmentsScreen.selectAppointmentDateIOS(lstAppointmentDetails.get(1), lstAppointmentDetails.get(2));
            demoScreenContainer.appointmentsScreen.selectAppointmentOptionIOS(TestDataUtil.getValue(strAppointment));
            demoScreenContainer.appointmentsScreen.selectAvailableTimeSlotIOS();
            demoScreenContainer.appointmentsScreen.selectReasonIOS(lstAppointmentDetails.get(3));
        }


    }

    @And("I enter the {string} {string} based on Rule B")
    public void iEnterTheBasedOnRuleB(String strAppointment, String strAppointmentDetails) {
        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strAppointmentDetails);
        System.out.println(">>>>>>>>>"+lstAppointmentDetails);
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            demoScreenContainer.appointmentsScreen.VerifyBannerMessage(lstAppointmentDetails.get(4));
//            demoScreenContainer.appointmentsScreen.VerifydefaultLocationDisplayed(TestDataUtil.getListOfValue(strAppointmentDetails));
            demoScreenContainer.appointmentsScreen.selectLocation(lstAppointmentDetails.get(0));
            demoScreenContainer.appointmentsScreen.selectAppointmentsPolicy();
            demoScreenContainer.appointmentsScreen.selectProvider(lstAppointmentDetails.get(1));
            demoScreenContainer.appointmentsScreen.tapNoInAppointmentPreScreening();
            demoScreenContainer.appointmentsScreen.selectAppointmentDate(lstAppointmentDetails.get(1), lstAppointmentDetails.get(2));
            demoScreenContainer.appointmentsScreen.selectAppointmentOption(TestDataUtil.getValue(strAppointment));
            demoScreenContainer.appointmentsScreen.selectAvailableTimeSlot();
            demoScreenContainer.appointmentsScreen.selectReason(lstAppointmentDetails.get(3));
        }

    }

    @When("I enter the video Appointment {string} {string} based on Rule C")
    public void iEnterTheVideoAppointmentBasedOnRuleC(String strAppointment, String strAppointmentDetails) {

        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strAppointmentDetails);
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            demoScreenContainer.appointmentsScreen.selectLocation(lstAppointmentDetails.get(0));
            demoScreenContainer.appointmentsScreen.selectAppointmentsPolicy();
            demoScreenContainer.appointmentsScreen.selectProvider(lstAppointmentDetails.get(1));
            demoScreenContainer.appointmentsScreen.tapNoInAppointmentPreScreening();
            demoScreenContainer.appointmentsScreen.selectAppointmentDate(lstAppointmentDetails.get(1), lstAppointmentDetails.get(2));
            demoScreenContainer.appointmentsScreen.selectAppointmentOption(TestDataUtil.getValue(strAppointment));
            demoScreenContainer.appointmentsScreen.selectAvailableTimeSlot();
            demoScreenContainer.appointmentsScreen.selectAppointmentVideoCallOptions(TestDataUtil.getValue(lstAppointmentDetails.get(3)));
            demoScreenContainer.appointmentsScreen.selectReason(lstAppointmentDetails.get(4));
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            demoScreenContainer.appointmentsScreen.selectLocationIOS(lstAppointmentDetails.get(0));
            demoScreenContainer.appointmentsScreen.tapNoInAppointmentPreScreening();
            demoScreenContainer.appointmentsScreen.selectProviderIOS(lstAppointmentDetails.get(1));
            demoScreenContainer.appointmentsScreen.selectAppointmentDateIOS(lstAppointmentDetails.get(1), lstAppointmentDetails.get(2));
            demoScreenContainer.appointmentsScreen.selectAppointmentOptionIOS(TestDataUtil.getValue(strAppointment));
            demoScreenContainer.appointmentsScreen.selectAvailableTimeSlotIOS();
            demoScreenContainer.appointmentsScreen.selectReasonIOS(lstAppointmentDetails.get(3));
        }



    }
    @And("I select the {string} for {string} based on Rule A")
    public void iSelectTheForBasedOnRuleA(String strMedicationDetails,String strdata) {
        List<String> lstMedicationDetails = TestDataUtil.getListOfValue(strMedicationDetails);
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            demoScreenContainer.repeatRequestPrescriptionScreen.selectRepeatNewPrescription();
            demoScreenContainer.repeatRequestPrescriptionScreen.verifyAllLocationDisplayed(TestDataUtil.getListOfValue(strMedicationDetails));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectLocation(lstMedicationDetails.get(0));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectProvider(lstMedicationDetails.get(1));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectMedications(lstMedicationDetails.get(2));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectPickUpMethod(lstMedicationDetails.get(3));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectUrgency(lstMedicationDetails.get(4));
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            demoScreenContainer.repeatRequestPrescriptionScreen.selectLocationIOS(lstMedicationDetails.get(0));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectProviderIOS(lstMedicationDetails.get(1));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectMedicationsIOS(lstMedicationDetails.get(2));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectPickUpMethodIOS(lstMedicationDetails.get(3));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectUrgencyIOS(lstMedicationDetails.get(4));
        }




    }

    @And("I select the {string} for {string} based on Rule B")
    public void iSelectTheForBasedOnRuleB(String strMedicationDetails,String strdata) {
        List<String> lstMedicationDetails = TestDataUtil.getListOfValue(strMedicationDetails);
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            demoScreenContainer.repeatRequestPrescriptionScreen.selectRepeatNewPrescription();
//            Assert.assertTrue(demoScreenContainer.repeatRequestPrescriptionScreen.verifyDefaultLocationDisplayed(TestDataUtil.getListOfValue(strMedicationDetails)));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectLocation(lstMedicationDetails.get(0));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectProvider(lstMedicationDetails.get(1));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectMedications(lstMedicationDetails.get(2));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectPickUpMethod(lstMedicationDetails.get(3));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectUrgency(lstMedicationDetails.get(4));
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            demoScreenContainer.repeatRequestPrescriptionScreen.selectLocationIOS(lstMedicationDetails.get(0));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectProviderIOS(lstMedicationDetails.get(1));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectMedicationsIOS(lstMedicationDetails.get(2));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectPickUpMethodIOS(lstMedicationDetails.get(3));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectUrgencyIOS(lstMedicationDetails.get(4));
        }


    }

    @And("I select the {string} for {string} based on Rule C")
    public void iSelectTheForBasedOnRuleC(String strMedicationDetails,String strdata) {
        List<String> lstMedicationDetails = TestDataUtil.getListOfValue(strMedicationDetails);
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            demoScreenContainer.repeatRequestPrescriptionScreen.selectRepeatNewPrescription();
//            Assert.assertTrue(demoScreenContainer.repeatRequestPrescriptionScreen.verifyDefaultLocationDisplayed(TestDataUtil.getListOfValue(strMedicationDetails)));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectLocation(lstMedicationDetails.get(0));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectProvider(lstMedicationDetails.get(1));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectMedications(lstMedicationDetails.get(2));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectPickUpMethod(lstMedicationDetails.get(3));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectUrgency(lstMedicationDetails.get(4));
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            demoScreenContainer.repeatRequestPrescriptionScreen.selectLocationIOS(lstMedicationDetails.get(0));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectProviderIOS(lstMedicationDetails.get(1));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectMedicationsIOS(lstMedicationDetails.get(2));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectPickUpMethodIOS(lstMedicationDetails.get(3));
            demoScreenContainer.repeatRequestPrescriptionScreen.selectUrgencyIOS(lstMedicationDetails.get(4));
        }
    }

    @When("I enter the video Appointment {string} {string} based on Rule D")
    public void iEnterTheVideoAppointmentBasedOnRuleD(String strAppointment, String strAppointmentDetails) {
        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strAppointmentDetails);
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            demoScreenContainer.appointmentsScreen.selectLocation(lstAppointmentDetails.get(0));
            demoScreenContainer.appointmentsScreen.selectAppointmentsPolicy();
            demoScreenContainer.appointmentsScreen.selectProvider(lstAppointmentDetails.get(1));
            demoScreenContainer.appointmentsScreen.tapNoInAppointmentPreScreening();
            demoScreenContainer.appointmentsScreen.selectAppointmentDate(lstAppointmentDetails.get(1), lstAppointmentDetails.get(2));
            demoScreenContainer.appointmentsScreen.selectAppointmentOption(TestDataUtil.getValue(strAppointment));
            demoScreenContainer.appointmentsScreen.selectAvailableTimeSlot();
            demoScreenContainer.appointmentsScreen.selectAppointmentVideoCallOptions(TestDataUtil.getValue(lstAppointmentDetails.get(3)));
            demoScreenContainer.appointmentsScreen.selectReason(lstAppointmentDetails.get(4));
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            demoScreenContainer.appointmentsScreen.selectLocationIOS(lstAppointmentDetails.get(0));
            demoScreenContainer.appointmentsScreen.tapNoInAppointmentPreScreening();
            demoScreenContainer.appointmentsScreen.selectProviderIOS(lstAppointmentDetails.get(1));
            demoScreenContainer.appointmentsScreen.selectAppointmentDateIOS(lstAppointmentDetails.get(1), lstAppointmentDetails.get(2));
            demoScreenContainer.appointmentsScreen.selectAppointmentOptionIOS(TestDataUtil.getValue(strAppointment));
            demoScreenContainer.appointmentsScreen.selectAvailableTimeSlotIOS();
            demoScreenContainer.appointmentsScreen.selectReasonIOS(lstAppointmentDetails.get(3));
        }


    }

    @And("I enter the {string} {string} verify Pre Screening Popup Not Displayed")
    public void iEnterTheVerifyPreScreeningPopupNotDisplayed(String strAppointment, String strAppointmentDetails) {
        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strAppointmentDetails);
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
//            demoScreenContainer.appointmentsScreen.VerifyBannerMessage(lstAppointmentDetails.get(4));
            demoScreenContainer.appointmentsScreen.VerifyAllLocationDisplayed(TestDataUtil.getListOfValue(strAppointmentDetails));
            demoScreenContainer.appointmentsScreen.selectLocation(lstAppointmentDetails.get(0));
            demoScreenContainer.appointmentsScreen.selectAppointmentsPolicy();
            demoScreenContainer.appointmentsScreen.selectProvider(lstAppointmentDetails.get(1));
            demoScreenContainer.appointmentsScreen.VerifyAppointmentPreScreeningNotDisplayed();
//            demoScreenContainer.appointmentsScreen.selectAppointmentDate(lstAppointmentDetails.get(1), lstAppointmentDetails.get(2));
//            demoScreenContainer.appointmentsScreen.selectAppointmentOption(TestDataUtil.getValue(strAppointment));
//            demoScreenContainer.appointmentsScreen.selectAvailableTimeSlot();
//            demoScreenContainer.appointmentsScreen.selectReason(lstAppointmentDetails.get(3));
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            demoScreenContainer.appointmentsScreen.selectLocationIOS(lstAppointmentDetails.get(0));
            demoScreenContainer.appointmentsScreen.tapNoInAppointmentPreScreening();
            demoScreenContainer.appointmentsScreen.selectProviderIOS(lstAppointmentDetails.get(1));
            demoScreenContainer.appointmentsScreen.selectAppointmentDateIOS(lstAppointmentDetails.get(1), lstAppointmentDetails.get(2));
            demoScreenContainer.appointmentsScreen.selectAppointmentOptionIOS(TestDataUtil.getValue(strAppointment));
            demoScreenContainer.appointmentsScreen.selectAvailableTimeSlotIOS();
            demoScreenContainer.appointmentsScreen.selectReasonIOS(lstAppointmentDetails.get(3));
        }
        
    }

    @And("I enter the {string} {string} verify Pre Screening Popup Displayed")
    public void iEnterTheVerifyPreScreeningPopupDisplayed(String strAppointment, String strAppointmentDetails) {
        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strAppointmentDetails);
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            demoScreenContainer.appointmentsScreen.VerifyBannerMessage(lstAppointmentDetails.get(4));
            demoScreenContainer.appointmentsScreen.VerifyAllLocationDisplayed(TestDataUtil.getListOfValue(strAppointmentDetails));
            demoScreenContainer.appointmentsScreen.selectLocation(lstAppointmentDetails.get(0));
            demoScreenContainer.appointmentsScreen.selectAppointmentsPolicy();
            demoScreenContainer.appointmentsScreen.selectProvider(lstAppointmentDetails.get(1));
            demoScreenContainer.appointmentsScreen.tapNoInAppointmentPreScreening();
            demoScreenContainer.appointmentsScreen.selectAppointmentDate(lstAppointmentDetails.get(1), lstAppointmentDetails.get(2));
            demoScreenContainer.appointmentsScreen.selectAppointmentOption(TestDataUtil.getValue(strAppointment));
            demoScreenContainer.appointmentsScreen.selectAvailableTimeSlot();
            demoScreenContainer.appointmentsScreen.selectReason(lstAppointmentDetails.get(3));
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            demoScreenContainer.appointmentsScreen.selectLocationIOS(lstAppointmentDetails.get(0));
            demoScreenContainer.appointmentsScreen.tapNoInAppointmentPreScreening();
            demoScreenContainer.appointmentsScreen.selectProviderIOS(lstAppointmentDetails.get(1));
            demoScreenContainer.appointmentsScreen.selectAppointmentDateIOS(lstAppointmentDetails.get(1), lstAppointmentDetails.get(2));
            demoScreenContainer.appointmentsScreen.selectAppointmentOptionIOS(TestDataUtil.getValue(strAppointment));
            demoScreenContainer.appointmentsScreen.selectAvailableTimeSlotIOS();
            demoScreenContainer.appointmentsScreen.selectReasonIOS(lstAppointmentDetails.get(3));
        }

    }

    @When("I enter the video Appointment {string} {string} based on Family Member")
    public void iEnterTheVideoAppointmentBasedOnFamilyMember(String strAppointment, String strAppointmentDetails) {
        List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strAppointmentDetails);
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            demoScreenContainer.appointmentsScreen.selectLocation(lstAppointmentDetails.get(0));
            demoScreenContainer.appointmentsScreen.selectAppointmentsPolicy();
            demoScreenContainer.appointmentsScreen.selectProvider(lstAppointmentDetails.get(1));
            demoScreenContainer.appointmentsScreen.tapNoInAppointmentPreScreening();
            demoScreenContainer.appointmentsScreen.selectAppointmentDate(lstAppointmentDetails.get(1), lstAppointmentDetails.get(2));
            demoScreenContainer.appointmentsScreen.selectAppointmentOption(TestDataUtil.getValue(strAppointment));
            demoScreenContainer.appointmentsScreen.selectAvailableTimeSlot();
            demoScreenContainer.appointmentsScreen.selectAppointmentVideoCallOptions(TestDataUtil.getValue(lstAppointmentDetails.get(3)));
            demoScreenContainer.appointmentsScreen.selectReason(lstAppointmentDetails.get(4));
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            demoScreenContainer.appointmentsScreen.selectLocationIOS(lstAppointmentDetails.get(0));
            demoScreenContainer.appointmentsScreen.tapNoInAppointmentPreScreening();
            demoScreenContainer.appointmentsScreen.selectProviderIOS(lstAppointmentDetails.get(1));
            demoScreenContainer.appointmentsScreen.selectAppointmentDateIOS(lstAppointmentDetails.get(1), lstAppointmentDetails.get(2));
            demoScreenContainer.appointmentsScreen.selectAppointmentOptionIOS(TestDataUtil.getValue(strAppointment));
            demoScreenContainer.appointmentsScreen.selectAvailableTimeSlotIOS();
            demoScreenContainer.appointmentsScreen.selectReasonIOS(lstAppointmentDetails.get(3));
        }
    }

    @When("I tap on Provider Sign-In button")
    public void iTapOnProviderSignInButton() {
        demoScreenContainer.loginScreen.tapProviderSignIn();
    }


}
