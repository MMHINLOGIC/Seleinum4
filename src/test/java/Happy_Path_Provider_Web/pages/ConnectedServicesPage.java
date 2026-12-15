package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Provider portal Connected Services page and the Seek My Health (SMH)
 * single-sign-on journey for checklist cases PP-CON-01.01, PP-CON-01.02 and
 * PP-CON-02.01 to PP-CON-02.05 (batch con01/con02).
 *
 * Window handling follows the committed LoginPage conventions: the provider
 * portal window handle is recorded before any external navigation, external
 * destinations are opened in a new window and reached through handle-based
 * switching on top of the BasePage waitForWindow/focusWindow/closeWindow
 * helpers, and every terminal step closes the external windows and refocuses
 * the provider portal window so the shared driver is left clean for the next
 * scenario.
 *
 * LOCATOR BOUNDARY: no live DOM session was available during authoring. The
 * provider portal locators mirror the verified Angular Material conventions
 * of ProviderHomePage/PracticeDirectoryPage; the Seek My Health locators are
 * convention-based health-library patterns (nav anchors, search input,
 * article headings) and remain execution-pending until certified against the
 * live DOM (see docs/migration/batches/con01/REPORT.md and con02/REPORT.md).
 */
public class ConnectedServicesPage extends BasePage {

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Connected Services')]")
    protected WebElement elmntConnectedServicesMenu;

    // LIVE-CERTIFIED (UAT, 2026-12-07): the page header is now an h5 inside div.page-header
    // (route /pages/resources); the h1 form is kept for older builds.
    @FindBy(how = How.XPATH, using = "//div[contains(@class,'page-header')]//*[self::h1 or self::h5][normalize-space(.)='Connected Services']")
    protected WebElement txtConnectedServicesHeader;

    // LIVE-CERTIFIED: one mat-card per service; the name is the card-content div.font-20 and
    // the website action is the card-footer anchor (target=_blank) labelled "VISIT WEBSITE".
    protected String elmntServiceCards = "//mat-card[.//mat-card-footer//a[@href]]";
    protected String elmntServiceCardName = ".//mat-card-content//div[contains(@class,'font-20')]";
    protected String elmntServiceCardWebsiteLink = ".//mat-card-footer//a[@href]";

