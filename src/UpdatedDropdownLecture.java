import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UpdatedDropdownLecture {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "/home/excellarate/Documents/chromedriver");
		WebDriver driver = new ChromeDriver();	
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/"); 
		driver.findElement(By.id("divpaxinfo")).click();
		Thread.sleep(1000);
		//To select multiple adults from the list use while/for loop
//		int i = 1;
//		while(i<5) {
//		driver.findElement(By.id("hrefIncAdt")).click();
//		i++;
//		}
//		driver.findElement(By.id("btnclosepaxoption")).click();
//		
		for(int i=1; i<5; i++) //5 adults
		{		
			driver.findElement(By.id("hrefIncAdt")).click();
        }
		driver.findElement(By.id("btnclosepaxoption")).click();
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());

	}

}
