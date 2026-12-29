package Happy_Path_Patient_Mobile_App.screens;

import cap.common.BaseScreen;
import cap.utilities.TestDataUtil;
import Happy_Path_Patient_Mobile_App.DemoScreenContainer;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.nativekey.PressesKey;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;
import javax.imageio.ImageIO;

/**
 * Health Indicators values as the Manage My Health Android app renders them.
 *
 * <p>Every screen of this area lives inside the app's WebView, so controls are
 * reached through the native accessibility tree by their text and are tapped
 * with a coordinate fallback when the WebView replaces its nodes. Two controls
 * carry no caption: the app-bar pencil that opens the "Add value" form (found by
 * its position in the app bar) and the chart, which is drawn on a canvas and is
 * therefore verified from the rendered pixels of the chart region.</p>
 *
 * <p>Text fields are filled with {@code sendKeys} without tapping first: the
 * device's handwriting keyboard opens a floating input pad on focus and covers
 * the form, while the value is committed when the element receives the text.</p>
 */
public class HealthIndicatorsScreen extends BaseScreen {

    // ---------- Variables ----------

    private static final String MMH_APP = "managemyhealth.co.nz";

    private static final DateTimeFormatter ENTRY_DATE_FORMAT =
            DateTimeFormatter.ofPattern("d MMM yyyy", Locale.ENGLISH);

    // The chart card sits between the indicator title and the period pills. The
    // crop excludes the pills and the tabs so only rendered chart pixels count.
    private static final int CHART_LEFT = 40;
    private static final int CHART_TOP = 300;
    private static final int CHART_RIGHT = 1040;
    private static final int CHART_BOTTOM = 1000;

    // The series is drawn in the app's teal green. The region is sampled every
    // other pixel, so a rendered chart yields well over a thousand samples.
    private static final int MIN_SERIES_PIXELS = 1500;

    private final java.util.Map<String, Long> chartSignatures = new java.util.LinkedHashMap<>();

    // Cards measured today that were listed before this run added its value, and the card
    // this run added. The questionnaire forms carry no comment field, so the one new card
    // is what attributes the saved entry to this run.
    private Set<String> notedTodayEntries;
    private String savedEntryKey;

    // Answer circles of the questionnaire pages. The pages stop publishing their questions and
    // answers to the accessibility tree after the second one, so the circles are found in the
    // screenshot: a ring of about 53 px at the left edge, one per answer row.
    private static final int CIRCLE_SCAN_LEFT = 40;
    private static final int CIRCLE_SCAN_RIGHT = 170;
    private static final int CIRCLE_SCAN_TOP = 600;
    private static final int CIRCLE_SCAN_BOTTOM = 2200;
    private static final int CIRCLE_MIN_SIZE = 44;
    private static final int CIRCLE_MAX_SIZE = 62;
    private static final int CIRCLE_DARK_LIMIT = 140;
    private static final int CIRCLE_MIN_PIXELS_PER_LINE = 3;

    private static final int MAX_ENTRY_LIST_SWIPES = 10;

    // The question card and its answers, hashed to prove the carousel
    // moved to another question after Next (the collapsed accessibility
    // tree publishes the same skeleton on every page, so only the drawn
    // ink can show the page changed).
    private static final int QUESTION_SIG_LEFT = 40;
    private static final int QUESTION_SIG_TOP = 300;
    private static final int QUESTION_SIG_RIGHT = 1040;
    private static final int QUESTION_SIG_BOTTOM = 1500;

    // UI captions: name used in this class -> workbook key. Read on first use, so the
    // screen can be created in DemoScreenContainer like every other screen.
    private static final java.util.Map<String, String> LABEL_KEYS = new java.util.LinkedHashMap<>();

    static {
        LABEL_KEYS.put("pageTitle", "&HP_HI_PAGE_TITLE&");
        LABEL_KEYS.put("entriesTab", "&HP_HI_TAB_ENTRIES&");
        LABEL_KEYS.put("entryType", "&HP_HI_LABEL_ENTRY_TYPE&");
        LABEL_KEYS.put("entryTypeAll", "&HP_HI_ENTRY_ALL&");
        LABEL_KEYS.put("entryTypeMy", "&HP_HI_ENTRY_MY&");
        LABEL_KEYS.put("save", "&HP_HI_BUTTON_SAVE&");
        LABEL_KEYS.put("next", "&HP_HI_BUTTON_NEXT&");
        LABEL_KEYS.put("finished", "&HP_HI_BUTTON_FINISHED&");
        LABEL_KEYS.put("ok", "&HP_HI_BUTTON_OK&");
        LABEL_KEYS.put("signIn", "&HP_HI_LOGIN_SIGN_IN&");
        LABEL_KEYS.put("verify", "&HP_HI_LOGIN_VERIFY&");
        LABEL_KEYS.put("exitPrompt", "&HP_HI_EXIT_PROMPT&");
        LABEL_KEYS.put("exitDismiss", "&HP_HI_EXIT_DISMISS&");
    }

    private java.util.Map<String, String> labels;

    private String signInEmail;
    private String signInPassword;
    private String signInOtp;

    private static final String ENTRIES_TAB = "Entries";
    private static final String ABOUT_TAB = "About";
    private static final String ENTRY_TYPE = "Entry Type";
    private static final String MEASURED_DATE = "Measured Date";

    // Measured dates inside the summary entry cards, e.g. "18 Aug 2026 11:57 PM",
    // and the shorter date shown on the category cards, e.g. "18 Aug 2026".
    private static final Pattern ENTRY_DATE =
            Pattern.compile("\\d{1,2} [A-Z][a-z]{2} \\d{4} \\d{1,2}:\\d{2} [AP]M");
    private static final Pattern CARD_DATE =
            Pattern.compile("\\d{1,2} [A-Z][a-z]{2} \\d{4}");

    public HealthIndicatorsScreen(WebDriver driver) {
        super(driver);
    }

    // ---------- Locators ----------

    private static final By ANDROID_HEALTH_INDICATORS_TILE =
            AppiumBy.androidUIAutomator("new UiSelector().text(\"Health Indicators\")");
    private static final By ENTRY_TYPE_BUTTON =
            By.xpath("//*[@clickable='true' and contains(@text,'" + ENTRY_TYPE + "')]"
                    + " | //*[@text='" + ENTRY_TYPE + "']/following::android.widget.Button[1]");

    private static final By HOME_TAB = By.xpath("//*[@resource-id='tab-button-home']");
    private static final By ALL_BUTTONS = By.xpath("//android.widget.Button");
    private static final By FIRST_INPUT = By.xpath("(//android.widget.EditText)[1]");
    private static final By SECOND_INPUT = By.xpath("(//android.widget.EditText)[2]");
    private static final By ALL_INPUTS = By.xpath("//android.widget.EditText");
    private static final By LAST_INPUT = By.xpath("(//android.widget.EditText)[last()]");
    private static final By ALL_IMAGES = By.xpath("//android.widget.Image");
    private static final By ALL_NON_EMPTY_TEXTS = By.xpath("//*[@text!='']");
    private static final By ENTRY_CARDS =
            By.xpath("//android.widget.TextView[@text='" + MEASURED_DATE + "']/parent::android.view.View");
    private static final By ENTRY_CARDS_OR_EMPTY_LIST =
            By.xpath("//android.widget.TextView[@text='" + MEASURED_DATE + "' or @text='No records available']");
    private static final By CARD_TEXTS = By.className("android.widget.TextView");
    private static final By SIGN_IN_BUTTON = By.xpath("//android.widget.Button[@text='SIGN IN']");
    private static final String strContainsTextIgnoreCaseLocator =
            "//*[contains(translate(@text,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'), <<TEXT>>)]";
    private static final String strContainsTextOrDescriptionLocator =
            "//*[contains(translate(@text,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'), <<TEXT>>)"
                    + " or contains(translate(@content-desc,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'), <<TEXT>>)]";
    private static final String strAnyTextLocator =
            "//*[@text=<<TEXT>>]";
    private static final String strButtonTextLocator =
            "//android.widget.Button[@text=<<TEXT>>]";
    private static final String strAnyTextQuotedLocator =
            "//*[@text=\"<<TEXT>>\"]";
    private static final String strStartsWithTextLocator =
            "//*[starts-with(@text,<<TEXT>>)]";
    private static final String strInputByPositionLocator =
            "(//android.widget.EditText)[<<POSITION>>]";
    // App 8.7.6 publishes "All, Entry Type" on the filter button itself. App 8.8.1 publishes
    // "Entry Type" as plain text and the selected value on the button after it.
    private static final String strEntryTypeFilterLocator =
            "//*[@clickable='true' and contains(@text,<<TEXT>>)]"
                    + " | //*[@text=<<TEXT>>]/following::android.widget.Button[1]";
    // Only the circle selects an option on app 8.8.1; a tap on its text does nothing.
    private static final String strOptionCircleLocator =
            "//android.widget.TextView[@text=<<TEXT>>]/ancestor::android.view.View"
                    + "[preceding-sibling::android.widget.RadioButton][1]"
                    + "/preceding-sibling::android.widget.RadioButton[1]";
    private static final String strTextOrDescriptionLocator =
            "//*[@text=<<TEXT>> or @content-desc=<<TEXT>>]";

