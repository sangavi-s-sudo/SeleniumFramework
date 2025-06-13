package com.testingacademy.ex_06_4_Shadow_dom;
import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;


public class s1_Shadow_dom {

    @Test(groups = "QA")
    @Description("Test Js executor")
    public void test_Js() throws Exception {

        WebDriver driver = new FirefoxDriver();
        driver.get("https://selectorshub.com/xpath-practice-page/");
        driver.manage().window().maximize();

//        WebElement pizza  = driver.findElement(By.xpath("//input[@id='pizza']"));
//        pizza.sendKeys("farmhouse"); --> throws error with Unable to locate element: //input[@id='pizza']

        // As this is shadow DOM Xpath can't be find by using webElement locators normally
        // now we need to execute Xpath/JS code to find the element
        // So we use JS executor --> which allows you to execute a jS code within the context of the page

        JavascriptExecutor js = (JavascriptExecutor) driver;
        //js.executeScript("alert('Hello ji')");
        //js.executeScript("document.title"); // will print in console
// refer JS executor in selenium  notes


        // executeScriptis used to execute  any type of JS code .



        // now we need to scroll the page till the element reaches the username input box
        // for that we can JS executor a function named arguments[0].scrollIntoView
        // here arguments[0] replaces the div_to_scroll


        WebElement div_to_scroll = driver.findElement(By.xpath("//div[@id=\"userName\"]"));
        js.executeScript("arguments[0].scrollIntoView(true)",div_to_scroll);

        Thread.sleep(3000);

        WebElement input_box = (WebElement) js.executeScript("return document.querySelector(\"div#userName\").shadowRoot.querySelector(\"div#app2\").shadowRoot.querySelector(\"#pizza\");");
        // Here whatever the elemnt is returning we are  typecasting to (WebElement) which is expicit casting
        input_box.sendKeys("farmHouse");

        driver.close();


        }

}
