package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage {

    WebDriver driver;

    By productList = By.className("inventory_item");
    By cartButton = By.id("shopping_cart_container");

    public ProductsPage(WebDriver driver){
        this.driver = driver;
    }

    public int getProductsCount() {
        return driver.findElements(productList).size();
    }

    public void addProductToCart(String productName) {
        driver.findElement(By.xpath("//div[text()='"+productName+"']/ancestor::div[@class='inventory_item']//button")).click();
    }

    public void clickCart() {
        driver.findElement(cartButton).click();
    }
}
