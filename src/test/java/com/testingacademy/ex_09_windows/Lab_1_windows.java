package com.testingacademy.ex_09_windows;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import java.util.Set;

public class Lab_1_windows {

    @Test
    public void lab_windows(){
        WebDriver driver = new FirefoxDriver();
        driver.get("https://the-internet.herokuapp.com/windows");
        driver.manage().window().maximize();

        String parent = driver.getWindowHandle(); // here a unique session id will be assigned when the tab is opened.
        System.out.println(parent); // it will print the session id

        WebElement source = driver.findElement(By.xpath("//a[@href=\"/windows/new\"]"));
        source.click();

        Set<String> windowHandles = driver.getWindowHandles(); // this will return all the session id of all opened tabs
        System.out.println(windowHandles);

        //Now i want to switc to second/new  tab and verify
        // for that we can use for each loop

        for (String handles: windowHandles) {
            driver.switchTo().window(handles);
            if(driver.getPageSource().contains("New Window")){
                System.out.println("Test case passed");
            }
        }

        driver.switchTo().window(parent); // now it wil go to parent tab from second tab
        driver.close();
    }
}
