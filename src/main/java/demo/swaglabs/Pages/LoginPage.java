package demo.swaglabs.Pages;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
WebDriver driver;

//Constructor
public LoginPage(WebDriver driver) {
	this.driver = driver;
}
//Locators
By usernameField = By.id("user-name");
By passwordField = By.id("password");
By loginBtn = By.id("login-button");

//Actions
public void enterUsername(String username) {
	driver.findElement(usernameField).sendKeys(username);
}
public void enterPassword(String password) {
	driver.findElement(passwordField).sendKeys(password);
}
public void clickLogin() {
	driver.findElement(loginBtn).click();
}

public void login(String user, String pass) {
	enterUsername(user);
	enterPassword(pass);
	clickLogin();
	handleChangePasswordAlert();
}
 //method to handle alert
private void handleChangePasswordAlert() {
	try { WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	wait.until(ExpectedConditions.alertIsPresent());
	Alert alert = driver.switchTo().alert();
	System.out.println("Alert Text: "+alert.getText());
	alert.accept();
	System.out.println("Alert accepted successfully");}
	catch(Exception e) {
		System.out.println("No alert is present"+e.getMessage());
	}
}
}
