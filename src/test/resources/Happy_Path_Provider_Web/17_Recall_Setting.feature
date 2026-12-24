Feature: Recall Setting



  @WEB @RECALL_SETTING @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |


  @WEB @RECALL_SETTING @PROVIDER_HAPPY_PATH @PP-SSR-04.01
  Scenario Template:S1-Provider Enable Recall Remainder

    Given As a Provider I am on HomePage and navigate to Recall Setting page
    When I click edit button select the Recall Setting Health centre "<Location>"
    Then I enter the number of days recall reminder text box and click save button "<Recall_Reminder_Details>"

    Examples:
      | Location   | Recall_Reminder_Details |
      | &LOCATION& | 1                       |

  # MANUAL (24-Dec-2026, user decision): S2-S4 (PP-SSR-04.02/.03/.04) need a real recall reminder in the patient Inbox,
  # which the server sends only when a recall is due; no reminder subject in test data. Marked Manual in the checklist.
  # @WEB @PROVIDER_HAPPY_PATH @RECALL_SETTING @PP-SSR-04.02
  # Scenario Template:S2-Provider Disable Recall Remainder and the patient gets no recall reminder

  #   Given As a Provider I am on HomePage and navigate to Recall Setting page
  #   And I click edit button select the Recall Setting Health centre "<Location>" Disable Recalls Remainder No button
  #   When I save the Recall Settings with recall reminders disabled
  #   Then I should see the Recall Settings recall reminders disabled for the health centre "<Location>"
  #   And the provider is on the MMH login page with a cleared browser session
  #   And As a user Launch the "<V1 Portal>"
  #   And I enter "<Patient_Email>" and "<Patient_Password>"
  #   And I click login button
  #   And I should see user successfully logs in to the MMH portal
  #   And As a user I am on HomePage and navigate to Inbox
  #   And I should not see the recall reminder message "<Recall_Reminder_Subject>" in the patient Inbox
  #   # Restore: recall reminders back on (S1 state)
  #   And the provider is on the MMH login page with a cleared browser session
  #   When the provider enters "<Provider_Email>" and "<Provider_Password>" on the provider login page
  #   Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
  #   And As a Provider I am on HomePage and navigate to Recall Setting page
  #   And I click edit button select the Recall Setting Health centre "<Location>"
  #   And I enter the number of days recall reminder text box and click save button "<Recall_Reminder_Details>"

  #   Examples:
  #     | Location   | Recall_Reminder_Details | V1 Portal | Patient_Email        | Patient_Password      | Recall_Reminder_Subject           | Provider_Email     | Provider_Password |
  #     | &LOCATION& | 1                       | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& | &RECALL_REMINDER_MESSAGE_SUBJECT& | &EMAIL FOR DOCTOR& | &PASSWORD&        |

  # @WEB @PROVIDER_HAPPY_PATH @RECALL_SETTING @PP-SSR-04.03
  # Scenario Template:S3-Provider Enable Recall Remainder and the patient reads the recall reminder message

  #   Given As a Provider I am on HomePage and navigate to Recall Setting page
  #   And I click edit button select the Recall Setting Health centre "<Location>"
  #   And I enter the number of days recall reminder text box and click save button "<Recall_Reminder_Details>"
  #   When As a user Launch the "<V1 Portal>"
  #   And I enter "<Patient_Email>" and "<Patient_Password>"
  #   And I click login button
  #   And I should see user successfully logs in to the MMH portal
  #   And As a user I am on HomePage and navigate to Inbox
  #   Then I should see the recall reminder message "<Recall_Reminder_Subject>" in the patient Inbox
  #   And I open the recall reminder message "<Recall_Reminder_Subject>" in the patient Inbox

  #   Examples:
  #     | Location   | Recall_Reminder_Details | V1 Portal | Patient_Email        | Patient_Password      | Recall_Reminder_Subject           |
  #     | &LOCATION& | 1                       | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& | &RECALL_REMINDER_MESSAGE_SUBJECT& |

  # @WEB @PROVIDER_HAPPY_PATH @RECALL_SETTING @PP-SSR-04.04
  # Scenario Template:S4-Patient books an appointment from the recall reminder message

  #   Given the provider is on the MMH login page with a cleared browser session
  #   When the provider enters "<Provider_Email>" and "<Provider_Password>" on the provider login page
  #   Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
  #   And As a Provider I am on HomePage and navigate to Recall Setting page
  #   And I click edit button select the Recall Setting Health centre "<Location>"
  #   And I enter the number of days recall reminder text box and click save button "<Recall_Reminder_Details>"
  #   When As a user Launch the "<V1 Portal>"
  #   And I enter "<Patient_Email>" and "<Patient_Password>"
  #   And I click login button
  #   And I should see user successfully logs in to the MMH portal
  #   And As a user I am on HomePage and navigate to Inbox
  #   And I open the recall reminder message "<Recall_Reminder_Subject>" in the patient Inbox
  #   And I click Book Appointment from the opened recall reminder message
  #   And I enter the visit appointment details "<Appointment_Details>"
  #   Then I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>" and I should see booked appointment displayed under the future tab "<Appointment_Summary>"
  #   # Restore: cancel the booking created from the reminder
  #   And As a user I am on Patient Portal login Page and I enter "<Patient_Email>" and "<Patient_Password>" For Beta I should see user successfully logs in to the MMH portal
  #   And I navigate to the "<Appointment>" Future Appointments page click cancel button for the created appointment "<Appointment_Cancel_Button>"
  #   And I click cancel your appointment button Very the Appointment cancelled message "<Appointment_After_Cancel>"

  #   Examples:
  #     | Location   | Recall_Reminder_Details | V1 Portal | Patient_Email        | Patient_Password      | Recall_Reminder_Subject           | Provider_Email     | Provider_Password | Appointment_Details      | Details_For_Appointment     | Future_Date   | Appointment_Summary         | Appointment           | Appointment_Cancel_Button        | Appointment_After_Cancel         |
  #     | &LOCATION& | 1                       | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& | &RECALL_REMINDER_MESSAGE_SUBJECT& | &EMAIL FOR DOCTOR& | &PASSWORD&        | &BOOK_VISIT_APPOINTMENT& | &VISIT_APPOINTMENT_DETAILS& | &FUTURE_DATE& | &VISIT_APPOINTMENT_SUMMARY& | Upcoming Appointments | &APPOINTMENT_DETAILS_FOR_CANCEL& | Cancelled;GP2WHITE;AFTER_THREE_DAYS |





