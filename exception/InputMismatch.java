package exception;

import java.util.Scanner;

public class InputMismatch {
	

	public static void main(String[] args) {
		
		try {
		
		Scanner sr = new Scanner(System.in);
		
		System.out.println("Enter numbers:");
		
		int nextInt = sr.nextInt();
		
		System.out.println(nextInt);
		
		sr.close();
		}
		
	
		catch(Exception e1) {
			System.out.println("Input Mismatch Exception");
		}
		
		finally
		{
			System.out.println("Give input in integers");
		}
		
		

		
		

	}

}
