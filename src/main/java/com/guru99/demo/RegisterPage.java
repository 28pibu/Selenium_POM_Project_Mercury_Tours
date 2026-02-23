package com.guru99.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

import java.io.InputStream;
import java.util.Properties;

public class RegisterPage {

    // WebDriver to interact with browser
    private WebDriver driver;

    // Properties object to store element locators
    private Properties prop = new Properties();

    // Constructor initializes WebDriver and loads locators from RegisterPage.properties
    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        loadProperties("RegisterPage.properties");
    }

    // Set First Name field
    public RegisterPage setFirstName(String value) {
        driver.findElement(By.name(prop.getProperty("first.name.element"))).sendKeys(value);
        return this; // Return current page object for method chaining
    }

    // Set Last Name field
    public RegisterPage setLastName(String value) {
        driver.findElement(By.name(prop.getProperty("last.name.element"))).sendKeys(value);
        return this;
    }

    // Set Phone field
    public RegisterPage setPhone(String value) {
        driver.findElement(By.name(prop.getProperty("phone.element"))).sendKeys(value);
        return this;
    }

    // Set Email field
    public RegisterPage setEmail(String value) {
        driver.findElement(By.name(prop.getProperty("email.element"))).sendKeys(value);
        return this;
    }

    // Select Country from dropdown
    public RegisterPage selectCountry(String value) {
        new Select(driver.findElement(By.name(prop.getProperty("country.dropdown.element"))))
                .selectByVisibleText(value);
        return this;
    }

    // Set Username field
    public RegisterPage setUsername(String value) {
        driver.findElement(By.name(prop.getProperty("user.name.element"))).sendKeys(value);
        return this;
    }

    // Set Password and Confirm Password fields
    public RegisterPage setPassword(String value) {
        driver.findElement(By.name(prop.getProperty("password.element"))).sendKeys(value);
        driver.findElement(By.name(prop.getProperty("confirm.password.element"))).sendKeys(value);
        return this;
    }

    // Click Submit button and navigate to RegisterSuccessPage
    public RegisterSuccessPage submit() {
        driver.findElement(By.name(prop.getProperty("submit.button.element"))).click();
        return new RegisterSuccessPage(driver);
    }

    // Load locators from properties file
    private void loadProperties(String fileName) {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream(fileName)) {
            if (is == null) { // Check if file exists
                throw new RuntimeException(fileName + " not found");
            }
            prop.load(is); // Load file into Properties object
        } catch (Exception e) {
            throw new RuntimeException("Cannot load " + fileName, e);
        }
    }
}
