@WEB @NOTICE_BOARD
Feature: Post to Notice Board



  @WEB @POST_TO_NOTICED_BOARD @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given As a user I am on MMH login Page
    And I enter "<Email Address>" and "<Password>" For Beta
    When I click Provider SignIn button
    Then I should see user successfully logs in to the MMH portal
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_HAPPY_PATH @POST_TO_NOTICED_BOARD @PP-COM-01.01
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

  @WEB @PROVIDER_HAPPY_PATH @POST_TO_NOTICED_BOARD @PP-COM-01.02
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

  @WEB @PROVIDER_HAPPY_PATH @POST_TO_NOTICED_BOARD @PP-COM-01.03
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

  @WEB @PROVIDER_HAPPY_PATH @POST_TO_NOTICED_BOARD @PP-COM-01.04
  Scenario: PP-COM-01.04 - Delete post
    Given As a Provider I am on HomePage and navigate to the Post to Notice Board page
    When I create a new post for health centre "&PP_COM_01_HEALTH_CENTRE&" with new content type "&PP_COM_01_NEW_CONTENT_TYPE&" and new content header "&PP_COM_01_NEW_CONTENT_HEADER&" and message "&PP_COM_01_POST_MESSAGE&" and publish it
    And I click the Delete action on the automation-owned post
    And I confirm the post deletion
    Then I should see the post removed from the Notice Board
