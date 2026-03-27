package Rental_Application;

public class PaymentCash implements PaymentService{
	@Override
	public  String ispaid(double amount) {
	  return "CASH";
  }
}
