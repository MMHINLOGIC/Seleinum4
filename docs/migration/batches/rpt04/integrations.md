# rpt04 — proposed shared-file additions (PP-RPT-04.01 – PP-RPT-04.14)

These edits are **proposal-only**. The shared files are owned by the single
writer (commander); this batch does not edit them. All snippets are exact and
ready to paste into the existing files.

Slash rule check (PLAN rule 1, fact f119): no proposed binding text below
contains a literal `/` — the checklist wording "select DHB/PHO where required"
is expressed as `selecting DHB {string} and PHO {string} where required`, and
no report name in `docs/migration/batches/rpt04/assignment.json` contains a
slash (verified per row) — so no `\\/` escaping is required in any annotation.
The `.feature` steps keep the same slash-free wording.

## 1. `src/test/java/Happy_Path_Provider_Web/ProviderPageContainer.java`

### 1a. Public field (next to the other page fields)

```java
    public ReportAdminPage reportAdminPage;
```

### 1b. Initialization inside `initPages()`

```java
        reportAdminPage = new ReportAdminPage(driver);
```

## 2. `src/test/java/Happy_Path_Provider_Web/stepDefinitions/ProviderWebSteps.java`

New bindings to append (uses the existing constructor-injected
`providerPageContainer`; imports `TestDataUtil`, `Assert`, `When`/`Then`/`Given`/
`And` already present in the file). None of these texts collide with an
existing expression in `ProviderWebSteps.java` or the patient glue packages
(checked 2026-12-03: no existing binding mentions "Access Permission",
"Report Admin", "MMH Usage Reports", "report access" or a standalone provider
logout).

```java
    // ------------------------------------------------------------------
    // PP-RPT-04.01 - .14 - MMH Report Admin & Access Permission (rpt04).
    // ------------------------------------------------------------------

    @Given("As a Provider I am on HomePage and navigate to Access Permission")
    public void asAProviderIAmOnHomePageAndNavigateToAccessPermission() {
        Assert.assertTrue(providerPageContainer.reportAdminPage.navigateToAccessPermission());
    }

    @When("I open the Report Access Role section and grant the report access role to the user with email {string}")
    public void iOpenTheReportAccessRoleSectionAndGrantTheReportAccessRoleToTheUserWithEmail(String strEmail) {
        Assert.assertTrue(providerPageContainer.reportAdminPage
                .grantReportAccessRole(TestDataUtil.getValue(strEmail)));
    }

    @Then("the role added to the user message is displayed")
    public void theRoleAddedToTheUserMessageIsDisplayed() {
        Assert.assertTrue(providerPageContainer.reportAdminPage.verifyRoleAddedToUser());
    }

    @When("I log out of the Provider portal")
    public void iLogOutOfTheProviderPortal() {
        Assert.assertTrue(providerPageContainer.providerHomePage.clickProviderLogoutButton());
    }

    @Then("the MMH Usage Reports menu is displayed")
    public void theMmhUsageReportsMenuIsDisplayed() {
        Assert.assertTrue(providerPageContainer.reportAdminPage.verifyMmhUsageReportsMenuShown());
    }

    @When("I select the report {string} and the user {string} and add the report access")
    public void iSelectTheReportAndTheUserAndAddTheReportAccess(String strReport, String strUserEmail) {
        Assert.assertTrue(providerPageContainer.reportAdminPage.authoriseUserForReport(
                TestDataUtil.getValue(strReport),
                TestDataUtil.getValue(strUserEmail)));
    }

    @Then("the report {string} is shown as authorised for the user")
    public void theReportIsShownAsAuthorisedForTheUser(String strReport) {
        Assert.assertTrue(providerPageContainer.reportAdminPage
                .verifyReportAuthorisedForUser(TestDataUtil.getValue(strReport)));
    }

    @When("I open MMH Usage Reports")
    public void iOpenMmhUsageReports() {
        Assert.assertTrue(providerPageContainer.reportAdminPage.navigateToMmhUsageReports());
    }

    @Then("the report {string} is available in MMH Usage Reports")
    public void theReportIsAvailableInMmhUsageReports(String strReport) {
        Assert.assertTrue(providerPageContainer.reportAdminPage
                .verifyReportAvailableInUsageReports(TestDataUtil.getValue(strReport)));
    }

    @Then("the unauthorised report {string} is hidden from MMH Usage Reports")
    public void theUnauthorisedReportIsHiddenFromMmhUsageReports(String strReport) {
        Assert.assertTrue(providerPageContainer.reportAdminPage
                .verifyReportNotAvailableInUsageReports(TestDataUtil.getValue(strReport)));
    }

    @When("I open the report {string} in MMH Usage Reports")
    public void iOpenTheReportInMmhUsageReports(String strReport) {
        Assert.assertTrue(providerPageContainer.reportAdminPage
                .openReportInUsageReports(TestDataUtil.getValue(strReport)));
    }

    @Given("As a Provider I am on HomePage and navigate to Report Admin")
    public void asAProviderIAmOnHomePageAndNavigateToReportAdmin() {
        Assert.assertTrue(providerPageContainer.reportAdminPage.navigateToReportAdmin());
    }

    @When("I select the report {string} in Report Admin and move the user {string} selecting DHB {string} and PHO {string} where required")
    public void iSelectTheReportInReportAdminAndMoveTheUserSelectingDhbAndPhoWhereRequired(
            String strReport, String strUserEmail, String strDhb, String strPho) {
        Assert.assertTrue(providerPageContainer.reportAdminPage.selectReportAndMoveUser(
                TestDataUtil.getValue(strReport),
                TestDataUtil.getValue(strUserEmail),
                TestDataUtil.getValue(strDhb),
                TestDataUtil.getValue(strPho)));
    }

    @Then("the report {string} summary grid is shown with the username {string} and the time zone")
    public void theReportSummaryGridIsShownWithTheUsernameAndTheTimeZone(String strReport, String strUserName) {
        Assert.assertTrue(providerPageContainer.reportAdminPage.verifyReportSummaryGridShown(
                TestDataUtil.getValue(strReport),
                TestDataUtil.getValue(strUserName)));
    }

    @When("I download the report as Excel")
    public void iDownloadTheReportAsExcel() {
        Assert.assertTrue(providerPageContainer.reportAdminPage.downloadReportAsExcel());
    }

    @When("I download the report as PDF")
    public void iDownloadTheReportAsPdf() {
        Assert.assertTrue(providerPageContainer.reportAdminPage.downloadReportAsPdf());
    }
```

