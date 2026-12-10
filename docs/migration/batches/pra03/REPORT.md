# pra03 — Manage Providers, provider type (Doctor / Nurse) — migration record

Batch: `pra03` · Cases: PP-PRA-03.01 (row 74, Doctor), PP-PRA-03.02 (row 75, Nurse)
· Authored: 2026-12-03.

## Source

| Field | Value |
| --- | --- |
| Manual source | `config/excel/MMH_Provider_Portal_Happy_Path_Checklist_V9_3_2_FINAL.xlsx`, sheet `Happy Path Checklist`, rows 74-75 (embedded verbatim in `docs/migration/batches/pra03/assignment.json`) |
| Module / stage | Manage Providers / 6. Practice Setup |
| Scenario | Set provider type (Doctor / Nurse); patient-portal RRP integration (`HP-RRP-01`); priority P2; baseline "Verified – Team" |
| Expected results | 03.01: "provider type updated successfully" toast + doctor offered in patient RRP; 03.02: same toast + nurse **not** offered in patient RRP |
| Preconditions | Admin provider (suite fixture: `EMAIL FOR DOCTOR` admin login) |

## Baseline

| Field | Value |
| --- | --- |
| Local checkout | `C:\Users\msaran\dev\testing_suite\Seleinum4`, branch `AICode`, HEAD `89a3650098551c67e8b02efd2fe9791dab6f60a2` |
| Dirty state at start | untracked files only (other batches' artifacts: `docs/`, several features/pages, `target/`, reports) |
| Note | `ProviderWebSteps.java`, `ProviderPageContainer.java`, `PracticeDirectoryPage.java`, `AlternativeProviderPage.java` and other shared files were concurrently modified by OTHER parallel batch sessions during my authoring window; this batch did not touch them. My diffs are append-only on the two owned files listed below. |
| No live session | No authenticated Selenium/MCP browser session was available; all new locators are convention-based (see Locator evidence). |

## Scope and reuse map (per checklist case)

### PP-PRA-03.02 — Provider type: Nurse — **COVERED BY EXISTING SCENARIOS, NOTHING AUTHORED**

The manual row maps exactly (behavior, data contract and expected result) onto the
existing scenario pair in `Manage_Providers.feature`:

| Manual step / expected | Existing coverage |
| --- | --- |
| 1. Setup Practice → Manage Providers → health centre, location → search staff | `Scenario Template:S1-Manage Providers` (provider side, file lines 40-49) via bindings `As a Provider I am on HomePage and navigate to My Manage Providers page` (`ProviderWebSteps:1986`) and `I should see doctor details in Manage Providers grid based on the select provider name {string}` (`ProviderWebSteps:1993`, HC=field 0, location=field 1, search text=field 2 of `MANAGE_PROVIDERS_DETAILS`) |
| 2. Edit → select Nurse → Update | Same scenario via `I click the Edit Icon Edit Provider Type and verify Updated Successfully message {string}` (`ProviderWebSteps:2007`); `ManageProvidersPage.clickProviderTypeValue()` clicks the verified Nurse label locator `//label[contains(text(),'Nurse')]` |
| Expected: "Provider type updated successfully" | `ManageProvidersPage.clickUpdateButton()` asserts the verified popup locator `//p[contains(text(),'provider type updated successfully')]`; `VerifyManageProvidersUpdateData` re-verifies the grid row (type field of `EDIT_MANAGE_PROVIDERS_DETAILS`) |
| 3. Patient: open Repeat Prescription | `Scenario Template:S1-Manage Providers` (patient side, file lines 63-71) via patient binding `As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription` (`WebSteps:765`) |
| Expected: nurse not offered in RRP | `I select the Patient to collect Script Medication details{string} Verify patient should not able to view the Nurse {string}` (`WebSteps:5391`) → `RepeatPrescription.verifyEnabledDoctorName()` asserts `ENABLED_PROVIDER_DATA` (Gp4 White) is **not** displayed in the RRP doctor dropdown |

Data contract verified against the workbook (openpyxl, `Happy_Path_Provider_Web`
worksheet): `MANAGE_PROVIDERS_DETAILS` row 196 = HC;Loc;Name;Code;Type
(UAT `Automation1_HC1;Automation1_Loc3;Gp4 White;GP4;Nurse`),
`EDIT_MANAGE_PROVIDERS_DETAILS` row 197 (same 5 fields), `ENABLED_PROVIDER_DATA`
row 198 = `Gp4 White`, `DATA FOR PATIENT TO COLLECT TO PRESCRIPTION NURSE` row 199
(field 0 = patient RRP location `Automation1_Loc3`). The edited staff member and
the RRP-checked staff member are the same fixture — the manual case's semantics
are fully asserted by the pair.

**Only proposed change for this case:** add the tag `@PP_PRA_03_02` to the two
existing scenario tag lines (integrations.md §4). No scenario duplication.

Caveats recorded, not blockers: the pair is order-dependent like the rest of the
suite (login scenarios precede them), and the provider-side scenario locates the
grid row by the staff member's **current** type (`Nurse`, `MANAGE_PROVIDERS_DETAILS`
field 5) — see Sequencing note below.

