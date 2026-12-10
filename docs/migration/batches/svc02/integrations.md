# svc02 — proposed shared-file additions

Exact additions for the shared files owned by the commander (single writer).
Batch svc02 owns only the new `Service_Booking_E2E.feature`,
`ServiceBookingE2ECukes.java` and the appends to
`Happy_Path_Patient_Web_and_MR/pages/AppointmentsPage.java` (applied by this
batch, page exclusively assigned to svc02 for appends in this wave); nothing
below is applied by the batch.

Slash rule (fact f119): no new binding text below contains a literal `/`,
so no `\/` escaping is needed. Re-check after any wording edit during
integration. Every REUSED step text in `Service_Booking_E2E.feature` was
verified byte-for-byte against its binding annotation (spaces before
quoted parameters included).

## 1. `ProviderPageContainer.java`

No additions required — `configureServicesPage` (committed svc01a) and
`appointmentsPage` (patient `AppointmentsPage`, line 29/106) are already
registered.

## 2. `ProviderWebSteps.java` — 1 new binding

Append after the committed svc01b "Configure Services … PP-SVC-01.14-.26"
block. Follows the existing class style (constructor-injected
`providerPageContainer`, `TestDataUtil` resolution at the step boundary,
`Assert.assertTrue` on page-method booleans).

```java
    // ------------------------------------------------------------------
    // Configure Services (service-based appointments), PP-SVC-02.03,
    // batch svc02. Convention-based; pending live certification.
    // ------------------------------------------------------------------

    @When("I create the service without a category with the details {string}")
    public void iCreateTheServiceWithoutACategoryWithTheDetails(String strServiceData) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strServiceData);
        System.out.println("Configure Services category-less service details >>> :: " + lstDetails);
        Assert.assertTrue(providerPageContainer.configureServicesPage.createServiceWithoutCategory(lstDetails));
    }
```

Index contract: `&SVC02_03_SERVICE_DATA&` keeps the committed svc01 create
payload schema (`0 category; 1 service name; 2 subtitle; 3 description;
4 icon; 5 duration`) with field 0 EMPTY — the category mat-select is left
untouched so the service saves category-less (see section 4). The reused
verification binding `I should see the service created with the details
{string} on the Configure Services page` (`verifyServiceDetailsSaved`)
consumes only fields 1..5 and works unchanged for the category-less
payload.

## 3. Patient `WebSteps.java` (`Happy_Path_Patient_Web_and_MR.stepDefinitions`) — 3 new bindings

Append after the existing
`I enter the Service Based Alex visit appointment details click My usual Doctor Flow {string}`
binding (line ~6252). Follows the existing full-chain binding style of that
file: BROWSER execution-type guard, `demoPageContainer` page access,
`TestDataUtil` resolution at the step boundary, `Assert.assertTrue` on
page-method booleans.

PAYLOAD SCHEMA of every `&SVC02_XX_BOOK_SERVICE_APPOINTMENT&` key
(`getListOfValue` semicolon list, 10 fields; indices fixed and identical
across the three bindings):

| Index | Field | Value source |
|---|---|---|
| 0 | appointment is for | `Myself` (Alex V3 convention) |
| 1 | reason for booking | `A new issue` |
| 2 | additional requirements | `WheelChair` |
| 3 | service category | empty for .01/.03; `.02`: must equal `SVC02_02_CATEGORY_NAME` |
| 4 | service name | must equal field 1 of the same scenario's `SVC02_XX_SERVICE_DATA` |
| 5 | booking route option | `My usual provider` (label as displayed) |
| 6 | location name | automation practice location |
| 7 | provider name | automation practice provider (usual provider) |
| 8 | future date token | `AFTER_THREE_DAYS` (DateUtil token; see REPORT for the alignment constraint with the provider grid search) |
| 9 | consultation type option | `In-person` (label as displayed) |

