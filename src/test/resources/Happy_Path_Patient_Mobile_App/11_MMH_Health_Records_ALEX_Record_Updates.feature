Feature: Mobile_Health_Records_ALEX_Record_Updates_Scenarios

  # Stage 14 — HR-03 family ("ALEX record" cases). User ruling f294: these cases
  # cover the MOBILE steps only, read-only, under the ALEX patient account
  # (f260). The provider-portal survey (f288/f290) found no writable PMS
  # (health-centre) record surface anywhere reachable from this tooling, so the
  # PMS-side step of each HR-03 checklist is recorded NOT COVERED below and
  # nothing in this feature stands in for it.
  #
  # HP-HR-03.01 coverage (checklist row: update a Prescription record in ALEX;
  # open My Health Records -> Prescriptions; click Refresh; check the New badge
  # and the HC info frame date/time; expected: new record shown instantly with
  # New badge (24 h) and received time):
  #
  #  - Step 1 ("Update a Prescription record in ALEX") is NOT COVERED (f290):
  #    every reachable provider surface is read-only for PMS records — the
  #    signed-in ALEX provider portal's complete API inventory (774 endpoints
  #    captured from the live client) shows every PMS record type Get-only
  #    (prescriptions, allergies, immunisations, lab results, recalls,
  #    visits/notes) — and only the ALEX PMS (Medtech) writes them; no PMS path
  #    exists in this tooling. No stand-in is asserted and this scenario writes
  #    nothing.
  #  - The expected clause "New record shown instantly with New badge (24 h)" is
  #    NOT COVERED for the same reason: a New badge requires a health-centre
  #    record received within 24 hours, which only a PMS update can produce. No
  #    badge is asserted, simulated or faked.
  #  - Checklist steps 2, 3 and 4 (received-time part) ARE covered against the
  #    existing ALEX Prescriptions record: the Health Records landing page and
  #    record type, the Health Centre entries (banner source, record row
  #    HP_HR_RECORD_ITEM and its date HP_HR_RECORD_DATE), the app-bar Refresh
  #    control tapped at its own bounds centre with the proven 120 ms hold, and
  #    the banner's received date/time read at RUN TIME in date-and-time form.
  #    The received date/time is never cross-checked against the record's own
  #    date (they legitimately differ, f276).
  #  - The expected "received time" clause is asserted for real: after the
  #    refresh the same received date/time and the same entries must still be
  #    published (nothing new is expected — a changed value fails the case).
  #  - Read-only: this scenario creates, edits and deletes nothing.

  @MOBILE @Mobile_Health_Record @HAPPY_PATH_MOBILE @HP_HR_03_01
  Scenario: HP-HR-03.01 - Refresh the ALEX prescriptions and check the Health Centre received date and time
    Given the patient is on the signed-in MMH Home screen for health records
    When I open the "&HP_HR_TILE&" tile from the MMH Home screen
    Then the Health Records page lists the record type "&HP_HR_TYPE_PRESCRIPTIONS&"
    When I open the record type "&HP_HR_TYPE_PRESCRIPTIONS&" in Health Records
    Then the "&HP_HR_TYPE_PRESCRIPTIONS&" Health Centre entries are listed with the published upload date
    When I refresh the "&HP_HR_TYPE_PRESCRIPTIONS&" list from its app bar control
    Then the refreshed "&HP_HR_TYPE_PRESCRIPTIONS&" list still publishes the health centre entries and the received date and time
