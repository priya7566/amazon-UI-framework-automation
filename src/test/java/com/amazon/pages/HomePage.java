package com.amazon.pages;

import com.amazon.config.ConfigReader;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object for Amazon Home Page.
 * Covers search, navigation bar, and sign-in entry point.
 */
public class HomePage extends BasePage {

    // ── Locators ─────────────────────────────────────────────────────────────

    @FindBy(id = "twotabsearchtextbox")
    private WebElement searchInput;

    @FindBy(id = "nav-search-submit-button")
    private WebElement searchButton;

    @FindBy(id = "nav-link-accountList")
    private WebElement accountLink;

    @FindBy(id = "nav-cart")
    private WebElement cartIcon;

    @FindBy(id = "nav-cart-count")
    private WebElement cartCount;

    // ── Actions ───────────────────────────────────────────────────────────────

    public void open() {
        navigateTo(ConfigReader.getInstance().getBaseUrl());
    }

    public SearchResultsPage searchFor(String keyword) {
        type(searchInput, keyword);
        click(searchButton);
        return new SearchResultsPage();
    }

    public LoginPage clickSignIn() {
        click(accountLink);
        return new LoginPage();
    }

    public CartPage openCart() {
        click(cartIcon);
        return new CartPage();
    }

    public int getCartItemCount() {
        String count = getText(cartCount);
        return count.isEmpty() ? 0 : Integer.parseInt(count);
    }

    public boolean isLoaded() {
        return getCurrentUrl().contains("amazon");
    }
}
