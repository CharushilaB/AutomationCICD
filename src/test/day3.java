package test;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class day3 {
@BeforeClass
public void befoclas() {
	System.out.println("before executing all methods in a class ");
}
@Parameters({"URL","APIKey/usrname"})
@Test
public void WebLoginCarLoan(String urlname, String key) {
	//selenium code to login 
	System.out.println("WebLoginCarLoan");
	System.out.println(urlname);
	System.out.println(key);
}
@BeforeMethod
public void beforeEvery() {
	//selenium code to login 
	System.out.println("I will execute before every test method in day 3 class");
}
@AfterMethod
public void afterEvery() {
	//Appium code to login 
	System.out.println("I will execute after every test method in day 3 class");
}
@AfterClass
public void afteclas() {
	System.out.println("after executing all methods in a class ");
}
@Test(groups= {"Smoke"})
public void MobileloginCarLoan() {
	//Appium code to login 
	System.out.println("MobileLoginCarLoan");
}
@BeforeSuite
public void BfSuite() {
	//Appium code to login 
	System.out.println("I am the no 1");
}
@Test(enabled=false)
public void MobilesignInCarLoan() {
	//Rest API automation
	System.out.println("MobileSignInCarLoan");
}
@Test(dataProvider="getData")
public void MobilesignOutCarLoan(String username, String password) {
	//Rest API automation
	System.out.println("MobileSignOutCarLoan");
	System.out.println(username);
	System.out.println(password);
}

@Test(dependsOnMethods={"WebLoginCarLoan", "MobilesignOutCarLoan"})
public void APICarLoan() {
	//Rest API automation
	System.out.println("APILoginCarLoan");
}
@DataProvider
public Object[][] getData() {
	//1st combo - username password with good credit history
	//2nd - username password with no credit history
	//3rd - fradulent credit history
	Object[][] data = new Object[3][2];//3 rows by 2 columns multi-dimentional object array
	//1st set 
	data[0][0] = "firstsetusername";
	data[0][1] = "firstpassword";
	//columns in the row are nothing but values for that particular combo(row)
	//2nd set
	data[1][0] = "secondsetusername";
	data[1][1] = "secondpassword";	
	//3rd set
	data[2][0] = "thirdsetusername";
	data[2][1] = "thirdpassword";	
	return data;
}

}