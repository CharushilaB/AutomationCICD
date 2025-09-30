package charushilaprojects.ExtentReports;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.WebDriver;

public class TestGecko {
	public static void main(String[] args) {
    System.setProperty("webdriver.gecko.driver", "/home/charushilabhosale/eclipse-workspace/geckodriver");
    FirefoxOptions options = new FirefoxOptions();
    options.setBinary("/usr/bin/firefox");  // Ensure correct path
    WebDriver driver = new FirefoxDriver(options);
        driver.get("https://www.google.com");
        System.out.println("Title: " + driver.getTitle());
        driver.quit();
    }
}

