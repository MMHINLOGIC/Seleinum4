Feature: Provider dashboard content, header and global search navigation
  Checklist stage '4. Dashboard & Navigation' (PP-DSH-01.01-.09, PP-DSH-02.01-.07).
  The provider signs in once; every scenario starts from the Dashboard.


  @WEB @PROVIDER_DASHBOARD_NAVIGATION @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_DASHBOARD_NAVIGATION @PROVIDER_HAPPY_PATH @PP_DSH_01_01 @PP-DSH-01.01
  Scenario: PP-DSH-01.01 - Dashboard welcome message and left menus
    When the provider opens the Dashboard
    Then the provider dashboard welcome message shows "&DSH01_01_WELCOME_NAME&"
    And the provider dashboard left menu shows "&DSH01_01_MENU_ORDER&" in order
    And each provider dashboard group menu in "&DSH01_01_GROUP_MENUS&" expands

  @WEB @PROVIDER_DASHBOARD_NAVIGATION @PROVIDER_HAPPY_PATH @PP_DSH_01_02 @PP-DSH-01.02
  Scenario: PP-DSH-01.02 - Simple Mode toggle is not displayed
    When the provider opens the Dashboard
    Then the provider dashboard does not display "&DSH01_02_SIMPLE_MODE_LABEL&"
    And the provider Profile menu does not display "&DSH01_02_SIMPLE_MODE_LABEL&"

  @WEB @PROVIDER_DASHBOARD_NAVIGATION @PROVIDER_HAPPY_PATH @PP_DSH_01_03 @PP-DSH-01.03
  Scenario: PP-DSH-01.03 - Version label in the left menu
    When the provider opens the Dashboard
    Then the provider left menu shows the version label "&DSH01_03_VERSION_LABEL&"

  @WEB @PROVIDER_DASHBOARD_NAVIGATION @PROVIDER_HAPPY_PATH @PP_DSH_01_04 @PP-DSH-01.04
  Scenario: PP-DSH-01.04 - New Messages card opens a message
    When the provider opens the Dashboard
    And the provider opens the first message in the dashboard New Messages card
    Then the opened dashboard message is displayed on the provider page "&DSH_INBOX_HEADING&"

  @WEB @PROVIDER_DASHBOARD_NAVIGATION @PROVIDER_HAPPY_PATH @PP_DSH_01_05 @PP-DSH-01.05
  Scenario: PP-DSH-01.05 - New Messages card View Messages opens the Inbox
    When the provider opens the Dashboard
    And the provider clicks View Messages on the dashboard New Messages card
    Then the provider page "&DSH_INBOX_HEADING&" is displayed

  @WEB @PROVIDER_DASHBOARD_NAVIGATION @PROVIDER_HAPPY_PATH @PP_DSH_01_06 @PP-DSH-01.06
  Scenario: PP-DSH-01.06 - Task tab displays task records
    When the provider opens the Dashboard
    Then the provider dashboard Task tab shows the columns "&DSH01_06_TASK_COLUMNS&"
    And the provider dashboard Task tab displays its task records or "&DSH01_06_TASK_EMPTY_MESSAGE&"

  @WEB @PROVIDER_DASHBOARD_NAVIGATION @PROVIDER_HAPPY_PATH @PP_DSH_01_07 @PP-DSH-01.07
  Scenario: PP-DSH-01.07 - Recently Viewed patients opens the patient record
    Given As a user I am on Provider Portal homepage and Navigate to Search Patient
    And As I enter the Search Patient details "&PAT06_SEARCH_PATIENT&"
    And I Click the Search button and verify the search results
    And I open the Patient record from the search results
    When the provider opens the Dashboard
    Then the provider dashboard shows the "&DSH01_07_CARD_TITLE&" card
    When the provider opens the first patient in the "&DSH01_07_CARD_TITLE&" card
    Then the patient record opens in Search Patients

