Feature: Appointments

  @WEB @Mobile @APPOINTMENTS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE @New_Happy_Path
  Scenario Template: Changing machines timezone

    Given I change Windows "<TimeZone>"

    Examples:
      | TimeZone                  |
      | New Zealand Standard Time |

  @WEB @Mobile @APPOINTMENTS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE @New_Happy_Path
  Scenario Template: User Successfully logs in to the MMH Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address | Password   | ui         |
      | &EMAIL&       | &PASSWORD& | &UI_EMAIL& |

  @WEB @Mobile @APPOINTMENTS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE @New_Happy_Path
  Scenario Template: Prep- Canceling all the appointments

    Given As a user I am on HomePage
    And I navigate to the "<Appointment>" Future Appointments page
    And I canceling all the available appointments

    Examples:
      | Appointment           |
      | Upcoming Appointments |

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

  @WEB @Mobile @APPOINTMENTS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE @New_Happy_Path
  Scenario Template: S1 Patient Booking Appointment - Visit Appointment

    Given As a user I am on HomePage
    And I navigate to the "<Appointment>" page
    And I enter the visit appointment details "<Appointment_Details>"
    When I click confirm button
    Then I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>"
    And I accept the terms & conditions and confirm my booking
    And I should see booked appointment displayed under the future tab "<Appointment_Summary>"
    And I logout from the application

    Examples:
      | Appointment      | Appointment_Details      | Details_For_Appointment     | Appointment_Summary         | Future_Date   |
      | Book Appointment | &BOOK_VISIT_APPOINTMENT& | &VISIT_APPOINTMENT_DETAILS& | &VISIT_APPOINTMENT_SUMMARY& | &FUTURE_DATE& |

  @WEB @Mobile @APPOINTMENTS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE @New_Happy_Path
  Scenario Template: S1- User Successfully logs in to the MMH Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |

  @WEB @Mobile @APPOINTMENTS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE @New_Happy_Path
  Scenario Template: S6 - Patient Cancel Appointment

    And I navigate to the "<Appointment>" Future Appointments page
    And I click cancel button for the created appointment "<Appointment_Cancel_Button>"
    And I enter reason to cancel appointment
    When I click cancel your appointment button
    Then I should see Appointment cancelled message "<Appointment_After_Cancel>"

    Examples:
      | Appointment           | Appointment_Cancel_Button        | Appointment_After_Cancel              |
      | Upcoming Appointments | &APPOINTMENT_DETAILS_FOR_CANCEL& | &APPOINTMENT_DETAILS_AFTER_CANCELLED& |

  @WEB @Mobile @APPOINTMENTS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE @New_Happy_Path
  Scenario Template: S2 - Patient Booking Appointment - Video Appointment

    Given As a user I am on HomePage
    And I navigate to the "<Appointment>" page
    And I enter the video appointment details "<Appointment_Details>"
    When I click confirm button "<Appointment_Details>"
    Then I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>"
    And I accept the terms & conditions and confirm my booking
    And I should see booked appointment displayed under the future tab "<Appointment_Summary>"
    And I logout from the application

    Examples:
      | Appointment      | Appointment_Details      | Details_For_Appointment     | Appointment_Summary         | Future_Date   |
      | Book Appointment | &BOOK_VIDEO_APPOINTMENT& | &VIDEO_APPOINTMENT_DETAILS& | &VIDEO_APPOINTMENT_SUMMARY& | &FUTURE_DATE& |

  @WEB @Mobile @APPOINTMENTS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE @New_Happy_Path
  Scenario Template: S2- User Successfully logs in to the MMH Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |

  @WEB @Mobile @APPOINTMENTS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE @New_Happy_Path
  Scenario Template: S2 - Join Video Appointment

    And I navigate to the "<Appointment>" Future Appointments page
    And I join now button for video consultation "<Join_Consultation>"
    Then I should see Appointment is not for today popup in future appointments page
#   Then I should see video consultation window with icons "<All_Icons>"

    Examples:
      | Appointment           | Join_Consultation                      | All_Icons     |
      | Upcoming Appointments | &VIDEO_APPOINTMENT_DETAILS_FOR_CANCEL& | &VIDEO_ICONS& |

