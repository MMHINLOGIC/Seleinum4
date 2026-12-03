# pat06 — Migration report (PP-PAT-06.20, Search Patient – Send a Message)

## Source

- Workbook: `config/excel/MMH_Provider_Portal_Happy_Path_Checklist_V9_3_2_FINAL.xlsx`, sheet
  `Happy Path Checklist`, row 331; embedded verbatim in
  `docs/migration/batches/pat06/assignment.json` (authoritative steps/expected results used as-is).
- ID: PP-PAT-06.20, parent PP-PAT-06, stage 13. Patient Records, module "Search Patient – Send a
  Message", scenario "Send a Message to Patient via Search Patient", variant "Send message to
  patient", preconditions "Patient record open", integration "Patient Portal, Provider Portal",
  priority P2, channel Web, baseline "Verified – Team", patient_link HP-HI-01.
- Source steps: "Click 'Send a Message' --> Select Location, Service Name, Subject, Body, Attach
  file --> Click Send Message". Expected: "Provider must see the message in sent items" AND
  "Patient must received message in inbox". Both expected results are asserted (see Reuse map).

## Baseline

- Repository `C:\Users\msaran\dev\testing_suite\Seleinum4`, branch AICode, HEAD `ecba3f5`
  (`ecba3f52daba8226ba91a3239d10e9c805f53d2c`), working tree already dirty at authoring start
  with OTHER batches' uncommitted work (modified `ProviderMessagesPage.java`; untracked runner/
  page/feature/doc files of sibling batches, `reports/`, `target/`). No commits made (commander
  validates and commits). Deleted the stale `target/test-classes/java/` artifact (documented
  PLAN.md trap) before compiling.

## Reuse-first analysis (done before authoring)

| Source step / need | Existing coverage found | Mapping verdict |
|---|---|---|
| Provider login (Background) | `As a user Iam on Provider login and I enter {string} and {string} for Provider` (`ProviderWebSteps.java:138` → `launchProviderUrl` + `clickLogin` + `MMHLogin`). Used verbatim by Notice_Board/Care_Kiosk/Practice_Directory features. | EXACT reuse (byte-for-byte; dry-run resolved it — 1 passed). |
| Search Patient surface (provider portal) | Only `Sanity_Patient_Web/pages/ProfilesPage` + `SanityWebSteps.java:3500-3517` implement it — a DIFFERENT suite/glue container (`sanityPageContainer`), and `NewWebCukes` glues `Happy_Path_Provider_Web` together with `Sanity_Patient_Web`, so reusing their exact binding texts would create ambiguous duplicate step definitions. `ProviderHomePage` has NO searchPatient method (verified by grep). | AUTHORED: new page `ProviderPatientSearchPage` + 4 new bindings (P1–P4), locators mirroring the verified ProfilesPage conventions. |
| 'Send a Message' modal from the patient record (Location, Service Name, Subject, Body, Attach file, Send) | No existing binding/page for this modal anywhere in the two glue packages. The doctor Compose page binding `As I enter the Compose {string}` (`WebSteps.java:2575`) fills a DIFFERENT form (health centre, role, To, T&C) on the Compose page, not the record's Send-a-Message modal. | AUTHORED: 4 new bindings (P5–P7 + field-fill P6) over new page methods mirroring the verified MessagesPage/ProviderMessagesPage conventions. Subject entry appends `SharedDriver.strExecutionID` (verified `enterSubjectDoctor` convention, `MessagesPage.java:2815`) so the single data key also serves both reused verification bindings. |
| Provider sent-items verification ("Provider must see the message in sent items") | `I navigate to Sent items and verify the Sent {string}` (`WebSteps.java:2983` → patient `MessagesPage.navigateToSentItems()` + `verifySentMessages(get(5))` — the verified Provider_Messages S1 flow: doctor portal Sent page, subject asserted). | EXACT reuse. Reached from the provider Inbox page; my page's `navigateToProviderInboxFromRecord()` (binding P8) lands on the exact `(//h1[text()='Inbox'])[1]` page `navigateToSentItems()` waits for. `ProviderWebSteps.java:904` ("verify the reply message", field 8) was rejected: wrong semantics (reply chain) and different field contract. |
| Patient login | `As a user Iam on Patient login page and I enter {string} and {string} for Patient` (`ProviderWebSteps.java:155`; used verbatim by Notice_Board/Care_Kiosk). | EXACT reuse. |
| Patient inbox verification ("Patient must receive the message in inbox") | `As a user I am on HomePage and navigate to Inbox` (`WebSteps.java:2998`) + `I verify received {string} in the Patient Inbox` (`WebSteps.java:3015` → `verifyPatientReceivedMessage(get(5))` — opens the received message in the patient Inbox and asserts the subject; the verified 4_MMH_Messages S3 flow). | EXACT reuse (both). `I verify received Message {string} in the Patient Inbox` (`:4635`, field 0) was not needed — field-5 variant matches the 8-field key schema. |

