package Happy_Path_Patient_Mobile_App.screens;

import cap.common.BaseScreen;
import cap.utilities.TestDataUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * One shared handler for the Manage My Health app's popups and alternative
 * paths on Android (MMH-881 shared fix 3, 21 Dec 2026).
 *
 * <p>It owns the single copy of:</p>
 * <ul>
 *   <li>the exit prompt dismissal with the Job F stale-button retry logic
 *       (previously LoginScreen.dismissExitPromptIfShown; also used now by
 *       HealthIndicatorsScreen instead of its own stale-prone tap);</li>
 *   <li>the blocking app modal dismissal: the 'Information' alert with OK and
 *       the 'Payment Options' bottom sheet with Close (previously private in
 *       LoginScreen.dismissBlockingAppModal);</li>
 *   <li>the Information dialogs' locators and waits:
 *       'Your appointment request for ... was sent.' (appointment sent),
 *       'All payments made are collected...' (payment information),
 *       'Repeat prescription request sent successfully!' and the
 *       'Information' header;</li>
 *   <li>the Job C after-CONTINUE state classification and CONTINUE / PAY AT
 *       HEALTH CENTRE handling (previously private in AppointmentsScreen),
 *       unchanged in behaviour: same locators, timeouts, attempts, messages,
 *       states, return values and [appt-continue] log lines;</li>
 *   <li>the optional post-authentication 'Confirm!' popup dismissal
 *       (previously HomeScreen.dismissConfirmPopUpIfShown).</li>
 * </ul>
 */
public class AppPopupHandler extends BaseScreen {

    // ---------- Variables ----------

    private static final int MODAL_DISMISS_SETTLE_SECONDS = 10;
    public static final int MAX_MODAL_DISMISSALS_PER_RECOVERY = 4;

    private static final int MODAL_NOT_FOUND = 0;
    private static final int MODAL_DISMISSED = 1;
    private static final int MODAL_DISMISS_FAILED = 2;

    // ------------------------------------------------------------------
    // Job C: Confirm Appointment CONTINUE -> Payment Options / sent dialog
    // (previously private in AppointmentsScreen; unchanged in behaviour).
    // ------------------------------------------------------------------
    private static final long APPT_CONTINUE_POLL_MILLIS = 300L;
    private static final long APPT_CONFIRM_STUCK_MILLIS = 4000L;
    private static final long APPT_CONTINUE_STATE_TIMEOUT_MILLIS = 20000L;
    private static final int MAX_MESSAGE_COMPOSE_TAPS = 3;
    private static final long MESSAGE_COMPOSE_WAIT_MS = 90000L;
    private static final long MESSAGE_INBOX_STUCK_MS = 20000L;
    private static final long MESSAGE_UNKNOWN_PAGE_WAIT_MS = 30000L;
    private static final long SIGNOUT_CONFIRM_WAIT_MS = 30000L;
    private static final long SIGNOUT_LOGIN_WAIT_MS = 30000L;

    public AppPopupHandler(WebDriver driver) {
        super(driver);
    }

    // ---------- Locators ----------

    private static final By ANDROID_ANY_TEXT = By.xpath("//*[@text!='']");

    // ------------------------------------------------------------------
    // Blocking app modals: Information alert with OK, Payment Options
    // bottom sheet with Close (previously private in LoginScreen).
    // ------------------------------------------------------------------
    private static final By ANDROID_ALERT_OK_BUTTON = By.xpath("//android.widget.Button[@text='OK']");
    private static final By ANDROID_ALERT_INFORMATION_HEADER =
            By.xpath("//android.widget.TextView[@text='Information']");
    private static final By ANDROID_PAYMENT_SHEET_CLOSE_BUTTON =
            By.xpath("//android.widget.Button[@text='Close']");
    private static final By ANDROID_PAYMENT_SHEET_TITLE =
            By.xpath("//android.widget.TextView[@text='Payment Options']");

    // ------------------------------------------------------------------
    // Information dialogs (single copy of the dialog locators/waits).
    // Screens still print/attach and assert the dialog text in their steps.
    // ------------------------------------------------------------------
    private static final By APPOINTMENT_REQUEST_SENT_DIALOG = By.xpath(
            "//android.widget.TextView[@text='Information']/following-sibling::android.widget.TextView[contains(@text,'Your appointment request for')]");
    private static final By APPOINTMENT_PAYMENT_INFORMATION_DIALOG = By.xpath(
            "//android.widget.TextView[@text='Information']/following-sibling::android.widget.TextView[contains(@text,'All payments made are collected')]");
    private static final By REPEAT_PRESCRIPTION_REQUEST_SENT_DIALOG = By.xpath(
            "//android.widget.TextView[@text='Information']/following-sibling::android.widget.TextView[@text='Repeat prescription request sent successfully!']");

    // ------------------------------------------------------------------
    // Optional post-authentication 'Confirm!' popup (previously
    // HomeScreen.dismissConfirmPopUpIfShown).
    // ------------------------------------------------------------------
    private static final By CONFIRM_POPUP_TEXT = By.xpath("//android.widget.TextView[@text='Confirm!']");
    private static final By CONFIRM_POPUP_CLICKABLE =
            By.xpath("//*[@text='Confirm!']/ancestor-or-self::*[@clickable='true'][1]");
    private static final By PAYMENT_PAGE_TITLE = By.xpath("//android.widget.TextView[@text='Payment Options']");
    private static final By PAY_AT_HEALTH_CENTRE_BUTTON =
            By.xpath("//android.widget.Button[@text='PAY AT HEALTH CENTRE']");
    private static final By ANY_DIALOG_OR_SPINNER = By.xpath(
            "//android.widget.TextView[@text='Information'] | //android.widget.Button[@text='OK']"
                    + " | //android.widget.ProgressBar | //*[contains(@text,'Please wait') or contains(@text,'Loading')]");
    private static final By CONFIRM_APPOINTMENT_HEADER = By.xpath(
            "//android.widget.Button[@content-desc=\"Confirm Appointment\"] | //android.widget.Button[@text=\"Confirm Appointment\"]");
    private static final By CONTINUE_BUTTON = By.xpath("//android.widget.Button[@text='CONTINUE']");

