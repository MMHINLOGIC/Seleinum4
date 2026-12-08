# apc09 — proposed shared-file additions (commander applies; batch did NOT edit shared files)

Batch: apc09 — PP-APC-09.01 (Enable), PP-APC-09.02 (Disable)
Owned files authored by the batch (already in the working tree, uncommitted):
`src/test/resources/Happy_Path_Provider_Web/Alternative_Providers.feature` (one scenario appended),
`src/test/java/Happy_Path_Provider_Web/pages/AlternativeProviderPage.java` (one method + import appended),
`src/test/java/Happy_Path_Provider_Web/cukes/AlternativeProviders09Cukes.java` (new targeted runner).

## 1. `stepDefinitions/ProviderWebSteps.java` — append this binding

Append inside class `ProviderWebSteps` (uses the existing constructor-injected
`providerPageContainer`; `TestDataUtil`/`Assert`/`@Then` imports already present).
The step text contains no `/`, so the cucumber-expressions slash rule (fact f119) does not apply.

```java
    @Then("I verify the patient is redirected to the external alternative provider booking page {string}")
    public void iVerifyThePatientIsRedirectedToTheExternalAlternativeProviderBookingPage(String strPortalUrl) {
        Assert.assertTrue(providerPageContainer.alternativeProviderPage.verifyPatientRedirectedToExternalProvider(TestDataUtil.getValue(strPortalUrl)));
    }
```

## 2. `Happy_Path_Provider_Web/Alternative_Providers.feature` — tag additions on EXISTING scenarios only

PP-APC-09.02 is covered EXACTLY by the existing legacy chain (behavior, data and expected
result match; assertion `verifyIsNotDisplayedAlternativeProviderOption` proves "No alternate
provider option"). No new scenario is authored for it (do-not-duplicate). To make that chain
runnable under the batch runner `AlternativeProviders09Cukes` (filter `@ALTERNATIVE_PROVIDERS_09`),
add the tags `@ALTERNATIVE_PROVIDERS_09 @PP_APC_09_02` to the tag line of these four existing
scenarios (tag additions only — no step/text changes). The chain relies on the existing
single-screen design: the runner executes them in file order in one shared browser session.

| # | Existing scenario (disambiguated by position in file, pre-edit line numbers) | Pre-edit line | Existing tag line (append the two tags to it) |
|---|---|---|---|
| 1 | `User Successfully logs in to the MMH Provider Portal.` — the copy immediately BEFORE the provider-side `S2- Disable Alternative Providers` | 122-123 | `@WEB @ALTERNATIVE_PROVIDER @PROVIDER_HAPPY_PATH @PROVIDER_SINGLE_SCREEN` |
| 2 | `S2- Disable Alternative Providers` (provider half: disable + Save + "Changes saved successfully") | 133-134 | `@WEB @PROVIDER_HAPPY_PATH @ALTERNATIVE_PROVIDER @PROVIDER_SINGLE_SCREEN` |
| 3 | `User Successfully logs in to the MMH Patient Portal.` — the copy immediately BEFORE the patient-side `S2- Disable Alternative Providers` | 143-144 | `@WEB @ALTERNATIVE_PROVIDER @PROVIDER_HAPPY_PATH @PROVIDER_SINGLE_SCREEN` |
| 4 | `S2- Disable Alternative Providers` (patient half: option Not displayed) | 156-157 | `@WEB @PROVIDER_HAPPY_PATH @ALTERNATIVE_PROVIDER @PROVIDER_SINGLE_SCREEN` |

Resulting tag line for each of the four scenarios (tags appended, order within the line does not matter):

```gherkin
  @WEB @ALTERNATIVE_PROVIDER @PROVIDER_HAPPY_PATH @PROVIDER_SINGLE_SCREEN @ALTERNATIVE_PROVIDERS_09 @PP_APC_09_02
```

Intentionally NOT tagged: the S1 (Enable) chain scenarios and the other login copies.
PP-APC-09.01 is covered by the batch-authored self-contained scenario (appended at the end of
the feature, tagged `@WEB @ALTERNATIVE_PROVIDER @ALTERNATIVE_PROVIDERS_09 @PP_APC_09_01`), which
adds the missing "patient redirected" assertion that the legacy S1 chain never asserts. Tagging
the S1 chain as well would re-run partial, order-dependent journeys under the batch runner.

## 3. `ProviderPageContainer.java` — no change needed

`alternativeProviderPage` (and the patient `appointmentsPage`/`homePage` used by reused
provider-glue bindings) are already registered in `ProviderPageContainer.initPages()`.
`ProviderHomePage.java` — no change needed (all navigation methods reused).

## 4. Glue required by the batch runner

`AlternativeProviders09Cukes` uses `glue = {"Happy_Path_Provider_Web", "Happy_Path_Patient_Web_and_MR"}`
(copies the `PracticeDirectoryCukes`/`ProviderWebCukes` structure). The patient glue package is
required because the 09.01 scenario and the 09.02 patient-half chain reuse patient-side
bindings that live in `Happy_Path_Patient_Web_and_MR.stepDefinitions.WebSteps`
(`As a user Launch the {string}`, `I enter {string} and {string}`, `I click login button`,
`I should see user successfully logs in to the MMH portal`, `Verify Alternative Provider option displayed {string}`,
`Verify Alternative Provider option Not displayed {string}`, `As a user I am on MMH login Page`,
`I enter {string} and {string} For Beta`, `I click SignIn button`). Both containers share the
same `SharedDriver` browser session, which the existing single-screen scenarios already depend on.

## 5. `config/testdata/testdata.xlsx` — no change needed

No new keys. All inputs reuse existing keys, verified present in the
`Happy_Path_Provider_Web` worksheet (1 row each): `URL`, `PATIENT_USER_LOGIN`,
`PASSWORD FOR DOCTOR`, `EMAIL FOR DOCTOR`, `PASSWORD`, `LOCATION`, `BOOK_VISIT_APPOINTMENT`.
See `testdata-append.json` (empty rows array).
