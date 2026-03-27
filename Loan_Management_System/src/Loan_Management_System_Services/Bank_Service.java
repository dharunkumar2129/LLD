package Loan_Management_System_Services;

import java.util.HashMap;
import java.util.Map;

import Loan_Management_System_Entity.AccountType;
import Loan_Management_System_Entity.Bank;
import Loan_Management_System_Entity.User;

public class Bank_Service {
	Map<String,Bank> bankmap = new HashMap<>();
	Bank bank;
	
	public double checkbalance(String phoneno) {
		return bankmap.get(phoneno).getAmount();
	}
	
	public boolean checkaccount(String phoneno) {
		if(bankmap.containsKey(phoneno)) {
			return true;
		}
		return false;
	}
	public Bank getbank(String phono) {
		return bankmap.get(phono);
	}
	public void createbankaccount(User user,double accountnum,AccountType acctypre,double amount,String phoneno) {
		bank = new Bank(user,accountnum,acctypre,amount);
		bankmap.put(phoneno, bank);
	}
}
