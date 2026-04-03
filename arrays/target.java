package arrays;

import java.util.Arrays;

public class target {
	
	public static void main(String[] args) {
		
		
		int[] arr= {1,2,5,4,3,7,8,10};
		int target = 7;
		
		Arrays.sort(arr);
		
		int i=0;
		int j=arr.length-1;
		
		while(i<=j) {
			int sum = i+j;
			if(sum==target) {
				System.out.println("{"+i+","+j+"}");
			}
			else if(sum<target) {
				i++;
			}
			else {
				j--;
			}
		}
		
		
		

	}

}
