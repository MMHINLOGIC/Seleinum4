# msg07 — proposed shared-file additions (commander applies; batch did NOT edit shared files)

Batch: msg07 — PP-MSG-07.01 (Secure messages outside hours – allow), .02 (Secure messages
outside hours – restrict), .03 (Schedule message for regular work hours), .04 (RRP while out
of office – allow), .05 (RRP while out of office – restrict). Practice-level out-of-office
hours rules configured under **Setup Modules → Out of Office Rules → Edit** — distinct from the
provider-level Out of Office reply settings automated by batch msg04 (committed).

Owned files authored by the batch (already in the working tree, uncommitted):
`src/test/resources/Happy_Path_Provider_Web/Out_Of_Office_Rules.feature` (NEW feature file,
5 Scenario Templates), `src/test/java/Happy_Path_Provider_Web/pages/ProviderMessagesPage.java`
(5 new locators + 5 new methods APPENDED under a `PP-MSG-07 (batch msg07)` banner; every
existing member intact, including the committed msg04 block), and
`src/test/java/Happy_Path_Provider_Web/cukes/OutOfOfficeRulesCukes.java` (NEW targeted runner).

None of the new binding texts below contains a literal `/`, so the cucumber-expressions slash
rule (fact f119) does not apply to any of them; the `.feature` steps contain no `/` either.

## 1. `Happy_Path_Provider_Web/stepDefinitions/ProviderWebSteps.java` — append these 4 bindings

All call methods this batch already appended to
`Happy_Path_Provider_Web/pages/ProviderMessagesPage.java` (constructor-injected
`providerPageContainer`; `Assert` imports already present). The rule-option value is resolved
inside the page method via `TestDataUtil.getValue("&KEY&")` (existing page convention, same
contract as the committed msg04 bindings).

```java
    // ===================== PP-MSG-07 (batch msg07) — Practice Out of Office Rules (Setup Modules) =====================

    @Given("As a Provider I am on HomePage and navigate to Setup Modules Out of Office Rules and click Edit")
    public void asAProviderIAmOnHomePageAndNavigateToSetupModulesOutOfOfficeRulesAndClickEdit() {
        Assert.assertTrue(providerPageContainer.providerMessagesPage.navigateToProviderHomepage());
        Assert.assertTrue(providerPageContainer.providerMessagesPage.navigateToOutOfOfficeRules());
        Assert.assertTrue(providerPageContainer.providerMessagesPage.clickOutOfOfficeRulesEdit());
    }

    @And("I select the Out of Office Rules secure message outside hours option {string}")
    public void iSelectTheOutOfOfficeRulesSecureMessageOutsideHoursOption(String strOption) {
        Assert.assertTrue(providerPageContainer.providerMessagesPage.selectSecureMessagesOutsideHoursRule(strOption));
    }

    @And("I select the Out of Office Rules RRP while out of office option {string}")
    public void iSelectTheOutOfOfficeRulesRRPWhileOutOfOfficeOption(String strOption) {
        Assert.assertTrue(providerPageContainer.providerMessagesPage.selectRRPWhileOutOfOfficeRule(strOption));
    }

    @When("I click the Save Button for the Out of Office Rules")
    public void iClickTheSaveButtonForTheOutOfOfficeRules() {
        Assert.assertTrue(providerPageContainer.providerMessagesPage.saveOutOfOfficeRules());
    }
```

Notes:
- `navigateToProviderHomepage()` is the ProviderMessagesPage member already used by the
  committed `As a user I am on Doctor portal HomePage and navigate to Messages Setting`
  binding (ProviderWebSteps.java:913-916) — same provider-portal home reset.
- `selectSecureMessagesOutsideHoursRule` / `selectRRPWhileOutOfOfficeRule` delegate to the
  committed msg04 private `selectProviderOutOfOfficeOption()` (radio select + checked-state
  assertion, same `TestDataUtil.getValue` contract); `saveOutOfOfficeRules()` delegates to the
  committed msg04 `saveProviderOutOfOfficeSettings()` (Save click + "Changes saved
  successfully" popup assertion). No duplicated selection/save logic was added to the page.
- All 4 texts verified UNIQUE against every `src/test/java` step definition (grep
  "Out of Office Rules" matched nothing in step files before this batch).

## 2. `Happy_Path_Patient_Web_and_MR/stepDefinitions/WebSteps.java` — append this 1 binding

This is the ONLY new patient-side binding. The patient halves of PP-MSG-07.01/.03/.04/.05
reuse committed chains byte-for-byte (see §5), and PP-MSG-07.02 needs one block-notice
assertion whose expected text is the practice out-of-hours restriction notice (not the
provider's configured OOO reply text asserted by the committed msg04.02 binding — different
data contract, so that binding was not reused for .02).

```java
    // ===================== PP-MSG-07 (batch msg07) — practice out-of-hours rules =====================

    @Then("I should see the out of hours secure message block notice {string} on the Patient Compose Message page")
    public void iShouldSeeTheOutOfHoursSecureMessageBlockNoticeOnThePatientComposeMessagePage(String strNotice) {
        Assert.assertTrue(demoPageContainer.messagesPage.verifyOutOfHoursMessageBlockNotice(strNotice));
    }
```

## 3. Patient page method required by §2 (append to the patient page; NOT applied by this batch)

### `Happy_Path_Patient_Web_and_MR/pages/MessagesPage.java` — 1 new method

Reuses this page's committed msg04 members: `elmntOutOfOfficeNoticeText` (contains-text
locator), `btnSendMessage`, `elmntSpinner`. Convention-based, pending live certification (see
REPORT.md "Locator evidence"). Asserts the block notice is shown AND the Send Message button
carries the disabled state (the same portal block convention the committed msg04
`verifyOutOfOfficeWarningAndSendDisabled` reads); the source row 294 expected result is
"Patient blocked with notice" — the send-disabled check is how "blocked" is evidenced, and is
a live-certification item (see REPORT.md Blockers).

