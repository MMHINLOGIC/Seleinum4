package Happy_Path_Patient_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

/**
 * Header Language menu (English / Māori).
 * Covers checklist case HP-DSH-05.
 */
public class Language extends BasePage {

    public Language(WebDriver driver) {
        super(driver);
    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    @FindBy(how = How.XPATH, using = "//button[@mattooltip='Select language' or contains(@class,'margin-lang-btn')]")
    protected WebElement btnLanguageMenu;

    protected String elmntLanguageOption =
            "//div[contains(@class,'cdk-overlay-pane')]//button[@role='menuitem'][normalize-space()='<<REPLACEMENT>>']";

    protected String elmntLeftMenuItem = "//a[contains(@class,'menu-header')][contains(normalize-space(),'<<REPLACEMENT>>')]";

    /** Selects a language from the header Language menu. */
    public boolean selectLanguage(String strLanguage) {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForElementClickable(btnLanguageMenu);
        jsClick(btnLanguageMenu);
        WebElement option = waitForElement(By.xpath(elmntLanguageOption.replace("<<REPLACEMENT>>", strLanguage)), 30);
        jsClick(option);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return true;
    }

    /** Returns true when the left menu shows the given (translated) item text. */
    public boolean verifyMenuTextShown(String strMenuText) {
        WebElement item = waitForElement(By.xpath(elmntLeftMenuItem.replace("<<REPLACEMENT>>", strMenuText)), 30);
        System.out.println(">>> Left menu shows '" + strMenuText + "' :: " + item.isDisplayed());
        return item.isDisplayed();
    }
}
