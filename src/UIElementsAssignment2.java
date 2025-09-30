import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;


public class UIElementsAssignment2 {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver", "/home/excellarate/Documents/chromedriver");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		driver.findElement(By.name("name")).sendKeys("Charu");
		driver.findElement(By.name("email")).sendKeys("Charu123@gmail.com");
		driver.findElement(By.id("exampleInputPassword1")).sendKeys("321@Charu");
        driver.findElement(By.id("exampleCheck1")).click();
        System.out.println(driver.findElement(By.id("exampleCheck1")).isSelected());//true      
        WebElement dropdown = driver.findElement(By.id("exampleFormControlSelect1"));
        Select GenderDropdown = new Select(dropdown);
		GenderDropdown.selectByVisibleText("Female");
		System.out.println(GenderDropdown.getFirstSelectedOption().getText());//Female		
		driver.findElement(By.id("inlineRadio1")).click();		
		driver.findElement(By.name("bday")).sendKeys("12121994");	
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		System.out.println(driver.findElement(By.cssSelector(".alert.alert-success.alert-dismissible")).getText());
		
	}

}
