package javaconcepts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserComnds2 {

	public static void main(String[] args) {
		//Ex 2 Develop ATS to open FB and Google applications in chrome browser in different TAB
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://facebook.com");
		driver.switchTo().newWindow(WindowType.TAB);
		driver.navigate().to("https://google.com");
		
	}

}
