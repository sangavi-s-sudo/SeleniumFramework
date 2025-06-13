package com.testingacademy.ex_06_1_Input_Select_Alerts_Radio_Checkbox;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class TestSelenium27_Select_Static {
    public static void main(String[] args) {

        FirefoxDriver driver = new FirefoxDriver();
        driver.get("https://the-internet.herokuapp.com/dropdown");
        System.out.println(driver.getTitle());
        driver.manage().window().maximize();



        WebElement element_select = driver.findElement(By.id("dropdown"));
        Select select = new Select(element_select); // to select any option in the dropdown we have select class
//        select.selectByIndex(1);
//        select.selectByVisibleText("Option 1");
        select.selectByValue("2"); // it will select option 2

    }
}
// but there is also may be an option that dropdown will be dynamically
//there we can't use select class .
//For that we should use Javascript executors and actions classes.