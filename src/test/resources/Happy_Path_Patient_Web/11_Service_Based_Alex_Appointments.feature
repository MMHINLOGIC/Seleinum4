Feature: Service_Based_Alex_Appointments

  @WEB @Mobile @SERVICE_BASED_ALEX_APPOINTMENTS  @New_Happy_Path
  Scenario Template: Changing machines timezone

    Given I change Windows "<TimeZone>"

    Examples:
      | TimeZone                  |
      | New Zealand Standard Time |

  @WEB @SERVICE_BASED_ALEX_APPOINTMENTS  @New_Happy_Path @Provider
  Scenario Template: Alex Provider Login - Service_Based_Alex_Appointments Module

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

  @WEB @Mobile @SERVICE_BASED_ALEX_APPOINTMENTS  @New_Happy_Path
  Scenario Template: User Successfully logs in to the MMH Portal - Service_Based_Alex_Appointments Module

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address        | Password        |
      | &ALEX_PATIENT_EMAIL& | &ALEX_PASSWORD& |

  @WEB @Mobile @SERVICE_BASED_ALEX_APPOINTMENTS  @New_Happy_Path
  Scenario Template: Prep- Canceling all the appointments

    Given As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" Future Appointments page
    And I canceling all the available appointments

    Examples:
      | Appointment           |
      | Upcoming Appointments |

  @WEB @Mobile @SERVICE_BASED_ALEX_APPOINTMENTS  @New_Happy_Path @HP-APT-05.08 @HP-APT-06.01 @HP-APT-06.05

  Scenario Template: S1 - Patient Booking Appointment - Visit Appointment - Service_Based_Alex_Appointments Module

    Given As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    When the patient books the service based ALEX appointment "<Appointment_Details>" up to the Confirm step
    Then the Confirm step shows the appointment details "<Details_For_Appointment>"
    And I accept the terms & conditions and confirm my Alex Appointment booking
    And the booked appointment is listed under the future tab "<Appointment_Summary>"
