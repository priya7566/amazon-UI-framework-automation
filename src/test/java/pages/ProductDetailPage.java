package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utils.WaitUtils;

/**
 * Page Object for Amazon Product Detail Page.
 */
public class ProductDetailPage extends BasePage {

    @FindBy(id = "productTitle")
    private WebElement productTitle;

    @FindBy(css = "span.a-price span.a-offscreen")
    private WebElement productPrice;

    @FindBy(id = "add-to-cart-button")
    private WebElement addToCartButton;

    @FindBy(id = "buy-now-button")
    private WebElement buyNowButton;

    @FindBy(css = "#averageCustomerReviews .a-icon-alt")
    private WebElement ratingLabel;

    @FindBy(id = "availability")
    private WebElement availabilityStatus;

    public ProductDetailPage(WebDriver driver) {
        super(driver);
    }

    public String getProductTitle() {
        return WaitUtils.waitForVisible(driver, productTitle).getText().trim();
    }

    public String getProductPrice() {
        return productPrice.getText().trim();
    }

    public boolean isAddToCartAvailable() {
        try {
            return addToCartButton.isDisplayed() && addToCartButton.isEnabled();
        } catch (Exception e) {
            return false;
        }
    }

    public CartPage addToCart() {
        logger.info("Adding product to cart: {}", getProductTitle());
        click(addToCartButton);
        return new CartPage(driver);
    }

    public String getAvailabilityText() {
        return availabilityStatus.getText().trim();
    }

    public String getRating() {
        try {
            return ratingLabel.getText();
        } catch (Exception e) {
            logger.warn("Rating element not found on page");
            return "N/A";
        }
    }
}