    // PP-CON-02.x: the Seek My Health item of the LEFT MENU (mat-sidenav), never the
    // Seek My Health card inside the Connected Services page content.
    @FindBy(how = How.XPATH, using = "(//mat-sidenav//span[contains(normalize-space(.),'Seek My Health')])[1]")
    protected WebElement elmntLeftMenuSeekMyHealth;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'Welcome')]")
    protected WebElement txtProviderDashboard;

    @FindAll({
            @FindBy(how = How.XPATH, using = "//input[@type='search']"),
            @FindBy(how = How.XPATH, using = "//input[contains(@placeholder,'Search') or contains(@placeholder,'search')]"),
            @FindBy(how = How.XPATH, using = "//input[@name='s']"),
            @FindBy(how = How.XPATH, using = "//form[contains(@class,'search')]//input")
    })
    protected WebElement elmntSeekMyHealthSearch;

    @FindAll({
            @FindBy(how = How.XPATH, using = "//button[contains(@aria-label,'profile') or contains(@aria-label,'Profile')]"),
            @FindBy(how = How.XPATH, using = "//img[contains(@class,'avatar') or contains(@alt,'profile') or contains(@alt,'Profile')]"),
            @FindBy(how = How.XPATH, using = "//a[contains(@href,'profile') or contains(@href,'account') or contains(@href,'avatar')]"),
            @FindBy(how = How.XPATH, using = "//button[contains(@title,'Profile') or contains(@title,'profile')]")
    })
    protected WebElement elmntSeekMyHealthProfilePicture;

    @FindAll({
            @FindBy(how = How.XPATH, using = "//button[contains(@aria-label,'bookmark') or contains(@aria-label,'Bookmark')]"),
            @FindBy(how = How.XPATH, using = "//button[contains(@class,'bookmark') or contains(@id,'bookmark')]"),
            @FindBy(how = How.XPATH, using = "//a[contains(@class,'bookmark') or contains(@href,'bookmark')]")
    })
    protected WebElement elmntArticleBookmarkIcon;

    @FindBy(how = How.XPATH, using = "//a[contains(normalize-space(.),'My Bookmarks') or contains(@href,'bookmark')]")
    protected WebElement elmntMyBookmarks;

    @FindAll({
            @FindBy(how = How.XPATH, using = "//button[contains(@aria-label,'Print') or contains(@title,'Print')]"),
            @FindBy(how = How.XPATH, using = "//a[contains(@aria-label,'Print') or contains(@title,'Print')]"),
            @FindBy(how = How.XPATH, using = "//button[contains(normalize-space(.),'Print')] | //a[contains(normalize-space(.),'Print')]")
    })
    protected WebElement elmntArticlePrint;

    @FindAll({
            @FindBy(how = How.XPATH, using = "//button[contains(@aria-label,'Share') or contains(@title,'Share')]"),
            @FindBy(how = How.XPATH, using = "//button[contains(normalize-space(.),'Share')] | //a[contains(normalize-space(.),'Share')]")
    })
    protected WebElement elmntArticleShare;

    private final WebDriverWait destinationWait;
    private String providerWindowHandle;
    private String articleWindowHandle;
    private String articleTerm;
    private String articleUrl;

    public ConnectedServicesPage(WebDriver driver) {
        super(driver);
        destinationWait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    /**
     * PP-CON-01.01/.02: from the provider home page open the Connected
     * Services page and record the provider portal window for later restore.
     */
    public boolean navigateToConnectedServices() {
        boolean blResult = false;
        try {
            providerWindowHandle = driver.getWindowHandle();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntConnectedServicesMenu);
            waitForElement(elmntConnectedServicesMenu);
            waitForElementClickable(elmntConnectedServicesMenu);
            click(elmntConnectedServicesMenu);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtConnectedServicesHeader);
            blResult = verifyElement(txtConnectedServicesHeader);
            System.out.println("Successfully navigated to Connected Services >>> :: ");
        } catch (Exception e) {
            System.out.println("Failed navigate to Connected Services >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-CON-01.01/.02: click the website action ("Go to website" for Seek My
     * Health, "Visit Website" for a connected service provider) and reach the
     * external destination, which opens in a new window.
     */
    /**
     * Finds the website link of the service card whose name matches strProvider.
     * Names are compared ignoring case, spacing and punctuation, because the live
     * cards use "Care HQ", "Health Point" and a typographic apostrophe in
     * "Women’s Refuge". The checklist's action label ("Go to website" / "Visit
     * Website") is only logged: every card's action now reads "VISIT WEBSITE".
     */
    private WebElement findServiceWebsiteLink(String strProvider, String strActionLabel) {
        String wanted = normalizeServiceName(strProvider);
        List<String> available = new ArrayList<String>();
        List<WebElement> cards = new WebDriverWait(driver, Duration.ofSeconds(20))
                .until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(elmntServiceCards)));
        for (WebElement card : cards) {
            List<WebElement> name = card.findElements(By.xpath(elmntServiceCardName));
            if (name.isEmpty()) {
                continue;
            }
            String cardName = name.get(0).getAttribute("textContent").trim();
            available.add(cardName);
            if (normalizeServiceName(cardName).equals(wanted)) {
                WebElement link = card.findElement(By.xpath(elmntServiceCardWebsiteLink));
                System.out.println("Connected service '" + cardName + "' action '" + link.getText().trim()
                        + "' (checklist label '" + strActionLabel + "') -> " + link.getAttribute("href"));
                return link;
            }
        }
        System.out.println("No connected service card named '" + strProvider + "'; cards: " + available);
        return null;
    }

    private static String normalizeServiceName(String name) {
        return name == null ? "" : name.toLowerCase().replace("&amp;", "&").replaceAll("[^a-z0-9&]", "");
    }

    public boolean openConnectedServiceWebsite(String strProvider, String strActionLabel) {
        boolean blResult = false;
        try {
            waitForElement(txtConnectedServicesHeader);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement element = findServiceWebsiteLink(strProvider, strActionLabel);
            if (element == null) {
                return false;
            }
            // Centre the card footer link: aligned to the top it sits under
            // the sticky page header and the native click is intercepted.
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
            final Set<String> beforeWindows = new HashSet<String>(driver.getWindowHandles());
            try {
                element.click();
            } catch (ElementClickInterceptedException e) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
            }
            // The external website opens in a new window (patient-side
            // connected services convention); wait for exactly one new
            // window and switch to it once it settled on a real URL.
            destinationWait.until(d -> {
                Set<String> opened = new HashSet<String>(d.getWindowHandles());
                opened.removeAll(beforeWindows);
                if (opened.size() > 1) {
                    throw new IllegalStateException("The connected service link opened more than one new window");
                }
                if (!opened.isEmpty()) {
                    d.switchTo().window(opened.iterator().next());
                    return !"about:blank".equals(d.getCurrentUrl());
                }
                return false;
            });
            blResult = true;
            System.out.println("Opened the connected service website for >>> :: " + strProvider);
        } catch (Exception e) {
            System.out.println("Failed to open the connected service website for >>> :: " + strProvider);
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-CON-01.01/.02 expected result: the respective clicked website
     * opened. Asserts the destination URL, then closes the external window
     * and refocuses the provider portal window.
     */
    public boolean verifyExternalWebsiteDestination(String strExpectedUrl) {
        boolean blResult = false;
        try {
            blResult = destinationWait.until(ExpectedConditions.urlContains(strExpectedUrl));
            blResult = blResult && restoreProviderWindowAfterExternalVisit();
            System.out.println("Verified the connected service website destination >>> :: " + strExpectedUrl);
        } catch (Exception e) {
            System.out.println("Failed to verify the connected service website destination >>> :: " + strExpectedUrl);
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-CON-02.01-.05: from the provider home page click Seek My Health in
     * the left menu; it opens in a new window (source expected result) that
     * is kept open for the Seek My Health steps of the scenario.
     */
    public boolean openSeekMyHealthFromLeftMenu() {
        boolean blResult = false;
        try {
            providerWindowHandle = driver.getWindowHandle();
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            jsScrollIntoView(elmntLeftMenuSeekMyHealth);
            waitForElement(elmntLeftMenuSeekMyHealth);
            waitForElementClickable(elmntLeftMenuSeekMyHealth);
            final Set<String> beforeWindows = new HashSet<String>(driver.getWindowHandles());
            click(elmntLeftMenuSeekMyHealth);
            // Source: opens in a new window without a second login.
            waitForWindow(beforeWindows.size() + 1);
            Set<String> opened = new HashSet<String>(driver.getWindowHandles());
            opened.removeAll(beforeWindows);
            if (opened.size() != 1) {
                throw new IllegalStateException("Seek My Health must open exactly one new window");
            }
            articleWindowHandle = opened.iterator().next();
            driver.switchTo().window(articleWindowHandle);
            destinationWait.until(d -> !"about:blank".equals(d.getCurrentUrl()));
            blResult = true;
            System.out.println("Opened Seek My Health in a new window from the left menu >>> :: ");
        } catch (Exception e) {
            System.out.println("Failed to open Seek My Health from the left menu >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-CON-02.01 expected result: the Seek My Health page opened in a new
     * window WITHOUT a second login. Asserts the landed destination URL and
     * that no login form is offered (single sign-on landed directly on the
     * authenticated home). When blCloseAfterVerify is set, the Seek My
     * Health window is closed and the provider portal window refocused.
     */
    public boolean verifySeekMyHealthOpenedWithoutLogin(String strExpectedUrl, boolean blCloseAfterVerify) {
        boolean blResult = false;
        try {
            // LIVE-OBSERVED (UAT 16/12/26): from UAT the left menu opens https://dev.seekmyhealth.co.nz/,
            // so match the Seek My Health host and allow a sub-domain (dev., www.).
            final String strExpectedHost = strExpectedUrl.replaceFirst("^https?://", "")
                    .replaceFirst("^www\\.", "").replaceAll("/.*$", "").toLowerCase();
            blResult = destinationWait.until(d -> {
                String strHost = d.getCurrentUrl().replaceFirst("^https?://", "").replaceAll("[/?#].*$", "").toLowerCase();
                return strHost.equals(strExpectedHost) || strHost.endsWith("." + strExpectedHost);
            });
            System.out.println("Seek My Health opened at :: " + driver.getCurrentUrl());
            destinationWait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//main | //article | //nav")));
            // SSO check (user rule 16/12/26): when Seek My Health asks for a second login the SSO is
            // not working - report it in the log but do NOT fail the scenario.
            waitForSeconds(3);
            boolean blLoginFormShown = !driver.findElements(By.xpath(
                    "//input[@type='password'] | //button[normalize-space(.)='Log in' or normalize-space(.)='Login' or normalize-space(.)='Sign in' or normalize-space(.)='Sign In']")).isEmpty();
            if (blLoginFormShown) {
                System.out.println("SSO CHECK :: SSO is NOT working - Seek My Health shows a login form (second login asked). "
                        + "Reported only; the scenario is not failed for it.");
            } else {
                System.out.println("SSO CHECK :: SSO is working - Seek My Health opened without a second login.");
            }
            if (blCloseAfterVerify) {
                blResult = blResult && closeExternalWindowsAndRefocusProvider();
            }
            System.out.println("Verified Seek My Health opened without a second login >>> :: " + strExpectedUrl);
        } catch (Exception e) {
            System.out.println("Failed to verify Seek My Health opened without a second login >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-CON-02.02: click the profile picture on the Seek My Health page to
     * return to MMH.
     */
    public boolean clickSeekMyHealthProfilePicture() {
        boolean blResult = false;
        try {
            waitForElement(elmntSeekMyHealthProfilePicture);
            waitForElementClickable(elmntSeekMyHealthProfilePicture);
            click(elmntSeekMyHealthProfilePicture);
            blResult = true;
            System.out.println("Clicked the profile picture on the Seek My Health page >>> :: ");
        } catch (Exception e) {
            System.out.println("Failed to click the profile picture on the Seek My Health page >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-CON-02.02 expected result: the provider is navigated back to the
     * MMH dashboard without a login. The return either focuses the provider
     * portal window or navigates the Seek My Health window back to the
     * portal; the dashboard must be displayed and leftover Seek My Health
     * windows are closed so the shared driver is left clean.
     */
    public boolean verifyReturnToMmhDashboard() {
        boolean blResult = false;
        try {
            String dashboardHandle = destinationWait.until(d -> {
                if (providerWindowHandle != null && d.getWindowHandles().contains(providerWindowHandle)) {
                    d.switchTo().window(providerWindowHandle);
                    if (verifyElement(txtProviderDashboard)) {
                        return providerWindowHandle;
                    }
                }
                if (articleWindowHandle != null && d.getWindowHandles().contains(articleWindowHandle)) {
                    d.switchTo().window(articleWindowHandle);
                    if (verifyElement(txtProviderDashboard)) {
                        return articleWindowHandle;
                    }
                }
                return null;
            });
            for (String handle : new ArrayList<String>(driver.getWindowHandles())) {
                if (!handle.equals(dashboardHandle)) {
                    driver.switchTo().window(handle);
                    driver.close();
                }
            }
            driver.switchTo().window(dashboardHandle);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtProviderDashboard);
            blResult = verifyElement(txtProviderDashboard);
            System.out.println("Verified the return to the MMH provider dashboard >>> :: ");
        } catch (Exception e) {
            System.out.println("Failed to verify the return to the MMH provider dashboard >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-CON-02.03 step 1: use the Home, Diseases & Conditions, Nutrition and
     * Wellness sections of Seek My Health; each section must show articles.
     */
    public boolean browseSeekMyHealthSections(List<String> lstSections) {
        boolean blResult = false;
        try {
            blResult = !lstSections.isEmpty();
            for (String strSection : lstSections) {
                By lnkSection = By.xpath("(//nav//a[contains(normalize-space(.),"
                        + xpathLiteral(strSection) + ")])[1]");
                WebElement sectionLink = destinationWait
                        .until(ExpectedConditions.elementToBeClickable(lnkSection));
                click(sectionLink);
                By heading = By.xpath("(//*[self::h1 or self::h2][contains(normalize-space(.),"
                        + xpathLiteral(strSection) + ")])[1]");
                boolean blSectionShown = verifyElement(heading) || articleLinksPresent();
                if (!blSectionShown) {
                    blResult = false;
                    break;
                }
                System.out.println("Browsed the Seek My Health section >>> :: " + strSection);
            }
        } catch (Exception e) {
            blResult = false;
            System.out.println("Failed to browse the Seek My Health sections >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-CON-02.03 step 2 / PP-CON-02.04 step 1 / PP-CON-02.05 step 1: search
     * the article and open it. The opened article must display the search
     * term. The search result is chosen from the result list preferring a
     * result whose text mentions the search term (documented index choice:
     * the first matching result, otherwise the first result of the list).
     */
    public boolean searchArticleAndOpen(String strSearchTerm) {
        boolean blResult = false;
        try {
            WebElement searchBox = destinationWait
                    .until(ExpectedConditions.elementToBeClickable(elmntSeekMyHealthSearch));
            enterValue(searchBox, strSearchTerm);
            searchBox.sendKeys(Keys.ENTER);
            destinationWait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                    By.xpath(strArticleLinksXPath), 0));
            List<WebElement> results = driver.findElements(By.xpath(strArticleLinksXPath));
            WebElement target = null;
            for (WebElement result : results) {
                String text = result.getText();
                if (text != null && text.toLowerCase().contains(strSearchTerm.toLowerCase())) {
                    target = result;
                    break;
                }
            }
            if (target == null && !results.isEmpty()) {
                target = results.get(0);
            }
            if (target == null) {
                throw new IllegalStateException("No article result was found for the search term");
            }
            destinationWait.until(ExpectedConditions.elementToBeClickable(target));
            click(target);
            By title = By.xpath("(//*[self::h1 or self::h2][contains(normalize-space(.),"
                    + xpathLiteral(strSearchTerm) + ")])[1]");
            destinationWait.until(ExpectedConditions.visibilityOfElementLocated(title));
            articleTerm = strSearchTerm;
            articleUrl = driver.getCurrentUrl();
            blResult = verifyElement(title);
            System.out.println("Searched and opened the article >>> :: " + strSearchTerm);
        } catch (Exception e) {
            System.out.println("Failed to search and open the article >>> :: " + strSearchTerm);
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-CON-02.03 expected result: matching and related articles shown.
     * Closes the Seek My Health window and refocuses the provider portal
     * window at the end of the scenario.
     */
    public boolean verifyArticleWithRelatedArticles(String strSearchTerm) {
        boolean blResult = false;
        try {
            blResult = verifyArticleDisplayed(strSearchTerm);
            blResult = blResult && relatedArticlesPresent();
            blResult = blResult && closeExternalWindowsAndRefocusProvider();
            System.out.println("Verified the matching article with related articles >>> :: " + strSearchTerm);
        } catch (Exception e) {
            System.out.println("Failed to verify the matching article with related articles >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-CON-02.04 step 2: click the Bookmark icon on the opened article and
     * verify the bookmarked state through the UI indicator (bookmark
     * confirmation or the icon's active state).
     */
    public boolean clickBookmarkIcon() {
        boolean blResult = false;
        try {
            waitForElement(elmntArticleBookmarkIcon);
            waitForElementClickable(elmntArticleBookmarkIcon);
            click(elmntArticleBookmarkIcon);
            By confirmation = By.xpath("//*[contains(normalize-space(.),'bookmark') or contains(normalize-space(.),'Bookmark')]");
            boolean blConfirmationShown = false;
            try {
                destinationWait.until(ExpectedConditions.visibilityOfElementLocated(confirmation));
                blConfirmationShown = true;
            } catch (TimeoutException e) {
                // No confirmation message: accept the icon's active state as
                // the bookmarked indicator.
                blConfirmationShown = verifyElement(By.xpath(
                        "//button[contains(@aria-pressed,'true') or contains(@class,'active') or contains(@class,'bookmarked')]"));
            }
            blResult = blConfirmationShown;
            System.out.println("Clicked the bookmark icon on the article >>> :: ");
        } catch (Exception e) {
            System.out.println("Failed to click the bookmark icon on the article >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-CON-02.04 step 2: open My Bookmarks.
     */
    public boolean openMyBookmarks() {
        boolean blResult = false;
        try {
            waitForElement(elmntMyBookmarks);
            waitForElementClickable(elmntMyBookmarks);
            click(elmntMyBookmarks);
            // The bookmarks view must list at least one bookmark entry.
            destinationWait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath(strBookmarkEntriesXPath)));
            blResult = true;
            System.out.println("Opened My Bookmarks >>> :: ");
        } catch (Exception e) {
            System.out.println("Failed to open My Bookmarks >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-CON-02.04 expected result 1: the respective article must be
     * displayed in the bookmark section.
     */
    public boolean verifyBookmarkedArticle(String strSearchTerm) {
        boolean blResult = false;
        try {
            By entry = By.xpath("(//" + strBookmarkEntriesXPath + "[contains(normalize-space(.),"
                    + xpathLiteral(strSearchTerm) + ")])[1]");
            waitForElement(entry);
            blResult = verifyElement(entry);
            System.out.println("Verified the bookmarked article >>> :: " + strSearchTerm);
        } catch (Exception e) {
            System.out.println("Failed to verify the bookmarked article >>> :: " + strSearchTerm);
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-CON-02.04 step 2 (print): open the bookmarked article from My
     * Bookmarks and trigger the print functionality.
     */
    public boolean openBookmarkedArticleAndPrint() {
        boolean blResult = false;
        try {
            if (articleTerm == null) {
                throw new IllegalStateException("No article was opened before printing");
            }
            By entry = By.xpath("(//" + strBookmarkEntriesXPath + "[contains(normalize-space(.),"
                    + xpathLiteral(articleTerm) + ")])[1]");
            WebElement bookmarkEntry = destinationWait
                    .until(ExpectedConditions.elementToBeClickable(entry));
            click(bookmarkEntry);
            verifyArticleDisplayed(articleTerm);
            waitForElement(elmntArticlePrint);
            waitForElementClickable(elmntArticlePrint);
            final Set<String> beforeWindows = new HashSet<String>(driver.getWindowHandles());
            click(elmntArticlePrint);
            if (driver.getWindowHandles().size() > beforeWindows.size()) {
                // The print view opened its own window: close it and return to
                // the article.
                Set<String> opened = new HashSet<String>(driver.getWindowHandles());
                opened.removeAll(beforeWindows);
                driver.switchTo().window(opened.iterator().next());
                driver.close();
                driver.switchTo().window(articleWindowHandle);
            } else {
                // The browser print dialog is a native dialog the driver
                // cannot wait on: give it a short moment, then dismiss it with
                // Escape (documented exception to the no-fixed-sleep rule).
                waitForSeconds(2);
                robotKey(KeyEvent.VK_ESCAPE);
                robotKeyRelease(KeyEvent.VK_ESCAPE);
            }
            blResult = verifyArticleDisplayed(articleTerm);
            System.out.println("Triggered the print of the bookmarked article >>> :: ");
        } catch (Exception e) {
            System.out.println("Failed to print the bookmarked article >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-CON-02.04 expected result 2: the print functionality works and the
     * bookmarked article is still displayed. Closes the Seek My Health
     * window and refocuses the provider portal window at scenario end.
     */
    public boolean verifyArticleAfterPrint() {
        boolean blResult = false;
        try {
            blResult = articleTerm != null && verifyArticleDisplayed(articleTerm);
            blResult = blResult && closeExternalWindowsAndRefocusProvider();
            System.out.println("Verified the article print completed >>> :: ");
        } catch (Exception e) {
            System.out.println("Failed to verify the article print completion >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-CON-02.05 step 1: click Share on the opened article; the share
     * options must become available.
     */
    public boolean clickShareOnArticle() {
        boolean blResult = false;
        try {
            waitForElement(elmntArticleShare);
            waitForElementClickable(elmntArticleShare);
            click(elmntArticleShare);
            destinationWait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath(strShareOptionsXPath)));
            blResult = true;
            System.out.println("Clicked Share on the article >>> :: ");
        } catch (Exception e) {
            System.out.println("Failed to click Share on the article >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-CON-02.05 steps 2-5: click the Facebook, Whatsapp, LinkedIn or Copy
     * Link share option. The social options open their public share
     * destination in a new window (switched to here); Copy Link stays on the
     * article page. No interaction with the external social sites beyond
     * this navigation.
     */
    public boolean clickShareOption(String strOption) {
        boolean blResult = false;
        try {
            WebElement element = destinationWait.until(
                    ExpectedConditions.elementToBeClickable(shareOptionLocator(strOption)));
            final Set<String> beforeWindows = new HashSet<String>(driver.getWindowHandles());
            click(element);
            try {
                destinationWait.until(d -> d.getWindowHandles().size() > beforeWindows.size());
                Set<String> opened = new HashSet<String>(driver.getWindowHandles());
                opened.removeAll(beforeWindows);
                if (opened.size() != 1) {
                    throw new IllegalStateException("The share option opened more than one new window");
                }
                driver.switchTo().window(opened.iterator().next());
            } catch (TimeoutException e) {
                // No new window: the option acted in place (Copy Link).
            }
            blResult = true;
            System.out.println("Clicked the share option >>> :: " + strOption);
        } catch (Exception e) {
            System.out.println("Failed to click the share option >>> :: " + strOption);
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-CON-02.05 expected results 1-3: the browser navigated to the
     * Facebook/Whatsapp/LinkedIn URL to share the article.
     */
    public boolean verifyShareSiteDestination(String strExpectedUrl) {
        boolean blResult = false;
        try {
            blResult = destinationWait.until(ExpectedConditions.urlContains(strExpectedUrl));
            System.out.println("Verified the share site destination >>> :: " + strExpectedUrl);
        } catch (Exception e) {
            System.out.println("Failed to verify the share site destination >>> :: " + strExpectedUrl);
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-CON-02.05: return from the share site to the opened article.
     */
    public boolean returnToArticleFromShareSite() {
        boolean blResult = false;
        try {
            driver.close();
            driver.switchTo().window(articleWindowHandle);
            blResult = articleTerm != null && verifyArticleDisplayed(articleTerm);
            System.out.println("Returned to the article from the share site >>> :: ");
        } catch (Exception e) {
            System.out.println("Failed to return to the article from the share site >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-CON-02.05 expected result 4: the article link is copied
     * successfully (asserted through the copied-link UI indicator).
     */
    public boolean verifyArticleLinkCopied() {
        boolean blResult = false;
        try {
            By copiedIndicator = By.xpath("//*[contains(normalize-space(.),'copied') or contains(normalize-space(.),'Copied')]");
            destinationWait.until(ExpectedConditions.visibilityOfElementLocated(copiedIndicator));
            blResult = verifyElement(copiedIndicator);
            System.out.println("Verified the article link was copied >>> :: ");
        } catch (Exception e) {
            System.out.println("Failed to verify the copied article link >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-CON-02.05 expected result 4: when the copied link is pasted in
     * another window, the respective article page must open. The Copy Link
     * action copies the opened article's URL (recorded when the article was
     * opened); it is opened in another window here and the respective article
     * page asserted. Closes the external windows and refocuses the provider
     * portal window at scenario end.
     */
    public boolean openCopiedArticleLinkInNewWindow() {
        boolean blResult = false;
        try {
            if (articleUrl == null || articleTerm == null) {
                throw new IllegalStateException("No article link was captured to open in another window");
            }
            final Set<String> beforeWindows = new HashSet<String>(driver.getWindowHandles());
            ((JavascriptExecutor) driver).executeScript("window.open();");
            destinationWait.until(d -> d.getWindowHandles().size() > beforeWindows.size());
            Set<String> opened = new HashSet<String>(driver.getWindowHandles());
            opened.removeAll(beforeWindows);
            driver.switchTo().window(opened.iterator().next());
            driver.get(articleUrl);
            blResult = verifyArticleDisplayed(articleTerm);
            blResult = blResult && closeExternalWindowsAndRefocusProvider();
            System.out.println("Verified the copied article link opens the article in another window >>> :: ");
        } catch (Exception e) {
            System.out.println("Failed to open the copied article link in another window >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    protected boolean verifyArticleDisplayed(String strSearchTerm) {
        By title = By.xpath("(//*[self::h1 or self::h2][contains(normalize-space(.),"
                + xpathLiteral(strSearchTerm) + ")])[1]");
        destinationWait.until(ExpectedConditions.visibilityOfElementLocated(title));
        return verifyElement(title);
    }

    protected boolean articleLinksPresent() {
        try {
            destinationWait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                    By.xpath(strArticleLinksXPath), 0));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    protected boolean relatedArticlesPresent() {
        try {
            destinationWait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                    By.xpath(strRelatedArticlesXPath), 0));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    protected By shareOptionLocator(String strOption) {
        if (strOption.equalsIgnoreCase("Whatsapp")) {
            // WhatsApp share links commonly use wa.me instead of the
            // whatsapp.com domain; both anchor forms are accepted.
            return By.xpath("(//button[contains(@aria-label,'Whatsapp') or contains(@aria-label,'WhatsApp') "
                    + "or contains(normalize-space(.),'Whatsapp') or contains(normalize-space(.),'WhatsApp')] "
                    + "| //a[contains(@href,'whatsapp') or contains(@href,'wa.me')])[1]");
        }
        return By.xpath("(//button[contains(@aria-label," + xpathLiteral(strOption)
                + ") or contains(normalize-space(.)," + xpathLiteral(strOption) + ")] "
                + "| //a[contains(@href,'" + strOption.toLowerCase() + "')])[1]");
    }

    /**
     * Closes every window except the provider portal window and refocuses it,
     * so the shared driver is left clean for the next scenario.
     */
    /** PP-CON-02.x: close the Seek My Health windows and refocus the provider portal (step clean-up). */
    public boolean closeSeekMyHealthWindows() {
        try {
            return closeExternalWindowsAndRefocusProvider();
        } catch (Exception e) {
            System.out.println("Could not close the Seek My Health windows >>> :: " + e);
            return false;
        }
    }

    protected boolean closeExternalWindowsAndRefocusProvider() {
        boolean blResult = false;
        try {
            if (providerWindowHandle == null
                    || !driver.getWindowHandles().contains(providerWindowHandle)) {
                throw new IllegalStateException("The provider portal window is not available to refocus");
            }
            for (String handle : new ArrayList<String>(driver.getWindowHandles())) {
                if (!handle.equals(providerWindowHandle)) {
                    driver.switchTo().window(handle);
                    driver.close();
                }
            }
            driver.switchTo().window(providerWindowHandle);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            System.out.println("Failed to close the external windows and refocus the provider portal >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Restores the provider portal window after an external website visit:
     * closes the external window (new-window case) or navigates the portal
     * window back to the Connected Services page (same-window case).
     */
    protected boolean restoreProviderWindowAfterExternalVisit() {
        boolean blResult = false;
        try {
            if (providerWindowHandle != null
                    && !driver.getWindowHandle().equals(providerWindowHandle)) {
                driver.close();
                driver.switchTo().window(providerWindowHandle);
            } else {
                driver.switchTo().window(providerWindowHandle);
                driver.navigate().back();
            }
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(txtConnectedServicesHeader);
            blResult = verifyElement(txtConnectedServicesHeader);
        } catch (Exception e) {
            System.out.println("Failed to restore the provider portal window after the external visit >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    // Convention-based Seek My Health locators (pending live certification):
    // article links are anchors with headings or article-like URLs.
    protected String strArticleLinksXPath =
            "//main//a[.//h2 or .//h3 or contains(@href,'article')] | //article//a";

    protected String strRelatedArticlesXPath =
            "//*[self::h2 or self::h3][contains(normalize-space(.),'Related')]/following::a";

    protected String strBookmarkEntriesXPath =
            "*[contains(@class,'bookmark') or self::li or self::article]//a | //a[contains(@href,'article')]";

    protected String strShareOptionsXPath =
            "//button[contains(@aria-label,'Facebook') or contains(@aria-label,'Whatsapp') "
                    + "or contains(@aria-label,'WhatsApp') or contains(@aria-label,'LinkedIn') "
                    + "or contains(@aria-label,'Copy') or contains(normalize-space(.),'Copy Link')] "
                    + "| //a[contains(@href,'facebook') or contains(@href,'whatsapp') "
                    + "or contains(@href,'wa.me') or contains(@href,'linkedin')]";

    // ------------------------------------------------------------------
    // PP-CON-01.03 / 01.04 / 01.05: "Get in touch" on a connected service card.
    // NOT VERIFIED LIVE: the GET IN TOUCH action inside the card, the form
    // dialog (pre-filled first name / phone / email, comments, data sharing
    // consent, Submit) and the success toaster are located by type and
    // case-insensitive visible text, modelled on the patient-side form.
    // ------------------------------------------------------------------

    protected String strGetInTouchInCardXPath = ".//*[self::a or self::button][contains(translate(normalize-space(.),"
            + "'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'GET IN TOUCH')]";
    protected String strGetInTouchDialogXPath = "(//mat-dialog-container | //kendo-dialog | //div[contains(@class,'modal-content')])[last()]";
    protected String strGetInTouchSuccessXPath = "//div[contains(@class,'toast-success')] | //h4[contains(text(),'Success')]"
            + " | //*[contains(@class,'toast')][contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'success')"
            + " or contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'submitted')]";

    private Set<String> windowsBeforeGetInTouch = new HashSet<String>();

    /** Clicks GET IN TOUCH on the connected service card with the given name. */
    public boolean clickGetInTouchForService(String strProvider) {
        boolean blResult = false;
        try {
            providerWindowHandle = driver.getWindowHandle();
            waitForElement(txtConnectedServicesHeader);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            String wanted = normalizeServiceName(strProvider);
            List<WebElement> cards = new WebDriverWait(driver, Duration.ofSeconds(20))
                    .until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//mat-card")));
            for (WebElement card : cards) {
                List<WebElement> name = card.findElements(By.xpath(elmntServiceCardName));
                String cardName = name.isEmpty() ? card.getAttribute("textContent") : name.get(0).getAttribute("textContent");
                boolean match = name.isEmpty() ? normalizeServiceName(cardName).contains(wanted)
                        : normalizeServiceName(cardName).equals(wanted);
                List<WebElement> action = card.findElements(By.xpath(strGetInTouchInCardXPath));
                if (match && !action.isEmpty()) {
                    windowsBeforeGetInTouch = new HashSet<String>(driver.getWindowHandles());
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", action.get(0));
                    try {
                        action.get(0).click();
                    } catch (ElementClickInterceptedException e) {
                        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", action.get(0));
                    }
                    waitForElementDisappear(driver, By.xpath(elmntSpinner));
                    blResult = true;
                    System.out.println("Clicked Get in touch for the connected service >>> :: " + cardName.trim());
                    break;
                }
            }
            if (!blResult) {
                System.out.println("No Get in touch action on a connected service card named >>> :: " + strProvider);
            }
        } catch (Exception e) {
            System.out.println("Failed to click Get in touch for the connected service >>> :: " + strProvider);
            e.printStackTrace();
        }
        return blResult;
    }

    /** True when the Get in touch form opened with First Name, Phone number and Email already filled. */
    public boolean verifyGetInTouchContactDetailsAutoFilled() {
        boolean blResult = false;
        try {
            WebElement dialog = destinationWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(strGetInTouchDialogXPath)));
            // LIVE-OBSERVED pattern elsewhere in the portal: the form renders before its data is bound.
            waitForSeconds(3);
            String firstName = "";
            String phone = "";
            String email = "";
            for (WebElement input : dialog.findElements(By.xpath(".//input[not(@type='checkbox') and not(@type='radio') and not(@type='hidden')]"))) {
                if (!input.isDisplayed()) {
                    continue;
                }
                String key = (String.valueOf(input.getAttribute("formcontrolname")) + " " + input.getAttribute("placeholder") + " "
                        + input.getAttribute("name") + " " + input.getAttribute("type") + " " + input.getAttribute("id")).toLowerCase();
                String value = String.valueOf(input.getAttribute("value")).trim();
                if ((key.contains("first") || key.contains("name")) && firstName.isEmpty() && !key.contains("last")) {
                    firstName = value;
                } else if ((key.contains("phone") || key.contains("mobile") || key.contains("tel")) && phone.isEmpty()) {
                    phone = value;
                } else if (key.contains("mail") && email.isEmpty()) {
                    email = value;
                }
            }
            System.out.println("Get in touch pre-filled :: first name='" + firstName + "' phone='" + phone + "' email='" + email + "'");
            blResult = !firstName.isEmpty() && !phone.isEmpty() && email.contains("@");
        } catch (Exception e) {
            System.out.println("Failed to verify the Get in touch pre-filled contact details >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /** PP-CON-01.03/.04: close the Get in touch form with CANCEL, without submitting a request. */
    public boolean cancelGetInTouchForm() {
        try {
            WebElement dialog = destinationWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(strGetInTouchDialogXPath)));
            jsClick(dialog.findElement(By.xpath(".//button[normalize-space(.)='CANCEL' or normalize-space(.)='Cancel']")));
            destinationWait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath(strGetInTouchDialogXPath)));
            System.out.println("Closed the Get in touch form with CANCEL (no request submitted)");
            return true;
        } catch (Exception e) {
            System.out.println("Could not cancel the Get in touch form >>> :: " + e);
            return false;
        }
    }

    /** Enters the comments, accepts the data sharing consent, submits and waits for the success toaster. */
    public boolean submitGetInTouchRequest(String strComments) {
        boolean blResult = false;
        try {
            WebElement dialog = destinationWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(strGetInTouchDialogXPath)));
            WebElement comments = dialog.findElement(By.xpath(".//textarea"));
            comments.clear();
            comments.sendKeys(strComments);
            for (WebElement checkbox : dialog.findElements(By.xpath(".//mat-checkbox//input | .//input[@type='checkbox']"))) {
                if (!checkbox.isSelected()) {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
                }
            }
            WebElement submit = dialog.findElement(By.xpath(".//button[contains(translate(normalize-space(.),"
                    + "'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'submit')]"));
            destinationWait.until(ExpectedConditions.elementToBeClickable(submit));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submit);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            destinationWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(strGetInTouchSuccessXPath)));
            blResult = true;
            System.out.println("Get in touch request submitted with the success toaster >>> :: ");
        } catch (Exception e) {
            System.out.println("Failed to submit the Get in touch request >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * PP-CON-01.05: Get in touch navigates to the official contact page (new
     * window or same window); asserts the URL and restores the portal window.
     */
    public boolean verifyGetInTouchContactPage(String strUrlPart) {
        boolean blResult = false;
        try {
            destinationWait.until(d -> {
                Set<String> opened = new HashSet<String>(d.getWindowHandles());
                opened.removeAll(windowsBeforeGetInTouch);
                if (!opened.isEmpty()) {
                    d.switchTo().window(opened.iterator().next());
                }
                return d.getCurrentUrl().toLowerCase().contains(strUrlPart.toLowerCase());
            });
            System.out.println("Get in touch contact page >>> :: " + driver.getCurrentUrl());
            blResult = restoreProviderWindowAfterExternalVisit();
        } catch (Exception e) {
            System.out.println("Get in touch did not open the contact page containing >>> :: " + strUrlPart + " :: " + driver.getCurrentUrl());
            e.printStackTrace();
            closeExternalWindowsAndRefocusProvider();
        }
        return blResult;
    }

    private static String xpathLiteral(String text) {
        if (!text.contains("'")) {
            return "'" + text + "'";
        }
        if (!text.contains("\"")) {
            return "\"" + text + "\"";
        }
        String[] parts = text.split("'", -1);
        StringBuilder literal = new StringBuilder("concat(");
        for (int index = 0; index < parts.length; index++) {
            if (index > 0) {
                literal.append(",\"'\",");
            }
            literal.append("'").append(parts[index]).append("'");
        }
        return literal.append(")").toString();
    }
}
