package Loan_Management_System_Services;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import Loan_Management_System_Entity.AccountType;
import Loan_Management_System_Entity.Bank;
import Loan_Management_System_Entity.CreditScore;
import Loan_Management_System_Entity.Loan;
import Loan_Management_System_Entity.Loan_Status;
import Loan_Management_System_Entity.User;


public class UserService {
	Bank_Service bankservice = new Bank_Service();
	public Loan_Service loanservice = new Loan_Service(bankservice);
	Map<String,User> users = new HashMap<>();
	User user;
	public void create_user(String name,String phoneno,String pass,LocalDate dob,String email,String address) {
		user = new User(name,phoneno,pass,dob,email,address);
		users.put(phoneno,user);
	}
	
	public String login(String phono,String pass) {
		if(users.containsKey(phono)) {
			if(users.get(phono).getPass().equals(pass)) {
				return users.get(phono).getName();
			}
		}
		return null;
	}
	
	public boolean checkaccount(String phoneno) {
		return bankservice.checkaccount(phoneno);
	}
	
	public double checkbalance(String phoneno) {
		double balance = bankservice.checkbalance(phoneno);
		return balance;
	}
	
	public void createaccount(String phoneno,AccountType accountype) {
		double accountnum = 10000 + Math.random();
		bankservice.createbankaccount(user,accountnum ,accountype,0, phoneno);
	}
	
	public void applyloan(String phoneno,int income,String pan, String aadhar,
			String sourceofincome, String property,double amount) {
		loanservice.createLoan(phoneno,users.get(phoneno),income, pan, aadhar,bankservice.getbank(phoneno), sourceofincome, property,amount);
	}
	
	public Loan getapplication(String phono) {
		return loanservice.getLoan(phono);
	}
	
	public void payamount(double amount,String phoneno) {

	    Loan loan = loanservice.getLoan(phoneno);

	    double current = loan.getAmount();

	    if (amount <= 0) {
	        System.out.println("Invalid payment amount");
	        return;
	    }

	    if (amount > current) {
	        System.out.println("Amount exceeds remaining loan. Paying full amount...");
	        amount = current;
	    }

	    double remaining = current - amount;
	    loan.setAmount(remaining);

	    System.out.println("Payment Successful!");
	    System.out.println("Remaining Loan Amount: " + remaining);

	    
	    if (remaining == 0) {
	        loan.setLoanstatus(Loan_Status.REJECTED); 
	        System.out.println("Loan Fully Paid ✅");
	    }
	}
	
	public double getemi(String phoneno) {
	    Loan loan = loanservice.getLoan(phoneno);

	    if (loan == null) return 0;

	    return loan.getAmount() / 12;
	}
}

