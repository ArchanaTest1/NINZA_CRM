package practise;

import java.io.FileInputStream;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.safari.SafariDriver;

import GenericUtilities.JavaUtility;
import GenericUtilities.WebDriverUtilities;

public class CreateCampaignWithExpectedCloseDateTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
		// Read data from properties file
		FileInputStream fis = new FileInputStream("C:\\Users\\QSP\\Documents\\http://CommondataE32.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String BROWSER = prop.getProperty("Browser");
		String URL = prop.getProperty("URL");
		String USERNAME = prop.getProperty("Username");
		String PASSWORD = prop.getProperty("Password");

		// Read test script data from excel
		FileInputStream fis1 = new FileInputStream("C:\\Users\\QSP\\Documents\\NINZA_CRM_E32.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		String CAMPAIGN_NAME = wb.getSheet("Campaign").getRow(7).getCell(2).getStringCellValue();
		String TARGET_SIZE = wb.getSheet("Campaign").getRow(7).getCell(3).getStringCellValue();
		wb.close();

		// Generate date after 30 days. (As syllabus progress better coding)
		//Date date = new Date();
		//SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyyy");
		//sim.format(date);
		//Calendar cal = sim.getCalendar();
		//cal.add(Calendar.DAY_OF_MONTH, 30);
		//String requiredDate = sim.format(cal.getTime());
		
		
		// Commenting the above line as we have created Javautil class that has method to do the above code
		
		JavaUtility j=new JavaUtility();
		WebDriverUtilities wLib = new WebDriverUtilities();
		
		j.getRequiredDate(2);
		
		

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
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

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
		driver.findElement(By.name("expectedCloseDate")).sendKeys(requiredDate);
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();

		// Verification
		WebElement toastMsg = driver.findElement(By.xpath("//div[@role='alert']"));
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		//wait.until(ExpectedConditions.visibilityOf(toastMsg));
		wLib.waitUntilElementToBeVisible(driver, toastMsg);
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
