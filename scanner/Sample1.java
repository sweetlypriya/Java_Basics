package scanner;

import java.util.Scanner;

public class Sample1 {
	

	public static void main(String[] args) {
		
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("EmpId:");
		int empId = sc.nextInt();			
		
		System.out.println("EmpName:");
		String empName =sc.next();
		
		System.out.println("EmpMail:");
		String empMail=sc.next();
		
		System.out.println("EmpPhoneNo:");
		String empPhoneNo = sc.next();
		
		System.out.println("EmpSalary:");
		double empSalary = sc.nextDouble();
		
		System.out.println("EmpGender:");
		String empGender = sc.next();
		
		System.out.println("EmpCity:");
		String empCity = sc.next();
		
		System.out.println("Employee Id:"+empId);
		System.out.println("Employee Name:"+empName);
		System.out.println("Employee Mail:"+empMail);
		System.out.println("Employee Phone No:"+empPhoneNo);
		System.out.println("Employee Salary:"+empSalary);
		System.out.println("Employee Gender:"+empGender);
		System.out.println("Employee City:"+empCity);
		
		sc.close();

	}

}
