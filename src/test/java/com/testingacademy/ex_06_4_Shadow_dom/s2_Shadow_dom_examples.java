package com.testingacademy.ex_06_4_Shadow_dom;
import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;


public class s2_Shadow_dom_examples {

    @Test(groups = "QA")
    @Description("Test Js executor")
    public void test_Js() throws Exception {

        WebDriver driver = new FirefoxDriver();
        driver.get("https://selectorshub.com/xpath-practice-page/");
        driver.manage().window().maximize();

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500);");
        js.executeScript("window.scrollBy(0,500);");
        String url = js.executeScript("return document.URL").toString();
        String title = js.executeScript("return document.title").toString();
        System.out.println(url);
        System.out.println(title);
        driver.close();


    }

}
