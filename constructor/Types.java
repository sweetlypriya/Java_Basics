package constructor;

//no return type- void

public class Types {
	
	public Types() {
		System.out.println("Non Parameterised or Default Constructor");
	}
	
	public Types(String s) {
		
		System.out.println(s);
		
	}
	
	public Types(int i) {
		
		System.out.println(i + "types");
		
	}

	public static void main(String[] args) {
		
		Types t = new Types();
		Types t1 = new Types("Parameterised Constructor");
		Types t2 =new Types(2);
		

	}

}
