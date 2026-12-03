package com.priyanshu.qa.driver;
import com.priyanshu.qa.config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public final class DriverFactory {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();
    private DriverFactory() {}
    public static void initializeDriver() {
        String browser = ConfigReader.get("browser").toLowerCase();
        boolean headless = ConfigReader.getBoolean("headless");
        switch (browser) {
            case "chrome" -> {
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--window-size=1440,1000");
                if (headless) options.addArguments("--headless=new");
                DRIVER.set(new ChromeDriver(options));
            }
            case "firefox" -> {
                FirefoxOptions options = new FirefoxOptions();
                if (headless) options.addArguments("-headless");
                DRIVER.set(new FirefoxDriver(options));
            }
            default -> throw new IllegalArgumentException("Use browser=chrome or browser=firefox");
        }
    }
    public static WebDriver getDriver() {
        if (DRIVER.get() == null) throw new IllegalStateException("Driver not initialized");
        return DRIVER.get();
    }
    public static void quitDriver() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            try { driver.quit(); } finally { DRIVER.remove(); }
        }
    }
}
