package Food_Delivery_System_Entity;

import java.util.Map;

public class Restaurant {
	private int restaurant_id;
	private String restaurant_name;
	private String restaurant_address;
	private Menu menu;
	
	public Restaurant(int restaurant_id,String name,String address,Menu menu){
		this.restaurant_address = address;
		this.restaurant_name = name;
		this.restaurant_id = restaurant_id;
		this.menu = menu;
	}

	public int getRestaurant_id() {
		return restaurant_id;
	}

	public void setRestaurant_id(int restaurant_id) {
		this.restaurant_id = restaurant_id;
	}

	public String getRestaurant_name() {
		return restaurant_name;
	}

	public void setRestaurant_name(String restaurant_name) {
		this.restaurant_name = restaurant_name;
	}

	public String getRestaurant_address() {
		return restaurant_address;
	}

	public void setRestaurant_address(String restaurant_address) {
		this.restaurant_address = restaurant_address;
	}

	public Map<String, Integer> getMenu() {
		return menu.getMenumap();
	}

	public void setMenu(Menu menu) {
		this.menu = menu;
	}
	
}
