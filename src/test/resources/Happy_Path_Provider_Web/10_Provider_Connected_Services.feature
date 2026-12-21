@WEB @CONNECTED_SERVICES
Feature: Connected Services and Seek My Health

  @WEB @CONNECTED_SERVICES @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @PP_CON_01_01 @PP-CON-01.01
  Scenario: PP-CON-01.01 - Seek My Health Go to website from Connected Services
    Given As a Provider I am on HomePage and navigate to the Connected Services page
    When I click Go to website for the Seek My Health connected service
    Then the connected service website "&PP_CON_SMH_URL&" opens

  @PP_CON_01_02 @PP-CON-01.02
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

   @PP-CON-02.01
  Scenario: PP-CON-02.01 - Seek My Health SSO from MMH
    Given As a Provider I am on HomePage and navigate to Seek My Health from the left menu
    Then the Seek My Health page "&PP_CON_SMH_URL&" opens in a new window without a second login

   @PP-CON-02.02
  Scenario: PP-CON-02.02 - SSO back to MMH
    Given As a Provider I am on HomePage and navigate to Seek My Health from the left menu and the page "&PP_CON_SMH_URL&" opens in a new window without a second login
    When I click the profile picture on the Seek My Health page
    Then I am returned to the MMH provider dashboard without a second login

   @PP-CON-02.03
  Scenario: PP-CON-02.03 - Browse, search and read articles
    Given As a Provider I am on HomePage and navigate to Seek My Health from the left menu and the page "&PP_CON_SMH_URL&" opens in a new window without a second login
    When I browse the Seek My Health sections "&PP_CON_02_03_SECTIONS&"
    And I search for the article "&PP_CON_SMH_ARTICLE_SEARCH_TERM&" and open it
    Then the matching article "&PP_CON_SMH_ARTICLE_SEARCH_TERM&" is displayed with related articles

   @PP-CON-02.04
  Scenario: PP-CON-02.04 - Bookmark and print
    Given As a Provider I am on HomePage and navigate to Seek My Health from the left menu and the page "&PP_CON_SMH_URL&" opens in a new window without a second login
    When I search for the article "&PP_CON_SMH_ARTICLE_SEARCH_TERM&" and open it
    And I click the bookmark icon on the article
    And I open My Bookmarks
    Then the bookmarked article "&PP_CON_SMH_ARTICLE_SEARCH_TERM&" is displayed in My Bookmarks
    When I print the bookmarked article
    Then the article print completes and the bookmarked article is still displayed

   @PP-CON-02.05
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

  # PP-CON-01.03 / 01.04: the PDF that is generated and emailed to the provider (expected result 1-2)
  # is not visible in the web portal; only the success toaster is asserted here (see the SEC report).
  Scenario Outline: PP-CON-01.03 / PP-CON-01.04 - Get in touch request for <Provider>
    Given As a Provider I am on HomePage and navigate to the Connected Services page
    When I click Get in touch for the provider connected service "<Provider>"
    Then the provider Get in touch form shows the First Name, Phone number and Email auto-filled
    And I submit the provider Get in touch request with the comments "<Comments>" after accepting data sharing and see the success toaster

     @PP-CON-01.03
    Examples:
      | Provider                | Comments                                                        |
      | Access Community Health | Automation test - Get in touch request, please ignore this request |

     @PP-CON-01.04
    Examples:
      | Provider                   | Comments                                                        |
      | Total Care Health Services | Automation test - Get in touch request, please ignore this request |

   @PP-CON-01.05
  Scenario: PP-CON-01.05 - Get in touch Skin Institute opens the official contact page
    Given As a Provider I am on HomePage and navigate to the Connected Services page
    When I click Get in touch for the provider connected service "Skin Institute"
    Then the Get in touch official contact page "skininstitute.co.nz" opens for the provider connected service
