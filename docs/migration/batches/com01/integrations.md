# com01 — proposed shared-file additions (PP-COM-01.01–.04, Post to Notice Board)

These edits are **proposal-only**. The shared files are owned by the single
writer (commander); this batch does not edit them. All snippets are exact and
ready to paste into the existing files.

Slash rule check: no proposed binding text contains a literal `/`, so no
`\\/` escaping is required in any annotation below.

Glue note: the runner `NoticeBoardCukes` uses glue `{"Happy_Path_Provider_Web"}`
only. Every proposed binding lives in `ProviderWebSteps`, and the patient-side
Notice Board navigation reuses the existing
`Sanity_Patient_Web.pages.MyHealthCentresPage` instance that
`ProviderPageContainer` already registers (`myHealthCentresPage`, used today
by the Practice Directory `Connect to a Health Centre` binding). No patient
glue package is required.

## 1. `src/test/java/Happy_Path_Provider_Web/ProviderPageContainer.java`

### 1a. Public field (next to the other page fields)

```java
    public NoticeBoardPage noticeBoardPage;
```

### 1b. Initialization inside `initPages()`

```java
        noticeBoardPage = new NoticeBoardPage(driver);
```

(`ProviderPageContainer` already imports
`Happy_Path_Provider_Web.pages.*`, so no new import is needed.)

## 2. `src/test/java/Happy_Path_Provider_Web/stepDefinitions/ProviderWebSteps.java`

New bindings to append (uses the existing constructor-injected
`providerPageContainer`; `Assert`, `TestDataUtil`, `Given`/`When`/`Then`/`And`
imports are already present in the file). None of these texts collide with an
existing expression in `ProviderWebSteps.java` (checked 2026-12-03; the only
existing "notice" bindings in the file are "Minimum notice for Cancellation",
which is unrelated). The Background login step reuses the existing binding
`As a user Iam on Provider login and I enter {string} and {string} for Provider`
(`ProviderWebSteps.java`, line 138) and the patient login step reuses
`As a user Iam on Patient login page and I enter {string} and {string} for Patient`
(line 155) — no new login bindings.

