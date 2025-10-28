package javaconcepts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserCommands {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://facebook.com");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		String tit = driver.getTitle();
		System.out.println(tit);

		
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://google.com");
		
		driver.navigate().back();
		
		
		
		
	}

}
