package string;

public class StringDemo {
	


	public static void main(String[] args) {
		
		String s1 = "GreensTechnology";
		String s2 = "SeleniumAutomationtool";
		String s3 = "Velmurugan";
		String s4 = "j a v a p r o g r a m";
		String s5 = "9095484678";
		
		System.out.println("====Length====");
		int length = s1.length();
		int length2 = s2.length();
		int length3 = s3.length();
		int length4 = s4.length();
		int length5 = s5.length();
		
		System.out.println("Length of S1 : "+length+" S2: "+length2+" S3: "+length3+ " S4: "+length4+" S5: "+length5);
		
		System.out.println("====Index====");
		
		int lastIndexOf = s1.lastIndexOf('o');
		System.out.println("last index of O for GreensTechnology: "+lastIndexOf);
		
		int indexOf = s2.indexOf('o');
		System.out.println("Index of O in SeleniumAutomationtool: "+indexOf);
		
		int indexOfS3= s3.indexOf('n');
		System.out.println("Index of n in Velmurugan: "+indexOfS3);
		
		int lastIndexOfS4 = s4.lastIndexOf(' ');
		System.out.println("last index of space : "+lastIndexOfS4);
		
		int indexOfS5 = s5.indexOf('8');
		System.out.println("Index of 8 : "+indexOfS5);
		
		
		System.out.println("====Character====");
		char charAt = s1.charAt(9);
		System.out.println(charAt);
		
		char charAt2 = s2.charAt(11);
		System.out.println(charAt2);
		
		char charAt3 = s3.charAt(4);
		System.out.println(charAt3);
		
		char charAt4 = s4.charAt(8);
		System.out.println(charAt4);
		
		char charAt5 = s5.charAt(8);
		System.out.println(charAt5);
		
		
	}

}
