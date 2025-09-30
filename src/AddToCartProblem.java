import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddToCartProblem {

	// @SuppressWarnings("deprecation")
	public static void main(String[] args) throws InterruptedException {

		String username = "rahulshettyacademy";
		String password = "learning";
		System.setProperty("webdriver.chrome.driver", "/home/charushilabhosale/Downloads/chromedriver");
		WebDriver driver = new ChromeDriver();
		WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(5));
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);

		driver.get("https://rahulshettyacademy.com/loginpagePractise");
		driver.findElement(By.id("username")).sendKeys(username);
		driver.findElement(By.id("password")).sendKeys(password);
		driver.findElement(By.xpath("//input[@value='user']")).click();
		explicitWait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.id("okayBtn")));
		driver.findElement(By.id("okayBtn")).click();
		WebElement dropdown = driver.findElement(By.xpath("//select[@data-style='btn-info']"));
		Select consultant = new Select(dropdown);
		consultant.selectByValue("consult");
		System.out.println(consultant.getFirstSelectedOption().getText());
		driver.findElement(By.id("terms")).click();
		explicitWait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.id("signInBtn")));
		driver.findElement(By.id("signInBtn")).click();
		System.out.println("Logged in");

		addToCart(driver);
		driver.findElement(By.xpath("//a[contains(text(), 'Checkout')]")).click();
		System.out.println("Checked Out");

	}

	public static void addToCart(WebDriver driver) {
		int j = 0;
		List<WebElement> items = driver.findElements(By.xpath("//button[@class='btn btn-info']"));
		for (int i = 0; i < items.size(); i++) {
			driver.findElements(By.xpath("//button[@class='btn btn-info']")).get(i).click();
			if (j == items.size()) {
				break;
			}
		}
	}

}
