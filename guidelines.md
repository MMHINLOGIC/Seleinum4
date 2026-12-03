# Selenium4 module authoring and testcase migration guidelines

Prepared: 2026-12-03. Applies to the repository named **`Seleinum4`** (preserve this spelling).

This is the working contract for agents migrating approved manual testcases into this repository. Read it before planning, recording, generating, or editing a module. Preserve the existing Java/Cucumber framework and existing test data. Use the deployed Selenium MCP on the Mac mini for browser discovery, recording, and its own OpenCode agent orchestration. Migrate one bounded group of testcases at a time, with evidence for every expected result.

The current deliverable is guidance. This document does not itself start workers, change an application, deploy services, or authorize a full-suite run.

## 1. Read these inputs before authoring

1. The repository instructions and approved application/environment context available through the deployed Selenium MCP. Request missing context through that workflow; do not require files or tools from the operator's Windows workspace.
2. This file and `FRAMEWORK_ANALYSIS.md`. Treat the latter as an architectural reference; verify implementation details against current source.
3. The exact approved manual testcase rows, including preconditions, steps, variants, expected results, and integration checks.
4. The owning feature, page, step definitions, container, runner, and shared utilities listed below. Search all relevant glue packages before introducing a binding.
5. `config/testdata/testdata.xlsx`, worksheet **`Happy_Path_Provider_Web`** for the provider migration. This is a worksheet name, not a second workbook.
6. Selenium MCP's current authoring guidance and repository profile, retrieved from the actual Mac checkout with `get_selenium_script_guidance`.
7. Prior task/recording/validation evidence supplied by Selenium MCP's own orchestration, when available. Keep the testcase manifest and evidence with that workflow so a resumed job can recover its context.

Do not invent missing testcase steps, expected results, credentials, selectors, testcase IDs, or successful execution evidence. Record an exact blocker and continue independent work where possible.

## 2. Verified repository structure and differences from the analysis document

The 2026-12-03 source inventory includes 86 Java files, 65 feature files, and 760 active `Scenario`, `Scenario Outline`, or `Scenario Template` declarations. These are declaration counts, not executed testcase counts; Examples can expand them. Generated `target/` contents and old reports are excluded from these counts and are never current execution proof.

| Suite under Java/resources | Java files | Feature files | Active declarations | Scope |
| --- | ---: | ---: | ---: | --- |
| `Happy_Path_Provider_Web` | 25 | 19 | 215 | Provider configuration and operations, with patient-side verification |
| `Happy_Path_Patient_Web_and_MR` | 9 | 4 | 81 | Patient appointments, records, prescriptions, messages |
| `Happy_Path_Patient_Mobile_App` | 10 | 4 | 101 | Native Android/iOS journeys |
| `Prod_Execution` | 5 | 6 | 17 | Production-oriented patient journeys; execution needs approved scope |
| `Sanity_Patient_Web` | 16 | 14 | 147 | Patient portal sanity coverage |
| `New_Happy_Path` | 4 | 15 | 172 | New patient flows, dashboard, search, profile, Alex and booking |
| `Alex_Happy_Path_Web_and_MR` | No matching Java package | 3 | 27 | Feature-only suite; trace its bindings rather than inventing a runner |
| `cap` | 17 | — | — | Base classes, driver, constants, data and other utilities |

Some source files are excluded by normal search ignore rules. Use filesystem enumeration or `rg -uuu` scoped to `src/` before declaring a page or runner missing. Provider page sources are present. Do not reconstruct them from compiled `.class` files.

Important current-source differences from `FRAMEWORK_ANALYSIS.md`:

| Topic | Current implementation and required treatment |
| --- | --- |
| Java/build | `pom.xml` sets `java-version=1.8`, and the compiler plugin explicitly uses that property, while separate `maven.compiler.source/target` properties say `17`. `testSourceDirectory` is `src/test`. Record the effective baseline before choosing language features. Resolve any required build correction as a separate scoped prerequisite; do not silently rewrite the POM. |
| Runtime data overrides | `TestDataUtil.getValue` checks an uppercase Java system property, then the workbook; it does **not** implement the `MMH_...` environment-variable precedence described in the analysis. Do not promise unsupported environment overrides. |
| Authentication | There is no `AuthenticatorApp.java` in the inspected source. Confirm the actual provider/patient login and OTP implementation; the analysis's authenticator description is not proof it exists here. |
| Random suffix | `SharedDriver.randomID` is declared but is not assigned in its initializer. Do not assume `_RANDOM` produces a unique suffix. Existing pages also use `strExecutionID`; inspect the full producer/consumer path and append a suffix exactly once. |
| Runner tags | Provider desktop selects `@PROVIDER_SINGLE_SCREEN`; patient `DemoWebCukes` selects `@HAPPY_PATH`, not the analysis's `@AITest`. Inspect the runner at the pinned revision. |
| Paths | Some mobile-view/iOS/sanity runners reference `src/test/resources/features/...`, while source features reside directly under `src/test/resources/<suite>`. Validate the selected path before running. |
| State and logging | Driver and several scenario maps are static. Data loading prints the whole map, and value resolution prints inputs. Do not run credential-bearing flows with unrestricted logs or assume in-process scenario parallelism is safe. |

