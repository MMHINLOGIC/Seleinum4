Feature: Appointment Reminder Setting Page


  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REMINDER_SETTING @PROVIDER_SINGLE_SCREEN
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REMINDER_SETTING  @PROVIDER_SINGLE_SCREEN
  Scenario Template: Prep- Canceling all the appointments

    Given As a user I am on HomePage
    And I navigate to the "<Appointment>" Future Appointments page
    And I canceling all the available appointments

    Examples:
      | Appointment           |
      | Upcoming Appointments |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REMINDER_SETTING @PROVIDER_SINGLE_SCREEN
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REMINDER_SETTING @PROVIDER_SINGLE_SCREEN
  Scenario Template:S1- Set First & Second Appointment Remainder without Remainder Time

    Given As a Provider I am on HomePage and navigate to Appointment Reminder Setting page
    And I click on the edit button then i Enable First and Second Appointment Remainder checkbox and hours "<Appointment_Reminder_Details>"
    When I click the save Button then verify the Success message Popup should be displayed


    Examples:
      | Appointment_Reminder_Details |
      | &APPOINTMENT_REMINDER_DATA&  |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REMINDER_SETTING @PROVIDER_SINGLE_SCREEN
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REMINDER_SETTING  @PROVIDER_SINGLE_SCREEN
  Scenario Template:S1- Set First & Second Appointment Remainder without Remainder Time


    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    When I navigate to Book Appointment Page Enter the Visit Appointments Details "<Appointment_Details>"
    Then I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>" and I verify booked appointment displayed under the future tab "<Appointment_Summary>"

    Examples:
      | Appointment_Details      | Details_For_Appointment     | Future_Date   | Appointment_Summary         |
      | &BOOK_VISIT_APPOINTMENT& | &VISIT_APPOINTMENT_DETAILS& | &FUTURE_DATE& | &VISIT_APPOINTMENT_SUMMARY& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REMINDER_SETTING @PROVIDER_SINGLE_SCREEN
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |


  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REMINDER_SETTING  @PROVIDER_SINGLE_SCREEN
  Scenario Template:S2- Set First Appointment Remainder and set Remainder Time then I Enable Skip weekends

    Given As a Provider I am on HomePage and navigate to Appointment Reminder Setting page
    And I click on the edit button then i Enable First Appointment Remainder Enable Skip weekends "<Appointment_Reminder_Details>"
    When I click the save Button then verify the Success message Popup should be displayed


    Examples:
      | Appointment_Reminder_Details |
      | &APPOINTMENT_REMINDER_DATA&  |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REMINDER_SETTING @PROVIDER_SINGLE_SCREEN
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |


  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REMINDER_SETTING  @PROVIDER_SINGLE_SCREEN
  Scenario Template:S2- Set First Appointment Remainder and set Remainder Time then I Enable Skip weekends


    And As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment Page Enter the Visit Appointments Details "<Appointment_Details>"
    Then I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>" and I verify booked appointment displayed under the future tab "<Appointment_Summary>"

    Examples:
      | Appointment_Details      | Details_For_Appointment     | Future_Date   | Appointment_Summary         |
      | &BOOK_VISIT_APPOINTMENT& | &VISIT_APPOINTMENT_DETAILS& | &FUTURE_DATE& | &VISIT_APPOINTMENT_SUMMARY& |
