# Yet-to-Automate Migration Plan — 2026-12-03

Overall plan for authoring every remaining `Yet to Automate using AI` scenario from
`config/excel/MMH_Provider_Portal_Happy_Path_Checklist_V9_3_2_FINAL.xlsx`
(sheet `Happy Path Checklist`, 122 rows) into this repository.

Commander session: OpenCode (single writer for shared files). Authoring batches
are dispatched to subagents with disjoint file ownership; the commander
integrates shared files, compiles, dry-runs, and commits per module.

## Authoring rules (binding for every batch)

In addition to `guidelines.md` and `FRAMEWORK_ANALYSIS.md`:

1. **Cucumber slash rule (verified, fact f119).** cucumber-expressions 16.0.0
   treats an unescaped `/` in a step-definition text as the alternative
   separator: `Add/Edit` never matches the literal text `Add/Edit`. Any new
   binding whose text contains a literal `/` must escape it as `\/` (Java
   source `"Add\\/Edit"`). The `.feature` step text keeps the literal `/`.
2. **Shared files are proposal-only.** `stepDefinitions/ProviderWebSteps.java`,
   `ProviderPageContainer.java`, `pages/ProviderHomePage.java` and
   `config/testdata/testdata.xlsx` are owned by the single writer. Batches
   author disjoint files (feature, own page(s), own runner) and return the
   exact Java snippets for the shared files in
   `docs/migration/batches/<batch>/integrations.md`.
3. **Validation gates.** Every batch ends with: `mvn test-compile` green and a
   targeted dry-run of its runner
   (`-Dapp=Happy_Path_Provider_Web -Drunner=<Runner> -Dcucumber.execution.dry-run=true`,
   no `execution_type`) that selects a nonzero scenario count and resolves
   every step. Validation is performed by the commander after integration.
4. **Testdata.** New inputs are proposed as append-only rows in
   `docs/migration/batches/<batch>/testdata-append.json` (KEY/UAT/PROD/PREPROD
   columns, schema comment). Values may be copied from an existing workbook key
   only when the entity/role/environment matches; otherwise left blank with
   status `NOT_VERIFIED`. The workbook itself is not edited by batches.
5. **Locators.** Prefer live DOM discovery via the Playwright MCP browser when
   an authenticated session is available; otherwise author locators by
   mirroring the verified conventions of the existing pages (Angular Material:
   `mat-select`, `@formcontrolname`, `//span[contains(text(),'...')]`,
   `//mat-progress-spinner[@role='progressbar']` spinner waits) and record in
   the batch report that they are convention-based pending live certification.
   No absolute/positional XPath without a documented reason.
6. **Reporting.** Every batch writes `docs/migration/batches/<batch>/REPORT.md`
   with the migration record fields of guidelines section 4, and reports
   authored / compiled / binding-checked / live-executed as separate outcomes.

## Build & validation commands

```powershell
$mvn = "C:\Users\msaran\dev\testing_suite\artifacts\login-page-generation-20261203\build-tools\apache-maven-3.9.9\bin\mvn.cmd"
& $mvn --batch-mode --no-transfer-progress -DskipTests test-compile
& $mvn --batch-mode --no-transfer-progress test '-Dapp=Happy_Path_Provider_Web' '-Drunner=<Runner>' '-Dcucumber.execution.dry-run=true'
```

Known trap: a stale `target/test-classes/java/` directory makes Surefire fail
with "Prohibited package name: java.*". Delete it if it reappears.

## Batch map (status tracked per module)

| Batch | Scenario IDs | Owning files | Status |
|---|---|---|---|
| act02 (baseline) | PP-ACT-02.01-.06 | `Login_Page.feature`, `LoginPage`, `LoginPageCukes` | authored earlier; dry-run 6/6 passed |
| pra01 (rest) | PP-PRA-01.01, .04-.10 | `Practice_Directory_01/04..10.feature`, `PracticeDirectoryPage` | pending |
| pra02 | PP-PRA-02.01-.04 | `Online_Practice_Terms.feature`, `PracticeTermsPage` | pending |
| pra03 | PP-PRA-03.01-.02 | `Manage_Providers.feature`, `ManageProvidersPage` | pending |
| apc09 | PP-APC-09.01-.02 | `Alternative_Providers.feature`, `AlternativeProviderPage` | pending |
| svc01a | PP-SVC-01.01-.13 | `Setup_Services` feature additions, `SetupServicesPage` | pending |
| svc01b | PP-SVC-01.14-.26 | `Setup_Services` feature additions, `SetupServicesPage` | pending |
| svc02 | PP-SVC-02.01-.03 | `Service_Booking_E2E.feature`, patient pages reuse | pending |
| pay01 | PP-PAY-01.01-.04 | `OnlinePaymentSettings.feature`, `OnlinePaymentSettingsPage` | pending |
| pay03 | PP-PAY-03.01-.02 | `Payment_Report.feature`, `PaymentReportPage` | pending |
| msg04 | PP-MSG-04.01-.05 | `Provider_Messages.feature` additions, `ProviderMessagesPage` | pending |
| msg07 | PP-MSG-07.01-.05 | `Out_Of_Office_Rules.feature`, `ProviderMessagesPage` | pending |
| pat06 | PP-PAT-06.20 | `Search_Patient_Message.feature` | pending |
| sehr03 | PP-SEH-03.01-.05 | `SEHR_Audit_Group.feature`, `SehrAuditPage` | pending |
| com01 | PP-COM-01.01-.04 | `Notice_Board.feature`, `NoticeBoardPage` | pending |
| ssr01 | PP-SSR-01.01-.05 | `Self_Registration.feature`, `SelfRegistrationPage` | pending |
| ssr06 | PP-SSR-06.01-.02 | `Care_Kiosk.feature`, `CareKioskPage` | pending |
| rpt04 | PP-RPT-04.01-.14 | `MMH_Report_Admin.feature`, `ReportAdminPage` | pending |
| mda01 | PP-MDA-01.01-.09 | `MedicAlert.feature`, `MedicAlertPage` | pending |
| con01+02 | PP-CON-01.01-.02, PP-CON-02.01-.05 | `Connected_Services.feature`, `ConnectedServicesPage` | pending |
| hlp03 | PP-HLP-03.01-.04, .06, .07 | `Provider_Footer.feature`, `ProviderFooterPage` | pending |

Scenario source data for every batch: the commander extracts the exact
checklist rows and embeds them in the batch assignment
(`docs/migration/batches/<batch>/assignment.json`).

## Integration ledger

| Commit | Content |
|---|---|
| bc8f6e7 | Login footer PP-ACT-02.01-.06 + guidelines/FRAMEWORK_ANALYSIS/checklist workbook |
| 60d45f2 | PP-PRA-01.02 (cherry-pick of worktree 25b83e8) |
| 89a3650 | PP-PRA-01.03 Delete Staff + slash-escape binding fix |
