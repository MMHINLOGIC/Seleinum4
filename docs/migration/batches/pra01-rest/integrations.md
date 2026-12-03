# pra01-rest — proposed additions to SHARED files

These changes are **proposals only**. The shared files are owned by the single
writer (commander); this batch did not edit them. All snippets below are
complete and copy-pasteable, in the existing `ProviderWebSteps` style.

## 1. `src/test/java/Happy_Path_Provider_Web/ProviderPageContainer.java`

One new patient-side page field is needed for PP-PRA-01.10, reusing the
existing `Sanity_Patient_Web` patient-portal page (its `clickConnectToHealthCentre`,
`clickConnectAHealthCentre` and `searchHealthCentre` methods implement exactly the
manual step "Connect to Health Centre -> search practice" of the patient portal;
the container already instantiates patient pages directly, e.g.
`Happy_Path_Patient_Web_and_MR.pages.HomePage`).

Add to the imports:

```java
import Sanity_Patient_Web.pages.MyHealthCentresPage;
```

Add to the public fields (next to `practiceDirectoryPage`):

```java
    public MyHealthCentresPage myHealthCentresPage;
```

Add inside `initPages()`:

```java
        myHealthCentresPage = new MyHealthCentresPage(driver);
```

## 2. `src/test/java/Happy_Path_Provider_Web/stepDefinitions/ProviderWebSteps.java`

