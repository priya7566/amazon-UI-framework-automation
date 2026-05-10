package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.HomePage;
import pages.SearchResultsPage;
import utils.DriverManager;

public class HomePageSteps {

    private HomePage homePage;
    private SearchResultsPage searchResultsPage;

    // Shared state is held in a ScenarioContext or simple instance fields
    // For a small project, instance fields are acceptable since Cucumber creates
    // a fresh step-def instance per scenario.

    @Given("I am on the Amazon homepage")
    public void iAmOnTheAmazonHomepage() {
        homePage = new HomePage(DriverManager.getDriver());
        homePage.open();
        Assert.assertTrue("Homepage did not load correctly", homePage.isLoaded());
    }

    @When("I search for {string}")
    public void iSearchFor(String keyword) {
        searchResultsPage = homePage.searchFor(keyword);
        // Store for use in other step classes via a shared context
        StepContext.setSearchResultsPage(searchResultsPage);
        StepContext.setSearchKeyword(keyword);
    }
}
