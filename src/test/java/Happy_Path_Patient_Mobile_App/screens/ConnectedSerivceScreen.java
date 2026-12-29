package Happy_Path_Patient_Mobile_App.screens;

import cap.common.BaseScreen;
import Happy_Path_Patient_Mobile_App.DemoScreenContainer;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.InteractsWithApps;
import io.appium.java_client.remote.SupportsContextSwitching;
import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.net.URI;
import java.time.Duration;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;

public class ConnectedSerivceScreen extends BaseScreen {

    // ---------- Variables ----------

    private static final String NATIVE_CONTEXT = "NATIVE_APP";
    private static final String MMH_APP = "managemyhealth.co.nz";
    private static final String CHROME_APP = "com.android.chrome";
    private static final int MAX_PROVIDER_SWIPES = 18;

    private static final String NATIVE = "NATIVE_APP";
    private static final String MMH = "managemyhealth.co.nz";
    private static final String[] CHROME_FIRST_RUN_PROMPTS = {"Use without an account", "No thanks",
            "Accept all", "Got it", "Not now", "Stay signed out"};

    // The number at the end of the opened article's address; it is the same from search and from bookmarks.
    private String articleId;

    public ConnectedSerivceScreen(WebDriver driver) {
        super(driver);
    }

    // ---------- Locators ----------

