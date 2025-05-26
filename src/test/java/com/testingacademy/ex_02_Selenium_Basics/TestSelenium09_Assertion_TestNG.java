package com.testingacademy.ex_02_Selenium_Basics;

import io.qameta.allure.Description;
import static org.assertj.core.api.Assertions.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestSelenium09_Assertion_TestNG {
    @Description("Open the URL")
    @Test
    public void test_Selenium01() {

        WebDriver driver = new FirefoxDriver();
        driver.get("https://google.com");
// we can use any of the assertion methods
        Assert.assertEquals(driver.getCurrentUrl(),"https://www.google.com"); // this is testNg assertion


        // AssertJ Validation
        assertThat(driver.getCurrentUrl()).isNotBlank().isNotNull().isEqualTo("https://www.google.com/"); // this is assertJ assertion

        driver.quit();


    }

}
