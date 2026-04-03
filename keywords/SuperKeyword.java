package keywords;

public class SuperKeyword extends ThisKeyword {
	
	//Super Keyword only access from parent class values
	
	int i=98;
	
	public void count() {
		System.out.println("This:"+this.i); //access from current class
		System.out.println("Super:"+super.i);//access from parent class

	}

	public static void main(String[] args) {
		SuperKeyword sp =new SuperKeyword();
		sp.count();
		

	}

}
