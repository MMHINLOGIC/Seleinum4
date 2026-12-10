Feature: Appointment Setting


  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING
  Scenario Template: Prep- Canceling all the appointments

    Given As a user I am on HomePage
    And I navigate to the "<Appointment>" Future Appointments page
    And I canceling all the available appointments

    Examples:
      | Appointment           |
      | Upcoming Appointments |

  @WEB @PROVIDER_FOOTER_LINK @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click Provider SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-01.06 @PP-APC-02.02 @PP-APC-02.04 @PP-APC-02.06 @PP-APC-02.22 @PP-PAY-02.02
  Scenario Template:S2-Provider Enable Rule B verify Patient Book Phone Appointment based on Rule B (Default Location with Default Provider) & (Default Location with Any Provider)

    Given As a Provider I am on HomePage and navigate to Appointment Setting page
    And I enable RuleB Radio button and I click save button then I see Saved Successfully message"<Location>"
    And I enable allow to book friends No radio button"<Location>" and click save button then I see Saved Successfully message
    When I click Edit button to select "<Health_Centre>" and "<PRE_SCREENING_LOCATION>" and Disable Appointment Pre-Screening Popup
    And As a Provider I am on HomePage and navigate to online payments setting page
    And I Enable Online Payments for Appointments by clicking No button and click the save button "<Location>"
    Then I navigate to Appointment setting page verify the Payonline or Payhealthcentre options Not displayed
    And I select Minimum notice for Cancellation and I click save button then I see Saved Successfully message"<SET_MINIMUM_DATA>"
    And I Disable Additional Assistance Textbox and Enable Accident Yes Button

    Examples:
      | Location   | Health_Centre                 | PRE_SCREENING_LOCATION | SET_MINIMUM_DATA               |
      | &LOCATION& | &PRE_SCREENING_HEALTH_CENTRE& | &PRE_SCREENING&        | &APPOINTMENT_SET_MINIMUM_DATA& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |



  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-01.06 @PP-APC-02.02 @PP-APC-02.04 @PP-APC-02.06 @PP-PAY-02.02
  Scenario Template:S2- verify Patient Booked (Payment) Phone Appointment based on Rule B (Any Location with Any Provider) and Verify the Appointments Booking Status

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment select any provider with any Location
    And I enter the phone appointment details "<Default_Location_with_Default_Provider_Appointment_Details>" and Verify the Rule B Default Location Default ProviderName and payment "<Automation_Practice_Loc1_Doctor_Name>" "<Appointment_Is_For_Details>"
    When I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>" and I should see booked appointment displayed under the future tab "<Appointment_Summary>"
    And As a user I am on Patient Portal login Page and I enter "<Patient_User_Login>" and "<Password>" For Beta I should see user successfully logs in to the MMH portal
    Then I navigate to the "<Appointment>" Future Appointments page click cancel button for the created appointment "<Appointment_Cancel_Button>"
    And I click cancel your appointment button Very the Appointment cancelled message "<Appointment_After_Cancel>"

    Examples:
      | Automation_Practice_Loc1_Doctor_Name | Details_For_Appointment                   | Future_Date   | Appointment_Summary                       | Patient_User_Login   | Password   | Appointment           | Appointment_Cancel_Button                      | Appointment_After_Cancel              | Payment_Option   | Default_Location_with_Default_Provider_Appointment_Details      | Appointment_Is_For_Details    |
      | &AUTOMATION_PRACTICE1_DOCTOR_NAMES&  | &AUTO_PRA_LOC1_PHONE_APPOINTMENT_DETAILS& | &FUTURE_DATE& | &AUTO_PRA_LOC1_PHONE_APPOINTMENT_SUMMARY& | &PATIENT_USER_LOGIN& | &PASSWORD& | Upcoming Appointments | &AUTO_PRA_LOC1_APPOINTMENT_DETAILS_FOR_CANCEL& | &APPOINTMENT_DETAILS_AFTER_CANCELLED& | &PAYMENT_OPTION& | &DEFAULT_LOCATION_WITH_DEFAULT_PROVIDER_BOOK_PHONE_APPOINTMENT& | &APPOINTMENT_IS_FOR_DROPDOWN& |


  @WEB @PROVIDER_FOOTER_LINK @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click Provider SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-01.01 @PP-APC-02.01 @PP-APC-02.03 @PP-APC-02.06 @PP-APC-02.12 @PP-APC-02.19 @PP-APC-02.22 @PP-PAY-02.01
  Scenario Template:S1-Provider Enable Rule A verify Patient Booked (Payment) Visit Appointment based on Rule A (Any Location with Any Provider) and Verify the Appointments Booking Status

    Given As a Provider I am on HomePage and navigate to Appointment Setting page
    And I enable RuleA Radio button and I click save button then I see Saved Successfully message"<Location>"
    And I enable allow to book friends yes radio button"<Location>" and click save button then I see Saved Successfully message
    When I click Edit button to select "<Health_Centre>" and "<PRE_SCREENING_LOCATION>" and Enable Appointment Pre-Screening Popup
    And As a Provider I am on HomePage and navigate to online payments setting page
    And I Enable Online Payments for Appointments by clicking Yes button and click the save button "<Location>"
    Then I navigate to Appointment setting page verify the Payonline or Payhealthcentre options displayed
    And I select Minimum notice for Cancellation and I click save button then I see Saved Successfully message"<SET_MINIMUM_DATA>"
    And I Enable Additional Assistance Textbox and Enable Accident Yes Button

    Examples:
      | Location   | Health_Centre                 | SET_MINIMUM_DATA               | PRE_SCREENING_LOCATION |
      | &LOCATION& | &PRE_SCREENING_HEALTH_CENTRE& | &APPOINTMENT_SET_MINIMUM_DATA& | &PRE_SCREENING&        |


  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-01.01 @PP-APC-02.01 @PP-APC-02.03 @PP-APC-02.06 @PP-APC-02.19 @PP-PAY-02.01
  Scenario Template:S1- verify Patient Booked (Payment) Visit Appointment based on Rule A (Any Location with Any Provider) and Verify the Appointments Booking Status

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment select any provider with any Location
    And I enter the visit appointment details "<Any_Location_with_Any_Provider_Appointment_Details>" and Verify the Any Locations Any ProviderName and payments "<Automation_Practice_Loc1_Doctor_Name>" "<Automation_Practice_Loc2_Doctor_Name>" "<Appointment_Is_For_Details>" "<Appointment_Details>"
    When I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>" and I should see booked appointment displayed under the future tab "<Appointment_Summary>"
    And As a user I am on Patient Portal login Page and I enter "<Patient_User_Login>" and "<Password>" For Beta I should see user successfully logs in to the MMH portal
    When I navigate to the "<Appointment>" Future Appointments page click cancel button for the created appointment "<Appointment_Cancel_Button>"
    And I click cancel your appointment button Very the Appointment cancelled message "<Appointment_After_Cancel>"

    Examples:
      | Any_Location_with_Any_Provider_Appointment_Details      | Automation_Practice_Loc1_Doctor_Name | Automation_Practice_Loc2_Doctor_Name     | Details_For_Appointment                   | Future_Date   | Appointment_Summary                       | Patient_User_Login   | Password   | Appointment           | Appointment_Cancel_Button                      | Appointment_After_Cancel              | Appointment_Is_For_Details    | Appointment_Details                         |
      | &ANY_LOCATION_WITH_ANY_PROVIDER_BOOK_VISIT_APPOINTMENT& | &AUTOMATION_PRACTICE1_DOCTOR_NAMES&  | &AUTOMATION_PRACTICE1_LOC2_DOCTOR_NAMES& | &AUTO_PRA_LOC2_VISIT_APPOINTMENT_DETAILS& | &FUTURE_DATE& | &AUTO_PRA_LOC2_VISIT_APPOINTMENT_SUMMARY& | &PATIENT_USER_LOGIN& | &PASSWORD& | Upcoming Appointments | &AUTO_PRA_LOC2_APPOINTMENT_DETAILS_FOR_CANCEL& | &APPOINTMENT_DETAILS_AFTER_CANCELLED& | &APPOINTMENT_IS_FOR_DROPDOWN& | &FRIENDS_AND_FAMILY_BOOK_VISIT_APPOINTMENT& |


  @WEB @PROVIDER_FOOTER_LINK @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click Provider SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-01.11 @PP-APC-02.18
  Scenario Template:S3-Provider Enable Rule C verify Patient Booked (Payment) Video (Book to Video ) Appointment based on Rule C (Any Location with Any Provider) and Verify the Appointments Booking Status

    Given As a Provider I am on HomePage and navigate to Appointment Setting page
    And I enable RuleC Radio button and I click save button then I see Saved Successfully message"<Location>"
    When As a Provider I am on HomePage and navigate to Video Consultations Setting page
    And I enable face to face appointment on a Video Consultation slot by clicking No button and I click save button then I see Saved Successfully message"<Location>"
    And I navigate to Appointment setting page verify the Payonline or Payhealthcentre options displayed choose the Pay online Option

    Examples:
      | Location   |
      | &LOCATION& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |


  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-01.11 @PP-APC-02.18
  Scenario Template:S3- verify Patient Booked (Payment) Video (Book to Video ) Appointment based on Rule c (Any Location with Any Provider) and Verify the Appointments Booking Status

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment select Default Location with Default Provider
    And I enter the video appointment details "<Default_Location_with_Default_Provider_Video_Appointment_Details_Rule_c>" and Verify the Default Location Default ProviderName and payment "<Automation_Practice_Loc1_Doctor_Name>"
    When I navigate to Book Appointment Page Enter the Video Appointments Detail then verify Book Appointment Popup is not Displayed "<Appointment_Details>"
    And I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>"
    And I select payment option "<Payment_Option>" and I accept the terms & conditions and confirm my booking
    Then I see page navigated to the payment option and I enter the card details and confirm payment "<Payment_Details>"
    And I should see payment has been processed successfully with appointment details "<Card_Details_Verification>" "<Future_Date>"

    Examples:
      | Automation_Practice_Loc1_Doctor_Name | Default_Location_with_Default_Provider_Video_Appointment_Details_Rule_c | Automation_Practice_Loc1_Doctor_Name | Appointment_Details      | Details_For_Appointment     | Future_Date   | Payment_Option   | Payment_Details | Card_Details_Verification  |
      | &AUTOMATION_PRACTICE1_DOCTOR_NAMES&  | &DEFAULT_LOCATION_WITH_DEFAULT_PROVIDER_BOOK_VIDEO_APPOINTMENT_RULE_C&  | &AUTOMATION_PRACTICE1_DOCTOR_NAMES&  | &BOOK_VIDEO_APPOINTMENT& | &VIDEO_APPOINTMENT_DETAILS& | &FUTURE_DATE& | &PAYMENT_OPTION& | &CARD_DETAILS&  | &CARD_APPOINTMENT_DETAILS& |

  @WEB @PROVIDER_FOOTER_LINK @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click Provider SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-01.15
  Scenario Template:S4-Provider Enable Rule D verify Patient Booked (Payment) Video (Book to Video ) Appointment based on Rule D (Any Location with Any Provider) and Verify the Appointments Booking Status

    Given As a Provider I am on HomePage and navigate to Appointment Setting page
    And I enable RuleD Radio button and I click save button then I see Saved Successfully message"<Location>"
    When As a Provider I am on HomePage and navigate to Video Consultations Setting page
    And I enable face to face appointment on a Video Consultation slot by clicking yes button and I click save button then I see Saved Successfully message"<Location>"
    Then I navigate to Appointment setting page verify the Payonline or Payhealthcentre options displayed and choose Payhealthcentre option

    Examples:
      | Location   |
      | &LOCATION& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-01.15
  Scenario Template:S4- verify Patient Booked (Payment) Video (Book to Video ) Appointment based on Rule D (Any Location with Any Provider) and Verify the Appointments Booking Status

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment select Default Location with Default Provider
    And I enter the video appointment details "<Default_Location_with_Default_Provider_Video_Appointment_Details_Rule_c>" and Verify the Default Location Default ProviderName and payment "<Automation_Practice_Loc1_Doctor_Name>"
    And I navigate to Book Appointment Page Enter the Video Appointments Detail "<Appointment_Details>"
    When I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>" and I should see booked appointment displayed under the future tab "<Appointment_Summary>"
    And As a user I am on Patient Portal login Page and I enter "<Patient_User_Login>" and "<Password>" For Beta I should see user successfully logs in to the MMH portal
    When I navigate to the "<Appointment>" Future Appointments page click cancel button for the created appointment "<Appointment_Cancel_Button>"
    And I click cancel your appointment button Very the Appointment cancelled message "<Appointment_After_Cancel>"

    Examples:
      | Automation_Practice_Loc1_Doctor_Name | Default_Location_with_Default_Provider_Video_Appointment_Details_Rule_c | Automation_Practice_Loc1_Doctor_Name | Appointment_Details      | Details_For_Appointment     | Future_Date   | Payment_Option   | Patient_User_Login   | Password   | Appointment_Summary         | Appointment           | Appointment_Cancel_Button                      | Appointment_After_Cancel              |
      | &AUTOMATION_PRACTICE1_DOCTOR_NAMES&  | &DEFAULT_LOCATION_WITH_DEFAULT_PROVIDER_BOOK_VIDEO_APPOINTMENT_RULE_C&  | &AUTOMATION_PRACTICE1_DOCTOR_NAMES&  | &BOOK_VIDEO_APPOINTMENT& | &VIDEO_APPOINTMENT_DETAILS& | &FUTURE_DATE& | &PAYMENT_OPTION& | &PATIENT_USER_LOGIN& | &PASSWORD& | &VIDEO_APPOINTMENT_SUMMARY& | Upcoming Appointments | &AUTO_PRA_LOC1_APPOINTMENT_DETAILS_FOR_CANCEL& | &APPOINTMENT_DETAILS_AFTER_CANCELLED& |


  @WEB @PROVIDER_FOOTER_LINK @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click Provider SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-01.17 @PP-APC-01.18 @PP-APC-01.19
  Scenario Template:S5-Provider Enable Rule E verify Patient Book Visit Appointment based on Rule E Check Restricted provider are not displayed

    Given As a Provider I am on HomePage and navigate to Appointment Setting page
    And I enable RuleE Radio button and I click restrict providers checkbox"<Location>" click save button then I see Saved Successfully message"<Restrict_Provider_Details>"

    Examples:
      | Restrict_Provider_Details | Location   |
      | &RESTRICT_PROVIDER_DATA&  | &LOCATION& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-01.17 @PP-APC-01.18 @PP-APC-01.19
  Scenario Template:S5-Provider Enable Rule E verify Patient Book Visit Appointment based on Rule E Check Restricted provider are not displayed

    And As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    When I navigate to Book Appointment select Default Location "<Location>" "<Healthcentre>"
    And I Check restricted providers are not visible for phone and video appointments made online "<Restrict_Provider_Details>"
    Then I navigate to Book Appointment select Default Provider based on Rule E
    And I enter the visit appointment details "<Default_Location_with_Default_Provider_Appointment_Details>" and Verify Restricted providers are not displayed Check Payments "<Automation_Practice_Loc1_Doctor_Name>"


    Examples:
      | Location   | Healthcentre    | Restrict_Provider_Details | Default_Location_with_Default_Provider_Appointment_Details             | Automation_Practice_Loc1_Doctor_Name |
      | &LOCATION& | &HEALTH_CENTER& | &RESTRICT_PROVIDER_DATA&  | &DEFAULT_LOCATION_WITH_DEFAULT_PROVIDER_BOOK_VISIT_APPOINTMENT_RULE_C& | &AUTOMATION_PRACTICE1_DOCTOR_NAMES&  |

  @WEB @PROVIDER_FOOTER_LINK @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click Provider SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-01.17 @PP-APC-01.18 @PP-APC-01.19
  Scenario Template:S6-Provider Enable Rule E verify Patient Book Visit Appointment based on Rule E Check Not Restricted provider are displayed

    Given As a Provider I am on HomePage and navigate to Appointment Setting page
    And I enable RuleE Radio button and I check Non restrict providers checkbox"<Location>"and click save button then I see Saved Successfully message"<Restrict_Provider_Details>"

    Examples:
      | Location   | Restrict_Provider_Details    |
      | &LOCATION& | &NON_RESTRICT_PROVIDER_DATA& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-01.17 @PP-APC-01.18 @PP-APC-01.19
  Scenario Template:S6-Provider Enable Rule E verify Patient Book Visit Appointment based on Rule E Check Not Restricted provider are displayed

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment select Default Location "<Location>" "<Healthcentre>"
    When I Check not restricted providers are visible for phone and video appointments made online "<Restrict_Provider_Details>"
    Then I navigate to Book Appointment select Default Provider based on Rule E
    And I enter the visit appointment details "<Default_Location_with_Default_Provider_Appointment_Details>" and Verify Restricted providers are displayed Check Payments "<Automation_Practice_Loc1_Doctor_Name>"


    Examples:
      | Location   | Healthcentre    | Restrict_Provider_Details    | Default_Location_with_Default_Provider_Appointment_Details             | Automation_Practice_Loc1_Doctor_Name |
      | &LOCATION& | &HEALTH_CENTER& | &NON_RESTRICT_PROVIDER_DATA& | &DEFAULT_LOCATION_WITH_DEFAULT_PROVIDER_BOOK_VISIT_APPOINTMENT_RULE_C& | &AUTOMATION_PRACTICE1_DOCTOR_NAMES&  |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-01.20
  Scenario Template:S7-Rule E Easy Booking - verify the default provider and the non restricted providers are offered

    Given As a user I am on HomePage
    And As a user I am on Patient HomePage and I logout from the Patient login
    And I Enter the Location in search box and I verify the created Appointment "<Location>"
    And I click the Book Now button "<Location>"
    When I enter the APC Easy Booking reason "<Reason>" and appointment type "<Appointment_Type>"
    Then the APC Easy Booking page offers the providers "<Offered_Providers>"

    Examples:
      | Location                 | Reason      | Appointment_Type | Offered_Providers |
      | &PRE_SCREENING_LOCATION& | A new issue | Visit            | GP2WHITE          |

  @WEB @PROVIDER_FOOTER_LINK @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click Provider SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-01.02 @PP-APC-01.03 @PP-APC-01.04
  Scenario Template:S8-Provider Enable Rule A (Any Location with Any Provider) for Phone, Video and Easy Booking

    Given As a Provider I am on HomePage and navigate to Appointment Setting page
    When I enable RuleA Radio button and I click save button then I see Saved Successfully message"<Location>"
    Then I save the provider APC Appointment Settings and see the changes saved message

    Examples:
      | Location   |
      | &LOCATION& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-01.02
  Scenario Template:S8-Rule A verify Patient Book Phone Appointment (Any Location with Any Provider) and Verify the Appointments Booking Status

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment select any provider with any Location
    And I enter the phone appointment details "<Any_Location_with_Any_Provider_Appointment_Details>" and Verify the Any Locations Any ProviderName and payments "<Automation_Practice_Loc1_Doctor_Name>" "<Automation_Practice_Loc2_Doctor_Name>"
    And I navigate to Book Appointment select Default Location with Default Provider
    And I enter the phone appointment details "<Appointment_Details>"
    When I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>" and I should see booked appointment displayed under the future tab "<Appointment_Summary>"
    And As a user I am on Patient Portal login Page and I enter "<Patient_User_Login>" and "<Password>" For Beta I should see user successfully logs in to the MMH portal
    Then I navigate to the "<Appointment>" Future Appointments page click cancel button for the created appointment "<Appointment_Cancel_Button>"
    And I click cancel your appointment button Very the Appointment cancelled message "<Appointment_After_Cancel>"

    Examples:
      | Any_Location_with_Any_Provider_Appointment_Details      | Automation_Practice_Loc1_Doctor_Name | Automation_Practice_Loc2_Doctor_Name     | Appointment_Details      | Details_For_Appointment     | Future_Date   | Appointment_Summary         | Patient_User_Login   | Password   | Appointment           | Appointment_Cancel_Button                      | Appointment_After_Cancel              |
      | &ANY_LOCATION_WITH_ANY_PROVIDER_BOOK_PHONE_APPOINTMENT& | &AUTOMATION_PRACTICE1_DOCTOR_NAMES&  | &AUTOMATION_PRACTICE1_LOC2_DOCTOR_NAMES& | &BOOK_PHONE_APPOINTMENT& | &PHONE_APPOINTMENT_DETAILS& | &FUTURE_DATE& | &PHONE_APPOINTMENT_SUMMARY& | &PATIENT_USER_LOGIN& | &PASSWORD& | Upcoming Appointments | &AUTO_PRA_LOC1_APPOINTMENT_DETAILS_FOR_CANCEL& | &APPOINTMENT_DETAILS_AFTER_CANCELLED& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-01.03
  Scenario Template:S8-Rule A verify Patient Book Video Appointment (Any Location with Any Provider) and Verify the Appointments Booking Status

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment select any provider with any Location
    And I enter the video appointment details "<Any_Location_with_Any_Provider_Appointment_Details>" and Verify the Any Locations Any ProviderName and payments "<Automation_Practice_Loc1_Doctor_Name>" "<Automation_Practice_Loc2_Doctor_Name>"
    And I navigate to Book Appointment Page Enter the Video Appointments Detail "<Appointment_Details>"
    When I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>" and I should see booked appointment displayed under the future tab "<Appointment_Summary>"
    And As a user I am on Patient Portal login Page and I enter "<Patient_User_Login>" and "<Password>" For Beta I should see user successfully logs in to the MMH portal
    Then I navigate to the "<Appointment>" Future Appointments page click cancel button for the created appointment "<Appointment_Cancel_Button>"
    And I click cancel your appointment button Very the Appointment cancelled message "<Appointment_After_Cancel>"

    Examples:
      | Any_Location_with_Any_Provider_Appointment_Details      | Automation_Practice_Loc1_Doctor_Name | Automation_Practice_Loc2_Doctor_Name     | Appointment_Details      | Details_For_Appointment     | Future_Date   | Appointment_Summary         | Patient_User_Login   | Password   | Appointment           | Appointment_Cancel_Button                      | Appointment_After_Cancel              |
      | &ANY_LOCATION_WITH_ANY_PROVIDER_BOOK_VIDEO_APPOINTMENT& | &AUTOMATION_PRACTICE1_DOCTOR_NAMES&  | &AUTOMATION_PRACTICE1_LOC2_DOCTOR_NAMES& | &BOOK_VIDEO_APPOINTMENT& | &VIDEO_APPOINTMENT_DETAILS& | &FUTURE_DATE& | &VIDEO_APPOINTMENT_SUMMARY& | &PATIENT_USER_LOGIN& | &PASSWORD& | Upcoming Appointments | &AUTO_PRA_LOC1_APPOINTMENT_DETAILS_FOR_CANCEL& | &APPOINTMENT_DETAILS_AFTER_CANCELLED& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-01.04
  Scenario Template:S8-Rule A Easy Booking - verify providers of any location are offered

    Given As a user I am on HomePage
    And As a user I am on Patient HomePage and I logout from the Patient login
    And I Enter the Location in search box and I verify the created Appointment "<Location>"
    And I click the Book Now button "<Location>"
    When I enter the APC Easy Booking reason "<Reason>" and appointment type "<Appointment_Type>"
    Then the APC Easy Booking page offers the providers "<Offered_Providers>"

    Examples:
      | Location                 | Reason      | Appointment_Type | Offered_Providers  |
      | &PRE_SCREENING_LOCATION& | A new issue | Visit            | GP2WHITE;GP3 White |

  @WEB @PROVIDER_FOOTER_LINK @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click Provider SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-01.05 @PP-APC-01.07 @PP-APC-01.08
  Scenario Template:S9-Provider Enable Rule B (Default Location with Any Provider) for Visit, Video and Easy Booking

    Given As a Provider I am on HomePage and navigate to Appointment Setting page
    When I enable RuleB Radio button and I click save button then I see Saved Successfully message"<Location>"
    Then I save the provider APC Appointment Settings and see the changes saved message

    Examples:
      | Location   |
      | &LOCATION& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-01.05
  Scenario Template:S9-Rule B verify Patient Book Visit Appointment (Default Location with Any Provider) and Verify the Appointments Booking Status

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment select Default Location with Any Provider
    And I enter the visit appointment details "<Default_Location_with_Any_Provider_Appointment_Details>" and Verify the Default Location Any ProviderName and payment "<Automation_Practice_Loc1_Doctor_Name>"
    And I navigate to Book Appointment Page Enter the Visit Appointments Details "<Appointment_Details>"
    When I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>" and I should see booked appointment displayed under the future tab "<Appointment_Summary>"
    And As a user I am on Patient Portal login Page and I enter "<Patient_User_Login>" and "<Password>" For Beta I should see user successfully logs in to the MMH portal
    Then I navigate to the "<Appointment>" Future Appointments page click cancel button for the created appointment "<Appointment_Cancel_Button>"
    And I click cancel your appointment button Very the Appointment cancelled message "<Appointment_After_Cancel>"

    Examples:
      | Default_Location_with_Any_Provider_Appointment_Details      | Automation_Practice_Loc1_Doctor_Name | Appointment_Details      | Details_For_Appointment     | Future_Date   | Appointment_Summary         | Patient_User_Login   | Password   | Appointment           | Appointment_Cancel_Button                      | Appointment_After_Cancel              |
      | &DEFAULT_LOCATION_WITH_ANY_PROVIDER_BOOK_VISIT_APPOINTMENT& | &AUTOMATION_PRACTICE1_DOCTOR_NAMES&  | &BOOK_VISIT_APPOINTMENT& | &VISIT_APPOINTMENT_DETAILS& | &FUTURE_DATE& | &VISIT_APPOINTMENT_SUMMARY& | &PATIENT_USER_LOGIN& | &PASSWORD& | Upcoming Appointments | &AUTO_PRA_LOC1_APPOINTMENT_DETAILS_FOR_CANCEL& | &APPOINTMENT_DETAILS_AFTER_CANCELLED& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-01.07
  Scenario Template:S9-Rule B verify Patient Book Video Appointment (Default Location with Any Provider) and Verify the Appointments Booking Status

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment select Default Location with Any Provider
    And I enter the video appointment details "<Default_Location_with_Any_Provider_Appointment_Details>" and Verify the Default Location Any ProviderName and payment "<Automation_Practice_Loc1_Doctor_Name>" "<Automation_Practice_Loc2_Doctor_Name>"
    And I navigate to Book Appointment Page Enter the Video Appointments Detail "<Appointment_Details>"
    When I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>" and I should see booked appointment displayed under the future tab "<Appointment_Summary>"
    And As a user I am on Patient Portal login Page and I enter "<Patient_User_Login>" and "<Password>" For Beta I should see user successfully logs in to the MMH portal
    Then I navigate to the "<Appointment>" Future Appointments page click cancel button for the created appointment "<Appointment_Cancel_Button>"
    And I click cancel your appointment button Very the Appointment cancelled message "<Appointment_After_Cancel>"

    Examples:
      | Default_Location_with_Any_Provider_Appointment_Details      | Automation_Practice_Loc1_Doctor_Name | Automation_Practice_Loc2_Doctor_Name     | Appointment_Details      | Details_For_Appointment     | Future_Date   | Appointment_Summary         | Patient_User_Login   | Password   | Appointment           | Appointment_Cancel_Button                      | Appointment_After_Cancel              |
      | &DEFAULT_LOCATION_WITH_ANY_PROVIDER_BOOK_VIDEO_APPOINTMENT& | &AUTOMATION_PRACTICE1_DOCTOR_NAMES&  | &AUTOMATION_PRACTICE1_LOC2_DOCTOR_NAMES& | &BOOK_VIDEO_APPOINTMENT& | &VIDEO_APPOINTMENT_DETAILS& | &FUTURE_DATE& | &VIDEO_APPOINTMENT_SUMMARY& | &PATIENT_USER_LOGIN& | &PASSWORD& | Upcoming Appointments | &AUTO_PRA_LOC1_APPOINTMENT_DETAILS_FOR_CANCEL& | &APPOINTMENT_DETAILS_AFTER_CANCELLED& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-01.08
  Scenario Template:S9-Rule B Easy Booking - verify only providers of the default location are offered

    Given As a user I am on HomePage
    And As a user I am on Patient HomePage and I logout from the Patient login
    And I Enter the Location in search box and I verify the created Appointment "<Location>"
    And I click the Book Now button "<Location>"
    When I enter the APC Easy Booking reason "<Reason>" and appointment type "<Appointment_Type>"
    Then the APC Easy Booking page offers the providers "<Offered_Providers>"
    And the APC Easy Booking page does not offer the providers "<Not_Offered_Providers>"

    Examples:
      | Location                 | Reason      | Appointment_Type | Offered_Providers | Not_Offered_Providers |
      | &PRE_SCREENING_LOCATION& | A new issue | Visit            | GP2WHITE          | GP3 White             |

  @WEB @PROVIDER_FOOTER_LINK @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click Provider SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-01.09 @PP-APC-01.10 @PP-APC-01.12
  Scenario Template:S10-Provider Enable Rule C (Default Location with Default Provider) for Visit, Phone and Easy Booking

    Given As a Provider I am on HomePage and navigate to Appointment Setting page
    When I enable RuleC Radio button and I click save button then I see Saved Successfully message"<Location>"

    Examples:
      | Location   |
      | &LOCATION& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-01.09
  Scenario Template:S10-Rule C verify Patient Book Visit Appointment (Default Location with Default Provider) and Verify the Appointments Booking Status

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment select Default Location with Default Provider
    And I enter the visit appointment details "<Default_Location_with_Default_Provider_Appointment_Details>" and Verify the Rule C Default Location Default ProviderName and payment "<Automation_Practice_Loc1_Doctor_Name>"
    And I navigate to Book Appointment Page Enter the Visit Appointments Details "<Appointment_Details>"
    When I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>" and I should see booked appointment displayed under the future tab "<Appointment_Summary>"
    And As a user I am on Patient Portal login Page and I enter "<Patient_User_Login>" and "<Password>" For Beta I should see user successfully logs in to the MMH portal
    Then I navigate to the "<Appointment>" Future Appointments page click cancel button for the created appointment "<Appointment_Cancel_Button>"
    And I click cancel your appointment button Very the Appointment cancelled message "<Appointment_After_Cancel>"

    Examples:
      | Default_Location_with_Default_Provider_Appointment_Details             | Automation_Practice_Loc1_Doctor_Name | Appointment_Details      | Details_For_Appointment     | Future_Date   | Appointment_Summary         | Patient_User_Login   | Password   | Appointment           | Appointment_Cancel_Button                      | Appointment_After_Cancel              |
      | &DEFAULT_LOCATION_WITH_DEFAULT_PROVIDER_BOOK_VISIT_APPOINTMENT_RULE_C& | &AUTOMATION_PRACTICE1_DOCTOR_NAMES&  | &BOOK_VISIT_APPOINTMENT& | &VISIT_APPOINTMENT_DETAILS& | &FUTURE_DATE& | &VISIT_APPOINTMENT_SUMMARY& | &PATIENT_USER_LOGIN& | &PASSWORD& | Upcoming Appointments | &AUTO_PRA_LOC1_APPOINTMENT_DETAILS_FOR_CANCEL& | &APPOINTMENT_DETAILS_AFTER_CANCELLED& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-01.10
  Scenario Template:S10-Rule C verify Patient Book Phone Appointment (Default Location with Default Provider) and Verify the Appointments Booking Status

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment select Default Location with Default Provider
    And I enter the phone appointment details "<Default_Location_with_Default_Provider_Appointment_Details>" and Verify the Rule C Default Location Default ProviderName and payment "<Automation_Practice_Loc1_Doctor_Name>"
    And I navigate to Book Appointment select Default Location with Default Provider
    And I enter the phone appointment details "<Appointment_Details>"
    When I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>" and I should see booked appointment displayed under the future tab "<Appointment_Summary>"
    And As a user I am on Patient Portal login Page and I enter "<Patient_User_Login>" and "<Password>" For Beta I should see user successfully logs in to the MMH portal
    Then I navigate to the "<Appointment>" Future Appointments page click cancel button for the created appointment "<Appointment_Cancel_Button>"
    And I click cancel your appointment button Very the Appointment cancelled message "<Appointment_After_Cancel>"

    Examples:
      | Default_Location_with_Default_Provider_Appointment_Details             | Automation_Practice_Loc1_Doctor_Name | Appointment_Details      | Details_For_Appointment     | Future_Date   | Appointment_Summary         | Patient_User_Login   | Password   | Appointment           | Appointment_Cancel_Button                      | Appointment_After_Cancel              |
      | &DEFAULT_LOCATION_WITH_DEFAULT_PROVIDER_BOOK_PHONE_APPOINTMENT_RULE_C& | &AUTOMATION_PRACTICE1_DOCTOR_NAMES&  | &BOOK_PHONE_APPOINTMENT& | &PHONE_APPOINTMENT_DETAILS& | &FUTURE_DATE& | &PHONE_APPOINTMENT_SUMMARY& | &PATIENT_USER_LOGIN& | &PASSWORD& | Upcoming Appointments | &AUTO_PRA_LOC1_APPOINTMENT_DETAILS_FOR_CANCEL& | &APPOINTMENT_DETAILS_AFTER_CANCELLED& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-01.12
  Scenario Template:S10-Rule C Easy Booking - verify only the default provider of the default location is offered

    Given As a user I am on HomePage
    And As a user I am on Patient HomePage and I logout from the Patient login
    And I Enter the Location in search box and I verify the created Appointment "<Location>"
    And I click the Book Now button "<Location>"
    When I enter the APC Easy Booking reason "<Reason>" and appointment type "<Appointment_Type>"
    Then the APC Easy Booking page offers the providers "<Offered_Providers>"
    And the APC Easy Booking page does not offer the providers "<Not_Offered_Providers>"

    Examples:
      | Location                 | Reason      | Appointment_Type | Offered_Providers | Not_Offered_Providers |
      | &PRE_SCREENING_LOCATION& | A new issue | Visit            | GP2WHITE          | GP3 White             |

  @WEB @PROVIDER_FOOTER_LINK @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click Provider SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-01.13 @PP-APC-01.14 @PP-APC-01.16
  Scenario Template:S11-Provider Enable Rule D (Default Provider and linked income provider) for Visit, Phone and Easy Booking

    Given As a Provider I am on HomePage and navigate to Appointment Setting page
    When I enable RuleD Radio button and I click save button then I see Saved Successfully message"<Location>"

    Examples:
      | Location   |
      | &LOCATION& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-01.13
  Scenario Template:S11-Rule D verify Patient Book Visit Appointment (Default Provider and linked income provider) and Verify the Appointments Booking Status

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment select Default Location with Default Provider
    And I enter the visit appointment details "<Default_Location_with_Default_Provider_Appointment_Details>" and Verify the Rule D Default Location Default ProviderName and payment "<Automation_Practice_Loc1_Doctor_Name>"
    And I navigate to Book Appointment Page Enter the Visit Appointments Details "<Appointment_Details>"
    When I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>" and I should see booked appointment displayed under the future tab "<Appointment_Summary>"
    And As a user I am on Patient Portal login Page and I enter "<Patient_User_Login>" and "<Password>" For Beta I should see user successfully logs in to the MMH portal
    Then I navigate to the "<Appointment>" Future Appointments page click cancel button for the created appointment "<Appointment_Cancel_Button>"
    And I click cancel your appointment button Very the Appointment cancelled message "<Appointment_After_Cancel>"

    Examples:
      | Default_Location_with_Default_Provider_Appointment_Details             | Automation_Practice_Loc1_Doctor_Name | Appointment_Details      | Details_For_Appointment     | Future_Date   | Appointment_Summary         | Patient_User_Login   | Password   | Appointment           | Appointment_Cancel_Button                      | Appointment_After_Cancel              |
      | &DEFAULT_LOCATION_WITH_DEFAULT_PROVIDER_BOOK_VISIT_APPOINTMENT_RULE_C& | &AUTOMATION_PRACTICE1_DOCTOR_NAMES&  | &BOOK_VISIT_APPOINTMENT& | &VISIT_APPOINTMENT_DETAILS& | &FUTURE_DATE& | &VISIT_APPOINTMENT_SUMMARY& | &PATIENT_USER_LOGIN& | &PASSWORD& | Upcoming Appointments | &AUTO_PRA_LOC1_APPOINTMENT_DETAILS_FOR_CANCEL& | &APPOINTMENT_DETAILS_AFTER_CANCELLED& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-01.14
  Scenario Template:S11-Rule D verify Patient Book Phone Appointment (Default Provider and linked income provider) and Verify the Appointments Booking Status

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment select Default Location with Default Provider
    And I enter the phone appointment details "<Default_Location_with_Default_Provider_Appointment_Details>" and Verify the Rule D Default Location Default ProviderName and payment "<Automation_Practice_Loc1_Doctor_Name>"
    And I navigate to Book Appointment select Default Location with Default Provider
    And I enter the phone appointment details "<Appointment_Details>"
    When I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>" and I should see booked appointment displayed under the future tab "<Appointment_Summary>"
    And As a user I am on Patient Portal login Page and I enter "<Patient_User_Login>" and "<Password>" For Beta I should see user successfully logs in to the MMH portal
    Then I navigate to the "<Appointment>" Future Appointments page click cancel button for the created appointment "<Appointment_Cancel_Button>"
    And I click cancel your appointment button Very the Appointment cancelled message "<Appointment_After_Cancel>"

    Examples:
      | Default_Location_with_Default_Provider_Appointment_Details             | Automation_Practice_Loc1_Doctor_Name | Appointment_Details      | Details_For_Appointment     | Future_Date   | Appointment_Summary         | Patient_User_Login   | Password   | Appointment           | Appointment_Cancel_Button                      | Appointment_After_Cancel              |
      | &DEFAULT_LOCATION_WITH_DEFAULT_PROVIDER_BOOK_PHONE_APPOINTMENT_RULE_C& | &AUTOMATION_PRACTICE1_DOCTOR_NAMES&  | &BOOK_PHONE_APPOINTMENT& | &PHONE_APPOINTMENT_DETAILS& | &FUTURE_DATE& | &PHONE_APPOINTMENT_SUMMARY& | &PATIENT_USER_LOGIN& | &PASSWORD& | Upcoming Appointments | &AUTO_PRA_LOC1_APPOINTMENT_DETAILS_FOR_CANCEL& | &APPOINTMENT_DETAILS_AFTER_CANCELLED& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-01.16
  Scenario Template:S11-Rule D Easy Booking - verify the default provider and the linked income provider are offered

    Given As a user I am on HomePage
    And As a user I am on Patient HomePage and I logout from the Patient login
    And I Enter the Location in search box and I verify the created Appointment "<Location>"
    And I click the Book Now button "<Location>"
    When I enter the APC Easy Booking reason "<Reason>" and appointment type "<Appointment_Type>"
    Then the APC Easy Booking page offers the providers "<Offered_Providers>"
    And the APC Easy Booking page does not offer the providers "<Not_Offered_Providers>"

    Examples:
      | Location                 | Reason      | Appointment_Type | Offered_Providers | Not_Offered_Providers |
      | &PRE_SCREENING_LOCATION& | A new issue | Visit            | GP2WHITE          | GP3 White             |

  @WEB @PROVIDER_FOOTER_LINK @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click Provider SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING
  Scenario Template:S12-Provider applies the Appointment Settings option under test

    Given As a Provider I am on HomePage and navigate to Appointment Setting page
    When I apply the APC appointment setting "<Kind>" "<Setting>" "<Value>" for health centre "<Location>" and save

    @PP-APC-02.07
    Examples: Accident/Injury option - No
      | Kind   | Setting                       | Value | Location   |
      | option | Enable Accident/Injury Option | No    | &LOCATION& |

    @PP-APC-02.13
    Examples: Additional Assistance textbox - No
      | Kind   | Setting                               | Value | Location   |
      | option | Display Additional Assistance Textbox | No    | &LOCATION& |

    @PP-APC-02.14
    Examples: Appointments per day
      | Kind  | Setting  | Value                      | Location   |
      | field | per day  | &APC_APPOINTMENTS_PER_DAY& | &LOCATION& |

    @PP-APC-02.15
    Examples: Reason mandatory - Yes
      | Kind   | Setting   | Value | Location   |
      | option | fc:reason | Yes   | &LOCATION& |

    @PP-APC-02.16
    Examples: Session names excluded from booking
      | Kind  | Setting | Value                       | Location   |
      | field | Session | &APC_EXCLUDED_SESSION_NAME& | &LOCATION& |

    @PP-APC-02.17
    Examples: Payment option - Pay at Health Centre only (In-person, Phone, Video)
      | Kind    | Setting        | Value                     | Location   |
      | payment | Payment option | Pay at Health Centre Only | &LOCATION& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-02.14
  Scenario Template:S12-Provider reads the appointment Terms and Conditions configured for the health centre

    Given As a Provider I am on HomePage and navigate to Appointment Setting page
    Then I capture the APC appointment Terms and Conditions "<Terms_Label>" for health centre "<Location>"

    Examples:
      | Terms_Label | Location   |
      | Terms       | &LOCATION& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-02.07
  Scenario Template:S12-Accident/Injury option No - verify the Accident / Injury question is hidden on Book Appointment

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment select Default Location with Default Provider
    When I fill the APC patient booking form up to the reason "<Appointment_Details>"
    Then the APC page does not show the text "<Hidden_Text>"

    Examples:
      | Appointment_Details      | Hidden_Text               |
      | &BOOK_VISIT_APPOINTMENT& | Accident / Injury related |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-02.13
  Scenario Template:S12-Additional Assistance textbox No - verify the Additional Assistance textbox is hidden

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment select Default Location with Default Provider
    And I enter the visit appointment details "<Appointment_Details>"
    And the APC page does not show the text "<Hidden_Text>"
    When I click confirm button
    Then the APC page does not show the text "<Hidden_Text>"

    Examples:
      | Appointment_Details      | Hidden_Text           |
      | &BOOK_VISIT_APPOINTMENT& | additional assistance |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-02.14
  Scenario Template:S12-Appointments per day and T&Cs - verify the T&Cs and the per day limit are applied to the booking

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment select Default Location with Default Provider
    And I enter the visit appointment details "<Appointment_Details>"
    And I click confirm button
    And the APC patient appointment Terms and Conditions show the captured provider text
    And I accept the terms & conditions and confirm my booking
    And I should see booked appointment displayed under the future tab "<Appointment_Summary>"
    When As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment select Default Location with Default Provider
    Then I enter the visit appointment details "<Second_Appointment_Same_Day>" and verify No of Appointment allowed perday
    And I navigate to the "<Appointment>" Future Appointments page click cancel button for the created appointment "<Appointment_Cancel_Button>"
    And I click cancel your appointment button Very the Appointment cancelled message "<Appointment_After_Cancel>"

    Examples:
      | Appointment_Details      | Appointment_Summary         | Second_Appointment_Same_Day             | Appointment           | Appointment_Cancel_Button                      | Appointment_After_Cancel              |
      | &BOOK_VISIT_APPOINTMENT& | &VISIT_APPOINTMENT_SUMMARY& | &APC_SECOND_SAME_DAY_VISIT_APPOINTMENT& | Upcoming Appointments | &AUTO_PRA_LOC1_APPOINTMENT_DETAILS_FOR_CANCEL& | &APPOINTMENT_DETAILS_AFTER_CANCELLED& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-02.15
  Scenario Template:S12-Reason mandatory Yes - verify the appointment cannot be booked without a reason

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment select Default Location with Default Provider
    When I fill the APC patient booking form without a reason and try to continue "<Appointment_Details>"
    Then the APC patient booking shows the reason required validation

    Examples:
      | Appointment_Details      |
      | &BOOK_VISIT_APPOINTMENT& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-02.16
  Scenario Template:S12-Session names excluded from booking - verify slots of the excluded session are not offered

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment select Default Location with Default Provider
    When I fill the APC patient booking form up to the date "<Excluded_Session_Appointment_Details>"
    Then the APC patient booking slot "<Excluded_Session_Slot_Time>" is not displayed

    Examples:
      | Excluded_Session_Appointment_Details | Excluded_Session_Slot_Time      |
      | &APC_EXCLUDED_SESSION_BOOKING&       | &APC_EXCLUDED_SESSION_SLOT_TIME& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-02.17
  Scenario Template:S12-Payment option Pay at Health Centre only - verify only Pay at Health Centre is offered for Visit, Phone and Video

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment select Default Location with Default Provider
    And I enter the visit appointment details "<Visit_Appointment_Details>"
    And I click confirm button
    And the APC patient booking confirmation offers only the payment option "<Payment_Option>" and not "<Other_Payment_Options>"
    When As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment select Default Location with Default Provider
    And I enter the phone appointment details "<Phone_Appointment_Details>"
    And I click confirm button
    And the APC patient booking confirmation offers only the payment option "<Payment_Option>" and not "<Other_Payment_Options>"
    Then As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment Page Enter the Video Appointments Detail "<Video_Appointment_Details>"
    And the APC patient booking confirmation offers only the payment option "<Payment_Option>" and not "<Other_Payment_Options>"

    Examples:
      | Visit_Appointment_Details | Phone_Appointment_Details | Video_Appointment_Details | Payment_Option       | Other_Payment_Options |
      | &BOOK_VISIT_APPOINTMENT&  | &BOOK_PHONE_APPOINTMENT&  | &BOOK_VIDEO_APPOINTMENT&  | PAY AT HEALTH CENTRE | PAY NOW;PAY ONLINE    |

  @WEB @PROVIDER_FOOTER_LINK @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click Provider SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING
  Scenario Template:S12-Restore the Appointment Settings options changed by S12

    Given As a Provider I am on HomePage and navigate to Appointment Setting page
    When I apply the APC appointment setting "<Kind>" "<Setting>" "<Value>" for health centre "<Location>" and save

    Examples:
      | Kind         | Setting                               | Value                              | Location   |
      | option       | Enable Accident/Injury Option         | Yes                                | &LOCATION& |
      | option       | Display Additional Assistance Textbox | Yes                                | &LOCATION& |
      | field        | per day                               | &APC_DEFAULT_APPOINTMENTS_PER_DAY& | &LOCATION& |
      | option       | fc:reason                             | No                                 | &LOCATION& |
      | field-remove | Session                               | &APC_EXCLUDED_SESSION_NAME&        | &LOCATION& |
      | payment      | Payment option                        | Pay at Health Centre or Pay Online | &LOCATION& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-02.11
  Scenario Template:S13-Provider sets In-Person Consultation Mode to No

    Given As a Provider I am on HomePage and navigate to Appointment Setting page
    When I apply the APC appointment setting "<Kind>" "<Setting>" "<Value>" for health centre "<Location>" and save

    Examples:
      | Kind   | Setting   | Value | Location   |
      | option | In-Person | No    | &LOCATION& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-02.11
  Scenario Template:S13-In-Person Consultation Mode No - verify the Visit tab is hidden on Book Appointment

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment select Default Location with Default Provider
    When I fill the APC patient booking form up to the reason "<Appointment_Details>"
    Then the APC patient booking appointment type "<Appointment_Type>" is not displayed

    Examples:
      | Appointment_Details      | Appointment_Type |
      | &BOOK_VISIT_APPOINTMENT& | Visit            |

  @WEB @PROVIDER_FOOTER_LINK @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click Provider SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-02.10
  Scenario Template:S14-Provider sets In-Person Consultation Mode to Yes

    Given As a Provider I am on HomePage and navigate to Appointment Setting page
    When I apply the APC appointment setting "<Kind>" "<Setting>" "<Value>" for health centre "<Location>" and save

    Examples:
      | Kind   | Setting   | Value | Location   |
      | option | In-Person | Yes   | &LOCATION& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-02.10
  Scenario Template:S14-In-Person Consultation Mode Yes - verify the Visit tab and slots on Book Appointment and Easy Booking

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment select Default Location with Default Provider
    And I fill the APC patient booking form up to the reason "<Appointment_Details>"
    And the APC patient booking appointment type "<Appointment_Type>" is displayed
    And I navigate to Book Appointment select Default Location with Default Provider
    And I enter the visit appointment details "<Appointment_Details>"
    When As a user I am on HomePage
    And As a user I am on Patient HomePage and I logout from the Patient login
    And I Enter the Location in search box and I verify the created Appointment "<Location>"
    And I click the Book Now button "<Location>"
    And I enter the APC Easy Booking reason "<Reason>" and appointment type "<Appointment_Type>"
    Then the APC Easy Booking page shows available slots

    Examples:
      | Appointment_Details      | Appointment_Type | Location                 | Reason      |
      | &BOOK_VISIT_APPOINTMENT& | Visit            | &PRE_SCREENING_LOCATION& | A new issue |

  @WEB @PROVIDER_FOOTER_LINK @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click Provider SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-02.09
  Scenario Template:S15-Provider sets Easy Booking to Disable

    Given As a Provider I am on HomePage and navigate to Appointment Setting page
    When I apply the APC appointment setting "<Kind>" "<Setting>" "<Value>" for health centre "<Location>" and save

    Examples:
      | Kind   | Setting      | Value   | Location   |
      | option | Easy Booking | Disable | &LOCATION& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-02.09
  Scenario Template:S15-Easy Booking Disable - verify Easy Booking shows the location as unavailable

    Given As a user I am on Patient HomePage and I logout from the Patient login
    When I Enter the Location in search box and I verify the created Appointment "<Location>"
    Then the APC Easy Booking for location "<Location>" is unavailable

    Examples:
      | Location                 |
      | &PRE_SCREENING_LOCATION& |

  @WEB @PROVIDER_FOOTER_LINK @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click Provider SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-02.08
  Scenario Template:S16-Provider sets Easy Booking to Enable

    Given As a Provider I am on HomePage and navigate to Appointment Setting page
    When I apply the APC appointment setting "<Kind>" "<Setting>" "<Value>" for health centre "<Location>" and save

    Examples:
      | Kind   | Setting      | Value  | Location   |
      | option | Easy Booking | Enable | &LOCATION& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-02.08
  Scenario Template:S16-Easy Booking Enable - verify the Easy Booking screen is available

    Given As a user I am on Patient HomePage and I logout from the Patient login
    And I Enter the Location in search box and I verify the created Appointment "<Location>"
    When I click the Book Now button "<Location>"
    Then the APC Easy Booking booking form is available

    Examples:
      | Location                 |
      | &PRE_SCREENING_LOCATION& |


  @WEB @PROVIDER_FOOTER_LINK @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click Provider SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_SETTING @PP-APC-01.01 @PP-APC-02.12
  Scenario Template:S1-Provider Enable Rule A verify Patient Booked (Payment) Visit Appointment based on Rule A (Any Location with Any Provider) and Verify the Appointments Booking Status

    Given As a Provider I am on HomePage and navigate to Appointment Setting page
    And I enable RuleA Radio button and I click save button then I see Saved Successfully message"<Location>"
    And I enable allow to book friends yes radio button"<Location>" and click save button then I see Saved Successfully message
    When I click Edit button to select "<Health_Centre>" and "<PRE_SCREENING_LOCATION>" and Enable Appointment Pre-Screening Popup
    And As a Provider I am on HomePage and navigate to online payments setting page
    And I Enable Online Payments for Appointments by clicking Yes button and click the save button "<Location>"
    Then I navigate to Appointment setting page verify the Payonline or Payhealthcentre options displayed
    And I select Minimum notice for Cancellation and I click save button then I see Saved Successfully message"<SET_MINIMUM_DATA>"
    And I Enable Additional Assistance Textbox and Enable Accident Yes Button

    Examples:
      | Location   | Health_Centre                 | SET_MINIMUM_DATA               | PRE_SCREENING_LOCATION |
      | &LOCATION& | &PRE_SCREENING_HEALTH_CENTRE& | &APPOINTMENT_SET_MINIMUM_DATA& | &PRE_SCREENING&        |
