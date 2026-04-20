@tag
Feature: Error Validations
  I want to do error validations in ecommerce website

	
	
 
  @ErrorValidation
  Scenario Outline: Error Validations on landing page
    Given I landed on Ecommerce page
    When Logged in with username <name> and password <password>
    Then "Incorrect email or password." message is displayed
    
    Examples:
      | name 					  | password	|
      |dhaulakhandinalin@gmail.com| Welcome@071|
