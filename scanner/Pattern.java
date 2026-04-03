package scanner;

import java.util.Scanner;

public class Pattern {

	public static void main(String[] args) {
			Scanner sc = new Scanner(System.in); 
			System.out.println("Enter Number Of Rows : ");
			int rows = sc.nextInt();
			
			
			for(int i=0;i<rows;i++) {
				for(int j=0;j<=i;j++) {
					System.err.print("*");
				}
				System.out.println();
			}
			
			for(int i=rows-1;i>=0;--i) {
				for(int j=0;j<=i-1;++j) {
					System.out.print("*");
				}
				System.out.println();
			}
			sc.close();
	}
}
