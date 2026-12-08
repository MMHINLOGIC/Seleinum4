# pay01 — Merchant Account Setup migration record

Authored: 2026-12-03. Batch pay01, scenarios PP-PAY-01.01–.04.

## Source

- Manual workbook: `config/excel/MMH_Provider_Portal_Happy_Path_Checklist_V9_3_2_FINAL.xlsx`,
  sheet `Happy Path Checklist`, rows 237–240 (extract embedded verbatim in
  `docs/migration/batches/pay01/assignment.json`).
- Parent scenario PP-PAY-01 "Activate and deactivate merchant accounts per location",
  stage 11. Online Payments, module Merchant Account Setup, channel Web, priority P1,
  baseline "Verified – Team", integrations Windcave + Patient Portal, patient links
  HP-APT-02 / HP-RRP-02.

## Scope

| Case | Variant | Steps (source) | Expected (source, verbatim) |
|---|---|---|---|
| PP-PAY-01.01 (row 237) | Activate – Location X | Setup Online Payments → Merchant Account Setup → T&Cs → Next; Edit → select health centre/location → trading name, customer ID, PxPay user ID and key, Windcave details → Save; Activate → Submit Request; Patient: check booking and RRP payment options | 'PxPay and PxPost account validated'; activation success; online pay offered at X |
| PP-PAY-01.02 (row 238) | Activate – Location Y | same steps | Activation success at Y |
| PP-PAY-01.03 (row 239) | Deactivate – Location X | same steps, but Inactivate → Submit Request | Online payment options hidden at X |
| PP-PAY-01.04 (row 240) | Deactivate – Location Y | same steps, but Inactivate → Submit Request | Hidden at Y |

## Baseline

- Repository `C:\Users\msaran\dev\testing_suite\Seleinum4`, branch `AICode`,
  HEAD `89a3650098551c67e8b02efd2fe9791dab6f60a2` at authoring time.
- Working tree: untracked files from other batches (pra02/pay03 runner+pages+features,
  `docs/`, `target/`, report HTML/JSON) were present and untouched. No git commits were
  made by this batch (commander validates and commits).

## Reuse map

| Source step / expectation | Reused artifact (existing) | Match rationale |
|---|---|---|
| Provider login (Background) | Binding `As a user Iam on Provider login and I enter {string} and {string} for Provider` (`ProviderWebSteps`), keys `&EMAIL&`/`&PASSWORD&` | Exact login contract used by `Practice_Directory_02.feature` etc.; admin provider role matches precondition |
| Step 1 navigation "Setup Online Payments" | `ProviderHomePage.navigateToProviderHomepage()`, `ProviderHomePage.clickSetupOnlinePayments()` | Verified existing navigation into the Setup Online Payments section; not duplicated |
| Step 1 "T&Cs → Next", steps 2–3 (merchant grid, per-location activate/inactivate), step 4 booking/RRP option visibility | Nothing existing | No merchant-account binding/page exists (`grep` for `Merchant` across `src/test/java`: no matches); `OnlinePaymentSettings.feature` covers only the enable/disable Online Payments toggles S1–S4, not merchant accounts → new page + bindings authored |
| Step 4 "check booking and RRP payment options" (expected: online pay offered / options hidden) | Locator/assertion conventions of `OnlinePaymentSettingsPage.veriflyInpersonAppoitmentPaymentSettings()`, `veriflyOnlyShowPayHealthCentreOptions()` and the Pay Online/Pay at Health Centre label locators; navigation mirrors of `clickAppointmentSetting()` / `clickRepeatScriptSetting()` | Same expected-result family as checklist stage 11 rows; the existing verification bindings take no location parameter, so per-location (X vs Y — the only difference between the four cases) required new location-aware bindings backed by `MerchantAccountSetupPage` verify methods that mirror the verified conventions |

