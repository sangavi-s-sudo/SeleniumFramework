package com.testingacademy.ex_02_Selenium_Basics;

import io.qameta.allure.Description;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestSelenium03 {
    @Description("Open the App.vwo.com and Get the title")
    @Test
    public void test_Selenium01() {
        FirefoxDriver driver = new FirefoxDriver();
        driver.get("https://google.com");        // You need to setup the Driver(browser)
        //System.getProperty("webdriver.gecko.driver","/path/geckdriver");
    }
}
