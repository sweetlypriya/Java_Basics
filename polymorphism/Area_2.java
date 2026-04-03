package polymorphism;

public class Area_2 extends Area{
	//Method Overriding
	
	@Override
	public void AreaName(String s) {
		System.out.println("Details: ");
		super.AreaName(s);
		
	}
	
	@Override
	public void PeopleDetails(String p, int i) {
		System.out.println("Total No of " + p + ":" + i);
		
	}
	
	@Override
	public void TotalNo(int i) {
		
		super.TotalNo(i);
	}
	
	public static void main(String[] args) {
		Area_2 a2 =new Area_2();
		a2.AreaName("Tambaram");
		a2.PeopleDetails("Men", 2000);
		a2.PeopleDetails("Women", 2500);
		a2.PeopleDetails("Kids", 500);
		a2.TotalNo(5000);
	}

}
