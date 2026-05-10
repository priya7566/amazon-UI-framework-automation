package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import pages.SearchResultsPage;

public class SearchResultsSteps {

    @Then("the search results page should display results")
    public void theSearchResultsPageShouldDisplayResults() {
        SearchResultsPage resultsPage = StepContext.getSearchResultsPage();
        Assert.assertTrue("Expected search results to be present", resultsPage.hasResults());
    }

    @And("the results should contain at least {int} products")
    public void theResultsShouldContainAtLeastProducts(int minCount) {
        SearchResultsPage resultsPage = StepContext.getSearchResultsPage();
        int actual = resultsPage.getResultCount();
        Assert.assertTrue(
                String.format("Expected at least %d results but found %d", minCount, actual),
                actual >= minCount
        );
    }

    @And("I click on the first search result")
    public void iClickOnTheFirstSearchResult() {
        SearchResultsPage resultsPage = StepContext.getSearchResultsPage();
        StepContext.setProductDetailPage(resultsPage.clickFirstProduct());
    }
}
