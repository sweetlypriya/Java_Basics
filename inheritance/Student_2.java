package inheritance;

public class Student_2 extends SchoolDetails{
	
	private void studentDetails() {
		System.out.println("Student Name : Matt");
		System.out.println("Student RollNo : 2001200");
	}
	
	private void studentMarks() {
		System.out.println("English : 100");
		System.out.println("Maths : 98");
		System.out.println("Tamil : 97");
		System.out.println("Computer : 99");

	}
	

	public static void main(String[] args) {
		Student_2 s2 = new Student_2();
		s2.studentDetails();
		s2.schoolName();
		s2.studentMarks();


	}

}
