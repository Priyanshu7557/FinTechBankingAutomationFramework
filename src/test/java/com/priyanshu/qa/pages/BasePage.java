package com.priyanshu.qa.pages;
import com.priyanshu.qa.config.ConfigReader;
import com.priyanshu.qa.driver.DriverFactory;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class BasePage {
    protected final WebDriver driver = DriverFactory.getDriver();
    protected final WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getInt("explicit.wait.seconds")));
}
