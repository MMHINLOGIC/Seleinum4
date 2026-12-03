@WEB @NOTICE_BOARD
Feature: Post to Notice Board
  Source: PP-COM-01.01 / PP-COM-01.02 / PP-COM-01.03 / PP-COM-01.04 (Parent
  PP-COM-01, Stage "15. Communications", Module "Post to Notice Board",
  Scenario "Publish practice notices", sheet "Happy Path Checklist" of
  config/excel/MMH_Provider_Portal_Happy_Path_Checklist_V9_3_2_FINAL.xlsx,
  rows 357-360). Preconditions: provider with communication permission.
  Steps 01.01: Communication -> Post to Notice Board -> health centre; New
  Post -> content type, header, start and end dates, formatted text ->
  Preview -> Publish. Expected 01.01: post shown to patient with format
  (asserted on the patient Notice Board: post card title and message body).
  Steps 01.02: New Post -> add content type, add header -> dates, text ->
  Publish. Expected 01.02: post saved and visible (asserted on the provider
  Notice Board and, per the row's Patient Portal integration and HP-HC-02
  patient link, on the patient Notice Board).
  Steps 01.03: select post -> edit type, header, dates, message -> Save.
  Expected 01.03: changes shown (provider Notice Board and patient Notice
  Board).
  Steps 01.04: delete icon on post. Expected 01.04: post removed (provider
  Notice Board; the row's expected result names no patient-side check).
  LIVE BOUNDARY: notice board posts are live content mutations. Every
  scenario only ever edits or deletes the automation-owned post it creates
  in the same scenario, identified by a unique header suffix generated once
  per scenario; the page refuses to act when the target post is missing or
  ambiguous and never touches a pre-existing post. The new content types
  and content headers added by PP-COM-01.02/.03/.04 persist in the
  environment after the run; no cleanup is asserted because no source row
  specifies one.
  LOCATOR BOUNDARY: no live DOM session was available during authoring. The
  Post to Notice Board form locators mirror the verified Angular Material
  conventions of the existing pages (documented in the com01 batch report);
  they remain execution-pending until certified against the live DOM.

  Background:
    Given As a user I am on MMH login Page
    And I enter "&EMAIL FOR DOCTOR&" and "&PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

  @PP_COM_01_01
  Scenario: PP-COM-01.01 - New post with existing content type and header
    Given As a Provider I am on HomePage and navigate to the Post to Notice Board page
    When I create a new post for health centre "&PP_COM_01_HEALTH_CENTRE&" with existing content type "&PP_COM_01_EXISTING_CONTENT_TYPE&" and content header "&PP_COM_01_EXISTING_CONTENT_HEADER&" and message "&PP_COM_01_POST_MESSAGE&"
    And I preview the post and publish it
    Then I should see the post created successfully on the Notice Board
    And As a user Launch the "&URL&"
    And I enter "&PATIENT_USER_LOGIN&" and "&PASSWORD FOR DOCTOR&"
    And I click login button
    Then I should see user successfully logs in to the MMH portal
    And I open the patient Notice Board under My Health Centre
    Then I should see the notice board post with the published content displayed to the patient

  @PP_COM_01_02
  Scenario: PP-COM-01.02 - New post with new content type and header
    Given As a Provider I am on HomePage and navigate to the Post to Notice Board page
    When I create a new post for health centre "&PP_COM_01_HEALTH_CENTRE&" with new content type "&PP_COM_01_NEW_CONTENT_TYPE&" and new content header "&PP_COM_01_NEW_CONTENT_HEADER&" and message "&PP_COM_01_POST_MESSAGE&" and publish it
    Then I should see the post created successfully on the Notice Board
    And As a user Launch the "&URL&"
    And I enter "&PATIENT_USER_LOGIN&" and "&PASSWORD FOR DOCTOR&"
    And I click login button
    Then I should see user successfully logs in to the MMH portal
    And I open the patient Notice Board under My Health Centre
    Then I should see the notice board post with the published content displayed to the patient

  @PP_COM_01_03
  Scenario: PP-COM-01.03 - Edit post
    Given As a Provider I am on HomePage and navigate to the Post to Notice Board page
    When I create a new post for health centre "&PP_COM_01_HEALTH_CENTRE&" with new content type "&PP_COM_01_NEW_CONTENT_TYPE&" and new content header "&PP_COM_01_NEW_CONTENT_HEADER&" and message "&PP_COM_01_POST_MESSAGE&" and publish it
    And I edit the automation-owned post with content type "&PP_COM_01_EDITED_CONTENT_TYPE&" and content header "&PP_COM_01_EDITED_CONTENT_HEADER&" and message "&PP_COM_01_EDITED_POST_MESSAGE&"
    And I save the edited post
    Then I should see the edited post changes on the Notice Board
    And As a user Launch the "&URL&"
    And I enter "&PATIENT_USER_LOGIN&" and "&PASSWORD FOR DOCTOR&"
    And I click login button
    Then I should see user successfully logs in to the MMH portal
    And I open the patient Notice Board under My Health Centre
    Then I should see the edited notice board post changes displayed to the patient

  @PP_COM_01_04
  Scenario: PP-COM-01.04 - Delete post
    Given As a Provider I am on HomePage and navigate to the Post to Notice Board page
    When I create a new post for health centre "&PP_COM_01_HEALTH_CENTRE&" with new content type "&PP_COM_01_NEW_CONTENT_TYPE&" and new content header "&PP_COM_01_NEW_CONTENT_HEADER&" and message "&PP_COM_01_POST_MESSAGE&" and publish it
    And I click the Delete action on the automation-owned post
    And I confirm the post deletion
    Then I should see the post removed from the Notice Board
