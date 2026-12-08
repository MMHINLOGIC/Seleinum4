# sehr03 — proposed shared-file additions (PP-SEH-03.01 – PP-SEH-03.05)

These edits are **proposal-only**. The shared files are owned by the single
writer (commander); this batch does not edit them. All snippets are exact and
ready to paste into the existing files.

Slash rule check: no proposed binding text below contains a literal `/`
(the "Clinical/Non-clinical" choice of checklist row 355 is parameterized as
the data key `SEHR_GROUP_STAFF_TYPE` instead of being embedded in the step
text), so no `\/` escaping is required in any annotation.

Collision check (2026-12-03): none of the proposed texts collide with an
existing expression in `ProviderWebSteps.java` or the patient
`WebSteps.java` glue packages; the suite-wide search for SEHR / Access
Audit / Manage SEHR Group / Group Settings / Create Staff coverage found no
existing bindings (see REPORT.md reuse map).

## 1. `src/test/java/Happy_Path_Provider_Web/ProviderPageContainer.java`

### 1a. Public field (next to the other page fields)

```java
    public SehrAuditPage sehrAuditPage;
```

### 1b. Initialization inside `initPages()`

```java
        sehrAuditPage = new SehrAuditPage(driver);
```

## 2. `src/test/java/Happy_Path_Provider_Web/stepDefinitions/ProviderWebSteps.java`

New bindings to append (uses the existing constructor-injected
`providerPageContainer`; imports `TestDataUtil`, `Assert`,
`Given`/`When`/`Then`/`And` already present in the file). The navigation
Givens reuse the existing verified `providerHomePage.navigateToProviderHomepage()`
helper, matching the Practice Directory / Online Practice T&Cs pattern.

