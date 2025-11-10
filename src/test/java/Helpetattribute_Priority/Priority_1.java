package Helpetattribute_Priority;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Priority_1 {
	
	@Test(priority=-200)
	
	
	public void productcreation() {
		Reporter.log("productcreation", true);
	}
	
	
@Test(priority=-200)

public void deletrproduct() throws InterruptedException {
	WebDriver driver= new ChromeDriver();
	driver.close();
	
	
	
}
	

}
