package in.telegram;

public class ExceptionHandlingExample {
	
	/*	public static void main(String[] args) {
        // Create a new thread
        Thread thread = new Thread(() -> {
            try {
                // Simulate an exception
                int result = 10 / 0;
            } catch (ArithmeticException e) {
                // Handle the exception
                System.err.println("ArithmeticException caught: " + e.getMessage());
            }
        });

        // Set an UncaughtExceptionHandler for the thread
        thread.setUncaughtExceptionHandler((t, e) -> {
            // Handle uncaught exceptions here
            System.err.println("Uncaught exception in thread " + t.getName() + ": " + e.getMessage());
        });

        // Start the thread
        thread.start();
    } */
		// Example of NullPointerException in java
	public static void main(String[] args) {
		String name = null; // Initializing a reference variable with null

		try {
			// Attempt to access the length of a null string
			int length = name.length(); // This line will throw a NullPointerException
		} catch (NullPointerException e) {
			// Handle the exception
			System.err.println("NullPointerException caught: " + e.getMessage());
		}
	}

}
