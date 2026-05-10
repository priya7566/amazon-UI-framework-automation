package utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static final Logger logger = LogManager.getLogger(ConfigReader.class);
    private static final Properties props = new Properties();

    static {
        String path = "src/test/resources/config/config.properties";
        try (FileInputStream fis = new FileInputStream(path)) {
            props.load(fis);
            logger.info("Config loaded from {}", path);
        } catch (IOException e) {
            throw new RuntimeException("Cannot read config: " + path, e);
        }
    }

    private ConfigReader() {}

    public static String get(String key) {
        String val = System.getProperty(key);
        if (val != null && !val.isBlank()) return val;
        val = props.getProperty(key);
        if (val == null) throw new RuntimeException("Missing config key: " + key);
        return val.trim();
    }

    public static String get(String key, String fallback) {
        try { return get(key); } catch (RuntimeException e) { return fallback; }
    }

    public static boolean getBoolean(String key, boolean fallback) {
        return Boolean.parseBoolean(get(key, String.valueOf(fallback)));
    }
}
