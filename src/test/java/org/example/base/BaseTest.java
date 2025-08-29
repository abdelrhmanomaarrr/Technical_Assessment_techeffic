package org.example.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.example.utils.ExtentReportManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;
import java.time.Duration;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Base64;

public class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;

    private static final String DEFAULT_BROWSER = "chrome";
    private static final String BASE_URL = "https://automationexercise.com/";
    private static final int IMPLICIT_WAIT = 10;
    private static final int EXPLICIT_WAIT = 15;

    @BeforeSuite
    public void setUpSuite() {
        ExtentReportManager.initReports();
    }

    @AfterSuite
    public void tearDownSuite() {
        ExtentReportManager.flushReports();
    }

    @BeforeMethod
    @Parameters({"browser"})
    public void setUp(String browser) {
        if (browser == null) {
            browser = DEFAULT_BROWSER;
        }

        initializeDriver(browser.toLowerCase());
        configureDriver();
        navigateToBaseUrl();
        initializeWait();
    }

    private void initializeDriver(String browser) {
        switch (browser) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--disable-notifications");
                chromeOptions.addArguments("--disable-popup-blocking");
                driver = new ChromeDriver(chromeOptions);
                break;
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;
            case "edge":
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                break;
            default:
                throw new IllegalArgumentException("Browser not supported: " + browser);
        }
    }

    private void configureDriver() {
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(IMPLICIT_WAIT));
        driver.manage().deleteAllCookies();
    }

    private void navigateToBaseUrl() {
        driver.get(BASE_URL);
    }

    private void initializeWait() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_WAIT));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    protected WebDriver getDriver() {
        return driver;
    }

    protected WebDriverWait getWait() {
        return wait;
    }

    public String captureScreenshot() {
        try {
            TakesScreenshot screenshot = (TakesScreenshot) driver;
            byte[] screenshotBytes = screenshot.getScreenshotAs(OutputType.BYTES);
            return Base64.getEncoder().encodeToString(screenshotBytes);
        } catch (Exception e) {
            System.out.println("Failed to capture screenshot: " + e.getMessage());
            return "";
        }
    }
}
