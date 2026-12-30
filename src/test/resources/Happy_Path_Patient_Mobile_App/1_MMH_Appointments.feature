Feature: Mobile_Appointments_Scenarios

  @MOBILE @RELAUNCH @Mobile_Appointment @HAPPY_PATH_MOBILE @LOGIN

  Scenario Outline: S1 - User login with valid credential and verifies MMH Home screen

    Given I am on MMH Login screen
    And I enter "<Username>" and "<Password>" in login screen
    When I tap on Sign-In button
    Then I should see MMH Home screen

    Examples:
      | Username | Password   |
      | &EMAIL&  | &PASSWORD& |


  @MOBILE @Mobile_Appointment @HAPPY_PATH_MOBILE @KEEP_SCREEN
  Scenario Outline: S2 - Patient Send the Appointment Request [Mobile-Visit]

    Given I am on MMH Home screen
    And I tap on "Book Appointment" option in home screen
    And I tap Book Appointment under Future tab
    When I enter the "Visit" "<Appointment Details>"
    Then I should see Confirm Appointment details "<Details_For_Appointment>" "<Future_Date>"
    And I Send Appointment Request

    Examples:
      | Appointment Details                         | Details_For_Appointment                        | Future_Date                     |
      | &BOOK_VISIT_APPOINTMENT_USING_CARD_PAYMENT& | &VISIT_APPOINTMENT_DETAILS_USING_CARD_PAYMENT& | &FUTURE_DATE_PAYMENT_FOR_VISIT& |


  @MOBILE @Mobile_Appointment @HAPPY_PATH_MOBILE
  Scenario Outline: S2 - Patient Booking Appointment - Visit Appointment Using Card Payment with $X amount [Mobile]

    Given I am on Payment Options screen
    And I tap Pay Now button and tap OK in payment info popup message
    When I enter the "<Card Details>" and submit
    Then I should see Transaction Approved message
    And I should see payment "<Appointment>" displayed under Service Tab "<Appointment_Summary>" "<Future_Date>"

    Examples:
      | Appointment | Card Details   | Future_Date                     | Appointment_Summary                            |
      | VISIT       | &CARD_DETAILS& | &FUTURE_DATE_PAYMENT_FOR_VISIT& | &VISIT_APPOINTMENT_SUMMARY_USING_CARD_PAYMENT& |


  @MOBILE @Mobile_Appointment @HAPPY_PATH_MOBILE @KEEP_SCREEN
  Scenario Outline: S3 - Patient Send the Appointment Request [Mobile-Phone]

    Given I am on MMH Home screen
    And I tap on "Book Appointment" option in home screen
    And I tap Book Appointment under Future tab
    And I enter the "Phone" "<Appointment Details>"
    When I enter the "<Contact Number>" in Confirm Appointment
    Then I should see Confirm Appointment details "<Details_For_Appointment>" "<Future_Date>"
    And I Send Appointment Request

    Examples:
      | Appointment Details                         | Details_For_Appointment                        | Future_Date                     | Contact Number   |
      | &BOOK_PHONE_APPOINTMENT_USING_CARD_PAYMENT& | &PHONE_APPOINTMENT_DETAILS_USING_CARD_PAYMENT& | &FUTURE_DATE_PAYMENT_FOR_PHONE& | &CONTACT_NUMBER& |


  @MOBILE @Mobile_Appointment @HAPPY_PATH_MOBILE
  Scenario Outline: S3 - Patient Booking Appointment - Phone Appointment Using Card Payment with $X amount [Mobile]

    Given I am on Payment Options screen
    And I tap Pay Now button and tap OK in payment info popup message
    When I enter the "<Card Details>" and submit
    Then I should see Transaction Approved message
    And I should see payment "<Appointment>" displayed under Service Tab "<Appointment_Summary>" "<Future_Date>"

    Examples:
      | Appointment | Card Details   | Future_Date                     | Appointment_Summary                            |
      | PHONE       | &CARD_DETAILS& | &FUTURE_DATE_PAYMENT_FOR_PHONE& | &PHONE_APPOINTMENT_SUMMARY_USING_CARD_PAYMENT& |


  @MOBILE @HAPPY_PATH_MOBILE @Mobile_Appointment @KEEP_SCREEN
  Scenario Outline: S4 - Patient Send the Appointment Request [Mobile-Video]

    Given I am on MMH Home screen
    And I tap on "Book Appointment" option in home screen
    And I tap Book Appointment under Future tab
    When I enter the video Appointment "Video" "<Appointment Details>"
    Then I should see Confirm Appointment details "<Details_For_Appointment>" "<Future_Date>"
    And I Send Appointment Request

    Examples:
      | Appointment Details                         | Details_For_Appointment                        | Future_Date                     |
      | &BOOK_VIDEO_APPOINTMENT_USING_CARD_PAYMENT& | &VIDEO_APPOINTMENT_DETAILS_USING_CARD_PAYMENT& | &FUTURE_DATE_PAYMENT_FOR_VIDEO& |


  @MOBILE @HAPPY_PATH_MOBILE @Mobile_Appointment
  Scenario Outline: S4 - Patient Booking Appointment - Video Appointment Using Card Payment with $X amount [Mobile]

