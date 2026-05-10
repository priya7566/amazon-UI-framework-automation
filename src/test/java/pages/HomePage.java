package pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utils.ConfigReader;

/**
 * Page Object for Amazon Home Page.
 */
public class HomePage extends BasePage {

    @FindBy(id = "twotabsearchtextbox")
    private WebElement searchBox;

    @FindBy(id = "nav-search-submit-button")
    private WebElement searchButton;

    @FindBy(id = "nav-link-accountList")
    private WebElement accountMenu;

    @FindBy(id = "nav-cart")
    private WebElement cartIcon;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        String url = ConfigReader.get("base.url", "https://www.amazon.in");
        logger.info("Opening homepage: {}", url);
        driver.get(url);
    }

    public SearchResultsPage searchFor(String keyword) {
        logger.info("Searching for: {}", keyword);
        type(searchBox, keyword);
        searchBox.sendKeys(Keys.ENTER);
        return new SearchResultsPage(driver);
    }

    public boolean isLoaded() {
        return driver.getTitle().toLowerCase().contains("amazon");
    }

    public void clickCartIcon() {
        click(cartIcon);
    }
}
