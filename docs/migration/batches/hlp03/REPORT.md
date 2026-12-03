# hlp03 — Content & Footer (logged-in provider portal) — migration record

Batch: `hlp03` · Cases: PP-HLP-03.01 (row 468, Support), .02 (469, FAQ),
.03 (470, Terms of Use), .04 (471, Privacy Policy), .06 (472, Security),
.07 (473, Copyright) · PP-HLP-03.05 is NOT in this batch · Authored: 2026-12-03.

## Source

| Field | Value |
| --- | --- |
| Manual source | `config/excel/MMH_Provider_Portal_Happy_Path_Checklist_V9_3_2_FINAL.xlsx`, sheet `Happy Path Checklist`, rows 468-473 (embedded verbatim in `docs/migration/batches/hlp03/assignment.json`; no steps or expected results invented) |
| Module / stage | Content & Footer / 21. Help, Content & Support |
| Scenario / variants | "Footer and content pages"; variants "Footer: Support", "Footer: FAQ", "Footer: Terms of Use", "Footer: Privacy Policy", "Footer: Security", "Footer: Copyright"; each step "1. Open <variant>"; expected "Correct content shown; forms submit"; integration "External pages"; priority P3; baseline "Verified – Team" |
| Preconditions | "Provider signed in" — the AUTHENTICATED portal footer, distinct from the login-page footer (PP-ACT-02, live-certified, untouched by this batch) |
| Expected-result interpretation | Per assignment + live boundary: the destination page's expected content heading/text is asserted for every variant; for the Support destination the contact form is asserted present and reachable — **no form is ever submitted** (submission would send a live message outside the authorized scope) |

## Baseline

| Field | Value |
| --- | --- |
| Local checkout | `C:\Users\msaran\dev\testing_suite\Seleinum4`, branch `AICode`, HEAD `d9444417fd1a9a866f69a93dbd571b708293a91a` at authoring start |
| Dirty state at start | `ProviderPageContainer.java` and `ProviderMessagesPage.java` modified by OTHER parallel batch sessions; many untracked reports/batch docs. This batch did not touch any shared file. `ProviderWebSteps.java` was observed changing DURING the authoring window (login-footer block moved ~3075→~3111): integrations.md therefore anchors proposals by code context, not line numbers. |
| No live session | No authenticated browser session was available (logged-in portal requires two-step verification — see `docs/migration/batches/act02/live-certification.md`, "Not certified"); all new locators are convention-based (see Locator evidence). |

## Reuse findings (search performed before authoring)