#    Given I am on Confirm Appointment screen
#    And I tap ok button on popup
    And I tap Pay Now button and tap OK in payment info popup message
    When I enter the "<Card Details>" and submit
    Then I should see Transaction Approved message
    And I should see payment "<Appointment>" displayed under Service Tab "<Appointment_Summary>" "<Future_Date>"

    Examples:
      | Appointment | Card Details   | Future_Date                     | Appointment_Summary                            |
      | VIDEO       | &CARD_DETAILS& | &FUTURE_DATE_PAYMENT_FOR_VIDEO& | &VIDEO_APPOINTMENT_SUMMARY_USING_CARD_PAYMENT& |


  @MOBILE @Mobile_Appointment @HAPPY_PATH_MOBILE
  Scenario Outline: S5 - Patient Booking Appointment - Visit Appointment & Pay at Health centre [Mobile]

    Given I am on MMH Home screen
    And I tap on "Book Appointment" option in home screen
    And I tap Book Appointment under Future tab
    And I enter the "Visit" "<Appointment Details>"
    And I should see Confirm Appointment details "<Details_For_Appointment>" "<Future_Date>"
    When I Send Appointment Request through pay at health centre
    Then I should see booked "<Appointment>" displayed under Service Tab "<Appointment_Summary>" "<Future_Date>"

    Examples:
      | Appointment | Appointment Details      | Details_For_Appointment     | Future_Date   | Appointment_Summary         |
      | VISIT       | &BOOK_VISIT_APPOINTMENT& | &VISIT_APPOINTMENT_DETAILS& | &FUTURE_DATE& | &VISIT_APPOINTMENT_SUMMARY& |


  @MOBILE @Mobile_Appointment @HAPPY_PATH_MOBILE
  Scenario Outline: S6 - Patient Booking Appointment - Phone Appointment & Pay at Health centre [Mobile]

    Given I am on MMH Home screen
    And I tap on "Book Appointment" option in home screen
    And I tap Book Appointment under Future tab
    And I enter the "Phone" "<Appointment Details>"
    And I enter the "<Contact Number>" in Confirm Appointment
    And I should see Confirm Appointment details "<Details_For_Appointment>" "<Future_Date>"
    When I Send Appointment Request through pay at health centre
    Then I should see booked "<Appointment>" displayed under Service Tab "<Appointment_Summary>" "<Future_Date>"

    Examples:
      | Appointment | Appointment Details      | Details_For_Appointment     | Future_Date   | Appointment_Summary         | Contact Number   |
      | PHONE       | &BOOK_PHONE_APPOINTMENT& | &PHONE_APPOINTMENT_DETAILS& | &FUTURE_DATE& | &PHONE_APPOINTMENT_SUMMARY& | &CONTACT_NUMBER& |


  @MOBILE @Mobile_Appointment @HAPPY_PATH_MOBILE
  Scenario Outline: S7 - Patient Booking Appointment - Video Appointment(Book Video Appointment) & Pay at Health centre [Mobile]

    Given I am on MMH Home screen
    And I tap on "Book Appointment" option in home screen
    And I tap Book Appointment under Future tab
    When I enter the video Appointment "Video" "<Appointment Details>"
    And I should see Confirm Appointment details "<Details_For_Appointment>" "<Future_Date>"
    When I Send Appointment Request through pay at health centre
    Then I should see booked "<Appointment>" displayed under Service Tab "<Appointment_Summary>" "<Future_Date>"

    Examples:
      | Appointment | Appointment Details      | Details_For_Appointment     | Future_Date   | Appointment_Summary         |
      | VIDEO       | &BOOK_VIDEO_APPOINTMENT& | &VIDEO_APPOINTMENT_DETAILS& | &FUTURE_DATE& | &VIDEO_APPOINTMENT_SUMMARY& |


  @MOBILE @Mobile_Appointment @HAPPY_PATH_MOBILE @KEEP_SCREEN
  Scenario Outline: S8 - Patient verify the Confirm Appointment details [Mobile-Visit]

    Given I am on MMH Home screen
    And I tap on "Book Appointment" option in home screen
    And I tap Book Appointment under Future tab
    When I enter the "Visit" "<Appointment Details>"
    Then I should see Confirm Appointment details "<Details_For_Appointment>" "<Future_Date>"


    Examples:
      | Appointment Details               | Details_For_Appointment              | Future_Date            |
      | &BOOK_VISIT_APPOINTMENT_0_AMOUNT& | &VISIT_APPOINTMENT_DETAILS_0_AMOUNT& | &FUTURE_DATE_0_AMOUNT& |


  @MOBILE @Mobile_Appointment @HAPPY_PATH_MOBILE
  Scenario Outline: S8 - Patient verify the Confirm Appointment details [Mobile-Visit]

    Given I am on Confirm Appointment screen
    And I Send Appointment Request
    When I verify Appointment Request Submitted Successfully popup message
    Then I should see booked "<Appointment>" displayed under Service Tab "<Appointment_Summary>" "<Future_Date>"

    Examples:
      | Appointment | Future_Date            | Appointment_Summary                  |
      | VISIT       | &FUTURE_DATE_0_AMOUNT& | &VISIT_APPOINTMENT_SUMMARY_0_AMOUNT& |


  @MOBILE @Mobile_Appointment @HAPPY_PATH_MOBILE @KEEP_SCREEN
  Scenario Outline: S9 - Patient Booking Appointment - Phone Appointment & $0 Amount [Mobile-Phone]

    Given I am on MMH Home screen
    And I tap on "Book Appointment" option in home screen
    And I tap Book Appointment under Future tab
    And I enter the "Phone" "<Appointment Details>"
    When I enter the "<Contact Number>" in Confirm Appointment
    Then I should see Confirm Appointment details "<Details_For_Appointment>" "<Future_Date>"


    Examples:
      | Appointment Details               | Details_For_Appointment              | Future_Date            | Contact Number   |
      | &BOOK_PHONE_APPOINTMENT_0_AMOUNT& | &PHONE_APPOINTMENT_DETAILS_0_AMOUNT& | &FUTURE_DATE_0_AMOUNT& | &CONTACT_NUMBER& |


  @MOBILE @Mobile_Appointment @HAPPY_PATH_MOBILE
  Scenario Outline: S9 - Patient verify the Confirm Appointment details [Mobile-Phone]

    Given I am on Confirm Appointment screen
    And I Send Appointment Request
    When I verify Appointment Request Submitted Successfully popup message
    Then I should see booked "<Appointment>" displayed under Service Tab "<Appointment_Summary>" "<Future_Date>"

    Examples:
      | Appointment | Future_Date            | Appointment_Summary                  |
      | PHONE       | &FUTURE_DATE_0_AMOUNT& | &PHONE_APPOINTMENT_SUMMARY_0_AMOUNT& |

  @MOBILE @Mobile_Appointment @HAPPY_PATH_MOBILE @KEEP_SCREEN
  Scenario Outline: S10 - Patient Booking Appointment - Video Appointment & $0 Amount [Mobile-Video]

    Given I am on MMH Home screen
    And I tap on "Book Appointment" option in home screen
    And I tap Book Appointment under Future tab
    When I enter the video Appointment "Video" "<Appointment Details>"
    Then I should see Confirm Appointment details "<Details_For_Appointment>" "<Future_Date>"


    Examples:
      | Appointment Details               | Details_For_Appointment              | Future_Date            |
      | &BOOK_VIDEO_APPOINTMENT_0_AMOUNT& | &VIDEO_APPOINTMENT_DETAILS_0_AMOUNT& | &FUTURE_DATE_0_AMOUNT& |


  @MOBILE @Mobile_Appointment @HAPPY_PATH_MOBILE
  Scenario Outline: S10 -  Patient verify the Confirm Appointment details [Mobile-Video]

    Given I am on Confirm Appointment screen
    And I Send Appointment Request
    When I verify Appointment Request Submitted Successfully popup message
    Then I should see booked "<Appointment>" displayed under Service Tab "<Appointment_Summary>" "<Future_Date>"

    Examples:
      | Appointment | Future_Date            | Appointment_Summary                  |
      | VIDEO       | &FUTURE_DATE_0_AMOUNT& | &VIDEO_APPOINTMENT_SUMMARY_0_AMOUNT& |



    ######################################################################################################
  @MOBILE @Mobile_Appointment @HAPPY_PATH_MOBILE
  Scenario Outline: S0 - Patient Booking Appointment - Video Appointment (Book Face To Face )& Pay at Health centre [Mobile]

    Given I am on MMH Home screen
    And I tap on "Book Appointment" option in home screen
    And I tap Book Appointment under Future tab
    When I enter the video Appointment "Video" "<Appointment Details>"
    And I should see Confirm Appointment details "<Details_For_Appointment>" "<Future_Date>"
    When I Send Appointment Request through pay at health centre
    Then I should see booked "<Appointment>" displayed under Service Tab "<Appointment_Summary>" "<Future_Date>"

    Examples:
      | Appointment | Appointment Details                   | Details_For_Appointment     | Future_Date                          | Appointment_Summary         |
      | VIDEO       | &BOOK_FACE_TO_FACE_VIDEO_APPOINTMENT& | &VIDEO_APPOINTMENT_DETAILS& | &FUTURE_DATE_FOR_VIDEO_FACE_TO_FACE& | &VIDEO_APPOINTMENT_SUMMARY& |


  @WEB @Mobile_Appointment @HAPPY_PATH_MOBILE
  Scenario Template: Pre-Req 1- Login as a Provider user

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address  | Password          |
      | &URL&     | &DOCTOR_EMAIL& | &DOCTOR_PASSWORD& |

  @MOBILE @Mobile_Appointment @HAPPY_PATH_MOBILE
  Scenario Outline: S2 - Patient Booking Appointment - Rule B (Phone Appointment )[ Web to Mobile Apps]

    Given As a Provider I am on HomePage and navigate to Appointment Setting page
    And I enable RuleB Radio button and I click save button then I see Saved Successfully message"<Location>"
    When As a Provider I am on HomePage and navigate to Appointment Message page
    And I select Health Center "<Health_Centre>" and I enable Patient Portal Mobile Apps Banner Message to yes
    Then I fill Patient Portal Mobile Apps Banner Heading "<Banner_Heading>" and Banner Message fields "<Banner_Message>"
    Examples:

      | Location         | Health_Centre                 | Banner_Heading   | Banner_Message   |
      | Automation1_Loc1 | &PRE_SCREENING_HEALTH_CENTRE& | &BANNER_HEADING& | &BANNER_MESSAGE& |



  @MOBILE @Mobile_Appointment @HAPPY_PATH_MOBILE
  Scenario Outline: S2 - Patient Booking Appointment - Rule B (Phone Appointment ) & Pay at Health centre [ Web to Mobile Apps]

    Given I am on MMH Home screen
    And I tap on "Appointments" option in home screen
    And I tap Book Appointment under Future tab
    And I enter the "Phone" "<Appointment Details>" based on Rule B
    And I enter the "<Contact Number>" in Confirm Appointment
    And I should see Confirm Appointment details "<Details_For_Appointment>" "<Future_Date>"
    When I Send Appointment Request through pay at health centre
    Then I should see booked "<Appointment>" displayed under Service Tab "<Appointment_Summary>" "<Future_Date>"

    Examples:
      | Appointment | Appointment Details             | Details_For_Appointment     | Future_Date              | Appointment_Summary         | Contact Number   |
      | PHONE       | &BOOK_PHONE_APPOINTMENT_RULE_B& | &PHONE_APPOINTMENT_DETAILS& | &FUTURE_DATE_FOR_RULE_A& | &PHONE_APPOINTMENT_SUMMARY& | &CONTACT_NUMBER& |

  @WEB @Mobile_Appointment @HAPPY_PATH_MOBILE
  Scenario Template: Pre-Req 1- Preparation for Group Message, Login as a Provider user

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address  | Password          |
      | &URL&     | &DOCTOR_EMAIL& | &DOCTOR_PASSWORD& |

  @MOBILE @Mobile_Appointment @HAPPY_PATH_MOBILE
  Scenario Outline: S3 - Patient Booking Appointment - Rule C (Video Appointment ) & Pay at Health centre [ Web to Mobile Apps]

    Given As a Provider I am on HomePage and navigate to Appointment Setting page
    And I enable RuleC Radio button and I click save button then I see Saved Successfully message"<Location>"
    When As a Provider I am on HomePage and navigate to Appointment Message page
    And I select Health Center "<Health_Centre>" and I enable Patient Portal Mobile Apps Banner Message to yes
    Then I fill Patient Portal Mobile Apps Banner Heading "<Banner_Heading>" and Banner Message fields "<Banner_Message>"
    Examples:

      | Location         | Health_Centre                 | Banner_Heading   | Banner_Message   |
      | Automation1_Loc1 | &PRE_SCREENING_HEALTH_CENTRE& | &BANNER_HEADING& | &BANNER_MESSAGE& |




  @MOBILE @Mobile_Appointment @HAPPY_PATH_MOBILE
  Scenario Outline: S3 - Patient Booking Appointment - Rule C (Video Appointment ) & Pay at Health centre [ Web to Mobile Apps]

    Given I am on MMH Home screen
    And I tap on "Appointments" option in home screen
    And I tap Book Appointment under Future tab
    When I enter the video Appointment "Video" "<Appointment Details>" based on Rule C
    And I should see Confirm Appointment details "<Details_For_Appointment>" "<Future_Date>"
    When I Send Appointment Request through pay at health centre
    Then I should see booked "<Appointment>" displayed under Service Tab "<Appointment_Summary>" "<Future_Date>"

    Examples:
      | Appointment | Appointment Details             | Details_For_Appointment     | Future_Date              | Appointment_Summary         |
      | VIDEO       | &BOOK_VIDEO_APPOINTMENT_RULE_C& | &VIDEO_APPOINTMENT_DETAILS& | &FUTURE_DATE_FOR_RULE_C& | &VIDEO_APPOINTMENT_SUMMARY& |

  @WEB @Mobile_Appointment @HAPPY_PATH_MOBILE
  Scenario Template: Pre-Req 1- Preparation for Group Message, Login as a Provider user

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address  | Password          |
      | &URL&     | &DOCTOR_EMAIL& | &DOCTOR_PASSWORD& |

  @MOBILE @Mobile_Appointment1 @HAPPY_PATH_MOBILE
  Scenario Outline: S4 - Patient Booking Appointment - Rule D (Book Face to Face ) & Pay at Health centre [ Web to Mobile Apps]

    Given As a Provider I am on HomePage and navigate to Appointment Setting page
    And I enable RuleD Radio button and I click save button then I see Saved Successfully message"<Location>"
    When As a Provider I am on HomePage and navigate to Appointment Message page
    And I select Health Center "<Health_Centre>" and I enable Patient Portal Mobile Apps Banner Message to yes
    Then I fill Patient Portal Mobile Apps Banner Heading "<Banner_Heading>" and Banner Message fields "<Banner_Message>"
    Examples:

      | Location         | Health_Centre                 | Banner_Heading   | Banner_Message   |
      | Automation1_Loc1 | &PRE_SCREENING_HEALTH_CENTRE& | &BANNER_HEADING& | &BANNER_MESSAGE& |



  @MOBILE @Mobile_Appointment1 @HAPPY_PATH_MOBILE
  Scenario Outline: S4 - Patient Booking Appointment - Video Appointment (Book Face To Face )& Pay at Health centre [Web to Mobile Apps]

    Given I am on MMH Home screen
    And I tap on "Appointments" option in home screen
    And I tap Book Appointment under Future tab
    When I enter the video Appointment "Video" "<Appointment Details>" based on Rule D
    And I should see Confirm Appointment details "<Details_For_Appointment>" "<Future_Date>"
    When I Send Appointment Request through pay at health centre
    Then I should see booked "<Appointment>" displayed under Service Tab "<Appointment_Summary>" "<Future_Date>"

    Examples:
      | Appointment | Appointment Details                   | Details_For_Appointment     | Future_Date                          | Appointment_Summary         |
      | VIDEO       | &BOOK_FACE_TO_FACE_VIDEO_APPOINTMENT& | &VIDEO_APPOINTMENT_DETAILS& | &FUTURE_DATE_FOR_VIDEO_FACE_TO_FACE& | &VIDEO_APPOINTMENT_SUMMARY& |

  @WEB @Mobile_Appointment1 @HAPPY_PATH_MOBILE
  Scenario Template: Pre-Req 1- Preparation for Group Message, Login as a Provider user

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address  | Password          |
      | &URL&     | &DOCTOR_EMAIL& | &DOCTOR_PASSWORD& |

  @MOBILE @Mobile_Appointment1 @HAPPY_PATH_MOBILE
  Scenario Outline: S5 - Patient Booking Appointment - Rule E Scenario 1 (Visit Appointment ) & Pay at Health centre [ Web to Mobile Apps]

    Given As a Provider I am on HomePage and navigate to Appointment Setting page
    And I enable RuleE Radio button and I click restrict providers checkbox"<Location>" click save button then I see Saved Successfully message"<Restrict_Provider_Details>"
    When As a Provider I am on HomePage and navigate to Appointment Message page
    And I select Health Center "<Health_Centre>" and I enable Patient Portal Mobile Apps Banner Message to yes
    Then I fill Patient Portal Mobile Apps Banner Heading "<Banner_Heading>" and Banner Message fields "<Banner_Message>"
    Examples:

      | Location         | Health_Centre                 | Banner_Heading   | Banner_Message   | Restrict_Provider_Details |
      | Automation1_Loc1 | &PRE_SCREENING_HEALTH_CENTRE& | &BANNER_HEADING& | &BANNER_MESSAGE& | &RESTRICT_PROVIDER_DATA&  |




  @MOBILE @Mobile_Appointment1 @HAPPY_PATH_MOBILE
  Scenario Outline: S5 - Patient Booking Appointment - Rule E Scenario 1 (Visit Appointment ) & Pay at Health centre [ Web to Mobile Apps]

    Given I am on MMH Home screen
    And I tap on "Appointments" option in home screen
    And I tap Book Appointment under Future tab
    And I enter the "Visit" "<Appointment Details>" based on Rule A
    And I should see Confirm Appointment details "<Details_For_Appointment>" "<Future_Date>"
    When I Send Appointment Request through pay at health centre
    Then I should see booked "<Appointment>" displayed under Service Tab "<Appointment_Summary>" "<Future_Date>"

    Examples:
      | Appointment | Appointment Details      | Details_For_Appointment     | Future_Date   | Appointment_Summary         |
      | VISIT       | &BOOK_VISIT_APPOINTMENT& | &VISIT_APPOINTMENT_DETAILS& | &FUTURE_DATE& | &VISIT_APPOINTMENT_SUMMARY& |

  @WEB @Mobile_Appointment1 @HAPPY_PATH_MOBILE
  Scenario Template: Pre-Req 1- Preparation for Group Message, Login as a Provider user

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address  | Password          |
      | &URL&     | &DOCTOR_EMAIL& | &DOCTOR_PASSWORD& |

  @MOBILE @Mobile_Appointment1 @HAPPY_PATH_MOBILE
  Scenario Outline: S6 - Patient Booking Appointment - Rule E Scenario 2 (Phone Appointment ) & Pay at Health centre [ Web to Mobile Apps]

    Given As a Provider I am on HomePage and navigate to Appointment Setting page
    And I enable RuleE Radio button and I click restrict providers checkbox"<Location>" click save button then I see Saved Successfully message"<Restrict_Provider_Details>"
    When As a Provider I am on HomePage and navigate to Appointment Message page
    And I select Health Center "<Health_Centre>" and I enable Patient Portal Mobile Apps Banner Message to yes
    Then I fill Patient Portal Mobile Apps Banner Heading "<Banner_Heading>" and Banner Message fields "<Banner_Message>"
    Examples:

      | Location         | Health_Centre                 | Banner_Heading   | Banner_Message   | Restrict_Provider_Details |
      | Automation1_Loc1 | &PRE_SCREENING_HEALTH_CENTRE& | &BANNER_HEADING& | &BANNER_MESSAGE& | &RESTRICT_PROVIDER_DATA&  |




  @MOBILE @Mobile_Appointment1 @HAPPY_PATH_MOBILE
  Scenario Outline: S6 - Patient Booking Appointment - Rule E Scenario 2 (Phone Appointment ) & Pay at Health centre [ Web to Mobile Apps]

    Given I am on MMH Home screen
    And I tap on "Appointments" option in home screen
    And I tap Book Appointment under Future tab
    And I enter the "Phone" "<Appointment Details>" based on Rule B
    And I enter the "<Contact Number>" in Confirm Appointment
    And I should see Confirm Appointment details "<Details_For_Appointment>" "<Future_Date>"
    When I Send Appointment Request through pay at health centre
    Then I should see booked "<Appointment>" displayed under Service Tab "<Appointment_Summary>" "<Future_Date>"

    Examples:
      | Appointment | Appointment Details             | Details_For_Appointment     | Future_Date              | Appointment_Summary         | Contact Number   |
      | PHONE       | &BOOK_PHONE_APPOINTMENT_RULE_E& | &PHONE_APPOINTMENT_DETAILS& | &FUTURE_DATE_FOR_RULE_C& | &PHONE_APPOINTMENT_SUMMARY& | &CONTACT_NUMBER& |

  @WEB @Mobile_Appointment1 @HAPPY_PATH_MOBILE
  Scenario Template: Pre-Req 1- Preparation for Group Message, Login as a Provider user

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address  | Password          |
      | &URL&     | &DOCTOR_EMAIL& | &DOCTOR_PASSWORD& |

  @MOBILE @Mobile_Appointment1 @HAPPY_PATH_MOBILE
  Scenario Template:S7- Disable Pre-Screening Covid PopUp & verify Patient Side Pre Screening Popup Not Displayed

    Given As a Provider I am on HomePage and navigate to  Pre-Screening Settings
    And I click Systems Menu and I navigating to Pre-Screening Settings page
    And I click Edit button to select "<Health_Centre>" and "<Location>" and Disable Appointment Pre-Screening Popup
    Given I am on MMH Home screen
    And I tap on "Appointments" option in home screen
    And I tap Book Appointment under Future tab
    And I enter the "Visit" "<Appointment Details>" verify Pre Screening Popup Not Displayed
    Examples:
      | Health_Centre                 | Location        | Appointment Details      |
      | &PRE_SCREENING_HEALTH_CENTRE& | &PRE_SCREENING& | &BOOK_VISIT_APPOINTMENT& |


  @MOBILE @Mobile_Appointment1 @HAPPY_PATH_MOBILE
  Scenario Template:S8-Enable Pre-Screening Covid PopUp & verify Patient Side Pre Screening Popup Displayed

    Given As a Provider I am on HomePage and navigate to  Pre-Screening Settings
    And I click Systems Menu and I navigating to Pre-Screening Settings page
    And I click Edit button to select "<Health_Centre>" and "<Location>" and Enable Appointment Pre-Screening Popup
    Given I am on MMH Home screen
    And I tap on "Appointments" option in home screen
    And I tap Book Appointment under Future tab
    And I enter the "Visit" "<Appointment Details>" verify Pre Screening Popup Displayed
    Examples:
      | Health_Centre                 | Location        | Appointment Details      |
      | &PRE_SCREENING_HEALTH_CENTRE& | &PRE_SCREENING& | &BOOK_VISIT_APPOINTMENT& |

  @WEB @Mobile_Appointment1 @HAPPY_PATH_MOBILE
  Scenario Template: Pre-Req 1- Preparation for Group Message, Login as a Provider user

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address  | Password          |
      | &URL&     | &DOCTOR_EMAIL& | &DOCTOR_PASSWORD& |


  @MOBILE @Mobile_Appointment1 @HAPPY_PATH_MOBILE
  Scenario Outline: S1 - Patient Booking Appointment - Rule A (Visit Appointment )[ Web to Mobile Apps]

    Given As a Provider I am on HomePage and navigate to Appointment Setting page
    And I enable RuleA Radio button and I click save button then I see Saved Successfully message"<Location>"
    When As a Provider I am on HomePage and navigate to Appointment Message page
    And I select Health Center "<Health_Centre>" and I enable Patient Portal Mobile Apps Banner Message to yes
    Then I fill Patient Portal Mobile Apps Banner Heading "<Banner_Heading>" and Banner Message fields "<Banner_Message>"
    Examples:

      | Location         | Health_Centre                 | Banner_Heading   | Banner_Message   |
      | Automation1_Loc1 | &PRE_SCREENING_HEALTH_CENTRE& | &BANNER_HEADING& | &BANNER_MESSAGE& |



  @MOBILE @Mobile_Appointment1 @HAPPY_PATH_MOBILE
  Scenario Outline: S1 - Patient Booking Appointment - Rule A (Visit Appointment ) & Pay at Health centre [ Web to Mobile Apps]

    Given I am on MMH Home screen
    And I tap on "Appointments" option in home screen
    And I tap Book Appointment under Future tab
    And I enter the "Visit" "<Appointment Details>" based on Rule A
    And I should see Confirm Appointment details "<Details_For_Appointment>" "<Future_Date>"
    When I Send Appointment Request through pay at health centre
    Then I should see booked "<Appointment>" displayed under Service Tab "<Appointment_Summary>" "<Future_Date>"

    Examples:
      | Appointment | Appointment Details             | Details_For_Appointment     | Future_Date              | Appointment_Summary         |
      | VISIT       | &BOOK_VISIT_APPOINTMENT_RULE_A& | &VISIT_APPOINTMENT_DETAILS& | &FUTURE_DATE_FOR_RULE_A& | &VISIT_APPOINTMENT_SUMMARY& |


  @WEB @Mobile_Appointment1 @HAPPY_PATH_MOBILE
  Scenario Template: Pre-Req 1- Preparation for Group Message, Login as a Provider user

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address  | Password          |
      | &URL&     | &DOCTOR_EMAIL& | &DOCTOR_PASSWORD& |

  @MOBILE @Mobile_Appointment1 @HAPPY_PATH_MOBILE
  Scenario Outline: S9 - Patient Booking Appointment - Reason For Appointment is Mandatory (Book Video Appointment ) [ Web to Mobile Apps]

    Given As a Provider I am on HomePage and navigate to Appointment Setting page
    And I enable allow to Reason For Appointment is Mandatory yes radio button"<Location>" and click save button then I see Saved Successfully message

    Examples:
      | Location         |  |
      | Automation1_Loc1 |  |



  @MOBILE @Mobile_Appointment1 @HAPPY_PATH_MOBILE
  Scenario Outline: S9 - Patient Booking Appointment - Video Appointment(Book Video Appointment) & Pay at Health centre [Mobile]

    Given I am on MMH Home screen
    And I tap on "Appointments" option in home screen
    And I tap Book Appointment under Future tab
    When I enter the video Appointment "Video" "<Appointment Details>" based on Family Member
    And I should see Confirm Appointment details "<Details_For_Appointment>" "<Future_Date>"
    When I Send Appointment Request through pay at health centre
    Then I should see booked "<Appointment>" displayed under Service Tab "<Appointment_Summary>" "<Future_Date>"

    Examples:
      | Appointment | Appointment Details             | Details_For_Appointment     | Future_Date              | Appointment_Summary         |
      | VIDEO       | &BOOK_VIDEO_APPOINTMENT_REASON& | &VIDEO_APPOINTMENT_DETAILS& | &FUTURE_DATE_FOR_RULE_C& | &VIDEO_APPOINTMENT_SUMMARY& |

  @MOBILE @Mobile_Appointment1 @HAPPY_PATH_MOBILE
  Scenario Outline: S10 - Patient Booking Appointment - Visit Appointment & Pay at Health centre [Mobile]

    Given I am on MMH Home screen
    And I tap on "Appointments" option in home screen
    And I tap Book Appointment under Future tab
    And I enter the "Visit" "<Appointment Details>"
    And I should see Confirm Appointment details "<Details_For_Appointment>" "<Future_Date>"
    When I Send Appointment Request through pay at health centre
    Then I should see booked "<Appointment>" displayed under Service Tab "<Appointment_Summary>" "<Future_Date>"


    Examples:
      | Appointment | Appointment Details             | Details_For_Appointment     | Future_Date              | Appointment_Summary         |
      | VISIT       | &BOOK_VISIT_APPOINTMENT_RULE_C& | &VISIT_APPOINTMENT_DETAILS& | &FUTURE_DATE_FOR_RULE_C& | &VISIT_APPOINTMENT_SUMMARY& |


  @MOBILE @Mobile_Appointment1 @HAPPY_PATH_MOBILE
  Scenario: Pre-Req - Doctor Sending Message

    Given I am on MMH Home screen
    Then I tap on logout icon in Home screen


  # ---------- ALEX V3 booking (HP-APT-05.x and 07), ALEX patient at Rainbow Medical Centre ----------
  # Needs service based booking to be off for the health centre: with it on, the app asks for a service first.
  # MMH allows only a few appointments per patient and day. Each case books its own free day and moves on when a
  # day is full. 05.03 has to take the earliest day, so the other cases leave that day alone.
  # Not covered: the PMS Appointment Book cannot be opened from the phone. "Approved" is the status the app shows.

  @MOBILE @Mobile_Alex_Appointment @HAPPY_PATH_MOBILE @HP-APT-05.01
  Scenario: HP-APT-05.01 - Book with My usual provider and pay at the health centre

    Given the patient is on the signed-in MMH Home screen for health records
    And I tap on "Book Appointment" option in home screen
    And I tap Book Appointment under Future tab
    When I book an ALEX appointment "My usual provider" on free day 2 with "Dr.GP1" at "Rainbow Medical Centre Loc1" as "In-person" for the reason "fever"
    Then the ALEX Confirm page shows the chosen provider, date and time with "Rainbow Medical Centre Loc1", "In-person" and "fever"
    When I accept the terms and confirm the ALEX appointment with Pay at Health Centre
    Then the ALEX appointment is listed under Future as "Approved" at "Rainbow Medical Centre Loc1" for "fever"


  @MOBILE @Mobile_Alex_Appointment @HAPPY_PATH_MOBILE @HP-APT-05.02
  Scenario: HP-APT-05.02 - Book By provider and pay at the health centre

    Given the patient is on the signed-in MMH Home screen for health records
    And I tap on "Book Appointment" option in home screen
    And I tap Book Appointment under Future tab
    When I book an ALEX appointment "By provider" on free day 3 with "Dr Beta" at "Rainbow Medical Centre Loc1" as "In-person" for the reason "fever"
    Then the ALEX Confirm page shows the chosen provider, date and time with "Rainbow Medical Centre Loc1", "In-person" and "fever"
    When I accept the terms and confirm the ALEX appointment with Pay at Health Centre
    Then the ALEX appointment is listed under Future as "Approved" at "Rainbow Medical Centre Loc1" for "fever"


  @MOBILE @Mobile_Alex_Appointment @HAPPY_PATH_MOBILE @HP-APT-05.03
  Scenario: HP-APT-05.03 - Book By earliest available and pay at the health centre

    Given the patient is on the signed-in MMH Home screen for health records
    And I tap on "Book Appointment" option in home screen
    And I tap Book Appointment under Future tab
    When I book an ALEX appointment "By earliest available" on free day 1 with "the first free provider" at "Rainbow Medical Centre Loc1" as "In-person" for the reason "fever"
    Then the ALEX Confirm page shows the chosen provider, date and time with "Rainbow Medical Centre Loc1", "In-person" and "fever"
    When I accept the terms and confirm the ALEX appointment with Pay at Health Centre
    Then the ALEX appointment is listed under Future as "Approved" at "Rainbow Medical Centre Loc1" for "fever"


  @MOBILE @Mobile_Alex_Appointment @HAPPY_PATH_MOBILE @HP-APT-05.04
  Scenario: HP-APT-05.04 - Book By location, where only its own providers are listed

    Given the patient is on the signed-in MMH Home screen for health records
    And I tap on "Book Appointment" option in home screen
    And I tap Book Appointment under Future tab
    And I look up ALEX times at "Rainbow Medical Centre Loc1" for the reason "fever" then "Rainbow Doctor Loc1" is listed and "Dr. Ben Sam Loc3" is not
    And the patient is on the signed-in MMH Home screen for health records
    And I tap on "Book Appointment" option in home screen
    And I tap Book Appointment under Future tab
    When I book an ALEX appointment "By location" on free day 4 with "Dr. Hilary Goh" at "Rainbow Medical Centre Loc1" as "In-person" for the reason "fever"
    Then the ALEX Confirm page shows the chosen provider, date and time with "Rainbow Medical Centre Loc1", "In-person" and "fever"
    When I accept the terms and confirm the ALEX appointment with Pay at Health Centre
    Then the ALEX appointment is listed under Future as "Approved" at "Rainbow Medical Centre Loc1" for "fever"


  @MOBILE @Mobile_Alex_Appointment @HAPPY_PATH_MOBILE @HP-APT-07
  Scenario: HP-APT-07 - Flexible slots can be Visit, Video or Phone, book one as Video

    Given the patient is on the signed-in MMH Home screen for health records
    And I tap on "Book Appointment" option in home screen
    And I tap Book Appointment under Future tab
    And ALEX times at "Rainbow Medical Centre Loc1" for the reason "fever" can be booked as "In-person", "Video" and "Phone"
    And the patient is on the signed-in MMH Home screen for health records
    And I tap on "Book Appointment" option in home screen
    And I tap Book Appointment under Future tab
    When I book an ALEX appointment "By location" on free day 5 with "Rainbow Doctor Loc1" at "Rainbow Medical Centre Loc1" as "Video" for the reason "fever"
    Then the ALEX Confirm page shows the chosen provider, date and time with "Rainbow Medical Centre Loc1", "Video" and "fever"
    When I accept the terms and confirm the ALEX appointment with Pay at Health Centre
    Then the ALEX appointment is listed under Future as "Approved" at "Rainbow Medical Centre Loc1" for "fever"
