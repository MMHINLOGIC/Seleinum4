Feature: Mobile_Alex_Health_Records_Scenarios
  # Stage 14 (Health Records) runs under the ALEX patient account only (user
  # decision f260): the first step points the shared first step at the ALEX
  # workbook keys, and the case reads no value from the default account.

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

  @MOBILE @ALEX_Mobile_Health_Record @HAPPY_PATH_MOBILE @HP_HR_01_01
  Scenario: HP-HR-01.01 - Review the ALEX prescriptions and their Health Centre entries
    Given the patient is on the signed-in MMH Home screen for health records
    When I open the "&HP_HR_TILE&" tile from the MMH Home screen
    Then the Health Records page lists the record type "&HP_HR_TYPE_PRESCRIPTIONS&"
    When I open the record type "&HP_HR_TYPE_PRESCRIPTIONS&" in Health Records
    Then the "&HP_HR_TYPE_PRESCRIPTIONS&" Health Centre entries are listed with the published upload date
    When I view the record "&HP_HR_RECORD_ITEM&"
    Then the record's More Information section shows the published record details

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

  @MOBILE @ALEX_Mobile_Health_Record @HAPPY_PATH_MOBILE @HP_HR_01_02
  Scenario: HP-HR-01.02 - Review the ALEX allergies and their Health Centre entries
    Given the patient is on the signed-in MMH Home screen for health records
    When I open the "&HP_HR_TILE&" tile from the MMH Home screen
    Then the Health Records page lists the record type "&HP_HR_TYPE_ALLERGIES&"
    When I open the record type "&HP_HR_TYPE_ALLERGIES&" in Health Records
    Then the "&HP_HR_TYPE_ALLERGIES&" entries published by the health centre are listed with their upload date
    When I expand the allergy record "&HP_HR_ALLERGY_RECORD_ITEM&"
    Then the expanded allergy record shows its published details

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

  @MOBILE @ALEX_Mobile_Health_Record @HAPPY_PATH_MOBILE @HP_HR_01_03
  Scenario: HP-HR-01.03 - Review the ALEX immunisations and their Health Centre entries
    Given the patient is on the signed-in MMH Home screen for health records
    When I open the "&HP_HR_TILE&" tile from the MMH Home screen
    Then the Health Records page lists the record type "&HP_HR_TYPE_IMMUNISATIONS&"
    When I open the record type "&HP_HR_TYPE_IMMUNISATIONS&" in Health Records
    Then the "&HP_HR_TYPE_IMMUNISATIONS&" entries are listed with their upload date for immunisations
    When I expand the immunisation record "&HP_HR_IMMUNISATION_RECORD_ITEM&"
    Then the expanded immunisation record shows its published details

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

  @MOBILE @ALEX_Mobile_Health_Record @HAPPY_PATH_MOBILE @HP_HR_01_04
  Scenario: HP-HR-01.04 - Review the ALEX conditions and their Health Centre entries
    Given the patient is on the signed-in MMH Home screen for health records
    When I open the "&HP_HR_TILE&" tile from the MMH Home screen
    Then the Health Records page lists the record type "&HP_HR_TYPE_CONDITIONS&"
    When I open the record type "&HP_HR_TYPE_CONDITIONS&" in Health Records by its list caption
    Then the "&HP_HR_TYPE_CONDITIONS&" entries are listed with their upload date for conditions
    When I expand the conditions record "&HP_HR_CONDITIONS_RECORD_ITEM&"
    Then the expanded conditions record shows its published details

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

  @MOBILE @ALEX_Mobile_Health_Record @HAPPY_PATH_MOBILE @HP_HR_01_05
  Scenario: HP-HR-01.05 - Review the ALEX clinician notes and their Health Centre entries
    Given the patient is on the signed-in MMH Home screen for health records
    When I open the "&HP_HR_TILE&" tile from the MMH Home screen
    Then the Health Records page lists the record type "&HP_HR_TYPE_CLINICIAN_NOTES&"
    When I open the record type "&HP_HR_TYPE_CLINICIAN_NOTES&" in Health Records by its list caption
    Then the "&HP_HR_TYPE_CLINICIAN_NOTES&" entries are listed with their upload date for clinician notes
    When I expand the clinician notes record "&HP_HR_CLINICIAN_NOTES_RECORD_ITEM&"
    Then the expanded clinician notes record shows its published details

  # Stage 14 — HR-03 family ("ALEX record" cases). User rulings f294 and f301:
  # these cases cover the MOBILE steps only, read-only, under the ALEX patient
  # account (f260); the PMS-side update is not reachable (f290) and the Refresh
  # control is published only inside the list's own load window (f301), so it is
  # clicked there rather than replaced by a stand-in (f268 strategy).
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
  #  - Checklist step 3 ("Click Refresh") IS covered (f301, retracting f296): the
  #    Prescriptions list DOES publish the app-bar Refresh control — an
  #    android.widget.Image whose content-desc is "refresh outline" — but only
  #    inside the list's own load window: measured on remoteemulator2 on
  #    2026-12-14 it is present from ~0.5 s to ~3.9 s after the list opens, is not
  #    re-published over the next 60 s (and a pull gesture does not bring it
  #    back), and re-opening the list re-creates it (hr0302-probe5). The step
  #    polls for the control in that bounded window, clicks it at its own bounds
  #    and, if the window has already closed, re-opens the list once for a fresh
  #    window (the same generic HealthRecordsScreen.tapListRefresh the Allergies
  #    case uses). The received date/time published before and after the click is
  #    compared: no new upload occurs, so a refresh must not drop or alter it.
  #  - The expected clause "New record shown instantly with New badge (24 h)" is
  #    NOT COVERED (f294): a New badge requires a health-centre record received
  #    within 24 hours, which only a PMS update can produce. No badge is
  #    asserted, simulated or faked.
  #  - Checklist step 2, the existing record's details and step 4's received-time
  #    part ARE covered against the existing ALEX Prescriptions record: the Health
  #    Records landing page and record type, the Health Centre entries (banner
  #    source, record row HP_HR_RECORD_ITEM and its date HP_HR_RECORD_DATE), and
  #    the banner's received date/time read at RUN TIME in date-and-time form.
  #    The received date/time is never cross-checked against the record's own
  #    date (they legitimately differ, f276).
  #  - Read-only: this scenario creates, edits and deletes nothing.

  @MOBILE @ALEX_Mobile_Health_Record @HAPPY_PATH_MOBILE @HP_HR_03_01 @temp1
  Scenario: HP-HR-03.01 - Review the ALEX prescriptions and the Health Centre received date and time
    Given the patient is on the signed-in MMH Home screen for health records
    When I open the "&HP_HR_TILE&" tile from the MMH Home screen
    Then the Health Records page lists the record type "&HP_HR_TYPE_PRESCRIPTIONS&"
    When I open the record type "&HP_HR_TYPE_PRESCRIPTIONS&" in Health Records
    Then the "&HP_HR_TYPE_PRESCRIPTIONS&" Health Centre entries are listed with the published upload date
    And the "&HP_HR_TYPE_PRESCRIPTIONS&" banner publishes the health centre received date and time
    When I click Refresh on the "&HP_HR_TYPE_PRESCRIPTIONS&" prescriptions list
    Then the "&HP_HR_TYPE_PRESCRIPTIONS&" prescriptions list still publishes the same health centre received date and time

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
  #    NOT COVERED (f294/f290): a New badge requires a health-centre record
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

  @MOBILE @ALEX_Mobile_Health_Record @HAPPY_PATH_MOBILE @HP_HR_03_02 @temp1
  Scenario: HP-HR-03.02 - Refresh the ALEX allergies and check the Health Centre received date and time
    Given the patient is on the signed-in MMH Home screen for health records
    When I open the "&HP_HR_TILE&" tile from the MMH Home screen
    Then the Health Records page lists the record type "&HP_HR_TYPE_ALLERGIES&"
    When I open the record type "&HP_HR_TYPE_ALLERGIES&" in Health Records by its list caption
    When I click Refresh on the "&HP_HR_TYPE_ALLERGIES&" list
    Then the "&HP_HR_TYPE_ALLERGIES&" entries published by the health centre are listed with their upload date
    And the "&HP_HR_TYPE_ALLERGIES&" list still publishes the same health centre received date and time

  # HP-HR-03.03 coverage (checklist row: update an Immunisation record in ALEX;
  # open My Health Records -> Immunisations; click Refresh; check the New badge
  # and the HC info frame date/time; expected: new record shown instantly with
  # New badge (24 h) and received time):
  #
  #  - Step 1 ("Update an Immunisation record in ALEX") is NOT COVERED (f290,
  #    the same ruling as HP-HR-03.01/03.02): every reachable provider surface is
  #    read-only for PMS records — the signed-in ALEX provider portal's complete
  #    API inventory (774 endpoints captured from the live client) shows every
  #    PMS record type Get-only (prescriptions, allergies, immunisations, lab
  #    results, recalls, visits/notes) — and only the ALEX PMS (Medtech) writes
  #    them; no PMS path exists in this tooling. No stand-in is asserted and this
  #    scenario writes nothing.
  #  - Checklist step 3 ("Click Refresh") IS covered: the Immunisations list
  #    publishes the same app-bar refresh icon as the Prescriptions and Allergies
  #    lists (an android.widget.Image whose content-desc is "refresh outline"),
  #    and like them only during the list's own load — measured on remoteemulator2
  #    on 2026-12-14 in hr0303-probe4: present at 0.30 / 0.75 / 1.16 s after the
  #    app bar appears and gone from 1.65 s (bounds [514,168][585,238]; the
  #    Prescriptions control in the same probe was still present at 2.29 s and
  #    gone by 3.16 s), never back afterwards, and re-created by re-opening the
  #    list. The step polls for the control in that bounded window, clicks it at
  #    its own bounds (no fixed position, no pull-to-refresh) and, if the window
  #    has already closed, re-opens the list once for a fresh window. The
  #    published entries and the received date/time are then compared with the
  #    values read before the click: no new upload occurred, so a refresh must
  #    not drop or alter them.
  #  - The expected clause "New record shown instantly with New badge (24 h)" is
  #    NOT COVERED (f294/f290): a New badge requires a health-centre record
  #    received within 24 hours, which only a PMS update can produce. No badge
  #    is asserted, simulated or faked.
  #  - Checklist step 2, the existing ALEX Immunisations record and step 4's
  #    received-time part ARE covered: the Health Records landing page and the
  #    Immunisations record type, the Health Centre entries (the "Immunisations
  #    are uploaded by your health centre" banner, the record row
  #    HP_HR_IMMUNISATION_RECORD_ITEM and its date
  #    HP_HR_IMMUNISATION_RECORD_DATE), and the banner's received date/time read
  #    at RUN TIME in date-and-time form. The received date/time is never
  #    cross-checked against the record's own date (they legitimately differ,
  #    f276).
  #  - Read-only: this scenario creates, edits and deletes nothing.

  @MOBILE @ALEX_Mobile_Health_Record @HAPPY_PATH_MOBILE @HP_HR_03_03
  Scenario: HP-HR-03.03 - Refresh the ALEX immunisations and check the Health Centre received date and time
    Given the patient is on the signed-in MMH Home screen for health records
    When I open the "&HP_HR_TILE&" tile from the MMH Home screen
    Then the Health Records page lists the record type "&HP_HR_TYPE_IMMUNISATIONS&"
    When I open the record type "&HP_HR_TYPE_IMMUNISATIONS&" in Health Records by its list caption
    When I click Refresh on the "&HP_HR_TYPE_IMMUNISATIONS&" immunisations list
    Then the "&HP_HR_TYPE_IMMUNISATIONS&" entries are listed with their upload date for immunisations
    And the "&HP_HR_TYPE_IMMUNISATIONS&" immunisations list still publishes the same health centre received date and time

  # HP-HR-03.04 coverage (checklist row: update a Conditions record in ALEX; open
  # My Health Records -> Conditions; click Refresh; check the New badge and the
  # HC info frame date/time; expected: new record shown instantly with New badge
  # (24 h) and received time). Ruled into scope when Classification was renamed
  # Conditions (user decision f313, superseding f275/f306):
  #
  #  - Step 1 ("Update a Conditions record in ALEX") is NOT COVERED (f290, the
  #    same ruling as the rest of the series): every reachable provider surface
  #    is read-only for PMS records - the signed-in ALEX provider portal's
  #    complete API inventory (774 endpoints) shows every PMS record type
  #    Get-only - and only the ALEX PMS (Medtech) writes them; no PMS path exists
  #    in this tooling. No stand-in is asserted and this scenario writes nothing.
  #  - Checklist step 3 ("Click Refresh") IS covered: the Conditions list
  #    publishes the app-bar refresh icon as an android.widget.Image whose
  #    content-desc is "refresh outline", and like the other lists only during
  #    the list's own load - measured on remoteemulator2 on 2026-12-14 in
  #    hr0304-probe1: absent at the first open's late samples (4.9 s onwards),
  #    then present at 1.2 s and 2.2 s after the re-open's row tap (bounds
  #    [427,168][498,238]) and gone by 4.3 s. The step polls for the control in
  #    that bounded window, clicks it at its own bounds (no fixed position, no
  #    pull-to-refresh) and, if the window has already closed, re-opens the list
  #    once for a fresh window (the merged reopenListAndTapRefresh the Clinician
  #    Notes case uses). The received date/time published before and after the
  #    click is compared: no new upload occurred, so a refresh must not drop or
  #    alter it.
  #  - The expected clause "New record shown instantly with New badge (24 h)" is
  #    NOT COVERED (f294/f290): a New badge requires a health-centre record
  #    received within 24 hours, which only a PMS update can produce. No badge is
  #    asserted, simulated or faked (the list published none in hr0304-probe1).
  #  - Checklist step 2, the existing ALEX Conditions records and step 4's
  #    received-time part ARE covered: the Health Records landing page and the
  #    Conditions record type (count 2, not asserted - counts render
  #    asynchronously), the Health Centre entries (the banner "Conditions are
  #    uploaded by your health centre ... The most recent upload was on <date> at
  #    <time> Please contact ...", the record row HP_HR_CONDITIONS_RECORD_ITEM
  #    and its date), and the banner's received date/time read at RUN TIME in
  #    date-and-time form. The received date/time is never cross-checked against
  #    the record's own date (they legitimately differ, f276).
  #  - Read-only: this scenario creates, edits and deletes nothing.

  @MOBILE @ALEX_Mobile_Health_Record @HAPPY_PATH_MOBILE @HP_HR_03_04
  Scenario: HP-HR-03.04 - Refresh the ALEX conditions and check the Health Centre received date and time
    Given the patient is on the signed-in MMH Home screen for health records
    When I open the "&HP_HR_TILE&" tile from the MMH Home screen
    Then the Health Records page lists the record type "&HP_HR_TYPE_CONDITIONS&"
    When I open the record type "&HP_HR_TYPE_CONDITIONS&" in Health Records by its list caption
    When I click Refresh on the "&HP_HR_TYPE_CONDITIONS&" conditions list
    Then the "&HP_HR_TYPE_CONDITIONS&" entries are listed with their upload date for conditions
    And the "&HP_HR_TYPE_CONDITIONS&" conditions list still publishes the same health centre received date and time

  # HP-HR-03.05 coverage (checklist row: update a Lab Result record in ALEX; open
  # My Health Records -> Lab Results; click Refresh; check the New badge and the
  # HC info frame date/time; expected: new record shown instantly with New badge
  # (24 h) and received time):
  #
  #  - Step 1 ("Update a Lab Result record in ALEX") is NOT COVERED (f290, the
  #    same ruling as HP-HR-03.01/03.02/03.03): every reachable provider surface
  #    is read-only for PMS records — the signed-in ALEX provider portal's
  #    complete API inventory (774 endpoints captured from the live client) shows
  #    every PMS record type Get-only (prescriptions, allergies, immunisations,
  #    lab results, recalls, visits/notes) — and only the ALEX PMS (Medtech)
  #    writes them; no PMS path exists in this tooling. No stand-in is asserted
  #    and this scenario writes nothing.
  #  - Checklist step 3 ("Click Refresh") IS covered: the Lab Results list
  #    publishes the app-bar refresh icon as an android.widget.Image whose
  #    content-desc is "refresh outline", but only during the list's own load —
  #    measured on remoteemulator2 on 2026-12-14 in hr0305-probe2: present at
  #    2.31 / 2.89 / 3.41 / 4.07 s after the row tap (bounds [435,170][501,236]),
  #    gone from 5.26 s, and re-created by re-opening the list (present again
  #    1.97-3.72 s in the same probe). The step polls for the control in that
  #    bounded window, clicks it at its own bounds (no fixed position, no
  #    pull-to-refresh) and, if the window has already closed, re-opens the list
  #    once for a fresh window. The published received date/time is then compared
  #    with the value read before the click: no new upload occurred, so a refresh
  #    must not drop or alter it.
  #  - The expected clause "New record shown instantly with New badge (24 h)" is
  #    NOT COVERED (f294/f290): a New badge requires a health-centre record
  #    received within 24 hours, which only a PMS update can produce. No badge is
  #    asserted, simulated or faked (the list published none in hr0305-probe2).
  #  - Checklist step 2, the existing ALEX Lab Results record and step 4's
  #    received-time part ARE covered: the Health Records landing page and the Lab
  #    Results record type, the Health Centre entries banner (its own wording
  #    "Lab results are uploaded by your health centre ... Your records are up to
  #    date as of <date> at <time>, please contact ...") with its upload date, and
  #    the record row's published View control. NOT COVERED (recorded, not
  #    stand-in): the row's own title/date texts — the screenshot shows
  #    "Test GK Lab" / "20 Nov 2026" but neither the native tree, nor the app
  #    WebView context (not attachable, HTTP 500), nor the deep-tree settings
  #    publish them (hr0305-probe3), so no pixel or OCR stand-in is asserted. The
  #    banner's received date/time is read at RUN TIME in date-and-time form and
  #    never cross-checked against the record's own date (they legitimately
  #    differ, f276).
  #  - Read-only: this scenario creates, edits and deletes nothing.

  @MOBILE @ALEX_Mobile_Health_Record @HAPPY_PATH_MOBILE @HP_HR_03_05
  Scenario: HP-HR-03.05 - Refresh the ALEX lab results and check the Health Centre received date and time
    Given the patient is on the signed-in MMH Home screen for health records
    When I open the "&HP_HR_TILE&" tile from the MMH Home screen
    Then the Health Records page lists the record type "&HP_HR_TYPE_LAB_RESULTS&"
    When I open the record type "&HP_HR_TYPE_LAB_RESULTS&" in Health Records by its list caption
    When I click Refresh on the "&HP_HR_TYPE_LAB_RESULTS&" lab results list
    Then the "&HP_HR_TYPE_LAB_RESULTS&" entries are listed with their upload date for lab results
    And the "&HP_HR_TYPE_LAB_RESULTS&" lab results list still publishes the same health centre received date and time

  # HP-HR-03.06 coverage (checklist row: update a Recalls record in ALEX; open My
  # Health Records -> Recalls; click Refresh; check the New badge and the HC info
  # frame date/time; expected: new record shown instantly with New badge (24 h)
  # and received time):
  #
  #  - Step 1 ("Update a Recalls record in ALEX") is NOT COVERED (f290): every
  #    reachable provider surface is read-only for PMS records (the ALEX provider
  #    portal's 774-endpoint inventory shows every PMS record type Get-only) and
  #    only the ALEX PMS (Medtech) writes them. No stand-in; nothing is written.
  #  - Checklist step 3 ("Click Refresh") is NOT COVERED: the Recalls list
  #    publishes NO app-bar Refresh control and NO Health Centre information
  #    frame at all. Measured on remoteemulator2 on 2026-12-14 in hr0305-probe2:
  #    after the row tap the list opened in 1.2 s and the "refresh outline" icon
  #    was absent at every poll from 1.35 s to 7.18 s, while the tree and the
  #    screenshot agree (the page shows only four recall cards with View
  #    controls). No pull-to-refresh, no fixed-position tap and no other
  #    stand-in is used.
  #  - Step 4's Health Centre received date/time is NOT COVERED: the Recalls list
  #    publishes no Health Centre banner in any source (hr0305-probe2 tree +
  #    screenshot), so there is no received date/time to read.
  #  - The expected clause "New record shown instantly with New badge (24 h)" is
  #    NOT COVERED (f294/f290): a New badge requires a health-centre record
  #    received within 24 hours, which only a PMS update can produce. No badge is
  #    asserted, simulated or faked.
  #  - Checklist step 2 and the existing records ARE covered: the Health Records
  #    landing page and the Recalls record type, and the record the health centre
  #    published (its own title HP_HR_RECALL_RECORD_ITEM, its date
  #    HP_HR_RECALL_RECORD_DATE and the View control inside that row's bounds).
  #  - Read-only: this scenario creates, edits and deletes nothing.

  @MOBILE @ALEX_Mobile_Health_Record @HAPPY_PATH_MOBILE @HP_HR_03_06
  Scenario: HP-HR-03.06 - Open the ALEX recalls and check the published recall records
    Given the patient is on the signed-in MMH Home screen for health records
    When I open the "&HP_HR_TILE&" tile from the MMH Home screen
    Then the Health Records page lists the record type "&HP_HR_TYPE_RECALLS&"
    When I open the record type "&HP_HR_TYPE_RECALLS&" in Health Records by its list caption
    Then the "&HP_HR_TYPE_RECALLS&" recalls are listed with their published dates

  # HP-HR-03.07 coverage (checklist row: update a Clinician Notes record in ALEX;
  # open My Health Records -> Clinician Notes; click Refresh; check the New badge
  # and the HC info frame date/time; expected: new record shown instantly with
  # New badge (24 h) and received time):
  #
  #  - Step 1 ("Update a Clinician Notes record in ALEX") is NOT COVERED (f290,
  #    the same ruling as the rest of the series): every reachable provider
  #    surface is read-only for PMS records — the signed-in ALEX provider portal's
  #    complete API inventory (774 endpoints) shows every PMS record type
  #    Get-only — and only the ALEX PMS (Medtech) writes them; no PMS path exists
  #    in this tooling. No stand-in is asserted and this scenario writes nothing.
  #  - Checklist step 3 ("Click Refresh") IS covered: the Clinician Notes list
  #    publishes the app-bar "refresh outline" icon only during its own load —
  #    measured on remoteemulator2 on 2026-12-14 in hr0305-probe2: present at
  #    1.32 / 1.70 / 2.02 / 2.31 / 2.68 / 3.01 s after the row tap (bounds
  #    [519,165][595,241]), gone from 3.34 s. The step polls for the control in
  #    that bounded window, clicks it at its own bounds (no fixed position, no
  #    pull-to-refresh) and, if the window has already closed, re-opens the list
  #    once for a fresh window. The published received date/time is then compared
  #    with the value read before the click: no new upload occurred, so a refresh
  #    must not drop or alter it.
  #  - The expected clause "New record shown instantly with New badge (24 h)" is
  #    NOT COVERED (f294/f290): a New badge requires a health-centre record
  #    received within 24 hours, which only a PMS update can produce. No badge is
  #    asserted, simulated or faked (the list published none in hr0305-probe2).
  #  - Checklist step 2, the existing ALEX Clinician Notes record and step 4's
  #    received-time part ARE covered: the Health Records landing page and the
  #    Clinician Notes record type, the merged Clinician Notes Health Centre
  #    entries step (banner source, upload date, record row
  #    HP_HR_CLINICIAN_NOTES_RECORD_ITEM and its date), and the banner's received
  #    date/time read at RUN TIME in date-and-time form. The Clinician Notes
  #    banner continues after the time with ", please contact ..." (lower case),
  #    so its own received anchor key is used; the received date/time is never
  #    cross-checked against the record's own date (f276).
  #  - Read-only: this scenario creates, edits and deletes nothing.

  @MOBILE @ALEX_Mobile_Health_Record @HAPPY_PATH_MOBILE @HP_HR_03_07
  Scenario: HP-HR-03.07 - Refresh the ALEX clinician notes and check the Health Centre received date and time
    Given the patient is on the signed-in MMH Home screen for health records
    When I open the "&HP_HR_TILE&" tile from the MMH Home screen
    Then the Health Records page lists the record type "&HP_HR_TYPE_CLINICIAN_NOTES&"
    When I open the record type "&HP_HR_TYPE_CLINICIAN_NOTES&" in Health Records by its list caption
    When I click Refresh on the "&HP_HR_TYPE_CLINICIAN_NOTES&" clinician notes list
    Then the "&HP_HR_TYPE_CLINICIAN_NOTES&" entries are listed with their upload date for clinician notes
    And the "&HP_HR_TYPE_CLINICIAN_NOTES&" clinician notes list still publishes the same health centre received date and time
