package inheritance;

public class Marks extends Student{
	
	private void mark() {
		System.out.println("English : 100");
		System.out.println("Maths : 98");
		System.out.println("Tamil : 100");
		System.out.println("Computer : 99");

	}

	public static void main(String[] args) {
		Marks m = new Marks();
		m.schoolName();
		m.studentDetail();
		m.mark();
		

	}

}
