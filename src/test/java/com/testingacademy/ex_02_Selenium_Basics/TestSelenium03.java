package com.testingacademy.ex_02_Selenium_Basics;

import io.qameta.allure.Description;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class TestSelenium03 {
    @Description("Open the App.vwo.com and Get the title")
    @Test
    public void test_Selenium01() {

        //In Case of **Selenium 3 **
                //to download the driver and set the path by using System.getProperty method in Java.
        //System.getProperty("webdriver.gecko.driver","/path/geckdriver");


        // but  in Selenium 4 it is not required to download the driver. They have selenium manager
        // Selenium Manager is a  utility - Which can download the driver automaticially
        // which can even start and stop itself.
        FirefoxDriver driver = new FirefoxDriver();
        driver.get("https://google.com");        // You need to setup the Driver(browser)
        //System.getProperty("webdriver.gecko.driver","/path/geckdriver");
    }
}
