# svc01b — Configure Services (service-based appointments) migration report

Batch: svc01b. Scenarios: PP-SVC-01.14 – PP-SVC-01.26 (13 cases).
Authored by the svc01b subagent on 2026-12-03; integration, commits and
live validation belong to the commander.

## Source

| Field | Value |
|---|---|
| Workbook | `config/excel/MMH_Provider_Portal_Happy_Path_Checklist_V9_3_2_FINAL.xlsx` |
| Sheet | `Happy Path Checklist` |
| Rows | 163–175 |
| IDs | PP-SVC-01.14 … PP-SVC-01.26 |
| Embedded rows | `docs/migration/batches/svc01b/assignment.json` (read first, all 13 rows traced; no steps or expected results invented beyond them) |
| Stage / Module | 8. Service-Based Appointments / Configure Services |
| Priority / Channel / Baseline | P1, Web, "Verified – Team" (manual baseline; not execution evidence) |

## Scope

All 13 variants: service fees registered/casual/weekend/after-hours
(.14); Enable Favourite Service (.15); service & category drag and drop
(.16); Clone Service (.17); Edit Service & category (.18); Delete service
(.19); Delete category (.20 — precondition "no service under category"
satisfied by creating an empty category fixture inside the scenario);
Copy Pricing (.21); Slot based duration (.22); Minutes duration (.23);
Service providers (.24); Service locations (.25); Enable service (.26).

Coverage decision (same as svc01a, recorded not dropped): every source
row's final step is the patient-side "Book Appointment → Services tab"
check with a patient-side expected result and patient link HP-APT-06;
that leg is owned by batch svc02 (`Service_Booking_E2E`). These
scenarios assert the provider-side persisted configuration: save/update
toast plus a re-read of the configured state (fee input values,
favourite/enable toggle state, rendered entry order, clone presence,
edited name/details, deleted-entry absence, populated fees after copy,
selected duration type, checked provider/location checkboxes).
For PP-SVC-01.24, "a provider with the same HPI under several SPC codes
is listed once" is asserted as far as provider-side data allows: the
page refuses to select/verify a provider option that does not appear
exactly once in the list. The HPI/SPC semantics themselves require
known practice fixture data and remain a live-certification item.

## Baseline

| Field | Value |
|---|---|
| Branch | `AICode` (local checkout `C:\Users\msaran\dev\testing_suite\Seleinum4`) |
| HEAD at authoring | `d8ea4c8` |
| Working tree | tracked tree clean before this batch; pre-existing untracked: `opencode.jsonc`, `reports/…`, `target/` (preserved) |
| Commits by this batch | none (per assignment; commander validates and commits) |

Files modified by this batch (append-only, tracked files now dirty):
`Configure_Services.feature`, `ConfigureServicesPage.java`; new files:
`docs/migration/batches/svc01b/{integrations.md, testdata-append.json,
REPORT.md}`. No shared file (`ProviderWebSteps.java`,
`ProviderPageContainer.java`, `ProviderHomePage.java`), workbook, other
feature/page/runner was edited; the runner `ConfigureServicesCukes` was
not touched.

Concurrent-batch note: during authoring, sibling batches (msg04, com01,
sehr03) were also writing in this same checkout —
`ProviderWebSteps.java`, `ProviderPageContainer.java` and
`ProviderMessagesPage.java` are dirty with their in-flight changes, and
sibling-owned files/features/runners appeared untracked. svc01b authored
only the files listed above and touched none of those. The
`test-compile` pass below therefore compiled the combined in-flight
tree (including sibling changes) and succeeded; the commander must merge
the 27 `integrations.md` bindings against the current
`ProviderWebSteps.java` content and re-check for duplicate binding texts
introduced by sibling batches.

## Reuse map

