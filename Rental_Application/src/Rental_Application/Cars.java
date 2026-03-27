package Rental_Application;

public class Cars {
	private String name;
	private cartype cart;
	private String model;
	private String year;
	private String license_plate_number;
	private int price_per_day;
	private carstatus status;
	
	Cars(String name,cartype make,String model,String year,String lisence,int price,boolean avai){
		this.name = name;
		this.status = avai ? status.AVAILABLE : status.BOOKED;
		this.model = model;
		this.year = year;
		this.license_plate_number = lisence;
		this.cart = make;
		this.price_per_day = price;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	

	public cartype getCart() {
		return cart;
	}

	public void setCart(cartype cart) {
		this.cart = cart;
	}

	public carstatus getStatus() {
		return status;
	}

	public void setStatus(carstatus status) {
		this.status = status;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public String getLicense_plate_number() {
		return license_plate_number;
	}

	public void setLicense_plate_number(String license_plate_number) {
		this.license_plate_number = license_plate_number;
	}

	public int getPrice_per_day() {
		return price_per_day;
	}

	public void setPrice_per_day(int price_per_day) {
		this.price_per_day = price_per_day;
	}

	
}
