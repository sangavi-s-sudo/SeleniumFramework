package com.testingacademy.ex_11_relative_locator;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import static org.openqa.selenium.support.locators.RelativeLocator.*;

public class lab_1_RL {
    @Test
    @Description("In this website -> check the years of experience and click the right side of the elememt which is the checkbox")
    public void test_relative_locator(){
        WebDriver driver = new FirefoxDriver();
        driver.get("https://awesomeqa.com/practice.html");
        driver.manage().window().maximize();

        WebElement span_element = driver.findElement(By.xpath("//span[text()=\"Years of Experience\"]"));

        driver.findElement((with(By.id("exp-3")).toRightOf(span_element))).click();
        // Clicks the element with id 'exp-1' that is located to the right of the 'Years of Experience' label using relative locator
        // NOte: In the webTable we have used following/preceding sibling but not used the exact locator like this (By.id("exp-3"))
        // but in relative locator we have to use the locator of that element
    }
}
