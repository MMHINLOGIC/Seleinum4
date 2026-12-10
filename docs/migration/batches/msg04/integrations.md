# msg04 — proposed shared-file additions (commander applies; batch did NOT edit shared files)

Batch: msg04 — PP-MSG-04.01 (Allow patient to send message), PP-MSG-04.02 (Do not allow patient
to send message), PP-MSG-04.03 (Do not allow; deliver in regular work hours), PP-MSG-04.04 (Allow
patient to request RRP), PP-MSG-04.05 (Do not allow patient to request RRP).

Owned files authored by the batch (already in the working tree, uncommitted):
`src/test/resources/Happy_Path_Provider_Web/Out_Of_Office_Patient_Impact.feature` (NEW feature file,
5 Scenario Templates — a new file was preferred over appending to `Provider_Messages.feature`
because the scenarios interleave provider settings mutations with patient-portal journeys and
would sit awkwardly after the legacy automatic-reply scenarios),
`src/test/java/Happy_Path_Provider_Web/pages/ProviderMessagesPage.java` (6 new methods + 4 new
locators + 1 private helper APPENDED; every existing member intact),
`src/test/java/Happy_Path_Provider_Web/cukes/OutOfOfficePatientImpactCukes.java` (NEW targeted runner).

None of the new binding texts below contains a literal `/`, so the cucumber-expressions slash rule
(fact f119) does not apply to any of them; the `.feature` steps contain no `/` either.

## 1. `Happy_Path_Provider_Web/stepDefinitions/ProviderWebSteps.java` — append these 5 bindings

All call methods this batch already appended to
`Happy_Path_Provider_Web/pages/ProviderMessagesPage.java` (constructor-injected
`providerPageContainer`; `Assert`/`TestDataUtil` imports already present).

```java
    // ===================== PP-MSG-04 (batch msg04) — Provider Out Of Office patient impact =====================

    @And("I click the Provider Out of Office Settings and Enable Out Of Office Reply option")
    public void iClickTheProviderOutOfOfficeSettingsAndEnableOutOfOfficeReplyOption() {
        Assert.assertTrue(providerPageContainer.providerMessagesPage.selectProviderOutOfOfficeSetting());
        Assert.assertTrue(providerPageContainer.providerMessagesPage.enableProviderOutOfOfficeReply());
    }

    @And("I select the Out Of Office patient message option {string}")
    public void iSelectTheOutOfOfficePatientMessageOption(String strOption) {
        Assert.assertTrue(providerPageContainer.providerMessagesPage.selectProviderOutOfOfficePatientMessageOption(strOption));
    }

    @And("I select the Out Of Office patient RRP request option {string}")
    public void iSelectTheOutOfOfficePatientRRPRequestOption(String strOption) {
        Assert.assertTrue(providerPageContainer.providerMessagesPage.selectProviderOutOfOfficeRRPOption(strOption));
    }

    @And("I enter the Provider Out Of Office message {string}")
    public void iEnterTheProviderOutOfOfficeMessage(String strMessage) {
        Assert.assertTrue(providerPageContainer.providerMessagesPage.enterProviderOutOfOfficeMessage(strMessage));
    }

    @When("I click the Save Button for the Provider Out Of Office settings")
    public void iClickTheSaveButtonForTheProviderOutOfOfficeSettings() {
        Assert.assertTrue(providerPageContainer.providerMessagesPage.saveProviderOutOfOfficeSettings());
    }
```

Notes:
- The first binding deliberately reuses the existing `selectProviderOutOfOfficeSetting()` (expands
  the Out of Office panel and verifies the checkbox is visible) and then calls the new
  `enableProviderOutOfOfficeReply()` (idempotent toggle ON). It is deliberately worded differently
  from the patient-side binding `I click the Out of Office Settings and Enable Out Of Office Reply option`
  (patient `WebSteps.java:2487`), which operates the PATIENT portal's own message settings through
  `demoPageContainer.messagesPage` — not a behavior/page-context match for the provider portal, so it
  was not reused.
