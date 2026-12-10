# svc01a — Configure Services (service-based appointments) migration report

Batch: svc01a. Scenarios: PP-SVC-01.01 – PP-SVC-01.13 (13 cases).
Authored by the svc01a subagent on 2026-12-03; integration, commits and
live validation belong to the commander.

## Source

| Field | Value |
|---|---|
| Workbook | `config/excel/MMH_Provider_Portal_Happy_Path_Checklist_V9_3_2_FINAL.xlsx` |
| Sheet | `Happy Path Checklist` |
| Rows | 150–162 |
| IDs | PP-SVC-01.01 … PP-SVC-01.13 |
| Embedded rows | `docs/migration/batches/svc01a/assignment.json` (read first, all 13 rows traced) |
| Stage / Module | 8. Service-Based Appointments / Configure Services |
| Priority / Channel / Baseline | P1, Web, "Verified – Team" (manual baseline; not execution evidence) |

## Scope

All 13 variants: enable Service Based Appointments toggle (.01); add service
category (.02); set category visible to patients (.03); create service with
name/subtitle/description/icon/duration (.04); consultation mode Visit /
Phone / Video / All (.05–.08); booking route My Usual Provider / By Provider /
Earliest Available / By Location / Usual Location (.09–.13).

Coverage decision (recorded, not silently dropped): every source row's step
3 is "Patient: Book Appointment → Services tab" with a patient-side expected
result, and every row carries patient link HP-APT-06. The patient-side
Services-tab booking verification is the linked HP-APT-06 flow owned by the
svc02 batch (`Service_Booking_E2E.feature`, patient pages reuse, per the
PLAN batch map). These scenarios assert the provider-side persisted
configuration: save success toast plus re-read of the category / service
card (name, subtitle, description, icon, duration, consultation mode
option(s), booking route) on the Configure Services page. This split keeps
file ownership disjoint; svc02 supplies the patient-side leg.

## Baseline

| Field | Value |
|---|---|
| Branch | `AICode` (local checkout `C:\Users\msaran\dev\testing_suite\Seleinum4`) |
| HEAD at authoring | `89a3650` |
| Working tree | tracked tree clean; pre-existing untracked: `docs/`, `opencode.jsonc`, `reports/…`, `target/` (preserved) |
| Commits by this batch | none (per assignment; commander validates and commits) |

Concurrent-batch note: during authoring, sibling batches (pra01-rest,
pra02, pra03, apc09, pay01, pay03, …) were also writing in this same
checkout — tracked files `ProviderWebSteps.java`, `ProviderPageContainer.java`,
`AlternativeProviderPage.java`, `ManageProvidersPage.java`,
`PracticeDirectoryPage.java` and several features became dirty, and many
sibling-owned files appeared untracked. svc01a authored only its own new
files and touched none of those. The `test-compile` pass below therefore
compiled the combined in-flight tree (including sibling changes) and
succeeded; the commander must merge the `integrations.md` snippets against
the current `ProviderWebSteps.java`/`ProviderPageContainer.java` content and
re-check for duplicate binding texts introduced by sibling batches.

## Reuse map

| Need | Reused artifact | Status |
|---|---|---|
| Background provider login | existing binding `As a user Iam on Provider login and I enter {string} and {string} for Provider` (`ProviderWebSteps`, resolves `&EMAIL&`/`&PASSWORD&`) | reused, no change |
| Open Appointment Settings (.01) | existing binding `As a Provider I am on HomePage and navigate to Appointment Setting page` (`ProviderWebSteps`: `navigateToProviderHomepage` + `clickSecureMessaging` + `clickAppointmentSetting`) | reused, no change |
| Home/system-menu navigation inside new bindings | `ProviderHomePage.navigateToProviderHomepage()`, `clickSecureMessaging()`, `clickAppointmentSetting()` | reused, no change |
| Save/toast/spinner/option-span conventions | `AppointmentSettingPage` (`//span[contains(text(),'Save')]`, `//p[contains(text(),'Changes Saved Successfully')]`), `SetupServicesPage` (`(//span[contains(text(),'NAME')])[1]` option template, `@formcontrolname` fields incl. `ServiceCategory`/`ServiceName`/`Description`, `@FindAll` uncertainty convention, `mat-progress-spinner` waits), `PracticeDirectoryPage` (new-page style, guarded inputs, exact-match row text) | conventions mirrored |
| Module tag / runner / feature structure | `Practice_Directory_03.feature`, `PracticeDirectoryCukes` | structure mirrored |
| Existing scenarios | `Setup_Services.feature` is the Secure Messaging module ("Setup Services" = messaging services) — **different business object**; none of its scenarios or bindings match Configure Services, so nothing was reused from it and it was not edited (svc01b owns appends to `SetupServicesPage`) | verified non-reuse |

