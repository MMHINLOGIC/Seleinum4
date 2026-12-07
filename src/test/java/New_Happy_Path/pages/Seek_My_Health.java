package New_Happy_Path.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.List;

/**
 * Seek My Health: left-menu entry, SSO into the Seek My Health site (new window), article search,
 * print and bookmarks. Covers checklist cases HP-CS-03.01 and HP-CS-03.02.
 */
public class Seek_My_Health extends BasePage {

    public Seek_My_Health(WebDriver driver) {
        super(driver);
    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    /* ---------- Patient portal ---------- */
    protected String elmntLeftMenuItem = "//a[contains(@class,'menu-header')][contains(normalize-space(),'<<REPLACEMENT>>')]";

    /* 'New' badge, e.g. <span class="custom-new-badge"><p class="text">new</p></span>. */
    protected String elmntNewBadgeInMenuItem =
            ".//*[contains(@class,'new-badge') or contains(@class,'new-tag') or translate(normalize-space(text()),'NEW','new')='new']";

    /* ---------- Seek My Health site ---------- */
    protected String elmntCookieDecline = "//button[contains(@class,'btn-cookies-decline')]";

    protected String elmntSiteLoginButton =
            "//*[self::a or self::button or self::span][normalize-space()='LOGIN' or normalize-space()='Login' or normalize-space()='JOIN' or normalize-space()='Join']";

    protected String txtSiteSearch = "//input[@id='myInput']";

    protected String elmntSearchResultsHeading = "//*[contains(normalize-space(),'Search results for')][not(*[contains(normalize-space(),'Search results for')])]";

    protected String elmntArticleCardTitle = "(//div[contains(@class,'card-title')][normalize-space()='<<REPLACEMENT>>'])[1]";

    protected String elmntArticleBreadcrumb = "//span[contains(@class,'last-text')][normalize-space()='<<REPLACEMENT>>']";

    protected String elmntPrintAction = "//div[contains(@class,'print-icon')]";

    /* Bookmark control is shown only to a signed-in Seek My Health user (not seen on UAT, where SSO does not sign the patient in). */
    protected String elmntBookmarkAction =
            "//app-bookmark-toolbar//*[self::button or self::img or self::div][contains(@class,'bookmark') or contains(@src,'bookmark')]"
                    + " | //div[contains(@class,'actions')]//*[contains(@class,'bookmark-icon') or contains(@src,'bookmark')]";

    protected String elmntMyBookmarksMenu = "//a[normalize-space()='My Bookmarks'] | //*[self::span or self::b][normalize-space()='My Bookmarks']/ancestor::a[1]";

    protected String strPortalWindow;

    /** Returns true when the left menu shows the given item without a 'New' tag. */
    public boolean verifyMenuItemHasNoNewTag(String strMenuItem) {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        WebElement item = waitForElement(By.xpath(elmntLeftMenuItem.replace("<<REPLACEMENT>>", strMenuItem)), 30);
        boolean blNoNewTag = item.findElements(By.xpath(elmntNewBadgeInMenuItem)).isEmpty();
        System.out.println(">>> '" + strMenuItem + "' menu item - New tag shown :: " + !blNoNewTag);
        return item.isDisplayed() && blNoNewTag;
    }

    /** Opens Seek My Health from the left menu and switches to the new window it opens. */
    public boolean openFromLeftMenu(String strMenuItem, String strSiteUrlPart) {
        returnToPortalWindow();
        strPortalWindow = driver.getWindowHandle();
        int inWindows = driver.getWindowHandles().size();
        jsClick(waitForElement(By.xpath(elmntLeftMenuItem.replace("<<REPLACEMENT>>", strMenuItem)), 30));
        waitLong().until(ExpectedConditions.numberOfWindowsToBe(inWindows + 1));
        List<String> lstWindows = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(lstWindows.get(lstWindows.size() - 1));
        waitLong().until(ExpectedConditions.urlContains(strSiteUrlPart));
        waitLong().until(ExpectedConditions.visibilityOfElementLocated(By.xpath(txtSiteSearch)));
        declineCookiesIfShown();
        System.out.println(">>> Seek My Health opened :: " + driver.getCurrentUrl());
        return true;
    }

    /** Returns true when the Seek My Health site shows the patient as signed in (no Login / Join buttons). */
    public boolean verifySignedInWithoutSecondLogin() {
        waitForSeconds(5);
        boolean blLoginShown = false;
        for (WebElement e : driver.findElements(By.xpath(elmntSiteLoginButton))) {
            blLoginShown = blLoginShown || e.isDisplayed();
        }
        System.out.println(">>> Seek My Health shows Login/Join (patient not signed in) :: " + blLoginShown);
        return !blLoginShown;
    }

    /** Searches articles on the Seek My Health site. */
    public boolean searchArticles(String strSearchText) {
        /* The site can ignore Enter while it is still loading its home page, so retry the search. */
        for (int inAttempt = 1; inAttempt <= 3; inAttempt++) {
            WebElement search = waitForElementClickable(By.xpath(txtSiteSearch));
            search.clear();
            search.sendKeys(strSearchText);
            search.sendKeys(Keys.ENTER);
            try {
                return new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(20))
                        .until(ExpectedConditions.visibilityOfElementLocated(By.xpath(elmntSearchResultsHeading))).isDisplayed();
            } catch (org.openqa.selenium.TimeoutException e) {
                System.out.println(">>> Seek My Health search attempt " + inAttempt + " showed no results page");
            }
        }
        return false;
    }

