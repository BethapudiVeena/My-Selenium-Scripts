package programforpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PushBotton {

	public static void main(String[] args) {
		/*write script to read visible text and "name" attribute values of "Login" button in FBHome page and also click 
		on that element if it is enabled*/
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://facebook.com");
		driver.manage().window().maximize();
		
		WebElement lgnBtn = driver.findElement(By.name("login"));
		lgnBtn.getDomAttribute("value");
		
		
		
		
	}

}
