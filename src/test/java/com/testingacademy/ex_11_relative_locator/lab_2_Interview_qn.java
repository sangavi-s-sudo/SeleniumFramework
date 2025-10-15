package com.testingacademy.ex_11_relative_locator;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import static org.openqa.selenium.support.locators.RelativeLocator.*;

public class lab_2_Interview_qn {

    @Test
    @Description("open the website , and check if the usrername  entered satisfies the error message via the Relative Locators")

    public void test_lab(){
        WebDriver driver = new FirefoxDriver();
        driver.get("https://codepen.io/AbdullahSajjad/full/LYGVRgK");
        driver.manage().window().maximize();


        // if we dont switch to iframe it will give error becoz button's xpath is under iframe
        driver.switchTo().frame("result");

        driver.findElement(By.xpath("//form[@id=\"form\"]/button")).click();


        // WebElement check_error_message_xpath = driver.findElement(By.xpath("//form[@id=\"form\"]/div/small"));
        // ABove line can be replicated by using the relative locator like given below (2 lines)
        // this wil be useful if interviewer asks try to find the xpath using relative locator

        WebElement below_element = driver.findElement(By.xpath("//input[@id=\"username\"]"));
        WebElement check_error_message_xpath = driver.findElement(with(By.tagName("small")).below(below_element));

        String error_message_text_verification = check_error_message_xpath.getText();

        Assert.assertEquals(error_message_text_verification,"Username must be at least 3 characters");


    }
}