The framework-native chain is:

```text
Manual testcase -> Gherkin -> Cucumber step -> injected container
                -> owning Page -> BasePage -> SharedDriver/DriverUtil
                -> assertions -> Cucumber/Extent/Surefire evidence
```

Implementation is under `src/test/java`. Existing web pages extend `cap.common.BasePage`; native screens extend `BaseScreen`. Reuse PicoContainer constructor injection and the existing driver lifecycle. A new provider business module normally stays inside `Happy_Path_Provider_Web`; it is not a new Maven module or a new worksheet.

## 3. Provider module map and business coverage

Use this map to find the owner, then read the actual scenarios and methods. Counts are active declarations, including login/preparation scenarios; they are not a migration completion measure.

| Feature file in `src/test/resources/Happy_Path_Provider_Web/` | Owning page in `src/test/java/Happy_Path_Provider_Web/pages/` | Count | Behavior to trace |
| --- | --- | ---: | --- |
| `A_Appointment_Setting.feature` | `AppointmentSettingPage` | 28 | Booking rules, locations/providers, restrictions, blocking, visit/phone/video and patient booking effects |
| `Appointment_Reason.feature` | `AppointmentReasonPage` | 14 | Add/edit/delete reasons and patient booking visibility |
| `AppointmentMessage.feature` | `AppointmentMessagePage` | 12 | Banner heading/message, location and patient display |
| `Appointment_Remainder_Settings.feature` | `AppointmentRemainderSettingsPage` | 10 | Reminder timing/channels and appointment effects; retain existing spelling |
| `Phone_Appointment_Setting.feature` | `PhoneAppointmentSettingPage` | 5 | Practice/location phone booking rules and patient booking |
| `My_Appointment.feature` | `MyAppointmentPage` | 9 | Provider appointment views and patient/provider consistency |
| `Alternative_Providers.feature` | `AlternativeProviderPage` | 10 | Alternative provider configuration and patient choices |
| `Pre_Screening_Setting.feature` | `PreScreeningPage` | 2 | Location-specific pre-screening enable/disable and patient prompt |
| `Pre_Screening_Questionnaire.feature` | `PreScreeningQuestionnairePage` | 1 | Questionnaire information and location behavior |
| `OnlinePaymentSettings.feature` | `OnlinePaymentSettingsPage` | 5 | Payment settings for appointments and prescription journeys |
| `RepeatScriptSetting.feature` | `RepeatScriptSettingPage` | 21 | Collection/delivery options, instructions, urgencies, restrictions and patient requests |
| `RRPScriptFeeSettings.feature` | `RRPScriptFeeSettingsPage` | 9 | Location/service-option fees and corresponding patient totals/details |
| `Recall_Setting.feature` | `RecallSettingPage` | 3 | Recall reminder enablement/value and patient-side behavior |
| `Setup_Services.feature` | `SetupServicesPage` | 34 | Clinical/nonclinical initiation, recipients, location restrictions, replies and messaging integration |
| `SMS_Settings.feature` | `SMSSettingsPage` | 4 | Health-centre/module SMS and group messaging settings |
| `Provider_Messages.feature` | `ProviderMessagesPage` | 17 | Compose, inbox, drafts, replies, groups, signature and automatic/out-of-office responses |
| `Video_Consultations_Setting.feature` | `VideoConsultationsSettingPage` | 21 | Video availability, face-to-face/on-demand settings and booking effects |
| `Video_Consultations.feature` | `VideoConsultationsPage` | 6 | Video appointment views and consultation operations |
| `Manage_Providers.feature` | `ManageProvidersPage` | 4 | Provider details/type, updates and downstream availability |

Shared provider entry/navigation lives in `ProviderHomePage`. Existing bindings and registration live in `stepDefinitions/ProviderWebSteps.java` and `ProviderPageContainer.java`. Provider scenarios also call patient `HomePage`, `AppointmentsPage`, and patient steps. Preserve the required patient-side assertions rather than stopping at a provider success toast.

Many files contain commented legacy scenarios and login sequences followed by active scenarios. Comments are historical references, not active coverage. Several flows rely on earlier login/settings changes; extract and document those prerequisites when making a testcase independently executable.

## 4. Manual testcase intake and migration plan

A candidate manual source is present at `config/excel/MMH_Provider_Portal_Happy_Path_Checklist_V9_3_2_FINAL.xlsx`. Its `Happy Path Checklist` sheet has columns including `Test Case ID`, `Parent Scenario`, `Stage`, `Module`, `Scenario`, `Variant Under Test`, `Preconditions`, `Test Steps`, `Expected Result`, `Integration Points`, `Patient Portal Link`, and `Priority`. It also includes Summary, Automation Status, Scenario Rollup, change log, traceability, and open questions sheets. Verify the requested version and selected rows before migration; workbook presence alone does not select every testcase for execution.

