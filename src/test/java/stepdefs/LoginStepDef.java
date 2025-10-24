package stepdefs;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import pages.LoginPage;
import pages.RoundTripFlightPage;
import pages.HotelBookingPage;
import utils.DriverFactory;
import static org.junit.Assert.*;

public class LoginStepDef {
    WebDriver driver = DriverFactory.getDriver();
    LoginPage loginPage = PageFactory.initElements(driver, LoginPage.class);
    RoundTripFlightPage flightPage;
    HotelBookingPage hotelBookingPage;
    String actualMessage;
    String actualFlightName;
    String actualValidationMsg;
    String actualHotelName;

    @Given("I am on the MakeMyTrip login page")
    public void i_am_on_the_login_page() {
        driver.get("https://www.makemytrip.com/");
        //loginPage.openLoginPopup();
    }

    @When("I enter phone number {string}")
    public void i_enter_phone_number(String phone) {
        loginPage.enterPhoneNumber(phone);
    }

    @When("I click on the login button")
    public void i_click_on_the_login_button() {
        actualMessage = loginPage.clickLoginButton();
    }

    @Then("I should see the message {string}")
    public void i_should_see_the_message(String expectedMessage) {
        assertEquals(expectedMessage, actualMessage);
    }

    @When("I click on the Gmail login option")
    public void i_click_on_the_gmail_login_option() {
        loginPage.clickGmailLogin();
    }

    /*@Then("I should be redirected to Gmail login")
    public void i_should_be_redirected_to_gmail_login() {
        assertTrue(loginPage.isGmailLoginPage());
    }*/

   

    @When("I enter Gmail email {string}")
    public void i_enter_gmail_email(String email) {
        loginPage.enterGmailEmail(email);
    }

    @When("I click on the Gmail continue button")
    public void i_click_on_the_gmail_continue_button() {
        loginPage.clickGmailContinue();
        DriverFactory.quitDriver(); // Close the browser after test
    }

    /*@When("I enter Gmail password {string}")
    public void i_enter_gmail_password(String password) {
        loginPage.enterGmailPassword(password);
    }

    @Then("I should see Gmail login success message")
    public void i_should_see_gmail_login_success_message() {
        assertTrue(loginPage.isGmailLoginSuccess());
    }*/
    @When("I click on the Create MyBiz Account link")
    public void i_click_on_the_create_mybiz_account_link() {
        loginPage.clickCreateMyBiz();
    }

    
    @When("I enter MyBiz email {string}")
    public void i_enter_mybiz_email(String email) {
        loginPage.enterMyBizEmail(email);
    }

    @When("I click on the MyBiz continue button")
    public void i_click_on_the_mybiz_continue_button() {
        loginPage.clickMyBizContinue();
    }

    @When("I enter MyBiz password {string}")
    public void i_enter_mybiz_password(String password) {
        loginPage.enterMyBizPassword(password);
         // Close the browser after test
    }
    @When("I click on the MyBiz login button")
    public void i_click_on_the_mybiz_login_button() {
        loginPage.loginClick();
    }

    @Then("I should be redirected to the MyBiz home page")
    public void i_should_be_redirected_to_the_mybiz_home_page() {
        assertTrue(loginPage.isMyBizHomePage());
        //DriverFactory.quitDriver(); // Close the browser after test
    }
    
    
    // --- Use case 2: Round trip flight booking and validation ---
    
    @Given("I am on the MakeMyTrip home page")
    public void i_am_on_the_makemytrip_home_page() {
        //driver.get("https://www.makemytrip.com/flights/");
        flightPage = PageFactory.initElements(driver, RoundTripFlightPage.class);
        
        
    }
    

    @When("I select round trip flight")
    public void i_select_round_trip_flight() {

    	System.out.println("Round trip flight selected");
        flightPage.selectRoundTrip();
        flightPage.clickSearchFlights();
        System.out.println("Round trip flight selected");
    }

    @When("I enter source {string} destination {string} departure date {string} and return date {string}")
    public void i_enter_source_destination_departure_date_and_return_date(String source, String destination, String departDate, String returnDate) {
        flightPage.enterSourceDestinationDates(source, destination, departDate, returnDate);
    }

    @When("I apply non stop filter for onward journey")
    public void i_apply_non_stop_filter_for_onward_journey() {
        flightPage.applyNonStopFilter();
    }

    @When("I click on the Search Flights button")
    public void i_click_on_the_search_flights_button() {
        flightPage.clickSearchFlights();
    }

    @When("I select a flight")
    public void i_select_a_flight() {
        flightPage.selectFlight();
    }

    @Then("I should see the flight name as {string}")
    public void i_should_see_the_flight_name_as(String expectedFlightName) {
        actualFlightName = flightPage.getFlightName();
        assertEquals(expectedFlightName, actualFlightName);
        DriverFactory.quitDriver();
    }

    @Then("I should see a validation error message for missing fields")
    public void i_should_see_a_validation_error_message_for_missing_fields() {
        actualValidationMsg = flightPage.getValidationErrorMsg();
        assertNotNull(actualValidationMsg);
        DriverFactory.quitDriver();
    }
    // --- Use case 3: Hotel booking and validation ---
    @When("I select the Hotels tab")
    public void i_select_the_hotels_tab() {
        hotelBookingPage = PageFactory.initElements(driver, HotelBookingPage.class);
        hotelBookingPage.selectHotelsTab();
    }

    @When("I enter destination {string}, check-in date {string}, and check-out date {string}")
    public void i_enter_destination_checkin_checkout(String destination, String checkIn, String checkOut) {
        hotelBookingPage.enterDestination(destination);
        hotelBookingPage.enterCheckInDate(checkIn);
        hotelBookingPage.enterCheckOutDate(checkOut);
    }

    @When("I apply price range filter from {int} to {int}")
    public void i_apply_price_range_filter(int min, int max) {
        hotelBookingPage.setPriceRange(String.valueOf(min), String.valueOf(max));
    }

    @When("I click on the Search Hotels button")
    public void i_click_on_the_search_hotels_button() {
        hotelBookingPage.clickSearchButton();
    }

    @When("I select a hotel from the results")
    public void i_select_a_hotel_from_the_results() {
        hotelBookingPage.selectHotel();
    }

    @Then("I should see the hotel name as {string}")
    public void i_should_see_the_hotel_name_as(String expectedHotelName) {
        actualHotelName = hotelBookingPage.getHotelName();
        assertEquals(expectedHotelName, actualHotelName);
        DriverFactory.quitDriver();
    }
}