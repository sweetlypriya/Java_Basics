package abstraction_abstractclass;

public class Account extends Bank {
	

	@Override
	public void AccountNo() {
		System.out.println("4567891234");
		
	}
	
	public static void main(String[] args) {
		Account a = new Account();
		a.BankName();
		a.AccountNo();
	}

}
