package demo.swaglabs.Tests;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.TestBase;
import demo.swaglabs.Pages.LoginPage;
import demo.swaglabs.Pages.ProductPage;

public class AddToCartTest extends TestBase {
    LoginPage loginPage;
	ProductPage productPage;
	
	@BeforeMethod
	public void setup() {
		new TestBase();
		initialization();
		loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");
		
		productPage =  new ProductPage(driver);
	}
	@Test
	public void testAddSingleProductToCart() {
		productPage.addToCartForBackpack();
		Assert.assertTrue(productPage.isCartBadgeDisplayed(), "Cart badge should be visible");
		Assert.assertEquals(productPage.getCartBadgeCount(), "1",  "Cart count should be 1");
	}
}
