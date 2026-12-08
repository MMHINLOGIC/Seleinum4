# msg04 — Migration report (PP-MSG-04.01–.05, Provider Out of Office – patient impact)

## Source

- Workbook: `config/excel/MMH_Provider_Portal_Happy_Path_Checklist_V9_3_2_FINAL.xlsx`, sheet
  `Happy Path Checklist`, rows 272–276; embedded verbatim in
  `docs/migration/batches/msg04/assignment.json` (authoritative steps/expected results used as-is).
- IDs: PP-MSG-04.01 (Allow patient to send message), .02 (Do not allow patient to send message),
  .03 (Do not allow; deliver in regular work hours), .04 (Allow patient to request RRP),
  .05 (Do not allow patient to request RRP). Stage 12. Secure Messaging & Inbox; module
  "Provider Out of Office – patient impact"; channel Web; priority P2; baseline "Verified – Team";
  patient_link HP-MSG-01, HP-RRP-01.

## Baseline

- Repository `C:\Users\msaran\dev\testing_suite\Seleinum4`, branch AICode, HEAD `032d402`, working
  tree clean of tracked changes at authoring start. No commits made (commander validates and
  commits). Deleted the stale `target/test-classes/java/` artifact (documented PLAN.md trap)
  before compiling.

## Reuse-first analysis (done before authoring)

| Checklist case | Existing coverage found | Mapping verdict |
|---|---|---|
| Provider login (all cases) | `As a user I am on MMH login Page` (patient `WebSteps.java:29`), `I enter {string} and {string} For Beta` (:692), `I click SignIn button` (:709), `I should see user successfully logs in to the MMH portal` (:42) — the bindings used by every existing provider feature's provider-login scenario. | EXACT reuse. |
| Provider Settings navigation (all cases) | `As a user I am on Doctor portal HomePage and navigate to Messages Setting` (`ProviderWebSteps.java:913` → `providerMessagesPage.navigateToProviderHomepage()` + `navigateToDoctorMessageSetting()`). | EXACT reuse. |
| Provider OOO panel expand (all cases) | `ProviderMessagesPage.selectProviderOutOfOfficeSetting()` — expands the Out of Office panel and verifies the checkbox is visible (called by existing binding `I Should Verify the Provider Out Of Office Reply {string}`, ProviderWebSteps.java:927). | EXACT reuse (called by the first new binding). |
| Provider OOO enable / option select / message enter / save | Nothing existing on the provider side. Patient-side bindings `I click the Out of Office Settings and Enable Out Of Office Reply option` (patient `WebSteps.java:2487`), `I select the Out of office {string} and {string} and Enter the{string}` (:2493), `I click the Save Button` (:2564) operate the PATIENT portal's own message settings via `demoPageContainer.messagesPage` — wrong page context, NOT reused. Commented legacy S9/S10 in `Provider_Messages.feature` (same semantics as PP-MSG-04.01/.02) were never implemented (no bindings exist for "Verify out of office text", and their expected result asserted success for BOTH allow and block variants — contradicting row 273's expected result, so even their wording was not a match). | AUTHORED: 5 new provider-side bindings (integrations.md §1) over 6 new `ProviderMessagesPage` methods. |
| Patient login (all cases) | `As a user Launch the {string}` (`:2462`), `I enter {string} and {string}` (:35), `I click login button` (:48), portal-verified (:42) — same chain as existing `Provider_Messages.feature` patient-login scenarios. | EXACT reuse. |
| Patient compose (04.01) | `As a Existing user I am on HomePage and navigate to Compose Message` (:2599), `I enter the {string} to compose an email` (:2660), `I Click Send Message Button` (:2708), `I should see message sent Successfully popup` (:2872), `I navigate to Patient Sent items and verify the Sent {string}` (:2676) — the commented legacy S9 chain mapped to PP-MSG-04.01's patient half. | EXACT reuse. The OOO-notice assertion itself (expected "OOO notice shown") never existed → 1 new binding (integrations.md §2/P1). |
| Patient compose blocked (04.02) | The existing compose binding fills the WHOLE form; row 273 expects the warning popup "as soon as the provider is selected", so the full-compose binding is unusable here. Patient `MessagesPage.veriflyExceptedPopup()` (:4399) asserts a DIFFERENT popup ("This Health Centre is not configured to get message replies") — not a match. | AUTHORED: composite provider-selection binding (P2) + warning/send-greyed-out/body-read-only assertion (P3) + reply-view warning assertion (P4). |
| Patient work-hours notice (04.03) | No existing binding/notice assertion anywhere. | AUTHORED: P2 (provider selection) + notice assertion (P5). |
| Patient RRP allowed (04.04) | Commented legacy S11 (same semantics) chain, all bindings ACTIVE today: `As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription` (:765), `I select the Medication details{string}` (:789 — asserts the "Your request has been sent successfully" popup), `I should see the successful message and I navigate to view history of the Prescription` (:831), `I see the status for Patient to collect the Prescription{string}` (:1075). | EXACT reuse (chain asserts request success + view-history status → "RRP allowed" genuinely asserted, not just the provider toggle). |
| Patient RRP blocked (04.05) | The existing `I select the Medication details{string}` chain REQUIRES the success popup, which must not appear when blocked → unusable for the blocked variant. | AUTHORED: request-without-success-assert binding (P6) + blocked-notice assertion (P7). |

