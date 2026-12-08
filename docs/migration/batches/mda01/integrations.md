# mda01 — proposed shared-file additions (PP-MDA-01.01 – PP-MDA-01.09)

These edits are **proposal-only**. The shared files are owned by the single
writer (commander); this batch does not edit them. All snippets are exact and
ready to paste into the existing files.

Slash rule check: no proposed binding text below contains a literal `/`
(the MedicAlert module names the checklist writes with slashes or
ampersands — "Search Members", "MT32 e-Referrals", "CSV exports & Reports",
"MMH Activations", "Update Email" — are rendered in the step texts without a
slash), so no `\/` escaping is required in any annotation.

Collision check (2026-12-03): none of the proposed texts collide with an
existing expression in `ProviderWebSteps.java` or the patient
`WebSteps.java` glue packages; the suite-wide search for MedicAlert /
MedicAlert member search / MT32 e-Referral / Add Incident / View Map /
Update Email / MMH Activations / New Enrolment / Donations coverage found
no existing bindings (see REPORT.md reuse map).

## 1. `src/test/java/Happy_Path_Provider_Web/ProviderPageContainer.java`

### 1a. Public field (next to the other page fields)

```java
    public MedicAlertPage medicAlertPage;
```

### 1b. Initialization inside `initPages()`

```java
        medicAlertPage = new MedicAlertPage(driver);
```

## 2. `src/test/java/Happy_Path_Provider_Web/stepDefinitions/ProviderWebSteps.java`

New bindings to append (uses the existing constructor-injected
`providerPageContainer`; imports `TestDataUtil`, `Assert`,
`Given`/`When`/`Then`/`And`, `List` already present in the file). The
navigation Givens reuse the existing verified
`providerHomePage.navigateToProviderHomepage()` helper, matching the
Practice Directory / SEHR / Online Practice T&Cs pattern. List inputs
(`&MDA01_MEMBER_TABS&`, `&MDA01_EXPORT_REPORTS&`) use
`TestDataUtil.getListOfValue` (semicolon list contract); all other quoted
parameters use `TestDataUtil.getValue`.

