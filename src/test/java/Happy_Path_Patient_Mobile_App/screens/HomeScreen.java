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

    // MMH app 8.8.1 (remoteemulator2, versionCode 800974) no longer publishes the
    // 'log out outline' caption. The survey dump 881home-probe1-home.xml shows the
    // header's log-out control as android.widget.Button [973,170][1068,260] with an
    // EMPTY text, content-desc and resource-id (its sibling bell is the other empty
    // Button [871,170][966,260]); the 8.8.1 Home has no other Button. It is therefore
    // located by structure, not by a fixed position: the last caption-less Button
    // that follows the Home greeting TextView ('Hi <name>'), which is the same node
    // the 8.7.6 'log out outline' Button resolves to (hr0304-probe1-home.xml). The
    // 8.7.6 caption is kept as the first alternative, so build 8.7.6 is unchanged.
    // Both the bell and the log-out Button carry no text, so the greeting anchor and
    // the empty-text predicate keep this from matching any login or inner-page Button.
    @AndroidFindBy(xpath = "//android.widget.Button[@text='log out outline']"
            + " | //android.widget.TextView[starts-with(@text,'Hi ')]"
            + "/following::android.widget.Button[@text=''][last()]")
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

    // The bottom navigation's Home tab. The app renders Home inside a WebView,
    // and Appium's native reflection exposes the navigation tabs but never the
    // top bar, so the logout button cannot be used to verify Home on this build.
    //
    // MMH app 8.8.1 publishes the tab container as android.view.View text='Home'
    // [0,2215][273,2363] (clickable, inside android.widget.TabWidget) and its label
    // as the child android.widget.TextView text='Home' [91,2299][181,2336]
    // (881home-probe1-home.xml). iconHome above already resolves to the container
    // on 8.8.1 (a TextView|View union returns the ancestor first), so this element
    // must resolve to the tab's LABEL to keep verifying two distinct nodes, exactly
    // as on 8.7.6 (label TextView 'Home' + container View 'home Home'). The 8.7.6
    // 'home Home' branch stays first, so build 8.7.6 keeps resolving to the
    // container it uses today (hr0304-probe1-home.xml: this expression returns the
    // container View 'home Home').
    @AndroidFindBy(xpath = "//*[@text='home Home'] | //android.widget.TextView[@text='Home']")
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

    public boolean gotoAndVerifyMMHHomeScreen() {
        waitForSecond(1);
        int i = 1;
        while (!(verifyElement(iconHome) && i <= 10000)) {
            navigateToBack();
//            waitForElement(NavigateToBack);
//            click(NavigateToBack);
            i++;
//            if (verifyElement(iconHome)) {
//                System.out.println("Loop Break 1");
//                break;
//            }
        }
        waitForSecond(3);
        click(iconHome);
        waitForElement(iconNotification);
        waitForElement(iconLogout);
        return verifyElement(iconLogout) && verifyElement(iconNotification);
    }

    public void tapOptionsInHomeScreen(String strOptions) {
//        reLaunchAppAndroid();
        WebElement elmntOption = waitForElement(By.xpath(strOptionsInHomeScreenLocator.replace("<<OPTION>>", strOptions)));
        System.out.println(">>>>"+elmntOption);
        click(elmntOption);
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
