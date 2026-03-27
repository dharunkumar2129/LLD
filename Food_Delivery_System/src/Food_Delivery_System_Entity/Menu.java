package Food_Delivery_System_Entity;

import java.util.HashMap;
import java.util.Map;

public class Menu {
	private Map<String,Integer> menumap = new HashMap<>();
	public Menu(Map<String,Integer> menu){
		this.menumap = menu;
	}
	public Map<String, Integer> getMenumap() {
		return menumap;
	}
	public void setMenumap(Map<String, Integer> menumap) {
		this.menumap = menumap;
	}
	
}
