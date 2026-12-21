@WEB @PAYMENT_REPORT
Feature: Payment Report

  @WEB @PAYMENT_REPORT @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |


  @WEB @PAYMENT_REPORT @PROVIDER_HAPPY_PATH @PP-PAY-03.01
  Scenario: PP-PAY-03.01 - Search payments
    Given As a Provider I am on HomePage and navigate to the Payment Report page
    When I search the Payment Report for health centre "&HEALTH_CENTRE&" and location "&LOCATION&" with status "&PAYMENT_REPORT_SEARCH_STATUS&" from date "&PAYMENT_REPORT_FROM_DATE&" and to date "&PAYMENT_REPORT_TO_DATE&" and text "&PAYMENT_REPORT_SEARCH_TEXT&"
    Then I should see the payment details grid displayed with payment results

  @WEB @PAYMENT_REPORT @PROVIDER_HAPPY_PATH @PP-PAY-03.02
  Scenario: PP-PAY-03.02 - Export PDF and Excel
    Given As a Provider I am on HomePage and navigate to the Payment Report page
    When I export the Payment Report to PDF
    And I export the Payment Report to Excel
    Then I should see the payment details grid displayed with payment results
