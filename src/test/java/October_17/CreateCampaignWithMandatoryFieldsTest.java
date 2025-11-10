package October_17;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateCampaignWithMandatoryFieldsTest {
	
	
	
	public static void main(String[] args) {
		
		//Launching the Webdriver
		ChromeOptions settings = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);

		
			
		WebDriver driver= new ChromeDriver(settings);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//Login
		
		
		driver.get("http://49.249.28.218:8098/");
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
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
