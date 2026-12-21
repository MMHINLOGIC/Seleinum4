Feature: Provider session timeout - keep me logged in
  Checklist stage '23. Sign Out & Session' (PP-OUT-01.03). The provider stays idle until the
  "Your session is about to expire!" pop-up shows, clicks Yes, and the session continues.
  The idle wait only polls the page (no input); the maximum wait below must exceed the portal idle time.

  @WEB @PROVIDER_SESSION @PROVIDER_HAPPY_PATH
  Scenario Template: User Successfully logs in to the MMH Provider Portal.

    Given the provider is on the MMH login page with a cleared browser session
    When the provider enters "<Email Address>" and "<Password>" on the provider login page
    Then the provider signs in without a verification code and chooses "ASK FOR A CODE EVERY TIME" if asked to trust the device
    Examples:
      | Email Address      | Password   |
      | &EMAIL FOR DOCTOR& | &PASSWORD& |

  @WEB @PROVIDER_SESSION @PROVIDER_HAPPY_PATH @PP-OUT-01.03
  Scenario: PP-OUT-01.03 - Session timeout - click Yes keeps the provider logged in
    When the provider stays idle on the Dashboard until the session expiry pop-up is shown within "1500" seconds
    And the provider clicks Yes on the session expiry pop-up
    Then the provider session continues without logging out
