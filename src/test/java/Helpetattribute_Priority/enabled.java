package Helpetattribute_Priority;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class enabled {
	
	@Test (priority=-200,enabled=false)
	
	public void productcreation() {
		Reporter.log("product creration");// this test case is not executed as enabled =false
	}

	
	@Test (priority=-200)
	
	public void deleteproduct() {
		System.out.println("delet product");
	}
}
