package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utils.WaitUtils;
import java.util.List;

/**
 * Page Object for Amazon Search Results Page.
 */
public class SearchResultsPage extends BasePage {

    @FindBy(css = "span.a-color-state.a-text-bold")
    private WebElement searchKeywordLabel;

    @FindBy(css = "div[data-component-type='s-search-result'] h2 a")
    private List<WebElement> productLinks;

    @FindBy(css = "div[data-component-type='s-search-result']")
    private List<WebElement> searchResultCards;

    @FindBy(css = "span.s-result-count, div.sg-col-inner .a-section h1")
    private WebElement resultsCountText;

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public boolean hasResults() {
        WaitUtils.waitForVisible(driver, searchResultCards.get(0));
        return !searchResultCards.isEmpty();
    }

    public int getResultCount() {
        return searchResultCards.size();
    }

    public ProductDetailPage clickFirstProduct() {
        logger.info("Clicking first product in search results");
        WaitUtils.waitForClickable(driver, productLinks.get(0)).click();
        return new ProductDetailPage(driver);
    }

    public ProductDetailPage clickProductAt(int index) {
        logger.info("Clicking product at index {}", index);
        click(productLinks.get(index));
        return new ProductDetailPage(driver);
    }

    public String getSearchKeyword() {
        return searchKeywordLabel.getText();
    }
}
