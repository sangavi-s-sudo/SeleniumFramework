package com.testingacademy.ex_08_selenium_exceptions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import java.util.NoSuchElementException;

public class Lab1_exception {
    @Test
    public void test_selenium_exceptions() {
        WebDriver driver = new FirefoxDriver();
        driver.get("https://app.vwo.com/");
        System.out.println("Start of program");
        // driver.findElement(By.id("sangavi"));
        // org.openqa.selenium.NoSuchElementException: no such element
        // Unable to locate element: #sangavi
        // this is the exception we got

        try {
            driver.findElement(By.id("sangavi"));
        } catch (NoSuchElementException e) {
            System.out.println("Element ila");
        }


        driver.get("https://google.com"); // this line can't be exceuted as there is an exception in the above line
        // so to execute this line we use try catch above


    }
}
