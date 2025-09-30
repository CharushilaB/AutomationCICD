import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckboxesAssignment1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
    System.setProperty("webDriver.chrome.driver", "/home/excellarate/Documents/chromedriver");
    WebDriver driver = new ChromeDriver();
    driver.get("https://rahulshettyacademy.com/AutomationPractice/");
    driver.findElement(By.id("checkBoxOption1")).click();
    System.out.println(driver.findElement(By.id("checkBoxOption1")).isSelected());
    driver.findElement(By.id("checkBoxOption1")).click();
    System.out.println(driver.findElement(By.id("checkBoxOption1")).isSelected());
    Thread.sleep(2000);
	System.out.println(driver.findElements(By.xpath("//input[@type=\"checkbox\"]")).size());    

    
		
		
		
		
	}

}
