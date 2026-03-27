package Rental_Application;

import java.time.LocalDate;
import java.util.Map;
import java.util.Scanner;

public class UserServiceImp implements UserService{
	
	private Scanner sc;
    private Map<Double, Reservation> reservations;
    PaymentService paymentservice ;

    public UserServiceImp(Scanner sc, Map<Double, Reservation> reservations) {
        this.sc = sc;
        this.reservations = reservations;
    }
    @Override
	public LocalDate selectdate() {
        LocalDate today = LocalDate.now();

        for (int i = 0; i < 10; i++) {
            System.out.println((i + 1) + " : " + today.plusDays(i));
        }

        System.out.println("Select a date (1-10): ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice < 1 || choice > 10) {
            System.out.println("Invalid choice, defaulting to today");
            return today;
        }

        return today.plusDays(choice - 1);
    }

	@Override
	public void createReservation(User user, Cars car) {
		car.setStatus(carstatus.RESERVE);
		System.out.println("Enter the location to travel");
		String location = sc.nextLine();
		 System.out.println("Sel the Date to Reserve");
         LocalDate startdate = selectdate();
         System.out.println("Sel payment method : \n1.cash\n2.card\n3.exit");
         int n = sc.nextInt();
         String payment = null;
         
         
         if(n==1) {
        	 paymentservice = new PaymentCash();
        	 payment = paymentservice.ispaid(car.getPrice_per_day());
         }
         if(n==2) {
        	 paymentservice = new PaymentCard();
        	 payment = paymentservice.ispaid(car.getPrice_per_day());
         }
         if(n==3) {
        	 car.setStatus(carstatus.AVAILABLE);
        	 return;
         }
         
         
         Reservation reser = new Reservation(
                 Math.random(),
                 user,
                 car,
                 startdate,
                 startdate.plusDays(10),
                 car.getPrice_per_day(),payment,
                 location
         );

         reservations.put(reser.getReservationid(), reser);
         car.setStatus(carstatus.BOOKED);
         System.out.println("Reservation successful!");
		
	}

	@Override
	public String browsecars(Map<String, Cars> cars) {
		System.out.println("Available Cars:");
		boolean flag = true;
        for (Map.Entry<String, Cars> e : cars.entrySet()) {
            if (e.getValue().getStatus() == carstatus.AVAILABLE) {
                System.out.println(e.getKey() + " || " +
                        e.getValue().getName() + " || " +
                        e.getValue().getModel());
                flag = false;
            }
        }
        if(flag) {
        	System.out.println("No cars available");
        	return null;
        }else {
        	System.out.println("Enter the number plate to select car:");
            return sc.nextLine();
        }
        
	}

	@Override
	public void filtercars(Map<String, Cars> cars, User user) {
        System.out.println("Enter max price:");
        int max = sc.nextInt();

        System.out.println("sel the type : \n1.SUV\n2.SEDAN\n3.HATCHBACK");
        int scar = sc.nextInt();
        sc.nextLine();
        boolean flag = true;
        cartype ctr = null;
        if (scar == 1) ctr = cartype.SUV;
        if (scar == 2) ctr = cartype.SEDAN;
        if (scar == 3) ctr = cartype.HATCKBACK;

        for (Cars c : cars.values()) {
            if (c.getPrice_per_day() <= max && c.getCart() == ctr) {
                System.out.println(c.getLicense_plate_number()+" || " + c.getName() + " || " + c.getModel());
                flag = false;
            }
        }
        if(flag) {
        	System.out.println("No cars avilable");
        }else {
        	System.out.println("Enter the car number to select:");
            String selcar = sc.nextLine();
            createReservation(user, cars.get(selcar));	
        }
        
		
	}

}
