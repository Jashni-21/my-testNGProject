package testNGProject;

import org.testng.annotations.Test;

public class Homeloan {
	
	@Test(groups = {"regression"})   
	public class HomeLoan {

	    @Test(groups = {"smoke"})
	    public void applyHomeLoan() {
	        System.out.println("Apply Home Loan - Smoke");
	    }

	    @Test
	    public void verifyDocuments() {
	        System.out.println("Verify Documents - Regression");
	    }
	    
	    @Test(groups = {"sanity", "regression"})
	    public void approveHomeLoan() {
	        System.out.println("Approve Home Loan");
	    }

	    }
	} 
	
