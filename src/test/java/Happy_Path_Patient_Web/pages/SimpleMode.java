package Happy_Path_Patient_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.List;

/**
 * Patient Simple Mode dashboard.
 * Covers checklist cases HP-DSH-03.01, 03.02, 03.03, 03.05, 03.06, 03.07 and 03.08 (disable from Dashboard).
 */
public class SimpleMode extends BasePage {

    public SimpleMode(WebDriver driver) {
        super(driver);
    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    protected String strSimpleModeUrl = "dashboards/simple-mode";
    protected String strStandardDashboardUrl = "dashboards/dashboard";

    /* Simple Mode switch on the dashboard (standard and simple layouts). */
    protected String elmntDashboardSimpleModeSwitch =
            "//div[contains(@class,'simple-toggle-section')]//button[@role='switch']";

    @FindBy(how = How.XPATH, using = "//button[contains(@class,'mobile-sm-profile-icon')][normalize-space()='Profile']")
    protected WebElement btnHeaderProfile;

    /* Simple Mode switch inside the header Profile menu. */
    protected String elmntProfileSimpleModeSwitch =
            "//div[contains(@class,'mat-mdc-menu-panel')]//span[contains(@class,'simple-mode-profile')]//button[@role='switch']";

    @FindBy(how = How.XPATH, using = "//a[contains(@class,'menu-header')][normalize-space()='Dashboard']")
    protected WebElement lnkMenuDashboard;

    /* Left menu entries of the standard navigation. */
    protected String elmntStandardMenuItem = "//a[contains(@class,'menu-header')][normalize-space()='<<REPLACEMENT>>']";

    protected String elmntActionCards = "//div[contains(@class,'action-card')]";

    protected String elmntActionCard = "//div[contains(@class,'action-card')][normalize-space()='<<REPLACEMENT>>']";

    /* Appointment pre-screening dialog shown when the booking page opens. */
    protected String elmntPreScreeningNoButton = "//mat-dialog-container//button[normalize-space()='NO']";

    @FindBy(how = How.XPATH, using = "//a[contains(@class,'support-left')]")
    protected WebElement lnkGetHelpAndSupport;

    protected String elmntRecentActivityCards = "//div[contains(@class,'simple-mode-notification-card')]";

    protected String elmntRecentActivityCardLink =
            "(//div[contains(@class,'simple-mode-notification-card')]"
                    + "[.//span[contains(@class,'notification-label3')][contains(normalize-space(),'<<REPLACEMENT>>')]]"
                    + "//*[contains(@class,'navigate-Title')])[1]";

    @FindBy(how = How.XPATH, using = "//*[normalize-space(text())='Recent activity']")
    protected WebElement txtRecentActivity;

    protected String elmntOpenMenuPanel = "//div[contains(@class,'mat-mdc-menu-panel')]";

    protected String strMainWindowHandle;

    /** Opens the standard dashboard; switches Simple Mode off first if an earlier run left it on. */
    public boolean navigateToStandardDashboard() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForElementClickable(lnkMenuDashboard).click();
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        WebElement simpleModeSwitch = waitForElement(By.xpath(elmntDashboardSimpleModeSwitch));
        if (isSwitchOn(simpleModeSwitch)) {
            return setSimpleModeFromDashboard(false);
        }
        return verifyURLContains(strStandardDashboardUrl);
    }

    /** Turns Simple Mode on or off with the switch on the dashboard. */
    public boolean setSimpleModeFromDashboard(boolean blTurnOn) {
        WebElement simpleModeSwitch = waitForElementClickable(By.xpath(elmntDashboardSimpleModeSwitch));
        if (isSwitchOn(simpleModeSwitch) != blTurnOn) {
            simpleModeSwitch.click();
        }
        return waitForDashboardMode(blTurnOn);
    }

    /** Turns Simple Mode on or off from the header Profile menu. */
    public boolean setSimpleModeFromProfile(boolean blTurnOn) {
        waitForElementClickable(btnHeaderProfile).click();
        WebElement simpleModeSwitch = waitForElementClickable(By.xpath(elmntProfileSimpleModeSwitch));
        if (isSwitchOn(simpleModeSwitch) != blTurnOn) {
            simpleModeSwitch.click();
        }
        // The Profile menu closes after the switch is clicked and the dashboard reloads in the new mode.
        closeOpenMenus();
        return waitForDashboardMode(blTurnOn);
    }

    /** Returns to the dashboard from the left menu. */
    public boolean navigateToDashboardFromMenu() {
        closeOpenMenus();
        waitForElementClickable(lnkMenuDashboard).click();
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return true;
    }

    /** Returns true when the Simple Mode dashboard and all of the given action cards are displayed. */
    public boolean verifySimpleModeDashboard(List<String> lstActions) {
        if (!verifyURLContains(strSimpleModeUrl)) {
            return false;
        }
        waitForElement(By.xpath(elmntActionCards));
        for (String strAction : lstActions) {
            if (!waitForElement(By.xpath(elmntActionCard.replace("<<REPLACEMENT>>", strAction))).isDisplayed()) {
                return false;
            }
        }
        return true;
    }