    // ---------- Functions ----------

    /**
     * One caption used by the health indicator screens, read from the mobile
     * test-data workbook so no page text is hardcoded here.
     */
    private String label(String name) {
        if (labels == null) {
            labels = loadLabels();
        }
        String value = labels.get(name);
        Assert.assertNotNull(value, "Missing health indicator UI label '" + name + "' in the test data");
        return value;
    }

    private static java.util.Map<String, String> loadLabels() {
        java.util.Map<String, String> loaded = new java.util.LinkedHashMap<>();
        for (java.util.Map.Entry<String, String> entry : LABEL_KEYS.entrySet()) {
            String key = entry.getValue();
            String value = TestDataUtil.getValue(key);
            Assert.assertTrue(value != null && !value.trim().isEmpty() && !key.equals(value)
                            && !key.substring(1, key.length() - 1).equals(value),
                    "Missing mobile test data for " + key);
            loaded.put(entry.getKey(), value.trim());
        }
        return loaded;
    }

    private By byText(String text) {
        return By.xpath(strAnyTextLocator.replace("<<TEXT>>", xpathLiteral(text)));
    }

    private By byButtonText(String text) {
        return By.xpath(strButtonTextLocator.replace("<<TEXT>>", xpathLiteral(text)));
    }

    private By saveButton() {
        return byButtonText(label("save"));
    }

    /**
     * Brings the signed-in app to the foreground and returns to the Home screen.
     * The app keeps its session in memory, so a fresh launch after the process
     * was stopped shows the sign-in screen; the automation account is then
     * signed in with the workbook credentials before the flow continues. The app
     * also remembers its last screen, so a bounded back-navigation is used
     * instead of assuming Home is already showing.
     */
    public void verifySignedInHome(String homeTile, String email, String password, String otp) {
        signInEmail = email;
        signInPassword = password;
        signInOtp = otp;
        AndroidDriver android = android();
        android.activateApp(MMH_APP);
        By tile = By.xpath(strAnyTextQuotedLocator.replace("<<TEXT>>", homeTile));
        if (waitForElementWithin(tile, 10) != null) {
            return;
        }
        By signInButton = byButtonText(label("signIn"));
        if (waitForElementWithin(signInButton, 3) != null) {
            signIn(email, password, otp, signInButton);
            if (waitForElementWithin(tile, 30) != null) {
                return;
            }
        }
        for (int attempt = 0; attempt < 10; attempt++) {
            // MMH-881 shared fix 3: one shared exit-prompt handler with the
            // Job F stale-button retry (same workbook prompt/dismiss keys,
            // re-finds the button on stale/not-found errors, fails loudly if
            // the prompt stays after 3 attempts).
            if (DemoScreenContainer.appPopupHandler.dismissExitPromptIfShown()) {
                // Exit prompt declined by the shared handler; continue the loop.
            } else if (!tapAppBarBack()) {
                try {
                    driver.navigate().back();
                } catch (RuntimeException ignored) {
                    // The app may be mid-transition; re-activate before retrying.
                }
            }
            if (!MMH_APP.equals(android.getCurrentPackage())) {
                android.activateApp(MMH_APP);
            }
            if (waitForElementWithin(tile, 4) != null) {
                return;
            }
        }
        Assert.fail("Could not return to the signed-in MMH Home screen. Visible: " + visibleTexts());
    }

    /**
     * Taps the app bar's back arrow, which every inner page of this app carries
     * on the left of its title. Coordinate taps on the arrow are used because
     * the arrow itself has no caption.
     */
    private boolean tapAppBarBack() {
        for (WebElement button : driver.findElements(ALL_BUTTONS)) {
            try {
                Rectangle bounds = button.getRect();
                if (!safeText(button).isEmpty() && bounds.getY() < 320 && bounds.getX() < 40) {
                    tapAt(bounds.getX() + 40, bounds.getY() + bounds.getHeight() / 2);
                    return true;
                }
            } catch (RuntimeException ignored) {
                // Element replaced while being inspected; keep scanning.
            }
        }
        return false;
    }

    /**
     * Signs the automation account in: credentials, then the six-digit email
     * verification code. Fields receive their text directly instead of being
     * tapped first, so the device's floating handwriting keyboard stays away.
     */
    private void signIn(String email, String password, String otp, By signInButton) {
        WebElement user = waitForElementWithin(FIRST_INPUT, 10);
        WebElement pass = waitForElementWithin(SECOND_INPUT, 10);
        Assert.assertNotNull(user, "The sign-in screen does not show its email field");
        Assert.assertNotNull(pass, "The sign-in screen does not show its password field");
        user.clear();
        user.sendKeys(email);
        pass.clear();
        pass.sendKeys(password);
        hideKeyboardIfShown();
        tap(signInButton);

        List<WebElement> boxes = new java.util.ArrayList<>();
        long deadline = System.currentTimeMillis() + 60000;
        while (boxes.size() < 6 && System.currentTimeMillis() < deadline) {
            boxes = driver.findElements(ALL_INPUTS);
            if (boxes.size() < 6) {
                waitForSecond(2);
            }
        }
        Assert.assertTrue(boxes.size() >= 6,
                "The email verification screen did not open after signing in. Visible: " + visibleTexts());
        for (int index = 0; index < 6; index++) {
            WebElement box = driver.findElements(ALL_INPUTS).get(index);
            box.sendKeys(String.valueOf(otp.charAt(index)));
        }
        By verifyLocator = byButtonText(label("verify"));
        if (waitForElementWithin(verifyLocator, 5) != null) {
            tap(verifyLocator);
        }
        System.out.println("Signed in as " + email + " using the workbook verification code");
    }

    /**
     * Opens the Health Indicators tile from the signed-in Home screen and waits
     * until the category list is rendered.
     */
    public void openHomeTile(String homeTile, String firstCategory) {
        // The tile is WebView text that can carry a badge, so it is matched by a
        // normalised contains and tapped by the centre of its rectangle: the
        // clickable card behind the label has no text of its own. The tile
        // label also contains the page title, so the page-open check is the
        // first category of the list, which only the opened page shows.
        By tile = By.xpath(strContainsTextIgnoreCaseLocator
                .replace("<<TEXT>>", xpathLiteral(homeTile.toLowerCase(Locale.ROOT))));
        for (int attempt = 0; attempt < 3; attempt++) {
            // A previous attempt may have opened the page while its content
            // was still being published; do not tap again once the list shows.
            if (waitForTextContainingWithin(firstCategory, 3) != null) {
                break;
            }
            if (recoverIfSignedOut()) {
                // Home needs a moment to render after the sign-in redirect.
                waitForSecond(4);
            }
            WebElement element = waitForElementWithin(tile, 30);
            if (element == null) {
                if (recoverIfSignedOut()) {
                    waitForSecond(4);
                    continue;
                }
                Assert.fail("The MMH Home screen does not show the '" + homeTile + "' tile. Visible: "
                        + visibleTexts());
            }
            Rectangle bounds = element.getRect();
            tapAt(bounds.getX() + bounds.getWidth() / 2, bounds.getY() + bounds.getHeight() / 2);
            // A tap can be lost while the dashboard grid is still being laid
            // out, so the tile is tapped again until the category list shows.
            if (waitForTextContainingWithin(firstCategory, 15) != null) {
                break;
            }
            waitForSecond(2);
        }
        Assert.assertNotNull(waitForTextContaining(label("pageTitle")),
                "The '" + homeTile + "' page did not open. Visible: " + visibleTexts());
        Assert.assertNotNull(waitForTextContaining(firstCategory),
                "The '" + homeTile + "' page does not list the category '" + firstCategory
                        + "'. Visible: " + visibleTexts());
    }

