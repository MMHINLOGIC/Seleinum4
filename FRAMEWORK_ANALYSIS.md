# MMH Automation Framework Analysis

## 1. Overview

This repository is a Maven-based Java automation framework for the Manage My Health application. It combines Selenium WebDriver, Appium, Cucumber BDD, TestNG, PicoContainer dependency injection, Excel-driven test data, and Extent Reports.

The framework currently supports these execution areas:

- Patient web portal and responsive/mobile-browser views
- Provider web portal
- Native Android and iOS patient applications
- Production-oriented patient flows
- API testing dependencies through REST Assured

Current repository snapshot:

| Item | Count |
|---|---:|
| Cucumber feature files | 33 |
| Scenario/Scenario Outline declarations | 409 |
| Classes named `*Page.java` | 26 |
| Application mobile screen classes | 6, plus `BaseScreen` |
| Step-definition classes | 4 |
| Cucumber runner classes | 8, including the failed-test rerunner |
| `@FindBy` locator declarations | 1,444 |
| Runtime `By.xpath(...)` usages | 1,963 |

These figures describe the current working tree and will change as the suite grows.

## 2. Project Structure

```text
Automation/
├── pom.xml
├── config/
│   ├── Images/
│   ├── mobile/                 # Appium/mobile-device capability files
│   ├── testdata/
│   │   └── testdata.xlsx       # Environment-specific test data
│   └── window/                 # Windows application configuration
├── src/test/java/
│   ├── cap/
│   │   ├── common/             # BasePage and BaseScreen
│   │   ├── helpers/            # Constants
│   │   └── utilities/          # Drivers, properties, dates, test data, waits
│   ├── Happy_Path_Patient_Web_and_MR/
│   │   ├── cukes/              # Patient web Cucumber/TestNG runners
│   │   ├── pages/              # Patient web page objects
│   │   ├── stepDefinitions/    # Patient web step definitions
│   │   └── DemoPageContainer.java
│   ├── Happy_Path_Provider_Web/
│   │   ├── cukes/              # Provider runners and failed-test rerunner
│   │   ├── pages/              # Provider page objects
│   │   ├── stepDefinitions/
│   │   └── ProviderPageContainer.java
│   ├── Happy_Path_Patient_Mobile_App/
│   │   ├── cukes/              # Android and iOS runners
│   │   ├── screens/            # Appium screen objects
│   │   ├── stepDefinitions/
│   │   └── DemoScreenContainer.java
│   └── Prod_Execution/         # Production features, pages, steps and runner
├── src/test/resources/
│   ├── <suite folders>/        # Cucumber feature files
│   ├── cucumber.properties
│   ├── extent.properties
│   ├── extent-config.xml
│   └── env.properties
├── reports/
│   ├── Extent-Report/          # Extent Spark HTML reports
│   └── WEB/                    # Cucumber HTML and JSON reports
└── target/
    ├── test-classes/           # Compiled test code and copied resources
    └── surefire-reports/       # Maven/TestNG reports
```

The project places automation implementation under `src/test/java`; there is no application source layer under `src/main/java`.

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

The Maven Compiler Plugin uses `${java-version}` for both `source` and `target`. The additional `maven.compiler.source` and `maven.compiler.target` properties are also set to Java 17.

### Build plugins

| Plugin | Version | Role |
|---|---:|---|
| Maven Compiler Plugin | 3.10.1 | Compiles the Java automation code using Java 17 |
| Maven Surefire Plugin | 3.1.2 | Discovers and executes the selected TestNG/Cucumber runner |

Surefire selects a runner with this pattern:

```xml
<include>**/${app}/cukes/*${runner}.java</include>
```

The Maven command supplies the values used by that pattern and by the framework:

| Maven property | Framework use |
|---|---|
| `app` | Suite/package name and Excel sheet name |
| `runner` | Cucumber runner class name |
| `execution_type` | Browser, mobile, mobile view, tablet view, web-mobile, or API mode |
| `config` | Device/capability property filename |
| `browser_name` | Chrome, Firefox, Edge, or IE driver selection |
| `env` | Environment column in the Excel test-data sheet |

Surefire also configures a 512 MB initial heap, 2 GB maximum heap, G1 garbage collection, tiered compilation, and pre-touching of heap pages.

### Core automation dependencies

