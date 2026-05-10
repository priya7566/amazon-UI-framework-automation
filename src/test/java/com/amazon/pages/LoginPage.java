package com.amazon.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object for Amazon Login / Sign-In flow.
 */
public class LoginPage extends BasePage {

    @FindBy(id = "ap_email")
    private WebElement emailField;

    @FindBy(id = "continue")
    private WebElement continueButton;

    @FindBy(id = "ap_password")
    private WebElement passwordField;

    @FindBy(id = "signInSubmit")
    private WebElement signInButton;

    @FindBy(id = "auth-error-message-box")
    private WebElement errorMessage;

    // ── Actions ───────────────────────────────────────────────────────────────

    public void enterEmail(String email) {
        type(emailField, email);
    }

    public void clickContinue() {
        click(continueButton);
    }

    public void enterPassword(String password) {
        type(passwordField, password);
    }

    public HomePage clickSignIn() {
        click(signInButton);
        return new HomePage();
    }

    /**
     * Convenience method for full login flow.
     */
    public HomePage loginWith(String email, String password) {
        enterEmail(email);
        clickContinue();
        enterPassword(password);
        return clickSignIn();
    }

    public boolean isErrorDisplayed() {
        return isDisplayed(errorMessage);
    }

    public String getErrorText() {
        return getText(errorMessage);
    }
}
