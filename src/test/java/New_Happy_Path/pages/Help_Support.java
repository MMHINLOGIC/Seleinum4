package New_Happy_Path.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Help & Support page (Question to My Health Centre, FAQs, Help with Manage My Health) and the
 * Technical Support link on the Sign In page. Covers checklist cases HP-HS-01, HP-HS-03.01 and HP-HS-03.09.
 */
public class Help_Support extends BasePage {

    public Help_Support(WebDriver driver) {
        super(driver);
    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    @FindBy(how = How.XPATH, using = "//a[contains(@class,'menu-header')][@routerlink='/pages/support-and-help-centre']")
    protected WebElement lnkHelpSupportMenu;

    protected String strHelpSupportPath = "pages/support-and-help-centre";

    protected String elmntSupportCard =
            "//div[contains(@class,'contact-support-header')][normalize-space()='<<REPLACEMENT>>']/ancestor::mat-card[1]";

    protected String strSignInPath = "/authentication/login";

    protected String elmntSignInLink = "//a[normalize-space()='<<REPLACEMENT>>']";

    protected String elmntPageText = "//*[normalize-space(text())='<<REPLACEMENT>>']";

    /** Opens Help & Support from the left menu. */
    public boolean openHelpSupport() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForElementClickable(lnkHelpSupportMenu);
        jsClick(lnkHelpSupportMenu);
        boolean blOnPage = verifyURLContains(strHelpSupportPath);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return blOnPage;
    }

    /** Clicks a Help & Support option card, e.g. 'Question to My Health Centre'. */
    public boolean selectSupportOption(String strOption) {
        WebElement card = waitForElement(By.xpath(elmntSupportCard.replace("<<REPLACEMENT>>", strOption)), 30);
        jsClick(card);
        return true;
    }

    /** Returns true when the browser leaves Help & Support for a page whose URL contains the given text. */
    public boolean verifyLandedOn(String strUrlPart) {
        boolean blLanded = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(60))
                .until(ExpectedConditions.urlContains(strUrlPart));
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        System.out.println(">>> Landed on :: " + driver.getCurrentUrl());
        return blLanded;
    }

    /** Ends the portal session (cookies and browser storage) and opens the Sign In page. */
    public boolean openSignInPageSignedOut() {
        String strOrigin = driver.getCurrentUrl().replaceAll("^(https?://[^/]+).*$", "$1");
        driver.manage().deleteAllCookies();
        ((JavascriptExecutor) driver).executeScript("window.localStorage.clear(); window.sessionStorage.clear();");
        driver.get(strOrigin + strSignInPath);
        return waitForElement(By.xpath(elmntSignInLink.replace("<<REPLACEMENT>>", "Technical Support")), 60).isDisplayed();
    }

    /** Clicks a link on the Sign In page, e.g. 'Technical Support'. */
    public boolean clickSignInPageLink(String strLinkText) {
        jsClick(waitForElement(By.xpath(elmntSignInLink.replace("<<REPLACEMENT>>", strLinkText)), 30));
        return true;
    }

    /** Returns true when the support page opens with its content and the browser is not sent to sign-in or two-step verification. */
    public boolean verifySupportPageWithoutSignIn(String strUrlPart, String strPageText) {
        boolean blUrl = verifyLandedOn(strUrlPart);
        boolean blContent = waitForElement(By.xpath(elmntPageText.replace("<<REPLACEMENT>>", strPageText)), 60).isDisplayed();
        waitForSeconds(3);
        String strUrl = driver.getCurrentUrl().toLowerCase();
        boolean blNotRedirected = strUrl.contains(strUrlPart.toLowerCase()) && !strUrl.contains("authentication/login")
                && !strUrl.contains("two-step") && !strUrl.contains("otp");
        System.out.println(">>> Support page :: url=" + blUrl + " content=" + blContent + " notRedirected=" + blNotRedirected);
        return blUrl && blContent && blNotRedirected;
    }
}
