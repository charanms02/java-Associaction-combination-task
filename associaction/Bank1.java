package associaction;

public class Bank1 {
	private String bankName;
	private Customer customer;
    private Account account;
	
	public Bank1(String bankName,String cusName, Account account ) {
		this.bankName = bankName;
		this.customer = new Customer(cusName);
		this.account =  account;
		

	}

	public void display() {
		System.out.println("BankName: " + this.bankName);
		System.out.println("Account: " + this.account.getAccName());
		System.out.println("CustomerName: " + this.customer.getCusName());

	}

}
