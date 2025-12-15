package com.testingacademy.ex_03_Selenium_locators;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestSelenium19_Mini_Project2_TagName {

    @Owner("Sangavi")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Verify that the error message comes with invalid email on signup page.")
    @Test
    public void vwo_free_trail_error_verify() throws InterruptedException {

        FirefoxOptions firefoxOptions = new FirefoxOptions();
        firefoxOptions.addArguments("--start-maximized");

        WebDriver driver = new FirefoxDriver(firefoxOptions);
        driver.get("https://app.vwo.com");

        WebElement link = driver.findElement(By.cssSelector("a[data-qa='bericafeqo']"));
        link.click();

        System.out.println(driver.getCurrentUrl());
        Assert.assertTrue(driver.getCurrentUrl().contains("free-trial"));


        //<input
        // class="W(100%) Py(14px) input-text"
        // placeholder="name@yourcompany.com"
        // type="email" id="page-v1-step1-email"
        // name="email"
        // data-qa="page-su-step1-v1-email"
        // required=""
        // >

        WebElement enter_mail_id = driver.findElement(By.id("page-v1-step1-email"));
        enter_mail_id.sendKeys("abc");


//        <input
//        class="Cur(p) Flxs(0) M(0) Pos(r) T(2px)"
//        type="checkbox"
//        name="gdpr_consent_checkbox"
//        id="page-free-trial-step1-cu-gdpr-consent-checkbox"
//        value="true"
//        data-qa="page-free-trial-step1-gdpr-consent-checkbox"
//        data-gtm-form-interact-field-id="1">
        WebElement tick_check_box = driver.findElement(By.id("page-free-trial-step1-cu-gdpr-consent-checkbox" ));
        tick_check_box.click();


        //<button
        // type="submit"
        // class="button W(100%) btn-modal-form-submit"
        // data-qa="page-su-submit">Create a Free Trial Account
        // </button>

        WebElement select_button = driver.findElement(By.tagName("button"));
        select_button.click();

        Thread.sleep(3000);


//        <div
//        class="C($color-red) Fz($font-size-12) Trsp($Op) Trsdu(0.15s) Op(0) invalid-input+Op(1) invalid-reason">The email address you entered is incorrect.
//        </div>

        WebElement verify_text = driver.findElement(By.className("invalid-reason"));
        Assert.assertEquals(verify_text.getText(),"The email address you entered is incorrect.");

        driver.quit();
    }
}