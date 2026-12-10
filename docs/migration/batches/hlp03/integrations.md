# hlp03 — proposed shared-file additions (commander/single-writer integration)

Branch `AICode` @ `d944441`. Authored batch files (owned, disjoint from shared owners):
- `src/test/resources/Happy_Path_Provider_Web/Provider_Footer.feature` — NEW, 6 scenarios, tags `@WEB @PROVIDER_FOOTER` + per-case `@PP_HLP_03_01/.02/.03/.04/.06/.07`.
- `src/test/java/Happy_Path_Provider_Web/pages/ProviderFooterPage.java` — NEW page (extends `cap.common.BasePage`, WebDriver ctor, `super(driver)`); mirrors the live-certified `LoginPage` footer pattern.
- `src/test/java/Happy_Path_Provider_Web/cukes/ProviderFooterCukes.java` — NEW targeted runner.
- `ProviderHomePage.java` needs **no** additions: a full-content search found no existing footer/Support/FAQ/copyright/Help members to reuse or extend.

The additions below are **required before the runner dry-run resolves every
step**. Without them the dry-run selects 6 scenarios and resolves only the
Background login steps; every new When/Then/And step is undefined (its
binding is proposed here).

Line numbers in `ProviderWebSteps.java` / `ProviderPageContainer.java` are
intentionally NOT pinned: parallel batch sessions were appending to
`ProviderWebSteps.java` during this batch's authoring window (the login-footer
block moved from ~line 3075 to ~3111 between two reads), and
`ProviderPageContainer.java` is dirty from another batch. Anchor by the
existing login-footer block / `initPages()` / after-hook code shown below,
not by line number.

No `/` occurs in any new binding text, so the cucumber-expressions slash
rule (escape as `\/`) does not apply to this batch.

## 1. `src/test/java/Happy_Path_Provider_Web/stepDefinitions/ProviderWebSteps.java`

Append inside the class body, immediately after the existing login-footer
block (`private static String loginFooterData(...)` — currently near the end
of the class). Same style/constructor as existing bindings:

```java
    // Provider portal footer (logged in): PP-HLP-03.01-.04, .06, .07.
    @When("I open the provider portal footer link {string}")
    public void openProviderPortalFooterLink(String labelKey) {
        providerPageContainer.providerFooterPage.openFooterLink(providerFooterData(labelKey));
    }

    @Then("the provider portal footer destination matches {string} and displays {string}")
    public void verifyProviderPortalFooterDestination(String urlKey, String contentKey) {
        String expectedUrl = providerFooterData(urlKey);
        String expectedContent = providerFooterData(contentKey);
        // Wait for the destination content before checking the URL, mirroring
        // the login-footer binding (policy links redirect to the canonical host).
        String actualContent = providerPageContainer.providerFooterPage.destinationText(expectedContent);
        Assert.assertEquals(providerPageContainer.providerFooterPage.destinationUrl(), expectedUrl,
                "The provider portal footer link must open its expected destination");
        Assert.assertEquals(actualContent, expectedContent,
                "The destination must display its expected content");
    }

    @And("the provider portal footer destination must present a ready support form without submitting it")
    public void verifyProviderPortalFooterSupportForm() {
        // LIVE BOUNDARY: the form is only verified present and reachable;
        // submitting it would send a live message outside the authorized scope.
        Assert.assertTrue(providerPageContainer.providerFooterPage.destinationFormPresent(),
                "The Support destination must present its contact form ready for input");
    }

    @Then("the provider portal footer shows copyright {string}")
    public void verifyProviderPortalFooterCopyright(String copyrightKey) {
        Assert.assertEquals(providerPageContainer.providerFooterPage.copyrightText(),
                providerFooterData(copyrightKey),
                "The provider portal footer must display the expected copyright notice");
    }

    private static String providerFooterData(String expression) {
        String value = TestDataUtil.getValue(expression);
        String unresolved = expression.replace("&", "");
        if (value == null || value.trim().isEmpty() || value.equals(expression) || value.equals(unresolved)) {
            throw new IllegalArgumentException("Missing provider footer test data for " + expression
                    + "; select a populated environment column in Happy_Path_Provider_Web");
        }
        return value.trim();
    }
```

Notes:
- The four expressions deliberately differ from the live-certified login
  expressions (`I open provider login footer link {string}` /
  `the provider login footer destination matches {string} and displays {string}` /
  `the provider login footer shows copyright {string}`): every occurrence of
  `provider login footer` is `provider portal footer` here, plus a leading
  `the` in the When-step. No cross-match is possible; the login-page footer
  bindings and `LoginPage` are untouched.
- `providerFooterData` mirrors `loginFooterData` (a dedicated helper keeps the
  error message truthful for footer keys; it does not reuse the login helper's
  "Missing login test data" wording).

## 2. `src/test/java/Happy_Path_Provider_Web/ProviderPageContainer.java`

Three additions (this file is shared and was already dirty from a parallel
batch — apply against its then-current content):

a) Field declaration (next to `public LoginPage loginPage;`):

```java
    public ProviderFooterPage providerFooterPage;
```

b) Registration inside `initPages()` (next to `loginPage = new LoginPage(driver);`):

```java
        providerFooterPage = new ProviderFooterPage(driver);
```

c) Window cleanup in the `@After("@WEB")` hook's `finally` block, mirroring the
existing `@LOGIN_PAGE` branch (footer links may open destination windows that
must not leak into the next scenario):

```java
            if (scenario.getSourceTagNames().contains("@LOGIN_PAGE") && loginPage != null) {
                loginPage.restoreLoginWindow();
            }
            if (scenario.getSourceTagNames().contains("@PROVIDER_FOOTER") && providerFooterPage != null) {
                providerFooterPage.restorePortalWindow();
            }
```

## 3. Testdata workbook

Append the 16 proposed rows from `testdata-append.json`
(`HLP03_SUPPORT_LINK_LABEL/URL/TEXT`, `HLP03_FAQ_LINK_LABEL/URL/TEXT`,
`HLP03_TERMS_LINK_LABEL/URL/TEXT`, `HLP03_PRIVACY_LINK_LABEL/URL/TEXT`,
`HLP03_SECURITY_LINK_LABEL/URL/TEXT`, `HLP03_COPYRIGHT_TEXT`) after the last
occupied content row of the `Happy_Path_Provider_Web` worksheet (currently
row 1129), preserving all existing rows. No existing key is modified.
The Background reuses the existing `EMAIL` / `PASSWORD` keys untouched.

## 4. Runner / feature

Nothing to integrate: `ProviderFooterCukes` is self-contained
(`features = Provider_Footer.feature`, `glue = {"Happy_Path_Provider_Web"}`,
`tags = "@PROVIDER_FOOTER"`, plugins `reports/WEB/provider-footer.*`,
`rerun:target/provider-footer-failed.txt`). It copies the committed
`PracticeDirectoryCukes` structure (including the Extent adapter plugin).

## 5. Validation sequence for the commander

1. Apply §1 and §2, then `mvn -DskipTests test-compile`.
2. Dry run: `-Dapp=Happy_Path_Provider_Web -Drunner=ProviderFooterCukes -Dcucumber.execution.dry-run=true`
   (no `execution_type`) — must select **6 scenarios** and resolve every step.
3. Append §3 rows before any live execution; blank PROD/PREPROD values keep
   those environments blocked.
4. Delete `target/test-classes/java/` if the "Prohibited package name: java.*"
   trap reappears (PLAN.md known trap).