`testdata.xlsx` contains runtime inputs, not the authoritative manual testcase specification. A new scenario needs an approved business expectation as well as data.

For each selected module, prepare a small migration record, using the established documentation destination or `docs/migration/<module>.md` if none exists. Include:

| Field | Required content |
| --- | --- |
| Source | Manual workbook/sheet/row, testcase ID, source version/hash |
| Scope | Module, exact selected variants and expected results |
| Baseline | Git branch/HEAD, dirty files, source hashes; distinguish local checkout from Mac checkout |
| Reuse map | Existing scenario, expression, method, page and glue package for each step |
| Data map | Key, worksheet, row, environment column; ordered fields for every semicolon list |
| Preconditions | Role/account, practice/location, starting settings, data ownership and login |
| Mutation scope | Authorized writes and cleanup; excluded operations and shared settings |
| Locator evidence | Recording/session ID, locator, page/frame/window, unique match and successful action |
| Output map | Testcase -> scenario/tag -> steps/page -> changed paths |
| Validation | Separate syntax, compile, binding, manual recording and Java execution results |
| Result | `planned`, `blocked`, `recorded`, `authored`, `compile_passed`, `bindings_passed`, `execution_passed`, `reviewed`, or `integrated`, with evidence |

Never mark `execution_passed` from a successful recording or a compiler exit alone. Record `not_run` and the reason for checks not performed.

Recommended progression:

1. Establish repository/profile/build and authentication prerequisites without changing business settings.
2. Select one approved representative testcase in a small module. Appointment Reasons is a possible pilot because its feature, page, bindings and patient dependency are identifiable; create/update/delete actions still need authorized test scope.
3. Trace and record that exact testcase end to end, then author and verify it before expanding the module.
4. Expand by independent testcase groups. Share accepted login/navigation bindings and certify new interactions only as needed.
5. Group later work by dependencies: appointment configuration -> patient booking -> provider appointment/video views; services/SMS -> messages; prescription settings -> fees -> patient requests; provider settings -> patient availability.
6. Reconcile coverage against selected manual IDs and variants. Keep blocked, retired, changed and not-applicable cases visible with a reason. Do not delete legacy scenarios or relabel a changed requirement as passed.

## 5. Required pattern for every module

### 5.1 Reuse before adding files

Search current features, provider and patient step packages, owning pages, containers and runners. Reuse a binding only if its behavior, data contract, page context and assertions match the manual step. Similar wording is insufficient. With MCP-generated steps, also verify saved locator evidence; the commander reuse path rejects an existing expression whose locator manifest conflicts.

Prefer appending a missing scenario and a small missing method to the existing owner. Add a new page only for a genuinely separate page/responsibility. Do not duplicate login methods, `SharedDriver`, `BasePage`, or an existing Cucumber expression. Do not bulk rename typo-bearing legacy names such as `UPADTE_REASON_DATA` or `AppointmentRemainderSettingsPage` during migration.

### 5.2 File ownership and layout

```text
src/test/resources/Happy_Path_Provider_Web/<ExistingOrNewModule>.feature
src/test/java/Happy_Path_Provider_Web/pages/<Module>Page.java
src/test/java/Happy_Path_Provider_Web/stepDefinitions/ProviderWebSteps.java
src/test/java/Happy_Path_Provider_Web/ProviderPageContainer.java
src/test/java/Happy_Path_Provider_Web/cukes/<TargetedRunner>Cukes.java
config/testdata/testdata.xlsx  [Happy_Path_Provider_Web worksheet]
```

For every provider module, register a new page field and initialize it with the existing shared driver inside `ProviderPageContainer.initPages()`. Add only missing bindings to `stepDefinitions/ProviderWebSteps.java`, using its existing constructor-injected `ProviderPageContainer`. Reuse the corresponding existing container and step class for other suites. Do not create a separate container per module, testcase group, runner, or generated script.

Apply the same structure to MCP-generated output before accepting it into this repository. If the generator emits a dedicated container or step class, migrate its page registration and bindings into the existing suite owners and remove the generated duplicates. Keep locator evidence and a targeted runner when useful. Provider runner glue must include `Happy_Path_Provider_Web` so the existing container hooks are discovered; add patient glue only when the scenarios need patient bindings. Keep scenario setup, failure screenshots, logging, and any tagged window cleanup in the existing container hooks. Do not add a second driver or duplicate hooks in module steps.

Login is the reference: `pages/LoginPage.java` is registered as `ProviderPageContainer.loginPage`; Login bindings live in `ProviderWebSteps.java`; `LoginPageCukes` selects the six `@LOGIN_PAGE` cases using provider glue. The existing `@WEB` after hook captures failures before restoring Login-created windows for `@LOGIN_PAGE` scenarios. SharedDriver retains browser-session ownership. A dry run validates bindings only; it does not prove that live browser behavior passed.

### 5.3 Gherkin and assertions

