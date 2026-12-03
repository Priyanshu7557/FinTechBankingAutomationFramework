package com.priyanshu.qa.tests;
import com.priyanshu.qa.config.ConfigReader;
import com.priyanshu.qa.driver.DriverFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseTest {
    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverFactory.initializeDriver();
        DriverFactory.getDriver().get(ConfigReader.get("base.url"));
    }
    @AfterMethod(alwaysRun = true)
    public void tearDown() { DriverFactory.quitDriver(); }
}
