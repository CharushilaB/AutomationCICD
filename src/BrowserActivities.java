import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserActivities {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver", "/home/excellarate/Documents/chromedriver");
		WebDriver driver = new ChromeDriver();	
		driver.manage().window().maximize();
		driver.get("http://google.com"); //waits till page is fully loaded
		driver.navigate().to("https://rahulshettyacademy.com"); // continues without waiting
		driver.navigate().back();
		driver.navigate().forward();
	}

}
