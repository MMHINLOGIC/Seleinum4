package Happy_Path_Patient_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Upcoming appointment > Add to Calendar: Google, Outlook and ICS (HP-APT-10.02, 10.03, 10.04).
 * Google and Outlook open the calendar site in a new tab: the event link must carry the appointment date and the
 * location. ICS downloads a file to config/Downloads: its DTSTART and LOCATION are checked.
 *
 * NOT VERIFIED LIVE: the Add to Calendar control and its option names are located by visible text.
 */
public class Appointment_Calendar extends BasePage {

    public Appointment_Calendar(WebDriver driver) {
        super(driver);
    }

    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";
    /* Upcoming appointment card with the given status, e.g. Approved. */
    protected String elmntAppointmentCard = "//mat-card[.//*[contains(normalize-space(),'<<REPLACEMENT>>')]][.//*[self::button or self::a or self::span][contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'calendar')]]";
    protected String btnAddToCalendar = ".//*[self::button or self::a or self::span][contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'add to calendar') or contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'calendar')]";
    protected String elmntCalendarOption = "//*[self::button or self::a or self::span or self::li][contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'<<REPLACEMENT>>')]";

    protected String strDownloadFolder = System.getProperty("user.dir") + File.separator + "config" + File.separator + "Downloads";

    /* Date (yyyyMMdd) read from the chosen appointment card. */
    private String strCardDate = "";
    /* Status and text of the card whose Add to Calendar menu is open. */
    private String strCardStatus = "";
    private String strCardText = "";

    /** On Upcoming Appointments opens Add to Calendar on the first card with the given status (e.g. Approved). */
    public boolean openAddToCalendar(String strStatus) {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        WebElement card = waitForElement(By.xpath(elmntAppointmentCard.replace("<<REPLACEMENT>>", strStatus)), 60);
        jsScrollIntoView(card);
        strCardStatus = strStatus;
        strCardText = card.getText().replaceAll("\\s+", " ");
        strCardDate = readDate(strCardText);
        System.out.println(">>> Add to Calendar on card :: " + strCardText + " | date " + strCardDate);
        jsClick(card.findElement(By.xpath(btnAddToCalendar)));
        waitForSeconds(2);
        return true;
    }

    /**
     * Chooses Google or Outlook and returns true when the calendar site opens in a new tab with an event that has the
     * card date and the expected location.
     */
    public boolean addToOnlineCalendar(String strCalendar, String strUrlPart, String strLocation) {
        reopenOnCardAt(strLocation);
        int inWindowsBefore = driver.getWindowHandles().size();
        clickCalendarOption(strCalendar);
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(d -> d.getWindowHandles().size() > inWindowsBefore);
        List<String> lstWindows = new ArrayList<>(driver.getWindowHandles());
        String strMain = driver.getWindowHandle();
        driver.switchTo().window(lstWindows.get(lstWindows.size() - 1));
        String strUrl;
        try {
            strUrl = URLDecoder.decode(driver.getCurrentUrl(), StandardCharsets.UTF_8);
        } finally {
            driver.close();
            driver.switchTo().window(strMain);
        }
        boolean blSite = strUrl.toLowerCase().contains(strUrlPart.toLowerCase());
        boolean blDate = !strCardDate.isEmpty() && strUrl.replace("-", "").contains(strCardDate);
        boolean blLocation = strUrl.toLowerCase().contains(strLocation.toLowerCase());
        System.out.println(">>> " + strCalendar + " event :: " + strUrl);
        System.out.println(">>> site=" + blSite + " date=" + blDate + " location=" + blLocation);
        return blSite && blDate && blLocation;
    }

