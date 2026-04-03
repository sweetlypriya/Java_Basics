package scanner;

import java.util.Scanner;

public class Sample3 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Student Name: ");
		String studentName = sc.next();
		
		System.out.println("Enter Student Email: ");
		String studentEmail = sc.next();
		
		System.out.println("Enter Student Phone No: ");
		String studentPhoneNo = sc.next();
		
		System.out.println("Enter Student Dept: ");
		String studentDept = sc.next();
		
		System.out.println("Enter Student Gender: ");
		String studentGender = sc.next();
		
		System.out.println("Enter Student City: ");
		String studentCity = sc.next();
		
		System.out.println("Student Name : "+studentName);
		System.out.println("Student Email : "+studentEmail);
		System.out.println("Student Phone No : "+studentPhoneNo);
		System.out.println("Student Dept : "+studentDept);
		System.out.println("Student Geneder : "+studentGender);
		System.out.println("Student City : "+studentCity);
		
		sc.close();
		 

	}

}
