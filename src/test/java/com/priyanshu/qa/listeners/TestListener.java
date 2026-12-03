package com.priyanshu.qa.listeners;
import com.priyanshu.qa.driver.DriverFactory;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {
    @Override
    public void onTestFailure(ITestResult result) {
        try {
            WebDriver driver = DriverFactory.getDriver();
            if (driver instanceof TakesScreenshot shot) {
                File source = shot.getScreenshotAs(OutputType.FILE);
                Files.createDirectories(Path.of("screenshots"));
                String name = result.getMethod().getMethodName().replaceAll("[^a-zA-Z0-9-_]", "_");
                Files.copy(source.toPath(), Path.of("screenshots", name + ".png"), StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (Exception e) { System.err.println("Screenshot capture failed: " + e.getMessage()); }
    }
}
