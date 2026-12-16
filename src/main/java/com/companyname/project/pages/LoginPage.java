package com.companyname.project.pages;

import com.companyname.project.base.BasePage;
import com.companyname.project.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By username = By.id("username");
    private final By password = By.id("password");
    private final By loginBtn = By.cssSelector("button[type='submit']");
    private final By flash = By.id("flash");

    private final WaitUtils wait;

    public LoginPage(WebDriver driver, int waitSec) {
        super(driver);
        wait = new WaitUtils(driver, waitSec);
    }

    public LoginPage typeUsername(String user) {
        wait.visible(username).clear();
        driver.findElement(username).sendKeys(user);
        return this;
    }

    public LoginPage typePassword(String pass) {
        wait.visible(password).clear();
        driver.findElement(password).sendKeys(pass);
        return this;
    }

    public void submit() {
        wait.clickable(loginBtn).click();
    }

    public String getFlashMessage() {
        return wait.visible(flash).getText();
    }
}