| Tool/library | Version | Framework role |
|---|---:|---|
| Selenium Java | 4.11.0 | Web browser automation |
| Appium Java Client | 8.6.0 | Android/iOS application automation |
| Cucumber Java | 7.5.0 | Gherkin step implementation |
| Cucumber TestNG | 7.5.0 | Runs Cucumber scenarios through TestNG |
| Cucumber PicoContainer | 7.5.0 | Constructor-based dependency injection for steps/containers |
| TestNG | 7.5 | Test lifecycle and execution engine |
| PicoContainer | 2.15 | General dependency-injection support |
| WebDriverManager | 5.5.3 | Browser-driver management support |
| Extent Reports Cucumber adapter | 1.7.0 | Spark HTML report generation |
| Fillo | 1.21 | SQL-style reading/updating of Excel test data |
| REST Assured | 5.3.0 | API testing support |
| ReportPortal Cucumber agent | 5.1.2 | ReportPortal integration dependency |

### Supporting dependencies

| Library | Version | Typical purpose in the framework |
|---|---:|---|
| Lombok | 1.18.34 | Reduces Java boilerplate; provided only at compile time |
| Guava | 32.0.1-jre | Collections and utility functions |
| Commons IO | 2.13.0 | File and stream utilities |
| JSoup | 1.14.3 | HTML parsing |
| Gson | 2.10.1 | JSON serialization/deserialization |
| `org.json` | 20211205 | Direct JSON object processing |
| Jackson Core | 2.14.2 | Streaming JSON processing |
| JavaMail | 1.4.7 | Email workflow support |
| Jenkins Client | 0.3.8 | Jenkins integration |
| Cassandra | 0.8.1 | Legacy Cassandra client dependency |
| CGLIB | 3.3.0 | Runtime proxy/code generation |
| Byte Buddy | 1.12.3 | Runtime bytecode generation |

## 4. Framework Layers

### Feature layer

Feature files are grouped by business application under `src/test/resources`. They use tags such as `@WEB`, `@MOBILE`, `@AITest`, and provider-specific tags to select scenarios in runner classes.

Examples:

- Patient web: appointments, health records, repeat prescriptions, messages and AI-generated tests
- Provider web: appointment settings, messages, payment settings, recalls, services and video consultations
- Patient mobile app: appointments, health records, repeat prescriptions and messages
- Production execution: shared login and patient workflows

### Step-definition layer

Step classes translate Gherkin into page/screen method calls:

- `Happy_Path_Patient_Web_and_MR/stepDefinitions/WebSteps.java`
- `Happy_Path_Provider_Web/stepDefinitions/ProviderWebSteps.java`
- `Happy_Path_Patient_Mobile_App/stepDefinitions/MobileSteps.java`
- `Prod_Execution/stepDefinitions/ProdWebSteps.java`

Assertions are primarily TestNG `Assert` calls. Step definitions retrieve page objects through a container injected by PicoContainer.

### Container and hook layer

The page/screen containers create page objects with a shared driver and expose them to step classes:

- `DemoPageContainer` initializes patient web page objects.
<<<<<<< HEAD
- `ProviderPageContainer` initializes provider page objects, including `LoginPage` through its public `loginPage` field in `initPages()`.
=======
- `ProviderPageContainer` initializes provider page objects.
>>>>>>> 87d8b7a129b95926da14152d57bd7844b45e4e7b
- `DemoScreenContainer` initializes mobile screen objects.
- `ProdDemoPageContainer` supports production execution.

The containers also implement Cucumber hooks:

- `@Before` clears scenario-level log/test-data state and stores the active `Scenario`.
- `@After` writes collected values into the scenario.
- Web/provider hooks attach a screenshot when a scenario fails.
- Mobile hooks attach screenshots and contain application-state/relaunch handling.

<<<<<<< HEAD
New modules extend these existing containers; they do not introduce a module-specific container. Login bindings are in `Happy_Path_Provider_Web/stepDefinitions/ProviderWebSteps.java` and use its constructor-injected `ProviderPageContainer`. `LoginPageCukes` selects `Login_Page.feature` / `@LOGIN_PAGE` with `Happy_Path_Provider_Web` glue, which includes the existing provider hooks. The provider `@WEB` after hook performs its normal reporting and failure screenshot first, then restores windows opened by tagged Login scenarios in a `finally` block. Browser creation and shutdown remain owned by `SharedDriver`. This same integration rule applies to MCP-generated code: migrate generated bindings and page registration into the existing suite owners and remove duplicate containers/hooks before accepting the output.

=======
>>>>>>> 87d8b7a129b95926da14152d57bd7844b45e4e7b
### Page and screen layer

All web page objects extend `BasePage`. Native mobile screen objects extend `BaseScreen`.

