package Happy_Path_Patient_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * ALEX Health Records (HP-HR-03.01 - 03.07): Refresh button, New badge (24 h) and the Health Centre info frame
 * last-received date and time on Prescriptions, Allergies, Immunisations, Classification, Lab Results, Recalls
 * and Clinician Notes. Navigation to each record page reuses the existing My Health Records steps.
 */
public class Alex_Health_Records extends BasePage {

    public Alex_Health_Records(WebDriver driver) {
        super(driver);
    }

    /** Record name used in test data to accept any record that carries the New badge. */
    public static final String ANY_RECORD = "ANY";

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    protected String btnRefresh = "//button[normalize-space()='Refresh' or .//span[normalize-space()='Refresh']"
            + " or .//mat-icon[normalize-space()='refresh'] or @aria-label='Refresh' or @title='Refresh']"
            // LIVE-OBSERVED (12/12/26 run): the ALEX record pages have no Refresh button; the refresh control is
            // the "Retrieve more records" link under the grid.
            + " | //*[self::a or self::button or self::span or self::div][normalize-space(text())='Retrieve more records']";

    /* Desktop grid row or mobile-view card that holds the record text and the badge text. */
    protected String elmntRecordWithBadge = "(//tr[.//td[contains(normalize-space(.),'<<RECORD>>')]][.//*[normalize-space(text())='<<BADGE>>']]"
            + " | //mat-expansion-panel[contains(normalize-space(.),'<<RECORD>>')][.//*[normalize-space(text())='<<BADGE>>']])";

    protected String elmntAnyRecordWithBadge = "(//tbody//tr[.//*[normalize-space(text())='<<BADGE>>']]"
            + " | //mat-expansion-panel[.//*[normalize-space(text())='<<BADGE>>']])";

    /* Innermost element whose text holds the info frame label, e.g. 'Last received'. */
    protected String elmntInfoFrameLabel = "//*[contains(normalize-space(.),'<<LABEL>>') and not(.//*[contains(normalize-space(.),'<<LABEL>>')])]";

    protected Pattern ptnDateTime = Pattern.compile(
            "(\\d{1,2} [A-Za-z]{3} \\d{4},? \\d{1,2}:\\d{2}(:\\d{2})? ?[AaPp][Mm])");

    /** Clicks Refresh on the open Health Records page and waits for the grid to reload. */
    public boolean clickRefresh() {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            WebElement elmntRefresh = waitForElementClickable(By.xpath(btnRefresh));
            jsScrollIntoView(elmntRefresh);
            jsClick(elmntRefresh);
            waitForElementToAppear(driver, By.xpath(elmntSpinner), 5);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            System.out.println(">>> Health Records Refresh clicked");
            blResult = true;
        } catch (Exception e) {
            System.out.println(">>> Health Records Refresh failed :: " + e.getMessage());
        }
        return blResult;
    }

    /** Returns true when the record (or any record, for ANY) is shown with the New badge. */
    public boolean verifyRecordWithNewBadge(String strRecord, String strBadge) {
        boolean blResult = false;
        try {
            String strXpath = (strRecord == null || strRecord.isBlank() || strRecord.equalsIgnoreCase(ANY_RECORD))
                    ? elmntAnyRecordWithBadge.replace("<<BADGE>>", strBadge)
                    : elmntRecordWithBadge.replace("<<RECORD>>", strRecord).replace("<<BADGE>>", strBadge);
            WebElement elmntRecord = waitForElement(By.xpath(strXpath), 60);
            jsScrollIntoView(elmntRecord);
            blResult = elmntRecord.isDisplayed();
            System.out.println(">>> ALEX record '" + strRecord + "' with badge '" + strBadge + "' = " + blResult);
        } catch (Exception e) {
            System.out.println(">>> ALEX record '" + strRecord + "' with badge '" + strBadge + "' not found :: " + e.getMessage());
        }
        return blResult;
    }

    /**
     * Returns true when the Health Centre info frame shows a last-received date and time no older than the given hours.
     * The date is read from the label element or, when the label holds no date, from its parent.
     */
    public boolean verifyInfoFrameLastReceived(String strLabel, int inHours) {
        boolean blResult = false;
        try {
            By byLabel = By.xpath(elmntInfoFrameLabel.replace("<<LABEL>>", strLabel));
            WebElement elmntLabel = new WebDriverWait(driver, Duration.ofSeconds(60)).until(d -> {
                List<WebElement> lst = d.findElements(byLabel);
                for (WebElement e : lst) {
                    if (e.isDisplayed()) {
                        return e;
                    }
                }
                return null;
            });
            jsScrollIntoView(elmntLabel);
            String strText = elmntLabel.getText();
            Matcher matcher = ptnDateTime.matcher(strText);
            if (!matcher.find()) {
                strText = elmntLabel.findElement(By.xpath("./..")).getText();
                matcher = ptnDateTime.matcher(strText);
                if (!matcher.find()) {
                    System.out.println(">>> No date/time found in info frame :: " + strText);
                    return false;
                }
            }
            LocalDateTime dtReceived = parseDateTime(matcher.group(1));
            LocalDateTime dtNow = LocalDateTime.now();
            blResult = !dtReceived.isAfter(dtNow.plusMinutes(5)) && dtReceived.isAfter(dtNow.minusHours(inHours));
            System.out.println(">>> Info frame '" + strLabel + "' :: " + matcher.group(1) + " | within " + inHours + " h = " + blResult);
        } catch (Exception e) {
            System.out.println(">>> Info frame '" + strLabel + "' check failed :: " + e.getMessage());
        }
        return blResult;
    }

    private LocalDateTime parseDateTime(String strDateTime) {
        DateTimeFormatter formatter = new DateTimeFormatterBuilder()
                .parseCaseInsensitive()
                .appendPattern("d MMM yyyy[,] h:mm[:ss][ ]a")
                .toFormatter(Locale.ENGLISH);
        return LocalDateTime.parse(strDateTime.trim().replaceAll("\\s+", " "), formatter);
    }
}
