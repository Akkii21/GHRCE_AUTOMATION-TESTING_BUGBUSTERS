package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    By menMenu = By.xpath("//a[contains(@data-group,'men')]");
    By tshirtLink = By.xpath("//a[text()='T-Shirts']");

    public void navigateToMenTshirts() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(menMenu));

        Actions action = new Actions(driver);
        action.moveToElement(driver.findElement(menMenu)).perform();

        wait.until(ExpectedConditions.elementToBeClickable(tshirtLink));
        driver.findElement(tshirtLink).click();
    }
}