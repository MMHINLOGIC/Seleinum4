Feature: Mobile_Health_Records_Prescription_Scenarios

  # Stage 14 (Health Records) runs under the ALEX patient account only (user
  # decision f260): the first step points the shared first step at the ALEX
  # workbook keys, and the case reads no value from the default account.
  #
  # HP-HR-01.01 coverage (checklist row: My Health Records -> Prescriptions;
  # Check Health Centre entries; More Info on one record; Select records ->
  # Export to Excel; Select records -> Export to PDF; expected: Prescriptions
  # match PMS; exports hold only selected records):
  #  - Steps 1-3 are covered by the scenario below against the app's own
  #    published values (workbook keys, all observed live on remoteemulator2
  #    under the ALEX login on 2026-12-11). Step 2 reads the banner's "most
  #    recent upload" date as the upload event: on 2026-12-11 it published an
  #    upload on 11 Dec 2026 for the record dated 20 Nov 2026, so the two dates
  #    are not compared.
  #  - Steps 4-5 (Select records -> Export to Excel/PDF) and the expected
  #    "exports hold only selected records" clause are NOT COVERED: the
  #    Prescriptions list and the expanded record publish no record-selection
  #    control (no checkbox/select action) and no Export/Excel/PDF control
  #    (probe dumps hr0101-probe3/5/6/7). No stand-in is asserted (f258 rule).
  #  - The expected "Prescriptions match PMS" clause is NOT COVERED: the device
  #    exposes only the health centre's uploaded record; no PMS reference data
  #    is reachable from the app, and the workbook's ALEX web prescription
  #    values describe a different, older record than the live one, so they
  #    cannot serve as the PMS expectation. REQUIREMENT QUESTION: what
  #    on-device evidence defines "match PMS"?
  #  The scenario is read-only: it creates, edits and deletes nothing.

  @MOBILE @Mobile_Health_Record @HAPPY_PATH_MOBILE @HP_HR_01_01
  Scenario: HP-HR-01.01 - Review the ALEX prescriptions and their Health Centre entries
    Given the patient is on the signed-in MMH Home screen for health records
    When I open the "&HP_HR_TILE&" tile from the MMH Home screen
    Then the Health Records page lists the record type "&HP_HR_TYPE_PRESCRIPTIONS&"
    When I open the record type "&HP_HR_TYPE_PRESCRIPTIONS&" in Health Records
    Then the "&HP_HR_TYPE_PRESCRIPTIONS&" Health Centre entries are listed with the published upload date
    When I view the record "&HP_HR_RECORD_ITEM&"
    Then the record's More Information section shows the published record details
