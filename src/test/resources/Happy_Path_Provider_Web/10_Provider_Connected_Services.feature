
Feature: Connected Services and Seek My Health


  @WEB @PROVIDER_CONNECTED_SERVICE @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click Provider SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_CONNECTED_SERVICE @PP-CON-01.01
  Scenario: PP-CON-01.01 - Seek My Health Go to website from Connected Services
    Given As a Provider I am on HomePage and navigate to the Connected Services page
    When I click Go to website for the Seek My Health connected service
    Then the connected service website "&PP_CON_SMH_URL&" opens

  @WEB @PROVIDER_HAPPY_PATH @PROVIDER_CONNECTED_SERVICE @PP-CON-01.02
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



