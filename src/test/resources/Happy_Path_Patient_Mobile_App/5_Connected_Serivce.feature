Feature: Mobile_Connected_Services_Scenarios

  @MOBILE @Mobile_Connected_Service @HAPPY_PATH_MOBILE @HP_CS_01_01 @HP_CS_01_01_HEALTHIFY
  Scenario: HP-CS-01.01 - Open the selected provider website
    Given the patient is on the authenticated MMH Home screen
    When I open Connected Services from the MMH Home screen
    Then I should be able to visit the website "&HP_CS_HEALTHIFY_URL&" from Connected Services card "&HP_CS_HEALTHIFY_PROVIDER&"

  @MOBILE @Mobile_Connected_Service @HAPPY_PATH_MOBILE @HP_CS_01_01 @HP_CS_01_01_REMAINING
  Scenario: HP-CS-01.01 - Visit the respective website for the remaining Connected Services providers
    Given the patient is on the authenticated MMH Home screen
    When I open Connected Services from the MMH Home screen
    Then I should be able to visit the respective Connected Services websites
      | Provider key | Website key |
      | &HP_CS_SEEK_MY_HEALTH_PROVIDER& | &HP_CS_SEEK_MY_HEALTH_URL& |
      | &HP_CS_FERTILITY_ASSOCIATES_PROVIDER& | &HP_CS_FERTILITY_ASSOCIATES_URL& |
      | &HP_CS_HEALTHVISION_PROVIDER& | &HP_CS_HEALTHVISION_URL& |
      | &HP_CS_BEYOND_RADIOLOGY_PROVIDER& | &HP_CS_BEYOND_RADIOLOGY_URL& |
      | &HP_CS_HEALTH_POINT_PROVIDER& | &HP_CS_HEALTH_POINT_URL& |
      | &HP_CS_MY_ACC_PROVIDER& | &HP_CS_MY_ACC_URL& |
      | &HP_CS_MY_HEALTH_ACCOUNT_PROVIDER& | &HP_CS_MY_HEALTH_ACCOUNT_URL& |
      | &HP_CS_WOMENS_REFUGE_PROVIDER& | &HP_CS_WOMENS_REFUGE_URL& |
      | &HP_CS_ST_JOHN_MEDICAL_ALARM_PROVIDER& | &HP_CS_ST_JOHN_MEDICAL_ALARM_URL& |
      | &HP_CS_HEALTH_AND_DISABILITY_ADVOCACY_SERVICE_PROVIDER& | &HP_CS_HEALTH_AND_DISABILITY_ADVOCACY_SERVICE_URL& |
      | &HP_CS_NZ_TELEPSYCH_NETWORK_PROVIDER& | &HP_CS_NZ_TELEPSYCH_NETWORK_URL& |
      | &HP_CS_WAITEMATA_ENDOSCOPY_PROVIDER& | &HP_CS_WAITEMATA_ENDOSCOPY_URL& |
      | &HP_CS_PLUNKET_PROVIDER& | &HP_CS_PLUNKET_URL& |
      | &HP_CS_SKIN_INSTITUTE_PROVIDER& | &HP_CS_SKIN_INSTITUTE_URL& |
      | &HP_CS_TOTAL_CARE_HEALTH_SERVICES_PROVIDER& | &HP_CS_TOTAL_CARE_HEALTH_SERVICES_URL& |
      | &HP_CS_ACCESS_COMMUNITY_HEALTH_PROVIDER& | &HP_CS_ACCESS_COMMUNITY_HEALTH_URL& |
      | &HP_CS_ALLEVIA_RADIOLOGY_PROVIDER& | &HP_CS_ALLEVIA_RADIOLOGY_URL& |
      | &HP_CS_BAY_AUDIOLOGY_PROVIDER& | &HP_CS_BAY_AUDIOLOGY_URL& |
      | &HP_CS_CARE_HQ_PROVIDER& | &HP_CS_CARE_HQ_URL& |
      | &HP_CS_DILWORTH_HEARING_PROVIDER& | &HP_CS_DILWORTH_HEARING_URL& |

  @MOBILE @Mobile_Connected_Service @HP_CS_02 @HP_CS_02_01 @HP_CS_REFERRAL_EMAIL
  Scenario: HP-CS-02.01 - Send the selected provider a Get in touch referral
    Given the patient is on the authenticated MMH Home screen
    When I open Connected Services from the MMH Home screen
    And I open Get in touch for Connected Services provider "&HP_CS_ACCESS_COMMUNITY_HEALTH_PROVIDER&"
    Then the referral form should have the patient name, phone and email "&EMAIL&" prefilled
    When I enter referral comments "&HP_CS_REFERRAL_COMMENTS&" and accept data sharing
    And I submit the Connected Services referral for test recipient "&HP_CS_ACCESS_COMMUNITY_HEALTH_TEST_RECIPIENT&"
    Then I should see referral confirmation "&HP_CS_REFERRAL_SUCCESS&" and receive a new PDF email in the test inbox

  @MOBILE @Mobile_Connected_Service @HP_CS_02 @HP_CS_02_02 @HP_CS_REFERRAL_EMAIL
  Scenario: HP-CS-02.02 - Send the selected provider a Get in touch referral
    Given the patient is on the authenticated MMH Home screen
    When I open Connected Services from the MMH Home screen
    And I open Get in touch for Connected Services provider "&HP_CS_TOTAL_CARE_HEALTH_SERVICES_PROVIDER&"
    Then the referral form should have the patient name, phone and email "&EMAIL&" prefilled
    When I enter referral comments "&HP_CS_REFERRAL_COMMENTS&" and accept data sharing
    And I submit the Connected Services referral for test recipient "&HP_CS_TOTAL_CARE_HEALTH_SERVICES_TEST_RECIPIENT&"
    Then I should see referral confirmation "&HP_CS_REFERRAL_SUCCESS&" and receive a new PDF email in the test inbox

  @MOBILE @Mobile_Connected_Service @HAPPY_PATH_MOBILE @HP_CS_02 @HP_CS_02_03
  Scenario: HP-CS-02.03 - Open the selected provider contact page
    Given the patient is on the authenticated MMH Home screen
    When I open Connected Services from the MMH Home screen
    And I open Get in touch for Connected Services provider "&HP_CS_SKIN_INSTITUTE_PROVIDER&"
    Then the Connected Services contact site "&HP_CS_SKIN_INSTITUTE_CONTACT_URL&" should open

  @MOBILE @Mobile_Connected_Service @HP_CS_03 @HP_CS_03_01
  Scenario: HP-CS-03.01 - Verify the dashboard and launch the linked health site through SSO
    Given the patient is on the authenticated MMH Home screen
    Then dashboard tile "&HP_CS_SEEK_MY_HEALTH_PROVIDER&" has no new badge and the layout matches "&HP_CS_DASHBOARD_TILES&"
    When I open the mobile dashboard tile "&HP_CS_SEEK_MY_HEALTH_PROVIDER&"
    Then the Seek My Health site "&HP_CS_SEEK_SSO_URL&" opens in the browser without another login

  @MOBILE @Mobile_Connected_Service @HP_CS_03 @HP_CS_03_02
  Scenario: HP-CS-03.02 - Search, bookmark, print and reopen an article
    Given the patient is on the authenticated MMH Home screen
    When I open the mobile dashboard tile "&HP_CS_SEEK_MY_HEALTH_PROVIDER&"
    Then the Seek My Health site "&HP_CS_SEEK_SSO_URL&" opens in the browser without another login
    When I search Seek My Health "&HP_CS_SEEK_SSO_URL&" using "&HP_CS_SEEK_SEARCH_TERM&" and open article "&HP_CS_SEEK_ARTICLE_TITLE&"
    And I bookmark article "&HP_CS_SEEK_ARTICLE_TITLE&" on Seek My Health "&HP_CS_SEEK_SSO_URL&" and open its print preview
    Then I can reopen the same Seek My Health article "&HP_CS_SEEK_ARTICLE_TITLE&" from My Bookmarks on "&HP_CS_SEEK_SSO_URL&"

  @MOBILE @Mobile_Connected_Service @HP_CS_03 @HP_CS_03_03 @HP_CS_PRE_SHARED_EMAIL
  Scenario: HP-CS-03.03 - Open a provider-shared article from the patient test inbox
    Given the patient is on the authenticated MMH Home screen
    When I open the mobile dashboard tile "&HP_CS_SEEK_MY_HEALTH_PROVIDER&"
    Then the Seek My Health site "&HP_CS_SEEK_SSO_URL&" opens in the browser without another login
    And the article "&HP_CS_SEEK_ARTICLE_TITLE&" pre-shared by provider "&HP_CS_SEEK_SHARED_SENDER&" in email "&HP_CS_SEEK_SHARED_SUBJECT&" opens from the test inbox for "&EMAIL&" on "&HP_CS_SEEK_SSO_URL&"

  @MOBILE @Mobile_Connected_Service @HP_CS_03 @HP_CS_03_04
  Scenario: HP-CS-03.04 - Return to MMH through the linked site's navigation
    Given the patient is on the authenticated MMH Home screen
    When I open the mobile dashboard tile "&HP_CS_SEEK_MY_HEALTH_PROVIDER&"
    Then the Seek My Health site "&HP_CS_SEEK_SSO_URL&" opens in the browser without another login
    And I follow the Seek My Health link "&HP_CS_SEEK_RETURN_LINK&" on "&HP_CS_SEEK_SSO_URL&" and land on "https://v2portalhotfix.mmh-demo.com"

  @MOBILE @Mobile_Connected_Service @HP_CS_04 @HP_CS_04_01 @HP_CS_MEDICALERT_TEST_PROFILE
  Scenario: HP-CS-04.01 - Submit an enrolment in the approved MedicAlert test environment
    Given the patient is on the authenticated MMH Home screen
    When I open the mobile dashboard tile "&HP_CS_MEDICALERT_TILE&"
    And I open the MedicAlert join site "&HP_CS_MEDICALERT_TEST_URL&"
    Then I can submit a MedicAlert test enrolment from "&HP_CS_MEDICALERT_PUBLIC_URL&" on "&HP_CS_MEDICALERT_TEST_URL&" using "&HP_CS_MEDICALERT_ENROL_FORM&"

  @MOBILE @Mobile_Connected_Service @HP_CS_04 @HP_CS_04_02 @HP_CS_MEDICALERT_TEST_PROFILE
  Scenario: HP-CS-04.02 - Activate the approved test profile and verify emergency details and PDF preview
    Given the patient is on the authenticated MMH Home screen
    When I open the mobile dashboard tile "&HP_CS_MEDICALERT_TILE&"
    And I open the MedicAlert email and activation code form
    Then I can activate the MedicAlert test profile, verify its emergency sections and open PDF preview on "&HP_CS_MEDICALERT_TEST_URL&" using "&HP_CS_MEDICALERT_ACTIVATION_FORM&"
