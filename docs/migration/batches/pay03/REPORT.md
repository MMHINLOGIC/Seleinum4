# pay03 batch report — Payment Report (PP-PAY-03.01, PP-PAY-03.02)

Authored 2026-12-03 by the pay03 batch subagent. Repository `Seleinum4`, branch `AICode`.

## Migration record (guidelines section 4)

| Field | Content |
| --- | --- |
| Source | `config/excel/MMH_Provider_Portal_Happy_Path_Checklist_V9_3_2_FINAL.xlsx`, sheet `Happy Path Checklist`, rows 245 (`PP-PAY-03.01` Search payments) and 246 (`PP-PAY-03.02` Export PDF and Excel); exact steps/expected embedded in `docs/migration/batches/pay03/assignment.json`. Parent `PP-PAY-03`, stage "11. Online Payments", module "Payment Report", baseline "Verified – Team", priority P2, integration Windcave, patient link HP-PAY-01. |
| Scope | Module "Payment Report": 03.01 = Reporting → Payment Report → health centre, location, status (Any/Approved/Declined), dates, text → Search → expected "Payment details grid shown"; 03.02 = Payment Report → Export to PDF; Export to Excel → expected "Files download with grid data". No other variants authored. |
| Baseline | Branch `AICode`, HEAD `89a3650` (matches the PLAN integration ledger). 13 pre-existing dirty/untracked entries from other in-flight batches were present; none touched. No commits made by this batch. |
| Reuse map | Background login reuses the existing binding `As a user Iam on Provider login and I enter {string} and {string} for Provider` (`ProviderWebSteps.java` line 138). Search of the whole suite found **no existing Payment Report coverage** in any feature, page or step package, so a new page was justified (genuinely separate page/responsibility). Page conventions mirror `OnlinePaymentSettingsPage` (mat-select via `@formcontrolname`, spinner waits, dropdown option via `//span[contains(text(),'...')]`) and `PracticeDirectoryPage` (menu → header verification, javadoc locator note). Export/download verification mirrors `MyHealthRecordsPage` (`Export to PDF`/`Export to Excel` spans + `//p[contains(text(),'File downloaded successfully')]` indicator). Runner mirrors `PracticeDirectoryCukes`. Data keys `EMAIL`, `PASSWORD`, `HEALTH_CENTRE`, `LOCATION` reused as-is. |
| Data map | Reused keys: `EMAIL` (Background), `PASSWORD` (Background), `HEALTH_CENTRE` (search filter), `LOCATION` (search filter). New keys (proposal-only append, see `testdata-append.json`): `PAYMENT_REPORT_SEARCH_STATUS` = "Any" (fixed UI option from row 245 steps), `PAYMENT_REPORT_FROM_DATE` (blank, NOT_VERIFIED), `PAYMENT_REPORT_TO_DATE` (blank, NOT_VERIFIED), `PAYMENT_REPORT_SEARCH_TEXT` (blank, NOT_VERIFIED). No semicolon payload: each filter is a separate scalar key per guidelines 6.2 rule 6. Blank date/text values are safely skipped by `PaymentReportPage.searchPayments` so the scenario still runs with only the certified filters. |
| Preconditions | Admin provider signed in (Background login); Windcave payments exist for the chosen health centre/location (row 245/246 precondition "Payments exist"). Data rows for dates/search text must be filled by the workbook writer in the target environment before live execution. |
| Mutation scope | Read-only reporting flows: menu navigation, search, export downloads. No provider settings, payment configuration or any application record is created, edited or deleted. No workbook edit; no shared-file edit; no git commit. |
| Locator evidence | **None from a live session** — no authenticated portal session was available to this batch, so every locator is convention-based (PLAN rule 5) and execution-pending: Reporting menu `//span[contains(text(),'Reporting')]`; submenu/header `//span[contains(text(),'Payment Report')]`, `//h1[contains(text(),'Payment Report')]` (PracticeDirectoryPage pattern); health centre select `//mat-select[@formcontrolname='healthCenter']` (exact mirror of OnlinePaymentSettingsPage); location/status selects `//mat-select[@formcontrolname='location'|'status']` (Angular Material convention); options `//span[contains(text(),"...")]` (double-quoted so values with apostrophes stay valid); dates/text `//input[@formcontrolname='fromDate'|'toDate'|'searchText']`; Search button `//span[contains(text(),'Search')]` (Save-span pattern); grid rows `//table//tbody//tr \| //mat-table//mat-row` (covers both table variants, asserted with `numberOfElementsToBeMoreThan(..., 0)`); exports `//span[contains(text(),'Export to PDF')]` / `'Export to Excel'` and indicator `//p[contains(text(),'File downloaded successfully')]` (MyHealthRecordsPage/ProdHomePage pattern). Each must be certified against the live DOM before a live run. |
| Output map | `PP-PAY-03.01` → `@PP_PAY_03_01` in `Payment_Report.feature` → bindings in `integrations.md` → `PaymentReportPage.navigateToPaymentReport/searchPayments/verifyPaymentDetailsGridDisplayed`. `PP-PAY-03.02` → `@PP_PAY_03_02` → bindings in `integrations.md` → `PaymentReportPage.navigateToPaymentReport/exportPaymentReportToPDF/exportPaymentReportToExcel/verifyPaymentDetailsGridDisplayed`. Runner `PaymentReportCukes` selects `@PAYMENT_REPORT` (both scenarios) over `Payment_Report.feature`. |
| Validation | **Authored**: yes (feature, page, runner, integrations, testdata proposal). **Compiled**: `mvn -DskipTests test-compile` BUILD SUCCESS on branch AICode @ 89a3650 + this batch's files (97 source files, 2026-12-03). **Binding dry run**: `not_run` — requires the commander to integrate the proposed container field and step bindings first (PLAN rule 3: validation by the commander after integration). **Live recording/execution**: `not_run` — no live session; locators pending certification and date/text data rows are NOT_VERIFIED. |
| Result | `authored` (compile_passed for this batch's own files). Not `execution_passed`; nothing live ran. |

## Precise expected-result handling

- **03.01** "Payment details grid shown" is asserted as: Search applied (health centre, location, status filters selected; blank date/text skipped) and the grid contains at least one result row while the Payment Report header is displayed. If no payments exist for the filters, the row-count wait fails — correct behavior, since the row-245 precondition states payments exist.
- **03.02** "Files download with grid data": the source expects PDF and Excel exports. The UI does not expose file-content evidence in a way certifiable without a live session, so each export action is asserted via the suite's established download-success indicator (`//p[contains(text(),'File downloaded successfully')]`, same pattern the patient portal exports use), and the final Then re-asserts the grid rows ("with grid data"). No file-content assertion is fabricated.

## Files authored (only these)

- `src/test/resources/Happy_Path_Provider_Web/Payment_Report.feature` (new)
- `src/test/java/Happy_Path_Provider_Web/pages/PaymentReportPage.java` (new)
- `src/test/java/Happy_Path_Provider_Web/cukes/PaymentReportCukes.java` (new)
- `docs/migration/batches/pay03/integrations.md` (new)
- `docs/migration/batches/pay03/testdata-append.json` (new)
- `docs/migration/batches/pay03/REPORT.md` (this file)

## Blockers / limitations

1. No live DOM session: all Payment Report locators are convention-based, execution-pending certification (documented above; feature header carries the same LOCATOR BOUNDARY note).
2. Date-range and free-text search values are environment data that the checklist does not specify: proposed as blank `NOT_VERIFIED` keys rather than fabricated; `searchPayments` degrades safely when they are blank.
3. The download-success indicator text on the **provider** Payment Report is unverified (mirrored from the patient-side export convention); if the provider portal uses a different message, only the one locator `txtFileDownloadedSuccessfully` needs recertification.
4. Binding dry run and live execution remain for the commander after shared-file integration; the proposed bindings contain no `/` characters, so the cucumber-expressions slash rule does not apply.
