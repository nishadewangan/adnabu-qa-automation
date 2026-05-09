package adnabu.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class DriverManager {

    private static WebDriver driver;

    //Private constructor - 
    //prevents object creation from outside
    private DriverManager() {}

    //Get driver - create new one if not exists
    public static WebDriver getDriver() {
        if (driver == null) {
            driver = createDriver();
            System.out.println("New driver created");
        }
        return driver;
    }

    //Create and configure new driver
    private static WebDriver createDriver() {

        // Automatically setup Chrome driver
        WebDriverManager.chromedriver().setup();

        // Set Chrome options
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1440,900");
        options.addArguments("--no-sandbox");
        options.addArguments("--incognito");

        // Create driver instance
        WebDriver newDriver = new ChromeDriver(options);

        // Set timeout values
        newDriver.manage().timeouts()
            .implicitlyWait(Duration.ofSeconds(Config.IMPLICIT_WAIT));

        newDriver.manage().timeouts()
            .pageLoadTimeout(Duration.ofSeconds(Config.PAGE_LOAD_TIMEOUT));

        return newDriver;
    }

    //Close and destroy driver
    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
            System.out.println("Driver closed");
        }
    }
}