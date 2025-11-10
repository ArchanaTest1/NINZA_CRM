package practise;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import GenericUtilities.ExcelFileutility;

public class ReadMultipleDataFromExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
		
		
		//FileInputStream fis=new FileInputStream("C:\\Users\\shyam\\OneDrive\\Desktop\\Archana_automation\\CreateCampaignWithMandatoryFieldsTest.xlsx");
		//Workbook wb = WorkbookFactory.create(fis);
		
		//Sheet sh = wb.getSheet("MultipleData");
		//int rownum = sh.getLastRowNum();
		
		
		ExcelFileutility eLib=new ExcelFileutility();
		int rowCount = eLib.getRowCount("MultipleData");
		System.out.println(rowCount);
		
		for(int row=1;row<=rowCount;row++) {
//			String data=sh.getRow(row).getCell(0).getStringCellValue();
			String data = eLib.readDataFromExcelFile("MultipleData", row, 0);
			System.out.println(data);
		}
		
		
		
		//wb.close();
		
	}

}
