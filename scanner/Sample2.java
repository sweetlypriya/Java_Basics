package scanner;

import java.util.Scanner;

public class Sample2 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Student Name : ");
		String studentName = sc.next();
		
		System.out.println("Enter Mark1:");
		int mark1 = sc.nextInt();
		
		System.out.println("Enter Mark2:");
		int mark2 = sc.nextInt();
		
		System.out.println("Enter Mark3:");
		int mark3 = sc.nextInt();
		
		System.out.println("Enter Mark4:");
		int mark4 = sc.nextInt();
		
		System.out.println("Enter Mark5:");
		int mark5 = sc.nextInt();
		
		System.out.println("Student Name:"+studentName);
		System.out.println("Mark 1:"+mark1);
		System.out.println("Mark 2:"+mark2);
		System.out.println("Mark 3:"+mark3);
		System.out.println("Mark 4:"+mark4);
		System.out.println("Mark 5:"+mark5);
		
		int total = mark1 + mark2 + mark3 + mark4 + mark5;
		System.out.println("Total Marks:"+total);
		
		int average = total/5;
		System.out.println("Average :"+average);
		
		sc.close();

	}

}