    /** Chooses ICS and returns true when the downloaded .ics file has the card date (DTSTART) and the location. */
    public boolean addToIcsCalendar(String strOption, String strLocation) throws Exception {
        reopenOnCardAt(strLocation);
        deleteDownloadedFiles();
        clickCalendarOption(strOption);
        File icsFile = new WebDriverWait(driver, Duration.ofSeconds(60)).until(d -> {
            File[] files = new File(strDownloadFolder).listFiles((dir, name) -> name.toLowerCase().endsWith(".ics"));
            return files != null && files.length > 0 ? files[0] : null;
        });
        String strIcs = new String(Files.readAllBytes(icsFile.toPath()), StandardCharsets.UTF_8);
        String strUnfolded = strIcs.replaceAll("\r?\n[ \t]", "");
        boolean blDate = !strCardDate.isEmpty() && Pattern.compile("DTSTART[^:]*:" + strCardDate).matcher(strUnfolded).find();
        Matcher location = Pattern.compile("LOCATION[^:]*:(.*)").matcher(strUnfolded);
        boolean blLocation = location.find() && location.group(1).toLowerCase().contains(strLocation.toLowerCase());
        System.out.println(">>> ICS file :: " + icsFile.getName() + " date=" + blDate + " location=" + blLocation);
        deleteDownloadedFiles();
        return blDate && blLocation;
    }

    /* ----------------------------------- helpers ----------------------------------- */

    /*
     * LIVE-OBSERVED (12/12/26 run): the menu items are ADD TO GOOGLE / ADD TO OUTLOOK / ADD TO ICAL (no "ICS" text), and a
     * JS click is not a user gesture, so Chrome blocked the Google/Outlook tab. Click the "add to <option>" item with a real click.
     */
    private void clickCalendarOption(String strOption) {
        String strName = strOption.trim().equalsIgnoreCase("ics") ? "ical" : strOption.trim().toLowerCase();
        WebElement option = waitForElement(By.xpath(elmntCalendarOption.replace("<<REPLACEMENT>>", "add to " + strName)), 30);
        try {
            mouseClick(option);
        } catch (Exception e) {
            jsClick(option);
        }
    }

    /*
     * LIVE-OBSERVED (12/12/26 run): the first Approved card was at Automation1_Loc2 while the expected location is
     * Automation1_Loc1. When the open card is at another location, open Add to Calendar on a card at the expected one.
     */
    private void reopenOnCardAt(String strLocation) {
        if (strCardText.toLowerCase().contains(strLocation.toLowerCase())) {
            return;
        }
        new org.openqa.selenium.interactions.Actions(driver).sendKeys(org.openqa.selenium.Keys.ESCAPE).perform();
        waitForSeconds(1);
        String strCardAt = elmntAppointmentCard.replace("<<REPLACEMENT>>", strCardStatus)
                .replaceFirst("^//mat-card", "//mat-card[.//*[contains(normalize-space(),'" + strLocation + "')]]");
        WebElement card = waitForElement(By.xpath(strCardAt), 60);
        jsScrollIntoView(card);
        strCardText = card.getText().replaceAll("\\s+", " ");
        strCardDate = readDate(strCardText);
        System.out.println(">>> Add to Calendar re-opened on card :: " + strCardText + " | date " + strCardDate);
        jsClick(card.findElement(By.xpath(btnAddToCalendar)));
        waitForSeconds(2);
    }


    /* Reads the first date on the card, e.g. 12 Dec 2026 / 12 December 2026 / 12/12/2026, as yyyyMMdd. */
    private String readDate(String strText) {
        String[][] formats = {
                {"\\b(\\d{1,2} [A-Za-z]{3} \\d{4})\\b", "d MMM yyyy"},
                {"\\b(\\d{1,2} [A-Za-z]{4,9} \\d{4})\\b", "d MMMM yyyy"},
                {"\\b(\\d{2}/\\d{2}/\\d{4})\\b", "dd/MM/yyyy"}};
        for (String[] format : formats) {
            Matcher matcher = Pattern.compile(format[0]).matcher(strText);
            while (matcher.find()) {
                try {
                    return LocalDate.parse(matcher.group(1), DateTimeFormatter.ofPattern(format[1], Locale.ENGLISH))
                            .format(DateTimeFormatter.BASIC_ISO_DATE);
                } catch (Exception ignored) {
                    // not a date in this format
                }
            }
        }
        return "";
    }

    private void deleteDownloadedFiles() {
        File[] files = new File(strDownloadFolder).listFiles();
        if (files != null) {
            for (File file : files) {
                file.delete();
            }
        }
    }
}
