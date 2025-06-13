package com.testingacademy.ex_07_Actions_Class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class Lab6_FileUpload {
    @Test
    public void test_fileupload() {
        WebDriver driver = new FirefoxDriver();
        driver.get("https://awesomeqa.com/selenium/upload.html");

        WebElement fileToUpload = driver.findElement(By.name("fileToUpload"));

        String working_dir = System.getProperty("user.dir"); // this is the best practice to get the path instead of hradcoding the path
        // This JVM will takle care
        System.out.println(working_dir);

        String total_path_of_file = working_dir+ "/src/test/java/com/testingacademy/ex_07_Actions_Class/Data.txt";
        fileToUpload.sendKeys(total_path_of_file); // in this line we are uploading the file

        driver.findElement(By.name("submit")).click(); // we are clickiing the upload file button
        driver.close();
    }
}