## Scope

- Each case is a self-contained end-to-end scenario: provider login → Message Settings → enable
  Out of Office reply → select the variant's patient-message/RRR option → enter the OOO reply text
  → Save (popup asserted) → patient login → patient-side journey with the case's expected result
  asserted (notice shown / send+reply blocked with warning, body read-only, send greyed out /
  work-hours notice / RRP request success chain / RRP request blocked with notice).
- The OOO reply text entry step (reusing `&PROVIDER_OUT OF MESSAGE&`) mirrors the legacy verified
  S7 flow and is what makes the patient-side notice assertions assert real content (the notice is
  expected to include the provider's configured OOO text). Checklist steps themselves do not spell
  this sub-step; it is part of "Out of Office enabled" semantics, not an invented expected result.
- Cases .02/.03 stop at their expected result (row 273/274 do not state whether a send succeeds);
  no invented success assertions.

## Output map (authored files — all batch-owned)

| Path | Change |
|---|---|
| `src/test/resources/Happy_Path_Provider_Web/Out_Of_Office_Patient_Impact.feature` | NEW feature file (`@WEB @OUT_OF_OFFICE_PATIENT_IMPACT`), 5 Scenario Templates tagged `@PP_MSG_04_01`–`@PP_MSG_04_05`, one per checklist case, each with a source-row comment. A new file was preferred over appending to `Provider_Messages.feature` (the provider-mutation + patient-journey interleaving would sit awkwardly after the legacy automatic-reply scenarios). No existing scenario touched. |
| `src/test/java/Happy_Path_Provider_Web/pages/ProviderMessagesPage.java` | APPENDED (existing members untouched): locators `chkboxOutOfOfficeReplyInput`, `txtOutOfOfficeMessageBody`, `txtOutOfOfficeSavedPopup`, `elmntOutOfOfficeOptionRadio`, `txtOutOfOfficeSavedPopup1`; private helper `isProviderOutOfOfficeReplyEnabled()`; methods `enableProviderOutOfOfficeReply()`, `selectProviderOutOfOfficePatientMessageOption()`, `selectProviderOutOfOfficeRRPOption()`, `private selectProviderOutOfOfficeOption()`, `enterProviderOutOfOfficeMessage()`, `saveProviderOutOfOfficeSettings()`. All use existing `BasePage` helpers (`waitForElement`, `waitForElementClickable`, `waitForElementDisappear`, `waitForElementToAppear`, `jsClick`, `jsScrollIntoView`, `verifyElement`, `takeScreenshot`), condition-based waits, and real boolean assertions (toggle state, radio checked state, typed-text read-back, save popup display). |
| `src/test/java/Happy_Path_Provider_Web/cukes/OutOfOfficePatientImpactCukes.java` | NEW targeted runner (PracticeDirectoryCukes structure): features = `Out_Of_Office_Patient_Impact.feature`, `glue = {"Happy_Path_Provider_Web", "Happy_Path_Patient_Web_and_MR"}`, `tags = "@OUT_OF_OFFICE_PATIENT_IMPACT"`, plugins ExtentCucumberAdapter, `html:reports/WEB/out-of-office-patient-impact.html`, `json:reports/WEB/out-of-office-patient-impact.json`, `rerun:target/out-of-office-patient-impact-failed.txt`. |
| `docs/migration/batches/msg04/integrations.md` | Proposed shared-file additions: 5 bindings for `ProviderWebSteps.java`, 7 bindings for patient `WebSteps.java`, 5 proposed patient `MessagesPage` methods + 2 proposed `RepeatPrescription` methods (patient pages are shared files this batch must not edit), container/glue notes, testdata pointer. |
| `docs/migration/batches/msg04/testdata-append.json` | Append-only proposal: 7 new keys (5 option labels + 2 NOT_VERIFIED notice texts). |

## Data map (worksheet `Happy_Path_Provider_Web`; verified read-only with openpyxl; no credential values recorded)

Reused existing keys:
- `&EMAIL FOR DOCTOR&` (row 201) / `&PASSWORD&` (row 4) — provider login.
- `&PROVIDER_OUT OF MESSAGE&` (row 68, single scalar) — OOO reply text entered by the provider AND
  the expected text the patient-side notice/warning must contain (.01/.02; also entered in .03–.05
  for consistency of the OOO configuration).
- `&URL&` (row 2) / `&PATIENT_USER_LOGIN&` (row 7) / `&PASSWORD FOR DOCTOR&` (row 202) — patient login.
- `&COMPOSE_MESSAGE&` (row 70; 8-field list `healthCentre;location;serviceName;role;to;subject;body;attachment`
  owned by the existing `I enter the {string} to compose an email` binding; fields 0–4 reused by the
  proposed provider-selection binding; `to` = Gp2White = the `&EMAIL FOR DOCTOR&` provider in UAT).
- `&DATA FOR PATIENT TO COLLECT TO PRESCRIPTION&` (duplicate key; effective row 73; 6-field list
  `location;doctor;instructions;urgency;medication;message` owned by the existing
  `I select the Medication details{string}` binding; doctor = Gp2White).
- `&VERIFICATION DATA FOR PATIENT TO COLLECT PRESCRIPTION&` (row 42; owned by the existing
  `I see the status for Patient to collect the Prescription{string}` binding).

Proposed new keys (append-only; `testdata-append.json`):
`MSG04_OOO_MESSAGE_OPTION_ALLOW/BLOCK/DEFER`, `MSG04_OOO_RRP_OPTION_ALLOW/BLOCK` (option labels
taken verbatim from the approved checklist variants — radio-label text, same across environments),
`MSG04_OOO_WORK_HOURS_NOTICE` and `MSG04_RRP_BLOCKED_NOTICE` (blank in all environments, status
`NOT_VERIFIED`: exact patient-portal notice strings are unknown without a live session and must not
be fabricated; runtime is blocked until certified — see Blockers 1).

## Preconditions / mutation scope (live boundary)

- Provider account: the admin/provider behind `&EMAIL FOR DOCTOR&` — the scenarios MUTATE LIVE
  shared settings: Message Settings → Out of Office enable + reply text + patient-message/RRP
  option + Save. This is a live settings mutation on the shared provider account: every scenario
  re-enables OOO (never disables it), and the last-run scenario leaves the OOO reply enabled with
  its option set. There is no automated teardown (matching the legacy S7 design, which also leaves
  OOO enabled); restoring the provider's prior OOO state after an authorized run is a manual/ops
  follow-up the commander must schedule.
- Patient account: the shared automation patient behind `&PATIENT_USER_LOGIN&`; .01 sends one
  message (test data, sent-folder only), .04 submits one RRP request (Pay at Health Centre flow —
  creates a pending repeat-prescription request record). These are normal automation-artifact
  writes for this account, same as the legacy S3/S11 flows.
- .02's reply sub-path requires the patient inbox to contain at least one older message from the
  OOO provider (existing provider → patient message flows create these; precondition documented).

## Locator evidence

- No live browser session was available to this batch; ALL new locators are convention-based,
  pending live certification, mirroring verified conventions:
  - OOO enable checkbox: existing `chkboxOutOfOfficeReply` label ("Enable Out Of Office Reply",
    already used by `selectProviderOutOfOfficeSetting`); new `input[@type='checkbox']`
    preceding-sibling locator and the label's `aria-checked` attribute (same indicator the patient
    `enableOutOfOfficeChkBox` reads, MessagesPage.java:1587).
  - OOO reply text editor: existing `frameOutOfOffice` = `(//iframe)[1]` + ProseMirror
    `//div[contains(@class,'ProseMirror')]` — identical conventions to the patient
    `enterMessageForOutOfOffice` (frame + `txtBoxMessages` ProseMirror) and this page's own
    `verifyEnteredProviderOutOfOfficeMessage`.
  - Option radios: `//mat-radio-button[contains(.,'<label>')]` — mirrors verified
    PracticeTermsPage (`//mat-radio-button[contains(.,'Publish')]`); selected state read from the
    radio host `aria-checked` or its inner `input[@type='radio']`. Case-sensitive `contains`
    distinguishes the option labels: "Allow patient to send message" (capital A) is NOT a substring
    of "Do not allow patient to send message" (lowercase a); same for the RRP pair.
  - Save popup: `//p[contains(text(),'Changes saved successfully')]` — the exact popup convention
    used by AlternativeProviderPage, AppointmentSettingPage, MerchantAccountSetupPage,
    OnlinePaymentSettingsPage, VideoConsultationsSettingPage.
  - Patient-side (proposals only): notice/warning/block-notice elements located by a contains-text
    XPath on the configured OOO/notice text (`(//*[contains(normalize-space(.),'<text>')])[1]`) —
    the text-contains convention used across the existing pages, made unique by the provider's own
    OOO message text; send-disabled read from the existing patient `btnSendMessage`
    (`(//span[text()=' Send message'])[1]`) enabled/aria-disabled/ancestor-button state; body
    read-only from the existing patient `txtBoxMessageBody` (`//div[@class='ProseMirror']`)
    `contenteditable`/`readonly` state.
