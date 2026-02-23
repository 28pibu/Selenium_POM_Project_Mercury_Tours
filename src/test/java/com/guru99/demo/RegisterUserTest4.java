package com.guru99.demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.Duration;

import java.io.InputStream;
import java.util.Properties;

/**
 * Self-contained test class for Mercury Tours registration.
 * Beginners can run this without needing BaseTest.java.
 */
public class RegisterUserTest4 {

    // WebDriver instance to control the browser
    private WebDriver driver;

    // Properties to hold configuration like URL
    private Properties config = new Properties();

    /**
     * Runs before each test method.
     * Initializes WebDriver and opens the website.
     */
    @BeforeMethod
    public void setUp() {
        loadConfig();                          // Load config from config.properties
        driver = new ChromeDriver();           // Launch Chrome browser
        driver.manage().window().maximize();   // Maximize browser window

        // Add this Implicit timeout line to "Wait up to 10 seconds when trying to find any element before throwing exception."
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get(config.getProperty("url")); // Navigate to URL from config
    }

    /**
     * Runs after each test method.
     * Closes the browser to clean up.
     */
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();                     // Close browser if initialized
        }
    }

    /**
     * Load configuration properties from config.properties
     */
    private void loadConfig() {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("config.properties")) {
            if (is == null) {
                throw new RuntimeException("config.properties not found");
            }
            config.load(is);
        } catch (Exception e) {
            throw new RuntimeException("Cannot load config.properties", e);
        }
    }

    /**
     * Test method to register a new user and verify the success message.
     * This version is beginner-friendly and uses step-by-step calls without chaining.
     */
    @Test
    public void testRegisterUser() {

        // Test data
        String firstName = "Pibushan";
        String lastName = "Krishnakumar";
        String phone = "0750305908";
        String email = "pibushan28@gmail.com";
        String country = "SRI LANKA";
        String username = "Admin";
        String password = "admin@123456";

        // Step 1: Open Home Page
        HomePage homePage = new HomePage(driver);

        // Step 2: Click Register link to go to Register Page
        RegisterPage registerPage = homePage.clickRegister();

        // Step 3: Fill registration form
        registerPage.setFirstName(firstName);
        registerPage.setLastName(lastName);
        registerPage.setPhone(phone);
        registerPage.setEmail(email);
        registerPage.selectCountry(country);
        registerPage.setUsername(username);
        registerPage.setPassword(password);

        // Step 4: Submit the form and get the success page
        RegisterSuccessPage successPage = registerPage.submit();

        // Step 5: Verify the salutation message
        String expectedMessage = "Dear " + firstName + " " + lastName + ",";
        String actualMessage = successPage.getSalutationMessage();
        Assert.assertEquals(actualMessage, expectedMessage);
    }
}
