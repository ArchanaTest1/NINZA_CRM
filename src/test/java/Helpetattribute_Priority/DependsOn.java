package Helpetattribute_Priority;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class DependsOn {
	
@Test 
	
	public void productcreation() {
		Reporter.log("product creation",true);
}

	
	@Test (dependsOnMethods = {"productcreation","updatecreation"})
	
	public void deleteproduct() {
		System.out.println("delet product");
	}

	@Test 
	public void updatecreation() {
		Reporter.log("update creration",true);
	}
}
