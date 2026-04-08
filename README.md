# Selenium Automation Testing Project

## Project Overview

This project is an "Automation Testing Framework" developed using "Selenium WebDriver with TestNG".
It follows the "Page Object Model (POM)" design pattern to maintain clean and reusable code.

The project automates different web functionalities like login validation, cart validation, loan processes, and assertions.


##  Technologies Used

* Java
* Selenium WebDriver
* TestNG
* Eclipse IDE


##  Project Structure
testNGProject
src/
 ├── pages/
 │    └── LoginPage.java
 │
 ├── testNGProject/
 │    ├── Amazoncartvalidation.java
 │    ├── AssertEquals.java
 │    ├── Carloan.java
 │    ├── CartvalidationTest.java
 │    ├── Dataprovider.java
 │    ├── Homeloan.java
 │    ├── Loginpagetest.java
 │    ├── LoginTest.java
 │    ├── Personalloan.java
 │    └── Softassertequals.java




##  Features

*  Login functionality automation using Page Object Model
*  Amazon cart validation testing
*  Loan modules automation:

  * Car Loan
  * Home Loan
  * Personal Loan
    
*  Data-driven testing using TestNG DataProvider
*  Hard Assertions (AssertEquals)
*  Soft Assertions (SoftAssert)
*  Modular and reusable test design



##  How to Run the Project

1. Open project in Eclipse
2. Right-click on any test class inside `testNGProject`
3. Click:

   Run As → TestNG Test


##  Setup Instructions

1. Install Java (JDK 8 or above)
2. Install Eclipse IDE
3. Add Selenium WebDriver dependencies
4. Add TestNG plugin in Eclipse
5. Configure browser driver (ChromeDriver)

##  Example Test Case

@Test
public void loginTest() {
    LoginPage login = new LoginPage(driver);
    login.enterUsername("test");
    login.enterPassword("1234");
    login.clickLogin();
}


##  Key Concepts Used

* Page Object Model (POM)
* Data-Driven Testing
* Assertions (Hard & Soft)
* TestNG Framework

##  Future Enhancements

* Add Extent Reports for reporting
* Integrate Maven for dependency management
* Cross-browser testing
* CI/CD integration (Jenkins)


##  Author

* Jerit G Jashni


##  License

This project is created for learning and practice purposes.
