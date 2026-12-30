package Happy_Path_Patient_Mobile_App.stepDefinitions;

import cap.utilities.ConnectedServiceTestInbox;
import cap.utilities.EmailOtp;
import cap.utilities.TestDataUtil;
import Happy_Path_Patient_Mobile_App.DemoScreenContainer;
import Happy_Path_Patient_Mobile_App.screens.LoginScreen;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.net.URI;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * All step definitions of the mobile app, in one file like NewWebSteps on the web side.
 * Add new steps here under their module heading; screens come from DemoScreenContainer.
 */
public class MobileSteps {

    private static final String MOBILE_SHEET = "Happy_Path_Patient_Mobile_App";
    private static final int TRUST_PROMPT_WAIT_SECONDS = 30;

    private DemoScreenContainer demoScreenContainer;
    private ConnectedServiceTestInbox referralInbox;

    // Kept between the steps of one scenario
    private boolean helpSupportFooterPageOpen;
    private List<String> healthIndicatorCategories;
    private String healthIndicator;
    /* This run's notes: workbook prefix plus a run id, so checks never match an earlier run's entry. */
    private String bloodPressureNote;
    private String bloodSugarNote;
    private String valueFormNote;
    private String receivedBeforeRefresh;
    /* Taken just before the SIGN IN tap; only newer OTP emails count. */
    private Instant signInTriggeredAt;

    public MobileSteps(DemoScreenContainer demoScreenContainer) {
        this.demoScreenContainer = demoScreenContainer;
    }


    @Given("I am on MMH Login screen")
    public void iAmOnMMHLoginScreen() {
        if (System.getProperty("PLATFORM").equalsIgnoreCase("ios")) {
            Assert.assertTrue(demoScreenContainer.loginScreen.verifyMMHLoginScreenForiOS());
        } else if (System.getProperty("PLATFORM").equalsIgnoreCase("android")) {
            demoScreenContainer.loginScreen.startScenario(LoginScreen.ScenarioStartTarget.LOGIN);
        }
    }

    @When("I open Patient Support from the signed-out MMH screen")
    public void openSignedOutPatientSupport() {
        demoScreenContainer.loginScreen.openSignedOutPatientSupport();
        if (DemoScreenContainer.getMobileDriver() instanceof AndroidDriver) {
            demoScreenContainer.helpSupportScreen.openSupportFromSignInHelp();
        }
    }

    @When("I open the Help and Support page from the MMH Home screen")
    public void iOpenTheHelpAndSupportPage() {
        demoScreenContainer.helpSupportScreen.openFromHome();
    }

    @Then("the Help and Support page {string} opens in Chrome")
    public void theHelpAndSupportPageOpens(String urlKey) {
        demoScreenContainer.helpSupportScreen.verifyPage(value(urlKey));
    }

    @When("I open the page entry {string} from the Help and Support page")
    public void iOpenThePageEntryFromHelpAndSupport(String labelKey) {
        demoScreenContainer.helpSupportScreen.openMenuEntry(value(labelKey));
    }

    @Then("the FAQ page {string} opens in Chrome")
    public void theFaqPageOpens(String urlKey) {
        try {
            demoScreenContainer.helpSupportScreen.verifyPage(value(urlKey));
        } finally {
            // The next scenario expects the app on Home again.
            demoScreenContainer.helpSupportScreen.returnToApp();
        }
    }

