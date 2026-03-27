package Food_Delivery_System_Entity;

public class Orders {
	private int orderid;
	private Menu menu;
	private Restaurant restaurant;
	private User user;
	private double amount;
	private Payment payment;
	public Orders(int orderid, Menu menu, Restaurant restaurant, User user, double amount, Payment payment) {
		super();
		this.orderid = orderid;
		this.menu = menu;
		this.restaurant = restaurant;
		this.user = user;
		this.amount = amount;
		this.payment = payment;
	}
	public int getOrderid() {
		return orderid;
	}
	public void setOrderid(int orderid) {
		this.orderid = orderid;
	}
	public Menu getMenu() {
		return menu;
	}
	public void setMenu(Menu menu) {
		this.menu = menu;
	}
	public Restaurant getRestaurant() {
		return restaurant;
	}
	public void setRestaurant(Restaurant restaurant) {
		this.restaurant = restaurant;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public Payment getPayment() {
		return payment;
	}
	public void setPayment(Payment payment) {
		this.payment = payment;
	}
	
	
}
