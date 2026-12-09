Feature: My Payments

  @WEB @PATIENT_MY_PAYMENTS  @New_Happy_Path
  Scenario Template: User Successfully logs in to the MMH Portal - My Payments Module

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |


  # HP-PAY-01.01 | My Payments | Payment history and receipt | Payment history
  # Precondition (Excel): Paid appointment and paid RRP
  @WEB @PATIENT_MY_PAYMENTS  @New_Happy_Path @HP-PAY-01.01
  Scenario Template: HP-PAY-01.01 - Payment history lists each payment once with its details - My Payments Module

    Given the patient opens My Payments from the Profile menu
    When the patient searches My Payments with "<Payment Filter>"
    Then each payment is listed once with amount, MMH Trans Ref, status and card type

    Examples:
      | Payment Filter       |
      | &PAY_PAYMENT_FILTER& |


  # HP-PAY-01.02 | My Payments | Payment history and receipt | Receipt
  # Precondition (Excel): Paid appointment and paid RRP
  @WEB @PATIENT_MY_PAYMENTS  @New_Happy_Path @HP-PAY-01.02
  Scenario Template: HP-PAY-01.02 - Receipt of a paid payment matches the amount and reference - My Payments Module

    Given the patient opens My Payments from the Profile menu
    When the patient searches My Payments with "<Payment Filter>"
    And the patient downloads the receipt of a payment in "<Payment Filter>"
    Then the receipt matches the payment amount and reference

    Examples:
      | Payment Filter       |
      | &PAY_PAYMENT_FILTER& |
