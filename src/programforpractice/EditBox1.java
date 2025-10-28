package programforpractice;




import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EditBox1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://login.salesforce.com");
		driver.manage().window().maximize();
		
		
		WebElement uidEle = driver.findElement(By.id("username"));
		uidEle.click();
		uidEle.sendKeys("Mindq");
		Thread.sleep(3000);
		String val = uidEle.getDomProperty("value");
		System.out.println(val);
		uidEle.clear();
		
		
			


		
	}

}
