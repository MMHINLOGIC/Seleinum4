
Feature: Service Booking End to End


  Background: Provider login
    Given As a user I am on MMH login Page
    And I enter "&ALEX_PROVIDER_EMAIL&" and "&ALEX_PROVIDER_PASSWORD&" For Beta
    When I click SignIn button
    Then I should see user successfully logs in to the MMH portal

  @PP_SVC_02_01
  Scenario: PP-SVC-02.01 - Service booking end to end - Favourite service
    Given As a Provider I am on HomePage and navigate to Configure Services page
    And I add the service category "&SVC02_01_CATEGORY_NAME&" and set it visible to patients
    And I create the service with the details "&SVC02_01_SERVICE_DATA&"
    When I enable the Favourite Service toggle for the service "&SVC02_01_SERVICE_DATA&"
    And I enable the service "&SVC02_01_SERVICE_DATA&"
    Then I should see the Favourite Service enabled for the service "&SVC02_01_SERVICE_DATA&"
    And I should see the service "&SVC02_01_SERVICE_DATA&" enabled on the Configure Services page
    And As a user Launch the "&URL&"
    And I enter "&PATIENT_USER_LOGIN&" and "&PASSWORD FOR DOCTOR&"
    And I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a user I am on Patient HomePage
    And I navigate to the "Book Appointment" page
    And I enter the Service Based appointment details selecting the favourite service on the Services tab "&SVC02_01_BOOK_SERVICE_APPOINTMENT&"
    When I click confirm button
    Then I should see details of created Alex appointment "&SVC02_01_APPOINTMENT_DETAILS&" "&FUTURE_DATE&"
    And I accept the terms & conditions and confirm my Alex Appointment booking
    And I should see booked Flexible Slot appointment displayed under the future tab "&SVC02_01_APPOINTMENT_SUMMARY&"
    And As a Provider I am on HomePage and navigate to My Appointment page
    Then I should see View Appointments details in My appointments grid based on the search "&SVC02_01_MY_APPOINTMENT_SEARCH&"

  @PP_SVC_02_02
  Scenario: PP-SVC-02.02 - Service booking end to end - Categorised service
    Given As a Provider I am on HomePage and navigate to Configure Services page
    And I add the service category "&SVC02_02_CATEGORY_NAME&" and set it visible to patients
    And I create the service with the details "&SVC02_02_SERVICE_DATA&"
    When I enable the service "&SVC02_02_SERVICE_DATA&"
    Then I should see the service "&SVC02_02_SERVICE_DATA&" enabled on the Configure Services page
    And As a user Launch the "&URL&"
    And I enter "&PATIENT_USER_LOGIN&" and "&PASSWORD FOR DOCTOR&"
    And I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a user I am on Patient HomePage
    And I navigate to the "Book Appointment" page
    And I enter the Service Based appointment details selecting the service by category on the Services tab "&SVC02_02_BOOK_SERVICE_APPOINTMENT&"
    When I click confirm button
    Then I should see details of created Alex appointment "&SVC02_02_APPOINTMENT_DETAILS&" "&FUTURE_DATE&"
    And I accept the terms & conditions and confirm my Alex Appointment booking
    And I should see booked Flexible Slot appointment displayed under the future tab "&SVC02_02_APPOINTMENT_SUMMARY&"
    And As a Provider I am on HomePage and navigate to My Appointment page
    Then I should see View Appointments details in My appointments grid based on the search "&SVC02_02_MY_APPOINTMENT_SEARCH&"

  @PP_SVC_02_03
  Scenario: PP-SVC-02.03 - Service booking end to end - Service without category
    Given As a Provider I am on HomePage and navigate to Configure Services page
    And I create the service without a category with the details "&SVC02_03_SERVICE_DATA&"
    Then I should see the service created with the details "&SVC02_03_SERVICE_DATA&" on the Configure Services page
    When I enable the service "&SVC02_03_SERVICE_DATA&"
    Then I should see the service "&SVC02_03_SERVICE_DATA&" enabled on the Configure Services page
    And As a user Launch the "&URL&"
    And I enter "&PATIENT_USER_LOGIN&" and "&PASSWORD FOR DOCTOR&"
    And I click login button
    Then I should see user successfully logs in to the MMH portal
    And As a user I am on Patient HomePage
    And I navigate to the "Book Appointment" page
    And I enter the Service Based appointment details selecting the service without a category on the Services tab "&SVC02_03_BOOK_SERVICE_APPOINTMENT&"
    When I click confirm button
    Then I should see details of created Alex appointment "&SVC02_03_APPOINTMENT_DETAILS&" "&FUTURE_DATE&"
    And I accept the terms & conditions and confirm my Alex Appointment booking
    And I should see booked Flexible Slot appointment displayed under the future tab "&SVC02_03_APPOINTMENT_SUMMARY&"
    And As a Provider I am on HomePage and navigate to My Appointment page
    Then I should see View Appointments details in My appointments grid based on the search "&SVC02_03_MY_APPOINTMENT_SEARCH&"