#    And I logout from the application

    Examples:
      | Appointment      | Appointment_Details                              | Details_For_Appointment          | Appointment_Summary              | Future_Date   |
      | Book Appointment | &BOOK_SERVICE_BASED_ALEX_SLOT_VISIT_APPOINTMENT& | &SB_ALEX_VIDEO_APPOINTMENT_DETAILS& | &SB_ALEX_VISIT_APPOINTMENT_SUMMARY& | &FUTURE_DATE& |

  @WEB @Mobile @SERVICE_BASED_ALEX_APPOINTMENTS  @New_Happy_Path @HP-APT-06.02 @HP-APT-06.06
  Scenario Template: S2 - Patient Booking Appointment - Video Appointment - Service_Based_Alex_Appointments Module

    Given As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    When the patient books the service based ALEX appointment "<Appointment_Details>" up to the Confirm step
    Then the Confirm step shows the appointment details "<Details_For_Appointment>"
    And I accept the terms & conditions and confirm my Alex Appointment booking
    And the booked appointment is listed under the future tab "<Appointment_Summary>"

    Examples:
      | Appointment      | Appointment_Details                    | Details_For_Appointment          | Appointment_Summary              | Future_Date   |
      | Book Appointment | &BOOK_SERVICE_BASED_VIDEO_APPOINTMENT& | &SB_ALEX_VIDEO_APPOINTMENT_DETAILS& | &SB_ALEX_VIDEO_APPOINTMENT_SUMMARY& | &FUTURE_DATE& |


  @WEB @Mobile @SERVICE_BASED_ALEX_APPOINTMENTS  @New_Happy_Path @HP-APT-06.03 @HP-APT-06.07
  Scenario Template: S3 - Patient Booking Appointment - Phone Appointment - Service_Based_Alex_Appointments Module

    Given As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    When the patient books the service based ALEX appointment "<Appointment_Details>" up to the Confirm step
    Then the Confirm step shows the appointment details "<Details_For_Appointment>"
    And I accept the terms & conditions and confirm my Alex Appointment booking
    And the booked appointment is listed under the future tab "<Appointment_Summary>"


    Examples:
      | Appointment      | Appointment_Details                    | Details_For_Appointment          | Appointment_Summary              | Future_Date   |
      | Book Appointment | &BOOK_SERVICE_BASED_PHONE_APPOINTMENT& | &SB_ALEX_PHONE_APPOINTMENT_DETAILS& | &SB_ALEX_PHONE_APPOINTMENT_SUMMARY& | &FUTURE_DATE& |


  @WEB @Mobile @SERVICE_BASED_ALEX_APPOINTMENTS  @New_Happy_Path @HP-APT-05.11 @HP-APT-06.09
  Scenario Template: S4 - Patient Booking Appointment - Using Card Payment - Service_Based_Alex_Appointments Module

    Given As a user I am on HomePage
    And I navigate to the "<Appointment>" page
    When the patient books the service based ALEX appointment "<Appointment_Details>" up to the Confirm step
    Then the Confirm step shows the appointment details "<Details_For_Appointment>"
    And I accept the terms & conditions and confirm my Alex booking using Pay Now



    Examples:
      | Appointment      | Appointment_Details                              | Details_For_Appointment          | Appointment_Summary              | Future_Date   |
      | Book Appointment | &BOOK_SERVICE_BASED_ALEX_SLOT_VISIT_APPOINTMENT& | &SB_ALEX_VIDEO_APPOINTMENT_DETAILS& | &SB_ALEX_VISIT_APPOINTMENT_SUMMARY& | &FUTURE_DATE& |

  @WEB @Mobile @SERVICE_BASED_ALEX_APPOINTMENTS  @New_Happy_Path @HP-APT-05.11 @HP-APT-06.09
  Scenario Template: S5 - Patient Booking Appointment - Using Card Payment - Service_Based_Alex_Appointments Module

    And I accept the Alex payment dialog and see the payment page
    When I enter the card details and confirm payment "<Payment_Details>"
    And I click Next on the approved payment
    Then I should see online payment has been processed successfully with appointment details
    And the booked appointment is listed under the future tab "<Appointment_Summary>"

    Examples:
      | Payment_Details | Appointment_Summary              |
      | &CARD_DETAILS&  | &SB_ALEX_VISIT_APPOINTMENT_SUMMARY& |

  @WEB @Mobile @SERVICE_BASED_ALEX_APPOINTMENTS  @New_Happy_Path @HP-APT-06.08
  Scenario Template: HP-APT-06.08 - Patient Booking Appointment - By Location - Category & service - Service_Based_Alex_Appointments Module

    Given As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    When the patient books the service based ALEX appointment "<Appointment_Details>" up to the Confirm step
    Then the Confirm step shows the appointment details "<Details_For_Appointment>"
    And I accept the terms & conditions and confirm my Alex Appointment booking
    And the booked appointment is listed under the future tab "<Appointment_Summary>"

    Examples:
      | Appointment      | Appointment_Details                                | Details_For_Appointment             | Appointment_Summary                 | Future_Date   |
      | Book Appointment | &BOOK_SERVICE_BASED_VISIT_APPOINTMENT_BY_LOCATION& | &SB_ALEX_VIDEO_APPOINTMENT_DETAILS& | &SB_ALEX_VISIT_APPOINTMENT_SUMMARY& | &FUTURE_DATE& |

  @WEB @Mobile @SERVICE_BASED_ALEX_APPOINTMENTS  @New_Happy_Path @HP-APT-06.10
  Scenario Template: HP-APT-06.10 - Patient Booking Appointment - My Usual Provider - Pay Now with Account to Account - Service_Based_Alex_Appointments Module

    Given As a user I am on HomePage
    And I navigate to the "<Appointment>" page
    When the patient books the service based ALEX appointment "<Appointment_Details>" up to the Confirm step
    Then the Confirm step shows the appointment details "<Details_For_Appointment>"
    And I accept the terms & conditions and confirm my Alex booking using Pay Now
    And I accept the Alex payment dialog and see the payment page
    When I enter the Account details on the Payment Page "<Payment_Details>"
    Then I should see online payment has been processed successfully with appointment details
    And the booked appointment is listed under the future tab "<Appointment_Summary>"

    Examples:
      | Appointment      | Appointment_Details                              | Details_For_Appointment             | Payment_Details      | Appointment_Summary                 | Future_Date   |
      | Book Appointment | &BOOK_SERVICE_BASED_ALEX_SLOT_VISIT_APPOINTMENT& | &SB_ALEX_VIDEO_APPOINTMENT_DETAILS& | &ACCOUNT TO ACCOUNT& | &SB_ALEX_VISIT_APPOINTMENT_SUMMARY& | &FUTURE_DATE& |

  # ---------- Slot-based service (HP-APT-06.05 to 06.08) ----------
  # Booking data (';'): centre;appointment for;reason;find option;category;service;location;provider;date token;appointment type;additional requirement[;contact number]
  # The slot duration (Slot-based) is checked on the Confirm step through the Details data (4th item, e.g. "15 minutes").
  @WEB @Mobile @SERVICE_BASED_ALEX_APPOINTMENTS  @New_Happy_Path @HP-APT-06.05
  Scenario Template: HP-APT-06.05 - Patient Booking Appointment - Slot-based - My Usual Provider - Favourite service - Service_Based_Alex_Appointments Module

    Given As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    When the patient books the service based ALEX appointment "<Appointment_Details>" up to the Confirm step
    Then the Confirm step shows the appointment details "<Details_For_Appointment>"
    And I accept the terms & conditions and confirm my Alex Appointment booking
    And the booked appointment is listed under the future tab "<Appointment_Summary>"

    Examples:
      | Appointment      | Appointment_Details                            | Details_For_Appointment       | Appointment_Summary                  |
      | Book Appointment | &SB_SLOT_USUAL_PROVIDER_FAVOURITE_APPOINTMENT& | &SB_SLOT_APPOINTMENT_DETAILS& | &SB_SLOT_USUAL_PROVIDER_SUMMARY& |

  @WEB @Mobile @SERVICE_BASED_ALEX_APPOINTMENTS  @New_Happy_Path @HP-APT-06.06
  Scenario Template: HP-APT-06.06 - Patient Booking Appointment - Slot-based - By Provider - Category & service - Location follows provider - Service_Based_Alex_Appointments Module

    Given As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    And the patient checks the location follows the selected provider "<Provider_Location_Check>" for the service based ALEX appointment "<Appointment_Details>"
    And I navigate to the "<Appointment>" page
    When the patient books the service based ALEX appointment "<Appointment_Details>" up to the Confirm step
    Then the Confirm step shows the appointment details "<Details_For_Appointment>"
    And I accept the terms & conditions and confirm my Alex Appointment booking
    And the booked appointment is listed under the future tab "<Appointment_Summary>"

    Examples:
      | Appointment      | Appointment_Details                     | Provider_Location_Check          | Details_For_Appointment       | Appointment_Summary            |
      | Book Appointment | &SB_SLOT_BY_PROVIDER_CATEGORY_SERVICE& | &SB_SLOT_PROVIDER_LOCATION_CHECK& | &SB_SLOT_APPOINTMENT_DETAILS& | &SB_SLOT_BY_PROVIDER_SUMMARY& |

  @WEB @Mobile @SERVICE_BASED_ALEX_APPOINTMENTS  @New_Happy_Path @HP-APT-06.07
  Scenario Template: HP-APT-06.07 - Patient Booking Appointment - Slot-based - By Earliest Available - Service without category - Service_Based_Alex_Appointments Module

    Given As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    When the patient books the service based ALEX appointment "<Appointment_Details>" up to the Confirm step
    Then the Confirm step shows the appointment details "<Details_For_Appointment>"
    And I accept the terms & conditions and confirm my Alex Appointment booking
    And the booked appointment is listed under the future tab "<Appointment_Summary>"

    Examples:
      | Appointment      | Appointment_Details                          | Details_For_Appointment       | Appointment_Summary           |
      | Book Appointment | &SB_SLOT_EARLIEST_SERVICE_NO_CATEGORY& | &SB_SLOT_APPOINTMENT_DETAILS& | &SB_SLOT_EARLIEST_SUMMARY& |

  @WEB @Mobile @SERVICE_BASED_ALEX_APPOINTMENTS  @New_Happy_Path @HP-APT-06.08
  Scenario Template: HP-APT-06.08 - Patient Booking Appointment - Slot-based - By Location - Category & service - Providers listed per location - Service_Based_Alex_Appointments Module

    Given As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    And the patient checks only the providers mapped to each location are listed "<Location_Provider_Check>" for the service based ALEX appointment "<Appointment_Details>"
    And I navigate to the "<Appointment>" page
    When the patient books the service based ALEX appointment "<Appointment_Details>" up to the Confirm step
    Then the Confirm step shows the appointment details "<Details_For_Appointment>"
    And I accept the terms & conditions and confirm my Alex Appointment booking
    And the booked appointment is listed under the future tab "<Appointment_Summary>"

    Examples:
      | Appointment      | Appointment_Details                     | Location_Provider_Check           | Details_For_Appointment       | Appointment_Summary            |
      | Book Appointment | &SB_SLOT_BY_LOCATION_CATEGORY_SERVICE& | &SB_SLOT_LOCATION_PROVIDER_CHECK& | &SB_SLOT_APPOINTMENT_DETAILS& | &SB_SLOT_BY_LOCATION_SUMMARY& |

  @WEB @Mobile @SERVICE_BASED_ALEX_APPOINTMENTS  @New_Happy_Path
  Scenario Template: S1 - Patient Booking Appointment - Visit Appointment - CSC Card - Service_Based_Alex_Appointments Module

    Given As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    When the patient books the service based ALEX appointment "<Appointment_Details>" up to the Confirm step
    Then the Confirm step shows the appointment details "<Details_For_Appointment>"
    And I accept the terms & conditions and confirm my Alex Appointment booking
    And the booked appointment is listed under the future tab "<Appointment_Summary>"
