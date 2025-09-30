package Default;
import org.openqa.selenium.*;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;
import java.net.*;

public class GoogleTest {

@Test
public void HomePageCheck() throws MalformedURLException, URISyntaxException {
	DesiredCapabilities caps = new DesiredCapabilities();
	caps.setBrowserName("chrome");
	//caps.setPlatform("linux");
	//caps.setCapability(CapabilityType.ACCEPT_INSECURE_CERTS, false);
	//URI, URL
	WebDriver driver = new RemoteWebDriver(new URI("https://192.168.1.139:4444").toURL(), caps);
	driver.get("http://google.com");
	System.out.println(driver.getTitle());
	driver.findElement(By.name("q")).sendKeys("rahul shetty");
	driver.close();
	
}
}