- Retain `@WEB` where existing hooks require it. Add a module tag and a testcase tag derived from the real source ID, for example `@TC_<NORMALIZED_SOURCE_ID>`. Keep the original ID in the scenario title or a comment and manifest.
- Use a Scenario Outline only for variants sharing the same behavior and expected result. Each Examples row must trace to a source variant and data row.
- Keep steps business-oriented. Reference runtime data as quoted `"&KEY&"` values; do not embed credentials, patient details or environment URLs.
- Reuse verified login/navigation steps. Make starting authentication, role, location and settings explicit through a Background or bounded fixture where appropriate; do not depend silently on the previous scenario.
- Assert the expected persisted state and downstream effect required by the testcase. A visible save button, click success or toast alone does not prove persistence or patient visibility.
- Return actual values or reliable booleans from page methods; compare expected and actual in steps with clear TestNG assertion messages. Propagate failures or return false; never catch an exception and return success.
- Ensure Cucumber expression arguments, method parameters and Examples columns match. Existing source contains annotations without placeholders on methods with parameters; do not copy that pattern.

### 5.4 Page actions, locators and waits

- Extend `BasePage`, accept `WebDriver` in the constructor, and call `super(driver)`. Reuse helpers such as `waitForElement`, `waitForElementClickable`, frame/window helpers, and spinner disappearance waits after verifying their signatures.
- Keep locators with the owning page. Use stable IDs/names/test attributes or compact CSS; use relative XPath when needed. Prove one match in the intended page/frame/window. Avoid absolute/positional XPath and broad `contains` expressions copied from legacy pages without evidence.
- Prefer normal WebDriver interactions. Use JavaScript click only for a demonstrated need and verify the business outcome; it must not conceal disabled/covered controls.
- Use condition-based waits. Do not introduce fixed sleeps, unbounded retry loops or blanket stale-element catches.
- When filtering a row, use its exact unique test-owned identifier. Escape dynamic XPath values safely, including quotes. Do not choose the first edit/delete icon in a shared grid.
- Resolve data once at a clear boundary, normally the step. Validate required values before acting. Validate list length and document each index before `get(n)`.
- Create unique identifiers once per testcase and carry the same resolved value through create, edit, verification and cleanup. Never add a suffix independently in each method.
- Keep assertions, selectors and logs free of raw credentials and sensitive patient data. Screenshots and downloaded reports also require review before sharing.

For example, a saved-value verification belongs in a page method such as `readSavedValue()`: it waits for the page's verified locator and returns its text. The injected step resolves the expected data key and calls `Assert.assertEquals(actual, expected, "Saved module value must match the testcase")`. Keep the locator declaration in the page, not in the step. Match the actual names and value semantics to the selected testcase rather than copying a generic template.

## 6. Test data: preserve the workbook and append only

### 6.1 Current provider worksheet contract

The runtime workbook is `config/testdata/testdata.xlsx`, worksheet `Happy_Path_Provider_Web`:

| Column | Header | Meaning |
| --- | --- | --- |
| A | `KEY` | Lookup key, uppercased by `loadData` |
| B | `UAT` | UAT values |
| C | `PROD` | Production values |
| D | `PREPROD` | Preproduction values |

`-Dapp=Happy_Path_Provider_Web` selects the worksheet; `-Denv=<exact header>` selects its value column. These workbook labels do not prove the application target is safe or match workspace sandbox naming. Verify the actual portal URL, role and environment before access.

The inspection found 144 populated key rows through row 210, plus non-key content. The stored dimension is `A1:W1015` because the used/formatted range extends farther. There is existing nonempty content at **E136**, despite no E1 header. Preserve it. Do not assume E is an unused annotation column or that `max_row` identifies the last data record.

Known duplicate keys (the later row wins in the `LinkedHashMap` loader):

| Key | Existing rows | Effective row in the current load order |
| --- | --- | --- |
| `DATA FOR PATIENT TO COLLECT TO PRESCRIPTION` | 41, 73 | 73 |
| `FUTURE_DATE` | 74, 108 | 108 |
| `SETUP_SERVICE_DATA` | 83, 176 | 176 |
| `MESSAGE_DETAILS` | 84, 177 | 177 |

Do not deduplicate, reorder or repair these rows as part of authoring. Identify the exact row and effective selected-environment value in the data map. Use unique names for new keys. Spellings and spaces matter: `HEALTH_CENTRE` exists, while some features reference `HEALTH_CENTER`; treat a missing key as a blocker rather than silently aliasing it.

`getValue("&KEY&")` supports a matching uppercase Java system property override and then workbook lookup, with special `_RANDOM` behavior. `getListOfValue("&KEY&")` directly reads the workbook map and splits on semicolons; it does not use the same override path. Empty trailing fields may be dropped by Java's default `split(";")`. Inspect consumers before choosing a data format.

### 6.2 Rules for new data

