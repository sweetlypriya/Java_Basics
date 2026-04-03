package basicprogram;

public class OccuranceCharStr {

	public static void main(String[] args) {
		String str = "Occurence";
		char ch = 'c';
		int count = 0;
		
		for(int i=0;i<str.length();i++) {
			if(str.charAt(i)==ch) {
				count++;
			}
		}
		System.out.println("the count of"+ch+"is"+count);
		
		
		
	}

}


