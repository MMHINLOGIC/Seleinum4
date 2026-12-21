package Happy_Path_Provider_Web.pages;

import cap.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * Provider portal left menu "Support Centre" (Help guides, FAQs, Training videos) and "Order MMH Pamphlets".
 * Checklist stage "21. Help, Content & Support": PP-HLP-01.01, 01.02, 01.03, PP-HLP-02.
 *
 * Left menu names are LIVE-CERTIFIED through DSH01_01_MENU_ORDER (... My Account;Support Centre;Order MMH Pamphlets).
 *
 * NOT VERIFIED LIVE: everything inside the two pages (tab / card names, the PDF links, the video player, the
 * pamphlet order form and its grid). Locators are case-insensitive text matches over tabs, buttons, links and
 * cards; the video controls are driven through the HTML5 media API, or the keyboard shortcuts of an embedded
 * player (YouTube / Vimeo) when the video is in an iframe. The order form is filled generically: every required
 * select gets its first option, every required empty input a value, and the first pamphlet type is ticked.
 */
public class ProviderSupportCentrePage extends BasePage {

    public ProviderSupportCentrePage(WebDriver driver) {
        super(driver);
    }

    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";
    protected String elmntLeftMenu = "//span[normalize-space(.)='<<REPLACEMENT>>']";
    /* Tab / button / link / card title whose text contains the given lower-case text. */
    protected String elmntClickableByText = "//*[self::div[@role='tab'] or self::a or self::button or self::mat-card or self::h3 or self::h4 or self::h5 or self::span or self::li]"
            + "[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'<<REPLACEMENT>>')]"
            + "[not(.//*[self::div[@role='tab'] or self::a or self::button][contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'<<REPLACEMENT>>')])]";
    protected String elmntTextOnPage = "//*[not(self::script) and not(self::style)][contains(translate(normalize-space(text()),'" + UPPER + "','" + LOWER + "'),'<<REPLACEMENT>>')]";
    protected String elmntVideo = "//video";
    protected String elmntVideoFrame = "//iframe[contains(@src,'youtube') or contains(@src,'vimeo') or contains(@src,'video') or contains(@src,'player')]";
    protected String elmntVideoItems = "//video | //iframe[contains(@src,'youtube') or contains(@src,'vimeo') or contains(@src,'video') or contains(@src,'player')]"
            + " | //mat-card[.//video or .//iframe or .//img] | //*[contains(@class,'video-card') or contains(@class,'video-item')]";

    /* Pamphlet order. */
    protected String elmntForm = "(//mat-dialog-container | //form)[last()]";
    protected String elmntGridRows = "//kendo-grid//tr[contains(@class,'k-master-row')] | //table//tbody/tr[td]";
    protected String elmntGridHeaders = "//kendo-grid//th | //table//th";
    protected String elmntSuccessToast = "//div[contains(@class,'toast-success')] | //h4[contains(text(),'Success')]";

    private String strLastSelectedType = "";
    private int inGridRowsBeforeOrder = 0;

