package org.example.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class CartPage {

    private final AndroidDriver driver;

    private final By cartProductName = By.id("com.androidsample.generalstore:id/productName");

    public CartPage(AndroidDriver driver) {
        this.driver = driver;
    }

    public String getFirstCartProductName() {
        return driver.findElement(cartProductName).getText();
    }
}

