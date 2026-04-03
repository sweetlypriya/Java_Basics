package inheritance;

public class Student extends SchoolDetails{
	public void studentDetail() {
		System.out.println("Student Name : Daniel");
		System.out.println("Student Rollno : 2001112");
		System.out.println("Class : 1 D");
		

	}
	
	public static void main(String[] args) {
		Student details = new Student();
		details.schoolName();
		details.studentDetail();
	}

}
