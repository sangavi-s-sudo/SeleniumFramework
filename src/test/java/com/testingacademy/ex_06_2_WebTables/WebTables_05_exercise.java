package com.testingacademy.ex_06_2_WebTables;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class WebTables_05_exercise {

    @Test(groups = "QA")
    @Description("Test Case Description")
        public void test_web_table_login1_static() throws InterruptedException {
            WebDriver driver = new FirefoxDriver();
            driver.get("https://awesomeqa.com/hr/web/index.php/auth/login");

            driver.manage().window().maximize();

            WebElement enter_username = driver.findElement(By.xpath("//input[@name=\"username\"]"));
            enter_username.sendKeys("admin");

            WebElement enter_password = driver.findElement(By.xpath("//input[@name=\"password\"]"));
            enter_password.sendKeys("Hacker@4321");


            WebElement click_login = driver.findElement(By.xpath("//button[@type=\"submit\"]"));
            click_login.click();


        Thread.sleep(3000);

        // Navigate to Employee List page directly (requires login)
        driver.get("https://awesomeqa.com/hr/web/index.php/pim/viewEmployeeList");
        Thread.sleep(3000);


        // div[text()='0274123']/ancestor::div[contains(@class,'oxd-table-row')]//i[contains(@class,'bi-trash')]
            driver.close();
        }
    }

