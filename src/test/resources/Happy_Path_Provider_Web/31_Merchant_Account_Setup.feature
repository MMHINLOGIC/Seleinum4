@WEB @MERCHANT_ACCOUNT_SETUP
Feature: Merchant Account Setup

  Background: Provider admin login
    Given As a user I am on MMH login Page
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

  # Source rows 237-238. Steps: 1. Setup Online Payments -> Merchant Account Setup -> T&Cs -> Next
  # 2. Edit -> select health centre/location -> trading name, customer ID, PxPay user ID and key,
  # Windcave details -> Save. 3. Activate -> Submit Request. 4. Patient: check booking and RRP
  # payment options.
  # Expected (row 237): 'PxPay and PxPost account validated'; activation success; online pay
  # offered at X. Expected (row 238): activation success at Y (terse subset of row 237 - the
  # same step-4 booking/RRP check applies, see docs/migration/batches/pay01/REPORT.md).
  @PP_PAY_01_01 @PP_PAY_01_02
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

  # Source rows 239-240. Steps: 1. Setup Online Payments -> Merchant Account Setup -> T&Cs -> Next
  # 2. Edit -> select health centre/location -> trading name, customer ID, PxPay user ID and key,
  # Windcave details -> Save. 3. Inactivate -> Submit Request. 4. Patient: check booking and RRP
  # payment options.
  # Expected (row 239): Online payment options hidden at X. Expected (row 240): hidden at Y.
  @PP_PAY_01_03 @PP_PAY_01_04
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
