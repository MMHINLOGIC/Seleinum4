# svc01b — proposed shared-file additions

Exact additions for the shared files owned by the commander (single writer).
Batch svc01b owns only the appends to `Configure_Services.feature` and
`ConfigureServicesPage.java`; nothing below is applied by the batch.
No binding text below contains a literal `/`, so the cucumber-expressions
slash-escape rule (fact f119) is not triggered; re-check after any wording
edit.

## 1. `ProviderPageContainer.java`

No additions required — `configureServicesPage` is already registered by the
committed svc01a baseline.

## 2. `ProviderWebSteps.java` — new bindings

All bindings follow the existing class style: constructor-injected
`providerPageContainer`, `TestDataUtil` resolution at the step boundary,
`Assert.assertTrue` on page-method booleans. Payload keys are resolved with
`getListOfValue`; scalar category names with `getValue`. Append after the
existing "Configure Services … PP-SVC-01.01-.13" block.

Index contracts: every `&SVC01_XX_SERVICE_DATA&` key extends the svc01a
create payload — the reused create binding consumes only fields 0..5
(`category;name;subtitle;description;icon;duration`, verified against
`createService` in the committed `ConfigureServicesPage`), the svc01b
bindings consume the documented suffix fields (see the svc01b comment block
in `ConfigureServicesPage`). Reused existing bindings (no change):
`As a user Iam on Provider login and I enter {string} and {string} for Provider`,
`As a Provider I am on HomePage and navigate to Configure Services page`,
`I add the service category {string}`,
`I create the service with the details {string}`,
and — for the renamed category verification of PP-SVC-01.18 —
`I should see the service category {string} saved on the Configure Services page`.

