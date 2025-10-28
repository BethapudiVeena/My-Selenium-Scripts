package programforpractice;

import java.util.Scanner;

import com.google.common.base.CaseFormat;

public class SwitchCase {

	public static void main(String[] args) {
		//Ex: Write program to display colour name based on given character from "RGB"
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Any One Letterr from 'RGB'");
		String clr = sc.nextLine();
		sc.close();
		switch(clr.toUpperCase()) {
		case "R": 
			System.out.println("Your choice is red colour");
			break;
		case "G" :
			System.out.println("Your choice is green colour");
			break;
		case "B" :
			System.out.println("Your choice is blue colour");
		break;
		default:
		System.out.println("Invalid Content");
		}
		
			

	}

}
