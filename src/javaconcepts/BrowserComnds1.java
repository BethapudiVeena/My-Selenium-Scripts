package javaconcepts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserComnds1 {

	public static void main(String[] args) {
		/*1 Write script to perform following operations on Chrome Browser
		Step 1: To launch Chrome Browser
		Step 2: To open FB application
		Step 3: To maximize Browser window
		Step 4: To read page source code
		Step 5: To close application*/
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https:/facebool.com");
		String pgSrc = driver.getPageSource();
		System.out.println(pgSrc);
        driver.close();
	}

}
