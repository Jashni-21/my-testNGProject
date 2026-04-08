package testNGProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.LoginPage;

public class LoginTest {
  
	WebDriver driver;
      LoginPage loginPage;

      @BeforeMethod
      public void setup() {

         
          driver = new ChromeDriver();
          driver.manage().window().maximize();

          driver.get("https://practicetestautomation.com/practice-test-login/");

           loginPage = new LoginPage(driver);
      }

      // Test Case 1: Valid Login
      @Test(priority = 1)
      public void validLoginTest() {

          loginPage.login("student", "Password123");

          Assert.assertTrue(driver.getPageSource().contains("Logged In Successfully"));
      }

      // Test Case 2: Invalid Username
      @Test(priority = 2)
      public void invalidUsernameTest() {

          loginPage.login("wronguser", "Password123");

          String error = loginPage.getErrorMessage();

          Assert.assertTrue(error.contains("username is invalid"));
      }

      // Test Case 3: Invalid Password
      @Test(priority = 3)
      public void invalidPasswordTest() {

          loginPage.login("student", "wrongpassword");

          String error = loginPage.getErrorMessage();

          Assert.assertTrue(error.contains("password is invalid"));
      }

      // Test Case 4: Empty Login
      @Test(priority = 4)
      public void emptyLoginTest() {

          loginPage.clickLogin();

          String error = loginPage.getErrorMessage();

          Assert.assertTrue(error.length() > 0);
      }

      @AfterMethod
      public void tearDown() {

          driver.quit();
      }
  
}

