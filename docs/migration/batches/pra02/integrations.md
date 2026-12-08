# pra02 — Proposed additions to SHARED files

These snippets are **proposals only** — the pra02 batch did not edit any shared
file. The single writer (commander) integrates them verbatim or adjusts before
committing. All snippets follow the current style of the owning files.

## 1. `src/test/java/Happy_Path_Provider_Web/ProviderPageContainer.java`

### 1a. Page field registration

Add next to the existing `practiceDirectoryPage` field (line ~56):

```java
    public PracticeTermsPage practiceTermsPage;
```

(`Happy_Path_Provider_Web.pages.*` is already imported via the wildcard import,
so no new import is required.)

### 1b. Page initialization

In `initPages()`, after `practiceDirectoryPage=new PracticeDirectoryPage(driver);`
(line ~107):

```java
        practiceTermsPage = new PracticeTermsPage(driver);
```

## 2. `src/test/java/Happy_Path_Provider_Web/stepDefinitions/ProviderWebSteps.java`

New bindings for the pra02 module. Append at the end of the class (after the
existing Practice Directory bindings that end around line 2069). No new imports
are needed: `Given/When/Then/And`, `Assert`, `TestDataUtil` and
`providerPageContainer` are already imported. **None of the binding texts
contains a `/`, so the cucumber-expressions slash rule does not apply here.**

### Binding 1 — navigation (Given, all 4 scenarios)

```java
    @Given("As a Provider I am on HomePage and navigate to Online Practice T&Cs")
    public void asAProviderIAmOnHomePageAndNavigateToOnlinePracticeTCs() {
        Assert.assertTrue(providerPageContainer.providerHomePage.navigateToProviderHomepage(),
                "Provider must reach the MMH provider home page");
        Assert.assertTrue(providerPageContainer.practiceTermsPage.navigateToPracticeTerms(),
                "Provider must reach the Online Practice T&Cs page");
    }
```

### Binding 2 — select health centre and Edit (PP-PRA-02.01/.02/.03)

```java
    @When("I select the health centre {string} and click Edit in the practice terms setup")
    public void iSelectTheHealthCentreAndClickEditInThePracticeTermsSetup(String strHealthCentre) {
        Assert.assertTrue(providerPageContainer.practiceTermsPage
                        .selectHealthCentreAndEdit(TestDataUtil.getValue(strHealthCentre)),
                "The practice terms editor must open for the selected health centre");
    }
```

### Binding 3 — change text and Save as Final (PP-PRA-02.01, also reused by .03)

```java
    @And("I change the practice terms text to {string} and click Save as Final")
    public void iChangeThePracticeTermsTextToAndClickSaveAsFinal(String strTermsText) {
        Assert.assertTrue(providerPageContainer.practiceTermsPage
                        .changeTermsTextAndSaveAsFinal(TestDataUtil.getValue(strTermsText)),
                "The practice terms must be saved as Final");
    }
```

### Binding 4 — Last Updated verification (PP-PRA-02.01 expected result)

```java
    @Then("the practice terms Last Updated date and time is updated")
    public void thePracticeTermsLastUpdatedDateAndTimeIsUpdated() {
        Assert.assertTrue(providerPageContainer.practiceTermsPage.verifyLastUpdatedChanged(),
                "The practice terms Last Updated date/time must change after Save as Final");
    }
```

### Binding 5 — change text and Save as Draft (PP-PRA-02.02)

```java
    @And("I change the practice terms text to {string} and click Save as Draft")
    public void iChangeThePracticeTermsTextToAndClickSaveAsDraft(String strTermsText) {
        Assert.assertTrue(providerPageContainer.practiceTermsPage
                        .changeTermsTextAndSaveAsDraft(TestDataUtil.getValue(strTermsText)),
                "The practice terms must be saved as Draft");
    }
```

### Binding 6 — draft-only verification (PP-PRA-02.02 expected result)

```java
    @Then("the practice terms are saved as draft only and not published")
    public void thePracticeTermsAreSavedAsDraftOnlyAndNotPublished() {
        Assert.assertTrue(providerPageContainer.practiceTermsPage.verifyTermsSavedAsDraft(),
                "The practice terms must show the draft-saved state and must not be published");
    }
```

