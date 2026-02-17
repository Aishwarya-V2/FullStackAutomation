package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;

public class ProductsTest extends BaseTest {

    @Test
    public void verifyProductsAndAddToCart() {
        // Login first
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername(prop.getProperty("username"));
        loginPage.enterPassword(prop.getProperty("password"));
        loginPage.clickLogin();

        ProductsPage productsPage = new ProductsPage(driver);

        // Verify products
        Assert.assertTrue(productsPage.getProductsCount() > 0, "No products found!");
        System.out.println("Products are displayed: " + productsPage.getProductsCount());

        // Add first product to cart
        productsPage.addProductToCart("Sauce Labs Backpack");
        productsPage.clickCart();
        System.out.println("Product added to cart successfully");
    }
}
