package com.amazon.pages;

import com.amazon.config.ConfigReader;
import com.amazon.utils.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Abstract base class providing reusable WebDriver helper methods.
 * All page objects extend this class to avoid code duplication.
 */
public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;
    private static final Logger log = LogManager.getLogger(BasePage.class);

    protected BasePage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver,
                Duration.ofSeconds(ConfigReader.getInstance().getExplicitWait()));
        PageFactory.initElements(driver, this);
    }

    // ── Navigation ──────────────────────────────────────────────────────────

    protected void navigateTo(String url) {
        log.debug("Navigating to: {}", url);
        driver.get(url);
    }

    // ── Element interactions ─────────────────────────────────────────────────

    protected void click(WebElement element) {
        waitForClickable(element);
        log.debug("Clicking element: {}", element);
        element.click();
    }

    protected void type(WebElement element, String text) {
        waitForVisible(element);
        element.clear();
        element.sendKeys(text);
        log.debug("Typed '{}' into element.", text);
    }

    protected String getText(WebElement element) {
        waitForVisible(element);
        return element.getText().trim();
    }

    protected boolean isDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (NoSuchElementException | StaleElementReferenceException e) {
            return false;
        }
    }

    // ── Explicit waits ───────────────────────────────────────────────────────

    protected WebElement waitForVisible(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    protected WebElement waitForClickable(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    protected void waitForUrlContains(String fragment) {
        wait.until(ExpectedConditions.urlContains(fragment));
    }

    // ── JavaScript helpers ───────────────────────────────────────────────────

    protected void jsClick(WebElement element) {
        log.debug("JS click on element (fallback).");
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    protected void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    }

    // ── Page title / URL ─────────────────────────────────────────────────────

    protected String getPageTitle() { return driver.getTitle(); }
    protected String getCurrentUrl() { return driver.getCurrentUrl(); }
}
