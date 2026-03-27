package Food_Delivery_System_Entity;

public class User {
	private String username;
	private String name;
	private int number;
	private String address;
	public User(String user_id, String name, int number, String address) {
		super();
		this.username = user_id;
		this.name = name;
		this.number = number;
		this.address = address;
	}
	public String getusername() {
		return username;
	}
	public void setusername(String user_id) {
		this.username = user_id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getNumber() {
		return number;
	}
	public void setNumber(int number) {
		this.number = number;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
}
