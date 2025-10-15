package com.testingacademy.ex_02_Selenium_Basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

// can we change the drivers in between ?
public class TestSelenium11_Change_Driver {
    public static void main(String[] args) {

        //    ChromeDriver driver = new ChromeDriver();
        // driver = new FirefoxDriver();
// Above is not possible, we can create a new driver object and assign it to the same variable.


        WebDriver driver1 = new ChromeDriver();
        driver1 = new FirefoxDriver();
        driver1 = new EdgeDriver();



    }

    //That's why webDriver is used'


}
