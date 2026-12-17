Feature: Repeat Request Prescription

  @WEB @Mobile @RRP  @New_Happy_Path
  Scenario Template: Changing machines timezone

    Given I change Windows "<TimeZone>"

    Examples:
      | TimeZone                  |
      | New Zealand Standard Time |

  @WEB @Mobile @RRP  @New_Happy_Path @RERUN
  Scenario Template: User Successfully logs in to the MMH Portal - Repeat Request Prescription Module

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |

  @WEB @Mobile @RRP  @New_Happy_Path @HP-PRV-01.02 @HP-RRP-01.01
  Scenario Outline: S2- Patient to collect the Prescription - Repeat Request Prescription Module

    Given As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    When I select the Medication details"<Medication Details>"
    Then I should see the successful message and I navigate to view history of the Prescription
    And I see the status for Patient to collect the Prescription"<Verification Medication Details>"
    And I should see the more info details of the prescription in view history"<More info details>"

    Examples:
      | Medication Details                            | Verification Medication Details                         | More info details                                                 |
      | &DATA FOR PATIENT TO COLLECT TO PRESCRIPTION& | &VERIFICATION DATA FOR PATIENT TO COLLECT PRESCRIPTION& | &MORE INFO VERIFICATION DATA FOR PATIENT TO COLLECT PRESCRIPTION& |


  @WEB @Mobile @RRP  @New_Happy_Path @HP-PRV-01.02 @HP-RRP-01.02
  Scenario Outline: S3- Patient Collect the medication by Sent Script by Post - Repeat Request Prescription Module

    Given As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    When I select the Medication details"<Medication Details>"
    Then I should see the successful message and I navigate to view history of the Prescription
    And I should see the Prescription status Sent Script by Post"<Verification Medication Details>"
    And I should see the more info details of the prescription in view history"<More info details>"
    Examples:
      | Medication Details             | Verification Medication Details             | More info details                                     |
      | &DATA FOR SENT SCRIPT BY POST& | &VERIFICATION DATA FOR SENT SCRIPT BY POST& | &MORE INFO VERIFICATION DATA FOR SENT SCRIPT BY POST& |

  @WEB @Mobile @RRP  @New_Happy_Path @HP-RRP-01.03 @HP-RRP-06.02
  Scenario Outline: S4- Patient Collect the medication by Sent Script by Pharmacy - Repeat Request Prescription Module

    Given As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    When I select the Medication details for Sent Script by Pharmacy "<Medication Details>"
    Then I should see the successful message and I navigate to view history of the Prescription
    And I should see the Prescription status for Sent Script by Pharmacy"<Verification Medication Details>"
    And I should see the more info details of the prescription in view history"<More info details>"
    Examples:
      | Medication Details                                 | Verification Medication Details                 | More info details                                            |
      | &DATA FOR PRESCRIPTION BY SENT SCRIPT TO PHARMACY& | &VERIFICATION DATA FOR SENT SCRIPT TO PHARMACY& | &MORE INFO DATA FOR PRESCRIPTION BY SENT SCRIPT TO PHARMACY& |

  @WEB @Mobile @RRP  @New_Happy_Path @HP-RRP-01.04
  Scenario Outline: S5- Patient Collect the medication by Delivery Meds by Pharmacy - Repeat Request Prescription Module

    Given As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    When I select the Medication details for Delivery Meds by Pharmacy "<Medication Details>"
    Then I should see the successful message and I navigate to view history of the Prescription
    And I should see the Prescription status for Delivery Meds by Pharmacy"<Verification Medication Details>"
    And I should see the more info details of the prescription in view history"<More info details>"
    Examples:
      | Medication Details                   | Verification Medication Details                   | More info details                              |
      | &DATA FOR DELIVERY MEDS BY PHARMACY& | &VERIFICATION DATA FOR DELIVERY MEDS BY PHARMACY& | &MORE INFO DATA FOR DELIVERY MEDS BY PHARMACY& |

  @WEB @Mobile @RRP  @New_Happy_Path
  Scenario Template: User Successfully logs in to the MMH Portal - Repeat Request Prescription Module

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |


  @WEB @Mobile @RRP  @New_Happy_Path @HP-RRP-02.01
  Scenario Outline: S6- Request Repeat Prescription - Pay Online (Card)- Repeat Request Prescription Module

    Given As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    And I select the Medication details for Delivery Meds by Pharmacy and Pay Online with Card "<Medication Details>"
    And I see the successful message and I navigate to Payment Page
    When I enter the Card details on the Payment Page "<Payment Details>"
    Then I should see the Prescription status for Request by card "<Prescription Verification Details>"

    Examples:
      | Medication Details                   | Payment Details       | Prescription Verification Details            |
      | &DATA MEDS PAY BY USING ONLINE CARD& | &CREDIT CARD DETAILS& | &VERIFICATION MEDS PAY BY USING ONLINE CARD& |

  @WEB @Mobile @RRP  @New_Happy_Path @HP-RRP-02.02 @HP-RRP-03.01 @RERUN
  Scenario Outline: S7- Request Repeat Prescription - Pay Online (A2A)- Repeat Request Prescription Module

    Given As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    And I select the Medication details for Delivery Meds by Pharmacy and Pay Online with Card "<Medication Details>"
    And I see the successful message and I navigate to Payment Page
    When I enter the Account details on the Payment Page "<Payment Details>"
    Then I should see the Prescription status for Request by card "<Prescription Verification Details>"

    Examples:
      | Medication Details                  | Payment Details      | Prescription Verification Details             |
      | &DATA MEDS PAY BY USING ONLINE A2A& | &ACCOUNT TO ACCOUNT& | &VERIFICATION DATA FOR MEDS PAY BY USING A2A& |

  @WEB @Mobile @RRP  @New_Happy_Path @HP-RRP-01.01 @HP-RRP-05 @RERUN
  Scenario Outline: S8- Request Repeat Prescription - View History- Repeat Request Prescription Module

    Given As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    When I select the Medication details"<Medication Details>"
    Then I should see the successful message and I navigate to view history of the Prescription
    And I see the status for Patient to collect the Prescription"<Verification Medication Details>"
    And I should see the more info details of the prescription in view history"<More info details>"

    Examples:
      | Medication Details                            | Verification Medication Details                         | More info details                                                 |
      | &DATA FOR PATIENT TO COLLECT TO PRESCRIPTION& | &VERIFICATION DATA FOR PATIENT TO COLLECT PRESCRIPTION& | &MORE INFO VERIFICATION DATA FOR PATIENT TO COLLECT PRESCRIPTION& |

  @WEB @Mobile @RRP  @New_Happy_Path
  Scenario Template: User Successfully logs in to the MMH Portal- Repeat Request Prescription Module

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |

  @WEB @Mobile @RRP  @New_Happy_Path @HP-RRP-03.01
  Scenario Outline: S9- Request Repeat Prescription - Script Urgency- Repeat Request Prescription Module

    Given As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    When I select the "<Medication Details>"
    Then I should verify the Script "<Urgency Details>"

    Examples:
      | Medication Details               | Urgency Details |
      | &MEDICATION DETAILS FOR URGENCY& | &URGENCY PRICE& |

  @WEB @Mobile @RRP  @New_Happy_Path1 @HP-RRP-03.04
  Scenario Template: User Successfully logs in to the MMH Portal.- Repeat Request Prescription Module

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | Email Address    | Password            |
      | &EMAIL_UNDER_14& | &PASSWORD_UNDER_14& |

  @WEB @Mobile @RRP  @New_Happy_Path1 @HP-RRP-03.04
  Scenario Outline: S2- Patient to collect the Prescription & Verify Under 14 Fees Details- Repeat Request Prescription Module

    Given As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    When I select the Medication details"<Medication Details>"
    Then I should see the successful message and I navigate to view history of the Prescription
    And I see the status for Patient to collect the Prescription"<Verification Medication Details>"
    And I should see the more info details of the prescription in view history"<More info details>"

    Examples:
      | Medication Details                                     | Verification Medication Details                                  | More info details                                                          |
      | &DATA FOR PATIENT TO COLLECT TO PRESCRIPTION UNDER 14& | &VERIFICATION DATA FOR PATIENT TO COLLECT PRESCRIPTION UNDER 14& | &MORE INFO VERIFICATION DATA FOR PATIENT TO COLLECT PRESCRIPTION UNDER 14& |


  @WEB @Mobile @RRP  @New_Happy_Path1
  Scenario Outline: S2- Patient to collect the Prescription & Verify Under 14 Fees Details-Under-14 – charges disabled fee (or zero) applied consistently

    Given As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    When I select the Medication details"<Medication Details>"
    Then I should see the successful message and I navigate to view history of the Prescription
    And I see the status for Patient to collect the Prescription"<Verification Medication Details>"
    And I should see the more info details of the prescription in view history"<More info details>"

    Examples:
      | Medication Details                                     | Verification Medication Details                                  | More info details                                                          |
      | &DATA FOR PATIENT TO COLLECT TO PRESCRIPTION UNDER 14& | &VERIFICATION DATA FOR PATIENT TO COLLECT PRESCRIPTION UNDER 14& | &MORE INFO VERIFICATION DATA FOR PATIENT TO COLLECT PRESCRIPTION UNDER 14& |


  # HP-RRP-06.01 and HP-RRP-06.03 run as one scenario: the pharmacy added in 06.01 is removed in 06.03, so the saved list is left as it was.
  # The pharmacy must not already be in the patient's saved list (3 Kings Plaza / ZOOM are used by other scenarios - do not use them here).
  @WEB @Mobile @RRP  @New_Happy_Path @HP-RRP-06.01 @HP-RRP-06.03 @RERUN
  Scenario Outline: HP-RRP-06.01 / HP-RRP-06.03 - Send script to pharmacy - find a pharmacy, add it to favourites and remove it - Repeat Request Prescription Module

    Given As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    And the patient starts a Send script to pharmacy request "<Request Details>"
    When the patient finds the pharmacy "<Pharmacy>" and adds it to favourites
    Then the pharmacy "<Pharmacy>" is listed in the saved pharmacies
    When the patient removes the pharmacy "<Pharmacy>" from favourites
    Then the pharmacy "<Pharmacy>" is not listed in the saved pharmacies

    Examples:
      | Request Details                                                             | Pharmacy           |
      | Automation1_Loc2;Gp3 White;Send Script to Pharmacy;48 Hours;Find a pharmacy | Addington Pharmacy |


  @WEB @Mobile @RRP  @New_Happy_Path @HP-RRP-03.02 @RERUN
  Scenario Outline: HP-RRP-03.02 - Request Repeat Prescription as a CSC card patient - Pay by Account to Account - CSC card fee (or zero) applied consistently

    Given As a user I am on Patient Portal login Page and I enter "<Email Address>" and "<Password>" For Beta I should see user successfully logs in to the MMH portal
    And As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    And I select the Medication details for Delivery Meds by Pharmacy and Pay Online with Card "<Medication Details>"
    And I see the successful message and I navigate to Payment Page
    When I enter the Account details on the Payment Page "<Payment Details>"
    Then I should see the Prescription status for Request by card "<Prescription Verification Details>"

    Examples:
      | Email Address    | Password            | Medication Details                           | Payment Details      | Prescription Verification Details                      |
      | &EMAIL_CSC_CARD& | &PASSWORD_CSC_CARD& | &DATA MEDS PAY BY USING ONLINE A2A CSC CARD& | &ACCOUNT TO ACCOUNT& | &VERIFICATION DATA FOR MEDS PAY BY USING A2A CSC CARD& |


  @WEB @Mobile @RRP  @New_Happy_Path @HP-RRP-03.03 @RERUN
  Scenario Outline: HP-RRP-03.03 - Request Repeat Prescription as a HUHC card patient - Pay by Account to Account - HUHC card fee (or zero) applied consistently

    Given As a user I am on Patient Portal login Page and I enter "<Email Address>" and "<Password>" For Beta I should see user successfully logs in to the MMH portal
    And As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    And I select the Medication details for Delivery Meds by Pharmacy and Pay Online with Card "<Medication Details>"
    And I see the successful message and I navigate to Payment Page
    When I enter the Account details on the Payment Page "<Payment Details>"
    Then I should see the Prescription status for Request by card "<Prescription Verification Details>"

    Examples:
      | Email Address     | Password              | Medication Details                            | Payment Details      | Prescription Verification Details                       |
      | &EMAIL_HUHC_CARD& | &EMAIL_HUHC_PASSWORD& | &DATA MEDS PAY BY USING ONLINE A2A HUHC CARD& | &ACCOUNT TO ACCOUNT& | &VERIFICATION DATA FOR MEDS PAY BY USING A2A HUHC CARD& |


  # Uses the default A2A medication data; if the Under-14 patient has a different medication list, add an Under-14 A2A data row.
  @WEB @Mobile @RRP  @New_Happy_Path @HP-RRP-03.05
  Scenario Outline: HP-RRP-03.05 - Request Repeat Prescription as an Under-14 patient - Pay by Account to Account - Under-14 charges disabled fee (or zero) applied consistently

    Given As a user I am on Patient Portal login Page and I enter "<Email Address>" and "<Password>" For Beta I should see user successfully logs in to the MMH portal
    And As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    And I select the Medication details for Delivery Meds by Pharmacy and Pay Online with Card "<Medication Details>"
    And I see the successful message and I navigate to Payment Page
    When I enter the Account details on the Payment Page "<Payment Details>"
    Then I should see the Prescription status for Request by card "<Prescription Verification Details>"

    Examples:
      | Email Address    | Password            | Medication Details                  | Payment Details      | Prescription Verification Details             |
      | &EMAIL_UNDER_14& | &PASSWORD_UNDER_14& | &DATA MEDS PAY BY USING ONLINE A2A& | &ACCOUNT TO ACCOUNT& | &VERIFICATION DATA FOR MEDS PAY BY USING A2A& |