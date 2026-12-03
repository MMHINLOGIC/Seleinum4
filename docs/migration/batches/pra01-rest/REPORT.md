# pra01-rest batch report — Setup Practice Directory (PP-PRA-01.01, .04–.10)

Migration record per `guidelines.md` section 4. Authored 2026-12-03.

## Source

- Manual workbook: `config/excel/MMH_Provider_Portal_Happy_Path_Checklist_V9_3_2_FINAL.xlsx`,
  sheet `Happy Path Checklist` (values not re-read this session; the commander
  embedded the exact approved rows in
  `docs/migration/batches/pra01-rest/assignment.json`, which is the authoritative
  source used here).
- Rows/IDs: row 60 `PP-PRA-01.01` (Edit existing staff), rows 63–69
  `PP-PRA-01.04` (Edit location info), `PP-PRA-01.05` (Opening hours),
  `PP-PRA-01.06` (Services), `PP-PRA-01.07` (Facilities), `PP-PRA-01.08`
  (Fees – online fee structure), `PP-PRA-01.09` (Documents), `PP-PRA-01.10`
  (Patient view of directory). All P2, Web, precondition "Admin provider signed
  in", expected results and integration points as embedded in `assignment.json`.
- Prior integrated coverage for the same parent: PP-PRA-01.02 (commit 60d45f2)
  and PP-PRA-01.03 (commit 89a3650).

## Baseline

- Repository: `Seleinum4`, branch `AICode`, HEAD `89a3650` at authoring start.
- Working tree: untracked `docs/`, `opencode.jsonc`, `reports/`, `target/`
  (pre-existing; preserved, not committed — batch makes no git commits).
- Files authored/modified by this batch (all inside the repo; nothing else touched):
  - `src/test/resources/Happy_Path_Provider_Web/Practice_Directory_01.feature`
  - `src/test/resources/Happy_Path_Provider_Web/Practice_Directory_04.feature`
  - `src/test/resources/Happy_Path_Provider_Web/Practice_Directory_05.feature`
  - `src/test/resources/Happy_Path_Provider_Web/Practice_Directory_06.feature`
  - `src/test/resources/Happy_Path_Provider_Web/Practice_Directory_07.feature`
  - `src/test/resources/Happy_Path_Provider_Web/Practice_Directory_08.feature`
  - `src/test/resources/Happy_Path_Provider_Web/Practice_Directory_09.feature`
  - `src/test/resources/Happy_Path_Provider_Web/Practice_Directory_10.feature`
  - `src/test/java/Happy_Path_Provider_Web/pages/PracticeDirectoryPage.java` (append-only: 27 new methods + new locators; all pre-existing methods and fields intact)
  - `src/test/java/Happy_Path_Provider_Web/cukes/PracticeDirectoryAllCukes.java` (new consolidated runner)
  - `docs/migration/batches/pra01-rest/{integrations.md,testdata-append.json,REPORT.md}`
- NOT edited (proposal-only, see `integrations.md`): `ProviderWebSteps.java`,
  `ProviderPageContainer.java`, `ProviderHomePage.java`,
  `config/testdata/testdata.xlsx`, `guidelines.md`, `PLAN.md`, and every other
  feature/page/runner.

## Scope

One feature file per checklist case, each with `@WEB @PRACTICE_DIRECTORY`
feature tags, source metadata comments, the standard provider-login Background
(`As a user Iam on Provider login and I enter "&EMAIL&" and "&PASSWORD&" for
Provider`) and a per-case scenario tag `@PP_PRA_01_XX`. Plain `Scenario` (no
`Scenario Outline`): each case has distinct behavior and expected result, so no
Examples variants apply. No invented steps or expected results; every scenario
maps 1:1 to its source row.

## Reuse map

Reused bindings (unchanged, already in `ProviderWebSteps.java`):

| Binding | Used by |
| --- | --- |
| `As a user Iam on Provider login and I enter {string} and {string} for Provider` | Background of all 8 features |
| `As a Provider I am on HomePage and navigate to Practice Directory Add\\/Edit Staff` (slash-escaped upstream) | 01 |
| `I click the Edit action for the automation-owned staff {string}` | 01 |
| `As a Provider I am on HomePage and navigate to My Practice Directory page` | 04, 05, 06, 07, 08, 09 |
| `As a user Iam on Patient login page and I enter {string} and {string} for Patient` | 10 |

