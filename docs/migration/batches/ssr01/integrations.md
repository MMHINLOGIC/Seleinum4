# ssr01 — proposed additions to SHARED files

These changes are **proposals only**. The shared files are owned by the single
writer (commander); this batch did not edit them. All snippets below are
complete and copy-pasteable, in the existing `ProviderWebSteps` style.

None of the proposed binding annotation texts contains a literal `/`, so the
cucumber-expressions slash rule (`\\/` escaping, PLAN rule 1) does not apply to
this batch. The feature step texts also contain no literal `/`.

## 1. `src/test/java/Happy_Path_Provider_Web/ProviderPageContainer.java`

One new provider page field for the batch-owned page. Add to the public fields
(next to `practiceDirectoryPage`):

```java
    public SelfRegistrationPage selfRegistrationPage;
```

Add inside `initPages()` (next to `practiceDirectoryPage = ...`):

```java
        selfRegistrationPage = new SelfRegistrationPage(driver);
```

No import is needed: the container already uses the wildcard import
`import Happy_Path_Provider_Web.pages.*;`.

The patient-side container field `public HomePage homePage;`
(`Happy_Path_Patient_Web_and_MR.pages.HomePage`, already imported and
initialized as `homePage = new HomePage(driver);`) is reused unchanged by the
patient sign-up bindings below — no container change for it.

## 2. `src/test/java/Happy_Path_Patient_Web_and_MR/pages/HomePage.java`

REQUIRED PATIENT-SIDE APPEND (proposal only; this batch did not edit the
patient page). The patient "Sign Up" surface belongs to the patient portal
HomePage: it already owns the patient landing/login page locators
(`elmntloginbtn`, `btnLogin`, `elmntLoginBtn`) and the mobile sign-up entry
`txtMobileSignUp` = `(//span[contains(text(),'sign up')])[1]`, and it owns the
verified v2 self-registration surface locator `elmntVerifySelfRegistrationPage`
= `//h4[contains(text(),'Hi! Tell us a bit about you.')]`. A whole-suite search
found **no existing binding or method for the MMH patient Sign Up -> search
location flow** (the only "self registration" bindings in the patient
`WebSteps.java` are the Beating the Blues portal's
`I click on Create an Individual Account and Enter the BTB Self Registered form {string}`,
a different surface — not reused for that reason). The four methods below close
that gap for PP-SSR-01.04/.05; append them at the end of the class:

```java
    // ------------------------------------------------------------------
    // PP-SSR-01.04/.05 patient Sign Up -> search location (ssr01 batch).
    // Convention-based locators; execution-pending live DOM certification.
    // The Sign Up entry is on the patient login page this page already
    // owns; the Express Registration surface is verified by the existing
    // elmntVerifySelfRegistrationPage locator of this page.
    // ------------------------------------------------------------------

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Sign Up')] | //span[contains(text(),'sign up')] | //a[contains(text(),'Sign Up')]")
    protected WebElement elmntPatientSignUp;

    @FindBy(how = How.XPATH, using = "//input[contains(@formcontrolname,'search')] | //input[contains(@placeholder,'Search')]")
    protected WebElement elmntSignUpLocationSearch;

    protected String strSignUpLocationResult = new StringBuilder()
            .append("//span[contains(text(),\"")
            .append("<<LOCATION>>")
            .append("\")] | //div[contains(normalize-space(),\"")
            .append("<<LOCATION>>")
            .append("\")]").toString();

    /** Location searched in the patient Sign Up flow; drives the verify methods. */
    protected String lastSearchedSignUpLocation;

    /** Opens the patient Sign Up from the patient login page. */
    public boolean openPatientSignUp() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntPatientSignUp);
            jsClick(elmntPatientSignUp);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntVerifySelfRegistrationPage);
            blResult = verifyElement(elmntVerifySelfRegistrationPage);
        } catch (Exception e) {
            System.out.println("Failed to open the patient Sign Up >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Searches the location in the patient Sign Up (Express Registration) form. */
    public boolean searchSignUpLocation(String strLocation) {
        boolean blResult = false;
        try {
            if (strLocation == null || strLocation.trim().isEmpty()) {
                throw new IllegalArgumentException("Missing Sign Up location for the search");
            }
            lastSearchedSignUpLocation = strLocation.trim();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntSignUpLocationSearch);
            enterValue(elmntSignUpLocationSearch, lastSearchedSignUpLocation);
            org.openqa.selenium.Keys strSearchKey = org.openqa.selenium.Keys.ENTER;
            elmntSignUpLocationSearch.sendKeys(strSearchKey);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to search the Sign Up location >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Verifies the searched location is offered at the patient Sign Up. */
    public boolean verifyLocationOfferedAtSignUp() {
        boolean blResult = false;
        try {
            if (lastSearchedSignUpLocation == null || lastSearchedSignUpLocation.trim().isEmpty()) {
                throw new IllegalStateException("No Sign Up location was searched before verification");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement locationResult = waitForElement(By.xpath(
                    strSignUpLocationResult.replace("<<LOCATION>>", lastSearchedSignUpLocation)));
            blResult = verifyElement(locationResult);
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the location offered at Sign Up >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** Verifies the searched location is NOT offered at the patient Sign Up. */
    public boolean verifyLocationNotOfferedAtSignUp() {
        boolean blResult = false;
        try {
            if (lastSearchedSignUpLocation == null || lastSearchedSignUpLocation.trim().isEmpty()) {
                throw new IllegalStateException("No Sign Up location was searched before verification");
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = notVerifyElement(By.xpath(
                    strSignUpLocationResult.replace("<<LOCATION>>", lastSearchedSignUpLocation)));
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("Failed to verify the location not offered at Sign Up >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }
```

