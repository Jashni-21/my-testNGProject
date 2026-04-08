package testNGProject;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Amazoncartvalidation {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setup() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @Test
    public void validateCartFunctionality() {

        // 1️⃣ Open Amazon
        driver.get("https://www.amazon.in");

        // 2️⃣ Search product
        driver.findElement(By.id("twotabsearchtextbox"))
                .sendKeys("Samsung Galaxy S23");

        driver.findElement(By.id("nav-search-submit-button"))
                .click();
        WebElement Product =
                driver.findElement(By.xpath("//*[@id=\"a-autoid-1-announce\"]"));

        Product.click();
        
           

        String productName = Product.getText();
        Product.click();

        // 4️⃣ Switch to new tab properly
        String mainWindow = driver.getWindowHandle();

        Set<String> windows = driver.getWindowHandles();
        for (String window : windows) {
            if (!window.equals(mainWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }

        // 5️⃣ Wait and click Add to Cart
        WebElement addToCartButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("add-to-cart-button")
                )
        );

        addToCartButton.click();

        // 6️⃣ Validate cart badge count = 1
        WebElement cartCount = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("nav-cart-count")
                )
        );

        Assert.assertEquals(cartCount.getText(), ("1"),
                "Cart count is incorrect!");

        // 7️⃣ Open cart
        driver.findElement(By.id("nav-cart")).click();

        // 8️⃣ Validate product exists in cart
        WebElement cartProduct = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//span[@class='a-truncate-cut']")
                )
        );

        Assert.assertTrue(
                cartProduct.getText().contains(productName.substring(0, 10)),
               ( "Product name mismatch in cart!")
        );

        System.out.println("✅ Amazon cart validation successful!");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}


