
Feature: Merchant Account Setup


  @WEB @MERCHANT_ACCOUNT_SETUP @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click Provider SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |


  @WEB @PROVIDER_HAPPY_PATH @MERCHANT_ACCOUNT_SETUP @PP-PAY-01.01 @PP-PAY-01.02
  Scenario Outline: PP-PAY-01 Activate merchant account per location - <Case_ID>
    Given As a Provider I am on HomePage and navigate to Setup Online Payments Merchant Account Setup page
    And I accept the Merchant Account Setup terms and conditions and click Next
    And I click Edit and select the health centre "<Health_Centre>"
    And I enter the merchant account details "<Merchant_Account_Details>" and click Save
    When I click Activate and Submit Request for the merchant account
    Then I should see the merchant account activation success "<Activation_Success>"
    And I verify the appointment booking payment options are displayed for the health centre "<Health_Centre>"
    And I verify the RRP payment options are displayed for the health centre "<Health_Centre>"

    Examples:
      | Case_ID      | Health_Centre         | Merchant_Account_Details         | Activation_Success                    |
      | PP-PAY-01.01 | &LOCATION&            | &PP_PAY_01_MERCHANT_ACCOUNT_X&   | &PP_PAY_01_ACCOUNT_VALIDATED_MSG&     |
      | PP-PAY-01.02 | &PP_PAY_01_LOCATION_Y& | &PP_PAY_01_MERCHANT_ACCOUNT_Y&   | &PP_PAY_01_ACCOUNT_VALIDATED_MSG&     |


  @WEB @PROVIDER_HAPPY_PATH @MERCHANT_ACCOUNT_SETUP @PP-PAY-01.03 @PP-PAY-01.04
  Scenario Outline: PP-PAY-01 Deactivate merchant account per location - <Case_ID>
    Given As a Provider I am on HomePage and navigate to Setup Online Payments Merchant Account Setup page
    And I accept the Merchant Account Setup terms and conditions and click Next
    And I click Edit and select the health centre "<Health_Centre>"
    And I enter the merchant account details "<Merchant_Account_Details>" and click Save
    When I click Inactivate and Submit Request for the merchant account
    And I verify the appointment booking payment options are not displayed for the health centre "<Health_Centre>"
    And I verify the RRP online payment options are not displayed for the health centre "<Health_Centre>"

    Examples:
      | Case_ID      | Health_Centre          | Merchant_Account_Details         |
      | PP-PAY-01.03 | &LOCATION&             | &PP_PAY_01_MERCHANT_ACCOUNT_X&    |
      | PP-PAY-01.04 | &PP_PAY_01_LOCATION_Y& | &PP_PAY_01_MERCHANT_ACCOUNT_Y&   |