1. Read the latest workbook, capture a hash and preserve a backup outside the source file. If Excel has an active lock (`~$testdata.xlsx` was present during inspection), coordinate the single writer and avoid overwriting unsaved user edits.
2. Reuse existing suitable data only after verifying the entity, environment, role and expected current state. Do not copy a production record into a new test environment by assumption.
3. Append **new unique key rows** after the last occupied content row, without inserting into, sorting, moving, deleting or replacing existing rows. Inspect cell values/formulas and notes, not just dimension metadata. Existing blank spacer rows remain unchanged.
4. Use a stable new key such as `<MODULE>_<SOURCE_CASE_ID>_<PURPOSE>`, with uppercase letters, numbers and underscores. Preserve all historical keys and their values.
5. Fill only known/approved environment values in the existing A:D format. Leave unavailable values blank and block execution for that environment; never fabricate URLs, passwords, IDs or expected business values.
6. For a semicolon payload, copy the owning method's exact field order and count. Record the schema in the module manifest. Prefer separate keys for new scalar inputs unless reuse requires the established list contract.
7. If recording creates an approved synthetic test record, append its reusable non-secret data and resolved identifier before handing off the testcase. Record source testcase, environment, creation evidence and cleanup/status. Do not lose generated inputs in chat history alone.
8. Preserve sheet names/order, headers A:D, existing cells/formulas/types/styles, number formats, widths, row heights, validations, tables, named ranges, links, comments and other workbook objects. Use a writer that preserves the workbook's features. Do not convert through CSV or regenerate the workbook from a dataframe.
9. Validate the saved copy before replacing the original. Reopen it, compare all existing cells and workbook structures, verify that only declared new rows/metadata cells changed, then check Fillo can still read `KEY` and the selected environment column. Guard replacement with the original hash and stop on external changes.

Never call `TestDataUtil.updateData` for this migration: it performs an SQL update against `QA`, which is not a provider header here, and replaces data instead of appending it. Do not write secrets, OTPs, tokens, private-value handles, real payment details or production patient data into new rows or status notes.

### 6.3 Application record lifecycle: new status/comment columns

If referenced data is found already existing, updated, deleted or missing in the application, retain the original A:D data. Append the observation in **new metadata columns**, located after all existing occupied columns/objects. Inspect the entire worksheet first; E136 already contains content, so adding a header in E1 would reinterpret existing content.

Use paired columns for each relevant environment/observation, for example `UAT_DATA_STATUS_20261203` and `UAT_DATA_COMMENT_20261203`. Add a time or sequence suffix for another observation. Reuse an empty metadata slot only if it does not replace prior history. Every populated metadata cell stays on its original key row; do not apply one observation to all duplicate-key rows.

Statuses: `CREATED`, `EXISTS`, `UPDATED_IN_APPLICATION`, `DELETED_IN_APPLICATION`, `MISSING`, `NOT_VERIFIED`, `BLOCKED`. A comment records timestamp with timezone, environment, testcase ID, non-sensitive record identifier, evidence reference, and next action. For an update, describe changed non-sensitive fields or reference restricted evidence; keep the old stored value intact. For deletion, record the confirmed observation and never delete the workbook row. `NOT_VERIFIED` is not evidence of existence.

If a changed record needs new inputs for future execution, append a fresh uniquely named key row and annotate the relationship to the old row. Do not repair the old value in place. A status annotation records what was observed; it does not authorize changing the application.

One owner writes the workbook. Agents submit structured append requests (key, selected environment, value source, list schema, testcase ID, lifecycle observation). Other agents never concurrently save the XLSX. If the MCP repository editor cannot safely edit binary XLSX, the designated workbook writer performs the append with approved spreadsheet tooling and synchronizes the reviewed artifact separately. Do not claim MCP text transactions atomically cover the workbook.

## 7. Use the deployed Mac mini Selenium MCP

### 7.1 Connection and checkout preflight

`../environment.md` records the user-authorized Mac mini Selenium endpoint as `http://192.168.0.197:6062/mcp/` and readiness as `http://192.168.0.197:6062/mcp/health/ready`. These are historical deployment references, not verification performed for this document. Verify current configuration and reachability read-only before using them. Prefer the configured deployed HTTPS connection if one is now available; do not invent a reverse-proxy route. Never start local MCP containers as a substitute.

The inspected service source documents OAuth `selenium:run`, shared-session mode (`SELENIUM_CHAT_SCOPE_ENABLED=false`), and persistent repository storage. All authenticated callers can share repository/browser/recording context. Confirm actual deployed behavior; do not assume chat isolation or leak credentials into prompts. Serialize shared browser journeys and repository publication. Read-only discovery may run in parallel only when it cannot disturb the session.

Confirm the Mac's actual repository root, branch, HEAD and file hashes. Local `Seleinum4` changes are not automatically present in its mounted `/repository`. Explicitly synchronize approved content through the existing repository workflow before generation, preserving unrelated changes. Refresh `get_selenium_script_guidance` after syncing; verify its source hash matches this file. The guidance reader is bounded (up to 65,536 bytes in inspected source); keep this file within the deployed reader's limit.

There is no `.selenium-mcp.json` in the inspected local checkout. Before fixed-generator use, provide a supported explicit `framework_profile` derived from this repository, or add a reviewed profile in a separately authorized implementation task. Never fall back to the default standalone TestNG/`src/main/java` layout. Example profile, subject to the current deployed schema:

