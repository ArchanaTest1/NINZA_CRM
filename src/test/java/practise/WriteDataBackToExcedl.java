package practise;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WriteDataBackToExcedl {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
		
		FileInputStream fis=new FileInputStream("C:\\Users\\shyam\\OneDrive\\Desktop\\Archana_automation\\CreateCampaignWithMandatoryFieldsTest.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		
		Sheet sh = wb.getSheet("MultipleData");

		Row r = sh.getRow(1);
		
		Cell c = r.createCell(1, CellType.STRING);
		c.setCellValue("Value Written");
		FileOutputStream fio= new FileOutputStream("C:\\Users\\shyam\\OneDrive\\Desktop\\Archana_automation\\CreateCampaignWithMandatoryFieldsTest.xlsx");
		wb.write(fio);
		wb.close();
		
	}

}