`BasePage` provides shared browser actions such as:

- Explicit visibility and clickability waits
- Element interaction and JavaScript clicks
- Text/value entry
- Frame and window switching
- Scrolling
- Element verification
- Screenshot attachment
- URL comparison

`BaseScreen` initializes Appium elements with `AppiumFieldDecorator` and provides reusable mobile interaction behavior.

### Driver and lifecycle layer

`SharedDriver` is the central driver holder. During static initialization it:

1. Generates execution-specific random IDs.
2. Loads Excel test data for the selected `app` and `env`.
3. Reads `execution_type`.
4. Requests the appropriate WebDriver/Appium driver from `DriverUtil`.
5. Registers a JVM shutdown hook to close active sessions.

`DriverUtil` creates:

- Local Chrome, Firefox, Edge and Internet Explorer sessions
- Chrome mobile-emulation/tablet-emulation sessions
- A configured remote web session
- Appium sessions from files under `config/mobile`

Chrome preferences configure download handling, disable notifications and credential prompts, and remove common automation UI switches.

## 5. End-to-End Execution Workflow

```mermaid
flowchart TD
    A[Maven command] --> B[Surefire selects runner from app and runner properties]
    B --> C[Cucumber runner applies feature path, tags, glue and plugins]
    C --> D[SharedDriver loads Excel data and creates driver]
    D --> E[PicoContainer creates page or screen container]
    E --> F[Cucumber matches Gherkin step to step definition]
    F --> G[Step definition calls page or screen method]
    G --> H[Page object waits for locator and performs Selenium or Appium action]
    H --> I[TestNG assertion records pass or failure]
    I --> J[Cucumber hooks attach logs and failure screenshots]
    J --> K[Extent, Cucumber and Surefire reports are written]
    K --> L[JVM shutdown hook closes driver sessions]
```

Example patient web execution:

```powershell
mvn clean test `
  -Dapp=Happy_Path_Patient_Web_and_MR `
  -Dexecution_type=browser `
  -Drunner=DemoWebCukes `
  -Dbrowser_name=chrome `
  -Denv=UAT `
  "-DargLine=-Dextent.reporter.spark.out=reports/Extent-Report/Web-QAResults.html -Dsysteminfo.AppName=Demo-QA"
```

At the current snapshot, `DemoWebCukes` points to the patient web feature folder and filters scenarios with `@AITest`.

## 6. Page Inventory

### Patient web pages

| Page class | Primary responsibility |
|---|---|
| `HomePage` | Portal entry, login/OTP, dashboard and common navigation |
| `AppointmentsPage` | Appointment creation, confirmation, payment and appointment views |
| `RepeatPrescription` | Repeat-prescription request and status workflows |
| `MyHealthRecordsPage` | Conditions, clinic notes, allergies, immunisations, recalls and records |
| `MessagesPage` | Patient messaging workflows |
| `AiTest` | Important Update/Terms and Privacy acknowledgement workflow |

### Provider web pages

The provider suite separates configuration and operational areas into page objects:

- `ProviderHomePage`
- `AppointmentSettingPage`
- `PhoneAppointmentSettingPage`
- `AppointmentReasonPage`
- `AppointmentMessagePage`
- `AppointmentRemainderSettingsPage`
- `MyAppointmentPage`
- `PreScreeningPage`
- `PreScreeningQuestionnairePage`
- `OnlinePaymentSettingsPage`
- `RepeatScriptSettingPage`
- `RRPScriptFeeSettingsPage`
- `RecallSettingPage`
- `SetupServicesPage`
- `SMSSettingsPage`
- `ProviderMessagesPage`
- `VideoConsultationsPage`
- `VideoConsultationsSettingPage`
- `AlternativeProviderPage`
- `ManageProvidersPage`

### Mobile screens

- `LoginScreen`
- `HomeScreen`
- `AppointmentsScreen`
- `HealthRecordsScreen`
- `RepeatRequestPrescriptionScreen`
- `MessageScreen`

### Production page

- `ProdHomePage` contains locators and actions used by the production execution package.

## 7. XPath and Locator Storage Process

The framework does not use a separate central object-repository file. Locators are stored next to the behavior they support inside page or screen classes.

### Web locator styles

Static web locators normally use PageFactory fields:

```java
@FindBy(how = How.XPATH, using = "//span[text()='Sign in']")
protected WebElement signInButton;
```

Alternative locators for one logical element use `@FindAll`:

