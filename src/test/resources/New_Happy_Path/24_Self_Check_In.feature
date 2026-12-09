Feature: Self Check-in

  # Self Check-in is a signed-out kiosk page (/er/vm46/self), so this feature has no login scenario.
  # Scenario numbers follow the agreed Self Check-in scenario flows (Scenario 1 to 18).
  # Patient data (';' separated, an &KEY& or the values): first name;last name (RANDOM = new random patient);dob;mobile
  # The Your Details lookup takes 20 to 40 seconds on UAT. Some practices show a terms page (I ACCEPT) after the lookup.
  # Returning Casual Patient (Scenarios 7 to 9) must already exist as a casual patient: Autosci Rndqx was created
  # on UAT on 10 Dec 2026 by the Scenario 3 flow.
  # Register patient with Appt (Scenarios 14 to 18) needs an appointment for qrpat2fn qrpat2 at this practice
  # before the run: today and within the check-in window (14 to 16), later today (17), or past its time (18).


  # Scenario 1 | Referral Yes -> 'Please proceed to reception and they will load your details'
  @WEB @SELF_CHECK_IN  @New_Happy_Path @HP-SCI-02.07
  Scenario Template: Self Check-in Scenario 1 - Referral Yes sends the patient to reception - Self Check-in Module

    Given the patient opens Self Check-in in "<Self Check-in>"
    When the patient clicks "Next" on Self Check-in
    Then Self Check-in asks whether the patient has a letter of referral
    When the patient clicks "Yes" on Self Check-in
    Then Self Check-in shows the reception message "<Message>"

    Examples:
      | Self Check-in | Message                        |
      | &SCI_URL&     | &SCI_REFERRAL_YES_MESSAGE&     |


  # Scenario 2 | Referral No -> Your Details page
  @WEB @SELF_CHECK_IN  @New_Happy_Path
  Scenario Template: Self Check-in Scenario 2 - Referral No opens Your Details - Self Check-in Module

    Given the patient opens Self Check-in in "<Self Check-in>"
    When the patient clicks "Next" on Self Check-in
    Then Self Check-in asks whether the patient has a letter of referral
    When the patient clicks "No" on Self Check-in
    Then Self Check-in shows the Your Details page

    Examples:
      | Self Check-in |
      | &SCI_URL&     |


  @WEB @SELF_CHECK_IN  @New_Happy_Path @HP-SCI-01.01
  Scenario Template: Self Check-in Scenario 2 - Referral No opens Your Details - Self Check-in Module

    Given the patient opens Self Check-in in "<Self Check-in>"
    When the patient clicks "Next" on Self Check-in
    Then Self Check-in asks whether the patient has a letter of referral
    When the patient clicks "No" on Self Check-in
    Then Self Check-in shows the Your Details page

    Examples:
      | Self Check-in |
      | &SCI_URL&     |


  # Scenario 3 | New Casual Patient: not found -> I'm a New Patient -> ACC No -> Casual Patient Details -> Contact Details -> Authority -> Submit -> Check-in Complete
  @WEB @SELF_CHECK_IN  @New_Happy_Path
  Scenario Template: Self Check-in Scenario 3 - New Casual Patient with no ACC completes check-in - Self Check-in Module

    Given the patient opens Self Check-in in "<Self Check-in>"
    When the patient clicks "Next" on Self Check-in
    And the patient clicks "No" on Self Check-in
    Then Self Check-in shows the Your Details page
    When the patient enters Your Details "<Patient>" on Self Check-in
    Then Self Check-in shows We couldn't find your details
    When the patient clicks "CONTINUE AS A NEW PATIENT" on Self Check-in
    And the patient accepts the practice terms on Self Check-in
    And the patient answers "No" to the accident or injury question
    And the patient fills the Casual Patient Details "<Casual Details>"
    And the patient fills the Contact Details "<Contact Details>"
    And the patient completes the Authority page and submits
    Then Self Check-in shows Check-in Complete

    Examples:
      | Self Check-in | Patient                            | Casual Details                                                                                                  | Contact Details                           |
      | &SCI_URL&     | Autosci;RANDOM;01/02/1991;0211234567 | Mr;Male;Male;New Zealand;Auckland;New Zealand European;10 Queen Street;Auckland Central;Auckland;New Zealand;1010 | RANDOM;Emerg;Contact;Friend;0217654321 |


  # Scenario 4 | New Casual Patient: ACC Yes -> previously treated Yes -> reception message
  @WEB @SELF_CHECK_IN  @New_Happy_Path
  Scenario Template: Self Check-in Scenario 4 - New Casual Patient with a previously treated ACC injury is sent to reception - Self Check-in Module

    Given the patient opens Self Check-in in "<Self Check-in>"
    When the patient clicks "Next" on Self Check-in
    And the patient clicks "No" on Self Check-in
    And the patient enters Your Details "<Patient>" on Self Check-in
    Then Self Check-in shows We couldn't find your details
    When the patient clicks "CONTINUE AS A NEW PATIENT" on Self Check-in
    And the patient accepts the practice terms on Self Check-in
    And the patient answers "Yes" to the accident or injury question
    And the patient answers "Yes" to the previously treated question
    Then Self Check-in shows the reception message "<Message>"

    Examples:
      | Self Check-in | Patient                            | Message                                                                           |
      | &SCI_URL&     | Autosci;RANDOM;03/04/1992;0213456789 | Please go to the reception desk and let them know you have an existing ACC injury. |


  # Scenario 5 | New Casual Patient: ACC Yes -> previously treated No -> Casual Patient Details -> Contact Details -> Authority -> ACC Injury Claim (2 pages) -> Check-in Complete
  @WEB @SELF_CHECK_IN  @New_Happy_Path
  Scenario Template: Self Check-in Scenario 5 - New Casual Patient with a new ACC injury completes the ACC claim - Self Check-in Module

    Given the patient opens Self Check-in in "<Self Check-in>"
    When the patient clicks "Next" on Self Check-in
    And the patient clicks "No" on Self Check-in
    And the patient enters Your Details "<Patient>" on Self Check-in
    Then Self Check-in shows We couldn't find your details
    When the patient clicks "CONTINUE AS A NEW PATIENT" on Self Check-in
    And the patient accepts the practice terms on Self Check-in
    And the patient answers "Yes" to the accident or injury question
    And the patient answers "No" to the previously treated question
    And the patient fills the Casual Patient Details "<Casual Details>"
    And the patient fills the Contact Details "<Contact Details>"
    And the patient completes the Authority page and submits
    Then Self Check-in shows the "ACC Injury Claim" page
    When the patient completes the ACC Injury Claim first page "<Injury Details>"
    And the patient completes the ACC Injury Claim second page and submits
    Then Self Check-in shows Check-in Complete

    Examples:
      | Self Check-in | Patient                            | Casual Details                                                                                                  | Contact Details                           | Injury Details                                                              |
      | &SCI_URL&     | Autosci;RANDOM;05/06/1993;0214567890 | Mr;Male;Male;New Zealand;Auckland;New Zealand European;10 Queen Street;Auckland Central;Auckland;New Zealand;1010 | RANDOM;Emerg;Contact;Friend;0217654321 | Home;Auckland City;Left wrist;Cleaning the kitchen;Slipped on wet floor |


  # Scenario 6 | New Casual Patient: ACC Yes -> previously treated No -> Casual Patient Details -> Cancel this form -> reception message
  @WEB @SELF_CHECK_IN  @New_Happy_Path
  Scenario Template: Self Check-in Scenario 6 - New Casual Patient cancels the Casual Patient form - Self Check-in Module

    Given the patient opens Self Check-in in "<Self Check-in>"
    When the patient clicks "Next" on Self Check-in
    And the patient clicks "No" on Self Check-in
    And the patient enters Your Details "<Patient>" on Self Check-in
    Then Self Check-in shows We couldn't find your details
    When the patient clicks "CONTINUE AS A NEW PATIENT" on Self Check-in
    And the patient accepts the practice terms on Self Check-in
    And the patient answers "Yes" to the accident or injury question
    And the patient answers "No" to the previously treated question
    Then Self Check-in shows the "Casual Patient Details" page
    When the patient clicks "Cancel this form" on Self Check-in
    Then Self Check-in shows the reception message "<Message>"

    Examples:
      | Self Check-in | Patient                            | Message                                                                                                     |
      | &SCI_URL&     | Autosci;RANDOM;07/08/1994;0215678901 | Please proceed to reception and let them know that you have not completed the Arrival Form for casual patients |


  # Scenario 7 | Returning Casual Patient: found -> ACC No -> Check-in Complete
  @WEB @SELF_CHECK_IN  @New_Happy_Path
  Scenario Template: Self Check-in Scenario 7 - Returning Casual Patient with no ACC completes check-in - Self Check-in Module

    Given the patient opens Self Check-in in "<Self Check-in>"
    When the patient clicks "Next" on Self Check-in
    And the patient clicks "No" on Self Check-in
    And the patient enters Your Details "<Patient>" on Self Check-in
    Then Self Check-in shows We've found your details
    When the patient clicks "CONTINUE" on Self Check-in
    And the patient accepts the practice terms on Self Check-in
    And the patient answers "No" to the accident or injury question
    Then Self Check-in shows Check-in Complete

    Examples:
      | Self Check-in | Patient                           |
      | &SCI_URL&     | Autosci;Rndqx;01/02/1991;0211234567 |


  # Scenario 8 | Returning Casual Patient: found -> ACC Yes -> previously treated No -> ACC Injury Claim (2 pages) -> Check-in Complete
  @WEB @SELF_CHECK_IN  @New_Happy_Path
  Scenario Template: Self Check-in Scenario 8 - Returning Casual Patient with a new ACC injury completes the ACC claim - Self Check-in Module

    Given the patient opens Self Check-in in "<Self Check-in>"
    When the patient clicks "Next" on Self Check-in
    And the patient clicks "No" on Self Check-in
    And the patient enters Your Details "<Patient>" on Self Check-in
    Then Self Check-in shows We've found your details
    When the patient clicks "CONTINUE" on Self Check-in
    And the patient accepts the practice terms on Self Check-in
    And the patient answers "Yes" to the accident or injury question
    And the patient answers "No" to the previously treated question
    Then Self Check-in shows the "ACC Injury Claim" page
    When the patient completes the ACC Injury Claim first page "<Injury Details>"
    And the patient completes the ACC Injury Claim second page and submits
    Then Self Check-in shows Check-in Complete

    Examples:
      | Self Check-in | Patient                           | Injury Details                                                              |
      | &SCI_URL&     | Autosci;Rndqx;01/02/1991;0211234567 | Home;Auckland City;Left wrist;Cleaning the kitchen;Slipped on wet floor |


  # Scenario 9 | Returning Casual Patient: found -> ACC Yes -> previously treated Yes -> reception message
  @WEB @SELF_CHECK_IN  @New_Happy_Path
  Scenario Template: Self Check-in Scenario 9 - Returning Casual Patient with a previously treated ACC injury is sent to reception - Self Check-in Module

    Given the patient opens Self Check-in in "<Self Check-in>"
    When the patient clicks "Next" on Self Check-in
    And the patient clicks "No" on Self Check-in
    And the patient enters Your Details "<Patient>" on Self Check-in
    Then Self Check-in shows We've found your details
    When the patient clicks "CONTINUE" on Self Check-in
    And the patient accepts the practice terms on Self Check-in
    And the patient answers "Yes" to the accident or injury question
    And the patient answers "Yes" to the previously treated question
    Then Self Check-in shows the reception message "<Message>"

    Examples:
      | Self Check-in | Patient                           | Message                                                                           |
      | &SCI_URL&     | Autosci;Rndqx;01/02/1991;0211234567 | Please go to the reception desk and let them know you have an existing ACC injury. |


  # Scenario 10 | Not found -> I'm a Returning Patient (SEE RECEPTION) -> 'Please visit reception and they will help find your record.'
  @WEB @SELF_CHECK_IN  @New_Happy_Path
  Scenario Template: Self Check-in Scenario 10 - Patient not found chooses See Reception - Self Check-in Module

    Given the patient opens Self Check-in in "<Self Check-in>"
    When the patient clicks "Next" on Self Check-in
    And the patient clicks "No" on Self Check-in
    And the patient enters Your Details "<Patient>" on Self Check-in
    Then Self Check-in shows We couldn't find your details
    When the patient clicks "SEE RECEPTION" on Self Check-in
    Then Self Check-in shows the popup message "<Message>"

    Examples:
      | Self Check-in | Patient                            | Message                                                    |
      | &SCI_URL&     | Autosci;RANDOM;09/10/1995;0216789012 | Please visit reception and they will help find your record. |


  # Scenario 11 | Register Patient (no appointment): found -> ACC No -> Check-in Complete
  @WEB @SELF_CHECK_IN  @New_Happy_Path
  Scenario Template: Self Check-in Scenario 11 - Registered Patient with no ACC completes check-in - Self Check-in Module

    Given the patient opens Self Check-in in "<Self Check-in>"
    When the patient clicks "Next" on Self Check-in
    And the patient clicks "No" on Self Check-in
    And the patient enters Your Details "<Patient>" on Self Check-in
    Then Self Check-in shows We've found your details
    When the patient clicks "CONTINUE" on Self Check-in
    And the patient accepts the practice terms on Self Check-in
    And the patient answers "No" to the accident or injury question
    Then Self Check-in shows Check-in Complete

    Examples:
      | Self Check-in | Patient                              |
      | &SCI_URL&     | qrpat2fn;qrpat2;05/05/1995;2109137528 |


  # Scenario 12 | Register Patient (no appointment): found -> ACC Yes -> previously treated Yes -> reception message
  @WEB @SELF_CHECK_IN  @New_Happy_Path
  Scenario Template: Self Check-in Scenario 12 - Registered Patient with a previously treated ACC injury is sent to reception - Self Check-in Module

    Given the patient opens Self Check-in in "<Self Check-in>"
    When the patient clicks "Next" on Self Check-in
    And the patient clicks "No" on Self Check-in
    And the patient enters Your Details "<Patient>" on Self Check-in
    Then Self Check-in shows We've found your details
    When the patient clicks "CONTINUE" on Self Check-in
    And the patient accepts the practice terms on Self Check-in
    And the patient answers "Yes" to the accident or injury question
    And the patient answers "Yes" to the previously treated question
    Then Self Check-in shows the reception message "<Message>"

    Examples:
      | Self Check-in | Patient                              | Message                                                                           |
      | &SCI_URL&     | qrpat2fn;qrpat2;05/05/1995;2109137528 | Please go to the reception desk and let them know you have an existing ACC injury. |


  # Scenario 13 | Register Patient (no appointment): found -> ACC Yes -> previously treated No -> ACC Injury Claim (2 pages) -> Check-in Complete
  @WEB @SELF_CHECK_IN  @New_Happy_Path
  Scenario Template: Self Check-in Scenario 13 - Registered Patient with a new ACC injury completes the ACC claim - Self Check-in Module

    Given the patient opens Self Check-in in "<Self Check-in>"
    When the patient clicks "Next" on Self Check-in
    And the patient clicks "No" on Self Check-in
    And the patient enters Your Details "<Patient>" on Self Check-in
    Then Self Check-in shows We've found your details
    When the patient clicks "CONTINUE" on Self Check-in
    And the patient accepts the practice terms on Self Check-in
    And the patient answers "Yes" to the accident or injury question
    And the patient answers "No" to the previously treated question
    Then Self Check-in shows the "ACC Injury Claim" page
    When the patient completes the ACC Injury Claim first page "<Injury Details>"
    And the patient completes the ACC Injury Claim second page and submits
    Then Self Check-in shows Check-in Complete

    Examples:
      | Self Check-in | Patient                              | Injury Details                                                              |
      | &SCI_URL&     | qrpat2fn;qrpat2;05/05/1995;2109137528 | Home;Auckland City;Left wrist;Cleaning the kitchen;Slipped on wet floor |


  # Scenarios 14 to 18 need an appointment for the registered patient at this practice (see the note at the top).
  # The appointment screens were not seen live yet; their messages are checked by text.

  # Scenario 14 | Register patient with Appt: ACC No -> Check-in Complete; checking in again shows 'You're already checked in'
  @WEB @SELF_CHECK_IN  @New_Happy_Path @SCI_APPOINTMENT
  Scenario Template: Self Check-in Scenario 14 - Registered Patient with an appointment checks in and cannot check in again - Self Check-in Module

    Given the patient opens Self Check-in in "<Self Check-in>"
    When the patient clicks "Next" on Self Check-in
    And the patient clicks "No" on Self Check-in
    And the patient enters Your Details "<Patient>" on Self Check-in
    Then Self Check-in shows We've found your details
    When the patient clicks "CONTINUE" on Self Check-in
    And the patient accepts the practice terms on Self Check-in
    And the patient answers "No" to the accident or injury question
    Then Self Check-in shows Check-in Complete
    Given the patient opens Self Check-in in "<Self Check-in>"
    When the patient clicks "Next" on Self Check-in
    And the patient clicks "No" on Self Check-in
    And the patient enters Your Details "<Patient>" on Self Check-in
    Then Self Check-in shows the message "<Message>"

    Examples:
      | Self Check-in | Patient                              | Message                  |
      | &SCI_URL&     | qrpat2fn;qrpat2;05/05/1995;2109137528 | You're already checked in |


  # Scenario 15 | Register patient with Appt: ACC Yes -> previously treated Yes -> Check-in Complete
  @WEB @SELF_CHECK_IN  @New_Happy_Path @SCI_APPOINTMENT
  Scenario Template: Self Check-in Scenario 15 - Registered Patient with an appointment and a previously treated ACC injury completes check-in - Self Check-in Module

    Given the patient opens Self Check-in in "<Self Check-in>"
    When the patient clicks "Next" on Self Check-in
    And the patient clicks "No" on Self Check-in
    And the patient enters Your Details "<Patient>" on Self Check-in
    Then Self Check-in shows We've found your details
    When the patient clicks "CONTINUE" on Self Check-in
    And the patient accepts the practice terms on Self Check-in
    And the patient answers "Yes" to the accident or injury question
    And the patient answers "Yes" to the previously treated question
    Then Self Check-in shows Check-in Complete

    Examples:
      | Self Check-in | Patient                              |
      | &SCI_URL&     | qrpat2fn;qrpat2;05/05/1995;2109137528 |


  # Scenario 16 | Register patient with Appt: ACC Yes -> previously treated No -> ACC Injury Claim (2 pages) -> Check-in Complete
  @WEB @SELF_CHECK_IN  @New_Happy_Path @SCI_APPOINTMENT
  Scenario Template: Self Check-in Scenario 16 - Registered Patient with an appointment and a new ACC injury completes the ACC claim - Self Check-in Module

    Given the patient opens Self Check-in in "<Self Check-in>"
    When the patient clicks "Next" on Self Check-in
    And the patient clicks "No" on Self Check-in
    And the patient enters Your Details "<Patient>" on Self Check-in
    Then Self Check-in shows We've found your details
    When the patient clicks "CONTINUE" on Self Check-in
    And the patient accepts the practice terms on Self Check-in
    And the patient answers "Yes" to the accident or injury question
    And the patient answers "No" to the previously treated question
    Then Self Check-in shows the "ACC Injury Claim" page
    When the patient completes the ACC Injury Claim first page "<Injury Details>"
    And the patient completes the ACC Injury Claim second page and submits
    Then Self Check-in shows Check-in Complete

    Examples:
      | Self Check-in | Patient                              | Injury Details                                                              |
      | &SCI_URL&     | qrpat2fn;qrpat2;05/05/1995;2109137528 | Home;Auckland City;Left wrist;Cleaning the kitchen;Slipped on wet floor |


  # Scenario 17 | Register patient with Appt: before the appointment time -> 'You have arrived early'
  @WEB @SELF_CHECK_IN  @New_Happy_Path @SCI_APPOINTMENT
  Scenario Template: Self Check-in Scenario 17 - Registered Patient checking in before the appointment time has arrived early - Self Check-in Module

    Given the patient opens Self Check-in in "<Self Check-in>"
    When the patient clicks "Next" on Self Check-in
    And the patient clicks "No" on Self Check-in
    And the patient enters Your Details "<Patient>" on Self Check-in
    Then Self Check-in shows the message "<Message>"

    Examples:
      | Self Check-in | Patient                              | Message                |
      | &SCI_URL&     | qrpat2fn;qrpat2;05/05/1995;2109137528 | You have arrived early |


  # Scenario 18 | Register patient with Appt: after the appointment time -> message as given in the scenario flow
  @WEB @SELF_CHECK_IN  @New_Happy_Path @SCI_APPOINTMENT
  Scenario Template: Self Check-in Scenario 18 - Registered Patient checking in after the appointment time - Self Check-in Module

    Given the patient opens Self Check-in in "<Self Check-in>"
    When the patient clicks "Next" on Self Check-in
    And the patient clicks "No" on Self Check-in
    And the patient enters Your Details "<Patient>" on Self Check-in
    Then Self Check-in shows the message "<Message>"

    Examples:
      | Self Check-in | Patient                              | Message                |
      | &SCI_URL&     | qrpat2fn;qrpat2;05/05/1995;2109137528 | You have arrived early |
