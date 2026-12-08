# msg07 — Migration report (PP-MSG-07.01–.05, Practice out-of-office hours rules)

## Source

- Workbook: `config/excel/MMH_Provider_Portal_Happy_Path_Checklist_V9_3_2_FINAL.xlsx`, sheet
  `Happy Path Checklist`, rows 293–297; embedded verbatim in
  `docs/migration/batches/msg07/assignment.json` (authoritative steps/expected results used as-is).
- IDs: PP-MSG-07.01 (Secure messages outside hours – allow), .02 (Secure messages outside hours –
  restrict), .03 (Schedule message for regular work hours), .04 (RRP while out of office – allow),
  .05 (RRP while out of office – restrict). Stage 12. Secure Messaging & Inbox; module
  "Out-of-office Rules"; channel Web; priority P2; baseline "Verified – Team"; preconditions
  "Admin provider; out-of-hours configured"; patient_link HP-MSG-01, HP-RRP-01.

## Baseline

- Repository `C:\Users\msaran\dev\testing_suite\Seleinum4`, branch AICode, HEAD `305550c`
  ("Author Provider Out of Office patient impact scenarios PP-MSG-04.01-.05" — the msg04 batch this
  report's overlap analysis builds on). No commits made (commander validates and commits). Deleted
  the stale `target/test-classes/java/` artifact (documented PLAN.md trap, it had reappeared)
  before the dry run. Pre-existing untracked `reports/`, `target/`, `opencode.jsonc` left untouched.

## Overlap analysis with committed msg04 (done before authoring)

The 07 rows are PRACTICE-LEVEL hours rules (Setup Modules → Out of Office Rules → Edit; expected
results keyed to acting "outside configured hours"), while the committed 04 rows are PROVIDER-LEVEL
Out of Office reply settings (Message Settings → Out of Office panel). The rule-setting halves are
therefore distinct in every case; only the patient halves were candidates for reuse:

| 07 case | Closest committed 04 case | Patient-half verdict |
|---|---|---|
| 07.01 (allow → "Patient can send") | 04.01 (allow → "Patient can send; OOO notice shown") | **Partial reuse.** 04.01's compose/send/sent chain matches "Patient can send" exactly; 04.01's extra OOO-notice assertion is NOT reused (04's notice comes from the provider's configured OOO reply text, which the 07 scenarios do not configure — asserting it would be an invented expected result). |
| 07.02 (restrict → "Patient blocked with notice") | 04.02 (restrict → warning popup with provider's OOO text, body read-only, send greyed) | **Provider-selection step reused** (committed `I select the out of office provider {string}`); the notice assertion is NOT reused — 04.02's binding data contract requires the notice to contain the provider's OOO reply text, while 07.02's notice is the practice out-of-hours restriction text (unknown, NOT_VERIFIED). One new minimal binding authored (notice + send-disabled, mirroring the committed block convention). |
| 07.03 (schedule → "Warning shown; delivered in work hours") | 04.03 (defer → "Patient informed message is delivered in work hours") | **Reuse with distinct data.** The committed `I should see the message will be delivered in regular work hours notice {string}` binding matches the warning semantics; a msg07 notice key is passed (independent certification; may collapse to `MSG04_OOO_WORK_HOURS_NOTICE` if the live strings are identical). Scheduling evidence: send + success popup + Sent items verify (the delivery itself happens later in work hours, outside any single run — documented limitation). |
| 07.04 (RRP allow → "RRP allowed") | 04.04 (RRP allow → "RRP allowed") | **EXACT behavior+data+expected match.** Committed chain reused in full: request (`I select the Medication details{string}`) → success popup + view history → collection status. |
| 07.05 (RRP restrict → "RRP blocked") | 04.05 (RRP restrict → "RRP blocked with notice") | **Reuse with distinct data.** Committed chain reused: `I request a Repeat Prescription with the Medication details {string}` (fill without the success-popup assertion) + `I should see the Repeat Prescription request is blocked with the out of office notice {string}`; a msg07 notice key is passed (may collapse to `MSG04_RRP_BLOCKED_NOTICE` if the live strings are identical). |

## Reuse map (all reused bindings verified byte-for-byte against their annotations)

- Provider + patient login chains (both portals): `As a user I am on MMH login Page` (patient
  `WebSteps.java:29`), `I enter {string} and {string} For Beta` (:692), `I click SignIn button`
  (:709), `I should see user successfully logs in to the MMH portal` (:42), `As a user Launch the
  {string}` (:2462), `I enter {string} and {string}` (:35), `I click login button` (:48).
- Patient compose: `As a Existing user I am on HomePage and navigate to Compose Message` (:2599),
  `I enter the {string} to compose an email` (:2660), `I Click Send Message Button` (:2708),
  `I should see message sent Successfully popup` (:2872), `I navigate to Patient Sent items and
  verify the Sent {string}` (:2676) — 07.01 and 07.03.
- Committed msg04 patient-impact bindings: `I select the out of office provider {string} on the
  Compose Message page` (:6300) — 07.02; `I should see the message will be delivered in regular
  work hours notice {string}` (:6315) — 07.03; `I request a Repeat Prescription with the Medication
  details {string}` (:6320) and `I should see the Repeat Prescription request is blocked with the
  out of office notice {string}` (:6325) — 07.05.
- Patient RRP success chain: `As a user I am on HomePage and navigate to Repeat Medication Page in
  Repeat Prescription` (:765), `I select the Medication details{string}` (:789 — NO space before
  the quoted parameter), `I should see the successful message and I navigate to view history of the
  Prescription` (:831), `I see the status for Patient to collect the Prescription{string}` (:1075 —
  NO space) — 07.04.
- Page-level reuse: `ProviderMessagesPage.navigateToProviderHomepage()` (:453) for the provider-home
  reset (same member the committed Messages Setting binding uses); the new rule-option selection and
  save delegate to the committed msg04 private `selectProviderOutOfOfficeOption()` and
  `saveProviderOutOfOfficeSettings()` (no duplicated selection/save logic); the proposed patient
  method reuses the committed msg04 `elmntOutOfOfficeNoticeText` locator and `btnSendMessage`.
- NOT reused, deliberately: the committed msg04.02 warning binding (data contract tied to the
  provider's OOO reply text), the msg04 OOO enable/message-entry steps (07 configures practice
  hours rules, not the provider OOO reply), and the msg04 OOO-notice-on-compose assertion (same
  reason).

## Scope

- Each case is a self-contained end-to-end scenario: provider login → provider home → Setup Modules
  → Out of Office Rules → EDIT → select the case's rule option (secure-messages rule for .01–.03,
  RRP rule for .04–.05) → Save (popup asserted) → patient login → patient-side journey with the
  case's expected result asserted (send succeeds / blocked with notice / warning + scheduled send /
  RRP request success chain / RRP request blocked with notice).
