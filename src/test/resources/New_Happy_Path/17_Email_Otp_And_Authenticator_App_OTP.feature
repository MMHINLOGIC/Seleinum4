Feature: OTP

@WEB @Mobile @APPOINTMENTS @HAPPY_PATH @HAPPY_PATH_MOBILE_RESPONSE @CodeCheck
Scenario Template: User Successfully logs in to the MMH Portal.

Given As a user I am on MMH login Page
And I enter "<Email Address>" and "<Password>" For Beta
And Microsoft Authenticator is configured
When I click SignIn button
Then I should see user successfully logs in to the MMH portal
Examples:
| Email Address | Password   | ui         |
| &EMAIL&       | &PASSWORD& | &UI_EMAIL& |