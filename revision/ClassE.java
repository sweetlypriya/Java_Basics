package revision;

public class ClassE implements ClassF{
	
	@Override
	public void pig() {
		System.out.println("Oink Oink");
	}
		
	@Override
	public void lion() {
		System.out.println("Roars");
		
	}
	public static void main (String[] args) {
		ClassE e = new ClassE();
		e.pig();
		e.lion();
	}

}
