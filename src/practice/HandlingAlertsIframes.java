package practice;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingAlertsIframes {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "Path_to_chromedriver");
	    WebDriver driver = new ChromeDriver();
	    driver.get("https://rahulshettyacademy.com/AutomationPractice/");
	    driver.manage().window().maximize();
	    
	    //alerts code
	    driver.findElement(By.cssSelector("[id='alertbtn']")).click();
		System.out.println(driver.switchTo().alert().getText());//get text of alert		
		driver.switchTo().alert().accept();// positve - ok		
		driver.findElement(By.id("confirmbtn")).click();
		System.out.println(driver.switchTo().alert().getText());		
		driver.switchTo().alert().dismiss();// negative - ok/cancel or yes/no
		
		//nested frames code
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		driver.get("https://the-internet.herokuapp.com/");
		driver.findElement(By.xpath("//a[@href='/nested_frames']")).click();
		System.out.println("total no.of frames =" + driver.findElements(By.tagName("frame")).size());
		
		//frames
		WebElement frame1 = driver.findElement(By.name("frame-top"));
		driver.switchTo().frame(frame1);
		WebElement frame2 = driver.findElement(By.name("frame-middle"));
		driver.switchTo().frame(frame2);
		System.out.println(driver.findElement(By.id("content")).getText());
		driver.switchTo().defaultContent();//out of frame
	    
	}

}
