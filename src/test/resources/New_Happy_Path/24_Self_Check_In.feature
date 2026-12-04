Feature: Self Check-in

  # Self Check-in is a signed-out kiosk page (/er/vm46/self), so this feature has no login scenario.
  # Scenario numbers follow the agreed Self Check-in scenario flows (Scenario 1 to 18).
  # Scenarios 3 to 18 are not scripted yet: on UAT every Your Details lookup fails
  # ('We are currently experiencing technical difficulties'; GetPatientDetailsWithoutNhiId returns 500).


  # Scenario 1 | Referral Yes -> 'Please proceed to reception and they will load your details'
  @WEB @SELF_CHECK_IN @HAPPY_PATH @PATIENT_SELF_CHECK_IN @SCI_SCENARIO_01 @New_Happy_Path
  Scenario Template: Self Check-in Scenario 1 - Referral Yes sends the patient to reception

    Given the patient opens Self Check-in in "<Self Check-in>"
    When the patient clicks "Next" on Self Check-in
    Then Self Check-in asks whether the patient has a letter of referral
    When the patient clicks "Yes" on Self Check-in
    Then Self Check-in shows the reception message "<Message>"

    Examples:
      | Self Check-in | Message                        |
      | &SCI_URL&     | &SCI_REFERRAL_YES_MESSAGE&     |


  # Scenario 2 | Referral No -> Your Details page
  @WEB @SELF_CHECK_IN @HAPPY_PATH @PATIENT_SELF_CHECK_IN @SCI_SCENARIO_02 @New_Happy_Path
  Scenario Template: Self Check-in Scenario 2 - Referral No opens Your Details

    Given the patient opens Self Check-in in "<Self Check-in>"
    When the patient clicks "Next" on Self Check-in
    Then Self Check-in asks whether the patient has a letter of referral
    When the patient clicks "No" on Self Check-in
    Then Self Check-in shows the Your Details page

    Examples:
      | Self Check-in |
      | &SCI_URL&     |
