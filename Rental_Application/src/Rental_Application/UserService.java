package Rental_Application;

import java.time.LocalDate;
import java.util.Map;

public interface UserService {
	LocalDate selectdate();
	void createReservation(User user,Cars cars);
	String browsecars(Map<String, Cars> cars);
	void filtercars(Map<String, Cars> cars, User user);
}
