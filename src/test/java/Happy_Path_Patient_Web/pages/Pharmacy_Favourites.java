package Happy_Path_Patient_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Repeat prescription 'Send Script to Pharmacy': Find a pharmacy and add it to favourites (HP-RRP-06.01), and
 * remove a pharmacy from favourites (HP-RRP-06.03). The request form up to 'Find a pharmacy' uses the existing
 * RepeatPrescription page methods.
 *
 * NOT VERIFIED LIVE: the pharmacy search box, the search result, 'Add to my favourites' and the remove control in
 * the saved list are located by visible text.
 */
public class Pharmacy_Favourites extends BasePage {

    public Pharmacy_Favourites(WebDriver driver) {
        super(driver);
    }

    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";
    /* LIVE-OBSERVED (12/12/26 run): a bare 'search' placeholder also matched the header "Navigation Search" box,
       which comes first in the DOM, so the pharmacy name was typed there. Only the pharmacy search box is matched now. */
    protected String txtPharmacySearch = "//input[contains(translate(@placeholder,'" + UPPER + "','" + LOWER + "'),'pharmacy')]"
            + " | //mat-form-field[.//mat-label[contains(normalize-space(.),'Search for Pharmacy')]]//input";
    protected String elmntSearchResult = "//*[self::mat-option or self::li or self::tr or self::mat-card or self::div[contains(@class,'pharmacy')]][contains(normalize-space(),'<<REPLACEMENT>>')]";
    protected String btnAddToFavourites = "//*[self::button or self::a or self::span or self::label][contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'favourite')]";
    protected String rdoSavedList = "//*[self::mat-radio-button or self::label or self::div][contains(normalize-space(),'Select from my saved list')]";
    protected String drpSavedPharmacies = "(//mat-select[@formcontrolname='PharmacyName' or @ng-reflect-placeholder='Select Pharmacy'])[1]";
    protected String elmntSavedPharmacyOption = "//mat-option[contains(normalize-space(),'<<REPLACEMENT>>')]";
    protected String btnRemoveSavedPharmacy = "//*[contains(normalize-space(),'<<REPLACEMENT>>')]/ancestor-or-self::*[self::mat-option or self::li or self::tr or self::mat-card][1]//*[self::button or self::mat-icon or self::i or self::a][contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'delete') or contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'remove') or contains(@class,'delete') or contains(@class,'remove')]";
    protected String btnDialogConfirm = "//mat-dialog-container//button[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'yes') or contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'remove') or contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'confirm') or contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'delete')]";

    /** Find a pharmacy: searches the pharmacy name, selects it and clicks Add to my favourites. */
    public boolean findPharmacyAndAddToFavourites(String strPharmacy) {
        WebElement search = firstVisible(txtPharmacySearch);
        if (search == null) {
            System.out.println(">>> Pharmacy search box not found");
            return false;
        }
        search.clear();
        search.sendKeys(strPharmacy);
        waitForSeconds(3);
        WebElement result = firstVisible(elmntSearchResult.replace("<<REPLACEMENT>>", strPharmacy));
        if (result == null) {
            search.sendKeys(Keys.ENTER);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);
            result = firstVisible(elmntSearchResult.replace("<<REPLACEMENT>>", strPharmacy));
        }
        if (result == null) {
            System.out.println(">>> Pharmacy not found in search :: " + strPharmacy);
            return false;
        }
        jsClick(result);
        waitForSeconds(2);
        WebElement favourite = firstVisible(btnAddToFavourites);
        if (favourite == null) {
            System.out.println(">>> 'Add to my favourites' not shown");
            return false;
        }
        jsScrollIntoView(favourite);
        jsClick(favourite);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForSeconds(2);
        System.out.println(">>> Added to favourites :: " + strPharmacy);
        return true;
    }

    /** Returns true when the pharmacy is (or is not) in the 'Select from my saved list' drop-down. */
    public boolean verifyPharmacyInSavedList(String strPharmacy, boolean blExpected) {
        openSavedList();
        boolean blListed = firstVisible(elmntSavedPharmacyOption.replace("<<REPLACEMENT>>", strPharmacy)) != null;
        new org.openqa.selenium.interactions.Actions(driver).sendKeys(Keys.ESCAPE).perform();
        waitForSeconds(1);
        System.out.println(">>> " + strPharmacy + " in saved pharmacies = " + blListed + " (expected " + blExpected + ")");
        return blListed == blExpected;
    }

    /** Removes the pharmacy from the saved (favourite) pharmacies and confirms. */
    public boolean removePharmacyFromFavourites(String strPharmacy) {
        openSavedList();
        WebElement remove = firstVisible(btnRemoveSavedPharmacy.replace("<<REPLACEMENT>>", strPharmacy));
        if (remove == null) {
            System.out.println(">>> Remove control not found for :: " + strPharmacy);
            new org.openqa.selenium.interactions.Actions(driver).sendKeys(Keys.ESCAPE).perform();
            return false;
        }
        jsClick(remove);
        WebElement confirm = waitForElementToAppear(driver, By.xpath(btnDialogConfirm), 10) ? firstVisible(btnDialogConfirm) : null;
        if (confirm != null) {
            jsClick(confirm);
        }
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForSeconds(2);
        new org.openqa.selenium.interactions.Actions(driver).sendKeys(Keys.ESCAPE).perform();
        System.out.println(">>> Removed from favourites :: " + strPharmacy);
        return true;
    }

    /* ----------------------------------- helpers ----------------------------------- */

    private void openSavedList() {
        WebElement savedList = firstVisible(rdoSavedList);
        if (savedList != null) {
            jsClick(savedList);
            waitForSeconds(2);
        }
        WebElement dropDown = waitForElement(By.xpath(drpSavedPharmacies), 30);
        jsScrollIntoView(dropDown);
        jsClick(dropDown);
        waitForSeconds(2);
    }

    private WebElement firstVisible(String strXpath) {
        List<WebElement> lstElements = driver.findElements(By.xpath(strXpath));
        for (WebElement element : lstElements) {
            if (element.isDisplayed()) {
                return element;
            }
        }
        return null;
    }
}
