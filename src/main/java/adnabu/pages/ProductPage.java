package adnabu.pages;

import adnabu.utils.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // ✅ XPath Locators
    private final By addToCartBtn = By.xpath(
        "//button[@name='add']"
    );

    private final By cartDrawer = By.xpath(
        "//div[contains(@class,'cart-notification')] | " +
        "//div[contains(@class,'cart-drawer')]"
    );

    private final By cartCount = By.xpath(
        "//span[contains(@class,'cart-count-bubble')]" +
        "//span[@aria-hidden='true']"
    );

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver,
                          Duration.ofSeconds(Config.EXPLICIT_WAIT));
    }

    //Click Add to Cart button
    public void clickAddToCart() {
        WebElement btn = wait.until(
            ExpectedConditions.elementToBeClickable(addToCartBtn)
        );
        btn.click();
        System.out.println("Add to Cart button clicked");
    }

    //Verify product was added to cart
    public boolean isItemAddedToCart() {

        // Check 1: Cart drawer opened?
        try {
            wait.until(
                ExpectedConditions.visibilityOfElementLocated(cartDrawer)
            );
            System.out.println("Cart drawer visible - item added");
            return true;
        } catch (Exception e) {
            System.out.println("Cart drawer not found, checking count...");
        }

        // Check 2: Cart count greater than 0?
        try {
            WebElement badge = wait.until(
                ExpectedConditions.presenceOfElementLocated(cartCount)
            );
            String count = badge.getText().trim();
            System.out.println("Cart count: " + count);
            return !count.isEmpty() && Integer.parseInt(count) > 0;
        } catch (Exception e) {
            System.out.println("Cart count not found");
        }

        // Both checks failed
        return false;
    }
}