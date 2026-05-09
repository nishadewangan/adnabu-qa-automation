package adnabu.pages;

import adnabu.utils.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class SearchPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By searchToggle = By.xpath("//summary[@aria-label='Search']");

    private final By searchInput = By.xpath("//input[@id=\"Search-In-Modal\"]");

    private final By searchResults = By.xpath("//p[@role=\"status\"][1]");

    private final By firstResultLink = By.xpath("//a[@aria-labelledby=\"CardLink--7801364480090 Badge--7801364480090\"]");

    public SearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(Config.EXPLICIT_WAIT));
    }

    public void openSearchBar() {
        System.out.println("Search bar opened");
        try {
            wait.until(ExpectedConditions.elementToBeClickable(searchToggle)).click();
        } catch (Exception e) {
            System.out.println("Search toggle not found - trying direct input");
        }
    }

    public void typeQuery(String query) {
        System.out.println("Typed query: " + query);
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(searchInput));
        input.clear();
        input.sendKeys(query);
    }

    public void submitSearch() {
        System.out.println("Search submitted");
        driver.findElement(searchInput).sendKeys(Keys.RETURN);
    }

    public List<WebElement> waitForResults() {
        wait.until(ExpectedConditions.presenceOfElementLocated(searchResults));
        List<WebElement> results = driver.findElements(searchResults);
        System.out.println("Total results found: " + results.size());
        return results;
    }

    public void clickFirstResult() {
        System.out.println("Clicking first result...");
        WebElement firstLink = wait.until(
            ExpectedConditions.elementToBeClickable(firstResultLink)
        );
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", firstLink);
        System.out.println("First result clicked!");
    }

    public void search(String query) {
        openSearchBar();
        typeQuery(query);
        submitSearch();
    }
}