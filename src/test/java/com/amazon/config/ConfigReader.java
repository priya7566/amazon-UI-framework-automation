package com.amazon.config;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Singleton utility to read configuration from config.properties.
 * Loaded once at startup; all keys accessible via static methods.
 */
public class ConfigReader {

    private static final Logger log = LogManager.getLogger(ConfigReader.class);
    private static ConfigReader instance;
    private final Properties properties;

    private ConfigReader() {
        properties = new Properties();
        try (FileInputStream fis = new FileInputStream(
                "src/test/resources/config.properties")) {
            properties.load(fis);
            log.info("Configuration loaded successfully.");
        } catch (IOException e) {
            log.error("Failed to load config.properties: {}", e.getMessage());
            throw new RuntimeException("Could not load config.properties", e);
        }
    }

    public static ConfigReader getInstance() {
        if (instance == null) {
            synchronized (ConfigReader.class) {
                if (instance == null) {
                    instance = new ConfigReader();
                }
            }
        }
        return instance;
    }

    public String get(String key) {
        String value = System.getProperty(key);          // CLI override wins
        if (value == null) value = properties.getProperty(key);
        if (value == null) {
            log.warn("Config key '{}' not found.", key);
        }
        return value;
    }

    public String getBaseUrl()          { return get("base.url"); }
    public String getBrowser()          { return get("browser"); }
    public boolean isHeadless()         { return Boolean.parseBoolean(get("headless")); }
    public int getImplicitWait()        { return Integer.parseInt(get("implicit.wait")); }
    public int getExplicitWait()        { return Integer.parseInt(get("explicit.wait")); }
    public int getPageLoadTimeout()     { return Integer.parseInt(get("page.load.timeout")); }
    public boolean screenshotOnFail()   { return Boolean.parseBoolean(get("screenshot.on.failure")); }
    public String getScreenshotDir()    { return get("screenshot.dir"); }
}
