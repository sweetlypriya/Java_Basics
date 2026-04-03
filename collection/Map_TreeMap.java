package collection;

import java.util.Map;
import java.util.TreeMap;

public class Map_TreeMap {

	public static void main(String[] args) {
		Map<String,Integer> m=new TreeMap<>();
		m.put("English", 90);
	//	m.put(null, 87);  /key will not allow null
		m.put("Maths", null);
	//	m.put(null, null);
		m.put("English", 98);
		m.put("Science", null);
		m.put("Computer", 95);
		m.put("GK", 95);
		
		System.out.println(m);
		
		int size = m.size();
		System.out.println(size);

	}

}
