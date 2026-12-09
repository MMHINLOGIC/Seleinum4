Feature: Dashboard

  @WEB @DASHBOARD  @New_Happy_Path
  Scenario Template: Changing machines timezone

    Given I change Windows "<TimeZone>"

    Examples:
      | TimeZone                  |
      | New Zealand Standard Time |


  @WEB @DASHBOARD  @New_Happy_Path
  Scenario Template: S1- Patient User Successfully logs in to the beta v2 Portal See DashBoard Page

    Given As a user I am on beta MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |


  @WEB @DASHBOARD  @New_Happy_Path @HP-DSH-01 @HP-DSH-02.01 @HP-DSH-02.02 @HP-DSH-02.03 @HP-DSH-02.04 @HP-DSH-02.06 @HP-DSH-02.07 @HP-DSH-02.08
  Scenario: Dashboard Module

    Given As a Existing user I am on HomePage and I click Dashboard
    And Navigate to book appointment page in Upcoming appointments card from dashboard
    And Navigate to book appointment page in Book an Appointment icon card from dashboard
    And Navigate to book appointment page in Header Book an Appointment icon card from dashboard
    And Navigate to Inbox bar by clicking View Message from text dashboard
    And Navigate to Inbox bar by clicking Messages from text dashboard
    And Navigate to Request Medication page by Clicking on New Repeat Prescription text from dashboard
    And Navigate to Request Medication page by Clicking on New Repeat Prescription Icon from dashboard
    And Navigate to My Health Indicators page by clicking View all Indicators text from dashboard
    And Navigate to Health Summary page by clicking View Health Summary text from dashboard
    And Navigate to My Health Centres by clicking Link To Health Centre text from dashboard



    #  15	Dashboard	View patient connected Health Centre list in My Health Centre card
#  16	Dashboard	Navigate to Connect health centre page by clicking Connect Health Centre option(text) in My Health Centres card

  @WEB @DASHBOARD  @New_Happy_Path @HP-OUT-01.02 @HP-DSH-01 @HP-DSH-02.08
  Scenario Outline: View patient connected Health Centre - Dashboard Module

    Given As a Existing user I am on HomePage and I click Dashboard
    And View patient connected Health Centre list in My Health Centre card "<Details>"
    And Navigate to Connect health centre page by clicking Connect Health Centre text from dashboard
    And I log out from Patient Portal

    Examples:
      | Details                  |
      | &HEALTH_CENTRE_LOCATION& |


#    =========================================================================================

  @WEB @DASHBOARD  @New_Happy_Path
  Scenario Template: S2- Patient User Successfully logs in to the beta v2 Portal See DashBoard Page

    Given As a user I am on beta MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |


  @WEB @DASHBOARD @New_Happy_Path
  Scenario Outline: S2- Patient to collect the Prescription  Dashboard Module

    Given As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    When I select the Medication details"<Medication Details>"
    Then I should see the successful message and I navigate to view history of the Prescription
    And I see the status for Patient to collect the Prescription"<Verification Medication Details>"

    Examples:
      | Medication Details                            | Verification Medication Details                         | More info details                                                 |
      | &DATA FOR PATIENT TO COLLECT TO PRESCRIPTION& | &VERIFICATION DATA FOR PATIENT TO COLLECT PRESCRIPTION& | &MORE INFO VERIFICATION DATA FOR PATIENT TO COLLECT PRESCRIPTION& |




  @WEB @DASHBOARD @New_Happy_Path
  Scenario Outline: S3- Patient to collect the Prescription  Dashboard Module

    Given As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    When I select the Medication details"<Medication Details>"
    Then I should see the successful message and I navigate to view history of the Prescription
    And I see the status for Patient to collect the Prescription"<Verification Medication Details>"

    Examples:
      | Medication Details                            | Verification Medication Details                         | More info details                                                 |
      | &DATA FOR PATIENT TO COLLECT TO PRESCRIPTION& | &VERIFICATION DATA FOR PATIENT TO COLLECT PRESCRIPTION& | &MORE INFO VERIFICATION DATA FOR PATIENT TO COLLECT PRESCRIPTION& |


  @WEB @DASHBOARD @New_Happy_Path
  Scenario Outline: S4- Patient to collect the Prescription  Dashboard Module

    Given As a user I am on HomePage and navigate to Repeat Medication Page in Repeat Prescription
    When I select the Medication details"<Medication Details>"
    Then I should see the successful message and I navigate to view history of the Prescription
    And I see the status for Patient to collect the Prescription"<Verification Medication Details>"

    Examples:
      | Medication Details                            | Verification Medication Details                         | More info details                                                 |
      | &DATA FOR PATIENT TO COLLECT TO PRESCRIPTION& | &VERIFICATION DATA FOR PATIENT TO COLLECT PRESCRIPTION& | &MORE INFO VERIFICATION DATA FOR PATIENT TO COLLECT PRESCRIPTION& |