#    And I logout from the application

    Examples:
      | Appointment      | Appointment_Details                              | Details_For_Appointment          | Appointment_Summary              | Future_Date   |
      | Book Appointment | &BOOK_SERVICE_BASED_ALEX_SLOT_VISIT_APPOINTMENT& | &SB_ALEX_VIDEO_APPOINTMENT_DETAILS& | &SB_ALEX_VISIT_APPOINTMENT_SUMMARY& | &FUTURE_DATE& |


  @WEB @Mobile @SERVICE_BASED_ALEX_APPOINTMENTS  @New_Happy_Path @HP-APT-13.03
  Scenario Template: S6 - Patient Cancel Appointment - Service_Based_Alex_Appointments Module

    And I navigate to the "<Appointment>" Future Appointments page
    And I click cancel button for the appointment booked in this run "<Appointment_Cancel_Button>"
    And I enter reason to cancel appointment
    When I click cancel your appointment button
    Then I should see the appointment booked in this run cancelled "<Appointment_After_Cancel>"

    Examples:
      | Appointment           | Appointment_Cancel_Button        | Appointment_After_Cancel              |
      | Upcoming Appointments | &SB_ALEX_APPOINTMENT_DETAILS_FOR_CANCEL& | &SB_ALEX_APPOINTMENT_DETAILS_AFTER_CANCELLED& |

  # HUSC Card: taken out of @New_Happy_Path until an ALEX (Rainbow Medical Centre) patient with a HUSC card is set in EMAIL_HUHC_CARD.
  # The current HUSC patient is registered at Automation1_HC1 (old booking page), not the service-based ALEX flow.
  @WEB @Mobile @SERVICE_BASED_ALEX_APPOINTMENTS
  Scenario Template: User Successfully logs in to the MMH Portal - Service_Based_Alex_Appointments Module

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address     | Password   |
      | &EMAIL_HUHC_CARD& | &PASSWORD& |

  @WEB @Mobile @SERVICE_BASED_ALEX_APPOINTMENTS
  Scenario Template: S1 - Patient Booking Appointment - Visit Appointment - HUSC Card - Service_Based_Alex_Appointments Module

    Given As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    When the patient books the service based ALEX appointment "<Appointment_Details>" up to the Confirm step
    Then the Confirm step shows the appointment details "<Details_For_Appointment>"
    And I accept the terms & conditions and confirm my Alex Appointment booking
    And the booked appointment is listed under the future tab "<Appointment_Summary>"
