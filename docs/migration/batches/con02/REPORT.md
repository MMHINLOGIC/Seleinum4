# con02 Migration Record — Seek My Health SSO journey (PP-CON-02.01–.05)

Authored 2026-12-03 by the con batch subagent (covering con01 and con02). No
git commits were made; the commander validates, integrates the shared-file
proposals and commits.

## Source

- Manual workbook: `config/excel/MMH_Provider_Portal_Happy_Path_Checklist_V9_3_2_FINAL.xlsx`,
  sheet `Happy Path Checklist`, rows 459–463 (PP-CON-02.01 SSO from MMH,
  PP-CON-02.02 SSO back to MMH, PP-CON-02.03 Browse, search and read
  articles, PP-CON-02.04 Bookmark and print, PP-CON-02.05 Share article with
  patient), parent PP-CON-02 "Seek My Health for providers", Stage
  "20. Connected Services & Seek My Health", Module "Seek My Health",
  channel Web, priority P3, patient link HP-CS-03, baseline "Verified – Team".
- Exact embedded scope: `docs/migration/batches/con02/assignment.json`
  (steps, preconditions and expected results transcribed verbatim into the
  feature; nothing invented).

## Scope

- 5 scenarios in `src/test/resources/Happy_Path_Provider_Web/Connected_Services.feature`
  (scenario tags `@PP_CON_02_01`–`@PP_CON_02_05`; feature/runner tags
  `@WEB @CONNECTED_SERVICES`).
