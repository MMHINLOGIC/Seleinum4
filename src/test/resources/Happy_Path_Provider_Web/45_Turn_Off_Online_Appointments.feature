Feature: Turn Off Online Appointments


  @WEB @PROVIDER_HAPPY_PATH @TURN_OFF_ONLINE_APPOINTMENTS
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @TURN_OFF_ONLINE_APPOINTMENTS
  Scenario Template: Prep- Canceling all the appointments

    Given As a user I am on HomePage
    And I navigate to the "<Appointment>" Future Appointments page
    And I canceling all the available appointments

    Examples:
      | Appointment           |
      | Upcoming Appointments |

  @WEB @PROVIDER_HAPPY_PATH @TURN_OFF_ONLINE_APPOINTMENTS
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @TURN_OFF_ONLINE_APPOINTMENTS @PP-APC-03.01 @PP-APC-03.02 @PP-APC-03.05
  Scenario Template:S1-Provider turns off online appointments and the Turn-Off Appointments Audit shows the Off entry

    Given As a Provider I am on HomePage and navigate to Appointment Setting page
    And I navigate to Turn Off Online Appointments "<Location>" and Enable turn-off online appointments checkbox click save button then I see turned-off Message
    When As a Provider I am on HomePage and navigate to Appointment Setting page
    And I navigate to Turn Off Appointment Audit page
    Then I should see the APC Turn-Off Appointments audit row for "<Location>" with activity "<Activity>" by "<Staff>"

    Examples:
      | Location   | Activity   | Staff    |
      | &LOCATION& | Turned Off | GP2WHITE |

  @WEB @PROVIDER_HAPPY_PATH @TURN_OFF_ONLINE_APPOINTMENTS
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @TURN_OFF_ONLINE_APPOINTMENTS @PP-APC-03.01
  Scenario Template:S1-Turn off - verify the unavailable message on the post login Book Appointment page

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment select Default Location with Default Provider
    When I select the APC patient booking health centre, location and patient "<Health_Centre>"
    Then the APC page shows the text "<Unavailable_Message>"

    Examples:
      | Health_Centre | Unavailable_Message                                                          |
      | &LOCATION&    | Online appointments are currently unavailable at your health centre         |

  @WEB @PROVIDER_HAPPY_PATH @TURN_OFF_ONLINE_APPOINTMENTS @PP-APC-03.02
  Scenario Template:S1-Turn off - verify the unavailable message on Easy Booking

    Given As a patient I sign out and open the Easy Booking health centre search
    And I search Easy Booking for "&EB_LOCATION_SEARCH&" and open Book Appointment for the location "&EB_LOCATION&"
    Then the APC page shows the text "<Unavailable_Message>"
    And the APC page shows the text "<Contact_Message>"

    Examples:
      | Location                 | Unavailable_Message                                                  | Contact_Message                    |
      | &PRE_SCREENING_LOCATION& | Online appointments are currently unavailable at your health centre | Please contact them directly       |

  @WEB @PROVIDER_HAPPY_PATH @TURN_OFF_ONLINE_APPOINTMENTS
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @TURN_OFF_ONLINE_APPOINTMENTS @PP-APC-03.03 @PP-APC-03.04 @PP-APC-03.06
  Scenario Template:S2-Provider turns online appointments back on and the Turn-Off Appointments Audit shows the On entry

    Given As a Provider I am on HomePage and navigate to Appointment Setting page
    And I navigate to Turn On Online Appointments "<Location>" and Enable turn-On online appointments checkbox click save button then I see turned-On Message
    When As a Provider I am on HomePage and navigate to Appointment Setting page
    And I navigate to Turn Off Appointment Audit page
    Then I should see the APC Turn-Off Appointments audit row for "<Location>" with activity "<Activity>" by "<Staff>"

    Examples:
      | Location   | Activity  | Staff    |
      | &LOCATION& | Turned On | GP2WHITE |

  @WEB @PROVIDER_HAPPY_PATH @TURN_OFF_ONLINE_APPOINTMENTS
  Scenario Template: User Successfully logs in to the MMH Patient Portal.

    Given the provider is on the MMH login page with a cleared browser session
    And As a user Launch the "<V1 Portal>"
    And I enter "<Email Address>" and "<Password>"
    When I click login button
    Then I should see user successfully logs in to the MMH portal

    Examples:
      | V1 Portal | Email Address        | Password              |
      | &URL&     | &PATIENT_USER_LOGIN& | &PASSWORD FOR DOCTOR& |

  @WEB @PROVIDER_HAPPY_PATH @TURN_OFF_ONLINE_APPOINTMENTS @PP-APC-03.03
  Scenario Template:S2-Turn on - verify the slots are available again on the post login Book Appointment page

    Given As a user I am on HomePage and navigate to Patient Book Appointment Page in Appointments
    And I navigate to Book Appointment select Default Location with Default Provider
    When I fill the APC patient booking form up to the date "<Appointment_Details>"
    Then the APC page does not show the text "<Unavailable_Message>"
    And the APC patient booking slot "<Slot_Time>" is displayed

    Examples:
      | Appointment_Details      | Unavailable_Message                                                  | Slot_Time |
      | &BOOK_VISIT_APPOINTMENT& | Online appointments are currently unavailable at your health centre | 9:00 AM   |

  @WEB @PROVIDER_HAPPY_PATH @TURN_OFF_ONLINE_APPOINTMENTS @PP-APC-03.04
  Scenario Template:S2-Turn on - verify the slots are available again on Easy Booking

    Given As a patient I sign out and open the Easy Booking health centre search
    And I search Easy Booking for "&EB_LOCATION_SEARCH&" and open Book Appointment for the location "&EB_LOCATION&"
    When I enter the APC Easy Booking reason "<Reason>" and appointment type "<Appointment_Type>"
    Then the APC Easy Booking page shows available slots

    Examples:
      | Location                 | Reason      | Appointment_Type |
      | &PRE_SCREENING_LOCATION& | A new issue | Visit            |