### PP-PRA-03.01 — Provider type: Doctor — **NOT COVERED → AUTHORED**

Gaps found after the reuse analysis:

1. Provider-type selection is hardcoded to the Nurse label
   (`ManageProvidersPage.elmntProviderType`), so no Doctor variant exists.
2. No positive "doctor offered in RRP" check exists anywhere: the only related
   binding (`WebSteps:5391`) asserts absence, and no patient binding verifies a
   doctor IS displayed without also performing full medication selection side
   effects.

## Authored output (this batch)

| File | Change |
| --- | --- |
| `src/test/resources/Happy_Path_Provider_Web/Manage_Providers.feature` | Append-only (+25 lines, verified `@@ -71,0 +72,25 @@`): one new scenario `PP-PRA-03.01 - Set provider type Doctor and verify the doctor is offered in patient Repeat Prescription`, tags `@WEB @PROVIDER_HAPPY_PATH @MANAGE_PROVIDERS @MANAGE_PROVIDERS_03 @PP_PRA_03_01`. Existing scenarios untouched. |
| `src/test/java/Happy_Path_Provider_Web/pages/ManageProvidersPage.java` | Append-only (+85 lines): 3 new locator strings + 3 new methods `openProviderTypeEditorForStaff(String,String)`, `selectProviderType(String)`, `verifyProviderTypeInGrid(String,String,String)`. Existing methods untouched (verified `@@ -170,0 +171,85 @@`). |
| `src/test/java/Happy_Path_Provider_Web/cukes/ManageProviders03Cukes.java` | New targeted runner: `features=Manage_Providers.feature`, `glue={"Happy_Path_Provider_Web","Happy_Path_Patient_Web_and_MR"}`, `tags="@MANAGE_PROVIDERS_03"`, plugin outputs `reports/WEB/manage-providers-03.*`. |
| `docs/migration/batches/pra03/integrations.md` | Proposed shared-file additions (see below). |
| `docs/migration/batches/pra03/testdata-append.json` | Proposed workbook append rows. |
| `docs/migration/batches/pra03/REPORT.md` | This record. |

The new scenario is self-contained (provider admin login → Manage Providers →
search staff by name+code → open editor → select Doctor → Update → success toast →
grid shows Doctor → launch patient portal → patient login → RRP → doctor offered),
so it does not depend on scenario execution order for authentication.

## Step → binding map (new scenario)