| Need | Reused artifact | Status |
|---|---|---|
| Background provider login | existing binding `As a user Iam on Provider login and I enter {string} and {string} for Provider` | reused, no change |
| Configure Services navigation | existing svc01a binding `As a Provider I am on HomePage and navigate to Configure Services page` (`ProviderHomePage.navigateToProviderHomepage()` + `clickSecureMessaging()` + `clickAppointmentSetting()` + `configureServicesPage.clickConfigureServices()/verifyConfigureServicesPage()`) | reused, no change |
| Category fixture creation | existing svc01a binding `I add the service category {string}` → `addServiceCategory` | reused, no change |
| Service fixture creation | existing svc01a binding `I create the service with the details {string}` → `createServiceWithDetails` (verified to consume only payload fields 0..5 of the extended `SVC01_XX_SERVICE_DATA` keys) | reused, no change |
| Renamed-category verification (.18) | existing svc01a binding `I should see the service category {string} saved on the Configure Services page` → `verifyServiceCategorySaved` | reused, no change |
| Page internals | svc01a helpers on the same page: `findEntryByName` (exact-match), `findNearestContainer`, `verifyServiceDisplayed`, `clickSaveAndVerifySavedPopup`, `strDropdownOption`, `strEntryByName`, spinner/toast conventions | reused, no change |
| BasePage helpers (signatures verified) | `dragAndDrop(WebElement, WebElement)` (exists, used for .16), `waitForElement(WebElement)`, `waitForElementFewSeconds(By)`, `waitForElementDisappear(WebDriver, By)`, `jsClick`, `jsScrollIntoView`, `enterValue`, `verifyElement`, `notVerifyElement(By)`, `isElementDisplayed` | reused, no change |
| Delete-guard convention | `PracticeDirectoryPage` exact-match row guard (`matchingRows.size() != 1` → refuse before the destructive click) | convention mirrored in `guardExactlyOneEntry` |
| Delete-confirm convention | `AppointmentReasonPage` delete popup + `//span[contains(text(),'Yes')]` confirm | convention mirrored (`mat-dialog-container` + Yes/Delete/Confirm alternatives) |
| Existing scenarios/bindings with Favourite/clone/drag/pricing/duration texts | grepped across both runner glue packages — none found | verified non-reuse |

New: 27 bindings proposed in `integrations.md` (all in
`ProviderWebSteps.java`, container registration already present from
svc01a).

## Data map

Worksheet `Happy_Path_Provider_Web` (KEY/UAT/PROD/PREPROD; read-only
openpyxl key listing only, no credential values printed — 156 existing
keys confirmed, none named `SVC01_14_*`…`SVC01_26_*`). Existing keys
reused: `EMAIL` (row 3), `PASSWORD` (row 4). Existing keys whose UAT
values are proposed to be COPIED into new payload fields at append time
(entity/role/environment match, values not printed here): `LOCATION`
(row 189) → `.21` pricing source name, `.24` location, `.25` locations;
`AUTOMATION_PRACTICE1_DOCTOR_NAMES` (row 119) → `.24` provider names
(joined with `|`). Keys deliberately NOT reused as data: none applicable
beyond svc01a's exclusions.

New keys (proposed append-only, `testdata-append.json`; 29 keys):

- Scalars (category fixture names): `SVC01_14_CATEGORY_NAME`,
  `SVC01_15_CATEGORY_NAME`, `SVC01_16_CATEGORY_1_NAME`,
  `SVC01_16_CATEGORY_2_NAME`, `SVC01_17_CATEGORY_NAME`,
  `SVC01_18_CATEGORY_NAME`, `SVC01_18_CATEGORY_NEW_NAME`,
  `SVC01_19_CATEGORY_NAME`, `SVC01_20_CATEGORY_NAME`,
  `SVC01_21_CATEGORY_NAME`, `SVC01_22_CATEGORY_NAME`,
  `SVC01_23_CATEGORY_NAME`, `SVC01_24_CATEGORY_NAME`,
  `SVC01_25_CATEGORY_NAME`, `SVC01_26_CATEGORY_NAME`.
- Extended create payloads (`0 category; 1 service name; 2 subtitle;
  3 description; 4 icon; 5 duration` + documented suffix fields):
  `SVC01_14_SERVICE_DATA` (+6..9 registered/casual/weekend/after-hours
  fees), `SVC01_15_SERVICE_DATA`, `SVC01_16_SERVICE_1_DATA`,
  `SVC01_16_SERVICE_2_DATA`, `SVC01_17_SERVICE_DATA`,
  `SVC01_18_CREATE_SERVICE_DATA`, `SVC01_19_SERVICE_DATA`,
  `SVC01_21_SERVICE_DATA` (+6 source type, +7 source name, +8 optional
  expected fee), `SVC01_22_SERVICE_DATA` (+6 Slot, +7 optional slot
  size), `SVC01_23_SERVICE_DATA` (+6 Minutes),
  `SVC01_24_SERVICE_DATA` (+6 location, +7 '|'-separated providers),
  `SVC01_25_SERVICE_DATA` (+6 '|'-separated locations),
  `SVC01_26_SERVICE_DATA`.
- Edit payload (own schema `0 new service name; 1 new subtitle;
  2 new description; 3 new icon; 4 new duration`):
  `SVC01_18_EDIT_SERVICE_DATA`.