- The option values and the out-of-office reply text are resolved inside the page methods via
  `TestDataUtil.getValue("&KEY&")` (existing page convention).

## 2. `Happy_Path_Patient_Web_and_MR/stepDefinitions/WebSteps.java` — append these 7 bindings

These are patient-portal assertions for the expected results of PP-MSG-04.01/.02/.03/.05. The pages
live in `DemoPageContainer` (`messagesPage`, `repeatPrescription`), which the runner already
instantiates through the patient glue package. The bindings wrap new page methods proposed in §3.

```java
    // ===================== PP-MSG-04 (batch msg04) — patient impact of provider Out Of Office =====================

    @Then("I should see the out of office notice {string} on the Patient Compose Message page")
    public void iShouldSeeTheOutOfOfficeNoticeOnThePatientComposeMessagePage(String strMessage) {
        Assert.assertTrue(demoPageContainer.messagesPage.verifyOutOfOfficeNoticeOnCompose(strMessage));
    }

    @When("I select the out of office provider {string} on the Compose Message page")
    public void iSelectTheOutOfOfficeProviderOnTheComposeMessagePage(String strComposeDetails) {
        Assert.assertTrue(demoPageContainer.messagesPage.selectOutOfOfficeProviderForCompose(strComposeDetails));
    }

    @Then("I should see the out of office warning popup {string} with the message body read-only and the Send Message button is greyed out")
    public void iShouldSeeTheOutOfOfficeWarningPopupWithTheMessageBodyReadOnlyAndTheSendMessageButtonIsGreyedOut(String strMessage) {
        Assert.assertTrue(demoPageContainer.messagesPage.verifyOutOfOfficeWarningAndSendDisabled(strMessage));
    }

    @And("I open an older message from the provider in the Patient Inbox and Reply and see the out of office warning popup {string}")
    public void iOpenAnOlderMessageFromTheProviderInThePatientInboxAndReplyAndSeeTheOutOfOfficeWarningPopup(String strMessage) {
        Assert.assertTrue(demoPageContainer.messagesPage.verifyOutOfOfficeWarningOnReplyView(strMessage));
    }

    @Then("I should see the message will be delivered in regular work hours notice {string}")
    public void iShouldSeeTheMessageWillBeDeliveredInRegularWorkHoursNotice(String strNotice) {
        Assert.assertTrue(demoPageContainer.messagesPage.verifyDeliveredInWorkHoursNotice(strNotice));
    }

    @When("I request a Repeat Prescription with the Medication details {string}")
    public void iRequestARepeatPrescriptionWithTheMedicationDetails(String strMedicationDetails) {
        Assert.assertTrue(demoPageContainer.repeatPrescription.requestRepeatPrescription(TestDataUtil.getListOfValue(strMedicationDetails)));
    }

    @Then("I should see the Repeat Prescription request is blocked with the out of office notice {string}")
    public void iShouldSeeTheRepeatPrescriptionRequestIsBlockedWithTheOutOfOfficeNotice(String strNotice) {
        Assert.assertTrue(demoPageContainer.repeatPrescription.verifyRRPBlockedOutOfOfficeNotice(strNotice));
    }
```

Note: `I request a Repeat Prescription with the Medication details {string}` intentionally does NOT
reuse the existing `I select the Medication details{string}` binding for PP-MSG-04.05: that existing
chain asserts the "Your request has been sent successfully" popup (RepeatPrescription
`clickYesButton`), which must NOT appear when the request is blocked. The new binding performs the
same fill steps but asserts the block notice instead.

## 3. Patient page methods required by §2 (append to the patient pages; NOT applied by this batch)

### 3a. `Happy_Path_Patient_Web_and_MR/pages/MessagesPage.java` — 5 new methods + locators

