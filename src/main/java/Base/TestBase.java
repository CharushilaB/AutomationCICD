package Base;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;


public class TestBase {
	
public static WebDriver driver;
public static Properties prop;

/*Loads project configuration file in class constructor */
public TestBase() {
	prop = new Properties();
	try {
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "/src/main/resources/config/config.properties");
		prop.load(fis);
	} 
	catch (FileNotFoundException e) {
    System.out.println("Configuration file not found");		
    e.printStackTrace();
	} 
	catch (IOException e) {
		System.out.println("Exception while reading config file");	
		e.printStackTrace();
	}
}

/*Method to initialize the Chrome Driver */
public static void initialization() {
	String browserName = prop.getProperty("browser");
	if(browserName.equals("Chrome")) {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
	}
	driver.manage().window().maximize();
	driver.get(prop.getProperty("url"));
	
}
}
