package Happy_Path_Patient_Mobile_App.screens;

import cap.common.BaseScreen;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomeScreen extends BaseScreen {

    public HomeScreen(WebDriver driver) {

        super(driver);
    }


    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Confirm!']")
    protected WebElement confirmPopUp;

    // 8.8.1 native sources: 881home-probe1-home.xml (default patient, greeting
    // "Hi Auto Autochrisc1") and 881home2-survey-current1-home.xml (ALEX,
    // greeting "Hi" alone - the name is absent on 8.8.1). Both header controls
    // are unlabeled android.widget.Button nodes; the log-out control is the
    // last empty-text Button inside the greeting TextView's own parent, which
    // excludes the bell and any Button elsewhere on the page. Greeting
    // predicate: exact "Hi" OR "Hi <name>". 8.7.6 'log out outline' kept first.
    // This exact union resolved 1 node through Appium's own find_element /
    // find_elements (UiAutomator2 xpath) on the signed-in default Home
    // (appium-mcp check 2026-12-18 15:28) and its tap opened the
    // "Are you sure you want to logout?" dialog (Yes/No; No returned to Home);
    // the same expression matched the ALEX Home logout Button in
    // 881home2-alexnav2 (matches=1, dialog shown=True).
    @AndroidFindBy(xpath = "//android.widget.Button[@text='log out outline']"
            + " | (//android.widget.TextView[(@text='Hi' or starts-with(@text,'Hi '))]"
            + "/parent::android.view.View/android.view.View/android.widget.Button[@text=''])[last()]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"log out outline\"]")
    protected WebElement iconLogout;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Are you sure you want to logout?\"]")
    protected WebElement elmntLogoutPopup;

    @AndroidFindBy(xpath = "(//android.widget.Button)[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='notifications']")
    protected WebElement iconNotification;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Home'] | //android.view.View[@text='Home']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"home Home\"]")
    protected WebElement iconHome;

    // Signed-in Home proof on 8.8.1: the page WebView must show the Home
    // header greeting (default "Hi Auto Autochrisc1" in 881home-probe1-home.xml;
    // ALEX "Hi" alone in 881home2-survey-current1-home.xml) AND the bottom Home
    // tab must be the selected tab. The Settings tab keeps the Home tab in the
    // tab bar with selected='false' (881home2-alexnav2-settings.xml), so this
    // excludes other tabs. The 8.7.6 'home Home' caption branch stays first.
    // On ALEX 8.8.1 the dashboard tiles are absent (app state reported
    // separately), so greeting + selected Home tab is the native Home proof.
    @AndroidFindBy(xpath = "//*[@text='home Home']"
            + " | //android.webkit.WebView[.//android.widget.TextView[(@text='Hi' or starts-with(@text,'Hi '))]]"
            + "//android.view.View[@resource-id='tab-button-home']"
            + "/android.view.View[@text='Home' and @selected='true']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"home Home\"]")
    protected WebElement iconHomeTab;

    @AndroidFindBy(xpath = "(//android.widget.Button)[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"home Home\"]")
    protected WebElement NavigateToBack;



    @AndroidFindBy(xpath = "//android.widget.Button[@text='Yes']")
    @iOSXCUITFindBy(id = "Yes")
    protected WebElement btnYes;

    String strOptionsInHomeScreenLocator = new StringBuilder()
            .append("//android.widget.TextView[@text='")
            .append("<<OPTION>>").append("']").toString();

    String strOptionsInHomeScreenLocatoriOS = new StringBuilder()
            .append("//XCUIElementTypeStaticText[@name='")
            .append("<<OPTION>>").append("']/parent::XCUIElementTypeOther").toString();

    public boolean verifyMMHHomeScreen() {
        dismissConfirmPopUpIfShown();
        return verifyElement(iconHome) && verifyElement(iconHomeTab);
    }

    /**
     * Dismisses the optional "Confirm!" popup shown after login. The popup only
     * appears right after authentication, so a short bounded check replaces the
     * previous long fluent wait that stalled every Home verification.
     */
    private void dismissConfirmPopUpIfShown() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOf(confirmPopUp));
            tapByCoordinates(530, 730);
        } catch (TimeoutException e) {
            // The Confirm! popup is optional; nothing to dismiss.
        }
    }

    // Upper bound for backing out to Home before failing loudly. The previous
    // loop tested `i <= 10000` inside the negation, so a screen that never
    // publishes iconHome spun forever pressing back.
    private static final int MAX_HOME_BACK_PRESSES = 5;

    public boolean gotoAndVerifyMMHHomeScreen() {
        waitForSecond(1);
        boolean homeShown = verifyElement(iconHome);
        int backPresses = 0;
        while (!homeShown && backPresses < MAX_HOME_BACK_PRESSES) {
            navigateToBack();
            backPresses++;
            homeShown = verifyElement(iconHome);
        }
        if (!homeShown) {
            return false;
        }
        waitForSecond(3);
        click(iconHome);
        waitForElement(iconNotification);
        waitForElement(iconLogout);
        return verifyElement(iconLogout) && verifyElement(iconNotification);
    }

    // i087 (lead follow-up #30; appium-mcp probe 2026-12-20 00:31-00:35 IST):
    // MMH 8.8.1 provider (doctor) Home can open with only its static shell - bare
    // "Hi" greeting, bell/logout buttons, bottom tabs (Home/Settings/My
    // Profile/More) and empty ad iframes, no dashboard tiles - and stayed blank
    // for 3.5+ min (4.5+ min in the earlier 23:5x probes). In the live probe,
    // re-tapping the Home tab, pull-to-refresh swipe, Settings/More round trips,
    // the Notifications bell and background/foreground did not bring the tiles
    // back (terminate+activate lost the session and returned to sign-in). The
    // Inbox option tap therefore retries a bounded wait with a Home-tab
    // re-select / pull-to-refresh between attempts, logging what Home shows,
    // before the original waitForElement timeout fails loudly. The real 'Inbox'
    // option must still be displayed and is the element clicked.
    private static final int INBOX_OPTION_TOTAL_WAIT_SECONDS = 75;
    private static final int INBOX_OPTION_ATTEMPT_POLL_SECONDS = 15;

    public void tapOptionsInHomeScreen(String strOptions) {
//        reLaunchAppAndroid();
        By optionLocator = By.xpath(strOptionsInHomeScreenLocator.replace("<<OPTION>>", strOptions));
        if (System.getProperty("PLATFORM").equalsIgnoreCase("android")
                && "Inbox".equalsIgnoreCase(strOptions.trim())) {
            long startedAt = System.currentTimeMillis();
            int attempt = 0;
            while (System.currentTimeMillis() - startedAt < INBOX_OPTION_TOTAL_WAIT_SECONDS * 1000L) {
                attempt++;
                WebElement option = findDisplayedWithin(optionLocator, INBOX_OPTION_ATTEMPT_POLL_SECONDS);
                if (option != null) {
                    System.out.println("[home-option] '" + strOptions + "' displayed on Home after "
                            + ((System.currentTimeMillis() - startedAt) / 1000) + " s (attempt "
                            + attempt + ")");
                    System.out.println(">>>>" + option);
                    click(option);
                    return;
                }
                System.out.println("[home-option] '" + strOptions + "' not shown on Home after "
                        + ((System.currentTimeMillis() - startedAt) / 1000) + " s (attempt "
                        + attempt + "); re-selecting the Home tab and retrying; visible texts: "
                        + visibleHomeTextSummary());
                refreshHomeTab(attempt);
                waitForSecond(2);
            }
        }
        WebElement elmntOption = waitForElement(optionLocator);
        System.out.println(">>>>"+elmntOption);
        click(elmntOption);
    }

    private WebElement findDisplayedWithin(By locator, int seconds) {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(seconds))
                    .until(ignored -> driver.findElements(locator).stream()
                            .filter(this::isShownElement)
                            .findFirst().orElse(null));
        } catch (TimeoutException notFound) {
            return null;
        }
    }

    private boolean isShownElement(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (RuntimeException notPresentOrStale) {
            return false;
        }
    }

    private void refreshHomeTab(int attempt) {
        try {
            WebElement homeTab = findDisplayedWithin(By.xpath("//*[@resource-id='tab-button-home']"), 2);
            if (homeTab != null) {
                homeTab.click();
            }
            if (attempt >= 2) {
                swipeDown();
            }
        } catch (RuntimeException ignored) {
            // the retry loop still reports the missing option and fails loudly
        }
    }

    private String visibleHomeTextSummary() {
        try {
            StringBuilder summary = new StringBuilder();
            for (WebElement element : driver.findElements(By.xpath("//*[@text!='']"))) {
                try {
                    if (element.isDisplayed()) {
                        String text = element.getText();
                        if (text != null && !text.trim().isEmpty() && summary.indexOf(text.trim()) < 0) {
                            summary.append(text.trim()).append(" | ");
                        }
                    }
                } catch (RuntimeException ignored) {
                    // element went stale while the page was re-rendering
                }
            }
            return summary.length() == 0 ? "(none)" : summary.toString();
        } catch (RuntimeException e) {
            return "(unavailable)";
        }
    }

    public void appRelaunch() {
        reLaunchAppAndroid();
    }

    public void tapLogout() {
        waitForElement(iconLogout);
        click(iconLogout);
        waitForElement(btnYes);
        click(btnYes);
    }

    public void tapOptionsInHomeScreeniOS(String strOptions) {
        WebElement elmntOption = waitForElement(By.xpath(strOptionsInHomeScreenLocatoriOS.replace("<<OPTION>>", strOptions)));
        System.out.println("elmntOption"+elmntOption);
        click(elmntOption);
    }

    public boolean verifyMMHHomeScreeniOS() {
        return verifyElement(iconHome) && verifyElement(iconLogout);
    }
}
