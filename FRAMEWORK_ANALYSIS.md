# MMH Automation Framework Analysis

_Last updated: 21 Dec 2026, branch `Provider_Web`, application version under test 9.3.7 (hotfix)._

## 1. Overview

This repository is a Maven-based Java automation framework for the Manage My Health (MMH) application. It combines Selenium WebDriver, Appium, Cucumber BDD, TestNG, PicoContainer dependency injection, Excel-driven test data and Extent Reports. After each run it also writes Pass/Fail results into the Happy Path checklist workbooks.

The framework covers these areas:

- Patient web portal (`Happy_Path_Patient_Web`)
- Provider web portal (`Happy_Path_Provider_Web`)
- Native Android and iOS patient app (`Happy_Path_Patient_Mobile_App`)
- Daily production health check (`Daily_Health_Check`)
- API testing dependencies through REST Assured

Current repository snapshot:

| Item | Count |
|---|---:|
| Cucumber feature files | 77 (Provider 44, Patient web 24, Daily Health Check 5, Mobile 4) |
| Scenario / Scenario Outline / Scenario Template declarations | 947 |
| Java source files | 123 |
| Provider web page classes | 47 |
| Patient web page classes | 35 |
| Mobile screen classes | 6, plus `BaseScreen` |
| Step-definition classes | 4, plus the `PatientTwoStepHooks` hook class |
| Cucumber runner classes | 6 |
| `@FindBy` locator declarations | about 2,300 |
| Runtime `By.xpath(...)` usages | about 4,900 |

These figures describe the working tree on the date above and will change as the suite grows.

## 2. Project Structure

```text
New_Provider_Framework/
├── pom.xml
├── .env                         # git-ignored: Gmail mailbox for Email OTP (never commit)
├── config/
│   ├── excel/                   # Happy Path checklist workbooks (results written after each run)
│   ├── mobile/                  # Appium/mobile-device capability files
│   ├── testdata/
│   │   └── testdata.xlsx        # Test data: one sheet per app, one column per environment
│   └── window/
├── src/test/java/
│   ├── cap/
│   │   ├── common/              # BasePage, BaseScreen
│   │   ├── helpers/             # Constants
│   │   └── utilities/           # SharedDriver, DriverUtil, TestDataUtil, EmailOtp,
│   │                            # AuthenticatorApp, ChecklistResultUpdater, DateUtil, ...
│   ├── Happy_Path_Patient_Web/
│   │   ├── cukes/               # NewWebCukes
│   │   ├── pages/               # Patient web page objects
│   │   ├── stepDefinitions/     # NewWebSteps, PatientTwoStepHooks
│   │   └── NewPageContainer.java
│   ├── Happy_Path_Provider_Web/
│   │   ├── cukes/               # ProviderWebCukes
│   │   ├── pages/               # Provider page objects
│   │   ├── stepDefinitions/     # ProviderWebSteps
│   │   └── ProviderPageContainer.java
│   ├── Happy_Path_Patient_Mobile_App/
│   │   ├── cukes/               # AndroidMobileCukes, iOSMobileCukes
│   │   ├── screens/
│   │   ├── stepDefinitions/     # MobileSteps
│   │   └── DemoScreenContainer.java
│   └── Daily_Health_Check/
│       ├── cukes/               # ProdWebCukes, ProdMobileViewCukes
│       ├── pages/               # ProdHomePage
│       ├── stepDefinitions/     # ProdWebSteps
│       └── ProdDemoPageContainer.java
├── src/test/resources/
│   ├── Happy_Path_Patient_Web/        # 24 feature files
│   ├── Happy_Path_Provider_Web/       # 44 feature files
│   ├── Happy_Path_Patient_Mobile_App/ # 4 feature files
│   ├── Daily_Health_Check/            # 5 feature files
│   ├── checklist.properties           # Checklist result updater settings
│   ├── cucumber.properties
│   ├── extent.properties
│   ├── extent-config.xml
│   └── env.properties
├── reports/
│   ├── Extent-Report/           # Extent Spark HTML reports
│   ├── WEB/                     # Cucumber HTML and JSON
│   └── Checklist-Backup/        # One backup per checklist (latest run only)
└── target/
    ├── test-classes/
    └── surefire-reports/
```

All automation code is under `src/test/java`; there is no `src/main/java` layer.

## 3. `pom.xml` Showcase

### Project identity and Java configuration

