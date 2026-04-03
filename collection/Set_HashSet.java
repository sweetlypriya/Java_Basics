package collection;

import java.util.HashSet;
import java.util.Set;

public class Set_HashSet {

	public static void main(String[] args) {
		Set<Integer> li = new HashSet<>(); //random order
		li.add(null);//allow only one null no duplicate null
		li.add(100);
		li.add(800);
		li.add(400);
		li.add(null);
		li.add(100);//duplicate values not allowed
		System.out.println(li);
		
		int size = li.size();
		System.out.println(size);
		
		li.clear();
		System.out.println(li);

	}

}
