package com.truchamp.mobile.page;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {


    // Example locators – replace with real IDs or XPaths captured via Appium Inspector
    @FindBy(id = "com.tvs.tvs_pgm_dev:id/username")
    private WebElement usernameField;

    @FindBy(id = "com.tvs.tvs_pgm_dev:id/password")
    private WebElement passwordField;

    @FindBy(id = "com.tvs.tvs_pgm_dev:id/login_button")
    private WebElement loginButton;

    public LoginPage(AppiumDriver driver) {

        PageFactory.initElements(driver, this);
    }

    /**
     * Perform login using provided credentials.
     */
    public void login(String username, String password) {
        usernameField.sendKeys(username);
        passwordField.sendKeys(password);
        loginButton.click();
    }
}
