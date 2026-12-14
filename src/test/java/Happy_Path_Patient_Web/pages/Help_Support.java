package Happy_Path_Patient_Web.pages;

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
        // LIVE-OBSERVED (12 Dec 2026): after 'Access frequently asked questions' the page stays under a loading
        // overlay on the same URL, so the next scenario's menu click changes nothing; reload to start clean.
        if (driver.getCurrentUrl().contains(strHelpSupportPath)) {
            driver.navigate().refresh();
        }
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

    /* ======================= Help with MMH virtual assistant (HP-HS-02) and footer Code of Conduct (HP-HS-03.06) =======================
       NOT VERIFIED LIVE: the virtual assistant question box, answer feedback buttons, support request form and the
       Code of Conduct link are located by visible text. */

    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";

    protected String txtAssistantQuestion = "//textarea | //input[@type='text'][contains(translate(@placeholder,'" + UPPER + "','" + LOWER + "'),'question') or contains(translate(@placeholder,'" + UPPER + "','" + LOWER + "'),'ask') or contains(translate(@placeholder,'" + UPPER + "','" + LOWER + "'),'type')]";
    protected String btnByTextContains = "//*[self::button or self::a][contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'<<REPLACEMENT>>')]";
    /* Expected texts must not contain an apostrophe (XPath string literal). */
    protected String elmntTextShown = "//*[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'<<REPLACEMENT>>')][not(*[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'<<REPLACEMENT>>')])]";
    protected String txtFileInput = "//input[@type='file']";
    protected String strImagesFolder = System.getProperty("user.dir") + java.io.File.separator + "config" + java.io.File.separator + "Images" + java.io.File.separator;

    /** Help with MMH: types the question, sends it and returns true when an answer is shown with the feedback buttons. */
    public boolean askVirtualAssistant(String strQuestion) {
        WebElement question = firstVisible(txtAssistantQuestion, 60);
        question.clear();
        question.sendKeys(strQuestion);
        WebElement send = firstVisible(btnByTextContains.replace("<<REPLACEMENT>>", "send") + " | " + btnByTextContains.replace("<<REPLACEMENT>>", "ask"), 10);
        if (send != null) {
            jsClick(send);
        } else {
            question.sendKeys(org.openqa.selenium.Keys.ENTER);
        }
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        boolean blAnswered = firstVisible(btnByTextContains.replace("<<REPLACEMENT>>", "it helped"), 90) != null;
        System.out.println(">>> Virtual assistant answered :: " + strQuestion + " = " + blAnswered);
        return blAnswered;
    }

    /** Clicks an answer feedback or follow-up button by its text, e.g. 'Yes, it helped', 'No, I still need help', 'Go to Dashboard'. */
    public boolean clickAssistantButton(String strButton) {
        WebElement button = firstVisible(btnByTextContains.replace("<<REPLACEMENT>>", strButton.toLowerCase()), 30);
        if (button == null) {
            System.out.println(">>> Button not shown :: " + strButton);
            return false;
        }
        jsClick(button);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForSeconds(2);
        return true;
    }

    /** Returns true when the text (case-insensitive) is shown, e.g. 'glad we could help' or 'Support Request Submitted'. */
    public boolean verifyTextShown(String strText) {
        boolean blShown = firstVisible(elmntTextShown.replace("<<REPLACEMENT>>", strText.toLowerCase()), 60) != null;
        System.out.println(">>> Text shown :: " + strText + " = " + blShown);
        return blShown;
    }

    /** Still need help: enters the problem, attaches the file from config/Images when one is given, and submits the support request. */
    public boolean submitSupportRequest(String strProblem, String strFileName) {
        java.util.List<WebElement> lstText = driver.findElements(By.xpath("//textarea"));
        WebElement problem = null;
        for (WebElement textArea : lstText) {
            if (textArea.isDisplayed()) {
                problem = textArea;
            }
        }
        if (problem == null) {
            System.out.println(">>> Problem description box not shown");
            return false;
        }
        problem.clear();
        problem.sendKeys(strProblem);
        if (strFileName != null && !strFileName.isBlank()) {
            driver.findElement(By.xpath(txtFileInput)).sendKeys(strImagesFolder + strFileName);
            waitForSeconds(3);
        }
        return clickAssistantButton("submit support request");
    }

    /** Footer > Terms of Use (new tab) > Code of Conduct: returns true when the Code of Conduct page opens. */
    public boolean openCodeOfConductFromFooter(String strUrlPart) {
        String strMain = driver.getWindowHandle();
        WebElement termsOfUse = waitForElement(By.xpath("//a[contains(text(),'Terms of Use')]"), 30);
        jsScrollIntoView(termsOfUse);
        jsClick(termsOfUse);
        waitForSeconds(3);
        java.util.List<String> lstWindows = new java.util.ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(lstWindows.get(lstWindows.size() - 1));
        boolean blOpened = false;
        try {
            WebElement codeOfConduct = firstVisible("//a[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'code of conduct')]", 60);
            int inWindowsBefore = driver.getWindowHandles().size();
            jsClick(codeOfConduct);
            waitForSeconds(3);
            if (driver.getWindowHandles().size() > inWindowsBefore) {
                java.util.List<String> lstNow = new java.util.ArrayList<>(driver.getWindowHandles());
                driver.switchTo().window(lstNow.get(lstNow.size() - 1));
            }
            blOpened = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(30))
                    .until(d -> d.getCurrentUrl().toLowerCase().contains(strUrlPart.toLowerCase()));
            System.out.println(">>> Code of Conduct page :: " + driver.getCurrentUrl());
        } catch (Exception e) {
            System.out.println(">>> Code of Conduct page did not open :: " + e.getMessage());
        }
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(strMain)) {
                driver.switchTo().window(handle);
                driver.close();
            }
        }
        driver.switchTo().window(strMain);
        return blOpened;
    }

    /* First displayed element for the XPath within the timeout, or null. */
    private WebElement firstVisible(String strXpath, int inSeconds) {
        try {
            return new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(inSeconds)).until(d -> {
                for (WebElement element : d.findElements(By.xpath(strXpath))) {
                    if (element.isDisplayed()) {
                        return element;
                    }
                }
                return null;
            });
        } catch (Exception e) {
            return null;
        }
    }
}
