package oopsconcepts;

public class NonStaticMethodDemo {
	public static int result;
	public void addOne() {
		int a = 7;
		int b = 5;
		result = a+b;
		System.out.println("addition of two integers is: "+result);
	}
	public void multiTwo() {
		int a = 7;
		int b = 5;
		result = 7*5;
		System.out.println("Multiplication of two integers is: "+result);
	}

	public static void main(String[] args) {
		NonStaticMethodDemo nsd = new NonStaticMethodDemo();
		nsd.addOne();
		nsd.multiTwo();
		

	}

}
