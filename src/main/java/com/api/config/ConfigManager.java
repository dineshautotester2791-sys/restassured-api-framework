package com.api.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigManager {
    private static final Properties properties = new Properties();

    static {
        String env = System.getProperty("env", "qa"); // Default to 'qa'
        String path = "src/test/resources/config/" + env + ".properties";
        try (FileInputStream fis = new FileInputStream(path)) {
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config file: " + path, e);
        }
    }

    public static String get(String key) {
        return System.getProperty(key, properties.getProperty(key));
    }
}