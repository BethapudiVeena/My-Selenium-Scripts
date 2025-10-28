package javaconcepts;

public class StringMethods {

	public static void main(String[] args) {
		String str = "Software Testing";
		
		System.out.println(str.charAt(3));
		System.out.println(str.length());
		System.out.println(str.toLowerCase());
		System.out.println(str.toUpperCase());
		System.out.println(str.equals("soft"));
		System.out.println(str.equalsIgnoreCase("test"));
		System.out.println(str.startsWith("S"));
		System.out.println(str.endsWith("ng"));
		System.out.println(str.replace("ware","endv"));
		System.out.println(str.contains("Test"));
		System.out.println(str.substring(0, 7));
		System.out.println(str.concat(str));
		System.out.println(str.trim());
		System.out.println(str.replace(" ", ""));
		System.out.println(str.replace("e", "@"));
		System.out.println(str.substring(5));
	}
}