- Cases .02 stops at its expected result (row 294 does not state a send succeeds; no invented
  success assertions). .03's "delivered in work hours" is asserted through the warning plus the
  message being accepted (send success + Sent items); the actual work-hours delivery happens after
  the run window and is documented as an out-of-scope manual check.

## Output map (authored files — all batch-owned)

| Path | Change |
|---|---|
| `src/test/resources/Happy_Path_Provider_Web/Out_Of_Office_Rules.feature` | NEW feature file (`@WEB @OUT_OF_OFFICE_RULES`), 5 Scenario Templates tagged `@PP_MSG_07_01`–`@PP_MSG_07_05`, one per checklist case, each with a source-row comment (row, variant, steps, expected result). |
| `src/test/java/Happy_Path_Provider_Web/pages/ProviderMessagesPage.java` | APPENDED (existing members untouched, including the committed msg04 block): locators `elmntRulesDashboard`, `elmtRulesSetupModules`, `elmtOutOfOfficeRules`, `txtOutOfOfficeRulesHeader`, `elmtOutOfOfficeRulesEdit`; methods `navigateToOutOfOfficeRules()`, `clickOutOfOfficeRulesEdit()`, `selectSecureMessagesOutsideHoursRule()`, `selectRRPWhileOutOfOfficeRule()`, `saveOutOfOfficeRules()` under a `PP-MSG-07 (batch msg07)` banner. All use existing `BasePage` helpers (`waitForElement`, `waitForElementClickable`, `waitForElementDisappear`, `jsClick`, `jsScrollIntoView`, `verifyElement`, `takeScreenshot`), condition-based waits, and real boolean assertions (page header verified, edit panel verified via Save button, radio checked-state asserted by the delegated msg04 method, save popup displayed). |
| `src/test/java/Happy_Path_Provider_Web/cukes/OutOfOfficeRulesCukes.java` | NEW targeted runner (PracticeDirectoryCukes structure): features = `Out_Of_Office_Rules.feature`, `glue = {"Happy_Path_Provider_Web", "Happy_Path_Patient_Web_and_MR"}`, `tags = "@OUT_OF_OFFICE_RULES"`, plugins ExtentCucumberAdapter, `html:reports/WEB/out-of-office-rules.html`, `json:reports/WEB/out-of-office-rules.json`, `rerun:target/out-of-office-rules-failed.txt`. |
| `docs/migration/batches/msg07/integrations.md` | Proposed shared-file additions: 4 bindings for `ProviderWebSteps.java`, 1 binding for patient `WebSteps.java`, 1 proposed patient `MessagesPage` method (patient pages are shared files this batch must not edit), container/glue notes, byte-for-byte reuse list. |
| `docs/migration/batches/msg07/testdata-append.json` | Append-only proposal: 8 new keys (5 rule-option labels + 3 NOT_VERIFIED notice texts). |

