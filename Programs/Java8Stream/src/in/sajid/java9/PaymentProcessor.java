package in.sajid.java9;

import java.util.UUID;

public interface PaymentProcessor {
	
	// Public abstract method
    void processPayment(double amount);
    
    // Default method using private method
    default void validatePayment(double amount) {
        validateAmount(amount);
        System.out.println("Validation passed for amount: " + amount);
    }
    
    // Another default method reusing private method
    default void logPayment(double amount) {
        validateAmount(amount);
        System.out.println("Payment logged: " + amount);
    }
    
    // Private instance method (Java 9)
    private void validateAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (amount > 10000) {
            System.out.println("Warning: Large payment detected");
        }
    }
    
    // Static method using private static method
    static String generateTransactionId(String prefix) {
        return prefix + "-" + getRandomSuffix();
    }
    
    // Private static method (Java 9)
    private static String getRandomSuffix() {
        return UUID.randomUUID().toString().substring(0, 8);
    }

}
