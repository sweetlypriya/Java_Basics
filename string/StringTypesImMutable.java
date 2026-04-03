package string;

public class StringTypesImMutable {

	public static void main(String[] args) {
		String s="Sunday";
		String s1="Monday";
		String s3="Monday";
		
		//Immutable
		int identityHashCode = System.identityHashCode(s3);
		int identityHashCode2 = System.identityHashCode(s1);
		int identityHashCode3 = System.identityHashCode(s);
		
		//Duplicate values shares the same Memory-literal
		System.out.println("s3:"+identityHashCode);
		System.out.println("s1:"+identityHashCode2);
		System.out.println("s:"+identityHashCode3);
		
		//Concatenation creates new memory
		
		String concat = s1.concat(s3);
		System.out.println("Concat:"+concat);
		
		int identityHashCode4 = System.identityHashCode(concat);
		System.out.println("concat:"+identityHashCode4);
		
		
	}

}
