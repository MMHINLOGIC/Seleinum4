# ssr06 — proposed shared-file additions (PP-SSR-06.01, PP-SSR-06.02)

These edits are **proposal-only**. The shared files are owned by the single
writer (commander); this batch does not edit them. All snippets are exact and
ready to paste into the existing files.

Slash rule check: no proposed binding text contains a literal `/`, so no
`\\/` escaping is required in any annotation below.

Glue note: every step of `Care_Kiosk.feature` resolves inside the
`Happy_Path_Provider_Web` glue package — the provider Background login, the
provider-side Care Kiosk bindings proposed below, and the patient-portal
login/effect steps all live in `ProviderWebSteps.java` (the patient login
binding already exists there at line 155, and the patient-view verification
methods live on `CareKioskPage` per the `PracticeDirectoryPage` PP-PRA-01.10
precedent). The runner `CareKioskCukes` therefore needs **only**
`glue = {"Happy_Path_Provider_Web"}` and no patient-glue package. No patient
page (`Happy_Path_Patient_Web_and_MR/pages/*`) and no patient `WebSteps.java`
append is required by this batch.

## 1. `src/test/java/Happy_Path_Provider_Web/ProviderPageContainer.java`

### 1a. Public field (next to the other page fields)

```java
    public CareKioskPage careKioskPage;
```

### 1b. Initialization inside `initPages()`

```java
        careKioskPage = new CareKioskPage(driver);
```

## 2. `src/test/java/Happy_Path_Provider_Web/stepDefinitions/ProviderWebSteps.java`

New bindings to append (uses the existing constructor-injected
`providerPageContainer`; imports `TestDataUtil`, `Assert`, `Given`/`When`/`Then`
already present in the file). None of these texts collide with an existing
expression in `ProviderWebSteps.java` or the patient `WebSteps.java` glue
packages (checked 2026-12-03; no "Care Kiosk"/kiosk expression exists anywhere
in the suite).

```java
    @Given("As a Provider I am on HomePage and navigate to the Care Kiosk setup page")
    public void asAProviderIAmOnHomePageAndNavigateToTheCareKioskSetupPage() {
        Assert.assertTrue(providerPageContainer.careKioskPage.navigateToCareKioskSetup());
    }

    @And("I verify the Care Kiosk Facility ID is mapped with the health centre {string}")
    public void iVerifyTheCareKioskFacilityIdIsMappedWithTheHealthCentre(String strHealthCentre) {
        Assert.assertTrue(providerPageContainer.careKioskPage.verifyFacilityIdAndHealthCentreMapping(
                TestDataUtil.getValue("&CARE_KIOSK_FACILITY_ID&"),
                TestDataUtil.getValue(strHealthCentre)));
    }

    @When("I enable the Care Kiosk toggle and click the Save button")
    public void iEnableTheCareKioskToggleAndClickTheSaveButton() {
        Assert.assertTrue(providerPageContainer.careKioskPage.enableKioskToggleAndSave());
    }

    @When("I disable the Care Kiosk toggle and click the Save button")
    public void iDisableTheCareKioskToggleAndClickTheSaveButton() {
        Assert.assertTrue(providerPageContainer.careKioskPage.disableKioskToggleAndSave());
    }

    @Then("I should see the Care Kiosk menu displayed with the QR code generated in the Patient portal")
    public void iShouldSeeTheCareKioskMenuDisplayedWithTheQrCodeGeneratedInThePatientPortal() {
        Assert.assertTrue(providerPageContainer.careKioskPage.verifyPatientCareKioskMenuWithQRCode());
    }

    @Then("I should see the Care Kiosk menu not displayed in the Patient portal")
    public void iShouldSeeTheCareKioskMenuNotDisplayedInThePatientPortal() {
        Assert.assertTrue(providerPageContainer.careKioskPage.verifyPatientCareKioskMenuNotDisplayed());
    }
```

Note on `TestDataUtil.getValue("&CARE_KIOSK_FACILITY_ID&")`: the facility-ID
expectation is a **new data key** (see section 3). A blank/missing value is
handled safely by `CareKioskPage.verifyFacilityIdAndHealthCentreMapping` —
it then asserts only that the facility ID displays a non-empty value plus the
health-centre mapping, instead of failing on an unfilled expected value.

Binding -> feature step usage map:

| Binding text | Feature steps |
| --- | --- |
| `As a user Iam on Provider login and I enter {string} and {string} for Provider` (EXISTING, `ProviderWebSteps.java` line 138 — reused byte-for-byte, no new binding) | `Care_Kiosk.feature` Background (both scenarios) |
| `As a user Iam on Patient login page and I enter {string} and {string} for Patient` (EXISTING, `ProviderWebSteps.java` line 155 — reused byte-for-byte, no new binding) | `PP-SSR-06.01` And (patient portal login), `PP-SSR-06.02` And (patient portal login) |
| `As a Provider I am on HomePage and navigate to the Care Kiosk setup page` | `PP-SSR-06.01` Given, `PP-SSR-06.02` Given |
| `I verify the Care Kiosk Facility ID is mapped with the health centre {string}` | `PP-SSR-06.01` And, `PP-SSR-06.02` And |
| `I enable the Care Kiosk toggle and click the Save button` | `PP-SSR-06.01` When |
| `I disable the Care Kiosk toggle and click the Save button` | `PP-SSR-06.02` When |
| `I should see the Care Kiosk menu displayed with the QR code generated in the Patient portal` | `PP-SSR-06.01` Then |
| `I should see the Care Kiosk menu not displayed in the Patient portal` | `PP-SSR-06.02` Then |

Byte-for-byte reuse check (the Wave B mismatch trap): the Background step is
written in the feature exactly as `As a user Iam on Provider login and I enter
"&EMAIL&" and "&PASSWORD&" for Provider` — including the `Iam` (no space)
spelling and the single spaces before the quoted parameters — matching the
existing annotation at `ProviderWebSteps.java` line 138. The patient login
step is written exactly as `As a user Iam on Patient login page and I enter
"&PATIENT_USER_LOGIN&" and "&PASSWORD&" for Patient`, matching the existing
annotation at line 155. Each new binding above is quoted in the feature with a
single space before the `{string}` parameter, matching its annotation.

## 3. `config/testdata/testdata.xlsx` (worksheet `Happy_Path_Provider_Web`)

Append-only proposal, rows in
`docs/migration/batches/ssr06/testdata-append.json`. The workbook itself is
not edited by this batch.

Reused existing keys (no append): `EMAIL`, `PASSWORD` (Background provider
login and patient login), `PATIENT_USER_LOGIN` (patient portal login),
`HEALTH_CENTRE` (mapped health centre of the Kiosk facility).

New key (append proposal): `CARE_KIOSK_FACILITY_ID` — the expected Kiosk
Facility ID displayed on the Care Kiosk setup page; blank/`NOT_VERIFIED` until
read from the target environment.