| # | Step (feature text) | Binding status |
| --- | --- | --- |
| 1-4 | Provider login steps (`As a user I am on MMH login Page` / `I enter … For Beta` / `I click SignIn button` / `I should see user successfully logs in…`) | existing, patient `WebSteps:29/692/709/42` |
| 5 | `As a Provider I am on HomePage and navigate to My Manage Providers page` | existing, `ProviderWebSteps:1986` |
| 6 | `I search the staff {string} in Manage Providers grid and open the Edit provider type editor` | **proposed** (integrations.md §1) |
| 7 | `I select the provider type {string} and click Update to verify provider type updated successfully` | **proposed** (integrations.md §1); reuses existing page method `clickUpdateButton()` (asserts the success toast) |
| 8 | `the Manage Providers grid must show the staff {string} with provider type {string}` | **proposed** (integrations.md §1) |
| 9-12 | Patient portal launch/login (`As a user Launch the {string}` / `I enter {string} and {string}` / `I click login button` / success) | existing, patient `WebSteps:2462/35/48/42` |
| 13 | `As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription` | existing, patient `WebSteps:765` |
| 14 | `I select the Patient to collect Script Medication details{string} Verify patient should able to view the Doctor {string}` | **proposed** (integrations.md §2 + §3: patient binding + `RepeatPrescription.verifyDoctorNameDisplayedInRrp`, positive mirror of verified `verifyEnabledDoctorName`) |

No slash characters occur in any new binding text, so the `\/` slash rule does
not apply to this batch.

## Data map

| Key | Worksheet row | Kind | Fields / value (UAT) |
| --- | --- | --- | --- |
| `MANAGE_PROVIDERS_PP_PRA_03_01_STAFF_DETAILS` | new (proposed append) | list | `Automation1_HC1;Automation1_Loc3;Gp4 White;GP4` — 0=health centre, 1=location, 2=staff name (search text + row match), 3=staff code. Copied from existing `MANAGE_PROVIDERS_DETAILS` row 196 fields 0-3 (same automation-owned fixture). PROD/PREPROD left blank: those environments' rows reference different staff entities without a code field (NOT_VERIFIED). |
| `MANAGE_PROVIDERS_PP_PRA_03_01_PROVIDER_TYPE` | new (proposed append) | scalar | `Doctor` (all env columns; UI label, environment-independent; convention-based, NOT_VERIFIED live). |
| `MANAGE_PROVIDERS_DETAILS` / `EDIT_MANAGE_PROVIDERS_DETAILS` | 196 / 197 | existing | reused by the PP-PRA-03.02-mapped provider scenario. |
| `ENABLED_PROVIDER_DATA` | 198 | existing | reused unchanged: staff name (Gp4 White) asserted present in the RRP doctor dropdown by the new step (asserted absent by the existing nurse step). |
| `DATA FOR PATIENT TO COLLECT TO PRESCRIPTION NURSE` | 199 | existing | reused unchanged: only field 0 (patient RRP location `Automation1_Loc3`) is consumed. |
| `EMAIL FOR DOCTOR`, `PASSWORD`, `PATIENT_USER_LOGIN`, `PASSWORD FOR DOCTOR`, `URL` | existing | existing | login/portal keys referenced in feature steps only; no credential values inspected or recorded. |

Workbook read with python + openpyxl (read-only). No workbook writes, no
`updateData` calls. No credentials printed.

## Preconditions / mutation scope

- Role: admin provider (`EMAIL FOR DOCTOR`), patient fixture for the RRP check
  (`PATIENT_USER_LOGIN`).
- Authorized application write for this case: updating the provider type of the
  automation-owned staff fixture `Gp4 White` / `GP4` between Doctor and Nurse (the
  checklist case itself). No other writes; no cleanup beyond leaving the fixture
  in a known type state.

## Sequencing note (shared staff fixture, important for the commander)

Both variants act on the same fixture. The new PP-PRA-03.01 scenario opens the
editor **without** assuming the current provider type (row located by name+code
only), but it leaves the staff as `Doctor`, which breaks the existing
PP-PRA-03.02 pair's precondition (grid row located with current type `Nurse`).
In a single session run the existing PP-PRA-03.02 pair **before** PP-PRA-03.01,
or run them in separate sessions.

## Locator evidence