| POM setting | Current value | Purpose |
|---|---|---|
| Group ID | `org.mmh` | Maven project namespace |
| Artifact ID | `Test` | Built test artifact name |
| Version | `1.0-SNAPSHOT` | Development snapshot version |
| Java source/target | `17` | Java language and bytecode level |
| Source encoding | `UTF-8` | Compiler source encoding |
| Test source directory | `src/test/java` | Main automation source root |

The build needs JDK 17. If the machine's default `JAVA_HOME` points to Java 8, Maven fails with "invalid target release: 17"; set `JAVA_HOME` to a JDK 17 install for the command.

### Build plugins

| Plugin | Version | Role |
|---|---:|---|
| Maven Compiler Plugin | 3.10.1 | Compiles the code with Java 17 |
| Maven Surefire Plugin | 3.1.2 | Finds and runs the selected TestNG/Cucumber runner |

Surefire selects the runner with:

```xml
<include>**/${app}/cukes/*${runner}.java</include>
```

| Maven property | Framework use |
|---|---|
| `app` | Suite/package name and Excel sheet name |
| `runner` | Cucumber runner class name |
| `execution_type` | `browser`, mobile, mobile view, tablet view, web-mobile or API mode |
| `config` | Device/capability property filename |
| `browser_name` | Chrome, Firefox, Edge or IE |
| `env` | Environment column in the Excel test-data sheet (for example `UAT`, `PROD`) |

Surefire JVM settings: 512 MB initial heap, **4 GB maximum heap** (raised from 2 GB in commit 5a5e6c7, "Pom File Update"), G1 garbage collection, tiered compilation and heap pre-touch.

### Core automation dependencies

| Tool/library | Version | Framework role |
|---|---:|---|
| Selenium Java | 4.11.0 | Web browser automation |
| Appium Java Client | 8.6.0 | Android/iOS app automation |
| Cucumber Java / TestNG / PicoContainer | 7.5.0 | Gherkin steps, TestNG runner, dependency injection |
| TestNG | 7.5 | Test lifecycle and execution engine |
| PicoContainer | 2.15 | General dependency injection |
| Extent Reports Cucumber 7 adapter | 1.7.0 | Spark HTML report |
| Fillo | 1.21 | SQL-style reading of the Excel test data |
| REST Assured | 5.3.0 | API testing |
| ReportPortal Cucumber agent | 5.1.2 | Declared for Cucumber 6 (see section 13) |

### Supporting dependencies

| Library | Version | Typical purpose |
|---|---:|---|
| Lombok | 1.18.34 | Less boilerplate; compile-time only |
| Guava | 32.0.1-jre | Collections and utilities |
| Commons IO | 2.13.0 | File and stream utilities |
| JSoup | 1.14.3 | HTML parsing |
| Gson | 2.10.1 | JSON |
| `org.json` | 20211205 | JSON objects |
| Jackson Core | 2.14.2 | Streaming JSON |
| JavaMail | 1.4.7 | Reading the Email OTP mailbox |
| Jenkins Client | 0.3.8 | Jenkins integration |
| Cassandra | 0.8.1 | Legacy dependency |

## 4. Framework Layers

The architecture is **Feature → Step Definition → Container → Page/Screen → BasePage/BaseScreen**.

### Feature layer

Feature files are grouped by application under `src/test/resources`. Each scenario carries:

- a hook tag (`@WEB` or `@MOBILE`) so the container hooks run,
- a suite tag used by the runner or the command line (`@New_Happy_Path`, `@PROVIDER_HAPPY_PATH`, `@Jenkins`, ...),
- a module tag (for example `@APPOINTMENTS_SETTING`), and
- a checklist test-case ID tag (`@HP-...` for Patient, `@PP-...` for Provider), which the checklist updater uses.

Provider feature files usually start each block with a login scenario. When running a single scenario by line number, include the login scenario it depends on.

### Step-definition layer

| Suite | Step class |
|---|---|
| Patient web | `Happy_Path_Patient_Web/stepDefinitions/NewWebSteps.java` (all patient steps, including the Alex section at the end) |
| Provider web | `Happy_Path_Provider_Web/stepDefinitions/ProviderWebSteps.java` |
| Mobile | `Happy_Path_Patient_Mobile_App/stepDefinitions/MobileSteps.java` |
| Daily Health Check | `Daily_Health_Check/stepDefinitions/ProdWebSteps.java` |

