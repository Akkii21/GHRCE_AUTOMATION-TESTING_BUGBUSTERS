package StepDefinition;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import PageObject.CartPage;
import PageObject.CheckOutPage;
import PageObject.ConfirmationPage;
import PageObject.LandingPage;
import PageObject.ProductCatalogue;
import TestComponent.BaseTest;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionImplementation extends BaseTest{
    public LandingPage landingPage; 
    public ProductCatalogue productCatalogue;
    public ConfirmationPage confirmationPage;
    
	@Given("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page() {
	    driver = initializeDriver();
	    landingPage = new LandingPage(driver);
	    landingPage.goTo();
	}			
	
	@Given("^Logged in with username (.+) and (.+)$")
	public void logged_in_username_and_password(String username, String password) {
		 productCatalogue = landingPage.loginApplication(username, password);
	}
				
	@When("^I add product (.+) to cart$")
	public void i_add_product_to_cart(String productName) {
		List<WebElement> products =  productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		productCatalogue.goToCartPage();
	}

//	And Checkout <productName> and submit the order
	@And("^Checkout (.+) and submit the order$")
	public void checkout_and_submit_the_order(String productName) {
		CartPage cartPage = new CartPage(driver);
		cartPage.goToCheckout();
		
		//CheckoutPage
		CheckOutPage checkoutpage = new CheckOutPage(driver);
		checkoutpage.selectCountry("india");
		
		//ConfirmationPage
		confirmationPage = checkoutpage.SubmitOrder();
	}
	
//	Then "Thankyou for the order." message is displayed on Confirmation page
	@Then("{string} message is displayed on Confirmation page")
	public void message_displayed_confirmation_page(String string) {
		String ConfirmMsg = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(ConfirmMsg.equalsIgnoreCase(string));
		
	}
	
	
	
	
	
}
