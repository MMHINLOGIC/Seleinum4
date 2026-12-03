Feature: Appointment Fees

  @WEB @Mobile @SERVICE_BASED_ALEX_APPOINTMENTS1 @ALEX_HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE1 @APPOINTMENT_FEES @New_Happy_Path
  Scenario Template: User Successfully logs in to the MMH Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address        | Password        |
      | &ALEX_PATIENT_EMAIL& | &ALEX_PASSWORD& |


  # HP-APT-04.01 | Fees | Appointment fee rules | Fee rule: STD fee
  # Precondition (Excel): patient matching No CSC/HUHC card; ACC = No. Automated on the Test_Auto_0 zero fee service, expected fee $0.
  @WEB @APPOINTMENT_FEES @APPOINTMENT_FEES_ZERO @HP_APT_04_01 @New_Happy_Path
  Scenario Template: HP-APT-04.01 - Appointment fee rule STD fee on the zero fee service

    Given the patient notes the number of records in My Payments
    And As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    When the patient books the zero fee service appointment "<Booking Data>" up to the Confirm step
    Then the Confirm step shows no fee and no payment option for "<Booking Data>"
    When the patient accepts the Terms & Conditions and confirms the booking
    Then the appointment is confirmed without a payment step
    And no new payment is recorded in My Payments
    Examples:
      | Appointment      | Booking Data                             |
      | Book Appointment | &BOOK_SERVICE_BASED_0_VISIT_APPOINTMENT& |

  # HP-APT-04.02 | Fees | Appointment fee rules | Fee rule: ACC fee
  # Precondition (Excel): patient matching ACC = Yes. Automated on the Test_Auto_0 zero fee service, expected fee $0.
  @WEB @APPOINTMENT_FEES @APPOINTMENT_FEES_ZERO @HP_APT_04_02 @New_Happy_Path
  Scenario Template: HP-APT-04.02 - Appointment fee rule ACC fee on the zero fee service

    Given the patient notes the number of records in My Payments
    And As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    When the patient books the zero fee service appointment "<Booking Data>" up to the Confirm step
    Then the Confirm step shows no fee and no payment option for "<Booking Data>"
    When the patient accepts the Terms & Conditions and confirms the booking
    Then the appointment is confirmed without a payment step
    And no new payment is recorded in My Payments
    Examples:
      | Appointment      | Booking Data                             |
      | Book Appointment | &BOOK_SERVICE_BASED_0_VISIT_APPOINTMENT& |

  # HP-APT-04.03 | Fees | Appointment fee rules | Fee rule: Nurse - ACC No
  # Precondition (Excel): patient matching Nurse provider; ACC = No. Automated on the Test_Auto_0 zero fee service, expected fee $0.
  @WEB @APPOINTMENT_FEES @APPOINTMENT_FEES_ZERO @HP_APT_04_03 @New_Happy_Path
  Scenario Template: HP-APT-04.03 - Appointment fee rule Nurse - ACC No on the zero fee service

    Given the patient notes the number of records in My Payments
    And As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    When the patient books the zero fee service appointment "<Booking Data>" up to the Confirm step
    Then the Confirm step shows no fee and no payment option for "<Booking Data>"
    When the patient accepts the Terms & Conditions and confirms the booking
    Then the appointment is confirmed without a payment step
    And no new payment is recorded in My Payments
    Examples:
      | Appointment      | Booking Data                             |
      | Book Appointment | &BOOK_SERVICE_BASED_0_VISIT_APPOINTMENT& |

  # HP-APT-04.04 | Fees | Appointment fee rules | Fee rule: Nurse - ACC Yes
  # Precondition (Excel): patient matching Nurse provider; ACC = Yes. Automated on the Test_Auto_0 zero fee service, expected fee $0.
  @WEB @APPOINTMENT_FEES @APPOINTMENT_FEES_ZERO @HP_APT_04_04 @New_Happy_Path
  Scenario Template: HP-APT-04.04 - Appointment fee rule Nurse - ACC Yes on the zero fee service

    Given the patient notes the number of records in My Payments
    And As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    When the patient books the zero fee service appointment "<Booking Data>" up to the Confirm step
    Then the Confirm step shows no fee and no payment option for "<Booking Data>"
    When the patient accepts the Terms & Conditions and confirms the booking
    Then the appointment is confirmed without a payment step
    And no new payment is recorded in My Payments
    Examples:
      | Appointment      | Booking Data                             |
      | Book Appointment | &BOOK_SERVICE_BASED_0_VISIT_APPOINTMENT& |

  # HP-APT-04.05 | Fees | Appointment fee rules | Fee rule: CSC fee
  # Precondition (Excel): patient matching Valid CSC card; ACC = No. Automated on the Test_Auto_0 zero fee service, expected fee $0.
  @WEB @APPOINTMENT_FEES @APPOINTMENT_FEES_ZERO @HP_APT_04_05 @New_Happy_Path
  Scenario Template: HP-APT-04.05 - Appointment fee rule CSC fee on the zero fee service

    Given the patient notes the number of records in My Payments
    And As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    When the patient books the zero fee service appointment "<Booking Data>" up to the Confirm step
    Then the Confirm step shows no fee and no payment option for "<Booking Data>"
    When the patient accepts the Terms & Conditions and confirms the booking
    Then the appointment is confirmed without a payment step
    And no new payment is recorded in My Payments
    Examples:
      | Appointment      | Booking Data                             |
      | Book Appointment | &BOOK_SERVICE_BASED_0_VISIT_APPOINTMENT& |

  # HP-APT-04.06 | Fees | Appointment fee rules | Fee rule: HUHC fee
  # Precondition (Excel): patient matching Valid HUHC card; ACC = No. Automated on the Test_Auto_0 zero fee service, expected fee $0.
  @WEB @APPOINTMENT_FEES @APPOINTMENT_FEES_ZERO @HP_APT_04_06 @New_Happy_Path
  Scenario Template: HP-APT-04.06 - Appointment fee rule HUHC fee on the zero fee service

    Given the patient notes the number of records in My Payments
    And As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    When the patient books the zero fee service appointment "<Booking Data>" up to the Confirm step
    Then the Confirm step shows no fee and no payment option for "<Booking Data>"
    When the patient accepts the Terms & Conditions and confirms the booking
    Then the appointment is confirmed without a payment step
    And no new payment is recorded in My Payments
    Examples:
      | Appointment      | Booking Data                             |
      | Book Appointment | &BOOK_SERVICE_BASED_0_VISIT_APPOINTMENT& |

  # HP-APT-04.07 | Fees | Appointment fee rules | Fee rule: ACC + CSC
  # Precondition (Excel): patient matching Valid CSC card; ACC = Yes. Automated on the Test_Auto_0 zero fee service, expected fee $0.
  @WEB @APPOINTMENT_FEES @APPOINTMENT_FEES_ZERO @HP_APT_04_07 @New_Happy_Path
  Scenario Template: HP-APT-04.07 - Appointment fee rule ACC + CSC on the zero fee service

    Given the patient notes the number of records in My Payments
    And As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    When the patient books the zero fee service appointment "<Booking Data>" up to the Confirm step
    Then the Confirm step shows no fee and no payment option for "<Booking Data>"
    When the patient accepts the Terms & Conditions and confirms the booking
    Then the appointment is confirmed without a payment step
    And no new payment is recorded in My Payments
    Examples:
      | Appointment      | Booking Data                             |
      | Book Appointment | &BOOK_SERVICE_BASED_0_VISIT_APPOINTMENT& |

  # HP-APT-04.08 | Fees | Appointment fee rules | Fee rule: ACC + HUHC
  # Precondition (Excel): patient matching Valid HUHC card; ACC = Yes. Automated on the Test_Auto_0 zero fee service, expected fee $0.
  @WEB @APPOINTMENT_FEES @APPOINTMENT_FEES_ZERO @HP_APT_04_08 @New_Happy_Path
  Scenario Template: HP-APT-04.08 - Appointment fee rule ACC + HUHC on the zero fee service

    Given the patient notes the number of records in My Payments
    And As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    When the patient books the zero fee service appointment "<Booking Data>" up to the Confirm step
    Then the Confirm step shows no fee and no payment option for "<Booking Data>"
    When the patient accepts the Terms & Conditions and confirms the booking
    Then the appointment is confirmed without a payment step
    And no new payment is recorded in My Payments
    Examples:
      | Appointment      | Booking Data                             |
      | Book Appointment | &BOOK_SERVICE_BASED_0_VISIT_APPOINTMENT& |

  # HP-APT-04.09 | Fees | Appointment fee rules | Fee rule: Expired CSC to STD
  # Precondition (Excel): patient matching Expired CSC card; ACC = No. Automated on the Test_Auto_0 zero fee service, expected fee $0.
  @WEB @APPOINTMENT_FEES @APPOINTMENT_FEES_ZERO @HP_APT_04_09 @New_Happy_Path
  Scenario Template: HP-APT-04.09 - Appointment fee rule Expired CSC to STD on the zero fee service

    Given the patient notes the number of records in My Payments
    And As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    When the patient books the zero fee service appointment "<Booking Data>" up to the Confirm step
    Then the Confirm step shows no fee and no payment option for "<Booking Data>"
    When the patient accepts the Terms & Conditions and confirms the booking
    Then the appointment is confirmed without a payment step
    And no new payment is recorded in My Payments
    Examples:
      | Appointment      | Booking Data                             |
      | Book Appointment | &BOOK_SERVICE_BASED_0_VISIT_APPOINTMENT& |

  # HP-APT-04.10 | Fees | Appointment fee rules | Fee rule: Expired HUHC to STD
  # Precondition (Excel): patient matching Expired HUHC card; ACC = No. Automated on the Test_Auto_0 zero fee service, expected fee $0.
  @WEB @APPOINTMENT_FEES @APPOINTMENT_FEES_ZERO @HP_APT_04_10 @New_Happy_Path
  Scenario Template: HP-APT-04.10 - Appointment fee rule Expired HUHC to STD on the zero fee service

    Given the patient notes the number of records in My Payments
    And As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    When the patient books the zero fee service appointment "<Booking Data>" up to the Confirm step
    Then the Confirm step shows no fee and no payment option for "<Booking Data>"
    When the patient accepts the Terms & Conditions and confirms the booking
    Then the appointment is confirmed without a payment step
    And no new payment is recorded in My Payments
    Examples:
      | Appointment      | Booking Data                             |
      | Book Appointment | &BOOK_SERVICE_BASED_0_VISIT_APPOINTMENT& |
