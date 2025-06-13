package com.testingacademy.ex_07_Actions_Class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.io.File;
import java.time.Duration;

public class Lab7_fileUpload {
    @Test
    public void test_fileupload() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        // Open BrowserStack App Automate Dashboard
        driver.get("https://app-automate.browserstack.com/dashboard/v2/getting-started");

        // If login is required, insert code to handle login here

        // Wait for Upload App button and click
        WebElement uploadButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type='file']")));

        // Replace with your APK file path
        File apkFile = new File("/Users/sangavi.s/Documents/SeleniumFramework/src/1719125784_VLC-Android-1.9.0-ARMv7.apk");
        uploadButton.sendKeys(apkFile.getAbsolutePath());

        // Wait for the upload success and bs:// link to appear
        WebElement bsUrlElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[contains(text(),'bs://')]")));

        String bsUrl = bsUrlElement.getText();
        System.out.println("Uploaded APK BS URL: " + bsUrl);


    }
}