- Expected result mapping:
  - **.01** "Opens in new window without second login" — asserted by the new
    window opening (exactly one), the landed URL containing `&PP_CON_SMH_URL&`,
    and **no login form offered** (`//input[@type='password']` absent — the
    SSO must land directly on the authenticated home).
  - **.02** "Provider must be navigate to MMH Dashboard without login" —
    profile-picture click, then the provider dashboard must be displayed in
    either the provider portal window or the navigated-back Seek My Health
    window, with no login in between; leftover windows are closed.
  - **.03** "Matching and related articles shown" — each source section
    (Home, Diseases & Conditions, Nutrition, Wellness) must open and show
    articles; the searched article must open with its heading containing the
    search term and a related-articles section with at least one link.
  - **.04** "respective article displayed in bookmark section" + "Print
    functionality should works" — bookmark click asserted through the
    bookmark UI indicator (confirmation message or icon active state);
    bookmarked article asserted inside My Bookmarks; print triggered and
    asserted to complete with the article still displayed.
  - **.05** share options — Facebook/Whatsapp/LinkedIn clicks asserted by the
    browser navigating to the expected share destination (domain-level
    `&KEY&` contains check) and then returning to the article; **no
    interaction with the external social sites beyond that navigation**
    (per the assignment's hard rule). Copy Link asserted through the
    copied-link indicator and by opening the copied article URL in another
    window, where the respective article page must display.
- Preconditions handled per the source rows: .02–.05 each start from the
  combined SSO precondition binding (left menu → new window → no second
  login), because their source preconditions say "already navigate to Seek
  My Health page".

## Baseline

- Repository: `C:\Users\msaran\dev\testing_suite\Seleinum4`, branch `AICode`,
  HEAD `d9444417fd1a9a866f69a93dbd571b708293a91a` (verified with
  `git rev-parse`). The working tree already contained tracked-file
  modifications and untracked files owned by other batches/commander
  integration; they were left untouched.
- All con02 outputs are **new untracked files**; no shared file was edited.

## Reuse map

| Step need | Resolution |
|---|---|
| Provider background login | Reused existing binding `As a user Iam on Provider login and I enter {string} and {string} for Provider` (`ProviderWebSteps`, line ~138), byte-for-byte. |
| Provider home navigation | Reused `providerHomePage.navigateToProviderHomepage()` inside the new navigation bindings. |
| Seek My Health SSO / articles / bookmark / print / share | No existing binding in any glue package reachable from the provider suite covers these behaviors (suite-wide search of features + step packages: the patient `WebSteps` has only a patient-portal seekmyhealth navigation that hardcodes the URL and closes the window inside the step; `Prod_Execution` covers manual public-site login). 22 new bindings proposed in `integrations.md`, all over the new `ConnectedServicesPage`. |
| Window handling | Reused `BasePage` helpers `waitForWindow`, `focusWindow`, `closeWindow`, `verifyURLContains`, `notVerifyElement`, `robotKey`/`robotKeyRelease`; LoginPage's handle-tracking pattern mirrored (record provider window before leaving, single-new-window detection, restore after the terminal assertion). |
| Patient-side `navigateseekmyhealth()` / `ResourcesPage` | Different suite/context/contract (patient portal, hardcoded URL, window closed inside navigation) — rejected as binding reuse, conventions mirrored. |

## Data map

- Proposed append-only rows (see `testdata-append.json`): `PP_CON_02_03_SECTIONS`
  (`Home;Diseases & Conditions;Nutrition;Wellness` — verbatim section labels
  from the source row step 1; ordered semicolon list consumed with
  `getListOfValue`), `PP_CON_SMH_ARTICLE_SEARCH_TERM` (`Diabetes` — authored
  non-secret search input; the source rows do not name an article, so the
  term is asserted dynamically against the opened article heading; status
  `NOT_VERIFIED` pending live confirmation that a matching article exists),
  `PP_CON_02_05_FACEBOOK_URL` / `PP_CON_02_05_LINKEDIN_URL` (domain-level
  share destinations, contains-checked; `NOT_VERIFIED`),
  `PP_CON_02_05_WHATSAPP_URL` (**blank** — WhatsApp share buttons target
  either web.whatsapp.com or wa.me and neither is evidenced; no URL
  fabricated).
- Reused keys (no append): `URL`, `EMAIL`, `PASSWORD`, and `PP_CON_SMH_URL`
  proposed by the con01 batch as the SSO destination expectation.
- The Copy Link expected value (the article URL) is captured at runtime from
  the opened article (`ConnectedServicesPage.articleUrl`), not stored as a
  key — no fabricated URL needed.
- Verified against the workbook with python+openpyxl (read-only, key names
  only; no credential values recorded). None of the proposed keys exist yet.

## Preconditions

- Admin/connected provider account (`&EMAIL&`/`&PASSWORD&`, Background login
  binding) on the target environment, with the left-menu "Seek My Health"
  entry and a working SSO to the Seek My Health site.
- The Seek My Health account behind the SSO has the article library (Home,
  Diseases & Conditions, Nutrition, Wellness sections, search, bookmark,
  print, share features) available to the provider.

## Mutation scope

- PP-CON-02.04 **bookmarks an article** in the provider's Seek My Health
  account — the only live write in this batch. It is authored normally per
  the source row (the source specifies no un-bookmark step), affects only the
  automation provider account, and is not executed during authoring.
- All other steps are read-only navigation (portal menus, SMH browsing,
  search, print dialog, share-site navigation only). No external social site
  is interacted with beyond the navigation the source specifies.

## Locator evidence

- **No live browser session/recording was available to this batch.** No
  recording session ID exists; no locator is live-certified.
- Locators are **convention-based**:
  - Provider portal: `(//span[contains(text(),'Seek My Health')])[1]`-style
    left-menu span (verified pattern in `ProdHomePage` clickSeekMyHealth);
    `//h1[contains(text(),'Welcome')]` provider-dashboard landmark
    (`ProviderHomePage` welcome-heading convention); `mat-progress-spinner`
    disappearance waits after portal actions.
  - Seek My Health site (public health-library conventions, documented in the
    page header): `//nav//a[contains(normalize-space(.),'<section>')]`
    section navigation; search input by `@type='search'` /
    `@placeholder*='Search'` / `@name='s'` (FindAll fallbacks); article
    links as `//main//a[.//h2 or .//h3 or contains(@href,'article')]`;
    article title `//h1|h//2` containing the term; related articles as
    heading containing "Related" followed by links; bookmark icon by
    `aria-label`/class "bookmark" with confirmation-message-or-active-state
    indicator; My Bookmarks link by text; print control by
    `aria-label`/text "Print"; share controls by `aria-label`/text
    ("Facebook", "Whatsapp"/"WhatsApp", "LinkedIn", "Copy Link") and share
    anchors by href (`facebook`, `whatsapp`, `wa.me`, `linkedin`).
- Convention guesses that MUST be live-certified before an authorized run:
  every Seek My Health locator above (the site's real DOM was not
  available), the profile-picture control (`aria-label`/avatar/`alt`
  fallbacks), the bookmark confirmation indicator, the exact share-URL
  forms behind the share buttons, and whether the return-to-MMH focuses the
  portal window or navigates the SMH window (both are handled
  deterministically). Status: **convention-based, execution-pending.**

## Output map

| Source case | Scenario/tag | Owning page methods (`ConnectedServicesPage`) |
|---|---|---|
| PP-CON-02.01 | `@PP_CON_02_01` | `openSeekMyHealthFromLeftMenu`, `verifySeekMyHealthOpenedWithoutLogin(url, true)` |
| PP-CON-02.02 | `@PP_CON_02_02` | same SSO precondition via `verifySeekMyHealthOpenedWithoutLogin(url, false)`, `clickSeekMyHealthProfilePicture`, `verifyReturnToMmhDashboard` |
| PP-CON-02.03 | `@PP_CON_02_03` | SSO precondition, `browseSeekMyHealthSections`, `searchArticleAndOpen`, `verifyArticleWithRelatedArticles` |
| PP-CON-02.04 | `@PP_CON_02_04` | SSO precondition, `searchArticleAndOpen`, `clickBookmarkIcon`, `openMyBookmarks`, `verifyBookmarkedArticle`, `openBookmarkedArticleAndPrint`, `verifyArticleAfterPrint` |
| PP-CON-02.05 | `@PP_CON_02_05` | SSO precondition, `searchArticleAndOpen`, `clickShareOnArticle`, `clickShareOption` (Facebook/Whatsapp/LinkedIn/Copy Link), `verifyShareSiteDestination`, `returnToArticleFromShareSite`, `verifyArticleLinkCopied`, `openCopiedArticleLinkInNewWindow` |

New files (this batch, shared with con01): the con02 scenarios in
`Connected_Services.feature`, `pages/ConnectedServicesPage.java`,
`cukes/ConnectedServicesCukes.java`, `docs/migration/batches/con02/integrations.md`,
`docs/migration/batches/con02/testdata-append.json`, this report.
Shared files touched: **none** (container field belongs to con01's proposal;
22 bindings proposed in `integrations.md`; slash rule checked — no new
binding text contains `/`, so no `\/` escaping was needed).

Design notes for the commander's review:

- **Window hygiene:** the container's `@After("@WEB")` hook restores windows
  only for `@LOGIN_PAGE` scenarios and could not be edited by this batch, so
  every terminal step of a con02 scenario closes the external windows and
  refocuses the provider portal window itself
  (`closeExternalWindowsAndRefocusProvider` / `verifyReturnToMmhDashboard`),
  leaving the static shared driver clean for the next scenario.
- **Print dialog:** the browser print dialog is native and cannot be waited
  on with WebDriver; after clicking Print the page either closes a
  print-view window or dismisses the native dialog with Escape via the
  framework's `robotKey`/`robotKeyRelease` (one documented 2-second pause —
  the only fixed wait introduced, justified by the native-dialog boundary).