#    And I logout from the application

    Examples:
      | Appointment      | Appointment_Details                              | Details_For_Appointment          | Appointment_Summary              | Future_Date   |
      | Book Appointment | &BOOK_SERVICE_BASED_ALEX_SLOT_VISIT_APPOINTMENT& | &SB_ALEX_VIDEO_APPOINTMENT_DETAILS& | &SB_ALEX_VISIT_APPOINTMENT_SUMMARY& | &FUTURE_DATE& |

  # ---------- ALEX V3 booking Rule B - Visit (HP-APT-05.05 to 05.07) ----------
  # Kept last: logs in as the patient of the ALEX V3 practice on booking Rule B (ALEX_RULE_B_PATIENT_EMAIL),
  # so the scenarios above keep running as ALEX_PATIENT_EMAIL.
  # Booking data uses the same order as the Rule A scenarios in 10_Alex_Appointments.feature, with In-person as the type.
  @WEB @Mobile @SERVICE_BASED_ALEX_APPOINTMENTS  @New_Happy_Path @ALEX_RULE_B
  Scenario Template: User Successfully logs in to the MMH Portal - ALEX V3 Rule B practice patient - Service_Based_Alex_Appointments Module

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address               | Password                       |
      | &ALEX_RULE_B_PATIENT_EMAIL& | &ALEX_RULE_B_PATIENT_PASSWORD& |

  @WEB @Mobile @SERVICE_BASED_ALEX_APPOINTMENTS  @New_Happy_Path @ALEX_RULE_B @HP-APT-05.05
  Scenario Template: HP-APT-05.05 - Patient Booking Appointment - ALEX V3 Rule B - By Usual Doctor - Visit - Service_Based_Alex_Appointments Module

    Given As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    And I enter the Alex visit appointment details click My usual Doctor Flow "<Appointment_Details>"
    When I click confirm button
    Then I should see details of created Alex appointment "<Details_For_Appointment>" "<Future_Date>"
    And I accept the terms & conditions and confirm my Alex Appointment booking
    And I should see booked Flexible Slot appointment displayed under the future tab "<Appointment_Summary>"

    Examples:
      | Appointment      | Appointment_Details                     | Details_For_Appointment              | Appointment_Summary                         | Future_Date   |
      | Book Appointment | &ALEX_RULE_B_USUAL_DOCTOR_VISIT_APPOINTMENT& | &ALEX_RULE_B_VISIT_APPOINTMENT_DETAILS& | &ALEX_RULE_B_USUAL_DOCTOR_VISIT_SUMMARY& | &FUTURE_DATE& |

  @WEB @Mobile @SERVICE_BASED_ALEX_APPOINTMENTS  @New_Happy_Path @ALEX_RULE_B @HP-APT-05.06
  Scenario Template: HP-APT-05.06 - Patient Booking Appointment - ALEX V3 Rule B - By Provider - Visit - Service_Based_Alex_Appointments Module

    Given As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    And I enter the Alex video appointment details click By Doctor flow "<Appointment_Details>"
    When I click confirm button "<Appointment_Details>"
    Then I should see details of created Alex appointment "<Details_For_Appointment>" "<Future_Date>"
    And I accept the terms & conditions and confirm my Alex Appointment booking
    And I should see booked Flexible Slot appointment displayed under the future tab "<Appointment_Summary>"

    Examples:
      | Appointment      | Appointment_Details                       | Details_For_Appointment                 | Appointment_Summary                    | Future_Date   |
      | Book Appointment | &ALEX_RULE_B_BY_PROVIDER_VISIT_APPOINTMENT& | &ALEX_RULE_B_VISIT_APPOINTMENT_DETAILS& | &ALEX_RULE_B_BY_PROVIDER_VISIT_SUMMARY& | &FUTURE_DATE& |

  @WEB @Mobile @SERVICE_BASED_ALEX_APPOINTMENTS  @New_Happy_Path @ALEX_RULE_B @HP-APT-05.07
  Scenario Template: HP-APT-05.07 - Patient Booking Appointment - ALEX V3 Rule B - By Earliest Available - Visit - Service_Based_Alex_Appointments Module

    Given As a user I am on Patient HomePage
    And I navigate to the "<Appointment>" page
    And I enter the Alex phone appointment details click By earliest available flow "<Appointment_Details>"
    When I click Book button "<Appointment_Details>"
    Then I should see details of created Alex appointment "<Details_For_Appointment>" "<Future_Date>"
    And I accept the terms & conditions and confirm my Alex Appointment booking
    And I should see booked Flexible Slot appointment displayed under the future tab "<Appointment_Summary>"

    Examples:
      | Appointment      | Appointment_Details                     | Details_For_Appointment                 | Appointment_Summary                  | Future_Date   |
      | Book Appointment | &ALEX_RULE_B_EARLIEST_VISIT_APPOINTMENT& | &ALEX_RULE_B_VISIT_APPOINTMENT_DETAILS& | &ALEX_RULE_B_EARLIEST_VISIT_SUMMARY& | &FUTURE_DATE& |
