package string;

public class StringDemo5 {

	public static void main(String[] args) {
		String s1 = "NISHANTHI";
		String s2 = "nishanthi";
		String s3 = "WelcomE";
		String s4 = "WelComeToJava";
		
		String lowerCase = s1.toLowerCase();
		System.out.println(lowerCase);
		
		String upperCase = s2.toUpperCase();
		System.out.println(upperCase);
		
		String upperCase2 = s3.toUpperCase();
		System.out.println(upperCase2);
		
		String s5 = "Welcome to class java";
		String s6 = "Hai i am nisha";
		
		boolean startsWith = s5.startsWith("Welcome");
		System.out.println("Starts With : "+startsWith);
		
		boolean startsWith2 = s6.startsWith("Welcome");
		System.out.println("Starts With : "+startsWith2);
		
		String s7 = "Welcome to java class";
		String s8 = "";
		
		boolean endsWith = s7.endsWith("class");
		System.out.println("Ends With : "+endsWith);
		
		boolean endsWith2 = s7.endsWith("java");
		System.out.println("Ends With : "+endsWith2);
		
		boolean empty = s7.isEmpty();
		System.out.println("Empty : "+empty);
		
		boolean empty2 = s8.isEmpty();
		System.out.println("Empty2: "+empty2);
		
		String s9="Nisha";
		String s10="nisha";
		String s11="nia";
		
		boolean equals = s9.equals(s10);
		System.out.println("Equals: "+equals);
		
		boolean equalsIgnoreCase = s9.equalsIgnoreCase(s10);
		System.out.println("Compare: "+equalsIgnoreCase);
		
		
		boolean equals2 = s11.equals(s10);
		System.out.println("Equals2: "+equals2);
		
		boolean equalsIgnoreCase2 = s11.equalsIgnoreCase(s10);
		System.out.println("Compare2: "+equalsIgnoreCase2);
		

	}

}
