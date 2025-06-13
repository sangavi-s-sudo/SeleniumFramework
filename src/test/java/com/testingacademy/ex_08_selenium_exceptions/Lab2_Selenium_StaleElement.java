package com.testingacademy.ex_08_selenium_exceptions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class Lab2_Selenium_StaleElement {
    @Test
    public void test_selenium_exceptions() {
        WebDriver driver = new FirefoxDriver();
        driver.get("https://google.com");

        WebElement search_input_box = driver.findElement(By.id("APjFqb"));

        search_input_box.sendKeys("Names google"+ Keys.ENTER);

        driver.close();

    }
}
