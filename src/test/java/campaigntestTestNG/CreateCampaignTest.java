package campaigntestTestNG;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.Test;

import GenericUtilities.ExcelFileutility;
import GenericUtilities.PropertyfileUtility;
import GenericUtilities.WebDriverUtilities;
import ObjectRepository.CampaignsPage;
import ObjectRepository.CreateCampaignPage;
import ObjectRepository.HomePage;
import ObjectRepository.LoginPage;

public class CreateCampaignTest {

	
	@Test 
	
	public void createCampaignWithMandatoryFieldsTest() throws IOException {
		
		
		// Read common data from properties file
				PropertyfileUtility pLib = new PropertyfileUtility();
				String BROWSER = pLib.readDataFromPropertyFile("Browser");
				String URL = pLib.readDataFromPropertyFile("URL");
				String USERNAME = pLib.readDataFromPropertyFile("Username");
				String PASSWORD = pLib.readDataFromPropertyFile("Password");

				// Read test script data from excel
				ExcelFileutility eLib = new ExcelFileutility();
				String CAMPAIGN_NAME = eLib.readDataFromExcelFile("Campaign", 1, 2);
				String TARGET_SIZE = eLib.readDataFromExcelFile("Campaign", 1, 3);
				String TOAST_MSG_VERIFICATION = eLib.readDataFromExcelFile("Campaign", 1, 4);

				WebDriverUtilities wLib = new WebDriverUtilities();

				// Launch the browser
				ChromeOptions settings = new ChromeOptions();
				Map<String, Object> prefs = new HashMap<>();
				prefs.put("profile.password_manager_leak_detection", false);
				settings.setExperimentalOption("prefs", prefs);

				WebDriver driver = null;

				if (BROWSER.equalsIgnoreCase("chrome"))
					driver = new ChromeDriver(settings);
				else if (BROWSER.equalsIgnoreCase("edge"))
					driver = new EdgeDriver();
				else if (BROWSER.equalsIgnoreCase("firefox"))
					driver = new FirefoxDriver();
				else if (BROWSER.equalsIgnoreCase("safari"))
					driver = new SafariDriver();

				driver.manage().window().maximize();
				wLib.implicitWait(driver);

				// Login
				LoginPage loginPage = new LoginPage(driver);
				loginPage.loginToApp(URL, USERNAME, PASSWORD);

				// Create Campaign
				CampaignsPage campaignsPage = new CampaignsPage(driver);
				campaignsPage.getAddcreateCampaignBtn().click();
				CreateCampaignPage createCampaignPage=new CreateCampaignPage(driver);
				createCampaignPage.getCampaignNameTF().sendKeys(CAMPAIGN_NAME);
				createCampaignPage.getTargetSizeTF().clear();
				createCampaignPage.getTargetSizeTF().sendKeys(TARGET_SIZE);
				createCampaignPage.getCreateCampaignBtn().click();
				
//				driver.findElement(http://By.name("campaignName")).sendKeys(CAMPAIGN_NAME);
//				WebElement targetSize = driver.findElement(http://By.name("targetSize"));
//				targetSize.clear();
//				targetSize.sendKeys(TARGET_SIZE);
//				driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();

				// Verification
				HomePage homePage = new HomePage(driver);
				 WebElement toastMsg = homePage.getToastMsg();
				wLib.waitUntilElementToBeVisible(driver, toastMsg);
				if (toastMsg.getText().contains(TOAST_MSG_VERIFICATION))
					System.out.println("Campaign Created");
				else
					System.out.println("Campaign Not Created");
				homePage.getCloseToastMsg().click();

				// Logout
				homePage.logout();

				// Close the browser
				driver.quit();
		
	}
}
