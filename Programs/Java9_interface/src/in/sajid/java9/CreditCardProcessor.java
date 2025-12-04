package in.sajid.java9;

public class CreditCardProcessor implements PaymentProcessor {

	@Override
	public void processPayment(double amount) {
		 validatePayment(amount); // Can call default method
	        // validateAmount(amount); // COMPILE ERROR - private method not accessible
		
	}

	@Override
	public void validateAmount(double amount) {
		// TODO Auto-generated method stub
		
	}

}
