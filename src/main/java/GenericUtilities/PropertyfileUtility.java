package GenericUtilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyfileUtility {

	
	
	
	public  String readDataFromPropertyFile( String Key) throws IOException {
		// TODO Auto-generated method stub
		
		FileInputStream fis = new FileInputStream("./src/test/resources/Commondata.Properties");
		Properties prop = new Properties();
		prop.load(fis);
		
		String value = prop.getProperty(Key);
		
		return value;
		
		
	}

}
