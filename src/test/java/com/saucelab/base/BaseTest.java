package com.saucelab.base;

import java.net.URL;
import java.util.Properties;

import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.saucelab.utils.ConfigReader;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class BaseTest {

    public AppiumDriver driver;

    @BeforeClass
    public void setup() {

        try {
            Properties prop = ConfigReader.getProperties();

            DesiredCapabilities caps = new DesiredCapabilities();
            caps.setCapability("platformName", "Android");
            caps.setCapability("deviceName", prop.getProperty("deviceName"));
//            caps.setCapability("udid", prop.getProperty("udid"));
            caps.setCapability("platformVersion", prop.getProperty("platformVersion"));
            caps.setCapability("automationName", "UiAutomator2");

            caps.setCapability("appPackage", prop.getProperty("appPackage"));
            caps.setCapability("appActivity", prop.getProperty("appActivity"));

            driver = new AndroidDriver(
                    new URL(prop.getProperty("appiumServerURL")),
                    caps
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