Convention-based locators pending live certification (see REPORT.md "Locator evidence"). The
expected texts come from data keys: `&PROVIDER_OUT OF MESSAGE&` (existing, row 68 — the provider's
own out-of-office text, which the notice/warning is expected to include), and the new
`&MSG04_OOO_WORK_HOURS_NOTICE&` / `&MSG04_RRP_BLOCKED_NOTICE&` keys (values NOT_VERIFIED until
certified live). Field order of `selectOutOfOfficeProviderForCompose` mirrors the verified compose
binding `I enter the {string} to compose an email` (`WebSteps.java:2660`), fields 0-4.

```java
    // ===================== PP-MSG-04 (batch msg04) additions =====================

    protected String elmntOutOfOfficeNoticeText = new StringBuilder()
            .append("(//*[contains(normalize-space(.),'")
            .append("<<REPLACEMENT>>")
            .append("')])[1]")
            .toString();

    public boolean verifyOutOfOfficeNoticeOnCompose(String strMessage) {
        boolean blResult = false;
        try {
            String strExpected = TestDataUtil.getValue(strMessage);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement notice = waitForElement(By.xpath(elmntOutOfOfficeNoticeText.replace("<<REPLACEMENT>>", strExpected)));
            jsScrollIntoView(notice);
            takeScreenshot(driver);
            blResult = verifyElement(notice) && notice.getText().toLowerCase().contains(strExpected.toLowerCase());
            System.out.println("Out of office notice on compose verified >>> :: " + blResult);
        } catch (Exception e) {
            System.out.println("Failed to verify the out of office notice on compose >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean selectOutOfOfficeProviderForCompose(String strComposeDetails) {
        boolean blResult = false;
        try {
            List<String> lstComposeDetails = TestDataUtil.getListOfValue(strComposeDetails);
            System.out.println("Compose details (up to provider selection) >>> :: " + lstComposeDetails);
            blResult = selectHealthCentre(lstComposeDetails.get(0));
            blResult = selectLocation(lstComposeDetails.get(1)) && blResult;
            blResult = selectServiceNamePatient(lstComposeDetails.get(2)) && blResult;
            blResult = selectRolePatient(lstComposeDetails.get(3)) && blResult;
            blResult = selectToPatient(lstComposeDetails.get(4)) && blResult;
        } catch (Exception e) {
            System.out.println("Failed to select the out of office provider on compose >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean verifyOutOfOfficeWarningAndSendDisabled(String strMessage) {
        boolean blResult = false;
        try {
            String strExpected = TestDataUtil.getValue(strMessage);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement warning = waitForElement(By.xpath(elmntOutOfOfficeNoticeText.replace("<<REPLACEMENT>>", strExpected)));
            takeScreenshot(driver);
            boolean blWarningShown = verifyElement(warning) && warning.getText().toLowerCase().contains(strExpected.toLowerCase());
            // Send Message greyed out: the span or its button ancestor carries the disabled state.
            boolean blSendDisabled = !btnSendMessage.isEnabled()
                    || "true".equalsIgnoreCase(btnSendMessage.getAttribute("aria-disabled"))
                    || "true".equalsIgnoreCase(btnSendMessage.findElement(By.xpath("ancestor::button[1]")).getAttribute("disabled"));
            // Message body read-only: ProseMirror body is no longer contenteditable.
            boolean blBodyReadOnly = "false".equalsIgnoreCase(txtBoxMessageBody.getAttribute("contenteditable"))
                    || "true".equalsIgnoreCase(txtBoxMessageBody.getAttribute("readonly"));
            System.out.println("OOO warning shown >>> :: " + blWarningShown
                    + " ; send disabled >>> :: " + blSendDisabled + " ; body read-only >>> :: " + blBodyReadOnly);
            blResult = blWarningShown && blSendDisabled && blBodyReadOnly;
        } catch (Exception e) {
            System.out.println("Failed to verify the out of office warning on compose >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean verifyOutOfOfficeWarningOnReplyView(String strMessage) {
        boolean blResult = false;
        try {
            String strExpected = TestDataUtil.getValue(strMessage);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            // Open the latest (older) message in the patient Inbox, then Reply.
            blResult = navigateToInbox();
            blResult = clickInboxSubjectForReply() && blResult;
            jsClick(btnReply);
            WebElement warning = waitForElement(By.xpath(elmntOutOfOfficeNoticeText.replace("<<REPLACEMENT>>", strExpected)));
            takeScreenshot(driver);
            blResult = verifyElement(warning) && warning.getText().toLowerCase().contains(strExpected.toLowerCase());
            System.out.println("Out of office warning on reply view verified >>> :: " + blResult);
        } catch (Exception e) {
            System.out.println("Failed to verify the out of office warning on the reply view >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean verifyDeliveredInWorkHoursNotice(String strNotice) {
        boolean blResult = false;
        try {
            String strExpected = TestDataUtil.getValue(strNotice);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement notice = waitForElement(By.xpath(elmntOutOfOfficeNoticeText.replace("<<REPLACEMENT>>", strExpected)));
            takeScreenshot(driver);
            blResult = verifyElement(notice) && notice.getText().toLowerCase().contains(strExpected.toLowerCase());
            System.out.println("Delivered-in-regular-work-hours notice verified >>> :: " + blResult);
        } catch (Exception e) {
            System.out.println("Failed to verify the delivered-in-work-hours notice >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }
```

