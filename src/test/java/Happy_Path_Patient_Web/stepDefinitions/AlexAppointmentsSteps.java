package Happy_Path_Patient_Web.stepDefinitions;

import Happy_Path_Patient_Web.NewPageContainer;
import cap.helpers.Constants;
import cap.utilities.TestDataUtil;
import io.cucumber.java.en.And;
import org.testng.Assert;

import java.util.List;

/**
 * Steps for 10_Alex_Appointments.feature that use the current Alex appointment screens (Alex_Appointments page).
 *
 * Kept apart from NewWebSteps so the Non-Alex appointment features (05_Non_Alex_Appointments.feature) keep using
 * their own steps unchanged. Screen differences handled here:
 *  - The "Appointments" side-menu link opens the Appointments page directly (tabs Upcoming / Past / Video
 *    Consultations and a Book Appointment button) instead of expanding a sub-menu.
 *  - "By provider" provider cards use the class 'book-app-card-content' and are picked by name.
 */
public class AlexAppointmentsSteps {

    private final NewPageContainer newPageContainer;

    public AlexAppointmentsSteps(NewPageContainer newPageContainer) {
        this.newPageContainer = newPageContainer;
    }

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
}
