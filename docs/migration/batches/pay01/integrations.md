# pay01 — proposed shared-file additions

Batch pay01 (PP-PAY-01.01–.04, Merchant Account Setup) owns only its disjoint files:
`Merchant_Account_Setup.feature`, `pages/MerchantAccountSetupPage.java`,
`cukes/MerchantAccountSetupCukes.java`. The additions below are **proposals only** — the
single writer (commander) integrates them into the shared files, then compiles and dry-runs.

All proposed binding texts were checked against the current `ProviderWebSteps.java`:
no duplicates, and none contains a literal `/` (cucumber-expressions slash rule, fact f119),
so no `\/` escaping is required anywhere in this batch.

## 1. `ProviderPageContainer.java`

### 1a. Field declaration (after `onlinePaymentsSettingPage`)

```java
public MerchantAccountSetupPage merchantAccountSetupPage;
```

### 1b. `initPages()` initialization (after the `onlinePaymentsSettingPage` line)

```java
merchantAccountSetupPage = new MerchantAccountSetupPage(driver);
```

## 2. `ProviderWebSteps.java` — new bindings

Append inside the existing `ProviderWebSteps` class (no new imports needed: `Assert`,
`TestDataUtil`, `providerPageContainer` are already in scope).

```java
@Given("As a Provider I am on HomePage and navigate to Setup Online Payments Merchant Account Setup page")
public void asAProviderIAmOnHomePageAndNavigateToSetupOnlinePaymentsMerchantAccountSetupPage() {
    Assert.assertTrue(providerPageContainer.providerHomePage.navigateToProviderHomepage());
    Assert.assertTrue(providerPageContainer.providerHomePage.clickSetupOnlinePayments());
    Assert.assertTrue(providerPageContainer.merchantAccountSetupPage.clickMerchantAccountSetup());
}

@And("I accept the Merchant Account Setup terms and conditions and click Next")
public void iAcceptTheMerchantAccountSetupTermsAndConditionsAndClickNext() {
    Assert.assertTrue(providerPageContainer.merchantAccountSetupPage.acceptTermsAndClickNext());
}

@And("I click Edit and select the health centre {string}")
public void iClickEditAndSelectTheHealthCentre(String strHealthCentre) {
    Assert.assertTrue(providerPageContainer.merchantAccountSetupPage.clickEditButton());
    Assert.assertTrue(providerPageContainer.merchantAccountSetupPage.selectHealthCentre(TestDataUtil.getValue(strHealthCentre)));
}

@And("I enter the merchant account details {string} and click Save")
public void iEnterTheMerchantAccountDetailsAndClickSave(String strMerchantAccountDetails) {
    Assert.assertTrue(providerPageContainer.merchantAccountSetupPage.enterMerchantAccountDetails(TestDataUtil.getListOfValue(strMerchantAccountDetails)));
    Assert.assertTrue(providerPageContainer.merchantAccountSetupPage.clickSaveButton());
}

@When("I click Activate and Submit Request for the merchant account")
public void iClickActivateAndSubmitRequestForTheMerchantAccount() {
    Assert.assertTrue(providerPageContainer.merchantAccountSetupPage.clickActivateAndSubmitRequest());
}

@When("I click Inactivate and Submit Request for the merchant account")
public void iClickInactivateAndSubmitRequestForTheMerchantAccount() {
    Assert.assertTrue(providerPageContainer.merchantAccountSetupPage.clickInactivateAndSubmitRequest());
}

@Then("I should see the merchant account activation success {string}")
public void iShouldSeeTheMerchantAccountActivationSuccess(String strExpectedMessage) {
    Assert.assertTrue(providerPageContainer.merchantAccountSetupPage.verifyMerchantAccountRequestResult(TestDataUtil.getValue(strExpectedMessage)));
}

@And("I verify the appointment booking payment options are displayed for the health centre {string}")
public void iVerifyTheAppointmentBookingPaymentOptionsAreDisplayedForTheHealthCentre(String strHealthCentre) {
    Assert.assertTrue(providerPageContainer.merchantAccountSetupPage.verifyAppointmentPaymentOptionsDisplayedAtLocation(TestDataUtil.getValue(strHealthCentre)));
}

@And("I verify the appointment booking payment options are not displayed for the health centre {string}")
public void iVerifyTheAppointmentBookingPaymentOptionsAreNotDisplayedForTheHealthCentre(String strHealthCentre) {
    Assert.assertTrue(providerPageContainer.merchantAccountSetupPage.verifyAppointmentPaymentOptionsHiddenAtLocation(TestDataUtil.getValue(strHealthCentre)));
}

@And("I verify the RRP payment options are displayed for the health centre {string}")
public void iVerifyTheRRPPaymentOptionsAreDisplayedForTheHealthCentre(String strHealthCentre) {
    Assert.assertTrue(providerPageContainer.merchantAccountSetupPage.verifyRRPPaymentOptionsDisplayedAtLocation(TestDataUtil.getValue(strHealthCentre)));
}

@And("I verify the RRP online payment options are not displayed for the health centre {string}")
public void iVerifyTheRRPOnlinePaymentOptionsAreNotDisplayedForTheHealthCentre(String strHealthCentre) {
    Assert.assertTrue(providerPageContainer.merchantAccountSetupPage.verifyRRPPaymentOptionsHiddenAtLocation(TestDataUtil.getValue(strHealthCentre)));
}
```

Notes for the single writer:

- No existing binding matched the merchant account flow; the navigation binding reuses the
  existing verified `ProviderHomePage.navigateToProviderHomepage()` and
  `ProviderHomePage.clickSetupOnlinePayments()` methods instead of duplicating them.
- The downstream verification bindings are deliberately **location-aware** new bindings
  (`... for the health centre {string}`) because the four source cases differ only by
  Location X/Y, and the existing OnlinePaymentSettings verification bindings
  (`I navigate to Appointment setting page verify the Payonline or Payhealthcentre options ...`,
  `I navigate to RRP setting page verify ...`) take no location parameter and therefore cannot
  distinguish X from Y. The page methods mirror those verified locator conventions.
- Data contracts: `{string}` scalars resolve via `TestDataUtil.getValue`, the merchant account
  details semicolon list via `TestDataUtil.getListOfValue` (4 fields — schema documented in
  `testdata-append.json`).
