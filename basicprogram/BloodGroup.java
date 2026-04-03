package basicprogram;

import java.util.Scanner;

public class BloodGroup {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter if Rhd antigen is present or not: ");
		String rhd = sc.next();
		System.out.println("Enter the antigens present in Red Blood Cells: ");
		String antigen = sc.next();
		System.out.println("Enter the antibodies present in the plasma: ");
		String antiBodies = sc.next();
		
		/*String rhd="yes";
		String antigen="none";
		String antiBodies="AB";*/
		
		
		
		if(rhd.equalsIgnoreCase("yes")) {
			if(antigen.equalsIgnoreCase("A")&&antiBodies.equalsIgnoreCase("B")) {
				
				System.out.println("Blood group is A+ve");
				
			}
			else if(antigen.equalsIgnoreCase("B")&&antiBodies.equalsIgnoreCase("A")) {
				
				System.out.println("Blood group is B+ve");
			}
			else if(antigen.equalsIgnoreCase("none")&&antiBodies.equalsIgnoreCase("AB")) {
				
				System.out.println("Blood group is O+ve");
				
			}
			else if(antigen.equalsIgnoreCase("AB")&&antiBodies.equalsIgnoreCase("none")) {
				
				System.out.println("Blood group is AB+ve");
				
			}
			
			else {
				System.out.println("Invalid Combination of antigens and antibodies");
			}
		}
		
		else if(rhd.equalsIgnoreCase("no")) {
			if(antigen.equalsIgnoreCase("A")&&antiBodies.equalsIgnoreCase("B")) {
				
				System.out.println("Blood group is A-ve");
				
			}
			else if(antigen.equalsIgnoreCase("B")&&antiBodies.equalsIgnoreCase("A")) {
				
				System.out.println("Blood group is B-ve");
			}
			else if(antigen.equalsIgnoreCase("none")&&antiBodies.equalsIgnoreCase("AB")) {
				
				System.out.println("Blood group is O-ve");
				
			}
			else if(antigen.equalsIgnoreCase("AB")&&antiBodies.equalsIgnoreCase("none")) {
				
				System.out.println("Blood group is AB-ve");
				
			}
			else {
				System.out.println("Invalid Combination of antigens and antibodies");
			}
		}
		else {
			System.out.println("Invalid input of Rhd antigen");
		}
		
		sc.close();
		
	}

}