```java
    // ------------------------------------------------------------------
    // PP-MDA-01.01 - PP-MDA-01.09 - MedicAlert (Provider) (mda01 batch).
    // ------------------------------------------------------------------

    @Given("As a Provider I am on HomePage and navigate to MedicAlert Search Members")
    public void asAProviderIAmOnHomePageAndNavigateToMedicAlertSearchMembers() {
        Assert.assertTrue(providerPageContainer.providerHomePage.navigateToProviderHomepage(),
                "The provider home page must be displayed before opening MedicAlert Search Members");
        Assert.assertTrue(providerPageContainer.medicAlertPage.navigateToMedicAlertSearchMembers(),
                "The MedicAlert Search Members page must be displayed");
    }

    @When("I search members by MedicAlert number {string}")
    public void iSearchMembersByMedicAlertNumber(String strMemberNumber) {
        Assert.assertTrue(providerPageContainer.medicAlertPage.searchMemberByNumber(
                TestDataUtil.getValue(strMemberNumber)),
                "The MedicAlert member search by MedicAlert number must be performed");
    }

    @And("I select the reason {string} to view the member")
    public void iSelectTheReasonToViewTheMember(String strReason) {
        Assert.assertTrue(providerPageContainer.medicAlertPage.selectReasonToViewMember(
                TestDataUtil.getValue(strReason)),
                "The reason to view the member must be selected to open the member record");
    }

    @Then("the member record {string} opens")
    public void theMemberRecordOpens(String strVerifyIdentifier) {
        Assert.assertTrue(providerPageContainer.medicAlertPage.verifyMemberRecordOpens(
                TestDataUtil.getValue(strVerifyIdentifier)),
                "The member record must open and display the expected member identifier");
    }

    @When("I search members by NHI {string}")
    public void iSearchMembersByNhi(String strNhi) {
        Assert.assertTrue(providerPageContainer.medicAlertPage.searchMemberByNhi(
                TestDataUtil.getValue(strNhi)),
                "The MedicAlert member search by NHI must be performed");
    }

    @Then("the member {string} is found in the search results")
    public void theMemberIsFoundInTheSearchResults(String strNhi) {
        Assert.assertTrue(providerPageContainer.medicAlertPage.verifyMemberFoundInSearchResults(
                TestDataUtil.getValue(strNhi)),
                "The member must be found in the MedicAlert search results");
    }

    @When("I open the Advanced search in MedicAlert")
    public void iOpenTheAdvancedSearchInMedicAlert() {
        Assert.assertTrue(providerPageContainer.medicAlertPage.openAdvancedSearch(),
                "The MedicAlert Advanced search panel must be displayed");
    }

    @And("I enter the advanced search name {string} and age {string} and date of birth {string} and gender {string} and city {string} and suburb {string} and search")
    public void iEnterTheAdvancedSearchNameAndAgeAndDateOfBirthAndGenderAndCityAndSuburbAndSearch(
            String strName, String strAge, String strDateOfBirth, String strGender,
            String strCity, String strSuburb) {
        Assert.assertTrue(providerPageContainer.medicAlertPage.enterAdvancedSearchAndSearch(
                TestDataUtil.getValue(strName),
                TestDataUtil.getValue(strAge),
                TestDataUtil.getValue(strDateOfBirth),
                TestDataUtil.getValue(strGender),
                TestDataUtil.getValue(strCity),
                TestDataUtil.getValue(strSuburb)),
                "The MedicAlert Advanced search must be performed");
    }

    @Then("matching members are displayed in the advanced search results")
    public void matchingMembersAreDisplayedInTheAdvancedSearchResults() {
        Assert.assertTrue(providerPageContainer.medicAlertPage.verifyAdvancedSearchResultsDisplayed(),
                "The advanced search results must display matching members");
    }

    @When("I open the member tabs {string} and sort and paginate each tab")
    public void iOpenTheMemberTabsAndSortAndPaginateEachTab(String strTabs) {
        Assert.assertTrue(providerPageContainer.medicAlertPage.openMemberTabsAndSortAndPaginate(
                TestDataUtil.getListOfValue(strTabs)),
                "Each member tab must open and be sorted and paginated");
    }

    @Then("each member tab displays its data")
    public void eachMemberTabDisplaysItsData() {
        Assert.assertTrue(providerPageContainer.medicAlertPage.verifyEachMemberTabDisplaysData(),
                "Each member tab must display its data");
    }

    @When("I open the Incident Report tab and click Add Incident")
    public void iOpenTheIncidentReportTabAndClickAddIncident() {
        Assert.assertTrue(providerPageContainer.medicAlertPage.openIncidentReportTabAndClickAddIncident(),
                "The Add Incident form must open from the Incident Report tab");
    }

    @And("I enter the incident description {string} and save the incident")
    public void iEnterTheIncidentDescriptionAndSaveTheIncident(String strDescription) {
        Assert.assertTrue(providerPageContainer.medicAlertPage.enterIncidentDescriptionAndSave(
                TestDataUtil.getValue(strDescription)),
                "The incident must be saved on the automation-owned member record");
    }

    @Then("the incident is saved successfully")
    public void theIncidentIsSavedSuccessfully() {
        Assert.assertTrue(providerPageContainer.medicAlertPage.verifyIncidentSaved(),
                "The incident save success message must be displayed");
    }

    @And("I click View Map and the map is displayed")
    public void iClickViewMapAndTheMapIsDisplayed() {
        Assert.assertTrue(providerPageContainer.medicAlertPage.clickViewMapAndVerifyMapDisplayed(),
                "The map must be displayed after clicking View Map");
    }

    @Given("As a Provider I am on HomePage and navigate to MT32 e-Referrals")
    public void asAProviderIAmOnHomePageAndNavigateToMt32EReferrals() {
        Assert.assertTrue(providerPageContainer.providerHomePage.navigateToProviderHomepage(),
                "The provider home page must be displayed before opening MT32 e-Referrals");
        Assert.assertTrue(providerPageContainer.medicAlertPage.navigateToMt32EReferrals(),
                "The MT32 e-Referrals page must be displayed");
    }

    @Then("the e-Referrals grid is displayed")
    public void theEReferralsGridIsDisplayed() {
        Assert.assertTrue(providerPageContainer.medicAlertPage.verifyEReferralsGridDisplayed(),
                "The e-Referrals grid must be displayed with at least one referral");
    }

    @When("I download the referral {string}")
    public void iDownloadTheReferral(String strReferral) {
        Assert.assertTrue(providerPageContainer.medicAlertPage.downloadReferral(
                TestDataUtil.getValue(strReferral)),
                "The referral must be downloaded from the e-Referrals grid");
    }

    @Then("the referral download success is displayed")
    public void theReferralDownloadSuccessIsDisplayed() {
        Assert.assertTrue(providerPageContainer.medicAlertPage.verifyReferralDownloadSuccess(),
                "The referral download-success indicator must be displayed");
    }

    @And("the new PMS referral {string} appears in the e-Referrals grid")
    public void theNewPmsReferralAppearsInTheEReferralsGrid(String strReferral) {
        Assert.assertTrue(providerPageContainer.medicAlertPage.verifyPmsReferralAppears(
                TestDataUtil.getValue(strReferral)),
                "The new PMS referral must appear in the MMH e-Referrals grid");
    }

    @Given("As a Provider I am on HomePage and navigate to MedicAlert CSV Exports and Reports")
    public void asAProviderIAmOnHomePageAndNavigateToMedicAlertCsvExportsAndReports() {
        Assert.assertTrue(providerPageContainer.providerHomePage.navigateToProviderHomepage(),
                "The provider home page must be displayed before opening MedicAlert CSV Exports and Reports");
        Assert.assertTrue(providerPageContainer.medicAlertPage.navigateToCsvExportsAndReports(),
                "The MedicAlert CSV Exports and Reports page must be displayed");
    }

    @When("I set the export dates from {string} and to {string}")
    public void iSetTheExportDatesFromAndTo(String strFromDate, String strToDate) {
        Assert.assertTrue(providerPageContainer.medicAlertPage.setExportDates(
                TestDataUtil.getValue(strFromDate), TestDataUtil.getValue(strToDate)),
                "The MedicAlert export date range must be set");
    }

    @And("I open each report {string} and its grid is displayed")
    public void iOpenEachReportAndItsGridIsDisplayed(String strReports) {
        Assert.assertTrue(providerPageContainer.medicAlertPage.openEachReportAndVerifyGrid(
                TestDataUtil.getListOfValue(strReports)),
                "Each MedicAlert report must open and display its grid");
    }

    @Then("I export each report to CSV and the download success is displayed")
    public void iExportEachReportToCsvAndTheDownloadSuccessIsDisplayed() {
        Assert.assertTrue(providerPageContainer.medicAlertPage.exportEachReportToCsvAndVerifyDownload(),
                "Each MedicAlert report CSV export must display the download-success indicator");
    }

    @Given("As a Provider I am on HomePage and navigate to MedicAlert MMH Activations")
    public void asAProviderIAmOnHomePageAndNavigateToMedicAlertMmhActivations() {
        Assert.assertTrue(providerPageContainer.providerHomePage.navigateToProviderHomepage(),
                "The provider home page must be displayed before opening MedicAlert MMH Activations");
        Assert.assertTrue(providerPageContainer.medicAlertPage.navigateToMmhActivations(),
                "The MedicAlert MMH Activations page must be displayed");
    }

    @Then("the activated members are displayed")
    public void theActivatedMembersAreDisplayed() {
        Assert.assertTrue(providerPageContainer.medicAlertPage.verifyActivatedMembersDisplayed(),
                "The activated members must be displayed in the MMH Activations grid");
    }

    @And("I open the Audit Report in MedicAlert")
    public void iOpenTheAuditReportInMedicAlert() {
        Assert.assertTrue(providerPageContainer.medicAlertPage.openAuditReport(),
                "The Audit Report must be opened from the MedicAlert module");
    }

    @Then("the login audit is displayed")
    public void theLoginAuditIsDisplayed() {
        Assert.assertTrue(providerPageContainer.medicAlertPage.verifyLoginAuditDisplayed(),
                "The login audit must be displayed in the audit report grid");
    }

    @Given("As a Provider I am on HomePage and navigate to MedicAlert Update Email")
    public void asAProviderIAmOnHomePageAndNavigateToMedicAlertUpdateEmail() {
        Assert.assertTrue(providerPageContainer.providerHomePage.navigateToProviderHomepage(),
                "The provider home page must be displayed before opening MedicAlert Update Email");
        Assert.assertTrue(providerPageContainer.medicAlertPage.navigateToUpdateEmail(),
                "The MedicAlert Update Email page must be displayed");
    }

    @When("I enter the Member ID {string} and email {string} and new email {string} and click Check")
    public void iEnterTheMemberIdAndEmailAndNewEmailAndClickCheck(
            String strMemberId, String strEmail, String strNewEmail) {
        Assert.assertTrue(providerPageContainer.medicAlertPage.enterUpdateEmailDetailsAndCheck(
                TestDataUtil.getValue(strMemberId),
                TestDataUtil.getValue(strEmail),
                TestDataUtil.getValue(strNewEmail)),
                "The member email update details must be entered and checked");
    }

    @Then("the member email is verified for update")
    public void theMemberEmailIsVerifiedForUpdate() {
        Assert.assertTrue(providerPageContainer.medicAlertPage.verifyEmailCheckedForUpdate(),
                "The member email must be verified and ready for the update after Check");
    }

    @And("I click Update and the member email is updated successfully")
    public void iClickUpdateAndTheMemberEmailIsUpdatedSuccessfully() {
        Assert.assertTrue(providerPageContainer.medicAlertPage.clickUpdateAndVerifyEmailUpdated(),
                "The member email update must complete with the success message");
    }
```

