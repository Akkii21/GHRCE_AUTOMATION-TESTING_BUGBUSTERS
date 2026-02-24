package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import AbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent {
	WebDriver driver;
	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
	}
	
	By cartProducts = By.cssSelector(".cartSection h3");
	By checkoutBtn = By.xpath("//button[contains(text(),'Checkout')]");
	
	public void goToCheckout() {
		waitForElementToAppear(cartProducts);
		WebElement checkBtn = driver.findElement(checkoutBtn);
		checkBtn.click();
	}

}
