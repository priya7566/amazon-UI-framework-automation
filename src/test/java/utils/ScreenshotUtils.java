package utils;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtils {

    private static final Logger logger = LogManager.getLogger(ScreenshotUtils.class);
    private static final String DIR = "reports/screenshots/";
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    private ScreenshotUtils() {}

    public static String capture(WebDriver driver, String scenarioName) {
        String name = scenarioName.replaceAll("[^a-zA-Z0-9]", "_")
                + "_" + LocalDateTime.now().format(FMT) + ".png";
        String path = DIR + name;
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(src, new File(path));
            logger.info("Screenshot: {}", path);
        } catch (IOException e) {
            logger.error("Screenshot failed for: {}", scenarioName, e);
        }
        return path;
    }
}
