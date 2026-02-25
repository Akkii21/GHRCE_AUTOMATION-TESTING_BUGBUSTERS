package pageObjects;

import java.util.List;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class ProductPage {

    WebDriver driver;
    WebDriverWait wait;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    By priceList = By.xpath("//span[contains(@class,'product-discountedPrice')]");
    By sortDropdown = By.xpath("//div[contains(@class,'sort-sortBy')]");
    By highToLow = By.xpath("//label[contains(text(),'Price: High to Low')]");

    // Apply High To Low Sorting (React Safe)
    public void applyHighToLow() {

        wait.until(ExpectedConditions.elementToBeClickable(sortDropdown));
        String before = driver.findElements(priceList).get(0).getText();
        driver.findElement(sortDropdown).click();

        wait.until(ExpectedConditions.elementToBeClickable(highToLow));
        driver.findElement(highToLow).click();

        // Wait until first product changes
        wait.until(driver -> {
            String after = driver.findElements(priceList).get(0).getText();
            return !after.equals(before);
        });
    }

    // Capture First 5 Prices Into Array
    public int[] capturePricesIntoArray() {

        // Wait until products load
        wait.until(ExpectedConditions
                .visibilityOfElementLocated(
                By.xpath("//li[contains(@class,'product-base')]")));

        // Get all product cards
        List<WebElement> products =
                driver.findElements(By.xpath("//li[contains(@class,'product-base')]"));

        //  Limit to first 5 products
        int count = Math.min(5, products.size());

        int[] prices = new int[count];

        System.out.println("----- Captured First 5 Prices -----");

        for (int i = 0; i < count; i++) {

            WebElement product = products.get(i);
            String priceText;

            // ✅ Check discounted price first
            List<WebElement> discountedPrice =
                    product.findElements(By.className("product-discountedPrice"));

            if (discountedPrice.size() > 0) {
                priceText = discountedPrice.get(0).getText();
            } else {
                // fallback to original price
                priceText =
                        product.findElement(By.className("product-price")).getText();
            }

            // Remove ₹ and commas
            priceText = priceText.replaceAll("[^0-9]", "");

            prices[i] = Integer.parseInt(priceText);

            System.out.println("Price " + (i + 1) + " : " + prices[i]);
        }

        return prices;
    }

    // Manual Descending Validation
    public boolean validateDescending(int[] prices) {

        System.out.println("----- Validating Descending Order -----");

        for (int i = 0; i < prices.length - 1; i++) {

            System.out.println("Comparing: " + prices[i] + " >= " + prices[i + 1]);

            if (prices[i] < prices[i + 1]) {

                System.out.println("❌ Sorting Failed at index: " + i);
                return false;
            }
        }

        System.out.println("✅ Prices are in Descending Order");
        System.out.println("---------------------------------------");

        return true;
    }
}