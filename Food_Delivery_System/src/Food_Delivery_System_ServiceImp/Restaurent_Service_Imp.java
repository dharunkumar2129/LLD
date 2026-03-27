package Food_Delivery_System_ServiceImp;

import java.util.Map;
import java.util.Map.Entry;

import Food_Delivery_System_Entity.Restaurant;
import Food_Delivery_System_Service.Restaurant_Service;

public class Restaurent_Service_Imp implements Restaurant_Service{

	@Override
	public Map<Integer,Restaurant> edit_menu(Map<Integer, Restaurant> restaurant,int rid,String dname,int dprice) {
		
		if(!restaurant.containsKey(rid)) {
			System.out.println("Restaurant not found");
			return restaurant;
		}

		Map<String,Integer> menu = restaurant.get(rid).getMenu();

		if(menu.containsKey(dname)) {
			menu.put(dname, dprice); 
			System.out.println("Menu updated successfully!");
		}else {
			System.out.println("Dish not found!");
		}

		return restaurant;
	}

	@Override
	public void listmenu(Map<Integer, Restaurant> restaurant,int rid) {

		if(!restaurant.containsKey(rid)) {
			System.out.println("Restaurant not found");
			return;
		}

		Map<String,Integer> menu = restaurant.get(rid).getMenu();

		if(menu.isEmpty()) {
			System.out.println("Menu is empty");
			return;
		}

		for(Entry<String, Integer> i: menu.entrySet()) {
			System.out.println(i.getKey() + " || " + i.getValue());
		}
	}

	@Override
	public Map<Integer, Restaurant> add_menu(Map<Integer, Restaurant> restaurant, int rid, String dname, int dprice) {

		if(!restaurant.containsKey(rid)) {
			System.out.println("Restaurant not found");
			return restaurant;
		}

		Map<String,Integer> menu = restaurant.get(rid).getMenu();

		if(menu.containsKey(dname)) {
			System.out.println("Dish already exists, updating price...");
		}

		menu.put(dname, dprice);

		System.out.println("Dish added successfully!");

		return restaurant;
	}
}