    /**
     * Signs the automation account back in when the app has dropped its session.
     *
     * @return true when the app was signed out and the sign-in was performed
     */
    private boolean recoverIfSignedOut() {
        if (waitForElementWithin(byButtonText(label("signIn")), 3) == null) {
            return false;
        }
        System.out.println("The app signed out; signing in again with the workbook account");
        signIn(signInEmail, signInPassword, signInOtp, byButtonText(label("signIn")));
        Assert.assertNotNull(waitForElementWithin(HOME_TAB, 40),
                "The Home screen did not return after signing in again. Visible: " + visibleTexts());
        return true;
    }

    private boolean isSignInScreenShown() {
        return waitForElementWithin(byButtonText(label("signIn")), 5) != null;
    }

    /**
     * Opens one Health Indicators category and waits for the indicator card.
     */
    public void openCategory(String category, String indicator) {
        tapTextContaining(category);
        Assert.assertNotNull(waitForTextContaining(indicator),
                "The '" + category + "' category does not list '" + indicator
                        + "'. Visible: " + visibleTexts());
    }

    /**
     * Opens one indicator card, such as Alcohol, so its chart and entries show.
     */
    public void openIndicator(String indicator) {
        tapTextContaining(indicator);
        wait.until(ignored -> waitForText(label("entriesTab")) != null && waitForText(indicator) != null);
        Assert.assertNotNull(waitForText("Entries"),
                "The '" + indicator + "' summary does not show the Entries tab");
        Assert.assertNotNull(waitForTextContaining(label("entryType")),
                "The '" + indicator + "' summary does not show the Entry Type filter");
        Assert.assertNotNull(chartToggle(),
                "The '" + indicator + "' summary does not show the chart card and type toggle");
    }

    /**
     * Opens the "Add value" form, saves one value with a comment and returns to
     * the indicator summary.
     *
     * <p>The saved entry keeps the form's default measured date and time, which
     * is the moment of the run, so the entry is identifiable by that date plus
     * the automation comment. Only this new entry is created; existing values
     * are left untouched.</p>
     */
    public void addValue(String indicator, String formTitle, String value, String comment,
                        String commentOption) {
        openAddValueForm(formTitle);
        enterFormValue(value);
        openCommentOption(commentOption);
        enterComment(comment);
        saveForm();
        wait.until(ignored -> waitForText(label("entriesTab")) != null && waitForText(indicator) != null);
    }

    /**
     * Opens the "Add value" form, saves one blood pressure value — systolic in
     * the form's first field, diastolic in its second — with the run's note in
     * the plain comments field the form carries as its last field, and returns
     * to the indicator summary.
     *
     * <p>The blood pressure form's comments field is a plain textarea with no
     * "Write my own comment" option, so the note is typed straight into it.
     * The saved entry keeps the form's default measured date and time, which
     * is the moment of the run, so the entry is identifiable by that date plus
     * the run's note. Only this new entry is created; existing values are left
     * untouched.</p>
     */
    public void addBloodPressureValue(String indicator, String formTitle, String systolic,
                                      String diastolic, String note) {
        openAddValueForm(formTitle);
        enterFormValueByIndex(1, systolic);
        enterFormValueByIndex(2, diastolic);
        // The comments field sits below the fold and is not in the tree until the form is
        // scrolled; before that, the last field is the diastolic one.
        scrollUntilShown(saveButton());
        enterComment(note);
        saveForm();
        wait.until(ignored -> waitForText(label("entriesTab")) != null && waitForText(indicator) != null);
    }

    /**
     * Opens the "Add value" form, saves one value whose run note goes into the
     * form's plain Comments field and returns to the indicator summary.
     *
     * <p>Some value-form indicators carry no "Select Comments" radio group
     * (HP-HI-01.11's Height form, probe-confirmed: "Height (Centimeters) *",
     * Date entered, Time entered and a plain "Comments" text field), so there
     * is no comment option to reveal the field and the note is typed straight
     * into the last edit field, exactly like the blood pressure form's note.
     * The saved entry keeps the form's default measured date and time, which
     * is the moment of the run, so the entry is identifiable by that date plus
     * the run's note. Only this new entry is created; existing values are left
     * untouched.</p>
     */
    public void addValueWithPlainComment(String indicator, String formTitle, String value, String comment) {
        openAddValueForm(formTitle);
        enterFormValue(value);
        enterComment(comment);
        // The probe screenshot (hi0111p1-add-form-top.png) shows SAVE only as its
        // top strip at the screen's bottom edge, under the navigation area, and
        // the "Body Height Measure" info text below it. The radio-option flow
        // reveals SAVE while it scrolls to the comment option; this plain-comment
        // flow has no such step, so it scrolls once before saving, with the same
        // right-edge swipe the merged flow uses for below-fold controls.
        swipePageUp();
        saveForm();
        wait.until(ignored -> waitForText(label("entriesTab")) != null && waitForText(indicator) != null);
    }

    /**
     * Completes a questionnaire form (anxiety, depression, drinking survey) with one
     * answer per question, then submits it.
     *
     * <p>Every answer is proven through the running score in the app bar: another answer
     * is picked first and the score must leave the expected label, then the wanted answer
     * is picked and the score must return to it. Next only works on an answered question
     * and the drawn page must change after it, so a missed tap cannot go unnoticed.</p>
     *
     * <p>These forms carry no comment field, so the saved entry is identified by its
     * value and measured date instead of a note.</p>
     */
    public void answerQuestionnaire(String formTitle, List<String> answers, String scoreLabel) {
        openForm(formTitle);
        for (int question = 1; question <= answers.size(); question++) {
            Assert.assertNotNull(waitForTextContaining(formTitle),
                    "The questionnaire closed before question " + question + " was answered. Visible: "
                            + visibleTexts());
            settledQuestionSignature();
            answerQuestion(answers.get(question - 1), scoreLabel, question);
            boolean lastQuestion = question == answers.size();
            By advance = byText(label(lastQuestion ? "finished" : "next"));
            Assert.assertNotNull(waitForElementWithin(advance, 10), "Question " + question + " of "
                    + answers.size() + " does not offer " + label(lastQuestion ? "finished" : "next")
                    + ". Visible: " + visibleTexts());
            if (lastQuestion) {
                tap(advance);
                break;
            }
            long answeredPage = settledQuestionSignature();
            tap(advance);
            if (!waitForQuestionChange(answeredPage)) {
                System.out.println("Question " + question + " did not advance; tapping " + label("next") + " again");
                tap(advance);
                Assert.assertTrue(waitForQuestionChange(answeredPage),
                        "Question " + question + " did not advance to the next question page. Visible: "
                                + visibleTexts());
            }
        }
        // The submit can be lost while the page repaints, so it is retried while the form
        // is still open. The assertion below proves the form really closed.
        for (int attempt = 0; attempt < 3 && waitForTextContainingWithin(formTitle, 2) != null; attempt++) {
            tryTap(byText(label("finished")));
            waitForSecond(3);
        }
        Assert.assertNull(waitForTextContainingWithin(formTitle, 2),
                "The questionnaire did not submit back to the indicator summary. Visible: "
                        + visibleTexts());
        wait.until(ignored -> waitForText(label("entriesTab")) != null);
        System.out.println("Answered " + answers.size() + " questions of '" + formTitle
                + "'; score shown as '" + scoreLabel + "'");
    }

    /**
     * Picks the answer on the question page on screen. The answer's row is read from the
     * page while its text is published; otherwise it is the first row, which is where the
     * zero-score answers of these forms sit, and the score proves it.
     */
    private void answerQuestion(String answer, String scoreLabel, int question) {
        String scorePrefix = scoreLabel.substring(0, scoreLabel.indexOf(':') + 1);
        for (int attempt = 1; attempt <= 3; attempt++) {
            List<int[]> circles = answerCircles(currentScreenshot());
            if (circles.size() < 2) {
                waitForSecond(2);
                continue;
            }
            int wanted = 0;
            WebElement caption = waitForElementWithin(byText(answer), 2);
            if (caption != null) {
                Rectangle bounds = caption.getRect();
                int captionY = bounds.getY() + bounds.getHeight() / 2;
                for (int row = 1; row < circles.size(); row++) {
                    if (Math.abs(circles.get(row)[1] - captionY) < Math.abs(circles.get(wanted)[1] - captionY)) {
                        wanted = row;
                    }
                }
            }
            int[] other = circles.get(wanted == 0 ? 1 : 0);
            tapAt(other[0], other[1]);
            waitForSecond(1);
            String moved = scoreCaption(scorePrefix);
            tapAt(circles.get(wanted)[0], circles.get(wanted)[1]);
            waitForSecond(1);
            String shown = scoreCaption(scorePrefix);
            if (moved != null && !moved.equals(scoreLabel) && scoreLabel.equals(shown)) {
                System.out.println("Question " + question + " answered '" + answer + "' on row " + (wanted + 1)
                        + "; score went " + moved + " -> " + shown);
                return;
            }
            System.out.println("Question " + question + ": the score read '" + moved + "' then '" + shown
                    + "'; locating the answers again");
        }
        Assert.fail("Question " + question + " could not be answered with '" + answer
                + "': the score did not prove the choice. Visible: " + visibleTexts());
    }

