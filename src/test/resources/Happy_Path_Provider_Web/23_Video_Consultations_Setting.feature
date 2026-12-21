Feature: Video Consultations Setting Page



  @WEB @VIDEO_CONSULTATIONS_SETTING @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @VIDEO_CONSULTATIONS_SETTING @PP-VCS-01.02
  Scenario Template:S1-Provider Enable Video Consultations No Button Check Video appointment slots are Not displayed in All tab

    Given As a Provider I am on HomePage navigate to Video Consultations Setting page
    And I enable Video Consultations by clicking No button and I click save button then I see Saved Successfully message"<Location>"

    Examples:
      | Location   |
      | &LOCATION& |

  @WEB @PROVIDER_HAPPY_PATH @VIDEO_CONSULTATIONS_SETTING
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @VIDEO_CONSULTATIONS_SETTING @PP-VCS-01.02
  Scenario Template:S1-Provider Enable Video Consultations No Button Check Video appointment slots are Not displayed in All tab


    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment Page Enter the Video Appointments Details "<Appointment_Details>"
    Then I should see Video appointment slots are Not displayed in All tab

    Examples:
      | Appointment_Details      |
      | &BOOK_VIDEO_APPOINTMENT& |

  @WEB @PROVIDER_HAPPY_PATH @VIDEO_CONSULTATIONS_SETTING
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |


  @WEB @PROVIDER_HAPPY_PATH @VIDEO_CONSULTATIONS_SETTING @PP-VCS-01.01
  Scenario Template:S2-Provider Enable Video Consultations yes Button Check Video appointment slots are displayed in All tab

    Given As a Provider I am on HomePage navigate to Video Consultations Setting page
    Then I enable Video Consultations by clicking Yes button and I click save button then I see Saved Successfully message"<Location>"

    Examples:
      | Location   |
      | &LOCATION& |


  @WEB @PROVIDER_HAPPY_PATH @VIDEO_CONSULTATIONS_SETTING
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |


  @WEB @PROVIDER_HAPPY_PATH @VIDEO_CONSULTATIONS_SETTING @PP-VCS-01.01
  Scenario Template:S2-Provider Enable Video Consultations yes Button Check Video appointment slots are displayed in All tab

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    When I navigate to Book Appointment Page Enter the Video Appointments Details "<Appointment_Details>"
    Then I should see Video appointment slots are displayed in All tab

    Examples:
      | Appointment_Details      |
      | &BOOK_VIDEO_APPOINTMENT& |

  @WEB @VIDEO_CONSULTATIONS_SETTING @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @VIDEO_CONSULTATIONS_SETTING @PP-VCS-01.04
  Scenario Template:S3-Provider Disable face to face appointment on a Video Consultation slot

    Given As a Provider I am on HomePage navigate to Video Consultations Setting page
    And I enable face to face appointment on a Video Consultation slot by clicking No button and I click save button then I see Saved Successfully message"<Location>"


    Examples:
      | Location   |
      | &LOCATION& |

  @WEB @PROVIDER_HAPPY_PATH @VIDEO_CONSULTATIONS_SETTING
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @VIDEO_CONSULTATIONS_SETTING @PP-VCS-01.04
  Scenario Template:S3-Provider Disable face to face appointment on a Video Consultation slot

    # 21-Dec-2026: free the 4 future appointments limit before booking
    Given As a user I am on HomePage
    And I navigate to the "Upcoming Appointments" Future Appointments page
    And I canceling all the available appointments
    And As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment Page Enter the Video Appointments Detail then verify Book Appointment Popup is not Displayed "<Appointment_Details>"
    When I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>"
    And I accept the terms & conditions and confirm my booking
    Then I should see booked appointment displayed under the future tab "<Appointment_Summary>"

    Examples:
      | Appointment_Details      | Details_For_Appointment     | Future_Date   | Appointment_Summary         |
      | &BOOK_VIDEO_APPOINTMENT& | &VIDEO_APPOINTMENT_DETAILS& | &FUTURE_DATE& | &VIDEO_APPOINTMENT_SUMMARY& |

  @WEB @VIDEO_CONSULTATIONS_SETTING @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @VIDEO_CONSULTATIONS_SETTING @PP-VCS-01.03
  Scenario Template:S4-Provider Enable face to face appointment on a Video Consultation slot

    Given As a Provider I am on HomePage navigate to Video Consultations Setting page
    Then I enable face to face appointment on a Video Consultation slot by clicking yes button and I click save button then I see Saved Successfully message"<Location>"


    Examples:
      | Location   |
      | &LOCATION& |

  @WEB @PROVIDER_HAPPY_PATH @VIDEO_CONSULTATIONS_SETTING
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @VIDEO_CONSULTATIONS_SETTING @PP-VCS-01.03
  Scenario Template:S4-Provider Enable face to face appointment on a Video Consultation slot

    # 21-Dec-2026: free the 4 future appointments limit before booking
    Given As a user I am on HomePage
    And I navigate to the "Upcoming Appointments" Future Appointments page
    And I canceling all the available appointments
    And As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment Page Enter the Video Appointments Detail "<Appointment_Details>"
    When I should see details of created appointment "<Details_For_Appointment>" "<Future_Date>"
    And I accept the terms & conditions and confirm my booking
    Then I should see booked appointment displayed under the future tab "<Appointment_Summary>"

    Examples:
     | Appointment_Details      | Details_For_Appointment     | Future_Date   | Appointment_Summary         |
     | &BOOK_VIDEO_APPOINTMENT& | &VIDEO_APPOINTMENT_DETAILS& | &FUTURE_DATE& | &VIDEO_APPOINTMENT_SUMMARY& |

  @WEB @VIDEO_CONSULTATIONS_SETTING @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @VIDEO_CONSULTATIONS_SETTING @PP-VCS-01.07
  Scenario Template:S5-Provider Enable OnDemand Video Consultations Settings

    Given As a Provider I am on HomePage navigate to Video Consultations Setting page
    And I navigate to OnDemand Video consultations Settings tab
    When I click Edit button to select OnDemand Video Consultations by clicking Yes button "<details>"
    Then I click save button should see saved successfully Message

    Examples:
      | details                    |
      | &VIDEO_CONSULTATIONS_DATA& |

  @WEB @PROVIDER_HAPPY_PATH @VIDEO_CONSULTATIONS_SETTING @PP-VCS-01.08
  Scenario Template:S6-Provider Disable OnDemand Video Consultations Settings

    Given As a Provider I am on HomePage and navigate to Video Consultations Setting page
    And I navigate to OnDemand Video consultations Settings tab
    When I click Edit button to select OnDemand Video Consultations by clicking No button "<details>"
    Then I click save button should see saved successfully Message

    Examples:
      | details                    |
      | &VIDEO_CONSULTATIONS_DATA& |

  @WEB @PROVIDER_HAPPY_PATH @VIDEO_CONSULTATIONS_SETTING @PP-VCS-01.09
  Scenario Template:S7-Provider Enable SMS Video Invite Settings

    Given As a Provider I am on HomePage navigate to Video Consultations Setting page
    And I navigate to SMS Video Invite Settings tab
    When I click Edit button to select SMS Video Invite Settings by clicking Yes button "<details>"
    Then I click save button should see saved successfully Message

    Examples:
      | details                    |
      | &VIDEO_CONSULTATIONS_DATA& |


  @WEB @PROVIDER_HAPPY_PATH @VIDEO_CONSULTATIONS_SETTING @PP-VCS-01.12
  Scenario Template:S8-Provider Disable SMS Video Invite Settings

    Given As a Provider I am on HomePage navigate to Video Consultations Setting page
    And I navigate to SMS Video Invite Settings tab
    When I click Edit button to select SMS Video Invite Settings by clicking No button "<details>"
    Then I click save button should see saved successfully Message

    Examples:
      | details                    |
      | &VIDEO_CONSULTATIONS_DATA& |




  # ===================== Group SVC: PP-VCS-01.05 / 01.06 / 01.10 / 01.11 =====================
  # Each scenario logs in by itself and puts the changed settings back at the end.

  @WEB @PROVIDER_HAPPY_PATH @VIDEO_CONSULTATIONS_SETTING @PP-VCS-01.05
  Scenario Template:S9-Provider configures the Video Consultation join, timeout, grace and slot interval times

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Provider_Email>" and "<Provider_Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    And As a Provider I am on HomePage navigate to Video Consultations Setting page
    When I configure the provider Video Consultation settings for health centre "<Location>" with the values "<VC_Settings>"
    And I click save button should see saved successfully Message
    Then I should see the provider Video Consultation settings for health centre "<Location>" saved with the values "<VC_Settings>"
    And I restore the provider Video Consultation settings changed by this scenario

    Examples:
      | Provider_Email     | Provider_Password | Location   | VC_Settings                                    |
      | &EMAIL FOR DOCTOR& | &PASSWORD&        | &LOCATION& | Join\|10;Timeout\|15;Grace\|5;Slot Interval\|15 |

  @WEB @PROVIDER_HAPPY_PATH @VIDEO_CONSULTATIONS_SETTING @PP-VCS-01.06
  Scenario Template:S10-Provider Video Consultation information and terms are shown to the patient at booking confirmation

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Provider_Email>" and "<Provider_Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    And As a Provider I am on HomePage navigate to Video Consultations Setting page
    When I configure the provider Video Consultation settings for health centre "<Location>" with the values "<VC_Information>"
    And I click save button should see saved successfully Message
    And I should see the provider Video Consultation settings for health centre "<Location>" saved with the values "<VC_Information>"
    And the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Patient_Email>" and "<Patient_Password>"
    And I click login button
    And I should see user successfully logs in to the MMH portal
    # 21-Dec-2026: the patient hit the 4 future appointments limit (replace-appointment popup) - cancel them first
    And As a user I am on HomePage
    And I navigate to the "Upcoming Appointments" Future Appointments page
    And I canceling all the available appointments
    And As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment Page Enter the Video Appointments Detail "<Appointment_Details>"
    Then I should see the provider Video Consultation details "<VC_Information>" on the patient appointment confirmation
    # Restore: the booking is not confirmed; put the original VC information back
    And the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Provider_Email>" and "<Provider_Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    And I restore the provider Video Consultation settings changed by this scenario

    Examples:
      | Provider_Email     | Provider_Password | Location   | VC_Information                                                                                                                                     | V1 Portal | Patient_Email        | Patient_Password      | Appointment_Details      |
      | &EMAIL FOR DOCTOR& | &PASSWORD&        | &LOCATION& | About Video Consultation\|AboutVC_RANDOM;When to use\|UseVC_RANDOM;When not to use\|NoVC_RANDOM;Terms and Conditions\|VCTerms_RANDOM | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& | &BOOK_VIDEO_APPOINTMENT& |

