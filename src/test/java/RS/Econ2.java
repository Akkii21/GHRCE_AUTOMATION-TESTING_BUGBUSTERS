package RS;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;	
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import PageObject.CartPage;
import PageObject.CheckOutPage;
import PageObject.ConfirmationPage;
import PageObject.LandingPage;
import PageObject.ProductCatalogue;
import TestComponent.BaseTest;

//import jdk.javadoc.internal.doclets.formats.html.taglets.SnippetTaglet.Language;

//import com.sun.tools.javac.util.List;

public class Econ2 extends BaseTest {

	 @Test
	    public void submitOrderTest()  {
		WebDriver driver = initializeDriver();
		String productName = "Automation 8";
		//LOGIN PAGE 
		LandingPage landingPage = new LandingPage(driver);
		landingPage.goTo();
		ProductCatalogue productCatalogue = landingPage.loginApplication("akkimesh2118@gmail.com", "Sep@2004");
		
		//PRODUCTS PAGE
		List<WebElement> products =  productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		productCatalogue.goToCartPage();
		
		//CART PAGE
		CartPage cartPage = new CartPage(driver);
		cartPage.goToCheckout();
		
		//CheckoutPage
		CheckOutPage checkoutpage = new CheckOutPage(driver);
		checkoutpage.selectCountry("india");
		
		//ConfirmationPage
		ConfirmationPage confirmationPage = checkoutpage.SubmitOrder();
		String ConfirmMsg = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(ConfirmMsg.equalsIgnoreCase("Thankyou for the order."));
		driver.quit();
		
		
	
	}

//	 private void initializeDriver() {
//		// TODO Auto-generated method stub
//		
//	 }

}




//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".card h5")));
//List<WebElement> products = driver.findElements(By.cssSelector(".card"));

//for(WebElement product: products) {
//	String prodName = product.findElement(By.tagName("b")).getText();
//	if(prodName.equalsIgnoreCase("Automation 8")) {
//		product.findElement(By.cssSelector(".btn.w-10")).click();
//		break;
//	}
//}
//WebElement cartBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@routerlink='/dashboard/cart']")));
//wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ngx-spinner-overlay")));	
//cartBtn.click();
//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(),'Checkout')]")));
//wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".cartSection h3")));
//WebElement checkBtn = driver.findElement(By.xpath("//button[contains(text(),'Checkout')]"));
//checkBtn.click();

