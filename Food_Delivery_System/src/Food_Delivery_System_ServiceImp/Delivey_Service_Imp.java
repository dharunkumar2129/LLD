package Food_Delivery_System_ServiceImp;

import java.util.Map;

import Food_Delivery_System_Entity.*;
import Food_Delivery_System_Service.Delivery_Service;

public class Delivey_Service_Imp  implements Delivery_Service{

    public Map<Integer, Delivery> acceptOrder(
            Map<Integer, Delivery> dmap,
            int deliveryid,
            Orders order,
            Delivery_agent da) {

        Delivery d = new Delivery(deliveryid, order.getUser(), da, order);

        dmap.put(deliveryid, d);

        System.out.println("Order accepted by: " + da.getDaname());

        return dmap;
    }
}