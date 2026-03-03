package org.example.base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.remote.options.*;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public abstract class BaseTest {

    private AndroidDriver driver;

    @BeforeClass(alwaysRun = true)
    public void setUp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setDeviceName(System.getProperty("deviceName", "emulator-5554"));
        options.setAppPackage(System.getProperty("appPackage", "com.androidsample.generalstore"));
        options.setAppActivity(System.getProperty("appActivity", "com.androidsample.generalstore.SplashActivity"));
        options.setNoReset(false);

        URL appiumServerUrl = new URL(System.getProperty("appiumServerUrl", "http://127.0.0.1:4723"));
        driver = new AndroidDriver(appiumServerUrl, options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    protected AndroidDriver getDriver() {
        return driver;
    }
}

