package Happy_Path_Patient_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Header Global Search (Navigation Search) on the patient portal.
 * Covers checklist cases HP-DSH-04.01, HP-DSH-04.02 and HP-DSH-04.03.
 */
public class Global_Search extends BasePage {

    public Global_Search(WebDriver driver) {
        super(driver);
    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    /* Desktop header search box: an Angular Material autocomplete combobox. */
    @FindBy(how = How.XPATH, using = "//div[contains(@class,'desk-search')]//input[@placeholder='Navigation Search']")
    protected WebElement txtGlobalSearch;

    @FindBy(how = How.XPATH, using = "//div[contains(@class,'desk-search')]//button[contains(@class,'closeButton')]")
    protected WebElement btnClearGlobalSearch;

    /* Result list rendered in the autocomplete overlay. */
    protected String elmntSearchResults = "//mat-option[@role='option']";

    protected String elmntSearchResultByTitle =
            "//mat-option[@role='option'][.//div[contains(@class,'option-title')][normalize-space()='<<REPLACEMENT>>']]";

    protected String elmntPageHeading =
            "//*[self::h1 or self::h2 or self::h3 or self::mat-card-title][normalize-space()='<<REPLACEMENT>>']";

    /** Returns true when the logged-in header shows the Global Search box (available on every page). */
    public boolean verifyGlobalSearchDisplayed() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return waitForElementClickable(txtGlobalSearch).isDisplayed();
    }

    /** Types the given text into the header search and waits for the result list. */
    public boolean searchFor(String strSearchText) {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForElementClickable(txtGlobalSearch);
        txtGlobalSearch.click();
        txtGlobalSearch.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        txtGlobalSearch.sendKeys(strSearchText);
        waitForElement(By.xpath(elmntSearchResults));
        return strSearchText.equals(txtGlobalSearch.getAttribute("value"));
    }

    /** Returns true when a result with the given title is shown in the result list. */
    public boolean verifySearchResultDisplayed(String strResultTitle) {
        return waitForElement(By.xpath(elmntSearchResultByTitle.replace("<<REPLACEMENT>>", strResultTitle))).isDisplayed();
    }

    /** Selects a result by its title and waits for the navigation to finish. */
    public boolean selectSearchResult(String strResultTitle) {
        String strCurrentUrl = driver.getCurrentUrl();
        waitForElementClickable(By.xpath(elmntSearchResultByTitle.replace("<<REPLACEMENT>>", strResultTitle))).click();
        wait.until(ExpectedConditions.not(ExpectedConditions.urlToBe(strCurrentUrl)));
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return true;
    }

    /** Returns true when the browser is on the expected page (URL path and page heading). */
    public boolean verifyNavigatedToPage(String strPageHeading, String strUrlPath) {
        boolean blUrlMatched = verifyURLContains(strUrlPath);
        boolean blHeadingDisplayed = waitForElement(
                By.xpath(elmntPageHeading.replace("<<REPLACEMENT>>", strPageHeading))).isDisplayed();
        return blUrlMatched && blHeadingDisplayed;
    }

    /** Clicks the X icon in the header search box. */
    public boolean clearSearch() {
        waitForElementClickable(btnClearGlobalSearch);
        btnClearGlobalSearch.click();
        return true;
    }

    /** Returns true when the search text is empty and the result list is closed. */
    public boolean verifySearchCleared() {
        boolean blTextCleared = wait.until(driver -> txtGlobalSearch.getAttribute("value").isEmpty());
        boolean blResultsClosed = waitForElementDisappear(driver, By.xpath(elmntSearchResults));
        return blTextCleared && blResultsClosed;
    }
}
