# pra02 Migration Record — Online Practice T&Cs (PP-PRA-02.01–.04)

Authored 2026-12-03 by the pra02 batch subagent. No git commits were made; the
commander validates, integrates the shared-file proposals and commits.

## Source

- Manual workbook: `config/excel/MMH_Provider_Portal_Happy_Path_Checklist_V9_3_2_FINAL.xlsx`,
  sheet `Happy Path Checklist`, rows 70–73 (PP-PRA-02.01 Save as Final,
  PP-PRA-02.02 Save as Draft, PP-PRA-02.03 Mark as final and publish,
  PP-PRA-02.04 View Audit), parent PP-PRA-02, Stage "6. Practice Setup",
  Module "Online Practice T&Cs".
- Exact embedded scope: `docs/migration/batches/pra02/assignment.json` (steps,
  expected results and preconditions transcribed verbatim into the feature).

## Scope

- 4 scenarios, one per source row, in
  `src/test/resources/Happy_Path_Provider_Web/Online_Practice_Terms.feature`
  (feature tags `@WEB @ONLINE_PRACTICE_TERMS`, scenario tags
  `@PP_PRA_02_01`–`@PP_PRA_02_04`). No Scenario Outline: the variants have
  different expected results (Last Updated changed / draft-only / published to
  patients / audit grid), so an outline would be invalid.
- Expected results mapped: .01 Last Updated date/time updated (before/after
  capture in `PracticeTermsPage.selectHealthCentreAndEdit` vs
  `verifyLastUpdatedChanged`); .02 saved as draft only, not published
  (`verifyTermsSavedAsDraft` — draft-saved confirmation plus Draft status
  chip); .03 published terms shown to patients (publish flow plus patient-side
  My Health Centre terms assertion); .04 audit grid and terms version shown
  (`verifyAuditGridAndVersion` — header, non-empty mat-table rows and version
  element).

## Baseline

- Repository: `C:\Users\msaran\dev\testing_suite\Seleinum4`, branch `AICode`,
  HEAD `89a3650098551c67e8b02efd2fe9791dab6f60a2` (verified with
  `git rev-parse`). Working tree had no modified tracked files; pre-existing
  untracked paths (`docs/`, `reports/`, `target/`, `opencode.jsonc`) were
  left untouched. All pra02 outputs are new files.

## Reuse map

| Step need | Resolution |
|---|---|
| Provider background login | Reused existing binding `As a user Iam on Provider login and I enter {string} and {string} for Provider` (`ProviderWebSteps`, line ~138). No new binding. |
| Patient portal login (PP-PRA-02.03 step 2) | Reused existing binding `As a user I am on Patient Portal login Page and I enter {string} and {string} For Beta I should see user successfully logs in to the MMH portal` (`Happy_Path_Patient_Web_and_MR.stepDefinitions.WebSteps`, line ~4288), reachable via runner glue. No new binding. |
| Provider home navigation | Reused `providerHomePage.navigateToProviderHomepage()` inside the new navigation binding, matching the Practice Directory pattern. |
| Module steps | No existing binding covers the provider Online Practice T&Cs admin area. Suite-wide search for `terms`/`Terms`/`publish` found only patient booking T&C-acceptance steps, login footer link checks and `cucumber.properties` flags — different behavior and assertions, so 12 new bindings are proposed in `integrations.md`. |

## Data map

- Proposed append-only rows (see `testdata-append.json`):
  `PRACTICE_TERMS_HEALTH_CENTRE` (UAT/PROD/PREPROD copied from the existing
  `HEALTH_CENTRE` key row 210, first element of its semicolon list, same
  automation practice entity per environment),
  `PRACTICE_TERMS_FINAL_TEXT`, `PRACTICE_TERMS_DRAFT_TEXT`,
  `PRACTICE_TERMS_PUBLISH_TEXT` (authored non-secret editor texts, status
  `NOT_VERIFIED`). All scalar; no semicolon payloads.
- Reused keys (no append): `EMAIL`, `PASSWORD`, `PATIENT_USER_LOGIN`.
- Verified against the workbook with python+openpyxl (read-only, key names
  only; no credential values recorded in any artifact). The four proposed keys
  do **not** yet exist in the workbook, so the feature steps resolve only
  after the commander performs the append; until then any live run of this
  feature is data-blocked (by design).

## Preconditions

- Admin provider account (`&EMAIL&`/`&PASSWORD&`, Background login binding).
- The automation practice health centre (`&PRACTICE_TERMS_HEALTH_CENTRE&`)
  exists in the target environment with the Online Practice T&Cs module.
- PP-PRA-02.03 additionally uses the existing automation patient account
  (`&PATIENT_USER_LOGIN&`/`&PASSWORD&`) that is connected to that practice's
  health centre.

## Mutation scope

- PP-PRA-02.01/.02 write terms text (Save as Final / Save as Draft) for the
  automation practice health centre only; the editor text is automation-owned
  authored content, no pre-existing production text is edited.
- **LIVE BOUNDARY (PP-PRA-02.03):** the publish flow (`Mark as Final → Next →
  Publish (default) → Save → OK → Continue`) is a live mutation that makes the
  practice terms visible to patients of that health centre. It is authored
  normally per the assignment but is **not executed during authoring**; it may
  only run against the automation practice in an authorized execution, never
  against a real practice. The publish step additionally guards that the
  default Publish option is actually selected before confirming.
