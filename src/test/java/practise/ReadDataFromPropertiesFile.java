package practise;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadDataFromPropertiesFile {
	public static void main(String[] args) throws IOException {
		
		//Create properties file and copy the path
		//Add double 
		FileInputStream fis= new FileInputStream("C:\\Users\\shyam\\OneDrive\\Desktop\\Archana_automation\\Commondata.Properties");
		
		//Create object of properties class
		
		Properties prop= new Properties();
		
		
		//Load data into prop
		
		prop.load(fis);
		
		String BROWSER = prop.getProperty("Browser");
		
		String URL = prop.getProperty("URL");


		String USERNAME = prop.getProperty("UN");

		String PASSWORD = prop.getProperty("PD");

		System.out.println(BROWSER);
		System.out.println(URL);
		System.out.println(USERNAME);
		
		System.out.println(PASSWORD);

	}

}
