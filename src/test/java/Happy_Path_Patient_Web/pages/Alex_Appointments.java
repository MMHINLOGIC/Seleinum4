package Happy_Path_Patient_Web.pages;

import cap.common.BasePage;
import cap.utilities.DateUtil;
import cap.utilities.TestDataUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import java.util.List;

/**
 * Alex Appointments: locators and actions for the current UAT appointment screens (Dec 2026, portal 9.4.0).
 *
 * UI changes covered here (seen live on UAT while running 10_Alex_Appointments.feature):
 *  1. Side menu: "Appointments" no longer expands into a sub-menu (no expand arrow, no "Future Appointments" item).
 *     Clicking it opens the Appointments page directly, with the tabs UPCOMING APPOINTMENTS, PAST APPOINTMENTS and
 *     VIDEO CONSULTATIONS and a BOOK APPOINTMENT button.
 *  2. Book New Appointment > Find step, provider list: each provider card's class is now only
 *     'book-app-card-content' (the old locator required 'book-app-card-content ng-star-inserted').
 *  3. Provider names changed in UAT test data: "Dr B Beta" is now listed as "Dr Beta".
 *
 * Not wired into NewPageContainer or the step definitions yet.
 */
public class Alex_Appointments extends BasePage {

    public Alex_Appointments(WebDriver driver) {
        super(driver);
    }

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";

    /** Full-page loading overlay of the booking wizard; while shown it takes every click (seen live: type, slot, Continue). */
    protected String strBookingLoader = "//div[contains(@class,'np-loader')]";

    /** Waits until the booking wizard's loading overlay and the spinner are gone. */
    public boolean waitForBookingLoaderToClear() {
        waitForElementDisappear(driver, By.xpath(strBookingLoader));
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return true;
    }

    // ---------- Side menu ----------

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Dashboard')]")
    protected WebElement elmntDashboard;

    /**
     * Waits (up to 45s) for the page to settle and the Dashboard side-menu item to be present. The shared
     * HomePage.clickPatientDashBoard scrolls to it before waiting, which fails while the page is still reloading
     * (e.g. straight after the Prep scenario cancels the last appointment).
     */
    public boolean waitForDashboardMenu() {
        waitForBookingLoaderToClear();
        By byDashboard = By.xpath("//span[contains(text(),'Dashboard')]");
        for (int i = 0; i < 45; i++) {
            if (!driver.findElements(byDashboard).isEmpty()) {
                waitForBookingLoaderToClear();
                return true;
            }
            waitForSeconds(1);
        }
        System.out.println("Alex home - Dashboard menu not shown :: " + driver.getCurrentUrl());
        return false;
    }

    /**
     * "Select your Appointment Health Centre" page, shown to patients linked to more than one health centre (e.g. the
     * HUSC card user) before the booking wizard: clicks the dropdown, selects the given centre, clicks BOOK APPOINTMENT.
     */
    public boolean selectAppointmentHealthCentre(String strHealthCentre) {
        try {
            waitForBookingLoaderToClear();
            By byHeading = By.xpath("//*[text()[contains(.,'Select your Appointment Health Centre')]]");
            if (!isAnyElementVisible(byHeading, 20)) {
                System.out.println("Alex booking - 'Select your Appointment Health Centre' page not shown :: " + driver.getCurrentUrl());
                takeScreenshot(driver);
                return false;
            }
            System.out.println("Alex booking - health centre selection page shown, choosing :: " + strHealthCentre);
            WebElement elmntSelect = waitForElement(By.xpath("(//*[text()[contains(.,'Select your Appointment Health Centre')]]"
                    + "/following::mat-select)[1]"));
            System.out.println("Alex booking - health centre before :: " + elmntSelect.getText().trim());
            // Click the dropdown and select the health centre name
            jsScrollIntoView(elmntSelect);
            jsClick(elmntSelect);
            By byOption = By.xpath("//mat-option[contains(normalize-space(.),'" + strHealthCentre + "')]");
            if (!isAnyElementVisible(byOption, 10)) {
                StringBuilder sb = new StringBuilder();
                for (WebElement opt : driver.findElements(By.xpath("//mat-option"))) {
                    sb.append(opt.getText().trim()).append(" | ");
                }
                System.out.println("Alex booking - health centre not offered :: " + strHealthCentre + " :: options = " + sb);
                takeScreenshot(driver);
                return false;
            }
            jsClick(driver.findElement(byOption));
            waitForSeconds(1);
            String strSelected = elmntSelect.getText().trim();
            System.out.println("Alex booking - health centre selected :: " + strSelected);
            if (!strSelected.toLowerCase().contains(strHealthCentre.toLowerCase())) {
                takeScreenshot(driver);
                return false;
            }
            takeScreenshot(driver);
            WebElement elmntBook = waitForElement(By.xpath("(//*[text()[contains(.,'Select your Appointment Health Centre')]]"
                    + "/following::button[contains(translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'BOOK APPOINTMENT')])[1]"));
            jsScrollIntoView(elmntBook);
            jsClick(elmntBook);
            waitForBookingLoaderToClear();
            for (int i = 0; i < 20 && isAnyElementVisible(byHeading, 1); i++) {
                waitForSeconds(1);
            }
            return !isAnyElementVisible(byHeading, 1);
        } catch (Exception e) {
            e.printStackTrace();
            takeScreenshot(driver);
        }
        return false;
    }

    /** Old expand arrow next to "Appointments" (kept only to support the old menu if it comes back). */
    @FindBy(how = How.XPATH, using = "//a[contains(@class,'header')]/span[text()='Appointments']//following-sibling::mat-icon")
    protected WebElement btnAppointmentExpand;

    /** Old sub-menu item shown after expanding "Appointments". */
    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Future Appointments')]")
    protected WebElement elmntFutureAppointmentMenu;

    /** "Appointments" side-menu link: now opens the Appointments page directly. */
    @FindBy(how = How.XPATH, using = "//span[text()='Appointments']")
    protected WebElement elmntAppointmentsMenu;

    // ---------- Appointments page (tabs) ----------

