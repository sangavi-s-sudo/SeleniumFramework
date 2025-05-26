package com.testingacademy.ex_02_Selenium_Basics;

import io.qameta.allure.Description;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class TestSelenium08_Maximize_Minimize {
    @Description("Open the URL")
    @Test
    public void test_Selenium01() {
        WebDriver driver = new FirefoxDriver();
        driver.get("https://google.com");

 //       driver.manage().window().maximize();   //--> while running it will automatically maximize the window
        driver.manage().window().minimize();   //--> while running it will automatically minimize the window



        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());
        System.out.println(driver.getPageSource());


        driver.quit();

    }
}
