package demo.swaglabs.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {
 WebDriver driver;
 
//Constructor
 public ProductPage(WebDriver driver) {
		this.driver = driver;
	}
 
//Locators
 By sauceLabsBackpackAddBtn = By.xpath("//button[@data-test=\"add-to-cart-sauce-labs-backpack\"]");
 By cartCountBadge = By.className("shopping_cart_badge");
 By cartIcon = By.className("shopping_cart_link");

 //Actions
 public void addToCartForBackpack() {
	 driver.findElement(sauceLabsBackpackAddBtn).click();
 }
 
 public boolean isCartBadgeDisplayed(){
	return driver.findElement(cartCountBadge).isDisplayed();	 
 }
 
 public String getCartBadgeCount() {
	 return driver.findElement(cartCountBadge).getText();
 }
 
 public void clickCartIcon() {
	 driver.findElement(cartIcon).click();
 }
}