`verifyOutOfOfficeWarningOnReplyView` needs two small navigation helpers that may already exist
under other names on this page (existing evidence: `navigateToInbox()` at `WebSteps.java:2887`,
`btnReply` used by `veriflyExceptedPopup()` at `MessagesPage.java:4399`). If an existing
"open first inbox message" method exists (e.g. the one behind `As a user I am on Inbox Header`,
`WebSteps.java:2832` → `VerifyInboxHeader()`), reuse it instead of adding
`clickInboxSubjectForReply()`; the commander should pick the exact existing helper during
integration and live certification. Required behavior: patient Inbox opens, the latest message is
opened, Reply is clicked, and the out-of-office warning popup (containing the provider's
out-of-office text) is asserted. Preconditions: the patient inbox contains at least one older
message from the out-of-office provider (test patient account; the existing S3-style provider →
patient message flows create these).

### 3b. `Happy_Path_Patient_Web_and_MR/pages/RepeatPrescription.java` — 2 new methods

`requestRepeatPrescription` mirrors the verified field order of the existing
`I select the Medication details{string}` binding (`WebSteps.java:789-829`, BROWSER branch) but does
NOT assert the success popup. `verifyRRPBlockedOutOfOfficeNotice` asserts the block notice instead.

```java
    // ===================== PP-MSG-04 (batch msg04) additions =====================

    protected String elmntRRPBlockedNoticeText = new StringBuilder()
            .append("(//*[contains(normalize-space(.),'")
            .append("<<REPLACEMENT>>")
            .append("')])[1]")
            .toString();

    public boolean requestRepeatPrescription(List<String> lstMedicationDetails) {
        boolean blResult = false;
        try {
            System.out.println("Repeat Prescription request details >>> :: " + lstMedicationDetails);
            blResult = selectHealthCentreLocation(lstMedicationDetails.get(0));
            blResult = selectDoctor(lstMedicationDetails.get(1)) && blResult;
            blResult = selectInstructions(lstMedicationDetails.get(2)) && blResult;
            blResult = selectUrgency(lstMedicationDetails.get(3)) && blResult;
            blResult = selectMedicationsToRepeat(lstMedicationDetails.get(4)) && blResult;
            blResult = addMessage(lstMedicationDetails.get(5)) && blResult;
            blResult = selectTermsAndCondition() && blResult;
            blResult = clickPayAtHealthCentre() && blResult;
            jsClick(clickYesButton);
        } catch (Exception e) {
            System.out.println("Failed to request the Repeat Prescription >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean verifyRRPBlockedOutOfOfficeNotice(String strNotice) {
        boolean blResult = false;
        try {
            String strExpected = TestDataUtil.getValue(strNotice);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement notice = waitForElement(By.xpath(elmntRRPBlockedNoticeText.replace("<<REPLACEMENT>>", strExpected)));
            takeScreenshot(driver);
            blResult = verifyElement(notice) && notice.getText().toLowerCase().contains(strExpected.toLowerCase());
            System.out.println("Repeat Prescription blocked by out of office notice verified >>> :: " + blResult);
        } catch (Exception e) {
            System.out.println("Failed to verify the Repeat Prescription out of office block notice >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }
```

