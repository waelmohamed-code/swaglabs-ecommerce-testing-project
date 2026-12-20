package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class ProductsTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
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
    public void verifyProductsPageDisplay() {
        List<WebElement> products =
                driver.findElements(By.className("inventory_item"));

        Assert.assertTrue(products.size() > 0,
                "Products should be displayed on the Products page.");
    }

    @Test
    public void verifyProductInformationDisplay() {
        List<WebElement> products =
                driver.findElements(By.className("inventory_item"));

        Assert.assertTrue(products.size() > 0);

        for (WebElement product : products) {
            String name = product.findElement(
                    By.className("inventory_item_name")).getText();

            String price = product.findElement(
                    By.className("inventory_item_price")).getText();

            WebElement productImage =
                    product.findElement(By.cssSelector(".inventory_item_img img"));

            Assert.assertFalse(name.isEmpty(),
                    "Product name should not be empty.");

            Assert.assertFalse(price.isEmpty(),
                    "Product price should not be empty.");

            Assert.assertTrue(productImage.isDisplayed(),
                    "Product image should be displayed.");

            Assert.assertFalse(productImage.getAttribute("src").isEmpty(),
                    "Product image should have a source.");
        }
    }

    @Test
    public void sortProductsByNameAscending() {
        new Select(driver.findElement(By.className("product_sort_container")))
                .selectByValue("az");

        List<String> actualNames = driver.findElements(
                By.className("inventory_item_name"))
                .stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());

        List<String> expectedNames = new ArrayList<>(actualNames);
        Collections.sort(expectedNames);

        Assert.assertEquals(actualNames, expectedNames);
    }

    @Test
    public void sortProductsByNameDescending() {
        new Select(driver.findElement(By.className("product_sort_container")))
                .selectByValue("za");

        List<String> actualNames = driver.findElements(
                By.className("inventory_item_name"))
                .stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());

        List<String> expectedNames = new ArrayList<>(actualNames);
        expectedNames.sort(Collections.reverseOrder());

        Assert.assertEquals(actualNames, expectedNames);
    }

    @Test
    public void sortProductsByPriceLowToHigh() {
        new Select(driver.findElement(By.className("product_sort_container")))
                .selectByValue("lohi");

        List<Double> actualPrices = driver.findElements(
                By.className("inventory_item_price"))
                .stream()
                .map(element -> Double.parseDouble(
                        element.getText().replace("$", "")))
                .collect(Collectors.toList());

        List<Double> expectedPrices = new ArrayList<>(actualPrices);
        Collections.sort(expectedPrices);

        Assert.assertEquals(actualPrices, expectedPrices);
    }

    @Test
    public void sortProductsByPriceHighToLow() {
        new Select(driver.findElement(By.className("product_sort_container")))
                .selectByValue("hilo");

        List<Double> actualPrices = driver.findElements(
                By.className("inventory_item_price"))
                .stream()
                .map(element -> Double.parseDouble(
                        element.getText().replace("$", "")))
                .collect(Collectors.toList());

        List<Double> expectedPrices = new ArrayList<>(actualPrices);
        expectedPrices.sort(Collections.reverseOrder());

        Assert.assertEquals(actualPrices, expectedPrices);
    }

    @Test
    public void addProductToCart() {
        By productButton = By.cssSelector(".inventory_item button");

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
    public void removeProductFromCart() {
        By productButton = By.cssSelector(".inventory_item button");

        driver.findElement(productButton).click();

        wait.until(ExpectedConditions.textToBe(productButton, "Remove"));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("shopping_cart_badge")));

        driver.findElement(productButton).click();

        wait.until(ExpectedConditions.textToBe(productButton, "Add to cart"));

        Assert.assertEquals(
                driver.findElement(productButton).getText(),
                "Add to cart");

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.className("shopping_cart_badge")));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}