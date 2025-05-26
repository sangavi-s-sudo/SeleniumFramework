package com.testingacademy.ex_02_Selenium_Basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class TestSelenium12_Navigation_GET_NAVIGATETO {
    @Test
    public void test_Selenium(){
        WebDriver driver = new FirefoxDriver();
        driver.get("https://google.com");

        //  Use Navigation Commands
        // driver.get("url") -> Navigate to a URL


        // Use navigation methods
        driver.navigate().to("https://bing.com");
        driver.navigate().back();
        driver.navigate().refresh();
        driver.navigate().forward();

        // note: driver.navigate().to and  driver.get() is same
        // but the only differnec is driver.navigate() can go back , forward and refresh the browser.
        // driver.get() can only go to a URL
        // driver.navigate() can do more than driver.get() like back, forward, refresh

        driver.quit();
    }
}
