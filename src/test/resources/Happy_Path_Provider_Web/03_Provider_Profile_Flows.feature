
Feature: Provider profile and account flows


  @WEB @PROVIDER_PROFILE_FLOWS @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click Provider SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_PROFILE_FLOWS @PROVIDER_HAPPY_PATH @PP_PRF_01_03 @PP-PRF-01.03
  Scenario: PP-PRF-01.03 - Change Address
    Given As a Provider I open "Change Address" under My Account
    When I switch the address to manual entry when the suggested address list is shown
    And I change the profile field "Street number/ name" to the next value from "&PRF01_03_STREET_VALUES&"
    And I save the profile form and should see the success message "&PRF_SUCCESS_MESSAGE&"
    Then the changed profile fields must keep their new values when I reopen "Change Address"

  @WEB @PROVIDER_PROFILE_FLOWS @PROVIDER_HAPPY_PATH @PP_PRF_01_04 @PP-PRF-01.04
  Scenario: PP-PRF-01.04 - Change Phone Number
    # Only the Work Phone is changed: the Mobile Phone is the two-step verification number.
    Given As a Provider I open "Change Phone Number" under My Account
    When I change the profile field "Work Phone" to the next value from "&PRF01_04_WORK_PHONE_VALUES&"
    And I save the profile form and should see the success message "&PRF_SUCCESS_MESSAGE&"
    Then the changed profile fields must keep their new values when I reopen "Change Phone Number"

  @WEB @PROVIDER_PROFILE_FLOWS @PROVIDER_HAPPY_PATH @PP_PRF_01_05 @PP-PRF-01.05
  Scenario: PP-PRF-01.05 - Update Profile
    # Personal: Middle Name; contact: Home Phone. Name, sex and gender fields are read-only
    # and the Preferred Name is not edited because the login verification uses it.
    Given As a Provider I open "Update Profile" under My Account
    When I change the profile field "Middle Name" to the next value from "&PRF01_05_MIDDLE_NAME_VALUES&"
    And I change the profile field "Home Phone" to the next value from "&PRF01_05_HOME_PHONE_VALUES&"
    And I save the profile form and should see the success message "&PRF_SUCCESS_MESSAGE&"
    Then the changed profile fields must keep their new values when I reopen "Update Profile"

  @WEB @PROVIDER_PROFILE_FLOWS @PROVIDER_HAPPY_PATH @PP_PRF_03_01 @PP-PRF-03.01
  Scenario: PP-PRF-03.01 - My Subscriptions
    Given As a Provider I open "Update Profile" under My Account
    When I open the "My Subscriptions" tab of the provider profile
    Then the My Subscriptions list or the empty message "&PRF03_01_EMPTY_MESSAGE&" must be displayed

  @WEB @PROVIDER_PROFILE_FLOWS @PROVIDER_HAPPY_PATH @PP_PRF_03_02 @PP-PRF-03.02
  Scenario: PP-PRF-03.02 - Log-In History - who accessed my records
    Given As a Provider I open "Update Profile" under My Account
    When I open the "Log-in History" tab of the provider profile
    And I select the Log-In History option "Who accessed my records"
    Then the Log-In History grid must show the columns "&PRF03_02_ACCESS_COLUMNS&"

  @WEB @PROVIDER_PROFILE_FLOWS @PROVIDER_HAPPY_PATH @PP_PRF_03_03 @PP-PRF-03.03
  Scenario: PP-PRF-03.03 - Log-In History - last 10 logins
    Given As a Provider I open "Update Profile" under My Account
    When I open the "Log-in History" tab of the provider profile
    And I select the Log-In History option "My last 10 logins"
    Then the Log-In History grid must show the columns "&PRF03_03_LOGIN_COLUMNS&"
    And the Log-In History grid must list between 1 and 10 logins