# S11 (PP-VCS-01.10 / PP-VCS-01.11) is Manual (19-Dec-2026, user decision): SMS Video Invite web form selection is verified manually.
#  @WEB @PROVIDER_HAPPY_PATH @VIDEO_CONSULTATIONS_SETTING
#  Scenario Outline:S11-Provider selects the web form sent with the SMS Video Invite

#    Given the provider is on the MMH login page with a cleared browser session
#    When the provider enters "<Provider_Email>" and "<Provider_Password>" on the provider login page
#    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
#    And As a Provider I am on HomePage navigate to Video Consultations Setting page
#    And I navigate to SMS Video Invite Settings tab
#    When I click Edit button to select SMS Video Invite Settings by clicking Yes button "<details>"
#    And I select the provider SMS video invite web form option "<Web_Form>"
#    And I click save button should see saved successfully Message
#    Then I should see the provider SMS video invite web form option "<Web_Form>" saved for health centre "<Location>"
#    And I restore the provider SMS video invite web form option for health centre "<Location>"

#    @PP-VCS-01.10
#    Examples: PP-VCS-01.10 Patient Registration web form
#      | Provider_Email     | Provider_Password | details                    | Location   | Web_Form             |
#      | &EMAIL FOR DOCTOR& | &PASSWORD&        | &VIDEO_CONSULTATIONS_DATA& | &LOCATION& | Patient Registration |

#    @PP-VCS-01.11
#    Examples: PP-VCS-01.11 Video Consultation web form
#      | Provider_Email     | Provider_Password | details                    | Location   | Web_Form           |
#      | &EMAIL FOR DOCTOR& | &PASSWORD&        | &VIDEO_CONSULTATIONS_DATA& | &LOCATION& | Video Consultation |
