package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class ProductDetailsTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-features=PasswordManagerOnboarding");
        options.setExperimentalOption("prefs", java.util.Map.of(
                "credentials_enable_service", false,
                "profile.password_manager_enabled", false,
                "profile.password_manager_leak_detection", false
        ));

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("inventory_container")));
    }

    @Test
    public void openProductDetailsByClickingProductName() {
        driver.findElement(By.className("inventory_item_name")).click();

        WebElement productName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("inventory_details_name")));

        Assert.assertTrue(productName.isDisplayed(),
                "Product Details page should be displayed.");
    }

    @Test
    public void openProductDetailsByClickingProductImage() {
        driver.findElement(By.cssSelector(
                ".inventory_item_img a")).click();

        WebElement productName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("inventory_details_name")));

        Assert.assertTrue(productName.isDisplayed(),
                "Product Details page should be displayed after clicking the image.");
    }

    @Test
    public void verifyProductInformationDisplay() {
        driver.findElement(By.className("inventory_item_name")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("inventory_details_container")));

        String name = driver.findElement(
                By.className("inventory_details_name")).getText();

        String description = driver.findElement(
                By.className("inventory_details_desc")).getText();

        String price = driver.findElement(
                By.className("inventory_details_price")).getText();

        WebElement productImage = driver.findElement(
                By.cssSelector(".inventory_details_img"));

        Assert.assertFalse(name.isEmpty(),
                "Product name should not be empty.");

        Assert.assertFalse(description.isEmpty(),
                "Product description should not be empty.");

        Assert.assertFalse(price.isEmpty(),
                "Product price should not be empty.");

        Assert.assertTrue(productImage.isDisplayed(),
                "Product image should be displayed.");

        Assert.assertFalse(productImage.getAttribute("src").isEmpty(),
                "Product image should have a source.");
    }

    @Test
    public void verifyProductInformationMatchesSelectedProduct() {
        WebElement product = driver.findElement(
                By.className("inventory_item"));

        String expectedName = product.findElement(
                By.className("inventory_item_name")).getText();

        String expectedDescription = product.findElement(
                By.className("inventory_item_desc")).getText();

        String expectedPrice = product.findElement(
                By.className("inventory_item_price")).getText();

        product.findElement(By.className("inventory_item_name")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("inventory_details_container")));

        String actualName = driver.findElement(
                By.className("inventory_details_name")).getText();

        String actualDescription = driver.findElement(
                By.className("inventory_details_desc")).getText();

        String actualPrice = driver.findElement(
                By.className("inventory_details_price")).getText();

        Assert.assertEquals(actualName, expectedName,
                "Product name should match.");

        Assert.assertEquals(actualDescription, expectedDescription,
                "Product description should match.");

        Assert.assertEquals(actualPrice, expectedPrice,
                "Product price should match.");
    }

    @Test
    public void addProductToCartFromProductDetails() {
        driver.findElement(By.className("inventory_item_name")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("inventory_details_container")));

        By productButton = By.cssSelector(
                ".inventory_details_desc_container .btn_inventory");

        driver.findElement(productButton).click();

        wait.until(ExpectedConditions.textToBe(productButton, "Remove"));

        Assert.assertEquals(
                driver.findElement(productButton).getText(),
                "Remove");

        WebElement cartBadge = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("shopping_cart_badge")));

        Assert.assertEquals(cartBadge.getText(), "1");
    }

    @Test
    public void removeProductFromCartFromProductDetails() {
        driver.findElement(By.cssSelector(
                ".inventory_item button")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("shopping_cart_badge")));

        driver.findElement(By.className("inventory_item_name")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("inventory_details_container")));

        By productButton = By.cssSelector(
                ".inventory_details_desc_container .btn_inventory");

        wait.until(ExpectedConditions.textToBe(productButton, "Remove"));

        driver.findElement(productButton).click();

        wait.until(ExpectedConditions.textToBe(productButton, "Add to cart"));

        Assert.assertEquals(
                driver.findElement(productButton).getText(),
                "Add to cart");

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.className("shopping_cart_badge")));
    }

    @Test
    public void returnToProductsPageFromProductDetails() {
        driver.findElement(By.className("inventory_item_name")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("inventory_details_container")));

        driver.findElement(By.id("back-to-products")).click();

        wait.until(ExpectedConditions.urlContains("inventory.html"));

        WebElement productsPage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("inventory_container")));

        Assert.assertTrue(productsPage.isDisplayed(),
                "Application should return to the Products page.");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}