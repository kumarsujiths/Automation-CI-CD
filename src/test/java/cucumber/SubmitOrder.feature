
@tag
Feature: Purchase the order from Ecommerce website

	Background:
	Given I landed on Ecommerse page

	@Regression
	Scenario Outline: Positive Test to submitting the order
	Given Logged in with username <username> and password <password>
	When I add product <product> to Cart
	And Checkout product <product> and submit the order
	Then "THANKYOU FOR THE ORDER." message is displayed on Confirmation page
	
	Examples:
		|username|password|product|
		|shlok@example.com|Shlok1818|ZARA COAT 3|
		
	
	
	

