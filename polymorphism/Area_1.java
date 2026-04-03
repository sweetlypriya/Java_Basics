package polymorphism;

public class Area_1 {
	//Method Overloading
	
	public void AreaName(String s) {
		System.out.println("Area Name : " + s);
	}
	
	public void PeopleDetails(String p,int i) {
		System.out.println("No of " + p + ":" + i);
	}
	
	public void TotalNo(int i) {
		System.out.println("Total no of people : " + i);
	}
	
	public static void main(String[] args) {
		
		Area_1 a1 = new Area_1();
		a1.AreaName("Anna Nagar");
		a1.PeopleDetails("Men", 1000);
		a1.PeopleDetails("Women", 1100);
		a1.PeopleDetails("Kids", 600);
		a1.TotalNo(2700);
		
		
	}

}
