package com.saucelab.utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;

    private ConfigReader() {
        // private constructor to prevent object creation
    }

    public static Properties getProperties() throws IOException {

        if (properties == null) {
                FileInputStream fis = new FileInputStream(
                        System.getProperty("user.dir")
                        + "/src/test/resources/Config/config.properties");

                properties = new Properties();
                properties.load(fis);

        }
        return properties;
    }
}

