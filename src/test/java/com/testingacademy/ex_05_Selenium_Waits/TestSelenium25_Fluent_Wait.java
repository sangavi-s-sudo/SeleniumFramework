package com.testingacademy.ex_05_Selenium_Waits;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.function.Function;

public class TestSelenium25_Fluent_Wait {

@Test
    public void fluent_wait(){
    // <input type="email" class="text-input W(100%)" name="username" id="login-username" data-qa="hocewoqisi">
    FirefoxOptions firefoxOptions = new FirefoxOptions();
    firefoxOptions.addArguments("--incognito");
    firefoxOptions.addArguments("--start-maximized");

    // FindElement -> 1 element first web element
    // FindElements -> which can find multiple web elements

    WebDriver driver = new FirefoxDriver(firefoxOptions);
    driver.navigate().to("https://app.vwo.com");
    System.out.println(driver.getTitle());

    Assert.assertEquals(driver.getTitle(), "Login - VWO");
    Assert.assertEquals(driver.getCurrentUrl(), "https://app.vwo.com/#/login");


    // 1. Find the email inputbox and enter the email
    WebElement emailInputBox = driver.findElement(By.id("login-username"));
    emailInputBox.sendKeys("admin@admin.com");


    WebElement passwordInputBox = driver.findElement(By.name("password"));
    passwordInputBox.sendKeys("password@321");


    WebElement buttonSubmit = driver.findElement(By.id("js-login-btn"));
    buttonSubmit.click();


    // Explicit wait keep on checking for the webElements
    // while fluent wait comes and check within the given frequency
    // we wont use fluent wait in automation
    FluentWait<WebDriver> wait = new FluentWait<>(driver)
            .withTimeout(Duration.ofSeconds(10))// here within 10 seconds for every 2 seconds it will check for the element
            .pollingEvery(Duration.ofSeconds(2)).ignoring(NoSuchElementException.class);

    WebElement error_message = wait.until(new Function<WebDriver, WebElement>() {
        @Override
        public WebElement apply(WebDriver driver) {
            return driver.findElement(By.className("notification-box-description"));
        }
    });

    Assert.assertEquals(error_message.getText(), "Your email, password, IP address or location did not match");
    driver.quit();
}
}