New (not found anywhere in provider glue after grep): Configure Services
navigation, toggle, category, service-form and verification bindings — 13 new
bindings proposed in `integrations.md`, plus the `configureServicesPage`
container registration.

## Data map

Worksheet `Happy_Path_Provider_Web` (KEY/UAT/PROD/PREPROD). Existing keys
reused: `EMAIL` (row 3), `PASSWORD` (row 4). Keys deliberately NOT reused:
`SETUP_SERVICE_DATA` (rows 83/176 — Secure Messaging semicolon payload for
a different module), `HEALTH_CENTRE` (row 210) / `LOCATION` (row 189) (no
location selection occurs in these flows).

New keys (proposed append-only, `testdata-append.json`; 13 keys, schema
per row; variant field always last and never empty so the `split(";")`
trailing-field trap cannot drop it):

- Scalar: `SVC01_02_CATEGORY_NAME`, `SVC01_03_CATEGORY_NAME`.
- Semicolon payload `category;name;subtitle;description;icon;duration(+variant)`:
  `SVC01_04_CREATE_SERVICE_DATA`,
  `SVC01_05_CONSULTATION_MODE_VISIT`, `SVC01_06_CONSULTATION_MODE_PHONE`,
  `SVC01_07_CONSULTATION_MODE_VIDEO`, `SVC01_08_CONSULTATION_MODE_ALL`
  (field 6 is `Visit|Video|Phone`, `|`-separated inside the field),
  `SVC01_09_BOOKING_ROUTE_MY_USUAL_PROVIDER`,
  `SVC01_10_BOOKING_ROUTE_BY_PROVIDER`,
  `SVC01_11_BOOKING_ROUTE_EARLIEST_AVAILABLE`,
  `SVC01_12_BOOKING_ROUTE_BY_LOCATION`,
  `SVC01_13_BOOKING_ROUTE_USUAL_LOCATION`.

Values are automation-owned synthetic labels proposed for UAT only;
PROD/PREPROD left blank; every row `NOT_VERIFIED`. Consultation mode and
booking route labels are the literal values from the manual source rows;
the icon label (`heart`) and duration are placeholders pending live DOM
certification. The workbook was NOT edited (read-only openpyxl key listing
only; no credential values printed).

## Preconditions

Admin provider of the automation ALEX service-based practice (per source
rows). Background logs in with `&EMAIL&`/`&PASSWORD&` (admin provider
account). PP-SVC-01.02+ assume the Service Based Appointments toggle is
enabled — satisfied by running .01 first in the same authorized run or by
the practice's standing configuration (assertion at the navigation step:
the Configure Services entry/page is only reachable when enabled).

## Mutation scope (live boundary)

Authorized writes (authored, not executed): enable the Service Based
Appointments toggle (idempotent — only clicked when not enabled), add two
automation-owned service categories, and create nine automation-owned
services with their configuration (PP-SVC-01.04–.13 each create their own
fixture so no scenario depends on another's mutation). All identifiers are
`Automation_SVC01_*`. No disable/cleanup step is authored (no destructive
action in the source rows); reverting the toggle or deleting fixtures is out
of scope. Execution is permitted only against the automation practice in an
authorized run — never against a shared/deployed practice.

## Locator evidence

No live session/recording exists (login blocked by two-step verification;
no Selenium MCP session used). All locators are **convention-based,
pending live certification**: they mirror verified conventions of
`SetupServicesPage` / `AppointmentSettingPage` / `PracticeDirectoryPage`
(`@formcontrolname` inputs/mat-selects/mat-radio-groups, option span
template `(//span[contains(text(),'NAME')])[1]`, exact-text entries
`//span[normalize-space()='NAME']`, Save span, `Changes Saved
Successfully` toast, `mat-progress-spinner` waits). `@FindAll` alternatives
are used for the toggle, category-name input, visible-to-patients control,
Add Service button, subtitle/icon/duration controls — the uncertainty
convention already established by `SetupServicesPage` /
`PracticeDirectoryPage`. No absolute/positional XPath beyond the one
verified `[1]` option-span template. Service/category cards are located by
exact unique test-owned name, then a nearest card-like container
(`mat-card` → `card`-classed div → nearest div) is read back for persisted
values. PP-SVC-01.03's visible-to-patients persistence check (checked
control + "visible" marker text in the category container) is the weakest
assertion and is explicitly pending live certification.

