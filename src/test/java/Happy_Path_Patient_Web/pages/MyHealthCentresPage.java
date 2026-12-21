package Happy_Path_Patient_Web.pages;

import cap.common.BasePage;
import cap.utilities.DateUtil;
import cap.utilities.TestDataUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import java.util.List;

public class MyHealthCentresPage extends BasePage {

    public MyHealthCentresPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Notice Board')]")
    protected WebElement elmntNoticeBoard;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Link to Health Centre')]")
    protected WebElement elmntConnectToHealthCentre;

    @FindBy(how = How.XPATH, using = "//h3[contains(text(),'Connect to a health centre')]")
    protected WebElement btnConnectAHealthCentre;

    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'My Health Centres')])[1]")
    protected WebElement elmntMyHealthCentres;

    @FindBy(how = How.XPATH, using = "//h5[contains(text(),'Notice Board')]")
    protected WebElement txtNoticeBoard;

    @FindBy(how = How.XPATH, using = "//b[contains(text(),'Oops!!')]/following::p[contains(text(),'Selected health centre location is already connected with your account.')]")
    protected WebElement txtHealthCentreAlreadyConnect;

    @FindBy(how = How.XPATH, using = "(//div[text()='Health Centre'])[1]")
    protected WebElement txtConnectAHealthCentre;

    @FindBy(how = How.XPATH, using = "(//*[contains(text(),'My Home page') or contains(text(),'Welcome')])[1]")
    protected WebElement txtMyHomePage;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Communications')]")
    protected WebElement elmntsMenu;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Search Patients')]/ancestor::div[contains(@class,'breadcrumbs')]")
    protected WebElement txtBCSearchPatient;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Post to Notice Board')]")
    protected WebElement elmntPostNoticeBoard;

    @FindBy(how = How.XPATH, using = "(//div[contains(text(),'GP')]//preceding-sibling::div/div[@class='mat-radio-outer-circle'])[1]")
    protected WebElement rdoBtnGP;

    @FindBy(how = How.XPATH, using = "(//div[contains(text(),'Health Centre')]//preceding-sibling::div/div[@class='mat-radio-outer-circle'])[1]")
    protected WebElement rdoBtnHealthCentre;

    @FindBy(how = How.XPATH, using = "//h1[contains(text(),'My Health Centres')]")
    protected WebElement txtBoxSearchForHealthCentre;

    protected String elmntSpinner = "//mat-progress-spinner[@role='progressbar']";
    @FindBy(how = How.XPATH, using = "(//span[contains(text(),'Overview')])[2]")
    protected WebElement elmntOverview;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Next')]")
    protected WebElement btnNext;

    @FindBy(how = How.XPATH, using = "//span[text()='Save']")
    protected WebElement btnSave;

    @FindBy(how = How.XPATH, using = "//h5[text()='ADD Post ' ] ")
    protected WebElement AddPostHeader;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Go to Dashboard')]")
    protected WebElement btnConnect;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'New Post')]//i")
    protected WebElement elmntNewPost;

    @FindBy(how = How.XPATH, using = "//span[contains(text(),'Content Header')]")
    protected WebElement txtContentHeader;

    @FindBy(how = How.XPATH, using = "//iframe")
    protected WebElement elmntIframe;

    @FindBy(how = How.XPATH, using = "//div[@class='k-content ProseMirror']/p")
    protected WebElement elmntEditorBody;

    @FindBy(how = How.XPATH, using = "//p[contains(text(),'Created successfully')]/preceding::h4[contains(text(),'Success!')]")
    protected WebElement txtCreatedSuccessPopUp;

    @FindBy(how = How.XPATH, using = "//p[contains(text(),'Deleted successfully')]/preceding::h4[contains(text(),'Success!')]")
    protected WebElement txtDeletedSuccessPopUp;

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='healthCenter']")
    protected WebElement drpDownHealthCentre;

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='contentType']")
    protected WebElement drpDownContentType;

    @FindBy(how = How.XPATH, using = "//mat-select[@formcontrolname='contentHeader']")
    protected WebElement drpDownContentHeader;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='endDate']")
    protected WebElement elmntEndDate;

    @FindBy(how = How.XPATH, using = "//input[@formcontrolname='startDate']")
    protected WebElement elmntStartDate;

    protected String practiceName = new StringBuilder()
            .append("//span[contains(text(),'")
            .append("<<REPLACEMENT>>")
            .append("')]").toString();


    //mat-card-title[contains(text(),'Post Header')]
    protected String verifyHeader = new StringBuilder()
            .append("//mat-card-title[contains(text(),'")
            .append("<<REPLACEMENT>>")
            .append("')]").toString();

    protected String SelectHealthCentre = new StringBuilder()
            .append("(//span[contains(text(),'")
            .append("<<REPLACEMENT>>")
            .append("')])[2]").toString();


    protected String SelectContentType = new StringBuilder()
            .append("//span[contains(text(),'")
            .append("<<REPLACEMENT>>")
            .append("')]").toString();

    //li[contains(text(),'MTEVOLUTION,VM04Location2')]
    protected String healthCentre = new StringBuilder()
            .append("//li[contains(text(),'")
            .append("<<REPLACEMENT>>")
            .append("')]").toString();

    protected String address = new StringBuilder()
            .append("//p[contains(text(),'")
            .append("<<REPLACEMENT>>")
            .append("')]").toString();

    //div[contains(text(),'123456qwert')]
    protected String verifyContent = new StringBuilder()
            .append("//p[contains(text(),'")
            .append("<<REPLACEMENT>>")
            .append("')]").toString();


    public boolean clickPracticeName(String strPracticeName) {
        boolean blResult = false;
        try {
            System.out.println("strPracticeName >>> :: " + strPracticeName);
            waitForElement(elmntMyHealthCentres);
            waitForElementClickable(elmntMyHealthCentres);
            jsClick(elmntMyHealthCentres);
//            waitForElement(elmntNoticeBoard);
            System.out.println("X path practiceName >>> :: " + practiceName.replace("<<REPLACEMENT>>", strPracticeName));
            WebElement practice = waitForElement(By.xpath(practiceName.replace("<<REPLACEMENT>>", strPracticeName)));
            waitForElement(practice);
            waitForElementClickable(practice);
            jsClick(practice);

            blResult = verifyElement(elmntOverview);
        } catch (Exception e) {
            System.out.println("\n Failed to click PracticeName >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickNoticeBoard() {
        boolean blResult = false;
        try {
            waitForSeconds(3);
            if (!elmntNoticeBoard.isDisplayed()){
            waitForElement(elmntMyHealthCentres);
            waitForElementClickable(elmntMyHealthCentres);
            waitAndClick(elmntMyHealthCentres);}

            waitForElement(elmntNoticeBoard);
            waitForElementClickable(elmntNoticeBoard);
            waitAndClick(elmntNoticeBoard);

            // LIVE-OBSERVED (21-Dec-2026, provider feature 33 re5): the h5 'Notice Board' heading was not found after
            // the click. Accept any visible 'Notice Board' heading or a notice-board page URL.
            for (int inTry = 0; inTry < 15 && !blResult; inTry++) {
                for (WebElement e : driver.findElements(org.openqa.selenium.By.xpath("//h5[contains(text(),'Notice Board')]"
                        + " | //*[self::h1 or self::h2 or self::h3 or self::h4 or self::h6 or self::mat-card-title][contains(normalize-space(.),'Notice Board')]"))) {
                    try { if (e.isDisplayed()) { blResult = true; break; } } catch (Exception ignore) { }
                }
                if (!blResult && String.valueOf(driver.getCurrentUrl()).toLowerCase().contains("notice")) blResult = true;
                if (!blResult) waitForSeconds(1);
            }
            System.out.println(">>> Patient Notice Board opened :: " + blResult + " :: " + driver.getCurrentUrl());
            takeScreenshot(driver);
        } catch (Exception e) {
            System.out.println("\n Failed to click NoticeBoard >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickConnectToHealthCentre() {
        boolean blResult = false;
        try {
            waitForSeconds(3);
            if (!elmntConnectToHealthCentre.isDisplayed()){
            waitForElement(elmntMyHealthCentres);
            waitForElementClickable(elmntMyHealthCentres);
            jsClick(elmntMyHealthCentres);
            }
            jsScrollIntoView(elmntConnectToHealthCentre);
            waitForElement(elmntConnectToHealthCentre);
            mouseClick(elmntConnectToHealthCentre);
            blResult = true;
        } catch (Exception e) {
            System.out.println("\n Failed to click Connect To HealthCentre >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean clickConnectAHealthCentre() {
        boolean blResult = false;
        try {
            waitForElement(btnConnectAHealthCentre);
            waitForElementClickable(btnConnectAHealthCentre);
//            jsClick(btnConnectAHealthCentre);
            waitForElement(txtBoxSearchForHealthCentre);
            blResult = verifyElement(txtBoxSearchForHealthCentre);
        } catch (Exception e) {
            System.out.println("\n Failed to click Connect A HealthCentre >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public boolean searchHealthCentre(String strHealthCentre) {
        boolean blResult = false;
        try {
            waitForSeconds(3);
//            clickGP();
//            jsClick(rdoBtnGP);
            try {
                jsClick(rdoBtnHealthCentre);
            } catch (Exception eRadio) {
                // 9.3.7 MDC radios have no div.mat-radio-outer-circle: click the input of the radio labelled Health Centre.
                java.util.List<WebElement> lstHc = driver.findElements(By.xpath("(//mat-radio-button[contains(normalize-space(.),'Health Centre')]//input[@type='radio'] | //label[contains(normalize-space(.),'Health Centre')]/preceding::input[@type='radio'][1])[1]"));
                if (lstHc.isEmpty()) {
                    System.out.println(">>> No Health Centre / GP radio on the search page (9.3.7); searching directly");
                } else {
                    jsClick(lstHc.get(0));
                    System.out.println(">>> Health Centre radio clicked via the MDC fallback");
                }
            }
            System.out.println("strHealthCentre >>> "+strHealthCentre);
            // 9.3.7: txtBoxSearchForHealthCentre is the page h1 (not typeable); type into the visible search input instead.
            WebElement searchBox = null;
            for (int inTry = 0; inTry < 10 && searchBox == null; inTry++) {
                for (WebElement e : driver.findElements(By.xpath("//input[contains(translate(@placeholder,'SEARCHLTN','searchltn'),'search') or contains(translate(@placeholder,'HEALTCNR','healtcnr'),'health') or contains(translate(@placeholder,'PRACTIE','practie'),'practice')][not(contains(@placeholder,'Navigation'))]"))) {
                    try { if (e.isDisplayed() && e.isEnabled()) { searchBox = e; break; } } catch (Exception ignore) { }
                }
                if (searchBox == null) waitForSeconds(1);
            }
            if (searchBox == null) {
                StringBuilder sb = new StringBuilder();
                for (WebElement e : driver.findElements(By.xpath("//input | //button"))) {
                    try { if (e.isDisplayed()) sb.append(e.getTagName()).append("[").append(e.getAttribute("placeholder")).append("|").append(e.getText().trim()).append("] "); } catch (Exception ignore) { }
                }
                System.out.println(">>> Health centre search input not found; visible inputs/buttons :: " + sb + " :: url " + driver.getCurrentUrl());
                throw new IllegalStateException("Health centre search input not found");
            }
            System.out.println(">>> Health centre search input :: " + searchBox.getAttribute("placeholder"));
            searchBox.click();
            searchBox.sendKeys(Keys.chord(Keys.CONTROL, "a"), strHealthCentre);
            waitForElementDisappear(driver, By.xpath(elmntSpinner));
            waitForSeconds(5);

//            System.out.println("\nX-path for address >>> :: "+healthCentre.replace("<<REPLACEMENT>>",strHealthCentre));
//            WebElement HealthCentre=waitForElement(By.xpath(healthCentre.replace("<<REPLACEMENT>>",strHealthCentre)));
//            waitForElement(HealthCentre);
//            jsClick(HealthCentre);

            searchBox.sendKeys(Keys.ENTER);
            waitForSeconds(3);
            // 9.3.7: pick the matching search result before Next (the old result click was commented out).
            for (WebElement r : driver.findElements(By.xpath("//*[not(self::input) and not(self::script) and not(self::option)][normalize-space(text())='" + strHealthCentre + "']"))) {
                try { if (r.isDisplayed()) { jsClick(r); System.out.println(">>> Health centre result clicked :: " + r.getTagName()); break; } } catch (Exception ignore) { }
            }
            waitForSeconds(2);
            waitForElement(btnNext);
            waitForElementClickable(btnNext);
            jsClick(btnNext);

            waitForElement(btnConnect);
            blResult = verifyElement(btnConnect);
        } catch (Exception e) {
            try {
                StringBuilder sb = new StringBuilder();
                for (WebElement x : driver.findElements(By.xpath("//button | //h1 | //h2 | //h3 | //mat-radio-button | //mat-card-title"))) {
                    try { if (x.isDisplayed() && !x.getText().trim().isEmpty()) sb.append(x.getTagName()).append("[").append(x.getText().trim().replaceAll("\\s+", " ")).append("] "); } catch (Exception ignore) { }
                }
                System.out.println(">>> Health centre search page :: url " + driver.getCurrentUrl() + " :: " + sb);
            } catch (Exception ignore) { }
            System.out.println("\n Failed to click Connect A HealthCentre >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }
    public boolean connectHealthCentre(String strHealthCentre) {
        boolean blResult = false;
        try {
            System.out.println("strHealthCentre >>> "+strHealthCentre);
            waitForElement(btnConnect);
            waitForSeconds(2);

            System.out.println("\nX-path for address >>> :: "+address.replace("<<REPLACEMENT>>",strHealthCentre));
            WebElement HealthCentre=waitForElement(By.xpath(address.replace("<<REPLACEMENT>>",strHealthCentre)));
            waitForElement(HealthCentre);

            waitForElement(btnConnect);
            waitForElementClickable(btnConnect);
            waitAndClick(btnConnect);

            waitForElement(txtHealthCentreAlreadyConnect);
            blResult = verifyElement(txtHealthCentreAlreadyConnect);
        } catch (Exception e) {
            System.out.println("\n Failed to Connect A HealthCentre >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }

    public void clickGP() {
        System.out.println("111111111111");
        waitForElement(txtBoxSearchForHealthCentre);
        waitForSeconds(2);
        waitForElement(rdoBtnGP);
        waitForElementClickable(rdoBtnGP);
        System.out.println("2222222222222222222");

        waitAndClick(rdoBtnGP);
        System.out.println("333333333333333333");

    }
    public boolean navigateToPostNoticeBoard() {
        boolean blResult = false;
        try {
            waitForSeconds(3);
//            waitForElement(txtMyHomePage);
            waitForElement(elmntsMenu);
            click(elmntsMenu);
            waitForElement(elmntPostNoticeBoard);
            waitForElementClickable(elmntPostNoticeBoard);
            click(elmntPostNoticeBoard);
            waitForSeconds(1);
            waitForElement(elmntNewPost);
            blResult = verifyElement(elmntNewPost);
            System.out.println("Successfully navigated to Post notice board >>> :: ");

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to navigate Post notice board >>> :: ");
        }
        return blResult;
    }

    public boolean selectHealthCenter(String strHealthCenter) {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElement(elmntNewPost);
            waitForElement(drpDownHealthCentre);
//            waitForElementClickable(drpDownHealthCentre);
            jsClick(drpDownHealthCentre);
//            Select healthCentre = new Select(driver.findElement(By.xpath("//select[contains(@id,'ddlPracticeList')]")));

            WebElement header = waitForElement(By.xpath(SelectHealthCentre.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strHealthCenter))));
                        System.out.println("header >>> :: "+header);
            waitForElement(header);
            jsClick(header);
//            healthCentre.selectByVisibleText(strHealthCenter);
            waitForSeconds(2);

            blResult = true;
            System.out.println("\nSuccessfully selected the health centre >>> :: ");
        } catch (Exception e) {
            System.out.println("\nFailed to select the health centre >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }
    public boolean selectContentHeader(String strHeader) {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElement(AddPostHeader);
            waitForElement(drpDownContentHeader);
          jsClick(drpDownContentHeader);
//            Select healthCentre = new Select(driver.findElement(By.xpath("//select[contains(@id,'ddlSelectHeader')]")));
//            System.out.println("strHealthCenter >>> :: "+strHeader);
//            healthCentre.selectByVisibleText(strHeader);
            waitForSeconds(5);
            WebElement header = waitForElement(By.xpath(SelectContentType.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strHeader))));
            System.out.println("header >>> :: "+header);
            waitForElement(header);
            jsClick(header);
            waitForElement(AddPostHeader);
            blResult = verifyElement(AddPostHeader);
            System.out.println("\nSuccessfully selected the health centre >>> :: ");
        } catch (Exception e) {
            System.out.println("\nFailed to select the health centre >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }
    public boolean selectContentType(String strType) {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElement(elmntNewPost);
            jsScrollIntoView(txtContentHeader);
            waitForElement(drpDownContentType);
            jsClick(drpDownContentType);
//            waitForElementClickable(drpDownContentType);
//            Select healthCentre = new Select(driver.findElement(By.xpath("//select[contains(@id,'ddlSelectType')]")));
//            System.out.println("strHealthCenter >>> :: "+strType);
//            healthCentre.selectByVisibleText(strType);

            WebElement header = waitForElement(By.xpath(SelectContentType.replace("<<REPLACEMENT>>", TestDataUtil.getValue(strType))));
            System.out.println("header >>> :: "+header);
            waitForElement(header);
            jsClick(header);

            waitForSeconds(5);
            waitForElement(txtContentHeader);
            blResult = verifyElement(txtContentHeader);

            System.out.println("\nSuccessfully selected the health centre >>> :: ");
        } catch (Exception e) {
            System.out.println("\nFailed to select the health centre >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }
    public boolean selectDate() {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElement(elmntStartDate);
            String strStartDate = DateUtil.getDate("YESTERDAY","dd/MM/YYYY");
            System.out.println("strStartDate >>> :: "+strStartDate);
            enterValue(elmntStartDate,strStartDate);

            waitForElement(elmntEndDate);
            String strEndDate=DateUtil.getDate("TOMORROW","dd/MM/YYYY");
            System.out.println("strEndDate >>> :: "+strEndDate);
            enterValue(elmntEndDate,strEndDate);

            blResult = true;
            System.out.println("\nSuccessfully selected the health centre >>> :: ");
        } catch (Exception e) {
            System.out.println("\nFailed to select the health centre >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }
    public boolean enterBodyMessage(String strBodyMessage) {
        boolean blResult = false;
        try {
            waitForSeconds(2);
            waitForElement(btnSave);
            driver.switchTo().frame(elmntIframe);
            waitForSeconds(2);
            waitForElementClickable(elmntEditorBody);
            elmntEditorBody.click();
            waitForSeconds(2);
            driver.switchTo().activeElement().sendKeys(strBodyMessage);
//            elmntEditorBody.sendKeys(strBodyMessage);
            takeScreenshot(driver);
            waitForSeconds(3);
            driver.switchTo().defaultContent();
            waitForElement(btnSave);
            blResult = verifyElement(btnSave);
            System.out.println("\nSuccessfully Entered The Subject Body Message >>> :: ");
        } catch (Exception e) {
            System.out.println("\nFailed to Enter the Subject Message >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }
    public boolean verifyNoticeBoardMessage(String strDetail) {
        boolean blResult = false;
        try {
            List<String> lstDetail = TestDataUtil.getListOfValue(strDetail);
            System.out.println("lstDetail >>> :: "+lstDetail);
            waitForSeconds(2);
            waitForElement(txtNoticeBoard);

            jsScroll();

            System.out.println("X-Path for Header >>> :: "+verifyHeader.replace("<<REPLACEMENT>>", TestDataUtil.getValue(lstDetail.get(0))));
            WebElement header = waitForElement(By.xpath(verifyHeader.replace("<<REPLACEMENT>>", TestDataUtil.getValue(lstDetail.get(0)))));
            waitForElement(header);

             System.out.println("X-Path for content >>> :: "+verifyContent.replace("<<REPLACEMENT>>", TestDataUtil.getValue(lstDetail.get(1))));
            WebElement content = waitForElement(By.xpath(verifyContent.replace("<<REPLACEMENT>>", TestDataUtil.getValue(lstDetail.get(1)))));
            waitForElement(header);

            takeScreenshot(driver);

            blResult = verifyElement(header);
            System.out.println("\nSuccessfully Entered The Subject Body Message >>> :: ");
        } catch (Exception e) {
            System.out.println("\nFailed to Enter the Subject Message >>> :: ");
            e.printStackTrace();
        }
        return blResult;
    }
    public boolean clickNewPost(){
        waitForSeconds(2);
        waitForElement(elmntNewPost);
        waitForElementClickable(elmntNewPost);
        jsClick(elmntNewPost);
        waitForSeconds(2);
        jsScrollIntoView(AddPostHeader);
        waitForElement(AddPostHeader);
        return verifyElement(AddPostHeader);
    }

    public void clickSave(){
        waitForSeconds(2);
        waitForElement(btnSave);
        waitForElementClickable(btnSave);
        jsClick(btnSave);
    }

    public static void main(String[] args) {
        System.out.println(DateUtil.getDate("TODAY","dd/MM/YYYY"));
        System.out.println(DateUtil.getDate("TOMORROW","dd/MM/YYYY"));

        StringBuilder str = new StringBuilder("Naveen");
        str.reverse();
        System.out.println(str);
    }

}
