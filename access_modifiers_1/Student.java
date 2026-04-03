package access_modifiers_1;

import access_modifiers_2.Student2;

public class Student extends Student2 {

	public static void main(String[] args) {
		Teacher t1=new Teacher();
		
		System.out.println(t1.a);
		
		Student2 s2=new Student2();
		System.out.println(s2.b);
		
		t1.num();
		
		Student s1=new Student();
		
		System.out.println(t1.mul);
		System.out.println(s1.stc);
		
		

	}

}
