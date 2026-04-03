package collection;

import java.util.LinkedList;
import java.util.List;

public class List_LinkedList {

	public static void main(String[] args) {
		List<Integer> li= new LinkedList<>();
		li.add(null);
		li.add(100);
		li.add(200);
		li.add(null);
		li.add(800);
		
		System.out.println(li);
		
		int size = li.size();
		System.out.println(size);
		
		li.clear();
		System.out.println(li);

	}

}
