package basicprogram;

public class gaagle {

	public static void main(String[] args) {
		String s="www.gaagle.com";
		String s1="Welcome to java";
		
		String replace = s.replace("gaagle", "google");
		System.out.println(replace);
		
		String substring = replace.substring(4, 10);
		System.out.println(substring);
		
		String[] split = s1.split(" ");
		for (String string : split) {
			
			System.out.println(string);
		
			
		}
		

	}

}
