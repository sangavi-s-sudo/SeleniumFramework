package com.testingacademy.ex_09_windows;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

//Task is
//        Search for the “macmini”
//Give me the list of the price → name
//ignore the price range, give me the lowest price in the first page.
public class Lab_3_task {

    @Test
    public void task_1() throws InterruptedException {

        WebDriver driver = new FirefoxDriver();
        driver.get("https://www.ebay.com/n/all-categories?_nkw=&_sacat=0&_from=R40&_trksid=m570.l1313");

        driver.manage().window().maximize();


        WebElement find_search_box = driver.findElement(By.xpath("//input[@name=\"_nkw\"]"));
        find_search_box.sendKeys("macmini"+ Keys.ENTER);

        Thread.sleep(5900);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            WebElement year2021Filter = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//span[text()='2021']/preceding-sibling::input\n")
            ));
            year2021Filter.click();
            System.out.println("Clicked on 2021 filter.");
        } catch (Exception e) {
            System.out.println("2021 filter not found.");
        }

        // Optional: wait again for results to refresh after filter
        Thread.sleep(3000);


    }
}
