package string;

public class StringDemo6 {

	public static void main(String[] args) {
		String s = "Welcome to java class";
		String[] split = s.split("\\s+");
		
		for(String s1 : split) {
			System.out.println(s1);
		}
		
		System.out.println("==========");
		
		String[] splitl = s.split("l");
		
		for(String s2 : splitl) {
			System.out.println(s2);
		}
		
		System.out.println("===========");
		
		String substring = s.substring(0, 7);
		System.out.println(substring);
		
		System.out.println("============");
		
		String ss= "Welcome";
		String replaceAll = ss.replaceAll("[aeiouAEIOU]", "@");
		System.out.println(replaceAll);
		

	}

}
