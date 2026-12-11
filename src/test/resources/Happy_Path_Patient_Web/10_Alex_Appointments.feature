Feature: Alex_Appointments

  @WEB @Mobile @ALEX_APPOINTMENTS  @New_Happy_Path
  Scenario Template: Changing machines timezone

    Given I change Windows "<TimeZone>"

    Examples:
      | TimeZone                  |
      | New Zealand Standard Time |

  @WEB @Mobile @ALEX_APPOINTMENTS  @New_Happy_Path
  Scenario Template: User Successfully logs in to the MMH Portal - Alex Appointments Module

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address        | Password        |
      | &ALEX_PATIENT_EMAIL& | &ALEX_PASSWORD& |

  @WEB @Mobile @ALEX_APPOINTMENTS  @New_Happy_Path
  Scenario Template: Prep- Canceling all the appointments - Alex Appointments Module

    Given As a user I am on the Alex Patient HomePage
    And I navigate to the Alex "<Appointment>" Future Appointments page
    And I canceling all the available appointments

    Examples:
      | Appointment           |
      | Upcoming Appointments |

  @WEB @Mobile @ALEX_APPOINTMENTS  @New_Happy_Path @HP-APT-05.01 @HP-APT-05.05
  Scenario Template: S1 - Patient Booking Appointment - Visit Appointment - Alex Appointments Module

    Given As a user I am on the Alex Patient HomePage
    And I navigate to the Alex "<Appointment>" page
    And I enter the Alex visit appointment details click My usual provider flow "<Appointment_Details>"
    When I click Continue on the Alex Date & Time step
    Then I should see details of the Alex appointment on the Confirm step "<Details_For_Appointment>" "<Future_Date>"
    And I accept the terms & conditions and confirm my Alex Appointment booking
    And I should see booked Flexible Slot appointment displayed under the future tab "<Appointment_Summary>"
#    And I logout from the application

    Examples:
      | Appointment      | Appointment_Details                    | Details_For_Appointment          | Appointment_Summary              | Future_Date   |
      | Book Appointment | &BOOK_FLEXIBLE_SLOT_VISIT_APPOINTMENT& | &ALEX_VISIT_APPOINTMENT_DETAILS& | &ALEX_VISIT_APPOINTMENT_SUMMARY& | &FUTURE_DATE& |

  @WEB @Mobile @ALEX_APPOINTMENTS  @New_Happy_Path @HP-APT-05.02 @HP-APT-07 @HP-APT-05.06
  Scenario Template: S2 - Patient Booking Appointment - Video Appointment - Alex Appointments Module

    Given As a user I am on the Alex Patient HomePage
    And I navigate to the Alex "<Appointment>" page
    And I enter the Alex video appointment details click By Provider flow "<Appointment_Details>"
    When I click Continue on the Alex Date & Time step for a video appointment "<Appointment_Details>"
    Then I should see details of the Alex appointment on the Confirm step "<Details_For_Appointment>" "<Future_Date>"
    And I accept the terms & conditions and confirm my Alex Appointment booking
    And I should see booked Flexible Slot appointment displayed under the future tab "<Appointment_Summary>"

    Examples:
      | Appointment      | Appointment_Details                    | Details_For_Appointment          | Appointment_Summary              | Future_Date   |
      | Book Appointment | &BOOK_FLEXIBLE_SLOT_VIDEO_APPOINTMENT& | &ALEX_VIDEO_APPOINTMENT_DETAILS& | &ALEX_VIDEO_APPOINTMENT_SUMMARY& | &FUTURE_DATE& |


  @WEB @Mobile @ALEX_APPOINTMENTS  @New_Happy_Path @HP-APT-05.03 @HP-APT-05.09 @HP-APT-05.07
  Scenario Template: S3 - Patient Booking Appointment - Phone Appointment - Alex Appointments Module

    Given As a user I am on the Alex Patient HomePage
    And I navigate to the Alex "<Appointment>" page
    And I enter the Alex phone appointment details click By earliest available flow "<Appointment_Details>"
    When I click Book on the Alex earliest available slot "<Appointment_Details>"
    Then I should see details of the Alex appointment on the Confirm step "<Details_For_Appointment>" "<Future_Date>"
    And I accept the terms & conditions and confirm my Alex Appointment booking
    And I should see the booked Alex appointment under the Upcoming tab "<Appointment_Summary>"


    Examples:
      | Appointment      | Appointment_Details                    | Details_For_Appointment          | Appointment_Summary              | Future_Date   |
      | Book Appointment | &BOOK_FLEXIBLE_SLOT_PHONE_APPOINTMENT& | &ALEX_PHONE_APPOINTMENT_DETAILS& | &ALEX_PHONE_APPOINTMENT_SUMMARY& | &FUTURE_DATE& |


  @WEB @Mobile @ALEX_APPOINTMENTS  @New_Happy_Path @HP-APT-05.04 @HP-APT-05.11
  Scenario Template: S4 - Patient Booking Appointment - Using Card Payment - Alex Appointments Module

    Given As a user I am on the Alex Patient HomePage
    And I navigate to the Alex "<Appointment>" page
    And I enter the Alex In-person appointment details click By location flow "<Appointment_Details>"
    When I click Continue on the Alex Date & Time step
    Then I should see details of the Alex appointment on the Confirm step "<Details_For_Appointment>" "<Future_Date>"
    And I accept the terms & conditions and pay now for the Alex booking

    Examples:
      | Appointment      | Appointment_Details                                | Details_For_Appointment          | Appointment_Summary              | Future_Date   |
      | Book Appointment | &BOOK_FLEXIBLE_SLOT_VISIT_APPOINTMENT_BY_LOCATION& | &ALEX_VISIT_APPOINTMENT_DETAILS& | &ALEX_VISIT_APPOINTMENT_SUMMARY& | &FUTURE_DATE& |

  @WEB @Mobile @ALEX_APPOINTMENTS  @New_Happy_Path @HP-APT-05.11
  Scenario Template: S5 - Patient Booking Appointment - Using Card Payment - Alex Appointments Module

    And I see the Alex booking navigated to the payment page
    When I enter the card details and confirm payment "<Payment_Details>"
    Then I should see the Alex online payment approved and the booking confirmed
    And I should see the booked Alex appointment under the Upcoming tab "<Appointment_Summary>"

    Examples:
      | Payment_Details | Appointment_Summary                     |
      | &CARD_DETAILS&  | &ALEX_CARD_PAYMENT_APPOINTMENT_SUMMARY& |

  @WEB @Mobile @ALEX_APPOINTMENTS  @New_Happy_Path @HP-APT-05.13
  Scenario Template: HP-APT-05.13 - Patient Booking Appointment - My usual Doctor - Pay Now with Account to Account - Alex Appointments Module

    Given As a user I am on the Alex Patient HomePage
    And I navigate to the Alex "<Appointment>" page
    And I enter the Alex visit appointment details click My usual provider flow "<Appointment_Details>"
    When I click Continue on the Alex Date & Time step
    Then I should see details of the Alex appointment on the Confirm step "<Details_For_Appointment>" "<Future_Date>"
    And I accept the terms & conditions and pay now for the Alex booking
    And I see the Alex booking navigated to the payment checkout
    When I pay for the Alex booking using Account to Account "<Payment_Details>"
    Then I should see the Alex online payment approved and the booking confirmed
    And I should see the booked Alex appointment under the Upcoming tab "<Appointment_Summary>"

    Examples:
      | Appointment      | Appointment_Details                    | Details_For_Appointment          | Payment_Details      | Appointment_Summary              | Future_Date   |
      | Book Appointment | &BOOK_FLEXIBLE_SLOT_VISIT_APPOINTMENT& | &ALEX_VISIT_APPOINTMENT_DETAILS& | &ACCOUNT TO ACCOUNT& | &ALEX_VISIT_APPOINTMENT_SUMMARY& | &FUTURE_DATE& |

  @WEB @Mobile @ALEX_APPOINTMENTS  @New_Happy_Path @HP-APT-05.01
  Scenario Template: S1 - Patient Booking Appointment - Visit Appointment - CSC Card - Alex Appointments Module

    Given As a user I am on the Alex Patient HomePage
    And I navigate to the Alex "<Appointment>" page
    And I enter the Alex visit appointment details click My usual provider flow "<Appointment_Details>"
    When I click Continue on the Alex Date & Time step
    Then I should see details of the Alex appointment on the Confirm step "<Details_For_Appointment>" "<Future_Date>"
    And I accept the terms & conditions and confirm my Alex Appointment booking
    And I should see booked Flexible Slot appointment displayed under the future tab "<Appointment_Summary>"