### Binding 7 — Mark as Final and Next (PP-PRA-02.03)

```java
    @When("I click Mark as Final and Next in the practice terms setup")
    public void iClickMarkAsFinalAndNextInThePracticeTermsSetup() {
        Assert.assertTrue(providerPageContainer.practiceTermsPage.clickMarkAsFinalAndNext(),
                "Mark as Final and Next must advance the practice terms publish flow");
    }
```

### Binding 8 — Publish (default) → Save → OK → Continue (PP-PRA-02.03)

```java
    @And("I keep the default Publish option and click Save, OK and Continue in the practice terms setup")
    public void iKeepTheDefaultPublishOptionAndClickSaveOkAndContinueInThePracticeTermsSetup() {
        Assert.assertTrue(providerPageContainer.practiceTermsPage.publishDefaultSaveAndContinue(),
                "The practice terms publish flow must complete through Save, OK and Continue");
    }
```

### Binding 9 — patient-side published terms (PP-PRA-02.03 step 2, expected result)

```java
    @Then("the patient sees the published practice terms {string} in the My Health Centre terms")
    public void thePatientSeesThePublishedPracticeTermsInTheMyHealthCentreTerms(String strTermsText) {
        Assert.assertTrue(providerPageContainer.practiceTermsPage
                        .verifyPatientMyHealthCentreTerms(TestDataUtil.getValue(strTermsText)),
                "The patient My Health Centre must display the published practice terms");
    }
```

### Binding 10 — View Audit and select health centre (PP-PRA-02.04)

```java
    @When("I click View Audit and select the health centre {string} in the practice terms setup")
    public void iClickViewAuditAndSelectTheHealthCentreInThePracticeTermsSetup(String strHealthCentre) {
        Assert.assertTrue(providerPageContainer.practiceTermsPage
                        .clickViewAuditAndSelectHealthCentre(TestDataUtil.getValue(strHealthCentre)),
                "The practice terms audit must open for the selected health centre");
    }
```

### Binding 11 — More Info (PP-PRA-02.04)

```java
    @And("I click More Info for the practice terms audit record")
    public void iClickMoreInfoForThePracticeTermsAuditRecord() {
        Assert.assertTrue(providerPageContainer.practiceTermsPage.clickMoreInfoForAuditRecord(),
                "The practice terms audit More Info view must open");
    }
```

### Binding 12 — audit grid and version (PP-PRA-02.04 expected result)

```java
    @Then("the practice terms audit grid is displayed with the terms version shown")
    public void thePracticeTermsAuditGridIsDisplayedWithTheTermsVersionShown() {
        Assert.assertTrue(providerPageContainer.practiceTermsPage.verifyAuditGridAndVersion(),
                "The practice terms audit grid must be displayed with the terms version shown");
    }
```

## 3. Reused bindings (NO new binding needed)

| Feature step | Existing binding |
|---|---|
| `Given As a user Iam on Provider login and I enter {string} and {string} for Provider` (Background) | `ProviderWebSteps.asAUserIamOnProviderLoginAndIEnterAndForProvider` (line ~138) |
| `And As a user I am on Patient Portal login Page and I enter {string} and {string} For Beta I should see user successfully logs in to the MMH portal` (PP-PRA-02.03 patient login) | `Happy_Path_Patient_Web_and_MR.stepDefinitions.WebSteps.asAUserIAmOnPatientPortalLoginPageAndIEnterAndForBetaIShouldSeeUserSuccessfullyLogsInToTheMMHPortal` (line ~4288) — reachable through the runner glue `Happy_Path_Patient_Web_and_MR` |

## 4. Rejected reuse decisions

- No existing binding touches the provider "Online Practice T&Cs" admin area.
  Suite-wide search for `terms`/`publish` found only patient booking
  T&C-acceptance steps (`I accept the terms & conditions and confirm ...`),
  login footer link steps (`Login_Page.feature`), and
  `cucumber.properties` flags — different behavior, page context and
  assertions, so no reuse.
- Patient "My Health Centre" bindings exist only in `Sanity_Patient_Web`
  (`SanityWebSteps`), which is **not** in the provider runner glue; the
  published-terms assertion is therefore a new `PracticeTermsPage` method
  reached through the container's shared driver, not a cross-suite glue reuse.