```json
{
  "test_framework": "cucumber",
  "module_name": "Happy_Path_Provider_Web",
  "main_source_root": "src/test/java",
  "test_source_root": "src/test/java",
  "page_package": "Happy_Path_Provider_Web.pages",
  "stepdef_package": "Happy_Path_Provider_Web.stepDefinitions",
  "runner_package": "Happy_Path_Provider_Web.cukes",
  "feature_root": "src/test/resources/Happy_Path_Provider_Web",
  "locator_root": "src/test/resources/Happy_Path_Provider_Web/locators",
  "explicit_wait_seconds": 10,
  "tags": "@PROVIDER_SINGLE_SCREEN"
}
```

An installed profile controls generator arguments. The broad example tag is not a safe testcase selector by itself; select exact case scope for validation. A prose guideline cannot extend a fixed generator. Inspect outputs and report unsupported conventions before saving.

### 7.2 Record, author, verify, publish

1. Discover the current tool schema. Use `list_repository_files`, `find_repository_files`, `search_repository_content`, and bounded `read_repository_file` windows. Pin SHA-256 across pagination. Use `read_test_steps` for selected manual rows, with private values masked.
2. Start an authorized Chrome session. Read-only readiness/authentication discovery is not approval to save settings, send messages, book appointments, pay, cancel or delete records. Obtain explicit scope for those application writes before performing them; do not repeat approval requests for actions already covered.
3. Inspect live DOM locators with `inspect_element_locators`. If the connected Playwright integration is available, use it for discovery and independently certify the exact locator in Selenium. Do not report Playwright verification unless it actually happened.
4. Execute the exact manual steps through `execute_manual_step`. Keep inputs in supported private-value handling and runtime data keys. A locator is accepted only after a unique live match and a successful action in the correct context. Record assertions as well as clicks.
5. Retrieve `get_recorded_test`; reconcile the recording against every selected manual expected result. Missing recording steps or uncertified locators block corresponding generation.
6. For new Cucumber groups use `save_selenium_cucumber_automation` with the accepted profile, or `generate_selenium_with_commander` when the deployed commander bridge is actually configured and the source case contract is satisfied. The latter authors one verified checklist recording and may return reused source. Do not invent numeric checklist IDs from arbitrary workbook labels.
7. For existing files, prefer read/hash/preview/anchored append through `edit_repository_file`; create new files with create-only semantics. Use `apply_repository_changes` for coherent text groups with expected hashes, preview first, and inspect the diff before apply. Never replace an entire feature or step collection to add one testcase. `scenario_mode="append"` applies to a feature block; it does not make overwriting other generated artifacts safe.
8. Validate syntax, compile, and perform binding checks as separate stages. Fixed-generator artifacts must still satisfy this repository's assertions, data contracts, hooks and driver lifecycle.
9. Review and publish the exact accepted group to the intended checkout, recording transaction IDs/hashes. Keep the workbook append review separate. Resolve stale hashes by rereading and replanning, never force-overwriting concurrent work.
10. Close the allocated Chrome session, preserve redacted evidence, and export only when requested. Signed export links are bearer-like access; do not persist them in source or durable task records. Review archives for workbook credentials/private config before sharing. Do not commit or push through MCP without authorization.

## 8. Selenium MCP-owned OpenCode orchestration

### 8.1 Execution ownership

Use **the deployed Selenium MCP and its own OpenCode commander/general and agents** for this migration. The caller supplies the approved testcase scope and repository guidelines through MCP; Selenium MCP owns its internal delegation, candidate validation and publication. There is no dependency on the operator's local legion setup, local decision-memory graph, terminal multiplexer, agent launcher, or FE/BE worktree adapter. Do not require an adapter extension or local agent registration before migrating Selenium testcases.

Use the deployed MCP's configured model, worker connection and agent lifecycle. Do not prescribe model settings or shell commands copied from another orchestration system. The earlier Selenium commander design is context for case manifests, bounded assignments and evidence; the current deployed tool contract controls execution.

### 8.2 Per-module plan and responsibilities

Each module request names the repository/branch/HEAD, exact manual testcase IDs, allowed files, dependencies, data ownership, target portal/role, authorized application actions, cleanup and acceptance checks. Submit a bounded testcase group and preserve its case-to-file manifest through recording, generation, review and handoff.

The following are responsibilities for the MCP-owned orchestration. They are not a requirement for the caller to launch separate processes or a claim that the service exposes one agent per row:

| Responsibility | Allowed work | Required output |
| --- | --- | --- |
| Case/reuse analysis | Read selected manual rows and current source | Case manifest, binding/data map, exact gaps |
| Locator/recording | Approved shared browser slot and selected steps | Certified locators, recordings and assertion evidence |
| Module authoring | Bounded owning feature/page paths | Minimal source additions and testcase map |
| Shared source/data ownership | Shared steps/container/runner and XLSX append requests | One coherent shared change and preserved workbook |
| Validation/review | Exact candidate source group | Compiler/binding evidence and review of every recorded step |

