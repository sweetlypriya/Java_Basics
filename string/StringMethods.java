package string;

public class StringMethods {

	public static void main(java.lang.String[] args) {
		String s = "Hello world";
		String s1="February";
		String s2="";
		String s3=" ";
		String s4="january";
		String s5="Hello World";
		
		char charAt=s.charAt(4);
		System.out.println("CharAt: "+charAt);
		
		String concat = s.concat(s1);
		System.out.println("Concat: "+concat);
		
		boolean empty = s3.isEmpty();
		System.out.println("Empty: "+empty);
		
		boolean blank = s3.isBlank();
		System.out.println("Blank: "+ blank);
		
		boolean contains = s.contains(s5);
		System.out.println("Contains: "+contains);
		
		boolean endsWith = s1.endsWith("ary");
		System.out.println("endsWith: "+endsWith);
		
		boolean equals = s.equals(s5);
		System.out.println("equals: "+equals);
		
		boolean equalsIgnoreCase = s.equalsIgnoreCase(s5);
		System.out.println("equalsIgnoreCase: "+equalsIgnoreCase);
		
		int indexOf = s.indexOf('o');
		System.out.println("indexOf: "+indexOf);
		
		int lastIndexOf = s.lastIndexOf('o');
		System.out.println("lastIndexOf:"+lastIndexOf);
		
		int length = s.length();
		System.out.println("length: "+length);
		
		String replace = s4.replace("january", "March");
		System.out.println("replace: "+ replace);
		
		boolean startsWith = s.startsWith("Jan");
		System.out.println("startsWith: "+startsWith);
		
		String lowerCase = s.toLowerCase();
		System.out.println("lowerCase: "+lowerCase);
		
		String upperCase = s4.toUpperCase();
		System.out.println("upperCase: "+upperCase);
		
	
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
