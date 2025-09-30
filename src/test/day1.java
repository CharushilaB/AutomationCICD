package test;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class day1 {

	public static void main(String[] args) {

	}
	@AfterTest
	public void LastExecution() {
		System.out.println("I will execute last i.e. after test");
	}
	
	@Test
	public void Demo() {
		System.out.println("hello");
		//Assert.assertTrue(false);
	}
	@AfterSuite
	public void AfSuite() {
		System.out.println("I am the no 1 from last");
	}
	@Test
	public void Demo2() {
		System.out.println("bye");
	}
}