```java
    // ------------------------------------------------------------------
    // Service-based booking on the patient Book Appointment -> Services
    // tab, PP-SVC-02.01-.03, batch svc02. Chain mirrors the verified
    // Service-Based Alex flow (VerifyV3BookAppointmentPage -> appointment
    // is for -> reason -> additional -> Continue -> Services tab), with
    // the variant-specific service selection of each source row.
    // Convention-based additions; pending live certification.
    // ------------------------------------------------------------------

    @And("I enter the Service Based appointment details selecting the favourite service on the Services tab {string}")
    public void iEnterTheServiceBasedAppointmentDetailsSelectingTheFavouriteService(String strBookingDetails) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strBookingDetails);
            Assert.assertTrue(demoPageContainer.appointmentsPage.VerifyV3BookAppointmentPage());
            Assert.assertTrue(demoPageContainer.appointmentsPage.selectAlexAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.selectAdditional(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.ClickContinueButton());
            Assert.assertTrue(demoPageContainer.appointmentsPage.verifyServicesTabDisplayed());
            Assert.assertTrue(demoPageContainer.appointmentsPage.verifyFavouriteServiceDisplayed(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.selectServiceEntryByName(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.selectBookingRoute(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.FindProviders(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.declineCovidPreScreeningPopupALEX());
            Assert.assertTrue(demoPageContainer.appointmentsPage.VerifyLocationNames(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.VerifyDoctorNames(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.selectFutureDateOnCalenderAlex(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(9))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.selectAvialableSlotDateTimeAlex());
        }
    }

    @And("I enter the Service Based appointment details selecting the service by category on the Services tab {string}")
    public void iEnterTheServiceBasedAppointmentDetailsSelectingTheServiceByCategory(String strBookingDetails) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strBookingDetails);
            Assert.assertTrue(demoPageContainer.appointmentsPage.VerifyV3BookAppointmentPage());
            Assert.assertTrue(demoPageContainer.appointmentsPage.selectAlexAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.selectAdditional(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.ClickContinueButton());
            Assert.assertTrue(demoPageContainer.appointmentsPage.verifyServicesTabDisplayed());
            Assert.assertTrue(demoPageContainer.appointmentsPage.selectServiceCategoryEntry(TestDataUtil.getValue(lstAppointmentDetails.get(3))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.selectServiceEntryByName(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.selectBookingRoute(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.FindProviders(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.declineCovidPreScreeningPopupALEX());
            Assert.assertTrue(demoPageContainer.appointmentsPage.VerifyLocationNames(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.VerifyDoctorNames(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.selectFutureDateOnCalenderAlex(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(9))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.selectAvialableSlotDateTimeAlex());
        }
    }

    @And("I enter the Service Based appointment details selecting the service without a category on the Services tab {string}")
    public void iEnterTheServiceBasedAppointmentDetailsSelectingTheServiceWithoutACategory(String strBookingDetails) {
        if (System.getProperty(Constants.ENV_VARIABLE_EXECUTION_TYPE, "").equalsIgnoreCase("BROWSER")) {
            List<String> lstAppointmentDetails = TestDataUtil.getListOfValue(strBookingDetails);
            Assert.assertTrue(demoPageContainer.appointmentsPage.VerifyV3BookAppointmentPage());
            Assert.assertTrue(demoPageContainer.appointmentsPage.selectAlexAppointmentIsFor(TestDataUtil.getValue(lstAppointmentDetails.get(0))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.selectReasonForBooking(TestDataUtil.getValue(lstAppointmentDetails.get(1))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.selectAdditional(TestDataUtil.getValue(lstAppointmentDetails.get(2))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.ClickContinueButton());
            Assert.assertTrue(demoPageContainer.appointmentsPage.verifyServicesTabDisplayed());
            Assert.assertTrue(demoPageContainer.appointmentsPage.verifyServiceDisplayedOnServicesTab(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.selectServiceEntryByName(TestDataUtil.getValue(lstAppointmentDetails.get(4))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.selectBookingRoute(TestDataUtil.getValue(lstAppointmentDetails.get(5))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.FindProviders(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.declineCovidPreScreeningPopupALEX());
            Assert.assertTrue(demoPageContainer.appointmentsPage.VerifyLocationNames(TestDataUtil.getValue(lstAppointmentDetails.get(6))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.VerifyDoctorNames(TestDataUtil.getValue(lstAppointmentDetails.get(7))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.selectFutureDateOnCalenderAlex(TestDataUtil.getValue(lstAppointmentDetails.get(8))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.selectTypeOfAppointment(TestDataUtil.getValue(lstAppointmentDetails.get(9))));
            Assert.assertTrue(demoPageContainer.appointmentsPage.selectAvialableSlotDateTimeAlex());
        }
    }
```

New page methods consumed by these bindings were APPENDED by this batch to
`AppointmentsPage.java` (see section 5): `verifyServicesTabDisplayed`,
`verifyFavouriteServiceDisplayed`, `verifyServiceDisplayedOnServicesTab`,
`selectServiceCategoryEntry`, `selectServiceEntryByName`,
`selectBookingRoute` — all existing methods/locators in that page are
untouched.

## 4. `ConfigureServicesPage.java` (committed svc01a/svc01b page) — 1 proposed append

The batch must not edit this committed page; the commander appends this
method verbatim (mirrors the committed `createService` body with the
category selection removed and a guard that the category field is empty).

