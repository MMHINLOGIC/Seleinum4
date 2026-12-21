
Feature: Care Kiosk setup


  @WEB @CARE_KIOSK_SETUP @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @CARE_KIOSK_SETUP @PP-SSR-06.01
  Scenario: PP-SSR-06.01 - Enable Care Kiosk
    Given As a Provider I am on HomePage and navigate to the Care Kiosk setup page
    And I verify the Care Kiosk Facility ID is mapped with the health centre "&HEALTH_CENTRE&"
    When I enable the Care Kiosk toggle and click the Save button
    And the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "&URL&"
    And I enter "&PATIENT_USER_LOGIN&" and "&PASSWORD FOR DOCTOR&"
    And I click login button
    Then I should see user successfully logs in to the MMH portal
    Then I should see the Care Kiosk menu displayed with the QR code generated in the Patient portal

  @WEB @PROVIDER_HAPPY_PATH @CARE_KIOSK_SETUP @PP-SSR-06.02
  Scenario: PP-SSR-06.02 - Disable Care Kiosk
    Given As a Provider I am on HomePage and navigate to the Care Kiosk setup page
    And I verify the Care Kiosk Facility ID is mapped with the health centre "&HEALTH_CENTRE&"
    When I disable the Care Kiosk toggle and click the Save button
    And the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "&URL&"
    And I enter "&PATIENT_USER_LOGIN&" and "&PASSWORD FOR DOCTOR&"
    And I click login button
    Then I should see user successfully logs in to the MMH portal
    Then I should see the Care Kiosk menu not displayed in the Patient portal
