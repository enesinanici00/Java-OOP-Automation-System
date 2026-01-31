package ffinal;

public class BankAccount {
	
	private String ownerName;
	private Double balance;
	
	public BankAccount(String name, double startBalance){
		ownerName = name;
		balance = startBalance;
		
	}
	public void deposit(double amount) {
		if( amount < 0) {
			System.out.println("hata: Negatif Tutar!");
		} else {
			balance = balance + amount;
		}
	}
	public String getAccountInfo() {
		return ownerName + " - " + balance + " TL";
	}
	

}
