package Happy_Path_Patient_Mobile_App.screens;

import cap.common.BaseScreen;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.InteractsWithApps;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.SupportsContextSwitching;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.net.URI;
import java.time.Duration;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

public class ConnectedSerivceScreen extends BaseScreen {
    private static final String NATIVE_CONTEXT = "NATIVE_APP";
    private static final String MMH_APP = "managemyhealth.co.nz";
    private static final String CHROME_APP = "com.android.chrome";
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
    private static final int MAX_PROVIDER_SWIPES = 18;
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

    public ConnectedSerivceScreen(WebDriver driver) {
        super(driver);
    }

    public void verifyAuthenticatedHome() {
        if (driver instanceof AndroidDriver) {
            waitForElement(ANDROID_HOME);
            waitForElement(ANDROID_CONNECTED_SERVICES_TILE);
        } else {
            Assert.assertTrue(new HomeScreen(driver).verifyMMHHomeScreeniOS(), "Authenticated Home is not visible");
        }
    }

    public void openConnectedServicesFromHome() {
        if (driver instanceof AndroidDriver) {
            Assert.assertTrue(click(ANDROID_CONNECTED_SERVICES_TILE), "Could not open Connected Services");
        } else {
            new HomeScreen(driver).tapOptionsInHomeScreeniOS("Connected Services");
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

    private WebElement findAndroidCardAction(String provider, String caption) {
        String action = "android.widget.TextView[@text='" + caption + "']";
        // Resolve the action in a single root XPath. A second element-relative
        // lookup can include a neighboring WebView card in the native snapshot.
        By actionLocator = By.xpath("//android.widget.TextView[@text=\"" + provider
                + "\"]/ancestor::android.view.View[.//" + action + "][1]"
                + "[count(.//" + action + ")=1]/descendant::" + action);
        for (int swipe = 0; swipe <= 2 * MAX_PROVIDER_SWIPES; swipe++) {
            List<WebElement> visibleActions = driver.findElements(actionLocator).stream()
                    .filter(element -> element.isDisplayed() && element.getRect().getHeight() > 0)
                    .collect(java.util.stream.Collectors.toList());
            Assert.assertTrue(visibleActions.size() <= 1, "Multiple visible website actions for " + provider);
            if (!visibleActions.isEmpty()) {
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
                    .flatMap(title -> title.findElement(By.xpath("ancestor::ion-card[1]"))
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
                    .flatMap(title -> title.findElement(By.xpath("ancestor::ion-card[1]"))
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
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .withMessage(() -> "Expected " + expected.getHost() + expected.getPath() + "; Chrome showed " + observed.get())
                .until(ignored -> driver.findElements(CHROME_ADDRESS).stream().anyMatch(address -> {
                    String value = address.getText();
                    URI parsed = parseWebsite(value);
                    if (parsed != null) {
                        observed.set(parsed.getHost() + parsed.getPath());
                    }
                    return matchesWebsite(expected, value);
                }));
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
}
