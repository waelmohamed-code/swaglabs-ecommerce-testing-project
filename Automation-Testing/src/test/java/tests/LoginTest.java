package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @DataProvider(name = "loginData")
    public Object[][] loginData() {

        return new Object[][] {

            {
                "Valid Login",
                "standard_user",
                "secret_sauce",
                true,
                ""
            },

            {
                "Invalid Password",
                "standard_user",
                "wrong_password",
                false,
                "Epic sadface: Username and password do not match any user in this service"
            },

            {
                "Invalid Username",
                "wrong_user",
                "secret_sauce",
                false,
                "Epic sadface: Username and password do not match any user in this service"
            },

            {
                "Empty Username",
                "",
                "secret_sauce",
                false,
                "Epic sadface: Username is required"
            },

            {
                "Empty Password",
                "standard_user",
                "",
                false,
                "Epic sadface: Password is required"
            },

            {
                "Empty Username and Password",
                "",
                "",
                false,
                "Epic sadface: Username is required"
            },

            {
                "Locked Out User",
                "locked_out_user",
                "secret_sauce",
                false,
                "Epic sadface: Sorry, this user has been locked out."
            }
        };
    }

    @Test(dataProvider = "loginData")
    public void loginTest(
            String scenario,
            String username,
            String password,
            boolean expectedSuccess,
            String expectedMessage) {

        System.out.println("Running Test: " + scenario);

        driver.findElement(By.id("user-name"))
                .sendKeys(username);

        driver.findElement(By.id("password"))
                .sendKeys(password);

        driver.findElement(By.id("login-button"))
                .click();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10)
        );

        if (expectedSuccess) {

            wait.until(ExpectedConditions.urlContains("inventory.html"));

            Assert.assertTrue(
                    driver.getCurrentUrl().contains("inventory.html"),
                    "Login failed for: " + scenario
            );

            Assert.assertEquals(
                    driver.findElement(By.className("title")).getText(),
                    "Products"
            );

        } else {

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("[data-test='error']")
            ));

            String actualErrorMessage = driver.findElement(
                    By.cssSelector("[data-test='error']")
            ).getText();

            Assert.assertEquals(
                    actualErrorMessage,
                    expectedMessage,
                    "Unexpected error message for: " + scenario
            );

            Assert.assertFalse(
                    driver.getCurrentUrl().contains("inventory.html"),
                    "User should not access Products page: " + scenario
            );
        }
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}