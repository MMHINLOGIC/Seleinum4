# svc01a — proposed shared-file additions

Exact additions for the shared files owned by the commander (single writer).
Batch svc01a owns `Configure_Services.feature`, `ConfigureServicesPage.java`
and `ConfigureServicesCukes.java`; nothing below is applied by the batch.
No binding text below contains a literal `/`, so the cucumber-expressions
slash-escape rule (fact f119) is not triggered; re-check after any wording
edit.

## 1. `ProviderPageContainer.java`

### 1a. Public field (add after `practiceDirectoryPage`, near the other page fields)

```java
    public ConfigureServicesPage configureServicesPage;
```

### 1b. `initPages()` registration (add after `practiceDirectoryPage = new PracticeDirectoryPage(driver);`)

```java
        configureServicesPage = new ConfigureServicesPage(driver);
```

## 2. `ProviderWebSteps.java` — new bindings

All bindings follow the existing class style: constructor-injected
`providerPageContainer`, `TestDataUtil` resolution at the step boundary,
`Assert.assertTrue` on page-method booleans. Payload keys are resolved once
per step with `getListOfValue` and their index contracts are documented in
`ConfigureServicesPage`. The navigation reuses the verified
`ProviderHomePage.navigateToProviderHomepage()` / `clickSecureMessaging()` /
`clickAppointmentSetting()` chain (same as the existing
"As a Provider I am on HomePage and navigate to Appointment Setting page"
binding at the current HEAD).

```java
    // ------------------------------------------------------------------
    // Configure Services (service-based appointments), PP-SVC-01.01-.13,
    // batch svc01a. Convention-based locators, pending live certification.
    // ------------------------------------------------------------------

    @Given("As a Provider I am on HomePage and navigate to Configure Services page")
    public void asAProviderIAmOnHomePageAndNavigateToConfigureServicesPage() {
        Assert.assertTrue(providerPageContainer.providerHomePage.navigateToProviderHomepage());
        Assert.assertTrue(providerPageContainer.providerHomePage.clickSecureMessaging());
        Assert.assertTrue(providerPageContainer.providerHomePage.clickAppointmentSetting());
        Assert.assertTrue(providerPageContainer.configureServicesPage.clickConfigureServices());
        Assert.assertTrue(providerPageContainer.configureServicesPage.verifyConfigureServicesPage());
    }

    @When("I enable the Service Based Appointments toggle and click Save")
    public void iEnableTheServiceBasedAppointmentsToggleAndClickSave() {
        Assert.assertTrue(providerPageContainer.configureServicesPage.enableServiceBasedAppointmentsAndSave());
    }

    @Then("I click Configure Services and the Configure Services page should be displayed")
    public void iClickConfigureServicesAndTheConfigureServicesPageShouldBeDisplayed() {
        Assert.assertTrue(providerPageContainer.configureServicesPage.clickConfigureServices());
        Assert.assertTrue(providerPageContainer.configureServicesPage.verifyConfigureServicesPage());
    }

    @When("I add the service category {string}")
    public void iAddTheServiceCategory(String strCategoryName) {
        Assert.assertTrue(providerPageContainer.configureServicesPage
                .addServiceCategory(TestDataUtil.getValue(strCategoryName)));
    }

    @Then("I should see the service category {string} saved on the Configure Services page")
    public void iShouldSeeTheServiceCategorySavedOnTheConfigureServicesPage(String strCategoryName) {
        Assert.assertTrue(providerPageContainer.configureServicesPage
                .verifyServiceCategorySaved(TestDataUtil.getValue(strCategoryName)));
    }

    @When("I add the service category {string} and set it visible to patients")
    public void iAddTheServiceCategoryAndSetItVisibleToPatients(String strCategoryName) {
        Assert.assertTrue(providerPageContainer.configureServicesPage
                .addServiceCategoryVisibleToPatients(TestDataUtil.getValue(strCategoryName)));
    }

    @Then("I should see the service category {string} saved as visible to patients on the Configure Services page")
    public void iShouldSeeTheServiceCategorySavedAsVisibleToPatientsOnTheConfigureServicesPage(String strCategoryName) {
        Assert.assertTrue(providerPageContainer.configureServicesPage
                .verifyServiceCategoryVisibleToPatients(TestDataUtil.getValue(strCategoryName)));
    }

    @When("I create the service with the details {string}")
    public void iCreateTheServiceWithTheDetails(String strServiceData) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strServiceData);
        System.out.println("Configure Services create service details >>> :: " + lstDetails);
        Assert.assertTrue(providerPageContainer.configureServicesPage.createServiceWithDetails(lstDetails));
    }

    @Then("I should see the service created with the details {string} on the Configure Services page")
    public void iShouldSeeTheServiceCreatedWithTheDetailsOnTheConfigureServicesPage(String strServiceData) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strServiceData);
        System.out.println("Configure Services verify service details >>> :: " + lstDetails);
        Assert.assertTrue(providerPageContainer.configureServicesPage.verifyServiceDetailsSaved(lstDetails));
    }

    @When("I create the service with the consultation mode {string}")
    public void iCreateTheServiceWithTheConsultationMode(String strServiceModeData) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strServiceModeData);
        System.out.println("Configure Services consultation mode details >>> :: " + lstDetails);
        Assert.assertTrue(providerPageContainer.configureServicesPage.createServiceWithConsultationMode(lstDetails));
    }

    @Then("I should see the consultation mode saved for the service {string}")
    public void iShouldSeeTheConsultationModeSavedForTheService(String strServiceModeData) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strServiceModeData);
        System.out.println("Configure Services verify consultation mode >>> :: " + lstDetails);
        Assert.assertTrue(providerPageContainer.configureServicesPage.verifyServiceConsultationModeSaved(lstDetails));
    }

    @When("I create the service with the booking route {string}")
    public void iCreateTheServiceWithTheBookingRoute(String strServiceRouteData) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strServiceRouteData);
        System.out.println("Configure Services booking route details >>> :: " + lstDetails);
        Assert.assertTrue(providerPageContainer.configureServicesPage.createServiceWithBookingRoute(lstDetails));
    }

    @Then("I should see the booking route saved for the service {string}")
    public void iShouldSeeTheBookingRouteSavedForTheService(String strServiceRouteData) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strServiceRouteData);
        System.out.println("Configure Services verify booking route >>> :: " + lstDetails);
        Assert.assertTrue(providerPageContainer.configureServicesPage.verifyServiceBookingRouteSaved(lstDetails));
    }
```

Binding count: 13 (3 `@Given`, 6 `@When`, 4 `@Then`). Required imports beyond
the file's current ones: none (`List`, `TestDataUtil`, `Assert` and the
Cucumber annotations are already imported by `ProviderWebSteps.java`).

## 3. `config/testdata/testdata.xlsx` — append-only rows

Proposed in `testdata-append.json` in this folder. 13 new unique keys
(`SVC01_*`); the workbook itself is NOT edited by this batch. Existing keys
reused: `EMAIL`, `PASSWORD` (Background provider login). Existing keys
deliberately NOT reused: `SETUP_SERVICE_DATA` (Secure Messaging module
payload — different business object), `HEALTH_CENTRE` / `LOCATION` (no
location selection occurs in these flows).

## 4. `ProviderHomePage.java`

No additions required — the flows reuse the existing
`navigateToProviderHomepage()`, `clickSecureMessaging()` and
`clickAppointmentSetting()` methods.
