package com.testingacademy.ex_06_2_WebTables;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import java.util.List;

public class WebTables_04_orangeHrm {

    @Test(groups = "QA")
    @Description("Test Case Description")
    public void test_web_table_login1_static() throws InterruptedException {

        WebDriver driver = new FirefoxDriver();
        driver.get("https://awesomeqa.com/hr/web/index.php/auth/login");
        driver.manage().window().maximize();

        // Login using XPath
        driver.findElement(By.xpath("//input[@name='username']")).sendKeys("admin");
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("Hacker@4321");
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        // Wait for login to complete and page to load
        Thread.sleep(3000);

        // Navigate to Employee List page directly (requires login)
        driver.get("https://awesomeqa.com/hr/web/index.php/pim/viewEmployeeList");
        Thread.sleep(3000); // Wait for table to load


/// Locate all rows in the table using XPath
        List<WebElement> rows = driver.findElements(By.xpath("//div[@class='oxd-table-body']/div[@class='oxd-table-card']"));

        // Iterate through rows and print each cell
        for (int i = 1; i <= rows.size(); i++) {
            List<WebElement> cells = rows.get(i).findElements(By.xpath(".//div[@class='oxd-table-cell oxd-padding-cell']"));
            System.out.print("Row " + (i ) + ": ");
            for (WebElement cell : cells) {
                System.out.print(cell.getText() + " | ");
            }
            System.out.println();
        }

        driver.quit();
    }
}