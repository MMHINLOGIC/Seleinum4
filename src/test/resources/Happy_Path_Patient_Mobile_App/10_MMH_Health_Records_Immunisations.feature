Feature: Mobile_Health_Records_Immunisation_Scenarios

  # Stage 14 (Health Records) runs under the ALEX patient account only (user
  # decision f260): the first step points the shared first step at the ALEX
  # workbook keys, and the case reads no value from the default account.
  #
  # HP-HR-01.03 coverage (checklist row: My Health Records -> Immunisations;
  # Check Health Centre entries; More Info on one record; Select records ->
  # Export to Excel; Select records -> Export to PDF; expected: Immunisations
  # match PMS; exports hold only selected records):
  #  - Steps 1-3 are covered by the scenario below against the app's own
  #    published values (workbook keys, observed live on remoteemulator2 under
  #    the ALEX login on 2026-12-11: probe hr0103-probe2). Step 2 reads the
  #    banner's "most recent upload" date as the upload event the banner
  #    publishes, and the published record row; the two are not cross-checked
  #    (the Health Centre upload event and the record's own date are different
  #    app facts, as HR-01.01/01.02 showed).
  #  - Steps 4-5 (Select records -> Export to Excel/PDF) and the expected
  #    "exports hold only selected records" clause are NOT COVERED: the Health
  #    Records landing, the Immunisations list, the expanded record and their
  #    app bars publish no record-selection control (the only clickable node on
  #    each page is the app-bar back button) and no Export/Excel/PDF control
  #    (keyword scans of probe dumps hr0103-probe2-landing/-immunisations/
  #    -record-1). No stand-in is asserted (f258 rule).
  #  - The expected "Immunisations match PMS" clause is NOT COVERED: the device
  #    exposes only the health centre's uploaded record; no PMS reference data
  #    is reachable from the app. REQUIREMENT QUESTION: what on-device evidence
  #    defines "match PMS"?
  # The scenario is read-only: it creates, edits and deletes nothing.

  @MOBILE @Mobile_Health_Record @HAPPY_PATH_MOBILE @HP_HR_01_03
  Scenario: HP-HR-01.03 - Review the ALEX immunisations and their Health Centre entries
    Given the patient is on the signed-in MMH Home screen for health records
    When I open the "&HP_HR_TILE&" tile from the MMH Home screen
    Then the Health Records page lists the record type "&HP_HR_TYPE_IMMUNISATIONS&"
    When I open the record type "&HP_HR_TYPE_IMMUNISATIONS&" in Health Records
    Then the "&HP_HR_TYPE_IMMUNISATIONS&" entries are listed with their upload date for immunisations
    When I expand the immunisation record "&HP_HR_IMMUNISATION_RECORD_ITEM&"
    Then the expanded immunisation record shows its published details
