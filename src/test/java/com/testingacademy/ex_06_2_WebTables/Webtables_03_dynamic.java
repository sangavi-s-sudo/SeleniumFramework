package com.testingacademy.ex_06_2_WebTables;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import java.util.List;

public class Webtables_03_dynamic {
    @Test(groups = "QA")
    @Description("Test Case Description")
    public void test_web_table_login() {

        WebDriver driver = new FirefoxDriver();
        driver.get("https://awesomeqa.com/webtable1.html");
        driver.manage().window().maximize();

        // Find the xPath for the WebTable
        // -> //table[@summary="Sample Table"]

        WebElement table = driver.findElement(By.xpath("//table[@summary='Sample Table']/tbody"));


        // rows and columns
        List<WebElement> rows_tables = table.findElements(By.tagName("tr"));

        for (int i = 0; i < rows_tables.size(); i++) {
            List<WebElement> col = rows_tables.get(i).findElements(By.tagName("td"));
            for (WebElement c : col) {
                System.out.println(c.getText());
            }


        }
    }
}