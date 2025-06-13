package com.testingacademy.ex_08_selenium_exceptions;

import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;
// how to fix the timeout exception in Lab3_timeout_part1
// using try catch
public class Lab3_timeout_part1_fix {
    @Test
    public void test_selenium_exceptions_fix() throws InterruptedException {
        WebDriver driver = null;
        try {
            driver = new FirefoxDriver();
            driver.get("https://google.com");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//textarea[@id='ABC']")));

        } catch (TimeoutException e) {
            System.out.println("HEYY");
            System.out.println(e.getMessage());
        }

        driver.close();
    }
}

// note: timeout exception happens when we use WebDriverWait