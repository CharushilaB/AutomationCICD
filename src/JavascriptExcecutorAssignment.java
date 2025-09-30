import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavascriptExcecutorAssignment {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "/home/excellarate/Documents/chromedriver");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		List<WebElement> rows = driver.findElements(By.xpath("//table[@name='courses']/tbody/tr"));
		System.out.println(rows.size());
		List<WebElement> columns = driver.findElements(By.xpath("//table[@name='courses']/tbody/tr/th"));
		System.out.println(columns.size());
		List<WebElement> secondRow = driver.findElements(By.xpath("//table[@name='courses']/tbody/tr[3]/td"));
		System.out.println(secondRow.get(0).getText());
		System.out.println(secondRow.get(1).getText());
		System.out.println(secondRow.get(2).getText());
		
	}

}
