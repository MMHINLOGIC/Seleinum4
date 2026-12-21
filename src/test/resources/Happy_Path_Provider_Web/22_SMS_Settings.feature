Feature: SMS Setting


  @WEB @SMS_SETTING @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |


  @WEB @PROVIDER_HAPPY_PATH @SMS_SETTING
  Scenario Template:S1 - Enable -SMS Settings in secure Message

    Given As a Provider I am on HomePage and navigate to SMS Setting page
    And I click Edit button select the Health center "<Location>" and select Module Dropdown
    When I select Enable secure Messaging SMS yes radio button and click save button see Saved Successfully Popup
    Given I click Inbox navigate to Compose screen verify the SMS Tab Displayed
    Then I should see SMS info message displayed

    Examples:
      | Location       |
      | &SMS_LOCATION& |


  @WEB @SMS_SETTING @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |



  @WEB @PROVIDER_HAPPY_PATH @SMS_SETTING
  Scenario Template:S2 - Disable -SMS Settings in secure Message

    Given As a Provider I am on HomePage and navigate to SMS Setting page
    And I click Edit button select the Health center "<Location>" and select Module Dropdown
    When I select Enable secure Messaging SMS No radio button and click save button see Saved Successfully Popup
    Given I click Inbox navigate to Compose screen verify the SMS Tab Displayed
    Then I should see SMS info message displayed

    Examples:
      | Location       |
      | &SMS_LOCATION& |





