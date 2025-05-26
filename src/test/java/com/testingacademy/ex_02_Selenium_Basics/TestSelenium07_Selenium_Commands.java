package com.testingacademy.ex_02_Selenium_Basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class TestSelenium07_Selenium_Commands {

    @Test
    public void test_method(){
        WebDriver driver = new FirefoxDriver();
        driver.get("https://google.com");
// we have below three methods like
        System.out.println(driver.getTitle());  // used to get the title
        System.out.println(driver.getCurrentUrl()); // used to get the current url
        System.out.println(driver.getPageSource());// used to get the source code of the page

        driver.quit(); // used to close the browser and session id created
    }
}
