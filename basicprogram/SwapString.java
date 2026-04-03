package basicprogram;

public class SwapString {

	public static void main(String[] args) {
		
		String s1= "Sweetly";
		String s2="Priya";
		
		String s3= s1+s2;
		System.out.println(s3);
		
		String s4 = s3.substring(0, 7);
		System.out.println(s4);
		
		String s5 = s3.substring(7, 12);
		System.out.println(s5);
		
		s1=s5;
		s2=s4;
		
		System.out.println("String s1="+s1);
		System.out.println("String s2="+s2);
	}

}
