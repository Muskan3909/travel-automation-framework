
package com.infrrd.automation.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private Properties properties;
    
    public ConfigReader() {
        properties = new Properties();
        try {
            // Try to load from file, if not available use default values
            try {
                FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
                properties.load(fis);
                fis.close();
            } catch (IOException e) {
                // Use default values if file not found
                setDefaultProperties();
            }
        } catch (Exception e) {
            System.out.println("Error loading config: " + e.getMessage());
            setDefaultProperties();
        }
    }
    
    private void setDefaultProperties() {
        properties.setProperty("browser", "chrome");
        properties.setProperty("url", "https://www.makemytrip.com");
        properties.setProperty("sourceCity", "Bangalore");
        properties.setProperty("destinationCity", "Delhi");
    }
    
    public String getBrowser() {
        return properties.getProperty("browser", "chrome");
    }
    
    public String getApplicationUrl() {
        return properties.getProperty("url", "https://www.makemytrip.com");
    }
    
    public String getSourceCity() {
        return properties.getProperty("sourceCity", "Bangalore");
    }
    
    public String getDestinationCity() {
        return properties.getProperty("destinationCity", "Delhi");
    }
}