# con02 — Proposed additions to SHARED FILES

These snippets are **proposals only** — the con02 batch did not edit any shared
file. The single writer (commander) integrates them verbatim or adjusts before
committing. All snippets follow the current style of the owning files.

**Slash rule (PLAN.md rule 1):** none of the con02 binding texts contains a
literal `/`, so no `\/` escaping is required — verified. The `.feature` file
also contains no `/` inside step text.

**Order note:** integrate the con01 container registration
(`connectedServicesPage`) together with (or before) these bindings — every
con02 binding calls `providerPageContainer.connectedServicesPage`.

## 1. `src/test/java/Happy_Path_Provider_Web/ProviderPageContainer.java`

No additional container change belongs to con02. The
`ConnectedServicesPage` field registration and initialization are proposed by
the con01 batch (`docs/migration/batches/con01/integrations.md`, sections 1a
and 1b) and serve both batches.

## 2. `src/test/java/Happy_Path_Provider_Web/stepDefinitions/ProviderWebSteps.java`

New bindings for the con02 cases (PP-CON-02.01 to PP-CON-02.05). Append at
the end of the class, after the con01 bindings. No new imports are needed:
`Given/When/Then/And`, `Assert`, `TestDataUtil`, `List` and
`providerPageContainer` are already imported.

### Binding 1 — left-menu Seek My Health launch (PP-CON-02.01 step 1)

```java
    @Given("As a Provider I am on HomePage and navigate to Seek My Health from the left menu")
    public void asAProviderIAmOnHomePageAndNavigateToSeekMyHealthFromTheLeftMenu() {
        Assert.assertTrue(providerPageContainer.providerHomePage.navigateToProviderHomepage(),
                "Provider must reach the MMH provider home page");
        Assert.assertTrue(providerPageContainer.connectedServicesPage.openSeekMyHealthFromLeftMenu(),
                "Seek My Health must open in a new window from the provider left menu");
    }
```

### Binding 2 — SSO assertion with cleanup (PP-CON-02.01 expected result; terminal step of the scenario)

```java
    @Then("the Seek My Health page {string} opens in a new window without a second login")
    public void theSeekMyHealthPageOpensInANewWindowWithoutASecondLogin(String strExpectedUrl) {
        Assert.assertTrue(providerPageContainer.connectedServicesPage
                        .verifySeekMyHealthOpenedWithoutLogin(TestDataUtil.getValue(strExpectedUrl), true),
                "Seek My Health must open in a new window without a second login");
    }
```

### Binding 3 — combined SSO precondition (PP-CON-02.02 to PP-CON-02.05 precondition "already navigate to Seek My Health page"; keeps the Seek My Health window open for the scenario)

```java
    @Given("As a Provider I am on HomePage and navigate to Seek My Health from the left menu and the page {string} opens in a new window without a second login")
    public void asAProviderIAmOnHomePageAndNavigateToSeekMyHealthAndThePageOpensInANewWindowWithoutASecondLogin(String strExpectedUrl) {
        Assert.assertTrue(providerPageContainer.providerHomePage.navigateToProviderHomepage(),
                "Provider must reach the MMH provider home page");
        Assert.assertTrue(providerPageContainer.connectedServicesPage.openSeekMyHealthFromLeftMenu(),
                "Seek My Health must open in a new window from the provider left menu");
        Assert.assertTrue(providerPageContainer.connectedServicesPage
                        .verifySeekMyHealthOpenedWithoutLogin(TestDataUtil.getValue(strExpectedUrl), false),
                "Seek My Health must open in a new window without a second login");
    }
```

### Binding 4 — profile picture click (PP-CON-02.02 step 1)

```java
    @When("I click the profile picture on the Seek My Health page")
    public void iClickTheProfilePictureOnTheSeekMyHealthPage() {
        Assert.assertTrue(providerPageContainer.connectedServicesPage.clickSeekMyHealthProfilePicture(),
                "The profile picture must be clickable on the Seek My Health page");
    }
```

### Binding 5 — SSO back to MMH (PP-CON-02.02 expected result)

```java
    @Then("I am returned to the MMH provider dashboard without a second login")
    public void iAmReturnedToTheMmhProviderDashboardWithoutASecondLogin() {
        Assert.assertTrue(providerPageContainer.connectedServicesPage.verifyReturnToMmhDashboard(),
                "The provider must be navigated back to the MMH dashboard without a login");
    }
```

