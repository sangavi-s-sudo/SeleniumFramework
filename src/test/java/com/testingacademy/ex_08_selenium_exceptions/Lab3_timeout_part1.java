package com.testingacademy.ex_08_selenium_exceptions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class Lab3_timeout_part1 {
    @Test
    public void test_selenium_exceptions() throws InterruptedException {
        WebDriver driver = new FirefoxDriver();
        driver.get("https://google.com");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//textarea[@id='ABC']")));
        // within 5 secs it  tries to find the element, As the element is not found within the time it throws .TimeoutException:



        driver.close();
    }
}
//why we won't get no element exception ?
// here we are checking for the visibility of element and time is completed - so we are getting timeout exception
// IN case if we search for  element in  case if the element is not found it throws no element found exception