#  @WEB @Mobile @APPOINTMENTS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE
#  Scenario Template: S3 - Patient Booking Appointment - Visit in video slot Appointment
#
#    Given As a user I am on HomePage
#    And I navigate to the "<Appointment>" page
#    And I enter the video appointment details "<Appointment_Details>"
#    When I click confirm button "<Appointment_Details>"
#    Then I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>"
#    And I accept the terms & conditions and confirm my booking
#    And I should see booked appointment displayed under the future tab "<Appointment_Summary>"
#
#    Examples:
#      | Appointment      | Appointment_Details               | Details_For_Appointment              | Appointment_Summary                  | Future_Date   |
#      | Book Appointment | &BOOK_VISIT_IN_VIDEO_APPOINTMENT& | &VISIT_IN_VIDEO_APPOINTMENT_DETAILS& | &VISIT_IN_VIDEO_APPOINTMENT_SUMMARY& | &FUTURE_DATE& |

  @WEB @Mobile @APPOINTMENTS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE @New_Happy_Path
  Scenario Template: S4 - Patient Booking Appointment - Phone Appointment

    Given As a user I am on HomePage
    And I navigate to the "<Appointment>" page
    And I enter the phone appointment details "<Appointment_Details>"
    When I click confirm button
    Then I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>"
    And I accept the terms & conditions and confirm my booking
    And I should see booked appointment displayed under the future tab "<Appointment_Summary>"

    Examples:
      | Appointment      | Appointment_Details      | Details_For_Appointment     | Appointment_Summary         | Future_Date   |
      | Book Appointment | &BOOK_PHONE_APPOINTMENT& | &PHONE_APPOINTMENT_DETAILS& | &PHONE_APPOINTMENT_SUMMARY& | &FUTURE_DATE& |


  @WEB @Mobile @APPOINTMENTS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE @New_Happy_Path
  Scenario Template: S7 - Patient can view all the future date booked appointments in card view

    Given As a user I am on HomePage
    And I navigate to the Future Appointments page "<Appointments>" page Card View
    When I switch to card view in future appointments page
    Then I should see all the future date appointments in card view

    Examples:
      | Appointments          |
      | Upcoming Appointments |

  @WEB @Mobile @APPOINTMENTS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE @New_Happy_Path
  Scenario Template: S7 - Patient can view all the future date booked appointments in grid view

    Given I am on "<Tab>" page
    When I switch to grid view in future appointments page
    Then I should see all the future date appointments in grid view

    Examples:
      | Tab                   |
      | Upcoming Appointments |

  @WEB @APP @APPOINTMENTS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE @New_Happy_Path
  Scenario Template: S8 - Patient can view all the past date booked appointments in card view

    Given As a user I am on HomePage
    And I navigate to the "<Appointments>" page Card View
    When I switch to card view in past appointments page
    Then I should see all the past date appointments in card view

    Examples:
      | Appointments      |
      | Past appointments |

  @WEB @APP @APPOINTMENTS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE @New_Happy_Path
  Scenario Template: S8 - Patient can view all the past date booked appointments in card view

    Given I am on "<Tab>" page
    When I switch to grid view in past appointments page
    Then I should see all the past date appointments in grid view

    Examples:
      | Tab               |
      | Past Appointments |

  @WEB @Mobile @APPOINTMENTS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE @New_Happy_Path
  Scenario Template: S9 - Patient can view all the video appointments invites sent from PMS/Provider in grid view

    Given As a user I am on HomePage
    When I navigate to the Video "<Appointments>" page Card View
    Then I should see all the all the video appointments invites sent from PMS Provider in grid view
    And I should see Appointment is not for today popup "<Future>"

    Examples:
      | Appointments        | Future        |
      | Video Consultations | &VIDEO_ICONS& |


#  HU-SC CARD & CSC CARD Verification Scenario




