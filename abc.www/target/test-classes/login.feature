Feature: Login Functionaly of demo webshop

Background: User login test
	Given User navigate to the login page
    When User enters correct email and password
    And Clicks on login button
    Then User is redirect to home page
	
  Scenario: Add to cart books
    When User navigates to books page
    When User clicks on first books
    And Books should be added to cart 
    Then User should log out

  Scenario: Add to cart apparels
    When User navigates to apparels page
    When User clicks on forth apparel
    And Apparel should be added to cart
    Then User should log out    
