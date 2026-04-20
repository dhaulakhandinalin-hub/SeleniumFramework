@tag
Feature: Purchse the order from Ecommerce Website  I want to use this to create a PO
	Background: 
	Given I landed on Ecommerce page
	   @Regression  Scenario Outline: Positive test of submitting the order    Given Logged in with username <name> and password <password>    When I add <productName> to cart
    And Checkout <productName> and submit the order    Then "THANKYOU FOR THE ORDER." is displayed on confirmation page
    
    Examples:      | name 					  | password	|productName|      |dhaulakhandinalin@gmail.com| Welcome@0713|ZARA COAT 3|
