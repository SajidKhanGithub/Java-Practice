package in.sajid.java9;

public interface OldPaymentProcessor {
	
	default void validatePayment(double amount) {
        if (amount <= 0) throw new IllegalArgumentException();
        // More validation logic...
    }
    
    default void logPayment(double amount) {
        if (amount <= 0) throw new IllegalArgumentException();
        // Same validation logic repeated
        // More logging logic...
    }

}
