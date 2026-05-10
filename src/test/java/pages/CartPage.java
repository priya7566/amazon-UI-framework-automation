package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utils.WaitUtils;
import java.util.List;

/**
 * Page Object for Amazon Shopping Cart Page.
 */
public class CartPage extends BasePage {

    @FindBy(css = ".sc-list-item-content")
    private List<WebElement> cartItems;

    @FindBy(css = "span.sc-product-title")
    private List<WebElement> cartProductTitles;

    @FindBy(css = "span.sc-price")
    private WebElement subtotalPrice;

    @FindBy(css = "input[name='proceedToRetailCheckout']")
    private WebElement proceedToCheckoutButton;

    @FindBy(css = "span.a-size-medium.sc-list-item-checked-subtitle")
    private WebElement addedConfirmationBanner;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isProductAdded(String expectedTitle) {
        WaitUtils.waitForUrlContains(driver, "cart");
        return cartProductTitles.stream()
                .anyMatch(el -> el.getText().toLowerCase()
                        .contains(expectedTitle.toLowerCase().substring(0, Math.min(20, expectedTitle.length()))));
    }

    public int getCartItemCount() {
        return cartItems.size();
    }

    public String getSubtotal() {
        return subtotalPrice.getText().trim();
    }

    public boolean isEmpty() {
        return cartItems.isEmpty();
    }
}
