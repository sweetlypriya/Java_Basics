package exception;

public class StringIndex {

	public static void main(String[] args) {
		
		String s="Test";
		
		try {
		char charAt = s.charAt(5);
		System.out.println(charAt);
		}
		
		catch(ArithmeticException e2){
			System.out.println("ArithmeticException");			
		}
		
		catch(StringIndexOutOfBoundsException e1) {
			System.out.println("String Index Out Of Bonds Exception");
		}
		catch(Exception e){
			System.out.println("String Index Out Of Bonds");
		}
		

	}

}
