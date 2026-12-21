Feature: Appointment Reminder Setting Page


  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REMINDER_SETTING
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REMINDER_SETTING
  Scenario Template: Prep- Canceling all the appointments

    Given As a user I am on HomePage
    And I navigate to the "<Appointment>" Future Appointments page
    And I canceling all the available appointments

    Examples:
      | Appointment           |
      | Upcoming Appointments |

  @WEB @APPOINTMENTS_REMINDER_SETTING @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REMINDER_SETTING @PP-APC-05.01 @PP-APC-05.03
  Scenario Template:S1- Set First & Second Appointment Remainder without Remainder Time

    Given As a Provider I am on HomePage and navigate to Appointment Reminder Setting page
    And I click on the edit button then i Enable First and Second Appointment Remainder checkbox and hours "<Appointment_Reminder_Details>"
    When I click the save Button then verify the Success message Popup should be displayed


    Examples:
      | Appointment_Reminder_Details |
      | &APPOINTMENT_REMINDER_DATA&  |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REMINDER_SETTING
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REMINDER_SETTING @PP-APC-05.01 @PP-APC-05.03
  Scenario Template:S1- Set First & Second Appointment Remainder without Remainder Time


    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    When I navigate to Book Appointment Page Enter the Visit Appointments Details "<Appointment_Details>"
    Then I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>" and I verify booked appointment displayed under the future tab "<Appointment_Summary>"

    Examples:
      | Appointment_Details      | Details_For_Appointment     | Future_Date   | Appointment_Summary         |
      | &BOOK_VISIT_APPOINTMENT& | &VISIT_APPOINTMENT_DETAILS& | &FUTURE_DATE& | &VISIT_APPOINTMENT_SUMMARY& |

  @WEB @APPOINTMENTS_REMINDER_SETTING @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |


  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REMINDER_SETTING @PP-APC-05.02 @PP-APC-05.05
  Scenario Template:S2- Set First Appointment Remainder and set Remainder Time then I Enable Skip weekends

    Given As a Provider I am on HomePage and navigate to Appointment Reminder Setting page
    And I click on the edit button then i Enable First Appointment Remainder Enable Skip weekends "<Appointment_Reminder_Details>"
    When I click the save Button then verify the Success message Popup should be displayed


    Examples:
      | Appointment_Reminder_Details |
      | &APPOINTMENT_REMINDER_DATA&  |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REMINDER_SETTING
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |


  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REMINDER_SETTING @PP-APC-05.02 @PP-APC-05.05
  Scenario Template:S2- Set First Appointment Remainder and set Remainder Time then I Enable Skip weekends


    And As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment Page Enter the Visit Appointments Details "<Appointment_Details>"
    Then I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>" and I verify booked appointment displayed under the future tab "<Appointment_Summary>"

    Examples:
      | Appointment_Details      | Details_For_Appointment     | Future_Date   | Appointment_Summary         |
      | &REM_S2_BOOK_VISIT_APPOINTMENT& | &VISIT_APPOINTMENT_DETAILS& | &REM_S2_FUTURE_DATE& | &REM_S2_VISIT_APPOINTMENT_SUMMARY& |

  @WEB @APPOINTMENTS_REMINDER_SETTING @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REMINDER_SETTING @PP-APC-05.04
  Scenario Template:S3- Set First Appointment Remainder with Remainder Time and Second Appointment Remainder without Remainder Time

    Given As a Provider I am on HomePage and navigate to Appointment Reminder Setting page
    And I click on the edit button then i Enable First and Second Appointment Remainder checkbox and Days "<Appointment_Reminder_Details>"
    When I click the save Button then verify the Success message Popup should be displayed

    Examples:
      | Appointment_Reminder_Details |
      | &APPOINTMENT_REMINDER_DATA&  |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REMINDER_SETTING
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REMINDER_SETTING @PP-APC-05.04
  Scenario Template:S3- Patient books an appointment that receives the First (with time) and Second (without time) reminders

    Given As a user I am on HomePage
    And I navigate to the "<Appointment>" Future Appointments page
    And I canceling all the available appointments
    And As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    When I navigate to Book Appointment Page Enter the Visit Appointments Details "<Appointment_Details>"
    Then I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>" and I verify booked appointment displayed under the future tab "<Appointment_Summary>"
    # 20-Dec-2026: Pending appointments have no patient Cancel option (card or detail view) - cancel steps disabled, as in S2
    # And I navigate to the "<Appointment>" Future Appointments page click cancel button for the created appointment "<Appointment_Cancel_Button>"
    # And I click cancel your appointment button Very the Appointment cancelled message "<Appointment_After_Cancel>"

    Examples:
      | Appointment_Details      | Details_For_Appointment     | Future_Date   | Appointment_Summary         | Appointment           | Appointment_Cancel_Button                      | Appointment_After_Cancel              |
      | &REM_S3_BOOK_VISIT_APPOINTMENT& | &VISIT_APPOINTMENT_DETAILS& | &REM_S3_FUTURE_DATE& | &REM_S3_VISIT_APPOINTMENT_SUMMARY& | Upcoming Appointments | &REM_S3_AUTO_PRA_LOC1_APPOINTMENT_DETAILS_FOR_CANCEL& | &REM_S3_APPOINTMENT_DETAILS_AFTER_CANCELLED& |

  @WEB @APPOINTMENTS_REMINDER_SETTING @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REMINDER_SETTING @PP-APC-05.06
  Scenario Template:S4- Set First Appointment Remainder and set Remainder Time then I Disable Skip weekends

    Given As a Provider I am on HomePage and navigate to Appointment Reminder Setting page
    And I click on the edit button then i Enable First Appointment Remainder Disable Skip weekends "<Appointment_Reminder_Details>"
    When I click the save Button then verify the Success message Popup should be displayed

    Examples:
      | Appointment_Reminder_Details |
      | &APPOINTMENT_REMINDER_DATA&  |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REMINDER_SETTING
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_REMINDER_SETTING @PP-APC-05.06
  Scenario Template:S4- Patient books an appointment that receives the reminder with Skip weekends disabled

    Given As a user I am on HomePage
    And I navigate to the "<Appointment>" Future Appointments page
    And I canceling all the available appointments
    And As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    When I navigate to Book Appointment Page Enter the Visit Appointments Details "<Appointment_Details>"
    Then I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>" and I verify booked appointment displayed under the future tab "<Appointment_Summary>"
    # 20-Dec-2026: Pending appointments have no patient Cancel option (card or detail view) - cancel steps disabled, as in S2
    # And I navigate to the "<Appointment>" Future Appointments page click cancel button for the created appointment "<Appointment_Cancel_Button>"
    # And I click cancel your appointment button Very the Appointment cancelled message "<Appointment_After_Cancel>"

    Examples:
      | Appointment_Details      | Details_For_Appointment     | Future_Date   | Appointment_Summary         | Appointment           | Appointment_Cancel_Button                      | Appointment_After_Cancel              |
      | &REM_S4_BOOK_VISIT_APPOINTMENT& | &VISIT_APPOINTMENT_DETAILS& | &REM_S4_FUTURE_DATE& | &REM_S4_VISIT_APPOINTMENT_SUMMARY& | Upcoming Appointments | &REM_S4_AUTO_PRA_LOC1_APPOINTMENT_DETAILS_FOR_CANCEL& | &REM_S4_APPOINTMENT_DETAILS_AFTER_CANCELLED& |
