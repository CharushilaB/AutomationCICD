import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LocatorsInSelenium2 {
public static void main (String[] args) throws InterruptedException {
	String name = "rahul";
	System.setProperty("webdriver.chrome.driver", "/home/excellarate/Documents/chromedriver");
	WebDriver driver = new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	String password = getPassword(driver);
	driver.get("https://rahulshettyacademy.com/locatorspractice/");
	driver.findElement(By.cssSelector("#inputUsername")).sendKeys(name);
	driver.findElement(By.cssSelector("input[type*='pass']")).sendKeys(password);
    driver.findElement(By.xpath("//button[contains(@class,'submit')]")).click();
    Thread.sleep(2000);
	System.out.println(driver.findElement(By.tagName("p")).getText());
	Assert.assertEquals(driver.findElement(By.tagName("p")).getText(), "You are successfully logged in.");
	Assert.assertEquals((driver.findElement(By.cssSelector("div[class='login-container'] h2")).getText()),"Hello "+name+",");
	driver.findElement(By.xpath("//button[text()= 'Log Out']")).click();
	
}
	
public static String getPassword(WebDriver driver) throws InterruptedException {
	driver.get("https://rahulshettyacademy.com/locatorspractice/");
	driver.findElement(By.linkText("Forgot your password?")).click();
    Thread.sleep(2000);
    driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
    String passwordText = driver.findElement(By.cssSelector("form p")).getText();
    //Please use temporary password 'rahulshettyacademy' to Login.
    String[] passwordArray = passwordText.split("'"); 
    // 0th index = Please use temporary password  = passwordArray[0]
    // 1st index = 'rahulshettyacademy' to Login. = passwordArray[1]
    String password = passwordArray[1].split("'")[0];
    // 0th index = rahulshettyacademy = password[0] 
    // 1st index = to Login. = password[1]	   
    return password;


}

}
