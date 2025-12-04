package in.string;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

public class ImmutablePersonDemo {
	
	public static void main(String[] args) {
        // 1. Create an ImmutablePerson instance
        Date birthDate = new Date(90, 5, 15); // June 15, 1990
        List<String> addresses = Arrays.asList("123 Main St", "456 Oak Ave");
        ImmutablePerson person = new ImmutablePerson("Alice Johnson", 33, birthDate, addresses);
        
        // 2. Print original values
        System.out.println("Original Person:");
        printPersonDetails(person);
        
        // 3. Attempt to modify the original references
        System.out.println("\nAttempting to modify original references...");
        birthDate.setTime(0); // Try to change birth date to epoch
        addresses.add("789 Pine Rd"); // Try to add new address
        
        // 4. Show that the person remains unchanged
        System.out.println("\nAfter modification attempts:");
        printPersonDetails(person);
        
        // 5. Attempt to modify through getters
        System.out.println("\nAttempting to modify through getters...");
        person.getBirthDate().setTime(123456789); // Try to modify date
        try {
            person.getAddresses().add("789 Pine Rd"); // Will throw UnsupportedOperationException
        } catch (UnsupportedOperationException e) {
            System.out.println("Could not modify addresses: " + e.getMessage());
        }
        
        // 6. Show that the person remains unchanged
        System.out.println("\nAfter getter modification attempts:");
        printPersonDetails(person);
        
        // 7. Demonstrate safe modification through withAddedAddress()
        System.out.println("\nCreating new person with additional address...");
        ImmutablePerson newPerson = person.withAddedAddress("789 Pine Rd");
        System.out.println("Original person (unchanged):");
        printPersonDetails(person);
        System.out.println("\nNew person with added address:");
        printPersonDetails(newPerson);
    }
    
    private static void printPersonDetails(ImmutablePerson person) {
        System.out.println("Name: " + person.getName());
        System.out.println("Age: " + person.getAge());
        System.out.println("Birth Date: " + person.getBirthDate());
        System.out.println("Addresses: " + person.getAddresses());
    }

}
