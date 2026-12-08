# con01 Migration Record — Connected Services website visits (PP-CON-01.01–.02)

Authored 2026-12-03 by the con batch subagent (covering con01 and con02). No
git commits were made; the commander validates, integrates the shared-file
proposals and commits.

## Source

- Manual workbook: `config/excel/MMH_Provider_Portal_Happy_Path_Checklist_V9_3_2_FINAL.xlsx`,
  sheet `Happy Path Checklist`, rows 454–455 (PP-CON-01.01 Seek My Health →
  Go to website; PP-CON-01.02 Visit Website: All Connected Services Provider),
  parent PP-CON-01 "Open connected services", Stage "20. Connected Services &
  Seek My Health", Module "Connected Services", channel Web, priority P3,
  baseline "Verified – Team".
- Exact embedded scope: `docs/migration/batches/con01/assignment.json`
  (steps, preconditions and expected results transcribed verbatim into the
  feature; nothing invented).

## Scope

- 2 scenarios in `src/test/resources/Happy_Path_Provider_Web/Connected_Services.feature`
  (feature tags `@WEB @CONNECTED_SERVICES`; scenario tags `@PP_CON_01_01`,
  `@PP_CON_01_02`).
- **PP-CON-01.01** — one scenario: Connected Services → Seek My Health → Go
  to website; expected "Website opens" (asserted by the destination URL from
  `&PP_CON_SMH_URL&`).
