# svc02 — Service Booking End to End (service-based appointments) migration report

Batch: svc02. Scenarios: PP-SVC-02.01, PP-SVC-02.02, PP-SVC-02.03 (3 cases).
Authored by the svc02 subagent on 2026-12-03; integration, workbook append,
commits and live validation belong to the commander.

## Source

| Field | Value |
|---|---|
| Workbook | `config/excel/MMH_Provider_Portal_Happy_Path_Checklist_V9_3_2_FINAL.xlsx` |
| Sheet | `Happy Path Checklist` |
| Rows | 176–178 |
| IDs | PP-SVC-02.01 … PP-SVC-02.03 |
| Embedded rows | `docs/migration/batches/svc02/assignment.json` (read first, all 3 rows traced; no steps or expected results invented beyond them) |
| Stage / Module | 8. Service-Based Appointments / Configure Services |
| Priority / Channel / Baseline | P1, Web, "Verified – Team" (manual baseline; not execution evidence) |

## Scope

All 3 variants of "Service booking end to end": favourite service (.01),
categorised service (.02), service without category (.03). Each source row's
steps are 1. Patient: Book Appointment → Services tab; 2. Select <variant>
service → route → slot → Confirm; 3. Provider: My Appointments → search;
expected result: "Booking created and visible in MMH and PMS" (integration
ALEX, PMS, Patient Portal; patient link HP-APT-06).

Coverage delivered — the deferred leg: this batch IS the patient-side
"Book Appointment → Services tab" verification that svc01a/svc01b deferred
(recorded in the `Configure_Services.feature` header and both batch
reports). Each scenario additionally re-creates its own automation-owned
service fixture through the committed svc01 bindings so no scenario depends
on another batch's mutation, then delivers the full three-leg chain:
provider-side configuration assertion, patient-side Services-tab booking
with confirmation, and provider-side My Appointments grid search of the
created booking.

Per-variant expected-result mapping (the variants differ by service type;
each assertion reflects its row):
- .01 favourite — provider: Favourite Service toggle enabled; patient: the
  favourite service appears on the favourites/patient-visible surface of
  the Services tab (`verifyFavouriteServiceDisplayed` asserts a Favourite
  heading + the exact service entry) and is selected.
- .02 categorised — patient: the category entry is selected first, then the
  service under it (`selectServiceCategoryEntry` → `selectServiceEntryByName`).
- .03 uncategorised — provider: the service is created with NO category
  (`createServiceWithoutCategory`, proposed append); patient: the service is
  displayed and selected directly on the Services tab without any category
  grouping step (`verifyServiceDisplayedOnServicesTab` →
  `selectServiceEntryByName`).
- All: booking confirmed on the patient portal (details popup, terms +
  Pay at Health Centre confirm, future-tab card) and found in the provider
  My Appointments grid search = "visible in MMH and PMS".

## Baseline

| Field | Value |
|---|---|
| Branch | `AICode` (local checkout `C:\Users\msaran\dev\testing_suite\Seleinum4`) |
| HEAD at authoring | `d944441` |
| Working tree | pre-existing dirty (sibling batches in flight): `ProviderWebSteps.java`, `ProviderPageContainer.java`, `ProviderMessagesPage.java` modified by siblings; many sibling-owned files untracked (preserved) |
| `AppointmentsPage.java` before this batch | tracked and clean — exclusively assigned to svc02 for appends in this wave |
| Commits by this batch | none (per assignment; commander validates and commits) |

Files authored/appended by this batch (no shared or sibling-batch file
edited): `src/test/java/Happy_Path_Patient_Web_and_MR/pages/AppointmentsPage.java`
(append-only), new `src/test/resources/Happy_Path_Provider_Web/Service_Booking_E2E.feature`,
new `src/test/java/Happy_Path_Provider_Web/cukes/ServiceBookingE2ECukes.java`,
new `docs/migration/batches/svc02/{integrations.md, testdata-append.json,
REPORT.md}`. The workbook was NOT edited (read-only openpyxl inspection of
non-credential keys only: schemas of `BOOK_VISIT_APPOINTMENT`,
`VISIT_APPOINTMENT_DETAILS`, `MY_APPOINTMENT_DETAILS`, `FUTURE_DATE`,
`HEALTH_CENTRE`, `LOCATION`, `AUTOMATION_PRACTICE1_DOCTOR_NAMES`,
`PATIENT_USER_LOGIN` and the patient-worksheet ALEX booking keys; no
credential values printed).

