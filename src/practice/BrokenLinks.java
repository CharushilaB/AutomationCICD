package practice;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BrokenLinks {

	public static void main(String[] args) throws MalformedURLException, IOException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		
		WebElement footer = driver.findElement(By.id("navFooter"));
		
		List<WebElement> links = footer.findElements(By.tagName("a"));
		for(WebElement link : links) {
			String url = link.getAttribute("href");
			//String linkName = link.getText().trim(); //gets the visible text/name of link
			if(url == null || url.isEmpty()) {
				System.out.println("Url is null or empty..skipping it");
				continue;
			}
			try {
			HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
			conn.setRequestMethod("HEAD");
			int code = conn.getResponseCode();
			
			if(code >= 400)
				System.out.println(url+" is broken.");
			}
			catch(Exception e) {
				System.out.println(url+" threw exception "+e.getMessage());
			}
			
		}
		driver.quit();

	}

}
