# pat06 — proposed shared-file additions (commander applies; batch did NOT edit shared files)

Batch: pat06 — PP-PAT-06.20 (Search Patient – Send a Message: "Send message to patient").
Single checklist case, so every proposal below is scoped to exactly this scenario.

Owned files authored by the batch (already in the working tree, uncommitted):
`src/test/resources/Happy_Path_Provider_Web/Search_Patient_Message.feature` (NEW feature,
1 scenario, tags `@WEB @SEARCH_PATIENT_MESSAGE` / `@PP_PAT_06_20`),
`src/test/java/Happy_Path_Provider_Web/pages/ProviderPatientSearchPage.java` (NEW page —
owns "search patient → open patient record → Send a Message modal → send → provider
Inbox navigation"; extends `cap.common.BasePage`, WebDriver ctor, `super(driver)`),
`src/test/java/Happy_Path_Provider_Web/cukes/SearchPatientMessageCukes.java` (NEW targeted
runner, PracticeDirectoryCukes structure).

None of the new binding texts below contains a literal `/`, so the cucumber-expressions
slash rule (fact f119) does not apply to any of them; the `.feature` steps contain no `/`
either.

## 1. `Happy_Path_Provider_Web/ProviderPageContainer.java` — register the new page

Add the field next to the other provider pages (e.g. after `practiceDirectoryPage`):

```java
    public ProviderPatientSearchPage providerPatientSearchPage;
```

and in `initPages()` (e.g. after `practiceDirectoryPage = new PracticeDirectoryPage(driver);`):

```java
        providerPatientSearchPage = new ProviderPatientSearchPage(driver);
```

`pages/*` is already imported via the existing wildcard import
(`import Happy_Path_Provider_Web.pages.*;`), so no new import is needed.

## 2. `Happy_Path_Provider_Web/stepDefinitions/ProviderWebSteps.java` — append these 8 bindings

All call methods this batch already authored in
`Happy_Path_Provider_Web/pages/ProviderPatientSearchPage.java` (constructor-injected
`providerPageContainer`; `Assert`/`TestDataUtil`/`List` imports already present).
Data contract: `&PAT06_SEARCH_PATIENT&` = 3-field semicolon list
`healthCentre;searchOrder;patientName` (fields 0-2); `&PAT06_SEND_MESSAGE_DETAILS&` =
8-field semicolon list `healthCentre;location;serviceName;role;to;subject;body;attachment`
(fields 0-7, same schema as the existing `RECEIVED_MESSAGE_DETAILS` row 63 so the reused
verification bindings — which read field 5 (subject) — work unchanged). The modal-fill
binding uses fields 1, 2, 5, 6, 7 (Location, Service Name, Subject, Body, Attach file);
fields 0, 3, 4 exist for schema parity and are not consumed by the modal (the modal's
recipient is the searched patient; the source steps list only Location, Service Name,
Subject, Body, Attach file).

```java
    // ===================== PP-PAT-06.20 (batch pat06) — Search Patient: Send a Message =====================

    @Given("As a user I am on Provider Portal homepage and Navigate to Search Patient")
    public void asAUserIAmOnProviderPortalHomepageAndNavigateToSearchPatient() {
        Assert.assertTrue(providerPageContainer.providerPatientSearchPage.navigateToSearchPatient());
    }

    @And("As I enter the Search Patient details {string}")
    public void asIEnterTheSearchPatientDetails(String strSearchDetails) {
        List<String> lstSearchDetails = TestDataUtil.getListOfValue(strSearchDetails);
        System.out.println("Search Patient details >>> :: " + lstSearchDetails);
        Assert.assertTrue(providerPageContainer.providerPatientSearchPage.selectHealthCentre(TestDataUtil.getValue(lstSearchDetails.get(0))));
        Assert.assertTrue(providerPageContainer.providerPatientSearchPage.selectSearchOrder(TestDataUtil.getValue(lstSearchDetails.get(1))));
        Assert.assertTrue(providerPageContainer.providerPatientSearchPage.enterPatientName(TestDataUtil.getValue(lstSearchDetails.get(2))));
    }

    @When("I Click the Search button and verify the search results")
    public void iClickTheSearchButtonAndVerifyTheSearchResults() {
        Assert.assertTrue(providerPageContainer.providerPatientSearchPage.clickSearchButtonAndVerifyResults());
    }

    @And("I open the Patient record from the search results")
    public void iOpenThePatientRecordFromTheSearchResults() {
        List<String> lstSearchDetails = TestDataUtil.getListOfValue("&PAT06_SEARCH_PATIENT&");
        Assert.assertTrue(providerPageContainer.providerPatientSearchPage.openPatientRecord(TestDataUtil.getValue(lstSearchDetails.get(2))));
    }

    @And("I click the Send a Message button on the Patient record")
    public void iClickTheSendAMessageButtonOnThePatientRecord() {
        Assert.assertTrue(providerPageContainer.providerPatientSearchPage.clickSendMessageOnRecord());
    }

    @And("I select the Location, Service Name, Subject, Body and Attach file {string}")
    public void iSelectTheLocationServiceNameSubjectBodyAndAttachFile(String strMessageDetails) {
        List<String> lstMessageDetails = TestDataUtil.getListOfValue(strMessageDetails);
        System.out.println("Send a Message details >>> :: " + lstMessageDetails);
        Assert.assertTrue(providerPageContainer.providerPatientSearchPage.selectMessageLocation(TestDataUtil.getValue(lstMessageDetails.get(1))));
        Assert.assertTrue(providerPageContainer.providerPatientSearchPage.selectMessageServiceName(TestDataUtil.getValue(lstMessageDetails.get(2))));
        Assert.assertTrue(providerPageContainer.providerPatientSearchPage.enterMessageSubject(TestDataUtil.getValue(lstMessageDetails.get(5))));
        Assert.assertTrue(providerPageContainer.providerPatientSearchPage.enterMessageBody(TestDataUtil.getValue(lstMessageDetails.get(6))));
        Assert.assertTrue(providerPageContainer.providerPatientSearchPage.attachMessageFile(TestDataUtil.getValue(lstMessageDetails.get(7))));
    }

    @And("I click the Send Message button and verify the message sent successfully popup")
    public void iClickTheSendMessageButtonAndVerifyTheMessageSentSuccessfullyPopup() {
        Assert.assertTrue(providerPageContainer.providerPatientSearchPage.clickSendMessageAndVerifySentSuccessfully());
    }

    @And("I navigate to the Provider Inbox from the Patient record")
    public void iNavigateToTheProviderInboxFromThePatientRecord() {
        Assert.assertTrue(providerPageContainer.providerPatientSearchPage.navigateToProviderInboxFromRecord());
    }
```

Notes:
- The binding texts are deliberately distinct from the Sanity suite's Search Patient
  bindings (`As a user I am on Doctor portal homepage and Navigate to Search Patient`,
  `As I enter the Search Patient {string}`, `I Click the Search button and verify result` —
  `SanityWebSteps.java:3500/3506/3515`): `NewWebCukes` glues `Happy_Path_Provider_Web` and
  `Sanity_Patient_Web` together, so reusing those exact texts here would create ambiguous
  duplicate step definitions for `New_Happy_Path/04_Profile.feature` under that runner.
  All 8 texts were verified unique against every step definition in `src/test/java`.
- `I open the Patient record from the search results` resolves the patient name from
  `&PAT06_SEARCH_PATIENT&` field 2 so the SAME resolved value that was searched is the
  record that is opened (guidelines 5.4: carry the same resolved value through the flow).
  If the commander prefers an explicit parameter instead, change the annotation to
  `@And("I open the Patient record from the search results for {string}")` and pass the
  key from the feature — both are data-key driven; no hardcoding either way.
- Subject handling: `enterMessageSubject` appends `SharedDriver.strExecutionID` inside
  the page (verified `enterSubjectDoctor` convention, `MessagesPage.java:2815`), which is
  the SAME suffix the two reused verification bindings append on their side
  (`MessagesPage.verifySentMessages` `:2459` and `verifyPatientReceivedMessage` `:1252`),
  so compose and both verifications stay consistent with the single data key.

## 3. Patient-side bindings — NOTHING to propose

Both patient-side expected-result bindings already exist and are EXACT behavior matches
(verified byte-for-byte against their annotations):

- `As a user I am on HomePage and navigate to Inbox` (`WebSteps.java:2998`,
  BROWSER branch: `homePage.clickDashBoard()` + `navigateToHomePage()` +
  `messagesPage.navigateToPatientInboxMessage()`).
- `I verify received {string} in the Patient Inbox` (`WebSteps.java:3015`, BROWSER branch:
  `messagesPage.verifyPatientReceivedMessage(TestDataUtil.getValue(lstMessageDetails.get(5)))`
  — opens the received message in the patient Inbox and asserts the subject, i.e. the
  checklist expected result "Patient must receive the message in inbox").

No new patient page methods are needed; nothing is proposed for patient
`WebSteps.java` or `DemoPageContainer` (all patient pages used are already registered).

## 4. `ProviderHomePage.java` / `ProviderMessagesPage.java` — NO proposals

The batch must not and does not need to touch either file:
- Provider login reuses `As a user Iam on Provider login and I enter {string} and {string}
  for Provider` (`ProviderWebSteps.java:138`).
- Patient login reuses `As a user Iam on Patient login page and I enter {string} and
  {string} for Patient` (`ProviderWebSteps.java:155`).
- Provider sent-items verification reuses `I navigate to Sent items and verify the Sent
  {string}` (patient `WebSteps.java:2983` → `messagesPage.navigateToSentItems()` +
  `verifySentMessages(get(5))`), reached from the provider Inbox page (the batch's own
  `navigateToProviderInboxFromRecord()` lands exactly on the `(//h1[text()='Inbox'])[1]`
  page that `navigateToSentItems()` waits for).

## 5. Glue required by the batch runner

`SearchPatientMessageCukes` uses `glue = {"Happy_Path_Provider_Web", "Happy_Path_Patient_Web_and_MR"}`
(PracticeDirectoryCukes structure). The patient glue package is REQUIRED for the reused
provider-side sent-items verification and the patient-side inbox steps, which live in
`Happy_Path_Patient_Web_and_MR.stepDefinitions.WebSteps`. Complete step → binding map
(line numbers verified at authoring time, branch AICode, HEAD ecba3f5):

| Feature step | Binding location |
|---|---|
| `As a user Iam on Provider login and I enter {string} and {string} for Provider` | `ProviderWebSteps.java:138` (REUSE) |
| `As a user I am on Provider Portal homepage and Navigate to Search Patient` | §2 P1 (NEW) |
| `As I enter the Search Patient details {string}` | §2 P2 (NEW) |
| `I Click the Search button and verify the search results` | §2 P3 (NEW) |
| `I open the Patient record from the search results` | §2 P4 (NEW) |
| `I click the Send a Message button on the Patient record` | §2 P5 (NEW) |
| `I select the Location, Service Name, Subject, Body and Attach file {string}` | §2 P6 (NEW) |
| `I click the Send Message button and verify the message sent successfully popup` | §2 P7 (NEW) |
| `I navigate to the Provider Inbox from the Patient record` | §2 P8 (NEW) |
| `I navigate to Sent items and verify the Sent {string}` | `WebSteps.java:2983` (REUSE) |
| `As a user Iam on Patient login page and I enter {string} and {string} for Patient` | `ProviderWebSteps.java:155` (REUSE) |
| `As a user I am on HomePage and navigate to Inbox` | `WebSteps.java:2998` (REUSE) |
| `I verify received {string} in the Patient Inbox` | `WebSteps.java:3015` (REUSE) |

## 6. `config/testdata/testdata.xlsx` — append-only proposal

See `testdata-append.json` for the 2 proposed new keys (`PAT06_SEARCH_PATIENT`,
`PAT06_SEND_MESSAGE_DETAILS`) and the reused existing keys. The workbook itself is NOT
edited by this batch.
