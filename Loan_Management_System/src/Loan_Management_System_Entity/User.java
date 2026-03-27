package Loan_Management_System_Entity;

import java.time.LocalDate;

public class User {
	private int id;
	private String name;
	private String phoneno;
	public String getPhoneno() {
		return phoneno;
	}
	public void setPhoneno(String phoneno) {
		this.phoneno = phoneno;
	}
	private String pass;
	private LocalDate dob;
	private String email;
	private String address;
	public int getId() {
		return id;
	}
	public User(String name,String phoneno, String pass, LocalDate dob, String email, String address) {
		super();
		this.id = this.id++;
		this.phoneno = phoneno;
		this.name = name;
		this.pass = pass;
		this.dob = dob;
		this.email = email;
		this.address = address;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPass() {
		return pass;
	}
	public void setPass(String pass) {
		this.pass = pass;
	}
	public LocalDate getDob() {
		return dob;
	}
	public void setDob(LocalDate dob) {
		this.dob = dob;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
}
