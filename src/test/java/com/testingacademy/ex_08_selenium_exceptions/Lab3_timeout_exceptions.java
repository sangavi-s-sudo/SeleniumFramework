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

public class Lab3_timeout_exceptions {
    @Test
    public void test_selenium_exceptions() throws InterruptedException {
        WebDriver driver = new FirefoxDriver();
        driver.get("https://google.com");
// interview qn - hgow to get a timeout exception
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//textarea[@id='APjFqb']")));

        WebElement search_input_box = driver.findElement(By.xpath("//textarea[@id='APjFqb']"));
        //before we find the element , wait until  the element to be clicked
        search_input_box.sendKeys(("the testing academy")+ Keys.ENTER);
        Thread.sleep(2000);

        driver.close();
}}
