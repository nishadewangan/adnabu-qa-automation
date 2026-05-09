package adnabu.tests;

import adnabu.pages.PasswordPage;
import adnabu.pages.ProductPage;
import adnabu.pages.SearchPage;
import adnabu.utils.Config;
import adnabu.utils.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class SearchAndAddToCartTest {

    private WebDriver driver;
    private PasswordPage passwordPage;
    private SearchPage searchPage;
    private ProductPage productPage;

    @BeforeSuite
    public void setUp() {
        System.out.println("Setting up browser...");
        driver       = DriverManager.getDriver();
        passwordPage = new PasswordPage(driver);
        searchPage   = new SearchPage(driver);
        productPage  = new ProductPage(driver);
    }

    @AfterSuite
    public void tearDown() {
        System.out.println("Driver closed - Test finished");
        DriverManager.quitDriver();
    }

    @Test(priority = 1, description = "Store should be unlocked with password")
    public void testUnlockStore() {
        System.out.println("TEST 1: Unlocking store...");
        passwordPage.unlockStore();
        
        String currentUrl = driver.getCurrentUrl();
        System.out.println("Current URL: " + currentUrl);
        
        boolean isUnlocked = !currentUrl.contains("password");
        System.out.println("Store unlocked: " + isUnlocked);
        
        Assert.assertTrue(isUnlocked, "Store password gate was NOT cleared.");
        System.out.println("Store unlocked successfully!");
    }

    @Test(priority = 2, description = "Search should return at least one product",
          dependsOnMethods = "testUnlockStore")
    public void testSearchReturnsResults() {
        System.out.println("TEST 2: Searching for product...");
        searchPage.search(Config.SEARCH_TERM);
        int resultCount = searchPage.waitForResults().size();
        System.out.println("Results found: " + resultCount);
        Assert.assertTrue(resultCount > 0,
            "No results found for: " + Config.SEARCH_TERM);
    }

    @Test(priority = 3, description = "First search result should be added to cart",
          dependsOnMethods = "testSearchReturnsResults")
    public void testAddFirstResultToCart() {
        System.out.println("TEST 3: Adding product to cart...");
        searchPage.search(Config.SEARCH_TERM);
        searchPage.waitForResults();
        searchPage.clickFirstResult();
        productPage.clickAddToCart();
        boolean added = productPage.isItemAddedToCart();
        Assert.assertTrue(added, "Product was NOT added to cart.");
        System.out.println("Product added to cart successfully!");
    }
}