Binding -> feature step usage map:

| Binding text | Feature steps |
| --- | --- |
| `As a Provider I am on HomePage and navigate to MedicAlert Search Members` | `PP-MDA-01.01`/`.02`/`.03`/`.04`/`.05` Given |
| `I search members by MedicAlert number {string}` | `PP-MDA-01.01`/`.04`/`.05` When |
| `I select the reason {string} to view the member` | `PP-MDA-01.01`/`.04`/`.05` And |
| `the member record {string} opens` | `PP-MDA-01.01`/`.04`/`.05` Then |
| `I search members by NHI {string}` | `PP-MDA-01.02` When |
| `the member {string} is found in the search results` | `PP-MDA-01.02` Then |
| `I open the Advanced search in MedicAlert` | `PP-MDA-01.03` When |
| `I enter the advanced search name {string} and age {string} and date of birth {string} and gender {string} and city {string} and suburb {string} and search` | `PP-MDA-01.03` And |
| `matching members are displayed in the advanced search results` | `PP-MDA-01.03` Then |
| `I open the member tabs {string} and sort and paginate each tab` | `PP-MDA-01.04` When |
| `each member tab displays its data` | `PP-MDA-01.04` Then |
| `I open the Incident Report tab and click Add Incident` | `PP-MDA-01.05` When |
| `I enter the incident description {string} and save the incident` | `PP-MDA-01.05` And |
| `the incident is saved successfully` | `PP-MDA-01.05` Then |
| `I click View Map and the map is displayed` | `PP-MDA-01.05` And |
| `As a Provider I am on HomePage and navigate to MT32 e-Referrals` | `PP-MDA-01.06` Given |
| `the e-Referrals grid is displayed` | `PP-MDA-01.06` Then |
| `I download the referral {string}` | `PP-MDA-01.06` When |
| `the referral download success is displayed` | `PP-MDA-01.06` Then |
| `the new PMS referral {string} appears in the e-Referrals grid` | `PP-MDA-01.06` And |
| `As a Provider I am on HomePage and navigate to MedicAlert CSV Exports and Reports` | `PP-MDA-01.07` Given |
| `I set the export dates from {string} and to {string}` | `PP-MDA-01.07` When |
| `I open each report {string} and its grid is displayed` | `PP-MDA-01.07` And |
| `I export each report to CSV and the download success is displayed` | `PP-MDA-01.07` Then |
| `As a Provider I am on HomePage and navigate to MedicAlert MMH Activations` | `PP-MDA-01.08` Given |
| `the activated members are displayed` | `PP-MDA-01.08` Then |
| `I open the Audit Report in MedicAlert` | `PP-MDA-01.08` And |
| `the login audit is displayed` | `PP-MDA-01.08` Then |
| `As a Provider I am on HomePage and navigate to MedicAlert Update Email` | `PP-MDA-01.09` Given |
| `I enter the Member ID {string} and email {string} and new email {string} and click Check` | `PP-MDA-01.09` When |
| `the member email is verified for update` | `PP-MDA-01.09` Then |
| `I click Update and the member email is updated successfully` | `PP-MDA-01.09` And |

