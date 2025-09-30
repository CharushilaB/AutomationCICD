package practice;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadDataFromPropertiesFile {

	public static void main(String[] args) throws IOException {
	    //Load the properties file
        Properties prop = new Properties();
	try{ FileInputStream fis = new FileInputStream("data.properties");
		prop.load(fis);
		
		//Read values from the file
		String username = prop.getProperty("username");
		String password = prop.getProperty("password");
		
		System.out.println("Username is: " +username);
		System.out.println("Password is: " +password);
		fis.close();
		}
		catch(IOException e){
			System.out.println("Error reading the properties file: " +e.getMessage());
		}
	}
}