- **PP-CON-01.02** — one Scenario Outline with **20 Examples rows**, one per
  "Visit Website" provider enumerated by the source row (Healthify,
  Healthpoint, My ACC, My Health Account, Women's Refuge, Waitemata
  Endoscopy, Plunket, Skin Institute, Access Community Health, Total Care
  Health Services, Bay Audiology, CareHQ, Dilworth Hearing, Health &
  Disability Advocacy Service, NZ Telepsych Network, Fertility Associates,
  Healthvision, Beyond Radiology, St John Medical Alarm, Allevia Radiology).
  Behavior is identical per row (Visit Website → "Navigates to the respective
  clicked websites"), which satisfies the outline condition of guidelines
  5.3; each row traces to one source list item and one expected-URL data key.
- **Source-vs-brief discrepancy (recorded, source followed):** the batch
  brief described PP-CON-01.02 as "a LIST of 10 providers", but the
  authoritative source row in `assignment.json` enumerates 20 items (the
  brief named exactly the first 10). Per "do not invent steps or expected
  results" and the guidelines' source-authority rule, all 20 source items
  are covered; no items were added beyond the source.
- Expected result mapping: every Visit Website action asserts the browser
  landed on the expected per-provider destination (`verifyExternalWebsiteDestination`
  → `verifyURLContains` on the data-key value), then closes the external
  window and refocuses the provider portal window.

## Baseline

- Repository: `C:\Users\msaran\dev\testing_suite\Seleinum4`, branch `AICode`,
  HEAD `d9444417fd1a9a866f69a93dbd571b708293a91a` (verified with
  `git rev-parse`). The working tree already contained tracked-file
  modifications and untracked files owned by other batches/commander
  integration (`ProviderPageContainer.java`, `ProviderWebSteps.java`,
  patient pages, other batches' cukes/reports); they were left untouched.
- All con01 outputs are **new untracked files**; no shared file was edited.

## Reuse map

| Step need | Resolution |
|---|---|
| Provider background login | Reused existing binding `As a user Iam on Provider login and I enter {string} and {string} for Provider` (`ProviderWebSteps`, line ~138). Feature text matches byte-for-byte, including the single spaces before the quoted parameters. |
| Provider home navigation | Reused `providerHomePage.navigateToProviderHomepage()` inside the new navigation binding, matching the Practice Directory / Practice Terms pattern. |
| Connected Services navigation, Go to website, Visit Website, destination assertion | No existing provider binding covers this area (suite-wide search of features + step packages found none). 4 new bindings proposed in `integrations.md`, all over the new `ConnectedServicesPage`. |
| Window handling | Reused `BasePage` helpers `waitForWindow`, `focusWindow`, `closeWindow`, `verifyURLContains`, `waitForElementDisappear`, `jsScrollIntoView`, `click`, `waitForElementClickable`, `notVerifyElement`; LoginPage's handle-tracking pattern (original-window recording + single-new-window detection + restore) mirrored in `ConnectedServicesPage`. |
| Patient-side Connected Services (`Sanity_Patient_Web` `N_Connected_Services.feature` + `ResourcesPage`) | **Different suite and journey** (patient portal Resources → Health Navigator/Everybody/Covid, glue `Sanity_Patient_Web`, not in provider runner glue; hardcoded URL assertions; window closed inside navigation). Not reusable as bindings; its window conventions (new window → focus → assert URL → close → refocus) were adopted. Recorded per the reuse-first instruction. |

## Data map

- Proposed append-only rows (see `testdata-append.json`; append after the
  last occupied column-A row, row 1129 at read time): `PP_CON_SMH_URL`
  (https://seekmyhealth.co.nz/ — derived from existing repository source:
  patient `HomePage` href anchor and `ProdHomePage` expected-URL assertion),
  `PP_CON_01_02_HEALTHIFY_URL` (https://healthify.nz/ — patient
  `ResourcesPage` href anchor), `PP_CON_01_02_MY_ACC_URL`
  (https://my.acc.co.nz/ — patient `HomePage.navigateMyAcc` destination),
  plus 17 per-provider URL keys left **blank** with status `NOT_VERIFIED`
  (no repository evidence exists for them; guidelines 6.2 rule 5 forbids
  fabricating URLs). All rows scalar; no semicolon payloads.
- Reused keys (no append): `URL` (row 2), `EMAIL` (row 3), `PASSWORD`
  (row 4).
- The Examples `Provider` column holds the literal connected-service display
  names from the source row (UI labels, not environment data) and is not
  passed through `TestDataUtil`; only the expected destination URLs are
  `&KEY&` values.
- Verified against the workbook with python+openpyxl (read-only, key names
  only; no credential values recorded). None of the proposed keys exist yet,
  so unresolved rows fail loudly instead of silently passing until the
  commander appends and fills them.

## Preconditions

- Admin/connected provider account (`&EMAIL&`/`&PASSWORD&`, Background login
  binding) on the target environment (`&URL&`).
- The provider portal exposes the Connected Services page with the Seek My
  Health card ("Go to website") and the 20 provider cards ("Visit Website")
  named by the source row.

## Mutation scope

- Read-only navigation only: provider portal menus and external website
  links. No practice configuration, records or settings are created or
  changed; no external site beyond the source-specified navigation is
  interacted with. No cleanup is required or asserted (none specified by the
  source rows).

## Locator evidence

- **No live browser session/recording was available to this batch.** No
  recording session ID exists; no locator is live-certified.
- Locators are **convention-based**, mirroring verified sibling patterns:
  - `//span[contains(text(),'Connected Services')]` left-menu/menu span and
    `//h1[contains(text(),'Connected Services')]` page header — the
    `//span[contains(text(),'<name>')]` menu + `//h1` header convention used
    across `ProviderHomePage`, `PracticeDirectoryPage`, `NoticeBoardPage`.
  - `(//span[contains(text(),'<provider>')]/following::span[normalize-space()='<action>'])[1]`
    for the per-provider "Visit Website" / Seek My Health "Go to website"
    action — name-scoped (no bare first-match), with `normalize-space()` for
    label stability and `xpathLiteral()` quote-safe literals for names such
    as "Women's Refuge".
  - External destination opens in a new window — evidenced convention of the
    patient-side connected-services pages and the login footer
    (`LoginPage.openFooterLink`); enforced with a single-new-window wait.
- Convention guesses that MUST be live-certified before an authorized run:
  the exact Connected Services menu/header labels, the card action labels
  ("Go to website" / "Visit Website" — taken verbatim from the source row),
  and the per-provider destination URLs in the data rows. Status:
  **convention-based, execution-pending.**

## Output map

| Source case | Scenario/tag | Owning page methods (`ConnectedServicesPage`) |
|---|---|---|
| PP-CON-01.01 | `@PP_CON_01_01` | `navigateToConnectedServices`, `openConnectedServiceWebsite("Seek My Health", "Go to website")`, `verifyExternalWebsiteDestination` (+ `restoreProviderWindowAfterExternalVisit`, `xpathLiteral`) |
| PP-CON-01.02 (20 rows) | `@PP_CON_01_02` | `navigateToConnectedServices`, `openConnectedServiceWebsite(provider, "Visit Website")`, `verifyExternalWebsiteDestination` |

New files (this batch, shared with con02): `Connected_Services.feature` (the
con01 scenarios), `pages/ConnectedServicesPage.java`,
`cukes/ConnectedServicesCukes.java` (features/glue/tags/plugins as
assigned), `docs/migration/batches/con01/integrations.md`,
`docs/migration/batches/con01/testdata-append.json`, this report.
Shared files touched: **none** (container field + 4 bindings proposed in
`integrations.md`; slash rule checked — no new binding text contains `/`, so
no `\/` escaping was needed).

## Validation

| Check | Result |
|---|---|
| Authored | done — 2 scenarios (one 20-row outline), 1 page, 1 runner, 4 proposed bindings |
| Static review (feature syntax, binding parameter counts, tag/runner match, glue coverage, no duplicate expressions, slash rule, byte-for-byte reuse texts) | done by inspection; runner tags `@CONNECTED_SERVICES` on glue `Happy_Path_Provider_Web` select exactly this feature's 7 scenarios (con01's 2 + con02's 5, 22 executed examples total for the outline case count: 2 + 20); proposed binding texts verified absent from `ProviderWebSteps` and the patient/sanity step packages |
| Compile | **passed** — `mvn --batch-mode --no-transfer-progress -DskipTests test-compile` on branch AICode HEAD d9444417 → BUILD SUCCESS (123 source files, including the new `ConnectedServicesPage` and `ConnectedServicesCukes`; only pre-existing deprecation/unchecked warnings). The batch's disjoint files compile standalone; they do not reference the proposed shared snippets. |
| Binding dry run | **not_run** — blocked by design: the 4 proposed bindings must first be integrated into `ProviderWebSteps.java` and the container field registered by the commander (PLAN.md rule 3); expected nonzero selection: 21 scenario executions (1 + 20) for con01, 26 for the whole runner (21 + con02's 5) |
| Live manual recording | **not_run** — no live browser session available to this batch |
| Java execution | **not_run** — requires authorized run + workbook append (and URL fills) first |

## Result

`compile_passed` (for this batch's disjoint files) — pending commander
integration of the con01 bindings + container registration, workbook append
of 21 keys, then the targeted binding dry run. Not `bindings_passed`: the
proposed shared-file snippets are not yet integrated.

## Blockers and limitations

1. **17 of the 20 provider destination URLs are unknown** (blank data rows,
   status `NOT_VERIFIED`): the repository contains no evidence for the
   Healthpoint/…/Allevia Radiology destinations, and guidelines 6.2 rule 5
   forbids fabricating them. Those Examples rows stay data-blocked until the
   commander live-certifies the destinations; they will fail loudly, not
   silently pass.
2. **Convention-based locators** (see Locator evidence): every locator is
   pending live certification; failures in an authorized run should be
   treated as locator findings, not business-behavior results.
3. **Data keys not yet in the workbook**: `PP_CON_SMH_URL` and the
   `PP_CON_01_02_*` keys resolve only after the commander appends them from
   `testdata-append.json`.
4. **Brief/source discrepancy** on the provider count (10 vs 20) is
   recorded in Scope; the source row was followed. If the commander intended
   a 10-provider scope, the 10 extra Examples rows can be trimmed without any
   other change.
5. `ProviderPageContainer.java` and `ProviderWebSteps.java` were already
   modified in the working tree by other batches at authoring time; the
   integration anchors in `integrations.md` (field after `practiceDirectoryPage`,
   init after `noticeBoardPage`, bindings appended at class end) were taken
   from the current working-tree state and may shift during integration.
