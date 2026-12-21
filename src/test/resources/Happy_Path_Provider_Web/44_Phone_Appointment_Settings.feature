Feature: Phone Appointment Settings


  @WEB @PROVIDER_HAPPY_PATH @PHONE_APPOINTMENT_SETTINGS
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @PHONE_APPOINTMENT_SETTINGS
  Scenario Template: Prep- Canceling all the appointments

    Given As a user I am on HomePage
    And I navigate to the "<Appointment>" Future Appointments page
    And I canceling all the available appointments

    Examples:
      | Appointment           |
      | Upcoming Appointments |

  @WEB @PROVIDER_HAPPY_PATH @PHONE_APPOINTMENT_SETTINGS
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @PHONE_APPOINTMENT_SETTINGS @PP-APC-07.02
  Scenario Template:S1-Provider disables Phone Appointments for the location in Phone Appt Settings

    Given As a Provider I am on HomePage and navigate to Phone Appointment Setting page
    And I click edit button select the Phone Appointment Rule MMHPA "<Health_Centre>"
    Then I set APC Phone Appointments for location "<Location>" to "Off" in Phone Appt Settings and save

    Examples:
      | Health_Centre | Location         |
      | &LOCATION&    | Automation1_Loc1 |

  @WEB @PROVIDER_HAPPY_PATH @PHONE_APPOINTMENT_SETTINGS
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @PHONE_APPOINTMENT_SETTINGS @PP-APC-07.02
  Scenario Template:S1-Phone Appointments disabled - verify no Phone slots are displayed for the location

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment select Default Location with Default Provider
    Then the APC patient booking for "<Appointment_Details>" shows no Phone appointment slots

    Examples:
      | Appointment_Details      |
      | &BOOK_VISIT_APPOINTMENT& |

  @WEB @PROVIDER_HAPPY_PATH @PHONE_APPOINTMENT_SETTINGS
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @PHONE_APPOINTMENT_SETTINGS @PP-APC-07.01
  Scenario Template:S2-Provider enables Phone Appointments for the location in Phone Appt Settings

    Given As a Provider I am on HomePage and navigate to Phone Appointment Setting page
    And I click edit button select the Phone Appointment Rule MMHPA "<Health_Centre>"
    Then I set APC Phone Appointments for location "<Location>" to "On" in Phone Appt Settings and save

    Examples:
      | Health_Centre | Location         |
      | &LOCATION&    | Automation1_Loc1 |

  @WEB @PROVIDER_HAPPY_PATH @PHONE_APPOINTMENT_SETTINGS
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @PHONE_APPOINTMENT_SETTINGS @PP-APC-07.01
  Scenario Template:S2-Phone Appointments enabled - verify Phone slots are displayed for the location

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment select Default Location with Default Provider
    When I enter the phone appointment details "<Phone_Appointment_Details>"
    Then the APC patient booking appointment type "Phone" is displayed
    And the APC patient booking slot "<Slot_Time>" is displayed

    Examples:
      | Phone_Appointment_Details | Slot_Time |
      | &BOOK_PHONE_APPOINTMENT&  | 9:00 AM   |

  @WEB @PROVIDER_HAPPY_PATH @PHONE_APPOINTMENT_SETTINGS
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @PHONE_APPOINTMENT_SETTINGS @PP-APC-07.03
  Scenario Template:S3-Provider sets the phone call to be initiated by the patient with patient instructions

    Given As a Provider I am on HomePage and navigate to Phone Appointment Setting page
    And I click edit button select the Phone Appointment Rule MMHPA "<Health_Centre>"
    And I set APC Phone Appointments for location "<Location>" to "On" in Phone Appt Settings and save
    When As a Provider I am on HomePage and navigate to Phone Appointment Setting page
    And I click edit button select the Phone Appointment Rule MMHPA "<Health_Centre>"
    Then I select the phone call initiated by Patient radio button and click the save button "<Phone_Setting_Details>"

    Examples:
      | Health_Centre | Location         | Phone_Setting_Details                                                                                          |
      | &LOCATION&    | Automation1_Loc1 | Automation1_HC1;APC call initiated by patient - please call the practice;APC call initiated by patient - please call the practice |

  @WEB @PROVIDER_HAPPY_PATH @PHONE_APPOINTMENT_SETTINGS
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @PHONE_APPOINTMENT_SETTINGS @PP-APC-07.03
  Scenario Template:S3-Call initiated by patient - verify the Phone slots and the call instructions on the booking

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment select Default Location with Default Provider
    And I enter the phone appointment details "<Phone_Appointment_Details>"
    When I click confirm button
    Then the APC page shows the text "<Call_Instructions>"
    And I accept the terms & conditions and confirm my booking
    And I should see booked appointment displayed under the future tab "<Appointment_Summary>"
    And I navigate to the "<Appointment>" Future Appointments page click cancel button for the created appointment "<Appointment_Cancel_Button>"
    And I click cancel your appointment button Very the Appointment cancelled message "<Appointment_After_Cancel>"

    Examples:
      | Phone_Appointment_Details | Call_Instructions                                        | Appointment_Summary         | Appointment           | Appointment_Cancel_Button                      | Appointment_After_Cancel              |
      | &BOOK_PHONE_APPOINTMENT&  | APC call initiated by patient - please call the practice | &PHONE_APPOINTMENT_SUMMARY& | Upcoming Appointments | &AUTO_PRA_LOC1_APPOINTMENT_DETAILS_FOR_CANCEL& | &APPOINTMENT_DETAILS_AFTER_CANCELLED& |

  @WEB @PROVIDER_HAPPY_PATH @PHONE_APPOINTMENT_SETTINGS
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @PHONE_APPOINTMENT_SETTINGS @PP-APC-07.04
  Scenario Template:S4-Provider sets the phone call to be initiated by the practice with patient instructions

    Given As a Provider I am on HomePage and navigate to Phone Appointment Setting page
    And I click edit button select the Phone Appointment Rule MMHPA "<Health_Centre>"
    And I set APC Phone Appointments for location "<Location>" to "On" in Phone Appt Settings and save
    When As a Provider I am on HomePage and navigate to Phone Appointment Setting page
    And I click edit button select the Phone Appointment Rule MMHPA "<Health_Centre>"
    Then I select the phone call initiated by Practice radio button and click the save button "<Phone_Setting_Details>"

    Examples:
      | Health_Centre | Location         | Phone_Setting_Details                                                                                    |
      | &LOCATION&    | Automation1_Loc1 | Automation1_HC1;APC call initiated by practice - we will call you;APC call initiated by practice - we will call you |

  @WEB @PROVIDER_HAPPY_PATH @PHONE_APPOINTMENT_SETTINGS
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @PHONE_APPOINTMENT_SETTINGS @PP-APC-07.04
  Scenario Template:S4-Call initiated by practice - verify the Phone slots and the call instructions on the booking

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment select Default Location with Default Provider
    And I enter the phone appointment details "<Phone_Appointment_Details>"
    When I click confirm button
    Then the APC page shows the text "<Call_Instructions>"
    And I accept the terms & conditions and confirm my booking
    And I should see booked appointment displayed under the future tab "<Appointment_Summary>"
    And I navigate to the "<Appointment>" Future Appointments page click cancel button for the created appointment "<Appointment_Cancel_Button>"
    And I click cancel your appointment button Very the Appointment cancelled message "<Appointment_After_Cancel>"

    Examples:
      | Phone_Appointment_Details | Call_Instructions                                  | Appointment_Summary         | Appointment           | Appointment_Cancel_Button                      | Appointment_After_Cancel              |
      | &BOOK_PHONE_APPOINTMENT&  | APC call initiated by practice - we will call you | &PHONE_APPOINTMENT_SUMMARY& | Upcoming Appointments | &AUTO_PRA_LOC1_APPOINTMENT_DETAILS_FOR_CANCEL& | &APPOINTMENT_DETAILS_AFTER_CANCELLED& |