```java
    // ------------------------------------------------------------------
    // PP-SEH-03.01 - .05 - SEHR Access Audit & Group (sehr03 batch).
    // ------------------------------------------------------------------

    @Given("As a Provider I am on HomePage and navigate to the SEHR Access Audit page")
    public void asAProviderIAmOnHomePageAndNavigateToTheSehrAccessAuditPage() {
        Assert.assertTrue(providerPageContainer.providerHomePage.navigateToProviderHomepage(),
                "The provider home page must be displayed before opening SEHR Access Audit");
        Assert.assertTrue(providerPageContainer.sehrAuditPage.navigateToSehrAccessAudit(),
                "The SEHR Access Audit page must be displayed");
    }

    @When("I search the Access Audit for group {string} with patient name or NHI {string} from date {string} and to date {string}")
    public void iSearchTheAccessAuditForGroupWithPatientNameOrNhiFromDateAndToDate(
            String strGroup, String strPatient, String strFromDate, String strToDate) {
        Assert.assertTrue(providerPageContainer.sehrAuditPage.searchAccessAudit(
                TestDataUtil.getValue(strGroup),
                TestDataUtil.getValue(strPatient),
                TestDataUtil.getValue(strFromDate),
                TestDataUtil.getValue(strToDate)),
                "The Access Audit search must be applied");
    }

    @Then("I should see the access audit records displayed")
    public void iShouldSeeTheAccessAuditRecordsDisplayed() {
        Assert.assertTrue(providerPageContainer.sehrAuditPage.verifyAccessAuditRecordsDisplayed(),
                "The Access Audit records grid must be displayed with at least one audit record");
    }

    @And("I click Clear on the Access Audit search")
    public void iClickClearOnTheAccessAuditSearch() {
        Assert.assertTrue(providerPageContainer.sehrAuditPage.clearAccessAuditFilters(),
                "The Access Audit Clear action must be performed");
    }

    @Then("the Access Audit search filters are reset")
    public void theAccessAuditSearchFiltersAreReset() {
        Assert.assertTrue(providerPageContainer.sehrAuditPage.verifyAccessAuditFiltersReset(),
                "The Access Audit filters must be reset after Clear");
    }

    @When("I export the Access Audit to Excel")
    public void iExportTheAccessAuditToExcel() {
        Assert.assertTrue(providerPageContainer.sehrAuditPage.exportAccessAuditToExcel(),
                "The Access Audit Excel export must complete");
    }

    @Then("the Access Audit export download success is displayed")
    public void theAccessAuditExportDownloadSuccessIsDisplayed() {
        Assert.assertTrue(providerPageContainer.sehrAuditPage.verifyAccessAuditExportDownloadSuccess(),
                "The Access Audit export download-success indicator must be displayed");
    }

    @Given("As a Provider I am on HomePage and navigate to Manage SEHR Group")
    public void asAProviderIAmOnHomePageAndNavigateToManageSehrGroup() {
        Assert.assertTrue(providerPageContainer.providerHomePage.navigateToProviderHomepage(),
                "The provider home page must be displayed before opening Manage SEHR Group");
        Assert.assertTrue(providerPageContainer.sehrAuditPage.navigateToManageSehrGroup(),
                "The Manage SEHR Group page must be displayed");
    }

    @When("I search practices in Manage SEHR Group for {string}")
    public void iSearchPracticesInManageSehrGroupFor(String strPractice) {
        Assert.assertTrue(providerPageContainer.sehrAuditPage.searchPracticesInSehrGroup(
                TestDataUtil.getValue(strPractice)),
                "The practice search in Manage SEHR Group must return the target practice");
    }

    @And("I click the No link for the practice {string} in the SEHR group practices list and confirm Yes")
    public void iClickTheNoLinkForThePracticeInTheSehrGroupPracticesListAndConfirmYes(String strPractice) {
        Assert.assertTrue(providerPageContainer.sehrAuditPage.clickNoLinkForPracticeAndConfirmYes(
                TestDataUtil.getValue(strPractice)),
                "The practice 'No' link must be clicked and confirmed Yes to add it to the SEHR group");
    }

    @Then("the practice {string} is shown as a member of the SEHR group")
    public void thePracticeIsShownAsAMemberOfTheSehrGroup(String strPractice) {
        Assert.assertTrue(providerPageContainer.sehrAuditPage.verifyPracticeIsSehrGroupMember(
                TestDataUtil.getValue(strPractice)),
                "The practice must be shown as a Yes member of the SEHR group");
    }

    @When("I open the practice {string} and select the {string} tab in Manage SEHR Group")
    public void iOpenThePracticeAndSelectTheTabInManageSehrGroup(String strPractice, String strStaffType) {
        Assert.assertTrue(providerPageContainer.sehrAuditPage.openPracticeAndSelectStaffTab(
                TestDataUtil.getValue(strPractice), TestDataUtil.getValue(strStaffType)),
                "The practice staff tab must be opened in Manage SEHR Group");
    }

    @And("I click Create Staff and enter the email {string} and click Add and confirm Yes")
    public void iClickCreateStaffAndEnterTheEmailAndClickAddAndConfirmYes(String strStaffEmail) {
        Assert.assertTrue(providerPageContainer.sehrAuditPage.createStaffWithEmailAndConfirm(
                TestDataUtil.getValue(strStaffEmail)),
                "The staff member must be added through Create Staff, Add and confirm Yes");
    }

    @Then("the staff member {string} is shown as a SEHR group member")
    public void theStaffMemberIsShownAsASehrGroupMember(String strStaff) {
        Assert.assertTrue(providerPageContainer.sehrAuditPage.verifyStaffIsSehrGroupMember(
                TestDataUtil.getValue(strStaff)),
                "The staff member must be shown in the SEHR group member list");
    }

    @Given("As a Provider I am on HomePage and navigate to SEHR Group Settings")
    public void asAProviderIAmOnHomePageAndNavigateToSehrGroupSettings() {
        Assert.assertTrue(providerPageContainer.providerHomePage.navigateToProviderHomepage(),
                "The provider home page must be displayed before opening SEHR Group Settings");
        Assert.assertTrue(providerPageContainer.sehrAuditPage.navigateToSehrGroupSettings(),
                "The SEHR Group Settings page must be displayed");
    }

    @When("I open the care setting {string} in the SEHR Group Settings")
    public void iOpenTheCareSettingInTheSehrGroupSettings(String strCareSetting) {
        Assert.assertTrue(providerPageContainer.sehrAuditPage.openCareSetting(
                TestDataUtil.getValue(strCareSetting)),
                "The care setting must be opened from the SEHR Group Settings");
    }

    @Then("the care setting summary is displayed")
    public void theCareSettingSummaryIsDisplayed() {
        Assert.assertTrue(providerPageContainer.sehrAuditPage.verifyCareSettingSummaryDisplayed(),
                "The care setting summary must be displayed");
    }
```

