package inheritance;

public class Student_1 extends SchoolDetails{
	private void studentDetails() {
		System.out.println("Student Name : Ryan");
		System.out.println("Student RollNo : 2001100");
	}
	
	private void studentMarks() {
		System.out.println("English : 100");
		System.out.println("Maths : 98");
		System.out.println("Tamil : 100");
		System.out.println("Computer : 99");

	}
	

	public static void main(String[] args) {
		Student_1 s1 = new Student_1();
		s1.studentDetails();
		s1.schoolName();
		s1.studentMarks();
		

	}

}