#
#  @WEB @Mobile @APPOINTMENTS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE
#  Scenario Template: Prep- Canceling all the appointments
#
#    Given As a user I am on HomePage
#    And I navigate to the "<Appointment>" Future Appointments page
#    And I canceling all the available appointments
#
#    Examples:
#      | Appointment           |
#      | Upcoming Appointments |
#
#  @WEB @Mobile  @APPOINTMENTS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE
#  Scenario Template: S10 Patient Booking Appointment - Visit Appointment for Nurse & ACC "No" (Card payment)
#
#    Given As a user I am on HomePage
#    And I navigate to the "<Appointment>" page
#    And I enter the visit appointment details "<Appointment_Details>"
#    When I click confirm button
#    Then I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>"
#
#    Examples:
#      | Appointment      | Appointment_Details                   | Details_For_Appointment                  | Future_Date   |
#      | Book Appointment | &BOOK_VISIT_APPOINTMENT_NURSE_ACC_NO& | &VISIT_APPOINTMENT_DETAILS_NURSE_ACC_NO& | &FUTURE_DATE& |
#
#  @WEB  @Mobile @APPOINTMENTS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE
#  Scenario Template: S10 - Patient Booking Appointment - Using Card Payment
#
#    And I select payment option "<Payment_Option>"
#    And I accept the terms & conditions and confirm my booking
#    And I see page navigated to the payment option
#    When I enter the card details and confirm payment "<Payment_Details>"
#    Then I should see payment has been processed successfully with appointment details "<Appointment_Details>" "<Future_Date>"
#
#    Examples:
#      | Payment_Option   | Payment_Details | Appointment_Details                     | Future_Date   |
#      | &PAYMENT_OPTION& | &CARD_DETAILS&  | &CARD_APPOINTMENT_DETAILS_NURSE_ACC_NO& | &FUTURE_DATE& |
#
#
#  @WEB @Mobile @APPOINTMENTS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE @Test
#  Scenario Template: S11 Patient Booking Appointment - Visit Appointment for Nurse & ACC "Yes" (Card payment)
#
#    Given As a user I am on HomePage
#    And I navigate to the "<Appointment>" page
#    And I enter the visit appointment details "<Appointment_Details>"
#    When I click confirm button
#    Then I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>"
#    Examples:
#      | Appointment      | Appointment_Details                    | Details_For_Appointment                   | Future_Date   |
#      | Book Appointment | &BOOK_VISIT_APPOINTMENT_NURSE_ACC_YES& | &VISIT_APPOINTMENT_DETAILS_NURSE_ACC_YES& | &FUTURE_DATE& |
#
#  @WEB @Mobile @APPOINTMENTS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE @Test
#  Scenario Template: S11 - Patient Booking Appointment - Using Card Payment
#
#    And I select payment option "<Payment_Option>"
#    And I accept the terms & conditions and confirm my booking
#    And I see page navigated to the payment option
#    When I enter the card details and confirm payment "<Payment_Details>"
#    Then I should see payment has been processed successfully with appointment details "<Appointment_Details>" "<Future_Date>"
#
#    Examples:
#      | Payment_Option   | Payment_Details | Appointment_Details                      | Future_Date   |
#      | &PAYMENT_OPTION& | &CARD_DETAILS&  | &CARD_APPOINTMENT_DETAILS_NURSE_ACC_YES& | &FUTURE_DATE& |
#
#
#  @WEB @Mobile @APPOINTMENTS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE
#  Scenario Template: User Successfully logs in to the MMH Portal.
#
#    Given As a user I am on MMH login Page
#    And I enter "<Email Address>" and "<Password>" For Beta
#    When I click SignIn button
#    Then I should see user successfully logs in to the MMH portal
#    Examples:
#      | Email Address    | Password   | ui         |
#      | &EMAIL_CSC_CARD& | &PASSWORD& | &UI_EMAIL& |
#
#
#  @WEB @Mobile @APPOINTMENTS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE
#  Scenario Template: S12 - Patient Booking Appointment - Visit Appointment Doctor with CSC fees (Card payment)
#
#    Given As a user I am on HomePage
#    And I navigate to the "<Appointment>" page
#    And I enter the visit appointment details "<Appointment_Details>"
#    When I click confirm button
#    Then I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>"
#
#    Examples:
#      | Appointment      | Appointment_Details                             | Details_For_Appointment                            | Future_Date   |
#      | Book Appointment | &BOOK_VISIT_APPOINTMENT_USING_CSC_CARD_PAYMENT& | &VISIT_APPOINTMENT_DETAILS_CSC_USING_CARD_PAYMENT& | &FUTURE_DATE& |
#
#  @WEB @APP @APPOINTMENTS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE
#  Scenario Template: S12 - Patient Booking Appointment - Using Card Payment
#
#    And I select payment option "<Payment_Option>"
#    And I accept the terms & conditions and confirm my booking
#    And I see page navigated to the payment option
#    When I enter the card details and confirm payment "<Payment_Details>"
#    Then I should see payment has been processed successfully with appointment details "<Appointment_Details>" "<Future_Date>"
#
#    Examples:
#      | Payment_Option   | Payment_Details | Appointment_Details        | Future_Date   |
#      | &PAYMENT_OPTION& | &CARD_DETAILS&  | &CARD_APPOINTMENT_DETAILS& | &FUTURE_DATE& |
#
#  @WEB @Mobile @APPOINTMENTS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE
#  Scenario Template: User Successfully logs in to the MMH Portal.
#
#    Given As a user I am on MMH login Page
#    And I enter "<Email Address>" and "<Password>" For Beta
#    When I click SignIn button
#    Then I should see user successfully logs in to the MMH portal
#    Examples:
#      | Email Address     | Password   | ui         |
#      | &EMAIL_HUHC_CARD& | &PASSWORD& | &UI_EMAIL& |
#
#
#  @WEB @Mobile @APPOINTMENTS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE
#  Scenario Template: S13 - Patient Booking Appointment - Visit Appointment Doctor with HUHC fees (Card payment)
#
#    Given As a user I am on HomePage
#    And I navigate to the "<Appointment>" page
#    And I enter the visit appointment details "<Appointment_Details>"
#    When I click confirm button
#    Then I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>"
#
#    Examples:
#      | Appointment      | Appointment_Details                              | Details_For_Appointment                            | Future_Date   |
#      | Book Appointment | &BOOK_VISIT_APPOINTMENT_USING_HUHC_CARD_PAYMENT& | &VISIT_APPOINTMENT_DETAILS_UHC_USING_CARD_PAYMENT& | &FUTURE_DATE& |
#
#  @WEB @Mobile @APPOINTMENTS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE
#  Scenario Template: S13 - Patient Booking Appointment - Using Card Payment
#
#    And I select payment option "<Payment_Option>"
#    And I accept the terms & conditions and confirm my booking
#    And I see page navigated to the payment option
#    When I enter the card details and confirm payment "<Payment_Details>"
#    Then I should see payment has been processed successfully with appointment details "<Appointment_Details>" "<Future_Date>"
#
#    Examples:
#      | Payment_Option   | Payment_Details | Appointment_Details        | Future_Date   |
#      | &PAYMENT_OPTION& | &CARD_DETAILS&  | &CARD_APPOINTMENT_DETAILS& | &FUTURE_DATE& |


    ####################################################################################################################################