```java
    // ------------------------------------------------------------------
    // Configure Services (service-based appointments), PP-SVC-01.14-.26,
    // batch svc01b. Convention-based locators, pending live certification.
    // ------------------------------------------------------------------

    @When("I configure the service fees {string}")
    public void iConfigureTheServiceFees(String strServiceFeesData) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strServiceFeesData);
        System.out.println("Configure Services service fees details >>> :: " + lstDetails);
        Assert.assertTrue(providerPageContainer.configureServicesPage.configureServiceFees(lstDetails));
    }

    @Then("I should see the service fees saved as {string} on the Configure Services page")
    public void iShouldSeeTheServiceFeesSavedAsOnTheConfigureServicesPage(String strServiceFeesData) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strServiceFeesData);
        System.out.println("Configure Services verify service fees >>> :: " + lstDetails);
        Assert.assertTrue(providerPageContainer.configureServicesPage.verifyServiceFeesSaved(lstDetails));
    }

    @When("I enable the Favourite Service toggle for the service {string}")
    public void iEnableTheFavouriteServiceToggleForTheService(String strServiceData) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strServiceData);
        System.out.println("Configure Services favourite service details >>> :: " + lstDetails);
        Assert.assertTrue(providerPageContainer.configureServicesPage.enableFavouriteService(lstDetails));
    }

    @Then("I should see the Favourite Service enabled for the service {string}")
    public void iShouldSeeTheFavouriteServiceEnabledForTheService(String strServiceData) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strServiceData);
        System.out.println("Configure Services verify favourite service >>> :: " + lstDetails);
        Assert.assertTrue(providerPageContainer.configureServicesPage.verifyFavouriteServiceEnabled(lstDetails));
    }

    @When("I drag and drop the service {string} above the service {string}")
    public void iDragAndDropTheServiceAboveTheService(String strSourceServiceData, String strTargetServiceData) {
        System.out.println("Configure Services drag service "
                + strSourceServiceData + " above " + strTargetServiceData + " >>> :: ");
        Assert.assertTrue(providerPageContainer.configureServicesPage.dragServiceAbove(
                TestDataUtil.getListOfValue(strSourceServiceData),
                TestDataUtil.getListOfValue(strTargetServiceData)));
    }

    @When("I drag and drop the category {string} above the category {string}")
    public void iDragAndDropTheCategoryAboveTheCategory(String strSourceCategoryName, String strTargetCategoryName) {
        System.out.println("Configure Services drag category "
                + strSourceCategoryName + " above " + strTargetCategoryName + " >>> :: ");
        Assert.assertTrue(providerPageContainer.configureServicesPage.dragCategoryAbove(
                TestDataUtil.getValue(strSourceCategoryName),
                TestDataUtil.getValue(strTargetCategoryName)));
    }

    @Then("the service {string} should be displayed above the service {string}")
    public void theServiceShouldBeDisplayedAboveTheService(String strAboveServiceData, String strBelowServiceData) {
        System.out.println("Configure Services verify service position >>> :: ");
        Assert.assertTrue(providerPageContainer.configureServicesPage.verifyServiceDisplayedAbove(
                TestDataUtil.getListOfValue(strAboveServiceData),
                TestDataUtil.getListOfValue(strBelowServiceData)));
    }

    @Then("the category {string} should be displayed above the category {string}")
    public void theCategoryShouldBeDisplayedAboveTheCategory(String strAboveCategoryName, String strBelowCategoryName) {
        System.out.println("Configure Services verify category position >>> :: ");
        Assert.assertTrue(providerPageContainer.configureServicesPage.verifyCategoryDisplayedAbove(
                TestDataUtil.getValue(strAboveCategoryName),
                TestDataUtil.getValue(strBelowCategoryName)));
    }

    @When("I clone the service {string}")
    public void iCloneTheService(String strServiceData) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strServiceData);
        System.out.println("Configure Services clone service details >>> :: " + lstDetails);
        Assert.assertTrue(providerPageContainer.configureServicesPage.cloneService(lstDetails));
    }

    @Then("I should see the cloned service displayed as per the existing service {string}")
    public void iShouldSeeTheClonedServiceDisplayedAsPerTheExistingService(String strServiceData) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strServiceData);
        System.out.println("Configure Services verify cloned service >>> :: " + lstDetails);
        Assert.assertTrue(providerPageContainer.configureServicesPage.verifyClonedServiceSaved(lstDetails));
    }

    @When("I edit the service {string} with the updated details {string}")
    public void iEditTheServiceWithTheUpdatedDetails(String strFixtureServiceData, String strEditServiceData) {
        List<String> lstFixture = TestDataUtil.getListOfValue(strFixtureServiceData);
        List<String> lstEditDetails = TestDataUtil.getListOfValue(strEditServiceData);
        System.out.println("Configure Services edit service details >>> :: " + lstEditDetails);
        Assert.assertTrue(providerPageContainer.configureServicesPage.editServiceDetails(lstFixture, lstEditDetails));
    }

    @Then("I should see the service {string} updated on the Configure Services page")
    public void iShouldSeeTheServiceUpdatedOnTheConfigureServicesPage(String strEditServiceData) {
        List<String> lstEditDetails = TestDataUtil.getListOfValue(strEditServiceData);
        System.out.println("Configure Services verify edited service >>> :: " + lstEditDetails);
        Assert.assertTrue(providerPageContainer.configureServicesPage.verifyServiceEditSaved(lstEditDetails));
    }

    @When("I edit the service category {string} to the new name {string}")
    public void iEditTheServiceCategoryToTheNewName(String strOldCategoryName, String strNewCategoryName) {
        System.out.println("Configure Services edit service category >>> :: ");
        Assert.assertTrue(providerPageContainer.configureServicesPage.editServiceCategory(
                TestDataUtil.getValue(strOldCategoryName),
                TestDataUtil.getValue(strNewCategoryName)));
    }

    @When("I delete the service {string}")
    public void iDeleteTheService(String strServiceData) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strServiceData);
        System.out.println("Configure Services delete service details >>> :: " + lstDetails);
        Assert.assertTrue(providerPageContainer.configureServicesPage.deleteService(lstDetails));
    }

    @Then("the service {string} should not be displayed on the Configure Services page")
    public void theServiceShouldNotBeDisplayedOnTheConfigureServicesPage(String strServiceData) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strServiceData);
        System.out.println("Configure Services verify deleted service >>> :: " + lstDetails);
        Assert.assertTrue(providerPageContainer.configureServicesPage.verifyServiceNotDisplayed(lstDetails));
    }

    @When("I delete the service category {string}")
    public void iDeleteTheServiceCategory(String strCategoryName) {
        System.out.println("Configure Services delete service category >>> :: ");
        Assert.assertTrue(providerPageContainer.configureServicesPage
                .deleteServiceCategory(TestDataUtil.getValue(strCategoryName)));
    }

    @Then("the service category {string} should not be displayed on the Configure Services page")
    public void theServiceCategoryShouldNotBeDisplayedOnTheConfigureServicesPage(String strCategoryName) {
        System.out.println("Configure Services verify deleted category >>> :: ");
        Assert.assertTrue(providerPageContainer.configureServicesPage
                .verifyServiceCategoryNotDisplayed(TestDataUtil.getValue(strCategoryName)));
    }

    @When("I copy the pricing for the service {string}")
    public void iCopyThePricingForTheService(String strServiceData) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strServiceData);
        System.out.println("Configure Services copy pricing details >>> :: " + lstDetails);
        Assert.assertTrue(providerPageContainer.configureServicesPage.copyServicePricing(lstDetails));
    }

    @Then("I should see the copied pricing saved for the service {string}")
    public void iShouldSeeTheCopiedPricingSavedForTheService(String strServiceData) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strServiceData);
        System.out.println("Configure Services verify copied pricing >>> :: " + lstDetails);
        Assert.assertTrue(providerPageContainer.configureServicesPage.verifyCopiedPricingSaved(lstDetails));
    }

    @When("I configure the service duration type {string}")
    public void iConfigureTheServiceDurationType(String strServiceData) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strServiceData);
        System.out.println("Configure Services duration type details >>> :: " + lstDetails);
        Assert.assertTrue(providerPageContainer.configureServicesPage.configureServiceDurationType(lstDetails));
    }

    @Then("I should see the duration type saved for the service {string}")
    public void iShouldSeeTheDurationTypeSavedForTheService(String strServiceData) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strServiceData);
        System.out.println("Configure Services verify duration type >>> :: " + lstDetails);
        Assert.assertTrue(providerPageContainer.configureServicesPage.verifyServiceDurationTypeSaved(lstDetails));
    }

    @When("I select the providers for the service {string}")
    public void iSelectTheProvidersForTheService(String strServiceData) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strServiceData);
        System.out.println("Configure Services service providers details >>> :: " + lstDetails);
        Assert.assertTrue(providerPageContainer.configureServicesPage.selectServiceProviders(lstDetails));
    }

    @Then("I should see the service providers saved for the service {string}")
    public void iShouldSeeTheServiceProvidersSavedForTheService(String strServiceData) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strServiceData);
        System.out.println("Configure Services verify service providers >>> :: " + lstDetails);
        Assert.assertTrue(providerPageContainer.configureServicesPage.verifyServiceProvidersSaved(lstDetails));
    }

    @When("I select the locations for the service {string}")
    public void iSelectTheLocationsForTheService(String strServiceData) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strServiceData);
        System.out.println("Configure Services service locations details >>> :: " + lstDetails);
        Assert.assertTrue(providerPageContainer.configureServicesPage.selectServiceLocations(lstDetails));
    }

    @Then("I should see the service locations saved for the service {string}")
    public void iShouldSeeTheServiceLocationsSavedForTheService(String strServiceData) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strServiceData);
        System.out.println("Configure Services verify service locations >>> :: " + lstDetails);
        Assert.assertTrue(providerPageContainer.configureServicesPage.verifyServiceLocationsSaved(lstDetails));
    }

    @When("I enable the service {string}")
    public void iEnableTheService(String strServiceData) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strServiceData);
        System.out.println("Configure Services enable service details >>> :: " + lstDetails);
        Assert.assertTrue(providerPageContainer.configureServicesPage.enableService(lstDetails));
    }

    @Then("I should see the service {string} enabled on the Configure Services page")
    public void iShouldSeeTheServiceEnabledOnTheConfigureServicesPage(String strServiceData) {
        List<String> lstDetails = TestDataUtil.getListOfValue(strServiceData);
        System.out.println("Configure Services verify enabled service >>> :: " + lstDetails);
        Assert.assertTrue(providerPageContainer.configureServicesPage.verifyServiceEnabled(lstDetails));
    }
```

