# con01 — Proposed additions to SHARED files

These snippets are **proposals only** — the con01 batch did not edit any shared
file. The single writer (commander) integrates them verbatim or adjusts before
committing. All snippets follow the current style of the owning files.

**Slash rule (PLAN.md rule 1):** none of the con01 binding texts contains a
literal `/`, so no `\/` escaping is required — verified. The `.feature` file
also contains no `/` inside step text.

## 1. `src/test/java/Happy_Path_Provider_Web/ProviderPageContainer.java`

### 1a. Page field registration

Add next to the existing `practiceDirectoryPage` field (line ~71):

```java
    public ConnectedServicesPage connectedServicesPage;
```

(`Happy_Path_Provider_Web.pages.*` is already imported via the wildcard import,
so no new import is required.)

### 1b. Page initialization

In `initPages()`, after `noticeBoardPage = new NoticeBoardPage(driver);`
(line ~129):

```java
        connectedServicesPage = new ConnectedServicesPage(driver);
```

## 2. `src/test/java/Happy_Path_Provider_Web/stepDefinitions/ProviderWebSteps.java`

New bindings for the con01 cases (PP-CON-01.01 and PP-CON-01.02). Append at
the end of the class. No new imports are needed: `Given/When/Then/And`,
`Assert`, `TestDataUtil` and `providerPageContainer` are already imported.

### Binding 1 — Connected Services navigation (Given, PP-CON-01.01 and every PP-CON-01.02 Examples row)

```java
    @Given("As a Provider I am on HomePage and navigate to the Connected Services page")
    public void asAProviderIAmOnHomePageAndNavigateToTheConnectedServicesPage() {
        Assert.assertTrue(providerPageContainer.providerHomePage.navigateToProviderHomepage(),
                "Provider must reach the MMH provider home page");
        Assert.assertTrue(providerPageContainer.connectedServicesPage.navigateToConnectedServices(),
                "Provider must reach the Connected Services page");
    }
```

### Binding 2 — Seek My Health Go to website (PP-CON-01.01 step "Seek My Health → Go to website")

```java
    @When("I click Go to website for the Seek My Health connected service")
    public void iClickGoToWebsiteForTheSeekMyHealthConnectedService() {
        Assert.assertTrue(providerPageContainer.connectedServicesPage
                        .openConnectedServiceWebsite("Seek My Health", "Go to website"),
                "The Seek My Health website must open from the Connected Services page");
    }
```

### Binding 3 — Visit Website per provider (PP-CON-01.02, one Examples row per provider)

```java
    @When("I click Visit Website for the connected service {string}")
    public void iClickVisitWebsiteForTheConnectedService(String strProvider) {
        Assert.assertTrue(providerPageContainer.connectedServicesPage
                        .openConnectedServiceWebsite(strProvider, "Visit Website"),
                "The connected service website must open for the provider " + strProvider);
    }
```

### Binding 4 — destination assertion (PP-CON-01.01 and PP-CON-01.02 expected result: the respective clicked website opens)

```java
    @Then("the connected service website {string} opens")
    public void theConnectedServiceWebsiteOpens(String strExpectedUrl) {
        Assert.assertTrue(providerPageContainer.connectedServicesPage
                        .verifyExternalWebsiteDestination(TestDataUtil.getValue(strExpectedUrl)),
                "The connected service website must open at the expected destination");
    }
```

## 3. Reused bindings (NO new binding needed)

| Feature step | Existing binding |
|---|---|
| `Given As a user Iam on Provider login and I enter {string} and {string} for Provider` (Background) | `ProviderWebSteps.asAUserIamOnProviderLoginAndIEnterAndForProvider` (line ~138) — feature text must match byte-for-byte: `As a user Iam on Provider login and I enter "&EMAIL&" and "&PASSWORD&" for Provider` |
| Provider home navigation | `providerHomePage.navigateToProviderHomepage()` inside the new navigation binding, matching the Practice Directory / Practice Terms pattern. |

## 4. Rejected reuse decisions

- No existing binding touches the provider Connected Services area. The
  patient-side `Sanity_Patient_Web` bindings
  (`SanityWebSteps.navigateToHealthNavigatorResource` etc. over
  `ResourcesPage`) cover the **patient** portal Resources → Connected Services
  journey with hardcoded URLs and their own glue package
  (`Sanity_Patient_Web`, not in the provider runner glue) — different page
  context, behavior and assertions, so no reuse. Their window conventions
  (new window → focus → assert URL → close → refocus) were mirrored in
  `ConnectedServicesPage` instead.
- `Happy_Path_Patient_Web_and_MR.stepDefinitions.WebSteps` binding
  `Navigate to seekmyhealth and verify that it redirects to the correct page`
  navigates from the **patient** Connected Services page, asserts a hardcoded
  URL and closes the window inside the step — different page context and
  contract from PP-CON-01.01, so no reuse.
- `Prod_Execution` Seek My Health bindings (`ProdWebSteps`) open the public
  SMH login page directly by URL with a manual login — the opposite of the
  provider SSO expectation; no reuse.
