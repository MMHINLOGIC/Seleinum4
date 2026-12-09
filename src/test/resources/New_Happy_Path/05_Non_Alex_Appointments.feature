Feature: Appointments

  @WEB @Mobile @APPOINTMENTS  @New_Happy_Path
  Scenario Template: Changing machines timezone

    Given I change Windows "<TimeZone>"

    Examples:
      | TimeZone                  |
      | New Zealand Standard Time |

  @WEB @Mobile @APPOINTMENTS @New_Happy_Path
  Scenario Template: Pre - User Successfully logs in to the MMH Portal - Non Alex Appointments

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address | Password   | ui         |
      | &EMAIL&       | &PASSWORD& | &UI_EMAIL& |

  @WEB @Mobile @APPOINTMENTS  @New_Happy_Path
  Scenario Template: Prep- Canceling all the appointments - Non Alex Appointments

    Given As a user I am on HomePage
    And I navigate to the "<Appointment>" Future Appointments page
    And I canceling all the available appointments

    Examples:
      | Appointment           |
      | Upcoming Appointments |

  @WEB @Mobile @APPOINTMENTS @New_Happy_Path @HP-APT-02.01
  Scenario Template: S5 - Patient Booking Appointment - Using Card Payment - Non Alex Appointments

    Given As a user I am on HomePage
    And I navigate to the "<Appointment>" page
    And I enter the visit appointment details "<Appointment_Details>"
    When I click confirm button
    Then I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>"

    Examples:
      | Appointment      | Appointment_Details                         | Details_For_Appointment                        | Future_Date   |
      | Book Appointment | &BOOK_VISIT_APPOINTMENT_USING_CARD_PAYMENT& | &VISIT_APPOINTMENT_DETAILS_USING_CARD_PAYMENT& | &FUTURE_DATE& |

  @WEB @APP @APPOINTMENTS   @New_Happy_Path @HP-APT-02.01
  Scenario Template: S5 - Patient Booking Appointment - Using Card Payment - Non Alex Appointments

    And I select payment option "<Payment_Option>"
    And I accept the terms & conditions and confirm my booking
    And I see page navigated to the payment option
    When I enter the card details and confirm payment "<Payment_Details>"
    Then I should see payment has been processed successfully with appointment details "<Appointment_Details>" "<Future_Date>"

    Examples:
      | Payment_Option   | Payment_Details | Appointment_Details        | Future_Date   |
      | &PAYMENT_OPTION& | &CARD_DETAILS&  | &CARD_APPOINTMENT_DETAILS& | &FUTURE_DATE& |

  @WEB @Mobile @APPOINTMENTS  @New_Happy_Path @HP-LOG-06.02 @HP-PRV-01.01 @HP-OUT-01.01 @HP-APT-01.02
  Scenario Template: S1 Patient Booking Appointment - Visit Appointment - Non Alex Appointments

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

  @WEB @Mobile @APPOINTMENTS  @New_Happy_Path
  Scenario Template: S1- User Successfully logs in to the MMH Portal - Non Alex Appointments

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |

  @WEB @Mobile @APPOINTMENTS  @New_Happy_Path @HP-APT-13.01
  Scenario Template: S6 - Patient Cancel Appointment - Non Alex Appointments

    And I navigate to the "<Appointment>" Future Appointments page
    And I click cancel button for the created appointment "<Appointment_Cancel_Button>"
    And I enter reason to cancel appointment
    When I click cancel your appointment button
    Then I should see Appointment cancelled message "<Appointment_After_Cancel>"

    Examples:
      | Appointment           | Appointment_Cancel_Button        | Appointment_After_Cancel              |
      | Upcoming Appointments | &APPOINTMENT_DETAILS_FOR_CANCEL& | &APPOINTMENT_DETAILS_AFTER_CANCELLED& |

  @WEB @Mobile @APPOINTMENTS  @New_Happy_Path @HP-PRV-01.01 @HP-OUT-01.01 @HP-APT-01.03

  Scenario Template: S2 - Patient Booking Appointment - Video Appointment - Non Alex Appointments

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

  @WEB @Mobile @APPOINTMENTS  @New_Happy_Path
  Scenario Template: S2- User Successfully logs in to the MMH Portal. - Non Alex Appointments

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | Email Address | Password   |
      | &EMAIL&       | &PASSWORD& |

  @WEB @Mobile @APPOINTMENTS  @New_Happy_Path @HP-APT-11.03
  Scenario Template: S2 - Join Video Appointment - Non Alex Appointments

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

  @WEB @Mobile @APPOINTMENTS  @New_Happy_Path @HP-APT-01.04
  Scenario Template: S4 - Patient Booking Appointment - Phone Appointment - Non Alex Appointments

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


  @WEB @Mobile @APPOINTMENTS  @New_Happy_Path @HP-APT-10.01
  Scenario Template: S7 - Patient can view all the future date booked appointments in card view - Non Alex Appointments

    Given As a user I am on HomePage
    And I navigate to the Future Appointments page "<Appointments>" page Card View
    When I switch to card view in future appointments page
    Then I should see all the future date appointments in card view

    Examples:
      | Appointments          |
      | Upcoming Appointments |

  @WEB @Mobile @APPOINTMENTS  @New_Happy_Path @HP-APT-10.01
  Scenario Template: S7 - Patient can view all the future date booked appointments in grid view - Non Alex Appointments

    Given I am on "<Tab>" page
    When I switch to grid view in future appointments page
    Then I should see all the future date appointments in grid view

    Examples:
      | Tab                   |
      | Upcoming Appointments |

  @WEB @APP @APPOINTMENTS  @New_Happy_Path @HP-APT-10.05
  Scenario Template: S8 - Patient can view all the past date booked appointments in card view - Non Alex Appointments

    Given As a user I am on HomePage
    And I navigate to the "<Appointments>" page Card View
    When I switch to card view in past appointments page
    Then I should see all the past date appointments in card view

    Examples:
      | Appointments      |
      | Past appointments |

  @WEB @APP @APPOINTMENTS  @New_Happy_Path @HP-APT-10.05
  Scenario Template: S8 - Patient can view all the past date booked appointments in card view - Non Alex Appointments

    Given I am on "<Tab>" page
    When I switch to grid view in past appointments page
    Then I should see all the past date appointments in grid view

    Examples:
      | Tab               |
      | Past Appointments |

  @WEB @Mobile @APPOINTMENTS  @New_Happy_Path @HP-APT-11.03
  Scenario Template: S9 - Patient can view all the video appointments invites sent from PMS/Provider in grid view - Non Alex Appointments

    Given As a user I am on HomePage
    When I navigate to the Video "<Appointments>" page Card View
    Then I should see all the all the video appointments invites sent from PMS Provider in grid view
    And I should see Appointment is not for today popup "<Future>"

    Examples:
      | Appointments        | Future        |
      | Video Consultations | &VIDEO_ICONS& |


  @WEB @ALTERNATIVE_PROVIDER @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click Provider SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @ALTERNATIVE_PROVIDER
  Scenario Template:S1- Enable Alternative Providers

    Given As a Provider I am on HomePage and navigate to Alternative Provider page
    And I click Edit button Enable alternative provider details page and verify changed saved successfully Popup "<Location>"


    Examples:
      | Location   |
      | &LOCATION& |

  @WEB @ALTERNATIVE_PROVIDER @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @ALTERNATIVE_PROVIDER @HP-APT-08
  Scenario Template:S1- Enable Alternative Providers

    And As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    When I navigate to Book Appointment select any provider with any Location
    And Verify Alternative Provider option displayed "<Appointment_Details>"

    Examples:
      | Appointment_Details      |
      | &BOOK_VISIT_APPOINTMENT& |


  @WEB @Mobile @APPOINTMENTS @New_Happy_Path @HP-APT-01.05
  Scenario Template: HP-APT-01.05 - Book an appointment with two reasons and Pay at Health Centre - Non Alex Appointments

    Given As a user I am on HomePage
    And I navigate to the "<Appointment>" page
    And I enter the visit appointment details with two reasons "<Appointment_Details>"
    When I click confirm button
    Then I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>"
    And I select payment option "<Payment_Option>"
    And I accept the terms & conditions and confirm my booking
    And I should see booked appointment displayed under the future tab "<Appointment_Summary>"

    Examples:
      | Appointment      | Appointment_Details                                                                                                       | Details_For_Appointment     | Payment_Option       | Appointment_Summary                                    | Future_Date   |
      | Book Appointment | Automation1_HC1;Automation1_Loc1;Myself (AUTO AUTOCHRISC1);A new issue;Follow up;Visit;9:00 AM;GP2WHITE;AFTER_THREE_DAYS | &VISIT_APPOINTMENT_DETAILS& | PAY AT HEALTH CENTRE | Pending;GP2WHITE;AFTER_THREE_DAYS;A new issue|Follow up | &FUTURE_DATE& |


  @WEB @Mobile @APPOINTMENTS @New_Happy_Path
  Scenario Template: <Test Case ID> - Add an approved upcoming appointment to the <Calendar> calendar - Non Alex Appointments

    Given As a user I am on HomePage
    And I navigate to the "<Appointment>" Future Appointments page
    When the patient opens Add to Calendar on a "<Status>" appointment
    Then the appointment is added to the online calendar "<Calendar Data>"

    @HP-APT-10.02
    Examples: Google
      | Test Case ID | Calendar | Appointment           | Status   | Calendar Data                               |
      | HP-APT-10.02 | Google   | Upcoming Appointments | Approved | Google;calendar.google.com;Automation1_Loc1 |

    @HP-APT-10.03
    Examples: Outlook
      | Test Case ID | Calendar | Appointment           | Status   | Calendar Data                    |
      | HP-APT-10.03 | Outlook  | Upcoming Appointments | Approved | Outlook;outlook;Automation1_Loc1 |


  @WEB @Mobile @APPOINTMENTS @New_Happy_Path @HP-APT-10.04
  Scenario Template: HP-APT-10.04 - Add an approved upcoming appointment to the calendar as an ICS file - Non Alex Appointments

    Given As a user I am on HomePage
    And I navigate to the "<Appointment>" Future Appointments page
    When the patient opens Add to Calendar on a "<Status>" appointment
    Then the appointment is downloaded as a calendar file "<Calendar Data>"

    Examples:
      | Appointment           | Status   | Calendar Data        |
      | Upcoming Appointments | Approved | ICS;Automation1_Loc1 |
