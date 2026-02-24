@tag
Feature: Purchase the order from ecommmerce website

Background:
Given I landed on Ecommerce Page
	


@tag2
Scenario Outline: Positive test of submiting the order
Given Logged in with username <name> and <password> 
When I add product <productName> to cart
And Checkout <productName> and submit the order
Then "Thankyou for the order." message is displayed on Confirmation page


Examples:
	|name 					| password | productName  | 
	|akkimesh2118@gmail.com | Sep@2004 | ZARA COAT 3 |		