`PatientTwoStepHooks` (patient web) holds only a `@Before("@EmailOTP and @New_Happy_Path")` hook that sets the per-scenario Trusted Devices rule for feature 17.

Assertions are TestNG `Assert` calls in the step layer. Steps get page objects from a container injected by PicoContainer.

The Patient and Provider runners load each other's glue (see section 11), so **a step text must be unique across both step classes**. A duplicate causes an ambiguous-step error in both suites.

### Container and hook layer

| Container | Suite | Field pattern |
|---|---|---|
| `NewPageContainer` | Patient web | public field per page, created in the container |
| `ProviderPageContainer` | Provider web | public field per page, created in `initPages()` |
| `DemoScreenContainer` | Mobile | one field per screen |
| `ProdDemoPageContainer` | Daily Health Check | production pages |

Hooks:

- `@Before("@WEB")` / `@Before("@MOBILE")` clear scenario-level state and store the active `Scenario`.
- `@After("@WEB")` / `@After("@MOBILE")` write collected values to the scenario and attach a screenshot.
- Mobile hooks can relaunch an app that went to the background.

New modules extend these containers; do not add a module-specific container or duplicate hooks. Browser creation and shutdown stay with `SharedDriver`. The same rule applies to generated (MCP/AI) code: move its bindings and page registration into the existing owners and remove any duplicate containers or hooks.

### Page and screen layer

All web pages extend `BasePage`; native screens extend `BaseScreen`.

`BasePage` provides:

- 10-second default visible and invisible `WebDriverWait`s
- `waitForElement`, `waitForElementSeconds`, `waitForElementToAppear`, `waitForElementDisappear`, `waitForElementToBeGone`, `waitForElementIgnoreStale`, `waitForText`, `waitForWindow`, `waitForframeToBeAvailableAndSwitchToIt`
- `jsClick`, `jsScrollIntoView`, `verifyElement`, text entry, frame/window switching, screenshots

`BaseScreen` initializes Appium elements with `AppiumFieldDecorator`.

### Driver and lifecycle layer

`SharedDriver` is the central driver holder. On static initialization it:

1. Generates the execution random ID.
2. Loads the Excel test data for `app` and `env`.
3. Reads `execution_type`.
4. Requests the driver from `DriverUtil`.
5. Registers a JVM shutdown hook that closes sessions.

Without `-Dexecution_type=browser -Dbrowser_name=chrome`, no driver starts. Every scenario then fails with a null page object, and the checklist updater still writes Fail results.

`DriverUtil` creates local Chrome/Firefox/Edge/IE sessions, Chrome mobile/tablet emulation, a remote web session, and Appium sessions from `config/mobile`.

## 5. End-to-End Execution Workflow

```mermaid
flowchart TD
    A[Maven command] --> B[Surefire selects runner from app and runner]
    B --> C[Cucumber applies features, tags, glue and plugins]
    C --> D[SharedDriver loads Excel data and creates the driver]
    D --> E[PicoContainer creates the page or screen container]
    E --> F[Gherkin step matched to a step definition]
    F --> G[Step calls a page or screen method]
    G --> H[Page waits for the locator and acts]
    H --> I[TestNG assertion records pass or fail]
    I --> J[Hooks attach logs and screenshots]
    J --> K[Extent, Cucumber and Surefire reports written]
    K --> L[ChecklistResultUpdater writes Pass/Fail to the checklist]
    L --> M[JVM shutdown hook closes the driver]
```

### Run commands

Patient web, full suite:

```powershell
mvn clean test `
  -Dapp=Happy_Path_Patient_Web -Drunner=NewWebCukes `
  -Dexecution_type=browser -Dbrowser_name=chrome -Denv=UAT `
  "-DargLine=-Dextent.reporter.spark.out=reports/Extent-Report/WebApp-QAResults.html -Dsysteminfo.AppName=Demo-QA"
```

Provider web, one feature (the runner's hard-coded tag is overridden on the command line):

```powershell
mvn test `
  -Dapp=Happy_Path_Provider_Web -Drunner=ProviderWebCukes `
  -Dtest=Happy_Path_Provider_Web.cukes.ProviderWebCukes `
  -Dexecution_type=browser -Dbrowser_name=chrome -Denv=UAT `
  "-Dcucumber.features=src/test/resources/Happy_Path_Provider_Web/04_Non_Alex_Appointment_Setting.feature" `
  "-Dcucumber.filter.tags=@PROVIDER_HAPPY_PATH"
```

