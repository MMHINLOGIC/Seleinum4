package Happy_Path_Patient_Mobile_App.screens;

import cap.common.BaseScreen;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HealthRecordsScreen extends BaseScreen {


    public HealthRecordsScreen(WebDriver driver) {
        super(driver);
    }

    // 8.8.1 (881home2-survey-hrlanding1-home.xml): the Health Records landing's
    // header Button publishes text='Health Records' [7,170][509,260] (no
    // content-desc); the 8.7.6 content-desc branch stays first.
    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"Health Records\"] | //android.widget.Button[@text=\"Health Records\"]")
    @iOSXCUITFindBy(id = "Health Records")
    protected WebElement elmntHealthRecords;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='HELP']")
    protected WebElement btnHelp;

    @AndroidFindBy(xpath = "(//android.widget.Image[@text='Pathology Tests Explained'])[1]")
    protected WebElement elmntPathologyTestsExplained;

    @AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc='Close Button']")
    protected WebElement iconClose;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='1' or @text='2']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='2' or @name='3']")
    protected List<WebElement> lstHealthRecordNo;

    String strContainsTextViewLocator = new StringBuilder()
            .append("(//android.widget.TextView[contains(@text,\"")
            .append("<<TEXT>>").append("\")])[1]").toString();

    String strContainsStaticTextLocatorIOS = new StringBuilder()
            .append("//XCUIElementTypeStaticText[contains(@name,\"")
            .append("<<TEXT>>").append("\")]").toString();

    String strStaticTextLocatorIOS = new StringBuilder()
            .append("//XCUIElementTypeStaticText[@name='")
            .append("<<TEXT>>").append("']").toString();

    // 8.8.1 record-type pages publish their header Button with text (e.g.
    // Button text='Lab Results' [7,170][417,260] in
    // 881home2-hrflow1-labresults.xml / 881home2-hrflow1-details.xml); 8.7.6
    // used content-desc, kept first.
    String strButtonTextLocator = new StringBuilder()
            .append("//android.widget.Button[contains(@content-desc,'")
            .append("<<TEXT>>").append("') or contains(@text,'")
            .append("<<TEXT>>").append("')]").toString();


    String strButtonTextLocatorIOS = new StringBuilder()
            .append("//XCUIElementTypeButton[@name='")
            .append("<<TEXT>>").append("']").toString();

    String strTextViewLocator = new StringBuilder()
            .append("//android.widget.TextView[@text='")
            .append("<<TEXT>>").append("']").toString();

    String strRecordsViewLocator = new StringBuilder()
            .append("(//android.widget.TextView[contains(@text,'")
            .append("<<TEXT>>").append("')]/following::android.widget.TextView[@text='View'])[1]").toString();

    // 8.8.1 record row (881home2-hrflow1-details.xml): the record name and date
    // are sibling TextViews inside the row; the row's View control is a
    // TextView text='View' [847,1604][958,1664] in that same row container
    // (tapping its centre expanded the record in the survey probe
    // 881home2-hrflow1). The old build locator tapped the date TextView only
    // (the row's View control is the control this page publishes).
    String strRecordsViewLocator1 = new StringBuilder()
            .append("(//android.widget.TextView[contains(@text,'")
            .append("<<TEXT1>>").append("')]/following-sibling::android.widget.TextView[@text='")
            .append("<<TEXT2>>").append("']")
            .append("/ancestor::android.view.View[.//android.widget.TextView[@text='View']][1]")
            .append("//android.widget.TextView[@text='View'])[1]").toString();

    //android.widget.TextView[contains(@text,'blood Test')]//following-sibling::android.widget.TextView[@text='03 Nov 2023']

    String strRecordsViewLocatorIOS = new StringBuilder()
            .append("(//XCUIElementTypeStaticText[contains(@name,'")
            .append("<<TEXT1>>").append("')]//following::XCUIElementTypeStaticText[@name='")
            .append("<<TEXT2>>").append("']//following::XCUIElementTypeStaticText[@name='View'])[1]").toString();

    public void tapHealthRecordOption(String strHealthRecordOption) {
//        waitForElements(lstHealthRecordNo);
        waitForSecond(4);
        waitForElement(elmntHealthRecords);
        waitForElementIgnoreStale(elmntHealthRecords);
        WebElement elmntHealthRecords = waitForElement(By.xpath(strContainsTextViewLocator.replace("<<TEXT>>", strHealthRecordOption)));
        waitForElement(elmntHealthRecords);
        System.out.println(">>>>>>>>>>>>>>>>>>>>>elmntHealthRecords"+elmntHealthRecords);
        click(elmntHealthRecords);
        waitForSecond(3);
    }

    public boolean verifyRecords(String strHealthRecordOption, List<String> lstRecords) {
        boolean blResult = false;
        waitForElement(By.xpath(strButtonTextLocator.replace("<<TEXT>>", strHealthRecordOption)));

        for (String strRecord : lstRecords) {
            WebElement elmntRecord = waitForRecordDisplayed(strRecord);
            System.out.println(">>>>>>>>>>>>>>>>>>>>>elmntRecord"+elmntRecord);
            blResult = verifyElement(elmntRecord);
            if (blResult == false) {
                takeScreenshot(driver);
                return blResult;
            }
        }
        takeScreenshot(driver);
        return blResult;
    }

    public void tapRecordView(List<String> lstRecords) {
//      WebElement elmntRecord = waitForElement(By.xpath(strRecordsViewLocator.replace("<<TEXT>>", lstRecords.get(0))));
        WebElement elmntRecord = waitForElement(By.xpath(strRecordsViewLocator1
                .replace("<<TEXT1>>", lstRecords.get(0))
                .replace(("<<TEXT2>>"), lstRecords.get(1))));
        System.out.println(">>>>>>>>>>>>>>>>elmntRecord"+elmntRecord);
        click(elmntRecord);
    }

    public boolean verifyRecordDetails(List<String> lstRecordDetails) {
        boolean blResult = false;
        waitForSecond(3);
//        swipeUpShort();
        for (String strRecordDetail : lstRecordDetails) {
            WebElement elmntDetail = waitForElement(By.xpath(strContainsTextViewLocator.replace("<<TEXT>>", strRecordDetail)));
            blResult = verifyElement(elmntDetail);
            if (blResult == false) {
                takeScreenshot(driver);
                return blResult;
            }
        }
        takeScreenshot(driver);
        return blResult;
    }

    public void tapHelp() {
        waitForElement(btnHelp);
        click(btnHelp);
    }

    public boolean verifyPathologyTestsExplained() {
        waitForElement(elmntPathologyTestsExplained);
        takeScreenshot(driver);
        return verifyElement(elmntPathologyTestsExplained);
    }

    public void tapClose() {
        waitForElement(iconClose);
        click(iconClose);
    }

    public void tapHealthRecordOptionIOS(String strHealthRecordOption) {
//        waitForElements(lstHealthRecordNo);
        waitForSecond(2);
        waitForElement(elmntHealthRecords);
        waitForElementIgnoreStale(elmntHealthRecords);
        WebElement elmntHealthRecords = waitForElement(By.xpath(strStaticTextLocatorIOS.replace("<<TEXT>>", strHealthRecordOption)));
        System.out.println("elmntHealthRecords : :"+elmntHealthRecords);
        waitForElement(elmntHealthRecords);
        click(elmntHealthRecords);
    }

    public boolean verifyRecordsIOS(String strHealthRecordOption, List<String> lstRecords) {
        boolean blResult = false;
        System.out.println("strHealthRecordOption ::"+strHealthRecordOption);
        System.out.println("lstRecords ::"+lstRecords);
        waitForElement(By.xpath(strButtonTextLocatorIOS.replace("<<TEXT>>", strHealthRecordOption)));

        for (String strRecord : lstRecords) {
            WebElement elmntRecord = waitForElement(By.xpath(strContainsStaticTextLocatorIOS.replace("<<TEXT>>", strRecord)));
            blResult = verifyElement(elmntRecord);
            if (blResult == false) {
                takeScreenshot(driver);
                return blResult;
            }
        }
        takeScreenshot(driver);
        return blResult;
    }

    public void tapRecordViewIOS(List<String> lstRecords) {
//      WebElement elmntRecord = waitForElement(By.xpath(strRecordsViewLocator.replace("<<TEXT>>", lstRecords.get(0))));
        waitForSecond(3);
        WebElement elmntRecord = waitForElement(By.xpath(strRecordsViewLocatorIOS
                .replace("<<TEXT1>>", lstRecords.get(0))
                .replace(("<<TEXT2>>"), lstRecords.get(1))));
        System.out.println("elmntRecord :: "+elmntRecord);
        click(elmntRecord);
    }

    public boolean verifyRecordDetailsIOS(List<String> lstRecordDetails) {
        boolean blResult = false;
        waitForSecond(3);
        swipeUpShort();
//        waitForSecond(1);
        swipeUpShort();
        for (String strRecordDetail : lstRecordDetails) {
            waitForSecond(3);
            WebElement elmntDetail = waitForElement(By.xpath(strContainsStaticTextLocatorIOS.replace("<<TEXT>>", strRecordDetail)));
            System.out.println("Name" + strRecordDetail);
            blResult = verifyElement(elmntDetail);
            if (blResult == false) {
                takeScreenshot(driver);
                return blResult;
            }
        }
        takeScreenshot(driver);
        return blResult;
    }

    // ------------------------------------------------------------------
    // Stage 14 (HP-HR) - current Health Records UI.
    //
    // Surveyed live under the ALEX patient login on remoteemulator2
    // (emulator-5562) on 2026-12-11 (probes hr0101-probe2/3/5/6/7). The legacy
    // locators above belong to an older build of this page and stay untouched.
    //
    // The pages are web content inside the app's WebView:
    //  - the Health Records landing lists the record types with an entry count;
    //  - the Prescriptions list publishes a Health Centre banner, one record row
    //    (item + date) and a View control;
    //  - View expands the record in place: Hide + Prescribed By + More
    //    Information with the record's Item Name / Date Given / Directions /
    //    Period / Quantity / Dosage / Status lines.
    // No record selection and no Export/Excel/PDF control exists on these pages
    // (probe dumps hr0101-probe3..7), so HP-HR-01.01 records those checklist
    // steps NOT COVERED; nothing below stands in for them.
    // ------------------------------------------------------------------

    private static final int HR_WAIT_SECONDS = 20;
    // The landing page's WebView can take noticeably longer than the tile lookup
    // on a cold app (observed after the emulator host restart, 2026-12-14): the
    // tile tap succeeds but the app bar renders later.
    private static final int HR_LANDING_WAIT_SECONDS = 45;
    // The WebView attaches the row/link handlers a moment after the labels
    // render, and a 0 ms down/up tap is sometimes ignored (probe5 vs probe6);
    // a short hold is the mechanism probe6 proved.
    private static final int HR_TAP_HOLD_MILLIS = 120;
    // A record below the fold is published in the tree as a zero-height
    // placeholder at the bottom edge (y=2363) and is not displayed until the
    // list is scrolled (survey 881home2-survey-presc1-home-deep.xml: the
    // '13 Feb 2025' row sits at [78,2363][346,2363]). Bounded scroll-down steps.
    private static final int MAX_RECORD_LIST_SWIPES = 10;

    private List<String> hrLastMissing = new ArrayList<>();

    /**
     * The expected texts the last verification could not find (for a precise
     * assertion message in the step).
     */
    public List<String> getLastMissingTexts() {
        return hrLastMissing;
    }

    /**
     * Opens the Health Records tile from Home and waits until the Health
     * Records landing page is shown (its app-bar control carries the same
     * caption as the Home tile).
     */
    // 8.8.1 (user check 881home2-alexpw-try2, 2026-12-20 01:54; lead follow-up
    // #31): after a fresh ALEX sign-in the Home can come up as its blank shell
    // (bare 'Hi' + bell/logout + bottom tabs only: [Hi, Home, Settings, My
    // Profile, More]), so the Health Records tile was absent when this method
    // looked for it. The same intermittent blank-Home shell was seen on the
    // provider Home (f444). Like HomeScreen.tapOptionsInHomeScreen (277f7e3),
    // when the tile is not shown the retry re-selects the Home bottom tab (and
    // pulls the dashboard down from the second retry); the real tile must still
    // be displayed and is the element tapped, and the final failure is the same.
    private void refreshHomeTabForTile(int attempt) {
        try {
            WebElement homeTab = waitForElementWithin(
                    By.xpath("//*[@resource-id='tab-button-home']"), 2);
            if (homeTab != null) {
                homeTab.click();
                waitForSecond(2);
            }
            if (attempt >= 1) {
                swipeDown();
            }
        } catch (RuntimeException ignored) {
            // The retry loop still reports the missing tile and fails loudly.
        }
    }

    // i088 (2026-12-20 02:27-02:49 IST; logs 881home2-alex-hr0102-v1/v2/v3,
    // probes holder37/38/39 + 881home2-alexBlankSurvey1):
    //  - After a fresh ALEX sign-in that follows a killed/force-launched app
    //    session, the Home can stay the blank shell (bare 'Hi' + bottom tabs
    //    [Hi, Home, Settings, My Profile, More]) for 5+ min. Home-tab re-tap,
    //    pull-to-refresh, scroll, Settings/My Profile/More round trips and
    //    background/foreground did not restore the tiles (v1/v2 FAILED).
    //  - Signing out through the app's own logout control (Information ->
    //    'Are you sure you want to logout?' -> Yes) and signing in again
    //    rendered the dashboard tiles and HP-HR-01.02 passed 7/7 (v3 at
    //    925b6e1; same clean-logout sequence passed at 02:31).
    // So when the tile is still missing after the bounded retries, sign out
    // through the app logout and sign in again with the ALEX workbook keys
    // once, then retry the tile. The real tile must still be displayed and is
    // the element tapped; the landing page assertion is unchanged.
    private boolean reSignInAlexAfterBlankHome() {
        try {
            HomeScreen home = new HomeScreen(driver);
            home.tapLogout();
            waitForSecond(2);
            LoginScreen login = new LoginScreen(driver);
            login.ensureSignedInAsExpectedAccountFromTestData(
                    "&ALEX_PATIENT_EMAIL&", "&ALEX_PASSWORD&", "&HP_HR_ALEX_ACCOUNT_NAME&");
            boolean homeShown = home.gotoAndVerifyMMHHomeScreen();
            System.out.println("Re-signed in with the ALEX workbook keys after the blank Home;"
                    + " Home shown=" + homeShown);
            return homeShown;
        } catch (RuntimeException | AssertionError recoveryFailed) {
            System.out.println("The blank-Home re-sign-in recovery failed: "
                    + recoveryFailed.getClass().getSimpleName() + ": " + recoveryFailed.getMessage());
            return false;
        }
    }

    public void openHealthRecordsHome(String tileCaption) {
        By tile = By.xpath("//android.widget.TextView[@text=" + xpathLiteral(tileCaption) + "]");
        By landing = appBarLocator(tileCaption);
        boolean tappedOnce = false;
        for (int phase = 0; phase < 2; phase++) {
            for (int attempt = 0; attempt < 3; attempt++) {
                WebElement element = waitForElementWithin(tile, HR_WAIT_SECONDS);
                if (element == null) {
                    // The previous tap may already have opened the page while the
                    // WebView was still rendering its app bar (observed on a cold
                    // app after the emulator host restart: the landing took longer
                    // than the first wait). Accept the page when it is now shown
                    // rather than waiting for a Home tile that has gone.
                    if (tappedOnce && waitForElementWithin(landing, HR_LANDING_WAIT_SECONDS) != null) {
                        return;
                    }
                    if (attempt >= 2) {
                        break;
                    }
                    System.out.println("The '" + tileCaption + "' Home tile is not shown on attempt "
                            + (attempt + 1) + (phase == 0 ? "" : " (after re-sign-in)")
                            + "; re-selecting the Home tab and retrying; visible texts: "
                            + visibleTexts());
                    refreshHomeTabForTile(attempt);
                    continue;
                }
                try {
                    tapCentre(element, HR_TAP_HOLD_MILLIS);
                } catch (StaleElementReferenceException staleTile) {
                    System.out.println("The '" + tileCaption + "' tile re-rendered before the tap on attempt "
                            + (attempt + 1) + "; re-locating");
                    waitForSecond(1);
                    continue;
                }
                tappedOnce = true;
                if (waitForElementWithin(landing, HR_LANDING_WAIT_SECONDS) != null) {
                    return;
                }
                System.out.println("The '" + tileCaption + "' page did not open on attempt "
                        + (attempt + 1) + "; retrying the located tap");
            }
            if (tappedOnce || phase == 1) {
                break;
            }
            System.out.println("The '" + tileCaption + "' Home tile is still not shown; signing out through"
                    + " the app logout and signing in again with the ALEX workbook keys; visible texts: "
                    + visibleTexts());
            if (!reSignInAlexAfterBlankHome()) {
                break;
            }
        }
        if (tappedOnce) {
            Assert.fail("The '" + tileCaption + "' page did not open. Visible: " + visibleTexts());
        }
        Assert.fail("The '" + tileCaption + "' page did not open and the Home tile is no "
                + "longer shown. Visible: " + visibleTexts());
    }

    /**
     * Verifies the Health Records landing page: its app-bar control and the
     * requested record type row are both shown.
     */
    public boolean verifyHealthRecordsLanding(String landingCaption, String recordType) {
        WebElement appBar = waitForElementWithin(
                appBarLocator(landingCaption),
                HR_WAIT_SECONDS);
        WebElement row = waitForElementWithin(
                By.xpath("//android.widget.TextView[contains(@text," + xpathLiteral(recordType) + ")]"),
                HR_WAIT_SECONDS);
        takeScreenshot(driver);
        return isShown(appBar) && isShown(row);
    }

    /**
     * Opens a record type from the landing page. The opened list is recognised
     * by its app-bar control carrying the record type caption (the landing's
     * app bar carries the landing caption), so a tap that is ignored cannot be
     * mistaken for navigation.
     */
    public void openRecordType(String recordType) {
        By row = By.xpath("//android.widget.TextView[contains(@text," + xpathLiteral(recordType) + ")]");
        By opened = appBarLocator(recordType);
        for (int attempt = 0; attempt < 3; attempt++) {
            WebElement label = waitForElementWithin(row, 15);
            Assert.assertNotNull(label,
                    "The Health Records landing page does not list '" + recordType + "'");
            tapCentre(label, HR_TAP_HOLD_MILLIS);
            if (waitForElementWithin(opened, 10) != null) {
                return;
            }
            System.out.println("The '" + recordType + "' list did not open on attempt "
                    + (attempt + 1) + "; retrying the located tap");
        }
        Assert.fail("The '" + recordType + "' list did not open. Visible: " + visibleTexts());
    }

    /**
     * Verifies the Health Centre entries shown on the record-type list:
     * <ul>
     *   <li>the page states the entries are uploaded by the health centre
     *       ({@code sourceFragment});</li>
     *   <li>the row for {@code itemCaption} / {@code dateCaption} is listed;</li>
     *   <li>the banner publishes its most-recent-upload date between the two
     *       text anchors. That is the upload event, which can differ from the
     *       record's own date given (observed 2026-12-11: an upload on
     *       11 Dec 2026 for the record dated 20 Nov 2026), so it is asserted as
     *       published, not compared with the record date.</li>
     * </ul>
     * Every value comes from the app's published text; no date is hardcoded.
     */
    public boolean verifyHealthCentreEntries(String sourceFragment, String uploadPrefix,
                                             String uploadSuffix, String itemCaption,
                                             String dateCaption) {
        hrLastMissing = new ArrayList<>();
        WebElement banner = waitForElementWithin(
                By.xpath("//android.widget.TextView[contains(@text," + xpathLiteral(sourceFragment) + ")]"),
                HR_WAIT_SECONDS);
        String bannerDate = null;
        if (!isShown(banner)) {
            hrLastMissing.add("the Health Centre upload banner");
        } else {
            bannerDate = between(safeText(banner), uploadPrefix, uploadSuffix);
            if (bannerDate == null) {
                hrLastMissing.add("the most-recent-upload date in the banner");
            } else {
                System.out.println("The Health Centre banner publishes its most recent upload on "
                        + bannerDate);
            }
        }
        // i088 (881home2-alex-hr01-all-v1, 2026-12-20 02:53): the Allergies list
        // opened with the banner already shown (new upload 20 Dec 2026) while
        // the record row rendered just after the 20 s item wait expired - the
        // date lookup that followed found its node and the failure screenshot
        // shows the row on screen. Give the row/item and date the same 45 s
        // bound as the landing page (the row must still be displayed).
        WebElement item = waitForElementWithin(
                By.xpath("//android.widget.TextView[@text=" + xpathLiteral(itemCaption) + "]"),
                HR_LANDING_WAIT_SECONDS);
        if (!isShown(item)) {
            hrLastMissing.add("the record row '" + itemCaption + "'");
        }
        WebElement date = waitForElementWithin(
                By.xpath("//android.widget.TextView[@text=" + xpathLiteral(dateCaption) + "]"),
                HR_LANDING_WAIT_SECONDS);
        if (!isShown(date)) {
            hrLastMissing.add("the record date '" + dateCaption + "'");
        }
        takeScreenshot(driver);
        if (!hrLastMissing.isEmpty()) {
            System.out.println("Health Centre entries: missing " + hrLastMissing);
        }
        return hrLastMissing.isEmpty();
    }

    /**
     * Expands the record's details through its View control. The expanded state
     * is recognised by the Hide control the app publishes only when open.
     */
    public void openRecordDetails(String itemCaption, String dateCaption, String viewCaption,
                                  String hideCaption) {
        By hide = By.xpath("//android.widget.TextView[@text=" + xpathLiteral(hideCaption) + "]");
        for (int attempt = 0; attempt < 3; attempt++) {
            WebElement link = findRecordControl(itemCaption, dateCaption, viewCaption);
            Assert.assertNotNull(link,
                    "The '" + viewCaption + "' control for '" + itemCaption + "' was not found");
            try {
                tapCentre(link, HR_TAP_HOLD_MILLIS);
            } catch (StaleElementReferenceException staleLink) {
                // 8.8.1 (881home2-alexProbeA-v1, 2026-12-20 02:27): the Allergies
                // WebView re-rendered around the row read; re-locate the control
                // and retry instead of failing the scenario on a stale node.
                System.out.println("The '" + viewCaption + "' control for '" + itemCaption
                        + "' re-rendered before the tap on attempt " + (attempt + 1)
                        + "; re-locating");
                waitForSecond(1);
                continue;
            }
            if (waitForElementWithin(hide, 10) != null) {
                return;
            }
            System.out.println("The record details did not expand on attempt "
                    + (attempt + 1) + "; retrying the located tap");
        }
        Assert.fail("The record details did not expand (no '" + hideCaption
                + "' control). Visible: " + visibleTexts());
    }

    /**
     * Verifies the expanded record's details: the More Information section, the
     * prescriber/location fields and every expected detail line. All expected
     * values come from the mobile test-data workbook.
     */
    public boolean verifyMoreInformation(String moreInfoCaption, String prescribedByLabel,
                                         String prescribedBy, String prescribedLocation,
                                         List<String> detailLines) {
        hrLastMissing = new ArrayList<>();
        List<String> expected = new ArrayList<>();
        expected.add(moreInfoCaption);
        expected.add(prescribedByLabel);
        expected.add(prescribedBy);
        expected.add(prescribedLocation);
        expected.addAll(detailLines);
        for (String text : expected) {
            WebElement element = waitForElementWithin(
                    By.xpath("//android.widget.TextView[@text=" + xpathLiteral(text) + "]"), 10);
            if (!isShown(element)) {
                hrLastMissing.add(text);
            }
        }
        takeScreenshot(driver);
        if (!hrLastMissing.isEmpty()) {
            System.out.println("More Information: missing " + hrLastMissing);
        }
        return hrLastMissing.isEmpty();
    }

    /**
     * Expands a record once the row's View control is actually locatable.
     *
     * <p>The merged {@link #openRecordDetails} resolves the row and then scans
     * once for the View; a WebView re-render between the row read and that scan
     * can leave no matching node (observed once on the immunisations list,
     * hr0103-v3, right after the list refreshed). This guard waits, bounded, for
     * the control and then delegates to the merged method unchanged, so the
     * expansion, the Hide transition and its assertion are exactly the same.</p>
     */
    public void openRecordDetailsWhenReady(String itemCaption, String dateCaption,
                                           String viewCaption, String hideCaption) {
        long deadline = System.currentTimeMillis() + HR_WAIT_SECONDS * 1000L;
        boolean reported = false;
        do {
            if (findRecordControl(itemCaption, dateCaption, viewCaption) != null) {
                openRecordDetails(itemCaption, dateCaption, viewCaption, hideCaption);
                return;
            }
            if (!reported) {
                System.out.println("The '" + viewCaption + "' control for '" + itemCaption
                        + "' is not rendered yet; waiting for the list to settle");
                reported = true;
            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException interrupted) {
                Thread.currentThread().interrupt();
                break;
            }
        } while (System.currentTimeMillis() < deadline);
        Assert.fail("The '" + viewCaption + "' control for '" + itemCaption
                + "' never appeared. Visible: " + visibleTexts());
    }

    /**
     * Verifies the details an expanded record publishes for a record type whose
     * layout differs from the prescriptions block: the section caption and
     * every published line must be shown. The allergies record publishes its
     * clinician and location followed by a "Doctor's Note" section and its
     * lines (survey hr0102-probe1-record-1, 2026-12-11), where the
     * prescriptions record publishes "Prescribed By" and a "More Information"
     * list; this is the one detail method for that form type, and the merged
     * prescriptions method above stays unchanged.
     */
    public boolean verifyExpandedRecordDetails(String sectionCaption, List<String> detailLines) {
        hrLastMissing = new ArrayList<>();
        List<String> expected = new ArrayList<>();
        expected.add(sectionCaption);
        expected.addAll(detailLines);
        for (String text : expected) {
            WebElement element = waitForElementWithin(
                    By.xpath("//android.widget.TextView[@text=" + xpathLiteral(text) + "]"), 10);
            if (!isShown(element)) {
                hrLastMissing.add(text);
            }
        }
        takeScreenshot(driver);
        if (!hrLastMissing.isEmpty()) {
            System.out.println("Expanded record details: missing " + hrLastMissing);
        }
        return hrLastMissing.isEmpty();
    }

    /**
     * Opens a record type whose list app bar publishes the record type with a
     * different letter case from the landing row. The Clinician Notes landing
     * row reads "Clinician Notes" (trailing newline) while its list app bar
     * publishes "Clinician notes" in the accessibility tree - the screenshot
     * shows "Clinician Notes" (survey hr0105-probe1, 2026-12-11). This is the
     * merged {@link #openRecordType(String)} flow: the row is located by its own
     * visible label and the opened list is recognised by the app bar changing
     * to the record type, compared case-insensitively so the app's own casing
     * cannot make a correctly opened page look unchanged.
     */
    public void openRecordTypeByListCaption(String recordType) {
        By row = By.xpath("//android.widget.TextView[contains(@text," + xpathLiteral(recordType) + ")]");
        By opened = By.xpath(
                "//android.widget.Button[translate(@text,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')="
                        + xpathLiteral(recordType.toLowerCase())
                        + " or translate(@content-desc,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')="
                        + xpathLiteral(recordType.toLowerCase()) + "]");
        for (int attempt = 0; attempt < 3; attempt++) {
            WebElement label = waitForElementWithin(row, 15);
            Assert.assertNotNull(label,
                    "The Health Records landing page does not list '" + recordType + "'");
            tapCentre(label, HR_TAP_HOLD_MILLIS);
            if (waitForElementWithin(opened, 10) != null) {
                return;
            }
            System.out.println("The '" + recordType + "' list did not open on attempt "
                    + (attempt + 1) + "; retrying the located tap");
        }
        Assert.fail("The '" + recordType + "' list did not open. Visible: " + visibleTexts());
    }

    /**
     * HP-HR-03.07 (Clinician Notes): re-opens the record-type list from the
     * landing page and clicks its Refresh control inside the fresh load window.
     *
     * <p>Same rule as {@link #tapListRefresh} (the control is published only
     * during the list's own load and re-created by a re-open), but the re-open is
     * driven here so it cannot silently no-op: the platform Back must actually
     * reach the landing page (its app-bar caption is waited for), and only then
     * is the record type tapped again. The control is polled immediately after
     * the list's app bar appears - the earliest point of the list's own load -
     * so a window that closes early is still caught; one bounded retry of the
     * same path follows, then the step fails with the visible texts. No fixed
     * sleeps beyond the app's own navigation waits, no fixed positions.</p>
     *
     * <p>The received date/time read by the caller BEFORE this call is still a
     * pre-refresh value: re-opening the list is navigation, not a data change,
     * and no Refresh is clicked until the control is found.</p>
     */
    public void reopenListAndTapRefresh(String refreshCaption, String recordType, String landingCaption) {
        By landing = appBarLocator(landingCaption);
        By control = refreshLocator(refreshCaption);
        StaleElementReferenceException lastStale = null;
        for (int attempt = 0; attempt < 3; attempt++) {
            WebElement refresh = waitForElementWithin(control, 3);
            if (refresh == null) {
                navigateToBack();
                if (waitForElementWithin(landing, 15) == null) {
                    Assert.fail("The Health Records landing page did not come back after the '"
                            + recordType + "' list. Visible: " + visibleTexts());
                }
                waitForSecond(1);
                openRecordTypeByListCaption(recordType);
                refresh = waitForElementWithin(control, 3);
            }
            if (refresh == null) {
                System.out.println("The '" + refreshCaption + "' control was not published by the re-opened '"
                        + recordType + "' list on attempt " + (attempt + 1)
                        + "; re-opening it once more for a fresh publish window");
                continue;
            }
            try {
                System.out.println("The '" + refreshCaption + "' control is published by the list's load;"
                        + " clicking it at its own bounds");
                tapCentre(refresh, HR_TAP_HOLD_MILLIS);
                return;
            } catch (StaleElementReferenceException stale) {
                // The WebView replaced the icon's node between the locate and the
                // tap (the same stale-node behaviour openRecordDetailsForRow
                // handles): the control is still the app's own, so re-locate it
                // and tap again while its window is open.
                lastStale = stale;
                System.out.println("The '" + refreshCaption + "' control's node was replaced on attempt "
                        + (attempt + 1) + "; re-locating it for the tap");
            }
        }
        Assert.fail("The list never published a tappable '" + refreshCaption + "' control within its load window"
                + (lastStale == null ? "" : " (last stale read: " + lastStale.getMessage() + ")")
                + ". Visible: " + visibleTexts());
    }

    /**
     * Clicks the record-type list's own Refresh control.
     *
     * <p>The list publishes the app-bar refresh icon as an
     * {@code android.widget.Image} whose content-desc is the app's Material icon
     * caption ("refresh outline"). It is published only during the list's own
     * load: measured on remoteemulator2 on 2026-12-14 it is present from ~0.5 s
     * to ~3.9 s after the record-type tap, never returns over the next 60 s, a
     * pull gesture does not bring it back, and re-opening the list re-creates it
     * (hr0302-probe4/5; the same window exists on the Prescriptions list). So the
     * control is located within a bounded 3 s window right after the list opens,
     * and if that window has already closed the step re-opens the list once for a
     * fresh window. No fixed sleeps, no fixed positions.</p>
     *
     * <p>Like the WebView's other captions the node is not clickable, so it is
     * tapped at its own bounds centre with the same 120 ms hold the list rows
     * need.</p>
     *
     * <p>No stand-in: when neither the list's load window nor the re-opened one
     * publishes the control, the step fails with the visible texts rather than
     * pulling to refresh or tapping a guessed spot.</p>
     */
    public void tapListRefresh(String refreshCaption, String recordType) {
        By control = refreshLocator(refreshCaption);
        for (int attempt = 0; attempt < 2; attempt++) {
            WebElement refresh = waitForElementWithin(control, 3);
            if (refresh != null) {
                System.out.println("The '" + refreshCaption + "' control is published by the list's load;"
                        + " clicking it at its own bounds");
                tapCentre(refresh, HR_TAP_HOLD_MILLIS);
                return;
            }
            if (attempt == 0) {
                System.out.println("The '" + refreshCaption + "' control is no longer published (the app"
                        + " removes it a few seconds after the list loads); re-opening '"
                        + recordType + "' for a fresh publish window");
                navigateToBack();
                waitForSecond(1);
                openRecordTypeByListCaption(recordType);
            }
        }
        Assert.fail("The list never published its '" + refreshCaption + "' control within its load window."
                + " Visible: " + visibleTexts());
    }

    /** The list's Refresh control, published as an icon caption or a button/text caption. */
    private static By refreshLocator(String caption) {
        String literal = xpathLiteral(caption);
        return By.xpath(
                "//android.widget.Image[@text=" + literal + " or @content-desc=" + literal + "]"
                        + " | //android.widget.Button[@text=" + literal + " or @content-desc=" + literal + "]"
                        + " | //android.widget.TextView[@text=" + literal + " or @content-desc=" + literal + "]");
    }

    /**
     * Expands the record whose own row publishes {@code itemCaption} /
     * {@code dateCaption}, tolerating the WebView replacing the row's nodes
     * mid-read.
     *
     * <p>Same row-bounds resolution as the merged {@link #openRecordDetails}
     * (it reuses {@link #findRecordControl}, so the tapped {@code View} is the
     * one inside that record's row) and the same 120 ms held tap and
     * {@code Hide} proof; only the retry differs. On hr0105-v1 the merged call
     * threw StaleElementReferenceException from the row's getRect while the
     * Clinician Notes list re-rendered, before the control was ever tapped, so
     * this variant catches that stale read and re-locates the row instead of
     * failing on it. The app was correct: probes hr0105-probe2/3 expanded the
     * same record on the second held tap.</p>
     */
    public void openRecordDetailsForRow(String itemCaption, String dateCaption, String viewCaption,
                                        String hideCaption) {
        By hide = By.xpath("//android.widget.TextView[@text=" + xpathLiteral(hideCaption) + "]");
        StaleElementReferenceException lastStale = null;
        for (int attempt = 0; attempt < 3; attempt++) {
            try {
                WebElement link = findRecordControl(itemCaption, dateCaption, viewCaption);
                Assert.assertNotNull(link, "The '" + viewCaption + "' control for '"
                        + itemCaption + "' was not found on the record's row");
                tapCentre(link, HR_TAP_HOLD_MILLIS);
                if (waitForElementWithin(hide, 10) != null) {
                    return;
                }
                System.out.println("The record details did not expand on attempt "
                        + (attempt + 1) + "; retrying the located tap");
            } catch (StaleElementReferenceException stale) {
                lastStale = stale;
                System.out.println("The record list replaced its nodes on attempt "
                        + (attempt + 1) + "; re-locating the record row");
            }
        }
        Assert.fail("The record details did not expand (no '" + hideCaption + "' control)"
                + (lastStale == null ? "" : " after a stale read: " + lastStale.getMessage())
                + ". Visible: " + visibleTexts());
    }

    /**
     * HP-HR-03.05 (Lab Results): verifies the list's Health Centre banner and
     * that the list publishes a record control.
     *
     * <p>The Lab Results list publishes its banner ("Lab results are uploaded by
     * your health centre ..."), its SHARE button and the record row's View
     * control, but NOT the row's own title/date texts: the screenshot shows
     * "Test GK Lab" / "20 Nov 2026" while the native tree, the app WebView
     * context (not attachable, HTTP 500) and the deep-tree settings all omit
     * them (survey hr0305-probe3, 2026-12-14). So the row is asserted by the
     * control the app does publish, and the row's own texts are reported NOT
     * COVERED rather than read by a stand-in.</p>
     */
    public boolean verifyListBannerAndRecordControl(String sourceFragment, String uploadPrefix,
                                                    String uploadSuffix, String controlCaption) {
        hrLastMissing = new ArrayList<>();
        WebElement banner = waitForElementWithin(
                By.xpath("//android.widget.TextView[contains(@text," + xpathLiteral(sourceFragment) + ")]"),
                HR_WAIT_SECONDS);
        if (!isShown(banner)) {
            hrLastMissing.add("the Health Centre upload banner");
        } else if (between(safeText(banner), uploadPrefix, uploadSuffix) == null) {
            hrLastMissing.add("the most-recent-upload date in the banner");
        }
        WebElement control = waitForElementWithin(
                By.xpath("//android.widget.TextView[@text=" + xpathLiteral(controlCaption) + "]"),
                HR_WAIT_SECONDS);
        if (!isShown(control)) {
            hrLastMissing.add("the record row's '" + controlCaption + "' control");
        }
        takeScreenshot(driver);
        if (!hrLastMissing.isEmpty()) {
            System.out.println("Health Centre banner/record control: missing " + hrLastMissing);
        }
        return hrLastMissing.isEmpty();
    }

    /**
     * HP-HR-03.06 (Recalls): verifies one published record row by its own texts
     * and by the control inside that row's bounds. The Recalls list publishes no
     * Health Centre banner, so the rows themselves are the evidence.
     */
    public boolean verifyRecordRow(String itemCaption, String dateCaption, String controlCaption) {
        hrLastMissing = new ArrayList<>();
        WebElement item = waitForElementWithin(
                By.xpath("//android.widget.TextView[@text=" + xpathLiteral(itemCaption) + "]"),
                HR_WAIT_SECONDS);
        if (!isShown(item)) {
            hrLastMissing.add("the record row '" + itemCaption + "'");
        }
        WebElement date = waitForElementWithin(
                By.xpath("//android.widget.TextView[@text=" + xpathLiteral(dateCaption) + "]"),
                HR_WAIT_SECONDS);
        if (!isShown(date)) {
            hrLastMissing.add("the record date '" + dateCaption + "'");
        }
        if (findRecordControl(itemCaption, dateCaption, controlCaption) == null) {
            hrLastMissing.add("the '" + controlCaption + "' control on the '" + itemCaption + "' row");
        }
        takeScreenshot(driver);
        if (!hrLastMissing.isEmpty()) {
            System.out.println("Record row: missing " + hrLastMissing);
        }
        return hrLastMissing.isEmpty();
    }

    // The View control that belongs to the record row, located by row bounds.
    // 8.8.1 (881home2-alexProbeA-v1, 2026-12-20 02:27): the Allergies WebView
    // re-rendered between locating the row's item/date TextViews and reading
    // their rects, so item.getRect() threw StaleElementReferenceException and
    // the scenario failed although the row and its View control were on screen.
    // Re-locate the row from the fresh tree and retry, bounded.
    private WebElement findRecordControl(String itemCaption, String dateCaption, String controlCaption) {
        By itemLocator = By.xpath("//android.widget.TextView[@text=" + xpathLiteral(itemCaption) + "]");
        By dateLocator = By.xpath("//android.widget.TextView[@text=" + xpathLiteral(dateCaption) + "]");
        By controlLocator = By.xpath("//android.widget.TextView[@text="
                + xpathLiteral(controlCaption) + "]");
        for (int attempt = 0; attempt < 3; attempt++) {
            WebElement item = waitForElementWithin(itemLocator, 10);
            WebElement date = waitForElementWithin(dateLocator, 10);
            if (item == null || date == null) {
                return null;
            }
            try {
                Rectangle itemRect = item.getRect();
                Rectangle dateRect = date.getRect();
                int top = Math.min(itemRect.getY(), dateRect.getY()) - 30;
                int bottom = Math.max(itemRect.getY() + itemRect.getHeight(),
                        dateRect.getY() + dateRect.getHeight()) + 30;
                for (WebElement control : driver.findElements(controlLocator)) {
                    try {
                        Rectangle rect = control.getRect();
                        int centreY = rect.getY() + rect.getHeight() / 2;
                        if (centreY >= top && centreY <= bottom) {
                            return control;
                        }
                    } catch (RuntimeException stale) {
                        // The WebView replaced the node; the caller re-locates.
                    }
                }
                return null;
            } catch (StaleElementReferenceException staleRow) {
                System.out.println("The record row '" + itemCaption + "' re-rendered while locating the '"
                        + controlCaption + "' control (attempt " + (attempt + 1) + "); re-locating");
                waitForSecond(1);
            }
        }
        return null;
    }

    /**
     * The app-bar control that carries a page's caption. Some builds publish the
     * caption as the node's text and others as its content-desc (observed on the
     * same screen on 2026-12-11 vs 2026-12-14), so both are matched.
     */
    private static By appBarLocator(String caption) {
        String literal = xpathLiteral(caption);
        return By.xpath("//android.widget.Button[@text=" + literal + " or @content-desc=" + literal + "]");
    }

    private WebElement waitForElementWithin(By locator, int seconds) {
        long deadline = System.currentTimeMillis() + seconds * 1000L;
        do {
            List<WebElement> found = driver.findElements(locator);
            for (WebElement element : found) {
                if (isShown(element)) {
                    return element;
                }
            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException interrupted) {
                Thread.currentThread().interrupt();
                return null;
            }
        } while (System.currentTimeMillis() < deadline);
        return null;
    }

    private boolean isShown(WebElement element) {
        if (element == null) {
            return false;
        }
        try {
            return element.isDisplayed();
        } catch (RuntimeException notPresentOrStale) {
            return false;
        }
    }

    /**
     * The record text once it is actually displayed on a record-type list.
     * Rows below the fold are published in the tree as zero-height placeholders
     * at the screen's bottom edge (e.g. the '13 Feb 2025' row at
     * [78,2363][346,2363] in 881home2-survey-presc1-home-deep.xml) and are not
     * displayed until the list is scrolled. Waits for the text to be published
     * at all, then scrolls the list down in bounded steps
     * (MAX_RECORD_LIST_SWIPES) until a matching TextView is displayed with a
     * non-zero height. Falls back to the original waitForElement so a genuinely
     * missing record still fails loudly.
     */
    private WebElement waitForRecordDisplayed(String text) {
        By locator = By.xpath("//android.widget.TextView[contains(@text," + xpathLiteral(text) + ")]");
        long appearDeadline = System.currentTimeMillis() + HR_WAIT_SECONDS * 1000L;
        while (System.currentTimeMillis() < appearDeadline) {
            if (!driver.findElements(locator).isEmpty()) {
                break;
            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException interrupted) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        for (int attempt = 0; attempt <= MAX_RECORD_LIST_SWIPES; attempt++) {
            for (WebElement element : driver.findElements(locator)) {
                try {
                    Rectangle rect = element.getRect();
                    if (element.isDisplayed() && rect.getHeight() > 0) {
                        return element;
                    }
                } catch (RuntimeException stale) {
                    // The WebView replaced the node; re-read the list.
                }
            }
            if (attempt < MAX_RECORD_LIST_SWIPES) {
                swipeUpShort();
                waitForSecond(1);
            }
        }
        return waitForElement(locator);
    }

    private String safeText(WebElement element) {
        try {
            return element.getText();
        } catch (RuntimeException notPresentOrStale) {
            return "";
        }
    }

    /**
     * W3C pointer tap at the located element's own bounds centre, with a short
     * hold; the retired JSON-Wire touch endpoint BaseScreen uses is rejected by
     * this Appium server.
     */
    private void tapCentre(WebElement element, int holdMillis) {
        Rectangle rect = element.getRect();
        int x = rect.getX() + rect.getWidth() / 2;
        int y = rect.getY() + rect.getHeight() / 2;
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1);
        tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y));
        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        if (holdMillis > 0) {
            tap.addAction(new org.openqa.selenium.interactions.Pause(finger, Duration.ofMillis(holdMillis)));
        }
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        ((RemoteWebDriver) driver).perform(Collections.singletonList(tap));
        waitForSecond(1);
    }

    /** The substring between two anchors, or null when either anchor is absent. */
    private String between(String text, String startAnchor, String endAnchor) {
        if (text == null || startAnchor == null || endAnchor == null) {
            return null;
        }
        int from = text.indexOf(startAnchor);
        if (from < 0) {
            return null;
        }
        int start = from + startAnchor.length();
        int end = text.indexOf(endAnchor, start);
        if (end <= start) {
            return null;
        }
        return text.substring(start, end).trim();
    }

    private String visibleTexts() {
        List<String> texts = new ArrayList<>();
        for (WebElement element : driver.findElements(By.xpath("//android.widget.TextView | //android.widget.Button"))) {
            try {
                String text = element.getText();
                if (text != null && !text.trim().isEmpty()) {
                    texts.add(text.trim());
                }
            } catch (RuntimeException notPresentOrStale) {
                // Ignore nodes replaced mid-read.
            }
            if (texts.size() >= 40) {
                break;
            }
        }
        return texts.toString();
    }

    private static String xpathLiteral(String value) {
        if (!value.contains("'")) {
            return "'" + value + "'";
        }
        if (!value.contains("\"")) {
            return "\"" + value + "\"";
        }
        return "concat('" + value.replace("'", "',\"'\",'") + "')";
    }
}
