package programforpractice;

import java.util.Scanner;

public class NestedifCodtn2 {

	public static void main(String[] args) {
		/*Consider a Program Girls with Red dress class 1
		 Green dress class2
		  Yellow Dress Class3
		 pink Dress class4*/
		String glDress="";
		String glClass="";
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Gilrs Dress Colour");
		glDress = sc.nextLine();
		if(glDress.equals("Red")) {
			 glClass= "one";	 
		}
		else if (glDress.equals("Green")) {
			glClass = "Two";
			
		}else if(glDress.equals("Blue")) {
			glClass = "Three";
		}else {
			glClass = "Five";
		}
		System.out.println("Girls Dress Colour is:"+glDress);
		System.out.println("Girls class is:"+glClass);
         sc.close();
	}

}
