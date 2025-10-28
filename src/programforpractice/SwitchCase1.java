package programforpractice;

import java.util.Scanner;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SwitchCase1 {

	public static void main(String[] args) {
		// Ex : Develop ATS to initialize browser based on given browser name during runtime to open www.google.co.in application.
		WebDriver driver = null;
		String myBrowser ="";
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter anyone Browser Name");
	    myBrowser = sc.nextLine();
		sc.close();
		switch(myBrowser.toUpperCase()){
		case "FF" :
			driver = new FirefoxDriver();
			break;
		case"CHROME":
			driver= new ChromeDriver();
			break;
		case"EDGE":
			driver = new EdgeDriver();
		break;
		default:
			System.out.println("Invalid browser name");
			System.exit(1);
			}
		
			driver.get("https://google.co.in ");
			driver.manage().window().maximize();
		
			
			
		
			
		}
			
			

	}


