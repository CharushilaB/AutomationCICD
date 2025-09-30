import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.WebDriver;

public class SelIntroduction {

	public static void main(String[] args) {
      //Invoking browser
	  //Chrome - ChromeDriver -> Methods
	  //Created Chrome driver object to access all its methods
	  //ChromeDriver driver = new ChromeDriver();  
		/*ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		System.setProperty("webdriver.chrome.driver", "/Users/rahulshetty/Documents/chromedriver");
		WebDriver driver = new ChromeDriver(options); */
		
	  WebDriver driver = new ChromeDriver();  
	  System.setProperty("webdriver.chrome.driver", "/home/excellarate/Documents/chromedriver");
	  //WebDriver driver = new FirefoxDriver();  
	  //System.setProperty("webdriver.gecko.driver", "/home/excellarate/Documents/geckodriver");
      
	  
	  driver.get("https://rahulshettyacademy.com");   
      System.out.println(driver.getTitle());
      System.out.println(driver.getCurrentUrl());
      
      driver.close();
      //driver.quit();

	}

	private static char[] getTitle() {
		// TODO Auto-generated method stub
		return null;
	}

}