#  17	Dashboard	View latest 3 My Repeat Prescription in Repeat Prescription card
#  18	Dashboard	Navigate to Request Medication page by Clicking on New Repeat Prescription option(Text) in Repeat Prescription card
#  19	Dashboard	Navigate to view history page and View Specified Requested RRP Details by clicking any Request From Repeat Prescription card

  @WEB @DASHBOARD  @New_Happy_Path @HP-OUT-01.02 @HP-DSH-01 @HP-DSH-02.04 @HP-DSH-02.05
  Scenario: View My Repeat Prescription in Repeat Prescription card Dashboard Module

    Given As a Existing user I am on HomePage and I click Dashboard
    And View latest three My Repeat Prescription in Repeat Prescription card
      | &VERIFY_DASHBOARD_RRP& |
    And Navigate to view history page and View Specified Requested RRP Details in Dashboard
      | &VERIFY_DASHBOARD_RRP& |
    And Navigate to Request Medication page by Clicking on New Repeat Prescription text from dashboard
    And I log out from Patient Portal



        #Messages
#================================================================================================



  @WEB  @DASHBOARD @New_Happy_Path
  Scenario Template: S3- User successfully login into Doctor Portal See the Dashboard Page

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address      | Password              |
      | &URL&     | &EMAIL FOR DOCTOR& | &PASSWORD FOR DOCTOR& |

  @WEB @DASHBOARD  @New_Happy_Path
  Scenario: S3- Preparation for Received Message Dashboard Module

    Given As a user I am on Doctor portal homepage and Navigate to Compose in Inbox module
    When I enter the Compose Message Details and I Click the send message and verify success pop up
      | &SENT_MESSAGE_DETAILS_FOR_DASHBOARD_1& |
      | &SENT_MESSAGE_DETAILS_FOR_DASHBOARD_2& |
      | &SENT_MESSAGE_DETAILS_FOR_DASHBOARD_3& |

    Then I navigate to Sent items and verify the Sent Message Details
      | &SENT_MESSAGE_DETAILS_FOR_DASHBOARD_1& |
      | &SENT_MESSAGE_DETAILS_FOR_DASHBOARD_2& |
      | &SENT_MESSAGE_DETAILS_FOR_DASHBOARD_3& |
    And I log out from Doctor Portal

  @WEB @DASHBOARD  @New_Happy_Path
  Scenario Template: S1- Patient User Successfully logs in to the beta v2 Portal See DashBoard Page

    Given As a user I am on beta MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |



