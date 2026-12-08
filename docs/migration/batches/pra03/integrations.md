# pra03 — proposed shared-file additions (commander/single-writer integration)

Branch `AICode` @ `89a3650`. Authored batch files (already written, compile green):
- `src/test/resources/Happy_Path_Provider_Web/Manage_Providers.feature` — 1 new scenario appended (nothing existing modified).
- `src/test/java/Happy_Path_Provider_Web/pages/ManageProvidersPage.java` — 3 new methods + 3 locator strings appended.
- `src/test/java/Happy_Path_Provider_Web/cukes/ManageProviders03Cukes.java` — new targeted runner.

The bindings below are **required before the runner dry-run resolves every step**.
Without them the dry-run selects 1 scenario with 10/14 steps resolved and 4
undefined (the 4 steps introduced by this batch).

## 1. `src/test/java/Happy_Path_Provider_Web/stepDefinitions/ProviderWebSteps.java`

Append inside the class body (same style/constructor as existing bindings; no
slash in any text, so no `\/` escaping is needed for these three):

```java
    // pra03 (PP-PRA-03.01): parameterised provider type selection in Manage Providers.
    @When("I search the staff {string} in Manage Providers grid and open the Edit provider type editor")
    public void iSearchTheStaffInManageProvidersGridAndOpenTheEditProviderTypeEditor(String strStaffDetails) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strStaffDetails);
        System.out.println("Manage Providers staff details >>> :: " + lstDetails);
        Assert.assertTrue(providerPageContainer.appointmentsPage.ProviderselectHealthCenter(TestDataUtil.getValue(lstDetails.get(0))));
        Assert.assertTrue(providerPageContainer.appointmentsPage.ProviderselectLocation(TestDataUtil.getValue(lstDetails.get(1))));
        Assert.assertTrue(providerPageContainer.manageProviderspage.selectSearchTextBox(TestDataUtil.getValue(lstDetails.get(2))));
        Assert.assertTrue(providerPageContainer.appointmentsPage.selectSearch());
        Assert.assertTrue(providerPageContainer.manageProviderspage.openProviderTypeEditorForStaff(
                TestDataUtil.getValue(lstDetails.get(2)), TestDataUtil.getValue(lstDetails.get(3))));
    }

    @And("I select the provider type {string} and click Update to verify provider type updated successfully")
    public void iSelectTheProviderTypeAndClickUpdateToVerifyProviderTypeUpdatedSuccessfully(String strProviderType) {
        Assert.assertTrue(providerPageContainer.manageProviderspage.selectProviderType(TestDataUtil.getValue(strProviderType)));
        Assert.assertTrue(providerPageContainer.manageProviderspage.clickUpdateButton());
    }

    @Then("the Manage Providers grid must show the staff {string} with provider type {string}")
    public void theManageProvidersGridMustShowTheStaffWithProviderType(String strStaffDetails, String strProviderType) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strStaffDetails);
        Assert.assertTrue(providerPageContainer.manageProviderspage.verifyProviderTypeInGrid(
                TestDataUtil.getValue(lstDetails.get(2)), TestDataUtil.getValue(lstDetails.get(3)),
                TestDataUtil.getValue(strProviderType)));
    }
```

## 2. `src/test/java/Happy_Path_Patient_Web_and_MR/stepDefinitions/WebSteps.java`

Append inside the class body. Text mirrors the existing nurse-absence binding at
line 5391 (`I select the Patient to collect Script Medication details{string}
Verify patient should not able to view the Nurse {string}`) with
`not … Nurse` replaced by `… Doctor`; the two expressions cannot cross-match
because the literal text after the first `{string}` differs:

```java
    // pra03 (PP-PRA-03.01): positive RRP availability check (doctor offered).
    @Then("I select the Patient to collect Script Medication details{string} Verify patient should able to view the Doctor {string}")
    public void iSelectThePatientToCollectScriptMedicationDetailsVerifyPatientShouldAbleToViewTheDoctor(String strMedicationDetails, String strDoctorName) {
        System.out.println("\nMedicationDetails >>> :" + strMedicationDetails);
        List<String> lstMedicationDetails = TestDataUtil.getListOfValue(strMedicationDetails);
        Assert.assertTrue(demoPageContainer.repeatPrescription.selectHealthCentreLocation(lstMedicationDetails.get(0)));
        Assert.assertTrue(demoPageContainer.repeatPrescription.verifyDoctorNameDisplayedInRrp(TestDataUtil.getValue(strDoctorName)));
    }
```

## 3. `src/test/java/Happy_Path_Patient_Web_and_MR/pages/RepeatPrescription.java`

Append one method (positive mirror of the verified `verifyEnabledDoctorName` at
line 865, same locators `drpdownDoctor` / `selectDoctor`, same wait pattern;
inverted assertion logic — the doctor option must be displayed):

```java
    // pra03 (PP-PRA-03.01): verifies the named provider IS offered in the RRP
    // doctor dropdown (positive mirror of verifyEnabledDoctorName).
    public boolean verifyDoctorNameDisplayedInRrp(String strDoctor) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);
            waitForElementClickable(drpdownDoctor);
            jsClick(drpdownDoctor);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            WebElement ddlDoctor = waitForElementSeconds(By.xpath(selectDoctor.replace("<<REPLACEMENT>>", strDoctor)));
            blResult = (ddlDoctor != null && !isElementNotDisplayed(ddlDoctor));
        } catch (Exception e) {
            System.out.println("Doctor not displayed in the Request Medication dropdown");
            e.printStackTrace();
        }
        return blResult;
    }
```

## 4. `src/test/resources/Happy_Path_Provider_Web/Manage_Providers.feature` — tag additions only

For the PP-PRA-03.02 reuse mapping (both scenarios already assert the manual
row exactly — see REPORT.md), add the case tag to the two **existing** scenario
lines. No other change to existing scenarios:

- Line 40: `@WEB @PROVIDER_HAPPY_PATH @MANAGE_PROVIDERS @PROVIDER_SINGLE_SCREEN`
  → add ` @PP_PRA_03_02` (provider-side `Scenario Template:S1-Manage Providers`
  that edits the provider type to Nurse and verifies
  "provider type updated successfully").
- Line 63: `@WEB @PROVIDER_HAPPY_PATH @MANAGE_PROVIDERS @PROVIDER_SINGLE_SCREEN`
  → add ` @PP_PRA_03_02` (patient-side `Scenario Template:S1-Manage Providers`
  that verifies the nurse is not offered in patient Repeat Prescription).

## 5. Container / runner registration

None needed. `manageProviderspage` is already registered in
`ProviderPageContainer` and `repeatPrescription` in the patient
`DemoPageContainer`; both are used by existing bindings.

## 6. Testdata workbook

Append the two proposed rows from `testdata-append.json`
(`MANAGE_PROVIDERS_PP_PRA_03_01_STAFF_DETAILS`,
`MANAGE_PROVIDERS_PP_PRA_03_01_PROVIDER_TYPE`) after the last occupied content
row of the `Happy_Path_Provider_Web` worksheet, preserving all existing rows.
No existing key is modified.

## 7. Sequencing note for the commander (shared staff fixture)

Both checklist variants act on the same automation-owned staff (Gp4 White,
UAT). The pre-existing provider-side S1 scenario (PP-PRA-03.02) locates the
grid row by its **current** provider type (`Nurse`, from
`MANAGE_PROVIDERS_DETAILS` field 5). The new PP-PRA-03.01 scenario is
type-independent when opening the editor but leaves the staff as `Doctor`.
Consequence: in a single session, run the existing PP-PRA-03.02 pair **before**
(or in a separate session from) PP-PRA-03.01; running 03.01 first leaves
`Gp4 White` as `Doctor`, which breaks the 03.02 pair's `Nurse`-typed row
precondition. Documented in REPORT.md.