## Data map (worksheet `Happy_Path_Provider_Web`; keys verified as committed with msg04; no credential values recorded)

Reused existing keys:
- `&EMAIL FOR DOCTOR&` / `&PASSWORD&` — provider login.
- `&URL&` / `&PATIENT_USER_LOGIN&` / `&PASSWORD FOR DOCTOR&` — patient login (same keys as the
  committed msg04 patient-login scenarios).
- `&COMPOSE_MESSAGE&` (8-field list `healthCentre;location;serviceName;role;to;subject;body;
  attachment` owned by the committed `I enter the {string} to compose an email` binding; fields 0–4
  also feed the committed provider-selection binding; `to` = Gp2White = the `&EMAIL FOR DOCTOR&`
  provider in UAT) — 07.01/.02/.03.
- `&DATA FOR PATIENT TO COLLECT TO PRESCRIPTION&` (duplicate key, effective row 73; 6-field list
  `location;doctor;instructions;urgency;medication;message`) and
  `&VERIFICATION DATA FOR PATIENT TO COLLECT PRESCRIPTION&` (row 42) — 07.04/.05.

Proposed new keys (append-only; `testdata-append.json`): `MSG07_SECURE_MESSAGE_RULE_ALLOW` /
`_RESTRICT` / `_SCHEDULE`, `MSG07_RRP_RULE_ALLOW` / `_RESTRICT` (option labels taken verbatim from
the approved checklist variants, same convention as msg04's option keys — if a live label differs,
the VALUE is corrected, not the locator), and `MSG07_SECURE_MESSAGE_BLOCKED_NOTICE`,
`MSG07_SCHEDULE_WORK_HOURS_NOTICE`, `MSG07_RRP_BLOCKED_NOTICE` (blank in all environments, status
`NOT_VERIFIED`: the exact practice-out-of-hours notice strings are unknown without a live session and
must not be fabricated; runtime is blocked until certified — see Blockers 1). msg04's
`MSG04_OOO_WORK_HOURS_NOTICE` / `MSG04_RRP_BLOCKED_NOTICE` were NOT reused for the 07 notices because
they certify provider-OOO strings, a different rule source; they may collapse onto shared values if
live certification shows identical strings.

## Preconditions / mutation scope (live boundary)

- Provider account: the admin provider behind `&EMAIL FOR DOCTOR&` — the scenarios MUTATE LIVE
  SHARED PRACTICE settings: Setup Modules → Out of Office Rules → Edit → rule option → Save. Each
  scenario sets exactly one rule option (secure-message rule in .01–.03, RRP rule in .04–.05) and
  leaves it set; there is no automated teardown (mirroring the committed msg04 design). Restoring
  the practice's prior rules after an authorized run is a manual/ops follow-up the commander must
  schedule.
