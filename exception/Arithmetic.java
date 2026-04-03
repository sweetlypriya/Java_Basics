package exception;

public class Arithmetic {

	public static void main(String[] args) {
		
		try {
		int i=10/0;
		
		System.out.println("Result is: "+i);
		}
		catch(Exception e) {
			System.out.println("Arithmetic Exception");
		}

	}

}
