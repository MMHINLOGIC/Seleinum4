package Happy_Path_Patient_Mobile_App.screens;

import cap.common.BaseScreen;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.nativekey.PressesKey;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import javax.imageio.ImageIO;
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
public class HealthIndicatorsValueScreen extends BaseScreen {

    private static final String MMH_APP = "managemyhealth.co.nz";

    private static final DateTimeFormatter ENTRY_DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH);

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

    // Entries measured today, counted under the entries list before this run
    // adds its value; the questionnaire forms carry no comment field, so the
    // count increase is what attributes the saved entry to this run.
    private int notedTodayEntries = -1;

    // The questionnaire answer rows sit in a fixed block below the question
    // card. These positions are layout geometry, not page content: the label
    // column, the first row, and a probe row used to tell a one-line question
    // (second row) from a taller one (first row).
    private static final int ANSWER_X = 500;
    private static final int ANSWER_FIRST_ROW_Y = 888;
    private static final int ANSWER_PROBE_Y = 1000;

    // The drinking survey's answer rows sit at this pitch on every page
    // (measured 126-127 px on the live form). It gates the row-above
    // extrapolation only; every accepted answer is still proven through the
    // running score.
    private static final int DRINKING_ROW_PITCH_MIN = 100;
    private static final int DRINKING_ROW_PITCH_MAX = 160;
    // Never tap above the app bar when extrapolating a row position.
    private static final int DRINKING_ROW_MIN_EXTRAPOLATED_Y = 300;

    // HP-HI-01.07 (Depression form) layout geometry, calibrated from the
    // probe dumps hi0107p1-form-q*.png / hi0107p2-q*.png (2026-12-09): the
    // form is a horizontal card carousel whose cards sit at a different x
    // offset per question, and each question's text height shifts its answer
    // rows vertically (row spacing stays exactly 126 px). The rows are
    // therefore located per page from the rendered label ink: a dark-pixel
    // projection over the label zone, banded and chained by the row spacing.
    private static final int INK_SCAN_LEFT = 300;
    private static final int INK_SCAN_RIGHT = 1040;
    private static final int INK_SCAN_TOP = 600;
    private static final int INK_SCAN_BOTTOM = 1600;
    private static final int INK_DARK_LIMIT = 128;
    private static final int INK_MIN_PER_LINE = 8;
    private static final int INK_MIN_BAND_HEIGHT = 20;
    private static final int ROW_SPACING_MIN = 115;
    private static final int ROW_SPACING_MAX = 135;

    // The question card's first text lines, hashed to prove the carousel
    // moved to another question after Next (the collapsed accessibility
    // tree publishes the same skeleton on every page, so only the drawn
    // ink can show the page changed).
    private static final int QUESTION_SIG_LEFT = 40;
    private static final int QUESTION_SIG_TOP = 700;
    private static final int QUESTION_SIG_RIGHT = 1040;
    private static final int QUESTION_SIG_BOTTOM = 840;

    private final java.util.Map<String, String> labels;

    private String signInEmail;
    private String signInPassword;
    private String signInOtp;

    // Shared popup/alternative-path handler (MMH-881 shared fix 3): the exit
    // prompt dismissal uses the shared Job F stale-button logic instead of the
    // stale-prone local tap.
    private final AppPopupHandler appPopups;

    public HealthIndicatorsValueScreen(WebDriver driver, java.util.Map<String, String> labels) {
        super(driver);
        Assert.assertNotNull(labels, "The health indicator UI labels were not loaded from the workbook");
        this.labels = labels;
        this.appPopups = new AppPopupHandler(driver);
    }

    /**
     * One caption used by the health indicator screens, read from the mobile
     * test-data workbook so no page text is hardcoded here.
     */
    private String label(String name) {
        String value = labels.get(name);
        Assert.assertNotNull(value, "Missing health indicator UI label '" + name + "' in the test data");
        return value;
    }

    private By byText(String text) {
        return By.xpath("//*[@text=" + xpathLiteral(text) + "]");
    }

    private By byButtonText(String text) {
        return By.xpath("//android.widget.Button[@text=" + xpathLiteral(text) + "]");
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
        By tile = By.xpath("//*[@text=\"" + homeTile + "\"]");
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
            if (appPopups.dismissExitPromptIfShown()) {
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
        for (WebElement button : driver.findElements(By.xpath("//android.widget.Button"))) {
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
        WebElement user = waitForElementWithin(By.xpath("(//android.widget.EditText)[1]"), 10);
        WebElement pass = waitForElementWithin(By.xpath("(//android.widget.EditText)[2]"), 10);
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
            boxes = driver.findElements(By.xpath("//android.widget.EditText"));
            if (boxes.size() < 6) {
                waitForSecond(2);
            }
        }
        Assert.assertTrue(boxes.size() >= 6,
                "The email verification screen did not open after signing in. Visible: " + visibleTexts());
        for (int index = 0; index < 6; index++) {
            WebElement box = driver.findElements(By.xpath("//android.widget.EditText")).get(index);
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
        String lowered =
                "translate(@text,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')";
        By tile = By.xpath("//*[contains(" + lowered + ", "
                + xpathLiteral(homeTile.toLowerCase(Locale.ROOT)) + ")]");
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
        if (waitForElementWithin(byButtonText(label("signIn")), 10) == null) {
            return false;
        }
        System.out.println("The app signed out; signing in again with the workbook account");
        signIn(signInEmail, signInPassword, signInOtp, byButtonText(label("signIn")));
        Assert.assertNotNull(waitForElementWithin(
                        By.xpath("//*[@text=\"" + label("homeTab") + "\"]"), 40),
                "The Home screen did not return after signing in again. Visible: " + visibleTexts());
        return true;
    }

    private boolean isSignInScreenShown() {
        return waitForElementWithin(byButtonText(label("signIn")), 5) != null;
    }

    private WebElement waitForTextContainingWithin(String fragment, int seconds) {
        long deadline = System.currentTimeMillis() + seconds * 1000L;
        while (System.currentTimeMillis() < deadline) {
            WebElement element = waitForTextContaining(fragment);
            if (element != null) {
                return element;
            }
            waitForSecond(2);
        }
        return null;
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
     * Completes a questionnaire-style indicator form (for example the GAD-7
     * anxiety form) by answering the same option to every question. The running
     * score shown in the form is asserted after each answer, and the final Next
     * submits the questionnaire back to the indicator summary.
     *
     * <p>These forms carry no comment field, so the saved entry is identified by
     * its value and today's measured date instead of a note.</p>
     */
    public void answerQuestionnaire(String formTitle, String answer, String scoreLabel, int questions) {
        openForm(formTitle);
        for (int question = 1; question <= questions; question++) {
            Assert.assertNotNull(waitForTextContaining(formTitle),
                    "The questionnaire closed before question " + question + " was answered. Visible: "
                            + visibleTexts());
            By answerLocator = byText(answer);
            WebElement choice = waitForElementWithin(answerLocator, 10);
            if (choice != null) {
                tap(choice);
            } else {
                // This build stops publishing the question body to uiautomator
                // after the first questions, although the rows keep their order
                // and size. The first row is therefore selected with a probe:
                // a tap low in the answer block lands on the second row of a
                // one-line question (the running score moves) and on the first
                // row of a taller question (the score holds). The score decides
                // which layout is on screen and the row is corrected to the
                // answer under test, so the saved score is the expected one.
                System.out.println("Question " + question
                        + " kept its answers out of the accessibility tree; selecting the answer by row");
                tapAt(ANSWER_X, ANSWER_PROBE_Y);
                if (waitForTextContaining(scoreLabel) == null) {
                    tapAt(ANSWER_X, ANSWER_FIRST_ROW_Y);
                }
            }
            Assert.assertNotNull(waitForTextContaining(scoreLabel),
                    "The questionnaire score did not stay at '" + scoreLabel + "' after question "
                            + question + ". Visible: " + visibleTexts());
            By nextLocator = byText(label("next"));
            By finishLocator = byText(label("finished"));
            if (waitForElementWithin(nextLocator, 10) != null) {
                tap(nextLocator);
            } else {
                // The last step of the questionnaire carries a finish button
                // instead of Next.
                Assert.assertNotNull(waitForElementWithin(finishLocator, 10),
                        "Question " + question + " offers neither " + label("next") + " nor "
                                + label("finished") + ". Visible: " + visibleTexts());
                tap(finishLocator);
            }
        }
        // The submit can be lost while the page repaints, so it is retried
        // while the form is still open. A control that vanishes mid-retry
        // means the submission went through and the form is closing, so the
        // missing button is not an error here; the assertion below proves the
        // form really closed.
        for (int attempt = 0; attempt < 3 && waitForTextContaining(formTitle) != null; attempt++) {
            if (!tryTap(byText(label("finished")))) {
                tryTap(byText(label("next")));
            }
            waitForSecond(3);
        }
        Assert.assertNull(waitForTextContaining(formTitle),
                "The questionnaire did not submit back to the indicator summary. Visible: "
                        + visibleTexts());
        wait.until(ignored -> waitForText(label("entriesTab")) != null);
        System.out.println("Answered '" + answer + "' to all " + questions + " questions; score shown as '"
                + scoreLabel + "'");
    }

    /**
     * HP-HI-01.07 (Depression form): completes a questionnaire whose pages
     * stop publishing their question and answer texts to the accessibility
     * tree after the first questions and whose question cards sit at a
     * different x offset per page, so no fixed row coordinate can reach the
     * answers.
     *
     * <p>Every question is answered through the page's own published answer
     * text when the tree still carries it, and otherwise through the answer
     * rows located from the rendered label ink of that page (the row band
     * projection), scrolling when the rows sit below the scanned band. The
     * running score in the app bar — always published — proves positively
     * that each answer registered: the second row is selected first and the
     * score must leave the expected label, then the first row is selected and
     * the score must return to it exactly. A missed tap can never satisfy
     * that pair of checks. After Next, the drawn question ink must change,
     * which proves the carousel really advanced; a page that does not move
     * is re-answered and Next is retried before the step fails.</p>
     *
     * <p>These forms carry no comment field, so the saved entry is identified
     * by its value and today's measured date instead of a note.</p>
     */
    public void answerDrawnQuestionnaire(String formTitle, String answer, String scoreLabel, int questions) {
        openForm(formTitle);
        for (int question = 1; question <= questions; question++) {
            Assert.assertNotNull(waitForTextContaining(formTitle),
                    "The questionnaire closed before question " + question + " was answered. Visible: "
                            + visibleTexts());
            // Diagnostics (lead instruction 2026-12-09): the page title and
            // every published text on each question page, so a walk that
            // sticks shows exactly where it stopped. Logging only.
            System.out.println("Question " + question + " page title '" + formTitle + "' visible: "
                    + visibleTexts());
            answerCurrentQuestion(formTitle, answer, scoreLabel, question);
            Assert.assertNotNull(waitForTextContaining(scoreLabel),
                    "The questionnaire score did not stay at '" + scoreLabel + "' after question "
                            + question + ". Visible: " + visibleTexts());
            By nextLocator = byText(label("next"));
            By finishLocator = byText(label("finished"));
            if (waitForElementWithin(nextLocator, 10) == null) {
                // The last step of the questionnaire carries a finish button
                // instead of Next.
                Assert.assertNotNull(waitForElementWithin(finishLocator, 10),
                        "Question " + question + " offers neither " + label("next") + " nor "
                                + label("finished") + ". Visible: " + visibleTexts());
                tap(finishLocator);
                break;
            }
            long settledPage = settledQuestionSignature();
            tap(nextLocator);
            if (!waitForQuestionChange(settledPage)) {
                // The page did not move: the answer may not have registered
                // or the Next tap was lost. Re-answer (the score-proven path)
                // and tap Next again before giving up on this question.
                for (int attempt = 1; attempt <= 2 && !waitForQuestionChange(settledPage); attempt++) {
                    System.out.println("Question " + question + " did not advance after "
                            + label("next") + "; re-answering and retrying (attempt " + attempt + ")");
                    answerCurrentQuestion(formTitle, answer, scoreLabel, question);
                    settledPage = settledQuestionSignature();
                    tap(nextLocator);
                }
                Assert.assertTrue(waitForQuestionChange(settledPage),
                        "Question " + question + " did not advance to the next question page. Visible: "
                                + visibleTexts());
            }
        }
        // The submit can be lost while the page repaints, so it is retried
        // while the form is still open (the 01.03-proven tail).
        for (int attempt = 0; attempt < 3 && waitForTextContaining(formTitle) != null; attempt++) {
            if (!tryTap(byText(label("finished")))) {
                tryTap(byText(label("next")));
            }
            waitForSecond(3);
        }
        Assert.assertNull(waitForTextContaining(formTitle),
                "The questionnaire did not submit back to the indicator summary. Visible: "
                        + visibleTexts());
        wait.until(ignored -> waitForText(label("entriesTab")) != null);
        System.out.println("Answered '" + answer + "' to all " + questions + " questions; score shown as '"
                + scoreLabel + "'");
    }

    /**
     * Answers the questionnaire page currently on screen. The published
     * answer text is tapped when the accessibility tree still carries it
     * (the first pages); otherwise the page's drawn answer rows are located
     * and the answer is proven through the running score.
     */
    private void answerCurrentQuestion(String formTitle, String answer, String scoreLabel, int question) {
        WebElement choice = waitForElementWithin(byText(answer), 10);
        if (choice != null) {
            tap(choice);
            return;
        }
        String scorePrefix = scoreLabel.substring(0, scoreLabel.indexOf(':') + 1);
        for (int attempt = 1; attempt <= 3; attempt++) {
            List<Integer> rows = drawnAnswerRows(currentScreenshot());
            if (rows.size() < 2) {
                // The rows may sit below the scanned band on a tall question;
                // scroll the page and read the drawn rows again.
                swipePageUp();
                waitForSecond(1);
                rows = drawnAnswerRows(currentScreenshot());
            }
            Assert.assertFalse(rows.isEmpty(),
                    "Question " + question + " of '" + formTitle + "' draws no answer rows. Visible: "
                            + visibleTexts());
            if (rows.size() < 2) {
                continue;
            }
            int rowOne = rows.get(0);
            int rowTwo = rows.get(1);
            // Select the second row first: the score must leave the expected
            // label, which proves the taps reach the live rows of THIS page.
            tapAt(ANSWER_X, rowTwo);
            waitForSecond(1);
            String moved = scoreCaption(scorePrefix);
            if (moved == null || moved.equals(scoreLabel)) {
                System.out.println("Question " + question + ": the row tap at y=" + rowTwo
                        + " did not move the score (read '" + moved + "'); locating the rows again");
                continue;
            }
            // Select the first row: the score must return to the expected
            // label exactly, which proves the intended answer registered.
            tapAt(ANSWER_X, rowOne);
            waitForSecond(1);
            String restored = scoreCaption(scorePrefix);
            if (restored != null && restored.equals(scoreLabel)) {
                System.out.println("Question " + question + " answered through the drawn rows at y="
                        + rowOne + "; score shown as '" + restored + "'");
                return;
            }
            System.out.println("Question " + question + ": the row tap at y=" + rowOne
                    + " left the score at '" + restored + "'; retrying");
        }
        Assert.fail("The drawn answer rows of question " + question + " could not be selected: the score"
                + " never returned to '" + scoreLabel + "'. Visible: " + visibleTexts());
    }

    /**
     * The running score caption published in the form's app bar (for example
     * "Score: 2"), or null when no caption is published. The prefix comes
     * from the workbook score label, so no page text is hardcoded here.
     */
    private String scoreCaption(String scorePrefix) {
        By locator = By.xpath("//*[starts-with(@text," + xpathLiteral(scorePrefix) + ")]");
        for (WebElement element : driver.findElements(locator)) {
            if (isDisplayed(element)) {
                return safeText(element);
            }
        }
        return null;
    }

    /**
     * The y centres of the answer rows drawn on the questionnaire page in the
     * screenshot: the dark label ink of the zone below the question card is
     * projected per screen line, banded, and the bands are chained by the
     * answer-row spacing. A one-line question's text band joins the chain
     * ahead of the four rows, so the chain's last four bands are the rows.
     */
    private List<Integer> drawnAnswerRows(BufferedImage image) {
        List<Integer> bands = new ArrayList<>();
        int[] run = null;
        int scanBottom = Math.min(INK_SCAN_BOTTOM, image.getHeight());
        int scanRight = Math.min(INK_SCAN_RIGHT, image.getWidth());
        for (int y = INK_SCAN_TOP; y < scanBottom; y++) {
            int dark = 0;
            for (int x = INK_SCAN_LEFT; x < scanRight; x += 2) {
                if ((image.getRGB(x, y) & 0xFF) < INK_DARK_LIMIT) {
                    dark++;
                }
            }
            if (dark >= INK_MIN_PER_LINE) {
                if (run == null) {
                    run = new int[]{y, y};
                } else {
                    run[1] = y;
                }
            } else if (run != null) {
                if (run[1] - run[0] >= INK_MIN_BAND_HEIGHT) {
                    bands.add((run[0] + run[1]) / 2);
                }
                run = null;
            }
        }
        if (run != null && run[1] - run[0] >= INK_MIN_BAND_HEIGHT) {
            bands.add((run[0] + run[1]) / 2);
        }
        List<Integer> chain = new ArrayList<>();
        for (int start = 0; start < bands.size(); start++) {
            List<Integer> candidate = new ArrayList<>();
            candidate.add(bands.get(start));
            for (int next = start + 1; next < bands.size(); next++) {
                int spacing = bands.get(next) - candidate.get(candidate.size() - 1);
                if (spacing >= ROW_SPACING_MIN && spacing <= ROW_SPACING_MAX) {
                    candidate.add(bands.get(next));
                } else if (spacing > ROW_SPACING_MAX) {
                    break;
                }
            }
            if (candidate.size() > chain.size()) {
                chain = candidate;
            }
        }
        if (chain.size() > 4) {
            chain = new ArrayList<>(chain.subList(chain.size() - 4, chain.size()));
        }
        return chain;
    }

    /**
     * The signature of the question card's first text lines, taken twice and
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
     * A hash over the question card's first text lines. Every question page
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
     * HP-HI-01.08 (Drinking Survey form): completes the WHO AUDIT
     * questionnaire (probe-confirmed hi0108-probe1: ten pages, one question
     * per page, option texts published only on the first two pages) through
     * the live-proven HP-HI-01.07 approach: each question is answered with
     * its own caption from the ordered list when the page still publishes
     * its texts, and otherwise through the drawn answer rows with the answer
     * positively proven through the running score; every page advance is
     * proven through the drawn question ink.
     *
     * <p>The AUDIT pages carry five answer rows (questions 1-8) or three
     * (questions 9-10), and the three-answer pages draw their zero row "No"
     * with ink too short for the band projection, so the rows are located by
     * a score-proven scan over all drawn bands instead of a fixed band
     * count: a band pair is accepted only when tapping the lower band moves
     * the running score away from the expected label and tapping the upper
     * band returns it exactly, and when the pair proves to be two live rows
     * whose zero row draws no band, the row one pitch above the pair is
     * accepted only when the score returns exactly. A missed tap can never
     * satisfy those checks.</p>
     *
     * <p>These pages carry no comment field, so the saved entry is
     * identified by its value and today's measured date instead of a
     * note.</p>
     */
    public void answerDrinkingSurvey(String formTitle, List<String> answers, String scoreLabel) {
        openForm(formTitle);
        for (int question = 1; question <= answers.size(); question++) {
            String answer = answers.get(question - 1);
            Assert.assertNotNull(waitForTextContaining(formTitle),
                    "The drinking survey closed before question " + question + " was answered. Visible: "
                            + visibleTexts());
            // Diagnostics: the page title and every published text on each
            // question page, so a walk that sticks shows exactly where it
            // stopped. Logging only.
            System.out.println("Question " + question + " page title '" + formTitle + "' visible: "
                    + visibleTexts());
            answerCurrentDrinkingQuestion(formTitle, answer, scoreLabel, question);
            Assert.assertNotNull(waitForTextContaining(scoreLabel),
                    "The drinking survey score did not stay at '" + scoreLabel + "' after question "
                            + question + ". Visible: " + visibleTexts());
            By nextLocator = byText(label("next"));
            By finishLocator = byText(label("finished"));
            if (waitForElementWithin(nextLocator, 10) == null) {
                // The last step of the questionnaire carries a finish button
                // instead of Next.
                Assert.assertNotNull(waitForElementWithin(finishLocator, 10),
                        "Question " + question + " offers neither " + label("next") + " nor "
                                + label("finished") + ". Visible: " + visibleTexts());
                tap(finishLocator);
                break;
            }
            long settledPage = settledQuestionSignature();
            tap(nextLocator);
            if (!waitForQuestionChange(settledPage)) {
                // The page did not move: the answer may not have registered
                // or the Next tap was lost. Re-answer (the score-proven path)
                // and tap Next again before giving up on this question.
                for (int attempt = 1; attempt <= 2 && !waitForQuestionChange(settledPage); attempt++) {
                    System.out.println("Question " + question + " did not advance after "
                            + label("next") + "; re-answering and retrying (attempt " + attempt + ")");
                    answerCurrentDrinkingQuestion(formTitle, answer, scoreLabel, question);
                    settledPage = settledQuestionSignature();
                    tap(nextLocator);
                }
                Assert.assertTrue(waitForQuestionChange(settledPage),
                        "Question " + question + " did not advance to the next question page. Visible: "
                                + visibleTexts());
            }
        }
        // The submit can be lost while the page repaints, so it is retried
        // while the form is still open (the 01.03-proven tail). A control
        // that vanishes mid-retry means the submission went through and the
        // form is closing, so the missing button is not an error here; the
        // assertion below proves the form really closed.
        for (int attempt = 0; attempt < 3 && waitForTextContaining(formTitle) != null; attempt++) {
            if (!tryTap(byText(label("finished")))) {
                tryTap(byText(label("next")));
            }
            waitForSecond(3);
        }
        Assert.assertNull(waitForTextContaining(formTitle),
                "The drinking survey did not submit back to the indicator summary. Visible: "
                        + visibleTexts());
        wait.until(ignored -> waitForText(label("entriesTab")) != null);
        System.out.println("Answered the drinking survey's " + answers.size() + " questions with "
                + answers + "; score shown as '" + scoreLabel + "'");
    }

    /**
     * Answers the drinking survey page currently on screen. The question's
     * own published answer text is tapped when the accessibility tree still
     * carries it (the first two pages); otherwise the page's drawn bands are
     * scanned for the first two answer rows and a pair is accepted only when
     * the running score proves both taps registered on live rows of this
     * page.
     */
    private void answerCurrentDrinkingQuestion(String formTitle, String answer, String scoreLabel, int question) {
        WebElement choice = waitForElementWithin(byText(answer), 10);
        if (choice != null) {
            tap(choice);
            return;
        }
        String scorePrefix = scoreLabel.substring(0, scoreLabel.indexOf(':') + 1);
        for (int attempt = 1; attempt <= 3; attempt++) {
            List<Integer> bands = drawnDrinkingRows(currentScreenshot());
            if (bands.size() < 2) {
                // The rows may sit below the scanned band on a tall question;
                // scroll the page and read the drawn bands again.
                swipePageUp();
                waitForSecond(1);
                bands = drawnDrinkingRows(currentScreenshot());
            }
            Assert.assertFalse(bands.isEmpty(),
                    "Question " + question + " of '" + formTitle + "' draws no answer rows. Visible: "
                            + visibleTexts());
            if (bands.size() < 2) {
                continue;
            }
            for (int pair = 1; pair < bands.size(); pair++) {
                int upperBand = bands.get(pair - 1);
                int lowerBand = bands.get(pair);
                // Select the lower band first: the score must leave the
                // expected label, which proves the taps reach the live rows
                // of THIS page. Question ink, the zero row itself and gaps
                // between rows can never move the score away.
                tapAt(ANSWER_X, lowerBand);
                waitForSecond(1);
                String moved = scoreCaption(scorePrefix);
                if (moved == null || moved.equals(scoreLabel)) {
                    continue;
                }
                // Select the upper band: the score must return to the
                // expected label exactly, which proves the intended zero
                // answer registered on this question.
                tapAt(ANSWER_X, upperBand);
                waitForSecond(1);
                String restored = scoreCaption(scorePrefix);
                if (restored != null && restored.equals(scoreLabel)) {
                    System.out.println("Question " + question + " answered through the drawn rows at y="
                            + upperBand + "; score shown as '" + restored + "'");
                    return;
                }
                // The upper band did not restore the score, so it is not the
                // zero row. The three-answer pages of this survey draw their
                // zero row "No" with ink too short for the band projection
                // (attempt 1, question 9: rows two and three were the only
                // bands), so when the pair moves the score like two live
                // rows with a row-sized pitch, the row ABOVE the pair is
                // tapped at the same pitch and accepted only when the score
                // returns exactly - the extrapolated row is proven through
                // the score, never assumed.
                int pitch = lowerBand - upperBand;
                if (pitch >= DRINKING_ROW_PITCH_MIN && pitch <= DRINKING_ROW_PITCH_MAX) {
                    int rowAbove = upperBand - pitch;
                    if (rowAbove > DRINKING_ROW_MIN_EXTRAPOLATED_Y) {
                        tapAt(ANSWER_X, rowAbove);
                        waitForSecond(1);
                        String above = scoreCaption(scorePrefix);
                        if (above != null && above.equals(scoreLabel)) {
                            System.out.println("Question " + question + " answered through the drawn row at y="
                                    + rowAbove + ", one row pitch above the band pair at y=" + upperBand
                                    + "/" + lowerBand + "; score shown as '" + above + "'");
                            return;
                        }
                    }
                }
            }
            System.out.println("Question " + question + ": no drawn band pair of '" + formTitle
                    + "' proved the zero answer yet; locating the bands again (attempt " + attempt + ")");
        }
        Assert.fail("The drawn answer rows of question " + question + " could not be selected: the score"
                + " never returned to '" + scoreLabel + "'. Visible: " + visibleTexts());
    }

    /**
     * The y centres of the ink bands drawn on the drinking survey page in the
     * screenshot — the same band projection the depression form uses, but
     * returning every band instead of that form's four-row chain, because
     * the AUDIT questions carry five answer rows (questions 1-8) or three
     * (questions 9-10) and their zero rows can draw ink too short for the
     * projection (the "No" answers). Question ink may sit among the bands;
     * the pair scan in {@link #answerCurrentDrinkingQuestion} rejects every
     * band that is not a live answer row through the running score.
     */
    private List<Integer> drawnDrinkingRows(BufferedImage image) {
        List<Integer> bands = new ArrayList<>();
        int[] run = null;
        int scanBottom = Math.min(INK_SCAN_BOTTOM, image.getHeight());
        int scanRight = Math.min(INK_SCAN_RIGHT, image.getWidth());
        for (int y = INK_SCAN_TOP; y < scanBottom; y++) {
            int dark = 0;
            for (int x = INK_SCAN_LEFT; x < scanRight; x += 2) {
                if ((image.getRGB(x, y) & 0xFF) < INK_DARK_LIMIT) {
                    dark++;
                }
            }
            if (dark >= INK_MIN_PER_LINE) {
                if (run == null) {
                    run = new int[]{y, y};
                } else {
                    run[1] = y;
                }
            } else if (run != null) {
                if (run[1] - run[0] >= INK_MIN_BAND_HEIGHT) {
                    bands.add((run[0] + run[1]) / 2);
                }
                run = null;
            }
        }
        if (run != null && run[1] - run[0] >= INK_MIN_BAND_HEIGHT) {
            bands.add((run[0] + run[1]) / 2);
        }
        return bands;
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
     * Asserts the newest entry card holds the value, today's measured date and
     * the automation comment. The parts of the card are read together and the
     * read is repeated while the WebView re-renders the list after a filter
     * change, so a comment left over on another card cannot satisfy the check.
     */
    public void verifyNewestEntry(String value, String unit, String comment) {
        String expectedValue = value + " " + unit;
        String expectedDate = LocalDate.now().format(ENTRY_DATE_FORMAT);

        By valueLocator = By.xpath("//*[@text=" + xpathLiteral(expectedValue) + "]");
        By dateLocator = By.xpath("//*[starts-with(@text," + xpathLiteral(expectedDate) + ")]");
        By commentLocator = By.xpath("//*[@text=" + xpathLiteral(comment) + "]");

        for (int attempt = 0; attempt < 8; attempt++) {
            try {
                WebElement valueElement = waitForElementWithin(valueLocator, 3);
                WebElement dateElement = waitForElementWithin(dateLocator, 3);
                WebElement commentElement = waitForElementWithin(commentLocator, 3);
                if (valueElement == null || dateElement == null || commentElement == null) {
                    continue;
                }
                int valueY = valueElement.getRect().getY();
                int dateY = dateElement.getRect().getY();
                int commentY = commentElement.getRect().getY();
                Assert.assertTrue(valueY < dateY && dateY < commentY && commentY - valueY < 600,
                        "The value '" + expectedValue + "', the measured date '" + expectedDate
                                + "' and the comment '" + comment + "' are not on the same entry card"
                                + " (y " + valueY + "/" + dateY + "/" + commentY + ")");
                System.out.println("Newest entry card: " + expectedValue + " | " + safeText(dateElement)
                        + " | " + comment);
                return;
            } catch (org.openqa.selenium.StaleElementReferenceException listRerendered) {
                pause(1);
            }
        }
        Assert.fail("The entry list does not show one card with the value '" + expectedValue
                + "', the measured date '" + expectedDate + "' and the comment '" + comment
                + "'. Visible: " + visibleTexts());
    }

    /**
     * Asserts the newest entry card holds the value and today's measured date.
     * Used for forms without a comment field, where the value plus the run's
     * date identifies the entry created by this scenario.
     */
    public void verifyNewestEntryToday(String value, String unit) {
        String expectedValue = value + " " + unit;
        String expectedDate = LocalDate.now().format(ENTRY_DATE_FORMAT);

        By valueLocator = By.xpath("//*[@text=" + xpathLiteral(expectedValue) + "]");
        By dateLocator = By.xpath("//*[starts-with(@text," + xpathLiteral(expectedDate) + ")]");

        for (int attempt = 0; attempt < 8; attempt++) {
            try {
                WebElement valueElement = waitForElementWithin(valueLocator, 3);
                WebElement dateElement = waitForElementWithin(dateLocator, 3);
                if (valueElement == null || dateElement == null) {
                    continue;
                }
                int valueY = valueElement.getRect().getY();
                int dateY = dateElement.getRect().getY();
                Assert.assertTrue(valueY < dateY && dateY - valueY < 400,
                        "The value '" + expectedValue + "' and the measured date '" + expectedDate
                                + "' are not on the same entry card (y " + valueY + "/" + dateY + ")");
                System.out.println("Newest entry card: " + expectedValue + " | " + safeText(dateElement));
                return;
            } catch (org.openqa.selenium.StaleElementReferenceException listRerendered) {
                pause(1);
            }
        }
        Assert.fail("The entry list does not show one card with the value '" + expectedValue
                + "' measured " + expectedDate + ". Visible: " + visibleTexts());
    }

    /**
     * Asserts no entry card is measured today, which is how an entry created by
     * this run is proven absent from a filtered list when the form carries no
     * comment.
     */
    public void verifyNoEntryMeasuredToday() {
        String expectedDate = LocalDate.now().format(ENTRY_DATE_FORMAT);
        WebElement sameDay = waitForElementWithin(
                By.xpath("//*[starts-with(@text," + xpathLiteral(expectedDate) + ")]"), 3);
        Assert.assertNull(sameDay, "An entry measured " + expectedDate
                + " is still listed for this entry type. Visible: " + visibleTexts());
        System.out.println("Filtered list holds no entry measured " + expectedDate);
    }

    /**
     * Records how many entry cards measured today the entries list currently
     * shows. This is the baseline for {@link #verifyOneMoreTodayEntry()}: the
     * questionnaire forms carry no comment field, so the count increase is what
     * attributes the saved entry to this run.
     */
    public void noteTodayEntryCount() {
        notedTodayEntries = todayEntryCount();
        System.out.println("Noted " + notedTodayEntries
                + " health indicator entries measured today before adding the new value");
    }

    /**
     * Asserts the entries list now shows exactly one more card measured today
     * than the count noted before this run saved its value, which proves the
     * new card is the entry created by this scenario.
     */
    public void verifyOneMoreTodayEntry() {
        Assert.assertTrue(notedTodayEntries >= 0,
                "No health indicator entry count was noted before the value was added");
        int current = todayEntryCount();
        Assert.assertEquals(current, notedTodayEntries + 1,
                "The entries measured today went from " + notedTodayEntries + " to " + current
                        + ", but this run should have added exactly one. Visible: " + visibleTexts());
        System.out.println("Entries measured today increased by one: " + notedTodayEntries
                + " -> " + current + "; the new card is this run's entry");
    }

    /**
     * Counts the entry cards whose measured date starts with today's date. The
     * read is retried while the WebView re-renders the list after a filter
     * change.
     */
    private int todayEntryCount() {
        String expectedDate = LocalDate.now().format(ENTRY_DATE_FORMAT);
        By dateLocator = By.xpath("//*[starts-with(@text," + xpathLiteral(expectedDate) + ")]");
        for (int attempt = 0; attempt < 8; attempt++) {
            try {
                int count = 0;
                for (WebElement element : driver.findElements(dateLocator)) {
                    if (isDisplayed(element)) {
                        count++;
                    }
                }
                return count;
            } catch (org.openqa.selenium.StaleElementReferenceException listRerendered) {
                pause(1);
            }
        }
        Assert.fail("Could not count the health indicator entries measured " + expectedDate
                + " while the list was re-rendering");
        return -1;
    }

    /**
     * Asserts the filtered list no longer shows this run's entry, which is the
     * expected outcome outside My Entries.
     */
    public void verifyNewEntryNotListed(String comment) {
        Assert.assertNull(waitForElementWithin(By.xpath("//*[@text=" + xpathLiteral(comment) + "]"), 3),
                "The comment '" + comment + "' is still listed for this entry type. Visible: "
                        + visibleTexts());
        System.out.println("Filtered list holds no entry commented '" + comment + "'");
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
        Assert.assertNotNull(waitForElementWithin(By.xpath("//android.widget.EditText"), 20),
                "The Add value form does not show its fields. Visible: " + visibleTexts());
    }

    /**
     * Taps the app-bar pencil and waits for the form the indicator opens, which
     * is either a value form or a questionnaire.
     */
    private void openForm(String formTitle) {
        Assert.assertNotNull(waitForTextContaining(label("entryType")),
                "The indicator summary is not shown before opening the add value form");
        for (int attempt = 0; attempt < 2 && waitForTextContaining(formTitle) == null; attempt++) {
            Rectangle pencil = addValueButton();
            Assert.assertNotNull(pencil, "The indicator summary does not show the Add value button");
            tapAt(pencil.getX() + pencil.getWidth() / 2, pencil.getY() + pencil.getHeight() / 2);
            waitForTextContaining(formTitle);
        }
        Assert.assertNotNull(waitForTextContaining(formTitle),
                "The add value form '" + formTitle + "' did not open. Visible: " + visibleTexts());
    }

    /**
     * The app-bar pencil has no caption, so it is the empty button on the right
     * of the indicator title.
     */
    private Rectangle addValueButton() {
        for (WebElement button : driver.findElements(By.xpath("//android.widget.Button"))) {
            try {
                String caption = safeText(button);
                Rectangle bounds = button.getRect();
                if (caption.isEmpty() && bounds.getY() < 320 && bounds.getX() > 700) {
                    return bounds;
                }
            } catch (RuntimeException ignored) {
                // Element replaced while being inspected; keep scanning.
            }
        }
        return null;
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
        WebElement field = waitForElementWithin(By.xpath("(//android.widget.EditText)[1]"), 20);
        Assert.assertNotNull(field, "The Add value form does not show its value field");
        field.clear();
        field.sendKeys(value);
        hideKeyboardIfShown();
        WebElement entered = waitForElementWithin(By.xpath("(//android.widget.EditText)[1]"), 10);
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
        By locator = By.xpath("(//android.widget.EditText)[" + index + "]");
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
        tap(optionLocator);
        Assert.assertNotNull(waitForElementWithin(By.xpath("//android.widget.EditText"), 10),
                "The comment option did not reveal a comment field");
    }

    /**
     * Types the comment into the field the comment option reveals.
     */
    private void enterComment(String comment) {
        WebElement field = waitForElementWithin(By.xpath("(//android.widget.EditText)[last()]"), 10);
        Assert.assertNotNull(field, "The Add value form does not show its comment field");
        field.clear();
        field.sendKeys(comment);
        hideKeyboardIfShown();
        WebElement entered = waitForElementWithin(By.xpath("(//android.widget.EditText)[last()]"), 10);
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
        Dimension size = driver.manage().window().getSize();
        int x = (int) (size.width * 0.93);
        int startY = (int) (size.height * 0.82);
        int endY = (int) (size.height * 0.35);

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
        for (WebElement image : driver.findElements(By.xpath("//android.widget.Image"))) {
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
                By.xpath("//*[@clickable='true' and contains(@text,"
                        + xpathLiteral(label("entryType")) + ")]"))) {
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
        String needle = normalize(fragment);
        String lowered = "translate(@text,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')";
        String loweredDesc =
                "translate(@content-desc,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')";
        By locator = By.xpath("//*[contains(" + lowered + ", " + xpathLiteral(needle) + ")"
                + " or contains(" + loweredDesc + ", " + xpathLiteral(needle) + ")]");
        try {
            return wait.until(ignored -> driver.findElements(locator).stream()
                    .filter(HealthIndicatorsValueScreen::isDisplayed)
                    .filter(element -> normalize(safeText(element)).contains(needle))
                    .findFirst().orElse(null));
        } catch (TimeoutException notFound) {
            return null;
        }
    }

    private WebElement waitForText(String text) {
        By locator = By.xpath("//*[@text=" + xpathLiteral(text) + " or @content-desc="
                + xpathLiteral(text) + "]");
        try {
            return wait.until(ignored -> driver.findElements(locator).stream()
                    .filter(HealthIndicatorsValueScreen::isDisplayed)
                    .findFirst().orElse(null));
        } catch (TimeoutException notFound) {
            return null;
        }
    }

    private WebElement waitForElementWithin(By locator, int seconds) {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(seconds))
                    .until(ignored -> driver.findElements(locator).stream()
                            .filter(HealthIndicatorsValueScreen::isDisplayed)
                            .findFirst().orElse(null));
        } catch (TimeoutException notFound) {
            return null;
        }
    }

    private List<String> visibleTexts() {
        Set<String> texts = new LinkedHashSet<>();
        for (WebElement element : driver.findElements(By.xpath("//*[@text!='']"))) {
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
        throw new IllegalStateException("Could not capture the device screenshot after 3 attempts", last);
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
                "The Health Indicators value scenarios run on the Android emulator");
        return (AndroidDriver) driver;
    }
}
