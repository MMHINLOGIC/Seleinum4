
Feature: Self Registration


  @WEB @SELF_REGISTRACTION @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @SELF_REGISTRACTION @PP-SSR-01.01
  Scenario: PP-SSR-01.01 - Copy Registration Link
    Given As a Provider I am on HomePage and navigate to the Self Registration page
    When I select the health centre and location "&PP_SSR_01_SETTINGS&" in Self Registration
    And I copy the Registration Link and open it in the browser
    Then the Express Registration page must be displayed

  @WEB @PROVIDER_HAPPY_PATH @SELF_REGISTRACTION @PP-SSR-01.02
  Scenario: PP-SSR-01.02 - Copy Appointment Link
    Given As a Provider I am on HomePage and navigate to the Self Registration page
    When I select the health centre and location "&PP_SSR_01_SETTINGS&" in Self Registration
    And I copy the Appointment Link and open it in the browser
    Then the Easy Booking page of the location must be displayed

  @WEB @PROVIDER_HAPPY_PATH @SELF_REGISTRACTION @PP-SSR-01.03
  Scenario: PP-SSR-01.03 - Download QR Code & Unique Invite Code
    Given As a Provider I am on HomePage and navigate to the Self Registration page
    When I select the health centre and location "&PP_SSR_01_SETTINGS&" in Self Registration
    And I click the Download QR Code button
    Then the QR Code download must succeed and the download count must increase
    And the Unique Invite Code must be displayed

  @WEB @PROVIDER_HAPPY_PATH @SELF_REGISTRACTION @PP-SSR-01.04
  Scenario: PP-SSR-01.04 - Enable self registration
    Given As a Provider I am on HomePage and navigate to the Self Registration page
    When I select the health centre and location "&PP_SSR_01_SETTINGS&" in Self Registration
    And I click Edit and enable Self Registration Yes and click Save
    Then the Self Registration setting must be saved as Yes
    # Patient-side check is Manual (21-Dec-2026, user decision): the 9.3.7 Sign Up asks for email, legal name, date of
    # birth, mobile and password before the health centre step, so the location search is verified manually.
    # And As a user I am on Patient Portal login Page
    # When I open the patient Sign Up and search for the location "&PP_SSR_01_SIGNUP_LOCATION&"
    # Then the location must be offered at the patient sign-up

  @WEB @PROVIDER_HAPPY_PATH @SELF_REGISTRACTION @PP-SSR-01.05
  Scenario: PP-SSR-01.05 - Disable self registration
    Given As a Provider I am on HomePage and navigate to the Self Registration page
    When I select the health centre and location "&PP_SSR_01_SETTINGS&" in Self Registration
    And I click Edit and disable Self Registration with No and click Save
    Then the Self Registration setting must be saved as No
    # Patient-side check is Manual (21-Dec-2026, user decision): see PP-SSR-01.04.
    # And As a user I am on Patient Portal login Page
    # When I open the patient Sign Up and search for the location "&PP_SSR_01_SIGNUP_LOCATION&"
    # Then the location must not be offered at the patient sign-up
