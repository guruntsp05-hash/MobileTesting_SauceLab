package com.saucelab.base;

import java.io.File;
import java.net.URL;
import java.util.Properties;

import org.openqa.selenium.remote.DesiredCapabilities;

import com.saucelab.utils.ConfigReader;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;


public class CapabilityManager {

    private static Properties prop;

    public static AppiumDriver getDriver() {

        AppiumDriver driver = null;

        try {
            prop = ConfigReader.getProperties();

            String platform = prop.getProperty("platform").toLowerCase();

            DesiredCapabilities caps = new DesiredCapabilities();

            if (platform.equals("android")) {

                caps.setCapability("platformName", "Android");
                caps.setCapability("deviceName", prop.getProperty("deviceName"));
//                caps.setCapability("udid", prop.getProperty("udid"));
                caps.setCapability("platformVersion", prop.getProperty("platformVersion"));
                caps.setCapability("automationName", "UiAutomator2");

                // App details
                caps.setCapability("appPackage", prop.getProperty("appPackage"));
                caps.setCapability("appActivity", prop.getProperty("appActivity"));

                // App path (if installing fresh)
//                File app = new File(prop.getProperty("appPath"));
//                caps.setCapability("app", app.getAbsolutePath());

                // Common settings
                caps.setCapability("noReset", false);
                caps.setCapability("fullReset", false);
                caps.setCapability("autoGrantPermissions", true);

                driver = new AndroidDriver(
                        new URL(prop.getProperty("appiumServerURL")),
                        caps
                );

            } else if (platform.equals("ios")) {

                caps.setCapability("platformName", "iOS");
                caps.setCapability("deviceName", prop.getProperty("deviceName"));
                caps.setCapability("udid", prop.getProperty("udid"));
                caps.setCapability("platformVersion", prop.getProperty("platformVersion"));
                caps.setCapability("automationName", "XCUITest");

                caps.setCapability("bundleId", prop.getProperty("bundleId"));

                File app = new File(prop.getProperty("appPath"));
                caps.setCapability("app", app.getAbsolutePath());

                caps.setCapability("noReset", true);

                driver = new IOSDriver(
                        new URL(prop.getProperty("appiumServerURL")),
                        caps
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return driver;
    }
}

