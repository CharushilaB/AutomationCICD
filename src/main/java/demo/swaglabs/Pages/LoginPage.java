package demo.swaglabs.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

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
}
}
