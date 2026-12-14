Feature: Simple Mode

  @WEB @SIMPLE_MODE_DASHBOARD @New_Happy_Path
  Scenario Template: S1- User Successfully logs in to the beta v2 Portal See the Simple Mode

    Given As a user I am on beta MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |


  @WEB @SIMPLE_MODE_DASHBOARD @New_Happy_Path
  Scenario Template: Prep- Canceling all the appointments - Non Alex Appointments

    Given As a user I am on HomePage
    And I navigate to the "<Appointment>" Future Appointments page
    And I canceling all the available appointments

    Examples:
      | Appointment           |
      | Upcoming Appointments |


  @WEB @SIMPLE_MODE_DASHBOARD @New_Happy_Path
  Scenario Template: S5 - Patient Booking Appointment - Using Card Payment - Simple Mode Module

    Given As a user I am on HomePage
    And I navigate to the "<Appointment>" page
    And I enter the visit appointment details "<Appointment_Details>"
    When I click confirm button
    Then I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>"

    Examples:
      | Appointment      | Appointment_Details                         | Details_For_Appointment                        | Future_Date   |
      | Book Appointment | &BOOK_VISIT_APPOINTMENT_USING_CARD_PAYMENT& | &VISIT_APPOINTMENT_DETAILS_USING_CARD_PAYMENT& | &FUTURE_DATE& |

  @WEB @SIMPLE_MODE_DASHBOARD @New_Happy_Path
  Scenario Template: S5 - Patient Booking Appointment - Using Card Payment - - Simple Mode Module

    And I select payment option "<Payment_Option>"
    And I accept the terms & conditions and confirm my booking
    And I see page navigated to the payment option
    When I enter the card details and confirm payment "<Payment_Details>"
    Then I should see payment has been processed successfully with appointment details "<Appointment_Details>" "<Future_Date>"

    Examples:
      | Payment_Option   | Payment_Details | Appointment_Details        | Future_Date   |
      | &PAYMENT_OPTION& | &CARD_DETAILS&  | &CARD_APPOINTMENT_DETAILS& | &FUTURE_DATE& |

  @WEB @SIMPLE_MODE_DASHBOARD @New_Happy_Path @HP-DSH-03.01
  Scenario: HP-DSH-03.01 - Enable Simple Mode from the Dashboard and use the four main actions- Simple Mode

    Given the patient is on the standard dashboard
    When the patient turns on Simple Mode from the Dashboard
    Then the Simple Mode dashboard shows the four main actions "&SM_MAIN_ACTIONS&"
    And each Simple Mode action opens the right page and returns to the Simple Mode dashboard
      | Action           | URL Path      |
      | &SM_ACTION_BOOK& | &SM_URL_BOOK& |
      | &SM_ACTION_RRP&  | &SM_URL_RRP&  |
      | &SM_ACTION_LAB&  | &SM_URL_LAB&  |
      | &SM_ACTION_MSG&  | &SM_URL_MSG&  |
    And the Simple Mode dashboard shows Get help & support and up to two recent activities
    And the standard menu "&SM_STANDARD_MENU&" is reachable from Simple Mode
    When the patient turns off Simple Mode from the Dashboard
    Then the standard dashboard is displayed


  @WEB  @SIMPLE_MODE_DASHBOARD @New_Happy_Path @HP-DSH-03.02
  Scenario: HP-DSH-03.02 - Enable Simple Mode from Profile and keep it after navigation

    Given the patient is on the standard dashboard
    When the patient turns on Simple Mode from Profile
    And the patient goes to the Dashboard from the menu
    Then the Simple Mode dashboard shows the four main actions "&SM_MAIN_ACTIONS&"
    When the patient turns off Simple Mode from Profile
    And the patient goes to the Dashboard from the menu
    Then the standard dashboard is displayed


  @WEB @SIMPLE_MODE_DASHBOARD @New_Happy_Path @HP-DSH-03.07
  Scenario: HP-DSH-03.07 - Simple Mode Get help & support link opens the support page

    Given the patient is on the standard dashboard
    When the patient turns on Simple Mode from the Dashboard
    And the patient opens Get help & support and the support page with URL containing "&SM_SUPPORT_URL&" opens
    Then the patient closes the support page and is back on the Simple Mode dashboard
    When the patient turns off Simple Mode from the Dashboard
    Then the standard dashboard is displayed


  @WEB @SIMPLE_MODE_DASHBOARD @New_Happy_Path @HP-DSH-03.03
  Scenario Template: <Test Case ID> - Open the <Card> card from Recent activity

    Given the patient is on the standard dashboard
    When the patient turns on Simple Mode from the Dashboard
    And the patient opens the "<Activity>" card in Recent activity and lands on a page with URL containing "<URL Path>"
    And the patient goes to the Dashboard from the menu
    Then the Simple Mode dashboard shows the four main actions "&SM_MAIN_ACTIONS&"
    When the patient turns off Simple Mode from the Dashboard
    Then the standard dashboard is displayed
    Examples:
      | Test Case ID | Card        | Activity                  | URL Path                      |
      | HP-DSH-03.03 | Appointment | &SM_ACTIVITY_APPOINTMENT& | &SM_ACTIVITY_APPOINTMENT_URL& |


  @WEB @SIMPLE_MODE_DASHBOARD @New_Happy_Path
  Scenario: HP-DSH-03.08 - Disable Simple Mode from the Dashboard

    Given the patient is on the standard dashboard
    When the patient turns on Simple Mode from the Dashboard
    Then the Simple Mode dashboard shows the four main actions "&SM_MAIN_ACTIONS&"
    When the patient turns off Simple Mode from the Dashboard
    Then the standard dashboard is displayed
    And the Simple Mode action cards are no longer displayed
    And the Simple Mode switch in Profile is off
    When the patient goes to the Dashboard from the menu
    Then the standard dashboard is displayed


