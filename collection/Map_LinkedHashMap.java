package collection;

import java.util.LinkedHashMap;
import java.util.Map;

public class Map_LinkedHashMap {

	public static void main(String[] args) {
		Map<String,Integer> m=new LinkedHashMap<>(); //Insertion Order
		m.put("English", 90);//English is a duplicate so it will override and print English = 98
		m.put(null, 87);//checks key value and has duplicate key value so it will override and print null=null
		m.put("Maths", null);//checks value and has duplicate and value will not override
		m.put(null, null);
		m.put("English", 98);
		m.put("Science", null);
		m.put("Computer", 95);
		m.put("GK", 95);
		
		System.out.println(m);
		
		int size = m.size();
		System.out.println(size);

	}

}