    @Then("the public support page {string} opens and, where browser content is exposed, displays content headed {string}")
    public void verifyPublicPatientSupport(String websiteKey, String headingKey) {
        String heading = value(headingKey);
        Assert.assertNotNull(heading, "No support page heading configured");
        if (DemoScreenContainer.getMobileDriver() instanceof AndroidDriver) {
            // Chrome's rendered page content is not exposed in the uiautomator tree on
            // this Appium host (only the address bar is), and the WEBVIEW_chrome context
            // cannot be entered, so the heading is recorded rather than asserted.
            // Verify the destination through the Chrome address bar instead.
            demoScreenContainer.connectedServicesScreen.verifyExternalWebsite(value(websiteKey), null);
            System.out.println("Public support page reached; destination URL verified through the"
                    + " Chrome address bar. Heading not asserted on Android because Chrome page"
                    + " content is not exposed in the native tree. Expected heading: " + heading);
            return;
        }
        By content = By.xpath("//*[self::h1 or self::h2][normalize-space(.)=\"" + heading + "\"]");
        demoScreenContainer.connectedServicesScreen.verifyExternalWebsite(value(websiteKey), content);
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
     * The shared first step: the target-aware start owner brings the app to the
     * expected patient account on Home before the scenario continues. The
     * existing Home assertion below is unchanged.
     */
    @Given("I am on MMH Home screen")
    public void iAmOnMMHHomeScreen() {
        demoScreenContainer.loginScreen.startScenario(LoginScreen.ScenarioStartTarget.PATIENT_HOME);
        Assert.assertTrue(demoScreenContainer.homeScreen.gotoAndVerifyMMHHomeScreen());
    }

    /**
     * Explicit provider entry for the Message doctor chain (Pre-Req 4/5): keeps
     * the provider session and fails SETUP FAILED if no provider Home is shown.
     */
    @Given("I am on the provider Home screen")
    public void iAmOnTheProviderHomeScreen() {
        demoScreenContainer.loginScreen.startScenario(LoginScreen.ScenarioStartTarget.PROVIDER_HOME);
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
        demoScreenContainer.connectedServicesScreen.verifyConnectedServicesPage();
        SoftAssert results = new SoftAssert();
        for (Map<String, String> row : providers.asMaps()) {
            String provider = value(row.get("Provider key"));
            String website = value(row.get("Website key"));
            try {
                demoScreenContainer.connectedServicesScreen.verifyProviderWebsite(provider, website);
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
        demoScreenContainer.connectedServicesScreen.verifySingleProviderWebsite(value(providerKey),
                value(websiteKey));
    }

    @Given("the patient is on the authenticated MMH Home screen")
    public void thePatientIsOnTheAuthenticatedMmhHomeScreen() {
        demoScreenContainer.loginScreen.startScenario(LoginScreen.ScenarioStartTarget.PATIENT_HOME);
        demoScreenContainer.connectedServicesScreen.verifyAuthenticatedHome();
    }

    @When("I open Connected Services from the MMH Home screen")
    public void iOpenConnectedServicesFromTheMmhHomeScreen() {
        demoScreenContainer.connectedServicesScreen.openConnectedServicesFromHome();
    }

    @When("I open Get in touch for Connected Services provider {string}")
    public void iOpenGetInTouchForProvider(String providerKey) {
        demoScreenContainer.connectedServicesScreen.openGetInTouch(value(providerKey));
    }

    @Then("the referral form should have the patient name, phone and email {string} prefilled")
    public void theReferralFormShouldHavePrefilledPatientDetails(String emailKey) {
        demoScreenContainer.connectedServicesScreen.verifyReferralPrefill(value(emailKey));
    }

    @When("I enter referral comments {string} and accept data sharing")
    public void iEnterReferralCommentsAndAcceptDataSharing(String commentsKey) {
        demoScreenContainer.connectedServicesScreen.completeReferral(value(commentsKey));
    }

    @When("I submit the Connected Services referral for test recipient {string}")
    public void iSubmitTheConnectedServicesReferral(String recipientKey) {
        Assert.assertTrue("UAT".equalsIgnoreCase(System.getProperty("env"))
                        && Boolean.getBoolean("connectedServices.sendTestReferrals"),
                "Referral submission requires an approved UAT test route and -DconnectedServices.sendTestReferrals=true");
        String recipient = value(recipientKey);
        Assert.assertTrue(recipient.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+"),
                "The Connected Services test-recipient key must contain an email address");
        referralInbox = new ConnectedServiceTestInbox(recipient);
        referralInbox.markBeforeSubmission();
        demoScreenContainer.connectedServicesScreen.submitReferral();
    }

    @Then("I should see referral confirmation {string} and receive a new PDF email in the test inbox")
    public void iShouldSeeReferralConfirmationAndReceivePdf(String confirmationKey) throws InterruptedException {
        demoScreenContainer.connectedServicesScreen.verifyReferralSuccess(value(confirmationKey));
        Assert.assertNotNull(referralInbox, "The test inbox was not checked before submitting");
        referralInbox.awaitPdfReceipt();
    }

    @Then("the Connected Services contact site {string} should open")
    public void theConnectedServicesContactSiteShouldOpen(String websiteKey) {
        demoScreenContainer.connectedServicesScreen.verifyExternalContactWebsite(value(websiteKey));
    }

    @Then("dashboard tile {string} has no new badge and the layout matches {string}")
    public void theDashboardTileAndLayoutMatch(String tileKey, String layoutKey) {
        demoScreenContainer.connectedServicesScreen.verifySeekTile(value(tileKey),
                Arrays.asList(value(layoutKey).split("\\|")));
    }

    @When("I open the mobile dashboard tile {string}")
    public void iOpenTheMobileDashboardTile(String tileKey) {
        demoScreenContainer.connectedServicesScreen.openDashboardTile(value(tileKey));
    }

    @Then("the Seek My Health site {string} opens in the browser without another login")
    public void theSeekMyHealthSiteOpensWithoutAnotherLogin(String siteKey) {
        demoScreenContainer.connectedServicesScreen.verifySeekSession(value(siteKey));
    }

    @When("I search Seek My Health {string} using {string} and open article {string}")
    public void iSearchSeekMyHealthAndOpenArticle(String siteKey, String searchKey, String titleKey) {
        demoScreenContainer.connectedServicesScreen.searchAndOpenArticle(value(siteKey), value(searchKey),
                value(titleKey));
    }

    @And("I bookmark article {string} on Seek My Health {string} and open its print preview")
    public void iBookmarkAndPrintTheSeekArticle(String titleKey, String siteKey) {
        demoScreenContainer.connectedServicesScreen.bookmarkAndPrint(value(siteKey), value(titleKey));
    }

    @Then("I can reopen the same Seek My Health article {string} from My Bookmarks on {string}")
    public void iCanReopenTheArticleFromMyBookmarks(String titleKey, String siteKey) {
        demoScreenContainer.connectedServicesScreen.reopenBookmarkedArticle(value(siteKey), value(titleKey));
    }

    @Then("the article {string} pre-shared by provider {string} in email {string} opens from the test inbox for {string} on {string}")
    public void iOpenThePreSharedArticle(String titleKey, String senderKey, String subjectKey,
                                       String recipientKey, String siteKey) {
        String site = value(siteKey);
        String title = value(titleKey);
        ConnectedServiceTestInbox inbox = new ConnectedServiceTestInbox(value(recipientKey),
                value(subjectKey), "MMH_SHARED_ARTICLE_TEST_IMAP_");
        URI link = inbox.findPreSharedArticle(value(senderKey), site);
        demoScreenContainer.connectedServicesScreen.openSharedArticle(site, link, title);
    }

    @Then("I can return from Seek My Health {string} to authenticated MMH Home")
    public void iCanReturnToAuthenticatedMmhHome(String siteKey) {
        demoScreenContainer.connectedServicesScreen.returnToMmh(value(siteKey));
    }

    @When("I open the MedicAlert join site {string}")
    public void iOpenTheMedicAlertJoinSite(String websiteKey) {
        demoScreenContainer.connectedServicesScreen.openMedicAlertJoin(value(websiteKey));
    }

    @Then("I can submit a MedicAlert test enrolment from {string} on {string} using {string}")
    public void iCanSubmitATestEnrolment(String publicSiteKey, String testSiteKey, String formKey) {
        demoScreenContainer.connectedServicesScreen.submitTestEnrolment(value(publicSiteKey), value(testSiteKey),
                value(formKey), this::value);
    }

    @When("I open the MedicAlert email and activation code form")
    public void iOpenTheLegacyMedicAlertActivation() {
        demoScreenContainer.connectedServicesScreen.openLegacyActivation();
    }

    @Then("I can activate the MedicAlert test profile, verify its emergency sections and open PDF preview on {string} using {string}")
    public void iCanActivateAndPrintTheTestProfile(String testSiteKey, String profileKey) {
        demoScreenContainer.connectedServicesScreen.activateAndPrintTestProfile(value(testSiteKey),
                value(profileKey), this::value);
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
            demoScreenContainer.appointmentsScreen.selectAppointmentDateAndSlot(lstAppointmentDetails.get(1), lstAppointmentDetails.get(2), TestDataUtil.getValue(strAppointment));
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
        demoScreenContainer.loginScreen.startScenario(LoginScreen.ScenarioStartTarget.CONTINUES);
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
        demoScreenContainer.loginScreen.startScenario(LoginScreen.ScenarioStartTarget.CONTINUES);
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
        demoScreenContainer.loginScreen.startScenario(LoginScreen.ScenarioStartTarget.CONTINUES);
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
            // i087 live probe 2026-12-20 00:07-00:12: after the ~35-45 s send the app
            // returns to the Inbox list and shows the success TextView 'Your Message has
            // been sent Successfully' (displayed=true) for a short toast-like window.
            // tapSend() now polls for that TextView together with the page settle and
            // captures its exact text, so this assertion checks real UI feedback.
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

    @When("I save {string} in {string} of the Settings tab")
    public void iSaveTheMessageSetting(String strText, String strSetting) {
        demoScreenContainer.messageScreen.openMessageSetting(strSetting);
        demoScreenContainer.messageScreen.enterSettingText(TestDataUtil.getValue(strText));
        demoScreenContainer.messageScreen.saveMessageSetting(strSetting);
    }

    @When("I turn on {string} in the Settings tab with the message {string}")
    public void iTurnOnTheMessageSetting(String strSetting, String strText) {
        demoScreenContainer.messageScreen.openMessageSetting(strSetting);
        demoScreenContainer.messageScreen.setMessageSettingSwitch(true);
        demoScreenContainer.messageScreen.enterSettingText(TestDataUtil.getValue(strText));
        demoScreenContainer.messageScreen.saveMessageSetting(strSetting);
    }

    @When("I turn on {string} in the Settings tab from today to tomorrow with the message {string}")
    public void iTurnOnOutOfOffice(String strSetting, String strText) {
        demoScreenContainer.messageScreen.openMessageSetting(strSetting);
        demoScreenContainer.messageScreen.setMessageSettingSwitch(true);
        demoScreenContainer.messageScreen.setOutOfOfficeFromTodayToTomorrow();
        demoScreenContainer.messageScreen.enterSettingText(TestDataUtil.getValue(strText));
        demoScreenContainer.messageScreen.saveMessageSetting(strSetting);
    }

    @When("I turn off {string} in the Settings tab")
    public void iTurnOffTheMessageSetting(String strSetting) {
        demoScreenContainer.messageScreen.openMessageSetting(strSetting);
        demoScreenContainer.messageScreen.setMessageSettingSwitch(false);
        demoScreenContainer.messageScreen.saveMessageSetting(strSetting);
    }

    @Then("{string} in the Settings tab should be on with the message {string}")
    public void theMessageSettingShouldBeOn(String strSetting, String strText) {
        demoScreenContainer.messageScreen.openMessageSetting(strSetting);
        Assert.assertEquals(demoScreenContainer.messageScreen.settingText(), TestDataUtil.getValue(strText),
                "Saved message of " + strSetting);
        Assert.assertTrue(demoScreenContainer.messageScreen.isMessageSettingOn(), strSetting + " is not on");
    }

    @Then("{string} in the Settings tab should be off")
    public void theMessageSettingShouldBeOff(String strSetting) {
        demoScreenContainer.messageScreen.openMessageSetting(strSetting);
        Assert.assertFalse(demoScreenContainer.messageScreen.isMessageSettingOn(), strSetting + " is still on");
    }

    @Then("the new message should already contain {string}")
    public void theNewMessageShouldAlreadyContain(String strText) {
        String text = demoScreenContainer.messageScreen.newMessageText();
        String expected = TestDataUtil.getValue(strText);
        Assert.assertTrue(text.contains(expected), "Expected \"" + expected + "\" in the new message, found: " + text);
    }

    @Then("I should see the automatic answer {string} in the Inbox")
    public void iShouldSeeTheAutomaticAnswerInTheInbox(String strText) {
        String expected = TestDataUtil.getValue(strText);
        Assert.assertTrue(demoScreenContainer.messageScreen.waitForMessageInInbox(expected),
                "No message with \"" + expected + "\" in the Inbox");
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

    // ALEX appointments. Steps take the values from the feature file.
    @When("I book an ALEX appointment {string} on free day {int} with {string} at {string} as {string} for the reason {string}")
    public void iBookAnAlexAppointment(String strRoute, int freeDay, String strProvider, String strLocation,
                                       String strType, String strReason) {
        demoScreenContainer.appointmentsScreen.bookAlexAppointment(strRoute, strLocation, strProvider, strType,
                strReason, freeDay);
    }

    @Then("the ALEX Confirm page shows the chosen provider, date and time with {string}, {string} and {string}")
    public void theAlexConfirmPageShows(String strLocation, String strType, String strReason) {
        demoScreenContainer.appointmentsScreen.verifyAlexConfirmPage(strLocation, strType, strReason);
    }

    @When("I accept the terms and confirm the ALEX appointment with Pay at Health Centre")
    public void iConfirmTheAlexAppointment() {
        demoScreenContainer.appointmentsScreen.confirmAlexAppointmentPayAtHealthCentre();
    }

    @Then("the ALEX appointment is listed under Future as {string} at {string} for {string}")
    public void theAlexAppointmentIsListed(String strStatus, String strLocation, String strReason) {
        Assert.assertTrue(demoScreenContainer.appointmentsScreen.isAlexAppointmentInFutureList(strStatus, strLocation,
                strReason), "The booked appointment is not in the Future list as " + strStatus);
    }

    @When("I look up ALEX times at {string} for the reason {string} then {string} is listed and {string} is not")
    public void onlyProvidersOfTheLocationAreListed(String strLocation, String strReason, String strListed,
                                                    String strNotListed) {
        List<String> texts = demoScreenContainer.appointmentsScreen.alexTextsAtLocation(strLocation, strReason);
        Assert.assertTrue(texts.contains(strListed), strListed + " is not listed at " + strLocation + ": " + texts);
        Assert.assertFalse(texts.contains(strNotListed), strNotListed + " is listed at " + strLocation);
    }

    @Then("ALEX times at {string} for the reason {string} can be booked as {string}, {string} and {string}")
    public void timesCanBeBookedAs(String strLocation, String strReason, String strType1, String strType2,
                                   String strType3) {
        List<String> texts = demoScreenContainer.appointmentsScreen.alexTextsAtLocation(strLocation, strReason);
        Assert.assertTrue(texts.containsAll(List.of(strType1, strType2, strType3)), "Appointment types offered: " + texts);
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
            demoScreenContainer.appointmentsScreen.selectAppointmentDateAndSlot(lstAppointmentDetails.get(1), lstAppointmentDetails.get(2), TestDataUtil.getValue(strAppointment));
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
        Assert.assertTrue(demoScreenContainer.healthRecordsScreen.exportHealthSummary(),
                "Export on Health Summary did not open the summary PDF");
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
            demoScreenContainer.appointmentsScreen.selectAppointmentDateAndSlot(lstAppointmentDetails.get(1), lstAppointmentDetails.get(2), TestDataUtil.getValue(strAppointment));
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
            demoScreenContainer.appointmentsScreen.selectAppointmentDateAndSlot(lstAppointmentDetails.get(1), lstAppointmentDetails.get(2), TestDataUtil.getValue(strAppointment));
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
            demoScreenContainer.appointmentsScreen.selectAppointmentDateAndSlot(lstAppointmentDetails.get(1), lstAppointmentDetails.get(2), TestDataUtil.getValue(strAppointment));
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
            demoScreenContainer.appointmentsScreen.selectAppointmentDateAndSlot(lstAppointmentDetails.get(1), lstAppointmentDetails.get(2), TestDataUtil.getValue(strAppointment));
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
            demoScreenContainer.appointmentsScreen.selectAppointmentDateAndSlot(lstAppointmentDetails.get(1), lstAppointmentDetails.get(2), TestDataUtil.getValue(strAppointment));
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
            demoScreenContainer.appointmentsScreen.selectAppointmentDateAndSlot(lstAppointmentDetails.get(1), lstAppointmentDetails.get(2), TestDataUtil.getValue(strAppointment));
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

    // Connected Services: return link steps


    @And("I follow the Seek My Health link {string} on {string} and land on {string}")
    public void iFollowTheSeekReturnLinkAndLandOnTheDestination(String linkKey, String siteKey,
                                                                String destination) {
        demoScreenContainer.connectedServicesScreen.followReturnLink(value(siteKey), value(linkKey),
                destination.startsWith("&") ? value(destination) : destination);
    }

    // Help and Support footer steps


    @Given("I am on the signed-in MMH Home screen for the Help and Support footer")
    public void iAmOnTheSignedInHomeScreenForHelpAndSupportFooter() {
        // The shared target-aware start owns bringing the app to the expected
        // patient account on Home before the screen's own verification runs below.
        demoScreenContainer.loginScreen.startScenario(LoginScreen.ScenarioStartTarget.PATIENT_HOME);
        demoScreenContainer.helpSupportScreen.verifySignedInHome();
    }

    @When("I open the Help and Support page footer")
    public void iOpenTheHelpAndSupportPageFooter() {
        openFooterPage();
    }

    @When("I open the footer link {string}")
    public void iOpenTheFooterLink(String label) {
        openFooterPage();
        // A test-data key, or the link text itself.
        demoScreenContainer.helpSupportScreen.openFooterLink(label.startsWith("&") ? value(label) : label);
    }

    @When("I follow the link {string} on the open page")
    public void iFollowTheLinkOnTheOpenPage(String labelKey) {
        demoScreenContainer.helpSupportScreen.followLinkOnOpenPage(value(labelKey));
    }

    @Then("Chrome shows the footer destination {string}")
    public void chromeShowsTheFooterDestination(String urlKey) {
        demoScreenContainer.helpSupportScreen.verifyChromeDestination(value(urlKey));
    }

    @Then("the Help and Support footer lists the link {string}")
    public void theHelpAndSupportFooterListsTheLink(String labelKey) {
        demoScreenContainer.helpSupportScreen.verifyFooterListsLink(value(labelKey));
    }

    @Then("the Help and Support footer shows the copyright notice {string}")
    public void theHelpAndSupportFooterShowsTheCopyrightNotice(String textKey) {
        demoScreenContainer.helpSupportScreen.verifyFooterCopyrightNotice(value(textKey));
    }

    private void openFooterPage() {
        if (!helpSupportFooterPageOpen) {
            demoScreenContainer.helpSupportScreen.openHelpAndSupportPage(value("&HP_HS_FOOTER_PAGE_URL&"));
            helpSupportFooterPageOpen = true;
        }
    }

    // Health Indicators: summary steps


    @Given("I am on the signed-in MMH Home screen for health indicators")
    public void iAmOnTheSignedInHomeScreenForHealthIndicators() {
        // The shared target-aware start owns bringing the app to the expected
        // patient account on Home before the screen's own verification runs below.
        demoScreenContainer.loginScreen.startScenario(LoginScreen.ScenarioStartTarget.PATIENT_HOME);
        demoScreenContainer.healthIndicatorsScreen.verifySignedInHome();
    }

    @When("I open My Health Indicators from the Home screen showing categories {string}")
    public void iOpenMyHealthIndicatorsFromTheHomeScreen(String categoriesKey) {
        healthIndicatorCategories = listValue(categoriesKey);
        demoScreenContainer.healthIndicatorsScreen.openHealthIndicators(healthIndicatorCategories);
    }

    @Then("the Health Indicators screen lists the categories {string}")
    public void theHealthIndicatorsScreenListsTheCategories(String categoriesKey) {
        List<String> expected = listValue(categoriesKey);
        if (!expected.equals(healthIndicatorCategories)) {
            healthIndicatorCategories = expected;
        }
        demoScreenContainer.healthIndicatorsScreen.verifyCategories(healthIndicatorCategories);
    }

    @When("I open the {string} category and view the {string} summary")
    public void iOpenTheCategoryAndViewTheSummary(String categoryKey, String indicatorKey) {
        demoScreenContainer.healthIndicatorsScreen.openCategorySummary(value(categoryKey), value(indicatorKey));
    }

    @Then("the indicator summary verifies the {string} filters, {string} entry filter and line and bar chart")
    public void theIndicatorSummaryVerifiesTheFilters(String periodsKey, String entryTypeKey) {
        demoScreenContainer.healthIndicatorsScreen.verifySummaryFilters(listValue(periodsKey), value(entryTypeKey));
    }

    /**
     * Stage-15 graph checks are excluded per user decision f187: the scenario
     * now verifies only the Entry Type filter through the step below. The
     * combined filters-plus-chart step definition above is kept unused for
     * now, as are the screen's chart methods, per the lead's instruction.
     */
    @Then("the indicator summary verifies the {string} entry filter")
    public void theIndicatorSummaryVerifiesTheEntryFilter(String entryTypeKey) {
        demoScreenContainer.healthIndicatorsScreen.verifySummaryEntryFilter(value(entryTypeKey));
    }

    // Health Indicators: value steps


    @Given("I am on the signed-in MMH Home screen for health indicator values")
    public void iAmOnTheSignedInHomeScreenForHealthIndicatorValues() {
        demoScreenContainer.loginScreen.startScenario(LoginScreen.ScenarioStartTarget.PATIENT_HOME);
        demoScreenContainer.healthIndicatorsScreen.verifySignedInHome(value("&HP_HI_TILE&"), value("&EMAIL&"), value("&PASSWORD&"), value("&OTP&"));
    }

    /**
     * The blood pressure scenario's Home screen. The account keys follow the
     * running device: a per-device key is used when the workbook defines one
     * for this device, otherwise the shared EMAIL/PASSWORD keys.
     */
    @Given("I am on the signed-in MMH Home screen for blood pressure values")
    public void iAmOnTheSignedInHomeScreenForBloodPressure() {
        demoScreenContainer.loginScreen.startScenario(LoginScreen.ScenarioStartTarget.PATIENT_HOME);
        String emailKey = demoScreenContainer.loginScreen.resolveDeviceAccountKey("&EMAIL&");
        String passwordKey = demoScreenContainer.loginScreen.resolveDeviceAccountKey("&PASSWORD&");
        demoScreenContainer.healthIndicatorsScreen.verifySignedInHome(value("&HP_HI_TILE&"), value(emailKey), value(passwordKey), value("&OTP&"));
    }

    /**
     * The blood sugar scenario's Home screen. The account keys follow the
     * running device exactly like the blood pressure scenario's.
     */
    @Given("I am on the signed-in MMH Home screen for blood sugar values")
    public void iAmOnTheSignedInHomeScreenForBloodSugar() {
        demoScreenContainer.loginScreen.startScenario(LoginScreen.ScenarioStartTarget.PATIENT_HOME);
        String emailKey = demoScreenContainer.loginScreen.resolveDeviceAccountKey("&EMAIL&");
        String passwordKey = demoScreenContainer.loginScreen.resolveDeviceAccountKey("&PASSWORD&");
        demoScreenContainer.healthIndicatorsScreen.verifySignedInHome(value("&HP_HI_TILE&"), value(emailKey), value(passwordKey), value("&OTP&"));
    }

    @When("I open {string} from the MMH Home screen")
    public void iOpenFromTheHomeScreen(String tileKey) {
        demoScreenContainer.healthIndicatorsScreen.openHomeTile(value(tileKey), value("&HP_HI_FIRST_CATEGORY&"));
    }

    @When("I open the health indicator {string} in category {string}")
    public void iOpenTheHealthIndicator(String indicatorKey, String categoryKey) {
        healthIndicator = value(indicatorKey);
        demoScreenContainer.healthIndicatorsScreen.openCategory(value(categoryKey), healthIndicator);
        demoScreenContainer.healthIndicatorsScreen.openIndicator(healthIndicator);
    }

    @When("I add the health indicator value {string} with comment {string}")
    public void iAddTheHealthIndicatorValue(String valueKey, String commentKey) {
        Assert.assertNotNull(healthIndicator, "The health indicator was not opened before adding a value");
        demoScreenContainer.healthIndicatorsScreen.addValue(healthIndicator, value("&HP_HI_ALCOHOL_FORM_TITLE&"), value(valueKey), value(commentKey),
                value("&HP_HI_COMMENT_OPTION&"));
    }

    @When("I complete the add value form {string} by answering {string} to every question scoring {string} over {string} questions")
    public void iCompleteTheAddValueFormByAnswering(String formTitleKey, String answerKey, String scoreKey,
                                                    String questionsKey) {
        Assert.assertNotNull(healthIndicator, "The health indicator was not opened before adding a value");
        int questions = Integer.parseInt(value(questionsKey));
        Assert.assertTrue(questions > 0, "The questionnaire must have at least one question");
        demoScreenContainer.healthIndicatorsScreen.answerQuestionnaire(value(formTitleKey), Collections.nCopies(questions, value(answerKey)), value(scoreKey));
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
        Assert.assertNotNull(healthIndicator, "The health indicator was not opened before adding a value");
        int questions = Integer.parseInt(value(questionsKey));
        Assert.assertTrue(questions > 0, "The questionnaire must have at least one question");
        demoScreenContainer.healthIndicatorsScreen.answerQuestionnaire(value(formTitleKey), Collections.nCopies(questions, value(answerKey)), value(scoreKey));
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
        Assert.assertNotNull(healthIndicator, "The health indicator was not opened before adding a value");
        List<String> answers = new ArrayList<>();
        for (String answer : value(answersKey).split(";")) {
            String trimmed = answer.trim();
            Assert.assertFalse(trimmed.isEmpty(), "The drinking survey answer list holds an empty answer for question "
                    + (answers.size() + 1));
            answers.add(trimmed);
        }
        Assert.assertFalse(answers.isEmpty(), "The drinking survey answer list is empty");
        demoScreenContainer.healthIndicatorsScreen.answerQuestionnaire(value(formTitleKey), answers, value(scoreKey));
    }

    /**
     * Saves one blood pressure value (systolic over diastolic) and marks the
     * entry with this run's note: the workbook prefix plus a generated run id,
     * which keeps the run's record identifiable next to any earlier run's
     * entries.
     */
    @When("I add the health indicator blood pressure systolic {string} diastolic {string} with an automation note")
    public void iAddTheHealthIndicatorBloodPressure(String systolicKey, String diastolicKey) {
        Assert.assertNotNull(healthIndicator, "The health indicator was not opened before adding a value");
        bloodPressureNote = value("&HP_HI_BP_NOTE_PREFIX&") + noteRunId();
        demoScreenContainer.healthIndicatorsScreen.addBloodPressureValue(healthIndicator, value("&HP_HI_BP_FORM_TITLE&"),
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
        demoScreenContainer.healthIndicatorsScreen.verifyNewestEntry(value(valueKey), value(unitKey), bloodPressureNote);
    }

    /**
     * Asserts the filtered list no longer shows this run's blood pressure
     * entry, which is the expected outcome outside My Entries.
     */
    @Then("the new health indicator entry is not listed with the automation note")
    public void theNewHealthIndicatorEntryIsNotListedWithTheAutomationNote() {
        Assert.assertNotNull(bloodPressureNote, "No blood pressure automation note was generated in this run");
        demoScreenContainer.healthIndicatorsScreen.verifyNewEntryNotListed(bloodPressureNote);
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
        Assert.assertNotNull(healthIndicator, "The health indicator was not opened before adding a value");
        bloodSugarNote = value("&HP_HI_BS_NOTE_PREFIX&") + noteRunId();
        demoScreenContainer.healthIndicatorsScreen.addValue(healthIndicator, value("&HP_HI_BS_FORM_TITLE&"), value(valueKey), bloodSugarNote,
                value("&HP_HI_COMMENT_OPTION&"));
    }

    /**
     * Asserts the run's saved blood sugar entry: the value and unit are
     * checked together with the note this run generated, so an earlier run's
     * record can never satisfy the assertion.
     */
    @Then("the newest blood sugar entry shows value {string} unit {string} and the automation note")
    public void theNewestBloodSugarEntryShowsTheAutomationNote(String valueKey, String unitKey) {
        Assert.assertNotNull(bloodSugarNote, "No blood sugar automation note was generated in this run");
        demoScreenContainer.healthIndicatorsScreen.verifyNewestEntry(value(valueKey), value(unitKey), bloodSugarNote);
    }

    /**
     * Asserts the filtered list no longer shows this run's blood sugar
     * entry, which is the expected outcome outside My Entries.
     */
    @Then("the new blood sugar entry is not listed with the automation note")
    public void theNewBloodSugarEntryIsNotListedWithTheAutomationNote() {
        Assert.assertNotNull(bloodSugarNote, "No blood sugar automation note was generated in this run");
        demoScreenContainer.healthIndicatorsScreen.verifyNewEntryNotListed(bloodSugarNote);
    }

    /**
     * Saves one value on any value-form indicator whose Add form is one value
     * field plus the "Select Comments" radio group (HP-HI-01.10's HDL and any
     * later sibling): the healthIndicator, its form title and the run's note prefix
     * are all passed in, and the screen method is the shared value-form add
     * flow the alcohol and blood sugar scenarios use. The note is the
     * workbook prefix plus a generated run id, so the saved entry stays
     * identifiable next to any earlier run's entries.
     */
    @When("I add the health indicator value {string} with form {string} and automation note prefix {string}")
    public void iAddTheHealthIndicatorValueWithNotePrefix(String valueKey, String formTitleKey, String notePrefixKey) {
        Assert.assertNotNull(healthIndicator, "The health indicator was not opened before adding a value");
        valueFormNote = value(notePrefixKey) + noteRunId();
        demoScreenContainer.healthIndicatorsScreen.addValue(healthIndicator, value(formTitleKey), value(valueKey), valueFormNote,
                value("&HP_HI_COMMENT_OPTION&"));
    }

    /**
     * Asserts the run's saved value-form entry: the value and unit are checked
     * together with the note this run generated, so an earlier run's record
     * can never satisfy the assertion.
     */
    @Then("the newest health indicator entry shows value {string} unit {string} and the run's automation note")
    public void theNewestHealthIndicatorEntryShowsTheRunAutomationNote(String valueKey, String unitKey) {
        Assert.assertNotNull(valueFormNote, "No automation note was generated in this run");
        demoScreenContainer.healthIndicatorsScreen.verifyNewestEntry(value(valueKey), value(unitKey), valueFormNote);
    }

    /**
     * Asserts the filtered list no longer shows this run's value-form entry,
     * which is the expected outcome outside My Entries.
     */
    @Then("the new health indicator entry is not listed with the run's automation note")
    public void theNewHealthIndicatorEntryIsNotListedWithTheRunAutomationNote() {
        Assert.assertNotNull(valueFormNote, "No automation note was generated in this run");
        demoScreenContainer.healthIndicatorsScreen.verifyNewEntryNotListed(valueFormNote);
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
        Assert.assertNotNull(healthIndicator, "The health indicator was not opened before adding a value");
        valueFormNote = value(notePrefixKey) + noteRunId();
        demoScreenContainer.healthIndicatorsScreen.addValueWithPlainComment(healthIndicator, value(formTitleKey), value(valueKey), valueFormNote);
    }

    @When("I show the health indicator entries for entry type {string}")
    public void iShowTheHealthIndicatorEntriesFor(String entryTypeKey) {
        demoScreenContainer.healthIndicatorsScreen.showEntriesFor(value(entryTypeKey));
    }

    @Then("the newest health indicator entry shows value {string} unit {string} and comment {string}")
    public void theNewestHealthIndicatorEntryShows(String valueKey, String unitKey, String commentKey) {
        demoScreenContainer.healthIndicatorsScreen.verifyNewestEntry(value(valueKey), value(unitKey), value(commentKey));
    }

    @Then("the newest health indicator entry shows value {string} unit {string} measured today")
    public void theNewestHealthIndicatorEntryShowsMeasuredToday(String valueKey, String unitKey) {
        demoScreenContainer.healthIndicatorsScreen.verifyNewestEntryToday(value(valueKey), value(unitKey));
    }

    @Then("the health indicator entry added by this run is not listed")
    public void theHealthIndicatorEntryAddedByThisRunIsNotListed() {
        demoScreenContainer.healthIndicatorsScreen.verifyNewEntryNotListed();
    }

    @Then("the new health indicator entry is not listed with comment {string}")
    public void theNewHealthIndicatorEntryIsNotListed(String commentKey) {
        demoScreenContainer.healthIndicatorsScreen.verifyNewEntryNotListed(value(commentKey));
    }

    @When("I note the health indicator entries measured today")
    public void iNoteTheHealthIndicatorEntriesMeasuredToday() {
        demoScreenContainer.healthIndicatorsScreen.noteTodayEntryCount();
    }

    @Then("the health indicator entries measured today have increased by one")
    public void theHealthIndicatorEntriesMeasuredTodayHaveIncreasedByOne() {
        demoScreenContainer.healthIndicatorsScreen.verifyOneMoreTodayEntry();
    }

    @Then("the health indicator graph is shown for period {string}")
    public void theHealthIndicatorGraphIsShownForPeriod(String periodKey) {
        Assert.assertNotNull(healthIndicator, "The health indicator was not opened before checking the graph");
        demoScreenContainer.healthIndicatorsScreen.verifyGraphForPeriod(healthIndicator, value(periodKey), chartPeriods());
    }

    @Then("the health indicator chart type toggle redraws the graph")
    public void theHealthIndicatorChartTypeToggleRedrawsTheGraph() {
        Assert.assertNotNull(healthIndicator, "The health indicator was not opened before checking the graph");
        demoScreenContainer.healthIndicatorsScreen.verifyChartTypeToggleRedraws(healthIndicator);
    }

    // Health Records steps (ALEX account)


    /**
     * The shared first step for Stage 14 with the ALEX account keys (values live
     * only in the mobile test-data workbook; only key names appear here), then
     * the unchanged Home verification.
     */
    @Given("the patient is on the signed-in MMH Home screen for health records")
    public void thePatientIsOnTheSignedInHomeScreenForHealthRecords() {
        demoScreenContainer.loginScreen.startScenario(LoginScreen.ScenarioStartTarget.PATIENT_HOME,
                "&ALEX_PATIENT_EMAIL&", "&ALEX_PASSWORD&", "&HP_HR_ALEX_ACCOUNT_NAME&");
        Assert.assertTrue(demoScreenContainer.homeScreen.gotoAndVerifyMMHHomeScreen(),
                "The signed-in MMH Home screen was not shown for the ALEX account");
    }

    /** Checklist step 1: My Health Records entry. */
    @When("I open the {string} tile from the MMH Home screen")
    public void iOpenTheTileFromTheHomeScreen(String tileKey) {
        demoScreenContainer.alexHealthRecordsScreen.openHealthRecordsHome(value(tileKey));
    }

    @Then("the Health Records page lists the record type {string}")
    public void theHealthRecordsPageListsTheRecordType(String recordTypeKey) {
        Assert.assertTrue(
                demoScreenContainer.alexHealthRecordsScreen.verifyHealthRecordsLanding(value("&HP_HR_TILE&"), value(recordTypeKey)),
                "The Health Records page did not show its '" + value("&HP_HR_TILE&")
                        + "' app bar and the '" + value(recordTypeKey) + "' record type");
    }

    /** Checklist step 1 (continued): My Health Records -> Prescriptions. */
    @When("I open the record type {string} in Health Records")
    public void iOpenTheRecordTypeInHealthRecords(String recordTypeKey) {
        demoScreenContainer.alexHealthRecordsScreen.openRecordType(value(recordTypeKey));
    }

    /**
     * Checklist step 2: the entries the Health Centre published. The banner is
     * the app's own statement of the source; the most-recent-upload date it
     * shows must be the listed record's date.
     */
    @Then("the {string} Health Centre entries are listed with the published upload date")
    public void theHealthCentreEntriesAreListed(String recordTypeKey) {
        boolean shown = demoScreenContainer.alexHealthRecordsScreen.verifyHealthCentreEntries(
                value("&HP_HR_HC_SOURCE&"),
                value("&HP_HR_UPLOAD_PREFIX&"),
                exactValue("&HP_HR_UPLOAD_SUFFIX&"),
                value("&HP_HR_RECORD_ITEM&"),
                value("&HP_HR_RECORD_DATE&"));
        Assert.assertTrue(shown,
                "The " + value(recordTypeKey) + " Health Centre entries are not shown as published: "
                        + demoScreenContainer.alexHealthRecordsScreen.getLastMissingTexts());
    }

    /** Checklist step 3: More Info on one record (the record's detail view). */
    @When("I view the record {string}")
    public void iViewTheRecord(String itemKey) {
        demoScreenContainer.alexHealthRecordsScreen.openRecordDetails(value(itemKey), value("&HP_HR_RECORD_DATE&"),
                value("&HP_HR_VIEW&"), value("&HP_HR_HIDE&"));
    }

    @Then("the record's More Information section shows the published record details")
    public void theRecordMoreInformationSectionShowsThePublishedRecordDetails() {
        List<String> detailLines = new ArrayList<>();
        detailLines.add(value("&HP_HR_DETAIL_ITEM&"));
        detailLines.add(value("&HP_HR_DETAIL_DATE&"));
        detailLines.add(value("&HP_HR_DETAIL_DIRECTIONS&"));
        detailLines.add(value("&HP_HR_DETAIL_PERIOD&"));
        detailLines.add(value("&HP_HR_DETAIL_QUANTITY&"));
        detailLines.add(value("&HP_HR_DETAIL_STATUS&"));
        boolean shown = demoScreenContainer.alexHealthRecordsScreen.verifyMoreInformation(
                value("&HP_HR_MORE_INFORMATION&"),
                value("&HP_HR_PRESCRIBED_BY_LABEL&"),
                value("&HP_HR_PRESCRIBED_BY&"),
                value("&HP_HR_PRESCRIBED_LOCATION&"),
                detailLines);
        Assert.assertTrue(shown,
                "The record's More Information section is missing the published record details: "
                        + demoScreenContainer.alexHealthRecordsScreen.getLastMissingTexts());
    }

    /**
     * Checklist step 2 for the Allergies list: the entries the health centre
     * published. The same verification as the prescriptions list, driven by the
     * allergies keys instead (the banner names its own record type and upload,
     * and the listed record belongs to this list).
     */
    @Then("the {string} entries published by the health centre are listed with their upload date")
    public void theEntriesPublishedByTheHealthCentreAreListed(String recordTypeKey) {
        boolean shown = demoScreenContainer.alexHealthRecordsScreen.verifyHealthCentreEntries(
                value("&HP_HR_ALLERGY_HC_SOURCE&"),
                value("&HP_HR_UPLOAD_PREFIX&"),
                exactValue("&HP_HR_UPLOAD_SUFFIX&"),
                value("&HP_HR_ALLERGY_RECORD_ITEM&"),
                value("&HP_HR_ALLERGY_RECORD_DATE&"));
        Assert.assertTrue(shown,
                "The " + value(recordTypeKey) + " entries published by the health centre are not shown: "
                        + demoScreenContainer.alexHealthRecordsScreen.getLastMissingTexts());
    }

    /** Checklist step 3 for Allergies: expand one record through its View control. */
    @When("I expand the allergy record {string}")
    public void iExpandTheAllergyRecord(String itemKey) {
        demoScreenContainer.alexHealthRecordsScreen.openRecordDetails(value(itemKey), value("&HP_HR_ALLERGY_RECORD_DATE&"),
                value("&HP_HR_VIEW&"), value("&HP_HR_HIDE&"));
    }

    /**
     * Checklist step 3 for Allergies: the expanded record's own published
     * details (the allergies layout: clinician, location, "Doctor's Note"
     * section and its lines).
     */
    @Then("the expanded allergy record shows its published details")
    public void theExpandedAllergyRecordShowsItsPublishedDetails() {
        List<String> detailLines = new ArrayList<>();
        detailLines.add(value("&HP_HR_ALLERGY_CLINICIAN&"));
        detailLines.add(value("&HP_HR_ALLERGY_LOCATION&"));
        detailLines.add(value("&HP_HR_ALLERGY_NOTE&"));
        detailLines.add(value("&HP_HR_ALLERGY_TYPE&"));
        detailLines.add(value("&HP_HR_ALLERGY_DATE_RECORDED&"));
        boolean shown = demoScreenContainer.alexHealthRecordsScreen.verifyExpandedRecordDetails(
                value("&HP_HR_ALLERGY_SECTION&"), detailLines);
        Assert.assertTrue(shown,
                "The expanded allergy record is missing its published details: "
                        + demoScreenContainer.alexHealthRecordsScreen.getLastMissingTexts());
    }

    /**
     * Checklist step 2 for the Immunisations list: the entries the health centre
     * published. The same verification as the other record-type lists, driven by
     * the immunisation keys (the banner names its own record type and upload,
     * and the listed record belongs to this list).
     */
    @Then("the {string} entries are listed with their upload date for immunisations")
    public void theImmunisationEntriesAreListed(String recordTypeKey) {
        boolean shown = demoScreenContainer.alexHealthRecordsScreen.verifyHealthCentreEntries(
                value("&HP_HR_IMMUNISATION_HC_SOURCE&"),
                value("&HP_HR_UPLOAD_PREFIX&"),
                exactValue("&HP_HR_UPLOAD_SUFFIX&"),
                value("&HP_HR_IMMUNISATION_RECORD_ITEM&"),
                value("&HP_HR_IMMUNISATION_RECORD_DATE&"));
        Assert.assertTrue(shown,
                "The " + value(recordTypeKey) + " entries published by the health centre are not shown: "
                        + demoScreenContainer.alexHealthRecordsScreen.getLastMissingTexts());
    }

    /** Checklist step 3 for Immunisations: expand one record through its View control. */
    @When("I expand the immunisation record {string}")
    public void iExpandTheImmunisationRecord(String itemKey) {
        demoScreenContainer.alexHealthRecordsScreen.openRecordDetailsWhenReady(value(itemKey), value("&HP_HR_IMMUNISATION_RECORD_DATE&"),
                value("&HP_HR_VIEW&"), value("&HP_HR_HIDE&"));
    }

    /**
     * Checklist step 3 for Immunisations: the expanded record's own published
     * details (the immunisation layout: clinician, location, the "Doctor's Note"
     * section and its lines, as observed in probe hr0103-probe2-record-1).
     */
    @Then("the expanded immunisation record shows its published details")
    public void theExpandedImmunisationRecordShowsItsPublishedDetails() {
        List<String> detailLines = new ArrayList<>();
        detailLines.add(value("&HP_HR_IMMUNISATION_CLINICIAN&"));
        detailLines.add(value("&HP_HR_IMMUNISATION_LOCATION&"));
        detailLines.add(value("&HP_HR_IMMUNISATION_OUTCOME&"));
        detailLines.add(value("&HP_HR_IMMUNISATION_NOTES&"));
        detailLines.add(value("&HP_HR_IMMUNISATION_EXPIRY&"));
        detailLines.add(value("&HP_HR_IMMUNISATION_BATCH&"));
        detailLines.add(value("&HP_HR_IMMUNISATION_ROUTE&"));
        detailLines.add(value("&HP_HR_IMMUNISATION_SITE&"));
        boolean shown = demoScreenContainer.alexHealthRecordsScreen.verifyExpandedRecordDetails(
                value("&HP_HR_IMMUNISATION_SECTION&"), detailLines);
        Assert.assertTrue(shown,
                "The expanded immunisation record is missing its published details: "
                        + demoScreenContainer.alexHealthRecordsScreen.getLastMissingTexts());
    }

    /**
     * Checklist step 1 for Clinician Notes: the list's app bar publishes the
     * record type with a different letter case than the landing row, so the
     * caption is compared case-insensitively (survey hr0105-probe1).
     */
    @When("I open the record type {string} in Health Records by its list caption")
    public void iOpenTheRecordTypeByListCaption(String recordTypeKey) {
        demoScreenContainer.alexHealthRecordsScreen.openRecordTypeByListCaption(value(recordTypeKey));
    }

    /**
     * Checklist step 2 for the Clinician Notes list: the entries the health
     * centre published. The Clinician Notes banner states the upload with its
     * own wording ("Your records are up to date as of ..."), so the anchors are
     * the list's own; the listed record belongs to this list.
     */
    @Then("the {string} entries are listed with their upload date for clinician notes")
    public void theClinicianNotesEntriesAreListed(String recordTypeKey) {
        boolean shown = demoScreenContainer.alexHealthRecordsScreen.verifyHealthCentreEntries(
                value("&HP_HR_CLINICIAN_NOTES_HC_SOURCE&"),
                value("&HP_HR_CLINICIAN_NOTES_UPLOAD_PREFIX&"),
                exactValue("&HP_HR_UPLOAD_SUFFIX&"),
                value("&HP_HR_CLINICIAN_NOTES_RECORD_ITEM&"),
                value("&HP_HR_CLINICIAN_NOTES_RECORD_DATE&"));
        Assert.assertTrue(shown,
                "The " + value(recordTypeKey) + " entries published by the health centre are not shown: "
                        + demoScreenContainer.alexHealthRecordsScreen.getLastMissingTexts());
    }

    /** Checklist step 3 for Clinician Notes: expand the named record through its View control. */
    @When("I expand the clinician notes record {string}")
    public void iExpandTheClinicianNotesRecord(String itemKey) {
        demoScreenContainer.alexHealthRecordsScreen.openRecordDetailsForRow(value(itemKey), value("&HP_HR_CLINICIAN_NOTES_RECORD_DATE&"),
                value("&HP_HR_VIEW&"), value("&HP_HR_HIDE&"));
    }

    /**
     * Checklist step 3 for Clinician Notes: the expanded record's own published
     * details (the clinician, the "Visit Information" section and its Visit
     * Type / Visit Date lines, as observed in probe hr0105-probe3-record-1).
     */
    @Then("the expanded clinician notes record shows its published details")
    public void theExpandedClinicianNotesRecordShowsItsPublishedDetails() {
        List<String> detailLines = new ArrayList<>();
        detailLines.add(value("&HP_HR_CLINICIAN_NOTES_CLINICIAN&"));
        detailLines.add(value("&HP_HR_CLINICIAN_NOTES_VISIT_TYPE&"));
        detailLines.add(value("&HP_HR_CLINICIAN_NOTES_VISIT_DATE&"));
        boolean shown = demoScreenContainer.alexHealthRecordsScreen.verifyExpandedRecordDetails(
                value("&HP_HR_CLINICIAN_NOTES_SECTION&"), detailLines);
        Assert.assertTrue(shown,
                "The expanded clinician notes record is missing its published details: "
                        + demoScreenContainer.alexHealthRecordsScreen.getLastMissingTexts());
    }

    /**
     * Checklist step 2 for the Conditions list: the entries the health centre
     * published. The Conditions banner names its own record type ("Conditions
     * are uploaded by your health centre ... The most recent upload was on
     * &lt;date&gt; at &lt;time&gt; Please contact ...") and uses the merged upload
     * prefix and received anchor; the listed record belongs to this list (probe
     * hr0304-probe1, 2026-12-14).
     */
    @Then("the {string} entries are listed with their upload date for conditions")
    public void theConditionsEntriesAreListed(String recordTypeKey) {
        boolean shown = demoScreenContainer.alexHealthRecordsScreen.verifyHealthCentreEntries(
                value("&HP_HR_CONDITIONS_HC_SOURCE&"),
                value("&HP_HR_UPLOAD_PREFIX&"),
                exactValue("&HP_HR_UPLOAD_SUFFIX&"),
                value("&HP_HR_CONDITIONS_RECORD_ITEM&"),
                value("&HP_HR_CONDITIONS_RECORD_DATE&"));
        Assert.assertTrue(shown,
                "The " + value(recordTypeKey) + " entries published by the health centre are not shown: "
                        + demoScreenContainer.alexHealthRecordsScreen.getLastMissingTexts());
    }

    /** Checklist step 3 for Conditions: expand the named record through its View control. */
    @When("I expand the conditions record {string}")
    public void iExpandTheConditionsRecord(String itemKey) {
        demoScreenContainer.alexHealthRecordsScreen.openRecordDetailsForRow(value(itemKey), value("&HP_HR_CONDITIONS_RECORD_DATE&"),
                value("&HP_HR_VIEW&"), value("&HP_HR_HIDE&"));
    }

    /**
     * Checklist step 3 for Conditions: the expanded record's own published
     * details (the Conditions layout differs from the other record types: the
     * prescriber and location, a "Condition Info" section with the Condition
     * Name / Date Recorded / Is Long Term? lines, then a "Clinician Notes"
     * section with its note, as observed in probe hr0304-probe1-record-1).
     */
    @Then("the expanded conditions record shows its published details")
    public void theExpandedConditionsRecordShowsItsPublishedDetails() {
        List<String> detailLines = new ArrayList<>();
        detailLines.add(value("&HP_HR_CONDITIONS_CLINICIAN&"));
        detailLines.add(value("&HP_HR_CONDITIONS_LOCATION&"));
        detailLines.add(value("&HP_HR_CONDITIONS_DETAIL_NAME&"));
        detailLines.add(value("&HP_HR_CONDITIONS_DETAIL_DATE&"));
        detailLines.add(value("&HP_HR_CONDITIONS_LONG_TERM&"));
        detailLines.add(value("&HP_HR_CONDITIONS_NOTE_SECTION&"));
        detailLines.add(value("&HP_HR_CONDITIONS_NOTE&"));
        boolean shown = demoScreenContainer.alexHealthRecordsScreen.verifyExpandedRecordDetails(
                value("&HP_HR_CONDITIONS_SECTION&"), detailLines);
        Assert.assertTrue(shown,
                "The expanded conditions record is missing its published details: "
                        + demoScreenContainer.alexHealthRecordsScreen.getLastMissingTexts());
    }

    /**
     * Checklist step 4 (received-time part): the list's Health Centre banner
     * publishes the received date and time, in the app's date-and-time form, read
     * at run time. The New-badge clause is NOT COVERED (user rulings f294/f296).
     */
    @Then("the {string} banner publishes the health centre received date and time")
    public void theBannerPublishesTheReceivedDateTime(String recordTypeKey) {
        boolean shown = demoScreenContainer.alexHealthRecordsScreen.verifyReceivedDateTime(
                value("&HP_HR_HC_SOURCE&"), value("&HP_HR_UPLOAD_PREFIX&"),
                exactValue("&HP_HR_RECEIVED_SUFFIX&"), value("&HP_HR_RECEIVED_PATTERN&"));
        Assert.assertTrue(shown,
                "The " + value(recordTypeKey)
                        + " Health Centre banner does not publish its received date and time: "
                        + demoScreenContainer.alexHealthRecordsScreen.getLastMissingTexts());
    }

    /**
     * Checklist step 2 for Recalls: the existing record's own published texts
     * (item + date) and the View control inside that row's bounds.
     */
    @Then("the {string} recalls are listed with their published dates")
    public void theRecallsAreListedWithTheirPublishedDates(String recordTypeKey) {
        boolean shown = demoScreenContainer.alexHealthRecordsScreen.verifyRecordRow(
                value("&HP_HR_RECALL_RECORD_ITEM&"), value("&HP_HR_RECALL_RECORD_DATE&"), value("&HP_HR_VIEW&"));
        Assert.assertTrue(shown,
                "The " + value(recordTypeKey) + " record published by the health centre is not shown: "
                        + demoScreenContainer.alexHealthRecordsScreen.getLastMissingTexts());
    }

    /**
     * Checklist step 2 for Lab Results: the list publishes the Health Centre
     * banner (with its own lab-results wording and upload date) and the record
     * row's View control.
     */
    @Then("the {string} entries are listed with their upload date for lab results")
    public void theLabResultsEntriesAreListed(String recordTypeKey) {
        boolean shown = demoScreenContainer.alexHealthRecordsScreen.verifyListBannerAndRecordControl(
                value("&HP_HR_LAB_RESULTS_HC_SOURCE&"),
                value("&HP_HR_LAB_RESULTS_UPLOAD_PREFIX&"),
                exactValue("&HP_HR_UPLOAD_SUFFIX&"),
                value("&HP_HR_VIEW&"));
        Assert.assertTrue(shown,
                "The " + value(recordTypeKey) + " entries published by the health centre are not shown: "
                        + demoScreenContainer.alexHealthRecordsScreen.getLastMissingTexts());
    }

    // Health Records: Refresh steps, one pair per record list (ALEX account).
    // Not covered: updating a record in ALEX and the New badge (no way to change PMS records from here)


    @When("I click Refresh on the {string} prescriptions list")
    public void iClickRefreshOnThePrescriptionsList(String recordTypeKey) {
        clickRefreshOnRecordList(recordTypeKey, "&HP_HR_HC_SOURCE&", "&HP_HR_UPLOAD_PREFIX&", "&HP_HR_RECEIVED_SUFFIX&");
    }

    @Then("the {string} prescriptions list still publishes the same health centre received date and time")
    public void thePrescriptionsListStillPublishesTheSameReceivedDateTime(String recordTypeKey) {
        verifySameReceivedDateTimeAfterRefresh(recordTypeKey, "&HP_HR_HC_SOURCE&", "&HP_HR_UPLOAD_PREFIX&", "&HP_HR_RECEIVED_SUFFIX&");
    }

    @When("I click Refresh on the {string} list")
    public void iClickRefreshOnTheList(String recordTypeKey) {
        clickRefreshOnRecordList(recordTypeKey, "&HP_HR_ALLERGY_HC_SOURCE&", "&HP_HR_UPLOAD_PREFIX&", "&HP_HR_RECEIVED_SUFFIX&");
    }

    @Then("the {string} list still publishes the same health centre received date and time")
    public void theListStillPublishesTheSameReceivedDateTime(String recordTypeKey) {
        verifySameReceivedDateTimeAfterRefresh(recordTypeKey, "&HP_HR_ALLERGY_HC_SOURCE&", "&HP_HR_UPLOAD_PREFIX&", "&HP_HR_RECEIVED_SUFFIX&");
    }

    @When("I click Refresh on the {string} immunisations list")
    public void iClickRefreshOnTheImmunisationsList(String recordTypeKey) {
        clickRefreshOnRecordList(recordTypeKey, "&HP_HR_IMMUNISATION_HC_SOURCE&", "&HP_HR_UPLOAD_PREFIX&", "&HP_HR_RECEIVED_SUFFIX&");
    }

    @Then("the {string} immunisations list still publishes the same health centre received date and time")
    public void theImmunisationsListStillPublishesTheSameReceivedDateTime(String recordTypeKey) {
        verifySameReceivedDateTimeAfterRefresh(recordTypeKey, "&HP_HR_IMMUNISATION_HC_SOURCE&", "&HP_HR_UPLOAD_PREFIX&", "&HP_HR_RECEIVED_SUFFIX&");
    }

    @When("I click Refresh on the {string} conditions list")
    public void iClickRefreshOnTheConditionsList(String recordTypeKey) {
        clickRefreshOnRecordList(recordTypeKey, "&HP_HR_CONDITIONS_HC_SOURCE&", "&HP_HR_UPLOAD_PREFIX&", "&HP_HR_RECEIVED_SUFFIX&");
    }

    @Then("the {string} conditions list still publishes the same health centre received date and time")
    public void theConditionsListStillPublishesTheSameReceivedDateTime(String recordTypeKey) {
        verifySameReceivedDateTimeAfterRefresh(recordTypeKey, "&HP_HR_CONDITIONS_HC_SOURCE&", "&HP_HR_UPLOAD_PREFIX&", "&HP_HR_RECEIVED_SUFFIX&");
    }

    @When("I click Refresh on the {string} lab results list")
    public void iClickRefreshOnTheLabResultsList(String recordTypeKey) {
        clickRefreshOnRecordList(recordTypeKey, "&HP_HR_LAB_RESULTS_HC_SOURCE&", "&HP_HR_LAB_RESULTS_UPLOAD_PREFIX&", "&HP_HR_LAB_RESULTS_RECEIVED_SUFFIX&");
    }

    @Then("the {string} lab results list still publishes the same health centre received date and time")
    public void theLabResultsListStillPublishesTheSameReceivedDateTime(String recordTypeKey) {
        verifySameReceivedDateTimeAfterRefresh(recordTypeKey, "&HP_HR_LAB_RESULTS_HC_SOURCE&", "&HP_HR_LAB_RESULTS_UPLOAD_PREFIX&", "&HP_HR_LAB_RESULTS_RECEIVED_SUFFIX&");
    }

    @When("I click Refresh on the {string} clinician notes list")
    public void iClickRefreshOnTheClinicianNotesList(String recordTypeKey) {
        clickRefreshOnRecordList(recordTypeKey, "&HP_HR_CLINICIAN_NOTES_HC_SOURCE&", "&HP_HR_CLINICIAN_NOTES_UPLOAD_PREFIX&", "&HP_HR_CLINICIAN_NOTES_RECEIVED_SUFFIX&");
    }

    @Then("the {string} clinician notes list still publishes the same health centre received date and time")
    public void theClinicianNotesListStillPublishesTheSameReceivedDateTime(String recordTypeKey) {
        verifySameReceivedDateTimeAfterRefresh(recordTypeKey, "&HP_HR_CLINICIAN_NOTES_HC_SOURCE&", "&HP_HR_CLINICIAN_NOTES_UPLOAD_PREFIX&", "&HP_HR_CLINICIAN_NOTES_RECEIVED_SUFFIX&");
    }

    /**
     * Shared by every record list's Refresh step: reads the banner's received
     * date/time, then clicks Refresh inside the list's own load window.
     */
    private void clickRefreshOnRecordList(String recordTypeKey, String sourceKey, String uploadPrefixKey,
                                          String receivedSuffixKey) {
        boolean shown = demoScreenContainer.alexHealthRecordsScreen.verifyReceivedDateTime(
                value(sourceKey), value(uploadPrefixKey),
                exactValue(receivedSuffixKey), value("&HP_HR_RECEIVED_PATTERN&"));
        Assert.assertTrue(shown,
                "The " + value(recordTypeKey)
                        + " Health Centre banner does not publish its received date and time before the refresh: "
                        + demoScreenContainer.alexHealthRecordsScreen.getLastMissingTexts());
        receivedBeforeRefresh = demoScreenContainer.alexHealthRecordsScreen.readReceivedDateTime(
                value(sourceKey), value(uploadPrefixKey), exactValue(receivedSuffixKey));
        Assert.assertNotNull(receivedBeforeRefresh,
                "The " + value(recordTypeKey)
                        + " Health Centre banner's received date/time could not be read before the refresh");
        System.out.println("The " + value(recordTypeKey)
                + " banner received date/time before the refresh: " + receivedBeforeRefresh);
        demoScreenContainer.alexHealthRecordsScreen.reopenListAndTapRefresh(value("&HP_HR_REFRESH&"), value(recordTypeKey), value("&HP_HR_TILE&"));
        System.out.println("Clicked Refresh on the " + value(recordTypeKey) + " list");
    }

    /**
     * Shared check after Refresh: the app published no new upload, so the same
     * received date/time must still be shown. Any difference fails.
     */
    private void verifySameReceivedDateTimeAfterRefresh(String recordTypeKey, String sourceKey,
                                                        String uploadPrefixKey, String receivedSuffixKey) {
        String receivedAfterRefresh = demoScreenContainer.alexHealthRecordsScreen.readReceivedDateTime(
                value(sourceKey), value(uploadPrefixKey), exactValue(receivedSuffixKey));
        Assert.assertNotNull(receivedAfterRefresh,
                "After the refresh the " + value(recordTypeKey)
                        + " Health Centre banner no longer publishes its received date and time");
        System.out.println("The " + value(recordTypeKey)
                + " banner received date/time after the refresh: " + receivedAfterRefresh);
        Assert.assertEquals(receivedAfterRefresh, receivedBeforeRefresh,
                "The received date/time changed across the Refresh click on the " + value(recordTypeKey)
                        + " list (no new upload occurred)");
    }

    // Email OTP login steps (HP-LOG-02.01)


    @When("I sign in and wait for the Two-Step Verification email screen")
    public void iSignInAndWaitForTheTwoStepVerificationEmailScreen() {
        String loginEmail = requiredMobileValue("EMAIL_OTP_LOGIN");
        Assert.assertTrue(loginEmail.contains("@") && !loginEmail.contains(" "),
                "EMAIL_OTP_LOGIN in the " + MOBILE_SHEET + " sheet must be a usable email address");
        // The portal password was entered by the existing shared credential step;
        // it is resolved here only to fail fast, by key name and never by value,
        // when the workbook has no value instead of signing in on a placeholder.
        requiredMobileValue("EMAIL_OTP_PASSWORD");

        signInTriggeredAt = demoScreenContainer.loginScreen.tapSignInForEmailVerification();

        Assert.assertTrue(demoScreenContainer.loginScreen.verifyEmailVerificationScreenShown(),
                "HP-LOG-02.01 expects the Two-Step Verification EMAIL screen after SIGN IN (forced 2FA"
                        + " default); the app did not show it. A straight-to-Home outcome is not acceptable"
                        + " for this scenario");
    }

    @Then("the fresh verification code from the {string} mailbox is entered and verified")
    public void theFreshVerificationCodeFromTheMailboxIsEnteredAndVerified(String mailboxKey) {
        String mailboxUser = requiredMobileValue(mailboxKey);
        Assert.assertTrue(mailboxUser.contains("@") && !mailboxUser.contains(" "),
                "The mailbox key " + mailboxKey + " in the " + MOBILE_SHEET
                        + " sheet must hold the OTP inbox's email address");
        Assert.assertNotNull(signInTriggeredAt,
                "The SIGN IN moment was not captured; the fresh-OTP read needs it to ignore older emails");

        // The mailbox credential is the Gmail APP PASSWORD (EMAIL_OTP_CODE), never
        // the portal password. It is whitespace-stripped before the 16-character
        // check and is never printed.
        String appPassword = requiredMobileValue("EMAIL_OTP_CODE").replaceAll("\\s+", "");
        Assert.assertTrue(appPassword.matches("[A-Za-z0-9]{16}"),
                "EMAIL_OTP_CODE in the " + MOBILE_SHEET + " sheet must be the 16-character app password"
                        + " of the OTP inbox after all whitespace is stripped");

        String code = EmailOtp.fetchLatestCodeForMailbox(signInTriggeredAt, mailboxUser, appPassword);
        Assert.assertTrue(code != null && code.matches("[0-9]{6}"),
                "The code read from the " + mailboxUser + " inbox must be six digits");
        System.out.println("[HP-LOG-02.01] Fresh OTP read from the " + mailboxUser
                + " inbox for the sign-in triggered at " + signInTriggeredAt);

        demoScreenContainer.loginScreen.enterVerificationCodeAndContinue(code);
    }

    @And("I answer Trust This Device with {string} if asked")
    public void iAnswerTrustThisDeviceWithIfAsked(String answerKey) {
        String answer = requiredMobileValue(answerKey);
        Assert.assertFalse(answer.equalsIgnoreCase("TRUST THIS DEVICE"),
                "HP-LOG-02.01 must never answer 'Trust this device'; the account has to stay un-trusted"
                        + " so the forced-2FA scenario remains repeatable");

        boolean answered = demoScreenContainer.loginScreen
                .answerTrustThisDeviceIfAsked(answer, TRUST_PROMPT_WAIT_SECONDS);
        if (answered) {
            Assert.assertTrue(demoScreenContainer.loginScreen.verifySignedInHomeMarkersShown(10),
                    "Trust This Device was answered with '" + answer
                            + "' but the app did not continue to the Home screen");
            System.out.println("[HP-LOG-02.01] Trust This Device was asked and answered with '" + answer + "'");
        } else {
            System.out.println("[HP-LOG-02.01] Trust This Device was not asked; nothing to answer");
        }
    }

    /**
     * Resolves one test-data key, accepting either the bare key name or the
     * {@code &KEY&} placeholder, and fails fast (naming the key and the sheet)
     * when the workbook has no value or {@link TestDataUtil#getValue(String)}
     * returned the unresolved placeholder literal.
     */
    private static String requiredMobileValue(String keyExpression) {
        String key = keyExpression == null ? "" : keyExpression.trim();
        if (key.startsWith("&") && key.endsWith("&") && key.length() > 2) {
            key = key.substring(1, key.length() - 1);
        }
        String raw = TestDataUtil.getValue("&" + key + "&");
        if (raw == null || raw.trim().isEmpty() || raw.trim().equalsIgnoreCase("&" + key + "&")) {
            throw new IllegalStateException("Missing mobile test data: " + key + " has no value in the "
                    + MOBILE_SHEET + " sheet (UAT column); the scenario cannot run until the workbook holds it");
        }
        return raw.trim();
    }

    // Shared helpers


    /** One value from the mobile test-data sheet; fails when the key is missing or empty. */
    private String value(String key) {
        return exactValue(key).trim();
    }

    /** Same, with its spaces kept: some banner texts are cut at a value that starts or ends with a space. */
    private String exactValue(String key) {
        Assert.assertTrue(key != null && key.matches("&[A-Z0-9_]+&"), "Expected a mobile test-data key");
        String resolved = TestDataUtil.getValue(key);
        Assert.assertTrue(resolved != null && !resolved.trim().isEmpty() && !key.equals(resolved)
                        && !key.substring(1, key.length() - 1).equals(resolved),
                "Missing mobile test data for " + key);
        return resolved;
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

    private List<String> chartPeriods() {
        return Arrays.asList(value("&HP_HI_GRAPH_PERIOD_30&"), value("&HP_HI_GRAPH_PERIOD_90&"),
                value("&HP_HI_GRAPH_PERIOD_1YEAR&"));
    }

    /** A run id for the automation notes: unique per run and short enough for the comment field. */
    private String noteRunId() {
        return new SimpleDateFormat("yyyyMMddHHmmss", Locale.ROOT).format(new Date());
    }
}