## Reuse map

| Need | Reused artifact | Status |
|---|---|---|
| Background provider login | `As a user Iam on Provider login and I enter {string} and {string} for Provider` (`ProviderWebSteps`) | reused, no change |
| Patient login mid-scenario | `As a user Iam on Patient login page and I enter {string} and {string} for Patient` (`ProviderWebSteps` ~line 155) — the committed Notice_Board/Practice_Directory_10 pattern (patient portal opens in a second browser window; `focusWindow` is 1-based so the provider stays window 1) | reused, no change |
| Provider-side service fixture (category visible to patients, create, enable, favourite) | committed svc01a/svc01b bindings: `As a Provider I am on HomePage and navigate to Configure Services page`, `I add the service category {string} and set it visible to patients`, `I create the service with the details {string}`, `I enable the Favourite Service toggle for the service {string}`, `I should see the Favourite Service enabled for the service {string}`, `I enable the service {string}`, `I should see the service {string} enabled on the Configure Services page`, `I should see the service created with the details {string} on the Configure Services page` | reused, no change |
| Patient home + Book Appointment navigation | `As a user I am on Patient HomePage`, `I navigate to the {string} page` (patient `WebSteps`, literal `Book Appointment` as in the verified Alex feature usage) | reused, no change |
| V3 booking chain internals | patient `AppointmentsPage` verified methods: `VerifyV3BookAppointmentPage`, `selectAlexAppointmentIsFor`, `selectReasonForBooking`, `selectAdditional`, `ClickContinueButton`, `FindProviders`, `declineCovidPreScreeningPopupALEX`, `VerifyLocationNames`, `VerifyDoctorNames`, `selectFutureDateOnCalenderAlex`, `selectTypeOfAppointment`, `selectAvialableSlotDateTimeAlex` (sets the static `strSlotDate` reused by the later grid assertion), Services-tab spans `verifyServiceText`/`verifysearchforanappointmenttext`, entry template convention `elmntServiceCategory` (`//div[text()='…']`) | reused, no change |
| Booking confirmation leg | `I click confirm button`, `I should see details of created Alex appointment {string} {string}`, `I accept the terms & conditions and confirm my Alex Appointment booking` (terms + Pay at Health Centre + confirmed popup + GO TO APPOINTMENTS), `I should see booked Flexible Slot appointment displayed under the future tab {string}` — exactly the verified chain of `Alex_Happy_Path_Web_and_MR/2_MMH_Service_Based_Alex_Appointments.feature` scenario S1 | reused, no change |
| Provider My Appointments leg | `As a Provider I am on HomePage and navigate to My Appointment page` (`MyAppointmentPage.navigateToProviderHomepage` switches back to the provider window and handles the session-expiry popup), `I should see View Appointments details in My appointments grid based on the search {string}` (health centre/location/date-range filters + patient search + `VerifyMyAppointmentTableData` grid-row assertion on date+slot+fee+patient+provider+reason+payment; `strSlotDate` is `public static` so it carries from the patient leg) | reused, no change |
| Runner/feature structure | `PracticeDirectoryCukes` structure; feature/tag/Background conventions of `Configure_Services.feature` and `Notice_Board.feature` | structure mirrored |
| BasePage helpers (signatures verified) | `waitForElement(WebElement)`, `waitForElementFewSeconds(By)`, `waitForElementDisappear(WebDriver, By)`, `jsClick`, `jsScrollIntoView`, `verifyElement`, `enterValue` | reused, no change |

