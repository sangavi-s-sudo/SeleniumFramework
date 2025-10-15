package com.testingacademy.ex_11_relative_locator;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import java.util.List;

import static org.openqa.selenium.support.locators.RelativeLocator.*;

public class Lab_3_real_example {
    @Test
    public void Relative_locator() throws InterruptedException {
        WebDriver driver = new FirefoxDriver();
        driver.get("https://www.aqi.in/real-time-most-polluted-city-ranking");
        driver.manage().window().maximize();

        WebElement search_box = driver.findElement(By.xpath("//input[@placeholder='Search']"));
        search_box.sendKeys("india"+ Keys.ENTER);

        Thread.sleep(3000);

        List<WebElement> locations = driver.findElements(By.xpath("//div[contains(@class,'location-name')]/p"));

        for (WebElement location : locations){

            String rank = driver.findElement(with(By.tagName("p")).toLeftOf(location)).getText();
            String AQI = driver.findElement(with(By.tagName("span")).toRightOf(location)).getText();



            System.out.println("|" + rank + "|"+ location.getText() + "|" + AQI + "|");
        }
    }
}
