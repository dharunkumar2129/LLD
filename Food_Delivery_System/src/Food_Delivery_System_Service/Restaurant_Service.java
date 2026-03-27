package Food_Delivery_System_Service;


import java.util.Map;

import Food_Delivery_System_Entity.Restaurant;

public interface Restaurant_Service {
	Map<Integer,Restaurant> edit_menu(Map<Integer,Restaurant> restaurant,int rid,String dname,int dprice);
	void listmenu(Map<Integer,Restaurant> restaurant,int rid);
	Map<Integer,Restaurant> add_menu(Map<Integer,Restaurant> restaurant,int rid,String dname,int dprice);
	
}