New (not found in either glue package after grep; proposed in
`integrations.md`): 3 patient-side full-chain booking bindings (one per
variant), 1 provider-side category-less create binding (+1 proposed
`createServiceWithoutCategory` method for the committed
`ConfigureServicesPage`), and 6 new patient `AppointmentsPage` methods +
2 locator additions (applied by this batch, append-only):
`verifyServicesTabDisplayed`, `verifyFavouriteServiceDisplayed`,
`verifyServiceDisplayedOnServicesTab`, `selectServiceCategoryEntry`,
`selectServiceEntryByName`, `selectBookingRoute`; locators
`elmntFavouriteServicesHeading` (@FindAll Favourite/Favorite span/h2/div
alternatives), `strServiceEntryByName` (exact-text div entry,
normalize-space variant of the verified `elmntServiceCategory`
convention).

Verified non-reuse (precise reasons):
- `I enter the Service Based Alex visit appointment details click My usual Doctor Flow {string}` — the closest existing chain, but its committed data contract is internally inconsistent: with its committed key `BOOK_SERVICE_BASED_ALEX_SLOT_VISIT_APPOINTMENT` (`Rainbow Medical Centre;Myself;A new issue;My usual provider;Test_Automation;Test_Auto;Rainbow Medical Centre Loc1;Dr.GP1;AFTER_THREE_DAYS;In-person;WheelChair`), field 8 `AFTER_THREE_DAYS` is consumed by `selectTypeOfAppointment` (clicks a span containing that text — cannot exist on the page), field 9 `In-person` is consumed by `selectAdditional`, and its date call falls back to today through the `DateUtil` default. Three clean sibling bindings with a documented 10-field index contract were proposed instead, reusing the same verified page methods.
- `I open the Services tab and click Add Service` (`ProviderWebSteps` ~line 2308) — Practice Directory "Services" module, a different business object.
- Patient Beta login bindings — superseded by the provider-glue patient login binding already used by committed provider-portal features.

## Data map

Worksheet `Happy_Path_Provider_Web` (KEY/UAT/PROD/PREPROD; the runner loads
only this worksheet via `-Dapp`, so the ALEX booking keys living in the
patient/New_Happy_Path/Alex worksheets are invisible and were NOT reused as
data). Existing keys reused: `EMAIL`, `PASSWORD` (provider Background and
patient login — committed Notice_Board pattern), `PATIENT_USER_LOGIN`,
`FUTURE_DATE`. Existing keys whose UAT values are copied into new payload
fields at append time via documented tokens (values not printed; same
automation-practice entity/role/environment): `LOCATION` (health centre
name), `HEALTH_CENTRE` field 1 (location name), `MY_APPOINTMENT_DETAILS`
field 4 (patient display name) and field 5 (usual provider).

New keys (proposed append-only, `testdata-append.json`; 17 keys, schema per
row; last field of every payload never empty so the `split(";")`
trailing-field trap cannot drop it):

- Scalars: `SVC02_01_CATEGORY_NAME`, `SVC02_02_CATEGORY_NAME`.
- Create payloads (committed svc01 schema `0 category; 1 service name;
  2 subtitle; 3 description; 4 icon; 5 duration`):
  `SVC02_01_SERVICE_DATA`, `SVC02_02_SERVICE_DATA` (field 0 = the scenario
  category scalar), `SVC02_03_SERVICE_DATA` (field 0 EMPTY by design —
  leading empty field survives `split(";")`).
- Booking payloads (10 fields, identical index contract across the three
  new bindings — see `integrations.md` section 3):
  `SVC02_01_BOOK_SERVICE_APPOINTMENT`,
  `SVC02_02_BOOK_SERVICE_APPOINTMENT`,
  `SVC02_03_BOOK_SERVICE_APPOINTMENT` (field 3 category is empty for .01/.03).
- Confirmation-popup details (3 fields: type; reason; duration):
  `SVC02_01/.02/.03_APPOINTMENT_DETAILS`.
- Future-tab summaries (4 fields: status; provider; date token;
  reason | additional): `SVC02_01/.02/.03_APPOINTMENT_SUMMARY`.
- Provider grid searches (9 fields, mirroring the verified
  `MY_APPOINTMENT_DETAILS` schema): `SVC02_01/.02/.03_MY_APPOINTMENT_SEARCH`.

