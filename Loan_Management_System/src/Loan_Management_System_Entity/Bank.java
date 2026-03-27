package Loan_Management_System_Entity;

public class Bank {
	private User user;
	private double account_no;
	private AccountType accountype;
	private double amount; 
	public Bank(User user, double account_no, AccountType accountype,double amount) {
		super();
		this.user = user;
		this.account_no = account_no;
		this.accountype = accountype;
		this.amount = amount;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	public double getAccount_no() {
		return account_no;
	}
	public void setAccount_no(int account_no) {
		this.account_no = account_no;
	}
	public AccountType getAccountype() {
		return accountype;
	}
	public void setAccountype(AccountType accountype) {
		this.accountype = accountype;
	}
	
}