Binding -> feature step usage map:

| Binding text | Feature steps |
| --- | --- |
| `As a Provider I am on HomePage and navigate to the SEHR Access Audit page` | `PP-SEH-03.01` Given, `PP-SEH-03.02` Given |
| `I search the Access Audit for group {string} with patient name or NHI {string} from date {string} and to date {string}` | `PP-SEH-03.01` When |
| `I should see the access audit records displayed` | `PP-SEH-03.01` Then |
| `I click Clear on the Access Audit search` | `PP-SEH-03.01` And |
| `the Access Audit search filters are reset` | `PP-SEH-03.01` And (Then chain) |
| `I export the Access Audit to Excel` | `PP-SEH-03.02` When |
| `the Access Audit export download success is displayed` | `PP-SEH-03.02` Then |
| `As a Provider I am on HomePage and navigate to Manage SEHR Group` | `PP-SEH-03.03` Given, `PP-SEH-03.04` Given |
| `I search practices in Manage SEHR Group for {string}` | `PP-SEH-03.03` When |
| `I click the No link for the practice {string} in the SEHR group practices list and confirm Yes` | `PP-SEH-03.03` And |
| `the practice {string} is shown as a member of the SEHR group` | `PP-SEH-03.03` Then |
| `I open the practice {string} and select the {string} tab in Manage SEHR Group` | `PP-SEH-03.04` When |
| `I click Create Staff and enter the email {string} and click Add and confirm Yes` | `PP-SEH-03.04` And |
| `the staff member {string} is shown as a SEHR group member` | `PP-SEH-03.04` Then |
| `As a Provider I am on HomePage and navigate to SEHR Group Settings` | `PP-SEH-03.05` Given |
| `I open the care setting {string} in the SEHR Group Settings` | `PP-SEH-03.05` When |
| `the care setting summary is displayed` | `PP-SEH-03.05` Then |

The Background login step reuses the existing binding
`As a user Iam on Provider login and I enter {string} and {string} for Provider`
(`ProviderWebSteps.java`, line 138) — no new login binding.

The runner `SehrAuditCukes` (authored by this batch) selects `@SEHR_AUDIT_GROUP`
over `SEHR_Audit_Group.feature` with provider glue
`{"Happy_Path_Provider_Web"}`; no patient-side steps are used by these
scenarios, so no patient glue is added.

## 3. `config/testdata/testdata.xlsx` (worksheet `Happy_Path_Provider_Web`)

Append-only proposal, rows in `docs/migration/batches/sehr03/testdata-append.json`.
The workbook itself is not edited by this batch. Reused keys: `EMAIL`,
`PASSWORD` (Background login). New keys: `SEHR_AUDIT_GROUP`,
`SEHR_AUDIT_PATIENT`, `SEHR_AUDIT_FROM_DATE`, `SEHR_AUDIT_TO_DATE`,
`SEHR_GROUP_PRACTICE`, `SEHR_GROUP_STAFF_PRACTICE`, `SEHR_GROUP_STAFF_TYPE`,
`SEHR_GROUP_STAFF_EMAIL`, `SEHR_GROUP_STAFF_VERIFY`,
`SEHR_GROUP_CARE_SETTING`.
