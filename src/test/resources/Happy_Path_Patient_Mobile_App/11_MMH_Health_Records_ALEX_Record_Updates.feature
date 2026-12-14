Feature: Mobile_Health_Records_ALEX_Record_Updates_Scenarios

  # Stage 14 — HR-03 family ("ALEX record" cases). User rulings f294 and f296:
  # these cases cover the MOBILE steps only, read-only, under the ALEX patient
  # account (f260), and a control the current app build does not publish is
  # recorded NOT COVERED rather than replaced by a stand-in (f268 strategy).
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
  #  - Checklist step 3 ("Click Refresh") and the post-refresh comparison are
  #    NOT COVERED (f296): the current app build publishes NO Refresh control on
  #    the Prescriptions list. Verified on remoteemulator2 on 2026-12-14 — the
  #    list's accessibility tree has 35 nodes and no node whose text or
  #    content-desc mentions "refresh" (the app bar carries only the back/title
  #    control), and the screenshot shows "Prescriptions" with no refresh icon.
  #    The 2026-12-11 build published an Image "refresh outline" at
  #    [477,168][543,236] (hr0301-probe3 dump), so this is a build change the
  #    user may overrule. No stand-in is used (no pull-to-refresh gesture, no
  #    coordinate tap on an empty app bar).
  #  - The expected clause "New record shown instantly with New badge (24 h)" is
  #    NOT COVERED (f294/f296): a New badge requires a health-centre record
  #    received within 24 hours, which only a PMS update can produce. No badge
  #    is asserted, simulated or faked.
  #  - Checklist step 2, the existing record's details and step 4's received-time
  #    part ARE covered against the existing ALEX Prescriptions record: the Health
  #    Records landing page and record type, the Health Centre entries (banner
  #    source, record row HP_HR_RECORD_ITEM and its date HP_HR_RECORD_DATE), and
  #    the banner's received date/time read at RUN TIME in date-and-time form.
  #    The received date/time is never cross-checked against the record's own
  #    date (they legitimately differ, f276).
  #  - Read-only: this scenario creates, edits and deletes nothing.

  @MOBILE @Mobile_Health_Record @HAPPY_PATH_MOBILE @HP_HR_03_01
  Scenario: HP-HR-03.01 - Review the ALEX prescriptions and the Health Centre received date and time
    Given the patient is on the signed-in MMH Home screen for health records
    When I open the "&HP_HR_TILE&" tile from the MMH Home screen
    Then the Health Records page lists the record type "&HP_HR_TYPE_PRESCRIPTIONS&"
    When I open the record type "&HP_HR_TYPE_PRESCRIPTIONS&" in Health Records
    Then the "&HP_HR_TYPE_PRESCRIPTIONS&" Health Centre entries are listed with the published upload date
    And the "&HP_HR_TYPE_PRESCRIPTIONS&" banner publishes the health centre received date and time

  # HP-HR-03.02 coverage (checklist row: update an Allergies record in ALEX;
  # open My Health Records -> Allergies; click Refresh; check the New badge and
  # the HC info frame date/time; expected: new record shown instantly with New
  # badge (24 h) and received time):
  #
  #  - Step 1 ("Update an Allergies record in ALEX") is NOT COVERED (f290, the
  #    same ruling as HP-HR-03.01): every reachable provider surface is
  #    read-only for PMS records — the signed-in ALEX provider portal's complete
  #    API inventory (774 endpoints captured from the live client) shows every
  #    PMS record type Get-only (prescriptions, allergies, immunisations, lab
  #    results, recalls, visits/notes) — and only the ALEX PMS (Medtech) writes
  #    them; no PMS path exists in this tooling. No stand-in is asserted and
  #    this scenario writes nothing.
  #  - Checklist step 3 ("Click Refresh") IS covered: the list publishes the
  #    app-bar refresh icon as an android.widget.Image whose content-desc is
  #    "refresh outline", but only during the list's own load — measured on
  #    remoteemulator2 on 2026-12-14: present from ~0.5 s to ~3.9 s after the
  #    record-type tap, never back over the next 60 s, a pull gesture does not
  #    re-publish it, and re-opening the list re-creates it (hr0302-probe4/5;
  #    the Prescriptions list behaves the same). The step polls for the control
  #    in that bounded window, clicks it at its own bounds (no fixed position, no
  #    pull-to-refresh) and, if the window has already closed, re-opens the list
  #    once for a fresh window. The published entries and the received
  #    date/time are then compared with the values read before the click: no new
  #    upload occurred, so a refresh must not drop or alter them.
  #  - The expected clause "New record shown instantly with New badge (24 h)" is
  #    NOT COVERED (f294/f296): a New badge requires a health-centre record
  #    received within 24 hours, which only a PMS update can produce. No badge
  #    is asserted, simulated or faked.
  #  - Checklist step 2, the existing ALEX Allergies record and step 4's
  #    received-time part ARE covered: the Health Records landing page and the
  #    Allergies record type, the Health Centre entries (the "Allergies are
  #    uploaded by your health centre" banner, the record row
  #    HP_HR_ALLERGY_RECORD_ITEM and its date HP_HR_ALLERGY_RECORD_DATE), and the
  #    banner's received date/time read at RUN TIME in date-and-time form. The
  #    received date/time is never cross-checked against the record's own date
  #    (they legitimately differ, f276).
  #  - Read-only: this scenario creates, edits and deletes nothing.

  @MOBILE @Mobile_Health_Record @HAPPY_PATH_MOBILE @HP_HR_03_02
  Scenario: HP-HR-03.02 - Refresh the ALEX allergies and check the Health Centre received date and time
    Given the patient is on the signed-in MMH Home screen for health records
    When I open the "&HP_HR_TILE&" tile from the MMH Home screen
    Then the Health Records page lists the record type "&HP_HR_TYPE_ALLERGIES&"
    When I open the record type "&HP_HR_TYPE_ALLERGIES&" in Health Records by its list caption
    When I click Refresh on the "&HP_HR_TYPE_ALLERGIES&" list
    Then the "&HP_HR_TYPE_ALLERGIES&" entries published by the health centre are listed with their upload date
    And the "&HP_HR_TYPE_ALLERGIES&" list still publishes the same health centre received date and time
