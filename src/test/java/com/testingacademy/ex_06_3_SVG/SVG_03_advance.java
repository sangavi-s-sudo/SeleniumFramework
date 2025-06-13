package com.testingacademy.ex_06_3_SVG;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import java.util.List;

public class SVG_03_advance {

    @Test(groups = "QA")
    @Description("Test Case Description")
    public void test_web_table_login() throws Exception {

        WebDriver driver = new FirefoxDriver();
        driver.get("https://www.amcharts.com/svg-maps/?map=india");
        driver.manage().window().maximize();

        // //*[local-name()='svg']/*[name()='g'][7]/*[name()='g']/*[name()='g']/*[name()='path']
        // first to find svg
        // in that we have 19 g's (under 7th g) -> we have two further g's
        // then we have path which will give 36 states

        List<WebElement> states = driver.findElements(By.xpath("//*[local-name()='svg']/*[name()='g'][7]/*[name()='g']/*[name()='g']/*[name()='path']"));

        for (WebElement state : states){
            System.out.println(state.getAttribute("aria-label"));  // this is the custom label for naming the states. so we can use getAttribute

            // if the state is tripura clicked that state
            if(state.getAttribute("aria-label").contains("Tripura")){
                state.click();
            }
        }
    }
}
