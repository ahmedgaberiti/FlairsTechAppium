package org.example.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ProductListPage {

    private final AndroidDriver driver;

    private final By productNameLocator = By.id("com.androidsample.generalstore:id/productName");
    private final By addToCartButtonLocator = By.id("com.androidsample.generalstore:id/productAddCart");
    private final By cartButton = By.id("com.androidsample.generalstore:id/appbar_btn_cart");

    public ProductListPage(AndroidDriver driver) {
        this.driver = driver;
    }

    public ProductListPage addProductToCartByName(String productName) {
        List<WebElement> products = driver.findElements(productNameLocator);
        List<WebElement> addToCartButtons = driver.findElements(addToCartButtonLocator);

        for (int i = 0; i < products.size(); i++) {
            String name = products.get(i).getText();
            if (name.equalsIgnoreCase(productName)) {
                addToCartButtons.get(i).click();
                return this;
            }
        }

        throw new IllegalArgumentException("Product with name '" + productName + "' was not found on product list screen.");
    }

    public CartPage goToCart() {
        driver.findElement(cartButton).click();
        return new CartPage(driver);
    }
}

