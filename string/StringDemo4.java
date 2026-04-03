package string;

public class StringDemo4 {

	public static void main(String[] args) {
		String s1 = "Welcome to class java";
		String s2 = "Greens Adayar";
		String s3 = "Nishakerala24@gmail.com";
		String s4 = "5-35-2a,venkatesh nivas,Aruppukottai,pincode-626101";
		
		String replace = s1.replace("java", "Sql");
		System.out.println(replace);
		
		String replace2 = s2.replace("Adayar", "OMR");
		System.out.println(replace2);
		
		String replace3 = s1.replace(" ", "#");
		System.out.println(replace3);
		
		if(s3.contains("gmail")) {
			String replace4 = s3.replace("gmail", "yahoo");
			System.out.println(replace4);
		}
		
		if(s4.contains("pincode")) {
			String replace4 = s4.replace(",pincode-626101", " ");
				System.out.println(replace4);
		}
	}

}