Binding -> feature step usage map:

| Binding text | Feature steps |
| --- | --- |
| `As a Provider I am on HomePage and navigate to Access Permission` | `PP-RPT-04.01` Given, `PP-RPT-04.02` Given |
| `I open the Report Access Role section and grant the report access role to the user with email {string}` | `PP-RPT-04.01` When |
| `the role added to the user message is displayed` | `PP-RPT-04.01` Then |
| `I log out of the Provider portal` | `PP-RPT-04.01` And, `PP-RPT-04.02` And (single binding reused) |
| `the MMH Usage Reports menu is displayed` | `PP-RPT-04.01` Then |
| `I select the report {string} and the user {string} and add the report access` | `PP-RPT-04.02` When |
| `the report {string} is shown as authorised for the user` | `PP-RPT-04.02` Then |
| `I open MMH Usage Reports` | `PP-RPT-04.02` When, `PP-RPT-04.03-.14` outline And (single binding reused) |
| `the report {string} is available in MMH Usage Reports` | `PP-RPT-04.02` Then |
| `the unauthorised report {string} is hidden from MMH Usage Reports` | `PP-RPT-04.02` And |
| `I open the report {string} in MMH Usage Reports` | `PP-RPT-04.02` And, `PP-RPT-04.03-.14` outline And (single binding reused) |
| `As a Provider I am on HomePage and navigate to Report Admin` | `PP-RPT-04.03-.14` outline Given |
| `I select the report {string} in Report Admin and move the user {string} selecting DHB {string} and PHO {string} where required` | `PP-RPT-04.03-.14` outline When |
| `the report {string} summary grid is shown with the username {string} and the time zone` | `PP-RPT-04.03-.14` outline Then |
| `I download the report as Excel` | `PP-RPT-04.03-.14` outline And |
| `I download the report as PDF` | `PP-RPT-04.03-.14` outline And |

The Background login step and both re-login steps reuse the existing binding
`As a user Iam on Provider login and I enter {string} and {string} for Provider`
(`ProviderWebSteps.java`, line 138) — byte-for-byte, no new login binding.
The logout binding reuses the existing `ProviderHomePage.clickProviderLogoutButton()`
page method (`ProviderHomePage.java`, line 892); only the binding is new. Note
`clickProviderLogoutButton()` returns true only under
`-Dexecution_type=browser`, matching how the suite's live runs execute.

## 3. `config/testdata/testdata.xlsx` (worksheet `Happy_Path_Provider_Web`)

Append-only proposal, rows in `docs/migration/batches/rpt04/testdata-append.json`.
The workbook itself is not edited by this batch.