```java
@FindAll({
    @FindBy(xpath = "//h1[contains(text(),'Welcome')]") ,
    @FindBy(xpath = "//h3[contains(text(),'Start managing your health')]")
})
protected WebElement welcomeContent;
```

Dynamic locators are stored as string templates and populated at runtime:

```java
protected String optionXpath =
        "//span[contains(text(),'<<REPLACEMENT>>')]";

By option = By.xpath(
        optionXpath.replace("<<REPLACEMENT>>", expectedValue));
```

Some methods also create direct `By.xpath(...)` instances for runtime waits, repeated elements, or data-dependent selections.

### Mobile locator styles

Native mobile screens store platform-specific selectors on the same field:

```java
@AndroidFindBy(xpath = "//android.widget.Button[@text='Appointments']")
@iOSXCUITFindBy(id = "Appointments")
protected WebElement appointmentsButton;
```

This lets one screen method work with Android or iOS while the Appium decorator resolves the correct locator.

### Locator initialization

- `BasePage` initializes web page fields with `PageFactory` and `AppiumFieldDecorator`.
- `BaseScreen` initializes native screen fields using `AppiumFieldDecorator` with a five-second decoration timeout.
- Containers construct every required page/screen with the shared driver.

### Recommended locator addition process within this framework

1. Add the locator to the page/screen that owns the UI behavior.
2. Prefer stable IDs, names, labels, ARIA attributes, or exact user-visible text.
3. Use XPath only when a stable direct locator is unavailable.
4. Use `@FindAll` when the same component has known environment-specific variants.
5. Use a `<<REPLACEMENT>>` template for data-dependent elements instead of duplicating methods.
6. Wait through `BasePage`/`BaseScreen` before interacting.
7. Keep assertions in the step layer where practical; return a boolean or actual value from the page layer.

## 8. Wait and Synchronization Strategy

The web base class creates ten-second default visible and invisible waits. It also exposes configurable explicit-wait helpers, including:

- `waitForElement(By)`
- `waitForElement(By, seconds)`
- `waitForElementClickable(...)`
- `waitForElementDisappear(...)`
- `waitForElementToAppear(...)`
- stale-element recovery helpers

Individual page methods frequently wait for the Angular Material progress spinner to disappear before proceeding. Some older methods still use `waitForSeconds`; new work should prefer condition-based explicit waits to reduce execution time and flakiness.

## 9. Test-Data Process

The main test-data source is:

```text
config/testdata/testdata.xlsx
```

Execution flow:

1. `SharedDriver` calls `TestDataUtil.loadData(...)` during initialization.
2. The Excel sheet is selected using `-Dapp`.
3. The environment column is selected using `-Denv`.
4. The `KEY` column becomes the lookup key.
5. Feature files and Java code refer to data with `&KEY&` placeholders.
6. `TestDataUtil.getValue(...)` resolves the placeholder.

Resolution priority for a placeholder is:

1. Environment variable named `MMH_<NORMALIZED_KEY>`
2. Java system property matching the normalized key
3. Value loaded from the selected Excel sheet/environment column

Keys containing `_RANDOM` append the execution-specific random ID. Semicolon-delimited Excel values are converted to lists by `getListOfValue(...)`.

This structure supports local, CI and environment-specific overrides without hard-coding secrets in feature files.

### Microsoft Authenticator for patient web login

For a patient account enrolled in Microsoft Authenticator, the web login page detects the two-step verification prompt and generates its six-digit time-based code with `cap.utilities.AuthenticatorApp`. The utility follows RFC 6238 (30-second period, HMAC-SHA1, six digits) and accepts the Base32 shared secret created when the test account was enrolled. A code cannot be derived from the authenticator app name or the user's password alone.

Configure the enrollment secret outside the feature file using either:

- Environment variable `MMH_AUTHENTICATOR_SECRET`
- Java system property `-DAUTHENTICATOR_SECRET=<Base32-secret>`
- The selected Excel test-data sheet with key `AUTHENTICATOR_SECRET`

`TestDataUtil.getValue("&AUTHENTICATOR_SECRET&")` resolves configuration in its normal environment-variable, system-property, then Excel order. Do not print the secret or generated code in logs. The patient appointment login scenario explicitly checks that the authenticator secret is available before submitting credentials; `HomePage.clickSignInButton()` supplies a fresh code when the verification prompt appears.

## 10. Report Generation

The framework produces multiple report types from one execution.

### Extent Spark report

The Cucumber runners register:

```text
com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:
```

`src/test/resources/extent.properties` enables Spark output and sets the default path:

