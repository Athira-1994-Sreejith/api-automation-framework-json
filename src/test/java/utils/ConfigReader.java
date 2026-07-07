package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    
    private static Properties properties;

    // Static block runs once when the class is loaded to load the file properties
    static {
        try {
            String filePath = "src/test/resources/config.properties";
            FileInputStream fis = new FileInputStream(filePath);
            properties = new Properties();
            properties.load(fis);
            fis.close();
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load config.properties file!");
        }
    }

    // Utility method to get values by passing keys
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}