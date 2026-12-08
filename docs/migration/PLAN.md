# Yet-to-Automate Migration Plan â€” 2026-12-03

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
| act02 (baseline) | PP-ACT-02.01-.06 | `Login_Page.feature`, `LoginPage`, `LoginPageCukes` | dry-run 6/6; footer locators LIVE-CERTIFIED (docs/migration/batches/act02/live-certification.md) |
| pra01 (rest) | PP-PRA-01.01, .04-.10 | `Practice_Directory_01/04..10.feature`, `PracticeDirectoryPage` | dry-run 10/10 module-wide (commit ff9d7c4) |
| pra02 | PP-PRA-02.01-.04 | `Online_Practice_Terms.feature`, `PracticeTermsPage` | dry-run 4/4 (commit 6d9c464) |
| pra03 | PP-PRA-03.01-.02 | `Manage_Providers.feature`, `ManageProvidersPage` | dry-run 1/1 new + tagged legacy chain (commit e5e7f8b) |
| apc09 | PP-APC-09.01-.02 | `Alternative_Providers.feature`, `AlternativeProviderPage` | dry-run 5/5 incl. tagged legacy chain (commit 66aa1ef) |
| svc01a | PP-SVC-01.01-.13 | `Configure_Services.feature`, `ConfigureServicesPage` | dry-run 13/13 (commit f3ad286) |
| svc01b | PP-SVC-01.14-.26 | `Configure_Services.feature`, `ConfigureServicesPage` | dry-run 26/26 module-wide (commit 5921bcf) |
| svc02 | PP-SVC-02.01-.03 | `Service_Booking_E2E.feature`, patient pages reuse | dry-run 3/3 (commit 51b9b65) |
| pay01 | PP-PAY-01.01-.04 | `Merchant_Account_Setup.feature`, `MerchantAccountSetupPage` | dry-run 4/4 (commit cfbb2e5) |
| pay03 | PP-PAY-03.01-.02 | `Payment_Report.feature`, `PaymentReportPage` | dry-run 2/2 (commit d8ea4c8) |
| msg04 | PP-MSG-04.01-.05 | `Out_Of_Office_Patient_Impact.feature`, `ProviderMessagesPage` | dry-run 5/5 (commit 305550c) |
| msg07 | PP-MSG-07.01-.05 | `Out_Of_Office_Rules.feature`, `ProviderMessagesPage` | dry-run 5/5 (commit 8258dee) |
| pat06 | PP-PAT-06.20 | `Search_Patient_Message.feature`, `ProviderPatientSearchPage` | dry-run 1/1 (commit d72b8c7) |
| sehr03 | PP-SEH-03.01-.05 | `SEHR_Audit_Group.feature`, `SehrAuditPage` | dry-run 5/5 (commit 324ca64) |
| com01 | PP-COM-01.01-.04 | `Notice_Board.feature`, `NoticeBoardPage` | dry-run 4/4 (commit f62160d) |
| ssr01 | PP-SSR-01.01-.05 | `Self_Registration.feature`, `SelfRegistrationPage` | dry-run 5/5 (commit 307e415) |
| ssr06 | PP-SSR-06.01-.02 | `Care_Kiosk.feature`, `CareKioskPage` | dry-run 2/2 (commit 4fa4442) |
| rpt04 | PP-RPT-04.01-.14 | `MMH_Report_Admin.feature`, `ReportAdminPage` | dry-run 14/14 (commit e962170) |
| mda01 | PP-MDA-01.01-.09 | `MedicAlert.feature`, `MedicAlertPage` | dry-run 9/9 (commit 49a4c3f) |
| con01+02 | PP-CON-01.01-.02, PP-CON-02.01-.05 | `Connected_Services.feature`, `ConnectedServicesPage` | dry-run 26 rows incl. 20-provider outline (commit faca443) |
| hlp03 | PP-HLP-03.01-.04, .06, .07 | `Provider_Footer.feature`, `ProviderFooterPage` | dry-run 6/6 (commit 7dee853) |

Testdata: 102 keys committed for Waves A+B (ecba3f5) plus 101 keys for Waves C+D (128281e); both appends Fillo-read verified with zero original-region diffs. Final regression sweep of all 20 module runners against the final shared-glue state: every scenario resolved, zero undefined steps.

## Final validation evidence (2026-12-03)

All 122 checklist scenarios are authored, compiled, and binding-checked: full mvn test-compile BUILD SUCCESS; targeted dry-runs (-Dcucumber.execution.dry-run=true, no execution_type) resolve every step of every module runner: Login 6, PracticeDirectoryAll 10, PracticeTerms 4, MerchantAccountSetup 4, PaymentReport 2, ManageProviders03 1 (+ tagged legacy chain for 03.02), AlternativeProviders09 5 (incl. tagged legacy chain for 09.02), SehrAudit 5, NoticeBoard 4, OutOfOfficePatientImpact 5, OutOfOfficeRules 5, ConfigureServices 26, ServiceBookingE2E 3, SelfRegistration 5, CareKiosk 2, MedicAlert 9, ConnectedServices 26 executed rows (20-provider Examples outline), ProviderFooter 6, ReportAdmin 14, SearchPatientMessage 1.

Live execution status: NOT RUN. The login-page footer group (PP-ACT-02) is additionally live-locator-certified read-only (docs/migration/batches/act02/live-certification.md); all logged-in portal surfaces remain convention-based pending an authenticated session (two-step verification boundary) and automation-owned fixtures. Per guidelines section 9, no scenario is marked execution-passed.

Scenario source data for every batch: the commander extracts the exact
checklist rows and embeds them in the batch assignment
(`docs/migration/batches/<batch>/assignment.json`).

## Integration ledger

| Commit | Content |
|---|---|
| bc8f6e7 | Login footer PP-ACT-02.01-.06 + guidelines/FRAMEWORK_ANALYSIS/checklist workbook |
| 60d45f2 | PP-PRA-01.02 (cherry-pick of worktree 25b83e8) |
| 89a3650 | PP-PRA-01.03 Delete Staff + slash-escape binding fix |
| deae132 | Wave A shared-glue integration (61 bindings, 5 page registrations) |
| ff9d7c4 / 6d9c464 / e5e7f8b / 66aa1ef / f3ad286 / cfbb2e5 / d8ea4c8 | Wave A module commits (Practice Directory rest, T&Cs, provider type, alternative providers, Configure Services, merchant accounts, payment report) |
| 032d402 | Login footer live certification evidence (act02 batch docs) |
| 784f068 | Wave B shared-glue integration (62 provider + 7 patient bindings) |
| 324ca64 / f62160d / 5921bcf / 305550c | Wave B module commits (SEHR, Notice Board, Configure Services .14-.26, Out of Office impact) |
| ecba3f5 | Testdata workbook append: 102 keys (Waves A+B), Fillo read verified |

