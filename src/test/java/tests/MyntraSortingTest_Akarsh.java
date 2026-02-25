package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.ProductPage;
import testComponents.BaseTest;

public class MyntraSortingTest_Akarsh extends BaseTest {

    @Test
    public void verifyHighToLowSorting() {

        HomePage home = new HomePage(driver);
        home.navigateToMenTshirts();

        ProductPage product = new ProductPage(driver);

//        product.applyHighToLow();

        int[] prices = product.capturePricesIntoArray();

        boolean result = product.validateDescending(prices);

        Assert.assertTrue(result, "Prices are NOT sorted in descending order");
    }
}