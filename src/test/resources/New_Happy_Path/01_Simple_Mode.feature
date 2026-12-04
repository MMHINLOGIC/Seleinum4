Feature: Simple Mode

  @WEB @SIMPLE_MODE_DASHBOARD @New_Happy_Path
  Scenario Template: S1- User Successfully logs in to the beta v2 Portal.

    Given As a user I am on beta MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |


  @WEB @SIMPLE_MODE_DASHBOARD @New_Happy_Path
  Scenario: HP-DSH-03.01 - Enable Simple Mode from the Dashboard and use the four main actions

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


  @WEB  @SIMPLE_MODE_DASHBOARD @New_Happy_Path
  Scenario: HP-DSH-03.02 - Enable Simple Mode from Profile and keep it after navigation

    Given the patient is on the standard dashboard
    When the patient turns on Simple Mode from Profile
    And the patient goes to the Dashboard from the menu
    Then the Simple Mode dashboard shows the four main actions "&SM_MAIN_ACTIONS&"
    When the patient turns off Simple Mode from Profile
    And the patient goes to the Dashboard from the menu
    Then the standard dashboard is displayed


  @WEB @Mobile @APPOINTMENTS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE @New_Happy_Path
  Scenario Template: S5 - Patient Booking Appointment - Using Card Payment

    Given As a user I am on HomePage
    And I navigate to the "<Appointment>" page
    And I enter the visit appointment details "<Appointment_Details>"
    When I click confirm button
    Then I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>"

    Examples:
      | Appointment      | Appointment_Details                         | Details_For_Appointment                        | Future_Date   |
      | Book Appointment | &BOOK_VISIT_APPOINTMENT_USING_CARD_PAYMENT& | &VISIT_APPOINTMENT_DETAILS_USING_CARD_PAYMENT& | &FUTURE_DATE& |

  @WEB @APP @APPOINTMENTS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE @New_Happy_Path
  Scenario Template: S5 - Patient Booking Appointment - Using Card Payment

    And I select payment option "<Payment_Option>"
    And I accept the terms & conditions and confirm my booking
    And I see page navigated to the payment option
    When I enter the card details and confirm payment "<Payment_Details>"
    Then I should see payment has been processed successfully with appointment details "<Appointment_Details>" "<Future_Date>"

    Examples:
      | Payment_Option   | Payment_Details | Appointment_Details        | Future_Date   |
      | &PAYMENT_OPTION& | &CARD_DETAILS&  | &CARD_APPOINTMENT_DETAILS& | &FUTURE_DATE& |


  @WEB @SIMPLE_MODE_DASHBOARD @New_Happy_Path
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



  @WEB @Mobile @RRP @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE @New_Happy_Path
  Scenario Outline: S2- Patient to collect the Prescription

    Given As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    When I select the Medication details"<Medication Details>"
    Then I should see the successful message and I navigate to view history of the Prescription
    And I see the status for Patient to collect the Prescription"<Verification Medication Details>"
    And I should see the more info details of the prescription in view history"<More info details>"

    Examples:
      | Medication Details                            | Verification Medication Details                         | More info details                                                 |
      | &DATA FOR PATIENT TO COLLECT TO PRESCRIPTION& | &VERIFICATION DATA FOR PATIENT TO COLLECT PRESCRIPTION& | &MORE INFO VERIFICATION DATA FOR PATIENT TO COLLECT PRESCRIPTION& |


  @WEB @SIMPLE_MODE_DASHBOARD @New_Happy_Path
  Scenario Template: <Test Case ID> - Open the <Card> card from Recent activity

    Given the patient is on the standard dashboard
    When the patient turns on Simple Mode from the Dashboard
    And the patient opens the "<Activity>" card in Recent activity and lands on a page with URL containing "<URL Path>"
    And the patient goes to the Dashboard from the menu
    Then the Simple Mode dashboard shows the four main actions "&SM_MAIN_ACTIONS&"
    When the patient turns off Simple Mode from the Dashboard
    Then the standard dashboard is displayed
    Examples:
      | Test Case ID | Card         | Activity                   | URL Path                       |
      | HP-DSH-03.05 | Prescription | &SM_ACTIVITY_PRESCRIPTION& | &SM_ACTIVITY_PRESCRIPTION_URL& |


  @WEB @Mobile @MESSAGES @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE @Mobile_Messages @New_Happy_Path
  Scenario Template: S1- Patient Sending Message

    Given As a Existing user I am on HomePage and navigate to Compose Message
    And I enter the "<Compose Details>" to compose an email
    When I Click Send Message Button
    Then I should see message sent Successfully popup
    And I navigate to Patient Sent items and verify the Sent "<Compose Details>"

    Examples:
      | Compose Details   |
      | &COMPOSE_MESSAGE& |


  @WEB @SIMPLE_MODE_DASHBOARD @New_Happy_Path
  Scenario Template: <Test Case ID> - Open the <Card> card from Recent activity

    Given the patient is on the standard dashboard
    When the patient turns on Simple Mode from the Dashboard
    And the patient opens the "<Activity>" card in Recent activity and lands on a page with URL containing "<URL Path>"
    And the patient goes to the Dashboard from the menu
    Then the Simple Mode dashboard shows the four main actions "&SM_MAIN_ACTIONS&"
    When the patient turns off Simple Mode from the Dashboard
    Then the standard dashboard is displayed
    Examples:
      | Test Case ID | Card           | Activity              | URL Path                  |
      | HP-DSH-03.06 | Secure message | &SM_ACTIVITY_MESSAGE& | &SM_ACTIVITY_MESSAGE_URL& |


  @WEB @SIMPLE_MODE_DASHBOARD @New_Happy_Path
  Scenario: HP-DSH-03.07 - Get Help & Support link opens the support page

    Given the patient is on the standard dashboard
    When the patient turns on Simple Mode from the Dashboard
    And the patient opens Get help & support and the support page with URL containing "&SM_SUPPORT_URL&" opens
    Then the patient closes the support page and is back on the Simple Mode dashboard
    When the patient turns off Simple Mode from the Dashboard
    Then the standard dashboard is displayed
