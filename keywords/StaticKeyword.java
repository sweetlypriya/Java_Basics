package keywords;

public class StaticKeyword {
	//Static- Dont want to create object,we can call directly
	
	static{  //Static block
		
		System.out.println("Static block"); 
		
	}
	
	public static void mthd() {  //Static Method
		System.out.println("Static Method"); 

	}

	public static void main(String[] args) {
		
		//StaticKeyword st = new StaticKeyword();
		mthd();
		System.out.println("Main method is also Static");
		

	}

}
