package Loan_Management_System_Services;

import java.util.HashMap;
import java.util.Map;

import Loan_Management_System_Entity.Loan;
import Loan_Management_System_Entity.Loan_Status;

public class Officer_Services {

    private Loan_Service loanservice;
    private Map<String, Loan> historyMap = new HashMap<>();
    

    public Officer_Services(Loan_Service loanservice) {
        this.loanservice = loanservice;
    }

    public void viewApplications() {
        Map<String, Loan> map = loanservice.getAllLoans();

        if (map.isEmpty()) {
            System.out.println("No Applications Found");
            return;
        }

        for (String phone : map.keySet()) {
            Loan loan = map.get(phone);

            System.out.println(
                "Phone: " + phone +
                " | LoanID: " + loan.getId() +
                " | Amount: " + loan.getAmount() +
                " | Credit: " + loan.getCreditscore().getScore() +
                " | Rating: " + loan.getCreditscore().getRating() +
                " | Status: " + loan.getLoanstatus()
            );
        }
    }

    public void accept(String phoneno) {
        Loan loan = loanservice.getLoan(phoneno);

        if (loan != null) {
            loan.setLoanstatus(Loan_Status.APPROVED);
            historyMap.put(phoneno, loan); 
     
            System.out.println("Loan Approved Successfully");
        } else {
            System.out.println("Loan not found");
        }
    }

    public void reject(String phoneno) {
        Loan loan = loanservice.getLoan(phoneno);

        if (loan != null) {
            loan.setLoanstatus(Loan_Status.REJECTED);
            historyMap.put(phoneno, loan);
            
            System.out.println("Loan Rejected");
        } else {
            System.out.println("Loan not found");
        }
    }

    public void viewApplication(String phoneno) {
        Loan loan = loanservice.getLoan(phoneno);

        if (loan != null) {
            System.out.println(
                "LoanID: " + loan.getId() +
                " | Amount: " + loan.getAmount() +
                " | Status: " + loan.getLoanstatus()
            );
        } else {
            System.out.println("No Application Found");
        }
    }

    public void viewHistory() {
    	Map<String,Loan> loanmap = loanservice.getAllLoans();
        if (historyMap.isEmpty() && loanmap.isEmpty()) {
            System.out.println("No History Found");
            return;
        }else {
        	
        

        System.out.println("PENDING :");
        for(String phone : loanmap.keySet()) {
        	Loan loan = loanmap.get(phone);
        	System.out.println(
                    "Phone: " + phone +
                    " | LoanID: " + loan.getId() +
                    " | Amount: " + loan.getAmount() +
                    " | Status: " + loan.getLoanstatus()
                    
                );
        	
        }
        for (String phone : historyMap.keySet()) {
            Loan loan = historyMap.get(phone);
            System.out.println("Completed :");
            System.out.println(
                "Phone: " + phone +
                " | LoanID: " + loan.getId() +
                " | Amount: " + loan.getAmount() +
                " | Status: " + loan.getLoanstatus()
            );
        }
        }
        
    }
}