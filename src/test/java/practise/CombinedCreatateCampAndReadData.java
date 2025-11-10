package practise;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CombinedCreatateCampAndReadData {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		//Read Properties file
		
		FileInputStream fis= new FileInputStream("C:\\Users\\shyam\\OneDrive\\Desktop\\Archana_automation\\Commondata.Properties");
		
		//Create object of properties class
		
		Properties prop= new Properties();
		
		
		//Load data into prop
		
		prop.load(fis);
		
		String BROWSER = prop.getProperty("Browser");
		
		String URL = prop.getProperty("URL");


		String USERNAME = prop.getProperty("UN");

		String PASSWORD = prop.getProperty("PD");
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//Login
		
		
		driver.get("URL");
		driver.findElement(By.id("username")).sendKeys("USERNAME");
		driver.findElement(By.id("inputPassword")).sendKeys("PASSWORD");
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		
		//Create Campaign
		
		driver.findElement(By.xpath("span[text()='Create Campaign']")).click();
		driver.findElement(By.name("campaignName")).sendKeys("Campaigntest");
		WebElement targetSize = driver.findElement(By.name("targetSize"));
		targetSize.clear();
		targetSize.sendKeys("8");
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();

		// Verification
		WebElement toastMsg = driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(toastMsg));
			if (toastMsg.getText().contains("Successfully Added"))
				System.out.println("Campaign Created");
			else
				System.out.println("Campaign Not Created");
			driver.findElement(By.xpath("//button[@aria-label='close']")).click();

			// Logout
			WebElement userIcon = driver.findElement(By.className("user-icon"));
			Actions action = new Actions(driver);
			action.moveToElement(userIcon).perform();
			WebElement logoutBtn = driver.findElement(By.xpath("//div[text()='Logout ']"));
			action.moveToElement(logoutBtn).click().perform();

			// Close the browser
			driver.quit();
	}

}
