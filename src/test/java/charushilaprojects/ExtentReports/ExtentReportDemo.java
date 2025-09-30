package charushilaprojects.ExtentReports;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ExtentReportDemo {
	ExtentReports extent;  // Defined globally to use for all methods
	
@BeforeTest
public void config() {
	//ExtentReports , ExtentSparkReporter
	String path = System.getProperty("user.dir")+"\\reports\\index.html";
	ExtentSparkReporter reporter =  new ExtentSparkReporter(path);
	reporter.config().setReportName("Web Automation Results");
	reporter.config().setDocumentTitle("Test Results");
	
	extent = new ExtentReports();
	extent.attachReporter(reporter);
	extent.setSystemInfo("Tester", "Charushila Bhosale");
	
}
@Test	
public void initialDemo() {
	ExtentTest test = extent.createTest("Initial Demo");  //mandatory to create test
	System.setProperty("webdriver.chrome.driver", "/home/charushilabhosale/eclipse-workspace/chromedriver");
	WebDriver driver = new ChromeDriver();
	driver.get("https://rahulshettyacademy.com");
	System.out.println(driver.getTitle());
	driver.close();
	test.fail("Result do not match");
	extent.flush();   //mandatory as report will be generated after this
}

}
