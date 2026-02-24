package PageObject;

//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent {
	WebDriver driver;
	public LandingPage(WebDriver driver) {	
		//initialization
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver,this);;
	}
	 
	public void goTo() {
		 driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	 }
	
	 //WebElement ele = driver.findElement(By.id("userEmail"));
	
	 @FindBy(id = "userEmail")
	 WebElement UserEmail;
	 
	 @FindBy(id = "userPassword")
	 WebElement PasswordElement;
	 
	 @FindBy(id = "login")
	 WebElement Submit;
	 
	 //Action Method
	 public ProductCatalogue loginApplication(String username, String password) { // yaha jo bhi argument hai woh test se ayega
		 UserEmail.sendKeys(username);
		 PasswordElement.sendKeys(password);
		 Submit.click();
		 ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		 return productCatalogue;
	 }
	 
	
}		
