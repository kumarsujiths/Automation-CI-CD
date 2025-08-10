
@tag
Feature: Error Validation 

Background:


	@ErrorValidation
	Scenario Outline: Error message displayed on incorrect login 
	Given I landed on Ecommerse page
	When Logged in with username <username> and password <password>
	Then "Incorrect email or password." message is displayed
	
	Examples:
		|username|password|
		|shlok@example.com|Shlok18|
		
	
	
	