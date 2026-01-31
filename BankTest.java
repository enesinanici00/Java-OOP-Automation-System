package ffinal;

public class BankTest {

	public static void main(String[] args) {
		BankAccount hesap1 = new BankAccount("Ahmet", 100.0);
		
		hesap1.deposit(50.0);
		hesap1.deposit(-20.0);
		
		System.out.println(hesap1.getAccountInfo());

	}

}
