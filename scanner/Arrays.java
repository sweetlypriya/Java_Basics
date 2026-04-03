package scanner;

import java.util.Scanner;

public class Arrays {

	public static void main(String[] args) {
		
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the length of array b: ");
        int length = sc.nextInt();
        int b[] = new int[length];
        
        System.out.println("Enter " + length + " values for array b:");
        for (int i = 0; i < length; i++) {
            System.out.print("Enter value for index " + i + ": ");
            b[i] = sc.nextInt();
        }
        
        System.out.println("Length of array b: " + length);

        System.out.println("Fifth element of array b: " + b[4]);

        
        System.out.println("Printing all elements of array b:");
        for (int i = 0; i < length; i++) {
            System.out.println(b[i]);
        }
        
		sc.close();
		
		
	}

}
