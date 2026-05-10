package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

/**
 * Base class for all Page Objects. Provides common driver utilities
 * and exposes PageFactory initialisation.
 */
public abstract class BasePage {

    protected final WebDriver driver;
    protected final Logger logger = LogManager.getLogger(getClass());

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    protected void click(WebElement element) {
        WaitUtils.waitForClickable(driver, element).click();
    }

    protected void type(WebElement element, String text) {
        WaitUtils.waitForVisible(driver, element).clear();
        element.sendKeys(text);
    }

    protected void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    protected String getPageTitle() {
        return driver.getTitle();
    }
}