- Risks requiring live certification: (a) the provider-portal OOO panel's option controls may be a
  `mat-select`/other widget instead of `mat-radio-button`; (b) `frameOutOfOffice` "(//iframe)[1]"
  assumes the OOO editor is the first iframe while its panel is expanded (existing legacy
  assumption); (c) `btnSave` "//span[contains(text(),'Save')]" may match multiple Save spans on
  the settings page; (d) the exact patient-side notice strings (see Blockers 1); (e) where the
  RRP block manifests (assumed at request submit, after the form fill).

## Validation (separate outcomes, truthful)

- Static review: feature syntax parses; all 17 REUSED bindings verified by grep at exact annotation
  texts (line numbers in integrations.md §5); all 12 proposed binding texts verified UNIQUE against
  every `src/test/java` step definition (no duplicate/overlapping Cucumber expression); none of the
  new binding texts or feature steps contains `/` (slash rule fact f119 not applicable); Examples
  headers match step placeholders 1:1; no hardcoded credentials/URLs; condition-based waits only
  (no new fixed sleeps); page methods return real booleans from element state (no catch-and-return-true).
- `mvn test-compile`: **PASSED** (BUILD SUCCESS, 107 source files) with the batch's page methods
  and runner compiled in.
- Binding dry run (`mvn test -Dapp=Happy_Path_Provider_Web -Drunner=OutOfOfficePatientImpactCukes
  -Dcucumber.execution.dry-run=true`, no `execution_type`): runner discovered; **5 scenarios
  selected (nonzero)**; 85 steps: 25 passed (every reused step that executes before the first new
  step in each scenario — the full login + settings-navigation prefix), 5 undefined (the first new
  step of each scenario), 55 skipped. Expected failure (exit 1): ALL 12 new bindings are
  commander-integration proposals (shared step files are not editable by this batch), so the
  undefined steps are precisely the proposed ones. NOT reported as success.
