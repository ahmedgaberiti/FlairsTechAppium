package org.example.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class LandingPage {

    private final AndroidDriver driver;

    private final By countryDropdown = By.id("com.androidsample.generalstore:id/spinnerCountry");
    private final By nameField = By.id("com.androidsample.generalstore:id/nameField");
    private final By femaleRadioButton = By.id("com.androidsample.generalstore:id/radioFemale");
    private final By maleRadioButton = By.id("com.androidsample.generalstore:id/radioMale");
    private final By letsShopButton = By.id("com.androidsample.generalstore:id/btnLetsShop");

    public LandingPage(AndroidDriver driver) {
        this.driver = driver;
    }

    public LandingPage selectCountry(String countryName) {
        driver.findElement(countryDropdown).click();
        String uiScrollable = "new UiScrollable(new UiSelector().scrollable(true).instance(0))"
                + ".scrollIntoView(new UiSelector().text(\"" + countryName + "\").instance(0));";
        driver.findElement(AppiumBy.androidUIAutomator(uiScrollable));
        driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"" + countryName + "\")")).click();
        return this;
    }

    public LandingPage enterName(String name) {
        WebElement nameInput = driver.findElement(nameField);
        nameInput.clear();
        nameInput.sendKeys(name);
        driver.hideKeyboard();
        return this;
    }

    public LandingPage selectGender(String gender) {
        if ("female".equalsIgnoreCase(gender)) {
            driver.findElement(femaleRadioButton).click();
        } else {
            driver.findElement(maleRadioButton).click();
        }
        return this;
    }

    public ProductListPage tapLetsShop() {
        driver.findElement(letsShopButton).click();
        return new ProductListPage(driver);
    }
}

