package tests;

import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;

public class CartTest extends BaseTest {

    @Test
    public void checkoutTest() {
        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername(prop.getProperty("username"));
        loginPage.enterPassword(prop.getProperty("password"));
        loginPage.clickLogin();

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addProductToCart("Sauce Labs Backpack");
        productsPage.clickCart();

        // Go to checkout
        CartPage cartPage = new CartPage(driver);
        cartPage.clickCheckout();
        System.out.println("Checkout page opened successfully");
    }
}
