package javaconcepts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Browsercomnds3 {

	public static void main(String[] args) throws InterruptedException {
	
		//Ex:3 Write script to operate browser using some navigate() methods
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://facebook.com");
		
		Thread.sleep(3000);
		driver.navigate().to("https://google.com");
		driver.navigate().refresh();
		Thread.sleep(3000);
		driver.navigate().back();
		Thread.sleep(3000);
		driver.navigate().forward();
	

	}

}
