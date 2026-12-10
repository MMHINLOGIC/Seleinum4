# pay03 — proposed shared-file additions (PP-PAY-03.01, PP-PAY-03.02)

These edits are **proposal-only**. The shared files are owned by the single
writer (commander); this batch does not edit them. All snippets are exact and
ready to paste into the existing files.

Slash rule check: no proposed binding text contains a literal `/`, so no
`\\/` escaping is required in any annotation below.

## 1. `src/test/java/Happy_Path_Provider_Web/ProviderPageContainer.java`

### 1a. Public field (next to the other page fields)

```java
    public PaymentReportPage paymentReportPage;
```

### 1b. Initialization inside `initPages()`

```java
        paymentReportPage = new PaymentReportPage(driver);
```

## 2. `src/test/java/Happy_Path_Provider_Web/stepDefinitions/ProviderWebSteps.java`

New bindings to append (uses the existing constructor-injected
`providerPageContainer`; imports `TestDataUtil`, `Assert`, `When`/`Then`/`Given`
already present in the file). None of these texts collide with an existing
expression in `ProviderWebSteps.java` or the patient `WebSteps.java` glue
packages (checked 2026-12-03).

```java
    @Given("As a Provider I am on HomePage and navigate to the Payment Report page")
    public void asAProviderIAmOnHomePageAndNavigateToThePaymentReportPage() {
        Assert.assertTrue(providerPageContainer.paymentReportPage.navigateToPaymentReport());
    }

    @When("I search the Payment Report for health centre {string} and location {string} with status {string} from date {string} and to date {string} and text {string}")
    public void iSearchThePaymentReportForHealthCentreAndLocationWithStatusFromDateAndToDateAndText(
            String strHealthCentre, String strLocation, String strStatus,
            String strFromDate, String strToDate, String strSearchText) {
        Assert.assertTrue(providerPageContainer.paymentReportPage.searchPayments(
                TestDataUtil.getValue(strHealthCentre),
                TestDataUtil.getValue(strLocation),
                TestDataUtil.getValue(strStatus),
                TestDataUtil.getValue(strFromDate),
                TestDataUtil.getValue(strToDate),
                TestDataUtil.getValue(strSearchText)));
    }

    @When("I export the Payment Report to PDF")
    public void iExportThePaymentReportToPdf() {
        Assert.assertTrue(providerPageContainer.paymentReportPage.exportPaymentReportToPDF());
    }

    @When("I export the Payment Report to Excel")
    public void iExportThePaymentReportToExcel() {
        Assert.assertTrue(providerPageContainer.paymentReportPage.exportPaymentReportToExcel());
    }

    @Then("I should see the payment details grid displayed with payment results")
    public void iShouldSeeThePaymentDetailsGridDisplayedWithPaymentResults() {
        Assert.assertTrue(providerPageContainer.paymentReportPage.verifyPaymentDetailsGridDisplayed());
    }
```

Binding -> feature step usage map:

| Binding text | Feature steps |
| --- | --- |
| `As a Provider I am on HomePage and navigate to the Payment Report page` | `PP-PAY-03.01` Given, `PP-PAY-03.02` Given |
| `I search the Payment Report for health centre {string} and location {string} with status {string} from date {string} and to date {string} and text {string}` | `PP-PAY-03.01` When |
| `I export the Payment Report to PDF` | `PP-PAY-03.02` When |
| `I export the Payment Report to Excel` | `PP-PAY-03.02` And |
| `I should see the payment details grid displayed with payment results` | `PP-PAY-03.01` Then, `PP-PAY-03.02` Then (shared, single binding reused) |

The Background login step reuses the existing binding
`As a user Iam on Provider login and I enter {string} and {string} for Provider`
(`ProviderWebSteps.java`, line 138) — no new login binding.

## 3. `config/testdata/testdata.xlsx` (worksheet `Happy_Path_Provider_Web`)

Append-only proposal, rows in `docs/migration/batches/pay03/testdata-append.json`.
The workbook itself is not edited by this batch.
