package keywords;

public class ThisKeyword {
	
	//this keyword is used to access only current class
	int i=35;
	
	public void marks() {
		System.out.println(this.i);

	}
	
	

	public static void main(String[] args) {
		ThisKeyword th = new ThisKeyword();
		th.marks();

	}

}
