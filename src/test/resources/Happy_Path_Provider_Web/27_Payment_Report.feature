@WEB @PAYMENT_REPORT
Feature: Payment Report

  @WEB @PAYMENT_REPORT @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click Provider SignIn button
    Then I should see user successfully logs in to the MMH portal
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
