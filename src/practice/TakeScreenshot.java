package practice;
import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TakeScreenshot {

	public static void main(String[] args) throws IOException {
	WebDriverManager.chromedriver().setup();
	WebDriver driver = new ChromeDriver();  
    driver.get("https://google.com");
    
    File scr = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
try {
    FileUtils.copyFile(scr, new File("Screenshot.png"));
    System.out.println("Screenshot saved successfully");
	}
	catch(IOException e) {
    System.out.println("Failed to save screenshot"+e.getMessage());
	}
    driver.close();
	}
}
/*(TakesScreenshot) driver
to remember  -  
File scr = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
FileUtils.copyFile(scr, new File("Screenshot.png"));
    
This is a type cast. WebDriver is a general interface and 
doesn’t directly have a method to take screenshots.
So we cast the driver (which is an instance of ChromeDriver, FirefoxDriver, etc.) 
to TakesScreenshot (a Selenium interface) that has the method to capture screenshots.*/