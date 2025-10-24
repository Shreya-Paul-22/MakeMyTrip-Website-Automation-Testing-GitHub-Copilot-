package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HotelBookingPage {
     WebDriver driver;

    // Locators
     By hotelsTab = By.xpath("//span[text()='Hotels']");
     By destinationInput = By.id("city") ;
     By checkInDateInput = By.id("checkin") ;
     By checkOutDateInput = By.id("checkout") ;
     By priceFilterMin = By.id("minPrice") ; // Example locator, update as per actual DOM
     By priceFilterMax = By.id("maxPrice") ; // Example locator, update as per actual DOM
     By searchButton = By.xpath("//button[text()='Search Hotels']");
     By hotelName = By.cssSelector(".hotelCardListing .hotelName"); // Example locator

    public HotelBookingPage(WebDriver driver) {
        this.driver = driver;
    }

    public void selectHotelsTab() {
        driver.findElement(hotelsTab).click();
    }

    public void enterDestination(String destination) {
        driver.findElement(destinationInput).sendKeys(destination);
    }

    public void enterCheckInDate(String checkIn) {
        driver.findElement(checkInDateInput).sendKeys(checkIn);
    }

    public void enterCheckOutDate(String checkOut) {
        driver.findElement(checkOutDateInput).sendKeys(checkOut);
    }

    public void setPriceRange(String min, String max) {
        driver.findElement(priceFilterMin).clear();
        driver.findElement(priceFilterMin).sendKeys(min);
        driver.findElement(priceFilterMax).clear();
        driver.findElement(priceFilterMax).sendKeys(max);
    }

    public void clickSearchButton() {
        driver.findElement(searchButton).click();
    }

    public void selectHotel() {
        driver.findElement(hotelName).click();
    }

    public String getHotelName() {
        return driver.findElement(hotelName).getText();
    }
}