    private void waitForSpinner() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
    }

    private static String lower(String value) {
        return value == null ? "" : value.trim().toLowerCase(Locale.ROOT);
    }

    // ------------------------------------------------------------------
    // Navigation
    // ------------------------------------------------------------------

    /** Clicks a left menu entry, e.g. "Support Centre" or "Order MMH Pamphlets". */
    public boolean openLeftMenu(String strMenu) {
        try {
            backToMainWindow();
            waitForSpinner();
            WebElement menu = waitForElement(By.xpath(elmntLeftMenu.replace("<<REPLACEMENT>>", strMenu)), 30);
            // Click the menu link itself (routerLink / href sits on the ancestor <a>), not only the label span.
            List<WebElement> lstLink = menu.findElements(By.xpath("./ancestor::a[1]"));
            WebElement target = lstLink.isEmpty() ? menu : lstLink.get(0);
            String strUrlBefore = driver.getCurrentUrl();
            Set<String> before = new HashSet<>(driver.getWindowHandles());
            System.out.println(">>> Left menu '" + strMenu + "' link :: tag=" + target.getTagName() + " href=" + target.getAttribute("href")
                    + " target=" + target.getAttribute("target"));
            jsScrollIntoView(target);
            try {
                target.click();
            } catch (Exception eClick) {
                jsClick(target);
            }
            try {
                new WebDriverWait(driver, Duration.ofSeconds(15)).until(d ->
                        d.getWindowHandles().size() > before.size() || !d.getCurrentUrl().equals(strUrlBefore));
            } catch (Exception eWait) {
                System.out.println(">>> Left menu '" + strMenu + "' :: URL unchanged after native click, trying JS click");
                jsClick(menu);
                waitForSeconds(3);
            }
            Set<String> opened = new HashSet<>(driver.getWindowHandles());
            opened.removeAll(before);
            if (!opened.isEmpty()) {
                strMainWindow = before.contains(strMainWindow) ? strMainWindow : before.iterator().next();
                driver.switchTo().window(opened.iterator().next());
                System.out.println(">>> Left menu '" + strMenu + "' opened in a new window :: " + driver.getCurrentUrl());
            }
            waitForSpinner();
            waitForSeconds(2);
            logVisibleHeadings(strMenu);
            // The page heading is not certified: the click itself is the check, the heading is only logged.
            boolean blHeading = !visible(By.xpath("//*[self::h1 or self::h2 or self::h3 or self::h4 or self::h5]"
                    + "[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'" + lower(strMenu.replace("Order ", "")) + "')]")).isEmpty();
            System.out.println(">>> Left menu '" + strMenu + "' opened, heading shown = " + blHeading + " :: " + driver.getCurrentUrl());
            return true;
        } catch (Exception e) {
            System.out.println(">>> Left menu '" + strMenu + "' not opened :: " + e.getMessage());
            return false;
        }
    }

    /** Opens a section / tab of the current page by its visible text (e.g. "Help guide", "FAQs", "Training videos"). */
    public boolean openSection(String strSection) {
        WebElement section = findClickable(strSection);
        if (section == null) {
            // "Help guide" vs "Help guides", "Training videos" vs "Training Video".
            String strShort = lower(strSection).replaceAll("s$", "");
            section = findClickable(strShort);
        }
        if (section == null) {
            // 9.3.7 Support Centre sections: Support Centre, Help Centre, Latest FAQs, Webinars.
            String strLower = lower(strSection);
            String strAlias = strLower.contains("help") ? "Help Centre"
                    : (strLower.contains("training") || strLower.contains("video")) ? "Webinars"
                    : strLower.contains("faq") ? "Latest FAQs" : null;
            if (strAlias != null) {
                section = findClickable(strAlias);
                if (section != null) System.out.println(">>> Support Centre section '" + strSection + "' is now '" + strAlias + "'");
            }
        }
        if (section == null) {
            System.out.println(">>> Support Centre section not found :: " + strSection);
            return false;
        }
        jsScrollIntoView(section);
        jsClick(section);
        waitForSpinner();
        waitForSeconds(2);
        System.out.println(">>> Support Centre section opened :: " + strSection);
        return true;
    }

    // ------------------------------------------------------------------
    // PP-HLP-01.01 Help guides
    // ------------------------------------------------------------------

    /** Clicks the guide and returns true when it opens as a PDF in a new window (the window is closed again). */
    public boolean openGuideAsPdfInNewWindow(String strGuide) {
        String strMain = driver.getWindowHandle();
        Set<String> before = new HashSet<>(driver.getWindowHandles());
        WebElement guide = findClickable(strGuide);
        if (guide == null) {
            System.out.println(">>> Help guide not found :: " + strGuide);
            return false;
        }
        String strHref = String.valueOf(guide.getAttribute("href"));
        jsScrollIntoView(guide);
        jsClick(guide);
        boolean blPdf = false;
        try {
            new WebDriverWait(driver, Duration.ofSeconds(30)).until(d -> d.getWindowHandles().size() > before.size());
            Set<String> opened = new HashSet<>(driver.getWindowHandles());
            opened.removeAll(before);
            driver.switchTo().window(opened.iterator().next());
            blPdf = new WebDriverWait(driver, Duration.ofSeconds(30)).until(d -> {
                String url = lower(d.getCurrentUrl());
                if (url.isEmpty() || url.equals("about:blank")) {
                    return false;
                }
                Object type = ((JavascriptExecutor) d).executeScript("return document.contentType || '';");
                return url.contains(".pdf") || lower(String.valueOf(type)).contains("pdf")
                        || !d.findElements(By.xpath("//embed[@type='application/pdf'] | //pdf-viewer | //*[@id='viewer']")).isEmpty();
            });
            System.out.println(">>> Guide '" + strGuide + "' opened as PDF = " + blPdf + " :: " + driver.getCurrentUrl() + " (href " + strHref + ")");
            driver.close();
        } catch (Exception e) {
            System.out.println(">>> Guide '" + strGuide + "' did not open as a PDF in a new window :: " + e.getMessage());
        } finally {
            driver.switchTo().window(strMain);
        }
        return blPdf;
    }

    // ------------------------------------------------------------------
    // PP-HLP-01.02 FAQs
    // ------------------------------------------------------------------

    /** True when the FAQ topic is shown; "A|B" accepts either wording (e.g. "RRP|Repeat Prescription"). */
    public boolean isTopicDisplayed(String strTopic) {
        for (String strAlternative : strTopic.split("\\|")) {
            String strKey = lower(strAlternative);
            if (!strKey.isEmpty() && !visible(By.xpath(elmntTextOnPage.replace("<<REPLACEMENT>>", strKey))).isEmpty()) {
                System.out.println(">>> FAQ topic shown :: " + strAlternative);
                return true;
            }
        }
        System.out.println(">>> FAQ topic NOT shown :: " + strTopic);
        return false;
    }

    // ------------------------------------------------------------------
    // PP-HLP-01.03 Training videos
    // ------------------------------------------------------------------

    /** Play, pause, forward, back and full screen on the first training video; true when every control worked. */
    public boolean exerciseFirstTrainingVideo() {
        try {
            if (!visible(By.xpath(elmntVideo)).isEmpty()) {
                return exerciseHtml5Video(visible(By.xpath(elmntVideo)).get(0));
            }
            List<WebElement> lstFrames = visible(By.xpath(elmntVideoFrame));
            if (lstFrames.isEmpty()) {
                // Video cards may need a click to open the player.
                List<WebElement> lstItems = visible(By.xpath(elmntVideoItems));
                if (lstItems.isEmpty()) {
                    System.out.println(">>> No training video found");
                    return false;
                }
                jsClick(lstItems.get(0));
                waitForSpinner();
                waitForSeconds(3);
                if (!visible(By.xpath(elmntVideo)).isEmpty()) {
                    return exerciseHtml5Video(visible(By.xpath(elmntVideo)).get(0));
                }
                lstFrames = visible(By.xpath(elmntVideoFrame));
                if (lstFrames.isEmpty()) {
                    System.out.println(">>> No training video player found after opening the first video");
                    return false;
                }
            }
            return exerciseEmbeddedVideo(lstFrames.get(0));
        } catch (Exception e) {
            System.out.println(">>> Training video controls failed :: " + e.getMessage());
            return false;
        } finally {
            driver.switchTo().defaultContent();
        }
    }

    private boolean exerciseHtml5Video(WebElement video) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        jsScrollIntoView(video);
        js.executeScript("arguments[0].muted = true; return arguments[0].play();", video);
        waitForSeconds(4);
        double dStart = toDouble(js.executeScript("return arguments[0].currentTime;", video));
        boolean blPlaying = !toBoolean(js.executeScript("return arguments[0].paused;", video)) && dStart > 0;
        js.executeScript("arguments[0].pause();", video);
        waitForSeconds(1);
        boolean blPaused = toBoolean(js.executeScript("return arguments[0].paused;", video));
        double dBefore = toDouble(js.executeScript("return arguments[0].currentTime;", video));
        js.executeScript("arguments[0].currentTime = Math.min(arguments[0].duration - 1, arguments[0].currentTime + 10);", video);
        waitForSeconds(1);
        double dForward = toDouble(js.executeScript("return arguments[0].currentTime;", video));
        js.executeScript("arguments[0].currentTime = Math.max(0, arguments[0].currentTime - 5);", video);
        waitForSeconds(1);
        double dBack = toDouble(js.executeScript("return arguments[0].currentTime;", video));
        boolean blFullScreen = toggleFullScreen(video);
        System.out.println(">>> HTML5 video :: playing=" + blPlaying + " paused=" + blPaused + " forward " + dBefore + "->" + dForward
                + " back ->" + dBack + " fullscreen=" + blFullScreen);
        return blPlaying && blPaused && dForward > dBefore && dBack < dForward && blFullScreen;
    }

    private boolean exerciseEmbeddedVideo(WebElement frame) {
        jsScrollIntoView(frame);
        driver.switchTo().frame(frame);
        WebElement body = waitForElement(By.tagName("body"), 20);
        Actions actions = new Actions(driver);
        actions.moveToElement(body).click().perform(); // play
        waitForSeconds(4);
        boolean blPlaying = isEmbeddedPlaying();
        actions.sendKeys(" ").perform(); // pause (space / k)
        waitForSeconds(1);
        boolean blPaused = !isEmbeddedPlaying();
        actions.sendKeys(Keys.ARROW_RIGHT).perform(); // forward
        waitForSeconds(1);
        actions.sendKeys(Keys.ARROW_LEFT).perform(); // back
        waitForSeconds(1);
        actions.sendKeys("f").perform(); // full screen
        waitForSeconds(2);
        boolean blFullScreen = toBoolean(((JavascriptExecutor) driver).executeScript("return !!document.fullscreenElement;"));
        actions.sendKeys(Keys.ESCAPE).perform();
        driver.switchTo().defaultContent();
        if (!blFullScreen) {
            blFullScreen = toBoolean(((JavascriptExecutor) driver).executeScript("return !!document.fullscreenElement;"));
            ((JavascriptExecutor) driver).executeScript("if (document.fullscreenElement) { document.exitFullscreen(); }");
        }
        System.out.println(">>> Embedded video :: playing=" + blPlaying + " paused=" + blPaused + " fullscreen=" + blFullScreen
                + " (forward/back sent as arrow keys)");
        // Forward / back cannot be read back from a cross-origin player: play, pause and full screen are asserted.
        return blPlaying && blPaused && blFullScreen;
    }

    private boolean isEmbeddedPlaying() {
        List<WebElement> lstVideo = driver.findElements(By.tagName("video"));
        if (!lstVideo.isEmpty()) {
            return !toBoolean(((JavascriptExecutor) driver).executeScript("return arguments[0].paused;", lstVideo.get(0)));
        }
        return !driver.findElements(By.xpath("//*[contains(@class,'playing-mode') or contains(@class,'is-playing')]")).isEmpty();
    }

    private boolean toggleFullScreen(WebElement video) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        new Actions(driver).doubleClick(video).perform();
        waitForSeconds(2);
        boolean blFull = toBoolean(js.executeScript("return !!document.fullscreenElement;"));
        if (!blFull) {
            try {
                js.executeScript("return arguments[0].requestFullscreen();", video);
                waitForSeconds(2);
                blFull = toBoolean(js.executeScript("return !!document.fullscreenElement;"));
            } catch (Exception e) {
                System.out.println(">>> requestFullscreen refused :: " + e.getMessage());
            }
        }
        js.executeScript("if (document.fullscreenElement) { document.exitFullscreen(); }");
        waitForSeconds(1);
        return blFull;
    }

    /** Explore all: true when more than one video is listed and every role label is shown. */
    public boolean exploreAllVideosListsRoles(List<String> lstRoles) {
        WebElement explore = findClickable("explore all");
        if (explore == null) {
            System.out.println(">>> Explore all not found");
            return false;
        }
        jsScrollIntoView(explore);
        jsClick(explore);
        waitForSpinner();
        waitForSeconds(3);
        int inVideos = visible(By.xpath(elmntVideoItems)).size();
        boolean blAll = inVideos > 1;
        for (String strRole : lstRoles) {
            boolean blShown = !visible(By.xpath(elmntTextOnPage.replace("<<REPLACEMENT>>", lower(strRole)))).isEmpty();
            System.out.println(">>> Explore all :: role '" + strRole + "' shown = " + blShown);
            blAll = blAll && blShown;
        }
        System.out.println(">>> Explore all :: videos listed = " + inVideos);
        return blAll;
    }

    // ------------------------------------------------------------------
    // PP-HLP-02 Order MMH Pamphlets
    // ------------------------------------------------------------------

    public int getGridRowCount() {
        waitForSpinner();
        return visible(By.xpath(elmntGridRows)).size();
    }

    /** True when the previous requests grid shows every column (contains match, case-insensitive). */
    public boolean gridShowsColumns(List<String> lstColumns) {
        List<String> lstHeaders = new ArrayList<>();
        for (WebElement header : visible(By.xpath(elmntGridHeaders))) {
            lstHeaders.add(lower(header.getText()));
        }
        boolean blAll = true;
        for (String strColumn : lstColumns) {
            boolean blFound = lstHeaders.stream().anyMatch(h -> h.contains(lower(strColumn)));
            blAll = blAll && blFound;
        }
        System.out.println(">>> Pamphlet request grid headers :: " + lstHeaders + " expected " + lstColumns + " = " + blAll);
        return blAll;
    }

    /** Clicks the "Order MMH Pamphlets" (or New / Order) button that opens the order form. */
    public boolean openOrderForm(String strButton) {
        inGridRowsBeforeOrder = getGridRowCount();
        List<WebElement> lstButton = visible(By.xpath("//button[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'" + lower(strButton) + "')]"));
        if (lstButton.isEmpty()) {
            lstButton = visible(By.xpath("//button[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'order')"
                    + " or contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'new request')]"));
        }
        if (lstButton.isEmpty()) {
            System.out.println(">>> Order form button not found :: " + strButton);
            return false;
        }
        jsScrollIntoView(lstButton.get(0));
        jsClick(lstButton.get(0));
        waitForSpinner();
        waitForSeconds(2);
        return !visible(By.xpath(elmntForm)).isEmpty();
    }

    /**
     * Completes the mandatory fields: the first pamphlet type, the quantity / text inputs that are required and
     * empty, and the first option of every required select; then submits and waits for the success toaster.
     */
    public boolean completeMandatoryFieldsAndSubmit(String strQuantity, String strComments) {
        try {
            WebElement form = waitForElement(By.xpath(elmntForm), 30);
            // Pamphlet types: tick the first unticked checkbox.
            List<WebElement> lstTypes = form.findElements(By.xpath(".//mat-checkbox | .//input[@type='checkbox']/ancestor::label[1]"));
            for (WebElement type : lstTypes) {
                if (type.isDisplayed()) {
                    strLastSelectedType = type.getText().trim();
                    List<WebElement> lstInput = type.findElements(By.xpath(".//input[@type='checkbox']"));
                    if (lstInput.isEmpty() || !lstInput.get(0).isSelected()) {
                        jsClick(lstInput.isEmpty() ? type : lstInput.get(0));
                    }
                    break;
                }
            }
            // Required selects.
            // Two passes: choosing a poster reveals a "poster quantity" select. Multi-selects stay open, so ESC closes them.
            for (int inPass = 0; inPass < 2; inPass++) {
            for (WebElement select : form.findElements(By.xpath(".//mat-select[@required or @aria-required='true' or ancestor::mat-form-field[.//*[contains(@class,'required-marker') or contains(text(),'*')]]]"))) {
                if (!select.isDisplayed() || !lower(select.getText()).isEmpty() && !lower(select.getText()).startsWith("select")) {
                    continue;
                }
                jsClick(select);
                WebElement option = waitForElement(By.xpath("(//mat-option[not(@aria-disabled='true')])[1]"), 15);
                if (strLastSelectedType.isEmpty()) {
                    strLastSelectedType = option.getText().trim();
                }
                jsClick(option);
                waitForSeconds(1);
                try { driver.findElement(By.tagName("body")).sendKeys(org.openqa.selenium.Keys.ESCAPE); } catch (Exception ignore) { }
                waitForSeconds(1);
            }
            }
            for (WebElement select : form.findElements(By.xpath(".//select[@required]"))) {
                new org.openqa.selenium.support.ui.Select(select).selectByIndex(1);
            }
            // Required inputs that are still empty.
            for (WebElement input : form.findElements(By.xpath(".//input[(@required or @aria-required='true') and not(@type='checkbox') and not(@type='radio') and not(@type='hidden')] | .//textarea[@required or @aria-required='true']"))) {
                if (!input.isDisplayed() || !String.valueOf(input.getAttribute("value")).trim().isEmpty()) {
                    continue;
                }
                String strType = lower(input.getAttribute("type"));
                input.sendKeys(strType.equals("number") || lower(input.getAttribute("formcontrolname")).contains("qty")
                        || lower(input.getAttribute("formcontrolname")).contains("quantity") ? strQuantity : strComments);
            }
            // Quantity inputs (often not marked required in the DOM).
            for (WebElement input : form.findElements(By.xpath(".//input[@type='number' or contains(translate(@formcontrolname,'" + UPPER + "','" + LOWER + "'),'quantity') or contains(translate(@placeholder,'" + UPPER + "','" + LOWER + "'),'quantity')]"))) {
                if (input.isDisplayed() && String.valueOf(input.getAttribute("value")).trim().isEmpty()) {
                    input.sendKeys(strQuantity);
                }
            }
            // 9.3.7: a poster's quantity is a "1 / 2" checkbox row ("Please select poster quantity"); tick the first.
            List<WebElement> lstPosterQty = form.findElements(By.xpath(".//*[contains(translate(normalize-space(text()),'" + UPPER + "','" + LOWER + "'),'poster quantity')]"
                    + "/following::*[self::mat-checkbox or self::input[@type='checkbox'] or @role='checkbox'][1]"));
            for (WebElement box : lstPosterQty) {
                try {
                    boolean blChecked = String.valueOf(box.getAttribute("class")).contains("checked") || box.isSelected();
                    if (!blChecked) {
                        List<WebElement> lstInner = box.findElements(By.xpath(".//input | .//label"));
                        jsClick(lstInner.isEmpty() ? box : lstInner.get(0));
                        System.out.println(">>> Poster quantity 1 ticked");
                    }
                } catch (Exception e) { System.out.println(">>> Poster quantity tick failed :: " + e.getMessage()); }
            }
            List<WebElement> lstSubmit = form.findElements(By.xpath(".//button[contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'submit')"
                    + " or contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'order')"
                    + " or contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'send')"
                    + " or contains(translate(normalize-space(.),'" + UPPER + "','" + LOWER + "'),'save')]"));
            if (lstSubmit.isEmpty()) {
                System.out.println(">>> Pamphlet order Submit button not found");
                return false;
            }
            jsClick(lstSubmit.get(lstSubmit.size() - 1));
            waitForSpinner();
            boolean blSuccess = waitForElementToAppear(driver, By.xpath(elmntSuccessToast), 30);
            System.out.println(">>> Pamphlet order submitted (type '" + strLastSelectedType + "') = " + blSuccess);
            return blSuccess;
        } catch (Exception e) {
            System.out.println(">>> Pamphlet order not submitted :: " + e.getMessage());
            return false;
        }
    }

    /** True when the grid has one more row than before and a row shows today's date and the ordered type. */
    public boolean verifyNewRequestInGrid() {
        int inRowsBefore = inGridRowsBeforeOrder;
        waitForSpinner();
        waitForSeconds(3);
        List<WebElement> lstRows = visible(By.xpath(elmntGridRows));
        LocalDate today = LocalDate.now();
        List<String> lstDates = new ArrayList<>();
        for (String strPattern : new String[]{"dd/MM/yyyy", "d/M/yyyy", "dd MMM yyyy", "d MMM yyyy", "dd-MM-yyyy", "yyyy-MM-dd", "MMM d, yyyy"}) {
            lstDates.add(lower(today.format(DateTimeFormatter.ofPattern(strPattern, Locale.ENGLISH))));
        }
        String strType = lower(strLastSelectedType);
        for (WebElement row : lstRows) {
            String strRow = lower(row.getText());
            boolean blDate = lstDates.stream().anyMatch(strRow::contains);
            boolean blType = strType.isEmpty() || strRow.contains(strType) || strType.contains(strRow);
            boolean blId = strRow.matches("(?s).*\\d+.*");
            if (blDate && blType && blId) {
                System.out.println(">>> New pamphlet request row :: " + strRow.replaceAll("\\s+", " ") + " (rows " + inRowsBefore + " -> " + lstRows.size() + ")");
                return lstRows.size() > inRowsBefore || inRowsBefore >= 10; // paged grid keeps 10 rows
            }
        }
        System.out.println(">>> New pamphlet request with today's date and type '" + strLastSelectedType + "' not found in " + lstRows.size() + " rows");
        return false;
    }

    // ------------------------------------------------------------------
    // Helpers
    // ------------------------------------------------------------------

    private String strMainWindow = "";

    /** Closes any extra window left from an earlier scenario and returns to the portal window. */
    private void backToMainWindow() {
        try {
            if (strMainWindow.isEmpty()) {
                strMainWindow = driver.getWindowHandle();
            }
            if (driver.getWindowHandles().size() > 1 && driver.getWindowHandles().contains(strMainWindow)) {
                for (String strHandle : driver.getWindowHandles()) {
                    if (!strHandle.equals(strMainWindow)) {
                        driver.switchTo().window(strHandle);
                        driver.close();
                    }
                }
            }
            driver.switchTo().window(strMainWindow);
        } catch (Exception e) {
            System.out.println(">>> backToMainWindow :: " + e.getMessage());
        }
    }

    /** Diagnostics: logs the URL, title, headings and tab / button texts of the page now shown. */
    private void logVisibleHeadings(String strWhere) {
        try {
            List<String> lstText = new ArrayList<>();
            for (WebElement el : visible(By.xpath("//h1 | //h2 | //h3 | //h4 | //div[@role='tab'] | //button | //mat-card//a | //main//a"))) {
                String strText = el.getText().trim().replaceAll("\\s+", " ");
                if (!strText.isEmpty() && strText.length() < 60 && !lstText.contains(strText)) {
                    lstText.add(strText);
                }
                if (lstText.size() >= 40) {
                    break;
                }
            }
            System.out.println(">>> [" + strWhere + "] url=" + driver.getCurrentUrl() + " title=" + driver.getTitle() + " :: " + lstText);
        } catch (Exception e) {
            System.out.println(">>> [" + strWhere + "] page log failed :: " + e.getMessage());
        }
    }

    private WebElement findClickable(String strText) {
        List<WebElement> lstFound = visible(By.xpath(elmntClickableByText.replace("<<REPLACEMENT>>", lower(strText))));
        return lstFound.isEmpty() ? null : lstFound.get(0);
    }

    private List<WebElement> visible(By by) {
        List<WebElement> lstVisible = new ArrayList<>();
        for (WebElement element : driver.findElements(by)) {
            try {
                if (element.isDisplayed()) {
                    lstVisible.add(element);
                }
            } catch (Exception ignored) {
                // stale element: skip
            }
        }
        return lstVisible;
    }

    private static double toDouble(Object value) {
        return value instanceof Number ? ((Number) value).doubleValue() : 0d;
    }

    private static boolean toBoolean(Object value) {
        return value instanceof Boolean && (Boolean) value;
    }
}