#
#  @WEB @Mobile @APPOINTMENTS1 @HAPPY_PATH1 @HAPPY_PATH_MOBILE_RESPONSE1
#  Scenario Template: User Successfully logs in to the MMH Provider Portal.
#
#    Given As a user I am on login Provider Portal Page
#    And I enter "<Email Address>" and "<Password>" For Beta
#    When I click SignIn button
#    Then I should see user successfully logs in to the MMH portal
#
#    Examples:
#      | Email Address         | Password   |
#      | &PROVIDER_USER_LOGIN& | &PASSWORD& |
#
#
#  @WEB @Mobile @APPOINTMENTS1 @HAPPY_PATH1 @HAPPY_PATH_MOBILE_RESPONSE1
#  Scenario Template: Provider Enable Flexible Slot Display verify Patient Book Visit Appointment based on All Slot time are displayed
#
#    Given As a Provider I am on HomePage and navigate to Appointment Setting page
#    Then I enable Flexible slot display Yes Radio button and I click save button then I see Saved Successfully message"<Location>"
#
#    Examples:
#      | Location         |
#      | Automation1_Loc1 |
#
#  @WEB @Mobile @APPOINTMENTS1 @HAPPY_PATH1 @HAPPY_PATH_MOBILE_RESPONSE1
#  Scenario Template: User Successfully logs in to the MMH Portal.
#
#    Given As a user I am on MMH login Page
#    And I enter "<Email Address>" and "<Password>" For Beta
#    When I click SignIn button
#    Then I should see user successfully logs in to the MMH portal
#    Examples:
#      | Email Address | Password   | ui         |
#      | &EMAIL&       | &PASSWORD& | &UI_EMAIL& |
#
#  @WEB @Mobile @APPOINTMENTS @HAPPY_PATH1 @HAPPY_PATH_MOBILE_RESPONSE1
#  Scenario Template: S1 Patient Booking Appointment - Visit Appointment
#
#    Given As a user I am on Patient HomePage
#    And I navigate to the "<Appointment>" page
#    And I enter the Flexible Slot visit appointment details "<Appointment_Details>"
#    When I click confirm button
#    Then I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>"
#    And I accept the terms & conditions and confirm my booking
#    And I should see booked Flexible Slot appointment displayed under the future tab "<Appointment_Summary>"
##    And I logout from the application
#
#    Examples:
#      | Appointment      | Appointment_Details                    | Details_For_Appointment     | Appointment_Summary         | Future_Date   |
#      | Book Appointment | &BOOK_FLEXIBLE_SLOT_VISIT_APPOINTMENT& | &VISIT_APPOINTMENT_DETAILS& | &VISIT_APPOINTMENT_SUMMARY& | &FUTURE_DATE& |
#
#  @WEB @Mobile @APPOINTMENTS1 @HAPPY_PATH1 @HAPPY_PATH_MOBILE_RESPONSE1
#  Scenario Template: S2 - Patient Booking Appointment - Video Appointment
#
#    Given As a user I am on HomePage
#    And I navigate to the "<Appointment>" page
#    And I enter the Flexible Slot video appointment details "<Appointment_Details>"
#    When I click confirm button "<Appointment_Details>"
#    Then I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>"
#    And I accept the terms & conditions and confirm my booking
#    And I should see booked Flexible Slot appointment displayed under the future tab "<Appointment_Summary>"
#
#
#    Examples:
#      | Appointment      | Appointment_Details                    | Details_For_Appointment     | Appointment_Summary         | Future_Date   |
#      | Book Appointment | &BOOK_FLEXIBLE_SLOT_VIDEO_APPOINTMENT& | &VIDEO_APPOINTMENT_DETAILS& | &VIDEO_APPOINTMENT_SUMMARY& | &FUTURE_DATE& |
#
#  @WEB @Mobile @APPOINTMENTS1 @HAPPY_PATH1 @HAPPY_PATH_MOBILE_RESPONSE1
#  Scenario Template: S3 - Patient Booking Appointment - Visit in video slot Appointment
#
#    Given As a user I am on HomePage
#    And I navigate to the "<Appointment>" page
#    And I enter the Flexible Slot video appointment details "<Appointment_Details>"
#    When I click confirm button "<Appointment_Details>"
#    Then I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>"
#    And I accept the terms & conditions and confirm my booking
#    And I should see booked Flexible Slot appointment displayed under the future tab "<Appointment_Summary>"
#
#    Examples:
#      | Appointment      | Appointment_Details                             | Details_For_Appointment              | Appointment_Summary                  | Future_Date   |
#      | Book Appointment | &BOOK_FLEXIBLE_SLOT_VISIT_IN_VIDEO_APPOINTMENT& | &VISIT_IN_VIDEO_APPOINTMENT_DETAILS& | &VISIT_IN_VIDEO_APPOINTMENT_SUMMARY& | &FUTURE_DATE& |
#
#
#  @WEB @Mobile @APPOINTMENTS1 @HAPPY_PATH1 @HAPPY_PATH_MOBILE_RESPONSE1
#  Scenario Template: S4 - Patient Booking Appointment - Phone Appointment
#
#    Given As a user I am on HomePage
#    And I navigate to the "<Appointment>" page
#    And I enter the Flexible Slot phone appointment details "<Appointment_Details>"
#    When I click confirm button
#    Then I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>"
#    And I accept the terms & conditions and confirm my booking
#    And I should see booked appointment displayed under the future tab "<Appointment_Summary>"
#
#    Examples:
#      | Appointment      | Appointment_Details      | Details_For_Appointment     | Appointment_Summary         | Future_Date   |
#      | Book Appointment | &BOOK_PHONE_APPOINTMENT& | &PHONE_APPOINTMENT_DETAILS& | &PHONE_APPOINTMENT_SUMMARY& | &FUTURE_DATE& |

