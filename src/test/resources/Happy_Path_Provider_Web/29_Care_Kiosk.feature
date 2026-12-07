
Feature: Care Kiosk setup


  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_MESSAGE @PROVIDER_SINGLE_SCREEN
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @PP_SSR_06_01
  Scenario: PP-SSR-06.01 - Enable Care Kiosk
    Given As a Provider I am on HomePage and navigate to the Care Kiosk setup page
    And I verify the Care Kiosk Facility ID is mapped with the health centre "&HEALTH_CENTRE&"
    When I enable the Care Kiosk toggle and click the Save button
    And As a user Launch the "&URL&"
    And I enter "&PATIENT_USER_LOGIN&" and "&PASSWORD FOR DOCTOR&"
    And I click login button
    Then I should see user successfully logs in to the MMH portal
    Then I should see the Care Kiosk menu displayed with the QR code generated in the Patient portal

  @PP_SSR_06_02
  Scenario: PP-SSR-06.02 - Disable Care Kiosk
    Given As a Provider I am on HomePage and navigate to the Care Kiosk setup page
    And I verify the Care Kiosk Facility ID is mapped with the health centre "&HEALTH_CENTRE&"
    When I disable the Care Kiosk toggle and click the Save button
    And As a user Launch the "&URL&"
    And I enter "&PATIENT_USER_LOGIN&" and "&PASSWORD FOR DOCTOR&"
    And I click login button
    Then I should see user successfully logs in to the MMH portal
    Then I should see the Care Kiosk menu not displayed in the Patient portal
