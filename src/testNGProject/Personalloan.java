package testNGProject;

import org.testng.annotations.Test;

public class Personalloan {
 
 

    @Test(groups = {"smoke"})
    public void applyPersonalLoan() {
        System.out.println("Apply Personal Loan - Smoke");
    }

    @Test(groups = {"regression"})
    public void checkEligibility() {
        System.out.println("Check Eligibility - Regression");
    }

    @Test(groups = {"sanity"})
    public void approvePersonalLoan() {
        System.out.println("Approve Personal Loan - Sanity");
    }
}
