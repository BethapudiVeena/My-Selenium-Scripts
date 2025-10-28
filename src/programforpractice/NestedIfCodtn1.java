package programforpractice;

import java.util.Scanner;

public class NestedIfCodtn1 {

	public static void main(String[] args) {
		/*Ex: Write program to find student grade based on given marks
		whereas marks are 90 or above will be Grade "A"
		marks are 80 or above will be Grade "B"
		marks are 70 or above will be Grade "C"
		other than those marks then Grade is "D*/
		int stMrks;
		String stGrades =" ";
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter Student Marks");
	    stMrks =sc.nextInt();
	    sc.close();
	    if(stMrks>=90) {
	    	stGrades = "A";
	    	
	    }
	    else if (stMrks>=80) {
	    	stGrades = "B";
	    }
	    else if (stMrks>=70) {
			stGrades = "C";
		}else {
			stGrades = "D";
		}
		System.out.println("Student Marks are:"+stMrks );
		System.out.println("Student Grade is:"+stGrades);
			
		
		
		
		
	}

}