Binding count: 27 (0 `@Given`, 14 `@When`, 13 `@Then`). Required imports
beyond the file's current ones: none (`List`, `TestDataUtil`, `Assert` and
the Cucumber annotations are already imported by `ProviderWebSteps.java`).
Runner: no change — `ConfigureServicesCukes` already selects the whole
`@CONFIGURE_SERVICES` feature (expected dry-run count after this batch:
26 scenarios = 13 svc01a + 11 standalone svc01b scenarios + 2 svc01b
Examples rows).

## 3. `config/testdata/testdata.xlsx` — append-only rows

Proposed in `testdata-append.json` in this folder. 29 new unique keys
(`SVC01_14_*` … `SVC01_26_*`); the workbook itself is NOT edited by this
batch. Existing keys reused: `EMAIL`, `PASSWORD` (Background provider
login). Existing keys whose UAT values are proposed to be COPIED into new
payload fields at append time (same automation-practice entity and
environment; values deliberately not printed here):
`LOCATION` (row 189) for the PP-SVC-01.21 pricing source name, the
PP-SVC-01.24 location and the PP-SVC-01.25 location;
`AUTOMATION_PRACTICE1_DOCTOR_NAMES` (row 119) for the PP-SVC-01.24
provider names (join its list values with `|` inside the payload field).

## 4. `ProviderHomePage.java`

No additions required — the flows reuse the existing
`navigateToProviderHomepage()`, `clickSecureMessaging()` and
`clickAppointmentSetting()` chain through the existing
`As a Provider I am on HomePage and navigate to Configure Services page`
binding.
