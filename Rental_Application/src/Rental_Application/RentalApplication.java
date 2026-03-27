package Rental_Application;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class RentalApplication {

    static Scanner sc = new Scanner(System.in);
    static Map<Double, Reservation> reservation = new HashMap<>();
    static Reservation reser;

   
    public static void main(String args[]) {

        int passcode = 2026;
        Cars car;
        UserService userservice = new UserServiceImp(sc, reservation);
        User user;

        Map<String, User> users = new HashMap<>();
        Map<String, Cars> cars = new HashMap<>();
        Map<String, Role> admin = new HashMap<>();

        while (true) {

            System.out.println("\nWelcome to Rental Application");
            System.out.println("1.Admin \n2.User \n3.Exit\nEnter your choice : ");

            int input = sc.nextInt();
            sc.nextLine();

            switch (input) {

               
                case 1: {
                    System.out.println("1.Add Admin \n2.Login \n3.Back");
                    int input1 = sc.nextInt();
                    sc.nextLine();

                    switch (input1) {

                        case 1: {
                            System.out.println("Enter passcode:");
                            int pass = sc.nextInt();
                            sc.nextLine();

                            if (pass == passcode) {
                                System.out.println("Enter admin name:");
                                String name = sc.nextLine();
                                admin.put(name, Role.ADMIN);
                                System.out.println("Admin added!");
                            } else {
                                System.out.println("Wrong passcode");
                            }
                            break;
                        }

                        case 2: {
                            System.out.println("Enter admin name:");
                            String name = sc.nextLine();

                            if (admin.containsKey(name)) {
                            	System.out.println("Welcome "+name);
                                
                                while (true) {
                                    System.out.println("\nAdmin Menu");
                                    System.out.println("1.Add Car\n2.Remove Car\n3.Car Manage\n4.view cars\n5.Logout");

                                    int input2 = sc.nextInt();
                                    sc.nextLine();

                                    switch (input2) {

                                        case 1: {
                                            System.out.println("Enter car name:");
                                            String cname = sc.nextLine();

                                            System.out.println("Type: 1.SUV 2.SEDAN 3.HATCHBACK");
                                            int cmake = sc.nextInt();
                                            sc.nextLine();

                                            cartype ct = null;
                                            if (cmake == 1) ct = cartype.SUV;
                                            if (cmake == 2) ct = cartype.SEDAN;
                                            if (cmake == 3) ct = cartype.HATCKBACK;

                                            System.out.println("Model:");
                                            String cmodel = sc.nextLine();

                                            System.out.println("Year:");
                                            String cyear = sc.nextLine();

                                            System.out.println("License:");
                                            String clicense = sc.nextLine();

                                            System.out.println("Price per day:");
                                            int cprice = sc.nextInt();
                                            sc.nextLine();

                                            car = new Cars(cname, ct, cmodel, cyear, clicense, cprice, true);
                                            cars.put(clicense, car);

                                            System.out.println("Car added!");
                                            break;
                                        }

                                        case 2: {
                                            for (Map.Entry<String, Cars> i : cars.entrySet()) {
                                                System.out.println(i.getKey() + " - " + i.getValue().getName());
                                            }

                                            System.out.println("Enter license to remove:");
                                            String clicense = sc.nextLine();

                                            if (cars.containsKey(clicense)) {
                                                cars.remove(clicense);
                                                System.out.println("Car removed!");
                                            } else {
                                                System.out.println("Car not found");
                                            }
                                            break;
                                        }
                                        case 3:
                                        {
                                        	System.out.println("Cars to set Maintanence");
                                        	for (Map.Entry<String, Cars> i : cars.entrySet()) {
                                        		if(i.getValue().getStatus()==carstatus.AVAILABLE) {
                                        			System.out.println(i.getKey() + " - " + i.getValue().getName());
                                        		}else {
                                        			System.out.println(" All cars are Booked ");
                                        			break;
                                        		}
                                            }
                                        	if(cars.isEmpty()) {
                                        		System.out.println("No cars available");
                                        		break;
                                        		
                                        	}else {
                                        		System.out.println("Enter license to set:");
                                                String clicense = sc.nextLine();

                                                if (cars.containsKey(clicense) && cars.get(clicense).getStatus()==carstatus.AVAILABLE) {
                                                    cars.get(clicense).setStatus(carstatus.MAINTANENCE);
                                                    System.out.println("Car Go to Maintanence");
                                                } else {
                                                    System.out.println("Car not found");
                                                }
                                                break;
                                        	}
                                            
                                        }
                                        case 4:
                                        {
                                        	for(Map.Entry<Double,Reservation> i: reservation.entrySet()) {
                                        		System.out.println(i.getValue().getReservationid() + " || " +
                                        				i.getValue().getUser().getName() +" || " +
                                        				i.getValue().getUser().getContact() +" || " +
                                        				i.getValue().getCar().getLicense_plate_number() + "||" +
                                        				i.getValue().getAmount() + "||" + i.getValue().getStartdate() +  " || " +
                                        				i.getValue().getLocation());
                                        		
                                        	}	
                                        	if(reservation.isEmpty()) {
                                        		System.out.println("No Reservations yet");
                                        	}
                                        	break;
                                        }
                                        case 5:
                                            System.out.println("Logging out...");
                                            break;
                                    }

                                    if (input2 == 5) break;
                                }

                            } else {
                                System.out.println("Admin not found");
                            }
                            break;
                        }
                    }
                    break;
                }

          
                case 2: {
                    System.out.println("1.Create User \n2.Login");
                    int input2 = sc.nextInt();
                    sc.nextLine();

                    switch (input2) {

                        case 1: {
                            System.out.println("Enter username:");
                            String name = sc.nextLine();

                            System.out.println("Contact:");
                            String contact = sc.nextLine();

                            System.out.println("License:");
                            String dlicense = sc.nextLine();

                            user = new User(name, contact, dlicense);
                            users.put(name, user);

                            System.out.println("User created!");
                            break;
                        }

                        case 2: {
                            System.out.println("Enter username:");
                            String name = sc.nextLine();

                            if (users.containsKey(name)) {

                             
                                while (true) {
                                    System.out.println("\nUser Menu");
                                    System.out.println("1.Browse Cars\n2.Filter Cars\n3.Reservations\n4.Logout");

                                    int input3 = sc.nextInt();
                                    sc.nextLine();

                                    switch (input3) {

                                        case 1: {
                                            String carl = userservice.browsecars(cars);

                                            if (!cars.containsKey(carl) || carl == null) {
                                                System.out.println("Invalid or not available");
                                                break;
                                            }

                                            userservice.createReservation(users.get(name), cars.get(carl));
                                            break;
                                        }

                                        case 2: {
                                            userservice.filtercars(cars, users.get(name));
                                            break;
                                        }

                                        case 3: {
                                            boolean found = false;

                                            for (Reservation r : reservation.values()) {
                                                if (r.getUser().equals(users.get(name))) {
                                                    found = true;

                                                    System.out.println("\nReservation Details:");
                                                    System.out.println("ID: " + r.getReservationid());
                                                    System.out.println("Car: " + r.getCar().getName());
                                                    System.out.println("Start: " + r.getStartdate());
                                                    System.out.println("End: " + r.getEnddate());
                                                    System.out.println("Amount: " + r.getAmount());
                                                }
                                            }

                                            if (!found) {
                                                System.out.println("No reservations");
                                            }
                                            break;
                                        }

                                        case 4:
                                            System.out.println("Logging out...");
                                            break;
                                    }

                                    if (input3 == 4) break;
                                }

                            } else {
                                System.out.println("User not found");
                            }
                            break;
                        }
                    }
                    break;
                }

                case 3:
                    System.out.println("Exiting...");
                    return;
            }
        }
    }
}