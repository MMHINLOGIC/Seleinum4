Feature: Mobile_Health_Records_Clinician_Notes_Scenarios

  # Stage 14 (Health Records) runs under the ALEX patient account only (user
  # decision f260): the first step points the shared first step at the ALEX
  # workbook keys, and the case reads no value from the default account.
  #
  # HP-HR-01.05 coverage (checklist row: My Health Records -> Clinician Notes;
  # Check Health Centre entries; More Info on one record; Select records ->
  # Export to Excel; Select records -> Export to PDF; expected: Clinician Notes
  # match PMS; exports hold only selected records):
  #  - Steps 1-3 are covered by the scenario below against the app's own
  #    published values (workbook keys, observed live on remoteemulator2 under
  #    the ALEX login on 2026-12-11: probes hr0105-probe1/2/3). Step 2 reads the
  #    banner's own "your records are up to date as of" upload date and the
  #    published record row; the two are not cross-checked (the health-centre
  #    upload event and the record's own date are different app facts, as
  #    HR-01.01..01.03 showed). Step 3 expands the record through its View
  #    control and asserts the Clinician Notes detail layout as published:
  #    the clinician, the "Visit Information" section and its Visit Type /
  #    Visit Date lines (probe hr0105-probe3-record-1; the layout differs from
  #    Prescriptions, Allergies and Immunisations and is not copied from them).
  #  - Steps 4-5 (Select records -> Export to Excel/PDF) and the expected
  #    "exports hold only selected records" clause are NOT COVERED: the Health
  #    Records landing, the Clinician Notes list and the expanded record publish
  #    no record-selection control and no Export/Excel/PDF/Share control
  #    (keyword scans 'export|excel|pdf|select|checkbox|download|share' of probe
  #    dumps hr0105-probe1-landing/-clinician-notes, hr0105-probe3-record-1: none;
  #    the only clickable node on the list page is the app-bar back control).
  #    No stand-in is asserted (f258 rule).
  #  - The expected "Clinician Notes match PMS" clause is NOT COVERED: the
  #    device exposes only the health centre's uploaded record; no PMS reference
  #    data is reachable from the app. REQUIREMENT QUESTION: what on-device
  #    evidence defines "match PMS"?
  # The scenario is read-only: it creates, edits and deletes nothing.

  @MOBILE @Mobile_Health_Record @HAPPY_PATH_MOBILE @HP_HR_01_05
  Scenario: HP-HR-01.05 - Review the ALEX clinician notes and their Health Centre entries
    Given the patient is on the signed-in MMH Home screen for health records
    When I open the "&HP_HR_TILE&" tile from the MMH Home screen
    Then the Health Records page lists the record type "&HP_HR_TYPE_CLINICIAN_NOTES&"
    When I open the record type "&HP_HR_TYPE_CLINICIAN_NOTES&" in Health Records by its list caption
    Then the "&HP_HR_TYPE_CLINICIAN_NOTES&" entries are listed with their upload date for clinician notes
    When I expand the clinician notes record "&HP_HR_CLINICIAN_NOTES_RECORD_ITEM&"
    Then the expanded clinician notes record shows its published details
