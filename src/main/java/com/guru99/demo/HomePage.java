package com.guru99.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.io.InputStream;
import java.util.Properties;

public class HomePage {

    // WebDriver instance to interact with browser
    private WebDriver driver;

    // Properties object to store element locators
    private Properties prop = new Properties();

    // Constructor initializes WebDriver and loads locators from properties file
    public HomePage(WebDriver driver) {
        this.driver = driver;
        loadProperties("HomePage.properties"); // Load locators from HomePage.properties
    }

    // Click on the "Register" link in homepage menu
    public RegisterPage clickRegister() {
        // Find element using locator from properties and click
        driver.findElement(By.linkText(prop.getProperty("register.menu.element"))).click();
        // Return a new RegisterPage object (POM concept)
        return new RegisterPage(driver);
    }

    // Load locators from a .properties file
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
