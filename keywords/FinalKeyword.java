package keywords;

public final class FinalKeyword { //class level - class cannot be subclasses
	
	public final void studentDetails() { //method level - method cannot be overridden in subclass
		
		final int i=98; //Variable level- it cannot be changed
		System.out.println("Marks:"+i);
		//i=56; Variable can be assigned only once if final keyword is used
		

	}

	public static void main(String[] args) {
		
		FinalKeyword fk = new FinalKeyword();
		fk.studentDetails();
		

	}

}
