package demo.swaglabs.Tests;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import Base.TestBase;
import demo.swaglabs.Pages.LoginPage;

public class LoginTest extends TestBase {
LoginPage loginPage;

@BeforeMethod
public void setUp() {
	new TestBase(); //loads properties file
	initialization(); //opens browser & navigates to URL
	loginPage = new LoginPage(driver);
}

@Test
public void testValidLogin() {
	loginPage.login("standard_user","secret_sauce");
}
}
