package Loan_Management_System_Services;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import Loan_Management_System_Entity.*;

public class Loan_Service {

    private Bank_Service bankservice;

    public Loan_Service(Bank_Service bankservice) {
        this.bankservice = bankservice;
    }

    private Map<String, Loan> loanmap = new HashMap<>();
    private Map<String, CreditScore> creditmap = new HashMap<>();

    public void createLoan(String phone, User user, int income, String pan, String aadhar,
                           Bank bank, String sourceofincome, String property, double amount) {

        LocalDate startdate = LocalDate.now();
        LocalDate enddate = startdate.plusMonths(1);

   
        CreditScore creditscore = analyzeCredit(phone, user);

        Loan_Status status = Loan_Status.PENDING;

        Loan loan = new Loan(user, startdate, enddate, income, creditscore,
                pan, aadhar, bank, sourceofincome, property, status, amount);

        loanmap.put(phone, loan);

        System.out.println("Loan Created Successfully");
    }

    
    public void updateLoan(String phone, User user) {
        if (loanmap.containsKey(phone)) {

            CreditScore updatedScore = analyzeCredit(phone, user);

            loanmap.get(phone).setCreditscore(updatedScore);

            System.out.println("Loan Updated Successfully");
        } else {
            System.out.println("Loan not found");
        }
    }

   
    private CreditScore analyzeCredit(String phoneno, User user) {

        int score = 600;

       
        if (creditmap.containsKey(phoneno)) {
            score = creditmap.get(phoneno).getScore();
        }

       
        double balance = bankservice.checkbalance(phoneno);

        if (balance < 1000) {
            score -= 20;
        } else {
            score += 10;
        }

        
        Loan existingLoan = loanmap.get(phoneno);

        if (existingLoan != null) {
            if (existingLoan.getEnddate().isAfter(LocalDate.now())) {
                score -= 10;
            } else {
                score += 10;
            }
        }

     
        CreditScore cs = new CreditScore(score, user, null);

        
        if (score >= 750) {
            cs.setRating("EXCELLENT");
        } else if (score >= 650) {
            cs.setRating("GOOD");
        } else if (score >= 550) {
            cs.setRating("AVERAGE");
        } else {
            cs.setRating("POOR");
        }

        creditmap.put(phoneno, cs);

        return cs;
    }

  
    public Loan getLoan(String phone) {
        return loanmap.get(phone);
    }

    
    public Map<String, Loan> getAllLoans() {
        return loanmap;
    }
}