package abstractComponents;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class AbstractComponent {

    WebDriver driver;
    public WebDriverWait wait;

    public AbstractComponent(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void waitForElementToAppear(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void waitForElementToBeClickable(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    // 🔥 Safe wait for React DOM refresh
    public void waitForProductsToLoad(By locator) {
        wait.until(driver -> driver.findElements(locator).size() > 0);
    }
}