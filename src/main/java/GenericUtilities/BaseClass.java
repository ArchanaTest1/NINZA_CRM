package GenericUtilities;

import org.testng.annotations.Test;

import ObjectRepository.HomePage;
import ObjectRepository.LoginPage;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class BaseClass {
	public WebDriver driver = null;
	public ExcelFileutility eLib= new ExcelFileutility();
	public PropertyfileUtility pLib= new PropertyfileUtility();
	public WebDriverUtilities wLib= new WebDriverUtilities();
	public JavaUtility Lib=new JavaUtility();
	public static WebDriver sdriver = null;
	@BeforeSuite
	  public void beforeSuite() {
		
		System.out.println("To establish database connection");
	  }
	
	@BeforeTest
	  public void beforeTest() {
		System.out.println("Establish Preconditions for parallel execution");
	  }
	
  
	
	@BeforeClass
	  public void beforeClass() throws IOException {
		System.out.println("Launch browser");
		
		//adding the launch browse code to base class for common access 
		String BROWSER = pLib.readDataFromPropertyFile("Browser");
		ChromeOptions settings = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		

		if (BROWSER.equalsIgnoreCase("chrome"))
			driver = new ChromeDriver(settings);
		else if (BROWSER.equalsIgnoreCase("edge"))
			driver = new EdgeDriver();
		else if (BROWSER.equalsIgnoreCase("firefox"))
			driver = new FirefoxDriver();
		else if (BROWSER.equalsIgnoreCase("safari"))
			driver = new SafariDriver();
		sdriver=driver;
		driver.manage().window().maximize();
		wLib.implicitWait(driver);
		
		
		
	  }
	
  @BeforeMethod
  public void beforeMethod() throws IOException {
	  System.out.println("To login to application");
	  
		//adding the login code to base class for common access 
	  
	  
	  	String URL = pLib.readDataFromPropertyFile("URL");
		String USERNAME = pLib.readDataFromPropertyFile("Username");
		String PASSWORD = pLib.readDataFromPropertyFile("Password");
	  
	  	LoginPage loginPage = new LoginPage(driver);
		loginPage.loginToApp(URL, USERNAME, PASSWORD);
	  
	  
	  
  }
  @AfterMethod
  public void afterMethod() {
	  System.out.println("logout");
		//adding the logout code to base class for common access 
	  HomePage homePage= new HomePage(driver);
	  homePage.logout();

		

	  
	  
  }


  @AfterClass
  public void afterClass() {
	  System.out.println("Close Browser");
	  
	//adding the login code to base class for common access 
			driver.quit();
  }

  

  @AfterTest
  public void afterTest() {
	  System.out.println("Post Conditions for parallel execution");
  }


  @AfterSuite
  public void afterSuite() {
	  System.out.println("Closing the database connection");
  }

}
