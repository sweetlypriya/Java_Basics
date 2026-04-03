package collection;

import java.util.LinkedHashSet;
import java.util.Set;

public class Set_LinkedHashSet {

	public static void main(String[] args) {
		Set<Integer> li = new LinkedHashSet<>(); //Insertion order
		li.add(null);//allow only single null no duplicate null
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