#  12	Dashboard	View latest 3 New messages received in new message card
#  13	Dashboard	Navigate to Inbox Side bar by clicking View Message Option(text) in New Messages card in dash board
#  14	Dashboard	Check Unread message count in New Messages Card


  @WEB @DASHBOARD  @New_Happy_Path @HP-DSH-01 @HP-DSH-02.03
  Scenario: View latest three New messages received in new message card Dashboard Module

    Given As a Existing user I am on HomePage and I click Dashboard
    And View latest three New messages received in new message card
      | &VERIFY_DASHBOARD_MESSAGE_1& |
      |                              |
      |                              |
    And Check Unread message count in New Messages Card
    And Navigate to Inbox bar by clicking View Message from text dashboard


  @WEB @DASHBOARD  @New_Happy_Path
  Scenario Template: Changing machines timezone

    Given I change Windows "<TimeZone>"

    Examples:
      | TimeZone                  |
      | New Zealand Standard Time |

  @WEB @DASHBOARD @New_Happy_Path
  Scenario Template: S1- Patient User Successfully logs in to the beta v2 Portal See DashBoard Page

    Given As a user I am on beta MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |

  @WEB @DASHBOARD  @New_Happy_Path
  Scenario Template: Prep- Canceling all the appointments in DashBoard Module

    Given As a user I am on HomePage
    And I navigate to the "<Appointment>" Future Appointments page
    And I canceling all the available appointments

    Examples:
      | Appointment           |
      | Upcoming Appointments |

  @WEB @DASHBOARD  @New_Happy_Path @HP-PRV-01.01
  Scenario Template: S0 Patient Booking Appointment - Visit Appointment Dashboard Module

    Given As a user I am on HomePage
    And I navigate to the "<Appointment>" page
    And I enter the visit appointment details "<Appointment_Details>"
    When I click confirm button
    Then I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>"
    And I accept the terms & conditions and confirm my booking
    And I should see booked appointment displayed under the future tab "<Appointment_Summary>"

    Examples:
      | Appointment      | Appointment_Details      | Details_For_Appointment     | Appointment_Summary         | Future_Date   |
      | Book Appointment | &BOOK_VISIT_APPOINTMENT& | &VISIT_APPOINTMENT_DETAILS& | &VISIT_APPOINTMENT_SUMMARY& | &FUTURE_DATE& |



  @WEB @DASHBOARD  @New_Happy_Path
  Scenario Template: S1 Patient Booking Appointment - Visit Appointment Dashboard Module

    Given As a user I am on HomePage
    And I navigate to the "<Appointment>" page
    And I enter the visit appointment details "<Appointment_Details>"
    When I click confirm button
    Then I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>"
    And I accept the terms & conditions and confirm my booking
    And I should see booked appointment displayed under the future tab "<Appointment_Summary>"

    Examples:
      | Appointment      | Appointment_Details      | Details_For_Appointment     | Appointment_Summary         | Future_Date   |
      | Book Appointment | &BOOK_VISIT_APPOINTMENT& | &VISIT_APPOINTMENT_DETAILS& | &VISIT_APPOINTMENT_SUMMARY& | &FUTURE_DATE& |



  @WEB @DASHBOARD  @New_Happy_Path
  Scenario Template: S1 Patient Booking Appointment - Visit Appointment Dashboard Module

    Given As a user I am on HomePage
    And I navigate to the "<Appointment>" page
    And I enter the visit appointment details "<Appointment_Details>"
    When I click confirm button
    Then I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>"
    And I accept the terms & conditions and confirm my booking
    And I should see booked appointment displayed under the future tab "<Appointment_Summary>"

    Examples:
      | Appointment      | Appointment_Details      | Details_For_Appointment     | Appointment_Summary         | Future_Date   |
      | Book Appointment | &BOOK_VISIT_APPOINTMENT& | &VISIT_APPOINTMENT_DETAILS& | &VISIT_APPOINTMENT_SUMMARY& | &FUTURE_DATE& |



  @WEB @DASHBOARD  @New_Happy_Path @HP-DSH-01 @HP-DSH-02.01
  Scenario: View patient Appointments Records Dashboard Module

    Given As a Existing user I am on HomePage and I click Dashboard
    And View latest three patient Appointments in upcoming appointments card
      | &VERIFY_DASHBOARD_APPOINTMENTS_1& |
      |                                   |
      |                                   |
    And Navigate to book appointment page in Upcoming appointments card from dashboard
