package test;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class day4 {


@Test
public void WebLoginHomeLoan(String uname) {
	//selenium code to login 
	//System.out.println("WebLoginHomeLoan");
	System.out.println(uname);
}
@Test(groups= {"Smoke"})
public void MobileLoginHomeLoan() {
	//Appium code to login 
	System.out.println("MobileLoginHomeLoan");
}
@Test
public void LoginAPIHomeLoan() {
	//Rest API automation
	System.out.println("APILoginHomeLoan");
}


}