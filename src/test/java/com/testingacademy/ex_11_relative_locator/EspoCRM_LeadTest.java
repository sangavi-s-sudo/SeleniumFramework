package com.testingacademy.ex_11_relative_locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class EspoCRM_LeadTest {

    @Test
    public void createAndVerifyLead() {
        WebDriver driver = new FirefoxDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        driver.get("https://demo.us.espocrm.com/");
        driver.manage().window().maximize();

        // Step 1: Login
        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("btn-login")));
        loginButton.click();

        // Step 2: Click on Leads from left sidebar
        WebElement leadsIcon = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[@class='fas fa-address-card']")));
        leadsIcon.click();

        // Step 3: Wait for Leads page and click Create Lead
        WebElement createLeadButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[@data-name='create']")));
        createLeadButton.click();

        // Step 4: Fill Lead details
        // Wait for form to load
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='firstName']")));

        // Title dropdown
        WebElement titleDropdown = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[text()='Title']/following-sibling::div//div[contains(@class,'selectize-input')]")));
        titleDropdown.click();

        WebElement titleOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@class='selectize-dropdown-content']//div[text()='Mr.']")));
        titleOption.click();

        // Enter First Name and Last Name
        String firstName = "John";
        String lastName = "Doe123";  // Use unique name for testing
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstName"))).sendKeys(firstName);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("lastName"))).sendKeys(lastName);

        // Enter Email
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("emailAddress"))).sendKeys("john.doe@example.com");

        // Click Save
        WebElement saveBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@data-action='save']")));
        saveBtn.click();

        // Step 5: Navigate back to Leads list
        WebElement backToList = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[@data-action='navigateToList']")));
        backToList.click();

        // Step 6: Search for the newly created lead
        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@placeholder='Search']")));
        searchInput.clear();
        searchInput.sendKeys(lastName);

        WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@data-action='search']")));
        searchButton.click();

        // Step 7: Verify lead appears in the result
        WebElement searchResult = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[contains(@href, '#Lead/view') and contains(text(), '" + lastName + "')]")));
        Assert.assertTrue(searchResult.getText().contains(lastName), "Lead not found in search!");

        // Cleanup
        driver.quit();
    }
}

