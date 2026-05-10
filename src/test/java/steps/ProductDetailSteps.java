package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import pages.ProductDetailPage;

public class ProductDetailSteps {

    @Then("the product title should be visible")
    public void theProductTitleShouldBeVisible() {
        ProductDetailPage page = StepContext.getProductDetailPage();
        String title = page.getProductTitle();
        Assert.assertFalse("Product title should not be empty", title.isEmpty());
    }

    @And("the product price should be displayed")
    public void theProductPriceShouldBeDisplayed() {
        ProductDetailPage page = StepContext.getProductDetailPage();
        String price = page.getProductPrice();
        Assert.assertFalse("Price should be displayed", price.isEmpty());
    }

    @And("the Add to Cart button should be enabled")
    public void theAddToCartButtonShouldBeEnabled() {
        ProductDetailPage page = StepContext.getProductDetailPage();
        Assert.assertTrue("Add to Cart button should be enabled", page.isAddToCartAvailable());
    }

    @And("I add the product to cart")
    public void iAddTheProductToCart() {
        ProductDetailPage page = StepContext.getProductDetailPage();
        StepContext.setCartPage(page.addToCart());
    }
}
