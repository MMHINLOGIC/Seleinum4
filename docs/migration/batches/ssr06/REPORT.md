# ssr06 batch report — Care Kiosk (PP-SSR-06.01, PP-SSR-06.02)

Authored 2026-12-03 by the ssr06 batch subagent. Repository `Seleinum4`, branch `AICode`.

## Migration record (guidelines section 4)

| Field | Content |
| --- | --- |
| Source | `config/excel/MMH_Provider_Portal_Happy_Path_Checklist_V9_3_2_FINAL.xlsx`, sheet `Happy Path Checklist`, rows 402 (`PP-SSR-06.01` Enable Care Kiosk) and 403 (`PP-SSR-06.02` Disable Care Kiosk); exact steps/expected embedded in `docs/migration/batches/ssr06/assignment.json`. Parent `PP-SSR-06`, stage "16. Patient Self-Service Setup", module "Care Kiosk", scenario "Care Kiosk setup", baseline "Verified – Team", priority P3, integration "Patient Portal", channel Web. |
| Scope | Module "Care Kiosk": 06.01 = Setup Modules → Care Kiosk → open; verify proper Kiosk Facility ID & Health Centre mapped; Enable Kiosk toggle → Save → expected "Care Kiosk setup opens" + "Patient portal → Care Kiosk Menu should display → QR code should generated". 06.02 = same open/mapping verification; Disable Kiosk toggle → Save → expected "Care Kiosk setup opens" + "Patient portal → Care Kiosk Menu should not display". No other variants authored. Two separate scenarios (NOT a Scenario Outline): the Enable/Disable action steps differ and the patient-side expected results are structurally different ("displayed with QR code" vs "not displayed"), so they do not share the same behavior and expected result (guidelines 5.3). |
| Baseline | Branch `AICode`, HEAD `305550c` (commander integration ledger). Working tree had only pre-existing untracked `reports/`, `target/`, `opencode.jsonc`; no tracked source file was modified. The concurrent sibling batch ssr01 (Self_Registration) authors disjoint files; none of its files were read for editing or touched. No commits made by this batch. |
| Reuse map | Suite-wide search (features + provider/patient step packages + pages) found **no existing Care Kiosk / kiosk coverage** — a new page was justified (genuinely separate Setup Modules page). Reused bindings (byte-for-byte): `As a user Iam on Provider login and I enter {string} and {string} for Provider` (`ProviderWebSteps.java` line 138, Background) and `As a user Iam on Patient login page and I enter {string} and {string} for Patient` (`ProviderWebSteps.java` line 155, patient-portal login for the effect check). Page conventions mirror `OnlinePaymentSettingsPage` / `SMSSettingsPage` / `RecallSettingPage` (Setup Modules navigation, Save span, `Changes saved successfully` popup, health-centre drop), `ConfigureServicesPage` (mat-slide-toggle conventions) and `PracticeDirectoryPage` (menu → header verification, javadoc locator notes, and the patient-view precedent PP-PRA-01.10 — patient-portal verification methods on the owning page instead of a patient-page append). Runner mirrors `PracticeDirectoryCukes`. No patient page or patient `WebSteps.java` append is needed; all bindings live in provider glue. |
| Data map | Reused keys: `EMAIL`, `PASSWORD` (Background + patient login), `PATIENT_USER_LOGIN` (patient login), `HEALTH_CENTRE` (mapped health centre). New key (proposal-only append, `testdata-append.json`): `CARE_KIOSK_FACILITY_ID` (blank, NOT_VERIFIED — the expected Kiosk Facility ID shown on the setup page; while blank, `verifyFacilityIdAndHealthCentreMapping` degrades safely to a non-empty facility-ID assertion plus the health-centre mapping check). No semicolon payload; single scalar key. |
| Preconditions | Admin provider signed in (Background login, per source precondition "Admin provider"); the provider's facility has a Care Kiosk setup entry with a Facility ID mapped to the expected health centre; a patient login exists for the patient-side verification. |
| Mutation scope | **Live settings mutations**: Enable (06.01) and Disable (06.02) save the Care Kiosk toggle for the provider's facility and are visible to patient-portal users — this is the live boundary; it is authorized by the source rows and authored normally, with no extra cleanup (the pair is self-cancelling when run in order). No application record is created or deleted; no workbook edit; no shared-file edit; no git commit. |
| Locator evidence | **None from a live session** — no authenticated portal session was available to this batch, so every locator is convention-based (PLAN rule 5) and execution-pending: Setup Modules `//span[contains(text(),'Setup Modules')]` (existing convention; 8 pages declare this span, each page owns its copy); Care Kiosk submenu `//span[contains(text(),'Care Kiosk')]`; setup header `//h1[contains(text(),'Care Kiosk')]`; facility ID `//input[@formcontrolname='facilityId']` with `kioskFacilityId`/`@id='facilityId'` fallbacks; mapped health centre `//mat-select[@formcontrolname='healthCenter']//span[...] | //p[...] | //span[...]` value-text (PracticeDirectoryPage pattern, double-quoted for apostrophes); Kiosk toggle `//mat-slide-toggle[@formcontrolname='enableKiosk']` with `kioskEnabled`/`Enabled` fallbacks (ConfigureServicesPage), state via host `@aria-checked`; Save `//span[contains(text(),'Save')]`; success `//p[contains(text(),'Changes saved successfully')]` (OnlinePaymentSettingsPage); patient Care Kiosk menu `//span[contains(text(),'Care Kiosk')]`; patient QR code `//img[contains(@src,'qr')...] | //canvas[contains(@class,'qr')...]`; patient page header `//h1[...]|//h2[...]` with 'Care Kiosk' text. Each must be certified against the live DOM before a live run. |
| Output map | `PP-SSR-06.01` → `@PP_SSR_06_01` in `Care_Kiosk.feature` → proposed bindings in `integrations.md` → `CareKioskPage.navigateToCareKioskSetup/verifyFacilityIdAndHealthCentreMapping/enableKioskToggleAndSave/verifyPatientCareKioskMenuWithQRCode`. `PP-SSR-06.02` → `@PP_SSR_06_02` → proposed bindings in `integrations.md` → `CareKioskPage.navigateToCareKioskSetup/verifyFacilityIdAndHealthCentreMapping/disableKioskToggleAndSave/verifyPatientCareKioskMenuNotDisplayed`. Runner `CareKioskCukes` selects `@CARE_KIOSK` (both scenarios) over `Care_Kiosk.feature` with provider glue only. |
| Validation | **Authored**: yes (feature, page, runner, integrations, testdata proposal). **Compiled**: `mvn -DskipTests test-compile` BUILD SUCCESS on branch AICode @ 305550c + this batch's files (110 source files, 2026-12-03; warnings are pre-existing deprecation/unchecked notices in `BaseScreen`/patient `AppointmentsPage`). **Binding dry run**: `not_run` — requires the commander to integrate the proposed container field and step bindings first (PLAN rule 3: validation by the commander after integration). **Live recording/execution**: `not_run` — no live session; locators pending certification; `CARE_KIOSK_FACILITY_ID` is NOT_VERIFIED. |
| Result | `authored` (compile_passed for this batch's own files). Not `execution_passed`; nothing live ran. |

## ssr01 (Self_Registration) navigation overlap

Both modules live under the provider **Setup Modules** menu: ssr01 owns
Setup Modules → Self Registration; ssr06 owns Setup Modules → Care Kiosk. The
overlap is only the parent menu click, and the established convention is that
each page declares its own copy of the `//span[contains(text(),'Setup
Modules')]` locator (already done by 8 existing pages), so the two batches
share no file and no binding. `CareKioskPage` clicks Setup Modules and then its
own Care Kiosk submenu locator; no Self_Registration feature/page/runner file
was read for editing or modified.

## Precise expected-result handling

- "Care Kiosk setup opens" (both rows): asserted by the setup-page header verification inside `navigateToCareKioskSetup`.
- "Verify Proper Kiosk Facility ID & Health Centre should mapped": asserted as (a) the facility-ID field displays a non-empty value, (b) when `CARE_KIOSK_FACILITY_ID` is filled, it matches the displayed value exactly, and (c) the mapped health-centre display shows the `HEALTH_CENTRE` value. A save toast alone is never the assertion.
- "Enable Kiosk toggle → Save" / "Disable Kiosk toggle → Save": the toggle is clicked only when not already in the target state, and after Save the success popup AND the persisted `aria-checked` state (true after Enable, false after Disable) are both re-asserted — persistence, not just a toast.
- 06.01 patient effect "Care Kiosk Menu should display → QR code should generated": patient logs in on the patient portal (existing binding) → Care Kiosk menu is displayed → clicked → a QR-code element (img/canvas) is verified displayed together with the Care Kiosk page header.
- 06.02 patient effect "Care Kiosk Menu should not display": after patient login, the Care Kiosk menu locator must be absent/invisible (30 s `invisibilityOfElementLocated` wait; a never-present element resolves to true).

## Files authored (only these)

- `src/test/resources/Happy_Path_Provider_Web/Care_Kiosk.feature` (new)
- `src/test/java/Happy_Path_Provider_Web/pages/CareKioskPage.java` (new)
- `src/test/java/Happy_Path_Provider_Web/cukes/CareKioskCukes.java` (new)
- `docs/migration/batches/ssr06/integrations.md` (new)
- `docs/migration/batches/ssr06/testdata-append.json` (new)
- `docs/migration/batches/ssr06/REPORT.md` (this file)

## Blockers / limitations

1. No live DOM session: all Care Kiosk locators are convention-based, execution-pending certification (documented in the page javadoc and the feature LOCATOR BOUNDARY note).
2. `CARE_KIOSK_FACILITY_ID` is environment data the checklist does not record: proposed blank `NOT_VERIFIED` rather than fabricated; the mapping verification degrades safely while it is blank.
3. The source steps do not mention an Edit click before toggling (unlike Online Payment Settings). If the live Care Kiosk page requires Edit before the toggle, only `enableKioskToggleAndSave`/`disableKioskToggleAndSave` need a prepend edit click at certification time; nothing else changes.
4. The save-success text `Changes saved successfully` is mirrored from `OnlinePaymentSettingsPage`; if the Care Kiosk page uses a different message, only `txtChangesSavedSuccessfully` needs recertification.
5. The patient-portal Care Kiosk menu/QR-code locators are convention-based (the patient portal menu uses `//span[contains(text(),'...')]` entries; the QR code is an img/canvas with a qr name) and must be certified against the patient portal live DOM before a live run.
6. Binding dry run and live execution remain for the commander after shared-file integration; no proposed binding text contains `/`, so the cucumber-expressions slash rule does not apply.