## Output map

| Testcase | Scenario / tag | Steps → page | Files |
|---|---|---|---|
| PP-SVC-01.01 | Scenario `@PP_SVC_01_01` | toggle+save / Configure Services nav → `enableServiceBasedAppointmentsAndSave`, `clickConfigureServices`, `verifyConfigureServicesPage` | feature, page, bindings (navigation, toggle, Configure-Services-click) |
| PP-SVC-01.02 | `@PP_SVC_01_02` | add category → `addServiceCategory`, `verifyServiceCategorySaved` | feature, page, bindings (add category, verify category) |
| PP-SVC-01.03 | `@PP_SVC_01_03` | category visible-to-patients → `addServiceCategoryVisibleToPatients`, `verifyServiceCategoryVisibleToPatients` | feature, page, bindings (add visible category, verify visible category) |
| PP-SVC-01.04 | `@PP_SVC_01_04` | create service → `createServiceWithDetails`, `verifyServiceDetailsSaved` | feature, page, bindings (create service, verify service) |
| PP-SVC-01.05–.08 | Scenario Outline, Examples blocks tagged `@PP_SVC_01_05`…`@PP_SVC_01_08` | create service with consultation mode → `createServiceWithConsultationMode`, `verifyServiceConsultationModeSaved` | feature, page, bindings (create with mode, verify mode) |
| PP-SVC-01.09–.13 | Scenario Outline, Examples blocks tagged `@PP_SVC_01_09`…`@PP_SVC_01_13` | create service with booking route → `createServiceWithBookingRoute`, `verifyServiceBookingRouteSaved` | feature, page, bindings (create with route, verify route) |

Authored files (all NEW; no shared or sibling-batch file edited):

- `src/test/resources/Happy_Path_Provider_Web/Configure_Services.feature`
- `src/test/java/Happy_Path_Provider_Web/pages/ConfigureServicesPage.java`
- `src/test/java/Happy_Path_Provider_Web/cukes/ConfigureServicesCukes.java`
- `docs/migration/batches/svc01a/integrations.md` (15 exact Java snippets: 1 container field + 1 `initPages()` registration + 13 bindings, plus testdata/`ProviderHomePage` notes)
- `docs/migration/batches/svc01a/testdata-append.json`
- `docs/migration/batches/svc01a/REPORT.md`

Binding count: 13 proposed new bindings (annotation + body each, in
`integrations.md`); runner glue `{"Happy_Path_Provider_Web",
"Happy_Path_Patient_Web_and_MR"}`; runner tag `@CONFIGURE_SERVICES`;
plugins `html:reports/WEB/configure-services.html`,
`json:reports/WEB/configure-services.json`,
`rerun:target/configure-services-failed.txt` + the standard
ExtentCucumberAdapter used by the sibling runners.

Slash rule: no new binding text contains a literal `/` (checked; no
escaping needed). Should any wording be edited during integration, re-check.

## Validation

| Check | Result |
|---|---|
| Static review (feature syntax, tag/Examples alignment, binding parameter counts vs Examples columns, data-key/`getListOfValue` index contracts) | performed at authoring; passed by inspection |
| `mvn -DskipTests test-compile` (repo baseline `89a3650` + authored files) | **passed** (BUILD SUCCESS, 102 test sources compiled, incl. `ConfigureServicesPage`, `ConfigureServicesCukes`) |
| Binding dry run (`-Dcucumber.execution.dry-run=true`) | **not_run** — requires the commander to apply the container registration + bindings first (shared files are proposal-only for this batch); run `ConfigureServicesCukes` and confirm 13 scenarios selected (4 standalone scenarios + 4 consultation-mode Examples rows + 5 booking-route Examples rows) and every step resolved |
| Live recording / Java execution | **not_run** — no authorized live session; convention-based locators pending live certification |

Dry-run note for the commander: the runner's `tags = "@CONFIGURE_SERVICES"`
selects the feature; expected scenario count is 13 case rows (4 standalone
scenarios + 4 consultation-mode Examples rows + 5 booking-route Examples
rows).

## Result

**authored** (compile_passed on the authored tree; bindings_passed and
execution_pending are commander-side). No git commits made by this batch.
