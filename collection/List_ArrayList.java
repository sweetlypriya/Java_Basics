package collection;

import java.util.ArrayList;
import java.util.List;

public class List_ArrayList {

	public static void main(String[] args) {
		List<Integer> li = new ArrayList<>(); //insertion order
		li.add(null);//allow duplicate null value
		li.add(100);
		li.add(900);
		li.add(null);
		li.add(300);
		li.add(100);//allow duplicate values
		
		System.out.println(li);
		
		int size = li.size();
		System.out.println(size);
		
		li.clear();
		System.out.println(li);
		

	}

}
