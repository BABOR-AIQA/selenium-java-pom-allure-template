package com.companyname.project.tests;

import com.companyname.project.base.BaseTest;
import com.companyname.project.pages.LoginPage;
import com.companyname.project.utils.ConfigReader;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.InputStream;

@Epic("Authentication")
@Feature("Login")
public class LoginTests extends BaseTest {

    private JsonNode users() {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("testdata/user.json")) {
            return new ObjectMapper().readTree(is);
        } catch (Exception e) {
            throw new RuntimeException("Failed to read user.json", e);
        }
    }

    @Test(description = "Valid user should log in successfully")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Valid login")
    public void validLogin() {
        JsonNode valid = users().path("validUser");
        LoginPage lp = new LoginPage(driver, config.getExplicitWaitSec());
        // Navigate to form auth page
        driver.navigate().to(config.getBaseUrl() + "/login");
        lp.typeUsername(valid.path("username").asText())
          .typePassword(valid.path("password").asText())
          .submit();

        String flash = lp.getFlashMessage();
        Assert.assertTrue(flash.contains("You logged into a secure area!"));
    }

    @Test(description = "Invalid user should see error")
    @Severity(SeverityLevel.NORMAL)
    @Story("Invalid login")
    public void invalidLogin() {
        JsonNode invalid = users().path("invalidUser");
        LoginPage lp = new LoginPage(driver, config.getExplicitWaitSec());
        driver.navigate().to(config.getBaseUrl() + "/login");
        lp.typeUsername(invalid.path("username").asText())
          .typePassword(invalid.path("password").asText())
          .submit();

        String flash = lp.getFlashMessage();
        Assert.assertTrue(flash.toLowerCase().contains("your username is invalid") 
            || flash.toLowerCase().contains("your password is invalid"));
    }
}