Start dependent authoring only after accepting testcase and locator evidence. Keep one writer for shared files and XLSX, and serialize shared browser journeys. Agents must not concurrently overwrite `ProviderWebSteps.java`, `ProviderPageContainer.java`, one runner, or the workbook. Use the service's own task/session references when exposed; do not invent local mission IDs or memory commands.

### 8.3 MCP invocation sequence

1. Retrieve `get_selenium_script_guidance` and confirm the deployed checkout/profile matches the intended repository revision.
2. Read the selected manual testcase rows and inspect reusable repository source through MCP. Record missing inputs in the testcase manifest.
3. Use `start_chrome_session`, locator inspection and `execute_manual_step` to record the authorized testcase, including passed expectations. Retrieve `get_recorded_test` and verify coverage.
4. Invoke `generate_selenium_with_commander(checklist_item_id, session_id, module_name)` for the verified recording, using the actual schema and identifiers exposed by the deployed service. This is the entry point to Selenium MCP's own OpenCode authoring/review workflow; the caller does not start a local general or spawn local soldiers.
5. Inspect the returned source group or reused-source result, validation evidence and transaction reference. Reconcile every selected expectation and data key against the manifest. Repeat for the next approved testcase only after the current result is accepted.
6. Coordinate any required XLSX append through the designated workbook writer, preserving the existing template and all original data. Keep its reviewed revision linked to the generated source.
7. Perform any remaining targeted checks supported by MCP, close the allocated browser session, and report authored/compiled/binding-checked/executed outcomes separately.

The commander tool is conditionally registered when its private OpenCode worker is configured. If it is unavailable, report the missing **deployed Selenium MCP capability** and retain the prepared case/recording evidence. Do not substitute the operator's local orchestration. Fixed-generator or direct-edit tools are a separate authoring path; do not describe their output as commander-authored if the commander did not run.

### 8.4 Candidate review and publication

The inspected commander bridge sends a candidate group to the private worker for drafting, compiles and binding-checks it in a temporary repository copy, requests validator/general review, and publishes an accepted group through a repository transaction. Its inspected pilot requires the draft to preserve the certified scaffold and requires review confirmation for every recorded step. Do not assume this permits arbitrary framework refactoring or unsupported source changes. Verify current deployed capabilities before relying on them.

Check expected source hashes, complete file-group membership, testcase coverage and actual validation results before accepting publication. A reused-source response still needs scope/data/binding review. Record transaction ID and source digest where returned; retain the approved workbook revision separately. If files changed concurrently, reread and replan rather than force-overwriting. Commits, pushes and deployment remain separate authorized actions. Publication and compilation do not prove execution of the generated Java business journey.

## 9. Validation gates and truthful reporting

### 9.1 Baseline and static review

- Record branch/HEAD and working-tree changes before editing. `FRAMEWORK_ANALYSIS.md`, `config/excel/`, and `target/` were untracked at preparation time; preserve existing user work and avoid broad `git add .`.
- Check changed paths/packages, imports, source ownership, feature syntax, binding parameter counts, duplicate expressions and overlapping regexes, testcase/Examples coverage, data keys and payload lengths.
- Validate every changed/new artifact, batching within tool limits. MCP syntax validation checks exact duplicates and basic syntax; it is not Java compilation or comprehensive regex-overlap detection.
- Confirm required `@WEB` hooks are active, duplicate hook registration is absent, and the intended runner includes all required provider/patient bindings. Broad glue may instantiate additional containers; inspect driver/state effects.
- Compare workbook before/after, including all original cells and objects. Only approved appended rows/metadata cells may differ.

### 9.2 Compilation and binding dry run

Run compilation on a pinned validation copy before browser execution. If it fails, compare the unchanged baseline in a separate copy and distinguish existing failures from new regressions. Do not fix unrelated dependencies/framework code inside a module task.

Example commands from the repository root, after prerequisites are resolved:

```powershell
mvn --batch-mode --no-transfer-progress -DskipTests test-compile

# Replace the tag with the exact real testcase tag and confirm runner discovery.
mvn --batch-mode --no-transfer-progress test `
  '-Dapp=Happy_Path_Provider_Web' `
  '-Drunner=ProviderWebCukes' `
  '-Dexecution_type=browser' '-Dbrowser_name=chrome' '-Denv=UAT' `
  '-Dcucumber.filter.tags=@TC_<NORMALIZED_SOURCE_ID>' `
  '-Dcucumber.execution.dry-run=true'
