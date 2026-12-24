package Happy_Path_Patient_Mobile_App.screens;

import Happy_Path_Patient_Mobile_App.DemoScreenContainer;
import cap.common.BaseScreen;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomeScreen extends BaseScreen {

    private static final int MAX_HOME_BACK_PRESSES = 5;


    private static final int INBOX_OPTION_TOTAL_WAIT_SECONDS = 75;
    private static final int INBOX_OPTION_ATTEMPT_POLL_SECONDS = 15;

    public HomeScreen(WebDriver driver) {

        super(driver);
    }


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

    // ---------- Locators ----------

    String strOptionsInHomeScreenLocator = new StringBuilder()
            .append("//android.widget.TextView[@text='")
            .append("<<OPTION>>").append("']").toString();

    String strOptionsInHomeScreenLocatoriOS = new StringBuilder()
            .append("//XCUIElementTypeStaticText[@name='")
            .append("<<OPTION>>").append("']/parent::XCUIElementTypeOther").toString();

    private static final By HOME_TAB = By.xpath("//*[@resource-id='tab-button-home']");
    private static final By ALL_NON_EMPTY_TEXTS = By.xpath("//*[@text!='']");

    // ---------- Functions ----------

    public boolean verifyMMHHomeScreen() {
        DemoScreenContainer.appPopupHandler.dismissConfirmPopUpIfShown();
        return verifyElement(iconHome) && verifyElement(iconHomeTab);
    }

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
            WebElement homeTab = findDisplayedWithin(HOME_TAB, 2);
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
            for (WebElement element : driver.findElements(ALL_NON_EMPTY_TEXTS)) {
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