    protected String strUpcomingAppointmentsTab = "//*[contains(text(),'Upcoming Appointments')]";

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Upcoming Appointments')]")
    protected WebElement elmntUpcomingAppointmentsTab;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Past Appointments')]")
    protected WebElement elmntPastAppointmentsTab;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Video Consultations')]")
    protected WebElement elmntVideoConsultationsTab;

    @FindBy(how = How.XPATH, using = "(//h3[contains(text(),'Upcoming Appointments')])[1]")
    protected WebElement elmntUpcomingAppointmentsHeader;

    /** Text is upper case in the DOM ("BOOK APPOINTMENT"); same element AppointmentsPage.navigateToBookAppointmentPage clicks. */
    @FindBy(how = How.XPATH, using = "//span[contains(text(),'BOOK APPOINTMENT')]//i")
    protected WebElement btnBookAppointment;

    /** Cancel button on an upcoming appointment card, found by card title (date + time), status and provider. */
    protected String strCancelButtonOnCard = "(//mat-card//following-sibling::div//mat-card-title[contains(text(),'<<TITLE>>')]"
            + "/ancestor::mat-card//child::mat-card-actions//p[contains(text(),'<<STATUS>>')]"
            + "/ancestor::mat-card//child::div/p[contains(text(),'<<PROVIDER>>')]"
            + "/ancestor::mat-card/child::mat-card-content/div/button)[1]";

    // ---------- Book New Appointment > Find step: provider list ----------

    /** Provider card: class is now just 'book-app-card-content' (no 'ng-star-inserted'). */
    protected String strProviderCard = "//div[contains(concat(' ',normalize-space(@class),' '),' book-app-card-content ')]";

    @FindBy(how = How.XPATH, using = "//div[contains(concat(' ',normalize-space(@class),' '),' book-app-card-content ')]")
    protected WebElement elmntProviderCard;

    // ---------- Book New Appointment > Confirm step ----------

    /** A bold value on the Confirm step (slot date/time, type, reason, duration, address). */
    protected String strConfirmDetail = "(//b[contains(text(),'<<REPLACEMENT>>')])[1]";

    /** Any other Confirm-step value (type such as "In-person"/"Phone" is no longer bold): element whose own text contains it. */
    // No [1]: the first match can be a hidden element (e.g. a collapsed "Video Consultations" menu item); any visible match counts.
    protected String strConfirmAnyDetail = "//*[not(self::script) and not(self::style)][text()[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'<<REPLACEMENT>>')]]";

