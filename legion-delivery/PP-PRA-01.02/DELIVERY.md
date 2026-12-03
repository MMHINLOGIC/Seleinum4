# PP-PRA-01.02 — "Add new staff" (Practice Directory) — Delivery Report

- Intent ID: i034
- Scenario owner: general-pp-pra-01-02 (DeepSeek V4 Pro)
- Worktree: `C:\Users\msaran\dev\testing_suite\.legion\work\selenium-scenarios\pp-pra-01-02`
- Branch: `nuwa/selenium-20261203/pp-pra-01-02` (base HEAD `7f7f075`)

## Scope

Single testcase authored — PP-PRA-01.02 "Add new staff", part of PP-PRA-01
"Maintain the practice directory". Source workbook row (A61..O61): admin
provider signed in; add staff -> enter details, languages, locations -> Save;
expected "New staff in list"; integration points Patient Portal (connect /
Easy Booking) -> HP-HC-01, HP-HC-02, HP-EB-01.

## Files authored / changed

| Path | Change |
|---|---|
| `src/test/resources/Happy_Path_Provider_Web/Practice_Directory_02.feature` | new feature, `@WEB @PRACTICE_DIRECTORY`, scenario `@PP_PRA_01_02` |
| `src/test/java/Happy_Path_Provider_Web/pages/PracticeDirectoryPage.java` | new page object (navigation + add-staff form + list verification) |
| `src/test/java/Happy_Path_Provider_Web/ProviderPageContainer.java` | registered `practiceDirectoryPage` field + `initPages()` |
| `src/test/java/Happy_Path_Provider_Web/stepDefinitions/ProviderWebSteps.java` | 5 new step bindings (reuse login/navigation) |
| `src/test/java/Happy_Path_Provider_Web/cukes/PracticeDirectory02Cukes.java` | targeted runner (existing provider + patient glue) |
| `legion-delivery/PP-PRA-01.02/testdata-append.json` | 4 new key proposals (append-only, no workbook edit) |

Reused (unchanged): `LoginPage`/`ProviderHomePage` login and navigation
bindings, `ProviderPageContainer` hooks, `TestDataUtil` data resolution.

## Validation

- **Source authored**: yes.
- **Compiled**: `mvn test-compile` -> BUILD SUCCESS (90 source files).
- **Binding checked**: targeted Cucumber dry-run `-Dapp=Happy_Path_Provider_Web
  -Drunner=PracticeDirectory02Cukes -Dcucumber.execution.dry-run=true` with **no
  `execution_type`** -> 1 scenario / 6 steps, all 6 steps resolved uniquely, 0
  undefined. No browser launched; no workbook values loaded/printed.
- **Live execution**: NOT run (LIVE BOUNDARY + authentication blocker).

`git diff --check` clean (exit 0). The unrelated `opencode.jsonc`
model-profile difference (`selenium-case-general`) is left unstaged.

## Blockers (precise)

1. **Live DOM locator certification not performed.** The provider portal login
   requires two-step verification (email / Authenticator App OTP). Completing
   it would require exposing the admin account credentials/OTP, which is
   prohibited. The "Practice Directory" submenu and the "Add Staff" form-field
   locators are authored against the framework's established Angular Material
   conventions (mirroring `ManageProvidersPage` / `SetupServicesPage`) but are
   **UNVERIFIED** against the live DOM.
2. **LIVE BOUNDARY.** Staff creation/update/delete and configuration changes
   are not submitted during authoring. The `Save` step is authored for a
   dedicated automation-owned fixture and remains execution-pending.

## Data append proposal

4 new keys (see `testdata-append.json`), values left blank / `NOT_VERIFIED`
because the automation-owned fixture does not exist yet and values must not be
fabricated: `PRACTICE_DIRECTORY_ADD_STAFF_DETAILS` (firstName;lastName;email;role),
`PRACTICE_DIRECTORY_ADD_STAFF_LANGUAGES`, `PRACTICE_DIRECTORY_ADD_STAFF_LOCATIONS`,
`PRACTICE_DIRECTORY_ADD_STAFF_VERIFY`. No workbook modification performed.

## Status

**Authored, compiled, binding-checked — NOT marked automated / execution-passed.**
The testcase cannot be considered complete until the Add Staff form locators
are certified against the live DOM and a live execution (with its
automation-owned fixture) passes.
