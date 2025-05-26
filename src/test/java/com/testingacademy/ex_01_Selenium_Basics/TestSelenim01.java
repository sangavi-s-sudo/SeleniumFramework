package com.testingacademy.ex_01_Selenium_Basics;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;


public class TestSelenim01 {

    @Test
    public void seleniumTest(){
        FirefoxDriver driver = new FirefoxDriver();
        driver.get("https://sdet.live");
        driver.quit();
        System.out.println("Selenium Test");
    }


}
