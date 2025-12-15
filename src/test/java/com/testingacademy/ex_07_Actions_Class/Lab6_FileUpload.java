package com.testingacademy.ex_07_Actions_Class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class Lab6_FileUpload {
    @Test
    public void test_fileupload() throws InterruptedException {
        WebDriver driver = new FirefoxDriver();
        driver.get("https://awesomeqa.com/selenium/upload.html");

        WebElement fileToUpload = driver.findElement(By.name("fileToUpload"));

        String total_path_of_file = "/Users/sangavi.s/Downloads/apiKey.txt";
        fileToUpload.sendKeys(total_path_of_file); // in this line we are uploading the file

        Thread.sleep(3000);
        driver.findElement(By.name("submit")).click(); // we are clickiing the upload file button
    }
}
