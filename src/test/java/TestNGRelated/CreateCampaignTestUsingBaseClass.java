package TestNGRelated;

import java.io.IOException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import GenericUtilities.BaseClass;
import GenericUtilities.ExcelFileutility;
import ObjectRepository.CampaignsPage;
import ObjectRepository.CreateCampaignPage;
import ObjectRepository.HomePage;


public class CreateCampaignTestUsingBaseClass extends BaseClass {
	
	
@Test 
	
	public void createCampaignWithMandatoryFieldsTest() throws IOException {
		
		
		// Read common data from properties file: Now done from BaseClass
				

				// Read test script data from excel
				ExcelFileutility eLib = new ExcelFileutility();
				String CAMPAIGN_NAME = eLib.readDataFromExcelFile("Campaign", 1, 2);
				String TARGET_SIZE = eLib.readDataFromExcelFile("Campaign", 1, 3);
				String TOAST_MSG_VERIFICATION = eLib.readDataFromExcelFile("Campaign", 1, 4);

		

				// Launch the browser: : Now done from BaseClass 
				

				// Login : Now done from BaseClass
				

				// Create Campaign
				CampaignsPage campaignsPage = new CampaignsPage(driver);
				campaignsPage.getAddcreateCampaignBtn().click();
				CreateCampaignPage createCampaignPage=new CreateCampaignPage(driver);
				createCampaignPage.getCampaignNameTF().sendKeys(CAMPAIGN_NAME);
				createCampaignPage.getTargetSizeTF().clear();
				createCampaignPage.getTargetSizeTF().sendKeys(TARGET_SIZE);
				createCampaignPage.getCreateCampaignBtn().click();


				// Verification
				HomePage homePage = new HomePage(driver);
				WebElement toastMsg = homePage.getToastMsg();
				wLib.waitUntilElementToBeVisible(driver, toastMsg);
				if (toastMsg.getText().contains(TOAST_MSG_VERIFICATION))
					System.out.println("Campaign Created");
				else
					System.out.println("Campaign Not Created");
				homePage.getCloseToastMsg().click();

				// Logout : Now done from BaseClass
				

				// Close the browser : Now done from BaseClass
				
		
	}
	
	
	

}
