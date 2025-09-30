import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

public class AmazonWebsiteProblem {

	public static void main(String[] args) throws InterruptedException {
		String[] itemsNeeded = { "Brocolli", "Cucumber", "Beetroot", "Carrot" };
		System.setProperty("webdriver.chrome.driver", "/home/charushilabhosale/Downloads/chromedriver");
		WebDriver driver = new ChromeDriver();
		//implicit wait
		//driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		//explicit wait
		WebDriverWait w = new WebDriverWait(driver,Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		Thread.sleep(3000);
		addItems(driver, itemsNeeded);
		driver.findElement(By.xpath("//img[@alt='Cart']")).click();
		driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click();
		//explicit wait for specific element 
		w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input.promoCode")));
		driver.findElement(By.cssSelector("input.promoCode")).sendKeys("rahulshettyacademy");
		driver.findElement(By.cssSelector("button.promoBtn")).click();
		//explicit wait for specific element 
		w.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("span.promoInfo")));
		System.out.println(driver.findElement(By.cssSelector("span.promoInfo")).getText());	

	}

public static void addItems(WebDriver driver, String[] itemsNeeded) {
	int j = 0;
	List<WebElement> products = driver.findElements(By.cssSelector("h4.product-name"));	 // List all product names
	for (int i = 0; i < products.size(); i++) {	 // iterate through products to get right product i.e. Cucumber
			// Get the name of the product & Format the string to get actual item name
			// exclude 1kg
			String[] name = products.get(i).getText().split("-"); // splits into two parts from -
			String formattedName = name[0].trim(); // trims from white spaces
			// Convert Array into arrayList
			List<String> itemsNeededList = Arrays.asList(itemsNeeded);
			// check if the name you extracted is present in the arrayList
			if (itemsNeededList.contains(formattedName)) {
				j++;
				// click add to cart of Cucumber using i index
				driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
				// break; - can not use break in arrayList
				if (j == itemsNeeded.length)// execute till list of items completed {
					break;
			}
		}
	}
}