- **Copy Link:** Selenium cannot read the OS clipboard, and no clipboard
  access was invented; the copied link is the opened article's URL, captured
  at runtime when the article was opened, and the assertion opens it in
  another window per the source expected result.

## Validation

| Check | Result |
|---|---|
| Authored | done — 5 scenarios, 1 page, 1 runner, 22 proposed bindings |
| Static review (feature syntax, binding parameter counts, tag/runner match, glue coverage, no duplicate expressions, slash rule, byte-for-byte reuse texts) | done by inspection; the combined runner tag `@CONNECTED_SERVICES` selects all 7 scenarios of the shared feature; proposed binding texts verified absent from `ProviderWebSteps` and the patient/sanity/prod step packages; the PP-CON-02.02–.05 precondition text is a single combined binding so the SMH window stays open across the scenario while PP-CON-02.01's terminal `Then` text closes it (Cucumber keyword does not affect matching, the two texts are distinct bindings by design) |
| Compile | **passed** — `mvn --batch-mode --no-transfer-progress -DskipTests test-compile` on branch AICode HEAD d9444417 → BUILD SUCCESS (123 source files, including the new `ConnectedServicesPage` and `ConnectedServicesCukes`). The batch's disjoint files compile standalone; they do not reference the proposed shared snippets. |
| Binding dry run | **not_run** — blocked by design: the 22 proposed bindings must first be integrated into `ProviderWebSteps.java` and the con01 container proposal registered by the commander (PLAN.md rule 3); expected nonzero selection: 26 scenario executions on the runner (con01's 21 + con02's 5) |
| Live manual recording | **not_run** — no live browser session available to this batch |
| Java execution | **not_run** — requires authorized run + workbook append first |

## Result

`compile_passed` (for this batch's disjoint files) — pending commander
integration of the con02 bindings (after con01's container registration),
workbook append of 5 keys (plus the con01 keys they reuse), then the targeted
binding dry run. Not `bindings_passed`: the proposed shared-file snippets are
not yet integrated.

## Blockers and limitations

1. **Whatsapp share destination unknown** (`PP_CON_02_05_WHATSAPP_URL` left
   blank, `NOT_VERIFIED`): web.whatsapp.com vs wa.me cannot be determined
   from the repository, and guidelines 6.2 rule 5 forbids fabricating the
   URL. The PP-CON-02.05 Whatsapp `Then` stays data-blocked until the
   commander live-certifies the destination.
2. **Article search term not verified** (`PP_CON_SMH_ARTICLE_SEARCH_TERM` =
   `Diabetes`): the source rows do not name an article; the term must be
   live-confirmed to match an existing Seek My Health article before a run.
3. **Convention-based locators** (see Locator evidence): every Seek My Health
   locator is pending live certification; failures in an authorized run
   should be treated as locator findings, not business-behavior results.
   Especially uncertain: the profile-picture control, the bookmark
   confirmation indicator, the share-option anchors, and the print control.
4. **Data keys not yet in the workbook**: the `PP_CON_02_*` keys (and the
   con01-owned `PP_CON_SMH_URL`) resolve only after the commander appends
   them from the two `testdata-append.json` files.
5. `ProviderPageContainer.java` and `ProviderWebSteps.java` were already
   modified in the working tree by other batches at authoring time; the
   integration instructions reference the current working-tree anchors and
   may shift during the commander's integration.