#    And I logout from the application

    Examples:
      | Appointment      | Appointment_Details                    | Details_For_Appointment          | Appointment_Summary              | Future_Date   |
      | Book Appointment | &BOOK_FLEXIBLE_SLOT_VISIT_APPOINTMENT& | &ALEX_VISIT_APPOINTMENT_DETAILS& | &ALEX_VISIT_APPOINTMENT_SUMMARY& | &FUTURE_DATE& |


  @WEB @Mobile @ALEX_APPOINTMENTS  @New_Happy_Path @HP-APT-13.02
  Scenario Template: S6 - Patient Cancel Appointment - Alex Appointments Module

    And I navigate to the Alex "<Appointment>" Future Appointments page
    And I click cancel button for the created Alex appointment "<Appointment_Cancel_Button>"
    And I enter reason to cancel appointment
    When I click cancel your appointment button
    Then I should see the Alex appointment cancelled "<Appointment_After_Cancel>"

    Examples:
      | Appointment           | Appointment_Cancel_Button        | Appointment_After_Cancel              |
      | Upcoming Appointments | &APPOINTMENT_DETAILS_FOR_CANCEL& | &APPOINTMENT_DETAILS_AFTER_CANCELLED& |

  @WEB @Mobile @ALEX_APPOINTMENTS  @New_Happy_Path
  Scenario Template: User Successfully logs in to the MMH Portal - Alex Appointments Module

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address          | Password   |
      | &ALEX_EMAIL_HUHC_CARD& | &PASSWORD& |

  @WEB @Mobile @ALEX_APPOINTMENTS  @New_Happy_Path
  Scenario Template: S1 - Patient Booking Appointment - Visit Appointment - HUSC Card - Alex Appointments Module

    Given As a user I am on the Alex Patient HomePage
    And I navigate to the Alex "<Appointment>" page
    And I select the Alex appointment health centre "<Appointment_Details>"
    And I enter the Alex visit appointment details click My usual provider flow "<Appointment_Details>"
    When I click Continue on the Alex Date & Time step
    Then I should see details of the Alex appointment on the Confirm step "<Details_For_Appointment>" "<Future_Date>"
    And I accept the terms & conditions and confirm my Alex Appointment booking
    And I should see booked Flexible Slot appointment displayed under the future tab "<Appointment_Summary>"


    Examples:
      | Appointment      | Appointment_Details                    | Details_For_Appointment          | Appointment_Summary              | Future_Date   |
      | Book Appointment | &ALEX_HUSC_VISIT_APPOINTMENT&          | &ALEX_VISIT_APPOINTMENT_DETAILS& | &ALEX_HUSC_VISIT_APPOINTMENT_SUMMARY& | &FUTURE_DATE& |