Cross-key constraints (documented per row in `testdata-append.json`):
field 0 of each create payload equals its category scalar (.03: empty);
create field 1 equals booking field 4; create field 5 (duration 15) matches
details field 2 ("15 minutes"); booking field 8 / summary field 2 MUST stay
`AFTER_THREE_DAYS` because `VerifyMyAppointmentTableData` hardcodes the
`AFTER_THREE_DAYS` formatted date in its grid-row assertion (and the reused
from-date filter selects day-after-tomorrow internally, so +3 days falls
inside the searched range). Values are automation-owned synthetic labels
(`Automation_SVC02_*`) and portal business labels mirrored from the verified
booking keys (Myself / A new issue / WheelChair / My usual provider /
In-person / Approved / Pay at Health Centre); PROD/PREPROD blank; every row
`NOT_VERIFIED`. Known placeholder: search field 3 (fee `0`) — the services
carry no configured fees (no fee step exists in the source rows), so the
grid fee-cell text is unknown; workbook-value-only fix after live
certification, no code change.

## Preconditions

Admin provider of the automation ALEX service-based practice (Background
`&EMAIL&`/`&PASSWORD&`, per the committed svc01a/svc01b decision); the
Service Based Appointments toggle enabled so the Configure Services page and
the patient Services tab are reachable (asserted by the reused navigation
binding). The patient `&PATIENT_USER_LOGIN&` account is enrolled at the
automation practice health centre (verified against `MY_APPOINTMENT_DETAILS`/
`BOOK_VISIT_APPOINTMENT` consumers) so its V3 Book Appointment flow books at
the same practice whose services the scenario configures. The booking route
assumes the patient's usual provider is the provider named in the payload
field 7 (copied from the same verified key that pairs this patient with that
provider).

## Mutation scope (live boundary)

Authorized writes (authored, NOT executed): each scenario adds its own
automation-owned category (visible to patients) and service fixture, sets
the favourite (.01) and enabled toggles, and then creates a REAL
appointment booking for the automation patient — the booking is a live
mutation visible to the practice. Excluded: no fixture cleanup, no toggle
revert, no appointment cancellation (no destructive action in the source
rows); the created services, categories and the three booked appointments
persist in the environment after an authorized run. Execution is permitted
only against the automation practice in an authorized run — never a shared
or deployed practice. Re-run caveat (same as svc01b): fixture names are
static workbook values; a second run where `Automation_SVC02_*` fixtures
persist may fail on duplicate-name validation, and repeat bookings for the
same patient/day may hit per-day appointment limits — remedies are a
commander decision.

## Locator evidence

No live session/recording exists (no Selenium MCP session; login two-step
verification). Everything new is **convention-based, pending live
certification**:

- Patient Services-tab selections (new `AppointmentsPage` additions): exact
  div-text entries `//div[normalize-space()='NAME']` — normalize-space
  variant of the page's own verified `elmntServiceCategory`
  (`//div[text()='NAME']`) convention; the favourites heading uses @FindAll
  alternatives (Favourite/Favorite spellings, span/h2/div elements) — the
  page's established uncertainty convention. The Services tab itself is
  asserted through the existing verified `verifyServiceText`
  (`//span[text()=' Service ']`) and the post-category surface through the
  verified `verifysearchforanappointmenttext`
  (`//b[contains(text(),'search for an appointment')]`).
- The binding chain otherwise calls only verified methods of the page
  (V3 header, appointment-is-for span, reason autocomplete, additional
  input, Continue, provider card, location/doctor spans, Alex calendar,
  booking-type span, first slot chip, confirm popup, future-tab card).
- Provider-side category-less creation (proposed append): mirrors the
  committed `createService` body exactly minus the category mat-select
  interaction; save/toast/spinner/option-span conventions unchanged.