Interpretation note: step 4 is asserted provider-side (Appointment Settings payment-mode
options and Repeat Script Settings payment options, per health centre) — the same
assertion family the existing OnlinePaymentSettings scenarios use for the identical
expected results ("online pay offered"/"options hidden"). The full patient-portal
booking-page payment-screen check is the linked HP-APT-02 / HP-RRP-02 checklist cases
and was not duplicated here (avoids patient login + real appointment creation mutations
inside a merchant-configuration testcase). Row 238's terse expected ("Activation success
at Y") is a subset of row 237's; the activate outline asserts the same step-4 check for
both rows (documented in the feature header comment).

## Data map

| Key | Worksheet row status | Env column | Use |
|---|---|---|---|
| `&EMAIL&`, `&PASSWORD&` | existing (reused, no append) | A + selected env | Background provider admin login |
| `&LOCATION&` | existing (reused, no append; UAT value `Automation1_HC1`) | A + selected env | Location X health centre (semantics match: health centre for the Setup Online Payments configuration area) |
| `&PP_PAY_01_LOCATION_Y&` | proposed append, all values blank, status NOT_VERIFIED | A:B–D | Location Y health centre |
| `&PP_PAY_01_MERCHANT_ACCOUNT_X&` | proposed append, all values blank, status NOT_VERIFIED | A:B–D | Merchant details for X; semicolon schema `tradingName;customerId;pxPayUserId;pxPayKey` (indices 0–3) |
| `&PP_PAY_01_MERCHANT_ACCOUNT_Y&` | proposed append, all values blank, status NOT_VERIFIED | A:B–D | Merchant details for Y; same schema |
| `&PP_PAY_01_ACCOUNT_VALIDATED_MSG&` | proposed append; UAT `PxPay and PxPost account validated` (verbatim from checklist row 237), PROD/PREPROD blank, status NOT_VERIFIED | A:B–D | Expected activation success message |

No credential values are printed, stored or committed; Windcave PxPay user ID/key values
must be injected by the single workbook writer. See `testdata-append.json` for the exact
append request.

## Preconditions

Admin provider account (`&EMAIL&`/`&PASSWORD&`); valid Windcave merchant credentials for the
target environment (blocked — see Result); Location X and Location Y health centres must
exist in the automation practice; provider must be on the Setup Online Payments module.

## Mutation scope (live boundary — read before execution)

- **Mutating**: Save of merchant account details and **Activate/Inactivate → Submit Request
  change live payment configuration (Windcave PxPay/PxPost integration) for the selected
  health centre/location**. Downstream, booking and RRP online payment availability for
  real patients changes while active. Execution requires explicit approved scope against the
  correct environment, and a plan to leave both locations in their intended final state.
- Excluded: no patient appointments are created or cancelled; no patient payment is
  executed; no other settings module is modified; no deployment actions.

## Locator evidence

- **No live recording evidence** — no authenticated browser session was available to this
  batch. Every locator is **convention-based**, mirroring the verified conventions of
  `OnlinePaymentSettingsPage` / `ProviderHomePage` (Angular Material): menu items
  `//span[contains(text(),'...')]`, headers `//h1[contains(text(),'...')]`,
  `//mat-select[@formcontrolname='healthCenter']` with the
  `(//span[contains(text(),'<<VALUE>>')])[2]` dropdown replacement pattern, save popup
  `//p[contains(text(),'Changes saved successfully')]`,
  `//mat-progress-spinner[@role='progressbar']` spinner waits, payment-mode labels
  `//label[contains(text(),'Pay Online Only')]` /
  `'Pay at Health Centre or Pay Online'` / `'Pay at Health Centre Only'`.
- Convention-based (uncertified) locators specific to the merchant module:
  `Merchant Account Setup` menu item, Terms & Conditions header (`//h1[contains(text(),'Terms')]`)
  and `Next` button, merchant detail inputs (`input[@formcontrolname='tradingName'|'customerId'|
  'pxPayUserId'|'pxPayKey']`), `Activate` / `Inactivate` / `Submit Request` buttons, and the
  activation result message pattern `(//p[contains(text(),'<<EXPECTED>>')])[1]`.
