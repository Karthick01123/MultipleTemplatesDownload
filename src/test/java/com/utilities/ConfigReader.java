package com.utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    static Properties prop;

    public static Properties getProperties()
            throws Exception {

        FileInputStream fis =
                new FileInputStream(
                "src/test/resources/config/config.properties");

        prop = new Properties();

        prop.load(fis);

        return prop;
    }
}