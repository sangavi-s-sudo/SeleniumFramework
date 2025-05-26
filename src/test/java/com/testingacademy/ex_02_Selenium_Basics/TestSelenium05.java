package com.testingacademy.ex_02_Selenium_Basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TestSelenium05 {
    public static void main(String[] args) {
        // we wil be using this object

        WebDriver driver = new FirefoxDriver();
        driver.get("https://app.vwo.com");
        driver.quit();
    }

}