- No cleanup/rollback operation is in scope (terms revert is not part of the
  source rows); the follow-up edit inputs are designed to be idempotent.

## Locator evidence

- **No live browser session/recording was available to this batch.** No
  recording session ID exists; no locator is live-certified.
- Locators are **convention-based**, mirroring verified sibling patterns:
  `Setup Practice` navigation span and `mat-progress-spinner` waits
  (`ManageProvidersPage`, `PracticeDirectoryPage`),
  `//mat-select[@formcontrolname='healthCenter']` (used by seven provider
  settings pages), exact-text span buttons (`normalize-space()` to avoid
  `contains()` collisions such as `Mark as Final` vs `Save as Final`, and to
  keep `Draft` status checks from matching the `Save as Draft` button),
  `mat-radio-button` default publish option with `mat-radio-checked` class
  verification, `mat-table//mat-row` audit grid, and the patient-side
  `My Health Centres` span/header conventions from the patient pages.
- Specific convention guesses that MUST be live-certified before an authorized
  run: the `Online Practice T&Cs` menu/header label, the
  `textarea[@formcontrolname='terms']` editor, the `Last Updated` sibling-span
  value, the draft-saved message/`mat-chip` Draft status, the publish wizard
  button sequence (Next/Save/OK/Continue) and the patient My Health Centre
  terms container. Status: **convention-based, execution-pending.**

## Output map

| Source case | Scenario/tag | Owning page methods |
|---|---|---|
| PP-PRA-02.01 | `@PP_PRA_02_01` | `navigateToPracticeTerms`, `selectHealthCentreAndEdit`, `changeTermsTextAndSaveAsFinal`, `verifyLastUpdatedChanged` |
| PP-PRA-02.02 | `@PP_PRA_02_02` | `navigateToPracticeTerms`, `selectHealthCentreAndEdit`, `changeTermsTextAndSaveAsDraft`, `verifyTermsSavedAsDraft` |
| PP-PRA-02.03 | `@PP_PRA_02_03` | `navigateToPracticeTerms`, `selectHealthCentreAndEdit`, `changeTermsTextAndSaveAsFinal` (reused), `clickMarkAsFinalAndNext`, `publishDefaultSaveAndContinue`, `verifyPatientMyHealthCentreTerms` + reused patient login binding |
| PP-PRA-02.04 | `@PP_PRA_02_04` | `navigateToPracticeTerms`, `clickViewAuditAndSelectHealthCentre`, `clickMoreInfoForAuditRecord`, `verifyAuditGridAndVersion` |

New files (this batch only): `Online_Practice_Terms.feature`,
`pages/PracticeTermsPage.java`, `cukes/PracticeTermsCukes.java`,
`docs/migration/batches/pra02/integrations.md`,
`docs/migration/batches/pra02/testdata-append.json`, this report.
Shared files touched: **none** (container/steps proposals are in
`integrations.md`; slash rule: no new binding text contains `/`, so no
`\/` escaping was needed — verified).

## Validation

| Check | Result |
|---|---|
| Authored | done — 4 scenarios, 1 page, 1 runner, 12 proposed bindings |
| Static review (feature syntax, binding parameter counts, tag/runner match, glue coverage, no duplicate expressions) | done by inspection; runner tags `@ONLINE_PRACTICE_TERMS` select exactly the 4 scenarios; glue includes both provider and patient packages |
| Compile | **passed** — `mvn --batch-mode --no-transfer-progress -DskipTests test-compile` on branch AICode HEAD 89a3650 → BUILD SUCCESS (102 source files, includes the new `PracticeTermsPage` and `PracticeTermsCukes`; only pre-existing deprecation/unchecked warnings). The batch's disjoint files compile standalone; they do not reference the proposed shared snippets. |
| Binding dry run | **not_run** — blocked by design: the 12 proposed bindings must first be integrated into `ProviderWebSteps.java` and the container field registered by the commander (PLAN.md rule 3); expected nonzero scenario count 4 |
| Live manual recording | **not_run** — no live browser session available to this batch |
| Java execution | **not_run** — requires authorized run + workbook append first |

## Result

`compile_passed` (for this batch's disjoint files) — pending commander
integration of the 12 bindings + container registration, workbook append of
4 keys, then the targeted binding dry run. Not `bindings_passed`: the
proposed shared-file snippets are not yet integrated.

## Blockers and limitations

1. **Activate Account sub-check (PP-PRA-02.03 step 2) is blocked.** The
   source step says "Patient: check Activate Account and My Health Centre".
   The My Health Centre half is authored (`verifyPatientMyHealthCentreTerms`).
   The Activate Account half needs a not-yet-activated patient account and an
   activation journey (OTP/verification), which is outside this batch's
   approved scope and fixtures; no binding was invented for it. Exact blocker:
   no pre-activation patient fixture exists in the workbook keys visible to
   this batch.
2. **Convention-based locators** (see Locator evidence): every locator is
   pending live certification; failures in an authorized run should be treated
   as locator findings, not business-behavior results.
3. **Data keys not yet in the workbook**: `PRACTICE_TERMS_*` keys resolve only
   after the commander appends them from `testdata-append.json`.
4. The exact publish-wizard UI semantics ("Mark as Final" state after
   "Save as Final") could not be observed without a live session; the authored
   sequence follows the source row literally and must be confirmed in
   recording before a live run.