1. `ProviderHomePage.java` (41 KB, full-content search for footer/Support/FAQ/copyright/Help): **zero** existing members — nothing to reuse; no additions proposed for it either (the new page owns the logged-in footer).
2. Whole-suite search for logged-in footer bindings: none exist (only the PP-ACT-02 login-page footer bindings in `ProviderWebSteps.java` and the patient-side `HomePage.navigateToSupport/navigateToFAQ` in the patient suite, which belong to the patient portal and do not match this module's data contract).
3. Reused byte-for-byte: the Background login binding `As a user Iam on Provider login and I enter {string} and {string} for Provider` (`ProviderWebSteps.java`, `asAUserIamOnProviderLoginAndIEnterAndForProvider`) — identical to 18 existing features; dry-run confirms resolution.
4. Pattern-reused (not code-shared): `LoginPage.java`'s live-certified footer flow — `footer.mainContent-footer` container, exact-label link XPath with quote-safe literal, href HTTP(S) guard, single-new-window wait with same-window fallback, h1/h2/h3/`div.text-overlay` destination-content wait, `copyright p` text, window-restore method + container after-hook branch. `LoginPage.java` itself is NOT modified.

## Authored output (this batch — all NEW files, disjoint ownership)

| File | Content |
| --- | --- |
| `src/test/resources/Happy_Path_Provider_Web/Provider_Footer.feature` | 6 scenarios, feature tags `@WEB @PROVIDER_FOOTER`, per-case tags `@PP_HLP_03_01/.02/.03/.04/.06/.07`, source metadata, live/locator boundary notes, Background provider login with `"&EMAIL&"`/`"&PASSWORD&"` |
| `src/test/java/Happy_Path_Provider_Web/pages/ProviderFooterPage.java` | New page extends `cap.common.BasePage` (WebDriver ctor, `super(driver)`); owns logged-in footer navigation + destination verification; `restorePortalWindow()` for the after-hook |
| `src/test/java/Happy_Path_Provider_Web/cukes/ProviderFooterCukes.java` | Targeted runner copying `PracticeDirectoryCukes` structure: `features=Provider_Footer.feature`, `glue={"Happy_Path_Provider_Web"}`, `tags="@PROVIDER_FOOTER"`, plugins `html:reports/WEB/provider-footer.html`, `json:reports/WEB/provider-footer.json`, `rerun:target/provider-footer-failed.txt` (+ Extent adapter, as in the copied runner) |
| `docs/migration/batches/hlp03/integrations.md` | Proposed shared-file additions (see below) |
| `docs/migration/batches/hlp03/testdata-append.json` | Proposed workbook append rows (see Data map) |
| `docs/migration/batches/hlp03/REPORT.md` | This record |

## Proposed shared-file additions (integrations.md — commander integrates)

- `ProviderWebSteps.java`: 4 bindings + 1 private helper:
  `@When("I open the provider portal footer link {string}")`,
  `@Then("the provider portal footer destination matches {string} and displays {string}")`,
  `@And("the provider portal footer destination must present a ready support form without submitting it")`,
  `@Then("the provider portal footer shows copyright {string}")`,
  `private static String providerFooterData(String)` (mirror of `loginFooterData`).
  No `/` in any new binding text → slash rule not applicable. Expressions deliberately differ from the login-footer trio (`provider portal footer` vs `provider login footer`, plus a leading `the` in the When step): no cross-match possible.
- `ProviderPageContainer.java`: field `public ProviderFooterPage providerFooterPage;`, registration `providerFooterPage = new ProviderFooterPage(driver);` in `initPages()`, and an after-hook `finally` branch mirroring the `@LOGIN_PAGE` window restore for `@PROVIDER_FOOTER` (footer links may open destination windows that must not leak into the next scenario).
- No `ProviderHomePage.java` additions. No other feature/page/runner touched. NO git commits.

## Step → binding map (all 6 scenarios share the Background)

| Step (feature text) | Binding status |
| --- | --- |
| `Given As a user Iam on Provider login and I enter "&EMAIL&" and "&PASSWORD&" for Provider` | existing (`ProviderWebSteps`, byte-for-byte match verified by dry run) |
| `When I open the provider portal footer link "&HLP03_*_LINK_LABEL&"` (×5) | **proposed** (integrations.md §1) |
| `Then the provider portal footer destination matches "&…URL&" and displays "&…TEXT&"` (×5) | **proposed** (integrations.md §1) |
| `And the provider portal footer destination must present a ready support form without submitting it` (03.01 only) | **proposed** (integrations.md §1); form asserted present/reachable only — never submitted |
| `Then the provider portal footer shows copyright "&HLP03_COPYRIGHT_TEXT&"` (03.07 only) | **proposed** (integrations.md §1); mirrors the user-approved login-page clarification that copyright is static text, not a link |

## Data map

Background reuses existing keys `EMAIL` (worksheet row 3) and `PASSWORD` (row 4) untouched; credential values never inspected or printed. 16 new keys proposed in `testdata-append.json` (append after row 1129; format key/uat/prod/preprod/status):

| Key | UAT proposal | PROD/PREPROD | Status summary |
| --- | --- | --- | --- |
| `HLP03_SUPPORT_LINK_LABEL` | `Support` | blank | convention label from variant text; login equivalent is "Technical Support" → may differ; NOT_VERIFIED |
| `HLP03_SUPPORT_URL` / `_TEXT` | copied from `LOGIN_PAGE_SUPPORT_URL` (row 1024) / `LOGIN_PAGE_SUPPORT_TEXT` (1025) | blank | candidate only; logged-in footer destination parity NOT_VERIFIED |
| `HLP03_FAQ_LINK_LABEL` | `FAQ` | blank | convention label; NOT_VERIFIED |
| `HLP03_FAQ_URL` / `_TEXT` | **blank** | blank | no login-page equivalent exists; left blank rather than fabricated — execution blocked until a live session discovers them |
| `HLP03_TERMS_LINK_LABEL` | `Terms of Use` | blank | mirrors live-certified login label; NOT_VERIFIED |
| `HLP03_TERMS_URL` / `_TEXT` | from `LOGIN_PAGE_TERMS_URL` (1016) / `_TEXT` (1017) | blank | candidate; parity NOT_VERIFIED |
| `HLP03_PRIVACY_LINK_LABEL` | `Privacy Policy` | blank | mirrors live-certified login label; NOT_VERIFIED |
| `HLP03_PRIVACY_URL` / `_TEXT` | from `LOGIN_PAGE_PRIVACY_URL` (1020) / `_TEXT` (1021) | blank | candidate; parity NOT_VERIFIED |
| `HLP03_SECURITY_LINK_LABEL` | `Security` | blank | convention label from variant text; login equivalent is "Systems & Security" → may differ; NOT_VERIFIED |
| `HLP03_SECURITY_URL` / `_TEXT` | from `LOGIN_PAGE_SECURITY_URL` (1022) / `_TEXT` (1023) | blank | candidate; parity NOT_VERIFIED |
| `HLP03_COPYRIGHT_TEXT` | from `LOGIN_PAGE_COPYRIGHT_TEXT` (1026) | blank | candidate; NOT_VERIFIED |

Per PLAN.md §4 the UAT values copied from `LOGIN_PAGE_*` equivalents carry explicit
NOT_VERIFIED parity statuses (the logged-in footer's destinations are unconfirmed);
blank PROD/PREPROD keeps those environments blocked. The workbook itself was read
read-only (python + openpyxl); no writes, no `updateData`.

## Preconditions / mutation scope

- Role: signed-in provider (suite's `EMAIL`/`PASSWORD` login fixture), same
  Background as 18 existing features.
- Authorized application writes: **none**. The scenarios are read-only
  navigation + assertions; no support form submission (live boundary — a
  submission would send a live message), no settings changed, no records
  created or deleted. No cleanup required.

## Locator evidence

No live session/recording was available (recorded as `not_run`); every locator
is convention-based, mirroring the live-certified login-page footer
(`docs/migration/batches/act02/live-certification.md`) and pending live
certification against the logged-in portal DOM:

| Locator | Mirrors |
| --- | --- |
| `footer.mainContent-footer` (footer container) | live-certified 1-match login-page footer |
| `//footer[...mainContent-footer...]//a[normalize-space(.)=<label>]` (exact-label link, quote-safe literal) | live-certified login-page exact-label links |
| same-window vs single-new-window destination wait, `>1 window` guard, `about:blank` gate | live-certified `LoginPage.openFooterLink` |
| destination content `h1|h2|h3|div.text-overlay` exact-text wait | live-certified `LoginPage.destinationText` |
| `footer.mainContent-footer p` (copyright text) | live-certified login copyright `<p>` |
| `form` tag (Support contact form presence) | convention only — no equivalent on the login flow; first visible form on the destination page |
| `jsScrollIntoView(footer)` before link click | BasePage helper; the portal home footer sits below the fold (no absolute/positional XPath used) |

Link labels are data-driven (`HLP03_*_LINK_LABEL` keys) precisely because the
logged-in footer's labels are expected to differ from the login page's
("Support" vs "Technical Support", "Security" vs "Systems & Security", possibly
behind a Help menu); a live certification can correct them without source changes.

## Validation (performed by this batch)

| Check | Result |
| --- | --- |
| First `mvn -DskipTests test-compile` | BUILD FAILURE — single error `MedicAlertPage.java:672` (**parallel mda01 batch's in-progress file**, not this batch's). This batch's 2 new Java files compiled cleanly in isolation (javac against the full `mvn dependency:build-classpath` classpath): OK. No foreign file was touched. |
| Second `mvn -DskipTests test-compile` | **compile_passed** — BUILD SUCCESS after the parallel session fixed its own file (observed mid-validation; no action taken by this batch). |
| Targeted dry run `-Dapp=Happy_Path_Provider_Web -Drunner=ProviderFooterCukes -Dcucumber.execution.dry-run=true` (no `execution_type`) | Selects exactly **6 scenarios / 18 steps** (nonzero). **6 passed** = the six Background login steps, each resolving uniquely to `ProviderWebSteps.asAUserIamOnProviderLoginAndIEnterAndForProvider` — the byte-for-byte reuse requirement is verified. **6 undefined** = the first new step of each scenario (its binding is proposed in integrations.md §1); **6 skipped** = the remaining new steps behind them. TestNG reports the 6 scenarios as UndefinedStepException failures, which is the expected pre-integration state (same as pra03); full step resolution is the commander's gate after integrating §1-§2. |
| Live browser recording | `not_run` — no authorized authenticated session (two-step-verification boundary). |
| Live Java execution | `not_run` — requires commander integration + workbook append + authorized environment. |

## Output map

| Testcase | Scenario / tag | Files |
| --- | --- | --- |
| PP-HLP-03.01 | `PP-HLP-03.01 - Footer Support` (`@PP_HLP_03_01`) | `Provider_Footer.feature`, `ProviderFooterPage`, proposed binding (open link / destination / support-form) |
| PP-HLP-03.02 | `PP-HLP-03.02 - Footer FAQ` (`@PP_HLP_03_02`) | same feature/page, proposed bindings + blank-data keys flagged |
| PP-HLP-03.03 | `PP-HLP-03.03 - Footer Terms of Use` (`@PP_HLP_03_03`) | same |
| PP-HLP-03.04 | `PP-HLP-03.04 - Footer Privacy Policy` (`@PP_HLP_03_04`) | same |
| PP-HLP-03.06 | `PP-HLP-03.06 - Footer Security` (`@PP_HLP_03_06`) | same |
| PP-HLP-03.07 | `PP-HLP-03.07 - Footer Copyright` (`@PP_HLP_03_07`) | same feature/page, copyright binding proposed (static text, not a link) |

## Result

`authored` + `compile_passed`; dry-run verified nonzero scenario selection with
the Background binding resolving byte-for-byte and exactly the proposed-binding
steps undefined. `bindings_passed` (full resolution), workbook append and live
certification/execution belong to the commander after integration.

Blockers/limitations (precise):
1. All new steps are undefined until the integrations.md §1 (`ProviderWebSteps.java`)
   and §2 (`ProviderPageContainer.java`) snippets are integrated by the commander.
2. The 16 `HLP03_*` keys are not yet in the workbook; PROD/PREPROD are blank
   (blocked), UAT values are login-equivalent candidates with NOT_VERIFIED parity.
3. `HLP03_FAQ_URL` / `HLP03_FAQ_TEXT` are blank even for UAT — the login-page
   footer has no FAQ link, so no equivalent destination/content exists to copy;
   PP-HLP-03.02 stays execution-blocked until a live session discovers them.
4. All footer locators and link labels are convention-based, not live-certified
   (logged-in portal uncertified behind two-step verification).
5. Live boundary honored: no support form is submitted; form presence/reachability
   is asserted only (PP-HLP-03.01).
6. Parallel-batch interference observed twice (transient `MedicAlertPage.java`
   compile breakage; `ProviderWebSteps.java`/`ProviderPageContainer.java`
   concurrent edits) — this batch touched none of them and re-validated after
   the tree went green again.
