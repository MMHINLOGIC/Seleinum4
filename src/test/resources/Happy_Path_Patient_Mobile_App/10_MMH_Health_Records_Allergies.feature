Feature: Mobile_Health_Records_Allergy_Scenarios

  # Stage 14 (Health Records) runs under the ALEX patient account only (user
  # decision f260): the first step points the shared first step at the ALEX
  # workbook keys, and the case reads no value from the default account.
  #
  # HP-HR-01.02 coverage (checklist row: My Health Records -> Allergies; Check
  # Health Centre entries; More Info on one record; Select records -> Export to
  # Excel; Select records -> Export to PDF; expected: Allergies match PMS;
  # exports hold only selected records):
  #  - Steps 1-3 are covered by the scenario below against the app's own
  #    published values (workbook keys, observed live on remoteemulator2 under
  #    the ALEX login on 2026-12-11: probes hr0102-probe1/2). Step 2 reads the
  #    banner's "most recent upload" date as the upload event the banner
  #    publishes, and the published record row; the two are not cross-checked
  #    (the Health Centre upload event and the record's own date are different
  #    app facts, as HR-01.01 showed).
  #  - Steps 4-5 (Select records -> Export to Excel/PDF) and the expected
  #    "exports hold only selected records" clause are NOT COVERED: the Health
  #    Records landing, the Allergies list, its scrolled state, the expanded
  #    record and its app bar publish no record-selection control (no
  #    checkbox/select action) and no Export/Excel/PDF control (probe dumps
  #    hr0102-probe1-allergies/record-1 and hr0102-probe2-landing). No stand-in
  #    is asserted (f258 rule).
  #  - The expected "Allergies match PMS" clause is NOT COVERED: the device
  #    exposes only the health centre's uploaded record; no PMS reference data
  #    is reachable from the app. REQUIREMENT QUESTION: what on-device evidence
  #    defines "match PMS"?
  # The scenario is read-only: it creates, edits and deletes nothing.

  @MOBILE @Mobile_Health_Record @HAPPY_PATH_MOBILE @HP_HR_01_02
  Scenario: HP-HR-01.02 - Review the ALEX allergies and their Health Centre entries
    Given the patient is on the signed-in MMH Home screen for health records
    When I open the "&HP_HR_TILE&" tile from the MMH Home screen
    Then the Health Records page lists the record type "&HP_HR_TYPE_ALLERGIES&"
    When I open the record type "&HP_HR_TYPE_ALLERGIES&" in Health Records
    Then the "&HP_HR_TYPE_ALLERGIES&" entries published by the health centre are listed with their upload date
    When I expand the allergy record "&HP_HR_ALLERGY_RECORD_ITEM&"
    Then the expanded allergy record shows its published details
