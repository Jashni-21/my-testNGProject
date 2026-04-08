package testNGProject;

import org.testng.annotations.Test;

public class Carloan {
  

    @Test(groups = {"smoke"})
    public void applyCarLoan() {
        System.out.println("Apply Car Loan - Smoke");
    }

    @Test(groups = {"regression"})
    public void verifyCarLoanInterest() {
        System.out.println("Verify Car Loan Interest - Regression");
    }

    @Test(groups = {"sanity"})
    public void approveCarLoan() {
        System.out.println("Approve Car Loan - Sanity");
    }
}