    // Chrome's Android package declares this address-bar resource.
    private static final By CHROME_ADDRESS = By.id(CHROME_APP + ":id/url_bar");
    // 8.8.1 publishes the bottom Home tab as the clickable android.view.View
    // text='Home' inside tab-button-home with selected='true' on Home
    // (881home-probe1-home.xml); the Settings tab keeps the Home tab with
    // selected='false' (881home2-alexnav2-settings.xml). The 8.7.6 'home Home'
    // container stays first in the OR.
    private static final By ANDROID_HOME =
            AppiumBy.xpath("//*[@text='home Home'] | //android.view.View[@resource-id='tab-button-home']"
                    + "/android.view.View[@text='Home' and @selected='true']");
    private static final By ANDROID_CONNECTED_SERVICES_TILE =
            AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.TextView\").text(\"Connected Services\")");
    // The Connected Services page renders one "GO TO WEBSITE" action per
    // provider card. The page's top-bar back button is a WebView node that
    // Appium's native reflection does not expose, so the card actions are the
    // reliable signal that the page has loaded.
    private static final By ANDROID_WEBSITE_ACTION_TEXT =
            By.xpath("//android.widget.TextView[@text='GO TO WEBSITE']");
    private static final By CARDS = By.cssSelector("ion-card.card-css ion-card-title.title-text");
    // The mobile APK renders the website action as a div.gotoWebsite in each linked card.
    private static final By WEBSITE_ACTION = By.cssSelector(".gotoWebsite");
    private static final By REFERRAL_FORM = By.cssSelector("app-referral-form form");
    private static final By FIRST_NAME = By.cssSelector("app-referral-form input[formcontrolname='firstName']");
    private static final By LAST_NAME = By.cssSelector("app-referral-form input[formcontrolname='lastName']");
    private static final By PHONE = By.cssSelector("app-referral-form input[formcontrolname='phoneNumber']");
    private static final By EMAIL = By.cssSelector("app-referral-form input[formcontrolname='email']");
    private static final By COMMENTS =
            By.cssSelector("app-referral-form ion-textarea[formcontrolname='message'] textarea");
    private static final By CONSENT = By.cssSelector("app-referral-form form ion-checkbox");
    private static final By SUBMIT =
            By.xpath("//app-referral-form//ion-button[normalize-space(.)='Submit']");
    private static final By SUBMISSION_ALERT = By.cssSelector("ion-alert");
    private static final By ALERT_OK = By.xpath("//ion-alert//button[normalize-space(.)='OK']");
    // Seek My Health in Chrome, read from the phone's screen, so no Chromedriver is needed.
    private static final By SEEK_SEARCH = By.xpath("//android.widget.EditText[@resource-id='myInput']");
    private static final By SEEK_SEARCH_BUTTON =
            By.xpath("(//android.widget.EditText[@resource-id='myInput']/following::android.widget.Button)[1]");
    // Signed in, the header has a profile button and a sign-out button; signed out it has JOIN and LOGIN.
    private static final By SEEK_ACCOUNT_BUTTONS =
            By.xpath("//android.webkit.WebView//android.widget.Button[@text='Manage My Health']");
    private static final By SEEK_LOGIN = By.xpath("//android.webkit.WebView//android.widget.Button[contains(@text,'LOGIN')]");
    private static final By SEEK_MENU = By.xpath("(//android.webkit.WebView//android.widget.Button)[1]");
    private static final By SEEK_BOOKMARKS = By.xpath("//android.widget.TextView[@text='My Bookmarks']");
    private static final By SEEK_BOOKMARKS_LOADED = By.xpath("//android.widget.Button[@text='bookmark-icon-filled']"
            + " | //android.widget.TextView[@text='Your bookmark list is empty']");
    private static final By SEEK_DECLINE_COOKIES = By.xpath("//android.widget.Button[@text='Decline']");
    // Opens by itself some seconds after an article does and covers the page.
    private static final By SEEK_FEEDBACK = By.xpath("//android.widget.TextView[@text='Was this article useful?']");
    private static final By SEEK_FEEDBACK_CLOSE = By.xpath("//android.widget.Button[@text='\u2715']");
    private static final By ARTICLE_PRINT = By.xpath("//android.widget.TextView[@text='Print']");
    private static final By ARTICLE_BOOKMARK = By.xpath("//android.widget.TextView[normalize-space(@text)='Bookmark']");
    private static final By ARTICLE_BOOKMARKED = By.xpath("//android.widget.TextView[normalize-space(@text)='Bookmarked']");
    private static final By PRINT_FIRST_PAGE =
            By.xpath("//*[starts-with(@content-desc,'Page 1 of') or starts-with(@text,'Page 1 of')]");

    private static final By ENCLOSING_CARD = By.xpath("ancestor::ion-card[1]");
    private static final By DATE_OF_BIRTH_TEXT =
            AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Date of Birth\")");
    private static final String strUiTextLocator =
            "new UiSelector().text(\"<<TEXT>>\")";
    private static final String strCardActionLocator =
            "//android.widget.TextView[@text=\"<<PROVIDER>>\"]/ancestor::android.view.View"
                    + "[.//android.widget.TextView[@text='<<CAPTION>>']][1]"
                    + "[count(.//android.widget.TextView[@text='<<CAPTION>>'])=1]"
                    + "/descendant::android.widget.TextView[@text='<<CAPTION>>']";
    private static final String strTileNewBadgeLocator =
            "//android.widget.TextView[normalize-space(@text)=<<TILE>>]/parent::*/descendant::android.widget.TextView"
                    + "[translate(normalize-space(@text),'NEW','new')='new']";
    private static final String strSeekTextLocator =
            "//android.webkit.WebView//android.widget.TextView[normalize-space(@text)=<<TEXT>>]";
    private static final String strSeekLinkLocator =
            "//android.webkit.WebView//*[@clickable='true' and normalize-space(@content-desc)=<<TEXT>>]";
    private static final String strAnyTextLocator =
            "//*[@text=<<TEXT>>]";

    // ---------- Functions ----------

    public void verifyAuthenticatedHome() {
        if (driver instanceof AndroidDriver) {
            waitForElement(ANDROID_HOME);
            waitForElement(ANDROID_CONNECTED_SERVICES_TILE);
        } else {
            Assert.assertTrue(DemoScreenContainer.homeScreen.verifyMMHHomeScreeniOS(), "Authenticated Home is not visible");
        }
    }

    public void openConnectedServicesFromHome() {
        if (driver instanceof AndroidDriver) {
            Assert.assertTrue(click(ANDROID_CONNECTED_SERVICES_TILE), "Could not open Connected Services");
        } else {
            DemoScreenContainer.homeScreen.tapOptionsInHomeScreeniOS("Connected Services");
        }
    }

    public void verifySingleProviderWebsite(String provider, String expectedWebsite) {
        if (!(driver instanceof AndroidDriver)) {
            verifyProviderWebsite(provider, expectedWebsite);
            return;
        }

        verifyAndroidProvider(provider, expectedWebsite, false);
    }

    private void verifyAndroidProvider(String provider, String expectedWebsite, boolean returnToApp) {
        URI expected = parseWebsite(expectedWebsite);
        Assert.assertNotNull(expected, "No confirmed expected website configured for " + provider);
        waitForAndroidCards();
        WebElement action = findAndroidCardAction(provider, "GO TO WEBSITE");
        try {
            Assert.assertTrue(click(action), "Could not tap " + provider + "'s Go to Website action");
            verifyAndroidBrowserWebsite(expected);
        } finally {
            if (returnToApp) {
                ((AndroidDriver) driver).activateApp(MMH_APP);
            }
        }
    }

    private void drag(int fromY, int toY) {
        int x = driver.manage().window().getSize().getWidth() / 5;
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence move = new Sequence(finger, 1)
                .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, fromY))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), x, toY))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        ((RemoteWebDriver) driver).perform(List.of(move));
    }

    private WebElement findAndroidCardAction(String provider, String caption) {
        // Resolve the action in a single root XPath. A second element-relative
        // lookup can include a neighboring WebView card in the native snapshot.
        By actionLocator = By.xpath(strCardActionLocator.replace("<<PROVIDER>>", provider)
                .replace("<<CAPTION>>", caption));
        for (int swipe = 0; swipe <= 2 * MAX_PROVIDER_SWIPES; swipe++) {
            List<WebElement> visibleActions = driver.findElements(actionLocator).stream()
                    .filter(element -> element.isDisplayed() && element.getRect().getHeight() > 0)
                    .collect(java.util.stream.Collectors.toList());
            Assert.assertTrue(visibleActions.size() <= 1, "Multiple visible website actions for " + provider);
            if (!visibleActions.isEmpty()) {
                // A button cut off by the header or the bottom edge does not take the tap.
                int height = driver.manage().window().getSize().getHeight();
                Rectangle button = visibleActions.get(0).getRect();
                if (button.getY() < height * 0.13 || button.getY() + button.getHeight() > height * 0.9) {
                    drag(height / 2, height / 2 + (button.getY() < height / 2 ? height / 5 : -height / 5));
                    waitForSecond(1);
                    return waitForElement(actionLocator);
                }
                return visibleActions.get(0);
            }
            if (swipe < MAX_PROVIDER_SWIPES) {
                swipeUpShort();
            } else if (swipe < 2 * MAX_PROVIDER_SWIPES) {
                swipeDown();
            }
        }
        throw new AssertionError(provider + "'s " + caption + " action was not visible after scrolling Connected Services");
    }

    public void openGetInTouch(String provider) {
        if (driver instanceof AndroidDriver) {
            Assert.assertTrue(click(findAndroidCardAction(provider, "GET IN TOUCH")),
                    "Could not open Get in touch for " + provider);
            return;
        }
        SupportsContextSwitching contexts = (SupportsContextSwitching) driver;
        try {
            contexts.context(findAppWebview(contexts));
            WebElement action = wait.until(ignored -> driver.findElements(CARDS).stream()
                    .filter(title -> provider.equalsIgnoreCase(title.getDomProperty("textContent").trim()))
                    .flatMap(title -> title.findElement(ENCLOSING_CARD)
                            .findElements(WEBSITE_ACTION).stream())
                    .filter(element -> "GET IN TOUCH".equalsIgnoreCase(element.getDomProperty("textContent").trim()))
                    .findFirst().orElse(null));
            scrollIntoView(action);
            waitForElementClickable(action).click();
        } finally {
            contexts.context(NATIVE_CONTEXT);
        }
    }

    public void verifyReferralPrefill(String expectedEmail) {
        inReferralWebview(() -> {
            waitForElement(REFERRAL_FORM);
            wait.until(ignored -> hasInputValue(FIRST_NAME) && hasInputValue(LAST_NAME)
                    && waitForElement(PHONE).getDomProperty("value").replaceAll("[^0-9]", "").length() >= 7
                    && expectedEmail.equalsIgnoreCase(waitForElement(EMAIL).getDomProperty("value").trim()));
        });
    }

    public void completeReferral(String comments) {
        inReferralWebview(() -> {
            WebElement message = waitForElement(COMMENTS);
            scrollIntoView(message);
            Assert.assertTrue(enterValue(message, comments), "Could not enter referral comments");
            WebElement consent = waitForElement(CONSENT);
            scrollIntoView(consent);
            if (!Boolean.parseBoolean(consent.getDomProperty("checked"))) {
                waitForElementClickable(consent).click();
            }
            wait.until(ignored -> Boolean.parseBoolean(waitForElement(CONSENT).getDomProperty("checked")));
        });
    }

    public void submitReferral() {
        inReferralWebview(() -> {
            WebElement submit = wait.until(ExpectedConditions.elementToBeClickable(SUBMIT));
            scrollIntoView(submit);
            submit.click();
        });
    }

    public void verifyReferralSuccess(String expectedMessage) {
        inReferralWebview(() -> {
            wait.until(ExpectedConditions.textToBePresentInElementLocated(SUBMISSION_ALERT, expectedMessage));
            wait.until(ExpectedConditions.elementToBeClickable(ALERT_OK)).click();
        });
    }

    public void verifyExternalContactWebsite(String expectedWebsite) {
        verifyExternalWebsite(expectedWebsite, null);
    }

    public void verifyExternalWebsite(String expectedWebsite, By content) {
        URI expected = parseWebsite(expectedWebsite);
        Assert.assertNotNull(expected, "No confirmed website configured");
        if (driver instanceof AndroidDriver) {
            verifyAndroidBrowserWebsite(expected);
            if (content != null) {
                wait.until(ExpectedConditions.visibilityOfElementLocated(content));
            }
        } else {
            SupportsContextSwitching contexts = (SupportsContextSwitching) driver;
            try {
                String safari = wait.until(ignored -> contexts.getContextHandles().stream()
                        .filter(context -> context.toLowerCase(Locale.ROOT).contains("safari"))
                        .findFirst().orElse(null));
                contexts.context(safari);
                wait.until(ignored -> matchesWebsite(expected, driver.getCurrentUrl()));
                if (content != null) {
                    wait.until(ExpectedConditions.visibilityOfElementLocated(content));
                }
            } finally {
                contexts.context(NATIVE_CONTEXT);
            }
        }
    }

    private void inReferralWebview(Runnable operation) {
        SupportsContextSwitching contexts = (SupportsContextSwitching) driver;
        try {
            contexts.context(findAppWebview(contexts));
            operation.run();
        } finally {
            contexts.context(NATIVE_CONTEXT);
        }
    }

    private boolean hasInputValue(By field) {
        String value = waitForElement(field).getDomProperty("value");
        return value != null && !value.trim().isEmpty();
    }

    private void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
    }

    public void verifyConnectedServicesPage() {
        if (driver instanceof AndroidDriver) {
            waitForAndroidCards();
            return;
        }
        SupportsContextSwitching contexts = (SupportsContextSwitching) driver;
        try {
            contexts.context(findAppWebview(contexts));
            waitForElement(CARDS);
        } finally {
            contexts.context(NATIVE_CONTEXT);
        }
    }

    private void waitForAndroidCards() {
        wait.until(ignored -> driver.findElements(ANDROID_WEBSITE_ACTION_TEXT).stream()
                .anyMatch(action -> action.isDisplayed() && action.getRect().getHeight() > 0));
    }

    public void verifyProviderWebsite(String provider, String expectedWebsite) {
        if (driver instanceof AndroidDriver) {
            verifyAndroidProvider(provider, expectedWebsite, true);
            return;
        }
        URI expected = parseWebsite(expectedWebsite);
        Assert.assertNotNull(expected, "No confirmed expected website configured for " + provider);

        SupportsContextSwitching contexts = (SupportsContextSwitching) driver;
        String appWebview = findAppWebview(contexts);
        Set<String> appContexts = contexts.getContextHandles();
        boolean websiteRequested = false;
        try {
            contexts.context(appWebview);
            waitForElement(CARDS);
            WebElement websiteAction = wait.until(ignored -> driver.findElements(CARDS).stream()
                    .filter(title -> provider.equalsIgnoreCase(title.getDomProperty("textContent").trim()))
                    .flatMap(title -> title.findElement(ENCLOSING_CARD)
                            .findElements(WEBSITE_ACTION).stream())
                    .filter(action -> "go to website".equalsIgnoreCase(action.getDomProperty("textContent").trim()))
                    .findFirst().orElse(null));

            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", websiteAction);
            waitForElementClickable(websiteAction).click();
            websiteRequested = true;
            contexts.context(NATIVE_CONTEXT);

            // XCUITest must expose Safari webviews (includeSafariInWebviews).
            String browserContext = wait.until(ignored -> contexts.getContextHandles().stream()
                    .filter(context -> context.startsWith("WEBVIEW") && !appContexts.contains(context))
                    .findFirst().orElse(null));
            contexts.context(browserContext);
            wait.until(ignored -> matchesWebsite(expected, driver.getCurrentUrl()));
        } finally {
            contexts.context(NATIVE_CONTEXT);
            if (websiteRequested) {
                ((InteractsWithApps) driver).activateApp(MMH_APP);
            }
        }
    }

    private void verifyAndroidBrowserWebsite(URI expected) {
        AndroidDriver android = (AndroidDriver) driver;
        wait.until(ignored -> CHROME_APP.equals(android.getCurrentPackage()));
        AtomicReference<String> observed = new AtomicReference<>("no address exposed");
        int[] polls = {0};
        new WebDriverWait(driver, Duration.ofSeconds(45))
                .withMessage(() -> "Expected " + expected.getHost() + expected.getPath() + "; Chrome showed " + observed.get())
                .until(ignored -> {
                    if (++polls[0] % 20 == 0 && chromeAddress() == null) {
                        refreshChromeContent();
                    }
                    return driver.findElements(CHROME_ADDRESS).stream().anyMatch(address -> {
                        String value = address.getText();
                        URI parsed = parseWebsite(value);
                        if (parsed != null) {
                            observed.set(parsed.getHost() + parsed.getPath());
                        }
                        return matchesWebsite(expected, value);
                    });
                });
    }

    private String findAppWebview(SupportsContextSwitching contexts) {
        return wait.until(ignored -> contexts.getContextHandles().stream()
                .filter(context -> context.startsWith("WEBVIEW"))
                .filter(context -> !context.contains(CHROME_APP))
                .findFirst().orElse(null));
    }

    private boolean matchesWebsite(URI expected, String address) {
        URI actual = parseWebsite(address);
        if (actual == null || !normalizedHost(expected).equals(normalizedHost(actual))) {
            return false;
        }
        String expectedPath = expected.getPath().replaceFirst("/$", "");
        String actualPath = actual.getPath().replaceFirst("/$", "");
        return actualPath.equals(expectedPath) || actualPath.startsWith(expectedPath + "/");
    }

    private static String normalizedHost(URI url) {
        return url.getHost().toLowerCase(Locale.ROOT).replaceFirst("^www\\.", "");
    }

    private static URI parseWebsite(String address) {
        if (address == null || address.trim().isEmpty() || address.startsWith("&")) {
            return null;
        }
        try {
            String value = address.trim();
            URI url = URI.create(value.contains("://") ? value : "https://" + value);
            return url.getHost() != null && "https".equalsIgnoreCase(url.getScheme()) ? url : null;
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    /*
     * Seek My Health and MedicAlert (Connected Services feature)
    
     */

    public void verifySeekTile(String tile, List<String> baseline) {
        verifyAuthenticatedHome();
        Assert.assertTrue(baseline.contains(tile), "The dashboard baseline is missing the Seek My Health tile");
        if (driver instanceof AndroidDriver) {
            Rectangle previous = null;
            for (String label : baseline) {
                Rectangle current = waitForElement(androidLabel(label)).getRect();
                if (previous != null) {
                    boolean nextRow = current.getY() > previous.getY() + previous.getHeight();
                    boolean sameRow = Math.abs(current.getY() - previous.getY()) <= previous.getHeight();
                    Assert.assertTrue(nextRow || sameRow && current.getX() > previous.getX(),
                            "Android Home tile order changed at " + label);
                }
                previous = current;
            }
            By badge = By.xpath(strTileNewBadgeLocator.replace("<<TILE>>", xpathText(tile)));
            Assert.assertTrue(driver.findElements(badge).stream().noneMatch(WebElement::isDisplayed),
                    "Seek My Health still has a New badge");
        } else {
            throw new UnsupportedOperationException("The Seek My Health dashboard layout needs an iOS accessibility baseline");
        }
    }

    public void openDashboardTile(String tile) {
        if (driver instanceof AndroidDriver) {
            Assert.assertTrue(click(androidLabel(tile)), "Could not open the dashboard tile " + tile);
        } else {
            DemoScreenContainer.homeScreen.tapOptionsInHomeScreeniOS(tile);
        }
    }

    public void verifySeekSession(String expectedSite) {
        Assert.assertTrue(driver instanceof AndroidDriver, "Seek My Health is verified on Android only");
        wait.until(ignored -> CHROME_APP.equals(((AndroidDriver) driver).getCurrentPackage()));
        dismissChromePrompts();
        new WebDriverWait(driver, Duration.ofSeconds(60)).withMessage("Chrome did not open " + hostOf(expectedSite))
                .until(ignored -> sameHost(expectedSite, chromeAddress()));
        seekElement(SEEK_SEARCH);
        new WebDriverWait(driver, Duration.ofSeconds(30)).withMessage("Seek My Health is not signed in")
                .until(ignored -> shown(SEEK_ACCOUNT_BUTTONS).size() >= 2);
        Assert.assertTrue(shown(SEEK_LOGIN).isEmpty(), "Seek My Health displayed a second login");
    }

    public void searchAndOpenArticle(String expectedSite, String search, String title) {
        tapOnSeek(SEEK_SEARCH);
        WebElement input = seekElement(SEEK_SEARCH);
        input.clear();
        input.sendKeys(search);
        wait.until(ignored -> shown(SEEK_SEARCH).stream().anyMatch(field -> search.equals(field.getText())));
        tapOnSeek(SEEK_SEARCH_BUTTON);
        tapOnSeek(seekText(title));
        articleId = openedArticleId(expectedSite, title);
    }

    public void bookmarkAndPrint(String expectedSite, String title) {
        openBookmarks();
        boolean bookmarked = !shown(seekText(title)).isEmpty();
        driver.navigate().back();
        Assert.assertEquals(openedArticleId(expectedSite, title), articleId, "Going back opened a different article");
        if (!bookmarked && shown(ARTICLE_BOOKMARKED).isEmpty()) {
            tapOnSeek(ARTICLE_BOOKMARK);
        }
        tapOnSeek(ARTICLE_PRINT);
        verifyAndroidPrintPreview();
    }

    public void reopenBookmarkedArticle(String expectedSite, String title) {
        Assert.assertNotNull(articleId, "The article must be opened before checking My Bookmarks");
        openBookmarks();
        tapOnSeek(seekText(title));
        Assert.assertEquals(openedArticleId(expectedSite, title), articleId, "My Bookmarks opened a different article");
    }

    public void openSharedArticle(String expectedSite, URI url, String title) {
        Assert.assertTrue(sameOrigin(expectedSite, url.toString()), "Shared link is outside Seek My Health");
        driver.get(url.toString());
        openedArticleId(expectedSite, title);
        Assert.assertTrue(shown(SEEK_LOGIN).isEmpty(), "The shared article requires a separate browser login");
    }

    public void returnToMmh(String expectedSite) {
        wait.until(ignored -> sameHost(expectedSite, chromeAddress()));
        tapOnSeek(seekLink("Manage My Health"));
        verifyAuthenticatedHome();
    }

    /**
     * HP-CS-03.04 (redirection-only, user decision 2026-12-08): follow the Seek
     * My Health return link and confirm the browser lands on the configured MMH
     * destination host. The MMH portal shows its own sign-in page, so the
     * authenticated Home state is not asserted here.
     */
    public void followReturnLink(String expectedSite, String linkText, String destination) {
        Assert.assertTrue(driver instanceof AndroidDriver,
                "The Seek My Health return link is verified on Android only");
        String target = requireHttpsUrl(destination, "Configure the Seek My Health return destination");
        Assert.assertTrue(sameHost(expectedSite, chromeAddress()), "Chrome is not on Seek My Health");
        tapOnSeek(seekLink(linkText));
        String observed = awaitChromeAddress(target);
        System.out.println("Seek My Health return destination >>> :: " + observed);
    }

    public void openMedicAlertJoin(String expectedSite) {
        Assert.assertTrue(driver instanceof AndroidDriver, "The MedicAlert join control is verified on Android only");
        Assert.assertTrue(click(androidLabel("JOIN NOW")), "Could not open MedicAlert Join Now");
        withWebSession(expectedSite, () -> Assert.assertTrue(sameOrigin(expectedSite, driver.getCurrentUrl()),
                "MedicAlert did not open its enrolment site"));
    }

    public void submitTestEnrolment(String expectedSite, String testSite, String form, Function<String, String> fixture) {
        requireMedicAlertTestFixture();
        Assert.assertFalse(sameOrigin(expectedSite, testSite), "A separate approved MedicAlert test origin is required");
        Assert.assertTrue(sameOrigin(testSite, testSite), "The approved MedicAlert test URL must use HTTPS");
        withWebSession(testSite, () -> {
            submitConfiguredForm(new JSONObject(form), fixture);
        });
    }

    public void openLegacyActivation() {
        Assert.assertTrue(driver instanceof AndroidDriver, "The MedicAlert profile entry is verified on Android only");
        Assert.assertTrue(click(androidLabel("CONNECT MEDICALERT")), "Could not open the MedicAlert profile form");
        By currentMembershipForm = DATE_OF_BIRTH_TEXT;
        if (verifyElement(currentMembershipForm)) {
            throw new UnsupportedOperationException("This APK uses Membership ID and Date of Birth, "
                    + "so it cannot execute the checklist's email and activation-code flow");
        }
    }

    public void activateAndPrintTestProfile(String site, String form, Function<String, String> fixture) {
        requireMedicAlertTestFixture();
        JSONObject profile = new JSONObject(form);
        withWebSession(site, () -> {
            submitConfiguredForm(profile, fixture);
            JSONArray tabs = profile.getJSONArray("emergencyTabs");
            Assert.assertTrue(tabs.length() > 0, "Configure the expected emergency tabs for the test profile");
            for (int i = 0; i < tabs.length(); i++) {
                JSONObject tab = tabs.getJSONObject(i);
                wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(tab.getString("control")))).click();
                waitForElement(By.cssSelector(tab.getString("panel")));
            }
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(profile.getString("print")))).click();
        });
        verifyAndroidPrintPreview();
    }

    private void submitConfiguredForm(JSONObject form, Function<String, String> fixture) {
        JSONArray fields = form.getJSONArray("fields");
        Assert.assertTrue(fields.length() > 0, "Configure the approved MedicAlert test form fields");
        for (int i = 0; i < fields.length(); i++) {
            JSONObject field = fields.getJSONObject(i);
            WebElement input = waitForElement(By.cssSelector(field.getString("selector")));
            String value = fixture.apply(field.getString("key"));
            try {
                switch (field.optString("kind", "text")) {
                    case "select":
                        new Select(input).selectByVisibleText(value);
                        break;
                    case "checkbox":
                        if (Boolean.parseBoolean(value) != input.isSelected()) {
                            input.click();
                        }
                        break;
                    case "text":
                        input.clear();
                        input.sendKeys(value);
                        break;
                    default:
                        throw new IllegalArgumentException("Unsupported form field type");
                }
            } catch (RuntimeException e) {
                throw new IllegalStateException("Could not populate test form field " + field.getString("key"));
            }
        }
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(form.getString("submit")))).click();
        waitForElement(By.cssSelector(form.getString("success")));
    }

    private void openBookmarks() {
        tapOnSeek(SEEK_MENU);
        tapOnSeek(SEEK_BOOKMARKS);
        seekElement(SEEK_BOOKMARKS_LOADED);
    }

    private static By seekText(String text) {
        return By.xpath(strSeekTextLocator.replace("<<TEXT>>", xpathText(text)));
    }

    private static By seekLink(String label) {
        return By.xpath(strSeekLinkLocator.replace("<<TEXT>>", xpathText(label)));
    }

    /**
     * Waits for the article page and returns the number at the end of its address.
     * The feedback popup is closed here: opened later it hides behind the menu, and
     * a print preview made while it is open shows only the popup.
     */
    private String openedArticleId(String expectedSite, String title) {
        String id = new WebDriverWait(driver, Duration.ofSeconds(40))
                .withMessage(() -> "Chrome did not open an article; it shows " + chromeAddress())
                .until(ignored -> {
                    String address = asHttpsUrl(chromeAddress());
                    if (address == null || !sameHost(expectedSite, address)) {
                        return null;
                    }
                    String number = null;
                    for (String part : URI.create(address.split("\\?")[0]).getPath().split("/")) {
                        number = part.matches("\\d+") ? part : number;
                    }
                    return number;
                });
        seekElement(seekText(title));
        waitAndCloseFeedback();
        return id;
    }

    /**
     * The first match on the Seek My Health page once it has stopped moving (the
     * menu slides in). The cookie banner and the feedback popup are closed when
     * they are in the way.
     */
    private WebElement seekElement(By locator) {
        AtomicReference<Rectangle> last = new AtomicReference<>();
        int[] misses = {0};
        return new WebDriverWait(driver, Duration.ofSeconds(60), Duration.ofMillis(700))
                .ignoring(StaleElementReferenceException.class)
                .withMessage("Seek My Health did not show " + locator)
                .until(ignored -> {
                    if (tapIfShown(SEEK_DECLINE_COOKIES) || closeFeedback()) {
                        last.set(null);
                        return null;
                    }
                    List<WebElement> matches = shown(locator);
                    if (!matches.isEmpty()) {
                        Rectangle now = matches.get(0).getRect();
                        return now.equals(last.getAndSet(now)) ? matches.get(0) : null;
                    }
                    last.set(null);
                    if (++misses[0] % 8 == 0) {
                        refreshChromeContent();
                    }
                    return null;
                });
    }

    /**
     * Chrome can keep publishing the previous page or nothing at all; leaving it
     * and coming back makes it publish the page again.
     */
    private void refreshChromeContent() {
        ((AndroidDriver) driver).activateApp(MMH_APP);
        ((AndroidDriver) driver).activateApp(CHROME_APP);
    }

    private void tapOnSeek(By locator) {
        try {
            seekElement(locator).click();
        } catch (StaleElementReferenceException redrawn) {
            // The page redrew the element between finding and tapping it.
            seekElement(locator).click();
        }
    }

    private void waitAndCloseFeedback() {
        for (int second = 0; second < 20; second++) {
            if (closeFeedback()) {
                return;
            }
            waitForSecond(1);
        }
    }

    private boolean closeFeedback() {
        return !shown(SEEK_FEEDBACK).isEmpty() && tapIfShown(SEEK_FEEDBACK_CLOSE) && shown(SEEK_FEEDBACK).isEmpty();
    }

    private boolean tapIfShown(By locator) {
        List<WebElement> matches = shown(locator);
        if (matches.isEmpty()) {
            return false;
        }
        try {
            matches.get(0).click();
        } catch (StaleElementReferenceException gone) {
            return false;
        }
        waitForSecond(1);
        return true;
    }

    private List<WebElement> shown(By locator) {
        try {
            return driver.findElements(locator).stream()
                    .filter(element -> element.isDisplayed() && element.getRect().getHeight() > 0)
                    .collect(java.util.stream.Collectors.toList());
        } catch (StaleElementReferenceException redrawn) {
            return List.of();
        }
    }

    private String chromeAddress() {
        return driver.findElements(CHROME_ADDRESS).stream().map(WebElement::getText)
                .filter(text -> text != null && !text.trim().isEmpty()).findFirst().orElse(null);
    }

    private void verifyAndroidPrintPreview() {
        Assert.assertTrue(driver instanceof AndroidDriver, "The PDF print preview is verified on Android only");
        AndroidDriver android = (AndroidDriver) driver;
        wait.until(ignored -> "com.android.printspooler".equals(android.getCurrentPackage()));
        waitForElement(PRINT_FIRST_PAGE);
        driver.navigate().back();
    }

    /**
     * Chrome on a freshly booted emulator shows first-run prompts ("Use without
     * an account", "No thanks", possibly "Accept all") that hide the page. They
     * are native Chrome views, so they are dismissed from the native context and
     * never fail the scenario when they are absent.
     */
    public void dismissChromePrompts() {
        if (!(driver instanceof AndroidDriver)) {
            return;
        }
        AndroidDriver android = (AndroidDriver) driver;
        for (int round = 0; round < 3; round++) {
            if (!CHROME_APP.equals(android.getCurrentPackage())) {
                return;
            }
            boolean dismissed = false;
            for (String label : CHROME_FIRST_RUN_PROMPTS) {
                for (WebElement prompt : driver.findElements(By.xpath(strAnyTextLocator.replace("<<TEXT>>", xpathText(label))))) {
                    if (!prompt.isDisplayed()) {
                        continue;
                    }
                    try {
                        prompt.click();
                        System.out.println("Dismissed the Chrome first-run prompt " + label);
                        dismissed = true;
                    } catch (RuntimeException e) {
                        System.out.println("Chrome first-run prompt not clickable yet: " + label);
                    }
                    break;
                }
                if (dismissed) {
                    break;
                }
            }
            if (!dismissed && round > 0) {
                return;
            }
            waitForSecond(dismissed ? 1 : 2);
        }
    }

    private String awaitChromeAddress(String destination) {
        AndroidDriver android = (AndroidDriver) driver;
        AtomicReference<String> observed = new AtomicReference<>("no address exposed");
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .withMessage(() -> "Expected the browser to navigate to the MMH destination "
                        + hostOf(destination) + "; Chrome showed " + observed.get())
                .until(ignored -> {
                    if (!CHROME_APP.equals(android.getCurrentPackage())) {
                        return false;
                    }
                    for (WebElement address : driver.findElements(CHROME_ADDRESS)) {
                        String value = address.getText();
                        if (value != null && !value.trim().isEmpty()) {
                            observed.set(value.trim());
                        }
                        if (sameHost(destination, value)) {
                            return true;
                        }
                    }
                    return false;
                });
        return observed.get();
    }

    private void withWebSession(String site, Runnable action) {
        SupportsContextSwitching contexts = (SupportsContextSwitching) driver;
        try {
            new WebDriverWait(driver, Duration.ofSeconds(30))
                    .withMessage("The approved MedicAlert site was not found in the app WebView. Use the native app profile "
                            + "without a Chrome-only device socket and configure the approved test route.")
                    .until(ignored -> {
                for (String handle : contexts.getContextHandles()) {
                    String name = handle.toLowerCase(Locale.ROOT);
                    boolean external = name.contains("chrome") || name.contains("chromium") || name.contains("safari");
                    if (external || !name.startsWith("webview")) {
                        continue;
                    }
                    contexts.context(handle);
                    if (sameOrigin(site, driver.getCurrentUrl())) {
                        return true;
                    }
                    for (String tab : driver.getWindowHandles()) {
                        driver.switchTo().window(tab);
                        if (sameOrigin(site, driver.getCurrentUrl())) {
                            return true;
                        }
                    }
                    contexts.context(NATIVE);
                }
                return false;
            });
            action.run();
        } finally {
            contexts.context(NATIVE);
        }
    }

    private static void requireMedicAlertTestFixture() {
        Assert.assertTrue("UAT".equalsIgnoreCase(System.getProperty("env"))
                        && Boolean.getBoolean("connectedServices.useMedicAlertTestProfile"),
                "MedicAlert submissions require an approved isolated UAT profile and explicit test opt-in");
    }

    private static By androidLabel(String label) {
        return AppiumBy.androidUIAutomator(strUiTextLocator.replace("<<TEXT>>",
                label.replace("\\", "\\\\").replace("\"", "\\\"")));
    }

    private static String xpathText(String text) {
        if (!text.contains("'")) {
            return "'" + text + "'";
        }
        Assert.assertFalse(text.contains("\""), "Use a label without mixed quote characters");
        return "\"" + text + "\"";
    }

    private static String requireHttpsUrl(String address, String message) {
        String value = address == null ? "" : address.trim();
        Assert.assertFalse(value.isEmpty() || value.startsWith("&"), message + ": got " + address);
        URI url = URI.create(value.contains("://") ? value : "https://" + value);
        Assert.assertTrue("https".equalsIgnoreCase(url.getScheme()) && url.getHost() != null,
                message + ": " + value + " is not an https URL");
        return value;
    }

    private static String asHttpsUrl(String address) {
        if (address == null) {
            return null;
        }
        String value = address.trim();
        if (value.isEmpty()) {
            return null;
        }
        return value.contains("://") ? value : "https://" + value;
    }

    /** Host-only match, used for the redirection-only return check. */
    private static boolean sameHost(String expected, String actual) {
        String expectedHost = hostOf(expected);
        String actualHost = hostOf(actual);
        return expectedHost != null && actualHost != null
                && expectedHost.equalsIgnoreCase(actualHost);
    }

    private static String hostOf(String address) {
        String value = asHttpsUrl(address);
        if (value == null) {
            return null;
        }
        try {
            String host = URI.create(value).getHost();
            return host == null ? null : host.toLowerCase(Locale.ROOT).replaceFirst("^www\\.", "");
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    private static boolean sameOrigin(String expected, String actual) {
        try {
            URI a = URI.create(expected);
            URI b = URI.create(actual);
            return "https".equalsIgnoreCase(a.getScheme()) && "https".equalsIgnoreCase(b.getScheme())
                    && a.getHost() != null && a.getHost().equalsIgnoreCase(b.getHost())
                    && a.getPort() == b.getPort() && b.getUserInfo() == null;
        } catch (IllegalArgumentException | NullPointerException e) {
            return false;
        }
    }
}
