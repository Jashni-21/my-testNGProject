package testNGProject;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Dataprovider {

    WebDriver driver;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password, String expectedResult) {

        driver.get("https://demo.guru99.com/");

        // Click Agile Project
        driver.findElement(By.linkText("Agile Project")).click();

        // Enter Username (Correct Locator + DataProvider value)
        driver.findElement(By.name("uid")).clear();
        driver.findElement(By.name("uid")).sendKeys(username);

        // Enter Password (Correct Locator + DataProvider value)
        driver.findElement(By.name("password")).clear();
        driver.findElement(By.name("password")).sendKeys(password);

        // Click Login
        driver.findElement(By.name("btnLogin")).click();

        if (expectedResult.equals("valid")) {

            Assert.assertTrue(driver.getCurrentUrl().contains("Agile"),
                    "Login failed for valid credentials");

            driver.navigate().back();

        } else {

            Alert alert = driver.switchTo().alert();
            String alertText = alert.getText();

            System.out.println("Alert Text: " + alertText);

            Assert.assertTrue(alertText.toLowerCase().contains("not valid"),
                    "Wrong alert message");

            alert.accept();
        }
    }

    @DataProvider(name = "loginData")
    public Object[][] getData() {

        return new Object[][] {

                {"1303", "Guru99", "valid"},
                {"wrongUser", "Guru99", "invalid"},
                {"1303", "wrongPass", "invalid"},
                {"wrongUser", "wrongPass", "invalid"}
        };
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