### Binding 6 — browse sections (PP-CON-02.03 step 1)

```java
    @When("I browse the Seek My Health sections {string}")
    public void iBrowseTheSeekMyHealthSections(String strSections) {
        List<String> lstSections = TestDataUtil.getListOfValue(strSections);
        System.out.println("Seek My Health sections >>> :: " + lstSections);
        Assert.assertTrue(providerPageContainer.connectedServicesPage.browseSeekMyHealthSections(lstSections),
                "Every Seek My Health section must open and show its articles");
    }
```

### Binding 7 — search and open article (PP-CON-02.03 step 2, PP-CON-02.04 step 1, PP-CON-02.05 step 1)

```java
    @When("I search for the article {string} and open it")
    public void iSearchForTheArticleAndOpenIt(String strSearchTerm) {
        Assert.assertTrue(providerPageContainer.connectedServicesPage
                        .searchArticleAndOpen(TestDataUtil.getValue(strSearchTerm)),
                "The searched article must be found and opened");
    }
```

### Binding 8 — matching and related articles (PP-CON-02.03 expected result; terminal step)

```java
    @Then("the matching article {string} is displayed with related articles")
    public void theMatchingArticleIsDisplayedWithRelatedArticles(String strSearchTerm) {
        Assert.assertTrue(providerPageContainer.connectedServicesPage
                        .verifyArticleWithRelatedArticles(TestDataUtil.getValue(strSearchTerm)),
                "The matching article must be displayed with related articles");
    }
```

### Binding 9 — bookmark icon (PP-CON-02.04 step 2)

```java
    @And("I click the bookmark icon on the article")
    public void iClickTheBookmarkIconOnTheArticle() {
        Assert.assertTrue(providerPageContainer.connectedServicesPage.clickBookmarkIcon(),
                "The article must be bookmarked through the bookmark icon");
    }
```

### Binding 10 — My Bookmarks (PP-CON-02.04 step 2)

```java
    @And("I open My Bookmarks")
    public void iOpenMyBookmarks() {
        Assert.assertTrue(providerPageContainer.connectedServicesPage.openMyBookmarks(),
                "My Bookmarks must open and list the bookmark entries");
    }
```

### Binding 11 — bookmarked article displayed (PP-CON-02.04 expected result 1)

```java
    @Then("the bookmarked article {string} is displayed in My Bookmarks")
    public void theBookmarkedArticleIsDisplayedInMyBookmarks(String strSearchTerm) {
        Assert.assertTrue(providerPageContainer.connectedServicesPage
                        .verifyBookmarkedArticle(TestDataUtil.getValue(strSearchTerm)),
                "The respective article must be displayed in the bookmark section");
    }
```

### Binding 12 — print (PP-CON-02.04 step 2 "Print")

```java
    @When("I print the bookmarked article")
    public void iPrintTheBookmarkedArticle() {
        Assert.assertTrue(providerPageContainer.connectedServicesPage.openBookmarkedArticleAndPrint(),
                "The bookmarked article must be opened and its print triggered");
    }
```

### Binding 13 — print works (PP-CON-02.04 expected result 2; terminal step)

```java
    @Then("the article print completes and the bookmarked article is still displayed")
    public void theArticlePrintCompletesAndTheBookmarkedArticleIsStillDisplayed() {
        Assert.assertTrue(providerPageContainer.connectedServicesPage.verifyArticleAfterPrint(),
                "The print functionality must work and leave the bookmarked article displayed");
    }
```

### Binding 14 — Share (PP-CON-02.05 step 1)

```java
    @And("I click Share on the article")
    public void iClickShareOnTheArticle() {
        Assert.assertTrue(providerPageContainer.connectedServicesPage.clickShareOnArticle(),
                "The share options must be available on the article");
    }
```

### Binding 15 — Facebook option (PP-CON-02.05 step 2)

```java
    @And("I click the Facebook share option")
    public void iClickTheFacebookShareOption() {
        Assert.assertTrue(providerPageContainer.connectedServicesPage.clickShareOption("Facebook"),
                "The Facebook share option must be clicked");
    }
```

