package com.companyname.project.base;

import com.companyname.project.drivers.DriverManager;
import com.companyname.project.utils.ConfigReader;
import io.qameta.allure.testng.AllureTestNg;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

@Listeners({AllureTestNg.class})
public abstract class BaseTest {

    protected WebDriver driver;
    protected static ConfigReader config;

    @BeforeSuite(alwaysRun = true)
    public void loadConfig() {
        config = new ConfigReader();
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverManager.initDriver(config.isHeadless());
        driver = DriverManager.getDriver();
        driver.manage().deleteAllCookies();
        driver.get(config.getBaseUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