(`elmntSpinner` may need declaring on `RepeatPrescription` if absent — verify during integration;
the class already uses `waitForElementToAppear(driver, By.xpath(...))` spinner waits.)

## 4. `ProviderPageContainer.java` — no change needed (verified)

`providerMessagesPage` is already registered in `ProviderPageContainer.initPages()`
(`ProviderPageContainer.java:103`), as are the patient `homePage` (line 102 of initPages,
`HomePage`) and `appointmentsPage` used by reused provider-glue bindings. The patient-side pages
used by §2 bindings live in `DemoPageContainer` (`DemoPageContainer.java:60-65`: `homePage`,
`appointmentsPage`, `repeatPrescription`, `myHealthRecordsPage`, `messagesPage`), which the runner
instantiates automatically because its glue includes `Happy_Path_Patient_Web_and_MR`. Both
containers share the same static `SharedDriver` browser session — the existing single-screen
design; no second driver is introduced.

`ProviderHomePage.java` — no change needed (no new navigation).

## 5. Glue required by the batch runner

`OutOfOfficePatientImpactCukes` uses `glue = {"Happy_Path_Provider_Web", "Happy_Path_Patient_Web_and_MR"}`
(PracticeDirectoryCukes structure). The patient glue package is REQUIRED because every scenario
reuses patient-side bindings that live in `Happy_Path_Patient_Web_and_MR.stepDefinitions.WebSteps`
(provider login itself is a patient-package binding here):
`As a user I am on MMH login Page` (29), `I enter {string} and {string} For Beta` (692),
`I click SignIn button` (709), `I should see user successfully logs in to the MMH portal` (42),
`As a user Launch the {string}` (2462), `I enter {string} and {string}` (35), `I click login button` (48),
`As a Existing user I am on HomePage and navigate to Compose Message` (2599),
`I enter the {string} to compose an email` (2660), `I Click Send Message Button` (2708),
`I should see message sent Successfully popup` (2872),
`I navigate to Patient Sent items and verify the Sent {string}` (2676),
`As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription` (765),
`I select the Medication details{string}` (789),
`I should see the successful message and I navigate to view history of the Prescription` (831),
`I see the status for Patient to collect the Prescription{string}` (1075).
Provider-glue bindings reused: `As a user I am on Doctor portal HomePage and navigate to Messages
Setting` (ProviderWebSteps.java:913). All line numbers verified at authoring time (branch AICode,
HEAD 032d402).

## 6. `config/testdata/testdata.xlsx` — append-only proposal

See `testdata-append.json` for the 7 proposed new keys (`MSG04_OOO_MESSAGE_OPTION_ALLOW`,
`MSG04_OOO_MESSAGE_OPTION_BLOCK`, `MSG04_OOO_MESSAGE_OPTION_DEFER`, `MSG04_OOO_RRP_OPTION_ALLOW`,
`MSG04_OOO_RRP_OPTION_BLOCK`, `MSG04_OOO_WORK_HOURS_NOTICE`, `MSG04_RRP_BLOCKED_NOTICE`) and the
reused existing keys. The workbook itself is NOT edited by this batch.
