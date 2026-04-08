package testNGProject;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;


public class Softassertequals {

    @Test
    public void equals() {

        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals("Assert will pass", "assertion will pass");
        System.out.println("This line is executed even if first assertion fails");

        softAssert.assertEquals("assertion", "assertion");
        System.out.println("This line WILL be executed because SoftAssert does not stop execution");

        softAssert.assertAll(); 
    }

    @Test
    public void assertNotEquals() {

        SoftAssert softAssert = new SoftAssert();

        softAssert.assertNotEquals("This assertion will pass",
                "Since the expected and actual result do not match");

        System.out.println("This line is executed because SoftAssert allows continuation");

        softAssert.assertAll();  
    }
}
