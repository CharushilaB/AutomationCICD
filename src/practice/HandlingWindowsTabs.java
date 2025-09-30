package practice;
import java.util.Iterator;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingWindowsTabs {
	public static void main(String[] args) {
		    System.setProperty("webdriver.chrome.driver", "Path_to_chromedriver");
		    WebDriver driver = new ChromeDriver();
		    driver.get("URL_to Page");
		    driver.manage().window().maximize();
		    //new tab opens
		    driver.findElement(By.id("click_here")).click();
		    
		   //handle windows		    
		   Set <String> windows = driver.getWindowHandles();
		   Iterator <String> it = windows.iterator();
		   String parentWindow = it.next();
		   String childWindow =  it.next();
		   driver.switchTo().window(childWindow);
		   //perform required operations and come back to parent window again
		   driver.switchTo().window(parentWindow);
		   driver.quit();//to close all windows 
	}

}
