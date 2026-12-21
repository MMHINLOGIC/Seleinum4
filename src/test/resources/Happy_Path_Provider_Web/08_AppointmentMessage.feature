Feature: Appointment Message


  @WEB @APPOINTMENTS_MESSAGE @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_MESSAGE @PP-APC-06.01 @PP-APC-06.05
  Scenario Template:S1-As a User I have to enable Easy Booking Banner Message to Yes in Appointment Message page

    Given As a Provider I am on HomePage and navigate to Appointment Message page
    And I select Health Center "<Health_Centre>" and I enable Banner Message to Yes
    And I fill Banner Heading "<Banner_Heading>" and Banner Message fields "<Banner_Message>"
    When I select Health Center "<Health_Centre>" and I enable Patient Portal Web Banner Message to yes
    And I fill Patient Portal Web Banner Heading "<Banner_Heading>" and Banner Message fields "<Banner_Message>"
    Then I should Verify the Appointment Message "<Health_Centre>" and "<Banner_Message>" details are saved

    Examples:
      | Health_Centre                 | Banner_Heading   | Banner_Message   |
      | &PRE_SCREENING_HEALTH_CENTRE& | &BANNER_HEADING& | &BANNER_MESSAGE& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_MESSAGE
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_MESSAGE @PP-APC-06.05
  Scenario Template:S1-As a User I have to enable Easy Booking Banner Message to Yes in Appointment Message page

    Given As a patient I sign out and open the Easy Booking health centre search
    When I search Easy Booking for "&EB_LOCATION_SEARCH&" and open Book Appointment for the location "&EB_LOCATION&"
    Then I should verify the Banner heading "<Banner_Heading>" and Banner Messages "<Banner_Message>" are saved

    Examples:
      | Banner_Heading   | Banner_Message   | Location                 |
      | &BANNER_HEADING& | &BANNER_MESSAGE& | &PRE_SCREENING_LOCATION& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_MESSAGE
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_MESSAGE @PP-APC-06.01
  Scenario Template:S1-As a User I have to enable Patient Portal(Web) Banner Message to yes in Appointment Message page

    Given As a user I am on HomePage and navigate to Book Appointment Page in Appointments
    When I navigate to Appointments Menu and I click the Book Appointment
    Then I should verify the Patient Portal Web Banner heading "<Banner_Heading>" and Banner Messages "<Banner_Message>" are displayed

    Examples:
      | Banner_Heading   | Banner_Message   |
      | &BANNER_HEADING& | &BANNER_MESSAGE& |

  @WEB @APPOINTMENTS_MESSAGE @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_MESSAGE @PP-APC-06.02 @PP-APC-06.06
  Scenario Template:S2-As a User I have to enable Easy Booking Banner Message to No in Appointment Message page

    Given As a Provider I am on HomePage and navigate to Appointment Message page
    And I select Health Center "<Health_Centre>" and I enable Banner Message to No
    And I fill Banner Heading "<Banner_Heading>" and Banner Message fields "<Banner_Message>"
    When I select Health Center "<Health_Centre>" and I enable Patient Portal Web Banner Message to No
    And I fill Patient Portal Web Banner Heading "<Banner_Heading>" and Banner Message fields "<Banner_Message>"
    Then I should Verify the Appointment Message "<Health_Centre>" and "<Banner_Message>" details are saved


    Examples:
      | Health_Centre                 | Banner_Heading   | Banner_Message   |
      | &PRE_SCREENING_HEALTH_CENTRE& | &BANNER_HEADING& | &BANNER_MESSAGE& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_MESSAGE
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_MESSAGE @PP-APC-06.06
  Scenario Template:S2-As a User I have to enable Easy Booking Banner Message to No in Appointment Message page

    Given As a patient I sign out and open the Easy Booking health centre search
    Then I search Easy Booking for "&EB_LOCATION_SEARCH&" and open Book Appointment for the location "&EB_LOCATION&"
    And I should verify the Banner heading "<Banner_Heading>" and Banner Messages "<Banner_Message>" are not displayed

    Examples:
      | Banner_Heading   | Banner_Message   | Location                 |
      | &BANNER_HEADING& | &BANNER_MESSAGE& | &PRE_SCREENING_LOCATION& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_MESSAGE
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_MESSAGE @PP-APC-06.02
  Scenario Template:S4-As a User I have to enable Patient Portal(Web) Banner Message to No in Appointment Message page

    Given As a user I am on HomePage and navigate to Book Appointment Page in Appointments
    When I navigate to Appointments Menu and I click the Book Appointment
    Then I should verify the Patient Portal Web Banner heading "<Banner_Heading>" and Banner Messages "<Banner_Message>" are not displayed

    Examples:
      | Banner_Heading   | Banner_Message   |
      | &BANNER_HEADING& | &BANNER_MESSAGE& |

  @WEB @APPOINTMENTS_MESSAGE @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  # PP-APC-06.03 / 06.04 (19-Dec-2026): the Patient Portal (Mobile Apps) banner is verified manually on the mobile app;
  # S5/S6 only save the provider setting, so they carry no checklist tag (rows are Manual).
  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_MESSAGE
  Scenario Template:S5-As a User I have to enable Patient Portal (Mobile Apps) Banner Message to Yes in Appointment Message page

    Given As a Provider I am on HomePage and navigate to Appointment Message page
    And I select Health Center "<Health_Centre>" and I set the APC Patient Portal Mobile Apps Banner Message to "Yes"
    Then I fill Patient Portal Mobile Apps Banner Heading "<Banner_Heading>" and Banner Message fields "<Banner_Message>"

    Examples:
      | Health_Centre                 | Banner_Heading   | Banner_Message   |
      | &PRE_SCREENING_HEALTH_CENTRE& | &BANNER_HEADING& | &BANNER_MESSAGE& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_MESSAGE
  Scenario Template:S6-As a User I have to set Patient Portal (Mobile Apps) Banner Message to No in Appointment Message page

    Given As a Provider I am on HomePage and navigate to Appointment Message page
    And I select Health Center "<Health_Centre>" and I set the APC Patient Portal Mobile Apps Banner Message to "No"
    Then I save the APC Appointment Message settings

    Examples:
      | Health_Centre                 |
      | &PRE_SCREENING_HEALTH_CENTRE& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_MESSAGE @PP-APC-06.07 @PP-APC-06.08 @PP-APC-06.09
  Scenario Template:S7-As a User I set the Easy Booking General Instructions, Returning Patients and Booking not available messages

    Given As a Provider I am on HomePage and navigate to Appointment Message page
    And I select Health Center "<Health_Centre>" and I enable Banner Message to Yes
    And I set the APC Appointment Message section "<General_Section>" field "Question" to "<Enrolment_Question>"
    And I set the APC Appointment Message section "<General_Section>" field "Message" to "<Enrolment_Message>"
    And I set the APC Appointment Message section "<Returning_Section>" field "Question" to "<Account_Question>"
    And I set the APC Appointment Message section "<Returning_Section>" field "Message" to "<Account_Message>"
    And I set the APC Appointment Message section "<Not_Available_Section>" field "Message" to "<Not_Available_Message>"
    Then I save the APC Appointment Message settings

    Examples:
      | Health_Centre                 | General_Section                               | Enrolment_Question                     | Enrolment_Message                  | Returning_Section  | Account_Question                                 | Account_Message                    | Not_Available_Section                       | Not_Available_Message                          |
      | &PRE_SCREENING_HEALTH_CENTRE& | General Instructions for Appointment booking | APC Are you enrolled at this practice | APC enrolment instruction message | Returning Patients | APC Do you have a Manage My Health account | APC MMH account requirement message | Online Appointment Booking is not available | APC online appointment booking not available |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_MESSAGE
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_MESSAGE @PP-APC-06.07
  Scenario Template:S7-Easy Booking - verify the General Instructions enrolment question and message after Continue

    Given As a patient I sign out and open the Easy Booking health centre search
    And I search Easy Booking for "&EB_LOCATION_SEARCH&" and open Book Appointment for the location "&EB_LOCATION&"
    And I enter the APC Easy Booking reason "<Reason>" and appointment type "<Appointment_Type>"
    When I select the first APC Easy Booking provider slot and continue
    Then the APC page shows the entered APC text "<Enrolment_Question>"
    And the APC page shows the entered APC text "<Enrolment_Message>"

    Examples:
      | Location                 | Reason      | Appointment_Type | Enrolment_Question                     | Enrolment_Message                  |
      | &PRE_SCREENING_LOCATION& | A new issue | Visit            | APC Are you enrolled at this practice | APC enrolment instruction message |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_MESSAGE
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_MESSAGE @PP-APC-06.08
  Scenario Template:S7-Easy Booking - answer Yes and verify the Manage My Health account question and message

    Given As a patient I sign out and open the Easy Booking health centre search
    And I search Easy Booking for "&EB_LOCATION_SEARCH&" and open Book Appointment for the location "&EB_LOCATION&"
    And I enter the APC Easy Booking reason "<Reason>" and appointment type "<Appointment_Type>"
    And I select the first APC Easy Booking provider slot and continue
    When I answer "Yes" to the APC Easy Booking question entered as "<Enrolment_Question>"
    Then the APC page shows the entered APC text "<Account_Question>"
    And the APC page shows the entered APC text "<Account_Message>"

    Examples:
      | Location                 | Reason      | Appointment_Type | Enrolment_Question                     | Account_Question                                 | Account_Message                    |
      | &PRE_SCREENING_LOCATION& | A new issue | Visit            | APC Are you enrolled at this practice | APC Do you have a Manage My Health account | APC MMH account requirement message |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_MESSAGE
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_MESSAGE @PP-APC-06.09
  Scenario Template:S7-Easy Booking - answer No and verify the Online Appointment Booking is not available message

    Given As a patient I sign out and open the Easy Booking health centre search
    And I search Easy Booking for "&EB_LOCATION_SEARCH&" and open Book Appointment for the location "&EB_LOCATION&"
    And I enter the APC Easy Booking reason "<Reason>" and appointment type "<Appointment_Type>"
    And I select the first APC Easy Booking provider slot and continue
    When I answer "No" to the APC Easy Booking question entered as "<Enrolment_Question>"
    Then the APC page shows the entered APC text "<Not_Available_Message>"

    Examples:
      | Location                 | Reason      | Appointment_Type | Enrolment_Question                     | Not_Available_Message                          |
      | &PRE_SCREENING_LOCATION& | A new issue | Visit            | APC Are you enrolled at this practice | APC online appointment booking not available |

  @WEB @APPOINTMENTS_MESSAGE @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @APPOINTMENTS_MESSAGE
  Scenario Template:S8-Restore the Easy Booking Banner Message to No

    Given As a Provider I am on HomePage and navigate to Appointment Message page
    And I select Health Center "<Health_Centre>" and I enable Banner Message to No
    Then I save the APC Appointment Message settings

    Examples:
      | Health_Centre                 |
      | &PRE_SCREENING_HEALTH_CENTRE& |
