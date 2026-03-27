package Food_Delivery_System;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;

import Food_Delivery_System_Entity.*;
import Food_Delivery_System_Service.Restaurant_Service;
import Food_Delivery_System_ServiceImp.Restaurent_Service_Imp;
import Food_Delivery_System_ServiceImp.Delivey_Service_Imp;

public class Food_Delivery_System {

public static void main(String args[]) {

Scanner sc = new Scanner(System.in);

Map<Integer, Restaurant> restaurant = new HashMap<>();
Map<String, User> usermap = new HashMap<>();
Map<Integer, Orders> ordermap = new HashMap<>();
Map<String, Delivery_agent> damap = new HashMap<>();
Map<String, Delivery_agent> requestMap = new HashMap<>();
Map<Integer, Delivery> dmap = new HashMap<>();

Restaurant_Service restaurantservice = new Restaurent_Service_Imp();
Delivey_Service_Imp deliveryService = new Delivey_Service_Imp();

int orderid = 1;
int deliveryid = 1;

while (true) {

System.out.println("\n======= FOOD DELIVERY SYSTEM =======");
System.out.println("1.Admin\n2.User\n3.Delivery Agent\n4.Exit");

int n = sc.nextInt();
sc.nextLine();

switch (n) {

case 1: {

System.out.println("Enter Admin Username:");
String adminUser = sc.nextLine();

System.out.println("Enter Admin Password:");
String adminPass = sc.nextLine();

if (!adminUser.equals("admin") || !adminPass.equals("1234")) {
System.out.println(" Invalid Admin Credentials");
break;
}

System.out.println(" Admin Login Successful");

while (true) {


System.out.println("\nAdmin Menu:");
System.out.println("1.Add Restaurant");
System.out.println("2.Approve Delivery Agent");
System.out.println("3.Exit");

int op = sc.nextInt();
sc.nextLine();

if (op == 1) {

    System.out.println("Enter Restaurant name:");
    String name = sc.nextLine();

    System.out.println("Enter id:");
    int rid = sc.nextInt();
    sc.nextLine();

    if (restaurant.containsKey(rid)) {
        System.out.println("ID already exists");
        continue;
    }

    System.out.println("Enter address:");
    String addr = sc.nextLine();

    Map<String, Integer> menu = new HashMap<>();

    while (true) {
        System.out.println("Dish name:");
        String d = sc.nextLine();

        System.out.println("Price:");
        int p = sc.nextInt();
        sc.nextLine();

        menu.put(d, p);

        System.out.println("1.Stop 0.Continue");
        if (sc.nextInt() == 1) {
            sc.nextLine();
            break;
        }
        sc.nextLine();
    }

    restaurant.put(rid, new Restaurant(rid, name, addr, new Menu(menu)));
    System.out.println(" Restaurant Added");

}

else if (op == 2) {

    System.out.println(" Delivery Agent Requests:");
    if(requestMap.isEmpty()) {
    	System.out.println("No such Request");
    	break;
    }
    for (String name : requestMap.keySet()) {
        System.out.println(name);
    }

    System.out.println("Enter name to approve:");
    String name = sc.nextLine();

    if (requestMap.containsKey(name)) {
        damap.put(name, requestMap.get(name));
        requestMap.remove(name);
        System.out.println(" Agent Approved");
    } else {
        System.out.println(" No such request");
    }
}

else break;


}
break;
}

case 2: {

System.out.println("1.Register\n2.Login \n3.Exit");
int ch = sc.nextInt();
sc.nextLine();

if (ch == 1) {

System.out.println("Enter name:");
String name = sc.nextLine();

System.out.println("Enter username:");
String uname = sc.nextLine();

System.out.println("Enter number:");
int num = sc.nextInt();
sc.nextLine();

System.out.println("Enter address:");
String addr = sc.nextLine();

usermap.put(uname, new User(uname, name, num, addr));
System.out.println(" User Registered");


}

else if(ch==2){


System.out.println("Enter username:");
String uname = sc.nextLine();

if (!usermap.containsKey(uname)) {
    System.out.println("User not found");
    break;
}

User user = usermap.get(uname);
System.out.println("Welcome " + uname);

while (true) {

    System.out.println("\n1.Browse\n2.My Orders\n3.Exit");
    int op = sc.nextInt();
    sc.nextLine();

    if (op == 1) {

        for (Entry<Integer, Restaurant> r : restaurant.entrySet()) {
            System.out.println(r.getKey() + " " + r.getValue().getRestaurant_name());
        }

        System.out.println("Enter restaurant id:");
        int rid = sc.nextInt();
        sc.nextLine();

        restaurantservice.listmenu(restaurant, rid);

        System.out.println("Enter dish:");
        String dish = sc.nextLine();

        int price = restaurant.get(rid).getMenu().get(dish);

        Orders order = new Orders(orderid++,
                new Menu(restaurant.get(rid).getMenu()),
                restaurant.get(rid),
                user,
                price,
                new Payment());

        ordermap.put(order.getOrderid(), order);

        System.out.println(" Order Placed");

    }

    else if (op == 2) {

        System.out.println("\n Your Orders");

        for (Orders o : ordermap.values()) {
            if (o.getUser().getusername().equals(uname)) {

                System.out.print("OrderID: " + o.getOrderid() + " | Amount: " + o.getAmount());

                boolean assigned = false;

                for (Delivery d : dmap.values()) {
                    if (d.getOrder().getOrderid() == o.getOrderid()) {
                        System.out.print(" | Delivered by: "
                                + d.getDa().getDaname()
                                + " (" + d.getDa().getVnumber() + ")");
                        assigned = true;
                    }
                }

                if (!assigned) {
                    System.out.print(" | Waiting for delivery agent");
                }

                System.out.println();
            }
        }
    }

    else break;
}


}else {
	break;
}
break;
}


case 3: {

System.out.println("1.Register Request\n2.Login \n3.Exit");
int ch = sc.nextInt();
sc.nextLine();

if (ch == 1) {

System.out.println("Enter name:");
String name = sc.nextLine();

System.out.println("Enter number:");
int num = sc.nextInt();
sc.nextLine();

System.out.println("Enter vehicle:");
String v = sc.nextLine();

requestMap.put(name, new Delivery_agent(deliveryid++, name, num, v));

System.out.println(" Request sent to Admin");


}

else if(ch==2){


System.out.println("Enter name:");
String name = sc.nextLine();

if (!damap.containsKey(name)) {
    System.out.println(" Not approved yet by admin");
    break;
}

Delivery_agent da = damap.get(name);
System.out.println("Welcome " + name);

while (true) {

    System.out.println("\n1.View Orders\n2.Accept Order\n3.Exit");
    int op = sc.nextInt();

    
    if (op == 1) {

        System.out.println("Available Orders:");

        for (Orders o : ordermap.values()) {

            boolean assigned = false;

            for (Delivery d : dmap.values()) {
                if (d.getOrder().getOrderid() == o.getOrderid()) {
                    assigned = true;
                    break;
                }
            }

            if (!assigned) {
                System.out.println("OrderID: " + o.getOrderid() + " | Amount: " + o.getAmount());
            }
        }
    }

  
    else if (op == 2) {

        System.out.println("Available Orders to Accept:");

        for (Orders o : ordermap.values()) {

            boolean assigned = false;

            for (Delivery d : dmap.values()) {
                if (d.getOrder().getOrderid() == o.getOrderid()) {
                    assigned = true;
                    break;
                }
            }

            if (!assigned) {
                System.out.println("OrderID: " + o.getOrderid() + " | Amount: " + o.getAmount());
            }
        }

        System.out.println("Enter Order ID:");
        int oid = sc.nextInt();

        
        boolean alreadyAssigned = false;

        for (Delivery d : dmap.values()) {
            if (d.getOrder().getOrderid() == oid) {
                alreadyAssigned = true;
                break;
            }
        }

        if (alreadyAssigned) {
            System.out.println(" Order already accepted by another agent");
            continue;
        }

        if (ordermap.containsKey(oid)) {

            Orders o = ordermap.get(oid);

            dmap = deliveryService.acceptOrder(dmap, deliveryid++, o, da);

            System.out.println(" Order Accepted Successfully");

        } else {
            System.out.println(" Invalid Order ID");
        }
    }

    else break;
}

}else {
	break;
}
break;
}

case 4:
System.out.println(" Exiting...");
return;
}
}
}
}
