package demo.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.logging.Logger;

public class Base {
    protected static WebDriver driver;
    private static final String LOG_PATH = "build/chromedriver.log";
    private static final Logger logger = Logger.getLogger(Base.class.getName());

    @BeforeMethod
    public void setUp() {
        try {
            Files.createDirectories(Paths.get("build"));
        } catch (IOException e) {
            logger.warning("Could not create build directory");
        }

        initializeLogFile();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-blink-features=AutomationControlled");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        appendLog("WebDriver initialized");
        logger.info("WebDriver initialized");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            try {
                driver.quit();
                appendLog("WebDriver closed");
                logger.info("WebDriver closed");
            } catch (Exception e) {
                logger.severe("Error closing driver: " + e.getMessage());
            }
        }
    }

    private void initializeLogFile() {
        try {
            File logFile = new File(LOG_PATH);
            logFile.getParentFile().mkdirs();

            if (!logFile.exists()) {
                logFile.createNewFile();
            }

            try (FileWriter writer = new FileWriter(logFile, false)) {
                writer.write("ChromeDriver Log - " + LocalDateTime.now() + "\n");
                writer.flush();
            } catch (IOException e) {
                logger.severe("Error initializing log file: " + e.getMessage());
            }
        } catch (IOException e) {
            logger.severe("Could not create log file: " + e.getMessage());
        }
    }

    private void appendLog(String message) {
        try {
            try (FileWriter writer = new FileWriter(LOG_PATH, true)) {
                String logEntry = "[" +
                    LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")) +
                    "] " + message + "\n";
                writer.write(logEntry);
                writer.flush();
            }
        } catch (IOException e) {
            logger.severe("Could not append to log: " + e.getMessage());
        }
    }
}