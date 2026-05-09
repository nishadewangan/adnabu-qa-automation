package adnabu.pages;

import adnabu.utils.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PasswordPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    //XPath Locators
    private final By passwordInput = By.xpath(
        "//input[@id='password']"
    );

    private final By submitButton = By.xpath(
        "//button[@type='submit']"
    );

    private final By passwordForm = By.xpath(
        "//form[@action='/password']"
    );

    public PasswordPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver,Duration.ofSeconds(Config.EXPLICIT_WAIT));
    }

    //Open store URL
    public void open() {
        driver.get(Config.STORE_URL);
        System.out.println("Opened URL: " + Config.STORE_URL);
    }

    //Check if password page is visible
    public boolean isPasswordPageShown() {
        try {
            wait.until(
                ExpectedConditions.presenceOfElementLocated(passwordForm)
            );
            System.out.println("Password page detected");
            return true;
        } catch (Exception e) {
            System.out.println("Password page NOT detected");
            return false;
        }
    }

    //Type password in input field
    public void enterPassword(String password) {
        wait.until(
            ExpectedConditions.elementToBeClickable(passwordInput)
        ).sendKeys(password);
        System.out.println("Password entered");
    }

    //Click submit button
    public void clickSubmit() {
        wait.until(
            ExpectedConditions.elementToBeClickable(submitButton)
        ).click();
        System.out.println("Submit button clicked");
    }

    //Complete store unlock in one method
    public void unlockStore() {
        open();
        if (isPasswordPageShown()) {
            enterPassword(Config.STORE_PASSWORD);
            clickSubmit();
            System.out.println("Store unlocked successfully!");
        } else {
            System.out.println("No password needed, store already open");
        }
    }
}