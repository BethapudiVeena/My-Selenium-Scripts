package programforpractice;

import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElseIfCondition1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Username");
		String Uname = sc.nextLine();
		System.out.println("Enter Password");
		String pwd = sc.nextLine();
        sc.close();
        WebDriver driver = new ChromeDriver();
        driver.get("https://demo.guru99.com/test/newtours/index.php");
        driver.manage().window().maximize();
        
        driver.findElement(By.name("userName")).sendKeys(Uname);
        driver.findElement(By.name("password")).sendKeys(pwd);
        driver.findElement(By.name("submit")).click();
        String pgTitle = driver.getTitle();
        if(pgTitle.equals("Login: Mercury Tours")) {
        	System.out.println("Successful Login Operation");
        }else {
        	System.out.println("Unsuccessful Login Operation");
        }
	}

}
