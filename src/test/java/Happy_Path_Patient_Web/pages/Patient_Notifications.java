package Happy_Path_Patient_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

/**
 * Header Notifications bell and the Notifications slide-in panel on the patient portal.
 * Covers checklist cases HP-NTF-01.01 to HP-NTF-01.06.
 */
public class Patient_Notifications extends BasePage {

    public Patient_Notifications(WebDriver driver) {
        super(driver);
    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    /* Header bell button: icon, 'Notifications' label and the count since the last login. */
    @FindBy(how = How.XPATH, using = "//button[contains(@class,'notify-width')]")
    protected WebElement btnNotificationBell;

    @FindBy(how = How.XPATH, using = "//button[contains(@class,'notify-width')]//img[contains(@class,'icon-bell')]")
    protected WebElement elmntNotificationBellIcon;

    @FindBy(how = How.XPATH, using = "//button[contains(@class,'notify-width')]//span[contains(@class,'alert-info-header')]")
    protected WebElement elmntNotificationCount;

    /* Slide-in panel (the class name 'notificattions' is spelled this way in the application). */
    protected String elmntNotificationDrawer = "//mat-drawer[contains(@class,'notificattions-slide-tray')]";

    protected String elmntNotificationDrawerOpened = elmntNotificationDrawer + "[contains(@class,'mat-drawer-opened')]";

    protected String elmntPanelHeader = elmntNotificationDrawer + "//span[contains(@class,'notifications-header')][normalize-space()='Notifications']";

    protected String elmntPanelCloseIcon = elmntNotificationDrawer + "//mat-icon[@mattooltip='Close']";

    protected String elmntNotificationItems = elmntNotificationDrawer + "//div[contains(@class,'notification-item')]";

    protected String elmntNotificationByType =
            elmntNotificationDrawer + "//div[contains(@class,'notification-item')]"
                    + "[.//div[contains(@class,'notifications-subject')][starts-with(normalize-space(),'<<REPLACEMENT>>')]]";

    protected String elmntPanelMessage = elmntNotificationDrawer + "//*[normalize-space(text())='<<REPLACEMENT>>']";

    protected String elmntPageHeading =
            "//*[self::h1 or self::h2 or self::h3 or self::mat-card-title][normalize-space()='<<REPLACEMENT>>']";

    /** Returns true when the header shows the Notifications bell with a numeric count. */
    public boolean verifyNotificationBellWithCount() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        boolean blBellDisplayed = waitForElement(elmntNotificationBellIcon).isDisplayed();
        String strCount = elmntNotificationCount.getText().trim();
        System.out.println(">>> Notification count since last login: " + strCount);
        return blBellDisplayed && strCount.matches("\\d+");
    }

    /** Clicks the header bell and waits for the Notifications panel to slide in. */
    public boolean openNotificationsPanel() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        if (driver.findElements(By.xpath(elmntNotificationDrawerOpened)).isEmpty()) {
            waitForElementClickable(btnNotificationBell);
            jsClick(btnNotificationBell);
        }
        waitForElement(By.xpath(elmntNotificationDrawerOpened), 30);
        return waitForElement(By.xpath(elmntPanelHeader), 30).isDisplayed();
    }

    /** Returns true when the open panel lists at least one notification. */
    public boolean verifyNotificationsListed() {
        waitForElement(By.xpath(elmntNotificationItems), 30);
        int inCount = driver.findElements(By.xpath(elmntNotificationItems)).size();
        System.out.println(">>> Notifications listed: " + inCount);
        return inCount > 0;
    }

    /** Returns true when a notification whose title starts with the given text is listed in the open panel. */
    public boolean verifyNotificationListed(String strNotificationType) {
        By notification = By.xpath(elmntNotificationByType.replace("<<REPLACEMENT>>", strNotificationType));
        waitForElement(By.xpath(elmntNotificationItems), 30);
        List<WebElement> lstNotifications = driver.findElements(notification);
        // LIVE-OBSERVED (12 Dec 2026): appointment notifications from the same run fill the top of the panel and
        // older events are only loaded on scroll; scroll to the last item until the type shows or nothing new loads.
        for (int i = 0; i < 20 && lstNotifications.isEmpty(); i++) {
            List<WebElement> lstItems = driver.findElements(By.xpath(elmntNotificationItems));
            if (lstItems.isEmpty()) {
                break;
            }
            jsScrollIntoView(lstItems.get(lstItems.size() - 1));
            waitForSeconds(2);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            lstNotifications = driver.findElements(notification);
            if (lstNotifications.isEmpty() && driver.findElements(By.xpath(elmntNotificationItems)).size() == lstItems.size()) {
                break;
            }
        }
        System.out.println(">>> '" + strNotificationType + "' notifications listed: " + lstNotifications.size());
        return !lstNotifications.isEmpty();
    }

    /** Opens the latest notification of the given type and waits for the page it links to. */
    public boolean openNotification(String strNotificationType) {
        By notification = By.xpath("(" + elmntNotificationByType.replace("<<REPLACEMENT>>", strNotificationType) + ")[1]");
        WebElement elmntNotification = waitForElement(notification, 30);
        jsScrollIntoView(elmntNotification);
        String strCurrentUrl = driver.getCurrentUrl();
        waitForElementClickable(notification).click();
        wait.until(ExpectedConditions.not(ExpectedConditions.urlToBe(strCurrentUrl)));
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return true;
    }

    /** Returns true when the browser is on the expected page (URL path, and the page heading when one is given). */
    public boolean verifyNavigatedToPage(String strUrlPath, String strPageHeading) {
        boolean blUrlMatched = verifyURLContains(strUrlPath);
        System.out.println(">>> Landed on: " + driver.getCurrentUrl());
        if (strPageHeading == null || strPageHeading.trim().isEmpty()) {
            return blUrlMatched;
        }
        boolean blHeadingDisplayed = waitForElement(
                By.xpath(elmntPageHeading.replace("<<REPLACEMENT>>", strPageHeading)), 30).isDisplayed();
        return blUrlMatched && blHeadingDisplayed;
    }

    /** Returns true when the open panel shows the given empty-state message and no notification items. */
    public boolean verifyNoNotificationsMessage(String strMessage) {
        boolean blMessageDisplayed = waitForElement(
                By.xpath(elmntPanelMessage.replace("<<REPLACEMENT>>", strMessage)), 30).isDisplayed();
        boolean blNoItems = driver.findElements(By.xpath(elmntNotificationItems)).isEmpty();
        return blMessageDisplayed && blNoItems;
    }

    /** Closes the Notifications panel with its X icon. */
    public boolean closeNotificationsPanel() {
        if (!driver.findElements(By.xpath(elmntNotificationDrawerOpened)).isEmpty()) {
            jsClick(waitForElement(By.xpath(elmntPanelCloseIcon), 30));
        }
        return waitForElementDisappear(driver, By.xpath(elmntNotificationDrawerOpened));
    }
}
