package com.testingacademy.ex_05_Selenium_Waits;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class TestSelenium24_MiniProject4 {

    @Description("Verify  makemytrip opens with modal")
    @Test
    public void testCloseModal() {

        FirefoxOptions firefoxOptions = new FirefoxOptions();
        firefoxOptions.addArguments("--incognito");
        firefoxOptions.addArguments("--start-maximized");

        WebDriver driver = new FirefoxDriver(firefoxOptions);
        driver.navigate().to("https://www.makemytrip.com/");
        System.out.println(driver.getTitle());


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3)) ;
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@data-cy='closeModal']")));

        WebElement closeModel = driver.findElement(By.xpath("//span[@data-cy='closeModal']"));
        closeModel.click();

        driver.quit();

        WebDriverWait wait1 = new WebDriverWait(driver,Duration.ofSeconds(3));
        wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@data-cy='closeModal']")));
}