    /** True when any element matching the locator becomes visible within the given seconds. */
    protected boolean isAnyElementVisible(By by, int inSeconds) {
        for (int i = 0; i < inSeconds * 2; i++) {
            for (WebElement elmnt : driver.findElements(by)) {
                try {
                    if (elmnt.isDisplayed()) {
                        return true;
                    }
                } catch (Exception ignored) {
                    // stale element: try the next one
                }
            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
        return false;
    }

    /** Name of the provider chosen by selectProviderCard. */
    public static String strSelectedProviderName;

    // ---------- Actions ----------

    /**
     * Opens the Appointments page from the side menu. Uses the old expand arrow + "Future Appointments" when the
     * old menu is shown; otherwise clicks the "Appointments" link and waits for the Upcoming Appointments tab.
     */
    public boolean navigateToAppointmentsPage() {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        waitForElement(elmntDashboard);
        if (isElementDisplayed(btnAppointmentExpand, 5)) {
            jsClick(btnAppointmentExpand);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntFutureAppointmentMenu);
            return verifyElement(elmntFutureAppointmentMenu);
        }
        waitForElement(elmntAppointmentsMenu);
        jsClick(elmntAppointmentsMenu);
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        return waitForElementToAppear(driver, By.xpath(strUpcomingAppointmentsTab), 30);
    }

    /** Opens the UPCOMING APPOINTMENTS tab and checks its header. */
    public boolean openUpcomingAppointmentsTab() {
        boolean blResult = false;
        try {
            waitForElement(elmntUpcomingAppointmentsTab);
            click(elmntUpcomingAppointmentsTab);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntUpcomingAppointmentsHeader);
            blResult = verifyElement(elmntUpcomingAppointmentsHeader);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    /** Opens the PAST APPOINTMENTS tab. */
    public boolean openPastAppointmentsTab() {
        boolean blResult = false;
        try {
            waitForElement(elmntPastAppointmentsTab);
            click(elmntPastAppointmentsTab);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    /** Opens the VIDEO CONSULTATIONS tab. */
    public boolean openVideoConsultationsTab() {
        boolean blResult = false;
        try {
            waitForElement(elmntVideoConsultationsTab);
            click(elmntVideoConsultationsTab);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    /** Clicks BOOK APPOINTMENT on the Appointments page. */
    public boolean clickBookAppointment() {
        boolean blResult = false;
        try {
            waitForElement(btnBookAppointment);
            jsClick(btnBookAppointment);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Find step, "By provider": clicks the provider card whose name matches strProviderName (e.g. "Dr Beta").
     * Falls back to the first provider card when that name is not listed, as the old SearchByDoctorNames did.
     */
    public boolean selectProviderCard(String strProviderName) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForElement(elmntProviderCard);
            List<WebElement> lstProviders = driver.findElements(By.xpath(strProviderCard
                    + "[normalize-space()='" + strProviderName.trim() + "']"));
            if (lstProviders.isEmpty()) {
                System.out.println("Provider not listed :: " + strProviderName + " - selecting the first provider");
                lstProviders = driver.findElements(By.xpath(strProviderCard));
            }
            strSelectedProviderName = lstProviders.get(0).getText().trim();
            System.out.println("Selected provider :: " + strSelectedProviderName);
            jsScrollIntoView(lstProviders.get(0));
            // A normal click can land on the search box pinned above the list; a JS click goes to the card itself.
            jsClick(lstProviders.get(0));
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Confirm step: checks the slot date/time and each detail of the appointment being booked.
     * The slot text kept by AppointmentsPage (strSlotDate) is either a time only ("04:45 PM", calendar flows) or a time
     * with a day ("04:45 PM, Today" / "04:45 PM, Tomorrow", By earliest available flow). For a time only, the date is
     * the scenario's future date; for "Today"/"Tomorrow" it is that day. The Confirm step shows "<time>, <EEEE dd MMMM yyyy>".
     */
    public boolean verifyCreatedAppointmentDetails(List<String> lstDetails, String strFutureDate) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(2);
            String strDatePattern = "EEEE dd MMMM yyyy";
            String strSlot = AppointmentsPage.strSlotDate == null ? "" : AppointmentsPage.strSlotDate.trim();
            String strTime = strSlot;
            String strDateValue = null;
            if (strSlot.contains(",")) {
                strTime = strSlot.substring(0, strSlot.indexOf(',')).trim();
                String strDay = strSlot.substring(strSlot.indexOf(',') + 1).trim();
                if (strDay.equalsIgnoreCase("Today")) {
                    strDateValue = DateUtil.getDate(0, strDatePattern);
                } else if (strDay.equalsIgnoreCase("Tomorrow")) {
                    strDateValue = DateUtil.getDate(1, strDatePattern);
                }
            } else {
                strDateValue = DateUtil.getDate(TestDataUtil.getValue(strFutureDate), strDatePattern);
            }
            // When the day label is not Today/Tomorrow, only the time is checked.
            String strExpected = strDateValue == null ? strTime : strTime + ", " + strDateValue;
            System.out.println("Alex Confirm step - expected slot :: " + strExpected);
            // Slot chips show "01:00 AM" but the Confirm step may show "1:00 AM": accept either form.
            String strExpectedNoZero = strExpected.replaceFirst("^0(\\d:)", "$1");
            By bySlot = By.xpath(strConfirmDetail.replace("<<REPLACEMENT>>", strExpected)
                    + " | " + strConfirmDetail.replace("<<REPLACEMENT>>", strExpectedNoZero));
            blResult = isAnyElementVisible(bySlot, 10);
            if (!blResult) {
                System.out.println("Alex Confirm step - MISSING slot :: " + strExpected + " / " + strExpectedNoZero);
                System.out.println("Alex Confirm step - PAGE TEXT >>>\n" + driver.findElement(By.tagName("body")).getText() + "\n<<< PAGE TEXT");
            }
            for (String strDetail : lstDetails) {
                String strDetailValue = TestDataUtil.getValue(strDetail).trim().toLowerCase(); // case-insensitive match (e.g. "Appointment is for yourself")
                System.out.println("Alex Confirm step - expected detail :: " + strDetailValue);
                if (!isAnyElementVisible(By.xpath(strConfirmAnyDetail.replace("<<REPLACEMENT>>", strDetailValue)), 10)) {
                    // TEMP-DEBUG: show what the Confirm step actually displays
                    System.out.println("Alex Confirm step - MISSING detail :: " + strDetailValue);
                    System.out.println("Alex Confirm step - PAGE TEXT >>>\n" + driver.findElement(By.tagName("body")).getText() + "\n<<< PAGE TEXT");
                    blResult = false;
                    continue;
                }
                // detail found and visible: blResult unchanged
            }
            takeScreenshot(driver);
        } catch (Exception e) {
            e.printStackTrace();
            takeScreenshot(driver);
            blResult = false;
        }
        return blResult;
    }

    /**
     * Upcoming Appointments tab: clicks "Cancel Appointment" on the card of the appointment booked earlier in the run.
     * The shared Non-Alex step builds the card time from AppointmentsPage.TemporarySlotCheck, which only the Non-Alex
     * flow sets (Alex runs gave "14 Dec 2026 0null"). Here the time comes from the Alex slot (AppointmentsPage.strSlotDate).
     * Test data: Status;Provider;Future date   e.g. Approved;Dr.GP1;AFTER_THREE_DAYS
     */
    /**
     * After cancelling: the card for the booked slot (date + Alex slot time) is no longer Approved and shows Cancelled.
     * Alex version of AppointmentsPage.verifyCancelAppointmentMessage, which builds the title from the old Non-Alex
     * slot variable (TemporarySlotCheck) and so looks for "dd MMM yyyy null".
     * Data: Status(Cancelled);Provider;DateKey
     */
    public boolean verifyAppointmentCancelled(List<String> lstDetails) {
        try {
            waitForBookingLoaderToClear();
            String strDate = DateUtil.getDate(TestDataUtil.getValue(lstDetails.get(2)), "dd MMM yyyy");
            String strSlot = AppointmentsPage.strSlotDate == null ? "" : AppointmentsPage.strSlotDate.trim();
            String strTime = strSlot.contains(",") ? strSlot.substring(0, strSlot.indexOf(',')).trim() : strSlot;
            if (strTime.matches("^\\d:.*")) {
                strTime = "0" + strTime;
            }
            String strTitle = strTime.isEmpty() ? strDate : strDate + " " + strTime;
            String strStatus = TestDataUtil.getValue(lstDetails.get(0)).trim();
            String strCard = "//mat-card[.//mat-card-title[contains(normalize-space(.),'" + strTitle + "')]]";
            By byApproved = By.xpath(strCard + "[contains(normalize-space(.),'Approved')]");
            By byCancelled = By.xpath(strCard + "[contains(normalize-space(.),'" + strStatus + "')]");
            System.out.println("Alex cancel - verifying :: " + strTitle + " | " + strStatus);
            for (int i = 0; i < 30; i++) {
                if (driver.findElements(byApproved).isEmpty() && isAnyElementVisible(byCancelled, 1)) {
                    WebElement elmntCard = driver.findElements(byCancelled).get(0);
                    jsScrollIntoView(elmntCard);
                    takeScreenshot(driver);
                    System.out.println("Alex cancel - card shows " + strStatus + " :: " + strTitle);
                    return true;
                }
                waitForSeconds(1);
            }
            takeScreenshot(driver);
            System.out.println("Alex cancel - not cancelled :: approved cards=" + driver.findElements(byApproved).size()
                    + ", " + strStatus + " cards=" + driver.findElements(byCancelled).size());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean clickCancelForBookedAppointment(List<String> lstDetails) {
        boolean blResult = false;
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(3);
            String strDate = DateUtil.getDate(TestDataUtil.getValue(lstDetails.get(2)), "dd MMM yyyy");
            String strSlot = AppointmentsPage.strSlotDate == null ? "" : AppointmentsPage.strSlotDate.trim();
            String strTime = strSlot.contains(",") ? strSlot.substring(0, strSlot.indexOf(',')).trim() : strSlot;
            if (strTime.matches("^\\d:.*")) {
                strTime = "0" + strTime;   // card titles show a 2-digit hour, e.g. 09:00 AM
            }
            String strCardTitle = strTime.isEmpty() ? strDate : strDate + " " + strTime;
            System.out.println("Alex cancel - card :: " + strCardTitle + " | " + lstDetails);
            WebElement elmntCancel = waitForElement(By.xpath(strCancelButtonOnCard
                    .replace("<<TITLE>>", strCardTitle)
                    .replace("<<STATUS>>", TestDataUtil.getValue(lstDetails.get(0)))
                    .replace("<<PROVIDER>>", TestDataUtil.getValue(lstDetails.get(1)))));
            jsScrollIntoView(elmntCancel);
            takeScreenshot(driver);
            jsClick(elmntCancel);
            waitForSeconds(3);
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
            takeScreenshot(driver);
        }
        return blResult;
    }

    /**
     * Date & Time step: checks the selected provider's name is shown. The old check (AppointmentsPage.VerifyDoctorNames)
     * only looked in a span; here any innermost element containing the name is accepted.
     * NOT VERIFIED LIVE: the element holding the provider name on the Date & Time step is not confirmed yet.
     */
    /**
     * Date & Time step: selects the appointment type pill (In-person / Video / Phone).
     * The shared AppointmentsPage.selectTypeOfAppointment uses a native click, which the sticky header intercepts
     * (pill at y=20) and the click is silently lost, so the type stays In-person. Here the pill is scrolled to the
     * centre and clicked with JavaScript.
     */
    public boolean selectAppointmentType(String strType) {
        boolean blResult = false;
        try {
            waitForBookingLoaderToClear();
            By byPill = By.xpath("(//span[contains(@class,'app-selected-type')][contains(normalize-space(.),'" + strType.trim() + "')])[1]");
            WebElement elmntPill = waitForElement(byPill);
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", elmntPill);
            WebElement elmntPillParent = elmntPill.findElement(By.xpath("./.."));
            System.out.println("Alex type pill '" + strType + "' class before :: " + elmntPillParent.getAttribute("class"));
            jsClick(elmntPill);
            waitForBookingLoaderToClear();
            waitForSeconds(1);
            System.out.println("Alex type pill '" + strType + "' class after  :: " + driver.findElement(byPill).findElement(By.xpath("./..")).getAttribute("class"));
            blResult = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return blResult;
    }

    /**
     * Date & Time step: clicks the target day in the calendar and checks the "Date: EEEE, d MMMM yyyy" label updates.
     * The shared AppointmentsPage.selectFutureDateOnCalenderAlex clicks the first span containing the day number
     * anywhere on the page and never checks the result, so after midnight the booking silently stayed on today.
     * @param strFutureDateKey test data date keyword, e.g. AFTER_THREE_DAYS
     */
    public boolean selectCalendarDate(String strFutureDateKey) {
        String strDay = DateUtil.getDate(strFutureDateKey, "d");
        String strMonthYear = DateUtil.getDate(strFutureDateKey, "MMMM yyyy");
        String strLabel = DateUtil.getDate(strFutureDateKey, "EEEE, d MMMM yyyy");
        System.out.println("Alex calendar - target :: " + strLabel);
        org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) driver;
        // Calendar container = smallest visible element showing the weekday headers and a "Month yyyy" header.
        String strFindCalendar = "var cands=[].slice.call(document.querySelectorAll('*')).filter(function(e){var t=e.innerText||'';"
                + "return e.offsetParent!==null && /\\bMon\\b/.test(t) && /\\bSun\\b/.test(t) && /(January|February|March|April|May|June|July|August|September|October|November|December) \\d{4}/.test(t);});"
                + "cands.sort(function(a,b){return (a.innerText||'').length-(b.innerText||'').length;}); return cands.length?cands[0]:null;";
        try {
            waitForBookingLoaderToClear();
            for (int i = 0; i < 3; i++) {
                WebElement elmntCalendar = (WebElement) js.executeScript(strFindCalendar);
                if (elmntCalendar == null) {
                    System.out.println("Alex calendar - calendar not found");
                    return false;
                }
                if (elmntCalendar.getText().contains(strMonthYear)) {
                    break;
                }
                // Target day is in a later month: click the calendar's last clickable header control (next arrow).
                Object nav = js.executeScript("var c=arguments[0]; var n=[].slice.call(c.querySelectorAll('button,[role=button],mat-icon,i,svg')).filter(function(e){return e.offsetParent!==null || e.tagName.toLowerCase()==='svg';});"
                        + "return n.length? n[n.length-1] : null;", elmntCalendar);
                System.out.println("Alex calendar - moving to next month, control :: " + nav);
                if (nav == null) {
                    return false;
                }
                js.executeScript("arguments[0].dispatchEvent(new MouseEvent('click',{bubbles:true}));", nav);
                waitForBookingLoaderToClear();
                waitForSeconds(1);
            }
            WebElement elmntCalendar = (WebElement) js.executeScript(strFindCalendar);
            WebElement elmntDay = (WebElement) js.executeScript("var c=arguments[0], d=arguments[1];"
                    + "var l=[].slice.call(c.querySelectorAll('*')).filter(function(e){return e.children.length===0 && (e.textContent||'').trim()===d && e.offsetParent!==null;});"
                    + "return l.length? l[0] : null;", elmntCalendar, strDay);
            if (elmntDay == null) {
                System.out.println("Alex calendar - day not found :: " + strDay);
                return false;
            }
            js.executeScript("arguments[0].scrollIntoView({block:'center'});", elmntDay);
            jsClick(elmntDay);
            waitForBookingLoaderToClear();
            for (int i = 0; i < 15; i++) {
                String strBody = String.valueOf(js.executeScript("return (document.body.innerText||'').replace(/\\s+/g,' ');"));
                if (strBody.contains(strLabel)) {
                    System.out.println("Alex calendar - selected :: " + strLabel);
                    return true;
                }
                waitForSeconds(1);
            }
            System.out.println("Alex calendar - date label did not change to :: " + strLabel);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Upcoming Appointments tab (after booking): finds the active card for the booked slot.
     * Test data: Status;Provider;Date keyword;Reasons   e.g. Approved;;TODAY;A new issue | WheelChair
     * A blank provider means "any provider" (the "By earliest available" flow assigns whoever is free).
     * The card title is "dd MMM yyyy h:mm a"; the slot time comes from AppointmentsPage.strSlotDate and is accepted
     * with or without the leading zero.
     */
    public boolean verifyBookedAppointmentInUpcomingTab(List<String> lstDetails) {
        try {
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            String strStatus = TestDataUtil.getValue(lstDetails.get(0)).trim();
            String strProvider = lstDetails.size() > 1 ? TestDataUtil.getValue(lstDetails.get(1)).trim() : "";
            String strDate = DateUtil.getDate(TestDataUtil.getValue(lstDetails.get(2)), "dd MMM yyyy");
            String strReason = lstDetails.size() > 3 ? TestDataUtil.getValue(lstDetails.get(3)).trim() : "";
            String strSlot = AppointmentsPage.strSlotDate == null ? "" : AppointmentsPage.strSlotDate.trim();
            String strTime = strSlot.contains(",") ? strSlot.substring(0, strSlot.indexOf(',')).trim() : strSlot;
            String strTitle = strDate + " " + strTime;
            String strTitleNoZero = strDate + " " + strTime.replaceFirst("^0(\\d:)", "$1");
            StringBuilder sbCard = new StringBuilder("//mat-card[.//mat-card-title[contains(normalize-space(.),'")
                    .append(strTitle).append("') or contains(normalize-space(.),'").append(strTitleNoZero).append("')]]")
                    .append("[contains(normalize-space(.),'").append(strStatus).append("')]");
            if (!strProvider.isEmpty()) {
                sbCard.append("[contains(normalize-space(.),'").append(strProvider).append("')]");
            }
            if (!strReason.isEmpty()) {
                sbCard.append("[contains(normalize-space(.),'").append(strReason).append("')]");
            }
            System.out.println("Alex Upcoming tab - expected card :: " + strTitle + " | " + strStatus + " | "
                    + (strProvider.isEmpty() ? "<any provider>" : strProvider) + " | " + strReason);
            By byCard = By.xpath(sbCard.toString());
            if (isAnyElementVisible(byCard, 20)) {
                takeScreenshot(driver);
                return true;
            }
            System.out.println("Alex Upcoming tab - card not found. Cards for " + strTitle + " ::");
            for (WebElement elmnt : driver.findElements(By.xpath("//mat-card[.//mat-card-title[contains(normalize-space(.),'"
                    + strTitle + "') or contains(normalize-space(.),'" + strTitleNoZero + "')]]"))) {
                System.out.println("  ---\n" + elmnt.getText());
            }
            takeScreenshot(driver);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Date & Time step: clicks the first available slot chip and records its time in AppointmentsPage.strSlotDate
     * (used by the Confirm-step and Upcoming-tab checks). The shared selectAvialableSlotDateTimeAlex uses a native
     * click that overlapping elements intercept (seen in the By location flow), losing the selection silently.
     */
    public boolean selectFirstAvailableSlot() {
        try {
            waitForBookingLoaderToClear();
            By bySlots = By.xpath("//div[contains(@class,'slot-item')]//mat-chip");
            WebElement elmntSlot = null;
            for (int i = 0; i < 30 && elmntSlot == null; i++) {
                for (WebElement elmnt : driver.findElements(bySlots)) {
                    try {
                        if (elmnt.isDisplayed() && !String.valueOf(elmnt.getAttribute("class")).contains("disabled")) {
                            elmntSlot = elmnt;
                            break;
                        }
                    } catch (Exception ignored) {
                        // stale chip while the slots reload
                    }
                }
                if (elmntSlot == null) {
                    waitForSeconds(1);
                }
            }
            if (elmntSlot == null) {
                System.out.println("Alex slot - no available slot chip");
                return false;
            }
            String strTime = elmntSlot.getText().trim();
            AppointmentsPage.strSlotDate = strTime;
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", elmntSlot);
            List<WebElement> lstAction = elmntSlot.findElements(By.xpath(".//*[contains(@class,'mdc-evolution-chip__action')]"));
            jsClick(lstAction.isEmpty() ? elmntSlot : lstAction.get(0));
            waitForBookingLoaderToClear();
            System.out.println("Alex slot - selected :: " + strTime + " (class: " + elmntSlot.getAttribute("class") + ")");
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Date & Time step > CONTINUE, then waits for the Confirm step ("I agree to the Terms & Conditions").
     * The shared clickConfirmButton uses a native click that the button bar intercepts; the failure was swallowed.
     */
    public boolean clickContinueOnDateTimeStep() {
        try {
            waitForBookingLoaderToClear();
            By byContinue = By.xpath("//button[.//span[contains(translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'CONTINUE')]]");
            WebElement elmntContinue = null;
            for (int i = 0; i < 10 && elmntContinue == null; i++) {
                for (WebElement elmnt : driver.findElements(byContinue)) {
                    if (elmnt.isDisplayed() && elmnt.isEnabled() && elmnt.getAttribute("disabled") == null) {
                        elmntContinue = elmnt;
                        break;
                    }
                }
                if (elmntContinue == null) {
                    waitForSeconds(1);
                }
            }
            if (elmntContinue == null) {
                System.out.println("Alex Continue - no enabled CONTINUE button (is a slot selected?)");
                return false;
            }
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", elmntContinue);
            jsClick(elmntContinue);
            waitForBookingLoaderToClear();
            // "I agree to the " and the "Terms & Conditions" link are separate text nodes.
            boolean blConfirm = isAnyElementVisible(By.xpath("//*[text()[contains(.,'I agree to the')]]"), 20);
            System.out.println("Alex Continue - Confirm step reached :: " + blConfirm);
            return blConfirm;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Confirm step > PAY NOW (after the Terms & Conditions are accepted). Waits for the button to be enabled,
     * clicks it with JavaScript and checks the page leaves the Confirm step (payment page opens).
     */
    public boolean clickPayNow() {
        try {
            waitForBookingLoaderToClear();
            By byPayNow = By.xpath("//button[.//span[contains(translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'PAY NOW')]]");
            WebElement elmntPayNow = null;
            for (int i = 0; i < 15 && elmntPayNow == null; i++) {
                for (WebElement elmnt : driver.findElements(byPayNow)) {
                    if (elmnt.isDisplayed() && elmnt.isEnabled() && elmnt.getAttribute("disabled") == null) {
                        elmntPayNow = elmnt;
                        break;
                    }
                }
                if (elmntPayNow == null) {
                    waitForSeconds(1);
                }
            }
            if (elmntPayNow == null) {
                System.out.println("Alex Pay Now - no enabled PAY NOW button (Terms & Conditions accepted?)");
                return false;
            }
            String strUrlBefore = driver.getCurrentUrl();
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", elmntPayNow);
            jsClick(elmntPayNow);
            waitForBookingLoaderToClear();
            By byConfirmStep = By.xpath("//*[text()[contains(.,'I agree to the')]]");
            // PAY NOW shows a "Payment" notice dialog ("All Payments made are collected by ...") with OK.
            // The dialog is left open: the next scenario's "I see page navigated to the payment option"
            // (AppointmentsPage.acceptThePaymentPopup) accepts it.
            By byPaymentOk = By.xpath("//*[contains(@class,'cdk-overlay-container') or self::mat-dialog-container]"
                    + "//button[normalize-space(.)='OK' or .//span[normalize-space(.)='OK']]");
            for (int i = 0; i < 30; i++) {
                if (isAnyElementVisible(byPaymentOk, 1)) {
                    System.out.println("Alex Pay Now - Payment notice dialog shown (left open for the payment step)");
                    takeScreenshot(driver);
                    return true;
                }
                if (!driver.getCurrentUrl().equals(strUrlBefore) || !isAnyElementVisible(byConfirmStep, 1)) {
                    System.out.println("Alex Pay Now - left Confirm step, URL :: " + driver.getCurrentUrl());
                    takeScreenshot(driver);
                    return true;
                }
            }
            System.out.println("Alex Pay Now - no Payment dialog and still on Confirm step");
            takeScreenshot(driver);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Payment notice dialog (shown after PAY NOW) > OK, then waits for the Payment Express card page.
     * The shared AppointmentsPage.acceptThePaymentPopup looks for the old div.alert-header-content popup.
     */
    public boolean acceptPaymentNoticeAndWaitForPaymentPage() {
        try {
            By byPaymentOk = By.xpath("//*[contains(@class,'cdk-overlay-container') or self::mat-dialog-container]"
                    + "//button[normalize-space(.)='OK' or .//span[normalize-space(.)='OK']]");
            WebElement elmntOk = null;
            for (int i = 0; i < 20 && elmntOk == null; i++) {
                for (WebElement elmnt : driver.findElements(byPaymentOk)) {
                    if (elmnt.isDisplayed()) {
                        elmntOk = elmnt;
                        break;
                    }
                }
                if (elmntOk == null) {
                    waitForSeconds(1);
                }
            }
            if (elmntOk == null) {
                System.out.println("Alex payment - Payment notice dialog not shown");
                return false;
            }
            jsClick(elmntOk);
            // The Payment Express checkout is embedded in the portal page (iframe#iframePayment), not a redirect.
            By byPaymentFrame = By.xpath("//iframe[@id='iframePayment' or contains(@src,'paymentexpress') or contains(@src,'windcave')]");
            for (int i = 0; i < 60; i++) {
                List<WebElement> lstFrames = driver.findElements(byPaymentFrame);
                if (!lstFrames.isEmpty()) {
                    System.out.println("Alex payment - payment checkout frame shown :: " + lstFrames.get(0).getAttribute("src"));
                    return true;
                }
                waitForSeconds(1);
            }
            System.out.println("Alex payment - payment checkout frame not shown, URL :: " + driver.getCurrentUrl());
            takeScreenshot(driver);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * After the card is submitted: the embedded Windcave checkout shows "Transaction Approved" with a Next button.
     * Clicks Next (inside iframe#iframePayment), returns to the portal page and waits for the booking confirmation.
     * The shared verifyPayOnlineAppointmentConfirm expects the old full-page redirect ("Book New Appointment" h1).
     */
    public boolean confirmOnlinePaymentApproved() {
        try {
            driver.switchTo().defaultContent();
            By byFrame = By.xpath("//iframe[@id='iframePayment' or contains(@src,'paymentexpress') or contains(@src,'windcave')]");
            if (!driver.findElements(byFrame).isEmpty()) {
                driver.switchTo().frame(driver.findElement(byFrame));
                if (!isAnyElementVisible(By.xpath("//*[text()[contains(.,'Transaction Approved')]]"), 30)) {
                    System.out.println("Alex payment - 'Transaction Approved' not shown :: "
                            + driver.findElement(By.tagName("body")).getText());
                    driver.switchTo().defaultContent();
                    return false;
                }
                System.out.println("Alex payment - Transaction Approved");
                By byNext = By.xpath("//*[(self::button or self::a or self::input) and (normalize-space(.)='Next' or @value='Next')]");
                WebElement elmntNext = waitForElement(byNext);
                jsClick(elmntNext);
                driver.switchTo().defaultContent();
            } else {
                System.out.println("Alex payment - payment frame already closed");
            }
            waitForBookingLoaderToClear();
            // Wait for the checkout frame to go away (portal takes over after Next).
            for (int i = 0; i < 30 && !driver.findElements(byFrame).isEmpty(); i++) {
                waitForSeconds(1);
            }
            waitForBookingLoaderToClear();
            // Portal confirmation: "Appointment Confirmed" / "Payment received" / Transaction number / GO TO APPOINTMENTS
            boolean blConfirmed = isAnyElementVisible(By.xpath("//*[text()[contains(.,'Appointment Confirmed')]]"), 30)
                    && isAnyElementVisible(By.xpath("//*[text()[contains(.,'Payment received')]]"), 10);
            takeScreenshot(driver);
            if (!blConfirmed) {
                System.out.println("Alex payment - confirmation not shown :: " + driver.findElement(By.tagName("body")).getText());
                return false;
            }
            System.out.println("Alex payment - Appointment Confirmed, Payment received");
            WebElement elmntGoTo = waitForElement(By.xpath("//button[.//span[contains(translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'GO TO APPOINTMENTS')]]"
                    + " | //*[self::a or self::button][contains(translate(normalize-space(.),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'GO TO APPOINTMENTS')]"));
            jsClick(elmntGoTo);
            waitForBookingLoaderToClear();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            try {
                driver.switchTo().defaultContent();
            } catch (Exception ignored) {
                // already on the top document
            }
        }
        return false;
    }

    /**
     * Account to Account (Windcave A2A test bank) payment inside the embedded checkout (Dec 2026).
     * Data: Method;Bank;CustomerId;Password;Account. Acts on whichever A2A screen is shown until the checkout
     * reports "Transaction Approved" or the portal shows "Appointment Confirmed".
     */
    public boolean payWithAccountToAccount(List<String> lstAccount) {
        String strBank = lstAccount.size() > 1 ? lstAccount.get(1).trim() : "";
        String strCustomerId = lstAccount.size() > 2 ? lstAccount.get(2).trim() : "";
        String strPassword = lstAccount.size() > 3 ? lstAccount.get(3).trim() : "";
        String strAccount = lstAccount.size() > 4 ? lstAccount.get(4).trim() : "";
        org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) driver;
        String strMainWindow = driver.getWindowHandle();
        By byFrame = By.xpath("//iframe[@id='iframePayment' or contains(@src,'paymentexpress') or contains(@src,'windcave')]");
        boolean blMethodClicked = false;
        java.util.Set<String> setDone = new java.util.HashSet<>();
        int intStage = 0;
        try {
            for (int i = 0; i < 90; i++) {
                // Context: newest window, then the checkout frame if present
                java.util.List<String> lstHandles = new java.util.ArrayList<>(driver.getWindowHandles());
                driver.switchTo().window(lstHandles.size() > 1 ? lstHandles.get(lstHandles.size() - 1) : strMainWindow);
                driver.switchTo().defaultContent();
                boolean blInFrame = false;
                if (!driver.findElements(byFrame).isEmpty()) {
                    driver.switchTo().frame(driver.findElement(byFrame));
                    blInFrame = true;
                }
                String strText = String.valueOf(js.executeScript("return (document.body && document.body.innerText) || '';"))
                        .replace(' ', ' ');
                String strLower = strText.toLowerCase();

                if (strLower.contains("transaction approved") || (!blInFrame && strLower.contains("appointment confirmed"))) {
                    System.out.println("Alex A2A - payment completed (" + (blInFrame ? "Transaction Approved" : "Appointment Confirmed") + ")");
                    takeScreenshot(driver);
                    driver.switchTo().defaultContent();
                    return true;
                }
                if (strLower.contains("transaction declined") ||strLower.contains("transaction failed")) {
                    dumpA2AStage(++intStage, "declined");
                    System.out.println("Alex A2A - payment declined :: " + strText);
                    driver.switchTo().defaultContent();
                    return false;
                }

                String strAction = null;
                if (isA2AVisible(By.name("CustomerId")) && !setDone.contains("credentials")) {
                    dumpA2AStage(++intStage, "credentials");
                    WebElement elmntId = driver.findElement(By.name("CustomerId"));
                    elmntId.clear();
                    elmntId.sendKeys(strCustomerId);
                    WebElement elmntPwd = driver.findElement(By.name("CustomerPassword"));
                    elmntPwd.clear();
                    elmntPwd.sendKeys(strPassword);
                    strAction = "credentials";
                } else if (isA2AVisible(By.name("SelectAccount")) && !setDone.contains("account")) {
                    dumpA2AStage(++intStage, "account");
                    List<WebElement> lstRadio = driver.findElements(By.xpath("//label[contains(normalize-space(.),'" + strAccount
                            + "')]/preceding-sibling::input[@name='SelectAccount'] | //label[contains(normalize-space(.),'" + strAccount
                            + "')]//input[@name='SelectAccount'] | //input[@name='SelectAccount'][@id=//label[contains(normalize-space(.),'"
                            + strAccount + "')]/@for]"));
                    if (lstRadio.isEmpty()) {
                        System.out.println("Alex A2A - account '" + strAccount + "' not found, using the first account");
                        lstRadio = driver.findElements(By.name("SelectAccount"));
                    }
                    jsClick(lstRadio.get(0));
                    strAction = "account";
                } else if (isA2AVisible(By.name("SelectBank")) && !setDone.contains("bank")) {
                    dumpA2AStage(++intStage, "bank");
                    org.openqa.selenium.support.ui.Select selBank = new org.openqa.selenium.support.ui.Select(driver.findElement(By.name("SelectBank")));
                    String strChosen = null;
                    for (WebElement opt : selBank.getOptions()) {
                        String strOpt = (opt.getText() + " " + opt.getAttribute("value")).toLowerCase();
                        if (!strBank.isEmpty() && strOpt.contains(strBank.toLowerCase())) {
                            strChosen = opt.getText();
                            break;
                        }
                    }
                    if (strChosen == null) {
                        for (WebElement opt : selBank.getOptions()) {
                            if (opt.getText().trim().equalsIgnoreCase("ASB")) {
                                strChosen = opt.getText();
                                break;
                            }
                        }
                    }
                    if (strChosen != null) {
                        selBank.selectByVisibleText(strChosen);
                    } else {
                        selBank.selectByIndex(selBank.getOptions().size() > 1 ? 1 : 0);
                    }
                    System.out.println("Alex A2A - bank selected :: " + selBank.getFirstSelectedOption().getText());
                    for (WebElement chk : driver.findElements(By.xpath("//input[@type='checkbox']"))) {
                        if (chk.isEnabled() && !chk.isSelected()) {
                            jsClick(chk);
                        }
                    }
                    strAction = "bank";
                } else if ((strLower.contains("references that will appear") || strLower.contains("review the following references"))
                        && !setDone.contains("reference")) {
                    dumpA2AStage(++intStage, "reference");
                    strAction = "reference";
                } else if (strLower.contains("payment has completed successfully") && !setDone.contains("success")) {
                    dumpA2AStage(++intStage, "success");
                    strAction = "success";
                } else if (blInFrame && !blMethodClicked) {
                    dumpA2AStage(++intStage, "checkout");
                    // Checkout method list: Apple Pay / Google Pay / Visa-MC / account2account
                    Object clicked = js.executeScript(
                            "var all=document.querySelectorAll('input,label,button,a,div,span,img,li');var best=null;"
                                    + "for(var i=0;i<all.length;i++){var e=all[i];var r=e.getBoundingClientRect();if(r.width==0||r.height==0)continue;"
                                    + "var s=((e.innerText||'')+' '+(e.id||'')+' '+(e.getAttribute('alt')||'')+' '+(e.getAttribute('value')||'')+' '+(e.className||'')+' '+(e.getAttribute('title')||'')).toLowerCase().replace(/\\s+/g,'');"
                                    + "if(s.indexOf('account2account')>=0||s.indexOf('accounttoaccount')>=0){if(!best||(best.contains(e)))best=e;}}"
                                    + "if(!best)return null;best.scrollIntoView({block:'center'});best.click();return best.outerHTML.substring(0,200);");
                    if (clicked != null) {
                        System.out.println("Alex A2A - method clicked :: " + clicked);
                        blMethodClicked = true;
                        waitForSeconds(3);
                        // Some checkouts need a Pay/Submit after choosing the method
                        clickA2AButton(new String[]{"PAY", "SUBMIT", "CONTINUE", "NEXT", "PROCEED"});
                        waitForSeconds(3);
                        continue;
                    }
                }

                if (strAction != null) {
                    setDone.add(strAction);
                    takeScreenshot(driver);
                    boolean blNext = clickA2AButton(new String[]{"NEXT", "CONTINUE", "SUBMIT", "PAY", "CONFIRM", "LOGIN", "LOG IN"});
                    System.out.println("Alex A2A - " + strAction + " done, next clicked=" + blNext);
                    waitForSeconds(4);
                    continue;
                }
                waitForSeconds(2);
            }
            dumpA2AStage(++intStage, "timeout");
            System.out.println("Alex A2A - payment did not complete. Steps done: " + setDone + ", method clicked=" + blMethodClicked);
        } catch (Exception e) {
            e.printStackTrace();
            dumpA2AStage(++intStage, "error");
        }
        try {
            driver.switchTo().window(strMainWindow);
            driver.switchTo().defaultContent();
        } catch (Exception ignored) {
            // window already gone
        }
        return false;
    }

    private boolean isA2AVisible(By by) {
        for (WebElement elmnt : driver.findElements(by)) {
            try {
                if (elmnt.isDisplayed()) {
                    return true;
                }
            } catch (Exception ignored) {
                // stale element: try the next one
            }
        }
        return false;
    }

    /** Clicks the first visible, enabled button-like element whose text/value equals one of the labels (case-insensitive). */
    private boolean clickA2AButton(String[] arrLabels) {
        for (String strLabel : arrLabels) {
            String strUp = "translate(normalize-space(%s),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')";
            String strXpath = "//*[self::button or self::a or self::input[@type='submit' or @type='button'] or self::div or self::span]"
                    + "[" + String.format(strUp, ".") + "='" + strLabel + "' or " + String.format(strUp, "@value") + "='" + strLabel + "']";
            List<WebElement> lstMatches = new java.util.ArrayList<>(driver.findElements(By.xpath(strXpath)));
            java.util.Collections.reverse(lstMatches); // innermost element first
            for (WebElement elmnt : lstMatches) {
                try {
                    if (elmnt.isDisplayed() && elmnt.isEnabled()) {
                        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", elmnt);
                        jsClick(elmnt);
                        return true;
                    }
                } catch (Exception ignored) {
                    // stale element: try the next one
                }
            }
        }
        return false;
    }

    /** Saves the current A2A screen's HTML under target/alex-a2a for diagnosis. */
    private void dumpA2AStage(int intStage, String strName) {
        try {
            java.nio.file.Path dir = java.nio.file.Paths.get("target", "alex-a2a");
            java.nio.file.Files.createDirectories(dir);
            java.nio.file.Files.write(dir.resolve(intStage + "-" + strName + ".html"),
                    driver.getPageSource().getBytes(java.nio.charset.StandardCharsets.UTF_8));
            System.out.println("Alex A2A - stage " + intStage + " (" + strName + ") url=" + driver.getCurrentUrl());
        } catch (Exception e) {
            System.out.println("Alex A2A - could not save stage " + strName + " :: " + e.getMessage());
        }
    }

    public boolean verifyProviderOnDateTimeStep(String strProviderName) {
        waitForElementDisappear(driver, By.xpath(elmntSpinner));
        String strName = strProviderName.trim();
        // Date & Time step (Dec 2026): the provider is shown as the value of the "Select Provider" field,
        // so check visible text and input/select values (case-insensitive, non-breaking spaces normalised).
        String strJs = "var n=arguments[0].replace(/\\s+/g,' ').toLowerCase();"
                + "var t=(document.body.innerText||'').replace(/[\\u00a0\\s]+/g,' ').toLowerCase();"
                + "if(t.indexOf(n)>=0) return true;"
                + "var f=document.querySelectorAll('input,select,textarea');"
                + "for(var i=0;i<f.length;i++){var v=(f[i].value||'').replace(/[\\u00a0\\s]+/g,' ').toLowerCase(); if(v.indexOf(n)>=0) return true;}"
                + "return false;";
        for (int i = 0; i < 30; i++) {
            Object found = ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(strJs, strName);
            if (Boolean.TRUE.equals(found)) {
                return true;
            }
            waitForSeconds(1);
        }
        System.out.println("Alex Date & Time step - provider not shown :: " + strName);
        return false;
    }

//    Testing
}
