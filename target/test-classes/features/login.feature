Feature: Login Functionality on MakeMyTrip

  Background: Create MyBiz Account
    Given I am on the MakeMyTrip login page
    When I click on the Create MyBiz Account link
    And I enter MyBiz email "kumarishreyapaul22@gmail.com"
    And I click on the MyBiz continue button
    And I enter MyBiz password "Shreya@2005"
    And I click on the MyBiz login button
    Then I should be redirected to the MyBiz home page

   @login
  Scenario Outline: Login with phone number
    Given I am on the MakeMyTrip login page
    When I enter phone number "<phone>"
    And I click on the login button
    Then I should see the message "<message>"

    Examples:
      | phone         | message                        |
      | 9876543210    | Login successful               |
      | 12345678           | Invalid phone number           |

  @login2
  Scenario: Login with Gmail Account
    Given I am on the MakeMyTrip login page
    When I click on the Gmail login option
    And I enter Gmail email "kumarishreyapaul22@gmail.com"
    Then I click on the Gmail continue button
    
  @roundtrip
  Scenario Outline: Book a round trip flight
    Given I am on the MakeMyTrip home page
    When I select round trip flight
    And I enter source "BOM" destination "DEL" departure date "2025-07-20" and return date "2025-07-25"
    And I apply non stop filter for onward journey
    And I click on the Search Flights button
    And I select a flight
    Then I should see the flight name as "Air India"

  @hotelbooking
  Scenario: Automate hotel booking flow on MakeMyTrip
    Given I am on the MakeMyTrip home page
    When I select the Hotels tab
    And I enter destination "Delhi", check-in date "2025-07-20", and check-out date "2025-07-25"
    And I apply price range filter from 2000 to 5000
    And I click on the Search Hotels button
    And I select a hotel from the results
    Then I should see the hotel name as "The Leela Palace New Delhi"