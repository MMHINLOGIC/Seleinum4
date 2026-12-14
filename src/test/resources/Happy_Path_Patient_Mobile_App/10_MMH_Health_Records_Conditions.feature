Feature: Mobile_Health_Records_Conditions_Scenarios

  # Stage 14 (Health Records) runs under the ALEX patient account only (user
  # decision f260): the first step points the shared first step at the ALEX
  # workbook keys, and the case reads no value from the default account.
  #
  # HP-HR-01.04 coverage (checklist row: My Health Records -> Conditions; Check
  # Health Centre entries; More Info on one record; Select records -> Export to
  # Excel; Select records -> Export to PDF; expected: Conditions match PMS;
  # exports hold only selected records). Ruled into scope when Classification was
  # renamed Conditions (user decision f313, superseding f275/f306):
  #  - Steps 1-3 are covered by the scenario below against the app's own
  #    published values (workbook keys, all observed live on remoteemulator2
  #    under the ALEX login on 2026-12-14: probe hr0304-probe1). Step 2 reads the
  #    banner's own upload event - "Conditions are uploaded by your health centre
  #    after they have been reviewed. The most recent upload was on <date> at
  #    <time> Please contact ..." (the merged upload-prefix and received anchors
  #    fit) - and the published record row; the two are not cross-checked (the
  #    health-centre upload event and the record's own date are different app
  #    facts, as HR-01.01..01.05 showed; the list published a 11 Dec 2026 upload
  #    for a record dated 20 Nov 2026). Step 3 expands the record through its
  #    View control and asserts the Conditions detail layout as published: the
  #    prescriber and location, the "Condition Info" section with its Condition
  #    Name / Date Recorded / Is Long Term? lines, and the "Clinician Notes"
  #    section with its note (probe hr0304-probe1-record-1; the layout differs
  #    from Prescriptions, Allergies, Immunisations and Clinician Notes and is
  #    not copied from them).
  #  - Steps 4-5 (Select records -> Export to Excel/PDF) and the expected
  #    "exports hold only selected records" clause are NOT COVERED: the Health
  #    Records landing, the Conditions list and the expanded record publish no
  #    record-selection control (no checkbox/select action) and no
  #    Export/Excel/PDF/Share control (keyword scans
  #    'export|excel|pdf|select|checkbox|download|share|more info' of probe dumps
  #    hr0304-probe1-landing, -conditions and -conditions-record-1: none; the
  #    only clickable controls are the app-bar back control and the page's help
  #    control). No stand-in is asserted (f258 rule).
  #  - The expected "Conditions match PMS" clause is NOT COVERED: the device
  #    exposes only the health centre's uploaded record; no PMS reference data is
  #    reachable from the app. REQUIREMENT QUESTION: what on-device evidence
  #    defines "match PMS"?
  # The scenario is read-only: it creates, edits and deletes nothing.

  @MOBILE @Mobile_Health_Record @HAPPY_PATH_MOBILE @HP_HR_01_04
  Scenario: HP-HR-01.04 - Review the ALEX conditions and their Health Centre entries
    Given the patient is on the signed-in MMH Home screen for health records
    When I open the "&HP_HR_TILE&" tile from the MMH Home screen
    Then the Health Records page lists the record type "&HP_HR_TYPE_CONDITIONS&"
    When I open the record type "&HP_HR_TYPE_CONDITIONS&" in Health Records by its list caption
    Then the "&HP_HR_TYPE_CONDITIONS&" entries are listed with their upload date for conditions
    When I expand the conditions record "&HP_HR_CONDITIONS_RECORD_ITEM&"
    Then the expanded conditions record shows its published details
