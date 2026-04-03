package string;

public class StringTypedemo {

	public static void main(String[] args) {
		String s1="Nisha";
		String s2="Nisha";
		
		int identityHashCode = System.identityHashCode(s1);
		System.out.println("s1:"+identityHashCode);
		
		int identityHashCode2 = System.identityHashCode(s2);
		System.out.println("S2:"+identityHashCode2);
		
		StringBuffer s = new StringBuffer("Nisha");
		StringBuffer s3 = new StringBuffer("Nisha");
		
		int identityHashCode3 = System.identityHashCode(s);
		System.out.println("S:"+identityHashCode3);
		
		int identityHashCode4 = System.identityHashCode(s3);
		System.out.println("S3: "+identityHashCode4);
		
		
		String s4="Rengan";
		String s5="NishaRengan";
		
		int identityHashCode6 = System.identityHashCode(s4);
		System.out.println("S4: "+identityHashCode6);
		
		int identityHashCode5 = System.identityHashCode(s5);
		System.out.println("S5: "+identityHashCode5);
		
		StringBuffer s6 = new StringBuffer("Rengen");
		StringBuffer s7 = new StringBuffer("NishaRengen");
		
		int identityHashCode7 = System.identityHashCode(s6);
		System.out.println("S:"+identityHashCode7);
		
		int identityHashCode8 = System.identityHashCode(s7);
		System.out.println("S3: "+identityHashCode8);
		
		
		

	}

}