- **Run selected scenarios:** append line numbers to the feature path, for example `...feature:5:17:614`. Use the line of the `Scenario` keyword, or of an `Examples` row to run that row only. Re-check line numbers after any feature edit.
- **Pin the runner:** `-Dtest=<package>.cukes.<Runner>` stops Surefire from picking up stray classes that the IDE compiles into `target/test-classes`.
- **Dry run:** add `"-Dcucumber.execution.dry-run=true"` to check for undefined or ambiguous steps without a browser.
- **Compile only:** `mvn -q test-compile`.
- **Daily Health Check (PROD):** `-Dapp=Daily_Health_Check -Drunner=ProdWebCukes -Denv=PROD`, tag `@Jenkins`.
- **Only one run at a time:** runs share `target/` and the report files, so never run two Maven builds on this project at once (including an IDE run).

## 6. Page Inventory

### Patient web pages (`Happy_Path_Patient_Web/pages`)

| Area | Page classes |
|---|---|
| Login, home, dashboard | `HomePage`, `DashboardPage`, `SimpleMode`, `Global_Search`, `Language` |
| Appointments | `AppointmentsPage`, `Appointment_Calendar`, `Appointment_Fees`, `Easy_Booking`, `Self_Check_In`, `Service_Based_Appointments` |
| Alex practice | `Alex_Appointments`, `Alex_Provider_Settings`, `Alex_Health_Records`, `AlexHealthRecords` |
| Health records | `MyHealthRecordsPage`, `MyHealthIndicators`, `Health_Documents`, `MyHealthDocumentsPage`, `MedicAlert`, `Seek_My_Health` |
| Prescriptions | `RepeatPrescription`, `Pharmacy_Favourites` |
| Messages, notifications | `MessagesPage`, `Patient_Messages`, `Patient_Notifications` |
| Account | `Patient_Profile`, `ProfilesPage`, `Two_Step_Verification`, `My_Payments`, `Connected_Services`, `MyHealthCentresPage` |
| Help | `Help_Support`, `ResourcesPage` |

### Provider web pages (`Happy_Path_Provider_Web/pages`)

| Area | Page classes |
|---|---|
| Login, session, navigation | `LoginPage`, `ProviderHomePage`, `ProviderDashboardNavigationPages`, `ProviderSessionTimeoutPage`, `ProviderTwoStepVerificationPage`, `ProviderFooterLinkVerificationPages`, `ProviderSupportCentrePage` |
| Appointment configuration | `AppointmentSettingPage`, `ApptConfigPatientViewPage`, `PhoneAppointmentSettingPage`, `AppointmentReasonPage`, `AppointmentMessagePage`, `AppointmentRemainderSettingsPage`, `AlternativeProviderPage`, `ManageProvidersPage`, `MyAppointmentPage`, `ConfigureServicesPage`, `SetupServicesPage` |
| Pre-screening | `PreScreeningPage`, `PreScreeningQuestionnairePage` |
| Payments | `OnlinePaymentSettingsPage`, `MerchantAccountSetupPage`, `PaymentReportPage`, `RRPScriptFeeSettingsPage`, `RepeatScriptSettingPage` |
| Messaging | `ProviderMessagesPage`, `SecureMessagingComposeCheckPage`, `GroupMessageEmailPage`, `SMSSettingsPage`, `NoticeBoardPage` |
| Video | `VideoConsultationsPage`, `VideoConsultationsSettingPage` |
| Patients and records | `ProviderPatientSearchPage`, `ProviderPatientRecordsPages`, `ProviderSettingsPatientImpactPage`, `SelfRegistrationPage`, `RecallSettingPage` |
| Practice and reporting | `PracticeTermsPage`, `PracticeDirectoryPage`, `ProviderProfileFlowsPages`, `ProviderReportingPages`, `ReportAdminPage`, `SehrAuditPage`, `ConnectedServicesPage`, `MedicAlertPage`, `CareKioskPage`, `ReferralHubPage` |

### Mobile screens

`LoginScreen`, `HomeScreen`, `AppointmentsScreen`, `HealthRecordsScreen`, `RepeatRequestPrescriptionScreen`, `MessageScreen`.

### Daily Health Check page

`ProdHomePage`.

## 7. Locator Storage

