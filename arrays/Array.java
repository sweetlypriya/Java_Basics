package arrays;

public class Array {
	


	public static void main(String[] args) {
		int a[] = new int[5];
		
		a[0]=1;
		a[1]=10;
		a[2]=100;
		a[3]=1000;
		a[4]=10000;
		
		System.out.println(a[4]);
		
		int b[]= {10,20,30,40,50,60};
		
		int length=b.length;
		System.out.println(length);
		
		System.out.println(b[4]);
		
		for(int i=0;i<length;i++) {
			System.out.println(b[i]);
			
		}
		
		for(int i:a) {  //print all the values
			
			System.out.println(i);
			
		}
		

	}

}
 