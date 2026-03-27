package Food_Delivery_System_Service;

import java.util.Map;

import Food_Delivery_System_Entity.Delivery;
import Food_Delivery_System_Entity.Delivery_agent;
import Food_Delivery_System_Entity.Orders;

public interface Delivery_Service {
	public Map<Integer, Delivery> acceptOrder(Map<Integer, Delivery> dmap,
            int deliveryid,
            Orders order,
            Delivery_agent da);
}