    /** Opens the article with the given title from the search results. */
    public boolean openArticle(String strArticleTitle) {
        WebElement title = waitForElement(By.xpath(elmntArticleCardTitle.replace("<<REPLACEMENT>>", strArticleTitle)), 30);
        jsScrollIntoView(title);
        jsClick(title);
        waitLong().until(ExpectedConditions.urlContains("/article"));
        boolean blBreadcrumb = waitForElement(By.xpath(elmntArticleBreadcrumb.replace("<<REPLACEMENT>>", strArticleTitle)), 30).isDisplayed();
        System.out.println(">>> Article opened :: " + driver.getCurrentUrl());
        return blBreadcrumb;
    }

    /** Bookmarks the open article. */
    public boolean bookmarkArticle() {
        WebElement bookmark = null;
        for (WebElement e : driver.findElements(By.xpath(elmntBookmarkAction))) {
            if (e.isDisplayed()) {
                bookmark = e;
                break;
            }
        }
        if (bookmark == null) {
            System.out.println(">>> No Bookmark control on the article (patient is not signed in to Seek My Health)");
            return false;
        }
        jsClick(bookmark);
        waitForSeconds(2);
        return true;
    }

    /** Clicks Print on the open article. The browser print dialog is replaced by a flag so the run does not block. */
    public boolean printArticle() {
        ((JavascriptExecutor) driver).executeScript("window.__mmhPrinted = false; window.print = function () { window.__mmhPrinted = true; };");
        WebElement print = null;
        for (WebElement e : driver.findElements(By.xpath(elmntPrintAction))) {
            if (e.isDisplayed()) {
                print = e;
                break;
            }
        }
        if (print == null) {
            return false;
        }
        jsClick(print);
        return wait.until(d -> Boolean.TRUE.equals(((JavascriptExecutor) d).executeScript("return window.__mmhPrinted === true;")));
    }

    /** Opens My Bookmarks and the given bookmarked article from it. */
    public boolean openBookmarkedArticle(String strArticleTitle) {
        WebElement menu = null;
        for (WebElement e : driver.findElements(By.xpath(elmntMyBookmarksMenu))) {
            if (e.isDisplayed()) {
                menu = e;
                break;
            }
        }
        if (menu == null) {
            return false;
        }
        jsClick(menu);
        return openArticle(strArticleTitle);
    }

    /** Closes the Seek My Health window and returns to the patient portal. */
    public boolean closeSiteWindow() {
        if (strPortalWindow != null && !driver.getWindowHandle().equals(strPortalWindow)) {
            driver.close();
            driver.switchTo().window(strPortalWindow);
        }
        return true;
    }

    /* A failed earlier scenario can leave the Seek My Health window open: close extra windows and go back to the portal. */
    private void returnToPortalWindow() {
        List<String> lstWindows = new ArrayList<>(driver.getWindowHandles());
        for (int inIndex = lstWindows.size() - 1; inIndex > 0; inIndex--) {
            driver.switchTo().window(lstWindows.get(inIndex));
            driver.close();
        }
        driver.switchTo().window(lstWindows.get(0));
    }

    private void declineCookiesIfShown() {
        for (WebElement e : driver.findElements(By.xpath(elmntCookieDecline))) {
            if (e.isDisplayed()) {
                jsClick(e);
                return;
            }
        }
    }

    private org.openqa.selenium.support.ui.WebDriverWait waitLong() {
        return new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(60));
    }
}