# PP-DSH-01.08 is Manual (18 Dec 2026): the provider dashboard (gp2white1, UAT 9.3.7) shows no SEHR card.
#  @WEB @PROVIDER_DASHBOARD_NAVIGATION @PROVIDER_HAPPY_PATH @PP_DSH_01_08 @PP-DSH-01.08
#  Scenario: PP-DSH-01.08 - SEHR recently accessed patients opens SEHR patient details
#    When the provider opens the Dashboard
#    Then the provider dashboard shows the "&DSH01_08_CARD_TITLE&" card
#    When the provider opens the first patient in the "&DSH01_08_CARD_TITLE&" card
#    Then the provider page "&DSH01_08_SEHR_HEADING&" is displayed

  @WEB @PROVIDER_DASHBOARD_NAVIGATION @PROVIDER_HAPPY_PATH @PP_DSH_01_09 @PP-DSH-01.09
  Scenario: PP-DSH-01.09 - Data Breach Report button opens Report 20
    When the provider opens the Dashboard
    Then the provider dashboard Data Breach Report button shows the NEW badge
    When the provider opens the Data Breach Report
    Then the provider page "&DSH01_09_USAGE_HEADING&" is displayed
    And the selected usage report is "&DSH01_09_REPORT&"
    And searching the usage report "&DSH01_09_REPORT&" shows report data

  @WEB @PROVIDER_DASHBOARD_NAVIGATION @PROVIDER_HAPPY_PATH @PP_DSH_02_01 @PP-DSH-02.01
  Scenario: PP-DSH-02.01 - Global search opens a menu page and returns only role-permitted menus
    When the provider opens the Dashboard
    And the provider searches the header navigation for "&DSH02_01_SEARCH_TERM&"
    And the provider selects the header navigation result "&DSH02_01_MENU_NAME&"
    Then the provider page "&DSH02_01_PAGE_HEADING&" is displayed
    When the provider searches the header navigation for "&DSH02_01_RESTRICTED_TERM&"
    Then no header navigation search results are returned

  @WEB @PROVIDER_DASHBOARD_NAVIGATION @PROVIDER_HAPPY_PATH @PP_DSH_02_02 @PP-DSH-02.02
  Scenario: PP-DSH-02.02 - Global search clear
    When the provider opens the Dashboard
    And the provider searches the header navigation for "&DSH02_02_SEARCH_TEXT&"
    And the provider clears the header navigation search
    Then the header navigation search box is empty

  @WEB @PROVIDER_DASHBOARD_NAVIGATION @PROVIDER_HAPPY_PATH @PP_DSH_02_03 @PP-DSH-02.03
  Scenario: PP-DSH-02.03 - Header ManageMyHealth icon opens the Dashboard
    When the provider clicks the header Messages icon
    And the provider clicks the header ManageMyHealth icon
    Then the provider dashboard is displayed at "&DSH02_03_DASHBOARD_PATH&"

  @WEB @PROVIDER_DASHBOARD_NAVIGATION @PROVIDER_HAPPY_PATH @PP_DSH_02_04 @PP-DSH-02.04
  Scenario: PP-DSH-02.04 - Header Language changes the portal text
    When the provider opens the Dashboard
    And the provider selects the header language "&DSH02_04_LANGUAGE&"
    Then the provider portal first menu reads "&DSH02_04_TRANSLATED_MENU&"
    # Cleanup: restore the default language for the following scenarios.
    When the provider selects the header language "&DSH02_04_DEFAULT_LANGUAGE&"
    Then the provider portal first menu reads "&DSH02_04_DEFAULT_MENU&"

  @WEB @PROVIDER_DASHBOARD_NAVIGATION @PROVIDER_HAPPY_PATH @PP_DSH_02_05 @PP-DSH-02.05
  Scenario: PP-DSH-02.05 - Header Messages opens the Inbox
    When the provider opens the Dashboard
    And the provider clicks the header Messages icon
    Then the provider page "&DSH_INBOX_HEADING&" is displayed

  @WEB @PROVIDER_DASHBOARD_NAVIGATION @PROVIDER_HAPPY_PATH @PP_DSH_02_06 @PP-DSH-02.06
  Scenario: PP-DSH-02.06 - Header Messages unread badge decreases after reading a message
    When the provider opens the Dashboard
    And the provider notes the header Messages unread count
    And the provider clicks the header Messages icon
    Then the provider Inbox shows unread messages
    When the provider reads the first unread Inbox message and returns to the Dashboard
    Then the header Messages unread count decreases by one

  @WEB @PROVIDER_DASHBOARD_NAVIGATION @PROVIDER_HAPPY_PATH @PP_DSH_02_07 @PP-DSH-02.07
  Scenario: PP-DSH-02.07 - Header Profile opens the Profile menu
    When the provider opens the Dashboard
    And the provider opens the header Profile menu
    Then the provider Profile menu shows "&DSH02_07_PROFILE_MENU_ITEMS&" for "&EMAIL FOR DOCTOR&"