28 new bindings, grouped per source case. None of the annotation texts
contains a literal `/`, so no `\\/` escaping is required in this batch (the only
slash-bearing step reused in the features, "navigate to Practice Directory
Add/Edit Staff", is already bound with the escaped form upstream).

### PP-PRA-01.01 — Edit existing staff (Practice_Directory_01.feature)

```java
    // ------------------------------------------------------------------
    // PP-PRA-01.01 Edit existing staff (pra01-rest batch).
    // ------------------------------------------------------------------

    @When("I update the automation-owned staff details {string} and photo {string}")
    public void iUpdateTheAutomationOwnedStaffDetailsAndPhoto(String strDetails, String strPhoto) {
        Assert.assertTrue(providerPageContainer.practiceDirectoryPage
                .updateStaffDetailsAndPhoto(TestDataUtil.getListOfValue(strDetails), TestDataUtil.getValue(strPhoto)));
    }

    @And("I click Update on the Practice Directory Edit Staff form")
    public void iClickUpdateOnThePracticeDirectoryEditStaffForm() {
        Assert.assertTrue(providerPageContainer.practiceDirectoryPage.clickEditStaffUpdate());
    }

    @Then("I should see the updated staff details {string} in the Practice Directory list")
    public void iShouldSeeTheUpdatedStaffDetailsInThePracticeDirectoryList(String strVerify) {
        Assert.assertTrue(providerPageContainer.practiceDirectoryPage
                .verifyUpdatedStaffInList(TestDataUtil.getValue(strVerify)));
    }
```

### PP-PRA-01.04 — Edit location info (Practice_Directory_04.feature)

```java
    // ------------------------------------------------------------------
    // PP-PRA-01.04 Edit location info (pra01-rest batch).
    // ------------------------------------------------------------------

    @When("I open the Location Info tab and edit the location details {string} and photo {string}")
    public void iOpenTheLocationInfoTabAndEditTheLocationDetailsAndPhoto(String strDetails, String strPhoto) {
        Assert.assertTrue(providerPageContainer.practiceDirectoryPage
                .editLocationInfo(TestDataUtil.getListOfValue(strDetails), TestDataUtil.getValue(strPhoto)));
    }

    @And("I click Save on the Location Info form")
    public void iClickSaveOnTheLocationInfoForm() {
        Assert.assertTrue(providerPageContainer.practiceDirectoryPage.clickLocationInfoSave());
    }

    @Then("I should see the updated location details {string} in the Practice Directory")
    public void iShouldSeeTheUpdatedLocationDetailsInThePracticeDirectory(String strVerify) {
        Assert.assertTrue(providerPageContainer.practiceDirectoryPage
                .verifyUpdatedLocationInfo(TestDataUtil.getListOfValue(strVerify)));
    }
```

### PP-PRA-01.05 — Opening hours (Practice_Directory_05.feature)

```java
    // ------------------------------------------------------------------
    // PP-PRA-01.05 Opening hours (pra01-rest batch).
    // ------------------------------------------------------------------

    @When("I open the Opening Hours tab and set the hours {string}")
    public void iOpenTheOpeningHoursTabAndSetTheHours(String strHours) {
        Assert.assertTrue(providerPageContainer.practiceDirectoryPage
                .editOpeningHours(TestDataUtil.getListOfValue(strHours)));
    }

    @And("I click Save on the Opening Hours form")
    public void iClickSaveOnTheOpeningHoursForm() {
        Assert.assertTrue(providerPageContainer.practiceDirectoryPage.clickOpeningHoursSave());
    }

    @Then("I should see the saved opening hours {string}")
    public void iShouldSeeTheSavedOpeningHours(String strVerify) {
        Assert.assertTrue(providerPageContainer.practiceDirectoryPage
                .verifyOpeningHoursSaved(TestDataUtil.getListOfValue(strVerify)));
    }
```

### PP-PRA-01.06 — Services (Practice_Directory_06.feature)

```java
    // ------------------------------------------------------------------
    // PP-PRA-01.06 Services (pra01-rest batch).
    // ------------------------------------------------------------------

    @When("I open the Services tab and click Add Service")
    public void iOpenTheServicesTabAndClickAddService() {
        Assert.assertTrue(providerPageContainer.practiceDirectoryPage.openServicesTabAndAddService());
    }

    @And("I enter the service details {string}")
    public void iEnterTheServiceDetails(String strDetails) {
        Assert.assertTrue(providerPageContainer.practiceDirectoryPage
                .enterServiceDetails(TestDataUtil.getListOfValue(strDetails)));
    }

    @And("I click Save on the Add Service form")
    public void iClickSaveOnTheAddServiceForm() {
        Assert.assertTrue(providerPageContainer.practiceDirectoryPage.clickServiceSave());
    }

    @Then("I should see the service {string} listed in the Practice Directory services")
    public void iShouldSeeTheServiceListedInThePracticeDirectoryServices(String strVerify) {
        Assert.assertTrue(providerPageContainer.practiceDirectoryPage
                .verifyServiceListed(TestDataUtil.getValue(strVerify)));
    }
```

### PP-PRA-01.07 — Facilities (Practice_Directory_07.feature)

```java
    // ------------------------------------------------------------------
    // PP-PRA-01.07 Facilities (pra01-rest batch).
    // ------------------------------------------------------------------

    @When("I open the Facility tab and select the facilities {string}")
    public void iOpenTheFacilityTabAndSelectTheFacilities(String strFacilities) {
        Assert.assertTrue(providerPageContainer.practiceDirectoryPage
                .selectFacilities(TestDataUtil.getListOfValue(strFacilities)));
    }

    @And("I click Save on the Facility form")
    public void iClickSaveOnTheFacilityForm() {
        Assert.assertTrue(providerPageContainer.practiceDirectoryPage.clickFacilitySave());
    }

    @Then("I should see the facilities {string} saved in the Practice Directory")
    public void iShouldSeeTheFacilitiesSavedInThePracticeDirectory(String strVerify) {
        Assert.assertTrue(providerPageContainer.practiceDirectoryPage
                .verifyFacilitiesSaved(TestDataUtil.getListOfValue(strVerify)));
    }
```

### PP-PRA-01.08 — Fees / online fee structure (Practice_Directory_08.feature)

```java
    // ------------------------------------------------------------------
    // PP-PRA-01.08 Fees - online fee structure (pra01-rest batch).
    // Provisional 6-field fee schema (appointment type x patient type); the
    // weekday/weekend, business/after-hours and ACC/CSC/HUHC/ACC+CSC
    // dimensions are pending live DOM certification (see batch REPORT.md).
    // ------------------------------------------------------------------

    @When("I open the Fees tab and add the in-clinic fee structure {string}")
    public void iOpenTheFeesTabAndAddTheInClinicFeeStructure(String strFees) {
        Assert.assertTrue(providerPageContainer.practiceDirectoryPage
                .addFeeStructure(TestDataUtil.getListOfValue(strFees)));
    }

    @And("I add the online fee structure {string}")
    public void iAddTheOnlineFeeStructure(String strOnlineFees) {
        Assert.assertTrue(providerPageContainer.practiceDirectoryPage
                .addOnlineFeeStructure(TestDataUtil.getListOfValue(strOnlineFees)));
    }

    @And("I click Save on the Fees form")
    public void iClickSaveOnTheFeesForm() {
        Assert.assertTrue(providerPageContainer.practiceDirectoryPage.clickFeesSave());
    }

    @Then("I should see the saved fee structure {string} in the Practice Directory")
    public void iShouldSeeTheSavedFeeStructureInThePracticeDirectory(String strVerify) {
        Assert.assertTrue(providerPageContainer.practiceDirectoryPage
                .verifyFeeStructureSaved(TestDataUtil.getListOfValue(strVerify)));
    }
```

### PP-PRA-01.09 — Documents (Practice_Directory_09.feature)

```java
    // ------------------------------------------------------------------
    // PP-PRA-01.09 Documents (pra01-rest batch).
    // ------------------------------------------------------------------

    @When("I open the Documents tab and click Add Document")
    public void iOpenTheDocumentsTabAndClickAddDocument() {
        Assert.assertTrue(providerPageContainer.practiceDirectoryPage.openDocumentsTabAndAddDocument());
    }

    @And("I enter the document description {string} and upload the file {string}")
    public void iEnterTheDocumentDescriptionAndUploadTheFile(String strDescription, String strFile) {
        Assert.assertTrue(providerPageContainer.practiceDirectoryPage
                .enterDocumentDetails(TestDataUtil.getValue(strDescription), TestDataUtil.getValue(strFile)));
    }

    @And("I click Save on the Add Document form")
    public void iClickSaveOnTheAddDocumentForm() {
        Assert.assertTrue(providerPageContainer.practiceDirectoryPage.clickDocumentSave());
    }

    @Then("I should see the document {string} listed in the Practice Directory documents")
    public void iShouldSeeTheDocumentListedInThePracticeDirectoryDocuments(String strVerify) {
        Assert.assertTrue(providerPageContainer.practiceDirectoryPage
                .verifyDocumentListed(TestDataUtil.getValue(strVerify)));
    }
```

### PP-PRA-01.10 — Patient view of directory (Practice_Directory_10.feature)

The connect/search binding reuses the existing `Sanity_Patient_Web`
`MyHealthCentresPage` methods through the proposed container field above;
its behavior matches the manual step (patient portal "Connect to Health
Centre" -> "Connect to a health centre" -> search box -> Next -> practice
found). Note: those reused methods contain pre-existing fixed waits inside
the Sanity page; this batch adds none.

```java
    // ------------------------------------------------------------------
    // PP-PRA-01.10 Patient view of directory (pra01-rest batch).
    // The public search / Easy Booking fee leg is BLOCKED pending live DOM
    // evidence (see batch REPORT.md); the bindings below cover the patient
    // portal directory view and the Book Appointment fees.
    // ------------------------------------------------------------------

    @When("I open Connect to a Health Centre and search for the practice {string}")
    public void iOpenConnectToAHealthCentreAndSearchForThePractice(String strPracticeName) {
        Assert.assertTrue(providerPageContainer.myHealthCentresPage.clickConnectToHealthCentre());
        Assert.assertTrue(providerPageContainer.myHealthCentresPage.clickConnectAHealthCentre());
        Assert.assertTrue(providerPageContainer.myHealthCentresPage
                .searchHealthCentre(TestDataUtil.getValue(strPracticeName)));
    }

    @And("I open the practice overview in the patient view")
    public void iOpenThePracticeOverviewInThePatientView() {
        Assert.assertTrue(providerPageContainer.practiceDirectoryPage.openPracticeOverviewInPatientView());
    }

    @Then("I should see the updated practice directory details {string} in the patient view")
    public void iShouldSeeTheUpdatedPracticeDirectoryDetailsInThePatientView(String strVerify) {
        Assert.assertTrue(providerPageContainer.practiceDirectoryPage
                .verifyPatientDirectoryDetails(TestDataUtil.getListOfValue(strVerify)));
    }

    @And("I verify the practice fees {string} on Book Appointment")
    public void iVerifyThePracticeFeesOnBookAppointment(String strFeesVerify) {
        Assert.assertTrue(providerPageContainer.providerHomePage.clickAppointmentMenu());
        Assert.assertTrue(providerPageContainer.providerHomePage.clickBookAppointment());
        Assert.assertTrue(providerPageContainer.practiceDirectoryPage
                .verifyPracticeFeesOnBookAppointment(TestDataUtil.getListOfValue(strFeesVerify)));
    }
```

## 3. Bindings reused unchanged (already in `ProviderWebSteps.java`)

| Feature | Reused step text |
| --- | --- |
| all 8 backgrounds | `As a user Iam on Provider login and I enter {string} and {string} for Provider` |
| Practice_Directory_01 | `As a Provider I am on HomePage and navigate to Practice Directory Add/Edit Staff` (slash-escaped upstream) |
| Practice_Directory_01 | `I click the Edit action for the automation-owned staff {string}` |
| Practice_Directory_04-.09 | `As a Provider I am on HomePage and navigate to My Practice Directory page` |
| Practice_Directory_10 | `As a user Iam on Patient login page and I enter {string} and {string} for Patient` |

Data keys reused unchanged (existing workbook rows, `Happy_Path_Provider_Web`
worksheet): `EMAIL`, `PASSWORD`, `PATIENT_USER_LOGIN`, `HEALTH_CENTRE`.
