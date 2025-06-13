package com.testingacademy.ex_10_JavaScript_excecutor;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class Lab_2_Shadow_DOM {

    @Test
    public void test_js() throws InterruptedException {
        WebDriver driver = new FirefoxDriver();

        driver.get("https://selectorshub.com/xpath-practice-page/");
        driver.manage().window().maximize();

        Thread.sleep(3000);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement inputboxPizza = (WebElement) js.executeScript("return document.querySelector(\"div#userName\").shadowRoot.querySelector('div#app2').shadowRoot.querySelector('#pizza');");
        inputboxPizza.sendKeys("farmhouse");


    }
}
