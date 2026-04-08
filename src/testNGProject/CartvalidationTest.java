package testNGProject;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class CartvalidationTest {

    WebDriver driver;
    SoftAssert softAssert;

    String selectedProductName;
    String selectedProductPrice;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();
        softAssert = new SoftAssert();
    }

    @Test
    public void addProductToCartAndValidate() {

        // 1. Open Amazon
        driver.get("https://www.amazon.in");

        // 2. Search product
        driver.findElement(By.id("twotabsearchtextbox"))
                .sendKeys("Samsung Galaxy S23");
        driver.findElement(By.id("nav-search-submit-button"))
                .click();

        // 3. Select first product
        WebElement firstProduct =
                driver.findElement(By.xpath("//*[@id=\"a-autoid-1-announce\"]"));

        selectedProductName = firstProduct.getText();
        firstProduct.click();

        // 4. Switch to new tab
        Set<String> windows = driver.getWindowHandles();
        for (String window : windows) {
            driver.switchTo().window(window);
        }

        // 5. Add to cart
        driver.findElement(By.id("add-to-cart-button")).click();

        // 6. Go to cart
        driver.findElement(By.xpath("//*[@id=\"nav-cart\"]")).click();

        // 7. Validate cart count
        WebElement cartCount =
                driver.findElement(By.xpath("//*[@id=\"sc-subtotal-label-activecart\"]"));

        softAssert.assertEquals(
                cartCount.getText().trim(),
                "Subtotal (1 item):",
                "Cart count mismatch"
        );

        // 8. Assert all
        softAssert.assertAll();
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