Note for the single writer: this append reuses fields this patient page already
declares (`elmntSpinner`, `elmntVerifySelfRegistrationPage`) and
`BasePage` helpers (`waitForElement`, `waitForElementDisappear`,
`enterValue`, `verifyElement`, `notVerifyElement`, `jsClick`,
`takeScreenshot`). The `sendKeys(Keys.ENTER)` line is written with the
fully-qualified `org.openqa.selenium.Keys` so the append needs no new import;
if the file already imports `org.openqa.selenium.*` (it does), it can be
shortened to `Keys.ENTER`.

## 3. `src/test/java/Happy_Path_Provider_Web/stepDefinitions/ProviderWebSteps.java`

13 new bindings, grouped per source case. All page interactions go through
`providerPageContainer.selfRegistrationPage` (container addition above) or
the existing `providerPageContainer.homePage` (patient side). Data is resolved
with the existing `TestDataUtil` import.

### Navigation and shared setup — all five scenarios

```java
    // ------------------------------------------------------------------
    // PP-SSR-01 Self Registration (ssr01 batch).
    // ------------------------------------------------------------------

    @Given("As a Provider I am on HomePage and navigate to the Self Registration page")
    public void asAProviderIAmOnHomePageAndNavigateToTheSelfRegistrationPage() {
        Assert.assertTrue(providerPageContainer.selfRegistrationPage.navigateToSelfRegistration());
    }

    @When("I select the health centre and location {string} in Self Registration")
    public void iSelectTheHealthCentreAndLocationInSelfRegistration(String strSettings) {
        Assert.assertTrue(providerPageContainer.selfRegistrationPage
                .selectHealthCentreAndLocation(TestDataUtil.getListOfValue(strSettings)));
    }
```

### PP-SSR-01.01 — Copy Registration Link

```java
    // ------------------------------------------------------------------
    // PP-SSR-01.01 Copy Registration Link (ssr01 batch). The clipboard write
    // is not DOM-assertable; the step captures the link value the page
    // exposes and opens it read-only in a new window for the destination
    // assertion.
    // ------------------------------------------------------------------

    @And("I copy the Registration Link and open it in the browser")
    public void iCopyTheRegistrationLinkAndOpenItInTheBrowser() {
        Assert.assertTrue(providerPageContainer.selfRegistrationPage.copyRegistrationLinkAndOpen());
    }

    @Then("the Express Registration page must be displayed")
    public void theExpressRegistrationPageMustBeDisplayed() {
        Assert.assertTrue(providerPageContainer.selfRegistrationPage
                .verifyExpressRegistrationPageDisplayed());
    }
```

### PP-SSR-01.02 — Copy Appointment Link

```java
    // ------------------------------------------------------------------
    // PP-SSR-01.02 Copy Appointment Link (ssr01 batch). Same honest
    // copy-link approach as PP-SSR-01.01.
    // ------------------------------------------------------------------

    @And("I copy the Appointment Link and open it in the browser")
    public void iCopyTheAppointmentLinkAndOpenItInTheBrowser() {
        Assert.assertTrue(providerPageContainer.selfRegistrationPage.copyAppointmentLinkAndOpen());
    }

    @Then("the Easy Booking page of the location must be displayed")
    public void theEasyBookingPageOfTheLocationMustBeDisplayed() {
        Assert.assertTrue(providerPageContainer.selfRegistrationPage
                .verifyEasyBookingPageDisplayed());
    }
```

### PP-SSR-01.03 — Download QR Code & Unique Invite Code

```java
    // ------------------------------------------------------------------
    // PP-SSR-01.03 Download QR Code & Unique Invite Code (ssr01 batch).
    // The QR scan itself is not automatable; the registration-link
    // destination is already asserted by PP-SSR-01.01.
    // ------------------------------------------------------------------

    @And("I click the Download QR Code button")
    public void iClickTheDownloadQrCodeButton() {
        Assert.assertTrue(providerPageContainer.selfRegistrationPage.clickDownloadQrCode());
    }

    @Then("the QR Code download must succeed and the download count must increase")
    public void theQrCodeDownloadMustSucceedAndTheDownloadCountMustIncrease() {
        Assert.assertTrue(providerPageContainer.selfRegistrationPage.verifyQrDownloadSucceeded());
        Assert.assertTrue(providerPageContainer.selfRegistrationPage.verifyQrDownloadCountIncreased(),
                "QR download count must increase after the download");
    }

    @And("the Unique Invite Code must be displayed")
    public void theUniqueInviteCodeMustBeDisplayed() {
        Assert.assertTrue(providerPageContainer.selfRegistrationPage
                .verifyUniqueInviteCodeDisplayed());
    }
```

