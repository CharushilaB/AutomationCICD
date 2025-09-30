import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
public class AssertionsInSelenium {

	public static void main(String[] args) {
	
				System.setProperty("webdriver.chrome.driver", "/home/excellarate/Documents/chromedriver");
				WebDriver driver = new ChromeDriver();	
				driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
				//Assert.assertFalse(false)
				Assert.assertFalse(driver.findElement(By.cssSelector("input[id*='SeniorCitizenDiscount']")).isSelected());
				driver.findElement(By.cssSelector("input[id*='SeniorCitizenDiscount']")).click();
				System.out.println(driver.findElement(By.cssSelector("input[id*='SeniorCitizenDiscount']")).isSelected());
				//Assert.assertTrue(true)
				Assert.assertTrue(driver.findElement(By.cssSelector("input[id*='SeniorCitizenDiscount']")).isSelected());    
				driver.findElement(By.id("btnclosepaxoption")).click();
				Assert.assertEquals(driver.findElement(By.id("divpaxinfo")).getText(), "5 Adults");
				System.out.println(driver.findElement(By.id("divpaxinfo")).getText());

	}

}
