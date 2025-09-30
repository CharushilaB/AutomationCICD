import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FramesAssignment {

	public static void main(String[] args) {
		System.setProperty("webDriver.chrome.driver", "/home/excellarate/Documents/chromedriver");
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		driver.get("https://the-internet.herokuapp.com/");

		driver.findElement(By.xpath("//a[@href='/nested_frames']")).click();
		System.out.println("total no.of frames =" + driver.findElements(By.tagName("frame")).size());
		WebElement frame1 = driver.findElement(By.name("frame-top"));
		driver.switchTo().frame(frame1);
		WebElement frame2 = driver.findElement(By.name("frame-middle"));
		driver.switchTo().frame(frame2);
		System.out.println(driver.findElement(By.id("content")).getText());
		driver.switchTo().defaultContent();
	}

}