- Weakest assertions, explicitly pending live certification: (a) the
  favourites heading text/element and the service-entry element shape on
  the Services tab; (b) the exact V3 step order (service → route → provider
  → date → type → slot) — authored from the manual step order ("Select
  service → route → slot"), whereas the legacy Rainbow chain clicked the
  route before the category; (c) whether a service can really be saved
  without any category in the provider portal (source row says the variant
  exists); (d) the consultation-type label `In-person` on the type span;
  (e) the My Appointments fee-cell text for a fee-less service booking.
  No absolute/positional XPath introduced.

## Output map

| Testcase | Scenario / tag | Legs → methods | New bindings |
|---|---|---|---|
| PP-SVC-02.01 | `@PP_SVC_02_01` | provider fixture: category-visible + create + favourite-enable + enable (reused svc01 bindings, with favourite/enable verifications) → patient: `…selecting the favourite service on the Services tab…` (`verifyServicesTabDisplayed`, `verifyFavouriteServiceDisplayed`, `selectServiceEntryByName`, `selectBookingRoute` + reused chain methods) → confirm leg (reused) → provider: My Appointment nav + grid search (reused) | 1 patient |
| PP-SVC-02.02 | `@PP_SVC_02_02` | provider fixture: category-visible + create + enable → patient: `…selecting the service by category on the Services tab…` (`selectServiceCategoryEntry` then the same chain) → confirm leg → provider grid search | 1 patient |
| PP-SVC-02.03 | `@PP_SVC_02_03` | provider fixture: `I create the service without a category…` (`createServiceWithoutCategory` — proposed page append) + create verification (reused, consumes fields 1..5 only) + enable → patient: `…selecting the service without a category on the Services tab…` (`verifyServiceDisplayedOnServicesTab` then the same chain) → confirm leg → provider grid search | 1 patient + 1 provider |

Runner: new `ServiceBookingE2ECukes` — features
`src/test/resources/Happy_Path_Provider_Web/Service_Booking_E2E.feature`,
glue `{"Happy_Path_Provider_Web", "Happy_Path_Patient_Web_and_MR"}`, tags
`@SERVICE_BOOKING_E2E`, plugins
`html:reports/WEB/service-booking-e2e.html`,
`json:reports/WEB/service-booking-e2e.json`,
`rerun:target/service-booking-e2e-failed.txt` + the standard
ExtentCucumberAdapter. Expected dry-run selection after integration: **3
scenarios**, every step resolved.

Slash rule (fact f119): no new binding text contains a literal `/`
(checked all 4 proposed annotations); no `\/` escaping needed. Re-check
after any wording edit during integration.

Byte-for-byte reuse check: every reused step text in the feature was
compared against its binding annotation character-by-character, including
spaces before quoted parameters (e.g. `I should see details of created Alex
appointment {string} {string}` with single spaces between parameters;
`I navigate to the {string} page` with a space before the parameter) — the
Wave B `details"&KEY&"` trap was checked and not present.

## Validation

| Check | Result |
|---|---|
| Static review (feature syntax, tag alignment, binding parameter counts vs quoted data keys, 10-field booking payload index contract vs binding `get(n)` calls, duplicate-binding grep across both glue packages, slash check, byte-for-byte reused-text check) | performed at authoring; passed by inspection |
| `mvn -DskipTests test-compile` (repo baseline `d944441` + in-flight sibling changes + svc02 authored files) | **passed** (BUILD SUCCESS, 121 test sources compiled, incl. the appended `AppointmentsPage` and new `ServiceBookingE2ECukes`) |
| Binding dry run (`-Drunner=ServiceBookingE2ECukes -Dcucumber.execution.dry-run=true`) | **not_run** — requires the commander to apply the 4 proposed bindings (`ProviderWebSteps.java` + patient `WebSteps.java`) and the `ConfigureServicesPage.createServiceWithoutCategory` append first; expected selection 3 scenarios, every step resolved |
| Workbook append | **not_run** — commander-side; 17 proposed rows in `testdata-append.json` |
| Live recording / Java execution | **not_run** — no authorized live session; convention-based locators pending live certification |

## Result

**authored** (compile_passed on the authored tree; bindings_passed,
workbook append and execution are commander-side). No git commits made by
this batch.
