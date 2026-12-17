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
    protected String elmntSavedPharmacyOption = "//mat-option[contains(normalize-space(),'<<REPLACEMENT>>')] | //*[contains(@class,'k-list-item') or contains(@class,'k-item')][contains(normalize-space(),'<<REPLACEMENT>>')]";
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
        // LIVE-OBSERVED (17/12/26 run, feature 07): a JavaScript click on the search result did not select it in the
        // Kendo drop-down, so 'Add to my favourites list' never appeared. Pick the item from the Kendo list with a
        // real click, falling back to Arrow Down + Enter.
        // LIVE-OBSERVED (17/12/26 run 2): the drop-down redraws after typing, so elements found earlier went stale.
        // Each attempt finds the list item (and the search box) again.
        String strKendoItem = "//*[contains(@class,'k-list-item') or contains(@class,'k-item')][contains(normalize-space(.),'" + strPharmacy + "')]";
        String strResult = elmntSearchResult.replace("<<REPLACEMENT>>", strPharmacy);
        boolean blPicked = false;
        for (int attempt = 1; attempt <= 3 && !blPicked; attempt++) {
            try {
                WebElement item = firstVisible(strKendoItem);
                if (item == null) {
                    item = firstVisible(strResult);
                }
                if (item == null) {
                    System.out.println(">>> Search list item not visible (attempt " + attempt + ")");
                    waitForSeconds(2);
                    continue;
                }
                String strItemText = item.getText().trim();
                new org.openqa.selenium.interactions.Actions(driver).moveToElement(item).click().perform();
                System.out.println(">>> Pharmacy picked from the search list (attempt " + attempt + ") :: " + strItemText);
                blPicked = true;
            } catch (Exception clickFailed) {
                System.out.println(">>> Pick failed (attempt " + attempt + ") :: " + clickFailed.getClass().getSimpleName());
                waitForSeconds(2);
            }
        }
        if (!blPicked) {
            WebElement freshSearch = firstVisible(txtPharmacySearch);
            if (freshSearch != null) {
                System.out.println(">>> Using Arrow Down + Enter in the search box");
                freshSearch.sendKeys(Keys.ARROW_DOWN);
                freshSearch.sendKeys(Keys.ENTER);
            }
        }
        waitForSeconds(2);
        search = firstVisible(txtPharmacySearch);
        System.out.println(">>> Search box now holds :: " + (search == null ? "(not visible)" : search.getAttribute("value")));
        // LIVE (user, 17/12/26): after 'Find a pharmacy' and selecting 'Addington Pharmacy' the page shows the option
        // 'Add to my favourites list'. Prefer that exact option (its checkbox/label) before the generic match.
        String strAddToListText = "contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'add to my favourites list')";
        String strAddToList = "//mat-checkbox[" + strAddToListText + "]//input"
                + " | //mat-checkbox[" + strAddToListText + "]//label"
                + " | //label[" + strAddToListText + "]"
                + " | //*[self::button or self::a or self::span][" + strAddToListText + "]";
        WebElement favourite = null;
        for (int inWait = 0; inWait < 15 && favourite == null; inWait++) {
            favourite = firstVisible(strAddToList);
            if (favourite == null) {
                waitForSeconds(1);
            }
        }
        if (favourite == null) {
            favourite = firstVisible(btnAddToFavourites);
        }
        if (favourite == null) {
            // LIVE-OBSERVED (17/12/26 run, feature 07): after selecting 'St Heliers Unichem Medical Pharmacy' no
            // favourites control was found. Scroll the field into view and look again, then log every visible
            // control in the 'script to be sent to' section so the real control can be identified.
            if (search != null) {
                jsScrollIntoView(search);
            }
            waitForSeconds(2);
            favourite = firstVisible(btnAddToFavourites
                    + " | //mat-icon[contains(normalize-space(.),'favorite') or contains(normalize-space(.),'star')]"
                    + " | //*[contains(translate(@title,'" + UPPER + "','" + LOWER + "'),'favourite')"
                    + " or contains(translate(@aria-label,'" + UPPER + "','" + LOWER + "'),'favourite')"
                    + " or contains(translate(@mattooltip,'" + UPPER + "','" + LOWER + "'),'favourite')]");
        }
        if (favourite == null) {
            System.out.println(">>> 'Add to my favourites' not shown");
            logPharmacySection();
            takeScreenshot(driver);
            return false;
        }
        jsScrollIntoView(favourite);
        System.out.println(">>> Favourites option found :: <" + favourite.getTagName() + "> " + favourite.getText().trim());
        jsClick(favourite);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForSeconds(2);
        takeScreenshot(driver);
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
        // LIVE-OBSERVED (17/12/26 run 3, feature 07): the mat-select 'PharmacyName' drop-down was not found after
        // 'Select from my saved list'. The page uses Kendo controls, so also accept a Kendo drop-down/combo box
        // placed after the 'I would like the script to be sent to' heading.
        String strSection = "//*[contains(normalize-space(text()),'I would like the script to be sent to')]/following::";
        String strDropDowns = drpSavedPharmacies
                + " | " + strSection + "mat-select[1]"
                + " | " + strSection + "*[self::kendo-dropdownlist or self::kendo-combobox or self::kendo-autocomplete][1]"
                + " | " + strSection + "*[contains(@class,'k-dropdownlist') or contains(@class,'k-combobox') or contains(@class,'k-picker')][1]";
        WebElement dropDown = null;
        for (int inWait = 0; inWait < 20 && dropDown == null; inWait++) {
            dropDown = firstVisible(strDropDowns);
            if (dropDown == null) {
                waitForSeconds(1);
            }
        }
        if (dropDown == null) {
            System.out.println(">>> Saved pharmacies drop-down not found");
            logPharmacySection();
            WebElement heading = firstVisible("//*[contains(normalize-space(text()),'I would like the script to be sent to')]");
            if (heading != null) {
                jsScrollIntoView(heading);
            }
            takeScreenshot(driver);
            throw new org.openqa.selenium.NoSuchElementException("Saved pharmacies drop-down not found");
        }
        System.out.println(">>> Saved pharmacies drop-down :: <" + dropDown.getTagName() + " class='" + dropDown.getAttribute("class") + "'>");
        jsScrollIntoView(dropDown);
        new org.openqa.selenium.interactions.Actions(driver).moveToElement(dropDown).click().perform();
        waitForSeconds(2);
        takeScreenshot(driver);
    }

    private WebElement firstVisible(String strXpath) {
        List<WebElement> lstElements = driver.findElements(By.xpath(strXpath));
        for (WebElement element : lstElements) {
            try {
                if (element.isDisplayed()) {
                    return element;
                }
            } catch (org.openqa.selenium.StaleElementReferenceException stale) {
                // redrawn while checking; skip it
            }
        }
        return null;
    }

    /** Logs every visible control in the 'I would like the script to be sent to' section, and the search panel. */
    private void logPharmacySection() {
        try {
            String strSection = "//*[contains(normalize-space(text()),'I would like the script to be sent to')]/following::*"
                    + "[self::button or self::a or self::mat-icon or self::i or self::label or self::span or self::mat-checkbox or self::input]"
                    + "[not(ancestor::table)][position() <= 40]";
            for (WebElement el : driver.findElements(By.xpath(strSection))) {
                try {
                    if (el.isDisplayed()) {
                        String strText = el.getText().trim().replaceAll("\\s+", " ");
                        System.out.println("[PHARM]   <" + el.getTagName() + " class='" + el.getAttribute("class")
                                + "' title='" + el.getAttribute("title") + "' aria-label='" + el.getAttribute("aria-label")
                                + "'> " + (strText.length() > 80 ? strText.substring(0, 80) : strText));
                    }
                } catch (Exception ignored) {
                }
            }
        } catch (Exception e) {
            System.out.println("[PHARM] Could not log the pharmacy section: " + e.getMessage());
        }
    }
}
