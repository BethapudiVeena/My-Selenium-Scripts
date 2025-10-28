package programforpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EditBox2 {

	public static void main(String[] args) throws InterruptedException {
		// Develop the ATS to prove that sendKeys() method will not overwrite the existing value in Editbox
		WebDriver driver = new ChromeDriver();
		driver.get("https://login.salesforce.com");
		driver.manage().window().maximize();
		
		WebElement uidEle = driver.findElement(By.id("username"));
		uidEle.clear();
		uidEle.sendKeys("Software");
		Thread.sleep(3000);
		uidEle.sendKeys("Testing");
		String uid = uidEle.getDomProperty("value");
		if(uid.equals("SoftwareTesting")) {
			System.out.println("sendKeys() method doesnot overwrite the exixting value");
		}else {
			System.out.println("sendKeys() method Overwrite the existing value");
		}
		

	}

}
