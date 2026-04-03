package revision;

public class ClassC extends ClassB {
	
	@Override
	public void bonusDetails(int a) {
		super.bonusDetails(a);
	}
	
	@Override
	public void employeeDetails(int a, String b) {
		super.employeeDetails(a, b);
	}
	 
	@Override
	public void variablePay(String b) {
		super.variablePay(b);
	}

	public static void main(String[] args) {
		ClassC c= new ClassC();
		c.bonusDetails(1000);
		c.employeeDetails(50000, "Salary");
		c.variablePay("Variable");
		
		
		

	}

}
