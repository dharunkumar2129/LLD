package Loan_Management_System_Entity;

import java.time.LocalDate;

public class Loan {
	private int id;
	private LocalDate startdate;
	private LocalDate enddate;
	private User user;
	private int income;
	private CreditScore creditscore;
	private String pan;
	private String aadhar;
	private double amount;
	private Bank bank;
	private String sourceofincome;
	private String property;
	private Loan_Status loanstatus;
	public Loan(User user,LocalDate startdate,LocalDate enddate, int income, CreditScore creditscore, String pan, String aadhar, Bank bank,
			String sourceofincome, String property,Loan_Status status,double amount) {
		super();
		this.id = this.id++;
		this.user = user;
		this.income = income;
		this.creditscore = creditscore;
		this.pan = pan;
		this.aadhar = aadhar;
		this.bank = bank;
		this.sourceofincome = sourceofincome;
		this.property = property;
		this.loanstatus = status;
		this.startdate = startdate;
		this.enddate = enddate;
		this.amount = amount;
	}
	public LocalDate getStartdate() {
		return startdate;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public void setStartdate(LocalDate startdate) {
		this.startdate = startdate;
	}
	public LocalDate getEnddate() {
		return enddate;
	}
	public void setEnddate(LocalDate enddate) {
		this.enddate = enddate;
	}
	public Loan_Status getLoanstatus() {
		return loanstatus;
	}
	public void setLoanstatus(Loan_Status loanstatus) {
		this.loanstatus = loanstatus;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	public int getIncome() {
		return income;
	}
	public void setIncome(int income) {
		this.income = income;
	}
	public CreditScore getCreditscore() {
		return creditscore;
	}
	public void setCreditscore(CreditScore creditscore) {
		this.creditscore = creditscore;
	}
	public String getPan() {
		return pan;
	}
	public void setPan(String pan) {
		this.pan = pan;
	}
	public String getAadhar() {
		return aadhar;
	}
	public void setAadhar(String aadhar) {
		this.aadhar = aadhar;
	}
	public Bank getBank() {
		return bank;
	}
	public void setBank(Bank bank) {
		this.bank = bank;
	}
	public String getSourceofincome() {
		return sourceofincome;
	}
	public void setSourceofincome(String sourceofincome) {
		this.sourceofincome = sourceofincome;
	}
	public String getProperty() {
		return property;
	}
	public void setProperty(String property) {
		this.property = property;
	}
	
}