## Scope

- One self-contained end-to-end scenario: provider login → Search Patients (health centre,
  search order, patient name) → search results → open the patient record (source precondition
  "Patient record open" made explicit and asserted via the record's 'Send a Message' action
  being displayed) → Send a Message modal (Location, Service Name, Subject, Body, Attach file
  from `config/Images/MMHtest.jpg`) → Send Message with success popup asserted → provider Inbox
  → Sent items subject asserted (expected result 1) → patient login → patient Inbox with the
  received message opened and subject asserted (expected result 2).
- No invented expected results: both assertions reuse verified bindings asserting the SAME
  subject value that was composed (one data key, `PAT06_SEND_MESSAGE_DETAILS`).

## Output map (authored files — all batch-owned)

| Path | Change |
|---|---|
| `src/test/resources/Happy_Path_Provider_Web/Search_Patient_Message.feature` | NEW feature (`@WEB @SEARCH_PATIENT_MESSAGE`), source metadata comment, Background provider login, 1 scenario tagged `@PP_PAT_06_20` with the source ID in the title. No existing scenario touched. |
| `src/test/java/Happy_Path_Provider_Web/pages/ProviderPatientSearchPage.java` | NEW page (extends `cap.common.BasePage`, WebDriver ctor, `super(driver)`): `navigateToSearchPatient`, `selectHealthCentre`, `selectSearchOrder`, `enterPatientName`, `clickSearchButtonAndVerifyResults`, `openPatientRecord`, `clickSendMessageOnRecord`, `selectMessageLocation`, `selectMessageServiceName`, `enterMessageSubject`, `enterMessageBody`, `attachMessageFile` (file input via `sendKeys` with `config/Images` path), `clickSendMessageAndVerifySentSuccessfully`, `navigateToProviderInboxFromRecord`. Existing `BasePage` helpers only (`waitForElement`, `waitForElementClickable`, `waitForElementDisappear`, `jsClick`, `jsScrollIntoView`, `verifyElement`, `takeScreenshot`); condition-based waits; real boolean results; failures propagated, never caught-and-return-true. |
| `src/test/java/Happy_Path_Provider_Web/cukes/SearchPatientMessageCukes.java` | NEW targeted runner (PracticeDirectoryCukes structure): features = `Search_Patient_Message.feature`, `glue = {"Happy_Path_Provider_Web", "Happy_Path_Patient_Web_and_MR"}`, `tags = "@SEARCH_PATIENT_MESSAGE"`, plugins ExtentCucumberAdapter, `html:reports/WEB/search-patient-message.html`, `json:reports/WEB/search-patient-message.json`, `rerun:target/search-patient-message-failed.txt`. |
| `docs/migration/batches/pat06/integrations.md` | Proposed shared-file additions: `ProviderPageContainer` field+init line, 8 `ProviderWebSteps` bindings (P1–P8), complete step→binding map, patient-side "nothing to propose" justification, testdata pointer. |
| `docs/migration/batches/pat06/testdata-append.json` | Append-only proposal: 2 new keys (`PAT06_SEARCH_PATIENT`, `PAT06_SEND_MESSAGE_DETAILS`). |

NOT edited (per file-ownership rules): `ProviderWebSteps.java`, patient `WebSteps.java`,
`ProviderPageContainer.java`, `ProviderHomePage.java`, `ProviderMessagesPage.java`, the
workbook, any other feature/page/runner. No git commits.

## Data map (worksheet `Happy_Path_Provider_Web`; verified read-only with openpyxl; no credential values recorded)

Reused existing keys:
- `&EMAIL&` (row 3) / `&PASSWORD&` (row 4) — provider login (Background).
- `&PATIENT_USER_LOGIN&` (row 7, autochrisc1@mmh-demo.com = patient "Auto / AUTO AUTOCHRISC1") /
  `&PASSWORD&` — patient login; the SAME patient that the scenario searches for and messages.

Proposed new keys (append-only; `testdata-append.json`):
- `PAT06_SEARCH_PATIENT` — 3-field list `healthCentre;searchOrder;patientName`
  (UAT `Automation1_HC1;First Name Last Name;Auto`; values mirror the verified Sanity
  `PROFILE_ACCESS_INFORMATION` row — same health centre and patient entity as this worksheet's
  flows; PROD/PREPROD blank NOT_VERIFIED).