```text
reports/Extent-Report/QAResults.html
```

It also configures:

- `extent-config.xml` for theme, title and report name
- Base64 image embedding
- Screenshot directories
- View order for dashboard, tests, categories, exceptions, authors, devices and logs

Runner `@AfterClass` methods add system information such as application name, URL, build, operating system, browser, browser version, machine and automation user.

The output path can be overridden through the Maven `argLine`, allowing separate reports for web, real-device mobile and other suites.

### Cucumber HTML and JSON

Web runners write:

```text
reports/WEB/index.html
reports/WEB/cucumber.json
```

The JSON file can be consumed by dashboards or downstream CI/reporting tools.

### TestNG and Maven Surefire

Surefire/TestNG writes execution artifacts under:

```text
target/surefire-reports/
```

Important files include:

- `index.html`
- `emailable-report.html`
- `testng-results.xml`
- `testng-failed.xml`
- `TEST-<runner-class>.xml`
- Runner text output

### Screenshots and scenario logs

The web/provider `@After` hooks attach a PNG screenshot to the Cucumber scenario when it fails. Collected test-data/log values are added to the scenario before report generation. Mobile hooks attach screenshots and can relaunch an application that entered the background or stopped unexpectedly.

### Failed-scenario rerun

The provider runner includes:

```text
rerun:target/failedrerun.txt
```

`ReRunnerClass` reads that file as its feature source, enabling a second run of failed scenarios.

## 11. Current Runner Map

| Runner | Feature source | Current tag focus |
|---|---|---|
| `DemoWebCukes` | Patient web resources | `@AITest` |
| `DemoMobileViewCukes` | Patient mobile-view path | `@HAPPY_PATH` |
| `ProviderWebCukes` | Provider web resources | `@PROVIDER_SINGLE_SCREEN` |
| `ProviderMobileWebCukes` | Provider web resources | `@PROVIDER_RRPS` |
| `AndroidMobileCukes` | Patient mobile resources | `@HAPPY_PATH_MOBILE1` |
| `iOSMobileCukes` | iOS mobile path | `@Mobile_Message` |
| `ProdMobileViewCukes` | Production resources | `@AI` |
| `ReRunnerClass` | `target/failedrerun.txt` | `@PROVIDER_HAPPY_PATH` |

The tag values are currently hard-coded in runner annotations. Changing the selected scope requires editing a runner tag or introducing a runtime tag property.

## 12. Maintenance Observations

- The framework has broad coverage but several page and step classes are large. New functionality should stay within the owning page object to prevent further growth of shared classes.
- The current web locator strategy is heavily XPath-based. Stable IDs, names and ARIA attributes should be preferred when available.
- Fixed sleeps remain in legacy methods. Explicit waits already exist in `BasePage` and should be the default for new code.
- Some runner feature paths include an extra `features` directory that is not present in the current resource tree. Those runners should be checked before use.
- Extent, Cucumber and Surefire outputs overlap by design; CI should publish only the report types needed by the team.
- The dependency list contains integrations and legacy libraries that may not be used by every suite. Periodic dependency-usage and compatibility reviews would reduce build size and maintenance risk.
- ReportPortal is declared with a Cucumber 6 agent while the framework uses Cucumber 7. Confirm compatibility before enabling that integration.

## 13. Adding a New Automated Flow

Follow this framework-native sequence:

1. Add or update a `.feature` file in the correct resource suite.
2. Reuse existing login and navigation steps where possible.
3. Add only missing step definitions to the suite's existing step class.
4. Add locators and actions to the owning page/screen object.
<<<<<<< HEAD
5. Register a new page object in the existing suite container only when a new page class is introduced. For provider pages, add a public field and initialize it with the existing driver in `ProviderPageContainer.initPages()`. Do not create a separate container for a module or generated script.
6. Use `TestDataUtil` placeholders for environment-dependent data.
7. Add a scenario tag selected by the intended runner. Include the existing container package in runner glue so its hooks execute; keep cleanup in those hooks rather than duplicating it in module steps.
=======
5. Register a new page object in the appropriate container only when a new class is introduced.
6. Use `TestDataUtil` placeholders for environment-dependent data.
7. Add a scenario tag selected by the intended runner.
>>>>>>> 87d8b7a129b95926da14152d57bd7844b45e4e7b
8. Compile with `mvn test-compile` and execute the targeted runner/tag.
9. Review Extent, Cucumber and Surefire outputs, including failure screenshots.

This preserves the existing Feature → Step Definition → Container → Page/Screen → Base Utility architecture.