```

Verify from output that the intended runner and a **nonzero expected scenario count** were selected and each step resolved uniquely. Confirm the installed Cucumber version honors the runtime filter; if it does not, use an approved dedicated runner. Avoid changing the shared runner's default tags to force one case.

`validate_cucumber_bindings` in the inspected MCP code runs a TestNG runner via `-Dtest=<runner>` and dry-run mode but does not supply the repository's app/env/browser properties. Its broad runner tags may also select too much. Use a correctly configured validation environment/runner and report a limitation if the tool cannot express the required scope. Do not report a zero-scenario dry run as success.

A Cucumber dry run does not execute step bodies. Runner class initialization or reporting callbacks may still touch `SharedDriver`, data or a browser in this framework; use an approved environment and verify side effects. Dry-run output does not prove the business journey passed.

### 9.3 Live manual recording and Java execution

Record live Selenium MCP journey verification separately from execution of the authored Java. MCP Chrome recording sessions are not automatically remote WebDriver endpoints for `DriverUtil`.

For actual Java execution, use an approved host with the required Java/Maven/browser, runtime data and driver configuration, synchronized to the reviewed source/workbook revision. Remove `cucumber.execution.dry-run=true` only for an authorized targeted live run. Do not assume generated Java is executed on the Mac merely because Selenium MCP runs there. Do not add a local MCP container or repurpose the MCP endpoint as Selenium Grid.

Verify persisted changes after refresh/reopen and required patient/provider integration outcomes. Record run ID, source SHA, data revision, environment, selected cases, pass/fail/skip counts and cleanup. Never run unrelated production/destructive cases to test module discovery. Shared settings and appointments/messages/payments require explicit approved scope.

### 9.4 Reports and handoff

Inspect fresh `reports/WEB/index.html`, `reports/WEB/cucumber.json`, Extent output (default `reports/Extent-Report/QAResults.html`), `target/surefire-reports/`, failure screenshots and `target/failedrerun.txt` where generated. Paths can be overridden; record actual outputs. Fixed report paths can collide, so serialize executions or configure reviewed unique outputs. An old tracked HTML report is not new evidence.

Handoff must name:

- Selected manual IDs/variants and coverage; exact blocked/changed cases with reasons.
- Changed files and reused bindings; reviewed commit/source and Mac checkout revision.
- Workbook append count, new keys and lifecycle metadata locations, with preservation check result; no raw secret values.
- Locator/recording evidence, static review, compiler, binding dry run and actual Java run as separate outcomes.
- Actual scenario/test counts, sanitized report references, remaining limitations and cleanup status.
- MCP review/publication status, transaction IDs if returned, and export location only if requested.

## 10. Agent assignment template

Copy this into the approved mission/child intent and fill it from inspected evidence:

```text
Task: Migrate <module> / <exact approved testcase IDs and variants>.
Repository: Seleinum4; branch/base HEAD: <verified values>.
MCP repository/session/task references: <actual service-provided references>.
Read: MCP-provided repository/environment context, guidelines.md,
      FRAMEWORK_ANALYSIS.md, current feature/page/steps/container/runner,
      selected manual rows and prior MCP task/recording evidence.
Manual source: <file, sheet, row/IDs, version/hash>.
Data: testdata.xlsx / Happy_Path_Provider_Web / <environment header>.
Reuse: <accepted expressions, methods, page and glue>.
Allowed edits: <exact disjoint paths>; shared owner: <name>.
New data requests: <unique keys, field-order schema, approved value source>.
Data policy: append only; preserve all existing data/template; lifecycle
             observations go in new metadata columns; no credentials in output.
Browser: <verified deployed Mac connection>; shared slot: <owner>.
Authorized application actions and cleanup: <exact scope>.
Dependencies: <accepted testcase/data/locator evidence IDs>.
Checks: static preservation review; baseline/candidate compile; targeted
        binding dry run; approved live recording and Java run separately.
Acceptance: every selected expected result mapped and asserted; report exact
            counts, artifact hashes/SHAs and checks actually performed.
Stop/block on: missing source expectation, unsafe/unverified target, absent data,
               ambiguous locator/binding, stale source hash, unavailable MCP capability,
               unauthorized application write, or workbook conflict.
Output: minimal coherent diff, case-to-file manifest, workbook append requests
        or reviewed append evidence, recording/validation results, limitations.
No unrelated refactors, deletion/replacement of test data, broad cleanup,
push, deployment, local MCP containers or local agent orchestration.
```

## 11. Completion checklist for a migrated module

- [ ] Exact manual source IDs, variants, prerequisites and expected results are traced.
- [ ] Current source/profile/build differences are resolved or explicitly blocked.
- [ ] Live interactions have unique locator and successful-step evidence.
- [ ] Existing bindings/pages are reused where behavior matches; additions preserve architecture.
- [ ] Every new input is persisted through an approved append or explicitly blocked; original data/template remains intact.
- [ ] Observed existing/updated/deleted/missing application data has row-specific status/comment history.
- [ ] Selected scenarios have unique bindings, meaningful assertions and bounded setup/cleanup.
- [ ] Candidate compilation and targeted nonzero binding checks pass, or failures are accurately reported.
- [ ] Manual recording and authored Java execution are reported separately; only an executed passing journey is labeled execution-passed.
- [ ] Reports refer to the reviewed source/data revision; secrets and sensitive screenshots are excluded from shared artifacts.
- [ ] MCP-owned commander review/publication and repository/data synchronization are recorded; user work is preserved.