No live session/recording was available in this batch (recorded as `not_run`).
All new locators are convention-based, mirroring verified locators in the same
module:

| Locator | Mirrors |
| --- | --- |
| `//label[contains(text(),'<type>')]` (provider-type option) | verified `//label[contains(text(),'Nurse')]` in `ManageProvidersPage` (used by the existing Nurse flow) |
| `//td[name]//following::td[code]//following::td//following::td//following::td//i` (row edit icon, type-independent) | verified grid structure `strMyAppointmentContentLocator` with the type-filtered cell replaced by a plain `following::td` |
| `//td[name]//following::td[code]//following::td//following::td[type]` (grid type verification) | same verified structure, minus the trailing edit-icon part |
| `drpdownDoctor` (`//mat-select[@formcontrolname='SelectedDoctor']`) + `selectDoctor` option XPath (patient RRP dropdown) | verified locators reused as-is by the proposed patient method |

Pending live certification before any live execution claim.

## Validation (performed by this batch)

| Check | Result |
| --- | --- |
| `mvn -DskipTests test-compile` | **compile_passed** — BUILD SUCCESS, 102 source files (includes the 3 new page methods and the new runner). |
| Targeted dry run `-Dapp=Happy_Path_Provider_Web -Drunner=ManageProviders03Cukes -Dcucumber.execution.dry-run=true` | **bindings_passed for existing bindings; 4 steps pending integration.** Selects exactly **1 scenario / 14 steps** (nonzero as required). 10 steps resolve uniquely to existing bindings (patient login×4, provider navigation, provider login portal launch/patient login×4, RRP navigation) — 5 executed as passed before the first undefined step, 8 skipped after it; the **4 undefined steps are precisely the ones whose bindings are proposed in integrations.md** (steps 6, 7, 8, 14 above). Per PLAN.md §2, full step resolution is a commander gate after shared-file integration. |
| Known trap hit | `target/test-classes/java/` reappeared (class copy of this batch's runner under a `java/` package path) causing "Prohibited package name: java.*"; deleted per PLAN.md, after which the dry run behaved as designed. It may reappear via other runs (an unrelated `java/New_Happy_Path/pages/SimpleMode.class` reappeared during later runs); the delete-if-reappears rule in PLAN.md applies. |
| Live browser recording | `not_run` — no authorized session available. |
| Live Java execution | `not_run` — requires commander integration of proposed bindings + authorized environment. |

## Output map

| Testcase | Scenario/tag | Files |
| --- | --- | --- |
| PP-PRA-03.01 | `PP-PRA-03.01 - Set provider type Doctor and verify the doctor is offered in patient Repeat Prescription` (`@PP_PRA_03_01`, runner selector `@MANAGE_PROVIDERS_03`) | `Manage_Providers.feature` (append), `ManageProvidersPage.java` (append), `ManageProviders03Cukes.java` (new), proposed bindings in `integrations.md` §1-§3 |
| PP-PRA-03.02 | existing pair, tag addition `@PP_PRA_03_02` proposed | `integrations.md` §4 (no scenario duplication) |

## Result

`authored` + `compile_passed`; existing-binding dry-run resolution verified with
the exact 4 proposed-binding steps pending — integration and the full
every-step dry run belong to the commander, then `bindings_passed`. Live
recording/execution remain blocked pending an authorized session (locators
convention-based).

Blockers/limitations (precise):
1. 4 steps unresolved until integrations.md §1-§3 snippets are added to
   `ProviderWebSteps.java`, patient `WebSteps.java` and `RepeatPrescription.java`.
2. `MANAGE_PROVIDERS_PP_PRA_03_01_STAFF_DETAILS` has no PROD/PREPROD value
   (existing rows for those environments reference different staff entities) —
   execution for those environments stays blocked.
3. Provider-type label `Doctor` and all new locators are convention-based, not
   live-certified.
4. Shared-fixture ordering constraint with the PP-PRA-03.02 pair (see
   Sequencing note).
