package Rental_Application;

public class User {

	private String name;
	private String contact;
	private String driver_license;
	
	User(String name ,String contact,String driver_license){
		this.name = name;
		this.contact = contact;
		this.driver_license = driver_license;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getContact() {
		return contact;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}

	public String getDriver_license() {
		return driver_license;
	}

	public void setDriver_license(String driver_license) {
		this.driver_license = driver_license;
	}
	
}