    /** Opens a Simple Mode action and returns true when the expected page URL is reached. */
    public boolean openAction(String strAction, String strUrlPath) {
        waitForElementClickable(By.xpath(elmntActionCard.replace("<<REPLACEMENT>>", strAction))).click();
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        boolean blUrlMatched = verifyURLContains(strUrlPath);
        declinePreScreeningIfShown();
        return blUrlMatched;
    }

    /** Returns true when Get help & support and between one and two recent activity cards are shown. */
    public boolean verifySupportAndRecentActivity() {
        boolean blSupportDisplayed = waitForElement(lnkGetHelpAndSupport).isDisplayed();
        boolean blRecentActivityDisplayed = waitForElement(txtRecentActivity).isDisplayed();
        // Recent activity cards load after the dashboard itself.
        waitForElement(By.xpath(elmntRecentActivityCards));
        int inCardCount = driver.findElements(By.xpath(elmntRecentActivityCards)).size();
        System.out.println(">>> Recent activity cards :: " + inCardCount);
        return blSupportDisplayed && blRecentActivityDisplayed && inCardCount >= 1 && inCardCount <= 2;
    }

    /** Returns true when the standard left menu entries are visible from Simple Mode. */
    public boolean verifyStandardMenuReachable(List<String> lstMenuItems) {
        for (String strMenuItem : lstMenuItems) {
            if (!waitForElement(By.xpath(elmntStandardMenuItem.replace("<<REPLACEMENT>>", strMenuItem))).isDisplayed()) {
                return false;
            }
        }
        return true;
    }

    /** Returns true when the standard dashboard (Simple Mode off) is displayed. */
    public boolean verifyStandardDashboard() {
        return verifyURLContains(strStandardDashboardUrl)
                && !isSwitchOn(waitForElement(By.xpath(elmntDashboardSimpleModeSwitch)));
    }

    /** Returns true when no Simple Mode action card is visible (Simple Mode switched off). */
    public boolean verifySimpleModeActionsHidden() {
        return waitForElementDisappear(driver, By.xpath(elmntActionCards));
    }

    /** Opens the header Profile menu, checks the Simple Mode switch state, then closes the menu. */
    public boolean verifyProfileSimpleModeSwitch(boolean blExpectedOn) {
        waitForElementClickable(btnHeaderProfile).click();
        boolean blActualOn = isSwitchOn(waitForElement(By.xpath(elmntProfileSimpleModeSwitch)));
        System.out.println(">>> Profile Simple Mode switch on :: " + blActualOn);
        closeOpenMenus();
        return blActualOn == blExpectedOn;
    }

    /** Opens the first recent activity card whose title contains the given text. */
    public boolean openRecentActivityCard(String strActivity, String strUrlPath) {
        waitForElement(txtRecentActivity);
        waitForElementClickable(By.xpath(elmntRecentActivityCardLink.replace("<<REPLACEMENT>>", strActivity))).click();
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return verifyURLContains(strUrlPath);
    }

    /** Clicks Get help & support and switches to the support tab it opens. */
    public boolean openGetHelpAndSupport(String strSupportUrl) {
        strMainWindowHandle = driver.getWindowHandle();
        int inWindowCount = driver.getWindowHandles().size();
        waitForElementClickable(lnkGetHelpAndSupport).click();
        wait.until(ExpectedConditions.numberOfWindowsToBe(inWindowCount + 1));
        List<String> lstHandles = new ArrayList<>(driver.getWindowHandles());
        lstHandles.remove(strMainWindowHandle);
        driver.switchTo().window(lstHandles.get(0));
        return verifyURLContains(strSupportUrl);
    }

    /** Closes the support tab and returns to the portal window. */
    public boolean closeSupportTab() {
        driver.close();
        driver.switchTo().window(strMainWindowHandle);
        return verifyURLContains(strSimpleModeUrl);
    }

    private boolean waitForDashboardMode(boolean blSimpleMode) {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return verifyURLContains(blSimpleMode ? strSimpleModeUrl : strStandardDashboardUrl);
    }

    private boolean isSwitchOn(WebElement simpleModeSwitch) {
        return "true".equals(simpleModeSwitch.getAttribute("aria-checked"));
    }

    private void declinePreScreeningIfShown() {
        List<WebElement> lstNoButtons = driver.findElements(By.xpath(elmntPreScreeningNoButton));
        if (!lstNoButtons.isEmpty() && lstNoButtons.get(0).isDisplayed()) {
            lstNoButtons.get(0).click();
            waitForElementDisappear(driver, By.xpath(elmntPreScreeningNoButton));
        }
    }

    private void closeOpenMenus() {
        if (!driver.findElements(By.xpath(elmntOpenMenuPanel)).isEmpty()) {
            driver.findElement(By.tagName("body")).sendKeys(Keys.ESCAPE);
            waitForElementDisappear(driver, By.xpath(elmntOpenMenuPanel));
        }
    }
}
