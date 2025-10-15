package com.testingacademy.ex_04_Selenium_XPATH;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

//Project Mini - Katalon Login Scenario
//https://katalon-demo-cura.herokuapp.com/
//
public class TestSelenium21_MiniProject_3 {


    @Owner("Pramod")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify that with valid email, pass, appointment page is loaded")
    @Test
    public void test_katalon_login() {
        WebDriver driver = new FirefoxDriver();
        driver.get("https://katalon-demo-cura.herokuapp.com/");
        driver.manage().window().maximize();


        WebElement make_appontment_button = driver.findElement(By.xpath("//*[@id='btn-make-appointment']"));
        make_appontment_button.click();
        //*[contains(test(),"Make"]

//        WebElement  add_username = driver.findElement(By.xpath("//*[@id='txt-username']"));
//        add_username.sendKeys("John Doe");
//
//        WebElement add_password = driver.findElement(By.xpath("//*[@id='txt-password']"));
//        add_password.sendKeys("ThisIsNotAPassword");

// assume that id is not present. Then we can use below list of elements to find the Xpath
        List<WebElement> username_input_box_xpath_placeholder = driver.findElements(By.xpath("//input[@placeholder='Username']"));
        username_input_box_xpath_placeholder.get(1).sendKeys("John Doe"); // get(1) is to find the xpath for 2nd placeholder as we have 2 placeholderss

        List<WebElement> password_input_box = driver.findElements(By.xpath("//input[@placeholder='Password']"));
        password_input_box.get(1).sendKeys("ThisIsNotAPassword");

        WebElement click_login_button = driver.findElement(By.xpath("//*[@id='btn-login']"));
        click_login_button.click();

        System.out.println(driver.getCurrentUrl());

        Assert.assertTrue(driver.getCurrentUrl().contains("#appointment"));


        driver.quit();
    }
}

//<div class="oxd-input-group__label-wrapper" data-v-2fe357a6=""><i class="oxd-icon bi-person oxd-input-group__label-icon" data-v-013b3fcc="" data-v-2fe357a6=""></i><label class="oxd-label" data-v-81397e1a="" data-v-2fe357a6="">Username</label></div>
// a[text()="oxd-icon"]



//div[@id="divUserName"]/child::input
