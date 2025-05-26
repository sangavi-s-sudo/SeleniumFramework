package com.testingacademy.ex_02_Selenium_Basics;

import org.openqa.selenium.firefox.FirefoxDriver;

public class TestSelenium13_NOHTTPP {
    public static void main(String[] args) {
        FirefoxDriver driver = new FirefoxDriver();
//        driver.get("bing.com"); // without https -> it wont work
        driver.get("https://bing.com"); // HTTPs is important.

        driver.quit();
    }
}