Reused page members (`PracticeDirectoryPage`): `navigateToPracticeDirectory()`,
`clickEditForStaff()` (exact-match ownership guard), `elmntSpinner`,
`elmntFirstName`/`elmntLastName`/`elmntEmail`, `elmntSaveButton`,
`strExactStaffRow`; `BasePage` helpers `waitForElement`, `waitForElementFewSeconds`,
`waitForElementDisappear`, `jsClick`, `jsScrollIntoView`, `enterValue`,
`verifyElement`, `strImageDirectory`. Proposed patient-side reuse:
`Sanity_Patient_Web.pages.MyHealthCentresPage` (`clickConnectToHealthCentre()`,
`clickConnectAHealthCentre()`, `searchHealthCentre()`) for PP-PRA-01.10 via a
new `ProviderPageContainer.myHealthCentresPage` field (see `integrations.md`);
behavior matches the manual "Connect to Health Centre → search practice" step
of the same patient portal.

Proposed new bindings: 28 (see `integrations.md` for full bodies). None of the
new annotation texts contains a literal `/` (verified; no `\\/` escaping
needed). The only slash-bearing step used in the batch's features is the
pre-existing escaped `Add/Edit Staff` binding.

## Data map

Proposed append-only rows (21 keys, schema and status per row) are in
`testdata-append.json`. Reused existing keys (worksheet
`Happy_Path_Provider_Web`): `EMAIL`, `PASSWORD`, `PATIENT_USER_LOGIN`,
`HEALTH_CENTRE` (practice name for the .10 patient search). `LOCATION` was
considered for reuse but no authored step needs a location name input in this
batch. `MMHtest.jpg` (repo file `config/Images/MMHtest.jpg`) is proposed for
the two photo keys and the document upload key.

Observation (not fixed by this batch): the `PRACTICE_DIRECTORY_ADD_STAFF_*`
and `PP_PRA_01_03_DELETE_STAFF` keys referenced by the already-integrated
`Practice_Directory_02/03.feature` are absent from the current workbook
(156 key names enumerated via openpyxl; key names only, no values read into
any report). They are presumably pending the commander's append; the new
`PP_PRA_01_01_EDIT_STAFF` value must be coordinated with them.

## Preconditions

- Admin provider account (`&EMAIL&`/`&PASSWORD&`) for the Background login.
- PP-PRA-01.01 mutates only the automation-owned staff created by PP-PRA-01.02
  (exact-match row guard; fails before saving on missing/ambiguous target).
- PP-PRA-01.10 needs a patient account (`&PATIENT_USER_LOGIN&`) and the
  practice (`&HEALTH_CENTRE`) reachable in the patient portal.
- No scenario depends silently on another scenario of this batch; each is
  independently executable after the Background login and data append.

## Mutation scope

- Authorized writes: none performed. All directory mutations (edit staff,
  location info, hours, service add, facilities, fees, document upload) are
  authored only; execution is pending an approved live run against the
  automation-owned fixture.
- Excluded: no provider/patient record creation or deletion beyond the
  already-integrated .02/.03 flows, no workbook writes, no git commits, no
  credentials or URLs hardcoded in any artifact.

## Locator evidence

- None: no live browser session was available during authoring (per PLAN.md
  rule 5 fallback). All new locators are convention-based, mirroring the
  Angular Material patterns already verified on this page and siblings:
  `//span[contains(text(),'...')]` for tabs/action buttons,
  `//input[@formcontrolname='...']` and `//textarea[@formcontrolname='...']`
  for form fields, `//mat-checkbox[.//span[contains(text(),'...')]]` for
  facility selection, `//input[@type='file']` for uploads,
  `//td[contains(normalize-space(),'...')]` for grid rows, and the
  `//mat-progress-spinner[@role='progressbar']` spinner wait. No absolute or
  positional XPath was introduced; the only index-bearing locator,
  `(//span[contains(text(),'Overview')])[1]`, follows the same convention as
  `MyHealthCentresPage.elmntOverview`.
- Status: **convention-based, pending live DOM certification.** Every new
  locator must be certified with a unique live match before any live run.

## Output map

