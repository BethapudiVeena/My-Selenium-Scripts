package javaconcepts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserComnds4 {

	public static void main(String[] args) {
	/*	Ex:4 Develop the ATS to perform following operation on Chrome Browser
		-To open FB
		-To read page title
		-To read page URL
		-To close browser*/
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://facebook.com");
		String pgTitle = driver.getTitle();
		System.out.println(pgTitle);
		String crntTit = driver.getCurrentUrl();
		System.out.println(crntTit);
		

	}

}
