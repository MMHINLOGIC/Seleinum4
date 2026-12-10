package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Provider portal idle-session warning (checklist PP-OUT-01.03 "Session timeout (keep me logged in)"):
 * the provider stays idle until the "Your session is about to expire!" pop-up shows, clicks Yes and the
 * session continues.
 *
 * Pop-up locators are the ones used in ProviderHomePage / MyAppointmentPage (elmntLogoutPopup,
 * elmntLogoutPopupButton "Yes, Keep Working"); the button is matched on "Yes" so either wording works.
 * Waiting only polls the DOM (no mouse / keyboard input), so it does not reset the portal idle timer.
 */
public class ProviderSessionTimeoutPage extends BasePage {

    public ProviderSessionTimeoutPage(WebDriver driver) {
        super(driver);
    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";
    protected String elmntExpiryPopup = "//*[contains(text(),'Your session is about to expire')]";
    protected String btnKeepWorking = "//button[starts-with(normalize-space(.),'Yes') or contains(normalize-space(.),'Keep Working')]";
    protected String elmntDashboardMenu = "//span[contains(text(),'Dashboard')]";
    protected String elmntLoginForm = "//input[@placeholder='Email Address' or @placeholder='Email address'] | //span[text()='Sign in']";

    /** Opens the Dashboard from the left menu so the idle wait starts on a known page. */
    public boolean openDashboard() {
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsClick(waitForElement(By.xpath(elmntDashboardMenu), 30));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            return true;
        } catch (Exception e) {
            System.out.println(">>> Dashboard not opened before the idle wait :: " + e.getMessage());
            return false;
        }
    }

    /** Stays idle (no input) until the session expiry pop-up shows, up to the given number of seconds. */
    public boolean waitIdleForSessionExpiryPopup(int inMaxIdleSeconds) {
        long lnStart = System.currentTimeMillis();
        try {
            new WebDriverWait(driver, Duration.ofSeconds(inMaxIdleSeconds), Duration.ofSeconds(15))
                    .until(ExpectedConditions.visibilityOfElementLocated(By.xpath(elmntExpiryPopup)));
            System.out.println(">>> Session expiry pop-up shown after " + (System.currentTimeMillis() - lnStart) / 1000 + "s idle");
            return true;
        } catch (Exception e) {
            System.out.println(">>> Session expiry pop-up not shown within " + inMaxIdleSeconds + "s :: " + driver.getCurrentUrl());
            return false;
        }
    }

    /** Clicks Yes on the session expiry pop-up. */
    public boolean clickYesToKeepWorking() {
        try {
            WebElement yes = waitForElementClickable(By.xpath(btnKeepWorking), 20);
            jsClick(yes);
            waitForElementDisappear(driver, By.xpath(elmntExpiryPopup));
            return true;
        } catch (Exception e) {
            System.out.println(">>> Yes on the session expiry pop-up not clicked :: " + e.getMessage());
            return false;
        }
    }

    /**
     * True when the session continues: the pop-up is gone, no login page is shown, and the provider can still
     * open the Dashboard after a further short wait (a click that only works with a live session).
     */
    public boolean verifySessionContinues(int inObserveSeconds) {
        waitForSeconds(inObserveSeconds);
        List<WebElement> lstPopup = driver.findElements(By.xpath(elmntExpiryPopup));
        boolean blPopupGone = lstPopup.isEmpty() || !lstPopup.get(0).isDisplayed();
        boolean blLoginShown = !driver.findElements(By.xpath(elmntLoginForm)).isEmpty() || driver.getCurrentUrl().contains("/authentication/");
        boolean blDashboard = !blLoginShown && openDashboard()
                && waitForElementToAppear(driver, By.xpath("//h1[contains(text(),'Welcome')]"), 30);
        System.out.println(">>> Session continues :: popup gone=" + blPopupGone + " login shown=" + blLoginShown
                + " dashboard=" + blDashboard + " :: " + driver.getCurrentUrl());
        return blPopupGone && !blLoginShown && blDashboard;
    }
}