| Case | Feature / tag | Steps → page methods (`PracticeDirectoryPage`) |
| --- | --- | --- |
| PP-PRA-01.01 | `Practice_Directory_01.feature` / `@PP_PRA_01_01` | navigate (existing) → `clickEditForStaff` (existing) → `updateStaffDetailsAndPhoto`, `clickEditStaffUpdate` → `verifyUpdatedStaffInList` |
| PP-PRA-01.04 | `Practice_Directory_04.feature` / `@PP_PRA_01_04` | navigate (existing) → `editLocationInfo` → `clickLocationInfoSave` → `verifyUpdatedLocationInfo` |
| PP-PRA-01.05 | `Practice_Directory_05.feature` / `@PP_PRA_01_05` | navigate (existing) → `editOpeningHours` → `clickOpeningHoursSave` → `verifyOpeningHoursSaved` |
| PP-PRA-01.06 | `Practice_Directory_06.feature` / `@PP_PRA_01_06` | navigate (existing) → `openServicesTabAndAddService` → `enterServiceDetails` → `clickServiceSave` → `verifyServiceListed` |
| PP-PRA-01.07 | `Practice_Directory_07.feature` / `@PP_PRA_01_07` | navigate (existing) → `selectFacilities` → `clickFacilitySave` → `verifyFacilitiesSaved` |
| PP-PRA-01.08 | `Practice_Directory_08.feature` / `@PP_PRA_01_08` | navigate (existing) → `addFeeStructure` → `addOnlineFeeStructure` → `clickFeesSave` → `verifyFeeStructureSaved` |
| PP-PRA-01.09 | `Practice_Directory_09.feature` / `@PP_PRA_01_09` | navigate (existing) → `openDocumentsTabAndAddDocument` → `enterDocumentDetails` → `clickDocumentSave` → `verifyDocumentListed` |
| PP-PRA-01.10 | `Practice_Directory_10.feature` / `@PP_PRA_01_10` | patient login (existing binding) → `MyHealthCentresPage` connect/search (proposed reuse) → `openPracticeOverviewInPatientView` → `verifyPatientDirectoryDetails` → `verifyPracticeFeesOnBookAppointment` |

Runner: `PracticeDirectoryAllCukes` lists all ten
`Practice_Directory_*.feature` files (01–10), glue
`{"Happy_Path_Provider_Web", "Happy_Path_Patient_Web_and_MR"}`, tag
`@PRACTICE_DIRECTORY`, plugins `html:reports/WEB/practice-directory-all.html`,
`json:reports/WEB/practice-directory-all.json`,
`rerun:target/practice-directory-all-failed.txt` (structure copied from
`PracticeDirectoryCukes`).

## Validation performed

| Check | Result |
| --- | --- |
| Authored (8 features, 27 page methods, 1 runner, 28 proposed bindings) | done |
| `mvn --batch-mode --no-transfer-progress -DskipTests test-compile` on the local checkout | **BUILD SUCCESS** (99 source files compiled, including the appended `PracticeDirectoryPage` and the new runner) |
| Static review | no duplicate binding texts vs existing `ProviderWebSteps`/`WebSteps` glue (searched); no `/` in new annotation texts; no new fixed sleeps in batch-authored code (`waitForSeconds` used only inside pre-existing helpers); page methods return real booleans with input guards, no catch-and-return-true; data referenced only as quoted `"&KEY&"` |
| Binding dry run | **not_run** — the 28 bindings are proposals for the shared `ProviderWebSteps.java`; the dry run can only select a nonzero scenario count after the commander integrates `integrations.md` |
| Live recording / Java execution | **not_run** — no live browser session; execution pending approved scope, data append, and locator certification |

## Result

`authored` + `compile_passed` (page and runner) for the whole batch;
`bindings_passed` and `execution_passed` are pending commander integration and
an approved live run, respectively.

## Blockers and limitations (precise)

1. **PP-PRA-01.10 — public search / Easy Booking fee leg: BLOCKED.** The
   source step asks to also check fees "on public search / Easy Booking". No
   existing page, binding or certified locator exists for the public-search
   surface in this repository, and no live DOM discovery was available. The
   scenario asserts the patient-portal directory view and the Book Appointment
   fees (which cover the source expected result: updated practice name, staff,
   hours, services, facilities, fees, documents in the patient view). The
   public-search leg must be added after live DOM certification.
2. **PP-PRA-01.08 — fee matrix dimensions: PROVISIONAL.** The manual matrix
   (weekday/weekend, business/after-hours, funding types ACC, CSC, HUHC,
   ACC+CSC) cannot be mapped to concrete form controls without live DOM
   access. The authored binding uses a documented provisional 6-field schema
   (In clinic/Video/Phone × registered/casual); extending the schema after
   certification is a bounded data-key + `enterFeeFields` change.
3. **Test data: NOT_VERIFIED values.** 18 of the 21 proposed keys are blank
   because no live environment access was available to observe real values.
   Execution is blocked for any environment until they are filled from an
   authorized recording.
4. **Automation-owned staff fixture dependency (PP-PRA-01.01).** The edit
   requires the staff record created by PP-PRA-01.02, whose workbook keys are
   themselves not yet in the workbook (see Data map observation). `PP_PRA_01_01_EDIT_STAFF`
   must be coordinated with that pending append.
5. **Workbook write conflict guard.** Per guidelines 6.2, the workbook append
   (single writer) must re-inspect `testdata.xlsx` at write time; an Excel lock
   (`~$testdata.xlsx`) was previously observed in this workspace.

## Cleanup status

No application records were created, changed or deleted by this batch
(authoring only). Nothing to clean up. No git commands that change history
were run.
