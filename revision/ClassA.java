package revision;

public class ClassA {
	
	public void employeeDetails(int a) {
		System.out.println("Salary is :" + a);
	}
	
	public void employeeDetails(String b) {
		System.out.println("employe name : "+b);
	}
	
	public void employeeDetails(int a,String b) {
		System.out.println("designation : " + b +" Year of Experience : " +a);
	}
	
	public static void main(String[] args) {
		ClassA a=new ClassA();
		a.employeeDetails(5000);
		a.employeeDetails("Priya");
		a.employeeDetails(5, "Analyst");
	}
	
	
}
