package oopsconcepts;

public class StaticMethodDemo{
	public static int result;
	public static void addOne() {
		 int a = 10;
		int b = 20;
		result = a+b;
		System.out.println("Addition of two integers is :"+ result);
	
	}
	public static void multiOne() {
		int a = 10;
		int b = 5;
		result = a*b;
		System.out.println("Multiplication oftwo numbers :"+result);
	}
	public static void main(String[] args) {
		
		addOne();
		multiOne();
		
	}

}
