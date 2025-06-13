package com.testingacademy.ex_08_selenium_exceptions;

import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class Lab2_Selenium_StaleElement_part2 {
    @Test
    public void test_selenium_exceptions() {
        WebDriver driver = new FirefoxDriver();
        try {
            driver = new FirefoxDriver();
            driver.get("https://google.com");

            WebElement search_input_box = driver.findElement(By.id("APjFqb"));
            driver.navigate().refresh(); // after finding the element refresh the page
            // driver wil thank that element may or may not be available now
            // i have found the element before refresh so it will throw stale element exception
            search_input_box = driver.findElement(By.id("APjFqb"));

            search_input_box.sendKeys("Names google"+ Keys.ENTER);
        } catch (StaleElementReferenceException e) {

            System.out.println(e.getMessage());
        }

        driver.close();

    }
    // how to fix the stale element exception ?  Ans : using try catch block
    //but try catch will help in the way of not interrupting the code
    //But actual fix is we need to refind the element like the code written here in line 19

    // when the stale element exception occurs ?
    //1. try to find the element then when we loginned then new page occurs - now if we try to find the new element it shows stale element exception
    // when we load the page


    //
}
