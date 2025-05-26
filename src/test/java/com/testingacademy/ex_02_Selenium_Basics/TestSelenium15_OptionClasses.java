package com.testingacademy.ex_02_Selenium_Basics;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class TestSelenium15_OptionClasses {
    public static void main(String[] args) throws InterruptedException {
        FirefoxOptions firefoxOptions = new FirefoxOptions();
        // we have EdgeOptions, ChromeOptions, SafariOptions

        //firefoxOptions-> It will help you set the options to browsers
        // window - size
        // headless mode - there is not UI -> advantage - Fast Execution
        // full UI mode - default - UI browser
        // incognito mode - switch
        // start Max
        // add extensions - browsers
        // 100 + others , https , http
        // localstorage, download ?

//In Selenium, the Options class is used to customize and configure the behavior of a web browser before launching it. Each browser (Chrome, Firefox, Edge, etc.) has its own Options class.

//🔧 Common Uses of Options Class:
//Start browser in headless mode (no GUI).
//Disable extensions or notifications.
//Add arguments (like incognito, full screen).
//Set user-agent.
//Set a custom download directory.
//Accept insecure certificates.


//        edgeOptions.addArguments("--window-size=1280,720");
        firefoxOptions.addArguments("--window-size=800,600"); // this will open the browser in this specified six=ze
        firefoxOptions.addArguments("--incognito"); // this will open the browser in the incognito mode
        firefoxOptions.addArguments("--start-maximized"); // this will open the browser in the maximized mode
        firefoxOptions.addArguments("--headless"); // this will open the browser in the headless mode

        FirefoxDriver driver = new FirefoxDriver(firefoxOptions); // Written to quit it

        Thread.sleep(5000);
        driver.quit();


    }
}