Cross-key constraints (documented per row in `testdata-append.json`):
field 0 of every service payload equals its testcase's category scalar
(`.16`: field 0 of BOTH service payloads equals
`SVC01_16_CATEGORY_1_NAME`, so the service drag reorders within one
category). Values are automation-owned synthetic labels proposed for
UAT only; PROD/PREPROD blank; every row `NOT_VERIFIED`; fee amounts
(50/40/45/55), icon (`heart`/`star`) and duration placeholders pending
live certification, like the svc01a baseline. The workbook was NOT
edited by this batch.

## Preconditions

Admin provider of the automation ALEX service-based practice (source
rows); Background logs in with `&EMAIL&`/`&PASSWORD&`. The Service
Based Appointments toggle must be enabled and the Configure Services
page reachable (asserted by the reused navigation binding). `.21`
additionally assumes the source location carries pre-configured fees
(source row precondition 2) — unverifiable without live data and noted
as a blocker below. `.24` assumes the named providers are mapped to the
named location in the automation practice.

## Mutation scope (live boundary)

Authorized writes (authored, NOT executed): each scenario adds its own
automation-owned category and creates its own automation-owned service
fixture (`Automation_SVC01_*`), then performs its source-row mutation:
set four service fees (.14), enable Favourite (.15), reorder entries by
drag (.16), create a clone (.17), rename + update service and category
(.18), enable the service (.26), select duration type
Slot/Minutes (.22/.23), copy pricing from the practice location (.21),
select providers (.24) and locations (.25). Destructive actions (.19,
.20) target only automation-owned unique names created inside the same
scenario and run the exact-match guard (`guardExactlyOneEntry`) BEFORE
any delete click — the page refuses (returns false with a
`IllegalStateException` trace) when the target is missing or ambiguous;
`.20` is net-zero (category created and deleted within the scenario).
Excluded: no disabling/cleanup of other scenarios' fixtures, no toggle
revert, no patient-side writes. Every step mutates live practice
configuration, so execution is permitted only against the automation
practice in an authorized run — never a shared/deployed practice.

Re-run caveat (precise blocker): fixture names are static workbook
values (the `_RANDOM` suffix is only supported by `getValue`, not by
`getListOfValue`, so payloads cannot self-unique). A second authorized
run in an environment where `.14`–`.18`, `.21`–`.26` fixtures persist
may fail on duplicate-category/name validation; the portal's duplicate
behavior is unknown pending live certification. Remedies (commander
decision): accept one-shot execution, delete `Automation_SVC01_*`
fixtures between runs, or extend `TestDataUtil` list resolution with a
random suffix in a separate approved change.

## Locator evidence

No live session/recording exists (no Selenium MCP session; login
two-step verification). All svc01b locators are **convention-based,
pending live certification**, mirroring the verified conventions of
`SetupServicesPage` / `AppointmentSettingPage` /
`AppointmentReasonPage` / `PracticeDirectoryPage`: `@formcontrolname`
inputs/mat-selects/mat-radio-groups/mat-checkboxes/mat-slide-toggles,
option span template `(//span[contains(text(),'NAME')])[1]`, exact-text
entries `//span[normalize-space()='NAME']`, `@FindAll` alternatives for
uncertain controls, Save span and success toasts
(`Saved/Added/Updated/Deleted Successfully` variants),
`mat-progress-spinner` waits, `@mattooltip` row action icons, and the
`PracticeDirectoryPage` exact-match row guard. Dynamic row controls
(drag handle `cdkDragHandle`/drag-classed mat-icon, edit/clone/delete
icons) are resolved from the entry's nearest card-like container with
code-side alternative XPath unions — the same uncertainty convention as
the page's `@FindAll` sets. Weakest assertions, explicitly pending live
certification: (a) clicking a service entry opens an editable form
(`openServiceForEdit` waits for the `ServiceName` input); (b) the clone
entry is identified by contains-text with the source name minus the
exact source match (portal clone naming unknown); (c) the
`.16` position verification compares rendered Y/X coordinates after
`dragAndDrop`; (d) `Location & Provider`/`Pricing` tab spans; (e) the
`.21` fee-populated check when no explicit expected fee is provided.
No absolute/positional XPath beyond the one verified `[1]` option-span
template.

## Output map