```java
    // ===================== PP-MSG-07 (batch msg07) additions =====================

    /** Asserts the practice out-of-hours secure-message block notice and that the message cannot be sent. */
    public boolean verifyOutOfHoursMessageBlockNotice(String strNotice) {
        boolean blResult = false;
        try {
            String strExpected = TestDataUtil.getValue(strNotice);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement notice = waitForElement(By.xpath(elmntOutOfOfficeNoticeText.replace("<<REPLACEMENT>>", strExpected)));
            jsScrollIntoView(notice);
            takeScreenshot(driver);
            boolean blNoticeShown = verifyElement(notice) && notice.getText().toLowerCase().contains(strExpected.toLowerCase());
            // Blocked: the Send Message span or its button ancestor carries the disabled state
            // (same convention as the committed msg04 verifyOutOfOfficeWarningAndSendDisabled).
            boolean blSendDisabled = !btnSendMessage.isEnabled()
                    || "true".equalsIgnoreCase(btnSendMessage.getAttribute("aria-disabled"))
                    || "true".equalsIgnoreCase(btnSendMessage.findElement(By.xpath("ancestor::button[1]")).getAttribute("disabled"));
            System.out.println("Out of hours secure message block notice shown >>> :: " + blNoticeShown
                    + " ; send disabled >>> :: " + blSendDisabled);
            blResult = blNoticeShown && blSendDisabled;
        } catch (Exception e) {
            System.out.println("Failed to verify the out of hours secure message block notice >>> ::");
            e.printStackTrace();
        }
        return blResult;
    }
```

`RepeatPrescription.java` — NO change needed: PP-MSG-07.05 reuses the committed msg04
`requestRepeatPrescription` + `verifyRRPBlockedOutOfOfficeNotice` through their committed
bindings (§5).

## 4. `ProviderPageContainer.java` / `ProviderHomePage.java` — no change needed (verified)

`providerMessagesPage` is already registered in `ProviderPageContainer.initPages()` (the same
registration the committed msg04 bindings use); every method added by this batch lives on that
page. The patient-side method proposed in §3 lives on `DemoPageContainer.messagesPage`, which
the runner instantiates automatically because its glue includes
`Happy_Path_Patient_Web_and_MR`. No new navigation was added to `ProviderHomePage` (the Setup
Modules navigation lives on `ProviderMessagesPage.navigateToOutOfOfficeRules`, mirroring the
verified AlternativeProviderPage pattern).

## 5. Committed bindings reused byte-for-byte by the feature (verified against the annotations)

Provider + patient login chains, patient compose/RRP chains, and the msg04 patient-impact
bindings are committed (commit `305550c`). Every reused feature step was verified against its
actual annotation text before writing the feature (including the no-space variants
`I select the Medication details{string}` and
`I see the status for Patient to collect the Prescription{string}`):

Patient `WebSteps.java`: `As a user I am on MMH login Page` (:29), `I enter {string} and
{string} For Beta` (:692), `I click SignIn button` (:709), `I should see user successfully logs
in to the MMH portal` (:42), `As a user Launch the {string}` (:2462), `I enter {string} and
{string}` (:35), `I click login button` (:48), `As a Existing user I am on HomePage and
navigate to Compose Message` (:2599), `I enter the {string} to compose an email` (:2660),
`I select the out of office provider {string} on the Compose Message page` (:6300, msg04),
`I should see the message will be delivered in regular work hours notice {string}` (:6315,
msg04 — reused for PP-MSG-07.03's "Warning shown" with a msg07 notice key),
`I Click Send Message Button` (:2708), `I should see message sent Successfully popup` (:2872),
`I navigate to Patient Sent items and verify the Sent {string}` (:2676),
`As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription`
(:765), `I select the Medication details{string}` (:789), `I should see the successful message
and I navigate to view history of the Prescription` (:831),
`I see the status for Patient to collect the Prescription{string}` (:1075),
`I request a Repeat Prescription with the Medication details {string}` (:6320, msg04),
`I should see the Repeat Prescription request is blocked with the out of office notice
{string}` (:6325, msg04 — reused for PP-MSG-07.05 with a msg07 notice key).

## 6. `config/testdata/testdata.xlsx` — append-only proposal

See `testdata-append.json` for the 8 proposed new keys (5 rule-option labels +
`MSG07_SECURE_MESSAGE_BLOCKED_NOTICE`, `MSG07_SCHEDULE_WORK_HOURS_NOTICE`,
`MSG07_RRP_BLOCKED_NOTICE`) and the reused existing keys. The workbook itself is NOT edited by
this batch.