```java
    // ------------------------------------------------------------------
    // Post to Notice Board, PP-COM-01.01-.04, batch com01. Convention-based
    // locators, pending live certification (docs/migration/batches/com01).
    // ------------------------------------------------------------------

    @Given("As a Provider I am on HomePage and navigate to the Post to Notice Board page")
    public void asAProviderIAmOnHomePageAndNavigateToThePostToNoticeBoardPage() {
        Assert.assertTrue(providerPageContainer.noticeBoardPage.navigateToPostNoticeBoard());
    }

    @When("I create a new post for health centre {string} with existing content type {string} and content header {string} and message {string}")
    public void iCreateANewPostForHealthCentreWithExistingContentTypeAndContentHeaderAndMessage(
            String strHealthCentre, String strContentType, String strContentHeader, String strMessage) {
        Assert.assertTrue(providerPageContainer.noticeBoardPage.createPostWithExistingTypeAndHeader(
                TestDataUtil.getValue(strHealthCentre),
                TestDataUtil.getValue(strContentType),
                TestDataUtil.getValue(strContentHeader),
                TestDataUtil.getValue(strMessage)));
    }

    @And("I preview the post and publish it")
    public void iPreviewThePostAndPublishIt() {
        Assert.assertTrue(providerPageContainer.noticeBoardPage.previewAndPublishCreatedPost());
    }

    @When("I create a new post for health centre {string} with new content type {string} and new content header {string} and message {string} and publish it")
    public void iCreateANewPostForHealthCentreWithNewContentTypeAndNewContentHeaderAndMessageAndPublishIt(
            String strHealthCentre, String strContentType, String strContentHeader, String strMessage) {
        Assert.assertTrue(providerPageContainer.noticeBoardPage.createPostWithNewTypeAndHeader(
                TestDataUtil.getValue(strHealthCentre),
                TestDataUtil.getValue(strContentType),
                TestDataUtil.getValue(strContentHeader),
                TestDataUtil.getValue(strMessage)));
        Assert.assertTrue(providerPageContainer.noticeBoardPage.publishCreatedPost());
    }

    @And("I edit the automation-owned post with content type {string} and content header {string} and message {string}")
    public void iEditTheAutomationOwnedPostWithContentTypeAndContentHeaderAndMessage(
            String strContentType, String strContentHeader, String strMessage) {
        Assert.assertTrue(providerPageContainer.noticeBoardPage.editAutomationOwnedPost(
                TestDataUtil.getValue(strContentType),
                TestDataUtil.getValue(strContentHeader),
                TestDataUtil.getValue(strMessage)));
    }

    @And("I save the edited post")
    public void iSaveTheEditedPost() {
        Assert.assertTrue(providerPageContainer.noticeBoardPage.saveEditedPost());
    }

    @And("I click the Delete action on the automation-owned post")
    public void iClickTheDeleteActionOnTheAutomationOwnedPost() {
        Assert.assertTrue(providerPageContainer.noticeBoardPage.deleteAutomationOwnedPost());
    }

    @And("I confirm the post deletion")
    public void iConfirmThePostDeletion() {
        Assert.assertTrue(providerPageContainer.noticeBoardPage.confirmPostDeletion());
    }

    @Then("I should see the post created successfully on the Notice Board")
    public void iShouldSeeThePostCreatedSuccessfullyOnTheNoticeBoard() {
        Assert.assertTrue(providerPageContainer.noticeBoardPage.verifyPostCreatedOnNoticeBoard());
    }

    @Then("I should see the edited post changes on the Notice Board")
    public void iShouldSeeTheEditedPostChangesOnTheNoticeBoard() {
        Assert.assertTrue(providerPageContainer.noticeBoardPage.verifyPostEditedOnNoticeBoard());
    }

    @Then("I should see the post removed from the Notice Board")
    public void iShouldSeeThePostRemovedFromTheNoticeBoard() {
        Assert.assertTrue(providerPageContainer.noticeBoardPage.verifyPostRemovedFromNoticeBoard());
    }

    @When("I open the patient Notice Board under My Health Centre")
    public void iOpenThePatientNoticeBoardUnderMyHealthCentre() {
        // Reuse: the patient Notice Board navigation already exists on the
        // container-registered MyHealthCentresPage (exact behavior match for
        // "Patient: My Health Centre -> Notice Board").
        Assert.assertTrue(providerPageContainer.myHealthCentresPage.clickNoticeBoard());
    }

    @Then("I should see the notice board post with the published content displayed to the patient")
    public void iShouldSeeTheNoticeBoardPostWithThePublishedContentDisplayedToThePatient() {
        Assert.assertTrue(providerPageContainer.noticeBoardPage.verifyPatientPostDisplayed());
    }

    @Then("I should see the edited notice board post changes displayed to the patient")
    public void iShouldSeeTheEditedNoticeBoardPostChangesDisplayedToThePatient() {
        Assert.assertTrue(providerPageContainer.noticeBoardPage.verifyPatientPostEditedDisplayed());
    }
```

Binding -> feature step usage map:

| Binding text | Feature steps |
| --- | --- |
| `As a Provider I am on HomePage and navigate to the Post to Notice Board page` | `.01`/`.02`/`.03`/`.04` Given (shared, single binding reused) |
| `I create a new post for health centre {string} with existing content type {string} and content header {string} and message {string}` | `.01` When |
| `I preview the post and publish it` | `.01` And |
| `I create a new post for health centre {string} with new content type {string} and new content header {string} and message {string} and publish it` | `.02` When, `.03` When, `.04` When (shared; also the in-scenario automation-owned preparation for edit/delete) |
| `I edit the automation-owned post with content type {string} and content header {string} and message {string}` | `.03` And |
| `I save the edited post` | `.03` And |
| `I click the Delete action on the automation-owned post` | `.04` And |
| `I confirm the post deletion` | `.04` And |
| `I should see the post created successfully on the Notice Board` | `.01` Then, `.02` Then (shared) |
| `I should see the edited post changes on the Notice Board` | `.03` Then |
| `I should see the post removed from the Notice Board` | `.04` Then |
| `I open the patient Notice Board under My Health Centre` | `.01`/`.02`/`.03` And (shared; delegates to the existing `myHealthCentresPage.clickNoticeBoard()`) |
| `I should see the notice board post with the published content displayed to the patient` | `.01`/`.02` Then (shared) |
| `I should see the edited notice board post changes displayed to the patient` | `.03` Then |

## 3. `config/testdata/testdata.xlsx` (worksheet `Happy_Path_Provider_Web`)

Append-only proposal, rows in `docs/migration/batches/com01/testdata-append.json`.
The workbook itself is not edited by this batch.
