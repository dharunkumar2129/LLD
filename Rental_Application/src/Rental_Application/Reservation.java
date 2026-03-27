package Rental_Application;

import java.time.LocalDate;

public class Reservation {
	private double reservationid;
	private User user;
	private Cars car;
	private LocalDate startdate;
	private LocalDate  enddate;
	private String paymentmethod;
	private double amount;
	private String location;
	
	public Reservation(Double reserid,User user,Cars car,LocalDate startdate,LocalDate enddate,double amount,String payment,String location) {
		this.reservationid = reserid;
		this.amount = amount;
		this.car = car;
		this.startdate = startdate;
		this.enddate = enddate;
		this.paymentmethod = payment;
		this.user = user;
		this.location = location;
		
	}

	public String getPaymentmethod() {
		return paymentmethod;
	}

	public void setPaymentmethod(String paymentmethod) {
		this.paymentmethod = paymentmethod;
	}

	public double getReservationid() {
		return reservationid;
	}

	public void setReservationid(double reservationid) {
		this.reservationid = reservationid;
	}

	public User getUser() {
		return user;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Cars getCar() {
		return car;
	}

	public void setCar(Cars car) {
		this.car = car;
	}

	public LocalDate getStartdate() {
		return startdate;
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

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}
	
	
}
