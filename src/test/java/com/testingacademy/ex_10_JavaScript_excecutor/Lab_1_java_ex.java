package com.testingacademy.ex_10_JavaScript_excecutor;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;


// in console we can do the following operations
// window.scrollBy(0,500);
// document.URL;
public class Lab_1_java_ex {
    @Test
    public void java_exec(){
        WebDriver driver = new FirefoxDriver();
        // Interview Qn -> Without using driver.get() or driver.navigate().to()
        // Ans: We can use JavascriptExecutor class to do this

        JavascriptExecutor js =  (JavascriptExecutor) driver;
        js.executeScript("window.location='https://google.com'");
// --------------------------------------------------------------------------------------------

        driver.get("https://selectorshub.com/xpath-practice-page/");

        js.executeScript("window.scrollBy(0, 500);");

        String url = js.executeScript("return document.URL;").toString();
        String title = js.executeScript("return document.title;").toString();

        System.out.println(url);
        System.out.println(title);


}}
