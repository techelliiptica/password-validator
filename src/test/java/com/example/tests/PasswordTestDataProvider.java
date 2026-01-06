package com.example.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;

public class PasswordTestDataProvider {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        PageFactory.initElements(driver, this);
        driver.manage().window().maximize();
    }

    @FindBy(how = How.XPATH, using = "//input[@id='password']")
    WebElement password;
    @FindBy(how = How.XPATH, using = "//button[text()='Check']")
    WebElement checkBtn;
    @FindBy(how = How.XPATH, using = "//div[@id='result']")
    WebElement result;

    @DataProvider(name = "passwordTestData")
    public static Object[][] passwordTestData() {
        return new Object[][]{

                // ================= VALID PASSWORDS =================
                {"Aq7!xR2_", "Congratulations ! Password is valid!"},     // Valid
                {"M9@pL5#z", "Congratulations ! Password is valid!"},     // Valid
                {"Q2$wE8_rT", "Congratulations ! Password is valid!"},    // Valid
                {"Z!4mR7_p", "Congratulations ! Password is valid!"},     // Valid
                {"K@9xP2_m", "Congratulations ! Password is valid!"},     // Valid

                // ================= LENGTH VIOLATIONS =================
                {"A1!a", "Wrong Password ! Password must be between 8 and 15 characters."},                     // < 8 characters
                {"Ab1!xytPq9@RsLmStq", "Wrong Password ! Password must be between 8 and 15 characters."},         // > 15 characters

                // ================= MISSING CHARACTER TYPES =================
                {"abcdefg!", "Wrong Password ! Password must contain uppercase, lowercase, number and special character (!@#$%_)."},     // No uppercase, no number
                {"ABCDEFG1!", "Wrong Password ! Password must contain uppercase, lowercase, number and special character (!@#$%_)."},    // No lowercase
                {"Abcdefg!", "Wrong Password ! Password must contain uppercase, lowercase, number and special character (!@#$%_)."},     // No number
                {"Abcdefg1", "Wrong Password ! Password must contain uppercase, lowercase, number and special character (!@#$%_)."},     // No special character

                // ================= CONSECUTIVE LETTERS / NUMBERS =================
                {"Abc9!xR2", "Wrong Password ! Password cannot have consecutive letters or numbers like 'abc' or '123'."},     // Contains abc
                {"A1!x123Zp", "Wrong Password ! Password cannot have consecutive letters or numbers like 'abc' or '123'."},    // Contains 123
                {"QwE4!567", "Wrong Password ! Password cannot have consecutive letters or numbers like 'abc' or '123'."},    // Contains 567

                // ================= MONTH / DAY NAMES =================
                {"Mon@9aR2!", "Wrong Password ! Password cannot contain month or day names."},    // Day short name
                {"January1!A", "Wrong Password ! Password cannot contain month or day names."},   // Month full name
                {"Fri9!AbC2", "Wrong Password ! Password cannot have consecutive letters or numbers like 'abc' or '123'."},    // Day short name
                {"jan@A9R2!", "Wrong Password ! Password cannot contain month or day names."},    // Month short name (case-insensitive)

                // ================= MOBILE NUMBER =================
                {"A!1234567890a", "Wrong Password ! Password cannot have consecutive letters or numbers like 'abc' or '123'."}, // 10 consecutive digits
                {"Z@9876543210p", "Wrong Password ! Password cannot contain 10-digit mobile numbers."} // 10 consecutive digits
        };
    }

    @Test(dataProvider = "passwordTestData",
            dataProviderClass = PasswordTestDataProvider.class)
    public void validatePasswordTest(String passwordText, String expectedMessage) {
        driver.get("file:///D:/TECHELLIPTICA/password-validator/index.html");
        System.out.println("Page title is : " + driver.getTitle());
        Assert.assertEquals(driver.getTitle(), "Password Validator");

        password.sendKeys(passwordText);
        checkBtn.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOf(result));

        System.out.println(result.getText());
        String actualMessage = result.getText();
        Assert.assertEquals(actualMessage, expectedMessage);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}