### PP-SSR-01.04 / PP-SSR-01.05 — enable / disable self registration

```java
    // ------------------------------------------------------------------
    // PP-SSR-01.04/.05 enable/disable self registration (ssr01 batch).
    // LIVE SETTINGS MUTATION for the automation-owned health centre and
    // location only; the disable run leaves self registration off.
    // ------------------------------------------------------------------

    @And("I click Edit and enable Self Registration Yes and click Save")
    public void iClickEditAndEnableSelfRegistrationYesAndClickSave() {
        Assert.assertTrue(providerPageContainer.selfRegistrationPage
                .clickEditAndSetSelfRegistration(true));
    }

    @And("I click Edit and disable Self Registration with No and click Save")
    public void iClickEditAndDisableSelfRegistrationWithNoAndClickSave() {
        Assert.assertTrue(providerPageContainer.selfRegistrationPage
                .clickEditAndSetSelfRegistration(false));
    }

    @Then("the Self Registration setting must be saved as Yes")
    public void theSelfRegistrationSettingMustBeSavedAsYes() {
        Assert.assertTrue(providerPageContainer.selfRegistrationPage
                .verifySelfRegistrationSavedAs("Yes"));
    }

    @Then("the Self Registration setting must be saved as No")
    public void theSelfRegistrationSettingMustBeSavedAsNo() {
        Assert.assertTrue(providerPageContainer.selfRegistrationPage
                .verifySelfRegistrationSavedAs("No"));
    }
```

### PP-SSR-01.04 / PP-SSR-01.05 — patient-side sign-up assertions

These bindings call the proposed patient `HomePage` append (section 2)
through the existing container field `providerPageContainer.homePage`. They
live in `ProviderWebSteps.java` (the provider feature's glue), the same
pattern PP-PRA-01.10 used for patient-side verification, so **the runner needs
provider glue only** (`glue = {"Happy_Path_Provider_Web"}` in
`SelfRegistrationCukes`, as authored); no patient glue package is required.

```java
    // ------------------------------------------------------------------
    // PP-SSR-01.04/.05 patient Sign Up -> search location (ssr01 batch).
    // Requires the proposed patient HomePage append (see ssr01
    // integrations.md section 2).
    // ------------------------------------------------------------------

    @When("I open the patient Sign Up and search for the location {string}")
    public void iOpenThePatientSignUpAndSearchForTheLocation(String strLocation) {
        Assert.assertTrue(providerPageContainer.homePage.openPatientSignUp());
        Assert.assertTrue(providerPageContainer.homePage
                .searchSignUpLocation(TestDataUtil.getValue(strLocation)));
    }

    @Then("the location must be offered at the patient sign-up")
    public void theLocationMustBeOfferedAtThePatientSignUp() {
        Assert.assertTrue(providerPageContainer.homePage.verifyLocationOfferedAtSignUp());
    }

    @Then("the location must not be offered at the patient sign-up")
    public void theLocationMustNotBeOfferedAtThePatientSignUp() {
        Assert.assertTrue(providerPageContainer.homePage.verifyLocationNotOfferedAtSignUp());
    }
```

## 4. Bindings reused unchanged (already in `ProviderWebSteps.java`)

| Feature | Reused step text (byte-for-byte) |
| --- | --- |
| all 5 backgrounds | `As a user Iam on Provider login and I enter {string} and {string} for Provider` |
| PP-SSR-01.04, .05 | `As a user I am on Patient Portal login Page` (written with `And` in the feature; Cucumber matches the text regardless of the Gherkin keyword) |

## 5. Data keys reused unchanged (existing workbook rows, `Happy_Path_Provider_Web` worksheet)

| Key | Use in this batch | Reuse decision |
| --- | --- | --- |
| `EMAIL` / `PASSWORD` | Background provider login | unchanged reuse |
| `HEALTH_CENTRE` | NOT reused directly | holds a two-field `healthCentre;location` list, but existing consumers already treat it as the practice name string; to avoid changing its meaning a dedicated key `PP_SSR_01_SETTINGS` is proposed with the same entity values |
| `LOCATION` | NOT reused | its stored value is a health-centre name in the current workbook, so its semantics do not match a Self Registration location select; a dedicated key is proposed instead |

New keys: `PP_SSR_01_SETTINGS`, `PP_SSR_01_SIGNUP_LOCATION` (see
`testdata-append.json`).