### Binding 16 — Whatsapp option (PP-CON-02.05 step 3)

```java
    @And("I click the Whatsapp share option")
    public void iClickTheWhatsappShareOption() {
        Assert.assertTrue(providerPageContainer.connectedServicesPage.clickShareOption("Whatsapp"),
                "The Whatsapp share option must be clicked");
    }
```

### Binding 17 — LinkedIn option (PP-CON-02.05 step 4)

```java
    @And("I click the LinkedIn share option")
    public void iClickTheLinkedInShareOption() {
        Assert.assertTrue(providerPageContainer.connectedServicesPage.clickShareOption("LinkedIn"),
                "The LinkedIn share option must be clicked");
    }
```

### Binding 18 — share destination (PP-CON-02.05 expected results 1-3)

```java
    @Then("the browser navigates to {string} to share the article")
    public void theBrowserNavigatesToToShareTheArticle(String strExpectedUrl) {
        Assert.assertTrue(providerPageContainer.connectedServicesPage
                        .verifyShareSiteDestination(TestDataUtil.getValue(strExpectedUrl)),
                "The browser must navigate to the share site URL to share the article");
    }
```

### Binding 19 — return from share site (between the Facebook/Whatsapp/LinkedIn checks)

```java
    @And("I return to the article from the share site")
    public void iReturnToTheArticleFromTheShareSite() {
        Assert.assertTrue(providerPageContainer.connectedServicesPage.returnToArticleFromShareSite(),
                "The article window must be reachable again after the share site navigation");
    }
```

### Binding 20 — Copy Link (PP-CON-02.05 step 5)

```java
    @When("I click the Copy Link share option")
    public void iClickTheCopyLinkShareOption() {
        Assert.assertTrue(providerPageContainer.connectedServicesPage.clickShareOption("Copy Link"),
                "The Copy Link share option must be clicked");
    }
```

### Binding 21 — link copied (PP-CON-02.05 expected result 4, first half)

```java
    @Then("the article link is copied successfully")
    public void theArticleLinkIsCopiedSuccessfully() {
        Assert.assertTrue(providerPageContainer.connectedServicesPage.verifyArticleLinkCopied(),
                "The article link must be copied successfully");
    }
```

### Binding 22 — copied link opens the article in another window (PP-CON-02.05 expected result 4, second half; terminal step)

```java
    @And("the copied article link opens the respective article page in another window")
    public void theCopiedArticleLinkOpensTheRespectiveArticlePageInAnotherWindow() {
        Assert.assertTrue(providerPageContainer.connectedServicesPage.openCopiedArticleLinkInNewWindow(),
                "The copied article link must open the respective article page in another window");
    }
```

## 3. Reused bindings (NO new binding needed)

| Feature step | Existing binding |
|---|---|
| `Given As a user Iam on Provider login and I enter {string} and {string} for Provider` (Background) | `ProviderWebSteps.asAUserIamOnProviderLoginAndIEnterAndForProvider` (line ~138) |
| Provider home navigation | `providerHomePage.navigateToProviderHomepage()` inside the new navigation bindings. |
| `the Seek My Health page {string} opens in a new window without a second login` (used as `And` precondition in PP-CON-02.02–.05) | con01-authored batch-internal binding 2 above — Cucumber matches step text regardless of the Gherkin keyword, but con02 scenarios use the combined binding 3 precondition so the Seek My Health window stays open; binding 2's text is used only by PP-CON-02.01 as a terminal `Then`. |

## 4. Rejected reuse decisions

- Suite-wide search found no existing Seek My Health article/bookmark/share
  bindings in any glue package reachable from the provider suite
  (`Happy_Path_Provider_Web`, `Happy_Path_Patient_Web_and_MR`): the patient
  `WebSteps` has only the patient Connected Services navigation binding; the
  `Prod_Execution` bindings cover manual public-site login. All article,
  bookmark, print and share behaviors are therefore new bindings over new
  `ConnectedServicesPage` methods.
- The patient-side `HomePage.navigateseekmyhealth()` method closes the window
  inside the navigation and asserts a hardcoded URL; it cannot express the
  provider SSO keep-open / no-second-login contract, so it was mirrored (not
  reused) via `ConnectedServicesPage.openSeekMyHealthFromLeftMenu()`.
