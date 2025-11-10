package practise;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.Select;
import GenericUtilities.ExcelFileutility;
import GenericUtilities.JavaUtility;
import GenericUtilities.PropertyfileUtility;
import GenericUtilities.WebDriverUtilities;
import ObjectRepository.ContactPage;
import ObjectRepository.ContactsPage;
import ObjectRepository.CreateContactPage;

public class CreateContactWithMandatoryFieldsTest {

	public static void main(String[] args) throws IOException  {

		// Create campaign
		// Read common data from properties file
		PropertyfileUtility pLib = new PropertyfileUtility();
		String BROWSER = pLib.readDataFromPropertFile("Browser");
		String URL = pLib.readDataFromPropertFile("URL");
		String USERNAME = pLib.readDataFromPropertFile("UN");
		String PASSWORD = pLib.readDataFromPropertFile("PD");

		// Read test script data from excel
		ExcelFileutility eLib = new ExcelFileutility();
		String CAMPAIGN_NAME = eLib.readDataFromExcelFile("Contact", 1, 2);
		String TARGET_SIZE = eLib.readDataFromExcelFile("Contact", 1, 3);
		String ORGANIZATION = eLib.readDataFromExcelFile("Contact", 1, 4);
		String TITLE = eLib.readDataFromExcelFile("Contact", 1, 5);
		String CONTACT_NAME = eLib.readDataFromExcelFile("Contact", 1, 6);

		JavaUtility jLib = new JavaUtility();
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
		driver.get(URL);
		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();

		// Create Campaign
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		driver.findElement(By.name("campaignName")).sendKeys(CAMPAIGN_NAME);
		WebElement targetSize = driver.findElement(By.name("targetSize"));
		targetSize.clear();
		targetSize.sendKeys(TARGET_SIZE);
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		WebElement toastMsg = driver.findElement(By.xpath("//div[@role='alert']"));
		wLib.waitUntilElementToBeVisible(driver, toastMsg);
		driver.findElement(By.xpath("//button[@aria-label='close']")).click();

		// Click on contacts
		driver.findElement(By.linkText("Contacts")).click();

		// click on +create contact
		ContactsPage  contactsPage= new ContactsPage(driver);
		contactsPage.getAddCreateContactBtn().click();
		
		
		//driver.findElement(By.xpath("//span[text()='Create Contact']")).click();// code optimised using contactsPage Pom class.

		// enter the manadatory fields
		
		CreateContactPage createContactpage= new CreateContactPage(driver);
		
		createContactpage.getOrganizationNameTF().sendKeys(ORGANIZATION);
		createContactpage.getTitleTF().sendKeys(TITLE);
		createContactpage.getContactNameTF().sendKeys(CONTACT_NAME);
		createContactpage.getContactNameTF().sendKeys(CONTACT_NAME);	
		createContactpage.getMobileTF().sendKeys("9" +jLib.generateNineDigitNumber());
		//below codes are optimised using teh Createcontactpage POM class.Hence commented
		
		/*
		 * driver.findElement(By.name("organizationName")).sendKeys(ORGANIZATION);
		 * driver.findElement(By.name("title")).sendKeys(TITLE);
		 * driver.findElement(By.name("contactName")).sendKeys(CONTACT_NAME);
		 * driver.findElement(By.name("mobile")).sendKeys("9" +jLib.generateNineDigitNumber());
		 */

		// click on plus button
		driver.findElement(By.xpath("//*[name()='svg'and @data-icon='plus']")).click();

		// ****Switch the driver control to child****
		
		String parentId = driver.getWindowHandle();
		/*Set<String> allIds = driver.getWindowHandles();
		allIds.remove(parentId);
		for (String id : allIds) {
			driver.switchTo().window(id);
			if (driver.getTitle().contains("Select Campaign"))
				break;
		}*/
		
		wLib.switchDriverControlOnTitle(driver, "Select Campaign");//accessed from the WebUtilities
		
		// select campaignName from drop down
		WebElement campaignDD = driver.findElement(By.id("search-criteria"));
		Select obj = new Select(campaignDD);
		obj.selectByValue("campaignName");

		// Enter Camapign name in search text field
		driver.findElement(By.id("search-input")).sendKeys(CAMPAIGN_NAME);

		// click on select button
		WebElement selectBtn = driver.findElement(By.className("select-btn"));
		wLib.waitUntilElementToBeVisible(driver, selectBtn);
		selectBtn.click();

		// switch the driver control to parent
		driver.switchTo().window(parentId);

		// click on create contact
		driver.findElement(By.xpath("//button[text()='Create Contact']")).click();

		// Verification
		WebElement toastMsg1 = driver.findElement(By.xpath("//div[@role='alert']"));
		wLib.waitUntilElementToBeVisible(driver, toastMsg1);
		if (toastMsg1.getText().contains("Successfully Added"))
			System.out.println("Contact Created");
		else
			System.out.println("Contact Not Created");
		driver.findElement(By.xpath("//button[@aria-label='close']")).click();

		// Logout
		WebElement userIcon = driver.findElement(By.className("user-icon"));
		//Actions action = new Actions(driver);
		//action.moveToElement(userIcon).perform();
		wLib.mouseHoverOnWebElement(driver,userIcon);//accessing from WebDriverUtilitylass
		
		
		WebElement logoutBtn = driver.findElement(By.xpath("//div[text()='Logout ']"));
		//action.moveToElement(logoutBtn).click().perform();
		wLib.clickOnWebElement(driver,logoutBtn);  //accessing from WebDriverUtilitylass

		// Close the browser
		driver.quit();
	

	}

}