    // ------------------------------------------------------------------
    // MMH-881 shared fix 3b (21 Dec 2026): the 'Select Location' alternative
    // pages found in full run v3.
    //  * RRP: tapping 'Repeat New Prescription' sometimes opens the
    //    'Repeat Prescription Status' page (header back control with the title
    //    'Repeat Prescription Status'; body either 'No records found.' or the
    //    request cards list) instead of Select Location. Positive header/title
    //    identification only; recover to the RRP landing page via its header
    //    back control (or app back navigation) bounded, then the RRP guard
    //    enters Repeat New Prescription again; only the real Select Location
    //    page is accepted.
    //  * Message: tapping the compose icon sometimes leaves the app on the
    //    Inbox list page (Inbox header + Inbox/Sent/Archive tabs with Inbox
    //    selected + compose icon). Positive identification only; tap the
    //    compose icon again bounded until the compose 'Select Location' page
    //    is displayed. Unknown pages fail strict with their visible texts.
    // ------------------------------------------------------------------
    private static final By RP_STATUS_HEADER = By.xpath(
            "//android.widget.Button[translate(@text,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')='repeat prescription status'"
                    + " or translate(@content-desc,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')='repeat prescription status']"
                    + " | //*[@content-desc='Repeat Prescription Status' or @content-desc='Repeat prescription status']"
                    + " | //*[@text='Repeat Prescription Status']");
    private static final By RP_STATUS_NO_RECORDS =
            By.xpath("//android.widget.TextView[@text='No records found.']");
    private static final By RP_LANDING_NEW_PRESCRIPTION =
            By.xpath("//android.widget.TextView[@text='Repeat New Prescription']");
    private static final By HOME_TAB_SELECTED = By.xpath(
            "//*[@text='home Home'] | //android.view.View[@resource-id='tab-button-home']/android.view.View[@text='Home' and @selected='true']");
    private static final By HOME_REPEAT_PRESCRIPTIONS_TILE =
            By.xpath("//android.widget.TextView[@text='Repeat Prescriptions']");

    // Message Inbox list page (8.8.1 survey 881home2-jobB-survey1-03-inbox-before-send2):
    // header Button 'Inbox' [7,170][288,260], compose icon is the second
    // Button [950,170][1068,260] (existing MessageScreen.iconCompose locator),
    // tabs are clickable Views Inbox (selected) | Sent | Archive.
    private static final By MESSAGE_INBOX_HEADER = By.xpath("//android.widget.Button[@text='Inbox']");
    private static final By MESSAGE_INBOX_TAB_INBOX_SELECTED =
            By.xpath("//android.view.View[@text='Inbox' and @selected='true']");
    private static final By MESSAGE_INBOX_TAB_SENT = By.xpath("//android.view.View[@text='Sent']");
    private static final By MESSAGE_INBOX_TAB_ARCHIVE = By.xpath("//android.view.View[@text='Archive']");
    private static final By MESSAGE_COMPOSE_ICON = By.xpath("(//android.widget.Button)[2]");
    // MMH-881 fix 4a: the compose 'Select Location' page marker is matched by
    // its exact visible text/content-desc across node classes (TextView / View
    // / Button), not a TextView-only xpath (the 21 Dec log showed the page with
    // 'Select Location' visible but the TextView-only check missed it).
    private static final By MESSAGE_SELECT_LOCATION_PAGE =
            By.xpath("//*[@text='Select Location' or @content-desc='Select Location']");

    // ------------------------------------------------------------------
    // MMH-881 shared fix 4a (22 Dec 2026): shared sign-out path.
    // 8.8.1 evidence: tapping the Home logout control can either land directly
    // on the sign-in screen (no 'Yes' confirmation appeared within 30 s in the
    // 21 Dec run) or show the 'Are you sure you want to logout?' dialog
    // (Information / Yes / No, ALEX probe dump). The shared path taps the
    // logout control once and then polls, bounded, for the login screen or a
    // real confirmation button (case-insensitive Yes/YES text or content-desc,
    // or OK/Logout-style confirm only while a logout dialog text is shown),
    // logs the real visible texts and fails loud with those texts if neither
    // the login screen nor a confirm appears.
    // ------------------------------------------------------------------
    // ------------------------------------------------------------------
    // MMH-881 shared fix 4c (22 Dec 2026): Android system ANR dialog
    // "ManageMyHealth isn't responding" with "Close app" / "Wait" (seen in
    // the 22 Dec start-screen screenshots over the Welcome/login page). Tap
    // "Wait" to keep the app running; only when the ANR wording is displayed.
    // ------------------------------------------------------------------
    private static final By ANR_DIALOG_TEXT = By.xpath(
            "//*[contains(translate(@text,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'responding')"
                    + " or contains(translate(@text,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'close app')]");
    private static final By ANR_WAIT_BUTTON = By.xpath(
            "//*[translate(@text,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')='wait'"
                    + " or translate(@content-desc,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')='wait']");

    private static final By LOGOUT_CONTROL = By.xpath(
            "//android.widget.Button[@text='log out outline']"
                    + " | (//android.widget.TextView[(@text='Hi' or starts-with(@text,'Hi '))]"
                    + "/parent::android.view.View/android.view.View/android.widget.Button[@text=''])[last()]");
    private static final By LOGIN_LOGO = By.xpath("//android.widget.Image[@text='loginLogo']");
    private static final By LOGIN_SIGN_IN_BUTTON = By.xpath("//android.widget.Button[@text='SIGN IN']");
    private static final By LOGOUT_CONFIRM_YES = By.xpath(
            "//android.widget.Button[translate(@text,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')='yes'"
                    + " or translate(@content-desc,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')='yes']");
    private static final By LOGOUT_DIALOG_OK = By.xpath(
            "//android.widget.Button[translate(@text,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')='ok'"
                    + " or translate(@content-desc,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')='ok']");
    private static final By LOGOUT_DIALOG_TEXT = By.xpath(
            "//*[contains(translate(@text,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'log out')"
                    + " or contains(translate(@text,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'logout')]");

    private static final String strAnyTextLocator =
            "//*[@text=<<TEXT>>]";
    private static final String strButtonTextLocator =
            "//android.widget.Button[@text=<<TEXT>>]";

    // ---------- Functions ----------