- RUN-TIME PRECONDITION: source step 3 is "Patient: act outside configured hours" — the practice's
  out-of-office hours window must already be configured (precondition "out-of-hours configured"),
  and the run must be scheduled INSIDE that window (i.e., outside the practice's regular work
  hours). The automation cannot control the clock; a run inside regular work hours will not exercise
  the rules and must not be reported as a pass of these cases.
- Patient account: the shared automation patient behind `&PATIENT_USER_LOGIN&`; .01 and .03 each
  send one message (test data, sent-folder only), .04 submits one RRP request (Pay at Health Centre
  flow, pending request record) — normal automation-artifact writes for this account, same as the
  committed msg04 flows.
- .03's "delivered in work hours": the actual delivery occurs later, inside work hours, outside the
  run window; verifying it requires a follow-up manual check (or a second run in work hours) and is
  documented as out of automated scope.

## Locator evidence

- No live browser session was available to this batch; ALL new locators are convention-based,
  pending live certification, mirroring verified conventions:
  - Navigation: `//span[contains(text(),'Dashboard')]` + `//span[contains(text(),'Setup Modules')]`
    + `//span[contains(text(),'Out of Office Rules')]` + `//h1[contains(text(),'Out of Office
    Rules')]` — mirrors the verified AlternativeProviderPage Setup Modules chain (Dashboard click →
    Setup Modules click → submenu item click → h1 header verify).
  - EDIT link: `//a[text()='EDIT']` — the exact convention of AlternativeProviderPage
    `elmtEditButton`.
  - Rule-option radios and selected state, Save (`btnSave`), and the "Changes saved successfully"
    popup: DELEGATED to the committed msg04 members (`selectProviderOutOfOfficeOption` with
    `//mat-radio-button[contains(.,'<label>')]` + `aria-checked`/inner-input checked state;
    `saveProviderOutOfOfficeSettings` with the page's existing `btnSave` and popup locators) — same
    locator evidence and same pending risks as msg04 REPORT.md (mat-select-instead-of-radio,
    multiple Save spans).
  - Patient-side (proposal only): the out-of-hours block notice located by the committed msg04
    `elmntOutOfOfficeNoticeText` contains-text convention, and the send-disabled state read from the
    existing patient `btnSendMessage` — same conventions as the committed
    `verifyOutOfOfficeWarningAndSendDisabled`.
- Risks requiring live certification: (a) the Setup Modules submenu item's exact visible text
  ("Out of Office Rules") and whether it sits directly under Setup Modules as the source steps state
  or inside a submenu; (b) the Rules page may require a health-centre selection before EDIT (the
  source steps do not mention one; not modeled); (c) the rule controls may be a `mat-select` or
  dropdown rather than `mat-radio-button` (same risk msg04 recorded); (d) the exact notice strings
  (see Blockers 1); (e) where the 07.02 block manifests (assumed at provider selection on compose,
  mirroring the committed msg04.02 behavior) and whether the send-disabled check holds for the
  practice-level rule; (f) for 07.03, when the schedule warning appears (asserted after the full
  compose fill; if it only appears after Send, move the assertion).

## Validation (separate outcomes, truthful)

- Static review: feature syntax parses; all 21 REUSED bindings verified by grep at exact annotation
  texts (line numbers in integrations.md §5), including the no-space quoted-parameter variants
  (`I select the Medication details{string}`, `I see the status for Patient to collect the
  Prescription{string}`) and the has-space `I request a Repeat Prescription with the Medication
  details {string}`; all 5 proposed binding texts verified UNIQUE against every `src/test/java`
  step definition (grep "Out of Office Rules"/"out of hours secure message" matched nothing before
  this batch); Examples headers match step placeholders 1:1 in all 5 scenarios; no new binding text
  or feature step contains `/` (slash rule fact f119 not applicable); no hardcoded
  credentials/URLs; condition-based waits only (no new fixed sleeps); page methods return real
  booleans from element state (no catch-and-return-true).
- `mvn test-compile`: **PASSED** (BUILD SUCCESS, 110 source files) with the batch's page methods and
  runner compiled in. Stale `target/test-classes/java/` (the documented trap) was found present
  and deleted before the dry run.
- Binding dry run (`mvn test -Dapp=Happy_Path_Provider_Web -Drunner=OutOfOfficeRulesCukes
  -Dcucumber.execution.dry-run=true`, no `execution_type`): runner discovered; **5 scenarios
  selected (nonzero)**; 76 steps: 20 passed (the reused provider-login prefix that executes before
  the first new step in each scenario), 5 undefined (the first proposed binding of each scenario —
  the Setup Modules navigation step; the remaining proposed bindings behind it are reported among
  the 51 skipped), and every other step resolved to a committed binding — no
  ambiguous/undefined REUSED step. Expected failure (exit 1): the 4 provider-side + 1 patient-side
  bindings are commander-integration proposals (shared step files are not editable by this batch),
  so the undefined steps are precisely the proposed ones. NOT reported as success.
- Live execution: **not_run** — requires the user's approved environment/credentials (no local
  MCP/browser substitution per workspace rules), an authorized window for the live practice-rules
  mutation, AND execution inside the practice's configured out-of-hours window (see Preconditions).
  Serialize with other batches (fixed report paths `reports/WEB/out-of-office-rules.*`).
