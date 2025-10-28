package javaconcepts;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestNG1 {
	/*Ex: Create script to perform execution by taking following scenarios into individual 
	methods
	Scenarios:
	This program to launch browser
	This program to refresh the page after each transaction
	This program is to validate user Registration operation
	This program is written to validate login functionality
	This script to set home page of application
	To close browser*/
	@BeforeClass
	public void setUp() {
		System.out.println("To Initisliase the browser");
	}
	@AfterMethod
	public void refresh() {
		System.out.println("To Refresh the page after each transaction");
	}
	@Test(priority = 2)
	public void appLogin() {
		System.out.println("User Login Done");
	}
	@Test(priority = 1)
	public void regOprtn() {
		System.out.println("VAlidate User Registration");
	}
	@BeforeMethod
	public void homePg(){
		System.out.println("Script to set home page after application");
	}
	@AfterClass
	public void TearDown() {
		System.out.println("Close the browser");
	}
	

}