- Live execution: **not_run** — requires the user's approved environment/credentials (no local
  MCP/browser substitution per workspace rules) and an authorized window for the live provider
  settings mutation (see live boundary). Serialize with other batches (fixed report paths).
- Workbook: not edited, not opened for write; keys verified read-only with openpyxl (credential
  values never printed).

## Result

`authored` + `compile_passed`; binding dry run = expected-undefined pending the integrations.md
§1/§2 snippets and the §3 patient-page methods; live execution `not_run`. After the commander
applies the proposed bindings and appends the testdata rows, re-run the dry run — expected: 5
scenarios, 0 undefined; then an authorized targeted live run is the real gate.

## Blockers / notes for the commander

1. `MSG04_OOO_WORK_HOURS_NOTICE` and `MSG04_RRP_BLOCKED_NOTICE` are blank/NOT_VERIFIED on purpose —
   the exact patient-portal notice strings must be captured live and filled before .03/.05 can pass.
   (.01/.02 assert against the provider's configured OOO text and are data-complete.)
2. All new locators are convention-based (see Locator evidence risks a–e); certify live before
   trusting a green run, and fix locators (not assertions) if the DOM differs.
3. Live boundary: every scenario leaves the provider's Out of Office reply ENABLED with its option
   set (legacy S7 also left it enabled); schedule restoration of the provider's prior OOO state.
4. `.02`'s reply sub-path needs an older provider→patient message in the test patient inbox
   (precondition; created by the existing S3-style flows or a setup run).
5. Pre-existing data caveats reused unchanged (not repaired, per guidelines): `DATA FOR PATIENT TO
   COLLECT TO PRESCRIPTION` is a duplicate key (effective row 73, not row 41) whose UAT medication
   ("Postinor-1 1.5mg Tab") differs from the medication in the paired `VERIFICATION DATA FOR
   PATIENT TO COLLECT PRESCRIPTION` row 42 ("Trasylol…"); `SharedDriver.randomID` may be unassigned
   (guidelines §2), so `_RANDOM`-bearing values may resolve without a unique suffix; the patient
   compose binding passes list fields raw (no `getValue`), so `_RANDOM` inside `&COMPOSE_MESSAGE&`
   is literal — identical on compose and sent verification, so assertions remain consistent.
6. Batch msg07 (PP-MSG-07.01–.05, `Out_Of_Office_Rules.feature`) also plans appends to
   `ProviderMessagesPage.java`; integrate both append blocks without touching each other's methods
   (this batch's block is delimited by a `PP-MSG-04 (batch msg04)` banner comment).