There is no central object repository. Locators live in the page or screen class that owns the behaviour.

### Web locator styles

Static locators use PageFactory fields:

```java
@FindBy(how = How.XPATH, using = "//span[text()='Sign in']")
protected WebElement signInButton;
```

Alternative locators for one element use `@FindAll`:

```java
@FindAll({
    @FindBy(xpath = "//h1[contains(text(),'Welcome')]"),
    @FindBy(xpath = "//h3[contains(text(),'Start managing your health')]")
})
protected WebElement welcomeContent;
```

Dynamic locators are string templates filled at runtime:

```java
protected String optionXpath = "//span[contains(text(),'<<REPLACEMENT>>')]";
By option = By.xpath(optionXpath.replace("<<REPLACEMENT>>", expectedValue));
```

Newer provider code (for example `AppointmentSettingPage`) also builds case-insensitive XPaths from visible label text: find the label, then the following input or radio group. Where a label is reused on the page, pass the full label text (for example "Enable In-Person Consultation Mode", not "In-Person"); otherwise the first match may be a different section.

### Mobile locator styles

```java
@AndroidFindBy(xpath = "//android.widget.Button[@text='Appointments']")
@iOSXCUITFindBy(id = "Appointments")
protected WebElement appointmentsButton;
```

### Adding a locator

1. Put it in the page or screen that owns the UI.
2. Prefer stable IDs, names, `formcontrolname`, ARIA attributes or exact visible text.
3. Use XPath only when there is no stable direct locator.
4. Use `@FindAll` for known environment variants.
5. Use a `<<REPLACEMENT>>` template for data-dependent elements.
6. Wait through `BasePage`/`BaseScreen` before acting.
7. Return a boolean or value from the page; assert in the step.

## 8. Waits and Synchronization

- `BasePage` has 10-second default waits and the explicit-wait helpers listed in section 4.
- Most methods wait for the Angular Material spinner (`mat-progress-spinner`) to disappear before continuing. Some also wait up to 30 seconds for it to *appear* first; on fast pages that wait times out harmlessly but adds 30 seconds.
- Re-rendering Angular pages cause stale-element errors. Wrap polling loops in try/catch and re-find the element; retry a selection once when the page re-renders.
- Older methods still use `waitForSeconds`. New code should use condition-based waits.

## 9. Test Data

Source: `config/testdata/testdata.xlsx`.

1. `SharedDriver` calls `TestDataUtil.loadData(...)`.
2. The sheet is chosen by `-Dapp`. **Only that sheet is read**, so a Provider run can't see Patient-sheet keys.
3. The value column is chosen by `-Denv` (`UAT` is column B).
4. Column A (`KEY`) is the lookup key.
5. Features and code use `&KEY&` placeholders.

`TestDataUtil.getValue("&KEY&")` resolves in this order (verified in code):

1. Java system property with the upper-case key (for example `-DURL=...`)
2. Keys containing `_RANDOM`: the Excel value plus the execution random ID
3. The Excel value

There is **no** `MMH_<KEY>` environment-variable tier.

`getListOfValue(...)` splits a semicolon-separated Excel value into a list (Excel only).

**Missing keys are not reported as errors.** If a key isn't in the sheet, `getValue` prints "Exception For TestData getValue" and returns the literal `&KEY&` text. Check new keys exist in the right sheet before running. `AppointmentSettingPage.applyAppointmentSettingAPC` now rejects an unresolved `&KEY&` and reads back typed values. Other methods don't, and may type the key text into the app.

Editing the workbook:

- Back up the file first.
- Close Excel before editing.
- Add new keys at the end of the correct sheet.

### Email OTP (patient web)

`cap.utilities.EmailOtp` reads the one-time code that MMH emails to the test mailbox. Mailbox settings come from:

1. system properties,
2. environment variables, or
3. the git-ignored `.env` file at the project root (`EMAIL_OTP_USER`, `EMAIL_OTP_PASSWORD` = a Gmail app password; another path can be set with `EMAIL_OTP_ENV_FILE`).

Never commit `.env` or print its values.

### Microsoft Authenticator (patient web)

`cap.utilities.AuthenticatorApp` generates RFC 6238 codes from the Base32 enrollment secret, supplied as `-DAUTHENTICATOR_SECRET=...` or the Excel key `AUTHENTICATOR_SECRET`. Don't print the secret or generated codes.

