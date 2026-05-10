package steps;

import io.cucumber.java.en.Then;
import org.junit.Assert;
import pages.CartPage;

public class CartSteps {

    @Then("the cart should contain {int} item")
    public void theCartShouldContainItems(int expectedCount) {
        CartPage cartPage = StepContext.getCartPage();
        int actual = cartPage.getCartItemCount();
        Assert.assertEquals("Cart item count mismatch", expectedCount, actual);
    }
}
