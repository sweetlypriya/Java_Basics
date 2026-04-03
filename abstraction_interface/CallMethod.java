package abstraction_interface;

public class CallMethod implements Animals,Bank,Vehicle{ //Multiple Inheritance

	@Override
	public void VehicleName() {
		System.out.println("Vehicle Name : Audi");
		
	}

	@Override
	public void CarDetails() {
		System.out.println("Car Colour : Black");
		
	}

	@Override
	public void OwnerDetails() {
		System.out.println("Owner Name : Ryan");
		
	}

	@Override
	public void BankName() {
		System.out.println("Bank Name : HDFC");		
	}

	@Override
	public void AccountDetails() {
		System.out.println("Acccount No : 987656789");
		
	}

	@Override
	public void Animals() {
		System.out.println("Animal Name : Dog");		
	}

	@Override
	public void Sound() {
		System.out.println("Sound : Bow Bow");		
	}

	@Override
	public void Food() {
		System.out.println("Food : Bone");
		
	}
	
	public static void main(String[] args) {
		CallMethod c = new CallMethod();
		c.BankName();
		c.AccountDetails();
		c.VehicleName();
		c.OwnerDetails();
		c.CarDetails();
		c.BankName();
		c.AccountDetails();
		c.Animals();
		
	}

}