### Run logs contain test data

`getValue` prints every value it resolves (`strValue :: ...`), and runs print the loaded data map. This includes passwords, OTPs and test email addresses. Don't share raw run logs; filter out those lines first.

## 10. Reports

| Report | Location | Notes |
|---|---|---|
| Extent Spark | `reports/Extent-Report/QAResults.html` (default) | Path can be overridden with `-Dextent.reporter.spark.out=...` inside `-DargLine`. Images are embedded as Base64. Runner `@AfterClass` adds system info (application name, URL, browser, ...). |
| Cucumber HTML/JSON | `reports/WEB/index.html`, `reports/WEB/cucumber.json` | Overwritten by every run. Copy them before the next run if you need them. |
| Surefire/TestNG | `target/surefire-reports/` | `index.html`, `emailable-report.html`, `testng-results.xml`, `testng-failed.xml` |
| Failed-scenario list | `target/failedrerun.txt` | Written by the `rerun:` plugin; rerun failures with `ProviderWebCukes` and `"-Dcucumber.features=@target/failedrerun.txt"` |
| Checklist results | `config/excel/*Checklist*.xlsx` | See below |

### Checklist result updater

`cap.utilities.ChecklistResultUpdater` is a Cucumber plugin registered in the runners:

| Runner | Plugin entry | Workbook | Sheet | ID prefix | Result column |
|---|---|---|---|---|---|
| `NewWebCukes` | `ChecklistResultUpdater:patient` | `MMH_Patient_Portal_Happy_Path_Checklist_V9_3_2_FINAL.xlsx` | Happy Path Checklist - Web | `HP` | O |
| `ProviderWebCukes` | `ChecklistResultUpdater:provider` | `MMH_Provider_Portal_Happy_Path_Checklist_V9_3_2_FINAL.xlsx` | Happy Path Checklist | `PP` | P |

After a run it:

- writes Pass or Fail against every executed test-case ID tag,
- marks the automation-tag column Yes,
- recalculates the Summary sheet and stamps "Last Automation Run" in cell A8,
- saves a backup to `reports/Checklist-Backup` first. Only one backup per checklist is kept: each run saves a new timestamped copy and deletes the older ones.

Settings are in `src/test/resources/checklist.properties`. Any setting can be overridden from the command line; for example, `-Dchecklist.update.enabled=false` turns updates off (useful for debug runs).

## 11. Runner Map

| Runner | Feature source | Hard-coded tag | Glue |
|---|---|---|---|
| `NewWebCukes` | `Happy_Path_Patient_Web` | `@New_Happy_Path` | Patient web + Provider web |
| `ProviderWebCukes` | `Happy_Path_Provider_Web` | `@PROVIDER_RRP_SCRIPT_FEE_SETTING` (override with `-Dcucumber.filter.tags`) | Provider web + Patient web |
| `AndroidMobileCukes` | `Happy_Path_Patient_Mobile_App` | `@HAPPY_PATH_MOBILE` | Mobile + Patient web |
| `iOSMobileCukes` | `src/test/resources/features/Happy_Path_Patient_Mobile_App` (folder does not exist) | `@Mobile_Message` | Mobile |
| `ProdWebCukes` | `Daily_Health_Check` | `@Jenkins` | Daily Health Check + Patient web |
| `ProdMobileViewCukes` | `Daily_Health_Check` | `@HAPPY_PATH` | Daily Health Check |

The Provider suite intentionally has only one runner, `ProviderWebCukes` (`ReRunnerClass` was removed on 21 Dec 2026). Select a single feature or tag with `-Dcucumber.features` and `-Dcucumber.filter.tags` rather than editing the runner.

## 12. Team Conventions for New Code

| Situation | Where the code goes |
|---|---|
| New patient-web page logic | `Happy_Path_Patient_Web/pages/Service_Based_Appointments.java`, registered in `NewPageContainer` as `serviceBasedAppointments`, unless a specific file is named for the feature |
| Patient-web fixes | The existing page class of that module (for example `MessagesPage`, `Easy_Booking`, `AppointmentsPage`). No `*Fix` subclasses or swap hooks. Never in Provider packages. |
| Patient-web steps | `NewWebSteps.java` only |
| Provider pages and steps | Provider page classes + `ProviderWebSteps.java` |
| Provider feature 04 (`04_Non_Alex_Appointment_Setting`) patient-side scenarios | Must not change Patient pages. Logic and locators go in `AppointmentSettingPage` or `ApptConfigPatientViewPage`; steps go in `ProviderWebSteps`. These may call Patient page methods unchanged. |
| Provider feature 09 (service-based appointments) | Alex provider login and Rainbow Medical Centre only, never Automation1_HC1. Fixes go in `ConfigureServicesPage` / `ProviderWebSteps`. |

