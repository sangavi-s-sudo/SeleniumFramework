package com.testingacademy.ex_09_windows;
// important interview qn

// what is iframe ? It will have a website within website. Used for displaying ads.
// Within the parent iframe we have n no of child iframes.

// let's take an example of parent iframe having button 1 and in that child iframe has button2 .
// now if i want to click on button 2 - switch to child iframe . then we need to use a function for switching ==> driver.switchto().frame(id or name)


// question
//Navigate to the url - driver.get("https://app.vwo.com/#/test/ab/13/heatmaps/1?token=eyJhY2NvdW50X2lkIjo2NjY0MDAsImV4cGVyaW1lbnRfaWQiOjEzLCJjcmVhdGVkX29uIjoxNjcxMjA1MDUwLCJ0eXBlIjoiY2FtcGFpZ24iLCJ2ZXJzaW9uIjoxLCJoYXNoIjoiY2IwNzBiYTc5MDM1MDI2N2QxNTM5MTBhZDE1MGU1YTUiLCJzY29wZSI6IiIsImZybiI6ZmFsc2V9&isHttpsOnly=1");

//Move to the element of variation 1 -> Hover it -> click on it

//Switch to the next window -

//wait for 15 seconds to load the page.

//Switch to the iframe -> Clickmap button

//Click on the clickmap button.


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;
import java.util.Set;

public class Lab_2_interview_qn {

    @Test
    public void interview_qn() throws InterruptedException {
        WebDriver driver = new FirefoxDriver();

        driver.get("https://app.vwo.com/#/test/ab/13/heatmaps/1?token=eyJhY2NvdW50X2lkIjo2NjY0MDAsImV4cGVyaW1lbnRfaWQiOjEzLCJjcmVhdGVkX29uIjoxNjcxMjA1MDUwLCJ0eXBlIjoiY2FtcGFpZ24iLCJ2ZXJzaW9uIjoxLCJoYXNoIjoiY2IwNzBiYTc5MDM1MDI2N2QxNTM5MTBhZDE1MGU1YTUiLCJzY29wZSI6IiIsImZybiI6ZmFsc2V9&isHttpsOnly=1");

        driver.manage().window().maximize();

        Thread.sleep(5000);
        String parentWindowHandle = driver.getWindowHandle();
        System.out.println("Parent value -> "+parentWindowHandle);

        List<WebElement> list_heatMaps = driver.findElements(By.xpath("//div[@class=\"screenshot-thumb\"]"));

// we cannot directly click in this becoz we need to hover on this
// for hovering use actions class
        Actions actions = new Actions(driver);
        actions.moveToElement(list_heatMaps.get(1)).click().build().perform();

        Thread.sleep(15000);

        Set<String> allHandles = driver.getWindowHandles();
        System.out.println(allHandles);

        for(String handle :allHandles ){
            if (!handle.equals(parentWindowHandle)){
                driver.switchTo().window(handle);
                driver.switchTo().frame("heatmap-iframe");// if we dont switch  to iframe it will give unable to locate element
                // becoz it is  under this iframe . so we have to switch to iframe // to identify this we can use selectorsHub plugin
                WebElement click_map_button = driver.findElement(By.xpath("//span[@data-qa=\"refoyekife\"]"));
                click_map_button.click();
            }
        }

    }
}