- Workbook: not edited, not opened for write; keys verified as committed with msg04 (credential
  values never printed).

## Result

`authored` + `compile_passed`; binding dry run = expected-undefined pending the integrations.md
§1/§2 snippets and the §3 patient-page method; live execution `not_run`. After the commander applies
the proposed bindings and appends the testdata rows, re-run the dry run — expected: 5 scenarios,
0 undefined; then an authorized targeted live run inside the out-of-hours window is the real gate
(and the three NOT_VERIFIED notice keys must be certified first or .02/.03/.05 remain blocked).

## Blockers / notes for the commander

1. `MSG07_SECURE_MESSAGE_BLOCKED_NOTICE`, `MSG07_SCHEDULE_WORK_HOURS_NOTICE` and
   `MSG07_RRP_BLOCKED_NOTICE` are blank/NOT_VERIFIED on purpose — the exact patient-portal notice
   strings under the practice-level rules must be captured live and filled before .02/.03/.05 can
   pass. (.01/.04 are data-complete.) If the live strings turn out identical to msg04's
   `MSG04_OOO_WORK_HOURS_NOTICE` / `MSG04_RRP_BLOCKED_NOTICE`, the keys may collapse onto shared
   values.
2. All new locators are convention-based (see Locator evidence risks a–f); certify live before
   trusting a green run, and fix locators (not assertions) if the DOM differs. The rule-option label
   VALUES may also need live correction (data fix, not locator fix).
3. Live boundary: every scenario leaves the practice's Out of Office Rules set to its case's option
   (no automated teardown, mirroring the committed msg04 design); schedule restoration of the
   practice's prior rule state. Also serialize with msg04's committed scenarios and any other batch
   that touches provider messaging settings.
4. Run-window boundary: the scenarios only exercise the rules when executed inside the configured
   out-of-hours window; a daytime run does not falsify the rules but also does not verify them —
   do not report such a run as a pass.
5. Pre-existing data caveats reused unchanged (not repaired, per guidelines): `DATA FOR PATIENT TO
   COLLECT TO PRESCRIPTION` is a duplicate key (effective row 73) whose UAT medication differs
   from the paired verification row 42; `SharedDriver.randomID` may be unassigned, so `_RANDOM` may
   resolve without a unique suffix; the patient compose binding passes list fields raw, so
   `_RANDOM` inside `&COMPOSE_MESSAGE&` is literal — identical on compose and Sent verification,
   so assertions remain consistent.
6. Batch msg04 (committed) and this batch both append to `ProviderMessagesPage.java`; this batch's
   block is delimited by a `PP-MSG-07 (batch msg07)` banner and only adds new members (it reuses the
   committed msg04 private method `selectProviderOutOfOfficeOption` and public
   `saveProviderOutOfOfficeSettings` by delegation), so no merge conflict with the committed block is
   possible.
