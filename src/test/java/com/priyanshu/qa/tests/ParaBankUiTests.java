package com.priyanshu.qa.tests;
import com.priyanshu.qa.pages.ParaBankHomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ParaBankUiTests extends BaseTest {
    @Test
    public void loginPanelShouldBeVisible() {
        Assert.assertTrue(new ParaBankHomePage().isLoginPanelDisplayed());
    }
    @Test
    public void invalidLoginShouldShowError() {
        ParaBankHomePage page = new ParaBankHomePage();
        page.login("invalid_user_qa", "invalid_password_qa");
        Assert.assertFalse(page.getErrorMessage().isBlank());
    }
}
