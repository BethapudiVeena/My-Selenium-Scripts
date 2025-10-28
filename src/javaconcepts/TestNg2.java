package javaconcepts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TestNg2 {
	/*Ex-32: Develop ATS for following scenarios
	https://sarathi.parivahan.gov.in/sarathiservicecov2/sarathiHomePublic.do in that
	1. Click Apply Online
	2. new Learners Licence
	3. Click Continue
	4. Then After Click Submit
	5. After That One Form Is Open
	6. Fill That Form and Click Submit*/
	@BeforeClass
	public void setUp() {
		System.out.println("Initialise the browser and open url");
		}
	@Test(priority = 1)
	public void clickApply() {
		System.out.println("Click on the apply Button");
	
	}
	@Test(priority = 2)
	public void newLinc() {
		System.out.println("Click on the new learners licence");
		
	}
	@Test(priority = 3)
	public void click() {
		System.out.println("Click continue");
		
	}
	@Test(priority = 4)
	public void fillUp() {
		System.out.println("Fillup the form");
		
	}
	@AfterClass
	public void tearDown() {
		System.out.println("close the app");
	}
		
	}