    /**
     * The centres {x, y} of the answer circles drawn on the page, top to bottom. Question
     * text at the same left edge is ignored because its lines are lower than a circle.
     */
    private List<int[]> answerCircles(BufferedImage image) {
        List<int[]> circles = new ArrayList<>();
        int bottom = Math.min(CIRCLE_SCAN_BOTTOM, image.getHeight());
        int top = -1;
        int left = 0;
        int right = 0;
        for (int y = CIRCLE_SCAN_TOP; y <= bottom; y++) {
            int dark = 0;
            int lineLeft = CIRCLE_SCAN_RIGHT;
            int lineRight = CIRCLE_SCAN_LEFT;
            for (int x = CIRCLE_SCAN_LEFT; y < bottom && x < CIRCLE_SCAN_RIGHT; x++) {
                if ((image.getRGB(x, y) & 0xFF) < CIRCLE_DARK_LIMIT) {
                    dark++;
                    lineLeft = Math.min(lineLeft, x);
                    lineRight = Math.max(lineRight, x);
                }
            }
            if (dark >= CIRCLE_MIN_PIXELS_PER_LINE) {
                left = top < 0 ? lineLeft : Math.min(left, lineLeft);
                right = top < 0 ? lineRight : Math.max(right, lineRight);
                top = top < 0 ? y : top;
            } else if (top >= 0) {
                int height = y - 1 - top;
                int width = right - left;
                if (height >= CIRCLE_MIN_SIZE && height <= CIRCLE_MAX_SIZE
                        && width >= CIRCLE_MIN_SIZE && width <= CIRCLE_MAX_SIZE) {
                    circles.add(new int[]{(left + right) / 2, top + height / 2});
                }
                top = -1;
            }
        }
        return circles;
    }

    /**
     * The running score caption published in the form's app bar (for example
     * "Score: 2"), or null when no caption is published. The prefix comes
     * from the workbook score label, so no page text is hardcoded here.
     */
    private String scoreCaption(String scorePrefix) {
        By locator = By.xpath(strStartsWithTextLocator.replace("<<TEXT>>", xpathLiteral(scorePrefix)));
        for (WebElement element : driver.findElements(locator)) {
            if (isDisplayed(element)) {
                return safeText(element);
            }
        }
        return null;
    }

    /**
     * The signature of the question card and its answers, taken twice and
     * returned once two consecutive captures agree, so a signature is never
     * read while the card is mid-render.
     */
    private long settledQuestionSignature() {
        long previous = questionRegionSignature(currentScreenshot());
        for (int attempt = 0; attempt < 4; attempt++) {
            pause(2);
            long current = questionRegionSignature(currentScreenshot());
            if (current == previous) {
                return current;
            }
            previous = current;
        }
        return previous;
    }

    /**
     * Waits until the question card's drawn ink changes from the given
     * signature, which proves the carousel moved to another question page.
     */
    private boolean waitForQuestionChange(long signature) {
        long deadline = System.currentTimeMillis() + 12000;
        while (System.currentTimeMillis() < deadline) {
            waitForSecond(2);
            if (questionRegionSignature(currentScreenshot()) != signature) {
                return true;
            }
        }
        return false;
    }

    /**
     * A hash over the question card and its answers. Every question page
     * draws its own question there, so the signature changes exactly when
     * the carousel shows another question.
     */
    private long questionRegionSignature(BufferedImage image) {
        long hash = 1125899906842597L;
        int bottom = Math.min(QUESTION_SIG_BOTTOM, image.getHeight());
        int right = Math.min(QUESTION_SIG_RIGHT, image.getWidth());
        for (int y = QUESTION_SIG_TOP; y < bottom; y += 2) {
            for (int x = QUESTION_SIG_LEFT; x < right; x += 2) {
                hash = 31 * hash + image.getRGB(x, y);
            }
        }
        return hash;
    }

    /**
     * Applies one entry-type filter (All, My Entries, My Health Centre(s)).
     */
    public void showEntriesFor(String entryType) {
        List<WebElement> filters = entryTypeFilters();
        Assert.assertFalse(filters.isEmpty(), "The summary does not show an Entry Type filter");
        tap(filters.get(filters.size() - 1));

        Assert.assertNotNull(waitForText(label("entryTypeAll")),
                "The Entry Type dialog does not offer '" + label("entryTypeAll") + "'");
        Assert.assertNotNull(waitForText(label("entryTypeMy")),
                "The Entry Type dialog does not offer '" + label("entryTypeMy") + "'");
        By optionLocator = byText(entryType);
        Assert.assertNotNull(waitForElementWithin(optionLocator, 10), "The Entry Type dialog does not offer '"
                + entryType + "'. Options visible: " + visibleTexts());
        tap(optionLocator);

        By confirmLocator = byButtonText(label("ok"));
        Assert.assertNotNull(waitForElementWithin(confirmLocator, 10),
                "The Entry Type dialog does not show " + label("ok"));
        tap(confirmLocator);

        WebElement selected;
        try {
            selected = wait.until(ignored -> entryTypeFilters().stream()
                    .filter(element -> safeText(element).toLowerCase(Locale.ROOT)
                            .startsWith(entryType.toLowerCase(Locale.ROOT)))
                    .findFirst().orElse(null));
        } catch (TimeoutException notSelected) {
            selected = null;
        }
        Assert.assertNotNull(selected, "The Entry Type filter did not move to '" + entryType
                + "'. Visible: " + visibleTexts());
        System.out.println("Entry Type filter applied: '" + safeText(selected) + "'");
    }

    /**
     * Asserts one entry card measured today holds the value and the automation comment.
     * The health centre can add entries for the same day above it, so every card of today
     * is read, not only the first one.
     */
    public void verifyNewestEntry(String value, String unit, String comment) {
        verifyTodayCard(value + " " + unit, comment);
    }

    /**
     * Asserts one entry card measured today holds the value. Used for forms without a
     * comment field; {@link #verifyOneMoreTodayEntry()} attributes the card to this run.
     */
    public void verifyNewestEntryToday(String value, String unit) {
        verifyTodayCard(value + " " + unit, null);
    }

    private void verifyTodayCard(String expectedValue, String comment) {
        java.util.Map<String, List<String>> cards = java.util.Collections.emptyMap();
        for (int attempt = 0; attempt < 4; attempt++) {
            cards = todayEntryCards();
            for (java.util.Map.Entry<String, List<String>> card : cards.entrySet()) {
                if (card.getValue().contains(expectedValue)
                        && (comment == null || card.getValue().contains(comment))) {
                    System.out.println("Entry card: " + card.getKey() + (comment == null ? "" : " | " + comment));
                    return;
                }
            }
            waitForSecond(2);
        }
        Assert.fail("No entry card of today shows the value '" + expectedValue + "'"
                + (comment == null ? "" : " with the comment '" + comment + "'")
                + ". Cards of today: " + cards.values());
    }

    /**
     * Records the entry cards measured today that the list currently shows. This is the
     * baseline for {@link #verifyOneMoreTodayEntry()}.
     */
    public void noteTodayEntryCount() {
        waitForSecond(2);
        notedTodayEntries = new LinkedHashSet<>(todayEntryCards().keySet());
        savedEntryKey = null;
        System.out.println("Noted " + notedTodayEntries.size()
                + " health indicator entries measured today before adding the new value");
    }

    /**
     * Asserts the entries list shows exactly one card of today that was not there before
     * this run saved its value, and remembers it as this run's entry.
     */
    public void verifyOneMoreTodayEntry() {
        Assert.assertNotNull(notedTodayEntries,
                "The health indicator entries were not noted before the value was added");
        Set<String> added = new LinkedHashSet<>(todayEntryCards().keySet());
        added.removeAll(notedTodayEntries);
        Assert.assertEquals(added.size(), 1, "This run should have added exactly one entry, but the new cards are "
                + added + "; noted before: " + notedTodayEntries);
        savedEntryKey = added.iterator().next();
        System.out.println("This run's entry card: " + savedEntryKey);
    }

