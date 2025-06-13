package com.testingacademy.ex_06_2_WebTables;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;
// to print all the datas in rows and columns
// and to pront where the Hellen Bennet belongs to whihc country

public class Webtables_02_static {

    @Test(groups = "QA")
    @Description("Test Case Description")
    public void test_web_table_login() throws Exception {

        WebDriver driver = new FirefoxDriver();
        driver.get("https://awesomeqa.com/webtable.html");
        driver.manage().window().maximize();

        // this is the xpath to reach to the particular element ->  //table[@id="customers"]/tbody/tr[5]/td[2]
// first figure it out how we can navigate to each rows and columns

        // then we divided the xpath into 3 parts

        //xpath - //table[@id="customers"]/tbody/tr[
        // i
        // ]/td[
        // j
        // ]


        String first_part = "//table[@id=\"customers\"]/tbody/tr[";
        String second_part = "]/td[";
        String third_part = "]";

        int row = driver.findElements(By.xpath("//table[@id=\"customers\"]/tbody/tr")).size();  // gives total no of rows
        int col = driver.findElements(By.xpath("//table[@id=\"customers\"]/tbody/tr[2]/td")).size(); // from any of the row no   we can find total no of columns


        // for loop is to print each element in every rows
        // here i =2 -> becoz we dont need header
        // Note : we don't have index concept (ie) to start with 0) becoz it is a table concept
        // i is the row and j corresponds to column

        for (int i = 2; i <= row; i++) {
            for (int j = 1; j <= col; j++) {
                String dynamic_path = first_part + i + second_part + j + third_part;
//                System.out.println(dynamic_path);
                String data = driver.findElement(By.xpath(dynamic_path)).getText();
//                System.out.println(data);

                if(data.contains("Helen Bennett")){
                    String country_path = dynamic_path+"/following-sibling::td";
                    String country_text = driver.findElement(By.xpath(country_path)).getText();
                    System.out.println("------");
                    System.out.println("Helen Bennett is In - " + country_text);

                }

            }
        }


        driver.quit();
        // It will close all the tabs. - session id == null


    }

}
