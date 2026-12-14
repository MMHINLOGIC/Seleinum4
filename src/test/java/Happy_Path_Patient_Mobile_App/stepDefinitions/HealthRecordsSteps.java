package Happy_Path_Patient_Mobile_App.stepDefinitions;

import Happy_Path_Patient_Mobile_App.DemoScreenContainer;
import Happy_Path_Patient_Mobile_App.screens.HealthRecordsScreen;
import Happy_Path_Patient_Mobile_App.screens.LoginScreen;
import cap.utilities.TestDataUtil;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;

/**
 * Stage 14 Health Records steps (HP-HR cases).
 *
 * <p>Stage 14 runs under the ALEX patient account only (user decision f260), so
 * the first step points the shared first step at the ALEX workbook keys instead
 * of the default/per-device account. The shared step keeps its own behavior
 * (skip when the expected account is signed in, sign in when signed out, back
 * out of inner pages, sign out a different account) and the Home screen's own
 * verification still runs after it.</p>
 *
 * <p>Every caption and value the scenario checks lives in the mobile test-data
 * workbook; the Java and feature files carry key names only.</p>
 */
public class HealthRecordsSteps {

    private final DemoScreenContainer demoScreenContainer;
    private HealthRecordsScreen healthRecordsScreen;

    public HealthRecordsSteps(DemoScreenContainer demoScreenContainer) {
        this.demoScreenContainer = demoScreenContainer;
    }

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
        screen().openHealthRecordsHome(value(tileKey));
    }

    @Then("the Health Records page lists the record type {string}")
    public void theHealthRecordsPageListsTheRecordType(String recordTypeKey) {
        Assert.assertTrue(
                screen().verifyHealthRecordsLanding(value("&HP_HR_TILE&"), value(recordTypeKey)),
                "The Health Records page did not show its '" + value("&HP_HR_TILE&")
                        + "' app bar and the '" + value(recordTypeKey) + "' record type");
    }

    /** Checklist step 1 (continued): My Health Records -> Prescriptions. */
    @When("I open the record type {string} in Health Records")
    public void iOpenTheRecordTypeInHealthRecords(String recordTypeKey) {
        screen().openRecordType(value(recordTypeKey));
    }

    /**
     * Checklist step 2: the entries the Health Centre published. The banner is
     * the app's own statement of the source; the most-recent-upload date it
     * shows must be the listed record's date.
     */
    @Then("the {string} Health Centre entries are listed with the published upload date")
    public void theHealthCentreEntriesAreListed(String recordTypeKey) {
        boolean shown = screen().verifyHealthCentreEntries(
                value("&HP_HR_HC_SOURCE&"),
                value("&HP_HR_UPLOAD_PREFIX&"),
                value("&HP_HR_UPLOAD_SUFFIX&"),
                value("&HP_HR_RECORD_ITEM&"),
                value("&HP_HR_RECORD_DATE&"));
        Assert.assertTrue(shown,
                "The " + value(recordTypeKey) + " Health Centre entries are not shown as published: "
                        + screen().getLastMissingTexts());
    }

    /** Checklist step 3: More Info on one record (the record's detail view). */
    @When("I view the record {string}")
    public void iViewTheRecord(String itemKey) {
        screen().openRecordDetails(value(itemKey), value("&HP_HR_RECORD_DATE&"),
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
        boolean shown = screen().verifyMoreInformation(
                value("&HP_HR_MORE_INFORMATION&"),
                value("&HP_HR_PRESCRIBED_BY_LABEL&"),
                value("&HP_HR_PRESCRIBED_BY&"),
                value("&HP_HR_PRESCRIBED_LOCATION&"),
                detailLines);
        Assert.assertTrue(shown,
                "The record's More Information section is missing the published record details: "
                        + screen().getLastMissingTexts());
    }

    /**
     * Checklist step 2 for the Allergies list: the entries the health centre
     * published. The same verification as the prescriptions list, driven by the
     * allergies keys instead (the banner names its own record type and upload,
     * and the listed record belongs to this list).
     */
    @Then("the {string} entries published by the health centre are listed with their upload date")
    public void theEntriesPublishedByTheHealthCentreAreListed(String recordTypeKey) {
        boolean shown = screen().verifyHealthCentreEntries(
                value("&HP_HR_ALLERGY_HC_SOURCE&"),
                value("&HP_HR_UPLOAD_PREFIX&"),
                value("&HP_HR_UPLOAD_SUFFIX&"),
                value("&HP_HR_ALLERGY_RECORD_ITEM&"),
                value("&HP_HR_ALLERGY_RECORD_DATE&"));
        Assert.assertTrue(shown,
                "The " + value(recordTypeKey) + " entries published by the health centre are not shown: "
                        + screen().getLastMissingTexts());
    }

    /** Checklist step 3 for Allergies: expand one record through its View control. */
    @When("I expand the allergy record {string}")
    public void iExpandTheAllergyRecord(String itemKey) {
        screen().openRecordDetails(value(itemKey), value("&HP_HR_ALLERGY_RECORD_DATE&"),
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
        boolean shown = screen().verifyExpandedRecordDetails(
                value("&HP_HR_ALLERGY_SECTION&"), detailLines);
        Assert.assertTrue(shown,
                "The expanded allergy record is missing its published details: "
                        + screen().getLastMissingTexts());
    }

    /**
     * Checklist step 2 for the Immunisations list: the entries the health centre
     * published. The same verification as the other record-type lists, driven by
     * the immunisation keys (the banner names its own record type and upload,
     * and the listed record belongs to this list).
     */
    @Then("the {string} entries are listed with their upload date for immunisations")
    public void theImmunisationEntriesAreListed(String recordTypeKey) {
        boolean shown = screen().verifyHealthCentreEntries(
                value("&HP_HR_IMMUNISATION_HC_SOURCE&"),
                value("&HP_HR_UPLOAD_PREFIX&"),
                value("&HP_HR_UPLOAD_SUFFIX&"),
                value("&HP_HR_IMMUNISATION_RECORD_ITEM&"),
                value("&HP_HR_IMMUNISATION_RECORD_DATE&"));
        Assert.assertTrue(shown,
                "The " + value(recordTypeKey) + " entries published by the health centre are not shown: "
                        + screen().getLastMissingTexts());
    }

    /** Checklist step 3 for Immunisations: expand one record through its View control. */
    @When("I expand the immunisation record {string}")
    public void iExpandTheImmunisationRecord(String itemKey) {
        screen().openRecordDetailsWhenReady(value(itemKey), value("&HP_HR_IMMUNISATION_RECORD_DATE&"),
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
        boolean shown = screen().verifyExpandedRecordDetails(
                value("&HP_HR_IMMUNISATION_SECTION&"), detailLines);
        Assert.assertTrue(shown,
                "The expanded immunisation record is missing its published details: "
                        + screen().getLastMissingTexts());
    }

    /**
     * Checklist step 1 for Clinician Notes: the list's app bar publishes the
     * record type with a different letter case than the landing row, so the
     * caption is compared case-insensitively (survey hr0105-probe1).
     */
    @When("I open the record type {string} in Health Records by its list caption")
    public void iOpenTheRecordTypeByListCaption(String recordTypeKey) {
        screen().openRecordTypeByListCaption(value(recordTypeKey));
    }

    /**
     * Checklist step 2 for the Clinician Notes list: the entries the health
     * centre published. The Clinician Notes banner states the upload with its
     * own wording ("Your records are up to date as of ..."), so the anchors are
     * the list's own; the listed record belongs to this list.
     */
    @Then("the {string} entries are listed with their upload date for clinician notes")
    public void theClinicianNotesEntriesAreListed(String recordTypeKey) {
        boolean shown = screen().verifyHealthCentreEntries(
                value("&HP_HR_CLINICIAN_NOTES_HC_SOURCE&"),
                value("&HP_HR_CLINICIAN_NOTES_UPLOAD_PREFIX&"),
                value("&HP_HR_UPLOAD_SUFFIX&"),
                value("&HP_HR_CLINICIAN_NOTES_RECORD_ITEM&"),
                value("&HP_HR_CLINICIAN_NOTES_RECORD_DATE&"));
        Assert.assertTrue(shown,
                "The " + value(recordTypeKey) + " entries published by the health centre are not shown: "
                        + screen().getLastMissingTexts());
    }

    /** Checklist step 3 for Clinician Notes: expand the named record through its View control. */
    @When("I expand the clinician notes record {string}")
    public void iExpandTheClinicianNotesRecord(String itemKey) {
        screen().openRecordDetailsForRow(value(itemKey), value("&HP_HR_CLINICIAN_NOTES_RECORD_DATE&"),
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
        boolean shown = screen().verifyExpandedRecordDetails(
                value("&HP_HR_CLINICIAN_NOTES_SECTION&"), detailLines);
        Assert.assertTrue(shown,
                "The expanded clinician notes record is missing its published details: "
                        + screen().getLastMissingTexts());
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
        boolean shown = screen().verifyHealthCentreEntries(
                value("&HP_HR_CONDITIONS_HC_SOURCE&"),
                value("&HP_HR_UPLOAD_PREFIX&"),
                value("&HP_HR_UPLOAD_SUFFIX&"),
                value("&HP_HR_CONDITIONS_RECORD_ITEM&"),
                value("&HP_HR_CONDITIONS_RECORD_DATE&"));
        Assert.assertTrue(shown,
                "The " + value(recordTypeKey) + " entries published by the health centre are not shown: "
                        + screen().getLastMissingTexts());
    }

    /** Checklist step 3 for Conditions: expand the named record through its View control. */
    @When("I expand the conditions record {string}")
    public void iExpandTheConditionsRecord(String itemKey) {
        screen().openRecordDetailsForRow(value(itemKey), value("&HP_HR_CONDITIONS_RECORD_DATE&"),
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
        boolean shown = screen().verifyExpandedRecordDetails(
                value("&HP_HR_CONDITIONS_SECTION&"), detailLines);
        Assert.assertTrue(shown,
                "The expanded conditions record is missing its published details: "
                        + screen().getLastMissingTexts());
    }

    private HealthRecordsScreen screen() {
        if (healthRecordsScreen == null) {
            healthRecordsScreen =
                    new HealthRecordsScreen(DemoScreenContainer.getMobileDriver());
        }
        return healthRecordsScreen;
    }

    private String value(String key) {
        Assert.assertTrue(key != null && key.matches("&[A-Z0-9_]+&"), "Expected a mobile test-data key");
        String resolved = TestDataUtil.getValue(key);
        Assert.assertTrue(resolved != null && !resolved.trim().isEmpty() && !key.equals(resolved)
                        && !key.substring(1, key.length() - 1).equals(resolved),
                "Missing mobile test data for " + key);
        return resolved;
    }
}