- `PAT06_SEND_MESSAGE_DETAILS` — 8-field list `healthCentre;location;serviceName;role;to;subject;
  body;attachment` (UAT `Automation1_HC1;Automation1_Loc1;Internal Communication;Patient;Auto;
  Search Patient Msg Testing;Body : Search Patient Message Testing;MMHtest.jpg`), schema mirrors
  `RECEIVED_MESSAGE_DETAILS` row 63 so the two reused verification bindings resolve field 5
  (subject) unchanged. Fields 0–4 copied from that verified row (same entity/role/environment);
  subject/body are new test-authored inputs (same naming style as existing message keys);
  attachment `MMHtest.jpg` verified present in `config/Images`. The modal consumes fields
  1,2,5,6,7; 0/3/4 exist for schema parity (documented in integrations.md). PROD/PREPROD blank
  NOT_VERIFIED. No `_RANDOM` suffixes used (guidelines §2 `randomID` caveat avoided); run
  uniqueness comes from the `strExecutionID` convention shared with the verification bindings.

## Preconditions / mutation scope (live boundary)

- Provider account: the account behind `&EMAIL&`. The scenario sends ONE secure message from
  the patient record to the shared automation patient (sent-folder + patient-inbox artifact
  only) — the same class of automation write as the legacy Provider_Messages S1/S3 flows. No
  settings mutated.
- Patient account: the shared automation patient behind `&PATIENT_USER_LOGIN&`; receives one
  message in the Inbox. No cleanup exists for sent/inbox messages (consistent with the legacy
  message flows).
- The searched patient ("Auto") must exist at `Automation1_HC1` with the provider's practice —
  the same patient every existing compose flow targets (precondition satisfied by the shared
  test data, not by a setup step).

## Locator evidence

- No live browser session was available to this batch; ALL new locators are convention-based,
  pending live certification, mirroring verified conventions:
  - Search Patients navigation: `//span[contains(text(),'Search Patients')]` + page header
    `//h1[contains(text(),'Search Patients')]` — the exact verified ProfilesPage locators
    (`getElmntSearchPatientsDoctor`, `txtSearchPatients`, `ProfilesPage.java:352/356`).
  - Health centre combobox `//mat-select[@role='combobox']` + option
    `(//span[contains(text(),'<HC>')])[2]` — verified ProfilesPage `drpDownHealthCentre` /
    `elmntHealthcentreDrop` (`:322/:325`).
  - Search order `//label[contains(text(),'<order>')]` — verified ProfilesPage `searchOrder`
    (`:378`); patient name input `//input[@class='k-input-inner']` (kendo) with Enter —
    verified `txtBoxPatientName` (`:334`); Search button `//span[contains(text(),' Search ')]`
    — verified `btnSearchForPatient` (`:331`); results header
    `//h3[contains(text(),' Back to search ')]` — verified `txtSearchResults` (`:365`).
  - Patient record link: `//a[contains(text(),'<name>')]` (contains-text link convention) —
    RISK (a): short names like "Auto" can substring-match multiple result rows; certify live and
    tighten to the exact row anchor if needed.
  - Send a Message action: `//span[contains(text(),'Send a Message')]` (the source step's own
    label; span-contains convention used across the pages); modal opened asserted via the
    Location mat-select being displayed.
  - Modal Location/Service Name: `//mat-select[@formcontrolname='location']` /
    `//mat-select[@formcontrolname='serviceName']` + option
    `(//span[contains(text(),'<v>')])[1]` — verified MessagesPage conventions (`:217/:256`,
    `elmntbyDropPatient` `:223`).
  - Subject `//input[contains(@formcontrolname,'subject')]` (verified `txtBoxSubjectPatient`,
    `MessagesPage.java:292`); Body `//div[@class='ProseMirror']` (verified `txtBoxMessageBody`,
    `:315`) with activeElement clear+sendKeys (verified `enterBodyMessage` convention).
  - Attach: `//span[contains(text(),'Attach Files')]` (verified `btnProviderAttachButton`,
    `:953`) → hidden `//input[@type='file']` sendKeys with
    `user.dir/config/images/<file>` (verified `strFloorplanFilePath`/`btnDoctorUploadfile`
    convention, `:698/:709`) → `//span[text()='Attach ']` confirm (verified `btndevDone`, `:715`).
    RISK (b): the modal's attach widget may not use the file-dialog 'Attach ' confirm step.
  - Send + popup: `(//span[text()=' Send message'])[1]` (verified `btnSendMessage`, note the
    leading space) + `//p[contains(text(),'Message sent successfully')]` (verified
    `btnSentSuccessfullyPopup`, `ProviderMessagesPage.java:125/127`).
  - Provider Inbox nav: `(//span[contains(text(),'Inbox')])[1]` + `(//h1[text()='Inbox'])[1]`
    (verified `elmntInboxDoctor`/`txtInboxPage`, `ProviderMessagesPage.java:135/54`).
  - Spinner waits: `//mat-progress-spinner[@role='progressbar']` (universal convention).
