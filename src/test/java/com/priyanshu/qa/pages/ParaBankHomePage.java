package com.priyanshu.qa.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ParaBankHomePage extends BasePage {
    private final By username = By.name("username");
    private final By password = By.name("password");
    private final By loginButton = By.cssSelector("#loginPanel input.button");
    private final By loginPanel = By.id("loginPanel");
    private final By error = By.cssSelector("#rightPanel .error");

    public boolean isLoginPanelDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(loginPanel)).isDisplayed();
    }
    public void login(String user, String pass) {
        WebElement userField = wait.until(ExpectedConditions.visibilityOfElementLocated(username));
        userField.clear(); userField.sendKeys(user);
        WebElement passField = driver.findElement(password);
        passField.clear(); passField.sendKeys(pass);
        driver.findElement(loginButton).click();
    }
    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(error)).getText();
    }
}
