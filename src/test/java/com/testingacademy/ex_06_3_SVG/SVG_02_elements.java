package com.testingacademy.ex_06_3_SVG;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import java.util.List;
// problem statement is go to flipkart and search macmini in search input box and click search button
public class SVG_02_elements {

    public class TestSelenium23 {

        @Test(groups = "QA")
        @Description("Test Case Description")
        public void test_web_table_login(){
            WebDriver driver = new FirefoxDriver();
            driver.get("https://www.flipkart.com/");
            driver.manage().window().maximize();


             driver.findElement(By.name("q")).sendKeys("macmini");
            List<WebElement> click_search = driver.findElements(By.xpath("*[local-name()='svg']"));
            click_search.get(0).click();
        }
    }
}