| Testcase | Scenario / tag | Steps → page methods | Bindings |
|---|---|---|---|
| PP-SVC-01.14 | `@PP_SVC_01_14` | add category + create service (reused) → `configureServiceFees`, `verifyServiceFeesSaved` | 2 new |
| PP-SVC-01.15 | `@PP_SVC_01_15` | reused fixtures → `enableFavouriteService`, `verifyFavouriteServiceEnabled` | 2 new |
| PP-SVC-01.16 | `@PP_SVC_01_16` | reused fixtures ×2 → `dragServiceAbove`, `dragCategoryAbove`, `verifyServiceDisplayedAbove`, `verifyCategoryDisplayedAbove` | 4 new |
| PP-SVC-01.17 | `@PP_SVC_01_17` | reused fixtures → `cloneService`, `verifyClonedServiceSaved` | 2 new |
| PP-SVC-01.18 | `@PP_SVC_01_18` | reused fixtures → `editServiceDetails`, `verifyServiceEditSaved`, `editServiceCategory`; renamed-category verify reuses the svc01a category-saved binding | 3 new |
| PP-SVC-01.19 | `@PP_SVC_01_19` | reused fixtures → `deleteService`, `verifyServiceNotDisplayed` | 2 new |
| PP-SVC-01.20 | `@PP_SVC_01_20` | add category (reused) → `deleteServiceCategory`, `verifyServiceCategoryNotDisplayed` | 2 new |
| PP-SVC-01.21 | `@PP_SVC_01_21` | reused fixtures → `copyServicePricing`, `verifyCopiedPricingSaved` | 2 new |
| PP-SVC-01.22 | `@PP_SVC_01_22` (Examples row of the .22/.23 outline) | reused fixtures → `configureServiceDurationType`, `verifyServiceDurationTypeSaved` | 2 new (shared) |
| PP-SVC-01.23 | `@PP_SVC_01_23` (Examples row of the same outline) | same methods, Minutes variant | 0 additional |
| PP-SVC-01.24 | `@PP_SVC_01_24` | reused fixtures → `selectServiceProviders`, `verifyServiceProvidersSaved` | 2 new |
| PP-SVC-01.25 | `@PP_SVC_01_25` | reused fixtures → `selectServiceLocations`, `verifyServiceLocationsSaved` | 2 new |
| PP-SVC-01.26 | `@PP_SVC_01_26` | reused fixtures → `enableService`, `verifyServiceEnabled` | 2 new |

Scenario Outline use: only `.22`/`.23` share one outline (identical
behavior and provider-side expected result, only the duration type value
differs); every other case is a standalone scenario. Authored files:

- `src/test/resources/Happy_Path_Provider_Web/Configure_Services.feature` — 13 cases appended (11 scenarios + 1 outline with 2 tagged Examples rows); svc01a scenarios untouched
- `src/test/java/Happy_Path_Provider_Web/pages/ConfigureServicesPage.java` — 27 public methods + locator/helper additions appended; all svc01a methods intact
- `docs/migration/batches/svc01b/integrations.md` — 27 exact bindings for `ProviderWebSteps.java` (0 `@Given`, 14 `@When`, 13 `@Then`); no container/home-page changes needed
- `docs/migration/batches/svc01b/testdata-append.json` — 29 proposed append-only rows
- `docs/migration/batches/svc01b/REPORT.md` — this record

Runner: unchanged `ConfigureServicesCukes` (`@CONFIGURE_SERVICES` on the
whole feature). Expected dry-run selection after integration: **26
scenarios** (13 svc01a + 13 svc01b case rows) with every step resolved.

Slash rule (fact f119): no new binding text contains a literal `/`
(checked all 27 annotations); no `\\/` escaping needed. Re-check after
any wording edit during integration.

## Validation

| Check | Result |
|---|---|
| Static review (feature syntax, tag/Examples alignment, binding parameter counts, payload index contracts vs `getListOfValue` field counts, duplicate-binding grep across both glue packages) | performed at authoring; passed by inspection |
| `mvn -DskipTests test-compile` (repo baseline `d8ea4c8` + svc01b appends) | **passed** (BUILD SUCCESS, 107 test sources compiled, incl. the appended `ConfigureServicesPage`) |
| Binding dry run (`-Drunner=ConfigureServicesCukes -Dcucumber.execution.dry-run=true`) | **not_run** — requires the commander to apply the 27 `ProviderWebSteps.java` bindings first (shared files are proposal-only for this batch); expected selection 26 scenarios, every step resolved |
| Live recording / Java execution | **not_run** — no authorized live session; all locators convention-based pending live certification |

## Result

**authored** (compile_passed on the authored tree; bindings_passed,
workbook append and execution are commander-side). No git commits made
by this batch.