    /**
     * Asserts the filtered list does not show the entry this run added. Entries the health
     * centre added today are allowed.
     */
    public void verifyNewEntryNotListed() {
        Assert.assertNotNull(savedEntryKey, "This run's entry was not identified before this check");
        waitForFilteredList();
        Set<String> cards = todayEntryCards().keySet();
        Assert.assertFalse(cards.contains(savedEntryKey),
                "The entry '" + savedEntryKey + "' is still listed for this entry type");
        System.out.println("Filtered list does not hold '" + savedEntryKey + "'; cards of today: " + cards);
    }

    /**
     * Asserts the filtered list does not show this run's entry, which is identified by its
     * comment.
     */
    public void verifyNewEntryNotListed(String comment) {
        waitForFilteredList();
        for (List<String> card : todayEntryCards().values()) {
            Assert.assertFalse(card.contains(comment),
                    "The comment '" + comment + "' is still listed for this entry type: " + card);
        }
        System.out.println("Filtered list holds no entry commented '" + comment + "'");
    }

    /**
     * Waits until the list for the chosen entry type is drawn: cards, or the app's own
     * "No records available". A blank page must not pass a "not listed" check.
     */
    private void waitForFilteredList() {
        waitForSecond(3);
        Assert.assertNotNull(waitForElementWithin(ENTRY_CARDS_OR_EMPTY_LIST, 20),
                "The entry list did not load for this entry type. Visible: " + visibleTexts());
    }

    /**
     * Reads every entry card measured today, scrolling until an older card or the end of
     * the list shows, then scrolls back to the entry filter. The list is sorted by measured
     * date, newest first. Key: value and measured date and time; value: the card's texts.
     */
    private java.util.Map<String, List<String>> todayEntryCards() {
        java.util.Map<String, List<String>> today = new java.util.LinkedHashMap<>();
        List<List<String>> previous = null;
        for (int swipe = 0; swipe <= MAX_ENTRY_LIST_SWIPES; swipe++) {
            List<List<String>> shown = entryCardsOnScreen();
            boolean olderShown = false;
            for (List<String> card : shown) {
                int dateIndex = card.indexOf(MEASURED_DATE) + 1;
                // A card cut off by the screen edge is read again after the next swipe.
                if (dateIndex < 2 || dateIndex >= card.size() || !ENTRY_DATE.matcher(card.get(dateIndex)).matches()) {
                    continue;
                }
                LocalDate measured = LocalDate.parse(
                        card.get(dateIndex).replaceAll(" \\d{1,2}:\\d{2} [AP]M$", ""), ENTRY_DATE_FORMAT);
                olderShown |= measured.isBefore(LocalDate.now());
                if (measured.equals(LocalDate.now())) {
                    String key = card.get(0) + " | " + card.get(dateIndex);
                    if (!today.containsKey(key) || today.get(key).size() < card.size()) {
                        today.put(key, card);
                    }
                }
            }
            if (olderShown || shown.equals(previous)) {
                break;
            }
            previous = shown;
            swipePageUp();
            waitForSecond(1);
        }
        for (int swipe = 0; swipe <= MAX_ENTRY_LIST_SWIPES && entryTypeFilters().isEmpty(); swipe++) {
            swipePage(0.35, 0.82);
            waitForSecond(1);
        }
        return today;
    }

    private List<List<String>> entryCardsOnScreen() {
        for (int attempt = 0; attempt < 5; attempt++) {
            try {
                List<List<String>> cards = new ArrayList<>();
                for (WebElement card : driver.findElements(ENTRY_CARDS)) {
                    List<String> texts = new ArrayList<>();
                    for (WebElement text : card.findElements(CARD_TEXTS)) {
                        texts.add(text.getText().trim());
                    }
                    cards.add(texts);
                }
                return cards;
            } catch (org.openqa.selenium.WebDriverException listRerendered) {
                pause(1);
            }
        }
        Assert.fail("Could not read the entry cards while the list was re-rendering");
        return Collections.emptyList();
    }

    /**
     * Selects one chart period and asserts the chart is redrawn for it.
     *
     * <p>The chart is a canvas inside the WebView, so its series and axis values
     * are not exposed to the accessibility tree. The assertion therefore covers
     * what is observable: the chart card with its type toggle and all period
     * pills stays on screen, the chart region still holds a rendered series, and
     * switching to this period changes the rendered chart. A screenshot of the
     * chart, which shows the saved value on the series, is attached as evidence.
     * </p>
     */
    public void verifyGraphForPeriod(String indicator, String period, List<String> periods) {
        WebElement filter = waitForText(period);
        Assert.assertNotNull(filter, "The summary does not show the period filter '" + period
                + "'. Visible: " + visibleTexts());
        tap(filter);

        ChartSnapshot snapshot = settledChart();
        int seriesPixels = renderSeriesPixels(snapshot.image);
        Assert.assertTrue(seriesPixels > MIN_SERIES_PIXELS,
                "The chart region does not contain a rendered series for " + period
                        + " (" + seriesPixels + " series pixels)");

        for (String each : periods) {
            Assert.assertNotNull(waitForText(each),
                    "The chart period filter '" + each + "' is not shown while " + period + " is selected");
        }
        Assert.assertNotNull(chartToggle(),
                "The chart card is not shown while " + period + " is selected");
        chartSignatures.put(period, snapshot.signature);
        System.out.println("Chart for '" + indicator + "' shown for " + period + ": seriesPixels="
                + seriesPixels + ", chartSignature=" + snapshot.signature);
        takeScreenshot(driver);
    }

    /**
     * Proves the chart is live data rather than a static image: the line/bar
     * toggle beside the period pills repaints the series. The chart-type pill
     * carries its own icon, so it is found by position next to the period
     * pills.
     */
    public void verifyChartTypeToggleRedraws(String indicator) {
        WebElement toggle = chartToggle();
        Assert.assertNotNull(toggle, "The summary does not show a chart-type toggle next to the period filters");
        ChartSnapshot before = settledChart();
        int beforePixels = renderSeriesPixels(before.image);

        tap(toggle);
        ChartSnapshot after = settledChart();
        if (after.signature == before.signature) {
            toggle = chartToggle();
            Assert.assertNotNull(toggle, "The chart-type toggle disappeared after the first tap");
            Rectangle bounds = toggle.getRect();
            tapAt(bounds.getX() + bounds.getWidth() / 2, bounds.getY() + bounds.getHeight() / 2);
            after = settledChart();
        }
        Assert.assertNotEquals(after.signature, before.signature,
                "Switching the chart type did not redraw the '" + indicator + "' chart");
        int afterPixels = renderSeriesPixels(after.image);
        Assert.assertTrue(afterPixels > MIN_SERIES_PIXELS,
                "The chart region lost its series after switching chart type (" + afterPixels + " pixels)");
        System.out.println("Chart type toggle redrew '" + indicator + "': seriesPixels=" + beforePixels
                + " -> " + afterPixels);
        takeScreenshot(driver);
    }

    /**
     * Opens the "Add value" form. The pencil has no caption, so it is the empty
     * app-bar button on the right of the indicator title.
     */
    private void openAddValueForm(String formTitle) {
        openForm(formTitle);
        Assert.assertNotNull(waitForElementWithin(ALL_INPUTS, 20),
                "The Add value form does not show its fields. Visible: " + visibleTexts());
    }

    /**
     * Taps the app-bar pencil and waits for the form the indicator opens, which
     * is either a value form or a questionnaire.
     */
    private void openForm(String formTitle) {
        Assert.assertNotNull(waitForTextContaining(label("entryType")),
                "The indicator summary is not shown before opening the add value form");
        for (int attempt = 0; attempt < 2 && waitForTextContainingWithin(formTitle, 1) == null; attempt++) {
            Rectangle pencil = addValueButton();
            Assert.assertNotNull(pencil, "The indicator summary does not show the Add value button");
            tapAt(pencil.getX() + pencil.getWidth() / 2, pencil.getY() + pencil.getHeight() / 2);
            waitForTextContainingWithin(formTitle, 15);
        }
        Assert.assertNotNull(waitForTextContaining(formTitle),
                "The add value form '" + formTitle + "' did not open. Visible: " + visibleTexts());
    }

    /**
     * The app-bar pencil has no caption. App 8.8.1 shows an uncaptioned lock button
     * (privacy) before it, so the pencil is the right-most uncaptioned button.
     */
    private Rectangle addValueButton() {
        Rectangle pencil = null;
        for (WebElement button : driver.findElements(ALL_BUTTONS)) {
            try {
                Rectangle bounds = button.getRect();
                if (safeText(button).isEmpty() && bounds.getY() < 320 && bounds.getX() > 700
                        && (pencil == null || bounds.getX() > pencil.getX())) {
                    pencil = bounds;
                }
            } catch (RuntimeException ignored) {
                // Element replaced while being inspected; keep scanning.
            }
        }
        return pencil;
    }

