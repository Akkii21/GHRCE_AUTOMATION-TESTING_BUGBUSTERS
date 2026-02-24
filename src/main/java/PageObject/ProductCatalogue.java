package PageObject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractComponents.AbstractComponent;

public class ProductCatalogue extends AbstractComponent {
	WebDriver driver;
	public ProductCatalogue(WebDriver driver) {	
		//initialization
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver,this);;
	}
//	List<WebElement> products = driver.findElements(By.cssSelector(".	"));

	
	 @FindBy(css = ".card")
	 List<WebElement> products;
	 
	 By productsByArg = By.cssSelector(".card h5");
	 By addToCart = By.cssSelector(".btn.w-10");
	 By spinner = By.cssSelector(".ngx-spinner-overlay");
	 
	 public List<WebElement> getProductList() {
		 waitForElementToAppear(productsByArg);
		 return products;
	 }	
	 
	 // STEP 1: Only find and return product
	    public WebElement getProductByName(String productName) {
	        for (WebElement product : getProductList()) {
	            String prodName = product.findElement(By.tagName("b")).getText();
	            if (prodName.equalsIgnoreCase(productName)) {
	                return product;
	            }
	        }
	        return null;
	    }		

	    // STEP 2: Only perform action (click)
	    public void addProductToCart(String productName) {
	        WebElement product = getProductByName(productName);
	        product.findElement(addToCart).click();
	        waitForElementToDisappear(spinner);
	    }
}	





