package steps;

import pages.CartPage;
import pages.ProductDetailPage;
import pages.SearchResultsPage;

/**
 * Simple thread-safe context holder for sharing page objects between step definition classes
 * within the same scenario. Uses ThreadLocal to support parallel execution.
 */
public class StepContext {

    private static final ThreadLocal<SearchResultsPage> searchResultsPage = new ThreadLocal<>();
    private static final ThreadLocal<ProductDetailPage> productDetailPage = new ThreadLocal<>();
    private static final ThreadLocal<CartPage> cartPage = new ThreadLocal<>();
    private static final ThreadLocal<String> searchKeyword = new ThreadLocal<>();

    private StepContext() {}

    public static void setSearchResultsPage(SearchResultsPage page) { searchResultsPage.set(page); }
    public static SearchResultsPage getSearchResultsPage() { return searchResultsPage.get(); }

    public static void setProductDetailPage(ProductDetailPage page) { productDetailPage.set(page); }
    public static ProductDetailPage getProductDetailPage() { return productDetailPage.get(); }

    public static void setCartPage(CartPage page) { cartPage.set(page); }
    public static CartPage getCartPage() { return cartPage.get(); }

    public static void setSearchKeyword(String keyword) { searchKeyword.set(keyword); }
    public static String getSearchKeyword() { return searchKeyword.get(); }
}