#
#  @WEB @Mobile @APPOINTMENTS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE @REVAMP
#  Scenario Template: S4 - Patient Booking Appointment - Using Card Payment
#
#    Given As a user I am on HomePage
#    And I navigate to the "<Appointment>" page
#    And I enter the Alex In-person appointment details click By By location flow "<Appointment_Details>"
#    When I click confirm button "<Appointment_Details>"
#    Then I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>"
#    And I accept the terms & conditions and confirm my booking using Paynow
#
#
#
#    Examples:
#      | Appointment      | Appointment_Details                                | Details_For_Appointment          | Appointment_Summary              | Future_Date   |
#      | Book Appointment | &BOOK_FLEXIBLE_SLOT_VISIT_APPOINTMENT_BY_LOCATION& | &ALEX_VISIT_APPOINTMENT_DETAILS& | &ALEX_VISIT_APPOINTMENT_SUMMARY& | &FUTURE_DATE& |
#
#  @WEB @APP @APPOINTMENTS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE @REVAMP
#  Scenario Template: S5 - Patient Booking Appointment - Using Card Payment
#
#    And I see page navigated to the payment option
#    When I enter the card details and confirm payment "<Payment_Details>"
#    Then I should see online payment has been processed successfully with appointment details
#    And I should see booked Flexible Slot appointment displayed under the future tab "<Appointment_Summary>"
#
#    Examples:
#      | Payment_Details | Appointment_Summary              |
#      | &CARD_DETAILS&  | &ALEX_VISIT_APPOINTMENT_SUMMARY& |