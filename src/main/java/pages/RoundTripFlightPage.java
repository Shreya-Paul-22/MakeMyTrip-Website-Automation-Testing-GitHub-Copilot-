package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class RoundTripFlightPage {
    WebDriver driver;
    WebDriverWait wait;

    public RoundTripFlightPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

  //span[@class='commonModal__close']
  
    @FindBy(xpath = "//span[@class=\"mybizLoginClose\"]")
    WebElement crossCloseButton1;
    @FindBy(xpath = "//span[@class=\"mbizUse__close\"]")
    WebElement crossCloseButton;
    
    @FindBy(xpath = "//span[@data-cy=\"item-wrapper\"]")
    WebElement flightClick;

    @FindBy(id = "fromCity")
    WebElement fromCityInput;

    @FindBy(xpath = "//input[@placeholder='From']")
    WebElement fromInputBox;

    @FindBy(id = "toCity")
    WebElement toCityInput;

    @FindBy(xpath = "//input[@placeholder='To']")
    WebElement toInputBox;

    @FindBy(xpath = "//div[@aria-label and contains(@aria-label,'Departure')]//p")
    WebElement departureDateInput;

    @FindBy(xpath = "//div[@aria-label and contains(@aria-label,'Return')]//p")
    WebElement returnDateInput;

    @FindBy(xpath = "//span[text()='Non Stop']")
    WebElement nonStopFilter;

    @FindBy(xpath = "//a[@class=\"primaryBtn font24 latoBold widgetSearchBtn \"]")
    WebElement searchFlightsBtn;

    @FindBy(xpath = "//div[contains(@class,'listingCard')]//button[contains(text(),'Book Now') or contains(text(),'View Prices')]")
    WebElement selectFlightBtn;

    @FindBy(xpath = "//span[contains(@class,'airlineName')]" )
    WebElement flightName;

    @FindBy(xpath = "//span[contains(text(),'From') or contains(text(),'To')]/following-sibling::span[contains(@class,'error')]" )
    WebElement validationErrorMsg;
    
    public void cutCloseButton() {
    	wait.until(ExpectedConditions.elementToBeClickable(crossCloseButton1)).click();
        wait.until(ExpectedConditions.elementToBeClickable(crossCloseButton)).click();
    }

    public void selectRoundTrip() {
        wait.until(ExpectedConditions.elementToBeClickable(flightClick)).click();
    }

    public void enterSourceDestinationDates(String source, String destination, String departDate, String returnDate) {
        wait.until(ExpectedConditions.elementToBeClickable(fromCityInput)).click();
        fromInputBox.clear();
        fromInputBox.sendKeys(source);
        wait.until(ExpectedConditions.elementToBeClickable(toCityInput)).click();
        toInputBox.clear();
        toInputBox.sendKeys(destination);
        // Select departure and return dates (date picker logic may need to be enhanced)
        departureDateInput.click(); // You may need to select the date from the calendar
        returnDateInput.click();    // You may need to select the date from the calendar
    }

    public void applyNonStopFilter() {
        wait.until(ExpectedConditions.elementToBeClickable(nonStopFilter)).click();
    }

    public void clickSearchFlights() {
        wait.until(ExpectedConditions.elementToBeClickable(searchFlightsBtn)).click();
    }

    public void selectFlight() {
        wait.until(ExpectedConditions.elementToBeClickable(selectFlightBtn)).click();
    }

    public String getFlightName() {
        return wait.until(ExpectedConditions.visibilityOf(flightName)).getText();
    }

    public String getValidationErrorMsg() {
        return wait.until(ExpectedConditions.visibilityOf(validationErrorMsg)).getText();
    }
}
