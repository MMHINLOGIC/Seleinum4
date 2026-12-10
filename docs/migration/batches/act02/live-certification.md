# Live locator certification — provider login footer (PP-ACT-02.01–.06)

Date: 2026-12-03. Session: OpenCode commander (Wave B window), Playwright MCP
browser against the UAT portal read-only. No credentials were used or exposed.

## Scope

The unauthenticated provider login page (`<URL key>/authentication/login`) is
the only surface certified; the logged-in portal requires two-step
verification and remains uncertified.

## Evidence

1. **Unique-match locator check** (browser DOM eval on the live login page):
   - `footer.mainContent-footer` — 1 match.
   - Footer link by exact label — 1 match each:
     `Terms of Use`, `Business Terms & Conditions`, `Privacy Policy`,
     `Systems & Security`, `Technical Support`.
   - `footer.mainContent-footer p` (copyright) — 1 match, text
     `Copyright © 2008 - 2026 Manage My Health Ltd. All rights reserved`,
     equal to the workbook `LOGIN_PAGE_COPYRIGHT_TEXT` UAT value.
2. **Successful action**: clicking the `Terms of Use` footer link opens a new
   tab whose final URL is `https://managemyhealth.co.nz/terms-of-use/` —
   byte-equal to the workbook `LOGIN_PAGE_TERMS_URL` UAT value. The link's
   in-DOM href uses `www.managemyhealth.co.nz`; the destination redirects to
   the canonical non-www host, which is what the
   `the provider login footer destination matches ... and displays ...`
   binding asserts after the redirect. This matches the comment in
   `ProviderWebSteps.verifyDestination`.
3. **Workbook URL keys vs live in-DOM hrefs**: the four policy links'
   workbook values are the canonical (post-redirect) URLs; the live DOM
   hrefs carry `www.` and redirect to them. `LOGIN_PAGE_SUPPORT_URL`
   (portal-relative `patient-support`) and `LOGIN_PAGE_COPYRIGHT_TEXT`
   match the live values exactly.

## Conclusion

`LoginPage` locators and the footer-link action contract are LIVE-CERTIFIED
for the login page. PP-ACT-02.01–.06 remain `authored, binding-checked,
locator-certified (login page)`; a passing live Java execution is still
required before marking them execution-passed.

## Not certified

Every logged-in portal surface (all Wave A/B modules) — blocked by the
two-step-verification login boundary; convention-based locators there remain
execution-pending.