- Other risks requiring live certification: (c) whether the search-results "open record"
  control is the patient-name link at all; (d) whether the modal shows additional required
  fields (e.g. its own To/T&C) beyond the source's list; (e) exact search-order option label
  ("First Name Last Name") on the provider portal (taken from the verified Sanity data row).

## Validation (separate outcomes, truthful)

- Static review: feature syntax parses (dry-run discovered the scenario); the 5 REUSED step
  texts verified byte-for-byte against their annotations AND against existing committed feature
  usages (`ProviderWebSteps.java:138/155`, `WebSteps.java:2983/2998/3015`); Background step text
  byte-compared identical to `Notice_Board.feature`'s (scripted byte comparison, `identical:
  True`); all 8 proposed binding texts verified UNIQUE against every step definition in
  `src/test/java` (and deliberately distinct from the Sanity suite's Search Patient texts —
  see integrations.md note on `NewWebCukes` glue ambiguity); no `/` in any step or binding text
  (slash rule fact f119 not applicable); no hardcoded credentials/URLs; quoted `"&KEY&"` data
  only; condition-based waits (no new fixed sleeps); page methods return real booleans (no
  catch-and-return-true).
- `mvn test-compile`: **PASSED** (BUILD SUCCESS with the batch's page + runner compiled in;
  114 source files at first compile). Transient unrelated failure observed at one intermediate
  run: sibling batch mda01's in-progress `MedicAlertPage.java:672` (WebElement/String type
  error) broke the shared module compile for ~1 minute mid-integration; NOT this batch's files
  (mda01 fixed it; subsequent builds green).
- Binding dry run (`mvn test -Dapp=Happy_Path_Provider_Web -Drunner=SearchPatientMessageCukes
  -Dcucumber.execution.dry-run=true`, no `execution_type`): runner discovered; **1 scenario
  selected (nonzero)**; 13 steps: **1 passed** (the Background provider-login reuse — proof the
  reused provider-glue binding resolves), **1 undefined** (the first new step,
  `As a user I am on Provider Portal homepage and Navigate to Search Patient`),
  **11 skipped** (dry-run semantics: steps after the first undefined step are skipped without
  further matching). Expected failure (exit 1): ALL 8 new bindings are commander-integration
  proposals (shared step files are not editable by this batch), so the undefined steps are
  precisely the proposed ones. NOT reported as success. Note: an earlier dry-run attempt during
  the commander's concurrent shared-file edits spuriously reported the reused Background step as
  undefined; a same-command re-run resolved it (1 passed), and a control dry-run of the
  committed `NoticeBoardCukes` passed 4/4 scenarios, 30/30 steps in the same window — the
  transient was workspace churn, not this batch's artifact.
- Live execution: **not_run** — requires the user's approved environment/credentials (no local
  MCP/browser substitution per workspace rules); all new locators additionally need live
  certification first (see Locator evidence risks a–e).
- Workbook: not edited, not opened for write; keys verified read-only with openpyxl (credential
  values never printed).

## Result

`authored` + `compile_passed`; binding dry run = expected-undefined pending the integrations.md
§2 snippets (8 bindings) and §1 container registration; live execution `not_run`. After the
commander applies the proposed bindings and appends the 2 testdata rows, re-run the dry run —
expected: 1 scenario, 0 undefined, 13 passed; then an authorized targeted live run is the real
gate.

## Blockers / notes for the commander

1. Two new testdata keys must be appended before any live run (`PAT06_SEARCH_PATIENT`,
   `PAT06_SEND_MESSAGE_DETAILS`); their PROD/PREPROD values are blank/NOT_VERIFIED on purpose
   (entities unverified there — do not fabricate).
2. All new locators are convention-based (risks a–e in Locator evidence); certify live before
   trusting a green run; fix locators (not assertions) if the DOM differs.
3. The record-link locator (`//a[contains(text(),'<name>')]`) is the weakest convention — if the
   results grid exposes a different record-opening control, adjust `openPatientRecord` only.
4. Concurrent-workspace note: sibling batches (mda01/ssr01/rpt04/hlp03/con01 observed mid-flight)
   share the module compile; a mid-authoring build can transiently fail on THEIR files. The
   commander should integrate on a quiesced tree.
5. The scenario leaves one sent message (provider) and one inbox message (patient) behind — same
   artifact profile as the legacy Provider_Messages flows; no automated cleanup exists.
6. `SharedDriver.randomID` may be unassigned (guidelines §2): the new keys deliberately avoid
   `_RANDOM` suffixes; run uniqueness relies only on the `strExecutionID` convention shared by
   the compose entry and both verification bindings.
