package collection;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

public class Demo1 {

	public static void main(String[] args) {
		
		List<Integer> l = new ArrayList<>();
		l.add(10);
		l.add(20);
		l.add(30);
		l.add(90);
		l.add(10);
		l.add(10);
		l.add(40);
		l.add(50);
		
		int size = l.size();
		System.out.println("Array List: "+size);
		
		int indexOf = l.indexOf(10);
		System.out.println("First index value of 10: "+indexOf);
		
		int lastIndexOf = l.lastIndexOf(10);
		System.out.println("Last index of 10: "+lastIndexOf);
		
		int indexOf2 = l.indexOf(50);
		System.out.println("Last index of 50: "+indexOf2);
		
		int indexOf3 = l.indexOf(90);
		System.out.println("Last index of 90: "+indexOf3);
		
		Integer integer = l.get(2);
		System.out.println("Second index: "+integer);
		
		Integer remove = l.remove(2);
		System.out.println(remove);
		
		Integer integer1 = l.get(2);
		System.out.println("Second index: "+integer1);
		
		
		
		List<Integer> li = new LinkedList<>();
		li.add(100);
		li.add(200);
		li.add(300);
		li.add(400);
		li.add(500);
		li.add(600);
		li.add(700);
		
		int size2 = li.size();
		System.out.println("Linked List: "+size2);
		
		Integer integer2 = li.get(4);
		System.out.println("4th index: "+integer2);
		
		List<Integer> vl = new Vector<>();
		vl.add(105);
		vl.add(205);
		vl.add(305);
		vl.add(405);
		vl.add(505);
		vl.add(605);
		vl.add(705);
		vl.add(805);
		
		int size3 = vl.size();
		System.out.println("Vector: "+size3);
		
		Integer integer3 = vl.get(7);
		System.out.println("8th index: "+integer3);
		
		

	}

}
