import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsDemo {

	public static void main(String[] args) {
		System.setProperty("webDriver.chrome.driver", "/home/excellarate/Documents/chromedriver");
		WebDriver driver = new ChromeDriver();
		//driver.get("https://www.amazon.com/");
		driver.get("https://rahulshettyacademy.com");

		Actions a = new Actions(driver);
		WebElement move = driver.findElement(By.xpath("//a[contains(text(), 'More')]"));
		//Moves to specific element
		//a.moveToElement(driver.findElement(By.cssSelector("a[id='nav-link-accountList']"))).build().perform();
	    a.moveToElement(move).build().perform();
	    a.moveToElement(driver.findElement(By.id("twotabsearchtextbox"))).click()
	     .keyDown(Keys.SHIFT).sendKeys("hello").doubleClick().perform();
	    a.moveToElement(move).contextClick().perform();
	}

}
