package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import utils.ConfigReader;
import utils.DriverManager;
import utils.ScreenshotUtils;

/**
 * Cucumber lifecycle hooks — runs before/after each scenario.
 */
public class TestHooks {

    private static final Logger logger = LogManager.getLogger(TestHooks.class);

    @Before(order = 1)
    public void setUp(Scenario scenario) {
        logger.info("===== Starting scenario: {} =====", scenario.getName());
        String browser = ConfigReader.get("browser", "chrome");
        boolean headless = ConfigReader.getBoolean("headless", false);
        DriverManager.initDriver(browser, headless);
    }

    @After(order = 1)
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            logger.warn("Scenario FAILED: {} — capturing screenshot", scenario.getName());
            String path = ScreenshotUtils.capture(DriverManager.getDriver(), scenario.getName());
            logger.info("Screenshot path: {}", path);
        }
        logger.info("===== Finished scenario: {} [{}] =====", scenario.getName(), scenario.getStatus());
        DriverManager.quitDriver();
    }
}
