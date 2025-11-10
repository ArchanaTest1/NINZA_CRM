package Helpetattribute_Priority;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class InvocationCount_ThreadPoolSize {
	
	@Test(priority=-200, invocationCount=0)
		
		public void productcreation() {
			Reporter.log("productcreation", true);
		}
		
		
	@Test(priority=-200,invocationCount=5,threadPoolSize=3)
	
	public void deletrproduct() throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		Thread.sleep(2000);
		driver.close();
		
		
		
	}
		
	}
	
	