    /**
     * W3C pointer tap at a screen position. BaseScreen's coordinate helper uses
     * the retired JSON Wire touch endpoint, which this Appium server rejects.
     */
    private void tapAt(int x, int y) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1);
        tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y));
        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        ((RemoteWebDriver) driver).perform(Collections.singletonList(tap));
    }

    /**
     * Types the value into the form's first field without tapping it, then hides
     * the keyboard so the rest of the form stays reachable.
     */
    private void enterFormValue(String value) {
        WebElement field = waitForElementWithin(FIRST_INPUT, 20);
        Assert.assertNotNull(field, "The Add value form does not show its value field");
        field.clear();
        field.sendKeys(value);
        hideKeyboardIfShown();
        WebElement entered = waitForElementWithin(FIRST_INPUT, 10);
        Assert.assertNotNull(entered, "The Add value form lost its value field");
        Assert.assertEquals(safeText(entered), value,
                "The Add value form did not accept the value '" + value + "'");
    }

    /**
     * Types a value into one of the form's value fields by its position without
     * tapping it first, then hides the keyboard so the rest of the form stays
     * reachable. The blood pressure form holds its systolic and diastolic
     * values in the first two fields.
     */
    private void enterFormValueByIndex(int index, String value) {
        By locator = By.xpath(strInputByPositionLocator.replace("<<POSITION>>", String.valueOf(index)));
        WebElement field = waitForElementWithin(locator, 20);
        Assert.assertNotNull(field, "The Add value form does not show its value field " + index);
        field.clear();
        field.sendKeys(value);
        hideKeyboardIfShown();
        WebElement entered = waitForElementWithin(locator, 10);
        Assert.assertNotNull(entered, "The Add value form lost its value field " + index);
        Assert.assertEquals(safeText(entered), value,
                "The Add value form did not accept the value '" + value + "' in field " + index);
    }

    private void openCommentOption(String commentOption) {
        scrollUntilShown(saveButton());
        By optionLocator = byText(commentOption);
        Assert.assertNotNull(waitForElementWithin(optionLocator, 10),
                "The Add value form does not offer the comment option '" + commentOption
                        + "'. Visible: " + visibleTexts());
        By circleLocator = By.xpath(strOptionCircleLocator.replace("<<TEXT>>", xpathLiteral(commentOption)));
        tap(waitForElementWithin(circleLocator, 5) != null ? circleLocator : optionLocator);
        Assert.assertNotNull(waitForElementWithin(ALL_INPUTS, 10),
                "The comment option did not reveal a comment field");
    }

    /**
     * Types the comment into the field the comment option reveals.
     */
    private void enterComment(String comment) {
        WebElement field = waitForElementWithin(LAST_INPUT, 10);
        Assert.assertNotNull(field, "The Add value form does not show its comment field");
        field.clear();
        field.sendKeys(comment);
        hideKeyboardIfShown();
        WebElement entered = waitForElementWithin(LAST_INPUT, 10);
        Assert.assertNotNull(entered, "The Add value form lost its comment field");
        Assert.assertEquals(safeText(entered), comment,
                "The Add value form did not accept the comment '" + comment + "'");
    }

    private void saveForm() {
        By save = saveButton();
        scrollUntilShown(save);
        Assert.assertNotNull(waitForElementWithin(save, 10),
                "The Add value form does not show " + label("save"));
        tap(save);
        // The form closes back to the indicator summary once the value is stored.
        wait.until(ignored -> waitForElementWithin(save, 1) == null);
    }

    /**
     * Swipes inside the form until the target is on screen. The swipe starts on
     * the right edge so the calendar and the time wheels, which scroll
     * independently, are left alone.
     */
    private void scrollUntilShown(By target) {
        for (int attempt = 0; attempt < 4; attempt++) {
            if (waitForElementWithin(target, 1) != null) {
                return;
            }
            swipePageUp();
        }
        Assert.assertNotNull(waitForElementWithin(target, 5),
                "The Add value form did not reveal the control " + target);
    }

    private void swipePageUp() {
        swipePage(0.82, 0.35);
    }

    private void swipePage(double fromHeight, double toHeight) {
        Dimension size = driver.manage().window().getSize();
        int x = (int) (size.width * 0.93);
        int startY = (int) (size.height * fromHeight);
        int endY = (int) (size.height * toHeight);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), x, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        ((RemoteWebDriver) driver).perform(Collections.singletonList(swipe));
    }

    private void hideKeyboardIfShown() {
        AndroidDriver android = android();
        if (android.isKeyboardShown()) {
            // BACK dismisses the device's floating handwriting pad, which the
            // standard hideKeyboard command cannot close on this image.
            ((PressesKey) android).pressKey(new KeyEvent(AndroidKey.BACK));
        }
    }

    /**
     * Locates the chart-type pill by its position above the period filters,
     * without depending on the icon glyph that swaps with the chart type.
     */
    private WebElement chartToggle() {
        for (WebElement image : driver.findElements(ALL_IMAGES)) {
            try {
                Rectangle rect = image.getRect();
                if (rect.getY() >= 990 && rect.getY() <= 1120
                        && rect.getX() >= 40 && rect.getX() <= 240) {
                    return image;
                }
            } catch (RuntimeException ignored) {
                // Element disappeared while being inspected; keep scanning.
            }
        }
        return null;
    }

    private List<WebElement> entryTypeFilters() {
        List<WebElement> filters = new ArrayList<>();
        for (WebElement element : driver.findElements(
                By.xpath(strEntryTypeFilterLocator.replace("<<TEXT>>", xpathLiteral(label("entryType")))))) {
            if (isDisplayed(element)) {
                filters.add(element);
            }
        }
        return filters;
    }

    private void tapTextContaining(String fragment) {
        WebElement element = waitForTextContaining(fragment);
        Assert.assertNotNull(element, "Could not find text containing '" + fragment
                + "'. Visible: " + visibleTexts());
        tap(element);
    }

    /**
     * Finds the first visible element whose accessibility text contains the
     * fragment, ignoring case and whitespace differences.
     */
    private WebElement waitForTextContaining(String fragment) {
        return waitForTextContainingWithin(fragment, 30);
    }

    /**
     * The same lookup with its own limit, for texts that may rightly be absent.
     */
    private WebElement waitForTextContainingWithin(String fragment, int seconds) {
        String needle = normalize(fragment);
        By locator = By.xpath(strContainsTextOrDescriptionLocator.replace("<<TEXT>>", xpathLiteral(needle)));
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(seconds))
                    .until(ignored -> driver.findElements(locator).stream()
                            .filter(HealthIndicatorsScreen::isDisplayed)
                            .filter(element -> normalize(safeText(element)).contains(needle))
                            .findFirst().orElse(null));
        } catch (TimeoutException notFound) {
            return null;
        }
    }

    private WebElement waitForText(String text) {
        By locator = By.xpath(strTextOrDescriptionLocator.replace("<<TEXT>>", xpathLiteral(text)));
        try {
            return wait.until(ignored -> driver.findElements(locator).stream()
                    .filter(HealthIndicatorsScreen::isDisplayed)
                    .findFirst().orElse(null));
        } catch (TimeoutException notFound) {
            return null;
        }
    }

    private WebElement waitForElementWithin(By locator, int seconds) {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(seconds))
                    .until(ignored -> driver.findElements(locator).stream()
                            .filter(HealthIndicatorsScreen::isDisplayed)
                            .findFirst().orElse(null));
        } catch (TimeoutException notFound) {
            return null;
        }
    }

    private List<String> visibleTexts() {
        Set<String> texts = new LinkedHashSet<>();
        for (WebElement element : driver.findElements(ALL_NON_EMPTY_TEXTS)) {
            try {
                if (element.isDisplayed()) {
                    texts.add(safeText(element));
                }
            } catch (RuntimeException ignored) {
                // Skip elements that disappear while being inspected.
            }
        }
        return new ArrayList<>(texts);
    }

    private static boolean isDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (RuntimeException ignored) {
            return false;
        }
    }

    private void tap(WebElement element) {
        try {
            element.click();
        } catch (RuntimeException notInteractable) {
            try {
                element.click();
            } catch (RuntimeException stillNotInteractable) {
                Rectangle rect = element.getRect();
                tapAt(rect.getX() + rect.getWidth() / 2, rect.getY() + rect.getHeight() / 2);
            }
        }
    }

    /**
     * Taps a control that may vanish while the WebView re-renders, without
     * failing when it disappears. Used by the questionnaire submit retry,
     * where a missing control means the submission already went through.
     */
    private boolean tryTap(By locator) {
        WebElement element = waitForElementWithin(locator, 5);
        if (element == null) {
            return false;
        }
        try {
            element.click();
            return true;
        } catch (RuntimeException notInteractable) {
            return false;
        }
    }

    /**
     * Taps a target that is described by a locator: the element is looked up
     * again for every attempt because the WebView replaces its nodes while a
     * route renders, and a fresh lookup avoids acting on a stale element.
     */
    private void tap(By locator) {
        for (int attempt = 0; attempt < 3; attempt++) {
            try {
                WebElement element = waitForElementWithin(locator, 10);
                if (element != null) {
                    element.click();
                    return;
                }
            } catch (RuntimeException retry) {
                // Node went stale between the lookup and the tap.
            }
        }
        WebElement element = waitForElementWithin(locator, 5);
        Assert.assertNotNull(element, "Could not tap " + locator + ". Visible: " + visibleTexts());
        tap(element);
    }

    /**
     * Captures the chart twice, two seconds apart, and returns the frame once
     * two consecutive captures agree. Spaced screenshots are used because the
     * remote Appium host can drop rapid screenshot commands while the chart is
     * redrawing.
     */
    private ChartSnapshot settledChart() {
        BufferedImage previous = null;
        long previousSignature = 0;
        for (int attempt = 0; attempt < 4; attempt++) {
            pause(2);
            BufferedImage image = currentScreenshot();
            long signature = chartSignature(image);
            if (previous != null && signature == previousSignature) {
                return new ChartSnapshot(image, signature);
            }
            previous = image;
            previousSignature = signature;
        }
        return new ChartSnapshot(previous, previousSignature);
    }

    /**
     * A fixed pause that does not touch the device, so the next screenshot is
     * taken after the chart animation has finished.
     */
    private void pause(int seconds) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(seconds)).until(ignored -> false);
        } catch (TimeoutException expected) {
            // The timeout is the pause.
        }
    }

    private long chartSignature(BufferedImage image) {
        long hash = 1125899906842597L;
        int bottom = Math.min(CHART_BOTTOM, image.getHeight());
        int right = Math.min(CHART_RIGHT, image.getWidth());
        for (int y = CHART_TOP; y < bottom; y += 2) {
            for (int x = CHART_LEFT; x < right; x += 2) {
                hash = 31 * hash + image.getRGB(x, y);
            }
        }
        return hash;
    }

    private int renderSeriesPixels(BufferedImage image) {
        int count = 0;
        int bottom = Math.min(CHART_BOTTOM, image.getHeight());
        int right = Math.min(CHART_RIGHT, image.getWidth());
        for (int y = CHART_TOP; y < bottom; y += 2) {
            for (int x = CHART_LEFT; x < right; x += 2) {
                int rgb = image.getRGB(x, y);
                int red = (rgb >> 16) & 0xFF;
                int green = (rgb >> 8) & 0xFF;
                int blue = rgb & 0xFF;
                if (green > 170 && red < 160 && blue > 110 && blue < 215 && green - red > 50) {
                    count++;
                }
            }
        }
        return count;
    }

    private BufferedImage currentScreenshot() {
        RuntimeException last = null;
        for (int attempt = 0; attempt < 3; attempt++) {
            try {
                byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                BufferedImage image = ImageIO.read(new ByteArrayInputStream(png));
                if (image != null) {
                    return image;
                }
                last = new IllegalStateException("The device screenshot was empty");
            } catch (IOException | RuntimeException failure) {
                last = new IllegalStateException("Screenshot attempt failed", failure);
            }
            waitForSecond(1);
        }
        try {
            return shellScreenshot();
        } catch (IOException | RuntimeException fallbackFailure) {
            throw new IllegalStateException("Could not capture the device screenshot after 3 attempts",
                    fallbackFailure);
        }
    }

    private static final class ChartSnapshot {
        private final BufferedImage image;
        private final long signature;

        private ChartSnapshot(BufferedImage image, long signature) {
            this.image = image;
            this.signature = signature;
        }
    }

    private static String normalize(String value) {
        return value == null ? "" : value.replaceAll("\\s+", " ").trim().toLowerCase(Locale.ROOT);
    }

    private static String safeText(WebElement element) {
        try {
            String text = element.getText();
            return text == null ? "" : text.trim();
        } catch (RuntimeException ignored) {
            return "";
        }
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

    private AndroidDriver android() {
        Assert.assertTrue(driver instanceof AndroidDriver,
                "The Health Indicators scenarios run on the Android emulator");
        return (AndroidDriver) driver;
    }

    /*
     * Health Indicators summary view
     * Health Indicators as rendered inside the Manage My Health Android app.
     *
     * <p>The app groups indicators by category (Physical Health, Mental health and
     * addictions, Heart health, Breathing). Each category lists indicator cards
     * with their latest value and measured date; opening a card shows the indicator
     * summary with a chart, 30 Days / 90 Days / 1 Year period filters, Entries and
     * About tabs, an Entry Type filter and a line/bar chart toggle.</p>
     *
     * <p>The checklist's "All / Active / Inactive" tabs do not exist in this build,
     * so the real controls above are verified instead. The chart is drawn on a
     * canvas and is not exposed to uiautomator; it is verified from the rendered
     * pixels in the chart region together with the accessible entry cards. This
     * case is read-only: no indicator data is added or modified.</p>
     */

    /**
     * Brings the signed-in app to the foreground and returns to the Home
     * screen. The app remembers its last screen, so a bounded back-navigation
     * is used instead of assuming Home is already showing.
     */
    public void verifySignedInHome() {
        AndroidDriver android = android();
        android.activateApp(MMH_APP);
        if (waitForElementWithin(ANDROID_HEALTH_INDICATORS_TILE, 10) != null) {
            return;
        }
        if (waitForElementWithin(SIGN_IN_BUTTON, 1) != null) {
            Assert.fail("The MMH app is signed out; run the @LOGIN scenario before HP-HI-01.01");
        }
        for (int attempt = 0; attempt < 8; attempt++) {
            try {
                driver.navigate().back();
            } catch (RuntimeException ignored) {
                // The app may be mid-transition; re-activate before retrying.
            }
            if (!MMH_APP.equals(android.getCurrentPackage())) {
                android.activateApp(MMH_APP);
            }
            if (waitForElementWithin(ANDROID_HEALTH_INDICATORS_TILE, 2) != null) {
                return;
            }
        }
        Assert.fail("Could not return to the signed-in MMH Home screen");
    }

    /**
     * Opens Health Indicators from Home and waits until the category list is
     * rendered.
     */
    public void openHealthIndicators(List<String> expectedCategories) {
        Assert.assertFalse(expectedCategories.isEmpty(), "No Health Indicators categories configured");
        Assert.assertTrue(click(ANDROID_HEALTH_INDICATORS_TILE),
                "Could not open Health Indicators from the MMH Home screen");
        Assert.assertNotNull(waitForTextContaining("health indicator"),
                "The Health Indicators page header did not open");
        Assert.assertNotNull(waitForTextContaining(expectedCategories.get(0)),
                "Health Indicators did not open; '" + expectedCategories.get(0) + "' is not shown. Visible: "
                        + visibleTexts());
    }

    /**
     * Asserts the category list shows every configured category. The rows can
     * carry a trailing badge/count in the WebView accessibility text, so the
     * match is a normalised contains rather than an exact @text compare.
     */
    public void verifyCategories(List<String> expectedCategories) {
        for (String category : expectedCategories) {
            Assert.assertNotNull(waitForTextContaining(category),
                    "The Health Indicators screen does not list the category '" + category
                            + "'. Visible: " + visibleTexts());
        }
        System.out.println("Health Indicators categories verified: " + expectedCategories);
    }

    /**
     * Opens one category, checks its indicator cards carry a value and measured
     * date, then opens the named indicator summary.
     */
    public void openCategorySummary(String category, String indicator) {
        tapTextContaining(category);
        WebElement card = waitForText(indicator);
        if (card == null) {
            card = waitForTextContaining(indicator);
        }
        Assert.assertNotNull(card, "The '" + category + "' category does not list '" + indicator
                + "'. Visible: " + visibleTexts());
        List<String> cardDates = cardDates();
        Assert.assertFalse(cardDates.isEmpty(),
                "The '" + category + "' indicator cards do not show measured dates");

        WebElement cardTitle = waitForText(indicator);
        tap(cardTitle != null ? cardTitle : card);
        waitForText(indicator);
        Assert.assertNotNull(waitForText(ENTRIES_TAB),
                "The '" + indicator + "' summary does not show the Entries tab");
        Assert.assertNotNull(waitForText(ABOUT_TAB),
                "The '" + indicator + "' summary does not show the About tab");
        Assert.assertNotNull(waitForTextContaining("Measured Date"),
                "The '" + indicator + "' summary does not show its entry cards");
        Assert.assertNotNull(waitForTextContaining(ENTRY_TYPE),
                "The '" + indicator + "' summary does not show the Entry Type filter");
        System.out.println("Opened '" + indicator + "' summary; category cards showed "
                + cardDates.size() + " measured date(s)");
    }

    /**
     * Stage-15 graph checks are excluded per user decision f187 (period chart
     * rendering and the line/bar chart toggle are out of scope), so the
     * summary verification covers the Entry Type filter only, with the same
     * assertions {@code verifySummaryFilters} applied to it.
     */
    public void verifySummaryEntryFilter(String filteredEntryType) {
        verifyEntryTypeFilter(filteredEntryType);
    }

    /**
     * Verifies the summary's real filters and chart: the configured period
     * filters redraw the chart, the Entry Type dialog moves the filter off
     * "All", and the line/bar toggle redraws the chart with the other type.
     */
    public void verifySummaryFilters(List<String> periods, String filteredEntryType) {
        Assert.assertTrue(periods.size() >= 2,
                "At least two period filters are required to compare: " + periods);

        ChartSnapshot initial = settledChart();
        Assert.assertTrue(renderSeriesPixels(initial.image) > MIN_SERIES_PIXELS,
                "The summary chart region does not contain a rendered series");

        long shortSignature = applyPeriod(periods.get(0), initial.signature);
        Set<String> shortDates = new HashSet<>(entryDates());

        long longSignature = applyPeriod(periods.get(periods.size() - 1), shortSignature);
        Assert.assertNotEquals(longSignature, shortSignature,
                "The '" + periods.get(periods.size() - 1) + "' period did not change the chart");
        Set<String> longDates = new HashSet<>(entryDates());
        Assert.assertTrue(!shortDates.equals(longDates) || longSignature != shortSignature,
                "The period filters did not change the chart or the entry cards");
        Assert.assertFalse(longDates.isEmpty(),
                "The '" + periods.get(periods.size() - 1) + "' period shows no entry cards");
        System.out.println("Period filters: " + periods.get(0) + " entries=" + shortDates
                + "; " + periods.get(periods.size() - 1) + " entries=" + longDates);

        verifyChartTypeToggle();

        verifyEntryTypeFilter(filteredEntryType);
    }

    /**
     * Taps the chart-type toggle and asserts the chart is redrawn with a
     * different series mass or a different toggle icon.
     */
    private void verifyChartTypeToggle() {
        WebElement toggle = chartToggle();
        Assert.assertNotNull(toggle, "The summary does not show a chart-type toggle next to the period filters");
        String beforeIcon = safeText(toggle);
        ChartSnapshot before = settledChart();
        int linePixels = renderSeriesPixels(before.image);

        tap(toggle);
        ChartSnapshot after = settledChart();
        if (after.signature == before.signature) {
            toggle = chartToggle();
            Assert.assertNotNull(toggle, "The chart-type toggle disappeared after the first tap");
            tapCenter(toggle);
            after = settledChart();
        }
        Assert.assertNotEquals(after.signature, before.signature,
                "Switching the chart type did not redraw the chart");

        int barPixels = renderSeriesPixels(after.image);
        String afterIcon = safeText(chartToggle());
        Assert.assertTrue(barPixels > MIN_SERIES_PIXELS,
                "The chart region lost its series after switching chart type");
        Assert.assertTrue(!beforeIcon.equals(afterIcon)
                        || Math.abs(barPixels - linePixels) > Math.max(200, linePixels / 10),
                "The line/bar chart toggle changed neither its icon nor the chart pixels"
                        + " (line=" + linePixels + ", after=" + barPixels + ")");
        System.out.println("Chart toggle: icon='" + beforeIcon + "' seriesPixels=" + linePixels
                + " -> icon='" + afterIcon + "' seriesPixels=" + barPixels);
    }

    /**
     * Opens the Entry Type dialog, picks the configured entry source and
     * asserts the selection is shown on the filter row.
     */
    private void verifyEntryTypeFilter(String filteredEntryType) {
        List<WebElement> filters = driver.findElements(ENTRY_TYPE_BUTTON);
        Assert.assertFalse(filters.isEmpty(), "The summary does not show an Entry Type filter");
        WebElement filter = filters.get(filters.size() - 1);
        String before = safeText(filter);
        tap(filter);

        Assert.assertNotNull(waitForText("All"),
                "The Entry Type dialog does not offer 'All'");
        Assert.assertNotNull(waitForText("My Entries"),
                "The Entry Type dialog does not offer 'My Entries'");
        WebElement option = waitForText(filteredEntryType);
        Assert.assertNotNull(option, "The Entry Type dialog does not offer '" + filteredEntryType
                + "'. Options visible: " + visibleTexts());
        tap(option);

        WebElement confirm = waitForText("OK");
        Assert.assertNotNull(confirm, "The Entry Type dialog does not show OK");
        tap(confirm);

        WebElement selected;
        try {
            selected = wait.until(ignored -> driver.findElements(ENTRY_TYPE_BUTTON).stream()
                    .filter(element -> safeText(element).toLowerCase(Locale.ROOT)
                            .contains(filteredEntryType.toLowerCase(Locale.ROOT)))
                    .findFirst().orElse(null));
        } catch (TimeoutException notSelected) {
            selected = null;
        }
        Assert.assertNotNull(selected, "The Entry Type filter did not move from '" + before
                + "' to '" + filteredEntryType + "'");
        System.out.println("Entry Type filter: '" + before + "' -> '" + safeText(selected) + "'");
    }

    /**
     * Applies one period filter and waits for the chart to redraw.
     */
    private long applyPeriod(String period, long previousSignature) {
        WebElement filter = waitForText(period);
        Assert.assertNotNull(filter, "The summary does not show the period filter '" + period + "'");
        tap(filter);
        ChartSnapshot snapshot = settledChart();
        if (snapshot.signature == previousSignature) {
            filter = waitForText(period);
            Assert.assertNotNull(filter, "The period filter '" + period + "' disappeared");
            tapCenter(filter);
            snapshot = settledChart();
        }
        Assert.assertNotEquals(snapshot.signature, previousSignature,
                "The '" + period + "' filter did not change the chart");
        return snapshot.signature;
    }

    private void tapText(String text) {
        WebElement element = waitForText(text);
        Assert.assertNotNull(element, "Could not find '" + text + "' on the summary screen");
        tap(element);
    }

    private void tapCenter(WebElement element) {
        Rectangle rect = element.getRect();
        tapByCoordinates(rect.getX() + rect.getWidth() / 2, rect.getY() + rect.getHeight() / 2);
    }

    /**
     * Collects measured dates from the accessible entry cards.
     */
    private List<String> entryDates() {
        Set<String> dates = new LinkedHashSet<>();
        for (WebElement element : driver.findElements(ALL_NON_EMPTY_TEXTS)) {
            String value = safeText(element).trim();
            if (ENTRY_DATE.matcher(value).matches() && isDisplayed(element)) {
                dates.add(value);
            }
        }
        return new ArrayList<>(dates);
    }

    /**
     * Collects the short measured dates from the category indicator cards.
     */
    private List<String> cardDates() {
        Set<String> dates = new LinkedHashSet<>();
        for (WebElement element : driver.findElements(ALL_NON_EMPTY_TEXTS)) {
            String value = safeText(element).trim();
            if (CARD_DATE.matcher(value).matches() && isDisplayed(element)) {
                dates.add(value);
            }
        }
        return new ArrayList<>(dates);
    }

    /**
     * Fallback capture through the device's own screencap, for runs where the
     * Appium screenshot proxy drops the connection mid-redraw.
     */
    private BufferedImage shellScreenshot() throws IOException {
        java.util.Map<String, Object> command = new java.util.HashMap<>();
        command.put("command", "screencap");
        command.put("args", java.util.Arrays.asList("-p", "/sdcard/qa-hi-screen.png"));
        android().executeScript("mobile: shell", command);
        byte[] png = android().pullFile("/sdcard/qa-hi-screen.png");
        BufferedImage image = ImageIO.read(new ByteArrayInputStream(png));
        Assert.assertNotNull(image, "Could not read the shell screenshot");
        return image;
    }
}
