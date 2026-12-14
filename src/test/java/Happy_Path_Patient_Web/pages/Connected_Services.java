package Happy_Path_Patient_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * Connected Services > Get in touch (HP-CS-02.01 Access Community Health, 02.02 Total Care Health Services,
 * 02.03 Skin Institute). The GET IN TOUCH button follows the provider's website link, matched on its href as in
 * HomePage (elmntaccessGetInTouchButton / elmnttotalcarehealthGetInTouchButton).
 *
 * NOT VERIFIED LIVE: the Get in touch form fields (name, phone, email, comments, data sharing, Submit) are
 * located inside the open dialog by type and visible text.
 */
public class Connected_Services extends BasePage {

    public Connected_Services(WebDriver driver) {
        super(driver);
    }

    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";
    protected String btnGetInTouch = "(//a[@href='<<REPLACEMENT>>']//following::a[contains(translate(normalize-space(.),'" + LOWER + "','" + UPPER + "'),'GET IN TOUCH')])[1]";
    protected String elmntDialog = "//mat-dialog-container | //kendo-dialog | //div[contains(@class,'modal-content')]";
    protected String txtDialogInputs = "(" + elmntDialog + ")//input[not(@type='checkbox') and not(@type='radio') and not(@type='hidden') and not(@type='file')]";
    protected String txtComments = "(" + elmntDialog + ")//textarea";
    protected String chkDataSharing = "(" + elmntDialog + ")//mat-checkbox//input | (" + elmntDialog + ")//input[@type='checkbox']";
    protected String btnSubmit = "(" + elmntDialog + ")//button[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'submit')]";
    protected String elmntSuccess = "//h4[contains(text(),'Success!')] | //*[contains(@class,'toast')][contains(translate(.,'" + UPPER + "','" + LOWER + "'),'success') or contains(translate(.,'" + UPPER + "','" + LOWER + "'),'submitted')]";

    /** Clicks GET IN TOUCH under the provider whose website link is the given href. */
    public boolean clickGetInTouch(String strProviderHref) {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        WebElement button = waitForElement(By.xpath(btnGetInTouch.replace("<<REPLACEMENT>>", strProviderHref)), 60);
        jsScrollIntoView(button);
        jsClick(button);
        waitForSeconds(3);
        return true;
    }

    /** Returns true when the Get in touch form opened with name, phone and email already filled. */
    public boolean verifyContactDetailsAutoFilled() {
        waitForElementToAppear(driver, By.xpath(elmntDialog), 30);
        // The profile values are bound after the dialog renders: give the e-mail up to 15s to be filled in.
        try {
            new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(15)).until(d ->
                    d.findElements(By.xpath(txtDialogInputs)).stream()
                            .anyMatch(e -> String.valueOf(e.getAttribute("value")).contains("@")));
        } catch (org.openqa.selenium.TimeoutException e) {
            System.out.println(">>> Get in touch fields still empty after 15s");
        }
        List<String> lstValues = new ArrayList<>();
        for (WebElement input : driver.findElements(By.xpath(txtDialogInputs))) {
            if (input.isDisplayed()) {
                lstValues.add(String.valueOf(input.getAttribute("value")).trim());
            }
        }
        System.out.println(">>> Get in touch pre-filled values :: " + lstValues);
        long lnFilled = lstValues.stream().filter(s -> !s.isEmpty()).count();
        boolean blEmail = lstValues.stream().anyMatch(s -> s.contains("@"));
        return lnFilled >= 3 && blEmail;
    }

    /** Enters the comments, accepts data sharing, submits and returns true when the success message is shown. */
    public boolean submitGetInTouch(String strComments) {
        WebElement comments = waitForElement(By.xpath(txtComments), 30);
        comments.clear();
        comments.sendKeys(strComments);
        for (WebElement checkbox : driver.findElements(By.xpath(chkDataSharing))) {
            if (!checkbox.isSelected()) {
                jsClick(checkbox);
            }
        }
        jsClick(waitForElementClickable(By.xpath(btnSubmit)));
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        boolean blSuccess = waitForElementToAppear(driver, By.xpath(elmntSuccess), 60);
        System.out.println(">>> Get in touch submitted = " + blSuccess);
        return blSuccess;
    }

    /** Returns true when a new tab opens on a page whose URL contains the given text (e.g. the Skin Institute contact page). */
    public boolean verifyContactPageOpened(String strUrlPart) {
        String strMain = driver.getWindowHandle();
        boolean blOpened;
        try {
            new WebDriverWait(driver, Duration.ofSeconds(30)).until(d -> d.getWindowHandles().size() > 1);
            List<String> lstWindows = new ArrayList<>(driver.getWindowHandles());
            driver.switchTo().window(lstWindows.get(lstWindows.size() - 1));
            blOpened = new WebDriverWait(driver, Duration.ofSeconds(30)).until(d -> d.getCurrentUrl().toLowerCase().contains(strUrlPart.toLowerCase()));
            System.out.println(">>> Contact page :: " + driver.getCurrentUrl());
            driver.close();
        } catch (Exception e) {
            System.out.println(">>> Contact page did not open :: " + e.getMessage());
            blOpened = false;
        }
        driver.switchTo().window(strMain);
        return blOpened;
    }
}
