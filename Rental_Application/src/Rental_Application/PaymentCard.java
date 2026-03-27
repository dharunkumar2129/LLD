package Rental_Application;

public class PaymentCard implements PaymentService{

	@Override
	public String ispaid(double amount) {
		return "Card";
	}
}