- No absolute/positional XPath beyond the documented `(…)[2]` dropdown index and
  `(//span[contains(text(),'Payments')])[2]` subsection index, both mirrored from the
  verified existing page. All locators are pending live certification before execution.

## Output map

| Checklist case | Scenario / tags | Steps → page | Files (all new, owned by pay01) |
|---|---|---|---|
| PP-PAY-01.01 | Activate outline, Examples row 1, `@PP_PAY_01_01` | all | `src/test/resources/Happy_Path_Provider_Web/Merchant_Account_Setup.feature`, `src/test/java/Happy_Path_Provider_Web/pages/MerchantAccountSetupPage.java`, `src/test/java/Happy_Path_Provider_Web/cukes/MerchantAccountSetupCukes.java` |
| PP-PAY-01.02 | Activate outline, Examples row 2, `@PP_PAY_01_02` | all | same files |
| PP-PAY-01.03 | Deactivate outline, Examples row 1, `@PP_PAY_01_03` | all | same files |
| PP-PAY-01.04 | Deactivate outline, Examples row 2, `@PP_PAY_01_04` | all | same files |

Cucumber limitation (documented, accepted): Cucumber does not support per-Examples-row
tags, so each Scenario Outline carries both sibling case tags; the `Case_ID` Examples
column preserves per-row traceability. Filtering `@PP_PAY_01_01` alone would run both
activate rows — select cases via the batch runner (`@MERCHANT_ACCOUNT_SETUP`) plus
`cucumber.filter.tags` on the outline tags.

## Validation

| Check | Result |
|---|---|
| Authored | yes — feature (2 outlines × 2 rows = 4 scenarios), page, runner, integrations proposal, testdata proposal |
| Syntax / static review | feature re-read against Gherkin rules; binding parameter counts match Examples columns; no binding text contains `/` (slash rule n/a — no escaping needed); no duplicate binding texts vs current `ProviderWebSteps.java` |
| Compile | **passed** — `mvn --batch-mode --no-transfer-progress -DskipTests test-compile` → BUILD SUCCESS (102 test sources, including both new Java files), 2026-12-03 |
| Binding dry run | **not_run (blocked pre-integration)** — the 11 new bindings live in `integrations.md` as proposals; the commander must add the container field + bindings to `ProviderWebSteps.java` before `MerchantAccountSetupCukes` can resolve any step. Post-integration command: `mvn --batch-mode --no-transfer-progress test '-Dapp=Happy_Path_Provider_Web' '-Drunner=MerchantAccountSetupCukes' '-Dcucumber.execution.dry-run=true'` (expect 4 scenarios, all steps resolved) |
| Live recording / Java execution | **not_run** — no authorized live session in this batch; also blocked on missing data (below) and the live-payment mutation boundary |

## Result

`authored` + `compile_passed`. Not `bindings_passed` (commander dry-run pending integration),
not `execution_passed`.

Precise blockers (for the commander):

1. **Shared-file integration pending**: container field + 11 bindings per `integrations.md`;
   then run the targeted dry-run above.
2. **Location Y data missing**: no second UAT health centre exists in the workbook
   (`&PP_PAY_01_LOCATION_Y&` proposed blank, NOT_VERIFIED). PP-PAY-01.02/.04 cannot execute
   until the single writer identifies/provisions it.
3. **Windcave merchant credentials**: `&PP_PAY_01_MERCHANT_ACCOUNT_X&`/`_Y&` intentionally
   blank (secrets — never authored into files by a batch). The single writer must inject
   approved sandbox values; all four cases are blocked for live execution until then.
4. **Live payment mutation**: Activate/Inactivate → Submit Request changes live payment
   configuration for real patients at the affected location; requires explicit approved
   execution scope and a final-state plan (the deactivate cases naturally restore the
   pre-test state if X/Y were active before).
5. **Locators + expected message wording pending live certification** (see Locator
   evidence); `&PP_PAY_01_ACCOUNT_VALIDATED_MSG&` UAT value is the checklist's expected
   text and must be confirmed against the actual on-screen message.
