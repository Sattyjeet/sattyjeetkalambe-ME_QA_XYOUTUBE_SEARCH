package demo.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.util.logging.Level;
import java.util.logging.Logger;

public class Base {
    protected WebDriver driver;
    private static final Logger logger = Logger.getLogger(Base.class.getName());

    @BeforeMethod
    public void setUp() {
        try {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");
            options.addArguments("--disable-blink-features=AutomationControlled");
            options.addArguments("user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36");
            
            LoggingPreferences logPrefs = new LoggingPreferences();
            logPrefs.enable(LogType.DRIVER, Level.ALL);
            logPrefs.enable(LogType.BROWSER, Level.ALL);
            options.setCapability("goog:loggingPrefs", logPrefs);
            
            driver = new ChromeDriver(options);
            logger.info("WebDriver initialized");
        } catch (Exception e) {
            logger.severe("Failed to initialize WebDriver: " + e.getMessage());
            throw e;
        }
    }

    @AfterMethod
    public void tearDown() {
        try {
            if (driver != null) {
                driver.quit();
                logger.info("WebDriver closed");
            }
        } catch (Exception e) {
            logger.severe("Error closing WebDriver: " + e.getMessage());
        }
    }
}