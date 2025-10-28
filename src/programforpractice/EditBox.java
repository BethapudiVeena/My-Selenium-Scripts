package programforpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class EditBox {

	public static void main(String[] args) throws InterruptedException {
		
	
	/*Write script to perform following operations in "username" Editbox at SF application 
	login page
	-To focus on "username" Editbox
	-To enter "Mindq"
	-To read value from Editbox
	-To clear data*/
	
		//to intialize the browser
	WebDriver driver = new ChromeDriver();
	driver.get("https://login.salesforce.com");
	driver.manage().window().maximize();
	
	//to focus on the Username and write the name
	driver.findElement(By.id("username")).click();
	driver.findElement(By.id("username")).sendKeys("Mindq");
	Thread.sleep(3000);
	//to read th value
	String uid = driver.findElement(By.id("username")).getDomProperty("value");
	System.out.println(uid);
	Thread.sleep(3000);
	//to clear the data
	driver.findElement(By.id("username")).clear();
	
	
	
}
}