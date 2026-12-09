Feature: Appointment Fees


  @WEB @SERVICE_BASED_ALEX_APPOINTMENTS_FEES_ZERO  @New_Happy_Path
  Scenario Template: Alex Provider Login - Appointment Fees Module

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When the ALEX provider clicks Sign In and enters the verification code "<OTP>"
    Then the provider Dashboard page is displayed
    When the provider clicks Setup Modules and Appointments
    Then the Appointment Settings page is displayed
    When the provider clicks Edit on Appointment Settings
    And the provider selects the health centre in "<Settings>"
    Then the toggle in "<Settings>" is enabled, turning it on and saving when it is off
    And the provider clicks Dashboard and the Dashboard page is displayed
    And the ALEX provider signs out

    Examples:
      | Email Address         | Password                 | OTP                 | Settings                                  |
      | &ALEX_PROVIDER_EMAIL& | &ALEX_PROVIDER_PASSWORD& | &ALEX_PROVIDER_OTP& | &ALEX_SERVICE_BASED_APPOINTMENT_SETTINGS& |

  @WEB  @SERVICE_BASED_ALEX_APPOINTMENTS_FEES_ZERO  @New_Happy_Path @Login
  Scenario Template: User Successfully logs in to the MMH Portal - Appointment Fees Module

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address        | Password        |
      | &ALEX_PATIENT_EMAIL& | &ALEX_PASSWORD& |



  @WEB  @SERVICE_BASED_ALEX_APPOINTMENTS_FEES_ZERO @New_Happy_Path
  Scenario Template: Prep- Canceling all the appointments - Appointment Fees Module

    Given As a user I am on HomePage
    And I navigate to the "<Appointment>" Future Appointments page
    And I canceling all the available appointments

    Examples:
      | Appointment           |
      | Upcoming Appointments |


  # HP-APT-04.01 | Fees | Appointment fee rules | Fee rule: STD fee
  # Precondition (Excel): patient matching No CSC/HUHC card; ACC = No. Automated on the Test_Auto_0 zero fee service, expected fee $0.
  @WEB  @SERVICE_BASED_ALEX_APPOINTMENTS_FEES_ZERO  @New_Happy_Path @Login @HP-APT-03 @HP-APT-04.01
  Scenario Template: HP-APT-04.01 - Appointment fee rule STD fee on the zero fee service - Appointment Fees Module

    Given the patient notes the number of records in My Payments
    And As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    When the patient books the zero fee service appointment "<Booking Data>" on "<Booking Date>" up to the Confirm step
    Then the Confirm step shows no fee and no payment option for "<Booking Data>"
    When the patient accepts the Terms & Conditions and confirms the booking
    Then the appointment is confirmed without a payment step
    And no new payment is recorded in My Payments
    Examples:
      | Appointment      | Booking Data                             | Booking Date |
      | Book Appointment | &BOOK_SERVICE_BASED_0_VISIT_APPOINTMENT& | PLUS04       |

  # HP-APT-04.02 | Fees | Appointment fee rules | Fee rule: ACC fee
  # Precondition (Excel): patient matching ACC = Yes. Automated on the Test_Auto_0 zero fee service, expected fee $0.
  @WEB  @SERVICE_BASED_ALEX_APPOINTMENTS_FEES_ZERO  @New_Happy_Path @HP-APT-03 @HP-APT-04.02
  Scenario Template: HP-APT-04.02 - Appointment fee rule ACC fee on the zero fee service - Appointment Fees Module

    Given the patient notes the number of records in My Payments
    And As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    When the patient books the zero fee service appointment "<Booking Data>" on "<Booking Date>" up to the Confirm step
    Then the Confirm step shows no fee and no payment option for "<Booking Data>"
    When the patient accepts the Terms & Conditions and confirms the booking
    Then the appointment is confirmed without a payment step
    And no new payment is recorded in My Payments
    Examples:
      | Appointment      | Booking Data                             | Booking Date |
      | Book Appointment | &BOOK_SERVICE_BASED_0_VIDEO_APPOINTMENT& | PLUS05       |

  # HP-APT-04.03 | Fees | Appointment fee rules | Fee rule: Nurse - ACC No
  # Precondition (Excel): patient matching Nurse provider; ACC = No. Automated on the Test_Auto_0 zero fee service, expected fee $0.
  @WEB  @SERVICE_BASED_ALEX_APPOINTMENTS_FEES_ZERO  @New_Happy_Path @HP-APT-03 @HP-APT-04.03
  Scenario Template: HP-APT-04.03 - Appointment fee rule Nurse - ACC No on the zero fee service - Appointment Fees Module

    Given the patient notes the number of records in My Payments
    And As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    When the patient books the zero fee service appointment "<Booking Data>" on "<Booking Date>" up to the Confirm step
    Then the Confirm step shows no fee and no payment option for "<Booking Data>"
    When the patient accepts the Terms & Conditions and confirms the booking
    Then the appointment is confirmed without a payment step
    And no new payment is recorded in My Payments
    Examples:
      | Appointment      | Booking Data                             | Booking Date |
      | Book Appointment | &BOOK_SERVICE_BASED_0_PHONE_APPOINTMENT& | TODAY        |

  # HP-APT-04.04 | Fees | Appointment fee rules | Fee rule: Nurse - ACC Yes
  # Precondition (Excel): patient matching Nurse provider; ACC = Yes. Automated on the Test_Auto_0 zero fee service, expected fee $0.
  @WEB  @SERVICE_BASED_ALEX_APPOINTMENTS_FEES_ZERO  @New_Happy_Path @HP-APT-04.04 @HP-APT-05.10 @HP-APT-06.04
  Scenario Template: HP-APT-04.04 - Appointment fee rule Nurse - ACC Yes on the zero fee service - Appointment Fees Module

    Given the patient notes the number of records in My Payments
    And As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    When the patient books the zero fee service appointment "<Booking Data>" on "<Booking Date>" up to the Confirm step
    Then the Confirm step shows no fee and no payment option for "<Booking Data>"
    When the patient accepts the Terms & Conditions and confirms the booking
    Then the appointment is confirmed without a payment step
    And no new payment is recorded in My Payments
    Examples:
      | Appointment      | Booking Data                                         | Booking Date |
      | Book Appointment | &BOOK_SERVICE_BASED_0_VISIT_APPOINTMENT_BY_LOCATION& | PLUS06       |

  # HP-APT-04.05 | Fees | Appointment fee rules | Fee rule: CSC fee
  # Precondition (Excel): patient matching Valid CSC card; ACC = No. Automated on the Test_Auto_0 zero fee service, expected fee $0.
  @WEB  @SERVICE_BASED_ALEX_APPOINTMENTS_FEES_ZERO  @New_Happy_Path @HP-APT-04.05
  Scenario Template: HP-APT-04.05 - Appointment fee rule CSC fee on the zero fee service - Appointment Fees Module

    Given the patient notes the number of records in My Payments
    And As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    When the patient books the zero fee service appointment "<Booking Data>" on "<Booking Date>" up to the Confirm step
    Then the Confirm step shows no fee and no payment option for "<Booking Data>"
    When the patient accepts the Terms & Conditions and confirms the booking
    Then the appointment is confirmed without a payment step
    And no new payment is recorded in My Payments
    Examples:
      | Appointment      | Booking Data                             | Booking Date |
      | Book Appointment | &BOOK_SERVICE_BASED_0_VISIT_APPOINTMENT& | PLUS07       |

  # HP-APT-04.06 | Fees | Appointment fee rules | Fee rule: HUHC fee
  # Precondition (Excel): patient matching Valid HUHC card; ACC = No. Automated on the Test_Auto_0 zero fee service, expected fee $0.
  @WEB  @SERVICE_BASED_ALEX_APPOINTMENTS_FEES_ZERO  @New_Happy_Path @HP-APT-04.06
  Scenario Template: HP-APT-04.06 - Appointment fee rule HUHC fee on the zero fee service - Appointment Fees Module

    Given the patient notes the number of records in My Payments
    And As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    When the patient books the zero fee service appointment "<Booking Data>" on "<Booking Date>" up to the Confirm step
    Then the Confirm step shows no fee and no payment option for "<Booking Data>"
    When the patient accepts the Terms & Conditions and confirms the booking
    Then the appointment is confirmed without a payment step
    And no new payment is recorded in My Payments
    Examples:
      | Appointment      | Booking Data                             | Booking Date |
      | Book Appointment | &BOOK_SERVICE_BASED_0_VISIT_APPOINTMENT& | PLUS08       |

  # HP-APT-04.07 | Fees | Appointment fee rules | Fee rule: ACC + CSC
  # Precondition (Excel): patient matching Valid CSC card; ACC = Yes. Automated on the Test_Auto_0 zero fee service, expected fee $0.
  @WEB  @SERVICE_BASED_ALEX_APPOINTMENTS_FEES_ZERO  @New_Happy_Path @HP-APT-04.07
  Scenario Template: HP-APT-04.07 - Appointment fee rule ACC + CSC on the zero fee service - Appointment Fees Module

    Given the patient notes the number of records in My Payments
    And As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    When the patient books the zero fee service appointment "<Booking Data>" on "<Booking Date>" up to the Confirm step
    Then the Confirm step shows no fee and no payment option for "<Booking Data>"
    When the patient accepts the Terms & Conditions and confirms the booking
    Then the appointment is confirmed without a payment step
    And no new payment is recorded in My Payments
    Examples:
      | Appointment      | Booking Data                             | Booking Date |
      | Book Appointment | &BOOK_SERVICE_BASED_0_VISIT_APPOINTMENT& | PLUS09       |

  # HP-APT-04.08 | Fees | Appointment fee rules | Fee rule: ACC + HUHC
  # Precondition (Excel): patient matching Valid HUHC card; ACC = Yes. Automated on the Test_Auto_0 zero fee service, expected fee $0.
  @WEB  @SERVICE_BASED_ALEX_APPOINTMENTS_FEES_ZERO  @New_Happy_Path @HP-APT-04.08
  Scenario Template: HP-APT-04.08 - Appointment fee rule ACC + HUHC on the zero fee service - Appointment Fees Module

    Given the patient notes the number of records in My Payments
    And As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    When the patient books the zero fee service appointment "<Booking Data>" on "<Booking Date>" up to the Confirm step
    Then the Confirm step shows no fee and no payment option for "<Booking Data>"
    When the patient accepts the Terms & Conditions and confirms the booking
    Then the appointment is confirmed without a payment step
    And no new payment is recorded in My Payments
    Examples:
      | Appointment      | Booking Data                             | Booking Date |
      | Book Appointment | &BOOK_SERVICE_BASED_0_VISIT_APPOINTMENT& | PLUS10       |

  # HP-APT-04.09 | Fees | Appointment fee rules | Fee rule: Expired CSC to STD
  # Precondition (Excel): patient matching Expired CSC card; ACC = No. Automated on the Test_Auto_0 zero fee service, expected fee $0.
  @WEB  @SERVICE_BASED_ALEX_APPOINTMENTS_FEES_ZERO  @New_Happy_Path @HP-APT-04.09
  Scenario Template: HP-APT-04.09 - Appointment fee rule Expired CSC to STD on the zero fee service - Appointment Fees Module

    Given the patient notes the number of records in My Payments
    And As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    When the patient books the zero fee service appointment "<Booking Data>" on "<Booking Date>" up to the Confirm step
    Then the Confirm step shows no fee and no payment option for "<Booking Data>"
    When the patient accepts the Terms & Conditions and confirms the booking
    Then the appointment is confirmed without a payment step
    And no new payment is recorded in My Payments
    Examples:
      | Appointment      | Booking Data                             | Booking Date |
      | Book Appointment | &BOOK_SERVICE_BASED_0_VISIT_APPOINTMENT& | PLUS11       |

  # HP-APT-04.10 | Fees | Appointment fee rules | Fee rule: Expired HUHC to STD
  # Precondition (Excel): patient matching Expired HUHC card; ACC = No. Automated on the Test_Auto_0 zero fee service, expected fee $0.
  @WEB  @SERVICE_BASED_ALEX_APPOINTMENTS_FEES_ZERO  @New_Happy_Path @HP-APT-04.10
  Scenario Template: HP-APT-04.10 - Appointment fee rule Expired HUHC to STD on the zero fee service - Appointment Fees Module

    Given the patient notes the number of records in My Payments
    And As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    When the patient books the zero fee service appointment "<Booking Data>" on "<Booking Date>" up to the Confirm step
    Then the Confirm step shows no fee and no payment option for "<Booking Data>"
    When the patient accepts the Terms & Conditions and confirms the booking
    Then the appointment is confirmed without a payment step
    And no new payment is recorded in My Payments
    Examples:
      | Appointment      | Booking Data                             | Booking Date |
      | Book Appointment | &BOOK_SERVICE_BASED_0_VISIT_APPOINTMENT& | PLUS12       |
