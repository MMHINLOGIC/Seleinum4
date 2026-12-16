
Feature: Provider profile and account flows


  @WEB @PROVIDER_PROFILE_FLOWS @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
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

#  @WEB @PROVIDER_PROFILE_FLOWS @PROVIDER_HAPPY_PATH  @PP-PRF-02.01
#  Scenario: PP-PRF-02.01 - Remove health centre
#    Given As a Provider I open "Update Profile" under My Account
#    When I open the "My Health Centres" tab of the provider profile
#    Then the provider must be connected to the health centre "&PRF02_01_REMOVE_HEALTH_CENTRE&" and at least one other
#    When I remove the connected health centre "&PRF02_01_REMOVE_HEALTH_CENTRE&"
#    Then the health centre "&PRF02_01_REMOVE_HEALTH_CENTRE&" must no longer be listed as connected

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

#  @WEB @PROVIDER_PROFILE_FLOWS @PROVIDER_HAPPY_PATH  @PP-PRF-03.04
#  Scenario: PP-PRF-03.04 - Calendar views and settings
#    Given As a Provider I open "Calendar" from the Navigation Search
#    Then the provider calendar must switch between the views "&PRF03_04_CALENDAR_VIEWS&"
#    Given As a Provider I open "Calendar Settings" from the Navigation Search
#    When I set the calendar setting "&PRF03_04_SETTING_LABEL&" to "&PRF03_04_SETTING_VALUE&" and save the calendar settings
#
#  @WEB @PROVIDER_PROFILE_FLOWS @PROVIDER_HAPPY_PATH  @PP-PRF-03.05
#  Scenario: PP-PRF-03.05 - Calendar categories and events
#    Given As a Provider I open "Calendar" from the Navigation Search
#    When I add the calendar category "&PRF03_05_CATEGORY&"
#    And I add the calendar event "&PRF03_05_EVENT&"
#    And I edit the calendar event "&PRF03_05_EVENT&" to "&PRF03_05_EVENT_EDITED&"
#    Then I delete the calendar event "&PRF03_05_EVENT_EDITED&" and it must no longer be displayed

  # Runs last in this file: it signs in as a dedicated provider whose email may be changed (never the shared
  # &EMAIL FOR DOCTOR& account), changes the email, signs in with the new email, then restores the original email.
#  @WEB @PROVIDER_PROFILE_FLOWS @PROVIDER_HAPPY_PATH  @PP-PRF-01.02
#  Scenario: PP-PRF-01.02 - Change Email Address
#    Given As a user I am on MMH login Page
#    And the provider enters "&PRF01_02_PROVIDER_EMAIL&" and "&PRF01_02_PROVIDER_PASSWORD&" on the provider login page
#    And the provider signs in with two-step verification and chooses "ASK FOR A CODE EVERY TIME"
#    When the provider opens Change Email and changes the email to "&PRF01_02_NEW_EMAIL&" using the password "&PRF01_02_PROVIDER_PASSWORD&"
#    And the provider signs out of the provider portal
#    Then signing in again as the provider with "&PRF01_02_NEW_EMAIL&" and "&PRF01_02_PROVIDER_PASSWORD&" asks for the "Email" verification code
#    # Cleanup: restore the original email so every run starts from the same account.
#    When the provider opens Change Email and changes the email to "&PRF01_02_PROVIDER_EMAIL&" using the password "&PRF01_02_PROVIDER_PASSWORD&"
