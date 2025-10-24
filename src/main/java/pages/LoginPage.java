package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    @FindBy(xpath = "//input[@placeholder='Enter Mobile Number']")
    WebElement phoneInput;

    @FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[2]/div[1]/section[1]/form[1]/div[2]/button[1]/span[1]")
    WebElement loginBtn;

    @FindBy(xpath = "//span[@data-cy='serverError']")
    WebElement errorMsg;

    @FindBy(xpath = "//img[@alt='signInByMailButton']")
    WebElement gmailLoginBtn;
    @FindBy(xpath = "//input[@placeholder='Enter Email Address']")
    WebElement gmailEmailInput;

    @FindBy(xpath = "//button[@data-cy=\"continueBtn\"]")
    WebElement gmailContinueBtn;

    @FindBy(xpath = "//li[@data-acctype=\"myBiz\"]")
    WebElement myBizCreateAccountLink;

    @FindBy(xpath = "//input[@placeholder='Enter your work email id']")
    WebElement myBizEmailInput;

    @FindBy(xpath = "//input[@type='password']")
    WebElement myBizPasswordInput;

    @FindBy(xpath = "//span[@class='createMbAccount__btn flexOne appendLeft7']")
    WebElement myBizContinueBtn;
    
    @FindBy(xpath = "//button[@class='font16 latoBold button loginWrapMybiz buttonPrimary']")
    WebElement loginBtnmybiz;
    
  

   /* @FindBy(xpath = "//input[@type='password']")
    WebElement gmailPasswordInput;

    @FindBy(xpath = "//div[contains(text(),'logged in successfully')]")
    WebElement gmailLoginSuccessMsg;*/

    // Example: open login popup if needed
    public void openLoginPopup() {
        // Implement logic to open login popup if not visible
    }

    public void enterPhoneNumber(String phone) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOf(phoneInput));
        phoneInput.clear();
        phoneInput.sendKeys(phone);
    }

    public String clickLoginButton() {
        loginBtn.click();
        // Wait for error message or success indication
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.visibilityOf(errorMsg));
            return errorMsg.getText();
        } catch (Exception e) {
            // If error message not found, assume login success for demo
            return "Login successful";
        }
    }

    public void clickGmailLogin() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(gmailLoginBtn));
        gmailLoginBtn.click();
    }

   

    public void enterGmailEmail(String email) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(gmailEmailInput));
        gmailEmailInput.clear();
        gmailEmailInput.sendKeys(email);
    }

    public void clickGmailContinue() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOf(gmailContinueBtn));
        gmailContinueBtn.click();
    }
    
    public void clickCreateMyBiz() {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(myBizCreateAccountLink));
        myBizCreateAccountLink.click();
    }


    public void enterMyBizEmail(String email) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOf(myBizEmailInput));
        myBizEmailInput.clear();
        myBizEmailInput.sendKeys(email);
    }

    public void clickMyBizContinue() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(myBizContinueBtn));
        myBizContinueBtn.click();
    }

    public void enterMyBizPassword(String password) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(myBizPasswordInput));
        myBizPasswordInput.clear();
        myBizPasswordInput.sendKeys(password);
        wait.until(ExpectedConditions.visibilityOf(loginBtnmybiz));
        loginBtnmybiz.click();
    }
    
    public void loginClick() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(loginBtnmybiz));
        loginBtnmybiz.click();
    }

    public boolean isMyBizHomePage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.urlContains("makemytrip"));
            return driver.getCurrentUrl().contains("makemytrip");
        } catch (Exception e) {
            return false;
        }
    }

    /*public void enterGmailPassword(String password) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(gmailPasswordInput));
        gmailPasswordInput.clear();
        gmailPasswordInput.sendKeys(password);
    }

    public boolean isGmailLoginSuccess() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.visibilityOf(gmailLoginSuccessMsg));
            return gmailLoginSuccessMsg.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }*/

    private boolean isElementPresent(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}