    // ------------------------------------------------------------------
    // Shared UI wait primitives (the single implementation; LoginScreen
    // delegates its findDisplayedWithin / isShown to these).
    // ------------------------------------------------------------------
    public WebElement findDisplayedWithin(By locator, int seconds) {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(seconds))
                    .until(ignored -> {
                        try {
                            return driver.findElements(locator).stream()
                                    .filter(this::isShown)
                                    .findFirst().orElse(null);
                        } catch (WebDriverException rootTimeout) {
                            // MMH-881 fix 4c: a single transient "Timed out ...
                            // waiting for the root AccessibilityNodeInfo" on a
                            // busy device must not abort the bounded wait; treat
                            // this poll as not-found and let the existing wait
                            // timeout stay the only bound.
                            if (isTransientRootNodeTimeout(rootTimeout)) {
                                System.out.println("[app-popup] transient root AccessibilityNodeInfo timeout on lookup, poll retried within the "
                                        + seconds + " s wait: " + locator);
                                return null;
                            }
                            throw rootTimeout;
                        }
                    });
        } catch (TimeoutException notFound) {
            return null;
        }
    }

    private static boolean isTransientRootNodeTimeout(WebDriverException e) {
        String message = e.getMessage();
        return message != null && (message.contains("root AccessibilityNodeInfo")
                || message.contains("waiting for the root"));
    }

    public boolean isShown(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (RuntimeException notPresentOrStale) {
            return false;
        }
    }

    private WebElement firstDisplayedNow(By locator) {
        try {
            for (WebElement element : driver.findElements(locator)) {
                if (isShown(element)) {
                    return element;
                }
            }
        } catch (RuntimeException ignored) {
            // page source unavailable during a transition; the caller's loop retries
        }
        return null;
    }

    private static String xpathLiteral(String value) {
        if (!value.contains("'")) {
            return "'" + value + "'";
        }
        if (!value.contains("\"")) {
            return "\"" + value + "\"";
        }
        return "concat('" + value.replace("'", "',\"'\",'") + "')";
    }

    private By byTextFromKey(String dataKey) {
        String value = TestDataUtil.getValue(dataKey);
        return value == null || value.trim().isEmpty()
                ? null : By.xpath(strAnyTextLocator.replace("<<TEXT>>", xpathLiteral(value.trim())));
    }

    private By byButtonTextFromKey(String dataKey) {
        String value = TestDataUtil.getValue(dataKey);
        return value == null || value.trim().isEmpty()
                ? null : By.xpath(strButtonTextLocator.replace("<<TEXT>>", xpathLiteral(value.trim())));
    }

    public String visibleTextSummary() {
        try {
            StringBuilder summary = new StringBuilder();
            for (WebElement element : driver.findElements(ANDROID_ANY_TEXT)) {
                if (isShown(element)) {
                    String text = element.getText();
                    if (text != null && !text.trim().isEmpty() && summary.indexOf(text.trim()) < 0) {
                        summary.append(text.trim()).append(" | ");
                    }
                }
            }
            return summary.length() == 0 ? "(none)" : summary.toString();
        } catch (RuntimeException e) {
            return "(unavailable)";
        }
    }

    // Capped visible-text dump for failure diagnostics (unknown pages must fail
    // with their texts logged without printing an unbounded page tree).
    public String visibleTextSummaryCapped(int maxChars) {
        String full = visibleTextSummary();
        if (full == null) {
            return "(unavailable)";
        }
        if (full.length() <= maxChars) {
            return full;
        }
        return full.substring(0, maxChars) + "... (truncated, " + full.length() + " chars total)";
    }

    // ------------------------------------------------------------------
    // Exit prompt (Job F stale-button logic, unchanged in behaviour).
    // ------------------------------------------------------------------
    /**
     * Declines the app's exit prompt when it is shown over the current screen.
     * The prompt and dismissal captions come from the mobile test-data workbook
     * (the keys the Health Indicators screens already use).
     *
     * @return true when a prompt was shown (and dismissed), so the caller
     *         re-classifies the screen
     */
    public boolean dismissExitPromptIfShown() {
        By prompt = byTextFromKey("&HP_HI_EXIT_PROMPT&");
        if (prompt == null || findDisplayedWithin(prompt, 1) == null) {
            return false;
        }
        By dismiss = byButtonTextFromKey("&HP_HI_EXIT_DISMISS&");
        // 8.8.1 Job F (881home2-jobA-v2: StaleElementReferenceException on the
        // exit prompt's 'No' button between being found and being clicked, which
        // failed the scenario at login): on a stale or vanished 'No' button look
        // the prompt up again. If the prompt is gone, treat it as dismissed
        // (true). If it is still shown, find the button again and click, at most
        // 3 attempts in total; if the prompt is still shown after that, fail
        // with a clear message. Only stale and not-found errors are caught.
        if (dismiss == null) {
            return true;
        }
        for (int attempt = 1; attempt <= 3; attempt++) {
            WebElement no = null;
            try {
                no = findDisplayedWithin(dismiss, attempt == 1 ? 3 : 2);
            } catch (StaleElementReferenceException | NoSuchElementException e) {
                System.out.println("[login-exit-prompt] exit prompt button lookup stale/not found on attempt "
                        + attempt + " (" + e.getClass().getSimpleName() + "); re-checking the prompt");
            }
            if (no != null) {
                try {
                    no.click();
                    waitForSecond(1);
                } catch (StaleElementReferenceException | NoSuchElementException e) {
                    System.out.println("[login-exit-prompt] exit prompt button click stale/not found on attempt "
                            + attempt + " (" + e.getClass().getSimpleName() + "); re-checking the prompt");
                }
            }
            // Prompt gone means dismissed; still shown means retry the button.
            if (findDisplayedWithin(prompt, 1) == null) {
                return true;
            }
            System.out.println("[login-exit-prompt] exit prompt still shown after attempt " + attempt
                    + " to click the dismissal button");
        }
        throw new IllegalStateException("Exit prompt (HP_HI_EXIT_PROMPT) is still shown after 3 attempts to click the "
                + "dismissal button (HP_HI_EXIT_DISMISS, stale or vanished); visible texts: " + visibleTextSummary());
    }

    public boolean isInformationDialogShown() {
        return firstDisplayedNow(ANDROID_ALERT_INFORMATION_HEADER) != null;
    }

    public boolean isPaymentOptionsSheetShown() {
        return firstDisplayedNow(ANDROID_PAYMENT_SHEET_CLOSE_BUTTON) != null
                && firstDisplayedNow(ANDROID_PAYMENT_SHEET_TITLE) != null;
    }

    private int tryDismissInformationDialog() {
        WebElement ok = firstDisplayedNow(ANDROID_ALERT_OK_BUTTON);
        if (ok != null && firstDisplayedNow(ANDROID_ALERT_INFORMATION_HEADER) != null) {
            System.out.println("[signin-skip] dismissing the blocking app Information alert with OK;"
                    + " visible texts: " + visibleTextSummary());
            try {
                ok.click();
            } catch (RuntimeException clickFailed) {
                System.out.println("[signin-skip] the Information alert OK tap threw "
                        + clickFailed.getClass().getSimpleName());
                return MODAL_DISMISS_FAILED;
            }
            waitForControlToClear(ANDROID_ALERT_OK_BUTTON);
            return MODAL_DISMISSED;
        }
        return MODAL_NOT_FOUND;
    }

    private int tryDismissPaymentOptionsSheet() {
        WebElement close = firstDisplayedNow(ANDROID_PAYMENT_SHEET_CLOSE_BUTTON);
        if (close != null && firstDisplayedNow(ANDROID_PAYMENT_SHEET_TITLE) != null) {
            System.out.println("[signin-skip] closing the blocking app Payment Options sheet with Close;"
                    + " visible texts: " + visibleTextSummary());
            try {
                close.click();
            } catch (RuntimeException clickFailed) {
                System.out.println("[signin-skip] the Payment Options Close tap threw "
                        + clickFailed.getClass().getSimpleName());
                return MODAL_DISMISS_FAILED;
            }
            waitForControlToClear(ANDROID_PAYMENT_SHEET_CLOSE_BUTTON);
            return MODAL_DISMISSED;
        }
        return MODAL_NOT_FOUND;
    }

    public boolean dismissInformationDialog() {
        return tryDismissInformationDialog() == MODAL_DISMISSED;
    }

    public boolean dismissPaymentOptionsSheet() {
        return tryDismissPaymentOptionsSheet() == MODAL_DISMISSED;
    }

    /**
     * Dismisses a blocking app modal when the 8.8.1 tree publishes one of the
     * two known recovery blockers: the 'Information' alert with its OK button,
     * or the 'Payment Options' bottom sheet with its Close button. Waits,
     * bounded, for the control to clear after the tap. Returns true when a
     * blocking modal was dismissed. The control flow is identical to the
     * previous LoginScreen implementation: the Information alert is tried
     * first; its failed tap returns false without trying the other sheet.
     */
    public boolean dismissBlockingAppModal() {
        int information = tryDismissInformationDialog();
        if (information == MODAL_DISMISSED) {
            return true;
        }
        if (information == MODAL_DISMISS_FAILED) {
            return false;
        }
        return tryDismissPaymentOptionsSheet() == MODAL_DISMISSED;
    }

    private void waitForControlToClear(By locator) {
        long deadline = System.currentTimeMillis() + MODAL_DISMISS_SETTLE_SECONDS * 1000L;
        while (System.currentTimeMillis() < deadline) {
            if (findDisplayedWithin(locator, 1) == null) {
                return;
            }
        }
    }

    public WebElement waitForInformationDialogHeader() {
        return waitForElement(ANDROID_ALERT_INFORMATION_HEADER);
    }

    public WebElement waitForAppointmentRequestSentDialog() {
        return waitForElement(APPOINTMENT_REQUEST_SENT_DIALOG);
    }

    public WebElement waitForAppointmentPaymentInformationDialog() {
        return waitForElement(APPOINTMENT_PAYMENT_INFORMATION_DIALOG);
    }

    public boolean isRepeatPrescriptionRequestSentDialogShown() {
        return firstDisplayedNow(REPEAT_PRESCRIPTION_REQUEST_SENT_DIALOG) != null;
    }

    public WebElement waitForRepeatPrescriptionRequestSentDialog() {
        return waitForElement(REPEAT_PRESCRIPTION_REQUEST_SENT_DIALOG);
    }

    public boolean isAppointmentRequestSentDialogShown() {
        return isDisplayedNow(APPOINTMENT_REQUEST_SENT_DIALOG);
    }

    public void tapOk() {
        WebElement ok = waitForElement(ANDROID_ALERT_OK_BUTTON);
        click(ok);
    }

    /** Cheap, wait-free check for the optional post-authentication 'Confirm!' popup. */
    public boolean isConfirmPopUpShown() {
        return firstDisplayedNow(CONFIRM_POPUP_TEXT) != null;
    }

    /**
     * Dismisses the optional 'Confirm!' popup shown over Home right after
     * authentication. The popup is optional, so a short bounded (5 s) check
     * replaces the previous long wait that stalled every Home verification.
     * A visible clickable ancestor/self of the 'Confirm!' node is used when the
     * app publishes one; otherwise (no accessible control in the tree) the
     * popup is dismissed with a runtime-computed tap at the centre of the
     * located 'Confirm!' node (the old fixed coordinate is gone).
     */
    public void dismissConfirmPopUpIfShown() {
        WebElement popup = findDisplayedWithin(CONFIRM_POPUP_TEXT, 5);
        if (popup == null) {
            // The Confirm! popup is optional; nothing to dismiss.
            return;
        }
        WebElement control = firstDisplayedNow(CONFIRM_POPUP_CLICKABLE);
        if (control != null) {
            try {
                control.click();
                System.out.println("[app-popup] Confirm! popup dismissed through its clickable control");
                return;
            } catch (RuntimeException clickFailed) {
                System.out.println("[app-popup] Confirm! popup clickable-control tap threw "
                        + clickFailed.getClass().getSimpleName() + "; falling back to a runtime-computed tap");
            }
        }
        try {
            WebElement target = firstDisplayedNow(CONFIRM_POPUP_TEXT);
            if (target == null) {
                return;
            }
            Rectangle bounds = target.getRect();
            int x = bounds.getX() + bounds.getWidth() / 2;
            int y = bounds.getY() + bounds.getHeight() / 2;
            System.out.println("[app-popup] Confirm! popup has no accessible control - runtime-computed tap at ("
                    + x + "," + y + ") from bounds " + bounds);
            tapByCoordinates(x, y);
        } catch (RuntimeException dismissedOrStale) {
            // The popup disappeared while being dismissed.
        }
    }

    private void pauseAppt(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Interrupted during pauseAppt: " + e.getMessage());
        }
    }

    private boolean isDisplayedNow(By by) {
        try {
            for (WebElement element : driver.findElements(by)) {
                try {
                    if (element.isDisplayed()) {
                        return true;
                    }
                } catch (RuntimeException ignored) {
                    // element went stale while the WebView re-rendered
                }
            }
        } catch (RuntimeException e) {
            // page unavailable during a transition
        }
        return false;
    }

    public boolean isPaymentPageShown() {
        return isDisplayedNow(PAYMENT_PAGE_TITLE) || isDisplayedNow(PAY_AT_HEALTH_CENTRE_BUTTON);
    }

    public boolean isPaymentPageReadyForPayAtHealthCentre() {
        return isDisplayedNow(PAYMENT_PAGE_TITLE) && isDisplayedNow(PAY_AT_HEALTH_CENTRE_BUTTON);
    }

    public String appointmentAfterContinueState() {
        if (isDisplayedNow(APPOINTMENT_REQUEST_SENT_DIALOG)) {
            return "sent";
        }
        if (isPaymentPageShown()) {
            return "payment";
        }
        if (isDisplayedNow(ANY_DIALOG_OR_SPINNER)) {
            return "busy";
        }
        if (isDisplayedNow(CONFIRM_APPOINTMENT_HEADER) && isDisplayedNow(CONTINUE_BUTTON)) {
            return "confirm";
        }
        return "unknown";
    }

    // Waits until the page after CONTINUE is identified: 'payment' or 'sent'
    // return at once; 'confirm' is returned only after the Confirm Appointment
    // page stayed unchanged (no dialog, no spinner) for APPT_CONFIRM_STUCK_MILLIS.
    public String waitForAfterContinueState(long timeoutMs) {
        long start = System.currentTimeMillis();
        long confirmSince = -1L;
        String last = "unknown";
        while (System.currentTimeMillis() - start < timeoutMs) {
            String state = appointmentAfterContinueState();
            last = state;
            if ("payment".equals(state) || "sent".equals(state)) {
                return state;
            }
            if ("confirm".equals(state)) {
                if (confirmSince < 0) {
                    confirmSince = System.currentTimeMillis();
                } else if (System.currentTimeMillis() - confirmSince >= APPT_CONFIRM_STUCK_MILLIS) {
                    return "confirm";
                }
            } else {
                confirmSince = -1L;
            }
            pauseAppt(APPT_CONTINUE_POLL_MILLIS);
        }
        return last;
    }

    // 8.8.1 Job C (v2 failing screenshots for S5 line 123 and S7 line 156,
    // 2026-12-20): after the CONTINUE tap on Confirm Appointment the app can
    // either open the Payment Options page (normal) or submit the appointment
    // request straight away and show the Information dialog 'Your appointment
    // request for <time> ... was sent.' over the Confirm Appointment page (no
    // Payment Options page is ever shown; the Continue tap was NOT lost - the
    // appointment was already sent). The guard below verifies which page is
    // showing after CONTINUE and re-taps ONCE only when the app is provably
    // still on the Confirm Appointment page (header + CONTINUE visible, no
    // dialog, no spinner/loading text) for a settle period - so a live
    // transition or an already-sent request can never cause a second CONTINUE
    // tap (double booking). States: payment / sent / confirm / busy / unknown.
    public void tabContinueButton() {
        waitForSecond(3);
        WebElement continueButton = waitForElement(CONTINUE_BUTTON);
        click(continueButton);
        long startedAt = System.currentTimeMillis();
        String state = waitForAfterContinueState(APPT_CONTINUE_STATE_TIMEOUT_MILLIS);
        System.out.println("[appt-continue] state after CONTINUE tap 1 ("
                + ((System.currentTimeMillis() - startedAt) / 1000) + " s): " + state);
        if ("confirm".equals(state)) {
            // The CONTINUE tap was lost: provably still on Confirm Appointment
            // (header + CONTINUE shown, no dialog, no spinner) -> re-tap ONCE.
            System.out.println("[appt-continue] still on Confirm Appointment with CONTINUE shown, no dialog/spinner - re-tapping CONTINUE once");
            startedAt = System.currentTimeMillis();
            continueButton = waitForElement(CONTINUE_BUTTON);
            click(continueButton);
            state = waitForAfterContinueState(APPT_CONTINUE_STATE_TIMEOUT_MILLIS);
            System.out.println("[appt-continue] state after CONTINUE tap 2 ("
                    + ((System.currentTimeMillis() - startedAt) / 1000) + " s): " + state);
        }
        if ("sent".equals(state)) {
            System.out.println("[appt-continue] the app sent the appointment request right after CONTINUE and shows the Information '... was sent.' dialog (Payment Options page skipped by the app)");
        }
        if (!"payment".equals(state) && !"sent".equals(state)) {
            throw new IllegalStateException("Appointment CONTINUE did not open Payment Options or send the request (state=" + state + ")");
        }
    }

    public void tapPayHealthCentre() {
        waitForSecond(5);
        // 8.8.1 Job C: when the app submitted the appointment right after
        // CONTINUE (Information dialog 'Your appointment request for ... was
        // sent.' displayed over the Confirm Appointment page), there is no
        // Payment Options page to wait for; the next step asserts that
        // Information popup (verifyAppointmentInformation) and tapOK() closes
        // it. The booked-row assertion still verifies the appointment was really
        // created with Pay at Health Centre. Poll briefly for either the Payment
        // Options page or the already-sent dialog (the dialog can appear a few
        // seconds after CONTINUE).
        long waitStart = System.currentTimeMillis();
        while (System.currentTimeMillis() - waitStart < 15000L) {
            if (isAppointmentRequestSentDialogShown()) {
                System.out.println("[appt-continue] Payment Options not shown: the Information dialog already reports the appointment request as sent - nothing to pay at health centre");
                return;
            }
            if (isPaymentPageReadyForPayAtHealthCentre()) {
                break;
            }
            pauseAppt(400L);
        }
        if (isAppointmentRequestSentDialogShown()) {
            System.out.println("[appt-continue] Payment Options not shown: the Information dialog already reports the appointment request as sent - nothing to pay at health centre");
            return;
        }
        waitForElement(PAYMENT_PAGE_TITLE);
        WebElement payAtHealthCentre = waitForElement(PAY_AT_HEALTH_CENTRE_BUTTON);
        if (isAppointmentRequestSentDialogShown()) {
            System.out.println("[appt-continue] Payment Options not shown: the Information dialog already reports the appointment request as sent - nothing to pay at health centre");
            return;
        }
        click(payAtHealthCentre);
    }

    public boolean isRepeatPrescriptionLandingPageShown() {
        return firstDisplayedNow(RP_LANDING_NEW_PRESCRIPTION) != null;
    }

    /**
     * Positive identification of the 8.8.1 'Repeat Prescription Status' page:
     * its header back control/title (case-insensitive Button text/content-desc
     * 'Repeat Prescription Status', capitalised title text) or the
     * 'No records found.' body while the RRP landing 'Repeat New Prescription'
     * option is not shown (handles both the empty and list variants).
     */
    public boolean isRepeatPrescriptionStatusPageShown() {
        if (firstDisplayedNow(RP_STATUS_HEADER) != null) {
            return true;
        }
        return firstDisplayedNow(RP_STATUS_NO_RECORDS) != null
                && firstDisplayedNow(RP_LANDING_NEW_PRESCRIPTION) == null;
    }

    /**
     * Recovers from the Repeat Prescription Status page to the RRP landing page
     * ("Repeat New Prescription" shown), bounded: tap its header/back control
     * and wait; if still on the status page use the app back navigation once;
     * if the back lands on Home, tap the home 'Repeat Prescriptions' tile once
     * to reach the RRP landing page. Returns "landing", "status" or "unknown"
     * (the caller re-classifies with its own strict page guard either way).
     */
    public String recoverFromRepeatPrescriptionStatusPageToLanding() {
        if (!isRepeatPrescriptionStatusPageShown()) {
            if (isRepeatPrescriptionLandingPageShown()) {
                return "landing";
            }
            return "unknown";
        }
        for (int attempt = 1; attempt <= 2; attempt++) {
            System.out.println("[app-popup] Repeat Prescription Status page shown (attempt " + attempt
                    + ") - returning to the RRP landing page; visible texts: " + visibleTextSummaryCapped(1200));
            WebElement header = firstDisplayedNow(RP_STATUS_HEADER);
            if (header != null) {
                try {
                    header.click();
                    System.out.println("[app-popup] tapped the Repeat Prescription Status page header/back control");
                } catch (RuntimeException headerTapFailed) {
                    System.out.println("[app-popup] Repeat Prescription Status page header tap threw "
                            + headerTapFailed.getClass().getSimpleName());
                }
            } else {
                System.out.println("[app-popup] Repeat Prescription Status page header/back control not visible for the tap");
            }
            long start = System.currentTimeMillis();
            while (System.currentTimeMillis() - start < 12000L) {
                if (isRepeatPrescriptionLandingPageShown()) {
                    System.out.println("[app-popup] RRP landing page shown again after leaving the Repeat Prescription Status page (attempt " + attempt + ")");
                    return "landing";
                }
                pauseAppt(300L);
            }
            if (isRepeatPrescriptionLandingPageShown()) {
                System.out.println("[app-popup] RRP landing page shown again after leaving the Repeat Prescription Status page (attempt " + attempt + ")");
                return "landing";
            }
            if (attempt == 1) {
                System.out.println("[app-popup] Repeat Prescription Status page still shown after the header tap - trying the app back navigation once");
                try {
                    driver.navigate().back();
                } catch (RuntimeException backFailed) {
                    System.out.println("[app-popup] app back navigation threw " + backFailed.getClass().getSimpleName());
                }
                long backStart = System.currentTimeMillis();
                while (System.currentTimeMillis() - backStart < 10000L) {
                    if (isRepeatPrescriptionLandingPageShown()) {
                        System.out.println("[app-popup] RRP landing page shown again after the app back navigation (attempt " + attempt + ")");
                        return "landing";
                    }
                    pauseAppt(300L);
                }
            }
            // The back may land on Home instead of the RRP landing page: only
            // when Home is positively identified, tap its 'Repeat Prescriptions'
            // tile once (the same control the scenario's first RRP step taps).
            if (!isRepeatPrescriptionStatusPageShown() && !isRepeatPrescriptionLandingPageShown()
                    && firstDisplayedNow(HOME_TAB_SELECTED) != null) {
                WebElement tile = firstDisplayedNow(HOME_REPEAT_PRESCRIPTIONS_TILE);
                if (tile != null) {
                    System.out.println("[app-popup] back from the Repeat Prescription Status page landed on Home - tapping the 'Repeat Prescriptions' home tile");
                    try {
                        tile.click();
                    } catch (RuntimeException tileTapFailed) {
                        System.out.println("[app-popup] Repeat Prescriptions home tile tap threw "
                                + tileTapFailed.getClass().getSimpleName());
                    }
                    long tileStart = System.currentTimeMillis();
                    while (System.currentTimeMillis() - tileStart < 15000L) {
                        if (isRepeatPrescriptionLandingPageShown()) {
                            System.out.println("[app-popup] RRP landing page shown again after the Repeat Prescriptions home tile tap");
                            return "landing";
                        }
                        pauseAppt(300L);
                    }
                    break;
                }
            }
        }
        if (isRepeatPrescriptionLandingPageShown()) {
            return "landing";
        }
        String visible = visibleTextSummaryCapped(1500);
        System.out.println("[app-popup] could not return from the Repeat Prescription Status page to the RRP landing page; visible texts: " + visible);
        return isRepeatPrescriptionStatusPageShown() ? "status" : "unknown";
    }

    public boolean isMessageInboxListPageShown() {
        return firstDisplayedNow(MESSAGE_INBOX_HEADER) != null
                && firstDisplayedNow(MESSAGE_INBOX_TAB_INBOX_SELECTED) != null
                && firstDisplayedNow(MESSAGE_INBOX_TAB_SENT) != null
                && firstDisplayedNow(MESSAGE_INBOX_TAB_ARCHIVE) != null
                && firstDisplayedNow(MESSAGE_COMPOSE_ICON) != null;
    }

    public boolean isMessageComposeLocationPageShown() {
        return firstDisplayedNow(MESSAGE_SELECT_LOCATION_PAGE) != null;
    }

    /**
     * Called after MessageScreen.tapCompose tapped the compose icon. Normal
     * path: the compose 'Select Location' page appears and is returned at once
     * (no re-tap). Alternative path (v3 evidence): the app stays on the Inbox
     * list page - positively identified by header + tabs (Inbox selected) +
     * compose icon; after it stayed on that page continuously for
     * MESSAGE_INBOX_STUCK_MS the compose icon is tapped again, bounded to 3
     * compose taps in total. The loop keeps polling through page transitions
     * (the 8.8.1 compose page can take ~20 s to render; a re-tap during the
     * transition must not be misread as an unknown page). An unknown page
     * (neither Select Location nor the identified Inbox list) never triggers a
     * compose re-tap and fails strict with its visible texts logged after
     * MESSAGE_UNKNOWN_PAGE_WAIT_MS.
     */
    public void ensureMessageComposeLocationOpensAfterComposeTap() {
        long overallStart = System.currentTimeMillis();
        long deadline = overallStart + MESSAGE_COMPOSE_WAIT_MS;
        int taps = 1;
        long inboxSince = -1L;
        long unknownSince = -1L;
        long nextLogAt = overallStart + 10000L;
        while (System.currentTimeMillis() < deadline) {
            long now = System.currentTimeMillis();
            if (isMessageComposeLocationPageShown()) {
                if (taps > 1) {
                    System.out.println("[message-compose] 'Select Location' page appeared after compose tap " + taps);
                }
                return;
            }
            if (isMessageInboxListPageShown()) {
                unknownSince = -1L;
                if (inboxSince < 0) {
                    inboxSince = now;
                    System.out.println("[message-compose] after compose tap " + taps
                            + " the app is on the Inbox list page (Inbox header/tabs/compose icon); waiting up to "
                            + (MESSAGE_INBOX_STUCK_MS / 1000) + " s before another compose tap");
                } else if (now - inboxSince >= MESSAGE_INBOX_STUCK_MS) {
                    if (taps >= MAX_MESSAGE_COMPOSE_TAPS) {
                        System.out.println("[message-compose] still on the Inbox list page after the final compose tap "
                                + taps + " (" + ((now - inboxSince) / 1000) + " s)");
                        break;
                    }
                    System.out.println("[message-compose] still on the Inbox list page (Inbox header/tabs/compose icon) after compose tap "
                            + taps + " (" + ((now - inboxSince) / 1000)
                            + " s) - tapping the compose icon again (tap " + (taps + 1) + " of "
                            + MAX_MESSAGE_COMPOSE_TAPS + ")");
                    WebElement compose = firstDisplayedNow(MESSAGE_COMPOSE_ICON);
                    if (compose == null) {
                        String visible = visibleTextSummaryCapped(1500);
                        System.out.println("[message-compose] compose icon not displayed for the re-tap; visible texts: " + visible);
                        throw new IllegalStateException("Message compose icon is not displayed on the Inbox list page for a bounded re-tap; visible texts: " + visible);
                    }
                    try {
                        compose.click();
                    } catch (RuntimeException clickFailed) {
                        System.out.println("[message-compose] compose icon re-tap threw "
                                + clickFailed.getClass().getSimpleName());
                    }
                    taps++;
                    inboxSince = -1L;
                    unknownSince = -1L;
                    continue;
                }
            } else {
                inboxSince = -1L;
                if (unknownSince < 0) {
                    unknownSince = now;
                } else if (now - unknownSince >= MESSAGE_UNKNOWN_PAGE_WAIT_MS) {
                    String visible = visibleTextSummaryCapped(1500);
                    System.out.println("[message-compose] compose tap " + taps
                            + " did not open 'Select Location' and the app is not on the positively identified Inbox list page (unknown page for "
                            + ((now - unknownSince) / 1000) + " s); visible texts: " + visible);
                    throw new IllegalStateException("Message compose 'Select Location' page did not appear after tapping the compose icon (tap "
                            + taps + ", page is not the identified Inbox list); visible texts: " + visible);
                }
            }
            if (now >= nextLogAt) {
                System.out.println("[message-compose] waiting for the compose 'Select Location' page after compose tap "
                        + taps + " (" + ((now - overallStart) / 1000) + " s); inboxListShown="
                        + isMessageInboxListPageShown() + "; visible texts: "
                        + visibleTextSummaryCapped(600));
                nextLogAt += 10000L;
            }
            pauseAppt(300L);
        }
        if (isMessageComposeLocationPageShown()) {
            if (taps > 1) {
                System.out.println("[message-compose] 'Select Location' page appeared after compose tap " + taps);
            }
            return;
        }
        String visible = visibleTextSummaryCapped(1500);
        System.out.println("[message-compose] Message compose 'Select Location' page did not appear after "
                + taps + " compose tap(s); still on Inbox list page="
                + isMessageInboxListPageShown() + "; visible texts: " + visible);
        throw new IllegalStateException("Message compose 'Select Location' page did not appear after "
                + taps + " compose tap(s) (Inbox list still shown="
                + isMessageInboxListPageShown() + "); visible texts: " + visible);
    }

    /**
     * Strict wait for the Message compose 'Select Location' page. When the wait
     * times out while the app is still on the positively identified Inbox list
     * page, the same bounded compose recovery runs once more; an unknown page
     * (or a still-missing page) fails with its visible texts logged.
     */
    public WebElement waitForMessageComposeLocationPage(long timeoutMs, String caller) {
        long start = System.currentTimeMillis();
        while (System.currentTimeMillis() - start < timeoutMs) {
            WebElement locationPage = firstDisplayedNow(MESSAGE_SELECT_LOCATION_PAGE);
            if (locationPage != null) {
                return locationPage;
            }
            pauseAppt(300L);
        }
        if (isMessageInboxListPageShown()) {
            System.out.println("[message-compose] " + caller
                    + ": Inbox list page shown instead of the compose 'Select Location' page - retrying the bounded compose recovery");
            ensureMessageComposeLocationOpensAfterComposeTap();
            WebElement locationPage = firstDisplayedNow(MESSAGE_SELECT_LOCATION_PAGE);
            if (locationPage != null) {
                return locationPage;
            }
        }
        String visible = visibleTextSummaryCapped(1500);
        System.out.println("[message-compose] " + caller
                + ": compose 'Select Location' page is not displayed; inboxListShown="
                + isMessageInboxListPageShown() + "; visible texts: " + visible);
        throw new IllegalStateException("Message compose 'Select Location' page is not displayed (" + caller
                + "; inboxListShown=" + isMessageInboxListPageShown() + "); visible texts: " + visible);
    }

    public boolean dismissAnrDialogIfShown() {
        try {
            if (firstDisplayedNow(ANR_DIALOG_TEXT) == null) {
                return false;
            }
            WebElement waitButton = firstDisplayedNow(ANR_WAIT_BUTTON);
            if (waitButton == null) {
                return false;
            }
            System.out.println("[app-popup] app ANR dialog shown ('ManageMyHealth isn't responding') - tapping Wait to keep the app running; visible texts: "
                    + visibleTextSummaryCapped(600));
            try {
                waitButton.click();
            } catch (RuntimeException anrTapFailed) {
                System.out.println("[app-popup] ANR Wait tap threw " + anrTapFailed.getClass().getSimpleName()
                        + "; re-finding the button once");
                WebElement again = firstDisplayedNow(ANR_WAIT_BUTTON);
                if (again != null) {
                    try {
                        again.click();
                    } catch (RuntimeException secondTapFailed) {
                        System.out.println("[app-popup] ANR Wait re-tap threw "
                                + secondTapFailed.getClass().getSimpleName());
                    }
                }
            }
            waitForSecond(1);
            return true;
        } catch (RuntimeException ignored) {
            return false;
        }
    }

    public boolean isLoginScreenShown() {
        return firstDisplayedNow(LOGIN_LOGO) != null || firstDisplayedNow(LOGIN_SIGN_IN_BUTTON) != null;
    }

    public void signOutThroughAppToLoginScreen() {
        long startedAt = System.currentTimeMillis();
        if (isLoginScreenShown()) {
            System.out.println("[app-popup] sign-out: login screen already shown - nothing to sign out");
            waitForElement(LOGIN_LOGO);
            return;
        }
        // MMH-881 fix 4c: find the logout control with bounded polling and
        // tolerate the ANR dialog / transient root-node timeouts instead of a
        // single 30 s waitForElement that fails on a busy device.
        WebElement logout = null;
        long lookupDeadline = System.currentTimeMillis() + 30000L;
        while (System.currentTimeMillis() < lookupDeadline) {
            if (dismissAnrDialogIfShown()) {
                continue;
            }
            if (isLoginScreenShown()) {
                System.out.println("[app-popup] sign-out: login screen shown - nothing to sign out");
                waitForElement(LOGIN_LOGO);
                return;
            }
            logout = firstDisplayedNow(LOGOUT_CONTROL);
            if (logout != null) {
                break;
            }
            pauseAppt(400L);
        }
        if (logout == null) {
            String visible = visibleTextSummaryCapped(1500);
            System.out.println("[app-popup] sign-out: logout control not displayed on the current page; visible texts: " + visible);
            throw new IllegalStateException("Sign-out failed: the logout control is not displayed on the current page; visible texts: " + visible);
        }
        try {
            logout.click();
        } catch (RuntimeException logoutTapFailed) {
            System.out.println("[app-popup] logout control tap threw " + logoutTapFailed.getClass().getSimpleName()
                    + "; trying the shared click helper");
            click(logout);
        }
        long tappedAt = System.currentTimeMillis();
        boolean confirmLogged = false;
        long confirmDeadline = tappedAt + SIGNOUT_CONFIRM_WAIT_MS;
        boolean confirmClicked = false;
        while (System.currentTimeMillis() < confirmDeadline) {
            if (dismissAnrDialogIfShown()) {
                continue;
            }
            if (isLoginScreenShown()) {
                System.out.println("[app-popup] sign-out reached the login screen directly after the logout tap (no confirmation dialog shown); visible texts: "
                        + visibleTextSummaryCapped(800));
                waitForElement(LOGIN_LOGO);
                return;
            }
            WebElement confirm = firstDisplayedNow(LOGOUT_CONFIRM_YES);
            if (confirm == null && firstDisplayedNow(LOGOUT_DIALOG_TEXT) != null) {
                confirm = firstDisplayedNow(LOGOUT_DIALOG_OK);
            }
            if (confirm != null) {
                if (!confirmLogged) {
                    System.out.println("[app-popup] sign-out confirmation dialog shown after the logout tap; tapping its confirmation control; visible texts: "
                            + visibleTextSummaryCapped(900));
                    confirmLogged = true;
                }
                try {
                    confirm.click();
                    confirmClicked = true;
                    System.out.println("[app-popup] tapped the sign-out confirmation control after "
                            + ((System.currentTimeMillis() - tappedAt) / 1000) + " s");
                } catch (RuntimeException confirmTapFailed) {
                    System.out.println("[app-popup] sign-out confirmation tap threw "
                            + confirmTapFailed.getClass().getSimpleName() + "; re-checking");
                }
                break;
            }
            pauseAppt(300L);
        }
        if (isLoginScreenShown()) {
            System.out.println("[app-popup] sign-out reached the login screen directly after the logout tap; visible texts: "
                    + visibleTextSummaryCapped(800));
            waitForElement(LOGIN_LOGO);
            return;
        }
        long loginDeadline = System.currentTimeMillis() + SIGNOUT_LOGIN_WAIT_MS;
        while (System.currentTimeMillis() < loginDeadline) {
            if (dismissAnrDialogIfShown()) {
                continue;
            }
            if (isLoginScreenShown()) {
                System.out.println("[app-popup] sign-out completed; login screen shown after "
                        + ((System.currentTimeMillis() - startedAt) / 1000) + " s (confirmClicked="
                        + confirmClicked + ")");
                waitForElement(LOGIN_LOGO);
                return;
            }
            WebElement lateConfirm = firstDisplayedNow(LOGOUT_CONFIRM_YES);
            if (lateConfirm != null && !confirmClicked) {
                try {
                    lateConfirm.click();
                    confirmClicked = true;
                    System.out.println("[app-popup] tapped the sign-out confirmation control (late) after "
                            + ((System.currentTimeMillis() - tappedAt) / 1000) + " s");
                } catch (RuntimeException lateConfirmFailed) {
                    System.out.println("[app-popup] late sign-out confirmation tap threw "
                            + lateConfirmFailed.getClass().getSimpleName());
                }
            }
            pauseAppt(300L);
        }
        String visible = visibleTextSummaryCapped(1500);
        System.out.println("[app-popup] sign-out did not reach the login screen after tapping the logout control (confirmClicked="
                + confirmClicked + ", loginShown=" + isLoginScreenShown() + "); visible texts: " + visible);
        throw new IllegalStateException("Sign-out did not reach the login screen after tapping the logout control (confirmClicked="
                + confirmClicked + ", loginShown=" + isLoginScreenShown() + "); visible texts: " + visible);
    }
}
