package collection;

import java.util.Set;
import java.util.TreeSet;

public class Set_TreeSet {

	public static void main(String[] args) {
		Set<Integer> li = new TreeSet<>(); //ascending order
	//	li.add(null);//null is not allowed
		li.add(100);
		li.add(800);
		li.add(400);
	//	li.add(null);
		li.add(100);//duplicate values not allowed
		System.out.println(li);
		
		int size = li.size();
		System.out.println(size);
		
		li.clear();
		System.out.println(li);

	}

}
