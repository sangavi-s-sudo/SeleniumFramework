package com.testingacademy.ex_03_Selenium_locators;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.Assert;
import org.testng.annotations.Test;
// In Selenium, a WebElement is an object that represents an HTML element on a web page.
// It is the core interface for interacting with page elements — once located,
// a WebElement allows you to perform actions like clicking, typing, reading text, or checking attributes.
public class TestSelenium17_Project_Locators_Selenium_ID_CLASSNAME_NAME {
    @Description("TC#1 - Verify that with invalid login, error message is displayed!")
    @Owner("Sangavi")
    @Severity(SeverityLevel.BLOCKER)
    @Test
    public void test_vwo_login_invalid_login() throws InterruptedException {
        FirefoxOptions firefoxOptions = new FirefoxOptions();
        firefoxOptions.addArguments("--start-maximized");

        WebDriver driver = new FirefoxDriver(firefoxOptions);
        driver.get("https://app.vwo.com");

        //        driver.manage().window().maximize(); two ways to maximize the windows size

// whart to do here
        // Step 1 - Find the EMAIL ID input box and enter the admin@admin.com.
        // Step 2 - Find the Password input box  and enter the 1234.
        // Step 3 - Find the Submit box and click on the button.
        // Step 4 - Wait some time.
        // Step 5 - Verify the message error message.


        //<input
        // type="email"
        // class="text-input W(100%)"
        // name="username"
        // id="login-username"
        // data-qa="hocewoqisi"
        // >
        // here we have 6 attributes

        // here is is unique becoz login-username value is found only once

        WebElement email_input_box = driver.findElement(By.id("login-username")); // this is hpow the webdriver will find the elements

        email_input_box.sendKeys("admin@admin.com");// used to send some data
        // here we are using the sendkeys method to send the data to the input box


//<input type="password" class="text-input W(100%)" name="password" id="login-password" data-qa="jobodapuxe">
        WebElement password_input_box = driver.findElement(By.name("password"));
        password_input_box.sendKeys("abc12343");


        //<button
        // type="submit"
        // id="js-login-btn"
        // class="btn btn--positive btn--inverted W(100%) H(48px) Fz(16px)"
        // onclick="login.login(event)"
        // data-qa="sibequkica"
        // >


        // we should not use class as unique identifier -> it is actually dynamic in nature whihc means width changes when you open in different apps like mobile, ipad etc
        // anything which is getting changed dynamically is not a good idea to use it as unique identifier


        WebElement button_submit = driver.findElement(By.id("js-login-btn"));
        button_submit.click();

        // step -> wait for sometime

        Thread.sleep(3000);


        // Step 5 - Verify the message error message.

        // <div
        // class="notification-box-description"  --> it is not dynamic
        // id="js-notification-box-msg"
        // data-qa="rixawilomi">Your email, password, IP address or location did not match
        // </div>

        WebElement error_message = driver.findElement(By.className("notification-box-description"));
        System.out.println(error_message.getText());

        Assert.assertEquals(error_message.getText(), "Your email, password, IP address or location did not match");

        driver.quit();

    }
}