package string;

public class StringTypeMutable {

	public static void main(String[] args) {
		//Mutable
		
		StringBuilder s1=new StringBuilder("Program");
		StringBuffer s2=new StringBuffer("Program");
		
		int identityHashCode = System.identityHashCode(s1);
		int identityHashCode2 = System.identityHashCode(s2);
		
		//duplicate value create new memory-non literal
		System.out.println("s1:"+identityHashCode);
		System.out.println("s2:"+identityHashCode2);
		
		//Append- Memory will be shared
		StringBuilder append = s1.append(s2);
		System.out.println("append:"+append);
		
		int identityHashCode3 = System.identityHashCode(append);
		System.out.println("append:"+identityHashCode3);

	}

}
