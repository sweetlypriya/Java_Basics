package string;

public class StringDemo3 {

	public static void main(String[] args) {
		String s1 = "velmurugank451@gmail.com";
		
		if(s1.contains("@")) {
			System.out.println("Valid Email Id");
		}
		else {
			System.out.println("Invalid Email Id");
		}
		
		
		String s2 = "5-35-2a,venkatesh nivas,Aruppukottai";
		
		if(s2.contains("pincode")){
			System.out.println("Valid Address");
		}
		else {
			System.out.println("Invalid Address");
		}
		
		String s3 = "Nishakerala24@gmail.com";
		boolean contains = s3.contains("@");
		System.out.println("Email contains @ or not: "+contains);
		
		String s4 = "90954a6o78";
		String ss = "78658584";
		if(s4.matches("[0-9]+")) {
			System.out.println("Char:Valid");
		}
		else {
			System.out.println("Char:Invalid");
		}
	
		
		String s5= "89034256972365";
		String s6 = "9095484678";
		
		int length = s5.length();
		int length2 = s6.length();
		
		if(length2>10) {
			System.out.println("invalid");
		}
		else {
			System.out.println("valid");
		}
		
		if(length>10) {
			System.out.println("invalid");
		}
		else {
			System.out.println("valid");
		}
		
	}

}
