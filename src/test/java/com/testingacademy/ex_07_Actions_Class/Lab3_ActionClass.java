package com.testingacademy.ex_07_Actions_Class;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class Lab3_ActionClass {

    @Test
    public void test_actiomns_class() throws InterruptedException {
        WebDriver driver = new FirefoxDriver();
        driver.get("https://www.makemytrip.com/");
        driver.manage().window().maximize();

// wait until the modal is loaded
        WebDriverWait close_pop_up = new WebDriverWait(driver, Duration.ofSeconds(5));
        close_pop_up.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@data-cy='closeModal']")));


        // This will close the modal
        WebElement model = driver.findElement(By.xpath("//span[@data-cy='closeModal']"));
        model.click();

        // Click on the 'From' city input container to reveal the textbox
        WebElement fromCity = driver.findElement(By.id("fromCity"));
        fromCity.click();

        // Locate the actual input box that appears
        WebElement inputField = driver.findElement(By.xpath("//input[@placeholder='From']"));

        // Enter city code and press Enter
        inputField.sendKeys("IXC");
        Thread.sleep(2000);  // Let dropdown load
        inputField.sendKeys(Keys.ARROW_DOWN);
        inputField.sendKeys(Keys.ENTER);

        Thread.sleep(3000);

        driver.close();
    }
}
