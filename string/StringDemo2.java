package string;

public class StringDemo2 {

	public static void main(String[] args) {
		String s1 = "Java";
		String s2 = "Java";
		String s3 = "java";
		String s4 = "Green Technology";
		String s5 = "GreenTechnology";
		String s6 = "Nisha";
		String s7 = "nisha";
		
		boolean equals1 = s1.equals(s2);
		boolean equals2 = s1.equals(s3);
		boolean equals3 = s4.equals(s5);
		
		
		System.out.println(equals1);
		System.out.println(equals2);
		System.out.println(equals3);
		
		if(equals1) {
			System.out.println("Both Strings are equal");
		}
		else {
			System.out.println("Both Strings are not Equal");
		}
		
		boolean equalsIgnoreCase = s1.equalsIgnoreCase(s3);
		System.out.println(equalsIgnoreCase);
		
		boolean equalsIgnoreCase2 = s3.equalsIgnoreCase(s5);
		System.out.println(equalsIgnoreCase2);
		
		boolean equalsIgnoreCase3 = s6.equalsIgnoreCase(s7);
		System.out.println(equalsIgnoreCase3);
		
	}

}
