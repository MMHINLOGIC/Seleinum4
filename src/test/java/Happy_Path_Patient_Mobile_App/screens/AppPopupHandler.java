package Happy_Path_Patient_Mobile_App.screens;

import cap.common.BaseScreen;
import cap.utilities.TestDataUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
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
 *       HealthIndicatorsValueScreen instead of its own stale-prone tap);</li>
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

    public AppPopupHandler(WebDriver driver) {
        super(driver);
    }

    // ------------------------------------------------------------------
    // Shared UI wait primitives (the single implementation; LoginScreen
    // delegates its findDisplayedWithin / isShown to these).
    // ------------------------------------------------------------------
    public WebElement findDisplayedWithin(By locator, int seconds) {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(seconds))
                    .until(ignored -> driver.findElements(locator).stream()
                            .filter(this::isShown)
                            .findFirst().orElse(null));
        } catch (TimeoutException notFound) {
            return null;
        }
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
                ? null : By.xpath("//*[@text=" + xpathLiteral(value.trim()) + "]");
    }

    private By byButtonTextFromKey(String dataKey) {
        String value = TestDataUtil.getValue(dataKey);
        return value == null || value.trim().isEmpty()
                ? null : By.xpath("//android.widget.Button[@text=" + xpathLiteral(value.trim()) + "]");
    }

    private static final By ANDROID_ANY_TEXT = By.xpath("//*[@text!='']");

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
    private static final int MODAL_DISMISS_SETTLE_SECONDS = 10;
    public static final int MAX_MODAL_DISMISSALS_PER_RECOVERY = 4;

    public boolean isInformationDialogShown() {
        return firstDisplayedNow(ANDROID_ALERT_INFORMATION_HEADER) != null;
    }

    public boolean isPaymentOptionsSheetShown() {
        return firstDisplayedNow(ANDROID_PAYMENT_SHEET_CLOSE_BUTTON) != null
                && firstDisplayedNow(ANDROID_PAYMENT_SHEET_TITLE) != null;
    }

    private static final int MODAL_NOT_FOUND = 0;
    private static final int MODAL_DISMISSED = 1;
    private static final int MODAL_DISMISS_FAILED = 2;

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

    // ------------------------------------------------------------------
    // Optional post-authentication 'Confirm!' popup (previously
    // HomeScreen.dismissConfirmPopUpIfShown).
    // ------------------------------------------------------------------
    private static final By CONFIRM_POPUP_TEXT = By.xpath("//android.widget.TextView[@text='Confirm!']");
    private static final By CONFIRM_POPUP_CLICKABLE =
            By.xpath("//*[@text='Confirm!']/ancestor-or-self::*[@clickable='true'][1]");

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

    // ------------------------------------------------------------------
    // Job C: Confirm Appointment CONTINUE -> Payment Options / sent dialog
    // (previously private in AppointmentsScreen; unchanged in behaviour).
    // ------------------------------------------------------------------
    private static final long APPT_CONTINUE_POLL_MILLIS = 300L;
    private static final long APPT_CONFIRM_STUCK_MILLIS = 4000L;
    private static final long APPT_CONTINUE_STATE_TIMEOUT_MILLIS = 20000L;
    private static final By PAYMENT_PAGE_TITLE = By.xpath("//android.widget.TextView[@text='Payment Options']");
    private static final By PAY_AT_HEALTH_CENTRE_BUTTON =
            By.xpath("//android.widget.Button[@text='PAY AT HEALTH CENTRE']");
    private static final By ANY_DIALOG_OR_SPINNER = By.xpath(
            "//android.widget.TextView[@text='Information'] | //android.widget.Button[@text='OK']"
                    + " | //android.widget.ProgressBar | //*[contains(@text,'Please wait') or contains(@text,'Loading')]");
    private static final By CONFIRM_APPOINTMENT_HEADER = By.xpath(
            "//android.widget.Button[@content-desc=\"Confirm Appointment\"] | //android.widget.Button[@text=\"Confirm Appointment\"]");
    private static final By CONTINUE_BUTTON = By.xpath("//android.widget.Button[@text='CONTINUE']");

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
}