Test-account rule: the patient account can book at most 4 appointments per day. Run the "Prep - Canceling all the appointments" scenario before booking blocks.

## 13. Application 9.3.7 (hotfix) Behaviours the Scripts Handle

| Behaviour | Handled in |
|---|---|
| Provider Appointment Settings is read-only until **Edit** is clicked | `AppointmentSettingPage.apcOpenEditModeIfNeeded()`, called before rule, option and field changes |
| Provider sign-out lands on the B2C Sign In page | Provider login steps |
| Home page has only SIGN IN / SIGN UP (no public "Provider Login" or search) | Easy Booking opened directly at `/authentication/health-centre-gp-search` (`AppointmentSettingPage.openEasyBookingSearchSignedOut`) |
| Patient Book Appointment may first show "Select your Appointment Health Centre" | `AppointmentsPage.handleSelectAppointmentHealthCentrePage` |
| Patient dashboard can be slow after refresh | `HomePage.waitForHomePageAfterRefresh` |
| Reason-mandatory check shows an "Information – Please select reason for booking" popup | `ApptConfigPatientViewPage.verifyReasonRequiredValidation` (detects it and closes it with OK) |
| Signed-out Easy Booking shows the same 4 doctors for every rule (A–E) | Test data `EB_RULE_*_OFFERED` follows what is shown; raised as a possible app issue |
| Patient appointment Terms & Conditions popup has no body text | S12 Terms check commented out in feature 04 (line 715); raised as an app issue |

## 14. Known Gaps and Maintenance Notes

- **Untracked files the committed runners depend on:** `cap/utilities/ChecklistResultUpdater.java` is referenced by `NewWebCukes` and `ProviderWebCukes`, but it isn't in Git. `PatientTwoStepHooks.java` isn't in Git either. A fresh clone won't run until both are committed.
- **Test-data keys still missing** (feature 04, S12 "Session names excluded"): `APC_EXCLUDED_SESSION_NAME`, `APC_EXCLUDED_SESSION_BOOKING`, `APC_EXCLUDED_SESSION_SLOT_TIME`. They need a real session name and slot time from the Automation1_HC1 schedule.
- `iOSMobileCukes` points to a feature folder that doesn't exist.
- Runner tags are hard-coded; prefer command-line tag overrides.
- Page and step classes are large (`ProviderWebSteps` and `AppointmentSettingPage` are among the biggest). Keep new code in the owning page.
- Locators are mostly XPath; prefer stable attributes where available.
- Legacy `waitForSeconds` calls and "wait for the spinner to appear" waits add run time.
- ReportPortal is declared with a Cucumber 6 agent while the framework uses Cucumber 7; check compatibility before enabling it.
- Feature files use CRLF line endings; keep them when editing.
- Features not currently run (team decision):
  - 18, 19, 29, 31, 36, 46 and 48 (Provider).
  - 30 and 32 need an admin login.
  - 23 S11 is manual.
  - PP-MSG-03.01 is N/A in 9.3.7.

## 15. Adding a New Automated Flow

1. Add or update a `.feature` file in the right suite folder, with the hook tag (`@WEB`/`@MOBILE`), the suite tag and the checklist ID tag (`@HP-...`/`@PP-...`).
2. Reuse existing login and navigation steps.
3. Add only missing steps, to the suite's existing step class. Check the step text isn't already used in the other web suite.
4. Add locators and actions to the owning page (see section 12 for which file).
5. Register a new page class in the existing container only when a new class is introduced. For provider pages: a public field initialized in `ProviderPageContainer.initPages()`. Don't create a new container.
6. Add new test-data keys to the sheet named by `-Dapp`, using `&KEY&` placeholders.
7. Compile with `mvn -q test-compile`, dry-run the feature, then run the targeted scenarios.
8. Review the Extent, Cucumber and Surefire reports and the failure screenshots. Check the checklist rows were updated as expected.

This keeps the Feature → Step Definition → Container → Page/Screen → Base Utility architecture.
