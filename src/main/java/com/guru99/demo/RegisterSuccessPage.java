package com.guru99.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.io.InputStream;
import java.util.Properties;

public class RegisterSuccessPage {

    // WebDriver to interact with the browser
    private WebDriver driver;

    // Properties object to store locators
    private Properties prop = new Properties();

    // Constructor initializes WebDriver and loads locators from properties file
    public RegisterSuccessPage(WebDriver driver) {
        this.driver = driver;
        loadProperties("RegisterSuccessPage.properties");
    }

    // Get the salutation message displayed after successful registration
    public String getSalutationMessage() {
        return driver.findElement(
                By.xpath(prop.getProperty("salutation.Message.element"))
        ).getText(); // Return the text from the element
    }

    // Load element locators from a properties file
    private void loadProperties(String fileName) {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream(fileName)) {
            if (is == null) { // Check if file exists
                throw new RuntimeException(fileName + " not found");
            }
            prop.load(is); // Load properties into prop object
        } catch (Exception e) {
            throw new RuntimeException("Cannot load " + fileName, e);
        }
    }
}
