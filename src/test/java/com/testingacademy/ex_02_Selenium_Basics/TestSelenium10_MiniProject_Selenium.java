package com.testingacademy.ex_02_Selenium_Basics;

import io.qameta.allure.Description;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
// the project is open this https://katalon-demo-cura.herokuapp.com and check the "CURA Healthcare Service" text is present in that page

public class TestSelenium10_MiniProject_Selenium extends CommonToALL{

    @Description("Open the URL")
    @Test
    public void test_Selenium01(){
        WebDriver driver = new FirefoxDriver();

        openBrowser(driver, "https://katalon-demo-cura.herokuapp.com");

        if (driver.getPageSource().contains("CURA Healthcares Service")) {
            System.out.println("Testcase Passed!");
            Assert.assertTrue(true);
        } else {
            Assert.fail("CURA Healthcare Service text is not visible");
            //throw new Exception("CURA Healthcare Service text is not visible");
        }
        driver.get("dcew");
        driver.getPageSource().contains("wedf");
        driver.manage().window().maximize();
        driver.getCurrentUrl();



        closeBrowser(driver);


    }

}