```java
    /**
     * PP-SVC-02.03 (batch svc02): create a service with NO category. The
     * payload keeps the svc01 create schema (0 category — EMPTY here;
     * 1 service name; 2 subtitle; 3 description; 4 icon; 5 duration);
     * the category mat-select is left untouched so the service saves
     * category-less. Convention-based; pending live certification.
     */
    public boolean createServiceWithoutCategory(List<String> lstDetails) {
        boolean blResult = false;
        try {
            if (lstDetails == null || lstDetails.size() < 6) {
                throw new IllegalArgumentException(
                        "Incomplete service payload: expected 6 base fields, found "
                                + (lstDetails == null ? 0 : lstDetails.size()));
            }
            if (lstDetails.get(0) != null && !lstDetails.get(0).trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Category field must be empty for the category-less service payload; refusing to create");
            }
            if (lstDetails.get(1) == null || lstDetails.get(1).trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Missing service name at payload index 1; refusing to create an unspecified service");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntAddServiceButton);
            jsClick(elmntAddServiceButton);
            waitForElement(elmntServiceName);
            enterValue(elmntServiceName, lstDetails.get(1).trim());
            enterValue(elmntServiceSubtitle, lstDetails.get(2).trim());
            enterValue(elmntServiceDescription, lstDetails.get(3).trim());
            jsScrollIntoView(elmntServiceIcon);
            jsClick(elmntServiceIcon);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement iconOption = driver.findElement(
                    By.xpath(strDropdownOption.replace("<<NAME>>", lstDetails.get(4).trim())));
            waitForElement(iconOption);
            jsClick(iconOption);
            enterValue(elmntServiceDuration, lstDetails.get(5).trim());
            blResult = clickSaveAndVerifySavedPopup();
        } catch (Exception e) {
            System.out.println("Failed to create the category-less service >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }
```

## 5. Files applied by this batch (no commander action needed)

- `src/test/java/Happy_Path_Patient_Web_and_MR/pages/AppointmentsPage.java`
  — APPEND-ONLY additions at the end of the class (svc02 comment block):
  locators `elmntFavouriteServicesHeading` (@FindAll Favourite/Favorite
  span/h2/div alternatives), `strServiceEntryByName` (exact-text div entry,
  mirroring the verified `elmntServiceCategory` div-text convention), and
  the six public methods listed in section 3.
- `src/test/resources/Happy_Path_Provider_Web/Service_Booking_E2E.feature`
  — new feature (3 scenarios).
- `src/test/java/Happy_Path_Provider_Web/cukes/ServiceBookingE2ECukes.java`
  — new targeted runner: features
  `src/test/resources/Happy_Path_Provider_Web/Service_Booking_E2E.feature`,
  glue `{"Happy_Path_Provider_Web", "Happy_Path_Patient_Web_and_MR"}`,
  tags `@SERVICE_BOOKING_E2E`, plugins
  `html:reports/WEB/service-booking-e2e.html`,
  `json:reports/WEB/service-booking-e2e.json`,
  `rerun:target/service-booking-e2e-failed.txt` + the standard
  ExtentCucumberAdapter used by the sibling runners.

## 6. Reused bindings (verified byte-for-byte, no change)

Provider glue (`ProviderWebSteps.java`):

- `As a user Iam on Provider login and I enter {string} and {string} for Provider` (Background)
- `As a Provider I am on HomePage and navigate to Configure Services page`
- `I add the service category {string} and set it visible to patients`
- `I create the service with the details {string}`
- `I enable the Favourite Service toggle for the service {string}`
- `I should see the Favourite Service enabled for the service {string}`
- `I enable the service {string}`
- `I should see the service {string} enabled on the Configure Services page`
- `I should see the service created with the details {string} on the Configure Services page` (PP-SVC-02.03 provider-side save assertion; consumes only payload fields 1..5, so the empty category field is safe)
- `As a user Iam on Patient login page and I enter {string} and {string} for Patient`
- `As a Provider I am on HomePage and navigate to My Appointment page`
- `I should see View Appointments details in My appointments grid based on the search {string}`

Patient glue (`WebSteps.java`):

- `As a user I am on Patient HomePage`
- `I navigate to the {string} page` (literal `Book Appointment`, as in the verified Alex feature usage)
- `I click confirm button`
- `I should see details of created Alex appointment {string} {string}`
- `I accept the terms & conditions and confirm my Alex Appointment booking`
- `I should see booked Flexible Slot appointment displayed under the future tab {string}`

## 7. Verified non-reuse (with reasons)

- `I enter the Service Based Alex visit appointment details click My usual Doctor Flow {string}` — the closest existing chain, but its committed data contract is internally inconsistent (field 8 `AFTER_THREE_DAYS` is consumed by `selectTypeOfAppointment`, which clicks a span containing that text; field 9 `In-person` is consumed by `selectAdditional`; and its date call falls back to today via the DateUtil default). Reusing it would force the same contradictions onto the SVC02 keys, so three clean sibling bindings were proposed instead, reusing the same verified page methods.
- `Setup_Services.feature` bindings (`I open the Services tab and click Add Service`) — Practice Directory "Services" module, a different business object; no reuse.
- Patient login/navigation bindings from the Beta login family (`As a user I am on Patient Portal login Page and I enter … For Beta …`) — superseded within the scenario by the provider-glue patient login binding already used by the committed Notice_Board/Practice_Directory_10 pattern.
