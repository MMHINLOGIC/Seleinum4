@WEB @CONNECTED_SERVICES
Feature: Connected Services and Seek My Health
  # Source: MMH_Provider_Portal_Happy_Path_Checklist_V9_3_2_FINAL.xlsx, sheet
  # "Happy Path Checklist", rows 454-455 (PP-CON-01.01, PP-CON-01.02) and rows
  # 459-463 (PP-CON-02.01 to PP-CON-02.05). Parent scenarios PP-CON-01 "Open
  # connected services" and PP-CON-02 "Seek My Health for providers", stage
  # "20. Connected Services & Seek My Health". Batch assignments:
  # docs/migration/batches/con01/assignment.json and
  # docs/migration/batches/con02/assignment.json (steps, preconditions and
  # expected results transcribed from the source rows; nothing invented).
  # Preconditions: provider signed in (Background login).
  # PP-CON-01.02: the source row enumerates 20 "Visit Website" connected
  # service providers. The behavior is identical for every row (Visit
  # Website -> navigates to the respective clicked website), so the case is a
  # Scenario Outline with one Examples row per provider, each row tracing to
  # one source list item. NOTE: the batch brief said "a list of 10 providers",
  # but the authoritative source row lists 20 (the brief named exactly the
  # first 10); all 20 source items are covered.
  # PP-CON-02.01-.05: Seek My Health opens in a new window without a second
  # login (asserted by the destination URL and the absence of a login form on
  # the landed page). The PP-CON-02.05 share cases navigate only to the public
  # share destinations of Facebook, Whatsapp and LinkedIn, per the source
  # expected result; they do not interact with those external sites. Copy
  # Link is asserted through the copied-link indicator and by opening the
  # copied article link in another window.
  # LOCATOR BOUNDARY: no live DOM session was available during authoring; all
  # locators are convention-based pending live certification (see
  # docs/migration/batches/con01/REPORT.md and con02/REPORT.md).

  Background: Provider login
    Given As a user I am on MMH login Page
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

  @PP_CON_01_01
  Scenario: PP-CON-01.01 - Seek My Health Go to website from Connected Services
    Given As a Provider I am on HomePage and navigate to the Connected Services page
    When I click Go to website for the Seek My Health connected service
    Then the connected service website "&PP_CON_SMH_URL&" opens

  @PP_CON_01_02
  Scenario Outline: PP-CON-01.02 - Visit Website for all Connected Services providers
    Given As a Provider I am on HomePage and navigate to the Connected Services page
    When I click Visit Website for the connected service "<Provider>"
    Then the connected service website "<Expected_URL>" opens

    # One row per "Visit Website" provider enumerated by the source row
    # (items 1-20 of the PP-CON-01.02 step list).
    Examples:
      | Provider | Expected_URL |
      | Healthify | &PP_CON_01_02_HEALTHIFY_URL& |
      | Healthpoint | &PP_CON_01_02_HEALTHPOINT_URL& |
      | My ACC | &PP_CON_01_02_MY_ACC_URL& |
      | My Health Account | &PP_CON_01_02_MY_HEALTH_ACCOUNT_URL& |
      | Women's Refuge | &PP_CON_01_02_WOMENS_REFUGE_URL& |
      | Waitemata Endoscopy | &PP_CON_01_02_WAITEMATA_ENDOSCOPY_URL& |
      | Plunket | &PP_CON_01_02_PLUNKET_URL& |
      | Skin Institute | &PP_CON_01_02_SKIN_INSTITUTE_URL& |
      | Access Community Health | &PP_CON_01_02_ACCESS_COMMUNITY_HEALTH_URL& |
      | Total Care Health Services | &PP_CON_01_02_TOTAL_CARE_URL& |
      | Bay Audiology | &PP_CON_01_02_BAY_AUDILOGY_URL& |
      | CareHQ | &PP_CON_01_02_CAREHQ_URL& |
      | Dilworth Hearing | &PP_CON_01_02_DILWORTH_HEARING_URL& |
      | Health & Disability Advocacy Service | &PP_CON_01_02_HEALTH_DISABILITY_ADVOCACY_URL& |
      | NZ Telepsych Network | &PP_CON_01_02_NZ_TELEPSYCH_URL& |
      | Fertility Associates | &PP_CON_01_02_FERTILITY_ASSOCIATES_URL& |
      | Healthvision | &PP_CON_01_02_HEALTHVISION_URL& |
      | Beyond Radiology | &PP_CON_01_02_BEYOND_RADIOLOGY_URL& |
      | St John Medical Alarm | &PP_CON_01_02_ST_JOHN_MEDICAL_ALARM_URL& |
      | Allevia Radiology | &PP_CON_01_02_ALLEVIA_RADIOLOGY_URL& |

  @PP_CON_02_01
  Scenario: PP-CON-02.01 - Seek My Health SSO from MMH
    Given As a Provider I am on HomePage and navigate to Seek My Health from the left menu
    Then the Seek My Health page "&PP_CON_SMH_URL&" opens in a new window without a second login

  @PP_CON_02_02
  Scenario: PP-CON-02.02 - SSO back to MMH
    Given As a Provider I am on HomePage and navigate to Seek My Health from the left menu and the page "&PP_CON_SMH_URL&" opens in a new window without a second login
    When I click the profile picture on the Seek My Health page
    Then I am returned to the MMH provider dashboard without a second login

  @PP_CON_02_03
  Scenario: PP-CON-02.03 - Browse, search and read articles
    Given As a Provider I am on HomePage and navigate to Seek My Health from the left menu and the page "&PP_CON_SMH_URL&" opens in a new window without a second login
    When I browse the Seek My Health sections "&PP_CON_02_03_SECTIONS&"
    And I search for the article "&PP_CON_SMH_ARTICLE_SEARCH_TERM&" and open it
    Then the matching article "&PP_CON_SMH_ARTICLE_SEARCH_TERM&" is displayed with related articles

  @PP_CON_02_04
  Scenario: PP-CON-02.04 - Bookmark and print
    Given As a Provider I am on HomePage and navigate to Seek My Health from the left menu and the page "&PP_CON_SMH_URL&" opens in a new window without a second login
    When I search for the article "&PP_CON_SMH_ARTICLE_SEARCH_TERM&" and open it
    And I click the bookmark icon on the article
    And I open My Bookmarks
    Then the bookmarked article "&PP_CON_SMH_ARTICLE_SEARCH_TERM&" is displayed in My Bookmarks
    When I print the bookmarked article
    Then the article print completes and the bookmarked article is still displayed

  @PP_CON_02_05
  Scenario: PP-CON-02.05 - Share article with patient
    Given As a Provider I am on HomePage and navigate to Seek My Health from the left menu and the page "&PP_CON_SMH_URL&" opens in a new window without a second login
    When I search for the article "&PP_CON_SMH_ARTICLE_SEARCH_TERM&" and open it
    And I click Share on the article
    And I click the Facebook share option
    Then the browser navigates to "&PP_CON_02_05_FACEBOOK_URL&" to share the article
    And I return to the article from the share site
    And I click the Whatsapp share option
    Then the browser navigates to "&PP_CON_02_05_WHATSAPP_URL&" to share the article
    And I return to the article from the share site
    And I click the LinkedIn share option
    Then the browser navigates to "&PP_CON_02_05_LINKEDIN_URL&" to share the article
    And I return to the article from the share site
    When I click the Copy Link share option
    Then the article link is copied successfully
    And the copied article link opens the respective article page in another window
