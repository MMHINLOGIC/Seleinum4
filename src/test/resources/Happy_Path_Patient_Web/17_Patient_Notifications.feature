Feature: Patient Notifications

  @WEB @PATIENT_NOTIFICATIONS  @New_Happy_Path
  Scenario Template: User Successfully logs in to the MMH Portal - Patient Notifications Module

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |


  # HP-NTF-01.01 | Notifications | Notification bell and event list | Bell and count
  # Precondition (Excel): Appointment, RRP, lab result and group message events
  @WEB @PATIENT_NOTIFICATIONS  @New_Happy_Path @HP-NTF-01.01
  Scenario Template: HP-NTF-01.01 - Notification bell and count shown in the header - Patient Notifications Module

    Given the patient sees the Notifications bell with the count in the header
    When the patient opens the Notifications panel from the header
    Then the Notifications panel lists the patient's notifications
    When the patient closes the Notifications panel

    Examples:
      | Notification |
      | Bell         |


  # HP-NTF-01.02 | Notifications | Notification bell and event list | Appointment event
  # Precondition (Excel): an appointment event exists for the patient (uses the latest 'Appointment Request Approved' notification)
  @WEB @PATIENT_NOTIFICATIONS  @New_Happy_Path @HP-NTF-01.02
  Scenario Template: HP-NTF-01.02 - Appointment notification opens Upcoming Appointments - Patient Notifications Module

    Given the patient opens the Notifications panel from the header
    Then the "<Notification>" notification is listed in the Notifications panel
    When the patient opens the "<Notification>" notification
    Then the patient is navigated to the page for the "<Notification>" notification

    Examples:
      | Notification                    |
      | &NTF_APPOINTMENT_NOTIFICATION& |


  # HP-NTF-01.03 | Notifications | Notification bell and event list | Repeat prescription event
  # Precondition (Excel): a repeat prescription event exists for the patient (uses the latest 'Prescription Request Approved' notification)
  @WEB @PATIENT_NOTIFICATIONS  @New_Happy_Path @HP-NTF-01.03
  Scenario Template: HP-NTF-01.03 - Repeat prescription notification opens Previous Repeat Prescriptions - Patient Notifications Module

    Given the patient opens the Notifications panel from the header
    Then the "<Notification>" notification is listed in the Notifications panel
    When the patient opens the "<Notification>" notification
    Then the patient is navigated to the page for the "<Notification>" notification

    Examples:
      | Notification                     |
      | &NTF_PRESCRIPTION_NOTIFICATION& |


  # HP-NTF-01.04 | Notifications | Notification bell and event list | Lab result event
  # Precondition (Excel): a lab result event exists for the patient (uses the latest 'New Lab Result' notification)
  @WEB @PATIENT_NOTIFICATIONS  @New_Happy_Path @HP-NTF-01.04
  Scenario Template: HP-NTF-01.04 - Lab result notification opens Lab Results - Patient Notifications Module

    Given the patient opens the Notifications panel from the header
    Then the "<Notification>" notification is listed in the Notifications panel
    When the patient opens the "<Notification>" notification
    Then the patient is navigated to the page for the "<Notification>" notification

    Examples:
      | Notification                   |
      | &NTF_LAB_RESULT_NOTIFICATION& |


  # HP-NTF-01.05 | Notifications | Notification bell and event list | Group message event
  # Precondition (Excel): a group message event exists for the patient (uses the latest 'Group message' notification)
  @WEB @PATIENT_NOTIFICATIONS  @New_Happy_Path @HP-NTF-01.05
  Scenario Template: HP-NTF-01.05 - Group message notification opens Group Messages - Patient Notifications Module

    Given the patient opens the Notifications panel from the header
    Then the "<Notification>" notification is listed in the Notifications panel
    When the patient opens the "<Notification>" notification
    Then the patient is navigated to the page for the "<Notification>" notification

    Examples:
      | Notification                      |
      | &NTF_GROUP_MESSAGE_NOTIFICATION& |


  # HP-NTF-01.06 | Notifications | Notification bell and event list | No notifications
  # Precondition (Excel): a patient with no notifications
  # Pending setup: none of the existing UAT logins has an empty notification list. Needs a patient with no notifications.
  @WEB @PATIENT_NOTIFICATIONS  @New_Happy_Path @HP-NTF-01.06
  Scenario Template: HP-NTF-01.06 - No notifications message shown - Patient Notifications Module

    Given the patient opens the Notifications panel from the header
    Then the Notifications panel shows the message "<Message>"

    Examples:
      | Message                         |
      | &NTF_NO_NOTIFICATIONS_MESSAGE& |
