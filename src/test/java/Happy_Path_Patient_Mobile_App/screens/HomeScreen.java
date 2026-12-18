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

    // 8.8.1 native source: 881home-probe1-home.xml. Both header buttons
    // are unlabeled. Restrict the last-button selection to the greeting's
    // direct parent, excluding unrelated buttons elsewhere on the page.
    @AndroidFindBy(xpath = "//android.widget.Button[@text='log out outline']"
            + " | (//android.widget.TextView[starts-with(@text,'Hi ')]"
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

    // Prove dashboard content AND the selected Home tab on 8.8.1. A tab
    // container plus its label can also exist over a blank shell or Settings.
    // Source: 881home-probe1-home.xml; retain the 8.7.6 caption alternative.
    @AndroidFindBy(xpath = "//*[@text='home Home']"
            + " | //android.widget.TextView[starts-with(@text,'Hi ')]"
            + "[//android.view.View[@resource-id='tab-button-home']"
            + "/android.view.View[@text='Home' and @selected='true']]")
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