The Background login step reuses the existing binding
`As a user Iam on Provider login and I enter {string} and {string} for Provider`
(`ProviderWebSteps.java`, line 138) — byte-for-byte, including the space
before each quoted parameter — no new login binding.

The runner `MedicAlertCukes` (authored by this batch) selects `@MEDICALERT`
over `MedicAlert.feature` with provider glue `{"Happy_Path_Provider_Web"}`;
no patient-side steps are used by these scenarios, so no patient glue is
added.

## 3. `config/testdata/testdata.xlsx` (worksheet `Happy_Path_Provider_Web`)

Append-only proposal, rows in `docs/migration/batches/mda01/testdata-append.json`.
The workbook itself is not edited by this batch. Reused keys: `EMAIL`,
`PASSWORD` (Background login). New keys: `MDA01_MEMBER_NUMBER`,
`MDA01_VIEW_REASON`, `MDA01_MEMBER_VERIFY`, `MDA01_MEMBER_NHI`,
`MDA01_ADV_NAME`, `MDA01_ADV_AGE`, `MDA01_ADV_DOB`, `MDA01_ADV_GENDER`,
`MDA01_ADV_CITY`, `MDA01_ADV_SUBURB`, `MDA01_MEMBER_TABS`,
`MDA01_INCIDENT_DESCRIPTION`, `MDA01_REFERRAL_DOWNLOAD`,
`MDA01_PMS_REFERRAL_VERIFY`, `MDA01_EXPORT_FROM_DATE`,
`MDA01_EXPORT_TO_DATE`, `MDA01_EXPORT_REPORTS`,
`MDA01_UPDATE_MEMBER_ID`, `MDA01_UPDATE_CURRENT_EMAIL`,
`MDA01_UPDATE_NEW_EMAIL`.

The member, incident and update-email keys are LIVE MUTATION inputs against
a real MedicAlert member record; execution requires an authorized
automation-owned member fixture, and the proposed values stay blank
(NOT_VERIFIED) so no fabricated member data can run.
